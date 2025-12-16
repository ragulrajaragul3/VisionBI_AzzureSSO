package com.vision.vb;

public class OucCodesVb extends CommonVb{
	private String	legalVehicle="";
	private String	legalVehicleDesc="";
	private String	visionOuc="";
	private String	oucShortDesc="";
	private String	oucDescription="";
	private String	regionProvince="";
	private String  regionProvinceDesc="";
	private String	regulatoryVehicle="";
	private String	regulatoryVehicleDesc="";
	private int		oucTypeNt=0;
	private int		oucType=-1;
	private String	oucProduct="";
	private String	oucProductDesc="";
	private String	customerSegment="";
	private String	customerSegmentDesc="";
	private String	misCountry="";
	private String	misCountryDesc="";
	private String	misLebook="";
	private String	misLebookDesc="";
	private String	oucLevel01="";
	private String 	oucLevel1Desc="";
	private String	oucLevel02="";
	private String 	oucLevel2Desc="";
	private String	oucLevel03="";
	private String 	oucLevel3Desc="";
	private String	oucLevel04="";
	private String 	oucLevel4Desc="";
	private String	oucLevel05="";
	private String 	oucLevel5Desc="";	
	private String	oucAttribute01="";
	private String  oucAttribute01Desc="";
	private String	oucAttribute02="";
	private String  oucAttribute02Desc="";
	private String	oucAttribute03="";
	private String  oucAttribute03Desc="";
	private String	oucAttribute04="";
	private String  oucAttribute04Desc="";
	private String	oucAttribute05="";
	private String  oucAttribute05Desc="";
	private String	confidentiality="";
	private String	dropContractId="";
	private String	groupCustomerId="";
	private String	groupCustomerIdDesc="";
	private String	country="";
	private String	leBook="";
	private String	primaryId="";
	private String	businessGroup="";
	private String	businessGroupDesc="";
	private int		oucStatusNt=0;
	private int		oucStatus=-1;
	private int level = 0;
	
	public int getLevel() {
		return level;
	}
	public void setLevel(int level) {
		this.level = level;
	}
	public String getLegalVehicle() {
		return legalVehicle;
	}
	public void setLegalVehicle(String legalVehicle) {
		this.legalVehicle = legalVehicle;
	}
	public String getLegalVehicleDesc() {
		return legalVehicleDesc;
	}
	public void setLegalVehicleDesc(String legalVehicleDesc) {
		this.legalVehicleDesc = legalVehicleDesc;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getOucShortDesc() {
		return oucShortDesc;
	}
	public void setOucShortDesc(String oucShortDesc) {
		this.oucShortDesc = oucShortDesc;
	}
	public String getOucDescription() {
		return oucDescription;
	}
	public void setOucDescription(String oucDescription) {
		this.oucDescription = oucDescription;
	}
	public String getRegionProvince() {
		return regionProvince;
	}
	public void setRegionProvince(String regionProvince) {
		this.regionProvince = regionProvince;
	}
	public String getRegionProvinceDesc() {
		return regionProvinceDesc;
	}
	public void setRegionProvinceDesc(String regionProvinceDesc) {
		this.regionProvinceDesc = regionProvinceDesc;
	}
	public String getRegulatoryVehicle() {
		return regulatoryVehicle;
	}
	public void setRegulatoryVehicle(String regulatoryVehicle) {
		this.regulatoryVehicle = regulatoryVehicle;
	}
	public String getRegulatoryVehicleDesc() {
		return regulatoryVehicleDesc;
	}
	public void setRegulatoryVehicleDesc(String regulatoryVehicleDesc) {
		this.regulatoryVehicleDesc = regulatoryVehicleDesc;
	}
	public int getOucTypeNt() {
		return oucTypeNt;
	}
	public void setOucTypeNt(int oucTypeNt) {
		this.oucTypeNt = oucTypeNt;
	}
	public int getOucType() {
		return oucType;
	}
	public void setOucType(int oucType) {
		this.oucType = oucType;
	}
	public String getOucProduct() {
		return oucProduct;
	}
	public void setOucProduct(String oucProduct) {
		this.oucProduct = oucProduct;
	}
	public String getOucProductDesc() {
		return oucProductDesc;
	}
	public void setOucProductDesc(String oucProductDesc) {
		this.oucProductDesc = oucProductDesc;
	}
	public String getCustomerSegment() {
		return customerSegment;
	}
	public void setCustomerSegment(String customerSegment) {
		this.customerSegment = customerSegment;
	}
	public String getCustomerSegmentDesc() {
		return customerSegmentDesc;
	}
	public void setCustomerSegmentDesc(String customerSegmentDesc) {
		this.customerSegmentDesc = customerSegmentDesc;
	}
	public String getMisCountry() {
		return misCountry;
	}
	public void setMisCountry(String misCountry) {
		this.misCountry = misCountry;
	}
	public String getMisCountryDesc() {
		return misCountryDesc;
	}
	public void setMisCountryDesc(String misCountryDesc) {
		this.misCountryDesc = misCountryDesc;
	}
	public String getMisLebook() {
		return misLebook;
	}
	public void setMisLebook(String misLebook) {
		this.misLebook = misLebook;
	}
	public String getMisLebookDesc() {
		return misLebookDesc;
	}
	public void setMisLebookDesc(String misLebookDesc) {
		this.misLebookDesc = misLebookDesc;
	}
	public String getOucLevel01() {
		return oucLevel01;
	}
	public void setOucLevel01(String oucLevel01) {
		this.oucLevel01 = oucLevel01;
	}
	public String getOucLevel1Desc() {
		return oucLevel1Desc;
	}
	public void setOucLevel1Desc(String oucLevel1Desc) {
		this.oucLevel1Desc = oucLevel1Desc;
	}
	public String getOucLevel02() {
		return oucLevel02;
	}
	public void setOucLevel02(String oucLevel02) {
		this.oucLevel02 = oucLevel02;
	}
	public String getOucLevel2Desc() {
		return oucLevel2Desc;
	}
	public void setOucLevel2Desc(String oucLevel2Desc) {
		this.oucLevel2Desc = oucLevel2Desc;
	}
	public String getOucLevel03() {
		return oucLevel03;
	}
	public void setOucLevel03(String oucLevel03) {
		this.oucLevel03 = oucLevel03;
	}
	public String getOucLevel3Desc() {
		return oucLevel3Desc;
	}
	public void setOucLevel3Desc(String oucLevel3Desc) {
		this.oucLevel3Desc = oucLevel3Desc;
	}
	public String getOucLevel04() {
		return oucLevel04;
	}
	public void setOucLevel04(String oucLevel04) {
		this.oucLevel04 = oucLevel04;
	}
	public String getOucLevel4Desc() {
		return oucLevel4Desc;
	}
	public void setOucLevel4Desc(String oucLevel4Desc) {
		this.oucLevel4Desc = oucLevel4Desc;
	}
	public String getOucLevel05() {
		return oucLevel05;
	}
	public void setOucLevel05(String oucLevel05) {
		this.oucLevel05 = oucLevel05;
	}
	public String getOucLevel5Desc() {
		return oucLevel5Desc;
	}
	public void setOucLevel5Desc(String oucLevel5Desc) {
		this.oucLevel5Desc = oucLevel5Desc;
	}
	public String getOucAttribute01() {
		return oucAttribute01;
	}
	public void setOucAttribute01(String oucAttribute01) {
		this.oucAttribute01 = oucAttribute01;
	}
	public String getOucAttribute01Desc() {
		return oucAttribute01Desc;
	}
	public void setOucAttribute01Desc(String oucAttribute01Desc) {
		this.oucAttribute01Desc = oucAttribute01Desc;
	}
	public String getOucAttribute02() {
		return oucAttribute02;
	}
	public void setOucAttribute02(String oucAttribute02) {
		this.oucAttribute02 = oucAttribute02;
	}
	public String getOucAttribute02Desc() {
		return oucAttribute02Desc;
	}
	public void setOucAttribute02Desc(String oucAttribute02Desc) {
		this.oucAttribute02Desc = oucAttribute02Desc;
	}
	public String getOucAttribute03() {
		return oucAttribute03;
	}
	public void setOucAttribute03(String oucAttribute03) {
		this.oucAttribute03 = oucAttribute03;
	}
	public String getOucAttribute03Desc() {
		return oucAttribute03Desc;
	}
	public void setOucAttribute03Desc(String oucAttribute03Desc) {
		this.oucAttribute03Desc = oucAttribute03Desc;
	}
	public String getOucAttribute04() {
		return oucAttribute04;
	}
	public void setOucAttribute04(String oucAttribute04) {
		this.oucAttribute04 = oucAttribute04;
	}
	public String getOucAttribute04Desc() {
		return oucAttribute04Desc;
	}
	public void setOucAttribute04Desc(String oucAttribute04Desc) {
		this.oucAttribute04Desc = oucAttribute04Desc;
	}
	public String getOucAttribute05() {
		return oucAttribute05;
	}
	public void setOucAttribute05(String oucAttribute05) {
		this.oucAttribute05 = oucAttribute05;
	}
	public String getOucAttribute05Desc() {
		return oucAttribute05Desc;
	}
	public void setOucAttribute05Desc(String oucAttribute05Desc) {
		this.oucAttribute05Desc = oucAttribute05Desc;
	}
	public String getConfidentiality() {
		return confidentiality;
	}
	public void setConfidentiality(String confidentiality) {
		this.confidentiality = confidentiality;
	}
	public String getDropContractId() {
		return dropContractId;
	}
	public void setDropContractId(String dropContractId) {
		this.dropContractId = dropContractId;
	}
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
	public String getPrimaryId() {
		return primaryId;
	}
	public void setPrimaryId(String primaryId) {
		this.primaryId = primaryId;
	}
	public String getBusinessGroup() {
		return businessGroup;
	}
	public void setBusinessGroup(String businessGroup) {
		this.businessGroup = businessGroup;
	}
	public String getBusinessGroupDesc() {
		return businessGroupDesc;
	}
	public void setBusinessGroupDesc(String businessGroupDesc) {
		this.businessGroupDesc = businessGroupDesc;
	}
	public int getOucStatusNt() {
		return oucStatusNt;
	}
	public void setOucStatusNt(int oucStatusNt) {
		this.oucStatusNt = oucStatusNt;
	}
	public int getOucStatus() {
		return oucStatus;
	}
	public void setOucStatus(int oucStatus) {
		this.oucStatus = oucStatus;
	}
	public String getGroupCustomerId() {
		return groupCustomerId;
	}
	public void setGroupCustomerId(String groupCustomerId) {
		this.groupCustomerId = groupCustomerId;
	}
	public String getGroupCustomerIdDesc() {
		return groupCustomerIdDesc;
	}
	public void setGroupCustomerIdDesc(String groupCustomerIdDesc) {
		this.groupCustomerIdDesc = groupCustomerIdDesc;
	}
}
