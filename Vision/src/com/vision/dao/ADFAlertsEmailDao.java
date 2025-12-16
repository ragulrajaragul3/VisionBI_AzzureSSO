package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ADFAlertsEmailVb;
import com.vision.vb.CommonVb;

public class ADFAlertsEmailDao extends AbstractDao<ADFAlertsEmailVb>{
	Connection connection = null;
	private static String nodeName = System.getenv("VISION_NODE_NAME");
	private static String serverNode = System.getProperty("jboss.server.name");
	public List<ADFAlertsEmailVb> getDistinctOfAlerts(){
		if(!ValidationUtil.isValid(nodeName)){
			nodeName = "N4";
		}
		if(!ValidationUtil.isValid(serverNode)){
			serverNode = "server-one";
		}
/*		String queryOld = "SELECT DISTINCT T1.COUNTRY, "+
				" T1.LE_BOOK, "+
				" To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, T1.MESSAGE_TEXT, "+
				" T1.ALERT_SEQUENCE_ID ,"
				+ "T3.LEB_DESCRIPTION "+
				" FROM ADF_ALERT_EMAIL T1,  LE_BOOK T3 "+ 
				" WHERE T1.EMAIL_ALERT_STATUS in (0, 2) AND T1.NODE_REQUEST = '"+nodeName+"' AND T1.SERVER_NODE = '"+serverNode+"' "+
				" AND T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND T1.ALERT_SEQUENCE_ID  = ? "
				" AND T1.COUNTRY = T3.COUNTRY AND T1.LE_BOOK = T3.LE_BOOK "+
				" ORDER BY to_date(BUSINESS_DATE, 'DD-MON-RRRR'), COUNTRY, LE_BOOK, ALERT_SEQUENCE_ID ";*/
		
		String query = "SELECT DISTINCT T1.COUNTRY, T1.LE_BOOK, To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, T1.MESSAGE_TEXT, "+
                 " T1.ALERT_SEQUENCE_ID, T3.LEB_DESCRIPTION, T2.FREQUENCY_PROCESS, T2.ACQUISITION_PROCESS_TYPE "+
                 " FROM ADF_ALERT_EMAIL T1, ADF_PROCESS_CONTROL T2, LE_BOOK T3 "+
                 " WHERE T1.Country = T2.Country And T1.LE_Book = T2.Le_Book "+
                 " And T1.Business_Date = T2.Business_Date And T1.Template_Name = T2.Template_Name "+
                 " And T1.COUNTRY = T3.COUNTRY AND T1.LE_BOOK = T3.LE_BOOK "+
                 " And T1.EMAIL_ALERT_STATUS in (0, 2) AND T1.NODE_REQUEST = '"+nodeName+"' AND T1.SERVER_NODE = '"+serverNode+"' AND T2.ACQUISITION_PROCESS_TYPE IN ('ADF','XLS') "+
                 " ORDER BY to_date(BUSINESS_DATE, 'DD-MON-RRRR'), COUNTRY, LE_BOOK, ALERT_SEQUENCE_ID ";
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					if(rs.getString("ALERT_SEQUENCE_ID") != null)
						adfAlertsEmailVb.setAlertSequenceId(rs.getString("ALERT_SEQUENCE_ID"));
					if(rs.getString("LEB_DESCRIPTION") != null)
						adfAlertsEmailVb.setLeBookDescription(rs.getString("LEB_DESCRIPTION"));
					if(rs.getString("MESSAGE_TEXT") != null)
						adfAlertsEmailVb.setMessageText(rs.getString("MESSAGE_TEXT"));
					if(rs.getString("FREQUENCY_PROCESS") != null)
						adfAlertsEmailVb.setFrequencyProcess(rs.getString("FREQUENCY_PROCESS"));
					if(rs.getString("ACQUISITION_PROCESS_TYPE") != null)
						adfAlertsEmailVb.setProcessType(rs.getString("ACQUISITION_PROCESS_TYPE"));
					return adfAlertsEmailVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public List<ADFAlertsEmailVb> getDistinctOfSMSAlerts(){
		String query = "SELECT DISTINCT T1.COUNTRY, "+
				" T1.LE_BOOK, T1.MESSAGE_TEXT, "+
				" To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, "+
				" T1.ALERT_SEQUENCE_ID "+
				" FROM ADF_ALERT_SMS T1 "+ 
				" WHERE T1.SMS_ALERT_STATUS in (0, 2) AND T1.NODE_REQUEST = '"+nodeName+"' AND T1.SERVER_NODE = '"+serverNode+"'  "+
/*				" AND T1.COUNTRY = 'RW' AND T1.LE_BOOK = '040' AND T1.BUSINESS_DATE = TO_DATE('30-SEP-2016', 'DD-MON-RRRR') AND T1.ALERT_SEQUENCE_ID  = '200000' "+*/
				" ORDER BY to_date(BUSINESS_DATE, 'DD-MON-RRRR'), COUNTRY, LE_BOOK, ALERT_SEQUENCE_ID ";
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					if(rs.getString("ALERT_SEQUENCE_ID") != null)
						adfAlertsEmailVb.setSmsSequenceId(rs.getString("ALERT_SEQUENCE_ID"));
					if(rs.getString("MESSAGE_TEXT") != null)
						adfAlertsEmailVb.setMessageText(rs.getString("MESSAGE_TEXT"));
					return adfAlertsEmailVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public List<ADFAlertsEmailVb> getAdfAlertsEmailData(ADFAlertsEmailVb vObject){
/*		String queryOld = "SELECT T1.COUNTRY, T1.LE_BOOK, T3.LEB_DESCRIPTION, To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, T1.TEMPLATE_NAME||' - '||(Select GENERAL_DESCRIPTION from TEMPLATE_NAMEs where TEMPLATE_NAMES.TEMPLATE_NAME = T2.TEMPLATE_NAME ) as TEMPLATE_NAME, T1.ALERT_SEQUENCE_ID, "+
                 " To_Char(T1.DATETIME_STAMP, 'DD-MON-RRRR HH24:MI:SS') DATETIME_STAMP, T1.EMAIL_ID_LIST, T1.MESSAGE_TEXT EMAIL_MESAGE, "+
                 " (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB T5 where ALPHA_TAB = 1084 AND T5.ALPHA_SUB_TAB=T2.ACQUISITION_STATUS) as ACQUISITION_STATUS,RECORDS_FETCHED_COUNT "+
                 " FROM ADF_ALERT_EMAIL T1, ADF_PROCESS_CONTROL T2, LE_BOOK T3 "+
                 " WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND T1.ALERT_SEQUENCE_ID  = ? "+
                 " AND T1.COUNTRY = T2.COUNTRY AND T1.LE_BOOK = T2.LE_BOOK AND T1.BUSINESS_DATE = T2.BUSINESS_DATE AND T1.TEMPLATE_NAME = T2.TEMPLATE_NAME "+
                 " AND T1.LE_BOOK = T3.LE_BOOK "+
                 " ORDER BY to_date(BUSINESS_DATE, 'DD-MON-RRRR'), COUNTRY, LE_BOOK, ALERT_SEQUENCE_ID ";
		*/
		String query = "SELECT T1.COUNTRY, T1.LE_BOOK, T3.LEB_DESCRIPTION, To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, T1.TEMPLATE_NAME AS ACT_TEMPLATE_NAME , T1.TEMPLATE_NAME||' - '||(Select GENERAL_DESCRIPTION from TEMPLATE_NAMEs where TEMPLATE_NAMES.TEMPLATE_NAME = T2.TEMPLATE_NAME ) as TEMPLATE_NAME, T1.ALERT_SEQUENCE_ID, "+
				" To_Char(T1.DATETIME_STAMP, 'DD-MON-RRRR HH24:MI:SS') DATETIME_STAMP, T1.EMAIL_ID_LIST, T1.MESSAGE_TEXT EMAIL_MESAGE, "+
				" (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB T5 where ALPHA_TAB = 1084 AND T5.ALPHA_SUB_TAB=T2.ACQUISITION_STATUS) as ACQUISITION_STATUS,RECORDS_FETCHED_COUNT "+
				" FROM ADF_ALERT_EMAIL T1, ADF_PROCESS_CONTROL T2, LE_BOOK T3 "+
				" WHERE T1.Country = T2.Country And T1.LE_Book = T2.Le_Book And T1.Business_Date = T2.Business_Date "+
				" And T1.Template_Name = T2.Template_Name And T1.COUNTRY = T3.COUNTRY AND T1.LE_BOOK = T3.LE_BOOK "+
				" AND T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND T1.ALERT_SEQUENCE_ID  = ? "+
//				" AND T2.ACQUISITION_PROCESS_TYPE = ? AND T2.FREQUENCY_PROCESS = ? "+
				" ORDER BY T2.ADF_NUMBER,T2.SUB_ADF_NUMBER,T2.PROCESS_SEQUENCE ";
		Object objParams[] = new Object[4];
		objParams[0] = vObject.getCountry();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getBusinessDate();
		objParams[3] = vObject.getAlertSequenceId();
		/*objParams[4] = vObject.getProcessType();
		objParams[5] = vObject.getFrequencyProcess();*/
		try
		{
			RowMapper mapper1 = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					
					if(rs.getString("LEB_DESCRIPTION") != null)
						adfAlertsEmailVb.setLeBookDescription(rs.getString("LEB_DESCRIPTION"));					
					
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					
					if(rs.getString("TEMPLATE_NAME") != null)
						adfAlertsEmailVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
					
					if(rs.getString("ACT_TEMPLATE_NAME") != null)
						adfAlertsEmailVb.setActualTemplateName(rs.getString("ACT_TEMPLATE_NAME"));
					
					if(rs.getString("ALERT_SEQUENCE_ID") != null)
						adfAlertsEmailVb.setAlertSequenceId(rs.getString("ALERT_SEQUENCE_ID"));
					
					if(rs.getString("DATETIME_STAMP") != null)
						adfAlertsEmailVb.setDatetimeStamp(rs.getString("DATETIME_STAMP"));
					
					if(rs.getString("EMAIL_ID_LIST") != null) 
						adfAlertsEmailVb.setEmailIdList(rs.getString("EMAIL_ID_LIST"));
					
					if(rs.getString("EMAIL_MESAGE") != null)
						adfAlertsEmailVb.setMessageText(rs.getString("EMAIL_MESAGE"));
					
					if(rs.getString("ACQUISITION_STATUS") != null)
						adfAlertsEmailVb.setAcquisitionStatus(rs.getString("ACQUISITION_STATUS"));
					
					if(rs.getString("RECORDS_FETCHED_COUNT") != null)
						adfAlertsEmailVb.setMaxRecords(rs.getInt("RECORDS_FETCHED_COUNT"));
					
					return adfAlertsEmailVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper1, objParams);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public List<ADFAlertsEmailVb> getAdfAlertsSMSData(ADFAlertsEmailVb vObject){
		String query = "SELECT T1.COUNTRY, T1.LE_BOOK, To_Char(T1.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, T1.TEMPLATE_NAME, T1.ALERT_SEQUENCE_ID, "+
				" To_Char(T1.DATETIME_STAMP, 'DD-MON-RRRR HH24:MI:SS') DATETIME_STAMP, T1.MOBILE_NO, T1.MESSAGE_TEXT SMS_MESAGE, T2.ACQUISITION_STATUS "+
				" FROM ADF_ALERT_SMS T1, ADF_PROCESS_CONTROL T2 "+ 
				" WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND T1.ALERT_SEQUENCE_ID  = ? "+
				" AND T1.COUNTRY = T2.COUNTRY AND T1.LE_BOOK = T2.LE_BOOK AND T1.BUSINESS_DATE = T2.BUSINESS_DATE AND T1.TEMPLATE_NAME = T2.TEMPLATE_NAME " +
				" ORDER BY to_date(BUSINESS_DATE, 'DD-MON-RRRR'), COUNTRY, LE_BOOK, ALERT_SEQUENCE_ID ";
		Object objParams[] = new Object[4];
		objParams[0] = vObject.getCountry();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getBusinessDate();
		objParams[3] = vObject.getSmsSequenceId();
		try
		{
			RowMapper mapper1 = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					
					if(rs.getString("TEMPLATE_NAME") != null)
						adfAlertsEmailVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
					
					if(rs.getString("ALERT_SEQUENCE_ID") != null)
						adfAlertsEmailVb.setSmsSequenceId(rs.getString("ALERT_SEQUENCE_ID"));
					
					if(rs.getString("DATETIME_STAMP") != null)
						adfAlertsEmailVb.setDatetimeStamp(rs.getString("DATETIME_STAMP"));
					
					if(rs.getString("ACQUISITION_STATUS") != null)
						adfAlertsEmailVb.setAcquisitionStatus(rs.getString("ACQUISITION_STATUS"));					
					
					if(rs.getString("MOBILE_NO") != null)
						adfAlertsEmailVb.setMobileNo(rs.getString("MOBILE_NO"));
					
					if(rs.getString("SMS_MESAGE") != null)
						adfAlertsEmailVb.setSmsMessage(rs.getString("SMS_MESAGE"));
					return adfAlertsEmailVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper1, objParams);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public int doUpdateEmailStatus(ADFAlertsEmailVb vObject){
		String query = "Update ADF_ALERT_EMAIL set EMAIL_ALERT_STATUS = ? Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND ALERT_SEQUENCE_ID = ? ";
		Object[] args = {vObject.getEmailAlertStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getAlertSequenceId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doUpdateSMSStatus(ADFAlertsEmailVb vObject){
		String query = "Update ADF_ALERT_SMS set SMS_ALERT_STATUS = ? Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') ";
		Object[] args = {vObject.getSmsAlertStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate()};
		return getJdbcTemplate().update(query,args);
	}	
	public int getMaxSequence(ADFAlertsEmailVb vObject, String alertStatus){
		final int intKeyFieldsCount = 3;
		int count = 0;
		int sequence = 99999;
		if("FAILED".equalsIgnoreCase(alertStatus)){
			sequence = 199999;
		}else if("ALERT1".equalsIgnoreCase(alertStatus)){
			sequence = 299999;
		}else if("ALERT2".equalsIgnoreCase(alertStatus)){
			sequence = 399999;
		}else if("ALERT3".equalsIgnoreCase(alertStatus)){
			sequence = 499999;
		}
		String strQuery = new String("SELECT NVL(MAX(ALERT_SEQUENCE_ID), "+sequence+")  ALERT_SEQUENCE_ID FROM ADF_ALERT_EMAIL WHERE COUNTRY = ? AND LE_BOOK = ? "
				+ "AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getBusinessDate();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public List<ADFAlertsEmailVb> getDistinctOfEmailAlerts(String strQueryAppr){
		List<ADFAlertsEmailVb> collTemp = null;
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					if(rs.getString("FREQUENCY_PROCESS") != null)
						adfAlertsEmailVb.setFrequencyProcess(rs.getString("FREQUENCY_PROCESS"));
					if(rs.getString("ACQUISITION_PROCESS_TYPE") != null)
						adfAlertsEmailVb.setProcessType(rs.getString("ACQUISITION_PROCESS_TYPE"));
					return adfAlertsEmailVb;
				}
			};
			return  getJdbcTemplate().query(strQueryAppr, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<ADFAlertsEmailVb> getTemplateNamesForEmailAlerts(ADFAlertsEmailVb vObj, String strQueryAppr){
		List<ADFAlertsEmailVb> collTemp = null;
		Object objParams[] = new Object[5];
		objParams[0] = new String(vObj.getCountry());
		objParams[1] = new String(vObj.getLeBook());
		objParams[2] = new String(vObj.getBusinessDate());
		objParams[3] = new String(vObj.getFrequencyProcess());
		objParams[4] = new String(vObj.getProcessType());
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					if(rs.getString("EMAIL_IDS") != null)
						adfAlertsEmailVb.setEmailIdList(rs.getString("EMAIL_IDS"));
					if(rs.getString("TEMPLATE_NAME") != null)
						adfAlertsEmailVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
					if(rs.getString("NODE_REQUEST") != null)
						adfAlertsEmailVb.setNodeRequest(rs.getString("NODE_REQUEST"));
					return adfAlertsEmailVb;
				}
			};
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,mapper);
			return  collTemp;
			
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getTemplateNamesForEmailAlerts Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<ADFAlertsEmailVb> getTemplateNamesForEmailSMSAlerts(ADFAlertsEmailVb vObj, String strQueryAppr){
		List<ADFAlertsEmailVb> collTemp = null;
		Object objParams[] = new Object[5];
		objParams[0] = new String(vObj.getCountry());
		objParams[1] = new String(vObj.getLeBook());
		objParams[2] = new String(vObj.getBusinessDate());
		objParams[3] = new String(vObj.getFrequencyProcess());
		objParams[4] = new String(vObj.getProcessType());
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ADFAlertsEmailVb adfAlertsEmailVb = new ADFAlertsEmailVb();
					if(rs.getString("COUNTRY") != null)
						adfAlertsEmailVb.setCountry(rs.getString("COUNTRY"));
					if(rs.getString("LE_BOOK") != null)
						adfAlertsEmailVb.setLeBook(rs.getString("LE_BOOK"));
					if(rs.getString("BUSINESS_DATE") != null)
						adfAlertsEmailVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
					if(rs.getString("EMAIL_IDS") != null)
						adfAlertsEmailVb.setEmailIdList(rs.getString("EMAIL_IDS"));
					if(rs.getString("TEMPLATE_NAME") != null)
						adfAlertsEmailVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
					if(rs.getString("MOBILE_NO") != null)
						adfAlertsEmailVb.setMobileNo(rs.getString("MOBILE_NO"));
					if(rs.getString("NODE_REQUEST") != null)
						adfAlertsEmailVb.setNodeRequest(rs.getString("NODE_REQUEST"));
					return adfAlertsEmailVb;
				}
			};
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,mapper);
			return  collTemp;
			
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getTemplateNamesForEmailSMSAlerts Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	public int doInsertEmailAlerts(ADFAlertsEmailVb vObject, String serverNode){
		String query = "Insert Into ADF_ALERT_EMAIL (COUNTRY, LE_BOOK, BUSINESS_DATE, TEMPLATE_NAME, ALERT_SEQUENCE_ID, "+
				" DATETIME_STAMP, EMAIL_ID_LIST, MESSAGE_TEXT, EMAIL_ALERT_STATUS_NT, EMAIL_ALERT_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, NODE_REQUEST, SERVER_NODE)"+
				" Values (?, ?, To_Date(?, 'DD-MON-RRRR'), ?, ?, Sysdate, ?, ?, ?, ?, Sysdate, Sysdate, ?, '"+serverNode+"' ) "; 
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getTemplateName(), vObject.getAlertSequenceId()
				, vObject.getEmailIdList(), vObject.getMessageText(), vObject.getEmailAlertStatusNt(), vObject.getEmailAlertStatus(), vObject.getNodeRequest()};
		return getJdbcTemplate().update(query,args);
	}
	public int doUpdateEmailFlag(ADFAlertsEmailVb vObject, String flagColumnName, String flagValue){
		String query = "Update ADF_ALERT_EMAIL set "+flagColumnName+" = ? Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') ";
		Object[] args = {flagValue, vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate()};
		return getJdbcTemplate().update(query,args);
	}
	
	public int getCount(String sqlDuery){
		int count = 0;
		try
		{
			count = getJdbcTemplate().queryForInt(sqlDuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int doInsetSMSAlerts(ADFAlertsEmailVb vObject, String serverNode){
		String query = "Insert Into ADF_ALERT_SMS (COUNTRY, LE_BOOK, BUSINESS_DATE, TEMPLATE_NAME, ALERT_SEQUENCE_ID, "+
				" DATETIME_STAMP, MOBILE_NO, MESSAGE_TEXT, SMS_ALERT_STATUS_NT, SMS_ALERT_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, NODE_REQUEST, SERVER_NODE)"+
				" Values (?, ?, To_Date(?, 'DD-MON-RRRR'), ?, ?, Sysdate, ?, ?, ?, ?, Sysdate, Sysdate, ? ,'"+serverNode+"' ) ";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getTemplateName(), vObject.getSmsSequenceId()
				, vObject.getMobileNo(), vObject.getMessageText(), vObject.getSmsAlertStatusNt(), vObject.getSmsAlertStatus(), vObject.getNodeRequest()};
		return getJdbcTemplate().update(query,args);
	}	
	public void doEmailSetup(String nodeName, String serverNode){
		String whereCondition = "";
		boolean isEndTime = false;
		boolean isAlert3Time = false;
		boolean isAlert2Time = false;
		List<ADFAlertsEmailVb> emailList  = null;
		String query = "";
		
		String filterWhere = " AND ADF_PROCESS_CONTROL.COUNTRY = ? AND ADF_PROCESS_CONTROL.LE_BOOK = ? "
				+ " AND ADF_PROCESS_CONTROL.BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND ADF_PROCESS_CONTROL.FREQUENCY_PROCESS = ? "
				+ " AND ADF_PROCESS_CONTROL.ACQUISITION_PROCESS_TYPE = ? ";
/*		whereCondition = " WHERE END_TIME< SYSDATE AND ADF_SUCCESSFUL_EMAIL_FLAG = 'N' "
				+ "AND EXISTS(SELECT 'X' FROM ADF_SCHEDULES X2 WHERE X2.ADF_SCHEDULE_STATUS IN ('C','E') And X2.ADF_NUMBER = ADF_PROCESS_CONTROL.ADF_NUMBER) ";*/
		whereCondition = getWhereConditionFromDynaichVariable("ALERT_SUCCESS_CONDITION");
		try {
			if(serverNode.equalsIgnoreCase("server-one")){
				TimeUnit.SECONDS.sleep(ValidationUtil.getRandomNumber(0,5));
			}else if(serverNode.equalsIgnoreCase("server-two")){
				TimeUnit.SECONDS.sleep(ValidationUtil.getRandomNumber(5,10));
			}else if(serverNode.equalsIgnoreCase("server-three")){
				TimeUnit.SECONDS.sleep(ValidationUtil.getRandomNumber(15,20));
			}else{
				TimeUnit.SECONDS.sleep(ValidationUtil.getRandomNumber(25,30));
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		if(ValidationUtil.isValid(whereCondition)){
			whereCondition = whereCondition.replaceAll("#NODE_NAME#", nodeName);
			/*query = " SELECT DISTINCT  COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE"
					+ " FROM ADF_PROCESS_CONTROL ";*/
			query = " SELECT DISTINCT  ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
					+ "To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, "
					+ "ADF_PROCESS_CONTROL.FREQUENCY_PROCESS, ADF_PROCESS_CONTROL.ACQUISITION_PROCESS_TYPE";
			emailList = getDistinctOfEmailAlerts(query+" "+whereCondition);
			if(emailList != null && !emailList.isEmpty()){
				isEndTime = true;
				isAlert3Time = true;
				isAlert2Time = true;
				for(ADFAlertsEmailVb vObj : emailList){/*TBD TO DO ADF_SCHEDULES = 'I' */
					int maxAletSeq = getMaxSequence(vObj, "SUCCESS");
					/*String strAllTemplates = " SELECT COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, TEMPLATE_NAME, ADF_SUCCESSFUL_EMAIL_IDS AS EMAIL_IDS "
							+ ", NVL(NODE_OVERRIDE,NODE_REQUEST) NODE_REQUEST FROM ADF_PROCESS_CONTROL ";*/
					String strAllTemplates = " SELECT ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, "
							+" ADF_PROCESS_CONTROL.TEMPLATE_NAME, ADF_PROCESS_CONTROL.ADF_SUCCESSFUL_EMAIL_IDS AS EMAIL_IDS, "
							+" NVL(ADF_PROCESS_CONTROL.NODE_OVERRIDE,ADF_PROCESS_CONTROL.NODE_REQUEST) NODE_REQUEST ";
					List<ADFAlertsEmailVb> listOfTemplates = getTemplateNamesForEmailAlerts(vObj, strAllTemplates+" "+whereCondition+filterWhere);
					if(listOfTemplates != null && listOfTemplates.size() > 0){
						for(ADFAlertsEmailVb tempAlertVb : listOfTemplates){
							tempAlertVb.setAlertSequenceId(maxAletSeq+1+"");
							tempAlertVb.setEmailAlertStatusNt(1010);
							tempAlertVb.setRecordIndicatorNt(7);
							tempAlertVb.setRecordIndicator(0);
							tempAlertVb.setEmailAlertStatus(0);
							tempAlertVb.setMessageText("Success");
							doInsertEmailAlerts(tempAlertVb, serverNode);
						}
					}
				}
				doUpdateADFProcessContolEmailFlag("END_DATE", "SUCCESS", whereCondition);
			}
		}
		// Start -  Failed E-Mail Operation
		whereCondition = "";
		whereCondition = getWhereConditionFromDynaichVariable("ALERT_FAILED_CONDITION");
		if(ValidationUtil.isValid(whereCondition)){
			whereCondition = whereCondition.replaceAll("#NODE_NAME#", nodeName);
//			query = " SELECT DISTINCT  COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE FROM ADF_PROCESS_CONTROL ";
			query = " SELECT DISTINCT  ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, "
					+ "ADF_PROCESS_CONTROL.FREQUENCY_PROCESS, ADF_PROCESS_CONTROL.ACQUISITION_PROCESS_TYPE ";
			emailList = getDistinctOfEmailAlerts(query+" "+whereCondition);
			if(emailList != null && !emailList.isEmpty()){
				isEndTime = true;
				isAlert3Time = true;
				isAlert2Time = true;
				for(ADFAlertsEmailVb vObj : emailList){/*TBD TO DO ADF_SCHEDULES = 'I' */
					int maxAletSeq = getMaxSequence(vObj, "SUCCESS");
					/*String strAllTemplates = " SELECT COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, TEMPLATE_NAME, "
							+ " ADF_FAILED_EMAIL_IDS AS EMAIL_IDS, NVL(NODE_OVERRIDE,NODE_REQUEST) NODE_REQUEST FROM ADF_PROCESS_CONTROL ";*/
					String strAllTemplates = " SELECT ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
							+ "To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, ADF_PROCESS_CONTROL.TEMPLATE_NAME, "
							+ " ADF_PROCESS_CONTROL.ADF_FAILED_EMAIL_IDS AS EMAIL_IDS, "
							+ "NVL(ADF_PROCESS_CONTROL.NODE_OVERRIDE,ADF_PROCESS_CONTROL.NODE_REQUEST) NODE_REQUEST ";
					List<ADFAlertsEmailVb> listOfTemplates = getTemplateNamesForEmailAlerts(vObj, strAllTemplates+" "+whereCondition+filterWhere);
					if(listOfTemplates != null && listOfTemplates.size() > 0){
						for(ADFAlertsEmailVb tempAlertVb : listOfTemplates){
							tempAlertVb.setAlertSequenceId(maxAletSeq+1+"");
							tempAlertVb.setEmailAlertStatusNt(1010);
							tempAlertVb.setRecordIndicatorNt(7);
							tempAlertVb.setRecordIndicator(0);
							tempAlertVb.setEmailAlertStatus(0);
							tempAlertVb.setMessageText("Failed");
							doInsertEmailAlerts(tempAlertVb, serverNode);
						}
					}
				}
				doUpdateADFProcessContolEmailFlag("END_DATE", "FAILED", whereCondition);
			}
		}
		// End -  Failed E-Mail Operation
		if(!isEndTime){
			whereCondition = "";
			whereCondition = getWhereConditionFromDynaichVariable("ALERT3_CONDITION");
			// whereCondition = " WHERE ALERT3_TIMESLOT < SYSDATE AND ACQUISITION_STATUS LIKE '%ERR' AND  ALERT3_SEND_FLAG = 'N' ";
			if(ValidationUtil.isValid(whereCondition)){
				whereCondition = whereCondition.replaceAll("#NODE_NAME#", nodeName);
//				query = "SELECT DISTINCT  COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE FROM ADF_PROCESS_CONTROL ";
				query = "SELECT DISTINCT  ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
						+ "To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, ADF_PROCESS_CONTROL.FREQUENCY_PROCESS, "
						+ "ADF_PROCESS_CONTROL.ACQUISITION_PROCESS_TYPE ";
				emailList = getDistinctOfEmailAlerts(query+" "+whereCondition);
				if(emailList != null && !emailList.isEmpty()){
					isAlert3Time = true;
					isAlert2Time = true;
					for(ADFAlertsEmailVb vObj : emailList){
						int maxAletSeq = getMaxSequence(vObj, "ALERT3");
						/*String strAllTemplates = "SELECT COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, TEMPLATE_NAME, "
								+ " ALERT3_EMAIL_IDS AS EMAIL_IDS, ALERT3_MOBILE_NO MOBILE_NO FROM ADF_PROCESS_CONTROL ";*/
						String strAllTemplates = "SELECT ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK,"
								+ " To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, ADF_PROCESS_CONTROL.TEMPLATE_NAME, "
								+ " ADF_PROCESS_CONTROL.ALERT3_EMAIL_IDS AS EMAIL_IDS, ADF_PROCESS_CONTROL.ALERT3_MOBILE_NO MOBILE_NO, "
								+ "NVL(ADF_PROCESS_CONTROL.NODE_OVERRIDE,ADF_PROCESS_CONTROL.NODE_REQUEST) NODE_REQUEST ";
						List<ADFAlertsEmailVb> listOfTemplates = getTemplateNamesForEmailSMSAlerts(vObj, strAllTemplates+" "+whereCondition+filterWhere);
						if(listOfTemplates != null && listOfTemplates.size() > 0){
							for(ADFAlertsEmailVb tempAlertVb : listOfTemplates){
								tempAlertVb.setAlertSequenceId(maxAletSeq+1+"");
								tempAlertVb.setEmailAlertStatusNt(1010);
								tempAlertVb.setRecordIndicatorNt(7);
								tempAlertVb.setRecordIndicator(0);
								tempAlertVb.setEmailAlertStatus(0);
								tempAlertVb.setMessageText("Alert 3");
								doInsertEmailAlerts(tempAlertVb, serverNode);
								
								tempAlertVb.setSmsSequenceId(tempAlertVb.getAlertSequenceId());
								tempAlertVb.setMessageText("SMS 3");
								tempAlertVb.setSmsAlertStatusNt(1010);
								tempAlertVb.setSmsAlertStatus(0);
								doInsetSMSAlerts(tempAlertVb, serverNode);
							}
						}
					}
					doUpdateADFProcessContolEmailFlag("ALERT3_DATE", "FAILED", whereCondition);	
				}
			}
		}
		if(!isAlert3Time){
			whereCondition = "";
			whereCondition = getWhereConditionFromDynaichVariable("ALERT2_CONDITION");
			// whereCondition = " WHERE ALERT2_TIMESLOT < SYSDATE AND ACQUISITION_STATUS LIKE '%ERR' AND  ALERT2_SEND_FLAG = 'N' ";
			if(ValidationUtil.isValid(whereCondition)){
				whereCondition = whereCondition.replaceAll("#NODE_NAME#", nodeName);
//					query = " SELECT DISTINCT  COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE FROM ADF_PROCESS_CONTROL ";
				query = " SELECT DISTINCT  ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
						+ "To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, ADF_PROCESS_CONTROL.FREQUENCY_PROCESS, "
						+ "ADF_PROCESS_CONTROL.ACQUISITION_PROCESS_TYPE ";
				emailList = getDistinctOfEmailAlerts(query+" "+whereCondition);
				if(emailList != null && !emailList.isEmpty()){
					isAlert2Time = true;
					for(ADFAlertsEmailVb vObj : emailList){
						int maxAletSeq = getMaxSequence(vObj, "ALERT2");
						/*String strAllTemplates = "SELECT COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, TEMPLATE_NAME, "
								+ " ALERT2_EMAIL_IDS AS EMAIL_IDS, ALERT2_MOBILE_NO MOBILE_NO FROM ADF_PROCESS_CONTROL ";*/
						String strAllTemplates = "SELECT ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
							+ "To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, ADF_PROCESS_CONTROL.TEMPLATE_NAME, "
							+ "ADF_PROCESS_CONTROL.ALERT2_EMAIL_IDS AS EMAIL_IDS, ADF_PROCESS_CONTROL.ALERT2_MOBILE_NO MOBILE_NO, "
							+ "NVL(ADF_PROCESS_CONTROL.NODE_OVERRIDE,ADF_PROCESS_CONTROL.NODE_REQUEST) NODE_REQUEST ";
						List<ADFAlertsEmailVb> listOfTemplates = getTemplateNamesForEmailSMSAlerts(vObj, strAllTemplates+" "+whereCondition+filterWhere);
						if(listOfTemplates != null && listOfTemplates.size() > 0){
							for(ADFAlertsEmailVb tempAlertVb : listOfTemplates){
								tempAlertVb.setAlertSequenceId(maxAletSeq+1+"");
								tempAlertVb.setEmailAlertStatusNt(1010);
								tempAlertVb.setRecordIndicatorNt(7);
								tempAlertVb.setRecordIndicator(0);
								tempAlertVb.setEmailAlertStatus(0);
								tempAlertVb.setMessageText("Alert 2");
								doInsertEmailAlerts(tempAlertVb, serverNode);
								
								tempAlertVb.setSmsSequenceId(tempAlertVb.getAlertSequenceId());
								tempAlertVb.setMessageText("SMS 2");
								tempAlertVb.setSmsAlertStatusNt(1010);
								tempAlertVb.setSmsAlertStatus(0);
								doInsetSMSAlerts(tempAlertVb, serverNode);
							}
						}
					}
				}
				doUpdateADFProcessContolEmailFlag("ALERT2_DATE", "FAILED", whereCondition);
			}	
		}
		if(!isAlert2Time){
			whereCondition = "";
			whereCondition = getWhereConditionFromDynaichVariable("ALERT1_CONDITION");
			// whereCondition = " WHERE ALERT1_TIMESLOT < SYSDATE AND ACQUISITION_STATUS LIKE '%ERR' AND  ALERT1_SEND_FLAG = 'N' ";
			if(ValidationUtil.isValid(whereCondition)){
				whereCondition = whereCondition.replaceAll("#NODE_NAME#", nodeName);
//					query = " SELECT DISTINCT  COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, FREQUENCY_PROCESS, ACQUISITION_PROCESS_TYPE FROM ADF_PROCESS_CONTROL ";
				query = " SELECT DISTINCT  ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
						+ "To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, "
						+ "ADF_PROCESS_CONTROL.FREQUENCY_PROCESS, ADF_PROCESS_CONTROL.ACQUISITION_PROCESS_TYPE ";
				emailList = getDistinctOfEmailAlerts(query+" "+whereCondition);
				if(emailList != null && !emailList.isEmpty()){
					for(ADFAlertsEmailVb vObj : emailList){
						int maxAletSeq = getMaxSequence(vObj, "ALERT1");
						/*String strAllTemplates = "SELECT COUNTRY, LE_BOOK, To_Char(BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, TEMPLATE_NAME, "
								+ " ALERT1_EMAIL_IDS AS EMAIL_IDS, ALERT1_MOBILE_NO MOBILE_NO FROM ADF_PROCESS_CONTROL ";*/
						String strAllTemplates = "SELECT ADF_PROCESS_CONTROL.COUNTRY, ADF_PROCESS_CONTROL.LE_BOOK, "
								+ " To_Char(ADF_PROCESS_CONTROL.BUSINESS_DATE, 'DD-MON-RRRR') BUSINESS_DATE, ADF_PROCESS_CONTROL.TEMPLATE_NAME, "
								+ " ADF_PROCESS_CONTROL.ALERT1_EMAIL_IDS AS EMAIL_IDS, ADF_PROCESS_CONTROL.ALERT1_MOBILE_NO MOBILE_NO, "
								+ " NVL(ADF_PROCESS_CONTROL.NODE_OVERRIDE,ADF_PROCESS_CONTROL.NODE_REQUEST) NODE_REQUEST ";
						List<ADFAlertsEmailVb> listOfTemplates = getTemplateNamesForEmailSMSAlerts(vObj, strAllTemplates+" "+whereCondition+filterWhere);
						if(listOfTemplates != null && listOfTemplates.size() > 0){
							for(ADFAlertsEmailVb tempAlertVb : listOfTemplates){
								tempAlertVb.setAlertSequenceId(maxAletSeq+1+"");
								tempAlertVb.setEmailAlertStatusNt(1010);
								tempAlertVb.setRecordIndicatorNt(7);
								tempAlertVb.setRecordIndicator(0);
								tempAlertVb.setEmailAlertStatus(0);
								tempAlertVb.setMessageText("Alert 1");
								doInsertEmailAlerts(tempAlertVb, serverNode);
								
								tempAlertVb.setSmsSequenceId(tempAlertVb.getAlertSequenceId());
								tempAlertVb.setMessageText("SMS 1");
								tempAlertVb.setSmsAlertStatusNt(1010);
								tempAlertVb.setSmsAlertStatus(0);
								doInsetSMSAlerts(tempAlertVb, serverNode);
							}
						}
					}
				}
				doUpdateADFProcessContolEmailFlag("ALERT1_DATE", "FAILED", whereCondition);
			}	
		}
	}
	public int doUpdateADFProcessContolEmailFlag(String emailDateFlag, String operation, String whereCondition){
		String query = "";
		StringBuilder valToUpdate = new StringBuilder("II");
		String emailAlertService = findVisionVariableValue("SPAWN_ADF_ALERT_EMAIL");
		if(!ValidationUtil.isValid(emailAlertService)){
			emailAlertService = "Y";
		}
		if("N".equalsIgnoreCase(emailAlertService)){
			valToUpdate.setCharAt(0, 'Y');
		}
		String smsAlertService = findVisionVariableValue("SPAWN_ADF_ALERT_SMS");
		if(!ValidationUtil.isValid(smsAlertService)){
			emailAlertService = "Y";
		}
		if("N".equalsIgnoreCase(smsAlertService)){
			valToUpdate.setCharAt(1, 'Y');
		}
		if("END_DATE".equalsIgnoreCase(emailDateFlag)){
			if("SUCCESS".equals(operation)){
				query = "update ADF_PROCESS_CONTROL T1 set T1.ALERT1_SEND_FLAG = 'YY', T1.ALERT2_SEND_FLAG = 'YY', T1.ALERT3_SEND_FLAG = 'YY', T1.ADF_SUCCESSFUL_EMAIL_FLAG = '"+valToUpdate+"' "
						+" where  exists ( select 1 "+whereCondition+" And T1.Country = ADF_PROCESS_CONTROL.Country And T1.LE_BOOK = ADF_PROCESS_CONTROL.LE_BOOK "
						+" And T1.Business_Date = ADF_PROCESS_CONTROL.Business_Date And T1.Template_name = ADF_PROCESS_CONTROL.Template_Name)";
			}else{
				query = "update ADF_PROCESS_CONTROL T1 set T1.ALERT1_SEND_FLAG = 'YY', T1.ALERT2_SEND_FLAG = 'YY', T1.ALERT3_SEND_FLAG = 'YY', T1.ADF_FAILED_EMAIL_FLAG = '"+valToUpdate+"' "
						+" where  exists ( select 1 "+whereCondition+" And T1.Country = ADF_PROCESS_CONTROL.Country And T1.LE_BOOK = ADF_PROCESS_CONTROL.LE_BOOK "
						+" And T1.Business_Date = ADF_PROCESS_CONTROL.Business_Date And T1.Template_name = ADF_PROCESS_CONTROL.Template_Name)";
			}
		}else if("ALERT3_DATE".equalsIgnoreCase(emailDateFlag)){
			query = "update ADF_PROCESS_CONTROL T1 set T1.ALERT1_SEND_FLAG = 'YY', T1.ALERT2_SEND_FLAG = 'YY', T1.ALERT3_SEND_FLAG = '"+valToUpdate+"' "
					+" where  exists ( select 1 "+whereCondition+" And T1.Country = ADF_PROCESS_CONTROL.Country And T1.LE_BOOK = ADF_PROCESS_CONTROL.LE_BOOK "
					+" And T1.Business_Date = ADF_PROCESS_CONTROL.Business_Date And T1.Template_name = ADF_PROCESS_CONTROL.Template_Name)";
		}else if("ALERT2_DATE".equalsIgnoreCase(emailDateFlag)){
			query = "update ADF_PROCESS_CONTROL T1 set T1.ALERT1_SEND_FLAG = 'YY', T1.ALERT2_SEND_FLAG = '"+valToUpdate+"' "
					+" where  exists ( select 1 "+whereCondition+" And T1.Country = ADF_PROCESS_CONTROL.Country And T1.LE_BOOK = ADF_PROCESS_CONTROL.LE_BOOK "
					+" And T1.Business_Date = ADF_PROCESS_CONTROL.Business_Date And T1.Template_name = ADF_PROCESS_CONTROL.Template_Name)";
		}else if("ALERT1_DATE".equalsIgnoreCase(emailDateFlag)){
			query = "update ADF_PROCESS_CONTROL T1 set T1.ALERT1_SEND_FLAG = '"+valToUpdate+"' "
					+" where  exists ( select 1 "+whereCondition+" And T1.Country = ADF_PROCESS_CONTROL.Country And T1.LE_BOOK = ADF_PROCESS_CONTROL.LE_BOOK "
					+" And T1.Business_Date = ADF_PROCESS_CONTROL.Business_Date And T1.Template_name = ADF_PROCESS_CONTROL.Template_Name)";
		}
		return getJdbcTemplate().update(query);
	}
	public int getCheckSMSStats(String smsStatusCheckUserName, String smsStatusCheckPassword, String jdbcUrl, ExceptionCode exeCode){
		try{
			Class.forName("oracle.jdbc.driver.OracleDriver");
			connection = DriverManager.getConnection("" +jdbcUrl+ "","" +smsStatusCheckUserName+ "","" +smsStatusCheckPassword+ "");
			connection.setAutoCommit(false);
			
			int retVal = checkStatus(exeCode);
			if(retVal != Constants.SUCCESSFUL_OPERATION){
				return Constants.ERRONEOUS_OPERATION;
			}
			return Constants.SUCCESSFUL_OPERATION;
		}
		catch(SQLException e){
			e.printStackTrace();
			logger.error("SMS - Error connecting to the database !!!!!!-"+ e.getMessage());
			return Constants.ERRONEOUS_OPERATION;
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			logger.error("SMS - Error connecting to the database !!!!!!-"+ e.getMessage());
			return Constants.ERRONEOUS_OPERATION;
		}
	}
	public int checkStatus(ExceptionCode exeCode){
		ADFAlertsEmailVb vObj = (ADFAlertsEmailVb)exeCode.getOtherInfo();
		ArrayList<String> arrayList =  (ArrayList<String>)exeCode.getResponse();
		String smsId = vObj.getCountry()+vObj.getLeBook()+vObj.getAlertSequenceId();
		String dbSMSStatus = "Success";
		try{
			for(int idx = 0 ; idx < arrayList.size(); idx++){
				String query = "select system.fc_sent('"+smsId+idx+"') STATUS from dual";
				PreparedStatement preStatement = connection.prepareStatement(query);
				
				ResultSet result = preStatement.executeQuery();
				if(result.next()){
					dbSMSStatus = result.getString("STATUS");
				}
				if(!"SENT".equalsIgnoreCase(dbSMSStatus)){
					// NEED TO DO SOMETHING IF SMS NOT SENT
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			logger.info("Error While Executing the query : "+e.getMessage());
			return Constants.ERRONEOUS_OPERATION;
		}
		return Constants.SUCCESSFUL_OPERATION;
	}
	public String findVisionVariableValue(String pVariableName) throws DataAccessException {
		if(!ValidationUtil.isValid(pVariableName)){
			return null;
		}
		String sql = "select VALUE FROM VISION_VARIABLES where UPPER(VARIABLE) = UPPER(?)";
		Object[] lParams = new Object[1];
		lParams[0] = pVariableName;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("VALUE"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(sql, lParams, mapper);
		if(commonVbs != null && !commonVbs.isEmpty()){
			return commonVbs.get(0).getMakerName();
		}
		return null;
	}
	public String getWhereConditionFromDynaichVariable(String variableName) throws DataAccessException {
		if(!ValidationUtil.isValid(variableName)){
			return null;
		}
		String sql = "SELECT VARIABLE_SCRIPT FROM VISION_DYNAMIC_HASH_VAR WHERE VARIABLE_NAME = '"+variableName+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CommonVb commonVb = new CommonVb();
				commonVb.setMakerName(rs.getString("VARIABLE_SCRIPT"));
				return commonVb;
			}
		};
		List<CommonVb> commonVbs = getJdbcTemplate().query(sql, mapper);
		if(commonVbs != null && !commonVbs.isEmpty()){
			return commonVbs.get(0).getMakerName();
		}
		return null;
	}
	public synchronized int doUpdateEmailFlagInProcessCtrl(ADFAlertsEmailVb vObject, String flagColumnName, int index, String msgTxt){
		int retvalu = 0;
//		logger.info("if:"+msgTxt);
//		logger.info("if:"+flagColumnName);
//		logger.info("*****if***OUTSIDE:"+vObject.getCountry()+":"+vObject.getLeBook()+":"+vObject.getBusinessDate()+":"+vObject.getActualTemplateName()+":");
		if(msgTxt.equalsIgnoreCase("Success")||msgTxt.equalsIgnoreCase("Failed")){
			logger.info("*****if:"+vObject.getCountry()+":"+vObject.getLeBook()+":"+vObject.getBusinessDate()+":"+vObject.getActualTemplateName()+":");
			String query = "Update ADF_PROCESS_CONTROL set "+flagColumnName+" = 'YY' Where COUNTRY = ? AND LE_BOOK = ? "
					+ "AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ?";
			Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getActualTemplateName()};
//			logger.info("*****query:"+query);
			retvalu = getJdbcTemplate().update(query,args);
		}else{
			Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getBusinessDate(), vObject.getActualTemplateName()};
			String query = "select  "+flagColumnName+" FROM ADF_PROCESS_CONTROL Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ?";
			String valToUpdate = getJdbcTemplate().queryForObject(query, args, String.class);
			StringBuilder midString = new StringBuilder(valToUpdate);
			midString.setCharAt(index, 'Y');
			query = "Update ADF_PROCESS_CONTROL set "+flagColumnName+" = '"+midString+"' Where COUNTRY = ? AND LE_BOOK = ? AND BUSINESS_DATE = TO_DATE(?, 'DD-MON-RRRR') AND TEMPLATE_NAME = ?";
			retvalu = getJdbcTemplate().update(query,args);			
		}
		return retvalu;
	}
	public void callProcToInsertAlerts(String node, String serverName){
		CallableStatement cs =  null;
		String status = "";
		String errorMessage = "";
		try{
			connection = getConnection();
			cs = connection.prepareCall("{call PR_ADFALERT_SCHEDULING (?, ?, ?, ?)}");
			cs.setString(1, node);
			cs.setString(2, serverName);
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Status
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			status = cs.getString(3);
            errorMessage = cs.getString(4);
		    rs.close();
		    if("-1".equalsIgnoreCase(status)){
		    	strErrorDesc = errorMessage;
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}
}
