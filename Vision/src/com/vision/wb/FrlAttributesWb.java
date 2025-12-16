package com.vision.wb;

import com.vision.dao.AbstractDao;
import com.vision.dao.FrlAttributesDao;
import com.vision.vb.FrlAttributesVb;

public class FrlAttributesWb extends AbstractDynaWorkerBean<FrlAttributesVb>{
private FrlAttributesDao frlAttributesDao;

public FrlAttributesDao getFrlAttributesDao() {
	return frlAttributesDao;
}

public void setFrlAttributesDao(FrlAttributesDao frlAttributesDao) {
	this.frlAttributesDao = frlAttributesDao;
}

@Override
protected AbstractDao<FrlAttributesVb> getScreenDao() {
	// TODO Auto-generated method stub
	return frlAttributesDao;
}

@Override
protected void setAtNtValues(FrlAttributesVb vObject) {
	vObject.setRecordIndicatorNt(7);
	vObject.setFrlAttrStatusNt(1);
	vObject.setFrlAttrTypeNt(33);
}

@Override
protected void setVerifReqDeleteType(FrlAttributesVb object) {
	// TODO Auto-generated method stub
	
}
}
