package com.vision.vb;

import java.util.List;

public class VcForQueryReleationsVb extends CommonVb {

	private String catalogId;
	private String fromTableId;
	private String toTableId;
	private int joinTypeNt =0;
	private int joinType = -1;
	private String joinString1;
	private String joinString2;
	private String joinString3;
	private String joinString4;
	private String joinString5;
	private String filterCondition1;
	private String filterCondition2;
	private String filterCondition3;
	private String filterCondition4;
	private String filterCondition5;
	private int vcrStatusNt =0;
	private int vcrStatus = -1;
	private List<RCReleationsVb> children = null;
	
	public List<RCReleationsVb> getChildren() {
		return children;
	}
	public void setChildren(List<RCReleationsVb> children) {
		this.children = children;
	}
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
	public String getJoinString1() {
		return joinString1;
	}
	public void setJoinString1(String joinString1) {
		this.joinString1 = joinString1;
	}
	public String getJoinString2() {
		return joinString2;
	}
	public void setJoinString2(String joinString2) {
		this.joinString2 = joinString2;
	}
	public String getJoinString3() {
		return joinString3;
	}
	public void setJoinString3(String joinString3) {
		this.joinString3 = joinString3;
	}
	public String getJoinString4() {
		return joinString4;
	}
	public void setJoinString4(String joinString4) {
		this.joinString4 = joinString4;
	}
	public String getJoinString5() {
		return joinString5;
	}
	public void setJoinString5(String joinString5) {
		this.joinString5 = joinString5;
	}
	public String getFilterCondition1() {
		return filterCondition1;
	}
	public void setFilterCondition1(String filterCondition1) {
		this.filterCondition1 = filterCondition1;
	}
	public String getFilterCondition2() {
		return filterCondition2;
	}
	public void setFilterCondition2(String filterCondition2) {
		this.filterCondition2 = filterCondition2;
	}
	public String getFilterCondition3() {
		return filterCondition3;
	}
	public void setFilterCondition3(String filterCondition3) {
		this.filterCondition3 = filterCondition3;
	}
	public String getFilterCondition4() {
		return filterCondition4;
	}
	public void setFilterCondition4(String filterCondition4) {
		this.filterCondition4 = filterCondition4;
	}
	public String getFilterCondition5() {
		return filterCondition5;
	}
	public void setFilterCondition5(String filterCondition5) {
		this.filterCondition5 = filterCondition5;
	}
	public int getVcrStatusNt() {
		return vcrStatusNt;
	}
	public void setVcrStatusNt(int vcrStatusNt) {
		this.vcrStatusNt = vcrStatusNt;
	}
	public int getVcrStatus() {
		return vcrStatus;
	}
	public void setVcrStatus(int vcrStatus) {
		this.vcrStatus = vcrStatus;
	}
	
}
