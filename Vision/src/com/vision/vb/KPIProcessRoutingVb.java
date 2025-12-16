package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class KPIProcessRoutingVb extends CommonVb{
	private static final long serialVersionUID = 1L;
	private String country;
	private String leBook;
	private String kpiProcessDefId;		
	private String kpiVersionId;
	private String staffId;
	private String routingSequence;
	private String appraiserStaffId;
	private String appraiserStaffName;
	private String routeType;
	private String allowSelfAppraisal = "N";
	private int assesstmentStatusNT = 0;
	private int assessmentStatsus = -1;
	private String assessmentEndDate;
	private String completionDate;
	private int routingStatusNt = 1;
	private int routingStatus = -1;
	private String kpiVersionDescription;
	private String staffIdName;
	private String dbRouteType;
	private String appraiserWeightage;
	private String allowAppraiserWeightage = "N";
	private boolean kpiSelected = false;
	private List<KPIProcessRoutingDetailsVb> routingDetailsAC = new ArrayList<KPIProcessRoutingDetailsVb>(0);
	private String parentSequence;
	private String appraiseReviewComments;
	private int appriseeReviewStatusNT = 207;
	private int appriseeReviewStatus;
	private int appriseeRejectCount = 0;
	private String sequenceNumber;

	public String getSequenceNumber() {
		return sequenceNumber;
	}
	public void setSequenceNumber(String sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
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
	public String getStaffId() {
		return staffId;
	}
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}
	public String getRoutingSequence() {
		return routingSequence;
	}
	public void setRoutingSequence(String routingSequence) {
		this.routingSequence = routingSequence;
	}
	public String getAppraiserStaffId() {
		return appraiserStaffId;
	}
	public void setAppraiserStaffId(String appraiserStaffId) {
		this.appraiserStaffId = appraiserStaffId;
	}
	public String getRouteType() {
		return routeType;
	}
	public void setRouteType(String routeType) {
		this.routeType = routeType;
	}
	public String getAllowSelfAppraisal() {
		return allowSelfAppraisal;
	}
	public void setAllowSelfAppraisal(String allowSelfAppraisal) {
		this.allowSelfAppraisal = allowSelfAppraisal;
	}
	public int getAssesstmentStatusNT() {
		return assesstmentStatusNT;
	}
	public void setAssesstmentStatusNT(int assesstmentStatusNT) {
		this.assesstmentStatusNT = assesstmentStatusNT;
	}
	public int getAssessmentStatsus() {
		return assessmentStatsus;
	}
	public void setAssessmentStatsus(int assessmentStatsus) {
		this.assessmentStatsus = assessmentStatsus;
	}
	public String getAssessmentEndDate() {
		return assessmentEndDate;
	}
	public void setAssessmentEndDate(String assessmentEndDate) {
		this.assessmentEndDate = assessmentEndDate;
	}
	public String getCompletionDate() {
		return completionDate;
	}
	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}
	public int getRoutingStatusNt() {
		return routingStatusNt;
	}
	public void setRoutingStatusNt(int routingStatusNt) {
		this.routingStatusNt = routingStatusNt;
	}
	public int getRoutingStatus() {
		return routingStatus;
	}
	public void setRoutingStatus(int routingStatus) {
		this.routingStatus = routingStatus;
	}
	public String getKpiVersionDescription() {
		return kpiVersionDescription;
	}
	public void setKpiVersionDescription(String kpiVersionDescription) {
		this.kpiVersionDescription = kpiVersionDescription;
	}
	public String getStaffIdName() {
		return staffIdName;
	}
	public void setStaffIdName(String staffIdName) {
		this.staffIdName = staffIdName;
	}
	public String getDbRouteType() {
		return dbRouteType;
	}
	public void setDbRouteType(String dbRouteType) {
		this.dbRouteType = dbRouteType;
	}
	public String getAppraiserWeightage() {
		return appraiserWeightage;
	}
	public void setAppraiserWeightage(String appraiserWeightage) {
		this.appraiserWeightage = appraiserWeightage;
	}
	public String getAllowAppraiserWeightage() {
		return allowAppraiserWeightage;
	}
	public void setAllowAppraiserWeightage(String allowAppraiserWeightage) {
		this.allowAppraiserWeightage = allowAppraiserWeightage;
	}
	public boolean isKpiSelected() {
		return kpiSelected;
	}
	public void setKpiSelected(boolean kpiSelected) {
		this.kpiSelected = kpiSelected;
	}
	public List<KPIProcessRoutingDetailsVb> getRoutingDetailsAC() {
		return routingDetailsAC;
	}
	public void setRoutingDetailsAC(
			List<KPIProcessRoutingDetailsVb> routingDetailsAC) {
		this.routingDetailsAC = routingDetailsAC;
	}
	public String getAppraiserStaffName() {
		return appraiserStaffName;
	}
	public void setAppraiserStaffName(String appraiserStaffName) {
		this.appraiserStaffName = appraiserStaffName;
	}
	public String getParentSequence() {
		return parentSequence;
	}
	public void setParentSequence(String parentSequence) {
		this.parentSequence = parentSequence;
	}
	public String getAppraiseReviewComments() {
		return appraiseReviewComments;
	}
	public void setAppraiseReviewComments(String appraiseReviewComments) {
		this.appraiseReviewComments = appraiseReviewComments;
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
	public int getAppriseeRejectCount() {
		return appriseeRejectCount;
	}
	public void setAppriseeRejectCount(int appriseeRejectCount) {
		this.appriseeRejectCount = appriseeRejectCount;
	}
}
