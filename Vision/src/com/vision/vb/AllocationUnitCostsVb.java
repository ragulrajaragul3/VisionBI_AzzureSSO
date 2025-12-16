package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class AllocationUnitCostsVb extends CommonVb{
	private static final long serialVersionUID = -7199720855193163106L;
	private String	year="";
	private String	allocationSequence="";
	private String	ucCharge="";
	private String	ucCurrency="";
	private int		unitCostStatusNt=1;
	private int		unitCostStatus=-1;
	private List<AllocationUnitCostChangesVb> unitCostChangesList = new ArrayList<AllocationUnitCostChangesVb>(0);
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getAllocationSequence() {
		return allocationSequence;
	}
	public void setAllocationSequence(String allocationSequence) {
		this.allocationSequence = allocationSequence;
	}
	public String getUcCharge() {
		return ucCharge;
	}
	public void setUcCharge(String ucCharge) {
		this.ucCharge = ucCharge;
	}
	public String getUcCurrency() {
		return ucCurrency;
	}
	public void setUcCurrency(String ucCurrency) {
		this.ucCurrency = ucCurrency;
	}
	public int getUnitCostStatusNt() {
		return unitCostStatusNt;
	}
	public void setUnitCostStatusNt(int unitCostStatusNt) {
		this.unitCostStatusNt = unitCostStatusNt;
	}
	public int getUnitCostStatus() {
		return unitCostStatus;
	}
	public void setUnitCostStatus(int unitCostStatus) {
		this.unitCostStatus = unitCostStatus;
	}
	public List<AllocationUnitCostChangesVb> getUnitCostChangesList() {
		return unitCostChangesList;
	}
	public void setUnitCostChangesList(
			List<AllocationUnitCostChangesVb> unitCostChangesList) {
		this.unitCostChangesList = unitCostChangesList;
	}
	public boolean compare(AllocationUnitCostsVb lObject) {
		if(lObject == null){return true;}
		if(this.year!= null && lObject.year !=null && this.year.trim().equalsIgnoreCase(lObject.year.trim()))
		if(this.allocationSequence != null && lObject.allocationSequence !=null && this.allocationSequence.trim() .equalsIgnoreCase(lObject.allocationSequence.trim()))
		if(this.ucCharge != null && lObject.ucCharge !=null && this.ucCharge.trim().equalsIgnoreCase(lObject.ucCharge.trim()))
		if(this.ucCharge != null && lObject.ucCharge !=null && this.ucCharge.trim().equalsIgnoreCase(lObject.ucCharge.trim()))
		if(this.unitCostStatus == lObject.unitCostStatus)
		if(this.getRecordIndicator() == lObject.getRecordIndicator())
			return true;
		
		return false;
	}
}
