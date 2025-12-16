package com.vision.vb;


public class KpiTemplateDetailsVb extends CommonVb{

	private static final long serialVersionUID = 1410935578921368062L;
	private String templateId = "";
	private String sequence = "";
	private String caption = "";
	private String value = "";
	private int rtDetailStatusNt =  0;
	private int rtDetailStatus =  -1;
	private String ratingFrom = "";
	private String ratingTo = "";
	
	public String getTemplateId() {
		return templateId;
	}
	public void setTemplateId(String templateId) {
		this.templateId = templateId;
	}
	public String getSequence() {
		return sequence;
	}
	public void setSequence(String sequence) {
		this.sequence = sequence;
	}
	public String getCaption() {
		return caption;
	}
	public void setCaption(String caption) {
		this.caption = caption;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public int getRtDetailStatusNt() {
		return rtDetailStatusNt;
	}
	public void setRtDetailStatusNt(int rtDetailStatusNt) {
		this.rtDetailStatusNt = rtDetailStatusNt;
	}
	public int getRtDetailStatus() {
		return rtDetailStatus;
	}
	public void setRtDetailStatus(int rtDetailStatus) {
		this.rtDetailStatus = rtDetailStatus;
	}
	public String getRatingFrom() {
		return ratingFrom;
	}
	public void setRatingFrom(String ratingFrom) {
		this.ratingFrom = ratingFrom;
	}
	public String getRatingTo() {
		return ratingTo;
	}
	public void setRatingTo(String ratingTo) {
		this.ratingTo = ratingTo;
	}
	
}
