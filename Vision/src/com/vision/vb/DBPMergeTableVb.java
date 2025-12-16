package com.vision.vb;

public class DBPMergeTableVb extends CommonVb{
	private String	country = "";
	private String	leBook = "";
	private String	drCrMapping = "";
	private String	bsGl = "";
	private String	plGlStart = "";
	private String	plGlEnd = "";
	private String  bsGLDesc = "";
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	dateLastModified = "";
	private String	dateCreation = "";
	private String	dbpStatus = "";
	private String	dbpStatusDescription = "";
	private String	originalvalue = ""; 
	private String	originalvalueDescription = "";
	private String	correctvalue = "";
	private String	recordexist ="N";
	private String status ="";
	private int	accrualStatusNt = 0;
	private int	accrualStatus = -1;
	private int	sequenceMt = 0;
	private int	mergeStatusNt = 0;
	private int	mergeStatus = -1;
	private int errorCount = 0;
	private String  plGlStartDesc="";
	private String  plGlEndDesc="";
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getDrCrMapping() {
		return drCrMapping;
	}
	public void setDrCrMapping(String drCrMapping) {
		this.drCrMapping = drCrMapping;
	}
	public String getBsGl() {
		return bsGl;
	}
	public void setBsGl(String bsGl) {
		this.bsGl = bsGl;
	}
	public String getPlGlStart() {
		return plGlStart;
	}
	public void setPlGlStart(String plGlStart) {
		this.plGlStart = plGlStart;
	}
	public String getPlGlEnd() {
		return plGlEnd;
	}
	public void setPlGlEnd(String plGlEnd) {
		this.plGlEnd = plGlEnd;
	}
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
	public String getDateLastModified() {
		return dateLastModified;
	}
	public void setDateLastModified(String dateLastModified) {
		this.dateLastModified = dateLastModified;
	}
	public String getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(String dateCreation) {
		this.dateCreation = dateCreation;
	}
	public String getDbpStatus() {
		return dbpStatus;
	}
	public void setDbpStatus(String dbpStatus) {
		this.dbpStatus = dbpStatus;
	}
	public String getDbpStatusDescription() {
		return dbpStatusDescription;
	}
	public void setDbpStatusDescription(String dbpStatusDescription) {
		this.dbpStatusDescription = dbpStatusDescription;
	}
	public String getOriginalvalue() {
		return originalvalue;
	}
	public void setOriginalvalue(String originalvalue) {
		this.originalvalue = originalvalue;
	}
	public String getOriginalvalueDescription() {
		return originalvalueDescription;
	}
	public void setOriginalvalueDescription(String originalvalueDescription) {
		this.originalvalueDescription = originalvalueDescription;
	}
	public String getCorrectvalue() {
		return correctvalue;
	}
	public void setCorrectvalue(String correctvalue) {
		this.correctvalue = correctvalue;
	}
	public String getRecordexist() {
		return recordexist;
	}
	public void setRecordexist(String recordexist) {
		this.recordexist = recordexist;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getAccrualStatusNt() {
		return accrualStatusNt;
	}
	public void setAccrualStatusNt(int accrualStatusNt) {
		this.accrualStatusNt = accrualStatusNt;
	}
	public int getAccrualStatus() {
		return accrualStatus;
	}
	public void setAccrualStatus(int accrualStatus) {
		this.accrualStatus = accrualStatus;
	}
	public int getSequenceMt() {
		return sequenceMt;
	}
	public void setSequenceMt(int sequenceMt) {
		this.sequenceMt = sequenceMt;
	}
	public int getMergeStatusNt() {
		return mergeStatusNt;
	}
	public void setMergeStatusNt(int mergeStatusNt) {
		this.mergeStatusNt = mergeStatusNt;
	}
	public int getMergeStatus() {
		return mergeStatus;
	}
	public void setMergeStatus(int mergeStatus) {
		this.mergeStatus = mergeStatus;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getBsGLDesc() {
		return bsGLDesc;
	}
	public void setBsGLDesc(String bsGLDesc) {
		this.bsGLDesc = bsGLDesc;
	}
	public String getPlGlStartDesc() {
		return plGlStartDesc;
	}
	public void setPlGlStartDesc(String plGlStartDesc) {
		this.plGlStartDesc = plGlStartDesc;
	}
	public String getPlGlEndDesc() {
		return plGlEndDesc;
	}
	public void setPlGlEndDesc(String plGlEndDesc) {
		this.plGlEndDesc = plGlEndDesc;
	}
}
