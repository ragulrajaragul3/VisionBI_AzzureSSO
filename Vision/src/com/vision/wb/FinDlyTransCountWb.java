package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinDlyTransCountDao;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyTransCountVb;

public class FinDlyTransCountWb extends AbstractDynaWorkerBean<FinDlyTransCountVb>{
	private FinDlyTransCountDao finDlyTransCountDao;
	public static Logger logger = Logger.getLogger(FinDlyTransCountWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_DLY_TRANS_COUNT");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected void doFormateDataForQuery(FinDlyTransCountVb queryPopupObj){
		if(ValidationUtil.isValid(queryPopupObj.getTransVolumeCr()) && queryPopupObj.getTransVolumeCr().indexOf(',')>0){
			queryPopupObj.setTransVolumeCr(queryPopupObj.getTransVolumeCr().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(queryPopupObj.getTransVolumeDr()) && queryPopupObj.getTransVolumeDr().indexOf(',')>0){
			queryPopupObj.setTransVolumeDr(queryPopupObj.getTransVolumeDr().replaceAll(",", ""));
		}
	}
	@Override
	protected AbstractDao<FinDlyTransCountVb> getScreenDao() {
		return finDlyTransCountDao;
	}
	@Override
	protected void setAtNtValues(FinDlyTransCountVb object) {
	}
	@Override
	protected void setVerifReqDeleteType(FinDlyTransCountVb object) {
		object.setVerificationRequired(false);
		object.setStaticDelete(false);
	}
	public FinDlyTransCountDao getFinDlyTransCountDao() {
		return finDlyTransCountDao;
	}
	public void setFinDlyTransCountDao(FinDlyTransCountDao finDlyTransCountDao) {
		this.finDlyTransCountDao = finDlyTransCountDao;
	}
}
