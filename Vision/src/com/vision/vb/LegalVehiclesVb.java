package com.vision.vb;

import java.util.ArrayList;
import java.util.List;


public class LegalVehiclesVb extends CommonVb {


	private static final long serialVersionUID = 3438187832238879621L;
	private String legalVehicle = "";
	private String lvDescription = "";
	private String parentLv = "";
	private String extReportingCode = "";
	private String functionalCurrency = "";
	private String defaultCountry = "";
	private String defaultLeBook = "";
	private int accountingTypeNt = 0;
	private int accountingType = -1;
	private String countryOfInc = "";
	private int aboveLineFlag  = -1;
	private int belowLineFlag  = -1;
	private String consolidated = "-1";
	private int lowerTierFlag = -1;
	private int lvAttribute1At = 0;
	private String lvAttribute1 = "-1";
	private int lvAttribute2At = 0;
	private String lvAttribute2 = "-1";
	private int lvAttribute3At = 0;
	private String lvAttribute3 = "-1";
	private int lvTypeNt = 0;
	private int lvType = -1;
	private int lvStatusNt = 0;
	private int lvStatus = -1;
	private String parentLvDesc = "";
	private List<LvOffsetsVb> lvOffsets = new ArrayList<LvOffsetsVb>(0);
	private int pendingRecordsCount = 0;
	private int offsetRecordsCount = 0;
	
	public boolean compare(LegalVehiclesVb lObject) {
		if(lObject == null){return true;}
		if(this.getLegalVehicle().equalsIgnoreCase(lObject.legalVehicle))
		if(this.getLvDescription() != null && lObject.lvDescription !=null && this.lvDescription.trim().equalsIgnoreCase(lObject.lvDescription.trim()))
		if(this.getParentLv().equalsIgnoreCase(lObject.parentLv))
		if(this.getExtReportingCode() != null && lObject.extReportingCode !=null && this.extReportingCode.trim().equalsIgnoreCase(lObject.extReportingCode.trim()))			
		if(this.getFunctionalCurrency() != null && lObject.functionalCurrency !=null && this.functionalCurrency.trim().equalsIgnoreCase(lObject.functionalCurrency.trim()))			
		if(this.getDefaultCountry() != null && lObject.defaultCountry !=null && this.defaultCountry.trim().equalsIgnoreCase(lObject.defaultCountry.trim()))
		if(this.getDefaultLeBook() != null && lObject.defaultLeBook !=null && this.defaultLeBook.trim().equalsIgnoreCase(lObject.defaultLeBook.trim()))
		if(this.getCountryOfInc() != null && lObject.countryOfInc !=null && this.countryOfInc.trim().equalsIgnoreCase(lObject.countryOfInc.trim()))
		if(this.getAccountingType() ==lObject.accountingType)
		if(this.getAboveLineFlag() ==lObject.aboveLineFlag)
		if(this.getBelowLineFlag() ==lObject.belowLineFlag)
		if(this.getConsolidated() != null && lObject.consolidated !=null && this.consolidated.trim().equalsIgnoreCase(lObject.consolidated.trim()))
		if(this.getLowerTierFlag() ==lObject.lowerTierFlag)
		if(this.getLvAttribute1() != null && lObject.lvAttribute1 !=null && this.lvAttribute1.trim().equalsIgnoreCase(lObject.lvAttribute1.trim()))			
		if(this.getLvAttribute2() != null && lObject.lvAttribute2 !=null && this.lvAttribute2.trim().equalsIgnoreCase(lObject.lvAttribute2.trim()))
		if(this.getLvAttribute3() != null && lObject.lvAttribute3 !=null && this.lvAttribute3.trim().equalsIgnoreCase(lObject.lvAttribute3.trim()))
		if(this.getLvType() ==lObject.lvType)			
		if(this.getLvStatus() == lObject.lvStatus)
		if(this.getRecordIndicatorNt() == lObject.getRecordIndicatorNt())
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;
		return false;
	}
	
	public String getLegalVehicle() {
		return legalVehicle;
	}
	public void setLegalVehicle(String legalVehicle) {
		this.legalVehicle = legalVehicle;
	}
	public String getLvDescription() {
		return lvDescription;
	}
	public void setLvDescription(String lvDescription) {
		this.lvDescription = lvDescription;
	}
	public String getParentLv() {
		return parentLv;
	}
	public void setParentLv(String parentLv) {
		this.parentLv = parentLv;
	}
	public String getExtReportingCode() {
		return extReportingCode;
	}
	public void setExtReportingCode(String extReportingCode) {
		this.extReportingCode = extReportingCode;
	}
	public String getFunctionalCurrency() {
		return functionalCurrency;
	}
	public void setFunctionalCurrency(String functionalCurrency) {
		this.functionalCurrency = functionalCurrency;
	}
	public String getDefaultCountry() {
		return defaultCountry;
	}
	public void setDefaultCountry(String defaultCountry) {
		this.defaultCountry = defaultCountry;
	}
	public String getDefaultLeBook() {
		return defaultLeBook;
	}
	public void setDefaultLeBook(String defaultLeBook) {
		this.defaultLeBook = defaultLeBook;
	}
	public int getAccountingTypeNt() {
		return accountingTypeNt;
	}
	public void setAccountingTypeNt(int accountingTypeNt) {
		this.accountingTypeNt = accountingTypeNt;
	}
	public int getAccountingType() {
		return accountingType;
	}
	public void setAccountingType(int accountingType) {
		this.accountingType = accountingType;
	}
	public String getCountryOfInc() {
		return countryOfInc;
	}
	public void setCountryOfInc(String countryOfInc) {
		this.countryOfInc = countryOfInc;
	}
	public int getAboveLineFlag() {
		return aboveLineFlag;
	}
	public void setAboveLineFlag(int aboveLineFlag) {
		this.aboveLineFlag = aboveLineFlag;
	}
	public int getBelowLineFlag() {
		return belowLineFlag;
	}
	public void setBelowLineFlag(int belowLineFlag) {
		this.belowLineFlag = belowLineFlag;
	}
	public String getConsolidated() {
		return consolidated;
	}
	public void setConsolidated(String consolidated) {
		this.consolidated = consolidated;
	}
	public int getLowerTierFlag() {
		return lowerTierFlag;
	}
	public void setLowerTierFlag(int lowerTierFlag) {
		this.lowerTierFlag = lowerTierFlag;
	}
	public int getLvAttribute1At() {
		return lvAttribute1At;
	}
	public void setLvAttribute1At(int lvAttribute1At) {
		this.lvAttribute1At = lvAttribute1At;
	}
	public String getLvAttribute1() {
		return lvAttribute1;
	}
	public void setLvAttribute1(String lvAttribute1) {
		this.lvAttribute1 = lvAttribute1;
	}
	public int getLvAttribute2At() {
		return lvAttribute2At;
	}
	public void setLvAttribute2At(int lvAttribute2At) {
		this.lvAttribute2At = lvAttribute2At;
	}
	public String getLvAttribute2() {
		return lvAttribute2;
	}
	public void setLvAttribute2(String lvAttribute2) {
		this.lvAttribute2 = lvAttribute2;
	}
	public int getLvAttribute3At() {
		return lvAttribute3At;
	}
	public void setLvAttribute3At(int lvAttribute3At) {
		this.lvAttribute3At = lvAttribute3At;
	}
	public String getLvAttribute3() {
		return lvAttribute3;
	}
	public void setLvAttribute3(String lvAttribute3) {
		this.lvAttribute3 = lvAttribute3;
	}
	public int getLvTypeNt() {
		return lvTypeNt;
	}
	public void setLvTypeNt(int lvTypeNt) {
		this.lvTypeNt = lvTypeNt;
	}
	public int getLvType() {
		return lvType;
	}
	public void setLvType(int lvType) {
		this.lvType = lvType;
	}
	public int getLvStatusNt() {
		return lvStatusNt;
	}
	public void setLvStatusNt(int lvStatusNt) {
		this.lvStatusNt = lvStatusNt;
	}
	public int getLvStatus() {
		return lvStatus;
	}
	public void setLvStatus(int lvStatus) {
		this.lvStatus = lvStatus;
	}
	public String getParentLvDesc() {
		return parentLvDesc;
	}
	public void setParentLvDesc(String parentLvDesc) {
		this.parentLvDesc = parentLvDesc;
	}

	public List<LvOffsetsVb> getLvOffsets() {
		return lvOffsets;
	}

	public void setLvOffsets(List<LvOffsetsVb> lvOffsets) {
		this.lvOffsets = lvOffsets;
	}

	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}

	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}

	public int getOffsetRecordsCount() {
		return offsetRecordsCount;
	}

	public void setOffsetRecordsCount(int offsetRecordsCount) {
		this.offsetRecordsCount = offsetRecordsCount;
	}
	
}
