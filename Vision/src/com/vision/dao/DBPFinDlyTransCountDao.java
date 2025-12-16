package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPFinDlyTransCountVb;

public class DBPFinDlyTransCountDao extends AbstractDao<DBPFinDlyTransCountVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinDlyTransCountVb dbpFinDlyTransCountVb = new DBPFinDlyTransCountVb();
				dbpFinDlyTransCountVb.setCountry(rs.getString("COUNTRY"));
				dbpFinDlyTransCountVb.setLeBook(rs.getString("LE_BOOK"));
				dbpFinDlyTransCountVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				dbpFinDlyTransCountVb.setContractId(rs.getString("CONTRACT_ID"));
				dbpFinDlyTransCountVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpFinDlyTransCountVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpFinDlyTransCountVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpFinDlyTransCountVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpFinDlyTransCountVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPFinDlyTransCountVb dbpFinDlyTransCountVb = new DBPFinDlyTransCountVb();
				dbpFinDlyTransCountVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				dbpFinDlyTransCountVb.setVisionGl(rst.getString("VISION_GL"));
				dbpFinDlyTransCountVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				dbpFinDlyTransCountVb.setValueDate(rst.getString("VALUE_DATE"));
				dbpFinDlyTransCountVb.setBusinessDate(rst.getString("BUSINESS_DATE"));
				dbpFinDlyTransCountVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpFinDlyTransCountVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpFinDlyTransCountVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpFinDlyTransCountVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpFinDlyTransCountVb.setCountry(rst.getString("COUNTRY"));
				dbpFinDlyTransCountVb.setLeBook(rst.getString("LE_BOOK"));
				dbpFinDlyTransCountVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				dbpFinDlyTransCountVb.setContractId(rst.getString("CONTRACT_ID"));
				dbpFinDlyTransCountVb.setSourceId(rst.getInt("SOURCE_ID"));
				dbpFinDlyTransCountVb.setTransactionCode(rst.getString("TRANSACTION_CODE"));
				dbpFinDlyTransCountVb.setChannel(rst.getString("TRANSACTION_CHANNEL"));
				
				dbpFinDlyTransCountVb.setProcessOuc(rst.getString("PROCESS_OUC"));
				dbpFinDlyTransCountVb.setCurrency(rst.getString("CURRENCY"));
				dbpFinDlyTransCountVb.setTransCountCr(rst.getString("TRANS_COUNT_CR"));
				dbpFinDlyTransCountVb.setTransCountDr(rst.getString("TRANS_COUNT_DR"));
				dbpFinDlyTransCountVb.setTransFailure(rst.getString("TRANS_FAILURE"));
				dbpFinDlyTransCountVb.setTransVolumeCr(rst.getString("TRANS_VOLUME_CR"));
				dbpFinDlyTransCountVb.setTransVolumeDr(rst.getString("TRANS_VOLUME_DR"));
				if(rst.getString("ORG_DESCRIPTION")!= null){
					dbpFinDlyTransCountVb.setOriginalValueDescription((rst.getString("ORG_DESCRIPTION")));
				}else{
					dbpFinDlyTransCountVb.setOriginalValueDescription("");
				}		
				return dbpFinDlyTransCountVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinDlyTransCountVb dbpFinDlyTransCountVb = new DBPFinDlyTransCountVb();
				dbpFinDlyTransCountVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpFinDlyTransCountVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpFinDlyTransCountVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpFinDlyTransCountVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpFinDlyTransCountVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpFinDlyTransCount(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinDlyTransCountVb finDlyTransCountVb = new DBPFinDlyTransCountVb();
				finDlyTransCountVb.setCountry(rs.getString("COUNTRY"));
				finDlyTransCountVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyTransCountVb.setCurrency(rs.getString("CURRENCY"));
				finDlyTransCountVb.setSourceId(rs.getInt("SOURCE_ID"));
				finDlyTransCountVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				finDlyTransCountVb.setChannelAt(rs.getInt("TRANSACTION_CHANNEL_AT"));
				finDlyTransCountVb.setChannel(rs.getString("TRANSACTION_CHANNEL"));
				finDlyTransCountVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
				finDlyTransCountVb.setTransCountCr(rs.getString("TRANS_COUNT_CR"));
				finDlyTransCountVb.setTransCountDr(rs.getString("TRANS_COUNT_DR"));
				finDlyTransCountVb.setTransFailure(rs.getString("TRANS_FAILURE"));
				finDlyTransCountVb.setProcessOuc(rs.getString("PROCESS_OUC"));
				finDlyTransCountVb.setTransactionCode(rs.getString("TRANSACTION_CODE"));
				finDlyTransCountVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyTransCountVb.setContractId(rs.getString("CONTRACT_ID"));
				finDlyTransCountVb.setTransVolumeCr(rs.getString("TRANS_VOLUME_CR"));
				finDlyTransCountVb.setTransVolumeDr(rs.getString("TRANS_VOLUME_DR"));
				finDlyTransCountVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				finDlyTransCountVb.setVisionGl(rs.getString("VISION_GL"));
				finDlyTransCountVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				finDlyTransCountVb.setValueDate(rs.getString("VALUE_DATE"));
				return finDlyTransCountVb;
			}
		};
		return mapper;
	}
	public List<DBPFinDlyTransCountVb> getQueryPopupResults(DBPFinDlyTransCountVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,A.COUNTRY,A.LE_BOOK,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_DESCRIPTION,A.DBP_STATUS,COUNT(A.ERROR_CODE) AS ERROR_COUNT"+ 
					" FROM  FIN_DLY_TRANS_COUNT_ERRORS A INNER JOIN ERROR_CODES B ON"+
				  " A.ERROR_CODE = B.ERROR_CODE ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("A.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ERROR_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.CUSTOMER_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement("%" + dObj.getContractId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.CONTRACT_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(A.DBP_STATUS) = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				params.addElement("%" + dObj.getOriginalValue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ORIGINAL_VALUE) like ?", strBufApprove);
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
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE, B.ERROR_DESCRIPTION, A.COUNTRY, A.LE_BOOK, A.CUSTOMER_ID, A.CONTRACT_ID ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY COUNTRY, LE_BOOK, ERROR_CODE, ERROR_DESCRIPTION, CUSTOMER_ID, CONTRACT_ID,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPFinDlyTransCountVb> getQueryResults(DBPFinDlyTransCountVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("074".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer(" SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE," +
					" A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR," +
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, " +
					" C.CUSTOMER_NAME AS ORG_DESCRIPTION," +
					" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+ 
					" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+
					" LEFT JOIN CUSTOMERS C ON B.ORIGINAL_VALUE = C.CUSTOMER_ID AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK"+
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+ 
					" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
					" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE " +
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+ 	
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE AND B.ERROR_CODE ='074'");
		}
		else if ("257-ACC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"+ 
					" '' AS ORG_DESCRIPTION," +
					" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+
					" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+ 
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.CONTRACT_ID=A.CONTRACT_ID AND"+ 
					" B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
					" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					" AND B.ERROR_CODE ='257-ACC'");
		}
		else if ("008-SID".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("	SELECT DISTINCT (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID  AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK)  AS CUSTOMER_NAME,"+
					" C.NUM_SUBTAB_DESCRIPTION AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE"+
					" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+ 
					" LEFT JOIN NUM_SUB_TAB C ON B.ORIGINAL_VALUE = C.NUM_SUB_TAB AND C.NUM_TAB=23"+ 
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.CONTRACT_ID=A.CONTRACT_ID AND"+ 
					" B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
					" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					" AND B.ERROR_CODE ='008-SID'");
		}
		else if ("375".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"+ 
					" C.TRANS_CODE_DESCRIPTION AS ORG_DESCRIPTION,"+
					" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+ 
					" FROM  FIN_DLY_TRANS_COUNT_ERRORS B"+ 
					" LEFT JOIN TRANSACTION_CODES C ON B.ORIGINAL_VALUE=C.TRANSACTION_CODE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK"+
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID " +
					" AND B.TRANSACTION_CODE=A.TRANSACTION_CODE  AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					" AND B.ERROR_CODE ='375'");

		}
		else if ("005-TRC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"+
					" C.ALPHA_SUBTAB_DESCRIPTION AS ORG_DESCRIPTION,"+
					" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+
					" FROM FIN_DLY_TRANS_COUNT_ERRORS B "+
					" LEFT JOIN ALPHA_SUB_TAB C ON B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=251"+
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+
					" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID "+ 
					" AND B.TRANSACTION_CODE=A.TRANSACTION_CODE AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL"+ 
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					" WHERE B.ERROR_CODE ='005-TRC'");
			
		}
		else if ("032".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					 " A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"+ 
					 " C.CCY_DESCRIPTION AS ORG_DESCRIPTION,"+
					 " (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+
					 " FROM FIN_DLY_TRANS_COUNT_ERRORS B "+
					 " LEFT JOIN CURRENCIES C ON C.CURRENCY=B.ORIGINAL_VALUE"+
					 " JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+
					 " AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE "+
					 " AND B.GL_ENRICH_ID  = A.GL_ENRICH_ID AND B.OFFICE_ACCOUNT = A.OFFICE_ACCOUNT AND B.VISION_GL= A.VISION_GL AND B.VALUE_DATE = A.VALUE_DATE"+
					 " AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					 " AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					 " JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					 " JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					 " AND B.ERROR_CODE ='032'");
		}
		else if ("252".equalsIgnoreCase(dObj.getErrorCode()))
			{
				strBufApprove  = new StringBuffer(" SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID," +
						" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
						" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, " +
						" C.CUSTOMER_NAME AS ORG_DESCRIPTION," +
						" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+ 
						" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+
						" LEFT JOIN CUSTOMERS C ON B.ORIGINAL_VALUE = C.CUSTOMER_ID AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK"+
						" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+ 
						" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
						" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE " +
						" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+ 	
						" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
						" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE AND B.ERROR_CODE ='252'");
		}
		else if ("671".equalsIgnoreCase(dObj.getErrorCode()))
			{
				strBufApprove  = new StringBuffer(" SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID," +
						" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
						" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, " +
						" C.CUSTOMER_NAME AS ORG_DESCRIPTION," +
						" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+ 
						" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+
						" LEFT JOIN CUSTOMERS C ON B.ORIGINAL_VALUE = C.CUSTOMER_ID AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK"+
						" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+ 
						" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
						" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE " +
						" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+ 	
						" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
						" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE AND B.ERROR_CODE ='671'");
		}
		else if ("170".equalsIgnoreCase(dObj.getErrorCode()))
			{
				strBufApprove  = new StringBuffer(" SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID," +
						" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
						" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, " +
						" C.CUSTOMER_NAME AS ORG_DESCRIPTION," +
						" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+ 
						" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+
						" LEFT JOIN CUSTOMERS C ON B.ORIGINAL_VALUE = C.CUSTOMER_ID AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK"+
						" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+ 
						" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
						" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE " +
						" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+ 	
						" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
						" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE AND B.ERROR_CODE ='170'");
		}
		else if ("617".equalsIgnoreCase(dObj.getErrorCode()))
			{
				strBufApprove  = new StringBuffer(" SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID," +
						" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
						" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, " +
						" C.CUSTOMER_NAME AS ORG_DESCRIPTION," +
						" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+ 
						" FROM FIN_DLY_TRANS_COUNT_ERRORS B"+
						" LEFT JOIN CUSTOMERS C ON B.ORIGINAL_VALUE = C.CUSTOMER_ID AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK"+
						" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+ 
						" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID AND B.TRANSACTION_CODE=A.TRANSACTION_CODE"+
						" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL AND A.BUSINESS_DATE = B.BUSINESS_DATE " +
						" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+ 	
						" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
						" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE AND B.ERROR_CODE ='617'");
				
		}
		else if ("005-TCH".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"+
					" C.ALPHA_SUBTAB_DESCRIPTION AS ORG_DESCRIPTION,"+
					" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+
					" FROM FIN_DLY_TRANS_COUNT_ERRORS B "+
					" LEFT JOIN ALPHA_SUB_TAB C ON B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=251"+
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+
					" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID "+ 
					" AND B.TRANSACTION_CODE=A.TRANSACTION_CODE AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL"+ 
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					" WHERE B.ERROR_CODE ='005-TCH'");
		}
		else if ("005-TCD".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.COUNTRY,B.LE_BOOK, Format(A.BUSINESS_DATE,'dd-MM-yyyy') AS BUSINESS_DATE,A.CUSTOMER_ID,A.CONTRACT_ID,A.SOURCE_ID,"+
					" A.PROCESS_OUC,A.CURRENCY,A.TRANS_COUNT_CR,A.TRANS_COUNT_DR,A.TRANS_FAILURE,A.TRANS_VOLUME_CR,A.TRANS_VOLUME_DR,"+
					" A.GL_ENRICH_ID, A.OFFICE_ACCOUNT, A.VISION_GL, Format(A.VALUE_DATE,'dd-MM-yyyy') AS VALUE_DATE,A.TRANSACTION_CODE,A.TRANSACTION_CHANNEL,B.ERROR_CODE,E.ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"+
					" C.ALPHA_SUBTAB_DESCRIPTION AS ORG_DESCRIPTION,"+
					" (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID=A.CUSTOMER_ID AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME"+
					" FROM FIN_DLY_TRANS_COUNT_ERRORS B "+
					" LEFT JOIN ALPHA_SUB_TAB C ON B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=251"+
					" JOIN FIN_DLY_TRANS_COUNT A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK"+
					" AND B.CONTRACT_ID=A.CONTRACT_ID AND B.CUSTOMER_ID=A.CUSTOMER_ID "+ 
					" AND B.TRANSACTION_CODE=A.TRANSACTION_CODE AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
					" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
					" AND B.TRANSACTION_CHANNEL=A.TRANSACTION_CHANNEL"+ 
					" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
					" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
					" WHERE B.ERROR_CODE ='005-TCD'");
		}
		else{
			return null;
		}
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry())){
				strBufApprove.append(" AND B.COUNTRY ='"+dObj.getCountry()+"'");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				strBufApprove.append(" AND B.LE_BOOK ='"+dObj.getLeBook()+"'");
			}
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}
			if (ValidationUtil.isValid(dObj.getCustomerId())){
				strBufApprove.append(" AND B.CUSTOMER_ID ='"+dObj.getCustomerId()+"'");
			}
			if (ValidationUtil.isValid(dObj.getContractId())){
				strBufApprove.append(" AND B.CONTRACT_ID ='"+dObj.getContractId()+"'");
			}
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalValue()+"%'");
			}
			orderBy =" ORDER BY COUNTRY,LE_BOOK,BUSINESS_DATE,CUSTOMER_ID,CONTRACT_ID,SOURCE_ID,TRANSACTION_CODE, TRANSACTION_CHANNEL ";			
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinDlyTransCount";
		serviceDesc = "DBP Fin Dly Trans Count";
		tableName = "FIN_DLY_TRANS_COUNT_ERRORS";
		childTableName = "FIN_DLY_TRANS_COUNT_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPFinDlyTransCountVb> getQueryResultsForErrors(DBPFinDlyTransCountVb dObj){

		List<DBPFinDlyTransCountVb> collTemp = null;
		String strQuery = new String("SELECT B.*,C.ERROR_DESCRIPTION FROM FIN_DLY_TRANS_COUNT A,FIN_DLY_TRANS_COUNT_ERRORS B,ERROR_CODES C"+ 
	    			" WHERE A.COUNTRY='"+dObj.getCountry()+"' AND A.LE_BOOK='"+dObj.getLeBook()+"' AND A.TRANSACTION_CODE='"+dObj.getTransactionCode()+"' AND A.CONTRACT_ID='"+dObj.getContractId()+"' AND A.CUSTOMER_ID='"+dObj.getCustomerId()+"'"+
	    			" AND Format(A.BUSINESS_DATE,'dd-MM-yyyy')='"+dObj.getBusinessDate()+"'"+ 
	    			" AND Format(A.VALUE_DATE,'dd-MM-yyyy')='"+dObj.getValueDate()+"'"+
	    			" AND A.TRANSACTION_CHANNEL='"+dObj.getChannel()+"' AND A.SOURCE_ID='"+dObj.getSourceId()+"'"+
	    		 	" AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND A.TRANSACTION_CODE = B.TRANSACTION_CODE AND A.CONTRACT_ID=B.CONTRACT_ID AND A.CUSTOMER_ID=B.CUSTOMER_ID"+
	    			" AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
	    	     	" AND A.TRANSACTION_CHANNEL=B.TRANSACTION_CHANNEL"+
	    		 	" AND B.ERROR_CODE=C.ERROR_CODE" +
	    		 	" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpErrorMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForErrors Exception :   ");
			return null;
		}
	}
	public List<DBPFinDlyTransCountVb> getQueryResultsForFinDlyTransCount(DBPFinDlyTransCountVb dObj){

		List<DBPFinDlyTransCountVb> collTemp = null;
		String strQuery = new String("SELECT A.COUNTRY, A.LE_BOOK, Format(A.BUSINESS_DATE, 'dd-MM-yyyy') AS BUSINESS_DATE, Format(A.VALUE_DATE, 'dd-MM-yyyy') AS VALUE_DATE, A.CUSTOMER_ID, A.CONTRACT_ID, A.OFFICE_ACCOUNT, A.VISION_GL, SOURCE_ID_NT, SOURCE_ID, A.PROCESS_OUC, A.TRANSACTION_CODE, A.GL_ENRICH_ID, A.TRANSACTION_CHANNEL_AT, A.TRANSACTION_CHANNEL, CURRENCY, TRANS_VOLUME_DR, TRANS_VOLUME_CR, TRANS_COUNT_CR, TRANS_COUNT_DR, TRANS_FAILURE, DATE_LAST_MODIFIED, DATE_CREATION"+
	    		" FROM FIN_DLY_TRANS_COUNT A,FIN_DLY_TRANS_COUNT_ERRORS B "+
	    		" WHERE A.COUNTRY='"+dObj.getCountry()+"' AND A.LE_BOOK='"+dObj.getLeBook()+"' AND A.TRANSACTION_CODE='"+dObj.getTransactionCode()+"'	AND A.CONTRACT_ID='"+dObj.getContractId()+"' AND A.CUSTOMER_ID='"+dObj.getCustomerId()+"'"+
	    		" AND Format(A.BUSINESS_DATE,'dd-MM-yyyy')='"+dObj.getBusinessDate()+"'"+
	    		" AND Format(A.VALUE_DATE,'dd-MM-yyyy')='"+dObj.getValueDate()+"'"+
	    		" AND A.TRANSACTION_CHANNEL='"+dObj.getChannel()+"' AND A.SOURCE_ID='"+dObj.getSourceId()+"'"+
	    		" AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND A.TRANSACTION_CODE = B.TRANSACTION_CODE AND A.CONTRACT_ID=B.CONTRACT_ID AND A.CUSTOMER_ID=B.CUSTOMER_ID"+
	    		" AND A.BUSINESS_DATE = B.BUSINESS_DATE "+
	    	    " AND A.TRANSACTION_CHANNEL=B.TRANSACTION_CHANNEL "+
	    		" AND A.VALUE_DATE=B.VALUE_DATE AND A.OFFICE_ACCOUNT = B.OFFICE_ACCOUNT AND A.VISION_GL = B.VISION_GL AND A.PROCESS_OUC = B.PROCESS_OUC AND A.GL_ENRICH_ID = B.GL_ENRICH_ID");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpFinDlyTransCount());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForMergeTable Exception :   ");
			return null;
		}
	}
}