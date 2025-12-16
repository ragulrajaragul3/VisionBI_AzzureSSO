package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationFAmountsDao;
import com.vision.dao.AllocationFaChangesDao;
import com.vision.dao.AllocationFixedAmountsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationFAChangeVb;
import com.vision.vb.AllocationFixedAmountsVb;
import com.vision.vb.AllocationKeyChangesVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AllocationFixedAmountsWb extends AbstractWorkerBean<AllocationControlsVb>{
	private AllocationFixedAmountsDao allocationFixedAmountsDao;
	private AllocationFaChangesDao allocationFaChangesDao;
	private AllocationFAmountsDao allocationFAmountsDao;
	public static Logger logger = Logger.getLogger(AllocationFixedAmountsWb.class);
	public ArrayList getFixedAmountPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public void clearFaSessionValues(){
		clearDataFromPgnForUser();
	}
	private void clearDataFromPgnForUser() {
		try {
			AllocationFixedAmountsVb vobFaVb= new AllocationFixedAmountsVb();
			AllocationFAChangeVb vobjFaChangeVb = new AllocationFAChangeVb();
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vobFaVb.setActionId("SC"+currentUserId);
			vobjFaChangeVb.setActionId("SC"+currentUserId);
			getAllocationFixedAmountsDao().deletePgnRecord(vobFaVb);
			getAllocationFaChangesDao().deletePgnRecord(vobjFaChangeVb);
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	@Override
	protected AbstractDao<AllocationControlsVb> getScreenDao() {
		return allocationFAmountsDao;
	}

	@Override
	protected void setAtNtValues(AllocationControlsVb object) {
		for(AllocationFixedAmountsVb fAmountVb : object.getAllocationFixedAmountList()){
			fAmountVb.setFixedAmountStatusNt(1);
			fAmountVb.setRecordIndicatorNt(7);
			fAmountVb.setVisionSbuAt(3);
			if("-1".equalsIgnoreCase(fAmountVb.getVisionSbu())) fAmountVb.setVisionSbu("NA");
		}
		for(AllocationFAChangeVb faChangeVb :object.getAllocationFAChangesList()){
			faChangeVb.setFaChangeStatusNt(1);
			faChangeVb.setRecordIndicatorNt(7);
			faChangeVb.setDataSourceAt(10);
			faChangeVb.setVisionSbuAt(3);
			if("-1".equalsIgnoreCase(faChangeVb.getVisionSbu())) faChangeVb.setVisionSbu("NA");
		}
	}
	@Override
	protected void doFormateData(AllocationControlsVb object){
		for(AllocationFixedAmountsVb fAmountVb : object.getAllocationFixedAmountList()){
			if(ValidationUtil.isValid(fAmountVb.getFixedAmount())){
				fAmountVb.setFixedAmount(fAmountVb.getFixedAmount().replaceAll(",", ""));
			}
		}
		for(AllocationFAChangeVb faChangeVb :object.getAllocationFAChangesList()){
			if(ValidationUtil.isValid(faChangeVb.getFixedAmount())){
				faChangeVb.setFixedAmount(faChangeVb.getFixedAmount().replaceAll(",", ""));
			}
		}
	}
	@Override
	protected void setVerifReqDeleteType(AllocationControlsVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public ExceptionCode getQueryResults(AllocationControlsVb vObject){
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		ArrayList lResult = new ArrayList();
		AllocationFixedAmountsVb oucTempVb = vObject.getAllocationFixedAmountList().get(0);
		oucTempVb.setMaxRecords(50);
		oucTempVb.setYear(vObject.getYear());
		oucTempVb.setAllocationSequence(vObject.getAllocationSequence());
		oucTempVb.setVerificationRequired(vObject.isVerificationRequired());
		oucTempVb.setActionId("SC"+currentUserId);
		List<AllocationFixedAmountsVb> collTempFixedAmtList = getAllocationFixedAmountsDao().getQueryResults(oucTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Fixed Amounts", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempFixedAmtList);
		List<AllocationFAChangeVb> collTempFAChangeList = new ArrayList<AllocationFAChangeVb>();
		lResult.add(collTempFAChangeList);		
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getQueryResultsForChanges(AllocationControlsVb vObject){
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		ArrayList lResult = new ArrayList();
		AllocationFixedAmountsVb oucTempVb = vObject.getAllocationFixedAmountList().get(0);
		oucTempVb.setMaxRecords(50);
		oucTempVb.setYear(vObject.getYear());
		oucTempVb.setAllocationSequence(vObject.getAllocationSequence());
		oucTempVb.setVerificationRequired(vObject.isVerificationRequired());
		oucTempVb.setActionId("SC"+currentUserId);
		List<AllocationFixedAmountsVb> collTempFixedAmtList = getAllocationFixedAmountsDao().getQueryResults(oucTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Fixed Amounts", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempFixedAmtList);
		AllocationFAChangeVb lineTempVb = vObject.getAllocationFAChangesList().get(0);
		lineTempVb.setMaxRecords(50);
		lineTempVb.setYear(vObject.getYear());
		lineTempVb.setAllocationSequence(vObject.getAllocationSequence());
		lineTempVb.setVerificationRequired(vObject.isVerificationRequired());
		lineTempVb.setActionId("SC"+currentUserId);
		List<AllocationFAChangeVb> collTempLines = getAllocationFaChangesDao().getQueryResults(lineTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Fixed Amounts", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempLines);
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getOucPaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired = updateRecordModifierOuc(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationFixedAmountsDao().insertPgnRecordsForUser((List<AllocationFixedAmountsVb>) vObject.getRequest(),actionId);
		AllocationFixedAmountsVb oucTempVb = lAllocationControlsVb.getAllocationFixedAmountList().get(0);
		oucTempVb.setMaxRecords(50);
		oucTempVb.setYear(lAllocationControlsVb.getYear());
		oucTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
		oucTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		oucTempVb.setActionId("SC"+currentUserId);
		List<AllocationFixedAmountsVb> collTempOucs = getAllocationFixedAmountsDao().getQueryResults(oucTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Fixed Amounts", Constants.SUCCESSFUL_OPERATION, "Query", "");
		lResult.remove(0);
		lResult.add(0, collTempOucs);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getLinePaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired =updateRecordModifierLine(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationFaChangesDao().insertPgnRecordsForUser((List<AllocationFAChangeVb>) vObject.getRequest(),actionId);			
		AllocationFAChangeVb lineTempVb = lAllocationControlsVb.getAllocationFAChangesList().get(0);
		lineTempVb.setMaxRecords(50);
		lineTempVb.setYear(lAllocationControlsVb.getYear());
		lineTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
		lineTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		lineTempVb.setActionId("SC"+currentUserId);
		List<AllocationFAChangeVb> collTempLines = getAllocationFaChangesDao().getQueryResults(lineTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Fixed Amounts", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.remove(1);
		lResult.add(1, collTempLines);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	private boolean updateRecordModifierOuc(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationFixedAmountsVb> lSessionOucs = (ArrayList<AllocationFixedAmountsVb>) lResult.get(0);		
		List<AllocationFixedAmountsVb> listACOUCs = (List<AllocationFixedAmountsVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACOUCs == null || listACOUCs.isEmpty()) return isUpdateRequired; 
		for(AllocationFixedAmountsVb lOucs :listACOUCs){
			if(lSessionOucs == null || lSessionOucs.isEmpty()){
				lOucs.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationFixedAmountsVb lOucSessionVb :lSessionOucs){
					if(compareKeyFields(lOucSessionVb,lOucs) && !compare(lOucSessionVb,lOucs)){
						lOucs.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lOucSessionVb,lOucs)){
						lOucs.setRecordModified(false);
						break;
					}
				}
			}
			if(lOucs.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}	
	public boolean compare(AllocationFixedAmountsVb dbObject,AllocationFixedAmountsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getFixedAmount().equalsIgnoreCase(scrnObject.getFixedAmount()))
		if(!"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && !"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && (scrnObject.getVisionSbu().equalsIgnoreCase(dbObject.getVisionSbu())))
		if(dbObject.getFaCurrency().equalsIgnoreCase(scrnObject.getFaCurrency()))
		if(dbObject.getReceiveOuc().equalsIgnoreCase(scrnObject.getReceiveOuc()))
		if(dbObject.getReceiveProduct().equalsIgnoreCase(scrnObject.getReceiveProduct()))
		if(dbObject.getFixedAmountStatus() == scrnObject.getFixedAmountStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public boolean compareKeyFields(AllocationFixedAmountsVb dbObject,AllocationFixedAmountsVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getFaSequence().equalsIgnoreCase(scrnObject.getFaSequence()))
			return true;

		return false;
	}
	private boolean updateRecordModifierLine(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationFAChangeVb> lSessionLine = (ArrayList<AllocationFAChangeVb>) lResult.get(1);		
		List<AllocationFAChangeVb> listACLines = (List<AllocationFAChangeVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACLines == null || listACLines.isEmpty()) return isUpdateRequired; 
		for(AllocationFAChangeVb lLine :listACLines){
			if(lSessionLine == null || lSessionLine.isEmpty()){
				lLine.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationFAChangeVb lLineSessionVb :lSessionLine){
					if(compareKeyFields(lLineSessionVb,lLine) && !compare(lLineSessionVb,lLine)){
						lLine.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lLineSessionVb,lLine)){
						lLine.setRecordModified(false);
						break;
					}
				}
			}
			if(lLine.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}	
	public boolean compareKeyFields(AllocationFAChangeVb dbObject,AllocationFAChangeVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getDataSource()) && !"-1".equalsIgnoreCase(scrnObject.getDataSource()) && (scrnObject.getDataSource().equalsIgnoreCase(dbObject.getDataSource())))
		if(!"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && !"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && (scrnObject.getStartMonth().equalsIgnoreCase(dbObject.getStartMonth())))
		if(dbObject.getFaSequence().equalsIgnoreCase(scrnObject.getFaSequence()))
			return true;

		return false;
	}	
	public boolean compare(AllocationFAChangeVb dbObject,AllocationFAChangeVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getFaSequence().equalsIgnoreCase(scrnObject.getFaSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && !"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && (scrnObject.getVisionSbu().equalsIgnoreCase(dbObject.getVisionSbu())))
		if(dbObject.getFaCurrency().equalsIgnoreCase(scrnObject.getFaCurrency()))		
		if(dbObject.getFixedAmount().equalsIgnoreCase(scrnObject.getFixedAmount()))
		if(dbObject.getReceiveOuc().equalsIgnoreCase(scrnObject.getReceiveOuc()))
		if(dbObject.getReceiveProduct().equalsIgnoreCase(scrnObject.getReceiveProduct()))
		if(dbObject.getFaChangeStatus() == scrnObject.getFaChangeStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}	
	public AllocationFixedAmountsDao getAllocationFixedAmountsDao() {
		return allocationFixedAmountsDao;
	}
	public void setAllocationFixedAmountsDao(
			AllocationFixedAmountsDao allocationFixedAmountsDao) {
		this.allocationFixedAmountsDao = allocationFixedAmountsDao;
	}
	public AllocationFaChangesDao getAllocationFaChangesDao() {
		return allocationFaChangesDao;
	}
	public void setAllocationFaChangesDao(
			AllocationFaChangesDao allocationFaChangesDao) {
		this.allocationFaChangesDao = allocationFaChangesDao;
	}
	public AllocationFAmountsDao getAllocationFAmountsDao() {
		return allocationFAmountsDao;
	}
	public void setAllocationFAmountsDao(AllocationFAmountsDao allocationFAmountsDao) {
		this.allocationFAmountsDao = allocationFAmountsDao;
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(AllocationControlsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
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
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationFixedAmountList());
			lResult.add(vObject.getAllocationFAChangesList());
			exceptionCode.setResponse(lResult);
			clearDataFromPgnForUser();
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationFixedAmountList());
			lResult.add(clonedObject.getAllocationFAChangesList());
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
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
	public ExceptionCode deleteRecord(AllocationControlsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationControlsVb> deepCopy = new DeepCopy<AllocationControlsVb>();
		AllocationControlsVb clonedObject = null;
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
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getAllocationFixedAmountList());
			lResult.add(vObject.getAllocationFAChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationFixedAmountList());
			lResult.add(clonedObject.getAllocationFAChangesList());
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	public List<ReviewResultVb> reviewRecordFA(AllocationFixedAmountsVb vObject){
		try{
			List<AllocationFixedAmountsVb> approvedCollection = getAllocationFixedAmountsDao().getQueryResultsForReview(vObject,1);
			List<AllocationFixedAmountsVb> pendingCollection = getAllocationFixedAmountsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsFa(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordFAChange(AllocationFAChangeVb vObject){
		try{
			List<AllocationFAChangeVb> approvedCollection = getAllocationFaChangesDao().getQueryResultsForReview(vObject,1);
			List<AllocationFAChangeVb> pendingCollection = getAllocationFaChangesDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsFaChanges(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> transformToReviewResultsFa(List<AllocationFixedAmountsVb> approvedCollection, List<AllocationFixedAmountsVb> pendingCollection) {
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ArrayList collTemp = getFixedAmountPageLoadValues();
		if(pendingCollection != null)
			getAllocationFixedAmountsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationFixedAmountsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("ALLOCATION SEQUENCE",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lOucSequence = new ReviewResultVb("FA Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFaSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFaSequence()));
		lResult.add(lOucSequence);
		ReviewResultVb lStartOuc = new ReviewResultVb("Fixed Amount",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount());
		lResult.add(lStartOuc);
		ReviewResultVb lEndOuc = new ReviewResultVb("Reciever OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveOuc());
		lResult.add(lEndOuc);
		ReviewResultVb lRecieverSbu = new ReviewResultVb("Reciever SBU",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lRecieverSbu);
		ReviewResultVb lRecieverProduct = new ReviewResultVb("Reciever Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveProduct());
		lResult.add(lRecieverProduct);		
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb("Fixed Amount Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFixedAmountStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFixedAmountStatus()));
		lResult.add(lAllocaitnOucStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public List<ReviewResultVb> transformToReviewResultsFaChanges(List<AllocationFAChangeVb> approvedCollection, List<AllocationFAChangeVb> pendingCollection) {
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ArrayList collTemp = getFixedAmountPageLoadValues();
		if(pendingCollection != null)
			getAllocationFaChangesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationFaChangesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("Allocation Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lOucSequence = new ReviewResultVb("FA Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFaSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFaSequence()));
		lResult.add(lOucSequence);
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb("Data Source",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getDataSource()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getDataSource()));
		lResult.add(lMrlAttributeLevel);
		ReviewResultVb lStartMonth = new ReviewResultVb("Start Month",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartMonth() == "-1"?"":String.valueOf(pendingCollection.get(0).getStartMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartMonth() == "-1"?"":String.valueOf(approvedCollection.get(0).getStartMonth()));
		lResult.add(lStartMonth);		
		ReviewResultVb lStartOuc = new ReviewResultVb("Fixed Amount",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount());
		lResult.add(lStartOuc);
		ReviewResultVb lEndOuc = new ReviewResultVb("Reciever OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveOuc());
		lResult.add(lEndOuc);
		ReviewResultVb lRecieverSbu = new ReviewResultVb("Reciever SBU",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lRecieverSbu);
		ReviewResultVb lRecieverProduct = new ReviewResultVb("Reciever Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveProduct());
		lResult.add(lRecieverProduct);		
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb("FA Change Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFaChangeStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFaChangeStatus()));
		lResult.add(lAllocaitnOucStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
}