package com.vision.vb;

public class DBPCustomerEnrichMappingsVb extends CommonVb{
	private String 	country = "";
	private String 	leBook = "";
	private String 	errorCode = "";
	private String 	errorDescription = "";
	private int 	sourceId  = 0;
	private String 	dealType = "";
	private String 	dealSubType = "";
	private String 	bsGl = "";
	private String 	plGl = "";
	private String 	glEnrichId = "";
	private int		dbpStatusAt  = 0;
	private String 	dbpStatus  = "-1";
	private String 	originalValue = "";
	private String 	originalValueDescription = "";
	private String 	correctValue = "";
	private int		errorCount  = 0;
	private	String	customerId="";
	private	String	contractId="";
	private	String	visionOuc="";
	private	int		visionSbuAt =0;
	private	String	visionSbu="-1";
	private	String	accountOfficer="";
	private	int		recordTypeNt =0;
	private	int		recordType=-1;
	private	String	poolCode="";
	private	int		customerEmStatusNt =0;
	private	int		customerEmStatus =-1;
	private	String	bsGlDesc="";
	private	String	plGlDesc="";
	private	String	glEnrichIdDesc="";
	private	String	poolCodeDesc="";
	private	String	customerName="";
	private	String	visionOucDesc="";
	private	String	aoName="";
	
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
	public int getSourceId() {
		return sourceId;
	}
	public void setSourceId(int sourceId) {
		this.sourceId = sourceId;
	}
	public String getDealType() {
		return dealType;
	}
	public void setDealType(String dealType) {
		this.dealType = dealType;
	}
	public String getDealSubType() {
		return dealSubType;
	}
	public void setDealSubType(String dealSubType) {
		this.dealSubType = dealSubType;
	}
	public String getBsGl() {
		return bsGl;
	}
	public void setBsGl(String bsGl) {
		this.bsGl = bsGl;
	}
	public String getPlGl() {
		return plGl;
	}
	public void setPlGl(String plGl) {
		this.plGl = plGl;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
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
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public int getVisionSbuAt() {
		return visionSbuAt;
	}
	public void setVisionSbuAt(int visionSbuAt) {
		this.visionSbuAt = visionSbuAt;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
	}
	public int getRecordTypeNt() {
		return recordTypeNt;
	}
	public void setRecordTypeNt(int recordTypeNt) {
		this.recordTypeNt = recordTypeNt;
	}
	public int getRecordType() {
		return recordType;
	}
	public void setRecordType(int recordType) {
		this.recordType = recordType;
	}
	public String getPoolCode() {
		return poolCode;
	}
	public void setPoolCode(String poolCode) {
		this.poolCode = poolCode;
	}
	public int getCustomerEmStatusNt() {
		return customerEmStatusNt;
	}
	public void setCustomerEmStatusNt(int customerEmStatusNt) {
		this.customerEmStatusNt = customerEmStatusNt;
	}
	public int getCustomerEmStatus() {
		return customerEmStatus;
	}
	public void setCustomerEmStatus(int customerEmStatus) {
		this.customerEmStatus = customerEmStatus;
	}
	public String getBsGlDesc() {
		return bsGlDesc;
	}
	public void setBsGlDesc(String bsGlDesc) {
		this.bsGlDesc = bsGlDesc;
	}
	public String getPlGlDesc() {
		return plGlDesc;
	}
	public void setPlGlDesc(String plGlDesc) {
		this.plGlDesc = plGlDesc;
	}
	public String getGlEnrichIdDesc() {
		return glEnrichIdDesc;
	}
	public void setGlEnrichIdDesc(String glEnrichIdDesc) {
		this.glEnrichIdDesc = glEnrichIdDesc;
	}
	public String getPoolCodeDesc() {
		return poolCodeDesc;
	}
	public void setPoolCodeDesc(String poolCodeDesc) {
		this.poolCodeDesc = poolCodeDesc;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public String getAoName() {
		return aoName;
	}
	public void setAoName(String aoName) {
		this.aoName = aoName;
	}
}
