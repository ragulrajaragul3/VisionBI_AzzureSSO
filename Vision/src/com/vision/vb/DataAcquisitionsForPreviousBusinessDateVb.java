package com.vision.vb;

public class DataAcquisitionsForPreviousBusinessDateVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	
	private String country="";
	private String leBook="";
	private int processFrequencyat=1077;
	private String processFrequency="";
	private int acquControlstatusnt=1;
	private int acquControlstatus=-1;
	private String businessDate="";
	private String templateName="";
	private int databaseTypeAt=1082;
	private String databaseType="";
	private int acquisitionStatusAt=1084;
	private String acquisitionStatus="";
	private int typeOfProcessAt=1079;
	private String typeOfProcess="";
	private int sourceScriptTypeAt=1083;
	private String sourceScriptType="";
	private int connectivityTypeAt=1083;
	private String connectivityType="";
	private int targetScriptsTypeAt=1083;
	private String targetScriptsType="";
	private int readinessScriptsTypeAt=1083;
	private String readinessScriptsType="";
	private int preactivityScriptTypeAt=1083;
	private String preactivityScriptType="";
	private int integrityScriptTypeAt = 1083;
	private String integrityScriptType = "";
	private String destinationConnectivityDetails="";
	private String connectivityDetails="";
	private String databaseConnectivityType="";
	private String serverFolderDetails="";
	private String sourceServerScript="";
	private String targetServerScript="";
	private String acquisitionReadinessScript="";
	private String processStartDay="";
	private String processStartTime="";
	private String processEndDay="";
	private String processEndTime="";
	private String processSequence="";
	private String accessPermission="";
	private String eodFlag="";
	private String recordCount="";
	private String integrityScriptName="";
	private String timeslotDay1="";
	private String timeslotDay2="";
	private String timeslotDay3="";
	private String timeSlotL1="";
	private String timeSlotL2="";
	private String timeSlotL3="";
	private String alertMobNoL1="";
	private String alertMobNoL2="";
	private String alertMobNoL3="";
	private String alertEmailIDL1="";
	private String alertEmailIDL2="";
	private String alertEmailIDL3="";
	private String hiddenEmailId1="";
	private String hiddenEmailId2="";
	private String hiddenEmailId3="";
	private String autoAuthorizationDay="";
	private String autoAuthorizationTime="";
	private String emailIdCompletion="";
	private String emailIdFailed="";    
	private String excelTemplateId="";
	private String filePattern="";
	private String alertSendFlag1="";
	private String alertSendFlag2="";
	private String alertSendFlag3="";
	private String successEmailFlag="";
	private String failEmailFlag="";
	private String eodInitiatedFlag="";
	private String dateLastExtraction="";
	private String debugMode="";

	private String mandatoryFlag= "";
	private int mandatoryFlagAt = 1201;
	private long authId;
	private String authDay= "";
	private String authTime= "";
	private String nodeRequest= "";
	private String nodeOverride= "";
	private String nodeRequestDay="";
	private String nodeRequestTime= "";
	private String nodeOverrideday= "";
	private String nodeOverrideTime= "";
	private int extIterationCount=0;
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
	public int getProcessFrequencyat() {
		return processFrequencyat;
	}
	public void setProcessFrequencyat(int processFrequencyat) {
		this.processFrequencyat = processFrequencyat;
	}
	public String getProcessFrequency() {
		return processFrequency;
	}
	public void setProcessFrequency(String processFrequency) {
		this.processFrequency = processFrequency;
	}
	public int getAcquControlstatusnt() {
		return acquControlstatusnt;
	}
	public void setAcquControlstatusnt(int acquControlstatusnt) {
		this.acquControlstatusnt = acquControlstatusnt;
	}
	public int getAcquControlstatus() {
		return acquControlstatus;
	}
	public void setAcquControlstatus(int acquControlstatus) {
		this.acquControlstatus = acquControlstatus;
	}
	public String getBusinessDate() {
		return businessDate;
	}
	public void setBusinessDate(String businessDate) {
		this.businessDate = businessDate;
	}
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	public int getDatabaseTypeAt() {
		return databaseTypeAt;
	}
	public void setDatabaseTypeAt(int databaseTypeAt) {
		this.databaseTypeAt = databaseTypeAt;
	}
	public String getDatabaseType() {
		return databaseType;
	}
	public void setDatabaseType(String databaseType) {
		this.databaseType = databaseType;
	}
	public int getAcquisitionStatusAt() {
		return acquisitionStatusAt;
	}
	public void setAcquisitionStatusAt(int acquisitionStatusAt) {
		this.acquisitionStatusAt = acquisitionStatusAt;
	}
	public String getAcquisitionStatus() {
		return acquisitionStatus;
	}
	public void setAcquisitionStatus(String acquisitionStatus) {
		this.acquisitionStatus = acquisitionStatus;
	}
	public int getTypeOfProcessAt() {
		return typeOfProcessAt;
	}
	public void setTypeOfProcessAt(int typeOfProcessAt) {
		this.typeOfProcessAt = typeOfProcessAt;
	}
	public String getTypeOfProcess() {
		return typeOfProcess;
	}
	public void setTypeOfProcess(String typeOfProcess) {
		this.typeOfProcess = typeOfProcess;
	}
	public int getSourceScriptTypeAt() {
		return sourceScriptTypeAt;
	}
	public void setSourceScriptTypeAt(int sourceScriptTypeAt) {
		this.sourceScriptTypeAt = sourceScriptTypeAt;
	}
	public String getSourceScriptType() {
		return sourceScriptType;
	}
	public void setSourceScriptType(String sourceScriptType) {
		this.sourceScriptType = sourceScriptType;
	}
	public int getConnectivityTypeAt() {
		return connectivityTypeAt;
	}
	public void setConnectivityTypeAt(int connectivityTypeAt) {
		this.connectivityTypeAt = connectivityTypeAt;
	}
	public String getConnectivityType() {
		return connectivityType;
	}
	public void setConnectivityType(String connectivityType) {
		this.connectivityType = connectivityType;
	}
	public int getTargetScriptsTypeAt() {
		return targetScriptsTypeAt;
	}
	public void setTargetScriptsTypeAt(int targetScriptsTypeAt) {
		this.targetScriptsTypeAt = targetScriptsTypeAt;
	}
	public String getTargetScriptsType() {
		return targetScriptsType;
	}
	public void setTargetScriptsType(String targetScriptsType) {
		this.targetScriptsType = targetScriptsType;
	}
	public int getReadinessScriptsTypeAt() {
		return readinessScriptsTypeAt;
	}
	public void setReadinessScriptsTypeAt(int readinessScriptsTypeAt) {
		this.readinessScriptsTypeAt = readinessScriptsTypeAt;
	}
	public String getReadinessScriptsType() {
		return readinessScriptsType;
	}
	public void setReadinessScriptsType(String readinessScriptsType) {
		this.readinessScriptsType = readinessScriptsType;
	}
	public int getPreactivityScriptTypeAt() {
		return preactivityScriptTypeAt;
	}
	public void setPreactivityScriptTypeAt(int preactivityScriptTypeAt) {
		this.preactivityScriptTypeAt = preactivityScriptTypeAt;
	}
	public String getPreactivityScriptType() {
		return preactivityScriptType;
	}
	public void setPreactivityScriptType(String preactivityScriptType) {
		this.preactivityScriptType = preactivityScriptType;
	}
	public int getIntegrityScriptTypeAt() {
		return integrityScriptTypeAt;
	}
	public void setIntegrityScriptTypeAt(int integrityScriptTypeAt) {
		this.integrityScriptTypeAt = integrityScriptTypeAt;
	}
	public String getIntegrityScriptType() {
		return integrityScriptType;
	}
	public void setIntegrityScriptType(String integrityScriptType) {
		this.integrityScriptType = integrityScriptType;
	}
	public String getDestinationConnectivityDetails() {
		return destinationConnectivityDetails;
	}
	public void setDestinationConnectivityDetails(
			String destinationConnectivityDetails) {
		this.destinationConnectivityDetails = destinationConnectivityDetails;
	}
	public String getConnectivityDetails() {
		return connectivityDetails;
	}
	public void setConnectivityDetails(String connectivityDetails) {
		this.connectivityDetails = connectivityDetails;
	}
	public String getDatabaseConnectivityType() {
		return databaseConnectivityType;
	}
	public void setDatabaseConnectivityType(String databaseConnectivityType) {
		this.databaseConnectivityType = databaseConnectivityType;
	}
	public String getServerFolderDetails() {
		return serverFolderDetails;
	}
	public void setServerFolderDetails(String serverFolderDetails) {
		this.serverFolderDetails = serverFolderDetails;
	}
	public String getSourceServerScript() {
		return sourceServerScript;
	}
	public void setSourceServerScript(String sourceServerScript) {
		this.sourceServerScript = sourceServerScript;
	}
	public String getTargetServerScript() {
		return targetServerScript;
	}
	public void setTargetServerScript(String targetServerScript) {
		this.targetServerScript = targetServerScript;
	}
	public String getAcquisitionReadinessScript() {
		return acquisitionReadinessScript;
	}
	public void setAcquisitionReadinessScript(String acquisitionReadinessScript) {
		this.acquisitionReadinessScript = acquisitionReadinessScript;
	}
	public String getProcessStartDay() {
		return processStartDay;
	}
	public void setProcessStartDay(String processStartDay) {
		this.processStartDay = processStartDay;
	}
	public String getProcessStartTime() {
		return processStartTime;
	}
	public void setProcessStartTime(String processStartTime) {
		this.processStartTime = processStartTime;
	}
	public String getProcessEndDay() {
		return processEndDay;
	}
	public void setProcessEndDay(String processEndDay) {
		this.processEndDay = processEndDay;
	}
	public String getProcessEndTime() {
		return processEndTime;
	}
	public void setProcessEndTime(String processEndTime) {
		this.processEndTime = processEndTime;
	}
	public String getProcessSequence() {
		return processSequence;
	}
	public void setProcessSequence(String processSequence) {
		this.processSequence = processSequence;
	}
	public String getAccessPermission() {
		return accessPermission;
	}
	public void setAccessPermission(String accessPermission) {
		this.accessPermission = accessPermission;
	}
	public String getEodFlag() {
		return eodFlag;
	}
	public void setEodFlag(String eodFlag) {
		this.eodFlag = eodFlag;
	}
	public String getRecordCount() {
		return recordCount;
	}
	public void setRecordCount(String recordCount) {
		this.recordCount = recordCount;
	}
	public String getIntegrityScriptName() {
		return integrityScriptName;
	}
	public void setIntegrityScriptName(String integrityScriptName) {
		this.integrityScriptName = integrityScriptName;
	}
	public String getTimeslotDay1() {
		return timeslotDay1;
	}
	public void setTimeslotDay1(String timeslotDay1) {
		this.timeslotDay1 = timeslotDay1;
	}
	public String getTimeslotDay2() {
		return timeslotDay2;
	}
	public void setTimeslotDay2(String timeslotDay2) {
		this.timeslotDay2 = timeslotDay2;
	}
	public String getTimeslotDay3() {
		return timeslotDay3;
	}
	public void setTimeslotDay3(String timeslotDay3) {
		this.timeslotDay3 = timeslotDay3;
	}
	public String getTimeSlotL1() {
		return timeSlotL1;
	}
	public void setTimeSlotL1(String timeSlotL1) {
		this.timeSlotL1 = timeSlotL1;
	}
	public String getTimeSlotL2() {
		return timeSlotL2;
	}
	public void setTimeSlotL2(String timeSlotL2) {
		this.timeSlotL2 = timeSlotL2;
	}
	public String getTimeSlotL3() {
		return timeSlotL3;
	}
	public void setTimeSlotL3(String timeSlotL3) {
		this.timeSlotL3 = timeSlotL3;
	}
	public String getAlertMobNoL1() {
		return alertMobNoL1;
	}
	public void setAlertMobNoL1(String alertMobNoL1) {
		this.alertMobNoL1 = alertMobNoL1;
	}
	public String getAlertMobNoL2() {
		return alertMobNoL2;
	}
	public void setAlertMobNoL2(String alertMobNoL2) {
		this.alertMobNoL2 = alertMobNoL2;
	}
	public String getAlertMobNoL3() {
		return alertMobNoL3;
	}
	public void setAlertMobNoL3(String alertMobNoL3) {
		this.alertMobNoL3 = alertMobNoL3;
	}
	public String getAlertEmailIDL1() {
		return alertEmailIDL1;
	}
	public void setAlertEmailIDL1(String alertEmailIDL1) {
		this.alertEmailIDL1 = alertEmailIDL1;
	}
	public String getAlertEmailIDL2() {
		return alertEmailIDL2;
	}
	public void setAlertEmailIDL2(String alertEmailIDL2) {
		this.alertEmailIDL2 = alertEmailIDL2;
	}
	public String getAlertEmailIDL3() {
		return alertEmailIDL3;
	}
	public void setAlertEmailIDL3(String alertEmailIDL3) {
		this.alertEmailIDL3 = alertEmailIDL3;
	}
	public String getHiddenEmailId1() {
		return hiddenEmailId1;
	}
	public void setHiddenEmailId1(String hiddenEmailId1) {
		this.hiddenEmailId1 = hiddenEmailId1;
	}
	public String getHiddenEmailId2() {
		return hiddenEmailId2;
	}
	public void setHiddenEmailId2(String hiddenEmailId2) {
		this.hiddenEmailId2 = hiddenEmailId2;
	}
	public String getHiddenEmailId3() {
		return hiddenEmailId3;
	}
	public void setHiddenEmailId3(String hiddenEmailId3) {
		this.hiddenEmailId3 = hiddenEmailId3;
	}
	public String getAutoAuthorizationDay() {
		return autoAuthorizationDay;
	}
	public void setAutoAuthorizationDay(String autoAuthorizationDay) {
		this.autoAuthorizationDay = autoAuthorizationDay;
	}
	public String getAutoAuthorizationTime() {
		return autoAuthorizationTime;
	}
	public void setAutoAuthorizationTime(String autoAuthorizationTime) {
		this.autoAuthorizationTime = autoAuthorizationTime;
	}
	public String getEmailIdCompletion() {
		return emailIdCompletion;
	}
	public void setEmailIdCompletion(String emailIdCompletion) {
		this.emailIdCompletion = emailIdCompletion;
	}
	public String getEmailIdFailed() {
		return emailIdFailed;
	}
	public void setEmailIdFailed(String emailIdFailed) {
		this.emailIdFailed = emailIdFailed;
	}
	public String getExcelTemplateId() {
		return excelTemplateId;
	}
	public void setExcelTemplateId(String excelTemplateId) {
		this.excelTemplateId = excelTemplateId;
	}
	public String getFilePattern() {
		return filePattern;
	}
	public void setFilePattern(String filePattern) {
		this.filePattern = filePattern;
	}
	public String getAlertSendFlag1() {
		return alertSendFlag1;
	}
	public void setAlertSendFlag1(String alertSendFlag1) {
		this.alertSendFlag1 = alertSendFlag1;
	}
	public String getAlertSendFlag2() {
		return alertSendFlag2;
	}
	public void setAlertSendFlag2(String alertSendFlag2) {
		this.alertSendFlag2 = alertSendFlag2;
	}
	public String getAlertSendFlag3() {
		return alertSendFlag3;
	}
	public void setAlertSendFlag3(String alertSendFlag3) {
		this.alertSendFlag3 = alertSendFlag3;
	}
	public String getSuccessEmailFlag() {
		return successEmailFlag;
	}
	public void setSuccessEmailFlag(String successEmailFlag) {
		this.successEmailFlag = successEmailFlag;
	}
	public String getFailEmailFlag() {
		return failEmailFlag;
	}
	public void setFailEmailFlag(String failEmailFlag) {
		this.failEmailFlag = failEmailFlag;
	}
	public String getEodInitiatedFlag() {
		return eodInitiatedFlag;
	}
	public void setEodInitiatedFlag(String eodInitiatedFlag) {
		this.eodInitiatedFlag = eodInitiatedFlag;
	}
	public String getDateLastExtraction() {
		return dateLastExtraction;
	}
	public void setDateLastExtraction(String dateLastExtraction) {
		this.dateLastExtraction = dateLastExtraction;
	}
	public String getDebugMode() {
		return debugMode;
	}
	public void setDebugMode(String debugMode) {
		this.debugMode = debugMode;
	}
	public String getMandatoryFlag() {
		return mandatoryFlag;
	}
	public void setMandatoryFlag(String mandatoryFlag) {
		this.mandatoryFlag = mandatoryFlag;
	}
	public long getAuthId() {
		return authId;
	}
	public void setAuthId(long authId) {
		this.authId = authId;
	}
	public String getAuthDay() {
		return authDay;
	}
	public void setAuthDay(String authDay) {
		this.authDay = authDay;
	}
	public String getAuthTime() {
		return authTime;
	}
	public void setAuthTime(String authTime) {
		this.authTime = authTime;
	}
	public String getNodeRequest() {
		return nodeRequest;
	}
	public void setNodeRequest(String nodeRequest) {
		this.nodeRequest = nodeRequest;
	}
	public String getNodeOverride() {
		return nodeOverride;
	}
	public void setNodeOverride(String nodeOverride) {
		this.nodeOverride = nodeOverride;
	}
	public String getNodeRequestDay() {
		return nodeRequestDay;
	}
	public void setNodeRequestDay(String nodeRequestDay) {
		this.nodeRequestDay = nodeRequestDay;
	}
	public String getNodeRequestTime() {
		return nodeRequestTime;
	}
	public void setNodeRequestTime(String nodeRequestTime) {
		this.nodeRequestTime = nodeRequestTime;
	}
	public String getNodeOverrideday() {
		return nodeOverrideday;
	}
	public void setNodeOverrideday(String nodeOverrideday) {
		this.nodeOverrideday = nodeOverrideday;
	}
	public String getNodeOverrideTime() {
		return nodeOverrideTime;
	}
	public void setNodeOverrideTime(String nodeOverrideTime) {
		this.nodeOverrideTime = nodeOverrideTime;
	}
	public int getExtIterationCount() {
		return extIterationCount;
	}
	public void setExtIterationCount(int extIterationCount) {
		this.extIterationCount = extIterationCount;
	}
	public int getMandatoryFlagAt() {
		return mandatoryFlagAt;
	}
	public void setMandatoryFlagAt(int mandatoryFlagAt) {
		this.mandatoryFlagAt = mandatoryFlagAt;
	}

}
