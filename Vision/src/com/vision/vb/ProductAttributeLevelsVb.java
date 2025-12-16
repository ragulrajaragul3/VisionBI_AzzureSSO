package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class ProductAttributeLevelsVb extends CommonVb{
	private String	productAttributeLevel="-1";
	private String 	productAttrLevelDesc="";
	private	String	productAttributeLevelDesc="";
	private	int	productAttLevelStatusNt=0;
	private	int	productAttLevelStatus=-1;
	private List<ProductAttributesVb> productAttributesList = new ArrayList<ProductAttributesVb>(0);
	public String getProductAttributeLevel() {
		return productAttributeLevel;
	}
	public void setProductAttributeLevel(String productAttributeLevel) {
		this.productAttributeLevel = productAttributeLevel;
	}
	public String getProductAttributeLevelDesc() {
		return productAttributeLevelDesc;
	}
	public void setProductAttributeLevelDesc(String productAttributeLevelDesc) {
		this.productAttributeLevelDesc = productAttributeLevelDesc;
	}
	public int getProductAttLevelStatusNt() {
		return productAttLevelStatusNt;
	}
	public void setProductAttLevelStatusNt(int productAttLevelStatusNt) {
		this.productAttLevelStatusNt = productAttLevelStatusNt;
	}
	public int getProductAttLevelStatus() {
		return productAttLevelStatus;
	}
	public void setProductAttLevelStatus(int productAttLevelStatus) {
		this.productAttLevelStatus = productAttLevelStatus;
	}
	public List<ProductAttributesVb> getProductAttributesList() {
		return productAttributesList;
	}
	public void setProductAttributesList(
			List<ProductAttributesVb> productAttributesList) {
		this.productAttributesList = productAttributesList;
	}
	public String getProductAttrLevelDesc() {
		return productAttrLevelDesc;
	}
	public void setProductAttrLevelDesc(String productAttrLevelDesc) {
		this.productAttrLevelDesc = productAttrLevelDesc;
	}
}
