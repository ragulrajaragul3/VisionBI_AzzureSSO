package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationKeyIdsDao;
import com.vision.vb.AllocationKeyIdsVb;
import com.vision.vb.CommonVb;

public class AllocationKeyIdsWb extends AbstractWorkerBean<AllocationKeyIdsVb>{
	private AllocationKeyIdsDao allocationKeyIdsDao;
	public ArrayList getPageLoadValues(AllocationKeyIdsVb vobjVb){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			setVerifReqDeleteType(vobjVb);
			if(!"".equalsIgnoreCase(vobjVb.getKeyId())){
				collTemp = getAllocationKeyIdsDao().getQueryResultsForReview(vobjVb,1);
				if(collTemp==null || collTemp.size() == 0)
					collTemp = getAllocationKeyIdsDao().getQueryResultsForReview(vobjVb,0);
				if(collTemp!=null && collTemp.size() > 0)
					getScreenDao().fetchMakerVerifierNames(((ArrayList<AllocationKeyIdsVb>)collTemp).get(0));
				arrListLocal.add(collTemp);
			}else{
				arrListLocal.add(new ArrayList(0));
			}
			arrListLocal.add(vobjVb.getPreviousActionType());
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<AllocationKeyIdsVb> getScreenDao() {
		return allocationKeyIdsDao;
	}

	@Override
	protected void setAtNtValues(AllocationKeyIdsVb object) {
		object.setRecordIndicatorNt(7);
		object.setKeyIdStatusNt(1);
	}

	@Override
	protected void setVerifReqDeleteType(AllocationKeyIdsVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	public AllocationKeyIdsDao getAllocationKeyIdsDao() {
		return allocationKeyIdsDao;
	}
	public void setAllocationKeyIdsDao(AllocationKeyIdsDao allocationKeyIdsDao) {
		this.allocationKeyIdsDao = allocationKeyIdsDao;
	}

}
