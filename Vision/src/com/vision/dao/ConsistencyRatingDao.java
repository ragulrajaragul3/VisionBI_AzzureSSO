package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.CommonVb;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessRoutingDetailsVb;
import com.vision.vb.KPIProcessRoutingVb;
import com.vision.vb.PMTaskListVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;

import java.lang.String;

public class ConsistencyRatingDao extends AbstractDao<PMTaskListVb> {
	
	private KPIEmailScheduleDao kpiEmailScheduleDao;
	
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setCounrty(rs.getString("COUNTRY"));
				pmTaskListVb.setLeBook(rs.getString("LE_BOOK"));
				pmTaskListVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				
				if(rs.getString("KPI_VERSION_ID") != null){
					pmTaskListVb.setVersionId(rs.getString("KPI_VERSION_ID"));
				}else{
					pmTaskListVb.setVersionId("");
				}
				pmTaskListVb.setVersionName(rs.getString("VERSION_DESCRIPTION"));
				pmTaskListVb.setStaffId(rs.getString("STAFF_ID"));
				pmTaskListVb.setStaffName(rs.getString("STAFF_NAME"));
				pmTaskListVb.setStaffDOJ(rs.getString("DOJ"));
				pmTaskListVb.setStaffDesignation(rs.getString("DESIGNATION"));
				pmTaskListVb.setPeriodStart(rs.getString("START_DATE"));
				pmTaskListVb.setPeriodEnd(rs.getString("END_DATE"));
				pmTaskListVb.setVisionOUC(rs.getString("VISION_OUC"));
				pmTaskListVb.setVisionOUCDesc(rs.getString("VISION_OUC") +"-"+ rs.getString("VISION_OUC_DESC"));
				pmTaskListVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				return pmTaskListVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperQueryReview(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessRoutingVb kpiProcessRoutingVb = new KPIProcessRoutingVb();
				kpiProcessRoutingVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessRoutingVb.setLeBook(rs.getString("LE_BOOK"));				
				kpiProcessRoutingVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				
				if(rs.getString("KPI_VERSION_ID") != null){
					kpiProcessRoutingVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				}else{
					kpiProcessRoutingVb.setKpiVersionId("");
				}
				kpiProcessRoutingVb.setStaffId(rs.getString("STAFF_ID"));
				kpiProcessRoutingVb.setRoutingSequence(rs.getString("ROUTING_SEQUENCE"));
				kpiProcessRoutingVb.setAppraiserStaffId(rs.getString("APPRAISER_STAFF_ID"));
				kpiProcessRoutingVb.setRouteType(rs.getString("ROUTE_TYPE"));
				kpiProcessRoutingVb.setDbRouteType(rs.getString("ROUTE_TYPE"));
				kpiProcessRoutingVb.setAllowSelfAppraisal(rs.getString("ALLOW_SELF_APPRAISAL"));
				kpiProcessRoutingVb.setAssesstmentStatusNT(rs.getInt("ASSESSTMENT_STATUS_NT"));
				kpiProcessRoutingVb.setAssessmentStatsus(rs.getInt("ASSESSTMENT_STATUS"));
				kpiProcessRoutingVb.setAssessmentEndDate(rs.getString("ASSESSMENT_END_DATE"));
				kpiProcessRoutingVb.setCompletionDate(rs.getString("COMPLETION_DATE"));
				kpiProcessRoutingVb.setRoutingStatusNt(rs.getInt("ROUTING_STATUS_NT"));
				kpiProcessRoutingVb.setRoutingStatus(rs.getInt("ROUTING_STATUS"));
				kpiProcessRoutingVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiProcessRoutingVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiProcessRoutingVb.setMaker(rs.getLong("MAKER"));
				kpiProcessRoutingVb.setVerifier(rs.getLong("VERIFIER"));
				kpiProcessRoutingVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiProcessRoutingVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiProcessRoutingVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiProcessRoutingVb.setAllowAppraiserWeightage(rs.getString("ALLOW_APPRAISER_WEIGHTAGE"));
				kpiProcessRoutingVb.setAppraiserWeightage(rs.getString("APPRAISER_WEIGHTAGE"));
				kpiProcessRoutingVb.setAppraiseReviewComments(rs.getString("APPRAISE_REVIEW_COMMENTS"));
				kpiProcessRoutingVb.setAppriseeReviewStatusNT(rs.getInt("APPRISEE_REVIEW_STATUS_NT"));
				kpiProcessRoutingVb.setAppriseeReviewStatus(rs.getInt("APPRISEE_REVIEW_STATUS"));
				kpiProcessRoutingVb.setParentSequence(rs.getString("PARENT_SEQUENCE"));
				kpiProcessRoutingVb.setAppriseeRejectCount(rs.getInt("APPRISEE_REJECT_COUNT"));
				return kpiProcessRoutingVb;
			}
		};
		return mapper;
	}
	protected RowMapper getVersionDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setVersionId(rs.getString("KPI_VERSION_ID"));
				if(rs.getString("KPI_VERSION_ID") != null){
					pmTaskListVb.setVersionId(rs.getString("KPI_VERSION_ID"));
				}else{
					pmTaskListVb.setVersionId("");
				}
				pmTaskListVb.setVersionName(rs.getString("DESCRIPTION"));
				pmTaskListVb.setPeriodStart(rs.getString("START_DATE"));
				pmTaskListVb.setPeriodEnd(rs.getString("END_DATE"));
				return pmTaskListVb;
			}
		};
		return mapper;
	}
	public List<PMTaskListVb> getKpiVersionDescription(String versionId, VisionUsersVb visionUsersVb)
	{
		List<PMTaskListVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strBufApprove = new String("SELECT KPI_VERSION_ID,DESCRIPTION,Format(START_DATE,'dd-MM-yyyy') START_DATE,Format(END_DATE,'dd-MM-yyyy') END_DATE "+
										"FROM KPI_VERSIONS WHERE KPI_VERSION_ID=? AND COUNTRY = ? AND LE_BOOK = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = versionId;
		objParams[1] = visionUsersVb.getStfcountry();
		objParams[2] = visionUsersVb.getStfleBook();
		
		try
		{
			collTemp = getJdbcTemplate().query(strBufApprove, objParams, getVersionDescMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove.toString()));
			return null;
		}
	}
	public List<PMTaskListVb> getQueryResults(PMTaskListVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove  = new StringBuffer("SELECT KPD.COUNTRY, KPD.LE_BOOK, KPD.DEFINITION_ID, KPD.KPI_VERSION_ID, KPV.DESCRIPTION VERSION_DESCRIPTION,"+ 
				" KPD.STAFF_ID, STF.STAFF_NAME,(SELECT ALPHA_SUBTAB_DESCRIPTION"+
				" FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=601 AND ALPHA_SUB_TAB=STF.ROLE_CODE) DESIGNATION,"+ 
				" Format( KPV.START_DATE, 'dd-MM-yyyy') START_DATE,Format(STF.DATE_OF_EMPLOYMENT,'dd-MM-yyyy') DOJ,"+ 
				" Format(KPV.END_DATE, 'dd-MM-yyyy') END_DATE, KPD.VISION_OUC, (SELECT OUC_SHORT_DESC FROM OUC_CODES"+ 
				" WHERE VISION_OUC=KPD.VISION_OUC) VISION_OUC_DESC, KPD.PROCESS_STATUS FROM KPI_PROCESS_DEF KPD,"+
				" KPI_VERSIONS KPV, STAFF_ID STF WHERE KPV.KPI_VERSION_ID=KPD.KPI_VERSION_ID AND KPV.COUNTRY= KPD.COUNTRY"+ 
				" AND KPV.LE_BOOK= KPD.LE_BOOK AND STF.COUNTRY=KPD.COUNTRY AND STF.LE_BOOK=KPD.LE_BOOK"+ 
				" AND STF.STAFF_ID=KPD.STAFF_ID AND KPD.KPI_PROCESS_DEF_STATUS = 0 AND KPD.PROCESS_STATUS = 5");
		
		try{
			if (ValidationUtil.isValid(dObj.getCounrty()))
			{
				params.addElement(dObj.getCounrty());
				strBufApprove.append(" AND KPD.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strBufApprove.append(" AND KPD.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getVisionOUC()))
			{
				params.addElement(dObj.getVisionOUC());
				strBufApprove.append(" AND KPD.VISION_OUC = ? ");
			}
			if (ValidationUtil.isValid(dObj.getVersionId()))
			{
				params.addElement(dObj.getVersionId());
				strBufApprove.append(" AND KPD.KPI_VERSION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId()))
			{
				params.addElement(dObj.getStaffId());
				strBufApprove.append(" AND KPD.STAFF_ID = ? ");
			}
			if (!dObj.getRoleCode().equalsIgnoreCase("-1"))
			{
				params.addElement(dObj.getRoleCode());
				strBufApprove.append(" AND KPD.ROLE_CODE=? ");
			}
			String orderBy = " Order By STAFF_ID";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<KPIProcessDefinitionDetailsVb> getQueryResultsForAssessment(PMTaskListVb dObj){
		setServiceDefaults();
		List<KPIProcessDefinitionDetailsVb> collTemp = null;
		Vector<Object> params = new Vector<Object>(); 
		StringBuilder strQueryAppr = new StringBuilder("SELECT KPDD.KPI_ID, KD.DESCRIPTION, KD.CATEGORY_NT, KD.CATEGORY, KD.SUB_CATEGORY_NT, KD.SUB_CATEGORY, KD.KPI_TYPE,"+ 
				" KD.RATING_TEMPLATE_ID, RTRIM(LTRIM(FORMAT(KPDD.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, "+
				" CASE WHEN KD.KPI_TYPE = 'QT' AND KD.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
				" WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2'))) ELSE CAST(KPDD.TARGET AS varchar(max)) END AS TARGET, "+
				" CASE WHEN KD.KPI_TYPE = 'QT' AND KD.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
				" WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2')))"+
				" ELSE (SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + ' - ' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr "+
				" FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KD.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
				" CASE WHEN KD.KPI_TYPE = 'QT' THEN RTRIM(LTRIM(FORMAT(KPPRD.VALUE, 'N2'))) ELSE CAST(KPPRD.VALUE AS varchar(max))"+
				" END AS VALUE, RTRIM(LTRIM(FORMAT(KPPRD.COMPUTED_VALUE, 'N2'))) AS COMPUTED_VALUE, RTRIM(LTRIM(FORMAT(KPPRD.COMPUTED_WEIGHTAGE, '999,990.99'))) AS COMPUTED_WEIGHTAGE, "+
				" KPPRD.ACHIEVEMENTS, KPPRD.REMARKS FROM KPI_PROCESS_DET  AS KPDD LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS  AS KPBR ON "+
				" KPBR.KPI_ID = KPDD.KPI_ID AND KPBR.COUNTRY = KPDD.COUNTRY AND KPBR.LE_BOOK = KPDD.LE_BOOK AND KPBR.DEFINITION_ID = KPDD.DEFINITION_ID AND "+
				" KPBR.KPI_VERSION_ID = KPDD.KPI_VERSION_ID AND KPBR.STAFF_ID = KPDD.STAFF_ID LEFT OUTER JOIN KPI_PROCESS_RESULTS_DET  AS KPPRD "+
				" ON KPPRD.KPI_ID = KPDD.KPI_ID AND KPPRD.COUNTRY = KPDD.COUNTRY AND KPPRD.LE_BOOK = KPDD.LE_BOOK AND KPPRD.DEFINITION_ID = KPDD.DEFINITION_ID AND "+
				" KPPRD.KPI_VERSION_ID = KPDD.KPI_VERSION_ID AND KPPRD.STAFF_ID = KPDD.STAFF_ID, KPI_DEFINITIONS  AS KD"+
				" WHERE KD.KPI_ID = KPDD.KPI_ID AND KD.COUNTRY = KPDD.COUNTRY AND KD.LE_BOOK = KPDD.LE_BOOK AND KPPRD.APPRAISER_STAFF_ID = "+
				" (SELECT KPI_ROUTING.APPRAISER_STAFF_ID FROM KPI_ROUTING WHERE KPI_ROUTING.ROUTING_SEQUENCE = (SELECT max(KPI_ROUTING.PARENT_SEQUENCE + 1) AS expr"+
				" FROM KPI_ROUTING WHERE KPI_ROUTING.COUNTRY = KPDD.COUNTRY AND KPI_ROUTING.LE_BOOK = KPDD.LE_BOOK AND KPI_ROUTING.DEFINITION_ID = KPDD.DEFINITION_ID AND "+
				" KPI_ROUTING.KPI_VERSION_ID = KPDD.KPI_VERSION_ID )) AND KPDD.COUNTRY = ? AND KPDD.LE_BOOK = ? AND KPDD.STAFF_ID = ? AND KPDD.DEFINITION_ID = ? AND KPDD.KPI_VERSION_ID = ? ");								
			try{
			params.addElement(dObj.getCounrty());
			params.addElement(dObj.getLeBook());
			params.addElement(dObj.getStaffId());
			params.addElement(dObj.getDefinitionId());
			params.addElement(dObj.getVersionId());
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					KPIProcessDefinitionDetailsVb definitionDetailsVb = new KPIProcessDefinitionDetailsVb();
					definitionDetailsVb.setKpiId(rs.getString("KPI_ID"));
					definitionDetailsVb.setKpiIdDesc(rs.getString("DESCRIPTION"));
					definitionDetailsVb.setCategoryNt(rs.getInt("CATEGORY_NT"));
					definitionDetailsVb.setCategory(rs.getInt("CATEGORY"));
					definitionDetailsVb.setSubCategoryNt(rs.getInt("SUB_CATEGORY_NT"));
					definitionDetailsVb.setSubCategory(rs.getInt("SUB_CATEGORY"));
					definitionDetailsVb.setKpiType(rs.getString("KPI_TYPE"));
					definitionDetailsVb.setKpiRatingTemplateId(rs.getString("RATING_TEMPLATE_ID"));
					definitionDetailsVb.setWeightage(rs.getString("WEIGHTAGE"));
					definitionDetailsVb.setTarget(rs.getString("TARGET"));
					definitionDetailsVb.setDisplayTarget(rs.getString("DISPLAY_TARGET"));
					definitionDetailsVb.setScore(rs.getString("VALUE"));
					//definitionDetailsVb.setLevelScore(rs.getString("LEVEL_VALUE"));
					definitionDetailsVb.setComputedValue(rs.getString("COMPUTED_VALUE"));
					definitionDetailsVb.setComputedWeightage(rs.getString("COMPUTED_WEIGHTAGE"));
					definitionDetailsVb.setAchievements(rs.getString("ACHIEVEMENTS"));
					definitionDetailsVb.setRemarks(rs.getString("REMARKS"));
					/*definitionDetailsVb.setSelfAppraisal(rs.getString("SELF_APP_COMMENTS"));*/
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
	public List<KPIProcessDefinitionDetailsVb> getLevelScores(PMTaskListVb dObj,String KpiId){
		setServiceDefaults();
		List<KPIProcessDefinitionDetailsVb> collTemp = null;
		Vector<Object> params = new Vector<Object>(); 
		StringBuilder strQueryAppr = new StringBuilder("SELECT KPRD.VALUE, KPRD.ACHIEVEMENTS, KPRD.REMARKS, KPRD.SELF_APP_COMMENTS, "+
				" (SELECT STAFF_ID.STAFF_NAME FROM STAFF_ID WHERE STAFF_ID.STAFF_ID = KPRD.APPRAISER_STAFF_ID AND "+
				" STAFF_ID.COUNTRY = KPRD.COUNTRY AND STAFF_ID.LE_BOOK = KPRD.LE_BOOK ) AS STAFF_NAME"+
				" FROM KPI_PROCESS_RESULTS_DET  AS KPRD WHERE KPRD.KPI_ID = ? AND KPRD.COUNTRY = ? AND "+
				" KPRD.LE_BOOK = ? AND KPRD.DEFINITION_ID = ? AND KPRD.KPI_VERSION_ID = ? AND KPRD.STAFF_ID = ?"+
				" ORDER BY KPRD.APPRAISER_STAFF_ID DESC ");
		try{
			params.addElement(KpiId);
			params.addElement(dObj.getCounrty());
			params.addElement(dObj.getLeBook());
			params.addElement(dObj.getDefinitionId());
			params.addElement(dObj.getVersionId());
			params.addElement(dObj.getStaffId());
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					KPIProcessDefinitionDetailsVb definitionDetailsVb = new KPIProcessDefinitionDetailsVb();
					definitionDetailsVb.setLevelScore(rs.getString("VALUE"));
					definitionDetailsVb.setLevelAchievements(rs.getString("ACHIEVEMENTS"));
					definitionDetailsVb.setLevelRemarks(rs.getString("REMARKS"));
					definitionDetailsVb.setSelfAppraisal(rs.getString("SELF_APP_COMMENTS"));
					definitionDetailsVb.setMakerName(rs.getString("STAFF_NAME"));
					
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
	public List<PMTaskListVb> getRecommendation(PMTaskListVb dObj){
		setServiceDefaults();
		List<PMTaskListVb> collTemp = null;
		Vector<Object> params = new Vector<Object>(); 
		StringBuilder strQueryAppr = new StringBuilder("SELECT (select staff_name from STAFF_ID where STAFF_ID= C.APPRAISER_STAFF_ID AND COUNTRY = C.COUNTRY AND LE_BOOK = C.LE_BOOK) STAFF_NAME,"+
			" C.FEEDBACK, C.ACTION_PLAN,C.COMMENTS,C.TRAINING_NEEDS,C.APPRAISEE_COMMENTS FROM "+
			" KPI_APPRAISER_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? "+
			" AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? ORDER BY APPRAISER_STAFF_ID DESC");
		try{
			params.addElement(dObj.getCounrty());
			params.addElement(dObj.getLeBook());
			params.addElement(dObj.getDefinitionId());
			params.addElement(dObj.getVersionId());
			params.addElement(dObj.getStaffId());
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					PMTaskListVb pmTaskListVb = new PMTaskListVb();
					pmTaskListVb.setFeedBackLevel1(rs.getString("FEEDBACK"));
					pmTaskListVb.setActionPlanLevel1(rs.getString("ACTION_PLAN"));
					pmTaskListVb.setGeneralCommentsLevel1(rs.getString("COMMENTS"));
					pmTaskListVb.setAppraiseeComments(rs.getString("APPRAISEE_COMMENTS"));
					pmTaskListVb.setTrainingNeedsLevel1(rs.getString("TRAINING_NEEDS"));
					pmTaskListVb.setMakerName(rs.getString("STAFF_NAME"));
					return pmTaskListVb;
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
	public int getCountOfKpiProcessResults(PMTaskListVb vObject){
		String query = "SELECT COUNT(1)  FROM KPI_PROCESS_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? " +
				"AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? ";
		Object objParams[] =  new Object[5];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getVersionId();
		objParams[4] = vObject.getStaffId();
		return getJdbcTemplate().queryForInt(query,objParams);
	}
	public int getCountOfAppraiserResults(PMTaskListVb vObject){
		String query = "SELECT COUNT(1)  FROM KPI_APPRAISER_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? " +
				"AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? AND C.APPRAISER_STAFF_ID=? ";
		Object objParams[] =  new Object[6];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getVersionId();
		objParams[4] = vObject.getStaffId();
		objParams[5] = vObject.getAppraiserId();
		return getJdbcTemplate().queryForInt(query,objParams);
	}
	private int doInsertionProcessResult(PMTaskListVb vObject){
		String query = "Insert Into KPI_PROCESS_RESULTS (COUNTRY,LE_BOOK,DEFINITION_ID,KPI_VERSION_ID,STAFF_ID,OVERALL_SCORE,KPI_RESULT_STATUS_NT," +
				"KPI_RESULT_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(),vObject.getFinalScore(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getAppraiserId(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	private int doUpdateProcessResult(PMTaskListVb vObject){
		String query = "UPDATE KPI_PROCESS_RESULTS SET FINAL_SCORE = (isnull(KPR.OVERALL_SCORE, 0) + isnull(KPR.COMMENDATION_SCORE, 0) - isnull(KPR.DISCIPLINARY_SCORE, 0)), "+
			" COMMENDATION_SCORE = (SELECT sum(SAL.SCORE) AS expr FROM STAFF_APPRAISAL_LETTERS  AS SAL, KPI_VERSIONS  AS KPV"+
			" WHERE SAL.TYPE = 'C' AND SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY = KPR.COUNTRY AND SAL.LE_BOOK = KPR.LE_BOOK AND "+
			" KPV.COUNTRY = KPR.COUNTRY AND KPV.LE_BOOK = KPR.LE_BOOK AND KPV.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND "+
			" SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE), DISCIPLINARY_SCORE = (SELECT sum(SAL.SCORE) AS expr"+
			" FROM STAFF_APPRAISAL_LETTERS  AS SAL, KPI_VERSIONS  AS KPV WHERE SAL.TYPE = 'D' AND SAL.STAFF_ID = KPR.STAFF_ID AND "+
			" SAL.COUNTRY = KPR.COUNTRY AND SAL.LE_BOOK = KPR.LE_BOOK AND KPV.COUNTRY = KPR.COUNTRY AND KPV.LE_BOOK = KPR.LE_BOOK AND "+
			" KPV.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE), "+
			" OVERALL_SCORE = (SELECT sum(KAR.FINAL_SCORE * isnull(KRT.APPRAISER_WEIGHTAGE, 100)) / sum(isnull(KRT.APPRAISER_WEIGHTAGE, 100)) AS FINAL_SCORE"+
			" FROM KPI_APPRAISER_RESULTS  AS KAR, KPI_ROUTING  AS KRT WHERE KAR.COUNTRY = KRT.COUNTRY AND "+
			" KAR.LE_BOOK = KRT.LE_BOOK AND KAR.KPI_VERSION_ID = KRT.KPI_VERSION_ID AND KAR.DEFINITION_ID = KRT.DEFINITION_ID AND "+
			" KAR.STAFF_ID = KRT.STAFF_ID AND KAR.APPRAISER_STAFF_ID = KRT.APPRAISER_STAFF_ID AND KAR.COUNTRY = KPR.COUNTRY AND "+
			" KAR.LE_BOOK = KPR.LE_BOOK AND KAR.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND KAR.DEFINITION_ID = KPR.DEFINITION_ID AND "+
			" KAR.STAFF_ID = KPR.STAFF_ID AND KRT.ROUTING_STATUS = 0 AND KRT.PARENT_SEQUENCE IS NULL) FROM KPI_PROCESS_RESULTS  AS KPR"+
			" WHERE KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doInsertAppraiserResult(PMTaskListVb vObject){
		String query = "Insert Into KPI_APPRAISER_RESULTS (COUNTRY,LE_BOOK,DEFINITION_ID,KPI_VERSION_ID,STAFF_ID,APPRAISER_STAFF_ID,FINAL_SCORE," +
				"COMMENTS,FEEDBACK,ACTION_PLAN,TRAINING_NEEDS,APPRAISEE_COMMENTS, KPI_RESULT_STATUS_NT,KPI_RESULT_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,MAKER," +
				"VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION) "+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(), vObject.getAppraiserId(), vObject.getFinalScore(), vObject.getComments(),
				vObject.getFeedBack(), vObject.getActionPlan(), vObject.getTrainingNeeds(), vObject.getAppraiseeComments(), vObject.getProcessStatusNt(), 
				vObject.getProcessStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	private int doUpdateAppraiserResult(PMTaskListVb vObject){
		String query = "Update KPI_APPRAISER_RESULTS SET FINAL_SCORE =?, COMMENTS =?,FEEDBACK = ?,ACTION_PLAN=?,TRAINING_NEEDS =?, " +
				" DATE_LAST_MODIFIED=GetDate() WHERE COUNTRY =? AND LE_BOOK =? " +
				"AND DEFINITION_ID =? AND KPI_VERSION_ID =?  AND STAFF_ID=? AND APPRAISER_STAFF_ID=?";
		Object[] args = { vObject.getFinalScore(), vObject.getComments(), vObject.getFeedBack(), vObject.getActionPlan(), 
				vObject.getTrainingNeeds(),  vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(), vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int doUpdateAppraiseeComments(PMTaskListVb vObject){
		String query = "Update KPI_APPRAISER_RESULTS SET APPRAISEE_COMMENTS =?, " +
				" DATE_LAST_MODIFIED=GetDate() WHERE COUNTRY =? AND LE_BOOK =? " +
				"AND DEFINITION_ID =? AND KPI_VERSION_ID =? AND STAFF_ID=? AND APPRAISER_STAFF_ID=?";
		Object[] args = { vObject.getAppraiseeComments(), vObject.getCounrty(), vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(), vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int doInsertionProcessResultDetails(PMTaskListVb vObject, KPIProcessDefinitionDetailsVb vObjectDetails){
		String query = "Insert Into KPI_PROCESS_RESULTS_DET(COUNTRY,LE_BOOK,DEFINITION_ID,KPI_VERSION_ID,STAFF_ID,APPRAISER_STAFF_ID,KPI_ID,VALUE," +
				"COMPUTED_VALUE,COMPUTED_WEIGHTAGE,REMARKS,ACHIEVEMENTS,KPI_RESULT_STATUS_NT,KPI_RESULT_STATUS," +
				"RECORD_INDICATOR_NT,RECORD_INDICATOR,MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION," +
				"APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS) "+
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?)";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(),vObject.getAppraiserId(), vObjectDetails.getKpiId(), vObjectDetails.getScore(),
				vObjectDetails.getComputedValue(),vObjectDetails.getComputedWeightage(), vObjectDetails.getRemarks(),
				vObjectDetails.getAchievements(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObjectDetails.getAppraiseeReviewStatusNt(),
				vObjectDetails.getAppraiseeReviewStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	private int deleteProcessResultDetails(PMTaskListVb vObject){
		String query = "DELETE FROM KPI_PROCESS_RESULTS_DET WHERE COUNTRY =? AND LE_BOOK =? AND DEFINITION_ID =? AND KPI_VERSION_ID =? AND STAFF_ID=? "+
			" AND APPRAISER_STAFF_ID = ?";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(),vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int updateProcessResultDetails(PMTaskListVb vObject, KPIProcessDefinitionDetailsVb vObjectDetails){
		String query = "Update KPI_PROCESS_RESULTS_DET SET SELF_APP_COMMENTS = ?, APPRAISEE_REVIEW_STATUS= ?, " +
				"DATE_LAST_MODIFIED= GetDate() WHERE COUNTRY =? AND LE_BOOK =? AND DEFINITION_ID =? AND KPI_VERSION_ID =? AND STAFF_ID=? "+
			" AND APPRAISER_STAFF_ID = ? AND KPI_ID=? ";
		Object[] args = {vObjectDetails.getSelfAppraisal(),vObjectDetails.getAppraiseeReviewStatus(), vObject.getCounrty(),
				vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId(),vObject.getAppraiserId(),
				vObjectDetails.getKpiId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int updateKpiRouting(PMTaskListVb vObject){
		String query = "UPDATE dbo.KPI_ROUTING SET ASSESSTMENT_STATUS = ?, DATE_LAST_MODIFIED = GETDATE(), "+
			"COMPLETION_DATE = CASE WHEN 3 = ? THEN GETDATE() ELSE NULL END WHERE "+
			"KPI_ROUTING.COUNTRY = ? AND KPI_ROUTING.LE_BOOK = ? AND KPI_ROUTING.DEFINITION_ID = ? AND KPI_ROUTING.KPI_VERSION_ID = ? AND "+
			"KPI_ROUTING.STAFF_ID = ? AND KPI_ROUTING.APPRAISER_STAFF_ID = ? ";
		Object[] args = {vObject.getAssessmentStatus(), vObject.getAssessmentStatus(), vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId(),vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int updateKpiRouting1(PMTaskListVb vObject){
		String query = "update KPI_ROUTING set ASSESSTMENT_STATUS = ?, DATE_LAST_MODIFIED= GetDate(),  " +
				"APPRISEE_REJECT_COUNT = (ISNULL(APPRISEE_REJECT_COUNT,0)+1), " +
				"COMPLETION_DATE = (CASE WHEN 3 = ? THEN  GetDate() ELSE  NULL END ) " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ?  AND STAFF_ID = ? " +
				" AND APPRAISER_STAFF_ID = ?";
		Object[] args = {vObject.getAssessmentStatus(), vObject.getAssessmentStatus(), vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId(),vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int updateKpiProcessDef(PMTaskListVb vObject){
		String query = "UPDATE KPI_PROCESS_DEF SET PROCESS_STATUS = ?, DATE_LAST_MODIFIED= GetDate()  " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID =? AND KPI_VERSION_ID = ?  AND STAFF_ID = ? ";
		Object[] args = {vObject.getProcessStatus(), vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId()};  
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertRouting(KPIProcessRoutingVb vObject){
		String query = "Insert Into KPI_ROUTING ( COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
			"APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, " +
			"ROUTING_STATUS_NT, ROUTING_STATUS, APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, " +
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"ASSESSMENT_END_DATE, DATE_LAST_MODIFIED, DATE_CREATION, " +
			"APPRAISE_REVIEW_COMMENTS, APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), GetDate(), GetDate(), ?, ?, ?, ?, ?)";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
			vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getRoutingSequence(), vObject.getAppraiserStaffId(),
			vObject.getRouteType(), vObject.getAllowSelfAppraisal(), vObject.getAssesstmentStatusNT(), vObject.getAssessmentStatsus(),
			vObject.getRoutingStatusNt(), vObject.getRoutingStatus(), vObject.getAppraiserWeightage(), vObject.getAllowAppraiserWeightage(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getAssessmentEndDate()
			,vObject.getAppraiseReviewComments(), vObject.getAppriseeReviewStatusNT(), vObject.getAppriseeReviewStatus(), vObject.getParentSequence(), vObject.getAppriseeRejectCount()};
		return getJdbcTemplate().update(query,args);
	}
	private int doUpdateRoutingParentSequence(KPIProcessRoutingVb vObject){
		String query = "Update KPI_ROUTING Set PARENT_SEQUENCE = ?, DATE_LAST_MODIFIED= GetDate()  " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? ";
	Object[] args = {vObject.getParentSequence(),vObject.getCountry(), 
			vObject.getLeBook(),vObject.getKpiProcessDefId(),vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	private long countOfRoutingByCompletedStatus(PMTaskListVb vObject){
		String query =  "SELECT count_big(1) FROM dbo.KPI_ROUTING  AS KR  WHERE  KR.COUNTRY = ? AND"+ 
				" KR.LE_BOOK = ? AND KR.KPI_VERSION_ID = ? AND KR.STAFF_ID = ? AND KR.DEFINITION_ID = ? AND "+
				" KR.ASSESSTMENT_STATUS <> 3 AND KR.ROUTING_STATUS = 0 AND isnull(KR.PARENT_SEQUENCE, 0) < 2 ";
		Object[] args = {vObject.getCounrty(), vObject.getLeBook(), vObject.getVersionId(), 
				vObject.getStaffId(), vObject.getDefinitionId()};  
		return getJdbcTemplate().queryForLong(query,args);
	}
	private int getMaxOfRoutingSequence(PMTaskListVb vObject){
		String query =  "SELECT MAX(ROUTING_SEQUENCE) FROM KPI_ROUTING WHERE COUNTRY= ? AND LE_BOOK= ? " +
				"AND DEFINITION_ID = ? AND KPI_VERSION_ID= ? AND STAFF_ID= ? ";
		Object[] args = {vObject.getCounrty(), vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId()};  
		return getJdbcTemplate().queryForInt(query,args);
	}
	private List<KPIProcessRoutingVb> getKpiRoutings(PMTaskListVb vObject){
		final int intKeyFieldsCount = 6;
		String strQueryAppr = new String("SELECT TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.KPI_VERSION_ID, TAppr.STAFF_ID,"+ 
				" TAppr.ROUTING_SEQUENCE, TAppr.APPRAISER_STAFF_ID, TAppr.ROUTE_TYPE, TAppr.ALLOW_SELF_APPRAISAL, "+
				" TAppr.ASSESSTMENT_STATUS_NT, TAppr.ASSESSTMENT_STATUS, FORMAT(TAppr.ASSESSMENT_END_DATE, 'dd-MM-yyyy') AS ASSESSMENT_END_DATE,"+ 
				" FORMAT(TAppr.COMPLETION_DATE, 'dd-MM-yyyy') AS COMPLETION_DATE, TAppr.ROUTING_STATUS_NT, TAppr.ROUTING_STATUS, "+
				" TAppr.APPRAISER_WEIGHTAGE, TAppr.ALLOW_APPRAISER_WEIGHTAGE, TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT,"+ 
				" TAppr.RECORD_INDICATOR, FORMAT(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') AS DATE_LAST_MODIFIED, "+
				" FORMAT(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION, TAppr.INTERNAL_STATUS, "+
				" TAppr.APPRAISE_REVIEW_COMMENTS, TAppr.APPRISEE_REVIEW_STATUS_NT, TAppr.APPRISEE_REVIEW_STATUS, TAppr.PARENT_SEQUENCE,"+ 
				" TAppr.APPRISEE_REJECT_COUNT FROM KPI_ROUTING  AS TAppr"+
				" WHERE TAppr.DEFINITION_ID = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.STAFF_ID = ? AND "+ 
				" TAppr.KPI_VERSION_ID = ? AND TAppr.APPRAISER_STAFF_ID = ?");
		Object params[]=new Object[intKeyFieldsCount];
		params[0] = vObject.getDefinitionId();
		params[1] = vObject.getCounrty();
		params[2] = vObject.getLeBook();
		params[3] = vObject.getStaffId();
		params[4] = vObject.getVersionId();
		params[5] = vObject.getAppraiserId();
		try{
			return getJdbcTemplate().query(strQueryAppr.toString(),params,getMapperQueryReview());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((strQueryAppr==null)? "query is Null":strQueryAppr));
			if(params !=null)
				for(int i=0 ; i< params.length;i++)
					logger.error("objParams[" +i + "]" + params[i].toString());
			return null;
		}
	}
	public String getQueryResultReportingLine(PMTaskListVb dObj){
		setServiceDefaults();
		StringBuilder strQueryAppr = new StringBuilder("SELECT REPORTING_LINE FROM STAFF_ID WHERE COUNTRY = ? AND LE_BOOK = ? AND " +
			"STAFF_ID = ?");

		try{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException {
					while(rs.next()){
						return rs.getString("REPORTING_LINE");
					}
					return null;
				}
			};
			Object[] args = {dObj.getCounrty(),dObj.getLeBook(),dObj.getAppraiserId()};
			return (String) getJdbcTemplate().query(strQueryAppr.toString(), args, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	@Transactional
	public ExceptionCode saveOrUpdate(PMTaskListVb vObject, List<KPIProcessDefinitionDetailsVb> vObjectDetails) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		try {
			vObject.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			// Save the Results to the KPI_PROCESS_RESULTS, KPI_PROCESS_RESULTS_DET, KPI_APPRAISER_RESULTS
			if(getCountOfKpiProcessResults(vObject) <=0){
				//Insert
				retVal = doInsertionProcessResult(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			//Delete all the Report Fields before Insert
			deleteProcessResultDetails(vObject);
			for(KPIProcessDefinitionDetailsVb detailVb : vObjectDetails){
				if (ValidationUtil.isValid(detailVb.getKpiId())){
					detailVb.setMaker(vObject.getVerifier());
					detailVb.setVerifier(vObject.getVerifier());
					detailVb.setAppraiseeReviewStatus(1);
					vObject.setRecordIndicatorNt(7);
					vObject.setRecordIndicator(0);
					vObject.setProcessStatusNt(1);
					vObject.setProcessStatus(0);
					retVal = doInsertionProcessResultDetails(vObject, detailVb);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			if(getCountOfAppraiserResults(vObject) >0){
				retVal = doUpdateAppraiserResult(vObject);
			}else{
				retVal = doInsertAppraiserResult(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = doUpdateProcessResult(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//Update KPI_ROUTING COMPLETION_DATE if the assessment_status is 3
			//retVal = updateKpiRouting(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//Update PROCESS_STATUS in KPI_PROCESS_DEF
			int status = countOfRoutingByCompletedStatus(vObject) >0 ? 4 : 5;
			vObject.setProcessStatus(6);
			retVal = updateKpiProcessDef(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(vObject.getProcessStatus() == 6){
				//if process status is 5 all the appraisers completed and email to HR
				insertEmailSchedule(vObject, 6, null, vObject.getStaffId(), false);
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
	private Integer getIntervel(){
		String query = "SELECT Format(ISNULL(VALUE,24)) FROM VISION_VARIABLES WHERE VARIABLE = 'KPI_EMAIL_INTERVAL_IN_HR'";
		return (Integer) getJdbcTemplate().queryForObject(query,Integer.class);
	}
	private void insertEmailSchedule(PMTaskListVb vObject, int status,String appraiseStaffId, String staffId, boolean onlyDelete){
		KPIEmailScheduleVb kpiEmailScheduleVb = new KPIEmailScheduleVb();
		kpiEmailScheduleVb.setCountry(vObject.getCounrty());
		kpiEmailScheduleVb.setLeBook(vObject.getLeBook());
		kpiEmailScheduleVb.setKpiProcessDefId(vObject.getDefinitionId());
		kpiEmailScheduleVb.setKpiVersionId(vObject.getVersionId());
		kpiEmailScheduleVb.setAppraiserStaffId(appraiseStaffId);
		kpiEmailScheduleVb.setStaffId(staffId);
		String systemDate = getSystemDate();
		if(status == 4){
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
		getKpiEmailScheduleDao().deleteRecord(kpiEmailScheduleVb);
		if(!onlyDelete){
			getKpiEmailScheduleDao().insertionRecord(kpiEmailScheduleVb);
		}
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "PMTaskList";
		serviceDesc = "Consistency Rating";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	public KPIEmailScheduleDao getKpiEmailScheduleDao() {
		return kpiEmailScheduleDao;
	}

	public void setKpiEmailScheduleDao(KPIEmailScheduleDao kpiEmailScheduleDao) {
		this.kpiEmailScheduleDao = kpiEmailScheduleDao;
	}
	
	public int doInsertionKpiRoutingDetails(KPIProcessRoutingDetailsVb vObject, String newAppraiserId){
		String query = "insert into KPI_ROUTING_DET( select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, KPI_ID, " +
		"? APPRAISER_STAFF_ID, GetDate(), GetDate() From KPI_ROUTING_DET Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? " +
		"AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ?) ";
		Object[] args = {newAppraiserId, vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getStaffId(), vObject.getKpiVersionId(), vObject.getAppraiserStaffId()};
			return getJdbcTemplate().update(query,args);
	}
	public int doInsertionKpiAppriserResults(KPIProcessRoutingDetailsVb vObject, String newAppraiserId){
		String query = "INSERT INTO KPI_APPRAISER_RESULTS(COUNTRY,LE_BOOK,DEFINITION_ID,KPI_VERSION_ID,STAFF_ID,APPRAISER_STAFF_ID," +
				"FINAL_SCORE,COMMENTS,FEEDBACK,ACTION_PLAN,TRAINING_NEEDS, APPRAISEE_COMMENTS, KPI_RESULT_STATUS_NT,KPI_RESULT_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR," +
				"MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION) " +
				"  SELECT COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ? APPRAISER_STAFF_ID, " +
		"FINAL_SCORE, COMMENTS, FEEDBACK, ACTION_PLAN, TRAINING_NEEDS, APPRAISEE_COMMENTS, KPI_RESULT_STATUS_NT, KPI_RESULT_STATUS, RECORD_INDICATOR_NT, " +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, GetDate(), GetDate() " +
		"FROM KPI_APPRAISER_RESULTS WHERE DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? " +
		"AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ?  ";
		Object[] args = {newAppraiserId, vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getStaffId(), vObject.getKpiVersionId(), vObject.getAppraiserStaffId()};
			return getJdbcTemplate().update(query,args);
	}
	public int doInsertionKpiProcessResultsDet(KPIProcessRoutingDetailsVb vObject, String newAppraiserId){
		String query = "insert into KPI_PROCESS_RESULTS_DET (SELECT COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ? APPRAISER_STAFF_ID, KPI_ID, VALUE, "+ 
		"COMPUTED_VALUE, COMPUTED_WEIGHTAGE, SELF_APP_COMMENTS, REMARKS, ACHIEVEMENTS, KPI_RESULT_STATUS_NT, KPI_RESULT_STATUS, RECORD_INDICATOR_NT, "+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS "+ 
		"FROM KPI_PROCESS_RESULTS_DET WHERE	DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? "+ 
		"AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ?) ";
		Object[] args = {newAppraiserId, vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getStaffId(), vObject.getKpiVersionId(), vObject.getAppraiserStaffId()};
			return getJdbcTemplate().update(query,args);
	}
	public String getCountMaxAppraiserLevel(PMTaskListVb vObject) throws DataAccessException {
		String sql = "Select MAX(ROUTING_SEQUENCE) VALUE from Kpi_Routing where COUNTRY= ? AND LE_BOOK= ? "+ 
				" AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? ";
		Object[] lParams = new Object[5];
		lParams[0] = vObject.getCounrty();
		lParams[1] = vObject.getLeBook();
		lParams[2] = vObject.getDefinitionId();
		lParams[3] = vObject.getVersionId();
		lParams[4] = vObject.getStaffId();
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
}
