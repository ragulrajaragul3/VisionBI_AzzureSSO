package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPContractsExtrasVb;

public class DBPContractsExtrasDao extends AbstractDao<DBPContractsExtrasVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsExtrasVb dbpContractsExtrasVb = new DBPContractsExtrasVb();
				dbpContractsExtrasVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpContractsExtrasVb.setDbpStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpContractsExtrasVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpContractsExtrasVb.setErrorDescription(dbpContractsExtrasVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpContractsExtrasVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpContractsExtrasVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPContractsExtrasVb dbpContractsExtrasVb = new DBPContractsExtrasVb();
				dbpContractsExtrasVb.setContractSeqNumber(rst.getString("ID"));
				dbpContractsExtrasVb.setContractId(rst.getString("NAME"));
				dbpContractsExtrasVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				dbpContractsExtrasVb.setCustomerName(rst.getString("CUSTOMER_NAME"));
				dbpContractsExtrasVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpContractsExtrasVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpContractsExtrasVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpContractsExtrasVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpContractsExtrasVb.setErrorDescription(dbpContractsExtrasVb.getErrorDescription().replaceAll("\"", ""));
				}
				if(rst.getString("ORG_DESCRIPTION")!=null)
					dbpContractsExtrasVb.setOriginalValueDescription(rst.getString("ORG_DESCRIPTION"));
				return dbpContractsExtrasVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsExtrasVb dbpContractsExtrasVb = new DBPContractsExtrasVb();
				dbpContractsExtrasVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpContractsExtrasVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpContractsExtrasVb.setErrorDescription(dbpContractsExtrasVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpContractsExtrasVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpContractsExtrasVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpContractsExtrasVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpContractIssuesMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPContractsExtrasVb contractExtrasVb = new DBPContractsExtrasVb();
				if(rs.getString("CONTRACT_SEQUENCE_NUMBER")!=null)
					contractExtrasVb.setContractSeqNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				if(rs.getString("NUMBER_OF_UNITS")!=null)
					contractExtrasVb.setNumberOfUnits(rs.getString("NUMBER_OF_UNITS"));
				if(rs.getString("STRIKE_PRICE")!=null)
					contractExtrasVb.setStrikePrice(rs.getString("STRIKE_PRICE"));
				if(rs.getString("VEGA")!=null)
					contractExtrasVb.setVega(rs.getString("VEGA"));
				if(rs.getString("GAMMA")!=null)
					contractExtrasVb.setGamma(rs.getString("GAMMA"));
				if(rs.getString("DELTA")!=null)
					contractExtrasVb.setDelta(rs.getString("DELTA"));
				if(rs.getString("OPTION_TYPE")!=null)
					contractExtrasVb.setOptionType(rs.getString("OPTION_TYPE"));
				if(rs.getString("PUT_CALL_IND")!=null)
					contractExtrasVb.setPutCallInd(rs.getString("PUT_CALL_IND"));
				if(rs.getString("HEDGE_TRADING_IND")!=null)
					contractExtrasVb.setHedgeTradingInd(rs.getString("HEDGE_TRADING_IND"));
				if(rs.getString("PORTFOLIO_TYPE")!=null)
					contractExtrasVb.setPortfolioType(rs.getString("PORTFOLIO_TYPE"));
				if(rs.getString("VOLATILITY_INDEX_BASKET")!=null)
					contractExtrasVb.setVolatilityIndexBasket(rs.getString("VOLATILITY_INDEX_BASKET"));
				if(rs.getString("UNDLY_VOL_INDEX_BASKET")!=null)
					contractExtrasVb.setUndlyVolIndexBasket(rs.getString("UNDLY_VOL_INDEX_BASKET"));
				if(rs.getString("UNDERLYING")!=null)
					contractExtrasVb.setUnderlying(rs.getString("UNDERLYING"));
				if(rs.getString("TRADE_REF_NO")!=null)
					contractExtrasVb.setTradeRefNo(rs.getString("TRADE_REF_NO"));
				if(rs.getString("TRADE_PRODUCT_STATUS")!=null)
					contractExtrasVb.setTradeProductStatus(rs.getString("TRADE_PRODUCT_STATUS"));
				if(rs.getString("OPTION_DESCRIPTION")!=null)
					contractExtrasVb.setOptionDescription(rs.getString("OPTION_DESCRIPTION"));
				if(rs.getString("TRADER_ID")!=null)
					contractExtrasVb.setTraderId(rs.getString("TRADER_ID"));
				if(rs.getString("PURPOSE")!=null)
					contractExtrasVb.setPurpose(rs.getString("PURPOSE"));
				if(rs.getString("UNDERLYING_MATURITY_DATE1")!=null)
					contractExtrasVb.setUnderlyingMaturityDate(rs.getString("UNDERLYING_MATURITY_DATE1"));
				if(rs.getString("UNDERLYING_START_DATE1")!=null)
					contractExtrasVb.setUnderlyingStartDate(rs.getString("UNDERLYING_START_DATE1"));
				if(rs.getString("YIELD")!=null)
					contractExtrasVb.setYield(rs.getString("YIELD"));
				if(rs.getString("HEDGE_P_AND_L")!=null)
					contractExtrasVb.setHedgePAndL(rs.getString("HEDGE_P_AND_L"));
				if(rs.getString("AGENT")!=null)
					contractExtrasVb.setAgent(rs.getString("AGENT"));
				if(rs.getString("COMMISSSON_CCY")!=null)
					contractExtrasVb.setCommisssonCcy(rs.getString("COMMISSSON_CCY"));
				if(rs.getString("CASH_COLLATERAL_PERCENTAGE")!=null)
					contractExtrasVb.setCashCollateralPercentage(rs.getString("CASH_COLLATERAL_PERCENTAGE"));
				if(rs.getString("COMMISSION_PERCENTAGE")!=null)
					contractExtrasVb.setCommissionPercentage(rs.getString("COMMISSION_PERCENTAGE"));
				if(rs.getString("CURRENT_ACCOUNT_NO")!=null)
					contractExtrasVb.setCurrentAccountNo(rs.getString("CURRENT_ACCOUNT_NO"));
				if(rs.getString("EXTENSION_DATE1")!=null)
					contractExtrasVb.setExtensionDate(rs.getString("EXTENSION_DATE1"));
				if(rs.getString("LAST_NEGOTIATION_DATE1")!=null)
					contractExtrasVb.setLastNegotiationDate(rs.getString("LAST_NEGOTIATION_DATE1"));
				if(rs.getString("BENEFICIARY")!=null)
					contractExtrasVb.setBeneficiary(rs.getString("BENEFICIARY"));
				if(rs.getString("CREDIT_LINE")!=null)
					contractExtrasVb.setCreditLine(rs.getString("CREDIT_LINE"));
				if(rs.getString("GUARANTOR_CREDIT_LINE")!=null)
					contractExtrasVb.setGuarantorCreditLine(rs.getString("GUARANTOR_CREDIT_LINE"));
				if(rs.getString("GUARANTOR_CUSTOMER_ID")!=null)
					contractExtrasVb.setGuarantorCustomerId(rs.getString("GUARANTOR_CUSTOMER_ID"));
				if(rs.getString("BORROWER_CATEGORY_CODE")!=null)
					contractExtrasVb.setBorrowerCategoryCode(rs.getString("BORROWER_CATEGORY_CODE"));
				if(rs.getString("PURPOSE_OF_ADVANCE")!=null)
					contractExtrasVb.setPurposeOfAdvance(rs.getString("PURPOSE_OF_ADVANCE"));
				if(rs.getString("TYPE_OF_ADVANCE")!=null)
					contractExtrasVb.setTypeOfAdvance(rs.getString("TYPE_OF_ADVANCE"));
				if(rs.getString("NATURE_OF_ADVANCE")!=null)
					contractExtrasVb.setNatureOfAdvance(rs.getString("NATURE_OF_ADVANCE"));
				if(rs.getString("GUARANTEE_COVER_CODE")!=null)
					contractExtrasVb.setGuaranteeCoverCode(rs.getString("GUARANTEE_COVER_CODE"));
				if(rs.getString("PERFORMANCE_CLASS")!=null)
					contractExtrasVb.setPerformanceClass(rs.getString("PERFORMANCE_CLASS"));
				if(rs.getString("LCY_EQUIV_INCEPTION")!=null)
					contractExtrasVb.setLcyEquivInception(rs.getString("LCY_EQUIV_INCEPTION"));
				if(rs.getString("EXCHANGE_RATE")!=null)
					contractExtrasVb.setExchangeRate(rs.getString("EXCHANGE_RATE"));
				if(rs.getString("OPTION_EXERCISE_DATE1")!=null)
					contractExtrasVb.setOptionExerciseDate(rs.getString("OPTION_EXERCISE_DATE1"));
				if(rs.getString("FUTURES_MARKET_PRICE")!=null)
					contractExtrasVb.setFuturesMarketPrice(rs.getString("FUTURES_MARKET_PRICE"));
				if(rs.getString("FUTURES_COST_PRICE")!=null)
					contractExtrasVb.setFuturesCostPrice(rs.getString("FUTURES_COST_PRICE"));
				if(rs.getString("FUT_VAR_MARGIN")!=null)
					contractExtrasVb.setFutVarMargin(rs.getString("FUT_VAR_MARGIN"));
				if(rs.getString("CONTRACT_ATTRIBUTE_1")!=null)
					contractExtrasVb.setContractAttribute1(rs.getString("CONTRACT_ATTRIBUTE_1"));
				if(rs.getString("CONTRACT_ATTRIBUTE_2")!=null)
					contractExtrasVb.setContractAttribute2(rs.getString("CONTRACT_ATTRIBUTE_2"));
				if(rs.getString("CONTRACT_ATTRIBUTE_3")!=null)
					contractExtrasVb.setContractAttribute3(rs.getString("CONTRACT_ATTRIBUTE_3"));
				return contractExtrasVb;
			}
		};
		return mapper;
	}	
	public List<DBPContractsExtrasVb> getQueryPopupResults(DBPContractsExtrasVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
			" COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM CONTRACT_EXTRAS_ERRORS A ");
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
		String orderBy = " ORDER BY ERROR_CODE,DBP_STATUS";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPContractsExtrasVb> getQueryResults(DBPContractsExtrasVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("005-OPT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=93) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-OPT'");
		}else if ("005-PCI".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=94) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-PCI'");
			
		}else if ("005-HTI".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=95) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-HTI'");
			
		}else if ("005-PFT".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=96) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-PFT'");
			
		}else if ("005-CA1".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=31) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-CA1'");

		}else if ("005-CA2".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=32) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-CA2'");
			
		}else if ("005-CA3".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID, "
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME, "
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE D.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND D.ALPHA_TAB=33) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='005-CA3'");
			
		}else if ("074-AGN".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=B.ORIGINAL_VALUE AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER WHERE B.ERROR_CODE ='074-AGN'");
		}else if ("074-GCB".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=B.ORIGINAL_VALUE AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER WHERE B.ERROR_CODE ='074-GCB'");

		}else if ("074-BEN".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=B.ORIGINAL_VALUE AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER WHERE B.ERROR_CODE ='074-BEN'");
		}else if ("032-COM".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS, B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='032-COM'");
		}else if ("256-CAN".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ACCOUNT_NAME FROM ACCOUNTS C WHERE C.ACCOUNT_NO=B.ORIGINAL_VALUE AND C.COUNTRY=F.COUNTRY AND C.LE_BOOK=F.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='256-CAN'");
			
		}else if ("253".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,'' AS ORG_DESCRIPTION FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='253'");
			
		}else if ("253-GLN".equalsIgnoreCase(dObj.getErrorCode())){
			
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.CONTRACT_SEQUENCE_NUMBER  AS ID,F.CONTRACT_ID AS NAME,F.CUSTOMER_ID,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS CUST WHERE CUST.CUSTOMER_ID=F.CUSTOMER_ID AND CUST.COUNTRY=F.COUNTRY AND CUST.LE_BOOK=F.LE_BOOK) AS CUSTOMER_NAME,"
					+"B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,'' AS ORG_DESCRIPTION FROM CONTRACT_EXTRAS_ERRORS B JOIN CONTRACTS F ON F.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER JOIN CONTRACT_EXTRAS A ON A.CONTRACT_SEQUENCE_NUMBER=B.CONTRACT_SEQUENCE_NUMBER "
					+"WHERE B.ERROR_CODE ='253-GLN'");
			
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
			orderBy =" ORDER BY ID ";			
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
		serviceName = "ContractsExtras";
		serviceDesc = "DBP Contracts Extras";
		tableName = "CONTRACTS_EXTRAS_ERRORS";
		childTableName = "CONTRACTS_EXTRAS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPContractsExtrasVb> getQueryResultsForErrors(DBPContractsExtrasVb dObj){

		List<DBPContractsExtrasVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION  FROM CONTRACT_EXTRAS_ERRORS A,CONTRACT_EXTRAS B"+
		" WHERE A.CONTRACT_SEQUENCE_NUMBER = B.CONTRACT_SEQUENCE_NUMBER"+
		" AND A.CONTRACT_SEQUENCE_NUMBER = '"+dObj.getContractSeqNumber()+"' order by A.ERROR_CODE");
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
	public List<DBPContractsExtrasVb> getQueryResultsForContractExtras(DBPContractsExtrasVb dObj){

		List<DBPContractsExtrasVb> collTemp = null;
		String strQuery = new String("SELECT A.*,Format(A.UNDERLYING_MATURITY_DATE, 'dd-MM-yyyy HH:mm:ss') AS UNDERLYING_MATURITY_DATE1,Format(A.UNDERLYING_START_DATE, 'dd-MM-yyyy HH:mm:ss') AS UNDERLYING_START_DATE1"+
		",Format(A.EXTENSION_DATE, 'dd-MM-yyyy HH:mm:ss') AS EXTENSION_DATE1,Format(A.LAST_NEGOTIATION_DATE, 'dd-MM-yyyy HH:mm:ss') AS LAST_NEGOTIATION_DATE1,Format(A.OPTION_EXERCISE_DATE, 'dd-MM-yyyy HH:mm:ss') AS OPTION_EXERCISE_DATE1"+
		" FROM CONTRACT_EXTRAS A"+ 
 		" WHERE A.CONTRACT_SEQUENCE_NUMBER='"+dObj.getContractSeqNumber()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpContractIssuesMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForContractExtras Exception :   ");
			return null;
		}
	}	
}