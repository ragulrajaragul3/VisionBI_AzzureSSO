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
import com.vision.dao.SurveyEmailScheduleDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.VisionUsersVb;

public class SurveyEmailSchedulerWb extends AbstractWorkerBean<KPIEmailScheduleVb> {
	public static Logger logger = Logger.getLogger(SurveyEmailSchedulerWb.class);
	private VisionUsersDao visionUsersDao;
	private JavaMailSenderImpl javaMailSender;
	private VelocityEngine velocityEngine;
	private SurveyEmailScheduleDao surveyEmailScheduleDao;
	
	public void sendEmail(){
		VisionUsersVb systemUser = null;
		List<KPIEmailScheduleVb> scheduleList = null;
		KPIEmailScheduleVb vObjVb = new KPIEmailScheduleVb();
		String defaultCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
		String defaultLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
		vObjVb.setCountry(defaultCountry);
		vObjVb.setLeBook(defaultLeBook);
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
		scheduleList = surveyEmailScheduleDao.getQueryResultsForEmailSchedule(vObjVb);
		if(scheduleList!=null && scheduleList.size()>0){
			//List<SurveyEmailSender> threads = new ArrayList<SurveyEmailSender>(scheduleList.size());
			for(KPIEmailScheduleVb vObj : scheduleList){
				if(!ValidationUtil.isValid(vObj.getStaffMailId())){
					vObj.setEmailStatus("E");
					getSurveyEmailScheduleDao().updateSurveyScheduRecord(vObj, CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "", ""));
					continue;
				}
				vObj.setSystemMailId(systemUser.getUserEmailId());
				SurveyEmailSender fetcher = new SurveyEmailSender(vObj);
				//threads.add(fetcher);
//				logger.error("INFO: Starting the Email Schedule User Id: "+vObj.getUserId()+" Report Id:"+vObj.getReportId());
				new Thread(fetcher).start();
			}
			/*for(SurveyEmailSender es:threads){
				long count = 0;
				while(!es.isEmailSent){
					//If Count is more than 200
					try {
						Thread.sleep(1500);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					count++;
					if(count > 200){
						ExceptionCode excepCode = new ExceptionCode();
						excepCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
						es.vObj.setEmailStatus("E");
						getSurveyEmailScheduleDao().updateSurveyScheduRecord(es.vObj, excepCode);
//						logger.error("Unable to schedule Email for the report :"+ es.toString());
						break;
					}
				}
			}*/
		}
	}
	class SurveyEmailSender implements Runnable {
		boolean isEmailSent = false;
		boolean isErrorOccured = false;
		ExceptionCode exceptionCode;
		KPIEmailScheduleVb vObj;
		public SurveyEmailSender(KPIEmailScheduleVb scheduleReportVb){
			this.vObj = scheduleReportVb;
		}
		public void run() {
			try{
				exceptionCode = doSendEmail(vObj);
				exceptionCode = getSurveyEmailScheduleDao().updateSurveyScheduRecord(vObj, exceptionCode);
				isEmailSent = true;
			}catch(RuntimeCustomException rex){
				isEmailSent = true;
				isErrorOccured = true;
				exceptionCode = rex.getCode();
				vObj.setEmailStatus("E");
				getSurveyEmailScheduleDao().updateSurveyScheduRecord(vObj, exceptionCode);
				logger.error("Exception in getting the Email Schedule.", rex);
				rex.printStackTrace();
			}catch(Exception e){
				isEmailSent = true;
				isErrorOccured = true;
				vObj.setEmailStatus("E");
				getSurveyEmailScheduleDao().updateSurveyScheduRecord(vObj, exceptionCode);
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
						msgSub = "Survey Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_SURVEY_PROCESS_CREATED.vm", map);
					}else if(vObject.getProcessStatus() == 2){// 2 Writing to Staff in progress reminder
						msgSub = "Survey Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_SURVEY_INPROG.vm", map);						
					}else if(vObject.getProcessStatus() == 3){// 3 Writing to HR
						msgSub = "Survey Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_SURVEY_COMPLETE.vm", map);						
					}else if(vObject.getProcessStatus() == 4){// 4 Survey Close
						msgSub = "Survey Closed Notification";
						map.put("emailScheduler", vObject);
						msgBody = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "com/vision/wb/SR_EMAIL_SURVEY_CLOSED.vm", map);						
					}
					message.setText(msgBody, true);
					message.setSubject(msgSub);
				}
			};
	        //getJavaMailSender().send(msg);
		    Session session = Session.getDefaultInstance(getJavaMailSender().getJavaMailProperties(),  new Authenticator() {
		            @Override
		                    protected PasswordAuthentication getPasswordAuthentication() {
		                      if( getJavaMailSender().getUsername() == null | getJavaMailSender().getPassword() == null ) 
		                         return null;
		                      return new PasswordAuthentication( getJavaMailSender().getUsername() , getJavaMailSender().getPassword() );
		                    }
		    });
		    getJavaMailSender().setSession(session);
		    getJavaMailSender().send(msg);
		}catch (MailAuthenticationException e) {
			e.printStackTrace();
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Survey Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e) {
			e.printStackTrace();
			ExceptionCode exceptionCode = CommonUtils.getResultObject("Survey Email Schedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		ExceptionCode exceptionCode = CommonUtils.getResultObject("Survey Email Schedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
		exceptionCode.setOtherInfo(vObject);
		return exceptionCode;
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
	public SurveyEmailScheduleDao getSurveyEmailScheduleDao() {
		return surveyEmailScheduleDao;
	}
	public void setSurveyEmailScheduleDao(
			SurveyEmailScheduleDao surveyEmailScheduleDao) {
		this.surveyEmailScheduleDao = surveyEmailScheduleDao;
	}
	public JavaMailSenderImpl getJavaMailSender() {
		return javaMailSender;
	}
	public void setJavaMailSender(JavaMailSenderImpl javaMailSender) {
		this.javaMailSender = javaMailSender;
	}
}
