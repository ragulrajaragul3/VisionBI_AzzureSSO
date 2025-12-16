package com.vision.vb;

public class SurveyAssignmentVb extends CommonVb{
	private String surveryDefId;
	private String country;
	private String leBook;
	private String staffId;
	private String staffName;
	private String asignmentSeq;
	private String staffWeightage;
	private int assignmentStatusNt = 205;
	private int assignmentStatus = -1;
	private String completionDate;
	private int surveyAssignmentStatusNt = 1;
	private int surveyAssignmentStatus = -1;
	
	public String getSurveryDefId() {
		return surveryDefId;
	}
	public void setSurveryDefId(String surveryDefId) {
		this.surveryDefId = surveryDefId;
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
	public String getAsignmentSeq() {
		return asignmentSeq;
	}
	public void setAsignmentSeq(String asignmentSeq) {
		this.asignmentSeq = asignmentSeq;
	}
	public String getStaffWeightage() {
		return staffWeightage;
	}
	public void setStaffWeightage(String staffWeightage) {
		this.staffWeightage = staffWeightage;
	}
	public int getAssignmentStatusNt() {
		return assignmentStatusNt;
	}
	public void setAssignmentStatusNt(int assignmentStatusNt) {
		this.assignmentStatusNt = assignmentStatusNt;
	}
	public int getAssignmentStatus() {
		return assignmentStatus;
	}
	public void setAssignmentStatus(int assignmentStatus) {
		this.assignmentStatus = assignmentStatus;
	}
	public String getCompletionDate() {
		return completionDate;
	}
	public void setCompletionDate(String completionDate) {
		this.completionDate = completionDate;
	}
	public int getSurveyAssignmentStatusNt() {
		return surveyAssignmentStatusNt;
	}
	public void setSurveyAssignmentStatusNt(int surveyAssignmentStatusNt) {
		this.surveyAssignmentStatusNt = surveyAssignmentStatusNt;
	}
	public int getSurveyAssignmentStatus() {
		return surveyAssignmentStatus;
	}
	public void setSurveyAssignmentStatus(int surveyAssignmentStatus) {
		this.surveyAssignmentStatus = surveyAssignmentStatus;
	}
}
