package com.vision.vb;

public class JobCodesVb extends CommonVb{

	private static final long serialVersionUID = 2963073331850637860L;
	private String jobCode = "";
	private String jobCodeDescription = "";
	private int jobGroupNt = 38;
	private int jobGroup = -1;
	private int jobCodeStatusNt = 0;
	private int jobCodeStatus = -1;
	public String getJobCode() {
		return jobCode;
	}
	public void setJobCode(String jobCode) {
		this.jobCode = jobCode;
	}
	public String getJobCodeDescription() {
		return jobCodeDescription;
	}
	public void setJobCodeDescription(String jobCodeDescription) {
		this.jobCodeDescription = jobCodeDescription;
	}
	public int getJobGroupNt() {
		return jobGroupNt;
	}
	public void setJobGroupNt(int jobGroupNt) {
		this.jobGroupNt = jobGroupNt;
	}
	public int getJobGroup() {
		return jobGroup;
	}
	public void setJobGroup(int jobGroup) {
		this.jobGroup = jobGroup;
	}
	public int getJobCodeStatusNt() {
		return jobCodeStatusNt;
	}
	public void setJobCodeStatusNt(int jobCodeStatusNt) {
		this.jobCodeStatusNt = jobCodeStatusNt;
	}
	public int getJobCodeStatus() {
		return jobCodeStatus;
	}
	public void setJobCodeStatus(int jobCodeStatus) {
		this.jobCodeStatus = jobCodeStatus;
	}
}
