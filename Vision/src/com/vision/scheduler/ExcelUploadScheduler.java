package com.vision.scheduler;


import java.util.Date;
import java.util.TimerTask;

import org.apache.log4j.Logger;

import com.vision.dao.CommonDao;
import com.vision.wb.ExcelUploadPc;

public class ExcelUploadScheduler extends TimerTask {
	private CommonDao commonDao;
	public static Logger logger = Logger.getLogger(ExcelUploadScheduler.class);
	private ExcelUploadPc excelUploadPc;
	private boolean uploadScheduler;
	public void run() {
		try{
			if(uploadScheduler){
				int uploadCount = getCommonDao().getUploadCount();
				if(uploadCount != 0){
					if(logger.isDebugEnabled()){
						logger.error("Upload Started timer task at:" + (new Date()).toString());
					}
					getExcelUploadPc().uploadData();
					if(logger.isDebugEnabled()){
						logger.debug("Upload Ended timer task at:" + (new Date()).toString());
					}
				}	
			}else{
				return;
			}
		}catch(Exception e){
			e.printStackTrace();
			logger.error("Excel Upload Error in timer task ." ,e);
			e.printStackTrace();
		}
	}
	public ExcelUploadPc getExcelUploadPc() {
		return excelUploadPc;
	}
	public void setExcelUploadPc(ExcelUploadPc excelUploadPc) {
		this.excelUploadPc = excelUploadPc;
	}
	public boolean isScheduler() {
		return uploadScheduler;
	}
	public void setUploadScheduler(boolean uploadScheduler) {
		this.uploadScheduler = uploadScheduler;
	}
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}	
}
