package com.vision.vb;

public class BankGradesVb extends CommonVb{
	private String	gradeCode = "";
	private String	gradeDescription = "";
	private String	gradeSequence = "";
	private int	gradeStatusNt = 0;
	private int	gradeStatus = -1;
	
	public String getGradeCode() {
		return gradeCode;
	}
	public void setGradeCode(String gradeCode) {
		this.gradeCode = gradeCode;
	}
	public String getGradeDescription() {
		return gradeDescription;
	}
	public void setGradeDescription(String gradeDescription) {
		this.gradeDescription = gradeDescription;
	}
	public String getGradeSequence() {
		return gradeSequence;
	}
	public void setGradeSequence(String gradeSequence) {
		this.gradeSequence = gradeSequence;
	}
	public int getGradeStatusNt() {
		return gradeStatusNt;
	}
	public void setGradeStatusNt(int gradeStatusNt) {
		this.gradeStatusNt = gradeStatusNt;
	}
	public int getGradeStatus() {
		return gradeStatus;
	}
	public void setGradeStatus(int gradeStatus) {
		this.gradeStatus = gradeStatus;
	}
}
