package com.vision.vb;

public class VisionLockingVb extends CommonVb {
	private static final long serialVersionUID = 7936246202378126466L;
	private String tableName = "";
	private String serviceName = "";
	private String buildModule = "";
	private String country = "";
	private String leBook = "";
	private String lockStatus = "-1";
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public String getBuildModule() {
		return buildModule;
	}
	public void setBuildModule(String buildModule) {
		this.buildModule = buildModule;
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
	public String getLockStatus() {
		return lockStatus;
	}
	public void setLockStatus(String lockStatus) {
		this.lockStatus = lockStatus;
	}
}
