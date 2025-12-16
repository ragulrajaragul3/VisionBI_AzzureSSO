package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinAdjPostingsDao;
import com.vision.dao.FinMthBalancesDao;
import com.vision.dao.FinMthMappingsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.FinAdjPostingsVb;
import com.vision.vb.FinMthBalancesVb;
import com.vision.vb.FinMthMappingsVb;

public class FinAdjPostingsViewWb extends AbstractWorkerBean<FinAdjPostingsVb>{
	private FinAdjPostingsDao finAdjPostingsDao;
	private FinMthMappingsDao finMthMappingsDao;
	private FinMthBalancesDao finMthBalancesDao; 
	@Override
	protected AbstractDao<FinAdjPostingsVb> getScreenDao() {
		return finAdjPostingsDao;
	}

	@Override
	protected void setAtNtValues(FinAdjPostingsVb object) {
		
	}

	@Override
	protected void setVerifReqDeleteType(FinAdjPostingsVb object) {
		
	}
	public ExceptionCode getQueryResults(FinAdjPostingsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = new ExceptionCode();
		FinAdjPostingsVb vObjTemp = null;
		vObject.setVerificationRequired(false);
		vObject.setMaxRecords(1);
		List<FinAdjPostingsVb> collTemp = getFinAdjPostingsDao().getQueryResults(vObject,intStatus);
		if(collTemp !=null && !collTemp.isEmpty()){
			vObjTemp = (FinAdjPostingsVb) collTemp.get(0);
			vObjTemp.setTotalRows(vObject.getTotalRows());
			if(vObjTemp != null && !"".equalsIgnoreCase(vObjTemp.getSequenceFm())){
				FinMthMappingsVb lMappingsVb = new FinMthMappingsVb();
				lMappingsVb.setCountry(vObjTemp.getCountry());
				lMappingsVb.setLeBook(vObjTemp.getLeBook());
				lMappingsVb.setYearMonth(vObjTemp.getYearMonth());
				if(vObjTemp.getSequenceFm() == null) vObjTemp.setSequenceFm("");
				lMappingsVb.setSequenceFm(vObjTemp.getSequenceFm()+"");
				exceptionCode = CommonUtils.getResultObject("Fin Adj Details", Constants.SUCCESSFUL_OPERATION, "Query", "");				
				ArrayList lMappings = (ArrayList) getFinMthMappingsDao().getQueryResults(lMappingsVb);
				if(lMappings !=  null && !lMappings.isEmpty()){
					vObjTemp.setFinMthMappings((FinMthMappingsVb) lMappings.get(0));
				}
				ArrayList lBalances = (ArrayList) getFinMthBalancesDao().getQueryResultsForPostings(lMappingsVb);
				if(lBalances != null && !lBalances.isEmpty()){
					vObjTemp.setFinMthBalances((FinMthBalancesVb) lBalances.get(0));
				}
			}
			getFinAdjPostingsDao().fetchMakerVerifierNames(((ArrayList<FinAdjPostingsVb>)collTemp).get(0));
			exceptionCode.setOtherInfo(vObjTemp);			
		}else{
			exceptionCode = CommonUtils.getResultObject("Fin Adj Details", Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
		}
		return exceptionCode;
	}

	public FinAdjPostingsDao getFinAdjPostingsDao() {
		return finAdjPostingsDao;
	}

	public void setFinAdjPostingsDao(FinAdjPostingsDao finAdjPostingsDao) {
		this.finAdjPostingsDao = finAdjPostingsDao;
	}

	public FinMthMappingsDao getFinMthMappingsDao() {
		return finMthMappingsDao;
	}

	public void setFinMthMappingsDao(FinMthMappingsDao finMthMappingsDao) {
		this.finMthMappingsDao = finMthMappingsDao;
	}

	public FinMthBalancesDao getFinMthBalancesDao() {
		return finMthBalancesDao;
	}

	public void setFinMthBalancesDao(FinMthBalancesDao finMthBalancesDao) {
		this.finMthBalancesDao = finMthBalancesDao;
	}
}
