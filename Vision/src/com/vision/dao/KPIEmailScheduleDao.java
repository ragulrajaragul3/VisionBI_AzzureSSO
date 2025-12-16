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

public class KPIEmailScheduleDao extends AbstractDao<KPIEmailScheduleVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIEmailScheduleVb kpiEmailScheduleVb = new KPIEmailScheduleVb();
				kpiEmailScheduleVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiEmailScheduleVb.setCountry(rs.getString("COUNTRY"));
				kpiEmailScheduleVb.setLeBook(rs.getString("LE_BOOK"));
				kpiEmailScheduleVb.setStaffId(rs.getString("STAFF_ID"));
				kpiEmailScheduleVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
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
				kpiEmailScheduleVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				kpiEmailScheduleVb.setScheduleDate(rs.getString("SCHEDULE_DATE"));
				kpiEmailScheduleVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				kpiEmailScheduleVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
				kpiEmailScheduleVb.setAssesmentStartDate(rs.getString("START_DATE"));
				kpiEmailScheduleVb.setAssesmentEndDate(rs.getString("END_DATE"));
				kpiEmailScheduleVb.setAppraiserStaffId(rs.getString("APPRAISER_ID"));
				kpiEmailScheduleVb.setAppraiserStaffName(rs.getString("APPRAISER_NAME"));
				return kpiEmailScheduleVb;
			}
		};
		return mapper;
	}	
	public List<KPIEmailScheduleVb> getQueryResultsForEmailSchedule(KPIEmailScheduleVb dObj){
		setServiceDefaults();
		List<KPIEmailScheduleVb> collTemp = null;
		int intKeyFieldsCount = 3;
		String strQueryAppr = new String("SELECT KES.COUNTRY,KES.LE_BOOK, KES.DEFINITION_ID, KES.KPI_VERSION_ID, KES.STAFF_ID,"+ 
				" VU.USER_EMAIL_ID AS STAFF_MAIL_ID, VU.USER_NAME AS STAFF_USER_NAME, KES.APPRAISER_ID, "+
				" (SELECT VU.USER_NAME FROM VISION_USERS  AS VU WHERE VU.STF_COUNTRY = KES.COUNTRY AND "+
				" VU.STF_LE_BOOK = KES.LE_BOOK AND VU.STAFF_ID = KES.APPRAISER_ID ) AS APPRAISER_NAME, "+
				" FORMAT(KV.START_DATE, 'dd-MON-yyyy') AS START_DATE, FORMAT(KV.END_DATE, 'dd-MON-yyyy') AS END_DATE,"+ 
				" KES.SCHEDULE_DATE, KES.EMAIL_STATUS, KES.PROCESS_STATUS"+
				" FROM KPI_EMAIL_SCHEDULE  AS KES, VISION_USERS  AS VU, KPI_VERSIONS  AS KV"+
				" WHERE VU.STF_COUNTRY = KES.COUNTRY AND VU.STF_LE_BOOK = KES.LE_BOOK AND VU.STAFF_ID = KES.STAFF_ID AND"+ 
				" KV.COUNTRY = KES.COUNTRY AND KV.LE_BOOK = KES.LE_BOOK AND KV.KPI_VERSION_ID = KES.KPI_VERSION_ID AND "+
				" KES.COUNTRY = ? AND KES.LE_BOOK = ? AND KV.KPI_VERSION_ID = ? AND KES.SCHEDULE_DATE <= getDate()");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiVersionId();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getQueryMapper());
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
	
	public List<KPIEmailScheduleVb> getEmailQueryResults(KPIEmailScheduleVb dObj){
		setServiceDefaults();
		List<KPIEmailScheduleVb> collTemp = null;
		int intKeyFieldsCount = 5;
		String strQueryAppr = new String("SELECT COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, SCHEDULE_DATE, " +
				" EMAIL_STATUS, PROCESS_STATUS " +
				" From KPI_EMAIL_SCHEDULE  " + 
				"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID =  ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiProcessDefId();
		objParams[3] = dObj.getKpiVersionId();
		objParams[4] = dObj.getStaffId();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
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
	public int insertionRecord(KPIEmailScheduleVb vObject){
		String query = "Insert Into KPI_EMAIL_SCHEDULE (COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, APPRAISER_ID, " +
				"PROCESS_STATUS, SCHEDULE_DATE, EMAIL_STATUS) "+
			"Values (?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?)";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(), vObject.getKpiVersionId(), 
				vObject.getStaffId(), vObject.getAppraiserStaffId(), vObject.getProcessStatus(),  
				vObject.getScheduleDate(), vObject.getEmailStatus()};
		return getJdbcTemplate().update(query,args);
	}
	
	public int deleteRecord(KPIEmailScheduleVb vObject){
		String query = "Delete From KPI_EMAIL_SCHEDULE Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND  KPI_VERSION_ID = ? AND " +
				"STAFF_ID =  ? AND  nullif(APPRAISER_ID,?) is null ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(),  
				vObject.getKpiVersionId(), vObject.getStaffId(), vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	public int deleteAllKpiRecord(KPIEmailScheduleVb vObject){
		String query = "Delete From KPI_EMAIL_SCHEDULE Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND  KPI_VERSION_ID = ? AND " +
				"STAFF_ID =  ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(),  
				vObject.getKpiVersionId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	private int updateRecord(KPIEmailScheduleVb vObject){
		String query = "update KPI_EMAIL_SCHEDULE set EMAIL_STATUS = ? Where DEFINITION_ID = ? AND COUNTRY = ? " +
				"AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?  AND nullif(APPRAISER_ID,?) is null";
		Object[] args = {vObject.getEmailStatus(), vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), 
				vObject.getStaffId(), vObject.getKpiVersionId(), vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	public boolean isKpiProcessStarted(KPIEmailScheduleVb dObj){
		int count = 0;
		boolean recordExits = false;
		final int intKeyFieldsCount = 4;
		String strQuery = new String("SELECT count(1) From KPI_EMAIL_SCHEDULE KES"+
				" Where COUNTRY = ? AND LE_BOOK = ? "+
				" AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? "+ 
				" AND SCHEDULE_DATE <= To_date(GetDate(), 'DD-MM-RRRR') + 2 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiProcessDefId();
		objParams[3] = dObj.getKpiVersionId();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			if(count > 0) recordExits = true;
			
			return  recordExits;
		}catch(Exception ex){
			ex.printStackTrace();
			return recordExits;
		}
	}	
	public String getKpiDefinitionId(KPIEmailScheduleVb dObj) throws DataAccessException {
		final int intKeyFieldsCount = 3;
		String sql = "SELECT DEFINITION_ID FROM KPI_PROCESS_DEF WHERE COUNTRY = ? AND LE_BOOK = ? AND KPI_VERSION_ID = ? ";
		Object[] objParams = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiVersionId();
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
	@Transactional
	public ExceptionCode updateKpiScheduRecord(KPIEmailScheduleVb vObject, ExceptionCode expCode) {
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Modify";
		try
		{
			if(expCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
				if(vObject.getProcessStatus() == 5){
					retVal = deleteAllKpiRecord(vObject);
				}else{
					vObject.setEmailStatus("S");
					updateEmailStatusAndScheduleDate(vObject);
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
	private int updateEmailStatusAndScheduleDate(KPIEmailScheduleVb vObject){
		String query = "update KPI_EMAIL_SCHEDULE set EMAIL_STATUS = ?, " +
				" SCHEDULE_DATE=GetDate()+ISNULL((select value from VISION_VARIABLES where VARIABLE ='KPI_EMAIL_INTERVAL_IN_HR'),24)/24" +
				" Where DEFINITION_ID = ? AND COUNTRY = ? " +
		"AND LE_BOOK = ? AND STAFF_ID =  ? ";
		Object[] args = {vObject.getEmailStatus(), vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), 
				vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
}
