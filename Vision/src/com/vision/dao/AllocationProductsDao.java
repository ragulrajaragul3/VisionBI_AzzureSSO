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
import com.vision.vb.AllocationProdcutsVb;

public class AllocationProductsDao extends AbstractDao<AllocationProdcutsVb> {

	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationProdcutsVb allocationProductsVb = new AllocationProdcutsVb();
				allocationProductsVb.setYear(rs.getString("YEAR"));
				allocationProductsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationProductsVb.setProductSequence(rs.getString("PRODUCT_SEQUENCE"));
				allocationProductsVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				allocationProductsVb.setStartProduct(rs.getString("START_PRODUCT"));
				allocationProductsVb.setEndProduct(rs.getString("END_PRODUCT"));
				allocationProductsVb.setAllocationProductStatusNt(rs.getInt("ALLOCATION_STATUS_NT"));
				allocationProductsVb.setAllocationProductStatus(rs.getInt("ALLOCATION_STATUS"));
				allocationProductsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationProductsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationProductsVb.setMaker(rs.getInt("MAKER"));
				allocationProductsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationProductsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationProductsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationProductsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationProductsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPgn(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationProdcutsVb allocationProductsVb = new AllocationProdcutsVb();
				allocationProductsVb.setYear(rs.getString("YEAR"));
				allocationProductsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationProductsVb.setProductSequence(rs.getString("PRODUCT_SEQUENCE"));
				allocationProductsVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				allocationProductsVb.setStartProduct(rs.getString("START_PRODUCT"));
				allocationProductsVb.setEndProduct(rs.getString("END_PRODUCT"));
				allocationProductsVb.setAllocationProductStatusNt(rs.getInt("ALLOCATION_STATUS_NT"));
				allocationProductsVb.setAllocationProductStatus(rs.getInt("ALLOCATION_STATUS"));
				allocationProductsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationProductsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationProductsVb.setMaker(rs.getInt("MAKER"));
				allocationProductsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationProductsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationProductsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationProductsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationProductsVb;
			}
		};
		return mapper;
	}
	public List<AllocationProdcutsVb> getQueryPopupResults(AllocationProdcutsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.PRODUCT_SEQUENCE," +
				"TAppr.PRODUCT_ATTRIBUTE_LEVEL, TAppr.START_PRODUCT," +
				"TAppr.END_PRODUCT, TAppr.ALLOCATION_STATUS_NT," +
				"TAppr.ALLOCATION_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_PRODUCTS TAppr ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.PRODUCT_SEQUENCE," +
				"TPend.PRODUCT_ATTRIBUTE_LEVEL, TPend.START_PRODUCT," +
				"TPend.END_PRODUCT, TPend.ALLOCATION_STATUS_NT," +
				"TPend.ALLOCATION_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_PRODUCTS_PEND TPend ");		
		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_PRODUCTS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE " + 
			"And TAppr.PRODUCT_SEQUENCE = TPend.PRODUCT_SEQUENCE)");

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

		String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getMapper());
	}	
	public List<AllocationProdcutsVb> getQueryResults(AllocationProdcutsVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.ALLOCATION_SEQUENCE, TAppr.PRODUCT_SEQUENCE," +
				"TAppr.PRODUCT_ATTRIBUTE_LEVEL, TAppr.START_PRODUCT," +
				"TAppr.END_PRODUCT, TAppr.ALLOCATION_STATUS_NT," +
				"TAppr.ALLOCATION_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_PRODUCTS TAppr   ");
			String strWhereNotExists = new String( "Not Exists (Select 'X' From ALLOCATION_PRODUCTS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR" +
				" And TPend.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
				" And TPend.PRODUCT_SEQUENCE = TAppr.PRODUCT_SEQUENCE) ");
			
			String strWhereNotExistsInPgn = new String( "Not Exists (Select 'X' From ALLOCATION_PRODUCTS_PGN TPgn" +
					" Where TPgn.YEAR = TAppr.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TAppr.ALLOCATION_SEQUENCE" +
					" And TPgn.PRODUCT_SEQUENCE = TAppr.PRODUCT_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.ALLOCATION_SEQUENCE, TPend.PRODUCT_SEQUENCE," +
				"TPend.PRODUCT_ATTRIBUTE_LEVEL, TPend.START_PRODUCT," +
				"TPend.END_PRODUCT, TPend.ALLOCATION_STATUS_NT," +
				"TPend.ALLOCATION_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ALLOCATION_PRODUCTS_PEND TPend where Not Exists (Select 'X' From ALLOCATION_PRODUCTS_PGN TPgn" +
					" Where TPgn.YEAR = TPend.YEAR" +
					" And TPgn.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE" +
					" And TPgn.PRODUCT_SEQUENCE = TPend.PRODUCT_SEQUENCE AND TPgn.ACTION_ID = '"+dObj.getActionId()+"') ");
			
			StringBuffer strBufPgn = new StringBuffer("Select TPgn.YEAR," +
					"TPgn.ALLOCATION_SEQUENCE, TPgn.PRODUCT_SEQUENCE," +
					"TPgn.PRODUCT_ATTRIBUTE_LEVEL, TPgn.START_PRODUCT," +
					"TPgn.END_PRODUCT, TPgn.ALLOCATION_STATUS_NT," +
					"TPgn.ALLOCATION_STATUS, TPgn.RECORD_INDICATOR_NT," +
					"TPgn.RECORD_INDICATOR, TPgn.MAKER, TPgn.VERIFIER," +
					"TPgn.INTERNAL_STATUS, Format(TPgn.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
					"Format(TPgn.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
					" From ALLOCATION_PRODUCTS_PGN TPgn ");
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
			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE";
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

	public List<AllocationProdcutsVb> getQueryResultsForReview(AllocationProdcutsVb dObj, int intStatus){

		List<AllocationProdcutsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.PRODUCT_SEQUENCE,TAppr.PRODUCT_ATTRIBUTE_LEVEL,TAppr.START_PRODUCT,TAppr.END_PRODUCT, " + 
			"TAppr.ALLOCATION_STATUS_NT,TAppr.ALLOCATION_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_PRODUCTS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ?  And TAppr.PRODUCT_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.PRODUCT_SEQUENCE,TPend.PRODUCT_ATTRIBUTE_LEVEL,TPend.START_PRODUCT,TPend.END_PRODUCT, " + 
			"TPend.ALLOCATION_STATUS_NT,TPend.ALLOCATION_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_PRODUCTS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.PRODUCT_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = new Integer(dObj.getProductSequence());	//[PRODUCT_SEQUENCE]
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
	public List<AllocationProdcutsVb> selectPendingRecordByPatent(AllocationProdcutsVb dObj){

		List<AllocationProdcutsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.PRODUCT_SEQUENCE,TPend.PRODUCT_ATTRIBUTE_LEVEL,TPend.START_PRODUCT,TPend.END_PRODUCT, " + 
			"TPend.ALLOCATION_STATUS_NT,TPend.ALLOCATION_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_PRODUCTS_PEND TPend " + 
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
	public List<AllocationProdcutsVb> getPgnQueryResults(AllocationProdcutsVb dObj){

		List<AllocationProdcutsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_PRODUCT,"+
		"END_PRODUCT, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_PRODUCTS_PGN "+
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
	public List<AllocationProdcutsVb> getPgnQueryResults(AllocationProdcutsVb dObj, int intStatus){

		List<AllocationProdcutsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select ACTION_ID, YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_PRODUCT,"+
		"END_PRODUCT, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
		"MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss')DATE_LAST_MODIFIED,"+
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
		"From ALLOCATION_PRODUCTS_PGN "+
		"Where YEAR = ? AND ALLOCATION_SEQUENCE = ? AND ACTION_ID = ? AND PRODUCT_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());
		objParams[1] = new Long(dObj.getAllocationSequence());
		objParams[2] = dObj.getActionId();
		objParams[3] = new Integer(dObj.getProductSequence());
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
	@Override
	protected List<AllocationProdcutsVb> selectApprovedRecord(AllocationProdcutsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationProdcutsVb> doSelectPendingRecord(AllocationProdcutsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationProducts";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationProducts");
		tableName = "ALLOCATION_PRODUCTS";
		childTableName = "ALLOCATION_PRODUCTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationProdcutsVb records){return records.getAllocationProductStatus();}

	@Override
	protected void setStatus(AllocationProdcutsVb vObject,int status){vObject.setAllocationProductStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationProdcutsVb vObject){
		String query = "Insert Into ALLOCATION_PRODUCTS( " + 
		"YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_PRODUCT, " + 
			" END_PRODUCT, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getProductSequence(),
			 vObject.getProductAttributeLevel(), vObject.getStartProduct(), vObject.getEndProduct(),
			 vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationProdcutsVb vObject){
		String query = "Insert Into ALLOCATION_PRODUCTS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_PRODUCT, " + 
			" END_PRODUCT, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getProductSequence(),
			 vObject.getProductAttributeLevel(), vObject.getStartProduct(), vObject.getEndProduct(),
			 vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionPgn(AllocationProdcutsVb vObject){
		vObject.setInternalStatus(0);
		String query = "Insert Into ALLOCATION_PRODUCTS_PGN( " + 
		"ACTION_ID,YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_PRODUCT, " + 
			" END_PRODUCT, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getYear(), vObject.getAllocationSequence(), vObject.getProductSequence(),
			 vObject.getProductAttributeLevel(), vObject.getStartProduct(), vObject.getEndProduct(),
			 vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), 
			 vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AllocationProdcutsVb vObject){
		String query = "Insert Into ALLOCATION_PRODUCTS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, PRODUCT_SEQUENCE, PRODUCT_ATTRIBUTE_LEVEL, START_PRODUCT, " + 
			" END_PRODUCT, ALLOCATION_STATUS_NT, ALLOCATION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getProductSequence(), 
			 vObject.getProductAttributeLevel(), vObject.getStartProduct(), vObject.getEndProduct(), 
			 vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectPendingRecordByPatent(AllocationControlsVb vObject){
		String query = 	"Select count(1) "+
		"From ALLOCATION_PRODUCTS_PEND "+
		"Where YEAR = ? AND ALLOCATION_SEQUENCE = ? AND MAKER != ? ";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getMaker()};

		return getJdbcTemplate().queryForInt(query,args);
	}
	@Override
	protected int doUpdateAppr(AllocationProdcutsVb vObject){
		String query = "Update ALLOCATION_PRODUCTS Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ?, START_PRODUCT = ?, END_PRODUCT = ?, ALLOCATION_STATUS_NT = ?, " + 
		" ALLOCATION_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And PRODUCT_SEQUENCE = ? ";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getStartProduct(),
		 vObject.getEndProduct(), vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getProductSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationProdcutsVb vObject){
		String query = "Update ALLOCATION_PRODUCTS_PEND Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ?, START_PRODUCT = ?, END_PRODUCT = ?, ALLOCATION_STATUS_NT = ?," +
		"ALLOCATION_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And PRODUCT_SEQUENCE = ? ";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getStartProduct(), 
		 vObject.getEndProduct(), vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(),  
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getProductSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int doUpdatePgn(AllocationProdcutsVb vObject){
		vObject.setInternalStatus(0);
		String query = "Update ALLOCATION_PRODUCTS_PGN Set " + 
		"PRODUCT_ATTRIBUTE_LEVEL = ?, START_PRODUCT = ?, END_PRODUCT = ?, ALLOCATION_STATUS_NT = ?," +
		"ALLOCATION_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? " +
		" And PRODUCT_SEQUENCE = ? And ACTION_ID = ? ";

		Object args[] = {vObject.getProductAttributeLevel(), vObject.getStartProduct(), 
		 vObject.getEndProduct(), vObject.getAllocationProductStatusNt(), vObject.getAllocationProductStatus(),  
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence(), 
		vObject.getProductSequence(),vObject.getActionId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AllocationProdcutsVb vObject){
		String query = "Delete From ALLOCATION_PRODUCTS Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"PRODUCT_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getProductSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationProdcutsVb vObject){
		String query = "Delete From ALLOCATION_PRODUCTS_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? AND " + 
		"PRODUCT_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getProductSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deletePgnRecord(AllocationProdcutsVb vObject){
		String query = " Delete From ALLOCATION_LINES_PGN Where ACTION_ID = ? "; 
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationProdcutsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
			strErrMsg =  strErrMsg + " PRODUCT_SEQUENCE:" + vObject.getProductSequence();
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
	protected String getAuditString(AllocationProdcutsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getProductSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getProductAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getStartProduct() != null)
				strAudit.append(vObject.getStartProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getEndProduct() != null)
				strAudit.append(vObject.getEndProduct().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAllocationProductStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationProductStatus());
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
	public ExceptionCode insertPgnRecordsForUser(List<AllocationProdcutsVb> listOucs, String actionId) {
		Collection collTemp = null;
		Collection colltemp1 = null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Add";
		setServiceDefaults();
		try
		{	
			for(AllocationProdcutsVb vObject: listOucs)
			{ 
				if(vObject.isRecordModified() || vObject.isNewRecord()){
					vObject.setActionId(actionId);
					collTemp = getPgnQueryResults(vObject, retVal);
					colltemp1 = getQueryResultsForReview(vObject, 0);
					if(collTemp.isEmpty() && colltemp1.isEmpty()){
						vObject.setMaker(intCurrentUserId);
						vObject.setRecordIndicatorNt(7);
						vObject.setAllocationProductStatusNt(1);
						vObject.setInternalStatus(1);
						if(vObject.getAllocationProductStatus() == -1)
							vObject.setAllocationProductStatus(0);
						retVal = doInsertionPgn(vObject);
					}else if(collTemp.isEmpty() && colltemp1.size()>0){
						vObject.setMaker(intCurrentUserId);
						vObject.setInternalStatus(2);
						retVal = doInsertionPgn(vObject);						
					}else{
						vObject.setInternalStatus(2);
						vObject.setMaker(((ArrayList<AllocationProdcutsVb>)collTemp).get(0).getMaker());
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
