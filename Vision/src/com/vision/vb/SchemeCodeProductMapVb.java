package com.vision.vb;

import com.vision.vb.CommonVb;

public class SchemeCodeProductMapVb extends CommonVb{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String	country = "";
	private String	leBook = "";
	private String schemeCode="";
	private String productDr = "";
	private String productCr = "";
	private int schemeProductMapStatusNt = 0;
	private int schemeProductMapStatus = -1;
	private int schemeCodeAt=0;
	private String productDrDesc = "";
	private String productCrDesc = "";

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
	public String getSchemeCode() {
	return schemeCode;
	}
	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}
	
	public String getProductDr() {
		return productDr;
	}
	public void setProductDr(String productDr) {
		this.productDr = productDr;
	}
	public String getProductCr() {
		return productCr;
	}
	public void setProductCr(String productCr) {
		this.productCr = productCr;
	}
	public String getProductDrDesc() {
		return productDrDesc;
	}
	public void setProductDrDesc(String productDrDesc) {
		this.productDrDesc = productDrDesc;
	}
	public String getProductCrDesc() {
		return productCrDesc;
	}
	public void setProductCrDesc(String productCrDesc) {
		this.productCrDesc = productCrDesc;
	}
	public int getSchemeCodeAt() {
		return schemeCodeAt;
	}
	public void setSchemeCodeAt(int schemecodeAt) {
		this.schemeCodeAt = schemecodeAt;
	}
	public int getSchemeProductMapStatusNt() {
		return schemeProductMapStatusNt;
	}
	public void setSchemeProductMapStatusNt(int schemeProductMapStatusNt) {
		this.schemeProductMapStatusNt = schemeProductMapStatusNt;
	}
	public int getSchemeProductMapStatus() {
		return schemeProductMapStatus;
	}
	public void setSchemeProductMapStatus(int schemeProductMapStatus) {
		this.schemeProductMapStatus = schemeProductMapStatus;
	}
	
	
}

