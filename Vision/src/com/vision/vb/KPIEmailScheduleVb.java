package com.vision.vb;

public class KPIEmailScheduleVb extends CommonVb{
	private String	country;
	private String	leBook;
	private String	kpiProcessDefId;
	private String	kpiVersionId;
	private String	scheduleDate;
	private String	staffId;
	private String	staffMailId;
	private String	staffName;
	private String	appraiserStaffId;
	private String	appraiserStaffMailId;
	private String	appraiserStaffName;
	private String	emailStatus;
	private int processStatus = -1;
	private String emailSubject = "";//EMAIL_SUBJECT
	private String emailBody = "";//EMAIL_BODY
	private String	assesmentStartDate;
	private String	assesmentEndDate;
	private String systemMailId;
	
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
	public String getScheduleDate() {
		return scheduleDate;
	}
	public void setScheduleDate(String scheduleDate) {
		this.scheduleDate = scheduleDate;
	}
	public String getStaffId() {
		return staffId;
	}
	public void setStaffId(String staffId) {
		this.staffId = staffId;
	}
	public String getStaffMailId() {
		return staffMailId;
	}
	public void setStaffMailId(String staffMailId) {
		this.staffMailId = staffMailId;
	}
	public String getStaffName() {
		return staffName;
	}
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}
	public String getAppraiserStaffId() {
		return appraiserStaffId;
	}
	public void setAppraiserStaffId(String appraiserStaffId) {
		this.appraiserStaffId = appraiserStaffId;
	}
	public String getAppraiserStaffMailId() {
		return appraiserStaffMailId;
	}
	public void setAppraiserStaffMailId(String appraiserStaffMailId) {
		this.appraiserStaffMailId = appraiserStaffMailId;
	}
	public String getAppraiserStaffName() {
		return appraiserStaffName;
	}
	public void setAppraiserStaffName(String appraiserStaffName) {
		this.appraiserStaffName = appraiserStaffName;
	}
	public String getEmailStatus() {
		return emailStatus;
	}
	public void setEmailStatus(String emailStatus) {
		this.emailStatus = emailStatus;
	}
	public int getProcessStatus() {
		return processStatus;
	}
	public void setProcessStatus(int processStatus) {
		this.processStatus = processStatus;
	}
	public String getEmailSubject() {
		return emailSubject;
	}
	public void setEmailSubject(String emailSubject) {
		this.emailSubject = emailSubject;
	}
	public String getEmailBody() {
		return emailBody;
	}
	public void setEmailBody(String emailBody) {
		this.emailBody = emailBody;
	}
	public String getAssesmentStartDate() {
		return assesmentStartDate;
	}
	public void setAssesmentStartDate(String assesmentStartDate) {
		this.assesmentStartDate = assesmentStartDate;
	}
	public String getAssesmentEndDate() {
		return assesmentEndDate;
	}
	public void setAssesmentEndDate(String assesmentEndDate) {
		this.assesmentEndDate = assesmentEndDate;
	}
	public String getSystemMailId() {
		return systemMailId;
	}
	public void setSystemMailId(String systemMailId) {
		this.systemMailId = systemMailId;
	}
	
}
