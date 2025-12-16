package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.MgtLineLevelsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.dao.MgtLineLevelsDao;
/**
 * @author B.Bala Satya Prakash
 *
 */
public class MgtLineLevelsWb extends AbstractWorkerBean<MgtLineLevelsVb>{
	private MgtLineLevelsDao mgtLineLevelsDao;
	public static Logger logger = Logger.getLogger(MgtLineLevelsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1); // Status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7); // Recprd Indicator
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("MGT_LINE_LEVELS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<MgtLineLevelsVb> approvedCollection, List<MgtLineLevelsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMgtLineLevel = new ReviewResultVb(rsb.getString("mgtLineLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevel());
		lResult.add(lMgtLineLevel);
		ReviewResultVb lMgtLineLevelsDesc = new ReviewResultVb(rsb.getString("mgtLineLevelDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevelDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevelDescription());
		lResult.add(lMgtLineLevelsDesc);
		ReviewResultVb lMgtLevelStatus = new ReviewResultVb(rsb.getString("mgtLevelStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getMgtLevelStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getMgtLevelStatus()));
		lResult.add(lMgtLevelStatus);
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
	@Override
	protected void setVerifReqDeleteType(MgtLineLevelsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("MGT_LINE_LEVELS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}	
	
	public MgtLineLevelsDao getMgtLineLevelsDao() {
		return mgtLineLevelsDao;
	}
	public void setMgtLineLevelsDao(MgtLineLevelsDao mgtLineLevelsDao) {
		this.mgtLineLevelsDao = mgtLineLevelsDao;
	}
	@Override
	protected void setAtNtValues(MgtLineLevelsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setMgtLevelStatusNt(1);
	}
	@Override
	protected AbstractDao<MgtLineLevelsVb> getScreenDao() {
		return mgtLineLevelsDao;
	}
}
