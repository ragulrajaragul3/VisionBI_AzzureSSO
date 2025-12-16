package com.vision.vb;

import java.util.List;

public class KPIProcessDefinitionDetailsVb extends CommonVb{

	private static final long serialVersionUID = 1L;
	private String	kpiProcessDefId;
	private String	kpiProcessDefSequence;
	private String	country;
	private String	leBook;
	private String	kpiVersionId;
	private String	kpiId;
	private String	kpiIdDesc;
	private String	kpiType;
	private String	target;
	private String	displayTarget;
	private String	weightage;
	private int	kpiProcessDetailsStatusNt = 1;
	private int	kpiProcessDetailsStatus = -1;
	private String	staffId;
	private String appraiseReviewComments;
	private int	appraiseeReviewStatusNt= 207;
	private int	appraiseeReviewStatus = 0;
	private int	appraiseeReviewStatusDb = 0;
	private String	actual;
	private String	score;
	private String	actualWeightage;
	private String	achievements;
	private String	remarks;
	private String	selfAppraisal;
	private String computedValue;
	private String computedWeightage;
	private String	kpiRatingTemplateId;
	private List<KpiTemplateDetailsVb> templateDetails = null;
	private int categoryNt = 209;
	private int category = -1;
	private String categoryDesc;
	private int subCategoryNt = 210;
	private int subCategory = -1;
	private Boolean budgetQuery=false;
	private String budgetQueryValue;
	private String levelScore;
	private String levelScore1;
	private String levelScore2;
	private String levelScore3;
	private String levelScore4;
	private String levelScore5;
	private String levelAchievements;
	private String levelRemarks;
	
	public Boolean getBudgetQuery() {
		return budgetQuery;
	}
	public void setBudgetQuery(Boolean budgetQuery) {
		this.budgetQuery = budgetQuery;
	}
	public String getKpiProcessDefId() {
		return kpiProcessDefId;
	}
	public void setKpiProcessDefId(String kpiProcessDefId) {
		this.kpiProcessDefId = kpiProcessDefId;
	}
	public String getKpiProcessDefSequence() {
		return kpiProcessDefSequence;
	}
	public void setKpiProcessDefSequence(String kpiProcessDefSequence) {
		this.kpiProcessDefSequence = kpiProcessDefSequence;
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
	public String getKpiVersionId() {
		return kpiVersionId;
	}
	public void setKpiVersionId(String kpiVersionId) {
		this.kpiVersionId = kpiVersionId;
	}
	public String getKpiId() {
		return kpiId;
	}
	public void setKpiId(String kpiId) {
		this.kpiId = kpiId;
	}
	public String getTarget() {
		return target;
	}
	public void setTarget(String yarget) {
		this.target = yarget;
	}
	public String getWeightage() {
		return weightage;
	}
	public void setWeightage(String weightage) {
		this.weightage = weightage;
	}
	public String getKpiIdDesc() {
		return kpiIdDesc;
	}
	public void setKpiIdDesc(String kpiIdDesc) {
		this.kpiIdDesc = kpiIdDesc;
	}
	public String getStaffId() {
		return staffId;
	}
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}
	public int getKpiProcessDetailsStatusNt() {
		return kpiProcessDetailsStatusNt;
	}
	public void setKpiProcessDetailsStatusNt(int kpiProcessDetailsStatusNt) {
		this.kpiProcessDetailsStatusNt = kpiProcessDetailsStatusNt;
	}
	public int getKpiProcessDetailsStatus() {
		return kpiProcessDetailsStatus;
	}
	public void setKpiProcessDetailsStatus(int kpiProcessDetailsStatus) {
		this.kpiProcessDetailsStatus = kpiProcessDetailsStatus;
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
	public String getActualWeightage() {
		return actualWeightage;
	}
	public void setActualWeightage(String actualWeightage) {
		this.actualWeightage = actualWeightage;
	}
	public String getAchievements() {
		return achievements;
	}
	public void setAchievements(String achivements) {
		this.achievements = achivements;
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
	public String getAppraiseReviewComments() {
		return appraiseReviewComments;
	}
	public void setAppraiseReviewComments(String appraiseReviewComments) {
		this.appraiseReviewComments = appraiseReviewComments;
	}
	public int getAppraiseeReviewStatusNt() {
		return appraiseeReviewStatusNt;
	}
	public void setAppraiseeReviewStatusNt(int appraiseeReviewStatusNt) {
		this.appraiseeReviewStatusNt = appraiseeReviewStatusNt;
	}
	public int getAppraiseeReviewStatus() {
		return appraiseeReviewStatus;
	}
	public void setAppraiseeReviewStatus(int appraiseeReviewStatus) {
		this.appraiseeReviewStatus = appraiseeReviewStatus;
	}
	public String getKpiType() {
		return kpiType;
	}
	public void setKpiType(String kpiType) {
		this.kpiType = kpiType;
	}
	public String getComputedValue() {
		return computedValue;
	}
	public void setComputedValue(String computedValue) {
		this.computedValue = computedValue;
	}
	public String getComputedWeightage() {
		return computedWeightage;
	}
	public void setComputedWeightage(String computedWeightage) {
		this.computedWeightage = computedWeightage;
	}
	public String getKpiRatingTemplateId() {
		return kpiRatingTemplateId;
	}
	public void setKpiRatingTemplateId(String kpiRatingTemplateId) {
		this.kpiRatingTemplateId = kpiRatingTemplateId;
	}
	public List<KpiTemplateDetailsVb> getTemplateDetails() {
		return templateDetails;
	}
	public void setTemplateDetails(List<KpiTemplateDetailsVb> templateDetails) {
		this.templateDetails = templateDetails;
	}
	public String getDisplayTarget() {
		return displayTarget;
	}
	public void setDisplayTarget(String displayTarget) {
		this.displayTarget = displayTarget;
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
	public String getBudgetQueryValue() {
		return budgetQueryValue;
	}
	public void setBudgetQueryValue(String budgetQueryValue) {
		this.budgetQueryValue = budgetQueryValue;
	}
	public String getCategoryDesc() {
		return categoryDesc;
	}
	public void setCategoryDesc(String categoryDesc) {
		this.categoryDesc = categoryDesc;
	}
	public String getLevelScore() {
		return levelScore;
	}
	public void setLevelScore(String levelScore) {
		this.levelScore = levelScore;
	}
	public String getLevelScore1() {
		return levelScore1;
	}
	public void setLevelScore1(String levelScore1) {
		this.levelScore1 = levelScore1;
	}
	public String getLevelScore2() {
		return levelScore2;
	}
	public void setLevelScore2(String levelScore2) {
		this.levelScore2 = levelScore2;
	}
	public String getLevelScore3() {
		return levelScore3;
	}
	public void setLevelScore3(String levelScore3) {
		this.levelScore3 = levelScore3;
	}
	public String getLevelScore4() {
		return levelScore4;
	}
	public void setLevelScore4(String levelScore4) {
		this.levelScore4 = levelScore4;
	}
	public String getLevelScore5() {
		return levelScore5;
	}
	public void setLevelScore5(String levelScore5) {
		this.levelScore5 = levelScore5;
	}
	public String getLevelAchievements() {
		return levelAchievements;
	}
	public void setLevelAchievements(String levelAchievements) {
		this.levelAchievements = levelAchievements;
	}
	public String getLevelRemarks() {
		return levelRemarks;
	}
	public void setLevelRemarks(String levelRemarks) {
		this.levelRemarks = levelRemarks;
	}
	public int getAppraiseeReviewStatusDb() {
		return appraiseeReviewStatusDb;
	}
	public void setAppraiseeReviewStatusDb(int appraiseeReviewStatusDb) {
		this.appraiseeReviewStatusDb = appraiseeReviewStatusDb;
	}
}