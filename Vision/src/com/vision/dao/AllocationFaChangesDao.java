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
import com.vision.vb.AllocationFAChangeVb;

public class AllocationFaChangesDao extends AbstractDao<AllocationFAChangeVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationFAChangeVb allocationFaChangesVb = new AllocationFAChangeVb();
				allocationFaChangesVb.setYear(rs.getString("YEAR"));
				allocationFaChangesVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationFaChangesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationFaChangesVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationFaChangesVb.setStartMonth(rs.getString("START_MONTH"));
				allocationFaChangesVb.setFaSequence(rs.getString("FA_SEQUENCE"));
				allocationFaChangesVb.setFixedAmount(rs.getString("FIXED_AMOUNT"));
				allocationFaChangesVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationFaChangesVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationFaChangesVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationFaChangesVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationFaChangesVb.setFaCurrency(rs.getString("FA_CURRENCY"));
				allocationFaChangesVb.setFaChangeStatusNt(rs.getInt("FA_CHANGE_STATUS_NT"));
				allocationFaChangesVb.setFaChangeStatus(rs.getInt("FA_CHANGE_STATUS"));
				allocationFaChangesVb.setDbStatus(rs.getInt("FA_CHANGE_STATUS"));
				allocationFaChangesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationFaChangesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationFaChangesVb.setMaker(rs.getInt("MAKER"));
				allocationFaChangesVb.setVerifier(rs.getInt("VERIFIER"));
				allocationFaChangesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationFaChangesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationFaChangesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationFaChangesVb;
			}
		};
		return mapper;
	}
	
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationFAChangeVb allocationFaChangesVb = new AllocationFAChangeVb();
				allocationFaChangesVb.setYear(rs.getString("YEAR"));
				allocationFaChangesVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationFaChangesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationFaChangesVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationFaChangesVb.setStartMonth(rs.getString("START_MONTH"));
				allocationFaChangesVb.setFaSequence(rs.getString("FA_SEQUENCE"));
				allocationFaChangesVb.setFixedAmount(rs.getString("FIXED_AMOUNT"));
				allocationFaChangesVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationFaChangesVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationFaChangesVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationFaChangesVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationFaChangesVb.setFaCurrency(rs.getString("FA_CURRENCY"));
				allocationFaChangesVb.setFaChangeStatusNt(rs.getInt("FA_CHANGE_STATUS_NT"));
				allocationFaChangesVb.setFaChangeStatus(rs.getInt("FA_CHANGE_STATUS"));
				allocationFaChangesVb.setDbStatus(rs.getInt("FA_CHANGE_STATUS"));
				allocationFaChangesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationFaChangesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationFaChangesVb.setMaker(rs.getInt("MAKER"));
				allocationFaChangesVb.setVerifier(rs.getInt("VERIFIER"));
				allocationFaChangesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationFaChangesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationFaChangesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationFaChangesVb;
			}
		};
		return mapper;
	}	
	public List<AllocationFAChangeVb> getQueryResults(AllocationFAChangeVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.DATA_SOURCE_AT," +
				"TAppr.DATA_SOURCE, TAppr.START_MONTH, TAppr.FA_SEQUENCE," +
				"RTRIM(LTRIM(format(TAppr.FIXED_AMOUNT,'N2'))) as FIXED_AMOUNT, TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU, TAppr.RECEIVE_PRODUCT," +
				"TAppr.FA_CURRENCY, TAppr.FA_CHANGE_STATUS_NT," +
				"TAppr.FA_CHANGE_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_FA_CHANGES TAppr   ");
			String strWhereNotExists = new String ("Not Exists (Select 'X' From ALLOCATION_FA_CHANGES_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.DATA_SOURCE = TAppr.DATA_SOURCE" +
				" And TPend.START_MONTH = TAppr.START_MONTH" +
				" And TPend.FA_SEQUENCE = TAppr.FA_SEQUENCE) ");

			String strWhereNotExistsInPgn = new String ("Not Exists (Select 'X' From ALLOCATION_FA_CHANGES_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.DATA_SOURCE = TAppr.DATA_SOURCE" +
					" And TPgn.START_MONTH = TAppr.START_MONTH" +
					" And TPgn.FA_SEQUENCE = TAppr.FA_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.DATA_SOURCE_AT," +
				"TPend.DATA_SOURCE, TPend.START_MONTH, TPend.FA_SEQUENCE," +
				"RTRIM(LTRIM(format(TPend.FIXED_AMOUNT,'N2'))) as FIXED_AMOUNT, TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU, TPend.RECEIVE_PRODUCT," +
				"TPend.FA_CURRENCY, TPend.FA_CHANGE_STATUS_NT," +
				"TPend.FA_CHANGE_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_FA_CHANGES_PEND TPend where  Not Exists (Select 'X' From ALLOCATION_FA_CHANGES_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.DATA_SOURCE = TPend.DATA_SOURCE" +
					" And TPgn.START_MONTH = TPend.START_MONTH" +
					" And TPgn.FA_SEQUENCE = TPend.FA_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.DATA_SOURCE_AT," +
					"TPgn.DATA_SOURCE, TPgn.START_MONTH, TPgn.FA_SEQUENCE," +
					"RTRIM(LTRIM(format(TPgn.FIXED_AMOUNT,'N2'))) as FIXED_AMOUNT, TPgn.RECEIVE_OUC, TPgn.RECEIVE_SBU_AT, TPgn.RECEIVE_SBU, TPgn.RECEIVE_PRODUCT," +
					"TPgn.FA_CURRENCY, TPgn.FA_CHANGE_STATUS_NT," +
					"TPgn.FA_CHANGE_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_FA_CHANGES_PGN TPgn ");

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
			if (ValidationUtil.isValid(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
				CommonUtils.addToQuery("TPgn.DATA_SOURCE = ?", strBufPgn);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
				CommonUtils.addToQuery("TPgn.START_MONTH = ?", strBufPgn);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, DATA_SOURCE, START_MONTH";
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

	public List<AllocationFAChangeVb> getQueryResultsForReview(AllocationFAChangeVb dObj, int intStatus){

		List<AllocationFAChangeVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.START_MONTH,TAppr.FA_SEQUENCE,TAppr.FIXED_AMOUNT, " + 
			"TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT,TAppr.FA_CURRENCY,TAppr.FA_CHANGE_STATUS_NT, " + 
			"TAppr.FA_CHANGE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FA_CHANGES TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.DATA_SOURCE = ?  And TAppr.START_MONTH = ?  And TAppr.FA_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.START_MONTH,TPend.FA_SEQUENCE,TPend.FIXED_AMOUNT, " + 
			"TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.FA_CURRENCY,TPend.FA_CHANGE_STATUS_NT, " + 
			"TPend.FA_CHANGE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FA_CHANGES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.DATA_SOURCE = ?  And TPend.START_MONTH = ?  And TPend.FA_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[3] = new Integer(dObj.getStartMonth());	//[START_MONTH]
		objParams[4] = new Integer(dObj.getFaSequence());	//[FA_SEQUENCE]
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
	public List<AllocationFAChangeVb> selectPendingRecordByPatent(AllocationFAChangeVb dObj){

		List<AllocationFAChangeVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.START_MONTH,TPend.FA_SEQUENCE,TPend.FIXED_AMOUNT, " + 
			"TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.FA_CURRENCY,TPend.FA_CHANGE_STATUS_NT, " + 
			"TPend.FA_CHANGE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FA_CHANGES_PEND TPend " + 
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
	public List<AllocationFAChangeVb> getPgnQueryResults(AllocationFAChangeVb dObj, int intStatus){

		List<AllocationFAChangeVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, FA_SEQUENCE,"+
		"FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, FA_CURRENCY, FA_CHANGE_STATUS_NT, FA_CHANGE_STATUS,"+
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_FA_CHANGES_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND DATA_SOURCE = ? AND START_MONTH = ? AND FA_SEQUENCE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = dObj.getDataSource();
		objParams[4] = dObj.getStartMonth();
		objParams[5] = new Integer(dObj.getFaSequence());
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
	public List<AllocationFAChangeVb> getPgnQueryResults(AllocationFAChangeVb dObj){

		List<AllocationFAChangeVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, FA_SEQUENCE,"+
		"FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, FA_CURRENCY, FA_CHANGE_STATUS_NT, FA_CHANGE_STATUS,"+
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, "+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_FA_CHANGES_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND DATA_SOURCE = ? AND START_MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = dObj.getDataSource();
		objParams[4] = dObj.getStartMonth();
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
	public List<AllocationFAChangeVb> getQueryResults(AllocationFAChangeVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.START_MONTH,TAppr.FA_SEQUENCE,TAppr.FIXED_AMOUNT, " + 
			"TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT,TAppr.FA_CURRENCY,TAppr.FA_CHANGE_STATUS_NT, " + 
			"TAppr.FA_CHANGE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_FA_CHANGES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_FA_CHANGES_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.START_MONTH = TPend.START_MONTH " + 
			"And TAppr.FA_SEQUENCE = TPend.FA_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.START_MONTH,TPend.FA_SEQUENCE,TPend.FIXED_AMOUNT, " + 
			"TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.FA_CURRENCY,TPend.FA_CHANGE_STATUS_NT, " + 
			"TPend.FA_CHANGE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_FA_CHANGES_PEND TPend ");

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
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()) && !"-1".equalsIgnoreCase(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, FA_SEQUENCE, DATA_SOURCE, START_MONTH";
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
	@Override
	protected List<AllocationFAChangeVb> selectApprovedRecord(AllocationFAChangeVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationFAChangeVb> doSelectPendingRecord(AllocationFAChangeVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationFaChanges";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationFAChanges");
		tableName = "ALLOCATION_FA_CHANGES";
		childTableName = "ALLOCATION_FA_CHANGES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationFAChangeVb records){return records.getFaChangeStatus();}

	@Override
	protected void setStatus(AllocationFAChangeVb vObject,int status){vObject.setFaChangeStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationFAChangeVb vObject){
		String query = "Insert Into ALLOCATION_FA_CHANGES( " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, FA_SEQUENCE, " + 
			" FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, FA_CURRENCY, FA_CHANGE_STATUS_NT, FA_CHANGE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getFaSequence(), vObject.getFixedAmount(),
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(),
			 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationFAChangeVb vObject){
		String query = "Insert Into ALLOCATION_FA_CHANGES_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, FA_SEQUENCE, " + 
			" FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, FA_CURRENCY, FA_CHANGE_STATUS_NT, FA_CHANGE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getFaSequence(), vObject.getFixedAmount(),
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(),
			 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationFAChangeVb vObject){
		String query = "Insert Into ALLOCATION_FA_CHANGES_PGN( ACTION_ID, " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, FA_SEQUENCE, " + 
			" FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, FA_CURRENCY, FA_CHANGE_STATUS_NT, FA_CHANGE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getFaSequence(), vObject.getFixedAmount(),
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(),
			 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationFAChangeVb vObject){
		String query = "Insert Into ALLOCATION_FA_CHANGES_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, FA_SEQUENCE, " + 
			" FIXED_AMOUNT, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, FA_CURRENCY, FA_CHANGE_STATUS_NT, FA_CHANGE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(), 
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getFaSequence(), vObject.getFixedAmount(), 
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(), 
			 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationFAChangeVb vObject){
		String query = "Update ALLOCATION_FA_CHANGES Set " + 
		"DATA_SOURCE_AT = ?, FIXED_AMOUNT = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, FA_CURRENCY = ?, " + 
		" FA_CHANGE_STATUS_NT = ?, FA_CHANGE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And DATA_SOURCE = ? " +
		" And START_MONTH = ? " +
		" And FA_SEQUENCE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(),
		 vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(),
		 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getDataSource(), 
		vObject.getStartMonth(), 
		vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationFAChangeVb vObject){
		String query = "Update ALLOCATION_FA_CHANGES_PEND Set " + 
		"DATA_SOURCE_AT = ?, FIXED_AMOUNT = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, FA_CURRENCY = ?," +
		" FA_CHANGE_STATUS_NT = ?, FA_CHANGE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And DATA_SOURCE = ? " +
		" And START_MONTH = ? " +
		" And FA_SEQUENCE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(),  
		 vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(),  
		 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getDataSource(), 
		vObject.getStartMonth(), 
		vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationFAChangeVb vObject){
		String query = "Update ALLOCATION_FA_CHANGES_PGN Set " + 
		"DATA_SOURCE_AT = ?, FIXED_AMOUNT = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, FA_CURRENCY = ?," +
		" FA_CHANGE_STATUS_NT = ?, FA_CHANGE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And DATA_SOURCE = ? " +
		" And START_MONTH = ? " +
		" And FA_SEQUENCE = ? AND ACTION_ID = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getFixedAmount(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(),  
		 vObject.getReceiveProduct(), vObject.getFaCurrency(), vObject.getFaChangeStatusNt(),  
		 vObject.getFaChangeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getDataSource(), 
		vObject.getStartMonth(), 
		vObject.getFaSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationFAChangeVb vObject){
		String query = "Delete From ALLOCATION_FA_CHANGES Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"START_MONTH = ? AND " + 
		"FA_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSource(), 
			 vObject.getStartMonth(), vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationFAChangeVb vObject){
		String query = "Delete From ALLOCATION_FA_CHANGES_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"START_MONTH = ? AND " + 
		"FA_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSource(), 
			 vObject.getStartMonth(), vObject.getFaSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationFAChangeVb vObject){
		String query = "Delete From ALLOCATION_FA_CHANGES_PGN Where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationFAChangeVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " START_MONTH:" + vObject.getStartMonth();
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
	protected String getAuditString(AllocationFAChangeVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getDataSourceAt());
			strAudit.append("!|#");
			if(vObject.getDataSource() != null)
				strAudit.append(vObject.getDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStartMonth());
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

			strAudit.append(vObject.getFaChangeStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFaChangeStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationFAChangeVb> listFAChanges, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationFAChangeVb vObject: listFAChanges)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					vObject.setRecordIndicatorNt(7);
					vObject.setVisionSbuAt(3);
					vObject.setFaChangeStatusNt(1);
					vObject.setDataSourceAt(10);
					vObject.setFixedAmount(vObject.getFixedAmount().replaceAll(",", ""));
					if(vObject.getFaChangeStatus() == -1)
						vObject.setFaChangeStatus(0);					
					if("-1".equalsIgnoreCase(vObject.getVisionSbu())) vObject.setVisionSbu("NA");
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setFaChangeStatusNt(1);
						vObject.setInternalStatus(1);
						vObject.setRecordIndicator(2);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationFAChangeVb>)collTemp).get(0).getMaker());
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
