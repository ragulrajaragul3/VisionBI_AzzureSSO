package com.vision.vb;

public class KpiVersionsVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String country = "";
	private String leBook = "";
	private String versionId = "";
	private String versionIdDesc = "";
	private String startDate = "";
	private String endDate = "";
	private int KPIStatusNt = 0;
	private int KPIStatus = -1;
	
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
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	public String getVersionIdDesc() {
		return versionIdDesc;
	}
	public void setVersionIdDesc(String versionIdDesc) {
		this.versionIdDesc = versionIdDesc;
	}
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public int getKPIStatusNt() {
		return KPIStatusNt;
	}
	public void setKPIStatusNt(int statusNt) {
		KPIStatusNt = statusNt;
	}
	public int getKPIStatus() {
		return KPIStatus;
	}
	public void setKPIStatus(int status) {
		KPIStatus = status;
	}
		
	}
