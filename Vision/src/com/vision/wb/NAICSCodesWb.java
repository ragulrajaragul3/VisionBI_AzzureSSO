package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.NAICSCodesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.NAICSCodesVb;
import com.vision.vb.ReviewResultVb;

public class NAICSCodesWb extends AbstractWorkerBean<NAICSCodesVb> {

	private NAICSCodesDao naicsCodesDao;
	public static Logger logger = Logger.getLogger(NAICSCodesWb.class);
	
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
	protected List<ReviewResultVb> transformToReviewResults(List<NAICSCodesVb> approvedCollection, List<NAICSCodesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lNaicsCode = new ReviewResultVb(rsb.getString("naicsCode"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNaicsCode(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNaicsCode());
		lResult.add(lNaicsCode);
		ReviewResultVb lNaicsCodeDescription = new ReviewResultVb(rsb.getString("naicsDescription"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNaicsDescription(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNaicsDescription());
		lResult.add(lNaicsCodeDescription); 
		ReviewResultVb lManagementIndustryCode = new ReviewResultVb(rsb.getString("managementIndustryCode"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getManagementIndustryCode()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getManagementIndustryCode()));
		lResult.add(lManagementIndustryCode); 
		ReviewResultVb lNaicsAttribute1 = new ReviewResultVb(rsb.getString("naicsAttribute1"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getNaicsAttribute1()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getNaicsAttribute1()));
		lResult.add(lNaicsAttribute1);
		ReviewResultVb lNaicsAttribute2 = new ReviewResultVb(rsb.getString("naicsAttribute2"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getNaicsAttribute2()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getNaicsAttribute2()));
		lResult.add(lNaicsAttribute2); 
		ReviewResultVb lNaicsStatus = new ReviewResultVb(rsb.getString("naicsStatus"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getNaicsStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getNaicsStatus()));
		lResult.add(lNaicsStatus);   
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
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
	protected void setVerifReqDeleteType(NAICSCodesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("NAICS_CODES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public NAICSCodesDao getNaicsCodesDao() {
		return naicsCodesDao;
	}
	public void setNaicsCodesDao(NAICSCodesDao naicsCodesDao) {
		this.naicsCodesDao = naicsCodesDao;
	}
	@Override
	protected void setAtNtValues(NAICSCodesVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setNaicsStatusNt(1);
		vObject.setManagementIndustryCodeNt(14);
		vObject.setNaicsAttribute1At(16);
		vObject.setNaicsAttribute2At(17);
	}
	@Override
	protected AbstractDao<NAICSCodesVb> getScreenDao() {
		return naicsCodesDao;
	}
}