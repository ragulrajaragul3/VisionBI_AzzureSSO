package com.vision.vb;

public class DataAcquTimeslotsVb  extends CommonVb{
	
	private int	categorytypeat  =  1074;
	private String	categorytype   = "";
	private int	frequencyprocessat  =  1077;
	private String	frequencyprocess   = "";
	private String	adfstarttime = "";
	private String	adfendtime = "";
	private String	nonadfstarttime = "";
	private String	nonadfendtime = "";
	private int	acqutimeslotstatusnt = 0;
	private int	acqutimeslotstatus = -1;
	
	private String	adfnextday= "N";
	private String	nonadfnextday= "N";

	private String adfStartDay="";
	private String adfEndDay="";
//	private String uploadStartDay="";
//	private String uploadEndDay="";
	
	private String timeSlotL1="";
	private String timeSlotL2="";
	private String timeSlotL3="";
	private String timeslotDay1="";
	private String timeslotDay2="";
	private String timeslotDay3="";
	private String autoAuthorizationTime="";
	private String autoAuthorizationDay="";
	
	private String acquisitionProcessType = "";
	private int acquisitionProcessTypeAT = 1079;

	
	public String getAdfnextday() {
		return adfnextday;
	}
	public void setAdfnextday(String adfnextday) {
		this.adfnextday = adfnextday;
	}
	public String getNonadfnextday() {
		return nonadfnextday;
	}
	public void setNonadfnextday(String nonadfnextday) {
		this.nonadfnextday = nonadfnextday;
	}
	public int getCategorytypeat() {
		return categorytypeat;
	}
	public void setCategorytypeat(int categorytypeat) {
		this.categorytypeat = categorytypeat;
	}
	public String getCategorytype() {
		return categorytype;
	}
	public void setCategorytype(String categorytype) {
		this.categorytype = categorytype;
	}
	public int getFrequencyprocessat() {
		return frequencyprocessat;
	}
	public void setFrequencyprocessat(int frequencyprocessat) {
		this.frequencyprocessat = frequencyprocessat;
	}
	public String getFrequencyprocess() {
		return frequencyprocess;
	}
	public void setFrequencyprocess(String frequencyprocess) {
		this.frequencyprocess = frequencyprocess;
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
	public String getNonadfstarttime() {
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
	}
	public int getAcqutimeslotstatusnt() {
		return acqutimeslotstatusnt;
	}
	public void setAcqutimeslotstatusnt(int acqutimeslotstatusnt) {
		this.acqutimeslotstatusnt = acqutimeslotstatusnt;
	}
	public int getAcqutimeslotstatus() {
		return acqutimeslotstatus;
	}
	public void setAcqutimeslotstatus(int acqutimeslotstatus) {
		this.acqutimeslotstatus = acqutimeslotstatus;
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
	/*public String getUploadStartDay() {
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
	}*/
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
	
}