package com.vision.vb;


public class AppraisalStatusReportVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private String country;
	private String leBook;
	private String visionOuc;
	private String visionOucDesc;
	private String kpiVersionId;
	private String kpiVersionDescription;
	private String validityStart;
	private String validityEnd;
	private String definitionId;
	private int appraisalStatusNt = 206;
	private int appraisalStatus = -1;
	private String staffId;
	private String staffIdName;
	private String doj;
	private String designation;
	private String pendingWith;
	private String feedBack;
	private String actionPlan;
	private String trainingNeeds;
	private String comments;
	private String appraiseeComments;
	private String sequence;
	private String appraiserId;
	private String appraiserName;
	private String appraiserDOJ;
	private String appraiserDesignation;
	private String completionDate;
	private String finalScore;
	private String overAllScore;
	private String commendationScore;
	private String disciplinaryScore;
	private String totalScore;
	private int workFlowStatusNt = 205;
	private int workFlowStatus = -1;

	private String kpiId;
	private String kpiIdDescription;
	private String weigtage;
	private String target;
	private String displayTarget;
	private String actual;
	private String score;
	private String actualPercent;
	private String actualWeightage;
	private String achivements;
	private String remarks;
	private String selfAppraisal;
	private String type;
	private String templateId;
	private int recordCount = 0;
	private int categoryNt = 209;
	private int category = -1;
	private int subCategoryNt = 210;
	private int subCategory = -1;
	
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
	public int getRecordCount() {
		return recordCount;
	}
	public void setRecordCount(int recordCount) {
		this.recordCount = recordCount;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getTemplateId() {
		return templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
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
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public String getKpiVersionId() {
		return kpiVersionId;
	}
	public void setKpiVersionId(String kpiVersionId) {
		this.kpiVersionId = kpiVersionId;
	}
	public String getKpiVersionDescription() {
		return kpiVersionDescription;
	}
	public void setKpiVersionDescription(String kpiVersionDescription) {
		this.kpiVersionDescription = kpiVersionDescription;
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
	public int getAppraisalStatusNt() {
		return appraisalStatusNt;
	}
	public void setAppraisalStatusNt(int appraisalStatusNt) {
		this.appraisalStatusNt = appraisalStatusNt;
	}
	public int getAppraisalStatus() {
		return appraisalStatus;
	}
	public void setAppraisalStatus(int appraisalStatus) {
		this.appraisalStatus = appraisalStatus;
	}
	public String getStaffId() {
		return staffId;
	}
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}
	public String getStaffIdName() {
		return staffIdName;
	}
	public void setStaffIdName(String staffIdName) {
		this.staffIdName = staffIdName;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	
	public String getFinalScore() {
		return finalScore;
	}
	public void setFinalScore(String finalScore) {
		this.finalScore = finalScore;
	}
	public String getPendingWith() {
		return pendingWith;
	}
	public void setPendingWith(String pendingWith) {
		this.pendingWith = pendingWith;
	}
	public String getDesignation() {
		return designation;
	}
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	public String getDefinitionId() {
		return definitionId;
	}
	public void setDefinitionId(String definitionId) {
		this.definitionId = definitionId;
	}
	public String getSequence() {
		return sequence;
	}
	public void setSequence(String sequence) {
		this.sequence = sequence;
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
	public String getAppraiserDOJ() {
		return appraiserDOJ;
	}
	public void setAppraiserDOJ(String appraiserDOJ) {
		this.appraiserDOJ = appraiserDOJ;
	}
	public String getAppraiserDesignation() {
		return appraiserDesignation;
	}
	public void setAppraiserDesignation(String appraiserDesignation) {
		this.appraiserDesignation = appraiserDesignation;
	}
	public String getCompletionDate() {
		return completionDate;
	}
	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}
	public int getWorkFlowStatusNt() {
		return workFlowStatusNt;
	}
	public void setWorkFlowStatusNt(int workFlowStatusNt) {
		this.workFlowStatusNt = workFlowStatusNt;
	}
	public int getWorkFlowStatus() {
		return workFlowStatus;
	}
	public void setWorkFlowStatus(int workFlowStatus) {
		this.workFlowStatus = workFlowStatus;
	}
	public String getKpiId() {
		return kpiId;
	}
	public void setKpiId(String kpiId) {
		this.kpiId = kpiId;
	}
	public String getKpiIdDescription() {
		return kpiIdDescription;
	}
	public void setKpiIdDescription(String kpiIdDescription) {
		this.kpiIdDescription = kpiIdDescription;
	}
	public String getWeigtage() {
		return weigtage;
	}
	public void setWeigtage(String weigtage) {
		this.weigtage = weigtage;
	}
	public String getTarget() {
		return target;
	}
	public void setTarget(String target) {
		this.target = target;
	}
	public String getActual() {
		return actual;
	}
	public void setActual(String actual) {
		this.actual = actual;
	}
	public String getScore() {
		return score;
	}
	public void setScore(String score) {
		this.score = score;
	}
	public String getActualPercent() {
		return actualPercent;
	}
	public void setActualPercent(String actualPercent) {
		this.actualPercent = actualPercent;
	}
	public String getActualWeightage() {
		return actualWeightage;
	}
	public void setActualWeightage(String actualWeightage) {
		this.actualWeightage = actualWeightage;
	}
	public String getAchivements() {
		return achivements;
	}
	public void setAchivements(String achivements) {
		this.achivements = achivements;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getSelfAppraisal() {
		return selfAppraisal;
	}
	public void setSelfAppraisal(String selfAppraisal) {
		this.selfAppraisal = selfAppraisal;
	}
	public String getTotalScore() {
		return totalScore;
	}
	public void setTotalScore(String totalScore) {
		this.totalScore = totalScore;
	}
	public String getDisplayTarget() {
		return displayTarget;
	}
	public void setDisplayTarget(String displayTarget) {
		this.displayTarget = displayTarget;
	}
	public String getAppraiseeComments() {
		return appraiseeComments;
	}
	public void setAppraiseeComments(String appraiseeComments) {
		this.appraiseeComments = appraiseeComments;
	}
	public String getOverAllScore() {
		return overAllScore;
	}
	public void setOverAllScore(String overAllScore) {
		this.overAllScore = overAllScore;
	}
	public String getCommendationScore() {
		return commendationScore;
	}
	public void setCommendationScore(String commendationScore) {
		this.commendationScore = commendationScore;
	}
	public String getDisciplinaryScore() {
		return disciplinaryScore;
	}
	public void setDisciplinaryScore(String disciplinaryScore) {
		this.disciplinaryScore = disciplinaryScore;
	}
}
