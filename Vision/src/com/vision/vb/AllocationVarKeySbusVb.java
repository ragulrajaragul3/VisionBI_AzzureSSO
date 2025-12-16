package com.vision.vb;

public class AllocationVarKeySbusVb extends AllocationVb {
	private static final long serialVersionUID = 1L;
	private String	year="";
	private String	allocationSequence="";
	private String	vkSbuSequence="";
	private String	oucAttributeLevel="-1";
	private int 	visionSbuAt = 3;
	private String	visionSbu="-1";
	private int	vkSbuStatusNt=1;
	private int	vkSbuStatus=-1;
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
	public String getVkSbuSequence() {
		return vkSbuSequence;
	}
	public void setVkSbuSequence(String vkSbuSequence) {
		this.vkSbuSequence = vkSbuSequence;
	}
	public String getOucAttributeLevel() {
		return oucAttributeLevel;
	}
	public void setOucAttributeLevel(String oucAttributeLevel) {
		this.oucAttributeLevel = oucAttributeLevel;
	}
	public int getVisionSbuAt() {
		return visionSbuAt;
	}
	public void setVisionSbuAt(int visionSbuAt) {
		this.visionSbuAt = visionSbuAt;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public int getVkSbuStatusNt() {
		return vkSbuStatusNt;
	}
	public void setVkSbuStatusNt(int vkSbuStatusNt) {
		this.vkSbuStatusNt = vkSbuStatusNt;
	}
	public int getVkSbuStatus() {
		return vkSbuStatus;
	}
	public void setVkSbuStatus(int vkSbuStatus) {
		this.vkSbuStatus = vkSbuStatus;
	}
}
