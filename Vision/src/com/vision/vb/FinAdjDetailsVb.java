package com.vision.vb;


public class FinAdjDetailsVb extends CommonVb{
	private static final long serialVersionUID = 8621130202173925091L;
	private String country = "";
	private String leBook = "";
	private String yearMonth = "";
	private int adjSourceAt = 402;
	private String adjSource = "";
	private String adjReference = "";
	private int adjId = 0;
	private String overrideImbalance = "";
	private String batchTotalAmount =  "";
	private int postingsCount = 0;
	private String validationDate = "";
	private String postedDate = "";
	private int finAdjDetailsStatusNt = 101;
	private int finAdjDetailsStatus = -1;
	private String recordstatus = "";
	private String operator = "";
	private String status = "";
	private String category = "";
	private String actionId = "";	
	private String newRecordFlag = "";
	private String bulkUpdateFlag = "";
	private String lineNumber = "";
	private String dbOverrideImbalance= "";
	private String dbBatchTotalAmount=  "";
	private String dbPostingsCount= "";	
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
	public int getAdjSourceAt() {
		return adjSourceAt;
	}
	public void setAdjSourceAt(int adjSourceAt) {
		this.adjSourceAt = adjSourceAt;
	}
	public String getAdjSource() {
		return adjSource;
	}
	public void setAdjSource(String adjSource) {
		this.adjSource = adjSource;
	}
	public String getAdjReference() {
		return adjReference;
	}
	public void setAdjReference(String adjReference) {
		this.adjReference = adjReference;
	}
	public int getAdjId() {
		return adjId;
	}
	public void setAdjId(int adjId) {
		this.adjId = adjId;
	}
	public String getOverrideImbalance() {
		return overrideImbalance;
	}
	public void setOverrideImbalance(String overrideImbalance) {
		this.overrideImbalance = overrideImbalance;
	}
	public String getBatchTotalAmount() {
		return batchTotalAmount;
	}
	public void setBatchTotalAmount(String batchTotalAmount) {
		this.batchTotalAmount = batchTotalAmount;
	}
	public int getPostingsCount() {
		return postingsCount;
	}
	public void setPostingsCount(int postingsCount) {
		this.postingsCount = postingsCount;
	}
	public String getValidationDate() {
		return validationDate;
	}
	public void setValidationDate(String validationDate) {
		this.validationDate = validationDate;
	}
	public String getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(String postedDate) {
		this.postedDate = postedDate;
	}
	public int getFinAdjDetailsStatusNt() {
		return finAdjDetailsStatusNt;
	}
	public void setFinAdjDetailsStatusNt(int finAdjDetailsStatusNt) {
		this.finAdjDetailsStatusNt = finAdjDetailsStatusNt;
	}
	public int getFinAdjDetailsStatus() {
		return finAdjDetailsStatus;
	}
	public void setFinAdjDetailsStatus(int finAdjDetailsStatus) {
		this.finAdjDetailsStatus = finAdjDetailsStatus;
	}
	public String getRecordstatus() {
		return recordstatus;
	}
	public void setRecordstatus(String recordstatus) {
		this.recordstatus = recordstatus;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getNewRecordFlag() {
		return newRecordFlag;
	}
	public void setNewRecordFlag(String newRecordFlag) {
		this.newRecordFlag = newRecordFlag;
	}
	public String getBulkUpdateFlag() {
		return bulkUpdateFlag;
	}
	public void setBulkUpdateFlag(String bulkUpdateFlag) {
		this.bulkUpdateFlag = bulkUpdateFlag;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public String getDbOverrideImbalance() {
		return dbOverrideImbalance;
	}
	public void setDbOverrideImbalance(String dbOverrideImbalance) {
		this.dbOverrideImbalance = dbOverrideImbalance;
	}
	public String getDbBatchTotalAmount() {
		return dbBatchTotalAmount;
	}
	public void setDbBatchTotalAmount(String dbBatchTotalAmount) {
		this.dbBatchTotalAmount = dbBatchTotalAmount;
	}
	public String getDbPostingsCount() {
		return dbPostingsCount;
	}
	public void setDbPostingsCount(String dbPostingsCount) {
		this.dbPostingsCount = dbPostingsCount;
	}
	public boolean compare(FinAdjDetailsVb lObject){
		if(lObject == null) return false;
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.yearMonth == lObject.yearMonth)
		if(this.adjSource != null && lObject.adjSource !=null && this.adjSource.trim() .equalsIgnoreCase(lObject.adjSource.trim()))
		if(this.adjReference != null && lObject.adjReference !=null && this.adjReference.trim() .equalsIgnoreCase(lObject.adjReference.trim()))
		if(this.adjId == lObject.adjId)
		if(this.postingsCount == lObject.postingsCount)
		if(this.finAdjDetailsStatus == lObject.finAdjDetailsStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
		if(this.overrideImbalance != null && lObject.overrideImbalance !=null && this.overrideImbalance.trim() .equalsIgnoreCase(lObject.overrideImbalance.trim()))
			return true;
		
		return false;
	}
}
