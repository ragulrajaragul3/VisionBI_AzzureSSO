package com.vision.vb;

public class ContractOdsVb extends CommonVb{
	private String	contractSequenceNumber = "";
	private String	odSequenceNumber = "";
	private String	odStatus = "";
	private String	supercedeFlag = "";
	private String	sanctionLimit =  "";
	private String	limitSancDate = "";
	private String	limitExpDate = "";
	
	public String getContractSequenceNumber() {
		return contractSequenceNumber;
	}
	public void setContractSequenceNumber(String contractSequenceNumber) {
		this.contractSequenceNumber = contractSequenceNumber;
	}
	public String getOdSequenceNumber() {
		return odSequenceNumber;
	}
	public void setOdSequenceNumber(String odSequenceNumber) {
		this.odSequenceNumber = odSequenceNumber;
	}
	public String getOdStatus() {
		return odStatus;
	}
	public void setOdStatus(String odStatus) {
		this.odStatus = odStatus;
	}
	public String getSupercedeFlag() {
		return supercedeFlag;
	}
	public void setSupercedeFlag(String supercedeFlag) {
		this.supercedeFlag = supercedeFlag;
	}
	public String getSanctionLimit() {
		return sanctionLimit;
	}
	public void setSanctionLimit(String sanctionLimit) {
		this.sanctionLimit = sanctionLimit;
	}
	public String getLimitSancDate() {
		return limitSancDate;
	}
	public void setLimitSancDate(String limitSancDate) {
		this.limitSancDate = limitSancDate;
	}
	public String getLimitExpDate() {
		return limitExpDate;
	}
	public void setLimitExpDate(String limitExpDate) {
		this.limitExpDate = limitExpDate;
	}
}
