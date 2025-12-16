package com.vision.vb;

public class AllocationUnitCostChangesVb extends AllocationVb{
	private static final long serialVersionUID = -8990828764876897228L;
	private String	year="";
	private String	allocationSequence="";
	private int		dataSourceAt=0;
	private String	dataSource="-1";
	private String	startMonth="-1";
	private String	ucCharge="";
	private String	ucChangeCurrency="";
	private int		ucChangesStatusNt=1;
	private int		ucChangesStatus=-1;
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getAllocationSequence() {
		return allocationSequence;
	}
	public void setAllocationSequence(String allocationSequence) {
		this.allocationSequence = allocationSequence;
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
	public String getStartMonth() {
		return startMonth;
	}
	public void setStartMonth(String startMonth) {
		this.startMonth = startMonth;
	}
	public String getUcCharge() {
		return ucCharge;
	}
	public void setUcCharge(String ucCharge) {
		this.ucCharge = ucCharge;
	}
	public String getUcChangeCurrency() {
		return ucChangeCurrency;
	}
	public void setUcChangeCurrency(String ucChangeCurrency) {
		this.ucChangeCurrency = ucChangeCurrency;
	}
	public int getUcChangesStatusNt() {
		return ucChangesStatusNt;
	}
	public void setUcChangesStatusNt(int ucChangesStatusNt) {
		this.ucChangesStatusNt = ucChangesStatusNt;
	}
	public int getUcChangesStatus() {
		return ucChangesStatus;
	}
	public void setUcChangesStatus(int ucChangesStatus) {
		this.ucChangesStatus = ucChangesStatus;
	}
}
