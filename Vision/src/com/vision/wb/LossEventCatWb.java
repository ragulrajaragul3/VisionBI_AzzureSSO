package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.LossEventCatDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.LossEventCatVb;
import com.vision.vb.ReviewResultVb;

public class LossEventCatWb extends AbstractDynaWorkerBean<LossEventCatVb>{
	private LossEventCatDao lossEventCatDao;
	public static Logger logger = Logger.getLogger(LossEventCatWb.class);
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LOSSEVENTCATEGORY");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	public LossEventCatDao getLossEventCatDao() {
		return lossEventCatDao;
	}

	public void setLossEventCatDao(LossEventCatDao lossEventCatDao) {
		this.lossEventCatDao = lossEventCatDao;
	}

	@Override
	protected void setVerifReqDeleteType(LossEventCatVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LOSSEVENTCATEGORY");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(false);
		
	}

	@Override
	protected AbstractDao<LossEventCatVb> getScreenDao() {
		return lossEventCatDao;
	}
	@Override
	public ExceptionCode getQueryResults(LossEventCatVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<LossEventCatVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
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

	@Override
	protected void setAtNtValues(LossEventCatVb vObject) {
		// TODO Auto-generated method stub
		
	}	
}
