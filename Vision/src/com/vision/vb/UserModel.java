package com.vision.vb;
import java.util.List;

public class UserModel{
	private String user_name="";
	private String exp="";
	private String[] authorities=null;
	private String[] productList = null;
	private String[] globalProductList = null;

	public String getUser_name() {
		return user_name;
	}

	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}

	public String getExp() {
		return exp;
	}

	public void setExp(String exp) {
		this.exp = exp;
	}

	public String[] getAuthorities() {
		return authorities;
	}

	public void setAuthorities(String[] authorities) {
		this.authorities = authorities;
	}

	public String[] getProductList() {
		return productList;
	}

	public void setProductList(String[] productList) {
		this.productList = productList;
	}

	public String[] getGlobalProductList() {
		return globalProductList;
	}

	public void setGlobalProductList(String[] globalProductList) {
		this.globalProductList = globalProductList;
	}

}