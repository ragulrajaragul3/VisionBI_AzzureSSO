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
import com.vision.vb.SurveyDefinitionsVb;

public class SurveyDefinitionsDao extends AbstractDao<SurveyDefinitionsVb> {
	
	
	protected RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyDefinitionsVb surveyDefinitionsVb = new SurveyDefinitionsVb();
				surveyDefinitionsVb.setCountry(rs.getString("COUNTRY"));
				surveyDefinitionsVb.setLeBook(rs.getString("LE_BOOK"));
				surveyDefinitionsVb.setQuestionId(rs.getString("QUESTION_ID"));
				surveyDefinitionsVb.setQuestionIdDesc(rs.getString("QUESTION"));
				surveyDefinitionsVb.setType(rs.getString("INPUT_TYPE"));
				surveyDefinitionsVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
				surveyDefinitionsVb.setCategoryNt(rs.getInt("CATEGORY_NT"));
				surveyDefinitionsVb.setCategory(rs.getInt("CATEGORY"));
				surveyDefinitionsVb.setSqdStatusNt(rs.getInt("SQD_STATUS_NT"));
				surveyDefinitionsVb.setSqdStatus(rs.getInt("SQD_STATUS"));
				surveyDefinitionsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				surveyDefinitionsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				surveyDefinitionsVb.setMaker(rs.getLong("MAKER"));
				surveyDefinitionsVb.setVerifier(rs.getLong("VERIFIER"));
				surveyDefinitionsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				surveyDefinitionsVb.setDateCreation(rs.getString("DATE_CREATION"));
				surveyDefinitionsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return surveyDefinitionsVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyDefinitionsVb surveyDefinitionsVb = new SurveyDefinitionsVb();
				surveyDefinitionsVb.setCountry(rs.getString("COUNTRY"));
				surveyDefinitionsVb.setLeBook(rs.getString("LE_BOOK"));
				surveyDefinitionsVb.setQuestionId(rs.getString("QUESTION_ID"));
				surveyDefinitionsVb.setQuestionIdDesc(rs.getString("QUESTION"));
				surveyDefinitionsVb.setType(rs.getString("INPUT_TYPE"));
				if(rs.getString("RATING_TEMPLATE_ID")!=null){
					surveyDefinitionsVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));	
				}else{
					surveyDefinitionsVb.setTemplateId("");
				}
				if(rs.getString("RATING_TEMPLATE_DESCRIPTION")!=null){
					surveyDefinitionsVb.setTemplateDesc(rs.getString("RATING_TEMPLATE_DESCRIPTION"));	
				}else{
					surveyDefinitionsVb.setTemplateDesc("");
				}
				surveyDefinitionsVb.setCategoryNt(rs.getInt("CATEGORY_NT"));
				surveyDefinitionsVb.setCategory(rs.getInt("CATEGORY"));
				surveyDefinitionsVb.setSqdStatusNt(rs.getInt("SQD_STATUS_NT"));
				surveyDefinitionsVb.setSqdStatus(rs.getInt("SQD_STATUS"));
				surveyDefinitionsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				surveyDefinitionsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				surveyDefinitionsVb.setMaker(rs.getLong("MAKER"));
				surveyDefinitionsVb.setVerifier(rs.getLong("VERIFIER"));
				surveyDefinitionsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				surveyDefinitionsVb.setDateCreation(rs.getString("DATE_CREATION"));
				surveyDefinitionsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return surveyDefinitionsVb;
			}
		};
		return mapper;
	}
	
	
	public List<SurveyDefinitionsVb> getQueryPopupResults(SurveyDefinitionsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.QUESTION_ID ," +
				"TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.QUESTION,TAppr.INPUT_TYPE,"+
				"TAppr.RATING_TEMPLATE_ID,TAppr.CATEGORY_NT, TAppr.CATEGORY,"+
				" TAppr.SQD_STATUS_NT,TAppr.SQD_STATUS," +
				"TAppr.MAKER,TAppr.VERIFIER,TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.INTERNAL_STATUS" +
				" From SURVEY_QUESTIONS_DEF TAppr");
		String strWhereNotExists = new String("Not Exists (Select 'X' From SURVEY_QUESTIONS_DEF_PEND TPend Where TPend.QUESTION_ID  = TAppr.QUESTION_ID  AND TPend.COUNTRY=TAppr.COUNTRY AND TPend.LE_BOOK=TAppr.LE_BOOK)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.QUESTION_ID ," +
				"TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.QUESTION,TPend.INPUT_TYPE,"+
				"TPend.RATING_TEMPLATE_ID,TPend.CATEGORY_NT, TPend.CATEGORY,"+
				"TPend.SQD_STATUS_NT, TPend.SQD_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From SURVEY_QUESTIONS_DEF_PEND TPend ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getQuestionId())){
				params.addElement("%" + dObj.getQuestionId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.QUESTION_ID ) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.QUESTION_ID ) LIKE ?", strBufPending);
			} 
			if (ValidationUtil.isValid(dObj.getQuestionIdDesc())){
				params.addElement("%" + dObj.getQuestionIdDesc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.QUESTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.QUESTION) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getType()) && !"-1".equalsIgnoreCase(dObj.getType()))
			{
				params.addElement( dObj.getType());
				CommonUtils.addToQuery("TAppr.INPUT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INPUT_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTemplateId())){
				params.addElement("%" + dObj.getTemplateId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.RATING_TEMPLATE_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RATING_TEMPLATE_ID) LIKE ?", strBufPending);
			}
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getSqdStatus() != -1){
				params.addElement(new Integer(dObj.getSqdStatus()));
				CommonUtils.addToQuery("TAppr.SQD_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SQD_STATUS = ?", strBufPending);
			}
			if (dObj.getCategory() != -1){
				params.addElement(new Integer(dObj.getCategory()));
				CommonUtils.addToQuery("TAppr.CATEGORY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CATEGORY = ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy=" Order By QUESTION_ID  ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params,getQueryPopupMapper());
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<SurveyDefinitionsVb> getQueryResults(SurveyDefinitionsVb dObj, int intStatus){
		setServiceDefaults();
		List<SurveyDefinitionsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.QUESTION_ID ," +
				"TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.QUESTION,TAppr.INPUT_TYPE,"+
				"TAppr.RATING_TEMPLATE_ID,(Select DESCRIPTION from KPI_RATING_TEMPLATE where RATING_TEMPLATE_ID = TAppr.RATING_TEMPLATE_ID ) AS RATING_TEMPLATE_DESCRIPTION ,"+
				"TAppr.CATEGORY, TAppr.CATEGORY_NT, TAppr.SQD_STATUS_NT, TAppr.SQD_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From SURVEY_QUESTIONS_DEF TAppr " + 
				"Where TAppr.QUESTION_ID  = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ?");
			String strQueryPend = new String("Select TPend.QUESTION_ID ," +
				"TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.QUESTION,TPend.INPUT_TYPE,"+
				"TPend.RATING_TEMPLATE_ID,(Select DESCRIPTION from KPI_RATING_TEMPLATE where RATING_TEMPLATE_ID = TPend.RATING_TEMPLATE_ID ) AS RATING_TEMPLATE_DESCRIPTION, "+
				"TPend.CATEGORY, TPend.CATEGORY_NT, TPend.SQD_STATUS_NT, TPend.SQD_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From SURVEY_QUESTIONS_DEF_PEND TPend " + 
				"Where TPend.QUESTION_ID  = ? AND TPend.COUNTRY = ? AND TPend.LE_BOOK = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getQuestionId());
		objParams[1] = new String(dObj.getCountry());
		objParams[2] = new String(dObj.getLeBook());
		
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
	protected List<SurveyDefinitionsVb> selectApprovedRecord(SurveyDefinitionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<SurveyDefinitionsVb> doSelectPendingRecord(SurveyDefinitionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(SurveyDefinitionsVb records){return records.getSqdStatus();}
	@Override
	protected void setStatus(SurveyDefinitionsVb vObject,int status){vObject.setSqdStatus(status);}
	@Override
	protected int doInsertionAppr(SurveyDefinitionsVb vObject){
		String query = "Insert Into SURVEY_QUESTIONS_DEF(QUESTION_ID ,COUNTRY,LE_BOOK,QUESTION,INPUT_TYPE,"+
		    "RATING_TEMPLATE_ID, CATEGORY, CATEGORY_NT,  "+
			"SQD_STATUS_NT, SQD_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook(),vObject.getQuestionIdDesc(),
			vObject.getType(), vObject.getTemplateId(), vObject.getCategory(), vObject.getCategoryNt(),
			vObject.getSqdStatusNt(),vObject.getSqdStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(SurveyDefinitionsVb vObject){
		String query = "Insert Into SURVEY_QUESTIONS_DEF_PEND(QUESTION_ID ,COUNTRY,LE_BOOK,QUESTION,INPUT_TYPE,"+
		    "RATING_TEMPLATE_ID, CATEGORY, CATEGORY_NT,"+
			"SQD_STATUS_NT, SQD_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook(),vObject.getQuestionIdDesc(),
				vObject.getType(), vObject.getTemplateId(), vObject.getCategory(), vObject.getCategoryNt(), 
				vObject.getSqdStatusNt(),vObject.getSqdStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()}; 
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(SurveyDefinitionsVb vObject){
		String query = "Insert Into SURVEY_QUESTIONS_DEF_PEND(QUESTION_ID ,COUNTRY,LE_BOOK,QUESTION,INPUT_TYPE,"+
	    "RATING_TEMPLATE_ID, CATEGORY, CATEGORY_NT,"+
		"SQD_STATUS_NT, SQD_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION)  "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook(),vObject.getQuestionIdDesc(),
				vObject.getType(), vObject.getTemplateId(),  vObject.getCategory(), vObject.getCategoryNt(),
				vObject.getSqdStatusNt(),vObject.getSqdStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(SurveyDefinitionsVb vObject){
		String query = "Update SURVEY_QUESTIONS_DEF Set QUESTION = ?, INPUT_TYPE = ?, "+
			"RATING_TEMPLATE_ID = ?, CATEGORY = ?,  "+
		    " SQD_STATUS = ?, "+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate() Where QUESTION_ID  = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getQuestionIdDesc(),vObject.getType(),
				vObject.getTemplateId(), vObject.getCategory(), 
				vObject.getSqdStatus(),
			    vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			    vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(SurveyDefinitionsVb vObject){
		String query = "Update SURVEY_QUESTIONS_DEF_PEND Set QUESTION = ?, INPUT_TYPE = ?, "+
		"RATING_TEMPLATE_ID = ?, CATEGORY = ?,"+
	    " SQD_STATUS = ?, "+
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate() Where QUESTION_ID  = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getQuestionIdDesc(),vObject.getType(),
				vObject.getTemplateId(), vObject.getCategory(), 
				vObject.getSqdStatus(),
			    vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),
			    vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(SurveyDefinitionsVb vObject){
		String query = "Delete From SURVEY_QUESTIONS_DEF Where QUESTION_ID  = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(SurveyDefinitionsVb vObject){
		String query = "Delete From SURVEY_QUESTIONS_DEF_PEND Where QUESTION_ID  = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getQuestionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(SurveyDefinitionsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",QUESTION_ID :" + vObject.getQuestionId();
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
	protected String getAuditString(SurveyDefinitionsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
		if(vObject.getCountry() != null && !vObject.getCountry().equalsIgnoreCase(""))
		strAudit.append(vObject.getCountry().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getLeBook() != null && !vObject.getLeBook().equalsIgnoreCase(""))
		strAudit.append(vObject.getLeBook().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getQuestionId() != null && !vObject.getQuestionId().equalsIgnoreCase(""))
		strAudit.append(vObject.getQuestionId().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getQuestionIdDesc() != null && !vObject.getQuestionIdDesc().equalsIgnoreCase(""))
		strAudit.append(vObject.getQuestionIdDesc().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getType() != null && !vObject.getType().equalsIgnoreCase(""))
		strAudit.append(vObject.getType().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getTemplateId() != null && !vObject.getTemplateId().equalsIgnoreCase(""))
		strAudit.append(vObject.getTemplateId().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getCategory());
		strAudit.append("!|#");
		strAudit.append(vObject.getSqdStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSqdStatus());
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
		serviceName = "SurveyDefinitions";
		serviceDesc = CommonUtils.getResourceManger().getString("surveyDefinitions");
		tableName = "SURVEY_QUESTIONS_DEF";
		childTableName = "SURVEY_QUESTIONS_DEF";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}