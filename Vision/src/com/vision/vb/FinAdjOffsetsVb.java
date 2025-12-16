package com.vision.vb;

public class FinAdjOffsetsVb extends CommonVb{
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
	private String	glEnrichId = "";
	private String	plGlStart = "";
	private String	plGlStartDesc = "";
	private String	plGlEnd  = "";
	private String	plGlEndDesc = "";
	private String	bsGlStart = "";
	private String	bsGlStartDesc = "";
	private String	bsGlEnd = "";
	private String	bsGlEndDesc = "";
	private String	mrlAttributeLevel =  "-1";
	private String	mrlAttributeStart = "";
	private String	mrlAttributeEnd = "";
	private int	balTypeNt = 24;
	private String	mrlBalType =  "-1";
	private String	frlAttributeLevel =  "-1";
	private String	frlAttributeStart = "";
	private String	frlAttributeEnd = "";
	private String	frlBalType =  "-1";
	private String	misCcy = "";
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
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getPlGlStart() {
		return plGlStart;
	}
	public void setPlGlStart(String plGlStart) {
		this.plGlStart = plGlStart;
	}
	public String getPlGlStartDesc() {
		return plGlStartDesc;
	}
	public void setPlGlStartDesc(String plGlStartDesc) {
		this.plGlStartDesc = plGlStartDesc;
	}
	public String getPlGlEnd() {
		return plGlEnd;
	}
	public void setPlGlEnd(String plGlEnd) {
		this.plGlEnd = plGlEnd;
	}
	public String getPlGlEndDesc() {
		return plGlEndDesc;
	}
	public void setPlGlEndDesc(String plGlEndDesc) {
		this.plGlEndDesc = plGlEndDesc;
	}
	public String getBsGlStart() {
		return bsGlStart;
	}
	public void setBsGlStart(String bsGlStart) {
		this.bsGlStart = bsGlStart;
	}
	public String getBsGlStartDesc() {
		return bsGlStartDesc;
	}
	public void setBsGlStartDesc(String bsGlStartDesc) {
		this.bsGlStartDesc = bsGlStartDesc;
	}
	public String getBsGlEnd() {
		return bsGlEnd;
	}
	public void setBsGlEnd(String bsGlEnd) {
		this.bsGlEnd = bsGlEnd;
	}
	public String getBsGlEndDesc() {
		return bsGlEndDesc;
	}
	public void setBsGlEndDesc(String bsGlEndDesc) {
		this.bsGlEndDesc = bsGlEndDesc;
	}
	public String getMrlAttributeLevel() {
		return mrlAttributeLevel;
	}
	public void setMrlAttributeLevel(String mrlAttributeLevel) {
		this.mrlAttributeLevel = mrlAttributeLevel;
	}
	public String getMrlAttributeStart() {
		return mrlAttributeStart;
	}
	public void setMrlAttributeStart(String mrlAttributeStart) {
		this.mrlAttributeStart = mrlAttributeStart;
	}
	public String getMrlAttributeEnd() {
		return mrlAttributeEnd;
	}
	public void setMrlAttributeEnd(String mrlAttributeEnd) {
		this.mrlAttributeEnd = mrlAttributeEnd;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public String getMrlBalType() {
		return mrlBalType;
	}
	public void setMrlBalType(String mrlBalType) {
		this.mrlBalType = mrlBalType;
	}
	public String getFrlAttributeLevel() {
		return frlAttributeLevel;
	}
	public void setFrlAttributeLevel(String frlAttributeLevel) {
		this.frlAttributeLevel = frlAttributeLevel;
	}
	public String getFrlAttributeStart() {
		return frlAttributeStart;
	}
	public void setFrlAttributeStart(String frlAttributeStart) {
		this.frlAttributeStart = frlAttributeStart;
	}
	public String getFrlAttributeEnd() {
		return frlAttributeEnd;
	}
	public void setFrlAttributeEnd(String frlAttributeEnd) {
		this.frlAttributeEnd = frlAttributeEnd;
	}
	public String getFrlBalType() {
		return frlBalType;
	}
	public void setFrlBalType(String frlBalType) {
		this.frlBalType = frlBalType;
	}
	public String getMisCcy() {
		return misCcy;
	}
	public void setMisCcy(String misCcy) {
		this.misCcy = misCcy;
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
}
