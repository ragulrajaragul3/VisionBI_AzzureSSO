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
import com.vision.vb.LoansProductChargesVb;
import com.vision.vb.LoansProductChargesVb;

public class LoansProductChargesDao extends AbstractDao<LoansProductChargesVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LoansProductChargesVb creditProductVb = new LoansProductChargesVb();
				creditProductVb.setCountry(rs.getString("COUNTRY"));
				creditProductVb.setLeBook(rs.getString("LE_BOOK"));
				creditProductVb.setProductCode(rs.getString("PRODUCT_CODE"));
				creditProductVb.setCurrency(rs.getString("CURRENCY"));
				creditProductVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				creditProductVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				creditProductVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				creditProductVb.setOutstandingBalanceType(rs.getString("OUTSTANDING_BALANCE_TYPE"));
				creditProductVb.setInterestType(rs.getString("INTEREST_TYPE"));
				creditProductVb.setFlRateOfInterest(rs.getString("FL_RATE_OF_INTEREST"));
				creditProductVb.setFxRateOfInterest(rs.getString("FX_RATE_OF_INTEREST"));
				creditProductVb.setTaxOnInterest(rs.getString("TAX_ON_INTEREST"));
				creditProductVb.setLoanProcessingFee(rs.getString("LOAN_PROCESSING_FEE"));
				creditProductVb.setChequeReturnCharges(rs.getString("CHEQUE_RETURN_CHARGES"));
				creditProductVb.setLateRePaymentPenaltyFees(rs.getString("LATE_REPAYMENT_PENALTY_FEES"));
				creditProductVb.setPermChargeFloatRateLoan(rs.getString("PERM_CHARGE_FLOAT_RATE_LOAN"));
				creditProductVb.setPermChargeFixedRateLoan(rs.getString("PERM_CHARGE_FIXED_RATE_LOAN"));
				creditProductVb.setLoanCancellationCharge(rs.getString("LOAN_CANCELLATION_CHARGE"));
				creditProductVb.setForceClosureCharge(rs.getString("FORCE_CLOSURE_CHARGE"));
				creditProductVb.setChequeSwapFee(rs.getString("CHEQUE_SWAP_FEE"));
				creditProductVb.setDupStatementFees(rs.getString("DUP_STATEMENT_FEES"));
				creditProductVb.setDupInterestCertificateFees(rs.getString("DUP_INTEREST_CERTIFICATE_FEES"));
				creditProductVb.setDupAmortizeScheduleFees(rs.getString("DUP_AMORTIZE_SCHEDULE_FEES"));
				creditProductVb.setDocumentissuanceFees(rs.getString("DOCUMENT_ISSUANCE_FEES"));
				creditProductVb.setCustReqDocumentFees(rs.getString("CUST_REQ_DOCUMENT_FEES"));
				creditProductVb.setNoDueCerificate(rs.getString("NO_DUE_CERIFICATE"));
				creditProductVb.setIssuanceOfCreditRep(rs.getString("ISSUANCE_OF_CREDIT_REP"));
				creditProductVb.setFlRateOfInterestDesc(rs.getString("FL_RATE_OF_INTEREST_DESC"));
				creditProductVb.setFxRateOfInterestDesc(rs.getString("FX_RATE_OF_INTEREST_DESC"));
				creditProductVb.setTaxOnInterestDesc(rs.getString("TAX_ON_INTEREST_DESC"));
				creditProductVb.setLoanProcessingFeeDesc(rs.getString("LOAN_PROCESSING_FEE_DESC"));
				creditProductVb.setChequeReturnChargesDesc(rs.getString("CHEQUE_RETURN_CHARGES_DESC"));
				creditProductVb.setLateRePaymentPenaltyFeesDesc(rs.getString("LATE_REPAYMENT_PENALTY_DESC"));
				creditProductVb.setPermChargeFloatRateLoanDesc(rs.getString("PERM_CHARGE_FLOAT_DESC"));
				creditProductVb.setPermChargeFixedRateLoanDesc(rs.getString("PERM_CHARGE_FIXED_DESC"));
				creditProductVb.setLoanCancellationChargeDesc(rs.getString("LOAN_CANCE_CHARGE_DESC"));
				creditProductVb.setForceClosureChargeDesc(rs.getString("FORCE_CLOSURE_CHARGE_DESC"));
				creditProductVb.setChequeSwapFeeDesc(rs.getString("CHEQUE_SWAP_FEE_DESC"));
				creditProductVb.setDupStatementFeesDesc(rs.getString("DUP_STATEMENT_FEES_DESC"));
				creditProductVb.setDupInterestCertificateFeesDesc(rs.getString("DUP_INTEREST_CERT_FEES_DESC"));
				creditProductVb.setDupAmortizeScheduleFeesDesc(rs.getString("DUP_AMORTIZE_SCH_FEES_DESC"));
				creditProductVb.setDocumentissuanceFeesDesc(rs.getString("DOCUMENT_ISSU_FEES_DESC"));
				creditProductVb.setCustReqDocumentFeesDesc(rs.getString("CUST_REQ_DOCUMENT_FEES_DESC"));
				creditProductVb.setNoDueCerificateDesc(rs.getString("NO_DUE_CERIFICATE_DESC"));
				creditProductVb.setIssuanceOfCreditRepDesc(rs.getString("ISSUANCE_OF_CREDIT_REP_DESC"));				
				creditProductVb.setLoanProdChagesStatusNt(rs.getInt("LOAN_PROD_CHAGES_STATUS_NT"));
				creditProductVb.setLoanProdChagesStatus(rs.getInt("LOAN_PROD_CHAGES_STATUS"));
				creditProductVb.setDbStatus(rs.getInt("LOAN_PROD_CHAGES_STATUS"));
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
	
	public List<LoansProductChargesVb> getQueryPopupResults(LoansProductChargesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.PRODUCT_CODE, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT_CODE) PRODUCT_CODE_DESC,TAppr.CURRENCY,"
				+ "TAppr.INTEREST_BASIS_NT,TAppr.INTEREST_BASIS, TAppr.OUTSTANDING_BALANCE_TYPE, TAppr.INTEREST_TYPE, TAppr.FL_RATE_OF_INTEREST, "
				+ "TAppr.FX_RATE_OF_INTEREST, TAppr.TAX_ON_INTEREST, TAppr.LOAN_PROCESSING_FEE, TAppr.CHEQUE_RETURN_CHARGES, TAppr.LATE_REPAYMENT_PENALTY_FEES, "
				+ "TAppr.PERM_CHARGE_FLOAT_RATE_LOAN, TAppr.PERM_CHARGE_FIXED_RATE_LOAN, TAppr.LOAN_CANCELLATION_CHARGE, TAppr.FORCE_CLOSURE_CHARGE, "
				+ "TAppr.CHEQUE_SWAP_FEE, TAppr.DUP_STATEMENT_FEES, TAppr.DUP_INTEREST_CERTIFICATE_FEES, TAppr.DUP_AMORTIZE_SCHEDULE_FEES, "
				+ "TAppr.DOCUMENT_ISSUANCE_FEES, TAppr.CUST_REQ_DOCUMENT_FEES, TAppr.NO_DUE_CERIFICATE, TAppr.ISSUANCE_OF_CREDIT_REP, "
				+ "TAppr.LOAN_PROD_CHAGES_STATUS_NT, TAppr.LOAN_PROD_CHAGES_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.FL_RATE_OF_INTEREST) FL_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.FX_RATE_OF_INTEREST) FX_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.TAX_ON_INTEREST) TAX_ON_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.LOAN_PROCESSING_FEE) LOAN_PROCESSING_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.CHEQUE_RETURN_CHARGES) CHEQUE_RETURN_CHARGES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.LATE_REPAYMENT_PENALTY_FEES) LATE_REPAYMENT_PENALTY_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.PERM_CHARGE_FLOAT_RATE_LOAN) PERM_CHARGE_FLOAT_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.PERM_CHARGE_FIXED_RATE_LOAN) PERM_CHARGE_FIXED_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.LOAN_CANCELLATION_CHARGE) LOAN_CANCE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.FORCE_CLOSURE_CHARGE) FORCE_CLOSURE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.CHEQUE_SWAP_FEE) CHEQUE_SWAP_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DUP_STATEMENT_FEES) DUP_STATEMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DUP_INTEREST_CERTIFICATE_FEES) DUP_INTEREST_CERT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DUP_AMORTIZE_SCHEDULE_FEES) DUP_AMORTIZE_SCH_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DOCUMENT_ISSUANCE_FEES) DOCUMENT_ISSU_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.CUST_REQ_DOCUMENT_FEES) CUST_REQ_DOCUMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.NO_DUE_CERIFICATE) NO_DUE_CERIFICATE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.ISSUANCE_OF_CREDIT_REP) ISSUANCE_OF_CREDIT_REP_DESC" +
				" From LOANS_PRODUCT_CHARGES TAppr ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From LOANS_PRODUCT_CHARGES_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY AND "
				+ " TPend.LE_BOOK = TAppr.LE_BOOK AND TPend.PRODUCT_CODE = TAppr.PRODUCT_CODE AND TPend.CURRENCY = TAppr.CURRENCY)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK,TPend.PRODUCT_CODE,(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT_CODE) PRODUCT_CODE_DESC,TPend.CURRENCY,"
				+ "TPend.INTEREST_BASIS_NT,TPend.INTEREST_BASIS, TPend.OUTSTANDING_BALANCE_TYPE, TPend.INTEREST_TYPE, TPend.FL_RATE_OF_INTEREST, "
				+ "TPend.FX_RATE_OF_INTEREST, TPend.TAX_ON_INTEREST, TPend.LOAN_PROCESSING_FEE, TPend.CHEQUE_RETURN_CHARGES, TPend.LATE_REPAYMENT_PENALTY_FEES, "
				+ "TPend.PERM_CHARGE_FLOAT_RATE_LOAN, TPend.PERM_CHARGE_FIXED_RATE_LOAN, TPend.LOAN_CANCELLATION_CHARGE, TPend.FORCE_CLOSURE_CHARGE, "
				+ "TPend.CHEQUE_SWAP_FEE, TPend.DUP_STATEMENT_FEES, TPend.DUP_INTEREST_CERTIFICATE_FEES, TPend.DUP_AMORTIZE_SCHEDULE_FEES, "
				+ "TPend.DOCUMENT_ISSUANCE_FEES, TPend.CUST_REQ_DOCUMENT_FEES, TPend.NO_DUE_CERIFICATE, TPend.ISSUANCE_OF_CREDIT_REP, "
				+ "TPend.LOAN_PROD_CHAGES_STATUS_NT, TPend.LOAN_PROD_CHAGES_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.FL_RATE_OF_INTEREST) FL_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.FX_RATE_OF_INTEREST) FX_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.TAX_ON_INTEREST) TAX_ON_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.LOAN_PROCESSING_FEE) LOAN_PROCESSING_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.CHEQUE_RETURN_CHARGES) CHEQUE_RETURN_CHARGES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.LATE_REPAYMENT_PENALTY_FEES) LATE_REPAYMENT_PENALTY_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.PERM_CHARGE_FLOAT_RATE_LOAN) PERM_CHARGE_FLOAT_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.PERM_CHARGE_FIXED_RATE_LOAN) PERM_CHARGE_FIXED_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.LOAN_CANCELLATION_CHARGE) LOAN_CANCE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.FORCE_CLOSURE_CHARGE) FORCE_CLOSURE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.CHEQUE_SWAP_FEE) CHEQUE_SWAP_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DUP_STATEMENT_FEES) DUP_STATEMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DUP_INTEREST_CERTIFICATE_FEES) DUP_INTEREST_CERT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DUP_AMORTIZE_SCHEDULE_FEES) DUP_AMORTIZE_SCH_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DOCUMENT_ISSUANCE_FEES) DOCUMENT_ISSU_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.CUST_REQ_DOCUMENT_FEES) CUST_REQ_DOCUMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.NO_DUE_CERIFICATE) NO_DUE_CERIFICATE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.ISSUANCE_OF_CREDIT_REP) ISSUANCE_OF_CREDIT_REP_DESC" +				
				" From LOANS_PRODUCT_CHARGES_PEND TPend ");
		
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
			
			if (ValidationUtil.isValid(dObj.getOutstandingBalanceType()) && "".equalsIgnoreCase(dObj.getOutstandingBalanceType())){
				params.addElement("%" + dObj.getOutstandingBalanceType().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.OUTSTANDING_BALANCE_TYPE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUTSTANDING_BALANCE_TYPE) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getInterestType()) && !"-1".equalsIgnoreCase(dObj.getInterestType())){
				params.addElement(dObj.getInterestType());
				CommonUtils.addToQuery("TAppr.INTEREST_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_TYPE = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getFlRateOfInterest()))
			{
				params.addElement("%" + dObj.getFlRateOfInterest().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.FL_RATE_OF_INTEREST) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FL_RATE_OF_INTEREST) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getFxRateOfInterest())){
				params.addElement("%" + dObj.getFxRateOfInterest().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.FX_RATE_OF_INTEREST) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FX_RATE_OF_INTEREST) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getTaxOnInterest())){
				params.addElement("%" + dObj.getTaxOnInterest().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TAX_ON_INTEREST) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TAX_ON_INTEREST) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getLoanProcessingFee())){
				params.addElement("%" + dObj.getLoanProcessingFee().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LOAN_PROCESSING_FEE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LOAN_PROCESSING_FEE) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getChequeReturnCharges())){
				params.addElement("%" + dObj.getChequeReturnCharges().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CHEQUE_RETURN_CHARGES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CHEQUE_RETURN_CHARGES) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getLateRePaymentPenaltyFees())){
				params.addElement("%" + dObj.getLateRePaymentPenaltyFees().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LATE_REPAYMENT_PENALTY_FEES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LATE_REPAYMENT_PENALTY_FEES) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPermChargeFloatRateLoan())){
				params.addElement("%" + dObj.getPermChargeFloatRateLoan().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PERM_CHARGE_FLOAT_RATE_LOAN) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PERM_CHARGE_FLOAT_RATE_LOAN) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPermChargeFixedRateLoan())){
				params.addElement("%" + dObj.getPermChargeFixedRateLoan().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PERM_CHARGE_FIXED_RATE_LOAN) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PERM_CHARGE_FIXED_RATE_LOAN) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLoanCancellationCharge())){
				params.addElement("%" + dObj.getLoanCancellationCharge().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LOAN_CANCELLATION_CHARGE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LOAN_CANCELLATION_CHARGE) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getForceClosureCharge())){
				params.addElement("%" + dObj.getForceClosureCharge().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.FORCE_CLOSURE_CHARGE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FORCE_CLOSURE_CHARGE) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getChequeSwapFee())){
				params.addElement("%" + dObj.getChequeSwapFee().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CHEQUE_SWAP_FEE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CHEQUE_SWAP_FEE) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDupStatementFees())){
				params.addElement("%" + dObj.getDupStatementFees().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DUP_STATEMENT_FEES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DUP_STATEMENT_FEES) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDupInterestCertificateFees())){
				params.addElement("%" + dObj.getDupInterestCertificateFees().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DUP_INTEREST_CERTIFICATE_FEES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DUP_INTEREST_CERTIFICATE_FEES) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDupAmortizeScheduleFees())){
				params.addElement("%" + dObj.getDupAmortizeScheduleFees().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DUP_AMORTIZE_SCHEDULE_FEES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DUP_AMORTIZE_SCHEDULE_FEES) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDocumentissuanceFees())){
				params.addElement("%" + dObj.getDocumentissuanceFees().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DOCUMENT_ISSUANCE_FEES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DOCUMENT_ISSUANCE_FEES) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCustReqDocumentFees())){
				params.addElement("%" + dObj.getCustReqDocumentFees().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CUST_REQ_DOCUMENT_FEES) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CUST_REQ_DOCUMENT_FEES) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNoDueCerificate())){
				params.addElement("%" + dObj.getNoDueCerificate().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NO_DUE_CERIFICATE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NO_DUE_CERIFICATE) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIssuanceOfCreditRep())){
				params.addElement("%" + dObj.getIssuanceOfCreditRep().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ISSUANCE_OF_CREDIT_REP) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ISSUANCE_OF_CREDIT_REP) LIKE ?", strBufPending);
			}
			if (dObj.getLoanProdChagesStatus()!=-1){
				params.addElement(dObj.getIssuanceOfCreditRep().toUpperCase());
				CommonUtils.addToQuery("TAppr.LOAN_PROD_CHAGES_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LOAN_PROD_CHAGES_STATUS = ?", strBufPending);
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
	
	public List<LoansProductChargesVb> getQueryResults(LoansProductChargesVb dObj, int intStatus){
		setServiceDefaults();
		List<LoansProductChargesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.PRODUCT_CODE,(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT_CODE) PRODUCT_CODE_DESC,TAppr.CURRENCY,"
				+ "TAppr.INTEREST_BASIS_NT,TAppr.INTEREST_BASIS, TAppr.OUTSTANDING_BALANCE_TYPE, TAppr.INTEREST_TYPE, TAppr.FL_RATE_OF_INTEREST, "
				+ "TAppr.FX_RATE_OF_INTEREST, TAppr.TAX_ON_INTEREST, TAppr.LOAN_PROCESSING_FEE, TAppr.CHEQUE_RETURN_CHARGES, TAppr.LATE_REPAYMENT_PENALTY_FEES, "
				+ "TAppr.PERM_CHARGE_FLOAT_RATE_LOAN, TAppr.PERM_CHARGE_FIXED_RATE_LOAN, TAppr.LOAN_CANCELLATION_CHARGE, TAppr.FORCE_CLOSURE_CHARGE, "
				+ "TAppr.CHEQUE_SWAP_FEE, TAppr.DUP_STATEMENT_FEES, TAppr.DUP_INTEREST_CERTIFICATE_FEES, TAppr.DUP_AMORTIZE_SCHEDULE_FEES, "
				+ "TAppr.DOCUMENT_ISSUANCE_FEES, TAppr.CUST_REQ_DOCUMENT_FEES, TAppr.NO_DUE_CERIFICATE, TAppr.ISSUANCE_OF_CREDIT_REP, "
				+ "TAppr.LOAN_PROD_CHAGES_STATUS_NT, TAppr.LOAN_PROD_CHAGES_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.FL_RATE_OF_INTEREST) FL_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.FX_RATE_OF_INTEREST) FX_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.TAX_ON_INTEREST) TAX_ON_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.LOAN_PROCESSING_FEE) LOAN_PROCESSING_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.CHEQUE_RETURN_CHARGES) CHEQUE_RETURN_CHARGES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.LATE_REPAYMENT_PENALTY_FEES) LATE_REPAYMENT_PENALTY_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.PERM_CHARGE_FLOAT_RATE_LOAN) PERM_CHARGE_FLOAT_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.PERM_CHARGE_FIXED_RATE_LOAN) PERM_CHARGE_FIXED_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.LOAN_CANCELLATION_CHARGE) LOAN_CANCE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.FORCE_CLOSURE_CHARGE) FORCE_CLOSURE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.CHEQUE_SWAP_FEE) CHEQUE_SWAP_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DUP_STATEMENT_FEES) DUP_STATEMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DUP_INTEREST_CERTIFICATE_FEES) DUP_INTEREST_CERT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DUP_AMORTIZE_SCHEDULE_FEES) DUP_AMORTIZE_SCH_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.DOCUMENT_ISSUANCE_FEES) DOCUMENT_ISSU_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.CUST_REQ_DOCUMENT_FEES) CUST_REQ_DOCUMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.NO_DUE_CERIFICATE) NO_DUE_CERIFICATE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TAppr.ISSUANCE_OF_CREDIT_REP) ISSUANCE_OF_CREDIT_REP_DESC" +				
				" From LOANS_PRODUCT_CHARGES TAppr " + 
			" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_CODE = ? AND TAppr.CURRENCY = ?");
		
		String strQueryPend = new String("Select TPend.COUNTRY,TPend.LE_BOOK,TPend.PRODUCT_CODE,(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT_CODE) PRODUCT_CODE_DESC,TPend.CURRENCY,"
				+ "TPend.INTEREST_BASIS_NT,TPend.INTEREST_BASIS, TPend.OUTSTANDING_BALANCE_TYPE, TPend.INTEREST_TYPE, TPend.FL_RATE_OF_INTEREST, "
				+ "TPend.FX_RATE_OF_INTEREST, TPend.TAX_ON_INTEREST, TPend.LOAN_PROCESSING_FEE, TPend.CHEQUE_RETURN_CHARGES, TPend.LATE_REPAYMENT_PENALTY_FEES, "
				+ "TPend.PERM_CHARGE_FLOAT_RATE_LOAN, TPend.PERM_CHARGE_FIXED_RATE_LOAN, TPend.LOAN_CANCELLATION_CHARGE, TPend.FORCE_CLOSURE_CHARGE, "
				+ "TPend.CHEQUE_SWAP_FEE, TPend.DUP_STATEMENT_FEES, TPend.DUP_INTEREST_CERTIFICATE_FEES, TPend.DUP_AMORTIZE_SCHEDULE_FEES, "
				+ "TPend.DOCUMENT_ISSUANCE_FEES, TPend.CUST_REQ_DOCUMENT_FEES, TPend.NO_DUE_CERIFICATE, TPend.ISSUANCE_OF_CREDIT_REP, "
				+ "TPend.LOAN_PROD_CHAGES_STATUS_NT, TPend.LOAN_PROD_CHAGES_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.FL_RATE_OF_INTEREST) FL_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.FX_RATE_OF_INTEREST) FX_RATE_OF_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.TAX_ON_INTEREST) TAX_ON_INTEREST_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.LOAN_PROCESSING_FEE) LOAN_PROCESSING_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.CHEQUE_RETURN_CHARGES) CHEQUE_RETURN_CHARGES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.LATE_REPAYMENT_PENALTY_FEES) LATE_REPAYMENT_PENALTY_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.PERM_CHARGE_FLOAT_RATE_LOAN) PERM_CHARGE_FLOAT_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.PERM_CHARGE_FIXED_RATE_LOAN) PERM_CHARGE_FIXED_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.LOAN_CANCELLATION_CHARGE) LOAN_CANCE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.FORCE_CLOSURE_CHARGE) FORCE_CLOSURE_CHARGE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.CHEQUE_SWAP_FEE) CHEQUE_SWAP_FEE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DUP_STATEMENT_FEES) DUP_STATEMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DUP_INTEREST_CERTIFICATE_FEES) DUP_INTEREST_CERT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DUP_AMORTIZE_SCHEDULE_FEES) DUP_AMORTIZE_SCH_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.DOCUMENT_ISSUANCE_FEES) DOCUMENT_ISSU_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.CUST_REQ_DOCUMENT_FEES) CUST_REQ_DOCUMENT_FEES_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.NO_DUE_CERIFICATE) NO_DUE_CERIFICATE_DESC," +
				"(SELECT CHARGE_DESCRIPTION FROM FEES_CONFIGURATION WHERE CHARGE_ID = TPend.ISSUANCE_OF_CREDIT_REP) ISSUANCE_OF_CREDIT_REP_DESC" +				
				" From LOANS_PRODUCT_CHARGES_PEND TPend " + 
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
	protected List<LoansProductChargesVb> selectApprovedRecord(LoansProductChargesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LoansProductChargesVb> doSelectPendingRecord(LoansProductChargesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(LoansProductChargesVb records){return records.getLoanProdChagesStatus();}
	@Override
	protected void setStatus(LoansProductChargesVb vObject,int status){vObject.setLoanProdChagesStatus(status);}
	
	@Override
	protected int doInsertionAppr(LoansProductChargesVb vObject){
		String query = "Insert Into LOANS_PRODUCT_CHARGES ( COUNTRY, LE_BOOK, PRODUCT_CODE, CURRENCY, INTEREST_BASIS_NT, INTEREST_BASIS, OUTSTANDING_BALANCE_TYPE, "
				+ "INTEREST_TYPE, FL_RATE_OF_INTEREST, FX_RATE_OF_INTEREST, TAX_ON_INTEREST, LOAN_PROCESSING_FEE, CHEQUE_RETURN_CHARGES, LATE_REPAYMENT_PENALTY_FEES, "
				+ "PERM_CHARGE_FLOAT_RATE_LOAN, PERM_CHARGE_FIXED_RATE_LOAN, LOAN_CANCELLATION_CHARGE, FORCE_CLOSURE_CHARGE, CHEQUE_SWAP_FEE, DUP_STATEMENT_FEES, "
				+ "DUP_INTEREST_CERTIFICATE_FEES, DUP_AMORTIZE_SCHEDULE_FEES, DOCUMENT_ISSUANCE_FEES, CUST_REQ_DOCUMENT_FEES, NO_DUE_CERIFICATE, ISSUANCE_OF_CREDIT_REP, "
				+ "LOAN_PROD_CHAGES_STATUS_NT, LOAN_PROD_CHAGES_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,"
				+ "RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
				"Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())"; 
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getOutstandingBalanceType(),vObject.getInterestType(),vObject.getFlRateOfInterest(),vObject.getFxRateOfInterest(),vObject.getTaxOnInterest()
				,vObject.getLoanProcessingFee(),vObject.getChequeReturnCharges(),vObject.getLateRePaymentPenaltyFees(),vObject.getPermChargeFloatRateLoan()
				,vObject.getPermChargeFixedRateLoan(),vObject.getLoanCancellationCharge(),vObject.getForceClosureCharge(),vObject.getChequeSwapFee()
				,vObject.getDupStatementFees(),vObject.getDupInterestCertificateFees(),vObject.getDupAmortizeScheduleFees(),vObject.getDocumentissuanceFees()
				,vObject.getCustReqDocumentFees(),vObject.getNoDueCerificate(),vObject.getIssuanceOfCreditRep(),vObject.getLoanProdChagesStatusNt()
				,vObject.getLoanProdChagesStatus(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPend(LoansProductChargesVb vObject){
		String query = "Insert Into LOANS_PRODUCT_CHARGES_PEND ( COUNTRY, LE_BOOK, PRODUCT_CODE, CURRENCY, INTEREST_BASIS_NT, INTEREST_BASIS, OUTSTANDING_BALANCE_TYPE, "
				+ "INTEREST_TYPE, FL_RATE_OF_INTEREST, FX_RATE_OF_INTEREST, TAX_ON_INTEREST, LOAN_PROCESSING_FEE, CHEQUE_RETURN_CHARGES, LATE_REPAYMENT_PENALTY_FEES, "
				+ "PERM_CHARGE_FLOAT_RATE_LOAN, PERM_CHARGE_FIXED_RATE_LOAN, LOAN_CANCELLATION_CHARGE, FORCE_CLOSURE_CHARGE, CHEQUE_SWAP_FEE, DUP_STATEMENT_FEES, "
				+ "DUP_INTEREST_CERTIFICATE_FEES, DUP_AMORTIZE_SCHEDULE_FEES, DOCUMENT_ISSUANCE_FEES, CUST_REQ_DOCUMENT_FEES, NO_DUE_CERIFICATE, ISSUANCE_OF_CREDIT_REP, "
				+ "LOAN_PROD_CHAGES_STATUS_NT, LOAN_PROD_CHAGES_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,"
				+ "RECORD_INDICATOR_NT,RECORD_INDICATOR,DATE_LAST_MODIFIED,DATE_CREATION) "+
				"Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getOutstandingBalanceType(),vObject.getInterestType(),vObject.getFlRateOfInterest(),vObject.getFxRateOfInterest(),vObject.getTaxOnInterest()
				,vObject.getLoanProcessingFee(),vObject.getChequeReturnCharges(),vObject.getLateRePaymentPenaltyFees(),vObject.getPermChargeFloatRateLoan()
				,vObject.getPermChargeFixedRateLoan(),vObject.getLoanCancellationCharge(),vObject.getForceClosureCharge(),vObject.getChequeSwapFee()
				,vObject.getDupStatementFees(),vObject.getDupInterestCertificateFees(),vObject.getDupAmortizeScheduleFees(),vObject.getDocumentissuanceFees()
				,vObject.getCustReqDocumentFees(),vObject.getNoDueCerificate(),vObject.getIssuanceOfCreditRep(),vObject.getLoanProdChagesStatusNt()
				,vObject.getLoanProdChagesStatus(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPendWithDc(LoansProductChargesVb vObject){
		String query = "Insert Into LOANS_PRODUCT_CHARGES_PEND ( COUNTRY, LE_BOOK, PRODUCT_CODE, CURRENCY, INTEREST_BASIS_NT, INTEREST_BASIS, OUTSTANDING_BALANCE_TYPE, "
				+ "INTEREST_TYPE, FL_RATE_OF_INTEREST, FX_RATE_OF_INTEREST, TAX_ON_INTEREST, LOAN_PROCESSING_FEE, CHEQUE_RETURN_CHARGES, LATE_REPAYMENT_PENALTY_FEES, "
				+ "PERM_CHARGE_FLOAT_RATE_LOAN, PERM_CHARGE_FIXED_RATE_LOAN, LOAN_CANCELLATION_CHARGE, FORCE_CLOSURE_CHARGE, CHEQUE_SWAP_FEE, DUP_STATEMENT_FEES, "
				+ "DUP_INTEREST_CERTIFICATE_FEES, DUP_AMORTIZE_SCHEDULE_FEES, DOCUMENT_ISSUANCE_FEES, CUST_REQ_DOCUMENT_FEES, NO_DUE_CERIFICATE, ISSUANCE_OF_CREDIT_REP, "
				+ "LOAN_PROD_CHAGES_STATUS_NT, LOAN_PROD_CHAGES_STATUS, MAKER, VERIFIER, INTERNAL_STATUS,"
				+ "RECORD_INDICATOR_NT, RECORD_INDICATOR, DATE_LAST_MODIFIED, DATE_CREATION) "+
				"Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getOutstandingBalanceType(),vObject.getInterestType(),vObject.getFlRateOfInterest(),vObject.getFxRateOfInterest(),vObject.getTaxOnInterest()
				,vObject.getLoanProcessingFee(),vObject.getChequeReturnCharges(),vObject.getLateRePaymentPenaltyFees(),vObject.getPermChargeFloatRateLoan()
				,vObject.getPermChargeFixedRateLoan(),vObject.getLoanCancellationCharge(),vObject.getForceClosureCharge(),vObject.getChequeSwapFee()
				,vObject.getDupStatementFees(),vObject.getDupInterestCertificateFees(),vObject.getDupAmortizeScheduleFees(),vObject.getDocumentissuanceFees()
				,vObject.getCustReqDocumentFees(),vObject.getNoDueCerificate(),vObject.getIssuanceOfCreditRep(),vObject.getLoanProdChagesStatusNt()
				,vObject.getLoanProdChagesStatus(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);		
	}
	
	@Override
	protected int doUpdateAppr(LoansProductChargesVb vObject){
		String query = "Update LOANS_PRODUCT_CHARGES Set INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, OUTSTANDING_BALANCE_TYPE = ?, "
				+ "INTEREST_TYPE = ?, FL_RATE_OF_INTEREST = ?, FX_RATE_OF_INTEREST = ?, TAX_ON_INTEREST = ?, LOAN_PROCESSING_FEE = ?, "
				+ "CHEQUE_RETURN_CHARGES = ?, LATE_REPAYMENT_PENALTY_FEES = ?, "
				+ "PERM_CHARGE_FLOAT_RATE_LOAN = ?, PERM_CHARGE_FIXED_RATE_LOAN = ?, LOAN_CANCELLATION_CHARGE = ?, FORCE_CLOSURE_CHARGE = ?, "
				+ "CHEQUE_SWAP_FEE = ?, DUP_STATEMENT_FEES = ?, "
				+ "DUP_INTEREST_CERTIFICATE_FEES = ?, DUP_AMORTIZE_SCHEDULE_FEES = ?, DOCUMENT_ISSUANCE_FEES = ?, CUST_REQ_DOCUMENT_FEES = ?, NO_DUE_CERIFICATE = ?, ISSUANCE_OF_CREDIT_REP = ?, "
				+ "LOAN_PROD_CHAGES_STATUS_NT = ?, LOAN_PROD_CHAGES_STATUS = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS  = ?, "
				+ "RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
				"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getOutstandingBalanceType(),vObject.getInterestType(),vObject.getFlRateOfInterest(),vObject.getFxRateOfInterest(),vObject.getTaxOnInterest()
				,vObject.getLoanProcessingFee(),vObject.getChequeReturnCharges(),vObject.getLateRePaymentPenaltyFees(),vObject.getPermChargeFloatRateLoan()
				,vObject.getPermChargeFixedRateLoan(),vObject.getLoanCancellationCharge(),vObject.getForceClosureCharge(),vObject.getChequeSwapFee()
				,vObject.getDupStatementFees(),vObject.getDupInterestCertificateFees(),vObject.getDupAmortizeScheduleFees(),vObject.getDocumentissuanceFees()
				,vObject.getCustReqDocumentFees(),vObject.getNoDueCerificate(),vObject.getIssuanceOfCreditRep(),vObject.getLoanProdChagesStatusNt()
				,vObject.getLoanProdChagesStatus(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doUpdatePend(LoansProductChargesVb vObject){
		String query = "Update LOANS_PRODUCT_CHARGES_PEND Set INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, OUTSTANDING_BALANCE_TYPE = ?, "
				+ "INTEREST_TYPE = ?, FL_RATE_OF_INTEREST = ?, FX_RATE_OF_INTEREST = ?, TAX_ON_INTEREST = ?, LOAN_PROCESSING_FEE = ?, "
				+ "CHEQUE_RETURN_CHARGES = ?, LATE_REPAYMENT_PENALTY_FEES = ?, "
				+ "PERM_CHARGE_FLOAT_RATE_LOAN = ?, PERM_CHARGE_FIXED_RATE_LOAN = ?, LOAN_CANCELLATION_CHARGE = ?, FORCE_CLOSURE_CHARGE = ?, "
				+ "CHEQUE_SWAP_FEE = ?, DUP_STATEMENT_FEES = ?, "
				+ "DUP_INTEREST_CERTIFICATE_FEES = ?, DUP_AMORTIZE_SCHEDULE_FEES = ?, DOCUMENT_ISSUANCE_FEES = ?, CUST_REQ_DOCUMENT_FEES = ?, NO_DUE_CERIFICATE = ?, ISSUANCE_OF_CREDIT_REP = ?, "
				+ "LOAN_PROD_CHAGES_STATUS_NT = ?, LOAN_PROD_CHAGES_STATUS = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS  = ?, "
				+ "RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
				"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getInterestBasisNt(),vObject.getInterestBasis(),
				vObject.getOutstandingBalanceType(),vObject.getInterestType(),vObject.getFlRateOfInterest(),vObject.getFxRateOfInterest(),vObject.getTaxOnInterest()
				,vObject.getLoanProcessingFee(),vObject.getChequeReturnCharges(),vObject.getLateRePaymentPenaltyFees(),vObject.getPermChargeFloatRateLoan()
				,vObject.getPermChargeFixedRateLoan(),vObject.getLoanCancellationCharge(),vObject.getForceClosureCharge(),vObject.getChequeSwapFee()
				,vObject.getDupStatementFees(),vObject.getDupInterestCertificateFees(),vObject.getDupAmortizeScheduleFees(),vObject.getDocumentissuanceFees()
				,vObject.getCustReqDocumentFees(),vObject.getNoDueCerificate(),vObject.getIssuanceOfCreditRep(),vObject.getLoanProdChagesStatusNt()
				,vObject.getLoanProdChagesStatus(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(LoansProductChargesVb vObject){
		String query = "Delete From LOANS_PRODUCT_CHARGES Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(LoansProductChargesVb vObject){
		String query = "Delete From LOANS_PRODUCT_CHARGES_PEND Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected String frameErrorMessage(LoansProductChargesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY: " + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK: " + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",PRODUCT_CODE: " + vObject.getProductCode();
			strErrMsg =  strErrMsg + ",CURRENCY: " + vObject.getCurrency();
			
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
	protected String getAuditString(LoansProductChargesVb vObject){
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
		
		if(vObject.getOutstandingBalanceType() != null)
			strAudit.append(vObject.getOutstandingBalanceType().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getInterestType() != null)
			strAudit.append(vObject.getInterestType().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getFlRateOfInterest() != null)
		    strAudit.append(vObject.getFlRateOfInterest().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getFxRateOfInterest() != null)
			strAudit.append(vObject.getFxRateOfInterest().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getTaxOnInterest() != null)
			strAudit.append(vObject.getTaxOnInterest().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getLoanProcessingFee() != null)
			strAudit.append(vObject.getLoanProcessingFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getChequeReturnCharges() != null)
			strAudit.append(vObject.getChequeReturnCharges().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getLateRePaymentPenaltyFees() != null)
			strAudit.append(vObject.getLateRePaymentPenaltyFees().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getPermChargeFloatRateLoan() != null)
			strAudit.append(vObject.getPermChargeFloatRateLoan().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getPermChargeFixedRateLoan()!= null)
			strAudit.append(vObject.getPermChargeFixedRateLoan().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getLoanCancellationCharge() != null)
			strAudit.append(vObject.getLoanCancellationCharge().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getForceClosureCharge() != null)
			strAudit.append(vObject.getForceClosureCharge().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getChequeSwapFee() != null)
			strAudit.append(vObject.getChequeSwapFee().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getDupStatementFees() != null)
			strAudit.append(vObject.getDupStatementFees().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getDupInterestCertificateFees() != null)
			strAudit.append(vObject.getDupInterestCertificateFees().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getDupAmortizeScheduleFees() != null)
			strAudit.append(vObject.getDupAmortizeScheduleFees().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getDocumentissuanceFees() != null)
			strAudit.append(vObject.getDocumentissuanceFees().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");		
		
		if(vObject.getDocumentissuanceFees() != null)
			strAudit.append(vObject.getDocumentissuanceFees().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");	
		
		if(vObject.getNoDueCerificate() != null)
			strAudit.append(vObject.getNoDueCerificate().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");	

		if(vObject.getIssuanceOfCreditRep() != null)
			strAudit.append(vObject.getIssuanceOfCreditRep().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");	

		strAudit.append(vObject.getLoanProdChagesStatusNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getLoanProdChagesStatus());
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
		serviceName = "LoanProductCharges";
		serviceDesc = CommonUtils.getResourceManger().getString("loanProductCharges");
		tableName = "LOANS_PRODUCT_CHARGES";
		childTableName = "LOANS_PRODUCT_CHARGES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
