package com.vision.vb;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

public class VcReportGenerationVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	
	private String reportId = "";
	private String reportDescription = "";
	private int visionId = 0;
	private String subReportId = "";
	private String sqlQuery = "";
	private String conditionalFormatting = "";
	private int reportTypeAt =713;
    private String reportType="";
    private int pageId=1;
    private String reportContext ="";
    private int vrdReportStatusNt=1;
    private int vrdReportStatus=0;
    private String queryId ="";
    private String condId ="";
    private String queryXml ="" ;
    private String conditionalXml ="" ;
    private String columnList = "";
    private String tabId ="";
    private String colId ="";
    private String catalogId ="" ;
    private String attributeType ="";
    private String columnNameStyle ="";
    private String colDisplay ="";
    private String groupBy ="N";
    private String condition ="";
    private String tableAlias ="";
    private String aliasName ="";
    private String sortList = "";
    private String columnName="";
    private String tableName ="";
    private String frmTableId ="";
    private String toTableId ="";
    private int joinTypeNt =41;
    private int joinType =1;
    private String joinString ="";
    private String filterCondition ="";
    private String rowSpanColumnList = "";
	private String subTotalList = "";
	private String sessionId = "";
	private String dataToDisplay="";
	private String styleForData =""; //vc_list_vb
	private String subHeaderList = "";
	private String subTitleList = "";
	private String maskingBy ="N";
	
	private int promptPageId =0; //VC_PRompt_design;
	private String  promptPageTitle =""; //VC_PRompt_design;
	private String  promptXmlContent =""; //VC_PRompt_design;
	private String promptPageSort =""; //VC_PRompt_design;
	private int vrdPromptStatusNt =1; //VC_PRompt_design;
	private int vrdPromptStatus =0; //VC_PRompt_design; 
	private boolean scalingFactor=false;
	private boolean autoSubmit=false;
	
	private String pageNo = "";
	private String usedCol;
    private String displayCol;
    private String hashTag;
    private String hashTagVal;
    
    private String pageTitle="";
    private String headerXmlContent="";
    private String footerXmlContent="";
    private String reportXmlContent;
    private int pageSort =1;
    
    private String vrdQueryXml = "";
    private String vrdConditionalXml = "";
	private String reportTitle = "";
    
	private String lookupDataLoading = "";
	private String stgQuery1 = "";
	private String stgQuery2 = "";
	private String stgQuery3 = "";
	private String postQuery = "";	
	
	private String subTotalXml = "";
	private String proDimensions = "";
	private String proMeasures = "";
	private String proSortOrder = "";
	private String proTableColumns = "";
	private String subTotalLevelCount = "";
	private boolean isSubTotalAvailable = false;
	private String columnsMetadataXML = "";
	
	private String chartType = "";
	private String chartXML = "";
	private String singletonXML = "";
	private String swfFileName = "";
	
	private String gridLevel = "";
	private String requestType = "";
	
	private String scalingFactorValue = "";
	
	private boolean isDebugEnabled = true;
	
	// for SelfbI Mail Schedule report
	private String scheduleType = "";
	private String scheduleStartDate = "";
	private String scheduleEndDate = "";
	private String formatType = "E";
	private String emailTo = "";
	private String emailCc = "";
	private String scheduleStatus = "";
	private String emailStatus = "";
	private int rsScheduleStatusNt = 4504;
	private int rsScheduleStatus = -1;
	private String emailFrom = "";
	private String nextScheduleDate = "";
	private String scheduleSequenceNo = "1";
	private String burstId = "";
	private String oldFlag ="N";
	private String newFlag ="N";
	private String blankReportFlag = "N";
	private int burstSequenceNo = 0;
	private int burstFlagCount = 0;
	private long userId = 0;
	private String promptHashVar ="";
	private String burstFlag = "";
	private int errorCount = 0;
	private String promptValue1 = "";
	private String promptValue2 = "";
	private String promptValue3 = "";
	private String promptValue4 = "";
	private String promptValue5 = "";
	private String promptValue6 = "";
	private String promptValue1Desc = "";
	private String promptValue2Desc = "";
	private String promptValue3Desc = "";
	private String promptValue4Desc = "";
	private String promptValue5Desc = "";
	private String promptValue6Desc = "";
	private String scallingFactor = "";
	private String scheduleOption = "";
	private String ftpVarName ="";
	private int sourceScriptTypeAt = 1083;
	private String ScriptType =""; 
	private String exportAs = "";
	private String scheduleControl1 = "";
	private String scheduleControl2 = "";
	private String emailSubject = "";
	private String emailBody = "";
	private String emailHeader = "";
	private String emailFooter = "";
	private String intervalDuration = "";
	private String daysOfWeek = "";
	private String monthOfYear = "";
	private String monthEnd = "";
	private int emailTypeAT = 454;
	private String emailType = "";
	private int scheduleFrequencyAT = 2040;
	private String scheduleFrequency = "";
	private String emailBcc = "";
	private String emailFcc = "";
	private Boolean borderEnable=false;
	private String titleColor;
	
	 private int rssFrequencyAt	= 2040; 
	 private String rssFrequency	= ""; 
	 private String attachXlFlag	= "N"; 
	 private String attachHtmlFlag = "N"; 
	 private String attachPdfFlag	 = "N"; 
	 private String emailFileFlag	= ""; 
	 private String ftpFileFlag	= ""; 
	 private String ftpConnectivityDetails = "";
	 private int xlExportTypeAt = 4505; 
	 private String xlExportType	= ""; 
	 private String schBlankReportFlag = "";
	 private String intervalXDays = "";
	 private String intervalXHours = "";
	 private String intervalXMins = "";
	 private String dayOfMonth = "";
	 private String dbConnectivityDetails = "";
	 private int readinessScriptsTypeAt = 1083;
	 private String readinessScriptsType = "";
	 private String readinessScripts = "";
	 private int schIterationMins = 0;
	 private int schMaxIterationCounts = 0;
	 private int rssNextSchTypeAt = 2037;
	 private String rssNextSchType ="NEAREST";
	 private String prevScheduleDate = "";
	 private int burstScriptsTypeAt = 1083;
	 private String burstScriptsType = "";
	 private String burstScripts = "";
	 private String attachFileName = "";
	 private int priority = 5;
	 private String timeZoneCountryCode = "";
	 private int scheduleGroupAt = 2034;
	 private String scheduleGroup = "";
	 private int scheduleSubGroupAt = 2035;
	 private String scheduleSubGroup = "";
	 private String userName="";
	 private String rssFrequencyDesc = "";
	 private int statusNt = 0;
	 private int status = -1;
	 private int connectivityTypeAt = 1081;
	 private String connectivityType = "";
	 private String connectivityDetails = "";
 	 private int databaseTypeAt = 1082;
	 private String databaseType = "";
	 private String databaseConnectivityDetails = "";
	 private int emailStatusNT = 63;
	 private String emailToStatus= "";
	 private String emailCcStatus= "";
	 private String emailBccStatus= "";
	 private String emailFccStatus= "";
	 private Map<Integer,String> StyleContainer = new HashMap<Integer,String>();
	 private String processId = "";
	 private String versionNo = "";
	 private String processStartDate = "";
	 private String processEndDate = "";
	 private String processStatus = "";
	 private String nextProcessTime= "";	
	private String intervalStartTime= "";
	private String intervalEndTime= "";
	
	private String queryDescription = "";
	private String databaseConnectivityDetails1 = "";
	private String hashVariableScript = "";
	private int queryTypeAt = 4507;
	private String queryType = "";
	private String databaseConnectivityDetails2 = "";
	private String databaseConnectivityDetails3 = "";
	private int vcqStatusNt = 1;
	private int vcqStatus = -1;
	
	public String getHashVariableScript() {
		return hashVariableScript;
	}
	public void setHashVariableScript(String hashVariableScript) {
		this.hashVariableScript = hashVariableScript;
	}
	public int getQueryTypeAt() {
		return queryTypeAt;
	}
	public void setQueryTypeAt(int queryTypeAt) {
		this.queryTypeAt = queryTypeAt;
	}
	public String getQueryType() {
		return queryType;
	}
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}
	public String getQueryDescription() {
		return queryDescription;
	}
	public void setQueryDescription(String queryDescription) {
		this.queryDescription = queryDescription;
	}
	public String getDatabaseConnectivityDetails1() {
		return databaseConnectivityDetails1;
	}
	public void setDatabaseConnectivityDetails1(String databaseConnectivityDetails1) {
		this.databaseConnectivityDetails1 = databaseConnectivityDetails1;
	}
	public String getDatabaseConnectivityDetails2() {
		return databaseConnectivityDetails2;
	}
	public void setDatabaseConnectivityDetails2(String databaseConnectivityDetails2) {
		this.databaseConnectivityDetails2 = databaseConnectivityDetails2;
	}
	public String getDatabaseConnectivityDetails3() {
		return databaseConnectivityDetails3;
	}
	public void setDatabaseConnectivityDetails3(String databaseConnectivityDetails3) {
		this.databaseConnectivityDetails3 = databaseConnectivityDetails3;
	}
	public int getVcqStatusNt() {
		return vcqStatusNt;
	}
	public void setVcqStatusNt(int vcqStatusNt) {
		this.vcqStatusNt = vcqStatusNt;
	}
	public int getVcqStatus() {
		return vcqStatus;
	}
	public void setVcqStatus(int vcqStatus) {
		this.vcqStatus = vcqStatus;
	}
	

	public int getStatusNt() {
		return statusNt;
	}
	public void setStatusNt(int statusNt) {
		this.statusNt = statusNt;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public String getRssFrequencyDesc() {
		return rssFrequencyDesc;
	}
	public void setRssFrequencyDesc(String rssFrequencyDesc) {
		this.rssFrequencyDesc = rssFrequencyDesc;
	}
	private String grandProMeasure = "";
	 private String grandProDimension = "";
	 private boolean isGrandTotalAvailable = false;
	 
	 public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public int getScheduleGroupAt() {
		return scheduleGroupAt;
	}
	public void setScheduleGroupAt(int scheduleGroupAt) {
		this.scheduleGroupAt = scheduleGroupAt;
	}
	public String getScheduleGroup() {
		return scheduleGroup;
	}
	public void setScheduleGroup(String scheduleGroup) {
		this.scheduleGroup = scheduleGroup;
	}
	public int getScheduleSubGroupAt() {
		return scheduleSubGroupAt;
	}
	public void setScheduleSubGroupAt(int scheduleSubGroupAt) {
		this.scheduleSubGroupAt = scheduleSubGroupAt;
	}
	public String getScheduleSubGroup() {
		return scheduleSubGroup;
	}
	public void setScheduleSubGroup(String scheduleSubGroup) {
		this.scheduleSubGroup = scheduleSubGroup;
	}
	public String getTimeZoneCountryCode() {
		return timeZoneCountryCode;
	}
	public void setTimeZoneCountryCode(String timeZoneCountryCode) {
		this.timeZoneCountryCode = timeZoneCountryCode;
	}
	public int getReadinessScriptsTypeAt() {
		return readinessScriptsTypeAt;
	}
	public void setReadinessScriptsTypeAt(int readinessScriptsTypeAt) {
		this.readinessScriptsTypeAt = readinessScriptsTypeAt;
	}
	public int getSchIterationMins() {
		return schIterationMins;
	}
	public void setSchIterationMins(int schIterationMins) {
		this.schIterationMins = schIterationMins;
	}
	public int getSchMaxIterationCounts() {
		return schMaxIterationCounts;
	}
	public void setSchMaxIterationCounts(int schMaxIterationCounts) {
		this.schMaxIterationCounts = schMaxIterationCounts;
	}
	public int getRssNextSchTypeAt() {
		return rssNextSchTypeAt;
	}
	public void setRssNextSchTypeAt(int rssNextSchTypeAt) {
		this.rssNextSchTypeAt = rssNextSchTypeAt;
	}
	public int getBurstScriptsTypeAt() {
		return burstScriptsTypeAt;
	}
	public void setBurstScriptsTypeAt(int burstScriptsTypeAt) {
		this.burstScriptsTypeAt = burstScriptsTypeAt;
	}
	 public int getPriority() {
		return priority;
	}
	public void setPriority(int priority) {
		this.priority = priority;
	}
	public String getAttachFileName() {
		return attachFileName;
	}
	public void setAttachFileName(String attachFileName) {
		this.attachFileName = attachFileName;
	}
	private String dateLastUpdated = "";
	 public String getDateLastUpdated() {
		return dateLastUpdated;
	}
	public void setDateLastUpdated(String dateLastUpdated) {
		this.dateLastUpdated = dateLastUpdated;
	}
	public String getIntervalXDays() {
		return intervalXDays;
	}
	public void setIntervalXDays(String intervalXDays) {
		this.intervalXDays = intervalXDays;
	}
	public String getIntervalXHours() {
		return intervalXHours;
	}
	public void setIntervalXHours(String intervalXHours) {
		this.intervalXHours = intervalXHours;
	}
	public String getIntervalXMins() {
		return intervalXMins;
	}
	public void setIntervalXMins(String intervalXMins) {
		this.intervalXMins = intervalXMins;
	}
	public String getDayOfMonth() {
		return dayOfMonth;
	}
	public void setDayOfMonth(String dayOfMonth) {
		this.dayOfMonth = dayOfMonth;
	}
	public String getDbConnectivityDetails() {
		return dbConnectivityDetails;
	}
	public void setDbConnectivityDetails(String dbConnectivityDetails) {
		this.dbConnectivityDetails = dbConnectivityDetails;
	}
	
	public String getReadinessScriptsType() {
		return readinessScriptsType;
	}
	public void setReadinessScriptsType(String readinessScriptsType) {
		this.readinessScriptsType = readinessScriptsType;
	}
	public String getReadinessScripts() {
		return readinessScripts;
	}
	public void setReadinessScripts(String readinessScripts) {
		this.readinessScripts = readinessScripts;
	}
	
	public String getRssNextSchType() {
		return rssNextSchType;
	}
	public void setRssNextSchType(String rssNextSchType) {
		this.rssNextSchType = rssNextSchType;
	}
	public String getPrevScheduleDate() {
		return prevScheduleDate;
	}
	public void setPrevScheduleDate(String prevScheduleDate) {
		this.prevScheduleDate = prevScheduleDate;
	}
	
	public String getBurstScriptsType() {
		return burstScriptsType;
	}
	public void setBurstScriptsType(String burstScriptsType) {
		this.burstScriptsType = burstScriptsType;
	}
	public String getBurstScripts() {
		return burstScripts;
	}
	public void setBurstScripts(String burstScripts) {
		this.burstScripts = burstScripts;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public int getRssFrequencyAt() {
		return rssFrequencyAt;
	}
	public void setRssFrequencyAt(int rssFrequencyAt) {
		this.rssFrequencyAt = rssFrequencyAt;
	}
	public String getRssFrequency() {
		return rssFrequency;
	}
	public void setRssFrequency(String rssFrequency) {
		this.rssFrequency = rssFrequency;
	}
	public String getAttachXlFlag() {
		return attachXlFlag;
	}
	public void setAttachXlFlag(String attachXlFlag) {
		this.attachXlFlag = attachXlFlag;
	}
	public String getAttachHtmlFlag() {
		return attachHtmlFlag;
	}
	public void setAttachHtmlFlag(String attachHtmlFlag) {
		this.attachHtmlFlag = attachHtmlFlag;
	}
	public String getAttachPdfFlag() {
		return attachPdfFlag;
	}
	public void setAttachPdfFlag(String attachPdfFlag) {
		this.attachPdfFlag = attachPdfFlag;
	}
	public String getEmailFileFlag() {
		return emailFileFlag;
	}
	public void setEmailFileFlag(String emailFileFlag) {
		this.emailFileFlag = emailFileFlag;
	}
	public String getFtpFileFlag() {
		return ftpFileFlag;
	}
	public void setFtpFileFlag(String ftpFileFlag) {
		this.ftpFileFlag = ftpFileFlag;
	}
	public String getFtpConnectivityDetails() {
		return ftpConnectivityDetails;
	}
	public void setFtpConnectivityDetails(String ftpConnectivityDetails) {
		this.ftpConnectivityDetails = ftpConnectivityDetails;
	}
	public String getSchBlankReportFlag() {
		return schBlankReportFlag;
	}
	public int getXlExportTypeAt() {
		return xlExportTypeAt;
	}
	public void setXlExportTypeAt(int xlExportTypeAt) {
		this.xlExportTypeAt = xlExportTypeAt;
	}
	public String getXlExportType() {
		return xlExportType;
	}
	public void setXlExportType(String xlExportType) {
		this.xlExportType = xlExportType;
	}
	public void setSchBlankReportFlag(String schBlankReportFlag) {
		this.schBlankReportFlag = schBlankReportFlag;
	}
	public String getEmailBcc() {
		return emailBcc;
	}
	public void setEmailBcc(String emailBcc) {
		this.emailBcc = emailBcc;
	}
	public String getEmailFcc() {
		return emailFcc;
	}
	public void setEmailFcc(String emailFcc) {
		this.emailFcc = emailFcc;
	}
	public boolean isAutoSubmit() {
		return autoSubmit;
	}
	public void setAutoSubmit(boolean autoSubmit) {
		this.autoSubmit = autoSubmit;
	}
	public boolean isScalingFactor() {
		return scalingFactor;
	}
	public void setScalingFactor(boolean scalingFactor) {
		this.scalingFactor = scalingFactor;
	}
	public int getEmailTypeAT() {
		return emailTypeAT;
	}
	public void setEmailTypeAT(int emailTypeAT) {
		this.emailTypeAT = emailTypeAT;
	}
	public String getEmailType() {
		return emailType;
	}
	public void setEmailType(String emailType) {
		this.emailType = emailType;
	}
	public int getPromptPageId() {
		return promptPageId;
	}
	public void setPromptPageId(int promptPageId) {
		this.promptPageId = promptPageId;
	}
	public String getPromptPageTitle() {
		return promptPageTitle;
	}
	public void setPromptPageTitle(String promptPageTitle) {
		this.promptPageTitle = promptPageTitle;
	}
	public String getPromptXmlContent() {
		return promptXmlContent;
	}
	public void setPromptXmlContent(String promptXmlContent) {
		this.promptXmlContent = promptXmlContent;
	}
	public String getPromptPageSort() {
		return promptPageSort;
	}
	public void setPromptPageSort(String promptPageSort) {
		this.promptPageSort = promptPageSort;
	}
	public int getVrdPromptStatusNt() {
		return vrdPromptStatusNt;
	}
	public void setVrdPromptStatusNt(int vrdPromptStatusNt) {
		this.vrdPromptStatusNt = vrdPromptStatusNt;
	}
	public int getVrdPromptStatus() {
		return vrdPromptStatus;
	}
	public void setVrdPromptStatus(int vrdPromptStatus) {
		this.vrdPromptStatus = vrdPromptStatus;
	}
	public String getSubHeaderList() {
		return subHeaderList;
	}
	public void setSubHeaderList(String subHeaderList) {
		this.subHeaderList = subHeaderList;
	}
	public String getSubTitleList() {
		return subTitleList;
	}
	public void setSubTitleList(String subTitleList) {
		this.subTitleList = subTitleList;
	}
	public String getReportId() {
		return reportId;
	}
	public void setReportId(String reportId) {
		this.reportId = reportId;
	}
	public int getVisionId() {
		return visionId;
	}
	public void setVisionId(int visionId) {
		this.visionId = visionId;
	}
	public String getSubReportId() {
		return subReportId;
	}
	public void setSubReportId(String subReportId) {
		this.subReportId = subReportId;
	}

	public String getConditionalFormatting() {
		return conditionalFormatting;
	}
	public void setConditionalFormatting(String conditionalFormatting) {
		this.conditionalFormatting = conditionalFormatting;
	}
	public String getReportDescription() {
		return reportDescription;
	}
	public void setReportDescription(String reportDescription) {
		this.reportDescription = reportDescription;
	}
	public int getReportTypeAt() {
		return reportTypeAt;
	}
	public void setReportTypeAt(int reportTypeAt) {
		this.reportTypeAt = reportTypeAt;
	}
	public String getReportType() {
		return reportType;
	}
	public void setReportType(String reportType) {
		this.reportType = reportType;
	}
	public int getPageId() {
		return pageId;
	}
	public void setPageId(int pageId) {
		this.pageId = pageId;
	}
	public String getReportContext() {
		return reportContext;
	}
	public void setReportContext(String reportContext) {
		this.reportContext = reportContext;
	}
	public int getVrdReportStatusNt() {
		return vrdReportStatusNt;
	}
	public void setVrdReportStatusNt(int vrdReportStatusNt) {
		this.vrdReportStatusNt = vrdReportStatusNt;
	}
	public int getVrdReportStatus() {
		return vrdReportStatus;
	}
	public void setVrdReportStatus(int vrdReportStatus) {
		this.vrdReportStatus = vrdReportStatus;
	}
	public String getQueryId() {
		return queryId;
	}
	public void setQueryId(String queryId) {
		this.queryId = queryId;
	}
	public String getCondId() {
		return condId;
	}
	public void setCondId(String condId) {
		this.condId = condId;
	}
	public String getQueryXml() {
		return queryXml;
	}
	public void setQueryXml(String queryXml) {
		this.queryXml = queryXml;
	}
	public String getConditionalXml() {
		return conditionalXml;
	}
	public void setConditionalXml(String conditionalXml) {
		this.conditionalXml = conditionalXml;
	}
	public String getColumnList() {
		return columnList;
	}
	public void setColumnList(String columnList) {
		this.columnList = columnList;
	}
	public String getTabId() {
		return tabId;
	}
	public void setTabId(String tabId) {
		this.tabId = tabId;
	}
	public String getColId() {
		return colId;
	}
	public void setColId(String colId) {
		this.colId = colId;
	}
	public String getCatalogId() {
		return catalogId;
	}
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	public String getAttributeType() {
		return attributeType;
	}
	public void setAttributeType(String attributeType) {
		this.attributeType = attributeType;
	}
	public String getColumnNameStyle() {
		return columnNameStyle;
	}
	public void setColumnNameStyle(String columnNameStyle) {
		this.columnNameStyle = columnNameStyle;
	}
	public String getColDisplay() {
		return colDisplay;
	}
	public void setColDisplay(String colDisplay) {
		this.colDisplay = colDisplay;
	}
	public String getGroupBy() {
		return groupBy;
	}
	public void setGroupBy(String groupBy) {
		this.groupBy = groupBy;
	}
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	public String getTableAlias() {
		return tableAlias;
	}
	public void setTableAlias(String tableAlias) {
		this.tableAlias = tableAlias;
	}
	public String getAliasName() {
		return aliasName;
	}
	public void setAliasName(String aliasName) {
		this.aliasName = aliasName;
	}
	public String getSortList() {
		return sortList;
	}
	public void setSortList(String sortList) {
		this.sortList = sortList;
	}
	public String getColumnName() {
		return columnName;
	}
	public void setColumnName(String columnName) {
		this.columnName = columnName;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getFrmTableId() {
		return frmTableId;
	}
	public void setFrmTableId(String frmTableId) {
		this.frmTableId = frmTableId;
	}
	public String getToTableId() {
		return toTableId;
	}
	public void setToTableId(String toTableId) {
		this.toTableId = toTableId;
	}
	public int getJoinTypeNt() {
		return joinTypeNt;
	}
	public void setJoinTypeNt(int joinTypeNt) {
		this.joinTypeNt = joinTypeNt;
	}
	public int getJoinType() {
		return joinType;
	}
	public void setJoinType(int joinType) {
		this.joinType = joinType;
	}
	public String getJoinString() {
		return joinString;
	}
	public void setJoinString(String joinString) {
		this.joinString = joinString;
	}
	public String getFilterCondition() {
		return filterCondition;
	}
	public void setFilterCondition(String filterCondition) {
		this.filterCondition = filterCondition;
	}
	public String getRowSpanColumnList() {
		return rowSpanColumnList;
	}
	public void setRowSpanColumnList(String rowSpanColumnList) {
		this.rowSpanColumnList = rowSpanColumnList;
	}
	public String getSubTotalList() {
		return subTotalList;
	}
	public void setSubTotalList(String subTotalList) {
		this.subTotalList = subTotalList;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public String getDataToDisplay() {
		return dataToDisplay;
	}
	public void setDataToDisplay(String dataToDisplay) {
		this.dataToDisplay = dataToDisplay;
	}
	public String getStyleForData() {
		return styleForData;
	}
	public void setStyleForData(String styleForData) {
		this.styleForData = styleForData;
	}
	public String getPageNo() {
		return pageNo;
	}
	public void setPageNo(String pageNo) {
		this.pageNo = pageNo;
	}
	public String getUsedCol() {
		return usedCol;
	}
	public void setUsedCol(String usedCol) {
		this.usedCol = usedCol;
	}
	public String getDisplayCol() {
		return displayCol;
	}
	public void setDisplayCol(String displayCol) {
		this.displayCol = displayCol;
	}
	public String getHashTag() {
		return hashTag;
	}
	public void setHashTag(String hashTag) {
		this.hashTag = hashTag;
	}
	public String getHashTagVal() {
		return hashTagVal;
	}
	public void setHashTagVal(String hashTagVal) {
		this.hashTagVal = hashTagVal;
	}
	public String getPageTitle() {
		return pageTitle;
	}
	public void setPageTitle(String pageTitle) {
		this.pageTitle = pageTitle;
	}
	public String getHeaderXmlContent() {
		return headerXmlContent;
	}
	public void setHeaderXmlContent(String headerXmlContent) {
		this.headerXmlContent = headerXmlContent;
	}
	public String getFooterXmlContent() {
		return footerXmlContent;
	}
	public void setFooterXmlContent(String footerXmlContent) {
		this.footerXmlContent = footerXmlContent;
	}
	public String getReportXmlContent() {
		return reportXmlContent;
	}
	public void setReportXmlContent(String reportXmlContent) {
		this.reportXmlContent = reportXmlContent;
	}
	public int getPageSort() {
		return pageSort;
	}
	public void setPageSort(int pageSort) {
		this.pageSort = pageSort;
	}
	public String getVrdQueryXml() {
		return vrdQueryXml;
	}
	public void setVrdQueryXml(String vrdQueryXml) {
		this.vrdQueryXml = vrdQueryXml;
	}
	public String getVrdConditionalXml() {
		return vrdConditionalXml;
	}
	public void setVrdConditionalXml(String vrdConditionalXml) {
		this.vrdConditionalXml = vrdConditionalXml;
	}
	public String getReportTitle() {
		return reportTitle;
	}
	public void setReportTitle(String reportTitle) {
		this.reportTitle = reportTitle;
	}
	public String getDatabaseConnectivityDetails() {
		return databaseConnectivityDetails;
	}
	public void setDatabaseConnectivityDetails(String databaseConnectivityDetails) {
		this.databaseConnectivityDetails = databaseConnectivityDetails;
	}
	public String getLookupDataLoading() {
		return lookupDataLoading;
	}
	public void setLookupDataLoading(String lookupDataLoading) {
		this.lookupDataLoading = lookupDataLoading;
	}
	public String getSqlQuery() {
		return sqlQuery;
	}
	@SuppressWarnings("deprecation")
	public void setSqlQuery(String sqlQuery) {
		try {
			this.sqlQuery = URLDecoder.decode(sqlQuery, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getStgQuery1() {
		return stgQuery1;
	}
	@SuppressWarnings("deprecation")
	public void setStgQuery1(String stgQuery1) {
		try {
			this.stgQuery1 = URLDecoder.decode(stgQuery1, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getStgQuery2() {
		return stgQuery2;
	}
	@SuppressWarnings("deprecation")
	public void setStgQuery2(String stgQuery2) {
		try {
			this.stgQuery2 = URLDecoder.decode(stgQuery2, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getStgQuery3() {
		return stgQuery3;
	}
	@SuppressWarnings("deprecation")
	public void setStgQuery3(String stgQuery3) {
		try {
			this.stgQuery3 = URLDecoder.decode(stgQuery3, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getPostQuery() {
		return postQuery;
	}
	@SuppressWarnings("deprecation")
	public void setPostQuery(String postQuery) {
		try {
			this.postQuery = URLDecoder.decode(postQuery, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public String getSubTotalXml() {
		return subTotalXml;
	}
	public void setSubTotalXml(String subTotalXml) {
		this.subTotalXml = subTotalXml;
	}
	public String getProDimensions() {
		return proDimensions;
	}
	public void setProDimensions(String proDimensions) {
		this.proDimensions = proDimensions;
	}
	public String getProMeasures() {
		return proMeasures;
	}
	public void setProMeasures(String proMeasures) {
		this.proMeasures = proMeasures;
	}
	public String getProSortOrder() {
		return proSortOrder;
	}
	public void setProSortOrder(String proSortOrder) {
		this.proSortOrder = proSortOrder;
	}
	public String getProTableColumns() {
		return proTableColumns;
	}
	public void setProTableColumns(String proTableColumns) {
		this.proTableColumns = proTableColumns;
	}
	public String getSubTotalLevelCount() {
		return subTotalLevelCount;
	}
	public void setSubTotalLevelCount(String subTotalLevelCount) {
		this.subTotalLevelCount = subTotalLevelCount;
	}
	public boolean isSubTotalAvailable() {
		return isSubTotalAvailable;
	}
	public void setSubTotalAvailable(boolean isSubTotalAvailable) {
		this.isSubTotalAvailable = isSubTotalAvailable;
	}
	public String getColumnsMetadataXML() {
		return columnsMetadataXML;
	}
	public void setColumnsMetadataXML(String columnsMetadataXML) {
		this.columnsMetadataXML = columnsMetadataXML;
	}
	public String getChartType() {
		return chartType;
	}
	public void setChartType(String chartType) {
		this.chartType = chartType;
	}
	public String getChartXML() {
		return chartXML;
	}
	public void setChartXML(String chartXML) {
		this.chartXML = chartXML;
	}
	public String getSwfFileName() {
		return swfFileName;
	}
	public void setSwfFileName(String swfFileName) {
		this.swfFileName = swfFileName;
	}
	public String getGridLevel() {
		return gridLevel;
	}
	public void setGridLevel(String gridLevel) {
		this.gridLevel = gridLevel;
	}
	public String getRequestType() {
		return requestType;
	}
	public void setRequestType(String requestType) {
		this.requestType = requestType;
	}
	public String getScalingFactorValue() {
		return scalingFactorValue;
	}
	public void setScalingFactorValue(String scalingFactorValue) {
		this.scalingFactorValue = scalingFactorValue;
	}
	public boolean isDebugEnabled() {
		return isDebugEnabled;
	}
	public void setDebugEnabled(boolean isDebugEnabled) {
		this.isDebugEnabled = isDebugEnabled;
	}
	public String getScheduleType() {
		return scheduleType;
	}
	public void setScheduleType(String scheduleType) {
		this.scheduleType = scheduleType;
	}
	public String getScheduleStartDate() {
		return scheduleStartDate;
	}
	public void setScheduleStartDate(String scheduleStartDate) {
		this.scheduleStartDate = scheduleStartDate;
	}
	public String getScheduleEndDate() {
		return scheduleEndDate;
	}
	public void setScheduleEndDate(String scheduleEndDate) {
		this.scheduleEndDate = scheduleEndDate;
	}
	public String getFormatType() {
		return formatType;
	}
	public void setFormatType(String formatType) {
		this.formatType = formatType;
	}
	public String getEmailTo() {
		return emailTo;
	}
	public void setEmailTo(String emailTo) {
		this.emailTo = emailTo;
	}
	public String getEmailCc() {
		return emailCc;
	}
	public void setEmailCc(String emailCc) {
		this.emailCc = emailCc;
	}
	public String getScheduleStatus() {
		return scheduleStatus;
	}
	public int getScheduleFrequencyAT() {
		return scheduleFrequencyAT;
	}
	public void setScheduleFrequencyAT(int scheduleFrequencyAT) {
		this.scheduleFrequencyAT = scheduleFrequencyAT;
	}
	public String getScheduleFrequency() {
		return scheduleFrequency;
	}
	public void setScheduleFrequency(String scheduleFrequency) {
		this.scheduleFrequency = scheduleFrequency;
	}
	public void setScheduleStatus(String scheduleStatus) {
		this.scheduleStatus = scheduleStatus;
	}
	public String getEmailStatus() {
		return emailStatus;
	}
	public void setEmailStatus(String emailStatus) {
		this.emailStatus = emailStatus;
	}
	public int getRsScheduleStatusNt() {
		return rsScheduleStatusNt;
	}
	public void setRsScheduleStatusNt(int rsScheduleStatusNt) {
		this.rsScheduleStatusNt = rsScheduleStatusNt;
	}
	public int getRsScheduleStatus() {
		return rsScheduleStatus;
	}
	public void setRsScheduleStatus(int rsScheduleStatus) {
		this.rsScheduleStatus = rsScheduleStatus;
	}
	public String getEmailFrom() {
		return emailFrom;
	}
	public void setEmailFrom(String emailFrom) {
		this.emailFrom = emailFrom;
	}
	public String getNextScheduleDate() {
		return nextScheduleDate;
	}
	public void setNextScheduleDate(String nextScheduleDate) {
		this.nextScheduleDate = nextScheduleDate;
	}
	public String getScheduleSequenceNo() {
		return scheduleSequenceNo;
	}
	public void setScheduleSequenceNo(String scheduleSequenceNo) {
		this.scheduleSequenceNo = scheduleSequenceNo;
	}
	public String getBurstId() {
		return burstId;
	}
	public void setBurstId(String burstId) {
		this.burstId = burstId;
	}
	public String getOldFlag() {
		return oldFlag;
	}
	public void setOldFlag(String oldFlag) {
		this.oldFlag = oldFlag;
	}
	public String getNewFlag() {
		return newFlag;
	}
	public void setNewFlag(String newFlag) {
		this.newFlag = newFlag;
	}
	public String getBlankReportFlag() {
		return blankReportFlag;
	}
	public void setBlankReportFlag(String blankReportFlag) {
		this.blankReportFlag = blankReportFlag;
	}
	public int getBurstSequenceNo() {
		return burstSequenceNo;
	}
	public void setBurstSequenceNo(int burstSequenceNo) {
		this.burstSequenceNo = burstSequenceNo;
	}
	public int getBurstFlagCount() {
		return burstFlagCount;
	}
	public void setBurstFlagCount(int burstFlagCount) {
		this.burstFlagCount = burstFlagCount;
	}
	public long getUserId() {
		return userId;
	}
	public void setUserId(long userId) {
		this.userId = userId;
	}
	public String getPromptHashVar() {
		return promptHashVar;
	}
	public void setPromptHashVar(String promptHashVar) {
		this.promptHashVar = promptHashVar;
	}
	public String getBurstFlag() {
		return burstFlag;
	}
	public void setBurstFlag(String burstFlag) {
		this.burstFlag = burstFlag;
	}
	public String getPromptValue1() {
		return promptValue1;
	}
	public void setPromptValue1(String promptValue1) {
		this.promptValue1 = promptValue1;
	}
	public String getPromptValue2() {
		return promptValue2;
	}
	public void setPromptValue2(String promptValue2) {
		this.promptValue2 = promptValue2;
	}
	public String getPromptValue3() {
		return promptValue3;
	}
	public void setPromptValue3(String promptValue3) {
		this.promptValue3 = promptValue3;
	}
	public String getPromptValue4() {
		return promptValue4;
	}
	public void setPromptValue4(String promptValue4) {
		this.promptValue4 = promptValue4;
	}
	public String getPromptValue5() {
		return promptValue5;
	}
	public void setPromptValue5(String promptValue5) {
		this.promptValue5 = promptValue5;
	}
	public String getPromptValue6() {
		return promptValue6;
	}
	public void setPromptValue6(String promptValue6) {
		this.promptValue6 = promptValue6;
	}
	public String getPromptValue1Desc() {
		return promptValue1Desc;
	}
	public void setPromptValue1Desc(String promptValue1Desc) {
		this.promptValue1Desc = promptValue1Desc;
	}
	public String getPromptValue2Desc() {
		return promptValue2Desc;
	}
	public void setPromptValue2Desc(String promptValue2Desc) {
		this.promptValue2Desc = promptValue2Desc;
	}
	public String getPromptValue3Desc() {
		return promptValue3Desc;
	}
	public void setPromptValue3Desc(String promptValue3Desc) {
		this.promptValue3Desc = promptValue3Desc;
	}
	public String getPromptValue4Desc() {
		return promptValue4Desc;
	}
	public void setPromptValue4Desc(String promptValue4Desc) {
		this.promptValue4Desc = promptValue4Desc;
	}
	public String getPromptValue5Desc() {
		return promptValue5Desc;
	}
	public void setPromptValue5Desc(String promptValue5Desc) {
		this.promptValue5Desc = promptValue5Desc;
	}
	public String getPromptValue6Desc() {
		return promptValue6Desc;
	}
	public void setPromptValue6Desc(String promptValue6Desc) {
		this.promptValue6Desc = promptValue6Desc;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getScallingFactor() {
		return scallingFactor;
	}
	public void setScallingFactor(String scallingFactor) {
		this.scallingFactor = scallingFactor;
	}
	public String getScheduleOption() {
		return scheduleOption;
	}
	public void setScheduleOption(String scheduleOption) {
		this.scheduleOption = scheduleOption;
	}
	public int getSourceScriptTypeAt() {
		return sourceScriptTypeAt;
	}
	public void setSourceScriptTypeAt(int sourceScriptTypeAt) {
		this.sourceScriptTypeAt = sourceScriptTypeAt;
	}
	public String getScriptType() {
		return ScriptType;
	}
	public void setScriptType(String scriptType) {
		ScriptType = scriptType;
	}
	public String getFtpVarName() {
		return ftpVarName;
	}
	public void setFtpVarName(String ftpVarName) {
		this.ftpVarName = ftpVarName;
	}
    private String subReportTitle="";
	public String getSubReportTitle() {
		return subReportTitle;
	}
	public void setSubReportTitle(String subReportTitle) {
		this.subReportTitle = subReportTitle;
	}
	private Boolean titleEnable =false;

	public Boolean getTitleEnable() {
		return titleEnable;
	}
	public void setTitleEnable(Boolean titleEnable) {
		this.titleEnable = titleEnable;
	}
	public String getExportAs() {
		return exportAs;
	}
	public void setExportAs(String exportAs) {
		this.exportAs = exportAs;
	}
	public String getScheduleControl1() {
		return scheduleControl1;
	}
	public void setScheduleControl1(String scheduleControl1) {
		this.scheduleControl1 = scheduleControl1;
	}
	public String getScheduleControl2() {
		return scheduleControl2;
	}
	public void setScheduleControl2(String scheduleControl2) {
		this.scheduleControl2 = scheduleControl2;
	}
	public String getEmailSubject() {
		return emailSubject;
	}
	public void setEmailSubject(String emailSubject) {
		this.emailSubject = emailSubject;
	}
	public String getEmailBody() {
		return emailBody;
	}
	public void setEmailBody(String emailBody) {
		this.emailBody = emailBody;
	}
	public String getEmailHeader() {
		return emailHeader;
	}
	public void setEmailHeader(String emailHeader) {
		this.emailHeader = emailHeader;
	}
	public String getEmailFooter() {
		return emailFooter;
	}
	public void setEmailFooter(String emailFooter) {
		this.emailFooter = emailFooter;
	}
	public String getIntervalDuration() {
		return intervalDuration;
	}
	public void setIntervalDuration(String intervalDuration) {
		this.intervalDuration = intervalDuration;
	}
	public String getDaysOfWeek() {
		return daysOfWeek;
	}
	public void setDaysOfWeek(String daysOfWeek) {
		this.daysOfWeek = daysOfWeek;
	}
	public String getMonthOfYear() {
		return monthOfYear;
	}
	public void setMonthOfYear(String monthOfYear) {
		this.monthOfYear = monthOfYear;
	}
	public String getMonthEnd() {
		return monthEnd;
	}
	public void setMonthEnd(String monthEnd) {
		this.monthEnd = monthEnd;
	}
	public Boolean getBorderEnable() {
		return borderEnable;
	}
	public void setBorderEnable(Boolean borderEnable) {
		this.borderEnable = borderEnable;
	}
	public String getTitleColor() {
		return titleColor;
	}
	public void setTitleColor(String titleColor) {
		this.titleColor = titleColor;
	}
	public String getSingletonXML() {
		return singletonXML;
	}
	public void setSingletonXML(String singletonXML) {
		this.singletonXML = singletonXML;
	}
	public String getMaskingBy() {
		return maskingBy;
	}
	public void setMaskingBy(String maskingBy) {
		this.maskingBy = maskingBy;
	}
	public String getGrandProMeasure() {
		return grandProMeasure;
	}
	public void setGrandProMeasure(String grandProMeasure) {
		this.grandProMeasure = grandProMeasure;
	}
	public String getGrandProDimension() {
		return grandProDimension;
	}
	public void setGrandProDimension(String grandProDimension) {
		this.grandProDimension = grandProDimension;
	}
	public boolean isGrandTotalAvailable() {
		return isGrandTotalAvailable;
	}
	public void setGrandTotalAvailable(boolean isGrandTotalAvailable) {
		this.isGrandTotalAvailable = isGrandTotalAvailable;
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
	public int getEmailStatusNT() {
		return emailStatusNT;
	}
	public void setEmailStatusNT(int emailStatusNT) {
		this.emailStatusNT = emailStatusNT;
	}
	public String getEmailToStatus() {
		return emailToStatus;
	}
	public void setEmailToStatus(String emailToStatus) {
		this.emailToStatus = emailToStatus;
	}
	public String getEmailCcStatus() {
		return emailCcStatus;
	}
	public void setEmailCcStatus(String emailCcStatus) {
		this.emailCcStatus = emailCcStatus;
	}
	public String getEmailBccStatus() {
		return emailBccStatus;
	}
	public void setEmailBccStatus(String emailBccStatus) {
		this.emailBccStatus = emailBccStatus;
	}
	public String getEmailFccStatus() {
		return emailFccStatus;
	}
	public void setEmailFccStatus(String emailFccStatus) {
		this.emailFccStatus = emailFccStatus;
	}
	public String getIntervalStartTime() {
		return intervalStartTime;
	}
	public void setIntervalStartTime(String intervalStartTime) {
		this.intervalStartTime = intervalStartTime;
	}
	public String getIntervalEndTime() {
		return intervalEndTime;
	}
	public void setIntervalEndTime(String intervalEndTime) {
		this.intervalEndTime = intervalEndTime;
	}
	
	public Map<Integer, String> getStyleContainer() {
		return StyleContainer;
	}
	public void setStyleContainer(Map<Integer, String> styleContainer) {
		StyleContainer = styleContainer;
	}
	public String getProcessId() {
		return processId;
	}
	public void setProcessId(String processId) {
		this.processId = processId;
	}
	public String getVersionNo() {
		return versionNo;
	}
	public void setVersionNo(String versionNo) {
		this.versionNo = versionNo;
	}
	public String getProcessStartDate() {
		return processStartDate;
	}
	public void setProcessStartDate(String processStartDate) {
		this.processStartDate = processStartDate;
	}
	public String getProcessEndDate() {
		return processEndDate;
	}
	public void setProcessEndDate(String processEndDate) {
		this.processEndDate = processEndDate;
	}
	public String getProcessStatus() {
		return processStatus;
	}
	public void setProcessStatus(String processStatus) {
		this.processStatus = processStatus;
	}
	public String getNextProcessTime() {
		return nextProcessTime;
	}
	public void setNextProcessTime(String nextProcessTime) {
		this.nextProcessTime = nextProcessTime;
	}
}