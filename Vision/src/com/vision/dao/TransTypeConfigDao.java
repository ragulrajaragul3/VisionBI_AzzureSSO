package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.TransTypeConfigVb;

public class TransTypeConfigDao extends AbstractDao<TransTypeConfigVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransTypeConfigVb transTypeConfigVb = new TransTypeConfigVb();
				transTypeConfigVb.setCountry(rs.getString("COUNTRY"));
				transTypeConfigVb.setLeBook(rs.getString("LE_BOOK"));
				transTypeConfigVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				transTypeConfigVb.setProductCode(rs.getString("PRODUCT_CODE"));
				transTypeConfigVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				transTypeConfigVb.setTransactionTypeCode(rs.getString("TRANSACTION_TYPE_CODE"));
				transTypeConfigVb.setTransactionTypeDescription(rs.getString("TRANSACTION_TYPE_DESCRIPTION"));
				//transTypeConfigVb.setChargeId(rs.getString("CHARGE_ID")); 
				return transTypeConfigVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransTypeConfigVb transTypeConfigVb = new TransTypeConfigVb();
				transTypeConfigVb.setCountry(rs.getString("COUNTRY"));
				transTypeConfigVb.setLeBook(rs.getString("LE_BOOK"));
				transTypeConfigVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				transTypeConfigVb.setProductCode(rs.getString("PRODUCT_CODE"));
				transTypeConfigVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				transTypeConfigVb.setTransactionTypeCode(rs.getString("TRANSACTION_TYPE_CODE"));
				transTypeConfigVb.setTransactionTypeDescription(rs.getString("TRANSACTION_TYPE_DESCRIPTION"));
				transTypeConfigVb.setChargeId(rs.getString("CHARGE_ID"));
				transTypeConfigVb.setTransactionCode(rs.getString("TRANSACTION_CODE"));
				transTypeConfigVb.setIncomeCode(rs.getString("INCOME_CODE"));
				transTypeConfigVb.setTransTypeConfigStatusNt(rs.getInt("TRANS_TYPE_CONFIG_STATUS_NT"));
				transTypeConfigVb.setTransTypeConfigStatus(rs.getInt("TRANS_TYPE_CONFIG_STATUS"));
				transTypeConfigVb.setDbStatus(rs.getInt("TRANS_TYPE_CONFIG_STATUS"));
				transTypeConfigVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				transTypeConfigVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				transTypeConfigVb.setMaker(rs.getLong("MAKER"));
				transTypeConfigVb.setVerifier(rs.getLong("VERIFIER"));
				transTypeConfigVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				transTypeConfigVb.setDateCreation(rs.getString("DATE_CREATION"));
				transTypeConfigVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				transTypeConfigVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				transTypeConfigVb.setSourceId(rs.getString("SOURCE_ID"));
				transTypeConfigVb.setTransactionChannelAt(rs.getInt("TRANSACTION_CHANNEL_AT"));
				transTypeConfigVb.setTransactionChannel(rs.getString("TRANSACTION_CHANNEL"));
				return transTypeConfigVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb transTypeConfigVb = new AlphaSubTabVb();
				transTypeConfigVb.setAlphaSubTab(rs.getString("PRODUCT_LEVEL_01"));
				transTypeConfigVb.setDescription(rs.getString("PRODUCT_LEVEL_01")+" - "+rs.getString("PRODUCT_LEVEL_01_DESC"));
				return transTypeConfigVb;
			}
		};
		return mapper;
	}	
	public List<AlphaSubTabVb> getProductLevel1(){
		StringBuffer strQueryAppr = new StringBuffer("SELECT PRODUCT_LEVEL_01, "+
			"(SELECT PRODUCT_ATTR_SHORT_DESC FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTRIBUTE = PRODUCT_LEVEL_01 AND PRODUCT_ATTRIBUTE_LEVEL = 1 AND PRODUCT_ATTR_STATUS = 0 ) PRODUCT_LEVEL_01_DESC "
			+ "FROM PRODUCT_LEVEL_01 where PRODUCT_LEVEL_STATUS = 0 order by PRODUCT_LEVEL_01");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMapper1());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<TransTypeConfigVb> getQueryPopupResults(TransTypeConfigVb dObj){
		Vector<Object> params = new Vector<Object>();
		
		StringBuffer strBufApprove = new StringBuffer("Select distinct TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.TRANSACTION_TYPE_CODE, TAppr.TRANSACTION_TYPE_DESCRIPTION,"
				+ " TAppr.PRODUCT_ATTRIBUTE_LEVEL, TAppr.PRODUCT_CODE,  (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT)PRODUCT_CODE_DESC  " +
				" From TRANS_TYPE_CONFIG TAppr ");
		
		String strWhereNotExists = new String( "  Not Exists (Select 'X' From TRANS_TYPE_CONFIG_PEND TPend" +
				" Where TPend.LE_BOOK = TAppr.LE_BOOK And TPend.COUNTRY = TAppr.COUNTRY And TPend.PRODUCT_ATTRIBUTE_LEVEL = TAppr.PRODUCT_ATTRIBUTE_LEVEL "
				+ "And TPend.PRODUCT_CODE = TAppr.PRODUCT_CODE And TPend.TRANSACTION_TYPE_CODE = TAppr.TRANSACTION_TYPE_CODE And TPend.CHARGE_ID = TAppr.CHARGE_ID) ");
		
		StringBuffer strBufPending = new StringBuffer("Select distinct TPend.COUNTRY, TPend.LE_BOOK, TPend.TRANSACTION_TYPE_CODE, TPend.TRANSACTION_TYPE_DESCRIPTION,"
				+ " TPend.PRODUCT_ATTRIBUTE_LEVEL, TPend.PRODUCT_CODE,  (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT)PRODUCT_CODE_DESC" +
				" From TRANS_TYPE_CONFIG_PEND TPend ");
		try
		{
			
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getProductAttributeLevel()))
			{
				params.addElement(dObj.getProductAttributeLevel());
				CommonUtils.addToQuery("TAppr.PRODUCT_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductCode()))
			{
				params.addElement("%"+dObj.getProductCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionTypeCode()))
			{
				params.addElement("%"+dObj.getTransactionTypeCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_TYPE_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_TYPE_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionTypeDescription()))
			{
				params.addElement("%"+dObj.getTransactionTypeDescription().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_TYPE_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_TYPE_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getChargeId()))
			{
				params.addElement("%"+dObj.getChargeId().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.CHARGE_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CHARGE_ID) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionCode()))
			{
				params.addElement("%"+dObj.getTransactionCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIncomeCode()))
			{
				params.addElement("%"+dObj.getIncomeCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.INCOME_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INCOME_CODE) like ?", strBufPending);
			}
			if (dObj.getTransTypeConfigStatus() != -1)
			{
				params.addElement(new Integer(dObj.getTransTypeConfigStatus()));
				CommonUtils.addToQuery("TAppr.TRANS_TYPE_CONFIG_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANS_TYPE_CONFIG_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionChannel()) && !"-1".equalsIgnoreCase(dObj.getTransactionChannel()))
			{
				params.addElement(dObj.getTransactionChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CHANNEL = ?", strBufPending);
			}
			if (ValidationUtil.isValidId(dObj.getSourceId())  && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(new Integer(dObj.getSourceId()));
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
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
			String orderBy = " Order By COUNTRY, LE_BOOK, PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_CODE, TRANSACTION_TYPE_CODE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}

	public List<TransTypeConfigVb> getQueryResults(TransTypeConfigVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_ATTRIBUTE_LEVEL, TAppr.PRODUCT_CODE, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT)PRODUCT_CODE_DESC,"
			+ "TAppr.TRANSACTION_TYPE_CODE, TAppr.TRANSACTION_TYPE_DESCRIPTION, TAppr.CHARGE_ID, TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID, TAppr.TRANSACTION_CHANNEL_AT, TAppr.TRANSACTION_CHANNEL,"
			+ " TAppr.TRANSACTION_CODE, TAppr.INCOME_CODE, "
			+ "TAppr.TRANS_TYPE_CONFIG_STATUS_NT, TAppr.TRANS_TYPE_CONFIG_STATUS," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From TRANS_TYPE_CONFIG TAppr");

		String strWhereNotExists = new String( "  Not Exists (Select 'X' From TRANS_TYPE_CONFIG_PEND TPend" +
				" Where TPend.LE_BOOK = TAppr.LE_BOOK And TPend.COUNTRY = TAppr.COUNTRY And TPend.PRODUCT_ATTRIBUTE_LEVEL = TAppr.PRODUCT_ATTRIBUTE_LEVEL "
				+ "And TPend.PRODUCT_CODE = TAppr.PRODUCT_CODE And TPend.TRANSACTION_TYPE_CODE = TAppr.TRANSACTION_TYPE_CODE And TPend.CHARGE_ID = TAppr.CHARGE_ID) ");
		
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_ATTRIBUTE_LEVEL, TPend.PRODUCT_CODE,  (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT)PRODUCT_CODE_DESC,"
			+ "TPend.TRANSACTION_TYPE_CODE, TPend.TRANSACTION_TYPE_DESCRIPTION, TPend.CHARGE_ID, TPend.SOURCE_ID_NT, TPend.SOURCE_ID, TPend.TRANSACTION_CHANNEL_AT, TPend.TRANSACTION_CHANNEL,"
			+ " TPend.TRANSACTION_CODE, TPend.INCOME_CODE, "
			+ "TPend.TRANS_TYPE_CONFIG_STATUS_NT, TPend.TRANS_TYPE_CONFIG_STATUS," +
			"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From TRANS_TYPE_CONFIG_PEND TPend");

		try
		{
			
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getProductAttributeLevel()))
			{
				params.addElement(dObj.getProductAttributeLevel());
				CommonUtils.addToQuery("TAppr.PRODUCT_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductCode()))
			{
				params.addElement("%"+dObj.getProductCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionTypeCode()))
			{
				params.addElement("%"+dObj.getTransactionTypeCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_TYPE_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_TYPE_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionTypeDescription()))
			{
				params.addElement("%"+dObj.getTransactionTypeDescription().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_TYPE_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_TYPE_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getChargeId()))
			{
				params.addElement("%"+dObj.getChargeId().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.CHARGE_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CHARGE_ID) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionCode()))
			{
				params.addElement("%"+dObj.getTransactionCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIncomeCode()))
			{
				params.addElement("%"+dObj.getIncomeCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.INCOME_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INCOME_CODE) like ?", strBufPending);
			}
			if (dObj.getTransTypeConfigStatus() != -1)
			{
				params.addElement(new Integer(dObj.getTransTypeConfigStatus()));
				CommonUtils.addToQuery("TAppr.TRANS_TYPE_CONFIG_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANS_TYPE_CONFIG_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionChannel()) && !"-1".equalsIgnoreCase(dObj.getTransactionChannel()))
			{
				params.addElement(dObj.getTransactionChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CHANNEL = ?", strBufPending);
			}
			if (ValidationUtil.isValidId(dObj.getSourceId())  && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(new Integer(dObj.getSourceId()));
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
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
			String orderBy = " Order By COUNTRY, LE_BOOK, PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_CODE, TRANSACTION_TYPE_CODE, CHARGE_ID ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	
	public List<TransTypeConfigVb> getQueryResultsForReview(TransTypeConfigVb dObj, int intStatus){

		List<TransTypeConfigVb> collTemp = null;
		final int intKeyFieldsCount = 6;

		String strQueryAppr = new String("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_ATTRIBUTE_LEVEL, TAppr.PRODUCT_CODE,  (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT)PRODUCT_CODE_DESC,"
			+ "TAppr.TRANSACTION_TYPE_CODE, TAppr.TRANSACTION_TYPE_DESCRIPTION, TAppr.CHARGE_ID, TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID, TAppr.TRANSACTION_CHANNEL_AT, TAppr.TRANSACTION_CHANNEL,"
			+ " TAppr.TRANSACTION_CODE, TAppr.INCOME_CODE, "
			+ "TAppr.TRANS_TYPE_CONFIG_STATUS_NT, TAppr.TRANS_TYPE_CONFIG_STATUS," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From TRANS_TYPE_CONFIG TAppr Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_ATTRIBUTE_LEVEL = ? "
			+ "AND TAppr.PRODUCT_CODE = ? AND TAppr.TRANSACTION_TYPE_CODE = ? AND TAppr.CHARGE_ID = ?");

		String strQueryPend = new String("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_ATTRIBUTE_LEVEL, TPend.PRODUCT_CODE,  (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT)PRODUCT_CODE_DESC,"+
			"TPend.TRANSACTION_TYPE_CODE, TPend.TRANSACTION_TYPE_DESCRIPTION, TPend.CHARGE_ID, TPend.SOURCE_ID_NT, TPend.SOURCE_ID, TPend.TRANSACTION_CHANNEL_AT, TPend.TRANSACTION_CHANNEL,"
			+ "TPend.TRANSACTION_CODE, TPend.INCOME_CODE, "+
			"TPend.TRANS_TYPE_CONFIG_STATUS_NT, TPend.TRANS_TYPE_CONFIG_STATUS," +
			"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From TRANS_TYPE_CONFIG_PEND TPend Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.PRODUCT_ATTRIBUTE_LEVEL = ? "
			+ "AND TPend.PRODUCT_CODE = ? AND TPend.TRANSACTION_TYPE_CODE = ? AND TPend.CHARGE_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new String(dObj.getLeBook());
		objParams[2] = new String(dObj.getProductAttributeLevel());
		objParams[3] = new String(dObj.getProductCode());
		objParams[4] = new String(dObj.getTransactionTypeCode());
		objParams[5] = new String(dObj.getChargeId());

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<TransTypeConfigVb> selectApprovedRecord(TransTypeConfigVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<TransTypeConfigVb> doSelectPendingRecord(TransTypeConfigVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "TransTypeConfig";
		serviceDesc = CommonUtils.getResourceManger().getString("transTypeConfig");
		tableName = "TRANS_TYPE_CONFIG";
		childTableName = "TRANS_TYPE_CONFIG";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected int getStatus(TransTypeConfigVb records){return records.getTransTypeConfigStatus();}
	@Override
	protected void setStatus(TransTypeConfigVb vObject,int status){vObject.setTransTypeConfigStatus(status);}
	@Override
	protected int doInsertionAppr(TransTypeConfigVb vObject){
		String query = "Insert Into TRANS_TYPE_CONFIG ( COUNTRY, LE_BOOK, PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_CODE, TRANSACTION_TYPE_CODE, "+
			"TRANSACTION_TYPE_DESCRIPTION, CHARGE_ID, SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, TRANSACTION_CODE, INCOME_CODE, TRANS_TYPE_CONFIG_STATUS_NT, TRANS_TYPE_CONFIG_STATUS,"+
			" MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode()
				,vObject.getTransactionTypeDescription(), vObject.getChargeId(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getTransactionChannelAt(),
				vObject.getTransactionChannel() , vObject.getTransactionCode(), vObject.getIncomeCode(), vObject.getTransTypeConfigStatusNt(),
				vObject.getTransTypeConfigStatus(),vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(TransTypeConfigVb vObject){
		String query = "Insert Into TRANS_TYPE_CONFIG_PEND ( COUNTRY, LE_BOOK, PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_CODE, TRANSACTION_TYPE_CODE, "+
			"TRANSACTION_TYPE_DESCRIPTION, CHARGE_ID, SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, TRANSACTION_CODE, INCOME_CODE, TRANS_TYPE_CONFIG_STATUS_NT, TRANS_TYPE_CONFIG_STATUS,"+
			" MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode()
				,vObject.getTransactionTypeDescription(), vObject.getChargeId()
				,vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getTransactionChannelAt(),
				vObject.getTransactionChannel()
				, vObject.getTransactionCode(), vObject.getIncomeCode(), vObject.getTransTypeConfigStatusNt(),
				vObject.getTransTypeConfigStatus(),vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(TransTypeConfigVb vObject){
		String query = "Insert Into TRANS_TYPE_CONFIG_PEND ( COUNTRY, LE_BOOK, PRODUCT_ATTRIBUTE_LEVEL, PRODUCT_CODE, TRANSACTION_TYPE_CODE, "+
				"TRANSACTION_TYPE_DESCRIPTION, CHARGE_ID, SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, TRANSACTION_CODE, INCOME_CODE, TRANS_TYPE_CONFIG_STATUS_NT, TRANS_TYPE_CONFIG_STATUS,"+
				" MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, "+
				"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode()
				,vObject.getTransactionTypeDescription(), vObject.getChargeId(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getTransactionChannelAt(),
				vObject.getTransactionChannel(), vObject.getTransactionCode(), vObject.getIncomeCode(), vObject.getTransTypeConfigStatusNt(),
				vObject.getTransTypeConfigStatus(),vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(TransTypeConfigVb vObject){
		String query = "Update TRANS_TYPE_CONFIG Set TRANSACTION_TYPE_DESCRIPTION = ?, SOURCE_ID_NT = ? , SOURCE_ID = ?, TRANSACTION_CHANNEL_AT = ?, "
				+ "TRANSACTION_CHANNEL = ?, TRANSACTION_CODE = ?, INCOME_CODE = ?, TRANS_TYPE_CONFIG_STATUS_NT = ?, TRANS_TYPE_CONFIG_STATUS = ?, "+
			"MAKER = ?, VERIFIER = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_ATTRIBUTE_LEVEL = ? AND PRODUCT_CODE = ? AND TRANSACTION_TYPE_CODE = ? "
			+ "AND CHARGE_ID = ? ";
		Object[] args = { vObject.getTransactionTypeDescription(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getTransactionChannelAt(),
				vObject.getTransactionChannel(), vObject.getTransactionCode(), vObject.getIncomeCode(), vObject.getTransTypeConfigStatusNt(),
				vObject.getTransTypeConfigStatus(),vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode(),
				vObject.getChargeId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(TransTypeConfigVb vObject){
		String query = "Update TRANS_TYPE_CONFIG_PEND Set TRANSACTION_TYPE_DESCRIPTION = ?, SOURCE_ID_NT = ?, SOURCE_ID = ?, TRANSACTION_CHANNEL_AT = ?, TRANSACTION_CHANNEL = ?, TRANSACTION_CODE = ?, INCOME_CODE = ?, TRANS_TYPE_CONFIG_STATUS_NT = ?, TRANS_TYPE_CONFIG_STATUS = ?, "+
			"MAKER = ?, VERIFIER = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_ATTRIBUTE_LEVEL = ? AND PRODUCT_CODE = ? AND TRANSACTION_TYPE_CODE = ? AND CHARGE_ID = ? ";
		Object[] args = { vObject.getTransactionTypeDescription(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getTransactionChannelAt(),
				vObject.getTransactionChannel(), vObject.getTransactionCode(), vObject.getIncomeCode(), vObject.getTransTypeConfigStatusNt(),
				vObject.getTransTypeConfigStatus(),vObject.getMaker(),vObject.getVerifier(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode(),vObject.getChargeId()};
		return getJdbcTemplate().update(query,args);

	}
	@Override
	protected int doDeleteAppr(TransTypeConfigVb vObject){
		String query = "Delete From TRANS_TYPE_CONFIG Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_ATTRIBUTE_LEVEL = ? AND PRODUCT_CODE = ? AND TRANSACTION_TYPE_CODE = ? AND CHARGE_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode(),vObject.getChargeId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(TransTypeConfigVb vObject){
		String query = "Delete From TRANS_TYPE_CONFIG_PEND Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_ATTRIBUTE_LEVEL = ? AND PRODUCT_CODE = ? AND TRANSACTION_TYPE_CODE = ? AND CHARGE_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductAttributeLevel(),vObject.getProductCode(),vObject.getTransactionTypeCode(),vObject.getChargeId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(TransTypeConfigVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ", LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ", PRODUCT_ATTRIBUTE_LEVEL:" + vObject.getProductAttributeLevel();
			strErrMsg =  strErrMsg + ", PRODUCT_CODE:" + vObject.getProductCode();
			strErrMsg =  strErrMsg + ", TRANSACTION_TYPE_CODE:" + vObject.getTransactionTypeCode();
			strErrMsg =  strErrMsg + ", CHARGE_ID:" + vObject.getChargeId();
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
	protected String getAuditString(TransTypeConfigVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getProductAttributeLevel() != null)
				strAudit.append(vObject.getProductAttributeLevel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getProductCode() != null)
				strAudit.append(vObject.getProductCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getTransactionTypeCode() != null)
				strAudit.append(vObject.getTransactionTypeCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getTransactionTypeDescription() != null)
				strAudit.append(vObject.getTransactionTypeDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getChargeId() != null)
				strAudit.append(vObject.getChargeId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getSourceIdNt());
			strAudit.append("!|#");

			if(vObject.getSourceId() != null)
				strAudit.append(vObject.getSourceId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getTransactionChannelAt());
			strAudit.append("!|#");

			if(vObject.getTransactionChannel() != null)
				strAudit.append(vObject.getTransactionChannel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getTransactionCode() != null)
				strAudit.append(vObject.getTransactionCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getIncomeCode() != null)
				strAudit.append(vObject.getIncomeCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getTransTypeConfigStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getTransTypeConfigStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1){
			   vObject.setRecordIndicator(0);
			}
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
}