package com.vision.vb;

public class CurrencyConversionVb extends CommonVb {
	private String	country = "";
	private String	leBook = "";
	private String	currency = "";
	private String	externalCcy = "";
	private int	ccyConvStatusNt =  0;
	private int	ccyConvStatus =  -1;
	private String leBookDesc = "";
	
	public String getLeBookDesc() {
		return leBookDesc;
	}
	public void setLeBookDesc(String leBookDesc) {
		this.leBookDesc = leBookDesc;
	}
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getExternalCcy() {
		return externalCcy;
	}
	public void setExternalCcy(String externalCcy) {
		this.externalCcy = externalCcy;
	}
	public int getCcyConvStatusNt() {
		return ccyConvStatusNt;
	}
	public void setCcyConvStatusNt(int ccyConvStatusNt) {
		this.ccyConvStatusNt = ccyConvStatusNt;
	}
	public int getCcyConvStatus() {
		return ccyConvStatus;
	}
	public void setCcyConvStatus(int ccyConvStatus) {
		this.ccyConvStatus = ccyConvStatus;
	}	

}
