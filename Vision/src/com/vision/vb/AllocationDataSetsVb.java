package com.vision.vb;

public class AllocationDataSetsVb extends CommonVb{
	private String	year="";
	private String	allocationSequence="";
	private int		dataSourceAt=0;
	private String	dataSource="-1";
	private int		dataSetsStatusNt=1;
	private int		dataSetsStatus=-1;
	private boolean recordForDel = false;
	private boolean approveRecord = false;
	private boolean modifyed = false;
	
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
	public int getDataSetsStatusNt() {
		return dataSetsStatusNt;
	}
	public void setDataSetsStatusNt(int dataSetsStatusNt) {
		this.dataSetsStatusNt = dataSetsStatusNt;
	}
	public int getDataSetsStatus() {
		return dataSetsStatus;
	}
	public void setDataSetsStatus(int dataSetsStatus) {
		this.dataSetsStatus = dataSetsStatus;
	}
	public boolean isRecordForDel() {
		return recordForDel;
	}
	public void setRecordForDel(boolean recordForDel) {
		this.recordForDel = recordForDel;
	}
	public boolean isApproveRecord() {
		return approveRecord;
	}
	public void setApproveRecord(boolean approveRecord) {
		this.approveRecord = approveRecord;
	}
	public boolean isModifyed() {
		return modifyed;
	}
	public void setModifyed(boolean modifyed) {
		this.modifyed = modifyed;
	}	
}
