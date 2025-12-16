package com.vision.scheduler;

import java.util.Date;
import java.util.TimerTask;

import org.apache.log4j.Logger;

import com.vision.wb.CatalogEmailScheduleWb;
import com.vision.wb.EmailScheduleWb;


public class EmailScheduler extends TimerTask {
	public static Logger logger = Logger.getLogger(EmailScheduler.class);
	EmailScheduleWb emailScheduleWb;
	CatalogEmailScheduleWb catalogEmailScheduleWb;
	private boolean scheduler;
	public void run() {
		try{
			if(scheduler){
				if(logger.isDebugEnabled()){
					logger.debug("Started timer task at:" + (new Date()).toString());
				}
				getEmailScheduleWb().sendEmail();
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
	public EmailScheduleWb getEmailScheduleWb() {
		return emailScheduleWb;
	}
	public void setEmailScheduleWb(EmailScheduleWb emailScheduleWb) {
		this.emailScheduleWb = emailScheduleWb;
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