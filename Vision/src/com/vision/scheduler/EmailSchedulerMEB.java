package com.vision.scheduler;

import java.util.Date;
import java.util.TimerTask;

import org.apache.log4j.Logger;

import com.vision.wb.CatalogEmailScheduleWb;
import com.vision.wb.EmailScheduleMEBWb;


public class EmailSchedulerMEB extends TimerTask {
	public static Logger logger = Logger.getLogger(EmailSchedulerMEB.class);
	EmailScheduleMEBWb emailScheduleMEBWb;
	CatalogEmailScheduleWb catalogEmailScheduleWb;
	public EmailScheduleMEBWb getEmailScheduleMEBWb() {
		return emailScheduleMEBWb;
	}

	public void setEmailScheduleMEBWb(EmailScheduleMEBWb emailScheduleMEBWb) {
		this.emailScheduleMEBWb = emailScheduleMEBWb;
	}
	private boolean scheduler;
	public void run() {
		try{
			if(scheduler){
				if(logger.isDebugEnabled()){
					logger.debug("Started timer task at:" + (new Date()).toString());
				}
				getEmailScheduleMEBWb().sendEmail();
				if(logger.isDebugEnabled()){
					logger.debug("Ended timer task at:" + (new Date()).toString());
				}
				
				if(logger.isDebugEnabled()){
					logger.debug("Catalog Started timer task at:" + (new Date()).toString());
				}
				getCatalogEmailScheduleWb().sendEmail();
				if(logger.isDebugEnabled()){
					logger.debug("Catalog Ended timer task at:" + (new Date()).toString());
				}
			}
		}catch(Exception e){
			logger.error("Error in timer task ." ,e);
			e.printStackTrace();
		}
	}
	
	public boolean isScheduler() {
		return scheduler;
	}
	public void setScheduler(boolean scheduler) {
		this.scheduler = scheduler;
	}

	public CatalogEmailScheduleWb getCatalogEmailScheduleWb() {
		return catalogEmailScheduleWb;
	}

	public void setCatalogEmailScheduleWb(CatalogEmailScheduleWb catalogEmailScheduleWb) {
		this.catalogEmailScheduleWb = catalogEmailScheduleWb;
	}
}