package com.vision.vb;

public class CglTranslationVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String country = "";
	private String leBook = "";
	private String visionGl = "";
	private String mappingSourceVisionGl  = "";
	private int cglStatusNt =  0;
	private int cglStatus =  -1;
	private String visionGlDesc = "";
	private String mappingSourceVisionGlDesc = "";
	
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
	public String getVisionGl() {
		return visionGl;
	}
	public void setVisionGl(String visionGl) {
		this.visionGl = visionGl;
	}
	public String getMappingSourceVisionGl() {
		return mappingSourceVisionGl;
	}
	public void setMappingSourceVisionGl(String mappingSourceVisionGl) {
		this.mappingSourceVisionGl = mappingSourceVisionGl;
	}
	public String getVisionGlDesc() {
		return visionGlDesc;
	}
	public void setVisionGlDesc(String visionGlDesc) {
		this.visionGlDesc = visionGlDesc;
	}
	public String getMappingSourceVisionGlDesc() {
		return mappingSourceVisionGlDesc;
	}
	public void setMappingSourceVisionGlDesc(String mappingSourceVisionGlDesc) {
		this.mappingSourceVisionGlDesc = mappingSourceVisionGlDesc;
	}
	public int getCglStatusNt() {
		return cglStatusNt;
	}
	public void setCglStatusNt(int cglStatusNt) {
		this.cglStatusNt = cglStatusNt;
	}
	public int getCglStatus() {
		return cglStatus;
	}
	public void setCglStatus(int cglStatus) {
		this.cglStatus = cglStatus;
	}
}