package com.vision.vb;

public class DBPHeadCountMappingsVb extends CommonVb{
	private String errorCode = "";
	private String errorDescription = "";
	private int    	headCountType = 0;
	private int 	jobGroup = 0;
	private int 	dbpStatusAt = 0;
	private String 	dbpStatus = "";
	private String 	originalValue = "";
	private String 	originalValueDescription = "";
	private String 	correctValue = "";
	private int 	errorCount = 0;
	private String 	mrlLine="";
	private String 	frlLine="";
	private int 	headcountMappingsStatusNt=0;
	private int 	headcountMappingsStatus=-1;
	private String 	frlLineDesc="";
	private String 	mrlLineDesc="";
	
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public int getHeadCountType() {
		return headCountType;
	}
	public void setHeadCountType(int headCountType) {
		this.headCountType = headCountType;
	}
	public int getJobGroup() {
		return jobGroup;
	}
	public void setJobGroup(int jobGroup) {
		this.jobGroup = jobGroup;
	}
	public int getDbpStatusAt() {
		return dbpStatusAt;
	}
	public void setDbpStatusAt(int dbpStatusAt) {
		this.dbpStatusAt = dbpStatusAt;
	}
	public String getDbpStatus() {
		return dbpStatus;
	}
	public void setDbpStatus(String dbpStatus) {
		this.dbpStatus = dbpStatus;
	}
	public String getOriginalValue() {
		return originalValue;
	}
	public void setOriginalValue(String originalValue) {
		this.originalValue = originalValue;
	}
	public String getOriginalValueDescription() {
		return originalValueDescription;
	}
	public void setOriginalValueDescription(String originalValueDescription) {
		this.originalValueDescription = originalValueDescription;
	}
	public String getCorrectValue() {
		return correctValue;
	}
	public void setCorrectValue(String correctValue) {
		this.correctValue = correctValue;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getFrlLine() {
		return frlLine;
	}
	public void setFrlLine(String frlLine) {
		this.frlLine = frlLine;
	}
	public int getHeadcountMappingsStatusNt() {
		return headcountMappingsStatusNt;
	}
	public void setHeadcountMappingsStatusNt(int headcountMappingsStatusNt) {
		this.headcountMappingsStatusNt = headcountMappingsStatusNt;
	}
	public int getHeadcountMappingsStatus() {
		return headcountMappingsStatus;
	}
	public void setHeadcountMappingsStatus(int headcountMappingsStatus) {
		this.headcountMappingsStatus = headcountMappingsStatus;
	}
	public String getFrlLineDesc() {
		return frlLineDesc;
	}
	public void setFrlLineDesc(String frlLineDesc) {
		this.frlLineDesc = frlLineDesc;
	}
	public String getMrlLineDesc() {
		return mrlLineDesc;
	}
	public void setMrlLineDesc(String mrlLineDesc) {
		this.mrlLineDesc = mrlLineDesc;
	}

}
