package com.vision.vb;

public class LossEventCatVb extends CommonVb{
	
	private String	title = "";
	private String	shortCode = "";
	private String	minAmount = "";
	private String	maxAmount = "";
	private String	minNoOfEvents = "";
	private String	maxNoOfEvents   = "";
	private int	statusNt =  1;
	public int getStatusNt() {
		return statusNt;
	}
	public void setStatusNt(int statusNt) {
		this.statusNt = statusNt;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	private int	status =  -1;
	private int	id = 0;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getShortCode() {
		return shortCode;
	}
	public void setShortCode(String shortCode) {
		this.shortCode = shortCode;
	}
	public String getMinAmount() {
		return minAmount;
	}
	public void setMinAmount(String minAmount) {
		this.minAmount = minAmount;
	}
	public String getMaxAmount() {
		return maxAmount;
	}
	public void setMaxAmount(String maxAmount) {
		this.maxAmount = maxAmount;
	}
	public String getMinNoOfEvents() {
		return minNoOfEvents;
	}
	public void setMinNoOfEvents(String minNoOfEvents) {
		this.minNoOfEvents = minNoOfEvents;
	}
	public String getMaxNoOfEvents() {
		return maxNoOfEvents;
	}
	public void setMaxNoOfEvents(String maxNoOfEvents) {
		this.maxNoOfEvents = maxNoOfEvents;
	}
	
}
