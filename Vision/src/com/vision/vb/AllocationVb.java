package com.vision.vb;

public class AllocationVb extends CommonVb{
	private static final long serialVersionUID = 1L;
	private String	actionId="";
	private boolean sessionDataExists=true;
	private boolean modifiedRecord = true;
	private boolean	recordModified = false;
	private boolean	pagination = true;
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public boolean getSessionDataExists() {
		return sessionDataExists;
	}
	public void setSessionDataExists(boolean sessionDataExists) {
		this.sessionDataExists = sessionDataExists;
	}
	public boolean getModifiedRecord() {
		return modifiedRecord;
	}
	public void setModifiedRecord(boolean modifiedRecord) {
		this.modifiedRecord = modifiedRecord;
	}
	public boolean isRecordModified() {
		return recordModified;
	}
	public void setRecordModified(boolean recordModified) {
		this.recordModified = recordModified;
	}
	public boolean isPagination() {
		return pagination;
	}
	public void setPagination(boolean pagination) {
		this.pagination = pagination;
	}
}
