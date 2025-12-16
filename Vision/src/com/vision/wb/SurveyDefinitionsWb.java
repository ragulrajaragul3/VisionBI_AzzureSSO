/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.SurveyDefinitionsDao;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.SurveyDefinitionsVb;

public class SurveyDefinitionsWb extends AbstractWorkerBean<SurveyDefinitionsVb>{
	
	private SurveyDefinitionsDao surveyDefinitionsDao;
	public static Logger logger = Logger.getLogger(SurveyDefinitionsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("SURVEY_QUESTIONS_DEF");
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(211);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<SurveyDefinitionsVb> approvedCollection, List<SurveyDefinitionsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lCountry = new ReviewResultVb("Country",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lquestionId = new ReviewResultVb("Question Id",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getQuestionId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getQuestionId());
		lResult.add(lquestionId);
		ReviewResultVb lDesc = new ReviewResultVb("Question",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getQuestionIdDesc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getQuestionIdDesc());
		lResult.add(lDesc);
		ReviewResultVb lCatagory = new ReviewResultVb("Category",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), pendingCollection.get(0).getCategory()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), approvedCollection.get(0).getCategory()));
		lResult.add(lCatagory);
		ReviewResultVb lType = new ReviewResultVb("Type",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getType());
		lResult.add(lType);
		ReviewResultVb lTemplateId = new ReviewResultVb("Rating Template Id",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTemplateId(),
						(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTemplateId());
		lResult.add(lTemplateId);
		ReviewResultVb lErrorCodeStatus = new ReviewResultVb("Survey Question Status",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getSqdStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getSqdStatus()));
		lResult.add(lErrorCodeStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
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
	protected void setVerifReqDeleteType(SurveyDefinitionsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("SURVEY_QUESTIONS_DEF");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public SurveyDefinitionsDao getSurveyDefinitionsDao() {
		return surveyDefinitionsDao;
	}
	public void setSurveyDefinitionsDao(SurveyDefinitionsDao surveyDefinitionsDao) {
		this.surveyDefinitionsDao = surveyDefinitionsDao;
	}
	@Override
	protected void setAtNtValues(SurveyDefinitionsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setSqdStatusNt(1);
	}
	@Override
	protected AbstractDao<SurveyDefinitionsVb> getScreenDao() {
		return surveyDefinitionsDao;
	}
}