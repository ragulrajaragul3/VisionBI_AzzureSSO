package com.vision.vb;

public class MergeTableVb extends CommonVb{
	private String	country = "";
	private String	leBook = "";
	private String	bsGl = "";
	private String	drCrMapping = "";
	private String	plGlStart = "";
	private String	plGlEnd = "";
	private int	accrualStatusNt =  0;
	private int	accrualStatus =  -1;
	private String	sequenceMt =  "";
	private int	mergeStatusNt =  0;
	private int	mergeStatus  =  -1;
	private String bsGlDescription = "";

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
	public String getBsGl() {
		return bsGl;
	}
	public void setBsGl(String bsGl) {
		this.bsGl = bsGl;
	}
	public String getDrCrMapping() {
		return drCrMapping;
	}
	public void setDrCrMapping(String drCrMapping) {
		this.drCrMapping = drCrMapping;
	}
	public String getPlGlStart() {
		return plGlStart;
	}
	public void setPlGlStart(String plGlStart) {
		this.plGlStart = plGlStart;
	}
	public String getPlGlEnd() {
		return plGlEnd;
	}
	public void setPlGlEnd(String plGlEnd) {
		this.plGlEnd = plGlEnd;
	}
	public int getAccrualStatusNt() {
		return accrualStatusNt;
	}
	public void setAccrualStatusNt(int accrualStatusNt) {
		this.accrualStatusNt = accrualStatusNt;
	}
	public int getAccrualStatus() {
		return accrualStatus;
	}
	public void setAccrualStatus(int accrualStatus) {
		this.accrualStatus = accrualStatus;
	}
	public String getSequenceMt() {
		return sequenceMt;
	}
	public void setSequenceMt(String sequenceMt) {
		this.sequenceMt = sequenceMt;
	}
	public int getMergeStatusNt() {
		return mergeStatusNt;
	}
	public void setMergeStatusNt(int mergeStatusNt) {
		this.mergeStatusNt = mergeStatusNt;
	}
	public int getMergeStatus() {
		return mergeStatus;
	}
	public void setMergeStatus(int mergeStatus) {
		this.mergeStatus = mergeStatus;
	}
	public String getBsGlDescription() {
		return bsGlDescription;
	}
	public void setBsGlDescription(String bsGlDescription) {
		this.bsGlDescription = bsGlDescription;
	}

}
