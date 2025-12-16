package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPContractsVb;

public class DBPContractsDao extends AbstractDao<DBPContractsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsVb dbpContractsVb = new DBPContractsVb();
				dbpContractsVb.setCountry(rs.getString("COUNTRY"));
				dbpContractsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpContractsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpContractsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpContractsVb.setErrorDescription(dbpContractsVb.getErrorDescription().replaceAll("\"", ""));
				dbpContractsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpContractsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPContractsVb dbpContractsVb = new DBPContractsVb();
				dbpContractsVb.setContractSequenceNumber(rst.getString("CONTRACT_SEQUENCE_NUMBER"));
				dbpContractsVb.setCountry(rst.getString("COUNTRY"));
				dbpContractsVb.setLeBook(rst.getString("LE_BOOK"));
				dbpContractsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				dbpContractsVb.setContractId(rst.getString("CONTRACT_ID"));
				dbpContractsVb.setOriginalvalue(rst.getString("ORIGINAL_VALUE"));
				dbpContractsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpContractsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpContractsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpContractsVb.setErrorDescription(dbpContractsVb.getErrorDescription().replaceAll("\"", ""));
				if(rst.getString("ORG_DESCRIPTION")!=null)
					dbpContractsVb.setOriginalvalueDescription(rst.getString("ORG_DESCRIPTION"));
				dbpContractsVb.setStatus(rst.getInt("STATUS"));
				dbpContractsVb.setCustomerName(rst.getString("CUSTOMER_NAME"));				
				return dbpContractsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsVb dbpContractsVb = new DBPContractsVb();
				dbpContractsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpContractsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpContractsVb.setErrorDescription(dbpContractsVb.getErrorDescription().replaceAll("\"", ""));
				dbpContractsVb.setOriginalvalue(rs.getString("ORIGINAL_VALUE"));
				dbpContractsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpContractsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpContractsMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsVb contractsVb = new DBPContractsVb();
				if(rs.getString("CONTRACT_SEQUENCE_NUMBER")!=null)
					contractsVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				if(rs.getString("COUNTRY")!=null)
					contractsVb.setCountry(rs.getString("COUNTRY"));
				if(rs.getString("LE_BOOK")!=null)
					contractsVb.setLeBook(rs.getString("LE_BOOK"));
				if(rs.getString("CUSTOMER_ID")!=null)
					contractsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				if(rs.getString("CONTRACT_ID")!=null)
					contractsVb.setContractId(rs.getString("CONTRACT_ID"));
				contractsVb.setRecordType(rs.getInt("RECORD_TYPE"));
				contractsVb.setSourceId(rs.getInt("SOURCE_ID"));
				if(rs.getString("VISION_OUC")!=null)
					contractsVb.setVisionOuc(rs.getString("VISION_OUC"));
				if(rs.getString("VISION_SBU")!=null)
					contractsVb.setVisionSbu(rs.getString("VISION_SBU"));
				if(rs.getString("ACCOUNT_OFFICER")!=null)
					contractsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				if(rs.getString("ISSUE_ID")!=null)
					contractsVb.setIssueId(rs.getString("ISSUE_ID"));
				if(rs.getString("DEAL_TYPE")!=null)
					contractsVb.setDealType(rs.getString("DEAL_TYPE"));
				if(rs.getString("DEAL_SUB_TYPE")!=null)
					contractsVb.setDealSubType(rs.getString("DEAL_SUB_TYPE"));
				if(rs.getString("START_DATE_1")!=null)
					contractsVb.setStartDate(rs.getString("START_DATE_1"));
				if(rs.getString("MATURITY_DATE_1")!=null)
					contractsVb.setMaturityDate(rs.getString("MATURITY_DATE_1"));
				if(rs.getString("SETTLEMENT_DATE_1")!=null)
					contractsVb.setSettlementDate(rs.getString("SETTLEMENT_DATE_1"));
				if(rs.getString("DAYS_REMAINING_MAT")!=null)
					contractsVb.setDaysRemainingMat(rs.getString("DAYS_REMAINING_MAT"));
				if(rs.getString("DAYS_START_MAT")!=null)
					contractsVb.setDaysStartMat(rs.getString("DAYS_START_MAT"));
				contractsVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				contractsVb.setContractStatus(rs.getInt("CONTRACT_STATUS"));
				if(rs.getString("PRINCIPAL_GL")!=null)
					contractsVb.setPrincipalGl(rs.getString("PRINCIPAL_GL"));
				if(rs.getString("PRINCIPAL_AMOUNT_1")!=null)
					contractsVb.setPrincipalAmt(rs.getString("PRINCIPAL_AMOUNT_1"));
				if(rs.getString("MIS_CURRENCY")!=null)
					contractsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				if(rs.getString("POOL_CODE")!=null)
					contractsVb.setPoolCode(rs.getString("POOL_CODE"));
				if(rs.getString("INTEREST_RATE")!=null)
					contractsVb.setInterestRate(rs.getString("INTEREST_RATE"));
				if(rs.getString("COST_OF_FUNDS_RATE")!=null)
					contractsVb.setCostOfFundsRate(rs.getString("COST_OF_FUNDS_RATE"));
				if(rs.getString("GL_ENRICH_ID")!=null)
					contractsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				contractsVb.setStatus(rs.getInt("STATUS"));
				if(rs.getString("CUSTOMER_NAME")!=null)
					contractsVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				if(rs.getString("OUC_DESCRIPTION")!=null)
					contractsVb.setVisionOucDesc(rs.getString("OUC_DESCRIPTION"));
				if(rs.getString("GL_DESCRIPTION")!=null)
					contractsVb.setPrincipalGlDesc(rs.getString("GL_DESCRIPTION"));
				if(rs.getString("AO_NAME")!=null)
					contractsVb.setAccountOfficerDesc(rs.getString("AO_NAME"));
				return contractsVb;
			}
		};
		return mapper;
	}	
	public List<DBPContractsVb> getQueryPopupResults(DBPContractsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT T3.COUNTRY,T3.LE_BOOK,T1.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = T1.ERROR_CODE) ERROR_DESCRIPTION,COUNT (T1.ERROR_CODE)  AS ERROR_COUNT"+ 
		" FROM CONTRACTS_ERRORS T1 JOIN CONTRACTS T3 on T3.CONTRACT_SEQUENCE_NUMBER = T1.CONTRACT_SEQUENCE_NUMBER ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(T3.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("T3.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(T1.ERROR_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(T1.DBP_STATUS) = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				params.addElement("%" + dObj.getOriginalvalue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(T1.ORIGINAL_VALUE) like ?", strBufApprove);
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
		String groupBy = " GROUP BY  T3.COUNTRY,T3.LE_BOOK,T1.ERROR_CODE ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY COUNTRY,LE_BOOK,ERROR_CODE ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPContractsVb> getQueryResults(DBPContractsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("032-MIS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,A.COUNTRY ,A.LE_BOOK, B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"AND B.ERROR_CODE ='032-MIS'");
		}
		else if ("252".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,A.COUNTRY,"
					+"A.LE_BOOK,(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS C WHERE C.GL_ENRICH_ID = B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND B.ERROR_CODE ='252'");
		}
		else if ("155".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,A.COUNTRY,A.LE_BOOK,(SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES C WHERE C.POOL_CODE=B.ORIGINAL_VALUE AND C.COUNTRY=A.COUNTRY AND C.LE_BOOK=A.LE_BOOK) AS ORG_DESCRIPTION,"
					+"A.CONTRACT_STATUS AS STATUS,(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND B.ERROR_CODE ='155'");
		}
		else if ("170-PGL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,A.COUNTRY ,A.LE_BOOK,"
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND  C.COUNTRY=A.COUNTRY AND C.LE_BOOK=A.LE_BOOK)AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS,(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"AND B.ERROR_CODE ='170-PGL'");
		}
		else if ("074".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,A.COUNTRY ,A.LE_BOOK,"
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND  C.COUNTRY=A.COUNTRY AND C.LE_BOOK=A.LE_BOOK)AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS,(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"AND B.ERROR_CODE ='074'");
		}
		else if ("259".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE," +
					"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,A.COUNTRY ,A.LE_BOOK,"
					+"B.ORIGINAL_VALUE,(SELECT ISSUE_NAME FROM CONTRACT_ISSUES C WHERE C.ISSUE_ID=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS," 
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND B.ERROR_CODE ='259'");
		}
		else if ("223".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,A.COUNTRY ,A.LE_BOOK,"
					+"(SELECT AO_NAME FROM ACCOUNT_OFFICERS C WHERE C.ACCOUNT_OFFICER=B.ORIGINAL_VALUE AND C.COUNTRY=A.COUNTRY AND C.LE_BOOK=A.LE_BOOK) AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME FROM CONTRACTS_ERRORS B "
					+"JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND B.ERROR_CODE ='223'");
		}
		else if ("005-MSU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.CUSTOMER_ID,A.CONTRACT_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,A.COUNTRY ,A.LE_BOOK,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=3) AS ORG_DESCRIPTION,A.CONTRACT_STATUS AS STATUS," 
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME "
					+"FROM CONTRACTS_ERRORS B JOIN CONTRACTS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND B.ERROR_CODE ='005-MSU'");
		}
		else{
			return null;
		}
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry())){
				strBufApprove.append(" AND A.COUNTRY ='"+dObj.getCountry()+"'");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				strBufApprove.append(" AND A.LE_BOOK ='"+dObj.getLeBook()+"'");
			}
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}			
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalvalue()+"%'");
			}
			orderBy =" ORDER BY CONTRACT_SEQUENCE_NUMBER,CUSTOMER_ID ";			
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
		serviceName = "Contracts";
		serviceDesc = "DBP Contracts";
		tableName = "CONTRACTS_ERRORS";
		childTableName = "CONTRACTS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPContractsVb> getQueryResultsForErrors(DBPContractsVb dObj){

		List<DBPContractsVb> collTemp = null;
		String strQuery = new String("SELECT DISTINCT B.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,A.CONTRACT_STATUS AS STATUS FROM CONTRACTS A, CONTRACTS_ERRORS B "
	    	+"WHERE B.CONTRACT_SEQUENCE_NUMBER = '"+dObj.getContractSequenceNumber()+"' AND B.CONTRACT_SEQUENCE_NUMBER=A.CONTRACT_SEQUENCE_NUMBER order by B.ERROR_CODE");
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
	public List<DBPContractsVb> getQueryResultsForContracts(DBPContractsVb dObj){

		List<DBPContractsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,RTRIM(LTRIM(format(A.PRINCIPAL_AMOUNT,'N5'))) AS PRINCIPAL_AMOUNT_1,"
	    	+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=A.CUSTOMER_ID AND CUST.COUNTRY=A.COUNTRY AND CUST.LE_BOOK=A.LE_BOOK) AS CUSTOMER_NAME,"
	    	+"Format(A.MATURITY_DATE,'dd-MM-yyyy') AS MATURITY_DATE_1," 
	    	+"Format(A.START_DATE,'dd-MM-yyyy') AS START_DATE_1," 
	    	+"Format(A.SETTLEMENT_DATE,'dd-MM-yyyy') AS SETTLEMENT_DATE_1,"
	    	+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC=A.VISION_OUC) OUC_DESCRIPTION,"
	    	+"(SELECT GL_DESCRIPTION FROM GL_CODES D WHERE D.VISION_GL=A.PRINCIPAL_GL AND D.COUNTRY=A.COUNTRY AND D.LE_BOOK=A.LE_BOOK) GL_DESCRIPTION,"
	    	+"(SELECT AO_NAME FROM ACCOUNT_OFFICERS E WHERE E.ACCOUNT_OFFICER=A.ACCOUNT_OFFICER AND E.COUNTRY=A.COUNTRY AND E.LE_BOOK=A.LE_BOOK) AO_NAME "
	    	+"FROM CONTRACTS A WHERE A.CONTRACT_SEQUENCE_NUMBER = '"+dObj.getContractSequenceNumber()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpContractsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForContracts Exception :   ");
			return null;
		}
	}	
}
