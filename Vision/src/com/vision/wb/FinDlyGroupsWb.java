package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinDlyGroupSelectionDao;
import com.vision.dao.FinDlyGroupsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.FinDlyGroupSelectionVb;
import com.vision.vb.FinDlyGroupsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class FinDlyGroupsWb extends AbstractDynaWorkerBean<com.vision.vb.FinDlyGroupsVb> {
	public static Logger logger = Logger.getLogger(FinDlyGroupsWb.class);
	private FinDlyGroupsDao finDlyGroupsDao;
	private FinDlyGroupSelectionDao finDlyGroupSelectionDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(28);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(54);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(401);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_DLY_GROUPS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<FinDlyGroupsVb> getScreenDao() {
		return finDlyGroupsDao;
	}

	@Override
	protected void setAtNtValues(FinDlyGroupsVb vObject) {
		vObject.setAggregationTypeAt(28);
		vObject.setProcessTypeNt(54);
		vObject.setPostedStatusAt(401);
		vObject.setFinDlyGroupStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		if(vObject.getFinDlyGrpSelection() != null){
			for(FinDlyGroupSelectionVb finDlyGroupSelectionVb: vObject.getFinDlyGrpSelection()){
				finDlyGroupSelectionVb.setFinDlyGroupSelectionStatusNt(1);
				finDlyGroupSelectionVb.setRecordIndicatorNt(7);
			}
		}
		
	}
	@Override
	public ExceptionCode getQueryResults(FinDlyGroupsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<FinDlyGroupsVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()  && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			FinDlyGroupSelectionVb offsetsVb = new FinDlyGroupSelectionVb();
			offsetsVb.setTotalRows(vObject.getTotalRows());
			offsetsVb.setCurrentPage(vObject.getCurrentPage());
			offsetsVb.setCountry(vObject.getCountry());
			offsetsVb.setLeBook(vObject.getLeBook());
			offsetsVb.setGroupReference(vObject.getGroupReference());
			offsetsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<FinDlyGroupSelectionVb> offsets = getFinDlyGroupSelectionDao().getQueryResults(offsetsVb,1);
			FinDlyGroupsVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(offsetsVb.getTotalRows());
			vObjectTemp.setCurrentPage(offsetsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getFinDlyGroupSelectionDao().setPendingRecordCount(vObjectTemp);
			getFinDlyGroupSelectionDao().setFinDlyGrpSelectionRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(offsets);
			return exceptionCode;
		}
	}
	@Override
	protected void setVerifReqDeleteType(FinDlyGroupsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FIN_DLY_GROUPS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinDlyGroupsVb> deepCopy = new DeepCopy<FinDlyGroupsVb>();
		FinDlyGroupsVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getFinDlyGrpSelection());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFinDlyGrpSelection());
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
	public ExceptionCode insertRecord(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinDlyGroupsVb> deepCopy = new DeepCopy<FinDlyGroupsVb>();
		FinDlyGroupsVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getFinDlyGrpSelection());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFinDlyGrpSelection());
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
	public ExceptionCode deleteRecord(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinDlyGroupsVb> deepCopy = new DeepCopy<FinDlyGroupsVb>();
		FinDlyGroupsVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getFinDlyGrpSelection());
			exceptionCode.setResponse(clonedObject.getFinDlyGrpSelection());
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
	public ExceptionCode approve(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinDlyGroupsVb> deepCopy = new DeepCopy<FinDlyGroupsVb>();
		FinDlyGroupsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFinDlyGrpSelection());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFinDlyGrpSelection());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(FinDlyGroupsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinDlyGroupsVb> deepCopy = new DeepCopy<FinDlyGroupsVb>();
		FinDlyGroupsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFinDlyGrpSelection());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFinDlyGrpSelection());
			return exceptionCode;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FinDlyGroupsVb> approvedCollection, List<FinDlyGroupsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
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
		ReviewResultVb lGroupReference = new ReviewResultVb(rsb.getString("groupReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGroupReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGroupReference());
		lResult.add(lGroupReference);
		ReviewResultVb lPostedStatus = new ReviewResultVb(rsb.getString("postedStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getPostedStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getPostedStatus()));
		lResult.add(lPostedStatus);
		ReviewResultVb lAggregationType = new ReviewResultVb(rsb.getString("aggregationType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getAggregationType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getAggregationType()));
		lResult.add(lAggregationType);
		ReviewResultVb lProcessType = new ReviewResultVb(rsb.getString("processType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getProcessType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getProcessType()));
		lResult.add(lProcessType);
		ReviewResultVb lApplyFmbAvg = new ReviewResultVb(rsb.getString("applyFmbAvg"),"Y".equalsIgnoreCase(pendingCollection.get(0).getApplyFmbAvg())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getApplyFmbAvg())?"Yes":"No"));
		lResult.add(lApplyFmbAvg);
		ReviewResultVb lNewContractId = new ReviewResultVb(rsb.getString("newContractId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewContractId());
		lResult.add(lNewContractId);
		ReviewResultVb lNewCustomerId = new ReviewResultVb(rsb.getString("newCustomerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewCustomerId());
		lResult.add(lNewCustomerId);
		ReviewResultVb lNewOuc = new ReviewResultVb(rsb.getString("newOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNewOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNewOuc());
		lResult.add(lNewOuc);
		ReviewResultVb lAvgBsGl = new ReviewResultVb(rsb.getString("avgBSGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAvgBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAvgBsGl());
		lResult.add(lAvgBsGl);
		ReviewResultVb lLeBStatus = new ReviewResultVb(rsb.getString("status"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFinDlyGroupStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFinDlyGroupStatus()));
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

	public FinDlyGroupsDao getFinDlyGroupsDao() {
		return finDlyGroupsDao;
	}

	public void setFinDlyGroupsDao(FinDlyGroupsDao finDlyGroupsDao) {
		this.finDlyGroupsDao = finDlyGroupsDao;
	}

	public FinDlyGroupSelectionDao getFinDlyGroupSelectionDao() {
		return finDlyGroupSelectionDao;
	}

	public void setFinDlyGroupSelectionDao(
			FinDlyGroupSelectionDao finDlyGroupSelectionDao) {
		this.finDlyGroupSelectionDao = finDlyGroupSelectionDao;
	}
	public List<ReviewResultVb> reviewRecordChild(FinDlyGroupSelectionVb vObject){
		try{
			List<FinDlyGroupSelectionVb> approvedCollection = getFinDlyGroupSelectionDao().getQueryResultsForReview(vObject,1);
			List<FinDlyGroupSelectionVb> pendingCollection = getFinDlyGroupSelectionDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	private List<ReviewResultVb> transformToReviewResultsChild(List<FinDlyGroupSelectionVb> approvedCollection, List<FinDlyGroupSelectionVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFinDlyGroupSelectionDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFinDlyGroupSelectionDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lGroupReference = new ReviewResultVb(rsb.getString("groupReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGroupReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGroupReference());
		lResult.add(lGroupReference);
		ReviewResultVb lSelectionSequence = new ReviewResultVb(rsb.getString("sequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSelectionSequence() == -1?"":String.valueOf(pendingCollection.get(0).getSelectionSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSelectionSequence() == -1?"":String.valueOf(approvedCollection.get(0).getSelectionSequence()));
		lResult.add(lSelectionSequence);
		ReviewResultVb lContractId = new ReviewResultVb(rsb.getString("contractId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		ReviewResultVb lCustomerId = new ReviewResultVb(rsb.getString("customerId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lBsGl = new ReviewResultVb(rsb.getString("bsGl"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGl());
		lResult.add(lBsGl);
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);
		ReviewResultVb lVisionOuc = new ReviewResultVb(rsb.getString("visionOuc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lOfficeAccount = new ReviewResultVb(rsb.getString("officeAccount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOfficeAccount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOfficeAccount());
		lResult.add(lOfficeAccount);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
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
}
