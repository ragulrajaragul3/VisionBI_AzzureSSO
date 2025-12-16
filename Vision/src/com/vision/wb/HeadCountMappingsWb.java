package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.HeadCountMappingsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.HeadCountMappingsVb;
import com.vision.vb.ReviewResultVb;

public class HeadCountMappingsWb extends AbstractWorkerBean<HeadCountMappingsVb>{
	
	private HeadCountMappingsDao headCountMappingsDao;
	public static Logger logger = Logger.getLogger(HeadCountMappingsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(37);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(38);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("HEADCOUNT_MAPPINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<HeadCountMappingsVb> approvedCollection, List<HeadCountMappingsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lHeadCountType = new ReviewResultVb(rsb.getString("headcountType"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getHeadcountType()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getHeadcountType()));
		lResult.add(lHeadCountType); 
		ReviewResultVb lJobGroup = new ReviewResultVb(rsb.getString("jobGroup"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getJobGroup()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getJobGroup()));
		lResult.add(lJobGroup);
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlLine(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlLine());
		lResult.add(lMrlLine);
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlLine(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlLine());
		lResult.add(lFrlLine); 
		ReviewResultVb lHeadCountMappingsStatus = new ReviewResultVb(rsb.getString("status"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getHeadcountMappingsStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getHeadcountMappingsStatus()));
		lResult.add(lHeadCountMappingsStatus);   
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
	protected void setVerifReqDeleteType(HeadCountMappingsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("HEADCOUNT_MAPPINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(HeadCountMappingsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setHeadcountMappingsStatusNt(1);
		vObject.setHeadcountTypeNt(37);
		vObject.setJobGroupNt(38);
	}
	public HeadCountMappingsDao getHeadCountMappingsDao() {
		return headCountMappingsDao;
	}
	public void setHeadCountMappingsDao(HeadCountMappingsDao headCountMappingsDao) {
		this.headCountMappingsDao = headCountMappingsDao;
	}
	@Override
	protected AbstractDao<HeadCountMappingsVb> getScreenDao() {
		return headCountMappingsDao;
	}
}