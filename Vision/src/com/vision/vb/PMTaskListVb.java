package com.vision.vb;



public class PMTaskListVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String counrty;
	private String leBook;
	private String appraiserId;
	private String appraiserName;
	private String appraiserDesignation;
	private String visionOUC;
	private String visionOUCDesc;
	private int assessmentStatusNt = 205;
	private int assessmentStatus = -1;
	private String periodStart;
	private String periodEnd;
	private String staffId;
	private String staffName;
	private String versionId;
	private String versionName;
	private String definitionId;
	private String routingSequence;
	private String routeType;
	private boolean allowSelfAppraisal = false;
	private String designation;
	private String staffDOJ;
	private String staffDesignation;
	private String feedBack;
	private String actionPlan;
	private String trainingNeeds;
	private String comments;
	private String appraiseeComments;
	private String finalScore;
	private int processStatusNt = 206;
	private int processStatus = -1;
	private int categoryNt = 209;
	private int category = -1;
	private int subCategoryNt = 210;
	private int subCategory = -1;
	private String feedBackLevel1;
	private String actionPlanLevel1;
	private String trainingNeedsLevel1;
	private String generalCommentsLevel1;
	private String appraiseeCommentsLevel1;
	private int roleCodeAt;
	private String roleCode;
	private String roleCodeDesc;
	private String sequenceNumber;
	private int processMethodNt = 212;
	private int processMethod = -1;
	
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
	public int getCategoryNt() {
		return categoryNt;
	}
	public void setCategoryNt(int categoryNt) {
		this.categoryNt = categoryNt;
	}
	public int getCategory() {
		return category;
	}
	public void setCategory(int category) {
		this.category = category;
	}
	public int getSubCategoryNt() {
		return subCategoryNt;
	}
	public void setSubCategoryNt(int subCategoryNt) {
		this.subCategoryNt = subCategoryNt;
	}
	public int getSubCategory() {
		return subCategory;
	}
	public void setSubCategory(int subCategory) {
		this.subCategory = subCategory;
	}
	public String getDefinitionId() {
		return definitionId;
	}
	public void setDefinitionId(String definitionId) {
		this.definitionId = definitionId;
	}
	public String getRoutingSequence() {
		return routingSequence;
	}
	public void setRoutingSequence(String routingSequence) {
		this.routingSequence = routingSequence;
	}
	public String getRouteType() {
		return routeType;
	}
	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}
	public boolean isAllowSelfAppraisal() {
		return allowSelfAppraisal;
	}
	public void setAllowSelfAppraisal(boolean allowSelfAppraisal) {
		this.allowSelfAppraisal = allowSelfAppraisal;
	}
	public int getAssessmentStatusNt() {
		return assessmentStatusNt;
	}
	public void setAssessmentStatusNt(int assessmentStatusNt) {
		this.assessmentStatusNt = assessmentStatusNt;
	}
	public int getAssessmentStatus() {
		return assessmentStatus;
	}
	public void setAssessmentStatus(int assessmentStatus) {
		this.assessmentStatus = assessmentStatus;
	}
	public String getCounrty() {
		return counrty;
	}
	public void setCounrty(String counrty) {
		this.counrty = counrty;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getAppraiserId() {
		return appraiserId;
	}
	public void setAppraiserId(String appraiserId) {
		this.appraiserId = appraiserId;
	}
	public String getAppraiserName() {
		return appraiserName;
	}
	public void setAppraiserName(String appraiserName) {
		this.appraiserName = appraiserName;
	}
	public String getAppraiserDesignation() {
		return appraiserDesignation;
	}
	public void setAppraiserDesignation(String appraiserDesignation) {
		this.appraiserDesignation = appraiserDesignation;
	}
	public String getVisionOUC() {
		return visionOUC;
	}
	public void setVisionOUC(String visionOUC) {
		this.visionOUC = visionOUC;
	}
	public String getVisionOUCDesc() {
		return visionOUCDesc;
	}
	public void setVisionOUCDesc(String visionOUCDesc) {
		this.visionOUCDesc = visionOUCDesc;
	}
	public String getPeriodStart() {
		return periodStart;
	}
	public void setPeriodStart(String periodStart) {
		this.periodStart = periodStart;
	}
	public String getPeriodEnd() {
		return periodEnd;
	}
	public void setPeriodEnd(String periodEnd) {
		this.periodEnd = periodEnd;
	}
	public String getStaffId() {
		return staffId;
	}
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}
	public String getStaffName() {
		return staffName;
	}
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	public String getVersionName() {
		return versionName;
	}
	public void setVersionName(String versionName) {
		this.versionName = versionName;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getStaffDOJ() {
		return staffDOJ;
	}
	public void setStaffDOJ(String staffDOJ) {
		this.staffDOJ = staffDOJ;
	}
	public String getFeedBack() {
		return feedBack;
	}
	public void setFeedBack(String feedBack) {
		this.feedBack = feedBack;
	}
	public String getActionPlan() {
		return actionPlan;
	}
	public void setActionPlan(String actionPlan) {
		this.actionPlan = actionPlan;
	}
	public String getTrainingNeeds() {
		return trainingNeeds;
	}
	public void setTrainingNeeds(String trainingNeeds) {
		this.trainingNeeds = trainingNeeds;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getFinalScore() {
		return finalScore;
	}
	public void setFinalScore(String finalScore) {
		this.finalScore = finalScore;
	}
	public String getStaffDesignation() {
		return staffDesignation;
	}
	public void setStaffDesignation(String staffDesignation) {
		this.staffDesignation = staffDesignation;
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
	public String getAppraiseeComments() {
		return appraiseeComments;
	}
	public void setAppraiseeComments(String appraiseeComments) {
		this.appraiseeComments = appraiseeComments;
	}
	public String getFeedBackLevel1() {
		return feedBackLevel1;
	}
	public void setFeedBackLevel1(String feedBackLevel1) {
		this.feedBackLevel1 = feedBackLevel1;
	}
	public String getActionPlanLevel1() {
		return actionPlanLevel1;
	}
	public void setActionPlanLevel1(String actionPlanLevel1) {
		this.actionPlanLevel1 = actionPlanLevel1;
	}
	public String getTrainingNeedsLevel1() {
		return trainingNeedsLevel1;
	}
	public void setTrainingNeedsLevel1(String trainingNeedsLevel1) {
		this.trainingNeedsLevel1 = trainingNeedsLevel1;
	}
	public String getGeneralCommentsLevel1() {
		return generalCommentsLevel1;
	}
	public void setGeneralCommentsLevel1(String generalCommentsLevel1) {
		this.generalCommentsLevel1 = generalCommentsLevel1;
	}
	public String getAppraiseeCommentsLevel1() {
		return appraiseeCommentsLevel1;
	}
	public void setAppraiseeCommentsLevel1(String appraiseeCommentsLevel1) {
		this.appraiseeCommentsLevel1 = appraiseeCommentsLevel1;
	}
	
	
	public int getRoleCodeAt() {
		return roleCodeAt;
	}
	
	public void setRoleCodeAt(int roleCodeAt) {
		this.roleCodeAt = roleCodeAt;
	}
	public String getRoleCodeDesc() {
		return roleCodeDesc;
	}
	
	public String getRoleCode() {
		return roleCode;
	}
	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}
	public void setRoleCodeDesc(String roleCodeDesc) {
		this.roleCodeDesc = roleCodeDesc;
	}
	public String getSequenceNumber() {
		return sequenceNumber;
	}
	public void setSequenceNumber(String sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}

}
