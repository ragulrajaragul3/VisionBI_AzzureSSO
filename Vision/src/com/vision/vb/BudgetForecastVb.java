package com.vision.vb;

import java.util.List;

public class BudgetForecastVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String visionId;
	private String sessionId;
	private String promptId;
	private String field1;
	private String field2;
	private String field3;
	private String field4;
	private String oucAttr;
	private String oucStatus;
	private String errorDesc;
	private String name;
	private String planOuc;
	private int planOucStatus = 0;
	private String planYear;
	private String planDataSource;
	private int tabId = 0;
	private int teplateId = 0;
	private String mrlLine;
	private String product;
	private String visionSbu = "NA";
	private String eop;
	private String avg;
	private String pnl;
	private String pool;
	private String tcount;
	private String tvolume;
	private String custRate;
	private String poolRate;
	private String spread;
	private String period;	
	private String eopFlag;
	private String avgFlag;
	private String pnlFlag;
	private String poolFlag;
	private String tcountFlag;
	private String tvolumeFlag;
	private String custRateFlag;
	private String poolRateFlag;
	private String spreadFlag;
	private String periodFlag;
	private int planningMaker = 0;
	private int planningVerifier = 0;
	private String planDateLastModified;
	private String accountOfficer;
	private String country;
	private String leBook;
	private String procStatus;
	

	
	private List<BudgetForecastVb> children;
	
	public String getVisionId() {
		return visionId;
	}
	public void setVisionId(String visionId) {
		this.visionId = visionId;
	}
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	public String getPromptId() {
		return promptId;
	}
	public void setPromptId(String promptId) {
		this.promptId = promptId;
	}
	public String getField1() {
		return field1;
	}
	public void setField1(String field1) {
		this.field1 = field1;
	}
	public String getField2() {
		return field2;
	}
	public void setField2(String lvDescription) {
		this.field2 = lvDescription;
	}
	public String getField3() {
		return field3;
	}
	public void setField3(String parentLv) {
		this.field3 = parentLv;
	}
	public String getField4() {
		return field4;
	}
	public void setField4(String parentLVDescription) {
		this.field4 = parentLVDescription;
	}
	public String getOucAttr() {
		return oucAttr;
	}
	public void setOucAttr(String oucAttr) {
		this.oucAttr = oucAttr;
	}
	public List<BudgetForecastVb> getChildren() {
		return children;
	}
	public void setChildren(List<BudgetForecastVb> children) {
		this.children = children;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getOucStatus() {
		return oucStatus;
	}
	public void setOucStatus(String oucStatus) {
		this.oucStatus = oucStatus;
	}
	public String getErrorDesc() {
		return errorDesc;
	}
	public void setErrorDesc(String errorDesc) {
		this.errorDesc = errorDesc;
	}
	public String getPlanYear() {
		return planYear;
	}
	public void setPlanYear(String planYear) {
		this.planYear = planYear;
	}
	public String getPlanDataSource() {
		return planDataSource;
	}
	public void setPlanDataSource(String planDataSource) {
		this.planDataSource = planDataSource;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getEop() {
		return eop;
	}
	public void setEop(String eop) {
		this.eop = eop;
	}
	public String getAvg() {
		return avg;
	}
	public void setAvg(String avg) {
		this.avg = avg;
	}
	public String getPnl() {
		return pnl;
	}
	public void setPnl(String pnl) {
		this.pnl = pnl;
	}
	public String getPool() {
		return pool;
	}
	public void setPool(String pool) {
		this.pool = pool;
	}
	public String getTcount() {
		return tcount;
	}
	public void setTcount(String tcount) {
		this.tcount = tcount;
	}
	public String getTvolume() {
		return tvolume;
	}
	public void setTvolume(String tvolume) {
		this.tvolume = tvolume;
	}
	public String getCustRate() {
		return custRate;
	}
	public void setCustRate(String custRate) {
		this.custRate = custRate;
	}
	public String getPoolRate() {
		return poolRate;
	}
	public void setPoolRate(String poolRate) {
		this.poolRate = poolRate;
	}
	public String getSpread() {
		return spread;
	}
	public void setSpread(String spread) {
		this.spread = spread;
	}
	public String getPeriod() {
		return period;
	}
	public void setPeriod(String period) {
		this.period = period;
	}
	public int getTabId() {
		return tabId;
	}
	public void setTabId(int tabId) {
		this.tabId = tabId;
	}
	public int getTeplateId() {
		return teplateId;
	}
	public void setTeplateId(int teplateId) {
		this.teplateId = teplateId;
	}
	public String getPlanOuc() {
		return planOuc;
	}
	public void setPlanOuc(String planOuc) {
		this.planOuc = planOuc;
	}
	public String getEopFlag() {
		return eopFlag;
	}
	public void setEopFlag(String eopFlag) {
		this.eopFlag = eopFlag;
	}
	public String getAvgFlag() {
		return avgFlag;
	}
	public void setAvgFlag(String avgFlag) {
		this.avgFlag = avgFlag;
	}
	public String getPnlFlag() {
		return pnlFlag;
	}
	public void setPnlFlag(String pnlFlag) {
		this.pnlFlag = pnlFlag;
	}
	public String getPoolFlag() {
		return poolFlag;
	}
	public void setPoolFlag(String poolFlag) {
		this.poolFlag = poolFlag;
	}
	public String getTcountFlag() {
		return tcountFlag;
	}
	public void setTcountFlag(String tcountFlag) {
		this.tcountFlag = tcountFlag;
	}
	public String getTvolumeFlag() {
		return tvolumeFlag;
	}
	public void setTvolumeFlag(String tvolumeFlag) {
		this.tvolumeFlag = tvolumeFlag;
	}
	public String getCustRateFlag() {
		return custRateFlag;
	}
	public void setCustRateFlag(String custRateFlag) {
		this.custRateFlag = custRateFlag;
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
	public String getPeriodFlag() {
		return periodFlag;
	}
	public void setPeriodFlag(String periodFlag) {
		this.periodFlag = periodFlag;
	}
	public int getPlanOucStatus() {
		return planOucStatus;
	}
	public void setPlanOucStatus(int planOucStatus) {
		this.planOucStatus = planOucStatus;
	}
	public int getPlanningMaker() {
		return planningMaker;
	}
	public void setPlanningMaker(int planningMaker) {
		this.planningMaker = planningMaker;
	}
	public int getPlanningVerifier() {
		return planningVerifier;
	}
	public void setPlanningVerifier(int planningVerifier) {
		this.planningVerifier = planningVerifier;
	}
	public String getPlanDateLastModified() {
		return planDateLastModified;
	}
	public void setPlanDateLastModified(String planDateLastModified) {
		this.planDateLastModified = planDateLastModified;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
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
	public String getProcStatus() {
		return procStatus;
	}
	public void setProcStatus(String procStatus) {
		this.procStatus = procStatus;
	}
}
