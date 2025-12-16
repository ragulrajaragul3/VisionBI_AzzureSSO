package com.vision.vb;

public class ADFProcessControlVb extends CommonVb {
	private String country = "";
	private String leBook = "";
	private String businessDate = "";
	private String businessDateInYerMonthDateFormat = "";
//	private int templateNameAt = 1076;
	private String templateName = "";
	private String feedStgName = "";
	private String filePattern = "";
	private String nextProcessTime = "";
	private int acquisitionProcessTypeAt = 1079;
	private String acquisitionProcessType = "";
	private int connectivityTypeAt = 1081;
	private String connectivityType = "";
	private String connectivityDetails = "";
	private String portNumber = "";
	private int databaseTypeAt = 1082;
	private String databaseType = "";
	private String databaseConnectivityDetails = "";
	private String serverFolderDetails = "";
	private int sourceScriptTypeAt = 1082;
	private String sourceScriptType = "";
	private String sourceServerScripts = "";
	private String targetServerScripts = "";
	private String acquisitionReadinessScripts = "";
	private int frequencyProcessAt = 1077;
	private String frequencyProcess = "";
	private String startTime = "";
	private String endTime = "";
	private String processSequence = "";
	private String accessPermision = "";
	private String acquisitionReadinessFlag = "";
	private String recordsFetchedCount = "";
	private int acquisitionStatusAt = 1084;
	private String acquisitionStatus = "";
	private int integrityScriptTypeAt = 1083;
	private String integrityScriptType = "";
	private String integrityScriptName = "";
	private String alert1Timeslot = "";
	private String alert1EmailIds = "";
	private String alert1MobileNo = "";
	private String alert2Timeslot = "";
	private String alert2EmailIds = "";
	private String alert2MobileNo = "";
	private String alert3Timeslot = "";
	private String alert3EmailIds = "";
	private String alert3MobileNo = "";
	private String adfSuccessfulEmailIds = "";
	private String adfFailedEmailIds = "";
	private String autoauthTime = "";
	private int acquProcesscontrolStatusNt = 1;
	private int acquProcesscontrolStatus = 0;
	private String feedDate = "";
	private String feedCategory = "";
	private String dateLastRun = "";
	private String debugMode = "N";
	private String ipAddress = "";
//	private String dbSchema = "";
	private String dbServiceName = "";
	private String serverIp = "";
	private String serverHostName = "";
	private String serverUser = "";
	private String serverPassword = "";
	private String postFix = "";
	private String preFix = "";
	private String hostName = "";
	private String userName = "";
	private String passWord = "";
//	private String dbLinnk = "";
	private String ftpHostName= "";
	private String ftpUserName= "";
	private String ftpPassword= "";
	private String ftpPrompt = "";
	private String ftpUploadDir= "";
	private String ftpDownloadDir = "";
	private String parentBuild = "";
	private String majorBuild = "";
	private String logPath = "";
	private String jdbcUrl = "";
	private String ftpFileExistingDir = "";
	
	private String dbFtpHostName= "";
	private String dbFtpUserName= "";
	private String dbFtpPassword= "";
	private String dbFtpUploadDir= "";
	private String dbFtpDownloadDir = "";
	private String adfDelimiter = "";

	private String adfSuccessfulEmailFlag = "N";
	private String adfFailedEmailFlag = "N";
	private String alert1EmailFlag = "N";
	private String alert2EmailFlag = "N";
	private String alert3EmailFlag = "N";
	
	private String appFtpHostName= "";
	private String appFtpUserName= "";
	private String appFtpPassword= "";
	private int readinessScriptTypeAt = 1083;
	private String readinessScriptType = "";
	private int targetScriptTypeAt = 1083;
	private String targetScriptType = "";
	private String templateDescription = "";
	private String excelTemplateId = "";
	private String program = "";
	private String defaultAcqProcessType = "";
	
	private String emailFrom = "";
	private String emailSubject = "";
	
	private int versionNo = 0;
	private String adfAdFilePath = "";
	private int preActivityScriptTypeAt = 1083;
	private String preActivityScriptType = "";
	private String preActivityScript = "";
	
	private String dbInstance = "";
	private String yearMonth = "";
	private String dataBaseName = "";
	private String dbIP = "";
	
	private int extractionCount = 0;
	//PREACTIVITY_SCRIPT_TYPE_AT, PREACTIVITY_SCRIPT_TYPE, PREACTIVITY_SCRIPTS
	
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
	public String getFeedStgName() {
		return feedStgName;
	}
	public void setFeedStgName(String feedStgName) {
		this.feedStgName = feedStgName;
	}
	public String getFilePattern() {
		return filePattern;
	}
	public void setFilePattern(String filePattern) {
		this.filePattern = filePattern;
	}
	public String getNextProcessTime() {
		return nextProcessTime;
	}
	public void setNextProcessTime(String nextProcessTime) {
		this.nextProcessTime = nextProcessTime;
	}
	public int getAcquisitionProcessTypeAt() {
		return acquisitionProcessTypeAt;
	}
	public void setAcquisitionProcessTypeAt(int acquisitionProcessTypeAt) {
		this.acquisitionProcessTypeAt = acquisitionProcessTypeAt;
	}
	public String getAcquisitionProcessType() {
		return acquisitionProcessType;
	}
	public void setAcquisitionProcessType(String acquisitionProcessType) {
		this.acquisitionProcessType = acquisitionProcessType;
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
	public String getDatabaseConnectivityDetails() {
		return databaseConnectivityDetails;
	}
	public void setDatabaseConnectivityDetails(String databaseConnectivityDetails) {
		this.databaseConnectivityDetails = databaseConnectivityDetails;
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
	public String getSourceServerScripts() {
		return sourceServerScripts;
	}
	public void setSourceServerScripts(String sourceServerScripts) {
		this.sourceServerScripts = sourceServerScripts;
	}
	public String getTargetServerScripts() {
		return targetServerScripts;
	}
	public void setTargetServerScripts(String targetServerScripts) {
		this.targetServerScripts = targetServerScripts;
	}
	public String getAcquisitionReadinessScripts() {
		return acquisitionReadinessScripts;
	}
	public void setAcquisitionReadinessScripts(String acquisitionReadinessScripts) {
		this.acquisitionReadinessScripts = acquisitionReadinessScripts;
	}
	public int getFrequencyProcessAt() {
		return frequencyProcessAt;
	}
	public void setFrequencyProcessAt(int frequencyProcessAt) {
		this.frequencyProcessAt = frequencyProcessAt;
	}
	public String getFrequencyProcess() {
		return frequencyProcess;
	}
	public void setFrequencyProcess(String frequencyProcess) {
		this.frequencyProcess = frequencyProcess;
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
	public String getProcessSequence() {
		return processSequence;
	}
	public void setProcessSequence(String processSequence) {
		this.processSequence = processSequence;
	}
	public String getAccessPermision() {
		return accessPermision;
	}
	public void setAccessPermision(String accessPermision) {
		this.accessPermision = accessPermision;
	}
	public String getAcquisitionReadinessFlag() {
		return acquisitionReadinessFlag;
	}
	public void setAcquisitionReadinessFlag(String acquisitionReadinessFlag) {
		this.acquisitionReadinessFlag = acquisitionReadinessFlag;
	}
	public String getRecordsFetchedCount() {
		return recordsFetchedCount;
	}
	public void setRecordsFetchedCount(String recordsFetchedCount) {
		this.recordsFetchedCount = recordsFetchedCount;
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
	public String getIntegrityScriptName() {
		return integrityScriptName;
	}
	public void setIntegrityScriptName(String integrityScriptName) {
		this.integrityScriptName = integrityScriptName;
	}
	public String getAlert1Timeslot() {
		return alert1Timeslot;
	}
	public void setAlert1Timeslot(String alert1Timeslot) {
		this.alert1Timeslot = alert1Timeslot;
	}
	public String getAlert1EmailIds() {
		return alert1EmailIds;
	}
	public void setAlert1EmailIds(String alert1EmailIds) {
		this.alert1EmailIds = alert1EmailIds;
	}
	public String getAlert1MobileNo() {
		return alert1MobileNo;
	}
	public void setAlert1MobileNo(String alert1MobileNo) {
		this.alert1MobileNo = alert1MobileNo;
	}
	public String getAlert2Timeslot() {
		return alert2Timeslot;
	}
	public void setAlert2Timeslot(String alert2Timeslot) {
		this.alert2Timeslot = alert2Timeslot;
	}
	public String getAlert2EmailIds() {
		return alert2EmailIds;
	}
	public void setAlert2EmailIds(String alert2EmailIds) {
		this.alert2EmailIds = alert2EmailIds;
	}
	public String getAlert2MobileNo() {
		return alert2MobileNo;
	}
	public void setAlert2MobileNo(String alert2MobileNo) {
		this.alert2MobileNo = alert2MobileNo;
	}
	public String getAlert3Timeslot() {
		return alert3Timeslot;
	}
	public void setAlert3Timeslot(String alert3Timeslot) {
		this.alert3Timeslot = alert3Timeslot;
	}
	public String getAlert3EmailIds() {
		return alert3EmailIds;
	}
	public void setAlert3EmailIds(String alert3EmailIds) {
		this.alert3EmailIds = alert3EmailIds;
	}
	public String getAlert3MobileNo() {
		return alert3MobileNo;
	}
	public void setAlert3MobileNo(String alert3MobileNo) {
		this.alert3MobileNo = alert3MobileNo;
	}
	public String getAdfSuccessfulEmailIds() {
		return adfSuccessfulEmailIds;
	}
	public void setAdfSuccessfulEmailIds(String adfSuccessfulEmailIds) {
		this.adfSuccessfulEmailIds = adfSuccessfulEmailIds;
	}
	public String getAdfFailedEmailIds() {
		return adfFailedEmailIds;
	}
	public void setAdfFailedEmailIds(String adfFailedEmailIds) {
		this.adfFailedEmailIds = adfFailedEmailIds;
	}
	public String getAutoauthTime() {
		return autoauthTime;
	}
	public void setAutoauthTime(String autoauthTime) {
		this.autoauthTime = autoauthTime;
	}
	public int getAcquProcesscontrolStatusNt() {
		return acquProcesscontrolStatusNt;
	}
	public void setAcquProcesscontrolStatusNt(int acquProcesscontrolStatusNt) {
		this.acquProcesscontrolStatusNt = acquProcesscontrolStatusNt;
	}
	public int getAcquProcesscontrolStatus() {
		return acquProcesscontrolStatus;
	}
	public void setAcquProcesscontrolStatus(int acquProcesscontrolStatus) {
		this.acquProcesscontrolStatus = acquProcesscontrolStatus;
	}
	public String getFeedDate() {
		return feedDate;
	}
	public void setFeedDate(String feedDate) {
		this.feedDate = feedDate;
	}
	public String getDateLastRun() {
		return dateLastRun;
	}
	public void setDateLastRun(String dateLastRun) {
		this.dateLastRun = dateLastRun;
	}
	public String getDebugMode() {
		return debugMode;
	}
	public void setDebugMode(String debugMode) {
		this.debugMode = debugMode;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	public String getHostName() {
		return hostName;
	}
	public void setHostName(String hostName) {
		this.hostName = hostName;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassWord() {
		return passWord;
	}
	public void setPassWord(String passWord) {
		this.passWord = passWord;
	}
/*	public String getDbLinnk() {
		return dbLinnk;
	}
	public void setDbLinnk(String dbLinnk) {
		this.dbLinnk = dbLinnk;
	}*/
	public String getBusinessDateInYerMonthDateFormat() {
		return businessDateInYerMonthDateFormat;
	}
	public void setBusinessDateInYerMonthDateFormat(
			String businessDateInYerMonthDateFormat) {
		this.businessDateInYerMonthDateFormat = businessDateInYerMonthDateFormat;
	}
	public String getFtpHostName() {
		return ftpHostName;
	}
	public void setFtpHostName(String ftpHostName) {
		this.ftpHostName = ftpHostName;
	}
	public String getFtpUserName() {
		return ftpUserName;
	}
	public void setFtpUserName(String ftpUserName) {
		this.ftpUserName = ftpUserName;
	}
	public String getFtpPassword() {
		return ftpPassword;
	}
	public void setFtpPassword(String ftpPassword) {
		this.ftpPassword = ftpPassword;
	}
	public String getFtpPrompt() {
		return ftpPrompt;
	}
	public void setFtpPrompt(String ftpPrompt) {
		this.ftpPrompt = ftpPrompt;
	}
	public String getFtpUploadDir() {
		return ftpUploadDir;
	}
	public void setFtpUploadDir(String ftpUploadDir) {
		this.ftpUploadDir = ftpUploadDir;
	}
	public String getFtpDownloadDir() {
		return ftpDownloadDir;
	}
	public void setFtpDownloadDir(String ftpDownloadDir) {
		this.ftpDownloadDir = ftpDownloadDir;
	}
	public String getFeedCategory() {
		return feedCategory;
	}
	public void setFeedCategory(String feedCategory) {
		this.feedCategory = feedCategory;
	}
	public String getParentBuild() {
		return parentBuild;
	}
	public void setParentBuild(String parentBuild) {
		this.parentBuild = parentBuild;
	}
	public String getMajorBuild() {
		return majorBuild;
	}
	public void setMajorBuild(String majorBuild) {
		this.majorBuild = majorBuild;
	}
	public String getLogPath() {
		return logPath;
	}
	public void setLogPath(String logPath) {
		this.logPath = logPath;
	}
	public String getJdbcUrl() {
		return jdbcUrl;
	}
	public void setJdbcUrl(String jdbcUrl) {
		this.jdbcUrl = jdbcUrl;
	}
	public String getFtpFileExistingDir() {
		return ftpFileExistingDir;
	}
	public void setFtpFileExistingDir(String ftpFileExistingDir) {
		this.ftpFileExistingDir = ftpFileExistingDir;
	}
	public String getDbFtpHostName() {
		return dbFtpHostName;
	}
	public void setDbFtpHostName(String dbFtpHostName) {
		this.dbFtpHostName = dbFtpHostName;
	}
	public String getDbFtpUserName() {
		return dbFtpUserName;
	}
	public void setDbFtpUserName(String dbFtpUserName) {
		this.dbFtpUserName = dbFtpUserName;
	}
	public String getDbFtpPassword() {
		return dbFtpPassword;
	}
	public void setDbFtpPassword(String dbFtpPassword) {
		this.dbFtpPassword = dbFtpPassword;
	}
	public String getDbFtpUploadDir() {
		return dbFtpUploadDir;
	}
	public void setDbFtpUploadDir(String dbFtpUploadDir) {
		this.dbFtpUploadDir = dbFtpUploadDir;
	}
	public String getDbFtpDownloadDir() {
		return dbFtpDownloadDir;
	}
	public void setDbFtpDownloadDir(String dbFtpDownloadDir) {
		this.dbFtpDownloadDir = dbFtpDownloadDir;
	}
	public String getAdfDelimiter() {
		return adfDelimiter;
	}
	public void setAdfDelimiter(String adfDelimiter) {
		this.adfDelimiter = adfDelimiter;
	}
/*	public String getDbSchema() {
		return dbSchema;
	}
	public void setDbSchema(String dbSchema) {
		this.dbSchema = dbSchema;
	}*/
	public String getDbServiceName() {
		return dbServiceName;
	}
	public void setDbServiceName(String dbServiceName) {
		this.dbServiceName = dbServiceName;
	}
	public String getServerIp() {
		return serverIp;
	}
	public void setServerIp(String serverIp) {
		this.serverIp = serverIp;
	}
	public String getServerHostName() {
		return serverHostName;
	}
	public void setServerHostName(String serverHostName) {
		this.serverHostName = serverHostName;
	}
	public String getServerUser() {
		return serverUser;
	}
	public void setServerUser(String serverUser) {
		this.serverUser = serverUser;
	}
	public String getServerPassword() {
		return serverPassword;
	}
	public void setServerPassword(String serverPassword) {
		this.serverPassword = serverPassword;
	}
	public String getAdfSuccessfulEmailFlag() {
		return adfSuccessfulEmailFlag;
	}
	public void setAdfSuccessfulEmailFlag(String adfSuccessfulEmailFlag) {
		this.adfSuccessfulEmailFlag = adfSuccessfulEmailFlag;
	}
	public String getAdfFailedEmailFlag() {
		return adfFailedEmailFlag;
	}
	public void setAdfFailedEmailFlag(String adfFailedEmailFlag) {
		this.adfFailedEmailFlag = adfFailedEmailFlag;
	}
	public String getAlert1EmailFlag() {
		return alert1EmailFlag;
	}
	public void setAlert1EmailFlag(String alert1EmailFlag) {
		this.alert1EmailFlag = alert1EmailFlag;
	}
	public String getAlert2EmailFlag() {
		return alert2EmailFlag;
	}
	public void setAlert2EmailFlag(String alert2EmailFlag) {
		this.alert2EmailFlag = alert2EmailFlag;
	}
	public String getAlert3EmailFlag() {
		return alert3EmailFlag;
	}
	public void setAlert3EmailFlag(String alert3EmailFlag) {
		this.alert3EmailFlag = alert3EmailFlag;
	}
	public String getAppFtpHostName() {
		return appFtpHostName;
	}
	public void setAppFtpHostName(String appFtpHostName) {
		this.appFtpHostName = appFtpHostName;
	}
	public String getAppFtpUserName() {
		return appFtpUserName;
	}
	public void setAppFtpUserName(String appFtpUserName) {
		this.appFtpUserName = appFtpUserName;
	}
	public String getAppFtpPassword() {
		return appFtpPassword;
	}
	public void setAppFtpPassword(String appFtpPassword) {
		this.appFtpPassword = appFtpPassword;
	}
	public int getReadinessScriptTypeAt() {
		return readinessScriptTypeAt;
	}
	public void setReadinessScriptTypeAt(int readinessScriptTypeAt) {
		this.readinessScriptTypeAt = readinessScriptTypeAt;
	}
	public String getReadinessScriptType() {
		return readinessScriptType;
	}
	public void setReadinessScriptType(String readinessScriptType) {
		this.readinessScriptType = readinessScriptType;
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
	public String getTemplateDescription() {
		return templateDescription;
	}
	public void setTemplateDescription(String templateDescription) {
		this.templateDescription = templateDescription;
	}
	public String getExcelTemplateId() {
		return excelTemplateId;
	}
	public void setExcelTemplateId(String excelTemplateId) {
		this.excelTemplateId = excelTemplateId;
	}
	public String getProgram() {
		return program;
	}
	public void setProgram(String program) {
		this.program = program;
	}
	public String getDefaultAcqProcessType() {
		return defaultAcqProcessType;
	}
	public void setDefaultAcqProcessType(String defaultAcqProcessType) {
		this.defaultAcqProcessType = defaultAcqProcessType;
	}
	public String getEmailFrom() {
		return emailFrom;
	}
	public void setEmailFrom(String emailFrom) {
		this.emailFrom = emailFrom;
	}
	public String getEmailSubject() {
		return emailSubject;
	}
	public void setEmailSubject(String emailSubject) {
		this.emailSubject = emailSubject;
	}
	public int getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(int versionNo) {
		this.versionNo = versionNo;
	}
	public String getAdfAdFilePath() {
		return adfAdFilePath;
	}
	public void setAdfAdFilePath(String adfAdFilePath) {
		this.adfAdFilePath = adfAdFilePath;
	}
	public int getPreActivityScriptTypeAt() {
		return preActivityScriptTypeAt;
	}
	public void setPreActivityScriptTypeAt(int preActivityScriptTypeAt) {
		this.preActivityScriptTypeAt = preActivityScriptTypeAt;
	}
	public String getPreActivityScriptType() {
		return preActivityScriptType;
	}
	public void setPreActivityScriptType(String preActivityScriptType) {
		this.preActivityScriptType = preActivityScriptType;
	}
	public String getPreActivityScript() {
		return preActivityScript;
	}
	public void setPreActivityScript(String preActivityScript) {
		this.preActivityScript = preActivityScript;
	}
	public int getExtractionCount() {
		return extractionCount;
	}
	public void setExtractionCount(int extractionCount) {
		this.extractionCount = extractionCount;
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
	public String getPostFix() {
		return postFix;
	}
	public void setPostFix(String postFix) {
		this.postFix = postFix;
	}
	public String getPreFix() {
		return preFix;
	}
	public void setPreFix(String preFix) {
		this.preFix = preFix;
	}
	public String getDbInstance() {
		return dbInstance;
	}
	public void setDbInstance(String dbInstance) {
		this.dbInstance = dbInstance;
	}
	public String getYearMonth() {
		return yearMonth;
	}
	public void setYearMonth(String yearMonth) {
		this.yearMonth = yearMonth;
	}
	public String getDataBaseName() {
		return dataBaseName;
	}
	public void setDataBaseName(String dataBaseName) {
		this.dataBaseName = dataBaseName;
	}
	public String getDbIP() {
		return dbIP;
	}
	public void setDbIP(String dbIP) {
		this.dbIP = dbIP;
	}

}
