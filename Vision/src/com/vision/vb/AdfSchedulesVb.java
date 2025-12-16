package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class AdfSchedulesVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String build = "";//Should be removed
	private String scheduledDate = "";
	private String buildNumber = "";//Should be removed
	private int parallelProcsCount = 0;
	private String notify = "";
	private String supportContact = "";
	private String supportContactNumber = "";
	private int submitterId = 0;
	private String startTime = "";
	private String endTime = "";
	private int	buildScheduleStatusAt = 206;
	private String buildScheduleStatus = "";
	private String country = "";
	private String leBook = "";
	private int recurringFrequencyAt = 213;
	private String recurringFrequency = "N";
	private String expandFlag = "";
	private String duration = "";
	private String dbDateTime = "";
	private List<AdfSchedulesDetailsVb> adfSchedulesDetailsList = new ArrayList<AdfSchedulesDetailsVb>(0);
	private List<AdfControlsVb> adfControlsList = new ArrayList<AdfControlsVb>(0);
	private FileInfoVb fileInfoVb;
	
	private String node = "";
	private String businessDate = "";
	private String feedDate = "";
	private long cronCount = 1;
	private String cronName = "";
	private String cronStatus = "";
	private String startCronNode = "";
	private String startCronHostName = "";
	
	
	private String majorBuild = "";
	private String templateName = "";
	private String adfNumber = "";
	private int	adfScheduleStatusAt = 206;
	private String adfScheduleStatus = "";
	private String nodeOverride = "";
	private String nodeRequest = "";
	private String NodeOverrideTime = "";
	private String NodeRequestTime = "";
	private String operationFroPopUp="";
	private String eodModifyFlag="";
	private String reInitiateOperation = "";
	private String reInitiateStatus = "";
	private String acquisitionProcessType = "";
	private int acquisitionProcessTypeAT = 1079;
	private String updateAllAvailableTemplateStatus;
	private String adfType = "";
	private String adfCustomStatus = "";
	private String frequencyProcess = "";
	private int frequencyProcessAt = 1077;
	private int makerId = 0; 
	private String logStartTime ="";
	private String categoryType ="";
	
	public String getBuild() {
		return build;
	}
	public void setBuild(String build) {
		this.build = build;
	}
	public String getScheduledDate() {
		return scheduledDate;
	}
	public void setScheduledDate(String scheduledDate) {
		this.scheduledDate = scheduledDate;
	}
	public String getBuildNumber() {
		return buildNumber;
	}
	public void setBuildNumber(String buildNumber) {
		this.buildNumber = buildNumber;
	}
	public int getParallelProcsCount() {
		return parallelProcsCount;
	}
	public void setParallelProcsCount(int parallelProcsCount) {
		this.parallelProcsCount = parallelProcsCount;
	}
	public String getNotify() {
		return notify;
	}
	public void setNotify(String notify) {
		this.notify = notify;
	}
	public String getSupportContact() {
		return supportContact;
	}
	public void setSupportContact(String supportContact) {
		this.supportContact = supportContact;
	}
	public String getSupportContactNumber() {
		return supportContactNumber;
	}
	public void setSupportContactNumber(String supportContactNumber) {
		this.supportContactNumber = supportContactNumber;
	}
	public int getSubmitterId() {
		return submitterId;
	}
	public void setSubmitterId(int submitterId) {
		this.submitterId = submitterId;
	}
	public String getStartTime() {
		return startTime;
	}
	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public int getBuildScheduleStatusAt() {
		return buildScheduleStatusAt;
	}
	public void setBuildScheduleStatusAt(int buildScheduleStatusAt) {
		this.buildScheduleStatusAt = buildScheduleStatusAt;
	}
	public String getBuildScheduleStatus() {
		return buildScheduleStatus;
	}
	public void setBuildScheduleStatus(String buildScheduleStatus) {
		this.buildScheduleStatus = buildScheduleStatus;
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
	public String getExpandFlag() {
		return expandFlag;
	}
	public void setExpandFlag(String expandFlag) {
		this.expandFlag = expandFlag;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	public static long getSerialVersionUID() {
		return serialVersionUID;
	}
	public String getCronStatus() {
		return cronStatus;
	}
	public void setCronStatus(String cronStatus) {
		this.cronStatus = cronStatus;
	}
	/*public List<AdfSchedulesDetailsVb> getBuildSchedulesDetails() {
		return adfSchedulesDetailsVb;
	}
	public void setBuildSchedulesDetails(
			List<AdfSchedulesDetailsVb> adfSchedulesDetailsVb) {
		this.adfSchedulesDetailsVb = adfSchedulesDetailsVb;
	}*/
	public FileInfoVb getFileInfoVb() {
		return fileInfoVb;
	}
	public void setFileInfoVb(FileInfoVb fileInfoVb) {
		this.fileInfoVb = fileInfoVb;
	}
	public String getDbDateTime() {
		return dbDateTime;
	}
	public void setDbDateTime(String dbDateTime) {
		this.dbDateTime = dbDateTime;
	}
	public long getCronCount() {
		return cronCount;
	}
	public void setCronCount(long cronCount) {
		this.cronCount = cronCount;
	}
	public String getCronName() {
		return cronName;
	}
	public void setCronName(String cronName) {
		this.cronName = cronName;
	}
	public String getNode() {
		return node;
	}
	public void setNode(String node) {
		this.node = node;
	}
	public String getBusinessDate() {
		return businessDate;
	}
	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}
	public String getFeedDate() {
		return feedDate;
	}
	public void setFeedDate(String feedDate) {
		this.feedDate = feedDate;
	}
	public String getStartCronNode() {
		return startCronNode;
	}
	public void setStartCronNode(String startCronNode) {
		this.startCronNode = startCronNode;
	}
	public String getStartCronHostName() {
		return startCronHostName;
	}
	public void setStartCronHostName(String startCronHostName) {
		this.startCronHostName = startCronHostName;
	}
	public String getMajorBuild() {
		return majorBuild;
	}
	public void setMajorBuild(String majorBuild) {
		this.majorBuild = majorBuild;
	}
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	public String getAdfNumber() {
		return adfNumber;
	}
	public void setAdfNumber(String adfNumber) {
		this.adfNumber = adfNumber;
	}
	public int getAdfScheduleStatusAt() {
		return adfScheduleStatusAt;
	}
	public void setAdfScheduleStatusAt(int adfScheduleStatusAt) {
		this.adfScheduleStatusAt = adfScheduleStatusAt;
	}
	public String getAdfScheduleStatus() {
		return adfScheduleStatus;
	}
	public void setAdfScheduleStatus(String adfScheduleStatus) {
		this.adfScheduleStatus = adfScheduleStatus;
	}
	public String getNodeOverrideTime() {
		return NodeOverrideTime;
	}
	public void setNodeOverrideTime(String nodeOverrideTime) {
		NodeOverrideTime = nodeOverrideTime;
	}
	public String getNodeRequestTime() {
		return NodeRequestTime;
	}
	public void setNodeRequestTime(String nodeRequestTime) {
		NodeRequestTime = nodeRequestTime;
	}
	public String getNodeOverride() {
		return nodeOverride;
	}
	public void setNodeOverride(String nodeOverride) {
		this.nodeOverride = nodeOverride;
	}
	public String getNodeRequest() {
		return nodeRequest;
	}
	public void setNodeRequest(String nodeRequest) {
		this.nodeRequest = nodeRequest;
	}
	public String getOperationFroPopUp() {
		return operationFroPopUp;
	}
	public void setOperationFroPopUp(String operationFroPopUp) {
		this.operationFroPopUp = operationFroPopUp;
	}
	public String getEodModifyFlag() {
		return eodModifyFlag;
	}
	public void setEodModifyFlag(String eodModifyFlag) {
		this.eodModifyFlag = eodModifyFlag;
	}
	public String getReInitiateOperation() {
		return reInitiateOperation;
	}
	public void setReInitiateOperation(String reInitiateOperation) {
		this.reInitiateOperation = reInitiateOperation;
	}
	public String getReInitiateStatus() {
		return reInitiateStatus;
	}
	public void setReInitiateStatus(String reInitiateStatus) {
		this.reInitiateStatus = reInitiateStatus;
	}
	public List<AdfSchedulesDetailsVb> getAdfSchedulesDetailsList() {
		return adfSchedulesDetailsList;
	}
	public void setAdfSchedulesDetailsList(
			List<AdfSchedulesDetailsVb> adfSchedulesDetailsList) {
		this.adfSchedulesDetailsList = adfSchedulesDetailsList;
	}
	public List<AdfControlsVb> getAdfControlsList() {
		return adfControlsList;
	}
	public void setAdfControlsList(List<AdfControlsVb> adfControlsList) {
		this.adfControlsList = adfControlsList;
	}
	public String getAcquisitionProcessType() {
		return acquisitionProcessType;
	}
	public void setAcquisitionProcessType(String acquisitionProcessType) {
		this.acquisitionProcessType = acquisitionProcessType;
	}
	public int getAcquisitionProcessTypeAT() {
		return acquisitionProcessTypeAT;
	}
	public void setAcquisitionProcessTypeAT(int acquisitionProcessTypeAT) {
		this.acquisitionProcessTypeAT = acquisitionProcessTypeAT;
	}
	public String getUpdateAllAvailableTemplateStatus() {
		return updateAllAvailableTemplateStatus;
	}
	public void setUpdateAllAvailableTemplateStatus(
			String updateAllAvailableTemplateStatus) {
		this.updateAllAvailableTemplateStatus = updateAllAvailableTemplateStatus;
	}
	public String getAdfType() {
		return adfType;
	}
	public void setAdfType(String adfType) {
		this.adfType = adfType;
	}
	public String getAdfCustomStatus() {
		return adfCustomStatus;
	}
	public void setAdfCustomStatus(String adfCustomStatus) {
		this.adfCustomStatus = adfCustomStatus;
	}
	public String getFrequencyProcess() {
		return frequencyProcess;
	}
	public void setFrequencyProcess(String frequencyProcess) {
		this.frequencyProcess = frequencyProcess;
	}
	public int getFrequencyProcessAt() {
		return frequencyProcessAt;
	}
	public void setFrequencyProcessAt(int frequencyProcessAt) {
		this.frequencyProcessAt = frequencyProcessAt;
	}
	public int getMakerId() {
		return makerId;
	}
	public void setMakerId(int makerId) {
		this.makerId = makerId;
	}
	public String getLogStartTime() {
		return logStartTime;
	}
	public void setLogStartTime(String logStartTime) {
		this.logStartTime = logStartTime;
	}
	public String getCategoryType() {
		return categoryType;
	}
	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}
}