package com.vision.vb;

public class AllocationFAChangeVb extends AllocationVb {
	
	private static final long serialVersionUID = -680573813878506513L;
	private String	year="";
	private String	allocationSequence="";
	private int	dataSourceAt=0;
	private String	dataSource="-1";
	private String	startMonth=  "-1";
	private String	faSequence="";
	private String	fixedAmount="";
	private String	receiveOuc="";
	private String	receiveProduct="";
	private String	faCurrency="";
	private int	faChangeStatusNt=1;
	private int	faChangeStatus=-1;
	private int		visionSbuAt= 3;
	private String	visionSbu="";
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getAllocationSequence() {
		return allocationSequence;
	}
	public void setAllocationSequence(String allocationSequence) {
		this.allocationSequence = allocationSequence;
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
	public String getStartMonth() {
		return startMonth;
	}
	public void setStartMonth(String startMonth) {
		this.startMonth = startMonth;
	}
	public String getFaSequence() {
		return faSequence;
	}
	public void setFaSequence(String faSequence) {
		this.faSequence = faSequence;
	}
	public String getFixedAmount() {
		return fixedAmount;
	}
	public void setFixedAmount(String fixedAmount) {
		this.fixedAmount = fixedAmount;
	}
	public String getReceiveOuc() {
		return receiveOuc;
	}
	public void setReceiveOuc(String receiveOuc) {
		this.receiveOuc = receiveOuc;
	}
	public String getReceiveProduct() {
		return receiveProduct;
	}
	public void setReceiveProduct(String receiveProduct) {
		this.receiveProduct = receiveProduct;
	}
	public String getFaCurrency() {
		return faCurrency;
	}
	public void setFaCurrency(String faCurrency) {
		this.faCurrency = faCurrency;
	}
	public int getFaChangeStatusNt() {
		return faChangeStatusNt;
	}
	public void setFaChangeStatusNt(int faChangeStatusNt) {
		this.faChangeStatusNt = faChangeStatusNt;
	}
	public int getFaChangeStatus() {
		return faChangeStatus;
	}
	public void setFaChangeStatus(int faChangeStatus) {
		this.faChangeStatus = faChangeStatus;
	}
	public int getVisionSbuAt() {
		return visionSbuAt;
	}
	public void setVisionSbuAt(int visionSbuAt) {
		this.visionSbuAt = visionSbuAt;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
}
