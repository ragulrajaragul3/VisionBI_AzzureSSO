package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.MgtRemapsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.MgtRemapsVb;
import com.vision.vb.ReviewResultVb;

public class MgtRemapsWb extends AbstractDynaWorkerBean<MgtRemapsVb>{
	private MgtRemapsDao mgtRemapsDao;
	public static Logger logger = Logger.getLogger(MgtRemapsWb.class);

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("MGT_REMAPS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<MgtRemapsVb> approvedCollection, List<MgtRemapsVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lYear);
		ReviewResultVb lOldMgtReference = new ReviewResultVb(rsb.getString("oldMgtReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOldMgtReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOldMgtReference());
		lResult.add(lOldMgtReference);
		ReviewResultVb lNewMgtReference = new ReviewResultVb(rsb.getString("newMgtReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewMgtReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewMgtReference());
		lResult.add(lNewMgtReference);
		ReviewResultVb lPostedFlag = new ReviewResultVb(rsb.getString("postedFlag"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPostedFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getPostedFlag())?"Yes":"No"));
		lResult.add(lPostedFlag);
		ReviewResultVb lPostedDate = new ReviewResultVb(rsb.getString("postedDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPostedDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPostedDate());
		lResult.add(lPostedDate);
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
	public MgtRemapsDao getMgtRemapsDao() {
		return mgtRemapsDao;
	}
	public void setMgtRemapsDao(MgtRemapsDao mgtRemapsDao) {
		this.mgtRemapsDao = mgtRemapsDao;
	}
	@Override
	protected void setAtNtValues(MgtRemapsVb vObject) {
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected AbstractDao<MgtRemapsVb> getScreenDao() {
		return mgtRemapsDao;
	}
	@Override
	protected void setVerifReqDeleteType(MgtRemapsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("MGT_REMAPS");
		vObject.setStaticDelete(false);
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
}