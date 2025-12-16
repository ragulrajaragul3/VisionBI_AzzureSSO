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

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinAdjOffsetsNewVb;
import com.vision.vb.FinAdjOffsetsNewVb;
import com.vision.vb.FrlMemoMappingsNewVb;

public class FinAdjOffsetsNewDao extends AbstractDao<FinAdjOffsetsNewVb> {
	public FinAdjOffsetsFilterDao finAdjOffsetsFilterDao;
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjOffsetsNewVb finAdjOffsetsVb = new FinAdjOffsetsNewVb();
				finAdjOffsetsVb.setCountry(rs.getString("COUNTRY"));
				finAdjOffsetsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjOffsetsVb.setOffsetType(rs.getInt("OFFSET_TYPE"));
				finAdjOffsetsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjOffsetsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));				
				return finAdjOffsetsVb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryErrorMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjOffsetsNewVb finAdjOffsetsVb = new FinAdjOffsetsNewVb();
				finAdjOffsetsVb.setCountry(rs.getString("COUNTRY"));
				finAdjOffsetsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjOffsetsVb.setOffsetType(rs.getInt("OFFSET_TYPE"));
				finAdjOffsetsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjOffsetsVb.setErrorDesc(rs.getString("ERROR_DESC"));				
				return finAdjOffsetsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjOffsetsNewVb finAdjOffsetsVb = new FinAdjOffsetsNewVb();
				finAdjOffsetsVb.setCountry(rs.getString("COUNTRY"));
				finAdjOffsetsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjOffsetsVb.setOffsetTypeNt(rs.getInt("OFFSET_TYPE_NT"));
				finAdjOffsetsVb.setOffsetType(rs.getInt("OFFSET_TYPE"));
				finAdjOffsetsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjOffsetsVb.setFaReasonCodeNt(rs.getInt("FA_REASON_CODE_NT"));
				finAdjOffsetsVb.setFaReasonCode(rs.getInt("FA_REASON_CODE"));
				finAdjOffsetsVb.setSupplement(rs.getString("SUPPLEMENT"));
				finAdjOffsetsVb.setOriginatingOuc(rs.getString("ORIGINATING_OUC"));
				finAdjOffsetsVb.setCurrencyOffset(rs.getString("CURRENCY_OFFSET"));
				finAdjOffsetsVb.setFinancialDly(rs.getString("FINANCIAL_DLY"));
				finAdjOffsetsVb.setElemintationAdj(rs.getString("ELIMINATION_ADJ"));
				finAdjOffsetsVb.setMinorityInterestFlag(rs.getString("MINORITY_INTEREST_FLAG"));
				finAdjOffsetsVb.setFdFactor(rs.getString("FD_FACTOR"));
				finAdjOffsetsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				if(rs.getString("BAL_TYPE") != null){
					finAdjOffsetsVb.setBalType(rs.getString("BAL_TYPE"));
				}else{
					finAdjOffsetsVb.setBalType("-1");
				}				
				finAdjOffsetsVb.setPostedStatusAt(rs.getInt("POSTED_STATUS_AT"));
				finAdjOffsetsVb.setPostedStatus(rs.getString("POSTED_STATUS"));
				finAdjOffsetsVb.setFinAdjOffsetStatusNt(rs.getInt("FIN_ADJ_OFFSET_STATUS_NT"));
				finAdjOffsetsVb.setFinAdjOffsetStatus(rs.getInt("FIN_ADJ_OFFSET_STATUS"));
				finAdjOffsetsVb.setDbStatus(rs.getInt("FIN_ADJ_OFFSET_STATUS"));
				finAdjOffsetsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finAdjOffsetsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finAdjOffsetsVb.setMaker(rs.getLong("MAKER"));
				finAdjOffsetsVb.setVerifier(rs.getLong("VERIFIER"));
				finAdjOffsetsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finAdjOffsetsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finAdjOffsetsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return finAdjOffsetsVb;
			}
		};
		return mapper;
	}
	public List<FinAdjOffsetsNewVb> getQueryPopupResults(FinAdjOffsetsNewVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK,  TAppr.OFFSET_TYPE ," +
			" TAppr.ADJ_REFERENCE, TAppr.RECORD_INDICATOR  From FIN_ADJ_OFFSETS TAppr ");

		String strWhereNotExists = new String( " Not Exists (Select 'X' From FIN_ADJ_OFFSETS_PEND TPend" +
			" Where TPend.COUNTRY = TAppr.COUNTRY" +
			" And TPend.LE_BOOK = TAppr.LE_BOOK" +
			" And TPend.OFFSET_TYPE = TAppr.OFFSET_TYPE" +
			" And TPend.ADJ_REFERENCE = TAppr.ADJ_REFERENCE)  ");

		
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK,  TPend.OFFSET_TYPE, " +
				                                              " TPend.ADJ_REFERENCE  , TPend.RECORD_INDICATOR From FIN_ADJ_OFFSETS_PEND TPend ");
		try
		{
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY LIKE ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [OFFSET_TYPE] should be included in the query
			if (dObj.getOffsetType() != -1)
			{
				params.addElement(new Integer(dObj.getOffsetType()));
				CommonUtils.addToQuery("TAppr.OFFSET_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OFFSET_TYPE = ?", strBufPending);
			}

			//check if the column [ADJ_REFERENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAdjReference()))
			{
				params.addElement("%" + dObj.getAdjReference() + "%");
				CommonUtils.addToQuery("TAppr.ADJ_REFERENCE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ADJ_REFERENCE LIKE ?", strBufPending);
			}

			//check if the column [FA_REASON_CODE] should be included in the query
			if (dObj.getFaReasonCode() != -1)
			{
				params.addElement(new Integer(dObj.getFaReasonCode()));
				CommonUtils.addToQuery("TAppr.FA_REASON_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FA_REASON_CODE = ?", strBufPending);
			}
			
			if (dObj.getFinAdjOffsetStatus() != -1)
			{
				params.addElement(dObj.getFinAdjOffsetStatus());
				CommonUtils.addToQuery("TAppr.FIN_ADJ_OFFSET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIN_ADJ_OFFSET_STATUS = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getPostedStatus()) && !"-1".equalsIgnoreCase(dObj.getPostedStatus()))
			{
				params.addElement(dObj.getPostedStatus());
				CommonUtils.addToQuery("TAppr.POSTED_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POSTED_STATUS = ?", strBufPending);
			}

			//check if the column [SUPPLEMENT] should be included in the query
			if (ValidationUtil.isValid(dObj.getSupplement()))
			{
				params.addElement("%" + dObj.getSupplement().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.SUPPLEMENT) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SUPPLEMENT) LIKE ?", strBufPending);
			}

			//check if the column [ORIGINATING_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getOriginatingOuc()))
			{
				params.addElement("%" + dObj.getOriginatingOuc() + "%");
				CommonUtils.addToQuery("TAppr.ORIGINATING_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ORIGINATING_OUC LIKE ?", strBufPending);
			}

			//check if the column [CURRENCY_OFFSET] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrencyOffset()) && !"-1".equalsIgnoreCase(dObj.getCurrencyOffset()))
			{
				params.addElement(dObj.getCurrencyOffset() );
				CommonUtils.addToQuery("TAppr.CURRENCY_OFFSET = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY_OFFSET = ?", strBufPending);
			}
			//check if the column [FINANCIAL_DLY] should be included in the query
/*			if (ValidationUtil.isValid(dObj.getFinancialDly()))
			{
				params.addElement(dObj.getFinancialDly());
				CommonUtils.addToQuery("TAppr.FINANCIAL_DLY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FINANCIAL_DLY = ?", strBufPending);
			}
			//check if the column [ELIMINATION_ADJ] should be included in the query
			if (ValidationUtil.isValid(dObj.getElemintationAdj()))
			{
				params.addElement(dObj.getElemintationAdj());
				CommonUtils.addToQuery("TAppr.ELIMINATION_ADJ = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ELIMINATION_ADJ = ?", strBufPending);
			}
			
			//check if the column [MINORITY_INTEREST_FLAG] should be included in the query
			if (ValidationUtil.isValid(dObj.getMinorityInterestFlag()))
			{
				params.addElement(dObj.getMinorityInterestFlag());
				CommonUtils.addToQuery("TAppr.MINORITY_INTEREST_FLAG = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MINORITY_INTEREST_FLAG = ?", strBufPending);
			}*/

			//check if the column [FD_FACTOR] should be included in the query
			if (ValidationUtil.isValid(dObj.getFdFactor()) && !"0".equalsIgnoreCase(dObj.getFdFactor()))
			{
				params.addElement(dObj.getFdFactor());
				CommonUtils.addToQuery("TAppr.FD_FACTOR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FD_FACTOR = ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getBalType()) && !"-1".equalsIgnoreCase(dObj.getBalType()))
			{
				params.addElement(new Integer(dObj.getBalType()));
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, OFFSET_TYPE, ADJ_REFERENCE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params,getQueryPopupMapper());
			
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
	public List<FinAdjOffsetsNewVb> getQueryResults(FinAdjOffsetsNewVb dObj, int intStatus){

		List<FinAdjOffsetsNewVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.OFFSET_TYPE_NT, TAppr.OFFSET_TYPE," +
				"TAppr.ADJ_REFERENCE, TAppr.FA_REASON_CODE_NT," +
				"TAppr.FA_REASON_CODE, TAppr.SUPPLEMENT, TAppr.ORIGINATING_OUC," +
				"TAppr.CURRENCY_OFFSET, TAppr.FINANCIAL_DLY, TAppr.ELIMINATION_ADJ, TAppr.MINORITY_INTEREST_FLAG, " +
				"TAppr.FD_FACTOR, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE," +
				"TAppr.POSTED_STATUS_AT, TAppr.POSTED_STATUS, TAppr.FIN_ADJ_OFFSET_STATUS_NT," +
				"TAppr.FIN_ADJ_OFFSET_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_OFFSETS TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.OFFSET_TYPE = ? AND TAppr.ADJ_REFERENCE = ?");

			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.OFFSET_TYPE_NT, TPend.OFFSET_TYPE," +
				"TPend.ADJ_REFERENCE, TPend.FA_REASON_CODE_NT," +
				"TPend.FA_REASON_CODE, TPend.SUPPLEMENT, TPend.ORIGINATING_OUC," +
				"TPend.CURRENCY_OFFSET, TPend.FINANCIAL_DLY, TPend.ELIMINATION_ADJ, TPend.MINORITY_INTEREST_FLAG, " +
				"TPend.FD_FACTOR, TPend.BAL_TYPE, TPend.BAL_TYPE_NT," +
				"TPend.POSTED_STATUS_AT, TPend.POSTED_STATUS, TPend.FIN_ADJ_OFFSET_STATUS_NT," +
				"TPend.FIN_ADJ_OFFSET_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_OFFSETS_PEND TPend " + 
			"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.OFFSET_TYPE = ? AND TPend.ADJ_REFERENCE = ?");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
			objParams[2] = new Integer(dObj.getOffsetType());	//[OFFSET_TYPE]
			objParams[3] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]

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
	public List<FinAdjOffsetsNewVb> getQueryResultsForFinAdjErrors(FinAdjOffsetsNewVb dObj)
	{
		List<FinAdjOffsetsNewVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.OFFSET_TYPE, TAppr.ADJ_REFERENCE,  TAppr.ERROR_DESC " +
                             " From FIN_ADJ_OFFSETS_VAL_ERRORS TAppr " +
                            	" Where TAppr.COUNTRY = '"+dObj.getCountry()+"' AND TAppr.LE_BOOK = '"+dObj.getLeBook()+"' "
                            			+ "AND OFFSET_TYPE = "+dObj.getOffsetType()+" AND TAppr.ADJ_REFERENCE = '"+dObj.getAdjReference()+"' ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getOffsetType());	//[OFFSET_TYPE]
		objParams[3] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]

		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getQueryErrorMapper());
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
	@Override
	protected List<FinAdjOffsetsNewVb> selectApprovedRecord(FinAdjOffsetsNewVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<FinAdjOffsetsNewVb> doSelectPendingRecord(FinAdjOffsetsNewVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinAdjOffsets";
		serviceDesc = CommonUtils.getResourceManger().getString("finAdjOffsets");
		tableName = "FIN_ADJ_OFFSETS";
		childTableName = "FIN_ADJ_OFFSETS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FinAdjOffsetsNewVb records){return records.getFinAdjOffsetStatus();}

	@Override
	protected void setStatus(FinAdjOffsetsNewVb vObject,int status){vObject.setFinAdjOffsetStatus(status);}

	@Override
	protected int doInsertionAppr(FinAdjOffsetsNewVb vObject){
		String query = "Insert Into FIN_ADJ_OFFSETS( COUNTRY,  LE_BOOK, OFFSET_TYPE_NT , OFFSET_TYPE, ADJ_REFERENCE, FA_REASON_CODE_NT, FA_REASON_CODE, "+
				  "SUPPLEMENT, ORIGINATING_OUC, CURRENCY_OFFSET, FD_FACTOR, BAL_TYPE_NT, BAL_TYPE, FINANCIAL_DLY, ELIMINATION_ADJ, MINORITY_INTEREST_FLAG,  " +
				  "POSTED_STATUS_AT, POSTED_STATUS, FIN_ADJ_OFFSET_STATUS_NT , FIN_ADJ_OFFSET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER,  " +
				  "INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? , GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetTypeNt(),
			 vObject.getOffsetType(), vObject.getAdjReference(), vObject.getFaReasonCodeNt(),
			 vObject.getFaReasonCode(), vObject.getSupplement(), vObject.getOriginatingOuc(),
			 vObject.getCurrencyOffset(), vObject.getFdFactor(),vObject.getBalTypeNt(),vObject.getBalType(),   vObject.getFinancialDly(), vObject.getElemintationAdj(),
			 vObject.getMinorityInterestFlag(), vObject.getPostedStatusAt(),
			 vObject.getPostedStatus(), vObject.getFinAdjOffsetStatusNt(), vObject.getFinAdjOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FinAdjOffsetsNewVb vObject){
		String query = "Insert Into FIN_ADJ_OFFSETS_PEND( COUNTRY,  LE_BOOK, OFFSET_TYPE_NT , OFFSET_TYPE, ADJ_REFERENCE, FA_REASON_CODE_NT, FA_REASON_CODE, "+
				  "SUPPLEMENT, ORIGINATING_OUC, CURRENCY_OFFSET, FD_FACTOR, BAL_TYPE_NT, BAL_TYPE, FINANCIAL_DLY, ELIMINATION_ADJ, MINORITY_INTEREST_FLAG,  " +
				  "POSTED_STATUS_AT, POSTED_STATUS, FIN_ADJ_OFFSET_STATUS_NT , FIN_ADJ_OFFSET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER,  " +
				  "INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? , GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetTypeNt(),
			 vObject.getOffsetType(), vObject.getAdjReference(), vObject.getFaReasonCodeNt(),
			 vObject.getFaReasonCode(), vObject.getSupplement(), vObject.getOriginatingOuc(),
			 vObject.getCurrencyOffset(), vObject.getFdFactor(),vObject.getBalTypeNt(),vObject.getBalType(),   vObject.getFinancialDly(), vObject.getElemintationAdj(),
			 vObject.getMinorityInterestFlag(), vObject.getPostedStatusAt(),
			 vObject.getPostedStatus(), vObject.getFinAdjOffsetStatusNt(), vObject.getFinAdjOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(FinAdjOffsetsNewVb vObject){

		String query = "Insert Into FIN_ADJ_OFFSETS_PEND( COUNTRY,  LE_BOOK, OFFSET_TYPE_NT , OFFSET_TYPE, ADJ_REFERENCE, FA_REASON_CODE_NT, FA_REASON_CODE, "+
				  "SUPPLEMENT, ORIGINATING_OUC, CURRENCY_OFFSET, FD_FACTOR, BAL_TYPE_NT, BAL_TYPE, FINANCIAL_DLY, ELIMINATION_ADJ, MINORITY_INTEREST_FLAG,  " +
				  "POSTED_STATUS_AT, POSTED_STATUS, FIN_ADJ_OFFSET_STATUS_NT , FIN_ADJ_OFFSET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER,  " +
				  "INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? , GetDate(), CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetTypeNt(),
			 vObject.getOffsetType(), vObject.getAdjReference(), vObject.getFaReasonCodeNt(),
			 vObject.getFaReasonCode(), vObject.getSupplement(), vObject.getOriginatingOuc(),
			 vObject.getCurrencyOffset(), vObject.getFdFactor(),vObject.getBalTypeNt(),vObject.getBalType(),   vObject.getFinancialDly(), vObject.getElemintationAdj(),
			 vObject.getMinorityInterestFlag(), vObject.getPostedStatusAt(),
			 vObject.getPostedStatus(), vObject.getFinAdjOffsetStatusNt(), vObject.getFinAdjOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FinAdjOffsetsNewVb vObject){
		String query = "Update FIN_ADJ_OFFSETS Set " + 
		"OFFSET_TYPE_NT = ?, FA_REASON_CODE_NT = ?, FA_REASON_CODE = ?, SUPPLEMENT = ?, ORIGINATING_OUC = ?, " + 
		" CURRENCY_OFFSET = ?, FD_FACTOR = ?, FINANCIAL_DLY = ?, ELIMINATION_ADJ = ?, BAL_TYPE_NT = ?, BAL_TYPE = ?, " + 
		" MINORITY_INTEREST_FLAG = ?, POSTED_STATUS_AT = ?, POSTED_STATUS = ?, " + 
		" FIN_ADJ_OFFSET_STATUS_NT = ?, FIN_ADJ_OFFSET_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And OFFSET_TYPE = ? " +
		" And ADJ_REFERENCE = ? ";

		Object args[] = {vObject.getOffsetTypeNt(), vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(),
		 vObject.getSupplement(), vObject.getOriginatingOuc(), vObject.getCurrencyOffset(),
		 vObject.getFdFactor(), vObject.getFinancialDly(), vObject.getElemintationAdj(), vObject.getBalTypeNt(),
		 vObject.getBalType(), vObject.getMinorityInterestFlag(), vObject.getPostedStatusAt(),
		 vObject.getPostedStatus(), vObject.getFinAdjOffsetStatusNt(), vObject.getFinAdjOffsetStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getOffsetType(), 
		vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	public int doUpdatePend(FinAdjOffsetsNewVb vObject){
		String query = "Update FIN_ADJ_OFFSETS_PEND Set " + 
		"OFFSET_TYPE_NT = ?, FA_REASON_CODE_NT = ?, FA_REASON_CODE = ?, SUPPLEMENT = ?, ORIGINATING_OUC = ?, " + 
		" CURRENCY_OFFSET = ?, FD_FACTOR = ?, FINANCIAL_DLY = ?, ELIMINATION_ADJ = ?, BAL_TYPE_NT = ?, BAL_TYPE = ?, " + 
		" MINORITY_INTEREST_FLAG = ?, POSTED_STATUS_AT = ?, POSTED_STATUS = ?, " + 
		" FIN_ADJ_OFFSET_STATUS_NT = ?, FIN_ADJ_OFFSET_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And OFFSET_TYPE = ? " +
		" And ADJ_REFERENCE = ? ";

		Object args[] = {vObject.getOffsetTypeNt(), vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(),
		 vObject.getSupplement(), vObject.getOriginatingOuc(), vObject.getCurrencyOffset(),
		 vObject.getFdFactor(), vObject.getFinancialDly(), vObject.getElemintationAdj(), vObject.getBalTypeNt(),
		 vObject.getBalType(), vObject.getMinorityInterestFlag(), vObject.getPostedStatusAt(),
		 vObject.getPostedStatus(), vObject.getFinAdjOffsetStatusNt(), vObject.getFinAdjOffsetStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getOffsetType(), 
		vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FinAdjOffsetsNewVb vObject){
		String query = "Delete From FIN_ADJ_OFFSETS Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"OFFSET_TYPE = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetType(), 
			 vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FinAdjOffsetsNewVb vObject){
		String query = "Delete From FIN_ADJ_OFFSETS_PEND Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"OFFSET_TYPE = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetType(), 
			 vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(FinAdjOffsetsNewVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " OFFSET_TYPE:" + vObject.getOffsetType();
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


	@Override
	protected String getAuditString(FinAdjOffsetsNewVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOffsetTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOffsetType());
			strAudit.append("!|#");
			if(vObject.getAdjReference() != null)
				strAudit.append(vObject.getAdjReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFaReasonCodeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFaReasonCode());
			strAudit.append("!|#");
			if(vObject.getSupplement() != null)
				strAudit.append(vObject.getSupplement().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOriginatingOuc() != null)
				strAudit.append(vObject.getOriginatingOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCurrencyOffset() != null)
				strAudit.append(vObject.getCurrencyOffset().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFdFactor());
			strAudit.append("!|#");
			
			if(vObject.getFinancialDly() != null)
				strAudit.append(vObject.getFinancialDly().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getElemintationAdj() != null)
				strAudit.append(vObject.getElemintationAdj().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMinorityInterestFlag() != null)
				strAudit.append(vObject.getMinorityInterestFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			
			if(vObject.getBalType() != null)
				strAudit.append(vObject.getBalType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPostedStatusAt());
			strAudit.append("!|#");
			if(vObject.getPostedStatus() != null)
				strAudit.append(vObject.getPostedStatus().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFinAdjOffsetStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFinAdjOffsetStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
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
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(FinAdjOffsetsNewVb vObject) throws RuntimeCustomException{
		List<FinAdjOffsetsNewVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		vObject.setMaker(intCurrentUserId);
		vObject.setRecordIndicator(1);
		vObject.setFinAdjOffsetStatus(10);
		vObject.setPostedStatus("N");
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0 ){
			int staticDeletionFlag = getStatus(((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0));
			if (staticDeletionFlag == Constants.PASSIVATE){
				logger.info("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			else
			{
				logger.info("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);
		
		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			FinAdjOffsetsNewVb vObjectLocal = ((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0);
			if (vObjectLocal.getRecordIndicator() == 1){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			logger.error("Collection size is greater than zero - Duplicate record found");
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{
			// Try inserting the record
			vObject.setVerifier(0);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			vObject.setRecordIndicator(Constants.STATUS_UPDATE);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		//FRL Memo Mapping Filter table insertion	
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb : vObject.getFrlMemoMappingsNewList()){
			if(frlMemoMappingsNewVb.isChecked()){
				frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
				frlMemoMappingsNewVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinAdjOffsetsFilterDao().doInsertRecordForNonTrans(frlMemoMappingsNewVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Offsets - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Offsets - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doValidateRecord(FinAdjOffsetsNewVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		try {
			return doValidateRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Modify.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	protected ExceptionCode doValidateRecordForNonTrans(FinAdjOffsetsNewVb vObject) throws RuntimeCustomException {
		List<FinAdjOffsetsNewVb> collTemp = null;
		FinAdjOffsetsNewVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = ((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0);

			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				vObject.setInternalStatus(Constants.STATUS_INSERT);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				vObject.setInternalStatus(Constants.STATUS_UPDATE);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(FinAdjOffsetsNewVb vObject) throws RuntimeCustomException {
		List<FinAdjOffsetsNewVb> collTemp = null;
		FinAdjOffsetsNewVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = ((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() > 0){
				vObjectlocal = ((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
		}
		if(vObject.getFrlMemoMappingsNewList() != null && vObject.getFrlMemoMappingsNewList().size() > 0){
			for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					if(lObject.isNewRecord()){
						lObject.setCountry(vObject.getCountry());
						lObject.setLeBook(vObject.getLeBook());
						lObject.setAdjReference(vObject.getAdjReference());
						lObject.setOffsetType(vObject.getOffsetType());
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjOffsetsFilterDao().doInsertRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Offsets  - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Offsets  - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else{
						exceptionCode = getFinAdjOffsetsFilterDao().doUpdateRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Offsets  - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Offsets  - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			}
		}
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public FinAdjOffsetsNewVb callProcedureValidation(FinAdjOffsetsNewVb vObject){
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (FinAdjOffsetsNewVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private FinAdjOffsetsNewVb vObject = null;
		public MyCallableStatementCreator(FinAdjOffsetsNewVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("EXEC PR_FIN_ADJ_OFFSETS_VALIDATION ?, ?, ?, ?, ?, ?, ?");
			cs.setString(1, vObject.getCountry());     //Country
			cs.setString(2, vObject.getLeBook());     //LE Book
			cs.setInt(3, vObject.getOffsetType());     //Offset_type
			cs.setString(4, vObject.getAdjReference());     //Adj_Reference
			cs.registerOutParameter(5, java.sql.Types.INTEGER); // 20 or 30 status
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); // (C-Completed, E-Error, P-Partial Completed(warning), F-Fatal(if table not available etc.))
			cs.registerOutParameter(7, java.sql.Types.VARCHAR); // Fatel Error Message
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
	    	vObject.setFinAdjOffsetStatus(cs.getInt(5));
	        vObject.setProStatusDesc(cs.getString(6));
	        vObject.setProFatelErrorDesc(cs.getString(7));
            return vObject;
		}
	}
	@Override
	public ExceptionCode doApproveForTransaction(FinAdjOffsetsNewVb vObject, boolean staticDelete) throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Authorize";
		setServiceDefaults();
		return doApproveRecord(vObject,staticDelete);
	}
	public ExceptionCode doApproveRecord(FinAdjOffsetsNewVb vObject, boolean staticDelete) throws RuntimeCustomException {
		FinAdjOffsetsNewVb oldContents = null;
		FinAdjOffsetsNewVb vObjectlocal = null;
		List<FinAdjOffsetsNewVb> collTempPend = null;
		List<FinAdjOffsetsNewVb> collTempOrg = null;
		ExceptionCode exceptionCode = null;
		FinAdjOffsetsNewVb vObjectlocalHint = null;
		int	retValHint;
		
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(FrlMemoMappingsNewVb lObject :vObject.getFrlMemoMappingsNewList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(!isChildSelected){
				if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
					exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// See if such a pending request exists in the pending table
				vObject.setVerifier(intCurrentUserId);//monday
				vObject.setRecordIndicator(Constants.STATUS_ZERO);//monday
				collTempPend = doSelectPendingRecord(vObject);
				if (collTempPend == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (collTempPend.size() == 0){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				vObjectlocal = collTempPend.get(0);
				if (vObjectlocal.getMaker() == intCurrentUserId){
					exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If it's NOT addition, collect the existing record contents from the
				// Approved table and keep it aside, for writing audit information later.
				collTempOrg = selectApprovedRecord(vObject);
				
				if( collTempOrg != null && collTempOrg.size() != Constants.STATUS_ZERO)
				{
					oldContents = collTempOrg.get(0);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE  && collTempOrg.size()  == 0 ){
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setFinAdjOffsetStatus(Constants.FIN_ADJ_APPROVE_STATUS);
					vObjectlocal.setVerifier(intCurrentUserId);
					retVal = doInsertionAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					vObject.setDateCreation(systemDate);
					strApproveOperation = "Add";
				}else if (vObjectlocal.getRecordIndicator() == 1 && collTempOrg.size() !=0){  // Modify authorization
					vObjectlocal.setFinAdjOffsetStatus(Constants.FIN_ADJ_APPROVE_STATUS);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(intCurrentUserId);
					// Modify the existing contents of the record in Approved table
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Modify";
				}else if (vObjectlocal.getRecordIndicator() == 2  && collTempOrg.size() !=0  ){  // Modify authorization
					vObjectlocal.setFinAdjOffsetStatus(Constants.FIN_ADJ_INACTIVE_STATUS);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(intCurrentUserId);
					// Modify the existing contents of the record in Approved table
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Modify";
				}else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){  // Delete authorization
					if(vObject.isStaticDelete()){
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setFinAdjOffsetStatus(Constants.FIN_ADJ_DELETE_STATUS);
						vObjectlocal.setVerifier(intCurrentUserId);
						// Update the existing record status in the Approved table to delete 
						retVal = doUpdateAppr(vObjectlocal);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
						vObject.setFinAdjOffsetStatus(60);
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}else{
						// Delete the existing record from the Approved table 
						retVal = doDeleteAppr(vObjectlocal);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
						vObject.setRecordIndicator(-1);
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}
					// Set the current operation to write to audit log
					strApproveOperation = "Delete";
				}
				else{
					exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
					throw buildRuntimeCustomException(exceptionCode);
				}

				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Set the internal status to Approved
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()) 
					exceptionCode = writeAuditLog(null, oldContents);
				else
					exceptionCode = writeAuditLog(vObject, oldContents);
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
					throw buildRuntimeCustomException(exceptionCode);
				}
				List<FrlMemoMappingsNewVb> lvOff =  vObject.getFrlMemoMappingsNewList();
				//If None of the child is selected make a query and get all leboffsets for lebook.
				FrlMemoMappingsNewVb dObj = new FrlMemoMappingsNewVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setAdjReference(vObject.getAdjReference());
				dObj.setOffsetType(vObject.getOffsetType());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				lvOff = getFinAdjOffsetsFilterDao().getQueryResults(dObj, Constants.STATUS_PENDING);
				for(FrlMemoMappingsNewVb lObject : lvOff){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFinAdjOffsetsFilterDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Offsets - Approve - Failed ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Offsets - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					if(!isChildSelected){
						updateofChildDelete(lObject, vObject.getFrlMemoMappingsNewList());
					}
				}
			}
			if(isChildSelected){
				for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjOffsetsFilterDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Offsets - Approve - Failed ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Offsets - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(FinAdjOffsetsNewVb vObject) throws RuntimeCustomException {
		FinAdjOffsetsNewVb vObjectlocal = null;
		List<FinAdjOffsetsNewVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			vObjectlocal = ((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0);
			int intStaticDeletionFlag = getStatus(vObjectlocal);
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		if(vObjectlocal==null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
		    vObjectlocal=((ArrayList<FinAdjOffsetsNewVb>)collTemp).get(0);
		    vObjectlocal.setDateCreation(vObject.getDateCreation());
		}
		vObjectlocal.setDateCreation(vObject.getDateCreation());
		vObjectlocal.setMaker(getIntCurrentUserId());
		vObjectlocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectlocal.setVerifier(0);
		vObjectlocal.setFinAdjOffsetStatus(30);
		vObject.setFinAdjOffsetStatus(30);
		vObjectlocal.setPostedStatus(vObject.getPostedStatus());
		
		retVal = doInsertionPendWithDc(vObjectlocal);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		vObject.setMaker(getIntCurrentUserId());
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FinAdjOffsetsNewVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb :vObject.getFrlMemoMappingsNewList()){
			if(frlMemoMappingsNewVb.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}	
	
	private ExceptionCode doDeleteApprChildRecord(FinAdjOffsetsNewVb vObject){
		ExceptionCode exceptionCode = null;
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb  : vObject.getFrlMemoMappingsNewList()){
			if(frlMemoMappingsNewVb.isChecked()){
				frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
				frlMemoMappingsNewVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinAdjOffsetsFilterDao().doDeleteApprRecordForNonTrans(frlMemoMappingsNewVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Offsets - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Offsets - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprParentRecord(FinAdjOffsetsNewVb vObject){
		List<FinAdjOffsetsNewVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		FinAdjOffsetsNewVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getFinFrmFilterStatus()== Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setFinFrmFilterStatus(Constants.PASSIVATE);
			vObject.setFinFrmFilterStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
		frlMemoMappingsNewVb.setCountry(vObject.getCountry());
		frlMemoMappingsNewVb.setLeBook(vObject.getLeBook());
		frlMemoMappingsNewVb.setAdjReference(vObject.getAdjReference());
		frlMemoMappingsNewVb.setOffsetType(vObject.getOffsetType());
		frlMemoMappingsNewVb.setRecordIndicator(0);
		frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
		frlMemoMappingsNewVb.setStaticDelete(vObject.isStaticDelete());
		List<FrlMemoMappingsNewVb> frlMemoMappingsNewVbs = getFinAdjOffsetsFilterDao().getQueryResults(frlMemoMappingsNewVb, Constants.STATUS_ZERO);
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb2 : frlMemoMappingsNewVbs){
			frlMemoMappingsNewVb2.setVerificationRequired(vObject.isVerificationRequired());
			frlMemoMappingsNewVb2.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getFinAdjOffsetsFilterDao().doDeleteApprRecordForNonTrans(frlMemoMappingsNewVb2);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Offsets - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Offsets - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(frlMemoMappingsNewVb2, vObject.getFrlMemoMappingsNewList());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setFinFrmFilterStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private void updateofChildDelete(FrlMemoMappingsNewVb vObject,List<FrlMemoMappingsNewVb> frlMemoMappingsNewVbs){
		if(frlMemoMappingsNewVbs == null || frlMemoMappingsNewVbs.isEmpty() || vObject == null)
			return;
		for(FrlMemoMappingsNewVb lObject :frlMemoMappingsNewVbs){
			if(lObject.getCountry() == vObject.getCountry()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFinFrmFilterStatus(vObject.getFinFrmFilterStatus());
			}
		}
	}
	public void setPendingRecordCount(FinAdjOffsetsNewVb objectTemp) {
		final int intKeyFieldsCount = 4;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From FIN_ADJ_OFFSETS_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And TPend.ADJ_REFERENCE = ? AND OFFSET_TYPE = ?  ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getAdjReference());
		objParams[3] = objectTemp.getOffsetType();
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing pending query");
				int count = getJdbcTemplate().queryForInt(strQueryPend.toString(),objParams);
				objectTemp.setPendingRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

		}
	}
	public void setOffsetRecordCount(FinAdjOffsetsNewVb objectTemp) {
		final int intKeyFieldsCount = 4;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From FIN_ADJ_OFFSETS TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And TAppr.ADJ_REFERENCE = ? AND OFFSET_TYPE = ?  ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getAdjReference());
		objParams[3] = objectTemp.getOffsetType();
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setOffsetRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));

		}
	}
	public FinAdjOffsetsFilterDao getFinAdjOffsetsFilterDao() {
		return finAdjOffsetsFilterDao;
	}
	public void setFinAdjOffsetsFilterDao(FinAdjOffsetsFilterDao finAdjOffsetsFilterDao) {
		this.finAdjOffsetsFilterDao = finAdjOffsetsFilterDao;
	}
	@Override
	public ExceptionCode doRejectRecord(FinAdjOffsetsNewVb vObject)throws RuntimeCustomException {
		FinAdjOffsetsNewVb vObjectlocal = null;
		FinAdjOffsetsNewVb vObjectlocalHint = null;
		List<FinAdjOffsetsNewVb> collTemp = null;
		List<FinAdjOffsetsNewVb> collTempHint = null;
		int	retValHint;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			if(vObject.getFrlMemoMappingsNewList() != null && vObject.getFrlMemoMappingsNewList().size() > 0){
				for(FrlMemoMappingsNewVb lObject :vObject.getFrlMemoMappingsNewList()){
					if(lObject.isChecked()){
						isChildSelected = true;
					}
				}
			}
			if(isChildSelected){
				for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewList()){
					if(lObject  != null  && lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjOffsetsFilterDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Offsets - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Offsets - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			else{
				collTemp = doSelectPendingRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (collTemp.size() == 0){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				vObjectlocal = collTemp.get(0);
				if (deletePendingRecord(vObjectlocal) == 0){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				FrlMemoMappingsNewVb dObj = new FrlMemoMappingsNewVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setAdjReference(vObject.getAdjReference());
				dObj.setOffsetType(vObject.getOffsetType());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<FrlMemoMappingsNewVb> frlMemoMappingsLst = (List<FrlMemoMappingsNewVb>) getFinAdjOffsetsFilterDao().getQueryResults(dObj, Constants.STATUS_PENDING);
				if(frlMemoMappingsLst != null && frlMemoMappingsLst.size() > 0){
					for(FrlMemoMappingsNewVb lObject : frlMemoMappingsLst){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjOffsetsFilterDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Offsets - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Offsets - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateRIofChildDelete(lObject, vObject.getFrlMemoMappingsNewList());
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
				   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	
	private void updateRIofChildDelete(FrlMemoMappingsNewVb pObject,List<FrlMemoMappingsNewVb> frList){
		if(frList == null || frList.isEmpty() || pObject == null)
			return;
		for(FrlMemoMappingsNewVb lObject :frList){
			if(lObject.getFilterSequence() == pObject.getFilterSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setFinFrmFilterStatus(pObject.getFinFrmFilterStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}	
}