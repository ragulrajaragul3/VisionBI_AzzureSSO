package com.vision.vb;

public class ContractSchedulesVb extends CommonVb{
	private int	contractSequenceNumber  =  0;
	private String	scheduleDate = "";
	private String	paymentDate = "";
	private String	repaymentAmount =  "";
	private String  principalAmountDue = "";
	private String  principalAmountPaid = "";
	private String  intAmountDue = "";
	private String  intAmountPaid = "";
	private String	outstandingAmount =  "";
	private String	currency = "";
	private int tenorApplicationCodeNt = 0; 
	private int tenorApplicationCode = -1;
	private String tenorCode="";
	public int getContractSequenceNumber() {
		return contractSequenceNumber;
	}
	public void setContractSequenceNumber(int contractSequenceNumber) {
		this.contractSequenceNumber = contractSequenceNumber;
	}
	public String getScheduleDate() {
		return scheduleDate;
	}
	public void setScheduleDate(String scheduleDate) {
		this.scheduleDate = scheduleDate;
	}
	public String getPaymentDate() {
		return paymentDate;
	}
	public void setPaymentDate(String paymentDate) {
		this.paymentDate = paymentDate;
	}
	public String getRepaymentAmount() {
		return repaymentAmount;
	}
	public void setRepaymentAmount(String repaymentAmount) {
		this.repaymentAmount = repaymentAmount;
	}
	public String getPrincipalAmountDue() {
		return principalAmountDue;
	}
	public void setPrincipalAmountDue(String principalAmountDue) {
		this.principalAmountDue = principalAmountDue;
	}
	public String getPrincipalAmountPaid() {
		return principalAmountPaid;
	}
	public void setPrincipalAmountPaid(String principalAmountPaid) {
		this.principalAmountPaid = principalAmountPaid;
	}
	public String getOutstandingAmount() {
		return outstandingAmount;
	}
	public void setOutstandingAmount(String outstandingAmount) {
		this.outstandingAmount = outstandingAmount;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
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
	public String getIntAmountDue() {
		return intAmountDue;
	}
	public void setIntAmountDue(String intAmountDue) {
		this.intAmountDue = intAmountDue;
	}
	public String getIntAmountPaid() {
		return intAmountPaid;
	}
	public void setIntAmountPaid(String intAmountPaid) {
		this.intAmountPaid = intAmountPaid;
	}
	public String getTenorCode() {
		return tenorCode;
	}
	public void setTenorCode(String tenorCode) {
		this.tenorCode = tenorCode;
	} 
}
