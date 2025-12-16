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
import com.vision.vb.AllocationKeysVb;

public class AllocationKeysDao extends AbstractDao<AllocationKeysVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationKeysVb allocationKeysVb = new AllocationKeysVb();
				allocationKeysVb.setYear(rs.getString("YEAR"));
				allocationKeysVb.setKeyId(rs.getString("KEY_ID"));
				allocationKeysVb.setKeySequence(rs.getString("KEY_SEQUENCE"));
				allocationKeysVb.setApportionValue(rs.getString("APPORTION_VALUE"));
				allocationKeysVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationKeysVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationKeysVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationKeysVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationKeysVb.setAllocationKeysStatusNt(rs.getInt("ALLOCATION_KEYS_STATUS_NT"));
				allocationKeysVb.setAllocationKeysStatus(rs.getInt("ALLOCATION_KEYS_STATUS"));
				allocationKeysVb.setDbStatus(rs.getInt("ALLOCATION_KEYS_STATUS"));
				allocationKeysVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationKeysVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationKeysVb.setMaker(rs.getInt("MAKER"));
				allocationKeysVb.setVerifier(rs.getInt("VERIFIER"));
				allocationKeysVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationKeysVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationKeysVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationKeysVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationKeysVb allocationKeysVb = new AllocationKeysVb();
				allocationKeysVb.setYear(rs.getString("YEAR"));
				allocationKeysVb.setKeyId(rs.getString("KEY_ID"));
				allocationKeysVb.setKeySequence(rs.getString("KEY_SEQUENCE"));
				allocationKeysVb.setApportionValue(rs.getString("APPORTION_VALUE"));
				allocationKeysVb.setReceiveOuc(rs.getString("RECEIVE_OUC"));
				allocationKeysVb.setVisionSbuAt(rs.getInt("RECEIVE_SBU_AT"));
				allocationKeysVb.setVisionSbu(rs.getString("RECEIVE_SBU"));
				allocationKeysVb.setReceiveProduct(rs.getString("RECEIVE_PRODUCT"));
				allocationKeysVb.setAllocationKeysStatusNt(rs.getInt("ALLOCATION_KEYS_STATUS_NT"));
				allocationKeysVb.setAllocationKeysStatus(rs.getInt("ALLOCATION_KEYS_STATUS"));
				allocationKeysVb.setDbStatus(rs.getInt("ALLOCATION_KEYS_STATUS"));
				allocationKeysVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationKeysVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationKeysVb.setMaker(rs.getInt("MAKER"));
				allocationKeysVb.setVerifier(rs.getInt("VERIFIER"));
				allocationKeysVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationKeysVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationKeysVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationKeysVb;
			}
		};
		return mapper;
	}
	public List<AllocationKeysVb> getQueryResults(AllocationKeysVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.KEY_ID, TAppr.KEY_SEQUENCE," +
				"RTRIM(LTRIM(format(TAppr.APPORTION_VALUE,'N2'))) as APPORTION_VALUE ," +
				"TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU, TAppr.RECEIVE_PRODUCT, TAppr.ALLOCATION_KEYS_STATUS_NT," +
				"TAppr.ALLOCATION_KEYS_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_KEYS TAppr    ");
			String strWhereNotExists = new String( " Not Exists (Select 'X' From ALLOCATION_KEYS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.KEY_ID = TAppr.KEY_ID" +
				" And TPend.KEY_SEQUENCE = TAppr.KEY_SEQUENCE ) ");
			String strWhereNotExistsInPgn = new String( " Not Exists (Select 'X' From ALLOCATION_KEYS_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.KEY_ID = TAppr.KEY_ID" +
					" And TPgn.KEY_SEQUENCE = TAppr.KEY_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.KEY_ID, TPend.KEY_SEQUENCE, " +
				"RTRIM(LTRIM(format(TPend.APPORTION_VALUE,'N2'))) as APPORTION_VALUE ," +
				"TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU, TPend.RECEIVE_PRODUCT, TPend.ALLOCATION_KEYS_STATUS_NT," +
				"TPend.ALLOCATION_KEYS_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_KEYS_PEND TPend where Not Exists (Select 'X' From ALLOCATION_KEYS_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.KEY_ID = TPend.KEY_ID" +
					" And TPgn.KEY_SEQUENCE = TPend.KEY_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.KEY_ID, TPgn.KEY_SEQUENCE, RTRIM(LTRIM(format(TPgn.APPORTION_VALUE,'N2'))) as APPORTION_VALUE ," +
					"TPgn.RECEIVE_OUC, TPgn.RECEIVE_SBU_AT, TPgn.RECEIVE_SBU, TPgn.RECEIVE_PRODUCT, TPgn.ALLOCATION_KEYS_STATUS_NT," +
					"TPgn.ALLOCATION_KEYS_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_KEYS_PGN TPgn ");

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

			String orderBy = " Order By YEAR, KEY_ID, KEY_SEQUENCE";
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
	public List<AllocationKeysVb> getQueryResults(AllocationKeysVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.KEY_ID, " + 
			"TAppr.KEY_SEQUENCE,TAppr.APPORTION_VALUE,TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT, " + 
			"TAppr.ALLOCATION_KEYS_STATUS_NT,TAppr.ALLOCATION_KEYS_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_KEYS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_KEYS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.KEY_ID = TPend.KEY_ID " + 
			"And TAppr.KEY_SEQUENCE = TPend.KEY_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.KEY_ID, " + 
			"TPend.KEY_SEQUENCE,TPend.APPORTION_VALUE,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT, " + 
			"TPend.ALLOCATION_KEYS_STATUS_NT,TPend.ALLOCATION_KEYS_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_KEYS_PEND TPend ");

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

			String orderBy = " Order By YEAR, KEY_ID, KEY_SEQUENCE";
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
	public List<AllocationKeysVb> getQueryResultsForReview(AllocationKeysVb dObj, int intStatus){

		List<AllocationKeysVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.KEY_ID,TAppr.KEY_SEQUENCE, " + 
			"TAppr.APPORTION_VALUE,TAppr.RECEIVE_OUC, TAppr.RECEIVE_SBU_AT, TAppr.RECEIVE_SBU,TAppr.RECEIVE_PRODUCT,TAppr.ALLOCATION_KEYS_STATUS_NT, " + 
			"TAppr.ALLOCATION_KEYS_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEYS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.KEY_ID = ?  And TAppr.KEY_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.KEY_ID,TPend.KEY_SEQUENCE, " + 
			"TPend.APPORTION_VALUE,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.ALLOCATION_KEYS_STATUS_NT, " + 
			"TPend.ALLOCATION_KEYS_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEYS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.KEY_ID = ?  And TPend.KEY_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getKeyId());	//[KEY_ID]
		objParams[2] = new Integer(dObj.getKeySequence());	//[KEY_SEQUENCE]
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
	public List<AllocationKeysVb> selectPendingRecordByPatent(AllocationKeysVb dObj){

		List<AllocationKeysVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.KEY_ID,TPend.KEY_SEQUENCE, " + 
				"TPend.APPORTION_VALUE,TPend.RECEIVE_OUC, TPend.RECEIVE_SBU_AT, TPend.RECEIVE_SBU,TPend.RECEIVE_PRODUCT,TPend.ALLOCATION_KEYS_STATUS_NT, " + 
				"TPend.ALLOCATION_KEYS_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
				"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_KEYS_PEND TPend " +
			"Where TPend.YEAR = ?  And TPend.KEY_ID = ?  And TPend.MAKER != ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = dObj.getKeyId();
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
	public List<AllocationKeysVb> getPgnQueryResults(AllocationKeysVb dObj, int intStatus){

		List<AllocationKeysVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID,YEAR, KEY_ID, KEY_SEQUENCE, APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT,"+
		"ALLOCATION_KEYS_STATUS_NT, ALLOCATION_KEYS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		" From ALLOCATION_KEYS_PGN "+
		"Where ACTION_ID = ? AND YEAR = ? AND KEY_ID = ? AND KEY_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getKeyId());
		objParams[3] = new Integer(dObj.getKeySequence());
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
	public List<AllocationKeysVb> getPgnQueryResults(AllocationKeysVb dObj){

		List<AllocationKeysVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID,YEAR, KEY_ID, KEY_SEQUENCE, APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT,"+
		"ALLOCATION_KEYS_STATUS_NT, ALLOCATION_KEYS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		" From ALLOCATION_KEYS_PGN "+
		"Where ACTION_ID = ? AND YEAR = ? AND KEY_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getKeyId());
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
	protected List<AllocationKeysVb> selectApprovedRecord(AllocationKeysVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationKeysVb> doSelectPendingRecord(AllocationKeysVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationKeys";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationKeys");
		tableName = "ALLOCATION_KEYS";
		childTableName = "ALLOCATION_KEYS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationKeysVb records){return records.getAllocationKeysStatus();}

	@Override
	protected void setStatus(AllocationKeysVb vObject,int status){vObject.setAllocationKeysStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationKeysVb vObject){
		String query = "Insert Into ALLOCATION_KEYS( " + 
		"YEAR, KEY_ID, KEY_SEQUENCE, APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, ALLOCATION_KEYS_STATUS_NT, " + 
			" ALLOCATION_KEYS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getKeySequence(),
			 vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
			 vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationKeysVb vObject){
		String query = "Insert Into ALLOCATION_KEYS_PEND( " + 
		"YEAR, KEY_ID, KEY_SEQUENCE, APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, ALLOCATION_KEYS_STATUS_NT, " + 
			" ALLOCATION_KEYS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getKeySequence(),
			 vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
			 vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationKeysVb vObject){
		String query = "Insert Into ALLOCATION_KEYS_PGN( ACTION_ID, " + 
		"YEAR, KEY_ID, KEY_SEQUENCE, APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, ALLOCATION_KEYS_STATUS_NT, " + 
			" ALLOCATION_KEYS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getKeyId(), vObject.getKeySequence(),
			 vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
			 vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationKeysVb vObject){
		String query = "Insert Into ALLOCATION_KEYS_PEND( " + 
		"YEAR, KEY_ID, KEY_SEQUENCE, APPORTION_VALUE, RECEIVE_OUC, RECEIVE_SBU_AT, RECEIVE_SBU, RECEIVE_PRODUCT, ALLOCATION_KEYS_STATUS_NT, " + 
			" ALLOCATION_KEYS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getKeySequence(), 
			 vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(), 
			 vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationKeysVb vObject){
		String query = "Update ALLOCATION_KEYS Set " + 
		"APPORTION_VALUE = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, ALLOCATION_KEYS_STATUS_NT = ?, " + 
		" ALLOCATION_KEYS_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And KEY_ID = ? " +
		" And KEY_SEQUENCE = ? ";

		Object args[] = {vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),
		 vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getKeyId(), 
		vObject.getKeySequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationKeysVb vObject){
		String query = "Update ALLOCATION_KEYS_PEND Set " + 
		"APPORTION_VALUE = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, ALLOCATION_KEYS_STATUS_NT = ?," +
		"ALLOCATION_KEYS_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And KEY_ID = ? " +
		" And KEY_SEQUENCE = ? ";

		Object args[] = {vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),  
		vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(),  
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getKeyId(), 
		vObject.getKeySequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationKeysVb vObject){
		String query = "Update ALLOCATION_KEYS_PGN Set " + 
		"APPORTION_VALUE = ?, RECEIVE_OUC = ?, RECEIVE_SBU_AT = ?, RECEIVE_SBU = ?, RECEIVE_PRODUCT = ?, ALLOCATION_KEYS_STATUS_NT = ?," +
		"ALLOCATION_KEYS_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And KEY_ID = ? " +
		" And KEY_SEQUENCE = ? AND ACTION_ID = ? ";

		Object args[] = {vObject.getApportionValue(), vObject.getReceiveOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getReceiveProduct(),  
		vObject.getAllocationKeysStatusNt(), vObject.getAllocationKeysStatus(), vObject.getRecordIndicatorNt(),  
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getKeyId(), 
		vObject.getKeySequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationKeysVb vObject){
		String query = "Delete From ALLOCATION_KEYS Where " + 
		"YEAR = ? AND " + 
		"KEY_ID = ? AND " + 
		"KEY_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getKeySequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationKeysVb vObject){
		String query = "Delete From ALLOCATION_KEYS_PEND Where " + 
		"YEAR = ? AND " + 
		"KEY_ID = ? AND " + 
		"KEY_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getKeyId(), vObject.getKeySequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationKeysVb vObject){
		String query = "Delete From ALLOCATION_KEYS_PGN Where ACTION_ID = ? " ;

		Object args[] = {vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationKeysVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " KEY_ID:" + vObject.getKeyId();
			strErrMsg =  strErrMsg + " KEY_SEQUENCE:" + vObject.getKeySequence();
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
	protected String getAuditString(AllocationKeysVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getKeyId());
			strAudit.append("!|#");
			strAudit.append(vObject.getKeySequence());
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

			strAudit.append(vObject.getAllocationKeysStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationKeysStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationKeysVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationKeysVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					vObject.setRecordIndicatorNt(7);
					vObject.setVisionSbuAt(3);
					vObject.setApportionValue(vObject.getApportionValue().replaceAll(",", ""));
					vObject.setAllocationKeysStatusNt(1);
					if(vObject.getAllocationKeysStatus() == -1)
						vObject.setAllocationKeysStatus(0);					
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setAllocationKeysStatusNt(1);
						vObject.setInternalStatus(1);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationKeysVb>)collTemp).get(0).getMaker());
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
