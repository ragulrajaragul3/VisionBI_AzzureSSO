package com.vision.vb;


public class AllocationOucsVb extends AllocationVb{
	private String	year="";
	private String	allocationSequence="";
	private String	oucSequence="";
	private String	oucAttributeLevel="-1";
	private String	startOuc="";
	private String	endOuc="";
	private int		allocationOucStatusNt=1;
	private int		allocationOucStatus=-1;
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
	public String getOucSequence() {
		return oucSequence;
	}
	public void setOucSequence(String oucSequence) {
		this.oucSequence = oucSequence;
	}
	public String getOucAttributeLevel() {
		return oucAttributeLevel;
	}
	public void setOucAttributeLevel(String oucAttributeLevel) {
		this.oucAttributeLevel = oucAttributeLevel;
	}
	public String getStartOuc() {
		return startOuc;
	}
	public void setStartOuc(String startOuc) {
		this.startOuc = startOuc;
	}
	public String getEndOuc() {
		return endOuc;
	}
	public void setEndOuc(String endOuc) {
		this.endOuc = endOuc;
	}
	public int getAllocationOucStatusNt() {
		return allocationOucStatusNt;
	}
	public void setAllocationOucStatusNt(int allocationOucStatusNt) {
		this.allocationOucStatusNt = allocationOucStatusNt;
	}
	public int getAllocationOucStatus() {
		return allocationOucStatus;
	}
	public void setAllocationOucStatus(int allocationOucStatus) {
		this.allocationOucStatus = allocationOucStatus;
	}
}
