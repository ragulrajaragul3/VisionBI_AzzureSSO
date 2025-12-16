package com.vision.vb;

public class PlanningOucVb extends CommonVb{
	
	private static final long serialVersionUID = 1410935578921368062L;
	private String year = "";
	private int dataSourceAt = 0;
	private String dataSource = "";
	private String visionOuc = "";
	private int poStatusNt = 0;
	private int poStatus = -1;
	public int planningStatusNt = 0;
	public int planningStatus = 0;
	public String planningMaker = "";
	public String planningVerifier = "";
	public String planningDateLastModified = "";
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
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public int getPoStatusNt() {
		return poStatusNt;
	}
	public void setPoStatusNt(int statusNt) {
		poStatusNt = statusNt;
	}
	public int getPoStatus() {
		return poStatus;
	}
	public void setPoStatus(int status) {
		poStatus = status;
	}
	public int getPlanningStatusNt() {
		return planningStatusNt;
	}
	public void setPlanningStatusNt(int planningStatusNt) {
		this.planningStatusNt = planningStatusNt;
	}
	public int getPlanningStatus() {
		return planningStatus;
	}
	public void setPlanningStatus(int planningStatus) {
		this.planningStatus = planningStatus;
	}
	public String getPlanningMaker() {
		return planningMaker;
	}
	public void setPlanningMaker(String planningMaker) {
		this.planningMaker = planningMaker;
	}
	public String getPlanningVerifier() {
		return planningVerifier;
	}
	public void setPlanningVerifier(String planningVerifier) {
		this.planningVerifier = planningVerifier;
	}
	public String getPlanningDateLastModified() {
		return planningDateLastModified;
	}
	public void setPlanningDateLastModified(String planningDateLastModified) {
		this.planningDateLastModified = planningDateLastModified;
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