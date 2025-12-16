package com.vision.vb;

public class AllocationVariableKeysVb extends AllocationVb {
	private static final long serialVersionUID = 1L;
	private String	year="";
	private String	allocationSequence="";
	private String	vkSequence="";
	private String	mrlAttributeLevel="-1";
	private String	mrlAttribute="";
	private int		balTypeNt=24;
	private int		vkBalType=-1;
	private String	vkOperand="-1";
	private int		allocVkStatusNt=1;
	private int		allocVkStatus=-1;
	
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
	public String getVkSequence() {
		return vkSequence;
	}
	public void setVkSequence(String vkSequence) {
		this.vkSequence = vkSequence;
	}
	public String getMrlAttributeLevel() {
		return mrlAttributeLevel;
	}
	public void setMrlAttributeLevel(String mrlAttributeLevel) {
		this.mrlAttributeLevel = mrlAttributeLevel;
	}
	public String getMrlAttribute() {
		return mrlAttribute;
	}
	public void setMrlAttribute(String mrlAttribute) {
		this.mrlAttribute = mrlAttribute;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public int getVkBalType() {
		return vkBalType;
	}
	public void setVkBalType(int vkBalType) {
		this.vkBalType = vkBalType;
	}
	public String getVkOperand() {
		return vkOperand;
	}
	public void setVkOperand(String vkOperand) {
		this.vkOperand = vkOperand;
	}
	public int getAllocVkStatusNt() {
		return allocVkStatusNt;
	}
	public void setAllocVkStatusNt(int allocVkStatusNt) {
		this.allocVkStatusNt = allocVkStatusNt;
	}
	public int getAllocVkStatus() {
		return allocVkStatus;
	}
	public void setAllocVkStatus(int allocVkStatus) {
		this.allocVkStatus = allocVkStatus;
	}
}
