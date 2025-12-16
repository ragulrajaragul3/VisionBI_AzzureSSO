package com.vision.dao;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ADFAcqVersionsVb;
import com.vision.vb.ADFProcessAuditTrailVb;
import com.vision.vb.ADFProcessControlVb;
import com.vision.vb.ADFProcessProCVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptTreeVb;

public class ADFProcessServiceDao extends AbstractDao<ADFProcessControlVb>{
	
	Connection connection = null;
	public String getVisionBusinessDate(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("SELECT TO_CHAR(BUSINESS_DATE,'DD-MON-RRRR') BUSINESS_DATE  FROM VISION_BUSINESS_DAY  WHERE COUNTRY ||'-'|| LE_BOOK=?",
				args,String.class);
	}
	
/*	public String getMacroValue(String connectivityDetails, String dataBaseColumn){
		Object params[] = new Object[6];
		params[0] = connectivityDetails;
		params[1] = dataBaseColumn;
		params[2] = connectivityDetails;
		params[3] = connectivityDetails;
		params[4] = dataBaseColumn;
		params[5] = dataBaseColumn;
		String returnValue =getJdbcTemplate().queryForObject("SELECT "+
			    " SUBSTR(SUBSTR(STR,INSTR(STR,'$@!',1)+3),1,INSTR(SUBSTR(STR,INSTR(STR,'$@!',1)+3),'#}')-1) ParamVar"+
			    " FROM "+
			    " (SELECT"+ 
			    " Case When INSTR( ? , ? ) > 0 Then"+ 
			    " SUBSTR( ? ,INSTR( ? , ? )+LENGTH( ? ))"+ 
			    " Else"+
			    " NULL"+
			    " End STR"+
			    " FROM DUAL)",
	    	params,String.class);
		return (!ValidationUtil.isValid(returnValue) ? "" : returnValue);
	}*/	
	
	public PromptTreeVb callProcToPopulateReportData(String environmentParam){
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			connection = getConnection();
			cs = connection.prepareCall("{call PR_DATAACQUISITION_SCHEDULING (?, ?, ?, ?)}");
			cs.setString(1, environmentParam);
	        cs.registerOutParameter(2, java.sql.Types.VARCHAR); //Status
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Error Message
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Result String Message
			ResultSet rs = cs.executeQuery();
            promptTreeVb.setStatus(cs.getString(2));
            promptTreeVb.setErrorMessage(cs.getString(3));
		    rs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
		    	promptTreeVb.setStatus("-1");
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			promptTreeVb.setStatus("-1");
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
		return promptTreeVb;
	}
	
	public PromptTreeVb callProcToScheduleBuilds(String environmentParam){
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			connection = getConnection();
			cs = connection.prepareCall("{call PR_BNR_BUILD_SCHEDULING (?, ?, ?, ?)}");
			cs.setString(1, environmentParam);
	        cs.registerOutParameter(2, java.sql.Types.VARCHAR); //Status
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Error Message
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Result String Message
			ResultSet rs = cs.executeQuery();
            promptTreeVb.setStatus(cs.getString(2));
            promptTreeVb.setErrorMessage(cs.getString(3));
		    rs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
		    	promptTreeVb.setStatus("-1");
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			promptTreeVb.setStatus("-1");
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
		return promptTreeVb;
	}
	
	public ADFProcessProCVb callReadinessProc(ADFProcessControlVb vObject, String acquisitionReadinessScripts){
		CallableStatement cs =  null;
		ADFProcessProCVb adfProcessProCVb =  new ADFProcessProCVb();
		String procedure = "";
		try{
			connection = getConnection();
			procedure = CommonUtils.replaceMacroValues(vObject, acquisitionReadinessScripts);
			int outPrams = StringUtils.countMatches(procedure, "OUTPUT_");
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			logger.info("Readiness Script : "+procedure);
			cs = connection.prepareCall("{call "+procedure+"}");
			for(int idx= 1;idx<=outPrams; idx++){
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}
			ResultSet rs = cs.executeQuery();
			for(int idx= 1;idx<=outPrams; idx++){
				if(idx == 1) adfProcessProCVb.setStatus(cs.getString(1));
				if(idx == 2) adfProcessProCVb.setErrorMessage(cs.getString(2));
			}
		    rs.close();
		    logger.info("Readiness Script Return : "+adfProcessProCVb.getStatus());
		    if("-1".equalsIgnoreCase(adfProcessProCVb.getStatus())){
		    	strErrorDesc = adfProcessProCVb.getErrorMessage();
		    	updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
		    	InsetAuditTrialData(vObject, "Readiness Process : Execute "+vObject.getSourceScriptType()+" Failed ", "Readiness Process : Execute Execute "+vObject.getSourceScriptType()+" Failed : ["+procedure+"]  Error : "+adfProcessProCVb.getErrorMessage().trim());
		    	adfProcessProCVb.setStatus("-1");
		    }else{
		    	updateStausOfEachProcess(vObject, "ACQUISITION_READINESS_FLAG", "Y");
				InsetAuditTrialData(vObject, "Readiness Process : Execute   "+vObject.getSourceScriptType()+" Successfully ", "Execute "+vObject.getSourceScriptType()+" Successfully : ["+procedure+"]");
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			//InsetAuditTrialData(vObject, "Execute Procedure Failed ", ex.getMessage().trim());
			InsetAuditTrialData(vObject, "Readiness Process : Execute  "+vObject.getSourceScriptType()+" Failed ", "Readiness Process : Execute Execute "+vObject.getSourceScriptType()+" Failed : ["+procedure+"]  Error : "+ex.getMessage().trim());
			updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			updateExtractionErrorCount(vObject);
			return adfProcessProCVb;
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
			
		}
		return adfProcessProCVb;
	}
	
	public List<ADFProcessControlVb> getAdfProcessControlsData(ADFProcessControlVb object){
		String query = "SELECT T1.COUNTRY, T1.LE_BOOK, To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, To_Char(T1.BUSINESS_DATE, 'RRRRMM') YEAR_MONTH, to_char(t1.business_date, 'RRRRMMDD') BUSINESS_DATE_RRRRMMDD, "+
				" 	T1.EXCEL_TEMPLATE_ID, T1.TEMPLATE_NAME, T1.FILE_PATTERN, T2.FEED_STG_NAME, T2.GENERAL_DESCRIPTION , "+
				"   To_Char(T1.NEXT_PROCESS_TIME, 'DD-MON-RRRR HH24:MI:SS') NEXT_PROCESS_TIME, T1.ACQUISITION_PROCESS_TYPE_AT, "+
				" 	T1.ACQUISITION_PROCESS_TYPE, T1.CONNECTIVITY_TYPE_AT, T1.CONNECTIVITY_TYPE, replace(replace(T1.CONNECTIVITY_DETAILS,chr(10),' '),chr(9),' ') CONNECTIVITY_DETAILS, "+
				" 	T1.DATABASE_TYPE_AT, T1.DATABASE_TYPE, replace(replace(T1.DATABASE_CONNECTIVITY_DETAILS,chr(10),' '),chr(9),' ') DATABASE_CONNECTIVITY_DETAILS, "+
				" 	T1.SERVER_FOLDER_DETAILS, T1.SOURCE_SCRIPT_TYPE_AT, T1.SOURCE_SCRIPT_TYPE, T1.SOURCE_SERVER_SCRIPTS, T1.TARGET_SCRIPT_TYPE_AT, "+
				" 	T1.TARGET_SCRIPT_TYPE, T1.TARGET_SERVER_SCRIPTS, T1.READINESS_SCRIPTS_TYPE_AT, T1.READINESS_SCRIPTS_TYPE, T1.ACQUISITION_READINESS_SCRIPTS, "+
				" 	T1.FREQUENCY_PROCESS_AT, T1.FREQUENCY_PROCESS, To_Char(T1.START_TIME, 'DD-MON-RRRR HH24:MI:SS') START_TIME, To_Char(T1.END_TIME, 'DD-MON-RRRR HH24:MI:SS') END_TIME, "+
				" 	T1.PROCESS_SEQUENCE, T1.ACCESS_PERMISSION, T1.ACQUISITION_READINESS_FLAG, T1.RECORDS_FETCHED_COUNT, T1.ACQUISITION_STATUS_AT, T1.ACQUISITION_STATUS, "+
				" 	T1.INTEGRITY_SCRIPT_TYPE_AT, T1.INTEGRITY_SCRIPT_TYPE, T1.INTEGRITY_SCRIPT_NAME, To_Char(T1.ALERT1_TIMESLOT, 'DD-MON-RRRR HH24:MI:SS') ALERT1_TIMESLOT, T1.ALERT1_EMAIL_IDS, T1.ALERT1_MOBILE_NO, "+
				" 	To_Char(T1.ALERT2_TIMESLOT, 'DD-MON-RRRR HH24:MI:SS') ALERT2_TIMESLOT, T1.ALERT2_EMAIL_IDS, T1.ALERT2_MOBILE_NO, "+
				" 	To_Char(T1.ALERT3_TIMESLOT, 'DD-MON-RRRR HH24:MI:SS') ALERT3_TIMESLOT, T1.ALERT3_EMAIL_IDS, T1.ALERT3_MOBILE_NO, "+
				" 	T1.ADF_SUCCESSFUL_EMAIL_IDS, T1.ADF_FAILED_EMAIL_IDS, To_Char(T1.AUTOAUTH_TIME, 'DD-MON-RRRR HH24:MI:SS') AUTOAUTH_TIME, "+
				" 	T1.ACQU_PROCESSCONTROL_STATUS_NT, T1.ACQU_PROCESSCONTROL_STATUS, T1.RECORD_INDICATOR_NT, "+
				" 	T1.RECORD_INDICATOR, T1.MAKER, T1.VERIFIER, T1.INTERNAL_STATUS, T1.DEBUG_MODE, "+
				"   T1.PREACTIVITY_SCRIPT_TYPE_AT, T1.PREACTIVITY_SCRIPT_TYPE, T1.PREACTIVITY_SCRIPTS, "+
				"  To_Char(T1.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, "+
				"  To_Char(T1.DATE_LAST_EXTRACTION, 'DD-MON-RRRR') DATE_LAST_EXTRACTION, "+
				"  To_Char(T1.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION, t2.FEED_CATEGORY, t2.PROGRAM, t2.DEFAULT_ACQ_PROCESS_TYPE "+
				" FROM ADF_PROCESS_CONTROL T1, TEMPLATE_NAMES T2 "+ 
				" WHERE NVL(T1.ACQUISITION_STATUS, 'YTP') IN ('YTP','EXTERR', 'UPLRESUB', 'INTRESUB') AND T1.TEMPLATE_NAME = T2. TEMPLATE_NAME" +
				" AND T1.NEXT_PROCESS_TIME BETWEEN START_TIME AND END_TIME"+
				" AND T1.NEXT_PROCESS_TIME   <= sysdate AND COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') "+
				" AND T1.PROCESS_SEQUENCE = (SELECT MIN(PROCESS_SEQUENCE) FROM ADF_PROCESS_CONTROL T3 WHERE  "+
				" NVL(T3.ACQUISITION_STATUS, 'YTP') IN ('YTP','EXTERR', 'UPLRESUB', 'INTRESUB') AND T1.COUNTRY = T3.COUNTRY AND T1.LE_BOOK = T3.LE_BOOK  AND T1.BUSINESS_DATE = T3.BUSINESS_DATE "+
				" AND T1.NEXT_PROCESS_TIME BETWEEN START_TIME AND END_TIME "+
				" AND T1.NEXT_PROCESS_TIME   <= sysdate AND ACQUISITION_PROCESS_TYPE = 'ADF' "
				+ " AND AUTH_ID IS NULL AND ( ((T3.ACQUISITION_STATUS = 'EXTERR')  AND ((MOD( NVL(T3.EXT_ITERATION_COUNT+1, -1), "+object.getExtractionCount()+")) != 0)) or T3.ACQUISITION_STATUS != 'EXTERR') ) "
				+ " AND AUTH_ID IS NULL AND ( ((T1.ACQUISITION_STATUS = 'EXTERR')  AND ((MOD( NVL(T1.EXT_ITERATION_COUNT+1, -1), "+object.getExtractionCount()+")) != 0)) or T1.ACQUISITION_STATUS != 'EXTERR')  "+
				" ORDER BY T1.BUSINESS_DATE, T1.COUNTRY, T1.LE_BOOK, T1.PROCESS_SEQUENCE ";
		Object objParams[] = new Object[3];
		objParams[0] =object.getCountry();
		objParams[1] =object.getLeBook();
		objParams[2] =object.getBusinessDate();
		
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFProcessControlVb adfProcessControlVb = new ADFProcessControlVb();
					if(rs.getString("FEED_CATEGORY") != null)
						adfProcessControlVb.setFeedCategory(rs.getString("FEED_CATEGORY"));
					else
						adfProcessControlVb.setFeedCategory("");
					if(rs.getString("PROGRAM") != null)
						adfProcessControlVb.setProgram(rs.getString("PROGRAM"));
					else
						adfProcessControlVb.setProgram("");
					if(rs.getString("DEFAULT_ACQ_PROCESS_TYPE") != null)
						adfProcessControlVb.setDefaultAcqProcessType(rs.getString("DEFAULT_ACQ_PROCESS_TYPE"));
					else
						adfProcessControlVb.setDefaultAcqProcessType("");
					if(rs.getString("YEAR_MONTH") != null)
						adfProcessControlVb.setYearMonth(rs.getString("YEAR_MONTH"));
					else
						adfProcessControlVb.setYearMonth("");
					if(rs.getString("DATE_LAST_EXTRACTION") != null)
						adfProcessControlVb.setDateLastRun(rs.getString("DATE_LAST_EXTRACTION"));
					else
						adfProcessControlVb.setDateLastRun("");
					if(rs.getString("GENERAL_DESCRIPTION") != null){
						adfProcessControlVb.setTemplateDescription(rs.getString("GENERAL_DESCRIPTION"));
					}else
						adfProcessControlVb.setTemplateDescription("");
					if(rs.getString("FEED_STG_NAME") != null){
						adfProcessControlVb.setFeedStgName(rs.getString("FEED_STG_NAME"));
					}else
						adfProcessControlVb.setFeedStgName("");
					if(rs.getString("COUNTRY") != null)
						adfProcessControlVb.setCountry(rs.getString("COUNTRY"));
					else
						adfProcessControlVb.setCountry("");
					if(rs.getString("LE_BOOK") != null)
						adfProcessControlVb.setLeBook(rs.getString("LE_BOOK"));
					else
						adfProcessControlVb.setLeBook("");
					if(rs.getString("BUSINESS_DATE") != null)
						adfProcessControlVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					else
						adfProcessControlVb.setBusinessDate("");
					if(rs.getString("BUSINESS_DATE_RRRRMMDD") != null)
						adfProcessControlVb.setBusinessDateInYerMonthDateFormat(rs.getString("BUSINESS_DATE_RRRRMMDD"));
					if(rs.getString("TEMPLATE_NAME") != null)
						adfProcessControlVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
					else
						adfProcessControlVb.setTemplateName("");
					if(rs.getString("EXCEL_TEMPLATE_ID") != null)
						adfProcessControlVb.setExcelTemplateId(rs.getString("EXCEL_TEMPLATE_ID"));					
					else
						adfProcessControlVb.setExcelTemplateId("");
					if(rs.getString("FILE_PATTERN") != null)
						adfProcessControlVb.setFilePattern(rs.getString("FILE_PATTERN"));
					else
						adfProcessControlVb.setFilePattern("");
					if(rs.getString("NEXT_PROCESS_TIME") != null)
						adfProcessControlVb.setNextProcessTime(rs.getString("NEXT_PROCESS_TIME"));
					else
						adfProcessControlVb.setNextProcessTime("");
					adfProcessControlVb.setAcquisitionProcessTypeAt(rs.getInt("ACQUISITION_PROCESS_TYPE_AT"));
					if(rs.getString("ACQUISITION_PROCESS_TYPE") != null)
						adfProcessControlVb.setAcquisitionProcessType(rs.getString("ACQUISITION_PROCESS_TYPE"));
					else
						adfProcessControlVb.setAcquisitionProcessType("");
					adfProcessControlVb.setConnectivityTypeAt(rs.getInt("CONNECTIVITY_TYPE_AT"));
					if(rs.getString("CONNECTIVITY_TYPE") != null)
						adfProcessControlVb.setConnectivityType(rs.getString("CONNECTIVITY_TYPE"));
					else
						adfProcessControlVb.setConnectivityType("");
					if(rs.getString("CONNECTIVITY_DETAILS") != null)
					adfProcessControlVb.setConnectivityDetails(rs.getString("CONNECTIVITY_DETAILS"));
//					if(rs.getString("PORT_NUMBER") != null)
//						adfProcessControlVb.setPortNumber(rs.getString("PORT_NUMBER"));
					adfProcessControlVb.setDatabaseTypeAt(rs.getInt("DATABASE_TYPE_AT"));
					if(rs.getString("DATABASE_TYPE") != null)
						adfProcessControlVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
					else
						adfProcessControlVb.setDatabaseType("");
					if(rs.getString("DATABASE_CONNECTIVITY_DETAILS") != null)
						adfProcessControlVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
					else
						adfProcessControlVb.setDatabaseConnectivityDetails("");
					if(rs.getString("SERVER_FOLDER_DETAILS") != null)
						adfProcessControlVb.setServerFolderDetails(rs.getString("SERVER_FOLDER_DETAILS"));
					else
						adfProcessControlVb.setServerFolderDetails("");
					adfProcessControlVb.setSourceScriptTypeAt(rs.getInt("SOURCE_SCRIPT_TYPE_AT"));
					if(rs.getString("SOURCE_SCRIPT_TYPE") != null)
						adfProcessControlVb.setSourceScriptType(rs.getString("SOURCE_SCRIPT_TYPE"));
					else
						adfProcessControlVb.setSourceScriptType("");
					if(rs.getString("SOURCE_SERVER_SCRIPTS") != null)
						adfProcessControlVb.setSourceServerScripts(rs.getString("SOURCE_SERVER_SCRIPTS"));
					else
						adfProcessControlVb.setSourceServerScripts("");
					adfProcessControlVb.setTargetScriptTypeAt(rs.getInt("TARGET_SCRIPT_TYPE_AT"));
					if(rs.getString("TARGET_SCRIPT_TYPE") != null)
						adfProcessControlVb.setTargetScriptType(rs.getString("TARGET_SCRIPT_TYPE"));
					else
						adfProcessControlVb.setTargetScriptType("");
					if(rs.getString("TARGET_SERVER_SCRIPTS") != null)
						adfProcessControlVb.setTargetServerScripts(rs.getString("TARGET_SERVER_SCRIPTS"));
					else
						adfProcessControlVb.setTargetServerScripts("");
					adfProcessControlVb.setReadinessScriptTypeAt(rs.getInt("READINESS_SCRIPTS_TYPE_AT"));
					if(rs.getString("READINESS_SCRIPTS_TYPE") != null)
						adfProcessControlVb.setReadinessScriptType(rs.getString("READINESS_SCRIPTS_TYPE"));					
					else
						adfProcessControlVb.setReadinessScriptType("");
					if(rs.getString("ACQUISITION_READINESS_SCRIPTS") != null)
						adfProcessControlVb.setAcquisitionReadinessScripts(rs.getString("ACQUISITION_READINESS_SCRIPTS"));
					else
						adfProcessControlVb.setAcquisitionReadinessScripts("");
					adfProcessControlVb.setFrequencyProcessAt(rs.getInt("FREQUENCY_PROCESS_AT"));
					if(rs.getString("FREQUENCY_PROCESS") != null)
						adfProcessControlVb.setFrequencyProcess(rs.getString("FREQUENCY_PROCESS"));
					else
						adfProcessControlVb.setFrequencyProcess("");
					if(rs.getString("START_TIME") != null)
						adfProcessControlVb.setStartTime(rs.getString("START_TIME"));
					else
						adfProcessControlVb.setStartTime("");
					if(rs.getString("END_TIME") != null)
						adfProcessControlVb.setEndTime(rs.getString("END_TIME"));
					else
						adfProcessControlVb.setEndTime("");
					if(rs.getString("PROCESS_SEQUENCE") != null)
						adfProcessControlVb.setProcessSequence(rs.getString("PROCESS_SEQUENCE"));
					else
						adfProcessControlVb.setProcessSequence("");
					if(rs.getString("ACCESS_PERMISSION") != null)
						adfProcessControlVb.setAccessPermision(rs.getString("ACCESS_PERMISSION"));
					else
						adfProcessControlVb.setAccessPermision("");
					if(rs.getString("ACQUISITION_READINESS_FLAG") != null)
						adfProcessControlVb.setAcquisitionReadinessFlag(rs.getString("ACQUISITION_READINESS_FLAG"));
					else
						adfProcessControlVb.setAcquisitionReadinessFlag("");
					if(rs.getString("RECORDS_FETCHED_COUNT") != null)
						adfProcessControlVb.setRecordsFetchedCount(rs.getString("RECORDS_FETCHED_COUNT"));
					else
						adfProcessControlVb.setRecordsFetchedCount("");
					adfProcessControlVb.setAcquisitionStatusAt(rs.getInt("ACQUISITION_STATUS_AT"));
					if(rs.getString("ACQUISITION_STATUS") != null)
						adfProcessControlVb.setAcquisitionStatus(rs.getString("ACQUISITION_STATUS"));
					else
						adfProcessControlVb.setAcquisitionStatus("");
					adfProcessControlVb.setIntegrityScriptTypeAt(rs.getInt("INTEGRITY_SCRIPT_TYPE_AT"));
					if(rs.getString("INTEGRITY_SCRIPT_TYPE") != null)
						adfProcessControlVb.setIntegrityScriptType(rs.getString("INTEGRITY_SCRIPT_TYPE"));
					else
						adfProcessControlVb.setIntegrityScriptType("");
					if(rs.getString("INTEGRITY_SCRIPT_NAME") != null)
						adfProcessControlVb.setIntegrityScriptName(rs.getString("INTEGRITY_SCRIPT_NAME"));
					else
						adfProcessControlVb.setIntegrityScriptName("");
					if(rs.getString("ALERT1_TIMESLOT") != null)
						adfProcessControlVb.setAlert1Timeslot(rs.getString("ALERT1_TIMESLOT"));
					else
						adfProcessControlVb.setAlert1Timeslot("");
					if(rs.getString("ALERT1_EMAIL_IDS") != null)
						adfProcessControlVb.setAlert1EmailIds(rs.getString("ALERT1_EMAIL_IDS"));
					else
						adfProcessControlVb.setAlert1EmailIds("");
					if(rs.getString("ALERT1_MOBILE_NO") != null)
						adfProcessControlVb.setAlert1MobileNo(rs.getString("ALERT1_MOBILE_NO"));
					else
						adfProcessControlVb.setAlert1MobileNo("");
					if(rs.getString("ALERT2_TIMESLOT") != null)
						adfProcessControlVb.setAlert2Timeslot(rs.getString("ALERT2_TIMESLOT"));
					else
						adfProcessControlVb.setAlert2Timeslot("");
					if(rs.getString("ALERT2_EMAIL_IDS") != null)
						adfProcessControlVb.setAlert2EmailIds(rs.getString("ALERT2_EMAIL_IDS"));
					else
						adfProcessControlVb.setAlert2EmailIds("");
					if(rs.getString("ALERT2_MOBILE_NO") != null)
						adfProcessControlVb.setAlert2MobileNo(rs.getString("ALERT2_MOBILE_NO"));
					else
						adfProcessControlVb.setAlert2MobileNo("");
					if(rs.getString("ALERT3_TIMESLOT") != null)
						adfProcessControlVb.setAlert3Timeslot(rs.getString("ALERT3_TIMESLOT"));
					else
						adfProcessControlVb.setAlert3Timeslot("");
					if(rs.getString("ALERT3_EMAIL_IDS") != null)
						adfProcessControlVb.setAlert3EmailIds(rs.getString("ALERT3_EMAIL_IDS"));
					else
						adfProcessControlVb.setAlert3EmailIds("");
					if(rs.getString("ALERT3_MOBILE_NO") != null)
						adfProcessControlVb.setAlert3MobileNo(rs.getString("ALERT3_MOBILE_NO"));
					else
						adfProcessControlVb.setAlert3MobileNo("");
					if(rs.getString("ADF_SUCCESSFUL_EMAIL_IDS") != null)
						adfProcessControlVb.setAdfSuccessfulEmailIds(rs.getString("ADF_SUCCESSFUL_EMAIL_IDS"));
					else
						adfProcessControlVb.setAdfSuccessfulEmailIds("");
					if(rs.getString("ADF_FAILED_EMAIL_IDS") != null)
						adfProcessControlVb.setAdfFailedEmailIds(rs.getString("ADF_FAILED_EMAIL_IDS"));
					else
						adfProcessControlVb.setAdfFailedEmailIds("");
					if(rs.getString("AUTOAUTH_TIME") != null)
						adfProcessControlVb.setAutoauthTime(rs.getString("AUTOAUTH_TIME"));
					else
						adfProcessControlVb.setAutoauthTime("");
					if(rs.getString("DEBUG_MODE") !=null){
						adfProcessControlVb.setDebugMode(rs.getString("DEBUG_MODE"));
					}else
						adfProcessControlVb.setDebugMode("");
					adfProcessControlVb.setPreActivityScriptTypeAt(rs.getInt("PREACTIVITY_SCRIPT_TYPE_AT"));
					if(rs.getString("PREACTIVITY_SCRIPT_TYPE") != null)
						adfProcessControlVb.setPreActivityScriptType(rs.getString("PREACTIVITY_SCRIPT_TYPE"));
					else
						adfProcessControlVb.setPreActivityScriptType("");
					if(rs.getString("PREACTIVITY_SCRIPTS") != null)
						adfProcessControlVb.setPreActivityScript(rs.getString("PREACTIVITY_SCRIPTS"));
					else
						adfProcessControlVb.setPreActivityScript("");
					
					adfProcessControlVb.setAcquProcesscontrolStatusNt(rs.getInt("ACQU_PROCESSCONTROL_STATUS_NT"));
					adfProcessControlVb.setAcquProcesscontrolStatus(rs.getInt("ACQU_PROCESSCONTROL_STATUS"));
					adfProcessControlVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
					adfProcessControlVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
					adfProcessControlVb.setMaker(rs.getLong("MAKER"));
					adfProcessControlVb.setVerifier(rs.getLong("VERIFIER"));
					adfProcessControlVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
					adfProcessControlVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
					adfProcessControlVb.setDateLastModified(rs.getString("DATE_CREATION"));
					return adfProcessControlVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper, objParams);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public List<ADFProcessControlVb> getDistinctOfAdfProcessControlsData(int extIrerationCnt){
		String query = "SELECT DISTINCT COUNTRY, LE_BOOK, To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE FROM ADF_PROCESS_CONTROL T1  "+
                 " WHERE NVL(T1.ACQUISITION_STATUS, 'YTP') IN ('YTP','EXTERR', 'UPLRESUB', 'INTRESUB')  "+
                 " AND ACQUISITION_PROCESS_TYPE = 'ADF' "+
                 " AND T1.NEXT_PROCESS_TIME BETWEEN START_TIME AND END_TIME "+
                 " AND T1.NEXT_PROCESS_TIME   <= sysdate  AND NOT EXISTS (SELECT 'X' FROM ADF_PROCESS_CONTROL T2"+
                 " WHERE T2.COUNTRY = T1.COUNTRY AND T2.LE_BOOK = T1.LE_BOOK AND T2.BUSINESS_DATE = T1.BUSINESS_DATE AND  T2.AUTH_ID IS NOT NULL) ";
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFProcessControlVb adfProcessControlVb = new ADFProcessControlVb();
					if(rs.getString("COUNTRY") != null)
						adfProcessControlVb.setCountry(rs.getString("COUNTRY"));
					if(rs.getString("LE_BOOK") != null)
						adfProcessControlVb.setLeBook(rs.getString("LE_BOOK"));
					if(rs.getString("BUSINESS_DATE") != null)
						adfProcessControlVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					return adfProcessControlVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public int getMaxSequence(ADFProcessControlVb vObject){
		
		final int intKeyFieldsCount = 5;
		int count = 0;
		String strQuery = new String("SELECT NVL(MAX(AUDIT_TRAIL_SEQUENCE_ID), 100000) FROM ADF_AUDIT_TRAIL WHERE COUNTRY = ? AND LE_BOOK = ? "
				+ "AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') "
				+ "AND FEED_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getBusinessDate();
		objParams[3] =vObject.getFeedDate();
		objParams[4] =vObject.getTemplateName();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int InsetAuditTrialData(ADFProcessControlVb vObject, String description, String detailDesc){
		ADFProcessAuditTrailVb adfProcessAuditTrailVb = new ADFProcessAuditTrailVb();
		adfProcessAuditTrailVb.setCountry(vObject.getCountry());
		adfProcessAuditTrailVb.setLeBook(vObject.getLeBook());
		adfProcessAuditTrailVb.setBusinessDate(vObject.getBusinessDate());
		adfProcessAuditTrailVb.setFeedDate(vObject.getFeedDate());
		adfProcessAuditTrailVb.setTemplateName(vObject.getTemplateName());
		adfProcessAuditTrailVb.setAuditDescription(description);
		adfProcessAuditTrailVb.setAuditDescriptionDetail(detailDesc);
		adfProcessAuditTrailVb.setTypeOfAlert("NA");
		adfProcessAuditTrailVb.setAlertType(9999);
		int maxSeq = getMaxSequence(vObject);
/*		int versionNO = vObject.getVersionNo();
		int maxSeq = (versionNO == 0 ? 1*100000 : versionNO*100000);
		if("YTP".equalsIgnoreCase(vObject.getAcquisitionStatus())){
			maxSeq = getMaxSequence(vObject);
		}*/
		adfProcessAuditTrailVb.setAuditTrailSequenceId(maxSeq+1);
		
		int intValue = insetAuditTrailAdfProcessData(adfProcessAuditTrailVb);
		return intValue;
	}
	
	public int insetAuditTrailAdfProcessData(ADFProcessAuditTrailVb vObject){
		String query = "Insert Into ADF_AUDIT_TRAIL (COUNTRY, LE_BOOK, BUSINESS_DATE, FEED_DATE, TEMPLATE_NAME, AUDIT_TRAIL_SEQUENCE_ID, "+
				" DATETIME_STAMP, AUDIT_DESCRIPTION, AUDIT_DESCRIPTION_DETAIL, TYPE_OF_ALERT_AT, TYPE_OF_ALERT, "+
				" ALERT_TYPE_NT, ALERT_TYPE, ACTION_STATUS_NT, ACTION_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
				" Values (?, ?, To_Date(?, 'DD-MON-RRRR'), To_Date(?, 'DD-MON-RRRR HH24:MI:SS'), ?, ?, Sysdate, ?, ?, ?, ?, ?, ?, ?, ?, Sysdate, Sysdate ) "; 
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getFeedDate(), vObject.getTemplateName(), vObject.getAuditTrailSequenceId()
				, vObject.getAuditDescription(), vObject.getAuditDescriptionDetail(), vObject.getTypeOfAlertAt(), vObject.getTypeOfAlert(), vObject.getAlertTypeNt(), vObject.getAlertType()
				, vObject.getActionStatusNt(), vObject.getActionStatus()};
		return getJdbcTemplate().update(query,args);
	}
	
	
	public int updateStausOfEachProcess(ADFProcessControlVb vObject, String columnName, String statusValue){
		String query = "UPDATE ADF_PROCESS_CONTROL set "+columnName+" = ? WHERE COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ? ";
		Object args[] = {statusValue, vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getTemplateName()};
		return getJdbcTemplate().update(query,args);
	}
	
	public int updateNextProcess(ADFProcessControlVb vObject, String columnName, String statusValue){
		// If the DB not connected the Extend the Next Process Time to Based on Vision Variable 'ADF_IDLE_TIME'
		String query = "UPDATE ADF_PROCESS_CONTROL set "+columnName+" = ?, NEXT_PROCESS_TIME = (SELECT NEXT_PROCESS_TIME+((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE =  'ADF_IDLE_TIME') /60)/1440 FROM ADF_PROCESS_CONTROL WHERE COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MM-RRRR') AND TEMPLATE_NAME = ?)  "
				+ "WHERE COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ? ";
		Object args1[] = {statusValue, vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getTemplateName(), vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getTemplateName()};
		return getJdbcTemplate().update(query,args1);
	}
	
	public int updateLastExtractionDate(ADFProcessControlVb vObject, String  tableName, String columnName, String columnValue){
		String query = "UPDATE "+tableName+" set "+columnName+" = TO_DATE(?, 'DD-MM-RRRR')  WHERE COUNTRY = ? AND LE_BOOK = ? AND TEMPLATE_NAME = ? AND BUSINESS_DATE >= TO_DATE(?, 'DD-MM-RRRR')";
		Object args[] = {columnValue, vObject.getCountry(), vObject.getLeBook(), vObject.getTemplateName(), columnValue};
		return getJdbcTemplate().update(query,args);
	}
	public int updateExtractionErrorCount(ADFProcessControlVb vObject){
		String query = "UPDATE ADF_PROCESS_CONTROL SET  EXT_ITERATION_COUNT = (SELECT NVL(MAX(EXT_ITERATION_COUNT), 0)+1 FROM ADF_PROCESS_CONTROL WHERE COUNTRY = ? AND LE_BOOK = ? AND TEMPLATE_NAME = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MM-RRRR'))  "
				+ "WHERE COUNTRY = ? AND LE_BOOK = ? AND TEMPLATE_NAME = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MM-RRRR')";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getTemplateName(), vObject.getBusinessDate(), vObject.getCountry(), vObject.getLeBook(), vObject.getTemplateName(), vObject.getBusinessDate()};
		return getJdbcTemplate().update(query,args);
	}
	public ADFProcessProCVb callAdfPcoessProc(ADFProcessControlVb vObject, String scripts){
		CallableStatement cs =  null;
		ADFProcessProCVb adfProcessProCVb =  new ADFProcessProCVb();
		String procedure = scripts;
		try{
			connection = getConnection();
			int outPrams = StringUtils.countMatches(procedure, "OUTPUT_");
			procedure = procedure.replaceAll("#OUTPUT_STATUS#", "?");
			procedure = procedure.replaceAll("#OUTPUT_ERRORMSG#", "?");
			logger.info("Executiong PL SQL Script : "+procedure);
			cs = connection.prepareCall("{call "+procedure+"}");
			for(int idx= 1;idx<=outPrams; idx++){
				cs.registerOutParameter(idx, java.sql.Types.VARCHAR);
			}
			
			ResultSet rs = cs.executeQuery();
			adfProcessProCVb.setStatus(cs.getString(1));
			adfProcessProCVb.setErrorMessage(cs.getString(2));
		    rs.close();
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			InsetAuditTrialData(vObject, "Execute "+vObject.getSourceScriptType()+" Failed ", "Execute "+vObject.getSourceScriptType()+" Failed : ["+procedure+"]  Error : "+ex.getMessage().trim());
			updateExtractionErrorCount(vObject);
			adfProcessProCVb.setStatus("-1");
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
		return adfProcessProCVb;
	}	
	public int execUnxComAndGetResult(String user, String password, String host,
	        String command, String scriptDir) {
		int returnVal = -1;
	    int port = 22;

	    try {
	        JSch jsch = new JSch();
	        logger.info("host : "+host+" user : "+user+" port : "+port+" scriptDir : "+scriptDir +" Excuting Script : "+command);
	        Session session = jsch.getSession(user, host, port);
	        session.setPassword(password);
	        session.setConfig("StrictHostKeyChecking", "no");
	        logger.info("Establishing Connection...");
	        session.connect();
	        logger.info("Connection established.");
	        Channel channel = session.openChannel("shell");
			OutputStream inputstream_for_the_channel = channel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			channel.connect();
			 InputStream in = channel.getInputStream();
			commander.println("cd "+scriptDir);
			StringBuilder cmd = new StringBuilder();
			cmd.append(command);
			logger.info("cmd : "+cmd);
			commander.println(cmd);
			commander.println("exit");
			commander.close();	        
	        byte[] tmp = new byte[1024];
	        while (true) {
	            while (in.available() > 0) {
	                int i = in.read(tmp, 0, 1024);
	                if (i < 0)
	                    break;
	                 //System.out.print("Reading : "+new String(tmp, 0, i));
	                //rez = new String(tmp, 0, i);
	            }
	            if (channel.isClosed()) {
	            	returnVal = channel.getExitStatus();
	                //System.out.println("Exit-status : "+channel.getExitStatus());
	                break;
	            }
	            try {
	                Thread.sleep(1000);
	            } catch (Exception e) {
	                //rez = e.toString();
	            	return returnVal;
	            }
	        }
	        //System.out.println("Final Out put : "+channel.getExitStatus());
	        channel.disconnect();
	        session.disconnect();
	    }

	    catch (Exception e) {
	    	e.printStackTrace();
	    	return returnVal;
	    }
	    return returnVal;
	}	
	
	public List<CommonVb> getCountOfErrorsInDBP(ADFProcessControlVb vObject){
		final int intKeyFieldsCount = 5;
		int count = 0;
		String strQuery = new String("SELECT COUNT(1) ERROR_COUNT, MIN(CASE WHEN T2.ERROR_TYPE IN (1,3) THEN 'W' WHEN T2.ERROR_TYPE IN (2) THEN 'S' ELSE 'N' END) ERROR_TYPE "
				+ "FROM VISION_DBP_ERRORS T1, ERROR_CODES T2 WHERE T1.ERROR_CODE = T2.ERROR_CODE AND COUNTRY = ? AND LE_BOOK = ? "
				+ "AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') "
				+ "AND FEED_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getBusinessDate();
		objParams[3] =vObject.getFeedDate();
		objParams[4] =vObject.getTemplateName();
		logger.info(strQuery);
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("ERROR_COUNT"));
				commonVb.setVerifierName(rs.getString("ERROR_TYPE"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(strQuery, objParams, mapper);
		return commonVbs;
		
	}
	public List<CommonVb> getUploadErrors(ADFProcessControlVb vObject){
		final int intKeyFieldsCount = 6;
		int count = 0;
		String strQuery = new String("SELECT TEMPLATE_NAME, ERROR_MSG FROM VISION_PREUPLOAD_ERRORS WHERE COUNTRY = ? AND LE_BOOK = ? "
				+ "AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TABLE_NAME = UPPER(?)  AND TEMPLATE_NAME = ? AND FEED_DATE = TO_DATE(?, 'DD-MON-RRRR') AND ERROR_MSG != 'No data found while uploading.' ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getBusinessDate();
		objParams[3] =vObject.getFeedStgName();
		objParams[4] =vObject.getTemplateName();
		objParams[5] =vObject.getFeedDate();
		logger.info(strQuery);
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("TEMPLATE_NAME"));
				commonVb.setVerifierName(rs.getString("ERROR_MSG"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(strQuery, objParams, mapper);
		return commonVbs;
		
	}

	
	public ExceptionCode doRunSqlQuery(ADFProcessControlVb vObject){
    	FileWriter fwData = null;
    	PrintWriter outData = null;
    	FileWriter fwCtrl = null;
    	PrintWriter outCtrl = null;
    	FileWriter fwHeader = null;
    	PrintWriter outHeader = null;
    	logger.info(" Before Replace Query : "+vObject.getSourceServerScripts());
		String query = CommonUtils.replaceMacroValues(vObject, vObject.getSourceServerScripts());
		logger.info(" Query : "+query);
		String filePat = vObject.getFilePattern();
//		filePattern = replaceMacroValuesInFilePattern(vObject, filePattern);
		String file = "";
		if(filePat.indexOf(".")>0)
			file = filePat.substring(0, filePat.indexOf("."));
		file = filePat;
		String dataFileName = file+".dat";
		String headerFileName = file+".hdr";
		String controlFileName = file+".ctl";
		
		File fileData = null;
		File fileHeader = null;
		File fileCtrl = null;
		
		logger.error("doRunSqlQuery : "+query);
		if("Y".equalsIgnoreCase(vObject.getDebugMode()))
				InsetAuditTrialData(vObject, "Executing query ", "Executing query ["+query+"]");
		try {
			if(connection != null){
				connection.close();
			}
			int retVal = getDbConnection(vObject , vObject.getJdbcUrl(), vObject.getUserName(), vObject.getPassWord(), vObject.getDatabaseType());
			if(retVal == Constants.ERRONEOUS_OPERATION){
				logger.error("Error while Conneting to DB URL["+vObject.getJdbcUrl()+"] User Name ["+vObject.getUserName()+"] Password : ["+vObject.getPassWord()+"]");
				return CommonUtils.getResultObject("ADF Process Control Service", Constants.ERRONEOUS_OPERATION, "ADF_Process", "Error While Connecting DB");
			}
			PreparedStatement preStatement = connection.prepareStatement(query);

			ResultSet result = preStatement.executeQuery();
			ResultSetMetaData metadata = result.getMetaData();
		    int columnCount = metadata.getColumnCount();    
	    	InsetAuditTrialData(vObject, "Writing Data into file", "Writing Data into file["+dataFileName+"]");
		    
		    String filePath = vObject.getFtpFileExistingDir();//"G:\\EXTRACTION_DATA";
			fileData = new File(filePath+dataFileName);
			// if file doesnt exists, then create it
			if (!fileData.exists()) {
				fileData.createNewFile();
			}
			fwData = new FileWriter(fileData.getAbsoluteFile());
			outData = new PrintWriter(fwData);
			
		    int noOfRows = 0;
		    while (result.next()) {
		        StringBuilder rowStringBuilder = new StringBuilder();
		        for (int colIndx = 1; colIndx <= columnCount; colIndx++) {
		        	String fetchData = result.getString(colIndx);
		        	fetchData = CommonUtils.replaceNewLineChar(fetchData);
		        	if(columnCount != colIndx){
		        		/*if(ValidationUtil.isValid(fetchData) && (fetchData.contains("\n") || fetchData.contains("$@!"))){
		        			row = row +  replaceNewLineChar(fetchData) + vObject.getAdfDelimiter();	
		        		}else{
		        			row = row +  (!ValidationUtil.isValid(fetchData)?"":replaceNewLineChar(fetchData)) + vObject.getAdfDelimiter();
		        		}*/
		        		rowStringBuilder.append((!ValidationUtil.isValid(fetchData)?"":fetchData) + vObject.getAdfDelimiter());	
		        	}else{
		        		/*if(ValidationUtil.isValid(fetchData) && (fetchData.contains("\n") || fetchData.contains("$@!"))){
		        			row = row +  replaceNewLineChar(fetchData);	
		        		}else{
		        			row = row +  (!ValidationUtil.isValid(fetchData)?"":replaceNewLineChar(fetchData));
		        		}*/
		        		rowStringBuilder.append((!ValidationUtil.isValid(fetchData)?"":fetchData));
		        	}
		        }
		        outData.println(rowStringBuilder.toString());
		        noOfRows++;
//	        	outData.print("\n");
	        	if(noOfRows%5000 == 0){
	        		outData.flush();
	        	}
		    }
		    logger.info("No Of Rows :"+noOfRows);
		    logger.info("Write Data End :"+(new Date()).toString());

			outData.flush();
			outData.close();
			fwData.close();
			InsetAuditTrialData(vObject, "Writing Data into file - Successful", "Writing Data into file["+dataFileName+"]- Successful with RowCount ["+noOfRows+"]");
			updateStausOfEachProcess(vObject, "RECORDS_FETCHED_COUNT", ""+noOfRows);
			// file Transfer from FPT to Unix server
		    
			InsetAuditTrialData(vObject, "Writing Headers into file", "Writing Headers into file["+headerFileName+"]");
			
			fileHeader = new File(filePath+headerFileName);
			if (!fileHeader.exists()) {
				fileHeader.createNewFile();
			}
			fwHeader = new FileWriter(fileHeader.getAbsoluteFile());
			outHeader = new PrintWriter(fwHeader);
		    for (int i = 1; i <= columnCount; i++) {
		    	if(columnCount != i){
		    		outHeader.print(metadata.getColumnName(i) + vObject.getAdfDelimiter());  		        		
	        	}else{
	        		outHeader.print(metadata.getColumnName(i));
	        	}
		    }
		    outHeader.flush();
		    outHeader.close();
			fwHeader.close();

			fileCtrl = new File(filePath+controlFileName);
			if (!fileCtrl.exists()) {
				fileCtrl.createNewFile();
			}
			fwCtrl = new FileWriter(fileCtrl.getAbsoluteFile());
			outCtrl = new PrintWriter(fwCtrl);
			outCtrl.print("Data Write - Success......");
			outCtrl.flush();
			outCtrl.close();
			fwCtrl.close();
			if(connection != null){
				connection.close();
			}
			if(preStatement != null){
				preStatement.close();
			}
			
		} catch (ClassNotFoundException e) {
			if (fileData != null  && fileData.exists()) {
				fileData.delete();
			}
			if (fileHeader != null  && fileHeader.exists()) {
				fileHeader.delete();
			}
			if (fileCtrl != null  && fileCtrl.exists()) {
				fileCtrl.delete();
			}
			e.printStackTrace();
			logger.error("Error while Executing Query -"+ e.getMessage());
			InsetAuditTrialData(vObject, "Error while executing query", "Error while executing query - "+e.getMessage());
			updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			updateExtractionErrorCount(vObject);
			return CommonUtils.getResultObject("ADF Process Control Service", Constants.ERRONEOUS_OPERATION, "ADF_Process", e.getMessage());
		} catch (SQLException e) {
			if (fileData != null  && fileData.exists()) {
				fileData.delete();
			}
			if (fileHeader != null  && fileHeader.exists()) {
				fileHeader.delete();
			}
			if (fileCtrl != null  && fileCtrl.exists()) {
				fileCtrl.delete();
			}
			
			logger.error("Error while Executing Query -"+ e.getMessage());
			e.printStackTrace();
			InsetAuditTrialData(vObject, "Error while executing query", "Error while executing query - Query : "+query+" Error : "+e.getMessage());
			updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			updateExtractionErrorCount(vObject);
			return CommonUtils.getResultObject("ADF Process Control Service", Constants.ERRONEOUS_OPERATION, "ADF_Process", e.getMessage());
		} catch (IOException e) {
			if (fileData != null  && fileData.exists()) {
				fileData.delete();
			}
			if (fileHeader != null  && fileHeader.exists()) {
				fileHeader.delete();
			}
			if (fileCtrl != null  && fileCtrl.exists()) {
				fileCtrl.delete();
			}
			logger.error("Error while Executing Query -"+ e.getMessage());
			e.printStackTrace();
			InsetAuditTrialData(vObject, "Error while executing query", "Error while executing query - "+e.getMessage());
			updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			updateExtractionErrorCount(vObject);
			return CommonUtils.getResultObject("ADF Process Control Service", Constants.ERRONEOUS_OPERATION, "ADF_Process", e.getMessage());
		}finally{
			if(outCtrl!= null){
				outCtrl.flush();
				outCtrl.close();
			}
			if(outData != null){
				outData.flush();
				outData.close();
			}
			if(outHeader != null){
				outHeader.flush();
				outHeader.close();
			}
		}
		return CommonUtils.getResultObject("ADF Process Control Service", Constants.SUCCESSFUL_OPERATION, "ADF_Process", "File Traser Done");
	}
	public int getDbConnection(ADFProcessControlVb vObject, String jdbcUrl, String username, String password, String type) throws ClassNotFoundException{
		try{
			if("ORACLE".equalsIgnoreCase(type))
				Class.forName("oracle.jdbc.driver.OracleDriver");
			else if("MSSQL".equalsIgnoreCase(type))
				Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			else if("MYSQL".equalsIgnoreCase(type))
				Class.forName("com.mysql.jdbc.Driver");
			
			InsetAuditTrialData(vObject, "Dat Base Connection String", "Dat Base Connection String : URL ["+jdbcUrl+"]");
			
			connection = DriverManager.getConnection("" +jdbcUrl+ "","" +username+ "","" +password+ "");
			connection.setAutoCommit(false);
			if("000".equalsIgnoreCase(vObject.getLeBook())){
				connection.close();
			}
			return Constants.SUCCESSFUL_OPERATION;
		}
		catch(SQLException e){
			e.printStackTrace();
			logger.error("Error connecting to the database !!!!!!-"+ e.getMessage());
			retVal = updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			updateExtractionErrorCount(vObject);
			InsetAuditTrialData(vObject, "Error while connecting to the database", "Errorconnecting to the database - "+e.getMessage());
			return Constants.DB_CONNECTION_ERROR;
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			logger.error("Error connecting to the database !!!!!!-"+ e.getMessage());
			retVal = updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			updateExtractionErrorCount(vObject);
			InsetAuditTrialData(vObject, "Error while connecting to the database", "Errorconnecting to the database - "+e.getMessage());
			return Constants.DB_CONNECTION_ERROR;
		}
	}
	
	public int doInsertAcqVersionsData(ADFProcessControlVb vObject, int maxSeq){
		ADFAcqVersionsVb adfAcqVersionsVb = new ADFAcqVersionsVb();
		adfAcqVersionsVb.setCountry(vObject.getCountry());
		adfAcqVersionsVb.setLeBook(vObject.getLeBook());
		adfAcqVersionsVb.setBusinessDate(vObject.getBusinessDate());
		adfAcqVersionsVb.setFeedDate(vObject.getFeedDate());
		adfAcqVersionsVb.setTemplateName(vObject.getTemplateName());
		adfAcqVersionsVb.setAcquisitionProcessTypeAt(vObject.getAcquisitionProcessTypeAt());
		adfAcqVersionsVb.setAcquisitionProcessType(vObject.getAcquisitionProcessType());
		adfAcqVersionsVb.setVersionNo(maxSeq+1);
		adfAcqVersionsVb.setRecordIndicator(0);
		
		vObject.setVersionNo(maxSeq+1);
		
		int intValue = insetAdfAcqVersion(adfAcqVersionsVb);
		return intValue;
	}
	
	public int insetAdfAcqVersion(ADFAcqVersionsVb vObject){
		String query = "Insert Into ACQ_VERSION_NO (COUNTRY, LE_BOOK, BUSINESS_DATE, FEED_DATE, TEMPLATE_NAME, ACQUISITION_PROCESS_TYPE_AT, ACQUISITION_PROCESS_TYPE, "+
			" VERSION_NO, PROCESS_START_TIME, PROCESS_END_TIME, EXT_START_TIME, EXT_END_TIME, UPL_START_TIME, UPL_END_TIME, INT_START_TIME, INT_END_TIME, ACQ_VERSION_STATUS_NT, "+
			" ACQ_VERSION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
				" Values (?, ?, To_Date(?, 'DD-MON-RRRR'), To_Date(?, 'DD-MON-RRRR HH24:MI:SS'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?"
				+ ", ?, ?, ?, ?, ?, ?, ?, Sysdate, Sysdate ) "; 
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getFeedDate(), vObject.getTemplateName(), vObject.getAcquisitionProcessTypeAt(),
				vObject.getAcquisitionProcessType(), vObject.getVersionNo(), vObject.getProcessStartTime(), vObject.getProcessEndTime(), vObject.getExtStartTime()
				, vObject.getExtEndTime(), vObject.getUplStartTime(), vObject.getUplEndTime(), vObject.getIntStartTime(), vObject.getIntEndTime(), vObject.getAcqVersionStatusNt(), vObject.getAcqVersionStatus(), 
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}	
	
	public int updateAcqVesionStatus(ADFProcessControlVb vObject, String columnName, String columnValue){
		String query = "UPDATE ACQ_VERSION_NO set "+columnName+" = TO_DATE('"+columnValue+"', 'DD-MON-RRRR HH24:MI:SS')  WHERE COUNTRY = ? AND LE_BOOK = ? AND "
				+ "BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND FEED_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ? AND VERSION_NO = ?  ";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getFeedDate(), vObject.getTemplateName(), vObject.getVersionNo()};
		logger.info("Update Query : "+query+ " Arguemnts : "+vObject.getCountry()+", "+vObject.getLeBook()+", "+vObject.getBusinessDate()+", "+vObject.getFeedDate()+", "+vObject.getTemplateName()+", "+vObject.getVersionNo());
		retVal = getJdbcTemplate().update(query,args);
		return retVal;
	}
	public String getSysteDateForAdfProcess(){
		return getJdbcTemplate().queryForObject("SELECT TO_CHAR(SYSDATE,'DD-MON-RRRR HH24:MI:SS') SYSTEM_DAT  FROM DUAL",String.class);
	}
	public int getMaxVersionNo(ADFProcessControlVb vObject){
		final int intKeyFieldsCount = 5;
		int count = 0;
		String strQuery = new String("SELECT NVL(MAX(VERSION_NO), 0) FROM ACQ_VERSION_NO WHERE COUNTRY = ? AND LE_BOOK = ? AND "
				+ "BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND FEED_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getBusinessDate();
		objParams[3] =vObject.getFeedDate();
		objParams[4] =vObject.getTemplateName();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public String getDynamicHashVariableValue(String variableName){
		return getJdbcTemplate().queryForObject("SELECT VARIABLE_SCRIPT FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"+variableName+"' AND VARIABLE_TYPE = 2 ",String.class);
	}
	
	public List<CommonVb> getDynamicHashVariable(String variableName){
		String strQuery = new String("SELECT VARIABLE_SCRIPT, SCRIPT_TYPE FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"+variableName+"' ");
		logger.info(strQuery);
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("VARIABLE_SCRIPT"));
				commonVb.setVerifierName(rs.getString("SCRIPT_TYPE"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(strQuery, mapper);
		return commonVbs;
	}	
	public String getAdfProcessReadiness(ADFProcessControlVb vObject, String readinessQuery){
//		return getJdbcTemplate().queryForObject(readinessQuery,String.class);
		String readinessValue = "";
		int retVal;
		try {
			if(connection != null){
				connection.close();
			}
			retVal = getDbConnection(vObject , vObject.getJdbcUrl(), vObject.getUserName(), vObject.getPassWord(), vObject.getDatabaseType());
		
			if(retVal == Constants.ERRONEOUS_OPERATION){
				logger.error("Error while Conneting to DB URL["+vObject.getJdbcUrl()+"] User Name ["+vObject.getUserName()+"] Password : ["+vObject.getPassWord()+"]");
				return "";
			}
			retVal = InsetAuditTrialData(vObject, "Readiness Script Execution", "Readiness Script Execution :"+readinessQuery);
			logger.info("Readiness Query : "+readinessQuery);
			PreparedStatement preStatement = connection.prepareStatement(readinessQuery);
	
			ResultSet result = preStatement.executeQuery();
			while (result.next()) {
	        	readinessValue = result.getString(1);
			}
		} catch (ClassNotFoundException e) {
			retVal = updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			retVal = InsetAuditTrialData(vObject, "Readiness Script Execution failed", "Readiness Script Execution failed :"+e.getMessage());
			updateExtractionErrorCount(vObject);
		} catch (SQLException e) {
			retVal = updateStausOfEachProcess(vObject, "ACQUISITION_STATUS", "EXTERR");
			retVal = InsetAuditTrialData(vObject, "Readiness Script Execution failed", "Readiness Script Execution failed :"+e.getMessage());
			updateExtractionErrorCount(vObject);
		}
		logger.info("readinessValue : "+readinessValue);
		return readinessValue;
	}	
	public String findVisionVariableValue(String pVariableName) throws DataAccessException {
		if(!ValidationUtil.isValid(pVariableName)){
			return null;
		}
		String sql = "select VALUE FROM VISION_VARIABLES where UPPER(VARIABLE) = UPPER(?)";
		Object[] lParams = new Object[1];
		lParams[0] = pVariableName;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("VALUE"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(sql, lParams, mapper);
		if(commonVbs != null && !commonVbs.isEmpty()){
			return commonVbs.get(0).getMakerName();
		}
		return null;
	}
	
	public void callProcToInsertAlerts(String node, String serverName){
		CallableStatement cs =  null;
		String status = "";
		String errorMessage = "";
		try{
			connection = getConnection();
			cs = connection.prepareCall("{call PR_ADFALERT_SCHEDULING (?, ?, ?, ?)}");
			cs.setString(1, node);
			cs.setString(2, serverName);
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Status
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			status = cs.getString(3);
            errorMessage = cs.getString(4);
		    rs.close();
		    if("-1".equalsIgnoreCase(status)){
		    	strErrorDesc = errorMessage;
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}
	
}
