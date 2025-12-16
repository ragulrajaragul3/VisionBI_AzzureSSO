package com.vision.vb;

public class MgtValidationErrorsVb {
	
	private String actionId = "";
	private String lineNumber = "1";
	private String year = "";//YEAR - Key Field
	private String mgtReference = "";//MGT_REFERENCE - Key Field
	private String maSequence = "";//MA_SEQUENCE - Key Field
	private String month = "";//MONTH - Key Field
	private String errorType="";
	private String errorDesc="";
	private String severity="";
	private String tableFlag="";
	
	
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMgtReference() {
		return mgtReference;
	}
	public void setMgtReference(String mgtReference) {
		this.mgtReference = mgtReference;
	}
	public String getMaSequence() {
		return maSequence;
	}
	public void setMaSequence(String maSequence) {
		this.maSequence = maSequence;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getErrorType() {
		return errorType;
	}
	public void setErrorType(String errorType) {
		this.errorType = errorType;
	}
	public String getErrorDesc() {
		return errorDesc;
	}
	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}
	public String getSeverity() {
		return severity;
	}
	public void setSeverity(String severity) {
		this.severity = severity;
	}
	public String getTableFlag() {
		return tableFlag;
	}
	public void setTableFlag(String tableFlag) {
		this.tableFlag = tableFlag;
	}
}