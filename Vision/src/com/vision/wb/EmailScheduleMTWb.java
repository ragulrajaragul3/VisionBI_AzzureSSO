package com.vision.wb;


import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.activation.DataHandler;
import javax.activation.DataSource;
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
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamSource;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.ui.velocity.VelocityEngineUtils;

import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ScheduleReportVb;

public class EmailScheduleMTWb extends EmailScheduleWb{
	public static Logger logger = Logger.getLogger(EmailScheduleMTWb.class);
	public ExceptionCode doSendEmail(ScheduleReportVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			exceptionCode = executeProcedure(vObject, vObject.getVisionId());
			if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
				Session session = Session.getDefaultInstance(getJavaMailSender().getJavaMailProperties(),  new Authenticator() {
			        @Override
	                protected PasswordAuthentication getPasswordAuthentication() {
	                  if( getJavaMailSender().getUsername() == null | getJavaMailSender().getPassword() == null ) 
	                     return null;
	                  return new PasswordAuthentication( getJavaMailSender().getUsername() , getJavaMailSender().getPassword() );
	                }
				});
				prepareMail(session, vObject, exceptionCode);
				exceptionCode = CommonUtils.getResultObject("EmailSchedule", Constants.SUCCESSFUL_OPERATION, "E-Mail", "");
			}
		}catch (MailAuthenticationException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("EmailSchedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject("EmailSchedule", Constants.ERRONEOUS_OPERATION, "E-Mail", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return exceptionCode;
	}
	private void prepareMail(Session session, final ScheduleReportVb vObject, ExceptionCode exceptionCode) 
	throws MailAuthenticationException, MessagingException, IOException{
	    MimeMessage message = new MimeMessage(session);
	    MimeBodyPart messagePart = new MimeBodyPart();
	    ReportsWriterVb vObj = null; 
		String fileName = "";
		String contentType = "";
		String extension = "";
		String msgBody = "";
		Map<String , Object> map = new HashMap<String, Object>();
    	vObj = (ReportsWriterVb) exceptionCode.getOtherInfo();
    	message.setSentDate(new Date());
    	message.setSubject(vObj.getReportTitle());	    	
        if(ValidationUtil.isValid(vObject.getEmailTo())){
			String[] ids = vObject.getEmailTo().split(";");
			for(String id:ids){
				message.addRecipient(Message.RecipientType.TO,new InternetAddress(id));
			}
			
		}
		if(ValidationUtil.isValid(vObject.getEmailCc())){
			String[] ids = vObject.getEmailCc().split(";");
			for(String id:ids){
				message.addRecipient(Message.RecipientType.CC,new InternetAddress(id));
			}
		}
		map.put("emailScheduler", vObject);
		msgBody = VelocityEngineUtils.mergeTemplateIntoString(getVelocityEngine(), "com/vision/wb/SR_EMAIL_REPORT_SCHEDULE.vm", map);			
        messagePart.setContent(msgBody,"text/html");
        message.setContent(msgBody,"text/html");
      
        Multipart messageMultiPart = new MimeMultipart();
        messageMultiPart.addBodyPart( messagePart );
        message.setContent( messageMultiPart);
        if("P".equalsIgnoreCase(vObject.getFormatType())){
			extension = ".pdf";
			contentType = "application/pdf";
		}else if("E".equalsIgnoreCase(vObject.getFormatType())){
			extension = ".xlsx";
			contentType = "application/excel";
		}else{
			extension = ".csv";
			contentType = "application/text";
		}        
        String filePath = System.getProperty("java.io.tmpdir");
		if(!ValidationUtil.isValid(filePath)){
			filePath = System.getenv("TMP");
		}
		if(ValidationUtil.isValid(filePath)){
			filePath = filePath + "\\";
		}
		fileName = filePath + ValidationUtil.encode(vObj.getReportTitle())+"_"+vObject.getUserId()+extension;
        
		System.out.print("fileName : "+fileName);

        FileSystemResource fips =  new FileSystemResource(fileName);
        DataSource ds= getDataSource(vObj.getReportTitle()+"_"+vObject.getUserId()+extension, fips, contentType);
        MimeBodyPart mp = new MimeBodyPart();
        mp.setDisposition(MimeBodyPart.ATTACHMENT);
        mp.setFileName(vObj.getReportTitle()+extension);
        mp.setDataHandler(new DataHandler(ds));
        messageMultiPart.addBodyPart(mp);
        Transport.send(message);
	}
	private DataSource getDataSource(final String attachmentFilename, final InputStreamSource inputStreamSource, final String contentType){
		javax.activation.DataSource fds = new javax.activation.DataSource() {
        	public InputStream getInputStream() throws IOException {
        		return inputStreamSource.getInputStream();
        	}
        	public OutputStream getOutputStream() {
        		throw new UnsupportedOperationException("Read-only javax.activation.DataSource");
        	}
        	public String getContentType() {
        		return contentType;
        	}
        	public String getName() {
        		return attachmentFilename;
        	}
        };
		return fds;
	}
	
}
