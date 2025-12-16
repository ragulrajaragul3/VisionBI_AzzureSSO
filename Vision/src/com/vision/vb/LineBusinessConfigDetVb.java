package com.vision.vb;

import java.util.ArrayList;

public class LineBusinessConfigDetVb extends CommonVb{
	private String country = "";
	private String leBook = "";
	private String incomeLineId = "";
	private String feesId = "";
	private String feesIdDesc = "";
	private String feesFlatAmount = "";
	private String feesTax = "";
	private String feesCalculationBasis = "";
	private String feesCalculationTyp = "";
	private String feesUnitCharge = "";
	private int lineBusinessDetStatusNt = 1;
	private int lineBusinessDetStatus = -1;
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
	public String getFeesId() {
		return feesId;
	}
	public void setFeesId(String feesId) {
		this.feesId = feesId;
	}
	public String getFeesIdDesc() {
		return feesIdDesc;
	}
	public void setFeesIdDesc(String feesIdDesc) {
		this.feesIdDesc = feesIdDesc;
	}
	public String getFeesFlatAmount() {
		return feesFlatAmount;
	}
	public void setFeesFlatAmount(String feesFlatAmount) {
		this.feesFlatAmount = feesFlatAmount;
	}
	public String getFeesTax() {
		return feesTax;
	}
	public void setFeesTax(String feesTax) {
		this.feesTax = feesTax;
	}
	public String getFeesCalculationBasis() {
		return feesCalculationBasis;
	}
	public void setFeesCalculationBasis(String feesCalculationBasis) {
		this.feesCalculationBasis = feesCalculationBasis;
	}
	public String getFeesCalculationTyp() {
		return feesCalculationTyp;
	}
	public void setFeesCalculationTyp(String feesCalculationTyp) {
		this.feesCalculationTyp = feesCalculationTyp;
	}
	public String getFeesUnitCharge() {
		return feesUnitCharge;
	}
	public void setFeesUnitCharge(String feesUnitCharge) {
		this.feesUnitCharge = feesUnitCharge;
	}
	public int getLineBusinessDetStatusNt() {
		return lineBusinessDetStatusNt;
	}
	public void setLineBusinessDetStatusNt(int lineBusinessDetStatusNt) {
		this.lineBusinessDetStatusNt = lineBusinessDetStatusNt;
	}
	public int getLineBusinessDetStatus() {
		return lineBusinessDetStatus;
	}
	public void setLineBusinessDetStatus(int lineBusinessDetStatus) {
		this.lineBusinessDetStatus = lineBusinessDetStatus;
	}
	public String getIncomeLineId() {
		return incomeLineId;
	}
	public void setIncomeLineId(String incomeLineId) {
		this.incomeLineId = incomeLineId;
	}
}
