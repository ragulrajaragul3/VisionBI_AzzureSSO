package com.vision.vb;

public class SurveyDefinitionsVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String country = "";
	private String leBook = "";
	private String questionId = "";
	private String questionIdDesc = "";
	private int sqdStatusNt = 0;
	private int sqdStatus = -1;
	private String	type = "-1";
	private String	templateId = "";
	private String templateDesc = "";
	private int categoryNt = 211;
	private int category = -1;
	
	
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
	public String getQuestionIdDesc() {
		return questionIdDesc;
	}
	public void setQuestionIdDesc(String questionIdDesc) {
		this.questionIdDesc = questionIdDesc;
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
	public String getTemplateDesc() {
		return templateDesc;
	}
	public void setTemplateDesc(String templateDesc) {
		this.templateDesc = templateDesc;
	}
	public int getSqdStatusNt() {
		return sqdStatusNt;
	}
	public void setSqdStatusNt(int sqdStatusNt) {
		this.sqdStatusNt = sqdStatusNt;
	}
	public int getSqdStatus() {
		return sqdStatus;
	}
	public void setSqdStatus(int sqdStatus) {
		this.sqdStatus = sqdStatus;
	}
	
	
}
