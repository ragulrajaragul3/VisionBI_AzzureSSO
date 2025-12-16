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
import com.vision.vb.TransactionIdMappingsVb;

public class TransactionIdMappingsDao extends AbstractDao<TransactionIdMappingsVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransactionIdMappingsVb transIdMappingsVb = new TransactionIdMappingsVb();
				transIdMappingsVb.setSourceSystemAt(rs.getInt("SOURCE_SYSTEM_AT"));
				
				if(rs.getString("SOURCE_SYSTEM")!= null){
					transIdMappingsVb.setSourceSystem((rs.getString("SOURCE_SYSTEM")));
				}else{
					transIdMappingsVb.setSourceSystem("");
				}
				transIdMappingsVb.setCountry(rs.getString("COUNTRY"));
				transIdMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				transIdMappingsVb.setTransactionChannelAt(rs.getInt("TRANSACTION_CHANNEL_AT"));
			
				if(rs.getString("TRANSACTION_CHANNEL")!= null){
					transIdMappingsVb.setTransactionChannel((rs.getString("TRANSACTION_CHANNEL")));
				}else{
					transIdMappingsVb.setTransactionChannel("");
				}
				transIdMappingsVb.setProcessSequence(rs.getString("PROCESS_SEQUENCE"));
				if(rs.getString("FETCH_CRITERIA_1")!= null){
					transIdMappingsVb.setFetchCriteria1((rs.getString("FETCH_CRITERIA_1")));
				}else{
					transIdMappingsVb.setFetchCriteria1("");
				}
				if(rs.getString("FETCH_CRITERIA_2")!= null){
					transIdMappingsVb.setFetchCriteria2((rs.getString("FETCH_CRITERIA_2")));
				}else{
					transIdMappingsVb.setFetchCriteria2("");
				}
				if(rs.getString("FETCH_CRITERIA_3")!= null){
					transIdMappingsVb.setFetchCriteria3((rs.getString("FETCH_CRITERIA_3")));
				}else{
					transIdMappingsVb.setFetchCriteria3("");
				}
				if(rs.getString("FETCH_CRITERIA_4")!= null){
					transIdMappingsVb.setFetchCriteria4((rs.getString("FETCH_CRITERIA_4")));
				}else{
					transIdMappingsVb.setFetchCriteria4("");
				}
				transIdMappingsVb.setTransactionCode(rs.getString("TRANSACTION_CODE"));
				transIdMappingsVb.setTransIdMapStatusNt(rs.getInt("TRANS_ID_MAP_STATUS_NT"));
				transIdMappingsVb.setTransIdMapStatus(rs.getInt("TRANS_ID_MAP_STATUS"));
				transIdMappingsVb.setDbStatus(rs.getInt("TRANS_ID_MAP_STATUS"));
				transIdMappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				transIdMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				transIdMappingsVb.setMaker(rs.getLong("MAKER"));
				transIdMappingsVb.setVerifier(rs.getLong("VERIFIER"));
				transIdMappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				transIdMappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				transIdMappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return transIdMappingsVb;
			}
		};
		return mapper;
	}
	private RowMapper getQueryMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransactionIdMappingsVb transIdMappingsVb = new TransactionIdMappingsVb();
				transIdMappingsVb.setSourceSystem(rs.getString("SOURCE_SYSTEM"));
				transIdMappingsVb.setCountry(rs.getString("COUNTRY"));
				transIdMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				transIdMappingsVb.setProcessSequence(rs.getString("PROCESS_SEQUENCE"));
				transIdMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				transIdMappingsVb.setMaker(rs.getLong("MAKER"));
				return transIdMappingsVb;
			}
		};
		return mapper;
	}
	public List<TransactionIdMappingsVb> getQueryPopupResults(TransactionIdMappingsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.SOURCE_SYSTEM, TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PROCESS_SEQUENCE, " +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER " +
				"From TRANS_ID_MAPPINGS TAppr  "); 
		String strWhereNotExists = new String(" Not Exists (Select 'X' From TRANS_ID_MAPPINGS_PEND TPend" +
				" Where TPend.SOURCE_SYSTEM = TAppr.SOURCE_SYSTEM" +
				" And TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.PROCESS_SEQUENCE = TAppr.PROCESS_SEQUENCE) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.SOURCE_SYSTEM, TPend.COUNTRY, TPend.LE_BOOK, TPend.PROCESS_SEQUENCE, " +
				"TPend.RECORD_INDICATOR, TPend.MAKER " +
				"From TRANS_ID_MAPPINGS_PEND TPend ");
		try
		{
			
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getTransIdMapStatus() != -1){
				params.addElement(new Integer(dObj.getTransIdMapStatus()));
				CommonUtils.addToQuery("TAppr.TRANS_ID_MAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANS_ID_MAP_STATUS = ?", strBufPending);
			}
			//check if the column [SOURCE_SYSTEM] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceSystem()) && !"-1".equalsIgnoreCase(dObj.getSourceSystem()))
			{
				params.addElement(dObj.getSourceSystem());
				CommonUtils.addToQuery("TAppr.SOURCE_SYSTEM = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_SYSTEM = ?", strBufPending);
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

			//check if the column [PROCESS_SEQUENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getProcessSequence()))
			{
				params.addElement(dObj.getProcessSequence());
				CommonUtils.addToQuery("TAppr.PROCESS_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROCESS_SEQUENCE = ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getFetchCriteria1()))
			{
				params.addElement("%" + dObj.getFetchCriteria1() + "%");
				CommonUtils.addToQuery("TAppr.FETCH_CRITERIA_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FETCH_CRITERIA_1 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFetchCriteria2()))
			{
				params.addElement("%" + dObj.getFetchCriteria2() + "%");
				CommonUtils.addToQuery("TAppr.FETCH_CRITERIA_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FETCH_CRITERIA_2 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFetchCriteria3()))
			{
				params.addElement("%" + dObj.getFetchCriteria3() + "%");
				CommonUtils.addToQuery("TAppr.FETCH_CRITERIA_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FETCH_CRITERIA_3 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFetchCriteria4()))
			{
				params.addElement("%" + dObj.getFetchCriteria4() + "%");
				CommonUtils.addToQuery("TAppr.FETCH_CRITERIA_4 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FETCH_CRITERIA_4 LIKE ?", strBufPending);
			}

			//check if the column [TRANSACTION_CHANNEL] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionChannel()) && !"-1".equalsIgnoreCase(dObj.getTransactionChannel()))
			{
				params.addElement(dObj.getTransactionChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CHANNEL = ?", strBufPending);
			}

			//check if the column [TRANSACTION_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionCode()))
			{
				params.addElement("%" + dObj.getTransactionCode() + "%");
				CommonUtils.addToQuery("TAppr.TRANSACTION_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CODE LIKE ?", strBufPending);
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
			String orderBy=" Order By SOURCE_SYSTEM, COUNTRY, LE_BOOK, PROCESS_SEQUENCE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params,getQueryMapper());
			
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
	public List<TransactionIdMappingsVb> getQueryResults(TransactionIdMappingsVb dObj, int intStatus){
		setServiceDefaults();
		List<TransactionIdMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 4;

		String strQueryAppr = new String("Select TAppr.SOURCE_SYSTEM_AT," +
				" TAppr.SOURCE_SYSTEM, TAppr.COUNTRY, TAppr.LE_BOOK," +
				" TAppr.PROCESS_SEQUENCE, TAppr.FETCH_CRITERIA_1, TAppr.FETCH_CRITERIA_2, TAppr.FETCH_CRITERIA_3, TAppr.FETCH_CRITERIA_4, TAppr.TRANSACTION_CHANNEL_AT," +
				" TAppr.TRANSACTION_CHANNEL, TAppr.TRANSACTION_CODE," +
				" TAppr.TRANS_ID_MAP_STATUS_NT, TAppr.TRANS_ID_MAP_STATUS," +
				" TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				" TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				" Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From TRANS_ID_MAPPINGS TAppr " + 
				" Where TAppr.SOURCE_SYSTEM = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? " +
				" AND TAppr.PROCESS_SEQUENCE = ? ");

		String strQueryPend = new String("Select TPend.SOURCE_SYSTEM_AT," +
				" TPend.SOURCE_SYSTEM, TPend.COUNTRY, TPend.LE_BOOK," +
				" TPend.PROCESS_SEQUENCE, TPend.FETCH_CRITERIA_1, TPend.FETCH_CRITERIA_2, TPend.FETCH_CRITERIA_3, TPend.FETCH_CRITERIA_4, TPend.TRANSACTION_CHANNEL_AT," +
				" TPend.TRANSACTION_CHANNEL, TPend.TRANSACTION_CODE," +
				" TPend.TRANS_ID_MAP_STATUS_NT, TPend.TRANS_ID_MAP_STATUS," +
				" TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				" TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				" Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From TRANS_ID_MAPPINGS_PEND TPend " + 
				" Where TPend.SOURCE_SYSTEM = ? AND TPend.COUNTRY = ? AND TPend.LE_BOOK = ? " + 
				" AND TPend.PROCESS_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getSourceSystem());//[SOURCE_SYSTEM]
		objParams[1] = new String(dObj.getCountry());//[COUNTRY]
		objParams[2] = new String(dObj.getLeBook());//[LE_BOOK]
		objParams[3] = new String(dObj.getProcessSequence());//[PROCESS_SEQUENCE]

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
	protected List<TransactionIdMappingsVb> selectApprovedRecord(TransactionIdMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<TransactionIdMappingsVb> doSelectPendingRecord(TransactionIdMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(TransactionIdMappingsVb records){return records.getTransIdMapStatus();}
	@Override
	protected void setStatus(TransactionIdMappingsVb vObject,int status){vObject.setTransIdMapStatus(status);}
	@Override
	protected int doInsertionAppr(TransactionIdMappingsVb vObject){
		String query = "Insert Into TRANS_ID_MAPPINGS(SOURCE_SYSTEM_AT, SOURCE_SYSTEM, COUNTRY, LE_BOOK, "+
			"PROCESS_SEQUENCE, FETCH_CRITERIA_1, FETCH_CRITERIA_2, FETCH_CRITERIA_3, FETCH_CRITERIA_4, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, " +
			"TRANSACTION_CODE, TRANS_ID_MAP_STATUS_NT, "+
			"TRANS_ID_MAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getSourceSystemAt(),vObject.getSourceSystem(),vObject.getCountry(),vObject.getLeBook(),
			vObject.getProcessSequence(),vObject.getFetchCriteria1(),vObject.getFetchCriteria2(),vObject.getFetchCriteria3(),vObject.getFetchCriteria4(),
			vObject.getTransactionChannelAt(),vObject.getTransactionChannel(),vObject.getTransactionCode(),vObject.getTransIdMapStatusNt(), vObject.getTransIdMapStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(TransactionIdMappingsVb vObject){
		String query = "Insert Into TRANS_ID_MAPPINGS_PEND(SOURCE_SYSTEM_AT, SOURCE_SYSTEM, COUNTRY, LE_BOOK, "+
			"PROCESS_SEQUENCE, FETCH_CRITERIA_1, FETCH_CRITERIA_2, FETCH_CRITERIA_3, FETCH_CRITERIA_4, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, " +
			"TRANSACTION_CODE, TRANS_ID_MAP_STATUS_NT, "+
			"TRANS_ID_MAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getSourceSystemAt(),vObject.getSourceSystem(),vObject.getCountry(),vObject.getLeBook(),
			vObject.getProcessSequence(),vObject.getFetchCriteria1(),vObject.getFetchCriteria2(),vObject.getFetchCriteria3(),vObject.getFetchCriteria4(),
			vObject.getTransactionChannelAt(),vObject.getTransactionChannel(),vObject.getTransactionCode(),vObject.getTransIdMapStatusNt(), vObject.getTransIdMapStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(TransactionIdMappingsVb vObject){
		String query = "Insert Into TRANS_ID_MAPPINGS_PEND ( SOURCE_SYSTEM_AT, SOURCE_SYSTEM, COUNTRY, LE_BOOK, "+
			"PROCESS_SEQUENCE, FETCH_CRITERIA_1, FETCH_CRITERIA_2, FETCH_CRITERIA_3, FETCH_CRITERIA_4, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, " +
			"TRANSACTION_CODE, TRANS_ID_MAP_STATUS_NT, "+
			"TRANS_ID_MAP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getSourceSystemAt(),vObject.getSourceSystem(),vObject.getCountry(),vObject.getLeBook(),
			vObject.getProcessSequence(),vObject.getFetchCriteria1(),vObject.getFetchCriteria2(),vObject.getFetchCriteria3(),vObject.getFetchCriteria4(),
			vObject.getTransactionChannelAt(),vObject.getTransactionChannel(),vObject.getTransactionCode(),vObject.getTransIdMapStatusNt(), vObject.getTransIdMapStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(TransactionIdMappingsVb vObject){
		String query = "Update TRANS_ID_MAPPINGS Set SOURCE_SYSTEM_AT = ?, "+
			"FETCH_CRITERIA_1 = ?, FETCH_CRITERIA_2 = ?, FETCH_CRITERIA_3 = ?, FETCH_CRITERIA_4 = ?, TRANSACTION_CHANNEL_AT = ?, " +
			"TRANSACTION_CHANNEL = ?, TRANSACTION_CODE = ?, TRANS_ID_MAP_STATUS_NT = ?, TRANS_ID_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
			"Where SOURCE_SYSTEM = ? AND COUNTRY = ? AND LE_BOOK = ? AND PROCESS_SEQUENCE = ?  ";
		Object[] args = {vObject.getSourceSystemAt(), vObject.getFetchCriteria1(),vObject.getFetchCriteria2(),vObject.getFetchCriteria3(),
			vObject.getFetchCriteria4(), vObject.getTransactionChannelAt(), vObject.getTransactionChannel(),vObject.getTransactionCode(),
			vObject.getTransIdMapStatusNt(), vObject.getTransIdMapStatus(),	vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getSourceSystem(),vObject.getCountry(),vObject.getLeBook(),vObject.getProcessSequence()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(TransactionIdMappingsVb vObject){
		String query = "Update TRANS_ID_MAPPINGS_PEND Set SOURCE_SYSTEM_AT = ?, "+
			"FETCH_CRITERIA_1 = ?, FETCH_CRITERIA_2 = ?, FETCH_CRITERIA_3 = ?, FETCH_CRITERIA_4 = ?, TRANSACTION_CHANNEL_AT = ?, " +
			"TRANSACTION_CHANNEL = ?, TRANSACTION_CODE = ?, TRANS_ID_MAP_STATUS_NT = ?, TRANS_ID_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
			"Where SOURCE_SYSTEM = ? AND COUNTRY = ? AND LE_BOOK = ? AND PROCESS_SEQUENCE = ?  ";
		Object[] args = {vObject.getSourceSystemAt(), vObject.getFetchCriteria1(),vObject.getFetchCriteria2(),vObject.getFetchCriteria3(),
			vObject.getFetchCriteria4(), vObject.getTransactionChannelAt(), vObject.getTransactionChannel(),vObject.getTransactionCode(),
			vObject.getTransIdMapStatusNt(), vObject.getTransIdMapStatus(),	vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getSourceSystem(),vObject.getCountry(),vObject.getLeBook(),vObject.getProcessSequence()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(TransactionIdMappingsVb vObject){
		String query = "Delete From TRANS_ID_MAPPINGS Where SOURCE_SYSTEM = ? AND COUNTRY = ? AND LE_BOOK = ? AND PROCESS_SEQUENCE = ? ";
		Object[] args = {vObject.getSourceSystem(), vObject.getCountry(), vObject.getLeBook(), vObject.getProcessSequence()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(TransactionIdMappingsVb vObject){
		String query = "Delete From TRANS_ID_MAPPINGS_PEND Where SOURCE_SYSTEM = ? AND COUNTRY = ? AND LE_BOOK = ? AND PROCESS_SEQUENCE = ? ";
		Object[] args = {vObject.getSourceSystem(), vObject.getCountry(), vObject.getLeBook(), vObject.getProcessSequence()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(TransactionIdMappingsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",PROCESS_SEQUENCE:" + vObject.getProcessSequence();
			strErrMsg =  strErrMsg + ",SOURCE_SYSTEM:" + vObject.getSourceSystem();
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
	protected String getAuditString(TransactionIdMappingsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getSourceSystemAt());
		strAudit.append("!|#");
		if(vObject.getSourceSystem() != null)
			strAudit.append(vObject.getSourceSystem().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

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

		strAudit.append(vObject.getProcessSequence());
		strAudit.append("!|#");
		if(vObject.getFetchCriteria1() != null)
			strAudit.append(vObject.getFetchCriteria1().trim());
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

		strAudit.append(vObject.getTransIdMapStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getTransIdMapStatus());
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
		serviceName = "TransactionIdMappings";
		serviceDesc = CommonUtils.getResourceManger().getString("transactionIdMappings");//"Transaction Id Mappings";
		tableName = "TRANS_ID_MAPPINGS";
		childTableName = "TRANS_ID_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}