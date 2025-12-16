package com.vision.vb;

public class DBPGlMappingsVb extends CommonVb{
	private String	country = "";
	private String	leBook = "";
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	bsGl = "";
	private String plGl	= "";
	private String glEnrichId = "";
	private int	dbpStatusAt = 0;
	private String	dbpStatus = "-1";
	private String	originalValue = ""; 
	private String	originalValueDescription = "";
	private String	correctValue = ""; 
	private int errorCount = 0;
	private String status="";
	private String productDr = "";
	private String productCr = "";
	private String frlLineBsDr = "";
	private String frlLineBsCr = "";
	private String frlLinePlDr = "";
	private String frlLinePlCr = "";
	private String mrlLineDr = "";
	private String mrlLineCr = "";
	private String oucOverride = "";
	private String taxAllowable = "";
	private String bsGlDesc = "";
	private String plGlDesc = "";
	private String frlLineBsDrDes = "";
	private String frlLineBsCrDesc = "";
	private String frlLinePlDrDesc = "";
	private String frlLinePlCrDesc = "";
	private String mrlLineDrDesc = "";
	private String mrlLineCrDesc = "";
	private String productDrDesc = "";
	private String productCrDesc = "";
	private String glEnrichIdDesc = "";
	private String oucOverrideDesc = "";
	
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getProductDr() {
		return productDr;
	}
	public void setProductDr(String productDr) {
		this.productDr = productDr;
	}
	public String getProductCr() {
		return productCr;
	}
	public void setProductCr(String productCr) {
		this.productCr = productCr;
	}
	public String getFrlLineBsDr() {
		return frlLineBsDr;
	}
	public void setFrlLineBsDr(String frlLineBsDr) {
		this.frlLineBsDr = frlLineBsDr;
	}
	public String getFrlLineBsCr() {
		return frlLineBsCr;
	}
	public void setFrlLineBsCr(String frlLineBsCr) {
		this.frlLineBsCr = frlLineBsCr;
	}
	public String getFrlLinePlDr() {
		return frlLinePlDr;
	}
	public void setFrlLinePlDr(String frlLinePlDr) {
		this.frlLinePlDr = frlLinePlDr;
	}
	public String getFrlLinePlCr() {
		return frlLinePlCr;
	}
	public void setFrlLinePlCr(String frlLinePlCr) {
		this.frlLinePlCr = frlLinePlCr;
	}
	public String getMrlLineDr() {
		return mrlLineDr;
	}
	public void setMrlLineDr(String mrlLineDr) {
		this.mrlLineDr = mrlLineDr;
	}
	public String getMrlLineCr() {
		return mrlLineCr;
	}
	public void setMrlLineCr(String mrlLineCr) {
		this.mrlLineCr = mrlLineCr;
	}
	public String getOucOverride() {
		return oucOverride;
	}
	public void setOucOverride(String oucOverride) {
		this.oucOverride = oucOverride;
	}
	public String getTaxAllowable() {
		return taxAllowable;
	}
	public void setTaxAllowable(String taxAllowable) {
		this.taxAllowable = taxAllowable;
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
	public String getFrlLineBsDrDes() {
		return frlLineBsDrDes;
	}
	public void setFrlLineBsDrDes(String frlLineBsDrDes) {
		this.frlLineBsDrDes = frlLineBsDrDes;
	}
	public String getFrlLineBsCrDesc() {
		return frlLineBsCrDesc;
	}
	public void setFrlLineBsCrDesc(String frlLineBsCrDesc) {
		this.frlLineBsCrDesc = frlLineBsCrDesc;
	}
	public String getFrlLinePlDrDesc() {
		return frlLinePlDrDesc;
	}
	public void setFrlLinePlDrDesc(String frlLinePlDrDesc) {
		this.frlLinePlDrDesc = frlLinePlDrDesc;
	}
	public String getFrlLinePlCrDesc() {
		return frlLinePlCrDesc;
	}
	public void setFrlLinePlCrDesc(String frlLinePlCrDesc) {
		this.frlLinePlCrDesc = frlLinePlCrDesc;
	}
	public String getMrlLineDrDesc() {
		return mrlLineDrDesc;
	}
	public void setMrlLineDrDesc(String mrlLineDrDesc) {
		this.mrlLineDrDesc = mrlLineDrDesc;
	}
	public String getMrlLineCrDesc() {
		return mrlLineCrDesc;
	}
	public void setMrlLineCrDesc(String mrlLineCrDesc) {
		this.mrlLineCrDesc = mrlLineCrDesc;
	}
	public String getProductDrDesc() {
		return productDrDesc;
	}
	public void setProductDrDesc(String productDrDesc) {
		this.productDrDesc = productDrDesc;
	}
	public String getProductCrDesc() {
		return productCrDesc;
	}
	public void setProductCrDesc(String productCrDesc) {
		this.productCrDesc = productCrDesc;
	}
	public String getGlEnrichIdDesc() {
		return glEnrichIdDesc;
	}
	public void setGlEnrichIdDesc(String glEnrichIdDesc) {
		this.glEnrichIdDesc = glEnrichIdDesc;
	}
	public String getOucOverrideDesc() {
		return oucOverrideDesc;
	}
	public void setOucOverrideDesc(String oucOverrideDesc) {
		this.oucOverrideDesc = oucOverrideDesc;
	}	
}
