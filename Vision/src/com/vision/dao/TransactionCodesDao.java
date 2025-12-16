package com.vision.dao;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.TransactionCodesVb;

public class TransactionCodesDao extends AbstractDao<TransactionCodesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransactionCodesVb transactionCodesVb = new TransactionCodesVb();
				transactionCodesVb.setCountry(rs.getString("COUNTRY"));
				transactionCodesVb.setLeBook(rs.getString("LE_BOOK"));
				transactionCodesVb.setTransactionCode(rs.getString("TRANSACTION_CODE"));
				transactionCodesVb.setTransCodeDescription(rs.getString("TRANS_CODE_DESCRIPTION"));
				if(rs.getString("TRANSACTION_CODE_GROUP")!= null){
					transactionCodesVb.setTransactionCodeGroup((rs.getString("TRANSACTION_CODE_GROUP")));
				}else{
					transactionCodesVb.setTransactionCodeGroup("");
				}
				transactionCodesVb.setTransactionCodeGroupDesc(rs.getString("TRANS_CODE_GROUP_DESC"));
				transactionCodesVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				transactionCodesVb.setSourceId(rs.getString("SOURCE_ID"));
				transactionCodesVb.setTransactionChannelAt(rs.getInt("TRANSACTION_CHANNEL_AT"));
				transactionCodesVb.setTransactionChannel(rs.getString("TRANSACTION_CHANNEL"));
				transactionCodesVb.setIncludeCount(rs.getString("INCLUDE_COUNT"));
				transactionCodesVb.setCurrency(rs.getString("CURRENCY"));
				transactionCodesVb.setFixedUnitCost(rs.getString("FIXED_UNIT_COST"));
				transactionCodesVb.setDynamicUnitCost(rs.getString("DYNAMIC_UNIT_COST"));
				transactionCodesVb.setCost1(rs.getString("COST_1"));
				transactionCodesVb.setCost2(rs.getString("COST_2"));
				transactionCodesVb.setTcAttribute1At(rs.getInt("TC_ATTRIBUTE_1_AT"));
				transactionCodesVb.setTcAttribute1(rs.getString("TC_ATTRIBUTE_1"));
				transactionCodesVb.setTcAttribute2At(rs.getInt("TC_ATTRIBUTE_2_AT"));
				transactionCodesVb.setTcAttribute2(rs.getString("TC_ATTRIBUTE_2"));
				transactionCodesVb.setTcAttribute3At(rs.getInt("TC_ATTRIBUTE_3_AT"));
				transactionCodesVb.setTcAttribute3(rs.getString("TC_ATTRIBUTE_3"));
				transactionCodesVb.setTransCodeStatusNt(rs.getInt("TRANS_CODE_STATUS_NT"));
				transactionCodesVb.setTransCodeStatus(rs.getInt("TRANS_CODE_STATUS"));
				transactionCodesVb.setDbStatus(rs.getInt("TRANS_CODE_STATUS"));
				transactionCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				transactionCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				transactionCodesVb.setMaker(rs.getLong("MAKER"));
				transactionCodesVb.setVerifier(rs.getLong("VERIFIER"));
				transactionCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				transactionCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				transactionCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return transactionCodesVb;
			}
		};
		return mapper;
	}
	
	public List<TransactionCodesVb> getQueryPopupResults(TransactionCodesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID," +
				"TAppr.TRANSACTION_CODE, TAppr.TRANS_CODE_DESCRIPTION," +
				"TAppr.TRANSACTION_CODE_GROUP, (select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS TCG Where TCG.COUNTRY = TAppr.COUNTRY AND TCG.LE_BOOK = TAppr.LE_BOOK AND TCG.TRANSACTION_CODE_GROUP = TAppr.TRANSACTION_CODE_GROUP) as TRANS_CODE_GROUP_DESC," +
				"TAppr.TRANSACTION_CHANNEL_AT," +
				"TAppr.TRANSACTION_CHANNEL, TAppr.CURRENCY, TAppr.INCLUDE_COUNT," +
				"TAppr.FIXED_UNIT_COST, TAppr.DYNAMIC_UNIT_COST," +
				"TAppr.COST_1, TAppr.COST_2, TAppr.TC_ATTRIBUTE_1_AT," +
				"TAppr.TC_ATTRIBUTE_1, TAppr.TC_ATTRIBUTE_2_AT," +
				"TAppr.TC_ATTRIBUTE_2, TAppr.TC_ATTRIBUTE_3_AT," +
				"TAppr.TC_ATTRIBUTE_3, TAppr.TRANS_CODE_STATUS_NT," +
				"TAppr.TRANS_CODE_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODES TAppr  "); 
			
			String strWhereNotExists = new String( " Not Exists (Select 'X' From TRANSACTION_CODES_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.SOURCE_ID = TAppr.SOURCE_ID" +
				" And TPend.TRANSACTION_CODE = TAppr.TRANSACTION_CODE" +
				" And TPend.TRANSACTION_CHANNEL = TAppr.TRANSACTION_CHANNEL) ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.SOURCE_ID_NT, TPend.SOURCE_ID," +
				"TPend.TRANSACTION_CODE, TPend.TRANS_CODE_DESCRIPTION," +
				"TPend.TRANSACTION_CODE_GROUP, (select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS TCG Where TCG.COUNTRY = TPend.COUNTRY AND TCG.LE_BOOK = TPend.LE_BOOK AND TCG.TRANSACTION_CODE_GROUP = TPend.TRANSACTION_CODE_GROUP) as TRANS_CODE_GROUP_DESC," +
				"TPend.TRANSACTION_CHANNEL_AT," +
				"TPend.TRANSACTION_CHANNEL, TPend.CURRENCY, TPend.INCLUDE_COUNT," +
				"TPend.FIXED_UNIT_COST, TPend.DYNAMIC_UNIT_COST," +
				"TPend.COST_1, TPend.COST_2, TPend.TC_ATTRIBUTE_1_AT," +
				"TPend.TC_ATTRIBUTE_1, TPend.TC_ATTRIBUTE_2_AT," +
				"TPend.TC_ATTRIBUTE_2, TPend.TC_ATTRIBUTE_3_AT," +
				"TPend.TC_ATTRIBUTE_3, TPend.TRANS_CODE_STATUS_NT," +
				"TPend.TRANS_CODE_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODES_PEND TPend ");
		try
		{
			
			
			//check if the column [TRANS_CODE_STATUS] should be included in the query
			if (dObj.getTransCodeStatus() != -1)
			{
				params.addElement(new Integer(dObj.getTransCodeStatus()));
				CommonUtils.addToQuery("TAppr.TRANS_CODE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANS_CODE_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			//check if the column [TRANSACTION_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionCode()))
			{
				params.addElement(dObj.getTransactionCode());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CODE = ?", strBufPending);
			}
			//check if the column [SOURCE_ID] should be included in the query
			if (ValidationUtil.isValidId(dObj.getSourceId())  && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(new Integer(dObj.getSourceId()));
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
			}
			//check if the column [TRANSACTION_CODE_GROUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionCodeGroup()))
			{
				params.addElement("%" + dObj.getTransactionCodeGroup() + "%");
				CommonUtils.addToQuery("TAppr.TRANSACTION_CODE_GROUP LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CODE_GROUP LIKE ?", strBufPending);
			}

			//check if the column [TRANSACTION_CHANNEL] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionChannel()) && !"-1".equalsIgnoreCase(dObj.getTransactionChannel()))
			{
				params.addElement(dObj.getTransactionChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CHANNEL = ?", strBufPending);
			}
			//check if the column [TRANS_CODE_GROUP_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransCodeDescription()))
			{
				params.addElement("%" + dObj.getTransCodeDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANS_CODE_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANS_CODE_DESCRIPTION) LIKE ?", strBufPending);
			}

			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency() + "%");
				CommonUtils.addToQuery("TAppr.CURRENCY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY LIKE ?", strBufPending);
			}

			//check if the column [FIXED_UNIT_COST] should be included in the query
			if (ValidationUtil.isValid(dObj.getFixedUnitCost()))
			{
				params.addElement(new BigDecimal(dObj.getFixedUnitCost()).doubleValue() ==0 ? 0:new BigDecimal(dObj.getFixedUnitCost()));
				CommonUtils.addToQuery("TAppr.FIXED_UNIT_COST = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_UNIT_COST = ?", strBufPending);
			}

			//check if the column [DYNAMIC_UNIT_COST] should be included in the query
			if (ValidationUtil.isValid(dObj.getDynamicUnitCost()))
			{
				params.addElement(new BigDecimal(dObj.getDynamicUnitCost()).doubleValue() ==0 ? 0:new BigDecimal(dObj.getDynamicUnitCost()));
				CommonUtils.addToQuery("TAppr.DYNAMIC_UNIT_COST = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DYNAMIC_UNIT_COST = ?", strBufPending);
			}

			//check if the column [COST_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getCost1()))
			{
				params.addElement(new BigDecimal(dObj.getCost1()).doubleValue() ==0 ? 0:new BigDecimal(dObj.getCost1()));
				CommonUtils.addToQuery("TAppr.COST_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COST_1 = ?", strBufPending);
			}

			//check if the column [COST_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getCost2()))
			{
				params.addElement(new BigDecimal(dObj.getCost2()).doubleValue() ==0 ? 0:new BigDecimal(dObj.getCost2()));
				CommonUtils.addToQuery("TAppr.COST_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COST_2 = ?", strBufPending);
			}
			
			//check if the column [TC_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getTcAttribute1())  && !"-1".equalsIgnoreCase(dObj.getTcAttribute1()))
			{
				params.addElement(dObj.getTcAttribute1());
				CommonUtils.addToQuery("TAppr.TC_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TC_ATTRIBUTE_1 = ?", strBufPending);
			}

			//check if the column [TC_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getTcAttribute2()) && !"-1".equalsIgnoreCase(dObj.getTcAttribute2()))
			{
				params.addElement(dObj.getTcAttribute2());
				CommonUtils.addToQuery("TAppr.TC_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TC_ATTRIBUTE_2 = ?", strBufPending);
			}

			//check if the column [TC_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getTcAttribute3()) && !"-1".equalsIgnoreCase(dObj.getTcAttribute3()))
			{
				params.addElement(dObj.getTcAttribute3());
				CommonUtils.addToQuery("TAppr.TC_ATTRIBUTE_3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TC_ATTRIBUTE_3 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIncludeCount()) && !"-1".equalsIgnoreCase(dObj.getIncludeCount()))
			{
				params.addElement(dObj.getIncludeCount());
				CommonUtils.addToQuery("TAppr.INCLUDE_COUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INCLUDE_COUNT = ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, TRANSACTION_CODE, SOURCE_ID, TRANSACTION_CHANNEL ";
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
	public List<TransactionCodesVb> getQueryResults(TransactionCodesVb dObj, int intStatus){
		setServiceDefaults();
		List<TransactionCodesVb> collTemp = null;
		final int intKeyFieldsCount = 5;

		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID," +
				"TAppr.TRANSACTION_CODE, TAppr.TRANS_CODE_DESCRIPTION," +
				"TAppr.TRANSACTION_CODE_GROUP, (select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS TCG Where TCG.COUNTRY = TAppr.COUNTRY AND TCG.LE_BOOK = TAppr.LE_BOOK AND TCG.TRANSACTION_CODE_GROUP = TAppr.TRANSACTION_CODE_GROUP) as TRANS_CODE_GROUP_DESC ," +
				"TAppr.TRANSACTION_CHANNEL_AT," +
				"TAppr.TRANSACTION_CHANNEL, TAppr.CURRENCY, TAppr.INCLUDE_COUNT," +
				"RTRIM(LTRIM(format(TAppr.FIXED_UNIT_COST,'N2'))) FIXED_UNIT_COST,RTRIM(LTRIM(format(TAppr.DYNAMIC_UNIT_COST,'N2'))) DYNAMIC_UNIT_COST," +
				"RTRIM(LTRIM(format(TAppr.COST_1,'N2'))) COST_1,RTRIM(LTRIM(format(TAppr.COST_2,'N2'))) COST_2, TAppr.TC_ATTRIBUTE_1_AT," +
				"TAppr.TC_ATTRIBUTE_1, TAppr.TC_ATTRIBUTE_2_AT," +
				"TAppr.TC_ATTRIBUTE_2, TAppr.TC_ATTRIBUTE_3_AT," +
				"TAppr.TC_ATTRIBUTE_3, TAppr.TRANS_CODE_STATUS_NT," +
				"TAppr.TRANS_CODE_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODES TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.SOURCE_ID = ? AND TAppr.TRANSACTION_CODE = ? AND TAppr.TRANSACTION_CHANNEL = ? ");


			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.SOURCE_ID_NT, TPend.SOURCE_ID," +
				"TPend.TRANSACTION_CODE, TPend.TRANS_CODE_DESCRIPTION," +
				"TPend.TRANSACTION_CODE_GROUP, (select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS TCG Where TCG.COUNTRY = TPend.COUNTRY AND TCG.LE_BOOK = TPend.LE_BOOK AND TCG.TRANSACTION_CODE_GROUP = TPend.TRANSACTION_CODE_GROUP) as TRANS_CODE_GROUP_DESC ," +
				"TPend.TRANSACTION_CHANNEL_AT," +
				"TPend.TRANSACTION_CHANNEL, TPend.CURRENCY, TPend.INCLUDE_COUNT," +
				"RTRIM(LTRIM(format(TPend.FIXED_UNIT_COST,'N2'))) FIXED_UNIT_COST,RTRIM(LTRIM(format(TPend.DYNAMIC_UNIT_COST,'N2'))) DYNAMIC_UNIT_COST," +
				"RTRIM(LTRIM(format(TPend.COST_1,'N2'))) COST_1,RTRIM(LTRIM(format(TPend.COST_2,'N2'))) COST_2, TPend.TC_ATTRIBUTE_1_AT," +
				"TPend.TC_ATTRIBUTE_1, TPend.TC_ATTRIBUTE_2_AT," +
				"TPend.TC_ATTRIBUTE_2, TPend.TC_ATTRIBUTE_3_AT," +
				"TPend.TC_ATTRIBUTE_3, TPend.TRANS_CODE_STATUS_NT," +
				"TPend.TRANS_CODE_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODES_PEND TPend " + 
			"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.SOURCE_ID = ? AND TPend.TRANSACTION_CODE = ? AND TPend.TRANSACTION_CHANNEL = ? ");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCountry());//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());//[LE_BOOK]
			objParams[2] = new String(dObj.getSourceId());//[SOURCE_ID]
			objParams[3] = new String(dObj.getTransactionCode());//[TRANSACTION_CODE]
			objParams[4] = new String(dObj.getTransactionChannel());//[TRANSACTION_CHANNEL]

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
			logger.error("Error: getQueryResults Exception :   ");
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
	protected List<TransactionCodesVb> selectApprovedRecord(TransactionCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<TransactionCodesVb> doSelectPendingRecord(TransactionCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(TransactionCodesVb records){return records.getTransCodeStatus();}
	@Override
	protected void setStatus(TransactionCodesVb vObject,int status){vObject.setTransCodeStatus(status);}
	@Override
	protected int doInsertionAppr(TransactionCodesVb vObject){
		if(ValidationUtil.isValid(vObject.getFixedUnitCost())){
			vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getDynamicUnitCost())){
			vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost1())){
			vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost2())){
			vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		}
		String query = "Insert Into TRANSACTION_CODES ( COUNTRY, LE_BOOK, SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CODE,"+
			"TRANS_CODE_DESCRIPTION, TRANSACTION_CODE_GROUP, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL,"+
			"CURRENCY, INCLUDE_COUNT, FIXED_UNIT_COST, DYNAMIC_UNIT_COST, COST_1, COST_2, TC_ATTRIBUTE_1_AT,"+
			"TC_ATTRIBUTE_1, TC_ATTRIBUTE_2_AT, TC_ATTRIBUTE_2, TC_ATTRIBUTE_3_AT, TC_ATTRIBUTE_3,"+
			"TRANS_CODE_STATUS_NT, TRANS_CODE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER,"+
			"VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceIdNt(), vObject.getSourceId(), vObject.getTransactionCode(), 
			vObject.getTransCodeDescription(), vObject.getTransactionCodeGroup(),vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getCurrency(), vObject.getIncludeCount(),
			vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(),vObject.getTcAttribute1At(), vObject.getTcAttribute1(), 
			vObject.getTcAttribute2At(),vObject.getTcAttribute2(), vObject.getTcAttribute3At(), vObject.getTcAttribute3(), vObject.getTransCodeStatusNt(),vObject.getTransCodeStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(TransactionCodesVb vObject){
		if(ValidationUtil.isValid(vObject.getFixedUnitCost())){
			vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getDynamicUnitCost())){
			vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost1())){
			vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost2())){
			vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		}		
		String query = "Insert Into TRANSACTION_CODES_PEND ( COUNTRY, LE_BOOK, SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CODE,"+
			"TRANS_CODE_DESCRIPTION, TRANSACTION_CODE_GROUP, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL,"+
			"CURRENCY, INCLUDE_COUNT, FIXED_UNIT_COST, DYNAMIC_UNIT_COST, COST_1, COST_2, TC_ATTRIBUTE_1_AT,"+
			"TC_ATTRIBUTE_1, TC_ATTRIBUTE_2_AT, TC_ATTRIBUTE_2, TC_ATTRIBUTE_3_AT, TC_ATTRIBUTE_3,"+
			"TRANS_CODE_STATUS_NT, TRANS_CODE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER,"+
			"VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceIdNt(), vObject.getSourceId(), vObject.getTransactionCode(), 
			vObject.getTransCodeDescription(), vObject.getTransactionCodeGroup(),vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getCurrency(), vObject.getIncludeCount(),
			vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(), vObject.getTcAttribute1At(), vObject.getTcAttribute1(), 
			vObject.getTcAttribute2At(),vObject.getTcAttribute2(), vObject.getTcAttribute3At(),vObject.getTcAttribute3(), vObject.getTransCodeStatusNt(),vObject.getTransCodeStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(TransactionCodesVb vObject){
		if(ValidationUtil.isValid(vObject.getFixedUnitCost())){
			vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getDynamicUnitCost())){
			vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost1())){
			vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost2())){
			vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		}
		String query = "Insert Into TRANSACTION_CODES_PEND ( COUNTRY, LE_BOOK, SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CODE,"+
			"TRANS_CODE_DESCRIPTION, TRANSACTION_CODE_GROUP, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL,"+
			"CURRENCY, INCLUDE_COUNT, FIXED_UNIT_COST, DYNAMIC_UNIT_COST, COST_1, COST_2, TC_ATTRIBUTE_1_AT,"+
			"TC_ATTRIBUTE_1, TC_ATTRIBUTE_2_AT, TC_ATTRIBUTE_2, TC_ATTRIBUTE_3_AT, TC_ATTRIBUTE_3,"+
			"TRANS_CODE_STATUS_NT, TRANS_CODE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER,"+
			"VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceIdNt(), vObject.getSourceId(), vObject.getTransactionCode(), 
				vObject.getTransCodeDescription(), vObject.getTransactionCodeGroup(),vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getCurrency(), vObject.getIncludeCount(),
				vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(), vObject.getTcAttribute1At(), vObject.getTcAttribute1(), 
				vObject.getTcAttribute2At(),vObject.getTcAttribute2(), vObject.getTcAttribute3At(), vObject.getTcAttribute3(), vObject.getTransCodeStatusNt(),vObject.getTransCodeStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(TransactionCodesVb vObject){
		if(ValidationUtil.isValid(vObject.getFixedUnitCost())){
			vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getDynamicUnitCost())){
			vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost1())){
			vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost2())){
			vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		}
		String query = "Update TRANSACTION_CODES Set TRANS_CODE_DESCRIPTION = ?, TRANSACTION_CODE_GROUP = ?, CURRENCY = ?, INCLUDE_COUNT = ?, "+
			"FIXED_UNIT_COST = ?, DYNAMIC_UNIT_COST = ?, COST_1 = ?, COST_2 = ?, TC_ATTRIBUTE_1 = ?, TC_ATTRIBUTE_2 = ?, TC_ATTRIBUTE_3 = ?, TRANS_CODE_STATUS = ?, "+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND SOURCE_ID = ? AND TRANSACTION_CODE = ? AND TRANSACTION_CHANNEL = ?";
		Object[] args = {vObject.getTransCodeDescription(), vObject.getTransactionCodeGroup(),vObject.getCurrency(), vObject.getIncludeCount(),
			vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(), vObject.getTcAttribute1(), 
			vObject.getTcAttribute2(), vObject.getTcAttribute3(),vObject.getTransCodeStatus(), 
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(), vObject.getTransactionCode(), vObject.getTransactionChannel()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(TransactionCodesVb vObject){
		if(ValidationUtil.isValid(vObject.getFixedUnitCost())){
			vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getDynamicUnitCost())){
			vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost1())){
			vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCost2())){
			vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		}		
		String query = "Update TRANSACTION_CODES_PEND Set TRANS_CODE_DESCRIPTION = ?, TRANSACTION_CODE_GROUP = ?, CURRENCY = ?, INCLUDE_COUNT = ?, "+
		"FIXED_UNIT_COST = ?, DYNAMIC_UNIT_COST = ?, COST_1 = ?, COST_2 = ?, TC_ATTRIBUTE_1 = ?, TC_ATTRIBUTE_2 = ?, TC_ATTRIBUTE_3 = ?, TRANS_CODE_STATUS = ?, "+
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND SOURCE_ID = ? AND TRANSACTION_CODE = ? AND TRANSACTION_CHANNEL = ?";
	Object[] args = {vObject.getTransCodeDescription(), vObject.getTransactionCodeGroup(),vObject.getCurrency(), vObject.getIncludeCount(),
		vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(), vObject.getTcAttribute1(), 
		vObject.getTcAttribute2(), vObject.getTcAttribute3(),vObject.getTransCodeStatus(), 
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(), vObject.getTransactionCode(), vObject.getTransactionChannel()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(TransactionCodesVb vObject){
		String query = "Delete From TRANSACTION_CODES Where COUNTRY = ? AND LE_BOOK = ? AND SOURCE_ID = ? AND TRANSACTION_CODE = ? AND TRANSACTION_CHANNEL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(),vObject.getTransactionCode(),vObject.getTransactionChannel()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int deletePendingRecord(TransactionCodesVb vObject){
		String query = "Delete From TRANSACTION_CODES_PEND Where COUNTRY = ? AND LE_BOOK = ? AND SOURCE_ID = ? AND TRANSACTION_CODE = ? AND TRANSACTION_CHANNEL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(),vObject.getTransactionCode(),vObject.getTransactionChannel()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(TransactionCodesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",TRANSACTION_CODE:" + vObject.getTransactionCode();
			strErrMsg =  strErrMsg + ",SOURCE_ID:" + vObject.getSourceId();
			strErrMsg =  strErrMsg + ",TRANSACTION_CHANNEL:" + vObject.getTransactionChannel();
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
	protected String getAuditString(TransactionCodesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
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

		strAudit.append(vObject.getSourceIdNt());
		strAudit.append("!|#");

		if(vObject.getSourceId() != null)
			strAudit.append(vObject.getSourceId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getTransactionCode() != null)
			strAudit.append(vObject.getTransactionCode().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getTransCodeDescription() != null)
			strAudit.append(vObject.getTransCodeDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getTransactionCodeGroup() != null)
			strAudit.append(vObject.getTransactionCodeGroup().trim());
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
		
		if(vObject.getCurrency() != null)
			strAudit.append(vObject.getCurrency().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getIncludeCount() != null)
			strAudit.append(vObject.getIncludeCount().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getFixedUnitCost() != null)
			strAudit.append(vObject.getFixedUnitCost().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDynamicUnitCost() != null)
			strAudit.append(vObject.getDynamicUnitCost().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getCost1() != null)
			strAudit.append(vObject.getCost1().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getCost2() != null)
			strAudit.append(vObject.getCost2().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
	
		strAudit.append(vObject.getTcAttribute1At());
		strAudit.append("!|#");

		if(vObject.getTcAttribute1() != null)
			strAudit.append(vObject.getTcAttribute1().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
	
		strAudit.append(vObject.getTcAttribute2At());
		strAudit.append("!|#");

		if(vObject.getTcAttribute2() != null)
			strAudit.append(vObject.getTcAttribute2().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
	
		strAudit.append(vObject.getTcAttribute3At());
		strAudit.append("!|#");

		if(vObject.getTcAttribute3() != null)
			strAudit.append(vObject.getTcAttribute3().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getTransCodeStatusNt());
		strAudit.append("!|#");

		strAudit.append(vObject.getTransCodeStatus());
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
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "TransactionCode";
		serviceDesc = CommonUtils.getResourceManger().getString("TransactionCode");//"Transaction Code";
		tableName = "TRANSACTION_CODES";
		childTableName = "TRANSACTION_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}