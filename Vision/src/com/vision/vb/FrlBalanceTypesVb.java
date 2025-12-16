package com.vision.vb;

public class FrlBalanceTypesVb extends CommonVb {
	private static final long serialVersionUID = 3750706045717067719L;
	private String frlLine = "";
	private int balTypeNt=  0;
	private int balType=  -1;
	private int ytdCalcNt=  0;
	private int ytdCalc=  -1;
	private String signChange = "0";
	private String betterWorseInd= "-1";
	private String conversion= "-1";
	private int frlBalStatusNt =  0;
	private int frlBalStatus = -1;
	
	public String getFrlLine() {
		return frlLine;
	}
	public void setFrlLine(String frlLine) {
		this.frlLine = frlLine;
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
	public int getFrlBalStatusNt() {
		return frlBalStatusNt;
	}
	public void setFrlBalStatusNt(int frlBalStatusNt) {
		this.frlBalStatusNt = frlBalStatusNt;
	}
	public int getFrlBalStatus() {
		return frlBalStatus;
	}
	public void setFrlBalStatus(int frlBalStatus) {
		this.frlBalStatus = frlBalStatus;
	}
}
