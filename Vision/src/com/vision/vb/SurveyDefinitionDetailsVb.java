package com.vision.vb;

public class SurveyDefinitionDetailsVb extends CommonVb{
	private String surveryDefId;
	private String country;
	private String leBook;
	private String questionId;
	private String questionDesc;
	private String detSeq;
	private String weightage;
	private int surveryDefDetStatusNt=1;
	private int surveryDefDetStatus = -1;
	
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
	public String getQuestionId() {
		return questionId;
	}
	public void setQuestionId(String questionId) {
		this.questionId = questionId;
	}
	public String getQuestionDesc() {
		return questionDesc;
	}
	public void setQuestionDesc(String questionDesc) {
		this.questionDesc = questionDesc;
	}
	public String getDetSeq() {
		return detSeq;
	}
	public void setDetSeq(String detSeq) {
		this.detSeq = detSeq;
	}
	public String getWeightage() {
		return weightage;
	}
	public void setWeightage(String weightage) {
		this.weightage = weightage;
	}
	public int getSurveryDefDetStatusNt() {
		return surveryDefDetStatusNt;
	}
	public void setSurveryDefDetStatusNt(int surveryDefDetStatusNt) {
		this.surveryDefDetStatusNt = surveryDefDetStatusNt;
	}
	public int getSurveryDefDetStatus() {
		return surveryDefDetStatus;
	}
	public void setSurveryDefDetStatus(int surveryDefDetStatus) {
		this.surveryDefDetStatus = surveryDefDetStatus;
	}
}
