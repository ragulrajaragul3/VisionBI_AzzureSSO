package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class OucAttributeLevelsVb extends CommonVb{
	private String	oucAttributeLevel="-1";
	private String	oucAttributeLevelDesc="";
	private String	oucAttrLevelDesc="";
	private int		oucAttLevelStatusNt=0;
	private int		oucAttLevelStatus=-1;
	private List<OucAttributesVb> oucAttributesList = new ArrayList<OucAttributesVb>(0);
	
	public String getOucAttributeLevel() {
		return oucAttributeLevel;
	}
	public void setOucAttributeLevel(String oucAttributeLevel) {
		this.oucAttributeLevel = oucAttributeLevel;
	}
	public String getOucAttributeLevelDesc() {
		return oucAttributeLevelDesc;
	}
	public void setOucAttributeLevelDesc(String oucAttributeLevelDesc) {
		this.oucAttributeLevelDesc = oucAttributeLevelDesc;
	}
	public String getOucAttrLevelDesc() {
		return oucAttrLevelDesc;
	}
	public void setOucAttrLevelDesc(String oucAttrLevelDesc) {
		this.oucAttrLevelDesc = oucAttrLevelDesc;
	}
	public int getOucAttLevelStatusNt() {
		return oucAttLevelStatusNt;
	}
	public void setOucAttLevelStatusNt(int oucAttLevelStatusNt) {
		this.oucAttLevelStatusNt = oucAttLevelStatusNt;
	}
	public int getOucAttLevelStatus() {
		return oucAttLevelStatus;
	}
	public void setOucAttLevelStatus(int oucAttLevelStatus) {
		this.oucAttLevelStatus = oucAttLevelStatus;
	}
	public List<OucAttributesVb> getOucAttributesList() {
		return oucAttributesList;
	}
	public void setOucAttributesList(List<OucAttributesVb> oucAttributesList) {
		this.oucAttributesList = oucAttributesList;
	}	
}
