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
import com.vision.vb.CreditProductVb;


public class CreditProductDao extends AbstractDao<CreditProductVb>  {
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CreditProductVb creditProductVb = new CreditProductVb();
				creditProductVb.setCountry(rs.getString("COUNTRY"));
				creditProductVb.setLeBook(rs.getString("LE_BOOK"));
				creditProductVb.setProductCode(rs.getString("PRODUCT_CODE"));
				creditProductVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				creditProductVb.setCurrency(rs.getString("CURRENCY"));
				creditProductVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				creditProductVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				creditProductVb.setInterestType(rs.getString("INTEREST_TYPE"));
				if(rs.getString("INTEREST_RATE_CHARGE_ID")!=null)
					creditProductVb.setInterestRateChargeId(rs.getString("INTEREST_RATE_CHARGE_ID"));
				creditProductVb.setInterestRateChargeIdDesc(rs.getString("INTEREST_RATE_CHARGE_ID_DESC"));
				if(rs.getString("TAX_INTEREST_CHARGE_ID")!=null)
					creditProductVb.setTaxInterestChargeId(rs.getString("TAX_INTEREST_CHARGE_ID"));
				creditProductVb.setTaxInterestChargeIdDesc(rs.getString("TAX_INTEREST_CHARGE_ID_DESC"));
				if(rs.getString("INTEREST_SPREAD")!=null)
					creditProductVb.setInterestSpread(rs.getString("INTEREST_SPREAD"));
				if(rs.getString("MIN_INTEREST_RATE")!=null)
					creditProductVb.setMinInterestRate(rs.getString("MIN_INTEREST_RATE"));
				if(rs.getString("MAX_INTEREST_RATE")!=null)
					creditProductVb.setMaxInterestRate(rs.getString("MAX_INTEREST_RATE"));
				if(rs.getString("MIN_CREDIT_AMOUNT")!=null)
					creditProductVb.setMinCreditAmount(rs.getString("MIN_CREDIT_AMOUNT"));
				if(rs.getString("MAX_CREDIT_AMOUNT")!=null)
					creditProductVb.setMaxCreditAmount(rs.getString("MAX_CREDIT_AMOUNT"));
				if(rs.getString("MIN_DEPOSIT_TERM_VALUE")!=null)
					creditProductVb.setMinDepositTermValue(rs.getString("MIN_DEPOSIT_TERM_VALUE"));
				if(rs.getString("MIN_DEPOSIT_TERM")!=null)
					creditProductVb.setMinDepositTerm(rs.getString("MIN_DEPOSIT_TERM"));
				if(rs.getString("MAX_DEPOSIT_TERM_VALUE")!=null)
					creditProductVb.setMaxDepositTermValue(rs.getString("MAX_DEPOSIT_TERM_VALUE"));
				if(rs.getString("MAX_DEPOSIT_TERM")!=null)
					creditProductVb.setMaxDepositTerm(rs.getString("MAX_DEPOSIT_TERM"));
				creditProductVb.setForwardBackwardKeyAt(rs.getInt("FORWARD_BACKWARD_KEY_AT"));
				creditProductVb.setForwardBackwardKey(rs.getString("FORWARD_BACKWARD_KEY"));
				creditProductVb.setBaseDateAt(rs.getInt("BASE_DATE_AT"));
				creditProductVb.setBaseDate(rs.getString("BASE_DATE"));
				creditProductVb.setRepaymentFrequencyAt(rs.getInt("REPAYMENT_FREQUENCY_AT"));
				creditProductVb.setRepaymentFrequency(rs.getString("REPAYMENT_FREQUENCY"));
				creditProductVb.setPenaltyEarlyClosure(rs.getString("PENALTY_EARLY_CLOSURE"));
				if(rs.getString("PENALTY_CHARGE_ID")!=null)
					creditProductVb.setPenaltyChargeId(rs.getString("PENALTY_CHARGE_ID"));
				creditProductVb.setPenaltyChargeIdDesc(rs.getString("PENALTY_CHARGE_ID_DESC"));
				creditProductVb.setCreditProductStatusNt(rs.getInt("CREDIT_PRODUCT_STATUS_NT"));
				creditProductVb.setCreditProductStatus(rs.getInt("CREDIT_PRODUCT_STATUS"));
				creditProductVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				creditProductVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				creditProductVb.setMaker(rs.getLong("MAKER"));
				creditProductVb.setVerifier(rs.getLong("VERIFIER"));
				creditProductVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				creditProductVb.setDateCreation(rs.getString("DATE_CREATION"));
				creditProductVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return creditProductVb;
			}
		};
		return mapper;
	}
	
	public List<CreditProductVb> getQueryPopupResults(CreditProductVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_Book,TAppr.Product_Code,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TAppr.Currency,"
				+ "TAppr.Interest_Basis_NT,TAppr.Interest_Basis,TAppr.Interest_Type,TAppr.Interest_Rate_Charge_Id,"
				+ "(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.INTEREST_RATE_CHARGE_ID = CHARGE_ID) INTEREST_RATE_CHARGE_ID_DESC,"
				+ "TAppr.Tax_Interest_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.Tax_Interest_Charge_Id = CHARGE_ID) TAX_INTEREST_CHARGE_ID_DESC,"
				+ "RTRIM(LTRIM(format(TAppr.INTEREST_SPREAD,'N5'))) Interest_Spread,"
				+ "RTRIM(LTRIM(format(TAppr.Min_Interest_Rate,'N5'))) Min_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TAppr.Max_Interest_Rate,'N5'))) Max_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TAppr.Min_Credit_Amount,'N5'))) Min_Credit_Amount,"
				+ "RTRIM(LTRIM(format(TAppr.Max_Credit_Amount,'N5'))) Max_Credit_Amount,"
				+ "TAppr.Min_Deposit_Term_Value,TAppr.Min_Deposit_Term,"
				+ "TAppr.Max_Deposit_Term_Value,TAppr.Max_Deposit_Term,TAppr.Forward_Backward_Key_AT,"
				+ "TAppr.Forward_Backward_Key,TAppr.Base_Date_AT,TAppr.Base_Date,TAppr.Repayment_Frequency_AT,"
				+ "TAppr.Repayment_Frequency,TAppr.Penalty_Early_Closure,"
				+ "TAppr.Penalty_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.Penalty_Charge_Id = CHARGE_ID) PENALTY_CHARGE_ID_DESC,"
				+ "TAppr.Credit_Product_Status_NT,TAppr.Credit_Product_Status," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CREDIT_PRODUCT TAppr ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From CREDIT_PRODUCT_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY AND "
				+ " TPend.LE_BOOK = TAppr.LE_BOOK AND TPend.PRODUCT_CODE = TAppr.PRODUCT_CODE AND TPend.CURRENCY = TAppr.CURRENCY)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY,TPend.LE_Book,TPend.Product_Code,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TPend.Currency,"
				+ "TPend.Interest_Basis_NT,TPend.Interest_Basis,TPend.Interest_Type,TPend.Interest_Rate_Charge_Id,"
				+ "(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.INTEREST_RATE_CHARGE_ID = CHARGE_ID) INTEREST_RATE_CHARGE_ID_DESC,"
				+ "TPend.Tax_Interest_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.Tax_Interest_Charge_Id = CHARGE_ID) TAX_INTEREST_CHARGE_ID_DESC,"
				+ "RTRIM(LTRIM(format(TPend.INTEREST_SPREAD,'N5'))) Interest_Spread,"
				+ "RTRIM(LTRIM(format(TPend.Min_Interest_Rate,'N5'))) Min_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TPend.Max_Interest_Rate,'N5'))) Max_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TPend.Min_Credit_Amount,'N5'))) Min_Credit_Amount,"
				+ "RTRIM(LTRIM(format(TPend.Max_Credit_Amount,'N5'))) Max_Credit_Amount,"
				+ "TPend.Min_Deposit_Term_Value,TPend.Min_Deposit_Term,"
				+ "TPend.Max_Deposit_Term_Value,TPend.Max_Deposit_Term,TPend.Forward_Backward_Key_AT,"
				+ "TPend.Forward_Backward_Key,TPend.Base_Date_AT,TPend.Base_Date,TPend.Repayment_Frequency_AT,"
				+ "TPend.Repayment_Frequency,TPend.Penalty_Early_Closure,"
				+ "TPend.Penalty_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.Penalty_Charge_Id = CHARGE_ID) PENALTY_CHARGE_ID_DESC,"
				+ "TPend.Credit_Product_Status_NT,TPend.Credit_Product_Status," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CREDIT_PRODUCT_PEND TPend ");
		
		try
		{
			
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			
			//check if the column [PRODUCT_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getProductCode())){
				params.addElement("%" + dObj.getProductCode().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_CODE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_CODE) LIKE ?", strBufPending);
			}
			
			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency())){
				params.addElement(dObj.getCurrency().toUpperCase());
				CommonUtils.addToQuery("TAppr.CURRENCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY) = ?", strBufPending);
			}
			
			//check if the column [INTEREST_BASIS] should be included in the query
			if (dObj.getInterestBasis() != -1){
				params.addElement(dObj.getInterestBasis());
				CommonUtils.addToQuery("TAppr.INTEREST_BASIS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_BASIS = ?", strBufPending);
			}
			
			//check if the column [INTEREST_RATE_CHARGE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getInterestRateChargeId())){
				params.addElement("%" + dObj.getInterestRateChargeId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.INTEREST_RATE_CHARGE_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INTEREST_RATE_CHARGE_ID) LIKE ?", strBufPending);
			}
			
			//check if the column [TAX_INTEREST_CHARGE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getTaxInterestChargeId())){
				params.addElement("%" + dObj.getTaxInterestChargeId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TAX_INTEREST_CHARGE_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TAX_INTEREST_CHARGE_ID) LIKE ?", strBufPending);
			}
			
			//check if the column [INTEREST_SPREAD] should be included in the query
			if (ValidationUtil.isValid(dObj.getInterestSpread()) && Float.parseFloat(dObj.getInterestSpread()) > 0)
			{
				params.addElement(dObj.getInterestSpread());
				CommonUtils.addToQuery("TAppr.INTEREST_SPREAD = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_SPREAD = ?", strBufPending);
			}
			
			//check if the column [MIN_INTEREST_RATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMinInterestRate()) && Float.parseFloat(dObj.getMinInterestRate()) > 0)
			{
				params.addElement(dObj.getMinInterestRate());
				CommonUtils.addToQuery("TAppr.MIN_INTEREST_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MIN_INTEREST_RATE = ?", strBufPending);
			}
			
			//check if the column [MAX_INTEREST_RATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMaxInterestRate()) && Float.parseFloat(dObj.getMaxInterestRate()) > 0)
			{
				params.addElement(dObj.getMaxInterestRate());
				CommonUtils.addToQuery("TAppr.MAX_INTEREST_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAX_INTEREST_RATE = ?", strBufPending);
			}
			
			//check if the column [MIN_CREDIT_AMOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getMinCreditAmount()) && Float.parseFloat(dObj.getMinCreditAmount()) > 0)
			{
				params.addElement(dObj.getMinCreditAmount());
				CommonUtils.addToQuery("TAppr.MIN_DEPOSIT_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MIN_DEPOSIT_AMOUNT = ?", strBufPending);
			}
			
			//check if the column [MAX_CREDIT_AMOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getMaxCreditAmount()) && Float.parseFloat(dObj.getMaxCreditAmount()) > 0)
			{
				params.addElement(dObj.getMaxCreditAmount());
				CommonUtils.addToQuery("TAppr.MAX_DEPOSIT_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAX_DEPOSIT_AMOUNT = ?", strBufPending);
			}
			
			//check if the column [MIN_DEPOSIT_TERM_VALUE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMinDepositTermValue())){
				params.addElement("%" + dObj.getMinDepositTermValue().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MIN_DEPOSIT_TERM_VALUE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MIN_DEPOSIT_TERM_VALUE) LIKE ?", strBufPending);
			}
			
			//check if the column [MIN_DEPOSIT_TERM] should be included in the query
			if (ValidationUtil.isValid(dObj.getMinDepositTerm())){
				params.addElement("%" + dObj.getMinDepositTerm().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MIN_DEPOSIT_TERM) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MIN_DEPOSIT_TERM) LIKE ?", strBufPending);
			}
			
			//check if the column [MAX_DEPOSIT_TERM_VALUE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMaxDepositTermValue())){
				params.addElement("%" + dObj.getMaxDepositTermValue().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MAX_DEPOSIT_TERM_VALUE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MAX_DEPOSIT_TERM_VALUE) LIKE ?", strBufPending);
			}
			
			//check if the column [MAX_DEPOSIT_TERM] should be included in the query
			if (ValidationUtil.isValid(dObj.getMaxDepositTerm())){
				params.addElement("%" + dObj.getMaxDepositTerm().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MAX_DEPOSIT_TERM) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MAX_DEPOSIT_TERM) LIKE ?", strBufPending);
			}
			
			//check if the column [PENALTY_CHARGE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getPenaltyChargeId())){
				params.addElement("%" + dObj.getPenaltyChargeId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PENALTY_CHARGE_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PENALTY_CHARGE_ID) LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, CURRENCY, LE_BOOK, PRODUCT_CODE ";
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
	
	public List<CreditProductVb> getQueryResults(CreditProductVb dObj, int intStatus){
		setServiceDefaults();
		List<CreditProductVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select TAppr.COUNTRY,TAppr.LE_Book,TAppr.Product_Code,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TAppr.Currency,"
				+ "TAppr.Interest_Basis_NT,TAppr.Interest_Basis,TAppr.Interest_Type,TAppr.Interest_Rate_Charge_Id,"
				+ "(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.INTEREST_RATE_CHARGE_ID = CHARGE_ID) INTEREST_RATE_CHARGE_ID_DESC,"
				+ "TAppr.Tax_Interest_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.Tax_Interest_Charge_Id = CHARGE_ID) TAX_INTEREST_CHARGE_ID_DESC,"
				+ "RTRIM(LTRIM(format(TAppr.INTEREST_SPREAD,'N5'))) Interest_Spread,"
				+ "RTRIM(LTRIM(format(TAppr.Min_Interest_Rate,'N5'))) Min_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TAppr.Max_Interest_Rate,'N5'))) Max_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TAppr.Min_Credit_Amount,'N5'))) Min_Credit_Amount,"
				+ "RTRIM(LTRIM(format(TAppr.Max_Credit_Amount,'N5'))) Max_Credit_Amount,"
				+ "TAppr.Min_Deposit_Term_Value,TAppr.Min_Deposit_Term,"
				+ "TAppr.Max_Deposit_Term_Value,TAppr.Max_Deposit_Term,TAppr.Forward_Backward_Key_AT,"
				+ "TAppr.Forward_Backward_Key,TAppr.Base_Date_AT,TAppr.Base_Date,TAppr.Repayment_Frequency_AT,"
				+ "TAppr.Repayment_Frequency,TAppr.Penalty_Early_Closure,"
				+ "TAppr.Penalty_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.Penalty_Charge_Id = CHARGE_ID) PENALTY_CHARGE_ID_DESC,"
				+ "TAppr.Credit_Product_Status_NT,TAppr.Credit_Product_Status," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CREDIT_PRODUCT TAppr " + 
			" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_CODE = ? AND TAppr.CURRENCY = ?");
		
		String strQueryPend = new String("Select TPend.COUNTRY,TPend.LE_Book,TPend.Product_Code,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TPend.Currency,"
				+ "TPend.Interest_Basis_NT,TPend.Interest_Basis,TPend.Interest_Type,TPend.Interest_Rate_Charge_Id,"
				+ "(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.INTEREST_RATE_CHARGE_ID = CHARGE_ID) INTEREST_RATE_CHARGE_ID_DESC,"
				+ "TPend.Tax_Interest_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.Tax_Interest_Charge_Id = CHARGE_ID) TAX_INTEREST_CHARGE_ID_DESC,"
				+ "RTRIM(LTRIM(format(TPend.INTEREST_SPREAD,'N5'))) Interest_Spread,"
				+ "RTRIM(LTRIM(format(TPend.Min_Interest_Rate,'N5'))) Min_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TPend.Max_Interest_Rate,'N5'))) Max_Interest_Rate,"
				+ "RTRIM(LTRIM(format(TPend.Min_Credit_Amount,'N5'))) Min_Credit_Amount,"
				+ "RTRIM(LTRIM(format(TPend.Max_Credit_Amount,'N5'))) Max_Credit_Amount,"
				+ "TPend.Min_Deposit_Term_Value,TPend.Min_Deposit_Term,"
				+ "TPend.Max_Deposit_Term_Value,TPend.Max_Deposit_Term,TPend.Forward_Backward_Key_AT,"
				+ "TPend.Forward_Backward_Key,TPend.Base_Date_AT,TPend.Base_Date,TPend.Repayment_Frequency_AT,"
				+ "TPend.Repayment_Frequency,TPend.Penalty_Early_Closure,"
				+ "TPend.Penalty_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.Penalty_Charge_Id = CHARGE_ID) PENALTY_CHARGE_ID_DESC,"
				+ "TPend.Credit_Product_Status_NT,TPend.Credit_Product_Status," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CREDIT_PRODUCT_PEND TPend " + 
			" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.PRODUCT_CODE = ? AND TPend.CURRENCY = ?");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE BOOK]
		objParams[2] = new String(dObj.getProductCode());//[PRODUCT CODE]
		objParams[3] = new String(dObj.getCurrency());//[CURRENCY]
		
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
	
	
	public List<CreditProductVb> getQueryResults1(CreditProductVb dObj, int intStatus){
		setServiceDefaults();
		List<CreditProductVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select TAppr.COUNTRY,TAppr.LE_Book,TAppr.Product_Code,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TAppr.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TAppr.Currency,"
				+ "TAppr.Interest_Basis_NT,TAppr.Interest_Basis,TAppr.Interest_Type,TAppr.Interest_Rate_Charge_Id,"
				+ "(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.INTEREST_RATE_CHARGE_ID = CHARGE_ID) INTEREST_RATE_CHARGE_ID_DESC,"
				+ "TAppr.Tax_Interest_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.Tax_Interest_Charge_Id = CHARGE_ID) TAX_INTEREST_CHARGE_ID_DESC,"
				+ "TAppr.Interest_Spread,"
				+ "TAppr.Min_Interest_Rate,"
				+ "TAppr.Max_Interest_Rate,"
				+ "TAppr.Min_Credit_Amount,"
				+ "TAppr.Max_Credit_Amount,"
				+ "TAppr.Min_Deposit_Term_Value,TAppr.Min_Deposit_Term,"
				+ "TAppr.Max_Deposit_Term_Value,TAppr.Max_Deposit_Term,TAppr.Forward_Backward_Key_AT,"
				+ "TAppr.Forward_Backward_Key,TAppr.Base_Date_AT,TAppr.Base_Date,TAppr.Repayment_Frequency_AT,"
				+ "TAppr.Repayment_Frequency,TAppr.Penalty_Early_Closure,"
				+ "TAppr.Penalty_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TAppr.Penalty_Charge_Id = CHARGE_ID) PENALTY_CHARGE_ID_DESC,"
				+ "TAppr.Credit_Product_Status_NT,TAppr.Credit_Product_Status," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CREDIT_PRODUCT TAppr " + 
			" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_CODE = ? AND TAppr.CURRENCY = ?");
		
		String strQueryPend = new String("Select TPend.COUNTRY,TPend.LE_Book,TPend.Product_Code,"
				+ "(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE TPend.PRODUCT_CODE = PRODUCT) PRODUCT_CODE_DESC,TPend.Currency,"
				+ "TPend.Interest_Basis_NT,TPend.Interest_Basis,TPend.Interest_Type,TPend.Interest_Rate_Charge_Id,"
				+ "(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.INTEREST_RATE_CHARGE_ID = CHARGE_ID) INTEREST_RATE_CHARGE_ID_DESC,"
				+ "TPend.Tax_Interest_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.Tax_Interest_Charge_Id = CHARGE_ID) TAX_INTEREST_CHARGE_ID_DESC,"
				+ "TPend.Interest_Spread,"
				+ "TPend.Min_Interest_Rate,"
				+ "TPend.Max_Interest_Rate,"
				+ "TPend.Min_Credit_Amount,"
				+ "TPend.Max_Credit_Amount,"
				+ "TPend.Min_Deposit_Term_Value,TPend.Min_Deposit_Term,"
				+ "TPend.Max_Deposit_Term_Value,TPend.Max_Deposit_Term,TPend.Forward_Backward_Key_AT,"
				+ "TPend.Forward_Backward_Key,TPend.Base_Date_AT,TPend.Base_Date,TPend.Repayment_Frequency_AT,"
				+ "TPend.Repayment_Frequency,TPend.Penalty_Early_Closure,"
				+ "TPend.Penalty_Charge_Id,(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE TPend.Penalty_Charge_Id = CHARGE_ID) PENALTY_CHARGE_ID_DESC,"
				+ "TPend.Credit_Product_Status_NT,TPend.Credit_Product_Status," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CREDIT_PRODUCT_PEND TPend " + 
			" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.PRODUCT_CODE = ? AND TPend.CURRENCY = ?");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE BOOK]
		objParams[2] = new String(dObj.getProductCode());//[PRODUCT CODE]
		objParams[3] = new String(dObj.getCurrency());//[CURRENCY]
		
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
	protected List<CreditProductVb> selectApprovedRecord(CreditProductVb vObject){
		return getQueryResults1(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<CreditProductVb> doSelectPendingRecord(CreditProductVb vObject){
		return getQueryResults1(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CreditProductVb records){return records.getCreditProductStatus();}
	@Override
	protected void setStatus(CreditProductVb vObject,int status){vObject.setCreditProductStatus(status);}
	
	@Override
	protected int doInsertionAppr(CreditProductVb vObject){
		String query = "Insert Into CREDIT_PRODUCT ( COUNTRY,LE_BOOK,PRODUCT_CODE,CURRENCY,INTEREST_BASIS_NT,INTEREST_BASIS,"
				+ "INTEREST_TYPE,INTEREST_RATE_CHARGE_ID,TAX_INTEREST_CHARGE_ID,INTEREST_SPREAD,MIN_INTEREST_RATE,"
				+ "MAX_INTEREST_RATE,MIN_CREDIT_AMOUNT,MAX_CREDIT_AMOUNT,MIN_DEPOSIT_TERM_VALUE,MIN_DEPOSIT_TERM,"
				+ "MAX_DEPOSIT_TERM_VALUE,MAX_DEPOSIT_TERM,FORWARD_BACKWARD_KEY_AT,FORWARD_BACKWARD_KEY,BASE_DATE_AT,BASE_DATE,"
				+ "REPAYMENT_FREQUENCY_AT,REPAYMENT_FREQUENCY,PENALTY_EARLY_CLOSURE,"
				+ "PENALTY_CHARGE_ID,CREDIT_PRODUCT_STATUS_NT,CREDIT_PRODUCT_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,"
				+ "RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
				"Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getInterestType(),vObject.getInterestRateChargeId(),vObject.getTaxInterestChargeId(),vObject.getInterestSpread(),vObject.getMinInterestRate(),
				vObject.getMaxInterestRate(),vObject.getMinCreditAmount(),vObject.getMaxCreditAmount(),vObject.getMinDepositTermValue(),vObject.getMinDepositTerm(),
				vObject.getMaxDepositTermValue(),vObject.getMaxDepositTerm(),vObject.getForwardBackwardKeyAt(),vObject.getForwardBackwardKey(),vObject.getBaseDateAt(),
				vObject.getBaseDate(),vObject.getRepaymentFrequencyAt(),vObject.getRepaymentFrequency(),
				vObject.getPenaltyEarlyClosure(),vObject.getPenaltyChargeId(),vObject.getCreditProductStatusNt(),vObject.getCreditProductStatus(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPend(CreditProductVb vObject){
		String query = "Insert Into CREDIT_PRODUCT_PEND ( COUNTRY,LE_BOOK,PRODUCT_CODE,CURRENCY,INTEREST_BASIS_NT,INTEREST_BASIS,"
				+ "INTEREST_TYPE,INTEREST_RATE_CHARGE_ID,TAX_INTEREST_CHARGE_ID,INTEREST_SPREAD,MIN_INTEREST_RATE,"
				+ "MAX_INTEREST_RATE,MIN_CREDIT_AMOUNT,MAX_CREDIT_AMOUNT,MIN_DEPOSIT_TERM_VALUE,MIN_DEPOSIT_TERM,"
				+ "MAX_DEPOSIT_TERM_VALUE,MAX_DEPOSIT_TERM,FORWARD_BACKWARD_KEY_AT,FORWARD_BACKWARD_KEY,BASE_DATE_AT,BASE_DATE,"
				+ "REPAYMENT_FREQUENCY_AT,REPAYMENT_FREQUENCY,PENALTY_EARLY_CLOSURE,"
				+ "PENALTY_CHARGE_ID,CREDIT_PRODUCT_STATUS_NT,CREDIT_PRODUCT_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,"
				+ "RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
				"Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getInterestType(),vObject.getInterestRateChargeId(),vObject.getTaxInterestChargeId(),vObject.getInterestSpread(),vObject.getMinInterestRate(),
				vObject.getMaxInterestRate(),vObject.getMinCreditAmount(),vObject.getMaxCreditAmount(),vObject.getMinDepositTermValue(),vObject.getMinDepositTerm(),
				vObject.getMaxDepositTermValue(),vObject.getMaxDepositTerm(),vObject.getForwardBackwardKeyAt(),vObject.getForwardBackwardKey(),vObject.getBaseDateAt(),
				vObject.getBaseDate(),vObject.getRepaymentFrequencyAt(),vObject.getRepaymentFrequency(),
				vObject.getPenaltyEarlyClosure(),vObject.getPenaltyChargeId(),vObject.getCreditProductStatusNt(),vObject.getCreditProductStatus(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPendWithDc(CreditProductVb vObject){
		String query = "Insert Into CREDIT_PRODUCT_PEND ( COUNTRY,LE_BOOK,PRODUCT_CODE,CURRENCY,INTEREST_BASIS_NT,INTEREST_BASIS,"
				+ "INTEREST_TYPE,INTEREST_RATE_CHARGE_ID,TAX_INTEREST_CHARGE_ID,INTEREST_SPREAD,MIN_INTEREST_RATE,"
				+ "MAX_INTEREST_RATE,MIN_CREDIT_AMOUNT,MAX_CREDIT_AMOUNT,MIN_DEPOSIT_TERM_VALUE,MIN_DEPOSIT_TERM,"
				+ "MAX_DEPOSIT_TERM_VALUE,MAX_DEPOSIT_TERM,FORWARD_BACKWARD_KEY_AT,FORWARD_BACKWARD_KEY,BASE_DATE_AT,BASE_DATE,"
				+ "REPAYMENT_FREQUENCY_AT,REPAYMENT_FREQUENCY,PENALTY_EARLY_CLOSURE,"
				+ "PENALTY_CHARGE_ID,CREDIT_PRODUCT_STATUS_NT,CREDIT_PRODUCT_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,"
				+ "RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
				"Values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getInterestType(),vObject.getInterestRateChargeId(),vObject.getTaxInterestChargeId(),vObject.getInterestSpread(),vObject.getMinInterestRate(),
				vObject.getMaxInterestRate(),vObject.getMinCreditAmount(),vObject.getMaxCreditAmount(),vObject.getMinDepositTermValue(),vObject.getMinDepositTerm(),
				vObject.getMaxDepositTermValue(),vObject.getMaxDepositTerm(),vObject.getForwardBackwardKeyAt(),vObject.getForwardBackwardKey(),vObject.getBaseDateAt(),
				vObject.getBaseDate(),vObject.getRepaymentFrequencyAt(),vObject.getRepaymentFrequency(),
				vObject.getPenaltyEarlyClosure(),vObject.getPenaltyChargeId(),vObject.getCreditProductStatusNt(),vObject.getCreditProductStatus(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doUpdateAppr(CreditProductVb vObject){
		String query = "Update CREDIT_PRODUCT Set INTEREST_BASIS_NT = ?,INTEREST_BASIS = ?,"
				+ "INTEREST_TYPE = ?,INTEREST_RATE_CHARGE_ID = ?,TAX_INTEREST_CHARGE_ID = ?,INTEREST_SPREAD = ?,MIN_INTEREST_RATE = ?,"
				+ "MAX_INTEREST_RATE = ?,MIN_CREDIT_AMOUNT = ?,MAX_CREDIT_AMOUNT = ?,MIN_DEPOSIT_TERM_VALUE = ?,MIN_DEPOSIT_TERM = ?,"
				+ "MAX_DEPOSIT_TERM_VALUE = ?,MAX_DEPOSIT_TERM = ?,FORWARD_BACKWARD_KEY_AT = ?,FORWARD_BACKWARD_KEY = ?,BASE_DATE_AT = ?,BASE_DATE = ?,"
				+ "REPAYMENT_FREQUENCY_AT = ?,REPAYMENT_FREQUENCY = ?,PENALTY_EARLY_CLOSURE = ?,"
				+ "PENALTY_CHARGE_ID = ?,CREDIT_PRODUCT_STATUS_NT = ?,CREDIT_PRODUCT_STATUS = ?, "+
				"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
				"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getInterestBasisNt(),vObject.getInterestBasis(),vObject.getInterestType(),vObject.getInterestRateChargeId(),vObject.getTaxInterestChargeId(),
				vObject.getInterestSpread(),vObject.getMinInterestRate(),vObject.getMaxInterestRate(),vObject.getMinCreditAmount(),vObject.getMaxCreditAmount(),
				vObject.getMinDepositTermValue(),vObject.getMinDepositTerm(),vObject.getMaxDepositTermValue(),vObject.getMaxDepositTerm(),vObject.getForwardBackwardKeyAt(),
				vObject.getForwardBackwardKey(),vObject.getBaseDateAt(),vObject.getBaseDate(),vObject.getRepaymentFrequencyAt(),vObject.getRepaymentFrequency(),
				vObject.getPenaltyEarlyClosure(),vObject.getPenaltyChargeId(),vObject.getCreditProductStatusNt(),
				vObject.getCreditProductStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doUpdatePend(CreditProductVb vObject){
		String query = "Update CREDIT_PRODUCT_PEND Set INTEREST_BASIS_NT = ?,INTEREST_BASIS = ?,"
				+ "INTEREST_TYPE = ?,INTEREST_RATE_CHARGE_ID = ?,TAX_INTEREST_CHARGE_ID = ?,INTEREST_SPREAD = ?,MIN_INTEREST_RATE = ?,"
				+ "MAX_INTEREST_RATE = ?,MIN_CREDIT_AMOUNT = ?,MAX_CREDIT_AMOUNT = ?,MIN_DEPOSIT_TERM_VALUE = ?,MIN_DEPOSIT_TERM = ?,"
				+ "MAX_DEPOSIT_TERM_VALUE = ?,MAX_DEPOSIT_TERM = ?,FORWARD_BACKWARD_KEY_AT = ?,FORWARD_BACKWARD_KEY = ?,BASE_DATE_AT = ?,BASE_DATE = ?,"
				+ "REPAYMENT_FREQUENCY_AT = ?,REPAYMENT_FREQUENCY = ?,PENALTY_EARLY_CLOSURE = ?,"
				+ "PENALTY_CHARGE_ID = ?,CREDIT_PRODUCT_STATUS_NT = ?,CREDIT_PRODUCT_STATUS = ?, "+
				"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
				"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getInterestBasisNt(),vObject.getInterestBasis(),vObject.getInterestType(),vObject.getInterestRateChargeId(),vObject.getTaxInterestChargeId(),
				vObject.getInterestSpread(),vObject.getMinInterestRate(),vObject.getMaxInterestRate(),vObject.getMinCreditAmount(),vObject.getMaxCreditAmount(),
				vObject.getMinDepositTermValue(),vObject.getMinDepositTerm(),vObject.getMaxDepositTermValue(),vObject.getMaxDepositTerm(),vObject.getForwardBackwardKeyAt(),
				vObject.getForwardBackwardKey(),vObject.getBaseDateAt(),vObject.getBaseDate(),vObject.getRepaymentFrequencyAt(),vObject.getRepaymentFrequency(),
				vObject.getPenaltyEarlyClosure(),vObject.getPenaltyChargeId(),vObject.getCreditProductStatusNt(),
				vObject.getCreditProductStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(CreditProductVb vObject){
		String query = "Delete From CREDIT_PRODUCT Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(CreditProductVb vObject){
		String query = "Delete From CREDIT_PRODUCT_PEND Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected String frameErrorMessage(CreditProductVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY: " + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK: " + vObject.getLeBook();
			strErrMsg =  strErrMsg + "PRODUCT_CODE: " + vObject.getProductCode();
			strErrMsg =  strErrMsg + "CURRENCY: " + vObject.getCurrency();
			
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
	protected String getAuditString(CreditProductVb vObject){
		StringBuffer strAudit = new StringBuffer("");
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
		
		if(vObject.getProductCode() != null)
			strAudit.append(vObject.getProductCode().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCurrency() != null)
			strAudit.append(vObject.getCurrency().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getInterestBasisNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getInterestBasis());
		strAudit.append("!|#");
		
		if(vObject.getInterestType() != null)
			strAudit.append(vObject.getInterestType().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getInterestRateChargeId() != null)
			strAudit.append(vObject.getInterestRateChargeId().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getTaxInterestChargeId() != null)
		    strAudit.append(vObject.getTaxInterestChargeId().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getInterestSpread() != null)
			strAudit.append(vObject.getInterestSpread().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMinInterestRate() != null)
			strAudit.append(vObject.getMinInterestRate().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMaxInterestRate() != null)
			strAudit.append(vObject.getMaxInterestRate().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMinCreditAmount() != null)
			strAudit.append(vObject.getMinCreditAmount().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMaxCreditAmount() != null)
			strAudit.append(vObject.getMaxCreditAmount().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMinDepositTermValue() != null)
			strAudit.append(vObject.getMinDepositTermValue().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMinDepositTerm() != null)
			strAudit.append(vObject.getMinDepositTerm().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMaxDepositTermValue() != null)
			strAudit.append(vObject.getMaxDepositTermValue().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMaxDepositTerm() != null)
			strAudit.append(vObject.getMaxDepositTerm().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getForwardBackwardKeyAt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getForwardBackwardKey());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getBaseDateAt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getBaseDate());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getRepaymentFrequencyAt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getRepaymentFrequency());
		strAudit.append("!|#");
		
		if(vObject.getPenaltyEarlyClosure() != null)
			strAudit.append(vObject.getPenaltyEarlyClosure().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getPenaltyChargeId() != null)
			strAudit.append(vObject.getPenaltyChargeId().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getCreditProductStatusNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getCreditProductStatus());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		
		if(vObject.getRecordIndicator()== -1)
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
		return strAudit.toString();
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "CreditProduct";
		serviceDesc = CommonUtils.getResourceManger().getString("creditProduct");
		tableName = "CREDIT_PRODUCT";
		childTableName = "CREDIT_PRODUCT";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
