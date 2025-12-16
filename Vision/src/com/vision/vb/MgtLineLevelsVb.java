package com.vision.vb;

public class MgtLineLevelsVb extends CommonVb{
	private String mgtLineLevel =  "";
	private String	mgtLineLevelDescription  = "";
	private int	mgtLevelStatusNt =  1;
	private int	mgtLevelStatus =  -1;
	
	public String getMgtLineLevel() {
		return mgtLineLevel;
	}
	public void setMgtLineLevel(String mgtLineLevel) {
		this.mgtLineLevel = mgtLineLevel;
	}
	public String getMgtLineLevelDescription() {
		return mgtLineLevelDescription;
	}
	public void setMgtLineLevelDescription(String mgtLineLevelDescription) {
		this.mgtLineLevelDescription = mgtLineLevelDescription;
	}
	public int getMgtLevelStatusNt() {
		return mgtLevelStatusNt;
	}
	public void setMgtLevelStatusNt(int mgtLevelStatusNt) {
		this.mgtLevelStatusNt = mgtLevelStatusNt;
	}
	public int getMgtLevelStatus() {
		return mgtLevelStatus;
	}
	public void setMgtLevelStatus(int mgtLevelStatus) {
		this.mgtLevelStatus = mgtLevelStatus;
	}
}
