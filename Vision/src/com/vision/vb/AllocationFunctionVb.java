package com.vision.vb;

public class AllocationFunctionVb extends CommonVb{
	private	String	year="";
	private	int		dataSourceNt=0;
	private	String	dataSource="-1";
	private	String	newDataSource="";
	private	int		managementIndustryCode=0;
	private	String	successStatus="";
	private	String	copySuccessStatus="";
	private	String	deleteSuccessStatus="";
	private	String	fromAllocationSeq="";
	private	String	toAllocationSeq="";
	private	String	strAll="";
	private	String	strOperationMode="";
	private	String	strTableList="";
	private	String	strRange="";
	private	String	strError="";
	private	String	recordstatus="";
	private	String	operator="";
	private	String	chkAllocationControls="";
	private	String	chkAllocationProduct="";
	private	String	chkAllocationVariableKeys="";
	private	String	chkAllocationKeys="";
	private	String	chkAllocationLink="";
	private	String	chkAllocationFixedAmmounts="";
	private	String	chkAllocationOUC="";
	private	String	chkAllocationUnitCost="";
	private	String	chkAllocationDataSets="";
	private	String	chkAllocationVarKeysOUCs="";
	private	String	chkAllocationVarKeysProd="";
	private	String	chkAllocationKeyChanges="";
	private	String	chkAllocationFAChanges="";
	private	String	chkAllocationUCChanges="";
	private	String	chkAllocationResults ="";
	private	String	copyNewYear="";
	private	String  copyNewDataSource="";
	private	String	chkAllocationSbus="";
	private	String	chkAllocationVarKeySbus="";
	
	
	public String getChkAllocationSbus() {
		return chkAllocationSbus;
	}
	public void setChkAllocationSbus(String chkAllocationSbus) {
		this.chkAllocationSbus = chkAllocationSbus;
	}
	public String getChkAllocationVarKeySbus() {
		return chkAllocationVarKeySbus;
	}
	public void setChkAllocationVarKeySbus(String chkAllocationVarKeySbus) {
		this.chkAllocationVarKeySbus = chkAllocationVarKeySbus;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getDataSourceNt() {
		return dataSourceNt;
	}
	public void setDataSourceNt(int dataSourceNt) {
		this.dataSourceNt = dataSourceNt;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getNewDataSource() {
		return newDataSource;
	}
	public void setNewDataSource(String newDataSource) {
		this.newDataSource = newDataSource;
	}
	public int getManagementIndustryCode() {
		return managementIndustryCode;
	}
	public void setManagementIndustryCode(int managementIndustryCode) {
		this.managementIndustryCode = managementIndustryCode;
	}
	public String getSuccessStatus() {
		return successStatus;
	}
	public void setSuccessStatus(String successStatus) {
		this.successStatus = successStatus;
	}
	public String getCopySuccessStatus() {
		return copySuccessStatus;
	}
	public void setCopySuccessStatus(String copySuccessStatus) {
		this.copySuccessStatus = copySuccessStatus;
	}
	public String getDeleteSuccessStatus() {
		return deleteSuccessStatus;
	}
	public void setDeleteSuccessStatus(String deleteSuccessStatus) {
		this.deleteSuccessStatus = deleteSuccessStatus;
	}
	public String getStrAll() {
		return strAll;
	}
	public void setStrAll(String strAll) {
		this.strAll = strAll;
	}
	public String getStrOperationMode() {
		return strOperationMode;
	}
	public void setStrOperationMode(String strOperationMode) {
		this.strOperationMode = strOperationMode;
	}
	public String getStrTableList() {
		return strTableList;
	}
	public void setStrTableList(String strTableList) {
		this.strTableList = strTableList;
	}
	public String getStrRange() {
		return strRange;
	}
	public void setStrRange(String strRange) {
		this.strRange = strRange;
	}
	public String getStrError() {
		return strError;
	}
	public void setStrError(String strError) {
		this.strError = strError;
	}
	public String getRecordstatus() {
		return recordstatus;
	}
	public void setRecordstatus(String recordstatus) {
		this.recordstatus = recordstatus;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
	}
	public String getChkAllocationControls() {
		return chkAllocationControls;
	}
	public void setChkAllocationControls(String chkAllocationControls) {
		this.chkAllocationControls = chkAllocationControls;
	}
	public String getChkAllocationProduct() {
		return chkAllocationProduct;
	}
	public void setChkAllocationProduct(String chkAllocationProduct) {
		this.chkAllocationProduct = chkAllocationProduct;
	}
	public String getChkAllocationVariableKeys() {
		return chkAllocationVariableKeys;
	}
	public void setChkAllocationVariableKeys(String chkAllocationVariableKeys) {
		this.chkAllocationVariableKeys = chkAllocationVariableKeys;
	}
	public String getChkAllocationKeys() {
		return chkAllocationKeys;
	}
	public void setChkAllocationKeys(String chkAllocationKeys) {
		this.chkAllocationKeys = chkAllocationKeys;
	}
	public String getChkAllocationLink() {
		return chkAllocationLink;
	}
	public void setChkAllocationLink(String chkAllocationLink) {
		this.chkAllocationLink = chkAllocationLink;
	}
	public String getChkAllocationFixedAmmounts() {
		return chkAllocationFixedAmmounts;
	}
	public void setChkAllocationFixedAmmounts(String chkAllocationFixedAmmounts) {
		this.chkAllocationFixedAmmounts = chkAllocationFixedAmmounts;
	}
	public String getChkAllocationOUC() {
		return chkAllocationOUC;
	}
	public void setChkAllocationOUC(String chkAllocationOUC) {
		this.chkAllocationOUC = chkAllocationOUC;
	}
	public String getChkAllocationUnitCost() {
		return chkAllocationUnitCost;
	}
	public void setChkAllocationUnitCost(String chkAllocationUnitCost) {
		this.chkAllocationUnitCost = chkAllocationUnitCost;
	}
	public String getChkAllocationDataSets() {
		return chkAllocationDataSets;
	}
	public void setChkAllocationDataSets(String chkAllocationDataSets) {
		this.chkAllocationDataSets = chkAllocationDataSets;
	}
	public String getChkAllocationVarKeysOUCs() {
		return chkAllocationVarKeysOUCs;
	}
	public void setChkAllocationVarKeysOUCs(String chkAllocationVarKeysOUCs) {
		this.chkAllocationVarKeysOUCs = chkAllocationVarKeysOUCs;
	}
	public String getChkAllocationVarKeysProd() {
		return chkAllocationVarKeysProd;
	}
	public void setChkAllocationVarKeysProd(String chkAllocationVarKeysProd) {
		this.chkAllocationVarKeysProd = chkAllocationVarKeysProd;
	}
	public String getChkAllocationKeyChanges() {
		return chkAllocationKeyChanges;
	}
	public void setChkAllocationKeyChanges(String chkAllocationKeyChanges) {
		this.chkAllocationKeyChanges = chkAllocationKeyChanges;
	}
	public String getChkAllocationFAChanges() {
		return chkAllocationFAChanges;
	}
	public void setChkAllocationFAChanges(String chkAllocationFAChanges) {
		this.chkAllocationFAChanges = chkAllocationFAChanges;
	}
	public String getChkAllocationUCChanges() {
		return chkAllocationUCChanges;
	}
	public void setChkAllocationUCChanges(String chkAllocationUCChanges) {
		this.chkAllocationUCChanges = chkAllocationUCChanges;
	}
	public String getChkAllocationResults() {
		return chkAllocationResults;
	}
	public void setChkAllocationResults(String chkAllocationResults) {
		this.chkAllocationResults = chkAllocationResults;
	}
	public String getCopyNewYear() {
		return copyNewYear;
	}
	public void setCopyNewYear(String copyNewYear) {
		this.copyNewYear = copyNewYear;
	}
	public String getCopyNewDataSource() {
		return copyNewDataSource;
	}
	public void setCopyNewDataSource(String copyNewDataSource) {
		this.copyNewDataSource = copyNewDataSource;
	}
	public String getFromAllocationSeq() {
		return fromAllocationSeq;
	}
	public void setFromAllocationSeq(String fromAllocationSeq) {
		this.fromAllocationSeq = fromAllocationSeq;
	}
	public String getToAllocationSeq() {
		return toAllocationSeq;
	}
	public void setToAllocationSeq(String toAllocationSeq) {
		this.toAllocationSeq = toAllocationSeq;
	}
}
