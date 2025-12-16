package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class VisionPlanningConfigurationVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String year = "";
	private int dataSourceAt = 0;
	private String dataSource = "";
	private String startYear = "-1";
	private String startMonth = "-1";
	private String endYear = "-1";
	private String endMonth = "-1";
	private int vpStatusNt = 0;
	private int vpStatus = -1;
	private String sessionId = "";
    private String proStatus ="";
    private String proFatelErrorDesc ="";
    private boolean reviewEnable = true;
    private String errorDescription = "";
    private String visionId = "";
    
    private String currentOps = "";
	
	private List<PlanningTabsVb> planningTabsList = new ArrayList<PlanningTabsVb>(0);
	private List<PlanningLinesVb> planningLinesList = new ArrayList<PlanningLinesVb>(0);
	private List<PlanningOucVb> planningOucList = new ArrayList<PlanningOucVb>(0);
	private int countOfUnauthorizedOuc =0;
	private int countOfUnauthorizedLine =0;
	private int countOfUnauthorizedTabs =0;
	
	public boolean compare(VisionPlanningConfigurationVb pObject){
		if(!this.year.equals(pObject.year)
				|| ! this.dataSource.trim().equals(pObject.dataSource)
				|| ! this.startMonth.trim().equals(pObject.startMonth)
				|| ! this.endMonth.trim().equals(pObject.endMonth)
				|| ! this.startYear.trim().equals(pObject.startYear)
				|| ! this.endYear.trim().equals(pObject.endYear)
				||   this.vpStatus!=pObject.vpStatus
				){
			return false;
		}

		return true;
	}	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getDataSourceAt() {
		return dataSourceAt;
	}
	public void setDataSourceAt(int dataSourceAt) {
		this.dataSourceAt = dataSourceAt;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
	}
	public String getStartYear() {
		return startYear;
	}
	public void setStartYear(String startYear) {
		this.startYear = startYear;
	}
	public String getStartMonth() {
		return startMonth;
	}
	public void setStartMonth(String startMonth) {
		this.startMonth = startMonth;
	}
	public String getEndYear() {
		return endYear;
	}
	public void setEndYear(String endYear) {
		this.endYear = endYear;
	}
	public String getEndMonth() {
		return endMonth;
	}
	public void setEndMonth(String endMonth) {
		this.endMonth = endMonth;
	}
	public int getVpStatusNt() {
		return vpStatusNt;
	}
	public void setVpStatusNt(int vpStatusNt) {
		this.vpStatusNt = vpStatusNt;
	}
	public int getVpStatus() {
		return vpStatus;
	}
	public void setVpStatus(int vpStatus) {
		this.vpStatus = vpStatus;
	}
	public List<PlanningTabsVb> getPlanningTabsList() {
		return planningTabsList;
	}
	public void setPlanningTabsList(
			List<PlanningTabsVb> planningTabsList) {
		this.planningTabsList = planningTabsList;
	}
	public List<PlanningLinesVb> getPlanningLinesList() {
		return planningLinesList;
	}
	public void setPlanningLinesList(
			List<PlanningLinesVb> planningLinesList) {
		this.planningLinesList = planningLinesList;
	}
	public List<PlanningOucVb> getPlanningOucList() {
		return planningOucList;
	}
	public void setPlanningOucList(
			List<PlanningOucVb> planningOucList) {
		this.planningOucList = planningOucList;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public String getProStatus() {
		return proStatus;
	}
	public void setProStatus(String proStatus) {
		this.proStatus = proStatus;
	}
	public String getProFatelErrorDesc() {
		return proFatelErrorDesc;
	}
	public void setProFatelErrorDesc(String proFatelErrorDesc) {
		this.proFatelErrorDesc = proFatelErrorDesc;
	}
	public boolean isReviewEnable() {
		return reviewEnable;
	}
	public void setReviewEnable(boolean reviewEnable) {
		this.reviewEnable = reviewEnable;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public int getCountOfUnauthorizedOuc() {
		return countOfUnauthorizedOuc;
	}
	public void setCountOfUnauthorizedOuc(int countOfUnauthorizedOuc) {
		this.countOfUnauthorizedOuc = countOfUnauthorizedOuc;
	}
	public int getCountOfUnauthorizedLine() {
		return countOfUnauthorizedLine;
	}
	public void setCountOfUnauthorizedLine(int countOfUnauthorizedLine) {
		this.countOfUnauthorizedLine = countOfUnauthorizedLine;
	}
	public int getCountOfUnauthorizedTabs() {
		return countOfUnauthorizedTabs;
	}
	public void setCountOfUnauthorizedTabs(int countOfUnauthorizedTabs) {
		this.countOfUnauthorizedTabs = countOfUnauthorizedTabs;
	}
	public String getCurrentOps() {
		return currentOps;
	}
	public void setCurrentOps(String currentOps) {
		this.currentOps = currentOps;
	}
	public String getVisionId() {
		return visionId;
	}
	public void setVisionId(String visionId) {
		this.visionId = visionId;
	}
}