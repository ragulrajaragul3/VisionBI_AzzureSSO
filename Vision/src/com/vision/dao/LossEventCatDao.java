package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.LossEventCatVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionVariablesVb;

public class LossEventCatDao extends AbstractDao<LossEventCatVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LossEventCatVb lossEventCatVb = new LossEventCatVb();
				lossEventCatVb.setTitle(rs.getString("TITLE"));
				lossEventCatVb.setId(rs.getInt("ID"));
				lossEventCatVb.setShortCode(rs.getString("SHORTCODE"));
				lossEventCatVb.setMinAmount(rs.getString("MINAMOUNT"));
				lossEventCatVb.setMaxAmount(rs.getString("MAXAMOUNT"));
				lossEventCatVb.setMinNoOfEvents(rs.getString("MINNUMBEROFEVENTS"));
				lossEventCatVb.setMaxNoOfEvents(rs.getString("MAXNUMBEROFEVENTS"));
				lossEventCatVb.setStatusNt(rs.getInt("LOSSEVENTCATEGORY_STATUS_NT"));
				lossEventCatVb.setStatus(rs.getInt("LOSSEVENTCATEGORY_STATUS"));
				lossEventCatVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lossEventCatVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lossEventCatVb.setMaker(rs.getLong("MAKER"));
				lossEventCatVb.setVerifier(rs.getLong("VERIFIER"));
				lossEventCatVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lossEventCatVb.setDateCreation(rs.getString("DATE_CREATION"));
				lossEventCatVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return lossEventCatVb;
			}
		};
		return mapper;
	}

	public List<LossEventCatVb> getQueryResults(LossEventCatVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.TITLE,TAppr.ID, " + 
			" TAppr.SHORTCODE,TRIM(Format(TAppr.MINAMOUNT,'9,999,999,999,999,999,999.999999')) AS MINAMOUNT,"+
			" TRIM(Format(TAppr.MAXAMOUNT,'9,999,999,999,999,999,999.999999')) AS MAXAMOUNT," + 
			" TAppr.MINNUMBEROFEVENTS,TAppr.MAXNUMBEROFEVENTS,"+
			" TAppr.LOSSEVENTCATEGORY_STATUS_NT, TAppr.LOSSEVENTCATEGORY_STATUS," +
		    " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
		    " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
		    " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
			" From LOSSEVENTCATEGORY TAppr");

		String strWhereNotExists = new String(" ");

		StringBuffer strBufPending = new StringBuffer("Select TAppr.TITLE, TAppr.ID," + 
			"TAppr.SHORTCODE,TAppr.MINAMOUNT,TAppr.MAXAMOUNT, " + 
			"TAppr.MINNUMBEROFEVENTS,TAppr.MAXNUMBEROFEVENTS From LOSSEVENTCATEGORY TAppr");

		try
		{
			if (ValidationUtil.isValid(dObj.getTitle()))
			{
				params.addElement("%" + dObj.getTitle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.TITLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TITLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getShortCode()))
			{
				params.addElement("%" + dObj.getShortCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SHORTCODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SHORTCODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMinAmount()))
			{
				params.addElement(dObj.getMinAmount());
				CommonUtils.addToQuery("TAppr.MINAMOUNT = RTRIM(LTRIM(format(?,'N6'))) ", strBufApprove);
				CommonUtils.addToQuery("TPend.MINAMOUNT = RTRIM(LTRIM(format(?,'N6'))) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaxAmount()))
			{
				params.addElement(dObj.getMaxAmount());
				CommonUtils.addToQuery("TAppr.MAXAMOUNT = RTRIM(LTRIM(format(?,'N6'))) ", strBufApprove);
				CommonUtils.addToQuery("TPend.MAXAMOUNT = RTRIM(LTRIM(format(?,'N6'))) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMinNoOfEvents()))
			{
				params.addElement(dObj.getMinNoOfEvents());
				CommonUtils.addToQuery("TAppr.MINNUMBEROFEVENTS = RTRIM(LTRIM(format(?,'N6'))) ", strBufApprove);
				CommonUtils.addToQuery("TPend.MINNUMBEROFEVENTS = RTRIM(LTRIM(format(?,'N6'))) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaxNoOfEvents()))
			{
				params.addElement(dObj.getMaxNoOfEvents());
				CommonUtils.addToQuery("TAppr.MINNUMBEROFEVENTS = RTRIM(LTRIM(format(?,'N6'))) ", strBufApprove);
				CommonUtils.addToQuery("TPend.MINNUMBEROFEVENTS = RTRIM(LTRIM(format(?,'N6'))) ", strBufPending);
			}
			String orderBy = " Order By TITLE";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}

	public List<LossEventCatVb> getQueryResultsForReview(LossEventCatVb dObj, int intStatus){

		List<LossEventCatVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.TITLE,TAppr.ID, " + 
			"TAppr.SHORTCODE,TAppr.MINAMOUNT,TAppr.MAXAMOUNT, " + 
			"TAppr.MINNUMBEROFEVENTS,TAppr.MAXNUMBEROFEVENTS,"+
			" TAppr.LOSSEVENTCATEGORY_STATUS_NT, TAppr.LOSSEVENTCATEGORY_STATUS," +
		    " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
		    " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
		    " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
			" From LOSSEVENTCATEGORY TAppr Where TAppr.ID = ?");

		StringBuffer strQueryPend = new StringBuffer("Select TAppr.TITLE,TAppr.ID, " + 
			"TAppr.SHORTCODE,TAppr.MINAMOUNT,TAppr.MAXAMOUNT, " + 
			"TAppr.MINNUMBEROFEVENTS,TAppr.MAXNUMBEROFEVENTS From LOSSEVENTCATEGORY TAppr Where TAppr.ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getId());	//[ID]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	@Override
	protected List<LossEventCatVb> selectApprovedRecord(LossEventCatVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LossEventCatVb> doSelectPendingRecord(LossEventCatVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "LossEventCategory";
		serviceDesc = "Loss Event Category";
		tableName = "LOSSEVENTCATEGORY";
		childTableName = "LOSSEVENTCATEGORY"; 
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(LossEventCatVb records){return records.getStatus();}

	@Override
	protected void setStatus(LossEventCatVb vObject,int status){vObject.setStatus(status);}

	@Override
	protected int doInsertionAppr(LossEventCatVb vObject){
		String query = "Insert Into LOSSEVENTCATEGORY( " + 
		"ID, TITLE, SHORTCODE, MINAMOUNT, MAXAMOUNT, " + 
			" MINNUMBEROFEVENTS, MAXNUMBEROFEVENTS,DATE_CREATION,DATE_LAST_MODIFIED,RECORD_INDICATOR_NT, "+
			 " RECORD_INDICATOR,LOSSEVENTCATEGORY_STATUS_NT,LOSSEVENTCATEGORY_STATUS,"+
			  " MAKER, VERIFIER, INTERNAL_STATUS) " + 
			" Values (?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate(),?,?,?,?,?,?,?)";

		Object args[] = {vObject.getId(),vObject.getTitle(), vObject.getShortCode(),
			 vObject.getMinAmount(), vObject.getMaxAmount(), vObject.getMinNoOfEvents(),
			 vObject.getMaxNoOfEvents(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getStatusNt(),
			 vObject.getStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(LossEventCatVb vObject){
		String query = "Update LOSSEVENTCATEGORY Set " + 
		"TITLE = ?, SHORTCODE = ?, MINAMOUNT = ?, MAXAMOUNT = ?, " + 
		" MINNUMBEROFEVENTS = ?, MAXNUMBEROFEVENTS = ? ,DATE_CREATION= CONVERT(GetDate(), 'dd-MM-yyyy HH:mm:ss') ,"+              
		" DATE_LAST_MODIFIED= CONVERT(GetDate(), 'dd-MM-yyyy HH:mm:ss') ,LOSSEVENTCATEGORY_STATUS_NT = ?, LOSSEVENTCATEGORY_STATUS = ?, "+
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ? Where ID = ? ";

		Object args[] = {vObject.getTitle(),vObject.getShortCode(), vObject.getMinAmount(),
		 vObject.getMaxAmount(), vObject.getMinNoOfEvents(), vObject.getMaxNoOfEvents(),vObject.getStatusNt(),vObject.getStatus(),
		 vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
		 vObject.getId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(LossEventCatVb vObject){
		String query = "Delete From LOSSEVENTCATEGORY Where " + 
		"ID = ? " ;

		Object args[] = {vObject.getId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(LossEventCatVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " LOSSEVENTCATEGORY:" + vObject.getTitle();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(LossEventCatVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getTitle().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getShortCode().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getMinAmount().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaxAmount().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getMinNoOfEvents().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaxNoOfEvents().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getStatusNt());
		strAudit.append("!|#");
		if(vObject.getStatus()== -1)
			vObject.setStatus(0);
		strAudit.append(vObject.getStatus());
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
	public int getMaxOfId() throws DataAccessException {
		String sql = "SELECT MAX(ID) FROM LOSSEVENTCATEGORY";
		int i = getJdbcTemplate().queryForInt(sql);
		return i;
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(LossEventCatVb vObject) throws RuntimeCustomException {
		List<LossEventCatVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		int maxValId  = 0;
			maxValId = getMaxOfId();	
		vObject.setId(maxValId + 1);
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(LossEventCatVb vObject) throws RuntimeCustomException  {
		List<LossEventCatVb> collTemp = null;
		LossEventCatVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<LossEventCatVb>)collTemp).get(0);
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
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
	/*@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(LossEventCatVb vObject) throws RuntimeCustomException {
		List<LossEventCatVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		LossEventCatVb vObjectlocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		vObjectlocal = ((ArrayList<LossEventCatVb>)collTemp).get(0);
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		vObjectlocal.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
//		setStatus(vObject, Constants.PASSIVATE);
		setStatus(vObjectlocal, Constants.PASSIVATE);
		vObjectlocal.setVerifier(getIntCurrentUserId());
		vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
		retVal = doUpdateAppr(vObjectlocal);
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		retVal = doDeleteAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = writeAuditLog(null, vObject);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}*/
}
