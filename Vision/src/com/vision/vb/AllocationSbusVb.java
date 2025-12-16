package com.vision.vb;

public class AllocationSbusVb extends AllocationVb {
	private static final long serialVersionUID = 1L;
	private String	year="";
	private String	allocationSequence="";
	private String	sbuSequence="";
	private int		visionSbuAt= 0;
	private String	visionSbu="";
	private int	allocationSbuStatusNt=1;
	private int	allocationSbuStatus=-1;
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
	public String getSbuSequence() {
		return sbuSequence;
	}
	public void setSbuSequence(String sbuSequence) {
		this.sbuSequence = sbuSequence;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public int getAllocationSbuStatusNt() {
		return allocationSbuStatusNt;
	}
	public void setAllocationSbuStatusNt(int allocationSbuStatusNt) {
		this.allocationSbuStatusNt = allocationSbuStatusNt;
	}
	public int getAllocationSbuStatus() {
		return allocationSbuStatus;
	}
	public void setAllocationSbuStatus(int allocationSbuStatus) {
		this.allocationSbuStatus = allocationSbuStatus;
	}
	public int getVisionSbuAt() {
		return visionSbuAt;
	}
	public void setVisionSbuAt(int visionSbuAt) {
		this.visionSbuAt = visionSbuAt;
	}
}
