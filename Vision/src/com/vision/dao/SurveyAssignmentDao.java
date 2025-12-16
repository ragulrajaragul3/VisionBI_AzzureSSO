package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.SurveyAssignmentVb;
import com.vision.vb.SurveyDefinitionVb;

public class SurveyAssignmentDao extends AbstractDao<SurveyAssignmentVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyAssignmentVb kpiProcessDefinitionDetailsVb = new SurveyAssignmentVb();
				kpiProcessDefinitionDetailsVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessDefinitionDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				kpiProcessDefinitionDetailsVb.setSurveryDefId(rs.getString("DEFINITION_ID"));
				kpiProcessDefinitionDetailsVb.setStaffId(rs.getString("STAFF_ID"));
				kpiProcessDefinitionDetailsVb.setStaffName(rs.getString("STAFF_NAME"));
				kpiProcessDefinitionDetailsVb.setAsignmentSeq(rs.getString("ASSIGNMENT_SEQUENCE"));
				kpiProcessDefinitionDetailsVb.setAssignmentStatusNt(rs.getInt("ASSIGNMENT_STATUS_NT"));
				kpiProcessDefinitionDetailsVb.setAssignmentStatus(rs.getInt("ASSIGNMENT_STATUS"));
				kpiProcessDefinitionDetailsVb.setSurveyAssignmentStatusNt(rs.getInt("SURVEY_ASSIGNMENT_STATUS_NT"));
				kpiProcessDefinitionDetailsVb.setSurveyAssignmentStatus(rs.getInt("SURVEY_ASSIGNMENT_STATUS"));
				kpiProcessDefinitionDetailsVb.setCompletionDate(rs.getString("COMPLETION_DATE"));
				kpiProcessDefinitionDetailsVb.setDbStatus(rs.getInt("SURVEY_ASSIGNMENT_STATUS"));
				kpiProcessDefinitionDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiProcessDefinitionDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiProcessDefinitionDetailsVb.setMaker(rs.getLong("MAKER"));
				kpiProcessDefinitionDetailsVb.setVerifier(rs.getLong("VERIFIER"));
				kpiProcessDefinitionDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiProcessDefinitionDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiProcessDefinitionDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return kpiProcessDefinitionDetailsVb;
			}
		};
		return mapper;
	}
	
	protected RowMapper getSurveyAssignmentMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyAssignmentVb surveyAssignmentVb = new SurveyAssignmentVb();
				surveyAssignmentVb.setCountry(rs.getString("COUNTRY"));
				surveyAssignmentVb.setLeBook(rs.getString("LE_BOOK"));
				surveyAssignmentVb.setStaffId(rs.getString("STAFF_ID"));
				surveyAssignmentVb.setStaffName(rs.getString("STAFF_NAME"));
				return surveyAssignmentVb;
			}
		};
		return mapper;
	}
	public List<SurveyAssignmentVb> getQueryResults(SurveyAssignmentVb dObj)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.STAFF_ID" +
			",(SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.STAFF_ID) AS STAFF_NAME, " +
			"TAppr.ASSIGNMENT_SEQUENCE, TAppr.ASSIGNMENT_STATUS_NT, TAppr.ASSIGNMENT_STATUS, Format(TAppr.COMPLETION_DATE, 'dd-MM-yyyy') COMPLETION_DATE, " +
			"SURVEY_ASSIGNMENT_STATUS_NT, SURVEY_ASSIGNMENT_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_ASSIGNMENT_DET TAppr  ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				vect.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				vect.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
			}

			if (ValidationUtil.isValid(dObj.getSurveryDefId()))
			{
				vect.addElement(dObj.getSurveryDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strBufApprove);
			}

			String orderBy = " Order By COUNTRY, LE_BOOK , DEFINITION_ID, STAFF_ID ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, vect, getMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}
	public List<SurveyAssignmentVb> getQueryResultsForReview(SurveyAssignmentVb dObj, int intStatus){
		setServiceDefaults();
		List<SurveyAssignmentVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID" +
			",(SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.STAFF_ID) AS STAFF_NAME, " +
			"ASSIGNMENT_SEQUENCE, ASSIGNMENT_STATUS_NT, ASSIGNMENT_STATUS, Format(COMPLETION_DATE, 'dd-MM-yyyy') COMPLETION_DATE, " +
			"SURVEY_ASSIGNMENT_STATUS_NT, SURVEY_ASSIGNMENT_STATUS, RECORD_INDICATOR_NT," +
			"RECORD_INDICATOR, MAKER, VERIFIER," +
			"INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_ASSIGNMENT_DET TAppr " + 
			"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getSurveryDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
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
	
	public List<SurveyAssignmentVb> getMultiSelectStaff(SurveyAssignmentVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.STAFF_ID,  TAppr.STAFF_NAME  FROM STAFF_ID TAppr ");
		try
		{
			
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			} 
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement("%" + dObj.getStaffId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.STAFF_ID) LIKE ?", strBufApprove);
			} 
			
			String orderby = " ORDER BY STAFF_ID"; 
			return getQueryPopupResults(dObj, new StringBuffer(),strBufApprove,"",orderby, params, getSurveyAssignmentMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	
	public List<SurveyAssignmentVb> getQueryResultsByParent(SurveyAssignmentVb dObj){
		setServiceDefaults();
		List<SurveyAssignmentVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID" +
			",(SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.STAFF_ID) AS STAFF_NAME, " +
			"ASSIGNMENT_SEQUENCE, ASSIGNMENT_STATUS_NT, ASSIGNMENT_STATUS, Format(COMPLETION_DATE, 'dd-MM-yyyy') COMPLETION_DATE, " +
			"SURVEY_ASSIGNMENT_STATUS_NT, SURVEY_ASSIGNMENT_STATUS, RECORD_INDICATOR_NT," +
			"RECORD_INDICATOR, MAKER, VERIFIER," +
			"INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_ASSIGNMENT_DET TAppr " + 
			"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getSurveryDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<SurveyAssignmentVb> selectApprovedRecord(SurveyAssignmentVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<SurveyAssignmentVb> doSelectPendingRecord(SurveyAssignmentVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(SurveyAssignmentVb records){return records.getSurveyAssignmentStatus();}
	@Override
	protected void setStatus(SurveyAssignmentVb vObject,int status){vObject.setSurveyAssignmentStatus(status);}
	@Override
	protected int doInsertionAppr(SurveyAssignmentVb vObject){
		String query = "Insert Into SURVEY_ASSIGNMENT_DET ( COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID, ASSIGNMENT_SEQUENCE, " +
			" ASSIGNMENT_STATUS_NT, ASSIGNMENT_STATUS, COMPLETION_DATE, SURVEY_ASSIGNMENT_STATUS_NT, SURVEY_ASSIGNMENT_STATUS, " +
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		if(vObject.getCompletionDate() == null)
			vObject.setCompletionDate("");
		
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId(), vObject.getStaffId(),
			vObject.getAsignmentSeq(), vObject.getAssignmentStatusNt(), vObject.getAssignmentStatus(),
			vObject.getCompletionDate(), vObject.getSurveyAssignmentStatusNt(), vObject.getSurveyAssignmentStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doUpdateAppr(SurveyAssignmentVb vObject){
		String query = "Update SURVEY_ASSIGNMENT_DET SET ASSIGNMENT_SEQUENCE = ?, " +
		" ASSIGNMENT_STATUS = ?, COMPLETION_DATE = Format(?,'dd-MM-yyyy'), SURVEY_ASSIGNMENT_STATUS = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND STAFF_ID = ? ";
	Object[] args = {vObject.getAsignmentSeq(), vObject.getAssignmentStatus(),
		vObject.getCompletionDate(), vObject.getSurveyAssignmentStatus(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
		vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(SurveyAssignmentVb vObject){
		String query = "Delete From SURVEY_ASSIGNMENT_DET Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND STAFF_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(SurveyAssignmentVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getSurveryDefId();
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "STAFF_ID:" + vObject.getStaffId();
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
	protected String getAuditString(SurveyAssignmentVb vObject){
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
		if(vObject.getSurveryDefId() != null)
			strAudit.append(vObject.getSurveryDefId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStaffId() != null)
			strAudit.append(vObject.getStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAsignmentSeq() != null)
			strAudit.append(vObject.getAsignmentSeq().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getAssignmentStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getAssignmentStatus());
		strAudit.append("!|#");
		if(vObject.getCompletionDate() != null)
			strAudit.append(vObject.getCompletionDate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getSurveyAssignmentStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSurveyAssignmentStatus());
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
		serviceName = "SurveyAssignmentDetails";
		serviceDesc = "Survey Assignment Details";
		tableName = "SURVEY_ASSIGNMENT_DET";
		childTableName = "SURVEY_ASSIGNMENT_DET";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public int getMaxAssignmentSeq(SurveyDefinitionVb vObject){
		String query = "SELECT isnull((SELECT max(SURVEY_ASSIGNMENT_DET.ASSIGNMENT_SEQUENCE) AS expr FROM SURVEY_ASSIGNMENT_DET WHERE SURVEY_ASSIGNMENT_DET.DEFINITION_ID = ? AND"+ 
				" SURVEY_ASSIGNMENT_DET.COUNTRY = ? AND SURVEY_ASSIGNMENT_DET.LE_BOOK = ? ), 1) AS SEQ ";
		Object[] args = {vObject.getSurveryDefId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().queryForInt(query,args);
	}
}
