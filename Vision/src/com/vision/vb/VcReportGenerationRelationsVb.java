package com.vision.vb;

public class VcReportGenerationRelationsVb extends CommonVb{

	private String catalogId = "";
	private String fromTableId = "";
	private String toTableId = "";
	private String joinTypeNt = "";
	private String joinType = "";
	private String joinString = "";
	private String filterCondition = "";
	private String vcrStatus = "";
	private String networkLink = "";
	private boolean isDirectRelation = false;
	
	public String getCatalogId() {
		return catalogId;
	}
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	public String getFromTableId() {
		return fromTableId;
	}
	public void setFromTableId(String fromTableId) {
		this.fromTableId = fromTableId;
	}
	public String getToTableId() {
		return toTableId;
	}
	public void setToTableId(String toTableId) {
		this.toTableId = toTableId;
	}
	public String getJoinTypeNt() {
		return joinTypeNt;
	}
	public void setJoinTypeNt(String joinTypeNt) {
		this.joinTypeNt = joinTypeNt;
	}
	public String getJoinType() {
		return joinType;
	}
	public void setJoinType(String joinType) {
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
	public String getVcrStatus() {
		return vcrStatus;
	}
	public void setVcrStatus(String vcrStatus) {
		this.vcrStatus = vcrStatus;
	}
	public String getNetworkLink() {
		return networkLink;
	}
	public void setNetworkLink(String networkLink) {
		this.networkLink = networkLink;
	}
	public boolean isDirectRelation() {
		return isDirectRelation;
	}
	public void setDirectRelation(boolean isDirectRelation) {
		this.isDirectRelation = isDirectRelation;
	}	
}