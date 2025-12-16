package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import org.apache.log4j.Logger;
import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.SelfAppraisalReviewDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;
public class SelfAppraisalReviewWb extends AbstractDynaWorkerBean<com.vision.vb.SelfAppraisalReviewVb> {

	public static Logger logger = Logger.getLogger(SelfAppraisalReviewWb.class);
	private SelfAppraisalReviewDao selfAppraisalReviewDao;
	
	public SelfAppraisalReviewDao getSelfAppraisalReviewDao() {
		return selfAppraisalReviewDao;
	}

	public void setSelfAppraisalReviewDao(SelfAppraisalReviewDao selfAppraisalReviewDao) {
		this.selfAppraisalReviewDao = selfAppraisalReviewDao;
	}

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(207);
			arrListLocal.add(collTemp);
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
			if(!ValidationUtil.isValid(visionUsersVb.getStaffId())){
				throw new RuntimeCustomException("Staff Id not mapped to the User Account. Please contact system admin.");
			}

			SelfAppraisalReviewVb selfAppraisalReviewList = new SelfAppraisalReviewVb();
			selfAppraisalReviewList.setCountry(visionUsersVb.getStfcountry());
			selfAppraisalReviewList.setLeBook(visionUsersVb.getStfleBook());
			selfAppraisalReviewList.setStaffId(visionUsersVb.getStaffId());
			selfAppraisalReviewList.setStaffName(visionUsersVb.getStaffName());
			List<SelfAppraisalReviewVb> vesrions = getSelfAppraisalReviewDao().getKpiVersionDescription(visionUsersVb);
			if(vesrions != null && !vesrions.isEmpty()){
				selfAppraisalReviewList.setVersionId(vesrions.get(0).getVersionId());
				selfAppraisalReviewList.setVersionName(vesrions.get(0).getVersionName());
				selfAppraisalReviewList.setPeriodStart(vesrions.get(0).getPeriodStart());
				selfAppraisalReviewList.setPeriodEnd(vesrions.get(0).getPeriodEnd());
				exceptionCode = getQueryResults(selfAppraisalReviewList);
			}else{
				exceptionCode = CommonUtils.getResultObject(getSelfAppraisalReviewDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
				exceptionCode.setOtherInfo(selfAppraisalReviewList);
			}
			arrListLocal.add(exceptionCode);
			List<SelfAppraisalReviewVb> appraisers = getSelfAppraisalReviewDao().getQueryResultsforAppraiser(selfAppraisalReviewList);
			arrListLocal.add(appraisers);
			List categoryAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(209);
			List subCategoryAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(210);
			arrListLocal.add(categoryAC);
			arrListLocal.add(subCategoryAC);
			return arrListLocal;
		}catch(RuntimeCustomException ex){
			throw ex;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResults(SelfAppraisalReviewVb dobj){
		dobj.setVerificationRequired(false);
		List<SelfAppraisalReviewVb> collTemp = getSelfAppraisalReviewDao().getQueryResultsforDetails(dobj);
		if(collTemp != null && collTemp.size() > 0 ){
			dobj.setProcessStatus(collTemp.get(0).getProcessStatus());
		}
		if(collTemp.size() != 0 && collTemp.get(0).getProcessStatus() == 6){
				dobj.setDefinitionId(collTemp.get(0).getDefinitionId());
				String appraiserStaffId = getSelfAppraisalReviewDao().getAppraiserStaffId(dobj);
				List<SelfAppraisalReviewVb> collTemp1 = getSelfAppraisalReviewDao().getQueryResultsforRating(dobj,appraiserStaffId);
				getSelfAppraisalReviewDao().getQueryResultForScore(dobj);
				getSelfAppraisalReviewDao().getQueryResultForRecommendationLevel2(dobj,appraiserStaffId);
				getSelfAppraisalReviewDao().getQueryResultForRecommendationLevel1(dobj);
				ExceptionCode exceptionCode = CommonUtils.getResultObject(getSelfAppraisalReviewDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
				exceptionCode.setOtherInfo(dobj);
				exceptionCode.setResponse(collTemp1);
				return exceptionCode;
		}
		else{
			if(collTemp.size() != 0){
				dobj.setDefinitionId(collTemp.get(0).getDefinitionId());
			}	
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getSelfAppraisalReviewDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
			
		}
	}
	public ExceptionCode modifyRecord(ExceptionCode pRequestCode, List<SelfAppraisalReviewVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<SelfAppraisalReviewVb> deepCopy = new DeepCopy<SelfAppraisalReviewVb>();
		List<SelfAppraisalReviewVb> clonedObject = null;
		SelfAppraisalReviewVb vObject = null;
		List<SelfAppraisalReviewVb> appraiseeList = null;
		try{
			appraiseeList = (List<SelfAppraisalReviewVb>) pRequestCode.getRequest();
			vObject = (SelfAppraisalReviewVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			exceptionCode = getSelfAppraisalReviewDao().doUpdateKpiReviewStatus(vObjects, appraiseeList);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			exceptionCode.setRequest(appraiseeList);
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
	protected AbstractDao<SelfAppraisalReviewVb> getScreenDao() {
		return selfAppraisalReviewDao;
	}

	@Override
	protected void setAtNtValues(SelfAppraisalReviewVb object) {
		object.setReviewStatusNt(207);
	}

	@Override
	protected void setVerifReqDeleteType(SelfAppraisalReviewVb object) {
		
	}


}
