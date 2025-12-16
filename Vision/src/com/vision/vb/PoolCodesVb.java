package com.vision.vb;

public class PoolCodesVb extends CommonVb {

	private static final long serialVersionUID = -8719830001346282094L;
	private String country = "";
	private String leBook = "";
	private String poolCode = "";
	private String poolCodeDescription = "";
	private int poolCodeStatusNt = 0;
	private int poolCodeStatus = -1;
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
	public String getPoolCode() {
		return poolCode;
	}
	public void setPoolCode(String poolCode) {
		this.poolCode = poolCode;
	}
	public String getPoolCodeDescription() {
		return poolCodeDescription;
	}
	public void setPoolCodeDescription(String poolCodeDescription) {
		this.poolCodeDescription = poolCodeDescription;
	}
	public int getPoolCodeStatusNt() {
		return poolCodeStatusNt;
	}
	public void setPoolCodeStatusNt(int poolCodeStatusNt) {
		this.poolCodeStatusNt = poolCodeStatusNt;
	}
	public int getPoolCodeStatus() {
		return poolCodeStatus;
	}
	public void setPoolCodeStatus(int poolCodeStatus) {
		this.poolCodeStatus = poolCodeStatus;
	}
}
