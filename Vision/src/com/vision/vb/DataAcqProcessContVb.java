package com.vision.vb;

public class DataAcqProcessContVb extends CommonVb {
	private String country= "";
	private String lebook= "";
	private String businessdate= "";
	private int templatenameat= 1076;
	private String templatename= "";
	//private String feedstgname= "";
	private String nextprocesstime= "";
	private int acquisitionprocesstypeat= 1079;
	private String acquisitionprocesstype= "";
	private int connectivitytypeat= 1081;
	private String connectivitytype= "";
	private String connectivitydetails= "";
	/*private int portnumber=0;*/
	private int databasetypeat= 1082;
	private String databasetype= "";
	private String databaseconnectivitydetails= "";
	private String serverfolderdetails= "";
	private int sourcescripttypeat= 1083;
	private String sourcescripttype= "";
	private String sourceserverscripts= "";
	private String targetserverscripts= "";
	private String acquisitionreadinessscripts= "";
	private int frequencyprocessat= 1077;
	private String frequencyprocess= "";
	private String starttime= "";
	private String endtime= "";
	private int processsequence= 0;
	private String accesspermision= "N";
	private String acquisitionreadinessflag= "N";
	private int recordsfetchedcount= 0;
	private int acquisitionstatusat= 1084;
	private String acquisitionstatus = "";
	private String integrityscriptname= "";
	private String alert1timeslot= "";
	private String alert1emailids= "";
	private String alert1mobileno= "";
	private String alert2timeslot= "";
	private String alert2emailids= "";
	private String alert2mobileno= "";
	private String alert3timeslot= "";
	private String alert3emailids= "";
	private String alert3mobileno= "";
	private String adfsuccessfulemailids= "";
	private String adffailedemailids= "";
	private String autoauthtime= "";
	private int acquprocontstatus= -1;
	private int acquprocontstatusnt= 1;
	private int targetScriptTypeAt= 1083;
	private String targetScriptType = "";
	private int readinessScriptsTypeAt= 1083;
	private String readinessScriptsType = "";
	private String eodInitiatedFlag = "";
	//private String templateDescription = "";
	private String excelTemplateId = "";
	private String filePattern="";
	private int preactivityScriptTypeAt= 1083;
	private String preactivityScriptType="";
	private String preactivityScript= "";
	private String mandatoryFlag= "";
	private int mandatoryFlagAt= 1201;
	private long authId;
	private String authTime= "";
	private String nodeRequest= "";
	private String nodeOverride= "";
	private String nodeRequestTime= "";
	private String nodeOverrideTime= "";
	private int extIterationCount=0;
	private int intergrityScriptsTypeAt= 1083;
	private String intergrityScriptsType = "";
	private String dateLastExtraction= "";
	private String excelFilePattern= "";
	private String debugMode= "N";
	private String alert1SendFlag= "N";
	private String alert2SendFlag= "N";
	private String alert3SendFlag= "N";
	private String adfSuccessfulEmailFlag= "N";
	private String adfFailedEmailFalg = "N";
	private String adfStartDay = "";
	private String adfEndDay = "";
	private String adfNextDay = "";
	
	private String adfNumber = "";
	private String subAdfNumber = "";
	
	
	public String getAdfStartDay() {
		return adfStartDay;
	}
	public void setAdfStartDay(String adfStartDay) {
		this.adfStartDay = adfStartDay;
	}
	public String getAdfEndDay() {
		return adfEndDay;
	}
	public void setAdfEndDay(String adfEndDay) {
		this.adfEndDay = adfEndDay;
	}
	public String getDateLastExtraction() {
		return dateLastExtraction;
	}
	public void setDateLastExtraction(String dateLastExtraction) {
		this.dateLastExtraction = dateLastExtraction;
	}
	public String getExcelFilePattern() {
		return excelFilePattern;
	}
	public void setExcelFilePattern(String excelFilePattern) {
		this.excelFilePattern = excelFilePattern;
	}
	public String getDebugMode() {
		return debugMode;
	}
	public void setDebugMode(String debugMode) {
		this.debugMode = debugMode;
	}
	public String getAlert1SendFlag() {
		return alert1SendFlag;
	}
	public void setAlert1SendFlag(String alert1SendFlag) {
		this.alert1SendFlag = alert1SendFlag;
	}
	public String getAlert2SendFlag() {
		return alert2SendFlag;
	}
	public void setAlert2SendFlag(String alert2SendFlag) {
		this.alert2SendFlag = alert2SendFlag;
	}
	public String getAlert3SendFlag() {
		return alert3SendFlag;
	}
	public void setAlert3SendFlag(String alert3SendFlag) {
		this.alert3SendFlag = alert3SendFlag;
	}
	public String getAdfSuccessfulEmailFlag() {
		return adfSuccessfulEmailFlag;
	}
	public void setAdfSuccessfulEmailFlag(String adfSuccessfulEmailFlag) {
		this.adfSuccessfulEmailFlag = adfSuccessfulEmailFlag;
	}
	public String getAdfFailedEmailFalg() {
		return adfFailedEmailFalg;
	}
	public void setAdfFailedEmailFalg(String adfFailedEmailFalg) {
		this.adfFailedEmailFalg = adfFailedEmailFalg;
	}
	public int getIntergrityScriptsTypeAt() {
		return intergrityScriptsTypeAt;
	}
	public void setIntergrityScriptsTypeAt(int intergrityScriptsTypeAt) {
		this.intergrityScriptsTypeAt = intergrityScriptsTypeAt;
	}
	public String getIntergrityScriptsType() {
		return intergrityScriptsType;
	}
	public void setIntergrityScriptsType(String intergrityScriptsType) {
		this.intergrityScriptsType = intergrityScriptsType;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLebook() {
		return lebook;
	}
	public void setLebook(String lebook) {
		this.lebook = lebook;
	}
	public String getBusinessdate() {
		return businessdate;
	}
	public void setBusinessdate(String businessdate) {
		this.businessdate = businessdate;
	}
	public int getTemplatenameat() {
		return templatenameat;
	}
	public void setTemplatenameat(int templatenameat) {
		this.templatenameat = templatenameat;
	}
	public String getTemplatename() {
		return templatename;
	}
	public void setTemplatename(String templatename) {
		this.templatename = templatename;
	}
	/*public String getFeedstgname() {
		return feedstgname;
	}
	public void setFeedstgname(String feedstgname) {
		this.feedstgname = feedstgname;
	}*/
	public String getNextprocesstime() {
		return nextprocesstime;
	}
	public void setNextprocesstime(String nextprocesstime) {
		this.nextprocesstime = nextprocesstime;
	}
	public int getAcquisitionprocesstypeat() {
		return acquisitionprocesstypeat;
	}
	public void setAcquisitionprocesstypeat(int acquisitionprocesstypeat) {
		this.acquisitionprocesstypeat = acquisitionprocesstypeat;
	}
	public String getAcquisitionprocesstype() {
		return acquisitionprocesstype;
	}
	public void setAcquisitionprocesstype(String acquisitionprocesstype) {
		this.acquisitionprocesstype = acquisitionprocesstype;
	}
	public int getConnectivitytypeat() {
		return connectivitytypeat;
	}
	public void setConnectivitytypeat(int connectivitytypeat) {
		this.connectivitytypeat = connectivitytypeat;
	}
	public String getConnectivitytype() {
		return connectivitytype;
	}
	public void setConnectivitytype(String connectivitytype) {
		this.connectivitytype = connectivitytype;
	}
	public String getConnectivitydetails() {
		return connectivitydetails;
	}
	public void setConnectivitydetails(String connectivitydetails) {
		this.connectivitydetails = connectivitydetails;
	}
	
	/*public int getPortnumber() {
		return portnumber;
	}
	public void setPortnumber(int portnumber) {
		this.portnumber = portnumber;
	}*/
	public int getDatabasetypeat() {
		return databasetypeat;
	}
	public void setDatabasetypeat(int databasetypeat) {
		this.databasetypeat = databasetypeat;
	}
	public String getDatabasetype() {
		return databasetype;
	}
	public void setDatabasetype(String databasetype) {
		this.databasetype = databasetype;
	}
	public String getDatabaseconnectivitydetails() {
		return databaseconnectivitydetails;
	}
	public void setDatabaseconnectivitydetails(String databaseconnectivitydetails) {
		this.databaseconnectivitydetails = databaseconnectivitydetails;
	}
	public String getServerfolderdetails() {
		return serverfolderdetails;
	}
	public void setServerfolderdetails(String serverfolderdetails) {
		this.serverfolderdetails = serverfolderdetails;
	}
	public int getSourcescripttypeat() {
		return sourcescripttypeat;
	}
	public void setSourcescripttypeat(int sourcescripttypeat) {
		this.sourcescripttypeat = sourcescripttypeat;
	}
	public String getSourcescripttype() {
		return sourcescripttype;
	}
	public void setSourcescripttype(String sourcescripttype) {
		this.sourcescripttype = sourcescripttype;
	}
	public String getSourceserverscripts() {
		return sourceserverscripts;
	}
	public void setSourceserverscripts(String sourceserverscripts) {
		this.sourceserverscripts = sourceserverscripts;
	}
	public String getTargetserverscripts() {
		return targetserverscripts;
	}
	public void setTargetserverscripts(String targetserverscripts) {
		this.targetserverscripts = targetserverscripts;
	}
	public String getAcquisitionreadinessscripts() {
		return acquisitionreadinessscripts;
	}
	public void setAcquisitionreadinessscripts(String acquisitionreadinessscripts) {
		this.acquisitionreadinessscripts = acquisitionreadinessscripts;
	}
	public int getFrequencyprocessat() {
		return frequencyprocessat;
	}
	public void setFrequencyprocessat(int frequencyprocessat) {
		this.frequencyprocessat = frequencyprocessat;
	}
	public String getFrequencyprocess() {
		return frequencyprocess;
	}
	public void setFrequencyprocess(String frequencyprocess) {
		this.frequencyprocess = frequencyprocess;
	}
	public String getStarttime() {
		return starttime;
	}
	public void setStarttime(String starttime) {
		this.starttime = starttime;
	}
	public String getEndtime() {
		return endtime;
	}
	public void setEndtime(String endtime) {
		this.endtime = endtime;
	}
	public int getProcesssequence() {
		return processsequence;
	}
	public void setProcesssequence(int processsequence) {
		this.processsequence = processsequence;
	}
	public String getAccesspermision() {
		return accesspermision;
	}
	public void setAccesspermision(String accesspermision) {
		this.accesspermision = accesspermision;
	}
	public String getAcquisitionreadinessflag() {
		return acquisitionreadinessflag;
	}
	public void setAcquisitionreadinessflag(String acquisitionreadinessflag) {
		this.acquisitionreadinessflag = acquisitionreadinessflag;
	}
	public int getRecordsfetchedcount() {
		return recordsfetchedcount;
	}
	public void setRecordsfetchedcount(int recordsfetchedcount) {
		this.recordsfetchedcount = recordsfetchedcount;
	}
	public int getAcquisitionstatusat() {
		return acquisitionstatusat;
	}
	public void setAcquisitionstatusat(int acquisitionstatusat) {
		this.acquisitionstatusat = acquisitionstatusat;
	}
	public String getAcquisitionstatus() {
		return acquisitionstatus;
	}
	public void setAcquisitionstatus(String acquisitionstatus) {
		this.acquisitionstatus = acquisitionstatus;
	}
	public String getIntegrityscriptname() {
		return integrityscriptname;
	}
	public void setIntegrityscriptname(String integrityscriptname) {
		this.integrityscriptname = integrityscriptname;
	}
	public String getAlert1timeslot() {
		return alert1timeslot;
	}
	public void setAlert1timeslot(String alert1timeslot) {
		this.alert1timeslot = alert1timeslot;
	}
	public String getAlert1emailids() {
		return alert1emailids;
	}
	public void setAlert1emailids(String alert1emailids) {
		this.alert1emailids = alert1emailids;
	}
	public String getAlert1mobileno() {
		return alert1mobileno;
	}
	public void setAlert1mobileno(String alert1mobileno) {
		this.alert1mobileno = alert1mobileno;
	}
	public String getAlert2timeslot() {
		return alert2timeslot;
	}
	public void setAlert2timeslot(String alert2timeslot) {
		this.alert2timeslot = alert2timeslot;
	}
	public String getAlert2emailids() {
		return alert2emailids;
	}
	public void setAlert2emailids(String alert2emailids) {
		this.alert2emailids = alert2emailids;
	}
	public String getAlert2mobileno() {
		return alert2mobileno;
	}
	public void setAlert2mobileno(String alert2mobileno) {
		this.alert2mobileno = alert2mobileno;
	}
	public String getAlert3timeslot() {
		return alert3timeslot;
	}
	public void setAlert3timeslot(String alert3timeslot) {
		this.alert3timeslot = alert3timeslot;
	}
	public String getAlert3emailids() {
		return alert3emailids;
	}
	public void setAlert3emailids(String alert3emailids) {
		this.alert3emailids = alert3emailids;
	}
	public String getAlert3mobileno() {
		return alert3mobileno;
	}
	public void setAlert3mobileno(String alert3mobileno) {
		this.alert3mobileno = alert3mobileno;
	}
	public String getAdfsuccessfulemailids() {
		return adfsuccessfulemailids;
	}
	public void setAdfsuccessfulemailids(String adfsuccessfulemailids) {
		this.adfsuccessfulemailids = adfsuccessfulemailids;
	}
	public String getAdffailedemailids() {
		return adffailedemailids;
	}
	public void setAdffailedemailids(String adffailedemailids) {
		this.adffailedemailids = adffailedemailids;
	}
	public String getAutoauthtime() {
		return autoauthtime;
	}
	public void setAutoauthtime(String autoauthtime) {
		this.autoauthtime = autoauthtime;
	}
	public int getAcquprocontstatus() {
		return acquprocontstatus;
	}
	public void setAcquprocontstatus(int acquprocontstatus) {
		this.acquprocontstatus = acquprocontstatus;
	}
	public int getAcquprocontstatusnt() {
		return acquprocontstatusnt;
	}
	public void setAcquprocontstatusnt(int acquprocontstatusnt) {
		this.acquprocontstatusnt = acquprocontstatusnt;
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
	public String getEodInitiatedFlag() {
		return eodInitiatedFlag;
	}
	public void setEodInitiatedFlag(String eodInitiatedFlag) {
		this.eodInitiatedFlag = eodInitiatedFlag;
	}
	/*public String getTemplateDescription() {
		return templateDescription;
	}
	public void setTemplateDescription(String templateDescription) {
		this.templateDescription = templateDescription;
	}*/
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
	public int getExtIterationCount() {
		return extIterationCount;
	}
	public void setExtIterationCount(int extIterationCount) {
		this.extIterationCount = extIterationCount;
	}
	public String getAdfNextDay() {
		return adfNextDay;
	}
	public void setAdfNextDay(String adfNextDay) {
		this.adfNextDay = adfNextDay;
	}
	public String getAdfNumber() {
		return adfNumber;
	}
	public void setAdfNumber(String adfNumber) {
		this.adfNumber = adfNumber;
	}
	public String getSubAdfNumber() {
		return subAdfNumber;
	}
	public void setSubAdfNumber(String subAdfNumber) {
		this.subAdfNumber = subAdfNumber;
	}
	public int getMandatoryFlagAt() {
		return mandatoryFlagAt;
	}
	public void setMandatoryFlagAt(int mandatoryFlagAt) {
		this.mandatoryFlagAt = mandatoryFlagAt;
	}
	
}
