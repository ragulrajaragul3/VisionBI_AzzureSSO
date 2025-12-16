package com.vision.vb;

public class PeriodControlsVb extends CommonVb{

	private static final long serialVersionUID = -4338110851384420604L;
	private int year = 0;
	private int month = 0;
	private String globalTaxRate = "";
	private int noOfDays = 0;
	private String capitalPoolRate =  "";
	private String reportingDate = "";
	private String pcRate1 = "";
	private String pcRate2 = "";
	private String pcRate3 = "";
	private String pcField4 = "";
	private String pcField5 = "";
	private int pcStatusNt = 1;
	private int pcStatus = -1;
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public int getMonth() {
		return month;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	public String getGlobalTaxRate() {
		return globalTaxRate;
	}
	public void setGlobalTaxRate(String globalTaxRate) {
		this.globalTaxRate = globalTaxRate;
	}
	public int getNoOfDays() {
		return noOfDays;
	}
	public void setNoOfDays(int noOfDays) {
		this.noOfDays = noOfDays;
	}
	public String getCapitalPoolRate() {
		return capitalPoolRate;
	}
	public void setCapitalPoolRate(String capitalPoolRate) {
		this.capitalPoolRate = capitalPoolRate;
	}
	public String getReportingDate() {
		return reportingDate;
	}
	public void setReportingDate(String reportingDate) {
		this.reportingDate = reportingDate;
	}
	public String getPcRate1() {
		return pcRate1;
	}
	public void setPcRate1(String pcRate1) {
		this.pcRate1 = pcRate1;
	}
	public String getPcRate2() {
		return pcRate2;
	}
	public void setPcRate2(String pcRate2) {
		this.pcRate2 = pcRate2;
	}
	public String getPcRate3() {
		return pcRate3;
	}
	public void setPcRate3(String pcRate3) {
		this.pcRate3 = pcRate3;
	}
	public String getPcField4() {
		return pcField4;
	}
	public void setPcField4(String pcField4) {
		this.pcField4 = pcField4;
	}
	public String getPcField5() {
		return pcField5;
	}
	public void setPcField5(String pcField5) {
		this.pcField5 = pcField5;
	}
	public int getPcStatusNt() {
		return pcStatusNt;
	}
	public void setPcStatusNt(int pcStatusNt) {
		this.pcStatusNt = pcStatusNt;
	}
	public int getPcStatus() {
		return pcStatus;
	}
	public void setPcStatus(int pcStatus) {
		this.pcStatus = pcStatus;
	}
}
