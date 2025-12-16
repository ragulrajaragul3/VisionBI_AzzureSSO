package com.vision.vb;

public class ProductRemapsVb extends CommonVb {
	private static final long serialVersionUID = -7120157490281308158L;
	private String glProduct = "";
	private String oucProduct = "";
	private String product = "";
	private int prodRemapStatusNt = 0;
	private int prodRemapStatus = -1;
	private String glCodeDesc = "";
	private String oucProductDesc = "";
	private String productDesc = "";

	public String getGlProduct() {
		return glProduct;
	}

	public void setGlProduct(String glProduct) {
		this.glProduct = glProduct;
	}

	public String getOucProduct() {
		return oucProduct;
	}

	public void setOucProduct(String oucProduct) {
		this.oucProduct = oucProduct;
	}

	public String getProduct() {
		return product;
	}

	public void setProduct(String product) {
		this.product = product;
	}

	public int getProdRemapStatusNt() {
		return prodRemapStatusNt;
	}

	public void setProdRemapStatusNt(int prodRemapStatusNt) {
		this.prodRemapStatusNt = prodRemapStatusNt;
	}

	public int getProdRemapStatus() {
		return prodRemapStatus;
	}

	public void setProdRemapStatus(int prodRemapStatus) {
		this.prodRemapStatus = prodRemapStatus;
	}

	public String getGlCodeDesc() {
		return glCodeDesc;
	}

	public void setGlCodeDesc(String strGlCodeDesc) {
		this.glCodeDesc = strGlCodeDesc;
	}

	public String getOucProductDesc() {
		return oucProductDesc;
	}

	public void setOucProductDesc(String strOUCProductDesc) {
		this.oucProductDesc = strOUCProductDesc;
	}

	public String getProductDesc() {
		return productDesc;
	}

	public void setProductDesc(String strProductDesc) {
		this.productDesc = strProductDesc;
	}
}
