package com.vision.vb;

public class AccountBucketsVb extends CommonVb{
	
	private static final long serialVersionUID = 4371942425851972793L;
	private int	acBucketApplicationCodeNt  =  0;
	private int	acBucketApplicationCode = -1;
	private String acBucketCode = "";
	private String acBucketDescription = "";
	private String amountStart =  null;
	private String amountEnd =  null;
	private int	acBucketStatusNt =  0;
	private int	acBucketStatus =  -1;
	
	public int getAcBucketApplicationCodeNt() {
		return acBucketApplicationCodeNt;
	}
	public void setAcBucketApplicationCodeNt(int acBucketApplicationCodeNt) {
		this.acBucketApplicationCodeNt = acBucketApplicationCodeNt;
	}
	public int getAcBucketApplicationCode() {
		return acBucketApplicationCode;
	}
	public void setAcBucketApplicationCode(int acBucketApplicationCode) {
		this.acBucketApplicationCode = acBucketApplicationCode;
	}
	public String getAcBucketCode() {
		return acBucketCode;
	}
	public void setAcBucketCode(String acBucketCode) {
		this.acBucketCode = acBucketCode;
	}
	public String getAcBucketDescription() {
		return acBucketDescription;
	}
	public void setAcBucketDescription(String acBucketDescription) {
		this.acBucketDescription = acBucketDescription;
	}
	public String getAmountStart() {
		return amountStart;
	}
	public void setAmountStart(String amountStart) {
		this.amountStart = amountStart;
	}
	public String getAmountEnd() {
		return amountEnd;
	}
	public void setAmountEnd(String amountEnd) {
		this.amountEnd = amountEnd;
	}
	public int getAcBucketStatusNt() {
		return acBucketStatusNt;
	}
	public void setAcBucketStatusNt(int acBucketStatusNt) {
		this.acBucketStatusNt = acBucketStatusNt;
	}
	public int getAcBucketStatus() {
		return acBucketStatus;
	}
	public void setAcBucketStatus(int acBucketStatus) {
		this.acBucketStatus = acBucketStatus;
	}

}
