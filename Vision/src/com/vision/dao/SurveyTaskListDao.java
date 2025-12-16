package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.PMTaskListVb;

public class SurveyTaskListDao extends AbstractDao<PMTaskListVb> {
	
	private SurveyEmailScheduleDao surveyEmailScheduleDao;
	
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setCounrty(rs.getString("COUNTRY"));
				pmTaskListVb.setLeBook(rs.getString("LE_BOOK"));
				pmTaskListVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				pmTaskListVb.setDesignation(rs.getString("TITLE"));
				pmTaskListVb.setStaffId(rs.getString("STAFF_ID"));
				pmTaskListVb.setStaffName(rs.getString("STAFF_NAME"));
				pmTaskListVb.setStaffDOJ(rs.getString("DOJ"));
				pmTaskListVb.setPeriodStart(rs.getString("ASSESSMENT_START"));
				pmTaskListVb.setPeriodEnd(rs.getString("ASSESSMENT_END"));
				pmTaskListVb.setStaffDesignation(rs.getString("DESIGNATION"));
				pmTaskListVb.setRoutingSequence(rs.getString("ASSIGNMENT_SEQUENCE"));
				pmTaskListVb.setAppraiserId(rs.getString("STAFF_ID"));
				pmTaskListVb.setAssessmentStatus(rs.getInt("ASSIGNMENT_STATUS"));
				pmTaskListVb.setVisionOUC(rs.getString("VISION_OUC"));
				pmTaskListVb.setVisionOUCDesc(rs.getString("VISION_OUC") +"-"+ rs.getString("VISION_OUC_DESC"));
				pmTaskListVb.setProcessStatus(rs.getInt("SD_STATUS"));
				pmTaskListVb.setMaker(rs.getLong("MAKER"));
				return pmTaskListVb;
			}
		};
		return mapper;
	}
	
	public List<PMTaskListVb> getQueryResults(PMTaskListVb dObj){
		setServiceDefaults();
		List<PMTaskListVb> collTemp = null;
		Vector<Object> params = new Vector<Object>();
		StringBuilder strQueryAppr = new StringBuilder("SELECT KPR.COUNTRY, KPR.LE_BOOK, KPR.DEFINITION_ID, KPD.TITLE, KPD.MAKER,"+
				"KPR.STAFF_ID, Format(KPD.ASSESSMENT_START, 'dd-MM-yyyy') ASSESSMENT_START, Format(KPD.ASSESSMENT_END, 'dd-MM-yyyy') ASSESSMENT_END, "+
				"STF.STAFF_NAME, Format(STF.DATE_OF_EMPLOYMENT,'dd-MM-yyyy') DOJ,"+
				"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=601 AND ALPHA_SUB_TAB=ROLE_CODE) DESIGNATION,"+
				"KPR.ASSIGNMENT_SEQUENCE, KPR.STAFF_ID, " +
				"KPR.ASSIGNMENT_STATUS_NT, KPR.ASSIGNMENT_STATUS,"+
				"KPD.VISION_OUC, (SELECT OUC_SHORT_DESC FROM OUC_CODES WHERE VISION_OUC=KPD.VISION_OUC) VISION_OUC_DESC, "+
				"KPD.SD_STATUS "+
				"FROM SURVEY_ASSIGNMENT_DET KPR, SURVEY_DEFINITIONS KPD, STAFF_ID STF WHERE KPR.COUNTRY = KPD.COUNTRY  "+
				"AND KPR.LE_BOOK = KPD.LE_BOOK AND KPR.DEFINITION_ID = KPD.DEFINITION_ID "+
				"AND STF.COUNTRY=KPR.COUNTRY AND STF.LE_BOOK=KPR.LE_BOOK AND STF.STAFF_ID=KPR.STAFF_ID AND KPD.SURVEY_DEFINITION_STATUS = 0  "+
				"AND KPR.SURVEY_ASSIGNMENT_STATUS=0 AND KPD.SD_STATUS IN (1,2,4) ");
		try{
			if (ValidationUtil.isValid(dObj.getCounrty()))
			{
				params.addElement(dObj.getCounrty());
				strQueryAppr.append(" AND KPR.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strQueryAppr.append(" AND KPR.LE_BOOK = ? ");
			}
			/*if (ValidationUtil.isValid(dObj.getVisionOUC()))
			{
				params.addElement(dObj.getVisionOUC());
				strQueryAppr.append(" AND KPD.VISION_OUC = ? ");
			}*/
			if (ValidationUtil.isValid(dObj.getAppraiserId()))
			{
				params.addElement(dObj.getAppraiserId());
				strQueryAppr.append(" AND KPR.STAFF_ID=? ");
			}
			//check if the column [NO_OF_DAYS] should be included in the query
			if (dObj.getAssessmentStatus() != -1)
			{
				params.addElement(dObj.getAssessmentStatus());
				strQueryAppr.append(" AND KPR.ASSIGNMENT_STATUS=? ");
			}
			Object objParams[] =  new Object[params.size()];
			for(int Ctr=0; Ctr < params.size(); Ctr++)
				objParams[Ctr] = (Object) params.elementAt(Ctr);
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<KPIProcessDefinitionDetailsVb> getQueryResultsForAssessment(PMTaskListVb dObj){
		setServiceDefaults();
		List<KPIProcessDefinitionDetailsVb> collTemp = null;
		Vector<Object> params = new Vector<Object>(); 
		StringBuilder strQueryAppr = new StringBuilder("SELECT T1.CATEGORY, T1.CATEGORY_NT, T1.COUNTRY, T1.LE_BOOK, T1.DEF_SEQUENCE, T1.DEFINITION_ID, "+
			" T1.STAFF_ID, T1.QUESTION_ID, T1.INPUT_TYPE, T1.RATING_TEMPLATE_ID, T1.MAX_VALUE, T1.TITLE, "+
			" T1.QUESTION, T2.VALUE, T2.TEXT_VALUE, (SELECT KRD.CAPTION FROM KPI_RT_DETAILS  AS KRD"+
			" WHERE KRD.RATING_TEMPLATE_ID = T1.RATING_TEMPLATE_ID AND KRD.VALUE = T2.VALUE ) AS CAPTION, "+
			" (SELECT NUM_SUB_TAB.NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_SUB_TAB.NUM_TAB = T1.CATEGORY_NT "+
			" AND NUM_SUB_TAB.NUM_SUB_TAB = T1.CATEGORY ) AS CATAGORY_DESCRIPTION FROM "+
			" (SELECT SQD.CATEGORY, SQD.CATEGORY_NT, SDD.COUNTRY, SDD.LE_BOOK, SDD.DEF_SEQUENCE, SDD.DEFINITION_ID, "+
			" SAD.STAFF_ID, SDD.QUESTION_ID, SQD.INPUT_TYPE, SQD.RATING_TEMPLATE_ID, (SELECT max(KRTD.VALUE) AS expr"+
			" FROM KPI_RT_DETAILS  AS KRTD WHERE KRTD.RATING_TEMPLATE_ID = SQD.RATING_TEMPLATE_ID ) AS MAX_VALUE, "+
			" SD.TITLE, (SELECT SURVEY_QUESTIONS_DEF.QUESTION FROM SURVEY_QUESTIONS_DEF WHERE SURVEY_QUESTIONS_DEF.COUNTRY = SDD.COUNTRY AND "+
			" SURVEY_QUESTIONS_DEF.LE_BOOK = SDD.LE_BOOK AND SURVEY_QUESTIONS_DEF.QUESTION_ID = SDD.QUESTION_ID ) AS QUESTION"+
			" FROM SURVEY_QUESTIONS_DEF  AS SQD, SURVEY_ASSIGNMENT_DET  AS SAD, SURVEY_DEFINITIONS  AS SD, SURVEY_DEFINITION_DET  AS SDD"+
			" WHERE SDD.DEFINITION_ID = SAD.DEFINITION_ID AND SDD.COUNTRY = SAD.COUNTRY AND SDD.LE_BOOK = SAD.LE_BOOK AND SQD.QUESTION_ID = SDD.QUESTION_ID AND "+
			" SQD.COUNTRY = SDD.COUNTRY AND SQD.LE_BOOK = SDD.LE_BOOK AND SD.COUNTRY = SDD.COUNTRY AND SDD.SDD_STATUS = 0 AND "+
			" SD.COUNTRY = SDD.COUNTRY AND SD.LE_BOOK = SDD.LE_BOOK AND SD.DEFINITION_ID = SDD.DEFINITION_ID AND SD.COUNTRY = ? AND "+
			" SD.LE_BOOK = ? AND SAD.STAFF_ID = ? AND SD.DEFINITION_ID = ? )  AS T1 LEFT OUTER JOIN SURVEY_RESULTS_DET  AS T2 "+
			" ON T1.COUNTRY = T2.COUNTRY AND T1.LE_BOOK = T2.LE_BOOK AND T1.DEFINITION_ID = T2.DEFINITION_ID AND T1.STAFF_ID = T2.STAFF_ID AND "+
			" T1.QUESTION_ID = T2.QUESTION_ID ORDER BY 1, T1.DEF_SEQUENCE ");
		try{
			params.addElement(dObj.getCounrty());
			params.addElement(dObj.getLeBook());
			params.addElement(dObj.getStaffId());
			params.addElement(dObj.getDefinitionId());
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					KPIProcessDefinitionDetailsVb definitionDetailsVb = new KPIProcessDefinitionDetailsVb();
					definitionDetailsVb.setKpiId(rs.getString("QUESTION_ID"));
					definitionDetailsVb.setKpiRatingTemplateId(rs.getString("RATING_TEMPLATE_ID"));
					definitionDetailsVb.setStaffId(rs.getString("STAFF_ID"));
					definitionDetailsVb.setKpiProcessDefSequence(rs.getString("DEF_SEQUENCE"));
					definitionDetailsVb.setKpiIdDesc(rs.getString("QUESTION"));
					definitionDetailsVb.setKpiVersionId(rs.getString("TITLE"));
					if(rs.getString("INPUT_TYPE")!=null){
						if("1".equalsIgnoreCase(rs.getString("INPUT_TYPE"))){
							definitionDetailsVb.setKpiType("QT");
						}else{
							definitionDetailsVb.setKpiType("QL");
						}
					}
					definitionDetailsVb.setWeightage(rs.getString("MAX_VALUE"));
					if("QT".equalsIgnoreCase(definitionDetailsVb.getKpiType())){
						definitionDetailsVb.setScore(rs.getString("TEXT_VALUE"));	
					}else{
						definitionDetailsVb.setScore(rs.getString("VALUE"));
					}
					definitionDetailsVb.setCategory(rs.getInt("CATEGORY"));
					definitionDetailsVb.setCategoryDesc(rs.getString("CATAGORY_DESCRIPTION"));
					return definitionDetailsVb;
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
	
	public PMTaskListVb getAssesserResults(PMTaskListVb vObject){
		String query = "SELECT C.FINAL_SCORE, C.COMMENTS FROM " +
				"SURVEY_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? " +
				"AND C.STAFF_ID= ? ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setFinalScore(rs.getString("FINAL_SCORE"));
				pmTaskListVb.setComments(rs.getString("COMMENTS"));
				return pmTaskListVb;
			}
		};
		Object objParams[] =  new Object[4];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getStaffId();
		List<PMTaskListVb> result = getJdbcTemplate().query(query,objParams,mapper);
		if(result != null && !result.isEmpty()){
			vObject.setFinalScore(result.get(0).getFinalScore());
			vObject.setComments(result.get(0).getComments());
			return vObject;
		}else{
			return null;
		}
	}
	public int getCountOfKpiProcessResults(PMTaskListVb vObject){
		String query = "SELECT COUNT(1)  FROM SURVEY_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? " +
				"AND C.STAFF_ID= ? ";
		Object objParams[] =  new Object[4];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getStaffId();
		return getJdbcTemplate().queryForInt(query,objParams);
	}
	private int updateProcessResults(PMTaskListVb vObject){
		String query = "UPDATE SURVEY_RESULTS SET FINAL_SCORE = ?,COMMENTS = ? WHERE COUNTRY =? AND LE_BOOK =? AND DEFINITION_ID =? AND STAFF_ID=? ";
		Object[] args = {vObject.getFinalScore(),vObject.getComments(),vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getStaffId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int doInsertionProcessResult(PMTaskListVb vObject){
		String query = "Insert Into SURVEY_RESULTS (COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID,FINAL_SCORE,COMMENTS,SR_STATUS_NT," +
				"SR_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), 
				vObject.getStaffId(),vObject.getFinalScore(),vObject.getComments(),vObject.getProcessStatusNt(), vObject.getProcessStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	private int doInsertionProcessResultDetails(PMTaskListVb vObject, KPIProcessDefinitionDetailsVb vObjectDetails){
		String query = "Insert Into SURVEY_RESULTS_DET(COUNTRY, LE_BOOK, DEFINITION_ID, STAFF_ID, QUESTION_ID, VALUE," +
				" TEXT_VALUE, SRD_STATUS_NT, SRD_STATUS," +
				" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(),  
				vObject.getStaffId(), vObjectDetails.getKpiId(), vObjectDetails.getScore(),
				vObjectDetails.getDisplayTarget(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	private int deleteProcessResultDetails(PMTaskListVb vObject){
		String query = "DELETE FROM SURVEY_RESULTS_DET WHERE COUNTRY =? AND LE_BOOK =? AND DEFINITION_ID =? AND STAFF_ID=? ";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getStaffId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int updateKpiRouting(PMTaskListVb vObject){
		String query = "update SURVEY_ASSIGNMENT_DET set ASSIGNMENT_STATUS = ?,DATE_LAST_MODIFIED= GetDate(), " +
				"COMPLETION_DATE = (CASE WHEN 3 = ? THEN  GetDate() ELSE  NULL END ) " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND STAFF_ID = ? ";
		Object[] args = {vObject.getAssessmentStatus(), vObject.getAssessmentStatus(), vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getStaffId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int updateKpiProcessDef(PMTaskListVb vObject){
		String query = "UPDATE SURVEY_DEFINITIONS SET SD_STATUS = ?,DATE_LAST_MODIFIED= GetDate() " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID =? ";
		Object[] args = {vObject.getProcessStatus(), vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId()};  
		return getJdbcTemplate().update(query,args);
	}
	private long countOfRoutingByCompletedStatus(PMTaskListVb vObject){
		String query =  "SELECT COUNT(1) FROM SURVEY_ASSIGNMENT_DET KR WHERE KR.COUNTRY = ? AND KR.LE_BOOK = ? " +
				" AND KR.DEFINITION_ID = ? AND KR.ASSIGNMENT_STATUS <>3 AND SURVEY_ASSIGNMENT_STATUS= 0 ";
		Object[] args = {vObject.getCounrty(), vObject.getLeBook(), vObject.getDefinitionId()};  
		return getJdbcTemplate().queryForLong(query,args);
	}
	private String getStaffIdByVisoinId(String maker){
		String query = "SELECT STAFF_ID FROM VISION_USERS WHERE VISION_ID = ?";
		Object[] args = {maker};  
		return (String) getJdbcTemplate().queryForObject(query,args,String.class);
	}
	private Integer getIntervel(){
		String query = "SELECT CONVERT(VARCHAR,(ISNULL(VALUE,24))) FROM VISION_VARIABLES WHERE VARIABLE = 'SURVEY_EMAIL_INTERVAL_IN_HR'";
		return (Integer) getJdbcTemplate().queryForObject(query,Integer.class);
	}
	@Transactional
	public ExceptionCode saveOrUpdate(PMTaskListVb vObject, List<KPIProcessDefinitionDetailsVb> vObjectDetails) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		String maker = ""+vObject.getMaker();
		setServiceDefaults();
		try {
			vObject.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			// Save the Results to the SURVEY_RESULTS, SURVEY_RESULTS_DET, KPI_APPRAISER_RESULTS
			if(getCountOfKpiProcessResults(vObject) <=0){
				//Insert
				retVal = doInsertionProcessResult(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}else{
				updateProcessResults(vObject);
			}
			//Delete all the Report Fields before Insert
			deleteProcessResultDetails(vObject);
			for(KPIProcessDefinitionDetailsVb detailVb : vObjectDetails){
				if(detailVb.isNewRecord()){continue;}
				detailVb.setMaker(vObject.getVerifier());
				detailVb.setVerifier(vObject.getVerifier());
				if("QT".equalsIgnoreCase(detailVb.getKpiType())){
					detailVb.setDisplayTarget(detailVb.getScore());
					detailVb.setScore("");
				}
				retVal = doInsertionProcessResultDetails(vObject, detailVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			//Update SURVEY_ASSIGNMENT_DET COMPLETION_DATE if the assessment_status is 3
			retVal = updateKpiRouting(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//Update SD_STATUS in SURVEY_DEFINITIONS
			int status = countOfRoutingByCompletedStatus(vObject) >0 ? 2 : 3;
			vObject.setProcessStatus(status);
			retVal = updateKpiProcessDef(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//If the assessment status is 3(Closed) then email to the Appraisee
			if(status == 3){
				String staffId = getStaffIdByVisoinId(maker);
				insertEmailSchedule(vObject, 3, vObject.getAppraiserId(), staffId, false);
			}else if(vObject.getAssessmentStatus() == 2){
				//If user saved the survey and is inprogress insert for a reminder with +1 date
				insertEmailSchedule(vObject, 2, vObject.getAppraiserId(), vObject.getAppraiserId(), false);
			}else if(vObject.getAssessmentStatus() == 3){
				//If user compeleted the survey then delete from table 
				insertEmailSchedule(vObject, 3, vObject.getAppraiserId(), vObject.getAppraiserId(), true);
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Modify.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private void insertEmailSchedule(PMTaskListVb vObject, int status,String appraiseStaffId, String staffId, boolean deleteOnly){
		KPIEmailScheduleVb kpiEmailScheduleVb = new KPIEmailScheduleVb();
		kpiEmailScheduleVb.setCountry(vObject.getCounrty());
		kpiEmailScheduleVb.setLeBook(vObject.getLeBook());
		kpiEmailScheduleVb.setKpiProcessDefId(vObject.getDefinitionId());
		kpiEmailScheduleVb.setKpiVersionId(vObject.getVersionId());
		kpiEmailScheduleVb.setAppraiserStaffId(appraiseStaffId);
		kpiEmailScheduleVb.setStaffId(staffId);
		String systemDate = getSystemDate();
		if(status == 2){
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
			try {
				Integer reminderTime = getIntervel();
				Date dt = sdf.parse(systemDate);
				Calendar cl = sdf.getCalendar();
				cl.setTime(dt);
				cl.add(Calendar.HOUR_OF_DAY, reminderTime);
				systemDate = sdf.format(cl.getTime());
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		kpiEmailScheduleVb.setScheduleDate(systemDate);
		kpiEmailScheduleVb.setProcessStatus(status);
		getSurveyEmailScheduleDao().deleteSurveyEmailRecord(kpiEmailScheduleVb);
		if(!deleteOnly)
			getSurveyEmailScheduleDao().insertionRecord(kpiEmailScheduleVb);
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "SurveyTaskList";
		serviceDesc = "Survey Task List";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}


	public SurveyEmailScheduleDao getSurveyEmailScheduleDao() {
		return surveyEmailScheduleDao;
	}

	public void setSurveyEmailScheduleDao(
			SurveyEmailScheduleDao surveyEmailScheduleDao) {
		this.surveyEmailScheduleDao = surveyEmailScheduleDao;
	}
}
