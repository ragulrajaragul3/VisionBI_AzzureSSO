package com.vision.vb;

public class DataAcquisitionsAlertControlVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	
	private String country="";
	private String leBook="";
	private int processFrequencyat=1077;
	private String processFrequency="";
	private String acquisitionProcessType = "";
	private int acquisitionProcessTypeAT = 1079;
	private int acquControlstatusnt=1;
	private int acquControlstatus=-1;
	private String timeSlotL1="";
	private String timeSlotL2="";
	private String timeSlotL3="";
	private String timeslotDay1="";
	private String timeslotDay2="";
	private String timeslotDay3="";
	private String alertMobNoL1="";
	private String alertMobNoL2="";
	private String alertMobNoL3="";
	private String alertEmailIDL1="";
	private String alertEmailIDL2="";
	private String alertEmailIDL3="";
	private String hiddenEmailId1="";
	private String hiddenEmailId2="";
	private String hiddenEmailId3="";
	private String autoAuthorizationTime="";
	private String autoAuthorizationDay="";
	private String emailIdCompletion="";
	private String emailIdFailed="";
	private String adfStartDay="";
	private String adfEndDay="";
	private String uploadStartDay="";
	private String uploadEndDay="";
	private String	adfstarttime = "";
	private String	adfendtime = "";
	/*private String	nonadfstarttime = "";
	private String	nonadfendtime = "";*/
	private String	cbEmailIds = "";
	private String	majorBuild = "";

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
	public int getProcessFrequencyat() {
		return processFrequencyat;
	}
	public void setProcessFrequencyat(int processFrequencyat) {
		this.processFrequencyat = processFrequencyat;
	}
	public String getProcessFrequency() {
		return processFrequency;
	}
	public void setProcessFrequency(String processFrequency) {
		this.processFrequency = processFrequency;
	}
	public int getAcquControlstatusnt() {
		return acquControlstatusnt;
	}
	public void setAcquControlstatusnt(int acquControlstatusnt) {
		this.acquControlstatusnt = acquControlstatusnt;
	}
	public int getAcquControlstatus() {
		return acquControlstatus;
	}
	public void setAcquControlstatus(int acquControlstatus) {
		this.acquControlstatus = acquControlstatus;
	}
	public String getTimeSlotL1() {
		return timeSlotL1;
	}
	public void setTimeSlotL1(String timeSlotL1) {
		this.timeSlotL1 = timeSlotL1;
	}
	public String getTimeSlotL2() {
		return timeSlotL2;
	}
	public void setTimeSlotL2(String timeSlotL2) {
		this.timeSlotL2 = timeSlotL2;
	}
	public String getTimeSlotL3() {
		return timeSlotL3;
	}
	public void setTimeSlotL3(String timeSlotL3) {
		this.timeSlotL3 = timeSlotL3;
	}
	public String getTimeslotDay1() {
		return timeslotDay1;
	}
	public void setTimeslotDay1(String timeslotDay1) {
		this.timeslotDay1 = timeslotDay1;
	}
	public String getTimeslotDay2() {
		return timeslotDay2;
	}
	public void setTimeslotDay2(String timeslotDay2) {
		this.timeslotDay2 = timeslotDay2;
	}
	public String getTimeslotDay3() {
		return timeslotDay3;
	}
	public void setTimeslotDay3(String timeslotDay3) {
		this.timeslotDay3 = timeslotDay3;
	}
	public String getAlertMobNoL1() {
		return alertMobNoL1;
	}
	public void setAlertMobNoL1(String alertMobNoL1) {
		this.alertMobNoL1 = alertMobNoL1;
	}
	public String getAlertMobNoL2() {
		return alertMobNoL2;
	}
	public void setAlertMobNoL2(String alertMobNoL2) {
		this.alertMobNoL2 = alertMobNoL2;
	}
	public String getAlertMobNoL3() {
		return alertMobNoL3;
	}
	public void setAlertMobNoL3(String alertMobNoL3) {
		this.alertMobNoL3 = alertMobNoL3;
	}
	public String getAlertEmailIDL1() {
		return alertEmailIDL1;
	}
	public void setAlertEmailIDL1(String alertEmailIDL1) {
		this.alertEmailIDL1 = alertEmailIDL1;
	}
	public String getAlertEmailIDL2() {
		return alertEmailIDL2;
	}
	public void setAlertEmailIDL2(String alertEmailIDL2) {
		this.alertEmailIDL2 = alertEmailIDL2;
	}
	public String getAlertEmailIDL3() {
		return alertEmailIDL3;
	}
	public void setAlertEmailIDL3(String alertEmailIDL3) {
		this.alertEmailIDL3 = alertEmailIDL3;
	}
	public String getHiddenEmailId1() {
		return hiddenEmailId1;
	}
	public void setHiddenEmailId1(String hiddenEmailId1) {
		this.hiddenEmailId1 = hiddenEmailId1;
	}
	public String getHiddenEmailId2() {
		return hiddenEmailId2;
	}
	public void setHiddenEmailId2(String hiddenEmailId2) {
		this.hiddenEmailId2 = hiddenEmailId2;
	}
	public String getHiddenEmailId3() {
		return hiddenEmailId3;
	}
	public void setHiddenEmailId3(String hiddenEmailId3) {
		this.hiddenEmailId3 = hiddenEmailId3;
	}
	public String getAutoAuthorizationTime() {
		return autoAuthorizationTime;
	}
	public void setAutoAuthorizationTime(String autoAuthorizationTime) {
		this.autoAuthorizationTime = autoAuthorizationTime;
	}
	public String getAutoAuthorizationDay() {
		return autoAuthorizationDay;
	}
	public void setAutoAuthorizationDay(String autoAuthorizationDay) {
		this.autoAuthorizationDay = autoAuthorizationDay;
	}
	public String getEmailIdCompletion() {
		return emailIdCompletion;
	}
	public void setEmailIdCompletion(String emailIdCompletion) {
		this.emailIdCompletion = emailIdCompletion;
	}
	public String getEmailIdFailed() {
		return emailIdFailed;
	}
	public void setEmailIdFailed(String emailIdFailed) {
		this.emailIdFailed = emailIdFailed;
	}
	public String getAdfStartDay() {
		return adfStartDay;
	}
	public void setAdfStartDay(String adfStartDay) {
		this.adfStartDay = adfStartDay;
	}
	public String getAdfEndDay() {
		return adfEndDay;
	}
	public void setAdfEndDay(String adfEndDay) {
		this.adfEndDay = adfEndDay;
	}
	public String getUploadStartDay() {
		return uploadStartDay;
	}
	public void setUploadStartDay(String uploadStartDay) {
		this.uploadStartDay = uploadStartDay;
	}
	public String getUploadEndDay() {
		return uploadEndDay;
	}
	public void setUploadEndDay(String uploadEndDay) {
		this.uploadEndDay = uploadEndDay;
	}
	public String getAdfstarttime() {
		return adfstarttime;
	}
	public void setAdfstarttime(String adfstarttime) {
		this.adfstarttime = adfstarttime;
	}
	public String getAdfendtime() {
		return adfendtime;
	}
	public void setAdfendtime(String adfendtime) {
		this.adfendtime = adfendtime;
	}
	/*public String getNonadfstarttime() {
		return nonadfstarttime;
	}
	public void setNonadfstarttime(String nonadfstarttime) {
		this.nonadfstarttime = nonadfstarttime;
	}
	public String getNonadfendtime() {
		return nonadfendtime;
	}
	public void setNonadfendtime(String nonadfendtime) {
		this.nonadfendtime = nonadfendtime;
	}*/
	public String getCbEmailIds() {
		return cbEmailIds;
	}
	public void setCbEmailIds(String cbEmailIds) {
		this.cbEmailIds = cbEmailIds;
	}
	public String getMajorBuild() {
		return majorBuild;
	}
	public void setMajorBuild(String majorBuild) {
		this.majorBuild = majorBuild;
	}
	public String getAcquisitionProcessType() {
		return acquisitionProcessType;
	}
	public void setAcquisitionProcessType(String acquisitionProcessType) {
		this.acquisitionProcessType = acquisitionProcessType;
	}
	public int getAcquisitionProcessTypeAT() {
		return acquisitionProcessTypeAT;
	}
	public void setAcquisitionProcessTypeAT(int acquisitionProcessTypeAT) {
		this.acquisitionProcessTypeAT = acquisitionProcessTypeAT;
	}
		
}
