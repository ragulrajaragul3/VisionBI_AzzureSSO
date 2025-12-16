package com.vision.vb;

import java.util.List;

public class VcForQueryReportVb extends ReportsWriterVb {
	
	private static final long serialVersionUID = 1L;
	private String catalogueId;
	private String userId;
	private String reportName;
	private String queryString;
	private String queryType;
	private int vrdStatusNt = 0;
	private int vrdStatus = -1;
	private List<PromptIdsVb> prompts;
	private Object extraData;
	
	private List<VcForQueryReportFieldsVb> reportFields = null;
	private String vcqdQueryXml = "";
	private Integer baseTableId = null;
	
	private String querySelectString = "";
	private String queryFromString = "";
	private String queryWhereString = "";
	private String queryJoinString = "";
	private String queryGroupString = "";
	private String querySortString = "";
	
	private String hashVariableScript = "";
	
	public String getQueryType() {
		return queryType;
	}
	public void setQueryType(String queryType) {
		this.queryType = queryType;
	}
	public String getCatalogueId() {
		return catalogueId;
	}
	public void setCatalogueId(String catalogueId) {
		this.catalogueId = catalogueId;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getReportName() {
		return reportName;
	}
	public void setReportName(String reportName) {
		this.reportName = reportName;
	}
	public String getQueryString() {
		return queryString;
	}
	public void setQueryString(String queryString) {
		this.queryString = queryString;
	}
	public List<VcForQueryReportFieldsVb> getReportFields() {
		return reportFields;
	}
	public void setReportFields(List<VcForQueryReportFieldsVb> reportFields) {
		this.reportFields = reportFields;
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
	public List<PromptIdsVb> getPrompts() {
		return prompts;
	}
	public void setPrompts(List<PromptIdsVb> prompts) {
		this.prompts = prompts;
	}
	public String getVcqdQueryXml() {
		return vcqdQueryXml;
	}
	public void setVcqdQueryXml(String vcqdQueryXml) {
		this.vcqdQueryXml = vcqdQueryXml;
	}
	public Integer getBaseTableId() {
		return baseTableId;
	}
	public void setBaseTableId(Integer baseTableId) {
		this.baseTableId = baseTableId;
	}
	public Object getExtraData() {
		return extraData;
	}
	public void setExtraData(Object extraData) {
		this.extraData = extraData;
	}
	public String getQuerySelectString() {
		return querySelectString;
	}
	public void setQuerySelectString(String querySelectString) {
		this.querySelectString = querySelectString;
	}
	public String getQueryFromString() {
		return queryFromString;
	}
	public void setQueryFromString(String queryFromString) {
		this.queryFromString = queryFromString;
	}
	public String getQueryWhereString() {
		return queryWhereString;
	}
	public void setQueryWhereString(String queryWhereString) {
		this.queryWhereString = queryWhereString;
	}
	public String getQueryJoinString() {
		return queryJoinString;
	}
	public void setQueryJoinString(String queryJoinString) {
		this.queryJoinString = queryJoinString;
	}
	public String getQueryGroupString() {
		return queryGroupString;
	}
	public void setQueryGroupString(String queryGroupString) {
		this.queryGroupString = queryGroupString;
	}
	public String getQuerySortString() {
		return querySortString;
	}
	public void setQuerySortString(String querySortString) {
		this.querySortString = querySortString;
	}
	public String getHashVariableScript() {
		return hashVariableScript;
	}
	public void setHashVariableScript(String hashVariableScript) {
		this.hashVariableScript = hashVariableScript;
	}
}