package com.vision.vb;

public class LegalVehicleRatesVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private String	legalVehicle = "";
	private int	dataSourceAt = 0;
	private String	dataSource =  "";
	private String	year = "";
	private String	month = "-1";
	private String	businessTaxRate = "";
	private String	fxRate = "";
	private String	rate1 = "";
	private String	rate2 = "";
	private int	lvRateStatusNt = 0;
	private int	lvRateStatus = -1;
	private String lvDescription = "";
	public String getLegalVehicle() {
		return legalVehicle;
	}
	public void setLegalVehicle(String legalVehicle) {
		this.legalVehicle = legalVehicle;
	}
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
	public String getBusinessTaxRate() {
		return businessTaxRate;
	}
	public void setBusinessTaxRate(String businessTaxRate) {
		this.businessTaxRate = businessTaxRate;
	}
	public String getFxRate() {
		return fxRate;
	}
	public void setFxRate(String fxRate) {
		this.fxRate = fxRate;
	}
	public String getRate1() {
		return rate1;
	}
	public void setRate1(String rate1) {
		this.rate1 = rate1;
	}
	public String getRate2() {
		return rate2;
	}
	public void setRate2(String rate2) {
		this.rate2 = rate2;
	}
	public int getLvRateStatusNt() {
		return lvRateStatusNt;
	}
	public void setLvRateStatusNt(int lvRateStatusNt) {
		this.lvRateStatusNt = lvRateStatusNt;
	}
	public int getLvRateStatus() {
		return lvRateStatus;
	}
	public void setLvRateStatus(int lvRateStatus) {
		this.lvRateStatus = lvRateStatus;
	}
	public String getLvDescription() {
		return lvDescription;
	}
	public void setLvDescription(String lvDescription) {
		this.lvDescription = lvDescription;
	}
}
