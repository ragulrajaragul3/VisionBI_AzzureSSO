package com.vision.vb;

public class MrlCalculationsVb extends CommonVb{
	private static final long serialVersionUID = -2091732809585799040L;
	private String mrlLine= "";
	private int balTypeNt=  0;
	private int balType=  -1;
	private String mrlSequence="";
	private String operand= "-1";
	private String sourceMrlLineStart= "";
	private String sourceMrlLineEnd= "";
	private int sourceBalTypeNt=  0;
	private int sourceBalType=  -1;
	private String mrlConstant="";
	private String periodYear="";
	private String periodMonth="";
	private int mrlCalcStatusNt=  0;
	private int mrlCalcStatus=  -1;
	private String balTypeDesc = "";
	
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
	public String getMrlSequence() {
		return mrlSequence;
	}
	public void setMrlSequence(String mrlSequence) {
		this.mrlSequence = mrlSequence;
	}
	public String getOperand() {
		return operand;
	}
	public void setOperand(String operand) {
		this.operand = operand;
	}
	public String getSourceMrlLineStart() {
		return sourceMrlLineStart;
	}
	public void setSourceMrlLineStart(String sourceMrlLineStart) {
		this.sourceMrlLineStart = sourceMrlLineStart;
	}
	public String getSourceMrlLineEnd() {
		return sourceMrlLineEnd;
	}
	public void setSourceMrlLineEnd(String sourceMrlLineEnd) {
		this.sourceMrlLineEnd = sourceMrlLineEnd;
	}
	public int getSourceBalTypeNt() {
		return sourceBalTypeNt;
	}
	public void setSourceBalTypeNt(int sourceBalTypeNt) {
		this.sourceBalTypeNt = sourceBalTypeNt;
	}
	public int getSourceBalType() {
		return sourceBalType;
	}
	public void setSourceBalType(int sourceBalType) {
		this.sourceBalType = sourceBalType;
	}
	public String getMrlConstant() {
		return mrlConstant;
	}
	public void setMrlConstant(String mrlConstant) {
		this.mrlConstant = mrlConstant;
	}
	public String getPeriodYear() {
		return periodYear;
	}
	public void setPeriodYear(String periodYear) {
		this.periodYear = periodYear;
	}
	public String getPeriodMonth() {
		return periodMonth;
	}
	public void setPeriodMonth(String periodMonth) {
		this.periodMonth = periodMonth;
	}
	public int getMrlCalcStatusNt() {
		return mrlCalcStatusNt;
	}
	public void setMrlCalcStatusNt(int mrlCalcStatusNt) {
		this.mrlCalcStatusNt = mrlCalcStatusNt;
	}
	public int getMrlCalcStatus() {
		return mrlCalcStatus;
	}
	public void setMrlCalcStatus(int mrlCalcStatus) {
		this.mrlCalcStatus = mrlCalcStatus;
	}
	public String getBalTypeDesc() {
		return balTypeDesc;
	}
	public void setBalTypeDesc(String balTypeDesc) {
		this.balTypeDesc = balTypeDesc;
	}
}
