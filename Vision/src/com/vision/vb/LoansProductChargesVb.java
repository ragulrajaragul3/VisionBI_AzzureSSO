package com.vision.vb;

public class LoansProductChargesVb extends CommonVb{
	private String country = "";
	private String leBook = "";
	private String productCode = "";
	private String productCodeDesc = "";
	private String currency = "";
	private int interestBasisNt = 214;
	private int interestBasis = -1;
	private String outstandingBalanceType  = "-1";
	private String interestType = "";
	private String flRateOfInterest = "";
	private String fxRateOfInterest = "";
	private String taxOnInterest = "";
	private String loanProcessingFee = "";
	private String chequeReturnCharges = "";
	private String lateRePaymentPenaltyFees = "";
	private String permChargeFloatRateLoan = "";
	private String permChargeFixedRateLoan = "";
	private String loanCancellationCharge = "";
	private String forceClosureCharge = "";
	private String chequeSwapFee = "";
	private String dupStatementFees = "";
	private String dupInterestCertificateFees = "";
	private String dupAmortizeScheduleFees = "";
	private String documentissuanceFees = "";
	private String custReqDocumentFees = "";
	private String noDueCerificate = "";
	private String issuanceOfCreditRep = "";
	private int loanProdChagesStatusNt = 1;
	private int loanProdChagesStatus = -1;
	private String outstandingBalanceTypeDesc = "";
	private String interestTypeDesc = "";
	private String flRateOfInterestDesc = "";
	private String fxRateOfInterestDesc = "";
	private String taxOnInterestDesc = "";
	private String loanProcessingFeeDesc = "";
	private String chequeReturnChargesDesc = "";
	private String lateRePaymentPenaltyFeesDesc = "";
	private String permChargeFloatRateLoanDesc = "";
	private String permChargeFixedRateLoanDesc = "";
	private String loanCancellationChargeDesc = "";
	private String forceClosureChargeDesc = "";
	private String chequeSwapFeeDesc = "";
	private String dupStatementFeesDesc = "";
	private String dupInterestCertificateFeesDesc = "";
	private String dupAmortizeScheduleFeesDesc = "";
	private String documentissuanceFeesDesc = "";
	private String custReqDocumentFeesDesc = "";
	private String noDueCerificateDesc = "";
	private String issuanceOfCreditRepDesc = "";	
	
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public int getInterestBasisNt() {
		return interestBasisNt;
	}
	public void setInterestBasisNt(int interestBasisNt) {
		this.interestBasisNt = interestBasisNt;
	}
	public int getInterestBasis() {
		return interestBasis;
	}
	public void setInterestBasis(int interestBasis) {
		this.interestBasis = interestBasis;
	}
	public String getOutstandingBalanceType() {
		return outstandingBalanceType;
	}
	public void setOutstandingBalanceType(String outstandingBalanceType) {
		this.outstandingBalanceType = outstandingBalanceType;
	}
	public String getInterestType() {
		return interestType;
	}
	public void setInterestType(String interestType) {
		this.interestType = interestType;
	}
	public String getTaxOnInterest() {
		return taxOnInterest;
	}
	public void setTaxOnInterest(String taxOnInterest) {
		this.taxOnInterest = taxOnInterest;
	}
	public String getLoanProcessingFee() {
		return loanProcessingFee;
	}
	public void setLoanProcessingFee(String loanProcessingFee) {
		this.loanProcessingFee = loanProcessingFee;
	}
	public String getChequeReturnCharges() {
		return chequeReturnCharges;
	}
	public void setChequeReturnCharges(String chequeReturnCharges) {
		this.chequeReturnCharges = chequeReturnCharges;
	}
	public String getLateRePaymentPenaltyFees() {
		return lateRePaymentPenaltyFees;
	}
	public void setLateRePaymentPenaltyFees(String lateRePaymentPenaltyFees) {
		this.lateRePaymentPenaltyFees = lateRePaymentPenaltyFees;
	}
	public String getPermChargeFloatRateLoan() {
		return permChargeFloatRateLoan;
	}
	public void setPermChargeFloatRateLoan(String permChargeFloatRateLoan) {
		this.permChargeFloatRateLoan = permChargeFloatRateLoan;
	}
	public String getPermChargeFixedRateLoan() {
		return permChargeFixedRateLoan;
	}
	public void setPermChargeFixedRateLoan(String permChargeFixedRateLoan) {
		this.permChargeFixedRateLoan = permChargeFixedRateLoan;
	}
	public String getLoanCancellationCharge() {
		return loanCancellationCharge;
	}
	public void setLoanCancellationCharge(String loanCancellationCharge) {
		this.loanCancellationCharge = loanCancellationCharge;
	}
	public String getForceClosureCharge() {
		return forceClosureCharge;
	}
	public void setForceClosureCharge(String forceClosureCharge) {
		this.forceClosureCharge = forceClosureCharge;
	}
	public String getChequeSwapFee() {
		return chequeSwapFee;
	}
	public void setChequeSwapFee(String chequeSwapFee) {
		this.chequeSwapFee = chequeSwapFee;
	}
	public String getDupStatementFees() {
		return dupStatementFees;
	}
	public void setDupStatementFees(String dupStatementFees) {
		this.dupStatementFees = dupStatementFees;
	}
	public String getDupInterestCertificateFees() {
		return dupInterestCertificateFees;
	}
	public void setDupInterestCertificateFees(String dupInterestCertificateFees) {
		this.dupInterestCertificateFees = dupInterestCertificateFees;
	}
	public String getDupAmortizeScheduleFees() {
		return dupAmortizeScheduleFees;
	}
	public void setDupAmortizeScheduleFees(String dupAmortizeScheduleFees) {
		this.dupAmortizeScheduleFees = dupAmortizeScheduleFees;
	}
	public String getDocumentissuanceFees() {
		return documentissuanceFees;
	}
	public void setDocumentissuanceFees(String documentissuanceFees) {
		this.documentissuanceFees = documentissuanceFees;
	}
	public String getCustReqDocumentFees() {
		return custReqDocumentFees;
	}
	public void setCustReqDocumentFees(String custReqDocumentFees) {
		this.custReqDocumentFees = custReqDocumentFees;
	}
	public String getNoDueCerificate() {
		return noDueCerificate;
	}
	public void setNoDueCerificate(String noDueCerificate) {
		this.noDueCerificate = noDueCerificate;
	}
	public String getIssuanceOfCreditRep() {
		return issuanceOfCreditRep;
	}
	public void setIssuanceOfCreditRep(String issuanceOfCreditRep) {
		this.issuanceOfCreditRep = issuanceOfCreditRep;
	}
	public int getLoanProdChagesStatusNt() {
		return loanProdChagesStatusNt;
	}
	public void setLoanProdChagesStatusNt(int loanProdChagesStatusNt) {
		this.loanProdChagesStatusNt = loanProdChagesStatusNt;
	}
	public int getLoanProdChagesStatus() {
		return loanProdChagesStatus;
	}
	public void setLoanProdChagesStatus(int loanProdChagesStatus) {
		this.loanProdChagesStatus = loanProdChagesStatus;
	}
	public String getOutstandingBalanceTypeDesc() {
		return outstandingBalanceTypeDesc;
	}
	public void setOutstandingBalanceTypeDesc(String outstandingBalanceTypeDesc) {
		this.outstandingBalanceTypeDesc = outstandingBalanceTypeDesc;
	}
	public String getInterestTypeDesc() {
		return interestTypeDesc;
	}
	public void setInterestTypeDesc(String interestTypeDesc) {
		this.interestTypeDesc = interestTypeDesc;
	}
	public String getTaxOnInterestDesc() {
		return taxOnInterestDesc;
	}
	public void setTaxOnInterestDesc(String taxOnInterestDesc) {
		this.taxOnInterestDesc = taxOnInterestDesc;
	}
	public String getLoanProcessingFeeDesc() {
		return loanProcessingFeeDesc;
	}
	public void setLoanProcessingFeeDesc(String loanProcessingFeeDesc) {
		this.loanProcessingFeeDesc = loanProcessingFeeDesc;
	}
	public String getChequeReturnChargesDesc() {
		return chequeReturnChargesDesc;
	}
	public void setChequeReturnChargesDesc(String chequeReturnChargesDesc) {
		this.chequeReturnChargesDesc = chequeReturnChargesDesc;
	}
	public String getLateRePaymentPenaltyFeesDesc() {
		return lateRePaymentPenaltyFeesDesc;
	}
	public void setLateRePaymentPenaltyFeesDesc(String lateRePaymentPenaltyFeesDesc) {
		this.lateRePaymentPenaltyFeesDesc = lateRePaymentPenaltyFeesDesc;
	}
	public String getPermChargeFloatRateLoanDesc() {
		return permChargeFloatRateLoanDesc;
	}
	public void setPermChargeFloatRateLoanDesc(String permChargeFloatRateLoanDesc) {
		this.permChargeFloatRateLoanDesc = permChargeFloatRateLoanDesc;
	}
	public String getPermChargeFixedRateLoanDesc() {
		return permChargeFixedRateLoanDesc;
	}
	public void setPermChargeFixedRateLoanDesc(String permChargeFixedRateLoanDesc) {
		this.permChargeFixedRateLoanDesc = permChargeFixedRateLoanDesc;
	}
	public String getLoanCancellationChargeDesc() {
		return loanCancellationChargeDesc;
	}
	public void setLoanCancellationChargeDesc(String loanCancellationChargeDesc) {
		this.loanCancellationChargeDesc = loanCancellationChargeDesc;
	}
	public String getForceClosureChargeDesc() {
		return forceClosureChargeDesc;
	}
	public void setForceClosureChargeDesc(String forceClosureChargeDesc) {
		this.forceClosureChargeDesc = forceClosureChargeDesc;
	}
	public String getChequeSwapFeeDesc() {
		return chequeSwapFeeDesc;
	}
	public void setChequeSwapFeeDesc(String chequeSwapFeeDesc) {
		this.chequeSwapFeeDesc = chequeSwapFeeDesc;
	}
	public String getDupStatementFeesDesc() {
		return dupStatementFeesDesc;
	}
	public void setDupStatementFeesDesc(String dupStatementFeesDesc) {
		this.dupStatementFeesDesc = dupStatementFeesDesc;
	}
	public String getDupInterestCertificateFeesDesc() {
		return dupInterestCertificateFeesDesc;
	}
	public void setDupInterestCertificateFeesDesc(
			String dupInterestCertificateFeesDesc) {
		this.dupInterestCertificateFeesDesc = dupInterestCertificateFeesDesc;
	}
	public String getDupAmortizeScheduleFeesDesc() {
		return dupAmortizeScheduleFeesDesc;
	}
	public void setDupAmortizeScheduleFeesDesc(String dupAmortizeScheduleFeesDesc) {
		this.dupAmortizeScheduleFeesDesc = dupAmortizeScheduleFeesDesc;
	}
	public String getDocumentissuanceFeesDesc() {
		return documentissuanceFeesDesc;
	}
	public void setDocumentissuanceFeesDesc(String documentissuanceFeesDesc) {
		this.documentissuanceFeesDesc = documentissuanceFeesDesc;
	}
	public String getCustReqDocumentFeesDesc() {
		return custReqDocumentFeesDesc;
	}
	public void setCustReqDocumentFeesDesc(String custReqDocumentFeesDesc) {
		this.custReqDocumentFeesDesc = custReqDocumentFeesDesc;
	}
	public String getNoDueCerificateDesc() {
		return noDueCerificateDesc;
	}
	public void setNoDueCerificateDesc(String noDueCerificateDesc) {
		this.noDueCerificateDesc = noDueCerificateDesc;
	}
	public String getIssuanceOfCreditRepDesc() {
		return issuanceOfCreditRepDesc;
	}
	public void setIssuanceOfCreditRepDesc(String issuanceOfCreditRepDesc) {
		this.issuanceOfCreditRepDesc = issuanceOfCreditRepDesc;
	}
	public String getProductCodeDesc() {
		return productCodeDesc;
	}
	public void setProductCodeDesc(String productCodeDesc) {
		this.productCodeDesc = productCodeDesc;
	}
	public String getFlRateOfInterest() {
		return flRateOfInterest;
	}
	public void setFlRateOfInterest(String flRateOfInterest) {
		this.flRateOfInterest = flRateOfInterest;
	}
	public String getFxRateOfInterest() {
		return fxRateOfInterest;
	}
	public void setFxRateOfInterest(String fxRateOfInterest) {
		this.fxRateOfInterest = fxRateOfInterest;
	}
	public String getFlRateOfInterestDesc() {
		return flRateOfInterestDesc;
	}
	public void setFlRateOfInterestDesc(String flRateOfInterestDesc) {
		this.flRateOfInterestDesc = flRateOfInterestDesc;
	}
	public String getFxRateOfInterestDesc() {
		return fxRateOfInterestDesc;
	}
	public void setFxRateOfInterestDesc(String fxRateOfInterestDesc) {
		this.fxRateOfInterestDesc = fxRateOfInterestDesc;
	}
}
