package com.vision.wb;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.internet.MimeMessage;

import org.apache.log4j.Logger;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.ui.velocity.VelocityEngineUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.KPIEmailScheduleDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.VisionUsersVb;

public class KPIEmailSchedulerWb extends AbstractWorkerBean<KPIEmailScheduleVb> {
	public static Logger logger = Logger.getLogger(KPIEmailSchedulerWb.class);
	private KPIEmailScheduleDao kpiEmailScheduleDao;
	private VisionUsersDao visionUsersDao;
	private JavaMailSenderImpl javaMailSender;
	private VelocityEngine velocityEngine;
	
	public void sendEmail(){
		VisionUsersVb systemUser = null;
		List<KPIEmailScheduleVb> scheduleList = null;
		KPIEmailScheduleVb vObjVb = new KPIEmailScheduleVb();
		String defaultCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
		String defaultLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
		String versionId=getCommonDao().findVisionVariableValue("ACTIVE_KPI_VERSION_"+defaultCountry+"_"+defaultLeBook);
		vObjVb.setCountry(defaultCountry);
		vObjVb.setLeBook(defaultLeBook);
		vObjVb.setKpiVersionId(versionId);
		
		String systemUserId = getCommonDao().findVisionVariableValue("SYSTEM_USER_ID");
		if(ValidationUtil.isValidId(systemUserId)){
			VisionUsersVb lRpeUsersVb = new VisionUsersVb();
			lRpeUsersVb.setVisionId(Integer.parseInt(systemUserId));
			List<VisionUsersVb> result = visionUsersDao.getQueryPopupResults(lRpeUsersVb);
			if(result != null && !result.isEmpty()){
				systemUser = result.get(0);
			}
		}
		if(systemUser == null){
			//Return with inserting the log message
			logger.error("Error: System User is null");
			return;
		}
		SessionContextHolder.setContext(systemUser);
		scheduleList = kpiEmailScheduleDao.getQueryResultsForEmailSchedule(vObjVb);
		if(scheduleList!=null && scheduleList.size()>0){
		//	List<KPIEmailSender> threads = new ArrayList<KPIEmailSender>(scheduleList.size());
			for(KPIEmailScheduleVb vObj : scheduleList){
				if(!ValidationUtil.isValid(vObj.getStaffMailId())){
					vObj.setEmailStatus("E");
					getKpiEmailScheduleDao().updateKpiScheduRecord(vObj, CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "", ""));
					continue;
				}
				vObj.setSystemMailId(systemUser.getUserEmailId());
				KPIEmailSender fetcher = new KPIEmailSender(vObj);
				//threads.add(fetcher);
//				logger.error("INFO: Starting the Email Schedule User Id: "+vObj.getUserId()+" Report Id:"+vObj.getReportId());
				new Thread(fetcher).start();
			}
			/*for(KPIEmailSender es:threads){
				long count = 0;
				while(!es.isEmailSent){
					//If Count is more than 200
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					count++;
					if(count > 200){
						ExceptionCode excepCode = new ExceptionCode();
						excepCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
						es.vObj.setEmailStatus("E");
						getKpiEmailScheduleDao().updateKpiScheduRecord(es.vObj, excepCode);
//						logger.error("Unable to schedule Email for the report :"+ es.toString());
						break;
					}
				}
			}*/
		}
	}
	class KPIEmailSender implements Runnable {
		boolean isEmailSent = false;
		boolean isErrorOccured = false;
		ExceptionCode exceptionCode;
		KPIEmailScheduleVb vObj;
		public KPIEmailSender(KPIEmailScheduleVb scheduleReportVb){
			this.vObj = scheduleReportVb;
		}
		public void run() {
			try{
				exceptionCode = doSendEmail(vObj);
				exceptionCode = getKpiEmailScheduleDao().updateKpiScheduRecord(vObj, exceptionCode);
				isEmailSent = true;
			}catch(RuntimeCustomException rex){
				isEmailSent = true;
				isErrorOccured = true;
				exceptionCode = rex.getCode();
				vObj.setEmailStatus("E");
				getKpiEmailScheduleDao().updateKpiScheduRecord(vObj, exceptionCode);
				logger.error("Exception in getting the Email Schedule.", rex);
				rex.printStackTrace();
			}catch(Exception e){
				isEmailSent = true;
				isErrorOccured = true;
				vObj.setEmailStatus("E");
				getKpiEmailScheduleDao().updateKpiScheduRecord(vObj, exceptionCode);
				logger.error("Exception in getting the Email Schedule.", e);
				e.printStackTrace();
			}
		}
	}
	
	public ExceptionCode doSendEmail(final KPIEmailScheduleVb vObject){
		try{
			MimeMessagePreparator msg = new MimeMessagePreparator(){
				public void prepare(MimeMessage mimeMessage) throws Exception {
					MimeMessageHelper message = new MimeMessageHelper(mimeMessage, false, "UTF-8");
					Map<String , Object> map = new HashMap<String, Object>();
					String msgBody = null;
					String msgSub = "";
					message.setFrom(vObject.getSystemMailId());
					message.setTo(vObject.getStaffMailId());
					if(vObject.getProcessStatus() == 1){
						msgSub = "KPI Process Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_PROCESS_CREATED.vm", map);
					}else if(vObject.getProcessStatus() == 2){
						msgSub = "KPI Rejected Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_KPI_REJECTED.vm", map);
					}else if(vObject.getProcessStatus() == 3){
						msgSub = "KPI Process Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_PROCESS_NOT_STARTED.vm", map);						
					}else if(vObject.getProcessStatus() == 5){ // Process Complete
						msgSub = "KPI Process Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_PROCESS_COMPLETE.vm", map);
					}else if(vObject.getProcessStatus() == 7){// 7 Review Pending
						msgSub = "Self Appraisal Pending";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_PROCESS_REVIEW_PENDING.vm", map);						
					}else if(vObject.getProcessStatus() == 8){ // 8 Appraise Reject
						msgSub = "Appraisee Rejected Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_APPRAISEE_REJECTED.vm", map);
					}
					message.setText(msgBody, true);
					message.setSubject(msgSub);
				}
			};
	        //getJavaMailSender().send(msg);
		    Session session = Session.getDefaultInstance(getJavaMailSender().getJavaMailProperties(),  new Authenticator() {
	            @Override
	                    protected PasswordAuthentication getPasswordAuthentication() {
	                      if( getJavaMailSender().getUsername() == null || getJavaMailSender().getPassword() == null ) 
	                         return null;
	                      return new PasswordAuthentication( getJavaMailSender().getUsername() , getJavaMailSender().getPassword() );
	                    }
		    });
		    getJavaMailSender().setSession(session);
		    getJavaMailSender().send(msg);
		}catch (MailAuthenticationException e) {
			e.printStackTrace();
			ExceptionCode exceptionCode = CommonUtils.getResultObject("KPI Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e) {
			e.printStackTrace();
			ExceptionCode exceptionCode = CommonUtils.getResultObject("KPI Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		ExceptionCode exceptionCode = CommonUtils.getResultObject("KPI Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
	}
	public KPIEmailScheduleDao getKpiEmailScheduleDao() {
		return kpiEmailScheduleDao;
	}

	public void setKpiEmailScheduleDao(KPIEmailScheduleDao kpiEmailScheduleDao) {
		this.kpiEmailScheduleDao = kpiEmailScheduleDao;
	}

	@Override
	protected AbstractDao<KPIEmailScheduleVb> getScreenDao() {
		return null;
	}

	@Override
	protected void setAtNtValues(KPIEmailScheduleVb object) {
		
	}

	@Override
	protected void setVerifReqDeleteType(KPIEmailScheduleVb object) {
	}
	public VisionUsersDao getVisionUsersDao() {
		return visionUsersDao;
	}
	public void setVisionUsersDao(VisionUsersDao visionUsersDao) {
		this.visionUsersDao = visionUsersDao;
	}
	public VelocityEngine getVelocityEngine() {
		return velocityEngine;
	}
	public void setVelocityEngine(VelocityEngine velocityEngine) {
		this.velocityEngine = velocityEngine;
	}
	public JavaMailSenderImpl getJavaMailSender() {
		return javaMailSender;
	}
	public void setJavaMailSender(JavaMailSenderImpl javaMailSender) {
		this.javaMailSender = javaMailSender;
	}
}
