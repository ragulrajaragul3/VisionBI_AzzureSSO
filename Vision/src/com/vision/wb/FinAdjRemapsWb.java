package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinAdjFilterRemapsDao;
import com.vision.dao.FinAdjRemapsDao;
import com.vision.dao.FrlMemoMappingsNewDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PMTaskListVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.FinAdjRemapsVb;
import com.vision.vb.FrlMemoMappingsNewVb;
import com.vision.vb.ReviewResultVb;

public class FinAdjRemapsWb extends AbstractDynaWorkerBean<FinAdjRemapsVb>{
	private FinAdjRemapsDao finAdjRemapsDao;
	private FinAdjFilterRemapsDao finAdjFilterRemapsDao;
	private FrlMemoMappingsNewDao frlMemoMappingsNewDao;
	public static Logger logger = Logger.getLogger(ErrorCodesWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(171); // 0
			arrListLocal.add(collTemp);		
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(173);  // 1
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(174);  // Record Indicator
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3); // vision sBu
			arrListLocal.add(collTemp);					
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(401);  // posted status
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);  // Grid Status
			arrListLocal.add(collTemp); // 31
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7); // Grid Record Indicator 
			arrListLocal.add(collTemp); // 32
			collTemp = getFrlMemoMappingsNewDao().getFrlMemoMappingsTables(); // 7
			arrListLocal.add(collTemp); // 33
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_REMAPS");
			arrListLocal.add(collTemp); // 9
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public FrlMemoMappingsNewDao getFrlMemoMappingsNewDao() {
		return frlMemoMappingsNewDao;
	}
	public void setFrlMemoMappingsNewDao(FrlMemoMappingsNewDao frlMemoMappingsNewDao) {
		this.frlMemoMappingsNewDao = frlMemoMappingsNewDao;
	}
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FinAdjRemapsVb> approvedCollection, List<FinAdjRemapsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection.size()!=0)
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
        ReviewResultVb lAdjReference = new ReviewResultVb(rsb.getString("adjReference"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAdjReference(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAdjReference());
        lResult.add(lAdjReference);
        ReviewResultVb lFaReasonCode = new ReviewResultVb(rsb.getString("faReasonCode"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFaReasonCode()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFaReasonCode()));
        lResult.add(lFaReasonCode);
        ReviewResultVb lOriginatingOuc = new ReviewResultVb(rsb.getString("originatingOUC"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOriginatingOuc(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOriginatingOuc());
        lResult.add(lOriginatingOuc);
        ReviewResultVb lSupplement = new ReviewResultVb(rsb.getString("supplement"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSupplement(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSupplement());
        lResult.add(lSupplement);
        
        ReviewResultVb lRemapCustomerIdMgt = new ReviewResultVb(rsb.getString("remapCustomerMgt"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapCustomerIdMgt(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapCustomerIdMgt());
        lResult.add(lRemapCustomerIdMgt);
        ReviewResultVb lRemapCustomerId = new ReviewResultVb(rsb.getString("remapCustomerId"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapCustomerId(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapCustomerId());
        lResult.add(lRemapCustomerId);
        ReviewResultVb lRemapGlEnrichId = new ReviewResultVb(rsb.getString("remapGLEnrichId"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapGlEnrichId(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapGlEnrichId());
        lResult.add(lRemapGlEnrichId);
        ReviewResultVb lRemapPlGl = new ReviewResultVb(rsb.getString("remapPLGL"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapPlGl(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapPlGl());
        lResult.add(lRemapPlGl);
        ReviewResultVb lRemapBsGl = new ReviewResultVb(rsb.getString("remapBSGL"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapBsGl(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapBsGl());
        lResult.add(lRemapBsGl);
        ReviewResultVb lRemapVisionOuc = new ReviewResultVb(rsb.getString("remapVisionOUC"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapVisionOuc(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapVisionOuc());
        lResult.add(lRemapVisionOuc);
        ReviewResultVb lRemapVisionSbu = new ReviewResultVb(rsb.getString("RemapVisionSBU"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapVisionSbu() == ""?"":String.valueOf(pendingCollection.get(0).getRemapVisionSbu()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapVisionSbu() == ""?"":String.valueOf(approvedCollection.get(0).getRemapVisionSbu()));
        lResult.add(lRemapVisionSbu);
        ReviewResultVb lRemapAccountOfficer = new ReviewResultVb(rsb.getString("remapAccountOfficer"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapAccountOfficer(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapAccountOfficer());
        lResult.add(lRemapAccountOfficer);
        ReviewResultVb lRemapCostCenter = new ReviewResultVb(rsb.getString("RemapCostCenter"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapCostCenter(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapCostCenter());
        lResult.add(lRemapCostCenter);
        ReviewResultVb lRemapContractId = new ReviewResultVb(rsb.getString("RemapContractId"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapContractId(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapContractId());
        lResult.add(lRemapContractId);
        ReviewResultVb lRemapOfficeAccountStart = new ReviewResultVb(rsb.getString("RemapOfficeAccount"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapOfficeAccount(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapOfficeAccount());
        lResult.add(lRemapOfficeAccountStart);
        ReviewResultVb lRemapPoolCode = new ReviewResultVb(rsb.getString("RemapPoolCode"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapPoolCode(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapPoolCode());
        lResult.add(lRemapPoolCode);
        ReviewResultVb lRemapFinancialAttribute1 = new ReviewResultVb(rsb.getString("RemapFinancialAttribute1"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapFinancialAttribute1(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapFinancialAttribute1());
        lResult.add(lRemapFinancialAttribute1);
        ReviewResultVb lRemapFinancialAttribute2 = new ReviewResultVb(rsb.getString("RemapFinancialAttribute2"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapFinancialAttribute2(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapFinancialAttribute2());
        lResult.add(lRemapFinancialAttribute2);
        ReviewResultVb lRemapFinancialAttribute3 = new ReviewResultVb(rsb.getString("RemapFinancialAttribute3"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRemapFinancialAttribute3(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRemapFinancialAttribute3());
        lResult.add(lRemapFinancialAttribute3);
        ReviewResultVb lFinancialsMonthly = new ReviewResultVb(rsb.getString("financialsMonthly"),"Y".equalsIgnoreCase(pendingCollection.get(0).getFinancialsMonthly())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getFinancialsMonthly())?"Yes":"No"));
        lResult.add(lFinancialsMonthly);
        ReviewResultVb lFinancialsDaily = new ReviewResultVb(rsb.getString("financialsDaily"),"Y".equalsIgnoreCase(pendingCollection.get(0).getFinancialsDaily())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getFinancialsDaily())?"Yes":"No"));
        lResult.add(lFinancialsDaily);
        ReviewResultVb lFinancialsHistory = new ReviewResultVb(rsb.getString("financialsHistory"),"Y".equalsIgnoreCase(pendingCollection.get(0).getFinancialsHistory())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getFinancialsHistory())?"Yes":"No"));
        lResult.add(lFinancialsHistory);
        ReviewResultVb lYearMonthStart = new ReviewResultVb(rsb.getString("yearMonthStart"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYearMonthStart(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYearMonthStart());
        lResult.add(lYearMonthStart);
        ReviewResultVb lYearMonthEnd = new ReviewResultVb(rsb.getString("yearMonthEnd"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYearMonthEnd(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYearMonthEnd());
        lResult.add(lYearMonthEnd);
        ReviewResultVb lPostedStatus = new ReviewResultVb(rsb.getString("postedStatus"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getPostedStatus()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getPostedStatus()));
        lResult.add(lPostedStatus); 
        ReviewResultVb lFinAdjRemapsStatus = new ReviewResultVb(rsb.getString("status"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5),pendingCollection.get(0).getFinAdjRemapsStatus()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5),approvedCollection.get(0).getFinAdjRemapsStatus()));
        lResult.add(lFinAdjRemapsStatus); 
        ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),pendingCollection.get(0).getRecordIndicator()),
                    (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),approvedCollection.get(0).getRecordIndicator()));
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
	public List<ReviewResultVb> reviewRecordChild(FrlMemoMappingsNewVb vObject){
		try{
			List<FrlMemoMappingsNewVb> approvedCollection = getFinAdjFilterRemapsDao().getQueryResultsForReview(vObject,1);
			List<FrlMemoMappingsNewVb> pendingCollection = getFinAdjFilterRemapsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsChild(approvedCollection,pendingCollection);
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}
	private List<ReviewResultVb> transformToReviewResultsChild(List<FrlMemoMappingsNewVb> approvedCollection, List<FrlMemoMappingsNewVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getFinAdjFilterRemapsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getFinAdjFilterRemapsDao().fetchMakerVerifierNames(approvedCollection.get(0));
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
	

	@Override
	protected AbstractDao<FinAdjRemapsVb> getScreenDao() {
		return finAdjRemapsDao;
	}

	
	protected void setAtNtValues(FinAdjRemapsVb vObject) {
		vObject.setFaReasonCodeNt(171);
		vObject.setFinAdjRemapsStatusNt(173);
		vObject.setRecordIndicatorNt(174);
		vObject.setPostedStatusAt(401);
		if(vObject.getFrlMemoMappingsNewVb() != null){
			for(FrlMemoMappingsNewVb frlMemoMappingsNewVb: vObject.getFrlMemoMappingsNewVb()){
				frlMemoMappingsNewVb.setFinFrmFilterStatusNt(1);
				frlMemoMappingsNewVb.setRecordIndicatorNt(7);
			}
		}
	}
	
	protected void setVerifReqDeleteType(FinAdjRemapsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_REMAPS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(true);
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	
	@Override
	public ExceptionCode insertRecord(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjRemapsVb> deepCopy = new DeepCopy<FinAdjRemapsVb>();
		FinAdjRemapsVb clonedObject = null;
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
				vObject = getFinAdjRemapsDao().callProcedureValidation(vObject);
				getFinAdjRemapsDao().doUpdatePend(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}
	}
	
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	 
	public ExceptionCode modifyRecord(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjRemapsVb> deepCopy = new DeepCopy<FinAdjRemapsVb>();
		FinAdjRemapsVb clonedObject = null;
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
			vObject = getFinAdjRemapsDao().callProcedureValidation(vObject);
			strUpdateRecordIndicator =1+"";
			if(strRecordInicator.equalsIgnoreCase("0") && vObject.getRecordIndicator() == 2)
			{
				vObject.setRecordIndicator(2);
				vObject.setFinAdjRemapsStatus(40);
				strUpdateRecordIndicator =2+"";
				vObject.setRecordIndicator(Integer.parseInt(strUpdateRecordIndicator));
			}
			exceptionCode = getScreenDao().doUpdateRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewVb());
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
	public ExceptionCode deleteRecord(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjRemapsVb> deepCopy = new DeepCopy<FinAdjRemapsVb>();
		FinAdjRemapsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			exceptionCode = getScreenDao().doDeleteRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}
	}
	
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	
	public ExceptionCode approve(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjRemapsVb> deepCopy = new DeepCopy<FinAdjRemapsVb>();
		FinAdjRemapsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject = getFinAdjRemapsDao().callProcedureValidation(vObject);
			if(!vObject.getProStatusDesc().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject("Fin Adj Remaps", Constants.WE_HAVE_ERROR_DESCRIPTION, "Validation", "");
				exceptionCode.setOtherInfo(vObject);
				exceptionCode.setResponse(vObject.getFrlMemoMappingsNewVb());
            	return exceptionCode;
            }
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}
	}
	
	
	
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode validate(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjRemapsVb> deepCopy = new DeepCopy<FinAdjRemapsVb>();
		FinAdjRemapsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			vObject = getFinAdjRemapsDao().callProcedureValidation(vObject);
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
	
	@Override
	public ExceptionCode getQueryResults(FinAdjRemapsVb vObject){
		int intStatus = 1;
		List<FinAdjRemapsVb> collTemp = getScreenDao().getQueryResults(vObject,0);
		List<FinAdjRemapsVb> collTempHint = getFinAdjRemapsDao().getQueryResultsForHint(vObject, intStatus);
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
			frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
			List<FrlMemoMappingsNewVb> offsets = getFinAdjFilterRemapsDao().getQueryResults(frlMemoMappingsNewVb,1);
			FinAdjRemapsVb vObjectTemp = collTemp.get(0);
			vObjectTemp.setTotalRows(frlMemoMappingsNewVb.getTotalRows());
			vObjectTemp.setCurrentPage(frlMemoMappingsNewVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getFinAdjFilterRemapsDao().setPendingRecordCount(vObjectTemp);
			getFinAdjFilterRemapsDao().setOffsetRecordCount(vObjectTemp);
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			if(collTempHint != null && collTempHint.size() > 0){
				FinAdjRemapsVb vObj = collTempHint.get(0);
				vObjectTemp.setDailyOracleHint(vObj.getDailyOracleHint());
				vObjectTemp.setMonthOracleHint(vObj.getMonthOracleHint());
				vObjectTemp.setHistoryOracleHint(vObj.getHistoryOracleHint());
			}
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(offsets);
			exceptionCode.setRequest(collTempHint);
			return exceptionCode;
		}
	}

	public FinAdjRemapsDao getFinAdjRemapsDao() {
		return finAdjRemapsDao;
	}

	public void setFinAdjRemapsDao(FinAdjRemapsDao finAdjRemapsDao) {
		this.finAdjRemapsDao = finAdjRemapsDao;
	}	
	
	public ArrayList getErrorPageLoadValues(FinAdjRemapsVb dObj){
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
	public ExceptionCode getQueryResultsForErrors(FinAdjRemapsVb dobj){
		dobj.setVerificationRequired(false);
		List<FinAdjRemapsVb> collTemp = getFinAdjRemapsDao().getQueryResultsForFinAdjErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Fin Adj Remaps", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Fin Adj Remaps", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public FinAdjFilterRemapsDao getFinAdjFilterRemapsDao() {
		return finAdjFilterRemapsDao;
	}
	public void setFinAdjFilterRemapsDao(FinAdjFilterRemapsDao finAdjFilterRemapsDao) {
		this.finAdjFilterRemapsDao = finAdjFilterRemapsDao;
	}
	
	
	public ExceptionCode reject(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjRemapsVb> deepCopy = new DeepCopy<FinAdjRemapsVb>();
		FinAdjRemapsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getFrlMemoMappingsNewVb());
			return exceptionCode;
		}
	}
	
}

