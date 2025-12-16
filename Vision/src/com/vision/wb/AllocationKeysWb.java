package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationKeyChangesDao;
import com.vision.dao.AllocationKeyDao;
import com.vision.dao.AllocationKeysDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationKeyChangesVb;
import com.vision.vb.AllocationKeysVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AllocationKeysWb extends AbstractWorkerBean<AllocationControlsVb>{
	private AllocationKeysDao allocationKeysDao;
	private AllocationKeyChangesDao allocationKeyChangesDao;
	private AllocationKeyDao allocationKeyDao; 
	public static Logger logger = Logger.getLogger(AllocationKeysWb.class);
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
	@Override
	protected AbstractDao<AllocationControlsVb> getScreenDao() {
		return allocationKeyDao;
	}

	@Override
	protected void setAtNtValues(AllocationControlsVb object) {
		for(AllocationKeysVb vObjeKeysVb:object.getAllocationKeyList()){
			vObjeKeysVb.setAllocationKeysStatusNt(1);
			vObjeKeysVb.setRecordIndicatorNt(7);
			vObjeKeysVb.setVisionSbuAt(3);
			if("-1".equalsIgnoreCase(vObjeKeysVb.getVisionSbu())) vObjeKeysVb.setVisionSbu("NA");
		}
		for(AllocationKeyChangesVb vobjChangesVb:object.getAllocationKeyChangesList()){
			vobjChangesVb.setKeyChangesStatusNt(1);
			vobjChangesVb.setDataSourceAt(10);
			vobjChangesVb.setRecordIndicatorNt(7);
			vobjChangesVb.setVisionSbuAt(3);
			if("-1".equalsIgnoreCase(vobjChangesVb.getVisionSbu())) vobjChangesVb.setVisionSbu("NA");
		}
	}
	@Override
	protected void doFormateData(AllocationControlsVb object){
		for(AllocationKeysVb vObjeKeysVb:object.getAllocationKeyList()){
			if(ValidationUtil.isValid(vObjeKeysVb.getApportionValue())){
				vObjeKeysVb.setApportionValue(vObjeKeysVb.getApportionValue().replaceAll(",", ""));
			}
		}
		for(AllocationKeyChangesVb vobjChangesVb:object.getAllocationKeyChangesList()){
			if(ValidationUtil.isValid(vobjChangesVb.getApportionValue())){
				vobjChangesVb.setApportionValue(vobjChangesVb.getApportionValue().replaceAll(",", ""));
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
		AllocationKeysVb keyTempVb = vObject.getAllocationKeyList().get(0);
		keyTempVb.setMaxRecords(50);
		keyTempVb.setYear(vObject.getYear());
		keyTempVb.setKeyId(vObject.getKeyId());
		keyTempVb.setVerificationRequired(vObject.isVerificationRequired());
		keyTempVb.setActionId("SC"+currentUserId);
		List<AllocationKeysVb> collTempKeyList = getAllocationKeysDao().getQueryResults(keyTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Keys", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempKeyList);
		List<AllocationKeyChangesVb> collTempKeyChangeList = new ArrayList<AllocationKeyChangesVb>();
		lResult.add(collTempKeyChangeList);
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getQueryResultsForChanges(AllocationControlsVb vObject){
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		ArrayList lResult = new ArrayList();
		AllocationKeysVb keyTempVb = vObject.getAllocationKeyList().get(0);
		keyTempVb.setMaxRecords(50);
		keyTempVb.setYear(vObject.getYear());
		keyTempVb.setKeyId(vObject.getKeyId());
		keyTempVb.setVerificationRequired(vObject.isVerificationRequired());
		keyTempVb.setActionId("SC"+currentUserId);
		List<AllocationKeysVb> collTempKeys = getAllocationKeysDao().getQueryResults(keyTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Keys", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempKeys);
		AllocationKeyChangesVb keyChangeTempVb = vObject.getAllocationKeyChangesList().get(0);
		keyChangeTempVb.setMaxRecords(50);
		keyChangeTempVb.setYear(vObject.getYear());
		keyChangeTempVb.setKeyId(vObject.getKeyId());
		keyChangeTempVb.setVerificationRequired(vObject.isVerificationRequired());
		keyChangeTempVb.setActionId("SC"+currentUserId);
		List<AllocationKeyChangesVb> collTempKeysChanges = getAllocationKeyChangesDao().getQueryResults(keyChangeTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Keys", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.add(collTempKeysChanges);
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getKeyPaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired = updateRecordModifierOuc(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationKeysDao().insertPgnRecordsForUser((List<AllocationKeysVb>) vObject.getRequest(),actionId);
		AllocationKeysVb keyTempVb = lAllocationControlsVb.getAllocationKeyList().get(0);
		keyTempVb.setMaxRecords(50);
		keyTempVb.setYear(lAllocationControlsVb.getYear());
		keyTempVb.setKeyId(lAllocationControlsVb.getKeyId());
		keyTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		keyTempVb.setActionId("SC"+currentUserId);
		List<AllocationKeysVb> collTempOucs = getAllocationKeysDao().getQueryResults(keyTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Keys", Constants.SUCCESSFUL_OPERATION, "Query", "");
		lResult.remove(0);
		lResult.add(0, collTempOucs);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public ExceptionCode getkeyChangePaginationQueryResults(ExceptionCode vObject){
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		AllocationControlsVb lAllocationControlsVb = (AllocationControlsVb) vObject.getOtherInfo();
		setVerifReqDeleteType(lAllocationControlsVb);
		ExceptionCode exceptionCode = null;
		ArrayList lResult = (ArrayList) vObject.getResponse();
		boolean isUpdaterequired =updateRecordModifierLine(vObject);
		String actionId = "SC"+currentUserId;
		if(isUpdaterequired)
			getAllocationKeyChangesDao().insertPgnRecordsForUser((List<AllocationKeyChangesVb>) vObject.getRequest(),actionId);			
		AllocationKeyChangesVb keyChangeTempVb = lAllocationControlsVb.getAllocationKeyChangesList().get(0);
		keyChangeTempVb.setMaxRecords(50);
		keyChangeTempVb.setYear(lAllocationControlsVb.getYear());
		keyChangeTempVb.setKeyId(lAllocationControlsVb.getKeyId());
		keyChangeTempVb.setVerificationRequired(lAllocationControlsVb.isVerificationRequired());
		keyChangeTempVb.setActionId("SC"+currentUserId);
		List<AllocationKeyChangesVb> collTempLines = getAllocationKeyChangesDao().getQueryResults(keyChangeTempVb);
		exceptionCode = CommonUtils.getResultObject("Allocation Keys", Constants.SUCCESSFUL_OPERATION, "Query", "");

		lResult.remove(1);
		lResult.add(1, collTempLines);
		exceptionCode.setOtherInfo(lAllocationControlsVb);
		exceptionCode.setResponse(lResult);
		return exceptionCode;
	}
	public void clearKeySessionValues(){
		clearDataFromPgnForUser();
	}
	private void clearDataFromPgnForUser() {
		try {
			AllocationKeysVb vobKeyVb= new AllocationKeysVb();
			AllocationKeyChangesVb vobKeyChangeVb = new AllocationKeyChangesVb();
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			vobKeyVb.setActionId("SC"+currentUserId);
			vobKeyChangeVb.setActionId("SC"+currentUserId);
			getAllocationKeysDao().deletePgnRecord(vobKeyVb);
			getAllocationKeyChangesDao().deletePgnRecord(vobKeyChangeVb);
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}	
	public AllocationKeysDao getAllocationKeysDao() {
		return allocationKeysDao;
	}
	public void setAllocationKeysDao(AllocationKeysDao allocationKeysDao) {
		this.allocationKeysDao = allocationKeysDao;
	}
	public AllocationKeyChangesDao getAllocationKeyChangesDao() {
		return allocationKeyChangesDao;
	}
	public void setAllocationKeyChangesDao(
			AllocationKeyChangesDao allocationKeyChangesDao) {
		this.allocationKeyChangesDao = allocationKeyChangesDao;
	}
	public AllocationKeyDao getAllocationKeyDao() {
		return allocationKeyDao;
	}
	public void setAllocationKeyDao(AllocationKeyDao allocationKeyDao) {
		this.allocationKeyDao = allocationKeyDao;
	}
	private boolean updateRecordModifierOuc(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationKeysVb> lSessionKeys = (ArrayList<AllocationKeysVb>) lResult.get(0);		
		List<AllocationKeysVb> listACkeyss = (List<AllocationKeysVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACkeyss == null || listACkeyss.isEmpty()) return isUpdateRequired; 
		for(AllocationKeysVb lKeys :listACkeyss){
			if(lSessionKeys == null || lSessionKeys.isEmpty()){
				lKeys.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationKeysVb lKeySessionVb :lSessionKeys){
					if(compareKeyFields(lKeySessionVb,lKeys) && !compare(lKeySessionVb,lKeys)){
						lKeys.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lKeySessionVb,lKeys)){
						lKeys.setRecordModified(false);
						break;
					}
				}
			}
			if(lKeys.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}	
	public boolean compare(AllocationKeysVb dbObject,AllocationKeysVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getApportionValue().equalsIgnoreCase(scrnObject.getApportionValue()))
		if(!"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && !"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && (scrnObject.getVisionSbu().equalsIgnoreCase(dbObject.getVisionSbu())))
		if(dbObject.getReceiveOuc().equalsIgnoreCase(scrnObject.getReceiveOuc()))
		if(dbObject.getReceiveProduct().equalsIgnoreCase(scrnObject.getReceiveProduct()))
		if(dbObject.getAllocationKeysStatus() == scrnObject.getAllocationKeysStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public boolean compareKeyFields(AllocationKeysVb dbObject,AllocationKeysVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getKeyId().equalsIgnoreCase(scrnObject.getKeyId()))
		if(dbObject.getKeySequence().equalsIgnoreCase(scrnObject.getKeySequence()))
			return true;

		return false;
	}
	private boolean updateRecordModifierLine(ExceptionCode eCode) {
		ArrayList lResult = (ArrayList) eCode.getResponse();
		ArrayList<AllocationKeyChangesVb> lSessionkeyChange = (ArrayList<AllocationKeyChangesVb>) lResult.get(1);		
		List<AllocationKeyChangesVb> listACkeyChng = (List<AllocationKeyChangesVb>) eCode.getRequest();
		boolean isUpdateRequired = false;
		if(listACkeyChng == null || listACkeyChng.isEmpty()) return isUpdateRequired; 
		for(AllocationKeyChangesVb lKeyChange :listACkeyChng){
			if(lSessionkeyChange == null || lSessionkeyChange.isEmpty()){
				lKeyChange.setRecordModified(true);
				isUpdateRequired = true;
			}else{
				for(AllocationKeyChangesVb lKeyChngSessionVb :lSessionkeyChange){
					if(compareKeyFields(lKeyChngSessionVb,lKeyChange) && !compare(lKeyChngSessionVb,lKeyChange)){
						lKeyChange.setRecordModified(true);
						isUpdateRequired = true;
						break;
					}else if(compareKeyFields(lKeyChngSessionVb,lKeyChange)){
						lKeyChange.setRecordModified(false);
						break;
					}
				}
			}
			if(lKeyChange.isNewRecord())
				isUpdateRequired = true;
		}
		return isUpdateRequired;
	}	
	public boolean compareKeyFields(AllocationKeyChangesVb dbObject,AllocationKeyChangesVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getYear().equalsIgnoreCase(scrnObject.getYear()))
		if(dbObject.getKeyId().equalsIgnoreCase(scrnObject.getKeyId()))
		if(!"-1".equalsIgnoreCase(scrnObject.getDataSource()) && !"-1".equalsIgnoreCase(scrnObject.getDataSource()) && (scrnObject.getDataSource().equalsIgnoreCase(dbObject.getDataSource())))
		if(!"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && !"-1".equalsIgnoreCase(scrnObject.getStartMonth()) && (scrnObject.getStartMonth().equalsIgnoreCase(dbObject.getStartMonth())))
		if(dbObject.getKeySequence().equalsIgnoreCase(scrnObject.getKeySequence()))
			return true;

		return false;
	}	
	public boolean compare(AllocationKeyChangesVb dbObject,AllocationKeyChangesVb scrnObject) {
		if(scrnObject == null){return true;}
		if(dbObject.getApportionValue().equalsIgnoreCase(scrnObject.getApportionValue()))
		if(!"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && !"-1".equalsIgnoreCase(scrnObject.getVisionSbu()) && (scrnObject.getVisionSbu().equalsIgnoreCase(dbObject.getVisionSbu())))
		if(dbObject.getReceiveOuc().equalsIgnoreCase(scrnObject.getReceiveOuc()))
		if(dbObject.getReceiveProduct().equalsIgnoreCase(scrnObject.getReceiveProduct()))
		if(dbObject.getKeyChangesStatus() == scrnObject.getKeyChangesStatus())
		if(dbObject.getRecordIndicator() == scrnObject.getRecordIndicator())
			return true;

		return false;
	}
	public List<ReviewResultVb> reviewRecordKey(AllocationKeysVb vObject){
		try{
			List<AllocationKeysVb> approvedCollection = getAllocationKeysDao().getQueryResultsForReview(vObject,1);
			List<AllocationKeysVb> pendingCollection = getAllocationKeysDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsKey(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> reviewRecordKeyChange(AllocationKeyChangesVb vObject){
		try{
			List<AllocationKeyChangesVb> approvedCollection = getAllocationKeyChangesDao().getQueryResultsForReview(vObject,1);
			List<AllocationKeyChangesVb> pendingCollection = getAllocationKeyChangesDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsKeyChanges(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	public List<ReviewResultVb> transformToReviewResultsKey(List<AllocationKeysVb> approvedCollection, List<AllocationKeysVb> pendingCollection) {
		ArrayList collTemp = getFixedAmountPageLoadValues();
		if(pendingCollection != null)
			getAllocationKeysDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationKeysDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lKeyId = new ReviewResultVb("Key Id",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getKeyId()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getKeyId()));
		lResult.add(lKeyId);		
		ReviewResultVb lKeySequence = new ReviewResultVb("Key Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getKeySequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getKeySequence()));
		lResult.add(lKeySequence);
		ReviewResultVb lApportationValue = new ReviewResultVb("Apportion Value",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getApportionValue()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getApportionValue()));
		lResult.add(lApportationValue);
		ReviewResultVb lEndOuc = new ReviewResultVb("Reciever OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveOuc());
		lResult.add(lEndOuc);
		ReviewResultVb lRecieverSbu = new ReviewResultVb("Reciever SBU",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lRecieverSbu);
		ReviewResultVb lRecieverProduct = new ReviewResultVb("Reciever Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveProduct());
		lResult.add(lRecieverProduct);		
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb("Allocation key Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationKeysStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationKeysStatus()));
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
	public List<ReviewResultVb> transformToReviewResultsKeyChanges(List<AllocationKeyChangesVb> approvedCollection, List<AllocationKeyChangesVb> pendingCollection) {
		ArrayList collTemp = getFixedAmountPageLoadValues();
		if(pendingCollection != null)
			getAllocationKeyChangesDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getAllocationKeyChangesDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getYear()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lKeyId = new ReviewResultVb("Key Id",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getKeyId()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getKeyId()));
		lResult.add(lKeyId);		
		ReviewResultVb lKeySequence = new ReviewResultVb("Key Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getKeySequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getKeySequence()));
		lResult.add(lKeySequence);
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb("Data Source",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getDataSource()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getDataSource()));
		lResult.add(lMrlAttributeLevel);
		ReviewResultVb lStartMonth = new ReviewResultVb("Start Month",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartMonth() == "-1"?"":String.valueOf(pendingCollection.get(0).getStartMonth()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartMonth() == "-1"?"":String.valueOf(approvedCollection.get(0).getStartMonth()));
		lResult.add(lStartMonth);		
		ReviewResultVb lApportionValue = new ReviewResultVb("Apportion Value",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getApportionValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getApportionValue());
		lResult.add(lApportionValue);
		ReviewResultVb lEndOuc = new ReviewResultVb("Reciever OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveOuc());
		lResult.add(lEndOuc);
		ReviewResultVb lRecieverSbu = new ReviewResultVb("Reciever SBU",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lRecieverSbu);
		ReviewResultVb lRecieverProduct = new ReviewResultVb("Reciever Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReceiveProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReceiveProduct());
		lResult.add(lRecieverProduct);		
		ReviewResultVb lAllocaitnOucStatus = new ReviewResultVb("Key Changes Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getKeyChangesStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getKeyChangesStatus()));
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
			lResult.add(vObject.getAllocationKeyList());
			lResult.add(vObject.getAllocationKeyChangesList());
			exceptionCode.setResponse(lResult);
			clearDataFromPgnForUser();
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationKeyList());
			lResult.add(clonedObject.getAllocationKeyChangesList());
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
			lResult.add(vObject.getAllocationKeyList());
			lResult.add(vObject.getAllocationKeyChangesList());
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			ArrayList lResult = new ArrayList();
			lResult.add(clonedObject.getAllocationKeyList());
			lResult.add(clonedObject.getAllocationKeyChangesList());
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(lResult);
			return exceptionCode;
		}
	}
	
}
