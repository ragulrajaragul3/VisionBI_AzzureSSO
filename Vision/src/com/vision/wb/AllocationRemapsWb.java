package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationRemapsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AllocationRemapsVb;
import com.vision.vb.ReviewResultVb;

public class AllocationRemapsWb extends AbstractDynaWorkerBean<AllocationRemapsVb>{
	private AllocationRemapsDao allocationRemapsDao;
	public static Logger logger = Logger.getLogger(AllocationRemapsWb.class);

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_REMAPS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AllocationRemapsVb> approvedCollection, List<AllocationRemapsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lOldAllocationSequence = new ReviewResultVb(rsb.getString("oldAllocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOldAllocationSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOldAllocationSequence());
		lResult.add(lOldAllocationSequence);
		ReviewResultVb lNewAllocationSequence = new ReviewResultVb(rsb.getString("newAllocationSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewAllocationSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewAllocationSequence());
		lResult.add(lNewAllocationSequence);
		ReviewResultVb lPostedFlag = new ReviewResultVb(rsb.getString("postedFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPostedFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getPostedFlag())?"Yes":"No"));
		lResult.add(lPostedFlag);
		ReviewResultVb lPostedDate = new ReviewResultVb(rsb.getString("postdate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPostedDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPostedDate());
		lResult.add(lPostedDate);
		ReviewResultVb lAllocRemapStatus = new ReviewResultVb(rsb.getString("allocRemapsStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocRemapsStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocRemapsStatus()));
		lResult.add(lAllocRemapStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public AllocationRemapsDao getAllocationRemapsDao() {
		return allocationRemapsDao;
	}
	public void setAllocationRemapsDao(AllocationRemapsDao allocationRemapsDao) {
		this.allocationRemapsDao = allocationRemapsDao;
	}
	@Override
	protected void setAtNtValues(AllocationRemapsVb vObject) {
		vObject.setAllocRemapsStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected AbstractDao<AllocationRemapsVb> getScreenDao() {
		return allocationRemapsDao;
	}
	@Override
	protected void setVerifReqDeleteType(AllocationRemapsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_REMAPS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
}
