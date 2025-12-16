package com.vision.wb;

import com.vision.dao.AbstractDao;
import com.vision.dao.CustomerAttributesDao;
import com.vision.vb.CustomerAttributesVb;

public class CustomerAttributesWb extends AbstractDynaWorkerBean<CustomerAttributesVb>{
private CustomerAttributesDao customerAttributesDao;

public CustomerAttributesDao getCustomerAttributesDao() {
	return customerAttributesDao;
}

public void setCustomerAttributesDao(CustomerAttributesDao customerAttributesDao) {
	this.customerAttributesDao = customerAttributesDao;
}

@Override
protected AbstractDao<CustomerAttributesVb> getScreenDao() {
	// TODO Auto-generated method stub
	return customerAttributesDao;
}

@Override
protected void setAtNtValues(CustomerAttributesVb vObject) {
	vObject.setRecordIndicatorNt(7);
	vObject.setCustomerAttrStatusNt(1);
	
}

@Override
protected void setVerifReqDeleteType(CustomerAttributesVb object) {
	// TODO Auto-generated method stub
	
}
}
