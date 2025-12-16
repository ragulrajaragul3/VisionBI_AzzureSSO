package com.vision.vb;

public class CurrencyRatesMonthlyVb extends CommonVb{
	private int	dataSourceAt =  0;
	private String	dataSource = "";
	private String	year =  "";
	private String	month = "";
	private String	country = "";
	private String	leBook = "";
	private String	currency = "";
	private String	washRate =  "";
	private int	ccyRateStatusNt =  0;
	private int	ccyRateStatus =  -1; 

	public int getDataSourceAt() {
		return dataSourceAt;
	}
	public void setDataSourceAt(int dataSourceAt) {
		this.dataSourceAt = dataSourceAt;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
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
	public String getWashRate() {
		return washRate;
	}
	public void setWashRate(String washRate) {
		this.washRate = washRate;
	}
	public int getCcyRateStatusNt() {
		return ccyRateStatusNt;
	}
	public void setCcyRateStatusNt(int ccyRateStatusNt) {
		this.ccyRateStatusNt = ccyRateStatusNt;
	}
	public int getCcyRateStatus() {
		return ccyRateStatus;
	}
	public void setCcyRateStatus(int ccyRateStatus) {
		this.ccyRateStatus = ccyRateStatus;
	}

}
