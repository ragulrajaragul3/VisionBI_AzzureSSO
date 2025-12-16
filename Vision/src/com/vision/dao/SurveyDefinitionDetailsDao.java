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
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.SurveyAssignmentVb;
import com.vision.vb.SurveyDefinitionDetailsVb;

public class SurveyDefinitionDetailsDao extends AbstractDao<SurveyDefinitionDetailsVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyDefinitionDetailsVb kpiProcessDefinitionDetailsVb = new SurveyDefinitionDetailsVb();
				kpiProcessDefinitionDetailsVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessDefinitionDetailsVb.setLeBook(rs.getString("LE_BOOK"));
				kpiProcessDefinitionDetailsVb.setSurveryDefId(rs.getString("DEFINITION_ID"));
				kpiProcessDefinitionDetailsVb.setQuestionId(rs.getString("QUESTION_ID"));
				kpiProcessDefinitionDetailsVb.setQuestionDesc(rs.getString("QUESTION_ID_DESC"));
				if(ValidationUtil.isValid(kpiProcessDefinitionDetailsVb.getQuestionDesc())){
					kpiProcessDefinitionDetailsVb.setQuestionDesc(kpiProcessDefinitionDetailsVb.getQuestionDesc().trim());
					kpiProcessDefinitionDetailsVb.setQuestionDesc(kpiProcessDefinitionDetailsVb.getQuestionDesc().replaceAll("\"", "\'"));
				}
				kpiProcessDefinitionDetailsVb.setDetSeq(rs.getString("DEF_SEQUENCE"));
				kpiProcessDefinitionDetailsVb.setSurveryDefDetStatusNt(rs.getInt("SDD_STATUS_NT"));
				kpiProcessDefinitionDetailsVb.setSurveryDefDetStatus(rs.getInt("SDD_STATUS"));
				kpiProcessDefinitionDetailsVb.setDbStatus(rs.getInt("SDD_STATUS"));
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
	
	protected RowMapper getSurveyDefinitionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyDefinitionDetailsVb surveyDefinitionDetailsVb = new SurveyDefinitionDetailsVb();
				surveyDefinitionDetailsVb.setQuestionId(rs.getString("QUESTION_ID"));
				surveyDefinitionDetailsVb.setQuestionDesc(rs.getString("QUESTION"));
				return surveyDefinitionDetailsVb;
			}
		};
		return mapper;
	}
	
	public List<SurveyDefinitionDetailsVb> getQueryResults(SurveyDefinitionDetailsVb dObj)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.QUESTION_ID," +
			"(SELECT QUESTION FROM SURVEY_QUESTIONS_DEF SQD WHERE SQD.COUNTRY = TAppr.COUNTRY AND SQD.LE_BOOK = TAppr.LE_BOOK AND SQD.QUESTION_ID = TAppr.QUESTION_ID) as QUESTION_ID_DESC, " +
			"TAppr.DEF_SEQUENCE, TAppr.SDD_STATUS_NT, TAppr.SDD_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_DEFINITION_DET TAppr ");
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

			String orderBy = " Order By COUNTRY, LE_BOOK, DEFINITION_ID, QUESTION_ID";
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
	
	
	public List<SurveyDefinitionDetailsVb> getMultiSelectQuestionAssignment(SurveyDefinitionDetailsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT QUESTION_ID, QUESTION FROM SURVEY_QUESTIONS_DEF TAppr WHERE TAppr.SQD_STATUS = 0");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			   {
			    params.addElement(dObj.getCountry());
			    strBufApprove.append(" AND TAppr.COUNTRY = ? ");
			   }
			
			if (ValidationUtil.isValid(dObj.getLeBook()))
			   {
			    params.addElement(dObj.getLeBook());
			    strBufApprove.append(" AND TAppr.LE_BOOK = ? ");
			   }
			
			if (ValidationUtil.isValid(dObj.getQuestionId()))
			   {
			    params.addElement("%" + dObj.getQuestionId().toUpperCase() + "%");
			    strBufApprove.append("AND UPPER(TAppr.QUESTION_ID) LIKE ? ");
			   }
			String orderby = " ORDER BY QUESTION_ID"; 
			return getQueryPopupResults(dObj, new StringBuffer(),strBufApprove,"",orderby, params, getSurveyDefinitionMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	
	public List<SurveyDefinitionDetailsVb> getQueryResultsByParent(SurveyDefinitionDetailsVb dObj)
	{
		setServiceDefaults();
		List<SurveyDefinitionDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, QUESTION_ID," +
			"(SELECT QUESTION FROM SURVEY_QUESTIONS_DEF SQD WHERE SQD.COUNTRY = TAppr.COUNTRY AND SQD.LE_BOOK = TAppr.LE_BOOK " +
			"AND SQD.QUESTION_ID = TAppr.QUESTION_ID) as QUESTION_ID_DESC, " +
			"DEF_SEQUENCE, SDD_STATUS_NT, SDD_STATUS, RECORD_INDICATOR_NT," +
			"RECORD_INDICATOR, MAKER, VERIFIER," +
			"INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_DEFINITION_DET TAppr " + 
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
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	public List<SurveyDefinitionDetailsVb> getQueryResultsForReview(SurveyDefinitionDetailsVb dObj, int intStatus){
		setServiceDefaults();
		List<SurveyDefinitionDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, QUESTION_ID," +
			"(SELECT QUESTION FROM SURVEY_QUESTIONS_DEF SQD WHERE SQD.COUNTRY = TAppr.COUNTRY AND SQD.LE_BOOK = TAppr.LE_BOOK " +
			"AND SQD.QUESTION_ID = TAppr.QUESTION_ID) as QUESTION_ID_DESC, " +
			"DEF_SEQUENCE, SDD_STATUS_NT, SDD_STATUS, RECORD_INDICATOR_NT," +
			"RECORD_INDICATOR, MAKER, VERIFIER," +
			"INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_DEFINITION_DET TAppr " + 
			"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND QUESTION_ID = ? ");
		String strQueryPend = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, QUESTION_ID," +
			"(SELECT QUESTION FROM SURVEY_QUESTIONS_DEF SQD WHERE SQD.COUNTRY = COUNTRY AND SQD.LE_BOOK = LE_BOOK AND SQD.QUESTION_ID = QUESTION_ID) as QUESTION_ID_DESC, " +
			"DEF_SEQUENCE, SDD_STATUS_NT, SDD_STATUS, RECORD_INDICATOR_NT," +
			"RECORD_INDICATOR, MAKER, VERIFIER," +
			"INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From SURVEY_DEFINITION_DET_PEND TAppr " + 
			"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND QUESTION_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getSurveryDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getQuestionId();

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<SurveyDefinitionDetailsVb> selectApprovedRecord(SurveyDefinitionDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<SurveyDefinitionDetailsVb> doSelectPendingRecord(SurveyDefinitionDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(SurveyDefinitionDetailsVb records){return records.getSurveryDefDetStatus();}
	@Override
	protected void setStatus(SurveyDefinitionDetailsVb vObject,int status){vObject.setSurveryDefDetStatus(status);}
	@Override
	protected int doInsertionAppr(SurveyDefinitionDetailsVb vObject){
		String query = "Insert Into SURVEY_DEFINITION_DET ( COUNTRY, LE_BOOK, DEFINITION_ID, QUESTION_ID," +
			"DEF_SEQUENCE, SDD_STATUS_NT, SDD_STATUS, " +
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId(), vObject.getQuestionId(),
			vObject.getDetSeq(), vObject.getSurveryDefDetStatusNt(), vObject.getSurveryDefDetStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doUpdateAppr(SurveyDefinitionDetailsVb vObject){
		String query = "Update SURVEY_DEFINITION_DET Set  DEF_SEQUENCE = ?, SDD_STATUS = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND QUESTION_ID = ? ";
	Object[] args = {vObject.getDetSeq(), vObject.getSurveryDefDetStatus(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
		vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId(), vObject.getQuestionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(SurveyDefinitionDetailsVb vObject){
		String query = "Delete From SURVEY_DEFINITION_DET Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND QUESTION_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(), vObject.getSurveryDefId(), vObject.getQuestionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(SurveyDefinitionDetailsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getSurveryDefId();
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "QUESTION_ID:" + vObject.getQuestionId();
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
	protected String getAuditString(SurveyDefinitionDetailsVb vObject){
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
		if(vObject.getQuestionId() != null)
			strAudit.append(vObject.getQuestionId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDetSeq() != null)
			strAudit.append(vObject.getDetSeq().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getWeightage() != null)
			strAudit.append(vObject.getWeightage().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getSurveryDefDetStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSurveryDefDetStatus());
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
		serviceName = "SurveyDefinitionDetails";
		serviceDesc = "Survey Definition Details";
		tableName = "SURVEY_DEFINITION_DET";
		childTableName = "SURVEY_DEFINITION_DET";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	
}
