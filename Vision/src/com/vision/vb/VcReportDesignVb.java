package com.vision.vb;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;

public class VcReportDesignVb extends CommonVb{
	
	private static final long serialVersionUID = 2942783983913844700L;
	
	private int designInternalStatus = 0;
	private long designTotalRows = 0l;
	private int designCurrentPage = 1;
	
	private String colDisplayOrder =  "";
	private String duplicateSuppression="";
	private String listColName = "";
	private String colDisplayType = "N";
	private boolean maskingByChecked = false;
	private String maskingChar = "";
	private String maskingType = "";
	private String maskingFirstPartial = "";
	private String maskingLastPartial = "";
	private String listDisplayColName = "";
	private boolean groupByChecked = false;
	private boolean subTotalChecked = false;
	private boolean subHeaderChecked = false;
	private boolean subTitleChecked = false;
	private String sortType =  "";
	private String colProperty =  "";
	private String colAttributeType = "";
	private String listColCnd = "";
	private String description = "";
	private int vrdPromptStatus = 0;

	private String panelTitle = "";
	private String subReportId = "";
	private String reportId = "";
	private int vrdStatusNt = 2000;
	private int vrdStatus = -1;
	private String catalogId = "";
	private String reportDescription = "";
	private String reportTitle = "";
	private String queryXml = "";
	private String conditionalXml = "";
	private String conditionalFmt = "";
	private String databaseConnectivityDetails = "";
	private String stgQuery1 = "";
	private String stgQuery2 = "";
	private String stgQuery3 = "";
	private String postQuery = "";
	private String sqlQuery = "";
	private String queryId = "";
	private String sessionId =  "";
	private int pageId =  1;
	private int tabId =  0;
	
	private int reportTypeAT = 713;
	private String reportType = "-1";
	private int vrdReportStatusNt = 1;
	private int vrdReportStatus = -1;
	private String reportContextXML = "";
	
	private int	promptTypesNt =  0;
	private String	promptTypes =  "";
	private int	promptPageId =  1;
	private String	promptPageTitle =  "";
	private String	promptPageSort =  "";
	private int vrdPromptStatusNt = 1;
	private String queryType = "";
	private String listColType = "";
	private String queryColumnXml = "";
	private String catalogueId;
	private String queryDescription = "";
	private String databaseType = "MACROVAR";

	private String headerXMLContent = "";
	private String footerXMLContent = "";
	private String reportPageXMLContent = "";
	private String subTotalXml = "";
	
	private String pageTitle = "";
	private int vrdPageStatusNT =  1;
	private int vrdPageStatus = -1;
	private String pageSort =  "";

	private String vrdObjectID = "";
	private String VrdObjectName = "";
	private String VrdObjectCategory = "";
	private String VrdObjectIconLink = "";
	private String objTagID = "";
	private String HtmlTagProperty = "";
	
	private String publishAs = "";
	private String repCategory = "";
	private String repSubCategory = "";
	
	private String objTagId = "";
	private String reportPreview = "";
	
	private String prePublishmentDetail = "";
	
	private String hashVariableScript = "";
	private String drillDownReportId = "";
	private String reportCatLink = "";
    private String reportCategoriesHier = "";
    private String deleteReportCategories = "";
    private String widgetWidth = "N";
    private String widgetHeight = "N";
    private String singletonXML = "";
	private boolean grandTotalChecked = false;
	private String grandMeasureAgg = "";
	private String databaseConnectivityDetails1 = "";
	private String databaseConnectivityDetails2 = "";
	private String databaseConnectivityDetails3 = "";
	private HashMap<String, String> freeTxtMap = new HashMap<String, String>();


	public String getListDisplayColName() {
		return listDisplayColName;
	}
	public void setListDisplayColName(String listDisplayColName) {
		this.listDisplayColName = listDisplayColName;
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

	public int getDesignInternalStatus() {
		return designInternalStatus;
	}
	public void setDesignInternalStatus(int designInternalStatus) {
		this.designInternalStatus = designInternalStatus;
	}
	public long getDesignTotalRows() {
		return designTotalRows;
	}
	public void setDesignTotalRows(long designTotalRows) {
		this.designTotalRows = designTotalRows;
	}
	public int getDesignCurrentPage() {
		return designCurrentPage;
	}
	public void setDesignCurrentPage(int designCurrentPage) {
		this.designCurrentPage = designCurrentPage;
	}
	public HashMap<String, String> getFreeTxtMap() {
		return freeTxtMap;
	}
	public void setFreeTxtMap(HashMap<String, String> freeTxtMap) {
		this.freeTxtMap = freeTxtMap;
	}
	public String getGrandMeasureAgg() {
		return grandMeasureAgg;
	}
	public void setGrandMeasureAgg(String grandMeasureAgg) {
		this.grandMeasureAgg = grandMeasureAgg;
	}
	public boolean isGrandTotalChecked() {
		return grandTotalChecked;
	}

	public void setGrandTotalChecked(boolean grandTotalChecked) {
		this.grandTotalChecked = grandTotalChecked;
	}

	public String getVrdObjectID() {
		return vrdObjectID;
	}

	public void setVrdObjectID(String vrdObjectID) {
		this.vrdObjectID = vrdObjectID;
	}

	public String getVrdObjectName() {
		return VrdObjectName;
	}

	public void setVrdObjectName(String vrdObjectName) {
		VrdObjectName = vrdObjectName;
	}

	public String getVrdObjectCategory() {
		return VrdObjectCategory;
	}

	public void setVrdObjectCategory(String vrdObjectCategory) {
		VrdObjectCategory = vrdObjectCategory;
	}

	public String getVrdObjectIconLink() {
		return VrdObjectIconLink;
	}

	public void setVrdObjectIconLink(String vrdObjectIconLink) {
		VrdObjectIconLink = vrdObjectIconLink;
	}

	public String getObjTagID() {
		return objTagID;
	}

	public void setObjTagID(String objTagID) {
		this.objTagID = objTagID;
	}

	public String getHtmlTagProperty() {
		return HtmlTagProperty;
	}

	public void setHtmlTagProperty(String htmlTagProperty) {
		HtmlTagProperty = htmlTagProperty;
	}

	public String getColDisplayOrder() {
		return colDisplayOrder;
	}

	public void setColDisplayOrder(String colDisplayOrder) {
		this.colDisplayOrder = colDisplayOrder;
	}

	public String getPanelTitle() {
		return panelTitle;
	}

	public void setPanelTitle(String panelTitle) {
		this.panelTitle = panelTitle;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getConditionalFmt() {
		return conditionalFmt;
	}

	public void setConditionalFmt(String conditionalFmt) {
		this.conditionalFmt = conditionalFmt;
	}

	public String getSubReportId() {
		return subReportId;
	}

	public void setSubReportId(String subReportId) {
		this.subReportId = subReportId;
	}

	public String getPageSort() {
		return pageSort;
	}

	public void setPageSort(String pageSort) {
		this.pageSort = pageSort;
	}

	public int getVrdPageStatusNT() {
		return vrdPageStatusNT;
	}

	public void setVrdPageStatusNT(int vrdPageStatusNT) {
		this.vrdPageStatusNT = vrdPageStatusNT;
	}

	public int getVrdPageStatus() {
		return vrdPageStatus;
	}

	public void setVrdPageStatus(int vrdPageStatus) {
		this.vrdPageStatus = vrdPageStatus;
	}

	public String getPageTitle() {
		return pageTitle;
	}

	public void setPageTitle(String pageTitle) {
		this.pageTitle = pageTitle;
	}

	public String getSubTotalXml() {
		return subTotalXml;
	}

	public void setSubTotalXml(String subTotalXml) {
		this.subTotalXml = subTotalXml;
	}

	public String getReportPageXMLContent() {
		return reportPageXMLContent;
	}

	public void setReportPageXMLContent(String reportPageXMLContent) {
		this.reportPageXMLContent = reportPageXMLContent;
	}

	public String getHeaderXMLContent() {
		return headerXMLContent;
	}

	public void setHeaderXMLContent(String headerXMLContent) {
		this.headerXMLContent = headerXMLContent;
	}

	public String getFooterXMLContent() {
		return footerXMLContent;
	}

	public void setFooterXMLContent(String footerXMLContent) {
		this.footerXMLContent = footerXMLContent;
	}

	public String getColAttributeType() {
		return colAttributeType;
	}

	public void setColAttributeType(String colAttributeType) {
		this.colAttributeType = colAttributeType;
	}

	public String getListColCnd() {
		return listColCnd;
	}

	public void setListColCnd(String listColCnd) {
		this.listColCnd = listColCnd;
	}

	public String getQueryDescription() {
		return queryDescription;
	}

	public void setQueryDescription(String queryDescription) {
		this.queryDescription = queryDescription;
	}

	public String getDatabaseType() {
		return databaseType;
	}

	public void setDatabaseType(String databaseType) {
		this.databaseType = databaseType;
	}

	public String getCatalogueId() {
		return catalogueId;
	}

	public void setCatalogueId(String catalogueId) {
		this.catalogueId = catalogueId;
	}

	public String getQueryColumnXml() {
		return queryColumnXml;
	}

	public void setQueryColumnXml(String queryColumnXml) {
		this.queryColumnXml = queryColumnXml;
	}

	public String getListColType() {
		return listColType;
	}

	public void setListColType(String listColType) {
		this.listColType = listColType;
	}

	public String getQueryType() {
		return queryType;
	}

	public void setQueryType(String queryType) {
		this.queryType = queryType;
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

	
	
	public String getPromptPageSort() {
		return promptPageSort;
	}

	public void setPromptPageSort(String promptPageSort) {
		this.promptPageSort = promptPageSort;
	}

	public String getPromptPageTitle() {
		return promptPageTitle;
	}

	public void setPromptPageTitle(String promptPageTitle) {
		this.promptPageTitle = promptPageTitle;
	}

	public int getPromptPageId() {
		return promptPageId;
	}

	public void setPromptPageId(int promptPageId) {
		this.promptPageId = promptPageId;
	}

	public int getPromptTypesNt() {
		return promptTypesNt;
	}

	public void setPromptTypesNt(int promptTypesNt) {
		this.promptTypesNt = promptTypesNt;
	}

	public String getPromptTypes() {
		return promptTypes;
	}

	public void setPromptTypes(String promptTypes) {
		this.promptTypes = promptTypes;
	}

	public String getReportContextXML() {
		return reportContextXML;
	}

	public void setReportContextXML(String reportContextXML) {
		this.reportContextXML = reportContextXML;
	}

	public int getTabId() {
		return tabId;
	}

	public void setTabId(int tabId) {
		this.tabId = tabId;
	}

	public int getReportTypeAT() {
		return reportTypeAT;
	}

	public void setReportTypeAT(int reportTypeAT) {
		this.reportTypeAT = reportTypeAT;
	}

	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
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

	public int getPageId() {
		return pageId;
	}

	public void setPageId(int pageId) {
		this.pageId = pageId;
	}

	public String getSessionId() {
		return sessionId;
	}

	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}

	public String getDuplicateSuppression() {
		return duplicateSuppression;
	}

	public void setDuplicateSuppression(String duplicateSuppression) {
		this.duplicateSuppression = duplicateSuppression;
	}

	public String getColDisplayType() {
		return colDisplayType;
	}

	public void setColDisplayType(String colDisplayType) {
		this.colDisplayType = colDisplayType;
	}

	public String getSortType() {
		return sortType;
	}

	public void setSortType(String sortType) {
		this.sortType = sortType;
	}

	public boolean isSubHeaderChecked() {
		return subHeaderChecked;
	}

	public void setSubHeaderChecked(boolean subHeaderChecked) {
		this.subHeaderChecked = subHeaderChecked;
	}

	public boolean isSubTitleChecked() {
		return subTitleChecked;
	}

	public void setSubTitleChecked(boolean subTitleChecked) {
		this.subTitleChecked = subTitleChecked;
	}

	public String getColProperty() {
		return colProperty;
	}

	public void setColProperty(String colProperty) {
		this.colProperty = colProperty;
	}

	public String getListColName() {
		return listColName;
	}

	public void setListColName(String listColName) {
		this.listColName = listColName;
	}
	
	public boolean isGroupByChecked() {
		return groupByChecked;
	}

	public void setGroupByChecked(boolean groupByChecked) {
		this.groupByChecked = groupByChecked;
	}

	public boolean isSubTotalChecked() {
		return subTotalChecked;
	}

	public void setSubTotalChecked(boolean subTotalChecked) {
		this.subTotalChecked = subTotalChecked;
	}

	public String getQueryId() {
		return queryId;
	}

	public void setQueryId(String queryId) {
		this.queryId = queryId;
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
	public String getDatabaseConnectivityDetails() {
		return databaseConnectivityDetails;
	}

	public void setDatabaseConnectivityDetails(String databaseConnectivityDetails) {
		this.databaseConnectivityDetails = databaseConnectivityDetails;
	}

	public String getReportId() {
		return reportId;
	}

	public void setReportId(String reportId) {
		this.reportId = reportId;
	}

	public int getVrdStatusNt() {
		return vrdStatusNt;
	}

	public void setVrdStatusNt(int vrdStatusNt) {
		this.vrdStatusNt = vrdStatusNt;
	}

	public int getVrdStatus() {
		return vrdStatus;
	}

	public void setVrdStatus(int vrdStatus) {
		this.vrdStatus = vrdStatus;
	}

	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}

	public String getReportDescription() {
		return reportDescription;
	}

	public void setReportDescription(String reportDescription) {
		this.reportDescription = reportDescription;
	}

	public String getReportTitle() {
		return reportTitle;
	}

	public void setReportTitle(String reportTitle) {
		this.reportTitle = reportTitle;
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

	public String getPublishAs() {
		return publishAs;
	}

	public void setPublishAs(String publishAs) {
		this.publishAs = publishAs;
	}

	public String getRepCategory() {
		return repCategory;
	}

	public void setRepCategory(String repCategory) {
		this.repCategory = repCategory;
	}

	public String getRepSubCategory() {
		return repSubCategory;
	}

	public void setRepSubCategory(String repSubCategory) {
		this.repSubCategory = repSubCategory;
	}

	public String getObjTagId() {
		return objTagId;
	}

	public void setObjTagId(String objTagId) {
		this.objTagId = objTagId;
	}

	public String getReportPreview() {
		return reportPreview;
	}

	public void setReportPreview(String reportPreview) {
		this.reportPreview = reportPreview;
	}

	public String getPrePublishmentDetail() {
		return prePublishmentDetail;
	}

	public void setPrePublishmentDetail(String prePublishmentDetail) {
		this.prePublishmentDetail = prePublishmentDetail;
	}

	public String getHashVariableScript() {
		return hashVariableScript;
	}

	public void setHashVariableScript(String hashVariableScript) {
		this.hashVariableScript = hashVariableScript;
	}

	public String getDrillDownReportId() {
		return drillDownReportId;
	}

	public void setDrillDownReportId(String drillDownReportId) {
		this.drillDownReportId = drillDownReportId;
	}

	public String getReportCatLink() {
		return reportCatLink;
	}

	public void setReportCatLink(String reportCatLink) {
		this.reportCatLink = reportCatLink;
	}

	public String getReportCategoriesHier() {
		return reportCategoriesHier;
	}

	public void setReportCategoriesHier(String reportCategoriesHier) {
		this.reportCategoriesHier = reportCategoriesHier;
	}

	public String getSingletonXML() {
		return singletonXML;
	}

	public void setSingletonXML(String singletonXML) {
		this.singletonXML = singletonXML;
	}

	public String getDeleteReportCategories() {
		return deleteReportCategories;
	}

	public void setDeleteReportCategories(String deleteReportCategories) {
		this.deleteReportCategories = deleteReportCategories;
	}

	public String getWidgetWidth() {
		return widgetWidth;
	}

	public void setWidgetWidth(String widgetWidth) {
		this.widgetWidth = widgetWidth;
	}

	public String getWidgetHeight() {
		return widgetHeight;
	}

	public void setWidgetHeight(String widgetHeight) {
		this.widgetHeight = widgetHeight;
	}
	
	public boolean isMaskingByChecked() {
		return maskingByChecked;
	}

	public void setMaskingByChecked(boolean maskingByChecked) {
		this.maskingByChecked = maskingByChecked;
	}

	public String getMaskingChar() {
		return maskingChar;
	}

	public void setMaskingChar(String maskingChar) {
		this.maskingChar = maskingChar;
	}

	public String getMaskingType() {
		return maskingType;
	}

	public void setMaskingType(String maskingType) {
		this.maskingType = maskingType;
	}

	public String getMaskingFirstPartial() {
		return maskingFirstPartial;
	}

	public void setMaskingFirstPartial(String maskingFirstPartial) {
		this.maskingFirstPartial = maskingFirstPartial;
	}

	public String getMaskingLastPartial() {
		return maskingLastPartial;
	}

	public void setMaskingLastPartial(String maskingLastPartial) {
		this.maskingLastPartial = maskingLastPartial;
	}

}
