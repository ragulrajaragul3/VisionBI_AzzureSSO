package com.vision.wb;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.LegalVehiclesDao;
import com.vision.dao.LvOffsetsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.LvOffsetsVb;
import com.vision.vb.LegalVehiclesVb;
import com.vision.vb.ReviewResultVb;
public class LegalVehiclesWb extends AbstractDynaWorkerBean<com.vision.vb.LegalVehiclesVb> {
	
	
	public static Logger logger = Logger.getLogger(LegalVehiclesWb.class);
	private LegalVehiclesDao legalVehiclesDao;
	private LvOffsetsDao lvOffsetsDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(31);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(30);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(21);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(22);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(23);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(32);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			List<NumSubTabVb> aboveLineFlagAC = new ArrayList<NumSubTabVb>(2);
			NumSubTabVb numSubTabVb = new NumSubTabVb();
			numSubTabVb.setDescription("Not Applicable");
			numSubTabVb.setNumSubTab(0);
			aboveLineFlagAC.add(numSubTabVb);
			numSubTabVb = new NumSubTabVb();
			numSubTabVb.setDescription("Applicable");
			numSubTabVb.setNumSubTab(1);
			aboveLineFlagAC.add(numSubTabVb);
			arrListLocal.add(aboveLineFlagAC);
			List<NumSubTabVb> belowLineFlagAC = new ArrayList<NumSubTabVb>(2);
			numSubTabVb = new NumSubTabVb();
			numSubTabVb.setDescription("Not Applicable");
			numSubTabVb.setNumSubTab(0);
			belowLineFlagAC.add(numSubTabVb);
			numSubTabVb = new NumSubTabVb();
			numSubTabVb.setDescription("Applicable");
			numSubTabVb.setNumSubTab(1);
			belowLineFlagAC.add(numSubTabVb);
			arrListLocal.add(belowLineFlagAC);
			List<NumSubTabVb> lowerTierFlagAC = new ArrayList<NumSubTabVb>(2);
			numSubTabVb = new NumSubTabVb();
			numSubTabVb.setDescription("Not Applicable");
			numSubTabVb.setNumSubTab(0);
			lowerTierFlagAC.add(numSubTabVb);
			numSubTabVb = new NumSubTabVb();
			numSubTabVb.setDescription("Applicable");
			numSubTabVb.setNumSubTab(1);
			lowerTierFlagAC.add(numSubTabVb);
			arrListLocal.add(lowerTierFlagAC);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LEGAL_VEHICLES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<LegalVehiclesVb> getScreenDao() {
		return legalVehiclesDao;
	}

	@Override
	protected void setAtNtValues(LegalVehiclesVb vObject) {
		vObject.setAccountingTypeNt(30);
		vObject.setLvAttribute1At(21);
		vObject.setLvAttribute2At(22);
		vObject.setLvAttribute3At(23);
		vObject.setLvTypeNt(31);
		vObject.setLvStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		if(vObject.getLvOffsets() != null){
			for(LvOffsetsVb lvOffsetsVb: vObject.getLvOffsets()){
				lvOffsetsVb.setOffsetTypeNt(32);
				lvOffsetsVb.setRecordTypeNt(22);
				lvOffsetsVb.setLvOffsetStatusNt(1);
				lvOffsetsVb.setRecordIndicatorNt(7);
			}
		}
		
	}
	@Override
	public ExceptionCode getQueryResults(LegalVehiclesVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<LegalVehiclesVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			LvOffsetsVb offsetsVb = new LvOffsetsVb();
			offsetsVb.setTotalRows(vObject.getTotalRows());
			offsetsVb.setCurrentPage(vObject.getCurrentPage());
			offsetsVb.setLegalVehicle(vObject.getLegalVehicle());
			offsetsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<LvOffsetsVb> offsets = getLvOffsetsDao().getQueryResults(offsetsVb,1);
			LegalVehiclesVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(offsetsVb.getTotalRows());
			vObjectTemp.setCurrentPage(offsetsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getLvOffsetsDao().setPendingRecordCount(vObjectTemp);
			getLvOffsetsDao().setOffsetRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(offsets);
			return exceptionCode;
		}
	}
	@Override
	protected void setVerifReqDeleteType(LegalVehiclesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LEGAL_VEHICLES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LegalVehiclesVb> deepCopy = new DeepCopy<LegalVehiclesVb>();
		LegalVehiclesVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getLvOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLvOffsets());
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
	public ExceptionCode insertRecord(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LegalVehiclesVb> deepCopy = new DeepCopy<LegalVehiclesVb>();
		LegalVehiclesVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getLvOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLvOffsets());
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
	public ExceptionCode deleteRecord(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LegalVehiclesVb> deepCopy = new DeepCopy<LegalVehiclesVb>();
		LegalVehiclesVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getLvOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLvOffsets());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LegalVehiclesVb> deepCopy = new DeepCopy<LegalVehiclesVb>();
		LegalVehiclesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLvOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLvOffsets());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<LegalVehiclesVb> deepCopy = new DeepCopy<LegalVehiclesVb>();
		LegalVehiclesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getLvOffsets());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getLvOffsets());
			return exceptionCode;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<LegalVehiclesVb> approvedCollection, List<LegalVehiclesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lLegalVehicle = new ReviewResultVb("Legal Vehicles",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lLvDesc = new ReviewResultVb("LV Description",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLvDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLvDescription());
		lResult.add(lLvDesc);
		ReviewResultVb lParentLv = new ReviewResultVb("Parent LV",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getParentLv(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getParentLv());
		lResult.add(lParentLv);
		ReviewResultVb lExtRepCode = new ReviewResultVb("Ext Reporting Code",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getExtReportingCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getExtReportingCode());
		lResult.add(lExtRepCode);
		ReviewResultVb lFunctCurrency = new ReviewResultVb("Functional Currency",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFunctionalCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFunctionalCurrency());
		lResult.add(lFunctCurrency);
		ReviewResultVb lDefCountry = new ReviewResultVb("Default Country",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDefaultCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDefaultCountry());
		lResult.add(lDefCountry);
		ReviewResultVb lDefLeBook = new ReviewResultVb("Default LE Book",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDefaultLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDefaultLeBook());
		lResult.add(lDefLeBook);
		ReviewResultVb lLvType = new ReviewResultVb("LV Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getLvType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getLvType()));
		lResult.add(lLvType);
		ReviewResultVb lAccountingType = new ReviewResultVb("Accounting Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getAccountingType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getAccountingType()));
		lResult.add(lAccountingType);
		ReviewResultVb lCountryOfInc = new ReviewResultVb("Country Of Inc",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountryOfInc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountryOfInc());
		lResult.add(lCountryOfInc);
		ReviewResultVb lAboveLineFlag = new ReviewResultVb("Above Line Flag",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(9),pendingCollection.get(0).getAboveLineFlag()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(9),approvedCollection.get(0).getAboveLineFlag()));
		lResult.add(lAboveLineFlag);
		ReviewResultVb lBelowLineFlag = new ReviewResultVb("Below Line Flag",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(10),pendingCollection.get(0).getBelowLineFlag()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(10),approvedCollection.get(0).getBelowLineFlag()));
		lResult.add(lBelowLineFlag);
		ReviewResultVb lConsolidated = new ReviewResultVb("Consolidated","Y".equalsIgnoreCase(pendingCollection.get(0).getConsolidated())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getConsolidated())?"Yes":"No"));
		lResult.add(lConsolidated);
		ReviewResultVb lLowerTierFlag = new ReviewResultVb("Lower Tier Flag",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(11),pendingCollection.get(0).getLowerTierFlag()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(11),approvedCollection.get(0).getLowerTierFlag()));
		lResult.add(lLowerTierFlag);
		ReviewResultVb lLvAttribute1 = new ReviewResultVb("LV Attribute 1",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),pendingCollection.get(0).getLvAttribute1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4),approvedCollection.get(0).getLvAttribute1()));
		lResult.add(lLvAttribute1);
		ReviewResultVb lLvAttribute2 = new ReviewResultVb("LV Attribute 2",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),pendingCollection.get(0).getLvAttribute2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(5),approvedCollection.get(0).getLvAttribute2()));
		lResult.add(lLvAttribute2);
		ReviewResultVb lLvAttribute3 = new ReviewResultVb("LV Attribute 3",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),pendingCollection.get(0).getLvAttribute3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(6),approvedCollection.get(0).getLvAttribute3()));
		lResult.add(lLvAttribute3);
		ReviewResultVb lLvStatus = new ReviewResultVb("LV Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLvStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLvStatus()));
		lResult.add(lLvStatus);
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
	public LegalVehiclesDao getLegalVehiclesDao() {
		return legalVehiclesDao;
	}

	public void setLegalVehiclesDao(LegalVehiclesDao legalVehiclesDao) {
		this.legalVehiclesDao = legalVehiclesDao;
	}

	public LvOffsetsDao getLvOffsetsDao() {
		return lvOffsetsDao;
	}

	public void setLvOffsetsDao(LvOffsetsDao lvOffsetsDao) {
		this.lvOffsetsDao = lvOffsetsDao;
	}
	public List<ReviewResultVb> reviewRecordChild(LvOffsetsVb vObject){
		try{
			List<LvOffsetsVb> approvedCollection = getLvOffsetsDao().getQueryResultsForReview(vObject,1);
			List<LvOffsetsVb> pendingCollection = getLvOffsetsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	private List<ReviewResultVb> transformToReviewResultsChild(List<LvOffsetsVb> approvedCollection, List<LvOffsetsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getLvOffsetsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getLvOffsetsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lLegalVehicle = new ReviewResultVb("Legal Vehicles",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
		lResult.add(lLegalVehicle);
		ReviewResultVb lOffsetType = new ReviewResultVb("Offset Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(7),pendingCollection.get(0).getOffsetType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(7),approvedCollection.get(0).getOffsetType()));
		lResult.add(lOffsetType);
		ReviewResultVb lCountry = new ReviewResultVb("Country",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lContractId = new ReviewResultVb("Contract Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getContractId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getContractId());
		lResult.add(lContractId);
		ReviewResultVb lCustomerId = new ReviewResultVb("Customer Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustomerId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustomerId());
		lResult.add(lCustomerId);
		ReviewResultVb lBsGl = new ReviewResultVb("BS GL",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGl());
		lResult.add(lBsGl);
		ReviewResultVb lPlGl = new ReviewResultVb("PL GL",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGl());
		lResult.add(lPlGl);
		ReviewResultVb lVisionOuc = new ReviewResultVb("Vision OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);
		ReviewResultVb lRecordType = new ReviewResultVb("Record Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(8),pendingCollection.get(0).getRecordType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(8),approvedCollection.get(0).getRecordType()));
		lResult.add(lRecordType);
		ReviewResultVb lLvStatus = new ReviewResultVb("LV Offset Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLvOffsetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLvOffsetStatus()));
		lResult.add(lLvStatus);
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
