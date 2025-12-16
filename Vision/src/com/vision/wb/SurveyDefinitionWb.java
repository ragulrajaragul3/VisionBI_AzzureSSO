package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.SurveyAssignmentDao;
import com.vision.dao.SurveyDefinitionDao;
import com.vision.dao.SurveyDefinitionDetailsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.SurveyAssignmentVb;
import com.vision.vb.SurveyDefinitionDetailsVb;
import com.vision.vb.SurveyDefinitionVb;

public class SurveyDefinitionWb extends AbstractDynaWorkerBean<SurveyDefinitionVb>{
	private SurveyDefinitionDao surveyDefinitionDao;
	private SurveyDefinitionDetailsDao surveyDefinitionDetailsDao;
	private SurveyAssignmentDao surveyAssignmentDao;
	
	public ArrayList<Object> getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(205,new int[]{0,1,2,3});
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(208);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(601);
			arrListLocal.add(collTemp);
			collTemp = getSurveyDefinitionDao().getGroupCodes();
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(153);
			arrListLocal.add(collTemp);
			String maximumKpis = getCommonDao().findVisionVariableValue("MAXIMUM_KPIS_IN_KPI_PROCESS_DETAILS");
			arrListLocal.add(Integer.parseInt(maximumKpis));
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("SURVEY_DEFINITIONS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<SurveyDefinitionVb> getScreenDao() {
		return surveyDefinitionDao;
	}
	@Override
	protected void setAtNtValues(SurveyDefinitionVb object) {
		object.setSurveryDefStatusNt(1);
		object.setRecordIndicatorNt(7);
		object.setSdStatusNt(208);
		if(object.getSurveryDefDetails() != null && object.getSurveryDefDetails().size()>0){
			for(SurveyDefinitionDetailsVb kpiDetailsVb:object.getSurveryDefDetails()){
				kpiDetailsVb.setSurveryDefDetStatusNt(1);
				kpiDetailsVb.setRecordIndicatorNt(7);
			}
			for(SurveyAssignmentVb routeDetailsVb:object.getSurveryAsignmentDetails()){
				routeDetailsVb.setAssignmentStatusNt(205);
				routeDetailsVb.setSurveyAssignmentStatusNt(1);
				routeDetailsVb.setRecordIndicatorNt(7);
			}			
		}		
	}
	@Override
	public ExceptionCode getQueryResults(SurveyDefinitionVb vObject){
		int intStatus = 1;
		int maximumKpis = 25;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		setVerifReqDeleteType(vObject);
		List<SurveyDefinitionVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		List<SurveyDefinitionDetailsVb> allKpiProcessDetailsList = new ArrayList<SurveyDefinitionDetailsVb>();
		if(collTemp == null || collTemp.isEmpty()  && vObject.isVerificationRequired()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			maximumKpis = (Integer.parseInt(getCommonDao().findVisionVariableValue("MAXIMUM_KPIS_IN_KPI_PROCESS_DETAILS")));
			SurveyDefinitionDetailsVb detailsVb = new SurveyDefinitionDetailsVb();
			detailsVb.setTotalRows(vObject.getTotalRows());
			detailsVb.setCurrentPage(vObject.getCurrentPage());
			detailsVb.setCountry(vObject.getCountry());
			detailsVb.setLeBook(vObject.getLeBook());
			detailsVb.setSurveryDefId(vObject.getSurveryDefId());
			detailsVb.setTotalRows(vObject.getTotalRows());
			detailsVb.setMaxRecords(maximumKpis);
			detailsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<SurveyDefinitionDetailsVb> kpiProcessDetailsList = getSurveyDefinitionDetailsDao().getQueryResults(detailsVb);
			
			SurveyDefinitionVb vObjectTemp = collTemp.get(0);
			if(kpiProcessDetailsList != null && kpiProcessDetailsList.size()>0){
				vObjectTemp.setMaxSequence(kpiProcessDetailsList.get(kpiProcessDetailsList.size()-1).getDetSeq());
			}
			vObjectTemp.setTotalRows(detailsVb.getTotalRows());
			vObjectTemp.setCurrentPage(detailsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			
			SurveyAssignmentVb lObj = new SurveyAssignmentVb();
			lObj.setCountry(vObject.getCountry());
			lObj.setLeBook(vObject.getLeBook());
			lObj.setSurveryDefId(vObject.getSurveryDefId());
			List<SurveyAssignmentVb> list = getSurveyAssignmentDao().getQueryResultsByParent(lObj);
			vObject.setSurveryAsignmentDetails(list);
			
			
			SurveyAssignmentVb routingVb = vObject.getSurveryAsignmentDetails().get(0);
			routingVb.setCountry(vObject.getCountry());
			routingVb.setLeBook(vObject.getLeBook());
			routingVb.setSurveryDefId(vObject.getSurveryDefId());
			routingVb.setVerificationRequired(vObject.isVerificationRequired());
			routingVb.setMaxRecords(50);
			List<SurveyAssignmentVb> routingList = getSurveyAssignmentDao().getQueryResults(routingVb);
			vObjectTemp.setSurveryAsignmentDetails(vObject.getSurveryAsignmentDetails());
			
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			arrListLocal.add(kpiProcessDetailsList);
			arrListLocal.add(routingList);
			arrListLocal.add(allKpiProcessDetailsList);
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(arrListLocal);
			return exceptionCode;
		}
	}
	
	public ExceptionCode multiSelectQuestionAssignment(SurveyDefinitionDetailsVb vObject){
		int intStatus = 1;
		int maximumKpis = 25;
		ExceptionCode exceptionCode = new ExceptionCode(); 
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List<SurveyDefinitionDetailsVb> collTemp = getSurveyDefinitionDetailsDao().getMultiSelectQuestionAssignment(vObject);
		if(collTemp == null || collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		exceptionCode = CommonUtils.getResultObject(getSurveyDefinitionDetailsDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setResponse(collTemp);
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	
	public ExceptionCode multiSelectStaff(SurveyAssignmentVb vObject){
		int intStatus = 1;
		int maximumKpis = 25;
		ExceptionCode exceptionCode = new ExceptionCode(); 
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List<SurveyAssignmentVb> collTemp = getSurveyAssignmentDao().getMultiSelectStaff(vObject);
		if(collTemp == null || collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		exceptionCode = CommonUtils.getResultObject(getSurveyAssignmentDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setResponse(collTemp);
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	
	@Override
	public ExceptionCode insertRecord(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<SurveyDefinitionVb> deepCopy = new DeepCopy<SurveyDefinitionVb>();
		SurveyDefinitionVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getSurveryDefDetails());
			exceptionCode.setRequest(vObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getSurveryDefDetails());
			exceptionCode.setRequest(clonedObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}
	}	
	/**
	 * updates the existing record in the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	@Override
	public ExceptionCode modifyRecord(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<SurveyDefinitionVb> deepCopy = new DeepCopy<SurveyDefinitionVb>();
		SurveyDefinitionVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getSurveryDefDetails());
			exceptionCode.setRequest(vObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getSurveryDefDetails());
			exceptionCode.setRequest(clonedObject.getSurveryAsignmentDetails());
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
	public ExceptionCode deleteRecord(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<SurveyDefinitionVb> deepCopy = new DeepCopy<SurveyDefinitionVb>();
		SurveyDefinitionVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getSurveryDefDetails());
			exceptionCode.setRequest(vObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getSurveryDefDetails());
			exceptionCode.setRequest(clonedObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<SurveyDefinitionVb> deepCopy = new DeepCopy<SurveyDefinitionVb>();
		SurveyDefinitionVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject.setSdStatus(1);
			exceptionCode = getSurveyDefinitionDao().doApproveRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getSurveryDefDetails());
			exceptionCode.setRequest(vObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getSurveryDefDetails());
			exceptionCode.setRequest(clonedObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}
	}	
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode surveyClose(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<SurveyDefinitionVb> deepCopy = new DeepCopy<SurveyDefinitionVb>();
		SurveyDefinitionVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			vObject.setSdStatus(4);
			exceptionCode = getSurveyDefinitionDao().doApproveRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getSurveryDefDetails());
			exceptionCode.setRequest(vObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getSurveryDefDetails());
			exceptionCode.setRequest(clonedObject.getSurveryAsignmentDetails());
			return exceptionCode;
		}
	}
	@Override
	protected void setVerifReqDeleteType(SurveyDefinitionVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("SURVEY_DEFINITIONS");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(false);		
	}
	@Override
	protected void doFormateData(SurveyDefinitionVb vObject){
		int maxSequence = getSurveyAssignmentDao().getMaxAssignmentSeq(vObject);
		if(vObject != null && vObject.getSurveryAsignmentDetails() != null){
			for(SurveyAssignmentVb surveyAssignmentVb:vObject.getSurveryAsignmentDetails()){
				if(!ValidationUtil.isValidId(surveyAssignmentVb.getAsignmentSeq()) || surveyAssignmentVb.isNewRecord()){
					surveyAssignmentVb.setAsignmentSeq(String.valueOf(maxSequence++));
				}
			}
		}
	}
	public SurveyDefinitionDao getSurveyDefinitionDao() {
		return surveyDefinitionDao;
	}

	public void setSurveyDefinitionDao(SurveyDefinitionDao surveyDefinitionDao) {
		this.surveyDefinitionDao = surveyDefinitionDao;
	}


	public SurveyDefinitionDetailsDao getSurveyDefinitionDetailsDao() {
		return surveyDefinitionDetailsDao;
	}


	public void setSurveyDefinitionDetailsDao(
			SurveyDefinitionDetailsDao surveyDefinitionDetailsDao) {
		this.surveyDefinitionDetailsDao = surveyDefinitionDetailsDao;
	}


	public SurveyAssignmentDao getSurveyAssignmentDao() {
		return surveyAssignmentDao;
	}


	public void setSurveyAssignmentDao(SurveyAssignmentDao surveyAssignmentDao) {
		this.surveyAssignmentDao = surveyAssignmentDao;
	}

}
