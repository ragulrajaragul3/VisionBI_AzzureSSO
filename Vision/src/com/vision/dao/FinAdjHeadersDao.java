package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.vb.FinAdjPostingsVb;
import com.vision.vb.FinAdjDetailsVb;
import com.vision.vb.FinAdjErrorsVb;
import com.vision.vb.FinAdjValidationErrorsVb;
import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinAdjHeadersVb;

public class FinAdjHeadersDao extends AbstractDao<FinAdjHeadersVb> {
	private FinAdjDetailsDao finAdjDetailsDao;
	private FinAdjPostingsDao finAdjPostingsDao;
	public RowMapper getQueryErrorMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjValidationErrorsVb finAdjValidationErrorsVb = new FinAdjValidationErrorsVb();
				finAdjValidationErrorsVb.setActionId(rs.getString("ACTION_ID"));
				finAdjValidationErrorsVb.setLineNumber(rs.getString("LINE_NUMBER"));
				finAdjValidationErrorsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finAdjValidationErrorsVb.setCountry(rs.getString("COUNTRY"));
				finAdjValidationErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjValidationErrorsVb.setAdjSource(rs.getString("ADJ_SOURCE"));
				finAdjValidationErrorsVb.setAdjReference(rs.getString("ADJ_REFERENCE")); 
				finAdjValidationErrorsVb.setAdjId(rs.getInt("ADJ_ID"));
				finAdjValidationErrorsVb.setSequenceFa(rs.getString("SEQUENCE_FA"));
				finAdjValidationErrorsVb.setErrorDesc(rs.getString("ERROR_DESC"));
				finAdjValidationErrorsVb.setErrorType(rs.getString("ERROR_TYPE"));
				finAdjValidationErrorsVb.setSeverity(rs.getString("SEVERITY"));
				finAdjValidationErrorsVb.setTableFlag(rs.getString("TABLE_FLAG"));
				return finAdjValidationErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getErrorMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjErrorsVb finAdjErrorsVb = new FinAdjErrorsVb();
				finAdjErrorsVb.setCountry(rs.getString("COUNTRY"));
				finAdjErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjErrorsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finAdjErrorsVb.setAdjSourceAt(rs.getInt("ADJ_SOURCE_AT"));
				finAdjErrorsVb.setAdjSource(rs.getString("ADJ_SOURCE"));
				finAdjErrorsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjErrorsVb.setAdjId(rs.getInt("ADJ_ID"));
				finAdjErrorsVb.setSequenceFm(rs.getString("SEQUENCE_FM"));
				finAdjErrorsVb.setSequenceFa(rs.getString("SEQUENCE_FA"));
				finAdjErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				finAdjErrorsVb.setMaker(rs.getInt("MAKER"));
				finAdjErrorsVb.setVerifier(rs.getInt("VERIFIER"));
				finAdjErrorsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finAdjErrorsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return finAdjErrorsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
				finAdjHeadersVb.setCountry(rs.getString("COUNTRY"));
				finAdjHeadersVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjHeadersVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finAdjHeadersVb.setAdjSource(rs.getString("ADJ_SOURCE"));
				finAdjHeadersVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				return finAdjHeadersVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjHeadersVb finAdjHeadersVb = new FinAdjHeadersVb();
				finAdjHeadersVb.setCountry(rs.getString("COUNTRY"));
				finAdjHeadersVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjHeadersVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finAdjHeadersVb.setAdjSourceAt(rs.getInt("ADJ_SOURCE_AT"));
				finAdjHeadersVb.setAdjSource(rs.getString("ADJ_SOURCE"));
				finAdjHeadersVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjHeadersVb.setDataTypeAt(rs.getInt("DATA_TYPE_AT"));
				finAdjHeadersVb.setDataType(rs.getString("DATA_TYPE"));
				finAdjHeadersVb.setFaReasonCodeNt(rs.getInt("FA_REASON_CODE_NT"));
				finAdjHeadersVb.setFaReasonCode(rs.getInt("FA_REASON_CODE"));
				finAdjHeadersVb.setSupplement(rs.getString("SUPPLEMENT"));
				finAdjHeadersVb.setOriginatingOuc(rs.getString("ORIGINATING_OUC"));
				finAdjHeadersVb.setOriginatingOucDesc(rs.getString("ORIGINATING_OUC_DESC"));
				finAdjHeadersVb.setReversalFlag(rs.getString("REVERSAL_FLAG"));
				finAdjHeadersVb.setFinancialsDaily(rs.getString("FINANCIALS_DAILY"));
				if(rs.getString("FIN_DLY_END_DATE")!=null)
					finAdjHeadersVb.setFinDlyEndDate(rs.getString("FIN_DLY_END_DATE"));	
				else
					finAdjHeadersVb.setFinDlyEndDate("");
				
				finAdjHeadersVb.setFinAdjHeadersStatusNt(rs.getInt("FIN_ADJ_HEADERS_STATUS_NT"));
				finAdjHeadersVb.setFinAdjHeadersStatus(rs.getInt("FIN_ADJ_HEADERS_STATUS"));
				finAdjHeadersVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finAdjHeadersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finAdjHeadersVb.setMaker(rs.getInt("MAKER"));
				finAdjHeadersVb.setVerifier(rs.getInt("VERIFIER"));
				finAdjHeadersVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finAdjHeadersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finAdjHeadersVb.setDateCreation(rs.getString("DATE_CREATION"));
				return finAdjHeadersVb;
			}
		};
		return mapper;
	}

	public List<FinAdjHeadersVb> getQueryPopupResults(FinAdjHeadersVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, " + 
			" TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE, TAppr.ADJ_REFERENCE" + 
			" From FIN_ADJ_HEADERS TAppr ");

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
			if (ValidationUtil.isValid(dObj.getAdjSource()) && !"-1".equalsIgnoreCase(dObj.getAdjSource()))
			{
				params.addElement("%" + dObj.getAdjSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ADJ_SOURCE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAdjReference()))
			{
				/*params.addElement("%" + dObj.getAdjReference().toUpperCase() + "%");*/
				params.addElement(dObj.getAdjReference());
				CommonUtils.addToQuery("TAppr.ADJ_REFERENCE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDataType()) && !"-1".equalsIgnoreCase(dObj.getDataType()))
			{
				params.addElement("%" + dObj.getDataType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DATA_TYPE) like ?", strBufApprove);
			}
			if (dObj.getFaReasonCode()!=-1)
			{
				params.addElement(dObj.getFaReasonCode());
				CommonUtils.addToQuery("TAppr.FA_REASON_CODE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getSupplement()))
			{
				params.addElement("%" + dObj.getSupplement().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SUPPLEMENT) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginatingOuc()))
			{
				params.addElement("%" + dObj.getOriginatingOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ORIGINATING_OUC) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getReversalFlag()) && !"-1".equalsIgnoreCase(dObj.getReversalFlag()))
			{
				params.addElement("%" + dObj.getReversalFlag().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REVERSAL_FLAG) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFinancialsDaily()) && !"-1".equalsIgnoreCase(dObj.getFinancialsDaily()))
			{
				params.addElement("%" + dObj.getFinancialsDaily().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FINANCIALS_DAILY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFinDlyEndDate()))
			{
				params.addElement(dObj.getFinDlyEndDate().trim()+"");
				params.addElement(dObj.getFinDlyEndDate().trim()+"");
				CommonUtils.addToQuery("TAppr.FIN_DLY_END_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufApprove);
				
			}			
			if (dObj.getFinAdjHeadersStatus() != -1)
			{
				params.addElement(dObj.getFinAdjHeadersStatus());
				CommonUtils.addToQuery("TAppr.FIN_ADJ_HEADERS_STATUS = ?", strBufApprove);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

		String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE, ADJ_REFERENCE";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}

	public List<FinAdjHeadersVb> getQueryResults(FinAdjHeadersVb dObj, int intStatus){
		List<FinAdjHeadersVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		setServiceDefaults();
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.ADJ_SOURCE_AT," +
			"TAppr.ADJ_SOURCE, TAppr.ADJ_REFERENCE, TAppr.DATA_TYPE_AT," +
			"TAppr.DATA_TYPE, TAppr.FA_REASON_CODE_NT, TAppr.FA_REASON_CODE," +
			"TAppr.SUPPLEMENT, TAppr.ORIGINATING_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC=TAppr.ORIGINATING_OUC) AS ORIGINATING_OUC_DESC,TAppr.REVERSAL_FLAG," +
			"TAppr.FINANCIALS_DAILY, Format(TAppr.FIN_DLY_END_DATE, 'dd-MM-yyyy') FIN_DLY_END_DATE," +
			"TAppr.FIN_ADJ_HEADERS_STATUS_NT, TAppr.FIN_ADJ_HEADERS_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FIN_ADJ_HEADERS TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_SOURCE = ? AND TAppr.ADJ_REFERENCE = ? ");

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
	public int getAuthAndUnAuthDetailsCount(FinAdjHeadersVb dObj, boolean isAuthCount)
	{
		final int intKeyFieldsCount = 5;
		String operator = isAuthCount ? "=":"!=";
		String strUnAuthCountQuery = new String("Select count(1) " +
			" From FIN_ADJ_DETAILS TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_SOURCE = ? " +
			"AND TAppr.ADJ_REFERENCE = ?  and TAppr.FIN_ADJ_DETAILS_STATUS "+ operator +"40");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
			return getJdbcTemplate().queryForInt(strUnAuthCountQuery.toString(),objParams);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error("FinAdjHeadersDao getAuthAndUnAuthDetailsCount");
			return 0;
		}

	}
	public int countOfUnAuthPOByMaker(FinAdjDetailsVb dObj, int lCurrentUserId)
	{
		final int intKeyFieldsCount = 7;
		StringBuffer strQuery = new StringBuffer("Select count(1) From FIN_ADJ_POSTINGS TAppr, FIN_ADJ_DETAILS FAD " + 
				" Where FAD.COUNTRY= TAppr.COUNTRY AND FAD.LE_BOOK= TAppr.LE_BOOK AND TAppr.YEAR_MONTH = FAD.YEAR_MONTH" +
				" AND TAppr.ADJ_SOURCE = FAD.ADJ_SOURCE" +
				" AND TAppr.ADJ_REFERENCE = FAD.ADJ_REFERENCE AND TAppr.ADJ_ID = FAD.ADJ_ID AND FAD.FIN_ADJ_DETAILS_STATUS !=40 " +
				" AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.ADJ_REFERENCE = ?" +
				" AND TAppr.ADJ_ID =? AND TAppr.ADJ_SOURCE =? AND TAppr.MAKER = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		objParams[4] = new Integer(dObj.getAdjId());	//[ADJ_REFERENCE]
		objParams[5] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[6] = new Integer(lCurrentUserId);	//[ADJ_SOURCE]
		
		try
		{
			return getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error("FinAdjHeadersDao getAuthAndUnAuthDetailsCount");
			return 0;
		}

	}	
	public List<FinAdjHeadersVb> getQueryResultsForReview(FinAdjHeadersVb dObj, int intStatus){

		List<FinAdjHeadersVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.YEAR_MONTH,TAppr.ADJ_SOURCE_AT,TAppr.ADJ_SOURCE,TAppr.ADJ_REFERENCE,TAppr.DATA_TYPE_AT, " + 
			"TAppr.DATA_TYPE,TAppr.FA_REASON_CODE_NT,TAppr.FA_REASON_CODE,TAppr.SUPPLEMENT,TAppr.ORIGINATING_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC=TAppr.ORIGINATING_OUC) AS ORIGINATING_OUC_DESC," + 
			"TAppr.REVERSAL_FLAG,TAppr.FINANCIALS_DAILY,Format(TAppr.FIN_DLY_END_DATE, 'dd-MM-yyyy') FIN_DLY_END_DATE, " + 
			"TAppr.FIN_ADJ_HEADERS_STATUS_NT,TAppr.FIN_ADJ_HEADERS_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FIN_ADJ_HEADERS TAppr " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.YEAR_MONTH = ?  And TAppr.ADJ_SOURCE = ?  And TAppr.ADJ_REFERENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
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
	protected List<FinAdjHeadersVb> selectApprovedRecord(FinAdjHeadersVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FinAdjHeadersVb> doSelectPendingRecord(FinAdjHeadersVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FinAdjHeaders";
		serviceDesc = CommonUtils.getResourceManger().getString("finAdjHeaders");
		tableName = "FIN_ADJ_HEADERS";
		childTableName = "FIN_ADJ_HEADERS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FinAdjHeadersVb records){return records.getFinAdjHeadersStatus();}

	@Override
	protected void setStatus(FinAdjHeadersVb vObject,int status){vObject.setFinAdjHeadersStatus(status);}

	@Override
	protected int doInsertionAppr(FinAdjHeadersVb vObject){
		String query = "Insert Into FIN_ADJ_HEADERS( " + 
		"COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE, ADJ_REFERENCE, DATA_TYPE_AT, " + 
			" DATA_TYPE, FA_REASON_CODE_NT, FA_REASON_CODE, SUPPLEMENT, ORIGINATING_OUC, REVERSAL_FLAG, " + 
			" FINANCIALS_DAILY, FIN_DLY_END_DATE, FIN_ADJ_HEADERS_STATUS_NT, FIN_ADJ_HEADERS_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(),
			 vObject.getAdjSourceAt(), vObject.getAdjSource(), vObject.getAdjReference(), vObject.getDataTypeAt(),
			 vObject.getDataType(), vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getSupplement(),
			 vObject.getOriginatingOuc(), vObject.getReversalFlag(), vObject.getFinancialsDaily(),
			 vObject.getFinAdjHeadersStatusNt(), vObject.getFinAdjHeadersStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	public int insertUplRecord(FinAdjHeadersVb vObject){
		String query = "Insert Into FIN_ADJ_HEADERS_UPL( NEW_RECORD_FLAG,BULK_UPDATE_FLAG,ACTION_ID,LINE_NUMBER," + 
		"COUNTRY, LE_BOOK, YEAR_MONTH, ADJ_SOURCE_AT, ADJ_SOURCE, ADJ_REFERENCE, DATA_TYPE_AT, " + 
			" DATA_TYPE, FA_REASON_CODE_NT, FA_REASON_CODE, SUPPLEMENT, ORIGINATING_OUC, REVERSAL_FLAG, " + 
			" FINANCIALS_DAILY, FIN_DLY_END_DATE, FIN_ADJ_HEADERS_STATUS_NT, FIN_ADJ_HEADERS_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getNewRecordFlag(),vObject.getBulkUpdateFlag(),vObject.getActionId(),vObject.getLineNumber(),
			vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(),
			 vObject.getAdjSourceAt(), vObject.getAdjSource(), vObject.getAdjReference(), vObject.getDataTypeAt(),
			 vObject.getDataType(), vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getSupplement(),
			 vObject.getOriginatingOuc(), vObject.getReversalFlag(), vObject.getFinancialsDaily(),vObject.getFinDlyEndDate(),
			 vObject.getFinAdjHeadersStatusNt(), vObject.getFinAdjHeadersStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}	

	@Override
	protected int doUpdateAppr(FinAdjHeadersVb vObject){
		String query = "Update FIN_ADJ_HEADERS Set " + 
		"ADJ_SOURCE_AT = ?, DATA_TYPE_AT = ?, DATA_TYPE = ?, FA_REASON_CODE_NT = ?, FA_REASON_CODE = ?, " + 
		" SUPPLEMENT = ?, ORIGINATING_OUC = ?, REVERSAL_FLAG = ?, FINANCIALS_DAILY = ?, FIN_DLY_END_DATE = CONVERT(datetime, ?, 103), "+
		"FIN_ADJ_HEADERS_STATUS_NT = ?, FIN_ADJ_HEADERS_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And YEAR_MONTH = ? " +
		" And ADJ_SOURCE = ? " +
		" And ADJ_REFERENCE = ? ";

		Object args[] = {vObject.getAdjSourceAt(), vObject.getDataTypeAt(), vObject.getDataType(),
		 vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getSupplement(),
		 vObject.getOriginatingOuc(), vObject.getReversalFlag(), vObject.getFinancialsDaily(),
		 vObject.getFinDlyEndDate(), vObject.getFinAdjHeadersStatusNt(), vObject.getFinAdjHeadersStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getYearMonth(), 
		vObject.getAdjSource(), 
		vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdateHeaderStatus(FinAdjHeadersVb vObject){
		String query = "UPDATE FIN_ADJ_HEADERS set FIN_ADJ_HEADERS_STATUS = ?, DATE_LAST_MODIFIED = GetDate() WHERE COUNTRY=? AND LE_BOOK =?" +
					" AND YEAR_MONTH=? AND ADJ_REFERENCE=? AND ADJ_SOURCE= ? ";
		Object args[] = {vObject.getFinAdjHeadersStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getYearMonth(),vObject.getAdjReference(),vObject.getAdjSource()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FinAdjHeadersVb vObject){
		String query = "Delete From FIN_ADJ_HEADERS Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"YEAR_MONTH = ? AND " + 
		"ADJ_SOURCE = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), 
			 vObject.getAdjSource(), vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteUplRecordsForUser(FinAdjHeadersVb vObject){
		String query = "Delete From FIN_ADJ_HEADERS_UPL Where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteFinAdjErrorsByDetails(FinAdjErrorsVb vObject){
		String query = "Delete From FIN_ADJ_ERRORS Where COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE =? "+ 
						"AND ADJ_REFERENCE = ? AND ADJ_ID = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), 
				 vObject.getAdjSource(), vObject.getAdjReference(),vObject.getAdjId()};

		return getJdbcTemplate().update(query,args);
	}	

	public int doDeletePostingsUplRecordsForUser(FinAdjHeadersVb vObject){
		String query = "Delete From FIN_ADJ_POSTINGS_UPL Where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}	 
	public int deleteError(FinAdjHeadersVb vObject){
			String query = "delete from fin_adj_validation_errors where action_id=? and year_month = ? and adj_reference =?" +
					" and adj_source =? and country= ? and le_book=? " ;
			Object args[] = {vObject.getActionId(),vObject.getYearMonth(),vObject.getAdjReference(),vObject.getAdjSource(),
					vObject.getCountry(),vObject.getLeBook()};

			return getJdbcTemplate().update(query,args);
	}
	public int deleteValidationErrors(FinAdjHeadersVb vObject){
		String query = "delete from fin_adj_errors where year_month = ? and adj_reference =?" +
					" and adj_source =? and country= ? and le_book=?";
		Object args[] = {vObject.getYearMonth(),vObject.getAdjReference(),vObject.getAdjSource(),
				vObject.getCountry(),vObject.getLeBook()};

		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected String frameErrorMessage(FinAdjHeadersVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " YEAR_MONTH:" + vObject.getYearMonth();
			strErrMsg =  strErrMsg + " ADJ_SOURCE:" + vObject.getAdjSource();
			strErrMsg =  strErrMsg + " ADJ_REFERENCE:" + vObject.getAdjReference();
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void updateStatus(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		doUpdateHeaderStatus(vObject);
		FinAdjDetailsVb lFinAdjDetailsVb =getPendingDetail(vObject);
		lFinAdjDetailsVb.setFinAdjDetailsStatus(vObject.getFinAdjHeadersStatus());
		getFinAdjDetailsDao().doUpdateDetailsStaus(lFinAdjDetailsVb);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void deleteErrors(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		deleteError(vObject);
		deleteValidationErrors(vObject);
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})	
	public ExceptionCode doInsertRecordUpl(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}

			FinAdjDetailsVb lFinAdjDetailsVb = getPendingDetail(vObject);
			if(lFinAdjDetailsVb == null){
				lFinAdjDetailsVb = new FinAdjDetailsVb();
				lFinAdjDetailsVb.setNewRecordFlag("Y");
				lFinAdjDetailsVb.setAdjReference(vObject.getAdjReference());
				lFinAdjDetailsVb.setYearMonth(vObject.getYearMonth());
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setAdjSource(vObject.getAdjSource());
				lFinAdjDetailsVb.setAdjSourceAt(vObject.getAdjSourceAt());
				lFinAdjDetailsVb.setCountry(vObject.getCountry());
				lFinAdjDetailsVb.setLeBook(vObject.getLeBook());
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setLineNumber("0");
				lFinAdjDetailsVb.setMaker(intCurrentUserId);
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
				lFinAdjDetailsVb.setOverrideImbalance("N");
				lFinAdjDetailsVb.setBatchTotalAmount("0");
				lFinAdjDetailsVb.setFinAdjDetailsStatus(vObject.getFinAdjHeadersStatus());
				lFinAdjDetailsVb.setFinAdjDetailsStatusNt(101);
				
			}else{
				lFinAdjDetailsVb.setNewRecordFlag("N");
				lFinAdjDetailsVb.setLineNumber("0");
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
			}			
			lFinAdjDetailsVb.setActionId("SC"+intCurrentUserId);
			lFinAdjDetailsVb.setBatchTotalAmount(lFinAdjDetailsVb.getBatchTotalAmount().replaceAll(",", ""));
			retVal = getFinAdjDetailsDao().insertUplRecord(lFinAdjDetailsVb);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				return getResultObject(retVal);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertUPLDataForValidation(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			FinAdjDetailsVb lFinAdjDetailsVb = getPendingDetail(vObject);
			if(lFinAdjDetailsVb == null){
				lFinAdjDetailsVb = new FinAdjDetailsVb();
				lFinAdjDetailsVb.setNewRecordFlag("Y");
				lFinAdjDetailsVb.setAdjReference(vObject.getAdjReference());
				lFinAdjDetailsVb.setYearMonth(vObject.getYearMonth());
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setAdjSource(vObject.getAdjSource());
				lFinAdjDetailsVb.setAdjSourceAt(vObject.getAdjSourceAt());
				lFinAdjDetailsVb.setCountry(vObject.getCountry());
				lFinAdjDetailsVb.setLeBook(vObject.getLeBook());
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setLineNumber("0");
				lFinAdjDetailsVb.setMaker(intCurrentUserId);
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
				lFinAdjDetailsVb.setOverrideImbalance("N");
				lFinAdjDetailsVb.setBatchTotalAmount("0");
				lFinAdjDetailsVb.setFinAdjDetailsStatus(vObject.getFinAdjHeadersStatus());
				lFinAdjDetailsVb.setFinAdjDetailsStatusNt(101);
			}else{
				lFinAdjDetailsVb.setNewRecordFlag("N");
				lFinAdjDetailsVb.setLineNumber("0");
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
			}			
			lFinAdjDetailsVb.setActionId("SC"+intCurrentUserId);
			lFinAdjDetailsVb.setBatchTotalAmount(lFinAdjDetailsVb.getBatchTotalAmount().replaceAll(",", ""));
			retVal = getFinAdjDetailsDao().insertUplRecord(lFinAdjDetailsVb);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				return getResultObject(retVal);
			}
			retVal = getFinAdjDetailsDao().insertApprovedToUplRecordByParent(lFinAdjDetailsVb);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			doDeleteUplRecords(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			doDeleteUplRecords(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertUPLDataForInsert(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		strCurrentOperation = "Add";
		try {
			vObject.setFinAdjHeadersStatus(10);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			if(vObject.getFinDlyEndDate() != null ){
				vObject.setFinDlyEndDate(vObject.getFinDlyEndDate().replaceAll("-", "/"));
			}			
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			FinAdjDetailsVb lFinAdjDetailsVb = getPendingDetail(vObject);
			if(lFinAdjDetailsVb == null){
				lFinAdjDetailsVb = new FinAdjDetailsVb();
				lFinAdjDetailsVb.setNewRecordFlag("Y");
				lFinAdjDetailsVb.setAdjReference(vObject.getAdjReference());
				lFinAdjDetailsVb.setYearMonth(vObject.getYearMonth());
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setAdjSource(vObject.getAdjSource());
				lFinAdjDetailsVb.setAdjSourceAt(vObject.getAdjSourceAt());
				lFinAdjDetailsVb.setCountry(vObject.getCountry());
				lFinAdjDetailsVb.setLeBook(vObject.getLeBook());
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setLineNumber("1");
				lFinAdjDetailsVb.setMaker(intCurrentUserId);
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
				lFinAdjDetailsVb.setOverrideImbalance("N");
				lFinAdjDetailsVb.setBatchTotalAmount("0");
				lFinAdjDetailsVb.setFinAdjDetailsStatus(vObject.getFinAdjHeadersStatus());
				lFinAdjDetailsVb.setFinAdjDetailsStatusNt(101);
			}else{
				lFinAdjDetailsVb.setActionId(vObject.getActionId());
				lFinAdjDetailsVb.setNewRecordFlag("N");
				lFinAdjDetailsVb.setLineNumber("1");
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
				lFinAdjDetailsVb.setMaker(intCurrentUserId);
			}			
			lFinAdjDetailsVb.setActionId("SC"+intCurrentUserId);
			lFinAdjDetailsVb.setBatchTotalAmount(lFinAdjDetailsVb.getBatchTotalAmount().replaceAll(",", ""));
			retVal = getFinAdjDetailsDao().insertUplRecord(lFinAdjDetailsVb);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				return getResultObject(retVal);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			doDeleteUplRecords(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			doDeleteUplRecords(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertUPLDataForAuth(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		strCurrentOperation = "Authorize";
		try {
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			FinAdjDetailsVb lFinAdjDetailsVb = getPendingDetail(vObject);
			if(lFinAdjDetailsVb != null){
				lFinAdjDetailsVb.setVerifier(intCurrentUserId);
				lFinAdjDetailsVb.setNewRecordFlag("N");
				lFinAdjDetailsVb.setLineNumber("0");
				lFinAdjDetailsVb.setBulkUpdateFlag(vObject.getBulkUpdateFlag());
				if(lFinAdjDetailsVb.getValidationDate() != null && !lFinAdjDetailsVb.getValidationDate().isEmpty())
					lFinAdjDetailsVb.setValidationDate(lFinAdjDetailsVb.getValidationDate().replaceAll("-", "/"));

				if(lFinAdjDetailsVb.getPostedDate() != null && !lFinAdjDetailsVb.getPostedDate().isEmpty())
					lFinAdjDetailsVb.setPostedDate(lFinAdjDetailsVb.getPostedDate().replaceAll("-", "/"));
			}else{
				strErrorDesc+="No valid records to authorize.";
				return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			}			
			lFinAdjDetailsVb.setActionId("SC"+intCurrentUserId);
			lFinAdjDetailsVb.setBatchTotalAmount(lFinAdjDetailsVb.getBatchTotalAmount().replaceAll(",", ""));
			retVal = getFinAdjDetailsDao().insertUplRecord(lFinAdjDetailsVb);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				return getResultObject(retVal);
			}
			exceptionCode = insertPendingToUplByParent(lFinAdjDetailsVb);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				return exceptionCode;
			}			
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			doDeleteUplRecords(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			doDeleteUplRecords(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public ExceptionCode insertPendingToUplByParent(FinAdjDetailsVb  vObjectlocal){
		strCurrentOperation = "insert";
		try
		{
			getFinAdjDetailsDao().insertApprovedToUplRecordByParent(vObjectlocal);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	public FinAdjDetailsVb getPendingDetail(FinAdjHeadersVb vObject){
		if(vObject.getFinAdjDetailsList() != null && !vObject.getFinAdjDetailsList().isEmpty()){
			for(FinAdjDetailsVb lDetailsVb : vObject.getFinAdjDetailsList()){
				if(lDetailsVb.getFinAdjDetailsStatus() != 40){
					return lDetailsVb;
				}
			}
		}
		FinAdjDetailsVb vObjDetail = new FinAdjDetailsVb();
		vObjDetail.setCountry(vObject.getCountry());
		vObjDetail.setLeBook(vObject.getLeBook());
		vObjDetail.setAdjReference(vObject.getAdjReference());
		vObjDetail.setYearMonth(vObject.getYearMonth());
		vObjDetail.setAdjSource(vObject.getAdjSource());
		ArrayList<FinAdjDetailsVb> arrList = (ArrayList<FinAdjDetailsVb>) getFinAdjDetailsDao().getActiveResults(vObjDetail);
		if(arrList == null || arrList.isEmpty())
			return null;
		else {
			return arrList.get(arrList.size() - 1);
		}
	}
	
	public FinAdjDetailsDao getFinAdjDetailsDao() {
		return finAdjDetailsDao;
	}
	public void setFinAdjDetailsDao(FinAdjDetailsDao finAdjDetailsDao) {
		this.finAdjDetailsDao = finAdjDetailsDao;
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public FinAdjHeadersVb callPreAuthFinAdj(FinAdjHeadersVb vObject){
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (FinAdjHeadersVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private FinAdjHeadersVb vObject = null;
		public MyCallableStatementCreator(FinAdjHeadersVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_AUTHORIZE_FIN_ADJ(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, vObject.getCountry());
	        cs.setString(2, vObject.getLeBook());
	        cs.setString(3, vObject.getYearMonth());
	        cs.setInt(4, vObject.getAdjSourceAt());
	        cs.setString(5, vObject.getAdjSource());
	        cs.setString(6, vObject.getAdjReference());
	        cs.setInt(7, vObject.getFinAdjId());
	        cs.setLong(8, vObject.getVerifier());
	        cs.registerOutParameter(9, java.sql.Types.VARCHAR); 
	        cs.registerOutParameter(10, java.sql.Types.VARCHAR); 		
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
            vObject.setStatus(cs.getString(9));
            vObject.setErrorMsg(cs.getString(10));
            vObject.setAction("Authorization");            
            return vObject;
		}
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public FinAdjHeadersVb callPreAuthFinAdjRef(FinAdjHeadersVb vObject){
		CallableStatementCreator creator = new MyPreCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (FinAdjHeadersVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyPreCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private FinAdjHeadersVb vObject = null;
		public MyPreCallableStatementCreator(FinAdjHeadersVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_PRE_AUTH_FIN_ADJ_RFI(?, ?, ?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getCountry());
	        cs.setString(2, vObject.getLeBook());
	        cs.setString(3, vObject.getYearMonth());
	        cs.setInt(4, vObject.getAdjSourceAt());
	        cs.setString(5, vObject.getAdjSource());
	        cs.setString(6, vObject.getAdjReference());
	        cs.setInt(7, vObject.getFinAdjId());
	        cs.registerOutParameter(8, java.sql.Types.VARCHAR);
	        cs.registerOutParameter(9, java.sql.Types.VARCHAR);		
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
            vObject.setStatus(cs.getString(8));
            vObject.setErrorMsg(cs.getString(9));
            vObject.setAction("Authorization");
            return vObject;
		}
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public FinAdjHeadersVb callProcedureValidation(FinAdjHeadersVb vObject){
		CallableStatementCreator creator = new MyPreAuthCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (FinAdjHeadersVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyPreAuthCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private FinAdjHeadersVb vObject = null;
		public MyPreAuthCallableStatementCreator(FinAdjHeadersVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_VALIDATE_FIN_ADJ(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, vObject.getActionId());     //Action Id
	        cs.setString(2, vObject.getValidationFlag());
	        cs.setString(3, vObject.getPartialFlag());
	        cs.setString(4, vObject.getVerifierFlag());
	        cs.setLong(5, vObject.getVerifier());
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
	        cs.registerOutParameter(8, java.sql.Types.VARCHAR); //Error Message
	        cs.registerOutParameter(9, java.sql.Types.INTEGER); //Success Count
	        cs.registerOutParameter(10, java.sql.Types.INTEGER); //Failure Count		
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
            vObject.setStatus(cs.getString(6));
            vObject.setCategory(cs.getString(7));
            vObject.setErrorMsg(cs.getString(8));
            vObject.setSuccessCnt(Integer.parseInt(cs.getString(9)));
            vObject.setFailureCnt(Integer.parseInt(cs.getString(10)));
            vObject.setAction("Validation");            
            return vObject;
		}
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(FinAdjHeadersVb vObject) {
		try {
			doDeleteUplRecordsForUser(vObject);
			getFinAdjDetailsDao().doDeleteUplRecordsForUser(vObject);
			doDeletePostingsUplRecordsForUser(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}	
	public List<FinAdjValidationErrorsVb> getQueryResultsForFinAdjErrors(FinAdjHeadersVb dObj){
		
		List<FinAdjValidationErrorsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		String strQueryAppr = new String("SELECT ACTION_ID,LINE_NUMBER,COUNTRY,LE_BOOK,YEAR_MONTH,ADJ_SOURCE_AT,ADJ_SOURCE,ADJ_REFERENCE,ADJ_ID,SEQUENCE_FA,ERROR_DESC,ERROR_TYPE,SEVERITY,TABLE_FLAG " +
								" FROM FIN_ADJ_VALIDATION_ERRORS WHERE ACTION_ID=? AND COUNTRY =? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE = ? AND ADJ_REFERENCE=? " +
								" ORDER BY SEQUENCE_FA, ADJ_ID, SEVERITY, ERROR_TYPE, ERROR_DESC ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getActionId());	//[COUNTRY]
		objParams[1] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[2] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[3] = new Integer(dObj.getYearMonth());	//[OFFSET_TYPE]
		objParams[4] = new String(dObj.getAdjSource());	//[OFFSET_TYPE]
		objParams[5] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getQueryErrorMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());			
			return null;
		}
	}
	public List<FinAdjErrorsVb> getQueryResultsForFinAdjErrors(FinAdjErrorsVb dObj){
		List<FinAdjErrorsVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		String strQueryAppr = new String("	SELECT FAE.COUNTRY,FAE.LE_BOOK,FAE.YEAR_MONTH,FAE.ADJ_SOURCE_AT,FAE.ADJ_SOURCE,FAE.ADJ_REFERENCE,FAE.ADJ_ID,FAE.SEQUENCE_FA,FAE.SEQUENCE_FM," +
				"FAE.ERROR_CODE, EC.ERROR_DESCRIPTION, EC.ERROR_TYPE, FAE.MAKER, FAE.VERIFIER, Format(FAE.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') as DATE_LAST_MODIFIED," +
				"Format(FAE.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') as DATE_CREATION FROM FIN_ADJ_ERRORS FAE LEFT OUTER JOIN ERROR_CODES EC on EC.ERROR_CODE = FAE.ERROR_CODE" + 
				" WHERE FAE.COUNTRY = ? AND FAE.LE_BOOK = ? AND FAE.YEAR_MONTH = ? AND FAE.ADJ_SOURCE =? AND FAE.ADJ_REFERENCE = ? ORDER BY FAE.ADJ_ID, FAE.SEQUENCE_FA ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[OFFSET_TYPE]
		objParams[3] = new String(dObj.getAdjSource());	//[OFFSET_TYPE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getErrorMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());			
			return null;
		}
	}
	public int bulkDeleteApprovedRecords(FinAdjPostingsVb vObject){
		String query = "Delete From FIN_ADJ_POSTINGS "+
 		"Where COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE = ? AND ADJ_REFERENCE = ? AND ADJ_ID = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYearMonth(), 
			 vObject.getAdjSource(), vObject.getAdjReference(), vObject.getAdjId()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectApproveRecordCount(FinAdjPostingsVb dObj)
	{
		final int intKeyFieldsCount = 6;
		String strUnAuthCountQuery = new String("Select count(1) From FIN_ADJ_POSTINGS "+
		"Where COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ADJ_SOURCE = ? AND ADJ_REFERENCE = ? AND ADJ_ID = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getAdjSource());	//[ADJ_SOURCE]
		objParams[4] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		objParams[5] = new Integer(dObj.getAdjId());	//[ADJ_REFERENCE]
		try
		{
			return getJdbcTemplate().queryForInt(strUnAuthCountQuery.toString(),objParams);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error("FinAdjHeadersDao getAuthAndUnAuthDetailsCount");
			return 0;
		}

	}	
	public ExceptionCode bulkDelete(FinAdjPostingsVb vObject)
	{
		int recordCount = 0;
		try
		{
			recordCount = selectApproveRecordCount(vObject);
			if (recordCount == 0)
			{
				return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if (bulkDeleteApprovedRecords(vObject) != recordCount)
				return getResultObject(Constants.ERRONEOUS_OPERATION);

			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}	
	public FinAdjPostingsDao getFinAdjPostingsDao() {
		return finAdjPostingsDao;
	}
	public void setFinAdjPostingsDao(FinAdjPostingsDao finAdjPostingsDao) {
		this.finAdjPostingsDao = finAdjPostingsDao;
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doDeleteDetailPostingRecord(FinAdjDetailsVb vObjDetail, FinAdjPostingsVb vObjPostings) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		try {

			FinAdjErrorsVb  vErrObj = getFinAdjErrorsVb(vObjPostings);
			deleteFinAdjErrorsByDetails(vErrObj);			
			if(vObjDetail.getAdjId() >0 ){
				exceptionCode = bulkDelete(vObjPostings);
				if (exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION )
				{
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);					
				}

				exceptionCode = getFinAdjDetailsDao().doDeleteApprRecordForNonTrans(vObjDetail);
				if ( exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION)
				{
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);	
				}
			}
			
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doDeleteHeaderDetailPostingRecord(FinAdjHeadersVb vObject,FinAdjDetailsVb vObjDetail, FinAdjPostingsVb vObjPostings) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		try {

			FinAdjErrorsVb  vErrObj = getFinAdjErrorsVb(vObjPostings);
			deleteFinAdjErrorsByDetails(vErrObj);	
			if(vObjDetail.getAdjId() >0 ){
				exceptionCode = bulkDelete(vObjPostings);
				if (exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION )
				{
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);					
				}

				exceptionCode = getFinAdjDetailsDao().doDeleteApprRecordForNonTrans(vObjDetail);
				if ( exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION)
				{
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);	
				}
			}
			exceptionCode = doDeleteApprRecordForNonTrans(vObject);
			if ( exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION)
			{
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);	
			}			
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	protected ExceptionCode doDeleteApprRecordForNonTrans(FinAdjHeadersVb vObject) throws RuntimeCustomException {
		List<FinAdjHeadersVb> collTemp = null;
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
		fetchMakerVerifierNames(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode isMakerAuthorizing(FinAdjHeadersVb vObject,FinAdjDetailsVb lFinAdjDetailsVb){
		int currntUser = SessionContextHolder.getContext().getVisionId();
		try{
			int cntUnAuthPO=0;
			if(lFinAdjDetailsVb == null){
				return getResultObject(Constants.NO_RECORDS_TO_APPROVE);
			}
			cntUnAuthPO = countOfUnAuthPOByMaker(lFinAdjDetailsVb,currntUser);
			if(cntUnAuthPO>0 || lFinAdjDetailsVb.getMaker() == currntUser || vObject.getMaker() == currntUser){
				return getResultObject(Constants.MAKER_CANNOT_APPROVE);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception lException){
			strErrorDesc = lException.getMessage().trim();
			lException.printStackTrace();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}	
	private FinAdjErrorsVb getFinAdjErrorsVb(FinAdjPostingsVb vObjFinAdjPosting)
	{
		FinAdjErrorsVb vErrObj = new FinAdjErrorsVb();
		vErrObj.setCountry(vObjFinAdjPosting.getCountry());
		vErrObj.setLeBook(vObjFinAdjPosting.getLeBook());
		vErrObj.setYearMonth(vObjFinAdjPosting.getYearMonth());
		vErrObj.setAdjId(vObjFinAdjPosting.getAdjId());
		vErrObj.setAdjReference(vObjFinAdjPosting.getAdjReference());
		vErrObj.setAdjSource(vObjFinAdjPosting.getAdjSource());
		vErrObj.setAdjSourceAt(vObjFinAdjPosting.getAdjSourceAt());
		vErrObj.setSequenceFm(vObjFinAdjPosting.getSequenceFm());
		vErrObj.setSequenceFa(vObjFinAdjPosting.getSequenceFa());
		vErrObj.setMaker(vObjFinAdjPosting.getMaker());
		vErrObj.setVerifier(vObjFinAdjPosting.getVerifier());
		return vErrObj;
	}
}
