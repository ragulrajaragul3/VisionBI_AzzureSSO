package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

import com.vision.util.ValidationUtil;

public class FeesConfigurationVb extends CommonVb{
	private String country = "";
	private String leBook = "";
	private String chargeID = "";
	private String chargeDescription = "";
	private String shortDescription = "";
	//private String currency = "";
	private String flatAmount = "";
	private String tax = "";
	private String calculationBasis = "U";
	private String calculationType = "F";
	private String unitcharge = "";
	private String percentage = "";
	private String minAmount = "";
	private String maxAmount = "";
	private int feesConfigStatusNt = 1;
	private int feesConfigStatus = -1;
	private int feesTypeAt = 255;
	private String feesType = "";
	//private String transactionType = "";
	private String businessLineId = "";
	private String businessLineIdDesc = "";
	private int interestBasisNT = 6;
	private int interestBasis  =-1;
	private String incomeExpQuery = "";

	
	private List<FeesConfigurationDetVb> FeesConfigurationDetList = new ArrayList<FeesConfigurationDetVb>(0);
	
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
	public String getChargeID() {
		return chargeID;
	}
	public void setChargeID(String chargeID) {
		this.chargeID = chargeID;
	}
	public String getChargeDescription() {
		return chargeDescription;
	}
	public void setChargeDescription(String chargeDescription) {
		this.chargeDescription = chargeDescription;
	}
	public String getShortDescription() {
		return shortDescription;
	}
	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}
	public String getFlatAmount() {
		return flatAmount;
	}
	public void setFlatAmount(String flatAmount) {
		this.flatAmount = flatAmount;
	}
	public String getTax() {
		return tax;
	}
	public void setTax(String tax) {
		this.tax = tax;
	}
	public String getCalculationBasis() {
		return calculationBasis;
	}
	public void setCalculationBasis(String calculationBasis) {
		this.calculationBasis = calculationBasis;
	}
	public String getCalculationType() {
		return calculationType;
	}
	public void setCalculationType(String calculationType) {
		this.calculationType = calculationType;
	}
	public String getUnitcharge() {
		return unitcharge;
	}
	public void setUnitcharge(String unitcharge) {
		this.unitcharge = unitcharge;
	}
	public String getPercentage() {
		return percentage;
	}
	public void setPercentage(String percentage) {
		this.percentage = percentage;
	}
	public String getMinAmount() {
		return minAmount;
	}
	public void setMinAmount(String minAmount) {
		this.minAmount = minAmount;
	}
	public String getMaxAmount() {
		return maxAmount;
	}
	public void setMaxAmount(String maxAmount) {
		this.maxAmount = maxAmount;
	}
	public int getFeesConfigStatusNt() {
		return feesConfigStatusNt;
	}
	public void setFeesConfigStatusNt(int feesConfigStatusNt) {
		this.feesConfigStatusNt = feesConfigStatusNt;
	}
	public int getFeesConfigStatus() {
		return feesConfigStatus;
	}
	public void setFeesConfigStatus(int feesConfigStatus) {
		this.feesConfigStatus = feesConfigStatus;
	}
	public List<FeesConfigurationDetVb> getFeesConfigurationDetList() {
		return FeesConfigurationDetList;
	}
	public void setFeesConfigurationDetList(
			List<FeesConfigurationDetVb> feesConfigurationDetList) {
		FeesConfigurationDetList = feesConfigurationDetList;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}
	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public int getCalculationRecordsCount() {
		return calculationRecordsCount;
	}
	public void setCalculationRecordsCount(int calculationRecordsCount) {
		this.calculationRecordsCount = calculationRecordsCount;
	}
	private int pendingRecordsCount = 0;
	private int calculationRecordsCount = 0;
	
	public boolean compare(FeesConfigurationVb lObject) {
		String thisUnitChare = "";
		String objUnitChare = "";
		if(!ValidationUtil.isValid(this.getUnitcharge())){
			thisUnitChare = "0";
		}else{
			thisUnitChare = this.getUnitcharge();
		}
		if(!ValidationUtil.isValid(lObject.unitcharge)){
			objUnitChare = "0";
		}else{
			objUnitChare = lObject.unitcharge;
		}
		String thisPercentage = "";
		String objPercentage = "";
		if(!ValidationUtil.isValid(this.getPercentage())){
			thisPercentage = "0";
		}else{
			thisPercentage = this.getPercentage();
		}
		if(!ValidationUtil.isValid(lObject.percentage)){
			objPercentage = "0";
		}else{
			objPercentage = lObject.percentage;
		}
		String thisMinAmt = "";
		String objMinAmt = "";
		if(!ValidationUtil.isValid(this.getMaxAmount())){
			thisMinAmt = "0";
		}else{
			thisMinAmt = this.getMaxAmount();
		}
		if(!ValidationUtil.isValid(lObject.minAmount)){
			objMinAmt = "0";
		}else{
			objMinAmt = lObject.minAmount;
		}
		String thisMaxAmt = "";
		String objMaxAmt = "";
		if(!ValidationUtil.isValid(this.getMaxAmount())){
			thisMaxAmt = "0";
		}else{
			thisMaxAmt = this.getMaxAmount();
		}
		if(!ValidationUtil.isValid(lObject.maxAmount)){
			objMaxAmt = "0";
		}else{
			objMaxAmt = lObject.maxAmount;
		}
		if(lObject == null){return true;}
		if(this.getCountry() != null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.getLeBook() != null && lObject.leBook !=null && this.leBook.trim().equalsIgnoreCase(lObject.leBook.trim()))
		if(this.getChargeID() != null && lObject.chargeID !=null && this.chargeID.trim().equalsIgnoreCase(lObject.chargeID.trim()))
		if(this.getBusinessLineId() != null && lObject.businessLineId !=null && this.businessLineId.trim().equalsIgnoreCase(lObject.businessLineId.trim()))
		if(this.getIncomeExpQuery() != null && lObject.incomeExpQuery !=null && this.incomeExpQuery.trim().equalsIgnoreCase(lObject.incomeExpQuery.trim()))
		if(this.getChargeDescription() != null && lObject.chargeDescription !=null && this.chargeDescription.trim().equalsIgnoreCase(lObject.chargeDescription.trim()))
		if(this.getShortDescription() != null && lObject.shortDescription !=null && this.shortDescription.trim().equalsIgnoreCase(lObject.shortDescription.trim()))
		if(this.getFlatAmount() != null && lObject.flatAmount !=null && Float.parseFloat(this.flatAmount.trim()) == Float.parseFloat(lObject.flatAmount.trim()))
		if(this.getFeesType() != null && lObject.feesType !=null && this.feesType.trim().equalsIgnoreCase(lObject.feesType.trim()))
		if(this.getTax() != null && lObject.tax !=null && Float.parseFloat(this.tax.trim()) == Float.parseFloat(lObject.tax.trim()))
		if(thisUnitChare != null && objUnitChare !=null && Float.parseFloat(thisUnitChare.trim()) == Float.parseFloat(objUnitChare.trim()))
		if(thisPercentage != null && objPercentage !=null && !"".equalsIgnoreCase(thisPercentage) && !"".equalsIgnoreCase(objPercentage) && Float.parseFloat(thisPercentage.trim()) == Float.parseFloat(objPercentage.trim()))
		if(thisMinAmt != null && objMinAmt !=null && !"".equalsIgnoreCase(thisMinAmt) && !"".equalsIgnoreCase(objMinAmt) && Float.parseFloat(thisMinAmt.trim()) == Float.parseFloat(objMinAmt.trim()))
		if(thisMaxAmt != null && objMaxAmt !=null && !"".equalsIgnoreCase(thisMaxAmt) && !"".equalsIgnoreCase(objMaxAmt) && Float.parseFloat(thisMaxAmt.trim()) == Float.parseFloat(objMaxAmt.trim()))
		if(this.getCalculationBasis() != null && lObject.calculationBasis !=null && this.calculationBasis.trim().equalsIgnoreCase(lObject.calculationBasis.trim()))
		if(this.getCalculationType() != null && lObject.calculationType !=null && this.calculationType.trim().equalsIgnoreCase(lObject.calculationType.trim()))
		if(this.getFeesConfigStatus()== lObject.feesConfigStatus)
		if(this.getInterestBasis()== lObject.interestBasis)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;

		return false;
	}
	public String getFeesType() {
		return feesType;
	}
	public void setFeesType(String feesType) {
		this.feesType = feesType;
	}
	public int getFeesTypeAt() {
		return feesTypeAt;
	}
	public void setFeesTypeAt(int feesTypeAt) {
		this.feesTypeAt = feesTypeAt;
	}
	public String getBusinessLineId() {
		return businessLineId;
	}
	public void setBusinessLineId(String businessLineId) {
		this.businessLineId = businessLineId;
	}
	public int getInterestBasisNT() {
		return interestBasisNT;
	}
	public void setInterestBasisNT(int interestBasisNT) {
		this.interestBasisNT = interestBasisNT;
	}
	public int getInterestBasis() {
		return interestBasis;
	}
	public void setInterestBasis(int interestBasis) {
		this.interestBasis = interestBasis;
	}
	public String getIncomeExpQuery() {
		return incomeExpQuery;
	}
	public void setIncomeExpQuery(String incomeExpQuery) {
		this.incomeExpQuery = incomeExpQuery;
	}
	public String getBusinessLineIdDesc() {
		return businessLineIdDesc;
	}
	public void setBusinessLineIdDesc(String businessLineIdDesc) {
		this.businessLineIdDesc = businessLineIdDesc;
	}	
}