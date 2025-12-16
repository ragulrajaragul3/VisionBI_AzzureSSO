package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.SurveyAssignmentVb;
import com.vision.vb.SurveyDefinitionDetailsVb;
import com.vision.vb.SurveyDefinitionVb;

public class SurveyDefinitionDao extends AbstractDao<SurveyDefinitionVb>{
	private SurveyDefinitionDetailsDao surveyDefinitionDetailsDao;
	private SurveyAssignmentDao surveyAssignmentDao;
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyDefinitionVb kpiProcessDefinitionVb = new SurveyDefinitionVb();
				kpiProcessDefinitionVb.setSurveryDefId(rs.getString("DEFINITION_ID"));
				kpiProcessDefinitionVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessDefinitionVb.setLeBook(rs.getString("LE_BOOK"));
				kpiProcessDefinitionVb.setVisionOuc(rs.getString("VISION_OUC"));
				kpiProcessDefinitionVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
				kpiProcessDefinitionVb.setTitle(rs.getString("TITLE"));
				kpiProcessDefinitionVb.setDescription(rs.getString("DESCRIPTION"));
				kpiProcessDefinitionVb.setAssessmentStart(rs.getString("ASSESSMENT_START"));
				kpiProcessDefinitionVb.setAssessmentEnd(rs.getString("ASSESSMENT_END"));
				kpiProcessDefinitionVb.setSdStatusNt(rs.getInt("SD_STATUS_NT"));
				kpiProcessDefinitionVb.setSdStatus(rs.getInt("SD_STATUS"));
				kpiProcessDefinitionVb.setSurveryDefStatusNt(rs.getInt("SURVEY_DEFINITION_STATUS_NT"));
				kpiProcessDefinitionVb.setSurveryDefStatus(rs.getInt("SURVEY_DEFINITION_STATUS"));				
				kpiProcessDefinitionVb.setDbStatus(rs.getInt("SURVEY_DEFINITION_STATUS"));
				kpiProcessDefinitionVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiProcessDefinitionVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiProcessDefinitionVb.setMaker(rs.getLong("MAKER"));
				kpiProcessDefinitionVb.setVerifier(rs.getLong("VERIFIER"));
				kpiProcessDefinitionVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiProcessDefinitionVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiProcessDefinitionVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return kpiProcessDefinitionVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperEmail(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIEmailScheduleVb kpiEmailScheduleVb = new KPIEmailScheduleVb();
				kpiEmailScheduleVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiEmailScheduleVb.setCountry(rs.getString("COUNTRY"));
				kpiEmailScheduleVb.setLeBook(rs.getString("LE_BOOK"));
				kpiEmailScheduleVb.setStaffId(rs.getString("STAFF_ID"));
				kpiEmailScheduleVb.setScheduleDate(rs.getString("SCHEDULE_DATE"));
				kpiEmailScheduleVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
				kpiEmailScheduleVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				return kpiEmailScheduleVb;
			}
		};
		return mapper;
	}
	public List<SurveyDefinitionVb> getQueryPopupResults(SurveyDefinitionVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.VISION_OUC," +
		"(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC) AS VISION_OUC_DESC, " +
		"TAppr.DEFINITION_ID, TAppr.TITLE, TAppr.DESCRIPTION, Format(TAppr.ASSESSMENT_START, 'dd-MM-yyyy') ASSESSMENT_START, Format(TAppr.ASSESSMENT_END, 'dd-MM-yyyy') ASSESSMENT_END, TAppr.SD_STATUS_NT, " +
		"TAppr.SD_STATUS, TAppr.SURVEY_DEFINITION_STATUS_NT, TAppr.SURVEY_DEFINITION_STATUS," +
		"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
		"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
		" From SURVEY_DEFINITIONS TAppr  ");
		try
		{
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getSurveryDefStatus() != -1){
				params.addElement(new Integer(dObj.getSurveryDefStatus()));
				CommonUtils.addToQuery("TAppr.SURVEY_DEFINITION_STATUS = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getSurveryDefId())){
				params.addElement(dObj.getSurveryDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTitle())){
				params.addElement(dObj.getTitle());
				CommonUtils.addToQuery("TAppr.TITLE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc())){
				params.addElement(dObj.getVisionOuc());
				CommonUtils.addToQuery("TAppr.VISION_OUC = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDescription())){
				params.addElement(dObj.getDescription());
				CommonUtils.addToQuery("TAppr.DESCRIPTION = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAssessmentStart())){
				params.addElement(dObj.getAssessmentStart());
				CommonUtils.addToQuery("TAppr.ASSESSMENT_START = CONVERT(datetime, ?, 103) ", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAssessmentEnd())){
				params.addElement(dObj.getAssessmentEnd());
				CommonUtils.addToQuery("TAppr.ASSESSMENT_END = CONVERT(datetime, ?, 103) ", strBufApprove);
			}
			if (dObj.getSdStatus() != -1){
				params.addElement(dObj.getSdStatus());
				CommonUtils.addToQuery("TAppr.SD_STATUS = ?", strBufApprove);
			}
			String orderBy=" Order By COUNTRY, LE_BOOK, DEFINITION_ID";
			return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove, new String(), orderBy, params, getMapper());
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<SurveyDefinitionVb> getQueryResultsForReview(SurveyDefinitionVb dObj, int intStatus){
		setServiceDefaults();
		List<SurveyDefinitionVb> collTemp = null;
		int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, VISION_OUC" +
		",(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC) AS VISION_OUC_DESC, " +
		"DEFINITION_ID, TITLE, DESCRIPTION, Format(ASSESSMENT_START, 'dd-MM-yyyy') ASSESSMENT_START, " +
		"Format(ASSESSMENT_END, 'dd-MM-yyyy') ASSESSMENT_END, SD_STATUS_NT, SD_STATUS, SURVEY_DEFINITION_STATUS_NT, SURVEY_DEFINITION_STATUS," +
		"MAKER, VERIFIER, RECORD_INDICATOR_NT," +
		"RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS" +
		" From SURVEY_DEFINITIONS TAppr " + 
		"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getSurveryDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	@Override
	protected List<SurveyDefinitionVb> selectApprovedRecord(SurveyDefinitionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<SurveyDefinitionVb> doSelectPendingRecord(SurveyDefinitionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(SurveyDefinitionVb records){return records.getSurveryDefStatus();}
	@Override
	protected void setStatus(SurveyDefinitionVb vObject,int status){vObject.setSurveryDefStatus(status);}	
	@Override
	protected int doInsertionAppr(SurveyDefinitionVb vObject){
	String query = "Insert Into SURVEY_DEFINITIONS (COUNTRY, LE_BOOK, VISION_OUC, " +
		"DEFINITION_ID, TITLE, DESCRIPTION, ASSESSMENT_START, " +
		"ASSESSMENT_END, SD_STATUS_NT, SD_STATUS, SURVEY_DEFINITION_STATUS_NT, SURVEY_DEFINITION_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION) "+
		"Values (?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
	Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getVisionOuc(), 
		vObject.getSurveryDefId(), vObject.getTitle(), vObject.getDescription(), vObject.getAssessmentStart(), vObject.getAssessmentEnd(),
		vObject.getSdStatusNt(), vObject.getSdStatus(), vObject.getSurveryDefStatusNt(), vObject.getSurveryDefStatus(), 
		vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(SurveyDefinitionVb vObject){
		String query = "Update SURVEY_DEFINITIONS Set VISION_OUC =?, TITLE = ?, DESCRIPTION = ?, ASSESSMENT_START = CONVERT(datetime, ?, 103), " +
			"ASSESSMENT_END = CONVERT(datetime, ?, 103), " +
			"SD_STATUS = ?, SURVEY_DEFINITION_STATUS = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where " +
			"COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID =  ? ";
		Object[] args = {vObject.getVisionOuc(), vObject.getTitle(), vObject.getDescription(), vObject.getAssessmentStart(), vObject.getAssessmentEnd()
			,vObject.getSdStatus(), vObject.getSurveryDefStatus(), vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(SurveyDefinitionVb vObject){
		String query = "Delete From SURVEY_DEFINITIONS Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID =  ?";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(SurveyDefinitionVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getSurveryDefId();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(SurveyDefinitionVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getCountry() != null)
			strAudit.append(vObject.getCountry().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getLeBook() != null)
			strAudit.append(vObject.getLeBook().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getVisionOuc() != null)
			strAudit.append(vObject.getVisionOuc().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getSurveryDefId() != null)
			strAudit.append(vObject.getSurveryDefId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getTitle() != null)
			strAudit.append(vObject.getTitle().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDescription() != null)
			strAudit.append(vObject.getDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAssessmentStart() != null)
			strAudit.append(vObject.getAssessmentStart().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAssessmentEnd() != null)
			strAudit.append(vObject.getAssessmentEnd().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getSdStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSdStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getSurveryDefStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSurveryDefStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "SurveyDefinitions";
		serviceDesc = "Survey Definitions";
		tableName = "SURVEY_DEFINITIONS";
		childTableName = "SURVEY_DEFINITIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	protected ExceptionCode doInsertApprRecordForNonTrans(SurveyDefinitionVb vObject) throws RuntimeCustomException {
		List<SurveyDefinitionVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Add";
		strApproveOperation ="Add";		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<SurveyDefinitionVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setSdStatus(0);
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// insert Survery Details data into SURVEY_DEFINITION_DET table. 
		for(SurveyDefinitionDetailsVb lObject : vObject.getSurveryDefDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getSurveyDefinitionDetailsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	// insert Survery Assignment data into SURVEY_ASSIGNMENT_DET table. 
		for(SurveyAssignmentVb lObject : vObject.getSurveryAsignmentDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setAssignmentStatus(1);
				exceptionCode = getSurveyAssignmentDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(SurveyDefinitionVb vObject) throws RuntimeCustomException  {
		List<SurveyDefinitionVb> collTemp = null;
		SurveyDefinitionVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<SurveyDefinitionVb>)collTemp).get(0);
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// update Survey Details data into SURVEY_DEFINITION_DET table. 
		for(SurveyDefinitionDetailsVb lObject : vObject.getSurveryDefDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getSurveyDefinitionDetailsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getSurveyDefinitionDetailsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();					
				}
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	// update Survey Assignment data into SURVEY_ASSIGNMENT_DET table. 
		for(SurveyAssignmentVb lObject : vObject.getSurveryAsignmentDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());				
				if(lObject.isNewRecord()){
					exceptionCode = getSurveyAssignmentDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();					
				}else{
					exceptionCode = getSurveyAssignmentDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();					
				}
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(SurveyDefinitionDetailsVb lObject :vObject.getSurveryDefDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
				break;
			}
		}
		if(isChildSelected == false){
			for(SurveyAssignmentVb lObject :vObject.getSurveryAsignmentDetails()){
				if(lObject.isChecked()){
					isChildSelected = true;
					break;
				}
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doAllApprParentRecord(vObject);
	}
	private ExceptionCode doAllApprParentRecord(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode = null;
		exceptionCode = doDeleteParentApprRecord(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			int index =exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Delete - Failed -");
			if(index >=0 ){
				strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Delete - Failed -", "-");
			}else{
				strErrorDesc +=" "+exceptionCode.getErrorMsg();
			}
			exceptionCode = getResultObject(exceptionCode.getErrorCode());
			throw buildRuntimeCustomException(exceptionCode);
		}
		SurveyDefinitionDetailsVb dObj = new SurveyDefinitionDetailsVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setSurveryDefId(vObject.getSurveryDefId());
		List<SurveyDefinitionDetailsVb> list1 = getSurveyDefinitionDetailsDao().getQueryResultsByParent(dObj);
		for(SurveyDefinitionDetailsVb lObject : list1){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getSurveyDefinitionDetailsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		SurveyAssignmentVb lObj = new SurveyAssignmentVb();
		lObj.setCountry(vObject.getCountry());
		lObj.setLeBook(vObject.getLeBook());
		lObj.setSurveryDefId(vObject.getSurveryDefId());
		List<SurveyAssignmentVb> list = getSurveyAssignmentDao().getQueryResultsByParent(lObj);
	   	for(SurveyAssignmentVb routeVb : list){
			routeVb.setVerificationRequired(vObject.isVerificationRequired());
			routeVb.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getSurveyAssignmentDao().doDeleteApprRecordForNonTrans(routeVb);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteParentApprRecord(SurveyDefinitionVb vObject) throws RuntimeCustomException {
		List<SurveyDefinitionVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		SurveyDefinitionVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<SurveyDefinitionVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectlocal = ((ArrayList<SurveyDefinitionVb>)collTemp).get(0);
			vObjectlocal.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
//			setStatus(vObject, Constants.PASSIVATE);
			setStatus(vObjectlocal, Constants.PASSIVATE);
			vObjectlocal.setVerifier(getIntCurrentUserId());
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectlocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
//			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);

		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			setStatus(vObjectlocal, Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}	
	private ExceptionCode doDeleteApprChildRecord(SurveyDefinitionVb vObject){
		ExceptionCode exceptionCode = null;	
		for(SurveyDefinitionDetailsVb lObject : vObject.getSurveryDefDetails()){
			if(lObject.isChecked() && !lObject.isNewRecord()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getSurveyDefinitionDetailsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
	   	for(SurveyAssignmentVb routeVb : vObject.getSurveryAsignmentDetails()){
			if(routeVb.isChecked() && !routeVb.isNewRecord()){
				routeVb.setVerificationRequired(vObject.isVerificationRequired());
				routeVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getSurveyAssignmentDao().doDeleteApprRecordForNonTrans(routeVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional
	public ExceptionCode doSurveyCloseRecord(SurveyDefinitionVb vObject){
		strCurrentOperation = " Survey Close";
		ExceptionCode exceptionCode = null;
		vObject.setSdStatus(9);
		exceptionCode = surveyCloseRecord(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Survey Close - Failed -");
			if(index >=0 ){
				strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Survey Close - Failed -", "-");
			}else{
				strErrorDesc +=" "+exceptionCode.getErrorMsg();
			}
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode surveyCloseRecord(SurveyDefinitionVb vObject){
		List<SurveyDefinitionVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(intCurrentUserId);
		// set the Survey Process status to Close 
		vObject.setSdStatus(4);
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Transactional
	public ExceptionCode doApproveRecord(SurveyDefinitionVb vObject){
		strCurrentOperation = "Approve";
		ExceptionCode exceptionCode = null;
		exceptionCode = doApproveSingalRecord(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			int index = exceptionCode.getErrorMsg().trim().indexOf("Survey Definitions - Approve - Failed -");
			if(index >=0 ){
				strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Survey Definitions - Approve - Failed -", "-");
			}else{
				strErrorDesc +=" "+exceptionCode.getErrorMsg();
			}
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		for(SurveyAssignmentVb routingVb: vObject.getSurveryAsignmentDetails()){
			// Insert Staff Data into SURVEY_EMAIL_SCHEDULE table
			if(vObject.getSdStatus() == 4 && routingVb.getAssignmentStatus() != 3){
				scheduleEmail(vObject, routingVb.getStaffId());	
			}else if(vObject.getSdStatus() == 1){
				scheduleEmail(vObject, routingVb.getStaffId());
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode doApproveSingalRecord(SurveyDefinitionVb vObject){
		List<SurveyDefinitionVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(intCurrentUserId);
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private int scheduleEmail(SurveyDefinitionVb vObject, String staffId){
		KPIEmailScheduleVb emailSchVb = new KPIEmailScheduleVb();
		emailSchVb.setCountry(vObject.getCountry());
		emailSchVb.setLeBook(vObject.getLeBook());
		emailSchVb.setKpiProcessDefId(vObject.getSurveryDefId());
		emailSchVb.setStaffId(staffId);
		emailSchVb.setProcessStatus(vObject.getSdStatus());
		emailSchVb.setAppraiserStaffId(getStaffIdByVisoinId(""+vObject.getMaker()));
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(vObject.getSdStatus()==1)
			emailSchVb.setScheduleDate(vObject.getAssessmentStart() + systemDate.substring(systemDate.indexOf(" ")));
		else
			emailSchVb.setScheduleDate(systemDate);
		// delete the record from the SURVEY_EMAIL_SCHEDULE TABLE
		deleteSurveyEmailRecord(emailSchVb);
		// insert the record to the SURVEY_EMAIL_SCHEDULE TABLE
/*		List<KPIEmailScheduleVb> list = getEmailQueryResults(emailSchVb);
		if(list !=null && list.size()==0){
			int returnValue = insertionRecord(emailSchVb);
		}
*/		retVal = insertionRecord(emailSchVb);
		return 1; 
	}
	private String getStaffIdByVisoinId(String maker){
		String query = "SELECT STAFF_ID FROM VISION_USERS WHERE VISION_ID = ?";
		Object[] args = {maker};  
		return (String) getJdbcTemplate().queryForObject(query,args,String.class);
	}
	private int insertionRecord(KPIEmailScheduleVb vObject){
		String query = "Insert Into SURVEY_EMAIL_SCHEDULE (COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID, APPRAISER_ID, " +
				"PROCESS_STATUS, SCHEDULE_DATE, EMAIL_STATUS) "+
			"Values (?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?)";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(), vObject.getStaffId(), 
				vObject.getAppraiserStaffId(), vObject.getProcessStatus(), vObject.getScheduleDate(), vObject.getEmailStatus()};  
			return getJdbcTemplate().update(query,args);
		}
		
	private int deleteSurveyEmailRecord(KPIEmailScheduleVb vObject){
		String query = "Delete From SURVEY_EMAIL_SCHEDULE Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND  " +
				"STAFF_ID =  ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getKpiProcessDefId(),  
				vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	public List<KPIEmailScheduleVb> getEmailQueryResults(KPIEmailScheduleVb dObj){
		setServiceDefaults();
		List<KPIEmailScheduleVb> collTemp = null;
		int intKeyFieldsCount = 4;
		String strQueryAppr = new String("SELECT COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID, SCHEDULE_DATE, " +
			" EMAIL_STATUS, PROCESS_STATUS " +
			" From SURVEY_EMAIL_SCHEDULE  " + 
			"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND STAFF_ID =  ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiProcessDefId();
		objParams[3] = dObj.getStaffId();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperEmail());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public List<AlphaSubTabVb> getGroupCodes(){
		String query = "SELECT DISTINCT GRADE_CODE, GRADE_DESCRIPTION, GRADE_SEQUENCE FROM BANK_GRADES ORDER BY GRADE_SEQUENCE ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				alphaSubTabVb.setAlphaSubTab(rs.getString("GRADE_CODE"));
				alphaSubTabVb.setDescription(rs.getString("GRADE_DESCRIPTION"));
				return alphaSubTabVb;
			}
		};
		List<AlphaSubTabVb> result = getJdbcTemplate().query(query,mapper);
		return result;
	}
	public SurveyDefinitionDetailsDao getSurveyDefinitionDetailsDao() {
		return surveyDefinitionDetailsDao;
	}

	public void setSurveyDefinitionDetailsDao(
			SurveyDefinitionDetailsDao surveyDefinitionDetailsDao) {
		this.surveyDefinitionDetailsDao = surveyDefinitionDetailsDao;
	}

	public SurveyAssignmentDao getSurveyAssignmentDao() {
		return surveyAssignmentDao;
	}

	public void setSurveyAssignmentDao(SurveyAssignmentDao surveyAssignmentDao) {
		this.surveyAssignmentDao = surveyAssignmentDao;
	}
}
