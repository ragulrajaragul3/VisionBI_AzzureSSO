package com.vision.vb;

public class CreditProductVb extends CommonVb {

	private String country = "";
	private String leBook = "";
	private String productCode = "";
	private String productCodeDesc  = "";
	private String currency = "";
	private int interestBasisNt = 6;
	private int interestBasis = -1;
	private String interestType = "FX";
	private String interestRateChargeId = "";
	private String interestRateChargeIdDesc = "";
	private String taxInterestChargeId = "";
	private String taxInterestChargeIdDesc = "";
	private String interestSpread = "";
	private String minInterestRate = "";
	private String maxInterestRate = "";
	private String minCreditAmount = "";
	private String maxCreditAmount = "";
	private String minDepositTermValue = "";
	private String minDepositTerm = "";
	private String maxDepositTermValue = "";
	private String maxDepositTerm = "";
	private int forwardBackwardKeyAt = 605;
	private String forwardBackwardKey = "-1";
	private int baseDateAt = 606;
	private String baseDate = "-1";
	private int repaymentFrequencyAt = 351;
	private String repaymentFrequency = "-1";
	private String penaltyEarlyClosure = "";
	private String penaltyChargeId = "";
	private String penaltyChargeIdDesc = "";
	private int creditProductStatusNt = 1;
	private int creditProductStatus = -1;
	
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
	public String getProductCodeDesc() {
		return productCodeDesc;
	}
	public void setProductCodeDesc(String productCodeDesc) {
		this.productCodeDesc = productCodeDesc;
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
	public String getInterestType() {
		return interestType;
	}
	public void setInterestType(String interestType) {
		this.interestType = interestType;
	}
	public String getInterestRateChargeId() {
		return interestRateChargeId;
	}
	public void setInterestRateChargeId(String interestRateChargeId) {
		this.interestRateChargeId = interestRateChargeId;
	}
	public String getInterestRateChargeIdDesc() {
		return interestRateChargeIdDesc;
	}
	public void setInterestRateChargeIdDesc(String interestRateChargeIdDesc) {
		this.interestRateChargeIdDesc = interestRateChargeIdDesc;
	}
	public String getTaxInterestChargeId() {
		return taxInterestChargeId;
	}
	public void setTaxInterestChargeId(String taxInterestChargeId) {
		this.taxInterestChargeId = taxInterestChargeId;
	}
	public String getTaxInterestChargeIdDesc() {
		return taxInterestChargeIdDesc;
	}
	public void setTaxInterestChargeIdDesc(String taxInterestChargeIdDesc) {
		this.taxInterestChargeIdDesc = taxInterestChargeIdDesc;
	}
	public String getInterestSpread() {
		return interestSpread;
	}
	public void setInterestSpread(String interestSpread) {
		this.interestSpread = interestSpread;
	}
	public String getMinInterestRate() {
		return minInterestRate;
	}
	public void setMinInterestRate(String minInterestRate) {
		this.minInterestRate = minInterestRate;
	}
	public String getMaxInterestRate() {
		return maxInterestRate;
	}
	public void setMaxInterestRate(String maxInterestRate) {
		this.maxInterestRate = maxInterestRate;
	}
	public String getMinCreditAmount() {
		return minCreditAmount;
	}
	public void setMinCreditAmount(String minCreditAmount) {
		this.minCreditAmount = minCreditAmount;
	}
	public String getMaxCreditAmount() {
		return maxCreditAmount;
	}
	public void setMaxCreditAmount(String maxCreditAmount) {
		this.maxCreditAmount = maxCreditAmount;
	}
	public String getMinDepositTermValue() {
		return minDepositTermValue;
	}
	public void setMinDepositTermValue(String minDepositTermValue) {
		this.minDepositTermValue = minDepositTermValue;
	}
	public String getMinDepositTerm() {
		return minDepositTerm;
	}
	public void setMinDepositTerm(String minDepositTerm) {
		this.minDepositTerm = minDepositTerm;
	}
	public String getMaxDepositTermValue() {
		return maxDepositTermValue;
	}
	public void setMaxDepositTermValue(String maxDepositTermValue) {
		this.maxDepositTermValue = maxDepositTermValue;
	}
	public String getMaxDepositTerm() {
		return maxDepositTerm;
	}
	public void setMaxDepositTerm(String maxDepositTerm) {
		this.maxDepositTerm = maxDepositTerm;
	}
	public int getForwardBackwardKeyAt() {
		return forwardBackwardKeyAt;
	}
	public void setForwardBackwardKeyAt(int forwardBackwardKeyAt) {
		this.forwardBackwardKeyAt = forwardBackwardKeyAt;
	}
	public String getForwardBackwardKey() {
		return forwardBackwardKey;
	}
	public void setForwardBackwardKey(String forwardBackwardKey) {
		this.forwardBackwardKey = forwardBackwardKey;
	}
	public int getBaseDateAt() {
		return baseDateAt;
	}
	public void setBaseDateAt(int baseDateAt) {
		this.baseDateAt = baseDateAt;
	}
	public String getBaseDate() {
		return baseDate;
	}
	public void setBaseDate(String baseDate) {
		this.baseDate = baseDate;
	}
	public int getRepaymentFrequencyAt() {
		return repaymentFrequencyAt;
	}
	public void setRepaymentFrequencyAt(int repaymentFrequencyAt) {
		this.repaymentFrequencyAt = repaymentFrequencyAt;
	}
	public String getRepaymentFrequency() {
		return repaymentFrequency;
	}
	public void setRepaymentFrequency(String repaymentFrequency) {
		this.repaymentFrequency = repaymentFrequency;
	}
	public String getPenaltyEarlyClosure() {
		return penaltyEarlyClosure;
	}
	public void setPenaltyEarlyClosure(String penaltyEarlyClosure) {
		this.penaltyEarlyClosure = penaltyEarlyClosure;
	}
	public String getPenaltyChargeId() {
		return penaltyChargeId;
	}
	public void setPenaltyChargeId(String penaltyChargeId) {
		this.penaltyChargeId = penaltyChargeId;
	}
	public String getPenaltyChargeIdDesc() {
		return penaltyChargeIdDesc;
	}
	public void setPenaltyChargeIdDesc(String penaltyChargeIdDesc) {
		this.penaltyChargeIdDesc = penaltyChargeIdDesc;
	}
	public int getCreditProductStatusNt() {
		return creditProductStatusNt;
	}
	public void setCreditProductStatusNt(int creditProductStatusNt) {
		this.creditProductStatusNt = creditProductStatusNt;
	}
	public int getCreditProductStatus() {
		return creditProductStatus;
	}
	public void setCreditProductStatus(int creditProductStatus) {
		this.creditProductStatus = creditProductStatus;
	}
	
}
