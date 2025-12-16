package com.vision.vb;

public class AllocationKeyIdsVb extends CommonVb {
	private static final long serialVersionUID = -2926974488810418600L;
	private String	keyId="";
	private String	keyDescription="";
	private int keyIdStatusNt=0;
	private int keyIdStatus=-1;
	
	public String getKeyId() {
		return keyId;
	}
	public void setKeyId(String keyId) {
		this.keyId = keyId;
	}
	public String getKeyDescription() {
		return keyDescription;
	}
	public void setKeyDescription(String keyDescription) {
		this.keyDescription = keyDescription;
	}
	public int getKeyIdStatusNt() {
		return keyIdStatusNt;
	}
	public void setKeyIdStatusNt(int keyIdStatusNt) {
		this.keyIdStatusNt = keyIdStatusNt;
	}
	public int getKeyIdStatus() {
		return keyIdStatus;
	}
	public void setKeyIdStatus(int keyIdStatus) {
		this.keyIdStatus = keyIdStatus;
	}
}
