package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MrlLinesVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.WidgetConfigurationVb;

public class WidgetConfigurationDao extends AbstractDao<WidgetConfigurationVb>{
	
	public ArrayList<ReportStgVb> getAllWidgets() {
		setServiceDefaults();
		String sql = "Select T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID,"
				+" DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER from report_suite t1, rs_widgets t2 where"
				+" t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 "
				+ "ORDER BY T2.DISPLAY_ORDER";
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
				widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
				widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
				widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
				widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
				widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
				widgetVb.setDataColumn8(rs.getString("MAKER"));
				widgetVb.setDataColumn9(rs.getString("VERIFIER"));
				return widgetVb;
			}
		};
		return (ArrayList<ReportStgVb>) getJdbcTemplate().query(sql, mapper);
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				WidgetConfigurationVb widgetConfigurationVb = new WidgetConfigurationVb();
				widgetConfigurationVb.setVisionId(rs.getInt("VISION_ID"));
				if(rs.getString("USER_NAME") !=null )
					widgetConfigurationVb.setUserName(rs.getString("USER_NAME"));
				else
					widgetConfigurationVb.setUserName("");
				return widgetConfigurationVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				WidgetConfigurationVb widgetConfigurationVb = new WidgetConfigurationVb();
				widgetConfigurationVb.setVisionId(rs.getInt("VISION_ID"));
				widgetConfigurationVb.setUserName(rs.getString("REPORT_TITLE"));
				widgetConfigurationVb.setSequenceNo(rs.getInt("SEQUENCE_NO"));
				widgetConfigurationVb.setSubSequenceNo(rs.getInt("SUB_SEQUENCE_NO"));
				widgetConfigurationVb.setReportId(rs.getString("REPORT_ID"));
				return widgetConfigurationVb;
			}
		};
		return mapper;
	}	
	public List<WidgetConfigurationVb> getQueryPopupResults(WidgetConfigurationVb dObj){
	
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select distinct TAppr.VISION_ID, (SELECT USER_NAME FROM VISION_USERS VU WHERE  VU.VISION_ID  = TAppr.VISION_ID) as USER_NAME From USER_PREF_REPORTS TAppr");
		try
		{
			
			if (dObj.getVisionId()!=0)
			{
				params.addElement(dObj.getVisionId());
				CommonUtils.addToQuery("TAppr.VISION_ID = ?", strBufApprove);
			}
			String orderBy=" Order By VISION_ID";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<WidgetConfigurationVb> getQueryResults(WidgetConfigurationVb dObj, int intStatus){
		setServiceDefaults();
		List<WidgetConfigurationVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQueryAppr = new String("select TAppr.VISION_ID, TAppr.SEQUENCE_NO, TAppr.SUB_SEQUENCE_NO, report_id,"+
				"(select REPORT_TITLE from report_suite t1 where TAppr.report_id = t1.report_id) as REPORT_TITLE  "+
				"From USER_PREF_REPORTS TAppr Where TAppr.VISION_ID = ? order by TAppr.VISION_ID, TAppr.SEQUENCE_NO, TAppr.SUB_SEQUENCE_NO, report_id ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getVisionId());
	
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper1());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
	
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<WidgetConfigurationVb> selectApprovedRecord(WidgetConfigurationVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<WidgetConfigurationVb> doSelectPendingRecord(WidgetConfigurationVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(WidgetConfigurationVb records){return records.getUserPrefReportStatus();}
	@Override
	protected void setStatus(WidgetConfigurationVb vObject,int status){vObject.setUserPrefReportStatus(status);}
	@Override
	protected int doInsertionAppr(WidgetConfigurationVb vObject){
		String query = "Insert Into USER_PREF_REPORTS ( VISION_ID, SEQUENCE_NO, SUB_SEQUENCE_NO, REPORT_ID, USER_PREF_REPORT_STATUS_NT, USER_PREF_REPORT_STATUS, RECORD_INDICATOR_NT, " +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = { vObject.getVisionId(),vObject.getSequenceNo(),vObject.getSubSequenceNo(), vObject.getReportId(), 
				vObject.getUserPrefReportStatusNt(),vObject.getUserPrefReportStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(WidgetConfigurationVb vObject){
		String query = "Update ACCOUNT_OFFICERS Set USER_PREF_REPORT_STATUS = ?,  DATE_LAST_MODIFIED = GetDate() " +
		"Where VISION_ID = ?";
		Object[] args = {vObject.getUserPrefReportStatus(),vObject.getVisionId()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doDeleteAppr(WidgetConfigurationVb vObject){
		String query = "Delete From USER_PREF_REPORTS Where VISION_ID = ?";
		Object[] args = {vObject.getVisionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(WidgetConfigurationVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "VISION_ID:" + vObject.getVisionId();
			strErrMsg =  strErrMsg + ",SEQUENCE_NO:" + vObject.getSequenceNo();
			strErrMsg =  strErrMsg + ",REPORT_ID:" + vObject.getSubSequenceNo();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(WidgetConfigurationVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getVisionId());
			strAudit.append("!|#");
			strAudit.append(vObject.getSequenceNo());
			strAudit.append("!|#");
			strAudit.append(vObject.getSubSequenceNo());
			strAudit.append("!|#");
			if(vObject.getReportId() != null && !vObject.getReportId().equalsIgnoreCase(""))
				strAudit.append(vObject.getReportId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getUserPrefReportStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getUserPrefReportStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if( vObject.getRecordIndicator() == -1){
				vObject.setRecordIndicator(0);
			}
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
	
			if(vObject.getDateCreation() != null &&  !vObject.getDateCreation().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
	
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "WidgetConfiguration";
		serviceDesc = CommonUtils.getResourceManger().getString("widgetConfiguration");
		tableName = "USER_PREF_REPORTS";
		childTableName = "USER_PREF_REPORTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertApprRecord(WidgetConfigurationVb vObj, List<WidgetConfigurationVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		try {
			doDeleteAppr(vObj);
			for(WidgetConfigurationVb vObject : vObjects){
				exceptionCode = doInsertApprRecordForNonTrans(vObject);
				if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doUpdateApprRecord(WidgetConfigurationVb vObj, List<WidgetConfigurationVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		strApproveOperation =Constants.MODIFY;		
		setServiceDefaults();
		try {
			doDeleteAppr(vObj);
			for(WidgetConfigurationVb vObject : vObjects){
				exceptionCode = doInsertApprRecordForNonTrans(vObject);
				if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doDeleteApprRecord(WidgetConfigurationVb vObj, List<WidgetConfigurationVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		strApproveOperation =Constants.MODIFY;		
		setServiceDefaults();
		try {
			doDeleteAppr(vObj);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(WidgetConfigurationVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		strApproveOperation ="Add";
		strErrorDesc  = "";
		strCurrentOperation = "Add";		
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(WidgetConfigurationVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";		
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		doDeleteAppr(vObject);
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(WidgetConfigurationVb vObject) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}	
}