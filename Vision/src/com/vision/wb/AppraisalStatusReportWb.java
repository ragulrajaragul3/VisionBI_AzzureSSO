package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AppraisalStatusReportDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;

public class AppraisalStatusReportWb extends AbstractDynaWorkerBean<AppraisalStatusReportVb> {
	public static Logger logger = Logger.getLogger(AppraisalStatusReportWb.class);
	private AppraisalStatusReportDao appraisalStatusReportDao;
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(206);
			arrListLocal.add(collTemp);
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
			String versionId=getCommonDao().findVisionVariableValue("ACTIVE_KPI_VERSION_"+visionUsersVb.getStfcountry()+"_"+visionUsersVb.getStfleBook());
			appraisalStatusReportVb.setCountry(visionUsersVb.getStfcountry());
			appraisalStatusReportVb.setLeBook(visionUsersVb.getStfleBook());
			List<SelfAppraisalReviewVb> selfAppraisalReviewList = getAppraisalStatusReportDao().getKpiVersionDescription(versionId, visionUsersVb);
			if(selfAppraisalReviewList!=null && selfAppraisalReviewList.size()>0){
				appraisalStatusReportVb.setKpiVersionId(selfAppraisalReviewList.get(0).getVersionId());
				appraisalStatusReportVb.setKpiVersionDescription(selfAppraisalReviewList.get(0).getVersionName());
				appraisalStatusReportVb.setValidityStart(selfAppraisalReviewList.get(0).getPeriodStart());
				appraisalStatusReportVb.setValidityEnd(selfAppraisalReviewList.get(0).getPeriodEnd());
			}
			arrListLocal.add(appraisalStatusReportVb);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	public ExceptionCode getQueryResults(AppraisalStatusReportVb dobj){
		dobj.setVerificationRequired(false);
		List<AppraisalStatusReportVb> collTemp = getAppraisalStatusReportDao().getQueryResults(dobj,0);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			dobj.setCountry(collTemp.get(0).getCountry());
			dobj.setLeBook(collTemp.get(0).getLeBook());
			dobj.setStaffIdName(collTemp.get(0).getStaffIdName());
			dobj.setKpiVersionDescription(collTemp.get(0).getKpiVersionDescription());
			dobj.setValidityStart(collTemp.get(0).getValidityStart());
			dobj.setValidityEnd(collTemp.get(0).getValidityEnd());
			dobj.setVisionOucDesc(collTemp.get(0).getVisionOucDesc());
			doSetDesctiptionsAfterQuery(collTemp);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			dobj.setRecordCount(checkCompletedRecordCount(collTemp));
			return exceptionCode;
		}
	}
	private int checkCompletedRecordCount(List<AppraisalStatusReportVb> collTemp){
		if(collTemp == null || collTemp.isEmpty()) {return 0;}
		for(AppraisalStatusReportVb vObject:collTemp){
			if(vObject.getAppraisalStatus() == 5)return 1;
		}
		return 0;
	}
	public ExceptionCode getQueryResultForWorkFlow(AppraisalStatusReportVb dobj){
		dobj.setVerificationRequired(false);
		dobj.setMaxRecords(25);
		dobj.setTotalRows(dobj.getTotalRows());
		dobj.setCurrentPage(dobj.getCurrentPage());
		List<NumSubTabVb> statusAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(205);
		List<AppraisalStatusReportVb> collTemp = getAppraisalStatusReportDao().getQueryResultForWorkFlow(dobj,0);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setRequest(statusAC);
			return exceptionCode;
		}else{
			dobj.setMaxRecords(25);
			dobj.setTotalRows(dobj.getTotalRows());
			dobj.setCurrentPage(dobj.getCurrentPage());
			doSetDesctiptionsAfterQuery(collTemp);
			getAppraisalStatusReportDao().getQueryResultForScore(dobj);
			int recCount = getAppraisalStatusReportDao().getCountOfCompletedRecords(dobj);
			dobj.setRecordCount(recCount);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			exceptionCode.setRequest(statusAC);
			return exceptionCode;
			
		}
	}
	public ExceptionCode getQueryResultForRating(AppraisalStatusReportVb dobj){
		List categoryAC;
		List subCategoryAC;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		dobj.setVerificationRequired(false);
		dobj.setMaxRecords(25);
		dobj.setTotalRows(dobj.getTotalRows());
		dobj.setCurrentPage(dobj.getCurrentPage());
		List<AppraisalStatusReportVb> collTemp = getAppraisalStatusReportDao().getQueryResultForRating(dobj,0);
		categoryAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(209);
		arrListLocal.add(categoryAC);
		subCategoryAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(210);
		arrListLocal.add(subCategoryAC);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			List<AppraisalStatusReportVb> collTemp1 = getAppraisalStatusReportDao().getQueryResultForRecommendation(dobj);
			if(collTemp1.size()!=0){
			dobj.setFinalScore(collTemp1.get(0).getFinalScore());
			dobj.setFeedBack(collTemp1.get(0).getFeedBack());
			dobj.setActionPlan(collTemp1.get(0).getActionPlan());
			dobj.setTrainingNeeds(collTemp1.get(0).getTrainingNeeds());
			dobj.setComments(collTemp1.get(0).getComments());
			dobj.setAppraiseeComments(collTemp1.get(0).getAppraiseeComments());
			}
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}
	}
	public ExceptionCode approve(AppraisalStatusReportVb dobj){
		ExceptionCode exceptionCode  = null;
		try{
			exceptionCode = getAppraisalStatusReportDao().reviewAndClose(dobj);
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}catch(Exception rex){
			logger.error("Approve Exception " + rex.getMessage());
			exceptionCode = CommonUtils.getResultObject(getAppraisalStatusReportDao().getServiceName(), Constants.WE_HAVE_ERROR_DESCRIPTION, "Review & Close", rex.getLocalizedMessage());
			return exceptionCode;
		}
		return exceptionCode;
	}
	/*
	 *Bulk Review And Close
	 */
	@Override
	public ExceptionCode bulkApprove(List<AppraisalStatusReportVb> vObjects,AppraisalStatusReportVb queryPopObj){
		ExceptionCode exceptionCode  = null;
		DeepCopy<AppraisalStatusReportVb> deepCopy = new DeepCopy<AppraisalStatusReportVb>();
		List<AppraisalStatusReportVb> clonedObjects = null;
		try{
			setVerifReqDeleteType(queryPopObj);
			doFormateData(vObjects);
			clonedObjects = deepCopy.copyCollection(vObjects);
			exceptionCode =  getAppraisalStatusReportDao().bulkReviewAndClose(vObjects);
			queryPopObj.setTotalRows(0);
			queryPopObj.setVerificationRequired(false);
			ArrayList<AppraisalStatusReportVb> tmpResult = (ArrayList<AppraisalStatusReportVb>)getScreenDao().getQueryResults(queryPopObj,0);
			exceptionCode.setResponse(tmpResult);
			exceptionCode.setOtherInfo(queryPopObj);
			queryPopObj.setRecordCount(checkCompletedRecordCount(tmpResult));
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Bulk Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(queryPopObj);
			exceptionCode.setResponse(clonedObjects);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<AppraisalStatusReportVb> getScreenDao() {
		return appraisalStatusReportDao;
	}

	@Override
	protected void setAtNtValues(AppraisalStatusReportVb vObject) {
		vObject.setAppraisalStatusNt(206);
	}

	@Override
	protected void setVerifReqDeleteType(AppraisalStatusReportVb object) {
		
	}
	public AppraisalStatusReportDao getAppraisalStatusReportDao() {
		return appraisalStatusReportDao;
	}
	public void setAppraisalStatusReportDao(AppraisalStatusReportDao appraisalStatusReportDao) {
		this.appraisalStatusReportDao = appraisalStatusReportDao;
	}
}

