package com.vision.vb;

public class AllocationLinesVb extends AllocationVb{
	private static final long serialVersionUID = 1L;
	private String	year="";
	private String	allocationSequence="";
	private String	lineSequence="";
	private String	mrlAttributeLevel="-1";
	private String	mrlAttribute="";
	private String	operand="-1";
	private int		balTypeNt=0;
	private int		balType=-1;
	private int		allocationMrlStatusNt=1;
	private int		allocationMrlStatus=-1;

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
	public String getLineSequence() {
		return lineSequence;
	}
	public void setLineSequence(String lineSequence) {
		this.lineSequence = lineSequence;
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
	public String getOperand() {
		return operand;
	}
	public void setOperand(String operand) {
		this.operand = operand;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public int getBalType() {
		return balType;
	}
	public void setBalType(int balType) {
		this.balType = balType;
	}
	public int getAllocationMrlStatusNt() {
		return allocationMrlStatusNt;
	}
	public void setAllocationMrlStatusNt(int allocationMrlStatusNt) {
		this.allocationMrlStatusNt = allocationMrlStatusNt;
	}
	public int getAllocationMrlStatus() {
		return allocationMrlStatus;
	}
	public void setAllocationMrlStatus(int allocationMrlStatus) {
		this.allocationMrlStatus = allocationMrlStatus;
	}
}
