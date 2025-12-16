package com.vision.vb;

public class ContractLoansVb extends CommonVb{
	private String	contractSequenceNumber  =  "";
	private int	loanSequenceNumber =  0;
	private String	scheduleDate = "";
	private int	repaymentFrequencyAt =  0;
	private String	repaymentFrequency = "";
	private String	emiAmount =  "";
	private String	dueAmount =  "";
	private String	dpdString = "";
	private int	daysPastDue =  0;
	
	public String getContractSequenceNumber() {
		return contractSequenceNumber;
	}
	public void setContractSequenceNumber(String contractSequenceNumber) {
		this.contractSequenceNumber = contractSequenceNumber;
	}
	public int getLoanSequenceNumber() {
		return loanSequenceNumber;
	}
	public void setLoanSequenceNumber(int loanSequenceNumber) {
		this.loanSequenceNumber = loanSequenceNumber;
	}
	public String getScheduleDate() {
		return scheduleDate;
	}
	public void setScheduleDate(String scheduleDate) {
		this.scheduleDate = scheduleDate;
	}
	public int getRepaymentFrequencyAt() {
		return repaymentFrequencyAt;
	}
	public void setRepaymentFrequencyAt(int repaymentFrequencyAt) {
		this.repaymentFrequencyAt = repaymentFrequencyAt;
	}
	public String getRepaymentFrequency() {
		return repaymentFrequency;
	}
	public void setRepaymentFrequency(String repaymentFrequency) {
		this.repaymentFrequency = repaymentFrequency;
	}
	public String getEmiAmount() {
		return emiAmount;
	}
	public void setEmiAmount(String emiAmount) {
		this.emiAmount = emiAmount;
	}
	public String getDueAmount() {
		return dueAmount;
	}
	public void setDueAmount(String dueAmount) {
		this.dueAmount = dueAmount;
	}
	public String getDpdString() {
		return dpdString;
	}
	public void setDpdString(String dpdString) {
		this.dpdString = dpdString;
	}
	public int getDaysPastDue() {
		return daysPastDue;
	}
	public void setDaysPastDue(int daysPastDue) {
		this.daysPastDue = daysPastDue;
	}
}
