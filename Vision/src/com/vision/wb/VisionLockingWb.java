package com.vision.wb;

import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.VisionLockingDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.VisionLockingVb;

public class VisionLockingWb extends AbstractDynaWorkerBean<VisionLockingVb>{
	private VisionLockingDao visionLockingDao; 
	@Override
	protected AbstractDao<VisionLockingVb> getScreenDao() {
		return visionLockingDao;
	}

	@Override
	protected void setAtNtValues(VisionLockingVb object) {}

	@Override
	protected void setVerifReqDeleteType(VisionLockingVb object) {
		object.setVerificationRequired(false);
		object.setStaticDelete(false);
	}

	public VisionLockingDao getVisionLockingDao() {
		return visionLockingDao;
	}

	public void setVisionLockingDao(VisionLockingDao visionLockingDao) {
		this.visionLockingDao = visionLockingDao;
	}
	@Override
	public ExceptionCode getQueryResults(VisionLockingVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<VisionLockingVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			doSetDesctiptionsAfterQuery(vObject);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	
}
