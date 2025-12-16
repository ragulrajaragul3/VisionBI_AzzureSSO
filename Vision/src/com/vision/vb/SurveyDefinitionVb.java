package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class SurveyDefinitionVb extends CommonVb{
	
	private static final long serialVersionUID = 1L;
	private String surveryDefId = "";
	private String country= "";
	private String leBook= "";
	private String title= "";
	private String description= "";
	private String assessmentStart ="";
	private String assessmentEnd = "";		
	private String visionOuc= "";
	private String visionOucDesc= "";		
	private int sdStatusNt = 208;
	private int sdStatus = -1;		
	private int surveryDefStatusNt = 1;
	private int surveryDefStatus = -1;
	private List<SurveyDefinitionDetailsVb> surveryDefDetails = new ArrayList<SurveyDefinitionDetailsVb>(0);
	private List<SurveyAssignmentVb> surveryAsignmentDetails = new ArrayList<SurveyAssignmentVb>(0);
	private String maxSequence ="0";
	
	public String getMaxSequence() {
		return maxSequence;
	}
	public void setMaxSequence(String maxSequence) {
		this.maxSequence = maxSequence;
	}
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
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getAssessmentStart() {
		return assessmentStart;
	}
	public void setAssessmentStart(String assessmentStart) {
		this.assessmentStart = assessmentStart;
	}
	public String getAssessmentEnd() {
		return assessmentEnd;
	}
	public void setAssessmentEnd(String assessmentEnd) {
		this.assessmentEnd = assessmentEnd;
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
	public int getSdStatusNt() {
		return sdStatusNt;
	}
	public void setSdStatusNt(int sdStatusNt) {
		this.sdStatusNt = sdStatusNt;
	}
	public int getSdStatus() {
		return sdStatus;
	}
	public void setSdStatus(int sdStatus) {
		this.sdStatus = sdStatus;
	}
	public int getSurveryDefStatusNt() {
		return surveryDefStatusNt;
	}
	public void setSurveryDefStatusNt(int surveryDefStatusNt) {
		this.surveryDefStatusNt = surveryDefStatusNt;
	}
	public int getSurveryDefStatus() {
		return surveryDefStatus;
	}
	public void setSurveryDefStatus(int surveryDefStatus) {
		this.surveryDefStatus = surveryDefStatus;
	}
	public List<SurveyDefinitionDetailsVb> getSurveryDefDetails() {
		return surveryDefDetails;
	}
	public void setSurveryDefDetails(
			List<SurveyDefinitionDetailsVb> surveryDefDetails) {
		this.surveryDefDetails = surveryDefDetails;
	}
	public List<SurveyAssignmentVb> getSurveryAsignmentDetails() {
		return surveryAsignmentDetails;
	}
	public void setSurveryAsignmentDetails(
			List<SurveyAssignmentVb> surveryAsignmentDetails) {
		this.surveryAsignmentDetails = surveryAsignmentDetails;
	}
}
