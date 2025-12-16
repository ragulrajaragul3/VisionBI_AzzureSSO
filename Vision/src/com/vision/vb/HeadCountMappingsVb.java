package com.vision.vb;

public class HeadCountMappingsVb extends CommonVb{

	private static final long serialVersionUID = 2556199421309911979L;
	private int headcountTypeNt = 37;
	private int headcountType = -1;
	private int jobGroupNt = 38;
	private int jobGroup = -1;
	private String mrlLine = "";
	private String frlLine = "";
	private int headcountMappingsStatusNt = 1;
	private int headcountMappingsStatus = -1;
	private String frlLineDesc = "";
	private String mrlLineDesc = "";
	public int getHeadcountTypeNt() {
		return headcountTypeNt;
	}
	public void setHeadcountTypeNt(int headcountTypeNt) {
		this.headcountTypeNt = headcountTypeNt;
	}
	public int getHeadcountType() {
		return headcountType;
	}
	public void setHeadcountType(int headcountType) {
		this.headcountType = headcountType;
	}
	public int getJobGroupNt() {
		return jobGroupNt;
	}
	public void setJobGroupNt(int jobGroupNt) {
		this.jobGroupNt = jobGroupNt;
	}
	public int getJobGroup() {
		return jobGroup;
	}
	public void setJobGroup(int jobGroup) {
		this.jobGroup = jobGroup;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getFrlLine() {
		return frlLine;
	}
	public void setFrlLine(String frlLine) {
		this.frlLine = frlLine;
	}
	public int getHeadcountMappingsStatusNt() {
		return headcountMappingsStatusNt;
	}
	public void setHeadcountMappingsStatusNt(int headcountMappingsStatusNt) {
		this.headcountMappingsStatusNt = headcountMappingsStatusNt;
	}
	public int getHeadcountMappingsStatus() {
		return headcountMappingsStatus;
	}
	public void setHeadcountMappingsStatus(int headcountMappingsStatus) {
		this.headcountMappingsStatus = headcountMappingsStatus;
	}
	public String getFrlLineDesc() {
		return frlLineDesc;
	}
	public void setFrlLineDesc(String strFrlLineDesc) {
		this.frlLineDesc = strFrlLineDesc;
	}
	public String getMrlLineDesc() {
		return mrlLineDesc;
	}
	public void setMrlLineDesc(String strMrlLineDesc) {
		this.mrlLineDesc = strMrlLineDesc;
	}

}