package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.SurveyStatusReportDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.SurveyStatusReportVb;

public class SurveyStatusReportWb extends AbstractDynaWorkerBean<SurveyStatusReportVb> {
	public static Logger logger = Logger.getLogger(SurveyStatusReportWb.class);
	private SurveyStatusReportDao surveyStatusReportDao;
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(208);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(205,new int[]{1,2,3});
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	public ExceptionCode getQueryResults(SurveyStatusReportVb dobj){
		dobj.setVerificationRequired(false);
		List<SurveyStatusReportVb> collTemp = getSurveyStatusReportDao().getQueryResults(dobj,0);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			dobj.setCountry(collTemp.get(0).getCountry());
			dobj.setLeBook(collTemp.get(0).getLeBook());
			dobj.setProcessStatus(collTemp.get(0).getProcessStatus());
			dobj.setDefinitionDesc(collTemp.get(0).getDefinitionDesc());
			dobj.setValidityStart(collTemp.get(0).getValidityStart());
			dobj.setValidityEnd(collTemp.get(0).getValidityEnd());
			dobj.setVisionOuc(collTemp.get(0).getVisionOuc());
			dobj.setVisionOucDesc(collTemp.get(0).getVisionOucDesc());
			doSetDesctiptionsAfterQuery(collTemp);
			dobj.setOverAllScore(getSurveyStatusReportDao().getFinalScore(dobj));				
			
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultForRating(SurveyStatusReportVb dobj){
		dobj.setVerificationRequired(false);
		dobj.setMaxRecords(25);
		dobj.setTotalRows(dobj.getTotalRows());
		dobj.setCurrentPage(dobj.getCurrentPage());
		List<SurveyStatusReportVb> collTemp = getSurveyStatusReportDao().getQueryResultForRating(dobj,0);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(collTemp);
			List<SurveyStatusReportVb> collTemp1 = getSurveyStatusReportDao().getQueryResultForRecommendation(dobj);
			if(collTemp1.size()!=0){
				dobj.setFinalScore(collTemp1.get(0).getFinalScore());
				dobj.setComments(collTemp1.get(0).getComments());
			}
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<SurveyStatusReportVb> getScreenDao() {
		return surveyStatusReportDao;
	}

	@Override
	protected void setAtNtValues(SurveyStatusReportVb vObject) {
		vObject.setProcessStatusNt(208);
	}

	@Override
	protected void setVerifReqDeleteType(SurveyStatusReportVb object) {
		// TODO Auto-generated method stub
		
	}
	public SurveyStatusReportDao getSurveyStatusReportDao() {
		return surveyStatusReportDao;
	}
	public void setSurveyStatusReportDao(SurveyStatusReportDao surveyStatusReportDao) {
		this.surveyStatusReportDao = surveyStatusReportDao;
	}
}

