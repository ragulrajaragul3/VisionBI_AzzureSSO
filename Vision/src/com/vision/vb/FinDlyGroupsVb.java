package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class FinDlyGroupsVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String country = "";
	private String leBook = "";
	private String groupReference = "";
	private int aggregationTypeAt = 0;
	private String aggregationType = "-1";
	private int processTypeNt = 0;
	private int processType = -1;
	private String newContractId = "";
	private String newCustomerId = "";
	private String newOuc = "";
	private String avgBsGl = "";
	private String applyFmbAvg = "";
	private int postedStatusAt = 0;
	private String postedStatus = "-1";
	private String postedDate = "";
	private int finDlyGroupStatusNt = 0;
	private int finDlyGroupStatus = -1;
	private int pendingRecordsCount = 0;
	private int finDlyGrpSeleRecordsCount = 0;
	private List<FinDlyGroupSelectionVb> finDlyGrpSelection = new ArrayList<FinDlyGroupSelectionVb>(0);
	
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
	public String getGroupReference() {
		return groupReference;
	}
	public void setGroupReference(String groupReference) {
		this.groupReference = groupReference;
	}
	public int getAggregationTypeAt() {
		return aggregationTypeAt;
	}
	public void setAggregationTypeAt(int aggregationTypeAt) {
		this.aggregationTypeAt = aggregationTypeAt;
	}
	public String getAggregationType() {
		return aggregationType;
	}
	public void setAggregationType(String aggregationType) {
		this.aggregationType = aggregationType;
	}
	public int getProcessTypeNt() {
		return processTypeNt;
	}
	public void setProcessTypeNt(int processTypeNt) {
		this.processTypeNt = processTypeNt;
	}
	public int getProcessType() {
		return processType;
	}
	public void setProcessType(int processType) {
		this.processType = processType;
	}
	public String getNewContractId() {
		return newContractId;
	}
	public void setNewContractId(String newContractId) {
		this.newContractId = newContractId;
	}
	public String getNewCustomerId() {
		return newCustomerId;
	}
	public void setNewCustomerId(String newCustomerId) {
		this.newCustomerId = newCustomerId;
	}
	public String getNewOuc() {
		return newOuc;
	}
	public void setNewOuc(String newOuc) {
		this.newOuc = newOuc;
	}
	public String getAvgBsGl() {
		return avgBsGl;
	}
	public void setAvgBsGl(String avgBsGl) {
		this.avgBsGl = avgBsGl;
	}
	public String getApplyFmbAvg() {
		return applyFmbAvg;
	}
	public void setApplyFmbAvg(String applyFmbAvg) {
		this.applyFmbAvg = applyFmbAvg;
	}
	public int getPostedStatusAt() {
		return postedStatusAt;
	}
	public void setPostedStatusAt(int postedStatusAt) {
		this.postedStatusAt = postedStatusAt;
	}
	public String getPostedStatus() {
		return postedStatus;
	}
	public void setPostedStatus(String postedStatus) {
		this.postedStatus = postedStatus;
	}
	public String getPostedDate() {
		return postedDate;
	}
	public void setPostedDate(String postedDate) {
		this.postedDate = postedDate;
	}
	public int getFinDlyGroupStatusNt() {
		return finDlyGroupStatusNt;
	}
	public void setFinDlyGroupStatusNt(int finDlyGroupStatusNt) {
		this.finDlyGroupStatusNt = finDlyGroupStatusNt;
	}
	public int getFinDlyGroupStatus() {
		return finDlyGroupStatus;
	}
	public void setFinDlyGroupStatus(int finDlyGroupStatus) {
		this.finDlyGroupStatus = finDlyGroupStatus;
	}
	public List<FinDlyGroupSelectionVb> getFinDlyGrpSelection() {
		return finDlyGrpSelection;
	}
	public void setFinDlyGrpSelection(
			List<FinDlyGroupSelectionVb> finDlyGrpSelection) {
		this.finDlyGrpSelection = finDlyGrpSelection;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}
	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public int getFinDlyGrpSeleRecordsCount() {
		return finDlyGrpSeleRecordsCount;
	}
	public void setFinDlyGrpSeleRecordsCount(int finDlyGrpSeleRecordsCount) {
		this.finDlyGrpSeleRecordsCount = finDlyGrpSeleRecordsCount;
	}
	
	public boolean compare(FinDlyGroupsVb lObject) {
		if(lObject == null){return true;}
		if(this.country!= null && lObject.country !=null && this.country.trim().equalsIgnoreCase(lObject.country.trim()))
		if(this.leBook != null && lObject.leBook !=null && this.leBook.trim() .equalsIgnoreCase(lObject.leBook.trim()))
		if(this.groupReference != null && lObject.groupReference !=null && this.groupReference.trim().equalsIgnoreCase(lObject.groupReference.trim()))
		if(this.aggregationType != null && lObject.aggregationType !=null && this.aggregationType.trim() .equalsIgnoreCase(lObject.aggregationType.trim()))
		if(this.processType == lObject.processType)
		if(this.newContractId!= null && lObject.newContractId !=null && this.newContractId.trim().equalsIgnoreCase(lObject.newContractId.trim()))
		if(this.newCustomerId!= null && lObject.newCustomerId !=null && this.newCustomerId.trim().equalsIgnoreCase(lObject.newCustomerId.trim()))
		if(this.newOuc!= null && lObject.newOuc !=null && this.newOuc.trim().equalsIgnoreCase(lObject.newOuc.trim()))
		if(this.avgBsGl!= null && lObject.avgBsGl !=null && this.avgBsGl.trim().equalsIgnoreCase(lObject.avgBsGl.trim()))
		if(this.applyFmbAvg != null && lObject.applyFmbAvg !=null && this.applyFmbAvg.trim().equalsIgnoreCase(lObject.applyFmbAvg.trim()))
		if(this.postedStatus != null && lObject.postedStatus !=null && this.postedStatus.trim().equalsIgnoreCase(lObject.postedStatus.trim()))
		if(this.postedDate != null && lObject.postedDate !=null && this.postedDate.trim().equalsIgnoreCase(lObject.postedDate.trim()))
		if(this.finDlyGroupStatus == lObject.finDlyGroupStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;
		
		return false;
	}
}