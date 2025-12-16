package com.vision.vb;

public class ProductLevelVb extends CommonVb {
	


	private static final long serialVersionUID = 1L;
	private String productCurrentLevel = "";
	private String productNextLevel = "";
	private int productLevelStatusNt= 0;
	private int productLevelStatus = -1;
	private String productCurrentLevelDesc = "";
	private String productNextLevelDesc = "";
	
	public String getProductCurrentLevel() {
		return productCurrentLevel;
	}
	public void setProductCurrentLevel(String productCurrentLevel) {
		this.productCurrentLevel = productCurrentLevel;
	}
	public String getProductNextLevel() {
		return productNextLevel;
	}
	public void setProductNextLevel(String productNextLevel) {
		this.productNextLevel = productNextLevel;
	}
	public int getProductLevelStatusNt() {
		return productLevelStatusNt;
	}
	public void setProductLevelStatusNt(int productLevelStatusNt) {
		this.productLevelStatusNt = productLevelStatusNt;
	}
	public int getProductLevelStatus() {
		return productLevelStatus;
	}
	public void setProductLevelStatus(int productLevelStatus) {
		this.productLevelStatus = productLevelStatus;
	}
	public String getProductCurrentLevelDesc() {
		return productCurrentLevelDesc;
	}
	public void setProductCurrentLevelDesc(String productCurrentLevelDesc) {
		this.productCurrentLevelDesc = productCurrentLevelDesc;
	}
	public String getProductNextLevelDesc() {
		return productNextLevelDesc;
	}
	public void setProductNextLevelDesc(String productNextLevelDesc) {
		this.productNextLevelDesc = productNextLevelDesc;
	}
	
}
