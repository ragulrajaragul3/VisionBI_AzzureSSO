package com.vision.vb;

import java.util.ArrayList;
import java.util.List;


public class CustomerAttributeLevelsVb extends CommonVb{
	private String	customerAttributeLevel="-1";
	private String 	customerAttrLevelDesc="";
	private	String	customerAttributeLevelDesc="";
	private	int	customerAttLevelStatusNt=0;
	private	int	customerAttLevelStatus=-1;
	private List<CustomerAttributesVb> customerAttributesList = new ArrayList<CustomerAttributesVb>(0);
	public String getCustomerAttributeLevel() {
		return customerAttributeLevel;
	}
	public void setCustomerAttributeLevel(String customerAttributeLevel) {
		this.customerAttributeLevel = customerAttributeLevel;
	}
	public String getCustomerAttrLevelDesc() {
		return customerAttrLevelDesc;
	}
	public void setCustomerAttrLevelDesc(String customerAttrLevelDesc) {
		this.customerAttrLevelDesc = customerAttrLevelDesc;
	}
	public String getCustomerAttributeLevelDesc() {
		return customerAttributeLevelDesc;
	}
	public void setCustomerAttributeLevelDesc(String customerAttributeLevelDesc) {
		this.customerAttributeLevelDesc = customerAttributeLevelDesc;
	}
	public int getCustomerAttLevelStatusNt() {
		return customerAttLevelStatusNt;
	}
	public void setCustomerAttLevelStatusNt(int customerAttLevelStatusNt) {
		this.customerAttLevelStatusNt = customerAttLevelStatusNt;
	}
	public int getCustomerAttLevelStatus() {
		return customerAttLevelStatus;
	}
	public void setCustomerAttLevelStatus(int customerAttLevelStatus) {
		this.customerAttLevelStatus = customerAttLevelStatus;
	}
	public List<CustomerAttributesVb> getCustomerAttributesList() {
		return customerAttributesList;
	}
	public void setCustomerAttributesList(
			List<CustomerAttributesVb> customerAttributesList) {
		this.customerAttributesList = customerAttributesList;
	}
	
	
	
}
