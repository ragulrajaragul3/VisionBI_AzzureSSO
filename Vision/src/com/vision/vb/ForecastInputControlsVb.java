package com.vision.vb;

public class ForecastInputControlsVb extends CommonVb{
	private String	year               =  "";
	private int	dataSourceAt           =  0;
	private String	dataSource         = "";
	private String	cutOfDate          = "";
	private String	earliestMonth      =  "";
	private String	sourceYear             = "";
	private String	sourceDataSource   = "";
	private int	forecastInputStatusNt  =  0;
	private int	forecastInputStatus    =  -1;
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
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
	public String getCutOfDate() {
		return cutOfDate;
	}
	public void setCutOfDate(String cutOfDate) {
		this.cutOfDate = cutOfDate;
	}
	public String getEarliestMonth() {
		return earliestMonth;
	}
	public void setEarliestMonth(String earliestMonth) {
		this.earliestMonth = earliestMonth;
	}
	public String getSourceYear() {
		return sourceYear;
	}
	public void setSourceYear(String sourceYear) {
		this.sourceYear = sourceYear;
	}
	public String getSourceDataSource() {
		return sourceDataSource;
	}
	public void setSourceDataSource(String sourceDataSource) {
		this.sourceDataSource = sourceDataSource;
	}
	public int getForecastInputStatusNt() {
		return forecastInputStatusNt;
	}
	public void setForecastInputStatusNt(int forecastInputStatusNt) {
		this.forecastInputStatusNt = forecastInputStatusNt;
	}
	public int getForecastInputStatus() {
		return forecastInputStatus;
	}
	public void setForecastInputStatus(int forecastInputStatus) {
		this.forecastInputStatus = forecastInputStatus;
	}

}
