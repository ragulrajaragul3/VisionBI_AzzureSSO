package com.vision.vb;


public class ADFAlertsEmailVb extends CommonVb{
	private String country = "";
	private String leBook = "";
	private String businessDate = "";
//	private int templateNameAt = 1076;
	private String templateName = "";
	private String actualTemplateName = "";
	private String alertSequenceId = "";
	private String datetimeStamp = "";
	private String emailIdList = "";
	private String messageText = "";
	private int emailAlertStatusNt = 1010;
	private int emailAlertStatus = 0;
	private String emailFrom = "";
	private String acquisitionStatus = "";
	private String mobileNo ="";
	private String smsMessage = "";
	private int smsAlertStatusNt = 1010;
	private int smsAlertStatus = 0;	
	private String smsSequenceId = "";
	private String leBookDescription = "";
	private String nodeRequest  = "";
	private String frequencyProcess = "";
	private String processType  = "";
	
	/* Real Time Extraction */
	private String filePattern = "";
	private String fileAcquisitionStatus = "";
	private String feedDate = "";
	private String summaryDate = "";
	private String recordCount = "";
	private String duplcateRecordCount = "";
	private String dataFileCreatedDate = "";
	private String dataFileFetchedDate  ="";
	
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
	public String getBusinessDate() {
		return businessDate;
	}
	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}
/*	public int getTemplateNameAt() {
		return templateNameAt;
	}
	public void setTemplateNameAt(int templateNameAt) {
		this.templateNameAt = templateNameAt;
	}*/
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	public String getAlertSequenceId() {
		return alertSequenceId;
	}
	public void setAlertSequenceId(String alertSequenceId) {
		this.alertSequenceId = alertSequenceId;
	}
	public String getDatetimeStamp() {
		return datetimeStamp;
	}
	public void setDatetimeStamp(String datetimeStamp) {
		this.datetimeStamp = datetimeStamp;
	}
	public String getEmailIdList() {
		return emailIdList;
	}
	public void setEmailIdList(String emailIdList) {
		this.emailIdList = emailIdList;
	}
	public String getMessageText() {
		return messageText;
	}
	public void setMessageText(String messageText) {
		this.messageText = messageText;
	}
	public int getEmailAlertStatusNt() {
		return emailAlertStatusNt;
	}
	public void setEmailAlertStatusNt(int emailAlertStatusNt) {
		this.emailAlertStatusNt = emailAlertStatusNt;
	}
	public int getEmailAlertStatus() {
		return emailAlertStatus;
	}
	public void setEmailAlertStatus(int emailAlertStatus) {
		this.emailAlertStatus = emailAlertStatus;
	}
	public String getEmailFrom() {
		return emailFrom;
	}
	public void setEmailFrom(String emailFrom) {
		this.emailFrom = emailFrom;
	}
	public String getAcquisitionStatus() {
		return acquisitionStatus;
	}
	public void setAcquisitionStatus(String acquisitionStatus) {
		this.acquisitionStatus = acquisitionStatus;
	}
	public String getMobileNo() {
		return mobileNo;
	}
	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}
	public String getSmsMessage() {
		return smsMessage;
	}
	public void setSmsMessage(String smsMessage) {
		this.smsMessage = smsMessage;
	}
	public int getSmsAlertStatusNt() {
		return smsAlertStatusNt;
	}
	public void setSmsAlertStatusNt(int smsAlertStatusNt) {
		this.smsAlertStatusNt = smsAlertStatusNt;
	}
	public int getSmsAlertStatus() {
		return smsAlertStatus;
	}
	public void setSmsAlertStatus(int smsAlertStatus) {
		this.smsAlertStatus = smsAlertStatus;
	}
	public String getSmsSequenceId() {
		return smsSequenceId;
	}
	public void setSmsSequenceId(String smsSequenceId) {
		this.smsSequenceId = smsSequenceId;
	}
	public String getLeBookDescription() {
		return leBookDescription;
	}
	public void setLeBookDescription(String leBookDescription) {
		this.leBookDescription = leBookDescription;
	}
	public String getNodeRequest() {
		return nodeRequest;
	}
	public void setNodeRequest(String nodeRequest) {
		this.nodeRequest = nodeRequest;
	}
	public String getFrequencyProcess() {
		return frequencyProcess;
	}
	public void setFrequencyProcess(String frequencyProcess) {
		this.frequencyProcess = frequencyProcess;
	}
	public String getProcessType() {
		return processType;
	}
	public void setProcessType(String processType) {
		this.processType = processType;
	}
	public String getActualTemplateName() {
		return actualTemplateName;
	}
	public void setActualTemplateName(String actualTemplateName) {
		this.actualTemplateName = actualTemplateName;
	}
	public String getFilePattern() {
		return filePattern;
	}
	public void setFilePattern(String filePattern) {
		this.filePattern = filePattern;
	}
	public String getFileAcquisitionStatus() {
		return fileAcquisitionStatus;
	}
	public void setFileAcquisitionStatus(String fileAcquisitionStatus) {
		this.fileAcquisitionStatus = fileAcquisitionStatus;
	}
	public String getFeedDate() {
		return feedDate;
	}
	public void setFeedDate(String feedDate) {
		this.feedDate = feedDate;
	}
	public String getSummaryDate() {
		return summaryDate;
	}
	public void setSummaryDate(String summaryDate) {
		this.summaryDate = summaryDate;
	}
	public String getRecordCount() {
		return recordCount;
	}
	public void setRecordCount(String recordCount) {
		this.recordCount = recordCount;
	}
	public String getDuplcateRecordCount() {
		return duplcateRecordCount;
	}
	public void setDuplcateRecordCount(String duplcateRecordCount) {
		this.duplcateRecordCount = duplcateRecordCount;
	}
	public String getDataFileCreatedDate() {
		return dataFileCreatedDate;
	}
	public void setDataFileCreatedDate(String dataFileCreatedDate) {
		this.dataFileCreatedDate = dataFileCreatedDate;
	}
	public String getDataFileFetchedDate() {
		return dataFileFetchedDate;
	}
	public void setDataFileFetchedDate(String dataFileFetchedDate) {
		this.dataFileFetchedDate = dataFileFetchedDate;
	}
}
