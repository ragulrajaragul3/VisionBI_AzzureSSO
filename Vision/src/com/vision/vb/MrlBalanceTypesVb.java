package com.vision.vb;

public class MrlBalanceTypesVb extends CommonVb{
	private static final long serialVersionUID = 6250006302651147542L;
	private String mrlLine = "";
	private int balTypeNt=  0;
	private int balType=  -1;
	private int ytdCalcNt=  0;
	private int ytdCalc=  -2;
	private String signChange = "0";
	private String betterWorseInd= "-1";
	private String conversion= "-1";
	private int mrlBalStatusNt =  0;
	private int mrlBalStatus = -1;
	
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public int getBalType() {
		return balType;
	}
	public void setBalType(int balType) {
		this.balType = balType;
	}
	public int getYtdCalcNt() {
		return ytdCalcNt;
	}
	public void setYtdCalcNt(int ytdCalcNt) {
		this.ytdCalcNt = ytdCalcNt;
	}
	public int getYtdCalc() {
		return ytdCalc;
	}
	public void setYtdCalc(int ytdCalc) {
		this.ytdCalc = ytdCalc;
	}
	public String getSignChange() {
		return signChange;
	}
	public void setSignChange(String signChange) {
		this.signChange = signChange;
	}
	public String getBetterWorseInd() {
		return betterWorseInd;
	}
	public void setBetterWorseInd(String betterWorseInd) {
		this.betterWorseInd = betterWorseInd;
	}
	public String getConversion() {
		return conversion;
	}
	public void setConversion(String conversion) {
		this.conversion = conversion;
	}
	public int getMrlBalStatusNt() {
		return mrlBalStatusNt;
	}
	public void setMrlBalStatusNt(int mrlBalStatusNt) {
		this.mrlBalStatusNt = mrlBalStatusNt;
	}
	public int getMrlBalStatus() {
		return mrlBalStatus;
	}
	public void setMrlBalStatus(int mrlBalStatus) {
		this.mrlBalStatus = mrlBalStatus;
	}
}
