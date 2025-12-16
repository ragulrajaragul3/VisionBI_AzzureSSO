package com.vision.dao;

import java.io.Reader;
import java.io.StringReader;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.DataAcqProcessContVb;
import com.vision.vb.VisionUsersVb;

public class DataAcqProcessContDao extends AbstractDao<DataAcqProcessContVb> {
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DataAcqProcessContVb dataAcqProcessContVb = new DataAcqProcessContVb();
				dataAcqProcessContVb.setCountry(rs.getString("COUNTRY"));
				dataAcqProcessContVb.setLebook(rs.getString("LE_BOOK"));
				dataAcqProcessContVb.setBusinessdate(rs.getString("BUSINESS_DATE"));
				dataAcqProcessContVb.setTemplatename(rs.getString("TEMPLATE_NAME"));
				dataAcqProcessContVb.setNextprocesstime(rs.getString("NEXT_PROCESS_TIME"));
				dataAcqProcessContVb.setAcquisitionprocesstypeat(rs.getInt("ACQUISITION_PROCESS_TYPE_AT"));
				dataAcqProcessContVb.setAcquisitionprocesstype(rs.getString("ACQUISITION_PROCESS_TYPE"));
				dataAcqProcessContVb.setConnectivitytypeat(rs.getInt("CONNECTIVITY_TYPE_AT"));
				if(rs.getString("CONNECTIVITY_TYPE")!= null){
					dataAcqProcessContVb.setConnectivitytype((rs.getString("CONNECTIVITY_TYPE")));
				}else{
					dataAcqProcessContVb.setConnectivitytype("");
				}
				dataAcqProcessContVb.setDatabasetypeat((rs.getInt("DATABASE_TYPE_AT")));
				if(rs.getString("DATABASE_TYPE")!= null){
					dataAcqProcessContVb.setDatabasetype((rs.getString("DATABASE_TYPE")));
				}else{
					dataAcqProcessContVb.setDatabasetype("");
				}
				dataAcqProcessContVb.setDatabaseconnectivitydetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				if(rs.getString("SERVER_FOLDER_DETAILS") != null){
					dataAcqProcessContVb.setServerfolderdetails(rs.getString("SERVER_FOLDER_DETAILS"));
				}else{
					dataAcqProcessContVb.setServerfolderdetails("");
				}
				dataAcqProcessContVb.setSourcescripttypeat(rs.getInt("SOURCE_SCRIPT_TYPE_AT"));
				if(rs.getString("SOURCE_SCRIPT_TYPE") != null){
					dataAcqProcessContVb.setSourcescripttype(rs.getString("SOURCE_SCRIPT_TYPE"));
				}else{
					dataAcqProcessContVb.setSourcescripttype("");	
				}
				dataAcqProcessContVb.setSourceserverscripts(rs.getString("SOURCE_SERVER_SCRIPTS"));
				if(rs.getString("TARGET_SERVER_SCRIPTS") != null){
					dataAcqProcessContVb.setTargetserverscripts(rs.getString("TARGET_SERVER_SCRIPTS"));
				}else{
					dataAcqProcessContVb.setTargetserverscripts("");
				}				
				dataAcqProcessContVb.setAcquisitionreadinessscripts(rs.getString("ACQUISITION_READINESS_SCRIPTS"));
				dataAcqProcessContVb.setFrequencyprocessat(rs.getInt("FREQUENCY_PROCESS_AT"));
				if(rs.getString("FREQUENCY_PROCESS") != null){
					dataAcqProcessContVb.setFrequencyprocess(rs.getString("FREQUENCY_PROCESS"));
				}else{
					dataAcqProcessContVb.setFrequencyprocess("");
				}
						
				dataAcqProcessContVb.setProcesssequence(rs.getInt("PROCESS_SEQUENCE"));
				dataAcqProcessContVb.setAccesspermision(rs.getString("ACCESS_PERMISSION"));
				dataAcqProcessContVb.setAcquisitionreadinessflag(rs.getString("ACQUISITION_READINESS_FLAG"));
				dataAcqProcessContVb.setRecordsfetchedcount(rs.getInt("RECORDS_FETCHED_COUNT"));
			    dataAcqProcessContVb.setIntegrityscriptname(rs.getString("INTEGRITY_SCRIPT_NAME"));
				dataAcqProcessContVb.setAlert1timeslot(rs.getString("ALERT1_TIMESLOT"));
				if(rs.getString("ALERT1_EMAIL_IDS") != null){
					dataAcqProcessContVb.setAlert1emailids(rs.getString("ALERT1_EMAIL_IDS"));
				}else{
					dataAcqProcessContVb.setAlert1emailids("");
				}
				dataAcqProcessContVb.setAlert1mobileno(rs.getString("ALERT1_MOBILE_NO"));
				
				if(rs.getString("ALERT2_TIMESLOT") != null){
					dataAcqProcessContVb.setAlert2timeslot(rs.getString("ALERT2_TIMESLOT"));
				}else{
					dataAcqProcessContVb.setAlert2timeslot("");
				}
				dataAcqProcessContVb.setAlert2emailids(rs.getString("ALERT2_EMAIL_IDS"));
				dataAcqProcessContVb.setAlert2mobileno(rs.getString("ALERT2_MOBILE_NO"));
				dataAcqProcessContVb.setAlert3timeslot(rs.getString("ALERT3_TIMESLOT"));
				dataAcqProcessContVb.setAlert3emailids(rs.getString("ALERT3_EMAIL_IDS"));
				dataAcqProcessContVb.setAlert3mobileno(rs.getString("ALERT3_MOBILE_NO"));
				dataAcqProcessContVb.setAdfsuccessfulemailids(rs.getString("ADF_SUCCESSFUL_EMAIL_IDS"));
				if(rs.getString("ADF_FAILED_EMAIL_IDS") != null){
					dataAcqProcessContVb.setAdffailedemailids(rs.getString("ADF_FAILED_EMAIL_IDS"));
				}else{
					dataAcqProcessContVb.setAdffailedemailids("");
				}				
				if(rs.getString("AUTOAUTH_TIME") != null){
					dataAcqProcessContVb.setAutoauthtime(rs.getString("AUTOAUTH_TIME"));
				}else{
					dataAcqProcessContVb.setAutoauthtime("");
				}	
				dataAcqProcessContVb.setAcquisitionstatusat(rs.getInt("ACQUISITION_STATUS_AT"));
				dataAcqProcessContVb.setAcquisitionstatus(rs.getString("ACQUISITION_STATUS"));
				dataAcqProcessContVb.setAcquprocontstatusnt(rs.getInt("ACQU_PROCESSCONTROL_STATUS_NT"));
				dataAcqProcessContVb.setAcquprocontstatus(rs.getInt("ACQU_PROCESSCONTROL_STATUS"));
				dataAcqProcessContVb.setDbStatus(rs.getInt("ACQU_PROCESSCONTROL_STATUS"));
				dataAcqProcessContVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				dataAcqProcessContVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				dataAcqProcessContVb.setMaker(rs.getLong("MAKER"));
				dataAcqProcessContVb.setVerifier(rs.getLong("VERIFIER"));
				dataAcqProcessContVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				dataAcqProcessContVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				dataAcqProcessContVb.setDateCreation(rs.getString("DATE_CREATION"));
				if(rs.getString("CONNECTIVITY_DETAILS")!= null){
					dataAcqProcessContVb.setConnectivitydetails((rs.getString("CONNECTIVITY_DETAILS")));
				}else{
					dataAcqProcessContVb.setConnectivitydetails("");
				}
                dataAcqProcessContVb.setTargetScriptTypeAt(rs.getInt("TARGET_SCRIPT_TYPE_AT"));
				if(rs.getString("TARGET_SCRIPT_TYPE") != null){
					dataAcqProcessContVb.setTargetScriptType(rs.getString("TARGET_SCRIPT_TYPE"));
				}else{
					dataAcqProcessContVb.setTargetScriptType("");	
				}
                dataAcqProcessContVb.setReadinessScriptsTypeAt(rs.getInt("READINESS_SCRIPTS_TYPE_AT"));
				
				if(rs.getString("READINESS_SCRIPTS_TYPE") != null){
					dataAcqProcessContVb.setReadinessScriptsType(rs.getString("READINESS_SCRIPTS_TYPE"));
				}else{
					dataAcqProcessContVb.setReadinessScriptsType("");	
				}
				if(rs.getString("EOD_INITIATED_FLAG") != null){
					dataAcqProcessContVb.setEodInitiatedFlag(rs.getString("EOD_INITIATED_FLAG"));
				}else{
					dataAcqProcessContVb.setEodInitiatedFlag("");	
				}
				if(rs.getString("EXCEL_TEMPLATE_ID") != null){
					dataAcqProcessContVb.setExcelTemplateId(rs.getString("EXCEL_TEMPLATE_ID"));
				}else{
					dataAcqProcessContVb.setExcelTemplateId("");	
				}
				if(rs.getString("FILE_PATTERN") != null){
					dataAcqProcessContVb.setFilePattern(rs.getString("FILE_PATTERN"));
				}else{
					dataAcqProcessContVb.setFilePattern("");	
				}
				if(rs.getString("PREACTIVITY_SCRIPT_TYPE") != null){
					dataAcqProcessContVb.setPreactivityScriptType(rs.getString("PREACTIVITY_SCRIPT_TYPE"));
				}else{
					dataAcqProcessContVb.setPreactivityScriptType("");	
				}
				if(rs.getString("PREACTIVITY_SCRIPTS") != null){
					dataAcqProcessContVb.setPreactivityScript(rs.getString("PREACTIVITY_SCRIPTS"));
				}else{
					dataAcqProcessContVb.setPreactivityScript("");
				}
				if(rs.getString("MANDATORY_FLAG") != null){
					dataAcqProcessContVb.setMandatoryFlag(rs.getString("MANDATORY_FLAG"));
				}else{
					dataAcqProcessContVb.setMandatoryFlag("");
				}
				dataAcqProcessContVb.setMandatoryFlagAt(rs.getInt("MANDATORY_FLAG_AT"));
                dataAcqProcessContVb.setAuthId(rs.getLong("AUTH_ID"));
                if(rs.getString("AUTH_TIME") != null){
					dataAcqProcessContVb.setAuthTime(rs.getString("AUTH_TIME"));
				}else{
					dataAcqProcessContVb.setAuthTime("");
				}
                if(rs.getString("NODE_REQUEST") != null){
					dataAcqProcessContVb.setNodeRequest(rs.getString("NODE_REQUEST"));
				}else{
					dataAcqProcessContVb.setNodeRequest("");
				}
                if(rs.getString("NODE_OVERRIDE") != null){
					dataAcqProcessContVb.setNodeOverride(rs.getString("NODE_OVERRIDE"));
				}else{
					dataAcqProcessContVb.setNodeOverride("");
				}
                if(rs.getString("NODE_REQUEST_TIME") != null){
					dataAcqProcessContVb.setNodeRequestTime(rs.getString("NODE_REQUEST_TIME"));
				}else{
					dataAcqProcessContVb.setNodeRequestTime("");
				}
                if(rs.getString("NODE_OVERRIDE_TIME") != null){
					dataAcqProcessContVb.setNodeOverrideTime(rs.getString("NODE_OVERRIDE_TIME"));
				}else{
					dataAcqProcessContVb.setNodeOverrideTime("");
				}
                dataAcqProcessContVb.setExtIterationCount(rs.getInt("EXT_ITERATION_COUNT"));
                dataAcqProcessContVb.setIntergrityScriptsTypeAt(rs.getInt("INTEGRITY_SCRIPT_TYPE_AT"));
				if(rs.getString("INTEGRITY_SCRIPT_TYPE") != null){
					dataAcqProcessContVb.setIntergrityScriptsType(rs.getString("INTEGRITY_SCRIPT_TYPE"));
				}else{
					dataAcqProcessContVb.setIntergrityScriptsType("");	
				}
				
				if(rs.getString("START_TIME") != null){
					dataAcqProcessContVb.setStarttime(rs.getString("START_TIME"));
				}else{
					dataAcqProcessContVb.setStarttime("");
				}
				if(rs.getString("END_TIME") != null){
					dataAcqProcessContVb.setEndtime(rs.getString("END_TIME"));
				}else{
					dataAcqProcessContVb.setEndtime("");
				}		
				if(ValidationUtil.isValid(dataAcqProcessContVb.getStarttime())){
					String[] AdfTempStartDay=dataAcqProcessContVb.getStarttime().split("\\s+");
					dataAcqProcessContVb.setAdfStartDay(AdfTempStartDay[0]);
					dataAcqProcessContVb.setStarttime(AdfTempStartDay[1]+" "+AdfTempStartDay[2]+" "+AdfTempStartDay[3]);
				}
				
				if(ValidationUtil.isValid(dataAcqProcessContVb.getEndtime())){
					String[] AdfTempEndDay=dataAcqProcessContVb.getEndtime().split("\\s+");
					dataAcqProcessContVb.setAdfEndDay(AdfTempEndDay[0]);
					dataAcqProcessContVb.setEndtime(AdfTempEndDay[1]+" "+AdfTempEndDay[2]+" "+AdfTempEndDay[3]);
				}
				
				if(ValidationUtil.isValid(dataAcqProcessContVb.getNextprocesstime())){
					String[] AdfTempNextDay=dataAcqProcessContVb.getNextprocesstime().split("\\s+");
					dataAcqProcessContVb.setAdfNextDay(AdfTempNextDay[0]);
					dataAcqProcessContVb.setNextprocesstime(AdfTempNextDay[1]+" "+AdfTempNextDay[2]+" "+AdfTempNextDay[3]);
				}
				dataAcqProcessContVb.setAdfNumber(rs.getString("ADF_NUMBER"));
				dataAcqProcessContVb.setSubAdfNumber(rs.getString("SUB_ADF_NUMBER"));
				return dataAcqProcessContVb;
			}
		};
		return mapper;
	}
	
	public List<DataAcqProcessContVb> getQueryPopupResults(DataAcqProcessContVb dObj){
		String LeBookVal ="";
		if(ValidationUtil.isValid(dObj.getLebook())){
			LeBookVal = removeDescLeBook(dObj.getLebook());
		}else{
			 LeBookVal=dObj.getLebook();
		}
        String AdfStartDay=ActualTimeDateModifier(dObj.getAdfStartDay(),dObj.getStarttime());
		String AdfEndDay=ActualTimeDateModifier(dObj.getAdfEndDay(),dObj.getEndtime());
		String AdfNextDay=ActualTimeDateModifier(dObj.getAdfNextDay(),dObj.getNextprocesstime());
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK,To_Char(TAppr.BUSINESS_DATE, 'DD-MM-RRRR') BUSINESS_DATE , " +
			"TAppr.TEMPLATE_NAME , " +
			"To_Char(TAppr.NEXT_PROCESS_TIME, 'dd-MM-yyyy HH : mm') NEXT_PROCESS_TIME , TAppr.ACQUISITION_PROCESS_TYPE_AT, " +
			"TAppr.ACQUISITION_PROCESS_TYPE, TAppr.CONNECTIVITY_TYPE_AT," +
			"TAppr.CONNECTIVITY_TYPE,TAppr.CONNECTIVITY_DETAILS, " +
			"TAppr.DATABASE_TYPE_AT,TAppr.DATABASE_TYPE,TAppr.DATABASE_CONNECTIVITY_DETAILS," +
			"TAppr.SERVER_FOLDER_DETAILS," +
			"TAppr.SOURCE_SCRIPT_TYPE_AT, TAppr.SOURCE_SCRIPT_TYPE," +
			"To_CHAR(TAppr.SOURCE_SERVER_SCRIPTS) SOURCE_SERVER_SCRIPTS,To_CHAR(TAppr.TARGET_SERVER_SCRIPTS)TARGET_SERVER_SCRIPTS,To_CHAR(TAppr.ACQUISITION_READINESS_SCRIPTS) ACQUISITION_READINESS_SCRIPTS, TAppr.FREQUENCY_PROCESS_AT," +
			"TAppr.FREQUENCY_PROCESS, To_Char(TAppr.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME," +
			"To_Char(TAppr.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME, TAppr.PROCESS_SEQUENCE," +
			"TAppr.ACCESS_PERMISSION, TAppr.ACQUISITION_READINESS_FLAG," +
			"TAppr.RECORDS_FETCHED_COUNT, " +
			"TAppr.ACQUISITION_STATUS_AT, ACQUISITION_STATUS," +
			"TAppr.INTEGRITY_SCRIPT_NAME, To_Char(TAppr.ALERT1_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT1_TIMESLOT, TAppr.ALERT1_EMAIL_IDS," +
			"TAppr.ALERT1_MOBILE_NO, To_Char(TAppr.ALERT2_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT2_TIMESLOT," +
			"TAppr.ALERT2_EMAIL_IDS, TAppr.ALERT2_MOBILE_NO," +
			"To_Char(TAppr.ALERT3_TIMESLOT , 'dd-MM-yyyy HH:mm:ss')ALERT3_TIMESLOT , TAppr.ALERT3_EMAIL_IDS, TAppr.ALERT3_MOBILE_NO, TAppr.ADF_SUCCESSFUL_EMAIL_IDS, TAppr.ADF_FAILED_EMAIL_IDS, TAppr.AUTOAUTH_TIME," +
			"TAppr.TARGET_SCRIPT_TYPE_AT, TAppr.TARGET_SCRIPT_TYPE, TAppr.READINESS_SCRIPTS_TYPE_AT ,TAppr.READINESS_SCRIPTS_TYPE, TAppr.EOD_INITIATED_FLAG, TAppr.EXCEL_TEMPLATE_ID, "+
            "TAppr.FILE_PATTERN ,TAppr.ACQU_PROCESSCONTROL_STATUS_NT,TAppr.ACQU_PROCESSCONTROL_STATUS, "+
            "TAppr.MANDATORY_FLAG ,TAppr.MANDATORY_FLAG_AT, TAppr.AUTH_ID,To_Char(TAppr.AUTH_TIME, 'dd-MM-yyyy HH:mm:ss')AUTH_TIME ,TAppr.NODE_REQUEST ,TAppr.NODE_OVERRIDE ,"
            + "To_Char(TAppr.NODE_REQUEST_TIME, 'dd-MM-yyyy HH:mm:ss')NODE_REQUEST_TIME  ,To_Char(TAppr.NODE_OVERRIDE_TIME , 'dd-MM-yyyy HH:mm:ss')NODE_OVERRIDE_TIME ,"+
            "TAppr.INTEGRITY_SCRIPT_TYPE_AT ,TAppr.INTEGRITY_SCRIPT_TYPE,"+
			"TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, " +
			"TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"To_Char(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.PREACTIVITY_SCRIPT_TYPE_AT, TAppr.PREACTIVITY_SCRIPT_TYPE , TO_CHAR(TAppr.PREACTIVITY_SCRIPTS) PREACTIVITY_SCRIPTS,TAppr.EXT_ITERATION_COUNT, TAppr.ADF_NUMBER, TAppr.SUB_ADF_NUMBER  " +
			" From ADF_PROCESS_CONTROL TAppr ");
		String strWhereNotExists = new String(" Not exists (Select 'X' From ADF_PROCESS_CONTROL_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY and "
				+ "TPend.LE_BOOK = TAppr.LE_Book and " +
		" TPend.BUSINESS_DATE = TAppr.BUSINESS_DATE and TPend.TEMPLATE_NAME = TAppr.TEMPLATE_NAME ) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK,To_Char(TPend.BUSINESS_DATE, 'DD-MM-RRRR') BUSINESS_DATE , " +
			"TPend.TEMPLATE_NAME , " +
			"To_Char(TPend.NEXT_PROCESS_TIME, 'dd-MM-yyyy HH : mm') NEXT_PROCESS_TIME , TPend.ACQUISITION_PROCESS_TYPE_AT, " +
			"TPend.ACQUISITION_PROCESS_TYPE, TPend.CONNECTIVITY_TYPE_AT," +
			"TPend.CONNECTIVITY_TYPE,TPend.CONNECTIVITY_DETAILS, " +
			"TPend.DATABASE_TYPE_AT,TPend.DATABASE_TYPE,TPend.DATABASE_CONNECTIVITY_DETAILS," +
			"TPend.SERVER_FOLDER_DETAILS," +
			"TPend.SOURCE_SCRIPT_TYPE_AT, TPend.SOURCE_SCRIPT_TYPE," +
			"To_CHAR(TPend.SOURCE_SERVER_SCRIPTS) SOURCE_SERVER_SCRIPTS, To_CHAR(TPend.TARGET_SERVER_SCRIPTS) TARGET_SERVER_SCRIPTS, TO_CHAR(TPend.ACQUISITION_READINESS_SCRIPTS)ACQUISITION_READINESS_SCRIPTS, TPend.FREQUENCY_PROCESS_AT," +
			"TPend.FREQUENCY_PROCESS, To_Char(TPend.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME," +
			"To_Char(TPend.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME, TPend.PROCESS_SEQUENCE," +
			"TPend.ACCESS_PERMISSION, TPend.ACQUISITION_READINESS_FLAG," +
			"TPend.RECORDS_FETCHED_COUNT, " +
			"TPend.ACQUISITION_STATUS_AT, ACQUISITION_STATUS," +
			"TPend.INTEGRITY_SCRIPT_NAME, To_Char(TPend.ALERT1_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT1_TIMESLOT, TPend.ALERT1_EMAIL_IDS," +
			"TPend.ALERT1_MOBILE_NO, To_Char(TPend.ALERT2_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT2_TIMESLOT," +
			"TPend.ALERT2_EMAIL_IDS, TPend.ALERT2_MOBILE_NO," +
			"To_Char(TPend.ALERT3_TIMESLOT , 'dd-MM-yyyy HH:mm:ss')ALERT3_TIMESLOT , TPend.ALERT3_EMAIL_IDS, TPend.ALERT3_MOBILE_NO, TPend.ADF_SUCCESSFUL_EMAIL_IDS, TPend.ADF_FAILED_EMAIL_IDS, TPend.AUTOAUTH_TIME," +
			"TPend.TARGET_SCRIPT_TYPE_AT, TPend.TARGET_SCRIPT_TYPE, TPend.READINESS_SCRIPTS_TYPE_AT ,TPend.READINESS_SCRIPTS_TYPE, TPend.EOD_INITIATED_FLAG, TPend.EXCEL_TEMPLATE_ID, "+
			"TPend.FILE_PATTERN ,TPend.ACQU_PROCESSCONTROL_STATUS_NT, TPend.ACQU_PROCESSCONTROL_STATUS,"+
            "TPend.MANDATORY_FLAG ,TPend.MANDATORY_FLAG_AT,TPend.AUTH_ID , To_Char(TPend.AUTH_TIME, 'dd-MM-yyyy HH:mm:ss')AUTH_TIME ,TPend.NODE_REQUEST ,TPend.NODE_OVERRIDE ,"
            + "To_Char(TPend.NODE_REQUEST_TIME, 'dd-MM-yyyy HH:mm:ss')NODE_REQUEST_TIME  ,To_Char(TPend.NODE_OVERRIDE_TIME , 'dd-MM-yyyy HH:mm:ss')NODE_OVERRIDE_TIME ,"+
            "TPend.INTEGRITY_SCRIPT_TYPE_AT ,TPend.INTEGRITY_SCRIPT_TYPE,"+
            "TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, " +
			"TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, To_Char(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"To_Char(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.PREACTIVITY_SCRIPT_TYPE_AT, TPend.PREACTIVITY_SCRIPT_TYPE, TO_CHAR(TPend.PREACTIVITY_SCRIPTS) PREACTIVITY_SCRIPTS,TPend.EXT_ITERATION_COUNT, TPend.ADF_NUMBER, TPend.SUB_ADF_NUMBER  " +
			" From ADF_PROCESS_CONTROL_PEND TPend  ");	
		try
		{
			//check if the column [Acqu_ProcessControl_Status] should be included in the query
			if (dObj.getAcquprocontstatus ()!= -1)
			{
				params.addElement(new Integer(dObj.getAcquprocontstatus()));
				CommonUtils.addToQuery("TAppr.ACQU_PROCESSCONTROL_STATUS  = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQU_PROCESSCONTROL_STATUS  = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLebook())){
				params.addElement("%" + LeBookVal.toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) LIKE ?", strBufPending);
			}
			
/*			if (ValidationUtil.isValid(SessionContextHolder.getContext().getUpdateRestrictionLeBook()))
			{
				CommonUtils.addToQuery("TAppr.COUNTRY||'-'||TAppr.LE_BOOK IN("+SessionContextHolder.getContext().getUpdateRestrictionLeBook().toUpperCase()+") ", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY||'-'||TPend.LE_BOOK IN("+SessionContextHolder.getContext().getUpdateRestrictionLeBook().toUpperCase()+") ", strBufPending);
			}*/
			
			if (ValidationUtil.isValid(dObj.getTemplatename()) && !"-1".equalsIgnoreCase(dObj.getTemplatename()))
			{
				params.addElement(dObj.getTemplatename().toUpperCase());
				CommonUtils.addToQuery("TAppr.TEMPLATE_NAME = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TEMPLATE_NAME = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBusinessdate()))
			{
				params.addElement(dObj.getBusinessdate());
				CommonUtils. addToQuery("TAppr.BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') ", strBufApprove);
				CommonUtils.addToQuery("TPend.BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') ", strBufPending);
			}
			if (ValidationUtil.isValid(AdfStartDay) &&  "-1".equalsIgnoreCase(AdfStartDay)){
				params.addElement(AdfStartDay);
				CommonUtils.addToQuery("TAppr.START_TIME = TO_DATE(?,'DD-MM-YYYY HH24:MI') ", strBufApprove);
				CommonUtils.addToQuery("TPend.START_TIME = TO_DATE(?,'DD-MM-YYYY HH24:MI') ", strBufPending);
			}
			if (ValidationUtil.isValid(AdfEndDay) &&  "-1".equalsIgnoreCase(AdfEndDay)){
				params.addElement(AdfEndDay);
				CommonUtils.addToQuery("TAppr.END_TIME = TO_DATE(?,'DD-MM-YYYY HH24:MI') ", strBufApprove);
				CommonUtils.addToQuery("TPend.END_TIME = TO_DATE(?,'DD-MM-YYYY HH24:MI') ", strBufPending);
			}
			
			if (ValidationUtil.isValid(AdfNextDay) &&  "-1".equalsIgnoreCase(AdfNextDay)){
				params.addElement(AdfNextDay);
				CommonUtils.addToQuery("TAppr.NEXT_PROCESS_TIME = TO_DATE(?,'DD-MM-YYYY HH24:MI') ", strBufApprove);
				CommonUtils.addToQuery("TPend.NEXT_PROCESS_TIME = TO_DATE(?,'DD-MM-YYYY HH24:MI') ", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getAcquisitionprocesstype()) && !"-1".equalsIgnoreCase(dObj.getAcquisitionprocesstype()))
			{
				params.addElement(dObj.getAcquisitionprocesstype().toUpperCase());
				CommonUtils.addToQuery("TAppr.ACQUISITION_PROCESS_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQUISITION_PROCESS_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrequencyprocess()) && !"-1".equalsIgnoreCase(dObj.getFrequencyprocess()))
			{
				params.addElement("%" + dObj.getFrequencyprocess().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.FREQUENCY_PROCESS LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FREQUENCY_PROCESS LIKE ?", strBufPending);
			}
			if (dObj.getProcesssequence() > 0)
			{
				params.addElement(new Integer(dObj.getProcesssequence()));
				CommonUtils.addToQuery("TAppr.PROCESS_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROCESS_SEQUENCE = ?", strBufPending);
			}
			if (dObj.getRecordsfetchedcount() > 0)
			{
				params.addElement(new Integer(dObj.getRecordsfetchedcount()));
				CommonUtils.addToQuery("TAppr.RECORDS_FETCHED_COUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECORDS_FETCHED_COUNT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAcquisitionstatus()) && !"-1".equalsIgnoreCase(dObj.getAcquisitionstatus()))
			{
				params.addElement( dObj.getAcquisitionstatus().toUpperCase() );
				CommonUtils.addToQuery("TAppr.ACQUISITION_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACQUISITION_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTargetScriptType()) && !"-1".equalsIgnoreCase(dObj.getTargetScriptType()))
			{
				params.addElement(dObj.getTargetScriptType().toUpperCase());
				CommonUtils.addToQuery("TAppr.TARGET_SCRIPT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TARGET_SCRIPT_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPreactivityScriptType()) && !"-1".equalsIgnoreCase(dObj.getPreactivityScriptType()))
			{
				params.addElement(dObj.getPreactivityScriptType().toUpperCase());
				CommonUtils.addToQuery("TAppr.PREACTIVITY_SCRIPT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PREACTIVITY_SCRIPT_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReadinessScriptsType()) && !"-1".equalsIgnoreCase(dObj.getReadinessScriptsType()))
			{
				params.addElement(dObj.getReadinessScriptsType().toUpperCase());
				CommonUtils.addToQuery("TAppr.READINESS_SCRIPTS_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.READINESS_SCRIPTS_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIntergrityScriptsType()) && !"-1".equalsIgnoreCase(dObj.getIntergrityScriptsType()))
			{
				params.addElement(dObj.getIntergrityScriptsType().toUpperCase());
				CommonUtils.addToQuery("TAppr.INTEGRITY_SCRIPT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEGRITY_SCRIPT_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getExcelTemplateId()))
			{
				params.addElement( dObj.getExcelTemplateId().toUpperCase() );
				CommonUtils.addToQuery("TAppr.EXCEL_TEMPLATE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.EXCEL_TEMPLATE_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilePattern())){
				params.addElement("%" +dObj.getFilePattern() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.FILE_PATTERN) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FILE_PATTERN) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNodeRequest())){
				params.addElement("%" +dObj.getNodeRequest() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NODE_REQUEST) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NODE_REQUEST) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNodeOverride())){
				params.addElement("%" +dObj.getNodeOverride() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NODE_OVERRIDE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NODE_OVERRIDE) LIKE ?", strBufPending);
			}
			if (dObj.getAuthId()!= 0)
			{
				params.addElement(new Long(dObj.getAuthId()));
				CommonUtils.addToQuery("TAppr.AUTH_ID  = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AUTH_ID  = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAuthTime()))
			{
				params.addElement(dObj.getAuthTime());
				CommonUtils. addToQuery("TAppr.AUTH_TIME = To_Date(?, 'DD-MM-YYYY') ", strBufApprove);
				CommonUtils.addToQuery("TPend.AUTH_TIME = To_Date(?, 'DD-MM-YYYY') ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNodeOverrideTime()))
			{
				params.addElement(dObj.getNodeOverrideTime());
				CommonUtils. addToQuery("TAppr.NODE_OVERRIDE_TIME = To_Date(?, 'DD-MM-YYYY') ", strBufApprove);
				CommonUtils.addToQuery("TPend.NODE_OVERRIDE_TIME = To_Date(?, 'DD-MM-YYYY') ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNodeRequestTime()))
			{
				params.addElement(dObj.getNodeRequestTime());
				CommonUtils. addToQuery("TAppr.NODE_REQUEST_TIME = To_Date(?, 'DD-MM-YYYY') ", strBufApprove);
				CommonUtils.addToQuery("TPend.NODE_REQUEST_TIME = To_Date(?, 'DD-MM-YYYY') ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAdfNumber())){
				params.addElement(dObj.getAdfNumber().toUpperCase());
				CommonUtils.addToQuery("TAppr.ADF_NUMBER = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ADF_NUMBER = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSubAdfNumber())){
				params.addElement(dObj.getSubAdfNumber().toUpperCase());
				CommonUtils.addToQuery("TAppr.SUB_ADF_NUMBER = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SUB_ADF_NUMBER = ?", strBufPending);
			}
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			//Update Restriction - UBA
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
			if("Y".equalsIgnoreCase(visionUsersVb.getUpdateRestriction())){
				if(ValidationUtil.isValid(visionUsersVb.getCountry())){
					CommonUtils.addToQuery("TAppr.COUNTRY||'-'||TAppr.LE_BOOK IN ("+visionUsersVb.getCountry()+") ", strBufApprove);
					CommonUtils.addToQuery("TPend.COUNTRY||'-'||TPend.LE_BOOK IN ("+visionUsersVb.getCountry()+") ", strBufPending);
				}
			}
			String orderBy=" Order By COUNTRY, LE_BOOK, TEMPLATE_NAME";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getMapper());
			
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
	public List<DataAcqProcessContVb> getQueryResults(DataAcqProcessContVb dObj, int intStatus){
		setServiceDefaults();
		List<DataAcqProcessContVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String LeBookVal = removeDescLeBook(dObj.getLebook());
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK,To_Char(TAppr.BUSINESS_DATE, 'DD-MM-RRRR') BUSINESS_DATE , " +
			"TAppr.TEMPLATE_NAME , " +
			"To_Char(TAppr.NEXT_PROCESS_TIME, 'dd-MM-yyyy HH : mm') NEXT_PROCESS_TIME , TAppr.ACQUISITION_PROCESS_TYPE_AT, " +
			"TAppr.ACQUISITION_PROCESS_TYPE, TAppr.CONNECTIVITY_TYPE_AT," +
			"TAppr.CONNECTIVITY_TYPE,TAppr.CONNECTIVITY_DETAILS, " +
			"TAppr.DATABASE_TYPE_AT,TAppr.DATABASE_TYPE,TAppr.DATABASE_CONNECTIVITY_DETAILS," +
			"TAppr.SERVER_FOLDER_DETAILS," +
			"TAppr.SOURCE_SCRIPT_TYPE_AT, TAppr.SOURCE_SCRIPT_TYPE," +
			"TAppr.SOURCE_SERVER_SCRIPTS, TAppr.TARGET_SERVER_SCRIPTS, TAppr.ACQUISITION_READINESS_SCRIPTS, TAppr.FREQUENCY_PROCESS_AT," +
			"TAppr.FREQUENCY_PROCESS, To_Char(TAppr.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME," +
			"To_Char(TAppr.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME, TAppr.PROCESS_SEQUENCE," +
			"TAppr.ACCESS_PERMISSION, TAppr.ACQUISITION_READINESS_FLAG," +
			"TAppr.RECORDS_FETCHED_COUNT, " +
			"TAppr.ACQUISITION_STATUS_AT, ACQUISITION_STATUS," +
			"TAppr.INTEGRITY_SCRIPT_NAME, To_Char(TAppr.ALERT1_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT1_TIMESLOT, TAppr.ALERT1_EMAIL_IDS," +
			"TAppr.ALERT1_MOBILE_NO, To_Char(TAppr.ALERT2_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT2_TIMESLOT," +
			"TAppr.ALERT2_EMAIL_IDS, TAppr.ALERT2_MOBILE_NO," +
			"To_Char(TAppr.ALERT3_TIMESLOT , 'dd-MM-yyyy HH:mm:ss')ALERT3_TIMESLOT , TAppr.ALERT3_EMAIL_IDS, TAppr.ALERT3_MOBILE_NO, TAppr.ADF_SUCCESSFUL_EMAIL_IDS, TAppr.ADF_FAILED_EMAIL_IDS, To_Char(TAppr.AUTOAUTH_TIME, 'dd-MM-yyyy HH:mm:ss') AUTOAUTH_TIME," +
			"TAppr.TARGET_SCRIPT_TYPE_AT, TAppr.TARGET_SCRIPT_TYPE, TAppr.READINESS_SCRIPTS_TYPE_AT ,TAppr.READINESS_SCRIPTS_TYPE, TAppr.EOD_INITIATED_FLAG, TAppr.EXCEL_TEMPLATE_ID, "+
			"TAppr.FILE_PATTERN ,TAppr.ACQU_PROCESSCONTROL_STATUS_NT, TAppr.ACQU_PROCESSCONTROL_STATUS,"+
            "TAppr.MANDATORY_FLAG ,TAppr.MANDATORY_FLAG_AT,TAppr.AUTH_ID ,To_Char(TAppr.AUTH_TIME, 'dd-MM-yyyy HH:mm:ss')AUTH_TIME ,TAppr.NODE_REQUEST ,TAppr.NODE_OVERRIDE ,To_Char(TAppr.NODE_REQUEST_TIME, 'dd-MM-yyyy HH:mm:ss')NODE_REQUEST_TIME  ,"
            + "To_Char(TAppr.NODE_OVERRIDE_TIME, 'dd-MM-yyyy HH:mm:ss')NODE_OVERRIDE_TIME ,"+
            "TAppr.INTEGRITY_SCRIPT_TYPE_AT ,TAppr.INTEGRITY_SCRIPT_TYPE,"+
            "TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, " +
			"TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"To_Char(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.PREACTIVITY_SCRIPT_TYPE_AT, TAppr.PREACTIVITY_SCRIPT_TYPE, TAppr.PREACTIVITY_SCRIPTS ,TAppr.EXT_ITERATION_COUNT, TAppr.ADF_NUMBER, TAppr.SUB_ADF_NUMBER  " +
			" From ADF_PROCESS_CONTROL TAppr "+
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TAppr.TEMPLATE_NAME = ?");
		String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK,To_Char(TPend.BUSINESS_DATE, 'DD-MM-RRRR') BUSINESS_DATE , " +
			"TPend.TEMPLATE_NAME , " +
			"To_Char(TPend.NEXT_PROCESS_TIME, 'dd-MM-yyyy HH : mm') NEXT_PROCESS_TIME , TPend.ACQUISITION_PROCESS_TYPE_AT, " +
			"TPend.ACQUISITION_PROCESS_TYPE, TPend.CONNECTIVITY_TYPE_AT," +
			"TPend.CONNECTIVITY_TYPE,TPend.CONNECTIVITY_DETAILS, " +
			"TPend.DATABASE_TYPE_AT,TPend.DATABASE_TYPE,TPend.DATABASE_CONNECTIVITY_DETAILS," +
			"TPend.SERVER_FOLDER_DETAILS," +
			"TPend.SOURCE_SCRIPT_TYPE_AT, TPend.SOURCE_SCRIPT_TYPE," +
			"TPend.SOURCE_SERVER_SCRIPTS, TPend.TARGET_SERVER_SCRIPTS, TPend.ACQUISITION_READINESS_SCRIPTS, TPend.FREQUENCY_PROCESS_AT," +
			"TPend.FREQUENCY_PROCESS, To_Char(TPend.START_TIME, 'dd-MM-yyyy HH : mm') START_TIME," +
			"To_Char(TPend.END_TIME, 'dd-MM-yyyy HH : mm') END_TIME, TPend.PROCESS_SEQUENCE," +
			"TPend.ACCESS_PERMISSION, TPend.ACQUISITION_READINESS_FLAG," +
			"TPend.RECORDS_FETCHED_COUNT, " +
			"TPend.ACQUISITION_STATUS_AT, ACQUISITION_STATUS," +
			"TPend.INTEGRITY_SCRIPT_NAME, To_Char(TPend.ALERT1_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT1_TIMESLOT, TPend.ALERT1_EMAIL_IDS," +
			"TPend.ALERT1_MOBILE_NO, To_Char(TPend.ALERT2_TIMESLOT, 'dd-MM-yyyy HH:mm:ss') ALERT2_TIMESLOT," +
			"TPend.ALERT2_EMAIL_IDS, TPend.ALERT2_MOBILE_NO," +
			"To_Char(TPend.ALERT3_TIMESLOT , 'dd-MM-yyyy HH:mm:ss')ALERT3_TIMESLOT , TPend.ALERT3_EMAIL_IDS, TPend.ALERT3_MOBILE_NO, TPend.ADF_SUCCESSFUL_EMAIL_IDS, TPend.ADF_FAILED_EMAIL_IDS, To_Char(TPend.AUTOAUTH_TIME, 'dd-MM-yyyy HH:mm:ss') AUTOAUTH_TIME," +
			"TPend.TARGET_SCRIPT_TYPE_AT, TPend.TARGET_SCRIPT_TYPE, TPend.READINESS_SCRIPTS_TYPE_AT ,TPend.READINESS_SCRIPTS_TYPE, TPend.EOD_INITIATED_FLAG, TPend.EXCEL_TEMPLATE_ID, "+
			"TPend.FILE_PATTERN ,"+
            "TPend.MANDATORY_FLAG ,Tpend.MANDATORY_FLAG_AT,TPend.AUTH_ID ,To_Char(TPend.AUTH_TIME, 'dd-MM-yyyy HH:mm:ss')AUTH_TIME  ,TPend.NODE_REQUEST ,TPend.NODE_OVERRIDE ,To_Char(TPend.NODE_REQUEST_TIME, 'dd-MM-yyyy HH:mm:ss')NODE_REQUEST_TIME ,"
            + "To_Char(TPend.NODE_OVERRIDE_TIME, 'dd-MM-yyyy HH:mm:ss')NODE_OVERRIDE_TIME  ,"+
            "TPend.ACQU_PROCESSCONTROL_STATUS_NT, TPend.ACQU_PROCESSCONTROL_STATUS,"+
			"TPend.TARGET_SCRIPT_TYPE_AT, TPend.TARGET_SCRIPT_TYPE, TPend.READINESS_SCRIPTS_TYPE_AT ,TPend.READINESS_SCRIPTS_TYPE, TPend.EOD_INITIATED_FLAG, TPend.EXCEL_TEMPLATE_ID, "+
			"TPend.INTEGRITY_SCRIPT_TYPE_AT ,TPend.INTEGRITY_SCRIPT_TYPE,"+
			"TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, " +
			"TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, To_Char(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"To_Char(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.PREACTIVITY_SCRIPT_TYPE_AT, TPend.PREACTIVITY_SCRIPT_TYPE, TPend.PREACTIVITY_SCRIPTS ,TPend.EXT_ITERATION_COUNT, TPend.ADF_NUMBER, TPend.SUB_ADF_NUMBER  " +
			" From ADF_PROCESS_CONTROL_PEND TPend " + 
			"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TPend.TEMPLATE_NAME = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(LeBookVal.toUpperCase());	//[LE_BOOK]
		objParams[2] = new String(dObj.getBusinessdate());	//[BUSINESS_DATE]
		objParams[3] = new String(dObj.getTemplatename());	//[TEMPLATE_NAME]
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
	protected List<DataAcqProcessContVb> selectApprovedRecord(DataAcqProcessContVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<DataAcqProcessContVb> doSelectPendingRecord(DataAcqProcessContVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(DataAcqProcessContVb records){return records.getAcquprocontstatus();}
	@Override
	protected void setStatus(DataAcqProcessContVb vObject,int status){vObject.setAcquprocontstatus(status);}
	@Override
	protected int doInsertionAppr(DataAcqProcessContVb vObject){
		PreparedStatement ps= null;
		if(vObject.getAdfsuccessfulemailids()==null){
			vObject.setAdfsuccessfulemailids("");
		}
		if(vObject.getAlert1mobileno()==null){
			vObject.setAlert1mobileno("");
		}
		if(vObject.getAlert2emailids()==null){
			vObject.setAlert2emailids("");
		}
		if(vObject.getAlert2mobileno()==null){
			vObject.setAlert2mobileno("");
		}
		if(vObject.getAlert3emailids()==null){
			vObject.setAlert3emailids("");
		}
		if(vObject.getAlert3mobileno()==null){
			vObject.setAlert3mobileno("");
		}
		if(vObject.getAlert3timeslot()==null){
			vObject.setAlert3timeslot("");
		}
		if(vObject.getDatabaseconnectivitydetails()==null){
			vObject.setDatabaseconnectivitydetails("");
		}
		if(vObject.getIntegrityscriptname()==null){
			vObject.setIntegrityscriptname("");
		}
		if(vObject.getSourceserverscripts()==null){
			vObject.setSourceserverscripts("");
		}
		String LeBookVal = removeDescLeBook(vObject.getLebook());
		Date date = new Date();
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy hh:mm");
		String AdfStartDay="";
		if(ValidationUtil.isValid(vObject.getStarttime())){
			  AdfStartDay=ActualTimeDateModifier(vObject.getAdfStartDay(),vObject.getStarttime());
		}else{
			 AdfStartDay=dateFormat.format(date);
		}
		String AdfEndDay="";
		if(ValidationUtil.isValid(vObject.getEndtime())){
			AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		}else{
			AdfEndDay=dateFormat.format(date);
		}
		String AdfNextDay="";
		if(ValidationUtil.isValid(vObject.getNextprocesstime())){
			AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		}else{
			AdfNextDay=dateFormat.format(date);
		}
		//String AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		//String AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		
		String AuthId = "";
		if(!ValidationUtil.isValid(vObject.getAuthId()) && vObject.getAuthId() == 0){
			AuthId="";
		}else{
			AuthId = ""+vObject.getAuthId();
		}
		int result = 0;
		try{
			
		String query = "Insert Into ADF_PROCESS_CONTROL  (COUNTRY , LE_BOOK  ,BUSINESS_DATE ,TEMPLATE_NAME, NEXT_PROCESS_TIME ,ACQUISITION_PROCESS_TYPE_AT ,ACQUISITION_PROCESS_TYPE, " +      
			  "CONNECTIVITY_TYPE_AT ,CONNECTIVITY_TYPE, CONNECTIVITY_DETAILS,DATABASE_TYPE_AT,DATABASE_TYPE, DATABASE_CONNECTIVITY_DETAILS,  " +
			  "SERVER_FOLDER_DETAILS ,SOURCE_SCRIPT_TYPE_AT,SOURCE_SCRIPT_TYPE, FREQUENCY_PROCESS_AT , FREQUENCY_PROCESS , START_TIME, " +                    
			  "END_TIME,PROCESS_SEQUENCE , ACCESS_PERMISSION,  ACQUISITION_READINESS_FLAG, RECORDS_FETCHED_COUNT,ACQUISITION_STATUS_AT, " +         
			  "ACQUISITION_STATUS,ALERT1_TIMESLOT , ALERT1_EMAIL_IDS , ALERT1_MOBILE_NO , ALERT2_TIMESLOT , ALERT2_EMAIL_IDS ,ALERT2_MOBILE_NO, " +
			  "ALERT3_TIMESLOT, ALERT3_EMAIL_IDS,ALERT3_MOBILE_NO ,ADF_SUCCESSFUL_EMAIL_IDS,  ADF_FAILED_EMAIL_IDS,AUTOAUTH_TIME,TARGET_SCRIPT_TYPE_AT, " +         
			  "TARGET_SCRIPT_TYPE ,READINESS_SCRIPTS_TYPE_AT, READINESS_SCRIPTS_TYPE ,EOD_INITIATED_FLAG , EXCEL_TEMPLATE_ID,FILE_PATTERN , " +               
			  "ACQU_PROCESSCONTROL_STATUS_NT,  ACQU_PROCESSCONTROL_STATUS ,PREACTIVITY_SCRIPT_TYPE_AT, PREACTIVITY_SCRIPT_TYPE, INTEGRITY_SCRIPT_TYPE_AT, " +      
			  "INTEGRITY_SCRIPT_TYPE, RECORD_INDICATOR_NT ,RECORD_INDICATOR , MAKER ,  VERIFIER, INTERNAL_STATUS,DATE_LAST_MODIFIED , DATE_CREATION , " +                
			  "MANDATORY_FLAG ,MANDATORY_FLAG_AT,  AUTH_ID  , AUTH_TIME,NODE_REQUEST,NODE_OVERRIDE,NODE_REQUEST_TIME , NODE_OVERRIDE_TIME  ,EXT_ITERATION_COUNT, EXCEL_FILE_PATTERN," +           
			 "DATE_LAST_EXTRACTION,  DEBUG_MODE, ALERT1_SEND_FLAG, ALERT2_SEND_FLAG, ALERT3_SEND_FLAG ,ADF_FAILED_EMAIL_FLAG  ,ADF_SUCCESSFUL_EMAIL_FLAG, ADF_NUMBER, SUB_ADF_NUMBER,  " +          
			 "SOURCE_SERVER_SCRIPTS, TARGET_SERVER_SCRIPTS,ACQUISITION_READINESS_SCRIPTS, PREACTIVITY_SCRIPTS,INTEGRITY_SCRIPT_NAME ) " +
				"	Values (?, ?, To_Date(?, 'DD-MM-YYYY '),  ?, To_Date(?, 'dd-MM-yyyy HH : mm'), ?, ?, ?, ?, '"+vObject.getConnectivitydetails().replaceAll("'", "''")+"', ?, ?, " +
				"	'"+vObject.getDatabaseconnectivitydetails().replaceAll("'", "''")+"', ?, ?, ?, " +
				"	 ?, ?, To_Date(?, 'dd-MM-yyyy HH : mm'), To_Date(?, 'dd-MM-yyyy HH : mm'), ?, ?, ?, ?, ?, ?, " +
				"	To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert1emailids()+"', ?, To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert2emailids()+"', ?, " +
				"	To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert3emailids()+"', ?, '"+vObject.getAdfsuccessfulemailids()+"', " +
				"	'"+vObject.getAdffailedemailids()+"', To_Date(?, 'DD-MM-YYYY HH24:MI:SS'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, SysDate ,"+
				" ? ,?, ?,To_Date(?, 'DD/MM/YYYY HH24:MI:SS') ,?,?,SysDate ,SysDate, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?)";
				Object[] args = {vObject.getCountry(), LeBookVal, vObject.getBusinessdate(), vObject.getTemplatename(),  AdfNextDay, 
						vObject.getAcquisitionprocesstypeat(), vObject.getAcquisitionprocesstype(), vObject.getConnectivitytypeat(), vObject.getConnectivitytype(), 
						vObject.getDatabasetypeat(), vObject.getDatabasetype(), vObject.getServerfolderdetails(), vObject.getSourcescripttypeat(), 
						vObject.getSourcescripttype(), vObject.getFrequencyprocessat(), vObject.getFrequencyprocess(), AdfStartDay, AdfEndDay, 
						vObject.getProcesssequence(), vObject.getAccesspermision(), vObject.getAcquisitionreadinessflag(), vObject.getRecordsfetchedcount(), 
						vObject.getAcquisitionstatusat(), vObject.getAcquisitionstatus(),  vObject.getAlert1timeslot(), 
						vObject.getAlert1mobileno(), vObject.getAlert2timeslot(), vObject.getAlert2mobileno(), vObject.getAlert3timeslot(), 
						vObject.getAlert3mobileno(),
						vObject.getAutoauthtime(), vObject.getTargetScriptTypeAt(), vObject.getTargetScriptType(), vObject.getReadinessScriptsTypeAt(), 
						vObject.getReadinessScriptsType(), vObject.getEodInitiatedFlag(),  vObject.getExcelTemplateId(), 
						vObject.getFilePattern(), vObject.getAcquprocontstatusnt(), vObject.getAcquprocontstatus(), vObject.getPreactivityScriptTypeAt(), 
						vObject.getPreactivityScriptType(), vObject.getIntergrityScriptsTypeAt(),vObject.getIntergrityScriptsType(), 
						vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
						vObject.getInternalStatus(), 
						vObject.getMandatoryFlag(),vObject.getMandatoryFlagAt(),AuthId,vObject.getAuthTime(),vObject.getNodeRequest(),vObject.getNodeOverride(),vObject.getExtIterationCount(),
						vObject.getExcelFilePattern(),vObject.getDateLastExtraction(),vObject.getDebugMode(),vObject.getAlert1SendFlag(),
						vObject.getAlert2SendFlag(),vObject.getAlert3SendFlag(),vObject.getAdfFailedEmailFalg()
						,vObject.getAdfSuccessfulEmailFlag(),vObject.getAdfNumber(),vObject.getSubAdfNumber()};
				ps= getConnection().prepareStatement(query);
				for(int i=1;i<=args.length;i++){
					ps.setObject(i,args[i-1]);	
				}
				String sourceServerScript = vObject.getSourceserverscripts();
				try{
					if(sourceServerScript.equalsIgnoreCase(null))
						sourceServerScript="";
				}catch(Exception e){
					sourceServerScript="";
				}
				Reader reader = new StringReader(sourceServerScript);
				ps.setCharacterStream(args.length+1, reader, sourceServerScript.length());
				String targetServerScript = vObject.getTargetserverscripts();
				try{
					if(targetServerScript.equalsIgnoreCase(null))
						targetServerScript="";
				}catch(Exception e){
					targetServerScript="";			
				}
				reader = new StringReader(targetServerScript);
				ps.setCharacterStream(args.length+2, reader, targetServerScript.length());
				String acquisitionReadinessScripts = vObject.getAcquisitionreadinessscripts();
				try{
					if(acquisitionReadinessScripts.equalsIgnoreCase(null))
						acquisitionReadinessScripts="";
				}catch(Exception e){
					acquisitionReadinessScripts="";			
				}
				reader = new StringReader(acquisitionReadinessScripts);
				ps.setCharacterStream(args.length+3, reader, acquisitionReadinessScripts.length());
				String preactivityScripts = vObject.getPreactivityScript();
				try{
					if(preactivityScripts.equalsIgnoreCase(null))
						preactivityScripts="";
				}catch(Exception e){
					preactivityScripts="";			
				}
				reader = new StringReader(preactivityScripts);
				ps.setCharacterStream(args.length+4, reader, preactivityScripts.length());
				String integrityscriptname = vObject.getIntegrityscriptname();
				try{
					if(integrityscriptname.equalsIgnoreCase(null))
						integrityscriptname="";
				}catch(Exception e){
					integrityscriptname="";			
				}
				reader = new StringReader(integrityscriptname);
				ps.setCharacterStream(args.length+5, reader, integrityscriptname.length());
				result = ps.executeUpdate();
			}catch (Exception e) {
				System.out.println(e.getMessage());
				strErrorDesc = e.getMessage();
				logger.error("Update Error : "+e.getMessage());
			}finally{
				if (ps != null) {
					try {
						ps.close();
						ps=null;
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			return result;
	}
	@Override
	protected int doInsertionPend(DataAcqProcessContVb vObject){
		PreparedStatement ps= null;
		if(vObject.getAdfsuccessfulemailids()==null){
			vObject.setAdfsuccessfulemailids("");
		}
		if(vObject.getAlert1mobileno()==null){
			vObject.setAlert1mobileno("");
		}
		if(vObject.getAlert2emailids()==null){
			vObject.setAlert2emailids("");
		}
		if(vObject.getAlert2mobileno()==null){
			vObject.setAlert2mobileno("");
		}
		if(vObject.getAlert3emailids()==null){
			vObject.setAlert3emailids("");
		}
		if(vObject.getAlert3mobileno()==null){
			vObject.setAlert3mobileno("");
		}
		if(vObject.getAlert3timeslot()==null){
			vObject.setAlert3timeslot("");
		}
		if(vObject.getDatabaseconnectivitydetails()==null){
			vObject.setDatabaseconnectivitydetails("");
		}
		if(vObject.getIntegrityscriptname()==null){
			vObject.setIntegrityscriptname("");
		}
		if(vObject.getSourceserverscripts()==null){
			vObject.setSourceserverscripts("");
		}
		String LeBookVal = removeDescLeBook(vObject.getLebook());
		Date date = new Date();
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy hh:mm");
		String AdfStartDay="";
		if(ValidationUtil.isValid(vObject.getStarttime())){
			  AdfStartDay=ActualTimeDateModifier(vObject.getAdfStartDay(),vObject.getStarttime());
		}else{
			 AdfStartDay=dateFormat.format(date);
		}
		String AdfEndDay="";
		if(ValidationUtil.isValid(vObject.getEndtime())){
			AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		}else{
			AdfEndDay=dateFormat.format(date);
		}
		String AdfNextDay="";
		if(ValidationUtil.isValid(vObject.getNextprocesstime())){
			AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		}else{
			AdfNextDay=dateFormat.format(date);
		}
		//String AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		//String AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		
		String AuthId = "";
		if(!ValidationUtil.isValid(vObject.getAuthId()) && vObject.getAuthId() == 0){
			AuthId="";
		}else{
			AuthId = ""+vObject.getAuthId();
		}
		int result = 0;
		try{
			
		String query = "Insert Into ADF_PROCESS_CONTROL_PEND (COUNTRY , LE_BOOK  ,BUSINESS_DATE ,TEMPLATE_NAME, NEXT_PROCESS_TIME ,ACQUISITION_PROCESS_TYPE_AT ,ACQUISITION_PROCESS_TYPE, " +      
			  "CONNECTIVITY_TYPE_AT ,CONNECTIVITY_TYPE, CONNECTIVITY_DETAILS,DATABASE_TYPE_AT,DATABASE_TYPE, DATABASE_CONNECTIVITY_DETAILS,  " +
			  "SERVER_FOLDER_DETAILS ,SOURCE_SCRIPT_TYPE_AT,SOURCE_SCRIPT_TYPE, FREQUENCY_PROCESS_AT , FREQUENCY_PROCESS , START_TIME, " +                    
			  "END_TIME,PROCESS_SEQUENCE , ACCESS_PERMISSION,  ACQUISITION_READINESS_FLAG, RECORDS_FETCHED_COUNT,ACQUISITION_STATUS_AT, " +         
			  "ACQUISITION_STATUS,ALERT1_TIMESLOT , ALERT1_EMAIL_IDS , ALERT1_MOBILE_NO , ALERT2_TIMESLOT , ALERT2_EMAIL_IDS ,ALERT2_MOBILE_NO, " +
			  "ALERT3_TIMESLOT, ALERT3_EMAIL_IDS,ALERT3_MOBILE_NO ,ADF_SUCCESSFUL_EMAIL_IDS,  ADF_FAILED_EMAIL_IDS,AUTOAUTH_TIME,TARGET_SCRIPT_TYPE_AT, " +         
			  "TARGET_SCRIPT_TYPE ,READINESS_SCRIPTS_TYPE_AT, READINESS_SCRIPTS_TYPE ,EOD_INITIATED_FLAG , EXCEL_TEMPLATE_ID,FILE_PATTERN , " +               
			  "ACQU_PROCESSCONTROL_STATUS_NT,  ACQU_PROCESSCONTROL_STATUS ,PREACTIVITY_SCRIPT_TYPE_AT, PREACTIVITY_SCRIPT_TYPE, INTEGRITY_SCRIPT_TYPE_AT, " +      
			  "INTEGRITY_SCRIPT_TYPE, RECORD_INDICATOR_NT ,RECORD_INDICATOR , MAKER ,  VERIFIER, INTERNAL_STATUS,DATE_LAST_MODIFIED , DATE_CREATION , " +                
			  "MANDATORY_FLAG , MANDATORY_FLAG_AT, AUTH_ID  , AUTH_TIME,NODE_REQUEST,NODE_OVERRIDE,NODE_REQUEST_TIME , NODE_OVERRIDE_TIME  ,EXT_ITERATION_COUNT, EXCEL_FILE_PATTERN," +           
			 "DATE_LAST_EXTRACTION,  DEBUG_MODE, ALERT1_SEND_FLAG, ALERT2_SEND_FLAG, ALERT3_SEND_FLAG ,ADF_FAILED_EMAIL_FLAG  ,ADF_SUCCESSFUL_EMAIL_FLAG, ADF_NUMBER, SUB_ADF_NUMBER,  " +          
			 "SOURCE_SERVER_SCRIPTS, TARGET_SERVER_SCRIPTS,ACQUISITION_READINESS_SCRIPTS, PREACTIVITY_SCRIPTS,INTEGRITY_SCRIPT_NAME ) " +
				"	Values (?, ?, To_Date(?, 'DD-MM-YYYY '),  ?, To_Date(?, 'dd-MM-yyyy HH : mm'), ?, ?, ?, ?, '"+vObject.getConnectivitydetails().replaceAll("'", "''")+"', ?, ?, " +
				"	'"+vObject.getDatabaseconnectivitydetails().replaceAll("'", "''")+"', ?, ?, ?, " +
				"	 ?, ?, To_Date(?, 'dd-MM-yyyy HH : mm'), To_Date(?, 'dd-MM-yyyy HH : mm'), ?, ?, ?, ?, ?, ?, " +
				"	To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert1emailids()+"', ?, To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert2emailids()+"', ?, " +
				"	To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert3emailids()+"', ?, '"+vObject.getAdfsuccessfulemailids()+"', " +
				"	'"+vObject.getAdffailedemailids()+"', To_Date(?, 'DD-MM-YYYY HH24:MI:SS'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, SysDate ,"+
				" ? ,? , ?,To_Date(?, 'DD/MM/YYYY HH24:MI:SS') ,?,?,SysDate ,SysDate, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?, ?, ?, ?, ?)";
				Object[] args = {vObject.getCountry(), LeBookVal, vObject.getBusinessdate(), vObject.getTemplatename(),  AdfNextDay, 
						vObject.getAcquisitionprocesstypeat(), vObject.getAcquisitionprocesstype(), vObject.getConnectivitytypeat(), vObject.getConnectivitytype(), 
						vObject.getDatabasetypeat(), vObject.getDatabasetype(), vObject.getServerfolderdetails(), vObject.getSourcescripttypeat(), 
						vObject.getSourcescripttype(), vObject.getFrequencyprocessat(), vObject.getFrequencyprocess(), AdfStartDay, AdfEndDay, 
						vObject.getProcesssequence(), vObject.getAccesspermision(), vObject.getAcquisitionreadinessflag(), vObject.getRecordsfetchedcount(), 
						vObject.getAcquisitionstatusat(), vObject.getAcquisitionstatus(),  vObject.getAlert1timeslot(), 
						vObject.getAlert1mobileno(), vObject.getAlert2timeslot(), vObject.getAlert2mobileno(), vObject.getAlert3timeslot(), 
						vObject.getAlert3mobileno(),
						vObject.getAutoauthtime(), vObject.getTargetScriptTypeAt(), vObject.getTargetScriptType(), vObject.getReadinessScriptsTypeAt(), 
						vObject.getReadinessScriptsType(), vObject.getEodInitiatedFlag(),  vObject.getExcelTemplateId(), 
						vObject.getFilePattern(), vObject.getAcquprocontstatusnt(), vObject.getAcquprocontstatus(), vObject.getPreactivityScriptTypeAt(), 
						vObject.getPreactivityScriptType(), vObject.getIntergrityScriptsTypeAt(),vObject.getIntergrityScriptsType(), 
						vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
						vObject.getInternalStatus(), 
						vObject.getMandatoryFlag(),vObject.getMandatoryFlagAt(),AuthId,vObject.getAuthTime(),vObject.getNodeRequest(),vObject.getNodeOverride(),vObject.getExtIterationCount(),
						vObject.getExcelFilePattern(),vObject.getDateLastExtraction(),vObject.getDebugMode(),vObject.getAlert1SendFlag(),
						vObject.getAlert2SendFlag(),vObject.getAlert3SendFlag(),vObject.getAdfFailedEmailFalg()
						,vObject.getAdfSuccessfulEmailFlag(),vObject.getAdfNumber(),vObject.getSubAdfNumber()};
				ps= getConnection().prepareStatement(query);
				for(int i=1;i<=args.length;i++){
					ps.setObject(i,args[i-1]);	
				}
				String sourceServerScript = vObject.getSourceserverscripts();
				try{
					if(sourceServerScript.equalsIgnoreCase(null))
						sourceServerScript="";
				}catch(Exception e){
					sourceServerScript="";
				}
				Reader reader = new StringReader(sourceServerScript);
				ps.setCharacterStream(args.length+1, reader, sourceServerScript.length());
				String targetServerScript = vObject.getTargetserverscripts();
				try{
					if(targetServerScript.equalsIgnoreCase(null))
						targetServerScript="";
				}catch(Exception e){
					targetServerScript="";			
				}
				reader = new StringReader(targetServerScript);
				ps.setCharacterStream(args.length+2, reader, targetServerScript.length());
				String acquisitionReadinessScripts = vObject.getAcquisitionreadinessscripts();
				try{
					if(acquisitionReadinessScripts.equalsIgnoreCase(null))
						acquisitionReadinessScripts="";
				}catch(Exception e){
					acquisitionReadinessScripts="";			
				}
				reader = new StringReader(acquisitionReadinessScripts);
				ps.setCharacterStream(args.length+3, reader, acquisitionReadinessScripts.length());
				String preactivityScripts = vObject.getPreactivityScript();
				try{
					if(preactivityScripts.equalsIgnoreCase(null))
						preactivityScripts="";
				}catch(Exception e){
					preactivityScripts="";			
				}
				reader = new StringReader(preactivityScripts);
				ps.setCharacterStream(args.length+4, reader, preactivityScripts.length());
				String integrityscriptname = vObject.getIntegrityscriptname();
				try{
					if(integrityscriptname.equalsIgnoreCase(null))
						integrityscriptname="";
				}catch(Exception e){
					integrityscriptname="";			
				}
				reader = new StringReader(integrityscriptname);
				ps.setCharacterStream(args.length+5, reader, integrityscriptname.length());
				result = ps.executeUpdate();
			}catch (Exception e) {
				System.out.println(e.getMessage());
				strErrorDesc = e.getMessage();
				logger.error("Update Error : "+e.getMessage());
			}finally{
				if (ps != null) {
					try {
						ps.close();
						ps=null;
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			return result;
	}
	protected int doInsertionPendWithDc(DataAcqProcessContVb vObject){
		PreparedStatement ps= null;
		if(vObject.getAdfsuccessfulemailids()==null){
			vObject.setAdfsuccessfulemailids("");
		}
		if(vObject.getAlert1mobileno()==null){
			vObject.setAlert1mobileno("");
		}
		if(vObject.getAlert2emailids()==null){
			vObject.setAlert2emailids("");
		}
		if(vObject.getAlert2mobileno()==null){
			vObject.setAlert2mobileno("");
		}
		if(vObject.getAlert3emailids()==null){
			vObject.setAlert3emailids("");
		}
		if(vObject.getAlert3mobileno()==null){
			vObject.setAlert3mobileno("");
		}
		if(vObject.getAlert3timeslot()==null){
			vObject.setAlert3timeslot("");
		}
		if(vObject.getDatabaseconnectivitydetails()==null){
			vObject.setDatabaseconnectivitydetails("");
		}
		if(vObject.getIntegrityscriptname()==null){
			vObject.setIntegrityscriptname("");
		}
		if(vObject.getSourceserverscripts()==null){
			vObject.setSourceserverscripts("");
		}
		String LeBookVal = removeDescLeBook(vObject.getLebook());
		Date date = new Date();
		DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy hh:mm");
		String AdfStartDay="";
		if(ValidationUtil.isValid(vObject.getStarttime())){
			  AdfStartDay=ActualTimeDateModifier(vObject.getAdfStartDay(),vObject.getStarttime());
		}else{
			 AdfStartDay=dateFormat.format(date);
		}
		String AdfEndDay="";
		if(ValidationUtil.isValid(vObject.getEndtime())){
			AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		}else{
			AdfEndDay=dateFormat.format(date);
		}
		String AdfNextDay="";
		if(ValidationUtil.isValid(vObject.getNextprocesstime())){
			AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		}else{
			AdfNextDay=dateFormat.format(date);
		}
		//String AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		//String AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		
		String AuthId = "";
		if(!ValidationUtil.isValid(vObject.getAuthId()) && vObject.getAuthId() == 0){
			AuthId="";
		}else{
			AuthId = ""+vObject.getAuthId();
		}
		int result = 0;
		
		try{
		String query = "Insert Into ADF_PROCESS_CONTROL_PEND (COUNTRY , LE_BOOK  ,BUSINESS_DATE ,TEMPLATE_NAME, NEXT_PROCESS_TIME ,ACQUISITION_PROCESS_TYPE_AT ,ACQUISITION_PROCESS_TYPE, " +      
			  "CONNECTIVITY_TYPE_AT ,CONNECTIVITY_TYPE, CONNECTIVITY_DETAILS,DATABASE_TYPE_AT,DATABASE_TYPE, DATABASE_CONNECTIVITY_DETAILS,  " +
			  "SERVER_FOLDER_DETAILS ,SOURCE_SCRIPT_TYPE_AT,SOURCE_SCRIPT_TYPE, FREQUENCY_PROCESS_AT , FREQUENCY_PROCESS , START_TIME, " +                    
			  "END_TIME,PROCESS_SEQUENCE , ACCESS_PERMISSION,  ACQUISITION_READINESS_FLAG, RECORDS_FETCHED_COUNT,ACQUISITION_STATUS_AT, " +         
			  "ACQUISITION_STATUS,ALERT1_TIMESLOT , ALERT1_EMAIL_IDS , ALERT1_MOBILE_NO , ALERT2_TIMESLOT , ALERT2_EMAIL_IDS ,ALERT2_MOBILE_NO, " +
			  "ALERT3_TIMESLOT, ALERT3_EMAIL_IDS,ALERT3_MOBILE_NO ,ADF_SUCCESSFUL_EMAIL_IDS,  ADF_FAILED_EMAIL_IDS,AUTOAUTH_TIME,TARGET_SCRIPT_TYPE_AT, " +         
			  "TARGET_SCRIPT_TYPE ,READINESS_SCRIPTS_TYPE_AT, READINESS_SCRIPTS_TYPE ,EOD_INITIATED_FLAG , EXCEL_TEMPLATE_ID,FILE_PATTERN , " +               
			  "ACQU_PROCESSCONTROL_STATUS_NT,  ACQU_PROCESSCONTROL_STATUS ,PREACTIVITY_SCRIPT_TYPE_AT, PREACTIVITY_SCRIPT_TYPE, INTEGRITY_SCRIPT_TYPE_AT, " +      
			  "INTEGRITY_SCRIPT_TYPE, RECORD_INDICATOR_NT ,RECORD_INDICATOR , MAKER ,  VERIFIER, INTERNAL_STATUS,DATE_LAST_MODIFIED , DATE_CREATION , " +                
			  "MANDATORY_FLAG , MANDATORY_FLAG_AT, AUTH_ID  , AUTH_TIME,NODE_REQUEST,NODE_OVERRIDE,NODE_REQUEST_TIME , NODE_OVERRIDE_TIME  ,EXT_ITERATION_COUNT, EXCEL_FILE_PATTERN," +           
			 "DATE_LAST_EXTRACTION,  DEBUG_MODE, ALERT1_SEND_FLAG, ALERT2_SEND_FLAG, ALERT3_SEND_FLAG ,ADF_FAILED_EMAIL_FLAG  ,ADF_SUCCESSFUL_EMAIL_FLAG, ADF_NUMBER, SUB_ADF_NUMBER,  " +          
			 "SOURCE_SERVER_SCRIPTS, TARGET_SERVER_SCRIPTS,ACQUISITION_READINESS_SCRIPTS, PREACTIVITY_SCRIPTS,INTEGRITY_SCRIPT_NAME ) " +
				"	Values (?, ?, To_Date(?, 'DD-MM-YYYY '),  ?, To_Date(?, 'dd-MM-yyyy HH : mm'), ?, ?, ?, ?, '"+vObject.getConnectivitydetails().replaceAll("'", "''")+"', ?, ?, " +
				"	'"+vObject.getDatabaseconnectivitydetails().replaceAll("'", "''")+"', ?, ?, ?, " +
				"	 ?, ?, To_Date(?, 'dd-MM-yyyy HH : mm'), To_Date(?, 'dd-MM-yyyy HH : mm'), ?, ?, ?, ?, ?, ?, " +
				"	To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert1emailids()+"', ?, To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert2emailids()+"', ?, " +
				"	To_Date(?, 'dd-MM-yyyy HH:mm:ss'), '"+vObject.getAlert3emailids()+"', ?, '"+vObject.getAdfsuccessfulemailids()+"', " +
				"	'"+vObject.getAdffailedemailids()+"', To_Date(?, 'DD-MM-YYYY HH24:MI:SS'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, To_Date(?, 'DD/MM/YYYY HH24:MI:SS') ,"+
				" ? ,? , ?,To_Date(?, 'DD/MM/YYYY HH24:MI:SS') ,?,?,SysDate ,SysDate, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?,?, ?, ?, ?, ?)";
				Object[] args = {vObject.getCountry(), LeBookVal, vObject.getBusinessdate(), vObject.getTemplatename(),  AdfNextDay, 
						vObject.getAcquisitionprocesstypeat(), vObject.getAcquisitionprocesstype(), vObject.getConnectivitytypeat(), vObject.getConnectivitytype(), 
						vObject.getDatabasetypeat(), vObject.getDatabasetype(), vObject.getServerfolderdetails(), vObject.getSourcescripttypeat(), 
						vObject.getSourcescripttype(), vObject.getFrequencyprocessat(), vObject.getFrequencyprocess(), AdfStartDay, AdfEndDay, 
						vObject.getProcesssequence(), vObject.getAccesspermision(), vObject.getAcquisitionreadinessflag(), vObject.getRecordsfetchedcount(), 
						vObject.getAcquisitionstatusat(), vObject.getAcquisitionstatus(),  vObject.getAlert1timeslot(), 
						vObject.getAlert1mobileno(), vObject.getAlert2timeslot(), vObject.getAlert2mobileno(), vObject.getAlert3timeslot(), 
						vObject.getAlert3mobileno(),
						vObject.getAutoauthtime(), vObject.getTargetScriptTypeAt(), vObject.getTargetScriptType(), vObject.getReadinessScriptsTypeAt(), 
						vObject.getReadinessScriptsType(), vObject.getEodInitiatedFlag(),  vObject.getExcelTemplateId(), 
						vObject.getFilePattern(), vObject.getAcquprocontstatusnt(), vObject.getAcquprocontstatus(), vObject.getPreactivityScriptTypeAt(), 
						vObject.getPreactivityScriptType(), vObject.getIntergrityScriptsTypeAt(),vObject.getIntergrityScriptsType(), 
						vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
						vObject.getInternalStatus(), vObject.getDateCreation(),
						vObject.getMandatoryFlag(),vObject.getMandatoryFlagAt(),AuthId,vObject.getAuthTime(),vObject.getNodeRequest(),vObject.getNodeOverride(),vObject.getExtIterationCount(),
						vObject.getExcelFilePattern(),vObject.getDateLastExtraction(),vObject.getDebugMode(),vObject.getAlert1SendFlag(),
						vObject.getAlert2SendFlag(),vObject.getAlert3SendFlag(),vObject.getAdfFailedEmailFalg()
						,vObject.getAdfSuccessfulEmailFlag(),vObject.getAdfNumber(),vObject.getSubAdfNumber()};
				ps= getConnection().prepareStatement(query);
				for(int i=1;i<=args.length;i++){
					ps.setObject(i,args[i-1]);	
				}
				String sourceServerScript = vObject.getSourceserverscripts();
				try{
					if(sourceServerScript.equalsIgnoreCase(null))
						sourceServerScript="";
				}catch(Exception e){
					sourceServerScript="";
				}
				Reader reader = new StringReader(sourceServerScript);
				ps.setCharacterStream(args.length+1, reader, sourceServerScript.length());
				String targetServerScript = vObject.getTargetserverscripts();
				try{
					if(targetServerScript.equalsIgnoreCase(null))
						targetServerScript="";
				}catch(Exception e){
					targetServerScript="";			
				}
				reader = new StringReader(targetServerScript);
				ps.setCharacterStream(args.length+2, reader, targetServerScript.length());
				String acquisitionReadinessScripts = vObject.getAcquisitionreadinessscripts();
				try{
					if(acquisitionReadinessScripts.equalsIgnoreCase(null))
						acquisitionReadinessScripts="";
				}catch(Exception e){
					acquisitionReadinessScripts="";			
				}
				reader = new StringReader(acquisitionReadinessScripts);
				ps.setCharacterStream(args.length+3, reader, acquisitionReadinessScripts.length());
				String preactivityScripts = vObject.getPreactivityScript();
				try{
					if(preactivityScripts.equalsIgnoreCase(null))
						preactivityScripts="";
				}catch(Exception e){
					preactivityScripts="";			
				}
				reader = new StringReader(preactivityScripts);
				ps.setCharacterStream(args.length+4, reader, preactivityScripts.length());
				String integrityscriptname = vObject.getIntegrityscriptname();
				try{
					if(integrityscriptname.equalsIgnoreCase(null))
						integrityscriptname="";
				}catch(Exception e){
					integrityscriptname="";			
				}
				reader = new StringReader(integrityscriptname);
				ps.setCharacterStream(args.length+5, reader, integrityscriptname.length());
				result = ps.executeUpdate();
			}catch (Exception e) {
				System.out.println(e.getMessage());
				strErrorDesc = e.getMessage();
				logger.error("Update Error : "+e.getMessage());
			}finally{
				if (ps != null) {
					try {
						ps.close();
						ps=null;
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
			}
			return result;
	
	}
	@Override
	protected int doUpdateAppr(DataAcqProcessContVb vObject){
		PreparedStatement ps= null;
		if(vObject.getAdfsuccessfulemailids()==null){
			vObject.setAdfsuccessfulemailids("");
		}
		if(vObject.getAlert1mobileno()==null){
			vObject.setAlert1mobileno("");
		}
		if(vObject.getAlert2emailids()==null){
			vObject.setAlert2emailids("");
		}
		if(vObject.getAlert2mobileno()==null){
			vObject.setAlert2mobileno("");
		}
		if(vObject.getAlert3emailids()==null){
			vObject.setAlert3emailids("");
		}
		if(vObject.getAlert3mobileno()==null){
			vObject.setAlert3mobileno("");
		}
		if(vObject.getAlert3timeslot()==null){
			vObject.setAlert3timeslot("");
		}
		if(vObject.getDatabaseconnectivitydetails()==null){
			vObject.setDatabaseconnectivitydetails("");
		}
		if(vObject.getIntegrityscriptname()==null){
			vObject.setIntegrityscriptname("");
		}
		if(vObject.getSourceserverscripts()==null){
			vObject.setSourceserverscripts("");
		}
		String AdfStartDay=ActualTimeDateModifier(vObject.getAdfStartDay(),vObject.getStarttime());
		String AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		String AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		
		
		String AuthId = "";
		if(!ValidationUtil.isValid(vObject.getAuthId()) && vObject.getAuthId() == 0){
			AuthId="";
		}else{
			AuthId = ""+vObject.getAuthId();
		}
		String LeBookVal = removeDescLeBook(vObject.getLebook());
		String query = "Update ADF_PROCESS_CONTROL Set " +
				"NEXT_PROCESS_TIME= To_Date(?, 'dd-MM-yyyy HH : mm'), ACQUISITION_PROCESS_TYPE_AT= ?, ACQUISITION_PROCESS_TYPE= ?, CONNECTIVITY_TYPE_AT= ?," +
				"CONNECTIVITY_TYPE= ?, CONNECTIVITY_DETAILS= ?, DATABASE_TYPE_AT= ? , DATABASE_TYPE= ?, DATABASE_CONNECTIVITY_DETAILS= ?," +
				"SERVER_FOLDER_DETAILS= ?, SOURCE_SCRIPT_TYPE_AT= ?, SOURCE_SCRIPT_TYPE= ?, " +
				" FREQUENCY_PROCESS_AT= ?, FREQUENCY_PROCESS= ?,  START_TIME= To_Date(?, 'dd-MM-yyyy HH : mm')," +
				"END_TIME= To_Date(?, 'dd-MM-yyyy HH : mm'), PROCESS_SEQUENCE= ?, ACCESS_PERMISSION= ?, ACQUISITION_READINESS_FLAG= ?," +
				"RECORDS_FETCHED_COUNT= ?, ACQUISITION_STATUS_AT= ?, ACQUISITION_STATUS= ?, " +
				"ALERT1_TIMESLOT=To_Date(?, 'dd-MM-yyyy HH:mm:ss'), ALERT1_EMAIL_IDS= ?, ALERT1_MOBILE_NO= ?, ALERT2_TIMESLOT= To_Date(?, 'dd-MM-yyyy HH:mm:ss'), ALERT2_EMAIL_IDS= ?, ALERT2_MOBILE_NO= ?," +
				"ALERT3_TIMESLOT= To_Date(?, 'dd-MM-yyyy HH:mm:ss'), ALERT3_EMAIL_IDS= ?, ALERT3_MOBILE_NO= ?, ADF_SUCCESSFUL_EMAIL_IDS= ?," +
				"ADF_FAILED_EMAIL_IDS= ?, AUTOAUTH_TIME = To_Date(?, 'DD-MM-YYYY HH24:MI:SS'),"+
				"TARGET_SCRIPT_TYPE_AT= ?,TARGET_SCRIPT_TYPE= ?, READINESS_SCRIPTS_TYPE_AT = ?,READINESS_SCRIPTS_TYPE= ?, EOD_INITIATED_FLAG= ?, EXCEL_TEMPLATE_ID= ?, "+
				"FILE_PATTERN= ?,MANDATORY_FLAG= ?, MANDATORY_FLAG_AT =?, AUTH_ID=?,AUTH_TIME= To_Date(?, 'DD-MM-YYYY HH24:MI:SS'),NODE_REQUEST= ?,NODE_OVERRIDE= ?,NODE_REQUEST_TIME= To_Date(?, 'DD-MM-YYYY HH24:MI:SS')," +
				"NODE_OVERRIDE_TIME= To_Date(?, 'DD-MM-YYYY HH24:MI:SS') ,ACQU_PROCESSCONTROL_STATUS_NT= ?, ACQU_PROCESSCONTROL_STATUS= ? ,PREACTIVITY_SCRIPT_TYPE_AT=? , PREACTIVITY_SCRIPT_TYPE=?,  " +
				"INTEGRITY_SCRIPT_TYPE_AT= ? ,INTEGRITY_SCRIPT_TYPE= ?,"+
				"RECORD_INDICATOR_NT= ?, RECORD_INDICATOR= ?," +
				"MAKER= ?, VERIFIER= ?, INTERNAL_STATUS= ?, DATE_LAST_MODIFIED = SysDate, DATE_CREATION= To_Date(?, 'DD-MM-YYYY HH24:MI:SS') ,EXT_ITERATION_COUNT=?, ADF_NUMBER = ? , SUB_ADF_NUMBER = ?  " +
				"Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TEMPLATE_NAME=?";
		Object[] args = {
				AdfNextDay,vObject.getAcquisitionprocesstypeat(),vObject.getAcquisitionprocesstype(),vObject.getConnectivitytypeat(),
				vObject.getConnectivitytype(),vObject.getConnectivitydetails(),vObject.getDatabasetypeat(),vObject.getDatabasetype(),
				vObject.getDatabaseconnectivitydetails(),vObject.getServerfolderdetails(),
				vObject.getSourcescripttypeat(),vObject.getSourcescripttype(),
				vObject.getFrequencyprocessat(),vObject.getFrequencyprocess(),AdfStartDay ,
				AdfEndDay,vObject.getProcesssequence(),vObject.getAccesspermision(),vObject.getAcquisitionreadinessflag(),
				vObject.getRecordsfetchedcount(),vObject.getAcquisitionstatusat(),vObject.getAcquisitionstatus(),
				vObject.getAlert1timeslot(),vObject.getAlert1emailids(),vObject.getAlert1mobileno(),vObject.getAlert2timeslot(),vObject.getAlert2emailids(),vObject.getAlert2mobileno(),
				vObject.getAlert3timeslot(),vObject.getAlert3emailids(),vObject.getAlert3mobileno(),vObject.getAdfsuccessfulemailids(),
				vObject.getAdffailedemailids(),vObject.getAutoauthtime(),
				vObject.getTargetScriptTypeAt(),vObject.getTargetScriptType(),vObject.getReadinessScriptsTypeAt(),vObject.getReadinessScriptsType(),
				vObject.getEodInitiatedFlag(),vObject.getExcelTemplateId(),vObject.getFilePattern(),
				 vObject.getMandatoryFlag(),vObject.getMandatoryFlagAt(),AuthId,vObject.getAuthTime(),vObject.getNodeRequest(),
				vObject.getNodeOverride(),vObject.getNodeRequestTime(),vObject.getNodeOverrideTime(),
				vObject.getAcquprocontstatusnt(),vObject.getAcquprocontstatus(),vObject.getPreactivityScriptTypeAt(),vObject.getPreactivityScriptType(),
				vObject.getIntergrityScriptsTypeAt(),vObject.getIntergrityScriptsType(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getDateCreation(),vObject.getExtIterationCount(),vObject.getAdfNumber(),vObject.getSubAdfNumber(),
				vObject.getCountry(),LeBookVal,vObject.getBusinessdate(), vObject.getTemplatename()};
		 int result = getJdbcTemplate().update(query,args);
		 try {
			 if(result == Constants.SUCCESSFUL_OPERATION){
					query = "UPDATE ADF_PROCESS_CONTROL SET SOURCE_SERVER_SCRIPTS =?, TARGET_SERVER_SCRIPTS = ?, ACQUISITION_READINESS_SCRIPTS = ?, PREACTIVITY_SCRIPTS = ?, INTEGRITY_SCRIPT_NAME = ? "
						+ " where COUNTRY = ? AND LE_BOOK = ? AND TEMPLATE_NAME = ? AND BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY')";
				ps= getConnection().prepareStatement(query);
				String sourceServerScript = vObject.getSourceserverscripts();
				try{
					if(sourceServerScript.equalsIgnoreCase(null))
						sourceServerScript="";
				}catch(Exception e){
					sourceServerScript="";
				}
				Reader reader = new StringReader(sourceServerScript);
				ps.setCharacterStream(1, reader, sourceServerScript.length());
				String targetServerScript = vObject.getTargetserverscripts();
				try{
					if(targetServerScript.equalsIgnoreCase(null))
						targetServerScript="";
				}catch(Exception e){
					targetServerScript="";			
				}
				reader = new StringReader(targetServerScript);
				ps.setCharacterStream(2, reader, targetServerScript.length());
				String acquisitionReadinessScripts = vObject.getAcquisitionreadinessscripts();
				try{
					if(acquisitionReadinessScripts.equalsIgnoreCase(null))
						acquisitionReadinessScripts="";
				}catch(Exception e){
					acquisitionReadinessScripts="";			
				}
				reader = new StringReader(acquisitionReadinessScripts);
				ps.setCharacterStream(3, reader, acquisitionReadinessScripts.length());
				String preactivityScripts = vObject.getPreactivityScript();
				try{
					if(preactivityScripts.equalsIgnoreCase(null))
						preactivityScripts="";
				}catch(Exception e){
					preactivityScripts="";			
				}
				reader = new StringReader(preactivityScripts);
				ps.setCharacterStream(4, reader, preactivityScripts.length());
				String integrityscriptname = vObject.getIntegrityscriptname();
				try{
					if(integrityscriptname.equalsIgnoreCase(null))
						integrityscriptname="";
				}catch(Exception e){
					integrityscriptname="";			
				}
				reader = new StringReader(integrityscriptname);
				ps.setCharacterStream(5, reader, integrityscriptname.length());
				ps.setString(6, vObject.getCountry());
				ps.setString(7, LeBookVal);
				ps.setString(8, vObject.getTemplatename());
				ps.setString(9, vObject.getBusinessdate());
				result = ps.executeUpdate();
			}
	 }catch (Exception e) {
		System.out.println(e.getMessage());
		strErrorDesc = e.getMessage();
		logger.error("Update Error : "+e.getMessage());
	 }finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	 return result;
	 }
	@Override
	protected int doUpdatePend(DataAcqProcessContVb vObject){
		PreparedStatement ps= null;
		if(vObject.getAdfsuccessfulemailids()==null){
			vObject.setAdfsuccessfulemailids("");
		}
		if(vObject.getAlert1mobileno()==null){
			vObject.setAlert1mobileno("");
		}
		if(vObject.getAlert2emailids()==null){
			vObject.setAlert2emailids("");
		}
		if(vObject.getAlert2mobileno()==null){
			vObject.setAlert2mobileno("");
		}
		if(vObject.getAlert3emailids()==null){
			vObject.setAlert3emailids("");
		}
		if(vObject.getAlert3mobileno()==null){
			vObject.setAlert3mobileno("");
		}
		if(vObject.getAlert3timeslot()==null){
			vObject.setAlert3timeslot("");
		}
		if(vObject.getDatabaseconnectivitydetails()==null){
			vObject.setDatabaseconnectivitydetails("");
		}
		if(vObject.getIntegrityscriptname()==null){
			vObject.setIntegrityscriptname("");
		}
		if(vObject.getSourceserverscripts()==null){
			vObject.setSourceserverscripts("");
		}
		String AdfStartDay=ActualTimeDateModifier(vObject.getAdfStartDay(),vObject.getStarttime());
		String AdfEndDay=ActualTimeDateModifier(vObject.getAdfEndDay(),vObject.getEndtime());
		String AdfNextDay=ActualTimeDateModifier(vObject.getAdfNextDay(),vObject.getNextprocesstime());
		
		
		String AuthId = "";
		if(!ValidationUtil.isValid(vObject.getAuthId()) && vObject.getAuthId() == 0){
			AuthId="";
		}else{
			AuthId = ""+vObject.getAuthId();
		}
		String LeBookVal = removeDescLeBook(vObject.getLebook());
		String query = "Update ADF_PROCESS_CONTROL_PEND Set " +
				"NEXT_PROCESS_TIME= To_Date(?, 'dd-MM-yyyy HH : mm'), ACQUISITION_PROCESS_TYPE_AT= ?, ACQUISITION_PROCESS_TYPE= ?, CONNECTIVITY_TYPE_AT= ?," +
				"CONNECTIVITY_TYPE= ?, CONNECTIVITY_DETAILS= ?, DATABASE_TYPE_AT= ? , DATABASE_TYPE= ?, DATABASE_CONNECTIVITY_DETAILS= ?," +
				"SERVER_FOLDER_DETAILS= ?, SOURCE_SCRIPT_TYPE_AT= ?, SOURCE_SCRIPT_TYPE= ?, " +
				" FREQUENCY_PROCESS_AT= ?, FREQUENCY_PROCESS= ?,  START_TIME= To_Date(?, 'dd-MM-yyyy HH : mm')," +
				"END_TIME= To_Date(?, 'dd-MM-yyyy HH : mm'), PROCESS_SEQUENCE= ?, ACCESS_PERMISSION= ?, ACQUISITION_READINESS_FLAG= ?," +
				"RECORDS_FETCHED_COUNT= ?, ACQUISITION_STATUS_AT= ?, ACQUISITION_STATUS= ?, " +
				"ALERT1_TIMESLOT=To_Date(?, 'dd-MM-yyyy HH:mm:ss'), ALERT1_EMAIL_IDS= ?, ALERT1_MOBILE_NO= ?, ALERT2_TIMESLOT= To_Date(?, 'dd-MM-yyyy HH:mm:ss'), ALERT2_EMAIL_IDS= ?, ALERT2_MOBILE_NO= ?," +
				"ALERT3_TIMESLOT= To_Date(?, 'dd-MM-yyyy HH:mm:ss'), ALERT3_EMAIL_IDS= ?, ALERT3_MOBILE_NO= ?, ADF_SUCCESSFUL_EMAIL_IDS= ?," +
				"ADF_FAILED_EMAIL_IDS= ?, AUTOAUTH_TIME = To_Date(?, 'DD-MM-YYYY HH24:MI:SS'),"+
				"TARGET_SCRIPT_TYPE_AT= ?,TARGET_SCRIPT_TYPE= ?, READINESS_SCRIPTS_TYPE_AT = ?,READINESS_SCRIPTS_TYPE= ?, EOD_INITIATED_FLAG= ?, EXCEL_TEMPLATE_ID= ?, "+
				"FILE_PATTERN= ?,MANDATORY_FLAG= ?, MANDATORY_FLAG_AT =?,AUTH_ID=?,AUTH_TIME= To_Date(?, 'DD-MM-YYYY HH24:MI:SS'),NODE_REQUEST= ?,NODE_OVERRIDE= ?,NODE_REQUEST_TIME= To_Date(?, 'DD-MM-YYYY HH24:MI:SS')," +
				"NODE_OVERRIDE_TIME= To_Date(?, 'DD-MM-YYYY HH24:MI:SS') ,ACQU_PROCESSCONTROL_STATUS_NT= ?, ACQU_PROCESSCONTROL_STATUS= ? ,PREACTIVITY_SCRIPT_TYPE_AT=? , PREACTIVITY_SCRIPT_TYPE=?,  " +
				"INTEGRITY_SCRIPT_TYPE_AT= ? ,INTEGRITY_SCRIPT_TYPE= ?,"+
				"RECORD_INDICATOR_NT= ?, RECORD_INDICATOR= ?," +
				"MAKER= ?, VERIFIER= ?, INTERNAL_STATUS= ?, DATE_LAST_MODIFIED = SysDate, DATE_CREATION= To_Date(?, 'DD-MM-YYYY HH24:MI:SS') ,EXT_ITERATION_COUNT=?, ADF_NUMBER = ? , SUB_ADF_NUMBER = ?  " +
				"Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TEMPLATE_NAME=?";
		Object[] args = {
				AdfNextDay,vObject.getAcquisitionprocesstypeat(),vObject.getAcquisitionprocesstype(),vObject.getConnectivitytypeat(),
				vObject.getConnectivitytype(),vObject.getConnectivitydetails(),vObject.getDatabasetypeat(),vObject.getDatabasetype(),
				vObject.getDatabaseconnectivitydetails(),vObject.getServerfolderdetails(),
				vObject.getSourcescripttypeat(),vObject.getSourcescripttype(),
				vObject.getFrequencyprocessat(),vObject.getFrequencyprocess(),AdfStartDay ,
				AdfEndDay,vObject.getProcesssequence(),vObject.getAccesspermision(),vObject.getAcquisitionreadinessflag(),
				vObject.getRecordsfetchedcount(),vObject.getAcquisitionstatusat(),vObject.getAcquisitionstatus(),
				vObject.getAlert1timeslot(),vObject.getAlert1emailids(),vObject.getAlert1mobileno(),vObject.getAlert2timeslot(),vObject.getAlert2emailids(),vObject.getAlert2mobileno(),
				vObject.getAlert3timeslot(),vObject.getAlert3emailids(),vObject.getAlert3mobileno(),vObject.getAdfsuccessfulemailids(),
				vObject.getAdffailedemailids(),vObject.getAutoauthtime(),
				vObject.getTargetScriptTypeAt(),vObject.getTargetScriptType(),vObject.getReadinessScriptsTypeAt(),vObject.getReadinessScriptsType(),
				vObject.getEodInitiatedFlag(),vObject.getExcelTemplateId(),vObject.getFilePattern(),
				 vObject.getMandatoryFlag(),vObject.getMandatoryFlagAt(),AuthId,vObject.getAuthTime(),vObject.getNodeRequest(),
				vObject.getNodeOverride(),vObject.getNodeRequestTime(),vObject.getNodeOverrideTime(),
				vObject.getAcquprocontstatusnt(),vObject.getAcquprocontstatus(),vObject.getPreactivityScriptTypeAt(),vObject.getPreactivityScriptType(),
				vObject.getIntergrityScriptsTypeAt(),vObject.getIntergrityScriptsType(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getDateCreation(),vObject.getExtIterationCount(),vObject.getAdfNumber(),vObject.getSubAdfNumber(),
				vObject.getCountry(),LeBookVal,vObject.getBusinessdate(), vObject.getTemplatename()};
		 int result = getJdbcTemplate().update(query,args);
	 try {
		 if(result == Constants.SUCCESSFUL_OPERATION){
				query = "UPDATE ADF_PROCESS_CONTROL_PEND SET SOURCE_SERVER_SCRIPTS =?, TARGET_SERVER_SCRIPTS = ?, ACQUISITION_READINESS_SCRIPTS = ?, PREACTIVITY_SCRIPTS = ?, INTEGRITY_SCRIPT_NAME = ? "
						+ " where COUNTRY = ? AND LE_BOOK = ? AND TEMPLATE_NAME = ? AND BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TEMPLATE_NAME=?";
				ps= getConnection().prepareStatement(query);
				String sourceServerScript = vObject.getSourceserverscripts();
				try{
					if(sourceServerScript.equalsIgnoreCase(null))
						sourceServerScript="";
				}catch(Exception e){
					sourceServerScript="";
				}
				Reader reader = new StringReader(sourceServerScript);
				ps.setCharacterStream(1, reader, sourceServerScript.length());
				String targetServerScript = vObject.getTargetserverscripts();
				try{
					if(targetServerScript.equalsIgnoreCase(null))
						targetServerScript="";
				}catch(Exception e){
					targetServerScript="";			
				}
				reader = new StringReader(targetServerScript);
				ps.setCharacterStream(2, reader, targetServerScript.length());
				String acquisitionReadinessScripts = vObject.getAcquisitionreadinessscripts();
				try{
					if(acquisitionReadinessScripts.equalsIgnoreCase(null))
						acquisitionReadinessScripts="";
				}catch(Exception e){
					acquisitionReadinessScripts="";			
				}
				reader = new StringReader(acquisitionReadinessScripts);
				ps.setCharacterStream(3, reader, acquisitionReadinessScripts.length());
				String preactivityScripts = vObject.getPreactivityScript();
				try{
					if(preactivityScripts.equalsIgnoreCase(null))
						preactivityScripts="";
				}catch(Exception e){
					preactivityScripts="";			
				}
				reader = new StringReader(preactivityScripts);
				ps.setCharacterStream(4, reader, preactivityScripts.length());
				String integrityscriptname = vObject.getIntegrityscriptname();
				try{
					if(integrityscriptname.equalsIgnoreCase(null))
						integrityscriptname="";
				}catch(Exception e){
					integrityscriptname="";			
				}
				reader = new StringReader(integrityscriptname);
				ps.setCharacterStream(5, reader, integrityscriptname.length());
				ps.setString(6, vObject.getCountry());
				ps.setString(7, LeBookVal);
				ps.setString(8, vObject.getTemplatename());
				ps.setString(9, vObject.getBusinessdate());
				result = ps.executeUpdate();
			}
	 }catch (Exception e) {
		System.out.println(e.getMessage());
		strErrorDesc = e.getMessage();
		logger.error("Update Error : "+e.getMessage());
	 }finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	 return result;
	}
	@Override
	protected int doDeleteAppr(DataAcqProcessContVb vObject){
		String LeBookVal = removeDescLeBook(vObject.getLebook()); 
		String query = "Delete From ADF_PROCESS_CONTROL Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TEMPLATE_NAME=?";
		Object[] args = {vObject.getCountry(),LeBookVal,vObject.getBusinessdate(),vObject.getTemplatename()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(DataAcqProcessContVb vObject){
		String LeBookVal = removeDescLeBook(vObject.getLebook()); 
		String query = "Delete From ADF_PROCESS_CONTROL_PEND Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = To_Date(?, 'DD-MM-YYYY') AND TEMPLATE_NAME=?";
		Object[] args = {vObject.getCountry(),LeBookVal,vObject.getBusinessdate(),vObject.getTemplatename()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(DataAcqProcessContVb vObject, String strOperation){
		// specify all the key fields and their values first
		String LeBookVal = removeDescLeBook(vObject.getLebook()); 
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + LeBookVal;
			strErrMsg =  strErrMsg + ",BUSINESS_DATE:" + vObject.getBusinessdate();
			strErrMsg =  strErrMsg + ",TEMPLATE_NAME:" + vObject.getTemplatename();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(DataAcqProcessContVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		String leBookVal = removeDescLeBook(vObject.getLebook()); 
		try{

			if(ValidationUtil.isValid(vObject.getCountry()))
				strAudit.append("COUNTRY"+auditDelimiterColVal+vObject.getCountry().trim());
			else
				strAudit.append("COUNTRY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(leBookVal))
				strAudit.append("LE_BOOK"+auditDelimiterColVal+leBookVal.trim());
			else
				strAudit.append("LE_BOOK"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getBusinessdate()))
				strAudit.append("BUSINESS_DATE"+auditDelimiterColVal+vObject.getBusinessdate().trim());
			else
				strAudit.append("BUSINESS_DATE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getTemplatename()))
				strAudit.append("TEMPLATE_NAME"+auditDelimiterColVal+vObject.getTemplatename().trim());
			else
				strAudit.append("TEMPLATE_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getNextprocesstime()))
				strAudit.append("NEXT_PROCESS_TIME"+auditDelimiterColVal+vObject.getNextprocesstime().trim());
			else
				strAudit.append("NEXT_PROCESS_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("ACQUISITION_PROCESS_TYPE_AT"+auditDelimiterColVal+vObject.getAcquisitionprocesstypeat());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDatabasetype()))
				strAudit.append("DATABASE_TYPE"+auditDelimiterColVal+vObject.getDatabasetype().trim());
			else
				strAudit.append("DATABASE_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDatabaseconnectivitydetails()))
				strAudit.append("DATABASE_CONNECTIVITY_DETAILS"+auditDelimiterColVal+vObject.getDatabaseconnectivitydetails().trim());
			else
				strAudit.append("DATABASE_CONNECTIVITY_DETAILS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getServerfolderdetails()))
				strAudit.append("SERVER_FOLDER_DETAILS"+auditDelimiterColVal+vObject.getServerfolderdetails().trim());
			else
				strAudit.append("SERVER_FOLDER_DETAILS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("SOURCE_SCRIPT_TYPE_AT"+auditDelimiterColVal+vObject.getSourcescripttypeat());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getSourcescripttype()))
				strAudit.append("SOURCE_SCRIPT_TYPE"+auditDelimiterColVal+vObject.getSourcescripttype().trim());
			else
				strAudit.append("SOURCE_SCRIPT_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getSourceserverscripts()))
				strAudit.append("SOURCE_SERVER_SCRIPTS"+auditDelimiterColVal+vObject.getSourceserverscripts().trim());
			else
				strAudit.append("SOURCE_SERVER_SCRIPTS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getTargetserverscripts()))
				strAudit.append("TARGET_SERVER_SCRIPTS"+auditDelimiterColVal+vObject.getTargetserverscripts().trim());
			else
				strAudit.append("TARGET_SERVER_SCRIPTS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAcquisitionreadinessscripts()))
				strAudit.append("ACQUISITION_READINESS_SCRIPTS"+auditDelimiterColVal+vObject.getAcquisitionreadinessscripts().trim());
			else
				strAudit.append("ACQUISITION_READINESS_SCRIPTS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("FREQUENCY_PROCESS_AT"+auditDelimiterColVal+vObject.getFrequencyprocessat());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getFrequencyprocess()))
				strAudit.append("FREQUENCY_PROCESS"+auditDelimiterColVal+vObject.getFrequencyprocess().trim());
			else
				strAudit.append("FREQUENCY_PROCESS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getStarttime()))
				strAudit.append("START_TIME"+auditDelimiterColVal+vObject.getStarttime().trim());
			else
				strAudit.append("START_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getEndtime()))
				strAudit.append("END_TIME"+auditDelimiterColVal+vObject.getEndtime().trim());
			else
				strAudit.append("END_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("PROCESS_SEQUENCE"+auditDelimiterColVal+vObject.getProcesssequence());
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAccesspermision()))
				strAudit.append("ACCESS_PERMISSION"+auditDelimiterColVal+vObject.getAccesspermision().trim());
			else
				strAudit.append("ACCESS_PERMISSION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAcquisitionreadinessflag()))
				strAudit.append("ACQUISITION_READINESS_FLAG"+auditDelimiterColVal+vObject.getAcquisitionreadinessflag().trim());
			else
				strAudit.append("ACQUISITION_READINESS_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("RECORDS_FETCHED_COUNT"+auditDelimiterColVal+vObject.getRecordsfetchedcount());
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getIntegrityscriptname()))
				strAudit.append("INTEGRITY_SCRIPT_NAME"+auditDelimiterColVal+vObject.getIntegrityscriptname().trim());
			else
				strAudit.append("INTEGRITY_SCRIPT_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert1timeslot()))
				strAudit.append("ALERT1_TIMESLOT"+auditDelimiterColVal+vObject.getAlert1timeslot().trim());
			else
				strAudit.append("ALERT1_TIMESLOT"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert1emailids()))
				strAudit.append("ALERT1_EMAIL_IDS"+auditDelimiterColVal+vObject.getAlert1emailids().trim());
			else
				strAudit.append("ALERT1_EMAIL_IDS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
		
			if(ValidationUtil.isValid(vObject.getAlert1mobileno()))
				strAudit.append("ALERT1_MOBILE_NO"+auditDelimiterColVal+vObject.getAlert1mobileno().trim());
			else
				strAudit.append("ALERT1_MOBILE_NO"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAlert2timeslot()))
				strAudit.append("ALERT2_TIMESLOT"+auditDelimiterColVal+vObject.getAlert2timeslot().trim());
			else
				strAudit.append("ALERT2_TIMESLOT"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAlert2emailids()))
				strAudit.append("ALERT2_EMAIL_IDS"+auditDelimiterColVal+vObject.getAlert2emailids().trim());
			else
				strAudit.append("ALERT2_EMAIL_IDS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAlert2mobileno()))
				strAudit.append("ALERT2_MOBILE_NO"+auditDelimiterColVal+vObject.getAlert2mobileno().trim());
			else
				strAudit.append("ALERT2_MOBILE_NO"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAlert3timeslot()))
				strAudit.append("ALERT3_TIMESLOT"+auditDelimiterColVal+vObject.getAlert3timeslot().trim());
			else
				strAudit.append("ALERT3_TIMESLOT"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert3emailids()))
				strAudit.append("ALERT3_EMAIL_IDS"+auditDelimiterColVal+vObject.getAlert3emailids().trim());
			else
				strAudit.append("ALERT3_EMAIL_IDS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert3mobileno()))
				strAudit.append("ALERT3_MOBILE_NO"+auditDelimiterColVal+vObject.getAlert3mobileno().trim());
			else
				strAudit.append("ALERT3_MOBILE_NO"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			

			if(ValidationUtil.isValid(vObject.getAdfsuccessfulemailids()))
				strAudit.append("ADF_SUCCESSFUL_EMAIL_IDS"+auditDelimiterColVal+vObject.getAdfsuccessfulemailids().trim());
			else
				strAudit.append("ADF_SUCCESSFUL_EMAIL_IDS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAdffailedemailids()))
				strAudit.append("ADF_FAILED_EMAIL_IDS"+auditDelimiterColVal+vObject.getAdffailedemailids().trim());
			else
				strAudit.append("ADF_FAILED_EMAIL_IDS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAutoauthtime()))
				strAudit.append("AUTOAUTH_TIME"+auditDelimiterColVal+vObject.getAutoauthtime().trim());
			else
				strAudit.append("AUTOAUTH_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPreactivityScriptType()) && !"-1".equalsIgnoreCase(vObject.getPreactivityScriptType()))
				strAudit.append("PREACTIVITY_SCRIPT_TYPE"+auditDelimiterColVal+vObject.getPreactivityScriptType().trim());
			else
				strAudit.append("PREACTIVITY_SCRIPT_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("INTEGRITY_SCRIPT_TYPE_AT"+auditDelimiterColVal+vObject.getIntergrityScriptsTypeAt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getIntergrityScriptsType()) && !"-1".equalsIgnoreCase(vObject.getIntergrityScriptsType()))
				strAudit.append("INTEGRITY_SCRIPT_TYPE"+auditDelimiterColVal+vObject.getIntergrityScriptsType().trim());
			else
				strAudit.append("INTEGRITY_SCRIPT_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			String AuthId = "";
			if(!ValidationUtil.isValid(vObject.getAuthId()) && vObject.getAuthId() == 0){
				AuthId="";
			}else{
				AuthId = ""+vObject.getAuthId();
			}
			strAudit.append("AUTH_ID"+auditDelimiterColVal+AuthId);
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAuthTime()))
				strAudit.append("AUTH_TIME"+auditDelimiterColVal+vObject.getAuthTime().trim());
			else
				strAudit.append("AUTH_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getNodeRequest()))
				strAudit.append("NODE_REQUEST"+auditDelimiterColVal+vObject.getNodeRequest().trim());
			else
				strAudit.append("NODE_REQUEST"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getNodeOverride()))
				strAudit.append("NODE_OVERRIDE"+auditDelimiterColVal+vObject.getNodeOverride().trim());
			else
				strAudit.append("NODE_OVERRIDE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getNodeRequestTime()))
				strAudit.append("NODE_REQUEST_TIME"+auditDelimiterColVal+vObject.getNodeRequestTime().trim());
			else
				strAudit.append("NODE_REQUEST_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getNodeOverrideTime()))
				strAudit.append("NODE_OVERRIDE_TIME"+auditDelimiterColVal+vObject.getNodeOverrideTime().trim());
			else
				strAudit.append("NODE_OVERRIDE_TIME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getFilePattern()))
					strAudit.append("FILE_PATTERN"+auditDelimiterColVal+vObject.getFilePattern().trim());
			else
				strAudit.append("FILE_PATTERN"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getExcelFilePattern()))
				strAudit.append("EXCEL_FILE_PATTERN"+auditDelimiterColVal+vObject.getExcelFilePattern().trim());
			else
				strAudit.append("EXCEL_FILE_PATTERN"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getExcelTemplateId()))
					strAudit.append("EXCEL_TEMPLATE_ID"+auditDelimiterColVal+vObject.getExcelTemplateId().trim());
			else
				strAudit.append("EXCEL_TEMPLATE_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAcquisitionprocesstype()) && !"-1".equalsIgnoreCase(vObject.getAcquisitionprocesstype()))
				strAudit.append("ACQUISITION_PROCESS_TYPE"+auditDelimiterColVal+vObject.getAcquisitionprocesstype().trim());
			else
				strAudit.append("ACQUISITION_PROCESS_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("CONNECTIVITY_TYPE_AT"+auditDelimiterColVal+vObject.getConnectivitytypeat());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getConnectivitytype()) && !"-1".equalsIgnoreCase(vObject.getConnectivitytype()))
				strAudit.append("CONNECTIVITY_TYPE"+auditDelimiterColVal+vObject.getConnectivitytype().trim());
			else
				strAudit.append("CONNECTIVITY_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getConnectivitydetails()))
				strAudit.append("CONNECTIVITY_DETAILS"+auditDelimiterColVal+vObject.getConnectivitydetails().trim());
			else
				strAudit.append("CONNECTIVITY_DETAILS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("TARGET_SCRIPT_TYPE_AT"+auditDelimiterColVal+vObject.getTargetScriptTypeAt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getTargetScriptType()) && "-1".equalsIgnoreCase(vObject.getTargetScriptType()))
				strAudit.append("TARGET_SCRIPT_TYPE"+auditDelimiterColVal+vObject.getTargetScriptType().trim());
			else
				strAudit.append("TARGET_SCRIPT_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("READINESS_SCRIPTS_TYPE_AT"+auditDelimiterColVal+vObject.getReadinessScriptsTypeAt());
			strAudit.append(auditDelimiter);
							
			if(ValidationUtil.isValid(vObject.getReadinessScriptsType()))
				strAudit.append("READINESS_SCRIPTS_TYPE"+auditDelimiterColVal+vObject.getReadinessScriptsType().trim());
			else
				strAudit.append("READINESS_SCRIPTS_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getEodInitiatedFlag()))
				strAudit.append("EOD_INITIATED_FLAG"+auditDelimiterColVal+vObject.getEodInitiatedFlag().trim());
			else
				strAudit.append("EOD_INITIATED_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAcquisitionreadinessscripts()))
				strAudit.append("ACQUISITION_READINESS_SCRIPTS"+auditDelimiterColVal+vObject.getAcquisitionreadinessscripts().trim());
			else
				strAudit.append("ACQUISITION_READINESS_SCRIPTS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getTargetserverscripts()))
				strAudit.append("TARGET_SERVER_SCRIPTS"+auditDelimiterColVal+vObject.getTargetserverscripts().trim());
			else
				strAudit.append("TARGET_SERVER_SCRIPTS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
									
			strAudit.append("PREACTIVITY_SCRIPT_TYPE_AT"+auditDelimiterColVal+vObject.getPreactivityScriptTypeAt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDateLastExtraction()))
				strAudit.append("DATE_LAST_EXTRACTION"+auditDelimiterColVal+vObject.getDateLastExtraction().trim());
			else
				strAudit.append("DATE_LAST_EXTRACTION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getDebugMode()))
				strAudit.append("DEBUG_MODE"+auditDelimiterColVal+vObject.getDebugMode().trim());
			else
				strAudit.append("DEBUG_MODE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("ACQUISITION_STATUS_AT"+auditDelimiterColVal+vObject.getAcquisitionstatusat());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAcquisitionstatus()) && !"-1".equalsIgnoreCase(vObject.getAcquisitionstatus()))
				strAudit.append("ACQUISITION_STATUS"+auditDelimiterColVal+vObject.getAcquisitionstatus().trim());
			else
				strAudit.append("ACQUISITION_STATUS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert1SendFlag()))
				strAudit.append("ALERT1_SEND_FLAG"+auditDelimiterColVal+vObject.getAlert1SendFlag().trim());
			else
				strAudit.append("ALERT1_SEND_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert2SendFlag()))
				strAudit.append("ALERT2_SEND_FLAG"+auditDelimiterColVal+vObject.getAlert2SendFlag().trim());
			else
				strAudit.append("ALERT2_SEND_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAlert3SendFlag()))
				strAudit.append("ALERT3_SEND_FLAG"+auditDelimiterColVal+vObject.getAlert3SendFlag().trim());
			else
				strAudit.append("ALERT3_SEND_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAdfSuccessfulEmailFlag()))
				strAudit.append("ADF_SUCCESSFUL_EMAIL_FLAG"+auditDelimiterColVal+vObject.getAdfSuccessfulEmailFlag().trim());
			else
				strAudit.append("ADF_SUCCESSFUL_EMAIL_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getAdfFailedEmailFalg()))
				strAudit.append("ADF_FAILED_EMAIL_FLAG"+auditDelimiterColVal+vObject.getAdfFailedEmailFalg().trim());
			else
				strAudit.append("ADF_FAILED_EMAIL_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("EXT_ITERATION_COUNT"+auditDelimiterColVal+vObject.getExtIterationCount());
			strAudit.append(auditDelimiter);
			
			strAudit.append("DATABASE_TYPE_AT"+auditDelimiterColVal+vObject.getDatabasetypeat());
			strAudit.append(auditDelimiter);
			
			strAudit.append("ACQU_PROCESSCONTROL_STATUS_NT"+auditDelimiterColVal+vObject.getAcquprocontstatusnt());
			strAudit.append(auditDelimiter);
			
			strAudit.append("ACQU_PROCESSCONTROL_STATUS"+auditDelimiterColVal+vObject.getAcquprocontstatus());
			strAudit.append(auditDelimiter);
			
			if(vObject.getRecordIndicator() == -1)vObject.setRecordIndicator(0);
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			
			strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
			strAudit.append(auditDelimiter);
			
			strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
			strAudit.append(auditDelimiter);
			
			strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDateLastModified()))
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());                                    
			else                                                                                      
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");                                                                
			strAudit.append(auditDelimiter);     
			
			if(ValidationUtil.isValid(vObject.getDateCreation()))
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());                                    
			else                                                                                      
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");                                                                
			strAudit.append(auditDelimiter); 
			
			if(ValidationUtil.isValid(vObject.getAdfNumber()))
				strAudit.append("ADF_NUMBER"+auditDelimiterColVal+vObject.getAdfNumber().trim());
			else
				strAudit.append("ADF_NUMBER"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);  
			
			if(ValidationUtil.isValid(vObject.getSubAdfNumber()))
				strAudit.append("SUB_ADF_NUMBER"+auditDelimiterColVal+vObject.getSubAdfNumber().trim());
			else
				strAudit.append("SUB_ADF_NUMBER"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);     
			
			strAudit.append("MANDATORY_FLAG_AT"+auditDelimiterColVal+vObject.getMandatoryFlagAt());			
			strAudit.append(auditDelimiter);     
			
			if(ValidationUtil.isValid(vObject.getMandatoryFlag()))
				strAudit.append("MANDATORY_FLAG"+auditDelimiterColVal+vObject.getMandatoryFlag().trim());
			else
				strAudit.append("MANDATORY_FLAG"+auditDelimiterColVal+"NULL");			
			strAudit.append(auditDelimiter);     
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "ADFPROCESSCONTROL";
		serviceDesc = CommonUtils.getResourceManger().getString("dataAcqProcessCont");
		tableName = "ADF_PROCESS_CONTROL";
		childTableName = "ADF_PROCESS_CONTROL";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(DataAcqProcessContVb dataAcqProcessContVb){
		return getBuildModuleStatus(dataAcqProcessContVb.getCountry(), dataAcqProcessContVb.getLebook());
	}
	public String getAdfBusinessDate(String country ,String leBook){
		Object args[] = {country ,leBook};
		return getJdbcTemplate().queryForObject("select TO_CHAR(BUSINESS_DATE,'DD-MM-RRRR') BUSINESS_DATE  from ADF_PROCESS_CONTROL_HISTORY  WHERE COUNTRY=? and LE_BOOK=?",
				args,String.class);
	}
	String ActualTimeDateModifier(String dateValue,String timeValue){
		return (dateValue+" "+timeValue);
	}
	
}
