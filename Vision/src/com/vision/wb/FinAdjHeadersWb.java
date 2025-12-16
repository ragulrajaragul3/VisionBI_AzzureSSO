package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.FinAdjDetailsDao;
import com.vision.dao.FinAdjHeadersDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.FinAdjDetailsVb;
import com.vision.vb.FinAdjErrorsVb;
import com.vision.vb.FinAdjHeadersVb;
import com.vision.vb.FinAdjPostingsVb;
import com.vision.vb.FinAdjValidationErrorsVb;


public class FinAdjHeadersWb extends AbstractWorkerBean<FinAdjHeadersVb>{
	private FinAdjHeadersDao finAdjHeadersDao; 
	private FinAdjDetailsDao finAdjDetailsDao;
	public static Logger logger = Logger.getLogger(FinAdjHeadersWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		String currentYear = "";
		String currentMonth = "";
		String defalutCountry = "";
		String defalutLeBook = "";
		ArrayList<Object> arrListLocal = new ArrayList<Object>(); 
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(101);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(402);
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(171);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(301);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_ADJ_HEADERS");
			arrListLocal.add(collTemp);
			// Fin Adj Postings
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);
			currentYear = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
			currentMonth = getCommonDao().findVisionVariableValue("CURRENT_MONTH");
			if(currentMonth.length()<=1)
				currentMonth = "0"+currentMonth;
			arrListLocal.add(currentYear+currentMonth);
			defalutCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
			arrListLocal.add(defalutCountry);
			defalutLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
			arrListLocal.add(defalutLeBook);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	@Override
	protected AbstractDao<FinAdjHeadersVb> getScreenDao() {
		return finAdjHeadersDao;
	}

	@Override
	protected void setAtNtValues(FinAdjHeadersVb object) {
		object.setRecordIndicator(0);
		object.setRecordIndicatorNt(175);
		object.setFinAdjHeadersStatusNt(101);
		object.setAdjSourceAt(402);
		object.setFaReasonCodeNt(171);
		object.setDataTypeAt(301);
		
	}

	@Override
	protected void setVerifReqDeleteType(FinAdjHeadersVb vObject) {
		vObject.setVerificationRequired(false);		
	}

	public FinAdjHeadersDao getFinAdjHeadersDao() {
		return finAdjHeadersDao;
	}

	public void setFinAdjHeadersDao(FinAdjHeadersDao finAdjHeadersDao) {
		this.finAdjHeadersDao = finAdjHeadersDao;
	}
	
	public ExceptionCode getQueryResults(FinAdjHeadersVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		ExceptionCode exceptionCode = null;
		FinAdjDetailsVb finDetailsVb = new FinAdjDetailsVb();
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		FinAdjHeadersVb vObjTemp = null;
		List<FinAdjHeadersVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			vObjTemp = collTemp.get(0);
			if(vObject.getFinAdjDetailsList().size()>0){
				finDetailsVb = vObject.getFinAdjDetailsList().get(0);
			}
			finDetailsVb.setMaxRecords(50);
			finDetailsVb.setYearMonth(vObject.getYearMonth());
			finDetailsVb.setCountry(vObject.getCountry());
			finDetailsVb.setLeBook(vObject.getLeBook());
			finDetailsVb.setAdjReference(vObject.getAdjReference());
			finDetailsVb.setAdjSource(vObject.getAdjSource());
			finDetailsVb.setVerificationRequired(vObject.isVerificationRequired());
			finDetailsVb.setTotalRows(vObject.getTotalRows());
			finDetailsVb.setCurrentPage(vObject.getCurrentPage());
			List<FinAdjDetailsVb> collTempFinAdjDetails = getFinAdjDetailsDao().getQueryResults(finDetailsVb);
			exceptionCode = CommonUtils.getResultObject("Fin Adj Details", Constants.SUCCESSFUL_OPERATION, "Query", "");
			vObjTemp.setTotalRows(finDetailsVb.getTotalRows());
			vObjTemp.setCurrentPage(finDetailsVb.getCurrentPage());
			getScreenDao().fetchMakerVerifierNames(vObjTemp);
			vObjTemp.setFinAdjDetailsList(collTempFinAdjDetails);
			setAuthAndUnAuthDetailsCount(vObjTemp);
			setActivePendingDetail(vObjTemp, exceptionCode, currentUserId);
			vObjTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjTemp.setStaticDelete(vObject.isStaticDelete());
			vObjTemp.setNewRecordFlag("N");
			exceptionCode.setOtherInfo(vObjTemp);
			return exceptionCode;
		}
	}
	private void setAuthAndUnAuthDetailsCount(FinAdjHeadersVb vObject){
		int count = 0;
		try{
			count = getFinAdjHeadersDao().getAuthAndUnAuthDetailsCount(vObject , true);
			if(count !=0){
				vObject.setAuthorizeDetailCount(count);
			}
			count = getFinAdjHeadersDao().getAuthAndUnAuthDetailsCount(vObject , false);
			if(count !=0){
				vObject.setUnAuthorizeDetailCount(count);
			}
		}catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	private void setActivePendingDetail(FinAdjHeadersVb vObject,ExceptionCode exceptionCode,int currentUserId){
		try{
			FinAdjDetailsVb lFinAdjDetailsVb = getFinAdjHeadersDao().getPendingDetail(vObject);
			if(lFinAdjDetailsVb != null){
				exceptionCode.setRequest(lFinAdjDetailsVb);
				int count = getFinAdjHeadersDao().countOfUnAuthPOByMaker(lFinAdjDetailsVb,currentUserId);
				if(count != 0){
					vObject.setUnAuthorizationPOCount(count);
				}
			}
		}catch (Exception ex) {
			ex.printStackTrace();
		}
	}	
	public FinAdjDetailsDao getFinAdjDetailsDao() {
		return finAdjDetailsDao;
	}

	public void setFinAdjDetailsDao(FinAdjDetailsDao finAdjDetailsDao) {
		this.finAdjDetailsDao = finAdjDetailsDao;
	}	
	public ArrayList getErrorPageLoadValues(FinAdjHeadersVb dobj){
		dobj.setVerificationRequired(false);
		ArrayList<Object> arrListLocal = new ArrayList<Object>(); 
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		dobj.setActionId("SC"+currentUserId);
		List<FinAdjValidationErrorsVb> collTemp = getFinAdjHeadersDao().getQueryResultsForFinAdjErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjPostings"), 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return arrListLocal;
		}else{
			arrListLocal = parseErrorsByTable(collTemp);
			return arrListLocal;
		}
	}
	public ArrayList getFinAdjHeaderErrorPageLoadValues(FinAdjHeadersVb dobj){
		dobj.setVerificationRequired(false);
		ArrayList<Object> arrListLocal = new ArrayList<Object>(); 
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		dobj.setActionId("SC"+currentUserId);
		List<FinAdjErrorsVb> collTempErrors = getFinAdjHeadersDao().getQueryResultsForFinAdjErrors(getErrorObject(dobj));
		List<FinAdjValidationErrorsVb> collTemp = getFinAdjHeadersDao().getQueryResultsForFinAdjErrors(dobj);		
		if(collTemp.size() == 0){
			return arrListLocal;
		}else{
			arrListLocal = parseValidationErrorsByTable(collTempErrors,collTemp);
			return arrListLocal;
		}
	}
	private ArrayList parseValidationErrorsByTable(List<FinAdjErrorsVb> arrList, List<FinAdjValidationErrorsVb> arrListHeaderErrors) {
		ArrayList<Object> arrListLocal = new ArrayList<Object>(); 
		List<FinAdjErrorsVb> listFinAdjHeader = new ArrayList<FinAdjErrorsVb>();
		List<FinAdjErrorsVb> listFinAdjDetails = new ArrayList<FinAdjErrorsVb>();
		List<FinAdjErrorsVb> listFinAdjPostings = new ArrayList<FinAdjErrorsVb>();
		List<FinAdjErrorsVb> listMisc = new ArrayList<FinAdjErrorsVb>();

		if (arrList != null && !arrList.isEmpty()){
			for (FinAdjErrorsVb vObjectErrors : arrList) {
				if(vObjectErrors.getErrorDescription() == null ||  vObjectErrors.getErrorDescription().isEmpty()){
					listMisc.add(vObjectErrors);
				}else if(vObjectErrors.getAdjId() <=0 ){
					listFinAdjHeader.add(vObjectErrors);
				}else if(Integer.parseInt(vObjectErrors.getSequenceFa()) <=0 ){
					listFinAdjDetails.add(vObjectErrors);
				}else{
					listFinAdjPostings.add(vObjectErrors);
				}
			}
		}
		if (arrListHeaderErrors != null && !arrListHeaderErrors.isEmpty()){
			for (FinAdjValidationErrorsVb vObjectErrors : arrListHeaderErrors) {
				if ("H".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
					listFinAdjHeader.add(convertToFinAdjErrorsVb(vObjectErrors));
				} else if ("D".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
					listFinAdjDetails.add(convertToFinAdjErrorsVb(vObjectErrors));
				}
			}
		}
		arrListLocal.add(listFinAdjHeader);
		arrListLocal.add(listFinAdjDetails);
		arrListLocal.add(listFinAdjPostings);
		arrListLocal.add(listMisc);
		return arrListLocal;
	}
	private FinAdjErrorsVb convertToFinAdjErrorsVb(FinAdjValidationErrorsVb vObjectErrors){
		if(vObjectErrors == null) return null;
		FinAdjErrorsVb lFinAdjErrorsVb = new FinAdjErrorsVb();
		lFinAdjErrorsVb.setYearMonth(vObjectErrors.getYearMonth());
		lFinAdjErrorsVb.setCountry(vObjectErrors.getCountry());
		lFinAdjErrorsVb.setLeBook(vObjectErrors.getLeBook());
		lFinAdjErrorsVb.setAdjReference(vObjectErrors.getAdjReference());
		lFinAdjErrorsVb.setAdjSource(vObjectErrors.getAdjSource());
		lFinAdjErrorsVb.setAdjId(vObjectErrors.getAdjId());
		lFinAdjErrorsVb.setSequenceFa(vObjectErrors.getSequenceFa());
		lFinAdjErrorsVb.setErrorDescription(vObjectErrors.getErrorDesc());
		return lFinAdjErrorsVb;
	}	
	private ArrayList parseErrorsByTable(List<FinAdjValidationErrorsVb> arrList) {
		ArrayList<Object> arrListLocal = new ArrayList<Object>(); 
		if (arrList == null || arrList.size() == 0)
			return null;
		List<FinAdjValidationErrorsVb> listFinAdjHeader = new ArrayList<FinAdjValidationErrorsVb>();
		List<FinAdjValidationErrorsVb> listFinAdjDetails = new ArrayList<FinAdjValidationErrorsVb>();
		List<FinAdjValidationErrorsVb> listFinAdjPostings = new ArrayList<FinAdjValidationErrorsVb>();
		List<FinAdjValidationErrorsVb> listMisc = new ArrayList<FinAdjValidationErrorsVb>();

		for (FinAdjValidationErrorsVb vObjectErrors : arrList) {
			if ("H".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
				listFinAdjHeader.add(vObjectErrors);
			} else if ("D".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
				listFinAdjDetails.add(vObjectErrors);
			} else if ("P".equalsIgnoreCase(vObjectErrors.getTableFlag())) {
				listFinAdjPostings.add(vObjectErrors);
			} else {
				listMisc.add(vObjectErrors);
			}
		}
		arrListLocal.add(listFinAdjHeader);
		arrListLocal.add(listFinAdjDetails);
		arrListLocal.add(listFinAdjPostings);
		arrListLocal.add(listMisc);
		return arrListLocal;
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode validate(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		String strErrorDesc = "";
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			vObject.setNewRecordFlag("N");
			vObject.setBulkUpdateFlag("N");
			vObject.setLineNumber("0");
			vObject.setActionId("SC"+currentUserId);
			if(vObject.getReversalFlag() == null || vObject.getReversalFlag().isEmpty()){vObject.setReversalFlag("N");}
			if(vObject.getFinancialsDaily() == null || vObject.getFinancialsDaily().isEmpty()){vObject.setFinancialsDaily("N");}
			getFinAdjHeadersDao().doDeleteUplRecords(vObject);
			exceptionCode=getFinAdjHeadersDao().insertUPLDataForValidation(vObject);
			getFinAdjHeadersDao().deleteErrors(vObject);
			vObject.setValidationFlag("Y");
			vObject.setPartialFlag("N");
			vObject.setVerifierFlag("N");
			vObject.setVerifier(0);			
			vObject = getFinAdjHeadersDao().callProcedureValidation(vObject);
			if("E".equalsIgnoreCase(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(20);
			}else if(!"F".equalsIgnoreCase(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(30);
			}
			if("F".equalsIgnoreCase(vObject.getStatus())){
				if(vObject.getErrorMsg() != null && vObject.getErrorMsg().indexOf("FIN_ADJ_HEADERS : Trigger Validation Failed : [") >=0){
					strErrorDesc += vObject.getErrorMsg().substring("FIN_ADJ_HEADERS : Trigger Validation Failed : [".length(), vObject.getErrorMsg().length()-1);
				}else{
					strErrorDesc += vObject.getErrorMsg();
				}				
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Validation", strErrorDesc);
				exceptionCode.setOtherInfo(vObject);
				vObject.setFinAdjHeadersStatus(20);
				getFinAdjHeadersDao().updateStatus(vObject);
				return exceptionCode;
			}else{
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.SUCCESSFUL_OPERATION, "Validation", "");
			}
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			getFinAdjHeadersDao().updateStatus(vObject);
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
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode modifyRecord(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			vObject.setNewRecordFlag("N");
			vObject.setBulkUpdateFlag("N");
			vObject.setLineNumber("0");
			vObject.setActionId("SC"+currentUserId);
			if(vObject.getReversalFlag() == null || vObject.getReversalFlag().isEmpty()){vObject.setReversalFlag("N");}
			if(vObject.getFinancialsDaily() == null || vObject.getFinancialsDaily().isEmpty()){vObject.setFinancialsDaily("N");}
			getFinAdjHeadersDao().doDeleteUplRecords(vObject);
			exceptionCode=getFinAdjHeadersDao().doInsertRecordUpl(vObject);
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				getFinAdjHeadersDao().doDeleteUplRecords(vObject);
				return exceptionCode;
			}
			getFinAdjHeadersDao().deleteErrors(vObject);			
			vObject.setValidationFlag("N");
			vObject.setPartialFlag("N");
			vObject.setVerifierFlag("N");
			vObject.setVerifier(currentUserId);			
			vObject = getFinAdjHeadersDao().callProcedureValidation(vObject);
			if("E".equalsIgnoreCase(vObject.getStatus()) || "W".equalsIgnoreCase(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(20);
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Modify", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}else{
				vObject.setFinAdjHeadersStatus(30);
			}
			if("F".equalsIgnoreCase(vObject.getStatus())){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Modify", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}	
			exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.SUCCESSFUL_OPERATION, "Modify", "");
			FinAdjDetailsVb finDetailsVb = new FinAdjDetailsVb();
			finDetailsVb.setCountry(vObject.getCountry());
			finDetailsVb.setLeBook(vObject.getLeBook());
			finDetailsVb.setYearMonth(vObject.getYearMonth());
			finDetailsVb.setAdjReference(vObject.getAdjReference());
			finDetailsVb.setAdjSource(vObject.getAdjSource());
			if(!"W".equalsIgnoreCase(vObject.getStatus()) && !"E".equalsIgnoreCase(vObject.getStatus())){
				vObject.setUpdatePosting(true);
			}
			finDetailsVb.setVerificationRequired(false);
			List<FinAdjDetailsVb> collTempFinAdjDetails = getFinAdjDetailsDao().getQueryResults(finDetailsVb);
			vObject.setFinAdjDetailsList(collTempFinAdjDetails);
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
	 * Delete the existing record in the Detials And Postings tables  
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteDetailPostingRecord(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			FinAdjDetailsVb vObjDetail = new FinAdjDetailsVb();
			vObjDetail.setCountry(vObject.getCountry());
			vObjDetail.setLeBook(vObject.getLeBook());
			vObjDetail.setAdjReference(vObject.getAdjReference());
			vObjDetail.setYearMonth(vObject.getYearMonth());
			vObjDetail.setAdjSource(vObject.getAdjSource());
			if(vObject.getFinAdjDetailsList() != null && !vObject.getFinAdjDetailsList().isEmpty())
			vObjDetail.setAdjId(vObject.getFinAdjDetailsList().get(vObject.getFinAdjDetailsList().size()-1).getAdjId());

			FinAdjPostingsVb vObjPostings = new FinAdjPostingsVb();
			vObjPostings.setCountry(vObject.getCountry());
			vObjPostings.setLeBook(vObject.getLeBook());
			vObjPostings.setYearMonth(vObject.getYearMonth());
			vObjPostings.setAdjReference(vObject.getAdjReference());
			vObjPostings.setAdjSource(vObject.getAdjSource());
			vObjPostings.setAdjId(vObjDetail.getAdjId());
			exceptionCode = getFinAdjHeadersDao().doDeleteDetailPostingRecord(vObjDetail, vObjPostings);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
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
	 * Delete the existing record in the Header and Detials And Postings tables  
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteHeaderDetailPostingRecord(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			FinAdjDetailsVb vObjDetail = new FinAdjDetailsVb();
			vObjDetail.setCountry(vObject.getCountry());
			vObjDetail.setLeBook(vObject.getLeBook());
			vObjDetail.setAdjReference(vObject.getAdjReference());
			vObjDetail.setYearMonth(vObject.getYearMonth());
			vObjDetail.setAdjSource(vObject.getAdjSource());
			if(vObject.getFinAdjDetailsList() != null && !vObject.getFinAdjDetailsList().isEmpty())
			vObjDetail.setAdjId(vObject.getFinAdjDetailsList().get(vObject.getFinAdjDetailsList().size()-1).getAdjId());

			FinAdjPostingsVb vObjPostings = new FinAdjPostingsVb();
			vObjPostings.setCountry(vObject.getCountry());
			vObjPostings.setLeBook(vObject.getLeBook());
			vObjPostings.setYearMonth(vObject.getYearMonth());
			vObjPostings.setAdjReference(vObject.getAdjReference());
			vObjPostings.setAdjSource(vObject.getAdjSource());
			vObjPostings.setAdjId(vObjDetail.getAdjId());
			
			exceptionCode = getFinAdjHeadersDao().doDeleteHeaderDetailPostingRecord(vObject, vObjDetail, vObjPostings);
			exceptionCode.setOtherInfo(vObject);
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
	 * Delete the existing record in the Header table  
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteHeaderRecord(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			exceptionCode = getFinAdjHeadersDao().doDeleteApprRecord(vObject);
			exceptionCode.setOtherInfo(vObject);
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
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode insertRecord(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			vObject.setNewRecordFlag("Y");
			vObject.setBulkUpdateFlag("N");
			vObject.setLineNumber("0");
			vObject.setActionId("SC"+currentUserId);
			vObject.setMaker(currentUserId);
			if("-1".equalsIgnoreCase(vObject.getReversalFlag())){vObject.setReversalFlag("N");}
			if("-1".equalsIgnoreCase(vObject.getFinancialsDaily())){vObject.setFinancialsDaily("N");}
			getFinAdjHeadersDao().doDeleteUplRecords(vObject);
			exceptionCode=getFinAdjHeadersDao().insertUPLDataForInsert(vObject);
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				getFinAdjHeadersDao().doDeleteUplRecords(vObject);
				return exceptionCode;
			}
			getFinAdjHeadersDao().deleteErrors(vObject);			
			vObject.setValidationFlag("N");
			vObject.setPartialFlag("N");
			vObject.setVerifierFlag("N");
			vObject.setVerifier(0);
			vObject = getFinAdjHeadersDao().callProcedureValidation(vObject);
			if("E".equalsIgnoreCase(vObject.getStatus()) || "W".equalsIgnoreCase(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(20);
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Add", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}else{
				vObject.setFinAdjHeadersStatus(30);
			}
			if("F".equalsIgnoreCase(vObject.getStatus())){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Add", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}	
			FinAdjDetailsVb finDetailsVb = new FinAdjDetailsVb();
			finDetailsVb.setCountry(clonedObject.getCountry());
			finDetailsVb.setLeBook(clonedObject.getLeBook());
			finDetailsVb.setYearMonth(clonedObject.getYearMonth());
			finDetailsVb.setAdjReference(clonedObject.getAdjReference());
			finDetailsVb.setAdjSource(clonedObject.getAdjSource());
			vObject.setUpdatePosting(true);
			finDetailsVb.setVerificationRequired(false);
			List<FinAdjDetailsVb> collTempFinAdjDetails = getFinAdjDetailsDao().getQueryResults(finDetailsVb);
			vObject.setNewRecordFlag("N");
			vObject.setFinAdjDetailsList(collTempFinAdjDetails);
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
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(FinAdjHeadersVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FinAdjHeadersVb> deepCopy = new DeepCopy<FinAdjHeadersVb>();
		FinAdjHeadersVb clonedObject = null;
		int currentUserId = SessionContextHolder.getContext().getVisionId();
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			FinAdjDetailsVb finAdjDetailsVb = getFinAdjHeadersDao().getPendingDetail(vObject);
			exceptionCode = getFinAdjHeadersDao().isMakerAuthorizing(vObject, finAdjDetailsVb);
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				return exceptionCode;
			}

			vObject.setActionId("SC"+currentUserId);
			getFinAdjHeadersDao().doDeleteUplRecords(vObject);
			vObject.setNewRecordFlag("N");
			vObject.setBulkUpdateFlag("N");
			vObject.setLineNumber("0");				
			exceptionCode=getFinAdjHeadersDao().insertUPLDataForAuth(vObject);
			if(exceptionCode.getErrorCode()!=Constants.SUCCESSFUL_OPERATION){
				getFinAdjHeadersDao().doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			getFinAdjHeadersDao().deleteErrors(vObject);
			vObject.setValidationFlag("Y");
			vObject.setPartialFlag("N");
			vObject.setVerifierFlag("Y");
			vObject.setVerifier(currentUserId);
			vObject = getFinAdjHeadersDao().callProcedureValidation(vObject);
			if("E".equals(vObject.getStatus()) || "F".equals(vObject.getStatus())){
				vObject.setFinAdjHeadersStatus(20);
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Authorization", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;

			}
			if("W".equals(vObject.getStatus()) && !vObject.isWarningsProcessed()){
				vObject.setFinAdjHeadersStatus(20);
				vObject.setAuthorizationEnable(true);
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Authorization", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			vObject.setFinAdjId(finAdjDetailsVb.getAdjId());
			vObject = getFinAdjHeadersDao().callPreAuthFinAdjRef(vObject);
			if("E".equalsIgnoreCase(vObject.getStatus()) || "F".equalsIgnoreCase(vObject.getStatus()) ||
					"W".equalsIgnoreCase(vObject.getStatus())){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Authorization", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			vObject.setFinAdjId(finAdjDetailsVb.getAdjId());
			vObject.setVerifier(currentUserId);
			vObject = getFinAdjHeadersDao().callPreAuthFinAdj(vObject);
			if("E".equalsIgnoreCase(vObject.getStatus()) || "F".equalsIgnoreCase(vObject.getStatus()) ||
					"W".equalsIgnoreCase(vObject.getStatus())){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Authorization", vObject.getErrorMsg());
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
			exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("finAdjHeaders"), Constants.SUCCESSFUL_OPERATION, "Authorization", "");
			vObject.setFinAdjHeadersStatus(40);
			finAdjDetailsVb.setFinAdjDetailsStatus(40);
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
	
	private FinAdjErrorsVb getErrorObject(FinAdjHeadersVb vObject){
		if(vObject == null) return null;
		FinAdjErrorsVb lObject =new FinAdjErrorsVb();
		lObject.setCountry(vObject.getCountry());
		lObject.setLeBook(vObject.getLeBook());
		lObject.setYearMonth(vObject.getYearMonth());
		lObject.setAdjSourceAt(vObject.getAdjSourceAt());
		lObject.setAdjSource(vObject.getAdjSource());
		lObject.setAdjReference(vObject.getAdjReference());
		return lObject;
	}	
	public ExceptionCode isUpdateRequired(ExceptionCode eCode){
		boolean isUpdaterequired = false;
		FinAdjHeadersVb vSessionHeaders = (FinAdjHeadersVb) eCode.getResponse();
		FinAdjHeadersVb vObject = (FinAdjHeadersVb) eCode.getRequest();
		if(vSessionHeaders == null || "Y".equalsIgnoreCase(vObject.getNewRecordFlag())){
			isUpdaterequired = true;
		}else{
			if(vSessionHeaders.compare(vObject)){
				if(vSessionHeaders.getFinAdjDetailsList() == null || vSessionHeaders.getFinAdjDetailsList().isEmpty()
					|| vObject.getFinAdjDetailsList() == null ||  vObject.getFinAdjDetailsList().isEmpty()){
					isUpdaterequired = true;
				}else{
					List<FinAdjDetailsVb> lDetails = vSessionHeaders.getFinAdjDetailsList();
					FinAdjDetailsVb lDetailsSession = lDetails.get(lDetails.size() - 1);
					FinAdjDetailsVb lDetailVb = vObject.getFinAdjDetailsList().get(vObject.getFinAdjDetailsList().size() - 1 );
					if(lDetailVb.getFinAdjDetailsStatus() != 40){
						isUpdaterequired = !lDetailVb.compare(lDetailsSession);
					}
					FinAdjDetailsVb vObjDetail = new FinAdjDetailsVb();
					vObjDetail.setCountry(vObject.getCountry());
					vObjDetail.setLeBook(vObject.getLeBook());
					vObjDetail.setAdjReference(vObject.getAdjReference());
					vObjDetail.setYearMonth(vObject.getYearMonth());
					vObjDetail.setAdjSource(vObject.getAdjSource());			
					ArrayList<FinAdjDetailsVb> lActiveDetails =   (ArrayList<FinAdjDetailsVb>) getFinAdjDetailsDao().getActiveResults(vObjDetail);
					if(lActiveDetails == null || lActiveDetails.isEmpty()){
						isUpdaterequired = true;
					}
					
				}
			}
		}
		if(isUpdaterequired && "Clear".equalsIgnoreCase(eCode.getErrorMsg())){
			vObject.setNewRecordFlag("Y");
			vObject.setBulkUpdateFlag("N");
			vObject.setLineNumber("0");
			if(vObject.getReversalFlag() == null || vObject.getReversalFlag().isEmpty()){vObject.setReversalFlag("N");}
			if(vObject.getFinancialsDaily() == null || vObject.getFinancialsDaily().isEmpty()){vObject.setFinancialsDaily("N");}
			ExceptionCode rObject = insertRecord(vObject);
			if (rObject != null &&  rObject.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				List<FinAdjDetailsVb> lDetails = (List<FinAdjDetailsVb>) getFinAdjDetailsDao().getQueryPopupResultsForPgn(vObject);
				vObject.setFinAdjDetailsList(lDetails);
				vObject.setNewRecordFlag("N");
				rObject.setOtherInfo(vObject);
			}
			return rObject;
		}else{
			vObject.setNewRecordFlag("N");
			vObject.setBulkUpdateFlag("N");
			vObject.setLineNumber("0");
			if(vObject.getReversalFlag() == null || vObject.getReversalFlag().isEmpty()){vObject.setReversalFlag("N");}
			if(vObject.getFinancialsDaily() == null || vObject.getFinancialsDaily().isEmpty()){vObject.setFinancialsDaily("N");}
			ExceptionCode rObject = modifyRecord(vObject);
			if (rObject != null &&  rObject.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				List<FinAdjDetailsVb> lDetails = (List<FinAdjDetailsVb>) getFinAdjDetailsDao().getQueryPopupResultsForPgn(vObject);
				vObject.setFinAdjDetailsList(lDetails);
				rObject.setOtherInfo(vObject);
			}
			return rObject;
			
		}
	}	
	@Override
	protected void doFormateData(FinAdjHeadersVb vObject){
		if("N".equalsIgnoreCase(vObject.getFinancialsDaily())){
			vObject.setFinDlyEndDate("");
		}
	}
}