package com.vision.vb;

public class OucLevelVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String oucCurrentLevel = "";
	private String oucNextLevel = "";
	private int oucLevelStatusNt= 0;
	private int oucLevelStatus =-1;
	private String oucCurrentLevelDesc = "";
	private String oucNextLevelDesc = "";
	
	public String getOucCurrentLevel() {
		return oucCurrentLevel;
	}
	public void setOucCurrentLevel(String oucCurrentLevel) {
		this.oucCurrentLevel = oucCurrentLevel;
	}
	public String getOucNextLevel() {
		return oucNextLevel;
	}
	public void setOucNextLevel(String oucNextLevel) {
		this.oucNextLevel = oucNextLevel;
	}
	public int getOucLevelStatusNt() {
		return oucLevelStatusNt;
	}
	public void setOucLevelStatusNt(int oucLevelStatusNt) {
		this.oucLevelStatusNt = oucLevelStatusNt;
	}
	public int getOucLevelStatus() {
		return oucLevelStatus;
	}
	public void setOucLevelStatus(int oucLevelStatus) {
		this.oucLevelStatus = oucLevelStatus;
	}
	public String getOucCurrentLevelDesc() {
		return oucCurrentLevelDesc;
	}
	public void setOucCurrentLevelDesc(String oucCurrentLevelDesc) {
		this.oucCurrentLevelDesc = oucCurrentLevelDesc;
	}
	public String getOucNextLevelDesc() {
		return oucNextLevelDesc;
	}
	public void setOucNextLevelDesc(String oucNextLevelDesc) {
		this.oucNextLevelDesc = oucNextLevelDesc;
	}
}
