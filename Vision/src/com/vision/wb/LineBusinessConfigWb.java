package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.LineBusinessConfigDao;
import com.vision.dao.LineBusinessConfigDetDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.LineBusinessConfigVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class LineBusinessConfigWb extends AbstractWorkerBean<LineBusinessConfigVb>{
	private LineBusinessConfigDao lineBusinessConfigDao;
	private LineBusinessConfigDetDao lineBusinessConfigDetDao;
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			List<AlphaSubTabVb> listProduct = getLineBusinessConfigDao().getProductLevel1();
			arrListLocal.add(listProduct);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351);
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LINE_BUSINESS_CONFIG");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected void setAtNtValues(LineBusinessConfigVb vObject) {
		vObject.setLineBusConfigStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setSourceIdNt(23);
		vObject.setTransactionChannelAt(251);
		vObject.setRecurringFrequencyAt(351);
		if("1".equalsIgnoreCase(vObject.getProcessingType())){
			vObject.setRecurringFrequency("");
		}
		if("-1".equalsIgnoreCase(vObject.getRecurringFrequency())){
			vObject.setRecurringFrequency("");
		}
				
/*		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			lObject.setRecordIndicatorNt(7);
			lObject.setLineBusinessDetStatusNt(1);
		}*/
	}

	@Override
	protected void setVerifReqDeleteType(LineBusinessConfigVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LINE_BUSINESS_CONFIG");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}	
	@Override
	protected AbstractDao<LineBusinessConfigVb> getScreenDao() {
		return lineBusinessConfigDao;
	}

	public LineBusinessConfigDao getLineBusinessConfigDao() {
		return lineBusinessConfigDao;
	}

	public void setLineBusinessConfigDao(LineBusinessConfigDao lineBusinessConfigDao) {
		this.lineBusinessConfigDao = lineBusinessConfigDao;
	}

	public LineBusinessConfigDetDao getLineBusinessConfigDetDao() {
		return lineBusinessConfigDetDao;
	}

	public void setLineBusinessConfigDetDao(
			LineBusinessConfigDetDao lineBusinessConfigDetDao) {
		this.lineBusinessConfigDetDao = lineBusinessConfigDetDao;
	}
	/*@Override
	public ExceptionCode getQueryResults(LineBusinessConfigVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<LineBusinessConfigVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()  && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			LineBusinessConfigDetVb offsetsVb = new LineBusinessConfigDetVb();
			offsetsVb.setTotalRows(vObject.getTotalRows());
			offsetsVb.setCurrentPage(vObject.getCurrentPage());
			offsetsVb.setCountry(vObject.getCountry());
			offsetsVb.setLeBook(vObject.getLeBook());
			offsetsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<LineBusinessConfigDetVb> offsets = getLineBusinessConfigDetDao().getQueryResults(offsetsVb,1);
			LineBusinessConfigVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(offsetsVb.getTotalRows());
			vObjectTemp.setCurrentPage(offsetsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getLineBusinessConfigDetDao().setPendingRecordCount(vObjectTemp);
			getLineBusinessConfigDetDao().setOffsetRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(offsets);
			return exceptionCode;
		}
	}
	*//**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 *//*
	public ExceptionCode modifyRecord(LineBusinessConfigVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LineBusinessConfigVb> deepCopy = new DeepCopy<LineBusinessConfigVb>();
		LineBusinessConfigVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getDetailsList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getDetailsList());
			return exceptionCode;
		}
	}
	*//**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 *//*
	@Override
	public ExceptionCode insertRecord(LineBusinessConfigVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LineBusinessConfigVb> deepCopy = new DeepCopy<LineBusinessConfigVb>();
		LineBusinessConfigVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getDetailsList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getDetailsList());
			return exceptionCode;
		}
	}
	*//**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 *//*
	@Override
	public ExceptionCode deleteRecord(LineBusinessConfigVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LineBusinessConfigVb> deepCopy = new DeepCopy<LineBusinessConfigVb>();
		LineBusinessConfigVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getDetailsList());
			exceptionCode.setResponse(clonedObject.getDetailsList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getDetailsList());
			return exceptionCode;
		}
	}
	*//**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 *//*
	public ExceptionCode approve(LineBusinessConfigVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LineBusinessConfigVb> deepCopy = new DeepCopy<LineBusinessConfigVb>();
		LineBusinessConfigVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getDetailsList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getDetailsList());
			return exceptionCode;
		}
	}
	*//**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 *//*
	public ExceptionCode reject(LineBusinessConfigVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LineBusinessConfigVb> deepCopy = new DeepCopy<LineBusinessConfigVb>();
		LineBusinessConfigVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getDetailsList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getDetailsList());
			return exceptionCode;
		}
	}
	public List<ReviewResultVb> reviewRecordChild(LineBusinessConfigDetVb vObject){
		try{
			List<LineBusinessConfigDetVb> approvedCollection = getLineBusinessConfigDetDao().getQueryResultsForReview(vObject,1);
			List<LineBusinessConfigDetVb> pendingCollection = getLineBusinessConfigDetDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}*/
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<LineBusinessConfigVb> approvedCollection, List<LineBusinessConfigVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lAmountStart2 = new ReviewResultVb(rsb.getString("incomeLineId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIncomeLineId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIncomeLineId());
		lResult.add(lAmountStart2);
		ReviewResultVb lAmountStart3 = new ReviewResultVb(rsb.getString("description"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIncomeLineIdDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIncomeLineIdDescription());
		lResult.add(lAmountStart3);
		ReviewResultVb lAmountStart5 = new ReviewResultVb(rsb.getString("currency"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrecny(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrecny());
		lResult.add(lAmountStart5);		
		ReviewResultVb lProductAttrLevel = new ReviewResultVb(rsb.getString("productGroup"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getProductGroup()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getProductGroup()));
		lResult.add(lProductAttrLevel);		
		ReviewResultVb lAmountStart1 = new ReviewResultVb(rsb.getString("productCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCode());
		lResult.add(lAmountStart1);		
		ReviewResultVb lSourceId = new ReviewResultVb(rsb.getString("sourceId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(3),Integer.parseInt(pendingCollection.get(0).getSourceId())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>)collTemp.get(3),Integer.parseInt(approvedCollection.get(0).getSourceId())));
		lResult.add(lSourceId);
		ReviewResultVb lTransactionChannel = new ReviewResultVb(rsb.getString("TransactionChannel"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getTransactionChannel()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getTransactionChannel()));
		lResult.add(lTransactionChannel);
		ReviewResultVb lMinDepositTerm = new ReviewResultVb(rsb.getString("lineType"),(pendingCollection == null || pendingCollection.isEmpty())?"":("I".equalsIgnoreCase(pendingCollection.get(0).getLineType())?rsb.getString("income"):rsb.getString("expenses")),
				(approvedCollection == null || approvedCollection.isEmpty())?"":("I".equalsIgnoreCase(approvedCollection.get(0).getLineType())?rsb.getString("income"):rsb.getString("expenses")));
		lResult.add(lMinDepositTerm);
		ReviewResultVb lMinDepositTerm1 = new ReviewResultVb(rsb.getString("processingType"),(pendingCollection == null || pendingCollection.isEmpty())?"":("1".equalsIgnoreCase(pendingCollection.get(0).getProcessingType())?rsb.getString("oneTime"):rsb.getString("recurring")),
				(approvedCollection == null || approvedCollection.isEmpty())?"":("1".equalsIgnoreCase(approvedCollection.get(0).getProcessingType())?rsb.getString("oneTime"):rsb.getString("recurring")));
		lResult.add(lMinDepositTerm1);	
		ReviewResultVb lTransactionChannel1 = new ReviewResultVb(rsb.getString("recurringFrequency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getRecurringFrequency()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getRecurringFrequency()));
			lResult.add(lTransactionChannel1);		
		ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("nextProcessingDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNextProcessDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNextProcessDate());
		lResult.add(lLegalVehicle);
		ReviewResultVb lAmountStart6 = new ReviewResultVb(rsb.getString("transactionQuery"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionQuery(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionQuery());
		lResult.add(lAmountStart6);
		ReviewResultVb lLeBStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLineBusConfigStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLineBusConfigStatus()));
		lResult.add(lLeBStatus);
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
	/*private List<ReviewResultVb> transformToReviewResultsChild(List<LineBusinessConfigDetVb> approvedCollection, List<LineBusinessConfigDetVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null)
			getLineBusinessConfigDetDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getLineBusinessConfigDetDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lAmountStart2 = new ReviewResultVb(rsb.getString("incomeLineId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIncomeLineId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIncomeLineId());
		lResult.add(lAmountStart2);
		ReviewResultVb lAmountStart3 = new ReviewResultVb(rsb.getString("feesId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFeesId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFeesId());
		lResult.add(lAmountStart3);		
		ReviewResultVb lLeBStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLineBusinessDetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLineBusinessDetStatus()));
		lResult.add(lLeBStatus);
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
	}*/	
}