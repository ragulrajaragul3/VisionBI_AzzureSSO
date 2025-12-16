package com.vision.vb;

public class DepositProductVb extends CommonVb{
	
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
	private String minDepositAmount = "";
	private String maxDepositAmount = "";
	private String minDepositTermValue = "";
	private String minDepositTerm = "-1";
	private String maxDepositTermValue = "";
	private String maxDepositTerm = "-1";
	private int forwardBackwardKeyAt = 605;
	private String forwardBackwardKey = "-1";
	private int baseDateAt = 606;
	private String baseDate = "-1";
	private int interestPaymentFrequencyAt = 351;
	private String interestPaymentFrequency = "-1";
	private String rollOver = "N";
	private String partialWithdrawal = "N";
	private String penaltyEarlyClosure = "N";
	private String penaltyChargeId = "";
	private String penaltyChargeIdDesc = "";
	public String getProductCodeDesc() {
		return productCodeDesc;
	}
	public void setProductCodeDesc(String productCodeDesc) {
		this.productCodeDesc = productCodeDesc;
	}
	public String getInterestRateChargeIdDesc() {
		return interestRateChargeIdDesc;
	}
	public void setInterestRateChargeIdDesc(String interestRateChargeIdDesc) {
		this.interestRateChargeIdDesc = interestRateChargeIdDesc;
	}
	public String getTaxInterestChargeIdDesc() {
		return taxInterestChargeIdDesc;
	}
	public void setTaxInterestChargeIdDesc(String taxInterestChargeIdDesc) {
		this.taxInterestChargeIdDesc = taxInterestChargeIdDesc;
	}
	public String getPenaltyChargeIdDesc() {
		return penaltyChargeIdDesc;
	}
	public void setPenaltyChargeIdDesc(String penaltyChargeIdDesc) {
		this.penaltyChargeIdDesc = penaltyChargeIdDesc;
	}
	private int depositProductStatusNt = 1;
	private int depositProductStatus = -1;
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
	public String getTaxInterestChargeId() {
		return taxInterestChargeId;
	}
	public void setTaxInterestChargeId(String taxInterestChargeId) {
		this.taxInterestChargeId = taxInterestChargeId;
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
	public String getMinDepositAmount() {
		return minDepositAmount;
	}
	public void setMinDepositAmount(String minDepositAmount) {
		this.minDepositAmount = minDepositAmount;
	}
	public String getMaxDepositAmount() {
		return maxDepositAmount;
	}
	public void setMaxDepositAmount(String maxDepositAmount) {
		this.maxDepositAmount = maxDepositAmount;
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
	public int getInterestPaymentFrequencyAt() {
		return interestPaymentFrequencyAt;
	}
	public void setInterestPaymentFrequencyAt(int interestPaymentFrequencyAt) {
		this.interestPaymentFrequencyAt = interestPaymentFrequencyAt;
	}
	public String getInterestPaymentFrequency() {
		return interestPaymentFrequency;
	}
	public void setInterestPaymentFrequency(String interestPaymentFrequency) {
		this.interestPaymentFrequency = interestPaymentFrequency;
	}
	public String getRollOver() {
		return rollOver;
	}
	public void setRollOver(String rollOver) {
		this.rollOver = rollOver;
	}
	public String getPartialWithdrawal() {
		return partialWithdrawal;
	}
	public void setPartialWithdrawal(String partialWithdrawal) {
		this.partialWithdrawal = partialWithdrawal;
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
	public int getDepositProductStatusNt() {
		return depositProductStatusNt;
	}
	public void setDepositProductStatusNt(int depositProductStatusNt) {
		this.depositProductStatusNt = depositProductStatusNt;
	}
	public int getDepositProductStatus() {
		return depositProductStatus;
	}
	public void setDepositProductStatus(int depositProductStatus) {
		this.depositProductStatus = depositProductStatus;
	}
	


}
