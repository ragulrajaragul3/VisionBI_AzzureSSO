package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.ADFDependenciesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.ADFDependenciesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ReviewResultVb;


public class ADFDependenciesWb extends AbstractWorkerBean<ADFDependenciesVb>{
	
	private ADFDependenciesDao adfDependenciesDao;
	public ADFDependenciesDao getAdfDependenciesDao() {
		return adfDependenciesDao;
	}
	public void setAdfDependenciesDao(ADFDependenciesDao adfDependenciesDao) {
		this.adfDependenciesDao = adfDependenciesDao;
	}
	/*public ADFDependenciesDao getAdfDependenciesDao() {
		return adfDependenciesDao;
	}
	public void setAdfDependenciesDao(ADFDependenciesDao adfDependenciesDao) {
		this.adfDependenciesDao = adfDependenciesDao;
	}*/
	public static Logger logger = Logger.getLogger(ADFDependenciesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(209);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(208);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ADF_DEPENDENCIES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<ADFDependenciesVb> approvedCollection, List<ADFDependenciesVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lErrorCode = new ReviewResultVb(rsb.getString("templateName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateName());
		lResult.add(lErrorCode);
		ReviewResultVb lErrorDesc = new ReviewResultVb(rsb.getString("dependentTemplate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDependentTemplate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDependentTemplate());
		lResult.add(lErrorDesc);
		
		ReviewResultVb lWaitTime = new ReviewResultVb(rsb.getString("waitTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getWaitTime(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getWaitTime());
		lResult.add(lWaitTime);
/*		ReviewResultVb lErrorType = new ReviewResultVb(rsb.getString("errorType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getErrorType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getErrorType()));
		lResult.add(lErrorType);*/
	
		ReviewResultVb lAdfDepStatus = new ReviewResultVb(rsb.getString("adfDependencyStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAdfDepStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAdfDepStatus()));
		lResult.add(lAdfDepStatus);
		ReviewResultVb lDependencyType = new ReviewResultVb(rsb.getString("dependencyType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), pendingCollection.get(0).getDependencyType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), approvedCollection.get(0).getDependencyType()));
		lResult.add(lDependencyType);
		ReviewResultVb lErrorType = new ReviewResultVb(rsb.getString("errorType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), pendingCollection.get(0).getErrorType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), approvedCollection.get(0).getErrorType()));
		lResult.add(lErrorType);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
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
	protected void setVerifReqDeleteType(ADFDependenciesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ADF_DEPENDENCIES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	
	@Override
	protected void setAtNtValues(ADFDependenciesVb vObject){
		vObject.setAdfDepStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setDependencyTypeAt(209);
		vObject.setErrorTypeAt(208);

		
	}
	@Override
	protected AbstractDao<ADFDependenciesVb> getScreenDao() {
		return adfDependenciesDao;
	}
}