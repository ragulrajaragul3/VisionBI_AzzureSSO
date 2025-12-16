package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.FeesConfigurationDao;
import com.vision.dao.FeesConfigurationDetDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.FeesConfigurationDetVb;
import com.vision.vb.FeesConfigurationVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class FeesConfigurationWb  extends AbstractDynaWorkerBean<FeesConfigurationVb>{
	
	private FeesConfigurationDao feesConfigurationDao;
	private FeesConfigurationDetDao feesConfigurationDetDao;
	
	public FeesConfigurationDetDao getFeesConfigurationDetDao() {
		return feesConfigurationDetDao;
	}

	public void setFeesConfigurationDetDao(
			FeesConfigurationDetDao feesConfigurationDetDao) {
		this.feesConfigurationDetDao = feesConfigurationDetDao;
	}

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(255);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FEES_CONFIGURATION");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public FeesConfigurationDao getFeesConfigurationDao() {
		return feesConfigurationDao;
	}

	public void setFeesConfigurationDao(FeesConfigurationDao feesConfigurationDao) {
		this.feesConfigurationDao = feesConfigurationDao;
	}

	@Override
	protected AbstractDao<FeesConfigurationVb> getScreenDao() {
		return feesConfigurationDao;
	}
	@Override
	protected void doFormateData(FeesConfigurationVb vObject) {
		if(ValidationUtil.isValid(vObject.getFlatAmount())){
			vObject.setFlatAmount(vObject.getFlatAmount().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getTax())){
			vObject.setTax(vObject.getTax().replaceAll(",", ""));
		}
		if("U".equalsIgnoreCase(vObject.getCalculationBasis())){
			vObject.setPercentage("");
		}else if("P".equalsIgnoreCase(vObject.getCalculationBasis())){
			vObject.setUnitcharge("");
		}
		if("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())){
			vObject.setPercentage("");
			vObject.setUnitcharge("");
			vObject.setMinAmount("");
			vObject.setMaxAmount("");
		}
		if(ValidationUtil.isValid(vObject.getUnitcharge())){
			vObject.setUnitcharge(vObject.getUnitcharge().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getPercentage())){
			vObject.setPercentage(vObject.getPercentage().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getMinAmount())){
			vObject.setMinAmount(vObject.getMinAmount().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getMaxAmount())){
			vObject.setMaxAmount(vObject.getMaxAmount().replaceAll(",", ""));
		}
		for(FeesConfigurationDetVb detVb : vObject.getFeesConfigurationDetList()){
			if(ValidationUtil.isValid(detVb.getFromAmount())){
				detVb.setFromAmount(detVb.getFromAmount().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(detVb.getToAmount())){
				detVb.setToAmount(detVb.getToAmount().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(detVb.getUnitcharge())){
				detVb.setUnitcharge(detVb.getUnitcharge().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(detVb.getPercentage())){
				detVb.setPercentage(detVb.getPercentage().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(detVb.getMinAmt())){
				detVb.setMinAmt(detVb.getMinAmt().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(detVb.getMaxAmt())){
				detVb.setMaxAmt(detVb.getMaxAmt().replaceAll(",", ""));
			}
			if("U".equalsIgnoreCase(vObject.getCalculationBasis())){
				detVb.setPercentage("");
			}else if("P".equalsIgnoreCase(vObject.getCalculationBasis())){
				detVb.setUnitcharge("");
			}			
		}
	}
	@Override
	protected void setAtNtValues(FeesConfigurationVb vObject) {
		vObject.setFeesConfigStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setFeesTypeAt(255);
		for(FeesConfigurationDetVb detVb : vObject.getFeesConfigurationDetList()){
			detVb.setFeesConfigDetStatusNt(1);
			detVb.setRecordIndicatorNt(7);
		}
	}	

	@Override
	protected void setVerifReqDeleteType(FeesConfigurationVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FEES_CONFIGURATION");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public List<ReviewResultVb> reviewRecordChild(FeesConfigurationDetVb vObject){
		try{
			List<FeesConfigurationDetVb> approvedCollection = getFeesConfigurationDetDao().getQueryResultsForReview(vObject,1);
			List<FeesConfigurationDetVb> pendingCollection = getFeesConfigurationDetDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}
	protected List<ReviewResultVb> transformToReviewResultsChild(List<FeesConfigurationDetVb> approvedCollection, List<FeesConfigurationDetVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFeesConfigurationDetDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFeesConfigurationDetDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lchargeID = new ReviewResultVb(rsb.getString("chargeId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChargeID(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChargeID());
		lResult.add(lchargeID);
		ReviewResultVb businessLine = new ReviewResultVb(rsb.getString("businessLine"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessLineId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessLineId());
		lResult.add(businessLine);
		ReviewResultVb lMgtOperand = new ReviewResultVb(rsb.getString("slabSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBandSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBandSequence());
		lResult.add(lMgtOperand);
		ReviewResultVb lMGTLineStart = new ReviewResultVb(rsb.getString("fromAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFromAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFromAmount());
		lResult.add(lMGTLineStart);
		ReviewResultVb lMGTLineEnd = new ReviewResultVb(rsb.getString("toAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getToAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getToAmount());
		lResult.add(lMGTLineEnd);
		ReviewResultVb lUnitcharge = new ReviewResultVb(rsb.getString("unitcharge"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUnitcharge(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUnitcharge());
		lResult.add(lUnitcharge);
		ReviewResultVb lPercentage = new ReviewResultVb(rsb.getString("percentage"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPercentage(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPercentage());
		lResult.add(lPercentage);
		ReviewResultVb lMinAmt = new ReviewResultVb(rsb.getString("minAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinAmt(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinAmt());
		lResult.add(lMinAmt);
		ReviewResultVb lMaxAmt = new ReviewResultVb(rsb.getString("maxAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxAmt(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxAmt());
		lResult.add(lMaxAmt);
		ReviewResultVb lMgtStatus = new ReviewResultVb(rsb.getString("feesConfigDetStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getFeesConfigDetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getFeesConfigDetStatus()));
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
	protected List<ReviewResultVb> transformToReviewResults(List<FeesConfigurationVb> approvedCollection, List<FeesConfigurationVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lchargeID = new ReviewResultVb(rsb.getString("chargeId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChargeID(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChargeID());
		lResult.add(lchargeID);
		ReviewResultVb businessLine = new ReviewResultVb(rsb.getString("businessLine"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessLineId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessLineId());
		lResult.add(businessLine);
		ReviewResultVb lMgtLineDesc = new ReviewResultVb(rsb.getString("chargeDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChargeDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChargeDescription());
		lResult.add(lMgtLineDesc);
		ReviewResultVb lMgtLineShortDesc = new ReviewResultVb(rsb.getString("shortDescription"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getShortDescription(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getShortDescription());
		lResult.add(lMgtLineShortDesc);
		ReviewResultVb lMGTLineStart = new ReviewResultVb(rsb.getString("flatAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFlatAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFlatAmount());
		lResult.add(lMGTLineStart);
		ReviewResultVb lTax = new ReviewResultVb(rsb.getString("tax"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTax(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTax());
		lResult.add(lTax);
		ReviewResultVb lBetterWorseInd = new ReviewResultVb(rsb.getString("calculationBasis"),"U".equalsIgnoreCase(pendingCollection.get(0).getCalculationBasis())?rsb.getString("unit"):rsb.getString("percentage"),
				("U".equalsIgnoreCase(approvedCollection.get(0).getCalculationBasis())?rsb.getString("unit"):rsb.getString("percentage")));		
		lResult.add(lBetterWorseInd);
		ReviewResultVb lConversion = new ReviewResultVb(rsb.getString("calculationType"),"F".equalsIgnoreCase(pendingCollection.get(0).getCalculationType())?rsb.getString("float"):rsb.getString("slab"),
				("F".equalsIgnoreCase(approvedCollection.get(0).getCalculationType())?rsb.getString("float"):rsb.getString("slab")));		
		lResult.add(lConversion);
		ReviewResultVb lUnitcharge = new ReviewResultVb(rsb.getString("unitcharge"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getUnitcharge(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getUnitcharge());
		lResult.add(lUnitcharge);
		ReviewResultVb lPercentage = new ReviewResultVb(rsb.getString("percentage"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPercentage(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPercentage());
		lResult.add(lPercentage);
		ReviewResultVb lMinAmt = new ReviewResultVb(rsb.getString("minAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinAmount());
		lResult.add(lMinAmt);
		ReviewResultVb lMaxAmt = new ReviewResultVb(rsb.getString("maxAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxAmount());
		lResult.add(lMaxAmt);
		ReviewResultVb incomeExpQuery = new ReviewResultVb(rsb.getString("incomeExpQuery"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIncomeExpQuery(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIncomeExpQuery());
		lResult.add(incomeExpQuery);
		ReviewResultVb lFeesType = new ReviewResultVb(rsb.getString("feesType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), pendingCollection.get(0).getFeesType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), approvedCollection.get(0).getFeesType()));
		lResult.add(lFeesType);
		ReviewResultVb lMgtStatus = new ReviewResultVb(rsb.getString("feesConfigStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getFeesConfigStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getFeesConfigStatus()));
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
	public ExceptionCode getQueryResults(FeesConfigurationVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<FeesConfigurationVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			FeesConfigurationVb vObjectTemp = collTemp.get(0);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			if("S".equalsIgnoreCase(vObjectTemp.getCalculationType()) || "R".equalsIgnoreCase(vObjectTemp.getCalculationType())){
				FeesConfigurationDetVb feesConfigurationDetVb = new FeesConfigurationDetVb();
				feesConfigurationDetVb.setTotalRows(vObject.getTotalRows());
				feesConfigurationDetVb.setCurrentPage(vObject.getCurrentPage());
				feesConfigurationDetVb.setCountry(vObject.getCountry());
				feesConfigurationDetVb.setLeBook(vObject.getLeBook());
				feesConfigurationDetVb.setChargeID(vObject.getChargeID());
				feesConfigurationDetVb.setVerificationRequired(vObject.isVerificationRequired());
				List<FeesConfigurationDetVb> mgtCalculations = getFeesConfigurationDetDao().getQueryResults(feesConfigurationDetVb,1);
				exceptionCode.setResponse(mgtCalculations);
				vObjectTemp.setTotalRows(feesConfigurationDetVb.getTotalRows());
				vObjectTemp.setCurrentPage(feesConfigurationDetVb.getCurrentPage());
				getFeesConfigurationDetDao().setPendingRecordCount(vObjectTemp);
				getFeesConfigurationDetDao().setCalculationRecordCount(vObjectTemp);
			}
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			vObjectTemp.setInternalStatus(vObject.getInternalStatus());
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			exceptionCode.setOtherInfo(vObjectTemp);
			return exceptionCode;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FeesConfigurationVb> deepCopy = new DeepCopy<FeesConfigurationVb>();
		FeesConfigurationVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getFeesConfigurationDetList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFeesConfigurationDetList());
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
	public ExceptionCode insertRecord(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FeesConfigurationVb> deepCopy = new DeepCopy<FeesConfigurationVb>();
		FeesConfigurationVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getFeesConfigurationDetList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFeesConfigurationDetList());
			return exceptionCode;
		}
	}
	/**
	 * Delete the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteRecord(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FeesConfigurationVb> deepCopy = new DeepCopy<FeesConfigurationVb>();
		FeesConfigurationVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doDeleteApprRecord(vObject);
			}else{
				exceptionCode = getScreenDao().doDeleteRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFeesConfigurationDetList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFeesConfigurationDetList());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FeesConfigurationVb> deepCopy = new DeepCopy<FeesConfigurationVb>();
		FeesConfigurationVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFeesConfigurationDetList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFeesConfigurationDetList());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FeesConfigurationVb> deepCopy = new DeepCopy<FeesConfigurationVb>();
		FeesConfigurationVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFeesConfigurationDetList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFeesConfigurationDetList());
			return exceptionCode;
		}
	}
	@Override
	protected ExceptionCode doValidate(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			getFeesConfigurationDao().doDeleteUplRecords(vObject);
			exceptionCode = getFeesConfigurationDao().doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				getFeesConfigurationDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			getFeesConfigurationDao().doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}	
}
