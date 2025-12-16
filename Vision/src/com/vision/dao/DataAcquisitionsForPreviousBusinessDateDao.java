package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.DataAcquisitionsForPreviousBusinessDateVb;

public class DataAcquisitionsForPreviousBusinessDateDao extends AbstractDao<DataAcquisitionsForPreviousBusinessDateVb> {
	private final String CBD="CBD";
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcquisitionsForPreviousBusinessDateVb dataAcquisitionsForPreviousBusinessDateVb = new DataAcquisitionsForPreviousBusinessDateVb();
				dataAcquisitionsForPreviousBusinessDateVb.setCountry(rs.getString("COUNTRY"));
				dataAcquisitionsForPreviousBusinessDateVb.setLeBook(rs.getString("LE_BOOK"));
				dataAcquisitionsForPreviousBusinessDateVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
				dataAcquisitionsForPreviousBusinessDateVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
				dataAcquisitionsForPreviousBusinessDateVb.setTypeOfProcessAt(rs.getInt("ACQUISITION_PROCESS_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setTypeOfProcess(rs.getString("ACQUISITION_PROCESS_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setConnectivityTypeAt(rs.getInt("CONNECTIVITY_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setConnectivityType(rs.getString("CONNECTIVITY_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setConnectivityDetails(rs.getString("CONNECTIVITY_DETAILS"));
				dataAcquisitionsForPreviousBusinessDateVb.setDatabaseTypeAt(rs.getInt("DATABASE_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setDatabaseConnectivityType(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				dataAcquisitionsForPreviousBusinessDateVb.setServerFolderDetails(rs.getString("SERVER_FOLDER_DETAILS"));
				dataAcquisitionsForPreviousBusinessDateVb.setSourceScriptTypeAt(rs.getInt("SOURCE_SCRIPT_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setSourceScriptType(rs.getString("SOURCE_SCRIPT_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setSourceServerScript(rs.getString("SOURCE_SERVER_SCRIPTS"));
				dataAcquisitionsForPreviousBusinessDateVb.setTargetServerScript(rs.getString("TARGET_SERVER_SCRIPTS"));
				dataAcquisitionsForPreviousBusinessDateVb.setAcquisitionReadinessScript(rs.getString("ACQUISITION_READINESS_SCRIPTS"));
				dataAcquisitionsForPreviousBusinessDateVb.setProcessFrequencyat(rs.getInt("FREQUENCY_PROCESS_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setProcessFrequency(rs.getString("FREQUENCY_PROCESS"));
				dataAcquisitionsForPreviousBusinessDateVb.setProcessSequence(rs.getString("PROCESS_SEQUENCE"));
				dataAcquisitionsForPreviousBusinessDateVb.setAccessPermission(rs.getString("ACCESS_PERMISSION"));
				dataAcquisitionsForPreviousBusinessDateVb.setEodFlag(rs.getString("ACQUISITION_READINESS_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setRecordCount(rs.getString("RECORDS_FETCHED_COUNT"));
				dataAcquisitionsForPreviousBusinessDateVb.setAcquisitionStatusAt(rs.getInt("ACQUISITION_STATUS_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setAcquisitionStatus(rs.getString("ACQUISITION_STATUS"));
				dataAcquisitionsForPreviousBusinessDateVb.setIntegrityScriptName(rs.getString("INTEGRITY_SCRIPT_NAME"));
				dataAcquisitionsForPreviousBusinessDateVb.setTimeSlotL1(rs.getString("ALERT1_TIMESLOT"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertEmailIDL1(rs.getString("ALERT1_EMAIL_IDS"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertMobNoL1(rs.getString("ALERT1_MOBILE_NO"));
				dataAcquisitionsForPreviousBusinessDateVb.setTimeSlotL2(rs.getString("ALERT2_TIMESLOT"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertEmailIDL2(rs.getString("ALERT2_EMAIL_IDS"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertMobNoL2(rs.getString("ALERT2_MOBILE_NO"));
				dataAcquisitionsForPreviousBusinessDateVb.setTimeSlotL3(rs.getString("ALERT3_TIMESLOT"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertEmailIDL3(rs.getString("ALERT3_EMAIL_IDS"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertMobNoL3(rs.getString("ALERT3_MOBILE_NO"));
				dataAcquisitionsForPreviousBusinessDateVb.setEmailIdCompletion(rs.getString("ADF_SUCCESSFUL_EMAIL_IDS"));
				dataAcquisitionsForPreviousBusinessDateVb.setEmailIdFailed(rs.getString("ADF_FAILED_EMAIL_IDS"));
				dataAcquisitionsForPreviousBusinessDateVb.setAutoAuthorizationTime(rs.getString("AUTOAUTH_TIME"));
				dataAcquisitionsForPreviousBusinessDateVb.setAcquControlstatusnt(rs.getInt("ACQU_PROCESSCONTROL_STATUS_NT"));
				dataAcquisitionsForPreviousBusinessDateVb.setAcquControlstatus(rs.getInt("ACQU_PROCESSCONTROL_STATUS"));
				dataAcquisitionsForPreviousBusinessDateVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				dataAcquisitionsForPreviousBusinessDateVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				dataAcquisitionsForPreviousBusinessDateVb.setMaker(rs.getLong("MAKER"));
				dataAcquisitionsForPreviousBusinessDateVb.setVerifier(rs.getLong("VERIFIER"));
				dataAcquisitionsForPreviousBusinessDateVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				dataAcquisitionsForPreviousBusinessDateVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				dataAcquisitionsForPreviousBusinessDateVb.setDateCreation(rs.getString("DATE_CREATION"));
				dataAcquisitionsForPreviousBusinessDateVb.setExcelTemplateId(rs.getString("EXCEL_TEMPLATE_ID"));
				dataAcquisitionsForPreviousBusinessDateVb.setTargetScriptsTypeAt(rs.getInt("TARGET_SCRIPT_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setTargetScriptsType(rs.getString("TARGET_SCRIPT_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setReadinessScriptsTypeAt(rs.getInt("READINESS_SCRIPTS_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setReadinessScriptsType(rs.getString("READINESS_SCRIPTS_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setPreactivityScriptTypeAt(rs.getInt("PREACTIVITY_SCRIPT_TYPE_AT"));
				dataAcquisitionsForPreviousBusinessDateVb.setPreactivityScriptType(rs.getString("PREACTIVITY_SCRIPT_TYPE"));
				dataAcquisitionsForPreviousBusinessDateVb.setFilePattern(rs.getString("FILE_PATTERN"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertSendFlag1(rs.getString("ALERT1_SEND_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertSendFlag2(rs.getString("ALERT2_SEND_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setAlertSendFlag3(rs.getString("ALERT3_SEND_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setSuccessEmailFlag(rs.getString("ADF_SUCCESSFUL_EMAIL_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setFailEmailFlag(rs.getString("ADF_FAILED_EMAIL_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setEodInitiatedFlag(rs.getString("EOD_INITIATED_FLAG"));
				dataAcquisitionsForPreviousBusinessDateVb.setDateLastExtraction(rs.getString("DATE_LAST_EXTRACTION"));
				dataAcquisitionsForPreviousBusinessDateVb.setDebugMode(rs.getString("DEBUG_MODE"));
				dataAcquisitionsForPreviousBusinessDateVb.setMandatoryFlagAt(rs.getInt("MANDATORY_FLAG_AT"));
				if(rs.getString("MANDATORY_FLAG") != null){
					dataAcquisitionsForPreviousBusinessDateVb.setMandatoryFlag(rs.getString("MANDATORY_FLAG"));
				}else{
					dataAcquisitionsForPreviousBusinessDateVb.setMandatoryFlag("");
				}
                dataAcquisitionsForPreviousBusinessDateVb.setAuthId(rs.getLong("AUTH_ID"));
                
                if(rs.getString("NODE_REQUEST") != null){
					dataAcquisitionsForPreviousBusinessDateVb.setNodeRequest(rs.getString("NODE_REQUEST"));
				}else{
					dataAcquisitionsForPreviousBusinessDateVb.setNodeRequest("");
				}
                if(rs.getString("NODE_OVERRIDE") != null){
					dataAcquisitionsForPreviousBusinessDateVb.setNodeOverride(rs.getString("NODE_OVERRIDE"));
				}else{
					dataAcquisitionsForPreviousBusinessDateVb.setNodeOverride("");
				}
               
                dataAcquisitionsForPreviousBusinessDateVb.setExtIterationCount(rs.getInt("EXT_ITERATION_COUNT"));

                dataAcquisitionsForPreviousBusinessDateVb.setIntegrityScriptTypeAt(rs.getInt("INTEGRITY_SCRIPT_TYPE_AT"));
                dataAcquisitionsForPreviousBusinessDateVb.setIntegrityScriptType(rs.getString("INTEGRITY_SCRIPT_TYPE"));
           
                if(rs.getString("START_TIME") != null){
                	dataAcquisitionsForPreviousBusinessDateVb.setProcessStartTime(rs.getString("START_TIME"));
				}else{
					dataAcquisitionsForPreviousBusinessDateVb.setProcessStartTime("");
				}
				if(rs.getString("END_TIME") != null){
					dataAcquisitionsForPreviousBusinessDateVb.setProcessEndTime(rs.getString("END_TIME"));
				}else{
					dataAcquisitionsForPreviousBusinessDateVb.setProcessEndTime("");
				}		
				if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getProcessStartTime())){
					String[] AdfTempStartDay=dataAcquisitionsForPreviousBusinessDateVb.getProcessStartTime().split("\\s+");
					dataAcquisitionsForPreviousBusinessDateVb.setProcessStartDay(AdfTempStartDay[0]);
					dataAcquisitionsForPreviousBusinessDateVb.setProcessStartTime(AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "+AdfTempStartDay[3]);
				}
				
				if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getProcessEndTime())){
					String[] AdfTempEndDay=dataAcquisitionsForPreviousBusinessDateVb.getProcessEndTime().split("\\s+");
					dataAcquisitionsForPreviousBusinessDateVb.setProcessEndDay(AdfTempEndDay[0]);
					dataAcquisitionsForPreviousBusinessDateVb.setProcessEndTime(AdfTempEndDay[1]+" "+AdfTempEndDay[2]+" "+AdfTempEndDay[3]);
				}
                
				 if(rs.getString("AUTH_TIME") != null){
	                	dataAcquisitionsForPreviousBusinessDateVb.setAuthTime(rs.getString("AUTH_TIME"));
					}else{
						dataAcquisitionsForPreviousBusinessDateVb.setAuthTime("");
					}
				 if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getAuthTime())){
						String[] AdfTempAuthDay=dataAcquisitionsForPreviousBusinessDateVb.getAuthTime().split("\\s+");
						dataAcquisitionsForPreviousBusinessDateVb.setAuthDay(AdfTempAuthDay[0]);
						dataAcquisitionsForPreviousBusinessDateVb.setAuthTime(AdfTempAuthDay[1]+" "+AdfTempAuthDay[2]+" "+AdfTempAuthDay[3]);
					}
                
				 if(rs.getString("NODE_REQUEST_TIME") != null){
	                	dataAcquisitionsForPreviousBusinessDateVb.setNodeRequestTime(rs.getString("NODE_REQUEST_TIME"));
					}else{
						dataAcquisitionsForPreviousBusinessDateVb.setNodeRequestTime("");
					}
				 if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getNodeRequestTime())){
						String[] AdfNodeRequestTime=dataAcquisitionsForPreviousBusinessDateVb.getNodeRequestTime().split("\\s+");
						dataAcquisitionsForPreviousBusinessDateVb.setNodeRequestDay(AdfNodeRequestTime[0]);
						dataAcquisitionsForPreviousBusinessDateVb.setNodeRequestTime(AdfNodeRequestTime[1]+" "+AdfNodeRequestTime[2]+" "+AdfNodeRequestTime[3]);
					}
				 if(rs.getString("NODE_OVERRIDE_TIME") != null){
	                	dataAcquisitionsForPreviousBusinessDateVb.setNodeRequestTime(rs.getString("NODE_OVERRIDE_TIME"));
					}else{
						dataAcquisitionsForPreviousBusinessDateVb.setNodeRequestTime("");
					}
				 if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getNodeOverrideTime())){
						String[] AdfNodeRequestTime=dataAcquisitionsForPreviousBusinessDateVb.getNodeOverrideTime().split("\\s+");
						dataAcquisitionsForPreviousBusinessDateVb.setNodeOverrideday(AdfNodeRequestTime[0]);
						dataAcquisitionsForPreviousBusinessDateVb.setNodeOverrideTime(AdfNodeRequestTime[1]+" "+AdfNodeRequestTime[2]+" "+AdfNodeRequestTime[3]);
					}
                     
                if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getTimeSlotL1())){
					String[] AdfTempSlotDay1=dataAcquisitionsForPreviousBusinessDateVb.getTimeSlotL1().split("\\s+");
					dataAcquisitionsForPreviousBusinessDateVb.setTimeslotDay1(AdfTempSlotDay1[0]);
					dataAcquisitionsForPreviousBusinessDateVb.setTimeSlotL1(AdfTempSlotDay1[1]+" "+AdfTempSlotDay1[2]+" "+AdfTempSlotDay1[3]);
				}
                if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getTimeSlotL2())){
					String[] AdfTempSlotDay2=dataAcquisitionsForPreviousBusinessDateVb.getTimeSlotL2().split("\\s+");
					dataAcquisitionsForPreviousBusinessDateVb.setTimeslotDay2(AdfTempSlotDay2[0]);
					dataAcquisitionsForPreviousBusinessDateVb.setTimeSlotL2(AdfTempSlotDay2[1]+" "+AdfTempSlotDay2[2]+" "+AdfTempSlotDay2[3]);
				}
                if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getTimeSlotL3())){
					String[] AdfTempSlotDay2=dataAcquisitionsForPreviousBusinessDateVb.getTimeSlotL3().split("\\s+");
					dataAcquisitionsForPreviousBusinessDateVb.setTimeslotDay3(AdfTempSlotDay2[0]);
					dataAcquisitionsForPreviousBusinessDateVb.setTimeSlotL3(AdfTempSlotDay2[1]+" "+AdfTempSlotDay2[2]+" "+AdfTempSlotDay2[3]);
				}
                if(ValidationUtil.isValid(dataAcquisitionsForPreviousBusinessDateVb.getAutoAuthorizationTime())){
					String[] AdfTempSlotDay2=dataAcquisitionsForPreviousBusinessDateVb.getAutoAuthorizationTime().split("\\s+");
					dataAcquisitionsForPreviousBusinessDateVb.setAutoAuthorizationDay(AdfTempSlotDay2[0]);
					dataAcquisitionsForPreviousBusinessDateVb.setAutoAuthorizationTime(AdfTempSlotDay2[1]+" "+AdfTempSlotDay2[2]+" "+AdfTempSlotDay2[3]);
				}
               
                
				return dataAcquisitionsForPreviousBusinessDateVb;
			}		
			
		};
		return mapper;
	}
	
	public List<DataAcquisitionsForPreviousBusinessDateVb> getQueryPopupResults(DataAcquisitionsForPreviousBusinessDateVb dObj){
		Vector<Object> params = new Vector<Object>();
		String CalLeBook = removeDescLeBook(dObj.getLeBook());
		
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, To_Char(TAppr.BUSINESS_DATE, 'DD-MM-YYYY') BUSINESS_DATE, TAppr.TEMPLATE_NAME,  To_Char(TAppr.NEXT_PROCESS_TIME, 'DD-MM-YYYY HH24 : MI') NEXT_PROCESS_TIME,"
				 +" TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE, TAppr.CONNECTIVITY_TYPE_AT, TAppr.CONNECTIVITY_TYPE, TAppr.CONNECTIVITY_DETAILS, TAppr.INTEGRITY_SCRIPT_TYPE_AT, TAppr.INTEGRITY_SCRIPT_TYPE,"
				 +" TAppr.DATABASE_TYPE_AT, TAppr.DATABASE_TYPE, TAppr.DATABASE_CONNECTIVITY_DETAILS, TAppr.SERVER_FOLDER_DETAILS, TAppr.SOURCE_SCRIPT_TYPE_AT, TAppr.SOURCE_SCRIPT_TYPE,"
				 +" TAppr.SOURCE_SERVER_SCRIPTS, TAppr.TARGET_SERVER_SCRIPTS, TAppr.ACQUISITION_READINESS_SCRIPTS, TAppr.FREQUENCY_PROCESS_AT, TAppr.FREQUENCY_PROCESS, To_Char(TAppr.START_TIME, 'DD-MM-YYYY HH24 : MI') START_TIME,"
				 +" To_Char(TAppr.END_TIME, 'DD-MM-YYYY HH24 : MI') END_TIME, TAppr.PROCESS_SEQUENCE, TAppr.ACCESS_PERMISSION, TAppr.ACQUISITION_READINESS_FLAG, TAppr.RECORDS_FETCHED_COUNT, TAppr.ACQUISITION_STATUS_AT, TAppr.ACQUISITION_STATUS,"
				 +" TAppr.INTEGRITY_SCRIPT_NAME, To_Char(TAppr.ALERT1_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT1_TIMESLOT, TAppr.ALERT1_EMAIL_IDS, TAppr.ALERT1_MOBILE_NO, To_Char(TAppr.ALERT2_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT2_TIMESLOT,"
				 +" TAppr.ALERT2_EMAIL_IDS, TAppr.ALERT2_MOBILE_NO, To_Char(TAppr.ALERT3_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT3_TIMESLOT, TAppr.ALERT3_EMAIL_IDS, TAppr.ALERT3_MOBILE_NO, TAppr.ADF_SUCCESSFUL_EMAIL_IDS,"
				 +" TAppr.ADF_FAILED_EMAIL_IDS, To_Char(TAppr.AUTOAUTH_TIME, 'DD-MM-YYYY HH24 : MI')AUTOAUTH_TIME, TAppr.ACQU_PROCESSCONTROL_STATUS_NT, TAppr.ACQU_PROCESSCONTROL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				 +" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,"
				 +" To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION,TAppr.EXCEL_TEMPLATE_ID,TAppr.TARGET_SCRIPT_TYPE_AT, TAppr.TARGET_SCRIPT_TYPE, TAppr.READINESS_SCRIPTS_TYPE_AT, TAppr.READINESS_SCRIPTS_TYPE, TAppr.PREACTIVITY_SCRIPT_TYPE_AT,TAppr.PREACTIVITY_SCRIPT_TYPE, TAppr.FILE_PATTERN,"
				 +" TAppr.ALERT1_SEND_FLAG, TAppr.ALERT2_SEND_FLAG, TAppr.ALERT3_SEND_FLAG, TAppr.ADF_SUCCESSFUL_EMAIL_FLAG, TAppr.ADF_FAILED_EMAIL_FLAG, TAppr.EOD_INITIATED_FLAG,To_Char(TAppr.DATE_LAST_EXTRACTION, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_EXTRACTION, TAppr.DEBUG_MODE,"
				 +"TAppr.MANDATORY_FLAG ,TAppr.MANDATORY_FLAG_AT, TAppr.AUTH_ID,To_Char(TAppr.AUTH_TIME, 'DD-MM-RRRR HH24 : MI')AUTH_TIME ,TAppr.NODE_REQUEST ,TAppr.NODE_OVERRIDE ,"
		           + "To_Char(TAppr.NODE_REQUEST_TIME, 'DD-MM-RRRR HH24 : MI')NODE_REQUEST_TIME  ,To_Char(TAppr.NODE_OVERRIDE_TIME , 'DD-MM-RRRR HH24 : MI')NODE_OVERRIDE_TIME ,TAppr.EXT_ITERATION_COUNT "
				 +" From ADF_PROCESS_CONTROL_HISTORY TAppr");
		String strWhereNotExists = null;
		StringBuffer strBufPending =new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, To_Char(TPend.BUSINESS_DATE, 'DD-MM-YYYY') BUSINESS_DATE, TPend.TEMPLATE_NAME,  To_Char(TPend.NEXT_PROCESS_TIME, 'DD-MM-YYYY HH24 : MI') NEXT_PROCESS_TIME,"
				 +" TPend.ACQUISITION_PROCESS_TYPE_AT, TPend.ACQUISITION_PROCESS_TYPE, TPend.CONNECTIVITY_TYPE_AT, TPend.CONNECTIVITY_TYPE, TPend.CONNECTIVITY_DETAILS, TPend.INTEGRITY_SCRIPT_TYPE_AT, TPend.INTEGRITY_SCRIPT_TYPE,"
				 +" TPend.DATABASE_TYPE_AT, TPend.DATABASE_TYPE, TPend.DATABASE_CONNECTIVITY_DETAILS, TPend.SERVER_FOLDER_DETAILS, TPend.SOURCE_SCRIPT_TYPE_AT, TPend.SOURCE_SCRIPT_TYPE,"
				 +" TPend.SOURCE_SERVER_SCRIPTS, TPend.TARGET_SERVER_SCRIPTS, TPend.ACQUISITION_READINESS_SCRIPTS, TPend.FREQUENCY_PROCESS_AT, TPend.FREQUENCY_PROCESS, To_Char(TPend.START_TIME, 'DD-MM-YYYY HH24 : MI') START_TIME,"
				 +" To_Char(TPend.END_TIME, 'DD-MM-YYYY HH24 : MI') END_TIME, TPend.PROCESS_SEQUENCE, TPend.ACCESS_PERMISSION, TPend.ACQUISITION_READINESS_FLAG, TPend.RECORDS_FETCHED_COUNT, TPend.ACQUISITION_STATUS_AT, TPend.ACQUISITION_STATUS,"
				 +" TPend.INTEGRITY_SCRIPT_NAME, To_Char(TPend.ALERT1_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT1_TIMESLOT, TPend.ALERT1_EMAIL_IDS, TPend.ALERT1_MOBILE_NO, To_Char(TPend.ALERT2_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT2_TIMESLOT,"
				 +" TPend.ALERT2_EMAIL_IDS, TPend.ALERT2_MOBILE_NO, To_Char(TPend.ALERT3_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT3_TIMESLOT, TPend.ALERT3_EMAIL_IDS, TPend.ALERT3_MOBILE_NO, TPend.ADF_SUCCESSFUL_EMAIL_IDS,"
				 +" TPend.ADF_FAILED_EMAIL_IDS, To_Char(TPend.AUTOAUTH_TIME, 'DD-MM-YYYY HH24 : MI')AUTOAUTH_TIME, TPend.ACQU_PROCESSCONTROL_STATUS_NT, TPend.ACQU_PROCESSCONTROL_STATUS, TPend.RECORD_INDICATOR_NT,"
				 +" TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,"
				 +" To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION,TPend.EXCEL_TEMPLATE_ID,TPend.TARGET_SCRIPT_TYPE_AT, TPend.TARGET_SCRIPT_TYPE, TPend.READINESS_SCRIPTS_TYPE_AT ,TPend.READINESS_SCRIPTS_TYPE, TPend.PREACTIVITY_SCRIPT_TYPE_AT, TPend.PREACTIVITY_SCRIPT_TYPE, TPend.FILE_PATTERN,"
				 +" TPend.ALERT1_SEND_FLAG, TPend.ALERT2_SEND_FLAG, TPend.ALERT3_SEND_FLAG, TPend.ADF_SUCCESSFUL_EMAIL_FLAG, TPend.ADF_FAILED_EMAIL_FLAG, TPend.EOD_INITIATED_FLAG, To_Char(TPend.DATE_LAST_EXTRACTION, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_EXTRACTION, TPend.DEBUG_MODE,"
				 +"TPend.MANDATORY_FLAG ,Tpend.MANDATORY_FLAG_AT,TPend.AUTH_ID , To_Char(TPend.AUTH_TIME, 'DD-MM-RRRR HH24 : MI')AUTH_TIME ,TPend.NODE_REQUEST ,TPend.NODE_OVERRIDE ,"
		         + "To_Char(TPend.NODE_REQUEST_TIME, 'DD-MM-RRRR HH24 : MI')NODE_REQUEST_TIME  ,To_Char(TPend.NODE_OVERRIDE_TIME , 'DD-MM-RRRR HH24 : MI')NODE_OVERRIDE_TIME,TPend.EXT_ITERATION_COUNT "
				 +" From ADF_PROCESS_CONTROL_HISTORY TPend");
		try
		{
			if (ValidationUtil.isValid(dObj.getBusinessDate())){
				params.addElement("%" + dObj.getBusinessDate() + "%");
				CommonUtils.addToQuery("To_Char(TAppr.BUSINESS_DATE, 'DD-MM-RRRR' ) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("To_Char(TAppr.BUSINESS_DATE, 'DD-MM-RRRR' ) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement("%" + CalLeBook + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(SessionContextHolder.getContext().getUpdateRestrictionLeBook()))
			{
				CommonUtils.addToQuery("TAppr.COUNTRY||'-'||TAppr.LE_BOOK IN("+SessionContextHolder.getContext().getUpdateRestrictionLeBook().toUpperCase()+") ", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY||'-'||TPend.LE_BOOK IN("+SessionContextHolder.getContext().getUpdateRestrictionLeBook().toUpperCase()+") ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTemplateName())){
				params.addElement("%" + dObj.getTemplateName().toUpperCase() +"%" );
				CommonUtils.addToQuery("UPPER(TAppr.TEMPLATE_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TAppr.TEMPLATE_NAME) LIKE ?", strBufPending);
			}

			dObj.setVerificationRequired(false);
			String orderBy=" Order By FREQUENCY_PROCESS ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	
	public List<DataAcquisitionsForPreviousBusinessDateVb> getQueryResults(DataAcquisitionsForPreviousBusinessDateVb dObj, int intStatus){

		List<DataAcquisitionsForPreviousBusinessDateVb> collTemp = null;
		String CalLeBook = removeDescLeBook(dObj.getLeBook());
		final int intKeyFieldsCount = 5;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY, T1.LE_BOOK, To_Char(TAppr.BUSINESS_DATE, 'DD-MM-YYYY') BUSINESS_DATE, TAppr.TEMPLATE_NAME,   To_Char(TAppr.NEXT_PROCESS_TIME, 'DD-MM-YYYY HH24 : MI') NEXT_PROCESS_TIME,"
				+" TAppr.ACQUISITION_PROCESS_TYPE_AT, TAppr.ACQUISITION_PROCESS_TYPE, TAppr.CONNECTIVITY_TYPE_AT, TAppr.CONNECTIVITY_TYPE, TAppr.CONNECTIVITY_DETAILS, TAppr.INTEGRITY_SCRIPT_TYPE_AT, TAppr.INTEGRITY_SCRIPT_TYPE,"
				+" TAppr.DATABASE_TYPE_AT, TAppr.DATABASE_TYPE, TAppr.DATABASE_CONNECTIVITY_DETAILS, TAppr.SERVER_FOLDER_DETAILS, TAppr.SOURCE_SCRIPT_TYPE_AT, TAppr.SOURCE_SCRIPT_TYPE,"
				+" TAppr.SOURCE_SERVER_SCRIPTS, TAppr.TARGET_SERVER_SCRIPTS, TAppr.ACQUISITION_READINESS_SCRIPTS, TAppr.FREQUENCY_PROCESS_AT, TAppr.FREQUENCY_PROCESS,  To_Char(TAppr.START_TIME, 'DD-MM-YYYY HH24 : MI') START_TIME,"
				+"  To_Char(TAppr.END_TIME, 'DD-MM-YYYY HH24 : MI') END_TIME, TAppr.PROCESS_SEQUENCE, TAppr.ACCESS_PERMISSION, TAppr.ACQUISITION_READINESS_FLAG, TAppr.RECORDS_FETCHED_COUNT, TAppr.ACQUISITION_STATUS_AT, TAppr.ACQUISITION_STATUS,"
				+" TAppr.INTEGRITY_SCRIPT_NAME, To_Char(TAppr.ALERT1_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT1_TIMESLOT, TAppr.ALERT1_EMAIL_IDS, TAppr.ALERT1_MOBILE_NO, To_Char(TAppr.ALERT2_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT2_TIMESLOT,"
				+" TAppr.ALERT2_EMAIL_IDS, TAppr.ALERT2_MOBILE_NO, To_Char(TAppr.ALERT3_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT3_TIMESLOT, TAppr.ALERT3_EMAIL_IDS, TAppr.ALERT3_MOBILE_NO, TAppr.ADF_SUCCESSFUL_EMAIL_IDS,"
				+" TAppr.ADF_FAILED_EMAIL_IDS, To_Char(TAppr.AUTOAUTH_TIME, 'DD-MM-YYYY HH24 : MI')AUTOAUTH_TIME, TAppr.ACQU_PROCESSCONTROL_STATUS_NT, TAppr.ACQU_PROCESSCONTROL_STATUS, TAppr.RECORD_INDICATOR_NT,"
				+" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,"
				+" To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION,TAppr.EXCEL_TEMPLATE_ID,TAppr.TARGET_SCRIPT_TYPE_AT, TAppr.TARGET_SCRIPT_TYPE, TAppr.READINESS_SCRIPTS_TYPE_AT, TAppr.READINESS_SCRIPTS_TYPE, TAppr.PREACTIVITY_SCRIPT_TYPE_AT, TAppr.PREACTIVITY_SCRIPT_TYPE, TAppr.FILE_PATTERN,"
				+" TAppr.ALERT1_SEND_FLAG, TAppr.ALERT2_SEND_FLAG, TAppr.ALERT3_SEND_FLAG, TAppr.ADF_SUCCESSFUL_EMAIL_FLAG, TAppr.ADF_FAILED_EMAIL_FLAG, TAppr.EOD_INITIATED_FLAG, To_Char(TAppr.DATE_LAST_EXTRACTION, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_EXTRACTION, TAppr.DEBUG_MODE,"
				+"TAppr.MANDATORY_FLAG ,TAppr.MANDATORY_FLAG_AT,TAppr.AUTH_ID ,To_Char(TAppr.AUTH_TIME, 'DD-MM-RRRR HH24 : MI')AUTH_TIME ,TAppr.NODE_REQUEST ,TAppr.NODE_OVERRIDE ,To_Char(TAppr.NODE_REQUEST_TIME, 'DD-MM-RRRR HH24 : MI')NODE_REQUEST_TIME  ,"
	            + "To_Char(TAppr.NODE_OVERRIDE_TIME, 'DD-MM-RRRR HH24 : MI')NODE_OVERRIDE_TIME ,TAppr.EXT_ITERATION_COUNT "
				+" From (select LE_BOOK as DEF,LE_BOOK||' - '||LEB_DESCRIPTION as LE_BOOK from LE_BOOK where upper(LE_BOOK) = upper(?)) T1, ADF_PROCESS_CONTROL_HISTORY TAppr"
				+" where  To_Char(TAppr.BUSINESS_DATE, 'DD-MM-RRRR' )=? And upper(TAppr.COUNTRY) = upper(?) And upper(TAppr.LE_BOOK) = upper(?) And upper(TAppr.TEMPLATE_NAME)=upper(?)");
		
		String strQueryPend = new String("Select TPend.COUNTRY, T1.LE_BOOK, To_Char(TPend.BUSINESS_DATE, 'DD-MM-YYYY') BUSINESS_DATE, TPend.TEMPLATE_NAME,   To_Char(TPend.NEXT_PROCESS_TIME, 'DD-MM-YYYY HH24 : MI') NEXT_PROCESS_TIME,"
				+" TPend.ACQUISITION_PROCESS_TYPE_AT, TPend.ACQUISITION_PROCESS_TYPE, TPend.CONNECTIVITY_TYPE_AT, TPend.CONNECTIVITY_TYPE, TPend.CONNECTIVITY_DETAILS, TPend.INTEGRITY_SCRIPT_TYPE_AT, TPend.INTEGRITY_SCRIPT_TYPE, "
				+" TPend.DATABASE_TYPE_AT, TPend.DATABASE_TYPE, TPend.DATABASE_CONNECTIVITY_DETAILS, TPend.SERVER_FOLDER_DETAILS, TPend.SOURCE_SCRIPT_TYPE_AT, TPend.SOURCE_SCRIPT_TYPE,"
				+" TPend.SOURCE_SERVER_SCRIPTS, TPend.TARGET_SERVER_SCRIPTS, TPend.ACQUISITION_READINESS_SCRIPTS, TPend.FREQUENCY_PROCESS_AT, TPend.FREQUENCY_PROCESS,  To_Char(TPend.START_TIME, 'DD-MM-YYYY HH24 : MI') START_TIME,"
				+"  To_Char(TPend.END_TIME, 'DD-MM-YYYY HH24 : MI') END_TIME, TPend.PROCESS_SEQUENCE, TPend.ACCESS_PERMISSION, TPend.ACQUISITION_READINESS_FLAG, TPend.RECORDS_FETCHED_COUNT, TPend.ACQUISITION_STATUS_AT, TPend.ACQUISITION_STATUS,"
				+" TPend.INTEGRITY_SCRIPT_NAME, To_Char(TPend.ALERT1_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT1_TIMESLOT, TPend.ALERT1_EMAIL_IDS, TPend.ALERT1_MOBILE_NO, To_Char(TPend.ALERT2_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT2_TIMESLOT,"
				+" TPend.ALERT2_EMAIL_IDS, TPend.ALERT2_MOBILE_NO, To_Char(TPend.ALERT3_TIMESLOT, 'DD-MM-YYYY HH24 : MI')ALERT3_TIMESLOT, TPend.ALERT3_EMAIL_IDS, TPend.ALERT3_MOBILE_NO, TPend.ADF_SUCCESSFUL_EMAIL_IDS,"
				+" TPend.ADF_FAILED_EMAIL_IDS, To_Char(TPend.AUTOAUTH_TIME, 'DD-MM-YYYY HH24 : MI')AUTOAUTH_TIME, TPend.ACQU_PROCESSCONTROL_STATUS_NT, TPend.ACQU_PROCESSCONTROL_STATUS, TPend.RECORD_INDICATOR_NT,"
				+" TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,"
				+" To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION,TPend.EXCEL_TEMPLATE_ID,TPend.TARGET_SCRIPT_TYPE_AT, TPend.TARGET_SCRIPT_TYPE, TPend.READINESS_SCRIPTS_TYPE_AT ,TPend.READINESS_SCRIPTS_TYPE, TPend.PREACTIVITY_SCRIPT_TYPE_AT, TPend.PREACTIVITY_SCRIPT_TYPE, TPend.FILE_PATTERN,"
				+" TPend.ALERT1_SEND_FLAG, TPend.ALERT2_SEND_FLAG, TPend.ALERT3_SEND_FLAG, TPend.ADF_SUCCESSFUL_EMAIL_FLAG, TPend.ADF_FAILED_EMAIL_FLAG, TPend.EOD_INITIATED_FLAG, To_Char(TPend.DATE_LAST_EXTRACTION, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_EXTRACTION, TPend.DEBUG_MODE,"
				+"TPend.MANDATORY_FLAG ,Tpend.MANDATORY_FLAG_AT,TPend.AUTH_ID ,To_Char(TPend.AUTH_TIME, 'DD-MM-RRRR HH24 : MI')AUTH_TIME  ,TPend.NODE_REQUEST ,TPend.NODE_OVERRIDE ,To_Char(TPend.NODE_REQUEST_TIME, 'DD-MM-RRRR HH24 : MI')NODE_REQUEST_TIME ,"
	            +"To_Char(TPend.NODE_OVERRIDE_TIME, 'DD-MM-RRRR HH24 : MI')NODE_OVERRIDE_TIME,TPend.EXT_ITERATION_COUNT  "
				+" From (select LE_BOOK as DEF,LE_BOOK||' - '||LEB_DESCRIPTION as LE_BOOK from LE_BOOK where upper(LE_BOOK) = upper(?)) T1, ADF_PROCESS_CONTROL_HISTORY TPend"
				+" where  To_Char(TPend.BUSINESS_DATE, 'DD-MM-RRRR' )=? And upper(TPend.COUNTRY) = upper(?) And upper(TPend.LE_BOOK) = upper(?) And upper(TPend.TEMPLATE_NAME)=upper(?)");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getLeBook().toUpperCase().trim());
		objParams[1] = new String(dObj.getBusinessDate().toUpperCase().trim());
		objParams[2] = new String(dObj.getCountry().toUpperCase().trim());
		objParams[3] = new String(CalLeBook.trim().trim());
		objParams[4] = new String(dObj.getTemplateName().toUpperCase().trim());

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<DataAcquisitionsForPreviousBusinessDateVb> selectApprovedRecord(DataAcquisitionsForPreviousBusinessDateVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<DataAcquisitionsForPreviousBusinessDateVb> doSelectPendingRecord(DataAcquisitionsForPreviousBusinessDateVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(DataAcquisitionsForPreviousBusinessDateVb records){return records.getAcquControlstatus();}
	@Override
	protected void setStatus(DataAcquisitionsForPreviousBusinessDateVb vObject,int status){vObject.setAcquControlstatus(status);}

	@Override
	protected void setServiceDefaults(){
		serviceName = "dataAcquAlertControl";
		serviceDesc = CommonUtils.getResourceManger().getString("dataAcquAlertControl");
		tableName = "ADF_PROCESS_CONTROL_HISTORY";
		childTableName = "ADF_PROCESS_CONTROL_HISTORY";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
}