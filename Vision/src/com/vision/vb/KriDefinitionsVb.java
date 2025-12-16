package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class KriDefinitionsVb extends CommonVb{
	public String id = "";
	public String title = "";
	public String formula = "";
	private int	groupIdNT = 501;
	public String groupId = "-1";
	public int regionIdNT = 502;
	public String regionId = "-1";
	public int countryIdNT = 503;
	public String countryId = "-1";
	public int legalEntityIdNT = 504;
	public String legalEntityId = "-1";
	public String regblIdNT = "512";
	public String regblId = "-1";
	public String bslidNT = "508";
	public String bslId = "-1";
	public String baIdNT = "509";
	public String baId = "-1";
	public String lossCatgId = "-1";
	public String lossSubcatgId = "-1";
	public String acceptableRiskMin = "";
	public String acceptableRiskMax = "";
	public String lowRiskMin = "";
	public String lowRiskMax = "";
	public String mediumRiskMin = "";
	public String mediumRiskMax = "";
	public String highRiskMin = "";
	public String highRiskMax = "";
//	public String disable = "0";
	public int kridefinitionStatusNt = 1;
	public int kridefinitionStatus = -1;
	
	public int getGroupIdNT() {
		return groupIdNT;
	}
	public void setGroupIdNT(int groupIdNT) {
		this.groupIdNT = groupIdNT;
	}
	public int getRegionIdNT() {
		return regionIdNT;
	}
	public void setRegionIdNT(int regionIdNT) {
		this.regionIdNT = regionIdNT;
	}
	public int getCountryIdNT() {
		return countryIdNT;
	}
	public void setCountryIdNT(int countryIdNT) {
		this.countryIdNT = countryIdNT;
	}
	public int getLegalEntityIdNT() {
		return legalEntityIdNT;
	}
	public void setLegalEntityIdNT(int legalEntityIdNT) {
		this.legalEntityIdNT = legalEntityIdNT;
	}
	public String getRegblIdNT() {
		return regblIdNT;
	}
	public void setRegblIdNT(String regblIdNT) {
		this.regblIdNT = regblIdNT;
	}
	public String getBslidNT() {
		return bslidNT;
	}
	public void setBslidNT(String bslidNT) {
		this.bslidNT = bslidNT;
	}
	public String getBaIdNT() {
		return baIdNT;
	}
	public void setBaIdNT(String baIdNT) {
		this.baIdNT = baIdNT;
	}
	private List<KriDefinitionsDetVb> kriDefinitionsDetList = new ArrayList<KriDefinitionsDetVb>(0);
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getFormula() {
		return formula;
	}
	public void setFormula(String formula) {
		this.formula = formula;
	}
	public String getGroupId() {
		return groupId;
	}
	public void setGroupId(String groupId) {
		this.groupId = groupId;
	}
	public String getRegionId() {
		return regionId;
	}
	public void setRegionId(String regionId) {
		this.regionId = regionId;
	}
	public String getCountryId() {
		return countryId;
	}
	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}
	public String getLegalEntityId() {
		return legalEntityId;
	}
	public void setLegalEntityId(String legalEntityId) {
		this.legalEntityId = legalEntityId;
	}
	public String getRegblId() {
		return regblId;
	}
	public void setRegblId(String regblId) {
		this.regblId = regblId;
	}
	public String getBslId() {
		return bslId;
	}
	public void setBslId(String bslId) {
		this.bslId = bslId;
	}
	public String getBaId() {
		return baId;
	}
	public void setBaId(String baId) {
		this.baId = baId;
	}
	public String getLossCatgId() {
		return lossCatgId;
	}
	public void setLossCatgId(String lossCatgId) {
		this.lossCatgId = lossCatgId;
	}
	public String getLossSubcatgId() {
		return lossSubcatgId;
	}
	public void setLossSubcatgId(String lossSubcatgId) {
		this.lossSubcatgId = lossSubcatgId;
	}
	public String getAcceptableRiskMin() {
		return acceptableRiskMin;
	}
	public void setAcceptableRiskMin(String acceptableRiskMin) {
		this.acceptableRiskMin = acceptableRiskMin;
	}
	public String getAcceptableRiskMax() {
		return acceptableRiskMax;
	}
	public void setAcceptableRiskMax(String acceptableRiskMax) {
		this.acceptableRiskMax = acceptableRiskMax;
	}
	public String getLowRiskMin() {
		return lowRiskMin;
	}
	public void setLowRiskMin(String lowRiskMin) {
		this.lowRiskMin = lowRiskMin;
	}
	public String getLowRiskMax() {
		return lowRiskMax;
	}
	public void setLowRiskMax(String lowRiskMax) {
		this.lowRiskMax = lowRiskMax;
	}
	public String getMediumRiskMin() {
		return mediumRiskMin;
	}
	public void setMediumRiskMin(String mediumRiskMin) {
		this.mediumRiskMin = mediumRiskMin;
	}
	public String getMediumRiskMax() {
		return mediumRiskMax;
	}
	public void setMediumRiskMax(String mediumRiskMax) {
		this.mediumRiskMax = mediumRiskMax;
	}
	public String getHighRiskMin() {
		return highRiskMin;
	}
	public void setHighRiskMin(String highRiskMin) {
		this.highRiskMin = highRiskMin;
	}
	public String getHighRiskMax() {
		return highRiskMax;
	}
	public void setHighRiskMax(String highRiskMax) {
		this.highRiskMax = highRiskMax;
	}
/*	public String getDisable() {
		return disable;
	}
	public void setDisable(String disable) {
		this.disable = disable;
	}*/
	public List<KriDefinitionsDetVb> getKriDefinitionsDetList() {
		return kriDefinitionsDetList;
	}
	public void setKriDefinitionsDetList(
			List<KriDefinitionsDetVb> kriDefinitionsDetList) {
		this.kriDefinitionsDetList = kriDefinitionsDetList;
	}
	public int getKridefinitionStatusNt() {
		return kridefinitionStatusNt;
	}
	public void setKridefinitionStatusNt(int kridefinitionStatusNt) {
		this.kridefinitionStatusNt = kridefinitionStatusNt;
	}
	public int getKridefinitionStatus() {
		return kridefinitionStatus;
	}
	public void setKridefinitionStatus(int kridefinitionStatus) {
		this.kridefinitionStatus = kridefinitionStatus;
	}
}
