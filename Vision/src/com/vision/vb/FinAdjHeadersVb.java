package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class FinAdjHeadersVb extends CommonVb{
	private static final long serialVersionUID = 1734568552218241015L;
	private String country = "";
	private String leBook = "";
	private String yearMonth = "";
	private int adjSourceAt = 402;
	private String adjSource = "";
	private String adjReference = "";
	private int dataTypeAt = 301;
	private String dataType = "";
	private int faReasonCodeNt = 0;
	private int faReasonCode = -1;
	private String supplement = "";
	private String originatingOuc = "";
	private String originatingOucDesc = "";
	private String reversalFlag = "";
	private String financialsDaily = "";
	private String finDlyEndDate = "";
	private int finAdjHeadersStatusNt = 101;
	private int finAdjHeadersStatus = -1;
	private String status = "";
	private String category = "";
	private String actionId = "";
	private String newRecordFlag = "Y";
	private String bulkUpdateFlag = "";
	private String lineNumber = "";
	private boolean authorizationEnable= false;
	private int authorizeDetailCount = 0;
	private int unAuthorizeDetailCount = 0;
	private int unAuthorizationPOCount = 0;
	private boolean warningsProcessed = false;
	private boolean updateRecord = false;
	private List<FinAdjDetailsVb> finAdjDetailsList =  new ArrayList<FinAdjDetailsVb>(0);
	
	private String validationFlag = "";
	private String partialFlag = "";
	private String errorMsg="";
	private int successCnt=0;
	private int failureCnt=0;
	private String action="";
	private boolean updatePosting = false;
	private int finAdjId =0;
	private String verifierFlag = "";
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
	public String getYearMonth() {
		return yearMonth;
	}
	public void setYearMonth(String yearMonth) {
		this.yearMonth = yearMonth;
	}
	public int getAdjSourceAt() {
		return adjSourceAt;
	}
	public void setAdjSourceAt(int adjSourceAt) {
		this.adjSourceAt = adjSourceAt;
	}
	public String getAdjSource() {
		return adjSource;
	}
	public void setAdjSource(String adjSource) {
		this.adjSource = adjSource;
	}
	public String getAdjReference() {
		return adjReference;
	}
	public void setAdjReference(String adjReference) {
		this.adjReference = adjReference;
	}
	public int getDataTypeAt() {
		return dataTypeAt;
	}
	public void setDataTypeAt(int dataTypeAt) {
		this.dataTypeAt = dataTypeAt;
	}
	public String getDataType() {
		return dataType;
	}
	public void setDataType(String dataType) {
		this.dataType = dataType;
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
	public String getOriginatingOucDesc() {
		return originatingOucDesc;
	}
	public void setOriginatingOucDesc(String originatingOucDesc) {
		this.originatingOucDesc = originatingOucDesc;
	}
	public String getReversalFlag() {
		return reversalFlag;
	}
	public void setReversalFlag(String reversalFlag) {
		this.reversalFlag = reversalFlag;
	}
	public String getFinancialsDaily() {
		return financialsDaily;
	}
	public void setFinancialsDaily(String financialsDaily) {
		this.financialsDaily = financialsDaily;
	}
	public String getFinDlyEndDate() {
		return finDlyEndDate;
	}
	public void setFinDlyEndDate(String finDlyEndDate) {
		this.finDlyEndDate = finDlyEndDate;
	}
	public int getFinAdjHeadersStatusNt() {
		return finAdjHeadersStatusNt;
	}
	public void setFinAdjHeadersStatusNt(int finAdjHeadersStatusNt) {
		this.finAdjHeadersStatusNt = finAdjHeadersStatusNt;
	}
	public int getFinAdjHeadersStatus() {
		return finAdjHeadersStatus;
	}
	public void setFinAdjHeadersStatus(int finAdjHeadersStatus) {
		this.finAdjHeadersStatus = finAdjHeadersStatus;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getNewRecordFlag() {
		return newRecordFlag;
	}
	public void setNewRecordFlag(String newRecordFlag) {
		this.newRecordFlag = newRecordFlag;
	}
	public String getBulkUpdateFlag() {
		return bulkUpdateFlag;
	}
	public void setBulkUpdateFlag(String bulkUpdateFlag) {
		this.bulkUpdateFlag = bulkUpdateFlag;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public boolean isAuthorizationEnable() {
		return authorizationEnable;
	}
	public void setAuthorizationEnable(boolean authorizationEnable) {
		this.authorizationEnable = authorizationEnable;
	}
	public boolean isWarningsProcessed() {
		return warningsProcessed;
	}
	public void setWarningsProcessed(boolean warningsProcessed) {
		this.warningsProcessed = warningsProcessed;
	}
	public boolean isUpdateRecord() {
		return updateRecord;
	}
	public void setUpdateRecord(boolean updateRecord) {
		this.updateRecord = updateRecord;
	}
	public List<FinAdjDetailsVb> getFinAdjDetailsList() {
		return finAdjDetailsList;
	}
	public void setFinAdjDetailsList(List<FinAdjDetailsVb> finAdjDetailsList) {
		this.finAdjDetailsList = finAdjDetailsList;
	}
	public String getValidationFlag() {
		return validationFlag;
	}
	public void setValidationFlag(String validationFlag) {
		this.validationFlag = validationFlag;
	}
	public String getPartialFlag() {
		return partialFlag;
	}
	public void setPartialFlag(String partialFlag) {
		this.partialFlag = partialFlag;
	}
	public String getErrorMsg() {
		return errorMsg;
	}
	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public int getSuccessCnt() {
		return successCnt;
	}
	public void setSuccessCnt(int successCnt) {
		this.successCnt = successCnt;
	}
	public int getFailureCnt() {
		return failureCnt;
	}
	public void setFailureCnt(int failureCnt) {
		this.failureCnt = failureCnt;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public int getUnAuthorizationPOCount() {
		return unAuthorizationPOCount;
	}
	public void setUnAuthorizationPOCount(int unAuthorizationPOCount) {
		this.unAuthorizationPOCount = unAuthorizationPOCount;
	}
	public int getAuthorizeDetailCount() {
		return authorizeDetailCount;
	}
	public void setAuthorizeDetailCount(int authorizeDetailCount) {
		this.authorizeDetailCount = authorizeDetailCount;
	}
	public int getUnAuthorizeDetailCount() {
		return unAuthorizeDetailCount;
	}
	public void setUnAuthorizeDetailCount(int unAuthorizeDetailCount) {
		this.unAuthorizeDetailCount = unAuthorizeDetailCount;
	}
	public boolean isUpdatePosting() {
		return updatePosting;
	}
	public void setUpdatePosting(boolean updatePosting) {
		this.updatePosting = updatePosting;
	}
	public int getFinAdjId() {
		return finAdjId;
	}
	public void setFinAdjId(int finAdjId) {
		this.finAdjId = finAdjId;
	}
	public boolean compare(FinAdjHeadersVb lObject){
		if(lObject == null){return false;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.yearMonth != null && lObject.yearMonth !=null && this.yearMonth.trim() .equalsIgnoreCase(lObject.yearMonth.trim()))
		if(this.adjSource != null && lObject.adjSource !=null && this.adjSource.trim() .equalsIgnoreCase(lObject.adjSource.trim()))
		if(this.adjReference != null && lObject.adjReference !=null && this.adjReference.trim() .equalsIgnoreCase(lObject.adjReference.trim()))
		if(this.dataType != null && lObject.dataType !=null && this.dataType.trim() .equalsIgnoreCase(lObject.dataType.trim()))
		if(this.supplement != null && lObject.supplement !=null && this.supplement.trim() .equalsIgnoreCase(lObject.supplement.trim()))
		if(this.originatingOuc != null && lObject.originatingOuc !=null && this.originatingOuc.trim() .equalsIgnoreCase(lObject.originatingOuc.trim()))
		if(this.reversalFlag != null && lObject.reversalFlag !=null && this.reversalFlag.trim() .equalsIgnoreCase(lObject.reversalFlag.trim()))
		if(this.financialsDaily != null && lObject.financialsDaily !=null && this.financialsDaily.trim() .equalsIgnoreCase(lObject.financialsDaily.trim()))
		if(this.finDlyEndDate != null && lObject.finDlyEndDate !=null && this.finDlyEndDate.trim() .equalsIgnoreCase(lObject.finDlyEndDate.trim()))
		if(this.faReasonCode == lObject.faReasonCode)
		if(this.finAdjHeadersStatus == lObject.finAdjHeadersStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator()){
			return true;
		}
		return false;
	}
	public String getVerifierFlag() {
		return verifierFlag;
	}
	public void setVerifierFlag(String verifierFlag) {
		this.verifierFlag = verifierFlag;
	}	
}
