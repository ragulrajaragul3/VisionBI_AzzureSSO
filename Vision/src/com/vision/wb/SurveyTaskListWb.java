package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.KpiTemplateDetailsDao;
import com.vision.dao.StaffIdDao;
import com.vision.dao.SurveyTaskListDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.PMTaskListVb;
import com.vision.vb.StaffIdVb;
import com.vision.vb.VisionUsersVb;

public class SurveyTaskListWb extends AbstractWorkerBean<PMTaskListVb> {

	public static Logger logger = Logger.getLogger(PMTaskListWb.class);
	private SurveyTaskListDao surveyTaskListDao;
	private StaffIdDao staffIdDao;
	private KpiTemplateDetailsDao kpiTemplateDetailsDao; 
	
	public KpiTemplateDetailsDao getKpiTemplateDetailsDao() {
		return kpiTemplateDetailsDao;
	}

	public void setKpiTemplateDetailsDao(KpiTemplateDetailsDao kpiTemplateDetailsDao) {
		this.kpiTemplateDetailsDao = kpiTemplateDetailsDao;
	}

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(205,new int[]{1,2,3});
			arrListLocal.add(collTemp);
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
			if(!ValidationUtil.isValid(visionUsersVb.getStaffId())){
				throw new RuntimeCustomException("Staff Id not mapped to the User Account. Please contact system admin.");
			}
			StaffIdVb staffIdVb = new StaffIdVb();
			staffIdVb.setStaffId(visionUsersVb.getStaffId());
			staffIdVb.setCountry(visionUsersVb.getStfcountry());
			staffIdVb.setLeBook(visionUsersVb.getStfleBook());
			staffIdVb.setStfStatus(0);
			staffIdVb.setRecordIndicator(0);
			staffIdVb.setVerificationRequired(false);
			List<StaffIdVb> staffIds = getStaffIdDao().getQueryResults(staffIdVb, 0);
			if(staffIds == null || staffIds.isEmpty()){
				throw new RuntimeCustomException("Invalid Staff Id mapped to the User Account. Please contact system admin.");
			}
			arrListLocal.add(staffIds.get(0));
			return arrListLocal;
		}catch(RuntimeCustomException ex){
			throw ex;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public ExceptionCode getQueryResults(PMTaskListVb pmTaskListVb){
		ExceptionCode exceptionCode = null;
		List<PMTaskListVb> collTemp = getSurveyTaskListDao().getQueryResults(pmTaskListVb);
		if(collTemp.size() == 0){
			exceptionCode = CommonUtils.getResultObject(getSurveyTaskListDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(pmTaskListVb);
			return exceptionCode;
		}else{
			exceptionCode = CommonUtils.getResultObject(getSurveyTaskListDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(pmTaskListVb);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getPageLoadValuesForAssessment(PMTaskListVb pmTaskListVb){
		ExceptionCode exceptionCode = null;
		List collTemp = null;
		try{
			collTemp = getSurveyTaskListDao().getQueryResultsForAssessment(pmTaskListVb);
			getSurveyTaskListDao().getAssesserResults(pmTaskListVb);
			List<String> templateIds = new ArrayList<String>();
			for(int i=0; i<collTemp.size(); i++){
				KPIProcessDefinitionDetailsVb details = (KPIProcessDefinitionDetailsVb) collTemp.get(i);
				if(ValidationUtil.isValidId(details.getKpiRatingTemplateId()) && !templateIds.contains(details.getKpiRatingTemplateId())){
					templateIds.add(details.getKpiRatingTemplateId());
				}
			}
			if(!templateIds.isEmpty()){
				String templateId = templateIds.toString();
				templateId = templateId.substring(1, templateId.length()-1);
				Map<String,List<KpiTemplateDetailsVb>> templateDetails = getKpiTemplateDetailsDao().getTemplateDetailsByIds(templateId);
				if(templateDetails != null && !templateDetails.isEmpty()){
					KpiTemplateDetailsVb detailsVb = new KpiTemplateDetailsVb();
					detailsVb.setCaption("Please Select");
					detailsVb.setValue("-1");
					for(String templateIdTmp: templateDetails.keySet()){
						templateDetails.get(templateIdTmp).add(0, detailsVb);
					}
					for(int i=0; i<collTemp.size(); i++){
						KPIProcessDefinitionDetailsVb details = (KPIProcessDefinitionDetailsVb) collTemp.get(i);
						details.setTemplateDetails(templateDetails.get(details.getKpiRatingTemplateId()));
					}
				}
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", null);
			exceptionCode.setResponse(collTemp);
			exceptionCode.setOtherInfo(pmTaskListVb);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getPageLoadValuesForSelfAppraisal(PMTaskListVb pmTaskListVb){
		ExceptionCode exceptionCode = null;
		List collTemp = null;
		try{
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", null);
			collTemp = getSurveyTaskListDao().getQueryResultsForAssessment(pmTaskListVb);
			exceptionCode.setResponse(collTemp);
			getSurveyTaskListDao().getAssesserResults(pmTaskListVb);
			exceptionCode.setOtherInfo(pmTaskListVb);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(207);
			exceptionCode.setRequest(collTemp);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode saveAssessmentResults(PMTaskListVb pmTaskListVb, List<KPIProcessDefinitionDetailsVb> details){
		ExceptionCode exceptionCode = null;
		DeepCopy<PMTaskListVb> deepCopy = new DeepCopy<PMTaskListVb>();
		PMTaskListVb clonedObject = null;
		DeepCopy<KPIProcessDefinitionDetailsVb> deepCopyList = new DeepCopy<KPIProcessDefinitionDetailsVb>();
		List<KPIProcessDefinitionDetailsVb> clonedObjectList = null;
		try{
			if(pmTaskListVb == null){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.ERRONEOUS_OPERATION, "Save", "");
				exceptionCode.setOtherInfo(pmTaskListVb);
				return exceptionCode;
			}
			setAtNtValues(pmTaskListVb);
			clonedObject = deepCopy.copy(pmTaskListVb);
			clonedObjectList = deepCopyList.copyCollection(details);
			doFormateData(pmTaskListVb);
			doFormateData(clonedObjectList);
			exceptionCode = getSurveyTaskListDao().saveOrUpdate(clonedObject, clonedObjectList);
			exceptionCode.setOtherInfo(pmTaskListVb);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(pmTaskListVb);
			return exceptionCode;
		}
	}
	
	protected void doFormateData(List<KPIProcessDefinitionDetailsVb> details){
		for(KPIProcessDefinitionDetailsVb detailVb:details){
			detailVb.setScore(ValidationUtil.replaceComma(detailVb.getScore()));
		}
	}
	@Override
	protected void setAtNtValues(PMTaskListVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setRecordIndicator(0);
		vObject.setProcessStatusNt(1);
		vObject.setProcessStatus(0);
		vObject.setAssessmentStatusNt(205);
	}
	@Override
	protected AbstractDao<PMTaskListVb> getScreenDao() {
		return surveyTaskListDao;
	}


	@Override
	protected void setVerifReqDeleteType(PMTaskListVb object) {
		
	}

	public StaffIdDao getStaffIdDao() {
		return staffIdDao;
	}

	public void setStaffIdDao(StaffIdDao staffIdDao) {
		this.staffIdDao = staffIdDao;
	}

	public SurveyTaskListDao getSurveyTaskListDao() {
		return surveyTaskListDao;
	}

	public void setSurveyTaskListDao(SurveyTaskListDao surveyTaskListDao) {
		this.surveyTaskListDao = surveyTaskListDao;
	}
}
