package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.NplIndividualCustomerDao;
import com.vision.vb.NplIndividualCustomerVb;

public class NplIndividualCustomerWb extends AbstractDynaWorkerBean<NplIndividualCustomerVb>{
	private NplIndividualCustomerDao nplIndividualCustomerDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(14);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(16);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(17);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("NAICS_CODES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	@Override
	protected AbstractDao<NplIndividualCustomerVb> getScreenDao() {
		return nplIndividualCustomerDao;
	}

	@Override
	protected void setAtNtValues(NplIndividualCustomerVb vObject) {}

	@Override
	protected void setVerifReqDeleteType(NplIndividualCustomerVb vObject) {
		vObject.setVerificationRequired(false);
	}

	public NplIndividualCustomerDao getNplIndividualCustomerDao() {
		return nplIndividualCustomerDao;
	}

	public void setNplIndividualCustomerDao(NplIndividualCustomerDao nplIndividualCustomerDao) {
		this.nplIndividualCustomerDao = nplIndividualCustomerDao;
	}

}
