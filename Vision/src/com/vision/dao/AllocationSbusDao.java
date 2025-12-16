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
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationSbusVb;

public class AllocationSbusDao extends AbstractDao<AllocationSbusVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationSbusVb allocationSbusVb = new AllocationSbusVb();
				allocationSbusVb.setYear(rs.getString("YEAR"));
				allocationSbusVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationSbusVb.setSbuSequence(rs.getString("SBU_SEQUENCE"));
				allocationSbusVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				allocationSbusVb.setVisionSbu(rs.getString("VISION_SBU"));
				allocationSbusVb.setAllocationSbuStatusNt(rs.getInt("ALLOCATION_STATUS_NT"));
				allocationSbusVb.setAllocationSbuStatus(rs.getInt("ALLOCATION_STATUS"));
				allocationSbusVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationSbusVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationSbusVb.setMaker(rs.getInt("MAKER"));
				allocationSbusVb.setVerifier(rs.getInt("VERIFIER"));
				allocationSbusVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationSbusVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationSbusVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationSbusVb;
			}
		};
		return mapper;
	}
	
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationSbusVb allocationSbusVb = new AllocationSbusVb();
				allocationSbusVb.setYear(rs.getString("YEAR"));
				allocationSbusVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationSbusVb.setSbuSequence(rs.getString("SBU_SEQUENCE"));
				allocationSbusVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				allocationSbusVb.setVisionSbu(rs.getString("VISION_SBU"));
				allocationSbusVb.setAllocationSbuStatusNt(rs.getInt("ALLOCATION_STATUS_NT"));
				allocationSbusVb.setAllocationSbuStatus(rs.getInt("ALLOCATION_STATUS"));
				allocationSbusVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationSbusVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationSbusVb.setMaker(rs.getInt("MAKER"));
				allocationSbusVb.setVerifier(rs.getInt("VERIFIER"));
				allocationSbusVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationSbusVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationSbusVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationSbusVb;
			}
		};
		return mapper;
	}
	public List<AllocationSbusVb> getQueryPopupResults(AllocationSbusVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.SBU_SEQUENCE," +
				"TAppr.VISION_SBU, TAppr.VISION_SBU_AT," +
				"TAppr.ALLOCATION_STATUS_NT, TAppr.ALLOCATION_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_SBUS TAppr ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.SBU_SEQUENCE," +
				"TPend.VISION_SBU, TPend.VISION_SBU_AT," +
				"TPend.ALLOCATION_STATUS_NT, TPend.ALLOCATION_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_SBUS_PEND TPend ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_SBUS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.SBU_SEQUENCE = TPend.SBU_SEQUENCE)");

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

		String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getMapper());
	}	
	public List<AllocationSbusVb> getQueryResults(AllocationSbusVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.SBU_SEQUENCE," +
				"TAppr.VISION_SBU, TAppr.VISION_SBU_AT," +
				"TAppr.ALLOCATION_STATUS_NT, TAppr.ALLOCATION_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_SBUS TAppr   ");
			String strWhereNotExists = new String( " Not Exists (Select 'X' From ALLOCATION_SBUS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.SBU_SEQUENCE = TAppr.SBU_SEQUENCE ) ");
			String strWhereNotExistsInPgn = new String( "Not Exists (Select 'X' From ALLOCATION_SBUS_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.SBU_SEQUENCE = TAppr.SBU_SEQUENCE AND TPgn.ACTION_ID  = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.SBU_SEQUENCE," +
				"TPend.VISION_SBU, TPend.VISION_SBU_AT," +
				"TPend.ALLOCATION_STATUS_NT, TPend.ALLOCATION_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_SBUS_PEND TPend where Not Exists (Select 'X' From ALLOCATION_SBUS_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.SBU_SEQUENCE = TPend.SBU_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			
			StringBuffer strBufPgn = new StringBuffer("Select  TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.SBU_SEQUENCE," +
					"TPgn.VISION_SBU, TPgn.VISION_SBU_AT," +
					"TPgn.ALLOCATION_STATUS_NT, TPgn.ALLOCATION_STATUS," +
					"TPgn.RECORD_INDICATOR_NT, TPgn.RECORD_INDICATOR," +
					"TPgn.MAKER, TPgn.VERIFIER, TPgn.INTERNAL_STATUS," +
					"Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_SBUS_PGN TPgn ");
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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE";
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
	public List<AllocationSbusVb> getPgnQueryResults(AllocationSbusVb dObj, int intStatus){

		List<AllocationSbusVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("	Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE, VISION_SBU, VISION_SBU_AT,"+
		"ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER,"+
		"VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"+
		" From ALLOCATION_SBUS_PGN "+
		"Where YEAR = ? AND ALLOCATION_SEQUENCE = ? AND SBU_SEQUENCE = ? AND ACTION_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());
		objParams[1] = new Long(dObj.getAllocationSequence());
		objParams[2] = new Integer(dObj.getSbuSequence());
		objParams[3] = dObj.getActionId();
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
	public List<AllocationSbusVb> getPgnQueryResults(AllocationSbusVb dObj){

		List<AllocationSbusVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("	Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE, VISION_SBU, VISION_SBU_AT,"+
		"ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER,"+
		"VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"+
		" From ALLOCATION_SBUS_PGN "+
		"Where YEAR = ? AND ALLOCATION_SEQUENCE = ? AND ACTION_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());
		objParams[1] = new Long(dObj.getAllocationSequence());
		objParams[2] = dObj.getActionId();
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
	public List<AllocationSbusVb> getQueryResultsForReview(AllocationSbusVb dObj, int intStatus){

		List<AllocationSbusVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.SBU_SEQUENCE,TAppr.VISION_SBU, TAppr.VISION_SBU_AT,TAppr.ALLOCATION_STATUS_NT, " + 
			"TAppr.ALLOCATION_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_SBUS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.SBU_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.SBU_SEQUENCE,TPend.VISION_SBU, TPend.VISION_SBU_AT,TPend.ALLOCATION_STATUS_NT, " + 
			"TPend.ALLOCATION_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_SBUS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.SBU_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new Integer(dObj.getSbuSequence());	//[SBU_SEQUENCE]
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
	public List<AllocationSbusVb> selectPendingRecordByPatent(AllocationSbusVb dObj){

		List<AllocationSbusVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.SBU_SEQUENCE,TPend.VISION_SBU, TPend.VISION_SBU_AT,TPend.ALLOCATION_STATUS_NT, " + 
			"TPend.ALLOCATION_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_SBUS_PEND TPend " +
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
	@Override
	protected List<AllocationSbusVb> selectApprovedRecord(AllocationSbusVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationSbusVb> doSelectPendingRecord(AllocationSbusVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationSbus";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationSBUs");
		tableName = "ALLOCATION_SBUS";
		childTableName = "ALLOCATION_SBUS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationSbusVb records){return records.getAllocationSbuStatus();}

	@Override
	protected void setStatus(AllocationSbusVb vObject,int status){vObject.setAllocationSbuStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationSbusVb vObject){
		String query = "Insert Into ALLOCATION_SBUS( " + 
		"YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE, VISION_SBU, VISION_SBU_AT, " + 
			" ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getSbuSequence(),
			 vObject.getVisionSbu(), vObject.getVisionSbuAt(), vObject.getAllocationSbuStatusNt(),
			 vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationSbusVb vObject){
		String query = "Insert Into ALLOCATION_SBUS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE, VISION_SBU, VISION_SBU_AT, " + 
			" ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getSbuSequence(),
			 vObject.getVisionSbu(), vObject.getVisionSbuAt(), vObject.getAllocationSbuStatusNt(),
			 vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertPgnRecord(AllocationSbusVb vObject){
		vObject.setInternalStatus(0);
		String query = "Insert Into ALLOCATION_SBUS_PGN( " + 
		"ACTION_ID, YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE, VISION_SBU, VISION_SBU_AT, " + 
			" ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getSbuSequence(),
			 vObject.getVisionSbu(), vObject.getVisionSbuAt(), vObject.getAllocationSbuStatusNt(),
			 vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPendWithDc(AllocationSbusVb vObject){
		String query = "Insert Into ALLOCATION_SBUS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, SBU_SEQUENCE, VISION_SBU, VISION_SBU_AT, " + 
			" ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getSbuSequence(), 
			 vObject.getVisionSbu(), vObject.getVisionSbuAt(), vObject.getAllocationSbuStatusNt(), 
			 vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectPendingRecordByPatent(AllocationControlsVb vObject){
		String query = 		"Select count(1) "+
		"From ALLOCATION_SBUS_PEND "+
		"Where YEAR = ? AND ALLOCATION_SEQUENCE = ? AND MAKER != ?";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getMaker()};

		return getJdbcTemplate().queryForInt(query,args);
	}
	@Override
	protected int doUpdateAppr(AllocationSbusVb vObject){
		String query = "Update ALLOCATION_SBUS Set " + 
		"VISION_SBU = ?, VISION_SBU_AT = ?, ALLOCATION_STATUS_NT = ?, ALLOCATION_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And SBU_SEQUENCE = ? ";

		Object args[] = {vObject.getVisionSbu(), vObject.getVisionSbuAt(),
		 vObject.getAllocationSbuStatusNt(), vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getSbuSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationSbusVb vObject){
		String query = "Update ALLOCATION_SBUS_PEND Set " + 
		"VISION_SBU = ?, VISION_SBU_AT = ?, ALLOCATION_STATUS_NT = ?, ALLOCATION_STATUS = ?," +
		"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		"DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And SBU_SEQUENCE = ? ";

		Object args[] = {vObject.getVisionSbu(), vObject.getVisionSbuAt(), 
		vObject.getAllocationSbuStatusNt(), vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(), 
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getSbuSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int updatePgnRecord(AllocationSbusVb vObject){
		vObject.setInternalStatus(0);
		String query = "Update ALLOCATION_SBUS_PGN Set  " + 
		"VISION_SBU = ?, VISION_SBU_AT = ?, ALLOCATION_STATUS_NT = ?, ALLOCATION_STATUS = ?," +
		"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		"DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And SBU_SEQUENCE = ? AND ACTION_ID = ?";

		Object args[] = {vObject.getVisionSbu(), vObject.getVisionSbuAt(), 
		vObject.getAllocationSbuStatusNt(), vObject.getAllocationSbuStatus(), vObject.getRecordIndicatorNt(), 
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getSbuSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}	
	
	@Override
	protected int doDeleteAppr(AllocationSbusVb vObject){
		String query = "Delete From ALLOCATION_SBUS Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"SBU_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getSbuSequence()};

		return getJdbcTemplate().update(query,args);
	}
 
	@Override
	protected int deletePendingRecord(AllocationSbusVb vObject){
		String query = "Delete From ALLOCATION_SBUS_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"SBU_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getSbuSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationSbusVb vObject){
		String query = " Delete From ALLOCATION_SBUS_PGN Where ACTION_ID = ? "; 
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationSbusVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " SBU_SEQUENCE:" + vObject.getSbuSequence();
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
	protected String getAuditString(AllocationSbusVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getSbuSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getVisionSbuAt());
			strAudit.append("!|#");
			strAudit.append(vObject.getVisionSbu());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSbuStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSbuStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationSbusVb> listSbus, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationSbusVb vObject: listSbus)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					vObject.setRecordIndicatorNt(7);
					vObject.setVisionSbuAt(3);
					vObject.setAllocationSbuStatusNt(1);
					if(vObject.getAllocationSbuStatus() == -1)
						vObject.setAllocationSbuStatus(0);
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(1);
						retVal = insertPgnRecord(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = insertPgnRecord(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationSbusVb>)collTemp).get(0).getMaker());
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
