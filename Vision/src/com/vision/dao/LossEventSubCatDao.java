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
import com.vision.vb.LossEventSubCatVb;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.SelfAppraisalReviewVb;

public class LossEventSubCatDao extends AbstractDao<LossEventSubCatVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LossEventSubCatVb lossEventSubCatVb = new LossEventSubCatVb();
				lossEventSubCatVb.setTitle(rs.getString("TITLE"));
				if(ValidationUtil.isValid(lossEventSubCatVb.getTitle())){
					lossEventSubCatVb.setTitle(lossEventSubCatVb.getTitle().trim());
					lossEventSubCatVb.setTitle(lossEventSubCatVb.getTitle().replaceAll("\n", ""));
				}
				lossEventSubCatVb.setId(rs.getInt("ID"));
				lossEventSubCatVb.setShortCode(rs.getString("SHORTCODE"));
				lossEventSubCatVb.setCategoryId(rs.getString("LOSSCATGID"));
				lossEventSubCatVb.setCategoryDesc(rs.getString("CATEGORYDESC"));
				lossEventSubCatVb.setStatusNt(rs.getInt("LOSSEVENTSUBCATEGORY_STATUS_NT"));
				lossEventSubCatVb.setStatus(rs.getInt("LOSSEVENTSUBCATEGORY_STATUS"));
				lossEventSubCatVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lossEventSubCatVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lossEventSubCatVb.setMaker(rs.getLong("MAKER"));
				lossEventSubCatVb.setVerifier(rs.getLong("VERIFIER"));
				lossEventSubCatVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lossEventSubCatVb.setDateCreation(rs.getString("DATE_CREATION"));
				lossEventSubCatVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return lossEventSubCatVb;
			}
		};
		return mapper;
	}

	public List<LossEventSubCatVb> getQueryResults(LossEventSubCatVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.TITLE,TAppr.ID,TAppr.SHORTCODE,TAppr.LOSSCATGID,(SELECT TITLE FROM LOSSEVENTCATEGORY WHERE TAppr.LOSSCATGID = ID) AS CATEGORYDESC,"+
				" TAppr.LOSSEVENTSUBCATEGORY_STATUS_NT, TAppr.LOSSEVENTSUBCATEGORY_STATUS," +
			    " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
			    " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			    " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				" From LOSSEVENTSUBCATEGORY TAppr");

		String strWhereNotExists = new String(" ");

		StringBuffer strBufPending = new StringBuffer("Select TAppr.TITLE,TAppr.ID,TAppr.SHORTCODE,TAppr.LOSSCATGID,(SELECT TITLE FROM LOSSEVENTCATEGORY WHERE TAppr.LOSSCATGID = ID) AS CATEGORYDESC From LOSSEVENTSUBCATEGORY TAppr"); 

		try
		{
			if (ValidationUtil.isValid(dObj.getTitle()))
			{
				params.addElement("%" + dObj.getTitle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.TITLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TAppr.TITLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getShortCode()))
			{
				params.addElement("%" + dObj.getShortCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SHORTCODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TAppr.SHORTCODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCategoryId()))
			{
				params.addElement("%" + dObj.getCategoryId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LOSSCATGID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TAppr.LOSSCATGID) like ?", strBufPending);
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

	public List<LossEventSubCatVb> getQueryResultsForReview(LossEventSubCatVb dObj, int intStatus){

		List<LossEventSubCatVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.TITLE,TAppr.ID,TAppr.SHORTCODE,TAppr.LOSSCATGID,(SELECT TITLE FROM LOSSEVENTCATEGORY WHERE TAppr.LOSSCATGID = ID) AS CATEGORYDESC,"+
				" TAppr.LOSSEVENTSUBCATEGORY_STATUS_NT, TAppr.LOSSEVENTSUBCATEGORY_STATUS," +
			    " TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
			    " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			    " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				" From LOSSEVENTSUBCATEGORY TAppr where TAppr.ID = ?");

		StringBuffer strQueryPend = new StringBuffer("Select TAppr.TITLE,TAppr.ID,TAppr.SHORTCODE,TAppr.LOSSCATGID,(SELECT TITLE FROM LOSSEVENTCATEGORY WHERE TAppr.LOSSCATGID = ID) AS CATEGORYDESC From LOSSEVENTSUBCATEGORY TAppr where TAppr.ID = ?");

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
	protected List<LossEventSubCatVb> selectApprovedRecord(LossEventSubCatVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LossEventSubCatVb> doSelectPendingRecord(LossEventSubCatVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "LossEventSubCategory";
		serviceDesc = "Loss Event Sub Category";
		tableName = "LOSSEVENTSUBCATEGORY";
		childTableName = "LOSSEVENTSUBCATEGORY"; 
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(LossEventSubCatVb records){return records.getStatus();}

	@Override
	protected void setStatus(LossEventSubCatVb vObject,int status){vObject.setStatus(status);}

	@Override
	protected int doInsertionAppr(LossEventSubCatVb vObject){
		String query = "Insert Into LOSSEVENTSUBCATEGORY(ID, TITLE, SHORTCODE, LOSSCATGID,DATE_CREATION,DATE_LAST_MODIFIED,RECORD_INDICATOR_NT, "+
			 " RECORD_INDICATOR,LOSSEVENTSUBCATEGORY_STATUS_NT,LOSSEVENTSUBCATEGORY_STATUS,"+
			 " MAKER, VERIFIER, INTERNAL_STATUS) "+
			 " Values (?, ?, ?, ?,GetDate(),GetDate(),?,?,?,?,?,?,?)";

		Object args[] = {vObject.getId(),vObject.getTitle(), vObject.getShortCode(),vObject.getCategoryId(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getStatusNt(),vObject.getStatus(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(LossEventSubCatVb vObject){
		String query = "Update LOSSEVENTSUBCATEGORY Set TITLE = ?, SHORTCODE = ?, LOSSCATGID = ?,DATE_CREATION= GetDate() ,"+              
		" DATE_LAST_MODIFIED= GetDate() ,LOSSEVENTSUBCATEGORY_STATUS_NT = ?, LOSSEVENTSUBCATEGORY_STATUS = ?, "+
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ? Where ID = ? ";

		Object args[] = {vObject.getTitle(),vObject.getShortCode(),vObject.getCategoryId(),vObject.getStatusNt(),vObject.getStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(LossEventSubCatVb vObject){
		String query = "Delete From LOSSEVENTSUBCATEGORY Where ID = ? " ;

		Object args[] = {vObject.getId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(LossEventSubCatVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " LOSSEVENTSUBCATEGORY:" + vObject.getTitle();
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
	public int getMaxOfId() throws DataAccessException {
		String sql = "SELECT MAX(ID) FROM LOSSEVENTSUBCATEGORY";
		int i = getJdbcTemplate().queryForInt(sql);
		return i;
	}
	@Override
	protected String getAuditString(LossEventSubCatVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getTitle().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getShortCode().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getCategoryId().trim());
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
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(LossEventSubCatVb vObject) throws RuntimeCustomException {
		List<LossEventSubCatVb> collTemp = null;
		LossEventSubCatVb vObjectlocal = null;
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
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(LossEventSubCatVb vObject) throws RuntimeCustomException  {
		List<LossEventSubCatVb> collTemp = null;
		LossEventSubCatVb vObjectlocal = null;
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
		vObjectlocal = ((ArrayList<LossEventSubCatVb>)collTemp).get(0);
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
	protected ExceptionCode doDeleteApprRecordForNonTrans(LossEventSubCatVb vObject) throws RuntimeCustomException {
		List<LossEventSubCatVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		LossEventSubCatVb vObjectlocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		vObjectlocal = ((ArrayList<LossEventSubCatVb>)collTemp).get(0);
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		retVal = doDeleteAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(null,vObject);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(retVal);
		return exceptionCode;
	}*/
	
}
