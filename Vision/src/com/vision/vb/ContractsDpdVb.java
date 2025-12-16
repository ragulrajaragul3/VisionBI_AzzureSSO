package com.vision.vb;

public class ContractsDpdVb extends CommonVb{
	private String	contractSequenceNumber = "";
	private int	yearMonth = 0;
	private int	daysPastDue = 0;
	private String	dpdAmount =  "";
	private String	movementDr = "";
	private String	movementCr = "";
	private int	tenorApplicationCodeNt = 0;
	private int	tenorApplicationCode = 0;
	private String	tenorCode = "";
	private String	minBalance =  "";
	private String	maxBalance =  "";
	
	public String getContractSequenceNumber() {
		return contractSequenceNumber;
	}
	public void setContractSequenceNumber(String contractSequenceNumber) {
		this.contractSequenceNumber = contractSequenceNumber;
	}
	public int getYearMonth() {
		return yearMonth;
	}
	public void setYearMonth(int yearMonth) {
		this.yearMonth = yearMonth;
	}
	public int getDaysPastDue() {
		return daysPastDue;
	}
	public void setDaysPastDue(int daysPastDue) {
		this.daysPastDue = daysPastDue;
	}
	public String getDpdAmount() {
		return dpdAmount;
	}
	public void setDpdAmount(String dpdAmount) {
		this.dpdAmount = dpdAmount;
	}
	public String getMovementDr() {
		return movementDr;
	}
	public void setMovementDr(String movementDr) {
		this.movementDr = movementDr;
	}
	public String getMovementCr() {
		return movementCr;
	}
	public void setMovementCr(String movementCr) {
		this.movementCr = movementCr;
	}
	public int getTenorApplicationCodeNt() {
		return tenorApplicationCodeNt;
	}
	public void setTenorApplicationCodeNt(int tenorApplicationCodeNt) {
		this.tenorApplicationCodeNt = tenorApplicationCodeNt;
	}
	public int getTenorApplicationCode() {
		return tenorApplicationCode;
	}
	public void setTenorApplicationCode(int tenorApplicationCode) {
		this.tenorApplicationCode = tenorApplicationCode;
	}
	public String getTenorCode() {
		return tenorCode;
	}
	public void setTenorCode(String tenorCode) {
		this.tenorCode = tenorCode;
	}
	public String getMinBalance() {
		return minBalance;
	}
	public void setMinBalance(String minBalance) {
		this.minBalance = minBalance;
	}
	public String getMaxBalance() {
		return maxBalance;
	}
	public void setMaxBalance(String maxBalance) {
		this.maxBalance = maxBalance;
	}
}
