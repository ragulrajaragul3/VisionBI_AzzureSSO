package com.vision.vb;

public class AllocationVarKeyProductVb extends AllocationVb {
	private static final long serialVersionUID = -3679012891831065532L;
	private String	year="";
	private String	allocationSequence="";
	private String	vkProductSequence="";
	private String	productAttributeLevel="-1";
	private String	startVkProduct="";
	private String	endVkProduct= "";
	private int		vkProductStatusNt=1;
	private int		vkProductStatus=-1;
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
	public String getVkProductSequence() {
		return vkProductSequence;
	}
	public void setVkProductSequence(String vkProductSequence) {
		this.vkProductSequence = vkProductSequence;
	}
	public String getProductAttributeLevel() {
		return productAttributeLevel;
	}
	public void setProductAttributeLevel(String productAttributeLevel) {
		this.productAttributeLevel = productAttributeLevel;
	}
	public String getStartVkProduct() {
		return startVkProduct;
	}
	public void setStartVkProduct(String startVkProduct) {
		this.startVkProduct = startVkProduct;
	}
	public String getEndVkProduct() {
		return endVkProduct;
	}
	public void setEndVkProduct(String endVkProduct) {
		this.endVkProduct = endVkProduct;
	}
	public int getVkProductStatusNt() {
		return vkProductStatusNt;
	}
	public void setVkProductStatusNt(int vkProductStatusNt) {
		this.vkProductStatusNt = vkProductStatusNt;
	}
	public int getVkProductStatus() {
		return vkProductStatus;
	}
	public void setVkProductStatus(int vkProductStatus) {
		this.vkProductStatus = vkProductStatus;
	}
}
