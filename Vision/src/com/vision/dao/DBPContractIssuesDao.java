package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPContractIssuesVb;

public class DBPContractIssuesDao extends AbstractDao<DBPContractIssuesVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractIssuesVb dbpContractsIssuesVb = new DBPContractIssuesVb();
				dbpContractsIssuesVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpContractsIssuesVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpContractsIssuesVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpContractsIssuesVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpContractsIssuesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPContractIssuesVb dbpContractsIssuesVb = new DBPContractIssuesVb();
				dbpContractsIssuesVb.setIssueId(rst.getString("ID"));
				dbpContractsIssuesVb.setIssueCcy(rst.getString("NAME"));
				dbpContractsIssuesVb.setIssueName(rst.getString("ISSUE_NAME"));
				dbpContractsIssuesVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpContractsIssuesVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpContractsIssuesVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpContractsIssuesVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpContractsIssuesVb.setOriginalValueDescription(rst.getString("ORG_DESCRIPTION"));				
				return dbpContractsIssuesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractIssuesVb dbpContractsIssuesVb = new DBPContractIssuesVb();
				dbpContractsIssuesVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpContractsIssuesVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpContractsIssuesVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpContractsIssuesVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpContractsIssuesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpContractIssuesMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractIssuesVb contractIssuesVb = new DBPContractIssuesVb();
				contractIssuesVb.setIssueId(rs.getString("ISSUE_ID"));
				contractIssuesVb.setIssueCcy(rs.getString("ISSUE_CCY"));
				contractIssuesVb.setNextCouponDate(rs.getString("NEXT_COUPON_DATE_1"));
				contractIssuesVb.setCouponRate(rs.getString("COUPON_RATE_1"));
				contractIssuesVb.setCouponFrequencyAt(rs.getInt("COUPON_FREQUENCY_AT"));
				contractIssuesVb.setCouponFrequency(rs.getString("COUPON_FREQUENCY"));
				contractIssuesVb.setIssueDate(rs.getString("ISSUE_DATE_1"));
				contractIssuesVb.setIssueType(rs.getString("ISSUE_TYPE"));
				contractIssuesVb.setIssueCategoryAt(rs.getInt("ISSUE_CATEGORY_AT"));
				contractIssuesVb.setIssueCategory(rs.getString("ISSUE_CATEGORY"));
				contractIssuesVb.setIssueShortName(rs.getString("ISSUE_SHORT_NAME"));
				contractIssuesVb.setIssueName(rs.getString("ISSUE_NAME"));
				contractIssuesVb.setIssuerCode(rs.getString("ISSUER_CODE"));
				contractIssuesVb.setIssueMaturityDate(rs.getString("ISSUE_MATURITY_DATE_1"));
				contractIssuesVb.setQuotedUnquotedAt(rs.getInt("QUOTED_UNQUOTED_AT"));
				contractIssuesVb.setQuotedUnquoted(rs.getString("QUOTED_UNQUOTED"));
				contractIssuesVb.setIssuePortfolioTypeAt(rs.getInt("ISSUE_PORTFOLIO_TYPE_AT"));
				contractIssuesVb.setIssuePortfolioType(rs.getString("ISSUE_PORTFOLIO_TYPE"));
				contractIssuesVb.setIssueGovtNongovAt(rs.getInt("ISSUE_GOVT_NONGOV_AT"));
				contractIssuesVb.setIssueGovtNongov(rs.getString("ISSUE_GOVT_NONGOV"));
				contractIssuesVb.setIssueMarketTypeAt(rs.getInt("ISSUE_MARKET_TYPE_AT"));
				contractIssuesVb.setIssueMarketType(rs.getString("ISSUE_MARKET_TYPE"));
				contractIssuesVb.setGuarantor(rs.getString("GUARANTOR"));
				contractIssuesVb.setCouponIndexAt(rs.getInt("COUPON_INDEX_AT"));
				contractIssuesVb.setCouponIndex(rs.getString("COUPON_INDEX"));
				contractIssuesVb.setLastCouponDate(rs.getString("LAST_COUPON_DATE_1"));
				contractIssuesVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				contractIssuesVb.setAccrualBasis(rs.getInt("ACCRUAL_BASIS"));
				contractIssuesVb.setYieldBasis(rs.getString("YIELD_BASIS"));
				contractIssuesVb.setIssueAttribute1At(rs.getInt("ISSUE_ATTRIBUTE_1_AT"));
				contractIssuesVb.setIssueAttribute1(rs.getString("ISSUE_ATTRIBUTE_1"));
				contractIssuesVb.setIssueAttribute2At(rs.getInt("ISSUE_ATTRIBUTE_2_AT"));
				contractIssuesVb.setIssueAttribute2(rs.getString("ISSUE_ATTRIBUTE_2"));
				return contractIssuesVb;
			}
		};
		return mapper;
	}	
	public List<DBPContractIssuesVb> getQueryPopupResults(DBPContractIssuesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
			" COUNT(A.ERROR_CODE)  AS ERROR_COUNT FROM  CONTRACT_ISSUES_ERRORS A ");
		try{
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ERROR_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				params.addElement("%" + dObj.getOriginalValue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ORIGINAL_VALUE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(A.DBP_STATUS) = ?", strBufApprove);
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
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY  ERROR_CODE,DBP_STATUS";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPContractIssuesVb> getQueryResults(DBPContractIssuesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("005-CFR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE," 
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=81) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-CFR'");
		}
		else if ("005-ISS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=98) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-ISS'");

		}
		else if ("005-ISC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=82) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-ISC'");
		}
		else if ("005-QUQ".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=83) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-QUQ'");
		}
		else if ("005-IPT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=84) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-IPT'");

		}
		else if ("005-IGN".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=85) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-IGN'");

		}
		else if ("005-IMT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=86) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-IMT'");
			
		}
		else if ("005-CIN".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=87) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-CIN'");
		}
		else if ("008-ACB".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY  AS NAME,A.ISSUE_NAME,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=6) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON B.ISSUE_ID=A.ISSUE_ID AND B.ISSUE_CCY=A.ISSUE_CCY "
					+"WHERE B.ERROR_CODE ='008-ACB'");
		}
		else if ("008-YLB".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY  AS NAME,A.ISSUE_NAME,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=6) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON B.ISSUE_ID=A.ISSUE_ID AND B.ISSUE_CCY=A.ISSUE_CCY "
					+"WHERE B.ERROR_CODE ='008-YLB'");
		}
		else if ("005-IA1".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=88) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-IA1'");
		}
		else if ("005-IA2".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID AS ID,A.ISSUE_CCY AS NAME,A.ISSUE_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=89) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON A.ISSUE_ID=B.ISSUE_ID AND "
					+"A.ISSUE_CCY=B.ISSUE_CCY WHERE B.ERROR_CODE ='005-IA2'");

		}
		else if ("032-ISS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ISSUE_ID  AS ID,A.ISSUE_CCY  AS NAME,A.ISSUE_NAME,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_ISSUES_ERRORS B JOIN CONTRACT_ISSUES A ON B.ISSUE_ID=A.ISSUE_ID AND B.ISSUE_CCY=A.ISSUE_CCY "
					+"WHERE B.ERROR_CODE ='032-ISS'");
			
		}else{
			return null;
		}
		try
		{
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}			
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalValue()+"%'");
			}
			orderBy =" ORDER BY ID ,NAME,ISSUE_NAME ";			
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
		serviceName = "ContractsIssues";
		serviceDesc = "DBP Contracts Issues";
		tableName = "CONTRACTS_ISSUES__ERRORS";
		childTableName = "CONTRACTS_ISSUES__ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPContractIssuesVb> getQueryResultsForErrors(DBPContractIssuesVb dObj){

		List<DBPContractIssuesVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION  FROM CONTRACT_ISSUES_ERRORS A,CONTRACT_ISSUES B"+
			" WHERE B.ISSUE_ID = A.ISSUE_ID AND B.ISSUE_CCY=A.ISSUE_CCY"+
			" AND A.ISSUE_ID = '"+dObj.getIssueId()+"' AND A.ISSUE_CCY='"+dObj.getIssueCcy()+"' order by A.ERROR_CODE");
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
	public List<DBPContractIssuesVb> getQueryResultsForContractIssues(DBPContractIssuesVb dObj){

		List<DBPContractIssuesVb> collTemp = null;
		String strQuery = new String("SELECT A.*,RTRIM(LTRIM(format(A.COUPON_RATE,'N7'))) AS COUPON_RATE_1, Format(A.ISSUE_DATE,'dd-MM-yyyy') AS ISSUE_DATE_1," +
		"Format(A.ISSUE_MATURITY_DATE,'dd-MM-yyyy') AS ISSUE_MATURITY_DATE_1," +
		"Format(A.LAST_COUPON_DATE,'dd-MM-yyyy') AS LAST_COUPON_DATE_1," +
		"Format(A.NEXT_COUPON_DATE,'dd-MM-yyyy') AS NEXT_COUPON_DATE_1"+
		" FROM CONTRACT_ISSUES A"+ 
 		" WHERE A.ISSUE_ID='"+dObj.getIssueId()+"' AND A.ISSUE_CCY='"+dObj.getIssueCcy()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpContractIssuesMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForContractLegs Exception :   ");
			return null;
		}
	}	
}