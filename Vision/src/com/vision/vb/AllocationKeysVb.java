package com.vision.vb;

public class AllocationKeysVb extends AllocationVb {
	private static final long serialVersionUID = -928000884802020584L;
	private String year="";
	private String keyId="";
	private String keySequence="";
	private String apportionValue="";
	private String receiveOuc="";
	private String receiveProduct="";
	private int allocationKeysStatusNt=1;
	private int allocationKeysStatus=-1;
	private int		visionSbuAt= 3;
	private String	visionSbu="";
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getKeySequence() {
		return keySequence;
	}
	public void setKeySequence(String keySequence) {
		this.keySequence = keySequence;
	}
	public String getApportionValue() {
		return apportionValue;
	}
	public void setApportionValue(String apportionValue) {
		this.apportionValue = apportionValue;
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
	public int getAllocationKeysStatusNt() {
		return allocationKeysStatusNt;
	}
	public void setAllocationKeysStatusNt(int allocationKeysStatusNt) {
		this.allocationKeysStatusNt = allocationKeysStatusNt;
	}
	public int getAllocationKeysStatus() {
		return allocationKeysStatus;
	}
	public void setAllocationKeysStatus(int allocationKeysStatus) {
		this.allocationKeysStatus = allocationKeysStatus;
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
