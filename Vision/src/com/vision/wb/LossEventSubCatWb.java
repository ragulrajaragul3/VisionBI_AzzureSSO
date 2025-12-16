package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.LossEventSubCatDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.LossEventSubCatVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.MagnifierResultVb;;

public class LossEventSubCatWb extends AbstractDynaWorkerBean<LossEventSubCatVb>{
	private LossEventSubCatDao lossEventSubCatDao;
	
	public LossEventSubCatDao getLossEventSubCatDao() {
		return lossEventSubCatDao;
	}

	public void setLossEventSubCatDao(LossEventSubCatDao lossEventSubCatDao) {
		this.lossEventSubCatDao = lossEventSubCatDao;
	}

	public static Logger logger = Logger.getLogger(LossEventSubCatWb.class);
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected void setVerifReqDeleteType(LossEventSubCatVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LOSSEVENTSUBCATEGORY");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(false);
		
	}

	@Override
	protected AbstractDao<LossEventSubCatVb> getScreenDao() {
		return lossEventSubCatDao;
	}
	@Override
	public ExceptionCode getQueryResults(LossEventSubCatVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<LossEventSubCatVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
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
	protected void setAtNtValues(LossEventSubCatVb vObject) {
		// TODO Auto-generated method stub
		
	}	
}
