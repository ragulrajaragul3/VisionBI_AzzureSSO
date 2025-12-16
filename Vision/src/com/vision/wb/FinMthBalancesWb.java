package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinMthBalancesDao;
import com.vision.vb.FinMthBalancesVb;

public class FinMthBalancesWb extends AbstractWorkerBean<FinMthBalancesVb>{
	private FinMthBalancesDao finMthBalancesDao;
	public static Logger logger = Logger.getLogger(FinMthBalancesWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<FinMthBalancesVb> getScreenDao() {
		return finMthBalancesDao;
	}
	@Override
	protected void setAtNtValues(FinMthBalancesVb object) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(FinMthBalancesVb object) {
		object.setVerificationRequired(false);
	}
	public FinMthBalancesDao getFinMthBalancesDao() {
		return finMthBalancesDao;
	}
	public void setFinMthBalancesDao(FinMthBalancesDao finMthBalancesDao) {
		this.finMthBalancesDao = finMthBalancesDao;
	}

}
