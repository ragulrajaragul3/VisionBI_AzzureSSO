package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.log4j.Logger;
import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.ConsistencyRatingDao;
import com.vision.dao.KpiTemplateDetailsDao;
import com.vision.dao.PMTaskListDao;
import com.vision.dao.StaffIdDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PMTaskListVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.StaffIdVb;
import com.vision.vb.VisionUsersVb;

public class ConsistencyRatingWb extends AbstractWorkerBean<PMTaskListVb> {

	public static Logger logger = Logger.getLogger(ConsistencyRatingWb.class);
	private ConsistencyRatingDao consistencyRatingDao;
	private StaffIdDao staffIdDao;
	private KpiTemplateDetailsDao kpiTemplateDetailsDao; 
	
	public KpiTemplateDetailsDao getKpiTemplateDetailsDao() {
		return kpiTemplateDetailsDao;
	}
	public void setKpiTemplateDetailsDao(KpiTemplateDetailsDao kpiTemplateDetailsDao) {
		this.kpiTemplateDetailsDao = kpiTemplateDetailsDao;
	}
	public ArrayList getPageLoadValues(){
		ExceptionCode exceptionCode = new ExceptionCode();
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		PMTaskListVb pmTaskListVb = new PMTaskListVb();
		try{
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(601);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(206);
			arrListLocal.add(collTemp);
			String versionId=getCommonDao().findVisionVariableValue("ACTIVE_KPI_VERSION_"+visionUsersVb.getStfcountry()+"_"+visionUsersVb.getStfleBook());
			pmTaskListVb.setCounrty(visionUsersVb.getStfcountry());
			pmTaskListVb.setLeBook(visionUsersVb.getStfleBook());
			pmTaskListVb.setAppraiserId(visionUsersVb.getStaffId());
			List<PMTaskListVb> selfAppraisalReviewList = getConsistencyRatingDao().getKpiVersionDescription(versionId, visionUsersVb);
			if(selfAppraisalReviewList!=null && selfAppraisalReviewList.size()>0){
				pmTaskListVb.setVersionId(selfAppraisalReviewList.get(0).getVersionId());
				pmTaskListVb.setVersionName(selfAppraisalReviewList.get(0).getVersionName());
				pmTaskListVb.setPeriodStart(selfAppraisalReviewList.get(0).getPeriodStart());
				pmTaskListVb.setPeriodEnd(selfAppraisalReviewList.get(0).getPeriodEnd());
			}
			arrListLocal.add(pmTaskListVb);
			exceptionCode.setResponse(arrListLocal);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResults(PMTaskListVb dobj){
		dobj.setVerificationRequired(false);
		List<PMTaskListVb> collTemp = getConsistencyRatingDao().getQueryResults(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 41, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			dobj.setCounrty(collTemp.get(0).getCounrty());
			dobj.setLeBook(collTemp.get(0).getLeBook());
			dobj.setStaffName(collTemp.get(0).getStaffName());
			dobj.setVisionOUCDesc(collTemp.get(0).getVisionOUCDesc());
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getPageLoadValuesForAssessment(PMTaskListVb pmTaskListVb){
		ExceptionCode exceptionCode = null;
		List collTemp = null;
		List recommentionList = null;
		List categoryAC;
		List subCategoryAC;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			String maxAppraiserLevel = getConsistencyRatingDao().getCountMaxAppraiserLevel(pmTaskListVb);
			arrListLocal.add(maxAppraiserLevel);
			collTemp = getConsistencyRatingDao().getQueryResultsForAssessment(pmTaskListVb);
			for(KPIProcessDefinitionDetailsVb detVb : (ArrayList<KPIProcessDefinitionDetailsVb>)collTemp){
				List<KPIProcessDefinitionDetailsVb> collTemp1 = getConsistencyRatingDao().getLevelScores(pmTaskListVb,detVb.getKpiId());
				int idx = 1;
				StringBuffer remarksStrBuffer = new StringBuffer();
				StringBuffer achievementsStrBuffer = new StringBuffer();
				StringBuffer selfApprasalStrBuffer = new StringBuffer();
				//To Display the Scores and Comments of Appraisers Levels
				for(KPIProcessDefinitionDetailsVb detVb1 : collTemp1){
					if(idx == 1){
						detVb.setLevelScore1(detVb1.getLevelScore());
						if(ValidationUtil.isValid(detVb1.getLevelRemarks())){
							remarksStrBuffer.append(detVb1.getMakerName());
							remarksStrBuffer.append("\n--------------------\n");
							remarksStrBuffer.append(detVb1.getLevelRemarks());
							remarksStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getLevelAchievements())){
							achievementsStrBuffer.append(detVb1.getMakerName());
							achievementsStrBuffer.append("\n--------------------\n");
							achievementsStrBuffer.append(detVb1.getLevelAchievements());
							achievementsStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getSelfAppraisal())){
							selfApprasalStrBuffer.append(detVb1.getMakerName());
							selfApprasalStrBuffer.append("\n--------------------\n");
							selfApprasalStrBuffer.append(detVb1.getSelfAppraisal());
							selfApprasalStrBuffer.append("\n");
						}
					}else if(idx == 2){
						detVb.setLevelScore2(detVb1.getLevelScore());
						if(ValidationUtil.isValid(detVb1.getLevelRemarks())){
							remarksStrBuffer.append("\n"+detVb1.getMakerName());
							remarksStrBuffer.append("\n--------------------\n");
							remarksStrBuffer.append(detVb1.getLevelRemarks());
							remarksStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getLevelAchievements())){
							achievementsStrBuffer.append("\n"+detVb1.getMakerName());
							achievementsStrBuffer.append("\n--------------------\n");
							achievementsStrBuffer.append(detVb1.getLevelAchievements());
							achievementsStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getSelfAppraisal())){
							selfApprasalStrBuffer.append("\n"+detVb1.getMakerName());
							selfApprasalStrBuffer.append("\n--------------------\n");
							selfApprasalStrBuffer.append(detVb1.getSelfAppraisal());
							selfApprasalStrBuffer.append("\n");
						}
					}else if(idx == 3){
						detVb.setLevelScore3(detVb1.getLevelScore());
						if(ValidationUtil.isValid(detVb1.getLevelRemarks())){
							remarksStrBuffer.append("\n"+detVb1.getMakerName());
							remarksStrBuffer.append("\n--------------------\n");
							remarksStrBuffer.append(detVb1.getLevelRemarks());
							remarksStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getLevelAchievements())){
							achievementsStrBuffer.append("\n"+detVb1.getMakerName());
							achievementsStrBuffer.append("\n--------------------\n");
							achievementsStrBuffer.append(detVb1.getLevelAchievements());
							achievementsStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getSelfAppraisal())){
							selfApprasalStrBuffer.append("\n"+detVb1.getMakerName());
							selfApprasalStrBuffer.append("\n--------------------\n");
							selfApprasalStrBuffer.append(detVb1.getSelfAppraisal());
							selfApprasalStrBuffer.append("\n");
						}
					}else if(idx == 4){
						detVb.setLevelScore4(detVb1.getLevelScore());
						if(ValidationUtil.isValid(detVb1.getLevelRemarks())){
							remarksStrBuffer.append("\n"+detVb1.getMakerName());
							remarksStrBuffer.append("\n--------------------\n");
							remarksStrBuffer.append(detVb1.getLevelRemarks());
							remarksStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getLevelAchievements())){
							achievementsStrBuffer.append("\n"+detVb1.getMakerName());
							achievementsStrBuffer.append("\n--------------------\n");
							achievementsStrBuffer.append(detVb1.getLevelAchievements());
							achievementsStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getSelfAppraisal())){
							selfApprasalStrBuffer.append("\n"+detVb1.getMakerName());
							selfApprasalStrBuffer.append("\n--------------------\n");
							selfApprasalStrBuffer.append(detVb1.getSelfAppraisal());
							selfApprasalStrBuffer.append("\n");
						}
					}else if(idx == 5){
						detVb.setLevelScore5(detVb1.getLevelScore());
						if(ValidationUtil.isValid(detVb1.getLevelRemarks())){
							remarksStrBuffer.append("\n"+detVb1.getMakerName());
							remarksStrBuffer.append("\n--------------------\n");
							remarksStrBuffer.append(detVb1.getLevelRemarks());
							remarksStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getLevelAchievements())){
							achievementsStrBuffer.append("\n"+detVb1.getMakerName());
							achievementsStrBuffer.append("\n--------------------\n");
							achievementsStrBuffer.append(detVb1.getLevelAchievements());
							achievementsStrBuffer.append("\n");
						}
						if(ValidationUtil.isValid(detVb1.getSelfAppraisal())){
							selfApprasalStrBuffer.append("\n"+detVb1.getMakerName());
							selfApprasalStrBuffer.append("\n--------------------\n");
							selfApprasalStrBuffer.append(detVb1.getSelfAppraisal());
							selfApprasalStrBuffer.append("\n");
						}
					}
					idx++;
				}
				detVb.setLevelRemarks(remarksStrBuffer.toString());
				detVb.setLevelAchievements(achievementsStrBuffer.toString());
				detVb.setSelfAppraisal(selfApprasalStrBuffer.toString());
			}
			//Data for Recommendation Tab
			recommentionList = getConsistencyRatingDao().getRecommendation(pmTaskListVb);
			int recomIdx = 1;
			StringBuffer feedBackStrBuffer = new StringBuffer();
			StringBuffer actionPlanStrBuffer = new StringBuffer();
			StringBuffer commentsStrBuffer = new StringBuffer();
			StringBuffer trainingNeedsStrBuffer = new StringBuffer();
			StringBuffer appraiseCommentsStrBuffer = new StringBuffer();
 			for(PMTaskListVb pmTaskVb:(ArrayList<PMTaskListVb>)recommentionList){
 				if(recomIdx == 1){
					if(ValidationUtil.isValid(pmTaskVb.getFeedBackLevel1())){
						feedBackStrBuffer.append(pmTaskVb.getMakerName());
						feedBackStrBuffer.append("\n--------------------\n");
						feedBackStrBuffer.append(pmTaskVb.getFeedBackLevel1());
						feedBackStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getActionPlanLevel1())){
						actionPlanStrBuffer.append(pmTaskVb.getMakerName());
						actionPlanStrBuffer.append("\n--------------------\n");
						actionPlanStrBuffer.append(pmTaskVb.getActionPlanLevel1());
						actionPlanStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getTrainingNeedsLevel1())){
						trainingNeedsStrBuffer.append(pmTaskVb.getMakerName());
						trainingNeedsStrBuffer.append("\n--------------------\n");
						trainingNeedsStrBuffer.append(pmTaskVb.getTrainingNeedsLevel1());
						trainingNeedsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getGeneralCommentsLevel1())){
						commentsStrBuffer.append(pmTaskVb.getMakerName());
						commentsStrBuffer.append("\n--------------------\n");
						commentsStrBuffer.append(pmTaskVb.getGeneralCommentsLevel1());
						commentsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getAppraiseeComments())){
						appraiseCommentsStrBuffer.append(pmTaskVb.getMakerName());
						appraiseCommentsStrBuffer.append("\n--------------------\n");
						appraiseCommentsStrBuffer.append(pmTaskVb.getAppraiseeComments());
						appraiseCommentsStrBuffer.append("\n");
					}
				}else if(recomIdx == 2){
					if(ValidationUtil.isValid(pmTaskVb.getFeedBackLevel1())){
						feedBackStrBuffer.append("\n"+pmTaskVb.getMakerName());
						feedBackStrBuffer.append("\n--------------------\n");
						feedBackStrBuffer.append(pmTaskVb.getFeedBackLevel1());
						feedBackStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getActionPlanLevel1())){
						actionPlanStrBuffer.append("\n"+pmTaskVb.getMakerName());
						actionPlanStrBuffer.append("\n--------------------\n");
						actionPlanStrBuffer.append(pmTaskVb.getActionPlanLevel1());
						actionPlanStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getTrainingNeedsLevel1())){
						trainingNeedsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						trainingNeedsStrBuffer.append("\n--------------------\n");
						trainingNeedsStrBuffer.append(pmTaskVb.getTrainingNeedsLevel1());
						trainingNeedsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getGeneralCommentsLevel1())){
						commentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						commentsStrBuffer.append("\n--------------------\n");
						commentsStrBuffer.append(pmTaskVb.getGeneralCommentsLevel1());
						commentsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getAppraiseeComments())){
						appraiseCommentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						appraiseCommentsStrBuffer.append("\n--------------------\n");
						appraiseCommentsStrBuffer.append(pmTaskVb.getAppraiseeComments());
						appraiseCommentsStrBuffer.append("\n");
					}
					
				}else if(recomIdx == 3){
					if(ValidationUtil.isValid(pmTaskVb.getFeedBackLevel1())){
						feedBackStrBuffer.append("\n"+pmTaskVb.getMakerName());
						feedBackStrBuffer.append("\n--------------------\n");
						feedBackStrBuffer.append(pmTaskVb.getFeedBackLevel1());
						feedBackStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getActionPlanLevel1())){
						actionPlanStrBuffer.append("\n"+pmTaskVb.getMakerName());
						actionPlanStrBuffer.append("\n--------------------\n");
						actionPlanStrBuffer.append(pmTaskVb.getActionPlanLevel1());
						actionPlanStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getTrainingNeedsLevel1())){
						trainingNeedsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						trainingNeedsStrBuffer.append("\n--------------------\n");
						trainingNeedsStrBuffer.append(pmTaskVb.getTrainingNeedsLevel1());
						trainingNeedsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getGeneralCommentsLevel1())){
						commentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						commentsStrBuffer.append("\n--------------------\n");
						commentsStrBuffer.append(pmTaskVb.getGeneralCommentsLevel1());
						commentsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getAppraiseeComments())){
						appraiseCommentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						appraiseCommentsStrBuffer.append("\n--------------------\n");
						appraiseCommentsStrBuffer.append(pmTaskVb.getAppraiseeComments());
						appraiseCommentsStrBuffer.append("\n");
					}
					
				}else if(recomIdx == 4){
					if(ValidationUtil.isValid(pmTaskVb.getFeedBackLevel1())){
						feedBackStrBuffer.append("\n"+pmTaskVb.getMakerName());
						feedBackStrBuffer.append("\n--------------------\n");
						feedBackStrBuffer.append(pmTaskVb.getFeedBackLevel1());
						feedBackStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getActionPlanLevel1())){
						actionPlanStrBuffer.append("\n"+pmTaskVb.getMakerName());
						actionPlanStrBuffer.append("\n--------------------\n");
						actionPlanStrBuffer.append(pmTaskVb.getActionPlanLevel1());
						actionPlanStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getTrainingNeedsLevel1())){
						trainingNeedsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						trainingNeedsStrBuffer.append("\n--------------------\n");
						trainingNeedsStrBuffer.append(pmTaskVb.getTrainingNeedsLevel1());
						trainingNeedsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getGeneralCommentsLevel1())){
						commentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						commentsStrBuffer.append("\n--------------------\n");
						commentsStrBuffer.append(pmTaskVb.getGeneralCommentsLevel1());
						commentsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getAppraiseeComments())){
						appraiseCommentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						appraiseCommentsStrBuffer.append("\n--------------------\n");
						appraiseCommentsStrBuffer.append(pmTaskVb.getAppraiseeComments());
						appraiseCommentsStrBuffer.append("\n");
					}
					
				}else if(recomIdx == 5){
					if(ValidationUtil.isValid(pmTaskVb.getFeedBackLevel1())){
						feedBackStrBuffer.append("\n"+pmTaskVb.getMakerName());
						feedBackStrBuffer.append("\n--------------------\n");
						feedBackStrBuffer.append(pmTaskVb.getFeedBackLevel1());
						feedBackStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getActionPlanLevel1())){
						actionPlanStrBuffer.append("\n"+pmTaskVb.getMakerName());
						actionPlanStrBuffer.append("\n--------------------\n");
						actionPlanStrBuffer.append(pmTaskVb.getActionPlanLevel1());
						actionPlanStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getTrainingNeedsLevel1())){
						trainingNeedsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						trainingNeedsStrBuffer.append("\n--------------------\n");
						trainingNeedsStrBuffer.append(pmTaskVb.getTrainingNeedsLevel1());
						trainingNeedsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getGeneralCommentsLevel1())){
						commentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						commentsStrBuffer.append("\n--------------------\n");
						commentsStrBuffer.append(pmTaskVb.getGeneralCommentsLevel1());
						commentsStrBuffer.append("\n");
					}
					if(ValidationUtil.isValid(pmTaskVb.getAppraiseeComments())){
						appraiseCommentsStrBuffer.append("\n"+pmTaskVb.getMakerName());
						appraiseCommentsStrBuffer.append("\n--------------------\n");
						appraiseCommentsStrBuffer.append(pmTaskVb.getAppraiseeComments());
						appraiseCommentsStrBuffer.append("\n");
					}
				}
 				recomIdx++;
 			}
			pmTaskListVb.setFeedBackLevel1(feedBackStrBuffer.toString());
			pmTaskListVb.setActionPlanLevel1(actionPlanStrBuffer.toString());
			pmTaskListVb.setTrainingNeedsLevel1(trainingNeedsStrBuffer.toString());
			pmTaskListVb.setGeneralCommentsLevel1(commentsStrBuffer.toString());
			pmTaskListVb.setAppraiseeComments(appraiseCommentsStrBuffer.toString());
			List<String> templateIds = new ArrayList<String>();
			categoryAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(209);
			arrListLocal.add(categoryAC);
			subCategoryAC = getNumSubTabDao().findActiveNumSubTabsByNumTab(210);
			arrListLocal.add(subCategoryAC);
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
			exceptionCode.setRequest(arrListLocal);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode saveAssessmentResults(PMTaskListVb pmTaskListVb, List<KPIProcessDefinitionDetailsVb> details){
		VisionUsersVb visionUsersLocalVb = SessionContextHolder.getContext();
		pmTaskListVb.setAppraiserId(visionUsersLocalVb.getStaffId());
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
			exceptionCode = getConsistencyRatingDao().saveOrUpdate(clonedObject, clonedObjectList);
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
		vObject.setRoleCodeAt(601);
		vObject.setProcessStatusNt(206);
	}
	@Override
	protected AbstractDao<PMTaskListVb> getScreenDao() {
		return consistencyRatingDao;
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

	public ConsistencyRatingDao getConsistencyRatingDao() {
		return consistencyRatingDao;
	}

	public void setConsistencyRatingDao(ConsistencyRatingDao consistencyRatingDao) {
		this.consistencyRatingDao = consistencyRatingDao;
	}
}
