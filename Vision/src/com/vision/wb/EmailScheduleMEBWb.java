/*
 * Name    : Deepak
 * Details :E-Mail Scheduler for ME Bank - Iran
 * 
 * */

package com.vision.wb;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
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
import org.springframework.core.io.Resource;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.ui.velocity.VelocityEngineUtils;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.XmlWebApplicationContext;

import com.google.common.io.Files;
import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.BuildSchedulesDao;
import com.vision.dao.ScheduleReportDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.CreateCsv;
import com.vision.util.ExcelExportUtil;
import com.vision.util.PDFExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.BuildSchedulesVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsChartsVb;
import com.vision.vb.RsDashboardVb;
import com.vision.vb.ScheduleReportVb;
import com.vision.vb.VisionUsersVb;

public class EmailScheduleMEBWb extends AbstractWorkerBean<ScheduleReportVb> implements ApplicationContextAware{
	public static Logger logger = Logger.getLogger(EmailScheduleWb.class);
	private JavaMailSenderImpl javaMailSender;
	private VisionUsersDao visionUsersDao;
	private ScheduleReportDao scheduleReportDao;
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
	public void sendEmail(){
		List<ScheduleReportVb> scheduleList = null;
		VisionUsersVb vObje = new VisionUsersVb();
		String currentUser = getCommonDao().findVisionVariableValue("SYSTEM_USER_ID");
		if(currentUser == null){
			logger.error("Error: System User is null");
			return;
		}
		String fileSize = getCommonDao().findVisionVariableValue("MAXIMUM_FILE_EXPORT_SIZE");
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
		scheduleList = getScheduleReportDao().getScheduleReports();
		BuildSchedulesVb lbuildSchedulesVb = new BuildSchedulesVb();
		lbuildSchedulesVb.setBuild("DLYFEEDS");
		lbuildSchedulesVb.setBuildScheduleStatus("E");
		lbuildSchedulesVb.setVerificationRequired(false);

		List<BuildSchedulesVb> lResult = getBuildSchedulesDao().getQueryResults(lbuildSchedulesVb, 0);
		if(scheduleList!=null && scheduleList.size()>0 && lResult != null && lResult.size() <=0 ){
			System.out.println("Schedule reports count "+scheduleList.size());
			logger.error("Schedule reports count "+scheduleList.size());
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
						getScheduleReportDao().updateReportScheduRecord(es.vObj, false);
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
					getScheduleReportDao().updateReportScheduRecord(vObj, true);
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
				exceptionCode = doSendEmail(vObj);
				if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
					vObj.setEmailStatus("S");
				}else{
					vObj.setEmailStatus("E");
				}
				//exceptionCode = getScheduleReportDao().updateReportScheduRecord(vObj);
				if(!"A".equalsIgnoreCase(vObj.getScheduleType())){
					exceptionCode = getScheduleReportDao().updateReportScheduRecord(vObj, false);
				}else{
					exceptionCode = getScheduleReportDao().updateReportScheduRecord(vObj, false);
				}	
				isEmailSent = true;
				if(vObj.getEmailStatus().equalsIgnoreCase("S")){
					int retVal = 0;
					if("A".equalsIgnoreCase(vObj.getScheduleType())){
						retVal = getScheduleReportDao().doUpdateSchedulefortAdhocAppr(vObj);
						if(retVal!=Constants.SUCCESSFUL_OPERATION){
							logger.error("Error while Updating ADHOC Report ");
						}
					}
					List<ScheduleReportVb> collTemp = getScheduleReportDao().getQueryResultsForAudit(vObj,0);
					if(collTemp!=null && collTemp.size() > 0){
						vObj = collTemp.get(0);	
					}
					retVal = getScheduleReportDao().InsetAuditTrialData(vObj, false);
					if(retVal!=Constants.SUCCESSFUL_OPERATION){
						logger.error("Error while inserting into rs_Schedule Audit");
					}
				}else if(vObj.getEmailStatus().equalsIgnoreCase("E")){
					int retVal =  getScheduleReportDao().doUpdateErrorCount(vObj);
					
					int errorCount = getScheduleReportDao().getErrorCount(vObj);
					
					int limitCount = getScheduleReportDao().getReportSuiteErrorCount();
					
					if(errorCount > limitCount)
						retVal = getScheduleReportDao().InsetAuditTrialData(vObj, true);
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
			if(exceptionCode.getErrorCode() == Constants.NO_RECORDS_FOUND){
				logger.error("Exectulte report Status No Recods Found");
				System.out.println("Exectulte report Status No Recods Found");
				if(ValidationUtil.isValid(vObject.getBlankReportFlag()) && "Y".equalsIgnoreCase(vObject.getBlankReportFlag())){
/*					MimeMessagePreparator msg = prepareEmail(exceptionCode, vObject);
					getJavaMailSender().send(msg);*/
					exceptionCode = prepareAndSendMail(exceptionCode, vObject);
				}
				exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
			}else if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				exceptionCode = prepareAndSendMail(exceptionCode, vObject);
/*				MimeMessagePreparator msg = prepareEmail(exceptionCode, vObject);
				getJavaMailSender().send(msg);*/
				exceptionCode = CommonUtils.getResultObject("Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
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
		ReportsWriterVb vObj = new ReportsWriterVb();
		List<PromptIdsVb> prompts= new ArrayList<PromptIdsVb>();
		List<ColumnHeadersVb> columnHeaders = null;
		List<ReportStgVb> reportsStgs = null;
		try{
			vObj = getReportSuiteData(rScheduleVb.getReportId());
			exceptionCode = getQueryForPromptsForSchedule(vObj);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				return exceptionCode;
			}
			prompts = (List<PromptIdsVb>) exceptionCode.getRequest();
			for(int i=0; i<prompts.size(); i++){
				PromptIdsVb vob = prompts.get(i);
				if("HIDDEN".equalsIgnoreCase(vob.getPromptType())){
					continue;
				}
				String promptvalue = getPromptValue(rScheduleVb, i);
				String promptvalueDesc = getPromptDesc(rScheduleVb, i);
				if("COMBO".equalsIgnoreCase(vob.getPromptType()) || 
						"TREE".equalsIgnoreCase(vob.getPromptType()) ||
						vob.getPromptType().contains("TEXT") || !"RANGE".equalsIgnoreCase(vob.getPromptType())){
						PromptTreeVb tempVb = new PromptTreeVb();
						tempVb.setField1(promptvalue);
						tempVb.setField2(promptvalueDesc);
						vob.setSelectedValue1(tempVb);
				}else if("RANGE".equalsIgnoreCase(vob.getPromptType())){
					PromptTreeVb tempVb = new PromptTreeVb();
					tempVb.setField1(promptvalue);
					tempVb.setField2(promptvalueDesc);
					vob.setSelectedValue1(tempVb);
					
					promptvalue = getPromptValue(rScheduleVb, i+1);
					promptvalueDesc = getPromptDesc(rScheduleVb, i+1);
					tempVb = new PromptTreeVb();
					tempVb.setField1(promptvalue);
					tempVb.setField2(promptvalueDesc);
					vob.setSelectedValue2(tempVb);
				}
			}
			CreateCsv csv = new CreateCsv();
			Date dateTmpe = new Date();
			vObj.setScalingFactor(rScheduleVb.getScallingFactor());
			String sessionId = rScheduleVb.getReportId()+"_"+rScheduleVb.getUserId()+"_"+rScheduleVb.getScheduleSequenceNo()+"_"+dateTmpe.getHours()+dateTmpe.getMinutes()+dateTmpe.getSeconds();
			vObj.setSessionId(sessionId);
			if("Y".equalsIgnoreCase(vObj.getBurstFlag())){
				vObj.setSessionId(rScheduleVb.getReportId()+"_"+rScheduleVb.getUserId()+"_"+rScheduleVb.getScheduleSequenceNo()+"_"+rScheduleVb.getBurstSequenceNo()+"_"+dateTmpe.getHours()+dateTmpe.getMinutes()+dateTmpe.getSeconds());
			}
			logger.info("Session Id : "+vObj.getSessionId());
			if("L".equalsIgnoreCase(vObj.getReportType())){
				String[] formatType1 = rScheduleVb.getFormatType().split("-");
				int fomratCount1 = formatType1.length;
				if(fomratCount1 == 0)
					fomratCount1 = 1;
				if(fomratCount1 > 0){
					for(int i = 0;i < fomratCount1;i++){
						if("C".equalsIgnoreCase(formatType1[i])){
							exceptionCode = getListReportDataForScheduleCSV(vObj, prompts, visionId, rScheduleVb.getUserId(), String.valueOf(rScheduleVb.getBurstSequenceNo()), rScheduleVb.getScheduleSequenceNo(), rScheduleVb.getScallingFactor());
						}else
							exceptionCode = listExportToXls(prompts,vObj, visionId, rScheduleVb.getUserId(), String.valueOf(rScheduleVb.getBurstSequenceNo()), rScheduleVb.getScheduleSequenceNo(), rScheduleVb.getScallingFactor());	
					}
				}
				if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					logger.error("Scheduler Exception " + exceptionCode.getErrorMsg());
					exceptionCode.setOtherInfo(vObj);
					return exceptionCode;
				}
			}else if(!"D".equalsIgnoreCase(vObj.getReportType())){
				exceptionCode = getReportDataForSchedule(vObj, prompts, visionId);
				if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					logger.error("Scheduler Exception " + exceptionCode.getErrorMsg());
					exceptionCode.setOtherInfo(vObj);
					return exceptionCode;
				}
				reportsStgs = (List<ReportStgVb>) exceptionCode.getResponse();
				columnHeaders = (List<ColumnHeadersVb>) exceptionCode.getRequest();
				/*Changes for multiple format type*/
				String[] formatType = rScheduleVb.getFormatType().split("-");
				int fomratCount = formatType.length;
				if(fomratCount > 0){
					for(int i = 0;i < fomratCount;i++){
						if("P".equalsIgnoreCase(formatType[i]))
							exceptionCode = exportToPdf(columnHeaders, reportsStgs, vObj, prompts, rScheduleVb.getUserId(), rScheduleVb);
						else if("E".equalsIgnoreCase(formatType[i])){
							exportToXls(columnHeaders, reportsStgs, vObj,prompts, visionId, rScheduleVb.getUserId(), ""+rScheduleVb.getBurstSequenceNo(), rScheduleVb.getScheduleSequenceNo());
						}else if("C".equalsIgnoreCase(formatType[i])){
							exceptionCode = csv.exportDataToCSV1(columnHeaders, reportsStgs, vObj, (int) rScheduleVb.getUserId(), ""+rScheduleVb.getBurstSequenceNo(), rScheduleVb.getScheduleSequenceNo());
						}
					}
				}
				/*if("P".equalsIgnoreCase(rScheduleVb.getFormatType()))
					exceptionCode = exportToPdf(columnHeaders, reportsStgs, vObj, prompts, rScheduleVb.getUserId(), rScheduleVb);
				else if("E".equalsIgnoreCase(rScheduleVb.getFormatType())){
					exportToXls(columnHeaders, reportsStgs, vObj,prompts, visionId, rScheduleVb.getUserId());
				}else if("C".equalsIgnoreCase(rScheduleVb.getFormatType())){
					exceptionCode = csv.exportDataToCSV(columnHeaders, reportsStgs, vObj, (int) rScheduleVb.getUserId());
				}*/
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					logger.error("Scheduler Exception " + exceptionCode.getErrorMsg());
					return exceptionCode;
				}
			}else{
				exceptionCode =  getDashboardDataForSchedule(vObj,prompts,rScheduleVb.getUserId());
				if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
					logger.error("Scheduler Exception " + exceptionCode.getErrorMsg());
					exceptionCode.setOtherInfo(vObj);
					return exceptionCode;
				}
			}
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		} catch (IOException e) {
			logger.error("Scheduler Exception " + e.getMessage());
		}
		exceptionCode.setOtherInfo(vObj);
		return exceptionCode;
	}
	public ExceptionCode exportToXls(List<ColumnHeadersVb> columnHeaders, 
			List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts, long intCurrentUserId, long scheduleUserId
			, String burstSequenceNo, String scheduleSequenceNo){
		int  rowNum = 10;
		try{
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Report Excel Export Starts at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
			List<String> colTypes = new ArrayList<String>();
			SXSSFWorkbook workBook = new SXSSFWorkbook(500);
			
			SXSSFSheet sheet = (SXSSFSheet) workBook.createSheet();
			Map<Integer, XSSFCellStyle>  styls = ExcelExportUtil.createStyles(workBook);
			int headerCnt  = 0;
			Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
			for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			if(reportWriterVb.isNewHeaderMethod())
				headerCnt = ExcelExportUtil.writeHeaders(reportWriterVb, columnHeaders, rowNum, sheet, styls, colTypes,columnWidths);
			else
				headerCnt = ExcelExportUtil.writeHeadersOld(reportWriterVb, columnHeaders, rowNum, sheet, styls, colTypes,columnWidths);			
			if(reportWriterVb.getLabelRowCount() < 2){
				columnWidths.put(0, (columnWidths.get(0)<5000?5000:columnWidths.get(0)));
				if(columnWidths.get(6)!=null)
					columnWidths.put(6, (columnWidths.get(6)<5000?5000:columnWidths.get(6)));
			}			
			String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			ScheduleReportVb vObject=  new ScheduleReportVb();
			vObject.setMaker(scheduleUserId);
			getScheduleReportDao().fetchMakerVerifierNames(vObject);
			reportWriterVb.setMakerName(vObject.getMakerName());
			ExcelExportUtil.createPrompts(reportWriterVb, prompts, sheet, workBook, assetFolderUrl, styls, headerCnt);
			
			if(reportWriterVb.getLabelRowCount() >= 2){rowNum++;}
			//sheet.createFreezePane(reportWriterVb.getLabelColCount(), rowNum+1);
			if(reportWriterVb.isNewHeaderMethod())
				sheet.createFreezePane(reportWriterVb.getCaptionLabelColCount(), rowNum+1);
			else
				sheet.createFreezePane(reportWriterVb.getLabelColCount(), rowNum+1);			
			++rowNum;
			if(reportWriterVb.isNewHeaderMethod())
				rowNum = ExcelExportUtil.writeReportData(reportsStgs, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths);
			else
				rowNum = ExcelExportUtil.writeReportDataOld(reportsStgs, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes, columnWidths);			
			//rowNum = ExcelExportUtil.writeReportData(reportsStgs, reportWriterVb, sheet, rowNum, headerCnt, styls, colTypes,columnWidths);
			if(reportWriterVb.getLabelRowCount() < 2){			
				for(int loopCount=0; loopCount<headerCnt;loopCount++){
					if(columnWidths.get(loopCount)<3000)
						columnWidths.put(loopCount, 3000);
				}
			}
			if(reportWriterVb.getLabelRowCount() < 2){
				for(int loopCount=0; loopCount<headerCnt;loopCount++){
					sheet.setColumnWidth(loopCount, columnWidths.get(loopCount));
				}
			}else{
				for(int loopCount=0; loopCount<headerCnt;loopCount++){
					sheet.autoSizeColumn(loopCount, true);
				}				
			}			
			workBook.setPrintArea(workBook.getActiveSheetIndex(), 0, headerCnt +1, 0, rowNum +1);
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			//File lFile = new File(filePath+ValidationUtil.encode(reportWriterVb.getReportTitle())+"_"+scheduleUserId+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".xlsx");
//			File lFile = new File(filePath+reportWriterVb.getReportTitle()+"_"+scheduleUserId+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".xlsx");
			File lFile = null;
			if(ValidationUtil.isValid(burstSequenceNo) && ValidationUtil.isValid(scheduleSequenceNo)){
				lFile = new File(filePath+ValidationUtil.encode(reportWriterVb.getReportTitle())+"_"+scheduleUserId+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".xlsx");				
			}else{
				lFile = new File(filePath+ValidationUtil.encode(reportWriterVb.getReportTitle())+"_"+scheduleUserId+".xlsx");
			}
			if(lFile.exists()){
				lFile.delete();
			}
			lFile.createNewFile();
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			workBook.dispose();
			fileOS.close();
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Report Excel Export Ends at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
		}catch (Exception e) {
			e.printStackTrace();
			logger.error("E-M-S Report Excel Export Exception at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());			
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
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
	public ExceptionCode getReportDataForSchedule(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts, long visionId){
		ExceptionCode exceptionCode = null;
		try{
			PromptTreeVb promptTree = getScheduleReportDao().callProcToPopulateReportDataForReportSchedule(reportsWriterVb, prompts, visionId);
			if(promptTree == null || "1".equalsIgnoreCase(promptTree.getStatus())){
				exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				logger.error("Sorry No Records Found "+exceptionCode.getErrorMsg());
				return exceptionCode;
			}
			List<ColumnHeadersVb> columnHeaders = getScheduleReportDao().getColumnHeadersForSchedule(promptTree);
			boolean isNewHeaderMethod = findRowAndColumnSpan(columnHeaders);
			reportsWriterVb.setNewHeaderMethod(isNewHeaderMethod);
			if(isNewHeaderMethod){
				int maxOfRowLevels = getScheduleReportDao().getMaxOfRowsInHeader(promptTree);
				int maxOfColumnCount = getScheduleReportDao().getMaxOfColumCountInHeader(promptTree);
				reportsWriterVb.setLabelRowCount(maxOfRowLevels);
				reportsWriterVb.setLabelColCount(maxOfColumnCount);
				int captoinColumnCount = getScheduleReportDao().getCaptionColumnCount(reportsWriterVb);
				reportsWriterVb.setCaptionLabelColCount(captoinColumnCount);
			}			
			List<ReportStgVb> reportsStg = getScheduleReportDao().getReportsStgDataForSchedule(promptTree);
			reportsWriterVb.setSessionId(promptTree.getSessionId());
			getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(reportsWriterVb);
			exceptionCode.setRequest(columnHeaders);
			exceptionCode.setResponse(reportsStg);
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ExceptionCode getListReportDataForScheduleCSV(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,long intCurrentUserId, long scheduleUserID
			, String burstSequenceNo, String scheduleSequenceNo ,String scheduleScallingFactor){
		ExceptionCode exceptionCode = null;
		long min = 0 ;
		long max = ExcelExportUtil.MAX_FETCH_RECORDS;
		PrintWriter out = null;
		FileWriter fw = null;
		CreateCsv csv = new CreateCsv();
		String csvSeparator = ",";
		String lineSeparator = "\n";
		try{
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			fw = null; 
//			fw  = new FileWriter(filePath+ValidationUtil.encode(reportsWriterVb.getReportTitle())+"_"+scheduleUserID+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".csv");
			fw  = new FileWriter(filePath+reportsWriterVb.getReportTitle()+"_"+scheduleUserID+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".csv");
			out = new PrintWriter(fw);
			PromptTreeVb promptTree = getScheduleReportDao().callProcToPopulateListReportDataForSchedule(reportsWriterVb, prompts, intCurrentUserId);
			if(promptTree == null || "1".equalsIgnoreCase(promptTree.getStatus())){
				exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				exceptionCode.setOtherInfo(reportsWriterVb);
				return exceptionCode;
			}
			List<ColumnHeadersVb> columnHeadersTemp = getScheduleReportDao().getColumnHeadersForSchedule(promptTree);
			List<ColumnHeadersVb> columnHeaders = new ArrayList<ColumnHeadersVb>(); 
			for(ColumnHeadersVb columnHeadersVb:columnHeadersTemp){
				if(!"DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) 
						&& !"DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption()) 
						&& !"SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption()))
							columnHeaders.add(columnHeadersVb);
			}
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(ColumnHeadersVb columnHeadersVb:columnHeaders){
					out.print(columnHeadersVb.getCaption().replaceAll("_", " "));
					out.print(csvSeparator);
					colTyps.add(columnHeadersVb.getColType());
			}
			out.print(lineSeparator);
			String reportsStg = getScheduleReportDao().getListReportDataForScheduleAsXMLString(promptTree, columnHeaders, min, max);
			do{
				csv.writeDataToCSV(reportsStg, out, csvSeparator, lineSeparator, colTyps );
				min = max;
				max += ExcelExportUtil.MAX_FETCH_RECORDS;
				reportsStg = getScheduleReportDao().getListReportDataForScheduleAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(reportsStg));
			out.flush();
			out.close();
			fw.close();
			reportsWriterVb.setTotalRows(promptTree.getTotalRows());
			reportsWriterVb.setSessionId(promptTree.getSessionId());
			getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(reportsWriterVb);
			return exceptionCode;
		} catch (IOException e) {
			e.printStackTrace();
			return CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "Query", e.getMessage());
		}
		return exceptionCode;
	}
	public ExceptionCode getListReportDataForScheduleXls(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,int intCurrentUserId, long scheduleUserId){
		ExceptionCode exceptionCode = null;
		String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
		try{
			PromptTreeVb promptTree = getScheduleReportDao().callProcToPopulateListReportDataForSchedule(reportsWriterVb, prompts, intCurrentUserId);
			if(promptTree == null || "1".equalsIgnoreCase(promptTree.getStatus())){
				exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				exceptionCode.setOtherInfo(reportsWriterVb);
				return exceptionCode;
			}
			List<ColumnHeadersVb> columnHeadersTemp = getScheduleReportDao().getColumnHeadersForSchedule(promptTree);
			List<ColumnHeadersVb> columnHeaders = new ArrayList<ColumnHeadersVb>(); 
			for(ColumnHeadersVb columnHeadersVb:columnHeadersTemp){
				if(!"DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) && 
					!"DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption()) && 
						!"SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption()))
							columnHeaders.add(columnHeadersVb);
			}
			Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt); 
				colTyps.add(columnHeadersVb.getColType());
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			File lFile = new File(URLEncoder.encode(reportsWriterVb.getReportTitle(),"UTF-8")+"_"+scheduleUserId+".xlsx");
			ExcelExportUtil.createTemplateFile(lFile);
			long min = 0;
			long max = ExcelExportUtil.MAX_FETCH_RECORDS;
			int rowNum = 10;
			boolean createHeadersAndFooters = true;

			OPCPackage pkg = OPCPackage.open(new FileInputStream(lFile.getAbsolutePath()));
			XSSFWorkbook workbook = new XSSFWorkbook(pkg);
			SXSSFWorkbook workBook = new SXSSFWorkbook(workbook, 500);
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workbook);
			SXSSFSheet sheet = (SXSSFSheet)workBook.getSheetAt(workBook.getActiveSheetIndex());
			
			String reportsStg = getScheduleReportDao().getListReportDataForScheduleAsXMLString(promptTree, columnHeaders, min, max);
			int headerCnt  = colTyps.size();
			ExcelExportUtil.createPrompts(reportsWriterVb, prompts, sheet, workBook, imageFolderUrl, styls, headerCnt);
			do{
				
				if((max % SpreadsheetVersion.EXCEL2007.getMaxRows())==0){
					sheet = (SXSSFSheet)workBook.createSheet();
					createHeadersAndFooters = true;
				}
				if(createHeadersAndFooters){
//					rowNum = ExcelExportUtil.createPrompts(reportsWriterVb, prompts, sheet, workBook, imageFolderUrl, styls, headerCnt);
					ExcelExportUtil.writeHeadersForListData(sheet, columnHeaders, styls, rowNum, columnWidths);
					rowNum +=5;
				}
				rowNum =  ExcelExportUtil.writeListData(sheet, colTyps, styls,reportsStg, rowNum, columnWidths);
				if(createHeadersAndFooters){
					ExcelExportUtil.addImageAndAutoSizeColsForListData(workBook, sheet, null,headerCnt,rowNum, columnWidths);
				}
				createHeadersAndFooters = false;
				min = max;
				max += ExcelExportUtil.MAX_FETCH_RECORDS;
				reportsStg = getScheduleReportDao().getListReportDataForScheduleAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(reportsStg));
			FileOutputStream fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			reportsWriterVb.setTotalRows(promptTree.getTotalRows());
			reportsWriterVb.setSessionId(promptTree.getSessionId());
			exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(reportsWriterVb);
			return exceptionCode;
		} catch (Exception e) {
			e.printStackTrace();
			return CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "Query", e.getMessage());
		}finally{
			try{getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);}catch (Exception ex){}
		}
		return exceptionCode;
	}
	private List<PromptIdsVb> getPromptDataForReportSchedule(String promptId, List<List<PromptTreeVb>> promptData){
		List<PromptIdsVb> prompts = null;
		prompts = getScheduleReportDao().getQueryForPromptsForReportSchedule(promptId);
		return prompts;
	}
	public ExceptionCode getQueryForPromptsForSchedule(ReportsWriterVb vObject){
		List<PromptIdsVb> prompts = null;
		ExceptionCode exceptionCode = null;
		try{
			List<List<PromptTreeVb>> promptData = new ArrayList<List<PromptTreeVb>>(0);
			if(ValidationUtil.isValid(vObject.getPromptId1())){
				prompts = new ArrayList<PromptIdsVb>();
				prompts.addAll(getPromptDataForReportSchedule(vObject.getPromptId1(), promptData));
			}
			if(ValidationUtil.isValid(vObject.getPromptId2())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptDataForReportSchedule(vObject.getPromptId2(), promptData));
			}
			if(ValidationUtil.isValid(vObject.getPromptId3())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				List<PromptIdsVb> lPrompts = getPromptDataForReportSchedule(vObject.getPromptId3(), promptData);
				prompts.addAll(lPrompts);
			}
			if(ValidationUtil.isValid(vObject.getPromptId4())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptDataForReportSchedule(vObject.getPromptId4(), promptData));
			}
			if(ValidationUtil.isValid(vObject.getPromptId5())){
				if(prompts == null){
					prompts = new ArrayList<PromptIdsVb>();
				}
				prompts.addAll(getPromptDataForReportSchedule(vObject.getPromptId5(), promptData));
			}
			exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setRequest(prompts);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(promptData);
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ReportsWriterVb getReportSuiteData(String drillDownId){
		ReportsWriterVb vObjVb = new ReportsWriterVb();
			List<ReportsWriterVb> list = getScheduleReportDao().getReportSuiteDataByForScjedule(drillDownId);
			if(list != null)
				vObjVb = list.get(0);
		return vObjVb;
	}
	public ExceptionCode exportToPdf(List<ColumnHeadersVb> columnHeaders, 
			List<ReportStgVb> reportsStgs, ReportsWriterVb reportWriterVb, List<PromptIdsVb> prompts, long schedulerId,ScheduleReportVb rScheduleVb){
		try {
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Report PDF Export Starts at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
			PDFExportUtil exportUtil = new PDFExportUtil();
			String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			rScheduleVb.setMaker(rScheduleVb.getUserId());
			getScheduleReportDao().fetchMakerVerifierNames(rScheduleVb);
			reportWriterVb.setVerifier(schedulerId);
			getScheduleReportDao().setPdfWidhtAndHeight(reportWriterVb);
			if(reportWriterVb.isNewHeaderMethod())
				exportUtil.exportToPdf(columnHeaders, reportsStgs, reportWriterVb, prompts, imageFolderUrl,""+rScheduleVb.getBurstSequenceNo(), rScheduleVb.getScheduleSequenceNo());
			else
				exportUtil.exportToPdfOld(columnHeaders, reportsStgs, reportWriterVb, prompts, imageFolderUrl,""+rScheduleVb.getBurstSequenceNo(), rScheduleVb.getScheduleSequenceNo());
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Report PDF Export End at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}	
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	public ScheduleReportDao getScheduleReportDao() {
		return scheduleReportDao;
	}
	public void setScheduleReportDao(ScheduleReportDao scheduleReportDao) {
		this.scheduleReportDao = scheduleReportDao;
	}
	public BuildSchedulesDao getBuildSchedulesDao() {
		return buildSchedulesDao;
	}
	public void setBuildSchedulesDao(BuildSchedulesDao buildSchedulesDao) {
		this.buildSchedulesDao = buildSchedulesDao;
	}
	public ExceptionCode listExportToXls(List<PromptIdsVb> prompts, ReportsWriterVb reportWriterVb,long intCurrentUserId, long scheduleUserId , String burstSequenceNo, String scheduleSequenceNo, String scheduleScallingFactor){
		FileOutputStream fileOS = null;
		try{
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S List Report Start at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
			PromptTreeVb promptTree = getScheduleReportDao().callProcToPopulateListReportDataForSchedule(reportWriterVb, prompts, intCurrentUserId);
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S List Report End at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
			List<ColumnHeadersVb> columnHeadersTemp = getScheduleReportDao().getColumnHeaders(promptTree);
			List<ColumnHeadersVb> columnHeaders = new ArrayList<ColumnHeadersVb>();
			for(ColumnHeadersVb columnHeadersVb:columnHeadersTemp){
				if(!"DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) && 
					!"DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption()) && 
						!"SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption()))
							columnHeaders.add(columnHeadersVb);
			}
			columnHeadersTemp = null;
			Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt); 
				colTyps.add(columnHeadersVb.getColType());
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			System.out.print("File Path:"+ filePath);
//			File lFile = new File(filePath + ValidationUtil.encode(reportWriterVb.getReportTitle())+"_"+scheduleUserId+".xlsx");
//			File lFile = new File(filePath+ValidationUtil.encode(reportWriterVb.getReportTitle())+"_"+scheduleUserId+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".xlsx");
			File lFile = new File(filePath+reportWriterVb.getReportTitle()+"_"+scheduleUserId+"_"+burstSequenceNo+"_"+scheduleSequenceNo+".xlsx");
			ExcelExportUtil.createTemplateFile(lFile);
			long min = 0;
			long max = ExcelExportUtil.MAX_FETCH_RECORDS;
			int rowNum = 8;
			boolean createHeadersAndFooters = true;
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S List Report Excel Export Starts at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
			String xmlData = getScheduleReportDao().getListReportDataForExportAsXMLString(promptTree, columnHeaders, min, max);
			OPCPackage pkg = OPCPackage.open(new FileInputStream(lFile.getAbsolutePath()));
			XSSFWorkbook workbook = new XSSFWorkbook(pkg);
			SXSSFWorkbook workBook = new SXSSFWorkbook(workbook, 500);
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workbook);
			SXSSFSheet sheet = (SXSSFSheet)workBook.getSheetAt(workBook.getActiveSheetIndex());
			int headerCnt  = colTyps.size();
			columnWidths.put(0, 4800);
			columnWidths.put(6, 5000);			
			String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			ScheduleReportVb vObject=  new ScheduleReportVb();
			vObject.setMaker(scheduleUserId);
			getScheduleReportDao().fetchMakerVerifierNames(vObject);
			reportWriterVb.setMakerName(vObject.getMakerName());
			ExcelExportUtil.createPrompts(reportWriterVb, prompts, sheet, workBook, assetFolderUrl, styls, headerCnt);
			/*Checks the format type is FHT*/
			String xmlDataHeader = getScheduleReportDao().getListReportDataForExportAsXMLStringHeader(promptTree, columnHeaders, min, max);
			do{
				if((max % SpreadsheetVersion.EXCEL2007.getMaxRows())==0){
					rowNum = 6;
					sheet = (SXSSFSheet)workBook.createSheet();
					createHeadersAndFooters = true;
				}
				//Add headers
				if(createHeadersAndFooters && !"FHT".equalsIgnoreCase(xmlDataHeader)){
					ExcelExportUtil.writeHeadersForListData(sheet,columnHeaders, styls, rowNum, columnWidths);
					++rowNum;
				}
				rowNum = ExcelExportUtil.writeListDataModify(sheet, colTyps, styls, xmlData, rowNum, columnWidths,columnHeaders);				
				//rowNum = ExcelExportUtil.writeListDataModify(sheet, colTyps, styls, xmlData, rowNum, columnWidths);				
				createHeadersAndFooters = false;
				min = max;
				max += ExcelExportUtil.MAX_FETCH_RECORDS;
				xmlData = getScheduleReportDao().getListReportDataForExportAsXMLString(promptTree, columnHeaders, min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(xmlData));
			for(int loopCount=0; loopCount<headerCnt;loopCount++){
				sheet.setColumnWidth(loopCount, columnWidths.get(loopCount));
			}
			fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S List Report Excel Export Ends at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			}
		}catch (Exception e) {
			if(fileOS != null){
				try{fileOS.close();}catch(Exception ex){}
			}
			e.printStackTrace();
			logger.error("E-M-S List Report Excel Export EXception at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
			throw new RuntimeCustomException(e.getMessage());
		}finally{
			try{getScheduleReportDao().callProcToCleanUpTables(reportWriterVb);}catch (Exception ex){}
		}
		if(logger.isDebugEnabled()){
			logger.debug("E-M-S List Report Reuturn at: " + reportWriterVb.getReportId()+" : "+reportWriterVb.getReportTitle());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}	
	public ExceptionCode getDashboardDataForSchedule(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,long visionId){
		ExceptionCode exceptionCode = null;
		try{
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Dash Board Starts at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			}
			exceptionCode = getReportData(reportsWriterVb,prompts, visionId);
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Dash Board Ends at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());				
			}
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				logger.error("Scheduler Exception " + exceptionCode.getErrorMsg());
				return exceptionCode;
			}
			if(logger.isDebugEnabled()){
				logger.error("E-M-S Dash Board PDF Exports Starts at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			}
			PDFExportUtil pdfUtils = new PDFExportUtil();
			String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			String jspDataFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("JSP");
			String url = "";
			Resource resource = ((XmlWebApplicationContext)applicationContext).getResource("JSP");
			url = resource.getURL().toString();
			url = url.replaceAll("jndi:/", "http://");
			url = url.replaceAll("localhost", "10.16.1.5:"+getTomcatServerPort());
			reportsWriterVb.setMaker(visionId);
			getScheduleReportDao().fetchMakerVerifierNames(reportsWriterVb);
			exceptionCode = pdfUtils.exportToPdf1(reportsWriterVb, prompts, imageFolderUrl, jspDataFolderUrl,getIePath(), getImageFolder(), url);
			if(logger.isDebugEnabled()){
				logger.debug("E-M-S Dash Board PDF Exports Ends at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			}
			exceptionCode = CommonUtils.getResultObject(getScheduleReportDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(reportsWriterVb);
			rex.printStackTrace();
			logger.error("E-M-S Dash Board Exception at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			return exceptionCode;
		} catch (Exception e) {
			logger.error("Scheduler Exception " + e.getMessage());
			getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode.setOtherInfo(reportsWriterVb);
			logger.error("E-M-S Dash Board Exception at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			e.printStackTrace();
			return exceptionCode;
		}
		return exceptionCode;
	}
	public ExceptionCode getReportData(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts, long visionId){
		ExceptionCode exceptionCode = null;
		try{
			List<ReportsWriterVb> subreports = getScheduleReportDao().getSubReportsForReport(reportsWriterVb);
			if(subreports == null || subreports.isEmpty()){
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorMsg("Invalid report configuration for Report Id:"+reportsWriterVb.getReportId());
				exceptionCode.setErrorCode(2);
				return exceptionCode;
			}
			reportsWriterVb.setChildren(subreports);
			//Change Request based on Inna Input.
			reportsWriterVb.setSessionId("SC"+visionId);
			List<DataFetcher> threads = new ArrayList<DataFetcher>(subreports.size());
			//Get each sub report data in different threads.
			for(ReportsWriterVb subreportvb:subreports){
				DataFetcher fetcher = new DataFetcher(reportsWriterVb, subreportvb,prompts, visionId);
				threads.add(fetcher);
				fetcher.start();
			}
			for(DataFetcher df:threads){
				long count = 0;
				while(!df.dataFetched){
					//If Count is more than 1500
					try {
						Thread.sleep(1500);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					count++;
					if(count > 150){
						logger.error("Parent Report Id : "+df.parentReportsWriterVb.getReportId()+" Child Report Id : "+df.reportsWriterVb.getReportId());
						df.stop();
						return CommonUtils.getResultObject("Email Schedular", Constants.ERRONEOUS_OPERATION, "", "");
					}
				}
				if(df.errorOccured){
					if(df.exceptionCode != null){
						return df.exceptionCode;
					}
					exceptionCode = new ExceptionCode();
					exceptionCode.setErrorMsg(df.errorMsg);
					exceptionCode.setErrorCode(2);
					return exceptionCode;
				}				
			}
			exceptionCode = CommonUtils.getResultObject("", Constants.SUCCESSFUL_OPERATION, "", "");
/*			for(ReportsWriterVb subreportvb:subreports){
				if(subreportvb.isDrillFlag() == true){
					List<ReportsWriterVb> drillDownList = getReportWriterDao().getReportSuiteDataByDDReportId(subreportvb.getDrillDownId());
					if(drillDownList != null){
						reportsWriterVb.setDrilDownList(drillDownList);
					}
				}
			}*/
			exceptionCode.setOtherInfo(reportsWriterVb);
		}catch(RuntimeCustomException rex){
			logger.error("Scheduler Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
/*		ChartsData data = new ChartsData();
		data.createChartsPdf(reportsWriterVb);*/
		return exceptionCode;
	}	
	class DataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
		PromptTreeVb  promptTree = null;
		ReportsWriterVb reportsWriterVb = null;
		List<PromptIdsVb> prompts = null;
		List<ReportStgVb> reportsStg = null;
		List<ColumnHeadersVb> columnHeaders = null;
		List<RsChartsVb> chartTypesList = null;
		String errorMsg = "";
		ExceptionCode exceptionCode;
		ReportsWriterVb parentReportsWriterVb;
		long visionId = 0;
		public DataFetcher(ReportsWriterVb parentReportsWriterVb, ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,long visionId){
			this.parentReportsWriterVb = parentReportsWriterVb;
			this.reportsWriterVb = reportsWriterVb;
			this.prompts = prompts;
			this.visionId = visionId;
		}
		public void run() {
			try{
				//reportsWriterVb.setSessionId(String.valueOf(System.currentTimeMillis()));
				//Changing based on Inna Request as Backend will not be able to handle if 2 users runs the same report.
				//reportsWriterVb.setSessionId(reportsWriterVb.getReportId());
				reportsWriterVb.setSessionId(parentReportsWriterVb.getSessionId() +"_"+reportsWriterVb.getReportId());

				RsDashboardVb dashboards = getScheduleReportDao().getDashboard(parentReportsWriterVb, reportsWriterVb);
				reportsWriterVb.setParameter1(parentReportsWriterVb.getParameter1());
				reportsWriterVb.setParameter2(parentReportsWriterVb.getParameter2());
				reportsWriterVb.setParameter3(parentReportsWriterVb.getParameter3());
				reportsWriterVb.setParameter4(parentReportsWriterVb.getParameter4());
				reportsWriterVb.setParameter5(parentReportsWriterVb.getParameter5());
				reportsWriterVb.setScalingFactor(parentReportsWriterVb.getScalingFactor());

				reportsWriterVb.setDashboards(dashboards);
				promptTree = getScheduleReportDao().callProcToPopulateReportData(reportsWriterVb, prompts, String.valueOf(visionId));
				if(promptTree == null || !"0".equalsIgnoreCase(promptTree.getStatus())){
					columnHeaders = Collections.emptyList();
					reportsStg = Collections.emptyList();
					reportsWriterVb.setErrorStatus(promptTree.getStatus());
					reportsWriterVb.setErrorMessage(promptTree.getErrorMessage());
				}else{
					columnHeaders = getScheduleReportDao().getColumnHeaders(promptTree);
					reportsStg = getScheduleReportDao().getReportsStgData(promptTree);
//					getReportWriterDao().deleteReportsStgData(promptTree);
					/*if("G".equalsIgnoreCase(reportsWriterVb.getDisplayType())){
						//If display type is grid no need of displaying the chart types.
						chartTypesList = Collections.emptyList();
					}else{
						String chartTypes = getDashboardDao().callProcToPopulateChartTypes(reportsWriterVb);
						if(!ValidationUtil.isValid(chartTypes)){
							dataFetched = true;
							errorOccured = true;
							errorMsg = "No chart types defined for report["+reportsWriterVb.getReportId()+"]";
							return;
						}
						chartTypesList = getDashboardDao().getChartTypes(chartTypes);
					}*/
					reportsWriterVb.setErrorStatus("0");
				}
				//reportsWriterVb.setChartTypes(chartTypesList);
				reportsWriterVb.setColumnHeaders(columnHeaders);
				reportsWriterVb.setReportsData(reportsStg);
				dataFetched = true;
//				getDashboardDao().deleteColumnHeaders(reportsWriterVb);
				getScheduleReportDao().callProcToCleanUpTables(reportsWriterVb);
			}catch(RuntimeCustomException rex){
				dataFetched = true;
				errorOccured = true;
				exceptionCode = rex.getCode();
				System.out.println(rex.getMessage() +" Report Id"+ reportsWriterVb.getReportId());
				logger.error(rex.getMessage() +" Report Id"+ reportsWriterVb.getReportId(), rex);
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				errorMsg = e.getMessage();
				System.out.println(e.getMessage() +" Report Id"+ reportsWriterVb.getReportId());
				logger.error(e.getMessage() +" Report Id"+ reportsWriterVb.getReportId(), e);
			}
		}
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
//		    Authenticator auth = new PopupAuthenticator();
//		    session = Session.getDefaultInstance (props, auth);
		    session = Session.getDefaultInstance (props);
		    String[] formatType = vObject.getFormatType().split("-");
			int fomratCount = formatType.length;
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			for(int i = 0;i < fomratCount;i++){
				if("P".equalsIgnoreCase(formatType[i])){
					extension[i] = ".pdf";
				}else if("E".equalsIgnoreCase(formatType[i])){
					extension[i] = ".xlsx";
				}else{
					extension[i] = ".csv";
				}
//				File lFile =new File(filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+extension[i]);
				String fileName = ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo()+extension[i];
//				String fileName = vObj.getReportTitle()+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo()+extension[i];
				File lFile = new File(filePath+fileName);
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
//					fileNames[i] = filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+extension[i];
//					fileNames[i] = filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo()+extension[i];
					fileNames[i] = ValidationUtil.encode(vObj.getReportTitle()+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo())+extension[i];
				}
			}
/*			MimeMessage message = new MimeMessage (session);
			message.setFrom (new InternetAddress (vObject.getEmailFrom()));
			
		    if(ValidationUtil.isValid(vObject.getEmailTo())){
				message.addRecipient(Message.RecipientType.TO,new InternetAddress(vObject.getEmailTo()));
				
			}
		    if(ValidationUtil.isValid(vObject.getEmailCc())){
		    	if(vObject.getEmailCc().indexOf(";")>0){
			    	String[] ccIds = vObject.getEmailCc().split(";");
			    	InternetAddress[] ccAddress = new InternetAddress[ccIds.length];
			    	int counter = 0;
			    	for (String recipient : ccIds) {
			    		ccAddress[counter] = new InternetAddress(recipient.trim());
			    	    counter++;
			    	    System.out.println("Mltiple CC : "+recipient.trim());
			    	}
			    	message.setRecipients(Message.RecipientType.CC, ccAddress);
		    	}else{
		    		System.out.println("CC : "+vObject.getEmailCc());
		    		message.setRecipients(Message.RecipientType.CC, vObject.getEmailCc());
		    	}
		    }*/
		    
		    map.put("emailScheduler", vObject);
		    msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_REPORT_SCHEDULEMEB.vm", map);
			
			if(exceptionCode.getErrorCode() == Constants.NO_RECORDS_FOUND){
				msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_EMPTY_REPORT_SCHEDULEMEB.vm", map);
			}
/*			System.out.println("Subject : "+vObj.getReportTitle());
			message.setSentDate(new Date());
			message.setSubject(vObj.getReportTitle());
			BodyPart messageBodyPart = new MimeBodyPart();
		    messageBodyPart.setText(msgBody);
		    Multipart multipart = new MimeMultipart();
		    multipart.addBodyPart(messageBodyPart);*/
		    
			System.out.println("Email From -> "+vObject.getEmailFrom());
			System.out.println("Email To -> "+vObject.getEmailTo());
		    MimeMessage message = new MimeMessage(session);
		    BodyPart messageBodyPart = new MimeBodyPart();
		        message.setFrom (new InternetAddress (vObject.getEmailFrom()));
//		        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to));
		        message.addRecipient(Message.RecipientType.TO,new InternetAddress(vObject.getEmailTo()));
			    if(ValidationUtil.isValid(vObject.getEmailCc())){
			    	if(vObject.getEmailCc().indexOf(";")>0){
				    	String[] ccIds = vObject.getEmailCc().split(";");
				    	InternetAddress[] ccAddress = new InternetAddress[ccIds.length];
				    	int counter = 0;
				    	for (String recipient : ccIds) {
				    		ccAddress[counter] = new InternetAddress(recipient.trim());
				    	    counter++;
				    	    System.out.println("Mltiple CC : "+recipient.trim());
				    	}
				    	message.setRecipients(Message.RecipientType.CC, ccAddress);
			    	}else{
			    		System.out.println("CC : "+vObject.getEmailCc());
			    		message.setRecipients(Message.RecipientType.CC, vObject.getEmailCc());
			    	}
			    }		        
		        message.setSubject(vObj.getReportTitle());
		        message.setText( msgBody );
		        messageBodyPart.setText( msgBody );
		        Multipart multipart = new MimeMultipart();
		        multipart.addBodyPart( messageBodyPart );
		        try {
		        messageBodyPart = new MimeBodyPart();
		        for (String fileNme : fileNames) {
			    	if(ValidationUtil.isValid(fileNme)){
			    		String fileWithPath = filePath+File.separator+ fileNme;
			    		System.out.println("Full File Name ->>> : "+fileWithPath);
			        	DataSource source = new FileDataSource(fileWithPath);
				        messageBodyPart.setDataHandler(new DataHandler(source));
				        messageBodyPart.setFileName(source.getName().replaceAll("%20", ""));
			    	}
		        }
		        multipart.addBodyPart(messageBodyPart);
		        message.setContent( multipart );
		        Transport transport = session.getTransport("smtp");
		        transport.send(message);
		        }  catch(Exception e) {
		 	       System.out.println("Mail Sent Failed.............................");
		 	       e.printStackTrace();
		 	      exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		 	     return exceptionCode;
		 	    }
		    System.out.println("++++++++++++++++++++++ Mail sent Successfully.... with attachments");
		    logger.error("***** Mail sent Successfully...");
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
				ReportsWriterVb vObj = null;
				List<ScheduleReportVb> bodySubjectList = getScheduleReportDao().getEmailBodyAndSubject(vObject);
				ScheduleReportVb subjectBodyVb = bodySubjectList.get(0);
				Map<String , Object> map = new HashMap<String, Object>();
				String msgBody = "";
				vObj = (ReportsWriterVb) exceptionCode.getOtherInfo();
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
//					File lFile =new File(filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo()+extension[i]);
					File lFile =new File(filePath + vObj.getReportTitle()+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo()+extension[i]);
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
//						fileName[i] = filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo()+extension[i];
						fileName[i] = filePath + ValidationUtil.encode(vObj.getReportTitle()+"_"+vObject.getUserId()+"_"+vObject.getBurstSequenceNo()+"_"+vObject.getScheduleSequenceNo())+extension[i];
					}
					
				}
				
				MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true, "UTF-8");
				message.setFrom(vObject.getEmailFrom());
				System.out.println("Email From -> "+vObject.getEmailFrom());
				System.out.println("Email To -> "+vObject.getEmailTo());
				System.out.println("Email CC -> "+vObject.getEmailCc());
				
				if(ValidationUtil.isValid(vObject.getEmailTo())){
					String[] ids = vObject.getEmailTo().split(";");
					message.setTo(ids);
				}
				if(ValidationUtil.isValid(vObject.getEmailCc())){
					String[] ids = vObject.getEmailCc().split(";");
					message.setCc(ids);
				}
				map.put("emailScheduler", vObject);
				msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_REPORT_SCHEDULE.vm", map);
				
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
					message.setSubject(vObj.getReportTitle());	
				}
				//message.setSubject(vObj.getReportTitle());
				for(int i = 0;i < fomratCount;i++){
					FileSystemResource fips =  new FileSystemResource(fileName[i]);
					message.addAttachment(vObj.getReportTitle()+extension[i], fips, contentType[i]);	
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
	
}