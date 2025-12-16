package com.vision.vb;

import java.util.ArrayList;
import java.util.List;


public class MgtDetailsVb extends CommonVb {


	private static final long serialVersionUID = 1L;
	private String year = "";
	private String mgtReference = "";
	private String maSequence = "";
	private String visionOuc = "";
	private String mrlLine = "";
	private String country = "";
	private String leBook = "";
	private String customerId = "";
	private String contractId = "";
	private String product = "";
	private String misCurrency = "";
	private String offsetSequence = "";
	private String accountOfficer = "";
	private int visionSbuAt = 3;
	private String visionSbu = "1";
	private String maInputType = "";
	private int recordmaker = 0;
	private String recordstatus = "";
	private String actionId = "";
	private String lineNumber = "1";
	private List<String> balTypes = null;
	private List<String> offsetSequences = null;
	private boolean recordModified = false;
	private List<MgtBalancesVb> mgtBalances = new ArrayList<MgtBalancesVb>(12);

	public MgtDetailsVb(){
		mgtBalances.add(new MgtBalancesVb("1"));
		mgtBalances.add(new MgtBalancesVb("2"));
		mgtBalances.add(new MgtBalancesVb("3"));
		mgtBalances.add(new MgtBalancesVb("4"));
		mgtBalances.add(new MgtBalancesVb("5"));
		mgtBalances.add(new MgtBalancesVb("6"));
		mgtBalances.add(new MgtBalancesVb("7"));
		mgtBalances.add(new MgtBalancesVb("8"));
		mgtBalances.add(new MgtBalancesVb("9"));
		mgtBalances.add(new MgtBalancesVb("10"));
		mgtBalances.add(new MgtBalancesVb("11"));
		mgtBalances.add(new MgtBalancesVb("12"));
	}
	
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMgtReference() {
		return mgtReference;
	}
	public void setMgtReference(String mgtReference) {
		this.mgtReference = mgtReference;
	}
	public String getMaSequence() {
		return maSequence;
	}
	public void setMaSequence(String maSequence) {
		this.maSequence = maSequence;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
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
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getMisCurrency() {
		return misCurrency;
	}
	public void setMisCurrency(String misCurrency) {
		this.misCurrency = misCurrency;
	}
	public String getOffsetSequence() {
		return offsetSequence;
	}
	public void setOffsetSequence(String offsetSequence) {
		this.offsetSequence = offsetSequence;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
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
	public String getMaInputType() {
		return maInputType;
	}
	public void setMaInputType(String maInputType) {
		this.maInputType = maInputType;
	}
	public int getRecordmaker() {
		return recordmaker;
	}
	public void setRecordmaker(int recordmaker) {
		this.recordmaker = recordmaker;
	}
	public String getRecordstatus() {
		return recordstatus;
	}
	public void setRecordstatus(String recordstatus) {
		this.recordstatus = recordstatus;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public List<String> getBalTypes() {
		return balTypes;
	}
	public void setBalTypes(List<String> balTypes) {
		this.balTypes = balTypes;
	}
	public boolean isRecordModified() {
		return recordModified;
	}
	public void setRecordModified(boolean recordModified) {
		this.recordModified = recordModified;
	}
	public List<String> getOffsetSequences() {
		return offsetSequences;
	}
	public void setOffsetSequences(List<String> offsetSequences) {
		this.offsetSequences = offsetSequences;
	}

	public List<MgtBalancesVb> getMgtBalances() {
		return mgtBalances;
	}

	public void setMgtBalances(List<MgtBalancesVb> mgtBalances) {
		this.mgtBalances = mgtBalances;
	}
}
