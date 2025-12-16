package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPContractsLegsVb;

public class DBPContractsLegsDao extends AbstractDao<DBPContractsLegsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsLegsVb dbpContractsLegsVb = new DBPContractsLegsVb();
				dbpContractsLegsVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpContractsLegsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpContractsLegsVb.setErrorDescription(dbpContractsLegsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpContractsLegsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpContractsLegsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPContractsLegsVb dbpContractsLegsVb = new DBPContractsLegsVb();
				dbpContractsLegsVb.setContractSeqNumber(rst.getString("CONTRACT_SEQUENCE_NUMBER"));
				dbpContractsLegsVb.setLegIndicator(rst.getString("LEG_INDICATOR"));
				dbpContractsLegsVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				dbpContractsLegsVb.setContractId(rst.getString("CONTRACT_ID"));
				dbpContractsLegsVb.setCustomerName(rst.getString("CUSTOMER_NAME"));
				dbpContractsLegsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpContractsLegsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpContractsLegsVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpContractsLegsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpContractsLegsVb.setErrorDescription(dbpContractsLegsVb.getErrorDescription().replaceAll("\"", ""));
				}
				if(rst.getString("ORG_DESCRIPTION")!=null)
					dbpContractsLegsVb.setOriginalValueDescription(rst.getString("ORG_DESCRIPTION"));				
				return dbpContractsLegsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsLegsVb dbpContractsLegsVb = new DBPContractsLegsVb();
				dbpContractsLegsVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpContractsLegsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpContractsLegsVb.setErrorDescription(dbpContractsLegsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpContractsLegsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpContractsLegsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpContractsLegsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpContractLegsMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsLegsVb contractLegsVb = new DBPContractsLegsVb();
				if(rs.getString("CONTRACT_SEQUENCE_NUMBER")!=null)
					contractLegsVb.setContractSeqNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				if(rs.getString("LEG_INDICATOR")!=null)
					contractLegsVb.setLegIndicator(rs.getString("LEG_INDICATOR"));
				if(rs.getString("NOMINAL_VALUE_FCY")!=null)
					contractLegsVb.setNominalValueFcy(rs.getString("NOMINAL_VALUE_FCY"));
				if(rs.getString("NOMINAL_VALUE_LCY")!=null)
					contractLegsVb.setNominalValueLcy(rs.getString("NOMINAL_VALUE_LCY"));
				if(rs.getString("LEG_MATURITY_DATE_1")!=null)
					contractLegsVb.setLegMaturityDate(rs.getString("LEG_MATURITY_DATE_1"));
				if(rs.getString("CURRENCY")!=null)
					contractLegsVb.setCurrency(rs.getString("CURRENCY"));
				if(rs.getString("NEXT_REPRICING_DATE_1")!=null)
					contractLegsVb.setNextRepricingDate(rs.getString("NEXT_REPRICING_DATE_1"));
				contractLegsVb.setFixedFloatingIndAt(rs.getInt("FIXED_FLOATING_IND_AT"));
				if(rs.getString("FIXED_FLOATING_IND")!=null)
					contractLegsVb.setFixedFloatingInd(rs.getString("FIXED_FLOATING_IND"));
				contractLegsVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				contractLegsVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				contractLegsVb.setRepricingFrequencyAt(rs.getInt("REPRICING_FREQUENCY_AT"));
				if(rs.getString("REPRICING_FREQUENCY")!=null)
					contractLegsVb.setRepricingFrequency(rs.getString("REPRICING_FREQUENCY"));
				if(rs.getString("LEG_INTEREST_RATE")!=null)
					contractLegsVb.setLegInterestRate(rs.getString("LEG_INTEREST_RATE"));
				if(rs.getString("COUPON_RATE")!=null)
					contractLegsVb.setCouponRate(rs.getString("COUPON_RATE"));
				contractLegsVb.setBillingCycleNt(rs.getInt("BILLING_CYCLE_NT"));
				contractLegsVb.setIntPaymentFrequency(rs.getInt("INT_PAYMENT_FREQUENCY"));
				if(rs.getString("SPOT_RATE_CCY_BOUGHT_SOLD")!=null)
					contractLegsVb.setSpotRateCcyBoughtSold(rs.getString("SPOT_RATE_CCY_BOUGHT_SOLD"));
				contractLegsVb.setLegTypeAt(rs.getInt("LEG_TYPE_AT"));
				if(rs.getString("LEG_TYPE")!=null)
					contractLegsVb.setLegType(rs.getString("LEG_TYPE"));
				if(rs.getString("CCY_OTHER_LEG")!=null)
					contractLegsVb.setCcyOtherLeg(rs.getString("CCY_OTHER_LEG"));
				return contractLegsVb;
			}
		};
		return mapper;
	}	
	public List<DBPContractsLegsVb> getQueryPopupResults(DBPContractsLegsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,"+
			" COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM CONTRACT_LEGS_ERRORS A ");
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
		String groupBy = " GROUP BY A.ERROR_CODE ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY  ERROR_CODE";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPContractsLegsVb> getQueryResults(DBPContractsLegsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("005-FFI".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER ,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=90) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='005-FFI'");
		}else if ("008-INB".equalsIgnoreCase(dObj.getErrorCode())){
			
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE convert(varchar,C.NUM_SUB_TAB)=B.ORIGINAL_VALUE AND C.NUM_TAB=6) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='008-INB'");
		}else if ("005-RPF".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=91) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='005-RPF'");

		}else if ("008-IPF".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE convert(varchar,C.NUM_SUB_TAB)=B.ORIGINAL_VALUE AND C.NUM_TAB=61) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='008-IPF'");

		}else if ("005-LTY".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=92) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='005-LTY'");

		}else if ("032".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='032'");
		}else if ("032-COL".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.CONTRACT_SEQUENCE_NUMBER,A.LEG_INDICATOR,F.CONTRACT_ID ,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_LEGS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER	"
					+"JOIN CONTRACT_LEGS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER AND A.LEG_INDICATOR=B.LEG_INDICATOR "
					+"WHERE B.ERROR_CODE ='032-COL'");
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
			orderBy =" ORDER BY CONTRACT_SEQUENCE_NUMBER ,LEG_INDICATOR,CONTRACT_ID ";			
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
		serviceName = "ContractsLegs";
		serviceDesc = "DBP Contracts Legs";
		tableName = "CONTRACTS_LEGS_ERRORS";
		childTableName = "CONTRACTS_LEGS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	public List<DBPContractsLegsVb> getQueryResultsForErrors(DBPContractsLegsVb dObj){

		List<DBPContractsLegsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION FROM CONTRACT_LEGS_ERRORS A,CONTRACT_LEGS B"+
			" WHERE B.CONTRACT_SEQUENCE_NUMBER = A.CONTRACT_SEQUENCE_NUMBER AND B.LEG_INDICATOR=A.LEG_INDICATOR"+
			" AND A.CONTRACT_SEQUENCE_NUMBER = '"+dObj.getContractSeqNumber()+"' AND A.LEG_INDICATOR='"+dObj.getLegIndicator()+"' order by A.ERROR_CODE");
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
	public List<DBPContractsLegsVb> getQueryResultsForContractLegs(DBPContractsLegsVb dObj){

		List<DBPContractsLegsVb> collTemp = null;
		String strQuery = new String("SELECT A.*, Format(A.LEG_MATURITY_DATE,'dd-MM-yyyy') AS LEG_MATURITY_DATE_1,Format(A.NEXT_REPRICING_DATE,'dd-MM-yyyy') AS  NEXT_REPRICING_DATE_1"+
		" FROM CONTRACT_LEGS A"+ 
 		" WHERE A.CONTRACT_SEQUENCE_NUMBER='"+dObj.getContractSeqNumber()+"' AND A.LEG_INDICATOR='"+dObj.getLegIndicator()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpContractLegsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForContractLegs Exception :   ");
			return null;
		}
	}	
}