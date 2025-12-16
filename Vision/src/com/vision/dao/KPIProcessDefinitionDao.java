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
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIEmailScheduleVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.KPIProcessRoutingDetailsVb;
import com.vision.vb.KPIProcessRoutingVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.StaffIdVb;
import com.vision.vb.VisionUsersVb;

public class KPIProcessDefinitionDao extends AbstractDao<KPIProcessDefinitionVb>{
	private KPIProcessDefinitionDetailsDao kpiProcessDefinitionDetailsDao;
	private KPIProcessRoutingDao kpiProcessRoutingDao; 
	private KPIProcessRoutingDetailsDao kpiProcessRoutingDetailsDao;
	private KPIEmailScheduleDao kpiEmailScheduleDao;
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessDefinitionVb kpiProcessDefinitionVb = new KPIProcessDefinitionVb();
				kpiProcessDefinitionVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiProcessDefinitionVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessDefinitionVb.setLeBook(rs.getString("LE_BOOK"));
				kpiProcessDefinitionVb.setStaffId(rs.getString("STAFF_ID"));
				kpiProcessDefinitionVb.setStaffIdName(rs.getString("STAFF_NAME"));
				kpiProcessDefinitionVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				kpiProcessDefinitionVb.setValidityStart(rs.getString("KPI_VERSION_START"));
				kpiProcessDefinitionVb.setValidityEnd(rs.getString("KPI_VERSION_END"));
				kpiProcessDefinitionVb.setKpiVersionDescription(rs.getString("KPI_VERSION_ID_DESC"));
				kpiProcessDefinitionVb.setAppraisalStart(rs.getString("VALIDITY_START"));
				kpiProcessDefinitionVb.setAppraisalEnd(rs.getString("VALIDITY_END"));
				kpiProcessDefinitionVb.setAssignmentTypeAt(rs.getInt("ASSIGNMENT_TYPE_AT"));
				kpiProcessDefinitionVb.setAssignmentType(rs.getString("ASSIGNMENT_TYPE"));
				kpiProcessDefinitionVb.setVisionOuc(rs.getString("VISION_OUC"));
				kpiProcessDefinitionVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
				kpiProcessDefinitionVb.setKpiProcessDefStatusNt(rs.getInt("KPI_PROCESS_DEF_STATUS_NT"));
				kpiProcessDefinitionVb.setKpiProcessDefStatus(rs.getInt("KPI_PROCESS_DEF_STATUS"));
				kpiProcessDefinitionVb.setDbStatus(rs.getInt("KPI_PROCESS_DEF_STATUS"));
				kpiProcessDefinitionVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiProcessDefinitionVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiProcessDefinitionVb.setMaker(rs.getLong("MAKER"));
				kpiProcessDefinitionVb.setVerifier(rs.getLong("VERIFIER"));
				kpiProcessDefinitionVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiProcessDefinitionVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiProcessDefinitionVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiProcessDefinitionVb.setAllowAppraiseReview(rs.getString("ALLOW_APPRAISE_REVIEW"));
				kpiProcessDefinitionVb.setDbAllowAppraiseReview(rs.getString("ALLOW_APPRAISE_REVIEW"));
				kpiProcessDefinitionVb.setProcessStatusNt(rs.getInt("PROCESS_STATUS_NT"));
				kpiProcessDefinitionVb.setProcessStatus(rs.getInt("PROCESS_STATUS"));
				kpiProcessDefinitionVb.setOucLevelFlag(rs.getString("OUC_LEVEL_FLAG"));
				kpiProcessDefinitionVb.setRoleCode(rs.getString("ROLE_CODE"));
				kpiProcessDefinitionVb.setRoleCodeFlag(rs.getString("ROLE_CODE_FLAG"));
				kpiProcessDefinitionVb.setSeqNo(String.valueOf(rowNum+1));
				kpiProcessDefinitionVb.setProcessMethodNt(rs.getInt("KPI_PROCESS_METHOD_NT"));
				kpiProcessDefinitionVb.setProcessMethod(rs.getInt("KPI_PROCESS_METHOD"));
				return kpiProcessDefinitionVb;
			}
		};
		return mapper;
	}
	protected RowMapper getRecommendationViewMapper(){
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
		return mapper;
	}	
	private RowMapper getAppraiserStaffMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessRoutingVb kpiProcessRoutingVb = new KPIProcessRoutingVb();
				kpiProcessRoutingVb.setAppraiserStaffId(rs.getString("APPRAISER_STAFF_ID"));
				return kpiProcessRoutingVb;
			}
		};
		return mapper;
	}	
	public List<KPIProcessDefinitionVb> getQueryPopupResults(KPIProcessDefinitionVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strStaffQuery = new StringBuffer("Select TAppr.DEFINITION_ID, TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.STAFF_ID, " +
		"(SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.STAFF_ID) AS STAFF_NAME, TAppr.KPI_VERSION_ID," +
		"(SELECT Format(START_DATE, 'dd-MM-yyyy') FROM KPI_VERSIONS KV WHERE KV.COUNTRY = TAppr.COUNTRY AND KV.LE_BOOK = TAppr.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID) AS KPI_VERSION_START," +
		"(SELECT Format(END_DATE, 'dd-MM-yyyy') FROM KPI_VERSIONS KV WHERE KV.COUNTRY = TAppr.COUNTRY AND KV.LE_BOOK = TAppr.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID) AS KPI_VERSION_END," +
		"(SELECT DESCRIPTION FROM KPI_VERSIONS KV WHERE TAppr.COUNTRY = KV.COUNTRY AND TAppr.LE_BOOK = KV.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID) AS KPI_VERSION_ID_DESC, " +
		"Format(TAppr.VALIDITY_START, 'dd-MM-yyyy') VALIDITY_START, Format(TAppr.VALIDITY_END, 'dd-MM-yyyy') VALIDITY_END, TAppr.ASSIGNMENT_TYPE_AT, TAppr.ASSIGNMENT_TYPE, " +
		"TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC) AS VISION_OUC_DESC," +
		"TAppr.ALLOW_APPRAISE_REVIEW, TAppr.PROCESS_STATUS_NT, TAppr.PROCESS_STATUS, TAppr.OUC_LEVEL_FLAG, TAppr.KPI_PROCESS_DEF_STATUS_NT, TAppr.KPI_PROCESS_DEF_STATUS," +
		"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
		"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS, ROLE_CODE, ROLE_CODE_FLAG, " +
		"TAppr.KPI_PROCESS_METHOD_NT, TAppr.KPI_PROCESS_METHOD" +
		" From KPI_PROCESS_DEF TAppr  ");

		StringBuffer strOucQuery = new StringBuffer("Select distinct TPend.DEFINITION_ID, TPend.COUNTRY, TPend.LE_BOOK, TPend.KPI_VERSION_ID," +
			"(SELECT DESCRIPTION FROM KPI_VERSIONS KV WHERE TPend.COUNTRY = KV.COUNTRY AND TPend.LE_BOOK = KV.LE_BOOK AND KV.KPI_VERSION_ID = TPend.KPI_VERSION_ID) AS KPI_VERSION_ID_DESC,"+
			"TPend.ASSIGNMENT_TYPE, TPend.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TPend.VISION_OUC) AS VISION_OUC_DESC  FROM KPI_PROCESS_DEF TPend ");
		
		StringBuffer strRoleCodeQuery = new StringBuffer("Select distinct TPend.DEFINITION_ID, TPend.COUNTRY, TPend.LE_BOOK, TPend.KPI_VERSION_ID," +
				"(SELECT DESCRIPTION FROM KPI_VERSIONS KV WHERE TPend.COUNTRY = KV.COUNTRY AND TPend.LE_BOOK = KV.LE_BOOK AND KV.KPI_VERSION_ID = TPend.KPI_VERSION_ID) AS KPI_VERSION_ID_DESC,"+
				"TPend.ASSIGNMENT_TYPE, TPend.ROLE_CODE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=601 AND ALPHA_SUB_TAB=TPend.ROLE_CODE) AS ROLE_CODE_DESC  FROM KPI_PROCESS_DEF TPend ");
		try
		{
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getKpiProcessDefStatus() != -1){
				params.addElement(new Integer(dObj.getKpiProcessDefStatus()));
				CommonUtils.addToQuery("TAppr.KPI_PROCESS_DEF_STATUS = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.KPI_PROCESS_DEF_STATUS = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.KPI_PROCESS_DEF_STATUS = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
				params.addElement(dObj.getKpiProcessDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.DEFINITION_ID = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.DEFINITION_ID = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId())){
				params.addElement(dObj.getKpiVersionId());
				CommonUtils.addToQuery("TAppr.KPI_VERSION_ID = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.KPI_VERSION_ID = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.KPI_VERSION_ID = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc())){
				params.addElement(dObj.getVisionOuc());
				CommonUtils.addToQuery("TAppr.VISION_OUC = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.VISION_OUC = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.VISION_OUC = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getRoleCode()) && !"-1".equalsIgnoreCase(dObj.getRoleCode())){
				params.addElement(dObj.getRoleCode());
				CommonUtils.addToQuery("TAppr.ROLE_CODE = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.ROLE_CODE = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.ROLE_CODE = ?", strRoleCodeQuery);
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				CommonUtils.addToQuery("TAppr.STAFF_ID = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.STAFF_ID = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.STAFF_ID = ?", strRoleCodeQuery);
			}
			if (dObj.getProcessStatus() != -1){
				params.addElement(dObj.getProcessStatus());
				CommonUtils.addToQuery("TAppr.PROCESS_STATUS = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.PROCESS_STATUS = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.PROCESS_STATUS = ?", strRoleCodeQuery);
			}
			if (dObj.getProcessMethod() != -1){
				params.addElement(new Integer(dObj.getProcessMethod()));
				CommonUtils.addToQuery("TAppr.KPI_PROCESS_METHOD = ?", strStaffQuery);
				CommonUtils.addToQuery("TPend.KPI_PROCESS_METHOD = ?", strOucQuery);
				CommonUtils.addToQuery("TPend.KPI_PROCESS_METHOD = ?", strRoleCodeQuery);
			}			
			String orderBy=" Order By COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID ";
			if (ValidationUtil.isValid(dObj.getAssignmentType()) && !"-1".equalsIgnoreCase(dObj.getAssignmentType())){
				if("INDIVIDUAL".equalsIgnoreCase(dObj.getAssignmentType())){
					params.addElement(dObj.getAssignmentType());
					CommonUtils.addToQuery("TAppr.ASSIGNMENT_TYPE = ?", strStaffQuery);
				}else if("OUC".equalsIgnoreCase(dObj.getAssignmentType())){
					params.addElement("Y");
					CommonUtils.addToQuery("TPend.OUC_LEVEL_FLAG = ?", strOucQuery);
					orderBy=" Order By COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, VISION_OUC ";
				}else if("RC".equalsIgnoreCase(dObj.getAssignmentType())){
					params.addElement("Y");
					CommonUtils.addToQuery("TPend.ROLE_CODE_FLAG = ?", strRoleCodeQuery);
					orderBy=" Order By COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, ROLE_CODE ";
				}
			}
			if("RC".equalsIgnoreCase(dObj.getAssignmentType())){
				RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						KPIProcessDefinitionVb kpiProcessDefinitionVb = new KPIProcessDefinitionVb();
						kpiProcessDefinitionVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
						kpiProcessDefinitionVb.setCountry(rs.getString("COUNTRY"));
						kpiProcessDefinitionVb.setLeBook(rs.getString("LE_BOOK"));
						kpiProcessDefinitionVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
						kpiProcessDefinitionVb.setKpiVersionDescription(rs.getString("KPI_VERSION_ID_DESC"));
						kpiProcessDefinitionVb.setRoleCode(rs.getString("ROLE_CODE"));
						kpiProcessDefinitionVb.setRoleCodeDesc(rs.getString("ROLE_CODE_DESC"));
						return kpiProcessDefinitionVb;
					}
				};
				return getQueryPopupResults(dObj, new StringBuffer(), strRoleCodeQuery, new String(), orderBy, params, mapper);
			}else if("OUC".equalsIgnoreCase(dObj.getAssignmentType())){
				RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						KPIProcessDefinitionVb kpiProcessDefinitionVb = new KPIProcessDefinitionVb();
						kpiProcessDefinitionVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
						kpiProcessDefinitionVb.setCountry(rs.getString("COUNTRY"));
						kpiProcessDefinitionVb.setLeBook(rs.getString("LE_BOOK"));
						kpiProcessDefinitionVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
						kpiProcessDefinitionVb.setKpiVersionDescription(rs.getString("KPI_VERSION_ID_DESC"));
						kpiProcessDefinitionVb.setVisionOuc(rs.getString("VISION_OUC"));
						kpiProcessDefinitionVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
						return kpiProcessDefinitionVb;
					}
				};
				return getQueryPopupResults(dObj, new StringBuffer(), strOucQuery, new String(), orderBy, params, mapper);
			}else{
				return getQueryPopupResults(dObj, new StringBuffer(), strStaffQuery, new String(), orderBy, params);
			}
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strStaffQuery==null)? "strStaffQuery is Null":strStaffQuery.toString()));
			logger.error("UNION");
			logger.error(((strOucQuery==null)? "strOucQuery is Null":strOucQuery.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<KPIProcessDefinitionVb> getQueryResultsForReview(KPIProcessDefinitionVb dObj, int intStatus){
		setServiceDefaults();
		List<KPIProcessDefinitionVb> collTemp = null;
		int intKeyFieldsCount = 5;
		
		String strQueryAppr = new String("Select TAppr.DEFINITION_ID, TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.STAFF_ID, " +
			"(SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.STAFF_ID) AS STAFF_NAME," +
			"TAppr.KPI_VERSION_ID, " +
			"Format(KV.START_DATE, 'dd-MM-yyyy') AS KPI_VERSION_START," +
			"Format(KV.END_DATE, 'dd-MM-yyyy') AS KPI_VERSION_END," +
			"KV.DESCRIPTION AS KPI_VERSION_ID_DESC," +
			"Format(TAppr.VALIDITY_START, 'dd-MM-yyyy') VALIDITY_START, Format(TAppr.VALIDITY_END, 'dd-MM-yyyy') VALIDITY_END, TAppr.ASSIGNMENT_TYPE_AT, " +
			"TAppr.ASSIGNMENT_TYPE, TAppr.VISION_OUC, " +
			"(SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC) AS VISION_OUC_DESC," +
			"TAppr.ALLOW_APPRAISE_REVIEW, TAppr.PROCESS_STATUS_NT, TAppr.PROCESS_STATUS, TAppr.OUC_LEVEL_FLAG, TAppr.KPI_PROCESS_DEF_STATUS_NT, " +
			"TAppr.KPI_PROCESS_DEF_STATUS, TAppr.KPI_PROCESS_METHOD_NT, TAppr.KPI_PROCESS_METHOD," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS, TAppr.ROLE_CODE, TAppr.ROLE_CODE_FLAG," +
			"ALLOW_APPRAISE_REVIEW, PROCESS_STATUS_NT, PROCESS_STATUS, OUC_LEVEL_FLAG " + 
			"From KPI_PROCESS_DEF TAppr, KPI_VERSIONS KV " + 
			"Where KV.COUNTRY = TAppr.COUNTRY AND KV.LE_BOOK = TAppr.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID AND " +
			"TAppr.DEFINITION_ID = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.KPI_VERSION_ID = ? ");
		
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getKpiVersionId();
		
		try
		{	
			if("INDIVIDUAL".equalsIgnoreCase(dObj.getAssignmentType())){
				objParams[4] = dObj.getStaffId();
				strQueryAppr = strQueryAppr + " AND STAFF_ID = ?";
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else if("OUC".equalsIgnoreCase(dObj.getAssignmentType())){
				objParams[4] = dObj.getVisionOuc();
				strQueryAppr = strQueryAppr + " AND OUC_LEVEL_FLAG = 'Y' AND VISION_OUC = ?";
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapper());
			}else if("RC".equalsIgnoreCase(dObj.getAssignmentType())){
				objParams[4] = dObj.getRoleCode();
				strQueryAppr = strQueryAppr + " AND ROLE_CODE_FLAG = 'Y'  AND ROLE_CODE = ?";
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
	public List<StaffIdVb> getStaffIdsByOucOrRole(KPIProcessDefinitionVb vObject){
		setServiceDefaults();
		List<StaffIdVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("SELECT ST.COUNTRY, ST.LE_BOOK, ST.STAFF_ID, ST.VISION_OUC, ST.ROLE_CODE FROM STAFF_ID  AS ST"+
			" WHERE ST.COUNTRY = ? AND ST.LE_BOOK = ? AND ST.STAFF_ID != 'NA' AND ST.STF_STATUS = 0 AND NOT EXISTS "+
			" (SELECT 'X' AS expr FROM KPI_PROCESS_DEF  AS KPD WHERE KPD.COUNTRY = ST.COUNTRY AND KPD.LE_BOOK = ST.LE_BOOK AND "+
			" ST.STAFF_ID = KPD.STAFF_ID AND KPD.KPI_VERSION_ID = ?) AND ST.DATE_OF_EMPLOYMENT <= dateadd(m, isnull("+
			" (SELECT VISION_VARIABLES.VALUE FROM VISION_VARIABLES WHERE VISION_VARIABLES.VARIABLE = 'NEW_HIRES_INTERVAL_IN_MONTHS' ), 6) * -1, sysdatetime())");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = vObject.getCountry();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getKpiVersionId();
		try
		{
			logger.info("Executing approved query");
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					StaffIdVb staffIdVb = new StaffIdVb();
					staffIdVb.setCountry(rs.getString("COUNTRY"));
					staffIdVb.setLeBook(rs.getString("LE_BOOK"));
					staffIdVb.setStaffId(rs.getString("STAFF_ID"));
					staffIdVb.setVisionOuc(rs.getString("VISION_OUC"));
					staffIdVb.setRoleCode(rs.getString("ROLE_CODE"));
					return staffIdVb;
				}
			};
			if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				objParams[3] = vObject.getVisionOuc();
				strQueryAppr.append(" AND ST.VISION_OUC = ?");
			}else{
				objParams[3] = vObject.getRoleCode();
				strQueryAppr.append(" AND ST.ROLE_CODE = ?");
			}
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, mapper);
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
	public List<StaffIdVb> getDistinctOfStaffIdsByOuc(KPIProcessDefinitionVb dObj){
		setServiceDefaults();
		List<StaffIdVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("SELECT COUNTRY, LE_BOOK, STAFF_ID, VISION_OUC FROM STAFF_ID " + 
				"Where COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND STAFF_ID != 'NA' AND STF_STATUS = 0 AND REPORTING_LINE != 'NA'");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getVisionOuc();

		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					StaffIdVb staffIdVb = new StaffIdVb();
					staffIdVb.setCountry(rs.getString("COUNTRY"));
					staffIdVb.setLeBook(rs.getString("LE_BOOK"));
					staffIdVb.setStaffId(rs.getString("STAFF_ID"));
					staffIdVb.setVisionOuc(rs.getString("VISION_OUC"));
					return staffIdVb;
				}
			};
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams, mapper);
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
	private List<StaffIdVb> getOucByStaffIds(KPIProcessDefinitionVb dObj){
		setServiceDefaults();
		List<StaffIdVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("SELECT COUNTRY, LE_BOOK, STAFF_ID, VISION_OUC, " +
			"(SELECT OUC_SHORT_DESC FROM OUC_CODES OC WHERE OC.VISION_OUC = STF.VISION_OUC AND OC.COUNTRY = STF.COUNTRY AND OC.LE_BOOK = STF.LE_BOOK) VISION_OUC_DESC, ROLE_CODE "+ 
			" FROM STAFF_ID STF Where STF.COUNTRY = ? AND STF.LE_BOOK = ? AND STF.STAFF_ID = ? AND STF.STF_STATUS = 0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getStaffId();

		try
		{
			logger.info("Executing approved query");
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					StaffIdVb staffIdVb = new StaffIdVb();
					staffIdVb.setCountry(rs.getString("COUNTRY"));
					staffIdVb.setLeBook(rs.getString("LE_BOOK"));
					staffIdVb.setStaffId(rs.getString("STAFF_ID"));
					staffIdVb.setVisionOuc(rs.getString("VISION_OUC"));
					staffIdVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
					staffIdVb.setRoleCode(rs.getString("ROLE_CODE"));
					return staffIdVb;
				}
			};
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, mapper);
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
	private List<KPIProcessDefinitionVb> getKpiDefinitionsByRoleOrOucLevel(KPIProcessDefinitionVb vObject){
		setServiceDefaults();
		List<KPIProcessDefinitionVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.DEFINITION_ID, TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.STAFF_ID, " +
		"(SELECT STAFF_NAME FROM STAFF_ID SI WHERE TAppr.COUNTRY = SI.COUNTRY AND TAppr.LE_BOOK = SI.LE_BOOK AND SI.STAFF_ID = TAppr.STAFF_ID) AS STAFF_NAME, TAppr.KPI_VERSION_ID," +
		"(SELECT Format(START_DATE, 'dd-MM-yyyy') FROM KPI_VERSIONS KV WHERE KV.COUNTRY = TAppr.COUNTRY AND KV.LE_BOOK = TAppr.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID) AS KPI_VERSION_START," +
		"(SELECT Format(END_DATE, 'dd-MM-yyyy') FROM KPI_VERSIONS KV WHERE KV.COUNTRY = TAppr.COUNTRY AND KV.LE_BOOK = TAppr.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID) AS KPI_VERSION_END," +
		"(SELECT DESCRIPTION FROM KPI_VERSIONS KV WHERE TAppr.COUNTRY = KV.COUNTRY AND TAppr.LE_BOOK = KV.LE_BOOK AND KV.KPI_VERSION_ID = TAppr.KPI_VERSION_ID) AS KPI_VERSION_ID_DESC, " +
		"Format(TAppr.VALIDITY_START, 'dd-MM-yyyy') VALIDITY_START, Format(TAppr.VALIDITY_END, 'dd-MM-yyyy') VALIDITY_END, TAppr.ASSIGNMENT_TYPE_AT, TAppr.ASSIGNMENT_TYPE, " +
		"TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.VISION_OUC) AS VISION_OUC_DESC," +
		"TAppr.ALLOW_APPRAISE_REVIEW, TAppr.PROCESS_STATUS_NT, TAppr.PROCESS_STATUS, TAppr.OUC_LEVEL_FLAG, TAppr.KPI_PROCESS_DEF_STATUS_NT, TAppr.KPI_PROCESS_DEF_STATUS," +
		"TAppr.KPI_PROCESS_METHOD_NT, TAppr.KPI_PROCESS_METHOD, " +
		"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
		"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS,ROLE_CODE,ROLE_CODE_FLAG "+
		"FROM KPI_PROCESS_DEF TAppr WHERE TAppr.KPI_PROCESS_DEF_STATUS = 0 " +
		"AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.DEFINITION_ID = ? AND TAppr.KPI_VERSION_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = vObject.getCountry();
		objParams[1] = vObject.getLeBook();
		objParams[2] = vObject.getKpiProcessDefId();
		objParams[3] = vObject.getKpiVersionId();

		try
		{
			if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				objParams[4] = vObject.getVisionOuc();
				strQueryAppr.append(" AND TAppr.OUC_LEVEL_FLAG = 'Y' AND VISION_OUC = ? ");
			}else{
				objParams[4] = vObject.getRoleCode();
				strQueryAppr.append(" AND TAppr.ROLE_CODE_FLAG = 'Y' AND ROLE_CODE = ? ");
			}
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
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
	private int checkKpiVersionMainForStaff(KPIProcessDefinitionVb vObject){
		int count = 0;
		final int intKeyFieldsCount = 4;
		String strQuery = new String("Select  count(1) From KPI_PROCESS_DEF Where COUNTRY = ? AND LE_BOOK = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getKpiVersionId();
		objParams[3] =vObject.getStaffId();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}		
	}
	private List<KPIProcessRoutingVb> getDistinctOfRouters(KPIProcessDefinitionVb dObj){
		setServiceDefaults();
		List<KPIProcessRoutingVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("SELECT DISTINCT APPRAISER_STAFF_ID FROM KPI_ROUTING TAppr WHERE TAppr.COUNTRY = ? AND " +
		"TAppr.LE_BOOK = ? AND TAppr.DEFINITION_ID = ? AND TAppr.KPI_VERSION_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiProcessDefId();
		objParams[3] = dObj.getKpiVersionId();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getAppraiserStaffMapper());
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
	private List<KPIProcessRoutingVb> getDistinctOfAppraiserStaffIds(KPIProcessDefinitionVb dObj){
		setServiceDefaults();
		List<KPIProcessRoutingVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		String strQueryAppr = new String("SELECT DISTINCT APPRAISER_STAFF_ID FROM KPI_ROUTING KPR WHERE  KPR.ROUTING_STATUS = 0 AND "+ 
		" KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getKpiProcessDefId();
		objParams[3] = dObj.getKpiVersionId();
		objParams[4] = dObj.getStaffId();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getAppraiserStaffMapper());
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
	
	public List<KPIProcessRoutingVb> getReportingLineByStaffId(KPIProcessDefinitionVb dObj){
		setServiceDefaults();
		List<KPIProcessRoutingVb> collTemp = null;
		int intKeyFieldsCount = 9;
		String strQueryAppr = new String("SELECT COUNTRY, LE_BOOK, STAFF_ID,STAFF_NAME, REPORTING_LINE, 1 STAF_SORT , " +
				"CASE WHEN (Select value from VISION_VARIABLES where variable = 'ENABLE_360_DEGRE_APPRAISAL') = 'N' THEN 100  " +
				"ELSE round(100 - ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='KPI_SUBORDINATE_WEIGHTAGE'),10),0) END AS APPRAISER_WEIGHTAGE FROM STAFF_ID WHERE " +
				"STAFF_ID =(SELECT REPORTING_LINE FROM  STAFF_ID WHERE COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND REPORTING_LINE != ?) " +
				"AND STAFF_ID != 'NA' AND COUNTRY = ? AND LE_BOOK = ? " +
				"UNION SELECT  COUNTRY, LE_BOOK, STAFF_ID,STAFF_NAME, REPORTING_LINE, 0 STAF_SORT, " +
				"round((ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='KPI_SUBORDINATE_WEIGHTAGE'),10)/COUNT( staff_id) OVER ( PARTITION BY COUNTRY, LE_BOOK, REPORTING_LINE)),2)  APPRAISER_WEIGHTAGE  " + 
				" FROM STAFF_ID, VISION_VARIABLES WHERE VALUE='Y' AND VARIABLE='ENABLE_360_DEGRE_APPRAISAL' AND COUNTRY = ? AND LE_BOOK = ? AND  REPORTING_LINE = ? AND STAFF_ID != REPORTING_LINE ORDER BY 6 DESC");
		String strQueryAppr1 = new String("WITH cte(COUNTRY, LE_BOOK, STAFF_ID,STAFF_NAME, REPORTING_LINE,STAF_SORT,APPRAISER_WEIGHTAGE) AS "+
				" (SELECT t1.country, t1.Le_Book, t1.staff_id, STAFF_NAME, t1.reporting_line, 1 STAF_SORT,"+
				" CASE WHEN (Select value from VISION_VARIABLES where variable = 'ENABLE_360_DEGRE_APPRAISAL') = 'N' THEN 100"+
				" ELSE round(100 - ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='KPI_SUBORDINATE_WEIGHTAGE'),10),2) END AS APPRAISER_WEIGHTAGE"+
				" FROM staff_id t1 where t1.reporting_line !='NA'AND COUNTRY = ?  AND LE_BOOK = ? AND staff_id = ? UNION"+
				" (SELECT COUNTRY, LE_BOOK, STAFF_ID,STAFF_NAME, REPORTING_LINE, 1 STAF_SORT,"+
				" round((ISNULL((SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE ='KPI_SUBORDINATE_WEIGHTAGE'),10)/COUNT( staff_id)"+
				" OVER ( PARTITION BY COUNTRY, LE_BOOK, REPORTING_LINE)),2)  APPRAISER_WEIGHTAGE  "+
				" FROM STAFF_ID, VISION_VARIABLES WHERE VALUE='Y' AND VARIABLE='ENABLE_360_DEGRE_APPRAISAL' "+
				" AND COUNTRY = ? AND LE_BOOK = ? AND REPORTING_LINE = ? AND STAFF_ID != REPORTING_LINE) UNION ALL"+
				" SELECT ST.COUNTRY, ST.LE_BOOK, ST.STAFF_ID,ST.STAFF_NAME, ST.REPORTING_LINE,  STAF_SORT+1,APPRAISER_WEIGHTAGE"+
				" FROM staff_id ST , cte WHERE CTE.reporting_line = ST.STAFF_ID AND ST.COUNTRY=cte.COUNTRY AND ST.LE_BOOK = cte.LE_BOOK AND ST.staff_id != ST.reporting_line )"+
				" SELECT COUNTRY,LE_BOOK,STAFF_ID,STAFF_NAME,REPORTING_LINE,STAF_SORT AS LEVEL,APPRAISER_WEIGHTAGE FROM CTE WHERE STAF_SORT <= 4 ");
		Object objParams[];
		if(dObj.getProcessMethod() == 10){
			objParams = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getCountry();
			objParams[1] = dObj.getLeBook();
			objParams[2] = dObj.getStaffId();
			objParams[3] = dObj.getStaffId();
			objParams[4] = dObj.getCountry();
			objParams[5] = dObj.getLeBook();
			objParams[6] = dObj.getCountry();
			objParams[7] = dObj.getLeBook();
			objParams[8] = dObj.getStaffId();
		}else{
			intKeyFieldsCount = 6;
			objParams = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getCountry();
			objParams[1] = dObj.getLeBook();
			objParams[2] = dObj.getStaffId();
			objParams[3] = dObj.getCountry();
			objParams[4] = dObj.getLeBook();
			objParams[5] = dObj.getStaffId();			
		}
		try
		{
			logger.info("Executing approved query");
			if(dObj.getProcessMethod() == 10){
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getReportingLineByStaffId());	
			}else{
				collTemp = getJdbcTemplate().query(strQueryAppr1.toString(),objParams,getReportingLineByStaffId1());
				int maxLevel = getMaxLevel(collTemp);
				for(KPIProcessRoutingVb kpiRouteVb:collTemp){
					if(kpiRouteVb.getInternalStatus() == 0){
						kpiRouteVb.setInternalStatus(maxLevel+1);
						kpiRouteVb.setAllowSelfAppraisal("N");
						kpiRouteVb.setRouteType("P");
					}else if(kpiRouteVb.getInternalStatus() != 1){
						kpiRouteVb.setAllowSelfAppraisal("Y");
					}
				}
			}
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
	private int getMaxLevel(List<KPIProcessRoutingVb> kpiRoutings){
		int maxLevel = 1;
		for(KPIProcessRoutingVb kpiRouteVb:kpiRoutings){
			if(kpiRouteVb.getInternalStatus()>maxLevel)
				maxLevel =kpiRouteVb.getInternalStatus(); 
		}
		return maxLevel;
	}
	private RowMapper getReportingLineByStaffId(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessRoutingVb staffIdVb = new KPIProcessRoutingVb();
				staffIdVb.setStaffId(rs.getString("STAFF_ID"));
				staffIdVb.setStaffIdName(rs.getString("STAFF_NAME"));
				staffIdVb.setInternalStatus(rs.getInt("STAF_SORT")); // staffOrder
				staffIdVb.setAppraiserWeightage(rs.getString("APPRAISER_WEIGHTAGE"));
				return staffIdVb;
			}
		};
		return mapper;
	}
	private RowMapper getReportingLineByStaffId1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessRoutingVb staffIdVb = new KPIProcessRoutingVb();
				staffIdVb.setStaffId(rs.getString("STAFF_ID"));
				staffIdVb.setStaffIdName(rs.getString("STAFF_NAME"));
				staffIdVb.setInternalStatus(rs.getInt("LEVEL")); // staffOrder
				staffIdVb.setAppraiserWeightage(rs.getString("APPRAISER_WEIGHTAGE"));
				return staffIdVb;
			}
		};
		return mapper;
	}
	public List<StaffIdVb> getSubordinatesByStaffId(KPIProcessDefinitionVb dObj){
		setServiceDefaults();
		List<StaffIdVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("SELECT  COUNTRY, LE_BOOK, STAFF_ID,STAFF_NAME, REPORTING_LINE, 0 STAF_SORT " +
			"FROM STAFF_ID WHERE COUNTRY = ? AND LE_BOOK = ? AND  REPORTING_LINE = ? AND STAFF_ID != REPORTING_LINE ORDER BY 6 DESC");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getCountry();
		objParams[1] = dObj.getLeBook();
		objParams[2] = dObj.getStaffId();
		try
		{
			logger.info("Executing approved query");
			RowMapper mapper = new RowMapper(){
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					StaffIdVb staffIdVb = new StaffIdVb();
					staffIdVb.setStaffId(rs.getString("STAFF_ID"));
					staffIdVb.setStaffName(rs.getString("STAFF_NAME"));
					staffIdVb.setInternalStatus(rs.getInt("STAF_SORT"));
					return staffIdVb;
				}
			};
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, mapper);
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
	@Override
	protected List<KPIProcessDefinitionVb> selectApprovedRecord(KPIProcessDefinitionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<KPIProcessDefinitionVb> doSelectPendingRecord(KPIProcessDefinitionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(KPIProcessDefinitionVb records){return records.getKpiProcessDefStatus();}
	@Override
	protected void setStatus(KPIProcessDefinitionVb vObject,int status){vObject.setKpiProcessDefStatus(status);}
	@Override
	protected int doInsertionAppr(KPIProcessDefinitionVb vObject){
	String query = "Insert Into KPI_PROCESS_DEF (DEFINITION_ID, COUNTRY, LE_BOOK, STAFF_ID, KPI_VERSION_ID, VALIDITY_START, " +
		"VALIDITY_END, ASSIGNMENT_TYPE_AT, ASSIGNMENT_TYPE, VISION_OUC, ALLOW_APPRAISE_REVIEW, PROCESS_STATUS_NT, PROCESS_STATUS, OUC_LEVEL_FLAG, KPI_PROCESS_DEF_STATUS_NT, KPI_PROCESS_DEF_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION, ROLE_CODE, ROLE_CODE_FLAG, KPI_PROCESS_METHOD_NT, KPI_PROCESS_METHOD) "+
		"Values (?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , ?, GetDate(), GetDate(), ?, ?, ?, ?)";
	Object[] args = {vObject.getKpiProcessDefId(),vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), 
		vObject.getKpiVersionId(), vObject.getAppraisalStart(), vObject.getAppraisalEnd(), vObject.getAssignmentTypeAt(), vObject.getAssignmentType(),
		vObject.getVisionOuc(), vObject.getAllowAppraiseReview(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), vObject.getOucLevelFlag(), vObject.getKpiProcessDefStatusNt(), vObject.getKpiProcessDefStatus(),
		vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRoleCode(), vObject.getRoleCodeFlag(), vObject.getProcessMethodNt(), vObject.getProcessMethod()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(KPIProcessDefinitionVb vObject){
		String query = "Insert Into KPI_PROCESS_DEF_PEND (DEFINITION_ID, COUNTRY, LE_BOOK, STAFF_ID, KPI_VERSION_ID, VALIDITY_START, " +
		"VALIDITY_END, ASSIGNMENT_TYPE_AT, ASSIGNMENT_TYPE, VISION_OUC, ALLOW_APPRAISE_REVIEW, PROCESS_STATUS_NT, PROCESS_STATUS, OUC_LEVEL_FLAG, KPI_PROCESS_DEF_STATUS_NT, KPI_PROCESS_DEF_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION, KPI_PROCESS_METHOD_NT, KPI_PROCESS_METHOD) "+
		"Values (?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , ?, GetDate(), GetDate(), ?, ?)";
	Object[] args = {vObject.getKpiProcessDefId(),vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), 
		vObject.getKpiVersionId(), vObject.getAppraisalStart(), vObject.getAppraisalEnd(), vObject.getAssignmentTypeAt(), vObject.getAssignmentType(),
		vObject.getVisionOuc(), vObject.getAllowAppraiseReview(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), vObject.getOucLevelFlag(), vObject.getKpiProcessDefStatusNt(), vObject.getKpiProcessDefStatus(),
		vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(), vObject.getProcessMethodNt(), vObject.getProcessMethod()};   
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(KPIProcessDefinitionVb vObject){
		String query = "Insert Into KPI_PROCESS_DEF_PEND (DEFINITION_ID, COUNTRY, LE_BOOK, STAFF_ID, KPI_VERSION_ID, VALIDITY_START, " +
		"VALIDITY_END, ASSIGNMENT_TYPE_AT, ASSIGNMENT_TYPE, VISION_OUC, ALLOW_APPRAISE_REVIEW, PROCESS_STATUS_NT, PROCESS_STATUS, OUC_LEVEL_FLAG, KPI_PROCESS_DEF_STATUS_NT, KPI_PROCESS_DEF_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION, KPI_PROCESS_METHOD_NT, KPI_PROCESS_METHOD) "+
		"Values (?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? , ?, GetDate(), CONVERT(datetime, ?, 103), ?, ?)";
		Object[] args = {vObject.getKpiProcessDefId(),vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), 
				vObject.getKpiVersionId(), vObject.getAppraisalStart(), vObject.getAppraisalEnd(), vObject.getAssignmentTypeAt(), vObject.getAssignmentType(),
				vObject.getVisionOuc(), vObject.getAllowAppraiseReview(), vObject.getProcessStatusNt(), vObject.getProcessStatus(), vObject.getOucLevelFlag(), vObject.getKpiProcessDefStatusNt(), vObject.getKpiProcessDefStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(), vObject.getProcessMethodNt(), vObject.getProcessMethod()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(KPIProcessDefinitionVb vObject){
		String query = "Update KPI_PROCESS_DEF Set VALIDITY_START = CONVERT(datetime, ?, 103), VALIDITY_END = CONVERT(datetime, ?, 103), ASSIGNMENT_TYPE = ?, VISION_OUC =?, "+
			" ALLOW_APPRAISE_REVIEW = ?, PROCESS_STATUS_NT = ?, PROCESS_STATUS = ?, OUC_LEVEL_FLAG = ?, ROLE_CODE=?, ROLE_CODE_FLAG=?, KPI_PROCESS_DEF_STATUS = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ?, " +
			" KPI_PROCESS_METHOD_NT = ?, KPI_PROCESS_METHOD = ? Where DEFINITION_ID = ?" +
			" AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
		Object[] args = {vObject.getAppraisalStart(), vObject.getAppraisalEnd(), vObject.getAssignmentType(),vObject.getVisionOuc(), vObject.getAllowAppraiseReview(),
				vObject.getProcessStatusNt(), vObject.getProcessStatus(), vObject.getOucLevelFlag(),vObject.getRoleCode(), vObject.getRoleCodeFlag(),
			vObject.getKpiProcessDefStatus(), vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			vObject.getInternalStatus(), vObject.getProcessMethodNt(), vObject.getProcessMethod(), vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(KPIProcessDefinitionVb vObject){
		String query = "Update KPI_PROCESS_DEF_PEND Set VALIDITY_START = CONVERT(datetime, ?, 103), VALIDITY_END = CONVERT(datetime, ?, 103), ASSIGNMENT_TYPE = ?, VISION_OUC =?, "+
		"ALLOW_APPRAISE_REVIEW = ?, PROCESS_STATUS_NT = ?, PROCESS_STATUS = ?, OUC_LEVEL_FLAG = ?, KPI_PROCESS_DEF_STATUS = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ?, " +
		"KPI_PROCESS_METHOD_NT = ?, KPI_PROCESS_METHOD = ? Where DEFINITION_ID = ?" +
		"AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
	Object[] args = {vObject.getAppraisalStart(), vObject.getAppraisalEnd(), vObject.getAssignmentType(),vObject.getVisionOuc(), vObject.getAllowAppraiseReview(),
			vObject.getProcessStatusNt(), vObject.getProcessStatus(), vObject.getOucLevelFlag(),
		vObject.getKpiProcessDefStatus(), vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
		vObject.getInternalStatus(), vObject.getProcessMethodNt(), vObject.getProcessMethod(), vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KPIProcessDefinitionVb vObject){
		String query = "Delete From KPI_PROCESS_DEF Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(KPIProcessDefinitionVb vObject){
		String query = "Delete From KPI_PROCESS_DEF_PEND Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doDeleteApprProcessResults(KPIProcessDefinitionVb vObject){
		String query = "Delete From KPI_PROCESS_RESULTS Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doDeleteApprProcessResultsDet(KPIProcessDefinitionVb vObject){
		String query = "Delete From KPI_PROCESS_RESULTS_DET Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doDeleteApprProcessAppraiserResults(KPIProcessDefinitionVb vObject){
		String query = "Delete From KPI_APPRAISER_RESULTS Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID =  ? AND KPI_VERSION_ID = ?";
		Object[] args = {vObject.getKpiProcessDefId(), vObject.getCountry(), vObject.getLeBook(), vObject.getStaffId(), vObject.getKpiVersionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(KPIProcessDefinitionVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getKpiProcessDefId();
			strErrMsg =  strErrMsg + "KPI_VERSION_ID:" + vObject.getKpiVersionId();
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
	protected String getAuditString(KPIProcessDefinitionVb vObject){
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
		strAudit.append(vObject.getAssignmentTypeAt());
		strAudit.append("!|#");
		if(vObject.getAssignmentType() != null)
			strAudit.append(vObject.getAssignmentType().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getVisionOuc() != null)
			strAudit.append(vObject.getVisionOuc().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStaffId() != null)
			strAudit.append(vObject.getStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");		
		if(vObject.getAppraisalStart() != null)
			strAudit.append(vObject.getAppraisalStart().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAppraisalEnd() != null)
			strAudit.append(vObject.getAppraisalEnd().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAllowAppraiseReview() != null)
			strAudit.append(vObject.getAllowAppraiseReview().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getOucLevelFlag() != null)
			strAudit.append(vObject.getOucLevelFlag().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getProcessStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getProcessStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getKpiProcessDefStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getKpiProcessDefStatus());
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
		strAudit.append(vObject.getProcessMethodNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getProcessMethod());
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "KPIProcess";
		serviceDesc = CommonUtils.getResourceManger().getString("kpiProcess");
		tableName = "KPI_PROCESS_DEF";
		childTableName = "KPI_PROCESS_DEF";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	private KPIProcessRoutingVb createRouting(KPIProcessDefinitionVb vObj, int seq, String appraiserStaffId, KPIProcessRoutingVb rounting,int processMethod){
		KPIProcessRoutingVb routingVb = rounting == null ? new KPIProcessRoutingVb() : rounting;
		routingVb.setCountry(vObj.getCountry());
		routingVb.setLeBook(vObj.getLeBook());
		routingVb.setKpiProcessDefId(vObj.getKpiProcessDefId());
		routingVb.setKpiVersionId(vObj.getKpiVersionId());
		routingVb.setStaffId(vObj.getStaffId());
		if(processMethod != 20){
			routingVb.setRoutingSequence(""+seq);
		}
		routingVb.setAppraiserStaffId(appraiserStaffId);
		routingVb.setAllowAppraiserWeightage("N");
		routingVb.setRouteType("S");
		routingVb.setAssessmentStatsus(1);
		routingVb.setAssesstmentStatusNT(205);
		routingVb.setAppriseeReviewStatusNT(207);
		routingVb.setAppriseeReviewStatus(0);
		routingVb.setRoutingStatus(0);
		routingVb.setRoutingStatusNt(1);
		routingVb.setRecordIndicatorNt(7);
		routingVb.setAssessmentEndDate(vObj.getAppraisalEnd());
		routingVb.setVerificationRequired(false);
		routingVb.setStaticDelete(false);
		return routingVb;
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(KPIProcessDefinitionVb vObject) throws RuntimeCustomException{
		ExceptionCode exceptionCode = null;
		List<KPIProcessDefinitionVb> collTemp = null;
		setServiceDefaults();
		// check Assignment Type is OUC OR Individual
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if("OUC".equalsIgnoreCase(vObject.getAssignmentType()) || "RC".equalsIgnoreCase(vObject.getAssignmentType())){
			doInsertByRoleOrOUC(vObject);
		}else{
			// if Assignment Type is INDIVIDUAL 
			if(checkKpiVersionMainForStaff(vObject)>0){
				throw new RuntimeCustomException("KPI Process already defined for the same Staff and version under different definition");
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
				int intStaticDeletionFlag = getStatus(collTemp.get(0));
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
			// if the Vision OUC is blank Get OUC from Staff Id table and set the Vision OUC value in the Process Definition table 
			List<StaffIdVb> staffsList = getOucByStaffIds(vObject);
			if(staffsList!=null && staffsList.size()>0){
				vObject.setVisionOuc(staffsList.get(0).getVisionOuc());
				vObject.setVisionOucDesc(staffsList.get(0).getVisionOucDesc());
				vObject.setRoleCode(staffsList.get(0).getRoleCode());
			}
			// Try inserting the record
			vObject.setProcessStatus(0);
			vObject.setOucLevelFlag("N");
			vObject.setRoleCodeFlag("N");
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			//vObject.setVerifier(getIntCurrentUserId());
			retVal = doInsertionAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Insert KPI Process Details data to KPI_PROCESS_DET table
			for(KPIProcessDefinitionDetailsVb lObject : vObject.getKpiProcessDetails()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					lObject.setAppraiseeReviewStatus(0);
					exceptionCode = getKpiProcessDefinitionDetailsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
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
		   	// If The KPI Process Routing is null or Size is Zero the get the Reported Line for the Staff
		   	if(vObject.getKpiProcessRoutings().size() == 0){
		   		List<KPIProcessRoutingVb> staffIdsList1 = getReportingLineByStaffId(vObject);
		   		for(KPIProcessRoutingVb staffVb : staffIdsList1){
		   			KPIProcessRoutingVb dObj = new KPIProcessRoutingVb();
		   			dObj.setAppraiserStaffId(staffVb.getStaffId());
		   			dObj.setAppraiserStaffName(staffVb.getStaffIdName());
		   			if(vObject.getProcessMethod() == 10){
			   			if(staffVb.getInternalStatus() == 0){
			   				dObj.setAllowSelfAppraisal("N");
			   			}else{
			   				dObj.setAllowSelfAppraisal(vObject.getAllowSelfAppraisal());
			   			}
		   			}
		   			staffVb.setInternalStatus(0);
		   			vObject.getKpiProcessRoutings().add(dObj);
		   		}
		   	}
			int seq = 1;
			// Insert the KPI Routing data to KPI_ROUTING_DET table
			for(KPIProcessRoutingVb routingVb : vObject.getKpiProcessRoutings()){
				createRouting(vObject, seq, routingVb.getAppraiserStaffId(), routingVb,vObject.getProcessMethod());
				if(vObject.getProcessMethod() == 10){
					routingVb.setParentSequence("");
				}
				routingVb.setAppriseeRejectCount(0);
				routingVb.setAppraiseReviewComments("");
				routingVb.setInternalStatus(0);
				exceptionCode = getKpiProcessRoutingDao().doInsertApprRecordForNonTrans(routingVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// if the KPI Rouiting Deails is there we Insert Routing Details to KPI_ROUTING_DET Table
				if(routingVb.getRoutingDetailsAC()!=null && routingVb.getRoutingDetailsAC().size()>0){
					for(KPIProcessRoutingDetailsVb routeDetailsVb : routingVb.getRoutingDetailsAC()){
						for(KPIProcessDefinitionDetailsVb processDetVb : vObject.getKpiProcessDetails()){
							if(processDetVb.isChecked() && processDetVb.getKpiId() != null && processDetVb.getKpiId().equalsIgnoreCase(routeDetailsVb.getKpiId())){
								routeDetailsVb.setVerificationRequired(vObject.isVerificationRequired());
								routeDetailsVb.setStaticDelete(vObject.isStaticDelete());
								exceptionCode = getKpiProcessRoutingDetailsDao().doInsertApprRecordForNonTrans(routeDetailsVb);
								if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
									int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
									if(index >=0 ){
										strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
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
				}else{
					// if the KPI Routing Details is Not there we Insert Routing Details to KPI_ROUTING_DET Table
					for(KPIProcessDefinitionDetailsVb processDetVb : vObject.getKpiProcessDetails()){
						if(processDetVb.isChecked()){
							KPIProcessRoutingDetailsVb routDetVb = createRoutingDetailVb(vObject, routingVb.getAppraiserStaffId(), processDetVb.getKpiId());
							exceptionCode = getKpiProcessRoutingDetailsDao().doInsertApprRecordForNonTrans(routDetVb);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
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
				seq++;
			}
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			exceptionCode = writeAuditLog(vObject, null);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}			
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doInsertByRoleOrOUC(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode = null;
		List<KPIProcessDefinitionVb> collTemp = null;
		DeepCopy<KPIProcessDefinitionVb> deepCopy = new DeepCopy<KPIProcessDefinitionVb>();
		ArrayList<KPIProcessDefinitionVb> kpiProcessDefList = new ArrayList<KPIProcessDefinitionVb>();
		// check the OUC Level Flag is the records already exits then return duplicate insertion. 
		List<KPIProcessDefinitionVb> processList = getKpiDefinitionsByRoleOrOucLevel(vObject);
		if(!processList.isEmpty()){
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// the The All the Staff based on the Vision OUC
		List<StaffIdVb> staffIdsList = getStaffIdsByOucOrRole(vObject);
		if(staffIdsList == null || staffIdsList.isEmpty()){
			if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				throw new RuntimeCustomException("Staffs not maintained for the selected OUC or \n Process is already defined for all the staff's under this OUC.");
			}else{
				throw new RuntimeCustomException("Staffs not maintained for the selected Role Code or \n Process is already defined for all the staff's under this Role Code.");
			}
		}
		for(StaffIdVb stafffIdVb : staffIdsList){
			KPIProcessDefinitionVb vObj = deepCopy.copy(vObject);
			vObj.setStaffId(stafffIdVb.getStaffId());
			vObj.setVisionOuc(stafffIdVb.getVisionOuc());
			vObj.setRoleCode(stafffIdVb.getRoleCode());
			vObj.setAssignmentType("INDIVIDUAL");
			if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
				vObj.setOucLevelFlag("Y");
			}else{
				vObj.setRoleCodeFlag("Y");
			}
			kpiProcessDefList.add(vObj);
			vObj.setMaker(getIntCurrentUserId());
			collTemp = selectApprovedRecord(vObj);
			if (collTemp == null){
				logger.error("Collection is null for Select Approved Record");
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If record already exists in the approved table, reject the addition
			if (collTemp.size() > 0 ){
				int intStaticDeletionFlag = getStatus(collTemp.get(0));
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
			vObj.setRecordIndicator(Constants.STATUS_ZERO);
			//vObj.setVerifier(getIntCurrentUserId());
			vObj.setAssignmentType("INDIVIDUAL");
			vObj.setProcessStatus(0);

			retVal = doInsertionAppr(vObj);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Insert Process Definition Details List to KPI_PROCESS_DET table
			for(KPIProcessDefinitionDetailsVb lObject : vObj.getKpiProcessDetails()){
				lObject.setStaffId(stafffIdVb.getStaffId());
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					lObject.setAppraiseeReviewStatus(0);
					exceptionCode = getKpiProcessDefinitionDetailsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
			// get the Reporting Line for the Staff and Insert Into the KPI_ROUTING TABLE
			List<KPIProcessRoutingVb> staffIdsList1 = getReportingLineByStaffId(vObj);
			int seq = 1;
			for(KPIProcessRoutingVb appraiserStafffIdVb : staffIdsList1){
				KPIProcessRoutingVb routingVb = createRouting(vObj,seq,appraiserStafffIdVb.getStaffId(), appraiserStafffIdVb,vObject.getProcessMethod());
				if(vObject.getProcessMethod() == 10){
					if(stafffIdVb.getInternalStatus() == 0){
						routingVb.setAllowSelfAppraisal("N");
					}else{
						routingVb.setAllowSelfAppraisal(vObj.getAllowSelfAppraisal());
					}
				}
				routingVb.setInternalStatus(0);
				exceptionCode = getKpiProcessRoutingDao().doInsertApprRecordForNonTrans(routingVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Insert the Routing Details to KPI_ROUTING_DET for the selected KPI Process Definition Details 
				for(KPIProcessDefinitionDetailsVb processDefDetVb : vObject.getKpiProcessDetails()){
					if(processDefDetVb.isChecked()){
						KPIProcessRoutingDetailsVb routDetVb = createRoutingDetailVb(vObj, routingVb.getAppraiserStaffId(), processDefDetVb.getKpiId()); 
						exceptionCode = getKpiProcessRoutingDetailsDao().doInsertApprRecordForNonTrans(routDetVb);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
				seq++;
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
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(KPIProcessDefinitionVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		// Check the Assignment Type is OUC Or Individual
		if("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
			vObject.setOucLevelFlag("N");
			vObject.setRoleCodeFlag("N");
			exceptionCode = doUpdateSingalRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}			
		}else{
			// Adding the new KPI Id to KPI Definition Details and Routing details Tables   
			List<KPIProcessDefinitionVb> kpiDefinitionsList = getKpiDefinitionsByRoleOrOucLevel(vObject);
			for(KPIProcessDefinitionVb vObj : kpiDefinitionsList){
				// check the AllowAppraiseReview is N then Update the Process Status is Initiated else Process Status is Not Started
				vObj.setProcessStatus(0);
				vObject.setProcessStatus(vObj.getProcessStatus());
				vObj.setAllowAppraiseReview(vObject.getAllowAppraiseReview());
				vObj.setRecordIndicator(Constants.STATUS_ZERO);
				retVal = doUpdateAppr(vObj);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				for(KPIProcessDefinitionDetailsVb lObject : vObject.getKpiProcessDetails()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						lObject.setStaffId(vObj.getStaffId());
						//To check whether the Kpi which is already Exists or not.
						ArrayList collTempDetails = (ArrayList)getKpiProcessDefinitionDetailsDao().selectApprovedRecord(lObject);
						if(collTempDetails != null){
							if(collTempDetails.size() > 0){
								lObject.setNewRecord(false);
							}
							
						}
						
						if(lObject.isNewRecord()){
							exceptionCode = getKpiProcessDefinitionDetailsDao().doInsertApprRecordForNonTrans(lObject);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
								}else{
									strErrorDesc +=" "+exceptionCode.getErrorMsg();
								}
								exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
								throw buildRuntimeCustomException(exceptionCode);
							}
							// fetch the distinct of the ApprserStaff Ids for and insert the new Kpi Id into KPI Routing Details table
							List<KPIProcessRoutingVb> routingList = getDistinctOfAppraiserStaffIds(vObj);
							if(routingList != null && routingList.size() > 0){
								for(KPIProcessRoutingVb routeVb: routingList){
									KPIProcessRoutingDetailsVb routeDetVb = new KPIProcessRoutingDetailsVb();
									routeDetVb.setCountry(vObj.getCountry());
									routeDetVb.setLeBook(vObj.getLeBook());
									routeDetVb.setKpiProcessDefId(vObj.getKpiProcessDefId());
									routeDetVb.setKpiVersionId(vObj.getKpiVersionId());
									routeDetVb.setStaffId(vObj.getStaffId());
									routeDetVb.setKpiId(lObject.getKpiId());
									routeDetVb.setAppraiserStaffId(routeVb.getAppraiserStaffId());
									exceptionCode = getKpiProcessRoutingDetailsDao().doInsertApprRecordForNonTrans(routeDetVb);
									if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
										int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed -");
										if(index >=0 ){
											strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed -", "-");
										}else{
											strErrorDesc +=" "+exceptionCode.getErrorMsg();
										}
										exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
										throw buildRuntimeCustomException(exceptionCode);
									}								
								}
							}
						}else{
							exceptionCode = getKpiProcessDefinitionDetailsDao().doUpdateApprRecordForNonTrans(lObject);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed -");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed -", "-");
								}else{
									strErrorDesc +=" "+exceptionCode.getErrorMsg();
								}
								exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
								throw buildRuntimeCustomException(exceptionCode);
							}
						}
					}
				}
				/*//Update the routing table with self appraisal review flag.
				if("OUC".equalsIgnoreCase(vObject.getAssignmentType())){
					updateAllowSelfAppraisalFlagByOUCLevelFlag(vObject);
				}else{
					updateAllowSelfAppraisalFlagByRoleCodeFlag(vObject);
				}*/
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private int updateAllowSelfAppraisalFlagByOUCLevelFlag(KPIProcessDefinitionVb vObject){
		String query ="UPDATE  KPI_ROUTING KPR SET ALLOW_SELF_APPRAISAL = ? WHERE  EXISTS (SELECT 'X' FROM  KPI_PROCESS_DEF KPDD " +
				"WHERE  KPR.COUNTRY = KPDD.COUNTRY AND KPR.LE_BOOK = KPDD.LE_BOOK AND KPR.DEFINITION_ID = KPDD.DEFINITION_ID " +
				"AND KPR.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID  AND KPR.STAFF_ID = KPDD.STAFF_ID AND KPDD.OUC_LEVEL_FLAG = 'Y' AND VISION_OUC = ?) " +
				"AND KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? ";
		Object[] args= {vObject.getAllowSelfAppraisal(), vObject.getVisionOuc(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getKpiProcessDefId(),vObject.getKpiVersionId()};
		return 	getJdbcTemplate().update(query,args);
	}
	private int updateAllowSelfAppraisalFlagByRoleCodeFlag(KPIProcessDefinitionVb vObject){
		String query ="UPDATE  KPI_ROUTING KPR SET ALLOW_SELF_APPRAISAL = ? WHERE  EXISTS (SELECT 'X' FROM  KPI_PROCESS_DEF KPDD " +
				"WHERE  KPR.COUNTRY = KPDD.COUNTRY AND KPR.LE_BOOK = KPDD.LE_BOOK AND KPR.DEFINITION_ID = KPDD.DEFINITION_ID " +
				"AND KPR.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID  AND KPR.STAFF_ID = KPDD.STAFF_ID AND KPDD.ROLE_CODE_FLAG = 'Y' AND ROLE_CODE = ?) " +
				"AND KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? ";
		Object[] args= {vObject.getAllowSelfAppraisal(), vObject.getRoleCode(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getKpiProcessDefId(),vObject.getKpiVersionId()};
		return 	getJdbcTemplate().update(query,args);
	}
	private int updateAllowSelfAppraisalFlagByStaffId(KPIProcessDefinitionVb vObject, String subordinates){
		String query = "";
		if(ValidationUtil.isValid(subordinates)){
		query ="UPDATE  KPI_ROUTING KPR SET ALLOW_SELF_APPRAISAL = ? WHERE  EXISTS (SELECT 'X' FROM  KPI_PROCESS_DEF KPDD " +
				"WHERE  KPR.COUNTRY = KPDD.COUNTRY AND KPR.LE_BOOK = KPDD.LE_BOOK AND KPR.DEFINITION_ID = KPDD.DEFINITION_ID " +
				"AND KPR.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID  AND KPR.STAFF_ID = KPDD.STAFF_ID AND KPR.APPRAISER_STAFF_ID NOT IN ("+subordinates+") ) " +
				"AND KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";
		}else{
			query ="UPDATE  KPI_ROUTING KPR SET ALLOW_SELF_APPRAISAL = ? WHERE  EXISTS (SELECT 'X' FROM  KPI_PROCESS_DEF KPDD " +
			"WHERE  KPR.COUNTRY = KPDD.COUNTRY AND KPR.LE_BOOK = KPDD.LE_BOOK AND KPR.DEFINITION_ID = KPDD.DEFINITION_ID " +
			"AND KPR.KPI_VERSION_ID  = KPDD.KPI_VERSION_ID  AND KPR.STAFF_ID = KPDD.STAFF_ID ) " +
			"AND KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";			
		}
		Object[] args= {vObject.getAllowSelfAppraisal(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getKpiProcessDefId(),vObject.getKpiVersionId(), vObject.getStaffId()};
		return 	getJdbcTemplate().update(query,args);
	}
	private ExceptionCode doUpdateSingalRecord(KPIProcessDefinitionVb vObject){
		List<KPIProcessDefinitionVb> collTemp = null;
		KPIProcessDefinitionVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		ExceptionCode exceptionCode = null;
		vObject.setMaker(intCurrentUserId);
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
		// Checking the Process Status is KPI Rejected and Allow Appraiser is Y then Modify the Appraiser Review Status to Pending
		// for the Selected KPI Ids else 
		if(vObject.getProcessStatus() == 2 && "Y".equalsIgnoreCase(vObject.getAllowAppraiseReview())){
			int kpiRejectCnt = getKpiProcessDefinitionDetailsDao().getCountOfKpiRejectd(vObject);
			int appraiseRejectCnt = getKpiProcessDefinitionDetailsDao().getCountOfAppraiseRejectd(vObject);
			int count = 0;
			int count1 = 0;
			for(KPIProcessDefinitionDetailsVb det1Vb : vObject.getKpiProcessDetails()){
				if(det1Vb.isChecked() && det1Vb.getKpiProcessDetailsStatus() != 9 && det1Vb.getAppraiseeReviewStatus() == 2){
					det1Vb.setAppraiseeReviewStatus(0);
					count++;
				}
			}
			for(KPIProcessRoutingVb det1Vb : vObject.getKpiProcessRoutings()){
				if(det1Vb.isChecked() && det1Vb.getRoutingStatus() != 9 && det1Vb.getAppriseeReviewStatus() == 2){
					det1Vb.setAppriseeReviewStatus(0);
					count1++;
				}
			}
			if(count==kpiRejectCnt && count1 == appraiseRejectCnt){
				vObject.setProcessStatus(0);
			}
		}else{
			vObject.setProcessStatus(0);
		}
		vObjectLocal = collTemp.get(0);
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		for(KPIProcessDefinitionDetailsVb lObject : vObject.getKpiProcessDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				ArrayList collTempDetails = (ArrayList)getKpiProcessDefinitionDetailsDao().selectApprovedRecord(lObject);
				if(collTempDetails != null){
					if(collTempDetails.size() > 0){
						lObject.setNewRecord(false);
					}
					
				}
				if(lObject.isNewRecord()){
					exceptionCode = getKpiProcessDefinitionDetailsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getKpiProcessDefinitionDetailsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Modify - Failed -", "-");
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
		List<StaffIdVb> subordinatesLis = getSubordinatesByStaffId(vObject);
		StringBuilder sb = new StringBuilder();
		for(int loopCount =0; loopCount< subordinatesLis.size(); loopCount++){
			if(loopCount != 0){
				sb.append(",");
			}
			sb.append("'").append(subordinatesLis.get(loopCount).getStaffId()).append("'");
		}
		String templateId = sb.toString();
		int seq = 0;
		for(KPIProcessRoutingVb routingVb : vObject.getKpiProcessRoutings()){
			seq++;
			if(routingVb.isChecked()){
				isChildSelected = true;
				routingVb.setVerificationRequired(vObject.isVerificationRequired());
				routingVb.setStaticDelete(vObject.isStaticDelete());
				if(routingVb.getParentSequence().equalsIgnoreCase("null"))
					routingVb.setParentSequence("");
				if(routingVb.isNewRecord()){
					routingVb.setAssessmentEndDate(vObject.getAppraisalEnd());
					routingVb.setCountry(vObject.getCountry());
					routingVb.setLeBook(vObject.getLeBook());
					routingVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
					routingVb.setKpiVersionId(vObject.getKpiVersionId());
					routingVb.setStaffId(vObject.getStaffId());
					routingVb.setRoutingSequence(""+seq);
					routingVb.setRouteType("S");
					routingVb.setAllowSelfAppraisal(vObject.getAllowSelfAppraisal());
					routingVb.setAssessmentStatsus(1);
					routingVb.setRoutingStatus(0);
					routingVb.setRoutingStatusNt(1);
					exceptionCode = getKpiProcessRoutingDao().doInsertApprRecordForNonTrans(routingVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					for(StaffIdVb staffVb:subordinatesLis){
						if(staffVb.getStaffId().equalsIgnoreCase(routingVb.getAppraiserStaffId())){
							routingVb.setAllowSelfAppraisal("N");
						}
					}
					exceptionCode = getKpiProcessRoutingDao().doUpdateApprRecordForNonTrans(routingVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
				if(routingVb.getRoutingStatus() != 9){
					if(routingVb.getRoutingDetailsAC()!= null && routingVb.getRoutingDetailsAC().size()>0){
						//Delete the Routing Details before inserting fresh records 
						KPIProcessRoutingDetailsVb detailsVb = createRoutingDetailVb(vObject, routingVb.getAppraiserStaffId(), null);
						getKpiProcessRoutingDetailsDao().deleteRoutingDetailsByAppraiser(detailsVb);
						
						for(KPIProcessRoutingDetailsVb routeDetVb: routingVb.getRoutingDetailsAC()){
							routeDetVb.setVerificationRequired(vObject.isVerificationRequired());
							routeDetVb.setStaticDelete(vObject.isStaticDelete());
							exceptionCode = getKpiProcessRoutingDetailsDao().doInsertApprRecordForNonTrans(routeDetVb);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Add - Failed - ");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Add - Failed - ", " ");
								}else{
									strErrorDesc +=" "+exceptionCode.getErrorMsg();
								}
								exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
								throw buildRuntimeCustomException(exceptionCode);
							}
							retVal = exceptionCode.getErrorCode();
						}
					}else{
						for(KPIProcessDefinitionDetailsVb detailsVb: vObject.getKpiProcessDetails()){
							if(detailsVb.getKpiProcessDetailsStatus() != 0) continue;
							KPIProcessRoutingDetailsVb routeDetailsVb = createRoutingDetailVb(vObject, routingVb.getAppraiserStaffId(), detailsVb.getKpiId());
							exceptionCode = getKpiProcessRoutingDetailsDao().doInsertApprRecordForNonTrans(routeDetailsVb);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Modify - Failed - ");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Modify - Failed - ", " ");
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
			}else if(routingVb.getRoutingStatus()!=9){
				for(KPIProcessDefinitionDetailsVb detailsVb : vObject.getKpiProcessDetails()){
					if(detailsVb.isNewRecord() && detailsVb.isChecked()){
						KPIProcessRoutingDetailsVb routeDetailsVb = createRoutingDetailVb(vObject,routingVb.getAppraiserStaffId(), detailsVb.getKpiId());
						retVal = getKpiProcessRoutingDetailsDao().doInsertionAppr(routeDetailsVb);
					}
				}
			}
		}
		//updateAllowSelfAppraisalFlagByStaffId(vObject, templateId);
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	private KPIProcessRoutingDetailsVb createRoutingDetailVb(KPIProcessDefinitionVb vObject,String  appraiserId, String kpiId){ 
		KPIProcessRoutingDetailsVb routeDetailsVb = new KPIProcessRoutingDetailsVb();
		routeDetailsVb.setCountry(vObject.getCountry());
		routeDetailsVb.setLeBook(vObject.getLeBook());
		routeDetailsVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
		routeDetailsVb.setKpiVersionId(vObject.getKpiVersionId());
		routeDetailsVb.setStaffId(vObject.getStaffId());
		routeDetailsVb.setAppraiserStaffId(appraiserId);
		routeDetailsVb.setKpiId(kpiId);
		routeDetailsVb.setVerificationRequired(false);
		routeDetailsVb.setStaticDelete(false);
		return routeDetailsVb;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(KPIProcessDefinitionDetailsVb lObject :vObject.getKpiProcessDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
				break;
			}
		}
		if(isChildSelected == false){
			for(KPIProcessRoutingVb lObject :vObject.getKpiProcessRoutings()){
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
	private ExceptionCode doAllApprParentRecord(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode = null;
		if("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
			vObject.setOucLevelFlag("N");
			vObject.setRoleCodeFlag("N");
			exceptionCode = doDeleteApprParentRecord(vObject);
		}else{
			List<KPIProcessDefinitionVb> kpiDefinitionsList = getKpiDefinitionsByRoleOrOucLevel(vObject);
			for(KPIProcessDefinitionVb vObj : kpiDefinitionsList){
				exceptionCode = doDeleteApprParentRecord(vObj);	
			}
		}
		return exceptionCode;
	}	
	private ExceptionCode doDeleteApprParentRecord(KPIProcessDefinitionVb vObject){
		List<KPIProcessDefinitionVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		KPIProcessDefinitionVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getKpiProcessDefStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setKpiProcessDefStatus(Constants.PASSIVATE);
			vObject.setKpiProcessDefStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		KPIProcessDefinitionDetailsVb dObj = new KPIProcessDefinitionDetailsVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setKpiProcessDefId(vObject.getKpiProcessDefId());
		dObj.setKpiVersionId(vObject.getKpiVersionId());
		dObj.setStaffId(vObject.getStaffId());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<KPIProcessDefinitionDetailsVb> processDefDetails = getKpiProcessDefinitionDetailsDao().getQueryResultsByParent(dObj);
		for(KPIProcessDefinitionDetailsVb lObject : processDefDetails){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getKpiProcessDefinitionDetailsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(lObject, vObject.getKpiProcessDetails());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	KPIProcessRoutingVb routeVb = new KPIProcessRoutingVb();
	   	routeVb.setCountry(vObject.getCountry());
	   	routeVb.setLeBook(vObject.getLeBook());
	   	routeVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
	   	routeVb.setKpiVersionId(vObject.getKpiVersionId());
	   	routeVb.setStaffId(vObject.getStaffId());
	   	routeVb.setVerificationRequired(vObject.isVerificationRequired());
	   	routeVb.setStaticDelete(vObject.isStaticDelete());
	   	List<KPIProcessRoutingVb> routingList = getKpiProcessRoutingDao().getQueryResultsByParent(routeVb);
	   	for(KPIProcessRoutingVb routingVb : routingList){
	   		routingVb.setVerificationRequired(vObject.isVerificationRequired());
	   		routingVb.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getKpiProcessRoutingDao().doDeleteApprRecordForNonTrans(routingVb);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofRouteChildDelete(routingVb, vObject.getKpiProcessRoutings());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	getKpiProcessRoutingDetailsDao().doDeleteApprByParrent(vObject);
		if(vObject.getProcessStatus() == 4){
	   		doDeleteApprProcessResults(vObject);
	   		doDeleteApprProcessResultsDet(vObject);
	   		doDeleteApprProcessAppraiserResults(vObject);
	   	}
		if(vObject.isStaticDelete()){
			vObjectLocal.setKpiProcessDefStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(KPIProcessDefinitionDetailsVb vObject,List<KPIProcessDefinitionDetailsVb> kpiDefDetailsList){
		if(kpiDefDetailsList == null || kpiDefDetailsList.isEmpty() || vObject == null)
			return;
		for(KPIProcessDefinitionDetailsVb lObject :kpiDefDetailsList){
			if(lObject.getKpiId().equalsIgnoreCase(vObject.getKpiId())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setKpiProcessDetailsStatus(vObject.getKpiProcessDetailsStatus());
			}
		}
	}
	private void updateofRouteChildDelete(KPIProcessRoutingVb vObject,List<KPIProcessRoutingVb> kpiRouteList){
		if(kpiRouteList == null || kpiRouteList.isEmpty() || vObject == null)
			return;
		for(KPIProcessRoutingVb lObject :kpiRouteList){
			if(lObject.getAppraiserStaffId().equalsIgnoreCase(vObject.getAppraiserStaffId())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setRoutingStatus(vObject.getRoutingStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(KPIProcessDefinitionVb vObject){
		ExceptionCode exceptionCode = null;	
		if(!"INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
			List<KPIProcessDefinitionVb> kpiDefinitionsList = getKpiDefinitionsByRoleOrOucLevel(vObject);
			for(KPIProcessDefinitionVb vObj : kpiDefinitionsList){
				for(KPIProcessDefinitionDetailsVb lObject : vObject.getKpiProcessDetails()){
					if(lObject.isChecked() && !lObject.isNewRecord()){
						lObject.setStaffId(vObj.getStaffId());
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getKpiProcessDefinitionDetailsDao().doDeleteApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Delete - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Delete - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						KPIProcessRoutingDetailsVb routeDetVb = createRoutingDetailVb(vObj, null, lObject.getKpiId());
						getKpiProcessRoutingDetailsDao().doDeleteApprByKpiId(routeDetVb);
					}
				}
			}
		}else{
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			vObject.setOucLevelFlag("N");
			vObject.setRoleCodeFlag("N");
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}			
			for(KPIProcessDefinitionDetailsVb lObject : vObject.getKpiProcessDetails()){
				if(lObject.isChecked() && !lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getKpiProcessDefinitionDetailsDao().doDeleteApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Delete - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Delete - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					KPIProcessRoutingDetailsVb routeDetVb = createRoutingDetailVb(vObject, null, lObject.getKpiId());
					getKpiProcessRoutingDetailsDao().doDeleteApprByKpiId(routeDetVb);
				}
			}
		   	for(KPIProcessRoutingVb routeVb : vObject.getKpiProcessRoutings()){
				if(routeVb.isChecked() && !routeVb.isNewRecord()){
					routeVb.setVerificationRequired(vObject.isVerificationRequired());
					routeVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getKpiProcessRoutingDao().doDeleteApprRecordForNonTrans(routeVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Delete - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Delete - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					
					KPIProcessRoutingDetailsVb routeDetVb = createRoutingDetailVb(vObject, routeVb.getAppraiserStaffId(), null);
					getKpiProcessRoutingDetailsDao().doDeleteApprByAppraiserId(routeDetVb);
				}
			}
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	
	public KPIProcessDefinitionDetailsDao getKpiProcessDefinitionDetailsDao() {
		return kpiProcessDefinitionDetailsDao;
	}

	public void setKpiProcessDefinitionDetailsDao(
			KPIProcessDefinitionDetailsDao kpiProcessDefinitionDetailsDao) {
		this.kpiProcessDefinitionDetailsDao = kpiProcessDefinitionDetailsDao;
	}
	public KPIProcessRoutingDao getKpiProcessRoutingDao() {
		return kpiProcessRoutingDao;
	}
	public void setKpiProcessRoutingDao(KPIProcessRoutingDao kpiProcessRoutingDao) {
		this.kpiProcessRoutingDao = kpiProcessRoutingDao;
	}
	public KPIProcessRoutingDetailsDao getKpiProcessRoutingDetailsDao() {
		return kpiProcessRoutingDetailsDao;
	}
	public void setKpiProcessRoutingDetailsDao(
			KPIProcessRoutingDetailsDao kpiProcessRoutingDetailsDao) {
		this.kpiProcessRoutingDetailsDao = kpiProcessRoutingDetailsDao;
	}	
	public List<SelfAppraisalReviewVb> getKpiVersionDescription(String versionId, VisionUsersVb visionUsersVb)
	{
		List<SelfAppraisalReviewVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strBufApprove = new String("SELECT KPI_VERSION_ID,DESCRIPTION,Format(START_DATE,'dd-MM-yyyy') START_DATE,Format(END_DATE,'dd-MM-yyyy') END_DATE "+
										"FROM KPI_VERSIONS WHERE KPI_VERSION_ID=? AND COUNTRY = ? AND LE_BOOK = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = versionId;
		objParams[1] = visionUsersVb.getStfcountry();
		objParams[2] = visionUsersVb.getStfleBook();
		
		try
		{
			collTemp = getJdbcTemplate().query(strBufApprove, objParams, getRecommendationViewMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove.toString()));
			return null;
		}
	}
	public KPIEmailScheduleDao getKpiEmailScheduleDao() {
		return kpiEmailScheduleDao;
	}
	public void setKpiEmailScheduleDao(KPIEmailScheduleDao kpiEmailScheduleDao) {
		this.kpiEmailScheduleDao = kpiEmailScheduleDao;
	}
	@Transactional
	public ExceptionCode doApproveRecord(KPIProcessDefinitionVb vObject){
		strCurrentOperation = "Approve";
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("INDIVIDUAL".equalsIgnoreCase(vObject.getAssignmentType())){
			vObject.setOucLevelFlag("N");
			vObject.setRoleCodeFlag("N");
			if("Y".equalsIgnoreCase(vObject.getAllowAppraiseReview())){
				vObject.setProcessStatus(1);
			}else{
				vObject.setProcessStatus(3);
			}
			exceptionCode = doApproveSingalRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Approve - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Approve - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if("Y".equalsIgnoreCase(vObject.getAllowAppraiseReview())){
				// Insert Staff Data into KPI_EMAIL_SCHEDULE table
				scheduleEmail(vObject, vObject.getStaffId());
			}else{
				for(KPIProcessRoutingVb routingVb: vObject.getKpiProcessRoutings()){
					// Insert Staff Data into KPI_EMAIL_SCHEDULE table
					scheduleEmail(vObject, routingVb.getAppraiserStaffId());	
				}
			}
		}else{
			List<KPIProcessDefinitionVb> kpiDefinitionsList = getKpiDefinitionsByRoleOrOucLevel(vObject);
			for(KPIProcessDefinitionVb vObj : kpiDefinitionsList){
				if("Y".equalsIgnoreCase(vObject.getAllowAppraiseReview())){
					vObj.setProcessStatus(1);
					vObject.setProcessStatus(1);
					vObj.setAllowAppraiseReview("Y");
				}else{
					vObj.setProcessStatus(3);
					vObject.setProcessStatus(3);
					vObj.setAllowAppraiseReview("N");
				}
				exceptionCode = doApproveSingalRecord(vObj);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Process - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Process - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if("Y".equalsIgnoreCase(vObject.getAllowAppraiseReview())){
					// Insert Staff Data into KPI_EMAIL_SCHEDULE table
					scheduleEmail(vObject, vObj.getStaffId());
				}else{
					List<KPIProcessRoutingVb> routersList = getDistinctOfRouters(vObject);
					for(KPIProcessRoutingVb routerVb: routersList){
						// Insert Staff Data into KPI_EMAIL_SCHEDULE table
						scheduleEmail(vObject, routerVb.getAppraiserStaffId());	
					}
				}				
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private int scheduleEmail(KPIProcessDefinitionVb vObject, String staffId){
		KPIEmailScheduleVb emailSchVb = new KPIEmailScheduleVb();
		emailSchVb.setCountry(vObject.getCountry());
		emailSchVb.setLeBook(vObject.getLeBook());
		emailSchVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
		emailSchVb.setKpiVersionId(vObject.getKpiVersionId());
		emailSchVb.setStaffId(staffId);
		emailSchVb.setProcessStatus(vObject.getProcessStatus());
		if(vObject.getProcessStatus() == 1){
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);			
			emailSchVb.setScheduleDate(systemDate);
		}else{
			emailSchVb.setScheduleDate(vObject.getAppraisalStart());
		}
		// delete the record from the KPI_EMAIL_SCHEDULE TABLE
		getKpiEmailScheduleDao().deleteRecord(emailSchVb);
		// insert the record to the KPI_EMAIL_SCHEDULE TABLE
		List<KPIEmailScheduleVb> list = getKpiEmailScheduleDao().getEmailQueryResults(emailSchVb);
		if(list !=null && list.size()==0){
			retVal =  getKpiEmailScheduleDao().insertionRecord(emailSchVb);
		}
		return 1; 
	}
	public ExceptionCode doApproveSingalRecord(KPIProcessDefinitionVb vObject){
		List<KPIProcessDefinitionVb> collTemp = null;
		KPIProcessDefinitionVb vObjectLocal = null;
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
		vObjectLocal = collTemp.get(0);
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(intCurrentUserId);
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
}
