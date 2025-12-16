package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.vb.CommonVb;
import com.vision.vb.KPIEmailScheduleVb;

public class SurveyEmailScheduleDao extends AbstractDao<KPIEmailScheduleVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIEmailScheduleVb kpiEmailScheduleVb = new KPIEmailScheduleVb();
				kpiEmailScheduleVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiEmailScheduleVb.setCountry(rs.getString("COUNTRY"));
				kpiEmailScheduleVb.setLeBook(rs.getString("LE_BOOK"));
				kpiEmailScheduleVb.setStaffId(rs.getString("STAFF_ID"));
				kpiEmailScheduleVb.setScheduleDate(rs.getString("SCHEDULE_DATE"));
				kpiEmailScheduleVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
				kpiEmailScheduleVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				return kpiEmailScheduleVb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIEmailScheduleVb kpiEmailScheduleVb = new KPIEmailScheduleVb();
				kpiEmailScheduleVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiEmailScheduleVb.setCountry(rs.getString("COUNTRY"));
				kpiEmailScheduleVb.setLeBook(rs.getString("LE_BOOK"));
				kpiEmailScheduleVb.setStaffId(rs.getString("STAFF_ID"));
				kpiEmailScheduleVb.setStaffName(rs.getString("STAFF_USER_NAME"));
				kpiEmailScheduleVb.setStaffMailId(rs.getString("STAFF_MAIL_ID"));
				kpiEmailScheduleVb.setScheduleDate(rs.getString("SCHEDULE_DATE"));
				kpiEmailScheduleVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				kpiEmailScheduleVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
				kpiEmailScheduleVb.setAppraiserStaffId(rs.getString("APPRAISER_ID"));
				kpiEmailScheduleVb.setAppraiserStaffName(rs.getString("APPRAISER_NAME"));
				kpiEmailScheduleVb.setAssesmentStartDate(rs.getString("ASSESSMENT_START"));
				kpiEmailScheduleVb.setAssesmentEndDate(rs.getString("ASSESSMENT_END"));
				return kpiEmailScheduleVb;
			}
		};
		return mapper;
	}
	public List<KPIEmailScheduleVb> getQueryResultsForEmailSchedule(KPIEmailScheduleVb dObj){
		setServiceDefaults();
		List<KPIEmailScheduleVb> collTemp = null;
		int intKeyFieldsCount = 2;
		String strQueryAppr = new String("SELECT KES.COUNTRY, KES.LE_BOOK, KES.DEFINITION_ID,KES.STAFF_ID," +
		"Format(SD.ASSESSMENT_START, 'DD-Mon-RRRR') ASSESSMENT_START," +
		"Format(SD.ASSESSMENT_END, 'DD-Mon-RRRR') ASSESSMENT_END,"+
		" VU.USER_EMAIL_ID AS STAFF_MAIL_ID,"+
		" VU.USER_NAME AS STAFF_USER_NAME, " +
		" KES.APPRAISER_ID, (SELECT USER_NAME  FROM VISION_USERS VU WHERE  VU.STF_COUNTRY = KES.COUNTRY AND VU.STF_LE_BOOK = KES.LE_BOOK AND VU.STAFF_ID = KES.APPRAISER_ID) AS APPRAISER_NAME, " +
		" KES.SCHEDULE_DATE, KES.EMAIL_STATUS, KES.PROCESS_STATUS"+ 
		" FROM SURVEY_EMAIL_SCHEDULE KES, SURVEY_DEFINITIONS SD, VISION_USERS VU " +
		" Where VU.STF_COUNTRY = KES.COUNTRY AND VU.STF_LE_BOOK = KES.LE_BOOK AND VU.STAFF_ID = KES.STAFF_ID AND " +
		" SCHEDULE_DATE <= GetDate() AND SD.COUNTRY = KES.COUNTRY AND SD.LE_BOOK = KES.LE_BOOK " +
		" AND SD.DEFINITION_ID = KES.DEFINITION_ID ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getQueryMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	
	public String getKpiDefinitionId(KPIEmailScheduleVb dObj) throws DataAccessException {
		final int intKeyFieldsCount = 2;
		String sql = "SELECT DEFINITION_ID FROM KPI_PROCESS_DEF WHERE COUNTRY = ? AND LE_BOOK = ?";
		Object[] objParams = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("DEFINITION_ID"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(sql, objParams, mapper);
		if(commonVbs != null && !commonVbs.isEmpty()){
			return commonVbs.get(0).getMakerName();
		}
		return null;
	}
	public int insertionRecord(KPIEmailScheduleVb vObject){
		String query = "Insert Into SURVEY_EMAIL_SCHEDULE (COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID, APPRAISER_ID, " +
				"PROCESS_STATUS, SCHEDULE_DATE, EMAIL_STATUS) "+
			"Values (?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?)";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(), vObject.getStaffId(), 
				vObject.getAppraiserStaffId(), vObject.getProcessStatus(), vObject.getScheduleDate(), vObject.getEmailStatus()};  
			return getJdbcTemplate().update(query,args);
		}
		
	public int deleteSurveyEmailRecord(KPIEmailScheduleVb vObject){
		String query = "Delete From SURVEY_EMAIL_SCHEDULE Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND  " +
				"STAFF_ID =  ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(),  
				vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}	
	private int updateRecord(KPIEmailScheduleVb vObject){
		String query = "update SURVEY_EMAIL_SCHEDULE set EMAIL_STATUS = ? Where DEFINITION_ID = ? AND COUNTRY = ? " +
				"AND LE_BOOK = ? AND STAFF_ID =  ? ";
		Object[] args = {vObject.getEmailStatus(), vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), 
				vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	private int updateEmailStatusAndScheduleDate(KPIEmailScheduleVb vObject){
		String query = "update SURVEY_EMAIL_SCHEDULE set EMAIL_STATUS = ?, " +
				" SCHEDULE_DATE=GetDate()+ISNULL((select value from VISION_VARIABLES where VARIABLE ='SURVEY_EMAIL_INTERVAL_IN_HR'),24)/24 " +
				" Where DEFINITION_ID = ? AND COUNTRY = ? " +
		"AND LE_BOOK = ? AND STAFF_ID =  ? ";
		Object[] args = {vObject.getEmailStatus(), vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), 
				vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Transactional
	public ExceptionCode updateSurveyScheduRecord(KPIEmailScheduleVb vObject, ExceptionCode expCode) {
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Modify";
		try
		{
			if(expCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				if(vObject.getProcessStatus() == 3 || vObject.getProcessStatus() == 4){
					retVal = deleteSurveyEmailRecord(vObject);
				}else{
					vObject.setEmailStatus("S");
					retVal = updateEmailStatusAndScheduleDate(vObject);
				}
			}else{
				vObject.setEmailStatus("E");
				retVal = updateRecord(vObject);
			}
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}	
}
