package com.vision.vb;

public class DataAcquConsoleVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private String reportId = "";
	private String status = "";
	private String errorMessage = "";
	private String outputTab = "";
	private String categoryType = "";
	private String categoryDesc = "";
	private String leBook = "";
	private String leBookDesc = "";
	private String acqProcessType = "";
	private String sortField = "";
	private String yetToProcess= "";
	private String inProgress= "";
	private String failed= "";
	private String completed= "";
	private String total= "";
	private String template= "";
	private String sms= "";
	private String email= "";
	private String audit= "";
	private String frequency= "";
	private String adfUpload= "";
	private String sequenceID= "";
	private String dateStamp= "";
	private String mobileNumber= "";
	private String messageText= "";
	private String emailID= "";
	private String description= "";
	private String alertType= "";
	private String smsStatus= "";
	private String emailStatus= "";
	private String auditStatus= "";
	private String query= "";
	
	private String country="";
	private int processFrequencyat=1077;
	private String processFrequency="";
	private int acquControlstatusnt=1;
	private int acquControlstatus=-1;
	
	private String businessDate1="";
	private String businessDate="";
	private int templateNameAt=1076;
	private String templateName="";
	private int acquisitionStatusAt=1084;
	private String acquisitionStatus="";
	private String stagingName="";
	private String nextProcessTime="";
	private int typeOfProcessAt=1079;
	private String typeOfProcess="";
	private String destinationConnectivityDetails="";
	private String connectivityDetails="";
	private String portNumber="";
	private int databaseTypeAt=1082;
	private String databaseType="";
	private String databaseConnectivityType="";
	private String serverFolderDetails="";
	private int sourceScriptTypeAt=1083;
	private String sourceScriptType="";
	private String sourceServerScript="";
	private String targetServerScript="";
	private String acquisitionReadinessScript="";
	private String processStartTime="";
	private String processEndTime="";
	private String processSequence="";
	private String accessPermission="";
	private String eodFlag="";
	private String recordCount="";
	private String integrityScriptName="";
	private int connectivityTypeAt=1083;
	private String connectivityType="";
	private String acquisitionProcessFlag="";
	private String acquisitionFlag="";
	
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
	private String autoAuthorizationTime="";
	private String emailIdCompletion="";
	private String emailIdFailed="";    
	private String templateDescription = "";
	private String filePattern="";
	private String excelTemplateId = "";
	private String readinessScriptsType = "";
	private int readinessScriptsTypeAt= 1083;
	private int preactivityScriptTypeAt= 1083;
	private String preactivityScriptType="";
	private String preactivityScript= "";
	private int targetScriptTypeAt= 1083;
	private String targetScriptType = "";

	private String alertSendFlag1="";
	private String alertSendFlag2="";
	private String alertSendFlag3="";
	private String successEmailFlag="";
	private String failEmailFlag="";
	private String eodInitiatedFlag="";
	private String dateLastExtraction="";
	private String debugMode="";
	private int targetScriptsTypeAt=1083;
	private String targetScriptsType="";

	private String dataColumn1 = "";
	private String dataColumn2 = "";
	private String dataColumn3 = "";
	private String dataColumn4 = "";
	private String dataColumn5 = "";
	private String dataColumn6 = "";
	private String dataColumn7 = "";
	private String dataColumn8 = "";
	private String dataColumn9 = "";
	private String dataColumn10 = ""; 
	private String dataColumn11 = ""; 
	private String dataColumn12 = ""; 
	private String dataColumn13 = ""; 
	private String dataColumn14 = ""; 
	private String dataColumn15 = ""; 
	private String dataColumn16 = ""; 
	private String dataColumn17 = ""; 
	private String dataColumn18 = ""; 
	private String dataColumn19 = ""; 
	private String dataColumn20 = ""; 
	private String dataColumn21 = ""; 
	private String dataColumn22 = ""; 
	private int extIterationCount=0;
	private String mandatoryFlag= "";
	private long authId;
	private String authTime= "";
	private String nodeRequest= "";
	private String nodeOverride= "";
	private String nodeRequestTime= "";
	private String nodeOverrideTime= "";
	private String authDay= "";
	private String nodeRequestDay="";
	private String nodeOverrideday= "";
	private String processStartDay="";
	private String processEndDay="";
	private String timeslotDay1="";
	private String timeslotDay2="";
	private String timeslotDay3="";
	private String autoAuthorizationDay="";

	private String logicFlag= "";

	private String frequencyProcess = ""; 

	
	public String getLogicFlag() {
		return logicFlag;
	}
	public void setLogicFlag(String logicFlag) {
		this.logicFlag = logicFlag;
	}
	public String getBusinessDate1() {
		return businessDate1;
	}
	public void setBusinessDate1(String businessDate1) {
		this.businessDate1 = businessDate1;
	}
	public String getFrequencyProcess() {
		return frequencyProcess;
	}
	public void setFrequencyProcess(String frequencyProcess) {
		this.frequencyProcess = frequencyProcess;
	}
	public String getDataColumn1() {
		return dataColumn1;
	}
	public void setDataColumn1(String dataColumn1) {
		this.dataColumn1 = dataColumn1;
	}
	public String getDataColumn2() {
		return dataColumn2;
	}
	public void setDataColumn2(String dataColumn2) {
		this.dataColumn2 = dataColumn2;
	}
	public String getDataColumn3() {
		return dataColumn3;
	}
	public void setDataColumn3(String dataColumn3) {
		this.dataColumn3 = dataColumn3;
	}
	public String getDataColumn4() {
		return dataColumn4;
	}
	public void setDataColumn4(String dataColumn4) {
		this.dataColumn4 = dataColumn4;
	}
	public String getDataColumn5() {
		return dataColumn5;
	}
	public void setDataColumn5(String dataColumn5) {
		this.dataColumn5 = dataColumn5;
	}
	public String getDataColumn6() {
		return dataColumn6;
	}
	public void setDataColumn6(String dataColumn6) {
		this.dataColumn6 = dataColumn6;
	}
	public String getDataColumn7() {
		return dataColumn7;
	}
	public void setDataColumn7(String dataColumn7) {
		this.dataColumn7 = dataColumn7;
	}
	public String getDataColumn8() {
		return dataColumn8;
	}
	public void setDataColumn8(String dataColumn8) {
		this.dataColumn8 = dataColumn8;
	}
	public String getDataColumn9() {
		return dataColumn9;
	}
	public void setDataColumn9(String dataColumn9) {
		this.dataColumn9 = dataColumn9;
	}
	public String getDataColumn10() {
		return dataColumn10;
	}
	public void setDataColumn10(String dataColumn10) {
		this.dataColumn10 = dataColumn10;
	}
	public String getDataColumn11() {
		return dataColumn11;
	}
	public void setDataColumn11(String dataColumn11) {
		this.dataColumn11 = dataColumn11;
	}
	public String getDataColumn12() {
		return dataColumn12;
	}
	public void setDataColumn12(String dataColumn12) {
		this.dataColumn12 = dataColumn12;
	}
	public String getDataColumn13() {
		return dataColumn13;
	}
	public void setDataColumn13(String dataColumn13) {
		this.dataColumn13 = dataColumn13;
	}
	public String getDataColumn14() {
		return dataColumn14;
	}
	public void setDataColumn14(String dataColumn14) {
		this.dataColumn14 = dataColumn14;
	}
	public String getDataColumn15() {
		return dataColumn15;
	}
	public void setDataColumn15(String dataColumn15) {
		this.dataColumn15 = dataColumn15;
	}
	public String getDataColumn16() {
		return dataColumn16;
	}
	public void setDataColumn16(String dataColumn16) {
		this.dataColumn16 = dataColumn16;
	}
	public String getDataColumn17() {
		return dataColumn17;
	}
	public void setDataColumn17(String dataColumn17) {
		this.dataColumn17 = dataColumn17;
	}
	public String getDataColumn18() {
		return dataColumn18;
	}
	public void setDataColumn18(String dataColumn18) {
		this.dataColumn18 = dataColumn18;
	}
	public String getDataColumn19() {
		return dataColumn19;
	}
	public void setDataColumn19(String dataColumn19) {
		this.dataColumn19 = dataColumn19;
	}
	public String getDataColumn20() {
		return dataColumn20;
	}
	public void setDataColumn20(String dataColumn20) {
		this.dataColumn20 = dataColumn20;
	}
	public String getDataColumn21() {
		return dataColumn21;
	}
	public void setDataColumn21(String dataColumn21) {
		this.dataColumn21 = dataColumn21;
	}
	public String getDataColumn22() {
		return dataColumn22;
	}
	public void setDataColumn22(String dataColumn22) {
		this.dataColumn22 = dataColumn22;
	}
	public String getQuery() {
		return query;
	}
	public void setQuery(String query) {
		this.query = query;
	}
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public String getOutputTab() {
		return outputTab;
	}
	public void setOutputTab(String outputTab) {
		this.outputTab = outputTab;
	}
	public String getCategoryType() {
		return categoryType;
	}
	public void setCategoryType(String categoryType) {
		this.categoryType = categoryType;
	}
	public String getCategoryDesc() {
		return categoryDesc;
	}
	public void setCategoryDesc(String categoryDesc) {
		this.categoryDesc = categoryDesc;
	}
	public String getAcqProcessType() {
		return acqProcessType;
	}
	public void setAcqProcessType(String acqProcessType) {
		this.acqProcessType = acqProcessType;
	}
	public String getYetToProcess() {
		return yetToProcess;
	}
	public void setYetToProcess(String yetToProcess) {
		this.yetToProcess = yetToProcess;
	}
	public String getInProgress() {
		return inProgress;
	}
	public void setInProgress(String inProgress) {
		this.inProgress = inProgress;
	}
	public String getFailed() {
		return failed;
	}
	public void setFailed(String failed) {
		this.failed = failed;
	}
	public String getCompleted() {
		return completed;
	}
	public void setCompleted(String completed) {
		this.completed = completed;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public String getSortField() {
		return sortField;
	}
	public void setSortField(String sortField) {
		this.sortField = sortField;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getLeBookDesc() {
		return leBookDesc;
	}
	public void setLeBookDesc(String leBookDesc) {
		this.leBookDesc = leBookDesc;
	}
	public String getTemplate() {
		return template;
	}
	public void setTemplate(String template) {
		this.template = template;
	}
	public String getSms() {
		return sms;
	}
	public void setSms(String sms) {
		this.sms = sms;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAudit() {
		return audit;
	}
	public void setAudit(String audit) {
		this.audit = audit;
	}
	public String getFrequency() {
		return frequency;
	}
	public void setFrequency(String frequency) {
		this.frequency = frequency;
	}
	public String getAdfUpload() {
		return adfUpload;
	}
	public void setAdfUpload(String adfUpload) {
		this.adfUpload = adfUpload;
	}
	public String getSequenceID() {
		return sequenceID;
	}
	public void setSequenceID(String sequenceID) {
		this.sequenceID = sequenceID;
	}
	public String getDateStamp() {
		return dateStamp;
	}
	public void setDateStamp(String dateStamp) {
		this.dateStamp = dateStamp;
	}
	public String getMobileNumber() {
		return mobileNumber;
	}
	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}
	public String getMessageText() {
		return messageText;
	}
	public void setMessageText(String messageText) {
		this.messageText = messageText;
	}
	public String getEmailID() {
		return emailID;
	}
	public void setEmailID(String emailID) {
		this.emailID = emailID;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getAlertType() {
		return alertType;
	}
	public void setAlertType(String alertType) {
		this.alertType = alertType;
	}
	public String getSmsStatus() {
		return smsStatus;
	}
	public void setSmsStatus(String smsStatus) {
		this.smsStatus = smsStatus;
	}
	public String getEmailStatus() {
		return emailStatus;
	}
	public void setEmailStatus(String emailStatus) {
		this.emailStatus = emailStatus;
	}
	public String getAuditStatus() {
		return auditStatus;
	}
	public void setAuditStatus(String auditStatus) {
		this.auditStatus = auditStatus;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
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
	public int getTemplateNameAt() {
		return templateNameAt;
	}
	public void setTemplateNameAt(int templateNameAt) {
		this.templateNameAt = templateNameAt;
	}
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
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
	public String getStagingName() {
		return stagingName;
	}
	public void setStagingName(String stagingName) {
		this.stagingName = stagingName;
	}
	public String getNextProcessTime() {
		return nextProcessTime;
	}
	public void setNextProcessTime(String nextProcessTime) {
		this.nextProcessTime = nextProcessTime;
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
	public String getPortNumber() {
		return portNumber;
	}
	public void setPortNumber(String portNumber) {
		this.portNumber = portNumber;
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
	public String getProcessStartTime() {
		return processStartTime;
	}
	public void setProcessStartTime(String processStartTime) {
		this.processStartTime = processStartTime;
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
	public String getAcquisitionProcessFlag() {
		return acquisitionProcessFlag;
	}
	public void setAcquisitionProcessFlag(String acquisitionProcessFlag) {
		this.acquisitionProcessFlag = acquisitionProcessFlag;
	}
	public String getAcquisitionFlag() {
		return acquisitionFlag;
	}
	public void setAcquisitionFlag(String acquisitionFlag) {
		this.acquisitionFlag = acquisitionFlag;
	}
	public String getTemplateDescription() {
		return templateDescription;
	}
	public void setTemplateDescription(String templateDescription) {
		this.templateDescription = templateDescription;
	}
	public String getFilePattern() {
		return filePattern;
	}
	public void setFilePattern(String filePattern) {
		this.filePattern = filePattern;
	}
	public String getExcelTemplateId() {
		return excelTemplateId;
	}
	public void setExcelTemplateId(String excelTemplateId) {
		this.excelTemplateId = excelTemplateId;
	}
	public String getReadinessScriptsType() {
		return readinessScriptsType;
	}
	public void setReadinessScriptsType(String readinessScriptsType) {
		this.readinessScriptsType = readinessScriptsType;
	}
	public int getReadinessScriptsTypeAt() {
		return readinessScriptsTypeAt;
	}
	public void setReadinessScriptsTypeAt(int readinessScriptsTypeAt) {
		this.readinessScriptsTypeAt = readinessScriptsTypeAt;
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
	public String getPreactivityScript() {
		return preactivityScript;
	}
	public void setPreactivityScript(String preactivityScript) {
		this.preactivityScript = preactivityScript;
	}
	public int getTargetScriptTypeAt() {
		return targetScriptTypeAt;
	}
	public void setTargetScriptTypeAt(int targetScriptTypeAt) {
		this.targetScriptTypeAt = targetScriptTypeAt;
	}
	public String getTargetScriptType() {
		return targetScriptType;
	}
	public void setTargetScriptType(String targetScriptType) {
		this.targetScriptType = targetScriptType;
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
	public int getExtIterationCount() {
		return extIterationCount;
	}
	public void setExtIterationCount(int extIterationCount) {
		this.extIterationCount = extIterationCount;
	}
	public long getAuthId() {
		return authId;
	}
	public void setAuthId(long authId) {
		this.authId = authId;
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
	public String getNodeRequestTime() {
		return nodeRequestTime;
	}
	public void setNodeRequestTime(String nodeRequestTime) {
		this.nodeRequestTime = nodeRequestTime;
	}
	public String getNodeOverrideTime() {
		return nodeOverrideTime;
	}
	public void setNodeOverrideTime(String nodeOverrideTime) {
		this.nodeOverrideTime = nodeOverrideTime;
	}
	public String getMandatoryFlag() {
		return mandatoryFlag;
	}
	public void setMandatoryFlag(String mandatoryFlag) {
		this.mandatoryFlag = mandatoryFlag;
	}
	public String getAuthDay() {
		return authDay;
	}
	public void setAuthDay(String authDay) {
		this.authDay = authDay;
	}
	public String getNodeRequestDay() {
		return nodeRequestDay;
	}
	public void setNodeRequestDay(String nodeRequestDay) {
		this.nodeRequestDay = nodeRequestDay;
	}
	public String getNodeOverrideday() {
		return nodeOverrideday;
	}
	public void setNodeOverrideday(String nodeOverrideday) {
		this.nodeOverrideday = nodeOverrideday;
	}
	public String getProcessStartDay() {
		return processStartDay;
	}
	public void setProcessStartDay(String processStartDay) {
		this.processStartDay = processStartDay;
	}
	public String getProcessEndDay() {
		return processEndDay;
	}
	public void setProcessEndDay(String processEndDay) {
		this.processEndDay = processEndDay;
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
	public String getAutoAuthorizationDay() {
		return autoAuthorizationDay;
	}
	public void setAutoAuthorizationDay(String autoAuthorizationDay) {
		this.autoAuthorizationDay = autoAuthorizationDay;
	}
	
	
}