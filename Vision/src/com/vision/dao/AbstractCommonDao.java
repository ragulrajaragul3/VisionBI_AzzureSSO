package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.support.JdbcDaoSupport;

import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;

public abstract class AbstractCommonDao extends JdbcDaoSupport {
	
	protected String strErrorDesc = "";
	protected String strCurrentOperation = ""; 
	protected String strApproveOperation = "";//Current operation for Audit purpose
	protected long intCurrentUserId = 0;// Current user Id of incoming request
	protected int retVal = 0;
	protected String serviceName = "";
	protected String serviceDesc = "";// Display Name of the service.
	protected String tableName = "";
	protected String childTableName = "";
	protected AuditTrailDataDao auditTrailDataDao;

	public AuditTrailDataDao getAuditTrailDataDao() {
		return auditTrailDataDao;
	}
	public void setAuditTrailDataDao(AuditTrailDataDao auditTrailDataDao) {
		this.auditTrailDataDao = auditTrailDataDao;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getChildTableName() {
		return childTableName;
	}
	public void setChildTableName(String childTableName) {
		this.childTableName = childTableName;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getServiceDesc() {
		return serviceDesc;
	}
	public void setServiceDesc(String serviceDesc) {
		this.serviceDesc = serviceDesc;
	}
	public String getStrErrorDesc() {
		return strErrorDesc;
	}
	public void setStrErrorDesc(String strErrorDesc) {
		this.strErrorDesc = strErrorDesc;
	}
	public String getStrCurrentOperation() {
		return strCurrentOperation;
	}
	public void setStrCurrentOperation(String strCurrentOperation) {
		this.strCurrentOperation = strCurrentOperation;
	}
	public String getStrApproveOperation() {
		return strApproveOperation;
	}
	public void setStrApproveOperation(String strApproveOperation) {
		this.strApproveOperation = strApproveOperation;
	}
	public long getIntCurrentUserId() {
		return intCurrentUserId;
	}
	public void setIntCurrentUserId(long intCurrentUserId) {
		this.intCurrentUserId = intCurrentUserId;
	}
	public int getRetVal() {
		return retVal;
	}
	public void setRetVal(int retVal) {
		this.retVal = retVal;
	}
	public String getSystemDate(){
		String sql = "SELECT Format(GetDate(), 'dd-MM-yyyy HH:mm:ss') AS SYSDATE1";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("SYSDATE1"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	protected String getReferenceNo(){
		String sql = "SELECT Format(GetDate(),'yyyyMMddHHmmssff') as timestamp ";
		try{
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("timestamp"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
		}catch(Exception e){
			return CommonUtils.getReferenceNo();
		}
	}
	protected ExceptionCode getResultObject(int intErrorId){
		if (intErrorId == Constants.WE_HAVE_ERROR_DESCRIPTION)
			return CommonUtils.getResultObject(serviceDesc, intErrorId, strCurrentOperation, strErrorDesc);
		else
			return CommonUtils.getResultObject(serviceDesc, intErrorId, strCurrentOperation, "");
	}
	protected String parseErrorMsg(UncategorizedSQLException ecxception) {
		String strErrorDesc = ecxception.getSQLException() != null ? ecxception.getSQLException().getMessage() : ecxception.getMessage(); 
		String sqlErrorCodes[] = {"ORA-00928:","ORA-00942:","ORA-00998:","ORA-01400:","ORA-01722:","ORA-04098:","ORA-01810:","ORA-01840:","ORA-01843:","ORA-20001:","ORA-20002:","ORA-20003:","ORA-20004:","ORA-20005:",
				"ORA-20006:","ORA-20007:","ORA-20008:","ORA-20009:","ORA-200010:","ORA-20011:","ORA-20012:", 
				"ORA-20013:","ORA-20014:","ORA-20015:","ORA-20016:","ORA-20017:","ORA-20018:","ORA-20019:","ORA-20020:","ORA-20021:",
				"ORA-20022:","ORA-20023:","ORA-20024:","ORA-20025:","ORA-20102:","ORA-20105:", "ORA-01422:","ORA-06502:",
				"ORA-20082:","ORA-20030:","ORA-20010:","ORA-20034:","ORA-20043:","ORA-20111:","ORA-06512:","ORA-04088:","ORA-20038:","ORA-20027:"};
		for(String sqlErrorCode:sqlErrorCodes){
			if(ValidationUtil.isValid(strErrorDesc) && strErrorDesc.lastIndexOf(sqlErrorCode) >= 0){
				strErrorDesc = strErrorDesc.substring(strErrorDesc.lastIndexOf(sqlErrorCode)+sqlErrorCode.length()+1, strErrorDesc.length());
				if(strErrorDesc.indexOf("ORA-06512:") >= 0){
					strErrorDesc = strErrorDesc.substring(0,strErrorDesc.indexOf("ORA-06512:"));
				}
			}
		}
		return strErrorDesc;
	}
	protected String parseErrorMsg(Exception ecxception){
		String strErrorDesc = ecxception.getMessage() != null ? ecxception.getMessage() : ecxception.getMessage();
		String sqlErrorCodes[] = {"ORA-00928:","ORA-00942:","ORA-00998:","ORA-01400:","ORA-01722:","ORA-04098:","ORA-01810:","ORA-01840:","ORA-01843:","ORA-20001:","ORA-20002:","ORA-20003:","ORA-20004:","ORA-20005:",
				"ORA-20006:","ORA-20007:","ORA-20008:","ORA-20009:","ORA-200010:","ORA-20011:","ORA-20012:", 
				"ORA-20013:","ORA-20014:","ORA-20015:","ORA-20016:","ORA-20017:","ORA-20018:","ORA-20019:","ORA-20020:","ORA-20021:",
				"ORA-20022:","ORA-20023:","ORA-20024:","ORA-20025:","ORA-20102:","ORA-20105:", "ORA-01422:","ORA-06502:",
				"ORA-20082:","ORA-20030:","ORA-20010:","ORA-20034:","ORA-20043:","ORA-20111:","ORA-06512:","ORA-04088:","ORA-20038:","ORA-20027:"};
		for(String sqlErrorCode:sqlErrorCodes){
			if(ValidationUtil.isValid(strErrorDesc) && strErrorDesc.lastIndexOf(sqlErrorCode) >= 0){
				strErrorDesc = strErrorDesc.substring(strErrorDesc.lastIndexOf(sqlErrorCode)+sqlErrorCode.length()+1, strErrorDesc.length());
				if(strErrorDesc.indexOf("ORA-06512:") >= 0){
					strErrorDesc = strErrorDesc.substring(0,strErrorDesc.indexOf("ORA-06512:"));
				}
			}
		}
		return strErrorDesc;
	}
	protected RuntimeCustomException buildRuntimeCustomException(ExceptionCode rObject){
		RuntimeCustomException lException = new RuntimeCustomException(rObject);
		return lException;
	}
	/**
	  * This method used to get the status of the Build Module
	  *
	  * @param String Service Name
	  * @returns String The running status of Build Module
	*/
	protected String getBuildModuleStatus(String country, String leBook){
		int lockCount = 0; 
		
	   	StringBuffer strBufApprove =  new StringBuffer("Select count(LOCK_STATUS) STATUS_COUNT " +
				"FROM VISION_LOCKING " +
				"WHERE LOCK_STATUS = 'Y' " +
				" AND SERVICE_NAME = ?" +
				" AND COUNTRY = ?" +
				" AND LE_BOOK = ?");
	   	
	   	StringBuffer defaultQuery = new StringBuffer(" Select count(LOCK_STATUS) STATUS_COUNT FROM VISION_LOCKING WHERE LOCK_STATUS = 'Y'  " +
	   			"AND SERVICE_NAME = ? AND COUNTRY = ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='DEFAULT_COUNTRY'),'NG') "+
	   			"AND LE_BOOK = ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='DEFAULT_LEBOOK'),'01')");
		try
		{

			if(ValidationUtil.isValid(country) && ValidationUtil.isValid(leBook)){
				Object objParams[] = new Object[3];
				objParams[0] = getServiceName();
				objParams[1] = country;
				objParams[2] = leBook;
				lockCount = getJdbcTemplate().queryForInt(strBufApprove.toString(),objParams);
			}else{
				Object objParams[] = new Object[1];
				objParams[0] = getServiceDesc();
				lockCount = getJdbcTemplate().queryForInt(defaultQuery.toString(),objParams);
			}
			if (lockCount > 0)
				return "RUNNING";
	
			return "NOT-RUNNING";
		}catch(Exception ex){
			ex.printStackTrace();
			return "NOT-RUNNING";
		}
	}
	public String removeDescLeBook(String promptString) {
		if (ValidationUtil.isValid(promptString)) {
			return promptString.substring(0,
					promptString.indexOf("-") > 0 ? promptString.indexOf("-") - 1 : promptString.length());
		} else
			return promptString;
	}
	public Map<String, List> getRestrictionTree() throws DataAccessException {
		String sql = "select MACROVAR_NAME,TAG_NAME, DISPLAY_NAME, MACROVAR_DESC from MACROVAR_TAGGING where MACROVAR_TYPE = 'DATA_RESTRICTION' order by MACROVAR_NAME, TAG_NO";
		return getJdbcTemplate().query(sql, new ResultSetExtractor<Map<String, List>>() {
			@Override
			public Map<String, List> extractData(ResultSet rs) throws SQLException, DataAccessException {
				Map<String, List> returnMap = new HashMap<String, List>();
				while (rs.next()) {
					if (returnMap.get(rs.getString("MACROVAR_NAME")) == null) {
						List<String> tagList = new ArrayList<String>();
						tagList.add(rs.getString("TAG_NAME"));
						returnMap.put(rs.getString("MACROVAR_NAME"), tagList);
					} else {
						List<String> tagList = returnMap.get(rs.getString("MACROVAR_NAME"));
						tagList.add(rs.getString("TAG_NAME"));
						returnMap.put(rs.getString("MACROVAR_NAME"), tagList);
					}
				}
				return returnMap;
			}
		});
	}
	public String getVisionDynamicHashVariable(String variableName) {
		try {
			String sql = "select VARIABLE_SCRIPT from vision_dynamic_hash_var where VARIABLE_NAME = 'VU_RESTRICTION_"
					+ variableName + "'";
			return getJdbcTemplate().queryForObject(sql, String.class);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	public String getServerCredentials(String enironmentVariable, String node, String columnName) {
		String sql = "SELECT " + columnName + " FROM VISION_NODE_CREDENTIALS WHERE SERVER_ENVIRONMENT='"
				+ enironmentVariable + "' AND NODE_NAME='" + node + "'";
		return getJdbcTemplate().queryForObject(sql, String.class);
	}
}