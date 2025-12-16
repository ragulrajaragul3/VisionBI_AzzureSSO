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
import com.vision.vb.AllocationVariableKeysVb;

public class AllocationVariableKeysDao extends AbstractDao<AllocationVariableKeysVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationVariableKeysVb allocationVariableKeysVb = new AllocationVariableKeysVb();
				allocationVariableKeysVb.setYear(rs.getString("YEAR"));
				allocationVariableKeysVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationVariableKeysVb.setVkSequence(rs.getString("VK_SEQUENCE"));
				allocationVariableKeysVb.setMrlAttributeLevel(rs.getString("MRL_ATTRIBUTE_LEVEL"));
				allocationVariableKeysVb.setMrlAttribute(rs.getString("MRL_ATTRIBUTE"));
				allocationVariableKeysVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				allocationVariableKeysVb.setVkBalType(rs.getInt("VK_BAL_TYPE"));
				allocationVariableKeysVb.setVkOperand(rs.getString("VK_OPERAND"));
				allocationVariableKeysVb.setAllocVkStatusNt(rs.getInt("ALLOC_VK_STATUS_NT"));
				allocationVariableKeysVb.setAllocVkStatus(rs.getInt("ALLOC_VK_STATUS"));
				allocationVariableKeysVb.setDbStatus(rs.getInt("ALLOC_VK_STATUS"));
				allocationVariableKeysVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationVariableKeysVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationVariableKeysVb.setMaker(rs.getInt("MAKER"));
				allocationVariableKeysVb.setVerifier(rs.getInt("VERIFIER"));
				allocationVariableKeysVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationVariableKeysVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationVariableKeysVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationVariableKeysVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationVariableKeysVb allocationVariableKeysVb = new AllocationVariableKeysVb();
				allocationVariableKeysVb.setYear(rs.getString("YEAR"));
				allocationVariableKeysVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationVariableKeysVb.setVkSequence(rs.getString("VK_SEQUENCE"));
				allocationVariableKeysVb.setMrlAttributeLevel(rs.getString("MRL_ATTRIBUTE_LEVEL"));
				allocationVariableKeysVb.setMrlAttribute(rs.getString("MRL_ATTRIBUTE"));
				allocationVariableKeysVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				allocationVariableKeysVb.setVkBalType(rs.getInt("VK_BAL_TYPE"));
				allocationVariableKeysVb.setVkOperand(rs.getString("VK_OPERAND"));
				allocationVariableKeysVb.setAllocVkStatusNt(rs.getInt("ALLOC_VK_STATUS_NT"));
				allocationVariableKeysVb.setAllocVkStatus(rs.getInt("ALLOC_VK_STATUS"));
				allocationVariableKeysVb.setDbStatus(rs.getInt("ALLOC_VK_STATUS"));
				allocationVariableKeysVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationVariableKeysVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationVariableKeysVb.setMaker(rs.getInt("MAKER"));
				allocationVariableKeysVb.setVerifier(rs.getInt("VERIFIER"));
				allocationVariableKeysVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationVariableKeysVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationVariableKeysVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationVariableKeysVb;
			}
		};
		return mapper;
	}
	public List<AllocationVariableKeysVb> getQueryResults(AllocationVariableKeysVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.VK_SEQUENCE," +
				"TAppr.MRL_ATTRIBUTE_LEVEL, TAppr.MRL_ATTRIBUTE," +
				"TAppr.BAL_TYPE_NT, TAppr.VK_BAL_TYPE,TAppr.VK_OPERAND, TAppr.ALLOC_VK_STATUS_NT," +
				"TAppr.ALLOC_VK_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_VARIABLE_KEYS TAppr    ");
			String strWhereNotExists = new String( " Not Exists (Select 'X' From ALLOCATION_VARIABLE_KEYS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.VK_SEQUENCE = TAppr.VK_SEQUENCE) ");
			String strWhereNotExistsInPgn = new String( " Not Exists (Select 'X' From ALLOCATION_VARIABLE_KEYS_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.VK_SEQUENCE = TAppr.VK_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') "); 		

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.VK_SEQUENCE," +
				"TPend.MRL_ATTRIBUTE_LEVEL, TPend.MRL_ATTRIBUTE," +
				"TPend.BAL_TYPE_NT, TPend.VK_BAL_TYPE,TPend.VK_OPERAND, TPend.ALLOC_VK_STATUS_NT," +
				"TPend.ALLOC_VK_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_VARIABLE_KEYS_PEND TPend WHERE Not Exists (Select 'X' From ALLOCATION_VARIABLE_KEYS_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.VK_SEQUENCE = TPend.VK_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.VK_SEQUENCE," +
					"TPgn.MRL_ATTRIBUTE_LEVEL, TPgn.MRL_ATTRIBUTE," +
					"TPgn.BAL_TYPE_NT, TPgn.VK_BAL_TYPE,TPgn.VK_OPERAND, TPgn.ALLOC_VK_STATUS_NT," +
					"TPgn.ALLOC_VK_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_VARIABLE_KEYS_PGN TPgn ");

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
			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE";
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

	public List<AllocationVariableKeysVb> getQueryResultsForReview(AllocationVariableKeysVb dObj, int intStatus){

		List<AllocationVariableKeysVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.VK_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.VK_BAL_TYPE,TAppr.VK_OPERAND,TAppr.ALLOC_VK_STATUS_NT,TAppr.ALLOC_VK_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VARIABLE_KEYS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.VK_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE,TPend.BAL_TYPE_NT, " + 
			"TPend.VK_BAL_TYPE,TPend.VK_OPERAND,TPend.ALLOC_VK_STATUS_NT,TPend.ALLOC_VK_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VARIABLE_KEYS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.VK_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new Integer(dObj.getVkSequence());	//[VK_SEQUENCE]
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
	
	public List<AllocationVariableKeysVb> selectPendingRecordByPatent(AllocationVariableKeysVb dObj){

		List<AllocationVariableKeysVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE,TPend.BAL_TYPE_NT, " + 
			"TPend.VK_BAL_TYPE,TPend.VK_OPERAND,TPend.ALLOC_VK_STATUS_NT,TPend.ALLOC_VK_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VARIABLE_KEYS_PEND TPend " + 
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
	public List<AllocationVariableKeysVb> getPgnQueryResults(AllocationVariableKeysVb dObj, int intStatus){

		List<AllocationVariableKeysVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE,"+
		"BAL_TYPE_NT, VK_BAL_TYPE, ALLOC_VK_STATUS_NT, ALLOC_VK_STATUS, RECORD_INDICATOR_NT,"+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_VARIABLE_KEYS_PGN "+
		"Where ACTION_ID = ? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND VK_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = new Integer(dObj.getVkSequence());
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
	public List<AllocationVariableKeysVb> getPgnQueryResults(AllocationVariableKeysVb dObj){

		List<AllocationVariableKeysVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE,"+
		"BAL_TYPE_NT, VK_BAL_TYPE, VK_OPERAND, ALLOC_VK_STATUS_NT, ALLOC_VK_STATUS, RECORD_INDICATOR_NT,"+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_VARIABLE_KEYS_PGN "+
		"Where ACTION_ID = ? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? ");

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
	public List<AllocationVariableKeysVb> getQueryResults(AllocationVariableKeysVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.VK_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.VK_BAL_TYPE,TAppr.VK_OPERAND,TAppr.ALLOC_VK_STATUS_NT,TAppr.ALLOC_VK_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy') DATE_CREATION From ALLOCATION_VARIABLE_KEYS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_VARIABLE_KEYS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.VK_SEQUENCE = TPend.VK_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE,TPend.BAL_TYPE_NT, " + 
			"TPend.VK_BAL_TYPE,TPend.VK_OPERAND,TPend.ALLOC_VK_STATUS_NT,TPend.ALLOC_VK_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy') DATE_CREATION From ALLOCATION_VARIABLE_KEYS_PEND TPend ");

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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE";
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
	protected List<AllocationVariableKeysVb> selectApprovedRecord(AllocationVariableKeysVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationVariableKeysVb> doSelectPendingRecord(AllocationVariableKeysVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationVariableKeys";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationVariableKeys");
		tableName = "ALLOCATION_VARIABLE_KEYS";
		childTableName = "ALLOCATION_VARIABLE_KEYS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationVariableKeysVb records){return records.getAllocVkStatus();}

	@Override
	protected void setStatus(AllocationVariableKeysVb vObject,int status){vObject.setAllocVkStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationVariableKeysVb vObject){
		String query = "Insert Into ALLOCATION_VARIABLE_KEYS( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, BAL_TYPE_NT, " + 
			" VK_BAL_TYPE, VK_OPERAND, ALLOC_VK_STATUS_NT, ALLOC_VK_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkSequence(),
			 vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(),
			 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationVariableKeysVb vObject){
		String query = "Insert Into ALLOCATION_VARIABLE_KEYS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, BAL_TYPE_NT, " + 
			" VK_BAL_TYPE, VK_OPERAND, ALLOC_VK_STATUS_NT, ALLOC_VK_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkSequence(),
			 vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(),
			 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationVariableKeysVb vObject){
		String query = "Insert Into ALLOCATION_VARIABLE_KEYS_PGN( ACTION_ID, " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, BAL_TYPE_NT, " + 
			" VK_BAL_TYPE, VK_OPERAND, ALLOC_VK_STATUS_NT, ALLOC_VK_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkSequence(),
			 vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(),
			 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationVariableKeysVb vObject){
		String query = "Insert Into ALLOCATION_VARIABLE_KEYS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, BAL_TYPE_NT, " + 
			" VK_BAL_TYPE, VK_OPERAND, ALLOC_VK_STATUS_NT, ALLOC_VK_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkSequence(), 
			 vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(), 
			 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationVariableKeysVb vObject){
		String query = "Update ALLOCATION_VARIABLE_KEYS Set " + 
		"MRL_ATTRIBUTE_LEVEL = ?, MRL_ATTRIBUTE = ?, BAL_TYPE_NT = ?, VK_BAL_TYPE = ?, VK_OPERAND = ?, " + 
		" ALLOC_VK_STATUS_NT = ?, ALLOC_VK_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_SEQUENCE = ? ";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(),
		 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationVariableKeysVb vObject){
		String query = "Update ALLOCATION_VARIABLE_KEYS_PEND Set " + 
		"MRL_ATTRIBUTE_LEVEL = ?, MRL_ATTRIBUTE = ?, BAL_TYPE_NT = ?, VK_BAL_TYPE = ?, VK_OPERAND = ?," +
		"ALLOC_VK_STATUS_NT = ?, ALLOC_VK_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_SEQUENCE = ? ";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(),  
		 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(),  
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationVariableKeysVb vObject){
		String query = "Update ALLOCATION_VARIABLE_KEYS_PGN Set " + 
		"MRL_ATTRIBUTE_LEVEL = ?, MRL_ATTRIBUTE = ?, BAL_TYPE_NT = ?, VK_BAL_TYPE = ?, VK_OPERAND = ?," +
		"ALLOC_VK_STATUS_NT = ?, ALLOC_VK_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_SEQUENCE = ? AND ACTION_ID = ? ";

		Object args[] = {vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), vObject.getBalTypeNt(),  
		 vObject.getVkBalType(), vObject.getVkOperand(), vObject.getAllocVkStatusNt(), vObject.getAllocVkStatus(),  
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationVariableKeysVb vObject){
		String query = "Delete From ALLOCATION_VARIABLE_KEYS Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"VK_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationVariableKeysVb vObject){
		String query = "Delete From ALLOCATION_VARIABLE_KEYS_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"VK_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationVariableKeysVb vObject){
		String query = " Delete From ALLOCATION_VARIABLE_KEYS_PGN Where ACTION_ID = ? "; 
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationVariableKeysVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " VK_SEQUENCE:" + vObject.getVkSequence();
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
	protected String getAuditString(AllocationVariableKeysVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getVkSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getMrlAttribute() != null)
				strAudit.append(vObject.getMrlAttribute().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getVkBalType());
			strAudit.append("!|#");
			if(vObject.getVkOperand() != null)
				strAudit.append(vObject.getVkOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAllocVkStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocVkStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationVariableKeysVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationVariableKeysVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					if(vObject.getAllocVkStatus() == -1)
						vObject.setAllocVkStatus(0);					
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setAllocVkStatusNt(1);
						vObject.setInternalStatus(1);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationVariableKeysVb>)collTemp).get(0).getMaker());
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
