package com.vision.vb;

public class DBPFinDlyTransCountVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private String	errorCode = "";
	private String	errorDescription = "";
	private int		dbpStatusAt = 0;
	private String	dbpStatus = "-1";
	private String	originalValue =  "";
	private String	originalValueDescription = "";
	private String	correctValue =  "";
	private int		errorCount = 0;
	private String country = "";
	private String leBook = "";
	private String contractId = "";
	private String customerId = "";
	private int		channelAt = 0;
	private String channel = "-1";
	private String businessDate = "";
	private String transactionCode = "";
	private int		sourceIdNt = 0;
	private int		sourceId	= -1; 
	private String currency = "";		
	private String transCountCr = "";
	private String transCountDr = "";
	private String transFailure = "";
	private String processOuc = "";
	private String transVolumeDr = "";
	private String transVolumeCr = "";
	
	private String officeAccount = "";
	private String visionGl = "";
	private String glEnrichId = "";
	private String valueDate = "";
	
	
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
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public int getChannelAt() {
		return channelAt;
	}
	public void setChannelAt(int channelAt) {
		this.channelAt = channelAt;
	}
	public String getChannel() {
		return channel;
	}
	public void setChannel(String channel) {
		this.channel = channel;
	}
	public String getBusinessDate() {
		return businessDate;
	}
	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}
	public String getTransactionCode() {
		return transactionCode;
	}
	public void setTransactionCode(String transactionCode) {
		this.transactionCode = transactionCode;
	}
	public int getSourceIdNt() {
		return sourceIdNt;
	}
	public void setSourceIdNt(int sourceIdNt) {
		this.sourceIdNt = sourceIdNt;
	}
	public int getSourceId() {
		return sourceId;
	}
	public void setSourceId(int sourceId) {
		this.sourceId = sourceId;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getTransCountCr() {
		return transCountCr;
	}
	public void setTransCountCr(String transCountCr) {
		this.transCountCr = transCountCr;
	}
	public String getTransCountDr() {
		return transCountDr;
	}
	public void setTransCountDr(String transCountDr) {
		this.transCountDr = transCountDr;
	}
	public String getTransFailure() {
		return transFailure;
	}
	public void setTransFailure(String transFailure) {
		this.transFailure = transFailure;
	}
	public String getProcessOuc() {
		return processOuc;
	}
	public void setProcessOuc(String processOuc) {
		this.processOuc = processOuc;
	}
	public String getTransVolumeDr() {
		return transVolumeDr;
	}
	public void setTransVolumeDr(String transVolumeDr) {
		this.transVolumeDr = transVolumeDr;
	}
	public String getTransVolumeCr() {
		return transVolumeCr;
	}
	public void setTransVolumeCr(String transVolumeCr) {
		this.transVolumeCr = transVolumeCr;
	}
	public String getOfficeAccount() {
		return officeAccount;
	}
	public void setOfficeAccount(String officeAccount) {
		this.officeAccount = officeAccount;
	}
	public String getVisionGl() {
		return visionGl;
	}
	public void setVisionGl(String visionGl) {
		this.visionGl = visionGl;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getValueDate() {
		return valueDate;
	}
	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}
}
