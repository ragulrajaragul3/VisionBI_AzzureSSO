package com.vision.vb;

public class AllocationVarKeyOucsVb extends AllocationVb {
	private static final long serialVersionUID = -5294978799751428888L;
	private String year="";
	private String allocationSequence="";
	private String vkOucSequence="";
	private String oucAttributeLevel="-1";
	private String startVkOuc="";
	private String endVkOuc="";
	private int	vkOucStatusNt=1;
	private int	vkOucStatus=-1;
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
	public String getVkOucSequence() {
		return vkOucSequence;
	}
	public void setVkOucSequence(String vkOucSequence) {
		this.vkOucSequence = vkOucSequence;
	}
	public String getOucAttributeLevel() {
		return oucAttributeLevel;
	}
	public void setOucAttributeLevel(String oucAttributeLevel) {
		this.oucAttributeLevel = oucAttributeLevel;
	}
	public String getStartVkOuc() {
		return startVkOuc;
	}
	public void setStartVkOuc(String startVkOuc) {
		this.startVkOuc = startVkOuc;
	}
	public String getEndVkOuc() {
		return endVkOuc;
	}
	public void setEndVkOuc(String endVkOuc) {
		this.endVkOuc = endVkOuc;
	}
	public int getVkOucStatusNt() {
		return vkOucStatusNt;
	}
	public void setVkOucStatusNt(int vkOucStatusNt) {
		this.vkOucStatusNt = vkOucStatusNt;
	}
	public int getVkOucStatus() {
		return vkOucStatus;
	}
	public void setVkOucStatus(int vkOucStatus) {
		this.vkOucStatus = vkOucStatus;
	}
}
