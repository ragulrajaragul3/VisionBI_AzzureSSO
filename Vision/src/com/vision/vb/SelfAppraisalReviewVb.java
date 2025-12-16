package com.vision.vb;


public class SelfAppraisalReviewVb extends CommonVb{
	private static final long serialVersionUID = 1L;
	private String country;
	private String leBook;
	private String staffId;
	private String staffName;
	private String definitionId;
	private String versionId;
	private String versionName;
	private String periodStart;
	private String periodEnd;
	private String sequence;
	private String kpiId;
	private String kpiIdDescription;
	private String weightage;
	private String target;
	private String displayTarget;
	private String comments;
	private int reviewStatus= -1;
	private int reviewStatusNt= 207;
	private String appraiserId;
	private int appriseeReviewStatusNT = 207;
	private int appriseeReviewStatus = -1;
	private String appraiserName;
	private String appraiserDesgn;
	private String appraiseReviewComments;
	private String routingSequence;
	private String appraiserWeightage;
	private int categoryNt = 209;
	private int category = -1;
	private int subCategoryNt = 210;
	private int subCategory = -1;
	private int processStatus = -1;
	private String allowAppraiseReview;
	private String score;
	private String computedWeightage;
	private String achievements;
	private String remarks;
	private String selfAppraisalComments;
	private String finalScore;
	private String overAllScore;
	private String commendationScore;
	private String disciplinaryScore;
	private String feedBack;
	private String actionPlan;
	private String trainingNeeds;
	private String generalComments;
	private String appraiseeComments;
	private String feedBackLevel1;
	private String actionPlanLevel1;
	private String trainingNeedsLevel1;
	private String generalCommentsLevel1;
	private String appraiseeCommentsLevel1;
	
	public String getScore() {
		return score;
	}
	public void setScore(String score) {
		this.score = score;
	}
	public String getComputedWeightage() {
		return computedWeightage;
	}
	public void setComputedWeightage(String computedWeightage) {
		this.computedWeightage = computedWeightage;
	}
	public String getAchievements() {
		return achievements;
	}
	public void setAchievements(String achievements) {
		this.achievements = achievements;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getSelfAppraisalComments() {
		return selfAppraisalComments;
	}
	public void setSelfAppraisalComments(String selfAppraisalComments) {
		this.selfAppraisalComments = selfAppraisalComments;
	}
	public String getFinalScore() {
		return finalScore;
	}
	public void setFinalScore(String finalScore) {
		this.finalScore = finalScore;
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
	public String getGeneralComments() {
		return generalComments;
	}
	public void setGeneralComments(String generalComments) {
		this.generalComments = generalComments;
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
	public String getAppraiserWeightage() {
		return appraiserWeightage;
	}
	public void setAppraiserWeightage(String appraiserWeightage) {
		this.appraiserWeightage = appraiserWeightage;
	}
	public String getSequence() {
		return sequence;
	}
	public void setSequence(String sequence) {
		this.sequence = sequence;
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
	public String getWeightage() {
		return weightage;
	}
	public void setWeightage(String weightage) {
		this.weightage = weightage;
	}
	public String getTarget() {
		return target;
	}
	public void setTarget(String target) {
		this.target = target;
	}
	public int getReviewStatus() {
		return reviewStatus;
	}
	public void setReviewStatus(int reviewStatus) {
		this.reviewStatus = reviewStatus;
	}
	public int getReviewStatusNt() {
		return reviewStatusNt;
	}
	public void setReviewStatusNt(int reviewStatusNt) {
		this.reviewStatusNt = reviewStatusNt;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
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
	public String getDefinitionId() {
		return definitionId;
	}
	public void setDefinitionId(String definitionId) {
		this.definitionId = definitionId;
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
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getComments() {
		return comments;
	}
	public void setComments(String comments) {
		this.comments = comments;
	}
	public String getAppraiserId() {
		return appraiserId;
	}
	public void setAppraiserId(String appraiserId) {
		this.appraiserId = appraiserId;
	}
	public String getDisplayTarget() {
		return displayTarget;
	}
	public void setDisplayTarget(String displayTarget) {
		this.displayTarget = displayTarget;
	}
	public int getAppriseeReviewStatusNT() {
		return appriseeReviewStatusNT;
	}
	public void setAppriseeReviewStatusNT(int appriseeReviewStatusNT) {
		this.appriseeReviewStatusNT = appriseeReviewStatusNT;
	}
	public int getAppriseeReviewStatus() {
		return appriseeReviewStatus;
	}
	public void setAppriseeReviewStatus(int appriseeReviewStatus) {
		this.appriseeReviewStatus = appriseeReviewStatus;
	}
	public String getAppraiserName() {
		return appraiserName;
	}
	public void setAppraiserName(String appraiserName) {
		this.appraiserName = appraiserName;
	}
	public String getAppraiserDesgn() {
		return appraiserDesgn;
	}
	public void setAppraiserDesgn(String appraiserDesgn) {
		this.appraiserDesgn = appraiserDesgn;
	}
	public String getRoutingSequence() {
		return routingSequence;
	}
	public void setRoutingSequence(String routingSequence) {
		this.routingSequence = routingSequence;
	}
	public String getAppraiseReviewComments() {
		return appraiseReviewComments;
	}
	public void setAppraiseReviewComments(String appraiseReviewComments) {
		this.appraiseReviewComments = appraiseReviewComments;
	}
}