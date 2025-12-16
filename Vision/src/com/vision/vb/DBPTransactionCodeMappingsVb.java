package com.vision.vb;

public class DBPTransactionCodeMappingsVb extends CommonVb{
	private	String country = "";
	private	String leBook = "";
	private	String errorCode = "";
	private	String errorDescription = "";
	private	String transactionCodeGroup = "";
	private	int dbpStatusAt = 0;
	private	String dbpStatus = "-1";
	private	String originalValue = "";
	private	String originalValueDescription = "";
	private String correctValue = "";
	private	int errorCount = 0;
	private	String	glEnrichId="";
	private	String	glEnrichIdDesc="";
	private	String	taxAllowable="";
	private	String	currency="";
	private	String	mrlLineDr="";
	private	String	mrlLineDrDesc="";
	private	String	mrlLineCr="";
	private	String	mrlLineCrDesc="";
	private	String	product="";
	private	String	productDesc="";
	private	String	processOuc="";
	private	String	processOucDesc="";
	private	String	oucOverride="";
	private	String	oucOverrideDesc="";
	private	int	transCodeMappingsStatusNt=0;
	private	int	transCodeMappingsStatus=-1;
	private	String transactionCodeGroupDesc = "";
	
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
	public String getTransactionCodeGroup() {
		return transactionCodeGroup;
	}
	public void setTransactionCodeGroup(String transactionCodeGroup) {
		this.transactionCodeGroup = transactionCodeGroup;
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
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getGlEnrichIdDesc() {
		return glEnrichIdDesc;
	}
	public void setGlEnrichIdDesc(String glEnrichIdDesc) {
		this.glEnrichIdDesc = glEnrichIdDesc;
	}
	public String getTaxAllowable() {
		return taxAllowable;
	}
	public void setTaxAllowable(String taxAllowable) {
		this.taxAllowable = taxAllowable;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getMrlLineDr() {
		return mrlLineDr;
	}
	public void setMrlLineDr(String mrlLineDr) {
		this.mrlLineDr = mrlLineDr;
	}
	public String getMrlLineDrDesc() {
		return mrlLineDrDesc;
	}
	public void setMrlLineDrDesc(String mrlLineDrDesc) {
		this.mrlLineDrDesc = mrlLineDrDesc;
	}
	public String getMrlLineCr() {
		return mrlLineCr;
	}
	public void setMrlLineCr(String mrlLineCr) {
		this.mrlLineCr = mrlLineCr;
	}
	public String getMrlLineCrDesc() {
		return mrlLineCrDesc;
	}
	public void setMrlLineCrDesc(String mrlLineCrDesc) {
		this.mrlLineCrDesc = mrlLineCrDesc;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getProductDesc() {
		return productDesc;
	}
	public void setProductDesc(String productDesc) {
		this.productDesc = productDesc;
	}
	public String getProcessOuc() {
		return processOuc;
	}
	public void setProcessOuc(String processOuc) {
		this.processOuc = processOuc;
	}
	public String getProcessOucDesc() {
		return processOucDesc;
	}
	public void setProcessOucDesc(String processOucDesc) {
		this.processOucDesc = processOucDesc;
	}
	public String getOucOverride() {
		return oucOverride;
	}
	public void setOucOverride(String oucOverride) {
		this.oucOverride = oucOverride;
	}
	public String getOucOverrideDesc() {
		return oucOverrideDesc;
	}
	public void setOucOverrideDesc(String oucOverrideDesc) {
		this.oucOverrideDesc = oucOverrideDesc;
	}
	public int getTransCodeMappingsStatusNt() {
		return transCodeMappingsStatusNt;
	}
	public void setTransCodeMappingsStatusNt(int transCodeMappingsStatusNt) {
		this.transCodeMappingsStatusNt = transCodeMappingsStatusNt;
	}
	public int getTransCodeMappingsStatus() {
		return transCodeMappingsStatus;
	}
	public void setTransCodeMappingsStatus(int transCodeMappingsStatus) {
		this.transCodeMappingsStatus = transCodeMappingsStatus;
	}
	public String getTransactionCodeGroupDesc() {
		return transactionCodeGroupDesc;
	}
	public void setTransactionCodeGroupDesc(String transactionCodeGroupDesc) {
		this.transactionCodeGroupDesc = transactionCodeGroupDesc;
	}
}
