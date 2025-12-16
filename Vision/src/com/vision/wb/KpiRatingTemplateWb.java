package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.KpiRatingTemplateDao;
import com.vision.dao.KpiTemplateDetailsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.KpiRatingTemplateVb;
import com.vision.vb.LeBookOffsetsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class KpiRatingTemplateWb extends AbstractDynaWorkerBean<com.vision.vb.KpiRatingTemplateVb> {
	
	
	public static Logger logger = Logger.getLogger(KpiRatingTemplateWb.class);
	private KpiRatingTemplateDao kpiRatingTemplateDao;
	private KpiTemplateDetailsDao kpiTemplateDetailsDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("KPI_RATING_TEMPLATE");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<KpiRatingTemplateVb> getScreenDao() {
		return kpiRatingTemplateDao;
	}
	@Override
	protected void setAtNtValues(KpiRatingTemplateVb vObject) {
		vObject.setRecordIndicatorNt(7);
		vObject.setRtStatusNt(1);
		if(vObject.getTarget() != null)
			vObject.setTarget(vObject.getTarget().replaceAll(",", ""));
		if(vObject.getKpiTemplateDetails()!= null){
			for(KpiTemplateDetailsVb kpiTemplateDetailsVb: vObject.getKpiTemplateDetails()){
				kpiTemplateDetailsVb.setRecordIndicatorNt(7);
				kpiTemplateDetailsVb.setRtDetailStatusNt(1);
			}
		}
		
	}
	public ExceptionCode getQueryResults(KpiRatingTemplateVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<KpiRatingTemplateVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()  && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			KpiTemplateDetailsVb templatedetailsVb = new KpiTemplateDetailsVb();
			templatedetailsVb.setMaxRecords(25);
			templatedetailsVb.setTotalRows(vObject.getTotalRows());
			templatedetailsVb.setCurrentPage(vObject.getCurrentPage());
			templatedetailsVb.setTemplateId(vObject.getTemplateId());
			templatedetailsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<KpiTemplateDetailsVb> templatedetails = getKpiTemplateDetailsDao().getQueryResults(templatedetailsVb,1);
			KpiRatingTemplateVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(templatedetailsVb.getTotalRows());
			vObjectTemp.setCurrentPage(templatedetailsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getKpiTemplateDetailsDao().setPendingRecordCount(vObjectTemp);
			getKpiTemplateDetailsDao().setOffsetRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(templatedetails);
			return exceptionCode;
		}
	}
	
	@Override
	protected void setVerifReqDeleteType(KpiRatingTemplateVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("KPI_RATING_TEMPLATE");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}
	public ExceptionCode modifyRecord(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KpiRatingTemplateVb> deepCopy = new DeepCopy<KpiRatingTemplateVb>();
		KpiRatingTemplateVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doUpdateApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doUpdateRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiTemplateDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiTemplateDetails());
			return exceptionCode;
		}
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode insertRecord(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KpiRatingTemplateVb> deepCopy = new DeepCopy<KpiRatingTemplateVb>();
		KpiRatingTemplateVb clonedObject = null;
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}			
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiTemplateDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiTemplateDetails());
			return exceptionCode;
		}
	}
	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode deleteRecord(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KpiRatingTemplateVb> deepCopy = new DeepCopy<KpiRatingTemplateVb>();
		KpiRatingTemplateVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doDeleteRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiTemplateDetails());
			exceptionCode.setResponse(clonedObject.getKpiTemplateDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KpiRatingTemplateVb> deepCopy = new DeepCopy<KpiRatingTemplateVb>();
		KpiRatingTemplateVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiTemplateDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiTemplateDetails());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KpiRatingTemplateVb> deepCopy = new DeepCopy<KpiRatingTemplateVb>();
		KpiRatingTemplateVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiTemplateDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiTemplateDetails());
			return exceptionCode;
		}
	}
	public List<ReviewResultVb> reviewRecordChild(KpiTemplateDetailsVb vObject){
		try{
			List<KpiTemplateDetailsVb> approvedCollection = getKpiTemplateDetailsDao().getQueryResultsForReview(vObject,1);
			List<KpiTemplateDetailsVb> pendingCollection = getKpiTemplateDetailsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	protected List<ReviewResultVb> transformToReviewResults(List<KpiRatingTemplateVb> approvedCollection, List<KpiRatingTemplateVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lTemplateId = new ReviewResultVb(rsb.getString("ratingTemplateId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateId());
		lResult.add(lTemplateId);
		ReviewResultVb lRatingTemplateDesc = new ReviewResultVb(rsb.getString("description"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateIdDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateIdDesc());
		lResult.add(lRatingTemplateDesc);
		ReviewResultVb lRatingType = new ReviewResultVb(rsb.getString("ratingType"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRatingType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRatingType());
		lResult.add(lRatingType);
		ReviewResultVb lRtStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRtStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRtStatus()));
		lResult.add(lRtStatus);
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
	private List<ReviewResultVb> transformToReviewResultsChild(List<KpiTemplateDetailsVb> approvedCollection, List<KpiTemplateDetailsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getKpiTemplateDetailsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getKpiTemplateDetailsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lTemplateId = new ReviewResultVb(rsb.getString("ratingTemplateId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateId());
		lResult.add(lTemplateId);
		ReviewResultVb lSequence= new ReviewResultVb(rsb.getString("sequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSequence());
		lResult.add(lSequence);
		ReviewResultVb lCaption= new ReviewResultVb(rsb.getString("ratingCaption"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCaption(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCaption());
		lResult.add(lCaption);
		ReviewResultVb lValue= new ReviewResultVb(rsb.getString("ratingResult"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getValue());
		lResult.add(lValue);
		ReviewResultVb lRatingFrom= new ReviewResultVb(rsb.getString("ratingFrom"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRatingFrom(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRatingFrom());
		lResult.add(lRatingFrom);
		ReviewResultVb lRatingTo= new ReviewResultVb(rsb.getString("ratingTo"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRatingTo(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRatingTo());
		lResult.add(lRatingTo);
		ReviewResultVb lRtStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getRtDetailStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getRtDetailStatus()));
		lResult.add(lRtStatus);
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
	public KpiRatingTemplateDao getKpiRatingTemplateDao() {
		return kpiRatingTemplateDao;
	}

	public void setKpiRatingTemplateDao(KpiRatingTemplateDao kpiRatingTemplateDao) {
		this.kpiRatingTemplateDao = kpiRatingTemplateDao;
	}

	public KpiTemplateDetailsDao getKpiTemplateDetailsDao() {
		return kpiTemplateDetailsDao;
	}

	public void setKpiTemplateDetailsDao(KpiTemplateDetailsDao kpiTemplateDetailsDao) {
		this.kpiTemplateDetailsDao = kpiTemplateDetailsDao;
	}
}
