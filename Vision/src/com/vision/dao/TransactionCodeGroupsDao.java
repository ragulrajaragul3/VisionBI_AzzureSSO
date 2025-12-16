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
import com.vision.vb.TransactionCodeGroupsVb;

public class TransactionCodeGroupsDao extends AbstractDao<TransactionCodeGroupsVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransactionCodeGroupsVb transactionCodeGroupsVb = new TransactionCodeGroupsVb();
				transactionCodeGroupsVb.setCountry(rs.getString("COUNTRY"));
				transactionCodeGroupsVb.setLeBook(rs.getString("LE_BOOK"));
				transactionCodeGroupsVb.setTransactionCodeGroup(rs.getString("TRANSACTION_CODE_GROUP"));
				transactionCodeGroupsVb.setTransCodeGroupDesc(rs.getString("TRANS_CODE_GROUP_DESC"));
				transactionCodeGroupsVb.setCurrency(rs.getString("CURRENCY"));
				transactionCodeGroupsVb.setFixedUnitCost(rs.getString("FIXED_UNIT_COST"));
				transactionCodeGroupsVb.setDynamicUnitCost(rs.getString("DYNAMIC_UNIT_COST"));
				transactionCodeGroupsVb.setCost1(rs.getString("COST_1"));
				transactionCodeGroupsVb.setCost2(rs.getString("COST_2"));
				transactionCodeGroupsVb.setTransCodeGroupStatusNt(rs.getInt("TRANS_CODE_GROUP_STATUS_NT"));
				transactionCodeGroupsVb.setTransCodeGroupStatus(rs.getInt("TRANS_CODE_GROUP_STATUS"));
				transactionCodeGroupsVb.setDbStatus(rs.getInt("TRANS_CODE_GROUP_STATUS"));
				transactionCodeGroupsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				transactionCodeGroupsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				transactionCodeGroupsVb.setMaker(rs.getLong("MAKER"));
				transactionCodeGroupsVb.setVerifier(rs.getLong("VERIFIER"));
				transactionCodeGroupsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				transactionCodeGroupsVb.setDateCreation(rs.getString("DATE_CREATION"));
				transactionCodeGroupsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return transactionCodeGroupsVb;
			}
		};
		return mapper;
	}
	
	public List<TransactionCodeGroupsVb> getQueryPopupResults(TransactionCodeGroupsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.TRANSACTION_CODE_GROUP, TAppr.TRANS_CODE_GROUP_DESC," +
				"TAppr.CURRENCY, TAppr.FIXED_UNIT_COST, TAppr.DYNAMIC_UNIT_COST," +
				"TAppr.COST_1, TAppr.COST_2, TAppr.TRANS_CODE_GROUP_STATUS_NT," +
				"TAppr.TRANS_CODE_GROUP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODE_GROUPS TAppr ");
			
			String strWhereNotExists = new String( " Not Exists (Select * From TRANSACTION_CODE_GROUPS_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.TRANSACTION_CODE_GROUP = TAppr.TRANSACTION_CODE_GROUP) ");

			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.TRANSACTION_CODE_GROUP, TPend.TRANS_CODE_GROUP_DESC," +
				"TPend.CURRENCY, TPend.FIXED_UNIT_COST, TPend.DYNAMIC_UNIT_COST," +
				"TPend.COST_1, TPend.COST_2, TPend.TRANS_CODE_GROUP_STATUS_NT," +
				"TPend.TRANS_CODE_GROUP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODE_GROUPS_PEND TPend ");
		try
		{
			
			
			//check if the column [TRANS_CODE_GROUP_STATUS] should be included in the query
			if (dObj.getTransCodeGroupStatus() != -1)
			{
				params.addElement(new Integer(dObj.getTransCodeGroupStatus()));
				CommonUtils.addToQuery("TAppr.TRANS_CODE_GROUP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANS_CODE_GROUP_STATUS = ?", strBufPending);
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

			//check if the column [TRANSACTION_CODE_GROUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionCodeGroup()))
			{
				params.addElement("%" + dObj.getTransactionCodeGroup() + "%");
				CommonUtils.addToQuery("TAppr.TRANSACTION_CODE_GROUP LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CODE_GROUP LIKE ?", strBufPending);
			}

			//check if the column [TRANS_CODE_GROUP_DESC] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransCodeGroupDesc()))
			{
				params.addElement("%" + dObj.getTransCodeGroupDesc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANS_CODE_GROUP_DESC) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANS_CODE_GROUP_DESC) LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP ";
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
	public List<TransactionCodeGroupsVb> getQueryResults(TransactionCodeGroupsVb dObj, int intStatus){

		List<TransactionCodeGroupsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.TRANSACTION_CODE_GROUP, TAppr.TRANS_CODE_GROUP_DESC," +
				"TAppr.CURRENCY,RTRIM(LTRIM(format(TAppr.FIXED_UNIT_COST,'N2'))) FIXED_UNIT_COST,RTRIM(LTRIM(format(TAppr.DYNAMIC_UNIT_COST,'N2'))) DYNAMIC_UNIT_COST," +
				"RTRIM(LTRIM(format(TAppr.COST_1,'N2'))) COST_1,RTRIM(LTRIM(format(TAppr.COST_2,'N2'))) COST_2,TAppr.TRANS_CODE_GROUP_STATUS_NT," +
				"TAppr.TRANS_CODE_GROUP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODE_GROUPS TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.TRANSACTION_CODE_GROUP = ?");
			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.TRANSACTION_CODE_GROUP, TPend.TRANS_CODE_GROUP_DESC," +
				"TPend.CURRENCY,RTRIM(LTRIM(format(TPend.FIXED_UNIT_COST,'N2'))) FIXED_UNIT_COST,RTRIM(LTRIM(format(TPend.DYNAMIC_UNIT_COST,'N2'))) DYNAMIC_UNIT_COST," +
				"RTRIM(LTRIM(format(TPend.COST_1,'N2'))) COST_1,RTRIM(LTRIM(format(TPend.COST_2,'N2'))) COST_2, TPend.TRANS_CODE_GROUP_STATUS_NT," +
				"TPend.TRANS_CODE_GROUP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODE_GROUPS_PEND TPend " + 
			"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.TRANSACTION_CODE_GROUP = ?");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCountry());//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());//[LE_BOOK]
			objParams[2] = new String(dObj.getTransactionCodeGroup());//[TRANSACTION_CODE_GROUP]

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
	protected List<TransactionCodeGroupsVb> selectApprovedRecord(TransactionCodeGroupsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<TransactionCodeGroupsVb> doSelectPendingRecord(TransactionCodeGroupsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(TransactionCodeGroupsVb records){return records.getTransCodeGroupStatus();}
	@Override
	protected void setStatus(TransactionCodeGroupsVb vObject,int status){vObject.setTransCodeGroupStatus(status);}
	@Override
	protected int doInsertionAppr(TransactionCodeGroupsVb vObject){
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));
		String query = "Insert Into TRANSACTION_CODE_GROUPS ( COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP, "+
			"TRANS_CODE_GROUP_DESC, CURRENCY, FIXED_UNIT_COST, DYNAMIC_UNIT_COST, COST_1, COST_2, "+
			"TRANS_CODE_GROUP_STATUS_NT, TRANS_CODE_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(), vObject.getTransCodeGroupDesc(),vObject.getCurrency(),
			vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(),
			vObject.getTransCodeGroupStatusNt(),vObject.getTransCodeGroupStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(TransactionCodeGroupsVb vObject){
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));		
		String query = "Insert Into TRANSACTION_CODE_GROUPS_PEND ( COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP, "+
			"TRANS_CODE_GROUP_DESC, CURRENCY, FIXED_UNIT_COST, DYNAMIC_UNIT_COST, COST_1, COST_2, "+
			"TRANS_CODE_GROUP_STATUS_NT, TRANS_CODE_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(), vObject.getTransCodeGroupDesc(),vObject.getCurrency(),
			vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(),
			vObject.getTransCodeGroupStatusNt(),vObject.getTransCodeGroupStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(TransactionCodeGroupsVb vObject){
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));		
		String query = "Insert Into TRANSACTION_CODE_GROUPS_PEND ( COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP, "+
			"TRANS_CODE_GROUP_DESC, CURRENCY, FIXED_UNIT_COST, DYNAMIC_UNIT_COST, COST_1, COST_2, "+
			"TRANS_CODE_GROUP_STATUS_NT, TRANS_CODE_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, "+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(), vObject.getTransCodeGroupDesc(),vObject.getCurrency(),
			vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(), vObject.getCost1(),vObject.getCost2(),
			vObject.getTransCodeGroupStatusNt(),vObject.getTransCodeGroupStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(TransactionCodeGroupsVb vObject){
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));		
		String query = "Update TRANSACTION_CODE_GROUPS "+
			"Set TRANS_CODE_GROUP_DESC = ?, CURRENCY = ?, FIXED_UNIT_COST = ?, DYNAMIC_UNIT_COST = ?, COST_1 = ?, COST_2 = ?, TRANS_CODE_GROUP_STATUS_NT = ?, "+
			"TRANS_CODE_GROUP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
			"Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ?";
		Object[] args = {vObject.getTransCodeGroupDesc(),vObject.getCurrency(), vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(),
			vObject.getCost1(),vObject.getCost2(), vObject.getTransCodeGroupStatusNt(),vObject.getTransCodeGroupStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(TransactionCodeGroupsVb vObject){
		vObject.setCost1(vObject.getCost1().replaceAll(",", ""));
		vObject.setCost2(vObject.getCost2().replaceAll(",", ""));
		vObject.setDynamicUnitCost(vObject.getDynamicUnitCost().replaceAll(",", ""));
		vObject.setFixedUnitCost(vObject.getFixedUnitCost().replaceAll(",", ""));		
		String query = "Update TRANSACTION_CODE_GROUPS_PEND "+
 			"Set TRANS_CODE_GROUP_DESC = ?, CURRENCY = ?, FIXED_UNIT_COST = ?, DYNAMIC_UNIT_COST = ?, COST_1 = ?, COST_2 = ?, TRANS_CODE_GROUP_STATUS_NT = ?, "+
 			"TRANS_CODE_GROUP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
 			"Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ?";
		Object[] args = {vObject.getTransCodeGroupDesc(),vObject.getCurrency(), vObject.getFixedUnitCost(),vObject.getDynamicUnitCost(),
				vObject.getCost1(),vObject.getCost2(), vObject.getTransCodeGroupStatusNt(),vObject.getTransCodeGroupStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
				vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(TransactionCodeGroupsVb vObject){
		String query = "Delete From TRANSACTION_CODE_GROUPS Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int deletePendingRecord(TransactionCodeGroupsVb vObject){
		String query = "Delete From TRANSACTION_CODE_GROUPS_PEND Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(TransactionCodeGroupsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",TRANSACTION_CODE_GROUP:" + vObject.getTransactionCodeGroup();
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
	protected String getAuditString(TransactionCodeGroupsVb vObject){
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

		if(vObject.getTransactionCodeGroup() != null)
			strAudit.append(vObject.getTransactionCodeGroup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getTransCodeGroupDesc() != null)
			strAudit.append(vObject.getTransCodeGroupDesc().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getCurrency() != null)
			strAudit.append(vObject.getCurrency().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getFixedUnitCost());
		strAudit.append("!|#");
		strAudit.append(vObject.getDynamicUnitCost());
		strAudit.append("!|#");
		strAudit.append(vObject.getCost1());
		strAudit.append("!|#");
		strAudit.append(vObject.getCost2());
		strAudit.append("!|#");
		strAudit.append(vObject.getTransCodeGroupStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getTransCodeGroupStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator()==-1)
			vObject.setRecordIndicator(0);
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
		serviceName = "TransactionCodeGrp";
		serviceDesc = CommonUtils.getResourceManger().getString("transactionCodeGroup");//"Transaction Code Group";
		tableName = "TRANSACTION_CODE_GROUPS";
		childTableName = "TRANSACTION_CODE_GROUPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}