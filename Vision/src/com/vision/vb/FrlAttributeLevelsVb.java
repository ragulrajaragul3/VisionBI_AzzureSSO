package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class FrlAttributeLevelsVb extends CommonVb{
	private String	frlAttributeLevel="-1";
	private String 	frlAttrLevelDesc="";
	private	String	frlAttributeLevelDesc="";
	private	int	frlAttLevelStatusNt=0;
	private	int	frlAttLevelStatus=-1;
	private List<FrlAttributesVb> frlAttributesList = new ArrayList<FrlAttributesVb>(0);
	
	public String getFrlAttributeLevel() {
		return frlAttributeLevel;
	}
	public void setFrlAttributeLevel(String frlAttributeLevel) {
		this.frlAttributeLevel = frlAttributeLevel;
	}
	public String getFrlAttrLevelDesc() {
		return frlAttrLevelDesc;
	}
	public void setFrlAttrLevelDesc(String frlAttrLevelDesc) {
		this.frlAttrLevelDesc = frlAttrLevelDesc;
	}
	public String getFrlAttributeLevelDesc() {
		return frlAttributeLevelDesc;
	}
	public void setFrlAttributeLevelDesc(String frlAttributeLevelDesc) {
		this.frlAttributeLevelDesc = frlAttributeLevelDesc;
	}
	public int getFrlAttLevelStatusNt() {
		return frlAttLevelStatusNt;
	}
	public void setFrlAttLevelStatusNt(int frlAttLevelStatusNt) {
		this.frlAttLevelStatusNt = frlAttLevelStatusNt;
	}
	public int getFrlAttLevelStatus() {
		return frlAttLevelStatus;
	}
	public void setFrlAttLevelStatus(int frlAttLevelStatus) {
		this.frlAttLevelStatus = frlAttLevelStatus;
	}
	public List<FrlAttributesVb> getFrlAttributesList() {
		return frlAttributesList;
	}
	public void setFrlAttributesList(List<FrlAttributesVb> frlAttributesList) {
		this.frlAttributesList = frlAttributesList;
	}
}
