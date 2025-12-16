package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class PlanningTabsVb extends CommonVb{
	
	private static final long serialVersionUID = 1410935578921368062L;
	private String year = "";
	private int dataSourceAt = 0;
	private String dataSource = "";
	private String tabSequence = "";
	private String caption = "";
	private int templateNt = 0;
	private int template = -1;
	private int planningBalTypeNt = 0;
	private String planningBalType = "";
	private String interestRateFlag = "";
	private String poolRateFlag = "";
	private String spreadFlag = "";
	private String oucType = "";
	private int ptStatusNt = 0;
	private int ptStatus = -1;
	private String sessionId = "";
	private List<NumSubTabVb> balTypesAC = new ArrayList<NumSubTabVb>(0);
	private List<NumSubTabVb> oucTypesAC = new ArrayList<NumSubTabVb>(0);
	private List<PlanningLinesVb> mrlLinesAC = new ArrayList<PlanningLinesVb>(0);
	private boolean balTypeSelected = false;
	private boolean oucTypeSelected = false;
	private boolean mrlLineSelected = false;
	private boolean levelChange = false;
	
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
	public String getTabSequence() {
		return tabSequence;
	}
	public void setTabSequence(String tabSequence) {
		this.tabSequence = tabSequence;
	}
	public String getCaption() {
		return caption;
	}	
	public void setCaption(String caption) {
		this.caption = caption;
	}
	public int getTemplateNt() {
		return templateNt;
	}
	public void setTemplateNt(int templateNt) {
		this.templateNt = templateNt;
	}
	public int getTemplate() {
		return template;
	}
	public void setTemplate(int template) {
		this.template = template;
	}
	public int getPlanningBalTypeNt() {
		return planningBalTypeNt;
	}
	public void setPlanningBalTypeNt(int planningBalTypeNt) {
		this.planningBalTypeNt = planningBalTypeNt;
	}
	public String getPlanningBalType() {
		return planningBalType;
	}
	public void setPlanningBalType(String planningBalType) {
		this.planningBalType = planningBalType;
	}
	public String getInterestRateFlag() {
		return interestRateFlag;
	}
	public void setInterestRateFlag(String interestRateFlag) {
		this.interestRateFlag = interestRateFlag;
	}
	public String getPoolRateFlag() {
		return poolRateFlag;
	}
	public void setPoolRateFlag(String poolRateFlag) {
		this.poolRateFlag = poolRateFlag;
	}
	public String getSpreadFlag() {
		return spreadFlag;
	}
	public void setSpreadFlag(String spreadFlag) {
		this.spreadFlag = spreadFlag;
	}
	public String getOucType() {
		return oucType;
	}
	public void setOucType(String oucType) {
		this.oucType = oucType;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public List<NumSubTabVb> getBalTypesAC() {
		return balTypesAC;
	}
	public void setBalTypesAC(List<NumSubTabVb> balTypesAC) {
		this.balTypesAC = balTypesAC;
	}
	public List<NumSubTabVb> getOucTypesAC() {
		return oucTypesAC;
	}
	public void setOucTypesAC(List<NumSubTabVb> oucTypesAC) {
		this.oucTypesAC = oucTypesAC;
	}
	public List<PlanningLinesVb> getMrlLinesAC() {
		return mrlLinesAC;
	}
	public void setMrlLinesAC(List<PlanningLinesVb> mrlLinesAC) {
		this.mrlLinesAC = mrlLinesAC;
	}
	public boolean isBalTypeSelected() {
		return balTypeSelected;
	}
	public void setBalTypeSelected(boolean balTypeSelected) {
		this.balTypeSelected = balTypeSelected;
	}
	public boolean isOucTypeSelected() {
		return oucTypeSelected;
	}
	public void setOucTypeSelected(boolean oucTypeSelected) {
		this.oucTypeSelected = oucTypeSelected;
	}
	public boolean isMrlLineSelected() {
		return mrlLineSelected;
	}
	public void setMrlLineSelected(boolean mrlLineSelected) {
		this.mrlLineSelected = mrlLineSelected;
	}
	public int getPtStatusNt() {
		return ptStatusNt;
	}
	public void setPtStatusNt(int ptStatusNt) {
		this.ptStatusNt = ptStatusNt;
	}
	public int getPtStatus() {
		return ptStatus;
	}
	public void setPtStatus(int ptStatus) {
		this.ptStatus = ptStatus;
	}
	public boolean isLevelChange() {
		return levelChange;
	}
	public void setLevelChange(boolean levelChange) {
		this.levelChange = levelChange;
	}
}
