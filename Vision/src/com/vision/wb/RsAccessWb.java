package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.RsAccessDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.RsAccessVb;
import com.vision.vb.ReviewResultVb;

public class RsAccessWb extends AbstractDynaWorkerBean<RsAccessVb>{
	private RsAccessDao rsAccessDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getRsAccessDao().getReportCategory();
			arrListLocal.add(collTemp);
			collTemp = getRsAccessDao().getCategorySubCategory();
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(2);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("RS_ACCESS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	protected List<ReviewResultVb> transformToReviewResults(List<RsAccessVb> approvedCollection, List<RsAccessVb> pendingCollection) {	
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lUserGroup = new ReviewResultVb(rsb.getString("userGroup"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getUserGroup()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getUserGroup()));
		lResult.add(lUserGroup);
		ReviewResultVb lUserProfile = new ReviewResultVb(rsb.getString("userProfile"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),pendingCollection.get(0).getUserProfile()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),approvedCollection.get(0).getUserProfile()));
		lResult.add(lUserProfile);
		ReviewResultVb lReportCategory = new ReviewResultVb(rsb.getString("reportCategory"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getReportCategory()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getReportCategory()));
		lResult.add(lReportCategory);
		ReviewResultVb lSubCategory = new ReviewResultVb(rsb.getString("reportSubCategory"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getSubCategoryDescription((List<RsAccessVb>) collTemp.get(3),pendingCollection.get(0).getSubCategory()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getSubCategoryDescription((List<RsAccessVb>) collTemp.get(3),approvedCollection.get(0).getSubCategory()));
		lResult.add(lSubCategory);
		ReviewResultVb lReportId = new ReviewResultVb(rsb.getString("reportId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getReportDescription((List<RsAccessVb>) collTemp.get(3),pendingCollection.get(0).getReportId()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getReportDescription((List<RsAccessVb>) collTemp.get(3),approvedCollection.get(0).getReportId()));
		lResult.add(lReportId);
		ReviewResultVb lPrrofileStatus = new ReviewResultVb(rsb.getString("rsAccessStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRaStatus()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRaStatus()));
		lResult.add(lPrrofileStatus);  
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
	protected AbstractDao<RsAccessVb> getScreenDao() {
		// TODO Auto-generated method stub
		return rsAccessDao;
	}
	private String getSubCategoryDescription(List<RsAccessVb> alphaSubTabs, String alphaSubTab){
		for(RsAccessVb alphaSubTabVb:alphaSubTabs){
			if(alphaSubTabVb.getSubCategory().equalsIgnoreCase(alphaSubTab)) return alphaSubTabVb.getReportCategoryDesc();
		}
		return "Invalid";
	}
	private String getReportDescription(List<RsAccessVb> alphaSubTabs, String alphaSubTab){
		for(RsAccessVb alphaSubTabVb:alphaSubTabs){
			if(alphaSubTabVb.getReportId().equalsIgnoreCase(alphaSubTab)) return alphaSubTabVb.getReportIdDesc();
		}
		return "Invalid";
	}
	@Override
	protected void setAtNtValues(RsAccessVb vObject) {
		vObject.setReportCategoryAt(451);
		vObject.setSubCategoryAt(453);
		vObject.setRaStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setUserGroupAt(1);
		vObject.setUserProfileAt(2);		
	}

	@Override
	protected void setVerifReqDeleteType(RsAccessVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("RS_ACCESS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}

	public RsAccessDao getRsAccessDao() {
		return rsAccessDao;
	}

	public void setRsAccessDao(RsAccessDao rsAccessDao) {
		this.rsAccessDao = rsAccessDao;
	}
	@Override
	protected void doFormateData(RsAccessVb vObject){
		if("-1".equalsIgnoreCase(vObject.getReportId()))
			vObject.setReportId("");
	}
}	
