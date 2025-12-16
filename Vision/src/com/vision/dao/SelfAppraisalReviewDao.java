package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;

public class SelfAppraisalReviewDao extends AbstractDao<SelfAppraisalReviewVb> {
	private KPIEmailScheduleDao kpiEmailScheduleDao;
	
	protected void setServiceDefaults(){
		serviceName = "SelfAppraisalReview";
		serviceDesc = "Self Appraisal Review";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	

	
	public List<SelfAppraisalReviewVb> getKpiVersionDescription(VisionUsersVb visionUsersVb)
	{
		List<SelfAppraisalReviewVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strBufApprove = new String("SELECT KPI_VERSION_ID,DESCRIPTION,Format(START_DATE,'dd-MM-yyyy') START_DATE," +
				" Format(END_DATE,'dd-MM-yyyy') END_DATE "+
				" FROM KPI_VERSIONS T2, VISION_VARIABLES T1 WHERE T1.VARIABLE=('ACTIVE_KPI_VERSION_'+T2.COUNTRY+'_'+T2.LE_BOOK) AND " +
				" T2.KPI_VERSION_ID=T1.VALUE AND T2.COUNTRY = ? AND T2.LE_BOOK = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = visionUsersVb.getStfcountry();
		objParams[1] = visionUsersVb.getStfleBook();
		
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					SelfAppraisalReviewVb selfAppraisalReviewVb = new SelfAppraisalReviewVb();
					selfAppraisalReviewVb.setVersionId(rs.getString("KPI_VERSION_ID"));
					selfAppraisalReviewVb.setVersionName(rs.getString("DESCRIPTION"));
					selfAppraisalReviewVb.setPeriodStart(rs.getString("START_DATE"));
					selfAppraisalReviewVb.setPeriodEnd(rs.getString("END_DATE"));
					return selfAppraisalReviewVb;
				}
			};
			collTemp = getJdbcTemplate().query(strBufApprove, objParams, mapper);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove.toString()));
			return null;
		}
	}
	public List<SelfAppraisalReviewVb> getQueryResultsforDetails(SelfAppraisalReviewVb dObj)
	{
		setServiceDefaults();
		Object[] params = new Object[4];
		StringBuffer strBufApprove  = new StringBuffer("SELECT KPD.KPI_VERSION_ID, KPD.COUNTRY, KPD.LE_BOOK, KPD.STAFF_ID, KPD.DEFINITION_ID, KPDD.DEF_SEQUENCE, KPDD.KPI_ID, KD.DESCRIPTION, "+
				" KD.CATEGORY_NT, KD.CATEGORY, KD.SUB_CATEGORY_NT, KD.SUB_CATEGORY, CASE WHEN KD.KPI_TYPE = 'QT' AND KD.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
				" WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2')))"+
				" ELSE (SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + ' - ' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr"+
				" FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KD.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
				" RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2'))) AS TARGET, RTRIM(LTRIM(FORMAT(KPDD.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, "+
				" KPDD.APPRAISE_REVIEW_COMMENTS, KPDD.APPRAISEE_REVIEW_STATUS_NT, KPDD.APPRAISEE_REVIEW_STATUS, FORMAT(KPD.VALIDITY_START, 'dd-MM-yyyy') AS VALIDITY_START,"+ 
				" (SELECT VISION_USERS.STAFF_ID FROM VISION_USERS WHERE KPD.MAKER = VISION_USERS.VISION_ID AND VISION_USERS.STF_COUNTRY = KPD.COUNTRY AND "+
				" VISION_USERS.STF_LE_BOOK = KPD.LE_BOOK ) AS MAKER, KPD.ALLOW_APPRAISE_REVIEW, KPD.PROCESS_STATUS FROM KPI_PROCESS_DEF  AS KPD, "+
				" KPI_PROCESS_DET  AS KPDD LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS  AS KPBR ON KPDD.COUNTRY = KPBR.COUNTRY AND KPDD.LE_BOOK = KPBR.LE_BOOK AND KPDD.KPI_VERSION_ID = KPBR.KPI_VERSION_ID AND"+ 
				" KPDD.KPI_ID = KPBR.KPI_ID AND KPDD.STAFF_ID = KPBR.STAFF_ID AND KPDD.DEFINITION_ID = KPBR.DEFINITION_ID AND KPDD.COUNTRY = KPBR.COUNTRY AND "+
				" KPDD.LE_BOOK = KPBR.LE_BOOK AND KPDD.KPI_VERSION_ID = KPBR.KPI_VERSION_ID AND KPDD.KPI_ID = KPBR.KPI_ID AND KPDD.STAFF_ID = KPBR.STAFF_ID AND "+
				" KPDD.DEFINITION_ID = KPBR.DEFINITION_ID, KPI_DEFINITIONS  AS KD WHERE KPD.COUNTRY = KPDD.COUNTRY AND KPD.LE_BOOK = KPDD.LE_BOOK AND "+
				" KPD.KPI_VERSION_ID = KPDD.KPI_VERSION_ID AND KPD.STAFF_ID = KPDD.STAFF_ID AND KPD.DEFINITION_ID = KPDD.DEFINITION_ID AND KPDD.KPI_ID = KD.KPI_ID AND"+ 
				" KD.COUNTRY = KPDD.COUNTRY AND KD.LE_BOOK = KPDD.LE_BOOK AND KPD.KPI_PROCESS_DEF_STATUS = 0 AND KPDD.KPI_PROCESS_DET_STATUS = 0 AND "+
				" KD.KPI_STATUS = 0 AND KPD.COUNTRY = ? AND KPD.LE_BOOK = ? AND KPD.STAFF_ID = ? AND KPD.KPI_VERSION_ID = ?"+
				" ORDER BY KD.CATEGORY, KD.SUB_CATEGORY, KPDD.DEF_SEQUENCE ");
		
		try{
				params[0] =dObj.getCountry();
				params[1] =dObj.getLeBook() ;
				params[2] =dObj.getStaffId();
				params[3] =dObj.getVersionId();
				RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						SelfAppraisalReviewVb selfAppraisalReviewVb = new SelfAppraisalReviewVb();
						selfAppraisalReviewVb.setCountry(rs.getString("COUNTRY"));
						selfAppraisalReviewVb.setLeBook(rs.getString("LE_BOOK"));
						selfAppraisalReviewVb.setStaffId(rs.getString("STAFF_ID"));
						selfAppraisalReviewVb.setVersionId(rs.getString("KPI_VERSION_ID"));
						selfAppraisalReviewVb.setDefinitionId(rs.getString("DEFINITION_ID"));
						selfAppraisalReviewVb.setSequence(rs.getString("DEF_SEQUENCE"));
						selfAppraisalReviewVb.setKpiId(rs.getString("KPI_ID"));
						selfAppraisalReviewVb.setKpiIdDescription(rs.getString("DESCRIPTION"));
						selfAppraisalReviewVb.setTarget(rs.getString("TARGET"));
						selfAppraisalReviewVb.setDisplayTarget(rs.getString("DISPLAY_TARGET"));
						selfAppraisalReviewVb.setWeightage(rs.getString("WEIGHTAGE"));
						//selfAppraisalReviewVb.setComments(rs.getString("APPRAISE_REVIEW_COMMENTS"));
						selfAppraisalReviewVb.setReviewStatusNt(rs.getInt("APPRAISEE_REVIEW_STATUS_NT"));
						selfAppraisalReviewVb.setReviewStatus(rs.getInt("APPRAISEE_REVIEW_STATUS"));
						selfAppraisalReviewVb.setMakerName(rs.getString("MAKER"));
						selfAppraisalReviewVb.setDateCreation(rs.getString("VALIDITY_START"));
						selfAppraisalReviewVb.setCategoryNt(rs.getInt("CATEGORY_NT"));
						selfAppraisalReviewVb.setCategory(rs.getInt("CATEGORY"));
						selfAppraisalReviewVb.setSubCategoryNt(rs.getInt("SUB_CATEGORY_NT"));
						selfAppraisalReviewVb.setSubCategory(rs.getInt("SUB_CATEGORY"));
						selfAppraisalReviewVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
						selfAppraisalReviewVb.setAllowAppraiseReview(rs.getString("ALLOW_APPRAISE_REVIEW"));
						return selfAppraisalReviewVb;
					}
				};
				return getJdbcTemplate().query(strBufApprove.toString(), params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i]);
			return null;
		}
	}
	public List<SelfAppraisalReviewVb> getQueryResultsforAppraiser(SelfAppraisalReviewVb dObj)
	{
		setServiceDefaults();
		List<SelfAppraisalReviewVb> collTemp = null;
		Object[] params = new Object[4];
		StringBuffer strBufApprove  = new StringBuffer("SELECT KR.ROUTING_SEQUENCE, KR.DEFINITION_ID, KR.KPI_VERSION_ID, KR.APPRAISER_STAFF_ID, STF.STAFF_NAME, "+
			" (SELECT ALPHA_SUB_TAB.ALPHA_SUBTAB_DESCRIPTION FROM dbo.ALPHA_SUB_TAB WHERE ALPHA_SUB_TAB.ALPHA_SUB_TAB = STF.ROLE_CODE AND ALPHA_SUB_TAB.ALPHA_TAB = STF.ROLE_CODE_AT ) AS DESIGNATION, "+ 
			" KR.APPRAISER_WEIGHTAGE, KR.APPRAISE_REVIEW_COMMENTS, KR.APPRISEE_REVIEW_STATUS_NT, KR.APPRISEE_REVIEW_STATUS, KPD.COUNTRY, KPD.LE_BOOK, "+
			" KPD.STAFF_ID, KPD.DEFINITION_ID AS DEFINITION_ID$2, (SELECT VISION_USERS.STAFF_ID FROM dbo.VISION_USERS WHERE KPD.MAKER = VISION_USERS.VISION_ID AND"+ 
			" VISION_USERS.STF_COUNTRY = KPD.COUNTRY AND VISION_USERS.STF_LE_BOOK = KPD.LE_BOOK ) AS MAKER "+
			" FROM dbo.KPI_PROCESS_DEF  AS KPD, dbo.KPI_ROUTING  AS KR, dbo.STAFF_ID  AS STF WHERE  "+
			" KPD.COUNTRY = KR.COUNTRY AND KPD.LE_BOOK = KR.LE_BOOK AND KPD.DEFINITION_ID = KR.DEFINITION_ID AND KPD.KPI_VERSION_ID = KR.KPI_VERSION_ID AND"+ 
			" KPD.STAFF_ID = KR.STAFF_ID AND STF.STAFF_ID = KR.APPRAISER_STAFF_ID AND STF.COUNTRY = KPD.COUNTRY AND STF.LE_BOOK = KPD.LE_BOOK AND "+
			" KPD.KPI_PROCESS_DEF_STATUS = 0 AND KR.ROUTING_STATUS = 0 AND KPD.COUNTRY = ? AND KPD.LE_BOOK = ? AND KPD.STAFF_ID = ? AND KPD.KPI_VERSION_ID = ?"+
			" ORDER BY KR.ROUTING_SEQUENCE ");
		try{
		params[0] =dObj.getCountry();
		params[1] =dObj.getLeBook() ;
		params[2] =dObj.getStaffId();
		params[3] =dObj.getVersionId();
		RowMapper mapper = new RowMapper(){
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			SelfAppraisalReviewVb selfAppraisalReviewVb = new SelfAppraisalReviewVb();
			selfAppraisalReviewVb.setCountry(rs.getString("COUNTRY"));
			selfAppraisalReviewVb.setLeBook(rs.getString("LE_BOOK"));
			selfAppraisalReviewVb.setStaffId(rs.getString("STAFF_ID"));
			selfAppraisalReviewVb.setDefinitionId(rs.getString("DEFINITION_ID"));
			selfAppraisalReviewVb.setVersionId(rs.getString("KPI_VERSION_ID"));
			selfAppraisalReviewVb.setRoutingSequence(rs.getString("ROUTING_SEQUENCE"));
			selfAppraisalReviewVb.setAppraiserId(rs.getString("APPRAISER_STAFF_ID"));
			selfAppraisalReviewVb.setAppraiserName(rs.getString("STAFF_NAME"));
			selfAppraisalReviewVb.setAppraiserDesgn(rs.getString("DESIGNATION"));
			selfAppraisalReviewVb.setAppraiserWeightage(rs.getString("APPRAISER_WEIGHTAGE"));
			//selfAppraisalReviewVb.setAppraiseReviewComments(rs.getString("APPRAISE_REVIEW_COMMENTS"));
			selfAppraisalReviewVb.setMakerName(rs.getString("MAKER"));
			selfAppraisalReviewVb.setAppriseeReviewStatusNT(rs.getInt("APPRISEE_REVIEW_STATUS_NT"));
			selfAppraisalReviewVb.setAppriseeReviewStatus(rs.getInt("APPRISEE_REVIEW_STATUS"));
			return selfAppraisalReviewVb;
		}
	};
	collTemp = getJdbcTemplate().query(strBufApprove.toString(), params, mapper);
	return collTemp; 
}catch(Exception ex){
ex.printStackTrace();
logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
if (params != null)
	for(int i=0 ; i< params.length; i++)
		logger.error("objParams[" + i + "]" + params[i]);
return null;
}
}
public List<String> getDistinctOfAppraiserStaffIds(SelfAppraisalReviewVb dObj){
		setServiceDefaults();
		List<String> collTemp = null;
		final int intKeyFieldsCount = 5;
		String strQueryAppr = new String("SELECT DISTINCT APPRAISER_STAFF_ID FROM KPI_ROUTING KPR WHERE  KPR.ROUTING_STATUS = 0 AND "+ 
		" KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new String(dObj.getLeBook());
		objParams[2] = new String(dObj.getDefinitionId());
		objParams[3] = new String(dObj.getVersionId());
		objParams[4] = new String(dObj.getStaffId());
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().queryForList(strQueryAppr.toString(),objParams,String.class);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getStaffIdsByOuc Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	protected int doUpdateProcess(SelfAppraisalReviewVb vObject, int status){
		String query = "UPDATE KPI_PROCESS_DEF SET PROCESS_STATUS=?, OUC_LEVEL_FLAG='N' WHERE COUNTRY=? AND LE_BOOK=? AND STAFF_ID=? "+
					   "AND KPI_VERSION_ID=? AND DEFINITION_ID=?";

		Object args[] = {status, vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
						 vObject.getVersionId(), vObject.getDefinitionId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateAppr(SelfAppraisalReviewVb vObject){
		String query = "UPDATE KPI_PROCESS_DET SET APPRAISEE_REVIEW_STATUS = ?, APPRAISE_REVIEW_COMMENTS=?, DATE_LAST_MODIFIED=GetDate() WHERE " +
					   " COUNTRY=? AND LE_BOOK=? AND STAFF_ID=? AND KPI_VERSION_ID=? "+
					   " AND DEFINITION_ID=? AND KPI_ID=? ";
		Object args[] = { vObject.getReviewStatus(),vObject.getComments(),
				vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
				vObject.getVersionId(), vObject.getDefinitionId(),vObject.getKpiId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateAppraiserRejectAppr(SelfAppraisalReviewVb vObject){
		String query = "UPDATE KPI_ROUTING KR SET KR.APPRISEE_REVIEW_STATUS = ?, KR.APPRAISE_REVIEW_COMMENTS= ?, " +
				"DATE_LAST_MODIFIED=GetDate() ," +
				"APPRISEE_REJECT_COUNT = (SELECT APPRISEE_REJECT_COUNT+1 FROM KPI_ROUTING KR WHERE " +
				"COUNTRY= ? AND LE_BOOK= ? AND KR.STAFF_ID= ? AND KR.KPI_VERSION_ID= ? " +
				"AND KR.DEFINITION_ID= ? AND KR.APPRAISER_STAFF_ID = ? ) WHERE COUNTRY= ? AND LE_BOOK= ? " +
				"AND KR.STAFF_ID= ? AND KR.KPI_VERSION_ID= ? AND KR.DEFINITION_ID= ? AND KR.APPRAISER_STAFF_ID=?";		
		Object args[] = { vObject.getAppriseeReviewStatus(),vObject.getAppraiseReviewComments(),
				vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
				vObject.getVersionId(), vObject.getDefinitionId(),vObject.getAppraiserId(),
				vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
				vObject.getVersionId(), vObject.getDefinitionId(),vObject.getAppraiserId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateAppraiserAppr(SelfAppraisalReviewVb vObject){
		String query = "UPDATE KPI_ROUTING SET APPRISEE_REVIEW_STATUS = ?, APPRAISE_REVIEW_COMMENTS=?, DATE_LAST_MODIFIED=GetDate() WHERE " +
					   " COUNTRY=? AND LE_BOOK=? AND STAFF_ID=? AND KPI_VERSION_ID=? "+
					   " AND DEFINITION_ID=? AND APPRAISER_STAFF_ID=?";
		Object args[] = { vObject.getAppriseeReviewStatus(),vObject.getAppraiseReviewComments(),
				vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
				vObject.getVersionId(), vObject.getDefinitionId(),vObject.getAppraiserId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateApprProcess(SelfAppraisalReviewVb vObject, int count){
		String query = "UPDATE KPI_ROUTING SET APPRISEE_REJECT_COUNT=?, OUC_LEVEL_FLAG='N' WHERE COUNTRY=? AND LE_BOOK=? AND STAFF_ID=? "+
					   "AND KPI_VERSION_ID=? AND DEFINITION_ID=?";

		Object args[] = {count, vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
						 vObject.getVersionId(), vObject.getDefinitionId()};

		return getJdbcTemplate().update(query,args);
	}
	public String getAppraiserStaffId(SelfAppraisalReviewVb vObject) throws DataAccessException {
		if(!ValidationUtil.isValid(vObject)){
			return null;
		}
		String sql = "SELECT TOP (1) fci.APPRAISER_STAFF_ID FROM (SELECT TOP 9223372036854775807 KPI_ROUTING.APPRAISER_STAFF_ID"+
				" FROM KPI_ROUTING WHERE KPI_ROUTING.COUNTRY = ? AND KPI_ROUTING.LE_BOOK = ? AND KPI_ROUTING.STAFF_ID = ? AND "+
				" KPI_ROUTING.KPI_VERSION_ID = ? AND KPI_ROUTING.DEFINITION_ID = ? AND KPI_ROUTING.PARENT_SEQUENCE IS NULL"+
				" ORDER BY KPI_ROUTING.ROUTING_SEQUENCE )  AS fci ";
		Object[] lParams = new Object[5];
		lParams[0] = vObject.getCountry();
		lParams[1] = vObject.getLeBook();
		lParams[2] = vObject.getStaffId();
		lParams[3] = vObject.getVersionId();
		lParams[4] = vObject.getDefinitionId();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SelfAppraisalReviewVb selfAppraisalReviewVb = new SelfAppraisalReviewVb();
				selfAppraisalReviewVb.setMakerName(rs.getString("APPRAISER_STAFF_ID"));
				return selfAppraisalReviewVb;
			}
		};
		List<SelfAppraisalReviewVb> selfAppList = getJdbcTemplate().query(sql, lParams, mapper);
		if(selfAppList != null && !selfAppList.isEmpty()){
			return selfAppList.get(0).getMakerName();
		}
		return null;
	}
	public List<SelfAppraisalReviewVb> getQueryResultsforRating(SelfAppraisalReviewVb dObj,String appraiserId)
	{
		setServiceDefaults();
		Object[] params = new Object[6];
		StringBuffer strBufApprove  = new StringBuffer("SELECT KPDD.KPI_ID, KD.CATEGORY_NT, KD.CATEGORY, KD.SUB_CATEGORY_NT, KD.SUB_CATEGORY, KPD.PROCESS_STATUS,"+ 
			" (SELECT KPI_DEFINITIONS.DESCRIPTION FROM KPI_DEFINITIONS WHERE KPI_DEFINITIONS.COUNTRY = KPDD.COUNTRY AND "+
			" KPI_DEFINITIONS.LE_BOOK = KPDD.LE_BOOK AND KPI_DEFINITIONS.KPI_ID = KPDD.KPI_ID ) AS KPI_DESCRIPTION, "+
			" RTRIM(LTRIM(FORMAT(KPDD.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, CASE WHEN KD.KPI_TYPE = 'QT' AND KD.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
			" WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2')))"+
			" ELSE (SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + ' - ' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr"+
			" FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KD.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
			" RTRIM(LTRIM(FORMAT(KPRD.VALUE, 'N2'))) AS VALUE, RTRIM(LTRIM(FORMAT(KPRD.COMPUTED_WEIGHTAGE, 'N2'))) AS COMPUTED_WEIGHTAGE,"+ 
			" KPRD.ACHIEVEMENTS, KPRD.REMARKS, KPRD.SELF_APP_COMMENTS FROM KPI_DEFINITIONS  AS KD,KPI_PROCESS_DET  AS KPDD, "+
			" KPI_ROUTING  AS KR, KPI_ROUTING_DET  AS KRD LEFT OUTER JOIN KPI_PROCESS_RESULTS_DET  AS KPRD ON "+
			" KRD.COUNTRY = KPRD.COUNTRY AND KRD.LE_BOOK = KPRD.LE_BOOK AND KRD.DEFINITION_ID = KPRD.DEFINITION_ID AND"+ 
			" KRD.KPI_VERSION_ID = KPRD.KPI_VERSION_ID AND KRD.STAFF_ID = KPRD.STAFF_ID AND KRD.KPI_ID = KPRD.KPI_ID AND "+
			" KRD.APPRAISER_STAFF_ID = KPRD.APPRAISER_STAFF_ID LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS  AS KPBR ON "+
			" KRD.COUNTRY = KPBR.COUNTRY AND KRD.LE_BOOK = KPBR.LE_BOOK AND KRD.DEFINITION_ID = KPBR.DEFINITION_ID AND KRD.KPI_VERSION_ID = KPBR.KPI_VERSION_ID AND"+ 
			" KRD.STAFF_ID = KPBR.STAFF_ID AND KRD.KPI_ID = KPBR.KPI_ID, KPI_PROCESS_DEF  AS KPD"+
			" WHERE KPDD.KPI_VERSION_ID = KRD.KPI_VERSION_ID AND KPDD.STAFF_ID = KRD.STAFF_ID AND KPDD.KPI_ID = KRD.KPI_ID AND"+ 
			" KR.COUNTRY = KRD.COUNTRY AND KR.LE_BOOK = KRD.LE_BOOK AND KR.DEFINITION_ID = KRD.DEFINITION_ID AND KR.KPI_VERSION_ID = KRD.KPI_VERSION_ID AND"+ 
			" KR.STAFF_ID = KRD.STAFF_ID AND KR.APPRAISER_STAFF_ID = KRD.APPRAISER_STAFF_ID AND KPD.COUNTRY = KRD.COUNTRY AND "+
			" KPD.LE_BOOK = KRD.LE_BOOK AND KPD.DEFINITION_ID = KRD.DEFINITION_ID AND KPD.KPI_VERSION_ID = KRD.KPI_VERSION_ID AND"+ 
			" KPD.STAFF_ID = KRD.STAFF_ID AND KD.KPI_ID = KPDD.KPI_ID AND KD.LE_BOOK = KPDD.LE_BOOK AND KD.COUNTRY = KPDD.COUNTRY AND"+ 
			" ((KPD.PROCESS_STATUS IN ( 1, 3, 4 ) AND KPDD.KPI_PROCESS_DET_STATUS = 0) OR (KPD.PROCESS_STATUS NOT IN ( 1, 3, 4 ) "+
			" AND KPDD.KPI_PROCESS_DET_STATUS IN ( 0, 1, 2, 3, 9 ))) AND KPDD.COUNTRY = KRD.COUNTRY AND KPDD.LE_BOOK = KRD.LE_BOOK AND"+ 
			" KPDD.DEFINITION_ID = KRD.DEFINITION_ID AND KRD.STAFF_ID = ? AND KRD.APPRAISER_STAFF_ID = ? AND KRD.KPI_VERSION_ID = ? AND "+
			" KRD.DEFINITION_ID = ? AND KRD.COUNTRY = ? AND KRD.LE_BOOK = ? ORDER BY KD.CATEGORY, KD.SUB_CATEGORY");
		
		try{
				params[0] =dObj.getStaffId();
				params[1] =appraiserId;
				params[2] =dObj.getVersionId();
				params[3] =dObj.getDefinitionId();
				params[4] =dObj.getCountry();
				params[5] =dObj.getLeBook();
				RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						SelfAppraisalReviewVb selfAppraisalReviewVb = new SelfAppraisalReviewVb();
						selfAppraisalReviewVb.setKpiId(rs.getString("KPI_ID"));
						selfAppraisalReviewVb.setKpiIdDescription(rs.getString("KPI_DESCRIPTION"));
						selfAppraisalReviewVb.setDisplayTarget(rs.getString("DISPLAY_TARGET"));
						selfAppraisalReviewVb.setWeightage(rs.getString("WEIGHTAGE"));
						selfAppraisalReviewVb.setCategoryNt(rs.getInt("CATEGORY_NT"));
						selfAppraisalReviewVb.setCategory(rs.getInt("CATEGORY"));
						selfAppraisalReviewVb.setSubCategoryNt(rs.getInt("SUB_CATEGORY_NT"));
						selfAppraisalReviewVb.setSubCategory(rs.getInt("SUB_CATEGORY"));
						selfAppraisalReviewVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
						selfAppraisalReviewVb.setScore(rs.getString("VALUE"));
						selfAppraisalReviewVb.setComputedWeightage(rs.getString("COMPUTED_WEIGHTAGE"));
						selfAppraisalReviewVb.setAchievements(rs.getString("ACHIEVEMENTS"));
						selfAppraisalReviewVb.setRemarks(rs.getString("REMARKS"));
						selfAppraisalReviewVb.setSelfAppraisalComments(rs.getString("SELF_APP_COMMENTS"));
						return selfAppraisalReviewVb;
					}
				};
				return getJdbcTemplate().query(strBufApprove.toString(), params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i]);
			return null;
		}
	}
	public void getQueryResultForScore(SelfAppraisalReviewVb dObj){
		setServiceDefaults();
		StringBuilder strQueryAppr = new StringBuilder("SELECT RTRIM(LTRIM(FORMAT(C.FINAL_SCORE, 'N2'))) AS FINAL_SCORE, RTRIM(LTRIM(FORMAT(C.OVERALL_SCORE, 'N2'))) AS OVERALL_SCORE,"+
				" RTRIM(LTRIM(FORMAT(C.DISCIPLINARY_SCORE, 'N2'))) AS DISCIPLINARY_SCORE, RTRIM(LTRIM(FORMAT(C.COMMENDATION_SCORE, 'N2'))) AS COMMENDATION_SCORE "+
				" FROM KPI_PROCESS_RESULTS  AS C"+
				" WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? AND C.KPI_VERSION_ID = ? AND C.STAFF_ID = ? ");

		try{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException {
					while(rs.next()){
						SelfAppraisalReviewVb dObj = new  SelfAppraisalReviewVb();
						dObj.setFinalScore(rs.getString("FINAL_SCORE"));
						dObj.setOverAllScore(rs.getString("OVERALL_SCORE"));
						dObj.setDisciplinaryScore(rs.getString("DISCIPLINARY_SCORE"));
						dObj.setCommendationScore(rs.getString("COMMENDATION_SCORE"));
						return dObj;
					}
					return null;
				}
			};
			Object[] args = {dObj.getCountry(),dObj.getLeBook(),dObj.getDefinitionId(),dObj.getVersionId(),dObj.getStaffId()};
			SelfAppraisalReviewVb vObject = (SelfAppraisalReviewVb) getJdbcTemplate().query(strQueryAppr.toString(), args, mapper);
			if(vObject != null){
				dObj.setFinalScore(vObject.getFinalScore());
				dObj.setOverAllScore(vObject.getOverAllScore());
				dObj.setDisciplinaryScore(vObject.getDisciplinaryScore());
				dObj.setCommendationScore(vObject.getCommendationScore());
			}
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
		}
	}
	public void getQueryResultForRecommendationLevel2(SelfAppraisalReviewVb dObj,String appraiserId){
		setServiceDefaults();
		StringBuilder strQueryAppr = new StringBuilder("select C.FEEDBACK, C.ACTION_PLAN,C.COMMENTS," +
										"C.TRAINING_NEEDS,C.APPRAISEE_COMMENTS  FROM KPI_Appraiser_RESULTS C " +
										"WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? "+
										"AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? AND C.APPRAISER_STAFF_ID = ? ");

		try{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException {
					while(rs.next()){
						SelfAppraisalReviewVb dObj = new  SelfAppraisalReviewVb();
						dObj.setFeedBack(rs.getString("FEEDBACK"));
						dObj.setActionPlan(rs.getString("ACTION_PLAN"));
						dObj.setGeneralComments(rs.getString("COMMENTS"));
						dObj.setTrainingNeeds(rs.getString("TRAINING_NEEDS"));
						dObj.setAppraiseeComments(rs.getString("APPRAISEE_COMMENTS"));
						return dObj;
					}
					return null;
				}
			};
			Object[] args = {dObj.getCountry(),dObj.getLeBook(),dObj.getDefinitionId(),dObj.getVersionId(),dObj.getStaffId(),appraiserId};
			SelfAppraisalReviewVb vObject = (SelfAppraisalReviewVb) getJdbcTemplate().query(strQueryAppr.toString(), args, mapper);
			if(vObject != null){
				dObj.setFeedBack(vObject.getFeedBack());
				dObj.setActionPlan(vObject.getActionPlan());
				dObj.setGeneralComments(vObject.getGeneralComments());
				dObj.setTrainingNeeds(vObject.getTrainingNeeds());
				dObj.setAppraiseeComments(vObject.getAppraiseeComments());
			}
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
		}
	}
	public void getQueryResultForRecommendationLevel1(SelfAppraisalReviewVb dObj){
		setServiceDefaults();
		StringBuilder strQueryAppr = new StringBuilder("SELECT C.FEEDBACK, C.ACTION_PLAN, C.COMMENTS, C.TRAINING_NEEDS,C.APPRAISEE_COMMENTS"+
				" FROM KPI_APPRAISER_RESULTS  AS C LEFT OUTER JOIN KPI_ROUTING  AS D ON C.APPRAISER_STAFF_ID = D.APPRAISER_STAFF_ID AND "+
				" C.COUNTRY = D.COUNTRY AND C.LE_BOOK = D.LE_BOOK AND C.KPI_VERSION_ID = D.KPI_VERSION_ID AND C.DEFINITION_ID = D.DEFINITION_ID AND"+ 
				" C.STAFF_ID = D.STAFF_ID WHERE D.PARENT_SEQUENCE IS NOT NULL AND C.COUNTRY = ? AND C.LE_BOOK = ? AND "+
				" C.DEFINITION_ID = ? AND C.KPI_VERSION_ID = ? AND C.STAFF_ID = ?");

		try{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException {
					while(rs.next()){
						SelfAppraisalReviewVb dObj = new  SelfAppraisalReviewVb();
						dObj.setFeedBackLevel1(rs.getString("FEEDBACK"));
						dObj.setActionPlanLevel1(rs.getString("ACTION_PLAN"));
						dObj.setGeneralCommentsLevel1(rs.getString("COMMENTS"));
						dObj.setTrainingNeedsLevel1(rs.getString("TRAINING_NEEDS"));
						dObj.setAppraiseeComments(rs.getString("APPRAISEE_COMMENTS"));
						return dObj;
					}
					return null;
				}
			};
			Object[] args = {dObj.getCountry(),dObj.getLeBook(),dObj.getDefinitionId(),dObj.getVersionId(),dObj.getStaffId()};
			SelfAppraisalReviewVb vObject = (SelfAppraisalReviewVb) getJdbcTemplate().query(strQueryAppr.toString(), args, mapper);
			if(vObject != null){
				dObj.setFeedBackLevel1(vObject.getFeedBackLevel1());
				dObj.setActionPlanLevel1(vObject.getActionPlanLevel1());
				dObj.setGeneralCommentsLevel1(vObject.getGeneralCommentsLevel1());
				dObj.setTrainingNeedsLevel1(vObject.getTrainingNeedsLevel1());
				dObj.setAppraiseeComments(vObject.getAppraiseeComments());
			}
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
		}
	}
	public KPIEmailScheduleDao getKpiEmailScheduleDao() {
		return kpiEmailScheduleDao;
	}
	public void setKpiEmailScheduleDao(KPIEmailScheduleDao kpiEmailScheduleDao) {
		this.kpiEmailScheduleDao = kpiEmailScheduleDao;
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doUpdateKpiReviewStatus(List<SelfAppraisalReviewVb> vObjects, List<SelfAppraisalReviewVb> appraisersList) throws RuntimeCustomException {
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		int recCount = 0;
		int recCount1 = 0;
		for(SelfAppraisalReviewVb vObject:vObjects){
			if(ValidationUtil.isValid(vObject.getKpiId())){
				if(vObject.getReviewStatus() == 2){
					recCount++;
				}
				retVal = doUpdateAppr(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(SelfAppraisalReviewVb vObject:appraisersList){
			if(vObject.getAppriseeReviewStatus() == 2){
				recCount1++;
			}
			retVal = doUpdateAppraiserAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if((vObjects != null && !vObjects.isEmpty()) || appraisersList != null && !appraisersList.isEmpty()){
			SelfAppraisalReviewVb vObject = vObjects.get(0);
			if(recCount == 0 && recCount1 == 0){
				retVal = doUpdateProcess(vObject, 3);
				insertIntoEmailScheduler(vObject, null, vObject.getStaffId(), 2, null, false);
				List<String> appraiserList = getDistinctOfAppraiserStaffIds(vObject);
				for(String selfAppraisalReviewVb : appraiserList){
					retVal = insertIntoEmailScheduler(vObject, vObject.getStaffId(), selfAppraisalReviewVb, 3, vObject.getDateCreation(), true);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			else{
				retVal = doUpdateProcess(vObject, 2);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = insertIntoEmailScheduler(vObject, vObject.getStaffId(), vObject.getMakerName(), 2, null, true);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private int insertIntoEmailScheduler(SelfAppraisalReviewVb vObject, String staffId, String appraiserId, int status, String appraisalDate, boolean insertOnly){
		KPIEmailScheduleVb emailSchVb = new KPIEmailScheduleVb();
		emailSchVb.setCountry(vObject.getCountry());
		emailSchVb.setLeBook(vObject.getLeBook());
		emailSchVb.setKpiProcessDefId(vObject.getDefinitionId());
		emailSchVb.setKpiVersionId(vObject.getVersionId());
		emailSchVb.setStaffId(appraiserId);
		emailSchVb.setAppraiserStaffId(staffId);
		emailSchVb.setProcessStatus(status);
		if(!ValidationUtil.isValid(appraisalDate)){
			appraisalDate = getSystemDate();
		}
		emailSchVb.setScheduleDate(appraisalDate);
		// delete the record from the KPI_EMAIL_SCHEDULE TABLE
		getKpiEmailScheduleDao().deleteAllKpiRecord(emailSchVb);
		// insert the record to the KPI_EMAIL_SCHEDULE TABLE
		if(insertOnly){
			return getKpiEmailScheduleDao().insertionRecord(emailSchVb);
		}else{
			return 1;
		}
	}
}