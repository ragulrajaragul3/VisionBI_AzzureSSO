package com.vision.vb;

import java.io.Serializable;
import java.util.List;

public class RelationshipPortfolioVb implements Serializable{
	private String country="";
	private String leBook="";
	private String cutomerId="";
	private String customerName="";
	private String product="";
	private String productDesc="";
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
	public String getCutomerId() {
		return cutomerId;
	}
	public void setCutomerId(String cutomerId) {
		this.cutomerId = cutomerId;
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
}
