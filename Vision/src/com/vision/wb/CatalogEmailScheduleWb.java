package com.vision.wb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.log4j.Logger;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.ui.velocity.VelocityEngineUtils;

import com.google.common.io.Files;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.SftpATTRS;
import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.BuildSchedulesDao;
import com.vision.dao.CatalogScheduleReportDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.CreateCsv;
import com.vision.util.ExcelExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.BuildSchedulesVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ScheduleReportVb;
import com.vision.vb.VisionUsersVb;

public class CatalogEmailScheduleWb extends AbstractWorkerBean<ScheduleReportVb> implements ApplicationContextAware{
	public static Logger logger = Logger.getLogger(CatalogEmailScheduleWb.class);
	private JavaMailSenderImpl javaMailSender;
	private VisionUsersDao visionUsersDao;
	private CatalogScheduleReportDao catalogScheduleReportDao;
	private BuildSchedulesDao buildSchedulesDao;
	public ApplicationContext applicationContext;
	private VelocityEngine velocityEngine;
	private String iePath;
	private String imageFolder;
	private String tomcatServerPort;
	private String host;
	private String port;
	public static String username;
	public static String password;
	
	boolean securedFtp = false;
    private String hostName = "";
    private String ftpUserName = "";
    private String ftpPassword = "";
    private int ftpPort = 22;
    
    private String timezoneId;
    private String serverType;
    private int fileType = 2;
    private String saveReportFolderWise = "N";
    private String saveReportFolderName = "";
    
    String emailSavePath = "";
    String sftpWorkingDir = "/home/vision/app/SaveReports/";
    
    
	public void sendEmail(){
		List<ScheduleReportVb> scheduleList = null;
		VisionUsersVb vObje = new VisionUsersVb();
		String currentUser = getCommonDao().findVisionVariableValue("SYSTEM_USER_ID");
		if(currentUser == null){
			logger.error("Error: System User is null");
			return;
		}
		String fileSize = getCommonDao().findVisionVariableValue("MAXIMUM_FILE_EXPORT_SIZE");
		
		String sftpWorkingDir1 = getCommonDao().findVisionVariableValue("VISION_EMAIL_FTP_FILE_PATH"); // Email - Save path
		if(ValidationUtil.isValid(sftpWorkingDir1))
			sftpWorkingDir = sftpWorkingDir1;
		String saveReportFolderWise1 = getCommonDao().findVisionVariableValue("VISION_EMAIL_SAVE_FOLDER_WISE"); // Email Save folder wise(Date)
		if(ValidationUtil.isValid(saveReportFolderWise1)){
			saveReportFolderWise = saveReportFolderWise1;
		}
		String subjectWithPromptDetails = getCommonDao().findVisionVariableValue("EMAIL_SUBJECT_WITH_DETAILS"); // Email - Subject with Prompts
		saveReportFolderName = getCatalogScheduleReportDao().getCurrentDate();

		
		
		if(fileSize == null)
			fileSize = "10";
		VisionUsersVb systemUser = null;
		vObje.setVisionId(Integer.parseInt(currentUser));
		vObje.setVerificationRequired(false);
		vObje.setRecordIndicator(0);
		vObje.setUserStatus(0);
		List<VisionUsersVb> result = getVisionUsersDao().getQueryPopupResults(vObje);
		if(result != null && !result.isEmpty()){
			systemUser = result.get(0);
		}
		if(systemUser == null){
			logger.error("Error: System User is null");
			return;
		}
		SessionContextHolder.setContext(systemUser);
		scheduleList = getCatalogScheduleReportDao().getCatalogScheduleReports();
		BuildSchedulesVb lbuildSchedulesVb = new BuildSchedulesVb();
		lbuildSchedulesVb.setBuild("DLYFEEDS");
		lbuildSchedulesVb.setBuildScheduleStatus("E");
		lbuildSchedulesVb.setVerificationRequired(false);

		List<BuildSchedulesVb> lResult = getBuildSchedulesDao().getQueryResults(lbuildSchedulesVb, 0);
		if(scheduleList!=null && scheduleList.size()>0 && lResult != null && lResult.size() <=0 ){
			List<EmailSender> threads = new ArrayList<EmailSender>(scheduleList.size());
			for(ScheduleReportVb vObj : scheduleList){
				vObj.setEmailFrom(systemUser.getUserEmailId());
				vObj.setVisionId(systemUser.getVisionId());
				vObj.setFileSize(fileSize);
				EmailSender fetcher = new EmailSender(vObj);
				threads.add(fetcher);
				logger.error("INFO: Starting the Email Schedule User Id: "+vObj.getUserId()+" Report Id:"+vObj.getReportId());
				new Thread(fetcher).start();
			}
			long Count = 0;
			for(EmailSender es:threads){
				long count = 0;
				while(!es.isEmailSent){
					//If Count is more than 200
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					count++;
					if(count > 3){
						es.vObj.setEmailStatus("E");
						getCatalogScheduleReportDao().updateReportScheduRecord(es.vObj, false);
						logger.error("INFO: Error  sending the the Email Schedule User Id: "+es.vObj.getUserId()+" Report Id:"+es.vObj.getReportId());
//						logger.error("Unable to schedule Email for the report :"+ es.toString());
						Count++;
						break;
					}
				Count++;
				}
			}
			for(ScheduleReportVb vObj : scheduleList){
				if(ValidationUtil.isValid(vObj.getBurstId()) && !"A".equalsIgnoreCase(vObj.getScheduleType()) && (Count > 1))
					getCatalogScheduleReportDao().updateReportScheduRecord(vObj, true);
			}
		}
		
	}
	class EmailSender implements Runnable {
		boolean isEmailSent = false;
		boolean isErrorOccured = false;
		ExceptionCode exceptionCode;
		ScheduleReportVb vObj;
		public EmailSender(ScheduleReportVb scheduleReportVb){
			this.vObj = scheduleReportVb;
		}
		public void run() {
			try{
				getCatalogScheduleReportDao().updateReportScheduStatus(vObj, "I");
				exceptionCode = doSendEmail(vObj);
				getCatalogScheduleReportDao().updateReportScheduStatus(vObj, "E");
				if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
					vObj.setEmailStatus("S");
					getCatalogScheduleReportDao().updateReportScheduStatus(vObj, "E");
				}else{
					vObj.setEmailStatus("E");
				}
				if(!"A".equalsIgnoreCase(vObj.getScheduleType())){
					exceptionCode = getCatalogScheduleReportDao().updateReportScheduRecord(vObj, false);
				}else{
					exceptionCode = getCatalogScheduleReportDao().updateReportScheduRecord(vObj, false);
				}	
				isEmailSent = true;
				if(vObj.getEmailStatus().equalsIgnoreCase("S")){
					int retVal = 0;
					if("A".equalsIgnoreCase(vObj.getScheduleType())){
						retVal = getCatalogScheduleReportDao().doUpdateSchedulefortAdhocAppr(vObj);
					}
					if(retVal!=Constants.SUCCESSFUL_OPERATION){
						logger.error("Error while Updating ADHOC Report ");
					}
					List<ScheduleReportVb> collTemp = getCatalogScheduleReportDao().getQueryResultsForAudit(vObj,0);
					if(collTemp!=null && collTemp.size() > 0){
						vObj = collTemp.get(0);	
					}
					retVal = getCatalogScheduleReportDao().InsetAuditTrialData(vObj, false);
					if(retVal!=Constants.SUCCESSFUL_OPERATION){
						logger.error("Error while inserting into rs_Schedule Audit");
					}
				}else if(vObj.getEmailStatus().equalsIgnoreCase("E")){
					int retVal =  getCatalogScheduleReportDao().doUpdateErrorCount(vObj);
					
					int errorCount = getCatalogScheduleReportDao().getErrorCount(vObj);
					
					int limitCount = getCatalogScheduleReportDao().getReportSuiteErrorCount();
					
					if(errorCount > limitCount)
						retVal = getCatalogScheduleReportDao().InsetAuditTrialData(vObj, true);
					if(retVal!=Constants.SUCCESSFUL_OPERATION){
						logger.error("Error inserting into rs_Schedule Audit After Error Reches Error Count 100 ");
					}
				}
				isEmailSent = true;
			}catch(RuntimeCustomException rex){
				isEmailSent = true;
				isErrorOccured = true;
				exceptionCode = rex.getCode();
				logger.error("Exception in getting the Email Schedule.", rex);
			}catch(Exception e){
				isEmailSent = true;
				isErrorOccured = true;
				logger.error("Exception in getting the Email Schedule.", e);
			}
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			sb.append("isEmailSent : ").append(isEmailSent).append(", isErrorOccured: ").append(isErrorOccured)
			.append(", Report Id").append(vObj.getReportId()).append(vObj.getEmailTo());
			return sb.toString();
		}
	}
	
	public ExceptionCode doSendEmail(ScheduleReportVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			exceptionCode = executeProcedure(vObject, vObject.getVisionId());
			if("E".equalsIgnoreCase(vObject.getScheduleMethod())){
				if(exceptionCode.getErrorCode() == Constants.NO_RECORDS_FOUND){
					if(ValidationUtil.isValid(vObject.getBlankReportFlag()) && "Y".equalsIgnoreCase(vObject.getBlankReportFlag())){
						MimeMessagePreparator msg = prepareEmail(exceptionCode, vObject);
						getJavaMailSender().send(msg);
	//						prepareAndSendMail(exceptionCode, vObject);
					}
					exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
				}else if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
	//				prepareAndSendMail(exceptionCode, vObject);
					MimeMessagePreparator msg = prepareEmail(exceptionCode, vObject);
					getJavaMailSender().send(msg);
					exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
				}
			}
		}catch (MailAuthenticationException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return exceptionCode;
	}
	public DataSource createDataSource(final File lfile, final String fileName, final String contentType){
	   	return new DataSource() {
			public InputStream getInputStream() throws IOException {
				return new FileInputStream(lfile);
			}
			public OutputStream getOutputStream() {
				throw new UnsupportedOperationException("Read-only javax.activation.DataSource");
			}
			public String getContentType() {
				return contentType;
			}
			public String getName() {
				return fileName;
			}
		};
   }
	protected String getMailBody(String email){
		String body = "<br/>"+
		  "<br/>" +
		  "This is automated E-mail generated by Vision, as part of its regular Report Schedule.<br/>" +
		  "<br/>" +
		  "For any further queries, please E-mail to "+email;
		return body;
	}
	private String getPromptValue(ScheduleReportVb rScheduleVb,int index){
		switch (index){
			case 0:
				return rScheduleVb.getPromptValue1();
			case 1:
				return rScheduleVb.getPromptValue2();
			case 2:
				return  rScheduleVb.getPromptValue3();
			case 3:
				return rScheduleVb.getPromptValue4();
			default:
				return  rScheduleVb.getPromptValue5();
		}
	}
	private String getPromptDesc(ScheduleReportVb rScheduleVb,int index){
		switch (index){
			case 0:
				return rScheduleVb.getPromptValue1Desc();
			case 1:
				return rScheduleVb.getPromptValue2Desc();
			case 2:
				return  rScheduleVb.getPromptValue3Desc();
			case 3:
				return rScheduleVb.getPromptValue4Desc();
			default:
				return  rScheduleVb.getPromptValue5Desc();
		}
	}
	public ExceptionCode executeProcedure(ScheduleReportVb rScheduleVb, long visionId){
		ExceptionCode exceptionCode = null;
		List<ColumnHeadersVb> columnHeaders = null;
		String sessionId = "SC"+rScheduleVb.getReportId()+""+rScheduleVb.getScheduleSequenceNo();
		String currenD = getCatalogScheduleReportDao().getSystemDate();
		String currentDateTime = currenD.replaceAll(":", ".");
		try{
//			System.out.println(rScheduleVb.getCatalogQuery());
//			logger.info("Beofre Replace Query : "+rScheduleVb.getCatalogQuery());
			PromptTreeVb promptTreeNew = getCatalogScheduleReportDao().callProcToReplaceCatalogQueryValues(rScheduleVb.getReportDescription(), rScheduleVb.getCatalogId(), 
					rScheduleVb.getUserId(), rScheduleVb.getCatalogQuery());
//			logger.info("After Replace Query : "+pro =mptTreeNew.getTableName());
			rScheduleVb.setCatalogQuery(promptTreeNew.getTableName());
			PromptTreeVb promptTree = getCatalogScheduleReportDao().createTempTableWithQuery(rScheduleVb, sessionId);
			columnHeaders = (List<ColumnHeadersVb>) getCatalogScheduleReportDao().getCatalogColumnHeaders(promptTree);
			/*Changes for multiple format type*/
			String[] formatType = rScheduleVb.getFormatType().split("-");
			int fomratCount = formatType.length;
			String[] fileNames = new String[2];
			StringBuffer promptsInformation = new StringBuffer();
			if(fomratCount > 0){
				promptsInformation.append(currentDateTime);
				for(int i = 0;i < fomratCount;i++){
					if("E".equalsIgnoreCase(formatType[i])){
						exceptionCode = listExportToXls(promptTree, columnHeaders, rScheduleVb, sessionId, currentDateTime);
						fileNames[i]= rScheduleVb.getReportDescription()+"_"+promptsInformation+".xlsx";
					}else if("C".equalsIgnoreCase(formatType[i])){
						exceptionCode = exportListDataToCSV(promptTree, columnHeaders, rScheduleVb, sessionId, currentDateTime);
						fileNames[i]= rScheduleVb.getReportDescription()+"_"+promptsInformation+".csv";
					}
				}
				try{
					getCatalogScheduleReportDao().callProcToCleanUpTables(rScheduleVb, sessionId);
				}catch(Exception e){
					//Do Nothing
				}
				if("S".equalsIgnoreCase(rScheduleVb.getScheduleMethod())){
					if(isSecuredFtp())
						exceptionCode = sendToSFTPServer(fileNames);
					else
						exceptionCode = sendToFtpServer(fileNames);
				}
			}
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				logger.error("Scheduler Exception " + exceptionCode.getErrorMsg());
				return exceptionCode;
			}
		
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		exceptionCode.setOtherInfo(rScheduleVb);
		return exceptionCode;
	}
	@Override
	protected AbstractDao<ScheduleReportVb> getScreenDao() {
		return null;
	}
	@Override
	protected void setAtNtValues(ScheduleReportVb object) {
	}
	@Override
	protected void setVerifReqDeleteType(ScheduleReportVb object) {
	}
	public VisionUsersDao getVisionUsersDao() {
		return visionUsersDao;
	}
	public void setVisionUsersDao(VisionUsersDao visionUsersDao) {
		this.visionUsersDao = visionUsersDao;
	}
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}
	public boolean findRowAndColumnSpan(List<ColumnHeadersVb> columnHeaders){
		for(ColumnHeadersVb headersVb: columnHeaders){
			if(headersVb.getColspan() !=0 || headersVb.getRowspan() != 0){
				return true;
			}
		}
		return false;
	}
	public BuildSchedulesDao getBuildSchedulesDao() {
		return buildSchedulesDao;
	}
	public void setBuildSchedulesDao(BuildSchedulesDao buildSchedulesDao) {
		this.buildSchedulesDao = buildSchedulesDao;
	}

	public String getIePath() {
		return iePath;
	}
	public void setIePath(String iePath) {
		this.iePath = iePath;
	}
	public String getImageFolder() {
		return imageFolder;
	}
	public void setImageFolder(String imageFolder) {
		this.imageFolder = imageFolder;
	}
	public String getTomcatServerPort() {
		return tomcatServerPort;
	}
	public void setTomcatServerPort(String tomcatServerPort) {
		this.tomcatServerPort = tomcatServerPort;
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
	public String getHost() {
		return host;
	}
	public void setHost(String host) {
		this.host = host;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	/*Deepak addded code*/
	public static class PopupAuthenticator extends Authenticator 
	{
		public PasswordAuthentication getPasswordAuthentication() 
		{
			String  authUserName = username;//"Sunoida@middleeastbank.ir"; 
			String authPassWord = password;//"Sunoida123";
			logger.error(" authUserName : "+ authUserName);
			logger.error(" authPassWord : "+ authPassWord);
			return new PasswordAuthentication(authUserName, authPassWord);
		}
	}
	public ExceptionCode prepareAndSendMail(ExceptionCode exceptionCode, ScheduleReportVb vObject) throws Exception {
	try{
			String[] fileNames = new String[3];
			String[] extension = new String[3];
			String[] contentType = new String[3];
			ReportsWriterVb vObj = null;
			Map<String , Object> map = new HashMap<String, Object>();
			String msgBody = "";
			vObj = (ReportsWriterVb) exceptionCode.getOtherInfo();
			Session session =   null;
		    Properties props = System.getProperties ();
		    props.put ("mail.smtp.port", ""+getPort());
		    String host = ""+getHost();
		    props.put ("mail.smtp.host", host);
		    Authenticator auth = new PopupAuthenticator();
		    session = Session.getDefaultInstance (props, auth);
		    String[] formatType = vObject.getFormatType().split("-");
			int fomratCount = formatType.length;
			for(int i = 0;i < fomratCount;i++){
				String filePath = System.getProperty("java.io.tmpdir");
				if(!ValidationUtil.isValid(filePath)){
					filePath = System.getenv("TMP");
				}
				if(ValidationUtil.isValid(filePath)){
					filePath = filePath + File.separator;
				}
				if("P".equalsIgnoreCase(formatType[i])){
					extension[i] = ".pdf";
				}else if("E".equalsIgnoreCase(formatType[i])){
					extension[i] = ".xlsx";
				}else{
					extension[i] = ".csv";
				}
//				File lFile =new File(filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+extension[i]);
				File lFile =new File(filePath + ValidationUtil.encode(vObject.getReportDescription())+"_"+vObject.getUserId()+"_"+vObject.getScheduleSequenceNo()+extension[i]);
				long fileSizeInKB = 0;
				long fileSizeInMB = 0;
				if(lFile.exists()){
					long fileSizeInBytes = lFile.length();
					// Convert the bytes to Kilobytes (1 KB = 1024 Bytes)
					fileSizeInKB = fileSizeInBytes / 1024;
					// Convert the KB to MegaBytes (1 MB = 1024 KBytes)
					fileSizeInMB = fileSizeInKB / 1024;						
				}
				if(fileSizeInMB > Long.parseLong(vObject.getFileSize())){
					File renameTo=new File(filePath+vObj.getReportTitle()+extension[i]);
			    	 if(renameTo.exists()){
			    		 renameTo.delete();
			    		 renameTo.createNewFile();
			    	 }
			    	 Files.move(lFile, renameTo);	    	 
			    	 String zipFileName = filePath+"\\"+vObj.getReportTitle()+".zip";
			    	//create ZipOutputStream to write to the zip file
		            FileOutputStream fos = new FileOutputStream(zipFileName);
		            ZipOutputStream zos = new ZipOutputStream(fos);
		            //add a new Zip Entry to the ZipOutputStream
		            ZipEntry ze = new ZipEntry(renameTo.getName());
		            zos.putNextEntry(ze);
		            //read the file and write to ZipOutputStream
		            FileInputStream fis = new FileInputStream(renameTo);
		            byte[] buffer = new byte[1024];
		            int len;
		            while ((len = fis.read(buffer)) > 0) {
		                zos.write(buffer, 0, len);
		            }
		            //Close the zip entry to write to zip file
		            zos.closeEntry();
		            //Close resources
		            zos.close();
		            fis.close();
		            fos.close();				
		            extension[i] = ".zip";
		            contentType[i] = "application/zip";
		            fileNames[i] = zipFileName;
				}else{
					if("P".equalsIgnoreCase(formatType[i])){
						extension[i] = ".pdf";
						contentType[i] = "application/pdf";
					}else if("E".equalsIgnoreCase(formatType[i])){
						extension[i] = ".xlsx";
						contentType[i] = "application/excel";
					}else if("C".equalsIgnoreCase(formatType[i])){
						extension[i] = ".csv";
						contentType[i] = "application/text";
					}
//					fileNames[i] = filePath + ValidationUtil.encode(vObject.getReportDescription())+"_"+vObject.getUserId()+extension[i];
					fileNames[i] = filePath + ValidationUtil.encode(vObject.getReportDescription())+"_"+vObject.getUserId()+"_"+vObject.getScheduleSequenceNo()+extension[i];
				}
			}
			
			MimeMessage message = new MimeMessage (session);
			message.setFrom (new InternetAddress (vObject.getEmailFrom()));
		    if(ValidationUtil.isValid(vObject.getEmailTo())){
				message.addRecipient(Message.RecipientType.TO,new InternetAddress(vObject.getEmailTo()));
			}
		    if(ValidationUtil.isValid(vObject.getEmailCc())){
		    	String[] ccIds = vObject.getEmailCc().split(";");
		    	InternetAddress[] ccAddress = new InternetAddress[ccIds.length];
		    	int counter = 0;
		    	for (String recipient : ccIds) {
		    		ccAddress[counter] = new InternetAddress(recipient.trim());
		    	    counter++;
		    	}
		    	message.setRecipients(Message.RecipientType.CC, ccAddress);
		    }
		    map.put("emailScheduler", vObject);
		    msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_REPORT_SCHEDULEMEB.vm", map);
			
			if(exceptionCode.getErrorCode() == Constants.NO_RECORDS_FOUND){
				msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_EMPTY_REPORT_SCHEDULEMEB.vm", map);
			}
			
			message.setSentDate(new Date());
			message.setSubject(vObject.getReportDescription());
			BodyPart messageBodyPart = new MimeBodyPart();
		    messageBodyPart.setText(msgBody);
		    Multipart multipart = new MimeMultipart();
		    multipart.addBodyPart(messageBodyPart);
		    for (String str : fileNames) {
		    	if(ValidationUtil.isValid(str)){
		    		messageBodyPart = new MimeBodyPart();
			        DataSource source = new FileDataSource(str);
			        messageBodyPart.setDataHandler(new DataHandler(source));
			        messageBodyPart.setFileName(source.getName().replaceAll("%20", ""));
			        multipart.addBodyPart(messageBodyPart);
		    	}
		    }
		    message.setContent(multipart);
		    Transport.send (message);
		    System.out.println("Mail sent Successfully");
		    exceptionCode.setErrorMsg("Mail sent Successfully");
		    exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		}
		catch (MailAuthenticationException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return exceptionCode;
 	}
	private MimeMessagePreparator prepareEmail(final ExceptionCode exceptionCode, final ScheduleReportVb vObject){
		MimeMessagePreparator msg = new MimeMessagePreparator(){
			public void prepare(MimeMessage mimeMessage) throws Exception {
				String[] fileName = new String[25];
				String[] extension = new String[25];
				String[] contentType = new String[25];
				ScheduleReportVb subjectBodyVb = new ScheduleReportVb();
				Map<String , Object> map = new HashMap<String, Object>();
				String msgBody = "";
				String[] formatType = vObject.getFormatType().split("-");
				int fomratCount = formatType.length;
				if(exceptionCode.getErrorCode() == Constants.NO_RECORDS_FOUND){
					fomratCount = 0;
				}
				for(int i = 0;i < fomratCount;i++){
					String filePath = System.getProperty("java.io.tmpdir");
					if(!ValidationUtil.isValid(filePath)){
						filePath = System.getenv("TMP");
					}
					if(ValidationUtil.isValid(filePath)){
						filePath = filePath + File.separator;
					}
					if("P".equalsIgnoreCase(formatType[i])){
						extension[i] = ".pdf";
					}else if("E".equalsIgnoreCase(formatType[i])){
						extension[i] = ".xlsx";
					}else{
						extension[i] = ".csv";
					}
					File lFile =new File(filePath + ValidationUtil.encode(vObject.getReportDescription())+"_"+vObject.getUserId()+"_"+vObject.getScheduleSequenceNo()+extension[i]);
					long fileSizeInKB = 0;
					long fileSizeInMB = 0;
					if(lFile.exists()){
						long fileSizeInBytes = lFile.length();
						// Convert the bytes to Kilobytes (1 KB = 1024 Bytes)
						fileSizeInKB = fileSizeInBytes / 1024;
						// Convert the KB to MegaBytes (1 MB = 1024 KBytes)
						fileSizeInMB = fileSizeInKB / 1024;						
					}
					if(fileSizeInMB > Long.parseLong(vObject.getFileSize())){
						File renameTo=new File(filePath+vObject.getReportDescription()+extension[i]);
				    	 if(renameTo.exists()){
				    		 renameTo.delete();
				    		 renameTo.createNewFile();
				    	 }
				    	 Files.move(lFile, renameTo);	    	 
				    	 String zipFileName = filePath+"\\"+vObject.getReportDescription()+".zip";
				    	//create ZipOutputStream to write to the zip file
			            FileOutputStream fos = new FileOutputStream(zipFileName);
			            ZipOutputStream zos = new ZipOutputStream(fos);
			            //add a new Zip Entry to the ZipOutputStream
			            ZipEntry ze = new ZipEntry(renameTo.getName());
			            zos.putNextEntry(ze);
			            //read the file and write to ZipOutputStream
			            FileInputStream fis = new FileInputStream(renameTo);
			            byte[] buffer = new byte[1024];
			            int len;
			            while ((len = fis.read(buffer)) > 0) {
			                zos.write(buffer, 0, len);
			            }
			            //Close the zip entry to write to zip file
			            zos.closeEntry();
			            //Close resources
			            zos.close();
			            fis.close();
			            fos.close();				
			            extension[i] = ".zip";
			            contentType[i] = "application/zip";
			            fileName[i] = zipFileName;
					}else{
						if("P".equalsIgnoreCase(formatType[i])){
							extension[i] = ".pdf";
							contentType[i] = "application/pdf";
						}else if("E".equalsIgnoreCase(formatType[i])){
							extension[i] = ".xlsx";
							contentType[i] = "application/excel";
						}else if("C".equalsIgnoreCase(formatType[i])){
							extension[i] = ".csv";
							contentType[i] = "application/text";
						}
						fileName[i] = filePath + ValidationUtil.encode(vObject.getReportDescription())+"_"+vObject.getUserId()+"_"+vObject.getScheduleSequenceNo()+extension[i];
					}
					
				}
				
				MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true, "UTF-8");
				message.setFrom(vObject.getEmailFrom());
				if(ValidationUtil.isValid(vObject.getEmailTo())){
					String[] ids = vObject.getEmailTo().split(";");
					message.setTo(ids);
				}
				if(ValidationUtil.isValid(vObject.getEmailCc())){
					String[] ids = vObject.getEmailCc().split(";");
					message.setCc(ids);
				}
				map.put("emailScheduler", vObject);
				msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_CATALOG_SCHEDULE.vm", map);
				
				if(exceptionCode.getErrorCode() == Constants.NO_RECORDS_FOUND){
					msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_EMPTY_REPORT_SCHEDULEMEB.vm", map);
				}
				
				if(ValidationUtil.isValid(subjectBodyVb.getReportBody())){
					message.setText(subjectBodyVb.getReportBody(),true);
				}else{
					message.setText(msgBody,true);	
				}
				message.setSentDate(new Date());
				if(ValidationUtil.isValid(subjectBodyVb.getReportSubject())){
					String emailSubject = replaceSubjectValues(subjectBodyVb.getReportSubject(), vObject);
					logger.info("E-Mail Subject["+emailSubject+"]");
					message.setSubject(emailSubject);
				}else{
					message.setSubject(vObject.getReportDescription());	
				}
				//message.setSubject(vObject.getReportDescription());
				for(int i = 0;i < fomratCount;i++){
					FileSystemResource fips =  new FileSystemResource(fileName[i]);
					message.addAttachment(vObject.getReportDescription()+extension[i], fips, contentType[i]);	
				}
				
			}
		};
		return msg;
	}
	public String replaceSubjectValues(String subject, ScheduleReportVb vObject){
		if(subject.contains("#PROMPT_VALUE_1#")){
			subject = subject.replaceAll("#PROMPT_VALUE_1#",vObject.getPromptValue1Desc());
		}
		if(subject.indexOf("#PROMPT_VALUE_2#") > 0){
			subject = subject.replaceAll("#PROMPT_VALUE_2#",vObject.getPromptValue2Desc());
		}
		if(subject.indexOf("#PROMPT_VALUE_3#") > 0){
			subject = subject.replaceAll("#PROMPT_VALUE_3#",vObject.getPromptValue3Desc());
		}
		if(subject.indexOf("#PROMPT_VALUE_4#") > 0){
			subject = subject.replaceAll("#PROMPT_VALUE_4#",vObject.getPromptValue4Desc());
		}
		if(subject.indexOf("#PROMPT_VALUE_5#") > 0){
			subject = subject.replaceAll("#PROMPT_VALUE_5#",vObject.getPromptValue5Desc());
		}
		if(subject.indexOf("#PROMPT_VALUE_6#") > 0){
			subject = subject.replaceAll("#PROMPT_VALUE_6#",vObject.getPromptValue6Desc());
		}
		if(subject.indexOf("#SCHEDULE_START_DATE#") > 0){
			subject = subject.replaceAll("#SCHEDULE_START_DATE#",vObject.getScheduleStartDate());
		}
		if(subject.indexOf("#SCHEDULE_END_DATE#") > 0){
			subject = subject.replaceAll("#SCHEDULE_END_DATE#",vObject.getScheduleEndDate());
		}
		if(subject.indexOf("#SCHEDULE_TYPE#") > 0){
			String scheduleType = "Daily";
			if("H".equalsIgnoreCase(vObject.getScheduleType()))
				scheduleType = "Hourly";
			else if("D".equalsIgnoreCase(vObject.getScheduleType())) 
				scheduleType = "Daily";
			else if("W".equalsIgnoreCase(vObject.getScheduleType()))
				scheduleType = "Weekly";
			else if("M".equalsIgnoreCase(vObject.getScheduleType()))
				scheduleType = "Monthly";
			else if("A".equalsIgnoreCase(vObject.getScheduleType()))
				scheduleType = "One time";			
			
			subject = subject.replaceAll("#SCHEDULE_TYPE#",scheduleType);
		}
		return subject;
	}
	public CatalogScheduleReportDao getCatalogScheduleReportDao() {
		return catalogScheduleReportDao;
	}
	public void setCatalogScheduleReportDao(CatalogScheduleReportDao catalogScheduleReportDao) {
		this.catalogScheduleReportDao = catalogScheduleReportDao;
	}
	public ExceptionCode listExportToXls(PromptTreeVb promptTree , List<ColumnHeadersVb> columnHeaders, ScheduleReportVb rcReportVb, String sessionId
			, String currentDateTime){
		FileOutputStream fileOS = null;
		try{
			Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt); 
				colTyps.add(columnHeadersVb.getColType());
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
//			File lFile = new File(filePath+ValidationUtil.encode(rcReportVb.getReportName())+".xlsx");
			String filePath ="";
			filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			System.out.print("File Path:"+ filePath);
			
			File lFile = null;
			if("S".equalsIgnoreCase(rcReportVb.getScheduleMethod())){
				lFile = new File(filePath+rcReportVb.getReportDescription()+"_"+currentDateTime+".xlsx");
			}else{
				lFile = new File(filePath+ValidationUtil.encode(rcReportVb.getReportDescription())+"_"+rcReportVb.getUserId()+"_"+rcReportVb.getScheduleSequenceNo()+".xlsx");
			}
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();
			
			ExcelExportUtil.createTemplateFile(lFile);
			long min = 0;
			long max = ExcelExportUtil.MAX_FETCH_RECORDS;
			int rowNum = 0;
			boolean createHeadersAndFooters = true;
			String xmlData =  getCatalogScheduleReportDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			OPCPackage pkg = OPCPackage.open(new FileInputStream(lFile.getAbsolutePath()));
			XSSFWorkbook workbook = new XSSFWorkbook(pkg);
			SXSSFWorkbook workBook = new SXSSFWorkbook(workbook, 500);
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workbook);
			SXSSFSheet sheet = (SXSSFSheet)workBook.getSheetAt(workBook.getActiveSheetIndex());
			do{
				if((max % SpreadsheetVersion.EXCEL2007.getMaxRows())==0){
					rowNum = 6;
					sheet = (SXSSFSheet)workBook.createSheet();
					createHeadersAndFooters = true;
				}
				int headerCnt  = colTyps.size();
				//Add headers
				if(createHeadersAndFooters){
					ExcelExportUtil.writeHeadersForListData(sheet, columnHeaders, styls, rowNum, columnWidths);
					++rowNum;
				}
				rowNum = ExcelExportUtil.writeListData(sheet, colTyps, styls, xmlData, rowNum, columnWidths);
				
				if(createHeadersAndFooters){
					ExcelExportUtil.addImageAndAutoSizeColsForListData(workBook, sheet,null,headerCnt,rowNum, columnWidths);
				}
				createHeadersAndFooters = false;
				min = max;
				max += ExcelExportUtil.MAX_FETCH_RECORDS;
				xmlData =  getCatalogScheduleReportDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(xmlData));
			fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
		   if(workBook != null)
			    workBook.dispose();
		}catch (Exception e) {
			if(fileOS != null){
				try{fileOS.close();}catch(Exception ex){}
			}
			throw new RuntimeCustomException(e.getMessage());
		}
		
		return CommonUtils.getResultObject("", 1, "", "");
	}	
	
	public ExceptionCode exportListDataToCSV(PromptTreeVb promptTree , List<ColumnHeadersVb> columnHeaders, ScheduleReportVb rcReportVb, String sessionId, String currentDateTime){
		String csvSeparator = ",";
		String lineSeparator = "\n";
		PrintWriter out = null;
		FileWriter fw = null;
		long min = 0;
		long max = 5000;
		CreateCsv csv = new CreateCsv();
		try{
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + "\\";
			}
//			File lFile = new File(filePath+ValidationUtil.encode(rcReportVb.getReportDescription())+"_"+rcReportVb.getUserId()+"_"+rcReportVb.getScheduleSequenceNo()+".csv");
			File lFile = null;
			if("S".equalsIgnoreCase(rcReportVb.getScheduleMethod())){
				lFile = new File(filePath+rcReportVb.getReportDescription()+"_"+currentDateTime+".csv");
			}else{
				lFile = new File(filePath+ValidationUtil.encode(rcReportVb.getReportDescription())+"_"+rcReportVb.getUserId()+"_"+rcReportVb.getScheduleSequenceNo()+".csv");
			}
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();

			fw = new FileWriter(lFile);
			out = new PrintWriter(fw);

			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
				out.print(columnHeadersVb.getCaption().replaceAll("_", " "));
				out.print(csvSeparator);
				colTyps.add(columnHeadersVb.getColType());
			}
			out.print(lineSeparator);
			//Add data now.
			//Fetch every 5000 records and write to file.
			String xmlData = getCatalogScheduleReportDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			do{
				csv.writeDataToCSV(xmlData, out, csvSeparator, lineSeparator, colTyps );
				min = max;
				max += 5000;
				xmlData = getCatalogScheduleReportDao().getCompleteReportDataAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(xmlData));
			out.flush();
			out.close();
			fw.close();
			return CommonUtils.getResultObject("", 1, "", "");
		}catch(Exception e){
			throw new RuntimeCustomException(e.getMessage());
		}
	}
	public ExceptionCode sendToSFTPServer(String[] fileNames) {
	    com.jcraft.jsch.Session session = null;
	    Channel channel = null;
	    ChannelSftp channelSftp = null;
	    SftpATTRS attrs=null;
	    ExceptionCode exceptionCode = null;
	    System.out.println("preparing the host information for sftp.");
	    try {
	        JSch jsch = new JSch();
	        System.out.println(getFtpUserName()+":"+getHostName()+":"+getFtpPort());
	        session = jsch.getSession(getFtpUserName(), getHostName(), getFtpPort());
	        session.setPassword(getFtpPassword());
	        java.util.Properties config = new java.util.Properties();
	        config.put("StrictHostKeyChecking", "no");
	        session.setConfig(config);
	        session.connect();
	        System.out.println("Host connected.");
	        channel = session.openChannel("sftp");
	        channel.connect();
	        System.out.println("sftp channel opened and connected.");
	        channelSftp = (ChannelSftp) channel;
	        channelSftp.cd(sftpWorkingDir);
	        String directory = sftpWorkingDir;
	        if("Y".equalsIgnoreCase(saveReportFolderWise)){
	        	 try {
	        		 attrs = channelSftp.stat(sftpWorkingDir+"/"+saveReportFolderName);
	 	        } catch (Exception e) {
	 	        }
		        if (attrs != null) {
		            System.out.println("Directory exists IsDir="+attrs.isDir());
		        } else {
		        	channelSftp.mkdir(saveReportFolderName);
		            System.out.println("Creating dir "+saveReportFolderName);
		        }
		        channelSftp.cd(sftpWorkingDir+"/"+saveReportFolderName);
		        directory = sftpWorkingDir+"/"+saveReportFolderName;
	        }
	        String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
	        for(String fileName : fileNames){
	        	if(ValidationUtil.isValid(fileName)){
	        	File f = new File(filePath+fileName);
	        	channelSftp.put(new FileInputStream(f), f.getName());
	        	System.out.println("File transfered successfully to host path["+directory+"");
	        	}
	        }
	        exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
	    } catch (Exception ex) {
	    	ex.printStackTrace();
	        System.out.println("Exception found while tranfer the response.");
	        exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
	    } finally {
	        channelSftp.exit();
	        System.out.println("sftp Channel exited.");
//	        writeToMainLogFile("sftp Channel exited.");
	        channel.disconnect();
	        System.out.println("Channel disconnected.");
//	        writeToMainLogFile("Channel disconnected.");
	        session.disconnect();
	        System.out.println("Host Session disconnected.");
//	        writeToMainLogFile("Host Session disconnected.");
	    }
	    return exceptionCode;
	}
	public ExceptionCode sendToFtpServer(String[] fileNames) {
//	    System.out.println("preparing the host information for FTP.");
	    ExceptionCode exceptionCode = null;
	    try {
    		FTPClient ftpClient = getConnection();
        	ftpClient.connect(getHostName());
        	ftpClient.setDefaultPort(getFtpPort());
        	boolean response = ftpClient.login(getFtpUserName(), getFtpPassword());
        	if(!response){
        		ftpClient.disconnect();
//    			throw new RuntimeCustomException(exceptionCode);
        	}
    		ftpClient.setFileType(fileType);
//    		ftpClient.changeWorkingDirectory(sftpWorkingDir);
//        	response = ftpClient.changeWorkingDirectory(sftpWorkingDir);
        	if("Y".equalsIgnoreCase(saveReportFolderWise)){
        		boolean directoryExists = false;
            	saveReportFolderName = "/"+saveReportFolderName; 
        		if(ftpClient.cwd(saveReportFolderName)==550){
        		     System.out.println("Directory Doesn't Exists");
        		     directoryExists = false;
        		}else if(ftpClient.cwd(saveReportFolderName)==250){
        		     System.out.println("Directory Exists");
        		     directoryExists = true;
        		}
        		if(!directoryExists){
        			boolean success = ftpClient.makeDirectory(saveReportFolderName);
    	            showServerReply(ftpClient);
    	            if (success) {
    	                System.out.println("Successfully created directory: " + saveReportFolderName);
    	            } else {
    	                System.out.println("Failed to create directory. See server's reply.");
    	            }
        		}
            	response = ftpClient.changeWorkingDirectory(saveReportFolderName);
        	}
        	if(!response){
        		ftpClient.disconnect();
        	}
        	String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
        	for(String fileName : fileNames){
	        	if(ValidationUtil.isValid(fileName)){
	        	File f = new File(filePath+fileName);
	        	InputStream inputStream = new FileInputStream(f);
	        	boolean done = ftpClient.storeFile(fileName, inputStream);
	            inputStream.close();
	            if (done) {
	                System.out.println("The first file is uploaded successfully.");
	            }
	            inputStream.close(); //close the io streams
	        	System.out.println("File transfered successfully to host.");
	        	}
	        }
	        ftpClient.disconnect();
	        exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
    	} catch (Exception ex) {
    		ex.printStackTrace();
	        System.out.println("Exception found while tranfer the response.");
	        exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
	    } finally {
	    }
	    return exceptionCode;
	}
	private void showServerReply(FTPClient ftpClient) {
        String[] replies = ftpClient.getReplyStrings();
        if (replies != null && replies.length > 0) {
            for (String aReply : replies) {
                System.out.println("SERVER: " + aReply);
            }
        }
    }
	private FTPClient getConnection() throws IOException {
		FTPClient ftpClient= new FTPClient();
		FTPClientConfig conf = new FTPClientConfig(getServerType());
		conf.setServerTimeZoneId(getTimezoneId());
		ftpClient.configure(conf);
        return ftpClient;
    }
	public boolean isSecuredFtp() {
		return securedFtp;
	}
	public void setSecuredFtp(boolean securedFtp) {
		this.securedFtp = securedFtp;
	}
	public String getHostName() {
		return hostName;
	}
	public void setHostName(String hostName) {
		this.hostName = hostName;
	}
	public String getFtpUserName() {
		return ftpUserName;
	}
	public void setFtpUserName(String ftpUserName) {
		this.ftpUserName = ftpUserName;
	}
	public String getFtpPassword() {
		return ftpPassword;
	}
	public void setFtpPassword(String ftpPassword) {
		this.ftpPassword = ftpPassword;
	}
	public int getFtpPort() {
		return ftpPort;
	}
	public void setFtpPort(int ftpPort) {
		this.ftpPort = ftpPort;
	}
	public String getTimezoneId() {
		return timezoneId;
	}
	public void setTimezoneId(String timezoneId) {
		this.timezoneId = timezoneId;
	}
	public String getServerType() {
		return serverType;
	}
	public void setServerType(String serverType) {
		this.serverType = serverType;
	}
	public int getFileType() {
		return fileType;
	}
	public void setFileType(int fileType) {
		this.fileType = fileType;
	}
	public String getSaveReportFolderWise() {
		return saveReportFolderWise;
	}
	public void setSaveReportFolderWise(String saveReportFolderWise) {
		this.saveReportFolderWise = saveReportFolderWise;
	}
	public String getSaveReportFolderName() {
		return saveReportFolderName;
	}
	public void setSaveReportFolderName(String saveReportFolderName) {
		this.saveReportFolderName = saveReportFolderName;
	}
	public String getEmailSavePath() {
		return emailSavePath;
	}
	public void setEmailSavePath(String emailSavePath) {
		this.emailSavePath = emailSavePath;
	}
	public String getSftpWorkingDir() {
		return sftpWorkingDir;
	}
	public void setSftpWorkingDir(String sftpWorkingDir) {
		this.sftpWorkingDir = sftpWorkingDir;
	}
	
	
}