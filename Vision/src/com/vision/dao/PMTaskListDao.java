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
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessRoutingDetailsVb;
import com.vision.vb.KPIProcessRoutingVb;
import com.vision.vb.PMTaskListVb;

import java.lang.String;

public class PMTaskListDao extends AbstractDao<PMTaskListVb> {
	
	private KPIEmailScheduleDao kpiEmailScheduleDao;
	
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setCounrty(rs.getString("COUNTRY"));
				pmTaskListVb.setLeBook(rs.getString("LE_BOOK"));
				pmTaskListVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				pmTaskListVb.setVersionId(rs.getString("KPI_VERSION_ID"));
				pmTaskListVb.setVersionName(rs.getString("VERSION_DESCRIPTION"));
				pmTaskListVb.setStaffId(rs.getString("STAFF_ID"));
				pmTaskListVb.setStaffName(rs.getString("STAFF_NAME"));
				pmTaskListVb.setStaffDOJ(rs.getString("DOJ"));
				pmTaskListVb.setStaffDesignation(rs.getString("DESIGNATION"));
				pmTaskListVb.setRoutingSequence(rs.getString("ROUTING_SEQUENCE"));
				pmTaskListVb.setAppraiserId(rs.getString("APPRAISER_STAFF_ID"));
				pmTaskListVb.setRouteType(rs.getString("ROUTE_TYPE"));
				if("Y".equalsIgnoreCase(rs.getString("ALLOW_SELF_APPRAISAL"))){
					pmTaskListVb.setAllowSelfAppraisal(true);
				}
				pmTaskListVb.setAssessmentStatus(rs.getInt("ASSESSTMENT_STATUS"));
				pmTaskListVb.setPeriodStart(rs.getString("START_DATE"));
				pmTaskListVb.setPeriodEnd(rs.getString("END_DATE"));
				pmTaskListVb.setVisionOUC(rs.getString("VISION_OUC"));
				pmTaskListVb.setVisionOUCDesc(rs.getString("VISION_OUC") +"-"+ rs.getString("VISION_OUC_DESC"));
				pmTaskListVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				pmTaskListVb.setSequenceNumber(String.valueOf(rowNum+1));
				pmTaskListVb.setProcessMethod(rs.getInt("KPI_PROCESS_METHOD"));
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
				kpiProcessRoutingVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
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
				kpiProcessRoutingVb.setSequenceNumber(String.valueOf(rowNum+1));
				return kpiProcessRoutingVb;
			}
		};
		return mapper;
	}
	public List<PMTaskListVb> getQueryResults(PMTaskListVb dObj){
		setServiceDefaults();
		List<PMTaskListVb> collTemp = null;
		Vector<Object> params = new Vector<Object>();
		StringBuilder strQueryAppr = new StringBuilder("SELECT KPR.COUNTRY, KPR.LE_BOOK, KPR.DEFINITION_ID,"+
				" KPR.KPI_VERSION_ID, KPV.DESCRIPTION VERSION_DESCRIPTION, KPR.STAFF_ID, "+
				" STF.STAFF_NAME, Format(STF.DATE_OF_EMPLOYMENT,'dd-MM-yyyy') DOJ,"+
				" (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=601 AND ALPHA_SUB_TAB=STF.ROLE_CODE) DESIGNATION,"+
				" KPR.ROUTING_SEQUENCE, KPR.APPRAISER_STAFF_ID, KPR.ROUTE_TYPE, KPR.ALLOW_SELF_APPRAISAL, " +
				" KPR.ASSESSTMENT_STATUS_NT, KPR.ASSESSTMENT_STATUS, Format( KPV.START_DATE, 'dd-MM-yyyy') START_DATE,  "+
				" Format(KPV.END_DATE, 'dd-MM-yyyy') END_DATE,  "+
				" KPD.VISION_OUC, (SELECT OUC_SHORT_DESC FROM OUC_CODES WHERE VISION_OUC=KPD.VISION_OUC) VISION_OUC_DESC, "+
				" KPD.PROCESS_STATUS,KPD.KPI_PROCESS_METHOD "+
				" FROM KPI_ROUTING KPR, KPI_PROCESS_DEF KPD, KPI_VERSIONS KPV, STAFF_ID STF WHERE KPR.COUNTRY = KPD.COUNTRY  "+
				" AND KPR.LE_BOOK = KPD.LE_BOOK AND KPR.DEFINITION_ID = KPD.DEFINITION_ID AND KPR.KPI_VERSION_ID = KPD.KPI_VERSION_ID "+
				" AND KPR.STAFF_ID = KPD.STAFF_ID AND KPV.KPI_VERSION_ID=KPD.KPI_VERSION_ID AND KPV.COUNTRY= KPD.COUNTRY AND KPV.LE_BOOK= KPD.LE_BOOK  "+
				" AND STF.COUNTRY=KPR.COUNTRY AND STF.LE_BOOK=KPR.LE_BOOK AND STF.STAFF_ID=KPR.STAFF_ID AND KPD.KPI_PROCESS_DEF_STATUS = 0  "+
				" AND KPV.KPI_VERSION_ID = ? AND KPR.ROUTING_STATUS=0 AND KPD.PROCESS_STATUS IN (3,4,6)");
				/*" AND ((KPD.KPI_PROCESS_METHOD = 20 AND  "+
				" ((KPR.ASSESSTMENT_STATUS IN (1,2) OR (KPR.ASSESSTMENT_STATUS= 5 AND APPRISEE_REJECT_COUNT <=ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE='KPI_REJECT_COUNT'),2)))) AND "+
				" EXISTS (SELECT 'X' FROM KPI_ROUTING T1 WHERE T1.COUNTRY=KPR.COUNTRY   "+
                " AND T1.LE_BOOK =KPR.LE_BOOK AND T1.DEFINITION_ID=KPR.DEFINITION_ID AND T1.KPI_VERSION_ID=KPR.KPI_VERSION_ID  "+
                " AND T1.STAFF_ID=KPR.STAFF_ID AND T1.ROUTING_STATUS=0 AND T1.ROUTING_SEQUENCE=KPR.PARENT_SEQUENCE AND T1.ASSESSTMENT_STATUS IN(3,5))) "+
                " OR (KPD.KPI_PROCESS_METHOD = 10 AND KPR.PARENT_SEQUENCE IS NULL)) ");*/
		try{
			params.addElement(dObj.getVersionId());
			if (ValidationUtil.isValid(dObj.getCounrty()))
			{
				params.addElement(dObj.getCounrty());
				strQueryAppr.append(" AND KPR.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strQueryAppr.append(" AND KPR.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getVisionOUC()))
			{
				params.addElement(dObj.getVisionOUC());
				strQueryAppr.append(" AND KPD.VISION_OUC = ? ");
			}
			if (ValidationUtil.isValid(dObj.getAppraiserId()))
			{
				params.addElement(dObj.getAppraiserId());
				strQueryAppr.append(" AND KPR.APPRAISER_STAFF_ID=? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId()))
			{
				params.addElement(dObj.getStaffId());
				strQueryAppr.append(" AND KPR.STAFF_ID = ? ");
			}
			//check if the column [NO_OF_DAYS] should be included in the query
			if (dObj.getAssessmentStatus() != -1)
			{
				params.addElement(dObj.getAssessmentStatus());
				strQueryAppr.append(" AND KPR.ASSESSTMENT_STATUS=? ");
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
	public List<PMTaskListVb> getQueryResultsForSelfAppraisal(PMTaskListVb dObj){
		setServiceDefaults();
		List<PMTaskListVb> collTemp = null;
		StringBuilder strQueryAppr = new StringBuilder("SELECT KR.COUNTRY, KR.LE_BOOK,KR.DEFINITION_ID, KR.KPI_VERSION_ID, KV.DESCRIPTION VERSION_DESCRIPTION," +
				" Format(KV.START_DATE, 'dd-MM-yyyy') START_DATE, Format(KV.END_DATE, 'dd-MM-yyyy') END_DATE, " +
				" KR.STAFF_ID, KR.APPRAISER_STAFF_ID, STF.STAFF_NAME APPRAISER_NAME,  KR.ASSESSTMENT_STATUS, KR.ALLOW_SELF_APPRAISAL, STF.VISION_OUC, " +
				" (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=601 AND ALPHA_SUB_TAB=STF.ROLE_CODE)  APPRAISER_DESIGNATION,"+
				" (SELECT OUC_SHORT_DESC FROM OUC_CODES WHERE VISION_OUC=STF.VISION_OUC) OUC_SHORT_DESC,KPD.KPI_PROCESS_METHOD " +
				" FROM KPI_ROUTING KR, KPI_VERSIONS KV, KPI_PROCESS_DEF KPD, STAFF_ID STF " +
				" WHERE KR.COUNTRY=? AND KR.LE_BOOK=? AND KR.KPI_VERSION_ID=? " +
				" AND KR.STAFF_ID=? AND KR.ALLOW_SELF_APPRAISAL ='Y' AND ASSESSTMENT_STATUS IN (3,4) " +
				" AND KR.ROUTING_STATUS = 0 AND KV.COUNTRY = KR.COUNTRY AND KV.LE_BOOK=KR.LE_BOOK " +
				" AND KV.KPI_VERSION_ID=KR.KPI_VERSION_ID AND KV.KPI_VERSION_STATUS=0 " +
				" AND KPD.COUNTRY = KR.COUNTRY AND KPD.LE_BOOK=KR.LE_BOOK " +
				" AND KPD.KPI_VERSION_ID=KR.KPI_VERSION_ID AND KPD.DEFINITION_ID = KR.DEFINITION_ID " +
				" AND KPD.STAFF_ID = KR.STAFF_ID AND KPD.KPI_PROCESS_DEF_STATUS = 0 " +
				" AND STF.STAFF_ID= KR.APPRAISER_STAFF_ID AND STF.COUNTRY=KR.COUNTRY AND STF.LE_BOOK=KR.LE_BOOK "+
				" AND ((KPD.KPI_PROCESS_METHOD = 10 AND KR.ALLOW_SELF_APPRAISAL ='Y' AND ASSESSTMENT_STATUS IN (3,4)) "+ 
				" OR (KPD.KPI_PROCESS_METHOD = 20 AND KPD.STAFF_ID=KR.APPRAISER_STAFF_ID AND ASSESSTMENT_STATUS IN (1, 2)) "+ 
				" OR (KPD.KPI_PROCESS_METHOD = 20 AND KR.ALLOW_SELF_APPRAISAL ='Y' AND ASSESSTMENT_STATUS IN (3, 4, 5)))");
		try{
			Object objParams[] =  {dObj.getCounrty(), dObj.getLeBook(), dObj.getVersionId(), dObj.getAppraiserId()};
			logger.info("Executing approved query");
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					PMTaskListVb pmTaskListVb = new PMTaskListVb();
					pmTaskListVb.setCounrty(rs.getString("COUNTRY"));
					pmTaskListVb.setLeBook(rs.getString("LE_BOOK"));
					pmTaskListVb.setDefinitionId(rs.getString("DEFINITION_ID"));
					pmTaskListVb.setVersionId(rs.getString("KPI_VERSION_ID"));
					pmTaskListVb.setVersionName(rs.getString("VERSION_DESCRIPTION"));
					pmTaskListVb.setPeriodStart(rs.getString("START_DATE"));
					pmTaskListVb.setPeriodEnd(rs.getString("END_DATE"));
					pmTaskListVb.setStaffId(rs.getString("STAFF_ID"));
					pmTaskListVb.setAppraiserId(rs.getString("APPRAISER_STAFF_ID"));
					pmTaskListVb.setAppraiserName(rs.getString("APPRAISER_NAME"));
					pmTaskListVb.setAppraiserDesignation(rs.getString("APPRAISER_DESIGNATION"));
					pmTaskListVb.setAssessmentStatus(rs.getInt("ASSESSTMENT_STATUS"));
					pmTaskListVb.setVisionOUC(rs.getString("VISION_OUC"));
					pmTaskListVb.setVisionOUCDesc(rs.getString("VISION_OUC") +"-"+ rs.getString("OUC_SHORT_DESC"));
					pmTaskListVb.setProcessMethod(rs.getInt("KPI_PROCESS_METHOD"));
					pmTaskListVb.setSequenceNumber(String.valueOf(rowNum+1));
					return pmTaskListVb;
				}
			};
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams, mapper);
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
		StringBuilder strQueryAppr = new StringBuilder(
				" SELECT KPDD.KPI_ID, KPID.DESCRIPTION, KPID.CATEGORY_NT, KPID.CATEGORY, KPID.SUB_CATEGORY_NT, KPID.SUB_CATEGORY, "+
						" KPID.KPI_TYPE, KPID.RATING_TEMPLATE_ID, RTRIM(LTRIM(FORMAT(KPDD.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, "+
						" CASE WHEN KPID.KPI_TYPE = 'QT' AND KPID.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
						" WHEN KPID.KPI_TYPE = 'QT' AND KPID.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2')))"+
						" ELSE KPDD.TARGET END AS TARGET, CASE WHEN KPID.KPI_TYPE = 'QT' AND KPID.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
						" WHEN KPID.KPI_TYPE = 'QT' AND KPID.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2')))"+
						" ELSE (SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + ' - ' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr "+
						" FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KPID.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
						" CASE WHEN KPID.KPI_TYPE = 'QL' THEN CAST(KPPRD.VALUE AS varchar(max)) ELSE RTRIM(LTRIM(FORMAT(KPBR.VALUE, 'N2')))"+
						" END AS VALUE, RTRIM(LTRIM(FORMAT(CASE WHEN KPID.KPI_TYPE = 'QL' THEN KPPRD.COMPUTED_VALUE WHEN KPID.KPI_TYPE = 'QT' AND KPID.BUDGET_QUERY IS NOT NULL THEN "+
						" CASE WHEN KPBR.VALUE > KPBR.BUDGET_VALUE THEN (KPBR.BUDGET_VALUE / CASE KPBR.BUDGET_VALUE WHEN 0 THEN 1 ELSE KPBR.BUDGET_VALUE END)"+
						" WHEN KPBR.VALUE <= 0 THEN 0 ELSE (KPBR.VALUE / CASE KPBR.BUDGET_VALUE WHEN 0 THEN 1 ELSE KPBR.BUDGET_VALUE END) END "+
						" WHEN KPID.KPI_TYPE = 'QT' AND KPID.RATING_TEMPLATE_ID IS NOT NULL THEN (SELECT KPI_RT_DETAILS.VALUE FROM KPI_RT_DETAILS "+
						" WHERE KPBR.VALUE BETWEEN KPI_RT_DETAILS.RANGE_FROM AND KPI_RT_DETAILS.RANGE_TO AND KPI_RT_DETAILS.RATING_TEMPLATE_ID = KPID.RATING_TEMPLATE_ID"+
						" ) / KPDD.TARGET ELSE CASE WHEN KPBR.VALUE > KPDD.TARGET THEN 1 WHEN KPBR.VALUE <= 0 THEN 0 ELSE (KPBR.VALUE / CASE KPDD.TARGET "+
						" WHEN 0 THEN 1 ELSE KPDD.TARGET END) END END, 'N2'))) AS COMPUTED_VALUE, RTRIM(LTRIM(FORMAT(CASE WHEN KPID.KPI_TYPE = 'QL' THEN KPPRD.COMPUTED_WEIGHTAGE"+
						" WHEN KPID.KPI_TYPE = 'QT' AND KPID.BUDGET_QUERY IS NOT NULL THEN (CASE WHEN KPBR.VALUE > KPBR.BUDGET_VALUE THEN 1 WHEN KPBR.VALUE <= 0 THEN 0"+
						" ELSE (KPBR.VALUE / CASE KPBR.BUDGET_VALUE WHEN 0 THEN 1 ELSE KPBR.BUDGET_VALUE END) END * KPDD.WEIGHTAGE) WHEN KPID.KPI_TYPE = 'QT' AND KPID.RATING_TEMPLATE_ID IS NOT NULL THEN ("+
						" (SELECT KPI_RT_DETAILS.VALUE FROM KPI_RT_DETAILS WHERE KPBR.VALUE BETWEEN KPI_RT_DETAILS.RANGE_FROM AND "+
						" KPI_RT_DETAILS.RANGE_TO AND KPI_RT_DETAILS.RATING_TEMPLATE_ID = KPID.RATING_TEMPLATE_ID ) / KPDD.TARGET) * KPDD.WEIGHTAGE "+
						" ELSE (CASE WHEN KPBR.VALUE > KPDD.TARGET THEN 1 WHEN KPBR.VALUE <= 0 THEN 0 ELSE (KPBR.VALUE / CASE KPDD.TARGET"+
						" WHEN 0 THEN 1 ELSE KPDD.TARGET END) END * KPDD.WEIGHTAGE) END, 'N2'))) AS COMPUTED_WEIGHTAGE, KPPRD.ACHIEVEMENTS, "+
						" KPPRD.REMARKS, KPPRD.SELF_APP_COMMENTS, KPPRD.APPRAISEE_REVIEW_STATUS FROM KPI_PROCESS_DEF  AS KPD, KPI_PROCESS_DET  AS KPDD, "+
						" KPI_ROUTING  AS KPR, KPI_ROUTING_DET  AS KPRD LEFT OUTER JOIN KPI_PROCESS_RESULTS_DET  AS KPPRD ON "+
						" KPRD.COUNTRY = KPPRD.COUNTRY AND KPRD.LE_BOOK = KPPRD.LE_BOOK AND KPRD.DEFINITION_ID = KPPRD.DEFINITION_ID AND KPRD.KPI_VERSION_ID = KPPRD.KPI_VERSION_ID AND "+
						" KPRD.STAFF_ID = KPPRD.STAFF_ID AND KPRD.APPRAISER_STAFF_ID = KPPRD.APPRAISER_STAFF_ID AND KPRD.KPI_ID = KPPRD.KPI_ID LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS  AS KPBR "+
						" ON KPRD.COUNTRY = KPBR.COUNTRY AND KPRD.LE_BOOK = KPBR.LE_BOOK AND KPRD.DEFINITION_ID = KPBR.DEFINITION_ID AND KPRD.KPI_VERSION_ID = KPBR.KPI_VERSION_ID AND "+
						" KPRD.STAFF_ID = KPBR.STAFF_ID AND KPRD.KPI_ID = KPBR.KPI_ID, KPI_DEFINITIONS  AS KPID WHERE KPD.COUNTRY = KPDD.COUNTRY AND "+
						" KPD.LE_BOOK = KPDD.LE_BOOK AND KPD.DEFINITION_ID = KPDD.DEFINITION_ID AND KPD.KPI_VERSION_ID = KPDD.KPI_VERSION_ID AND "+
						" KPD.STAFF_ID = KPDD.STAFF_ID AND KPR.COUNTRY = KPDD.COUNTRY AND KPR.LE_BOOK = KPDD.LE_BOOK AND KPR.DEFINITION_ID = KPDD.DEFINITION_ID AND "+
						" KPR.KPI_VERSION_ID = KPDD.KPI_VERSION_ID AND KPR.STAFF_ID = KPDD.STAFF_ID AND KPR.COUNTRY = KPRD.COUNTRY AND "+
						" KPR.LE_BOOK = KPRD.LE_BOOK AND KPR.DEFINITION_ID = KPRD.DEFINITION_ID AND KPR.KPI_VERSION_ID = KPRD.KPI_VERSION_ID AND "+
						" KPR.STAFF_ID = KPRD.STAFF_ID AND KPR.APPRAISER_STAFF_ID = KPRD.APPRAISER_STAFF_ID AND KPDD.KPI_ID = KPRD.KPI_ID AND "+
						" KPID.KPI_ID = KPDD.KPI_ID AND KPID.LE_BOOK = KPDD.LE_BOOK AND KPID.COUNTRY = KPDD.COUNTRY AND KPDD.KPI_PROCESS_DET_STATUS = 0 AND "+
						" KPDD.KPI_VERSION_ID = ? AND KPDD.COUNTRY = ? AND KPDD.LE_BOOK = ? AND KPDD.DEFINITION_ID = ? AND KPD.STAFF_ID = ? AND "+
						" KPRD.APPRAISER_STAFF_ID = ? AND KPR.ROUTING_STATUS = 0 ORDER BY KPID.CATEGORY, KPDD.DEF_SEQUENCE");
		try{
			params.addElement(dObj.getVersionId());
			params.addElement(dObj.getCounrty());
			params.addElement(dObj.getLeBook());
			params.addElement(dObj.getDefinitionId());
			params.addElement(dObj.getStaffId());
			params.addElement(dObj.getAppraiserId());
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
					definitionDetailsVb.setComputedValue(rs.getString("COMPUTED_VALUE"));
					definitionDetailsVb.setComputedWeightage(rs.getString("COMPUTED_WEIGHTAGE"));
					definitionDetailsVb.setAchievements(rs.getString("ACHIEVEMENTS"));
					definitionDetailsVb.setRemarks(rs.getString("REMARKS"));
					definitionDetailsVb.setSelfAppraisal(rs.getString("SELF_APP_COMMENTS"));
					definitionDetailsVb.setAppraiseeReviewStatus(rs.getInt("APPRAISEE_REVIEW_STATUS"));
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
		String query = "SELECT RTRIM(LTRIM(Format(C.FINAL_SCORE,'N2'))) FINAL_SCORE, C.FEEDBACK, C.ACTION_PLAN,C.COMMENTS,C.TRAINING_NEEDS,C.APPRAISEE_COMMENTS  FROM " +
				"KPI_APPRAISER_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? " +
				"AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? AND C.APPRAISER_STAFF_ID= ?";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setFinalScore(rs.getString("FINAL_SCORE"));
				pmTaskListVb.setFeedBack(rs.getString("FEEDBACK"));
				pmTaskListVb.setActionPlan(rs.getString("ACTION_PLAN"));
				pmTaskListVb.setComments(rs.getString("COMMENTS"));
				pmTaskListVb.setTrainingNeeds(rs.getString("TRAINING_NEEDS"));
				pmTaskListVb.setAppraiseeComments(rs.getString("APPRAISEE_COMMENTS"));
				return pmTaskListVb;
			}
		};
		Object objParams[] =  new Object[6];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getVersionId();
		objParams[4] = vObject.getStaffId();
		objParams[5] = vObject.getAppraiserId();
		List<PMTaskListVb> result = getJdbcTemplate().query(query,objParams,mapper);
		if(result != null && !result.isEmpty()){
			vObject.setFinalScore(result.get(0).getFinalScore());
			vObject.setFeedBack(result.get(0).getFeedBack());
			vObject.setActionPlan(result.get(0).getActionPlan());
			vObject.setComments(result.get(0).getComments());
			vObject.setTrainingNeeds(result.get(0).getTrainingNeeds());
			vObject.setAppraiseeComments(result.get(0).getAppraiseeComments());
			return vObject;
		}else{
			return null;
		}
	}
	public PMTaskListVb getQueryResultForRecommendationLevel1(PMTaskListVb vObject){
String query = "SELECT D.APPRAISER_STAFF_ID, C.FEEDBACK, C.ACTION_PLAN, C.COMMENTS, C.TRAINING_NEEDS, "+
		" C.APPRAISEE_COMMENTS FROM KPI_APPRAISER_RESULTS  AS C LEFT OUTER JOIN KPI_ROUTING  AS D "+
		" ON C.APPRAISER_STAFF_ID = D.APPRAISER_STAFF_ID AND C.COUNTRY = D.COUNTRY AND "+
		" C.LE_BOOK = D.LE_BOOK AND C.KPI_VERSION_ID = D.KPI_VERSION_ID AND C.DEFINITION_ID = D.DEFINITION_ID AND C.STAFF_ID = D.STAFF_ID"+
		" WHERE D.PARENT_SEQUENCE IS NOT NULL AND C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? AND C.KPI_VERSION_ID = ? AND C.STAFF_ID = ?";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setMakerName(rs.getString("APPRAISER_STAFF_ID"));
				pmTaskListVb.setFeedBackLevel1(rs.getString("FEEDBACK"));
				pmTaskListVb.setActionPlanLevel1(rs.getString("ACTION_PLAN"));
				pmTaskListVb.setGeneralCommentsLevel1(rs.getString("COMMENTS"));
				pmTaskListVb.setTrainingNeedsLevel1(rs.getString("TRAINING_NEEDS"));
				pmTaskListVb.setAppraiseeComments(rs.getString("APPRAISEE_COMMENTS"));
				return pmTaskListVb;
			}
		};
		Object objParams[] =  new Object[5];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getVersionId();
		objParams[4] = vObject.getStaffId();
		List<PMTaskListVb> result = getJdbcTemplate().query(query,objParams,mapper);
		if(result != null && !result.isEmpty()){
			vObject.setMakerName(result.get(0).getMakerName());
			vObject.setFeedBackLevel1(result.get(0).getFeedBackLevel1());
			vObject.setActionPlanLevel1(result.get(0).getActionPlanLevel1());
			vObject.setGeneralCommentsLevel1(result.get(0).getGeneralCommentsLevel1());
			vObject.setTrainingNeedsLevel1(result.get(0).getTrainingNeedsLevel1());
			vObject.setAppraiseeComments(result.get(0).getAppraiseeComments());
			return vObject;
		}else{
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
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	public int getStaffIdforVisionId(Long visionId) throws DataAccessException {
		String sql = "SELECT STAFF_ID FROM VISION_USERS WHERE VISION_ID ="+visionId+"";
		int i = getJdbcTemplate().queryForInt(sql);
		return i;
	}
	private int doUpdateProcessResult(PMTaskListVb vObject){
		/*String query = "UPDATE KPI_PROCESS_RESULTS KPR SET FINAL_SCORE= (ISNULL(OVERALL_SCORE,0)+ISNULL(COMMENDATION_SCORE,0)-ISNULL(DISCIPLINARY_SCORE,0)), " +
				"COMMENDATION_SCORE = (SELECT SUM(SCORE) FROM STAFF_APPRAISAL_Letters SAL, KPI_VERSIONS KPV " +
				"WHERE SAL.TYPE='C' AND SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY=KPR.COUNTRY AND SAL.LE_BOOK=KPR.LE_BOOK " +
				"AND KPV.COUNTRY=KPR.COUNTRY AND KPV.LE_BOOK=KPR.LE_BOOK AND KPV.KPI_VERSION_ID= KPR.KPI_VERSION_ID " +
				"AND SAL.issue_date BETWEEN KPV.START_DATE AND KPV.END_DATE), " +
				"DISCIPLINARY_SCORE=(SELECT SUM(SCORE) FROM STAFF_APPRAISAL_Letters SAL, KPI_VERSIONS KPV " +
				"WHERE SAL.TYPE='D' AND SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY=KPR.COUNTRY AND SAL.LE_BOOK=KPR.LE_BOOK " +
				"AND KPV.COUNTRY=KPR.COUNTRY AND KPV.LE_BOOK=KPR.LE_BOOK AND KPV.KPI_VERSION_ID= KPR.KPI_VERSION_ID " +
				"AND SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE), " +
				"OVERALL_SCORE = (SELECT SUM(FINAL_SCORE*ISNULL(APPRAISER_WEIGHTAGE,100))/SUM(ISNULL(APPRAISER_WEIGHTAGE,100)) FINAL_SCORE " +
				"FROM KPI_APPRAISER_RESULTS KAR, KPI_ROUTING KRT WHERE KAR.COUNTRY = KRT.COUNTRY " +
				"AND KAR.LE_BOOK= KRT.LE_BOOK AND KAR.KPI_VERSION_ID= KRT.KPI_VERSION_ID AND KAR.DEFINITION_ID= KRT.DEFINITION_ID " +
				"AND KAR.STAFF_ID= KRT.STAFF_ID AND KAR.APPRAISER_STAFF_ID=KRT.APPRAISER_STAFF_ID AND KAR.COUNTRY = KPR.COUNTRY AND KAR.LE_BOOK= KPR.LE_BOOK " +
				"AND KAR.KPI_VERSION_ID= KPR.KPI_VERSION_ID AND KAR.DEFINITION_ID= KPR.DEFINITION_ID AND KAR.STAFF_ID=KPR.STAFF_ID " +
				"AND KRT.ROUTING_STATUS= 0 AND KRT.PARENT_SEQUENCE IS NULL) " +
				"WHERE COUNTRY=? AND LE_BOOK=? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND  STAFF_ID = ? ";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);*/
		String query1="UPDATE KPI_PROCESS_RESULTS SET OVERALL_SCORE = (SELECT sum(KAR.FINAL_SCORE * isnull(KRT.APPRAISER_WEIGHTAGE, 100)) / sum(isnull(KRT.APPRAISER_WEIGHTAGE, 100)) AS FINAL_SCORE "+
				" FROM KPI_APPRAISER_RESULTS  AS KAR, KPI_ROUTING  AS KRT, KPI_PROCESS_DEF  AS KPD WHERE "+
				" KAR.COUNTRY = KRT.COUNTRY AND KAR.LE_BOOK = KRT.LE_BOOK AND KAR.KPI_VERSION_ID = KRT.KPI_VERSION_ID AND "+
				" KAR.DEFINITION_ID = KRT.DEFINITION_ID AND KAR.STAFF_ID = KRT.STAFF_ID AND KAR.APPRAISER_STAFF_ID = KRT.APPRAISER_STAFF_ID AND "+
				" KAR.COUNTRY = KPR.COUNTRY AND KAR.LE_BOOK = KPR.LE_BOOK AND KAR.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND "+
				" KAR.DEFINITION_ID = KPR.DEFINITION_ID AND KAR.STAFF_ID = KPR.STAFF_ID AND KRT.ROUTING_STATUS = 0 AND "+
				" KPR.COUNTRY = KAR.COUNTRY AND KPR.LE_BOOK = KAR.LE_BOOK AND KPR.DEFINITION_ID = KAR.DEFINITION_ID AND "+
				" KPR.KPI_VERSION_ID = KAR.KPI_VERSION_ID AND KPR.STAFF_ID = KAR.STAFF_ID AND KPD.COUNTRY = KAR.COUNTRY AND "+
				" KPD.LE_BOOK = KAR.LE_BOOK AND KPD.DEFINITION_ID = KAR.DEFINITION_ID AND KPD.KPI_VERSION_ID = KAR.KPI_VERSION_ID AND "+
				" KPD.STAFF_ID = KAR.STAFF_ID AND ((KPD.KPI_PROCESS_METHOD = 10 AND KRT.PARENT_SEQUENCE IS NULL) OR (KPD.KPI_PROCESS_METHOD = 20 AND KRT.ROUTE_TYPE = 'P')))"+
				" FROM KPI_PROCESS_RESULTS  AS KPR WHERE KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";
		String query2="UPDATE KPI_PROCESS_RESULTS SET DISCIPLINARY_SCORE = (SELECT sum(SAL.SCORE) AS expr "+ 
				" FROM STAFF_APPRAISAL_LETTERS  AS SAL, KPI_VERSIONS  AS KPV WHERE SAL.TYPE = 'D' AND "+
				" SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY = KPR.COUNTRY AND SAL.LE_BOOK = KPR.LE_BOOK AND "+
				" KPV.COUNTRY = KPR.COUNTRY AND KPV.LE_BOOK = KPR.LE_BOOK AND KPV.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND "+
				" SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE ) FROM KPI_PROCESS_RESULTS  AS KPR "+
				" WHERE KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";
		String query3="UPDATE KPI_PROCESS_RESULTS SET COMMENDATION_SCORE = (SELECT sum(SAL.SCORE) AS expr "+
				" FROM STAFF_APPRAISAL_LETTERS  AS SAL, KPI_VERSIONS  AS KPV WHERE SAL.TYPE = 'C' AND "+
				" SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY = KPR.COUNTRY AND SAL.LE_BOOK = KPR.LE_BOOK AND "+
				" KPV.COUNTRY = KPR.COUNTRY AND KPV.LE_BOOK = KPR.LE_BOOK AND KPV.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND "+
				" SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE ) FROM KPI_PROCESS_RESULTS  AS KPR"+
				" WHERE KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";
		String query4="UPDATE KPI_PROCESS_RESULTS SET "+ 
				      "FINAL_SCORE= (ISNULL(OVERALL_SCORE,0)+ISNULL(COMMENDATION_SCORE,0)-ISNULL(DISCIPLINARY_SCORE,0)) "+
				      "WHERE COUNTRY=? AND LE_BOOK=? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? ";
		/*String query5="UPDATE KPI_PROCESS_RESULTS KPR SET "+ 
	      "RATING= (SELECT ((FINAL_SCORE-RANGE_FROM)*(0.999/(RANGE_TO-RANGE_FROM)))+VALUE RATING " +
	      "FROM KPI_PROCESS_RESULTS T1 , KPI_RT_DETAILS KRD WHERE  T1.FINAL_SCORE >= KRD.RANGE_FROM " +
	      "AND T1.FINAL_SCORE<= KRD.RANGE_TO AND T1.COUNTRY=KPR.COUNTRY AND T1.LE_BOOK=KPR.LE_BOOK " +
	      "AND T1.DEFINITION_ID = KPR.DEFINITION_ID AND T1.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND T1.STAFF_ID = KPR.STAFF_ID) "+
	      "WHERE COUNTRY=? AND LE_BOOK=? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? ";*/
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId()};
		retVal = getJdbcTemplate().update(query1,args);
		retVal = getJdbcTemplate().update(query2,args);
		retVal = getJdbcTemplate().update(query3,args);
		/*retVal = getJdbcTemplate().update(query4,args);*/
		return getJdbcTemplate().update(query4,args);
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
	private int doInsertionProcessResultDetailsForSelf(PMTaskListVb vObject, KPIProcessDefinitionDetailsVb vObjectDetails){
		String query = "Insert Into KPI_PROCESS_RESULTS_DET(COUNTRY,LE_BOOK,DEFINITION_ID,KPI_VERSION_ID,STAFF_ID,APPRAISER_STAFF_ID,KPI_ID,VALUE," +
				"COMPUTED_VALUE,COMPUTED_WEIGHTAGE,SELF_APP_COMMENTS,KPI_RESULT_STATUS_NT,KPI_RESULT_STATUS," +
				"RECORD_INDICATOR_NT,RECORD_INDICATOR,MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION," +
				"APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS) "+
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?)";
		Object[] args = {vObject.getCounrty(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId(),vObject.getAppraiserId(), vObjectDetails.getKpiId(), vObjectDetails.getScore(),
				vObjectDetails.getComputedValue(),vObjectDetails.getComputedWeightage(), 
				vObjectDetails.getSelfAppraisal(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObjectDetails.getAppraiseeReviewStatusNt(),
				vObjectDetails.getAppraiseeReviewStatus()}; 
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
		String query = "update KPI_ROUTING set ASSESSTMENT_STATUS = ?, DATE_LAST_MODIFIED= GetDate(), " +
				"COMPLETION_DATE = (CASE WHEN 3 = ? THEN  GetDate() ELSE  NULL END ) " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ?  AND STAFF_ID = ? " +
				" AND APPRAISER_STAFF_ID = ?";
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
		String query = "INSERT KPI_ROUTING(COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, "+
			" ROUTING_SEQUENCE, APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, "+
			" ROUTING_STATUS_NT, ROUTING_STATUS, APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, RECORD_INDICATOR_NT, RECORD_INDICATOR, "+
			" MAKER, VERIFIER, INTERNAL_STATUS, ASSESSMENT_END_DATE, DATE_LAST_MODIFIED, DATE_CREATION, APPRAISE_REVIEW_COMMENTS, "+
			" APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT)VALUES "+
			" (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,GetDate(),GetDate(),?,?,?,?,?)";
		if(vObject.getParentSequence() == null)
			vObject.setParentSequence("");
		if(vObject.getAppraiseReviewComments() == null)
			vObject.setAppraiseReviewComments("");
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
		String query =  "SELECT COUNT(1) FROM KPI_ROUTING KR " +
				"WHERE KR.COUNTRY = ? AND KR.LE_BOOK = ? AND KR.KPI_VERSION_ID = ? " +
				"AND KR.STAFF_ID = ? AND KR.DEFINITION_ID = ? AND KR.ASSESSTMENT_STATUS <>3 AND ROUTING_STATUS= 0 AND ISNULL(KR.PARENT_SEQUENCE,0) <= 2 ";
		Object[] args = {vObject.getCounrty(), vObject.getLeBook(), vObject.getVersionId(), 
				vObject.getStaffId(), vObject.getDefinitionId()};  
		return getJdbcTemplate().queryForLong(query,args);
	}
	private int updateKpiRoutingRouteType(PMTaskListVb vObject){
		String query = "update KPI_ROUTING set " +
				"ROUTE_TYPE=(CASE WHEN STAFF_ID =APPRAISER_STAFF_ID AND 3=? THEN 'S' ELSE 'P' END) " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ?  AND STAFF_ID = ? " +
				" AND APPRAISER_STAFF_ID = ?";
		Object[] args = {vObject.getAssessmentStatus(), 
				vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId(),vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private int getMaxOfRoutingSequence(PMTaskListVb vObject){
		String query =  "SELECT MAX(ROUTING_SEQUENCE) FROM KPI_ROUTING WHERE COUNTRY= ? AND LE_BOOK= ? " +
				"AND DEFINITION_ID = ? AND KPI_VERSION_ID= ? AND STAFF_ID= ? ";
		Object[] args = {vObject.getCounrty(), vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(), 
				vObject.getStaffId()};  
		return getJdbcTemplate().queryForInt(query,args);
	}
	private int updateKpiRoutingTypeForSupervisor(PMTaskListVb vObject, PMTaskListVb appraiserStaff){
		String query = "update KPI_ROUTING set DATE_LAST_MODIFIED= GetDate(), " +
				"ROUTE_TYPE= 'P' " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ?  AND STAFF_ID = ? " +
				" AND APPRAISER_STAFF_ID = ?";
		Object[] args = {
				vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId(),appraiserStaff.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	private PMTaskListVb getNextLevelAppraiserStaff(final PMTaskListVb vObject){
		String query ="SELECT APPRAISER_STAFF_ID FROM  KPI_ROUTING T2 WHERE PARENT_SEQUENCE=( "+
				"SELECT ROUTING_SEQUENCE FROM KPI_ROUTING T1 WHERE T1.COUNTRY = ? AND T1.LE_BOOK = ? "+
				"AND T1.DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND T1.STAFF_ID=? " +
				"AND T1.APPRAISER_STAFF_ID=?) AND T2.COUNTRY = ? AND T2.LE_BOOK = ? "+
				"AND T2.DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND T2.STAFF_ID=? ";
			
		Object[] args = {vObject.getCounrty(), vObject.getLeBook(), vObject.getDefinitionId(), vObject.getVersionId(),
		vObject.getStaffId(), vObject.getAppraiserId(), vObject.getCounrty(), vObject.getLeBook(), 
		vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId()};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setAppraiserId(rs.getString("APPRAISER_STAFF_ID"));
				pmTaskListVb.setStaffId(vObject.getStaffId());
				return pmTaskListVb;
			}
		};
		List<PMTaskListVb> result= getJdbcTemplate().query(query,args,mapper);
		if(result != null && !result.isEmpty()){
			return result.get(0);
		}
		return null;
	}
	private List<KPIProcessRoutingVb> getKpiRoutings(PMTaskListVb vObject){
		final int intKeyFieldsCount = 6;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
				"APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, " +
				"Format(ASSESSMENT_END_DATE, 'MM-dd-yyyy') ASSESSMENT_END_DATE, Format(COMPLETION_DATE, 'dd-MM-yyyy') COMPLETION_DATE, ROUTING_STATUS_NT, ROUTING_STATUS," +
				"APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, MAKER, VERIFIER, RECORD_INDICATOR_NT," +
				"RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS," +
				"APPRAISE_REVIEW_COMMENTS, APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT" +
				" From KPI_ROUTING TAppr " + 
				"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ? ");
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
	private int updateKpiRoutingMeth20(PMTaskListVb vObject,String status){
		String query = "update KPI_ROUTING set ASSESSTMENT_STATUS = ?, DATE_LAST_MODIFIED= GetDate(),  " +
				"APPRISEE_REJECT_COUNT = (ISNULL(APPRISEE_REJECT_COUNT,0)+1), " +
				"COMPLETION_DATE = (CASE WHEN 3 = ? THEN  GetDate() ELSE  NULL END ), " +
				"ROUTE_TYPE=? " +
				"WHERE COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ?  AND STAFF_ID = ? " +
				" AND APPRAISER_STAFF_ID = ?";
		Object[] args = {vObject.getAssessmentStatus(), vObject.getAssessmentStatus(), status, vObject.getCounrty(),vObject.getLeBook(), 
				vObject.getDefinitionId(), vObject.getVersionId(), vObject.getStaffId(),vObject.getAppraiserId()};  
		return getJdbcTemplate().update(query,args);
	}
	/*@Transactional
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
					if(vObject.isAllowSelfAppraisal()){
						detailVb.setAppraiseeReviewStatus(0);
					}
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
			retVal = updateKpiRouting(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//Update PROCESS_STATUS in KPI_PROCESS_DEF
			int status = countOfRoutingByCompletedStatus(vObject) >0 ? 4 : 5;
			vObject.setProcessStatus(status);
			retVal = updateKpiProcessDef(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(vObject.getAssessmentStatus() == 4){
				//If the assessment status is 4 then email to the Appraise
				insertEmailSchedule(vObject, 7, vObject.getAppraiserId(), vObject.getStaffId(), false);
			}else if(vObject.getAssessmentStatus() == 2){
				//If Assessment status is 2 which means the User Saved and the reminder need to be sent next day
				insertEmailSchedule(vObject, 4, vObject.getAppraiserId(), vObject.getStaffId(), false);
			}else if(vObject.getProcessStatus() == 5){
				//if process status is 5 all the appraisers completed and email to HR
				insertEmailSchedule(vObject, 5, null, vObject.getStaffId(), false);
			}else if(vObject.getAssessmentStatus() == 3){
				//Only this Appraiser completed and the entry should be deleted
				insertEmailSchedule(vObject, 4, vObject.getAppraiserId(), vObject.getStaffId(), true);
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
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}*/
	@Transactional
	public ExceptionCode saveOrUpdate(PMTaskListVb vObject, List<KPIProcessDefinitionDetailsVb> vObjectDetails) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		try {
			// Save the Results to the KPI_PROCESS_RESULTS, KPI_PROCESS_RESULTS_DET, KPI_APPRAISER_RESULTS
			vObject.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			if(getCountOfKpiProcessResults(vObject) <=0){
				//Insert
				retVal = doInsertionProcessResult(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			
			//Delete all the records before Insert from result details
			deleteProcessResultDetails(vObject);
			for(KPIProcessDefinitionDetailsVb detailVb : vObjectDetails){
				if (ValidationUtil.isValid(detailVb.getKpiId())){
					detailVb.setMaker(vObject.getVerifier());
					detailVb.setVerifier(vObject.getVerifier());
					/*if(vObject.isAllowSelfAppraisal()){
						detailVb.setAppraiseeReviewStatus(0);
					}*/
					if(vObject.getProcessMethod() == 20 && vObject.getStaffId().equalsIgnoreCase(vObject.getAppraiserId())){
						retVal = doInsertionProcessResultDetailsForSelf(vObject, detailVb);
					}else{
						retVal = doInsertionProcessResultDetails(vObject, detailVb);
					}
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
			//Update KPI_ROUTING COMPLETION_DATE if the assessment_status is 3
			retVal = updateKpiRouting(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = doUpdateProcessResult(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = updateKpiRoutingRouteType(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//Update PROCESS_STATUS in KPI_PROCESS_DEF
			int status = countOfRoutingByCompletedStatus(vObject) >0 ? 4 : 5;
			vObject.setProcessStatus(status);
			retVal = updateKpiProcessDef(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(vObject.getAssessmentStatus() == 4){
				//If the assessment status is 4 then email to the Appraise
				if(vObject.getProcessMethod() ==20)
					insertEmailSchedule(vObject, 3, vObject.getStaffId(), vObject.getAppraiserId(), true);
				insertEmailSchedule(vObject, 7, vObject.getAppraiserId(), vObject.getStaffId(), false);
			}else if(vObject.getAssessmentStatus() == 2){
				//If Assessment status is 2 which means the User Saved and the reminder need to be sent next day
				insertEmailSchedule(vObject, 4, vObject.getAppraiserId(), vObject.getStaffId(), false);
			}else if(vObject.getProcessStatus() == 5){
				//if process status is 5 all the appraisers completed and email to HR
				int staffId = getStaffIdforVisionId(vObject.getMaker());
				insertEmailSchedule(vObject, 5, null,Integer.toString(staffId), false);
			}else if(vObject.getAssessmentStatus() == 3){
				if(vObject.getProcessMethod() ==20 && vObject.getStaffId().equalsIgnoreCase(vObject.getAppraiserId())){
					//Email to the Next Level Supervisor for the Method 20 as staff completed self Appraisal
					PMTaskListVb appraiserStaffId = getNextLevelAppraiserStaff(vObject);
					if(appraiserStaffId != null && ValidationUtil.isValid(appraiserStaffId.getAppraiserId())){
						updateKpiRoutingTypeForSupervisor(vObject,appraiserStaffId);
						insertEmailSchedule(vObject, 3, appraiserStaffId.getAppraiserId(), vObject.getStaffId(), true);
						insertEmailSchedule(vObject, 3, vObject.getStaffId(), appraiserStaffId.getAppraiserId(), false);
					}
				}else{
					//Only this Appraiser completed and the entry should be deleted
					insertEmailSchedule(vObject, 4, vObject.getAppraiserId(), vObject.getStaffId(), true);
				}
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
		String query = "SELECT ISNULL(VALUE,24) FROM VISION_VARIABLES WHERE VARIABLE = 'KPI_EMAIL_INTERVAL_IN_HR'";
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
	@Transactional
	public ExceptionCode updateSelfAppraiselReviewStatus(PMTaskListVb vObject,  List<KPIProcessDefinitionDetailsVb> vObjectDetails, 
			String appraiserRejectCountLimit) {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Save";
		strErrorDesc  = "";
		strCurrentOperation = "Save";
		setServiceDefaults();
		PMTaskListVb appraiserStaffId = null;
		try {
			int kpiRejectCnt = 0;
			for(KPIProcessDefinitionDetailsVb detailVb : vObjectDetails){
				if(ValidationUtil.isValid(detailVb.getKpiId())){
					if(detailVb.getAppraiseeReviewStatus() == 2){
						kpiRejectCnt++;
					}
					detailVb.setVerifier(getIntCurrentUserId());
					retVal = updateProcessResultDetails(vObject, detailVb);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			doUpdateAppraiseeComments(vObject);
			if(vObject.getProcessMethod() ==20){
				if(kpiRejectCnt != 0){
					updateKpiRouting1(vObject);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					
					List<KPIProcessRoutingVb> routingList = getKpiRoutings(vObject);
					if(routingList != null && routingList.size()>0){
						KPIProcessRoutingVb oldRouteVb = routingList.get(0);
						int rejctCnt = 2;
						if(ValidationUtil.isValidId(appraiserRejectCountLimit)){
							rejctCnt = Integer.parseInt(appraiserRejectCountLimit);
						}
						if(oldRouteVb.getAppriseeRejectCount() >= rejctCnt){
							//If the Appraisee Rejects/Rejects then Email to the Next Supervision
							//Email to the Next Level Supervisor for the Method 20
							appraiserStaffId = getNextLevelAppraiserStaff(vObject);
							if(ValidationUtil.isValid(appraiserStaffId.getAppraiserId())){
								updateKpiRoutingTypeForSupervisor(vObject,appraiserStaffId);
								updateKpiRoutingMeth20(vObject,"S");
								vObject.setProcessStatus(4);
								retVal = updateKpiProcessDef(vObject);
								if (retVal != Constants.SUCCESSFUL_OPERATION){
									exceptionCode = getResultObject(retVal);
									throw buildRuntimeCustomException(exceptionCode);
								}
								insertEmailSchedule(vObject, 3, appraiserStaffId.getAppraiserId(), vObject.getStaffId(), true);
								insertEmailSchedule(vObject, 3, vObject.getStaffId(), appraiserStaffId.getAppraiserId(), false);
							}else{
								insertEmailSchedule(vObject, 5, null, vObject.getStaffId(), false);
								vObject.setProcessStatus(5);
								retVal = updateKpiProcessDef(vObject);
								if (retVal != Constants.SUCCESSFUL_OPERATION){
									exceptionCode = getResultObject(retVal);
									throw buildRuntimeCustomException(exceptionCode);
								}
							}
						 }else{
							 insertEmailSchedule(vObject, 8, vObject.getStaffId(), vObject.getAppraiserId(), false);
						 }
					 }
				}else{
					appraiserStaffId = getNextLevelAppraiserStaff(vObject);
					if(appraiserStaffId != null && ValidationUtil.isValid(appraiserStaffId.getAppraiserId())){
						updateKpiRoutingTypeForSupervisor(vObject,appraiserStaffId);
						updateKpiRoutingMeth20(vObject,"S");
						insertEmailSchedule(vObject, 3, appraiserStaffId.getAppraiserId(), vObject.getStaffId(), true);
						insertEmailSchedule(vObject, 3, vObject.getStaffId(), appraiserStaffId.getAppraiserId(), false);
						vObject.setProcessStatus(4);
						retVal = updateKpiProcessDef(vObject);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
					}else{
						//If the process status is Completed then email to the HR
						updateKpiRoutingMeth20(vObject,"P");
						insertEmailSchedule(vObject, 5, null, vObject.getStaffId(), false);
						vObject.setProcessStatus(5);
						retVal = updateKpiProcessDef(vObject);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
				}
			}else{
				updateForProcessMethod10(vObject, vObjectDetails, appraiserRejectCountLimit, kpiRejectCnt);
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
	private void updateForProcessMethod10(PMTaskListVb vObject,  List<KPIProcessDefinitionDetailsVb> vObjectDetails, 
			String appraiserRejectCountLimit, int kpiRejectCnt){
	ExceptionCode exceptionCode = null;
	KPIProcessRoutingVb newRouteVb = null;
	if(kpiRejectCnt == 0){
		//Update KPI_ROUTING COMPLETION_DATE if the assessment_status is 3
		retVal = updateKpiRouting(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		//insert new record into the Routing table of the superviser of the Appraiser
		List<KPIProcessRoutingVb> routingList = getKpiRoutings(vObject);
		if(routingList != null && routingList.size()>0){
			DeepCopy<KPIProcessRoutingVb> deepCopy = new DeepCopy<KPIProcessRoutingVb>();
			KPIProcessRoutingVb oldRouteVb = routingList.get(0);
			// get the reporting line for that staff and insert into routing table with Allow Self Appraisal is N.
			String reportingLine = getQueryResultReportingLine(vObject);
			if(reportingLine != null && !"NA".equalsIgnoreCase(reportingLine) && !reportingLine.equalsIgnoreCase(vObject.getAppraiserId())){
				int maxRoutingSeq = getMaxOfRoutingSequence(vObject)+1;
				newRouteVb = deepCopy.copy(oldRouteVb); 
				newRouteVb.setAppraiserStaffId(reportingLine);
				newRouteVb.setRoutingSequence(""+maxRoutingSeq);
				newRouteVb.setAllowSelfAppraisal("N");
				newRouteVb.setAssessmentStatsus(1);
				newRouteVb.setAppriseeRejectCount(0);
				retVal = doInsertRouting(newRouteVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// update the parent sequence with the reporting line sequence. 
				oldRouteVb.setAppraiserStaffId(vObject.getAppraiserId());
				oldRouteVb.setParentSequence(""+maxRoutingSeq);
				retVal = doUpdateRoutingParentSequence(oldRouteVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// get the KPI Routing Detils for the Appraiser Staff, and insert for new Appraiser Staff Id in Routing Details table
				KPIProcessRoutingDetailsVb tempVb = new KPIProcessRoutingDetailsVb();
				tempVb.setCountry(vObject.getCounrty());
				tempVb.setLeBook(vObject.getLeBook());
				tempVb.setKpiProcessDefId(oldRouteVb.getKpiProcessDefId());
				tempVb.setKpiVersionId(oldRouteVb.getKpiVersionId());
				tempVb.setStaffId(vObject.getStaffId());
				tempVb.setAppraiserStaffId(oldRouteVb.getAppraiserStaffId());
				// inserting KPI Process Routing Details
				doInsertionKpiRoutingDetails(tempVb, newRouteVb.getAppraiserStaffId());
				// inserting KPI Appriser Result 
				//doInsertionKpiAppriserResults(tempVb, newRouteVb.getAppraiserStaffId());
				// inserting KPI Process Result Details 
				doInsertionKpiProcessResultsDet(tempVb, newRouteVb.getAppraiserStaffId());
			}else{
				logger.error("Reporting line not maintained for the Appraiser["+vObject.getStaffId()+"]");
			}
		}
	}else{
		// update the Appraiser Reject count in Routing Table 
		retVal = updateKpiRouting1(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		//check the  reject count == 2 then insert new record into the Routing table of the superviser
		 List<KPIProcessRoutingVb> routingList = getKpiRoutings(vObject);
		 if(routingList != null && routingList.size()>0){
			 DeepCopy<KPIProcessRoutingVb> deepCopy = new DeepCopy<KPIProcessRoutingVb>();
			 KPIProcessRoutingVb oldRouteVb = routingList.get(0);
			 int rejctCnt = 2;
			 if(ValidationUtil.isValidId(appraiserRejectCountLimit)){
				 rejctCnt = Integer.parseInt(appraiserRejectCountLimit);
			 }
			 if(oldRouteVb.getAppriseeRejectCount() >= rejctCnt){
				// get the reporting line for that staff and insert into routing table with Allow Self Appraisal is N.
				String reportingLine = getQueryResultReportingLine(vObject);
				if(reportingLine== null || "NA".equalsIgnoreCase(reportingLine) || reportingLine.equalsIgnoreCase(vObject.getAppraiserId())){
					throw new RuntimeCustomException("Reporting line not maintained for the Appraiser.");
				}
				int maxRoutingSeq = getMaxOfRoutingSequence(vObject)+1;
				newRouteVb = deepCopy.copy(oldRouteVb); 
				newRouteVb.setAppraiserStaffId(reportingLine);
				newRouteVb.setRoutingSequence(""+maxRoutingSeq);
				newRouteVb.setAllowSelfAppraisal("N");
				newRouteVb.setAssessmentStatsus(1);
				newRouteVb.setAppriseeRejectCount(0);
				retVal = doInsertRouting(newRouteVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// update the parent sequence with the reporting line sequence. 
				oldRouteVb.setAppraiserStaffId(vObject.getAppraiserId());
				oldRouteVb.setParentSequence(""+maxRoutingSeq);
				retVal = doUpdateRoutingParentSequence(oldRouteVb);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// get the KPI Routing Detils for the Appraiser Staff, and insert for new Appraiser Staff Id in Routing Details table
				KPIProcessRoutingDetailsVb tempVb = new KPIProcessRoutingDetailsVb();
				tempVb.setCountry(vObject.getCounrty());
				tempVb.setLeBook(vObject.getLeBook());
				tempVb.setKpiProcessDefId(oldRouteVb.getKpiProcessDefId());
				tempVb.setKpiVersionId(oldRouteVb.getKpiVersionId());
				tempVb.setStaffId(vObject.getStaffId());
				tempVb.setAppraiserStaffId(oldRouteVb.getAppraiserStaffId());
				// inserting KPI Process Routing Details
				doInsertionKpiRoutingDetails(tempVb, newRouteVb.getAppraiserStaffId());
				// inserting KPI Appriser Result 
				//doInsertionKpiAppriserResults(tempVb, newRouteVb.getAppraiserStaffId());
				// inserting KPI Process Result Details 
				doInsertionKpiProcessResultsDet(tempVb, newRouteVb.getAppraiserStaffId());
			 }
		 }
	}
	//Update PROCESS_STATUS in KPI_PROCESS_DEF
	int status = countOfRoutingByCompletedStatus(vObject) >0 ? 4 : 5;
	vObject.setProcessStatus(status);
	retVal = updateKpiProcessDef(vObject);
	if (retVal != Constants.SUCCESSFUL_OPERATION){
		exceptionCode = getResultObject(retVal);
		throw buildRuntimeCustomException(exceptionCode);
	}
	if(vObject.getAssessmentStatus() == 5){
		//If the assessment status is Appraisee Rejected then email to the Appraiser
		insertEmailSchedule(vObject, 8, vObject.getStaffId(), vObject.getAppraiserId(), false);
	}else if(vObject.getProcessStatus() == 5){
		//If the process status is Completed then email to the HR
		insertEmailSchedule(vObject, 5, null, vObject.getStaffId(), false);
	}else if(newRouteVb != null){
		insertEmailSchedule(vObject, 3, newRouteVb.getStaffId(),newRouteVb.getAppraiserStaffId(), false);
	}
}
	@Override
	protected void setServiceDefaults(){
		serviceName = "PMTaskList";
		serviceDesc = "PM Task List";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	public KPIEmailScheduleDao getKpiEmailScheduleDao() {
		return kpiEmailScheduleDao;
	}

	public void setKpiEmailScheduleDao(KPIEmailScheduleDao kpiEmailScheduleDao) {
		this.kpiEmailScheduleDao = kpiEmailScheduleDao;
	}
	
	public int doInsertionKpiRoutingDetails(KPIProcessRoutingDetailsVb vObject, String newAppraiserId){
		String query = "INSERT KPI_ROUTING_DET(COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, "+
		" STAFF_ID, KPI_ID, APPRAISER_STAFF_ID, DATE_LAST_MODIFIED, DATE_CREATION)"+
		" (SELECT KPI_ROUTING_DET.COUNTRY, KPI_ROUTING_DET.LE_BOOK, KPI_ROUTING_DET.DEFINITION_ID, "+
		" KPI_ROUTING_DET.KPI_VERSION_ID, KPI_ROUTING_DET.STAFF_ID, KPI_ROUTING_DET.KPI_ID, "+
		" ? AS APPRAISER_STAFF_ID, getdate(),getdate() FROM KPI_ROUTING_DET WHERE KPI_ROUTING_DET.DEFINITION_ID = ? AND "+
		" KPI_ROUTING_DET.COUNTRY = ? AND KPI_ROUTING_DET.LE_BOOK = ? AND KPI_ROUTING_DET.STAFF_ID = ? AND KPI_ROUTING_DET.KPI_VERSION_ID = ? AND "+
		" KPI_ROUTING_DET.APPRAISER_STAFF_ID = ? )";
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
		String query = "INSERT KPI_PROCESS_RESULTS_DET(COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, "+
			" APPRAISER_STAFF_ID, KPI_ID, VALUE, COMPUTED_VALUE, COMPUTED_WEIGHTAGE, SELF_APP_COMMENTS, REMARKS, ACHIEVEMENTS, "+
			" KPI_RESULT_STATUS_NT, KPI_RESULT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,"+
			" DATE_LAST_MODIFIED, DATE_CREATION, APPRAISEE_REVIEW_STATUS_NT, APPRAISEE_REVIEW_STATUS) "+
			" (SELECT KPI_PROCESS_RESULTS_DET.COUNTRY, KPI_PROCESS_RESULTS_DET.LE_BOOK, KPI_PROCESS_RESULTS_DET.DEFINITION_ID, "+
			" KPI_PROCESS_RESULTS_DET.KPI_VERSION_ID, KPI_PROCESS_RESULTS_DET.STAFF_ID, ? AS APPRAISER_STAFF_ID, "+
			" KPI_PROCESS_RESULTS_DET.KPI_ID, KPI_PROCESS_RESULTS_DET.VALUE, KPI_PROCESS_RESULTS_DET.COMPUTED_VALUE,"+
			" KPI_PROCESS_RESULTS_DET.COMPUTED_WEIGHTAGE, KPI_PROCESS_RESULTS_DET.SELF_APP_COMMENTS, KPI_PROCESS_RESULTS_DET.REMARKS, "+
			" KPI_PROCESS_RESULTS_DET.ACHIEVEMENTS, KPI_PROCESS_RESULTS_DET.KPI_RESULT_STATUS_NT, KPI_PROCESS_RESULTS_DET.KPI_RESULT_STATUS,"+
			" KPI_PROCESS_RESULTS_DET.RECORD_INDICATOR_NT, KPI_PROCESS_RESULTS_DET.RECORD_INDICATOR, KPI_PROCESS_RESULTS_DET.MAKER,"+
			" KPI_PROCESS_RESULTS_DET.VERIFIER, KPI_PROCESS_RESULTS_DET.INTERNAL_STATUS, KPI_PROCESS_RESULTS_DET.DATE_LAST_MODIFIED,"+
			" KPI_PROCESS_RESULTS_DET.DATE_CREATION, KPI_PROCESS_RESULTS_DET.APPRAISEE_REVIEW_STATUS_NT, "+
			" KPI_PROCESS_RESULTS_DET.APPRAISEE_REVIEW_STATUS   FROM KPI_PROCESS_RESULTS_DET  "+
			" WHERE KPI_PROCESS_RESULTS_DET.DEFINITION_ID = ? AND KPI_PROCESS_RESULTS_DET.COUNTRY = ? AND "+
			" KPI_PROCESS_RESULTS_DET.LE_BOOK = ? AND KPI_PROCESS_RESULTS_DET.STAFF_ID = ? AND KPI_PROCESS_RESULTS_DET.KPI_VERSION_ID = ? "+
			" AND KPI_PROCESS_RESULTS_DET.APPRAISER_STAFF_ID = ? ) ";
		Object[] args = {newAppraiserId, vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getStaffId(), vObject.getKpiVersionId(), vObject.getAppraiserStaffId()};
			return getJdbcTemplate().update(query,args);
	}
//	To get the 2nd Level Appraiser Id and to get the the Recommendations fields data  
	public String getAppraiserStaffLevel2(PMTaskListVb vObject) throws DataAccessException {
		if(!ValidationUtil.isValid(vObject)){
			return null;
		}
		String sql = "SELECT TOP (1) fci.APPRAISER_STAFF_ID FROM (SELECT TOP 9223372036854775807 KPI_ROUTING.APPRAISER_STAFF_ID"+
			" FROM KPI_ROUTING WHERE KPI_ROUTING.COUNTRY = ? AND KPI_ROUTING.LE_BOOK = ? AND KPI_ROUTING.STAFF_ID = ? AND "+
			" KPI_ROUTING.KPI_VERSION_ID = ? AND KPI_ROUTING.DEFINITION_ID = ? AND KPI_ROUTING.PARENT_SEQUENCE IS NULL"+
			" ORDER BY KPI_ROUTING.ROUTING_SEQUENCE )  AS fci ";
		Object[] lParams = new Object[5];
		lParams[0] = vObject.getCounrty();
		lParams[1] = vObject.getLeBook();
		lParams[2] = vObject.getStaffId();
		lParams[3] = vObject.getVersionId();
		lParams[4] = vObject.getDefinitionId();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setVerifierName(rs.getString("APPRAISER_STAFF_ID"));
				return pmTaskListVb;
			}
		};
		List<PMTaskListVb> selfAppList = getJdbcTemplate().query(sql, lParams, mapper);
		if(selfAppList != null && !selfAppList.isEmpty()){
			return selfAppList.get(0).getVerifierName();
		}
		return null;
	}
	public PMTaskListVb getQueryResultForRecommendationLevel2(PMTaskListVb vObject,String appraiserId){
		String query = "select C.APPRAISER_STAFF_ID,C.FEEDBACK, C.ACTION_PLAN,C.COMMENTS," +
										"C.TRAINING_NEEDS,C.APPRAISEE_COMMENTS  FROM KPI_Appraiser_RESULTS C " +
										"WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? "+
										"AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? AND C.APPRAISER_STAFF_ID = ?";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PMTaskListVb pmTaskListVb = new PMTaskListVb();
				pmTaskListVb.setMakerName(rs.getString("APPRAISER_STAFF_ID"));
				pmTaskListVb.setFeedBackLevel1(rs.getString("FEEDBACK"));
				pmTaskListVb.setActionPlanLevel1(rs.getString("ACTION_PLAN"));
				pmTaskListVb.setGeneralCommentsLevel1(rs.getString("COMMENTS"));
				pmTaskListVb.setTrainingNeedsLevel1(rs.getString("TRAINING_NEEDS"));
				pmTaskListVb.setAppraiseeCommentsLevel1(rs.getString("APPRAISEE_COMMENTS"));
				return pmTaskListVb;
			}
		};
		Object objParams[] =  new Object[6];
		objParams[0] = vObject.getCounrty();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getDefinitionId();
		objParams[3] = vObject.getVersionId();
		objParams[4] = vObject.getStaffId();
		objParams[5] = appraiserId;
		List<PMTaskListVb> result = getJdbcTemplate().query(query,objParams,mapper);
		if(result != null && !result.isEmpty()){
			vObject.setMakerName(result.get(0).getMakerName());
			vObject.setFeedBackLevel1(result.get(0).getFeedBackLevel1());
			vObject.setActionPlanLevel1(result.get(0).getActionPlanLevel1());
			vObject.setGeneralCommentsLevel1(result.get(0).getGeneralCommentsLevel1());
			vObject.setTrainingNeedsLevel1(result.get(0).getTrainingNeedsLevel1());
			vObject.setAppraiseeCommentsLevel1(result.get(0).getAppraiseeCommentsLevel1());
			return vObject;
		}else{
			return null;
		}
	}
}
