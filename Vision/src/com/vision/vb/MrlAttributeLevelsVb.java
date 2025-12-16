package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class MrlAttributeLevelsVb extends CommonVb{
	private String	mrlAttributeLevel="-1";
	private String 	mrlAttrLevelDesc="";
	private	String	mrlAttributeLevelDesc="";
	private	int	mrlAttLevelStatusNt=0;
	private	int	mrlAttLevelStatus=-1;
	private List<MrlAttributesVb> mrlAttributesList = new ArrayList<MrlAttributesVb>(0);
	
	public String getMrlAttributeLevel() {
		return mrlAttributeLevel;
	}
	public void setMrlAttributeLevel(String mrlAttributeLevel) {
		this.mrlAttributeLevel = mrlAttributeLevel;
	}
	public String getMrlAttrLevelDesc() {
		return mrlAttrLevelDesc;
	}
	public void setMrlAttrLevelDesc(String mrlAttrLevelDesc) {
		this.mrlAttrLevelDesc = mrlAttrLevelDesc;
	}
	public String getMrlAttributeLevelDesc() {
		return mrlAttributeLevelDesc;
	}
	public void setMrlAttributeLevelDesc(String mrlAttributeLevelDesc) {
		this.mrlAttributeLevelDesc = mrlAttributeLevelDesc;
	}
	public int getMrlAttLevelStatusNt() {
		return mrlAttLevelStatusNt;
	}
	public void setMrlAttLevelStatusNt(int mrlAttLevelStatusNt) {
		this.mrlAttLevelStatusNt = mrlAttLevelStatusNt;
	}
	public int getMrlAttLevelStatus() {
		return mrlAttLevelStatus;
	}
	public void setMrlAttLevelStatus(int mrlAttLevelStatus) {
		this.mrlAttLevelStatus = mrlAttLevelStatus;
	}
	public List<MrlAttributesVb> getMrlAttributesList() {
		return mrlAttributesList;
	}
	public void setMrlAttributesList(List<MrlAttributesVb> mrlAttributesList) {
		this.mrlAttributesList = mrlAttributesList;
	}
}
