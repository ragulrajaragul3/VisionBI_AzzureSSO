package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPFinDlyHeadersVb;

public class DBPFinDlyHeadersDao extends AbstractDao<DBPFinDlyHeadersVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinDlyHeadersVb dbpMergeTableErrorsVb = new DBPFinDlyHeadersVb();
				dbpMergeTableErrorsVb.setCountry(rs.getString("COUNTRY"));
				dbpMergeTableErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpMergeTableErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpMergeTableErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpMergeTableErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpMergeTableErrorsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPFinDlyHeadersVb dbpMergeTableErrorsVb = new DBPFinDlyHeadersVb();
				dbpMergeTableErrorsVb.setSequenceFd(rst.getString("SEQUENCE_FD"));
				dbpMergeTableErrorsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				dbpMergeTableErrorsVb.setCustomerName(rst.getString("NAME"));
				dbpMergeTableErrorsVb.setYearMonth(rst.getString("YEAR_MONTH"));
				dbpMergeTableErrorsVb.setContractId(rst.getString("CONTRACT_ID"));
				dbpMergeTableErrorsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpMergeTableErrorsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpMergeTableErrorsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpMergeTableErrorsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpMergeTableErrorsVb.setCountry(rst.getString("COUNTRY"));
				dbpMergeTableErrorsVb.setLeBook(rst.getString("LE_BOOK"));
				if(rst.getString("ORG_DESCRIPTION")!= null){
					dbpMergeTableErrorsVb.setOriginalValueDescription((rst.getString("ORG_DESCRIPTION")));
				}else{
					dbpMergeTableErrorsVb.setOriginalValueDescription("");
				}
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinDlyHeadersVb dbpMergeTableErrorsVb = new DBPFinDlyHeadersVb();
				dbpMergeTableErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpMergeTableErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				if(rs.getString("ORIGINAL_VALUE")!= null){
					dbpMergeTableErrorsVb.setOriginalValue((rs.getString("ORIGINAL_VALUE")));
				}else{
					dbpMergeTableErrorsVb.setOriginalValue("");
				}
				dbpMergeTableErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpFinDlyHeaders(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinDlyHeadersVb dbpMergeTableErrorsVb = new DBPFinDlyHeadersVb();
				dbpMergeTableErrorsVb.setCountry(rs.getString("COUNTRY"));
				dbpMergeTableErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpMergeTableErrorsVb.setYearMonth(rs.getString("YEAR_MONTH"));
				dbpMergeTableErrorsVb.setSequenceFd(rs.getString("SEQUENCE_FD"));
				dbpMergeTableErrorsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				dbpMergeTableErrorsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				dbpMergeTableErrorsVb.setContractId(rs.getString("CONTRACT_ID"));
				dbpMergeTableErrorsVb.setBsGl(rs.getString("BS_GL"));
				dbpMergeTableErrorsVb.setBsGlDes(rs.getString("BSGL_DESC"));
				dbpMergeTableErrorsVb.setPlGl(rs.getString("PL_GL"));
				dbpMergeTableErrorsVb.setPlGlDes(rs.getString("PLGL_DESC"));
				dbpMergeTableErrorsVb.setVisionOuc(rs.getString("VISION_OUC"));
				dbpMergeTableErrorsVb.setVisionSbu(rs.getString("VISION_SBU"));
				dbpMergeTableErrorsVb.setCostCenter(rs.getString("COST_CENTER"));
				dbpMergeTableErrorsVb.setCurrency(rs.getString("CURRENCY"));
				dbpMergeTableErrorsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				dbpMergeTableErrorsVb.setAccountOfficerName(rs.getString("ACCOUNT_OFFICER_NAME"));
				dbpMergeTableErrorsVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				dbpMergeTableErrorsVb.setCreditLine(rs.getString("CREDIT_LINE"));
				dbpMergeTableErrorsVb.setPoolCode(rs.getString("POOL_CODE"));
				dbpMergeTableErrorsVb.setSourceId(rs.getInt("SOURCE_ID"));
				dbpMergeTableErrorsVb.setRecordType(rs.getInt("RECORD_TYPE"));
				dbpMergeTableErrorsVb.setOriginalOuc(rs.getString("ORIGINAL_OUC"));
				if(rs.getString("FINANCIAL_ATTRIBUTE_1")!= null){
					dbpMergeTableErrorsVb.setFinancialAttribute1((rs.getString("FINANCIAL_ATTRIBUTE_1")));
				}else{
					dbpMergeTableErrorsVb.setFinancialAttribute1("");
				}
				if(rs.getString("FINANCIAL_ATTRIBUTE_2")!= null){
					dbpMergeTableErrorsVb.setFinancialAttribute2((rs.getString("FINANCIAL_ATTRIBUTE_2")));
				}else{
					dbpMergeTableErrorsVb.setFinancialAttribute2("");
				}
				if(rs.getString("FINANCIAL_ATTRIBUTE_3")!= null){
					dbpMergeTableErrorsVb.setFinancialAttribute3((rs.getString("FINANCIAL_ATTRIBUTE_3")));
				}else{
					dbpMergeTableErrorsVb.setFinancialAttribute3("");
				}
				dbpMergeTableErrorsVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}	
	public List<DBPFinDlyHeadersVb> getQueryPopupResults(DBPFinDlyHeadersVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.COUNTRY,A.LE_BOOK,A.ERROR_CODE,"+
				"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
				" COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM FIN_DLY_HEADERS_ERRORS A ");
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
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement(dObj.getBsGl());
				CommonUtils.addToQuery("A.BS_GL = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ERROR_CODE) like ?", strBufApprove);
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
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE,A.COUNTRY,A.LE_BOOK ";
		strBufApprove.append(groupBy);
		String orderBy = "  ORDER BY  COUNTRY,LE_BOOK,ERROR_CODE,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPFinDlyHeadersVb> getQueryResults(DBPFinDlyHeadersVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("628".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD  ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CS WHERE CS.CUSTOMER_ID=A.CUSTOMER_ID AND CS.COUNTRY=A.COUNTRY AND CS.LE_BOOK=A.LE_BOOK ) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE, (SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC = B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON B.SEQUENCE_FD=A.SEQUENCE_FD AND B.YEAR_MONTH=A.YEAR_MONTH AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='628'");
		}else if ("074-CUS".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD  ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=B.ORIGINAL_VALUE AND CST.COUNTRY=B.COUNTRY AND CST.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='074-CUS'");
		}else if ("252".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS C WHERE C.GL_ENRICH_ID = B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='252'");
		}else if ("257-ACC".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,'' AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='257-ACC'");
		}else if ("170-BSGL".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='170-BSGL'");
		}else if ("170-PLGL".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD  ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='170-PLGL'");
		}else if ("032-MIS".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='032-MIS'");
		}else if ("155".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"A.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES C WHERE C.POOL_CODE = B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='155'");
		}else if ("008-SID".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE C.NUM_SUB_TAB = B.ORIGINAL_VALUE AND C.NUM_TAB=23) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='008-SID'");
		}else if ("005-MSU".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB = B.ORIGINAL_VALUE AND C.ALPHA_TAB=3) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='005-MSU'");
		}else if ("008-RCT".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE C.NUM_SUB_TAB = B.ORIGINAL_VALUE AND C.NUM_TAB=22) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='008-RCT'");
			
		}else if ("223".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT AO_NAME FROM ACCOUNT_OFFICERS C WHERE  C.ACCOUNT_OFFICER = B.ORIGINAL_VALUE AND C.COUNTRY=A.COUNTRY AND C.LE_BOOK=A.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='223'");
			
		}else if ("617-OOU".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE  C.VISION_OUC=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='617-OOU'");
			
		}else if ("671".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FD ,A.CUSTOMER_ID,(SELECT CUSTOMER_NAME FROM CUSTOMERS CST WHERE CST.CUSTOMER_ID=A.CUSTOMER_ID AND CST.COUNTRY=A.COUNTRY AND CST.LE_BOOK=A.LE_BOOK) AS NAME,"
					+"B.YEAR_MONTH,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"'' AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK "
					+"FROM FIN_DLY_HEADERS_ERRORS B JOIN FIN_DLY_HEADERS A ON A.SEQUENCE_FD=B.SEQUENCE_FD AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='671'");
			
		}else{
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
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalValue()+"%'");
			}
			/*if ("155".equalsIgnoreCase(dObj.getErrorCode()))
				orderBy = " ORDER BY YEAR_MONTH,SEQUENCE_FD ,CUSTOMER_ID ,CONTRACT_ID ";
			else*/
				orderBy =" ORDER BY YEAR_MONTH,SEQUENCE_FD ,CUSTOMER_ID ,CONTRACT_ID ";			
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
		serviceName = "FinDlyHeaders";
		serviceDesc = "DBP Fin Dly Headers";
		tableName = "FIN_DLY_HEADERS_ERRORS";
		childTableName = "FIN_DLY_HEADERS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	public List<DBPFinDlyHeadersVb> getQueryResultsForErrors(DBPFinDlyHeadersVb dObj){

		List<DBPFinDlyHeadersVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION FROM FIN_DLY_HEADERS_ERRORS A,FIN_DLY_HEADERS B"+
		" WHERE B.YEAR_MONTH=A.YEAR_MONTH AND B.SEQUENCE_FD=A.SEQUENCE_FD AND B.COUNTRY = A.COUNTRY AND B.LE_BOOK =A.LE_BOOK"+
		" AND A.YEAR_MONTH='"+dObj.getYearMonth()+"' AND A.SEQUENCE_FD='"+dObj.getSequenceFd()+"' AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK ='"+dObj.getLeBook()+"' order by A.ERROR_CODE");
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
	public List<DBPFinDlyHeadersVb> getQueryResultsForFinDlyHeaders(DBPFinDlyHeadersVb dObj){

		List<DBPFinDlyHeadersVb> collTemp = null;
		String strQuery = new String("SELECT TAPPR.COUNTRY," +
		" TAPPR.LE_BOOK, TAPPR.YEAR_MONTH, TAPPR.SEQUENCE_FD," +
		" TAPPR.CUSTOMER_ID, TAPPR.GL_ENRICH_ID, TAPPR.CONTRACT_ID," +
		" TAPPR.BS_GL,(SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TAPPR.BS_GL AND COUNTRY = TAPPR.COUNTRY AND LE_BOOK = TAPPR.LE_BOOK) AS BSGL_DESC ,TAPPR.PL_GL,(SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TAPPR.PL_GL AND COUNTRY = TAPPR.COUNTRY AND LE_BOOK = TAPPR.LE_BOOK) AS PLGL_DESC, TAPPR.VISION_OUC," +
		" TAPPR.VISION_SBU_AT, TAPPR.VISION_SBU, TAPPR.COST_CENTER," +
		" TAPPR.CURRENCY, TAPPR.MIS_CURRENCY,TAPPR.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY= TAPPR.COUNTRY AND LE_BOOK =TAPPR.LE_BOOK AND ACCOUNT_OFFICER = TAPPR.ACCOUNT_OFFICER)AS ACCOUNT_OFFICER_NAME, " +
		" TAPPR.ACCRUAL_STATUS_NT," +
		" TAPPR.ACCRUAL_STATUS, TAPPR.CREDIT_LINE, TAPPR.POOL_CODE," +
		" TAPPR.SOURCE_ID_NT, TAPPR.SOURCE_ID, TAPPR.RECORD_TYPE_NT," +
		" TAPPR.RECORD_TYPE, TAPPR.ORIGINAL_OUC, TAPPR.FINANCIAL_ATTRIBUTE_1," +
		" TAPPR.FINANCIAL_ATTRIBUTE_2, TAPPR.FINANCIAL_ATTRIBUTE_3,TAPPR.OFFICE_ACCOUNT" +
		" FROM FIN_DLY_HEADERS TAPPR " + 
		" WHERE TAPPR.COUNTRY = '"+dObj.getCountry()+"' AND TAPPR.LE_BOOK = '"+dObj.getLeBook()+"' " +
		"AND TAPPR.YEAR_MONTH = '"+dObj.getYearMonth()+"' AND TAPPR.SEQUENCE_FD = '"+dObj.getSequenceFd()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpFinDlyHeaders());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForMergeTable Exception :   ");
			return null;
		}
	}	
}
