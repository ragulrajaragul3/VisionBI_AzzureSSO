package com.vision.vb;

public class MgtHeadersResultVb {
	
	private String status = "";//Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	private String category = "";//Category (T-Trigger error,V-Validation Error)
	private String errorMsg = "";//Error Message
	private int successCnt = 0;//Success Count
	private int failureCnt = 0; //Failure Count
	private String actionId = "";
	private String action = "";
	
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public int getSuccessCnt() {
		return successCnt;
	}
	public void setSuccessCnt(int successCnt) {
		this.successCnt = successCnt;
	}
	public int getFailureCnt() {
		return failureCnt;
	}
	public void setFailureCnt(int failureCnt) {
		this.failureCnt = failureCnt;
	}
}