package com.vision.vb;

public class FrlCalculationsVb extends CommonVb {
	private static final long serialVersionUID = 8348740495485193008L;
	private String frlLine= "";
	private int balTypeNt=  0;
	private int balType=  -1;
	private String frlSequence="";
	private String operand= "-1";
	private String sourceFrlLineStart= "";
	private String sourceFrlLineEnd= "";
	private int sourceBalTypeNt=  0;
	private int sourceBalType=  -1;
	private String frlConstant="";
	private String periodYear="";
	private String periodMonth="";
	private int frlCalcStatusNt=  0;
	private int frlCalcStatus=  -1;
	private String balTypeDesc = "";
	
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
	public String getFrlSequence() {
		return frlSequence;
	}
	public void setFrlSequence(String frlSequence) {
		this.frlSequence = frlSequence;
	}
	public String getOperand() {
		return operand;
	}
	public void setOperand(String operand) {
		this.operand = operand;
	}
	public String getSourceFrlLineStart() {
		return sourceFrlLineStart;
	}
	public void setSourceFrlLineStart(String sourceFrlLineStart) {
		this.sourceFrlLineStart = sourceFrlLineStart;
	}
	public String getSourceFrlLineEnd() {
		return sourceFrlLineEnd;
	}
	public void setSourceFrlLineEnd(String sourceFrlLineEnd) {
		this.sourceFrlLineEnd = sourceFrlLineEnd;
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
	public String getFrlConstant() {
		return frlConstant;
	}
	public void setFrlConstant(String frlConstant) {
		this.frlConstant = frlConstant;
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
	public int getFrlCalcStatusNt() {
		return frlCalcStatusNt;
	}
	public void setFrlCalcStatusNt(int frlCalcStatusNt) {
		this.frlCalcStatusNt = frlCalcStatusNt;
	}
	public int getFrlCalcStatus() {
		return frlCalcStatus;
	}
	public void setFrlCalcStatus(int frlCalcStatus) {
		this.frlCalcStatus = frlCalcStatus;
	}
	public String getBalTypeDesc() {
		return balTypeDesc;
	}
	public void setBalTypeDesc(String balTypeDesc) {
		this.balTypeDesc = balTypeDesc;
	}
}
