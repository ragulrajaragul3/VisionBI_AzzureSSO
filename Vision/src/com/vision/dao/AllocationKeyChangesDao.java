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
import com.vision.vb.AllocationKeyChangesVb;

public class AllocationKeyChangesDao extends AbstractDao<AllocationKeyChangesVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
				allocationKeyChangesVb.setYear(rs.getString("YEAR"));
				allocationKeyChangesVb.setKeyId(rs.getString("KEY_ID"));
				allocationKeyChangesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationKeyChangesVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationKeyChangesVb.setKeySequence(rs.getString("KEY_SEQUENCE"));
				allocationKeyChangesVb.setStartMonth(rs.getString("START_MONTH"));
				allocationKeyChangesVb.setApportionValue(rs.getString("APPORTION_VALUE"));
				allocationKeyChangesVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationKeyChangesVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationKeyChangesVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationKeyChangesVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationKeyChangesVb.setKeyChangesStatusNt(rs.getInt("KEY_CHANGES_STATUS_NT"));
				allocationKeyChangesVb.setKeyChangesStatus(rs.getInt("KEY_CHANGES_STATUS"));
				allocationKeyChangesVb.setDbStatus(rs.getInt("KEY_CHANGES_STATUS"));
				allocationKeyChangesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationKeyChangesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationKeyChangesVb.setMaker(rs.getInt("MAKER"));
				allocationKeyChangesVb.setVerifier(rs.getInt("VERIFIER"));
				allocationKeyChangesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationKeyChangesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationKeyChangesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationKeyChangesVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationKeyChangesVb allocationKeyChangesVb = new AllocationKeyChangesVb();
				allocationKeyChangesVb.setYear(rs.getString("YEAR"));
				allocationKeyChangesVb.setKeyId(rs.getString("KEY_ID"));
				allocationKeyChangesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationKeyChangesVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationKeyChangesVb.setKeySequence(rs.getString("KEY_SEQUENCE"));
				allocationKeyChangesVb.setStartMonth(rs.getString("START_MONTH"));
				allocationKeyChangesVb.setApportionValue(rs.getString("APPORTION_VALUE"));
				allocationKeyChangesVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationKeyChangesVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationKeyChangesVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationKeyChangesVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationKeyChangesVb.setKeyChangesStatusNt(rs.getInt("KEY_CHANGES_STATUS_NT"));
				allocationKeyChangesVb.setKeyChangesStatus(rs.getInt("KEY_CHANGES_STATUS"));
				allocationKeyChangesVb.setDbStatus(rs.getInt("KEY_CHANGES_STATUS"));
				allocationKeyChangesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationKeyChangesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationKeyChangesVb.setMaker(rs.getInt("MAKER"));
				allocationKeyChangesVb.setVerifier(rs.getInt("VERIFIER"));
				allocationKeyChangesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationKeyChangesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationKeyChangesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationKeyChangesVb;
			}
		};
		return mapper;
	}
	public List<AllocationKeyChangesVb> getQueryResults(AllocationKeyChangesVb dObj){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.KEY_ID, TAppr.DATA_SOURCE_AT, TAppr.DATA_SOURCE,TAppr.KEY_SEQUENCE," +
				"TAppr.START_MONTH, RTRIM(LTRIM(format(TAppr.APPORTION_VALUE,'N5'))) as APPORTION_VALUE, TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU," +
				"TAppr.RECEIVE_PRODUCT, TAppr.KEY_CHANGES_STATUS_NT," +
				"TAppr.KEY_CHANGES_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_KEY_CHANGES TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_KEY_CHANGES_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.KEY_ID = TAppr.KEY_ID" +
				" And TPend.START_MONTH = TAppr.START_MONTH" +
				" And TPend.DATA_SOURCE = TAppr.DATA_SOURCE And TPend.KEY_SEQUENCE = TAppr.KEY_SEQUENCE ) ");
			
			String strWhereNotExistsInPgn = new String(" Not Exists (Select 'X' From ALLOCATION_KEY_CHANGES_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.KEY_ID = TAppr.KEY_ID" +
					" And TPgn.START_MONTH = TAppr.START_MONTH" +
					" And TPgn.DATA_SOURCE = TAppr.DATA_SOURCE And TPgn.KEY_SEQUENCE = TAppr.KEY_SEQUENCE  AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.KEY_ID, TPend.DATA_SOURCE_AT, TPend.DATA_SOURCE,TPend.KEY_SEQUENCE," +
				"TPend.START_MONTH, RTRIM(LTRIM(format(TPend.APPORTION_VALUE,'N5'))) as APPORTION_VALUE, TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU," +
				"TPend.RECEIVE_PRODUCT, TPend.KEY_CHANGES_STATUS_NT," +
				"TPend.KEY_CHANGES_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_KEY_CHANGES_PEND TPend WHERE Not Exists (Select 'X' From ALLOCATION_KEY_CHANGES_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.KEY_ID = TPend.KEY_ID" +
					" And TPgn.START_MONTH = TPend.START_MONTH" +
					" And TPgn.DATA_SOURCE = TPend.DATA_SOURCE And TPgn.KEY_SEQUENCE = TPend.KEY_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.KEY_ID, TPgn.DATA_SOURCE_AT, TPgn.DATA_SOURCE,TPgn.KEY_SEQUENCE," +
					"TPgn.START_MONTH, RTRIM(LTRIM(format(TPgn.APPORTION_VALUE,'N5'))) as APPORTION_VALUE, TPgn.RECEIVE_OUC, TPgn.RECEIVE_SBU_AT, TPgn.RECEIVE_SBU," +
					"TPgn.RECEIVE_PRODUCT, TPgn.KEY_CHANGES_STATUS_NT," +
					"TPgn.KEY_CHANGES_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_KEY_CHANGES_PGN TPgn ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
				CommonUtils.addToQuery("TPgn.YEAR = ?", strBufPgn);
			}
			if (ValidationUtil.isValid(dObj.getKeyId()))
			{
				params.addElement(dObj.getKeyId());
				CommonUtils.addToQuery("TAppr.KEY_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KEY_ID = ?", strBufPending);
				CommonUtils.addToQuery("TPgn.KEY_ID = ?", strBufPgn);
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

			String orderBy = " Order By YEAR, KEY_ID, DATA_SOURCE, START_MONTH, KEY_SEQUENCE";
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
	
	public List<AllocationKeyChangesVb> getQueryResults(AllocationKeyChangesVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.KEY_ID, " + 
			"TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.KEY_SEQUENCE,TAppr.START_MONTH,TAppr.APPORTION_VALUE, " + 
			"TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT,TAppr.KEY_CHANGES_STATUS_NT,TAppr.KEY_CHANGES_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_KEY_CHANGES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_KEY_CHANGES_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.KEY_ID = TPend.KEY_ID " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.KEY_SEQUENCE = TPend.KEY_SEQUENCE " + 
			"And TAppr.START_MONTH = TPend.START_MONTH) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.KEY_ID, " + 
			"TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.KEY_SEQUENCE,TPend.START_MONTH,TPend.APPORTION_VALUE, " + 
			"TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.KEY_CHANGES_STATUS_NT,TPend.KEY_CHANGES_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_KEY_CHANGES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getKeyId()))
			{
				params.addElement(dObj.getKeyId());
				CommonUtils.addToQuery("TAppr.KEY_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KEY_ID = ?", strBufPending);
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

			String orderBy = " Order By YEAR, KEY_ID, DATA_SOURCE, KEY_SEQUENCE, START_MONTH";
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
	public List<AllocationKeyChangesVb> getQueryResultsForReview(AllocationKeyChangesVb dObj, int intStatus){

		List<AllocationKeyChangesVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.KEY_ID,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.KEY_SEQUENCE,TAppr.START_MONTH,TAppr.APPORTION_VALUE,TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU, " + 
			"TAppr.RECEIVE_PRODUCT,TAppr.KEY_CHANGES_STATUS_NT,TAppr.KEY_CHANGES_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEY_CHANGES TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.KEY_ID = ?  And TAppr.DATA_SOURCE = ?  And TAppr.KEY_SEQUENCE = ?  And TAppr.START_MONTH = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.KEY_ID,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.KEY_SEQUENCE,TPend.START_MONTH,TPend.APPORTION_VALUE,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU, " + 
			"TPend.RECEIVE_PRODUCT,TPend.KEY_CHANGES_STATUS_NT,TPend.KEY_CHANGES_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEY_CHANGES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.KEY_ID = ?  And TPend.DATA_SOURCE = ?  And TPend.KEY_SEQUENCE = ?  And TPend.START_MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getKeyId());	//[KEY_ID]
		objParams[2] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[3] = new Integer(dObj.getKeySequence());	//[KEY_SEQUENCE]
		objParams[4] = new Integer(dObj.getStartMonth());	//[START_MONTH]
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
	public List<AllocationKeyChangesVb> selectPendingRecordByPatent(AllocationKeyChangesVb dObj){

		List<AllocationKeyChangesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.KEY_ID,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.KEY_SEQUENCE,TPend.START_MONTH,TPend.APPORTION_VALUE,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU, " + 
			"TPend.RECEIVE_PRODUCT,TPend.KEY_CHANGES_STATUS_NT,TPend.KEY_CHANGES_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEY_CHANGES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.KEY_ID = ?  And TPend.MAKER != ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = dObj.getKeyId();	//[ALLOCATION_SEQUENCE]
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
	public List<AllocationKeyChangesVb> getPgnQueryResults(AllocationKeyChangesVb dObj, int intStatus){

		List<AllocationKeyChangesVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select YEAR, KEY_ID, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, KEY_SEQUENCE,APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU,"+
		"RECEIVE_PRODUCT, KEY_CHANGES_STATUS_NT, KEY_CHANGES_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_KEY_CHANGES_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND KEY_ID = ? AND DATA_SOURCE = ? AND KEY_SEQUENCE = ? AND START_MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getKeyId());
		objParams[3] = dObj.getDataSource();
		objParams[4] = new Integer(dObj.getKeySequence());
		objParams[5] = new Integer(dObj.getStartMonth());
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
	public List<AllocationKeyChangesVb> getPgnQueryResults(AllocationKeyChangesVb dObj){

		List<AllocationKeyChangesVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select YEAR, KEY_ID, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, KEY_SEQUENCE,APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU,"+
		"RECEIVE_PRODUCT, KEY_CHANGES_STATUS_NT, KEY_CHANGES_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_KEY_CHANGES_PGN "+
		"Where ACTION_ID =? AND YEAR = ? AND KEY_ID = ? AND DATA_SOURCE = ? AND START_MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getKeyId());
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
	@Override
	protected List<AllocationKeyChangesVb> selectApprovedRecord(AllocationKeyChangesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationKeyChangesVb> doSelectPendingRecord(AllocationKeyChangesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationKeyChanges";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationKeyChanges");
		tableName = "ALLOCATION_KEY_CHANGES";
		childTableName = "ALLOCATION_KEY_CHANGES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationKeyChangesVb records){return records.getKeyChangesStatus();}

	@Override
	protected void setStatus(AllocationKeyChangesVb vObject,int status){vObject.setKeyChangesStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationKeyChangesVb vObject){
		String query = "Insert Into ALLOCATION_KEY_CHANGES( " + 
		"YEAR, KEY_ID, DATA_SOURCE_AT, DATA_SOURCE, KEY_SEQUENCE, START_MONTH, APPORTION_VALUE, " + 
			" RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, KEY_CHANGES_STATUS_NT, KEY_CHANGES_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getKeySequence(), vObject.getStartMonth(), vObject.getApportionValue(),
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(),
			 vObject.getKeyChangesStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationKeyChangesVb vObject){
		String query = "Insert Into ALLOCATION_KEY_CHANGES_PEND( " + 
		"YEAR, KEY_ID, DATA_SOURCE_AT, DATA_SOURCE, KEY_SEQUENCE, START_MONTH, APPORTION_VALUE, " + 
			" RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, KEY_CHANGES_STATUS_NT, KEY_CHANGES_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getKeySequence(), vObject.getStartMonth(), vObject.getApportionValue(),
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(),
			 vObject.getKeyChangesStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationKeyChangesVb vObject){
		String query = "Insert Into ALLOCATION_KEY_CHANGES_PGN( ACTION_ID, " + 
		"YEAR, KEY_ID, DATA_SOURCE_AT, DATA_SOURCE, KEY_SEQUENCE, START_MONTH, APPORTION_VALUE, " + 
			" RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, KEY_CHANGES_STATUS_NT, KEY_CHANGES_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getKeyId(), vObject.getDataSourceAt(),
			 vObject.getDataSource(), vObject.getKeySequence(), vObject.getStartMonth(), vObject.getApportionValue(),
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(),
			 vObject.getKeyChangesStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationKeyChangesVb vObject){
		String query = "Insert Into ALLOCATION_KEY_CHANGES_PEND( " + 
		"YEAR, KEY_ID, DATA_SOURCE_AT, DATA_SOURCE, KEY_SEQUENCE, START_MONTH, APPORTION_VALUE, " + 
			" RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, KEY_CHANGES_STATUS_NT, KEY_CHANGES_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getDataSourceAt(), 
			 vObject.getDataSource(), vObject.getKeySequence(), vObject.getStartMonth(), vObject.getApportionValue(), 
			 vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(), 
			 vObject.getKeyChangesStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationKeyChangesVb vObject){
		String query = "Update ALLOCATION_KEY_CHANGES Set " + 
		"DATA_SOURCE_AT = ?, APPORTION_VALUE = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, KEY_CHANGES_STATUS_NT = ?, " + 
		" KEY_CHANGES_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And KEY_ID = ? " +
		" And DATA_SOURCE = ? " +
		" And KEY_SEQUENCE = ? " +
		" And START_MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(),
		 vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(), vObject.getKeyChangesStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getKeyId(), 
		vObject.getDataSource(), 
		vObject.getKeySequence(), 
		vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(AllocationKeyChangesVb vObject){
		String query = "Update ALLOCATION_KEY_CHANGES_PEND Set " + 
		"DATA_SOURCE_AT = ?, APPORTION_VALUE = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, KEY_CHANGES_STATUS_NT = ?," +
		"KEY_CHANGES_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And KEY_ID = ? " +
		" And DATA_SOURCE = ? " +
		" And KEY_SEQUENCE = ? " +
		" And START_MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(),  
		vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(), vObject.getKeyChangesStatus(),  
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getKeyId(), 
		vObject.getDataSource(), 
		vObject.getKeySequence(), 
		vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationKeyChangesVb vObject){
		String query = "Update ALLOCATION_KEY_CHANGES_PGN Set " + 
		"DATA_SOURCE_AT = ?, APPORTION_VALUE = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, KEY_CHANGES_STATUS_NT = ?," +
		"KEY_CHANGES_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And KEY_ID = ? " +
		" And DATA_SOURCE = ? " +
		" And KEY_SEQUENCE = ? " +
		" And START_MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(),  
		vObject.getReceiveProduct(), vObject.getKeyChangesStatusNt(), vObject.getKeyChangesStatus(),  
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getKeyId(), 
		vObject.getDataSource(), 
		vObject.getKeySequence(), 
		vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationKeyChangesVb vObject){
		String query = "Delete From ALLOCATION_KEY_CHANGES Where " + 
		"YEAR = ? AND " + 
		"KEY_ID = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"KEY_SEQUENCE = ? AND " + 
		"START_MONTH = ? " ;

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getDataSource(), 
			 vObject.getKeySequence(), vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationKeyChangesVb vObject){
		String query = "Delete From ALLOCATION_KEY_CHANGES_PEND Where " + 
		"YEAR = ? AND " + 
		"KEY_ID = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"KEY_SEQUENCE = ? AND " + 
		"START_MONTH = ? " ;

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getDataSource(), 
			 vObject.getKeySequence(), vObject.getStartMonth()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationKeyChangesVb vObject){
		String query = "Delete From ALLOCATION_KEY_CHANGES_PGN Where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationKeyChangesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " KEY_ID:" + vObject.getKeyId();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " KEY_SEQUENCE:" + vObject.getKeySequence();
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
	protected String getAuditString(AllocationKeyChangesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getKeyId());
			strAudit.append("!|#");
			strAudit.append(vObject.getDataSourceAt());
			strAudit.append("!|#");
			if(vObject.getDataSource() != null)
				strAudit.append(vObject.getDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getKeySequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getStartMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getApportionValue());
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

			strAudit.append(vObject.getKeyChangesStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getKeyChangesStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationKeyChangesVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationKeyChangesVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					vObject.setRecordIndicatorNt(7);
					vObject.setVisionSbuAt(3);
					vObject.setKeyChangesStatusNt(1);
					vObject.setDataSourceAt(10);
					vObject.setApportionValue(vObject.getApportionValue().replaceAll(",", ""));
					if(vObject.getKeyChangesStatus() == -1)
						vObject.setKeyChangesStatus(0);					
					if("-1".equalsIgnoreCase(vObject.getVisionSbu())) vObject.setVisionSbu("NA");
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setKeyChangesStatusNt(1);
						vObject.setInternalStatus(1);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationKeyChangesVb>)collTemp).get(0).getMaker());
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