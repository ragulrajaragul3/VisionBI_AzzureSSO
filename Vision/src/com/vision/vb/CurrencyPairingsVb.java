package com.vision.vb;

public class CurrencyPairingsVb extends CommonVb{
	private String	foreignCcy = "";
	private String	localCcy = "";
	private String	effectiveDate = "";
	private String	ccyConversion = "-1";
	private String	quotation =  "-1";
	private int	ccyPairStatusNt =  0;
	private int	ccyPairStatus =  -1;
	private String currencyDesc = "";
	
	public String getForeignCcy() {
		return foreignCcy;
	}
	public void setForeignCcy(String foreignCcy) {
		this.foreignCcy = foreignCcy;
	}
	public String getLocalCcy() {
		return localCcy;
	}
	public void setLocalCcy(String localCcy) {
		this.localCcy = localCcy;
	}
	public String getEffectiveDate() {
		return effectiveDate;
	}
	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	public String getCcyConversion() {
		return ccyConversion;
	}
	public void setCcyConversion(String ccyConversion) {
		this.ccyConversion = ccyConversion;
	}
	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	public int getCcyPairStatusNt() {
		return ccyPairStatusNt;
	}
	public void setCcyPairStatusNt(int ccyPairStatusNt) {
		this.ccyPairStatusNt = ccyPairStatusNt;
	}
	public int getCcyPairStatus() {
		return ccyPairStatus;
	}
	public void setCcyPairStatus(int ccyPairStatus) {
		this.ccyPairStatus = ccyPairStatus;
	}
	public String getCurrencyDesc() {
		return currencyDesc;
	}
	public void setCurrencyDesc(String currencyDesc) {
		this.currencyDesc = currencyDesc;
	}

}
