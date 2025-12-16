package com.vision.wb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

import javax.mail.internet.MimeMessage;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.log4j.Logger;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.ui.velocity.VelocityEngineUtils;

import com.vision.dao.ADFAlertsEmailDao;
import com.vision.dao.AbstractDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ADFAlertsEmailVb;

public class ADFAlertEmailWb extends AbstractWorkerBean<ADFAlertsEmailVb>{
	public static Logger logger = Logger.getLogger(ADFAlertEmailWb.class);
	private JavaMailSenderImpl javaMailSender;
	private VelocityEngine velocityEngine;
	private ADFAlertsEmailDao adfAlertsEmailDao;
	private String smsGateWayHostName;
	private String smsGateWayPort;
	private String smsGateWayUserName;
	private String smsGateWayPassword;

	private String smsStatusCheckHostName;
	private String smsStatusCheckPort;
	private String smsStatusCheckUserName;
	private String smsStatusCheckPassword;
	private String smsStatusCheckServiceName;
	
	public void doPocessEmailAlertRequest(){
		List<ADFAlertsEmailVb> adfProcessControlList = null;
		
		adfProcessControlList = getAdfAlertsEmailDao().getDistinctOfAlerts();
		
		if(adfProcessControlList!=null && adfProcessControlList.size()>0 ){
			List<ADFAlertEmailSender> threads = new ArrayList<ADFAlertEmailSender>(adfProcessControlList.size());
			for(ADFAlertsEmailVb vObj : adfProcessControlList){
				ADFAlertEmailSender fetcher = new ADFAlertEmailSender(vObj);
				threads.add(fetcher);
				logger.info("INFO: ADF Alert Email Service::  Country  ["+vObj.getCountry()+"] LE Book ["+vObj.getLeBook()+"] Business Date["+vObj.getBusinessDate()+"] Template Name :"+vObj.getTemplateName());
				new Thread(fetcher).start();
			}
			for(ADFAlertEmailSender es:threads){
				while(!es.isEmailSent){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}
	}
	class ADFAlertEmailSender implements Runnable {
		boolean isEmailSent = false;
		boolean isErrorOccured = false;
		ExceptionCode exceptionCode;
		ADFAlertsEmailVb vObj;
		List<ADFAlertsEmailVb> alertsList = null;
		public ADFAlertEmailSender(ADFAlertsEmailVb adfAlertsEmailVb){
			this.vObj = adfAlertsEmailVb;
		}
		public void run() {
			try{
				alertsList = getAdfAlertsEmailDao().getAdfAlertsEmailData(vObj);
				if(alertsList != null && !alertsList.isEmpty()){
					exceptionCode = doSendEmail(vObj, alertsList);
					for(ADFAlertsEmailVb tempVb : alertsList){
						if(vObj.getMessageText().equalsIgnoreCase("Success")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ADF_SUCCESSFUL_EMAIL_FLAG", 0, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("Failed")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ADF_FAILED_EMAIL_FLAG", 0, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("Alert 3")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ALERT3_SEND_FLAG", 0, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("Alert 2")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ALERT2_SEND_FLAG", 0, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("Alert 1")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ALERT1_SEND_FLAG", 0, vObj.getMessageText());
						}
					}
					if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
						vObj.setEmailAlertStatus(1);
					}else{
						vObj.setEmailAlertStatus(2);
					}
					isEmailSent = true;
					getAdfAlertsEmailDao().doUpdateEmailStatus(vObj);
				}else{
					isEmailSent = true;
				}
			}catch(RuntimeCustomException rex){
				isEmailSent = true;
				isErrorOccured = true;
				exceptionCode = rex.getCode();
				logger.info("Exception in getting the ADF Alert Email Service.", rex);
			}catch(Exception e){
				isEmailSent = true;
				isErrorOccured = true;
				logger.info("Exception in getting the ADF Alert Email Service.", e);
			}
		}
	}
	public synchronized ExceptionCode doSendEmail(ADFAlertsEmailVb vObject, List<ADFAlertsEmailVb> alertsList){
		ExceptionCode exceptionCode = null;
		try{
			MimeMessagePreparator msg = prepareEmail(vObject, alertsList);
			getJavaMailSender().send(msg);
			exceptionCode = CommonUtils.getResultObject("ADF Alert Email Service", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
		}catch (MailAuthenticationException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("ADF Alert Email Service", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e){
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("ADF Alert Email Service", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return exceptionCode;
	}
	public StringBuffer emailsList(List<ADFAlertsEmailVb> alertsList){
		StringBuffer emails = new StringBuffer();
		for(ADFAlertsEmailVb vObj : alertsList){
			emails.append(vObj.getEmailIdList());
			emails.append(";");
		}
		return emails;
	}
	private MimeMessagePreparator prepareEmail(final ADFAlertsEmailVb vObject, final List<ADFAlertsEmailVb> alertsList){
		MimeMessagePreparator msg = new MimeMessagePreparator(){
			public void prepare(MimeMessage mimeMessage) throws Exception {
				Map<String , Object> map = new HashMap<String, Object>();
				String msgBody = "";
				MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true, "UTF-8");
				message.setFrom("Visionsupport@ubagroup.com");
				StringBuffer strEmailIds = emailsList(alertsList);
				String[] values = strEmailIds.toString().split(";");
				Set<String> addresses1  = new HashSet<String>();
				for(String mailid : values){
						addresses1.add(mailid);
				}
				for(String mailid : addresses1){
					if(ValidationUtil.isValid(mailid)){
						message.addTo(mailid);
					}
				}
				map.put("adfAlertsEmailVb", vObject);
				map.put("alertsList", alertsList);
				msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/ADF_EMAIL_ALERT.vm", map);
				//logger.info(msgBody);
				message.setText(msgBody,true);
				message.setSentDate(new Date());
				//message.setSubject(alertsList.get(0).getMessageText());
				//message.setSubject("Extraction Summary For "+" - "+vObject.getCountry()+" - "+vObject.getLeBook()+" - "+vObject.getLeBookDescription()+" [ "+vObject.getBusinessDate()+" ] "+" - "+vObject.getMessageText());
				message.setSubject("Extraction Summary For [ "+vObject.getBusinessDate()+" ] [ "+vObject.getProcessType()+" ] [ "+vObject.getFrequencyProcess()+" ] - ( "+vObject.getMessageText()+" ) - "+vObject.getLeBookDescription()+" ( "+vObject.getCountry()+" - "+vObject.getLeBook()+" ) ");

				//logger.info("**************************************************************** 5 **************************************************************");
			}
		};
		return msg;
	}
	public void doPocessSMSAlertRequest(){
		List<ADFAlertsEmailVb> adfProcessControlList = null;
		
		adfProcessControlList = getAdfAlertsEmailDao().getDistinctOfSMSAlerts();
		
		if(adfProcessControlList!=null && adfProcessControlList.size()>0 ){
			List<ADFAlertSMSSender> threads = new ArrayList<ADFAlertSMSSender>(adfProcessControlList.size());
			for(ADFAlertsEmailVb vObj : adfProcessControlList){
				ADFAlertSMSSender fetcher = new ADFAlertSMSSender(vObj);
				threads.add(fetcher);
				logger.info("INFO: ADF Alert SMS Service::  Country  ["+vObj.getCountry()+"] LE Book ["+vObj.getLeBook()+"] Business Date["+vObj.getBusinessDate()+"] Template Name :"+vObj.getTemplateName());
				new Thread(fetcher).start();
			}
			for(ADFAlertSMSSender es:threads){
				while(!es.isSMSSent){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			}
		}
	}
	class ADFAlertSMSSender implements Runnable {
		boolean isSMSSent = false;
		boolean isSMSErrorOccured = false;
		ExceptionCode exceptionCode;
		ADFAlertsEmailVb vObj;
		List<ADFAlertsEmailVb> alertsList = null;
		public ADFAlertSMSSender(ADFAlertsEmailVb adfAlertsEmailVb){
			this.vObj = adfAlertsEmailVb;
		}
		public void run() {
			try{
				alertsList = getAdfAlertsEmailDao().getAdfAlertsSMSData(vObj);
				if(alertsList != null && !alertsList.isEmpty() && alertsList.size()>0){
					logger.info("ADF AlertsList Size : "+alertsList.size());
					int retVal = doSendSMS(vObj, (ArrayList<ADFAlertsEmailVb>) alertsList);
					for(ADFAlertsEmailVb tempVb : alertsList){
						if(vObj.getMessageText().equalsIgnoreCase("Success")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ADF_SUCCESSFUL_EMAIL_FLAG", 1, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("Failed")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ADF_FAILED_EMAIL_FLAG", 1, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("SMS 3")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ALERT3_SEND_FLAG", 1, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("SMS 2")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ALERT2_SEND_FLAG", 1, vObj.getMessageText());
						}else if(vObj.getMessageText().equalsIgnoreCase("SMS 1")){
							getAdfAlertsEmailDao().doUpdateEmailFlagInProcessCtrl(tempVb, "ALERT1_SEND_FLAG", 1, vObj.getMessageText());
						}
					}
					if(retVal == Constants.SUCCESSFUL_OPERATION){
						vObj.setSmsAlertStatus(1);
					}else{
						vObj.setSmsAlertStatus(2);
					}
					isSMSSent = true;
					retVal =  getAdfAlertsEmailDao().doUpdateSMSStatus(vObj);
				}else{
					isSMSSent = true;
				}
			}catch(RuntimeCustomException rex){
				isSMSSent = true;
				isSMSErrorOccured = true;
				exceptionCode = rex.getCode();
				logger.info("Exception in getting the ADF Alert SMS Service.", rex);
			}catch(Exception e){
				isSMSSent = true;
				isSMSErrorOccured = true;
				logger.info("Exception in getting the ADF Alert SMS Service.", e);
			}
		}
	}	
	
	
	public int doSendSMS(ADFAlertsEmailVb vObj, ArrayList<ADFAlertsEmailVb> alertsList){
		ExceptionCode exceptionCode;
		exceptionCode = doPrepareSMSFile(vObj, alertsList);
		String jdbcUrl = "jdbc:oracle:thin:@"+smsStatusCheckHostName+":"+smsStatusCheckPort+":"+smsStatusCheckServiceName;
		if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
			int retVal = getAdfAlertsEmailDao().getCheckSMSStats(smsStatusCheckUserName, smsStatusCheckPassword, jdbcUrl, exceptionCode);
			if(retVal != Constants.SUCCESSFUL_OPERATION){
				return Constants.ERRONEOUS_OPERATION;
			}
		}else{
			return Constants.ERRONEOUS_OPERATION;
		}
		return Constants.SUCCESSFUL_OPERATION;
	}
	
	public ExceptionCode doPrepareSMSFile(ADFAlertsEmailVb vObject, List<ADFAlertsEmailVb> alertsList){
		FileWriter fwCtrl = null;
		PrintWriter outCtrl = null;
		File fileCtrl = null;
		int successCount = 0;
		int failedCount = 0;
		int yetProcessCount = 0;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			String fileName = vObject.getCountry()+"_"+vObject.getLeBook()+"_"+vObject.getBusinessDate()+"_"+vObject.getSmsSequenceId()+".xml";
			fileCtrl = new File(filePath+fileName);
			if (!fileCtrl.exists()) {
				fileCtrl.createNewFile();
			}
			ArrayList<String> arrayList = new ArrayList<String>();
			for(ADFAlertsEmailVb vObj : alertsList){
				if(vObj.getAcquisitionStatus().equalsIgnoreCase("COMP")){
					successCount++;
				}else if(vObj.getAcquisitionStatus().equalsIgnoreCase("YTP")){
					yetProcessCount++;
				}else if(vObj.getAcquisitionStatus().endsWith("ERR")){
					failedCount++;
				}
				if(!arrayList.contains(vObj.getMobileNo()))
					arrayList.add(vObj.getMobileNo());
			}
			fwCtrl = new FileWriter(fileCtrl.getAbsoluteFile());
			StringBuffer srtBuff = new StringBuffer();
			outCtrl = new PrintWriter(fwCtrl);
			srtBuff.append("<?xml version=\"1.0\" encoding=\"UTF-8\" ?>");
			srtBuff.append("<xml_request name=\"sms_send\" >");
			srtBuff.append("<xml_user lgn=\"claude\" pwd=\"123\"/>");
			for(int idx = 0; idx < arrayList.size(); idx++){
				srtBuff.append("<sms sms_id=\""+vObject.getCountry()+vObject.getLeBook()+vObject.getSmsSequenceId()+idx+"\" number=\""+arrayList.get(idx)+"\" source_number=\"\" ");
				srtBuff.append("sms_title=\"Ext Summary\"> \n"+yetProcessCount+" - Templates Yet to Process\n "+failedCount+" - Templates Failed \n "+successCount+" - Templates Succeeded");
			}
			srtBuff.append("\n</sms>");
			srtBuff.append("\n</xml_request>");
			outCtrl.write(srtBuff.toString());
			outCtrl.flush();
			outCtrl.close();
			fwCtrl.close();
			logger.info("SMS XML File creted");
			int retVal = doSentSMSFileThrewFTP(fileName);
			if(retVal != Constants.SUCCESSFUL_OPERATION){
				return CommonUtils.getResultObject("ADF SMS ", Constants.ERRONEOUS_OPERATION, "ADF_Process", "");
			}
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(arrayList);
			
			return exceptionCode;
		}catch (IOException e) {
			e.printStackTrace();
			return CommonUtils.getResultObject("ADF SMS ", Constants.ERRONEOUS_OPERATION, "ADF_Process", "");
		}
	}
	public int doSentSMSFileThrewFTP(String fileName){
		FTPClient ftpClient = null;
		try {

    		ftpClient = getConnection();
    		logger.info("SMS Host Name["+getSmsGateWayHostName()+"]  Port ["+getSmsGateWayPort()+"] User Name ["+getSmsGateWayUserName()+"] PWD ["+getSmsGateWayPassword()+"]");
        	ftpClient.connect(getSmsGateWayHostName(), Integer.parseInt(getSmsGateWayPort()));
        	boolean response = ftpClient.login(getSmsGateWayUserName(), getSmsGateWayPassword());
        	if(!response){
        		ftpClient.disconnect();
        	}
        	logger.info("The FTP Connection successfully.");
        	String filePath = System.getProperty("java.io.tmpdir");
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			File firstLocalFile = new File(filePath+fileName);
			InputStream inputStream = new FileInputStream(firstLocalFile);
			boolean done = ftpClient.storeFile(fileName, inputStream);
			inputStream.close();
			if (done) {
				logger.info("The first file is uploaded successfully.");
			}
			inputStream.close(); //close the io streams
	        ftpClient.disconnect();
		} catch (IOException ex) {
			logger.info("Error: " + ex.getMessage());
			ex.printStackTrace();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			try {
				if (ftpClient.isConnected()) {
					ftpClient.logout();
					ftpClient.disconnect();
				}
			} catch (IOException ex) {
				ex.printStackTrace();
				return Constants.ERRONEOUS_OPERATION;
			}
		}
		return Constants.SUCCESSFUL_OPERATION;
	}
	public FTPClient getConnection() throws IOException {
		FTPClient ftpClient= new FTPClient();
		FTPClientConfig conf = new FTPClientConfig("WINDOWS");
		conf.setServerTimeZoneId("Africa/Nairobi");
		ftpClient.configure(conf);
        return ftpClient;
    }
	public void checkSMSStatus(){
		
	}
	@Override
	protected AbstractDao<ADFAlertsEmailVb> getScreenDao() {
		return null;
	}
	@Override
	protected void setAtNtValues(ADFAlertsEmailVb object) {
	}
	@Override
	protected void setVerifReqDeleteType(ADFAlertsEmailVb object) {
	}
	public JavaMailSenderImpl getJavaMailSender() {
		return javaMailSender;
	}
	public void setJavaMailSender(JavaMailSenderImpl javaMailSender) {
		this.javaMailSender = javaMailSender;
	}
	public VelocityEngine getVelocityEngine() {
		return velocityEngine;
	}
	public void setVelocityEngine(VelocityEngine velocityEngine) {
		this.velocityEngine = velocityEngine;
	}
	public ADFAlertsEmailDao getAdfAlertsEmailDao() {
		return adfAlertsEmailDao;
	}
	public void setAdfAlertsEmailDao(ADFAlertsEmailDao adfAlertsEmailDao) {
		this.adfAlertsEmailDao = adfAlertsEmailDao;
	}
	public String getSmsGateWayHostName() {
		return smsGateWayHostName;
	}
	public void setSmsGateWayHostName(String smsGateWayHostName) {
		this.smsGateWayHostName = smsGateWayHostName;
	}
	public String getSmsGateWayPort() {
		return smsGateWayPort;
	}
	public void setSmsGateWayPort(String smsGateWayPort) {
		this.smsGateWayPort = smsGateWayPort;
	}
	public String getSmsGateWayUserName() {
		return smsGateWayUserName;
	}
	public void setSmsGateWayUserName(String smsGateWayUserName) {
		this.smsGateWayUserName = smsGateWayUserName;
	}
	public String getSmsGateWayPassword() {
		return smsGateWayPassword;
	}
	public void setSmsGateWayPassword(String smsGateWayPassword) {
		this.smsGateWayPassword = smsGateWayPassword;
	}
	public String getSmsStatusCheckHostName() {
		return smsStatusCheckHostName;
	}
	public void setSmsStatusCheckHostName(String smsStatusCheckHostName) {
		this.smsStatusCheckHostName = smsStatusCheckHostName;
	}
	public String getSmsStatusCheckPort() {
		return smsStatusCheckPort;
	}
	public void setSmsStatusCheckPort(String smsStatusCheckPort) {
		this.smsStatusCheckPort = smsStatusCheckPort;
	}
	public String getSmsStatusCheckUserName() {
		return smsStatusCheckUserName;
	}
	public void setSmsStatusCheckUserName(String smsStatusCheckUserName) {
		this.smsStatusCheckUserName = smsStatusCheckUserName;
	}
	public String getSmsStatusCheckPassword() {
		return smsStatusCheckPassword;
	}
	public void setSmsStatusCheckPassword(String smsStatusCheckPassword) {
		this.smsStatusCheckPassword = smsStatusCheckPassword;
	}
	public String getSmsStatusCheckServiceName() {
		return smsStatusCheckServiceName;
	}
	public void setSmsStatusCheckServiceName(String smsStatusCheckServiceName) {
		this.smsStatusCheckServiceName = smsStatusCheckServiceName;
	}
	protected String getMailBody(String email, List<ADFAlertsEmailVb> listAlerts){
		String even ="background-color: #fff; padding: 5px; text-align: left; border: 1px solid black;border-collapse: collapse;";
		String odd = "background-color: #eee; padding: 5px; text-align: left; border: 1px solid black;border-collapse: collapse;";
		String rows = "";
		for(int Ctr=1; Ctr < listAlerts.size(); Ctr++){
			ADFAlertsEmailVb vObject = listAlerts.get(Ctr);
			String classStyle = even;
			if(Ctr%2 ==0)
				classStyle = even;
			else
				classStyle = odd;
			
			rows = rows + "<tr>";
			/*rows = rows + "<td class='"+classStyle+"' >"+vObject.getCountry()+"</td>";
			rows = rows + "<td class='"+classStyle+"' >"+vObject.getLeBook()+"</td>";
			rows = rows + "<td class='"+classStyle+"' >"+vObject.getBusinessDate()+"</td>";*/
			rows = rows + "<td class='"+classStyle+"' >"+vObject.getTemplateName()+"</td>";
			rows = rows + "<td class='"+classStyle+"' >"+vObject.getAcquisitionStatus()+"</td>";
			rows = rows + "<td class='"+classStyle+"' >"+vObject.getMaxRecords()+"</td>";
			rows = rows + "</tr>";
		}
		String body ="<!DOCTYPE html>"+
				" <html>"+
				" <body>"+
				" <br>"+
				" <table style = 'width:80%; border: 1px solid black; border-collapse: collapse;'>               "+
				"<tr>"+
				/*"<th style ='background-color: #1E8B75;color: white; padding: 5px;text-align: center; border: 1px solid black;border-collapse: collapse;'>Country</th>"+
				"<th style ='background-color: #1E8B75;color: white; padding: 5px;text-align: center; border: 1px solid black;border-collapse: collapse;'>LE Book</th>"+
				"<th style ='background-color: #1E8B75;color: white; padding: 5px;text-align: center; border: 1px solid black;border-collapse: collapse;'>Business Date</th>"+*/
				"<th style ='background-color: #1E8B75;color: white; padding: 5px;text-align: center; border: 1px solid black;border-collapse: collapse;'>Template Name</th>"+
				"<th style ='background-color: #1E8B75;color: white; padding: 5px;text-align: center; border: 1px solid black;border-collapse: collapse;'>Status</th>"+
				"<th style ='background-color: #1E8B75;color: white; padding: 5px;text-align: center; border: 1px solid black;border-collapse: collapse;'>Record Count</th>"+
				"</tr>"+
				rows+
				" </table>"+
				" <br>"+
				" <br>"+
				" </body>"+
				" </html>";
		body = body + "<br/>"+
		  "<br/>" +
		  "<br/>" +
		  "<br/>" +
		  "This is automated E-mail generated by Vision, as part of its regular Report Schedule.<br/>" +
		  "<br/>" +
		  "For any further queries, please E-mail to "+email+" <br/> <br/> <br/> <br/> <br/>";
		return body;
	}
}
