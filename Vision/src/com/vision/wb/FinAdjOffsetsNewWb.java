package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinAdjOffsetsFilterDao;
import com.vision.dao.FinAdjOffsetsNewDao;
import com.vision.dao.FrlMemoMappingsNewDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.FinAdjOffsetsNewVb;
import com.vision.vb.FrlMemoMappingsNewVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class FinAdjOffsetsNewWb extends AbstractWorkerBean<FinAdjOffsetsNewVb>{
	private FinAdjOffsetsNewDao finAdjOffsetsNewDao;
	private FinAdjOffsetsFilterDao finAdjOffsetsFilterDao;
	private FrlMemoMappingsNewDao frlMemoMappingsNewDao;
	public static Logger logger = Logger.getLogger(FinAdjOffsetsNewWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(173); //Offset Status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(174); // Record Indicator
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(32); //Off Set Type
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(171); // Reason Code
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24); //Bal Type
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(401); //Posted Status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);  // Grid Status
			arrListLocal.add(collTemp); // 31
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7); // Grid Record Indicator 
			arrListLocal.add(collTemp); // 32
			collTemp = getFrlMemoMappingsNewDao().getFrlMemoMappingsTables(); // 7
			arrListLocal.add(collTemp); // 33
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_OFFSETS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getErrorPageLoadValues(FinAdjOffsetsNewVb dObj){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			ExceptionCode eCode = getQueryResultsForErrors(dObj); 
			arrListLocal.add(eCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResultsForErrors(FinAdjOffsetsNewVb dobj){
		dobj.setVerificationRequired(false);
		List<FinAdjOffsetsNewVb> collTemp = getFinAdjOffsetsNewDao().getQueryResultsForFinAdjErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Fin Adj Offsets", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Fin Adj Offsets", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FinAdjOffsetsNewVb> approvedCollection, List<FinAdjOffsetsNewVb> pendingCollection) {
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
		
		ReviewResultVb lOffsetType = new ReviewResultVb(rsb.getString("offsetType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getOffsetType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getOffsetType()));
		lResult.add(lOffsetType);
		
		ReviewResultVb lAdjReference = new ReviewResultVb(rsb.getString("adjReference"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAdjReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAdjReference());
		lResult.add(lAdjReference);		
				
		ReviewResultVb lFaReasonCode = new ReviewResultVb(rsb.getString("faReasonCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),pendingCollection.get(0).getFaReasonCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),approvedCollection.get(0).getFaReasonCode()));
		lResult.add(lFaReasonCode);
		
		ReviewResultVb lSupplement = new ReviewResultVb(rsb.getString("supplement"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSupplement(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSupplement());
		lResult.add(lSupplement);		
		
		ReviewResultVb lOrganisationOuc = new ReviewResultVb(rsb.getString("originatingOUC"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOriginatingOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOriginatingOuc());
		lResult.add(lOrganisationOuc);		
		
		ReviewResultVb lCurrencyOffset = new ReviewResultVb(rsb.getString("currencyOffset"),"Y".equalsIgnoreCase(pendingCollection.get(0).getCurrencyOffset())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getCurrencyOffset())?"Yes":"No"));
		lResult.add(lCurrencyOffset);		
		
		ReviewResultVb lFaFactor = new ReviewResultVb(rsb.getString("fdFactor"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getFdFactor()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getFdFactor()));
		lResult.add(lFaFactor);		
		
		ReviewResultVb lMrlBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),Integer.parseInt(pendingCollection.get(0).getBalType())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),Integer.parseInt(approvedCollection.get(0).getBalType())));
		lResult.add(lMrlBalType);
		
		ReviewResultVb lFinancialDly= new ReviewResultVb(rsb.getString("financialDly"),"Y".equalsIgnoreCase(pendingCollection.get(0).getFinancialDly())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getFinancialDly())?"Yes":"No"));
		lResult.add(lFinancialDly);		
		
		ReviewResultVb lElimanationAdj= new ReviewResultVb(rsb.getString("eliminationAdj"),"Y".equalsIgnoreCase(pendingCollection.get(0).getElemintationAdj())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getElemintationAdj())?"Yes":"No"));
		lResult.add(lElimanationAdj);		
		
		ReviewResultVb lPostedStatus= new ReviewResultVb(rsb.getString("postedStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getPostedStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getPostedStatus()));
		lResult.add(lPostedStatus);		
		
		ReviewResultVb lOffsetStatus = new ReviewResultVb(rsb.getString("finAdjOffsetStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFinAdjOffsetStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFinAdjOffsetStatus()));
		lResult.add(lOffsetStatus);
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
	@Override
	protected void setVerifReqDeleteType(FinAdjOffsetsNewVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_OFFSETS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(true);
	}
	@Override
	protected void setAtNtValues(FinAdjOffsetsNewVb vObject){
		vObject.setRecordIndicatorNt(174);
		vObject.setFinAdjOffsetStatusNt(173);
		vObject.setOffsetTypeNt(32);
		vObject.setFaReasonCodeNt(171);
		vObject.setBalTypeNt(24);
		vObject.setPostedStatusAt(401);
	}
	@Override
	protected void doFormateData(FinAdjOffsetsNewVb vObject){
		if(ValidationUtil.isValid(vObject.getBalType()) &&"-1".equalsIgnoreCase(vObject.getBalType()))
			vObject.setBalType("");		
	}
	@Override
	protected AbstractDao<FinAdjOffsetsNewVb> getScreenDao() {
		return finAdjOffsetsNewDao;
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode insertRecord(FinAdjOffsetsNewVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsNewVb> deepCopy = new DeepCopy<FinAdjOffsetsNewVb>();
		FinAdjOffsetsNewVb clonedObject = null;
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
			exceptionCode = getScreenDao().doInsertRecord(vObject);
			if(exceptionCode != null && exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				vObject = getFinAdjOffsetsNewDao().callProcedureValidation(vObject);
				getFinAdjOffsetsNewDao().doUpdatePend(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewList());
			return exceptionCode;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(FinAdjOffsetsNewVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsNewVb> deepCopy = new DeepCopy<FinAdjOffsetsNewVb>();
		FinAdjOffsetsNewVb clonedObject = null;
		String strUpdateRecordIndicator = "";
		String strRecordInicator = "";
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			strRecordInicator = vObject.getRecordIndicator()+"";
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			vObject = getFinAdjOffsetsNewDao().callProcedureValidation(vObject);
			strUpdateRecordIndicator =1+"";
			if(strRecordInicator.equalsIgnoreCase("0") && vObject.getRecordIndicator() == 2)
			{
				vObject.setRecordIndicator(2);
				vObject.setFinAdjOffsetStatus(40);
				strUpdateRecordIndicator =2+"";
				vObject.setRecordIndicator(Integer.parseInt(strUpdateRecordIndicator));
			}
			exceptionCode = getScreenDao().doUpdateRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewList());
			return exceptionCode;
		}
	}	
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(FinAdjOffsetsNewVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsNewVb> deepCopy = new DeepCopy<FinAdjOffsetsNewVb>();
		FinAdjOffsetsNewVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject = getFinAdjOffsetsNewDao().callProcedureValidation(vObject);
			if(!vObject.getProStatusDesc().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject("Fin Adj Offsets", Constants.WE_HAVE_ERROR_DESCRIPTION, "Validation", "");
				exceptionCode.setOtherInfo(vObject);
				exceptionCode.setResponse(vObject.getFrlMemoMappingsNewList());
            	return exceptionCode;
            }
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewList());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode validate(FinAdjOffsetsNewVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsNewVb> deepCopy = new DeepCopy<FinAdjOffsetsNewVb>();
		FinAdjOffsetsNewVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			vObject = getFinAdjOffsetsNewDao().callProcedureValidation(vObject);
			exceptionCode = getScreenDao().doUpdateRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			if(ValidationUtil.isValid(exceptionCode.getErrorMsg()) && exceptionCode.getErrorMsg().contains("Modify"))
				exceptionCode.setErrorMsg(exceptionCode.getErrorMsg().replaceAll("Modify", "Validate"));			
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResults(FinAdjOffsetsNewVb vObject){
		int intStatus = 1;
		List<FinAdjOffsetsNewVb> collTemp = getScreenDao().getQueryResults(vObject,0);
		if (collTemp.size() != 0){
			vObject.setNewRecord(true);
		}
		if (collTemp.size() == 0){
			vObject.setReviewEnable(false);
		}
		setVerifReqDeleteType(vObject);
		collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
			frlMemoMappingsNewVb.setTotalRows(vObject.getTotalRows());
			frlMemoMappingsNewVb.setCurrentPage(vObject.getCurrentPage());
			frlMemoMappingsNewVb.setCountry(vObject.getCountry());
			frlMemoMappingsNewVb.setLeBook(vObject.getLeBook());
			frlMemoMappingsNewVb.setAdjReference(vObject.getAdjReference());
			frlMemoMappingsNewVb.setOffsetType(vObject.getOffsetType());
			frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
			List<FrlMemoMappingsNewVb> offsets = getFinAdjOffsetsFilterDao().getQueryResults(frlMemoMappingsNewVb,1);
			FinAdjOffsetsNewVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(frlMemoMappingsNewVb.getTotalRows());
			vObjectTemp.setCurrentPage(frlMemoMappingsNewVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getFinAdjOffsetsNewDao().setPendingRecordCount(vObjectTemp);
			getFinAdjOffsetsNewDao().setOffsetRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(offsets);
			return exceptionCode;
		}
	}
	public FinAdjOffsetsNewDao getFinAdjOffsetsNewDao() {
		return finAdjOffsetsNewDao;
	}
	public void setFinAdjOffsetsNewDao(FinAdjOffsetsNewDao finAdjOffsetsNewDao) {
		this.finAdjOffsetsNewDao = finAdjOffsetsNewDao;
	}
	
	public List<ReviewResultVb> reviewRecordChild(FrlMemoMappingsNewVb vObject){
		try{
			List<FrlMemoMappingsNewVb> approvedCollection = getFinAdjOffsetsFilterDao().getQueryResultsForReview(vObject,1);
			List<FrlMemoMappingsNewVb> pendingCollection = getFinAdjOffsetsFilterDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}
	
	private List<ReviewResultVb> transformToReviewResultsChild(List<FrlMemoMappingsNewVb> approvedCollection, List<FrlMemoMappingsNewVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFinAdjOffsetsFilterDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFinAdjOffsetsFilterDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		
		ReviewResultVb lFilterSequence = new ReviewResultVb("Filter Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterSequence());
		lResult.add(lFilterSequence);
		
		ReviewResultVb lFilterColumn = new ReviewResultVb("Filter Column",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterColumn(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterColumn());
		lResult.add(lFilterColumn);
		
		ReviewResultVb lCountry = new ReviewResultVb("Country",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		
		ReviewResultVb lAdjReference = new ReviewResultVb("Adj Reference",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAdjReference(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAdjReference());
		lResult.add(lAdjReference);
		
		ReviewResultVb lFilterTable = new ReviewResultVb("Filter Table",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterTable(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterTable());
		lResult.add(lFilterTable);
		
		ReviewResultVb lConditionOperation = new ReviewResultVb("Condition Operation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConditionOperation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConditionOperation());
		lResult.add(lConditionOperation);
		
		ReviewResultVb lConditionValue1 = new ReviewResultVb("Condition Value 1",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConditionValue1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConditionValue1());
		lResult.add(lConditionValue1);
		
		ReviewResultVb lConditionValue2 = new ReviewResultVb("Condition Value 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConditionValue2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConditionValue2());
		lResult.add(lConditionValue2);
		
		ReviewResultVb lFinFrmFilterStatus = new ReviewResultVb("Fin Frm Filter Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFinFrmFilterStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFinFrmFilterStatus()));
		lResult.add(lFinFrmFilterStatus);
		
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
	public FinAdjOffsetsFilterDao getFinAdjOffsetsFilterDao() {
		return finAdjOffsetsFilterDao;
	}
	public void setFinAdjOffsetsFilterDao(FinAdjOffsetsFilterDao finAdjOffsetsFilterDao) {
		this.finAdjOffsetsFilterDao = finAdjOffsetsFilterDao;
	}
	public FrlMemoMappingsNewDao getFrlMemoMappingsNewDao() {
		return frlMemoMappingsNewDao;
	}
	public void setFrlMemoMappingsNewDao(FrlMemoMappingsNewDao frlMemoMappingsNewDao) {
		this.frlMemoMappingsNewDao = frlMemoMappingsNewDao;
	}
	

}
