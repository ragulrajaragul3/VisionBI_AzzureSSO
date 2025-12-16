package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class MrlLinesVb extends CommonVb {

	private static final long serialVersionUID = 8563866979125072164L;
	private String mrlLine  = "";
	private String mrlDescription = "";
	private String mrlShortDesc  = "";
	private int sourceTypeNt= 0;
	private int sourceType= -1;
	private int mrlTypeNt= 0;
	private int mrlType= -1;
	private String mrlControlLineBs = "";
	private String mrlControlLinePl = "";
	private String mrlAttribute01 = "";
	private String mrlAttribute02 = "";
	private String mrlAttribute03 = "";
	private String mrlAttribute04 = "";
	private String mrlAttribute05 = "";
	private String mrlAttribute06 = "";
	private String mrlAttribute07 = "";
	private String mrlAttribute08 = "";
	private String mrlAttribute09 = "";
	private String mrlAttribute10 = "";
	private String mrlAttribute01Desc = "";
	private String mrlAttribute02Desc = "";
	private String mrlAttribute03Desc = "";
	private String mrlAttribute04Desc = "";
	private String mrlAttribute05Desc = "";
	private String mrlAttribute06Desc = "";
	private String mrlAttribute07Desc = "";
	private String mrlAttribute08Desc = "";
	private String mrlAttribute09Desc = "";
	private String mrlAttribute10Desc = "";
	private String mrlControlLineBsDesc = "";
	private String mrlControlLinePlDesc = "";
	private int mrlStatusNt = 0; 
	private int mrlStatus = -1;
	private List<MrlBalanceTypesVb> mrlBalanceTypeList = new ArrayList<MrlBalanceTypesVb>(0);
	private List<MrlCalculationsVb> mrlCalculationsList = new ArrayList<MrlCalculationsVb>(0);
	private List<MrlMappingsVb> mrlMappingList = new ArrayList<MrlMappingsVb>(0);
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getMrlDescription() {
		return mrlDescription;
	}
	public void setMrlDescription(String mrlDescription) {
		this.mrlDescription = mrlDescription;
	}
	public String getMrlShortDesc() {
		return mrlShortDesc;
	}
	public void setMrlShortDesc(String mrlShortDesc) {
		this.mrlShortDesc = mrlShortDesc;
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
	public int getMrlTypeNt() {
		return mrlTypeNt;
	}
	public void setMrlTypeNt(int mrlTypeNt) {
		this.mrlTypeNt = mrlTypeNt;
	}
	public int getMrlType() {
		return mrlType;
	}
	public void setMrlType(int mrlType) {
		this.mrlType = mrlType;
	}
	public String getMrlControlLineBs() {
		return mrlControlLineBs;
	}
	public void setMrlControlLineBs(String mrlControlLineBs) {
		this.mrlControlLineBs = mrlControlLineBs;
	}
	public String getMrlControlLinePl() {
		return mrlControlLinePl;
	}
	public void setMrlControlLinePl(String mrlControlLinePl) {
		this.mrlControlLinePl = mrlControlLinePl;
	}
	public String getMrlAttribute01() {
		return mrlAttribute01;
	}
	public void setMrlAttribute01(String mrlAttribute01) {
		this.mrlAttribute01 = mrlAttribute01;
	}
	public String getMrlAttribute02() {
		return mrlAttribute02;
	}
	public void setMrlAttribute02(String mrlAttribute02) {
		this.mrlAttribute02 = mrlAttribute02;
	}
	public String getMrlAttribute03() {
		return mrlAttribute03;
	}
	public void setMrlAttribute03(String mrlAttribute03) {
		this.mrlAttribute03 = mrlAttribute03;
	}
	public String getMrlAttribute04() {
		return mrlAttribute04;
	}
	public void setMrlAttribute04(String mrlAttribute04) {
		this.mrlAttribute04 = mrlAttribute04;
	}
	public String getMrlAttribute05() {
		return mrlAttribute05;
	}
	public void setMrlAttribute05(String mrlAttribute05) {
		this.mrlAttribute05 = mrlAttribute05;
	}
	public String getMrlAttribute06() {
		return mrlAttribute06;
	}
	public void setMrlAttribute06(String mrlAttribute06) {
		this.mrlAttribute06 = mrlAttribute06;
	}
	public String getMrlAttribute07() {
		return mrlAttribute07;
	}
	public void setMrlAttribute07(String mrlAttribute07) {
		this.mrlAttribute07 = mrlAttribute07;
	}
	public String getMrlAttribute08() {
		return mrlAttribute08;
	}
	public void setMrlAttribute08(String mrlAttribute08) {
		this.mrlAttribute08 = mrlAttribute08;
	}
	public String getMrlAttribute09() {
		return mrlAttribute09;
	}
	public void setMrlAttribute09(String mrlAttribute09) {
		this.mrlAttribute09 = mrlAttribute09;
	}
	public String getMrlAttribute10() {
		return mrlAttribute10;
	}
	public void setMrlAttribute10(String mrlAttribute10) {
		this.mrlAttribute10 = mrlAttribute10;
	}
	public String getMrlAttribute01Desc() {
		return mrlAttribute01Desc;
	}
	public void setMrlAttribute01Desc(String mrlAttribute01Desc) {
		this.mrlAttribute01Desc = mrlAttribute01Desc;
	}
	public String getMrlAttribute02Desc() {
		return mrlAttribute02Desc;
	}
	public void setMrlAttribute02Desc(String mrlAttribute02Desc) {
		this.mrlAttribute02Desc = mrlAttribute02Desc;
	}
	public String getMrlAttribute03Desc() {
		return mrlAttribute03Desc;
	}
	public void setMrlAttribute03Desc(String mrlAttribute03Desc) {
		this.mrlAttribute03Desc = mrlAttribute03Desc;
	}
	public String getMrlAttribute04Desc() {
		return mrlAttribute04Desc;
	}
	public void setMrlAttribute04Desc(String mrlAttribute04Desc) {
		this.mrlAttribute04Desc = mrlAttribute04Desc;
	}
	public String getMrlAttribute05Desc() {
		return mrlAttribute05Desc;
	}
	public void setMrlAttribute05Desc(String mrlAttribute05Desc) {
		this.mrlAttribute05Desc = mrlAttribute05Desc;
	}
	public String getMrlAttribute06Desc() {
		return mrlAttribute06Desc;
	}
	public void setMrlAttribute06Desc(String mrlAttribute06Desc) {
		this.mrlAttribute06Desc = mrlAttribute06Desc;
	}
	public String getMrlAttribute07Desc() {
		return mrlAttribute07Desc;
	}
	public void setMrlAttribute07Desc(String mrlAttribute07Desc) {
		this.mrlAttribute07Desc = mrlAttribute07Desc;
	}
	public String getMrlAttribute08Desc() {
		return mrlAttribute08Desc;
	}
	public void setMrlAttribute08Desc(String mrlAttribute08Desc) {
		this.mrlAttribute08Desc = mrlAttribute08Desc;
	}
	public String getMrlAttribute09Desc() {
		return mrlAttribute09Desc;
	}
	public void setMrlAttribute09Desc(String mrlAttribute09Desc) {
		this.mrlAttribute09Desc = mrlAttribute09Desc;
	}
	public String getMrlAttribute10Desc() {
		return mrlAttribute10Desc;
	}
	public void setMrlAttribute10Desc(String mrlAttribute10Desc) {
		this.mrlAttribute10Desc = mrlAttribute10Desc;
	}
	public String getMrlControlLineBsDesc() {
		return mrlControlLineBsDesc;
	}
	public void setMrlControlLineBsDesc(String mrlControlLineBsDesc) {
		this.mrlControlLineBsDesc = mrlControlLineBsDesc;
	}
	public String getMrlControlLinePlDesc() {
		return mrlControlLinePlDesc;
	}
	public void setMrlControlLinePlDesc(String mrlControlLinePlDesc) {
		this.mrlControlLinePlDesc = mrlControlLinePlDesc;
	}
	public int getMrlStatusNt() {
		return mrlStatusNt;
	}
	public void setMrlStatusNt(int mrlStatusNt) {
		this.mrlStatusNt = mrlStatusNt;
	}
	public int getMrlStatus() {
		return mrlStatus;
	}
	public void setMrlStatus(int mrlStatus) {
		this.mrlStatus = mrlStatus;
	}
	public List<MrlBalanceTypesVb> getMrlBalanceTypeList() {
		return mrlBalanceTypeList;
	}
	public void setMrlBalanceTypeList(List<MrlBalanceTypesVb> mrlBalanceTypeList) {
		this.mrlBalanceTypeList = mrlBalanceTypeList;
	}
	public List<MrlCalculationsVb> getMrlCalculationsList() {
		return mrlCalculationsList;
	}
	public void setMrlCalculationsList(List<MrlCalculationsVb> mrlCalculationsList) {
		this.mrlCalculationsList = mrlCalculationsList;
	}
	public boolean compare(MrlLinesVb pObject){
		if(!this.mrlLine.equals(pObject.mrlLine)
				|| ! this.mrlLine.trim().equals(pObject.mrlLine)
				|| ! this.mrlDescription.trim().equals(pObject.mrlDescription)
				|| ! this.mrlShortDesc.trim().equals(pObject.mrlShortDesc)
				|| this.sourceTypeNt!=pObject.sourceTypeNt
				|| this.sourceType!=pObject.sourceType
				|| this.mrlTypeNt!=pObject.mrlTypeNt
				|| this.mrlType!=pObject.mrlType
				|| ! this.mrlControlLineBs.trim().equals(pObject.mrlControlLineBs)
				|| ! this.mrlControlLinePl.trim().equals(pObject.mrlControlLinePl)
				|| ! this.mrlAttribute01.trim().equals(pObject.mrlAttribute01)
				|| ! this.mrlAttribute02.trim().equals(pObject.mrlAttribute02)
				|| ! this.mrlAttribute03.trim().equals(pObject.mrlAttribute03)
				|| ! this.mrlAttribute04.trim().equals(pObject.mrlAttribute04)
				|| ! this.mrlAttribute05.trim().equals(pObject.mrlAttribute05)
				|| ! this.mrlAttribute06.trim().equals(pObject.mrlAttribute06)
				|| ! this.mrlAttribute07.trim().equals(pObject.mrlAttribute07)
				|| ! this.mrlAttribute08.trim().equals(pObject.mrlAttribute08)
				|| ! this.mrlAttribute09.trim().equals(pObject.mrlAttribute09)
				|| ! this.mrlAttribute10.trim().equals(pObject.mrlAttribute10)
				||   this.mrlStatus!=pObject.mrlStatus
				){
			return false;
		}

		return true;
	}
	public List<MrlMappingsVb> getMrlMappingList() {
		return mrlMappingList;
	}
	public void setMrlMappingList(List<MrlMappingsVb> mrlMappingList) {
		this.mrlMappingList = mrlMappingList;
	}	
}
