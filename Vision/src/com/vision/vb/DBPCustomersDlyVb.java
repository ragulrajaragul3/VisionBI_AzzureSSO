package com.vision.vb;

public class DBPCustomersDlyVb extends CommonVb{
	private static final long serialVersionUID = -2734526181093352836L;
	private String	country = "";
	private String	leBook = "";
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	customerId = "";
	private int		dbpStatusAt = 0;
	private String	dbpStatus = "-1";
	private String	dbpStatusDescription = "";
	private String	originalvalue = ""; 
	private String	originalvalueDescription = "";
	private String	correctvalue = ""; 
	private int		errorCount = 0;
	private String 	description = "";
	private String 	status = "";
	private	String	customerOpenDate="";
	private	String	customerName="";
	private	String	customerAcronym="";
	private	String	visionOuc="";
	private	int		visionSbuAt=0;
	private	String	visionSbu="";
	private	String	globalCustomerId="";
	private	String	naicsCode="";
	private	int		cbOrgCodeAt=0;
	private	String	cbOrgCode="";
	private	int		cbEconomicActCodeAt=0;
	private	String	cbEconomicActCode="";
	private	String	cbDomicile="";
	private	String	cbNationality="";
	private	String	cbResidence="";
	private	String	cbMajorPartyIndicator="";
	private	int		customerIdTypeAt=0;
	private	String	customerIdType="";
	private	String	idDetails="";
	private	String	primaryCid="";
	private	String	parentCid="";
	private	String	ultimateParent="";
	private	String	customerHierarchy1="";
	private	String	customerHierarchy2="";
	private	String	customerHierarchy3="";
	private	String	accountOfficer="";
	private	int		creditClassificationAt=0;
	private	String	creditClassification="";
	private	int		externalRiskRatingAt=0;
	private	String	externalRiskRating="";
	private	int		obligorRiskRatingAt=0;
	private	String	obligorRiskRating="";
	private	int		relatedPartyAt=0;
	private	String	relatedParty="";
	private	int		customerTieringAt=0;
	private	String	customerTiering="";
	private	int		salesAcquisitionChannelAt=0;
	private	String	salesAcquisitionChannel="";
	private	String	marketingCampaign="";
	private	String	crosssaleReferId="";
	private	String	customerIndicator="";
	private	String	numOfAccounts="";
	private	String	customerAttribute1="";
	private	String	customerAttribute2="";
	private	String	customerAttribute3="";
	private	int		customerStatusNt=0;
	private	int		customerStatus =-1;
	private	int		customerSexAT=0;
	private	String	customerSex=  "";
	private	String	commAddress1="";
	private	String	commAddress2="";
	private	String	commPinCode="";
	private	String	phoneNumber="";
	private	int		commStateAt=0;
	private	String	commState="";
	private	int		commCityAt=0;
	private	String	commCity="";
	public boolean updateAll= false;
	
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public int getDbpStatusAt() {
		return dbpStatusAt;
	}
	public void setDbpStatusAt(int dbpStatusAt) {
		this.dbpStatusAt = dbpStatusAt;
	}
	public String getDbpStatus() {
		return dbpStatus;
	}
	public void setDbpStatus(String dbpStatus) {
		this.dbpStatus = dbpStatus;
	}
	public String getDbpStatusDescription() {
		return dbpStatusDescription;
	}
	public void setDbpStatusDescription(String dbpStatusDescription) {
		this.dbpStatusDescription = dbpStatusDescription;
	}
	public String getOriginalvalue() {
		return originalvalue;
	}
	public void setOriginalvalue(String originalvalue) {
		this.originalvalue = originalvalue;
	}
	public String getOriginalvalueDescription() {
		return originalvalueDescription;
	}
	public void setOriginalvalueDescription(String originalvalueDescription) {
		this.originalvalueDescription = originalvalueDescription;
	}
	public String getCorrectvalue() {
		return correctvalue;
	}
	public void setCorrectvalue(String correctvalue) {
		this.correctvalue = correctvalue;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCustomerOpenDate() {
		return customerOpenDate;
	}
	public void setCustomerOpenDate(String customerOpenDate) {
		this.customerOpenDate = customerOpenDate;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerAcronym() {
		return customerAcronym;
	}
	public void setCustomerAcronym(String customerAcronym) {
		this.customerAcronym = customerAcronym;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public int getVisionSbuAt() {
		return visionSbuAt;
	}
	public void setVisionSbuAt(int visionSbuAt) {
		this.visionSbuAt = visionSbuAt;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public String getGlobalCustomerId() {
		return globalCustomerId;
	}
	public void setGlobalCustomerId(String globalCustomerId) {
		this.globalCustomerId = globalCustomerId;
	}
	public String getNaicsCode() {
		return naicsCode;
	}
	public void setNaicsCode(String naicsCode) {
		this.naicsCode = naicsCode;
	}
	public int getCbOrgCodeAt() {
		return cbOrgCodeAt;
	}
	public void setCbOrgCodeAt(int cbOrgCodeAt) {
		this.cbOrgCodeAt = cbOrgCodeAt;
	}
	public String getCbOrgCode() {
		return cbOrgCode;
	}
	public void setCbOrgCode(String cbOrgCode) {
		this.cbOrgCode = cbOrgCode;
	}
	public int getCbEconomicActCodeAt() {
		return cbEconomicActCodeAt;
	}
	public void setCbEconomicActCodeAt(int cbEconomicActCodeAt) {
		this.cbEconomicActCodeAt = cbEconomicActCodeAt;
	}
	public String getCbEconomicActCode() {
		return cbEconomicActCode;
	}
	public void setCbEconomicActCode(String cbEconomicActCode) {
		this.cbEconomicActCode = cbEconomicActCode;
	}
	public String getCbDomicile() {
		return cbDomicile;
	}
	public void setCbDomicile(String cbDomicile) {
		this.cbDomicile = cbDomicile;
	}
	public String getCbNationality() {
		return cbNationality;
	}
	public void setCbNationality(String cbNationality) {
		this.cbNationality = cbNationality;
	}
	public String getCbResidence() {
		return cbResidence;
	}
	public void setCbResidence(String cbResidence) {
		this.cbResidence = cbResidence;
	}
	public String getCbMajorPartyIndicator() {
		return cbMajorPartyIndicator;
	}
	public void setCbMajorPartyIndicator(String cbMajorPartyIndicator) {
		this.cbMajorPartyIndicator = cbMajorPartyIndicator;
	}
	public int getCustomerIdTypeAt() {
		return customerIdTypeAt;
	}
	public void setCustomerIdTypeAt(int customerIdTypeAt) {
		this.customerIdTypeAt = customerIdTypeAt;
	}
	public String getCustomerIdType() {
		return customerIdType;
	}
	public void setCustomerIdType(String customerIdType) {
		this.customerIdType = customerIdType;
	}
	public String getIdDetails() {
		return idDetails;
	}
	public void setIdDetails(String idDetails) {
		this.idDetails = idDetails;
	}
	public String getPrimaryCid() {
		return primaryCid;
	}
	public void setPrimaryCid(String primaryCid) {
		this.primaryCid = primaryCid;
	}
	public String getParentCid() {
		return parentCid;
	}
	public void setParentCid(String parentCid) {
		this.parentCid = parentCid;
	}
	public String getUltimateParent() {
		return ultimateParent;
	}
	public void setUltimateParent(String ultimateParent) {
		this.ultimateParent = ultimateParent;
	}
	public String getCustomerHierarchy1() {
		return customerHierarchy1;
	}
	public void setCustomerHierarchy1(String customerHierarchy1) {
		this.customerHierarchy1 = customerHierarchy1;
	}
	public String getCustomerHierarchy2() {
		return customerHierarchy2;
	}
	public void setCustomerHierarchy2(String customerHierarchy2) {
		this.customerHierarchy2 = customerHierarchy2;
	}
	public String getCustomerHierarchy3() {
		return customerHierarchy3;
	}
	public void setCustomerHierarchy3(String customerHierarchy3) {
		this.customerHierarchy3 = customerHierarchy3;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
	}
	public int getCreditClassificationAt() {
		return creditClassificationAt;
	}
	public void setCreditClassificationAt(int creditClassificationAt) {
		this.creditClassificationAt = creditClassificationAt;
	}
	public String getCreditClassification() {
		return creditClassification;
	}
	public void setCreditClassification(String creditClassification) {
		this.creditClassification = creditClassification;
	}
	public int getExternalRiskRatingAt() {
		return externalRiskRatingAt;
	}
	public void setExternalRiskRatingAt(int externalRiskRatingAt) {
		this.externalRiskRatingAt = externalRiskRatingAt;
	}
	public String getExternalRiskRating() {
		return externalRiskRating;
	}
	public void setExternalRiskRating(String externalRiskRating) {
		this.externalRiskRating = externalRiskRating;
	}
	public int getObligorRiskRatingAt() {
		return obligorRiskRatingAt;
	}
	public void setObligorRiskRatingAt(int obligorRiskRatingAt) {
		this.obligorRiskRatingAt = obligorRiskRatingAt;
	}
	public String getObligorRiskRating() {
		return obligorRiskRating;
	}
	public void setObligorRiskRating(String obligorRiskRating) {
		this.obligorRiskRating = obligorRiskRating;
	}
	public int getRelatedPartyAt() {
		return relatedPartyAt;
	}
	public void setRelatedPartyAt(int relatedPartyAt) {
		this.relatedPartyAt = relatedPartyAt;
	}
	public String getRelatedParty() {
		return relatedParty;
	}
	public void setRelatedParty(String relatedParty) {
		this.relatedParty = relatedParty;
	}
	public int getCustomerTieringAt() {
		return customerTieringAt;
	}
	public void setCustomerTieringAt(int customerTieringAt) {
		this.customerTieringAt = customerTieringAt;
	}
	public String getCustomerTiering() {
		return customerTiering;
	}
	public void setCustomerTiering(String customerTiering) {
		this.customerTiering = customerTiering;
	}
	public int getSalesAcquisitionChannelAt() {
		return salesAcquisitionChannelAt;
	}
	public void setSalesAcquisitionChannelAt(int salesAcquisitionChannelAt) {
		this.salesAcquisitionChannelAt = salesAcquisitionChannelAt;
	}
	public String getSalesAcquisitionChannel() {
		return salesAcquisitionChannel;
	}
	public void setSalesAcquisitionChannel(String salesAcquisitionChannel) {
		this.salesAcquisitionChannel = salesAcquisitionChannel;
	}
	public String getMarketingCampaign() {
		return marketingCampaign;
	}
	public void setMarketingCampaign(String marketingCampaign) {
		this.marketingCampaign = marketingCampaign;
	}
	public String getCrosssaleReferId() {
		return crosssaleReferId;
	}
	public void setCrosssaleReferId(String crosssaleReferId) {
		this.crosssaleReferId = crosssaleReferId;
	}
	public String getCustomerIndicator() {
		return customerIndicator;
	}
	public void setCustomerIndicator(String customerIndicator) {
		this.customerIndicator = customerIndicator;
	}
	public String getNumOfAccounts() {
		return numOfAccounts;
	}
	public void setNumOfAccounts(String numOfAccounts) {
		this.numOfAccounts = numOfAccounts;
	}
	public String getCustomerAttribute1() {
		return customerAttribute1;
	}
	public void setCustomerAttribute1(String customerAttribute1) {
		this.customerAttribute1 = customerAttribute1;
	}
	public String getCustomerAttribute2() {
		return customerAttribute2;
	}
	public void setCustomerAttribute2(String customerAttribute2) {
		this.customerAttribute2 = customerAttribute2;
	}
	public String getCustomerAttribute3() {
		return customerAttribute3;
	}
	public void setCustomerAttribute3(String customerAttribute3) {
		this.customerAttribute3 = customerAttribute3;
	}
	public int getCustomerStatusNt() {
		return customerStatusNt;
	}
	public void setCustomerStatusNt(int customerStatusNt) {
		this.customerStatusNt = customerStatusNt;
	}
	public int getCustomerStatus() {
		return customerStatus;
	}
	public void setCustomerStatus(int customerStatus) {
		this.customerStatus = customerStatus;
	}
	public int getCustomerSexAT() {
		return customerSexAT;
	}
	public void setCustomerSexAT(int customerSexAT) {
		this.customerSexAT = customerSexAT;
	}
	public String getCustomerSex() {
		return customerSex;
	}
	public void setCustomerSex(String customerSex) {
		this.customerSex = customerSex;
	}
	public String getCommAddress1() {
		return commAddress1;
	}
	public void setCommAddress1(String commAddress1) {
		this.commAddress1 = commAddress1;
	}
	public String getCommAddress2() {
		return commAddress2;
	}
	public void setCommAddress2(String commAddress2) {
		this.commAddress2 = commAddress2;
	}
	public String getCommPinCode() {
		return commPinCode;
	}
	public void setCommPinCode(String commPinCode) {
		this.commPinCode = commPinCode;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public int getCommStateAt() {
		return commStateAt;
	}
	public void setCommStateAt(int commStateAt) {
		this.commStateAt = commStateAt;
	}
	public String getCommState() {
		return commState;
	}
	public void setCommState(String commState) {
		this.commState = commState;
	}
	public int getCommCityAt() {
		return commCityAt;
	}
	public void setCommCityAt(int commCityAt) {
		this.commCityAt = commCityAt;
	}
	public String getCommCity() {
		return commCity;
	}
	public void setCommCity(String commCity) {
		this.commCity = commCity;
	}
	public boolean isUpdateAll() {
		return updateAll;
	}
	public void setUpdateAll(boolean updateAll) {
		this.updateAll = updateAll;
	}
}
