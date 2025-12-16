package com.vision.wb;

import com.vision.dao.AbstractDao;
import com.vision.dao.MrlAttributesDao;
import com.vision.vb.MrlAttributesVb;

public class MrlAttributesWb extends AbstractDynaWorkerBean<MrlAttributesVb>{
private MrlAttributesDao mrlAttributesDao;
public MrlAttributesDao getMrlAttributesDao() {
	return mrlAttributesDao;
}

public void setMrlAttributesDao(MrlAttributesDao mrlAttributesDao) {
	this.mrlAttributesDao = mrlAttributesDao;
}

@Override
protected AbstractDao<MrlAttributesVb> getScreenDao() {
	// TODO Auto-generated method stub
	return mrlAttributesDao;
}

@Override
protected void setAtNtValues(MrlAttributesVb vObject) {
	vObject.setRecordIndicatorNt(7);
	vObject.setMrlAttrStatusNt(1);
	vObject.setMrlAttrTypeNt(33);
}

@Override
protected void setVerifReqDeleteType(MrlAttributesVb object) {
	// TODO Auto-generated method stub
	
}
}
