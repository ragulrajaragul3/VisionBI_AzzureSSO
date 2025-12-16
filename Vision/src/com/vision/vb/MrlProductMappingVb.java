package com.vision.vb;

import java.util.List;

public class MrlProductMappingVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String mrlLine = "";
	private String mrlDescription = "";
	private String product = "";
	private String productDescription =""; 
	private int mpmStatusNt = 0;
	private int mpmStatus = -1;
	
	private String year = "";
	private String dataSource = "";
	private String sessionId = "";
	private String errorDescription = "";
	private String visionId = "";
	private String errorStatus = "";
	
	private List<MrlProductMappingVb> children = null;
	
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getMrlDescription() {
		return mrlDescription;
	}
	public void setMrlDescription(String mrlDescription) {
		this.mrlDescription = mrlDescription;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getProductDescription() {
		return productDescription;
	}
	public void setProductDescription(String productDescription) {
		this.productDescription = productDescription;
	}
	public int getMpmStatusNt() {
		return mpmStatusNt;
	}
	public void setMpmStatusNt(int mpmStatusNt) {
		this.mpmStatusNt = mpmStatusNt;
	}
	public int getMpmStatus() {
		return mpmStatus;
	}
	public void setMpmStatus(int mpmStatus) {
		this.mpmStatus = mpmStatus;
	}
	public List<MrlProductMappingVb> getChildren() {
		return children;
	}
	public void setChildren(List<MrlProductMappingVb> children) {
		this.children = children;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getVisionId() {
		return visionId;
	}
	public void setVisionId(String visionId) {
		this.visionId = visionId;
	}
	public String getErrorStatus() {
		return errorStatus;
	}
	public void setErrorStatus(String errorStatus) {
		this.errorStatus = errorStatus;
	}
}
