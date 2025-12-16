/**
 * 
 */
package com.vision.util;

import java.awt.Color;
import java.io.StringWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.log4j.Logger;
import org.w3c.dom.Document;

import com.itextpdf.text.BaseColor;
import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.vb.ADFProcessControlVb;


/**
 * @author kiran-kumar.karra
 *
 */
public class CommonUtils {

	public static Logger logger = Logger.getLogger(CommonUtils.class);

	private static String strErrMsgs[] = new String[50];
	private static String strSeverityFlags[] = new String[50];
	
	static {
		strErrMsgs[0]  = new String("System error.  Contact System Admin");
		strErrMsgs[1]  = new String("Successful !!");
		strErrMsgs[2]  = new String("Invalid Status flag in database table");
		strErrMsgs[3]  = new String("Duplicate key insertion attempted");
		strErrMsgs[4]  = new String("Record pending for deletion. Can't update now");
		strErrMsgs[5]  = new String("Attempt to modify a non-existent record");
		strErrMsgs[6]  = new String("Attempt to delete a non-existent record");
		strErrMsgs[7]  = new String("Attempt to delete record waiting for approval");
		strErrMsgs[8]  = new String("No such pending record exists !!");
		strErrMsgs[9]  = new String("Record is already pending for add approve.  Can't add again.");
		strErrMsgs[10] = new String("Record already present in approved but in Inactive/Delete  state");
		strErrMsgs[11] = new String("Cannot delete an inactive/delete record");
		strErrMsgs[12] = new String("No valid records to approve");
		strErrMsgs[13] = new String("No valid records to reject");
		strErrMsgs[14] = new String("Maker cannot approve pending records");
		strErrMsgs[15] = new String("Maker cannot reject pending records");
		strErrMsgs[16] = new String("Record might be Approved / Deleted");
		strErrMsgs[17] = new String("Cannot delete an unauthorised records");
		strErrMsgs[18] = new String("Cannot modify an record to delete state");
		strErrMsgs[19] = new String("FX Rate is not Maintained for the Month/Year");
		strErrMsgs[21] = new String("Cannot delete while balances are maintained");
		strErrMsgs[22] = new String("Cannot authorise without balance records");
		strErrMsgs[23] = new String("No Operation Performed");
		strErrMsgs[24] = new String("Maker cannot approve pending child records");
		strErrMsgs[25] = new String("Validation Finished - No Errors ");
//		strErrMsgs[26] = new String("Validation Finished - Errors Found ");
		strErrMsgs[26] = new String("Errors Found ");		
		strErrMsgs[27] = new String("Trying to Modify an Approved Record which has been Modified by another User");
		strErrMsgs[28] = new String("Cannot Authorise. Balance Amounts Exceed Tolerance Amount");
		strErrMsgs[29] = new String("Cannot Authorise. Balance exceeds Tolerance(0)");
		strErrMsgs[30] = new String("Warning : Audit Trail Operation is not completed");
		strErrMsgs[31] = new String("Cannot Authorise. EOP Balance Amounts Exceed Tolerance Amount");
		strErrMsgs[32] = new String("Cannot Authorise. Average Balance Amounts Exceed Tolerance Amount");
		strErrMsgs[33] = new String("Cannot Authorise. P&L Balance Amounts Exceed Tolerance Amount");
		strErrMsgs[34] = new String("Cannot Authorise. Pool Balance Amounts Exceed Tolerance Amount");
		strErrMsgs[35] = new String("Allocations Data for Current Year cannot be deleted");
		strErrMsgs[37] = new String("No data found in Build Controls data table ");
		strErrMsgs[38] = new String("Cannot Add, Modify or Delete the record. Build Module is Running");
		strErrMsgs[39] = new String("Cannot Approve the record. Build Module is Running");
		strErrMsgs[40] = new String(".txt file is not found");
		strErrMsgs[41] = new String("Sorry - No Records Found!");
		strErrMsgs[42] = new String("No such Unauthorized record exists !!");
		strErrMsgs[43] = new String("Attempt to delete record waiting for authorize");
		strErrMsgs[44] = new String("Posted record can not be deleted");  
		strErrMsgs[45] = new String("No data found in Approved table"); 
		strErrMsgs[46] = new String("Record does not exist or might be deleted");
		strErrMsgs[47] = new String("Unable to read/write file from/to the server.\n OR \nRemote service un-available.");
		strErrMsgs[48] = new String("Invalid Error Code or Error Code not mapped in the system.");
		strErrMsgs[49] = new String("Year is not maintain in Period controls table.");
		
		strSeverityFlags[0]  = new String("F");
		strSeverityFlags[1]  = new String("");
		strSeverityFlags[2]  = new String("E");
		strSeverityFlags[3]  = new String("E");
		strSeverityFlags[4]  = new String("E");
		strSeverityFlags[5]  = new String("E");
		strSeverityFlags[6]  = new String("E");
		strSeverityFlags[7]  = new String("E");
		strSeverityFlags[8]  = new String("E");
		strSeverityFlags[9]  = new String("E");
		strSeverityFlags[10] = new String("E");
		strSeverityFlags[11] = new String("E");
		strSeverityFlags[12] = new String("E");
		strSeverityFlags[13] = new String("E");
		strSeverityFlags[14] = new String("E");
		strSeverityFlags[15] = new String("E");
		strSeverityFlags[16] = new String("F");
	    strSeverityFlags[17] = new String("F");
	    strSeverityFlags[18] = new String("F");
	    strSeverityFlags[19] = new String("E");
	    strSeverityFlags[20] = new String("E");
	    strSeverityFlags[21] = new String("E");
	    strSeverityFlags[22] = new String("E");
	    strSeverityFlags[23] = new String("E");
	    strSeverityFlags[24] = new String("E");
	    strSeverityFlags[25] = new String("");
	    strSeverityFlags[26] = new String("");
	    strSeverityFlags[27] = new String("F");
	    strSeverityFlags[28] = new String("F");
	    strSeverityFlags[29] = new String("F");
	    strSeverityFlags[30] = new String("W");
	    strSeverityFlags[31] = new String("F");
	    strSeverityFlags[32] = new String("F");
	    strSeverityFlags[33] = new String("F");
	    strSeverityFlags[34] = new String("F");
	    strSeverityFlags[35] = new String("F");
	    strSeverityFlags[36] = new String("W");
	    strSeverityFlags[38] = new String("E");
	    strSeverityFlags[39] = new String("E");
	    strSeverityFlags[40] = new String("E");
	    strSeverityFlags[41] = new String("W");
	    strSeverityFlags[42] = new String("E");
	    strSeverityFlags[43] = new String("E");
	    strSeverityFlags[44] = new String("E");
	    strSeverityFlags[45] = new String("F");
	    strSeverityFlags[46] = new String("F");
	    strSeverityFlags[48] = new String("F");
	    strSeverityFlags[49] = new String("F");
	}
	// Function used by the getQueryResults function of the Query Object class for each service
	//public static void addToQuery(String strFld, StringBuffer strBuf, String strType, String strStrBufType)
	public static void addToQuery(String strFld, StringBuffer strBuf){
		if (strBuf.toString().endsWith(") ") == true || 
				strBuf.toString().endsWith("?") == true || 
				strBuf.toString().endsWith("IS NULL") == true  ||
				strBuf.toString().endsWith("1=1") == true)
			strBuf.append(" AND " + strFld);
		else
			strBuf.append(" Where " + strFld);
	}
	public static String getFixedLength(String strValue, String strFillValue, int intLength){
		try{
			if (strValue == null)
				strValue = "";

			while (strValue.length() < intLength){
				if (strFillValue.equals("0"))
					strValue = strFillValue + strValue;
				else
					strValue += strFillValue;
			}
			return strValue;
		}
		catch(Exception e){
			return "";
		}
	}
	/**
	 * Converts the Screen Format Date to DB Format 
	 * @param String (Screen Format Date)
	 * @return
	 */
	public static String getTableFormatDate(String strDate)
	{
		if (strDate == null)
			strDate = "";
		else
			strDate = strDate.trim();

	  	if (strDate.length() > 8 && strDate.indexOf("/") !=  -1)
	  	{
	   		String strRetDt =  strDate.substring(3, 5) + "/" +  strDate.substring(0 , 2) + "/" + strDate.substring(6);
	   		return strRetDt;
	  	}
	  	else
	   		return strDate;

	}
	/**
	 * 
	 * @return String (Unique Reference number for the Audit Entry)
	 */
	public static String getReferenceNo()
	{

		try
		{
			String strDay   = "";
			String strMonth = "";
			String strYear  = "";
			String strHour  = "";
			String strMin   = "";
			String strSec   = "";
			String strMSec  = "";
			String strAMPM  = "";

			Calendar c = Calendar.getInstance();
			strMonth = c.get(Calendar.MONTH) + 1 + "";
			strDay   = c.get(Calendar.DATE) + "";
			strYear  = c.get(Calendar.YEAR) + "";
			strAMPM  = c.get(Calendar.AM_PM) + "";
			strMin  = c.get(Calendar.MINUTE) + "";
			strSec  = c.get(Calendar.SECOND) + "";
			strMSec  = c.get(Calendar.MILLISECOND) + "";

			if (strAMPM.equals("1"))
				strHour  = (c.get(Calendar.HOUR) + 12 )+ "";
			else
				strHour  = c.get(Calendar.HOUR) + "";

			if (strHour.length() == 1)
				strHour = "0" + strHour;

			if (strMin.length() == 1)
				strMin = "0" + strMin;

			if (strSec.length() == 1)
				strSec = "0" + strSec;

			if (strMSec.length() == 1)
				strMSec = "00" + strMSec;
			else if (strMSec.length() == 2)
				strMSec = "0" + strMSec;

			if (strMonth.length() == 1)
				strMonth = "0" + strMonth;

			if (strDay.length() == 1)
				strDay = "0" + strDay;

			return strYear + strMonth + strDay + strHour + strMin + strSec  + strMSec;
		}
		catch(Exception e)
		{
			return "";
		}
	}
	
	// Function used by all business objects to generate the result object for an operation
	public static ExceptionCode getResultObject(String strServiceName, int intErrorId, String strOperation, String strErrMsg)
	{
		String strTemp = new String("");
		ResourceBundle rsb = getResourceManger();
		ExceptionCode rObj = new ExceptionCode();
		if (!ValidationUtil.isValid(strOperation)){
			strTemp = strServiceName + " - " + strErrMsgs[intErrorId] ;
			rObj.setErrorSevr(strSeverityFlags[intErrorId]);
		}
		else
		{
			strTemp = strServiceName + " - " + getErrorMsg(strOperation+" ",rsb) + " - ";
			if (intErrorId == Constants.SUCCESSFUL_OPERATION){
				strTemp = strTemp + getErrorMsg("Successful ",rsb);
				rObj.setErrorSevr("");
			}else if (intErrorId == Constants.VALIDATION_ERRORS_FOUND){
				strTemp = strTemp + getErrorMsg("Successful",rsb)+" - " + strErrMsgs[intErrorId] ;
				rObj.setErrorSevr("");
			}else if (intErrorId == Constants.VALIDATION_NO_ERRORS){
				strTemp = strTemp + getErrorMsg("Successful",rsb)+" - " + strErrMsgs[intErrorId] ;
				rObj.setErrorSevr("");
			}else if (intErrorId == Constants.AUDIT_TRAIL_ERROR){
				strTemp = strTemp + getErrorMsg("Successful",rsb)+" - " + strErrMsgs[intErrorId] ;
				rObj.setErrorSevr("");
			}else if(intErrorId == Constants.NO_RECORDS_FOUND){
				strTemp = getErrorMsg(strErrMsgs[intErrorId],rsb);
				rObj.setErrorSevr("");
			}else if (intErrorId == Constants.WE_HAVE_WARNING_DESCRIPTION){
				if (strErrMsg == null)
					strTemp = strTemp + getErrorMsg("Successful",rsb);
				else
					strTemp = strTemp + getErrorMsg("Successful",rsb)+" - " + strErrMsg ;

				rObj.setErrorSevr("");
			}else{
				strTemp = strTemp + getErrorMsg("Failed",rsb)+" - ";
				if (intErrorId != Constants.WE_HAVE_ERROR_DESCRIPTION)
				{
					if (strErrMsg != null && strErrMsg.length() > 0)
					{
						strTemp = strTemp + getErrorMsg(strErrMsgs[intErrorId],rsb) + " - " + strErrMsg ;
					
					}
					else
					{
						strTemp = strTemp + getErrorMsg(strErrMsgs[intErrorId],rsb);
					}
					rObj.setErrorSevr(strSeverityFlags[intErrorId]);
				}
				else
				{
//					strTemp = strTemp + strErrMsg + " - " + strServiceId;
					if(strErrMsg != null && strErrMsg.startsWith(strTemp)){
						strTemp = strErrMsg ;
					}else{
						strTemp = strTemp + strErrMsg ;
					}
					rObj.setErrorSevr("W");
				}
			}

		}
		// Set the error code and display message
		rObj.setErrorCode(intErrorId);
		rObj.setErrorMsg(strTemp);
		return rObj;
	}
	public static String Round(String returnValue, int roundToPlaces) {
		if(returnValue == null || returnValue.isEmpty()){returnValue="0";}
		StringBuffer format = new StringBuffer("##,##0.0");
		if(roundToPlaces >1){
			for(int i=1;i<roundToPlaces;i++){
				format.append("0");
			}
		}	
		DecimalFormat decimalFormat = new DecimalFormat(format.toString());
		return decimalFormat.format(Double.valueOf(returnValue));
	}
	public static ResourceBundle getResourceManger(){
		ResourceBundle  rsb;
		if(SessionContextHolder.getContext()!=null){
			String language = SessionContextHolder.getContext().getLocale();
			if(language == null || language=="" )language = "en_US";
			String country = language.substring(0, language.indexOf('_'));
			String lang =  language.substring(language.indexOf('_')+1,language.length());
			rsb = ResourceBundle.getBundle("locale/message", new Locale(country,lang));
		}else{
			String language = "en_US";
			rsb = ResourceBundle.getBundle("message", new Locale(language.substring(0, language.indexOf('_')),language.substring(language.indexOf('_')+1,language.length())));			
		}
		return rsb;
	}	
	public static String getErrorMsg(String msg, ResourceBundle rsb){
		String errorMsg = "";
		if(msg.indexOf(" ")>1){
			String fristStr = msg.substring(0,msg.indexOf(" ")).toLowerCase();
			fristStr = fristStr.replaceAll(",", "");
			String remaingStr = msg.substring(msg.indexOf(" "),msg.length());
			remaingStr= remaingStr.replace(" ", "");
			remaingStr= remaingStr.replace("-", "");
			remaingStr= remaingStr.replace("_", "");
			remaingStr= remaingStr.replace("/", "");
			remaingStr= remaingStr.replace("!", "");
			remaingStr= remaingStr.replace(":", "");
			remaingStr= remaingStr.replace("\n", "");
			remaingStr= remaingStr.replace(".", "");
			remaingStr= remaingStr.replace("(0)", "");
			remaingStr= remaingStr.replace(",", "");
			remaingStr= remaingStr.replace("'", "");
			String name =  fristStr + remaingStr;
			errorMsg = rsb.getString(name); 
		}else{
			errorMsg = msg;
		}
		return errorMsg;
	}
	public static String getDBErrorMsg(String msg, ResourceBundle rsb){
		String errorMsg = "";
		if(msg.indexOf(" ")>1){
			String fristStr = msg.substring(0,msg.indexOf(" ")).toLowerCase();
			fristStr = fristStr.replaceAll(",", "");
			String remaingStr = msg.substring(msg.indexOf(" "),msg.length());
			remaingStr= remaingStr.replace(" ", "");
			remaingStr= remaingStr.replace("-", "");
			remaingStr= remaingStr.replace("_", "");
			remaingStr= remaingStr.replace("/", "");
			remaingStr= remaingStr.replace("!", "");
			remaingStr= remaingStr.replace(":", "");
			remaingStr= remaingStr.replace("\n", "");
			remaingStr= remaingStr.replace(".", "");
			remaingStr= remaingStr.replace("(0)", "");
			remaingStr= remaingStr.replace(",", "");
			String name =  fristStr.toLowerCase() + remaingStr.toLowerCase();
			errorMsg = rsb.getString(name); 
		}else{
			errorMsg = msg;
		}
		return errorMsg;
	}	
	public static void addToQuerySpecialCase(String strFld, StringBuffer strBuf){
		if (strBuf.toString().endsWith(") ") == true || strBuf.toString().endsWith("?") == true || strBuf.toString().endsWith("IS NULL") == true 
				|| strBuf.toString().endsWith("LE_BOOK") == true || strBuf.toString().endsWith("PRODUCT") == true){
			strBuf.append(" AND " + strFld);
		}else{
			strBuf.append(" Where " + strFld);
		}
	}
	public static String replaceNewLineChar(String str) {
	    try {
	        if (!str.isEmpty()) {
	            return str.replaceAll("\r", "")
	                    .replaceAll("\n", "")
	                    .replaceAll("\t", "")
	                    .replaceAll("$@!", "")
	                    .replaceAll("null", "")
	                    .replaceAll("NULL", "")
	                    .replaceAll(System.lineSeparator(), "");
	        }
	        return str;
	    } catch (Exception e) {
	        // Log this exception
	        return str;
	    }
	}
	public static String replaceMacroValuesInFilePattern(ADFProcessControlVb vObject, String procedureValue){
		if(procedureValue.contains("#COUNTRY#")){
//			if(ValidationUtil.isValid(vObject.getLeBook()))
				procedureValue = procedureValue.replaceAll("#COUNTRY#", vObject.getCountry());
		}
/*		if(procedureValue.contains("#ORACLE_SCHEMA#")){
				procedureValue = procedureValue.replaceAll("#ORACLE_SCHEMA#", vObject.getDbSchema());
		}
		if(procedureValue.indexOf("#DB_LINK#") > 0){
				procedureValue = procedureValue.replaceAll("#DB_LINK#",vObject.getDbLinnk());
		}
		if(procedureValue.contains("#SCHEMA#")){
				procedureValue = procedureValue.replaceAll("#SCHEMA#", vObject.getDbSchema());
		}*/
		if(procedureValue.indexOf("#LE_BOOK#") > 0){
//			if(ValidationUtil.isValid(vObject.getLeBook()))
				procedureValue = procedureValue.replaceAll("#LE_BOOK#",vObject.getLeBook());
		}
		if(procedureValue.indexOf("#VERSION_NO#") > 0){
			int version = ((vObject.getVersionNo() - 1) == -1 ? 0 : vObject.getVersionNo() - 1);
			procedureValue = procedureValue.replaceAll("#VERSION_NO#",""+version);
		}
		if(procedureValue.indexOf("#AD_FILE_PATH#") > 0){
//			if(ValidationUtil.isValid(vObject.getAdfAdFilePath()))
				procedureValue = procedureValue.replaceAll("#AD_FILE_PATH#", vObject.getAdfAdFilePath());
		}		
		if(procedureValue.indexOf("#BUSINESS_DATE#") > 0){
//			if(ValidationUtil.isValid(vObject.getBusinessDate()))
				procedureValue = procedureValue.replaceAll("#BUSINESS_DATE#",vObject.getBusinessDate());
		}
		if(procedureValue.indexOf("#PROCESS_FREQ#") > 0){
//			if(ValidationUtil.isValid(vObject.getFrequencyProcess()))
				procedureValue = procedureValue.replaceAll("#PROCESS_FREQ#",vObject.getFrequencyProcess());
		}
		if(procedureValue.indexOf("#TEMPLATE_NAME#") > 0){
//			if(ValidationUtil.isValid(vObject.getTemplateName()))
				procedureValue = procedureValue.replaceAll("#TEMPLATE_NAME#",vObject.getTemplateName());	
		}
		if(procedureValue.indexOf("#DEBUG_MODE#") > 0){
//			if(ValidationUtil.isValid(vObject.getDebugMode()))
				procedureValue = procedureValue.replaceAll("#DEBUG_MODE#",vObject.getDebugMode());	
		}
		if(procedureValue.indexOf("#LOG_PATH#") > 0){
//			if(ValidationUtil.isValid(vObject.getLogPath()))
				procedureValue = procedureValue.replaceAll("#LOG_PATH#",vObject.getLogPath());	
		}
		if(procedureValue.indexOf("#COUNTRY#") > 0){
//			if(ValidationUtil.isValid(vObject.getCountry()))
				procedureValue = procedureValue.replaceAll("#COUNTRY#",vObject.getCountry());	
		}
		if(procedureValue.indexOf("#LE_BOOK#") > 0){
//			if(ValidationUtil.isValid(vObject.getLeBook()))
				procedureValue = procedureValue.replaceAll("#LE_BOOK#",vObject.getLeBook());
		}
		if(procedureValue.indexOf("#FEED_DATE#") > 0){
//			if(ValidationUtil.isValid(vObject.getFeedDate()))
				procedureValue = procedureValue.replaceAll("#FEED_DATE#",vObject.getFeedDate());	
		}
		if(procedureValue.indexOf("#BUSINESS_DATE#") > 0){
//			if(ValidationUtil.isValid(vObject.getBusinessDate()))
				procedureValue = procedureValue.replaceAll("#BUSINESS_DATE#",vObject.getBusinessDate());	
		}
		if(procedureValue.indexOf("#TABLE_NAME#") > 0){
//			if(ValidationUtil.isValid(vObject.getFeedStgName()))
				procedureValue = procedureValue.replaceAll("#TABLE_NAME#",vObject.getFeedStgName());	
		}
		if(procedureValue.indexOf("#FILE_PATH#") > 0){
//			if(ValidationUtil.isValid(vObject.getFtpFileExistingDir()))
				procedureValue = procedureValue.replaceAll("#FILE_PATH#",vObject.getFtpFileExistingDir());
		}
		if(procedureValue.indexOf("#FILE_NAME#") > 0){
//			if(ValidationUtil.isValid(vObject.getFilePattern()))
				procedureValue = procedureValue.replaceAll("#FILE_NAME#",vObject.getFilePattern());
		}
		if(procedureValue.indexOf("#FEED_CATEGORY#") > 0 ){
//			if(ValidationUtil.isValid(vObject.getFeedCategory()))
				procedureValue = procedureValue.replaceAll("#FEED_CATEGORY#",vObject.getFeedCategory());
		}
		if(procedureValue.indexOf("#PROGRAM#") > 0 ){
//			if(ValidationUtil.isValid(vObject.getProgram()))
				procedureValue = procedureValue.replaceAll("#PROGRAM#",vObject.getProgram());
		}
		if(procedureValue.indexOf("#DEFAULT_ACQ_PROCESS_TYPE#") > 0 ){
//			if(ValidationUtil.isValid(vObject.getDefaultAcqProcessType()))
				procedureValue = procedureValue.replaceAll("#DEFAULT_ACQ_PROCESS_TYPE#",vObject.getDefaultAcqProcessType());
		}
		if(procedureValue.indexOf("#ALERT1_EMAIL_IDS#") > 0){
			procedureValue = procedureValue.replaceAll("#ALERT1_EMAIL_IDS#",""+vObject.getAlert1EmailIds()+"");	
		}
		if(procedureValue.indexOf("#ALERT2_EMAIL_IDS#") > 0){
			procedureValue = procedureValue.replaceAll("#ALERT2_EMAIL_IDS#",""+vObject.getAlert2EmailIds()+"");	
		}
		if(procedureValue.indexOf("#ALERT3_EMAIL_IDS#") > 0){
			procedureValue = procedureValue.replaceAll("#ALERT3_EMAIL_IDS#",""+vObject.getAlert3EmailIds()+"");	
		}		
		return procedureValue;
	}
	public static String replaceMacroValues(ADFProcessControlVb vObject, String procedureValue){
		if(procedureValue.indexOf("#COUNTRY#") > 0){
//			if(ValidationUtil.isValid(vObject.getCountry()))
				procedureValue = procedureValue.replaceAll("#COUNTRY#",""+vObject.getCountry()+"");
		}
/*		if(procedureValue.contains("#ORACLE_SCHEMA#")){
				procedureValue = procedureValue.replaceAll("#ORACLE_SCHEMA#", vObject.getDbSchema());
		}*/
		if(procedureValue.indexOf("#VIEW_NAME#") > 0){
			procedureValue = procedureValue.replaceAll("#VIEW_NAME#", "BNR_"+vObject.getTemplateName());
		}	
		if(procedureValue.indexOf("#SUFFIX#") > 0){
			procedureValue = procedureValue.replaceAll("#SUFFIX#", vObject.getPostFix());
		}
		if(procedureValue.indexOf("#PREFIX#") > 0){
			procedureValue = procedureValue.replaceAll("#PREFIX#", vObject.getPreFix());
	}
		if(procedureValue.indexOf("#LE_BOOK#") > 0){
//			if(ValidationUtil.isValid(vObject.getLeBook()))
				procedureValue = procedureValue.replaceAll("#LE_BOOK#",""+vObject.getLeBook()+"");
		}
		if(procedureValue.indexOf("#BUSINESS_DATE#") > 0){
//			if(ValidationUtil.isValid(vObject.getBusinessDate()))
				procedureValue = procedureValue.replaceAll("#BUSINESS_DATE#",""+vObject.getBusinessDate()+"");
		}
		if(procedureValue.indexOf("#YEAR_MONTH#") > 0){
//			if(ValidationUtil.isValid(vObject.getBusinessDate()))
				procedureValue = procedureValue.replaceAll("#YEAR_MONTH#",""+vObject.getYearMonth()+"");
		}
		if(procedureValue.indexOf("#FEED_DATE#") > 0){
//			if(ValidationUtil.isValid(vObject.getFeedDate()))
				procedureValue = procedureValue.replaceAll("#FEED_DATE#",""+vObject.getFeedDate()+"");
		}
		if(procedureValue.indexOf("#FEED_CATEGORY#") > 0 ){
//			if(ValidationUtil.isValid(vObject.getFeedCategory()))
				procedureValue = procedureValue.replaceAll("#FEED_CATEGORY#",""+vObject.getFeedCategory()+"");
		}
		if(procedureValue.indexOf("#PROGRAM#") > 0 ){
//			if(ValidationUtil.isValid(vObject.getProgram()))
				procedureValue = procedureValue.replaceAll("#PROGRAM#",""+vObject.getProgram()+"");
		}
		if(procedureValue.indexOf("#DEFAULT_ACQ_PROCESS_TYPE#") > 0 ){
//			if(ValidationUtil.isValid(vObject.getDefaultAcqProcessType()))
				procedureValue = procedureValue.replaceAll("#DEFAULT_ACQ_PROCESS_TYPE#",""+vObject.getDefaultAcqProcessType()+"");
		}
		if(procedureValue.indexOf("#VBD_CL#") > 0){
//			if(ValidationUtil.isValid(vObject.getFeedDate()))
				procedureValue = procedureValue.replaceAll("#VBD_CL#",""+vObject.getFeedDate()+"");
		}
		if(procedureValue.indexOf("#FEED_STG_NAME#") > 0){
//			if(ValidationUtil.isValid(vObject.getFeedStgName()))
				procedureValue = procedureValue.replaceAll("#FEED_STG_NAME#",""+vObject.getFeedStgName()+"");
		}
		if(procedureValue.indexOf("#DATE_LAST_RUN#") > 0){
//			if(ValidationUtil.isValid(vObject.getDateLastRun()))
				procedureValue = procedureValue.replaceAll("#DATE_LAST_RUN#",""+vObject.getDateLastRun()+"");
		}
		if(procedureValue.indexOf("#DATE_LAST_EXTRACTION#") > 0){
//			if(ValidationUtil.isValid(vObject.getDateLastRun()))
				procedureValue = procedureValue.replaceAll("#DATE_LAST_EXTRACTION#",""+vObject.getDateLastRun()+"");
		}
		if(procedureValue.indexOf("#DEBUG_FLAG#") > 0){
//			if(ValidationUtil.isValid(vObject.getDebugMode()))
				procedureValue = procedureValue.replaceAll("#DEBUG_FLAG#",""+vObject.getDebugMode()+"");
		}
		if(procedureValue.indexOf("#DEBUG_MODE#") > 0){
//			if(ValidationUtil.isValid(vObject.getDebugMode()))
				procedureValue = procedureValue.replaceAll("#DEBUG_MODE#",""+vObject.getDebugMode()+"");
		}
/*		if(procedureValue.indexOf("#DB_LINK#") > 0){
			procedureValue = procedureValue.replaceAll("#DB_LINK#",""+vObject.getDbLinnk()+"");	
		}*/
		if(procedureValue.indexOf("#TEMPLATE_NAME#") > 0){
//			if(ValidationUtil.isValid(vObject.getTemplateName()))
				procedureValue = procedureValue.replaceAll("#TEMPLATE_NAME#",""+vObject.getTemplateName()+"");	
		}
		if(procedureValue.indexOf("#PARENT_BUILD#") > 0){
//			if(ValidationUtil.isValid(vObject.getParentBuild()))
				procedureValue = procedureValue.replaceAll("#PARENT_BUILD#",""+vObject.getParentBuild()+"");	
		}
		if(procedureValue.indexOf("#MAJOR_BUILD#") > 0){
//			if(ValidationUtil.isValid(vObject.getMajorBuild()))
				procedureValue = procedureValue.replaceAll("#MAJOR_BUILD#",""+vObject.getMajorBuild()+"");	
		}
		if(procedureValue.indexOf("#TABLE_NAME#") > 0){
//			if(ValidationUtil.isValid(vObject.getFeedStgName()))
				procedureValue = procedureValue.replaceAll("#TABLE_NAME#",""+vObject.getFeedStgName()+"");	
		}
		if(procedureValue.indexOf("#LOGPATH#") > 0){
//			if(ValidationUtil.isValid(vObject.getLogPath()))
				procedureValue = procedureValue.replaceAll("#LOGPATH#",""+vObject.getLogPath()+"");	
		}
		if(procedureValue.indexOf("#FREQUENCY#") > 0){
				procedureValue = procedureValue.replaceAll("#FREQUENCY#",""+vObject.getFrequencyProcess()+"");	
		}
		if(procedureValue.indexOf("#ALERT1_EMAIL_IDS#") > 0){
			procedureValue = procedureValue.replaceAll("#ALERT1_EMAIL_IDS#",""+vObject.getAlert1EmailIds()+"");	
		}
		if(procedureValue.indexOf("#ALERT2_EMAIL_IDS#") > 0){
			procedureValue = procedureValue.replaceAll("#ALERT2_EMAIL_IDS#",""+vObject.getAlert2EmailIds()+"");	
		}
		if(procedureValue.indexOf("#ALERT3_EMAIL_IDS#") > 0){
			procedureValue = procedureValue.replaceAll("#ALERT3_EMAIL_IDS#",""+vObject.getAlert3EmailIds()+"");	
		}		
		return procedureValue;
	}	 
	public static Connection getDbConnection(String jdbcUrl, String username, String password, String type, String version) 
			throws ClassNotFoundException, SQLException, Exception{
		Connection connection = null;
		if("ORACLE".equalsIgnoreCase(type))
			Class.forName("oracle.jdbc.driver.OracleDriver");
		else if("MSSQL".equalsIgnoreCase(type))
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		else if("MYSQL".equalsIgnoreCase(type))
			Class.forName("com.mysql.jdbc.Driver");
		else if("POSTGRESQL".equalsIgnoreCase(type))
			Class.forName("org.postgresql.Driver");
		else if("SYBASE".equalsIgnoreCase(type))
		    Class.forName("com.sybase.jdbc4.jdbc.SybDataSource");
		else if("INFORMIX".equalsIgnoreCase(type))
			Class.forName("com.informix.jdbc.IfxDriver");
		
		connection = DriverManager.getConnection(jdbcUrl, username, password);
		return connection;
	}
	public static ExceptionCode getConnection(String dbScript){
		ExceptionCode exceptionCode = new ExceptionCode();
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		String dbIP = "";
		String jdbcUrl = "";
		
		/*String dbServiceName = getValue(dbScript, "SERVICE_NAME");
		if(encryptCheck(dbScript, "SERVICE_NAME") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "SERVICE_NAME"))){
			dbServiceName = Crypto.decrypt(dbServiceName, "SERVICE_NAME");
		}
		String dbOracleSid = getValue(dbScript, "SID");
		if(encryptCheck(dbScript, "SID") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "SID"))){
			dbOracleSid = Crypto.decrypt(dbOracleSid, "SID");
		}
		String dbUserName = getValue(dbScript, "USER");
		if(encryptCheck(dbScript, "USER") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "USER"))){
			dbUserName = Crypto.decrypt(dbUserName, "USER");
		}
		if(!ValidationUtil.isValid(dbUserName))
			dbUserName = getValue(dbScript, "DB_USER");
		if(encryptCheck(dbScript, "DB_USER") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_USER"))){
			dbUserName = Crypto.decrypt(dbUserName, "USER");
		}
		String dbPassWord = getValue(dbScript, "PWD");
		if(encryptCheck(dbScript, "PWD") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "PWD"))){
			dbPassWord = Crypto.decrypt(dbPassWord, "PWD");
		}
		if(!ValidationUtil.isValid(dbPassWord))
			dbPassWord = getValue(dbScript, "DB_PWD");
		if(encryptCheck(dbScript, "DB_PWD") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_PWD"))){
			dbPassWord = Crypto.decrypt(dbPassWord, "DB_PWD");
		}
		String dbPortNumber = getValue(dbScript, "DB_PORT");
		if(encryptCheck(dbScript, "DB_PORT") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_PORT"))){
			dbPortNumber = Crypto.decrypt(dbPortNumber, "DB_PORT");
		}
		String dbPostFix = getValue(dbScript, "SUFFIX"); 
		if(encryptCheck(dbScript, "SUFFIX") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "SUFFIX"))){
			dbPostFix = Crypto.decrypt(dbPostFix, "SUFFIX");
		}
		String dbPreFix = getValue(dbScript, "PREFIX");
		if(encryptCheck(dbScript, "PREFIX") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "PREFIX"))){
			dbPreFix = Crypto.decrypt(dbPreFix, "PREFIX");
		}
		String dataBaseName = getValue(dbScript, "DB_NAME");
		if(encryptCheck(dbScript, "DB_NAME") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_NAME"))){
			dataBaseName = Crypto.decrypt(dataBaseName, "DB_NAME");
		}
		String dataBaseType = getValue(dbScript, "DATABASE_TYPE");
		if(encryptCheck(dbScript, "DATABASE_TYPE") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DATABASE_TYPE"))){
			dataBaseType = Crypto.decrypt(dataBaseType, "DATABASE_TYPE");
		}
		String dbInstance = getValue(dbScript, "DB_INSTANCE");
		if(encryptCheck(dbScript, "DB_INSTANCE") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_INSTANCE"))){
			dbInstance = Crypto.decrypt(dbInstance, "DB_INSTANCE");
		}
		String dbIp = getValue(dbScript, "DB_IP");		
		if(encryptCheck(dbScript, "DB_IP") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_IP"))){
			dbIp = Crypto.decrypt(dbIp, "DB_IP");
		}
		String serverName = getValue(dbScript, "SERVER_NAME");
		if(encryptCheck(dbScript, "SERVER_NAME") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "SERVER_NAME"))){
			serverName = Crypto.decrypt(serverName, "SERVER_NAME");
		}
		String dbSetParam1 =getValue(dbScript, "DB_SET_PARAM1");
		if(encryptCheck(dbScript, "DB_SET_PARAM1") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_SET_PARAM1"))){
			dbSetParam1 = Crypto.decrypt(dbSetParam1, "DB_SET_PARAM1");
		}
		String dbSetParam2 =getValue(dbScript, "DB_SET_PARAM2");
		if(encryptCheck(dbScript, "DB_SET_PARAM2") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_SET_PARAM2"))){
			dbSetParam2 = Crypto.decrypt(dbSetParam2, "DB_SET_PARAM2");
		}
		String dbSetParam3 =getValue(dbScript, "DB_SET_PARAM3");
		if(encryptCheck(dbScript, "DB_SET_PARAM3") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_SET_PARAM3"))){
			dbSetParam3 = Crypto.decrypt(dbSetParam3, "DB_SET_PARAM3");
		}
		String version = getValue(dbScript, "JAR_VERSION");
		if(encryptCheck(dbScript, "JAR_VERSION") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "JAR_VERSION"))){
			version = Crypto.decrypt(version, "JAR_VERSION");
		}
		String dbURL = CommonUtils.getValue(dbScript, "DB_URL");
		if(encryptCheck(dbScript, "DB_URL") != null && "ENCRYPT".equalsIgnoreCase(encryptCheck(dbScript, "DB_URL"))){
			dbURL = Crypto.decrypt(dbURL, "DB_URL");
		}*/
		
		String dbServiceName = getValue(dbScript, "SERVICE_NAME");
		String dbOracleSid = getValue(dbScript, "SID");
		String dbUserName = getValue(dbScript, "USER");
		if(!ValidationUtil.isValid(dbUserName))
			dbUserName = getValue(dbScript, "DB_USER");
		String dbPassWord = getValue(dbScript, "PWD");
		if(!ValidationUtil.isValid(dbPassWord))
			dbPassWord = getValue(dbScript, "DB_PWD");
		String dbPortNumber = getValue(dbScript, "DB_PORT");
		String dbPostFix = getValue(dbScript, "SUFFIX");
		String dbPreFix = getValue(dbScript, "PREFIX");
		String dataBaseName = getValue(dbScript, "DB_NAME");
		String dataBaseType = getValue(dbScript, "DATABASE_TYPE");
		String dbInstance = getValue(dbScript, "DB_INSTANCE");
		String dbIp = getValue(dbScript, "DB_IP");		
		String serverName = getValue(dbScript, "SERVER_NAME");
		String dbSetParam1 =getValue(dbScript, "DB_SET_PARAM1");
		String dbSetParam2 =getValue(dbScript, "DB_SET_PARAM2");
		String dbSetParam3 =getValue(dbScript, "DB_SET_PARAM3");
		String version = getValue(dbScript, "JAR_VERSION");
		String dbURL = CommonUtils.getValue(dbScript, "DB_URL");
		String hostName = dbServiceName;
		if(!ValidationUtil.isValid(hostName)){
			hostName = dbOracleSid;
		}
		if(ValidationUtil.isValid(dbIp))
			dbIP = dbIp;
		
		try{
			if("ORACLE".equalsIgnoreCase(dataBaseType)){
				if(ValidationUtil.isValid(dbURL)){
					jdbcUrl =dbURL;
				}else{
					jdbcUrl = "jdbc:oracle:thin:@"+dbIP+":"+dbPortNumber+":"+hostName;
				}
				con = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "ORACLE", version);
			}else if("MSSQL".equalsIgnoreCase(dataBaseType)){
				if(ValidationUtil.isValid(dbURL)){
					jdbcUrl =dbURL;
				}else if(ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(hostName)){
					jdbcUrl = "jdbc:sqlserver://"+dbIP+":"+dbPortNumber+";instanceName="+dbInstance+";databaseName="+hostName;
				}else if(ValidationUtil.isValid(dbInstance) && !ValidationUtil.isValid(hostName)){
					jdbcUrl = "jdbc:sqlserver://"+dbIP+":"+dbPortNumber+";instanceName="+dbInstance;
				}else if(!ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(hostName)){
					jdbcUrl = "jdbc:sqlserver://"+dbIP+":"+dbPortNumber+";databaseName="+hostName;
				}else{
					jdbcUrl = "jdbc:sqlserver://"+dbIP+":"+dbPortNumber+";databaseName="+hostName;
				}
				con = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "MSSQL", version);
			}else if("MYSQL".equalsIgnoreCase(dataBaseType)){
				if(ValidationUtil.isValid(dbURL)){
					jdbcUrl =dbURL;
				}else if(ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(dataBaseName)){
					jdbcUrl = "jdbc:mysql://"+dbIp+":"+dbPortNumber+"//instanceName="+dbInstance+"//databaseName="+dataBaseName;
				}else if(ValidationUtil.isValid(dbInstance) && !ValidationUtil.isValid(dataBaseName)){
					jdbcUrl = "jdbc:mysql://"+dbIp+":"+dbPortNumber+"//instanceName="+dbInstance;
				}else if(!ValidationUtil.isValid(dbInstance) && ValidationUtil.isValid(dataBaseName)){
					jdbcUrl = "jdbc:mysql://"+dbIp+":"+dbPortNumber+"/"+dataBaseName;
				}else{
					jdbcUrl = "jdbc:mysql://"+dbIp+":"+dbPortNumber+"/"+dataBaseName;
				}	
				
				con = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "MYSQL", version);
			}else if("POSTGRESQL".equalsIgnoreCase(dataBaseType)){
				if(ValidationUtil.isValid(dbURL)){
					jdbcUrl =dbURL;
				}else {
					jdbcUrl = "jdbc:postgresql://"+dbIP+":"+dbPortNumber+"/"+dataBaseName;
				}
				con = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "POSTGRESQL", version);
			}else if("SYBASE".equalsIgnoreCase(dataBaseType)){
				/* jdbc:sybase:Tds:194.170.154.136:7834?ServiceName=PROD_RCB */
	//			jdbcUrl="jdbc:jtds:sybase://"+dbIP+":"+dbPortNumber+"/"+dataBaseName;
				if(ValidationUtil.isValid(dbURL)){
					jdbcUrl =dbURL;
				}else{ 
					jdbcUrl="jdbc:sybase:Tds:"+dbIP+":"+dbPortNumber+"?ServiceName="+hostName;
				}
				con = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "SYBASE", version);
			}else if("INFORMIX".equalsIgnoreCase(dataBaseType)){
				if(ValidationUtil.isValid(dbURL)){
					jdbcUrl =dbURL;
				}else{ 
					jdbcUrl = "jdbc:informix-sqli://"+dbIP+":"+dbPortNumber+"/"+dataBaseName+":informixserver="+serverName;
				}
				con = getDbConnection(jdbcUrl, dbUserName, dbPassWord, "INFORMIX", version);
			}
			if(con==null){
				exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg("Problem in gaining connection with datasource");
				return exceptionCode;
			}
		}catch(ClassNotFoundException e){
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("Problem in gaining connection - Cause:"+e.getMessage());
			return exceptionCode;
		} catch (SQLException e) {
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("Problem in gaining connection - Cause:"+e.getMessage());
			return exceptionCode;
		}catch(Exception e){
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("Problem in gaining connection - Cause:"+e.getMessage());
			return exceptionCode;
		}
		exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		exceptionCode.setResponse(con);
		return exceptionCode;
	}
	public static String getValue(String source, String key){
		try {
			Matcher regexMatcher = Pattern.compile("\\{"+key+":#(.*?)\\$@!(.*?)\\#}",Pattern.DOTALL).matcher(source);
			return regexMatcher.find()? regexMatcher.group(2) :null;
		}catch(Exception e){
			return null;
		}
	}
	public static String encryptCheck(String source, String key){
		try {
			Matcher regexMatcher = Pattern.compile("\\{"+key+":#(.*?)\\$@!(.*?)\\#}",Pattern.DOTALL).matcher(source);
			return regexMatcher.find()? regexMatcher.group(1) :null;
		}catch(Exception e){
			return null;
		}
	}
	public static String getConstant(String source, String key){
		try {
			Matcher regexMatcher = Pattern.compile("\\{"+key+":#(.*?)\\$@!(.*?)\\#}",Pattern.DOTALL).matcher(source);
			return regexMatcher.find()? regexMatcher.group(1) :null;
		}catch(Exception e){
			return null;
		}
	}
	public static String escapeMetaCharacters(String inputString){
	    final String[] metaCharacters = {"\\","^","$","{","}","[","]","(",")",".","*","+","?","|","<",">","-","&"};
	    String outputString="";
	    for (int i = 0 ; i < metaCharacters.length ; i++){
	        if(inputString.contains(metaCharacters[i])){
	            outputString = inputString.replace(metaCharacters[i],"\\"+metaCharacters[i]);
	            inputString = outputString;
	        }
	    }
	    return ValidationUtil.isValid(outputString)?outputString:inputString;
	}
	public static String getValueForXmlTag(String source, String tagName){
		try {
			Matcher regexMatcher = Pattern.compile("\\<"+tagName+"\\>(.*?)\\<\\/"+tagName+"\\>", Pattern.DOTALL).matcher(source);
			return regexMatcher.find()? regexMatcher.group(1):null;
		}catch(Exception e){
			return null;
		}
	}
	public static String randomColorToCountSpecified(int count){
		StringBuffer returnColorStrBuffer = new StringBuffer("");
		for(int i=0;i<count;i++){
			returnColorStrBuffer.append(ValidationUtil.isValid(String.valueOf(returnColorStrBuffer))?",":"");
			long k = i;
			Random rand = new Random(k);
			float r = rand.nextFloat();
			float g = rand.nextFloat();
			float b = rand.nextFloat();
			Color randomColor = new Color(r, g, b);
			String hex = Integer.toHexString(randomColor.getRGB() & 0xffffff);
			if(hex.length() < 6){
	            if(hex.length()==5)
	                hex = "0" + hex;
	            if(hex.length()==4)
	                hex = "00" + hex;
	            if(hex.length()==3)
	                hex = "000" + hex;
	        }
	        hex = "#" + hex;
	        returnColorStrBuffer.append(hex);
		}
		return String.valueOf(returnColorStrBuffer);
	}
	public static Color hex2Rgb(String colorStr) {
	    return new Color(
	            Integer.valueOf( colorStr.substring( 1, 3 ), 16 ),
	            Integer.valueOf( colorStr.substring( 3, 5 ), 16 ),
	            Integer.valueOf( colorStr.substring( 5, 7 ), 16 ) );
	}
	public static String rgb2Hex(Color color) {
		return Integer.toHexString(color.getRGB() & 0xffffff);
	}
	public static boolean checkValidHash(String val){
		if("TVC_SESSIONID_STG_1".equalsIgnoreCase(val)
				|| "TVC_SESSIONID_STG_2".equalsIgnoreCase(val)
				|| "TVC_SESSIONID_STG_3".equalsIgnoreCase(val) || "TVC_SESSIONID_STG_MAIN".equalsIgnoreCase(val)){
			return false;
		}else{
			return true;
		}
	}
	public static String replaceHashTag(String str,String[] hashArr, String[] hashValArr){
		if(hashArr!=null && hashValArr!=null && hashArr.length==hashValArr.length){
			Pattern pattern = Pattern.compile("#(.*?)#",Pattern.DOTALL);
			Matcher matcher = pattern.matcher(str);
			while(matcher.find()){
				int hashIndex = 0;
				String matchedStr = matcher.group(1);
				matchedStr = matchedStr.toUpperCase().replaceAll("\\s", "\\_");
				String useStr = matcher.group(1);
				useStr = escapeMetaCharacters(useStr);
				for(String hashVar:hashArr){
					if(matchedStr.equalsIgnoreCase(hashVar))
						str = str.replaceAll("#"+useStr+"#", hashValArr[hashIndex]);
					hashIndex++;
				}
			}
		}
		return str;
	}
	public static boolean isAggrigateFunction(String criteria){
		if(("SUM".equalsIgnoreCase(criteria)) || 
				("AVG".equalsIgnoreCase(criteria)) || 
				("MIN".equalsIgnoreCase(criteria)) || 
				("MAX".equalsIgnoreCase(criteria)) ||
				("COUNT".equalsIgnoreCase(criteria))){
			return true;
		}
		return false;
	}
	public static boolean isBetweenCondition(String criteria){
		if(("between".equalsIgnoreCase(criteria))) {
			return true;
		}
		return false;
	}
	public static boolean isMultiValueCondition(String criteria){
		if(("not in".equalsIgnoreCase(criteria)) ||
				("in".equalsIgnoreCase(criteria))) {
			return true;
		}
		return false;
	}
	public static boolean isNoValueCondition(String criteria){
		if(("is null".equalsIgnoreCase(criteria)) ||
				("is not null".equalsIgnoreCase(criteria))) {
			return true;
		}
		return false;
	}
	public static String appendQuots(String value){
		if(ValidationUtil.isValid(value)){
			value = value.trim();
			if(value.charAt(0) != '\''){
				value = "'"+value;
			}
			if(value.charAt(value.length()-1) != '\''){
				value = value+"'";
			}
		}
		return value;
	}
	public static String transformXmlDocToString(Document doc){
		try{
			TransformerFactory tf = TransformerFactory.newInstance();
			Transformer transformer = tf.newTransformer();
			transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
			StringWriter writer = new StringWriter();
			transformer.transform(new DOMSource(doc), new StreamResult(writer));
			String output = writer.getBuffer().toString().replaceAll("\n|\r", "");
			return output;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	public static List<Object[]> parseScript(String script){
		if(ValidationUtil.isValid(script)){
			List<Object[]> returnLst = new ArrayList<Object[]>(3);
			List<String> hashVar = new ArrayList<String>();
			List<String> hashVarDisplayVal = new ArrayList<String>();
			List<String> hashVarActualVal = new ArrayList<String>();
			Matcher matchObj = Pattern.compile("\\{(.*?)\\:\\#(.*?)\\$\\@\\!(.*?)\\#\\}",Pattern.DOTALL).matcher(script);
			while(matchObj.find()){
				hashVar.add(matchObj.group(1));
				hashVarDisplayVal.add(matchObj.group(2));
				hashVarActualVal.add(matchObj.group(3));
			}
			Object[] hashVarArr = hashVar.toArray();
			Object[] hashVarDisplayValArr = hashVarDisplayVal.toArray();
			Object[] hashVarActualValArr = hashVarActualVal.toArray();
			returnLst.add(hashVarArr);
			returnLst.add(hashVarDisplayValArr);
			returnLst.add(hashVarActualValArr);
			return returnLst;
		}else{return null;}
	}
	public static List<Object[]> parseScheduleScript(String script){
		if(ValidationUtil.isValid(script)){
			List<Object[]> returnLst = new ArrayList<Object[]>(3);
			List<String> hashVar = new ArrayList<String>();
			List<String> hashVarDisplayVal = new ArrayList<String>();
			List<String> hashVarActualVal = new ArrayList<String>();
			Matcher matchObj = Pattern.compile("\\{(.*?)\\:\\#(.*?)\\$\\@\\!(.*?)\\#\\}",Pattern.DOTALL).matcher(script);
			while(matchObj.find()){
				if(matchObj.group(1).contains("@-@")){
					String[] data=matchObj.group(1).split("@-@");
					String[] dataDis=matchObj.group(2).split("@-@");
					String[] dataAct=matchObj.group(3).split("@-@");
					for(int k=0;k<data.length;k++){
						hashVar.add(data[k]);
						if(matchObj.group(2).contains("@-@")){
							hashVarDisplayVal.add(dataDis[k]);
						}else{
							hashVarDisplayVal.add(matchObj.group(2));
						}
						hashVarActualVal.add(dataAct[k]);
					}
				}else{
					hashVar.add(matchObj.group(1));
					hashVarDisplayVal.add(matchObj.group(2));
					hashVarActualVal.add(matchObj.group(3));
				}
			}
			Object[] hashVarArr = hashVar.toArray();
			Object[] hashVarDisplayValArr = hashVarDisplayVal.toArray();
			Object[] hashVarActualValArr = hashVarActualVal.toArray();
			returnLst.add(hashVarArr);
			returnLst.add(hashVarDisplayValArr);
			returnLst.add(hashVarActualValArr);
			return returnLst;
		}else{return null;}
	}
	public static String toJavascriptArray(Object[] arr){
	    StringBuffer sb = new StringBuffer();
	    sb.append("[");
	    for(int i=0; i<arr.length; i++){
	        sb.append("\"").append(arr[i]).append("\"");
	        if(i+1 < arr.length){
	            sb.append(",");
	        }
	    }
	    sb.append("]");
	    return sb.toString();
	}
	
	public static BaseColor getBaseColor(String colorStr) {
		return new BaseColor(Integer.valueOf( colorStr.substring( 1, 3 ), 16 ),
				             Integer.valueOf( colorStr.substring( 3, 5 ), 16 ),
				             Integer.valueOf( colorStr.substring( 5, 7 ), 16 ));
	}
	public static String getcolorCode(String style) {
		String tmpString =style.substring(style.indexOf("background-color:")+17);
		tmpString = tmpString.substring(0, tmpString.indexOf(";"));
		if(!tmpString.contains("#")){
			tmpString="#"+tmpString;
		}
		return tmpString;
	}
	public static String dateFormatChange(String date_s) throws ParseException {
		SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
		Date date = dt.parse(date_s);

		SimpleDateFormat dt1 = new SimpleDateFormat("dd-MM-yyyy");
		return dt1.format(date);
	}
	public static String formatNumber(String number) {
		try{
		Double numParsed = Double.parseDouble(number);
		String numString = String.format("%,.2f", numParsed);
		return numString;
		} catch(Exception e){
				return "";
		}
		
	}	
	public static List restrictionWhereClauseString(String tablAliasName, String restrictionXML, List<String> appliedRestrictionList){
		List returnList = new ArrayList();
		Map<String, List> tableLvlRestrictionMap = new HashMap<String, List>();
		Map<String, List> restrictionMap = new HashMap<String, List>(); //SessionContextHolder.getContext().getRestrictionMap(); PRAKASH
		Matcher columnMatObj = Pattern.compile("<column>(.*?)<\\/column>", Pattern.DOTALL).matcher(restrictionXML);
		while(columnMatObj.find()){
			Matcher authMatObj = Pattern.compile("<auth>(.*?)<\\/auth>", Pattern.DOTALL).matcher(columnMatObj.group(1));
			while(authMatObj.find()){
				Matcher categoryMatObj = Pattern.compile("<category>(.*?)<\\/category>", Pattern.DOTALL).matcher(authMatObj.group(1));
				while(categoryMatObj.find()){
					if(restrictionMap.get(categoryMatObj.group(1))!=null && !appliedRestrictionList.contains(categoryMatObj.group(1))){
						if(tableLvlRestrictionMap.get(categoryMatObj.group(1))!=null){
							List<String> authStringList = tableLvlRestrictionMap.get(categoryMatObj.group(1));
							authStringList.add(authMatObj.group(1));
							tableLvlRestrictionMap.put(categoryMatObj.group(1), authStringList);
						} else {
							List<String> authStringList = new ArrayList<String>();
							authStringList.add(authMatObj.group(1));
							tableLvlRestrictionMap.put(categoryMatObj.group(1), authStringList);
						}
					}
				}
			}
		}
		StringBuffer restrictionString = new StringBuffer(" ");
		int loopIndex = 1;
		for(Map.Entry<String, List> entry : tableLvlRestrictionMap.entrySet()){
			List<String> authStringList = entry.getValue();
			String restrictedValue = (String) restrictionMap.get(entry.getKey()).get(2);
			if(ValidationUtil.isValid(restrictedValue)){
				List tagList = (List) restrictionMap.get(entry.getKey()).get(0);
				if(authStringList!=null){
					if(authStringList.size()>1){
						restrictionString.append("(");
						int index = 1;
						for(String authString:authStringList){
							StringBuffer restLeftString = new StringBuffer();
							for(Object tagName : tagList){
								Matcher tagMatObj = Pattern.compile("<"+tagName+">(.*?)<\\/"+tagName+">", Pattern.DOTALL).matcher(authString);
								while(tagMatObj.find()){
									restLeftString.append(tablAliasName+"."+tagMatObj.group(1)+"||'-'||");
								}
							}
							restLeftString = new StringBuffer((String.valueOf(restLeftString)).substring(0,(restLeftString.length()-7)));
							if(index<authStringList.size())
								restrictionString.append(restLeftString + " IN (" + restrictedValue + ") OR ");
							else
								restrictionString.append(restLeftString + " IN (" + restrictedValue + "))");
							index++;
						}
					} else {
						StringBuffer restLeftString = new StringBuffer();
						for(Object tagName : tagList){
							Matcher tagMatObj = Pattern.compile("<"+tagName+">(.*?)<\\/"+tagName+">", Pattern.DOTALL).matcher(authStringList.get(0));
							while(tagMatObj.find()){
								restLeftString.append(tablAliasName+"."+tagMatObj.group(1)+"||'-'||");
							}
						}
						restLeftString = new StringBuffer((String.valueOf(restLeftString)).substring(0,(restLeftString.length()-7)));
						restrictionString.append(restLeftString + " IN (" + restrictedValue+")");
					}
				}
			}
			appliedRestrictionList.add(entry.getKey());
			if(loopIndex < tableLvlRestrictionMap.entrySet().size())
				restrictionString.append(" AND ");
			
			loopIndex++;
		}
		returnList.add(String.valueOf(restrictionString));
		returnList.add(appliedRestrictionList);
		return returnList;
	}
	
	public static String getDataBased(String style, String specifyData, int len) {
		String tmpString =style.substring(style.indexOf(specifyData)+len);
		tmpString = tmpString.substring(0, tmpString.indexOf(";"));
		return tmpString;
	}
}