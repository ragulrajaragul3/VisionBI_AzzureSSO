package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class KpiRatingTemplateVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String templateId = "";
	private String templateIdDesc = "";
	private int rtStatusNt =  0;
	private int rtStatus =  -1;
	private List<KpiTemplateDetailsVb> kpiTemplateDetails = new ArrayList<KpiTemplateDetailsVb>(0);
	private int pendingRecordsCount = 0;
	private int offsetRecordsCount = 0;
	private String ratingType = "-1";
	private String	target = "";
	
	public String getTarget() {
		return target;
	}
	public void setTarget(String target) {
		this.target = target;
	}
	
	public String getTemplateId() {
		return templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	public int getPendingRecordsCount() {
		return pendingRecordsCount;
	}
	public void setPendingRecordsCount(int pendingRecordsCount) {
		this.pendingRecordsCount = pendingRecordsCount;
	}
	public int getOffsetRecordsCount() {
		return offsetRecordsCount;
	}
	public void setOffsetRecordsCount(int offsetRecordsCount) {
		this.offsetRecordsCount = offsetRecordsCount;
	}
	public String getTemplateIdDesc() {
		return templateIdDesc;
	}
	public void setTemplateIdDesc(String templateIdDesc) {
		this.templateIdDesc = templateIdDesc;
	}
	public int getRtStatusNt() {
		return rtStatusNt;
	}
	public void setRtStatusNt(int rtStatusNt) {
		this.rtStatusNt = rtStatusNt;
	}
	public int getRtStatus() {
		return rtStatus;
	}
	public void setRtStatus(int rtStatus) {
		this.rtStatus = rtStatus;
	}
	public List<KpiTemplateDetailsVb> getKpiTemplateDetails() {
		return kpiTemplateDetails;
	}
	public void setKpiTemplateDetails(List<KpiTemplateDetailsVb> kpiTemplateDetails) {
		this.kpiTemplateDetails = kpiTemplateDetails;
	}
	public boolean compare(KpiRatingTemplateVb lObject) {
		if(lObject == null){return true;}
		if(this.ratingType!= null && lObject.ratingType !=null && this.ratingType.trim().equalsIgnoreCase(lObject.ratingType.trim()))
		if(this.templateId!= null && lObject.templateId !=null && this.templateId.trim().equalsIgnoreCase(lObject.templateId.trim()))
		if(this.templateIdDesc != null && lObject.templateIdDesc !=null && this.templateIdDesc.trim() .equalsIgnoreCase(lObject.templateIdDesc.trim()))
		if(this.rtStatus == lObject.rtStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
		return true;
		
		return false;
	}
	public String getRatingType() {
		return ratingType;
	}
	public void setRatingType(String ratingType) {
		this.ratingType = ratingType;
	}
	
}
