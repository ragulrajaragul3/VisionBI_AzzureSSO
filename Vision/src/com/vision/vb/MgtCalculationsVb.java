package com.vision.vb;

public class MgtCalculationsVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private int mgtLineLevel = 0;
	private String mgtLine = "";
	private int mgtSequence = 0;
	private String operand = "-1";
	private String mgtLineStart = "";
	private String mgtLineEnd = "";
	private int mgtCalcStatusNt = 0;
	private int mgtCalcStatus = -1;
	
	public int getMgtLineLevel() {
		return mgtLineLevel;
	}
	public void setMgtLineLevel(int mgtLineLevel) {
		this.mgtLineLevel = mgtLineLevel;
	}
	public String getMgtLine() {
		return mgtLine;
	}
	public void setMgtLine(String mgtLine) {
		this.mgtLine = mgtLine;
	}
	public int getMgtSequence() {
		return mgtSequence;
	}
	public void setMgtSequence(int mgtSequence) {
		this.mgtSequence = mgtSequence;
	}
	public String getOperand() {
		return operand;
	}
	public void setOperand(String operand) {
		this.operand = operand;
	}
	public String getMgtLineStart() {
		return mgtLineStart;
	}
	public void setMgtLineStart(String mgtLineStart) {
		this.mgtLineStart = mgtLineStart;
	}
	public String getMgtLineEnd() {
		return mgtLineEnd;
	}
	public void setMgtLineEnd(String mgtLineEnd) {
		this.mgtLineEnd = mgtLineEnd;
	}
	public int getMgtCalcStatusNt() {
		return mgtCalcStatusNt;
	}
	public void setMgtCalcStatusNt(int mgtCalcStatusNt) {
		this.mgtCalcStatusNt = mgtCalcStatusNt;
	}
	public int getMgtCalcStatus() {
		return mgtCalcStatus;
	}
	public void setMgtCalcStatus(int mgtCalcStatus) {
		this.mgtCalcStatus = mgtCalcStatus;
	}

}
