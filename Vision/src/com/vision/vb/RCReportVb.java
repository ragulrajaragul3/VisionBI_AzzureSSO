package com.vision.vb;

import java.util.List;

public class RCReportVb extends ReportsWriterVb {
	
	private static final long serialVersionUID = 1L;
	private String catalogueId;
	private String userId;
	private String reportName;
	private String queryString;
	private String queryType;
	private int vrdStatusNt = 0;
	private int vrdStatus = -1;
	private List<PromptIdsVb> prompts;
	
	private String replaceQueryString;
	
	
	List<RCReportFieldsVb> reportFields = null;
	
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
	public List<RCReportFieldsVb> getReportFields() {
		return reportFields;
	}
	public void setReportFields(List<RCReportFieldsVb> reportFields) {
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
	public String getReplaceQueryString() {
		return replaceQueryString;
	}
	public void setReplaceQueryString(String replaceQueryString) {
		this.replaceQueryString = replaceQueryString;
	}
}