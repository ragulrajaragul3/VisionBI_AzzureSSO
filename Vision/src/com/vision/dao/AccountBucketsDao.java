package com.vision.dao;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.PropertyResourceBundle;
import java.util.ResourceBundle;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountBucketsVb;

public class AccountBucketsDao extends AbstractDao<AccountBucketsVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountBucketsVb accountBucketsVb = new AccountBucketsVb();
				accountBucketsVb.setAcBucketApplicationCode(Integer.parseInt(rs.getString(1))); 
				return accountBucketsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountBucketsVb accountBucketsVb = new AccountBucketsVb();
				accountBucketsVb.setAcBucketCode(rs.getString("AC_BUCKET_CODE"));
				accountBucketsVb.setAcBucketApplicationCodeNt(rs.getInt("AC_BUCKET_APPLICATION_CODE_NT"));
				accountBucketsVb.setAcBucketApplicationCode(rs.getInt("AC_BUCKET_APPLICATION_CODE"));
				accountBucketsVb.setAcBucketDescription(rs.getString("AC_BUCKET_DESCRIPTION"));
				accountBucketsVb.setAmountStart(rs.getString("AMOUNT_START"));
				accountBucketsVb.setAmountEnd(rs.getString("AMOUNT_END"));
				accountBucketsVb.setAcBucketStatusNt(rs.getInt("AC_BUCKET_STATUS_NT"));
				accountBucketsVb.setAcBucketStatus(rs.getInt("AC_BUCKET_STATUS"));
				accountBucketsVb.setDbStatus(rs.getInt("AC_BUCKET_STATUS"));
				accountBucketsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				accountBucketsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				accountBucketsVb.setMaker(rs.getLong("MAKER"));
				accountBucketsVb.setVerifier(rs.getLong("VERIFIER"));
				accountBucketsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				accountBucketsVb.setDateCreation(rs.getString("DATE_CREATION"));
				accountBucketsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return accountBucketsVb;
			}
		};
		return mapper;
	}
	public List<AccountBucketsVb> getQueryPopupResults(AccountBucketsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select distinct TAppr.AC_BUCKET_APPLICATION_CODE " +
				" From ACCOUNT_BUCKETS TAppr JOIN NUM_SUB_TAB NST on NST.NUM_SUB_TAB = TAppr.AC_BUCKET_APPLICATION_CODE ");
			String strWhereNotExists = new String( " Not Exists (Select 'X' From ACCOUNT_BUCKETS_PEND TPend" +
				" Where TPend.AC_BUCKET_APPLICATION_CODE = TAppr.AC_BUCKET_APPLICATION_CODE And TPend.AC_BUCKET_CODE = TAppr.AC_BUCKET_CODE) ");
			StringBuffer strBufPending = new StringBuffer("Select distinct TPend.AC_BUCKET_APPLICATION_CODE " +
				" From ACCOUNT_BUCKETS_PEND TPend JOIN NUM_SUB_TAB NST on NST.NUM_SUB_TAB = TPend.AC_BUCKET_APPLICATION_CODE ");
		try
		{
			
			//check if the column [AC_BUCKET_APPLICATION_CODE] should be included in the query
			if (dObj.getAcBucketApplicationCode() != -1)
			{
				params.addElement(new Integer(dObj.getAcBucketApplicationCode()));
				CommonUtils.addToQuery("TAppr.AC_BUCKET_APPLICATION_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AC_BUCKET_APPLICATION_CODE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAcBucketCode()))
			{
				params.addElement("%"+dObj.getAcBucketCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.AC_BUCKET_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AC_BUCKET_CODE) like ?", strBufPending);
			}

			if (dObj.getAcBucketStatus() != -1)
			{
				params.addElement(new Integer(dObj.getAcBucketStatus()));
				CommonUtils.addToQuery("TAppr.AC_BUCKET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AC_BUCKET_STATUS = ?", strBufPending);
			}
			
			//check if the column [AC_BUCKET_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getAcBucketDescription()))
			{
				params.addElement("%"+ dObj.getAcBucketDescription().toUpperCase() +"%");
				CommonUtils.addToQuery("UPPER(TAppr.AC_BUCKET_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AC_BUCKET_DESCRIPTION) LIKE ?", strBufPending);
			}
	
			//check if the column [AMOUNT_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getAmountStart()))
			{
				params.addElement(dObj.getAmountStart().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AMOUNT_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AMOUNT_START = ?", strBufPending);
			}
			//check if the column [AMOUNT_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getAmountEnd()))
			{
				params.addElement(dObj.getAmountEnd().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AMOUNT_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AMOUNT_END = ?", strBufPending);
			}
			CommonUtils.addToQuery("NST.NUM_TAB = ?", strBufApprove);
			CommonUtils.addToQuery("NST.NUM_TAB = ?", strBufPending);
			params.addElement(9);
			CommonUtils.addToQuery("NST.NUM_SUBTAB_STATUS = ?", strBufApprove);
			CommonUtils.addToQuery("NST. NUM_SUBTAB_STATUS = ?", strBufPending);
			params.addElement(0);

			//check if the column [RECORD_INDICATOR] should be included in the query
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
			String orderBy = " Order By AC_BUCKET_APPLICATION_CODE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
			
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

	public List<AccountBucketsVb> getQueryResults(AccountBucketsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove = new StringBuffer("Select TAppr.AC_BUCKET_APPLICATION_CODE_NT," +
			"TAppr.AC_BUCKET_APPLICATION_CODE, TAppr.AC_BUCKET_CODE," +
			"TAppr.AC_BUCKET_DESCRIPTION, RTRIM(LTRIM(format( TAppr.AMOUNT_START,'N5'))) AS AMOUNT_START," +
			"RTRIM(LTRIM(format( TAppr.AMOUNT_END,'N5'))) AS AMOUNT_END, TAppr.AC_BUCKET_STATUS_NT, TAppr.AC_BUCKET_STATUS," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ACCOUNT_BUCKETS TAppr");

		String strWhereNotExists = new String( "  Not Exists (Select 'X' From ACCOUNT_BUCKETS_PEND TPend" +
			" Where TPend.AC_BUCKET_APPLICATION_CODE = TAppr.AC_BUCKET_APPLICATION_CODE And TPend.AC_BUCKET_CODE = TAppr.AC_BUCKET_CODE) ");
		
		StringBuffer strBufPending = new StringBuffer("Select TPend.AC_BUCKET_APPLICATION_CODE_NT," +
			"TPend.AC_BUCKET_APPLICATION_CODE, TPend.AC_BUCKET_CODE," +
			"TPend.AC_BUCKET_DESCRIPTION, RTRIM(LTRIM(format( TPend.AMOUNT_START,'N5'))) AS AMOUNT_START," +
			"RTRIM(LTRIM(format( TPend.AMOUNT_END,'N5'))) AS AMOUNT_END, TPend.AC_BUCKET_STATUS_NT, TPend.AC_BUCKET_STATUS," +
			"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ACCOUNT_BUCKETS_PEND TPend ");

		try
		{
			
			params.addElement(dObj.getAcBucketApplicationCode());
			CommonUtils.addToQuery("TAppr.AC_BUCKET_APPLICATION_CODE = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.AC_BUCKET_APPLICATION_CODE = ?", strBufPending);
			if (ValidationUtil.isValid(dObj.getAcBucketCode()))
			{
				params.addElement("%"+dObj.getAcBucketCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.AC_BUCKET_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AC_BUCKET_CODE) like ?", strBufPending);
			}

			if (dObj.getAcBucketStatus() != -1)
			{
				params.addElement(new Integer(dObj.getAcBucketStatus()));
				CommonUtils.addToQuery("TAppr.AC_BUCKET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AC_BUCKET_STATUS = ?", strBufPending);
			}
			
			//check if the column [AC_BUCKET_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getAcBucketDescription()))
			{
				params.addElement("%"+ dObj.getAcBucketDescription().toUpperCase() +"%");
				CommonUtils.addToQuery("UPPER(TAppr.AC_BUCKET_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AC_BUCKET_DESCRIPTION) LIKE ?", strBufPending);
			}
	
			//check if the column [AMOUNT_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getAmountStart()))
			{
				params.addElement(dObj.getAmountStart().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AMOUNT_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AMOUNT_START = ?", strBufPending);
			}
			//check if the column [AMOUNT_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getAmountEnd()))
			{
				params.addElement(dObj.getAmountEnd().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AMOUNT_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AMOUNT_END = ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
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
			String orderBy = " Order By AC_BUCKET_APPLICATION_CODE, AC_BUCKET_CODE ";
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
	
	public List<AccountBucketsVb> getQueryResultsForReview(AccountBucketsVb dObj, int intStatus){

		List<AccountBucketsVb> collTemp = null;
		final int intKeyFieldsCount = 2;

		String strQueryAppr = new String("Select TAppr.AC_BUCKET_APPLICATION_CODE_NT, " +
				" TAppr.AC_BUCKET_APPLICATION_CODE, TAppr.AC_BUCKET_CODE," +
				" TAppr.AC_BUCKET_DESCRIPTION, RTRIM(LTRIM(format( TAppr.AMOUNT_START,'N5'))) AS AMOUNT_START," +
				" RTRIM(LTRIM(format( TAppr.AMOUNT_END,'N5'))) AS AMOUNT_END, TAppr.AC_BUCKET_STATUS_NT, TAppr.AC_BUCKET_STATUS," +
				" TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				" TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS," +
				" Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ACCOUNT_BUCKETS TAppr Where TAppr.AC_BUCKET_APPLICATION_CODE = ? AND TAppr.AC_BUCKET_CODE = ?");


		String strQueryPend = new String("Select TPend.AC_BUCKET_APPLICATION_CODE_NT," +
				"TPend.AC_BUCKET_APPLICATION_CODE, TPend.AC_BUCKET_CODE," +
				"TPend.AC_BUCKET_DESCRIPTION, RTRIM(LTRIM(format( TPend.AMOUNT_START,'N5'))) AS AMOUNT_START," +
				"RTRIM(LTRIM(format( TPend.AMOUNT_END,'N5'))) AS AMOUNT_END, TPend.AC_BUCKET_STATUS_NT, TPend.AC_BUCKET_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ACCOUNT_BUCKETS_PEND TPend  Where TPend.AC_BUCKET_APPLICATION_CODE = ? AND TPend.AC_BUCKET_CODE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getAcBucketApplicationCode());	//[AC_BUCKET_APPLICATION_CODE]
		objParams[1] = new String(dObj.getAcBucketCode());	//[AC_BUCKET_CODE]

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
			logger.error("Error: getQueryResultsForReview Exception :   ");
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
	protected List<AccountBucketsVb> selectApprovedRecord(AccountBucketsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<AccountBucketsVb> doSelectPendingRecord(AccountBucketsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "AccountBuckets";
		serviceDesc = CommonUtils.getResourceManger().getString("accountBuckets");
		tableName = "ACCOUNT_BUCKETS";
		childTableName = "ACCOUNT_BUCKETS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected int getStatus(AccountBucketsVb records){return records.getAcBucketStatus();}
	@Override
	protected void setStatus(AccountBucketsVb vObject,int status){vObject.setAcBucketStatus(status);}
	@Override
	protected int doInsertionAppr(AccountBucketsVb vObject){
		String query = "Insert Into ACCOUNT_BUCKETS ( AC_BUCKET_APPLICATION_CODE_NT, AC_BUCKET_APPLICATION_CODE, "+
		"AC_BUCKET_CODE, AC_BUCKET_DESCRIPTION, AMOUNT_START, AMOUNT_END, AC_BUCKET_STATUS_NT, "+
		"AC_BUCKET_STATUS, MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		Object[] args = { vObject.getAcBucketApplicationCodeNt(),vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode(), 
				vObject.getAcBucketDescription(),vObject.getAmountStart(),vObject.getAmountEnd(), vObject.getAcBucketStatusNt(),
				vObject.getAcBucketStatus(), vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(AccountBucketsVb vObject){
		String query = "Insert Into ACCOUNT_BUCKETS_PEND ( AC_BUCKET_APPLICATION_CODE_NT, AC_BUCKET_APPLICATION_CODE, "+
			"AC_BUCKET_CODE, AC_BUCKET_DESCRIPTION, AMOUNT_START, AMOUNT_END, AC_BUCKET_STATUS_NT, "+
			"AC_BUCKET_STATUS, MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		Object[] args = { vObject.getAcBucketApplicationCodeNt(),vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode(), 
				vObject.getAcBucketDescription(),vObject.getAmountStart(),vObject.getAmountEnd(), vObject.getAcBucketStatusNt(),
				vObject.getAcBucketStatus(), vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AccountBucketsVb vObject){
		String query = "Insert Into ACCOUNT_BUCKETS_PEND ( AC_BUCKET_APPLICATION_CODE_NT, AC_BUCKET_APPLICATION_CODE, "+
			"AC_BUCKET_CODE, AC_BUCKET_DESCRIPTION, AMOUNT_START, AMOUNT_END, AC_BUCKET_STATUS_NT, "+
			"AC_BUCKET_STATUS, MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getAcBucketApplicationCodeNt(),vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode(), 
				vObject.getAcBucketDescription(),vObject.getAmountStart(),vObject.getAmountEnd(), vObject.getAcBucketStatusNt(),
				vObject.getAcBucketStatus(), vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(AccountBucketsVb vObject){
		String query = "Update ACCOUNT_BUCKETS Set AC_BUCKET_APPLICATION_CODE_NT = ?, AC_BUCKET_DESCRIPTION = ?, "+
			"AMOUNT_START = ?, AMOUNT_END = ?, AC_BUCKET_STATUS_NT = ?, AC_BUCKET_STATUS = ?, "+
			"MAKER = ?, VERIFIER = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where AC_BUCKET_APPLICATION_CODE = ? AND AC_BUCKET_CODE = ?";
		Object[] args = { vObject.getAcBucketApplicationCodeNt(), vObject.getAcBucketDescription(),vObject.getAmountStart(),vObject.getAmountEnd(), 
				vObject.getAcBucketStatusNt(), vObject.getAcBucketStatus(), vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(AccountBucketsVb vObject){
		String query = "Update ACCOUNT_BUCKETS_PEND Set AC_BUCKET_APPLICATION_CODE_NT = ?, AC_BUCKET_DESCRIPTION = ?, "+
			"AMOUNT_START = ?, AMOUNT_END = ?, AC_BUCKET_STATUS_NT = ?, AC_BUCKET_STATUS = ?, "+
			"MAKER = ?, VERIFIER = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where AC_BUCKET_APPLICATION_CODE = ? AND AC_BUCKET_CODE = ?";
		Object[] args = {vObject.getAcBucketApplicationCodeNt(), vObject.getAcBucketDescription(),vObject.getAmountStart(),vObject.getAmountEnd(), 
				vObject.getAcBucketStatusNt(), vObject.getAcBucketStatus(), vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AccountBucketsVb vObject){
		String query = "Delete From ACCOUNT_BUCKETS Where AC_BUCKET_APPLICATION_CODE = ? AND AC_BUCKET_CODE = ?";
		Object[] args = {vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(AccountBucketsVb vObject){
		String query = "Delete From ACCOUNT_BUCKETS_PEND Where AC_BUCKET_APPLICATION_CODE = ? AND AC_BUCKET_CODE = ?";
		Object[] args = {vObject.getAcBucketApplicationCode(),vObject.getAcBucketCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AccountBucketsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + " AC_BUCKET_APPLICATION_CODE:" + vObject.getAcBucketApplicationCode();
			strErrMsg =  strErrMsg + " AC_BUCKET_CODE:" + vObject.getAcBucketCode();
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
	protected String getAuditString(AccountBucketsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getAcBucketApplicationCodeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAcBucketApplicationCode());
			strAudit.append("!|#");
			if(vObject.getAcBucketCode() != null)
				strAudit.append(vObject.getAcBucketCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAcBucketDescription() != null  && !vObject.getAcBucketDescription().equalsIgnoreCase(""))
				strAudit.append(vObject.getAcBucketDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAmountStart());
			strAudit.append("!|#");
			strAudit.append(vObject.getAmountEnd());
			strAudit.append("!|#");
			strAudit.append(vObject.getAcBucketStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAcBucketStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1){
			   vObject.setRecordIndicator(0);
			}
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
}