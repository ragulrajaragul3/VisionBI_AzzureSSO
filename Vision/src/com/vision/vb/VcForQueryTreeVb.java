package com.vision.vb;

import java.util.List;

public class VcForQueryTreeVb extends CommonVb {
	
	private String catalogId;
	private String tableId;
	private String tableName;
	private String alias;
	private String baseTableFlag;
	private String countryFlag;
	private String leBookFlag;
	private String legalVehiclesFlag;
	private String regionProvinceFlag;
	private String businessGroupFlag;
	private String productSuperGroupFlag;
	private String oucAttributeFlag;
	private String sbuCodeFlag;
	private String productAttributeFlag;
	private String accountOfficerFlag;
	private int vctStatusNt =0;
	private int vctStatus = -1;
	private List<VcForQueryColumnsVb> children = null;
	
	private String tableSourceType = "";
	private String queryId = "";
	
	/*public List<RCColumnsVb> getChildren() {
		return children;
	}
	public void setChildren(List<RCColumnsVb> children) {
		this.children = children;
	}*/
	public String getCatalogId() {
		return catalogId;
	}
	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	public String getTableId() {
		return tableId;
	}
	public void setTableId(String tableId) {
		this.tableId = tableId;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getBaseTableFlag() {
		return baseTableFlag;
	}
	public void setBaseTableFlag(String baseTableFlag) {
		this.baseTableFlag = baseTableFlag;
	}
	public String getCountryFlag() {
		return countryFlag;
	}
	public void setCountryFlag(String countryFlag) {
		this.countryFlag = countryFlag;
	}
	public String getLeBookFlag() {
		return leBookFlag;
	}
	public void setLeBookFlag(String leBookFlag) {
		this.leBookFlag = leBookFlag;
	}
	public String getLegalVehiclesFlag() {
		return legalVehiclesFlag;
	}
	public void setLegalVehiclesFlag(String legalVehiclesFlag) {
		this.legalVehiclesFlag = legalVehiclesFlag;
	}
	public String getRegionProvinceFlag() {
		return regionProvinceFlag;
	}
	public void setRegionProvinceFlag(String regionProvinceFlag) {
		this.regionProvinceFlag = regionProvinceFlag;
	}
	public String getBusinessGroupFlag() {
		return businessGroupFlag;
	}
	public void setBusinessGroupFlag(String businessGroupFlag) {
		this.businessGroupFlag = businessGroupFlag;
	}
	public String getProductSuperGroupFlag() {
		return productSuperGroupFlag;
	}
	public void setProductSuperGroupFlag(String productSuperGroupFlag) {
		this.productSuperGroupFlag = productSuperGroupFlag;
	}
	public String getOucAttributeFlag() {
		return oucAttributeFlag;
	}
	public void setOucAttributeFlag(String oucAttributeFlag) {
		this.oucAttributeFlag = oucAttributeFlag;
	}
	public String getSbuCodeFlag() {
		return sbuCodeFlag;
	}
	public void setSbuCodeFlag(String sbuCodeFlag) {
		this.sbuCodeFlag = sbuCodeFlag;
	}
	public String getProductAttributeFlag() {
		return productAttributeFlag;
	}
	public void setProductAttributeFlag(String productAttributeFlag) {
		this.productAttributeFlag = productAttributeFlag;
	}
	public String getAccountOfficerFlag() {
		return accountOfficerFlag;
	}
	public void setAccountOfficerFlag(String accountOfficerFlag) {
		this.accountOfficerFlag = accountOfficerFlag;
	}
	public int getVctStatusNt() {
		return vctStatusNt;
	}
	public void setVctStatusNt(int vctStatusNt) {
		this.vctStatusNt = vctStatusNt;
	}
	public int getVctStatus() {
		return vctStatus;
	}
	public void setVctStatus(int vctStatus) {
		this.vctStatus = vctStatus;
	}
	public String getAlias() {
		return alias;
	}
	public void setAlias(String alias) {
		this.alias = alias;
	}
	public List<VcForQueryColumnsVb> getChildren() {
		return children;
	}
	public void setChildren(List<VcForQueryColumnsVb> children) {
		this.children = children;
	}
	public String getTableSourceType() {
		return tableSourceType;
	}
	public void setTableSourceType(String tableSourceType) {
		this.tableSourceType = tableSourceType;
	}
	public String getQueryId() {
		return queryId;
	}
	public void setQueryId(String queryId) {
		this.queryId = queryId;
	}

}
