package com.vision.vb;

public class AllocationFixedAmountsVb extends AllocationVb {
	private static final long serialVersionUID = 2110706904294457840L;
	private String	year="";
	private String	allocationSequence="";
	private String	faSequence="";
	private String	fixedAmount="";
	private String	receiveOuc="";
	private String	receiveProduct="";
	private String	faCurrency="";
	private int	fixedAmountStatusNt=1;
	private int	fixedAmountStatus=-1;
	private int		visionSbuAt= 3;
	private String	visionSbu="";
	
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
	public String getFaSequence() {
		return faSequence;
	}
	public void setFaSequence(String faSequence) {
		this.faSequence = faSequence;
	}
	public String getFixedAmount() {
		return fixedAmount;
	}
	public void setFixedAmount(String fixedAmount) {
		this.fixedAmount = fixedAmount;
	}
	public String getReceiveOuc() {
		return receiveOuc;
	}
	public void setReceiveOuc(String receiveOuc) {
		this.receiveOuc = receiveOuc;
	}
	public String getReceiveProduct() {
		return receiveProduct;
	}
	public void setReceiveProduct(String receiveProduct) {
		this.receiveProduct = receiveProduct;
	}
	public String getFaCurrency() {
		return faCurrency;
	}
	public void setFaCurrency(String faCurrency) {
		this.faCurrency = faCurrency;
	}
	public int getFixedAmountStatusNt() {
		return fixedAmountStatusNt;
	}
	public void setFixedAmountStatusNt(int fixedAmountStatusNt) {
		this.fixedAmountStatusNt = fixedAmountStatusNt;
	}
	public int getFixedAmountStatus() {
		return fixedAmountStatus;
	}
	public void setFixedAmountStatus(int fixedAmountStatus) {
		this.fixedAmountStatus = fixedAmountStatus;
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
}
