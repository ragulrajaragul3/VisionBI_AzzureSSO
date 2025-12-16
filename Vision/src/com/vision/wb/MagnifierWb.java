package com.vision.wb;

import com.vision.dao.AbstractDao;
import com.vision.dao.MagnifierDao;
import com.vision.vb.MagnifierResultVb;

public class MagnifierWb extends AbstractWorkerBean<MagnifierResultVb>{
	
	private MagnifierDao magnifierDao;
	
	@Override
	protected AbstractDao<MagnifierResultVb> getScreenDao() {
		return magnifierDao;
	}
	@Override
	protected void setAtNtValues(MagnifierResultVb object) {
	}

	@Override
	protected void setVerifReqDeleteType(MagnifierResultVb object) {
	}

	public MagnifierDao getMagnifierDao() {
		return magnifierDao;
	}

	public void setMagnifierDao(MagnifierDao magnifierDao) {
		this.magnifierDao = magnifierDao;
	}
}