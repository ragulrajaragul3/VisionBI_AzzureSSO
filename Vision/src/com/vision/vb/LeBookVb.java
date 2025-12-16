package com.vision.vb;

import java.util.ArrayList;
import java.util.List;



public class LeBookVb extends CommonVb{

	private static final long serialVersionUID = -1689443549908364684L;
	private String country = "";
	private String leBook = "";
	private String legalVehicle = "";
	private String legalVehicleDescription = "";
	private String lebDescription = "";
	private String mappingSourceLeBook = "";
	private String localCcy = "";
	private String localCcy2 = "";
	private String bookCcy = "";
	private String reportingCcy = "";
	private String defaultOuc = "";
	private String oucPrefix = "";
	private String bsGlStart = "";
	private String bsGlEnd = "";
	private String plGlStart = "";
	private String plGlEnd = "";
	private String contGlStart = "";
	private String contGlEnd = "";
	private String assetPlStart = "";
	private String assetPlEnd = "";
	private String liabilityPlStart = "";
	private String liabilityPlEnd = "";
	private String genericAssetPlGl = "";
	private String genericLiabilityPlGl = "";
	private String yearEndYtdPlGl = "";
	private String ytdPlGl = "";
	private String dataLoad = "";
	private String financialDataRequired  = "-1";
	private int lebAttribute1At =  0;
	private String lebAttribute1 = "";
	private int lebAttribute2At =  0;
	private String lebAttribute2 = "";
	private int lebAttribute3At =  0;
	private String lebAttribute3 = "";
	private int lebStatusNt =  0;
	private int lebStatus =  -1;
	private int monthEndConversionNt =  0;
	private int monthEndConversion =  -1;
	private String genericOfficeAccount = "";
	private String oucStartPosition = ""; 
	private String oucNumOfChar  = "";
	private String mappingTargetLeBook ="";
	private String minorityInterestPercent = "";
	private String miYtdPlGl ="";
	private List<LeBookOffsetsVb> leBookOffsets = new ArrayList<LeBookOffsetsVb>(0);
	private int pendingRecordsCount = 0;
	private int offsetRecordsCount = 0;
	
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
	public String getLegalVehicle() {
		return legalVehicle;
	}
	public void setLegalVehicle(String legalVehicle) {
		this.legalVehicle = legalVehicle;
	}
	public String getLebDescription() {
		return lebDescription;
	}
	public void setLebDescription(String lebDescription) {
		this.lebDescription = lebDescription;
	}
	public String getMappingSourceLeBook() {
		return mappingSourceLeBook;
	}
	public void setMappingSourceLeBook(String mappingSourceLeBook) {
		this.mappingSourceLeBook = mappingSourceLeBook;
	}
	public String getLocalCcy() {
		return localCcy;
	}
	public void setLocalCcy(String localCcy) {
		this.localCcy = localCcy;
	}
	public String getLocalCcy2() {
		return localCcy2;
	}
	public void setLocalCcy2(String localCcy2) {
		this.localCcy2 = localCcy2;
	}
	public String getBookCcy() {
		return bookCcy;
	}
	public void setBookCcy(String bookCcy) {
		this.bookCcy = bookCcy;
	}
	public String getReportingCcy() {
		return reportingCcy;
	}
	public void setReportingCcy(String reportingCcy) {
		this.reportingCcy = reportingCcy;
	}
	public String getDefaultOuc() {
		return defaultOuc;
	}
	public void setDefaultOuc(String defaultOuc) {
		this.defaultOuc = defaultOuc;
	}
	public String getOucPrefix() {
		return oucPrefix;
	}
	public void setOucPrefix(String oucPrefix) {
		this.oucPrefix = oucPrefix;
	}
	public String getBsGlStart() {
		return bsGlStart;
	}
	public void setBsGlStart(String bsGlStart) {
		this.bsGlStart = bsGlStart;
	}
	public String getBsGlEnd() {
		return bsGlEnd;
	}
	public void setBsGlEnd(String bsGlEnd) {
		this.bsGlEnd = bsGlEnd;
	}
	public String getPlGlStart() {
		return plGlStart;
	}
	public void setPlGlStart(String plGlStart) {
		this.plGlStart = plGlStart;
	}
	public String getPlGlEnd() {
		return plGlEnd;
	}
	public void setPlGlEnd(String plGlEnd) {
		this.plGlEnd = plGlEnd;
	}
	public String getContGlStart() {
		return contGlStart;
	}
	public void setContGlStart(String contGlStart) {
		this.contGlStart = contGlStart;
	}
	public String getContGlEnd() {
		return contGlEnd;
	}
	public void setContGlEnd(String contGlEnd) {
		this.contGlEnd = contGlEnd;
	}
	public String getAssetPlStart() {
		return assetPlStart;
	}
	public void setAssetPlStart(String assetPlStart) {
		this.assetPlStart = assetPlStart;
	}
	public String getAssetPlEnd() {
		return assetPlEnd;
	}
	public void setAssetPlEnd(String assetPlEnd) {
		this.assetPlEnd = assetPlEnd;
	}
	public String getLiabilityPlStart() {
		return liabilityPlStart;
	}
	public void setLiabilityPlStart(String liabilityPlStart) {
		this.liabilityPlStart = liabilityPlStart;
	}
	public String getLiabilityPlEnd() {
		return liabilityPlEnd;
	}
	public void setLiabilityPlEnd(String liabilityPlEnd) {
		this.liabilityPlEnd = liabilityPlEnd;
	}
	public String getGenericAssetPlGl() {
		return genericAssetPlGl;
	}
	public void setGenericAssetPlGl(String genericAssetPlGl) {
		this.genericAssetPlGl = genericAssetPlGl;
	}
	public String getGenericLiabilityPlGl() {
		return genericLiabilityPlGl;
	}
	public void setGenericLiabilityPlGl(String genericLiabilityPlGl) {
		this.genericLiabilityPlGl = genericLiabilityPlGl;
	}
	public String getYearEndYtdPlGl() {
		return yearEndYtdPlGl;
	}
	public void setYearEndYtdPlGl(String yearEndYtdPlGl) {
		this.yearEndYtdPlGl = yearEndYtdPlGl;
	}
	public String getYtdPlGl() {
		return ytdPlGl;
	}
	public void setYtdPlGl(String ytdPlGl) {
		this.ytdPlGl = ytdPlGl;
	}
	public String getDataLoad() {
		return dataLoad;
	}
	public void setDataLoad(String dataLoad) {
		this.dataLoad = dataLoad;
	}
	public String getFinancialDataRequired() {
		return financialDataRequired;
	}
	public void setFinancialDataRequired(String financialDataRequired) {
		this.financialDataRequired = financialDataRequired;
	}
	public int getLebAttribute1At() {
		return lebAttribute1At;
	}
	public void setLebAttribute1At(int lebAttribute1At) {
		this.lebAttribute1At = lebAttribute1At;
	}
	public String getLebAttribute1() {
		return lebAttribute1;
	}
	public void setLebAttribute1(String lebAttribute1) {
		this.lebAttribute1 = lebAttribute1;
	}
	public int getLebAttribute2At() {
		return lebAttribute2At;
	}
	public void setLebAttribute2At(int lebAttribute2At) {
		this.lebAttribute2At = lebAttribute2At;
	}
	public String getLebAttribute2() {
		return lebAttribute2;
	}
	public void setLebAttribute2(String lebAttribute2) {
		this.lebAttribute2 = lebAttribute2;
	}
	public int getLebAttribute3At() {
		return lebAttribute3At;
	}
	public void setLebAttribute3At(int lebAttribute3At) {
		this.lebAttribute3At = lebAttribute3At;
	}
	public String getLebAttribute3() {
		return lebAttribute3;
	}
	public void setLebAttribute3(String lebAttribute3) {
		this.lebAttribute3 = lebAttribute3;
	}
	public int getLebStatusNt() {
		return lebStatusNt;
	}
	public void setLebStatusNt(int lebStatusNt) {
		this.lebStatusNt = lebStatusNt;
	}
	public int getLebStatus() {
		return lebStatus;
	}
	public void setLebStatus(int lebStatus) {
		this.lebStatus = lebStatus;
	}
	public int getMonthEndConversionNt() {
		return monthEndConversionNt;
	}
	public void setMonthEndConversionNt(int monthEndConversionNt) {
		this.monthEndConversionNt = monthEndConversionNt;
	}
	public int getMonthEndConversion() {
		return monthEndConversion;
	}
	public void setMonthEndConversion(int monthEndConversion) {
		this.monthEndConversion = monthEndConversion;
	}
	public String getGenericOfficeAccount() {
		return genericOfficeAccount;
	}
	public void setGenericOfficeAccount(String genericOfficeAccount) {
		this.genericOfficeAccount = genericOfficeAccount;
	}
	public String getOucStartPosition() {
		return oucStartPosition;
	}
	public void setOucStartPosition(String oucStartPosition) {
		this.oucStartPosition = oucStartPosition;
	}
	public String getOucNumOfChar() {
		return oucNumOfChar;
	}
	public void setOucNumOfChar(String oucNumOfChar) {
		this.oucNumOfChar = oucNumOfChar;
	}
	public String getMappingTargetLeBook() {
		return mappingTargetLeBook;
	}
	public void setMappingTargetLeBook(String mappingTargetLeBook) {
		this.mappingTargetLeBook = mappingTargetLeBook;
	}
	public String getMinorityInterestPercent() {
		return minorityInterestPercent;
	}
	public void setMinorityInterestPercent(String minorityInterestPercent) {
		this.minorityInterestPercent = minorityInterestPercent;
	}
	public String getMiYtdPlGl() {
		return miYtdPlGl;
	}
	public void setMiYtdPlGl(String miYtdPlGl) {
		this.miYtdPlGl = miYtdPlGl;
	}
	public List<LeBookOffsetsVb> getLeBookOffsets() {
		return leBookOffsets;
	}
	public void setLeBookOffsets(List<LeBookOffsetsVb> leBookOffsets) {
		this.leBookOffsets = leBookOffsets;
	}
	public String getLegalVehicleDescription() {
		return legalVehicleDescription;
	}
	public void setLegalVehicleDescription(String legalVehicleDescription) {
		this.legalVehicleDescription = legalVehicleDescription;
	}
	public boolean compare(LeBookVb lObject) {
		if(lObject == null){return true;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.legalVehicle != null && lObject.legalVehicle !=null && this.legalVehicle.trim().equalsIgnoreCase(lObject.legalVehicle.trim()))
		if(this.lebDescription != null && lObject.lebDescription !=null && this.lebDescription.trim().equalsIgnoreCase(lObject.lebDescription.trim()))
		if(this.mappingSourceLeBook != null && lObject.mappingSourceLeBook !=null && this.mappingSourceLeBook.trim().equalsIgnoreCase(lObject.mappingSourceLeBook.trim()))
		if(this.mappingTargetLeBook != null && lObject.mappingTargetLeBook !=null && this.mappingTargetLeBook.trim().equalsIgnoreCase(lObject.mappingTargetLeBook.trim()))
		if(this.localCcy != null && lObject.localCcy !=null && this.localCcy.trim().equalsIgnoreCase(lObject.localCcy.trim()))
		if(this.localCcy2 != null && lObject.localCcy2 !=null && this.localCcy2.trim().equalsIgnoreCase(lObject.localCcy2.trim()))
		if(this.bookCcy != null && lObject.bookCcy !=null && this.bookCcy.trim().equalsIgnoreCase(lObject.bookCcy.trim()))
		if(this.reportingCcy != null && lObject.reportingCcy !=null && this.reportingCcy.trim().equalsIgnoreCase(lObject.reportingCcy.trim()))
		if(this.defaultOuc != null && lObject.defaultOuc !=null && this.defaultOuc.trim().equalsIgnoreCase(lObject.defaultOuc.trim()))
		if(this.oucPrefix != null && lObject.oucPrefix !=null && this.oucPrefix.trim().equalsIgnoreCase(lObject.oucPrefix.trim()))
		if(this.bsGlStart != null && lObject.bsGlStart !=null && this.bsGlStart.trim().equalsIgnoreCase(lObject.bsGlStart.trim()))
		if(this.bsGlEnd != null && lObject.bsGlEnd !=null && this.bsGlEnd.trim().equalsIgnoreCase(lObject.bsGlEnd.trim()))
		if(this.plGlStart != null && lObject.plGlStart !=null && this.plGlStart.trim().equalsIgnoreCase(lObject.plGlStart.trim()))
		if(this.plGlEnd != null && lObject.plGlEnd !=null && this.plGlEnd.trim().equalsIgnoreCase(lObject.plGlEnd.trim()))
		if(this.contGlStart != null && lObject.contGlStart !=null && this.contGlStart.trim().equalsIgnoreCase(lObject.contGlStart.trim()))
		if(this.contGlEnd != null && lObject.contGlEnd !=null && this.contGlEnd.trim().equalsIgnoreCase(lObject.contGlEnd.trim()))
		if(this.assetPlStart != null && lObject.assetPlStart !=null && this.assetPlStart.trim().equalsIgnoreCase(lObject.assetPlStart.trim()))
		if(this.assetPlEnd != null && lObject.assetPlEnd !=null && this.assetPlEnd.trim().equalsIgnoreCase(lObject.assetPlEnd.trim()))
		if(this.liabilityPlStart != null && lObject.liabilityPlStart !=null && this.liabilityPlStart.trim().equalsIgnoreCase(lObject.liabilityPlStart.trim()))
		if(this.liabilityPlEnd != null && lObject.liabilityPlEnd !=null && this.liabilityPlEnd.trim().equalsIgnoreCase(lObject.liabilityPlEnd.trim()))
		if(this.genericAssetPlGl != null && lObject.genericAssetPlGl !=null && this.genericAssetPlGl.trim().equalsIgnoreCase(lObject.genericAssetPlGl.trim()))
		if(this.genericLiabilityPlGl != null && lObject.genericLiabilityPlGl !=null && this.genericLiabilityPlGl.trim().equalsIgnoreCase(lObject.genericLiabilityPlGl.trim()))
		if(this.yearEndYtdPlGl != null && lObject.yearEndYtdPlGl !=null && this.yearEndYtdPlGl.trim().equalsIgnoreCase(lObject.yearEndYtdPlGl.trim()))
		if((this.miYtdPlGl == null && lObject.miYtdPlGl == null) || (this.miYtdPlGl != null && lObject.miYtdPlGl !=null && this.miYtdPlGl.trim().equalsIgnoreCase(lObject.miYtdPlGl.trim())))
		if(this.ytdPlGl != null && lObject.ytdPlGl !=null && this.ytdPlGl.trim().equalsIgnoreCase(lObject.ytdPlGl.trim()))
		if(this.dataLoad != null && lObject.dataLoad !=null && this.dataLoad.trim().equalsIgnoreCase(lObject.dataLoad.trim()))
		if(this.financialDataRequired != null && lObject.financialDataRequired !=null && this.financialDataRequired.trim().equalsIgnoreCase(lObject.financialDataRequired.trim()))
		if(this.genericOfficeAccount != null && lObject.genericOfficeAccount !=null && this.genericOfficeAccount.trim().equalsIgnoreCase(lObject.genericOfficeAccount.trim()))			
		if((this.oucNumOfChar == null && lObject.oucNumOfChar ==null)||(this.oucNumOfChar != null && lObject.oucNumOfChar !=null && this.oucNumOfChar.trim().equalsIgnoreCase(lObject.oucNumOfChar.trim())))
		if((this.oucStartPosition == null && lObject.oucStartPosition == null)||(this.oucStartPosition != null && lObject.oucStartPosition !=null && this.oucStartPosition.trim().equalsIgnoreCase(lObject.oucStartPosition.trim())))			
		if(this.lebAttribute1 != null && lObject.lebAttribute1 !=null && this.lebAttribute1.trim() .equalsIgnoreCase(lObject.lebAttribute1.trim()))
		if(this.lebAttribute2 != null && lObject.lebAttribute2 !=null && this.lebAttribute2.trim().equalsIgnoreCase(lObject.lebAttribute2.trim()))
		if(this.lebAttribute3 != null && lObject.lebAttribute3 !=null && this.lebAttribute3.trim().equalsIgnoreCase(lObject.lebAttribute3.trim()))
		if(this.minorityInterestPercent != null && lObject.minorityInterestPercent !=null && this.minorityInterestPercent.trim().equalsIgnoreCase(lObject.minorityInterestPercent.trim()))
		if(this.lebStatus == lObject.lebStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
		if(this.monthEndConversion == lObject.monthEndConversion)
			return true;
		
		return false;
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