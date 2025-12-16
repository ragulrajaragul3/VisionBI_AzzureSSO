package com.vision.vb;


public class PlanningLinesVb extends CommonVb{
	
	private static final long serialVersionUID = 1410935578921368062L;
	private String year = "";
	private int dataSourceAt = 0;
	private String dataSource = "";
	private String tabSequence = "";
	private String mrlAttributeLevel = "-1";
	private String mrlAttribute = "";
	private int plStatusNt = 0;
	private int plStatus = 0;
	private String sessionId = "";
	private boolean recordForDel = false;
	private boolean approveRecord = false; 
	private boolean modifyed = false;
	
	public String getYear() {
		return year; 
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getDataSourceAt() {
		return dataSourceAt;
	}
	public void setDataSourceAt(int dataSourceAt) {
		this.dataSourceAt = dataSourceAt;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getTabSequence() {
		return tabSequence;
	}
	public void setTabSequence(String tabSequence) {
		this.tabSequence = tabSequence;
	}
	public String getMrlAttributeLevel() {
		return mrlAttributeLevel;
	}
	public void setMrlAttributeLevel(String mrlAttributeLevel) {
		this.mrlAttributeLevel = mrlAttributeLevel;
	}
	public String getMrlAttribute() {
		return mrlAttribute;
	}
	public void setMrlAttribute(String mrlAttribute) {
		this.mrlAttribute = mrlAttribute;
	}
	public int getPlStatusNt() {
		return plStatusNt;
	}
	public void setPlStatusNt(int plStatusNt) {
		this.plStatusNt = plStatusNt;
	}
	public int getPlStatus() {
		return plStatus;
	}
	public void setPlStatus(int plStatus) {
		this.plStatus = plStatus;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public boolean isRecordForDel() {
		return recordForDel;
	}
	public void setRecordForDel(boolean recordForDel) {
		this.recordForDel = recordForDel;
	}
	public boolean isApproveRecord() {
		return approveRecord;
	}
	public void setApproveRecord(boolean approveRecord) {
		this.approveRecord = approveRecord;
	}
	public boolean isModifyed() {
		return modifyed;
	}
	public void setModifyed(boolean modifyed) {
		this.modifyed = modifyed;
	}
}