package com.vision.vb;

public class KriDefinitionsDetVb extends CommonVb{
	public String id = "";
	public String recordDate = "";
	public String amount = "";
	public String variableId = "-1";
	public String kriId = "";
	public String disable = "0";
	public String benchMark = "";
	public int kridetailStatusNt = 1;
	public int kridetailStatus = -1;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getRecordDate() {
		return recordDate;
	}
	public void setRecordDate(String recordDate) {
		this.recordDate = recordDate;
	}
	public String getAmount() {
		return amount;
	}
	public void setAmount(String amount) {
		this.amount = amount;
	}
	public String getVariableId() {
		return variableId;
	}
	public void setVariableId(String variableId) {
		this.variableId = variableId;
	}
	public String getKriId() {
		return kriId;
	}
	public void setKriId(String kriId) {
		this.kriId = kriId;
	}
	public String getDisable() {
		return disable;
	}
	public void setDisable(String disable) {
		this.disable = disable;
	}
	public String getBenchMark() {
		return benchMark;
	}
	public void setBenchMark(String benchMark) {
		this.benchMark = benchMark;
	}
	public int getKridetailStatusNt() {
		return kridetailStatusNt;
	}
	public void setKridetailStatusNt(int kridetailStatusNt) {
		this.kridetailStatusNt = kridetailStatusNt;
	}
	public int getKridetailStatus() {
		return kridetailStatus;
	}
	public void setKridetailStatus(int kridetailStatus) {
		this.kridetailStatus = kridetailStatus;
	}
}
