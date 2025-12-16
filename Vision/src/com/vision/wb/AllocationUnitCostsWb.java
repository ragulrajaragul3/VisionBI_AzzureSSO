package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationUcChangesDao;
import com.vision.dao.AllocationUnitCostsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AllocationUnitCostsVb;
import com.vision.vb.AllocationUnitCostChangesVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AllocationUnitCostsWb extends AbstractWorkerBean<AllocationUnitCostsVb>{
	private AllocationUnitCostsDao allocationUnitCostsDao;
	private AllocationUcChangesDao allocationUcChangesDao;
	public static Logger logger = Logger.getLogger(AllocationUnitCostsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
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
	@Override
	public ExceptionCode getQueryResults(AllocationUnitCostsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationUnitCostsVb vObjTemp = null;
		List<AllocationUnitCostsVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if (collTemp.size() == 0 && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			ArrayList lResult = new ArrayList();
			AllocationUnitCostChangesVb ucChangesVb = vObject.getUnitCostChangesList().get(0);
			ucChangesVb.setMaxRecords(50);
			ucChangesVb.setYear(vObject.getYear());
			ucChangesVb.setAllocationSequence(vObject.getAllocationSequence());
			ucChangesVb.setVerificationRequired(vObject.isVerificationRequired());
			ucChangesVb.setActionId("SC"+currentUserId);
			List<AllocationUnitCostChangesVb> collTempUcChanges = getAllocationUcChangesDao().getQueryResults(ucChangesVb,0);
			exceptionCode = CommonUtils.getResultObject("Allocation Unit Costs", Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(collTempUcChanges!=null && !collTempUcChanges.isEmpty()){
				collTempUcChanges.get(0).setTotalRows(ucChangesVb.getTotalRows());
			}
			lResult.add(collTempUcChanges);
			vObject.setUnitCostChangesList(vObject.getUnitCostChangesList());
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}else{
			ArrayList lResult = new ArrayList();
			vObjTemp = collTemp.get(0);
			AllocationUnitCostChangesVb ucChangesVb = vObject.getUnitCostChangesList().get(0);
			ucChangesVb.setMaxRecords(50);
			ucChangesVb.setYear(vObject.getYear());
			ucChangesVb.setAllocationSequence(vObject.getAllocationSequence());
			ucChangesVb.setVerificationRequired(vObject.isVerificationRequired());
			ucChangesVb.setActionId("SC"+currentUserId);
			List<AllocationUnitCostChangesVb> collTempUcChanges = getAllocationUcChangesDao().getQueryResults(ucChangesVb,0);
			exceptionCode = CommonUtils.getResultObject("Allocation OUCs", Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(collTempUcChanges!=null && !collTempUcChanges.isEmpty()){
				collTempUcChanges.get(0).setTotalRows(ucChangesVb.getTotalRows());
			}
			lResult.add(collTempUcChanges);
			vObjTemp.setUnitCostChangesList(vObject.getUnitCostChangesList());
			
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjTemp.setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}	
	public ExceptionCode getPaginationQueryResults(ExceptionCode vObject){
		int intStatus = 1;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationUnitCostsVb lAllocationControlsVb = (AllocationUnitCostsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		AllocationUnitCostsVb vObjTemp = null;
		List<AllocationUnitCostsVb> collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		if (collTemp.size() == 0 && lAllocationControlsVb.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(lAllocationControlsVb,intStatus);
		}
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(lAllocationControlsVb);
			return exceptionCode;
		}else{
			ArrayList lResult = (ArrayList) vObject.getResponse();
			vObjTemp = collTemp.get(0);
			boolean isUpdaterequired = updateRecordModifierOuc(vObject);
			String actionId = "SC"+currentUserId;
			if(isUpdaterequired)
				getAllocationUcChangesDao().insertPgnRecordsForUser((List<AllocationUnitCostChangesVb>) vObject.getRequest(),actionId);
			AllocationUnitCostChangesVb oucTempVb = lAllocationControlsVb.getUnitCostChangesList().get(0);
			oucTempVb.setMaxRecords(50);
			oucTempVb.setYear(lAllocationControlsVb.getYear());
			oucTempVb.setAllocationSequence(lAllocationControlsVb.getAllocationSequence());
			oucTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			oucTempVb.setActionId("SC"+currentUserId);
			List<AllocationUnitCostChangesVb> collTempOucs = getAllocationUcChangesDao().getQueryResults(oucTempVb,0);
			exceptionCode = CommonUtils.getResultObject("Allocation OUCs", Constants.SUCCESSFUL_OPERATION, "Query", "");
			lResult.remove(0);
			lResult.add(0, collTempOucs);
			vObjTemp.setUnitCostChangesList(lAllocationControlsVb.getUnitCostChangesList());
			
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
			vObjTemp.setStaticDelete(lAllocationControlsVb.isStaticDelete());
			exceptionCode.setOtherInfo(vObjTemp);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(AllocationUnitCostsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationUnitCostsVb> deepCopy = new DeepCopy<AllocationUnitCostsVb>();
		AllocationUnitCostsVb clonedObject = null;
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
			lResult.add(vObject.getUnitCostChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getUnitCostChangesList());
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
	public ExceptionCode deleteRecord(AllocationUnitCostsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationUnitCostsVb> deepCopy = new DeepCopy<AllocationUnitCostsVb>();
		AllocationUnitCostsVb clonedObject = null;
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
			lResult.add(vObject.getUnitCostChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getUnitCostChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}	
	public List<ReviewResultVb> reviewRecordUcChange(AllocationUnitCostChangesVb vObject){
		try{
			List<AllocationUnitCostChangesVb> approvedCollection = getAllocationUcChangesDao().getQueryResultsForReview(vObject,1);
			List<AllocationUnitCostChangesVb> pendingCollection = getAllocationUcChangesDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsUcChange(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode insertRecord(AllocationUnitCostsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AllocationUnitCostsVb> deepCopy = new DeepCopy<AllocationUnitCostsVb>();
		AllocationUnitCostsVb clonedObject = null;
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
				exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObject);
			}
			exceptionCode.setOtherInfo(vObject);
			ArrayList lResult = new ArrayList();
			lResult.add(vObject.getUnitCostChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getUnitCostChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}	
	public List<ReviewResultVb> transformToReviewResultsUcChange(List<AllocationUnitCostChangesVb> approvedCollection, List<AllocationUnitCostChangesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getAllocationUcChangesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationUcChangesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lAllocationSequence = new ReviewResultVb("ALLOCATION SEQUENCE",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getAllocationSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getAllocationSequence()));
		lResult.add(lAllocationSequence);		
		ReviewResultVb lDataSource = new ReviewResultVb("Data Souce",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getDataSource()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getDataSource()));
		lResult.add(lDataSource);
		ReviewResultVb lStartMonth = new ReviewResultVb("Start Month",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartMonth() == "-1"?"":String.valueOf(pendingCollection.get(0).getStartMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartMonth() == "-1"?"":String.valueOf(approvedCollection.get(0).getStartMonth()));
		lResult.add(lStartMonth);		
		ReviewResultVb lUCCharge = new ReviewResultVb("UC Charge",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUcCharge(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUcCharge());
		lResult.add(lUCCharge);
		ReviewResultVb lOcCurrency = new ReviewResultVb("End OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUcChangeCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUcChangeCurrency());
		lResult.add(lOcCurrency);
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb("Allocation UC Change Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getUcChangesStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getUcChangesStatus()));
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
	public void clearUcChangeSessionValues(){
		clearDataFromPgnForUser();
	}
	private void clearDataFromPgnForUser() {
		try {
			AllocationUnitCostChangesVb vobOucsVb= new AllocationUnitCostChangesVb();
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vobOucsVb.setActionId("SC"+currentUserId);
			getAllocationUcChangesDao().deletePgnRecord(vobOucsVb);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}	
	@Override
	protected AbstractDao<AllocationUnitCostsVb> getScreenDao() {
		return allocationUnitCostsDao;
	}

	@Override
	protected void setAtNtValues(AllocationUnitCostsVb object) {
		object.setUnitCostStatusNt(1);
		object.setRecordIndicatorNt(7);
		if(object.getUnitCostChangesList() != null){
			for(AllocationUnitCostChangesVb lObjVb: object.getUnitCostChangesList()){
				lObjVb.setDataSourceAt(10);
				lObjVb.setUcChangesStatusNt(1);
				lObjVb.setRecordIndicatorNt(7);
			}
		}		
	}

	@Override
	protected void setVerifReqDeleteType(AllocationUnitCostsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_CONTROLS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	public AllocationUnitCostsDao getAllocationUnitCostsDao() {
		return allocationUnitCostsDao;
	}
	public void setAllocationUnitCostsDao(
			AllocationUnitCostsDao allocationUnitCostsDao) {
		this.allocationUnitCostsDao = allocationUnitCostsDao;
	}
	public AllocationUcChangesDao getAllocationUcChangesDao() {
		return allocationUcChangesDao;
	}
	public void setAllocationUcChangesDao(
			AllocationUcChangesDao allocationUcChangesDao) {
		this.allocationUcChangesDao = allocationUcChangesDao;
	}
	private boolean updateRecordModifierOuc(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationUnitCostChangesVb> lSessionOucs = (ArrayList<AllocationUnitCostChangesVb>) lResult.get(0);		
		List<AllocationUnitCostChangesVb> listACOUCs = (List<AllocationUnitCostChangesVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACOUCs == null || listACOUCs.isEmpty()) return isUpdateRequired; 
		for(AllocationUnitCostChangesVb lOucs :listACOUCs){
			if(lSessionOucs == null || lSessionOucs.isEmpty()){
				lOucs.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationUnitCostChangesVb lOucSessionVb :lSessionOucs){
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
	public boolean compare(AllocationUnitCostChangesVb dbObject,AllocationUnitCostChangesVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(dbObject.getUcCharge().equalsIgnoreCase(scrnObject.getUcCharge()))
		if(!"-1".equalsIgnoreCase(scrnObject.getDataSource()) && !"-1".equalsIgnoreCase(scrnObject.getDataSource()) && (scrnObject.getDataSource().equalsIgnoreCase(dbObject.getDataSource())))
		if(!"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && !"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && (scrnObject.getStartMonth().equalsIgnoreCase(dbObject.getStartMonth())))
		if(dbObject.getUcChangeCurrency().equalsIgnoreCase(scrnObject.getUcChangeCurrency()))
		if(dbObject.getUcChangesStatus() == scrnObject.getUcChangesStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public boolean compareKeyFields(AllocationUnitCostChangesVb dbObject,AllocationUnitCostChangesVb scrnObject) {
		if(scrnObject == null){return true;} 
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getAllocationSequence().equalsIgnoreCase(scrnObject.getAllocationSequence()))
		if(!"-1".equalsIgnoreCase(scrnObject.getDataSource()) && !"-1".equalsIgnoreCase(scrnObject.getDataSource()) && (scrnObject.getDataSource().equalsIgnoreCase(dbObject.getDataSource())))			
		if(!"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && !"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && (scrnObject.getStartMonth().equalsIgnoreCase(dbObject.getStartMonth())))
			return true;

		return false;
	}	
	@Override
	protected void doFormateData(AllocationUnitCostsVb vObject){
		if(ValidationUtil.isValid(vObject.getUcCharge())){
			vObject.setUcCharge(vObject.getUcCharge().replaceAll(",", ""));
		}
		if(vObject.getUnitCostChangesList() != null){
			for(AllocationUnitCostChangesVb lObjVb: vObject.getUnitCostChangesList()){
				if(ValidationUtil.isValid(lObjVb.getUcCharge())){
					lObjVb.setUcCharge(lObjVb.getUcCharge().replaceAll(",", ""));
				}
			}
		}
	}
}
