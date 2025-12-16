package com.vision.wb;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.apache.log4j.Logger;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.ui.velocity.VelocityEngineUtils;

import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIEmailScheduleVb;

public class KPIEmailSchedulerMTWb extends KPIEmailSchedulerWb {
	public static Logger logger = Logger.getLogger(EmailScheduleMTWb.class);
	public ExceptionCode doSendEmail(KPIEmailScheduleVb vObject){
		try{
			Session session = Session.getDefaultInstance(getJavaMailSender().getJavaMailProperties(),  new Authenticator() {
		        @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                  if( getJavaMailSender().getUsername() == null || getJavaMailSender().getPassword() == null ) 
                     return null;
                  return new PasswordAuthentication( getJavaMailSender().getUsername() , getJavaMailSender().getPassword() );
                }
			});
			session.setDebug(true);
			prepareMail(session, vObject);
		}catch (MailAuthenticationException e) {
			e.printStackTrace();
			ExceptionCode exceptionCode = CommonUtils.getResultObject("KPI EmailSchedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e) {
			e.printStackTrace();
			ExceptionCode exceptionCode = CommonUtils.getResultObject("KPI EmailSchedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		System.out.println("KPI Returnin Success");
		return CommonUtils.getResultObject("", Constants.SUCCESSFUL_OPERATION, "", "");
	}
	private void prepareMail(Session session, final KPIEmailScheduleVb vObject) 
	throws MailAuthenticationException, MessagingException, IOException{
	    MimeMessage message = new MimeMessage(session);
	    MimeBodyPart messagePart = new MimeBodyPart();
		String msgBody = "";
		String msgSub = "";
		Map<String , Object> map = new HashMap<String, Object>();
    	message.setSentDate(new Date());
        if(ValidationUtil.isValid(vObject.getStaffMailId())){
			String[] ids = vObject.getStaffMailId().split(";");
			for(String id:ids){
				message.addRecipient(Message.RecipientType.TO,new InternetAddress(id));
			}
			
		}
		if(vObject.getProcessStatus() == 1){
			msgSub = "KPI Process Notification";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_PROCESS_CREATED.vm", map);
		}else if(vObject.getProcessStatus() == 2){
			msgSub = "KPI Rejected Notification";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_KPI_REJECTED.vm", map);
		}else if(vObject.getProcessStatus() == 3){
			msgSub = "KPI Process Notification";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_PROCESS_NOT_STARTED.vm", map);						
		}else if(vObject.getProcessStatus() == 4){//In Progress Reminder
			msgSub = "KPI Process Notification";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_PROCESS_INPROGRESS.vm", map);						
		}else if(vObject.getProcessStatus() == 5){ // Process Complete
			msgSub = "KPI Process Notification";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_PROCESS_COMPLETE.vm", map);
		}else if(vObject.getProcessStatus() == 7){// 7 Review Pending
			msgSub = "Self Appraisal Pending";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_PROCESS_REVIEW_PENDING.vm", map);						
		}else if(vObject.getProcessStatus() == 8){ // 8 Appraise Reject
			msgSub = "Appraisee Rejected Notification";
			map.put("emailScheduler", vObject);
			msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_APPRAISEE_REJECTED.vm", map);
		}
		message.setSubject(msgSub);	 
        messagePart.setContent(msgBody,"text/html");
      
        Multipart messageMultiPart = new MimeMultipart();
        messageMultiPart.addBodyPart( messagePart );
        message.setContent( messageMultiPart);
        Transport.send(message);
	}
}
