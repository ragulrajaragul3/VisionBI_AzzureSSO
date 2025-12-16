package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class KPIProcessDefinitionVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private String	country;
	private String	leBook;
	private String	kpiProcessDefId;
	private String	kpiVersionId;
	private String	validityStart;
	private String	validityEnd;
	private int	assignmentTypeAt = 604;
	private String	assignmentType = "-1";
	private String	staffId;
	private String	staffIdName;
	private int roleCodeAt = 601;
	private String roleCode = "-1";
	private String roleCodeDesc;
	private String	visionOuc;
	private String	visionOucDesc;
	private int	kpiProcessDefStatusNt = 1;
	private int	kpiProcessDefStatus = -1;
	private List<KPIProcessDefinitionDetailsVb> kpiProcessDetails = new ArrayList<KPIProcessDefinitionDetailsVb>(0);
	private List<KPIProcessRoutingVb> kpiProcessRoutings = new ArrayList<KPIProcessRoutingVb>(0);
	private String kpiVersionDescription="";
	private int pendingRecordsCount = 0;
	private int detailsRecordsCount = 0;
	private int processStatusNt = 206;
	private int processStatus = -1;
	private String allowAppraiseReview = "N";
	private String dbAllowAppraiseReview = "N";
	private String allowSelfAppraisal = "N";
	private String oucLevelFlag = "N";
	private String roleCodeFlag = "N";
	private String appraisalStart = "";
	private String appraisalEnd = "";
	private String maxSequence ="0";
	private int processMethodNt = 212;
	private int processMethod = -1;
	private String errorDescription;
	private String seqNo;
	
	public String getSeqNo() {
		return seqNo;
	}
	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}
	public String getMaxSequence() {
		return maxSequence;
	}
	public void setMaxSequence(String maxSequence) {
		this.maxSequence = maxSequence;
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
	public String getKpiProcessDefId() {
		return kpiProcessDefId;
	}
	public void setKpiProcessDefId(String kpiProcessDefId) {
		this.kpiProcessDefId = kpiProcessDefId;
	}
	public String getKpiVersionId() {
		return kpiVersionId;
	}
	public void setKpiVersionId(String kpiVersionId) {
		this.kpiVersionId = kpiVersionId;
	}
	public String getValidityStart() {
		return validityStart;
	}
	public void setValidityStart(String validityStart) {
		this.validityStart = validityStart;
	}
	public String getValidityEnd() {
		return validityEnd;
	}
	public void setValidityEnd(String validityEnd) {
		this.validityEnd = validityEnd;
	}
	public int getAssignmentTypeAt() {
		return assignmentTypeAt;
	}
	public void setAssignmentTypeAt(int assignmentTypeAt) {
		this.assignmentTypeAt = assignmentTypeAt;
	}
	public String getAssignmentType() {
		return assignmentType;
	}
	public void setAssignmentType(String assignmentType) {
		this.assignmentType = assignmentType;
	}
	public String getStaffId() {
		return staffId;
	}
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public int getKpiProcessDefStatusNt() {
		return kpiProcessDefStatusNt;
	}
	public void setKpiProcessDefStatusNt(int kpiProcessDefStatusNt) {
		this.kpiProcessDefStatusNt = kpiProcessDefStatusNt;
	}
	public int getKpiProcessDefStatus() {
		return kpiProcessDefStatus;
	}
	public void setKpiProcessDefStatus(int kpiProcessDefStatus) {
		this.kpiProcessDefStatus = kpiProcessDefStatus;
	}
	public List<KPIProcessDefinitionDetailsVb> getKpiProcessDetails() {
		return kpiProcessDetails;
	}
	public void setKpiProcessDetails(
			List<KPIProcessDefinitionDetailsVb> kpiProcessDetails) {
		this.kpiProcessDetails = kpiProcessDetails;
	}
	public String getKpiVersionDescription() {
		return kpiVersionDescription;
	}
	public void setKpiVersionDescription(String kpiVersionDescription) {
		this.kpiVersionDescription = kpiVersionDescription;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}
	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public int getDetailsRecordsCount() {
		return detailsRecordsCount;
	}
	public void setDetailsRecordsCount(int detailsRecordsCount) {
		this.detailsRecordsCount = detailsRecordsCount;
	}
	public String getStaffIdName() {
		return staffIdName;
	}
	public void setStaffIdName(String staffIdName) {
		this.staffIdName = staffIdName;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public boolean compare(KPIProcessDefinitionVb lObject) {
		if(lObject == null){return true;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.kpiProcessDefId != null && lObject.kpiProcessDefId !=null && this.kpiProcessDefId.trim().equalsIgnoreCase(lObject.kpiProcessDefId.trim()))
		if(this.kpiVersionId != null && lObject.kpiVersionId !=null && this.kpiVersionId.trim().equalsIgnoreCase(lObject.kpiVersionId.trim()))
		if(this.visionOuc != null && lObject.visionOuc !=null && this.visionOuc.trim().equalsIgnoreCase(lObject.visionOuc.trim()))
		if(this.staffId != null && lObject.staffId !=null && this.staffId.trim().equalsIgnoreCase(lObject.staffId.trim()))
		if(this.assignmentType != null && lObject.assignmentType !=null && this.assignmentType.trim() .equalsIgnoreCase(lObject.assignmentType.trim()))
		if(this.validityStart != null && lObject.validityStart !=null && this.validityStart.trim().equalsIgnoreCase(lObject.validityStart.trim()))
		if(this.validityEnd != null && lObject.validityEnd !=null && this.validityEnd.trim().equalsIgnoreCase(lObject.validityEnd.trim()))
		if(this.kpiProcessDefStatus == lObject.kpiProcessDefStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;
		
		return false;
	}
	public int getProcessStatusNt() {
		return processStatusNt;
	}
	public void setProcessStatusNt(int processStatusNt) {
		this.processStatusNt = processStatusNt;
	}
	public int getProcessStatus() {
		return processStatus;
	}
	public void setProcessStatus(int processStatus) {
		this.processStatus = processStatus;
	}
	public String getAllowAppraiseReview() {
		return allowAppraiseReview;
	}
	public void setAllowAppraiseReview(String allowAppraiseReview) {
		this.allowAppraiseReview = allowAppraiseReview;
	}
	public String getOucLevelFlag() {
		return oucLevelFlag;
	}
	public void setOucLevelFlag(String oucLevelFlag) {
		this.oucLevelFlag = oucLevelFlag;
	}
	public List<KPIProcessRoutingVb> getKpiProcessRoutings() {
		return kpiProcessRoutings;
	}
	public void setKpiProcessRoutings(List<KPIProcessRoutingVb> kpiProcessRoutings) {
		this.kpiProcessRoutings = kpiProcessRoutings;
	}
	public String getAllowSelfAppraisal() {
		return allowSelfAppraisal;
	}
	public void setAllowSelfAppraisal(String allowSelfAppraisal) {
		this.allowSelfAppraisal = allowSelfAppraisal;
	}
	public String getDbAllowAppraiseReview() {
		return dbAllowAppraiseReview;
	}
	public void setDbAllowAppraiseReview(String dbAllowAppraiseReview) {
		this.dbAllowAppraiseReview = dbAllowAppraiseReview;
	}
	public String getAppraisalStart() {
		return appraisalStart;
	}
	public void setAppraisalStart(String appraisalStart) {
		this.appraisalStart = appraisalStart;
	}
	public String getAppraisalEnd() {
		return appraisalEnd;
	}
	public void setAppraisalEnd(String appraisalEnd) {
		this.appraisalEnd = appraisalEnd;
	}
	public int getRoleCodeAt() {
		return roleCodeAt;
	}
	public void setRoleCodeAt(int roleCodeAt) {
		this.roleCodeAt = roleCodeAt;
	}
	public String getRoleCode() {
		return roleCode;
	}
	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}
	public String getRoleCodeFlag() {
		return roleCodeFlag;
	}
	public void setRoleCodeFlag(String roleCodeFlag) {
		this.roleCodeFlag = roleCodeFlag;
	}
	public String getRoleCodeDesc() {
		return roleCodeDesc;
	}
	public void setRoleCodeDesc(String roleCodeDesc) {
		this.roleCodeDesc = roleCodeDesc;
	}
	public int getProcessMethodNt() {
		return processMethodNt;
	}
	public void setProcessMethodNt(int processMethodNt) {
		this.processMethodNt = processMethodNt;
	}
	public int getProcessMethod() {
		return processMethod;
	}
	public void setProcessMethod(int processMethod) {
		this.processMethod = processMethod;
	}	
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}

	
}
