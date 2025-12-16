package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KriDefinitionsDetVb;
import com.vision.vb.KriDefinitionsVb;
import com.vision.vb.NumSubTabVb;

public class KriDefinitionsDetDao extends AbstractDao<KriDefinitionsDetVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KriDefinitionsDetVb kriDefinitionsDetVb = new KriDefinitionsDetVb();
				kriDefinitionsDetVb.setId(rs.getString("ID"));
				kriDefinitionsDetVb.setRecordDate(rs.getString("RECORDDATE"));
				if(rs.getString("AMOUNT")!=null)
					kriDefinitionsDetVb.setAmount(rs.getString("AMOUNT"));
				if(rs.getString("BENCHMARK")!=null)
					kriDefinitionsDetVb.setBenchMark(rs.getString("BENCHMARK"));
				kriDefinitionsDetVb.setVariableId(rs.getString("VARIABLEID"));
				kriDefinitionsDetVb.setKriId(rs.getString("KRIID"));
				kriDefinitionsDetVb.setKridetailStatusNt(rs.getInt("KRIDETAILS_STATUS_NT"));
				kriDefinitionsDetVb.setKridetailStatus(rs.getInt("KRIDETAILS_STATUS"));
				kriDefinitionsDetVb.setDbStatus(rs.getInt("KRIDETAILS_STATUS"));
				kriDefinitionsDetVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kriDefinitionsDetVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kriDefinitionsDetVb.setMaker(rs.getLong("MAKER"));
				kriDefinitionsDetVb.setVerifier(rs.getLong("VERIFIER"));
				kriDefinitionsDetVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kriDefinitionsDetVb.setDateCreation(rs.getString("DATE_CREATION"));
				kriDefinitionsDetVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return kriDefinitionsDetVb;
			}
		};
		return mapper;
	}
	public List<KriDefinitionsDetVb> getQueryResults(KriDefinitionsDetVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select ID,Format(RECORDDATE,'DD-MM-RRRR') RECORDDATE, "
				+ "RTRIM(LTRIM(format(AMOUNT,'N6'))) AMOUNT,RTRIM(LTRIM(format(BENCHMARK,'N6'))) BENCHMARK,VARIABLEID, KRIID," +
				" KRIDETAILS_STATUS_NT,KRIDETAILS_STATUS,"+
				" RECORD_INDICATOR_NT," +
				" RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS,MAKER,VERIFIER"+
				" From KRIDETAILS ");
		try
		{
			if (ValidationUtil.isValid(dObj.getId())){
				params.addElement(dObj.getId());
				CommonUtils.addToQuery("ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAmount())){
				params.addElement(dObj.getAmount());
				CommonUtils.addToQuery("AMOUNT = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBenchMark())){
				params.addElement(dObj.getBenchMark());
				CommonUtils.addToQuery("BENCHMARK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getVariableId()) && !"-1".equalsIgnoreCase(dObj.getVariableId())){
				params.addElement(dObj.getVariableId());
				CommonUtils.addToQuery("VARIABLEID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKriId()) && !"-1".equalsIgnoreCase(dObj.getKriId())){
				params.addElement(dObj.getKriId());
				CommonUtils.addToQuery("KRIID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRecordDate())){
				params.addElement(dObj.getRecordDate());
				CommonUtils.addToQuery("RECORDDATE = Format(?,'DD-MM-RRRR')", strBufApprove);
			}
			String orderBy=" Order By ID ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public int getMaxId(){
		int maxId = 0;
		String strQueryAppr = new String("SELECT MAX(ID) FROM KRIDETAILS");
		maxId = getJdbcTemplate().queryForInt(strQueryAppr);
		return maxId;
	}
	public List<KriDefinitionsDetVb> getQueryResults(KriDefinitionsDetVb dObj, int intStatus){
		setServiceDefaults();
		List<KriDefinitionsDetVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQueryAppr = new String("Select ID,Format(RECORDDATE,'DD-MM-RRRR') RECORDDATE, "
				+ "RTRIM(LTRIM(format(AMOUNT,'N6'))) AMOUNT, RTRIM(LTRIM(format(BENCHMARK,'N6'))) BENCHMARK, VARIABLEID, KRIID," +
				" KRIDETAILS_STATUS_NT,KRIDETAILS_STATUS,"+
				" RECORD_INDICATOR_NT," +
				" RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS,MAKER,VERIFIER"+
			" From KRIDETAILS " + 
			"Where ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getId());
	
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public List<KriDefinitionsDetVb> getQueryResultsByPatent(KriDefinitionsDetVb dObj, int intStatus){
		setServiceDefaults();
		List<KriDefinitionsDetVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQueryAppr = new String("Select ID, ID, Format(RECORDDATE,'DD-MM-RRRR') RECORDDATE, "
				+ "RTRIM(LTRIM(format(AMOUNT,'N6'))) AMOUNT, RTRIM(LTRIM(format(BENCHMARK,'N6'))) BENCHMARK, VARIABLEID, KRIID " +
				" KRIDETAILS_STATUS_NT,KRIDETAILS_STATUS,"+
				" RECORD_INDICATOR_NT," +
				" RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS,MAKER,VERIFIER"+
			" From KRIDETAILS " + 
			"Where KRIID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getKriId());
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected String getAuditString(KriDefinitionsDetVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getRecordDate());
		strAudit.append("!|#");
		strAudit.append(vObject.getAmount());
		strAudit.append("!|#");
		strAudit.append(vObject.getVariableId());
		strAudit.append("!|#");
		strAudit.append(vObject.getKriId());
		strAudit.append("!|#");
		strAudit.append(vObject.getBenchMark());
		strAudit.append("!|#");
		strAudit.append(vObject.getKridetailStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getKridetailStatus());  
	  strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator()== -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected List<KriDefinitionsDetVb> selectApprovedRecord(KriDefinitionsDetVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}	
	public int doInsertionAppr(KriDefinitionsDetVb vObject){
		String query = "Insert Into KRIDETAILS ( ID, RECORDDATE, AMOUNT, BENCHMARK, VARIABLEID, KRIID,"+
			" KRIDETAILS_STATUS_NT, KRIDETAILS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			" Values (?, TO_DATE(?,'dd-MM-yyyy'), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getId(), vObject.getRecordDate() , vObject.getAmount(), vObject.getBenchMark(), vObject.getVariableId() , vObject.getKriId(),
				vObject.getKridetailStatusNt(), vObject.getKridetailStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}	
	public int doUpdateAppr(KriDefinitionsDetVb vObject){
		String query = "Update KRIDETAILS Set RECORDDATE = TO_DATE(?,'dd-MM-yyyy'), AMOUNT = ?, BENCHMARK = ? , VARIABLEID =  ?, KRIID =  ?,"
				+ "KRIDETAILS_STATUS=?, RECORD_INDICATOR=?, MAKER=?, VERIFIER=?, INTERNAL_STATUS=?, DATE_LAST_MODIFIED=CONVERT(GetDate(), 'dd-MM-yyyy HH:mm:ss'), DATE_CREATION= CONVERT(GetDate(), 'dd-MM-yyyy HH:mm:ss')"
				+ " Where ID = ?";
		Object[] args = {vObject.getRecordDate() , vObject.getAmount(), vObject.getBenchMark(), vObject.getVariableId() , vObject.getKriId() ,
				vObject.getKridetailStatus(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteAppr(KriDefinitionsDetVb vObject){
		String query = "Update KRIDETAILS SET KRIDETAILS_STATUS =? Where ID = ?";
		Object[] args = {vObject.getKridetailStatus(),vObject.getId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(KriDefinitionsDetVb vObject) throws RuntimeCustomException {
		List<KriDefinitionsDetVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setId(""+(getMaxId()+1));
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(KriDefinitionsDetVb vObject) throws RuntimeCustomException  {
		List<KriDefinitionsDetVb> collTemp = null;
		KriDefinitionsDetVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());		
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<KriDefinitionsDetVb>)collTemp).get(0);
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(KriDefinitionsDetVb vObject) throws RuntimeCustomException {
		List<KriDefinitionsDetVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		KriDefinitionsDetVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());		
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		vObjectlocal = ((ArrayList<KriDefinitionsDetVb>)collTemp).get(0);
		vObject.setKridetailStatus(Constants.PASSIVATE);
		retVal = doDeleteAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			setStatus(vObjectlocal, Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}	
	public List<NumSubTabVb> getComboData(String pTableName) throws DataAccessException {
		String sql = "select ID, TITLE FROM "+pTableName;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				NumSubTabVb numSubTabVb = new NumSubTabVb();
				numSubTabVb.setNumSubTab(rs.getInt("ID"));
				numSubTabVb.setDescription(rs.getString("TITLE"));
				return numSubTabVb;
			}
		};
		List<NumSubTabVb> commonVbs = getJdbcTemplate().query(sql, mapper);
		return commonVbs;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "KRIDefinitionsDetsils";
		serviceDesc = "KRI Definition Detsils";
		tableName = "KRIDETAILS";
		childTableName = "KRIDETAILS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
