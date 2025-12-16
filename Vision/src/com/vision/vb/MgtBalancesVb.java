package com.vision.vb;

import java.util.List;

import com.vision.util.ValidationUtil;

public class MgtBalancesVb extends CommonVb {

	private static final long serialVersionUID = 1L;
	private String year = "";
	private String mgtReference = "";
	private String maSequence = "";
	private String month = "";
	private String eopAmountLcy = "";
	private String avgAmountLcy = "";
	private String plAmountLcy = "";
	private String poolAmountLcy = "";
	private String taxAmountLcy = "";
	private String eopAmount = "";
	private String avgAmount = "";
	private String plAmount = "";
	private String poolAmount = "";
	private String taxAmount = "";
	private String country = "";
	private String leBook = "";
	private String customerId = "";
	private String contractId = "";
	private String visionOuc = "";
	private String mrlLine = "";
	private String product = "";
	private String offsetSequence = "";
	private int mgtBalancesStatusNt = 0;
	private int mgtBalancesStatus = 40;
	private String actionId = "";
	private String lineNumber = "1";
	private List<String> balTypes = null;
	private List<String> offsetSequences = null;
	private boolean recordModified = false;
	
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public MgtBalancesVb(){
		
	}
	public MgtBalancesVb(String month){
		this.month = month;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getEopAmountLcy() {
		return eopAmountLcy;
	}
	public void setEopAmountLcy(String eopAmountLcy) {
		this.eopAmountLcy = eopAmountLcy;
	}
	public String getAvgAmountLcy() {
		return avgAmountLcy;
	}
	public void setAvgAmountLcy(String avgAmountLcy) {
		this.avgAmountLcy = avgAmountLcy;
	}
	public String getPlAmountLcy() {
		return plAmountLcy;
	}
	public void setPlAmountLcy(String plAmountLcy) {
		this.plAmountLcy = plAmountLcy;
	}
	public String getPoolAmountLcy() {
		return poolAmountLcy;
	}
	public void setPoolAmountLcy(String poolAmountLcy) {
		this.poolAmountLcy = poolAmountLcy;
	}
	public String getTaxAmountLcy() {
		return taxAmountLcy;
	}
	public void setTaxAmountLcy(String taxAmountLcy) {
		this.taxAmountLcy = taxAmountLcy;
	}
	public String getEopAmount() {
		return eopAmount;
	}
	public void setEopAmount(String eopAmount) {
		this.eopAmount = eopAmount;
	}
	public String getAvgAmount() {
		return avgAmount;
	}
	public void setAvgAmount(String avgAmount) {
		this.avgAmount = avgAmount;
	}
	public String getPlAmount() {
		return plAmount;
	}
	public void setPlAmount(String plAmount) {
		this.plAmount = plAmount;
	}
	public String getPoolAmount() {
		return poolAmount;
	}
	public void setPoolAmount(String poolAmount) {
		this.poolAmount = poolAmount;
	}
	public String getTaxAmount() {
		return taxAmount;
	}
	public void setTaxAmount(String taxAmount) {
		this.taxAmount = taxAmount;
	}
	public int getMgtBalancesStatusNt() {
		return mgtBalancesStatusNt;
	}
	public void setMgtBalancesStatusNt(int mgtBalancesStatusNt) {
		this.mgtBalancesStatusNt = mgtBalancesStatusNt;
	}
	public int getMgtBalancesStatus() {
		return mgtBalancesStatus;
	}
	public void setMgtBalancesStatus(int mgtBalancesStatus) {
		this.mgtBalancesStatus = mgtBalancesStatus;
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
	public List<String> getOffsetSequences() {
		return offsetSequences;
	}
	public void setOffsetSequences(List<String> offsetSequences) {
		this.offsetSequences = offsetSequences;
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
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getOffsetSequence() {
		return offsetSequence;
	}
	public void setOffsetSequence(String offsetSequence) {
		this.offsetSequence = offsetSequence;
	}
	public boolean compare(MgtBalancesVb lObject) {
		if(this.year != lObject.year ||
			!this.mgtReference.equals(lObject.mgtReference) ||
			this.maSequence != lObject.maSequence ||
			this.month != lObject.month ||
			(this.eopAmount==null && lObject.eopAmount!=null) ||(this.eopAmount!=null && lObject.eopAmount==null) || (this.eopAmount!=null && lObject.eopAmount!=null && this.eopAmount.compareTo(lObject.eopAmount)>0)||
			(this.avgAmount==null && lObject.avgAmount!=null) ||(this.avgAmount!=null && lObject.avgAmount==null) || (this.avgAmount!=null && lObject.avgAmount!=null && this.avgAmount.compareTo(lObject.avgAmount)>0)||
			(this.plAmount==null && lObject.plAmount!=null) ||(this.plAmount!=null && lObject.plAmount==null) || (this.plAmount!=null && lObject.plAmount!=null && this.plAmount.compareTo(lObject.plAmount)>0)||
			(this.poolAmount==null && lObject.poolAmount!=null) ||(this.poolAmount!=null && lObject.poolAmount==null) || (this.poolAmount!=null && lObject.poolAmount!=null && this.poolAmount.compareTo(lObject.poolAmount)>0)
			){
			return false;
		}
		return true;
	}
	public boolean compareKeyFields(MgtBalancesVb lObject) {
		if(this.year == lObject.year && this.mgtReference.equalsIgnoreCase(lObject.mgtReference) && 
		 this.maSequence == lObject.maSequence && this.month == lObject.month){
			return true;
		}
		return false;
	}
	public boolean isNonKeyFieldsMod(MgtBalancesVb lObject) {
		if( (this.eopAmount == null && lObject.eopAmount != null) ||(this.eopAmount != null && lObject.eopAmount == null) || (this.eopAmount!=null && lObject.eopAmount!=null && this.eopAmount.compareTo(lObject.eopAmount)!= 0)||
			(this.avgAmount == null && lObject.avgAmount != null) ||(this.avgAmount != null && lObject.avgAmount == null) || (this.avgAmount!=null && lObject.avgAmount!=null && this.avgAmount.compareTo(lObject.avgAmount)!= 0)||
			(this.plAmount == null && lObject.plAmount != null) ||(this.plAmount != null && lObject.plAmount == null) || (this.plAmount!=null && lObject.plAmount!=null && this.plAmount.compareTo(lObject.plAmount)!= 0)||
			(this.poolAmount == null && lObject.poolAmount != null) ||(this.poolAmount != null && lObject.poolAmount == null) || (this.poolAmount!=null && lObject.poolAmount!=null && this.poolAmount.compareTo(lObject.poolAmount)!= 0)
			){
			return true;
		}
		return false;
	}
	public boolean isValidRecord(){
		if(ValidationUtil.isValidId(this.year) &&  !"0".equalsIgnoreCase(this.year) &&  ValidationUtil.isValid(this.mgtReference) 
				&& !"0".equalsIgnoreCase(this.mgtReference) && ValidationUtil.isValid(this.month) && !"0".equalsIgnoreCase(this.month)
				&& (ValidationUtil.isValid(this.eopAmount) || ValidationUtil.isValid(this.avgAmount) ||  ValidationUtil.isValid(this.plAmount) 
				|| ValidationUtil.isValid(this.poolAmount) || ValidationUtil.isValid(this.taxAmount))){
			return true;
		}
		return false;
	}
	public boolean isRecordModified() {
		return recordModified;
	}
	public void setRecordModified(boolean recordModified) {
		this.recordModified = recordModified;
	}
}
