package com.vision.vb;

public class FinDlyEnrichmentsVb extends CommonVb {
	
	private static final long serialVersionUID = 1L;
	private String country="";   
	private String leBook="";
	private String yearMonth="";
	private String sequenceFd="";
	private String enrichSeq="";
	private String contractId="";
	private String customerId="";
	private String customerName="";
	private String officeAccount="";
	private String costCenter="";
	private String profitCenter="";
	private String visionGl="";
	private String visionOuc="";
	private String visionGlOld="";
	private String tranDate="";
	private String valueDate="";
	private String feedDate="";
	private String tranId="";
	private String partTranSrlNum="";
	private String tranCcy="";
	private String tranType="";
	private String tranAmt="";
	private String tranParticular="";
	private String product="";
	private String misCurrency="";
	private String solId="";
	private String acid="";
	private String glEnrichId="";
	private String schmType="";
	private String glTransStatus="";
	private String runStatus="";
	private int fdeStatusNT = 0;
	private int fdeStatus = -1;
	private String startDate="";
	private String endDate="";
	private String status="-1";
	private long postingCount;
	private String imbalance="";
	private String errorMsg="";
	private long pendingRecordCount = 0;
	private long maxEnrichSeq = 0;
	
	
	private String userGroup="";
	private String verifiedUserId="";
	private String verifiedUserName="";
	private String entryUserId="";
	private String entryUserName="";
	private String postedUserId="";
	private String postedUserName="";
	private String tranAmountStart="";
	private String tranAmountEnd="";
	
	
	private Boolean enableCostCenter = false;
	private Boolean recordSaved = false;
	
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public long getPostingCount() {
		return postingCount;
	}
	public void setPostingCount(long postingCount) {
		this.postingCount = postingCount;
	}
	public String getImbalance() {
		return imbalance;
	}
	public void setImbalance(String imbalance) {
		this.imbalance = imbalance;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
	public String getYearMonth() {
		return yearMonth;
	}
	public void setYearMonth(String yearMonth) {
		this.yearMonth = yearMonth;
	}
	public String getSequenceFd() {
		return sequenceFd;
	}
	public void setSequenceFd(String sequenceFd) {
		this.sequenceFd = sequenceFd;
	}
	public String getEnrichSeq() {
		return enrichSeq;
	}
	public void setEnrichSeq(String enrichSeq) {
		this.enrichSeq = enrichSeq;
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
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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
	public String getVisionGlOld() {
		return visionGlOld;
	}
	public void setVisionGlOld(String visionGlOld) {
		this.visionGlOld = visionGlOld;
	}
	public String getTranDate() {
		return tranDate;
	}
	public void setTranDate(String tranDate) {
		this.tranDate = tranDate;
	}
	public String getValueDate() {
		return valueDate;
	}
	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}
	public String getFeedDate() {
		return feedDate;
	}
	public void setFeedDate(String feedDate) {
		this.feedDate = feedDate;
	}
	public String getTranId() {
		return tranId;
	}
	public void setTranId(String tranId) {
		this.tranId = tranId;
	}
	public String getPartTranSrlNum() {
		return partTranSrlNum;
	}
	public void setPartTranSrlNum(String partTranSrlNum) {
		this.partTranSrlNum = partTranSrlNum;
	}
	public String getTranCcy() {
		return tranCcy;
	}
	public void setTranCcy(String tranCcy) {
		this.tranCcy = tranCcy;
	}
	public String getTranType() {
		return tranType;
	}
	public void setTranType(String tranType) {
		this.tranType = tranType;
	}
	public String getTranAmt() {
		return tranAmt;
	}
	public void setTranAmt(String tranAmt) {
		this.tranAmt = tranAmt;
	}
	public String getTranParticular() {
		return tranParticular;
	}
	public void setTranParticular(String tranParticular) {
		this.tranParticular = tranParticular;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getMisCurrency() {
		return misCurrency;
	}
	public void setMisCurrency(String misCurrency) {
		this.misCurrency = misCurrency;
	}
	public String getSolId() {
		return solId;
	}
	public void setSolId(String solId) {
		this.solId = solId;
	}
	public String getAcid() {
		return acid;
	}
	public void setAcid(String acid) {
		this.acid = acid;
	}
	public String getGlTransStatus() {
		return glTransStatus;
	}
	public void setGlTransStatus(String glTransStatus) {
		this.glTransStatus = glTransStatus;
	}
	public String getRunStatus() {
		return runStatus;
	}
	public void setRunStatus(String runStatus) {
		this.runStatus = runStatus;
	}
	public int getFdeStatusNT() {
		return fdeStatusNT;
	}
	public void setFdeStatusNT(int fdeStatusNT) {
		this.fdeStatusNT = fdeStatusNT;
	}
	public int getFdeStatus() {
		return fdeStatus;
	}
	public void setFdeStatus(int fdeStatus) {
		this.fdeStatus = fdeStatus;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getCostCenter() {
		return costCenter;
	}
	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}
	public String getProfitCenter() {
		return profitCenter;
	}
	public void setProfitCenter(String profitCenter) {
		this.profitCenter = profitCenter;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getSchmType() {
		return schmType;
	}
	public void setSchmType(String schmType) {
		this.schmType = schmType;
	}
	public Boolean getRecordSaved() {
		return recordSaved;
	}
	public void setRecordSaved(Boolean recordSaved) {
		this.recordSaved = recordSaved;
	}
	public long getPendingRecordCount() {
		return pendingRecordCount;
	}
	public void setPendingRecordCount(long pendingRecordCount) {
		this.pendingRecordCount = pendingRecordCount;
	}
	public long getMaxEnrichSeq() {
		return maxEnrichSeq;
	}
	public void setMaxEnrichSeq(long maxEnrichSeq) {
		this.maxEnrichSeq = maxEnrichSeq;
	}
	public String getVerifiedUserId() {
		return verifiedUserId;
	}
	public void setVerifiedUserId(String verifiedUserId) {
		this.verifiedUserId = verifiedUserId;
	}
	public String getEntryUserId() {
		return entryUserId;
	}
	public void setEntryUserId(String entryUserId) {
		this.entryUserId = entryUserId;
	}
	public String getPostedUserId() {
		return postedUserId;
	}
	public void setPostedUserId(String postedUserId) {
		this.postedUserId = postedUserId;
	}
	public String getVerifiedUserName() {
		return verifiedUserName;
	}
	public void setVerifiedUserName(String verifiedUserName) {
		this.verifiedUserName = verifiedUserName;
	}
	public String getEntryUserName() {
		return entryUserName;
	}
	public void setEntryUserName(String entryUserName) {
		this.entryUserName = entryUserName;
	}
	public String getPostedUserName() {
		return postedUserName;
	}
	public void setPostedUserName(String postedUserName) {
		this.postedUserName = postedUserName;
	}
	public String getTranAmountStart() {
		return tranAmountStart;
	}
	public void setTranAmountStart(String tranAmountStart) {
		this.tranAmountStart = tranAmountStart;
	}
	public String getTranAmountEnd() {
		return tranAmountEnd;
	}
	public void setTranAmountEnd(String tranAmountEnd) {
		this.tranAmountEnd = tranAmountEnd;
	}
	public String getUserGroup() {
		return userGroup;
	}
	public void setUserGroup(String userGroup) {
		this.userGroup = userGroup;
	}
	public Boolean getEnableCostCenter() {
		return enableCostCenter;
	}
	public void setEnableCostCenter(Boolean enableCostCenter) {
		this.enableCostCenter = enableCostCenter;
	}
	
}