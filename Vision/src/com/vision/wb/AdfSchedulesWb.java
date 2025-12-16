package com.vision.wb;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.net.ConnectException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;

import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.parser.UnixFTPEntryParser;
import org.springframework.util.StringUtils;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.UserInfo;
import com.vision.dao.AbstractDao;
import com.vision.dao.AdfControlsDao;
import com.vision.dao.AdfSchedulesDao;
import com.vision.dao.AdfSchedulesDetailsDao;
import com.vision.dao.CommonDao;
import com.vision.dao.ReportWriterDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AdfSchedulesDetailsVb;
import com.vision.vb.AdfSchedulesVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.FileInfoVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.wb.VisionUploadWb.MyUserInfo;

public class AdfSchedulesWb extends AbstractDynaWorkerBean<AdfSchedulesVb> {

	private AdfSchedulesDao adfSchedulesDao; 
	private AdfSchedulesDetailsDao adfSchedulesDetailsDao;
	private AdfControlsDao adfControlsDao;
	private ReportWriterDao reportWriterDao;
	private String serverType;
	private String hostName;
	private char prompt;
    private String userName;
    private String password;
    private boolean securedFtp;
    private String knownHostsFileName;
    private String processDir;
    private String scriptsProcessDir = "/home/vision/scripts";
    
    private String cbDir;
    private String uploadDir;
    private String downloadDir;
    private String buildLogsDir;
    private String timezoneId;
    private String scriptDir;
    private int uploadFileChkIntervel = 30;
    private static final int DIR_TYPE_DOWNLOAD = 1;
    private static final String SERVICE_NAME = "Vision Upload";
	
	private CommonDao commonDao; 
	
	public CommonDao getCommonDao() {
		return commonDao;
	}

	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}

	@Override
	protected AbstractDao<AdfSchedulesVb> getScreenDao() {
		return adfSchedulesDao;
	}

	@Override
	protected void setAtNtValues(AdfSchedulesVb object) {
		object.setBuildScheduleStatusAt(206);
		object.setRecurringFrequencyAt(213);
	}

	@Override
	protected void setVerifReqDeleteType(AdfSchedulesVb object) {
		object.setVerificationRequired(false);
	}
	public ArrayList getPageLoadValues(AdfSchedulesVb lAdfSchedulesVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(206);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(213);
			arrListLocal.add(collTemp);
			setVerifReqDeleteType(lAdfSchedulesVb);
			ExceptionCode exception = getQueryResults(lAdfSchedulesVb);
			arrListLocal.add(exception);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(211);
			arrListLocal.add(collTemp);
//			arrListLocal = getProgramsDao().getMajorBuildList();
			collTemp = getAdfSchedulesDetailsDao().getMajorBuildList();
			arrListLocal.add(collTemp);
			collTemp = getAdfSchedulesDetailsDao().findActiveAlphaSubTabsByAlphaTab(1084);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1077);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1079);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1204);
			arrListLocal.add(collTemp);	
			String logDataStatus = getCommonDao().findVisionVariableValue("ADF_SCHEDULE_ALLOW_LOG_DL_IF");
			arrListLocal.add(logDataStatus);
			String reportDataStatus = getCommonDao().findVisionVariableValue("ADF_SCHEDULE_ALLOW_REPORT_IF");
			arrListLocal.add(reportDataStatus);
			collTemp =getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1074);
			arrListLocal.add(collTemp);
			String buildScheduleTime = getCommonDao().findVisionVariableValue("BUILD_SCHEDULE_REFRESH");
			arrListLocal.add(buildScheduleTime);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	public ExceptionCode getQueryResults(AdfSchedulesVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<AdfSchedulesVb> collTemp = getAdfSchedulesDao().getQueryResults(vObject,intStatus);
//		String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
		String environmentParam = getCommonDao().findVisionVariableValue("VISION_SERVER_ENVIRONMENT");
		if(!ValidationUtil.isValid(environmentParam))
			environmentParam="UAT";
		String cronNameDelimited="";
		String cronStatusDelimited="";
		List<AdfSchedulesVb> CronName=getAdfSchedulesDao().findCronName(vObject, environmentParam);
		List<AdfSchedulesVb> CronStatus=getAdfSchedulesDao().findCronStatus(vObject, environmentParam);
		for(int i=0;i<CronName.size();i++){
			if( ValidationUtil.isValid(cronNameDelimited) )
				cronNameDelimited=cronNameDelimited+","+CronName.get(i).getCronName();
			else
				cronNameDelimited=cronNameDelimited+CronName.get(i).getCronName();
			if( ValidationUtil.isValid(cronStatusDelimited) )
				cronStatusDelimited=cronStatusDelimited+","+CronStatus.get(i).getCronStatus();
			else
				cronStatusDelimited=cronStatusDelimited+CronStatus.get(i).getCronStatus();
		}
		String cronStatusFromDB = getVisionVariableValue("VISION_BUILD_CRON");
		if(cronStatusFromDB == null || cronStatusFromDB.isEmpty()){
			cronStatusFromDB = "Stopped";
		}
		if(!("STOPPED".equalsIgnoreCase(cronStatusFromDB) || "Stopping".equalsIgnoreCase(cronStatusFromDB))){
			if(getAdfSchedulesDao().getLastFetchIntervel() > 2){
				cronStatusFromDB = "<font color='#5F04B4'><b>Not Responding</b></font>";
		    }
		    else{
		    	cronStatusFromDB = "<font color='green'><b>Running</b></font>";
		    }
		}else if("STOPPED".equalsIgnoreCase(cronStatusFromDB)){
			cronStatusFromDB = "<font color='red'><b>Stopped</b></font>";	
		}else if("Stopping".equalsIgnoreCase(cronStatusFromDB)){
			cronStatusFromDB = "<font color='#FF8000'><b>Stopping</b></font>";
		}
		String dbDateTime = getAdfSchedulesDetailsDao().getSystemDate();
		dbDateTime = dbDateTime.replace('/', '-');
		vObject.setDbDateTime(dbDateTime);
		vObject.setCronName(cronNameDelimited);
		vObject.setCronStatus(cronStatusDelimited);
		vObject.setCronCount(getAdfSchedulesDao().findCronCount(environmentParam));
		//setLogInformation(collTemp);
		ExceptionCode exceptionCode = CommonUtils.getResultObject(getAdfSchedulesDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(collTemp);
		return exceptionCode;
	}
	
	public ExceptionCode getBuildScheduleDetails(AdfSchedulesVb vObject){
		ExceptionCode exceptionCode = null;
		AdfSchedulesVb vObjectTemp;
		vObjectTemp = getAdfSchedulesDao().getQueryResultsForDetails(vObject.getAdfNumber());
		if(vObjectTemp == null){
			exceptionCode = CommonUtils.getResultObject("ADF Schedules", Constants.WE_HAVE_WARNING_DESCRIPTION, "Query", "Build has completed successfully.");
//			vObject.setLeBook(vObject.getCountry()+" - "+vObject.getLeBook());
			if(vObject.getLeBook().length()>2){
				vObject.setLeBook(vObject.getLeBook().substring(0, 2));
			}
			exceptionCode.setOtherInfo(vObject);
		}else{
			List<AdfSchedulesDetailsVb> collTemp = getAdfSchedulesDetailsDao().getQueryDisplayResults(vObject.getAdfNumber());
			/*ProgramsVb programsVb = getProgramsDao().getSupportContactDetails(vObjectTemp.getMajorBuild());*/
			vObjectTemp.setSupportContactNumber("0123456789");
			exceptionCode = CommonUtils.getResultObject(getAdfSchedulesDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			vObjectTemp.setAdfSchedulesDetailsList(collTemp);
			exceptionCode.setOtherInfo(vObjectTemp);
		}
		exceptionCode.setResponse(getCommonDao().findVisionVariableValue("BUILD_SCHEDULE_REFRESH"));
		return exceptionCode;
	}
	
	public ExceptionCode insertBuildSchedules(AdfSchedulesVb pAdfSchedulesVb, String operation){
		
		ExceptionCode exceptionCode  = null;
		try{
			long adfNumber=getAdfSchedulesDao().getMaxAdfNumber();
			adfNumber++;
			if("Add".equalsIgnoreCase(operation)){
				pAdfSchedulesVb.setAdfNumber(String.valueOf(adfNumber));
				pAdfSchedulesVb.setParallelProcsCount(0);
				pAdfSchedulesVb.setNotify("N");
				String emailId = getCommonDao().findVisionVariableValue("VISION_APP_SCHEDULER_FROM_EMAIL");
				pAdfSchedulesVb.setSupportContact(emailId);
				pAdfSchedulesVb.setAdfScheduleStatus("P");
				exceptionCode = getAdfSchedulesDao().doInsertApprRecord(pAdfSchedulesVb);
			}else{
				exceptionCode = getAdfSchedulesDao().doUpdateApprRecord(pAdfSchedulesVb);
			}
			exceptionCode.setResponse(pAdfSchedulesVb.getAdfControlsList());
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			if("Add".equalsIgnoreCase(operation)){
				getAdfSchedulesDao().doDeleteAppr(pAdfSchedulesVb);
			}
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(pAdfSchedulesVb.getAdfControlsList());
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}
	}
	
	public ExceptionCode transfer(ExceptionCode pExceptionCode, List<AdfSchedulesVb> pBuildSchedules,String updateNode){
		ExceptionCode exceptionCode  = null;
		AdfSchedulesVb pAdfSchedulesVb = (AdfSchedulesVb) pExceptionCode.getOtherInfo();
		try{
			exceptionCode = getAdfSchedulesDao().transfer(pBuildSchedules,updateNode);
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}
	}
	
	public ExceptionCode reInitiate(ExceptionCode pExceptionCode, List<AdfSchedulesVb> pBuildSchedules){
		ExceptionCode exceptionCode  = null;
		AdfSchedulesVb pAdfSchedulesVb = (AdfSchedulesVb) pExceptionCode.getOtherInfo();
		try{
			exceptionCode = getAdfSchedulesDao().reInitiate(pBuildSchedules);
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}
	}
	public ExceptionCode reInitiateForParticularStatus(ExceptionCode pExceptionCode, List<AdfSchedulesVb> pBuildSchedules, String reInitiateStatus){
		ExceptionCode exceptionCode  = null;
		AdfSchedulesVb pAdfSchedulesVb = (AdfSchedulesVb) pExceptionCode.getOtherInfo();
		try{
			exceptionCode = getAdfSchedulesDao().reInitiateForParticularStatus(pBuildSchedules, reInitiateStatus);
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}
	}
	
	public ExceptionCode terminateBuild(ExceptionCode pExceptionCode, List<AdfSchedulesVb> pBuildSchedules){
		ExceptionCode exceptionCode  = null;
		TelnetConnection telnetConnection = null;
		AdfSchedulesVb pAdfSchedulesVb = (AdfSchedulesVb) pExceptionCode.getOtherInfo();
		try
		{
			setProcessDirFromDB("Terminate");
			if(isSecuredFtp()){
				return terminateSecuredAdf(pExceptionCode,pBuildSchedules);
			}
			String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
			if(!ValidationUtil.isValid(environmentParam))
				environmentParam="PRODUCTION";
			List<AdfSchedulesVb> lBuildSchList = new ArrayList<AdfSchedulesVb>(pBuildSchedules);
			for(AdfSchedulesVb lAdfSchedulesVb : lBuildSchList){
				if(lAdfSchedulesVb.isChecked()){
					String node=lAdfSchedulesVb.getNode();
					String accHostName =getAdfSchedulesDao().getServerCredentials( environmentParam, node, "NODE_IP");
					telnetConnection = new TelnetConnection(accHostName, userName, password, processDir, prompt);
					telnetConnection.connect();
					if("ADF".equalsIgnoreCase(lAdfSchedulesVb.getAcquisitionProcessType())){
						telnetConnection.killAdf(lAdfSchedulesVb.getAdfNumber());
					}else if("XLS".equalsIgnoreCase(lAdfSchedulesVb.getAcquisitionProcessType())){
						 telnetConnection.killNonAdf(lAdfSchedulesVb.getAdfNumber());
					}else if("RTT".equalsIgnoreCase(lAdfSchedulesVb.getAcquisitionProcessType())){
						telnetConnection.killRealTime(lAdfSchedulesVb.getAdfNumber());
					}
				}
			}
			Thread.sleep(5000);
		}catch(ConnectException E){
			E.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("ADF Schedules", Constants.ERRONEOUS_OPERATION, "ADF Killbuild bild", E.getMessage());
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("ADF Schedules", Constants.SUCCESSFUL_OPERATION, "ADF Kill bild", "");
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}finally{
			if(telnetConnection != null && telnetConnection.isConnected()){
				telnetConnection.disconnect();
				telnetConnection = null;
			}
		}
		return getQueryResults(pAdfSchedulesVb);
	}
	private ExceptionCode terminateSecuredAdf(ExceptionCode pExceptionCode, List<AdfSchedulesVb> pBuildSchedules) {
		ExceptionCode exceptionCode  = null;
		AdfSchedulesVb pAdfSchedulesVb = (AdfSchedulesVb) pExceptionCode.getOtherInfo();
		System.out.println("terminateSecuredBuild");
		try
		{
			Channel channel = null;
			Session session = null;
        	JSch jsch = new JSch();  
        	logger.info(" USERName :: "+getUserName()+" HostName : "+getHostName());
        	System.out.println(" USERName :: "+getUserName()+" HostName : "+getHostName());
			jsch.setKnownHosts( getKnownHostsFileName() );
//			System.out.println("KnownHostsFileName :: : "+getKnownHostsFileName());
//			System.out.println("UserName : "+getUserName()+" HostName : "+getHostName());
			session = jsch.getSession( getUserName(), getHostName() ); 
			{   // "interactive" version   // can selectively update specified known_hosts file    
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				//  examples/Sftp.java in the JSch dist
				session.setPassword( getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
//			logger.info(" USERName :: "+getUserName()+" HostName : "+getHostName()+" : "+getPassword());
/*			JSch jsch = new JSch();
			logger.info(" USERName :: "+getUserName()+" HostName : "+getHostName());
			System.out.println(" USERName :: "+getUserName()+" HostName : "+getHostName());*/
			//session = jsch.getSession(getUserName(), getHostName(), 22);
			session = jsch.getSession( getUserName(), getHostName() ); 
			java.util.Properties config = new java.util.Properties(); 
//			config.put("StrictHostKeyChecking", "no");
//			session.setConfig(config);
			session.setPassword(getPassword()); 
			session.connect();
			System.out.println("Connection Successfull......................");
			System.out.println("processDir : "+processDir);
			channel = session.openChannel("shell");  
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			commander.println("cd "+processDir);
			// C:\VISION_HOME\EXECS\SENDMESSAGEMSMQ.EXE VISIONJKBQ 1
			System.out.println("2 : ");
			List<AdfSchedulesVb> lBuildSchList = new ArrayList<AdfSchedulesVb>(pBuildSchedules);
			for(AdfSchedulesVb lAdfSchedulesVb : lBuildSchList){
				if(lAdfSchedulesVb.isChecked()){
					System.out.println("2 : ");
//					commander.println("killbuild "+lAdfSchedulesVb.getBuildNumber()+";");
					commander.println("SENDMESSAGEMSMQ.EXE ADFVisionJKBQ "+lAdfSchedulesVb.getAdfNumber());
					
				}
			}
			commander.println("exit");
			commander.close();
			do {Thread.sleep(1000); } while(!channel.isEOF()); 
			
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.SUCCESSFUL_OPERATION, "Kill bild", "");
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			
			return exceptionCode;
		}finally{
			
		}
		return getQueryResults(pAdfSchedulesVb);
	}
	private ExceptionCode terminateSecuredAdfOld(ExceptionCode pExceptionCode, List<AdfSchedulesVb> pBuildSchedules) {
		ExceptionCode exceptionCode  = null;
		AdfSchedulesVb pAdfSchedulesVb = (AdfSchedulesVb) pExceptionCode.getOtherInfo();
		Session session = null;
		Channel channel = null;
		try
		{
			JSch jsch = new JSch(); 
			String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
			if(!ValidationUtil.isValid(environmentParam))
				environmentParam="PRODUCTION";
			List<AdfSchedulesVb> lBuildSchList = new ArrayList<AdfSchedulesVb>(pBuildSchedules);
			for(AdfSchedulesVb lAdfSchedulesVb : lBuildSchList){
				if(lAdfSchedulesVb.isChecked()){
					String node=lAdfSchedulesVb.getNode();
					String accHostName =getAdfSchedulesDao().getServerCredentials( environmentParam, node, "NODE_IP");
					String userName =getAdfSchedulesDao().getServerCredentials( environmentParam, node, "NODE_USER");
					String passWord =getAdfSchedulesDao().getServerCredentials( environmentParam, node, "NODE_PWD");
					session = jsch.getSession(userName, accHostName, 22);
					java.util.Properties config = new java.util.Properties(); 
					config.put("StrictHostKeyChecking", "no");
					session.setConfig(config); 
					session.setPassword(passWord); 
					session.connect(); 
					channel = session.openChannel("shell");  
					OutputStream inputstream_for_the_channel = channel.getOutputStream();
					PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
					channel.connect();
					commander.println("cd "+processDir);
					if("ADF".equalsIgnoreCase(lAdfSchedulesVb.getAcquisitionProcessType()))
						commander.println("adfKillbuild "+lAdfSchedulesVb.getAdfNumber()+";");
					else if("XLS".equalsIgnoreCase(lAdfSchedulesVb.getAcquisitionProcessType())) 
						commander.println("nonADFKillbuild "+lAdfSchedulesVb.getAdfNumber()+";");
					else if("RTT".equalsIgnoreCase(lAdfSchedulesVb.getAcquisitionProcessType()))
						commander.println("realTimeFTKillbuild "+lAdfSchedulesVb.getAdfNumber()+";");
					
					commander.println("exit");
					commander.close();
					do {Thread.sleep(1000); } while(!channel.isEOF());
				}
				/*do {Thread.sleep(1000); } while(!channel.isEOF()); */
			}			
		}catch(ConnectException E){
			E.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("ADF Schedules", Constants.ERRONEOUS_OPERATION, "ADF Kill bild", E.getMessage());
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("ADF Schedules", Constants.ERRONEOUS_OPERATION, "ADF Kill bild", rex.getMessage());
			exceptionCode.setResponse(pBuildSchedules);
			exceptionCode.setOtherInfo(pAdfSchedulesVb);
			return exceptionCode;
		}finally{
			if(channel != null && channel.isConnected()){
				channel.disconnect();
				channel = null;
			}
			if(session != null && session.isConnected()){
				session.disconnect();
				session = null;
			}
		}
		return getQueryResults(pAdfSchedulesVb);
	}
	private ExceptionCode startSecuredCron(AdfSchedulesVb vObject){
		ExceptionCode exceptionCode  = null;
		Session session = null;
		Channel channel = null;
		try
		{
			JSch jsch = new JSch(); 
			jsch.setKnownHosts( getKnownHostsFileName() );
			session = jsch.getSession( getUserName(), getHostName() ); 
			{   // "interactive" version   // can selectively update specified known_hosts file    
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				//  examples/Sftp.java in the JSch dist
				session.setPassword( getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			session = jsch.getSession( getUserName(), getHostName() ); 
			session.setPassword(getPassword()); 
			session.connect();
			System.out.println("Connection Successfull......................");
			System.out.println("ADF processDir : "+processDir);
			channel = session.openChannel("shell");  
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			commander.println("cd "+processDir);
			commander.println("StartADFCron.bat");
			commander.println("exit");
			System.out.println("ADF Exit Cron ");
			commander.close();
//			do {Thread.sleep(1000); } while(!channel.isEOF());  
		}catch(Exception rex){
			rex.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("Build Schedules", Constants.ERRONEOUS_OPERATION, "Start Cron", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}finally{
			if(channel != null && channel.isConnected()){
				channel.disconnect();
				channel = null;
			}
			if(session != null && session.isConnected()){
				session.disconnect();
				session = null;
			}
		}
		return getQueryResults(vObject);
	}
	public ExceptionCode startCron(AdfSchedulesVb vObject){
		setProcessDirFromDB("ADFCron");
		ExceptionCode exceptionCode = null;
		TelnetConnection telnetConnection = null;
		if(isSecuredFtp()){
			return startSecuredCron(vObject);
		}else{
			try{
				String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
				if(!ValidationUtil.isValid(environmentParam))
					environmentParam="PRODUCTION";
				String accHostName=getAdfSchedulesDao().getServerCredentials( environmentParam, vObject.getStartCronNode(), "NODE_IP");
				telnetConnection = new TelnetConnection(accHostName, userName, password, scriptsProcessDir, prompt);
				telnetConnection.connect();
				telnetConnection.startCronAdf();
				Thread.sleep(5000);
			}catch(Exception rex){
				rex.printStackTrace();
				exceptionCode = CommonUtils.getResultObject("Adf Schedules", Constants.ERRONEOUS_OPERATION, "Start Cron", rex.getMessage());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}finally{
				if(telnetConnection != null && telnetConnection.isConnected()){
					telnetConnection.disconnect();
					telnetConnection = null;
				}
			}
		}
		return getQueryResults(vObject);
	}
	private void setProcessDirFromDB(String commandType){
		String uploadLogFilePathFromDB;
		if("ADFCron".equalsIgnoreCase(commandType)){
			uploadLogFilePathFromDB = getVisionVariableValue("JAVA_BUILDCRON_SCRIPTS_PATH");	
		}else{
			uploadLogFilePathFromDB = getVisionVariableValue("JAVA_BUILDCRON_EXECUTABLES_PATH");
		}
    	if(uploadLogFilePathFromDB != null && !uploadLogFilePathFromDB.isEmpty()){
    		processDir = uploadLogFilePathFromDB;
    	}
    }
	/*private void setProcessDirFromDB(){
    	String uploadLogFilePathFromDB = getVisionVariableValue("BUILDCRON_EXECUTABLES_PATH");
    	if(uploadLogFilePathFromDB != null && !uploadLogFilePathFromDB.isEmpty()){
    		processDir = uploadLogFilePathFromDB;
    	}
    }*/
	public AdfSchedulesDao getAdfSchedulesDao() {
		return adfSchedulesDao;
	}

	public void setAdfSchedulesDao(AdfSchedulesDao adfSchedulesDao) {
		this.adfSchedulesDao = adfSchedulesDao;
	}

	public AdfSchedulesDetailsDao getAdfSchedulesDetailsDao() {
		return adfSchedulesDetailsDao;
	}

	public void setAdfSchedulesDetailsDao(
			AdfSchedulesDetailsDao adfSchedulesDetailsDao) {
		this.adfSchedulesDetailsDao = adfSchedulesDetailsDao;
	}

	public AdfControlsDao getAdfControlsDao() {
		return adfControlsDao;
	}

	public void setAdfControlsDao(AdfControlsDao adfControlsDao) {
		this.adfControlsDao = adfControlsDao;
	}

	public String getServerType() {
		return serverType;
	}

	public void setServerType(String serverType) {
		this.serverType = serverType;
	}

	public String getHostName() {
		return hostName;
	}

	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = ValidationUtil.passwordDecrypt(password);
	}

	public boolean isSecuredFtp() {
		return securedFtp;
	}

	public void setSecuredFtp(boolean securedFtp) {
		this.securedFtp = securedFtp;
	}

	public String getKnownHostsFileName() {
		return knownHostsFileName;
	}

	public void setKnownHostsFileName(String knownHostsFileName) {
		this.knownHostsFileName = knownHostsFileName;
	}

	public String getProcessDir() {
		return processDir;
	}

	public void setProcessDir(String processDir) {
		this.processDir = processDir;
	}

	public char getPrompt() {
		return prompt;
	}

	public void setPrompt(char prompt) {
		this.prompt = prompt;
	}
	
	
	public ExceptionCode listFilesFromFtpServer(int dirType,String orderBy,String currentNodeName, String stkHolder){
		ExceptionCode exceptionCode  = null;
		TelnetConnection telnetConnection = null;
		String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
		if(!ValidationUtil.isValid(environmentParam))
			environmentParam="PRODUCTION";
        try{ 
        	String accHostName =getAdfSchedulesDao().getServerCredentials( environmentParam, currentNodeName, "NODE_IP");
        	setUploadDownloadDirFromDB();
        	if(isSecuredFtp()){
        		return listFilesFromSFtpServer(dirType,orderBy,stkHolder);
        	}
			List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
			telnetConnection = new TelnetConnection(accHostName,userName,password, prompt);
			//telnetConnection.connect(getServerType());
			telnetConnection.connect();
			if(dirType == DIR_TYPE_DOWNLOAD)
				telnetConnection.sendCommand("cd "+downloadDir);
			else
				telnetConnection.sendCommand("cd "+buildLogsDir);
			String responseStr = telnetConnection.sendCommand("ls -ltc ");
			String[] fileEntryArray  = responseStr.split("\r\n");
			FTPClientConfig conf = new FTPClientConfig(getServerType());
			conf.setServerTimeZoneId(getTimezoneId());
			UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf);
			List<String> fileEntryList = unixFtpEntryParser.preParse(new LinkedList<String>(Arrays.asList(fileEntryArray)));
			List<FTPFile> lfiles = new ArrayList<FTPFile>(fileEntryList.size());
			for(String fileEntry:fileEntryList){
				FTPFile ftpFile = unixFtpEntryParser.parseFTPEntry(fileEntry);
				if(ftpFile != null)
					lfiles.add(ftpFile);
			}
			for(FTPFile fileName:lfiles){
				if(fileName.getName().endsWith(".zip") || fileName.getName().endsWith(".tar")) continue;
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(fileName.getName());
				fileInfoVb.setSize(formatFileSize(fileName.getSize()));
				if(dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD") && StringUtils.countOccurrencesOf(fileInfoVb.getName(),"_")>0)){
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH)+1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0", 2)+"-"+year);
					lFileList.add(fileInfoVb);
				}else if(dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON") && StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")<=0)){
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH)+1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0", 2)+"-"+year);
					lFileList.add(fileInfoVb);
				}else if((dirType == 2 || dirType == 1)&& (StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")>0)){
					fileInfoVb.setDate(formatDate1(fileName));
					lFileList.add(fileInfoVb);
				}
			}
	    	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
	    	exceptionCode.setResponse(createParentChildRelations(lFileList,orderBy,dirType, stkHolder));
        }
       catch(FileNotFoundException e){
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
			throw new RuntimeCustomException(exceptionCode);
        }
        catch(IOException e){
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
			throw new RuntimeCustomException(exceptionCode);
        }
        catch (Exception e) {
			e.printStackTrace();
        	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
			throw new RuntimeCustomException(exceptionCode);
		}finally{
        	if(telnetConnection != null && telnetConnection.isConnected()){
        		telnetConnection.disconnect();
        		telnetConnection = null;
        	}
        }
        return exceptionCode;
	}
	private String formatFileSize(long numSize) {
        String strReturn;
        BigDecimal lSize = BigDecimal.valueOf((numSize)).divide(BigDecimal.valueOf(1024), 1, BigDecimal.ROUND_HALF_UP);
        if(lSize.floatValue() <=0){
        	lSize = BigDecimal.valueOf(1);
        }
        strReturn = lSize + " KB";
        if (lSize.floatValue() > 1024) {
        	lSize = lSize.divide(BigDecimal.valueOf(1024), 1, BigDecimal.ROUND_HALF_UP);
            strReturn = lSize + " MB";
            if (lSize.floatValue() > 1024) {
            	lSize = lSize.divide(BigDecimal.valueOf(1024), 1, BigDecimal.ROUND_HALF_UP);
                strReturn = lSize + " GB";
            }
        }                
        return strReturn;
    }
	public ExceptionCode listFilesFromSFtpServer(int dirType,String orderBy, String stkHolder){
		ExceptionCode exceptionCode  = null;
	    try{
	    	setUploadDownloadDirFromDB();
	    	JSch jsch = new JSch();  
			jsch.setKnownHosts( getKnownHostsFileName() );
//			System.out.println("KnownHostsFileName :: : "+getKnownHostsFileName());
//			System.out.println("UserName : "+getUserName()+" HostName : "+getHostName());
			Session session = jsch.getSession( getUserName(), getHostName() ); 
			{   // "interactive" version   // can selectively update specified known_hosts file    
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				//  examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();   
				session.setUserInfo(ui);    // OR non-interactive version. Relies in host key being in known-hosts file   
				session.setPassword( getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel( "sftp" ); 
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			System.out.println("Connection Successfull......................");
//			System.out.println("PWD : "+sftpChannel.pwd());
			System.out.println("downloadDir : "+downloadDir+" buildLogsDir : "+buildLogsDir+" DIR_TYPE_DOWNLOAD : "+DIR_TYPE_DOWNLOAD);
			if(dirType == DIR_TYPE_DOWNLOAD){
				sftpChannel.cd(downloadDir);
			}else{
				sftpChannel.cd(buildLogsDir);
			}
//			System.out.println("After PWD : "+sftpChannel.pwd());
//			System.out.println("Changed Dir...");
			Vector<ChannelSftp.LsEntry> vtc=  sftpChannel.ls("*.*");
			sftpChannel.disconnect();
			session.disconnect();
			List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
//			System.out.println("getServerType() : "+getServerType()+" getTimezoneId() : "+getTimezoneId());
			FTPClientConfig conf1 = new FTPClientConfig(getServerType());
			conf1.setServerTimeZoneId(getTimezoneId());
			UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf1);
			
			//List<FTPFile> lfiles = new ArrayList<FTPFile>(vtc.size());
			List<String> lfiles = new ArrayList<String>(vtc.size());
			System.out.println(" vtc.size() : "+vtc.size());
//			System.out.println("----TEST---------------");
			for(ChannelSftp.LsEntry lsEntry :  vtc) {
//				System.out.println("lsEntry.getFilename() : "+lsEntry.getFilename());
				//FTPFile file= unixFtpEntryParser.parseFTPEntry(lsEntry.getLongname());
//				System.out.println("file : "+file);
//				if(file != null)
					lfiles.add(lsEntry.getFilename());
			}
//			System.out.println("-------------------");
			System.out.println("Lfiles Size : "+lfiles.size());
			//for(FTPFile fileName:lfiles){
			for(String fileName:lfiles){
				if(fileName.endsWith(".zip") || fileName.endsWith(".tar")) continue;
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(fileName);
//				fileInfoVb.setSize(formatFileSize(fileName.getSize()));
	/*				if(dirType == 1){
					fileInfoVb.setDate(formatDate(fileName));
					lFileList.add(fileInfoVb);
				}*/
				if(dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD") && StringUtils.countOccurrencesOf(fileInfoVb.getName(),"_")>0)){
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH)+1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0", 2)+"-"+year);
					lFileList.add(fileInfoVb);
				}else if(dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON") && StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")<=0)){
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH)+1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0", 2)+"-"+year);
					lFileList.add(fileInfoVb);
				}else if((dirType == 2 || dirType == 1)&& (StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")>0)){
					fileInfoVb.setDate(formatDate1(fileName));
					lFileList.add(fileInfoVb);
				}
			}
	    	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
	    	exceptionCode.setResponse(createParentChildRelations(lFileList,orderBy,dirType, stkHolder));
	    }
	   catch(FileNotFoundException e){
		   	e.printStackTrace();
	    	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
			throw new RuntimeCustomException(exceptionCode);
	    }
	    catch(IOException e){
	    	e.printStackTrace();
	    	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
			throw new RuntimeCustomException(exceptionCode);
	    }
	    catch (Exception e) {
			e.printStackTrace();
	    	exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
			throw new RuntimeCustomException(exceptionCode);
		}
	    return exceptionCode;
}
	private String formatDate1(String fileName) {
	String fileName1  = fileName;
	String year = fileName1.substring(fileName1.length()-14,fileName1.length()-10);
	String month  = fileName1.substring(fileName1.length()-9,fileName1.length()-7);
	String day = fileName1.substring(fileName1.length()-6,fileName1.length()-4); 
    return CommonUtils.getFixedLength(day, "0", 2)+"-"+CommonUtils.getFixedLength(month, "0", 2)+"-"+year;
}
	 private void setUploadDownloadDirFromDB(){
	    	String uploadLogFilePathFromDB = getVisionVariableValue("VISION_XLUPL_LOG_FILE_PATH");
	    	if(uploadLogFilePathFromDB != null && !uploadLogFilePathFromDB.isEmpty()){
	    		downloadDir = uploadLogFilePathFromDB;
	    	}
	    	String uploadDataFilePathFromDB = getVisionVariableValue("VISION_XLUPL_DATA_FILE_PATH");
	    	if(uploadDataFilePathFromDB != null && !uploadDataFilePathFromDB.isEmpty()){
	    		uploadDir = uploadDataFilePathFromDB;
	    	}
	    	String buildLogsFilePathFromDB = getVisionVariableValue("JAVA_BUILDCRON_LOG_FILE_PATH");
	    	if(buildLogsFilePathFromDB != null && !buildLogsFilePathFromDB.isEmpty()){
	    		String[] buildLogPath = buildLogsFilePathFromDB.split("\\\\");
	    		int length = buildLogPath.length;
	    		buildLogsDir = buildLogPath[length-1];
	    		buildLogsDir = buildLogsFilePathFromDB;
	    	}
	    	String scriptPathFromDB = getVisionVariableValue("BUILDCRON_SCRIPTS_PATH");
	    	if(scriptPathFromDB != null && !scriptPathFromDB.isEmpty()){
	    		scriptDir = scriptPathFromDB;
	    	}
	    	String uploadFileChkIntervelFromDB = getVisionVariableValue("VISION_XLUPL_FILE_CHK_INTVL");
	    	if(uploadFileChkIntervelFromDB != null && !uploadFileChkIntervelFromDB.isEmpty()){
	    		if(ValidationUtil.isValidId(uploadFileChkIntervelFromDB))
	    			uploadFileChkIntervel = Integer.valueOf(uploadFileChkIntervelFromDB);
	    	}
	    	String uploadDataFilePathFromCB = getVisionVariableValue("VISION_XLCB_DATA_FILE_PATH");
	    	if(uploadDataFilePathFromCB != null && !uploadDataFilePathFromCB.isEmpty()){
	    		cbDir = uploadDataFilePathFromCB;
	    	}
	    	
	    }
	 private String formatDate1(FTPFile fileName) {
			String fileName1  = fileName.getName();
			String year = fileName1.substring(fileName1.length()-14,fileName1.length()-10);
			String month  = fileName1.substring(fileName1.length()-9,fileName1.length()-7);
			String day = fileName1.substring(fileName1.length()-6,fileName1.length()-4); 
	        return CommonUtils.getFixedLength(day, "0", 2)+"-"+CommonUtils.getFixedLength(month, "0", 2)+"-"+year;
	    }	
	 private List<FileInfoVb> createParentChildRelations(List<FileInfoVb> legalTreeList,String orderBy,int dirType, String stkHolder) throws IOException {
	        List<FileInfoVb> lResult = new ArrayList<FileInfoVb>(0);
	        Set set =new HashSet<FileInfoVb>();
	        //Top Roots are added. 
	        for(FileInfoVb fileVb:legalTreeList){
	        	if("Date".equalsIgnoreCase(orderBy)){
		        	//String date = fileVb.getName().substring(fileVb.getName().length()-14, fileVb.getName().length()-4);
		        	if(fileVb.getDate()!=null && fileVb.getDate()!=""){
		        		set.add(fileVb.getDate());
		             }
		        	
	        	}else{
	        		String fileNeme = "";
	        		if(dirType==2){
	        			int cout = StringUtils.countOccurrencesOf(fileVb.getName(), "_");
		        		if(cout == 0){
		        			int cout1 = StringUtils.countOccurrencesOf(fileVb.getName(), "-");
		        			if(cout1 == 0)
		        				fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 4);
		        			else
		        				fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 15);
		        		}else if(cout>1)
		        			fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 21);
	        		}else{
	        			int cout = StringUtils.countOccurrencesOf(fileVb.getName(), "_");
	        			if(cout==1){
	        				fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 4);
	        			}else if(cout>1){
	        				fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 20);
	        			}
	        		}
		        	if(fileNeme!=null && fileNeme.length()>0){
		        		set.add(fileNeme);
		             }
	        	}
	        }
	        for (Iterator iterator = set.iterator(); iterator.hasNext();) {
				String date = (String) iterator.next();
				FileInfoVb fileVb = new FileInfoVb();
				fileVb.setDescription(date);
				lResult.add(fileVb);
			}
	        //For each top node add all child's and to that child's add sub child's recursively.
	        for(FileInfoVb legalVb:lResult){
        		  addChilds(legalVb,legalTreeList,orderBy,dirType,stkHolder);
	        }
	       if("Date".equalsIgnoreCase(orderBy)){
	           final SimpleDateFormat dtF= new SimpleDateFormat("dd-MM-yyyy");
		        //set the empty lists to null. this is required for UI to display the leaf nodes properly.
		        Collections.sort(lResult, new Comparator<FileInfoVb>(){
		            public int compare (FileInfoVb m1, FileInfoVb m2){
		            	try {
							return dtF.parse(m1.getDescription()).compareTo(dtF.parse(m2.getDescription()));
						} catch (ParseException e) {
							return 0;
						}
		            }
		        });
		        Collections.reverse(lResult);
	       }else{
		        Collections.sort(lResult, new Comparator<FileInfoVb>(){
		            public int compare (FileInfoVb m1, FileInfoVb m2){
		            	return m1.getDescription().compareTo(m2.getDescription());
		            }
		        });
	       }
	        return lResult;
	    }
	 public void addChilds(FileInfoVb vObject, List<FileInfoVb> legalTreeListCopy,String orderBy,int dirType, String stkHolder) {
	        for(FileInfoVb fileTreeVb:legalTreeListCopy){
	        	if("Date".equalsIgnoreCase(orderBy)){
		        	//String date = fileTreeVb.getName().substring(fileTreeVb.getName().length()-14, fileTreeVb.getName().length()-4);
			        if(vObject.getDescription().equalsIgnoreCase(fileTreeVb.getDate())){
			        	String StName=fileTreeVb.getName();
			        	if(StName.contains(stkHolder)){
				        	if(vObject.getChildren() == null){
				        		vObject.setChildren(new ArrayList<FileInfoVb>(0));
				             }
				            fileTreeVb.setDescription(fileTreeVb.getName());
				            vObject.getChildren().add(fileTreeVb);
			        	}
			         }
	        	}else{
	        		String fileNeme = "";
	        		if(dirType==2){
	        			int cout = StringUtils.countOccurrencesOf(fileTreeVb.getName(), "_");
		        		if(cout == 0){
		        			int cout1 = StringUtils.countOccurrencesOf(fileTreeVb.getName(), "-");
		        			if(cout1 == 0)
		        				fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 4);
		        			else
		        				fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 15);
		        		}else if(cout>1)
		        			fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 21);
	        		}else{
	        			int cout = StringUtils.countOccurrencesOf(fileTreeVb.getName(), "_");
	        			if(cout==1){
	        				fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 4);
	        			}else if(cout>1){
	        				fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 20);
	        			}        			
	        		}
			        if(vObject.getDescription().equalsIgnoreCase(fileNeme)){
			        	String StName=fileTreeVb.getName();
			        	if(StName.contains(stkHolder)){
				        	if(vObject.getChildren() == null){
				        		vObject.setChildren(new ArrayList<FileInfoVb>(0));
				             }
				            fileTreeVb.setDescription(fileTreeVb.getName());
				            vObject.getChildren().add(fileTreeVb);
			        	}
			         }
	        	}
	        }
	    }
	 public class MyUserInfo implements UserInfo{
		    public String getPassword(){ return password; }
		    public boolean promptYesNo(String str){
		      return false;
		    }
		    public String getPassphrase(){ return null; }
		    public boolean promptPassphrase(String message){ return true; }
		    public boolean promptPassword(String message){ return false; }
		    
		    public void showMessage(String message){
		      return;
		    }
		}
	public String getCbDir() {
		return cbDir;
	}

	public void setCbDir(String cbDir) {
		this.cbDir = cbDir;
	}

	public String getUploadDir() {
		return uploadDir;
	}

	public void setUploadDir(String uploadDir) {
		this.uploadDir = uploadDir;
	}

	public String getDownloadDir() {
		return downloadDir;
	}

	public void setDownloadDir(String downloadDir) {
		this.downloadDir = downloadDir;
	}

	public String getBuildLogsDir() {
		return buildLogsDir;
	}

	public void setBuildLogsDir(String buildLogsDir) {
		this.buildLogsDir = buildLogsDir;
	}

	public String getTimezoneId() {
		return timezoneId;
	}

	public void setTimezoneId(String timezoneId) {
		this.timezoneId = timezoneId;
	}

	public String getScriptDir() {
		return scriptDir;
	}

	public void setScriptDir(String scriptDir) {
		this.scriptDir = scriptDir;
	}

	public int getUploadFileChkIntervel() {
		return uploadFileChkIntervel;
	}

	public void setUploadFileChkIntervel(int uploadFileChkIntervel) {
		this.uploadFileChkIntervel = uploadFileChkIntervel;
	}

	public String getScriptsProcessDir() {
		return scriptsProcessDir;
	}

	public void setScriptsProcessDir(String scriptsProcessDir) {
		this.scriptsProcessDir = scriptsProcessDir;
	}
	
	public ReportWriterDao getReportWriterDao() {
		return reportWriterDao;
	}

	public void setReportWriterDao(ReportWriterDao reportWriterDao) {
		this.reportWriterDao = reportWriterDao;
	}	
	public ExceptionCode getAdfListReportData(ReportsWriterVb reportsWriterVb){
		ExceptionCode exceptionCode = null;
		List<ColumnHeadersVb> columnHeaders = null;
		String reportsStg = "";
		try{
			String sessionId= String.valueOf(System.currentTimeMillis());
			reportsWriterVb.setSessionId(sessionId);
			reportsWriterVb.setReportTitle("Acquisition Status Report");
			logger.info("List Report Start at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			PromptTreeVb promptTree = getAdfSchedulesDao().callProcToPopulateAdfReportData(reportsWriterVb);
			logger.info("List Report End at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			if(promptTree == null || "1".equalsIgnoreCase(promptTree.getStatus())){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
				exceptionCode.setOtherInfo(reportsWriterVb);
				return exceptionCode;
			}
			if(ValidationUtil.isValid(reportsWriterVb.getDrillDownId())){
				List<ReportsWriterVb> list = getReportWriterDao().getReportSuiteDataByDDReportId(reportsWriterVb.getDrillDownId());
				if(list.size()>0){
					reportsWriterVb.setDrilDownList(list);
					reportsWriterVb.setDrillFlag(true);
				}else{
					reportsWriterVb.setDrillFlag(false); 
				}
			}else{
				reportsWriterVb.setDrillFlag(false); 
			}
			int captoinColumnCount = getReportWriterDao().getCaptionColumnCount(reportsWriterVb);
			reportsWriterVb.setCaptionLabelColCount(captoinColumnCount);
			columnHeaders = getReportWriterDao().getColumnHeaders(promptTree);
			List<String> coloumNames = new ArrayList<String>(columnHeaders.size());
			List<Integer> coloumNumbers = new ArrayList<Integer>(columnHeaders.size());
			for(ColumnHeadersVb colH:columnHeaders){
				if(colH.getColSpanNum() == 0){
					if(ValidationUtil.isValid(colH.getDbColumnName())){
						coloumNumbers.add(colH.getLabelColNum());
					}else{
						coloumNumbers.add(colH.getLabelColNum());
					}
				}
			}
			Collections.sort(coloumNumbers);
			for(int colNumber:coloumNumbers){
				for(ColumnHeadersVb colH:columnHeaders){
					if(colNumber == colH.getLabelColNum()){
						if(ValidationUtil.isValid(colH.getDbColumnName())){
							if(colH.getColSpanNum() == 0)
								coloumNames.add(colH.getDbColumnName());
						}else{
							if(colH.getColSpanNum() == 0)
								coloumNames.add(colH.getCaption());
						}
					}
				}
			}
			int maxOfRowLevels = getReportWriterDao().getMaxOfRowsInHeader(promptTree);
			int maxOfColumnCount = getReportWriterDao().getMaxOfColumCountInHeader(promptTree);
			reportsWriterVb.setLabelRowCount(maxOfRowLevels);
			reportsWriterVb.setLabelColCount(maxOfColumnCount);
			reportsStg = getReportWriterDao().getListReportDataAsXMLString(promptTree, coloumNames);
			reportsWriterVb.setTotalRows(promptTree.getTotalRows());
			getReportWriterDao().callProcToCleanUpTables(reportsWriterVb);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setRequest(columnHeaders);
			exceptionCode.setOtherInfo(reportsWriterVb);
			exceptionCode.setResponse(reportsStg);
			/*int retVal = getReportWriterDao().InsetAuditTrialDataForReports(reportsWriterVb,"");
			if(retVal!=Constants.SUCCESSFUL_OPERATION){
				logger.error("Error  inserting into rs_Schedule Audit");
			}*/
			logger.info("List Report Response at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error("List Report Exception at: " + reportsWriterVb.getReportId()+" : "+reportsWriterVb.getReportTitle());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(reportsWriterVb);
			exceptionCode.setRequest(columnHeaders);
			exceptionCode.setResponse(reportsStg);			
			return exceptionCode;
		}
		return exceptionCode;
	}

	
}
/*class SubbuildNumberStore{
	private Integer lActualSubBuildNumber =1;
	private Integer lAssignedSubBuildNumber =1;
	private ArrayList<Integer> lBsdSequenceList = new ArrayList<Integer>();
	public Integer getLActualSubBuildNumber() {
		return lActualSubBuildNumber;
	}
	public void setLActualSubBuildNumber(Integer actualSubBuildNumber) {
		lActualSubBuildNumber = actualSubBuildNumber;
	}
	public Integer getLAssignedSubBuildNumber() {
		return lAssignedSubBuildNumber;
	}
	public void setLAssignedSubBuildNumber(Integer assignedSubBuildNumber) {
		lAssignedSubBuildNumber = assignedSubBuildNumber;
	}
	public ArrayList<Integer> getLBsdSequenceList() {
		return lBsdSequenceList;
	}
	public void setLBsdSequenceList(ArrayList<Integer> bsdSequenceList) {
		lBsdSequenceList = bsdSequenceList;
	}
}*/
