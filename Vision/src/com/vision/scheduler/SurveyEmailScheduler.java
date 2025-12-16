package com.vision.scheduler;


import java.util.Date;
import java.util.TimerTask;

import org.apache.log4j.Logger;

import com.vision.dao.CommonDao;
import com.vision.wb.SurveyEmailSchedulerWb;

public class SurveyEmailScheduler extends TimerTask {
	public static Logger logger = Logger.getLogger(KPIEmailScheduler.class);
	private CommonDao commonDao;
	private SurveyEmailSchedulerWb surveyEmailSchedulerWb;
	private boolean scheduler;
	public void run() {
		try{
			if(!scheduler){
				return;
			}
			String kpiSchedular = getCommonDao().findVisionVariableValue("SURVEY_SCHEDULER");
			if(kpiSchedular != null && "Y".equalsIgnoreCase(kpiSchedular)){
				if(logger.isDebugEnabled()){
					logger.error("Survey Started timer task at:" + (new Date()).toString());
				}
				getSurveyEmailSchedulerWb().sendEmail();
				if(logger.isDebugEnabled()){
					logger.debug("Survey Ended timer task at:" + (new Date()).toString());
				}
			}
		}catch(Exception e){
			logger.error("Survey Error in timer task ." ,e);
			e.printStackTrace();
		}
	}
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	public SurveyEmailSchedulerWb getSurveyEmailSchedulerWb() {
		return surveyEmailSchedulerWb;
	}
	public void setSurveyEmailSchedulerWb(
			SurveyEmailSchedulerWb surveyEmailSchedulerWb) {
		this.surveyEmailSchedulerWb = surveyEmailSchedulerWb;
	}
	public boolean isScheduler() {
		return scheduler;
	}
	public void setScheduler(boolean scheduler) {
		this.scheduler = scheduler;
	}
}
