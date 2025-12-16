package com.vision.vb;
import java.util.List;
public class FinAdjRemapsVb extends CommonVb{
	private	String	actionId="";
	private	String	action="";
	private	String	errorDesc="";
	private	String	category="";
	private	String	errorMsg="";
	private	String	procStatus="";
	private	String	country="";
	private	String	leBook="";
	private	String	adjReference="";
	private	int		faReasonCodeNt=0;
	private	int		faReasonCode=-1;
	private	String	originatingOuc="";
	private	String	originatingOucDesc="";
	private	String	supplement="";
	
	private	String	remapCustomerIdMgt="";
	
	private	String	remapCustomerId="";
	private	String	remapGlEnrichId="";
	private	String	remapPlGl="";
	private	String	remapBsGl="";
	private	String	remapVisionOuc="";
	private	String	remapVisionSbu="";
	private	String	remapAccountOfficer="";
	private	String	remapCostCenter="";
	private	String	remapContractId="";
	private	String	remapOfficeAccount="";
	private	String	remapPoolCode="";
	private	String	remapFinancialAttribute1="";
	private	String	remapFinancialAttribute2="";
	private	String	remapFinancialAttribute3="";
	private	String	financialsMonthly="";
	private	String	financialsDaily="";
	private	String	financialsHistory="";
	private	String	yearMonthStart="";
	private	String	yearMonthEnd="";
	private	int		postedStatusAt=0;
	private	String	postedStatus="";
	private	int		finAdjRemapsStatusNt=0;
	private	int		finAdjRemapsStatus=-1;
	private String 	proStatusDesc ="";
	private String 	proFatelErrorDesc ="";
	private boolean reviewEnable = false;
	
	private int  finFrmFilterStatusNt = 1;
	private int  finFrmFilterStatus = -1;
	private int pendingRecordsCount = 0;
	private int offsetRecordsCount = 0;
	private String dailyOracleHint = "";
	private String monthOracleHint = "";
	private String historyOracleHint = "";
	private String postedDate = "";
	
	private List<FrlMemoMappingsNewVb> frlMemoMappingsNewVb = null;
	
	public List<FrlMemoMappingsNewVb> getFrlMemoMappingsNewVb() {
		return frlMemoMappingsNewVb;
	}
	public void setFrlMemoMappingsNewVb(List<FrlMemoMappingsNewVb> frlMemoMappingsNewVb) {
		this.frlMemoMappingsNewVb = frlMemoMappingsNewVb;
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
	public int getOffsetRecordsCount() {
		return offsetRecordsCount;
	}
	public void setOffsetRecordsCount(int offsetRecordsCount) {
		this.offsetRecordsCount = offsetRecordsCount;
	}
	public void setFinFrmFilterStatus(int finFrmFilterStatus) {
		this.finFrmFilterStatus = finFrmFilterStatus;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public String getErrorDesc() {
		return errorDesc;
	}
	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public String getProcStatus() {
		return procStatus;
	}
	public void setProcStatus(String procStatus) {
		this.procStatus = procStatus;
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
	public String getOriginatingOuc() {
		return originatingOuc;
	}
	public void setOriginatingOuc(String originatingOuc) {
		this.originatingOuc = originatingOuc;
	}
	public String getOriginatingOucDesc() {
		return originatingOucDesc;
	}
	public void setOriginatingOucDesc(String originatingOucDesc) {
		this.originatingOucDesc = originatingOucDesc;
	}
	public String getSupplement() {
		return supplement;
	}
	public void setSupplement(String supplement) {
		this.supplement = supplement;
	}
	
	public String getRemapCustomerIdMgt() {
		return remapCustomerIdMgt;
	}
	public void setRemapCustomerIdMgt(String remapCustomerIdMgt) {
		this.remapCustomerIdMgt = remapCustomerIdMgt;
	}
	public String getRemapCustomerId() {
		return remapCustomerId;
	}
	public void setRemapCustomerId(String remapCustomerId) {
		this.remapCustomerId = remapCustomerId;
	}
	public String getRemapGlEnrichId() {
		return remapGlEnrichId;
	}
	public void setRemapGlEnrichId(String remapGlEnrichId) {
		this.remapGlEnrichId = remapGlEnrichId;
	}
	public String getRemapPlGl() {
		return remapPlGl;
	}
	public void setRemapPlGl(String remapPlGl) {
		this.remapPlGl = remapPlGl;
	}
	public String getRemapBsGl() {
		return remapBsGl;
	}
	public void setRemapBsGl(String remapBsGl) {
		this.remapBsGl = remapBsGl;
	}
	public String getRemapVisionOuc() {
		return remapVisionOuc;
	}
	public void setRemapVisionOuc(String remapVisionOuc) {
		this.remapVisionOuc = remapVisionOuc;
	}
	public String getRemapVisionSbu() {
		return remapVisionSbu;
	}
	public void setRemapVisionSbu(String remapVisionSbu) {
		this.remapVisionSbu = remapVisionSbu;
	}
	public String getRemapAccountOfficer() {
		return remapAccountOfficer;
	}
	public void setRemapAccountOfficer(String remapAccountOfficer) {
		this.remapAccountOfficer = remapAccountOfficer;
	}
	public String getRemapCostCenter() {
		return remapCostCenter;
	}
	public void setRemapCostCenter(String remapCostCenter) {
		this.remapCostCenter = remapCostCenter;
	}
	public String getRemapContractId() {
		return remapContractId;
	}
	public void setRemapContractId(String remapContractId) {
		this.remapContractId = remapContractId;
	}
	public String getRemapPoolCode() {
		return remapPoolCode;
	}
	public void setRemapPoolCode(String remapPoolCode) {
		this.remapPoolCode = remapPoolCode;
	}
	public String getRemapFinancialAttribute1() {
		return remapFinancialAttribute1;
	}
	public void setRemapFinancialAttribute1(String remapFinancialAttribute1) {
		this.remapFinancialAttribute1 = remapFinancialAttribute1;
	}
	public String getRemapFinancialAttribute2() {
		return remapFinancialAttribute2;
	}
	public void setRemapFinancialAttribute2(String remapFinancialAttribute2) {
		this.remapFinancialAttribute2 = remapFinancialAttribute2;
	}
	public String getRemapFinancialAttribute3() {
		return remapFinancialAttribute3;
	}
	public void setRemapFinancialAttribute3(String remapFinancialAttribute3) {
		this.remapFinancialAttribute3 = remapFinancialAttribute3;
	}
	public String getFinancialsMonthly() {
		return financialsMonthly;
	}
	public void setFinancialsMonthly(String financialsMonthly) {
		this.financialsMonthly = financialsMonthly;
	}
	public String getFinancialsDaily() {
		return financialsDaily;
	}
	public void setFinancialsDaily(String financialsDaily) {
		this.financialsDaily = financialsDaily;
	}
	public String getFinancialsHistory() {
		return financialsHistory;
	}
	public void setFinancialsHistory(String financialsHistory) {
		this.financialsHistory = financialsHistory;
	}
	public String getYearMonthStart() {
		return yearMonthStart;
	}
	public void setYearMonthStart(String yearMonthStart) {
		this.yearMonthStart = yearMonthStart;
	}
	public String getYearMonthEnd() {
		return yearMonthEnd;
	}
	public void setYearMonthEnd(String yearMonthEnd) {
		this.yearMonthEnd = yearMonthEnd;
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
	public int getFinAdjRemapsStatusNt() {
		return finAdjRemapsStatusNt;
	}
	public void setFinAdjRemapsStatusNt(int finAdjRemapsStatusNt) {
		this.finAdjRemapsStatusNt = finAdjRemapsStatusNt;
	}
	public int getFinAdjRemapsStatus() {
		return finAdjRemapsStatus;
	}
	public void setFinAdjRemapsStatus(int finAdjRemapsStatus) {
		this.finAdjRemapsStatus = finAdjRemapsStatus;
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
	
	public String getRemapOfficeAccount() {
		return remapOfficeAccount;
	}
	public void setRemapOfficeAccount(String remapOfficeAccount) {
		this.remapOfficeAccount = remapOfficeAccount;
	}
	public boolean isReviewEnable() {
		return reviewEnable;
	}
	public void setReviewEnable(boolean reviewEnable) {
		this.reviewEnable = reviewEnable;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}
	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public String getDailyOracleHint() {
		return dailyOracleHint;
	}
	public void setDailyOracleHint(String dailyOracleHint) {
		this.dailyOracleHint = dailyOracleHint;
	}
	public String getMonthOracleHint() {
		return monthOracleHint;
	}
	public void setMonthOracleHint(String monthOracleHint) {
		this.monthOracleHint = monthOracleHint;
	}
	public String getHistoryOracleHint() {
		return historyOracleHint;
	}
	public void setHistoryOracleHint(String historyOracleHint) {
		this.historyOracleHint = historyOracleHint;
	}
	public String getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(String postedDate) {
		this.postedDate = postedDate;
	}
	public boolean compare(FinAdjRemapsVb lObject) {
		if(lObject == null){return true;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.adjReference != null && lObject.adjReference != null && this.adjReference.trim().equalsIgnoreCase(lObject.adjReference.trim()))
		if(this.faReasonCode == lObject.faReasonCode)
		if(this.originatingOuc != null && lObject.originatingOuc !=null && this.originatingOuc.trim().equalsIgnoreCase(lObject.originatingOuc.trim()))
		if(this.supplement != null && lObject.supplement !=null && this.supplement.trim().equalsIgnoreCase(lObject.supplement.trim()))
		if(this.remapCustomerIdMgt != null && lObject.remapCustomerIdMgt !=null && this.remapCustomerIdMgt.trim().equalsIgnoreCase(lObject.remapCustomerIdMgt.trim()))
		if(this.remapCustomerId != null && lObject.remapCustomerId !=null && this.remapCustomerId.trim().equalsIgnoreCase(lObject.remapCustomerId.trim()))
		if(this.remapGlEnrichId != null && lObject.remapGlEnrichId !=null && this.remapGlEnrichId.trim().equalsIgnoreCase(lObject.remapGlEnrichId.trim()))
		if(this.remapPlGl != null && lObject.remapPlGl !=null && this.remapPlGl.trim().equalsIgnoreCase(lObject.remapPlGl.trim()))
		if(this.remapBsGl != null && lObject.remapBsGl !=null && this.remapBsGl.trim().equalsIgnoreCase(lObject.remapBsGl.trim()))
		if(this.remapVisionOuc != null && lObject.remapVisionOuc !=null && this.remapVisionOuc.trim().equalsIgnoreCase(lObject.remapVisionOuc.trim()))
		if(this.remapVisionSbu != null && lObject.remapVisionSbu !=null && this.remapVisionSbu.trim().equalsIgnoreCase(lObject.remapVisionSbu.trim()))
		if(this.remapAccountOfficer != null && lObject.remapAccountOfficer !=null && this.remapAccountOfficer.trim().equalsIgnoreCase(lObject.remapAccountOfficer.trim()))
		if(this.remapCostCenter != null && lObject.remapCostCenter !=null && this.remapCostCenter.trim().equalsIgnoreCase(lObject.remapCostCenter.trim()))
		if(this.remapContractId != null && lObject.remapContractId !=null && this.remapContractId.trim().equalsIgnoreCase(lObject.remapContractId.trim()))
		if(this.remapOfficeAccount != null && lObject.remapOfficeAccount !=null && this.remapOfficeAccount.trim().equalsIgnoreCase(lObject.remapOfficeAccount.trim()))
		if(this.remapPoolCode != null && lObject.remapPoolCode !=null && this.remapPoolCode.trim().equalsIgnoreCase(lObject.remapPoolCode.trim()))
		if(this.remapFinancialAttribute1 != null && lObject.remapFinancialAttribute1 !=null && this.remapFinancialAttribute1.trim().equalsIgnoreCase(lObject.remapFinancialAttribute1.trim()))
		if(this.remapFinancialAttribute2 != null && lObject.remapFinancialAttribute2 !=null && this.remapFinancialAttribute2.trim().equalsIgnoreCase(lObject.remapFinancialAttribute2.trim()))
		if(this.remapFinancialAttribute3 != null && lObject.remapFinancialAttribute3 !=null && this.remapFinancialAttribute3.trim().equalsIgnoreCase(lObject.remapFinancialAttribute3.trim()))
		if(this.financialsMonthly != null && lObject.financialsMonthly !=null && this.financialsMonthly.trim().equalsIgnoreCase(lObject.financialsMonthly.trim()))
		if(this.financialsMonthly != null && lObject.financialsMonthly !=null && this.financialsMonthly.trim().equalsIgnoreCase(lObject.financialsMonthly.trim()))
		if(this.financialsDaily != null && lObject.financialsDaily !=null && this.financialsDaily.trim().equalsIgnoreCase(lObject.financialsDaily.trim()))
		if(this.financialsHistory != null && lObject.financialsHistory !=null && this.financialsHistory.trim().equalsIgnoreCase(lObject.financialsHistory.trim()))
		if(this.yearMonthStart != null && lObject.yearMonthStart !=null && this.yearMonthStart.trim().equalsIgnoreCase(lObject.yearMonthStart.trim()))
		if(this.yearMonthEnd != null && lObject.yearMonthEnd !=null && this.yearMonthEnd.trim().equalsIgnoreCase(lObject.yearMonthEnd.trim()))
			return true;
		
		return false;
	}	
}
