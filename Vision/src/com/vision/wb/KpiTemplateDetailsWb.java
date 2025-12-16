package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.KpiTemplateDetailsDao;
import com.vision.vb.CommonVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class KpiTemplateDetailsWb extends AbstractDynaWorkerBean<KpiTemplateDetailsVb> {

	private KpiTemplateDetailsDao KpiTemplateDetailsDao;
	
	@Override
	protected AbstractDao<KpiTemplateDetailsVb> getScreenDao() {
		return KpiTemplateDetailsDao;
	}
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("KPI_RT_DETAILS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected void setAtNtValues(KpiTemplateDetailsVb KpiTemplateDetailsVb) {
		KpiTemplateDetailsVb.setRtDetailStatusNt(1);
		KpiTemplateDetailsVb.setRecordIndicatorNt(7);
	}

	@Override
	protected void setVerifReqDeleteType(KpiTemplateDetailsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("KPI_RATING_TEMPLATE");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<KpiTemplateDetailsVb> approvedCollection, List<KpiTemplateDetailsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lTemplateId = new ReviewResultVb("Rating Template Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateId());
		lResult.add(lTemplateId);
		ReviewResultVb lSequence = new ReviewResultVb("Rating Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSequence());
		lResult.add(lSequence);
		ReviewResultVb lCaption = new ReviewResultVb("Rating Caption",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCaption(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCaption());
		lResult.add(lCaption);
		ReviewResultVb lValue = new ReviewResultVb("Rating Value",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getValue());
		lResult.add(lValue);
		ReviewResultVb lRtStatus = new ReviewResultVb("RT Detail Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRtDetailStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRtDetailStatus()));
		lResult.add(lRtStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public KpiTemplateDetailsDao getKpiTemplateDetailsDao() {
		return KpiTemplateDetailsDao;
	}

	public void setKpiTemplateDetailsDao(KpiTemplateDetailsDao KpiTemplateDetailsDao) {
		this.KpiTemplateDetailsDao = KpiTemplateDetailsDao;
	}

}
