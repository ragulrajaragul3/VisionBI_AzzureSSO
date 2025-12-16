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
import com.vision.vb.KPIProcessRoutingVb;

public class KPIProcessRoutingDao extends AbstractDao<KPIProcessRoutingVb>{
	
	@Override
	protected RowMapper getMapper(){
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
				kpiProcessRoutingVb.setAppraiserStaffName(rs.getString("APPRAISER_STAFF_NAME"));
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
				if(rs.getString("APPRAISER_WEIGHTAGE")!=null){
					kpiProcessRoutingVb.setAppraiserWeightage(rs.getString("APPRAISER_WEIGHTAGE"));
				}else{
					kpiProcessRoutingVb.setAppraiserWeightage("");
				}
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
				return kpiProcessRoutingVb;
			}
		};
		return mapper;
	}	
	
	public List<KPIProcessRoutingVb> getQueryResults(KPIProcessRoutingVb dObj, boolean oucLvelSelected){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.KPI_VERSION_ID, TAppr.STAFF_ID, TAppr.ROUTING_SEQUENCE, " +
		"TAppr.APPRAISER_STAFF_ID, (SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.APPRAISER_STAFF_ID) AS APPRAISER_STAFF_NAME" +
		", TAppr.ROUTE_TYPE, TAppr.ALLOW_SELF_APPRAISAL, TAppr.ASSESSTMENT_STATUS_NT, TAppr.ASSESSTMENT_STATUS, " +
		"Format(TAppr.ASSESSMENT_END_DATE, 'DD-MM-RRRR') ASSESSMENT_END_DATE, Format(TAppr.COMPLETION_DATE, 'DD-MM-RRRR') COMPLETION_DATE, TAppr.ROUTING_STATUS_NT, TAppr.ROUTING_STATUS" +
		", RTRIM(LTRIM(format((TAppr.APPRAISER_WEIGHTAGE),'N2'))) as APPRAISER_WEIGHTAGE, TAppr.ALLOW_APPRAISER_WEIGHTAGE," +
		"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
		"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS, " +
		"TAppr.APPRAISE_REVIEW_COMMENTS, TAppr.APPRISEE_REVIEW_STATUS_NT, TAppr.APPRISEE_REVIEW_STATUS, TAppr.PARENT_SEQUENCE, TAppr.APPRISEE_REJECT_COUNT" +
		" From KPI_ROUTING TAppr  ");
		StringBuffer strBufPending = new StringBuffer("SELECT DISTINCT KPR.ALLOW_SELF_APPRAISAL FROM KPI_ROUTING KPR, KPI_PROCESS_DEF KPDD ");
		try
		{
			
			if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
				params.addElement(dObj.getKpiProcessDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strBufApprove);
				CommonUtils.addToQuery("KPDD.DEFINITION_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("KPDD.COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("KPDD.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId())){
				params.addElement(dObj.getKpiVersionId());
				CommonUtils.addToQuery("TAppr.KPI_VERSION_ID = ?", strBufApprove);
				CommonUtils.addToQuery("KPDD.KPI_VERSION_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				CommonUtils.addToQuery("TAppr.STAFF_ID = ?", strBufApprove);
				CommonUtils.addToQuery("KPDD.STAFF_ID = ?", strBufPending);
			}
			if(oucLvelSelected){
				strBufPending.append(" AND KPR.COUNTRY = KPDD.COUNTRY AND KPR.LE_BOOK = KPDD.LE_BOOK AND KPR.DEFINITION_ID = KPDD.DEFINITION_ID " +
				"AND KPR.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID  AND KPR.STAFF_ID = KPDD.STAFF_ID AND (KPDD.OUC_LEVEL_FLAG = 'Y' OR KPDD.ROLE_CODE_FLAG = 'Y')");
				String orderBy=" ORDER BY KPDD.COUNTRY, KPDD.LE_BOOK, KPDD.DEFINITION_ID, KPDD.KPI_VERSION_ID ";
				RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						KPIProcessRoutingVb kpiProcessRoutingVb = new KPIProcessRoutingVb();
						kpiProcessRoutingVb.setAllowSelfAppraisal(rs.getString("ALLOW_SELF_APPRAISAL"));
						return kpiProcessRoutingVb;
					}
				};
				return getQueryPopupResults(dObj,new StringBuffer(), strBufPending, new String(), orderBy, params, mapper); 
			}else{
				String orderBy=" Order By COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE ";
				return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
			}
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
	public List<KPIProcessRoutingVb> getQueryResultsForReview(KPIProcessRoutingVb dObj, int intStatus){
		setServiceDefaults();
		List<KPIProcessRoutingVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
		"APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, " +
		"Format(ASSESSMENT_END_DATE, 'DD-MM-RRRR') ASSESSMENT_END_DATE, Format(COMPLETION_DATE, 'DD-MM-RRRR') COMPLETION_DATE, ROUTING_STATUS_NT, ROUTING_STATUS," +
		"APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, MAKER, VERIFIER, RECORD_INDICATOR_NT," +
		"RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS," +
		"APPRAISE_REVIEW_COMMENTS, APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT" +
		" From KPI_ROUTING TAppr " + 
		"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ? ");
		
		String strQueryPend = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
		"APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, " +
		"Format(ASSESSMENT_END_DATE, 'DD-MM-RRRR') ASSESSMENT_END_DATE, Format(COMPLETION_DATE, 'DD-MM-RRRR') COMPLETION_DATE, ROUTING_STATUS_NT, ROUTING_STATUS," +
		"APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, MAKER, VERIFIER, RECORD_INDICATOR_NT," +
		"RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS," +
		"APPRAISE_REVIEW_COMMENTS, APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT" +
		" From KPI_ROUTING_PEND TAppr " + 
		"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();
		objParams[5] = dObj.getAppraiserStaffId();

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperQueryReview());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperQueryReview());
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
	public List<KPIProcessRoutingVb> getQueryResultsByParent(KPIProcessRoutingVb dObj){
		setServiceDefaults();
		List<KPIProcessRoutingVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
		"APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, " +
		"Format(ASSESSMENT_END_DATE, 'DD-MM-RRRR') ASSESSMENT_END_DATE, Format(COMPLETION_DATE, 'DD-MM-RRRR') COMPLETION_DATE, ROUTING_STATUS_NT, ROUTING_STATUS," +
		"APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, MAKER, VERIFIER, RECORD_INDICATOR_NT," +
		"RECORD_INDICATOR, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, INTERNAL_STATUS, " +
		"APPRAISE_REVIEW_COMMENTS, APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT" +
		" From KPI_ROUTING TAppr " + 
		"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND ROUTING_STATUS = 0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();

		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperQueryReview());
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
	protected List<KPIProcessRoutingVb> selectApprovedRecord(KPIProcessRoutingVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<KPIProcessRoutingVb> doSelectPendingRecord(KPIProcessRoutingVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(KPIProcessRoutingVb records){return records.getRoutingStatus();}
	@Override
	protected void setStatus(KPIProcessRoutingVb vObject,int status){vObject.setRoutingStatus(status);}
	@Override
	protected int doInsertionAppr(KPIProcessRoutingVb vObject){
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
	@Override
	protected int doInsertionPend(KPIProcessRoutingVb vObject){
		String query = "Insert Into KPI_ROUTING_PEND ( COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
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
		vObject.getVerifier(), vObject.getInternalStatus()
		,vObject.getAppraiseReviewComments(), vObject.getAppriseeReviewStatusNT(), vObject.getAppriseeReviewStatus(), vObject.getParentSequence(), vObject.getAppriseeRejectCount()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(KPIProcessRoutingVb vObject){
	String query = "Insert Into KPI_ROUTING_PEND ( COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, ROUTING_SEQUENCE, " +
		"APPRAISER_STAFF_ID, ROUTE_TYPE, ALLOW_SELF_APPRAISAL, ASSESSTMENT_STATUS_NT, ASSESSTMENT_STATUS, ASSESSMENT_END_DATE, " +
		"COMPLETION_DATE, ROUTING_STATUS_NT, ROUTING_STATUS, APPRAISER_WEIGHTAGE, ALLOW_APPRAISER_WEIGHTAGE, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION, " +
		"APPRAISE_REVIEW_COMMENTS, APPRISEE_REVIEW_STATUS_NT, APPRISEE_REVIEW_STATUS, PARENT_SEQUENCE, APPRISEE_REJECT_COUNT) "+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?)";
	Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
		vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getRoutingSequence(), vObject.getAppraiserStaffId(),
		vObject.getRouteType(), vObject.getAllowSelfAppraisal(), vObject.getAssesstmentStatusNT(), vObject.getAssessmentStatsus(), vObject.getAssessmentEndDate(),
		vObject.getCompletionDate(), vObject.getRoutingStatusNt(), vObject.getRoutingStatus(), vObject.getAppraiserWeightage(), vObject.getAllowAppraiserWeightage(), 
		vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()
		,vObject.getAppraiseReviewComments(), vObject.getAppriseeReviewStatusNT(), vObject.getAppriseeReviewStatus(), vObject.getParentSequence(), vObject.getAppriseeRejectCount()};		
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(KPIProcessRoutingVb vObject){
		String query = "Update KPI_ROUTING Set ROUTING_SEQUENCE = ?, ROUTE_TYPE = ?, ALLOW_SELF_APPRAISAL =? , " +
		" ASSESSTMENT_STATUS_NT = ?, ASSESSTMENT_STATUS = ?, APPRAISER_WEIGHTAGE = ?, ALLOW_APPRAISER_WEIGHTAGE = ?, ASSESSMENT_END_DATE = CONVERT(datetime, ?, 103), COMPLETION_DATE = CONVERT(datetime, ?, 103), ROUTING_STATUS_NT = ?, ROUTING_STATUS = ?," +
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ?, " +
		" APPRAISE_REVIEW_COMMENTS = ?, APPRISEE_REVIEW_STATUS_NT = ?, APPRISEE_REVIEW_STATUS = ?, PARENT_SEQUENCE = ?, APPRISEE_REJECT_COUNT = ? " +
		" Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? ";
	Object[] args = {vObject.getRoutingSequence(),
			vObject.getRouteType(), vObject.getAllowSelfAppraisal(), vObject.getAssesstmentStatusNT(), vObject.getAssessmentStatsus(),
			vObject.getAppraiserWeightage(), vObject.getAllowAppraiserWeightage(),
			vObject.getAssessmentEndDate(),vObject.getCompletionDate(), vObject.getRoutingStatusNt(), vObject.getRoutingStatus(), 
			vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()
			,vObject.getAppraiseReviewComments(), vObject.getAppriseeReviewStatusNT(), vObject.getAppriseeReviewStatus(), 
			vObject.getParentSequence(), vObject.getAppriseeRejectCount(), vObject.getCountry(), 
			vObject.getLeBook(),vObject.getKpiProcessDefId(),vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(KPIProcessRoutingVb vObject){
		String query = "Update KPI_ROUTING_PEND Set ROUTING_SEQUENCE = ?, ROUTE_TYPE = ?, ALLOW_SELF_APPRAISAL =? , " +
		"ASSESSTMENT_STATUS_NT = ?, ASSESSTMENT_STATUS = ?, APPRAISER_WEIGHTAGE = ?, ALLOW_APPRAISER_WEIGHTAGE = ?, ASSESSMENT_END_DATE = CONVERT(datetime, ?, 103), COMPLETION_DATE = CONVERT(datetime, ?, 103), ROUTING_STATUS_NT = ?, ROUTING_STATUS = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ?, " +
		"APPRAISE_REVIEW_COMMENTS = ?, APPRISEE_REVIEW_STATUS_NT = ?, APPRISEE_REVIEW_STATUS = ?, PARENT_SEQUENCE = ?, APPRISEE_REJECT_COUNT = ? " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? ";
	Object[] args = {vObject.getRoutingSequence(),
			vObject.getRouteType(), vObject.getAllowSelfAppraisal(), vObject.getAssesstmentStatusNT(), vObject.getAssessmentStatsus(),
			vObject.getAppraiserWeightage(), vObject.getAllowAppraiserWeightage(),
			vObject.getAssessmentEndDate(),vObject.getCompletionDate(), vObject.getRoutingStatusNt(), vObject.getRoutingStatus(), 
			vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()
			,vObject.getAppraiseReviewComments(), vObject.getAppriseeReviewStatusNT(), 
			vObject.getAppriseeReviewStatus(), vObject.getParentSequence(), vObject.getAppriseeRejectCount(), vObject.getCountry(), 
			vObject.getLeBook(),vObject.getKpiProcessDefId(),vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KPIProcessRoutingVb vObject){
		String query = "Delete From KPI_ROUTING Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
				vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(KPIProcessRoutingVb vObject){
		String query = "Delete From KPI_ROUTING_PEND Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
				vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(KPIProcessRoutingVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getKpiProcessDefId();
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "STAFF_ID:" + vObject.getStaffId();
			strErrMsg =  strErrMsg + "KPI_VERSION_ID:" + vObject.getKpiVersionId();
			strErrMsg =  strErrMsg + "APPRAISER_STAFF_ID:" + vObject.getAppraiserStaffId();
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
	protected String getAuditString(KPIProcessRoutingVb vObject){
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
		if(vObject.getKpiProcessDefId() != null)
			strAudit.append(vObject.getKpiProcessDefId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiVersionId() != null)
			strAudit.append(vObject.getKpiVersionId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStaffId() != null)
			strAudit.append(vObject.getStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getRoutingSequence() != null)
			strAudit.append(vObject.getRoutingSequence().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAppraiserStaffId() != null)
			strAudit.append(vObject.getAppraiserStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAllowSelfAppraisal() != null)
			strAudit.append(vObject.getAllowSelfAppraisal().trim());
		else
			strAudit.append("NULL");		
		strAudit.append("!|#");
		if(vObject.getRouteType() != null)
			strAudit.append(vObject.getRouteType().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAppraiserWeightage() != null)
			strAudit.append(vObject.getAppraiserWeightage().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAllowAppraiserWeightage() != null)
			strAudit.append(vObject.getAllowAppraiserWeightage().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");		
		strAudit.append(vObject.getAssesstmentStatusNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getAssessmentStatsus());
		strAudit.append("!|#");
		if(vObject.getAssessmentEndDate() != null)
			strAudit.append(vObject.getAssessmentEndDate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getCompletionDate() != null)
			strAudit.append(vObject.getCompletionDate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getRoutingStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getRoutingStatus());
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
		if(vObject.getAppraiseReviewComments() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getAppraiseReviewComments().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getAppriseeReviewStatusNT());
		strAudit.append("!|#");
		strAudit.append(vObject.getAppriseeReviewStatus());
		strAudit.append("!|#");
		if(vObject.getParentSequence() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getParentSequence().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getAppriseeRejectCount());
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "KPIProcessRouting";
		serviceDesc = "KPI Process Routing";
		tableName = "KPI_ROUTING";
		childTableName = "KPI_ROUTING";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
