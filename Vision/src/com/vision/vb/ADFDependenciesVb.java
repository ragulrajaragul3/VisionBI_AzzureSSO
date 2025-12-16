package com.vision.vb;

public class ADFDependenciesVb extends CommonVb {

	private static final long serialVersionUID = 1410935578921368062L;
	private String templateName = "";
	private String waitTime = "";
	private String dependentTemplate = "";
	private int dependencyTypeAt = 208;
	private String dependencyType = "-1";
	private int errorTypeAt = 209;
	private String errorType = "-1";
	private int adfDepStatusNt = 1;
	private int adfDepStatus = -1;
	public String getTemplateName() {
		return templateName;
	}
	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}
	public String getWaitTime() {
		return waitTime;
	}
	public void setWaitTime(String waitTime) {
		this.waitTime = waitTime;
	}
	public String getDependentTemplate() {
		return dependentTemplate;
	}
	public void setDependentTemplate(String dependentTemplate) {
		this.dependentTemplate = dependentTemplate;
	}
	public int getDependencyTypeAt() {
		return dependencyTypeAt;
	}
	public void setDependencyTypeAt(int dependencyTypeAt) {
		this.dependencyTypeAt = dependencyTypeAt;
	}
	public String getDependencyType() {
		return dependencyType;
	}
	public void setDependencyType(String dependencyType) {
		this.dependencyType = dependencyType;
	}
	public int getErrorTypeAt() {
		return errorTypeAt;
	}
	public void setErrorTypeAt(int errorTypeAt) {
		this.errorTypeAt = errorTypeAt;
	}
	public String getErrorType() {
		return errorType;
	}
	public void setErrorType(String errorType) {
		this.errorType = errorType;
	}
	public int getAdfDepStatusNt() {
		return adfDepStatusNt;
	}
	public void setAdfDepStatusNt(int adfDepStatusNt) {
		this.adfDepStatusNt = adfDepStatusNt;
	}
	public int getAdfDepStatus() {
		return adfDepStatus;
	}
	public void setAdfDepStatus(int adfDepStatus) {
		this.adfDepStatus = adfDepStatus;
	}
}
