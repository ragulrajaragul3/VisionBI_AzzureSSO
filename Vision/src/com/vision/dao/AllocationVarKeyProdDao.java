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
import com.vision.vb.AllocationVarKeyProductVb;

public class AllocationVarKeyProdDao extends AbstractDao<AllocationVarKeyProductVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationVarKeyProductVb allocationVarKeyProdVb = new AllocationVarKeyProductVb();
				allocationVarKeyProdVb.setYear(rs.getString("YEAR"));
				allocationVarKeyProdVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationVarKeyProdVb.setVkProductSequence(rs.getString("VK_PRODUCT_SEQUENCE"));
				allocationVarKeyProdVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				allocationVarKeyProdVb.setStartVkProduct(rs.getString("START_VK_PRODUCT"));
				allocationVarKeyProdVb.setEndVkProduct(rs.getString("END_VK_PRODUCT"));
				allocationVarKeyProdVb.setVkProductStatusNt(rs.getInt("VK_PRODUCT_STATUS_NT"));
				allocationVarKeyProdVb.setVkProductStatus(rs.getInt("VK_PRODUCT_STATUS"));
				allocationVarKeyProdVb.setDbStatus(rs.getInt("VK_PRODUCT_STATUS"));
				allocationVarKeyProdVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationVarKeyProdVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationVarKeyProdVb.setMaker(rs.getInt("MAKER"));
				allocationVarKeyProdVb.setVerifier(rs.getInt("VERIFIER"));
				allocationVarKeyProdVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationVarKeyProdVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationVarKeyProdVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationVarKeyProdVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationVarKeyProductVb allocationVarKeyProdVb = new AllocationVarKeyProductVb();
				allocationVarKeyProdVb.setYear(rs.getString("YEAR"));
				allocationVarKeyProdVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationVarKeyProdVb.setVkProductSequence(rs.getString("VK_PRODUCT_SEQUENCE"));
				allocationVarKeyProdVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				allocationVarKeyProdVb.setStartVkProduct(rs.getString("START_VK_PRODUCT"));
				allocationVarKeyProdVb.setEndVkProduct(rs.getString("END_VK_PRODUCT"));
				allocationVarKeyProdVb.setVkProductStatusNt(rs.getInt("VK_PRODUCT_STATUS_NT"));
				allocationVarKeyProdVb.setVkProductStatus(rs.getInt("VK_PRODUCT_STATUS"));
				allocationVarKeyProdVb.setDbStatus(rs.getInt("VK_PRODUCT_STATUS"));
				allocationVarKeyProdVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationVarKeyProdVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationVarKeyProdVb.setMaker(rs.getInt("MAKER"));
				allocationVarKeyProdVb.setVerifier(rs.getInt("VERIFIER"));
				allocationVarKeyProdVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationVarKeyProdVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationVarKeyProdVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationVarKeyProdVb;
			}
		};
		return mapper;
	}
	public List<AllocationVarKeyProductVb> getQueryResults(AllocationVarKeyProductVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.VK_PRODUCT_SEQUENCE," +
				"TAppr.PRODUCT_ATTRIBUTE_LEVEL, TAppr.START_VK_PRODUCT," +
				"TAppr.END_VK_PRODUCT, TAppr.VK_PRODUCT_STATUS_NT," +
				"TAppr.VK_PRODUCT_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_VAR_KEY_PROD TAppr  ");
			String strWhereNotExists = new String( "  Not Exists (Select 'X' From ALLOCATION_VAR_KEY_PROD_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.VK_PRODUCT_SEQUENCE = TAppr.VK_PRODUCT_SEQUENCE) ");
			String strWhereNotExistsInPgn = new String( "Not Exists (Select 'X' From ALLOCATION_VAR_KEY_PROD_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.VK_PRODUCT_SEQUENCE = TAppr.VK_PRODUCT_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.VK_PRODUCT_SEQUENCE," +
				"TPend.PRODUCT_ATTRIBUTE_LEVEL, TPend.START_VK_PRODUCT," +
				"TPend.END_VK_PRODUCT, TPend.VK_PRODUCT_STATUS_NT," +
				"TPend.VK_PRODUCT_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_VAR_KEY_PROD_PEND TPend where Not Exists (Select 'X' From ALLOCATION_VAR_KEY_PROD_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.VK_PRODUCT_SEQUENCE = TPend.VK_PRODUCT_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.VK_PRODUCT_SEQUENCE," +
					"TPgn.PRODUCT_ATTRIBUTE_LEVEL, TPgn.START_VK_PRODUCT," +
					"TPgn.END_VK_PRODUCT, TPgn.VK_PRODUCT_STATUS_NT," +
					"TPgn.VK_PRODUCT_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_VAR_KEY_PROD_PGN TPgn ");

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
			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE";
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

	public List<AllocationVarKeyProductVb> getQueryResultsForReview(AllocationVarKeyProductVb dObj, int intStatus){

		List<AllocationVarKeyProductVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.VK_PRODUCT_SEQUENCE,TAppr.PRODUCT_ATTRIBUTE_LEVEL,TAppr.START_VK_PRODUCT,TAppr.END_VK_PRODUCT, " + 
			"TAppr.VK_PRODUCT_STATUS_NT,TAppr.VK_PRODUCT_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VAR_KEY_PROD TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.VK_PRODUCT_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_PRODUCT_SEQUENCE,TPend.PRODUCT_ATTRIBUTE_LEVEL,TPend.START_VK_PRODUCT,TPend.END_VK_PRODUCT, " + 
			"TPend.VK_PRODUCT_STATUS_NT,TPend.VK_PRODUCT_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VAR_KEY_PROD_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.VK_PRODUCT_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new Integer(dObj.getVkProductSequence());	//[VK_PRODUCT_SEQUENCE]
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
	
	public List<AllocationVarKeyProductVb> selectPendingRecordByPatent(AllocationVarKeyProductVb dObj){

		List<AllocationVarKeyProductVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_PRODUCT_SEQUENCE,TPend.PRODUCT_ATTRIBUTE_LEVEL,TPend.START_VK_PRODUCT,TPend.END_VK_PRODUCT, " + 
			"TPend.VK_PRODUCT_STATUS_NT,TPend.VK_PRODUCT_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_VAR_KEY_PROD_PEND TPend " + 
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
	public List<AllocationVarKeyProductVb> getPgnQueryResults(AllocationVarKeyProductVb dObj,int index){

		List<AllocationVarKeyProductVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer(" Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_VK_PRODUCT,"+
		"END_VK_PRODUCT, VK_PRODUCT_STATUS_NT, VK_PRODUCT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"+
		" From ALLOCATION_VAR_KEY_PROD_PGN "+
		" Where ACTION_ID = ? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? AND VK_PRODUCT_SEQUENCE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getActionId();
		objParams[1] = new Integer(dObj.getYear());
		objParams[2] = new Long(dObj.getAllocationSequence());
		objParams[3] = new Integer(dObj.getVkProductSequence());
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
	public List<AllocationVarKeyProductVb> getQueryResults(AllocationVarKeyProductVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.VK_PRODUCT_SEQUENCE,TAppr.PRODUCT_ATTRIBUTE_LEVEL,TAppr.START_VK_PRODUCT,TAppr.END_VK_PRODUCT, " + 
			"TAppr.VK_PRODUCT_STATUS_NT,TAppr.VK_PRODUCT_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_VAR_KEY_PROD TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_VAR_KEY_PROD_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.VK_PRODUCT_SEQUENCE = TPend.VK_PRODUCT_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.VK_PRODUCT_SEQUENCE,TPend.PRODUCT_ATTRIBUTE_LEVEL,TPend.START_VK_PRODUCT,TPend.END_VK_PRODUCT, " + 
			"TPend.VK_PRODUCT_STATUS_NT,TPend.VK_PRODUCT_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_VAR_KEY_PROD_PEND TPend ");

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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE";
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
	public List<AllocationVarKeyProductVb> getPgnQueryResults(AllocationVarKeyProductVb dObj){

		List<AllocationVarKeyProductVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer(" Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_VK_PRODUCT,"+
		"END_VK_PRODUCT, VK_PRODUCT_STATUS_NT, VK_PRODUCT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"+
		" From ALLOCATION_VAR_KEY_PROD_PGN "+
		" Where ACTION_ID = ? AND YEAR = ? AND ALLOCATION_SEQUENCE = ? ");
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
	protected List<AllocationVarKeyProductVb> selectApprovedRecord(AllocationVarKeyProductVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationVarKeyProductVb> doSelectPendingRecord(AllocationVarKeyProductVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationVarKeyProd";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationVarKeyProd");
		tableName = "ALLOCATION_VAR_KEY_PROD";
		childTableName = "ALLOCATION_VAR_KEY_PROD";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationVarKeyProductVb records){return records.getVkProductStatus();}

	@Override
	protected void setStatus(AllocationVarKeyProductVb vObject,int status){vObject.setVkProductStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationVarKeyProductVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_PROD( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_VK_PRODUCT, " + 
			" END_VK_PRODUCT, VK_PRODUCT_STATUS_NT, VK_PRODUCT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkProductSequence(),
			 vObject.getProductAttributeLevel(), vObject.getStartVkProduct(), vObject.getEndVkProduct(),
			 vObject.getVkProductStatusNt(), vObject.getVkProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationVarKeyProductVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_PROD_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_VK_PRODUCT, " + 
			" END_VK_PRODUCT, VK_PRODUCT_STATUS_NT, VK_PRODUCT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkProductSequence(),
			 vObject.getProductAttributeLevel(), vObject.getStartVkProduct(), vObject.getEndVkProduct(),
			 vObject.getVkProductStatusNt(), vObject.getVkProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationVarKeyProductVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_PROD_PGN( ACTION_ID," + 
		"YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_VK_PRODUCT, " + 
			" END_VK_PRODUCT, VK_PRODUCT_STATUS_NT, VK_PRODUCT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkProductSequence(),
			 vObject.getProductAttributeLevel(), vObject.getStartVkProduct(), vObject.getEndVkProduct(),
			 vObject.getVkProductStatusNt(), vObject.getVkProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationVarKeyProductVb vObject){
		String query = "Insert Into ALLOCATION_VAR_KEY_PROD_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, VK_PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_VK_PRODUCT, " + 
			" END_VK_PRODUCT, VK_PRODUCT_STATUS_NT, VK_PRODUCT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkProductSequence(), 
			 vObject.getProductAttributeLevel(), vObject.getStartVkProduct(), vObject.getEndVkProduct(), 
			 vObject.getVkProductStatusNt(), vObject.getVkProductStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationVarKeyProductVb vObject){
		String query = "Update ALLOCATION_VAR_KEY_PROD Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ?, START_VK_PRODUCT = ?, END_VK_PRODUCT = ?, VK_PRODUCT_STATUS_NT = ?, " + 
		" VK_PRODUCT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_PRODUCT_SEQUENCE = ? ";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getStartVkProduct(),
		 vObject.getEndVkProduct(), vObject.getVkProductStatusNt(), vObject.getVkProductStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkProductSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationVarKeyProductVb vObject){
		String query = "Update ALLOCATION_VAR_KEY_PROD_PEND Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ?, START_VK_PRODUCT = ?, END_VK_PRODUCT = ?, VK_PRODUCT_STATUS_NT = ?," +
		"VK_PRODUCT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_PRODUCT_SEQUENCE = ? ";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getStartVkProduct(),  
		vObject.getEndVkProduct(), vObject.getVkProductStatusNt(), vObject.getVkProductStatus(),  
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkProductSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationVarKeyProductVb vObject){
		String query = "Update ALLOCATION_VAR_KEY_PROD_PGN Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ?, START_VK_PRODUCT = ?, END_VK_PRODUCT = ?, VK_PRODUCT_STATUS_NT = ?," +
		"VK_PRODUCT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And VK_PRODUCT_SEQUENCE = ? AND ACTION_ID = ? ";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getStartVkProduct(),  
		vObject.getEndVkProduct(), vObject.getVkProductStatusNt(), vObject.getVkProductStatus(),  
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getVkProductSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationVarKeyProductVb vObject){
		String query = "Delete From ALLOCATION_VAR_KEY_PROD Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"VK_PRODUCT_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkProductSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationVarKeyProductVb vObject){
		String query = "Delete From ALLOCATION_VAR_KEY_PROD_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"VK_PRODUCT_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getVkProductSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationVarKeyProductVb vObject){
		String query = " Delete From ALLOCATION_VAR_KEY_PROD_PGN Where ACTION_ID = ? "; 
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationVarKeyProductVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " VK_PRODUCT_SEQUENCE:" + vObject.getVkProductSequence();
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
	protected String getAuditString(AllocationVarKeyProductVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getVkProductSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getProductAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getStartVkProduct() != null)
				strAudit.append(vObject.getStartVkProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getEndVkProduct() != null)
				strAudit.append(vObject.getEndVkProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getVkProductStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getVkProductStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationVarKeyProductVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationVarKeyProductVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					if(vObject.getVkProductStatus() == -1)
						vObject.setVkProductStatus(0);					
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setVkProductStatusNt(1);
						vObject.setInternalStatus(1);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationVarKeyProductVb>)collTemp).get(0).getMaker());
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
