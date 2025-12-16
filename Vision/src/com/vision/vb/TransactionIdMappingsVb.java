package com.vision.vb;

public class TransactionIdMappingsVb extends CommonVb{

	private static final long serialVersionUID = 192352927956261827L;
	private int	sourceSystemAt = 0;
	private String	sourceSystem = "";
	private String	country = "";
	private String	leBook = "";
	private int	transactionChannelAt = 251;
	private String	transactionChannel = "";
	private String	transactionCode = "";
	private int	transIdMapStatusNt = 1;
	private int	transIdMapStatus = -1;
	private String	processSequence = "" ;
	private String  fetchCriteria1 = "";
	private String  fetchCriteria2 = "";
	private String  fetchCriteria3 = "";
	private String  fetchCriteria4 = "";
	public int getSourceSystemAt() {
		return sourceSystemAt;
	}
	public void setSourceSystemAt(int sourceSystemAt) {
		this.sourceSystemAt = sourceSystemAt;
	}
	public String getSourceSystem() {
		return sourceSystem;
	}
	public void setSourceSystem(String sourceSystem) {
		this.sourceSystem = sourceSystem;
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
	public int getTransactionChannelAt() {
		return transactionChannelAt;
	}
	public void setTransactionChannelAt(int transactionChannelAt) {
		this.transactionChannelAt = transactionChannelAt;
	}
	public String getTransactionChannel() {
		return transactionChannel;
	}
	public void setTransactionChannel(String transactionChannel) {
		this.transactionChannel = transactionChannel;
	}
	public String getTransactionCode() {
		return transactionCode;
	}
	public void setTransactionCode(String transactionCode) {
		this.transactionCode = transactionCode;
	}
	public int getTransIdMapStatusNt() {
		return transIdMapStatusNt;
	}
	public void setTransIdMapStatusNt(int transIdMapStatusNt) {
		this.transIdMapStatusNt = transIdMapStatusNt;
	}
	public int getTransIdMapStatus() {
		return transIdMapStatus;
	}
	public void setTransIdMapStatus(int transIdMapStatus) {
		this.transIdMapStatus = transIdMapStatus;
	}
	public String getProcessSequence() {
		return processSequence;
	}
	public void setProcessSequence(String processSequence) {
		this.processSequence = processSequence;
	}
	public String getFetchCriteria1() {
		return fetchCriteria1;
	}
	public void setFetchCriteria1(String fetchCriteria1) {
		this.fetchCriteria1 = fetchCriteria1;
	}
	public String getFetchCriteria2() {
		return fetchCriteria2;
	}
	public void setFetchCriteria2(String fetchCriteria2) {
		this.fetchCriteria2 = fetchCriteria2;
	}
	public String getFetchCriteria3() {
		return fetchCriteria3;
	}
	public void setFetchCriteria3(String fetchCriteria3) {
		this.fetchCriteria3 = fetchCriteria3;
	}
	public String getFetchCriteria4() {
		return fetchCriteria4;
	}
	public void setFetchCriteria4(String fetchCriteria4) {
		this.fetchCriteria4 = fetchCriteria4;
	}
}