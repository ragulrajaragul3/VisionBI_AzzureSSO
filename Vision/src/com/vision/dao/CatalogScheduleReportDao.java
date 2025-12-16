package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.StringEscapeUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ScheduleReportVb;

public class CatalogScheduleReportDao extends AbstractDao<ScheduleReportVb> {
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode updateReportScheduRecord(ScheduleReportVb vObject, boolean rsBurst) {
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Modify";
		try
		{
			retVal = doUpdateReportSchedule(vObject, rsBurst);
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode updateReportScheduStatus(ScheduleReportVb vObject, String scheduleStatus) {
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Modify";
		try
		{
			retVal = doUpdateReportScheduleStatusAlone(vObject, scheduleStatus);
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	public int doUpdateSchedulefortAdhocAppr(ScheduleReportVb vObject){
		String query = "UPDATE CATALOG_SCHEDULE  SET SCHEDULE_STATUS ='D'  Where REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
		return getJdbcTemplate().update(query,args);
	 }	
	
	public int InsetAuditTrialData(ScheduleReportVb scheduleReportVb, boolean defaultErrorCnt){
		scheduleReportVb.setRefrenceId(CommonUtils.getReferenceNo());
		scheduleReportVb.setReportType("C");
		scheduleReportVb.setRunType("S");
		if(!ValidationUtil.isValid(scheduleReportVb.getScallingFactor()))
			scheduleReportVb.setScallingFactor("1");
		
		int intValue = insetAuditTrailReportData(scheduleReportVb);
		
		if(defaultErrorCnt)
			doUpdateErrorCountToDefault(scheduleReportVb);
		
		return intValue;
	}
	public int doUpdateErrorCountToDefault(ScheduleReportVb vObject){
		String query = "Update CATALOG_SCHEDULE set ERROR_COUNT = 0 Where REPORT_ID = ? AND USER_ID = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}	
	public int insetAuditTrailReportData(ScheduleReportVb vObject){
		String query = "Insert Into AUDIT_TRAIL_REPORTS (REFERENCE_NO, REPORT_ID, MAKER, RUN_DATE, REPORT_TYPE, RUN_TYPE, FORMAT_TYPE, SCHEDULE_TYPE,"+
				" EMAIL_TO, EMAIL_CC, SCALLING_FACTOR, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6,"+
				"PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC, PROMPT_VALUE_3_DESC, PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC, PROMPT_VALUE_6_DESC, CATALOG_QUERY)"+
				" Values (?, ?, ?, GetDate(), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) "; 
		Object args[] = {vObject.getRefrenceId(), vObject.getReportId(), vObject.getUserId() , vObject.getReportType(), vObject.getRunType(),
				vObject.getFormatType() , vObject.getScheduleType(), vObject.getEmailTo(), vObject.getEmailCc(), vObject.getScallingFactor(), vObject.getPromptValue1(), 
				vObject.getPromptValue2(),  vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(), 
				vObject.getPromptValue1Desc(), vObject.getPromptValue2Desc(), vObject.getPromptValue3Desc(), vObject.getPromptValue4Desc(), vObject.getPromptValue5Desc(), 
				vObject.getPromptValue6Desc(),  vObject.getCatalogQuery()};
		return getJdbcTemplate().update(query,args);
	}
	public int doUpdateErrorCount(ScheduleReportVb vObject){
		String query = "Update CATALOG_SCHEDULE set ERROR_COUNT = (select Max(case when ERROR_COUNT is null then 0 else ERROR_COUNT end)+1 from CATALOG_SCHEDULE Where REPORT_ID = ? AND USER_ID = ?) Where REPORT_ID = ? AND USER_ID = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getReportId(), vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	public int getErrorCount(ScheduleReportVb vObject){
		String query = "select ERROR_COUNT from CATALOG_SCHEDULE Where REPORT_ID = ? AND USER_ID = ? and RS_SCHEDULE_SEQ = ? ";
		Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
		return getJdbcTemplate().queryForInt(query,args);
	}
	public int getReportSuiteErrorCount(){
		int count = 0;
		String strQuery = new String("SELECT VALUE FROM VISION_VARIABLES WHERE VARIABLE = 'RS_ERROR_COUNT'");
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	
	public List<ScheduleReportVb> getQueryResultsForAudit(ScheduleReportVb dObj, int intStatus){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = "SELECT RS.REPORT_ID, RS.USER_ID, RS.RS_SCHEDULE_SEQ, RS.SCHEDULE_TYPE, T2.REPORT_DESCRIPTION,  T2.REPORT_QUERY  CATALOG_QUERY, "+
				" Format (RS.SCHEDULE_START_DATE, 'DD-MM-RRRR HH24:MI:SS PM') SCHEDULE_START_DATE,  "+
				" Format (RS.SCHEDULE_END_DATE, 'DD-MM-RRRR HH24:MI:SS PM') SCHEDULE_END_DATE, RS.FORMAT_TYPE,  "+
				" RS.EMAIL_TO EMAIL_TO,  "+
				" RS.EMAIL_STATUS , RS.EMAIL_CC, RS.SCHEDULE_STATUS, "+
				" RS.PROMPT_VALUE_1 PROMPT_VALUE_1, RS.PROMPT_VALUE_2 PROMPT_VALUE_2,  "+
				" RS.PROMPT_VALUE_3 PROMPT_VALUE_3, RS.PROMPT_VALUE_4 PROMPT_VALUE_4,  "+
				" RS.PROMPT_VALUE_5 PROMPT_VALUE_5, RS.PROMPT_VALUE_6 PROMPT_VALUE_6,  "+
				" RS.EMAIL_STATUS, RS.RS_SCHEDULE_STATUS_NT, RS.RS_SCHEDULE_STATUS, RS.MAKER, RS.VERIFIER, RS.NUMERICERNAL_STATUS,  "+
				" Format (RS.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,  "+
				" Format (RS.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,  "+
				" RS.RECORD_INDICATOR_NT, RS.RECORD_INDICATOR, RS.SCALLING_FACTOR,  "+
				" RS.PROMPT_VALUE_1_DESC,  "+
				" RS.PROMPT_VALUE_2_DESC,  "+
				" RS.PROMPT_VALUE_3_DESC,  "+
				" RS.PROMPT_VALUE_4_DESC,  "+
				" RS.PROMPT_VALUE_5_DESC,  "+
				" RS.PROMPT_VALUE_6_DESC  "+
				  " FROM CATALOG_SCHEDULE RS,  VC_REPORT_DEFS t2 "+
				  " Where RS.REPORT_ID = ? AND RS.USER_ID = ? AND RS.RS_SCHEDULE_SEQ = ? ";
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportId());//[REPORT_ID]
		objParams[1] = dObj.getUserId();
		objParams[2] = dObj.getScheduleSequenceNo();
		
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}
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
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
				if(rs.getString("RS_SCHEDULE_SEQ") != null)
					scheduleReportVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
				else
					scheduleReportVb.setScheduleSequenceNo("0");
				
				scheduleReportVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				
				scheduleReportVb.setCatalogQuery(rs.getString("CATALOG_QUERY"));
                scheduleReportVb.setReportId(rs.getString("REPORT_ID"));
                scheduleReportVb.setUserId(rs.getLong("USER_ID"));
                scheduleReportVb.setScheduleType(rs.getString("SCHEDULE_TYPE"));
              if(rs.getString("SCHEDULE_START_DATE")!=null)
                	scheduleReportVb.setScheduleStartDate(rs.getString("SCHEDULE_START_DATE"));
                else
                	scheduleReportVb.setScheduleStartDate("");
                if(rs.getString("SCHEDULE_END_DATE")!=null)
                	scheduleReportVb.setScheduleEndDate(rs.getString("SCHEDULE_END_DATE"));
                else
                	scheduleReportVb.setScheduleEndDate("");
                scheduleReportVb.setFormatType(rs.getString("FORMAT_TYPE"));
                scheduleReportVb.setEmailTo(rs.getString("EMAIL_TO"));
                scheduleReportVb.setEmailCc(rs.getString("EMAIL_CC"));
                scheduleReportVb.setScheduleStatus(rs.getString("SCHEDULE_STATUS"));
                scheduleReportVb.setPromptValue1(rs.getString("PROMPT_VALUE_1"));
                scheduleReportVb.setPromptValue2(rs.getString("PROMPT_VALUE_2"));
                scheduleReportVb.setPromptValue3(rs.getString("PROMPT_VALUE_3"));
                scheduleReportVb.setPromptValue4(rs.getString("PROMPT_VALUE_4"));
                scheduleReportVb.setPromptValue5(rs.getString("PROMPT_VALUE_5"));
                scheduleReportVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
                scheduleReportVb.setRsScheduleStatusNt(rs.getInt("RS_SCHEDULE_STATUS_NT"));
                scheduleReportVb.setRsScheduleStatus(rs.getInt("RS_SCHEDULE_STATUS"));
                scheduleReportVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
                scheduleReportVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
                scheduleReportVb.setMaker(rs.getLong("MAKER"));
                scheduleReportVb.setVerifier(rs.getLong("VERIFIER"));
                scheduleReportVb.setInternalStatus(rs.getInt("NUMERICERNAL_STATUS"));
                scheduleReportVb.setDateCreation(rs.getString("DATE_CREATION"));
                scheduleReportVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
                scheduleReportVb.setPromptValue1Desc(rs.getString("PROMPT_VALUE_1_DESC"));
                scheduleReportVb.setPromptValue2Desc(rs.getString("PROMPT_VALUE_2_DESC"));
                scheduleReportVb.setPromptValue3Desc(rs.getString("PROMPT_VALUE_3_DESC"));
                scheduleReportVb.setPromptValue4Desc(rs.getString("PROMPT_VALUE_4_DESC"));
                scheduleReportVb.setPromptValue5Desc(rs.getString("PROMPT_VALUE_5_DESC"));
                if(rs.getString("SCALLING_FACTOR")!=null)
                	scheduleReportVb.setScallingFactor(rs.getString("SCALLING_FACTOR"));
                else
                	scheduleReportVb.setScallingFactor("1");

				return scheduleReportVb;
			}
		};
		return mapper;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "RSSchedule";
		serviceDesc = "Catalog Schedule";
		tableName = "CATALOG_SCHEDULE";
		childTableName = "CATALOG_SCHEDULE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public int doUpdateReportSchedule(ScheduleReportVb vObject, boolean rsBurst) {
		String query = "";
		if(rsBurst == true){
			if("D".equalsIgnoreCase(vObject.getScheduleType()))
				query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E',  next_schedule_date = next_schedule_date + 1 "
						+ "where (select Schedule_Type from CATALOG_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) ='D' "
						+ "AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";
			else if("W".equalsIgnoreCase(vObject.getScheduleType()))
				query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E',  next_schedule_date = next_schedule_date + 7 "
						+ "where (select Schedule_Type from CATALOG_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) ='W' "
						+ "AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";
			else if("H".equalsIgnoreCase(vObject.getScheduleType()))
			query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E',  next_schedule_date = next_schedule_date + 1/24 "
					+ "where (select Schedule_Type from CATALOG_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) ='H' "
					+ "AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";			
			else  if("M".equalsIgnoreCase(vObject.getScheduleType()))
				query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E', next_schedule_date = next_schedule_date + " +
						"DAY(EOMONTH(next_schedule_date)) where (select Schedule_Type from CATALOG_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) = 'M'  AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";
			
			Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getBurstId(), vObject.getBurstSequenceNo(), 
					vObject.getReportId(), vObject.getUserId(), vObject.getBurstId(), vObject.getBurstSequenceNo()};
			return getJdbcTemplate().update(query,args);
		}else{
			if("E".equalsIgnoreCase(vObject.getEmailStatus())){
					query = "UPDATE CATALOG_SCHEDULE SET EMAIL_STATUS = ? WHERE REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";	
					Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
					return getJdbcTemplate().update(query,args);
			}else{
				if("D".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E', next_schedule_date = dateadd(day,1,next_schedule_date), EMAIL_STATUS = ?  where Schedule_Type ='D' AND REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";
				else if("W".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E', next_schedule_date = dateadd(day,7,next_schedule_date), EMAIL_STATUS = ?   where Schedule_Type ='W' AND REPORT_ID = ? AND  USER_ID = ?  AND RS_SCHEDULE_SEQ = ?";
				else if("H".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E', next_schedule_date = dateadd(HOUR,1,next_schedule_date), EMAIL_STATUS = ?  where Schedule_Type ='H' AND REPORT_ID = ? AND  USER_ID = ?  AND RS_SCHEDULE_SEQ = ?";
				else if("M".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E', next_schedule_date = next_schedule_date + " +
							"DAY(EOMONTH(next_schedule_date)), EMAIL_STATUS = ? where Schedule_Type ='M'  AND REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
				else if("A".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update CATALOG_SCHEDULE set SCHEDULE_STATUS = 'E', EMAIL_STATUS = ?  where Schedule_Type ='A' AND REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";
					
					Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
					return getJdbcTemplate().update(query,args);
			 }
		  }
	   }
	public int doUpdateReportScheduleStatusAlone(ScheduleReportVb vObject, String scheduleStatus) {
			String query = "";
			query = "Update CATALOG_SCHEDULE set  SCHEDULE_STATUS = ?  where REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";
			Object[] args = {scheduleStatus, vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
			return getJdbcTemplate().update(query,args);
		 }
	
	public List<ScheduleReportVb> getCatalogScheduleListQueryResults(ScheduleReportVb dObj, int intStatus){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		
		String strQueryAppr = new String("SELECT distinct t1.REPORT_ID,t1.USER_ID,T2.CATALOG_ID, T2.REPORT_DESCRIPTION, SCHEDULE_METHOD, SCHEDULE_TYPE, T2.REPORT_QUERY  CATALOG_QUERY , "+
       " Format (T1.SCHEDULE_START_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_START_DATE, Format (T1.SCHEDULE_END_DATE, 'dd-MM-yyyy HH:mm:ss') "+
       " SCHEDULE_END_DATE,t1.RS_SCHEDULE_SEQ, t1.FORMAT_TYPE, t1.EMAIL_TO, t1.EMAIL_CC, t1.SCHEDULE_STATUS, t1.PROMPT_VALUE_1, t1.PROMPT_VALUE_2, "+
       " t1.PROMPT_VALUE_3, t1.PROMPT_VALUE_4, t1.PROMPT_VALUE_5, t1.PROMPT_VALUE_6, t1.EMAIL_STATUS, t1.RS_SCHEDULE_STATUS_NT, t1.RS_SCHEDULE_STATUS, "+
       " t1.MAKER, t1.VERIFIER, t1.NUMERICERNAL_STATUS, t1.DATE_LAST_MODIFIED, t1.DATE_CREATION, t1.RECORD_INDICATOR_NT, t1.RECORD_INDICATOR, t1.SCALLING_FACTOR, "+
       " t1.PROMPT_VALUE_1_DESC, t1.PROMPT_VALUE_2_DESC, t1.PROMPT_VALUE_3_DESC, t1.PROMPT_VALUE_4_DESC, t1.PROMPT_VALUE_5_DESC, t1.PROMPT_VALUE_6_DESC, "+
       " t1.BLANK_REPORT_FLAG FROM CATALOG_SCHEDULE t1 , VC_REPORT_DEFS T2 "+
       " where T1.REPORT_ID = ? "
       + "AND T1.USER_ID = ? AND T1.RS_SCHEDULE_SEQ = ? "
       + " AND T1.REPORT_ID = T2.REPORT_ID AND T2.USER_ID=  ? AND T2.CATALOG_ID = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		try{
			objParams[0] = new String(dObj.getReportId());//[REPORT_ID]
			objParams[1] = SessionContextHolder.getContext().getVisionId();//[VISION_ID]
			objParams[2] = new String(dObj.getScheduleSequenceNo());//[Sequence Number]
			objParams[3] = SessionContextHolder.getContext().getVisionId();
			objParams[4] = dObj.getCatalogId();
			
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperForCatalogSchedule());
			}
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
	public RowMapper getMapperForCatalogSchedule(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb vcReportGenerationVb = new ScheduleReportVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
				vcReportGenerationVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				vcReportGenerationVb.setScheduleType(rs.getString("SCHEDULE_TYPE"));
				vcReportGenerationVb.setScheduleMethod(rs.getString("SCHEDULE_METHOD"));
				vcReportGenerationVb.setScheduleStartDate(rs.getString("SCHEDULE_START_DATE"));
				vcReportGenerationVb.setScheduleEndDate(rs.getString("SCHEDULE_END_DATE"));
				vcReportGenerationVb.setFormatType(rs.getString("FORMAT_TYPE"));
				vcReportGenerationVb.setCatalogId(rs.getString("CATALOG_ID"));
				vcReportGenerationVb.setEmailTo(rs.getString("EMAIL_TO"));
				vcReportGenerationVb.setEmailCc(rs.getString("EMAIL_CC"));
				vcReportGenerationVb.setCatalogQuery(rs.getString("CATALOG_QUERY"));
				vcReportGenerationVb.setScheduleStatus(rs.getString("SCHEDULE_STATUS"));
				vcReportGenerationVb.setPromptValue1(rs.getString("PROMPT_VALUE_1"));
				vcReportGenerationVb.setPromptValue2(rs.getString("PROMPT_VALUE_2"));
				vcReportGenerationVb.setPromptValue3(rs.getString("PROMPT_VALUE_3"));
				vcReportGenerationVb.setPromptValue4(rs.getString("PROMPT_VALUE_4"));
				vcReportGenerationVb.setPromptValue5(rs.getString("PROMPT_VALUE_5"));
				vcReportGenerationVb.setPromptValue6(rs.getString("PROMPT_VALUE_6"));
				vcReportGenerationVb.setPromptValue1Desc(rs.getString("PROMPT_VALUE_1_DESC"));
				vcReportGenerationVb.setPromptValue2Desc(rs.getString("PROMPT_VALUE_2_DESC"));
				vcReportGenerationVb.setPromptValue3Desc(rs.getString("PROMPT_VALUE_3_DESC"));
				vcReportGenerationVb.setPromptValue4Desc(rs.getString("PROMPT_VALUE_4_DESC"));
				vcReportGenerationVb.setPromptValue5Desc(rs.getString("PROMPT_VALUE_5_DESC"));
				vcReportGenerationVb.setPromptValue6Desc(rs.getString("PROMPT_VALUE_6_DESC"));
				vcReportGenerationVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
				vcReportGenerationVb.setRsScheduleStatusNt(rs.getInt("RS_SCHEDULE_STATUS_NT"));
				vcReportGenerationVb.setRsScheduleStatus(rs.getInt("RS_SCHEDULE_STATUS"));
				vcReportGenerationVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcReportGenerationVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcReportGenerationVb.setMaker(rs.getLong("MAKER"));
				vcReportGenerationVb.setVerifier(rs.getLong("VERIFIER"));
				vcReportGenerationVb.setInternalStatus(rs.getInt("NUMERICERNAL_STATUS"));
				vcReportGenerationVb.setDateCreation(rs.getString("DATE_CREATION"));
				vcReportGenerationVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return vcReportGenerationVb;
			}
		};
		return mapper;
	}
	@SuppressWarnings("unchecked")
	public List<ScheduleReportVb> getCatLogScheduleList(ScheduleReportVb dObj){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select RS_SCHEDULE_SEQ, concat(RS_SCHEDULE_SEQ,'- ',T2.REPORT_DESCRIPTION) REPORT_DESCRIPTION "
				+ "FROM CATALOG_SCHEDULE t1 , VC_REPORT_DEFS t2  "+ 
			 "Where T1.REPORT_ID = ? AND T1.USER_ID = ? AND T1.RS_SCHEDULE_STATUS= 0 "
			 + " AND T1.REPORT_ID = T2.REPORT_ID AND T2.USER_ID=  ? AND T2.CATALOG_ID = ? " );
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportId());//[REPORT_ID]
		objParams[1] = SessionContextHolder.getContext().getVisionId();//[VISION_ID]
		objParams[2] = SessionContextHolder.getContext().getVisionId();
		objParams[3] = dObj.getCatalogId();

		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getCatalogSequenceMapper());
			
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	private RowMapper getCatalogSequenceMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
				scheduleReportVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
				scheduleReportVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				return scheduleReportVb;
			}
		};
		return mapper;
	}
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertCatalogApprRecord(ScheduleReportVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.ADD;
		strErrorDesc  = "";
		strCurrentOperation = Constants.ADD;
		setServiceDefaults();
		try {
			return doInsertCatlogApprRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public int doInsertionCatalogAppr(ScheduleReportVb vObject){
		int count = StringUtils.countMatches(vObject.getBurstId(),"-");
		String[] arrBurstId = new String[count+1];
		String burstId = "";
		if(ValidationUtil.isValid(vObject.getBurstId())){
			arrBurstId = vObject.getBurstId().split("-");
			burstId = arrBurstId[0]; 
		}else{
			burstId = vObject.getBurstId();
		}
		if(ValidationUtil.isValid(vObject.getBurstFlag()) && "N".equalsIgnoreCase(vObject.getBurstFlag())){
			burstId = "";
		}
		int maxSeq = getMaxCatlogSequence(vObject);
		vObject.setScheduleSequenceNo(String.valueOf(maxSeq));
		vObject.setRsScheduleStatus(0);
		
		String query = "Insert Into CATALOG_SCHEDULE (REPORT_ID, USER_ID,RS_SCHEDULE_SEQ,SCHEDULE_TYPE, SCHEDULE_START_DATE, SCHEDULE_END_DATE, "+ 
			"FORMAT_TYPE, EMAIL_TO, EMAIL_CC, SCHEDULE_STATUS, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, "+  
			"PROMPT_VALUE_5, PROMPT_VALUE_6, EMAIL_STATUS, RS_SCHEDULE_STATUS_NT, RS_SCHEDULE_STATUS, MAKER, VERIFIER, "+   
			"NUMERICERNAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, DATE_LAST_MODIFIED, DATE_CREATION , "+ 
			"SCALLING_FACTOR,PROMPT_VALUE_1_DESC,PROMPT_VALUE_2_DESC,PROMPT_VALUE_3_DESC,PROMPT_VALUE_4_DESC,PROMPT_VALUE_5_DESC, "
			+ "PROMPT_VALUE_6_DESC, NEXT_SCHEDULE_DATE, ERROR_COUNT, SCHEDULE_METHOD) "+
			"Values (?, ?, ?,  ?, Convert(datetime, ?, 103),Convert(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
			"GetDate(), GetDate(), ?, ?, ?, ?, ?, ?, ?,Convert(datetime, ?, 103), ?, ?)";
		Object[] args = {vObject.getReportId(),vObject.getMaker(),vObject.getScheduleSequenceNo(),vObject.getScheduleType(), vObject.getScheduleStartDate(),
			vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(),vObject.getScheduleStatus(), vObject.getPromptValue1(), 
			vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(),
			vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getScallingFactor(),
			vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),vObject.getPromptValue4Desc(),vObject.getPromptValue5Desc(),
			vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(),vObject.getErrorCount(), vObject.getScheduleMethod()};
		return getJdbcTemplate().update(query,args);
	}
	public int getMaxCatlogSequence(ScheduleReportVb vObject) {
		final int intKeyFieldsCount = 2;
		int count = 1;
		String strQuery = new String("SELECT isNull(MAX(RS_SCHEDULE_SEQ), 0)+1 CATALOG_SCHEDULE  FROM CATALOG_SCHEDULE WHERE REPORT_ID = ? AND USER_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getReportId();
		objParams[1] =SessionContextHolder.getContext().getVisionId();;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 1;
		}
	}
	
	protected ExceptionCode doInsertCatlogApprRecordForNonTrans(ScheduleReportVb vObject) throws RuntimeCustomException {
		List<ScheduleReportVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Add";
		strApproveOperation ="Add";		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = getCatalogScheduleListQueryResults(vObject, 0);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<ScheduleReportVb>)collTemp).get(0));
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
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		
//		if (ValidationUtil.isValid(vObject.getFormatType())) {
//			vObject.setFormatType(vObject.getFormatType().replaceAll(",", ""));
//		}
		retVal = doInsertionCatalogAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	protected int doUpdateCatlogAppr(ScheduleReportVb vObject){
		int count = StringUtils.countMatches(vObject.getBurstId(),"-");
		String[] arrBurstId = new String[count+1];
		String burstId = "";
		if(ValidationUtil.isValid(vObject.getBurstId())){
			arrBurstId = vObject.getBurstId().split("-");
			burstId = arrBurstId[0]; 
		}else{
			burstId = vObject.getBurstId();
		}
		vObject.setRsScheduleStatus(0);
		String query = "Update CATALOG_SCHEDULE Set SCHEDULE_TYPE  =  ?, SCHEDULE_START_DATE = Convert(datetime, ?, 103)," + 
			" SCHEDULE_END_DATE = Convert(datetime, ?, 103), FORMAT_TYPE = ?, EMAIL_TO  = ?, EMAIL_CC  = ?, SCHEDULE_STATUS = ?, "+
			" PROMPT_VALUE_1  = ?,  PROMPT_VALUE_2 = ?, PROMPT_VALUE_3 = ?, PROMPT_VALUE_4  = ?, "+
			" PROMPT_VALUE_5 = ? , PROMPT_VALUE_6 = ? , EMAIL_STATUS = ?,  RS_SCHEDULE_STATUS_NT = ?,  RS_SCHEDULE_STATUS = ?, "+
			" MAKER = ?, VERIFIER = ?,  NUMERICERNAL_STATUS = ?,  RECORD_INDICATOR_NT = ?, "+
			" RECORD_INDICATOR = ?, DATE_LAST_MODIFIED  = GetDate(), SCALLING_FACTOR = ?, " +
			" PROMPT_VALUE_1_DESC = ?, PROMPT_VALUE_2_DESC = ?, PROMPT_VALUE_3_DESC = ?, PROMPT_VALUE_4_DESC = ?, " +
			" PROMPT_VALUE_5_DESC = ?, PROMPT_VALUE_6_DESC = ?, NEXT_SCHEDULE_DATE = Convert(datetime, ?, 103), ERROR_COUNT = ?, SCHEDULE_METHOD= ? "+
			" Where REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
		Object[] args = {vObject.getScheduleType(), vObject.getScheduleStartDate(),
				vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(), vObject.getScheduleStatus(), vObject.getPromptValue1(), 
				vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(), 
				vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getScallingFactor(), 
				vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),
				vObject.getPromptValue4Desc(),vObject.getPromptValue5Desc(), vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(), vObject.getErrorCount(), vObject.getScheduleMethod(), 
				vObject.getReportId(),vObject.getUserId(),vObject.getScheduleSequenceNo()};
		return getJdbcTemplate().update(query,args);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doUodateCatalogApprRecord(ScheduleReportVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.ADD;
		strErrorDesc  = "";
		strCurrentOperation = Constants.ADD;
		setServiceDefaults();
		try {
			return doUpdateCatlogApprRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected ExceptionCode doUpdateCatlogApprRecordForNonTrans(ScheduleReportVb vObject) throws RuntimeCustomException  {
		List<ScheduleReportVb> collTemp = null;
		ScheduleReportVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = getCatalogScheduleListQueryResults(vObject, 0);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<ScheduleReportVb>)collTemp).get(0);
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doUpdateCatlogAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public List<ScheduleReportVb> getCatalogScheduleReports(){
			String query = "SELECT RS.REPORT_ID, RS.USER_ID, RS.RS_SCHEDULE_SEQ, RS.SCHEDULE_TYPE, RS.SCHEDULE_METHOD, T2.CATALOG_ID, T2.REPORT_DESCRIPTION,  T2.REPORT_QUERY  CATALOG_QUERY, "+
				" Format (RS.SCHEDULE_START_DATE, 'DD-MM-RRRR HH24:MI:SS PM') SCHEDULE_START_DATE,  "+
				" Format (RS.SCHEDULE_END_DATE, 'DD-MM-RRRR HH24:MI:SS PM') SCHEDULE_END_DATE, RS.FORMAT_TYPE,  "+
				" RS.EMAIL_TO EMAIL_TO,  "+
				" RS.EMAIL_STATUS , RS.EMAIL_CC, RS.SCHEDULE_STATUS, "+
				" RS.PROMPT_VALUE_1 PROMPT_VALUE_1, RS.PROMPT_VALUE_2 PROMPT_VALUE_2,  "+
				" RS.PROMPT_VALUE_3 PROMPT_VALUE_3, RS.PROMPT_VALUE_4 PROMPT_VALUE_4,  "+
				" RS.PROMPT_VALUE_5 PROMPT_VALUE_5, RS.PROMPT_VALUE_6 PROMPT_VALUE_6,  "+
				" RS.EMAIL_STATUS, RS.RS_SCHEDULE_STATUS_NT, RS.RS_SCHEDULE_STATUS, RS.MAKER, RS.VERIFIER, RS.NUMERICERNAL_STATUS,  "+
				" Format (RS.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,  "+
				" Format (RS.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,  "+
				" RS.RECORD_INDICATOR_NT, RS.RECORD_INDICATOR, RS.SCALLING_FACTOR,  "+
				" RS.PROMPT_VALUE_1_DESC,  "+
				" RS.PROMPT_VALUE_2_DESC,  "+
				" RS.PROMPT_VALUE_3_DESC,  "+
				" RS.PROMPT_VALUE_4_DESC,  "+
				" RS.PROMPT_VALUE_5_DESC,  "+
				" RS.PROMPT_VALUE_6_DESC  "+
					  " FROM CATALOG_SCHEDULE RS,  VC_REPORT_DEFS t2 "+
					  " WHERE RS.SCHEDULE_STATUS = 'E' "+
					  " AND (RS.SCHEDULE_END_DATE >= GetDate() or RS.SCHEDULE_END_DATE is null) "+
					  " and RS.NEXT_SCHEDULE_DATE <= GetDate() "
					  + " AND RS.REPORT_ID = T2.REPORT_ID "+
					  " ORDER BY RS.NEXT_SCHEDULE_DATE,REPORT_ID,RS_SCHEDULE_SEQ ";
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
					if(rs.getString("RS_SCHEDULE_SEQ") != null)
						scheduleReportVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
					else
						scheduleReportVb.setScheduleSequenceNo("0");
					
					scheduleReportVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
					scheduleReportVb.setCatalogId(rs.getString("CATALOG_ID"));
					
					scheduleReportVb.setCatalogQuery(rs.getString("CATALOG_QUERY"));
					scheduleReportVb.setScheduleMethod(rs.getString("SCHEDULE_METHOD"));
					
                    scheduleReportVb.setReportId(rs.getString("REPORT_ID"));
                    scheduleReportVb.setUserId(rs.getLong("USER_ID"));
                    scheduleReportVb.setScheduleType(rs.getString("SCHEDULE_TYPE"));
                  if(rs.getString("SCHEDULE_START_DATE")!=null)
                    	scheduleReportVb.setScheduleStartDate(rs.getString("SCHEDULE_START_DATE"));
                    else
                    	scheduleReportVb.setScheduleStartDate("");
                    if(rs.getString("SCHEDULE_END_DATE")!=null)
                    	scheduleReportVb.setScheduleEndDate(rs.getString("SCHEDULE_END_DATE"));
                    else
                    	scheduleReportVb.setScheduleEndDate("");
                    scheduleReportVb.setFormatType(rs.getString("FORMAT_TYPE"));
                    scheduleReportVb.setEmailTo(rs.getString("EMAIL_TO"));
                    scheduleReportVb.setEmailCc(rs.getString("EMAIL_CC"));
                    scheduleReportVb.setScheduleStatus(rs.getString("SCHEDULE_STATUS"));
                    scheduleReportVb.setPromptValue1(rs.getString("PROMPT_VALUE_1"));
                    scheduleReportVb.setPromptValue2(rs.getString("PROMPT_VALUE_2"));
                    scheduleReportVb.setPromptValue3(rs.getString("PROMPT_VALUE_3"));
                    scheduleReportVb.setPromptValue4(rs.getString("PROMPT_VALUE_4"));
                    scheduleReportVb.setPromptValue5(rs.getString("PROMPT_VALUE_5"));
                    scheduleReportVb.setEmailStatus(rs.getString("EMAIL_STATUS"));
                    scheduleReportVb.setRsScheduleStatusNt(rs.getInt("RS_SCHEDULE_STATUS_NT"));
                    scheduleReportVb.setRsScheduleStatus(rs.getInt("RS_SCHEDULE_STATUS"));
                    scheduleReportVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
                    scheduleReportVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
                    scheduleReportVb.setMaker(rs.getLong("MAKER"));
                    scheduleReportVb.setVerifier(rs.getLong("VERIFIER"));
                    scheduleReportVb.setInternalStatus(rs.getInt("NUMERICERNAL_STATUS"));
                    scheduleReportVb.setDateCreation(rs.getString("DATE_CREATION"));
                    scheduleReportVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
                    scheduleReportVb.setPromptValue1Desc(rs.getString("PROMPT_VALUE_1_DESC"));
                    scheduleReportVb.setPromptValue2Desc(rs.getString("PROMPT_VALUE_2_DESC"));
                    scheduleReportVb.setPromptValue3Desc(rs.getString("PROMPT_VALUE_3_DESC"));
                    scheduleReportVb.setPromptValue4Desc(rs.getString("PROMPT_VALUE_4_DESC"));
                    scheduleReportVb.setPromptValue5Desc(rs.getString("PROMPT_VALUE_5_DESC"));
                    if(rs.getString("SCALLING_FACTOR")!=null)
                    	scheduleReportVb.setScallingFactor(rs.getString("SCALLING_FACTOR"));
                    else
                    	scheduleReportVb.setScallingFactor("1");

					return scheduleReportVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}	
	public PromptTreeVb createTempTableWithQuery(ScheduleReportVb scheduleReportVb, String sessionId){
		StringBuilder query = new StringBuilder(); 
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		strCurrentOperation = "Query";
		strApproveOperation = "Query";
		try{
			StringBuilder tableName = new StringBuilder();
			tableName.append(" TEMP_RS_").append(sessionId).append("_1");
			String tempQuery=scheduleReportVb.getCatalogQuery();
			String part[]=tempQuery.split(" FROM ");
			String part1=part[0];
			String part2=part[1];
			query.append(part1).append(" INTO ").append(tableName).append(" FROM ").append(part2);
			promptTreeVb.setSessionId(sessionId);
			promptTreeVb.setReportId(scheduleReportVb.getReportId());
			promptTreeVb.setTableName(tableName.toString());
			getJdbcTemplate().execute(query.toString());
			return promptTreeVb;
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(DataIntegrityViolationException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","", new SQLException(ex))); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	public String getCompleteReportDataAsXMLString(PromptTreeVb promptTree,final List<ColumnHeadersVb> columnHeaders, 
			long minRow, long maxRows) {
		String query = "";
		try{
			query = "SELECT T2.* FROM (SELECT ROW_NUMBER() OVER (ORDER BY (select 1) ) as SEQ_VC_SEQ, T1.* FROM "+promptTree.getTableName()+" T1 ) T2 where "
				+ " SEQ_VC_SEQ > " + String.valueOf(minRow) + " AND SEQ_VC_SEQ <= " +String.valueOf(maxRows);
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
					while(rs.next()){
						lResult.append("<tableRow>");
						for(ColumnHeadersVb columnHeader:columnHeaders){
							String value = rs.getString(columnHeader.getCaption());
							if(value == null) value="";
							lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
						}
						lResult.append("</tableRow>");
					}
					lResult.append("</tableData>");
					return lResult.toString();
				}
			};
			return (String)getJdbcTemplate().query(query, mapper);
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	
	public void callProcToCleanUpTables(ScheduleReportVb vObj, String sessionId) {
		Connection con = null;
		CallableStatement cs =  null;
		try{
			con = getConnection();
			cs = con.prepareCall("{call PR_RS_CLEANUP(?, ?, ?, ?, ?)}");
	        cs.setString(1, String.valueOf(intCurrentUserId));//Report Id
	        cs.setString(2, sessionId);//Group Report Id
	        cs.setString(3, vObj.getReportId());//Group Report Id
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR);//Chart type list
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
			/*ResultSet rs = cs.executeQuery();*/
	        cs.execute();
		}catch(Exception ex){
			ex.printStackTrace();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	public List<ColumnHeadersVb> getCatalogColumnHeaders(PromptTreeVb promptTree) {
		String query = "";
		try{
			query = "SELECT TOP(2) * FROM "+promptTree.getTableName()+"";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					ResultSetMetaData metadata = rs.getMetaData();
					List<ColumnHeadersVb> columnHeaders = new ArrayList<ColumnHeadersVb>(metadata.getColumnCount());
					for(int i=1;i<= metadata.getColumnCount(); i++){
						ColumnHeadersVb columnHeader = new ColumnHeadersVb(); 
						columnHeader.setCaption(metadata.getColumnLabel(i));
						switch(metadata.getColumnType(i)){
							case  -9: case  -7: case  -6: case  5: case  -5: case  4: case  3: case  2: 
							case  6: case  7: case  8: case 12:
							if("VARCHAR".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase()) 
									|| "DATE".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase())){
								columnHeader.setColType("T");
							}else if("NVARCHAR".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase())){
								columnHeader.setColType("N");
							}else{
								if(metadata.getColumnType(i) == 2 && "NUMERIC".equalsIgnoreCase(metadata.getColumnTypeName(i).toUpperCase()))
									columnHeader.setColType("N");
								else
									columnHeader.setColType("T");
							}
								break;
							default: columnHeader.setColType("T");
						}
						columnHeaders.add(columnHeader);
					}
					return columnHeaders;
				}
			};
			return (List<ColumnHeadersVb>)getJdbcTemplate().query(query, mapper);
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	public String getCurrentDate(){
		String sql = "SELECT format(getDate(), 'dd-MMM-yyyy') AS SYSDATE1 ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("SYSDATE1"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	public PromptTreeVb callProcToReplaceCatalogQueryValues(String reportId, String catalogId, long userId, String catalogQuery) {
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			con = getConnection();
			cs = con.prepareCall("{call PR_CATALOG_REPLACE(?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, reportId);//Report Id
	        cs.setString(2, catalogId);//Catalog Id
	        cs.setString(3, ""+userId);//User Id
	        cs.setString(4, catalogQuery); // Catalog Query
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR);// Out put Query 
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status
	        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Error Message
//	    	ResultSet rs = cs.executeQuery();
	        cs.execute();
	        promptTreeVb.setTableName(cs.getString(5));
            promptTreeVb.setStatus(cs.getString(6));
            promptTreeVb.setErrorMessage(cs.getString(7));
            
	        
//		    rs.close();
	        cs.close();
		}catch(Exception ex){
			ex.printStackTrace();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb;
	}	
}