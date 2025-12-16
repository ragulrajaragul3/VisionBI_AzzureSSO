package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.KPIProcessDefinitionDao;
import com.vision.dao.KPIProcessDefinitionDetailsDao;
import com.vision.dao.KPIProcessRoutingDao;
import com.vision.dao.KPIProcessRoutingDetailsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.KPIProcessRoutingDetailsVb;
import com.vision.vb.KPIProcessRoutingVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;

public class KPIProcessDefinitionWb extends AbstractDynaWorkerBean<KPIProcessDefinitionVb>{
	private KPIProcessDefinitionDao kpiProcessDefinitionDao;
	private KPIProcessDefinitionDetailsDao kpiProcessDefinitionDetailsDao;
	private KPIProcessRoutingDao kpiProcessRoutingDao;
	private KPIProcessRoutingDetailsDao kpiProcessRoutingDetailsDao;
	public ExceptionCode getPageLoadValues(){
 		ExceptionCode exceptionCode = new ExceptionCode();
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		KPIProcessDefinitionVb kpiProcessDefinitionVb = new KPIProcessDefinitionVb();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(604);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(206);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(205);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(207);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(601);
			arrListLocal.add(collTemp);
			String maximumKpis = getCommonDao().findVisionVariableValue("MAXIMUM_KPIS_IN_KPI_PROCESS_DETAILS");
			arrListLocal.add(Integer.parseInt(maximumKpis));
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
		    if(!ValidationUtil.isValid(visionUsersVb.getStaffId())){
		    	exceptionCode.setErrorMsg("Staff Id not mapped to the User Account. Please contact system admin.");
		    }
			String versionId=getCommonDao().findVisionVariableValue("ACTIVE_KPI_VERSION_"+visionUsersVb.getStfcountry()+"_"+visionUsersVb.getStfleBook());
			kpiProcessDefinitionVb.setStaffId(visionUsersVb.getStaffId());
			kpiProcessDefinitionVb.setCountry(visionUsersVb.getStfcountry());
			kpiProcessDefinitionVb.setLeBook(visionUsersVb.getStfleBook());
			List<SelfAppraisalReviewVb> selfAppraisalReviewList = getKpiProcessDefinitionDao().getKpiVersionDescription(versionId, visionUsersVb);
			if(selfAppraisalReviewList!=null && selfAppraisalReviewList.size()>0){
				kpiProcessDefinitionVb.setKpiVersionId(selfAppraisalReviewList.get(0).getVersionId());
				kpiProcessDefinitionVb.setKpiVersionDescription(selfAppraisalReviewList.get(0).getVersionName());
				kpiProcessDefinitionVb.setValidityStart(selfAppraisalReviewList.get(0).getPeriodStart());
				kpiProcessDefinitionVb.setValidityEnd(selfAppraisalReviewList.get(0).getPeriodEnd());
			}
			arrListLocal.add(kpiProcessDefinitionVb);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("KPI_PROCESS_DEF");
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(212);
			arrListLocal.add(collTemp);
			exceptionCode.setResponse(arrListLocal);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	
	@Override
	protected AbstractDao<KPIProcessDefinitionVb> getScreenDao() {
		return kpiProcessDefinitionDao;
	}

	@Override
	protected void setAtNtValues(KPIProcessDefinitionVb object) {
		object.setKpiProcessDefStatusNt(1);
		object.setRecordIndicatorNt(7);
		object.setAssignmentTypeAt(604);
		object.setRoleCodeAt(601);
		object.setProcessMethodNt(212);
		if(object.getKpiProcessDetails() != null && object.getKpiProcessDetails().size() > 0){
			for(KPIProcessDefinitionDetailsVb kpiDetailsVb:object.getKpiProcessDetails()){
				kpiDetailsVb.setKpiProcessDetailsStatusNt(1);
				kpiDetailsVb.setRecordIndicatorNt(7);
				if(kpiDetailsVb.getTarget()!=null)
					kpiDetailsVb.setTarget(kpiDetailsVb.getTarget().replaceAll(",", ""));
			}
			for(KPIProcessRoutingVb routeDetailsVb:object.getKpiProcessRoutings()){
				routeDetailsVb.setAssesstmentStatusNT(205);
				routeDetailsVb.setRoutingStatusNt(1);
				routeDetailsVb.setRecordIndicatorNt(7);
				routeDetailsVb.setAppriseeReviewStatusNT(207);
				
			}			
		}
	}

	@Override
	protected void setVerifReqDeleteType(KPIProcessDefinitionVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("KPI_PROCESS_DEF");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(false);
	}

	public KPIProcessDefinitionDao getKpiProcessDefinitionDao() {
		return kpiProcessDefinitionDao;
	}

	public void setKpiProcessDefinitionDao(
			KPIProcessDefinitionDao kpiProcessDefinitionDao) {
		this.kpiProcessDefinitionDao = kpiProcessDefinitionDao;
	}
	@Override
	public ExceptionCode getQueryResults(KPIProcessDefinitionVb vObject){
		int intStatus = 1;
		int maximumKpis = 25;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		setVerifReqDeleteType(vObject);
		List<KPIProcessDefinitionVb> collTemp = getScreenDao().getQueryResultsForReview(vObject,intStatus);
		if(collTemp == null || collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			maximumKpis = (Integer.parseInt(getCommonDao().findVisionVariableValue("MAXIMUM_KPIS_IN_KPI_PROCESS_DETAILS")));
			KPIProcessDefinitionDetailsVb detailsVb = new KPIProcessDefinitionDetailsVb();
			detailsVb.setTotalRows(vObject.getTotalRows());
			detailsVb.setCurrentPage(vObject.getCurrentPage());
			detailsVb.setCountry(vObject.getCountry());
			detailsVb.setLeBook(vObject.getLeBook());
			detailsVb.setTotalRows(vObject.getTotalRows());
			detailsVb.setMaxRecords(maximumKpis);
			detailsVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
			detailsVb.setKpiVersionId(vObject.getKpiVersionId());
			detailsVb.setStaffId(vObject.getStaffId());
			detailsVb.setVerificationRequired(vObject.isVerificationRequired());
			List<KPIProcessDefinitionDetailsVb> kpiProcessDetailsList = getKpiProcessDefinitionDetailsDao().getQueryResults(vObject, detailsVb);
			KPIProcessDefinitionVb vObjectTemp = collTemp.get(0);
			if(kpiProcessDetailsList != null && kpiProcessDetailsList.size()>0){
				vObjectTemp.setMaxSequence(kpiProcessDetailsList.get(kpiProcessDetailsList.size()-1).getKpiProcessDefSequence());
			}
			if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				vObjectTemp.setAssignmentType("OUC");
				vObjectTemp.setStaffId("");
				vObjectTemp.setStaffIdName("");
				vObjectTemp.setRoleCode("-1");
			}else if("RC".equalsIgnoreCase(vObject.getAssignmentType())){
				vObjectTemp.setAssignmentType("RC");
				vObjectTemp.setStaffId("");
				vObjectTemp.setStaffIdName("");
				vObjectTemp.setVisionOuc("");
				vObjectTemp.setVisionOucDesc("");
			}
			vObjectTemp.setTotalRows(detailsVb.getTotalRows());
			vObjectTemp.setCurrentPage(detailsVb.getCurrentPage());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			List<KPIProcessRoutingVb> routingList = null;
			KPIProcessRoutingVb routingVb = new KPIProcessRoutingVb();
			routingVb.setCountry(vObject.getCountry());
			routingVb.setLeBook(vObject.getLeBook());
			routingVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
			routingVb.setKpiVersionId(vObject.getKpiVersionId());
			routingVb.setStaffId(vObject.getStaffId());
			routingVb.setVerificationRequired(vObject.isVerificationRequired());
			if("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
				routingList = getKpiProcessRoutingDao().getQueryResults(routingVb, false);
				if(routingList != null && routingList.size()>0){
					for(KPIProcessRoutingVb tempTrouteVb: routingList){
						KPIProcessRoutingDetailsVb routeDetailsVb = new KPIProcessRoutingDetailsVb();
						routeDetailsVb.setCountry(vObject.getCountry());
						routeDetailsVb.setLeBook(vObject.getLeBook());
						routeDetailsVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
						routeDetailsVb.setKpiVersionId(vObject.getKpiVersionId());
						routeDetailsVb.setStaffId(vObject.getStaffId());
						routeDetailsVb.setAppraiserStaffId(tempTrouteVb.getAppraiserStaffId());
						routeDetailsVb.setVerificationRequired(vObject.isVerificationRequired());				
						List<KPIProcessRoutingDetailsVb> routeDetailsList = getKpiProcessRoutingDetailsDao().getQueryResults(routeDetailsVb, 0);
						if(routeDetailsList != null && routeDetailsList.size() > 0){
							tempTrouteVb.setKpiSelected(true);
							tempTrouteVb.setRoutingDetailsAC(routeDetailsList);
						}
					}
					routingList.get(0).setCurrentPage(routingVb.getCurrentPage());
					routingList.get(0).setTotalRows(routingVb.getTotalRows());	
					//vObjectTemp.setAllowSelfAppraisal(routingList.get(0).getAllowSelfAppraisal());			
				}
			}/*else{
				routingList = getKpiProcessRoutingDao().getQueryResults(routingVb, true);
				if(routingList != null && routingList.size()>0){
					vObjectTemp.setAllowSelfAppraisal(routingList.get(0).getAllowSelfAppraisal());
				}
			}*/
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			arrListLocal.add(kpiProcessDetailsList);
			arrListLocal.add(routingList);
			exceptionCode.setOtherInfo(vObjectTemp);
			exceptionCode.setResponse(arrListLocal);
			return exceptionCode;
		}
	}
	public ExceptionCode multiSelectKpi(KPIProcessDefinitionDetailsVb vObject){
		int intStatus = 1;
		int maximumKpis = 25;
		ExceptionCode exceptionCode = new ExceptionCode(); 
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		vObject.setRecordIndicator(0);
		List<KPIProcessDefinitionDetailsVb> collTemp = getKpiProcessDefinitionDetailsDao().getMultiSelectKpi(vObject);
		if(collTemp == null || collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		exceptionCode = CommonUtils.getResultObject(getKpiProcessDefinitionDetailsDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setResponse(collTemp);
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	public ExceptionCode appraiserKpi(KPIProcessRoutingDetailsVb vObject){
		int intStatus = 1;
		int maximumKpis = 20;
		ExceptionCode exceptionCode = new ExceptionCode(); 
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List<KPIProcessRoutingDetailsVb> collTemp = getKpiProcessRoutingDetailsDao().getQueryResults(vObject,0);
		vObject.setTotalRows(collTemp.size());
		if(collTemp == null || collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		exceptionCode = CommonUtils.getResultObject(getKpiProcessRoutingDetailsDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
		exceptionCode.setRequest(collTemp);
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	public ExceptionCode getReportingLineByStaff(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode = new ExceptionCode();
		List<KPIProcessRoutingVb> collTemp = getKpiProcessDefinitionDao().getReportingLineByStaffId(vObject);
		if(collTemp!=null){
			exceptionCode.setOtherInfo(collTemp);
			return exceptionCode;
		}
		return CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "There is no Reporting Line maintain for this Staff Id");
	}
	public KPIProcessDefinitionDetailsDao getKpiProcessDefinitionDetailsDao() {
		return kpiProcessDefinitionDetailsDao;
	}

	public void setKpiProcessDefinitionDetailsDao(
			KPIProcessDefinitionDetailsDao kpiProcessDefinitionDetailsDao) {
		this.kpiProcessDefinitionDetailsDao = kpiProcessDefinitionDetailsDao;
	}
	/**
	 * Inserts a new record to the approved or pending tables depending on Verification Required flag of the 
	 * object. 
	 * @param vObject
	 * @return 
	 */	
	@Override
	public ExceptionCode insertRecord(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KPIProcessDefinitionVb> deepCopy = new DeepCopy<KPIProcessDefinitionVb>();
		KPIProcessDefinitionVb clonedObject = null;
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
			exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiProcessDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiProcessDetails());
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
	public ExceptionCode modifyRecord(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KPIProcessDefinitionVb> deepCopy = new DeepCopy<KPIProcessDefinitionVb>();
		KPIProcessDefinitionVb clonedObject = null;
		try{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			exceptionCode = getScreenDao().doUpdateApprRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiProcessDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiProcessDetails());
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
	public ExceptionCode deleteRecord(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KPIProcessDefinitionVb> deepCopy = new DeepCopy<KPIProcessDefinitionVb>();
		KPIProcessDefinitionVb clonedObject = null;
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
			exceptionCode.setResponse(vObject.getKpiProcessDetails());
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
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode approve(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KPIProcessDefinitionVb> deepCopy = new DeepCopy<KPIProcessDefinitionVb>();
		KPIProcessDefinitionVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getKpiProcessDefinitionDao().doApproveRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiProcessDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiProcessDetails());
			return exceptionCode;
		}
	}
	/**
	 * Approve to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode reject(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KPIProcessDefinitionVb> deepCopy = new DeepCopy<KPIProcessDefinitionVb>();
		KPIProcessDefinitionVb clonedObject = null;
		try{
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = getScreenDao().doRejectForTransaction(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKpiProcessDetails());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiProcessDetails());
			return exceptionCode;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<KPIProcessDefinitionVb> approvedCollection, List<KPIProcessDefinitionVb> pendingCollection) {
		ExceptionCode exceptionCode = getPageLoadValues(); 
		ArrayList collTemp = (ArrayList) exceptionCode.getResponse();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb("Country",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lLegalVehicle = new ReviewResultVb("Definition Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKpiProcessDefId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKpiProcessDefId());
		lResult.add(lLegalVehicle);
		ReviewResultVb lLeBookDesc = new ReviewResultVb("KPI Version Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKpiVersionId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKpiVersionId());
		lResult.add(lLeBookDesc);
		ReviewResultVb lMapSourceLeBook = new ReviewResultVb("Assessment Type",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAssignmentType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAssignmentType());
		lResult.add(lMapSourceLeBook);
		ReviewResultVb lMapTargetLeBook = new ReviewResultVb("Vision OUC",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lMapTargetLeBook);
		ReviewResultVb lLocalCcy = new ReviewResultVb("Staff Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStaffId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStaffId());
		lResult.add(lLocalCcy);
		ReviewResultVb lLocalCcy2 = new ReviewResultVb("Assessment Date From",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getValidityStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getValidityStart());
		lResult.add(lLocalCcy2);
		ReviewResultVb lBookCcy = new ReviewResultVb("Assessment Date To",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getValidityEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getValidityEnd());
		lResult.add(lBookCcy);
		ReviewResultVb lLeBStatus = new ReviewResultVb("KPI Process Def Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getKpiProcessDefStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getKpiProcessDefStatus()));
		lResult.add(lLeBStatus);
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
	public List<ReviewResultVb> transformToReviewResultsDet(List<KPIProcessDefinitionDetailsVb> approvedCollection, List<KPIProcessDefinitionDetailsVb> pendingCollection) {
		ExceptionCode exceptionCode = getPageLoadValues(); 
		ArrayList collTemp = (ArrayList) exceptionCode.getResponse();
		if(pendingCollection != null)
			getKpiProcessDefinitionDetailsDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getKpiProcessDefinitionDetailsDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb("Country",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lLegalVehicle = new ReviewResultVb("Definition Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKpiProcessDefId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKpiProcessDefId());
		lResult.add(lLegalVehicle);
		ReviewResultVb lLeBookDesc = new ReviewResultVb("KPI Version Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKpiVersionId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKpiVersionId());
		lResult.add(lLeBookDesc);
		ReviewResultVb lLocalCcy = new ReviewResultVb("Staff Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStaffId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStaffId());
		lResult.add(lLocalCcy);		
		ReviewResultVb lMapSourceLeBook = new ReviewResultVb("Detail Sequence",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKpiProcessDefSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKpiProcessDefSequence());
		lResult.add(lMapSourceLeBook);
		ReviewResultVb lMapTargetLeBook = new ReviewResultVb("KPI Id",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getKpiId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getKpiId());
		lResult.add(lMapTargetLeBook);
		ReviewResultVb lLocalCcy2 = new ReviewResultVb("Target",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTarget(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTarget());
		lResult.add(lLocalCcy2);
		ReviewResultVb lBookCcy = new ReviewResultVb("Weightage",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getWeightage(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getWeightage());
		lResult.add(lBookCcy);
		ReviewResultVb lLeBStatus = new ReviewResultVb("KPI Process Detail Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getKpiProcessDetailsStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getKpiProcessDetailsStatus()));
		lResult.add(lLeBStatus);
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
	public List<ReviewResultVb> reviewRecordDetails(KPIProcessDefinitionDetailsVb vObject){
		try{
			List<KPIProcessDefinitionDetailsVb> approvedCollection = getKpiProcessDefinitionDetailsDao().getQueryResultsForReview(vObject,1);
			List<KPIProcessDefinitionDetailsVb> pendingCollection = getKpiProcessDefinitionDetailsDao().getQueryResultsForReview(vObject,0);
			return transformToReviewResultsDet(approvedCollection,pendingCollection);
		}catch(Exception ex){
			return null;
		}
	}

	public KPIProcessRoutingDao getKpiProcessRoutingDao() {
		return kpiProcessRoutingDao;
	}

	public void setKpiProcessRoutingDao(KPIProcessRoutingDao kpiProcessRoutingDao) {
		this.kpiProcessRoutingDao = kpiProcessRoutingDao;
	}

	public KPIProcessRoutingDetailsDao getKpiProcessRoutingDetailsDao() {
		return kpiProcessRoutingDetailsDao;
	}

	public void setKpiProcessRoutingDetailsDao(
			KPIProcessRoutingDetailsDao kpiProcessRoutingDetailsDao) {
		this.kpiProcessRoutingDetailsDao = kpiProcessRoutingDetailsDao;
	}	
	
}
