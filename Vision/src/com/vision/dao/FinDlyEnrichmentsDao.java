package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyEnrichmentsVb;

public class FinDlyEnrichmentsDao extends AbstractDao<FinDlyEnrichmentsVb> {

	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyEnrichmentsVb finDlyEnrichmentsVb = new FinDlyEnrichmentsVb();
				finDlyEnrichmentsVb.setCountry(rs.getString("COUNTRY"));
				finDlyEnrichmentsVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyEnrichmentsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finDlyEnrichmentsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyEnrichmentsVb.setContractId(rs.getString("CONTRACT_ID"));
				finDlyEnrichmentsVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				finDlyEnrichmentsVb.setVisionGl(rs.getString("VISION_GL"));
				finDlyEnrichmentsVb.setSolId(rs.getString("SOL_ID"));
				finDlyEnrichmentsVb.setTranCcy(rs.getString("TRAN_CCY"));
				finDlyEnrichmentsVb.setTranType(rs.getString("TRAN_TYPE"));
				finDlyEnrichmentsVb.setTranAmt(rs.getString("TRAN_AMT"));
				finDlyEnrichmentsVb.setTranDate(rs.getString("TRAN_DATE"));
				finDlyEnrichmentsVb.setValueDate(rs.getString("VALUE_DATE"));
				finDlyEnrichmentsVb.setFeedDate(rs.getString("FEED_DATE"));
				finDlyEnrichmentsVb.setProduct(rs.getString("PRODUCT"));
				finDlyEnrichmentsVb.setGlTransStatus(rs.getString("GL_TRANS_STATUS"));
				finDlyEnrichmentsVb.setTranId(rs.getString("TRAN_ID"));
				finDlyEnrichmentsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				finDlyEnrichmentsVb.setPartTranSrlNum(rs.getString("PART_TRAN_SRL_NUM"));
				finDlyEnrichmentsVb.setTranParticular(rs.getString("TRAN_PARTICULAR"));
				finDlyEnrichmentsVb.setAcid(rs.getString("ACID"));
				if(rs.getString("IMBALANCE") != null){
					finDlyEnrichmentsVb.setImbalance(rs.getString("IMBALANCE"));
				}else{
					finDlyEnrichmentsVb.setImbalance("");
				}
				finDlyEnrichmentsVb.setPostingCount(rs.getLong("Post_Count"));
				finDlyEnrichmentsVb.setRunStatus(rs.getString("RUN_STATUS"));
				finDlyEnrichmentsVb.setPendingRecordCount(rs.getLong("PEND_POSTCOUNT"));
				return finDlyEnrichmentsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyEnrichmentsVb finDlyEnrichmentsVb = new FinDlyEnrichmentsVb();
				finDlyEnrichmentsVb.setCountry(rs.getString("COUNTRY"));
				finDlyEnrichmentsVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyEnrichmentsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finDlyEnrichmentsVb.setEnrichSeq(rs.getString("ENRICH_SEQ"));
				finDlyEnrichmentsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyEnrichmentsVb.setContractId(rs.getString("CONTRACT_ID"));
				finDlyEnrichmentsVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				finDlyEnrichmentsVb.setVisionGl(rs.getString("VISION_GL"));
				finDlyEnrichmentsVb.setVisionOuc(rs.getString("VISION_OUC"));
				if(rs.getString("COST_CENTER") != null){
					finDlyEnrichmentsVb.setCostCenter(rs.getString("COST_CENTER"));
				}else{
					finDlyEnrichmentsVb.setCostCenter("");
				}
				finDlyEnrichmentsVb.setProfitCenter(rs.getString("PROFIT_CENTER"));
				finDlyEnrichmentsVb.setSchmType(rs.getString("SCHM_TYPE"));
				finDlyEnrichmentsVb.setSolId(rs.getString("SOL_ID"));
				finDlyEnrichmentsVb.setTranCcy(rs.getString("TRAN_CCY"));
				finDlyEnrichmentsVb.setTranType(rs.getString("TRAN_TYPE"));
				finDlyEnrichmentsVb.setTranAmt(rs.getString("TRAN_AMT"));
				finDlyEnrichmentsVb.setTranDate(rs.getString("TRAN_DATE"));
				finDlyEnrichmentsVb.setValueDate(rs.getString("VALUE_DATE"));
				finDlyEnrichmentsVb.setFeedDate(rs.getString("FEED_DATE"));
				finDlyEnrichmentsVb.setProduct(rs.getString("PRODUCT"));
				finDlyEnrichmentsVb.setTranId(rs.getString("TRAN_ID"));
				finDlyEnrichmentsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				finDlyEnrichmentsVb.setPartTranSrlNum(rs.getString("PART_TRAN_SRL_NUM"));
				finDlyEnrichmentsVb.setTranParticular(rs.getString("TRAN_PARTICULAR"));
				finDlyEnrichmentsVb.setAcid(rs.getString("ACID"));
				finDlyEnrichmentsVb.setFdeStatusNT(rs.getInt("FDE_STATUS_NT"));
				finDlyEnrichmentsVb.setFdeStatus(rs.getInt("FDE_STATUS"));
				finDlyEnrichmentsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finDlyEnrichmentsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finDlyEnrichmentsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finDlyEnrichmentsVb.setMaker(rs.getInt("MAKER"));
				finDlyEnrichmentsVb.setVerifier(rs.getInt("VERIFIER"));
				finDlyEnrichmentsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finDlyEnrichmentsVb.setDateCreation(rs.getString("DATE_CREATION"));
				finDlyEnrichmentsVb.setMakerName(rs.getString("MAKER_NAME"));
				finDlyEnrichmentsVb.setVerifierName(rs.getString("VERIFIER_NAME"));
				return finDlyEnrichmentsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperPend(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyEnrichmentsVb finDlyEnrichmentsVb = new FinDlyEnrichmentsVb();
				finDlyEnrichmentsVb.setCountry(rs.getString("COUNTRY"));
				finDlyEnrichmentsVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyEnrichmentsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finDlyEnrichmentsVb.setEnrichSeq(rs.getString("ENRICH_SEQ"));
				finDlyEnrichmentsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyEnrichmentsVb.setContractId(rs.getString("CONTRACT_ID"));
				finDlyEnrichmentsVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				finDlyEnrichmentsVb.setVisionGl(rs.getString("VISION_GL"));
				finDlyEnrichmentsVb.setVisionOuc(rs.getString("VISION_OUC"));
				if(rs.getString("COST_CENTER") != null){
					finDlyEnrichmentsVb.setCostCenter(rs.getString("COST_CENTER"));
				}else{
					finDlyEnrichmentsVb.setCostCenter("");
				}
				finDlyEnrichmentsVb.setProfitCenter(rs.getString("PROFIT_CENTER"));
				finDlyEnrichmentsVb.setSchmType(rs.getString("SCHM_TYPE"));
				finDlyEnrichmentsVb.setSolId(rs.getString("SOL_ID"));
				finDlyEnrichmentsVb.setTranCcy(rs.getString("TRAN_CCY"));
				finDlyEnrichmentsVb.setTranType(rs.getString("TRAN_TYPE"));
				finDlyEnrichmentsVb.setTranAmt(rs.getString("TRAN_AMT"));
				finDlyEnrichmentsVb.setTranDate(rs.getString("TRAN_DATE"));
				finDlyEnrichmentsVb.setValueDate(rs.getString("VALUE_DATE"));
				finDlyEnrichmentsVb.setFeedDate(rs.getString("FEED_DATE"));
				finDlyEnrichmentsVb.setProduct(rs.getString("PRODUCT"));
				finDlyEnrichmentsVb.setTranId(rs.getString("TRAN_ID"));
				finDlyEnrichmentsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				finDlyEnrichmentsVb.setPartTranSrlNum(rs.getString("PART_TRAN_SRL_NUM"));
				finDlyEnrichmentsVb.setTranParticular(rs.getString("TRAN_PARTICULAR"));
				finDlyEnrichmentsVb.setAcid(rs.getString("ACID"));
				finDlyEnrichmentsVb.setFdeStatusNT(rs.getInt("FDE_STATUS_NT"));
				finDlyEnrichmentsVb.setFdeStatus(rs.getInt("FDE_STATUS"));
				finDlyEnrichmentsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finDlyEnrichmentsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finDlyEnrichmentsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finDlyEnrichmentsVb.setMaker(rs.getInt("MAKER"));
				finDlyEnrichmentsVb.setVerifier(rs.getInt("VERIFIER"));
				finDlyEnrichmentsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finDlyEnrichmentsVb.setDateCreation(rs.getString("DATE_CREATION"));
				finDlyEnrichmentsVb.setMakerName(rs.getString("MAKER_NAME"));
				finDlyEnrichmentsVb.setVerifierName(rs.getString("VERIFIER_NAME"));
				finDlyEnrichmentsVb.setNewRecord(false);
				return finDlyEnrichmentsVb;
			}
		};
		return mapper;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinDlyEnrichments";
		serviceDesc = "Fin Dly Enrichments";
		tableName = "FIN_DLY_ENRICHMENTS";
		childTableName = "FIN_DLY_ENRICHMENTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<FinDlyEnrichmentsVb> getQueryResults(FinDlyEnrichmentsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("select TAppr.COUNTRY, TAppr.LE_BOOK, Format(TAppr.TRAN_DATE, 'yyyyMM') YEAR_MONTH, TAppr.CUSTOMER_ID, TAppr.CONTRACT_ID, "+
				"TAppr.OFFICE_ACCOUNT, Format(TAppr.TRAN_DATE, 'dd-MM-yyyy') TRAN_DATE, TAppr.TRAN_ID, TAppr.PART_TRAN_SRL_NUM, "+
				"TAppr.VISION_GL, TAppr.TRAN_CCY, TAppr.TRAN_TYPE, Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE, "+
				"RTRIM(LTRIM(format(TAppr.TRAN_AMT,'N2'))) TRAN_AMT, TAppr.TRAN_PARTICULAR, "+
				"Format(TAppr.FEED_DATE, 'dd-MM-yyyy') FEED_DATE, TAppr.PRODUCT, TAppr.VISION_GL_OLD, TAppr.GL_TRANS_STATUS, "+
				"TAppr.MIS_CURRENCY, TAppr.SOL_ID, TAppr.ACID, POSTCOUNT Post_Count, "+
				"RTRIM(LTRIM(format(T2.TRAN_AMT - TAppr.TRAN_AMT,'N2'))) IMBALANCE, TAppr.RUN_STATUS, " +
				" (select COUNT(1) FROM Fin_Dly_Enrichments_PEND T3 WHERE TAppr.TRAN_ID = T3.TRAN_ID " +
				"	AND TAppr.TRAN_DATE = T3.TRAN_DATE AND TAppr.PART_TRAN_SRL_NUM = T3.PART_TRAN_SRL_NUM AND T3.MAKER = ?) PEND_POSTCOUNT FROM "+
				"ENRICHMENT_MISSING_TRANS_STG TAppr LEFT JOIN "+
				"(select TRAN_ID, TRAN_DATE, PART_TRAN_SRL_NUM, COUNT(1) POSTCOUNT,SUM(TRAN_AMT) TRAN_AMT FROM Fin_Dly_Enrichments WHERE ENRICH_SEQ != 0 "+
				"GROUP BY TRAN_ID, TRAN_DATE, PART_TRAN_SRL_NUM) T2 "+
				"ON TAppr.TRAN_ID = T2.TRAN_ID AND TAppr.TRAN_DATE = T2.TRAN_DATE AND TAppr.PART_TRAN_SRL_NUM = T2.PART_TRAN_SRL_NUM " +
				"LEFT OUTER JOIN STAFF_ID STFID ON (CBA_USER_ID = TAppr.PSTD_USER_ID AND  CBA_USER_ID = TAppr.VFD_USER_ID)  " +
				"AND STAFF_ID != 'NA' LEFT JOIN VISION_USERS VU ON VU.VISION_ID = STFID.STAFF_ID " +
				"WHERE TAppr.RUN_STATUS =  ?");
		StringBuffer strBufPend = new StringBuffer("select TPend.COUNTRY, TPend.LE_BOOK, Format(TPend.TRAN_DATE, 'yyyyMM') YEAR_MONTH, TPend.CUSTOMER_ID, TPend.CONTRACT_ID, "+
				"TPend.OFFICE_ACCOUNT, Format(TPend.TRAN_DATE, 'dd-MM-yyyy') TRAN_DATE, TPend.TRAN_ID, TPend.PART_TRAN_SRL_NUM, "+
				"TPend.VISION_GL, TPend.TRAN_CCY, TPend.TRAN_TYPE, Format(TPend.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE, "+
				"RTRIM(LTRIM(format(TPend.TRAN_AMT,'N2'))) TRAN_AMT, TPend.TRAN_PARTICULAR, "+
				"Format(TPend.FEED_DATE, 'dd-MM-yyyy') FEED_DATE, TPend.PRODUCT, TPend.VISION_GL_OLD, TPend.GL_TRANS_STATUS, "+
				"TPend.MIS_CURRENCY, TPend.SOL_ID, TPend.ACID, POSTCOUNT Post_Count, "+
				"RTRIM(LTRIM(format(T2.TRAN_AMT - TPend.TRAN_AMT,'N2'))) IMBALANCE, TPend.RUN_STATUS,  "+
				" (select COUNT(1) FROM Fin_Dly_Enrichments_PEND T3 WHERE TPend.TRAN_ID = T3.TRAN_ID " +
				"	AND TPend.TRAN_DATE = T3.TRAN_DATE AND TPend.PART_TRAN_SRL_NUM = T3.PART_TRAN_SRL_NUM AND T3.MAKER = ?) PEND_POSTCOUNT FROM "+
				"ENRICHMENT_MISSING_TRANS_STG TPend LEFT JOIN "+
				"(select TRAN_ID, TRAN_DATE, PART_TRAN_SRL_NUM, COUNT(1) POSTCOUNT,SUM(TRAN_AMT) TRAN_AMT FROM Fin_Dly_Enrichments_PEND WHERE ENRICH_SEQ != 0 "+
				"GROUP BY TRAN_ID, TRAN_DATE, PART_TRAN_SRL_NUM) T2 "+
				"ON TPend.TRAN_ID = T2.TRAN_ID AND TPend.TRAN_DATE = T2.TRAN_DATE AND TPend.PART_TRAN_SRL_NUM = T2.PART_TRAN_SRL_NUM  "+
				"LEFT OUTER JOIN STAFF_ID STFID ON (CBA_USER_ID = TPend.PSTD_USER_ID AND  CBA_USER_ID = TPend.VFD_USER_ID)  " +
				"AND STAFF_ID != 'NA' LEFT JOIN VISION_USERS VU ON VU.VISION_ID = STFID.STAFF_ID " +
				"WHERE TPend.RUN_STATUS =  ?");
	
		try
		{
			params.addElement(intCurrentUserId);
			params.addElement(dObj.getRunStatus());
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPend);
			}
			
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CUSTOMER_ID) like ?", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement("%" + dObj.getContractId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CONTRACT_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CONTRACT_ID) like ?", strBufPend);
			}
			//check if the column [OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				params.addElement("%" +  dObj.getOfficeAccount().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.OFFICE_ACCOUNT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OFFICE_ACCOUNT) like ?", strBufPend);
			}
			//check if the column [VISION_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_GL) LIKE ?", strBufPend);
			}
			//check if the column [TRAN_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getTranId()))
			{
				params.addElement("%" + dObj.getTranId() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TRAN_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRAN_ID) LIKE ?", strBufPend);
			}
			//check if the column [SOL_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getSolId()))
			{
				params.addElement("%" + dObj.getSolId() + "%");
				CommonUtils.addToQuery("TAppr.SOL_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOL_ID LIKE ?", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getStartDate()))
			{
				params.addElement(dObj.getStartDate().trim());
				params.addElement(dObj.getEndDate().trim());
				CommonUtils.addToQuery("TAppr.TRAN_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.TRAN_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getTranAmountStart()))
			{
				params.addElement(dObj.getTranAmountStart().trim());
				params.addElement(dObj.getTranAmountEnd().trim());
				CommonUtils.addToQuery("TAppr.TRAN_AMT BETWEEN ? AND ? ", strBufApprove);
				CommonUtils.addToQuery("TPend.TRAN_AMT BETWEEN ? AND ? ", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getPostedUserId()))
			{
				params.addElement("%" + dObj.getPostedUserId().trim()+ "%");
				CommonUtils.addToQuery("UPPER(TAppr.PSTD_USER_ID) LIKE ? ", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PSTD_USER_ID) LIKE ? ", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getVerifiedUserId()))
			{
				params.addElement("%" + dObj.getVerifiedUserId().trim()+ "%");
				CommonUtils.addToQuery("UPPER(TAppr.VFD_USER_ID) LIKE ? ", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VFD_USER_ID) LIKE ? ", strBufPend);
			}
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement(dObj.getUserGroup().trim());
				CommonUtils.addToQuery("USER_GROUP = ? ", strBufApprove);
				CommonUtils.addToQuery("USER_GROUP = ? ", strBufPend);
			}
			dObj.setRecordIndicator(0);
			String orderBy = " Order By TRAN_AMT,TRAN_DATE, TRAN_ID";
			if("N".equalsIgnoreCase(dObj.getRunStatus())){
				return getQueryPopupResults(dObj,new StringBuffer(), strBufPend, new String(), orderBy, params, getQueryPopupMapper());
			}else{
				return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
			}
			
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List getQueryForAdj(FinDlyEnrichmentsVb object) {
		String query="select COUNTRY, LE_BOOK, YEAR_MONTH, ENRICH_SEQ, CONTRACT_ID, CUSTOMER_ID, OFFICE_ACCOUNT, " +
				"VISION_GL, VISION_OUC, COST_CENTER, PROFIT_CENTER, Format(TRAN_DATE, 'dd-MM-yyyy') TRAN_DATE, " +
				"Format(VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE, SCHM_TYPE, Format(FEED_DATE, 'dd-MM-yyyy') FEED_DATE, TRAN_ID, " +
				"PART_TRAN_SRL_NUM, TRAN_CCY, TRAN_TYPE, RTRIM(LTRIM(format(TRAN_AMT,'N2'))) TRAN_AMT, " +
				"TRAN_PARTICULAR, PRODUCT, MIS_CURRENCY, SOL_ID, ACID, " +
				"FDE_STATUS_NT, FDE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " +
				"MAKER, VERIFIER, INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
				"(select USER_NAME FROM VISION_USERS where VISION_ID = TAppr.MAKER) MAKER_NAME," +
				"(select USER_NAME FROM VISION_USERS where VISION_ID = TAppr.VERIFIER) VERIFIER_NAME " +
				"FROM Fin_Dly_Enrichments TAppr " +
				"WHERE TAppr.TRAN_ID = ? AND TAppr.TRAN_DATE = convert(datetime, ?,103) AND TAppr.PART_TRAN_SRL_NUM = ? AND ENRICH_SEQ != 0";
		
		List<FinDlyEnrichmentsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(object.getTranId());
		objParams[1] = new String(object.getTranDate());
		objParams[2] = new String(object.getPartTranSrlNum());
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(query.toString(),objParams,getMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((query == null) ? "strQueryAppr is Null" : query.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public List getQueryForAdjPend(FinDlyEnrichmentsVb object) {
		String query="select COUNTRY, LE_BOOK, YEAR_MONTH, ENRICH_SEQ, CONTRACT_ID, CUSTOMER_ID, OFFICE_ACCOUNT, " +
				"VISION_GL, VISION_OUC, COST_CENTER, PROFIT_CENTER, Format(TRAN_DATE, 'dd-MM-yyyy') TRAN_DATE, " +
				"Format(VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE, SCHM_TYPE, Format(FEED_DATE, 'dd-MM-yyyy') FEED_DATE, TRAN_ID, " +
				"PART_TRAN_SRL_NUM, TRAN_CCY, TRAN_TYPE, RTRIM(LTRIM(format(TRAN_AMT,'N2'))) TRAN_AMT, " +
				"TRAN_PARTICULAR, PRODUCT, MIS_CURRENCY, SOL_ID, ACID, " +
				"FDE_STATUS_NT, FDE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " +
				"MAKER, VERIFIER, INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION," +
				"(select USER_NAME FROM VISION_USERS where VISION_ID = TAppr.MAKER) MAKER_NAME," +
				"(select USER_NAME FROM VISION_USERS where VISION_ID = TAppr.VERIFIER) VERIFIER_NAME  FROM Fin_Dly_Enrichments_PEND TAppr " +
				"WHERE TAppr.TRAN_ID = ? AND TAppr.TRAN_DATE = convert(datetime,?,103) AND TAppr.PART_TRAN_SRL_NUM = ? AND ENRICH_SEQ != 0 ORDER BY ENRICH_SEQ";
		
		List<FinDlyEnrichmentsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(object.getTranId());
		objParams[1] = new String(object.getTranDate());
		objParams[2] = new String(object.getPartTranSrlNum());
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(query.toString(),objParams,getMapperPend());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((query == null) ? "strQueryAppr is Null" : query.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	private long getCountOfPending(FinDlyEnrichmentsVb pPostingVb){
		String query = "select count(1) from FIN_DLY_ENRICHMENTS_PEND WHERE TRAN_ID = ? AND" +
				" TRAN_DATE = CONVERT(datetime,?,103) AND PART_TRAN_SRL_NUM = ? AND COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ?" +
				" AND ENRICH_SEQ = ?";
		Object objParams[] = new Object[7];
		objParams[0] = pPostingVb.getTranId();
		objParams[1] = pPostingVb.getTranDate();
		objParams[2] = pPostingVb.getPartTranSrlNum();
		objParams[3] = pPostingVb.getCountry();
		objParams[4] = pPostingVb.getLeBook();
		objParams[5] = pPostingVb.getYearMonth();
		objParams[6] = pPostingVb.getEnrichSeq();
		return getJdbcTemplate().queryForLong(query, objParams);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode addOrUpdatePORecords(ArrayList<FinDlyEnrichmentsVb> pPOObjects){
		ExceptionCode exceptionCode  = null;
		FinDlyEnrichmentsVb vObject = new FinDlyEnrichmentsVb();
		setServiceDefaults();
		strCurrentOperation = "Save";
		try
		{	
			for(FinDlyEnrichmentsVb lTmpPostingVb:pPOObjects){
				lTmpPostingVb.setMaker(intCurrentUserId);
				lTmpPostingVb.setFdeStatusNT(101);
				lTmpPostingVb.setRecordIndicatorNt(7);
				lTmpPostingVb.setRecordIndicator(0);
				lTmpPostingVb.setFdeStatus(30);
				lTmpPostingVb.setInternalStatus(0);
				if(lTmpPostingVb.getProfitCenter().equalsIgnoreCase("null"))
					lTmpPostingVb.setProfitCenter("");
				if(getCountOfPending(lTmpPostingVb) <= 0){
					retVal = doInsertionPend(lTmpPostingVb);
				}else{
					retVal = doUpdatePend(lTmpPostingVb);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				exceptionCode = CommonUtils.getResultObject(getServiceDesc(), Constants.SUCCESSFUL_OPERATION, strCurrentOperation, "");
				exceptionCode.setOtherInfo(vObject);
			}
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(vObject);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode deletePORecords(FinDlyEnrichmentsVb pPOObjects){
		ExceptionCode exceptionCode  = null;
		setServiceDefaults();
		strCurrentOperation = "Delete";
		try
		{	
			retVal = deletePendingRecord(pPOObjects);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = CommonUtils.getResultObject(getServiceDesc(), Constants.SUCCESSFUL_OPERATION, strCurrentOperation, "");
			exceptionCode.setOtherInfo(pPOObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((pPOObjects==null)? "vObject is Null":pPOObjects.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(pPOObjects);
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(pPOObjects);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			exceptionCode.setOtherInfo(pPOObjects);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected int deletePendingRecord(FinDlyEnrichmentsVb vObject){
		String query = "Delete From Fin_Dly_Enrichments_PEND" +
				" WHERE COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ENRICH_SEQ = ? " +
				" AND TRAN_ID = ? AND PART_TRAN_SRL_NUM = ? AND TRAN_DATE= convert(datetime,?,103)";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getYearMonth(),vObject.getEnrichSeq(),
				vObject.getTranId(), vObject.getPartTranSrlNum(), vObject.getTranDate()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(FinDlyEnrichmentsVb vObject){
		String query = "Insert Into Fin_Dly_Enrichments_PEND (COUNTRY, LE_BOOK, YEAR_MONTH, ENRICH_SEQ, CONTRACT_ID, " +
				"CUSTOMER_ID, OFFICE_ACCOUNT, VISION_GL, VISION_OUC, COST_CENTER, PROFIT_CENTER, TRAN_DATE, VALUE_DATE, SCHM_TYPE, FEED_DATE, " +
				"TRAN_ID, PART_TRAN_SRL_NUM, TRAN_CCY, TRAN_TYPE, TRAN_AMT, TRAN_PARTICULAR, PRODUCT, MIS_CURRENCY, SOL_ID, ACID, FDE_STATUS_NT, " +
				"FDE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?,?,?,?,?,?,?,?,?,?,?,CONVERT(date, ?, 103),CONVERT(date, ?, 103),?,CONVERT(date, ?, 103),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getYearMonth(),vObject.getEnrichSeq(),vObject.getContractId(),
				vObject.getCustomerId(),vObject.getOfficeAccount(),vObject.getVisionGl(),vObject.getVisionOuc(),vObject.getCostCenter(),vObject.getProfitCenter(),
				vObject.getTranDate(),vObject.getValueDate(),vObject.getSchmType(),vObject.getFeedDate(),vObject.getTranId(),
				vObject.getPartTranSrlNum(),vObject.getTranCcy(),vObject.getTranType(),vObject.getTranAmt(),vObject.getTranParticular(),
				vObject.getProduct(),vObject.getMisCurrency(),vObject.getSolId(),vObject.getAcid(),vObject.getFdeStatusNT(),vObject.getFdeStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(FinDlyEnrichmentsVb vObject){
		String query = "Update Fin_Dly_Enrichments_PEND SET CONTRACT_ID = ?, " +
				" CUSTOMER_ID = ?, VISION_GL = ?, VISION_OUC = ?, COST_CENTER = ?, PROFIT_CENTER = ?, SCHM_TYPE = ?, " +
				" TRAN_AMT = ?, TRAN_PARTICULAR = ?, " +
				" FDE_STATUS  = ?, MAKER = ?, DATE_LAST_MODIFIED =  GetDate()"+
				" WHERE COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND ENRICH_SEQ = ? " +
				" AND TRAN_ID = ? AND PART_TRAN_SRL_NUM = ? AND TRAN_DATE= convert(datetime,?,103)";
		Object[] args = {vObject.getContractId(), vObject.getCustomerId(),vObject.getVisionGl(), vObject.getVisionOuc(), vObject.getCostCenter(),
				vObject.getProfitCenter(), vObject.getSchmType(), vObject.getTranAmt(),vObject.getTranParticular(),
				vObject.getFdeStatus(), vObject.getMaker(),vObject.getCountry(),vObject.getLeBook(),
				vObject.getYearMonth(),vObject.getEnrichSeq(),vObject.getTranId(),vObject.getPartTranSrlNum(),vObject.getTranDate()};  
		return getJdbcTemplate().update(query,args);
	}
	public void getPendingRecordCountByMaker(FinDlyEnrichmentsVb pPostingVb) {
		setServiceDefaults();
		String query = "select count(1) from FIN_DLY_ENRICHMENTS_PEND WHERE TRAN_ID = ? AND" +
		" TRAN_DATE = convert(datetime,?,103) AND PART_TRAN_SRL_NUM = ? AND COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ?" +
		" AND MAKER = ?";
		Object objParams[] = new Object[7];
		objParams[0] = pPostingVb.getTranId();
		objParams[1] = pPostingVb.getTranDate();
		objParams[2] = pPostingVb.getPartTranSrlNum();
		objParams[3] = pPostingVb.getCountry();
		objParams[4] = pPostingVb.getLeBook();
		objParams[5] = pPostingVb.getYearMonth();
		objParams[6] = intCurrentUserId;
		pPostingVb.setPendingRecordCount(getJdbcTemplate().queryForLong(query, objParams));
	}
	public void updateImbalanceAndStatus(FinDlyEnrichmentsVb pPostingVb) {
		setServiceDefaults();
	
		List<FinDlyEnrichmentsVb> collTemp = null;
		String query = "select T1.FDE_STATUS,  RTRIM(LTRIM(format(T2.TRAN_AMT - T1.TRAN_AMT,'N2'))) TRAN_AMT, T2.ENRICH_SEQ   " +
					"FROM FIN_DLY_ENRICHMENTS_PEND T1 LEFT JOIN  " +
					"(select SUM(T2.TRAN_AMT) TRAN_AMT, MAX(T2.ENRICH_SEQ) ENRICH_SEQ,T2.TRAN_ID,T2.COUNTRY,T2.LE_BOOK,T2.YEAR_MONTH,T2.TRAN_DATE,T2.PART_TRAN_SRL_NUM " + 
					"from FIN_DLY_ENRICHMENTS_PEND T2 where " +
					"		T2.ENRICH_SEQ != 0 group by  T2.TRAN_ID, T2.COUNTRY,T2.LE_BOOK,T2.YEAR_MONTH,T2.TRAN_DATE,T2.PART_TRAN_SRL_NUM) T2 " +
					"ON T1.TRAN_ID = T2.TRAN_ID AND T1.COUNTRY = T2.COUNTRY AND T1.LE_BOOK= T2.LE_BOOK " +
					"AND T1.YEAR_MONTH = T2.YEAR_MONTH  AND T1.TRAN_DATE = T2.TRAN_DATE AND T1.PART_TRAN_SRL_NUM = T2.PART_TRAN_SRL_NUM " +
					"WHERE T1.TRAN_ID = ? AND T1.TRAN_DATE = convert(datetime,?,103) AND T1.PART_TRAN_SRL_NUM = ? " +
					"AND T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.YEAR_MONTH = ? AND T1.ENRICH_SEQ = 0 " +
					 "GROUP BY T1.FDE_STATUS, T2.TRAN_AMT, T2.ENRICH_SEQ ,T1.TRAN_TYPE, T1.TRAN_AMT";
		Object objParams[] = new Object[6];
		objParams[0] = pPostingVb.getTranId();
		objParams[1] = pPostingVb.getTranDate();
		objParams[2] = pPostingVb.getPartTranSrlNum();
		objParams[3] = pPostingVb.getCountry();
		objParams[4] = pPostingVb.getLeBook();
		objParams[5] = pPostingVb.getYearMonth();
		RowMapper mapper = new RowMapper() {
	 public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyEnrichmentsVb pPostingVb = new FinDlyEnrichmentsVb();
				pPostingVb.setFdeStatus(rs.getInt("FDE_STATUS"));
				pPostingVb.setTranAmt(rs.getString("TRAN_AMT"));
				pPostingVb.setMaxEnrichSeq(rs.getLong("ENRICH_SEQ"));
				return pPostingVb;
			}
		};
		collTemp = getJdbcTemplate().query(query, objParams, mapper);
		if(collTemp != null && !collTemp.isEmpty()){
			pPostingVb.setImbalance(collTemp.get(0).getTranAmt());
			pPostingVb.setFdeStatus(collTemp.get(0).getFdeStatus());
			pPostingVb.setMaxEnrichSeq(collTemp.get(0).getMaxEnrichSeq());
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode authorize(FinDlyEnrichmentsVb object) {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = "Authorize";
		setServiceDefaults();
		try {                                 
			retVal = (int)getCountOfPending(object);
			// If record already exists in the approved table, reject the addition
			if (retVal != Constants.SUCCESSFUL_OPERATION ){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			CallableStatementCreator creator = new ProcedureAuthorization(object);
			CallableStatementCallback callBack = (CallableStatementCallback)creator;
			FinDlyEnrichmentsVb result = (FinDlyEnrichmentsVb) getJdbcTemplate().execute(creator, callBack);
			
			if(result == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			
			if("E".equalsIgnoreCase(result.getStatus()) || "F".equalsIgnoreCase(result.getStatus())){
				strErrorDesc += result.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(result);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setOtherInfo(result);
			return exceptionCode;
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Authorize.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	class ProcedureAuthorization implements CallableStatementCreator,CallableStatementCallback  {
		private FinDlyEnrichmentsVb vObject = null;
		public ProcedureAuthorization(FinDlyEnrichmentsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call Pr_Auth_Fin_Dly_Enrich(?, ?, ?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getCountry());
	        cs.setString(2, vObject.getLeBook());
        	cs.setString(3, vObject.getYearMonth());
        	cs.setString(4, vObject.getTranId());
        	cs.setString(5, vObject.getPartTranSrlNum());
        	cs.setString(6, vObject.getTranDate());
        	cs.setLong(7, getIntCurrentUserId());//verifier
	        cs.registerOutParameter(8, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(9, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
            vObject.setStatus(cs.getString(8));
            vObject.setErrorMsg(cs.getString(9));
            return vObject;
		}
	}
	public String getVisionBussinessDay(FinDlyEnrichmentsVb vObject) {
		String query = "select RTRIM(LTRIM(format(BUSINESS_DATE,'yyyyMM'))) YEAR_MONTH from VISION_BUSINESS_DAY WHERE COUNTRY= ? AND LE_BOOK= ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook()};
		return (String) getJdbcTemplate().queryForObject(query, args, String.class);
	}
	public void updateEnableCostCenter(FinDlyEnrichmentsVb vObject) {
		String query = "select COUNT(1) from LE_BOOK WHERE COUNTRY= ? AND LE_BOOK= ? AND ? BETWEEN LIABILITY_PL_START  AND LIABILITY_PL_END ";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(), vObject.getVisionGl()};
		if(getJdbcTemplate().queryForLong(query, args) > 0){
			vObject.setEnableCostCenter(true);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void updateActionIdForSelectedRecords(ArrayList<FinDlyEnrichmentsVb> arrPostings, String actionId) {
		setServiceDefaults();
		for(FinDlyEnrichmentsVb pPostingVb:arrPostings){
			if(pPostingVb.isChecked()){
				String query = "UPDATE FIN_DLY_ENRICHMENTS_PEND SET ACTION_ID= ? WHERE TRAN_ID = ? AND" +
				" TRAN_DATE = convert(datetime,?,103) AND PART_TRAN_SRL_NUM = ? ";
				Object objParams[] = new Object[4];
				objParams[0] = actionId;
				objParams[1] = pPostingVb.getTranId();
				objParams[2] = pPostingVb.getTranDate();
				objParams[3] = pPostingVb.getPartTranSrlNum();
				getJdbcTemplate().update(query, objParams);
			}
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode bulkAuthorize(FinDlyEnrichmentsVb object) {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = "Authorize";
		setServiceDefaults();
		try {
			CallableStatementCreator creator = new ProcedureBulkAuthorization(object);
			CallableStatementCallback callBack = (CallableStatementCallback)creator;
			FinDlyEnrichmentsVb result = (FinDlyEnrichmentsVb) getJdbcTemplate().execute(creator, callBack);
			if(result == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equalsIgnoreCase(result.getStatus()) || "F".equalsIgnoreCase(result.getStatus())){
				strErrorDesc += result.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(result);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setOtherInfo(result);
			return exceptionCode;
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Authorize.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	class ProcedureBulkAuthorization implements CallableStatementCreator,CallableStatementCallback  {
		private FinDlyEnrichmentsVb vObject = null;
		public ProcedureBulkAuthorization(FinDlyEnrichmentsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call Pr_Bulk_Auth_Fin_Dly_Enrich(?, ?, ?, ?)}");
        	cs.setString(1, "SC"+getIntCurrentUserId());
        	cs.setLong(2, getIntCurrentUserId());//verifier
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
            vObject.setStatus(cs.getString(3));
            vObject.setErrorMsg(cs.getString(4));
            return vObject;
		}
	}

}
