package com.vision.vb;

public class AllocationKeyChangesVb extends AllocationVb {
	private static final long serialVersionUID = 5786276923907051328L;
	private String	year="";
	private String	keyId="";
	private String	keySequence="";
	private int	dataSourceAt=0;
	private String	dataSource="-1";
	private String	startMonth="";
	private String	apportionValue="";
	private String	receiveOuc= "";
	private String	receiveProduct="";
	private int	keyChangesStatusNt=1;
	private int	keyChangesStatus=-1;
	private int		visionSbuAt= 3;
	private String	visionSbu="";
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getKeySequence() {
		return keySequence;
	}
	public void setKeySequence(String keySequence) {
		this.keySequence = keySequence;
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
	public String getApportionValue() {
		return apportionValue;
	}
	public void setApportionValue(String apportionValue) {
		this.apportionValue = apportionValue;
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
	public int getKeyChangesStatusNt() {
		return keyChangesStatusNt;
	}
	public void setKeyChangesStatusNt(int keyChangesStatusNt) {
		this.keyChangesStatusNt = keyChangesStatusNt;
	}
	public int getKeyChangesStatus() {
		return keyChangesStatus;
	}
	public void setKeyChangesStatus(int keyChangesStatus) {
		this.keyChangesStatus = keyChangesStatus;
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
