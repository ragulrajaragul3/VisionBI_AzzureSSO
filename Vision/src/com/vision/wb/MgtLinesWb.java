package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.MgtCalculationsDao;
import com.vision.dao.MgtLinesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.MgtCalculationsVb;
import com.vision.vb.MgtLinesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
public class MgtLinesWb extends AbstractDynaWorkerBean<MgtLinesVb> {
	private MgtLinesDao mgtLinesDao;
	private MgtCalculationsDao mgtCalculationsDao;
	@Override
	protected AbstractDao<MgtLinesVb> getScreenDao() {
		return mgtLinesDao;
	}
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(21);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(27);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(29);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("MGT_LINES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected void setAtNtValues(MgtLinesVb vObject) {
		vObject.setSourceTypeNt(21);
		vObject.setYtdCalcNt(29);
		vObject.setMgtTypeNt(27);
		vObject.setMgtStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		if(vObject.getMgtCalculations() != null){
			for(MgtCalculationsVb mgtCalcVb:vObject.getMgtCalculations()){
				mgtCalcVb.setMgtCalcStatusNt(1);
				mgtCalcVb.setRecordIndicatorNt(7);
			}
		}
	}

	@Override
	protected void setVerifReqDeleteType(MgtLinesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("MGT_LINES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public List<ReviewResultVb> reviewRecordChild(MgtCalculationsVb vObject){
		try{
			List<MgtCalculationsVb> approvedCollection = getMgtCalculationsDao().getQueryResultsForReview(vObject,1);
			List<MgtCalculationsVb> pendingCollection = getMgtCalculationsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	protected List<ReviewResultVb> transformToReviewResults(List<MgtLinesVb> approvedCollection, List<MgtLinesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMgtLineLevel = new ReviewResultVb(rsb.getString("mgtLineLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(pendingCollection.get(0).getMgtLineLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(approvedCollection.get(0).getMgtLineLevel()));
		lResult.add(lMgtLineLevel);
		ReviewResultVb lMgtLineLevelDesc = new ReviewResultVb(rsb.getString("mgtLineLevelDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevelDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevelDesc());
		lResult.add(lMgtLineLevelDesc);
		ReviewResultVb lMgtSourceType = new ReviewResultVb(rsb.getString("sourceType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getSourceType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getSourceType()));
		lResult.add(lMgtSourceType);
		ReviewResultVb lMgtType = new ReviewResultVb(rsb.getString("mgtType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), pendingCollection.get(0).getMgtType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), approvedCollection.get(0).getMgtType()));
		lResult.add(lMgtType);
		ReviewResultVb lMgtLine = new ReviewResultVb(rsb.getString("mgtLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLine());
		lResult.add(lMgtLine);
		ReviewResultVb lMgtLineDesc = new ReviewResultVb(rsb.getString("mgtLineDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineDescription());
		lResult.add(lMgtLineDesc);
		ReviewResultVb lMgtLineShortDesc = new ReviewResultVb(rsb.getString("mgtLineShortDesc"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineShortDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineShortDesc());
		lResult.add(lMgtLineShortDesc);
		ReviewResultVb lYtdCalc = new ReviewResultVb(rsb.getString("ytdCalculation"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4), pendingCollection.get(0).getYtdCalc()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4), approvedCollection.get(0).getYtdCalc()));
		lResult.add(lYtdCalc);
		ReviewResultVb lSignchange = new ReviewResultVb(rsb.getString("signChange"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSignChange() == -1?"":String.valueOf(pendingCollection.get(0).getSignChange()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSignChange() == -1?"":String.valueOf(approvedCollection.get(0).getSignChange()));
		lResult.add(lSignchange);
		ReviewResultVb lBetterWorseInd = new ReviewResultVb(rsb.getString("betterWorseIndicator"),"B".equalsIgnoreCase(pendingCollection.get(0).getBetterWorseInd())?"Better":"Worse",
				("B".equalsIgnoreCase(approvedCollection.get(0).getBetterWorseInd())?"Better":"Worse"));		
		lResult.add(lBetterWorseInd);
		ReviewResultVb lConversion = new ReviewResultVb(rsb.getString("conversion"),"Y".equalsIgnoreCase(pendingCollection.get(0).getConversion())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getConversion())?"Yes":"No"));		
		lResult.add(lConversion);
		ReviewResultVb lMgtStatus = new ReviewResultVb(rsb.getString("mgtStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getMgtStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getMgtStatus()));
		lResult.add(lMgtStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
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
	protected List<ReviewResultVb> transformToReviewResultsChild(List<MgtCalculationsVb> approvedCollection, List<MgtCalculationsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getMgtCalculationsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getMgtCalculationsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lMgtLineLevel = new ReviewResultVb(rsb.getString("mgtLineLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(pendingCollection.get(0).getMgtLineLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(approvedCollection.get(0).getMgtLineLevel()));
		lResult.add(lMgtLineLevel);
		ReviewResultVb lMgtLine = new ReviewResultVb(rsb.getString("mgtLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLine());
		lResult.add(lMgtLine);
		ReviewResultVb lMgtSequence = new ReviewResultVb(rsb.getString("mgtSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(pendingCollection.get(0).getMgtSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineLevel() == -1?"":String.valueOf(approvedCollection.get(0).getMgtSequence()));
		lResult.add(lMgtSequence);
		ReviewResultVb lMgtOperand = new ReviewResultVb(rsb.getString("operand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOperand(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOperand());
		lResult.add(lMgtOperand);
		ReviewResultVb lMGTLineStart = new ReviewResultVb(rsb.getString("mgtLineStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineStart());
		lResult.add(lMGTLineStart);
		ReviewResultVb lMGTLineEnd = new ReviewResultVb(rsb.getString("mgtLineEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLineEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLineEnd());
		lResult.add(lMGTLineEnd);
		ReviewResultVb lMgtStatus = new ReviewResultVb(rsb.getString("mgtStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getMgtCalcStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getMgtCalcStatus()));
		lResult.add(lMgtStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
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
	public ExceptionCode getQueryResults(MgtLinesVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<MgtLinesVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			MgtLinesVb vObjectTemp = collTemp.get(0);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(vObjectTemp.getSourceType() == 1){
				MgtCalculationsVb calculationsVb = new MgtCalculationsVb();
				calculationsVb.setTotalRows(vObject.getTotalRows());
				calculationsVb.setCurrentPage(vObject.getCurrentPage());
				calculationsVb.setMgtLine(vObject.getMgtLine());
				calculationsVb.setMgtLineLevel(vObject.getMgtLineLevel());
				calculationsVb.setVerificationRequired(vObject.isVerificationRequired());
				List<MgtCalculationsVb> mgtCalculations = getMgtCalculationsDao().getQueryResults(calculationsVb,1);
				exceptionCode.setResponse(mgtCalculations);
				vObjectTemp.setTotalRows(calculationsVb.getTotalRows());
				vObjectTemp.setCurrentPage(calculationsVb.getCurrentPage());
				getMgtCalculationsDao().setPendingRecordCount(vObjectTemp);
				getMgtCalculationsDao().setCalculationRecordCount(vObjectTemp);
			}
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			exceptionCode.setOtherInfo(vObjectTemp);
			return exceptionCode;
		}
	}
	@Override
	protected ExceptionCode doValidate(MgtLinesVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getMgtLinesDao().doDeleteUplRecords(vObject);
			exceptionCode = getMgtLinesDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getMgtLinesDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getMgtLinesDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(MgtLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtLinesVb> deepCopy = new DeepCopy<MgtLinesVb>();
		MgtLinesVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			getMgtLinesDao().doDeleteUplRecords(vObject);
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
			exceptionCode.setResponse(vObject.getMgtCalculations());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMgtCalculations());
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
	public ExceptionCode insertRecord(MgtLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtLinesVb> deepCopy = new DeepCopy<MgtLinesVb>();
		MgtLinesVb clonedObject = null;
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			getScreenDao().setStrCurrentOperation("Add");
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
			exceptionCode.setResponse(vObject.getMgtCalculations());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMgtCalculations());
			return exceptionCode;
		}
	}
	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteRecord(MgtLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtLinesVb> deepCopy = new DeepCopy<MgtLinesVb>();
		MgtLinesVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			getMgtLinesDao().doDeleteUplRecords(vObject);
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doDeleteRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getMgtCalculations());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMgtCalculations());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(MgtLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtLinesVb> deepCopy = new DeepCopy<MgtLinesVb>();
		MgtLinesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getMgtCalculations());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMgtCalculations());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(MgtLinesVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MgtLinesVb> deepCopy = new DeepCopy<MgtLinesVb>();
		MgtLinesVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getMgtCalculations());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getMgtCalculations());
			return exceptionCode;
		}
	}
	public MgtLinesDao getMgtLinesDao() {
		return mgtLinesDao;
	}
	public void setMgtLinesDao(MgtLinesDao mgtLinesDao) {
		this.mgtLinesDao = mgtLinesDao;
	}
	public MgtCalculationsDao getMgtCalculationsDao() {
		return mgtCalculationsDao;
	}
	public void setMgtCalculationsDao(MgtCalculationsDao mgtCalculationsDao) {
		this.mgtCalculationsDao = mgtCalculationsDao;
	}

}
