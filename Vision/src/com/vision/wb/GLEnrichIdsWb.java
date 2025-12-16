package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.GLEnrichIdsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.GLEnrichIdsVb;
import com.vision.vb.ReviewResultVb;

public class GLEnrichIdsWb extends AbstractWorkerBean<GLEnrichIdsVb>{
	
	private GLEnrichIdsDao glEnrichIdsDao;
	public static Logger logger = Logger.getLogger(GLEnrichIdsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(52);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("GL_ENRICH_IDS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<GLEnrichIdsVb> approvedCollection, List<GLEnrichIdsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);
		ReviewResultVb lGlEnrichIdDescription = new ReviewResultVb(rsb.getString("glEnrichDescription"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichDescription(),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichDescription());
		lResult.add(lGlEnrichIdDescription); 
		ReviewResultVb lGlEnrichType = new ReviewResultVb(rsb.getString("glEnrichType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getGlEnrichType()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getGlEnrichType()));
		lResult.add(lGlEnrichType);  
		ReviewResultVb lGLEnrichIdsStatus = new ReviewResultVb(rsb.getString("glEnrichStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getGlEnrichStatus()),
		        (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getGlEnrichStatus()));
		lResult.add(lGLEnrichIdsStatus);   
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
	protected void setVerifReqDeleteType(GLEnrichIdsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("GL_ENRICH_IDS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(GLEnrichIdsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setGlEnrichStatusNt(1);
		vObject.setGlEnrichTypeNt(52);
		
	}
	public GLEnrichIdsDao getGlEnrichIdsDao() {
		return glEnrichIdsDao;
	}
	public void setGlEnrichIdsDao(GLEnrichIdsDao glEnrichIdsDao) {
		this.glEnrichIdsDao = glEnrichIdsDao;
	}
	@Override
	protected AbstractDao<GLEnrichIdsVb> getScreenDao() {
		return glEnrichIdsDao;
	}
}