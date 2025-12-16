package com.vision.vb;

public class DBPProductRemapsVb extends CommonVb{
	private String	glProduct = "";
	private String	oucProduct = "";
	private String	product = "";
	private int		dbpStatusAt =  0;	
	private String	dbpStatus =  "-1";
	private String	originalValue =  ""; 
	private String	originalValueDescription =  "";
	private String	correctValue =  ""; 
	private String  glDesc = "";
	private String  businessGroupDesc = "";
	private String  productDesc = "";
	private String	errorCode =  "";
	private String	errorDescription =  "";
	private int  errorCount = 0 ; 
	private int 	status = 0;
	public String getGlProduct() {
		return glProduct;
	}
	public void setGlProduct(String glProduct) {
		this.glProduct = glProduct;
	}
	public String getOucProduct() {
		return oucProduct;
	}
	public void setOucProduct(String oucProduct) {
		this.oucProduct = oucProduct;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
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
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getGlDesc() {
		return glDesc;
	}
	public void setGlDesc(String glDesc) {
		this.glDesc = glDesc;
	}
	public String getBusinessGroupDesc() {
		return businessGroupDesc;
	}
	public void setBusinessGroupDesc(String businessGroupDesc) {
		this.businessGroupDesc = businessGroupDesc;
	}
	public String getProductDesc() {
		return productDesc;
	}
	public void setProductDesc(String productDesc) {
		this.productDesc = productDesc;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
}
