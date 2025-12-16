package com.vision.scheduler;


import java.util.Date;
import java.util.TimerTask;

import org.apache.log4j.Logger;

import com.vision.dao.CommonDao;
import com.vision.wb.KPIEmailSchedulerWb;

public class KPIEmailScheduler extends TimerTask {
	public static Logger logger = Logger.getLogger(KPIEmailScheduler.class);
	private CommonDao commonDao;
	private KPIEmailSchedulerWb kpiEmailSchedulerWb;
	private boolean scheduler;
	public void run() {
		try{
			if(!scheduler){
				return;
			}
			String kpiSchedular = getCommonDao().findVisionVariableValue("KPI_SCHEDULER");
			if(kpiSchedular != null && "Y".equalsIgnoreCase(kpiSchedular)){
				if(logger.isDebugEnabled()){
					logger.error("KPI Started timer task at:" + (new Date()).toString());
				}
				getKpiEmailSchedulerWb().sendEmail();
				if(logger.isDebugEnabled()){
					logger.debug("KPI Ended timer task at:" + (new Date()).toString());
				}
			}
		}catch(Exception e){
			logger.error("KPI Error in timer task ." ,e);
			e.printStackTrace();
		}
	}
	public KPIEmailSchedulerWb getKpiEmailSchedulerWb() {
		return kpiEmailSchedulerWb;
	}
	public void setKpiEmailSchedulerWb(KPIEmailSchedulerWb kpiEmailSchedulerWb) {
		this.kpiEmailSchedulerWb = kpiEmailSchedulerWb;
	}
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	public boolean isScheduler() {
		return scheduler;
	}
	public void setScheduler(boolean scheduler) {
		this.scheduler = scheduler;
	}
}
