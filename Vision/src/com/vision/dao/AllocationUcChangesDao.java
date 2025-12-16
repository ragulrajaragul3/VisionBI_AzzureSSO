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
import com.vision.vb.AllocationUnitCostChangesVb;

public class AllocationUcChangesDao extends AbstractDao<AllocationUnitCostChangesVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationUnitCostChangesVb allocationUcChangesVb = new AllocationUnitCostChangesVb();
				allocationUcChangesVb.setYear(rs.getString("YEAR"));
				allocationUcChangesVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationUcChangesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationUcChangesVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationUcChangesVb.setStartMonth(rs.getString("START_MONTH"));
				allocationUcChangesVb.setUcCharge(rs.getString("UC_CHARGE"));
				allocationUcChangesVb.setUcChangeCurrency(rs.getString("UC_CHANGE_CURRENCY"));
				allocationUcChangesVb.setUcChangesStatusNt(rs.getInt("UC_CHANGES_STATUS_NT"));
				allocationUcChangesVb.setUcChangesStatus(rs.getInt("UC_CHANGES_STATUS"));
				allocationUcChangesVb.setDbStatus(rs.getInt("UC_CHANGES_STATUS"));				
				allocationUcChangesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationUcChangesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationUcChangesVb.setMaker(rs.getInt("MAKER"));
				allocationUcChangesVb.setVerifier(rs.getInt("VERIFIER"));
				allocationUcChangesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationUcChangesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationUcChangesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationUcChangesVb;
			}
		};
		return mapper;
	}
	
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationUnitCostChangesVb allocationUcChangesVb = new AllocationUnitCostChangesVb();
				allocationUcChangesVb.setYear(rs.getString("YEAR"));
				allocationUcChangesVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationUcChangesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationUcChangesVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationUcChangesVb.setStartMonth(rs.getString("START_MONTH"));
				allocationUcChangesVb.setUcCharge(rs.getString("UC_CHARGE"));
				allocationUcChangesVb.setUcChangeCurrency(rs.getString("UC_CHANGE_CURRENCY"));
				allocationUcChangesVb.setUcChangesStatusNt(rs.getInt("UC_CHANGES_STATUS_NT"));
				allocationUcChangesVb.setUcChangesStatus(rs.getInt("UC_CHANGES_STATUS"));
				allocationUcChangesVb.setDbStatus(rs.getInt("UC_CHANGES_STATUS"));
				allocationUcChangesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationUcChangesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationUcChangesVb.setMaker(rs.getInt("MAKER"));
				allocationUcChangesVb.setVerifier(rs.getInt("VERIFIER"));
				allocationUcChangesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationUcChangesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationUcChangesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationUcChangesVb;
			}
		};
		return mapper;
	}

	public List<AllocationUnitCostChangesVb> getQueryResults(AllocationUnitCostChangesVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>(); 
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.DATA_SOURCE_AT," +
				"TAppr.DATA_SOURCE, TAppr.START_MONTH, RTRIM(LTRIM(format(TAppr.UC_CHARGE,'N2'))) as UC_CHARGE," +
				"TAppr.UC_CHANGE_CURRENCY, TAppr.UC_CHANGES_STATUS_NT," +
				"TAppr.UC_CHANGES_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_UC_CHANGES TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_UC_CHANGES_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.DATA_SOURCE = TAppr.DATA_SOURCE" +
				" And TPend.START_MONTH = TAppr.START_MONTH ) ");

			String strWhereNotExistsInPgn = new String(" Not Exists (Select 'X' From ALLOCATION_UC_CHANGES_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.DATA_SOURCE = TAppr.DATA_SOURCE" +
					" And TPgn.START_MONTH = TAppr.START_MONTH AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.DATA_SOURCE_AT," +
				"TPend.DATA_SOURCE, TPend.START_MONTH, RTRIM(LTRIM(format(TPend.UC_CHARGE,'N2'))) as UC_CHARGE," +
				"TPend.UC_CHANGE_CURRENCY, TPend.UC_CHANGES_STATUS_NT," +
				"TPend.UC_CHANGES_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_UC_CHANGES_PEND TPend where Not Exists (Select 'X' From ALLOCATION_UC_CHANGES_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.DATA_SOURCE = TPend.DATA_SOURCE" +
					" And TPgn.START_MONTH = TPend.START_MONTH AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.DATA_SOURCE_AT," +
					"TPgn.DATA_SOURCE, TPgn.START_MONTH, RTRIM(LTRIM(format(TPgn.UC_CHARGE,'N2'))) as UC_CHARGE," +
					"TPgn.UC_CHANGE_CURRENCY, TPgn.UC_CHANGES_STATUS_NT," +
					"TPgn.UC_CHANGES_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_UC_CHANGES_PGN TPgn ");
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
			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE, START_MONTH";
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
	public List<AllocationUnitCostChangesVb> getQueryResults(AllocationUnitCostChangesVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.START_MONTH,TAppr.UC_CHARGE,TAppr.UC_CHANGE_CURRENCY, " + 
			"TAppr.UC_CHANGES_STATUS_NT,TAppr.UC_CHANGES_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_UC_CHANGES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_UC_CHANGES_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.START_MONTH = TPend.START_MONTH) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.START_MONTH,TPend.UC_CHARGE,TPend.UC_CHANGE_CURRENCY, " + 
			"TPend.UC_CHANGES_STATUS_NT,TPend.UC_CHANGES_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_UC_CHANGES_PEND TPend ");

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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE, START_MONTH";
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
	public List<AllocationUnitCostChangesVb> getQueryResultsForReview(AllocationUnitCostChangesVb dObj, int intStatus){

		List<AllocationUnitCostChangesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.START_MONTH,TAppr.UC_CHARGE,TAppr.UC_CHANGE_CURRENCY, " + 
			"TAppr.UC_CHANGES_STATUS_NT,TAppr.UC_CHANGES_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_UC_CHANGES TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.DATA_SOURCE = ?  And TAppr.START_MONTH = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.START_MONTH,TPend.UC_CHARGE,TPend.UC_CHANGE_CURRENCY, " + 
			"TPend.UC_CHANGES_STATUS_NT,TPend.UC_CHANGES_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_UC_CHANGES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.DATA_SOURCE = ?  And TPend.START_MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[3] = new Integer(dObj.getStartMonth());	//[START_MONTH]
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
	public List<AllocationUnitCostChangesVb> selectPendingRecordByPatent(AllocationUnitCostChangesVb dObj){

		List<AllocationUnitCostChangesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.START_MONTH,TPend.UC_CHARGE,TPend.UC_CHANGE_CURRENCY, " + 
			"TPend.UC_CHANGES_STATUS_NT,TPend.UC_CHANGES_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_UC_CHANGES_PEND TPend " +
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
	public List<AllocationUnitCostChangesVb> getPgnQueryResults(AllocationUnitCostChangesVb dObj, int intStatus){

		List<AllocationUnitCostChangesVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, UC_CHARGE,"+
		"UC_CHANGE_CURRENCY, UC_CHANGES_STATUS_NT, UC_CHANGES_STATUS, RECORD_INDICATOR_NT,"+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_UC_CHANGES_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND DATA_SOURCE = ? AND START_MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = dObj.getDataSource();
		objParams[4] = new Integer(dObj.getStartMonth());
		try 
		{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperPgn());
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
	public List<AllocationUnitCostChangesVb> getPgnQueryResults(AllocationUnitCostChangesVb dObj){

		List<AllocationUnitCostChangesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, UC_CHARGE,"+
		"UC_CHANGE_CURRENCY, UC_CHANGES_STATUS_NT, UC_CHANGES_STATUS, RECORD_INDICATOR_NT,"+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_UC_CHANGES_PGN "+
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
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}	
	@Override
	protected List<AllocationUnitCostChangesVb> selectApprovedRecord(AllocationUnitCostChangesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationUnitCostChangesVb> doSelectPendingRecord(AllocationUnitCostChangesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationUcChanges";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationUcChanges");
		tableName = "ALLOCATION_UC_CHANGES";
		childTableName = "ALLOCATION_UC_CHANGES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationUnitCostChangesVb records){return records.getUcChangesStatus();}

	@Override
	protected void setStatus(AllocationUnitCostChangesVb vObject,int status){vObject.setUcChangesStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationUnitCostChangesVb vObject){
		String query = "Insert Into ALLOCATION_UC_CHANGES( " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, UC_CHARGE, UC_CHANGE_CURRENCY, " + 
			" UC_CHANGES_STATUS_NT, UC_CHANGES_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getUcCharge(), vObject.getUcChangeCurrency(),
			 vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationUnitCostChangesVb vObject){
		String query = "Insert Into ALLOCATION_UC_CHANGES_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, UC_CHARGE, UC_CHANGE_CURRENCY, " + 
			" UC_CHANGES_STATUS_NT, UC_CHANGES_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getUcCharge(), vObject.getUcChangeCurrency(),
			 vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationUnitCostChangesVb vObject){
		String query = "Insert Into ALLOCATION_UC_CHANGES_PGN(ACTION_ID, " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, UC_CHARGE, UC_CHANGE_CURRENCY, " + 
			" UC_CHANGES_STATUS_NT, UC_CHANGES_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getUcCharge(), vObject.getUcChangeCurrency(),
			 vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationUnitCostChangesVb vObject){
		String query = "Insert Into ALLOCATION_UC_CHANGES_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, UC_CHARGE, UC_CHANGE_CURRENCY, " + 
			" UC_CHANGES_STATUS_NT, UC_CHANGES_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSourceAt(), 
			 vObject.getDataSource(), vObject.getStartMonth(), vObject.getUcCharge(), vObject.getUcChangeCurrency(), 
			 vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationUnitCostChangesVb vObject){
		String query = "Update ALLOCATION_UC_CHANGES Set " + 
		"DATA_SOURCE_AT = ?, UC_CHARGE = ?, UC_CHANGE_CURRENCY = ?, UC_CHANGES_STATUS_NT = ?, " + 
		" UC_CHANGES_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And DATA_SOURCE = ? " +
		" And START_MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getUcCharge(), vObject.getUcChangeCurrency(),
		 vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getDataSource(), 
		vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationUnitCostChangesVb vObject){
		String query = "Update ALLOCATION_UC_CHANGES_PEND Set " + 
		"DATA_SOURCE_AT = ?, UC_CHARGE = ?, UC_CHANGE_CURRENCY = ?, UC_CHANGES_STATUS_NT = ?," +
		"UC_CHANGES_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And DATA_SOURCE = ? " +
		" And START_MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getUcCharge(), vObject.getUcChangeCurrency(),  
		vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(),  
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getDataSource(), 
		vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationUnitCostChangesVb vObject){
		String query = "Update ALLOCATION_UC_CHANGES_PGN Set " + 
		"DATA_SOURCE_AT = ?, UC_CHARGE = ?, UC_CHANGE_CURRENCY = ?, UC_CHANGES_STATUS_NT = ?," +
		"UC_CHANGES_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And DATA_SOURCE = ? " +
		" And START_MONTH = ? AND ACTION_ID = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getUcCharge(), vObject.getUcChangeCurrency(),  
		vObject.getUcChangesStatusNt(), vObject.getUcChangesStatus(), vObject.getRecordIndicatorNt(),  
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getDataSource(), 
		vObject.getStartMonth(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationUnitCostChangesVb vObject){
		String query = "Delete From ALLOCATION_UC_CHANGES Where " + 
		"YEAR = ? And " + 
		"ALLOCATION_SEQUENCE = ? And " + 
		"DATA_SOURCE = ? And " + 
		"START_MONTH = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSource(), 
			 vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationUnitCostChangesVb vObject){
		String query = "Delete From ALLOCATION_UC_CHANGES_PEND Where " + 
		"YEAR = ? And " + 
		"ALLOCATION_SEQUENCE = ? And " + 
		"DATA_SOURCE = ? And " + 
		"START_MONTH = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getDataSource(), 
			 vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationUnitCostChangesVb vObject){
		String query = "Delete From ALLOCATION_UC_CHANGES_PGN where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationUnitCostChangesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " START_MONTH:" + vObject.getStartMonth();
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
	protected String getAuditString(AllocationUnitCostChangesVb vObject)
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
			strAudit.append(vObject.getUcCharge());
			strAudit.append("!|#");
			if(vObject.getUcChangeCurrency() != null)
				strAudit.append(vObject.getUcChangeCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getUcChangesStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getUcChangesStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationUnitCostChangesVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationUnitCostChangesVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					vObject.setUcCharge(vObject.getUcCharge().replaceAll(",", ""));
					if(vObject.getUcChangesStatus() == -1)
						vObject.setUcChangesStatus(0);					
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setUcChangesStatusNt(1);
						vObject.setInternalStatus(1);
						vObject.setRecordIndicator(2);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationUnitCostChangesVb>)collTemp).get(0).getMaker());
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

