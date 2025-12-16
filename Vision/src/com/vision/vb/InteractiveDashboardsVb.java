package com.vision.vb;

import java.util.List;

public class InteractiveDashboardsVb extends CommonVb{
	private String country="";
	private String leBook="";
	private String customerId="";
	private String customerName="";
	private String product="";
	private String productDesc="";
	private String accountNumber="";
	private String accountName="";
	private String currency="";
	private String eop="";
	private String pnl="";
	private String dealDate="";
	// set change values
	private String divisionalHead ="-1";
	private String relationShipManager = "-1";
	private String selectYear = "";
	private String selectMonth = "";
	private String optionId = "";
	private String optionName = "";
	private String selectValue1 = "";
	private String selectValue2 = "";
	private String selectValue3 = "";
	private String selectValue4 = "";
	private String selectValue5 = "";
	private String selectValue6 = "";
	private int scalingFactor = 1;
	
	private String startDate = "";
	private String endDate = "";
	
	public int getScalingFactor() {
		return scalingFactor;
	}
	public void setScalingFactor(int scalingFactor) {
		this.scalingFactor = scalingFactor;
	}
	public String getSelectYear() {
		return selectYear;
	}
	public void setSelectYear(String selectYear) {
		this.selectYear = selectYear;
	}
	public String getSelectMonth() {
		return selectMonth;
	}
	public void setSelectMonth(String selectMonth) {
		this.selectMonth = selectMonth;
	}
	
	public String getRelationShipManager() {
		return relationShipManager;
	}
	public void setRelationShipManager(String relationShipManager) {
		this.relationShipManager = relationShipManager;
	}
	public String getDivisionalHead() {
		return divisionalHead;
	}
	public void setDivisionalHead(String divisionalHead) {
		this.divisionalHead = divisionalHead;
	}
	private List<RelationshipPortfolioVb> children;
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getProductDesc() {
		return productDesc;
	}
	public void setProductDesc(String productDesc) {
		this.productDesc = productDesc;
	}
	public List<RelationshipPortfolioVb> getChildren() {
		return children;
	}
	public void setChildren(List<RelationshipPortfolioVb> children) {
		this.children = children;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getEop() {
		return eop;
	}
	public void setEop(String eop) {
		this.eop = eop;
	}
	public String getPnl() {
		return pnl;
	}
	public void setPnl(String pnl) {
		this.pnl = pnl;
	}
	public String getDealDate() {
		return dealDate;
	}
	public void setDealDate(String dealDate) {
		this.dealDate = dealDate;
	}
	public String getOptionId() {
		return optionId;
	}
	public void setOptionId(String optionId) {
		this.optionId = optionId;
	}
	public String getOptionName() {
		return optionName;
	}
	public void setOptionName(String optionName) {
		this.optionName = optionName;
	}
	public String getSelectValue1() {
		return selectValue1;
	}
	public void setSelectValue1(String selectValue1) {
		this.selectValue1 = selectValue1;
	}
	public String getSelectValue2() {
		return selectValue2;
	}
	public void setSelectValue2(String selectValue2) {
		this.selectValue2 = selectValue2;
	}
	public String getSelectValue3() {
		return selectValue3;
	}
	public void setSelectValue3(String selectValue3) {
		this.selectValue3 = selectValue3;
	}
	public String getSelectValue4() {
		return selectValue4;
	}
	public void setSelectValue4(String selectValue4) {
		this.selectValue4 = selectValue4;
	}
	public String getSelectValue5() {
		return selectValue5;
	}
	public void setSelectValue5(String selectValue5) {
		this.selectValue5 = selectValue5;
	}
	public String getSelectValue6() {
		return selectValue6;
	}
	public void setSelectValue6(String selectValue6) {
		this.selectValue6 = selectValue6;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
}
