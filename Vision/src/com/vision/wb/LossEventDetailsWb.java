package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AccountOfficersDao;
import com.vision.dao.LossEventDetailsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class LossEventDetailsWb extends AbstractWorkerBean<LossEventDetailsVb>{
	
	private LossEventDetailsDao lossEventDetailsDao;
	public static Logger logger = Logger.getLogger(AccountOfficersWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(501);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(502);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(503);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(504);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(505);
			arrListLocal.add(collTemp);
			collTemp = getLossEventDetailsDao().getComboData("LOSSEVENTCATEGORY");
			arrListLocal.add(collTemp);
			collTemp = getLossEventDetailsDao().getComboData("LOSSEVENTSUBCATEGORY");
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(507);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(508);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(509);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(510);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(511);
			arrListLocal.add(collTemp);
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
	protected void setVerifReqDeleteType(LossEventDetailsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LOSSEVENTDETAILS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(false);
	}
	@Override
	protected void setAtNtValues(LossEventDetailsVb vObject){
		vObject.setRecordIndicatorNt(7);
	}
	
	public LossEventDetailsDao getLossEventDetailsDao() {
		return lossEventDetailsDao;
	}
	public void setLossEventDetailsDao(LossEventDetailsDao lossEventDetailsDao) {
		this.lossEventDetailsDao = lossEventDetailsDao;
	}
	@Override
	protected AbstractDao<LossEventDetailsVb> getScreenDao() {
		return lossEventDetailsDao;
	}
}