package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ContractExtrasVb;
import com.vision.vb.ContractIssuesVb;
import com.vision.vb.ContractLegsVb;
import com.vision.vb.ContractsVb;

public class ContractsDao extends AbstractDao<ContractsVb> {
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractsVb contractsVb = new ContractsVb();
				contractsVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				contractsVb.setCountry(rs.getString("COUNTRY"));
				contractsVb.setLeBook(rs.getString("LE_BOOK"));
				contractsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				contractsVb.setContractId(rs.getString("CONTRACT_ID"));
				contractsVb.setRecordTypeNt(rs.getInt("RECORD_TYPE_NT"));
				contractsVb.setRecordType(rs.getInt("RECORD_TYPE"));
				contractsVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				contractsVb.setSourceId(rs.getInt("SOURCE_ID"));
				contractsVb.setVisionOuc(rs.getString("VISION_OUC"));
				contractsVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				contractsVb.setVisionSbu(rs.getString("VISION_SBU"));
				contractsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				contractsVb.setIssueId(rs.getString("ISSUE_ID"));
				contractsVb.setDealType(rs.getString("DEAL_TYPE"));
				contractsVb.setDealSubType(rs.getString("DEAL_SUB_TYPE"));
				contractsVb.setStartDate(rs.getString("START_DATE"));
				contractsVb.setMaturityDate(rs.getString("MATURITY_DATE"));
				if(rs.getString("SETTLEMENT_DATE") != null){
					contractsVb.setSettlementDate(rs.getString("SETTLEMENT_DATE"));
				}
				contractsVb.setDaysRemainingMat(rs.getString("DAYS_REMAINING_MAT"));
				contractsVb.setDaysStartMat(rs.getString("DAYS_START_MAT"));
				contractsVb.setAccrualStatusNt(rs.getInt("ACCRUAL_STATUS_NT"));
				contractsVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				contractsVb.setContractStatusNt(rs.getInt("CONTRACT_STATUS_NT"));
				contractsVb.setContractStatus(rs.getInt("CONTRACT_STATUS"));
				contractsVb.setDbStatus(rs.getInt("CONTRACT_STATUS"));
				contractsVb.setPrincipalGl(rs.getString("PRINCIPAL_GL"));
				contractsVb.setPrincipalAmt(rs.getString("PRINCIPAL_AMOUNT"));
				contractsVb.setMisCurrency(rs.getString("MIS_CURRENCY"));
				contractsVb.setPoolCode(rs.getString("POOL_CODE"));
				contractsVb.setInterestRate(rs.getString("INTEREST_RATE"));
				contractsVb.setCostOfFundsRate(rs.getString("COST_OF_FUNDS_RATE"));
				contractsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				contractsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				contractsVb.setDateCreation(rs.getString("DATE_CREATION"));
				contractsVb.setStatusNt(rs.getInt("STATUS_NT"));
				contractsVb.setStatus(rs.getInt("STATUS"));
				contractsVb.setDbStatus(rs.getInt("STATUS"));
				contractsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				contractsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				contractsVb.setMaker(rs.getInt("MAKER"));
				contractsVb.setVerifier(rs.getInt("VERIFIER"));
				contractsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				
				return contractsVb;
			}
		};
		return mapper;
	}
	public RowMapper getContractExtrasMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractExtrasVb contractExtrasVb = new ContractExtrasVb();
				contractExtrasVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				contractExtrasVb.setNumberOfUnits(rs.getString("NUMBER_OF_UNITS"));
				contractExtrasVb.setStrikePrice(rs.getString("STRIKE_PRICE"));
				contractExtrasVb.setVega(rs.getString("VEGA"));
				contractExtrasVb.setGamma(rs.getString("GAMMA"));
				contractExtrasVb.setDelta(rs.getString("DELTA"));
				contractExtrasVb.setOptionTypeAt(rs.getInt("OPTION_TYPE_AT"));
				contractExtrasVb.setOptionType(rs.getString("OPTION_TYPE"));
				contractExtrasVb.setPutCallIndAt(rs.getInt("PUT_CALL_IND_AT"));
				contractExtrasVb.setPutCallInd(rs.getString("PUT_CALL_IND"));
				contractExtrasVb.setHedgeTradingIndAt(rs.getInt("HEDGE_TRADING_IND_AT"));
				contractExtrasVb.setHedgeTradingInd(rs.getString("HEDGE_TRADING_IND"));
				contractExtrasVb.setPortfolioTypeAt(rs.getInt("PORTFOLIO_TYPE_AT"));
				contractExtrasVb.setPortfolioType(rs.getString("PORTFOLIO_TYPE"));
				contractExtrasVb.setVolatilityIndexBasket(rs.getString("VOLATILITY_INDEX_BASKET"));
				contractExtrasVb.setUndlyVolIndexBasket(rs.getString("UNDLY_VOL_INDEX_BASKET"));
				contractExtrasVb.setUnderlying(rs.getString("UNDERLYING"));
				contractExtrasVb.setTradeRefNo(rs.getString("TRADE_REF_NO"));
				contractExtrasVb.setTradeProductStatusAt(rs.getInt("TRADE_PRODUCT_STATUS_AT"));
				contractExtrasVb.setTradeProductStatus(rs.getString("TRADE_PRODUCT_STATUS"));
				contractExtrasVb.setOptionDescription(rs.getString("OPTION_DESCRIPTION"));
				contractExtrasVb.setTraderId(rs.getString("TRADER_ID"));
				contractExtrasVb.setPurpose(rs.getString("PURPOSE"));
				contractExtrasVb.setUnderlyingMaturityDate(rs.getString("UNDERLYING_MATURITY_DATE"));
				contractExtrasVb.setUnderlyingStartDate(rs.getString("UNDERLYING_START_DATE"));
				contractExtrasVb.setYield(rs.getString("YIELD"));
				contractExtrasVb.setHedgePAndL(rs.getString("HEDGE_P_AND_L"));
				contractExtrasVb.setAgent(rs.getString("AGENT"));
				contractExtrasVb.setCommisssonCcy(rs.getString("COMMISSSON_CCY"));
				contractExtrasVb.setCashCollateralPercentage(rs.getString("CASH_COLLATERAL_PERCENTAGE"));
				contractExtrasVb.setCommissionPercentage(rs.getString("COMMISSION_PERCENTAGE"));
				contractExtrasVb.setCurrentAccountNo(rs.getString("CURRENT_ACCOUNT_NO"));
				contractExtrasVb.setExtensionDate(rs.getString("EXTENSION_DATE"));
				contractExtrasVb.setLastNegotiationDate(rs.getString("LAST_NEGOTIATION_DATE"));
				contractExtrasVb.setBeneficiary(rs.getString("BENEFICIARY"));
				contractExtrasVb.setCreditLine(rs.getString("CREDIT_LINE"));
				contractExtrasVb.setGuarantorCreditLine(rs.getString("GUARANTOR_CREDIT_LINE"));
				contractExtrasVb.setGuarantorCustomerId(rs.getString("GUARANTOR_CUSTOMER_ID"));
				contractExtrasVb.setBorrowerCategoryCodeAT(rs.getInt("BORROWER_CATEGORY_CODE_AT"));
				contractExtrasVb.setBorrowerCategoryCode(rs.getString("BORROWER_CATEGORY_CODE"));
				contractExtrasVb.setPurposeOfAdvanceAT(rs.getInt("PURPOSE_OF_ADVANCE_AT"));
				contractExtrasVb.setPurposeOfAdvance(rs.getString("PURPOSE_OF_ADVANCE"));
				contractExtrasVb.setTypeOfAdvanceAT(rs.getInt("TYPE_OF_ADVANCE_AT"));
				contractExtrasVb.setTypeOfAdvance(rs.getString("TYPE_OF_ADVANCE"));
				contractExtrasVb.setNatureOfAdvanceAT(rs.getInt("NATURE_OF_ADVANCE_AT"));
				contractExtrasVb.setNatureOfAdvance(rs.getString("NATURE_OF_ADVANCE"));
				contractExtrasVb.setGuaranteeCoverCodeAT(rs.getInt("GUARANTEE_COVER_CODE_AT"));
				contractExtrasVb.setGuaranteeCoverCode(rs.getString("GUARANTEE_COVER_CODE"));
				contractExtrasVb.setPerformanceClassAT(rs.getInt("PERFORMANCE_CLASS_AT"));
				contractExtrasVb.setPerformanceClass(rs.getString("PERFORMANCE_CLASS"));
				contractExtrasVb.setLcyEquivInception(rs.getString("LCY_EQUIV_INCEPTION"));
				contractExtrasVb.setExchangeRate(rs.getString("EXCHANGE_RATE"));
				contractExtrasVb.setOptionExerciseDate(rs.getString("OPTION_EXERCISE_DATE"));
				contractExtrasVb.setFuturesMarketPrice(rs.getString("FUTURES_MARKET_PRICE"));
				contractExtrasVb.setFuturesCostPrice(rs.getString("FUTURES_COST_PRICE"));
				contractExtrasVb.setFutVarMargin(rs.getString("FUT_VAR_MARGIN"));
				contractExtrasVb.setContractAttribute1At(rs.getInt("CONTRACT_ATTRIBUTE_1_AT"));
				contractExtrasVb.setContractAttribute1(rs.getString("CONTRACT_ATTRIBUTE_1"));
				contractExtrasVb.setContractAttribute2At(rs.getInt("CONTRACT_ATTRIBUTE_2_AT"));
				contractExtrasVb.setContractAttribute2(rs.getString("CONTRACT_ATTRIBUTE_2"));
				contractExtrasVb.setContractAttribute3At(rs.getInt("CONTRACT_ATTRIBUTE_3_AT"));
				contractExtrasVb.setContractAttribute3(rs.getString("CONTRACT_ATTRIBUTE_3"));
				return contractExtrasVb;
			}
		};
		return mapper;
	}	
	public RowMapper getContractIssuesMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractIssuesVb contractIssuesVb = new ContractIssuesVb();
				contractIssuesVb.setIssueId(rs.getString("ISSUE_ID"));
				contractIssuesVb.setIssueCcy(rs.getString("ISSUE_CCY"));
				contractIssuesVb.setNextCouponDate(rs.getString("NEXT_COUPON_DATE"));
				contractIssuesVb.setCouponRate(rs.getInt("COUPON_RATE"));
				contractIssuesVb.setCouponFrequencyAt(rs.getInt("COUPON_FREQUENCY_AT"));
				contractIssuesVb.setCouponFrequency(rs.getString("COUPON_FREQUENCY"));
				contractIssuesVb.setIssueDate(rs.getString("ISSUE_DATE"));
				contractIssuesVb.setIssueTypeAt(rs.getInt("ISSUE_TYPE_AT"));
				contractIssuesVb.setIssueType(rs.getString("ISSUE_TYPE"));
				contractIssuesVb.setIssueCategoryAt(rs.getInt("ISSUE_CATEGORY_AT"));
				contractIssuesVb.setIssueCategory(rs.getString("ISSUE_CATEGORY"));
				contractIssuesVb.setIssueShortName(rs.getString("ISSUE_SHORT_NAME"));
				contractIssuesVb.setIssueName(rs.getString("ISSUE_NAME"));
				contractIssuesVb.setIssuerCode(rs.getString("ISSUER_CODE"));
				contractIssuesVb.setIssueMaturityDate(rs.getString("ISSUE_MATURITY_DATE"));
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
				contractIssuesVb.setLastCouponDate(rs.getString("LAST_COUPON_DATE"));
				contractIssuesVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				contractIssuesVb.setAccrualBasis(rs.getInt("ACCRUAL_BASIS"));
				contractIssuesVb.setYieldBasis(rs.getInt("YIELD_BASIS"));
				contractIssuesVb.setIssueAttribute1At(rs.getInt("ISSUE_ATTRIBUTE_1_AT"));
				contractIssuesVb.setIssueAttribute1(rs.getString("ISSUE_ATTRIBUTE_1"));
				contractIssuesVb.setIssueAttribute2At(rs.getInt("ISSUE_ATTRIBUTE_2_AT"));
				contractIssuesVb.setIssueAttribute2(rs.getString("ISSUE_ATTRIBUTE_2"));
				return contractIssuesVb;
			}
		};
		return mapper;
	}
	public RowMapper getContractLegsMapper(){	
	RowMapper mapper = new RowMapper() {
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			ContractLegsVb contractLegsVb = new ContractLegsVb();
			contractLegsVb.setContractSequenceNumber(rs.getInt("CONTRACT_SEQUENCE_NUMBER"));
			contractLegsVb.setLegIndicator(rs.getInt("LEG_INDICATOR"));
			contractLegsVb.setNominalValueFcy(rs.getString("NOMINAL_VALUE_FCY"));
			contractLegsVb.setNominalValueLcy(rs.getString("NOMINAL_VALUE_LCY"));
			contractLegsVb.setLegMaturityDate(rs.getString("LEG_MATURITY_DATE"));
			contractLegsVb.setCurrency(rs.getString("CURRENCY"));
			contractLegsVb.setNextRepricingDate(rs.getString("NEXT_REPRICING_DATE"));
			contractLegsVb.setFixedFloatingIndAt(rs.getInt("FIXED_FLOATING_IND_AT"));
			contractLegsVb.setFixedFloatingInd(rs.getString("FIXED_FLOATING_IND"));
			contractLegsVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
			contractLegsVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
			contractLegsVb.setRepricingFrequencyAt(rs.getInt("REPRICING_FREQUENCY_AT"));
			contractLegsVb.setRepricingFrequency(rs.getString("REPRICING_FREQUENCY"));
			contractLegsVb.setLegInterestRate(rs.getInt("LEG_INTEREST_RATE"));
			contractLegsVb.setCouponRate(rs.getString("COUPON_RATE"));
			contractLegsVb.setBillingCycleNt(rs.getInt("BILLING_CYCLE_NT"));
			contractLegsVb.setIntPaymentFrequency(rs.getInt("INT_PAYMENT_FREQUENCY"));
			contractLegsVb.setSpotRateCcyBoughtSold(rs.getString("SPOT_RATE_CCY_BOUGHT_SOLD"));
			contractLegsVb.setLegTypeAt(rs.getInt("LEG_TYPE_AT"));
			contractLegsVb.setLegType(rs.getString("LEG_TYPE"));
			contractLegsVb.setCcyOtherLeg(rs.getString("CCY_OTHER_LEG"));
			return contractLegsVb;
		}
	};
	return mapper;
}
	public RowMapper getCutomerNameMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractsVb contractsVb = new ContractsVb();
				contractsVb.setCustomerIdDesc(rs.getString("CUSTOMER_NAME"));
				return contractsVb;
			}
		};
		return mapper;
	}
	public RowMapper getAccountOfficerNameMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractsVb contractsVb = new ContractsVb();
				contractsVb.setAccountOfficerDesc(rs.getString("AO_NAME"));
				return contractsVb;
			}
		};
		return mapper;
	}
	public RowMapper getGlDescriptionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractsVb contractsVb = new ContractsVb();
				contractsVb.setPrincipalGlDesc(rs.getString("GL_DESCRIPTION"));
				return contractsVb;
			}
		};
		return mapper;
	}
	public RowMapper getVisionDescriptionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractsVb contractsVb = new ContractsVb();
				contractsVb.setVisionOucDesc(rs.getString("OUC_DESCRIPTION"));
				return contractsVb;
			}
		};
		return mapper;
	}
	public List<ContractsVb> getQueryPopupResults(ContractsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CUSTOMER_ID," +
			"TAppr.CONTRACT_ID,TAppr.RECORD_TYPE_NT, " + 
			"TAppr.RECORD_TYPE,TAppr.SOURCE_ID_NT,TAppr.SOURCE_ID,TAppr.VISION_OUC," +
			"TAppr.VISION_SBU_AT, " + 
			"TAppr.VISION_SBU,TAppr.ACCOUNT_OFFICER," +
			"TAppr.ISSUE_ID,TAppr.DEAL_TYPE,TAppr.DEAL_SUB_TYPE, " + 
			"Format(TAppr.START_DATE, 'dd-MM-yyyy') START_DATE,Format(TAppr.MATURITY_DATE, 'dd-MM-yyyy') MATURITY_DATE, " + 
			"Format(TAppr.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE,TAppr.DAYS_REMAINING_MAT, " + 
			"TAppr.DAYS_START_MAT,TAppr.ACCRUAL_STATUS_NT,TAppr.ACCRUAL_STATUS,TAppr.CONTRACT_STATUS_NT, " + 
			"TAppr.CONTRACT_STATUS,TAppr.PRINCIPAL_GL," +
			"TAppr.PRINCIPAL_AMOUNT,TAppr.MIS_CURRENCY, " + 
			"TAppr.POOL_CODE,TAppr.INTEREST_RATE,TAppr.COST_OF_FUNDS_RATE,TAppr.GL_ENRICH_ID, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.STATUS_NT,TAppr.STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS From CONTRACTS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From CONTRACTS_PEND TPend Where " + 
			"TAppr.CONTRACT_SEQUENCE_NUMBER = TPend.CONTRACT_SEQUENCE_NUMBER " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.CUSTOMER_ID = TPend.CUSTOMER_ID " + 
			"And TAppr.CONTRACT_ID = TPend.CONTRACT_ID " + 
			"And TAppr.SOURCE_ID = TPend.SOURCE_ID) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.CONTRACT_SEQUENCE_NUMBER, " + 
			"TPend.COUNTRY,TPend.LE_BOOK,TPend.CUSTOMER_ID," +
			"TPend.CONTRACT_ID,TPend.RECORD_TYPE_NT, " + 
			"TPend.RECORD_TYPE,TPend.SOURCE_ID_NT,TPend.SOURCE_ID,TPend.VISION_OUC," +
			"TPend.VISION_SBU_AT, " + 
			"TPend.VISION_SBU,TPend.ACCOUNT_OFFICER," +
			"TPend.ISSUE_ID,TPend.DEAL_TYPE,TPend.DEAL_SUB_TYPE, " + 
			"Format(TPend.START_DATE, 'dd-MM-yyyy') START_DATE,Format(TPend.MATURITY_DATE, 'dd-MM-yyyy') MATURITY_DATE, " + 
			"Format(TPend.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE,TPend.DAYS_REMAINING_MAT, " + 
			"TPend.DAYS_START_MAT,TPend.ACCRUAL_STATUS_NT,TPend.ACCRUAL_STATUS,TPend.CONTRACT_STATUS_NT, " + 
			"TPend.CONTRACT_STATUS,TPend.PRINCIPAL_GL, " +
			"TPend.PRINCIPAL_AMOUNT,TPend.MIS_CURRENCY, " + 
			"TPend.POOL_CODE,TPend.INTEREST_RATE,TPend.COST_OF_FUNDS_RATE,TPend.GL_ENRICH_ID, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TPend.STATUS_NT,TPend.STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS From CONTRACTS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getContractSequenceNumber()))
			{
				params.addElement(dObj.getContractSequenceNumber());
				CommonUtils.addToQuery("TAppr.CONTRACT_SEQUENCE_NUMBER = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_SEQUENCE_NUMBER = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CUSTOMER_ID) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement("%" + dObj.getContractId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CONTRACT_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CONTRACT_ID) like ?", strBufPending);
			}
			if (dObj.getRecordType()!=-1)
			{
				params.addElement(dObj.getRecordType());
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECORD_TYPE = ?", strBufPending);
			}
			if (dObj.getSourceId()!=-1)
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_OUC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_OUC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionSbu())&& !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement("%" + dObj.getVisionSbu().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_SBU) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_SBU) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_OFFICER) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ACCOUNT_OFFICER) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIssueId()))
			{
				params.addElement("%" + dObj.getIssueId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ISSUE_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ISSUE_ID) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDealType()))
			{
				params.addElement("%" + dObj.getDealType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DEAL_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEAL_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDealSubType()))
			{
				params.addElement("%" + dObj.getDealSubType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DEAL_SUB_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEAL_SUB_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartDate()))
			{
				params.addElement(dObj.getStartDate());
				CommonUtils.addToQuery("TAppr.START_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.START_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaturityDate()))
			{
				params.addElement(dObj.getMaturityDate());
				CommonUtils.addToQuery("TAppr.MATURITY_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.MATURITY_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}			
			if (ValidationUtil.isValid(dObj.getSettlementDate()))
			{
				params.addElement(dObj.getSettlementDate());
				CommonUtils.addToQuery("TAppr.SETTLEMENT_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.SETTLEMENT_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDaysRemainingMat()) && Float.parseFloat(dObj.getDaysRemainingMat()) > 0)
			{
				params.addElement(dObj.getDaysRemainingMat());
				CommonUtils.addToQuery("TAppr.DAYS_REMAINING_MAT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DAYS_REMAINING_MAT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDaysStartMat()))
			{
				params.addElement(dObj.getDaysStartMat());
				CommonUtils.addToQuery("TAppr.DAYS_START_MAT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DAYS_START_MAT = ?", strBufPending);
			}
			if (dObj.getAccrualStatus()!=-1)
			{
				params.addElement(dObj.getAccrualStatus());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCRUAL_STATUS = ?", strBufPending);
			}
			if (dObj.getContractStatus()!=-1)
			{
				params.addElement(dObj.getContractStatus());
				CommonUtils.addToQuery("TAppr.CONTRACT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPrincipalGl()))
			{
				params.addElement(dObj.getPrincipalGl());
				CommonUtils.addToQuery("UPPER(TAppr.PRINCIPAL_GL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRINCIPAL_GL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPrincipalAmt()) && Float.parseFloat(dObj.getPrincipalAmt()) > 0)
			{
				params.addElement(dObj.getPrincipalAmt());
				CommonUtils.addToQuery("TAppr.PRINCIPAL_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRINCIPAL_AMOUNT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMisCurrency()))
			{
				params.addElement("%" + dObj.getMisCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MIS_CURRENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MIS_CURRENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POOL_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POOL_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestRate()))
			{
				params.addElement(dObj.getInterestRate());
				CommonUtils.addToQuery("TAppr.INTEREST_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCostOfFundsRate()))
			{
				params.addElement(dObj.getCostOfFundsRate());
				CommonUtils.addToQuery("TAppr.COST_OF_FUNDS_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COST_OF_FUNDS_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GL_ENRICH_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GL_ENRICH_ID) like ?", strBufPending);
			}
			if (dObj.getStatus() != -1)
			{
				params.addElement(dObj.getStatus());
				CommonUtils.addToQuery("TAppr.STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.STATUS like ?", strBufPending);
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

			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, SOURCE_ID";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}

	public List<ContractsVb> getQueryResults(ContractsVb dObj, int intStatus){
		setServiceDefaults();
		List<ContractsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CUSTOMER_ID," +
			"TAppr.CONTRACT_ID,TAppr.RECORD_TYPE_NT, " + 
			"TAppr.RECORD_TYPE,TAppr.SOURCE_ID_NT,TAppr.SOURCE_ID,TAppr.VISION_OUC," +
			"TAppr.VISION_SBU_AT, " + 
			"TAppr.VISION_SBU,TAppr.ACCOUNT_OFFICER," +
			"TAppr.ISSUE_ID,TAppr.DEAL_TYPE,TAppr.DEAL_SUB_TYPE, " + 
			"Format(TAppr.START_DATE, 'dd-MM-yyyy') START_DATE," +
			"Format(TAppr.MATURITY_DATE, " + 
			" 'dd-MM-yyyy') MATURITY_DATE," +
			"Format(TAppr.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE, " + 
			"TAppr.DAYS_REMAINING_MAT,TAppr.DAYS_START_MAT,TAppr.ACCRUAL_STATUS_NT,TAppr.ACCRUAL_STATUS, " + 
			"TAppr.CONTRACT_STATUS_NT,TAppr.CONTRACT_STATUS,TAppr.PRINCIPAL_GL," +
			"TAppr.PRINCIPAL_AMOUNT, " + 
			"TAppr.MIS_CURRENCY,TAppr.POOL_CODE,TAppr.INTEREST_RATE,RTRIM(LTRIM(format(TAppr.COST_OF_FUNDS_RATE,'N2'))) AS COST_OF_FUNDS_RATE, " + 
			"TAppr.GL_ENRICH_ID,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION," +
			"TAppr.STATUS_NT, " + 
			"TAppr.STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS From CONTRACTS TAppr " + 
			"Where TAppr.CONTRACT_SEQUENCE_NUMBER = ?  And TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.CUSTOMER_ID = ?  And TAppr.CONTRACT_ID = ?  And TAppr.SOURCE_ID = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.CONTRACT_SEQUENCE_NUMBER, " + 
			"TPend.COUNTRY,TPend.LE_BOOK,TPend.CUSTOMER_ID," +
			"TPend.CONTRACT_ID,TPend.RECORD_TYPE_NT, " + 
			"TPend.RECORD_TYPE,TPend.SOURCE_ID_NT,TPend.SOURCE_ID,TPend.VISION_OUC," +
			"TPend.VISION_SBU_AT, " + 
			"TPend.VISION_SBU,TPend.ACCOUNT_OFFICER," +
			"TPend.ISSUE_ID,TPend.DEAL_TYPE,TPend.DEAL_SUB_TYPE, " + 
			"Format(TPend.START_DATE, 'dd-MM-yyyy') START_DATE," +
			"Format(TPend.MATURITY_DATE, " + 
			" 'dd-MM-yyyy') MATURITY_DATE," +
			"Format(TPend.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE, " + 
			"TPend.DAYS_REMAINING_MAT,TPend.DAYS_START_MAT,TPend.ACCRUAL_STATUS_NT,TPend.ACCRUAL_STATUS, " + 
			"TPend.CONTRACT_STATUS_NT,TPend.CONTRACT_STATUS,TPend.PRINCIPAL_GL," +
			"TPend.PRINCIPAL_AMOUNT, " + 
			"TPend.MIS_CURRENCY,TPend.POOL_CODE,TPend.INTEREST_RATE,RTRIM(LTRIM(format(TPend.COST_OF_FUNDS_RATE,'N2'))) AS COST_OF_FUNDS_RATE, " + 
			"TPend.GL_ENRICH_ID,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION," +
			"TPend.STATUS_NT, " + 
			"TPend.STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER, " + 
			"TPend.INTERNAL_STATUS From CONTRACTS_PEND TPend " + 
			"Where TPend.CONTRACT_SEQUENCE_NUMBER = ?  And TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.CUSTOMER_ID = ?  And TPend.CONTRACT_ID = ?  And TPend.SOURCE_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getContractSequenceNumber());	//[CONTRACT_SEQUENCE_NUMBER]
		objParams[1] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[2] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[3] = new String(dObj.getCustomerId());	//[CUSTOMER_ID]
		objParams[4] = new String(dObj.getContractId());	//[CONTRACT_ID]
		objParams[5] = new Integer(dObj.getSourceId());	//[SOURCE_ID]
		try
		{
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
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	
	public List<ContractExtrasVb> getQueryResultsForExtras(ContractExtrasVb dObj){

		List<ContractExtrasVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
				"TAppr.NUMBER_OF_UNITS,TAppr.STRIKE_PRICE,TAppr.VEGA,TAppr.GAMMA,TAppr.DELTA,TAppr.OPTION_TYPE_AT, " + 
				"TAppr.OPTION_TYPE,TAppr.PUT_CALL_IND_AT,TAppr.PUT_CALL_IND,TAppr.HEDGE_TRADING_IND_AT, " + 
				"TAppr.HEDGE_TRADING_IND,TAppr.PORTFOLIO_TYPE_AT,TAppr.PORTFOLIO_TYPE,TAppr.VOLATILITY_INDEX_BASKET, " + 
				"TAppr.UNDLY_VOL_INDEX_BASKET,TAppr.UNDERLYING,TAppr.TRADE_REF_NO,TAppr.TRADE_PRODUCT_STATUS_AT, " + 
				"TAppr.TRADE_PRODUCT_STATUS,TAppr.OPTION_DESCRIPTION,TAppr.TRADER_ID,TAppr.PURPOSE, " + 
				"Format(TAppr.UNDERLYING_MATURITY_DATE, 'dd-MM-yyyy') UNDERLYING_MATURITY_DATE," +
				"Format(TAppr.UNDERLYING_START_DATE, " + 
				" 'dd-MM-yyyy') UNDERLYING_START_DATE," +
				"TAppr.YIELD,TAppr.HEDGE_P_AND_L,TAppr.AGENT, " + 
				"TAppr.COMMISSSON_CCY,TAppr.CASH_COLLATERAL_PERCENTAGE,TAppr.COMMISSION_PERCENTAGE, " + 
				"TAppr.CURRENT_ACCOUNT_NO,Format(TAppr.EXTENSION_DATE, 'dd-MM-yyyy') EXTENSION_DATE, " + 
				"Format(TAppr.LAST_NEGOTIATION_DATE, 'dd-MM-yyyy') LAST_NEGOTIATION_DATE, " + 
				"TAppr.BENEFICIARY,TAppr.CREDIT_LINE,TAppr.GUARANTOR_CREDIT_LINE,TAppr.GUARANTOR_CUSTOMER_ID, " + 
				"TAppr.BORROWER_CATEGORY_CODE_AT,TAppr.BORROWER_CATEGORY_CODE,TAppr.PURPOSE_OF_ADVANCE_AT, " + 
				"TAppr.PURPOSE_OF_ADVANCE,TAppr.TYPE_OF_ADVANCE_AT,TAppr.TYPE_OF_ADVANCE,TAppr.NATURE_OF_ADVANCE_AT, " + 
				"TAppr.NATURE_OF_ADVANCE,TAppr.GUARANTEE_COVER_CODE_AT,TAppr.GUARANTEE_COVER_CODE, " + 
				"TAppr.PERFORMANCE_CLASS_AT,TAppr.PERFORMANCE_CLASS,TAppr.LCY_EQUIV_INCEPTION,TAppr.EXCHANGE_RATE, " + 
				"Format(TAppr.OPTION_EXERCISE_DATE, 'dd-MM-yyyy') OPTION_EXERCISE_DATE," +
				"TAppr.FUTURES_MARKET_PRICE, " + 
				"TAppr.FUTURES_COST_PRICE,TAppr.FUT_VAR_MARGIN,TAppr.CONTRACT_ATTRIBUTE_1_AT,TAppr.CONTRACT_ATTRIBUTE_1, " + 
				"TAppr.CONTRACT_ATTRIBUTE_2_AT,TAppr.CONTRACT_ATTRIBUTE_2,TAppr.CONTRACT_ATTRIBUTE_3_AT, " + 
				"TAppr.CONTRACT_ATTRIBUTE_3,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CONTRACT_EXTRAS TAppr " + 
				"Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		


		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getContractSequenceNumber();
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),objParams,getContractExtrasMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}	
	public List<ContractIssuesVb> getQueryResultsForIssues(ContractIssuesVb dObj){

		List<ContractIssuesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select TAppr.ISSUE_ID,TAppr.ISSUE_CCY, " + 
			"Format(TAppr.NEXT_COUPON_DATE, 'dd-MM-yyyy') NEXT_COUPON_DATE," +
			"TAppr.COUPON_RATE, " + 
			"TAppr.COUPON_FREQUENCY_AT,TAppr.COUPON_FREQUENCY,Format(TAppr.ISSUE_DATE, 'dd-MM-yyyy') ISSUE_DATE, " + 
			"TAppr.ISSUE_TYPE_AT,TAppr.ISSUE_TYPE,TAppr.ISSUE_CATEGORY_AT,TAppr.ISSUE_CATEGORY, " + 
			"TAppr.ISSUE_SHORT_NAME,TAppr.ISSUE_NAME,TAppr.ISSUER_CODE,Format(TAppr.ISSUE_MATURITY_DATE, " + 
			" 'dd-MM-yyyy') ISSUE_MATURITY_DATE," +
			"TAppr.QUOTED_UNQUOTED_AT,TAppr.QUOTED_UNQUOTED, " + 
			"TAppr.ISSUE_PORTFOLIO_TYPE_AT,TAppr.ISSUE_PORTFOLIO_TYPE,TAppr.ISSUE_GOVT_NONGOV_AT, " + 
			"TAppr.ISSUE_GOVT_NONGOV,TAppr.ISSUE_MARKET_TYPE_AT,TAppr.ISSUE_MARKET_TYPE,TAppr.GUARANTOR, " + 
			"TAppr.COUPON_INDEX_AT,TAppr.COUPON_INDEX,Format(TAppr.LAST_COUPON_DATE, 'dd-MM-yyyy') LAST_COUPON_DATE, " + 
			"TAppr.INTEREST_BASIS_NT,TAppr.ACCRUAL_BASIS,TAppr.YIELD_BASIS,TAppr.ISSUE_ATTRIBUTE_1_AT, " + 
			"TAppr.ISSUE_ATTRIBUTE_1,TAppr.ISSUE_ATTRIBUTE_2_AT,TAppr.ISSUE_ATTRIBUTE_2,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CONTRACT_ISSUES TAppr " + 
			"Where TAppr.ISSUE_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getIssueId();
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),objParams,getContractIssuesMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}
	public List<ContractLegsVb> getQueryResultsLegs(ContractLegsVb dObj){

		List<ContractLegsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.LEG_INDICATOR,TAppr.NOMINAL_VALUE_FCY,TAppr.NOMINAL_VALUE_LCY,Format(TAppr.LEG_MATURITY_DATE, " + 
			" 'dd-MM-yyyy') LEG_MATURITY_DATE," +
			"TAppr.CURRENCY,Format(TAppr.NEXT_REPRICING_DATE, " + 
			" 'dd-MM-yyyy') NEXT_REPRICING_DATE," +
			"TAppr.FIXED_FLOATING_IND_AT,TAppr.FIXED_FLOATING_IND, " + 
			"TAppr.INTEREST_BASIS_NT,TAppr.INTEREST_BASIS,TAppr.REPRICING_FREQUENCY_AT,TAppr.REPRICING_FREQUENCY, " + 
			"TAppr.LEG_INTEREST_RATE,TAppr.COUPON_RATE,TAppr.BILLING_CYCLE_NT,TAppr.INT_PAYMENT_FREQUENCY, " + 
			"TAppr.SPOT_RATE_CCY_BOUGHT_SOLD,TAppr.LEG_TYPE_AT,TAppr.LEG_TYPE,TAppr.CCY_OTHER_LEG, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CONTRACT_LEGS TAppr " + 
			"Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getContractSequenceNumber());
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),objParams,getContractLegsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}	
/*	public List<ContractTreasuryVb> getQueryResultsForTreasury(ContractTreasuryVb dObj){
		Vector<Object> params = new Vector<Object>();
		String query = new String("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.ISSUE_ID,TAppr.DEAL_SEQUENCE_NUMBER,TAppr.QTY_TRADED,TAppr.BUY_SELL_IND,TAppr.PRICE, " + 
			"TAppr.YIELD,Format(TAppr.ISSUE_DATE, 'dd-MM-yyyy') ISSUE_DATE,Format(TAppr.DEAL_DATE, " + 
			" 'dd-MM-yyyy') DEAL_DATE,Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE,Format(TAppr.MATURITY_DATE, " + 
			" 'dd-MM-yyyy') MATURITY_DATE,Format(TAppr.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE, " + 
			"TAppr.SETTLEMENT_VALUE,TAppr.DEAL_STATE,TAppr.TRADE_CCY,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CONTRACT_TREASURY TAppr " +
			" where TAppr.CONTRACT_SEQUENCE_NUMBER = '"+dObj.getContractSequenceNumber()+"'");
		try
		{
			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, ISSUE_ID, DEAL_SEQUENCE_NUMBER";
			return getJdbcTemplate().query(query, getContractTreasuryMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForTreasury Exception :   ");
			return null;
		}
	}
*/	
	@Override
	protected List<ContractsVb> selectApprovedRecord(ContractsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<ContractsVb> doSelectPendingRecord(ContractsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "Contracts";
		serviceDesc = "Contracts";
		tableName = "CONTRACTS";
		childTableName = "CONTRACTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(ContractsVb records){return records.getStatus();}

	@Override
	protected void setStatus(ContractsVb vObject,int status){vObject.setStatus(status);}

	@Override
	protected int doInsertionAppr(ContractsVb vObject){
		String query = "Insert Into CONTRACTS( " + 
		"CONTRACT_SEQUENCE_NUMBER, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, RECORD_TYPE_NT, " + 
			" RECORD_TYPE, SOURCE_ID_NT, SOURCE_ID, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, " + 
			" ISSUE_ID, DEAL_TYPE, DEAL_SUB_TYPE, START_DATE, MATURITY_DATE, SETTLEMENT_DATE, " + 
			" DAYS_REMAINING_MAT, DAYS_START_MAT, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CONTRACT_STATUS_NT, " + 
			" CONTRACT_STATUS, PRINCIPAL_GL, PRINCIPAL_AMOUNT, MIS_CURRENCY, POOL_CODE, INTEREST_RATE, " + 
			" COST_OF_FUNDS_RATE, GL_ENRICH_ID, DATE_LAST_MODIFIED, DATE_CREATION, STATUS_NT, " + 
			" STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getContractSequenceNumber(), vObject.getCountry(), vObject.getLeBook(),
			 vObject.getCustomerId(), vObject.getContractId(), vObject.getRecordTypeNt(), vObject.getRecordType(),
			 vObject.getSourceIdNt(), vObject.getSourceId(), vObject.getVisionOuc(), vObject.getVisionSbuAt(),
			 vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getIssueId(), vObject.getDealType(),
			 vObject.getDealSubType(),vObject.getStartDate(),vObject.getMaturityDate(),vObject.getSettlementDate() , vObject.getDaysRemainingMat(), vObject.getDaysStartMat(),
			 vObject.getAccrualStatusNt(), vObject.getAccrualStatus(), vObject.getContractStatusNt(),
			 vObject.getContractStatus(), vObject.getPrincipalGl(), vObject.getPrincipalAmt(),
			 vObject.getMisCurrency(), vObject.getPoolCode(), vObject.getInterestRate(), vObject.getCostOfFundsRate(),
			 vObject.getGlEnrichId(), vObject.getStatusNt(), vObject.getStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(ContractsVb vObject){
		String query = "Insert Into CONTRACTS_PEND( " + 
		"CONTRACT_SEQUENCE_NUMBER, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, RECORD_TYPE_NT, " + 
			" RECORD_TYPE, SOURCE_ID_NT, SOURCE_ID, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, " + 
			" ISSUE_ID, DEAL_TYPE, DEAL_SUB_TYPE, START_DATE, MATURITY_DATE, SETTLEMENT_DATE, " + 
			" DAYS_REMAINING_MAT, DAYS_START_MAT, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CONTRACT_STATUS_NT, " + 
			" CONTRACT_STATUS, PRINCIPAL_GL, PRINCIPAL_AMOUNT, MIS_CURRENCY, POOL_CODE, INTEREST_RATE, " + 
			" COST_OF_FUNDS_RATE, GL_ENRICH_ID, DATE_LAST_MODIFIED, DATE_CREATION, STATUS_NT, " + 
			" STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getContractSequenceNumber(), vObject.getCountry(), vObject.getLeBook(),
			 vObject.getCustomerId(), vObject.getContractId(), vObject.getRecordTypeNt(), vObject.getRecordType(),
			 vObject.getSourceIdNt(), vObject.getSourceId(), vObject.getVisionOuc(), vObject.getVisionSbuAt(),
			 vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getIssueId(), vObject.getDealType(),
			 vObject.getDealSubType(),vObject.getStartDate(),vObject.getMaturityDate(),vObject.getSettlementDate() ,vObject.getDaysRemainingMat(), vObject.getDaysStartMat(),
			 vObject.getAccrualStatusNt(), vObject.getAccrualStatus(), vObject.getContractStatusNt(),
			 vObject.getContractStatus(), vObject.getPrincipalGl(), vObject.getPrincipalAmt(),
			 vObject.getMisCurrency(), vObject.getPoolCode(), vObject.getInterestRate(), vObject.getCostOfFundsRate(),
			 vObject.getGlEnrichId(), vObject.getStatusNt(), vObject.getStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(ContractsVb vObject){
		String query = "Insert Into CONTRACTS_PEND( " + 
		"CONTRACT_SEQUENCE_NUMBER, COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, RECORD_TYPE_NT, " + 
			" RECORD_TYPE, SOURCE_ID_NT, SOURCE_ID, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, " + 
			" ISSUE_ID, DEAL_TYPE, DEAL_SUB_TYPE," +
			" START_DATE, MATURITY_DATE, SETTLEMENT_DATE, " + 
			" DAYS_REMAINING_MAT, DAYS_START_MAT, ACCRUAL_STATUS_NT, ACCRUAL_STATUS, CONTRACT_STATUS_NT, " + 
			" CONTRACT_STATUS, PRINCIPAL_GL, PRINCIPAL_AMOUNT, MIS_CURRENCY, POOL_CODE, INTEREST_RATE, " + 
			" COST_OF_FUNDS_RATE, GL_ENRICH_ID, DATE_LAST_MODIFIED, DATE_CREATION, STATUS_NT, " + 
			" STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  " + 
			"CONVERT(date, ?, 103),  " + 
			"CONVERT(date, ?, 103),  " + 
			"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getContractSequenceNumber(), vObject.getCountry(), vObject.getLeBook(), 
			 vObject.getCustomerId(), vObject.getContractId(), vObject.getRecordTypeNt(), vObject.getRecordType(), 
			 vObject.getSourceIdNt(), vObject.getSourceId(), vObject.getVisionOuc(), vObject.getVisionSbuAt(), 
			 vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getIssueId(), vObject.getDealType(), 
			 vObject.getDealSubType(), 
			 vObject.getStartDate(), vObject.getMaturityDate(), vObject.getSettlementDate(), vObject.getDaysRemainingMat(), vObject.getDaysStartMat(), 
			 vObject.getAccrualStatusNt(), vObject.getAccrualStatus(), vObject.getContractStatusNt(), 
			 vObject.getContractStatus(), vObject.getPrincipalGl(), vObject.getPrincipalAmt(), 
			 vObject.getMisCurrency(), vObject.getPoolCode(), vObject.getInterestRate(), vObject.getCostOfFundsRate(), 
			 vObject.getGlEnrichId(), vObject.getDateCreation(), vObject.getStatusNt(), vObject.getStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(ContractsVb vObject){
		String query = "Update CONTRACTS Set " + 
		"RECORD_TYPE_NT = ?, RECORD_TYPE = ?, SOURCE_ID_NT = ?, VISION_OUC = ?, VISION_SBU_AT = ?, " + 
		" VISION_SBU = ?, ACCOUNT_OFFICER = ?, ISSUE_ID = ?, DEAL_TYPE = ?, DEAL_SUB_TYPE = ?, " + 
		" START_DATE = CONVERT(date, ?, 103), MATURITY_DATE = CONVERT(date, ?, 103), SETTLEMENT_DATE = CONVERT(datetime, ?, 103)" + 
		" , DAYS_REMAINING_MAT = ?, DAYS_START_MAT = ?, ACCRUAL_STATUS_NT = ?, " + 
		" ACCRUAL_STATUS = ?, CONTRACT_STATUS_NT = ?, CONTRACT_STATUS = ?, PRINCIPAL_GL = ?, " + 
		" PRINCIPAL_AMOUNT = ?, MIS_CURRENCY = ?, POOL_CODE = ?, INTEREST_RATE = ?, COST_OF_FUNDS_RATE = ?, " + 
		" GL_ENRICH_ID = ?, DATE_LAST_MODIFIED = GetDate(), STATUS_NT = ?, STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ? " + 
		" Where CONTRACT_SEQUENCE_NUMBER = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And CUSTOMER_ID = ? " +
		" And CONTRACT_ID = ? " +
		" And SOURCE_ID = ? ";

		Object args[] = {vObject.getRecordTypeNt(), vObject.getRecordType(), vObject.getSourceIdNt(),
		 vObject.getVisionOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(),
		 vObject.getIssueId(), vObject.getDealType(), vObject.getDealSubType(), vObject.getStartDate(),
		 vObject.getMaturityDate(), vObject.getSettlementDate(), vObject.getDaysRemainingMat(),
		 vObject.getDaysStartMat(), vObject.getAccrualStatusNt(), vObject.getAccrualStatus(),
		 vObject.getContractStatusNt(), vObject.getContractStatus(), vObject.getPrincipalGl(),
		 vObject.getPrincipalAmt(), vObject.getMisCurrency(), vObject.getPoolCode(), vObject.getInterestRate(),
		 vObject.getCostOfFundsRate().replaceAll(",", ""), vObject.getGlEnrichId(), vObject.getStatusNt(), vObject.getStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getContractSequenceNumber(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getCustomerId(), 
		vObject.getContractId(), 
		vObject.getSourceId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(ContractsVb vObject){
		String query = "Update CONTRACTS_PEND Set " + 
		"RECORD_TYPE_NT = ?, RECORD_TYPE = ?, SOURCE_ID_NT = ?, VISION_OUC = ?, VISION_SBU_AT = ?," +
		" VISION_SBU = ?, ACCOUNT_OFFICER = ?, ISSUE_ID = ?, DEAL_TYPE = ?, DEAL_SUB_TYPE = ?," +
		" START_DATE = CONVERT(date, ?, 103), MATURITY_DATE = CONVERT(date, ?, 103), SETTLEMENT_DATE = CONVERT(datetime, ?, 103)," +
		" DAYS_REMAINING_MAT = ?, DAYS_START_MAT = ?, ACCRUAL_STATUS_NT = ?," +
		" ACCRUAL_STATUS = ?, CONTRACT_STATUS_NT = ?, CONTRACT_STATUS = ?, PRINCIPAL_GL = ?," +
		" PRINCIPAL_AMOUNT = ?, MIS_CURRENCY = ?, POOL_CODE = ?, INTEREST_RATE = ?, COST_OF_FUNDS_RATE = ?," +
		" GL_ENRICH_ID = ?, DATE_LAST_MODIFIED = GetDate(), STATUS_NT = ?, STATUS = ?, RECORD_INDICATOR_NT = ?," +
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ? " + 
		"Where CONTRACT_SEQUENCE_NUMBER = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And CUSTOMER_ID = ? " +
		" And CONTRACT_ID = ? " +
		" And SOURCE_ID = ? ";

		Object args[] = {vObject.getRecordTypeNt(), vObject.getRecordType(), vObject.getSourceIdNt(),  
		 vObject.getVisionOuc(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), 
		 vObject.getIssueId(), vObject.getDealType(), vObject.getDealSubType(), vObject.getStartDate(), 
		 vObject.getMaturityDate(), vObject.getSettlementDate(), vObject.getDaysRemainingMat(), 
		 vObject.getDaysStartMat(), vObject.getAccrualStatusNt(), vObject.getAccrualStatus(),  
		 vObject.getContractStatusNt(), vObject.getContractStatus(), vObject.getPrincipalGl(),  
		 vObject.getPrincipalAmt(), vObject.getMisCurrency(), vObject.getPoolCode(), vObject.getInterestRate(),
		 vObject.getCostOfFundsRate().replaceAll(",", ""), vObject.getGlEnrichId(), vObject.getStatusNt(), vObject.getStatus(), 
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getContractSequenceNumber(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getCustomerId(), 
		vObject.getContractId(), 
		vObject.getSourceId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(ContractsVb vObject){
		String query = "Delete From CONTRACTS Where " + 
		"CONTRACT_SEQUENCE_NUMBER = ? And " + 
		"COUNTRY = ? And " + 
		"LE_BOOK = ? And " + 
		"CUSTOMER_ID = ? And " + 
		"CONTRACT_ID = ? And " + 
		"SOURCE_ID = ? " ;

		Object args[] = {vObject.getContractSequenceNumber(), vObject.getCountry(), vObject.getLeBook(), 
			 vObject.getCustomerId(), vObject.getContractId(), vObject.getSourceId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(ContractsVb vObject){
		String query = "Delete From CONTRACTS_PEND Where " + 
		"CONTRACT_SEQUENCE_NUMBER = ? And " + 
		"COUNTRY = ? And " + 
		"LE_BOOK = ? And " + 
		"CUSTOMER_ID = ? And " + 
		"CONTRACT_ID = ? And " + 
		"SOURCE_ID = ? " ;

		Object args[] = {vObject.getContractSequenceNumber(), vObject.getCountry(), vObject.getLeBook(), 
			 vObject.getCustomerId(), vObject.getContractId(), vObject.getSourceId()};

		return getJdbcTemplate().update(query,args);
	}
	public int getCountExtras(ContractsVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select COUNT(1) From CONTRACT_EXTRAS TAppr Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObDlyVb.getCountry() == null || vObDlyVb.getLeBook() == null || vObDlyVb.getAccountOfficer() == null){
			return 0;
		}
		objParams[0] =vObDlyVb.getContractSequenceNumber();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountLegs(ContractsVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select COUNT(1) From CONTRACT_LEGS TAppr Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getContractSequenceNumber();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int getCountSchudles(ContractsVb vObDlyVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select COUNT(1) From CONTRACT_SCHEDULES TAppr Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getContractSequenceNumber();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOds(ContractsVb vObDlyVb){
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select COUNT(1) From CONTRACT_ODS TAppr Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getContractSequenceNumber();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int getCountLoans(ContractsVb vObDlyVb){
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select COUNT(1) From CONTRACT_LOANS TAppr Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getContractSequenceNumber();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int getCountDpd(ContractsVb vObDlyVb){
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select COUNT(1) From CONTRACT_DPD TAppr Where TAppr.CONTRACT_SEQUENCE_NUMBER = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObDlyVb.getContractSequenceNumber();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public List<ContractsVb> getCustomeName(ContractsVb dObj)
	{
		List<ContractsVb> collTemp = null;
		 String query = "select CUSTOMER_NAME from CUSTOMERS where COUNTRY = '"+dObj.getCountry()+"' And LE_BOOK = '"+dObj.getLeBook()+"' And Customer_id = '"+dObj.getCustomerId()+"'";
		try
		{
			collTemp = getJdbcTemplate().query(query, getCutomerNameMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}	
	public List<ContractsVb> getAccountOfficerName(ContractsVb dObj)
	{
		List<ContractsVb> collTemp = null;
		 String query = "SELECT AO_NAME FROM ACCOUNT_OFFICERS where COUNTRY = '"+dObj.getCountry()+"' And LE_BOOK = '"+dObj.getLeBook()+"' And ACCOUNT_OFFICER = '"+dObj.getAccountOfficer()+"'";
		try
		{
			collTemp = getJdbcTemplate().query(query, getAccountOfficerNameMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}	
	public List<ContractsVb> getGlDescription(ContractsVb dObj)
	{
		List<ContractsVb> collTemp = null;
		 String query = "select GL_DESCRIPTION from gl_codes where COUNTRY = '"+dObj.getCountry()+"' And LE_BOOK = '"+dObj.getLeBook()+"' And VISION_GL = '"+dObj.getPrincipalGl()+"'";
		try
		{
			collTemp = getJdbcTemplate().query(query, getGlDescriptionMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
	public List<ContractsVb> getVisionOucDescription(ContractsVb dObj)
	{
		List<ContractsVb> collTemp = null;
		 String query = "SELECT OUC_DESCRIPTION  FROM OUC_CODES where COUNTRY = '"+dObj.getCountry()+"' And LE_BOOK = '"+dObj.getLeBook()+"' And VISION_OUC = '"+dObj.getVisionOuc()+"'";
		try
		{
			collTemp = getJdbcTemplate().query(query, getVisionDescriptionMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}	
	@Override
	protected String frameErrorMessage(ContractsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " CONTRACT_SEQUENCE_NUMBER:" + vObject.getContractSequenceNumber();
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " CUSTOMER_ID:" + vObject.getCustomerId();
			strErrMsg =  strErrMsg + " CONTRACT_ID:" + vObject.getContractId();
			strErrMsg =  strErrMsg + " SOURCE_ID:" + vObject.getSourceId();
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
	public List<ContractsVb> selectApprovedRecordByVKey(ContractsVb dObj){

		List<ContractsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CUSTOMER_ID," +
			"TAppr.CONTRACT_ID,TAppr.RECORD_TYPE_NT, " + 
			"TAppr.RECORD_TYPE,TAppr.SOURCE_ID_NT,TAppr.SOURCE_ID,TAppr.VISION_OUC," +
			"TAppr.VISION_SBU_AT, TAppr.VISION_SBU,TAppr.ACCOUNT_OFFICER," +
			"TAppr.ISSUE_ID,TAppr.DEAL_TYPE,TAppr.DEAL_SUB_TYPE, Format(TAppr.START_DATE, 'dd-MM-yyyy') START_DATE," +
			"Format(TAppr.MATURITY_DATE, 'dd-MM-yyyy') MATURITY_DATE, Format(TAppr.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE, " + 
			"TAppr.DAYS_REMAINING_MAT,TAppr.DAYS_START_MAT,TAppr.ACCRUAL_STATUS_NT,TAppr.ACCRUAL_STATUS, " + 
			"TAppr.CONTRACT_STATUS_NT,TAppr.CONTRACT_STATUS,TAppr.PRINCIPAL_GL, TAppr.PRINCIPAL_AMOUNT, " + 
			"TAppr.MIS_CURRENCY,TAppr.POOL_CODE,TAppr.INTEREST_RATE,TAppr.COST_OF_FUNDS_RATE, " + 
			"TAppr.GL_ENRICH_ID,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.STATUS_NT, " + 
			"TAppr.STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS From CONTRACTS TAppr " + 
			"Where TAppr.COUNTRY = ?  " +
			"And TAppr.LE_BOOK = ?  And TAppr.CUSTOMER_ID = ?  And TAppr.CONTRACT_ID = ?  And TAppr.SOURCE_ID = ? AND TAppr.RECORD_TYPE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getCustomerId());	//[CUSTOMER_ID]
		objParams[3] = new String(dObj.getContractId());	//[CONTRACT_ID]
		objParams[4] = new Integer(dObj.getSourceId());	//[SOURCE_ID]
		objParams[5] = dObj.getRecordType();	//[RECORD_TYPE]
		
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<ContractsVb> selectPendingRecordByVKey(ContractsVb dObj){

		List<ContractsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CUSTOMER_ID," +
			"TAppr.CONTRACT_ID,TAppr.RECORD_TYPE_NT, " + 
			"TAppr.RECORD_TYPE,TAppr.SOURCE_ID_NT,TAppr.SOURCE_ID,TAppr.VISION_OUC," +
			"TAppr.VISION_SBU_AT, TAppr.VISION_SBU,TAppr.ACCOUNT_OFFICER," +
			"TAppr.ISSUE_ID,TAppr.DEAL_TYPE,TAppr.DEAL_SUB_TYPE, Format(TAppr.START_DATE, 'dd-MM-yyyy') START_DATE," +
			"Format(TAppr.MATURITY_DATE, 'dd-MM-yyyy') MATURITY_DATE, Format(TAppr.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE, " + 
			"TAppr.DAYS_REMAINING_MAT,TAppr.DAYS_START_MAT,TAppr.ACCRUAL_STATUS_NT,TAppr.ACCRUAL_STATUS, " + 
			"TAppr.CONTRACT_STATUS_NT,TAppr.CONTRACT_STATUS,TAppr.PRINCIPAL_GL, TAppr.PRINCIPAL_AMOUNT, " + 
			"TAppr.MIS_CURRENCY,TAppr.POOL_CODE,TAppr.INTEREST_RATE,TAppr.COST_OF_FUNDS_RATE, " + 
			"TAppr.GL_ENRICH_ID,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.STATUS_NT, " + 
			"TAppr.STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS From CONTRACTS_PEND TAppr " + 
			"Where TAppr.COUNTRY = ? And TAppr.LE_BOOK = ?  And TAppr.CUSTOMER_ID = ?  And TAppr.CONTRACT_ID = ?  " +
			"And TAppr.SOURCE_ID = ? AND TAppr.RECORD_TYPE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getCustomerId());	//[CUSTOMER_ID]
		objParams[3] = new String(dObj.getContractId());	//[CONTRACT_ID]
		objParams[4] = new Integer(dObj.getSourceId());	//[SOURCE_ID]
		objParams[5] = dObj.getRecordType();	//[RECORD_TYPE]
		
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	protected ExceptionCode doInsertRecordForNonTrans(ContractsVb vObject) throws RuntimeCustomException{
		List<ContractsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Add";
		strErrorDesc  = "";
		strCurrentOperation = "Add";
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecordByVKey(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int staticDeletionFlag = getStatus(collTemp.get(0));
			if (staticDeletionFlag == Constants.PASSIVATE){
				logger.info("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			else
			{
				logger.info("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}

		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = selectPendingRecordByVKey(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0){
			ContractsVb vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getRecordIndicator() == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}else{
			//Get the Auto generated Sequence Id
			CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
			CallableStatementCallback callBack = (CallableStatementCallback)creator;
			ContractsVb tmpContractsVb = (ContractsVb) getJdbcTemplate().execute(creator, callBack);
			// Try inserting the record
			vObject.setContractSequenceNumber(tmpContractsVb.getContractSequenceNumber());
			vObject.setVerifier(0); 
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private ContractsVb vObject = null;
		public MyCallableStatementCreator(ContractsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_GET_CONTRACT_SEQUENCE(?)}");
			cs.registerOutParameter(1, java.sql.Types.INTEGER);
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
			cs.execute();
		    vObject.setContractSequenceNumber(String.valueOf(cs.getInt(1)));
            return vObject;
		}
	}

	@Override
	protected String getAuditString(ContractsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getContractSequenceNumber());
			strAudit.append("!|#");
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

			if(vObject.getCustomerId() != null)
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getContractId() != null)
				strAudit.append(vObject.getContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRecordTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordType());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceIdNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceId());
			strAudit.append("!|#");
			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getVisionSbuAt());
			strAudit.append("!|#");
			if(vObject.getVisionSbu() != null)
				strAudit.append(vObject.getVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountOfficer() != null)
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getIssueId() != null)
				strAudit.append(vObject.getIssueId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDealType() != null)
				strAudit.append(vObject.getDealType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDealSubType() != null)
				strAudit.append(vObject.getDealSubType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getStartDate() != null)
				strAudit.append(vObject.getStartDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMaturityDate() != null)
				strAudit.append(vObject.getMaturityDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSettlementDate() != null)
				strAudit.append(vObject.getSettlementDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getDaysRemainingMat());
			strAudit.append("!|#");
			strAudit.append(vObject.getDaysStartMat());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccrualStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccrualStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getContractStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getContractStatus());
			strAudit.append("!|#");
			if(vObject.getPrincipalGl() != null)
				strAudit.append(vObject.getPrincipalGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPrincipalAmt());
			strAudit.append("!|#");
			if(vObject.getMisCurrency() != null)
				strAudit.append(vObject.getMisCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPoolCode() != null)
				strAudit.append(vObject.getPoolCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getInterestRate());
			strAudit.append("!|#");
			strAudit.append(vObject.getCostOfFundsRate());
			strAudit.append("!|#");
			if(vObject.getGlEnrichId() != null)
				strAudit.append(vObject.getGlEnrichId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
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

}
