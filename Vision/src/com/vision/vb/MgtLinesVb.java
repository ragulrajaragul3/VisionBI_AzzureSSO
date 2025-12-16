package com.vision.vb;

import java.util.ArrayList;
import java.util.List;


public class MgtLinesVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private int mgtLineLevel = 0;
	private String mgtLineLevelDesc = "";
	private int sourceTypeNt = 0;
	private int sourceType = -1;
	private String mgtLine = "";
	private String mgtLineShortDesc = "";
	private String mgtLineDescription = "";
	private int ytdCalcNt = 0;
	private int ytdCalc = -1;
	private int signChange = 0;
	private String betterWorseInd = "";
	private String conversion = "";
	private int mgtTypeNt = 0;
	private int mgtType = -1;
	private int mgtStatusNt = 0;
	private int mgtStatus = -1;
	private int pendingRecordsCount = 0;
	private int calculationRecordsCount = 0;
	private List<MgtCalculationsVb> mgtCalculations = new ArrayList<MgtCalculationsVb>(0);
	
	public boolean compare(MgtLinesVb lObject) {
		if(lObject == null){return true;}
		if(this.getMgtLineLevel()!= 0 && lObject.mgtLineLevel != 0)
		if(this.getMgtLine() != null && lObject.mgtLine !=null && this.mgtLine.trim().equalsIgnoreCase(lObject.mgtLine.trim()))	
		if(this.getMgtLineShortDesc() != null && lObject.mgtLineShortDesc !=null && this.mgtLineShortDesc.trim().equalsIgnoreCase(lObject.mgtLineShortDesc.trim()))
		if(this.getMgtLineDescription() != null && lObject.mgtLineDescription !=null && this.mgtLineDescription.trim().equalsIgnoreCase(lObject.mgtLineDescription.trim()))
		if(this.getSourceType()== lObject.sourceType)
		if(this.getMgtType()== lObject.mgtType)
		if(this.getYtdCalc()== lObject.ytdCalc)
		if(this.getSignChange()== lObject.signChange)
		if(this.getBetterWorseInd() != null && lObject.betterWorseInd !=null && this.betterWorseInd.trim().equalsIgnoreCase(lObject.betterWorseInd.trim()))	
		if(this.getConversion() != null && lObject.conversion !=null && this.conversion.trim().equalsIgnoreCase(lObject.conversion.trim()))
		if(this.getMgtStatusNt() == lObject.mgtStatusNt)
		if(this.getMgtStatus() == lObject.mgtStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;

		return false;
	}
	public int getMgtLineLevel() {
		return mgtLineLevel;
	}
	public void setMgtLineLevel(int mgtLineLevel) {
		this.mgtLineLevel = mgtLineLevel;
	}
	public String getMgtLineLevelDesc() {
		return mgtLineLevelDesc;
	}
	public void setMgtLineLevelDesc(String mgtLineLevelDesc) {
		this.mgtLineLevelDesc = mgtLineLevelDesc;
	}
	public int getSourceTypeNt() {
		return sourceTypeNt;
	}
	public void setSourceTypeNt(int sourceTypeNt) {
		this.sourceTypeNt = sourceTypeNt;
	}
	public int getSourceType() {
		return sourceType;
	}
	public void setSourceType(int sourceType) {
		this.sourceType = sourceType;
	}
	public String getMgtLine() {
		return mgtLine;
	}
	public void setMgtLine(String mgtLine) {
		this.mgtLine = mgtLine;
	}
	public String getMgtLineShortDesc() {
		return mgtLineShortDesc;
	}
	public void setMgtLineShortDesc(String mgtLineShortDesc) {
		this.mgtLineShortDesc = mgtLineShortDesc;
	}
	public String getMgtLineDescription() {
		return mgtLineDescription;
	}
	public void setMgtLineDescription(String mgtLineDescription) {
		this.mgtLineDescription = mgtLineDescription;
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
	public int getSignChange() {
		return signChange;
	}
	public void setSignChange(int signChange) {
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
	public int getMgtTypeNt() {
		return mgtTypeNt;
	}
	public void setMgtTypeNt(int mgtTypeNt) {
		this.mgtTypeNt = mgtTypeNt;
	}
	public int getMgtType() {
		return mgtType;
	}
	public void setMgtType(int mgtType) {
		this.mgtType = mgtType;
	}
	public int getMgtStatusNt() {
		return mgtStatusNt;
	}
	public void setMgtStatusNt(int mgtStatusNt) {
		this.mgtStatusNt = mgtStatusNt;
	}
	public int getMgtStatus() {
		return mgtStatus;
	}
	public void setMgtStatus(int mgtStatus) {
		this.mgtStatus = mgtStatus;
	}
	public List<MgtCalculationsVb> getMgtCalculations() {
		return mgtCalculations;
	}
	public void setMgtCalculations(List<MgtCalculationsVb> mgtCalculations) {
		this.mgtCalculations = mgtCalculations;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}

	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public int getCalculationRecordsCount() {
		return calculationRecordsCount;
	}
	public void setCalculationRecordsCount(int calculationRecordsCount) {
		this.calculationRecordsCount = calculationRecordsCount;
	}
}
