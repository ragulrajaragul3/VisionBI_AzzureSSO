package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinAdjDetailsVb;
import com.vision.vb.FinAdjHeadersVb;

public class FinAdjDetailsDao extends AbstractDao<FinAdjDetailsVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjDetailsVb finAdjDetailsVb = new FinAdjDetailsVb();
				return finAdjDetailsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjDetailsVb finAdjDetailsVb = new FinAdjDetailsVb();
				finAdjDetailsVb.setCountry(rs.getString("COUNTRY"));
				finAdjDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjDetailsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finAdjDetailsVb.setAdjSourceAt(rs.getInt("ADJ_SOURCE_AT"));
				finAdjDetailsVb.setAdjSource(rs.getString("ADJ_SOURCE"));
				finAdjDetailsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjDetailsVb.setAdjId(rs.getInt("ADJ_ID"));
				finAdjDetailsVb.setOverrideImbalance(rs.getString("OVERRIDE_IMBALANCE"));
				finAdjDetailsVb.setDbOverrideImbalance(rs.getString("OVERRIDE_IMBALANCE"));
				finAdjDetailsVb.setBatchTotalAmount(rs.getString("BATCH_TOTAL_AMOUNT"));
				finAdjDetailsVb.setDbBatchTotalAmount(rs.getString("BATCH_TOTAL_AMOUNT"));
				finAdjDetailsVb.setPostingsCount(rs.getInt("POSTINGS_COUNT"));
				finAdjDetailsVb.setDbPostingsCount(rs.getString("POSTINGS_COUNT"));
				finAdjDetailsVb.setValidationDate(rs.getString("VALIDATION_DATE"));
				finAdjDetailsVb.setPostedDate(rs.getString("POSTED_DATE"));
				finAdjDetailsVb.setFinAdjDetailsStatusNt(rs.getInt("FIN_ADJ_DETAILS_STATUS_NT"));
				finAdjDetailsVb.setFinAdjDetailsStatus(rs.getInt("FIN_ADJ_DETAILS_STATUS"));
				finAdjDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finAdjDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finAdjDetailsVb.setMaker(rs.getInt("MAKER"));
				finAdjDetailsVb.setVerifier(rs.getInt("VERIFIER"));
				finAdjDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finAdjDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finAdjDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return finAdjDetailsVb;
			}
		};
		return mapper;
	}

	public List<FinAdjDetailsVb> getQueryResults(FinAdjDetailsVb dObj){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.YEAR_MONTH,TAppr.ADJ_SOURCE_AT,TAppr.ADJ_SOURCE,TAppr.ADJ_REFERENCE,TAppr.ADJ_ID, " + 
			"TAppr.OVERRIDE_IMBALANCE,RTRIM(LTRIM(format(TAppr.BATCH_TOTAL_AMOUNT,'N2'))) as BATCH_TOTAL_AMOUNT ,TAppr.POSTINGS_COUNT,Format(TAppr.VALIDATION_DATE, " + 
			" 'dd-MM-yyyy') VALIDATION_DATE,Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TAppr.FIN_ADJ_DETAILS_STATUS_NT,TAppr.FIN_ADJ_DETAILS_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FIN_ADJ_DETAILS TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getYearMonth()))
			{
				params.addElement(dObj.getYearMonth());
				CommonUtils.addToQuery("TAppr.YEAR_MONTH = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjSource()))
			{
				params.addElement(dObj.getAdjSource());
				CommonUtils.addToQuery("TAppr.ADJ_SOURCE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjReference()))
			{
				params.addElement(dObj.getAdjReference());
				CommonUtils.addToQuery("TAppr.ADJ_REFERENCE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjId()) && dObj.getAdjId()!=0)
			{
				params.addElement(dObj.getAdjId());
				CommonUtils.addToQuery("TAppr.ADJ_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOverrideImbalance()))
			{
				params.addElement("%" + dObj.getOverrideImbalance().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OVERRIDE_IMBALANCE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBatchTotalAmount()))
			{
				params.addElement(dObj.getBatchTotalAmount());
				CommonUtils.addToQuery("TAppr.BATCH_TOTAL_AMOUNT = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getPostingsCount()) && dObj.getPostingsCount()!=0)
			{
				params.addElement(dObj.getPostingsCount());
				CommonUtils.addToQuery("TAppr.POSTINGS_COUNT = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getValidationDate()))
			{
				params.addElement(dObj.getValidationDate());
				CommonUtils.addToQuery("TAppr.VALIDATION_DATE = CONVERT(date, ?, 103)", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getPostedDate()))
			{
				params.addElement(dObj.getPostedDate());
				CommonUtils.addToQuery("TAppr.POSTED_DATE = CONVERT(date, ?, 103)", strBufApprove);
			}
			if (dObj.getFinAdjDetailsStatus() != -1)
			{
				params.addElement(dObj.getFinAdjDetailsStatus());
				CommonUtils.addToQuery("TAppr.FIN_ADJ_DETAILS_STATUS like ?", strBufApprove);
			}

			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE, ADJ_REFERENCE, ADJ_ID";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	
	public List<FinAdjDetailsVb> getQueryPopupResultsForPgn(FinAdjHeadersVb object){
		List<FinAdjDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 5;

		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
				"TAppr.ADJ_SOURCE, TAppr.ADJ_REFERENCE, TAppr.ADJ_ID," +
				"TAppr.OVERRIDE_IMBALANCE, TAppr.BATCH_TOTAL_AMOUNT," +
				"TAppr.POSTINGS_COUNT, Format(TAppr.VALIDATION_DATE, 'dd-MM-yyyy') VALIDATION_DATE," +
				"Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, TAppr.FIN_ADJ_DETAILS_STATUS_NT," +
				"TAppr.FIN_ADJ_DETAILS_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_DETAILS TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_SOURCE = ? AND TAppr.ADJ_REFERENCE = ? ");		

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(object.getCountry());	//[COUNTRY]
		objParams[1] = new String(object.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(object.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(object.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(object.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}
	public List<FinAdjDetailsVb> getQueryResultsForReview(FinAdjDetailsVb dObj, int intStatus){

		List<FinAdjDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.YEAR_MONTH,TAppr.ADJ_SOURCE_AT,TAppr.ADJ_SOURCE,TAppr.ADJ_REFERENCE,TAppr.ADJ_ID, " + 
			"TAppr.OVERRIDE_IMBALANCE,TAppr.BATCH_TOTAL_AMOUNT,TAppr.POSTINGS_COUNT,Format(TAppr.VALIDATION_DATE, " + 
			" 'dd-MM-yyyy') VALIDATION_DATE," +
			"Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TAppr.FIN_ADJ_DETAILS_STATUS_NT,TAppr.FIN_ADJ_DETAILS_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FIN_ADJ_DETAILS TAppr " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.YEAR_MONTH = ?  And TAppr.ADJ_SOURCE = ?  And TAppr.ADJ_REFERENCE = ?  And TAppr.ADJ_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		objParams[5] = new Integer(dObj.getAdjId());	//[ADJ_ID]
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<FinAdjDetailsVb> getActiveResults(FinAdjDetailsVb dObj){

		List<FinAdjDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
			"TAppr.ADJ_SOURCE, TAppr.ADJ_REFERENCE, TAppr.ADJ_ID," +
			"TAppr.OVERRIDE_IMBALANCE, TAppr.BATCH_TOTAL_AMOUNT," +
			"TAppr.POSTINGS_COUNT, Format(TAppr.VALIDATION_DATE, 'dd-MM-yyyy') VALIDATION_DATE," +
			"Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, TAppr.FIN_ADJ_DETAILS_STATUS_NT," +
			"TAppr.FIN_ADJ_DETAILS_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FIN_ADJ_DETAILS TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_SOURCE = ? AND TAppr.ADJ_REFERENCE = ?  and TAppr.FIN_ADJ_DETAILS_STATUS != 40");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	@Override
	protected List<FinAdjDetailsVb> selectApprovedRecord(FinAdjDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FinAdjDetails";
		serviceDesc = CommonUtils.getResourceManger().getString("FinAdjDetails");
		tableName = "FIN_ADJ_DETAILS";
		childTableName = "FIN_ADJ_DETAILS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FinAdjDetailsVb records){return records.getFinAdjDetailsStatus();}

	@Override
	protected void setStatus(FinAdjDetailsVb vObject,int status){vObject.setFinAdjDetailsStatus(status);}

	@Override
	protected int doInsertionAppr(FinAdjDetailsVb vObject){
		String query = "Insert Into FIN_ADJ_DETAILS( " + 
		"COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE, ADJ_REFERENCE, ADJ_ID, OVERRIDE_IMBALANCE, " + 
			" BATCH_TOTAL_AMOUNT, POSTINGS_COUNT, VALIDATION_DATE, POSTED_DATE, FIN_ADJ_DETAILS_STATUS_NT, " + 
			" FIN_ADJ_DETAILS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(),
			 vObject.getAdjSourceAt(), vObject.getAdjSource(), vObject.getAdjReference(), vObject.getAdjId(),
			 vObject.getOverrideImbalance(), vObject.getBatchTotalAmount(), vObject.getPostingsCount(),
			 vObject.getFinAdjDetailsStatusNt(), vObject.getFinAdjDetailsStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	public int insertUplRecord(FinAdjDetailsVb vObject){
		String query = "Insert Into FIN_ADJ_DETAILS_UPL (NEW_RECORD_FLAG,BULK_UPDATE_FLAG,ACTION_ID,LINE_NUMBER, COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE," +
				"ADJ_REFERENCE, ADJ_ID, OVERRIDE_IMBALANCE, BATCH_TOTAL_AMOUNT, POSTINGS_COUNT, VALIDATION_DATE," +
				"POSTED_DATE, FIN_ADJ_DETAILS_STATUS_NT, FIN_ADJ_DETAILS_STATUS, RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?," + 
				"GetDate(), GetDate())";
		Object args[] = {vObject.getNewRecordFlag(),vObject.getBulkUpdateFlag(),vObject.getActionId(),vObject.getLineNumber(),
				vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(),
			 vObject.getAdjSourceAt(), vObject.getAdjSource(), vObject.getAdjReference(), vObject.getAdjId(),
			 vObject.getOverrideImbalance(), vObject.getBatchTotalAmount(), vObject.getPostingsCount(),vObject.getValidationDate(),vObject.getPostedDate(),
			 vObject.getFinAdjDetailsStatusNt(), vObject.getFinAdjDetailsStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}	
	public int doDeleteUplRecordsForUser(FinAdjHeadersVb vObject){
		String query = "Delete From FIN_ADJ_DETAILS_UPL Where ACTION_ID = ? " ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doUpdateDetailsStaus(FinAdjDetailsVb vObject){
		String query = 	"UPDATE FIN_ADJ_DETAILS set FIN_ADJ_DETAILS_STATUS = ?, VALIDATION_DATE = GetDate()," +
		"DATE_LAST_MODIFIED = GetDate()" +
		" WHERE COUNTRY=? AND LE_BOOK =? AND YEAR_MONTH=? AND ADJ_REFERENCE=? AND ADJ_SOURCE= ? AND ADJ_ID=?";
		Object args[] = {vObject.getFinAdjDetailsStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getYearMonth(),
		vObject.getAdjReference(), 
		vObject.getAdjSource(), 
		vObject.getAdjId()};
		return getJdbcTemplate().update(query,args);
	}	
	public int insertApprovedToUplRecordByParent(FinAdjDetailsVb vObject){
		String query = "Insert Into FIN_ADJ_POSTINGS_UPL (ACTION_ID,LINE_NUMBER, NEW_RECORD_FLAG, BULK_UPDATE_FLAG, COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE,"+
		"SEQUENCE_FM, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA, VALUE_DATE, ASSOCIATED_GL, INTEREST_RATE,"+
		"REVERSAL_POSTING, CALC_POOL_RATE, CALC_POOL, CUSTOMER_ID, CUSTOMER_ID_MGT, GL_ENRICH_ID,"+
		"CONTRACT_ID, OFFICE_ACCOUNT, BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER,"+
		"COST_CENTER, CURRENCY, MIS_CURRENCY, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CREDIT_LINE,"+
		"POOL_CODE, SOURCE_ID_NT, SOURCE_ID, RECORD_TYPE_NT, RECORD_TYPE, ORIGINAL_OUC, PROFIT_LOSS_LCY,"+
		"EOP_BALANCE_FCY, EOP_BALANCE_LCY, AVG_BALANCE_DR_LCY, AVG_BALANCE_CR_LCY, FLOATING_POOL_DR_LCY,"+
		"FLOATING_POOL_CR_LCY, CORRES_POOL_DR_LCY, CORRES_POOL_CR_LCY, RESERVE_ASSET_COST_LCY,"+
		"FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3, SOURCE_FLAG,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
		"(SELECT ? AS ACTION_ID,0 AS LINE_NUMBER , 'N' AS NEW_RECORD_FLAG, 'N' AS BULK_UPDATE_FLAG, COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE,"+
		"SEQUENCE_FM, ADJ_REFERENCE, ADJ_ID, SEQUENCE_FA, VALUE_DATE, ASSOCIATED_GL, INTEREST_RATE,"+
		"REVERSAL_POSTING, CALC_POOL_RATE, CALC_POOL, CUSTOMER_ID, CUSTOMER_ID_MGT, GL_ENRICH_ID,"+
		"CONTRACT_ID, OFFICE_ACCOUNT, BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER,"+
		"COST_CENTER, CURRENCY, MIS_CURRENCY, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CREDIT_LINE,"+
		"POOL_CODE, SOURCE_ID_NT, SOURCE_ID, RECORD_TYPE_NT, RECORD_TYPE, ORIGINAL_OUC, PROFIT_LOSS_LCY,"+
		"EOP_BALANCE_FCY, EOP_BALANCE_LCY, AVG_BALANCE_DR_LCY, AVG_BALANCE_CR_LCY, FLOATING_POOL_DR_LCY,"+
		"FLOATING_POOL_CR_LCY, CORRES_POOL_DR_LCY, CORRES_POOL_CR_LCY, RESERVE_ASSET_COST_LCY,"+
		"FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3, SOURCE_FLAG,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION FROM FIN_ADJ_POSTINGS TAPPR "+
		"WHERE COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE = ? AND ADJ_REFERENCE = ? AND ADJ_ID = ?)";

		Object args[] = {vObject.getActionId(),vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(),
				vObject.getAdjSource(), vObject.getAdjReference(),
			 vObject.getAdjId()};

		return getJdbcTemplate().update(query,args);
	}	
	
	@Override
	protected int doDeleteAppr(FinAdjDetailsVb vObject){
		String query = "Delete From FIN_ADJ_DETAILS "+
 		" Where COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE = ? AND ADJ_REFERENCE = ? AND ADJ_ID = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), 
			 vObject.getAdjSource(), vObject.getAdjReference(), vObject.getAdjId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(FinAdjDetailsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " YEAR_MONTH:" + vObject.getYearMonth();
			strErrMsg =  strErrMsg + " ADJ_SOURCE:" + vObject.getAdjSource();
			strErrMsg =  strErrMsg + " ADJ_REFERENCE:" + vObject.getAdjReference();
			strErrMsg =  strErrMsg + " ADJ_ID:" + vObject.getAdjId();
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

	protected ExceptionCode doDeleteApprRecordForNonTrans(FinAdjDetailsVb vObject) throws RuntimeCustomException {
		List<FinAdjDetailsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() == 0 ){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
			//delete the record from the Approve Table
		retVal = doDeleteAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
}
