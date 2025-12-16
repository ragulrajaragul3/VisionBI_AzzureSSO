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
import com.vision.vb.AllocationVarKeyOucsVb;

public class AllocationVarKeyOucsDao extends AbstractDao<AllocationVarKeyOucsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationVarKeyOucsVb allocationVarKeyOucsVb = new AllocationVarKeyOucsVb();
				allocationVarKeyOucsVb.setYear(rs.getString("YEAR"));
				allocationVarKeyOucsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationVarKeyOucsVb.setVkOucSequence(rs.getString("VK_OUC_SEQUENCE"));
				allocationVarKeyOucsVb.setOucAttributeLevel(rs.getString("OUC_ATTRIBUTE_LEVEL"));
				allocationVarKeyOucsVb.setStartVkOuc(rs.getString("START_VK_OUC"));
				allocationVarKeyOucsVb.setEndVkOuc(rs.getString("END_VK_OUC"));
				allocationVarKeyOucsVb.setVkOucStatusNt(rs.getInt("VK_OUC_STATUS_NT"));
				allocationVarKeyOucsVb.setVkOucStatus(rs.getInt("VK_OUC_STATUS"));
				allocationVarKeyOucsVb.setDbStatus(rs.getInt("VK_OUC_STATUS"));
				allocationVarKeyOucsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationVarKeyOucsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationVarKeyOucsVb.setMaker(rs.getInt("MAKER"));
				allocationVarKeyOucsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationVarKeyOucsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationVarKeyOucsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationVarKeyOucsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationVarKeyOucsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationVarKeyOucsVb allocationVarKeyOucsVb = new AllocationVarKeyOucsVb();
				allocationVarKeyOucsVb.setYear(rs.getString("YEAR"));
				allocationVarKeyOucsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationVarKeyOucsVb.setVkOucSequence(rs.getString("VK_OUC_SEQUENCE"));
				allocationVarKeyOucsVb.setOucAttributeLevel(rs.getString("OUC_ATTRIBUTE_LEVEL"));
				allocationVarKeyOucsVb.setStartVkOuc(rs.getString("START_VK_OUC"));
				allocationVarKeyOucsVb.setEndVkOuc(rs.getString("END_VK_OUC"));
				allocationVarKeyOucsVb.setVkOucStatusNt(rs.getInt("VK_OUC_STATUS_NT"));
				allocationVarKeyOucsVb.setVkOucStatus(rs.getInt("VK_OUC_STATUS"));
				allocationVarKeyOucsVb.setDbStatus(rs.getInt("VK_OUC_STATUS"));
				allocationVarKeyOucsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationVarKeyOucsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationVarKeyOucsVb.setMaker(rs.getInt("MAKER"));
				allocationVarKeyOucsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationVarKeyOucsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationVarKeyOucsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationVarKeyOucsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationVarKeyOucsVb;
			}
		};
		return mapper;
	}
	public List<AllocationVarKeyOucsVb> getQueryResults(AllocationVarKeyOucsVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.VK_OUC_SEQUENCE," +
				"TAppr.OUC_ATTRIBUTE_LEVEL, TAppr.START_VK_OUC," +
				"TAppr.END_VK_OUC, TAppr.VK_OUC_STATUS_NT, TAppr.VK_OUC_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_VAR_KEY_OUCS TAppr    ");
			String strWhereNotExists = new String( "Not Exists (Select 'X' From ALLOCATION_VAR_KEY_OUCS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.VK_OUC_SEQUENCE = TAppr.VK_OUC_SEQUENCE) ");
			String strWhereNotExistsInPgn = new String( " Not Exists (Select 'X' From ALLOCATION_VAR_KEY_OUCS_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.VK_OUC_SEQUENCE = TAppr.VK_OUC_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.VK_OUC_SEQUENCE," +
				"TPend.OUC_ATTRIBUTE_LEVEL, TPend.START_VK_OUC," +
				"TPend.END_VK_OUC, TPend.VK_OUC_STATUS_NT, TPend.VK_OUC_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_VAR_KEY_OUCS_PEND TPend where Not Exists (Select 'X' From ALLOCATION_VAR_KEY_OUCS_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.VK_OUC_SEQUENCE = TPend.VK_OUC_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.VK_OUC_SEQUENCE," +
					"TPgn.OUC_ATTRIBUTE_LEVEL, TPgn.START_VK_OUC," +
					"TPgn.END_VK_OUC, TPgn.VK_OUC_STATUS_NT, TPgn.VK_OUC_STATUS," +
					"TPgn.RECORD_INDICATOR_NT, TPgn.RECORD_INDICATOR," +
					"TPgn.MAKER, TPgn.VERIFIER, TPgn.INTERNAL_STATUS," +
					"Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_VAR_KEY_OUCS_PGN TPgn  ");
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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE";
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

	public List<AllocationVarKeyOucsVb> getQueryResultsForReview(AllocationVarKeyOucsVb dObj, int intStatus){

		List<AllocationVarKeyOucsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.VK_OUC_SEQUENCE,TAppr.OUC_ATTRIBUTE_LEVEL,TAppr.START_VK_OUC,TAppr.END_VK_OUC, " + 
			"TAppr.VK_OUC_STATUS_NT,TAppr.VK_OUC_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			"'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VAR_KEY_OUCS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.VK_OUC_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_OUC_SEQUENCE,TPend.OUC_ATTRIBUTE_LEVEL,TPend.START_VK_OUC,TPend.END_VK_OUC, " + 
			"TPend.VK_OUC_STATUS_NT,TPend.VK_OUC_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			"'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VAR_KEY_OUCS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.VK_OUC_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new Integer(dObj.getVkOucSequence());	//[VK_OUC_SEQUENCE]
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
	public List<AllocationVarKeyOucsVb> selectPendingRecordByPatent(AllocationVarKeyOucsVb dObj){

		List<AllocationVarKeyOucsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_OUC_SEQUENCE,TPend.OUC_ATTRIBUTE_LEVEL,TPend.START_VK_OUC,TPend.END_VK_OUC, " + 
			"TPend.VK_OUC_STATUS_NT,TPend.VK_OUC_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			"'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VAR_KEY_OUCS_PEND TPend " + 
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
	public List<AllocationVarKeyOucsVb> getPgnQueryResults(AllocationVarKeyOucsVb dObj, int intStatus){

		List<AllocationVarKeyOucsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE, OUC_ATTRIBUTE_LEVEL, START_VK_OUC,"+
		"END_VK_OUC, VK_OUC_STATUS_NT, VK_OUC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_VAR_KEY_OUCS_PGN "+
		"Where ACTION_ID = ? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND VK_OUC_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = new Integer(dObj.getVkOucSequence());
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
	public List<AllocationVarKeyOucsVb> getQueryResults(AllocationVarKeyOucsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.VK_OUC_SEQUENCE,TAppr.OUC_ATTRIBUTE_LEVEL,TAppr.START_VK_OUC,TAppr.END_VK_OUC, " + 
			"TAppr.VK_OUC_STATUS_NT,TAppr.VK_OUC_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_VAR_KEY_OUCS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_VAR_KEY_OUCS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.VK_OUC_SEQUENCE = TPend.VK_OUC_SEQUENCE ) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_OUC_SEQUENCE,TPend.OUC_ATTRIBUTE_LEVEL,TPend.START_VK_OUC,TPend.END_VK_OUC, " + 
			"TPend.VK_OUC_STATUS_NT,TPend.VK_OUC_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_VAR_KEY_OUCS_PEND TPend ");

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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE";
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
	public List<AllocationVarKeyOucsVb> getPgnQueryResults(AllocationVarKeyOucsVb dObj){

		List<AllocationVarKeyOucsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE, OUC_ATTRIBUTE_LEVEL, START_VK_OUC,"+
		"END_VK_OUC, VK_OUC_STATUS_NT, VK_OUC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_VAR_KEY_OUCS_PGN "+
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
	@Override
	protected List<AllocationVarKeyOucsVb> selectApprovedRecord(AllocationVarKeyOucsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationVarKeyOucsVb> doSelectPendingRecord(AllocationVarKeyOucsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationVarKeyOucs";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationVarKeyOUCs");
		tableName = "ALLOCATION_VAR_KEY_OUCS";
		childTableName = "ALLOCATION_VAR_KEY_OUCS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationVarKeyOucsVb records){return records.getVkOucStatus();}

	@Override
	protected void setStatus(AllocationVarKeyOucsVb vObject,int status){vObject.setVkOucStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationVarKeyOucsVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_OUCS( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE, OUC_ATTRIBUTE_LEVEL, START_VK_OUC, END_VK_OUC, " + 
			" VK_OUC_STATUS_NT, VK_OUC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkOucSequence(),
			 vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(),
			 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationVarKeyOucsVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_OUCS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE, OUC_ATTRIBUTE_LEVEL, START_VK_OUC, END_VK_OUC, " + 
			" VK_OUC_STATUS_NT, VK_OUC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkOucSequence(),
			 vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(),
			 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertPgnRecord(AllocationVarKeyOucsVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_OUCS_PGN( ACTION_ID," + 
		"YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE, OUC_ATTRIBUTE_LEVEL, START_VK_OUC, END_VK_OUC, " + 
			" VK_OUC_STATUS_NT, VK_OUC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkOucSequence(),
			 vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(),
			 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationVarKeyOucsVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_OUCS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_OUC_SEQUENCE, OUC_ATTRIBUTE_LEVEL, START_VK_OUC, END_VK_OUC, " + 
			" VK_OUC_STATUS_NT, VK_OUC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkOucSequence(), 
			 vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(), 
			 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationVarKeyOucsVb vObject){
		String query = "Update ALLOCATION_VAR_KEY_OUCS Set " + 
		"OUC_ATTRIBUTE_LEVEL = ?, START_VK_OUC = ?, END_VK_OUC = ?, VK_OUC_STATUS_NT = ?, " + 
		" VK_OUC_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_OUC_SEQUENCE = ? ";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(),
		 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkOucSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationVarKeyOucsVb vObject){
		String query = "Update ALLOCATION_VAR_KEY_OUCS_PEND Set " + 
		"OUC_ATTRIBUTE_LEVEL = ?, START_VK_OUC = ?, END_VK_OUC = ?, VK_OUC_STATUS_NT = ?," +
		"VK_OUC_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?," +
		"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_OUC_SEQUENCE = ? ";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(),
		 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(), 
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkOucSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int updatePgnRecord(AllocationVarKeyOucsVb vObject){
		String query = "Update ALLOCATION_VAR_KEY_OUCS_PGN Set " + 
		"OUC_ATTRIBUTE_LEVEL = ?, START_VK_OUC = ?, END_VK_OUC = ?, VK_OUC_STATUS_NT = ?," +
		"VK_OUC_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?," +
		"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_OUC_SEQUENCE = ? AND ACTION_ID = ?";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getStartVkOuc(), vObject.getEndVkOuc(),
		 vObject.getVkOucStatusNt(), vObject.getVkOucStatus(), vObject.getRecordIndicatorNt(), 
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkOucSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationVarKeyOucsVb vObject){
		String query = "Delete From ALLOCATION_VAR_KEY_OUCS Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"VK_OUC_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkOucSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationVarKeyOucsVb vObject){
		String query = "Delete From ALLOCATION_VAR_KEY_OUCS_PEND Where " + 
		"YEAR = ? AND " +
		"ALLOCATION_SEQUENCE = ? AND " + 
		"VK_OUC_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkOucSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationVarKeyOucsVb vObject){
		String query = " Delete From ALLOCATION_VAR_KEY_OUCS_PGN Where ACTION_ID = ? "; 
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationVarKeyOucsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " VK_OUC_SEQUENCE:" + vObject.getVkOucSequence();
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
	protected String getAuditString(AllocationVarKeyOucsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getVkOucSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getStartVkOuc() != null)
				strAudit.append(vObject.getStartVkOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getEndVkOuc() != null)
				strAudit.append(vObject.getEndVkOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getVkOucStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getVkOucStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationVarKeyOucsVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationVarKeyOucsVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					if(vObject.getVkOucStatus() == -1)
						vObject.setVkOucStatus(0);					
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setVkOucStatusNt(1);
						vObject.setInternalStatus(1);
						retVal = insertPgnRecord(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = insertPgnRecord(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationVarKeyOucsVb>)collTemp).get(0).getMaker());
						retVal = updatePgnRecord(vObject);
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
