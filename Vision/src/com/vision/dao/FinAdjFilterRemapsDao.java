package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.FinAdjRemapsVb;
import com.vision.vb.FrlMemoMappingsNewVb;

public class FinAdjFilterRemapsDao extends AbstractDao<FrlMemoMappingsNewVb>{
	
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
				
				if(rs.getString("COUNTRY")!=null)
					frlMemoMappingsNewVb.setCountry(rs.getString("COUNTRY"));
				else
					frlMemoMappingsNewVb.setCountry("");
				if(rs.getString("LE_BOOK")!=null)
					frlMemoMappingsNewVb.setLeBook(rs.getString("LE_BOOK"));
				else
					frlMemoMappingsNewVb.setLeBook("");
				if(rs.getString("ADJ_REFERENCE") != null)
					frlMemoMappingsNewVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				else
					frlMemoMappingsNewVb.setAdjReference("");
				if(rs.getString("FILTER_SEQUENCE") != null)
					frlMemoMappingsNewVb.setFilterSequence(rs.getString("FILTER_SEQUENCE"));
				else
					frlMemoMappingsNewVb.setFilterSequence("");
				if(rs.getString("FILTER_TABLE") != null)
					frlMemoMappingsNewVb.setFilterTable(rs.getString("FILTER_TABLE"));
				else
					frlMemoMappingsNewVb.setFilterTable("");
				if(rs.getString("FILTER_COLUMN") != null)
					frlMemoMappingsNewVb.setFilterColumn(rs.getString("FILTER_COLUMN"));
				else
					frlMemoMappingsNewVb.setFilterColumn("");
				if(rs.getString("CONDITION_OPERATION") != null)
					frlMemoMappingsNewVb.setConditionOperation(rs.getString("CONDITION_OPERATION"));
				else
					frlMemoMappingsNewVb.setConditionOperation("");
				if(rs.getString("CONDITION_VALUE1")!=null)
					frlMemoMappingsNewVb.setConditionValue1(rs.getString("CONDITION_VALUE1"));
				else
					frlMemoMappingsNewVb.setConditionValue1("");
				if(rs.getString("CONDITION_VALUE2") != null)
					frlMemoMappingsNewVb.setConditionValue2(rs.getString("CONDITION_VALUE2"));
				else
					frlMemoMappingsNewVb.setConditionValue2("");
				frlMemoMappingsNewVb.setFinFrmFilterStatusNt(rs.getInt("FIN_FRM_FILTER_STATUS_NT"));
				frlMemoMappingsNewVb.setFinFrmFilterStatus(rs.getInt("FIN_FRM_FILTER_STATUS"));
				frlMemoMappingsNewVb.setDbStatus(rs.getInt("FIN_FRM_FILTER_STATUS"));
				frlMemoMappingsNewVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlMemoMappingsNewVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlMemoMappingsNewVb.setMaker(rs.getLong("MAKER"));
				frlMemoMappingsNewVb.setVerifier(rs.getLong("VERIFIER"));
				frlMemoMappingsNewVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlMemoMappingsNewVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlMemoMappingsNewVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlMemoMappingsNewVb;
			}
		};
		return mapper;
	}	
	public List<FrlMemoMappingsNewVb> getQueryResults(FrlMemoMappingsNewVb dObj, int status){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, " +
				" TAppr.LE_BOOK, TAppr.ADJ_REFERENCE, TAppr.FILTER_SEQUENCE, TAppr.FILTER_TABLE, TAppr.FILTER_COLUMN, "
				+ " TAppr.CONDITION_OPERATION, TAppr.CONDITION_VALUE1, TAppr.CONDITION_VALUE2, TAppr.FIN_FRM_FILTER_STATUS_NT, TAppr.FIN_FRM_FILTER_STATUS, TAppr.RECORD_INDICATOR_NT, " +
				" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				" TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_REMAP_FILTER TAppr ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From FIN_ADJ_REMAP_FILTER_PEND TPend" +
			" Where TPend.COUNTRY = TAppr.COUNTRY " +
			" And TPend.LE_BOOK = TAppr.LE_BOOK " +
			" And TPend.FILTER_SEQUENCE = TAppr.FILTER_SEQUENCE " +
			" And TPend.ADJ_REFERENCE = TAppr.ADJ_REFERENCE) " );
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, " +
				" TPend.LE_BOOK, TPend.ADJ_REFERENCE, TPend.FILTER_SEQUENCE, TPend.FILTER_TABLE, TPend.FILTER_COLUMN, "
				+ " TPend.CONDITION_OPERATION, TPend.CONDITION_VALUE1, TPend.CONDITION_VALUE2, TPend.FIN_FRM_FILTER_STATUS_NT, TPend.FIN_FRM_FILTER_STATUS, TPend.RECORD_INDICATOR_NT, " +
				" TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				" TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_REMAP_FILTER_PEND TPend ");
		try
		{
			if (dObj.getFinFrmFilterStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFinFrmFilterStatus()));
				CommonUtils.addToQuery("TAppr.FIN_FRM_FILTER_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIN_FRM_FILTER_STATUS = ?", strBufPending);
			}
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAdjReference()) && !"-1".equalsIgnoreCase(dObj.getAdjReference()))
			{
				params.addElement(dObj.getAdjReference());
				CommonUtils.addToQuery("TAppr.ADJ_REFERENCE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ADJ_REFERENCE =  ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterSequence()) && !"-1".equalsIgnoreCase(dObj.getFilterSequence()))
			{
				params.addElement(dObj.getFilterSequence());
				CommonUtils.addToQuery("TAppr.FILTER_SEQUENCE =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_SEQUENCE =  ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterTable()) && !"-1".equalsIgnoreCase(dObj.getFilterTable()))
			{
				params.addElement(dObj.getFilterTable());
				CommonUtils.addToQuery("TAppr.FILTER_TABLE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_TABLE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterColumn()))
			{
				params.addElement("%" + dObj.getFilterColumn() + "%");
				CommonUtils.addToQuery("TAppr.FILTER_COLUMN LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_COLUMN LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionOperation()) && !"-1".equalsIgnoreCase(dObj.getConditionOperation()))
			{
				params.addElement(dObj.getConditionOperation());
				CommonUtils.addToQuery("TAppr.CONDITION_OPERATION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_OPERATION LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionValue1()))
			{
				params.addElement("%" + dObj.getConditionValue1() + "%");
				CommonUtils.addToQuery("TAppr.CONDITION_VALUE1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_VALUE1 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionValue2()))
			{
				params.addElement("%" + dObj.getConditionValue2() + "%");
				CommonUtils.addToQuery("TAppr.CONDITION_VALUE2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_VALUE2 LIKE ?", strBufPending);
			}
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
			String orderBy=" Order By COUNTRY, LE_BOOK, ADJ_REFERENCE, FILTER_SEQUENCE";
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
	public List<FrlMemoMappingsNewVb> getQueryResultsForReview(FrlMemoMappingsNewVb dObj, int intStatus){
		List<FrlMemoMappingsNewVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		String strQueryAppr = "Select TAppr.COUNTRY, " +
				" TAppr.LE_BOOK, TAppr.ADJ_REFERENCE, TAppr.FILTER_SEQUENCE, TAppr.FILTER_TABLE, TAppr.FILTER_COLUMN, "
				+ "TAppr.CONDITION_OPERATION, TAppr.CONDITION_VALUE1, TAppr.CONDITION_VALUE2, TAppr.FIN_FRM_FILTER_STATUS_NT, TAppr.FIN_FRM_FILTER_STATUS, " +
				" TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				" TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_REMAP_FILTER TAppr Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.ADJ_REFERENCE = ? And TAppr.FILTER_SEQUENCE = ? ";
		String strQueryPend = "Select TPend.COUNTRY, " +
				" TPend.LE_BOOK, TPend.ADJ_REFERENCE, TPend.FILTER_SEQUENCE, TPend.FILTER_TABLE, TPend.FILTER_COLUMN, "
				+ "TPend.CONDITION_OPERATION, TPend.CONDITION_VALUE1, TPend.CONDITION_VALUE2, TPend.FIN_FRM_FILTER_STATUS_NT, TPend.FIN_FRM_FILTER_STATUS, " +
				" TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				" TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FIN_ADJ_REMAP_FILTER_PEND TPend Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.ADJ_REFERENCE = ? And TPend.FILTER_SEQUENCE  = ? ";		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();	
		objParams[1] = dObj.getLeBook();	
		objParams[2] = dObj.getAdjReference();	
		objParams[3] = dObj.getFilterSequence();	
		try{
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
	protected List<FrlMemoMappingsNewVb> selectApprovedRecord(FrlMemoMappingsNewVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<FrlMemoMappingsNewVb> doSelectPendingRecord(FrlMemoMappingsNewVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	
	protected int getStatus(FrlMemoMappingsNewVb records){return records.getFinFrmFilterStatus();}
	
	protected void setStatus(FrlMemoMappingsNewVb vObject,int status){vObject.setFinFrmFilterStatus(status);}
	
	protected int doInsertionAppr(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FIN_ADJ_REMAP_FILTER ( COUNTRY, LE_BOOK, ADJ_REFERENCE, FILTER_SEQUENCE, FILTER_TABLE, FILTER_COLUMN, "
				+ " CONDITION_OPERATION, CONDITION_VALUE1, CONDITION_VALUE2, FIN_FRM_FILTER_STATUS_NT, FIN_FRM_FILTER_STATUS, " +
		" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		" DATE_CREATION)" +
		" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence(),  
				vObject.getFilterTable(),vObject.getFilterColumn(),vObject.getConditionOperation(),vObject.getConditionValue1(),
				vObject.getConditionValue2(),vObject.getFinFrmFilterStatusNt(),vObject.getFinFrmFilterStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}	
	
	protected int doInsertionPend(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FIN_ADJ_REMAP_FILTER_PEND ( COUNTRY, LE_BOOK, ADJ_REFERENCE,  FILTER_SEQUENCE, FILTER_TABLE, FILTER_COLUMN, "
				+ "CONDITION_OPERATION, CONDITION_VALUE1, CONDITION_VALUE2, FIN_FRM_FILTER_STATUS_NT, FIN_FRM_FILTER_STATUS, " +
		" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		" DATE_CREATION)" +
		" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence(), 
				vObject.getFilterTable(),vObject.getFilterColumn(),vObject.getConditionOperation(),vObject.getConditionValue1(),
				vObject.getConditionValue2(),vObject.getFinFrmFilterStatusNt(),vObject.getFinFrmFilterStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}

	protected int doInsertionPendWithDc(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FIN_ADJ_REMAP_FILTER_PEND ( COUNTRY, LE_BOOK, ADJ_REFERENCE, FILTER_SEQUENCE, FILTER_TABLE, FILTER_COLUMN, "
				+ "CONDITION_OPERATION, CONDITION_VALUE1, CONDITION_VALUE2, FIN_FRM_FILTER_STATUS_NT, FIN_FRM_FILTER_STATUS, " +
		" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		" DATE_CREATION)" +
		" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence(),
				vObject.getFilterTable(),vObject.getFilterColumn(),vObject.getConditionOperation(),vObject.getConditionValue1(),
				vObject.getConditionValue2(),vObject.getFinFrmFilterStatusNt(),vObject.getFinFrmFilterStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(), vObject.getDateCreation()};		
		return getJdbcTemplate().update(query,args);
	}
	
	protected int doUpdateAppr(FrlMemoMappingsNewVb vObject){
		String query =  "Update FIN_ADJ_REMAP_FILTER Set FILTER_TABLE = ? ,"+
		" FILTER_COLUMN = ?, CONDITION_OPERATION = ?, CONDITION_VALUE1 = ?, CONDITION_VALUE2 = ?, FIN_FRM_FILTER_STATUS_NT = ?,"+
		" FIN_FRM_FILTER_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()"+
		" Where COUNTRY = ? AND LE_BOOK = ? AND ADJ_REFERENCE = ? AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getFilterTable(),vObject.getFilterColumn(),
				vObject.getConditionOperation(),vObject.getConditionValue1(),vObject.getConditionValue2(), vObject.getFinFrmFilterStatusNt(),vObject.getFinFrmFilterStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence()};
			return getJdbcTemplate().update(query,args);
	}
	
	protected int doUpdatePend(FrlMemoMappingsNewVb vObject){
		String query =  "Update FIN_ADJ_REMAP_FILTER_PEND Set FILTER_TABLE = ? ,"+
		" FILTER_COLUMN = ?, CONDITION_OPERATION = ?, CONDITION_VALUE1 = ?, CONDITION_VALUE2 = ?, FIN_FRM_FILTER_STATUS_NT = ?,"+
		" FIN_FRM_FILTER_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()"+
		" Where COUNTRY = ? AND LE_BOOK = ? AND ADJ_REFERENCE = ? AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getFilterTable(),vObject.getFilterColumn(),
				vObject.getConditionOperation(),vObject.getConditionValue1(),vObject.getConditionValue2(), vObject.getFinFrmFilterStatusNt(),vObject.getFinFrmFilterStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence()};
			return getJdbcTemplate().update(query,args);
	}	
	
	protected int doDeleteAppr(FrlMemoMappingsNewVb vObject){
		String query = "Delete From FIN_ADJ_REMAP_FILTER Where COUNTRY = ? AND LE_BOOK = ? AND ADJ_REFERENCE = ?  AND  FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected int deletePendingRecord(FrlMemoMappingsNewVb vObject){
		String query = "Delete From FIN_ADJ_REMAP_FILTER_PEND Where COUNTRY = ? AND LE_BOOK = ? AND ADJ_REFERENCE = ?  AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getAdjReference(), vObject.getFilterSequence()};
		return getJdbcTemplate().update(query,args);
	}
	protected String frameErrorMessage(FrlMemoMappingsNewVb vObject, String strOperation){
		
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",ADJ_REFERENCE:" + vObject.getAdjReference();
			strErrMsg =  strErrMsg + ",FILTER_SEQUENCE:" + vObject.getFilterSequence();
			
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	
	
	protected String getAuditString(FrlMemoMappingsNewVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();

		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getCountry()))
				strAudit.append("COUNTRY"+auditDelimiterColVal+vObject.getCountry().trim());
			else
				strAudit.append("COUNTRY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("BAL_TYPE_NT"+auditDelimiterColVal+vObject.getBalTypeNt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getBalType()))
			strAudit.append("BAL_TYPE"+auditDelimiterColVal+vObject.getBalType());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getFilterSequence()))
				strAudit.append("FILTER_SEQUENCE"+auditDelimiterColVal+vObject.getFilterSequence().trim());
			else
				strAudit.append("FILTER_SEQUENCE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
           
			if(ValidationUtil.isValid(vObject.getFilterTable()))
				strAudit.append("FILTER_TABLE"+auditDelimiterColVal+vObject.getFilterTable().trim());
			else
				strAudit.append("FILTER_TABLE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getFilterColumn()))
				strAudit.append("FILTER_COLUMN"+auditDelimiterColVal+vObject.getFilterColumn());
			else
				strAudit.append("FILTER_COLUMN"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getConditionOperation()))
				strAudit.append("CONDITION_OPERATION"+auditDelimiterColVal+vObject.getConditionOperation().trim());
			else
				strAudit.append("CONDITION_OPERATION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getConditionValue1()))
				strAudit.append("CONDITION_VALUE1"+auditDelimiterColVal+vObject.getConditionValue1().trim());
			else
				strAudit.append("CONDITION_VALUE1"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getConditionValue2()))
				strAudit.append("CONDITION_VALUE2"+auditDelimiterColVal+vObject.getConditionValue2().trim());
			else
				strAudit.append("CONDITION_VALUE2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("FRL_MEMO_MAP_STATUS_NT"+auditDelimiterColVal+vObject.getFrlMemoMapStatusNt());
			strAudit.append(auditDelimiter);
			if(vObject.getFrlMemoMapStatus() != -1)
				strAudit.append("FRL_MEMO_MAP_STATUS"+auditDelimiterColVal+vObject.getFrlMemoMapStatus());
			else
				strAudit.append("FRL_MEMO_MAP_STATUS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			
			if(vObject.getRecordIndicator() == -1){vObject.setRecordIndicator(0);}
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			
			strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
			strAudit.append(auditDelimiter);
			strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
			strAudit.append(auditDelimiter);
			strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
			strAudit.append(auditDelimiter);
			if(vObject.getDateLastModified() != null)
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());
			else
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(vObject.getDateCreation() != null)
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());
			else
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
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
		serviceName = "FinAdjRemaps";
		serviceDesc = CommonUtils.getResourceManger().getString("finAdjRemaps");
		tableName = "FIN_ADJ_REMAPS";
		childTableName = "FIN_ADJ_REMAP_FILTER";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<AlphaSubTabVb> getFrlMemoMappingsTables(){
		StringBuffer strQueryAppr = new StringBuffer("SELECT trim(TABLE_NAME) as TABLE_NAME FROM SOURCE_TABLE_MAPPINGS WHERE TABLE_STATUS = 0 order by 1");
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
					alphaSubTabVb.setAlphaSubTab(rs.getString("TABLE_NAME"));
					alphaSubTabVb.setDescription(rs.getString("TABLE_NAME"));
					return alphaSubTabVb;
				}
			};			
			return getJdbcTemplate().query(strQueryAppr.toString(), mapper);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	
	public void setPendingRecordCount(FinAdjRemapsVb objectTemp) {
		final int intKeyFieldsCount = 3;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From FIN_ADJ_REMAPS_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And TPend.ADJ_REFERENCE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getAdjReference());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing pending query");
				int count = getJdbcTemplate().queryForInt(strQueryPend.toString(),objParams);
				objectTemp.setPendingRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

		}
	}
	
	public void setOffsetRecordCount(FinAdjRemapsVb objectTemp) {
		final int intKeyFieldsCount = 3;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From FIN_ADJ_REMAPS TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And TAppr.ADJ_REFERENCE = ?  ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getAdjReference());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setOffsetRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));

		}
	}
	@Override
	public ExceptionCode doRejectRecord(FrlMemoMappingsNewVb vObject)throws RuntimeCustomException {
		FrlMemoMappingsNewVb vObjectlocal = null;
		List<FrlMemoMappingsNewVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = Constants.REJECT;
		vObject.setMaker(getIntCurrentUserId());
		try {
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp.size() != 0){
				vObjectlocal = ((ArrayList<FrlMemoMappingsNewVb>)collTemp).get(0);
				if (deletePendingRecord(vObjectlocal) == 0){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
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
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	
}