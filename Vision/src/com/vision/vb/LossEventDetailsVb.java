package com.vision.vb;

public class LossEventDetailsVb extends CommonVb{
	
	private String	title = "";
	private int	id = 0;
	private int	groupIdNT = 501;
	private int	groupId = -1;
	public int regionIdNT = 502;
	public int regionId = -1;
	public int countryIdNT = 503;
	public int countryId = -1;
	public int legalEntityIdNT = 504;
	public int legalEntityId = -1;
	private int	lossTypeIdNT = 505;
	private int	lossTypeId = -1;
	private String dateOfOccurence = "";
	private String dateOfDiscovery = "";
	private String dateOfAccounting = "";
	private String dateOfContigentLiablity = "";
	private String dateOfContigentSettlement = "";
	private String dateOfFirstRiskTranPay = "";
	private String dateOfLastRiskTranPay = "";
	private int lossCatgId = -1;
	private int lossCatgSubId = -1;
	private int intBlidNT = 507;
	private int intBlid = -1;
	private int bslidNT = 508;
	private int bslid = -1;
	private int baidNT = 509;
	private int baid = -1;
	private String grossSale = "";
	private String unrealizedLoss = "";
	private String directRecoveries = "";
	private int insuranceRecoverIdNT = 510;
	private int insuranceRecoverId = -1;
	private String insuranceRecoveries = "";
	private int lossActIdNT = 511;
	private int lossActId = -1;
	private String dateCreated = "";
	private String dateUpdated = "";
	private String remarks = "";
	private int	statusNt =  1;
	private int	status =  -1;
	
	public int getStatusNt() {
		return statusNt;
	}
	public void setStatusNt(int statusNt) {
		this.statusNt = statusNt;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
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
	public int getLossTypeIdNT() {
		return lossTypeIdNT;
	}
	public void setLossTypeIdNT(int lossTypeIdNT) {
		this.lossTypeIdNT = lossTypeIdNT;
	}
	public int getIntBlidNT() {
		return intBlidNT;
	}
	public void setIntBlidNT(int intBlidNT) {
		this.intBlidNT = intBlidNT;
	}
	public int getBslidNT() {
		return bslidNT;
	}
	public void setBslidNT(int bslidNT) {
		this.bslidNT = bslidNT;
	}
	public int getBaidNT() {
		return baidNT;
	}
	public void setBaidNT(int baidNT) {
		this.baidNT = baidNT;
	}
	public int getInsuranceRecoverIdNT() {
		return insuranceRecoverIdNT;
	}
	public void setInsuranceRecoverIdNT(int insuranceRecoverIdNT) {
		this.insuranceRecoverIdNT = insuranceRecoverIdNT;
	}
	public int getLossActIdNT() {
		return lossActIdNT;
	}
	public void setLossActIdNT(int lossActIdNT) {
		this.lossActIdNT = lossActIdNT;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getGroupId() {
		return groupId;
	}
	public void setGroupId(int groupId) {
		this.groupId = groupId;
	}
	public int getRegionId() {
		return regionId;
	}
	public void setRegionId(int regionId) {
		this.regionId = regionId;
	}
	public int getCountryId() {
		return countryId;
	}
	public void setCountryId(int countryId) {
		this.countryId = countryId;
	}
	public int getLegalEntityId() {
		return legalEntityId;
	}
	public void setLegalEntityId(int legalEntityId) {
		this.legalEntityId = legalEntityId;
	}
	public int getLossTypeId() {
		return lossTypeId;
	}
	public void setLossTypeId(int lossTypeId) {
		this.lossTypeId = lossTypeId;
	}
	public String getDateOfOccurence() {
		return dateOfOccurence;
	}
	public void setDateOfOccurence(String dateOfOccurence) {
		this.dateOfOccurence = dateOfOccurence;
	}
	public String getDateOfDiscovery() {
		return dateOfDiscovery;
	}
	public void setDateOfDiscovery(String dateOfDiscovery) {
		this.dateOfDiscovery = dateOfDiscovery;
	}
	public String getDateOfAccounting() {
		return dateOfAccounting;
	}
	public void setDateOfAccounting(String dateOfAccounting) {
		this.dateOfAccounting = dateOfAccounting;
	}
	public String getDateOfContigentLiablity() {
		return dateOfContigentLiablity;
	}
	public void setDateOfContigentLiablity(String dateOfContigentLiablity) {
		this.dateOfContigentLiablity = dateOfContigentLiablity;
	}
	public String getDateOfContigentSettlement() {
		return dateOfContigentSettlement;
	}
	public void setDateOfContigentSettlement(String dateOfContigentSettlement) {
		this.dateOfContigentSettlement = dateOfContigentSettlement;
	}
	public String getDateOfFirstRiskTranPay() {
		return dateOfFirstRiskTranPay;
	}
	public void setDateOfFirstRiskTranPay(String dateOfFirstRiskTranPay) {
		this.dateOfFirstRiskTranPay = dateOfFirstRiskTranPay;
	}
	public String getDateOfLastRiskTranPay() {
		return dateOfLastRiskTranPay;
	}
	public void setDateOfLastRiskTranPay(String dateOfLastRiskTranPay) {
		this.dateOfLastRiskTranPay = dateOfLastRiskTranPay;
	}
	public int getLossCatgId() {
		return lossCatgId;
	}
	public void setLossCatgId(int lossCatgId) {
		this.lossCatgId = lossCatgId;
	}
	public int getLossCatgSubId() {
		return lossCatgSubId;
	}
	public void setLossCatgSubId(int lossCatgSubId) {
		this.lossCatgSubId = lossCatgSubId;
	}
	public int getIntBlid() {
		return intBlid;
	}
	public void setIntBlid(int intBlid) {
		this.intBlid = intBlid;
	}
	public int getBslid() {
		return bslid;
	}
	public void setBslid(int bslid) {
		this.bslid = bslid;
	}
	public int getBaid() {
		return baid;
	}
	public void setBaid(int baid) {
		this.baid = baid;
	}
	public String getGrossSale() {
		return grossSale;
	}
	public void setGrossSale(String grossSale) {
		this.grossSale = grossSale;
	}
	public String getUnrealizedLoss() {
		return unrealizedLoss;
	}
	public void setUnrealizedLoss(String unrealizedLoss) {
		this.unrealizedLoss = unrealizedLoss;
	}
	public String getDirectRecoveries() {
		return directRecoveries;
	}
	public void setDirectRecoveries(String directRecoveries) {
		this.directRecoveries = directRecoveries;
	}
	public int getInsuranceRecoverId() {
		return insuranceRecoverId;
	}
	public void setInsuranceRecoverId(int insuranceRecoverId) {
		this.insuranceRecoverId = insuranceRecoverId;
	}
	public String getInsuranceRecoveries() {
		return insuranceRecoveries;
	}
	public void setInsuranceRecoveries(String insuranceRecoveries) {
		this.insuranceRecoveries = insuranceRecoveries;
	}
	public int getLossActId() {
		return lossActId;
	}
	public void setLossActId(int lossActId) {
		this.lossActId = lossActId;
	}
	public String getDateCreated() {
		return dateCreated;
	}
	public void setDateCreated(String dateCreated) {
		this.dateCreated = dateCreated;
	}
	public String getDateUpdated() {
		return dateUpdated;
	}
	public void setDateUpdated(String dateUpdated) {
		this.dateUpdated = dateUpdated;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	
		
	
}
