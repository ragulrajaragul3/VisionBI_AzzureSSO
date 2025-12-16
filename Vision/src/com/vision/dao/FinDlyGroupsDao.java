package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyGroupsVb;
import com.vision.vb.FinDlyGroupSelectionVb;

public class FinDlyGroupsDao extends AbstractDao<FinDlyGroupsVb> {
	
	private FinDlyGroupSelectionDao finDlyGroupSelectionDao;
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyGroupsVb finDlyGroupsVb = new FinDlyGroupsVb();
				finDlyGroupsVb.setCountry(rs.getString("COUNTRY"));
				finDlyGroupsVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyGroupsVb.setGroupReference(rs.getString("GROUP_REFERENCE"));
				finDlyGroupsVb.setAggregationTypeAt(rs.getInt("AGGREGATION_TYPE_AT"));
				finDlyGroupsVb.setAggregationType(rs.getString("AGGREGATION_TYPE"));
				finDlyGroupsVb.setProcessTypeNt(rs.getInt("PROCESS_TYPE_NT"));
				finDlyGroupsVb.setProcessType(rs.getInt("PROCESS_TYPE"));
				if(rs.getString("NEW_CONTRACT_ID") != null)
					finDlyGroupsVb.setNewContractId(rs.getString("NEW_CONTRACT_ID"));
				if(rs.getString("NEW_CUSTOMER_ID") != null)
					finDlyGroupsVb.setNewCustomerId(rs.getString("NEW_CUSTOMER_ID"));
				if(rs.getString("NEW_OUC") != null)
					finDlyGroupsVb.setNewOuc(rs.getString("NEW_OUC"));
				if(rs.getString("AVG_BS_GL") != null)
					finDlyGroupsVb.setAvgBsGl(rs.getString("AVG_BS_GL"));
				if(rs.getString("APPLY_FMB_AVG") != null)
					finDlyGroupsVb.setApplyFmbAvg(rs.getString("APPLY_FMB_AVG"));
				finDlyGroupsVb.setPostedStatusAt(rs.getInt("POSTED_STATUS_AT"));
				if(rs.getString("POSTED_STATUS") != null)
					finDlyGroupsVb.setPostedStatus(rs.getString("POSTED_STATUS"));
				if(rs.getString("POSTED_DATE") != null)
					finDlyGroupsVb.setPostedDate(rs.getString("POSTED_DATE"));
				else
					finDlyGroupsVb.setPostedDate("");
				finDlyGroupsVb.setFinDlyGroupStatusNt(rs.getInt("FIN_DLY_GROUP_STATUS_NT"));
				finDlyGroupsVb.setFinDlyGroupStatus(rs.getInt("FIN_DLY_GROUP_STATUS"));
				finDlyGroupsVb.setDbStatus(rs.getInt("FIN_DLY_GROUP_STATUS"));
				finDlyGroupsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finDlyGroupsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finDlyGroupsVb.setMaker(rs.getLong("MAKER"));
				finDlyGroupsVb.setVerifier(rs.getLong("VERIFIER"));
				finDlyGroupsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finDlyGroupsVb.setDateCreation(rs.getString("DATE_CREATION"));
				finDlyGroupsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return finDlyGroupsVb;
			}
		};
		return mapper;
	}
	
	public List<FinDlyGroupsVb> getQueryPopupResults(FinDlyGroupsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.GROUP_REFERENCE, TAppr.AGGREGATION_TYPE_AT, TAppr.AGGREGATION_TYPE, TAppr.PROCESS_TYPE_NT, TAppr.PROCESS_TYPE," +
				"TAppr.NEW_CONTRACT_ID,TAppr.NEW_CUSTOMER_ID,TAppr.NEW_OUC,TAppr.AVG_BS_GL,TAppr.APPLY_FMB_AVG,TAppr.POSTED_STATUS_AT,TAppr.POSTED_STATUS," +
				"Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " +
				"TAppr.FIN_DLY_GROUP_STATUS_NT, TAppr.FIN_DLY_GROUP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From FIN_DLY_GROUPS TAppr  ");
			
			String strWhereNotExists = new String( " Not Exists (Select 'X' From FIN_DLY_GROUPS_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.GROUP_REFERENCE = TAppr.GROUP_REFERENCE) ");
			
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.GROUP_REFERENCE, TPend.AGGREGATION_TYPE_AT, TPend.AGGREGATION_TYPE, TPend.PROCESS_TYPE_NT, TPend.PROCESS_TYPE," +
				"TPend.NEW_CONTRACT_ID,TPend.NEW_CUSTOMER_ID,TPend.NEW_OUC,TPend.AVG_BS_GL,TPend.APPLY_FMB_AVG,TPend.POSTED_STATUS_AT,TPend.POSTED_STATUS," +
				"Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " +
				"TPend.FIN_DLY_GROUP_STATUS_NT, TPend.FIN_DLY_GROUP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From FIN_DLY_GROUPS_PEND TPend ");
		try
		{
						
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) LIKE ?", strBufPending);
			}
			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}
			//check if the column [GROUP_REFERENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGroupReference()))
			{
				params.addElement("%" + dObj.getGroupReference().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GROUP_REFERENCE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GROUP_REFERENCE) LIKE ?", strBufPending);
			}
			
			//check if the column [AGGREGATION_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getAggregationType()) && !"-1".equalsIgnoreCase(dObj.getAggregationType()))
			{
				params.addElement("%" + dObj.getAggregationType().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.AGGREGATION_TYPE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AGGREGATION_TYPE) LIKE ?", strBufPending);
			}
			
			//check if the column [PROCESS_TYPE] should be included in the query
			if (dObj.getProcessType() != -1){
				params.addElement(new Integer(dObj.getProcessType()));
				CommonUtils.addToQuery("TAppr.PROCESS_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROCESS_TYPE = ?", strBufPending);
			}
			
			//check if the column [NEW_CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewContractId()))
			{
				params.addElement("%" + dObj.getNewContractId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NEW_CONTRACT_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NEW_CONTRACT_ID) LIKE ?", strBufPending);
			}
			
			//check if the column [NEW_CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewCustomerId()))
			{
				params.addElement("%" + dObj.getNewCustomerId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NEW_CUSTOMER_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NEW_CUSTOMER_ID) LIKE ?", strBufPending);
			}
			
			//check if the column [NEW_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewOuc()))
			{
				params.addElement("%" + dObj.getNewOuc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NEW_OUC) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NEW_OUC) LIKE ?", strBufPending);
			}
			
			//check if the column [AVG_BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getAvgBsGl()))
			{
				params.addElement("%" + dObj.getAvgBsGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.AVG_BS_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AVG_BS_GL) LIKE ?", strBufPending);
			}
			
			//check if the column [APPLY_FMB_AVG] should be included in the query
			if (ValidationUtil.isValid(dObj.getApplyFmbAvg()) && !"-1".equalsIgnoreCase(dObj.getApplyFmbAvg()))
			{
				params.addElement(dObj.getApplyFmbAvg().toUpperCase());
				CommonUtils.addToQuery("TAppr.APPLY_FMB_AVG = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.APPLY_FMB_AVG = ?", strBufPending);
			}
						
			//check if the column [POSTED_STATUS] should be included in the query
			if (ValidationUtil.isValid(dObj.getPostedStatus()) && !"-1".equalsIgnoreCase(dObj.getPostedStatus()))
			{
				params.addElement(dObj.getPostedStatus().toUpperCase());
				CommonUtils.addToQuery("TAppr.POSTED_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POSTED_STATUS = ?", strBufPending);
			}

			//check if the column [POSTED_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPostedDate()))
			{
				params.addElement( dObj.getPostedDate());
				CommonUtils.addToQuery("TAppr.POSTED_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.POSTED_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			
			//check if the column [FIN_DLY_GROUP_STATUS] should be included in the query
			if (dObj.getFinDlyGroupStatus() != -1){
				params.addElement(new Integer(dObj.getFinDlyGroupStatus()));
				CommonUtils.addToQuery("TAppr.FIN_DLY_GROUP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIN_DLY_GROUP_STATUS = ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, GROUP_REFERENCE ";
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
	public List<FinDlyGroupsVb> getQueryResults(FinDlyGroupsVb dObj, int intStatus){
		setServiceDefaults();
		List<FinDlyGroupsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.GROUP_REFERENCE, TAppr.AGGREGATION_TYPE_AT, TAppr.AGGREGATION_TYPE, TAppr.PROCESS_TYPE_NT, TAppr.PROCESS_TYPE," +
				"TAppr.NEW_CONTRACT_ID,TAppr.NEW_CUSTOMER_ID,TAppr.NEW_OUC,TAppr.AVG_BS_GL,TAppr.APPLY_FMB_AVG,TAppr.POSTED_STATUS_AT,TAppr.POSTED_STATUS," +
				"Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE," +
				"TAppr.FIN_DLY_GROUP_STATUS_NT, TAppr.FIN_DLY_GROUP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From FIN_DLY_GROUPS TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.GROUP_REFERENCE = ?");


			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.GROUP_REFERENCE, TPend.AGGREGATION_TYPE_AT, TPend.AGGREGATION_TYPE, TPend.PROCESS_TYPE_NT, TPend.PROCESS_TYPE," +
				"TPend.NEW_CONTRACT_ID,TPend.NEW_CUSTOMER_ID,TPend.NEW_OUC,TPend.AVG_BS_GL,TPend.APPLY_FMB_AVG,TPend.POSTED_STATUS_AT,TPend.POSTED_STATUS," +
				"Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE," +
				"TPend.FIN_DLY_GROUP_STATUS_NT, TPend.FIN_DLY_GROUP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From FIN_DLY_GROUPS_PEND TPend " + 
				"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.GROUP_REFERENCE = ?");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
			objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
			objParams[2] = new String(dObj.getGroupReference());	//[GROUP_REFERENCE]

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
	protected int doInsertionAppr(FinDlyGroupsVb vObject){
		String query = "Insert Into FIN_DLY_GROUPS (COUNTRY, LE_BOOK, GROUP_REFERENCE, AGGREGATION_TYPE_AT, AGGREGATION_TYPE, PROCESS_TYPE_NT, " +
			"PROCESS_TYPE, NEW_CONTRACT_ID, NEW_CUSTOMER_ID, NEW_OUC, AVG_BS_GL, APPLY_FMB_AVG, POSTED_STATUS_AT, POSTED_STATUS, POSTED_DATE, "+ 
			"MAKER, VERIFIER, FIN_DLY_GROUP_STATUS_NT, FIN_DLY_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, " +
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getGroupReference(),vObject.getAggregationTypeAt(),vObject.getAggregationType(), 
			vObject.getProcessTypeNt(), vObject.getProcessType(), vObject.getNewContractId(), vObject.getNewCustomerId(), vObject.getNewOuc(),
			vObject.getAvgBsGl(),vObject.getApplyFmbAvg(),vObject.getPostedStatusAt(),vObject.getPostedStatus(),vObject.getPostedDate(),
			vObject.getMaker(), vObject.getVerifier(), vObject.getFinDlyGroupStatusNt(),vObject.getFinDlyGroupStatus(),vObject.getRecordIndicatorNt(), 
			vObject.getRecordIndicator(),vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(FinDlyGroupsVb vObject){
		String query = "Insert Into FIN_DLY_GROUPS_PEND (COUNTRY, LE_BOOK, GROUP_REFERENCE, AGGREGATION_TYPE_AT, AGGREGATION_TYPE, PROCESS_TYPE_NT, " +
			"PROCESS_TYPE, NEW_CONTRACT_ID, NEW_CUSTOMER_ID, NEW_OUC, AVG_BS_GL, APPLY_FMB_AVG, POSTED_STATUS_AT, POSTED_STATUS, POSTED_DATE, "+ 
			"MAKER, VERIFIER, FIN_DLY_GROUP_STATUS_NT, FIN_DLY_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, " +
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getGroupReference(),vObject.getAggregationTypeAt(),vObject.getAggregationType(), 
				vObject.getProcessTypeNt(), vObject.getProcessType(), vObject.getNewContractId(), vObject.getNewCustomerId(), vObject.getNewOuc(),
				vObject.getAvgBsGl(),vObject.getApplyFmbAvg(),vObject.getPostedStatusAt(),vObject.getPostedStatus(),vObject.getPostedDate(),
				vObject.getMaker(), vObject.getVerifier(), vObject.getFinDlyGroupStatusNt(),vObject.getFinDlyGroupStatus(),vObject.getRecordIndicatorNt(), 
				vObject.getRecordIndicator(),vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FinDlyGroupsVb vObject){
		String query = "Insert Into FIN_DLY_GROUPS_PEND (COUNTRY, LE_BOOK, GROUP_REFERENCE, AGGREGATION_TYPE_AT, AGGREGATION_TYPE, PROCESS_TYPE_NT, " +
			"PROCESS_TYPE, NEW_CONTRACT_ID, NEW_CUSTOMER_ID, NEW_OUC, AVG_BS_GL, APPLY_FMB_AVG, POSTED_STATUS_AT, POSTED_STATUS, POSTED_DATE, "+ 
			"MAKER, VERIFIER, FIN_DLY_GROUP_STATUS_NT, FIN_DLY_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, " +
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getGroupReference(),vObject.getAggregationTypeAt(),vObject.getAggregationType(), 
				vObject.getProcessTypeNt(), vObject.getProcessType(), vObject.getNewContractId(), vObject.getNewCustomerId(), vObject.getNewOuc(),
				vObject.getAvgBsGl(),vObject.getApplyFmbAvg(),vObject.getPostedStatusAt(),vObject.getPostedStatus(),vObject.getPostedDate(),
				vObject.getMaker(), vObject.getVerifier(), vObject.getFinDlyGroupStatusNt(),vObject.getFinDlyGroupStatus(),vObject.getRecordIndicatorNt(), 
				vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(FinDlyGroupsVb vObject){
		String query = "Update FIN_DLY_GROUPS Set AGGREGATION_TYPE_AT  = ?, AGGREGATION_TYPE  = ?, " + 
			"PROCESS_TYPE_NT = ?, PROCESS_TYPE  = ?, NEW_CONTRACT_ID = ?, NEW_CUSTOMER_ID = ?, NEW_OUC  = ?,  " +
			"AVG_BS_GL  = ?, APPLY_FMB_AVG  = ?, POSTED_STATUS_AT  = ?, POSTED_STATUS  = ?, POSTED_DATE  = CONVERT(date, ?, 103),  " +
			"MAKER  = ?, VERIFIER  = ?, FIN_DLY_GROUP_STATUS_NT = ?, FIN_DLY_GROUP_STATUS = ?,  " +
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
			"Where COUNTRY = ? " +
			" And LE_BOOK = ? And GROUP_REFERENCE = ? ";
		Object[] args = {vObject.getAggregationTypeAt(),vObject.getAggregationType(),vObject.getProcessTypeNt(),  
				vObject.getProcessType(), vObject.getNewContractId(), vObject.getNewCustomerId(), vObject.getNewOuc(),
				vObject.getAvgBsGl(),vObject.getApplyFmbAvg(),vObject.getPostedStatusAt(),vObject.getPostedStatus(),vObject.getPostedDate(),
				vObject.getMaker(), vObject.getVerifier(), vObject.getFinDlyGroupStatusNt(),vObject.getFinDlyGroupStatus(),vObject.getRecordIndicatorNt(), 
				vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getGroupReference()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(FinDlyGroupsVb vObject){
		String query = "Update FIN_DLY_GROUPS_PEND Set AGGREGATION_TYPE_AT  = ?, AGGREGATION_TYPE  = ?, " + 
			"PROCESS_TYPE_NT = ?, PROCESS_TYPE  = ?, NEW_CONTRACT_ID = ?, NEW_CUSTOMER_ID = ?, NEW_OUC = ?,  " +
			"AVG_BS_GL  = ?, APPLY_FMB_AVG  = ?, POSTED_STATUS_AT  = ?, POSTED_STATUS  = ?, POSTED_DATE = CONVERT(date, ?, 103),  " +
			"MAKER  = ?, VERIFIER  = ?, FIN_DLY_GROUP_STATUS_NT = ?, FIN_DLY_GROUP_STATUS = ?,  " +
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
			"Where COUNTRY = ? " +
			" And LE_BOOK = ? And GROUP_REFERENCE = ? ";
		Object[] args = {vObject.getAggregationTypeAt(),vObject.getAggregationType(),vObject.getProcessTypeNt(),  
				vObject.getProcessType(), vObject.getNewContractId(), vObject.getNewCustomerId(), vObject.getNewOuc(),
				vObject.getAvgBsGl(),vObject.getApplyFmbAvg(),vObject.getPostedStatusAt(),vObject.getPostedStatus(),vObject.getPostedDate(),
				vObject.getMaker(), vObject.getVerifier(), vObject.getFinDlyGroupStatusNt(),vObject.getFinDlyGroupStatus(),vObject.getRecordIndicatorNt(), 
				vObject.getRecordIndicator(),vObject.getInternalStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getGroupReference()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(FinDlyGroupsVb vObject) throws RuntimeCustomException{
		List<FinDlyGroupsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setGroupReference(vObject.getGroupReference());
				exceptionCode = getFinDlyGroupSelectionDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(FinDlyGroupsVb vObject) throws RuntimeCustomException{
		List<FinDlyGroupsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}

		for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setCountry(vObject.getCountry());
				lObject.setLeBook(vObject.getLeBook());
				lObject.setGroupReference(vObject.getGroupReference());
				exceptionCode = getFinDlyGroupSelectionDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(FinDlyGroupsVb vObject) throws RuntimeCustomException {
		List<FinDlyGroupsVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		FinDlyGroupsVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectLocal = collTemp.get(0);
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					lObject.setCountry(vObject.getCountry());
					lObject.setLeBook(vObject.getLeBook());
					lObject.setGroupReference(vObject.getGroupReference());
					exceptionCode = getFinDlyGroupSelectionDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					lObject.setCountry(vObject.getCountry());
					lObject.setLeBook(vObject.getLeBook());
					lObject.setGroupReference(vObject.getGroupReference());
					exceptionCode = getFinDlyGroupSelectionDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(FinDlyGroupsVb vObject) throws RuntimeCustomException {
		List<FinDlyGroupsVb> collTemp = null;
		FinDlyGroupsVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = collTemp.get(0);
			if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_INSERT);
					retVal = doUpdatePend(vObject);
				}else{
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_UPDATE);
					retVal = doUpdatePend(vObject);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setVerifier(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					lObject.setCountry(vObject.getCountry());
					lObject.setLeBook(vObject.getLeBook());
					lObject.setGroupReference(vObject.getGroupReference());
					exceptionCode = getFinDlyGroupSelectionDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					lObject.setCountry(vObject.getCountry());
					lObject.setLeBook(vObject.getLeBook());
					lObject.setGroupReference(vObject.getGroupReference());
					exceptionCode = getFinDlyGroupSelectionDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(FinDlyGroupSelectionVb lObject :vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(FinDlyGroupsVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(FinDlyGroupSelectionVb lObject :vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(FinDlyGroupsVb vObject) {
		List<FinDlyGroupsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		FinDlyGroupsVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getFinDlyGroupStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		vObjectLocal.setVerifier(0);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectLocal.setMaker(intCurrentUserId);
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		FinDlyGroupSelectionVb dObj = new FinDlyGroupSelectionVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setGroupReference(vObject.getGroupReference());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<FinDlyGroupSelectionVb> finDlySelection = getFinDlyGroupSelectionDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(FinDlyGroupSelectionVb lObject : finDlySelection){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getFinDlyGroupSelectionDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofChildDelete(lObject, vObject.getFinDlyGrpSelection());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(FinDlyGroupSelectionVb pObject,List<FinDlyGroupSelectionVb> finDlyGrpSelection){
		if(finDlyGrpSelection == null || finDlyGrpSelection.isEmpty() || pObject == null)
			return;
		for(FinDlyGroupSelectionVb lObject :finDlyGrpSelection){
			if(lObject.getSelectionSequence() == pObject.getSelectionSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setFinDlyGroupSelectionStatus(pObject.getFinDlyGroupSelectionStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(FinDlyGroupsVb vObject) {
		ExceptionCode exceptionCode = null;
		for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinDlyGroupSelectionDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprParentRecord(FinDlyGroupsVb vObject){
		List<FinDlyGroupsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		FinDlyGroupsVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getFinDlyGroupStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setFinDlyGroupStatus(Constants.PASSIVATE);
			vObject.setFinDlyGroupStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		FinDlyGroupSelectionVb dObj = new FinDlyGroupSelectionVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<FinDlyGroupSelectionVb> finDlyGrpSelection = getFinDlyGroupSelectionDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(FinDlyGroupSelectionVb lObject : finDlyGrpSelection){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getFinDlyGroupSelectionDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(lObject, vObject.getFinDlyGrpSelection());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setFinDlyGroupStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(FinDlyGroupSelectionVb vObject,List<FinDlyGroupSelectionVb> finDlyGrpSelection){
		if(finDlyGrpSelection == null || finDlyGrpSelection.isEmpty() || vObject == null)
			return;
		for(FinDlyGroupSelectionVb lObject :finDlyGrpSelection){
			if(lObject.getSelectionSequence() ==vObject.getSelectionSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFinDlyGroupSelectionStatus(vObject.getFinDlyGroupSelectionStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode = null;
		for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinDlyGroupSelectionDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doApproveRecord(FinDlyGroupsVb vObject, boolean staticDelete) throws RuntimeCustomException {
		FinDlyGroupsVb oldContents = null;
		FinDlyGroupsVb vObjectlocal = null;
		List<FinDlyGroupsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(FinDlyGroupSelectionVb lObject :vObject.getFinDlyGrpSelection()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinDlyGroupSelectionDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If record already exists in the approved table, reject the addition
			if (collTemp.isEmpty()){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = collTemp.get(0);
			vObjectlocal.setVerifier(intCurrentUserId);
			if (vObjectlocal.getMaker() == intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
			{
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = collTemp.get(0);
			}
			List<FinDlyGroupSelectionVb> finDlySelection =  vObject.getFinDlyGrpSelection();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				FinDlyGroupSelectionVb dObj = new FinDlyGroupSelectionVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setGroupReference(vObject.getGroupReference());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				finDlySelection = getFinDlyGroupSelectionDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			}
			for(FinDlyGroupSelectionVb lObject : finDlySelection){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinDlyGroupSelectionDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofChildDelete(lObject, vObject.getFinDlyGrpSelection());
				}
			}

			if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
			{
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Add";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					retVal = doUpdateAppr(vObjectlocal);
				}

				// Modify the existing contents of the record in Approved table

				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setFinDlyGroupStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setFinDlyGroupStatus(Constants.PASSIVATE); //monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					vObject.setRecordIndicator(-1);//monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);
			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(FinDlyGroupsVb vObject)throws RuntimeCustomException {
		FinDlyGroupsVb vObjectlocal = null;
		List<FinDlyGroupsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			for(FinDlyGroupSelectionVb lObject :vObject.getFinDlyGrpSelection()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(FinDlyGroupSelectionVb lObject : vObject.getFinDlyGrpSelection()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinDlyGroupSelectionDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			FinDlyGroupSelectionVb dObj = new FinDlyGroupSelectionVb();
			dObj.setCountry(vObject.getCountry());
			dObj.setLeBook(vObject.getLeBook());
			dObj.setGroupReference(vObject.getGroupReference());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<FinDlyGroupSelectionVb> finDlySelection = (List<FinDlyGroupSelectionVb>) getFinDlyGroupSelectionDao().getQueryResults(dObj, Constants.STATUS_PENDING);
		
			for(FinDlyGroupSelectionVb lObject : finDlySelection){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinDlyGroupSelectionDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Dly Groups - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Dly Groups - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getFinDlyGrpSelection());
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected List<FinDlyGroupsVb> selectApprovedRecord(FinDlyGroupsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FinDlyGroupsVb> doSelectPendingRecord(FinDlyGroupsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<FinDlyGroupsVb> getQueryResultsForReview(FinDlyGroupsVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	protected int getStatus(FinDlyGroupsVb records){return records.getFinDlyGroupStatus();}

	@Override
	protected void setStatus(FinDlyGroupsVb vObject,int status){vObject.setFinDlyGroupStatus(status);}
	
	
	@Override
	protected int doDeleteAppr(FinDlyGroupsVb vObject){
		String query = "Delete From FIN_DLY_GROUPS Where " + 
		"COUNTRY = ? AND LE_BOOK = ? AND GROUP_REFERENCE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(),vObject.getGroupReference()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FinDlyGroupsVb vObject){
		String query = "Delete From FIN_DLY_GROUPS_PEND Where " + 
		"COUNTRY = ? AND LE_BOOK = ? AND GROUP_REFERENCE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getGroupReference()};
		return getJdbcTemplate().update(query,args);
	}
	
	protected String frameErrorMessage(FinDlyGroupsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + " COUNTRY: " + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK: " + vObject.getLeBook();
			strErrMsg =  strErrMsg + " GROUP_REFERENCE: " + vObject.getGroupReference();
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
	protected String getAuditString(FinDlyGroupsVb vObject){
		
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getCountry()))
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
	
			if(ValidationUtil.isValid(vObject.getLeBook()))
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getGroupReference()))
				strAudit.append(vObject.getGroupReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getProcessTypeNt());
			strAudit.append("!|#");
			
			if(vObject.getProcessType() != 0)
				strAudit.append(vObject.getProcessType());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getAggregationTypeAt());
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getAggregationType()))
				strAudit.append(vObject.getAggregationType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getNewContractId()))
				strAudit.append(vObject.getNewContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getNewCustomerId()))
				strAudit.append(vObject.getNewCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
					
			if(ValidationUtil.isValid(vObject.getNewOuc()))
				strAudit.append(vObject.getNewOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getAvgBsGl()))
				strAudit.append(vObject.getAvgBsGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
					
			if(ValidationUtil.isValid(vObject.getApplyFmbAvg()))
				strAudit.append(vObject.getApplyFmbAvg());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
					
			strAudit.append(vObject.getPostedStatusAt());
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getPostedStatus()))
				strAudit.append(vObject.getPostedStatus());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getPostedDate()))
				strAudit.append(vObject.getPostedDate());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
		
			strAudit.append(vObject.getFinDlyGroupStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFinDlyGroupStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1)
				vObject.setRecordIndicator(0);
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
	
			if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinDlyGroups";
		serviceDesc = CommonUtils.getResourceManger().getString("finDlyGroups");
		tableName = "FIN_DLY_GROUPS";
		childTableName = "FIN_DLY_GROUPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	public FinDlyGroupSelectionDao getFinDlyGroupSelectionDao() {
		return finDlyGroupSelectionDao;
	}

	public void setFinDlyGroupSelectionDao(
			FinDlyGroupSelectionDao finDlyGroupSelectionDao) {
		this.finDlyGroupSelectionDao = finDlyGroupSelectionDao;
	}
}