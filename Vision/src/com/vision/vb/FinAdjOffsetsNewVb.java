package com.vision.vb;

import java.util.List;

public class FinAdjOffsetsNewVb extends CommonVb{
	private String	country = "";
	private String	leBook = "";
	private int	offsetTypeNt =  0;
	private int	offsetType =  0;
	private String	adjReference = "";
	private int	faReasonCodeNt =  171;
	private int	faReasonCode  =  -1;
	private String	supplement = "";
	private String	originatingOuc = "";
	private String	currencyOffset = "";
	private String	fdFactor = "0";
	private int	balTypeNt = 24;
	private String	balType =  "-1";
	private int	postedStatusAt =  0;
	private String	postedStatus = "";
	private int	finAdjOffsetStatusNt  =  0;
	private int	finAdjOffsetStatus =  0;
    private String proStatus ="";
    private String proStatusDesc ="";
    private String proFatelErrorDesc ="";
    private String errorDesc ="";
    private String financialDly = "";
    private String elemintationAdj  = "";
    private String minorityInterestFlag  = "";
    private boolean reviewEnable = true;
    private List<FrlMemoMappingsNewVb> frlMemoMappingsNewList = null;
    
	private int  finFrmFilterStatusNt = 1;
	private int  finFrmFilterStatus = -1;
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
	public int getOffsetTypeNt() {
		return offsetTypeNt;
	}
	public void setOffsetTypeNt(int offsetTypeNt) {
		this.offsetTypeNt = offsetTypeNt;
	}
	public int getOffsetType() {
		return offsetType;
	}
	public void setOffsetType(int offsetType) {
		this.offsetType = offsetType;
	}
	public String getAdjReference() {
		return adjReference;
	}
	public void setAdjReference(String adjReference) {
		this.adjReference = adjReference;
	}
	public int getFaReasonCodeNt() {
		return faReasonCodeNt;
	}
	public void setFaReasonCodeNt(int faReasonCodeNt) {
		this.faReasonCodeNt = faReasonCodeNt;
	}
	public int getFaReasonCode() {
		return faReasonCode;
	}
	public void setFaReasonCode(int faReasonCode) {
		this.faReasonCode = faReasonCode;
	}
	public String getSupplement() {
		return supplement;
	}
	public void setSupplement(String supplement) {
		this.supplement = supplement;
	}
	public String getOriginatingOuc() {
		return originatingOuc;
	}
	public void setOriginatingOuc(String originatingOuc) {
		this.originatingOuc = originatingOuc;
	}
	public String getCurrencyOffset() {
		return currencyOffset;
	}
	public void setCurrencyOffset(String currencyOffset) {
		this.currencyOffset = currencyOffset;
	}
	public String getFdFactor() {
		return fdFactor;
	}
	public void setFdFactor(String fdFactor) {
		this.fdFactor = fdFactor;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public int getPostedStatusAt() {
		return postedStatusAt;
	}
	public void setPostedStatusAt(int postedStatusAt) {
		this.postedStatusAt = postedStatusAt;
	}
	public String getPostedStatus() {
		return postedStatus;
	}
	public void setPostedStatus(String postedStatus) {
		this.postedStatus = postedStatus;
	}
	public int getFinAdjOffsetStatusNt() {
		return finAdjOffsetStatusNt;
	}
	public void setFinAdjOffsetStatusNt(int finAdjOffsetStatusNt) {
		this.finAdjOffsetStatusNt = finAdjOffsetStatusNt;
	}
	public int getFinAdjOffsetStatus() {
		return finAdjOffsetStatus;
	}
	public void setFinAdjOffsetStatus(int finAdjOffsetStatus) {
		this.finAdjOffsetStatus = finAdjOffsetStatus;
	}
	public String getProStatus() {
		return proStatus;
	}
	public void setProStatus(String proStatus) {
		this.proStatus = proStatus;
	}
	public String getProStatusDesc() {
		return proStatusDesc;
	}
	public void setProStatusDesc(String proStatusDesc) {
		this.proStatusDesc = proStatusDesc;
	}
	public String getProFatelErrorDesc() {
		return proFatelErrorDesc;
	}
	public void setProFatelErrorDesc(String proFatelErrorDesc) {
		this.proFatelErrorDesc = proFatelErrorDesc;
	}
	public String getErrorDesc() {
		return errorDesc;
	}
	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}
	public String getFinancialDly() {
		return financialDly;
	}
	public void setFinancialDly(String financialDly) {
		this.financialDly = financialDly;
	}
	public String getElemintationAdj() {
		return elemintationAdj;
	}
	public void setElemintationAdj(String elemintationAdj) {
		this.elemintationAdj = elemintationAdj;
	}
	public String getMinorityInterestFlag() {
		return minorityInterestFlag;
	}
	public void setMinorityInterestFlag(String minorityInterestFlag) {
		this.minorityInterestFlag = minorityInterestFlag;
	}
	public boolean isReviewEnable() {
		return reviewEnable;
	}
	public void setReviewEnable(boolean reviewEnable) {
		this.reviewEnable = reviewEnable;
	}
	public List<FrlMemoMappingsNewVb> getFrlMemoMappingsNewList() {
		return frlMemoMappingsNewList;
	}
	public void setFrlMemoMappingsNewList(List<FrlMemoMappingsNewVb> frlMemoMappingsNewList) {
		this.frlMemoMappingsNewList = frlMemoMappingsNewList;
	}
	public String getBalType() {
		return balType;
	}
	public void setBalType(String balType) {
		this.balType = balType;
	}
	public boolean compare(FinAdjOffsetsNewVb lObject) {
		if(lObject == null){return true;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.adjReference != null && lObject.adjReference != null && this.adjReference.trim().equalsIgnoreCase(lObject.adjReference.trim()))
		if(this.faReasonCode == lObject.faReasonCode)
		if(this.originatingOuc != null && lObject.originatingOuc !=null && this.originatingOuc.trim().equalsIgnoreCase(lObject.originatingOuc.trim()))
		if(this.supplement != null && lObject.supplement !=null && this.supplement.trim().equalsIgnoreCase(lObject.supplement.trim()))
		if(this.balType != null && lObject.balType !=null && this.balType.trim().equalsIgnoreCase(lObject.balType.trim()))
		if(this.currencyOffset != null && lObject.currencyOffset !=null && this.currencyOffset.trim().equalsIgnoreCase(lObject.currencyOffset.trim()))
		if(this.fdFactor != null && lObject.fdFactor !=null && this.fdFactor.trim().equalsIgnoreCase(lObject.fdFactor.trim()))
		if(this.financialDly != null && lObject.financialDly !=null && this.financialDly.trim().equalsIgnoreCase(lObject.financialDly.trim()))
		if(this.elemintationAdj != null && lObject.elemintationAdj !=null && this.elemintationAdj.trim().equalsIgnoreCase(lObject.elemintationAdj.trim()))
		if(this.minorityInterestFlag != null && lObject.minorityInterestFlag !=null && this.minorityInterestFlag.trim().equalsIgnoreCase(lObject.minorityInterestFlag.trim()))
			return true;
		
		return false;
	}
	public int getFinFrmFilterStatusNt() {
		return finFrmFilterStatusNt;
	}
	public void setFinFrmFilterStatusNt(int finFrmFilterStatusNt) {
		this.finFrmFilterStatusNt = finFrmFilterStatusNt;
	}
	public int getFinFrmFilterStatus() {
		return finFrmFilterStatus;
	}
	public void setFinFrmFilterStatus(int finFrmFilterStatus) {
		this.finFrmFilterStatus = finFrmFilterStatus;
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
