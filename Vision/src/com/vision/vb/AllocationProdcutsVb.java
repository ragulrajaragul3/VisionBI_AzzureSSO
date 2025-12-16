package com.vision.vb;

public class AllocationProdcutsVb extends AllocationVb{
	private String	year="";
	private String	allocationSequence="";
	private String	productSequence="";
	private String	productAttributeLevel="-1";
	private String	startProduct="";
	private String	endProduct="";
	private int		allocationProductStatusNt=1;
	private int		allocationProductStatus=-1;
	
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
	public String getProductSequence() {
		return productSequence;
	}
	public void setProductSequence(String productSequence) {
		this.productSequence = productSequence;
	}
	public String getProductAttributeLevel() {
		return productAttributeLevel;
	}
	public void setProductAttributeLevel(String productAttributeLevel) {
		this.productAttributeLevel = productAttributeLevel;
	}
	public String getStartProduct() {
		return startProduct;
	}
	public void setStartProduct(String startProduct) {
		this.startProduct = startProduct;
	}
	public String getEndProduct() {
		return endProduct;
	}
	public void setEndProduct(String endProduct) {
		this.endProduct = endProduct;
	}
	public int getAllocationProductStatusNt() {
		return allocationProductStatusNt;
	}
	public void setAllocationProductStatusNt(int allocationProductStatusNt) {
		this.allocationProductStatusNt = allocationProductStatusNt;
	}
	public int getAllocationProductStatus() {
		return allocationProductStatus;
	}
	public void setAllocationProductStatus(int allocationProductStatus) {
		this.allocationProductStatus = allocationProductStatus;
	}
}
