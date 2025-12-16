package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FinAdjOffsetsDao;
import com.vision.dao.MrlAttributeLevelsDao;
import com.vision.dao.FrlAttributeLevelsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.FinAdjOffsetsVb;
import com.vision.vb.ReviewResultVb;

public class FinAdjOffsetsWb extends AbstractWorkerBean<FinAdjOffsetsVb>{
	private FinAdjOffsetsDao finAdjOffsetsDao;
	private MrlAttributeLevelsDao mrlAttributeLevelsDao;
	private FrlAttributeLevelsDao frlAttributeLevelsDao;
	public static Logger logger = Logger.getLogger(AccountOfficersWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(173);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(174);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(32);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(171);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(401);
			arrListLocal.add(collTemp);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<MrlAttributeLevelsVb> list = getMrlAttributeLevelsDao().getMrlAttributeLevels();
			for(MrlAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getMrlAttributeLevel());
				vObject.setDescription(lObject.getMrlAttributeLevel()+" - "+lObject.getMrlAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);	
			List tempList1 = new ArrayList<AlphaSubTabVb>();
			List<FrlAttributeLevelsVb> list1 = getFrlAttributeLevelsDao().getFrlAttributeLevels();
			for(FrlAttributeLevelsVb lObject : list1){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getFrlAttributeLevel());
				vObject.setDescription(lObject.getFrlAttributeLevel()+" - "+lObject.getFrlAttributeLevelDesc());
				tempList1.add(vObject);
			}
			arrListLocal.add(tempList1);	
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_OFFSETS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getErrorPageLoadValues(FinAdjOffsetsVb dObj){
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
	public ExceptionCode getQueryResultsForErrors(FinAdjOffsetsVb dobj){
		dobj.setVerificationRequired(false);
		List<FinAdjOffsetsVb> collTemp = getFinAdjOffsetsDao().getQueryResultsForFinAdjErrors(dobj);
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
	protected List<ReviewResultVb> transformToReviewResults(List<FinAdjOffsetsVb> approvedCollection, List<FinAdjOffsetsVb> pendingCollection) {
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
		
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);		
		
		ReviewResultVb lPlGlStart = new ReviewResultVb(rsb.getString("plGlStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGlStart());
		lResult.add(lPlGlStart);		
		
		ReviewResultVb lPlGlEnd = new ReviewResultVb(rsb.getString("plGlEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGlEnd());
		lResult.add(lPlGlEnd);		
				
		ReviewResultVb lBsGlStart = new ReviewResultVb(rsb.getString("bsGLStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGlStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGlStart());
		lResult.add(lBsGlStart);		
		
		ReviewResultVb lBsGlEnd= new ReviewResultVb(rsb.getString("bsGLEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGlEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGlEnd());
		lResult.add(lBsGlEnd);		
		
		ReviewResultVb lMrlAttributeLevel = new ReviewResultVb(rsb.getString("mrlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),pendingCollection.get(0).getMrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(6),approvedCollection.get(0).getMrlAttributeLevel()));
		lResult.add(lMrlAttributeLevel);
		
		ReviewResultVb lMrlAttributeStart= new ReviewResultVb(rsb.getString("mrlAttributeStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttributeStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttributeStart());
		lResult.add(lMrlAttributeStart);		
		
		ReviewResultVb lMrlAttributeEnd= new ReviewResultVb(rsb.getString("mrlAttributeEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlAttributeEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlAttributeEnd());
		lResult.add(lMrlAttributeEnd);		
		
		ReviewResultVb lMrlBalType = new ReviewResultVb(rsb.getString("mrlBalType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),Integer.parseInt(pendingCollection.get(0).getMrlBalType())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),Integer.parseInt(approvedCollection.get(0).getMrlBalType())));
		lResult.add(lMrlBalType);
		
		ReviewResultVb lFrlAttributeLevel = new ReviewResultVb(rsb.getString("frlAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),pendingCollection.get(0).getFrlAttributeLevel()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),approvedCollection.get(0).getFrlAttributeLevel()));
		lResult.add(lFrlAttributeLevel);
		
		ReviewResultVb lFrlAttributeStart= new ReviewResultVb(rsb.getString("frlAttributeStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlAttributeStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlAttributeStart());
		lResult.add(lFrlAttributeStart);		
		
		ReviewResultVb lFrlAttributeEnd= new ReviewResultVb(rsb.getString("frlAttributeEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlAttributeEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlAttributeEnd());
		lResult.add(lFrlAttributeEnd);		
		
		ReviewResultVb lFrlBalType = new ReviewResultVb(rsb.getString("frlBalType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),Integer.parseInt(pendingCollection.get(0).getFrlBalType())),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(4),Integer.parseInt(approvedCollection.get(0).getFrlBalType())));
		lResult.add(lFrlBalType);
		
		ReviewResultVb lMisCcy= new ReviewResultVb(rsb.getString("misCurrency"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMisCcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMisCcy());
		lResult.add(lMisCcy);		
				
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
	public FinAdjOffsetsDao getFinAdjOffsetsDao() {
		return finAdjOffsetsDao;
	}
	public void setFinAdjOffsetsDao(FinAdjOffsetsDao finAdjOffsetsDao) {
		this.finAdjOffsetsDao = finAdjOffsetsDao;
	}
	@Override
	protected void setVerifReqDeleteType(FinAdjOffsetsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_OFFSETS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(true);
	}
	@Override
	protected void setAtNtValues(FinAdjOffsetsVb vObject){
		vObject.setRecordIndicatorNt(174);
		vObject.setFinAdjOffsetStatusNt(173);
		vObject.setOffsetTypeNt(32);
		vObject.setFaReasonCodeNt(171);
		vObject.setBalTypeNt(24);
		vObject.setPostedStatusAt(401);
	}
	@Override
	protected void doFormateData(FinAdjOffsetsVb vObject){
		if(ValidationUtil.isValid(vObject.getMrlAttributeLevel()) &&"-1".equalsIgnoreCase(vObject.getMrlAttributeLevel()))
			vObject.setMrlAttributeLevel("");
		if(ValidationUtil.isValid(vObject.getFrlAttributeLevel()) &&"-1".equalsIgnoreCase(vObject.getFrlAttributeLevel()))
			vObject.setFrlAttributeLevel("");
		if(ValidationUtil.isValid(vObject.getMrlBalType()) &&"-1".equalsIgnoreCase(vObject.getMrlBalType()))
			vObject.setMrlBalType("");		
		if(ValidationUtil.isValid(vObject.getFrlBalType()) &&"-1".equalsIgnoreCase(vObject.getFrlBalType()))
			vObject.setFrlBalType("");		
	}
	@Override
	protected AbstractDao<FinAdjOffsetsVb> getScreenDao() {
		return finAdjOffsetsDao;
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode insertRecord(FinAdjOffsetsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsVb> deepCopy = new DeepCopy<FinAdjOffsetsVb>();
		FinAdjOffsetsVb clonedObject = null;
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode != null && exceptionCode.getErrorMsg() != ""){
				return exceptionCode;
			}			
			exceptionCode = getScreenDao().doInsertRecord(vObject);
			if(exceptionCode != null && exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				vObject = getFinAdjOffsetsDao().callProcedureValidation(vObject);
				getScreenDao().doUpdateRecord(vObject);
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(FinAdjOffsetsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsVb> deepCopy = new DeepCopy<FinAdjOffsetsVb>();
		FinAdjOffsetsVb clonedObject = null;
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
//			exceptionCode = getScreenDao().doUpdateRecord(vObject);
			vObject = getFinAdjOffsetsDao().callProcedureValidation(vObject);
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
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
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
	public ExceptionCode approve(FinAdjOffsetsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsVb> deepCopy = new DeepCopy<FinAdjOffsetsVb>();
		FinAdjOffsetsVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject = getFinAdjOffsetsDao().callProcedureValidation(vObject);
			if(!vObject.getProStatusDesc().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject("Fin Adj Offsets", Constants.VALIDATION_ERRORS_FOUND, "Approve", "");
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }
			exceptionCode = getScreenDao().doApproveForTransaction(vObject,vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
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
	public ExceptionCode validate(FinAdjOffsetsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjOffsetsVb> deepCopy = new DeepCopy<FinAdjOffsetsVb>();
		FinAdjOffsetsVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			vObject = getFinAdjOffsetsDao().callProcedureValidation(vObject);
			exceptionCode = getFinAdjOffsetsDao().doValidateRecord(vObject);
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
	public ExceptionCode getQueryResults(FinAdjOffsetsVb vObject){
		List<FinAdjOffsetsVb> collTemp = getScreenDao().getQueryResults(vObject,0);
		if (collTemp.size() == 0){
			vObject.setReviewEnable(false);
		}
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(((ArrayList<FinAdjOffsetsVb>)collTemp).get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			getScreenDao().fetchMakerVerifierNames(((ArrayList<FinAdjOffsetsVb>)collTemp).get(0));
			((ArrayList<FinAdjOffsetsVb>)collTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<FinAdjOffsetsVb>)collTemp).get(0).setStaticDelete(vObject.isStaticDelete());
			((ArrayList<FinAdjOffsetsVb>)collTemp).get(0).setReviewEnable(vObject.isReviewEnable());
			exceptionCode.setOtherInfo(((ArrayList<FinAdjOffsetsVb>)collTemp).get(0));
			return exceptionCode;
		}
	}
	public MrlAttributeLevelsDao getMrlAttributeLevelsDao() {
		return mrlAttributeLevelsDao;
	}
	public void setMrlAttributeLevelsDao(MrlAttributeLevelsDao mrlAttributeLevelsDao) {
		this.mrlAttributeLevelsDao = mrlAttributeLevelsDao;
	}	
	public FrlAttributeLevelsDao getFrlAttributeLevelsDao() {
		return frlAttributeLevelsDao;
	}
	public void setFrlAttributeLevelsDao(FrlAttributeLevelsDao frlAttributeLevelsDao) {
		this.frlAttributeLevelsDao = frlAttributeLevelsDao;
	}
}
