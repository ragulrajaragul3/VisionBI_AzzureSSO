package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AllocationFixedAmountsVb;

public class AllocationFixedAmountsDao extends AbstractDao<AllocationFixedAmountsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationFixedAmountsVb allocationFixedAmountsVb = new AllocationFixedAmountsVb();
				allocationFixedAmountsVb.setYear(rs.getString("YEAR"));
				allocationFixedAmountsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationFixedAmountsVb.setFaSequence(rs.getString("FA_SEQUENCE"));
				allocationFixedAmountsVb.setFixedAmount(rs.getString("FIXED_AMOUNT"));
				allocationFixedAmountsVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationFixedAmountsVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationFixedAmountsVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationFixedAmountsVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationFixedAmountsVb.setFaCurrency(rs.getString("FA_CURRENCY"));
				allocationFixedAmountsVb.setFixedAmountStatusNt(rs.getInt("FIXED_AMOUNT_STATUS_NT"));
				allocationFixedAmountsVb.setFixedAmountStatus(rs.getInt("FIXED_AMOUNT_STATUS"));
				allocationFixedAmountsVb.setDbStatus(rs.getInt("FIXED_AMOUNT_STATUS"));
				allocationFixedAmountsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationFixedAmountsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationFixedAmountsVb.setMaker(rs.getInt("MAKER"));
				allocationFixedAmountsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationFixedAmountsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationFixedAmountsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationFixedAmountsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationFixedAmountsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationFixedAmountsVb allocationFixedAmountsVb = new AllocationFixedAmountsVb();
				allocationFixedAmountsVb.setYear(rs.getString("YEAR"));
				allocationFixedAmountsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationFixedAmountsVb.setFaSequence(rs.getString("FA_SEQUENCE"));
				allocationFixedAmountsVb.setFixedAmount(rs.getString("FIXED_AMOUNT"));
				allocationFixedAmountsVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationFixedAmountsVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationFixedAmountsVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationFixedAmountsVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationFixedAmountsVb.setFaCurrency(rs.getString("FA_CURRENCY"));
				allocationFixedAmountsVb.setFixedAmountStatusNt(rs.getInt("FIXED_AMOUNT_STATUS_NT"));
				allocationFixedAmountsVb.setFixedAmountStatus(rs.getInt("FIXED_AMOUNT_STATUS"));
				allocationFixedAmountsVb.setDbStatus(rs.getInt("FIXED_AMOUNT_STATUS"));
				allocationFixedAmountsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationFixedAmountsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationFixedAmountsVb.setMaker(rs.getInt("MAKER"));
				allocationFixedAmountsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationFixedAmountsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationFixedAmountsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationFixedAmountsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationFixedAmountsVb;
			}
		};
		return mapper;
	}
	public List<AllocationFixedAmountsVb> getQueryResults(AllocationFixedAmountsVb dObj){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.FA_SEQUENCE," +
				"RTRIM(LTRIM(format(TAppr.FIXED_AMOUNT,'N2'))) as FIXED_AMOUNT, TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU, TAppr.RECEIVE_PRODUCT," +
				"TAppr.FA_CURRENCY, TAppr.FIXED_AMOUNT_STATUS_NT," +
				"TAppr.FIXED_AMOUNT_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_FIXED_AMOUNTS TAppr  ");
			String strWhereNotExists = new String( "Not Exists (Select 'X' From ALLOCATION_FIXED_AMOUNTS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.FA_SEQUENCE = TAppr.FA_SEQUENCE ) ");
			String strWhereNotExistsInPgn = new String("Not Exists (Select 'X' From ALLOCATION_FIXED_AMOUNTS_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.FA_SEQUENCE = TAppr.FA_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.FA_SEQUENCE," +
				"RTRIM(LTRIM(format(TPend.FIXED_AMOUNT,'N2'))) as FIXED_AMOUNT, TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU, TPend.RECEIVE_PRODUCT," +
				"TPend.FA_CURRENCY, TPend.FIXED_AMOUNT_STATUS_NT," +
				"TPend.FIXED_AMOUNT_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_FIXED_AMOUNTS_PEND TPend WHERE Not Exists (Select 'X' From ALLOCATION_FIXED_AMOUNTS_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.FA_SEQUENCE = TPend.FA_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.FA_SEQUENCE," +
					"RTRIM(LTRIM(format(TPgn.FIXED_AMOUNT,'N2'))) as FIXED_AMOUNT, TPgn.RECEIVE_OUC, TPgn.RECEIVE_SBU_AT, TPgn.RECEIVE_SBU, TPgn.RECEIVE_PRODUCT," +
					"TPgn.FA_CURRENCY, TPgn.FIXED_AMOUNT_STATUS_NT," +
					"TPgn.FIXED_AMOUNT_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_FIXED_AMOUNTS_PGN TPgn ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
				CommonUtils.addToQuery("TPgn.YEAR = ?", strBufPgn);
			}
			if (ValidationUtil.isValid(dObj.getAllocationSequence()))
			{
				params.addElement(dObj.getAllocationSequence());
				CommonUtils.addToQuery("TAppr.ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_SEQUENCE = ?", strBufPending);
				CommonUtils.addToQuery("TPgn.ALLOCATION_SEQUENCE = ?", strBufPgn);
			}

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE";
			CommonUtils.addToQuery(strWhereNotExistsInPgn, strBufApprove);
			StringBuffer lPageQuery = new StringBuffer();
			if(dObj.isVerificationRequired())
				lPageQuery.append(strBufPending.toString() + " Union " + strBufPgn.toString());
			else
				lPageQuery.append(strBufApprove.toString() + " Union " + strBufPgn.toString());
			return getQueryPopupResultsPgn(dObj,lPageQuery, strBufApprove, strWhereNotExists, orderBy, params,getMapper());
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
	public List<AllocationFixedAmountsVb> getQueryResults(AllocationFixedAmountsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.FA_SEQUENCE,TAppr.FIXED_AMOUNT,TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT,TAppr.FA_CURRENCY, " + 
			"TAppr.FIXED_AMOUNT_STATUS_NT,TAppr.FIXED_AMOUNT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_FIXED_AMOUNTS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_FIXED_AMOUNTS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.FA_SEQUENCE = TPend.FA_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.FA_SEQUENCE,TPend.FIXED_AMOUNT,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.FA_CURRENCY, " + 
			"TPend.FIXED_AMOUNT_STATUS_NT,TPend.FIXED_AMOUNT_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_FIXED_AMOUNTS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationSequence()))
			{
				params.addElement(dObj.getAllocationSequence());
				CommonUtils.addToQuery("TAppr.ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_SEQUENCE = ?", strBufPending);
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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE";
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
	public List<AllocationFixedAmountsVb> getQueryResultsForReview(AllocationFixedAmountsVb dObj, int intStatus){

		List<AllocationFixedAmountsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.FA_SEQUENCE,TAppr.FIXED_AMOUNT,TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT,TAppr.FA_CURRENCY, " + 
			"TAppr.FIXED_AMOUNT_STATUS_NT,TAppr.FIXED_AMOUNT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FIXED_AMOUNTS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.FA_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.FA_SEQUENCE,TPend.FIXED_AMOUNT,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.FA_CURRENCY, " + 
			"TPend.FIXED_AMOUNT_STATUS_NT,TPend.FIXED_AMOUNT_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FIXED_AMOUNTS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.FA_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new Integer(dObj.getFaSequence());	//[FA_SEQUENCE]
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
	public List<AllocationFixedAmountsVb> selectPendingRecordByPatent(AllocationFixedAmountsVb dObj){

		List<AllocationFixedAmountsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.FA_SEQUENCE,TPend.FIXED_AMOUNT,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.FA_CURRENCY, " + 
			"TPend.FIXED_AMOUNT_STATUS_NT,TPend.FIXED_AMOUNT_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FIXED_AMOUNTS_PEND TPend " +
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.MAKER != ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = dObj.getMaker();	
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public List<AllocationFixedAmountsVb> getPgnQueryResults(AllocationFixedAmountsVb dObj, int intStatus){

		List<AllocationFixedAmountsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT,"+
		"FA_CURRENCY, FIXED_AMOUNT_STATUS_NT, FIXED_AMOUNT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_FIXED_AMOUNTS_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND FA_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = new Integer(dObj.getFaSequence());
		try 
		{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperPgn());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getPgnQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<AllocationFixedAmountsVb> getPgnQueryResults(AllocationFixedAmountsVb dObj){

		List<AllocationFixedAmountsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT,"+
		"FA_CURRENCY, FIXED_AMOUNT_STATUS_NT, FIXED_AMOUNT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_FIXED_AMOUNTS_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		try 
		{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperPgn());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getPgnQueryResults Exception :   ");
			return null;
		}
	}	
	@Override
	protected List<AllocationFixedAmountsVb> selectApprovedRecord(AllocationFixedAmountsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationFixedAmountsVb> doSelectPendingRecord(AllocationFixedAmountsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationFixedAmounts";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationFixedAmounts");
		tableName = "ALLOCATION_FIXED_AMOUNTS";
		childTableName = "ALLOCATION_FIXED_AMOUNTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationFixedAmountsVb records){return records.getFixedAmountStatus();}

	@Override
	protected void setStatus(AllocationFixedAmountsVb vObject,int status){vObject.setFixedAmountStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationFixedAmountsVb vObject){
		String query = "Insert Into ALLOCATION_FIXED_AMOUNTS( " + 
		"YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, " + 
			" FA_CURRENCY, FIXED_AMOUNT_STATUS_NT, FIXED_AMOUNT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getFaSequence(),
			 vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
			 vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationFixedAmountsVb vObject){
		String query = "Insert Into ALLOCATION_FIXED_AMOUNTS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, " + 
			" FA_CURRENCY, FIXED_AMOUNT_STATUS_NT, FIXED_AMOUNT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getFaSequence(),
			 vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
			 vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationFixedAmountsVb vObject){
		String query = "Insert Into ALLOCATION_FIXED_AMOUNTS_PGN( ACTION_ID, " + 
		"YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, " + 
			" FA_CURRENCY, FIXED_AMOUNT_STATUS_NT, FIXED_AMOUNT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getFaSequence(),
			 vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
			 vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationFixedAmountsVb vObject){
		String query = "Insert Into ALLOCATION_FIXED_AMOUNTS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, " + 
			" FA_CURRENCY, FIXED_AMOUNT_STATUS_NT, FIXED_AMOUNT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getFaSequence(), 
			 vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), 
			 vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationFixedAmountsVb vObject){
		String query = "Update ALLOCATION_FIXED_AMOUNTS Set " + 
		"FIXED_AMOUNT = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, FA_CURRENCY = ?, FIXED_AMOUNT_STATUS_NT = ?, " + 
		" FIXED_AMOUNT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And FA_SEQUENCE = ? ";

		Object args[] = {vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
		 vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationFixedAmountsVb vObject){
		String query = "Update ALLOCATION_FIXED_AMOUNTS_PEND Set " + 
		"FIXED_AMOUNT = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, FA_CURRENCY = ?, FIXED_AMOUNT_STATUS_NT = ?," +
		" FIXED_AMOUNT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And FA_SEQUENCE = ? ";

		Object args[] = {vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),  
		vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationFixedAmountsVb vObject){
		String query = "Update ALLOCATION_FIXED_AMOUNTS_PGN Set " + 
		"FIXED_AMOUNT = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, FA_CURRENCY = ?, FIXED_AMOUNT_STATUS_NT = ?," +
		" FIXED_AMOUNT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And FA_SEQUENCE = ?  AND ACTION_ID = ?";

		Object args[] = {vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),  
		vObject.getFaCurrency(), vObject.getFixedAmountStatusNt(), vObject.getFixedAmountStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getFaSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationFixedAmountsVb vObject){
		String query = "Delete From ALLOCATION_FIXED_AMOUNTS Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"FA_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationFixedAmountsVb vObject){
		String query = "Delete From ALLOCATION_FIXED_AMOUNTS_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"FA_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationFixedAmountsVb vObject){
		String query = "Delete From ALLOCATION_FIXED_AMOUNTS_PGN where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationFixedAmountsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " FA_SEQUENCE:" + vObject.getFaSequence();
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
	protected String getAuditString(AllocationFixedAmountsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getFaSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getFixedAmount());
			strAudit.append("!|#");
			if(vObject.getReceiveOuc() != null)
				strAudit.append(vObject.getReceiveOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getVisionSbuAt());
			
			strAudit.append("!|#");

			if(vObject.getVisionSbu() != null)
				strAudit.append(vObject.getVisionSbu().trim());
			else
			strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getReceiveProduct() != null)
				strAudit.append(vObject.getReceiveProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFaCurrency() != null)
				strAudit.append(vObject.getFaCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFixedAmountStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFixedAmountStatus());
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertPgnRecordsForUser(List<AllocationFixedAmountsVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationFixedAmountsVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					vObject.setRecordIndicatorNt(7);
					vObject.setVisionSbuAt(3);
					vObject.setFixedAmountStatusNt(1);
					vObject.setFixedAmount(vObject.getFixedAmount().replaceAll(",", ""));
					if("-1".equalsIgnoreCase(vObject.getVisionSbu())) vObject.setVisionSbu("NA");
					if(vObject.getFixedAmountStatus() == -1)
						vObject.setFixedAmountStatus(0);					
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setFixedAmountStatusNt(1);
						vObject.setInternalStatus(1);
						vObject.setRecordIndicator(2);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationFixedAmountsVb>)collTemp).get(0).getMaker());
						retVal = doUpdatePgn(vObject);
					}
				}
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