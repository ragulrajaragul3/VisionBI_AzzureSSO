package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.SurveyStatusReportVb;

public class SurveyStatusReportDao extends AbstractDao<SurveyStatusReportVb> {
	
	protected RowMapper getQueryResultsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb();
				surveyStatusReportVb.setCountry(rs.getString("COUNTRY"));
				surveyStatusReportVb.setLeBook(rs.getString("LE_BOOK"));
				surveyStatusReportVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				surveyStatusReportVb.setDefinitionDesc(rs.getString("TITLE"));
				surveyStatusReportVb.setValidityStart(rs.getString("START_DATE"));
				surveyStatusReportVb.setValidityEnd(rs.getString("END_DATE"));
				surveyStatusReportVb.setStaffId(rs.getString("STAFF_ID"));
				surveyStatusReportVb.setStaffIdName(rs.getString("STAFF_NAME"));
				surveyStatusReportVb.setDoj(rs.getString("DOJ"));
				if(ValidationUtil.isValid(rs.getString("DESIGNATION"))){
					surveyStatusReportVb.setDesignation(rs.getString("DESIGNATION"));
				}else{
					surveyStatusReportVb.setDesignation("");
				}
				
				surveyStatusReportVb.setVisionOuc(rs.getString("VISION_OUC"));
				surveyStatusReportVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
				surveyStatusReportVb.setAssignmentStatusNt(rs.getInt("ASSIGNMENT_STATUS_NT"));
				surveyStatusReportVb.setAssignmentStatus(rs.getInt("ASSIGNMENT_STATUS"));
				surveyStatusReportVb.setProcessStatusNt(rs.getInt("SD_STATUS_NT"));
				surveyStatusReportVb.setProcessStatus(rs.getInt("SD_STATUS"));
				surveyStatusReportVb.setFinalScore(rs.getString("FINAL_SCORE"));
				return surveyStatusReportVb;
			}
		};
		return mapper;
	}
	protected RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb();
				surveyStatusReportVb.setCountry(rs.getString("COUNTRY"));
				surveyStatusReportVb.setLeBook(rs.getString("LE_BOOK"));
				surveyStatusReportVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				surveyStatusReportVb.setDefinitionDesc(rs.getString("TITLE"));
				surveyStatusReportVb.setProcessStatusNt(rs.getInt("SD_STATUS_NT"));
				surveyStatusReportVb.setProcessStatus(rs.getInt("SD_STATUS"));
				
				return surveyStatusReportVb;
			}
		};
		return mapper;
	}
	protected RowMapper getRecommendationViewMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb();
				surveyStatusReportVb.setFinalScore(rs.getString("FINAL_SCORE"));
				surveyStatusReportVb.setComments(rs.getString("COMMENTS"));
				return surveyStatusReportVb;
			}
		};
		return mapper;
	}
	@Override
	public List<SurveyStatusReportVb> getQueryPopupResults(SurveyStatusReportVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.DEFINITION_ID,TAppr.TITLE,TAppr.SD_STATUS_NT,TAppr.SD_STATUS FROM SURVEY_DEFINITIONS TAppr");
		String strWhereNotExists = new String("Not Exists (Select 'X' From SURVEY_DEFINITIONS TPend Where TPend.DEFINITION_ID = TAppr.DEFINITION_ID AND TPend.COUNTRY=TAppr.COUNTRY AND TPend.LE_BOOK=TAppr.LE_BOOK)");
		StringBuffer strBufPending = new StringBuffer("SELECT TPend.COUNTRY,TPend.LE_BOOK,TPend.DEFINITION_ID,TPend.TITLE,TPend.SD_STATUS_NT,TPend.SD_STATUS FROM SURVEY_DEFINITIONS TPend");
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
			if (ValidationUtil.isValid(dObj.getDefinitionId())){
				params.addElement("%" + dObj.getDefinitionId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DEFINITION_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEFINITION_ID) LIKE ?", strBufPending);
			} 
			if(ValidationUtil.isValid(dObj.getVisionOuc())){
				params.addElement( dObj.getVisionOuc().toUpperCase());
				CommonUtils.addToQuery("TAppr.VISION_OUC = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC = ?", strBufPending);
			}
			if (dObj.getProcessStatus() != -1){
				params.addElement(new Integer(dObj.getProcessStatus()));
				CommonUtils.addToQuery("TAppr.SD_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SD_STATUS = ?", strBufPending);
			}
			String orderBy = " Order By DEFINITION_ID ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<SurveyStatusReportVb> getQueryResults(SurveyStatusReportVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove  = new StringBuffer("SELECT A.COUNTRY, A.LE_BOOK, A.VISION_OUC, A.VISION_OUC_DESC, A.DEFINITION_ID, A.TITLE, "+
				" A.START_DATE, A.END_DATE, A.STAFF_ID, A.STAFF_NAME, A.DOJ, A.DESIGNATION, A.ASSIGNMENT_STATUS_NT, A.ASSIGNMENT_STATUS, "+
				" A.SD_STATUS_NT, A.SD_STATUS, RTRIM(LTRIM(FORMAT(b.FINAL_SCORE, 'N2'))) AS FINAL_SCORE"+
				" FROM (SELECT A.COUNTRY, A.LE_BOOK, A.VISION_OUC, (SELECT OUC_CODES.OUC_DESCRIPTION FROM OUC_CODES"+
				" WHERE OUC_CODES.VISION_OUC = A.VISION_OUC ) AS VISION_OUC_DESC, A.DEFINITION_ID, A.TITLE AS TITLE,"+ 
				" CONVERT(varchar(max), A.ASSESSMENT_START, 105) AS START_DATE, CONVERT(varchar(max), A.ASSESSMENT_END, 105) AS END_DATE, "+
				" B.STAFF_ID, STF.STAFF_NAME, CONVERT(varchar(max), STF.DATE_OF_EMPLOYMENT, 105) AS DOJ, (SELECT ALPHA_SUB_TAB.ALPHA_SUBTAB_DESCRIPTION"+
				" FROM ALPHA_SUB_TAB WHERE ALPHA_SUB_TAB.ALPHA_SUB_TAB = STF.ROLE_CODE AND ALPHA_SUB_TAB.ALPHA_TAB = STF.ROLE_CODE_AT"+
				" ) AS DESIGNATION, B.ASSIGNMENT_STATUS_NT, B.ASSIGNMENT_STATUS, A.SD_STATUS_NT, A.SD_STATUS FROM SURVEY_DEFINITIONS  AS A, "+
				" STAFF_ID  AS STF, SURVEY_ASSIGNMENT_DET  AS B WHERE STF.COUNTRY = B.COUNTRY AND STF.LE_BOOK = B.LE_BOOK AND STF.STAFF_ID = B.STAFF_ID AND "+
				" B.DEFINITION_ID = A.DEFINITION_ID AND B.COUNTRY = A.COUNTRY AND B.LE_BOOK = A.LE_BOOK AND B.SURVEY_ASSIGNMENT_STATUS = 0 AND "+
				" A.SURVEY_DEFINITION_STATUS = 0 )  AS A LEFT OUTER JOIN SURVEY_RESULTS  AS b ON A.COUNTRY = b.COUNTRY AND "+
				" A.LE_BOOK = b.LE_BOOK AND A.DEFINITION_ID = b.DEFINITION_ID AND A.STAFF_ID = b.STAFF_ID");
		
		try{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				strBufApprove.append(" WHERE A.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strBufApprove.append(" AND A.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getDefinitionId()))
			{
				params.addElement(dObj.getDefinitionId());
				strBufApprove.append(" AND A.DEFINITION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement(dObj.getVisionOuc());
				strBufApprove.append(" AND A.VISION_OUC = ? ");
			}
			String orderBy = " Order By STAFF_ID";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getQueryResultsMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<SurveyStatusReportVb> getQueryResultForRecommendation(SurveyStatusReportVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("select RTRIM(LTRIM(format(C.FINAL_SCORE,'N2'))) FINAL_SCORE," +
										"C.COMMENTS  FROM SURVEY_RESULTS C ");

		try{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				strBufApprove.append("WHERE C.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strBufApprove.append("AND C.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getDefinitionId())){
				params.addElement(dObj.getDefinitionId());
				strBufApprove.append("AND C.DEFINITION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				strBufApprove.append("AND C.STAFF_ID = ? ");
			}
			String orderBy = " ORDER BY FINAL_SCORE ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getRecommendationViewMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			return null;
		}
	}
	public String getFinalScore(SurveyStatusReportVb dobj){
		StringBuffer strBufApprove = new StringBuffer("SELECT isnull((SELECT RTRIM(LTRIM(FORMAT(avg(C.FINAL_SCORE), 'N2'))) AS FINAL_SCORE "+
			" FROM SURVEY_RESULTS  AS C, SURVEY_ASSIGNMENT_DET  AS A WHERE A.COUNTRY = C.COUNTRY AND "+
			" A.LE_BOOK = C.LE_BOOK AND A.DEFINITION_ID = C.DEFINITION_ID AND A.STAFF_ID = C.STAFF_ID AND "+
			" C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? AND A.ASSIGNMENT_STATUS = 3 GROUP BY"+ 
			" C.COUNTRY, C.LE_BOOK, C.DEFINITION_ID ), NULL) AS FINAL_SCORE ");
		String args[] = {dobj.getCountry(), dobj.getLeBook(), dobj.getDefinitionId()};
		return (String)getJdbcTemplate().queryForObject(strBufApprove.toString(), args, String.class);
	}
	public List<SurveyStatusReportVb> getQueryResultForRating(SurveyStatusReportVb dObj, int intStatus){
		setServiceDefaults();
		List<SurveyStatusReportVb> collTemp = null;
		Vector<Object> params = new Vector<Object>(); 
		StringBuilder strQueryAppr = new StringBuilder("SELECT T1.CATEGORY, T1.CATEGORY_NT, T1.COUNTRY, T1.LE_BOOK, T1.DEF_SEQUENCE, T1.DEFINITION_ID, "+
			" T1.STAFF_ID, T1.QUESTION_ID, T1.INPUT_TYPE, T1.RATING_TEMPLATE_ID, T1.MAX_VALUE, T1.TITLE, "+
			" T1.QUESTION, CASE WHEN T1.INPUT_TYPE = 2 THEN RTRIM(LTRIM(FORMAT(T2.VALUE, 'N2'))) ELSE T2.TEXT_VALUE"+
			" END AS VALUE, (SELECT KRD.CAPTION FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = T1.RATING_TEMPLATE_ID AND KRD.VALUE = T2.VALUE) AS CAPTION,"+
			" (SELECT NUM_SUB_TAB.NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_SUB_TAB.NUM_TAB = T1.CATEGORY_NT AND NUM_SUB_TAB.NUM_SUB_TAB = T1.CATEGORY) AS CATAGORY_DESCRIPTION"+
			" FROM (SELECT SQD.CATEGORY, SQD.CATEGORY_NT, SDD.COUNTRY, SDD.LE_BOOK, SDD.DEF_SEQUENCE, SDD.DEFINITION_ID, SAD.STAFF_ID, "+
			" SDD.QUESTION_ID, SQD.INPUT_TYPE, SQD.RATING_TEMPLATE_ID, (SELECT max(KRTD.VALUE) AS expr"+
			" FROM KPI_RT_DETAILS  AS KRTD WHERE KRTD.RATING_TEMPLATE_ID = SQD.RATING_TEMPLATE_ID ) AS MAX_VALUE, SD.TITLE, "+
			" (SELECT SURVEY_QUESTIONS_DEF.QUESTION FROM SURVEY_QUESTIONS_DEF WHERE  SURVEY_QUESTIONS_DEF.COUNTRY = SDD.COUNTRY AND "+
			" SURVEY_QUESTIONS_DEF.LE_BOOK = SDD.LE_BOOK AND SURVEY_QUESTIONS_DEF.QUESTION_ID = SDD.QUESTION_ID ) AS QUESTION"+
			" FROM SURVEY_QUESTIONS_DEF  AS SQD, SURVEY_ASSIGNMENT_DET  AS SAD, SURVEY_DEFINITIONS  AS SD, SURVEY_DEFINITION_DET  AS SDD"+
			" WHERE SDD.DEFINITION_ID = SAD.DEFINITION_ID AND SDD.COUNTRY = SAD.COUNTRY AND SDD.LE_BOOK = SAD.LE_BOOK AND "+
			" SQD.QUESTION_ID = SDD.QUESTION_ID AND SQD.COUNTRY = SDD.COUNTRY AND SQD.LE_BOOK = SDD.LE_BOOK AND SD.COUNTRY = SDD.COUNTRY AND "+
			" SDD.SDD_STATUS = 0 AND SD.COUNTRY = SDD.COUNTRY AND SD.LE_BOOK = SDD.LE_BOOK AND SD.DEFINITION_ID = SDD.DEFINITION_ID AND "+
			" SD.COUNTRY = ? AND SD.LE_BOOK = ? AND SAD.STAFF_ID = ? AND SD.DEFINITION_ID = ?)  AS T1 "+
			" LEFT OUTER JOIN SURVEY_RESULTS_DET  AS T2 ON T1.COUNTRY = T2.COUNTRY AND T1.LE_BOOK = T2.LE_BOOK AND T1.DEFINITION_ID = T2.DEFINITION_ID AND "+
			" T1.STAFF_ID = T2.STAFF_ID AND T1.QUESTION_ID = T2.QUESTION_ID ORDER BY 1, T1.DEF_SEQUENCE ");
		try{
			params.addElement(dObj.getCountry());
			params.addElement(dObj.getLeBook());
			params.addElement(dObj.getStaffId());
			params.addElement(dObj.getDefinitionId());
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb();
					surveyStatusReportVb.setCategory(rs.getInt("CATEGORY"));
					surveyStatusReportVb.setCategoryDesc(rs.getString("CATAGORY_DESCRIPTION"));
					surveyStatusReportVb.setSequence(rs.getString("DEF_SEQUENCE"));
					surveyStatusReportVb.setQuestionId(rs.getString("QUESTION_ID"));
					surveyStatusReportVb.setQuestionIdDesc(rs.getString("QUESTION"));
					surveyStatusReportVb.setType(rs.getString("INPUT_TYPE"));
					surveyStatusReportVb.setScore(rs.getString("VALUE"));	
					surveyStatusReportVb.setActual(rs.getString("CAPTION"));
					return surveyStatusReportVb;
				}
			};
		
			Object objParams[] =  new Object[params.size()];
			for(int Ctr=0; Ctr < params.size(); Ctr++)
				objParams[Ctr] = (Object) params.elementAt(Ctr);
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,mapper);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			return null;
		}
	}
}