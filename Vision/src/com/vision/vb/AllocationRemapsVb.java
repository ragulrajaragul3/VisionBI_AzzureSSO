package com.vision.vb;

public class AllocationRemapsVb extends CommonVb{
	private String	year =  "";
	private String	oldAllocationSequence  =  "";
	private String	newAllocationSequence  =  "";
	private String	postedFlag = "";
	private String	postedDate = "";
	private int	allocRemapsStatusNt =  0;
	private int	allocRemapsStatus =  -1;
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getOldAllocationSequence() {
		return oldAllocationSequence;
	}
	public void setOldAllocationSequence(String oldAllocationSequence) {
		this.oldAllocationSequence = oldAllocationSequence;
	}
	public String getNewAllocationSequence() {
		return newAllocationSequence;
	}
	public void setNewAllocationSequence(String newAllocationSequence) {
		this.newAllocationSequence = newAllocationSequence;
	}
	public String getPostedFlag() {
		return postedFlag;
	}
	public void setPostedFlag(String postedFlag) {
		this.postedFlag = postedFlag;
	}
	public String getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(String postedDate) {
		this.postedDate = postedDate;
	}
	public int getAllocRemapsStatusNt() {
		return allocRemapsStatusNt;
	}
	public void setAllocRemapsStatusNt(int allocRemapsStatusNt) {
		this.allocRemapsStatusNt = allocRemapsStatusNt;
	}
	public int getAllocRemapsStatus() {
		return allocRemapsStatus;
	}
	public void setAllocRemapsStatus(int allocRemapsStatus) {
		this.allocRemapsStatus = allocRemapsStatus;
	}
}
