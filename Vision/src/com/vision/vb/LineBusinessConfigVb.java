package com.vision.vb;

import java.util.ArrayList;

public class LineBusinessConfigVb extends CommonVb{
	private String country = "";
	private String leBook = "";
	private String incomeLineId = "";
	private String incomeLineIdDescription = "";
	private String productGroup = "-1";
	private String productCode = "";
	private String productCodeDesc = "";
	private String lineType = "I";
	private String currecny = "";
	private String processingType = "";
	private int	recurringFrequencyAt = 351;
	private String recurringFrequency = "-1";
	private int	transactionChannelAt =  251;
	private String transactionChannel = "-1";
	private String transactionQuery = "";
	private int	sourceIdNt = 23;
	private String sourceId =  "-1";
	private String nextProcessDate = "";
	private int lineBusConfigStatusNt = 1;
	private int lineBusConfigStatus = -1;
	//private ArrayList<LineBusinessConfigDetVb> detailsList  = new ArrayList<LineBusinessConfigDetVb>(0);
	//private int pendingRecordsCount = 0;
	//private int offsetRecordsCount = 0;
	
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
	public String getProductGroup() {
		return productGroup;
	}
	public void setProductGroup(String productGroup) {
		this.productGroup = productGroup;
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
	public String getIncomeLineId() {
		return incomeLineId;
	}
	public void setIncomeLineId(String incomeLineId) {
		this.incomeLineId = incomeLineId;
	}
	public String getIncomeLineIdDescription() {
		return incomeLineIdDescription;
	}
	public void setIncomeLineIdDescription(String incomeLineIdDescription) {
		this.incomeLineIdDescription = incomeLineIdDescription;
	}
	public int getTransactionChannelAt() {
		return transactionChannelAt;
	}
	public void setTransactionChannelAt(int transactionChannelAt) {
		this.transactionChannelAt = transactionChannelAt;
	}
	public String getTransactionChannel() {
		return transactionChannel;
	}
	public void setTransactionChannel(String transactionChannel) {
		this.transactionChannel = transactionChannel;
	}
	public int getSourceIdNt() {
		return sourceIdNt;
	}
	public void setSourceIdNt(int sourceIdNt) {
		this.sourceIdNt = sourceIdNt;
	}
	public String getSourceId() {
		return sourceId;
	}
	public void setSourceId(String sourceId) {
		this.sourceId = sourceId;
	}
	/*public ArrayList<LineBusinessConfigDetVb> getDetailsList() {
		return detailsList;
	}
	public void setDetailsList(ArrayList<LineBusinessConfigDetVb> detailsList) {
		this.detailsList = detailsList;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}
	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public int getOffsetRecordsCount() {
		return offsetRecordsCount;
	}
	public void setOffsetRecordsCount(int offsetRecordsCount) {
		this.offsetRecordsCount = offsetRecordsCount;
	}*/
	public int getLineBusConfigStatusNt() {
		return lineBusConfigStatusNt;
	}
	public void setLineBusConfigStatusNt(int lineBusConfigStatusNt) {
		this.lineBusConfigStatusNt = lineBusConfigStatusNt;
	}
	public int getLineBusConfigStatus() {
		return lineBusConfigStatus;
	}
	public void setLineBusConfigStatus(int lineBusConfigStatus) {
		this.lineBusConfigStatus = lineBusConfigStatus;
	}
	public boolean compare(LineBusinessConfigVb lObject) {
		if(lObject == null){return true;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.incomeLineId != null && lObject.incomeLineId !=null && this.incomeLineId.trim().equalsIgnoreCase(lObject.incomeLineId.trim()))
		if(this.incomeLineIdDescription != null && lObject.incomeLineIdDescription !=null && this.incomeLineIdDescription.trim().equalsIgnoreCase(lObject.incomeLineIdDescription.trim()))
		if(this.productGroup != null && lObject.productGroup !=null && this.productGroup.trim().equalsIgnoreCase(lObject.productGroup.trim()))
		if(this.productCode != null && lObject.productCode !=null && this.productCode.trim().equalsIgnoreCase(lObject.productCode.trim()))
		if(this.sourceId != null && lObject.sourceId !=null && this.sourceId.trim().equalsIgnoreCase(lObject.sourceId.trim()))
		if(this.transactionChannel != null && lObject.transactionChannel !=null && this.transactionChannel.trim().equalsIgnoreCase(lObject.transactionChannel.trim()))
		if(this.currecny != null && lObject.currecny !=null && this.currecny.trim().equalsIgnoreCase(lObject.currecny.trim()))
		if(this.lineType != null && lObject.lineType !=null && this.lineType.trim().equalsIgnoreCase(lObject.lineType.trim()))
		if(this.processingType != null && lObject.processingType !=null && this.processingType.trim().equalsIgnoreCase(lObject.processingType.trim()))
		if(this.recurringFrequency != null && lObject.recurringFrequency !=null && this.recurringFrequency.trim().equalsIgnoreCase(lObject.recurringFrequency.trim()))
		if(this.nextProcessDate != null && lObject.nextProcessDate !=null && this.nextProcessDate.trim().equalsIgnoreCase(lObject.nextProcessDate.trim()))
		if(this.lineBusConfigStatus == lObject.lineBusConfigStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;
		
		return false;
	}
	public String getLineType() {
		return lineType;
	}
	public void setLineType(String lineType) {
		this.lineType = lineType;
	}
	public String getCurrecny() {
		return currecny;
	}
	public void setCurrecny(String currecny) {
		this.currecny = currecny;
	}
	public String getProcessingType() {
		return processingType;
	}
	public void setProcessingType(String processingType) {
		this.processingType = processingType;
	}
	public int getRecurringFrequencyAt() {
		return recurringFrequencyAt;
	}
	public void setRecurringFrequencyAt(int recurringFrequencyAt) {
		this.recurringFrequencyAt = recurringFrequencyAt;
	}
	public String getRecurringFrequency() {
		return recurringFrequency;
	}
	public void setRecurringFrequency(String recurringFrequency) {
		this.recurringFrequency = recurringFrequency;
	}
	public String getNextProcessDate() {
		return nextProcessDate;
	}
	public void setNextProcessDate(String nextProcessDate) {
		this.nextProcessDate = nextProcessDate;
	}
	public String getTransactionQuery() {
		return transactionQuery;
	}
	public void setTransactionQuery(String transactionQuery) {
		this.transactionQuery = transactionQuery;
	}
}
