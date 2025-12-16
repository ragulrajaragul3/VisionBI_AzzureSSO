package com.vision.vb;

public class DBPContractsLegsVb extends CommonVb{
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	contractSeqNumber = "";
	private String  legIndicator = "";
	private String  customerId = "";
	private String  contractId = "";
	private String  customerName = "";
	private int		dbpStatusAt = 0;
	private String	dbpStatus = "-1";
	private String	originalValue = ""; 
	private String	originalValueDescription = "";
	private String	correctValue = ""; 
	private int		errorCount = 0;
	private String	nominalValueFcy="";
	private String	nominalValueLcy="";
	private String	legMaturityDate="";
	private String	currency="";
	private String	nextRepricingDate="";
	private int		fixedFloatingIndAt=0;
	private String	fixedFloatingInd="-1";
	private int		interestBasisNt=0;
	private int		interestBasis=-1;
	private int		repricingFrequencyAt=0;
	private String	repricingFrequency="-1";
	private String	legInterestRate="";
	private String	couponRate="";
	private int		billingCycleNt=0;
	private int		intPaymentFrequency=-1;
	private String	spotRateCcyBoughtSold="";
	private int		legTypeAt=0;
	private String	legType="-1";
	private String	ccyOtherLeg="";
	
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getContractSeqNumber() {
		return contractSeqNumber;
	}
	public void setContractSeqNumber(String contractSeqNumber) {
		this.contractSeqNumber = contractSeqNumber;
	}
	public String getLegIndicator() {
		return legIndicator;
	}
	public void setLegIndicator(String legIndicator) {
		this.legIndicator = legIndicator;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getDbpStatusAt() {
		return dbpStatusAt;
	}
	public void setDbpStatusAt(int dbpStatusAt) {
		this.dbpStatusAt = dbpStatusAt;
	}
	public String getDbpStatus() {
		return dbpStatus;
	}
	public void setDbpStatus(String dbpStatus) {
		this.dbpStatus = dbpStatus;
	}
	public String getOriginalValue() {
		return originalValue;
	}
	public void setOriginalValue(String originalValue) {
		this.originalValue = originalValue;
	}
	public String getOriginalValueDescription() {
		return originalValueDescription;
	}
	public void setOriginalValueDescription(String originalValueDescription) {
		this.originalValueDescription = originalValueDescription;
	}
	public String getCorrectValue() {
		return correctValue;
	}
	public void setCorrectValue(String correctValue) {
		this.correctValue = correctValue;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getNominalValueFcy() {
		return nominalValueFcy;
	}
	public void setNominalValueFcy(String nominalValueFcy) {
		this.nominalValueFcy = nominalValueFcy;
	}
	public String getNominalValueLcy() {
		return nominalValueLcy;
	}
	public void setNominalValueLcy(String nominalValueLcy) {
		this.nominalValueLcy = nominalValueLcy;
	}
	public String getLegMaturityDate() {
		return legMaturityDate;
	}
	public void setLegMaturityDate(String legMaturityDate) {
		this.legMaturityDate = legMaturityDate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getNextRepricingDate() {
		return nextRepricingDate;
	}
	public void setNextRepricingDate(String nextRepricingDate) {
		this.nextRepricingDate = nextRepricingDate;
	}
	public int getFixedFloatingIndAt() {
		return fixedFloatingIndAt;
	}
	public void setFixedFloatingIndAt(int fixedFloatingIndAt) {
		this.fixedFloatingIndAt = fixedFloatingIndAt;
	}
	public String getFixedFloatingInd() {
		return fixedFloatingInd;
	}
	public void setFixedFloatingInd(String fixedFloatingInd) {
		this.fixedFloatingInd = fixedFloatingInd;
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
	public int getRepricingFrequencyAt() {
		return repricingFrequencyAt;
	}
	public void setRepricingFrequencyAt(int repricingFrequencyAt) {
		this.repricingFrequencyAt = repricingFrequencyAt;
	}
	public String getRepricingFrequency() {
		return repricingFrequency;
	}
	public void setRepricingFrequency(String repricingFrequency) {
		this.repricingFrequency = repricingFrequency;
	}
	public String getLegInterestRate() {
		return legInterestRate;
	}
	public void setLegInterestRate(String legInterestRate) {
		this.legInterestRate = legInterestRate;
	}
	public String getCouponRate() {
		return couponRate;
	}
	public void setCouponRate(String couponRate) {
		this.couponRate = couponRate;
	}
	public int getBillingCycleNt() {
		return billingCycleNt;
	}
	public void setBillingCycleNt(int billingCycleNt) {
		this.billingCycleNt = billingCycleNt;
	}
	public int getIntPaymentFrequency() {
		return intPaymentFrequency;
	}
	public void setIntPaymentFrequency(int intPaymentFrequency) {
		this.intPaymentFrequency = intPaymentFrequency;
	}
	public String getSpotRateCcyBoughtSold() {
		return spotRateCcyBoughtSold;
	}
	public void setSpotRateCcyBoughtSold(String spotRateCcyBoughtSold) {
		this.spotRateCcyBoughtSold = spotRateCcyBoughtSold;
	}
	public int getLegTypeAt() {
		return legTypeAt;
	}
	public void setLegTypeAt(int legTypeAt) {
		this.legTypeAt = legTypeAt;
	}
	public String getLegType() {
		return legType;
	}
	public void setLegType(String legType) {
		this.legType = legType;
	}
	public String getCcyOtherLeg() {
		return ccyOtherLeg;
	}
	public void setCcyOtherLeg(String ccyOtherLeg) {
		this.ccyOtherLeg = ccyOtherLeg;
	}
}
