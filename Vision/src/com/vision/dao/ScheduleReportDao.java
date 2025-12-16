package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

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
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RCReportVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsChartsVb;
import com.vision.vb.RsDashboardVb;
import com.vision.vb.ScheduleReportVb;
import com.vision.vb.VcReportGenerationVb;
import org.apache.commons.lang.StringUtils;

public class ScheduleReportDao extends AbstractDao<ScheduleReportVb> {
	
	private RowMapper getPromptIdsMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PromptIdsVb promptIdsVb = new PromptIdsVb();
				promptIdsVb.setPromptId(rs.getString("PROMPT_ID"));
				promptIdsVb.setPromptDesc(rs.getString("PROMPT_DESC"));
				promptIdsVb.setPromptString(rs.getString("PROMPT_STRING"));
				promptIdsVb.setPromptScript(rs.getString("PROMPT_SCRIPT"));
				promptIdsVb.setPromptType(rs.getString("PROMPT_TYPE"));
				promptIdsVb.setPromptTypeAt(rs.getInt("PROMPT_TYPE_AT"));
				promptIdsVb.setDependentPromptId(rs.getString("DEPENDENT_PROMPT_ID"));
				promptIdsVb.setSortStr(rs.getString("SORT_STRING"));
				promptIdsVb.setPromptStatusNt(rs.getInt("PROMPT_STATUS_NT"));
				promptIdsVb.setPromptStatus(rs.getInt("PROMPT_STATUS"));
				promptIdsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				promptIdsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				promptIdsVb.setMaker(rs.getLong("MAKER"));
				promptIdsVb.setVerifier(rs.getLong("VERIFIER"));
				promptIdsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				promptIdsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				promptIdsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return promptIdsVb;
			}
		};
		return mapper;
	}
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
				scheduleReportVb.setReportId(rs.getString("REPORT_ID"));
				scheduleReportVb.setUserId(rs.getLong("USER_ID"));
				scheduleReportVb.setScheduleType(rs.getString("SCHEDULE_TYPE"));
				scheduleReportVb.setScheduleStartDate(rs.getString("SCHEDULE_START_DATE"));
				scheduleReportVb.setScheduleEndDate(rs.getString("SCHEDULE_END_DATE"));
				scheduleReportVb.setFormatType(rs.getString("FORMAT_TYPE"));
				scheduleReportVb.setEmailTo(rs.getString("EMAIL_TO"));
				scheduleReportVb.setEmailCc(rs.getString("EMAIL_CC"));
				scheduleReportVb.setScheduleStatus(rs.getString("SCHEDULE_STATUS"));
				scheduleReportVb.setPromptValue1(rs.getString("PROMPT_VALUE_1"));
				scheduleReportVb.setPromptValue2(rs.getString("PROMPT_VALUE_2"));
				scheduleReportVb.setPromptValue3(rs.getString("PROMPT_VALUE_3"));
				scheduleReportVb.setPromptValue4(rs.getString("PROMPT_VALUE_4"));
				scheduleReportVb.setPromptValue5(rs.getString("PROMPT_VALUE_5"));
				scheduleReportVb.setPromptValue6(rs.getString("PROMPT_VALUE_6"));
				scheduleReportVb.setPromptValue1Desc(rs.getString("PROMPT_VALUE_1_DESC"));
				scheduleReportVb.setPromptValue2Desc(rs.getString("PROMPT_VALUE_2_DESC"));
				scheduleReportVb.setPromptValue3Desc(rs.getString("PROMPT_VALUE_3_DESC"));
				scheduleReportVb.setPromptValue4Desc(rs.getString("PROMPT_VALUE_4_DESC"));
				scheduleReportVb.setPromptValue5Desc(rs.getString("PROMPT_VALUE_5_DESC"));
				scheduleReportVb.setPromptValue6Desc(rs.getString("PROMPT_VALUE_6_DESC"));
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
				scheduleReportVb.setScallingFactor(rs.getString("SCALLING_FACTOR"));
				scheduleReportVb.setBurstFlag(rs.getString("BURST_FLAG"));
				return scheduleReportVb;
			}
		};
		return mapper;
	}
	private RowMapper getMapperReportWriter(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
				reporterWriterVb.setReportId(rs.getString("REPORT_ID"));
				reporterWriterVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				reporterWriterVb.setReportTitle(rs.getString("REPORT_TITLE"));
				reporterWriterVb.setReportCategoryAt(rs.getString("REPORT_CATEGORY_AT"));
				reporterWriterVb.setReportCategory(rs.getString("REPORT_CATEGORY"));
				reporterWriterVb.setSubCategoryAt(rs.getString("SUB_CATEGORY_AT"));
				reporterWriterVb.setSubCategory(rs.getString("SUB_CATEGORY"));
				reporterWriterVb.setLabelRowCount(rs.getInt("LABEL_ROW_COUNT"));
				reporterWriterVb.setLabelColCount(rs.getInt("LABEL_COL_COUNT"));
				reporterWriterVb.setProcedure1(rs.getString("REP_PROCEDURE"));
				reporterWriterVb.setFilterString(rs.getString("FILTER_STRING"));
				reporterWriterVb.setPromptId1(rs.getString("PROMPT_ID_1"));
				reporterWriterVb.setPromptId2(rs.getString("PROMPT_ID_2"));
				reporterWriterVb.setPromptId3(rs.getString("PROMPT_ID_3"));
				reporterWriterVb.setPromptId4(rs.getString("PROMPT_ID_4"));
				reporterWriterVb.setPromptId5(rs.getString("PROMPT_ID_5"));
				reporterWriterVb.setPromptId6(rs.getString("PROMPT_ID_6"));
				reporterWriterVb.setOrientation(rs.getString("ORIENTATION"));
				reporterWriterVb.setRwStatusNt(rs.getInt("RS_STATUS_NT"));
				reporterWriterVb.setRwStatus(rs.getInt("RS_STATUS"));
				reporterWriterVb.setMaker(rs.getLong("MAKER"));
				reporterWriterVb.setVerifier(rs.getLong("VERIFIER"));
				reporterWriterVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				reporterWriterVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				reporterWriterVb.setDateCreation(rs.getString("DATE_CREATION"));
				reporterWriterVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				reporterWriterVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				reporterWriterVb.setReportType(rs.getString("REPORT_TYPE"));
				reporterWriterVb.setDisplayType(rs.getString("DISPLAY_TYPE"));
				reporterWriterVb.setDrillDownId(rs.getString("DD_REPORT_ID"));
				if("Y".equalsIgnoreCase(rs.getString("DD_FLAG")))
					reporterWriterVb.setDrillFlag(true);
				reporterWriterVb.setScalingFactor(rs.getString("SCALLING_FACTOR"));
				reporterWriterVb.setBurstFlag(rs.getString("BURST_FLAG"));
				return reporterWriterVb;
			}
		};
		return mapper;
	}
	private RowMapper getReportsStgMapper(){
		RowMapper mapper = new RowMapper(){
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setReportId(rs.getString("REPORT_ID"));
				reportStgVb.setSessionId(rs.getString("SESSION_ID"));
				reportStgVb.setCaptionColumn1(rs.getString("CAPTION_COLUMN_1"));
				reportStgVb.setCaptionColumn2(rs.getString("CAPTION_COLUMN_2"));
				reportStgVb.setCaptionColumn3(rs.getString("CAPTION_COLUMN_3"));
				reportStgVb.setDataColumn1(rs.getString("DATA_COLUMN_1"));
				reportStgVb.setDataColumn2(rs.getString("DATA_COLUMN_2"));
				reportStgVb.setDataColumn3(rs.getString("DATA_COLUMN_3"));
				reportStgVb.setDataColumn4(rs.getString("DATA_COLUMN_4"));
				reportStgVb.setDataColumn5(rs.getString("DATA_COLUMN_5"));
				reportStgVb.setDataColumn6(rs.getString("DATA_COLUMN_6"));
				reportStgVb.setDataColumn7(rs.getString("DATA_COLUMN_7"));
				reportStgVb.setDataColumn8(rs.getString("DATA_COLUMN_8"));
				reportStgVb.setDataColumn9(rs.getString("DATA_COLUMN_9"));
				reportStgVb.setDataColumn10(rs.getString("DATA_COLUMN_10"));
				reportStgVb.setDataColumn11(rs.getString("DATA_COLUMN_11"));
				reportStgVb.setDataColumn12(rs.getString("DATA_COLUMN_12"));
				reportStgVb.setDataColumn13(rs.getString("DATA_COLUMN_13"));
				reportStgVb.setDataColumn14(rs.getString("DATA_COLUMN_14"));
				reportStgVb.setDataColumn15(rs.getString("DATA_COLUMN_15"));
				reportStgVb.setDataColumn16(rs.getString("DATA_COLUMN_16"));
				reportStgVb.setDataColumn17(rs.getString("DATA_COLUMN_17"));
				reportStgVb.setDataColumn18(rs.getString("DATA_COLUMN_18"));
				reportStgVb.setDataColumn19(rs.getString("DATA_COLUMN_19"));
				reportStgVb.setDataColumn20(rs.getString("DATA_COLUMN_20"));
				reportStgVb.setDataColumn21(rs.getString("DATA_COLUMN_21"));
				reportStgVb.setDataColumn22(rs.getString("DATA_COLUMN_22"));
				reportStgVb.setDataColumn23(rs.getString("DATA_COLUMN_23"));
				reportStgVb.setDataColumn24(rs.getString("DATA_COLUMN_24"));
				reportStgVb.setDataColumn25(rs.getString("DATA_COLUMN_25"));
				reportStgVb.setDataColumn26(rs.getString("DATA_COLUMN_26"));
				reportStgVb.setDataColumn27(rs.getString("DATA_COLUMN_27"));
				reportStgVb.setDataColumn28(rs.getString("DATA_COLUMN_28"));
				reportStgVb.setDataColumn29(rs.getString("DATA_COLUMN_29"));
				reportStgVb.setDataColumn30(rs.getString("DATA_COLUMN_30"));
				reportStgVb.setDataColumn31(rs.getString("DATA_COLUMN_31"));
				reportStgVb.setDataColumn32(rs.getString("DATA_COLUMN_32"));
				reportStgVb.setDataColumn33(rs.getString("DATA_COLUMN_33"));
				reportStgVb.setDataColumn34(rs.getString("DATA_COLUMN_34"));
				reportStgVb.setDataColumn35(rs.getString("DATA_COLUMN_35"));
				reportStgVb.setDataColumn36(rs.getString("DATA_COLUMN_36"));
				reportStgVb.setDataColumn37(rs.getString("DATA_COLUMN_37"));
				reportStgVb.setDataColumn38(rs.getString("DATA_COLUMN_38"));
				reportStgVb.setDataColumn39(rs.getString("DATA_COLUMN_39"));
				reportStgVb.setDataColumn40(rs.getString("DATA_COLUMN_40"));
				reportStgVb.setFormatType(rs.getString("FORMAT_TYPE"));
				if(rs.getString("DD_KEY_ID")!=null)
					reportStgVb.setDdKeyFieldId(rs.getString("DD_KEY_ID"));
				else
					reportStgVb.setDdKeyFieldId("");
				return reportStgVb;
			}
		};
		return mapper;
	}
	private RowMapper getColumnHeadersMapper(){
		RowMapper mapper = new RowMapper(){
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
				columnHeadersVb.setReportId(rs.getString("REPORT_ID"));
				columnHeadersVb.setSessionId(rs.getString("SESSION_ID"));
				columnHeadersVb.setLabelRowNum(rs.getInt("LABEL_ROW_NUM"));
				columnHeadersVb.setLabelColNum(rs.getInt("LABEL_COL_NUM"));
				columnHeadersVb.setCaption(rs.getString("CAPTION"));
				columnHeadersVb.setColumnWidth(rs.getLong("COLUMN_WIDTH"));
				columnHeadersVb.setColType(rs.getString("COL_TYPE"));
				return columnHeadersVb;
			}
		};
		return mapper;
	}
	public List<ScheduleReportVb> getQueryResults(ScheduleReportVb dObj, int intStatus){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("select REPORT_ID, USER_ID, SCHEDULE_TYPE, Format(TAppr.SCHEDULE_START_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_START_DATE, " +
			 "Format(TAppr.SCHEDULE_END_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_END_DATE, " +
			 "FORMAT_TYPE, EMAIL_TO, EMAIL_CC, SCHEDULE_STATUS, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, " +
			 "PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6, EMAIL_STATUS, RS_SCHEDULE_STATUS_NT, RS_SCHEDULE_STATUS, " +
			 "MAKER, VERIFIER, NUMERICERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " +
			 "RECORD_INDICATOR_NT, RECORD_INDICATOR, SCALLING_FACTOR, PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC, " +
			 "PROMPT_VALUE_3_DESC , PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC, PROMPT_VALUE_6_DESC, BURST_FLAG " +
			 "From RS_SCHEDULE TAppr " +
			 "Where TAppr.REPORT_ID = ? AND TAppr.USER_ID = ? AND TAppr.RS_SCHEDULE_SEQ= 1");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportId());//[REPORT_ID]
		objParams[1] = SessionContextHolder.getContext().getVisionId();//[VISION_ID]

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
	protected List<ScheduleReportVb> selectApprovedRecord(ScheduleReportVb vObject){
		return getScheduleListQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<ScheduleReportVb> doSelectPendingRecord(ScheduleReportVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(ScheduleReportVb records){return records.getRsScheduleStatus();}
	@Override
	protected void setStatus(ScheduleReportVb vObject,int status){vObject.setRsScheduleStatus(status);}
	
	public int getMaxSequence(ScheduleReportVb vObject) {
		final int intKeyFieldsCount = 2;
		int count = 1;
		String strQuery = new String("SELECT isNull(MAX(RS_SCHEDULE_SEQ), 0)+1 RS_SCHEDULE_SEQ  FROM RS_SCHEDULE WHERE REPORT_ID = ? AND USER_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getReportId();
		objParams[1] =vObject.getUserId();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 1;
		}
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
	
	
	@Override
	protected int doInsertionAppr(ScheduleReportVb vObject){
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
		int maxSeq = getMaxSequence(vObject);
		vObject.setScheduleSequenceNo(String.valueOf(maxSeq));
		
		String query = "Insert Into RS_SCHEDULE (REPORT_ID, USER_ID,BURST_ID,RS_SCHEDULE_SEQ,SCHEDULE_TYPE, SCHEDULE_START_DATE, SCHEDULE_END_DATE, "+ 
			"FORMAT_TYPE, EMAIL_TO, EMAIL_CC, SCHEDULE_STATUS, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, "+  
			"PROMPT_VALUE_5, PROMPT_VALUE_6, EMAIL_STATUS, RS_SCHEDULE_STATUS_NT, RS_SCHEDULE_STATUS, MAKER, VERIFIER, "+   
			"NUMERICERNAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, DATE_LAST_MODIFIED, DATE_CREATION , "+ 
			"SCALLING_FACTOR,PROMPT_VALUE_1_DESC,PROMPT_VALUE_2_DESC,PROMPT_VALUE_3_DESC,PROMPT_VALUE_4_DESC,PROMPT_VALUE_5_DESC, "
			+ "PROMPT_VALUE_6_DESC, NEXT_SCHEDULE_DATE, BURST_FLAG, ERROR_COUNT, BLANK_REPORT_FLAG) "+
			"Values (?, ?, ?, ?, ?, Convert(datetime, ?, 103),Convert(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
			"GetDate(), GetDate(), ?, ?, ?, ?, ?, ?, ?,Convert(datetime, ?, 103), ?, ?, ?)";
		Object[] args = {vObject.getReportId(),vObject.getMaker(),burstId,vObject.getScheduleSequenceNo(),vObject.getScheduleType(), vObject.getScheduleStartDate(),
			vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(),vObject.getScheduleStatus(), vObject.getPromptValue1(), 
			vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(),
			vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getScallingFactor(),
			vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),vObject.getPromptValue4Desc(),vObject.getPromptValue5Desc(),
			vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(), vObject.getBurstFlag(), vObject.getErrorCount(), vObject.getBlankReportFlag()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(ScheduleReportVb vObject){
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
		int maxSeq = getMaxSequence(vObject);
		vObject.setScheduleSequenceNo(String.valueOf(maxSeq));
		
		String query = "Insert Into RS_SCHEDULE (REPORT_ID, USER_ID,BURST_ID,RS_SCHEDULE_SEQ,SCHEDULE_TYPE, SCHEDULE_START_DATE, SCHEDULE_END_DATE, "+ 
			"FORMAT_TYPE, EMAIL_TO, EMAIL_CC, SCHEDULE_STATUS, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, "+  
			"PROMPT_VALUE_5, PROMPT_VALUE_6, EMAIL_STATUS, RS_SCHEDULE_STATUS_NT, RS_SCHEDULE_STATUS, MAKER, VERIFIER, "+   
			"NUMERICERNAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, DATE_LAST_MODIFIED, DATE_CREATION , "+ 
			"SCALLING_FACTOR,PROMPT_VALUE_1_DESC,PROMPT_VALUE_2_DESC,PROMPT_VALUE_3_DESC,PROMPT_VALUE_4_DESC,PROMPT_VALUE_5_DESC, "
			+ "PROMPT_VALUE_6_DESC, NEXT_SCHEDULE_DATE, BURST_FLAG, ERROR_COUNT, BLANK_REPORT_FLAG, SCHEDULE_OPTION , FTP_VARIABLE_NAME) "+
			"Values (?, ?, ?, ?, ?, Convert(datetime, ?, 103),Convert(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
			"GetDate(), GetDate(), ?, ?, ?, ?, ?, ?, ?,Convert(datetime, ?, 103), ?, ?, ?, ?, ?)";
		Object[] args = {vObject.getReportId(),vObject.getMaker(),burstId,vObject.getScheduleSequenceNo(),vObject.getScheduleType(), vObject.getScheduleStartDate(),
			vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(),vObject.getScheduleStatus(), vObject.getPromptValue1(), 
			vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(),
			vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
			vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getScallingFactor(),
			vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),vObject.getPromptValue4Desc(),vObject.getPromptValue5Desc(),
			vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(), vObject.getBurstFlag(), vObject.getErrorCount(), vObject.getBlankReportFlag(), vObject.getScheduleOption(),vObject.getFtpVarName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(ScheduleReportVb vObject){
		String query = "Insert Into RS_SCHEDULE_PEND (REPORT_ID, USER_ID, SCHEDULE_TYPE, SCHEDULE_START_DATE, SCHEDULE_END_DATE, "+ 
			"FORMAT_TYPE, EMAIL_TO, EMAIL_CC, SCHEDULE_STATUS, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3, PROMPT_VALUE_4, "+  
			"PROMPT_VALUE_5, PROMPT_VALUE_6, EMAIL_STATUS, RS_SCHEDULE_STATUS_NT, RS_SCHEDULE_STATUS, MAKER, VERIFIER, "+   
			"NUMERICERNAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, DATE_LAST_MODIFIED, DATE_CREATION, "+ 
			"SCALLING_FACTOR, PROMPT_VALUE_1_DESC,PROMPT_VALUE_2_DESC,PROMPT_VALUE_3_DESC,PROMPT_VALUE_4_DESC,PROMPT_VALUE_5_DESC, NEXT_SCHEDULE_DATE) "+
			"Values (?, ?, ?, CONVERT(datetime, ?, 103),CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
			"GetDate(), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), BURST_FLAG, ERROR_COUNT)";
		Object[] args = {vObject.getReportId(), vObject.getMaker(), vObject.getScheduleType(), vObject.getScheduleStartDate(),
				vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(), vObject.getScheduleStatus(), vObject.getPromptValue1(), 
				vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(),
				vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getDateCreation(),vObject.getScallingFactor(),
				vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),vObject.getPromptValue4Desc(),
				vObject.getPromptValue5Desc(), vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(), vObject.getBurstFlag(), vObject.getErrorCount()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(ScheduleReportVb vObject){
		int count = StringUtils.countMatches(vObject.getBurstId(),"-");
		String[] arrBurstId = new String[count+1];
		String burstId = "";
		if(ValidationUtil.isValid(vObject.getBurstId())){
			arrBurstId = vObject.getBurstId().split("-");
			burstId = arrBurstId[0]; 
		}else{
			burstId = vObject.getBurstId();
		}
		String query = "Update RS_SCHEDULE Set RS_SCHEDULE_SEQ = ? ,SCHEDULE_TYPE  =  ?, SCHEDULE_START_DATE = Convert(datetime, ?, 103)," + 
			" SCHEDULE_END_DATE = Convert(datetime, ?, 103), FORMAT_TYPE = ?, EMAIL_TO  = ?, EMAIL_CC  = ?, SCHEDULE_STATUS = ?, "+
			" PROMPT_VALUE_1  = ?,  PROMPT_VALUE_2 = ?, PROMPT_VALUE_3 = ?, PROMPT_VALUE_4  = ?, "+
			" PROMPT_VALUE_5 = ? , PROMPT_VALUE_6 = ? , EMAIL_STATUS = ?,  RS_SCHEDULE_STATUS_NT = ?,  RS_SCHEDULE_STATUS = ?, "+
			" MAKER = ?, VERIFIER = ?,  NUMERICERNAL_STATUS = ?,  RECORD_INDICATOR_NT = ?, "+
			" RECORD_INDICATOR = ?, DATE_LAST_MODIFIED  = GetDate(), SCALLING_FACTOR = ?, " +
			" PROMPT_VALUE_1_DESC = ?, PROMPT_VALUE_2_DESC = ?, PROMPT_VALUE_3_DESC = ?, PROMPT_VALUE_4_DESC = ?, " +
			" PROMPT_VALUE_5_DESC = ?, PROMPT_VALUE_6_DESC = ?, NEXT_SCHEDULE_DATE = Convert(datetime, ?, 103), BURST_FLAG = ?, BURST_ID =? ,ERROR_COUNT = ?, BLANK_REPORT_FLAG = ? "+
			" Where REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
		Object[] args = {vObject.getScheduleSequenceNo(),vObject.getScheduleType(), vObject.getScheduleStartDate(),
				vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(), vObject.getScheduleStatus(), vObject.getPromptValue1(), 
				vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(), 
				vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getScallingFactor(), 
				vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),
				vObject.getPromptValue4Desc(),vObject.getPromptValue5Desc(), vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(), vObject.getBurstFlag(), burstId,vObject.getErrorCount(), 
				vObject.getBlankReportFlag(),vObject.getReportId(),vObject.getUserId(),vObject.getScheduleSequenceNo()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(ScheduleReportVb vObject){
		String query = "Update RS_SCHEDULE_PEND Set SCHEDULE_TYPE  =  ?,  SCHEDULE_START_DATE  =  ?, " + 
			" SCHEDULE_END_DATE = ?,  FORMAT_TYPE = ?,  EMAIL_TO  = ?, EMAIL_CC  = ?, SCHEDULE_STATUS = ?, "+
			" PROMPT_VALUE_1  = ?,  PROMPT_VALUE_2 = ?, PROMPT_VALUE_3 = ?, PROMPT_VALUE_4  = ?, "+
			" PROMPT_VALUE_5 = ? , PROMPT_VALUE_6 = ? , EMAIL_STATUS = ?,  RS_SCHEDULE_STATUS_NT = ?,  RS_SCHEDULE_STATUS = ?, "+
			" MAKER = ?, VERIFIER = ?,  NUMERICERNAL_STATUS = ?,  RECORD_INDICATOR_NT = ?, "+
			" RECORD_INDICATOR = ?, DATE_LAST_MODIFIED  = GetDate(), SCALLING_FACTOR = ?," +
			" PROMPT_VALUE_1_DESC = ?, PROMPT_VALUE_2_DESC = ?, PROMPT_VALUE_3_DESC = ?, PROMPT_VALUE_4_DESC = ?, " +
			" PROMPT_VALUE_5_DESC = ?, PROMPT_VALUE_6_DESC = ?, NEXT_SCHEDULE_DATE = CONVERT(datetime, ?, 103), BURST_FLAG = ?, ERROR_COUNT = ? "+
			" Where REPORT_ID = ? AND USER_ID = ? ";
		Object[] args = {vObject.getScheduleType(), vObject.getScheduleStartDate(),
				vObject.getScheduleEndDate(), vObject.getFormatType(), vObject.getEmailTo(), vObject.getEmailCc(), vObject.getScheduleStatus(), vObject.getPromptValue1(), 
				vObject.getPromptValue2(), vObject.getPromptValue3(), vObject.getPromptValue4(), vObject.getPromptValue5(), vObject.getPromptValue6(), 
				vObject.getEmailStatus(), vObject.getRsScheduleStatusNt(), vObject.getRsScheduleStatus(), vObject.getMaker(), vObject.getVerifier(), 
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getScallingFactor(),
				vObject.getPromptValue1Desc(),vObject.getPromptValue2Desc(),vObject.getPromptValue3Desc(),vObject.getPromptValue4Desc(),
				vObject.getPromptValue5Desc(), vObject.getPromptValue6Desc(), vObject.getScheduleStartDate(), vObject.getBurstFlag(), vObject.getErrorCount(),vObject.getReportId(), vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(ScheduleReportVb vObject){
		String query = "Delete From RS_SCHEDULE Where REPORT_ID = ? AND USER_ID = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(ScheduleReportVb vObject){
		String query = "Delete From RS_SCHEDULE_PEND Where REPORT_ID = ?  AND USER_ID = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(ScheduleReportVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "REPORT_ID:" + vObject.getReportId();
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
	protected void setServiceDefaults(){
		serviceName = "RSSchedule";
		serviceDesc = "RS Schedule";
		tableName = "RS_SCHEDULE";
		childTableName = "RS_SCHEDULE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<ScheduleReportVb> getScheduleReports(){
		/*String query = new String("SELECT RS.REPORT_ID,RS.USER_ID,RS.SCHEDULE_TYPE, Format(RS.SCHEDULE_START_DATE, 'dd-MM-yyyy HH:mm:ss PM') SCHEDULE_START_DATE," +
			" Format(RS.SCHEDULE_END_DATE, 'dd-MM-yyyy HH:mm:ss PM') SCHEDULE_END_DATE, RS.FORMAT_TYPE,RS.EMAIL_TO, RS.EMAIL_CC, RS.SCHEDULE_STATUS,RS.PROMPT_VALUE_1,"+
			" RS.PROMPT_VALUE_2,RS.PROMPT_VALUE_3,RS.PROMPT_VALUE_4,RS.PROMPT_VALUE_5,RS.EMAIL_STATUS,RS.RS_SCHEDULE_STATUS_NT,"+
			" RS.RS_SCHEDULE_STATUS,RS.MAKER,RS.VERIFIER,RS.NUMERICERNAL_STATUS, Format(RS.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			" Format(RS.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,RS.RECORD_INDICATOR_NT, RS.RECORD_INDICATOR, RS.SCALLING_FACTOR,  " +
			" RS.PROMPT_VALUE_1_DESC,RS.PROMPT_VALUE_2_DESC,RS.PROMPT_VALUE_3_DESC,RS.PROMPT_VALUE_4_DESC,RS.PROMPT_VALUE_5_DESC, " +
			" Case When substr(RS.PROMPT_VALUE_1,1,3) = 'CBD' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 7,2),'DD-Mon-RRRR') "+  
				" When substr(RS.PROMPT_VALUE_1,1,3) = 'CYM' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_1, 7,2)*-1),'Mon-RRRR') "+
				" When substr(RS.PROMPT_VALUE_1,1,2) = 'CY' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_1, 5,3)*-12),'Mon-RRRR')"+
				" When substr(RS.PROMPT_VALUE_1,1,2) = 'CW' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 6,2)*7,'DD-Mon-RRRR')"+
				" When (substr(RS.PROMPT_VALUE_1,1,2) = 'CD') Then  Format(to_date(GetDate(),'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 3,3)*-1,'DD-Mon-RRRR')"+
			" End PORMPT_1,"+
			" Case When substr(RS.PROMPT_VALUE_2,1,3) = 'CBD' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_2, 7,2),'DD-Mon-RRRR') "+  
				" When substr(RS.PROMPT_VALUE_2,1,3) = 'CYM' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_2, 7,2)*-1),'Mon-RRRR') "+
				" When substr(RS.PROMPT_VALUE_2,1,2) = 'CY' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_2, 5,3)*-12),'Mon-RRRR')"+
				" When substr(RS.PROMPT_VALUE_2,1,2) = 'CW' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_2, 6,2)*7,'DD-Mon-RRRR')"+
				" When (substr(RS.PROMPT_VALUE_1,1,2) = 'CD') Then  Format(to_date(GetDate(),'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 3,3)*-1,'DD-Mon-RRRR')"+
			" End PORMPT_2,"+
			" Case When substr(RS.PROMPT_VALUE_3,1,3) = 'CBD' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_3, 7,2),'DD-Mon-RRRR')   "+
				" When substr(RS.PROMPT_VALUE_3,1,3) = 'CYM' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_3, 7,2)*-1),'Mon-RRRR') "+
				" When substr(RS.PROMPT_VALUE_3,1,2) = 'CY' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_3, 5,3)*-12),'Mon-RRRR')"+
				" When substr(RS.PROMPT_VALUE_3,1,2) = 'CW' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_3, 6,2)*7,'DD-Mon-RRRR')"+
				" When (substr(RS.PROMPT_VALUE_1,1,2) = 'CD') Then  Format(to_date(GetDate(),'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 3,3)*-1,'DD-Mon-RRRR')"+
			" End PORMPT_3,"+
			" Case When substr(RS.PROMPT_VALUE_4,1,3) = 'CBD' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_4, 7,2),'DD-Mon-RRRR')   "+
				" When substr(RS.PROMPT_VALUE_4,1,3) = 'CYM' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_4, 7,2)*-1),'Mon-RRRR') "+
				" When substr(RS.PROMPT_VALUE_4,1,2) = 'CY' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_4, 5,3)*-12),'Mon-RRRR')"+
				" When substr(RS.PROMPT_VALUE_4,1,2) = 'CW' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_4, 6,2)*7,'DD-Mon-RRRR')"+
				" When (substr(RS.PROMPT_VALUE_1,1,2) = 'CD') Then  Format(to_date(GetDate(),'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 3,3)*-1,'DD-Mon-RRRR')"+
			" End PORMPT_4,"+
			" Case When substr(RS.PROMPT_VALUE_5,1,3) = 'CBD' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_5, 7,2),'DD-Mon-RRRR')   "+
				" When substr(RS.PROMPT_VALUE_5,1,3) = 'CYM' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_5, 7,2)*-1),'Mon-RRRR') "+
				" When substr(RS.PROMPT_VALUE_5,1,2) = 'CY' Then Format(add_months(to_date(VV.VALUE || '-' || VV1.VALUE,'MM-RRRR'), substr(RS.PROMPT_VALUE_5, 5,3)*-12),'Mon-RRRR')"+
				" When substr(RS.PROMPT_VALUE_5,1,2) = 'CW' Then  Format(to_date(T2.BUSINESS_DATE,'dd-MM-yyyy')-substr(RS.PROMPT_VALUE_5, 6,2)*7,'DD-Mon-RRRR')"+
				" When substr(RS.PROMPT_VALUE_1,1,2) = 'CD' Then  Format(to_date(GetDate(),'dd-MM-yyyydd-MM-yyyydd-MM-yyyy')-substr(RS.PROMPT_VALUE_1, 5,3)*-1,'DD-Mon-RRRR')"+
			" End PORMPT_5 "+
			" FROM RS_SCHEDULE RS JOIN VISION_VARIABLES VV ON VV.VARIABLE='CURRENT_MONTH' " +
			" JOIN VISION_VARIABLES VV1 ON VV1.VARIABLE='CURRENT_YEAR', " +
			" (select max(BUSINESS_DATE) BUSINESS_DATE from VISION_BUSINESS_DAY) T2 " +
			" WHERE RS.SCHEDULE_STATUS = 'E' "+
			" AND (RS.SCHEDULE_END_DATE >= GetDate() or RS.SCHEDULE_END_DATE is null) and RS.NEXT_SCHEDULE_DATE <= GetDate()" +
			" ORDER BY rs.next_schedule_date ");*/
			String query = "SELECT RS.REPORT_ID, RS.USER_ID, CASE WHEN RS.BURST_FLAG = 'Y' THEN RB.BURST_ID ELSE RS.BURST_ID END  "+
				" BURST_ID, RB.SEQUENCE_NO, RS.RS_SCHEDULE_SEQ, RS.SCHEDULE_TYPE, RS.BURST_FLAG,  "+
				" Format (RS.SCHEDULE_START_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_START_DATE,  "+
				" Format (RS.SCHEDULE_END_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_END_DATE, RS.FORMAT_TYPE,  "+
				" CASE WHEN RS.BURST_FLAG = 'Y' THEN RB.EMAIL_TO ELSE RS.EMAIL_TO END EMAIL_TO,  "+
				" CASE WHEN RS.BURST_FLAG = 'Y' THEN RB.EMAIL_STATUS ELSE RS.EMAIL_STATUS  "+
				" END EMAIL_STATUS, RS.EMAIL_CC, RS.SCHEDULE_STATUS, "+
				" ISNULL(RB.PROMPT_VALUE_1, RS.PROMPT_VALUE_1) PROMPT_VALUE_1, ISNULL(RB.PROMPT_VALUE_2, RS.PROMPT_VALUE_2) PROMPT_VALUE_2,  "+
				" ISNULL(RB.PROMPT_VALUE_3, RS.PROMPT_VALUE_3) PROMPT_VALUE_3, ISNULL(RB.PROMPT_VALUE_4, RS.PROMPT_VALUE_4) PROMPT_VALUE_4,  "+
				" ISNULL(RB.PROMPT_VALUE_5, RS.PROMPT_VALUE_5) PROMPT_VALUE_5, ISNULL(RB.PROMPT_VALUE_6, RS.PROMPT_VALUE_6) PROMPT_VALUE_6,  "+
				" RS.EMAIL_STATUS, RS.RS_SCHEDULE_STATUS_NT, RS.RS_SCHEDULE_STATUS, RS.MAKER, RS.VERIFIER, RS.NUMERICERNAL_STATUS,  "+
				" Format (RS.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,  "+
				" Format (RS.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,  "+
				" RS.RECORD_INDICATOR_NT, RS.RECORD_INDICATOR, RS.SCALLING_FACTOR, RS.BLANK_REPORT_FLAG,  "+
				" ISNULL (RB.PROMPT_VALUE_1_DESC, RS.PROMPT_VALUE_1_DESC) PROMPT_VALUE_1_DESC,  "+
				" ISNULL(RB.PROMPT_VALUE_2_DESC, RS.PROMPT_VALUE_2_DESC) PROMPT_VALUE_2_DESC,  "+
				" ISNULL(RB.PROMPT_VALUE_3_DESC, RS.PROMPT_VALUE_3_DESC) PROMPT_VALUE_3_DESC,  "+
				" ISNULL(RB.PROMPT_VALUE_4_DESC, RS.PROMPT_VALUE_4_DESC) PROMPT_VALUE_4_DESC,  "+
				" ISNULL(RB.PROMPT_VALUE_5_DESC, RS.PROMPT_VALUE_5_DESC) PROMPT_VALUE_5_DESC,  "+
				" ISNULL(RB.PROMPT_VALUE_6_DESC, RS.PROMPT_VALUE_6_DESC) PROMPT_VALUE_6_DESC,  "+
					  " 	Case When substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,3) = 'CBD' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 7,2) as numeric),'dd-MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,3) = 'CYM' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1), 7,2)*-1 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy')"+ 
							" When substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CY' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1), 5,3)*-12 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CW' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 6,2)*7 as numeric),'dd-MMM-yyyy') "+
							" When (substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_2),1,2) = 'CD') Then  Format(CONVERT(DATETIME,getdate())-cast(substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2) , 3,3)*-1 as numeric),'dd-MMM-yyyy') "+
						" End PROMPT_1,"+
						" Case When substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2),1,3) = 'CBD' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2) , 7,2) as numeric),'dd-MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2),1,3) = 'CYM' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2), 7,2)*-1 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2),1,2) = 'CY' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2), 5,3)*-12 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2),1,2) = 'CW' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_2,RS.PROMPT_VALUE_2) , 6,2)*7 as numeric),'dd-MMM-yyyy') "+
							" When (substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CD') Then  Format(CONVERT(DATETIME,getdate())-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 3,3)*-1 as numeric),'dd-MMM-yyyy') "+
						" End PROMPT_2,"+
						" Case When substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3),1,3) = 'CBD' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3) , 7,2) as numeric),'dd-MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3),1,3) = 'CYM' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3), 7,2)*-1 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3),1,2) = 'CY' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3), 5,3)*-12 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3),1,2) = 'CW' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_3,RS.PROMPT_VALUE_3) , 6,2)*7 as numeric),'dd-MMM-yyyy') "+
							" When (substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CD') Then  Format(CONVERT(DATETIME,getdate())-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 3,3)*-1 as numeric),'dd-MMM-yyyy') "+
						" End PROMPT_3,"+
						" Case When substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4),1,3) = 'CBD' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4) , 7,2) as numeric),'dd-MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4),1,3) = 'CYM' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4), 7,2)*-1 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4),1,2) = 'CY' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4), 5,3)*-12 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4),1,2) = 'CW' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_4,RS.PROMPT_VALUE_4) , 6,2)*7 as numeric),'dd-MMM-yyyy') "+
							" When (substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CD') Then  Format(CONVERT(DATETIME,getdate())-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 3,3)*-1 as numeric),'dd-MMM-yyyy')"+
						" End PROMPT_4,"+
						" Case When substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5),1,3) = 'CBD' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5) , 7,2) as numeric),'dd-MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5),1,3) = 'CYM' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5), 7,2)*-1 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5),1,2) = 'CY' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5), 5,3)*-12 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
							" When substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5),1,2) = 'CW' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_5,RS.PROMPT_VALUE_5) , 6,2)*7 as numeric),'dd-MMM-yyyy') "+
							" When (substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CD') Then  Format(CONVERT(DATETIME,getdate())-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 3,3)*-1 as numeric),'dd-MMM-yyyy') "+
						" End PROMPT_5,"+
						" Case When substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6),1,3) = 'CBD' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6) , 7,2) as numeric),'dd-MMM-yyyy') "+
						" When substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6),1,3) = 'CYM' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6), 7,2)*-1 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
						" When substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6),1,2) = 'CY' Then format(dateadd(month,cast(substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6), 5,3)*-12 as numeric),convert(datetime,cast(VV.VALUE as varchar)+'-01-'+cast(VV1.VALUE as varchar))),'MMM-yyyy') "+
						" When substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6),1,2) = 'CW' Then  Format(CONVERT(DATETIME,T2.BUSINESS_DATE)-cast(substring(ISNULL(RB.PROMPT_VALUE_6,RS.PROMPT_VALUE_6) , 6,2)*7 as numeric),'dd-MMM-yyyy') "+
						" When (substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1),1,2) = 'CD') Then  Format(CONVERT(DATETIME,getdate())-cast(substring(ISNULL(RB.PROMPT_VALUE_1,RS.PROMPT_VALUE_1) , 3,3)*-1 as numeric),'dd-MMM-yyyy') "+
						" End PROMPT_6 "+
					  " FROM RS_SCHEDULE RS JOIN VISION_VARIABLES VV ON VV.VARIABLE='CURRENT_MONTH'"+
					  " JOIN REPORT_SUITE RW ON   RS.REPORT_ID = RW.REPORT_ID  "+
					  " LEFT JOIN rs_burst_Id RB ON RS.report_id = RB.report_id AND RS.BURST_ID = RB.BURST_ID "+
					  " JOIN VISION_VARIABLES VV1 ON VV1.VARIABLE='CURRENT_YEAR', "+
					  " (select max(BUSINESS_DATE) BUSINESS_DATE from VISION_BUSINESS_DAY) T2 "+
					  " WHERE RS.SCHEDULE_STATUS = 'E' "+
					  " AND (RS.SCHEDULE_END_DATE >= GetDate() or RS.SCHEDULE_END_DATE is null) "+
					  " and (case when RS.BURST_FLAG = 'Y' then RB.NEXT_SCHEDULE_DATE else RS.NEXT_SCHEDULE_DATE end)   <= GetDate() "+
					  " ORDER BY RS.NEXT_SCHEDULE_DATE,REPORT_ID,RS_SCHEDULE_SEQ,SEQUENCE_NO ";
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
					if(rs.getString("RS_SCHEDULE_SEQ") != null)
						scheduleReportVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
					else
						scheduleReportVb.setScheduleSequenceNo("0");
					
/*					if(rs.getString("VC_REPORT_PROMPT") != null)
						scheduleReportVb.setVcPromptValue(rs.getString("VC_REPORT_PROMPT"));
					else
						scheduleReportVb.setVcPromptValue("");
					
					scheduleReportVb.setReportType(rs.getString("REPORT_TYPE"));*/
					
                    scheduleReportVb.setReportId(rs.getString("REPORT_ID"));
                    scheduleReportVb.setUserId(rs.getLong("USER_ID"));
                    scheduleReportVb.setBurstId(rs.getString("BURST_ID"));
                    scheduleReportVb.setBurstFlag(rs.getString("BURST_FLAG"));
                    scheduleReportVb.setBurstSequenceNo(rs.getInt("SEQUENCE_NO"));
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
                    if(rs.getString("PROMPT_1") != null){
                    	scheduleReportVb.setPromptValue1(rs.getString("PROMPT_1"));
                    	scheduleReportVb.setPromptValue1Desc(rs.getString("PROMPT_1"));
                    }
                    if(rs.getString("PROMPT_2") != null){
                    	scheduleReportVb.setPromptValue2(rs.getString("PROMPT_2"));
                    	scheduleReportVb.setPromptValue2Desc(rs.getString("PROMPT_2"));
                    }
                    if(rs.getString("PROMPT_3") != null){
                    	scheduleReportVb.setPromptValue3(rs.getString("PROMPT_3"));
                    	scheduleReportVb.setPromptValue3Desc(rs.getString("PROMPT_3"));
                    }
                    if(rs.getString("PROMPT_4") != null){
                    	scheduleReportVb.setPromptValue4(rs.getString("PROMPT_4"));
                    	scheduleReportVb.setPromptValue4Desc(rs.getString("PROMPT_4"));
                    }
                    if(rs.getString("PROMPT_5") != null){
                    	scheduleReportVb.setPromptValue5(rs.getString("PROMPT_5"));
                    	scheduleReportVb.setPromptValue5Desc(rs.getString("PROMPT_5"));
                    }
                    if(rs.getString("PROMPT_6") != null){
                    	scheduleReportVb.setPromptValue6(rs.getString("PROMPT_6"));
                    	scheduleReportVb.setPromptValue6Desc(rs.getString("PROMPT_6"));
                    }
                    scheduleReportVb.setBlankReportFlag(rs.getString("BLANK_REPORT_FLAG"));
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
	public int doUpdateReportScheduleOld(ScheduleReportVb vObject){
		String query = "";
		if("E".equalsIgnoreCase(vObject.getEmailStatus())){
			if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
				query = "UPDATE RS_BURST_ID SET EMAIL_STATUS = ? WHERE REPORT_ID = ? AND  USER_ID = ? AND  SEQUENCE_NO = ?";	
			}else{
				query = "UPDATE RS_SCHEDULE SET EMAIL_STATUS = ? WHERE REPORT_ID = ? AND  USER_ID = ? ";
			}
			if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
				Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId(), vObject.getSequenceNo()};
				return getJdbcTemplate().update(query,args);
			}else{
				Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId()};
				return getJdbcTemplate().update(query,args);
			}
		}else{
			if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
				if("D".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update RS_BURST_ID set  next_schedule_date = dateadd(day,1,next_schedule_date), EMAIL_STATUS = ?  where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ?) ='D' AND REPORT_ID = ? AND  USER_ID = ? AND  SEQUENCE_NO = ?";
				else if("W".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update RS_BURST_ID set  next_schedule_date = dateadd(day,7,next_schedule_date), EMAIL_STATUS = ?   where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ?) ='W' AND REPORT_ID = ? AND  USER_ID = ? AND  SEQUENCE_NO = ?";
				else if("H".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update RS_BURST_ID set  next_schedule_date = dateadd(HOUR,1,next_schedule_date), EMAIL_STATUS = ?   where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ?) ='H' AND REPORT_ID = ? AND  USER_ID = ? AND  SEQUENCE_NO = ?";
				else
					query = "Update RS_BURST_ID set next_schedule_date = next_schedule_date + " +
							"Format(last_day(next_schedule_date),'DD'), EMAIL_STATUS = ? where Schedule_Type ='M'  AND REPORT_ID = ? AND  USER_ID = ? AND  SEQUENCE_NO = ?";
			}else{
				if("D".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update rs_schedule set   next_schedule_date = dateadd(day,1,next_schedule_date), EMAIL_STATUS = ?  where Schedule_Type ='D' AND REPORT_ID = ? AND  USER_ID = ? ";
				else if("W".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update rs_schedule set  next_schedule_date = dateadd(day,7,next_schedule_date), EMAIL_STATUS = ?   where Schedule_Type ='W' AND REPORT_ID = ? AND  USER_ID = ? ";
				else if("H".equalsIgnoreCase(vObject.getScheduleType()))
					query = "Update rs_schedule set  next_schedule_date = dateadd(HOUR,1,next_schedule_date), EMAIL_STATUS = ?   where Schedule_Type ='H' AND REPORT_ID = ? AND  USER_ID = ? ";
				else
					query = "Update rs_schedule set next_schedule_date = next_schedule_date + " +
							"Format(last_day(next_schedule_date),'DD'), EMAIL_STATUS = ? where Schedule_Type ='M'  AND REPORT_ID = ? AND  USER_ID = ? ";
			}
			if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
				Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId(), vObject.getReportId(), vObject.getUserId(), vObject.getSequenceNo()};
				return getJdbcTemplate().update(query,args);
			}else{
				Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId()};
				return getJdbcTemplate().update(query,args);
			}
		}
	}
	public int doUpdateReportSchedule(ScheduleReportVb vObject, boolean rsBurst) {
		String query = "";
		if(rsBurst == true){
			if("D".equalsIgnoreCase(vObject.getScheduleType()))
				query = "Update RS_SCHEDULE set  next_schedule_date = next_schedule_date + 1 "
						+ "where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) ='D' "
						+ "AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";
			else if("W".equalsIgnoreCase(vObject.getScheduleType()))
				query = "Update RS_SCHEDULE set  next_schedule_date = next_schedule_date + 7 "
						+ "where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) ='W' "
						+ "AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";
			else if("H".equalsIgnoreCase(vObject.getScheduleType()))
			query = "Update RS_SCHEDULE set  next_schedule_date = next_schedule_date + 1/24 "
					+ "where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) ='H' "
					+ "AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";			
			else  if("M".equalsIgnoreCase(vObject.getScheduleType()))
				query = "Update RS_SCHEDULE set next_schedule_date = next_schedule_date + " +
						"DAY(EOMONTH(next_schedule_date)) where (select Schedule_Type from RS_SCHEDULE  where REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND RS_SCHEDULE_SEQ= ? ) = 'M'  AND REPORT_ID = ? AND  USER_ID = ? AND BURST_ID = ? AND  RS_SCHEDULE_SEQ = ?";
			
			Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getBurstId(), vObject.getBurstSequenceNo(), 
					vObject.getReportId(), vObject.getUserId(), vObject.getBurstId(), vObject.getBurstSequenceNo()};
			return getJdbcTemplate().update(query,args);
		}else{
			if("E".equalsIgnoreCase(vObject.getEmailStatus())){
				if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
					query = "UPDATE RS_BURST_ID SET EMAIL_STATUS = ? WHERE REPORT_ID = ? AND  BURST_ID = ? AND  SEQUENCE_NO = ?";	
				}else{
					query = "UPDATE RS_SCHEDULE SET EMAIL_STATUS = ? WHERE REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";	
				}
				if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
					Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getBurstId(), vObject.getBurstSequenceNo()};
					return getJdbcTemplate().update(query,args);
				}else{
					Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
					return getJdbcTemplate().update(query,args);
				}			
			}else{
				if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
					if("D".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update RS_BURST_ID set  EMAIL_STATUS = ?  where   REPORT_ID = ? AND  BURST_ID = ? AND  SEQUENCE_NO = ?";
					else if("W".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update RS_BURST_ID set   EMAIL_STATUS = ?  where  REPORT_ID = ? AND  BURST_ID = ? AND  SEQUENCE_NO = ?";
					else if("H".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update RS_BURST_ID set   EMAIL_STATUS = ?   where   REPORT_ID = ? AND  BURST_ID = ? AND  SEQUENCE_NO = ?";
					else  if("M".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update RS_BURST_ID Set EMAIL_STATUS = ? where  REPORT_ID = ? AND  BURST_ID = ? AND  SEQUENCE_NO = ?";
					else if("A".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update RS_BURST_ID Set EMAIL_STATUS = ? where  REPORT_ID = ? AND  BURST_ID = ? AND  SEQUENCE_NO = ?";
				}else{
					if("D".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update rs_schedule set  next_schedule_date = dateadd(day,1,next_schedule_date), EMAIL_STATUS = ?  where Schedule_Type ='D' AND REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";
					else if("W".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update rs_schedule set  next_schedule_date = dateadd(day,7,next_schedule_date), EMAIL_STATUS = ?   where Schedule_Type ='W' AND REPORT_ID = ? AND  USER_ID = ?  AND RS_SCHEDULE_SEQ = ?";
					else if("H".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update rs_schedule set  next_schedule_date = dateadd(HOUR,1,next_schedule_date), EMAIL_STATUS = ?  where Schedule_Type ='H' AND REPORT_ID = ? AND  USER_ID = ?  AND RS_SCHEDULE_SEQ = ?";
					else if("M".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update rs_schedule set next_schedule_date = next_schedule_date + " +
								"DAY(EOMONTH(next_schedule_date)), EMAIL_STATUS = ? where Schedule_Type ='M'  AND REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
					else if("A".equalsIgnoreCase(vObject.getScheduleType()))
						query = "Update rs_schedule set  EMAIL_STATUS = ?  where Schedule_Type ='A' AND REPORT_ID = ? AND  USER_ID = ? AND RS_SCHEDULE_SEQ = ? ";
					
				 }
				if(ValidationUtil.isValid(vObject.getBurstFlag()) && "Y".equalsIgnoreCase(vObject.getBurstFlag())){
					Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getBurstId(), vObject.getBurstSequenceNo()};
					return getJdbcTemplate().update(query,args);
				}else{
					Object[] args = {vObject.getEmailStatus(), vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
					return getJdbcTemplate().update(query,args);
				}			
			 }
		  }
	   }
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
	public List<ReportsWriterVb> getReportSuiteDataByForScjedule(String drillDownReportId){
		String query = new String("SELECT REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, REPORT_CATEGORY_AT, REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY, " +
				"LABEL_ROW_COUNT, LABEL_COL_COUNT, REP_PROCEDURE, FILTER_STRING, " +
				"PROMPT_ID_1, PROMPT_ID_2, PROMPT_ID_3, PROMPT_ID_4, PROMPT_ID_5, PROMPT_ID_6, ORIENTATION, RS_STATUS_NT, RS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, " +
				"RECORD_INDICATOR, REPORT_TYPE, DISPLAY_TYPE, DD_FLAG, DD_REPORT_ID, SCALLING_FACTOR, BURST_FLAG " +
				"FROM REPORT_SUITE WHERE REPORT_ID = '"+drillDownReportId+"'");
		try
		{
			
			return getJdbcTemplate().query(query, getMapperReportWriter());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public PromptTreeVb callProcToPopulateReportDataForReportSchedule(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,long intCurrentUserId){
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			if(!ValidationUtil.isValid(reportsWriterVb.getProcedure1())){
				strErrorDesc = "Invalid Procedure in Report Writer table for report Id["+reportsWriterVb.getReportId()+"].";
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
			String scalingFactor = "1";
			if(ValidationUtil.isValid(reportsWriterVb.getScalingFactor()))
				scalingFactor = reportsWriterVb.getScalingFactor().replaceAll(",", "");
			String[] promptValues = new String[8];
			if(prompts != null && !prompts.isEmpty()){
				//Set space for the prompts where the no Prompts are available
				for(int i = prompts.size(); i<8;i++){
					promptValues[i] = "";
				}
				for(int i =0; i< prompts.size() ;i++){
					PromptIdsVb promptIdsVb = prompts.get(i);
					if(!ValidationUtil.isValid(promptIdsVb.getSelectedValue1()) || !ValidationUtil.isValid(promptIdsVb.getSelectedValue1().getField1()))
						promptValues[i] =  "";
					else
						promptValues[i] =  promptIdsVb.getSelectedValue1().getField1();
					if("RANGE".equalsIgnoreCase(promptIdsVb.getPromptType())){
						if(!ValidationUtil.isValid(promptIdsVb.getSelectedValue2()) || !ValidationUtil.isValid(promptIdsVb.getSelectedValue2().getField1()))
							promptValues[i] = new String(promptValues[i] + " - ");
						else
							promptValues[i] = new String(promptValues[i] + " - " +promptIdsVb.getSelectedValue2().getField1());
					}
				}
			}else{
				for(int i = 0; i<8;i++){
					promptValues[i] = "";
				}
			}
			
			String sessionId = "";
			//For the dash boards the session id will be set by the caller.
			if(ValidationUtil.isValid(reportsWriterVb.getSessionId())){
				sessionId = reportsWriterVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis()); 
			}
			con = getConnection();
			cs = con.prepareCall("{call "+reportsWriterVb.getProcedure1()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, sessionId);//Session Id
	        cs.setString(3, reportsWriterVb.getReportId());//Session Id
        	cs.setString(4, scalingFactor);//P_Scaling_Factor
        	cs.setString(5, promptValues[0]);//P_Prompt_Value_1
        	cs.setString(6, promptValues[1]);//P_Prompt_Value_2
        	cs.setString(7, promptValues[2]);//P_Prompt_Value_3
        	cs.setString(8, promptValues[3]);//P_Prompt_Value_4
        	cs.setString(9, promptValues[4]);//P_Prompt_Value_5
        	cs.setString(10, promptValues[5]);//P_Prompt_Value_5
        	cs.setString(11, promptValues[6]);//Level 2
        	cs.setString(12, promptValues[7]);//Level 3
	        cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Error Message
			//ResultSet rs = cs.executeQuery();
	        cs.execute();
			promptTreeVb.setSessionId(sessionId);
			promptTreeVb.setReportId(reportsWriterVb.getReportId());
            promptTreeVb.setStatus(cs.getString(13));
            promptTreeVb.setErrorMessage(cs.getString(14));
            cs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	return promptTreeVb;
	}
	public List<ReportsWriterVb> getReportSuiteDataBySchedule(String reportId){
		String query = new String("SELECT REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, REPORT_CATEGORY_AT, REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY, " +
				"LABEL_ROW_COUNT, LABEL_COL_COUNT, REP_PROCEDURE, FILTER_STRING, " +
				"PROMPT_ID_1, PROMPT_ID_2, PROMPT_ID_3, PROMPT_ID_4, PROMPT_ID_5, PROMPT_ID_6, ORIENTATION, RS_STATUS_NT, RS_STATUS, " +
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, " +
				"RECORD_INDICATOR, REPORT_TYPE, DISPLAY_TYPE, DD_FLAG, DD_REPORT_ID, SCALLING_FACTOR, BURST_FLAG " +
				"FROM REPORT_SUITE WHERE REPORT_ID = '"+reportId+"'");
		try
		{
			
			return getJdbcTemplate().query(query, getMapperReportWriter());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public List<ColumnHeadersVb> getColumnHeadersForSchedule(PromptTreeVb promptTree) {
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, LABEL_ROW_NUM, LABEL_COL_NUM, CAPTION, COLUMN_WIDTH, COL_TYPE " +
				"FROM COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SESSION_ID=? ORDER BY 3,4");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			return getJdbcTemplate().query(query, params, getColumnHeadersMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public List<ReportStgVb> getReportsStgDataForSchedule(PromptTreeVb promptTree) {
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, CAPTION_COLUMN_1, CAPTION_COLUMN_2, CAPTION_COLUMN_3, DATA_COLUMN_1, DATA_COLUMN_2, " +
				"DATA_COLUMN_3, DATA_COLUMN_4, DATA_COLUMN_5, DATA_COLUMN_6, DATA_COLUMN_7, DATA_COLUMN_8, DATA_COLUMN_9, DATA_COLUMN_10, DATA_COLUMN_11, " +
				"DATA_COLUMN_12, DATA_COLUMN_13, DATA_COLUMN_14, DATA_COLUMN_15, DATA_COLUMN_16, DATA_COLUMN_17, DATA_COLUMN_18, DATA_COLUMN_19, " +
				"DATA_COLUMN_20, DATA_COLUMN_21, DATA_COLUMN_22, DATA_COLUMN_23, DATA_COLUMN_24, DATA_COLUMN_25, DATA_COLUMN_26, DATA_COLUMN_27, " +
				"DATA_COLUMN_28, DATA_COLUMN_29, DATA_COLUMN_30, DATA_COLUMN_31, DATA_COLUMN_32, DATA_COLUMN_33, DATA_COLUMN_34, DATA_COLUMN_35, " +
				"DATA_COLUMN_36, DATA_COLUMN_37, DATA_COLUMN_38, DATA_COLUMN_39, DATA_COLUMN_40, FORMAT_TYPE, DD_KEY_ID " +
				"FROM REPORTS_STG WHERE REPORT_ID = ? AND SESSION_ID=? ORDER BY SORT_FIELD");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			return getJdbcTemplate().query(query, params, getReportsStgMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public PromptTreeVb callProcToPopulateListReportDataForSchedule(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,long intCurrentUserId) {
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			if(!ValidationUtil.isValid(reportsWriterVb.getProcedure1())){
				strErrorDesc = "Invalid Procedure in Report Writer table for report Id["+reportsWriterVb.getReportId()+"].";
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
			String scalingFactor = "1";
			if(ValidationUtil.isValid(reportsWriterVb.getScalingFactor()))
				scalingFactor = reportsWriterVb.getScalingFactor().replaceAll(",", "");
			String[] promptValues = new String[8];
			if(prompts != null && !prompts.isEmpty()){
				//Set space for the prompts where the no Prompts are available
				for(int i = prompts.size(); i<8;i++){
					promptValues[i] = "";
				}
				for(int i =0; i< prompts.size() ;i++){
					PromptIdsVb promptIdsVb = prompts.get(i);
					if(!ValidationUtil.isValid(promptIdsVb.getSelectedValue1()) || !ValidationUtil.isValid(promptIdsVb.getSelectedValue1().getField1()))
						promptValues[i] =  "";
					else
						promptValues[i] =  promptIdsVb.getSelectedValue1().getField1();
					if("RANGE".equalsIgnoreCase(promptIdsVb.getPromptType())){
						if(!ValidationUtil.isValid(promptIdsVb.getSelectedValue2()) || !ValidationUtil.isValid(promptIdsVb.getSelectedValue2().getField1()))
							promptValues[i] = new String(promptValues[i] + " - ");
						else
							promptValues[i] = new String(promptValues[i] + " - " +promptIdsVb.getSelectedValue2().getField1());
					}
				}
			}else{
				for(int i = 0; i<8;i++){
					promptValues[i] = "";
				}
			}
			
			String sessionId = "";
			//For the dash boards the session id will be set by the caller.
			if(ValidationUtil.isValid(reportsWriterVb.getSessionId())){
				sessionId = reportsWriterVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis());
			}
			con = getConnection();
			cs = con.prepareCall("{call "+reportsWriterVb.getProcedure1()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, sessionId);//Session Id
	        cs.setString(3, reportsWriterVb.getReportId());//Session Id
        	cs.setString(4, scalingFactor);//P_Scaling_Factor
        	cs.setString(5, promptValues[0]);//P_Prompt_Value_1
        	cs.setString(6, promptValues[1]);//P_Prompt_Value_2
        	cs.setString(7, promptValues[2]);//P_Prompt_Value_3
        	cs.setString(8, promptValues[3]);//P_Prompt_Value_4
        	cs.setString(9, promptValues[4]);//P_Prompt_Value_5
        	cs.setString(10, promptValues[5]);//P_Prompt_Value_6
        	cs.setString(11, promptValues[6]);//P_Prompt_Value_7
        	cs.setString(12, promptValues[7]);//P_Prompt_Value_8
        	cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Table Name
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(15, java.sql.Types.VARCHAR); //Error Message
			//ResultSet rs = cs.executeQuery();
	        cs.execute();
			promptTreeVb.setSessionId(sessionId);
			promptTreeVb.setReportId(reportsWriterVb.getReportId());
			promptTreeVb.setTableName(cs.getString(13));
            promptTreeVb.setStatus(cs.getString(14));
            promptTreeVb.setErrorMessage(cs.getString(15));
		    //rs.close();
            cs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb;
	}
	public List<PromptIdsVb> getQueryForPromptsForReportSchedule(String string) {
		int intKeyFieldsCount = 1;
		String query = new String("SELECT PROMPT_ID, PROMPT_DESC, PROMPT_STRING, PROMPT_SCRIPT, PROMPT_TYPE_AT, PROMPT_TYPE, " +
				"DEPENDENT_PROMPT_ID, PROMPT_STATUS_NT, PROMPT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " +
				"RECORD_INDICATOR_NT, RECORD_INDICATOR, SORT_STRING FROM PROMPT_IDS WHERE PROMPT_ID = ?");
		try{
			Object params[] = new Object[intKeyFieldsCount];
			params[0] = string;
			return getJdbcTemplate().query(query, params, getPromptIdsMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public String getListReportDataForScheduleAsXMLString(PromptTreeVb promptTree, final List<ColumnHeadersVb> columnHeaders, long min, long max) {
		String query = "";
		try{
			query = "SELECT COUNT(1) FROM "+promptTree.getTableName();
			if(promptTree.getTotalRows() == 0){
				promptTree.setTotalRows(getJdbcTemplate().queryForInt(query));
			}
			query = "SELECT T1.* FROM "+promptTree.getTableName()+" T1  " +
					" WHERE SORT_FIELD <="+max+" AND SORT_FIELD >"+min +" ORDER BY SORT_FIELD";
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
	public void callProcToCleanUpTables(ReportsWriterVb vObj) {
		Connection con = null;
		CallableStatement cs =  null;
		try{
			con = getConnection();
			cs = con.prepareCall("{call PR_RS_CLEANUP(?, ?, ?, ?, ?)}");
	        cs.setString(1, String.valueOf(intCurrentUserId));//Report Id
	        cs.setString(2, vObj.getSessionId());//Group Report Id
	        cs.setString(3, vObj.getReportId());//Group Report Id
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR);//Chart type list
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
			//ResultSet rs = cs.executeQuery();
	        cs.execute();
			vObj.setErrorStatus(cs.getString(4));
			vObj.setErrorMessage(cs.getString(5));
		    //rs.close();
			cs.close();
		    if("-1".equalsIgnoreCase(vObj.getErrorStatus())){
		    	strErrorDesc = vObj.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(ScheduleReportVb vObject) throws RuntimeCustomException {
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
		collTemp = selectApprovedRecord(vObject);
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
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(ScheduleReportVb vObject) throws RuntimeCustomException  {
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
		collTemp = selectApprovedRecord(vObject);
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
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public List<ColumnHeadersVb> getColumnHeaders(PromptTreeVb promptTree) {
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, LABEL_ROW_NUM, LABEL_COL_NUM, CAPTION, COLUMN_WIDTH, COL_TYPE " +
				"FROM COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SESSION_ID=? ORDER BY 3,4");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			return getJdbcTemplate().query(query, params, getColumnHeadersMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public String getListReportDataForExportAsXMLString(PromptTreeVb promptTree, final List<ColumnHeadersVb> columnHeaders, long min, long max) {
		String query = "";
		try{
			query = "SELECT T1.* FROM "+promptTree.getTableName()+" T1  "+
			" WHERE SORT_FIELD <="+max+" AND SORT_FIELD >"+min +" ORDER BY SORT_FIELD";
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
	public void fetchMakerVerifierNames(ReportsWriterVb object){
		String sql = " select USER_NAME FROM VISION_USERS where VISION_ID = ?";
		ArrayList<String> lLocaList = new ArrayList<String>(1);
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("USER_NAME"));
			}
		};
		if(object.getMaker() >0){
			Object[] args = {object.getMaker()};
			lLocaList = (ArrayList<String>) getJdbcTemplate().query(sql, args, mapper);
			if(lLocaList == null || lLocaList.isEmpty()){
				object.setMakerName("");
			}else{
				object.setMakerName(lLocaList.get(0));
			}
			
		}
		if(object.getVerifier() > 0){
			Object[] args = {object.getVerifier()};
			lLocaList = (ArrayList<String>) getJdbcTemplate().query(sql, args, mapper);
			if(lLocaList == null || lLocaList.isEmpty()){
				object.setVerifierName("");
			}else{
				object.setVerifierName(lLocaList.get(0));
			}
		}
	}
	public List<ReportsWriterVb> getSubReportsForReport(ReportsWriterVb reportsWriterVb) {
		final int intKeyFieldsCount = 1;
		String query = new String("SELECT RS.REPORT_ID, RS.REPORT_DESCRIPTION, RS.REPORT_TITLE, RS.REPORT_CATEGORY_AT, RS.REPORT_CATEGORY, RS.SUB_CATEGORY_AT, " +
				"RS.SUB_CATEGORY, RS.LABEL_ROW_COUNT, RS.LABEL_COL_COUNT, RS.REP_PROCEDURE, RS.FILTER_STRING, " +
				"RS.PROMPT_ID_1, RS.PROMPT_ID_2, RS.PROMPT_ID_3, RS.PROMPT_ID_4, RS.PROMPT_ID_5, RS.PROMPT_ID_6, RS.ORIENTATION, " +
				"RS.RS_STATUS_NT, RS.RS_STATUS, RS.MAKER, RS.VERIFIER, RS.INTERNAL_STATUS, RS.DATE_LAST_MODIFIED, RS.DATE_CREATION, RS.RECORD_INDICATOR_NT, " +
				"RS.RECORD_INDICATOR, RS.REPORT_TYPE, RS.DISPLAY_TYPE, RS.DD_FLAG, RS.DD_REPORT_ID, RS.SCALLING_FACTOR, RS.TEMPLATE_NAME, BURST_FLAG " +
				"FROM REPORT_SUITE RS JOIN RS_DASHBOARDS RSD on RSD.REPORT_ID=RS.REPORT_ID WHERE RSD.GROUP_REPORT_ID = ? ORDER BY RSD.DISPLAY_ORDER");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportsWriterVb.getReportId();
		try
		{
			return getJdbcTemplate().query(query, params, getMapper1());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? " query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
				reporterWriterVb.setReportId(rs.getString("REPORT_ID"));
				reporterWriterVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				reporterWriterVb.setReportTitle(rs.getString("REPORT_TITLE"));
				reporterWriterVb.setReportCategoryAt(rs.getString("REPORT_CATEGORY_AT"));
				reporterWriterVb.setReportCategory(rs.getString("REPORT_CATEGORY"));
				reporterWriterVb.setSubCategoryAt(rs.getString("SUB_CATEGORY_AT"));
				reporterWriterVb.setSubCategory(rs.getString("SUB_CATEGORY"));
				reporterWriterVb.setLabelRowCount(rs.getInt("LABEL_ROW_COUNT"));
				reporterWriterVb.setLabelColCount(rs.getInt("LABEL_COL_COUNT"));
				reporterWriterVb.setProcedure1(rs.getString("REP_PROCEDURE"));
				reporterWriterVb.setFilterString(rs.getString("FILTER_STRING"));
				reporterWriterVb.setPromptId1(rs.getString("PROMPT_ID_1"));
				reporterWriterVb.setPromptId2(rs.getString("PROMPT_ID_2"));
				reporterWriterVb.setPromptId3(rs.getString("PROMPT_ID_3"));
				reporterWriterVb.setPromptId4(rs.getString("PROMPT_ID_4"));
				reporterWriterVb.setPromptId5(rs.getString("PROMPT_ID_5"));
				reporterWriterVb.setPromptId5(rs.getString("PROMPT_ID_6"));
				reporterWriterVb.setOrientation(rs.getString("ORIENTATION"));
				reporterWriterVb.setRwStatusNt(rs.getInt("RS_STATUS_NT"));
				reporterWriterVb.setRwStatus(rs.getInt("RS_STATUS"));
				reporterWriterVb.setMaker(rs.getLong("MAKER"));
				reporterWriterVb.setVerifier(rs.getLong("VERIFIER"));
				reporterWriterVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				reporterWriterVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				reporterWriterVb.setDateCreation(rs.getString("DATE_CREATION"));
				reporterWriterVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				reporterWriterVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				reporterWriterVb.setReportType(rs.getString("REPORT_TYPE"));
				reporterWriterVb.setDisplayType(rs.getString("DISPLAY_TYPE"));
				reporterWriterVb.setDrillDownId(rs.getString("DD_REPORT_ID"));
				if("Y".equalsIgnoreCase(rs.getString("DD_FLAG")))
					reporterWriterVb.setDrillFlag(true);
				reporterWriterVb.setScalingFactor(rs.getString("SCALLING_FACTOR"));
				reporterWriterVb.setBurstFlag(rs.getString("BURST_FLAG"));
				return reporterWriterVb;
			}
		};
		return mapper;
	}	
	public RsDashboardVb getDashboard(ReportsWriterVb parentReportsWriterVb, ReportsWriterVb reportsWriterVb) {
		final int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, GROUP_REPORT_ID, DISPLAY_ORDER, DOUBLE_WIDTH_FLAG, DEFAULT_CHART_TYPE_NT,"+
				"DEFAULT_CHART_TYPE, "+"MC_FLAG, AXIS_X, AXIS_Y, AXIS_Z, RSD_STATUS_NT, RSD_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
				"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION FROM RS_DASHBOARDS RSD WHERE RSD.GROUP_REPORT_ID = ? " +
				"AND RSD.REPORT_ID = ? ORDER BY RSD.DISPLAY_ORDER");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = parentReportsWriterVb.getReportId();
		params[1] = reportsWriterVb.getReportId();
		try
		{
			return (RsDashboardVb) getJdbcTemplate().queryForObject(query, params, getRSDMapper());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}		
	private RowMapper getRSDMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(java.sql.ResultSet rs, int rowNum) throws SQLException {
				RsDashboardVb rsDashboardVb = new RsDashboardVb();
				rsDashboardVb.setReportId(rs.getString("REPORT_ID"));
				rsDashboardVb.setGroupReportId(rs.getString("GROUP_REPORT_ID"));
				rsDashboardVb.setDisplayOrder(rs.getLong("DISPLAY_ORDER"));
				rsDashboardVb.setDoubleWidthFlag(rs.getString("DOUBLE_WIDTH_FLAG"));
				rsDashboardVb.setDefaultChartTypeNt(rs.getInt("DEFAULT_CHART_TYPE_NT"));
				rsDashboardVb.setDefaultChartType(rs.getInt("DEFAULT_CHART_TYPE"));
				rsDashboardVb.setMcFlag(rs.getString("MC_FLAG"));
				rsDashboardVb.setAxisX(rs.getString("AXIS_X"));
				rsDashboardVb.setAxisY(rs.getString("AXIS_Y"));
				rsDashboardVb.setAxisZ(rs.getString("AXIS_Z"));
				rsDashboardVb.setRsdStatusNt(rs.getInt("RSD_STATUS_NT"));
				rsDashboardVb.setRsdStatus(rs.getInt("RSD_STATUS"));
				rsDashboardVb.setMaker(rs.getLong("MAKER"));
				rsDashboardVb.setVerifier(rs.getLong("VERIFIER"));
				rsDashboardVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				rsDashboardVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				rsDashboardVb.setDateCreation(rs.getString("DATE_CREATION"));
				rsDashboardVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				rsDashboardVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return rsDashboardVb;
			}
		};
		return mapper;
	}		
	public PromptTreeVb callProcToPopulateReportData(ReportsWriterVb reportsWriterVb, List<PromptIdsVb> prompts,String intCurrentUserId){
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			if(!ValidationUtil.isValid(reportsWriterVb.getProcedure1())){
				strErrorDesc = "Invalid Procedure in Report Writer table for report Id["+reportsWriterVb.getReportId()+"].";
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
			String scalingFactor = "1";
			if(ValidationUtil.isValid(reportsWriterVb.getScalingFactor()))
				scalingFactor = reportsWriterVb.getScalingFactor().replaceAll(",", "");
			String[] promptValues = new String[8];
			if(prompts != null && !prompts.isEmpty()){
				//Set space for the prompts where the no Prompts are available
				for(int i = prompts.size(); i<8;i++){
					promptValues[i] = "";
				}
				for(int i =0; i< prompts.size() ;i++){
					PromptIdsVb promptIdsVb = prompts.get(i);
					if(!ValidationUtil.isValid(promptIdsVb.getSelectedValue1()) || !ValidationUtil.isValid(promptIdsVb.getSelectedValue1().getField1()))
						promptValues[i] =  "";
					else
						promptValues[i] =  promptIdsVb.getSelectedValue1().getField1();
					if("RANGE".equalsIgnoreCase(promptIdsVb.getPromptType())){
						if(!ValidationUtil.isValid(promptIdsVb.getSelectedValue2()) || !ValidationUtil.isValid(promptIdsVb.getSelectedValue2().getField1()))
							promptValues[i] = new String(promptValues[i] + " - ");
						else
							promptValues[i] = new String(promptValues[i] + " - " +promptIdsVb.getSelectedValue2().getField1());
					}
				}
			}else{
				for(int i = 0; i<8;i++){
					promptValues[i] = "";
				}
			}
			
			String sessionId = "";
			//For the dash boards the session id will be set by the caller.
			if(ValidationUtil.isValid(reportsWriterVb.getSessionId())){
				sessionId = reportsWriterVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis()); 
			}
			con = getConnection();
			cs = con.prepareCall("{call "+reportsWriterVb.getProcedure1()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
			cs.setString(1, intCurrentUserId);//VisionId
	        cs.setString(2, sessionId);//Session Id
	        cs.setString(3, reportsWriterVb.getReportId());//Report Id
        	cs.setString(4, scalingFactor);//P_Scaling_Factor
        	cs.setString(5, promptValues[0]);//P_Prompt_Value_1
        	cs.setString(6, promptValues[1]);//P_Prompt_Value_2
        	cs.setString(7, promptValues[2]);//P_Prompt_Value_3
        	cs.setString(8, promptValues[3]);//P_Prompt_Value_4
        	cs.setString(9, promptValues[4]);//P_Prompt_Value_5
        	cs.setString(10, promptValues[5]);//P_Prompt_Value_6
        	cs.setString(11, promptValues[6]);//P_Prompt_Value_7
        	cs.setString(12, promptValues[7]);//P_Prompt_Value_8
	        cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			promptTreeVb.setSessionId(sessionId);
			promptTreeVb.setReportId(reportsWriterVb.getReportId());
            promptTreeVb.setStatus(cs.getString(13));
            promptTreeVb.setErrorMessage(cs.getString(14));
		    rs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb;
	}
	
	public List<ReportStgVb> getReportsStgData(PromptTreeVb promptTree) {
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, CAPTION_COLUMN_1, CAPTION_COLUMN_2, CAPTION_COLUMN_3, DATA_COLUMN_1, DATA_COLUMN_2, " +
				"DATA_COLUMN_3, DATA_COLUMN_4, DATA_COLUMN_5, DATA_COLUMN_6, DATA_COLUMN_7, DATA_COLUMN_8, DATA_COLUMN_9, DATA_COLUMN_10, DATA_COLUMN_11, " +
				"DATA_COLUMN_12, DATA_COLUMN_13, DATA_COLUMN_14, DATA_COLUMN_15, DATA_COLUMN_16, DATA_COLUMN_17, DATA_COLUMN_18, DATA_COLUMN_19, " +
				"DATA_COLUMN_20, DATA_COLUMN_21, DATA_COLUMN_22, DATA_COLUMN_23, DATA_COLUMN_24, DATA_COLUMN_25, DATA_COLUMN_26, DATA_COLUMN_27, " +
				"DATA_COLUMN_28, DATA_COLUMN_29, DATA_COLUMN_30, DATA_COLUMN_31, DATA_COLUMN_32, DATA_COLUMN_33, DATA_COLUMN_34, DATA_COLUMN_35, " +
				"DATA_COLUMN_36, DATA_COLUMN_37, DATA_COLUMN_38, DATA_COLUMN_39, DATA_COLUMN_40, FORMAT_TYPE, DD_KEY_ID " +
				"FROM REPORTS_STG WHERE REPORT_ID = ? AND SESSION_ID=? ORDER BY SORT_FIELD");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			return getJdbcTemplate().query(query, params, getReportsStgMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public String callProcToPopulateChartTypes(ReportsWriterVb reportsWriterVb) {
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			String sessionId = "";
			//For the dash boards the session id will be set by the caller.
			if(ValidationUtil.isValid(reportsWriterVb.getSessionId())){
				sessionId = reportsWriterVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis()); 
			}
			con = getConnection();
			cs = con.prepareCall("{call PR_RS_GET_CHART_TYPES(?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, reportsWriterVb.getReportId());//Report Id
	        cs.setString(2, reportsWriterVb.getDashboards().getGroupReportId());//Group Report Id
	        cs.setString(3, sessionId);//Session Id
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR);//Chart type list
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			promptTreeVb.setField6(cs.getString(4));
            promptTreeVb.setStatus(cs.getString(5));
            promptTreeVb.setErrorMessage(cs.getString(6));
		    rs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb.getField6();
	}
	public List<RsChartsVb> getChartTypes(String chartIds) {
		String query = new String("SELECT RSC.CHART_TYPE_NT,RSC.CHART_TYPE,RSC.CATEGORY_A,RSC.CATEGORY_B,RSC.CATEGORY_C,"+
				"RSC.CATEGORY_D,RSC.MC_FLAG,RSC.RSD_STATUS_NT,RSC.RSD_STATUS,RSC.RECORD_INDICATOR_NT,"+
				"RSC.RECORD_INDICATOR,RSC.MAKER,RSC.VERIFIER,RSC.INTERNAL_STATUS,RSC.DATE_LAST_MODIFIED,RSC.DATE_CREATION, " +
				"NST.NUM_SUBTAB_DESCRIPTION FROM RS_CHARTS RSC " +
				"JOIN NUM_SUB_TAB NST ON NUM_TAB=CHART_TYPE_NT AND NUM_SUB_TAB=CHART_TYPE " +
				"WHERE CHART_TYPE IN ("+chartIds+") AND NUM_SUBTAB_STATUS = 0 order by CHART_TYPE");
		try
		{
			return getJdbcTemplate().query(query,getRSChartsMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	private RowMapper getRSChartsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(java.sql.ResultSet rs, int rowNum) throws SQLException {
				RsChartsVb rsChartsVb = new RsChartsVb();
				rsChartsVb.setChartTypeNt(rs.getInt("CHART_TYPE_NT"));
				rsChartsVb.setChartType(rs.getInt("CHART_TYPE"));
				rsChartsVb.setCategoryA(rs.getString("CATEGORY_A"));
				rsChartsVb.setCategoryB(rs.getString("CATEGORY_B"));
				rsChartsVb.setCategoryC(rs.getString("CATEGORY_C"));
				rsChartsVb.setCategoryD(rs.getString("CATEGORY_D"));
				rsChartsVb.setChartTypeNt(rs.getInt("CHART_TYPE_NT"));
				rsChartsVb.setChartType(rs.getInt("CHART_TYPE"));
				rsChartsVb.setMcFlag(rs.getString("MC_FLAG"));
				rsChartsVb.setRsdStatusNt(rs.getInt("RSD_STATUS_NT"));
				rsChartsVb.setRsdStatus(rs.getInt("RSD_STATUS"));
				rsChartsVb.setMaker(rs.getLong("MAKER"));
				rsChartsVb.setVerifier(rs.getLong("VERIFIER"));
				rsChartsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				rsChartsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				rsChartsVb.setDateCreation(rs.getString("DATE_CREATION"));
				rsChartsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				rsChartsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				rsChartsVb.setChartTypeDesc(rs.getString("NUM_SUBTAB_DESCRIPTION"));
				return rsChartsVb;
			}
		};
		return mapper;
	}
	public List<ScheduleReportVb> getQueryResultsForAudit(ScheduleReportVb dObj, int intStatus){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("select REPORT_ID, USER_ID, SCHEDULE_TYPE, Format(convert(datetime,TAppr.SCHEDULE_START_DATE), 'ddMMyyyy HH:mm:ss') SCHEDULE_START_DATE,  "+
				 "Format(TAppr.SCHEDULE_END_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_END_DATE,  "+
				 "FORMAT_TYPE, EMAIL_TO, EMAIL_CC, SCHEDULE_STATUS, PROMPT_VALUE_1, PROMPT_VALUE_2, PROMPT_VALUE_3,  "+
				 "PROMPT_VALUE_4, PROMPT_VALUE_5, PROMPT_VALUE_6, EMAIL_STATUS, RS_SCHEDULE_STATUS_NT, RS_SCHEDULE_STATUS,  "+
				 "MAKER, VERIFIER, NUMERICERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION,  "+
				 "RECORD_INDICATOR_NT, RECORD_INDICATOR, SCALLING_FACTOR, PROMPT_VALUE_1_DESC, PROMPT_VALUE_2_DESC,  "+
				 "PROMPT_VALUE_3_DESC , PROMPT_VALUE_4_DESC, PROMPT_VALUE_5_DESC, PROMPT_VALUE_6_DESC, BURST_FLAG  "+
				 "From RS_SCHEDULE TAppr "+
				 "Where REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_SEQ = ? ");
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
	public int doUpdateErrorCount(ScheduleReportVb vObject){
		String query = "Update RS_SCHEDULE set ERROR_COUNT = (select Max(case when ERROR_COUNT is null then 0 else ERROR_COUNT end)+1 from RS_SCHEDULE Where REPORT_ID = ? AND USER_ID = ?) Where REPORT_ID = ? AND USER_ID = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getReportId(), vObject.getUserId()};
		return getJdbcTemplate().update(query,args);
	}
	public int getErrorCount(ScheduleReportVb vObject){
		String query = "select ERROR_COUNT from RS_SCHEDULE Where REPORT_ID = ? AND USER_ID = ? and RS_SCHEDULE_SEQ = ? ";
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
	public int InsetAuditTrialData(ScheduleReportVb scheduleReportVb, boolean defaultErrorCnt){
		scheduleReportVb.setRefrenceId(CommonUtils.getReferenceNo());
		scheduleReportVb.setReportType("R");
		scheduleReportVb.setRunType("S");
		if(!ValidationUtil.isValid(scheduleReportVb.getScallingFactor()))
			scheduleReportVb.setScallingFactor("1");
		
		int intValue = insetAuditTrailReportData(scheduleReportVb);
		
		if(defaultErrorCnt)
			doUpdateErrorCountToDefault(scheduleReportVb);
		
		return intValue;
	}
	public int doUpdateErrorCountToDefault(ScheduleReportVb vObject){
		String query = "Update RS_SCHEDULE set ERROR_COUNT = 0 Where REPORT_ID = ? AND USER_ID = ?";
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
	public void setPdfWidhtAndHeight(ReportsWriterVb reportsWriterVb){
		setServiceDefaults();
		final int intKeyFieldsCount = 1;
		String query = new String("SELECT PDF_WIDTH, PDF_HEIGHT FROM REPORT_SUITE WHERE REPORT_ID = ? ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportsWriterVb.getReportId();
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
					reporterWriterVb.setPdfWidth(rs.getInt("PDF_WIDTH"));
					reporterWriterVb.setPdfHeight(rs.getInt("PDF_HEIGHT"));
					return reporterWriterVb;
				}
			};
			List<ReportsWriterVb> list = getJdbcTemplate().query(query, params, mapper);
			if(list!=null && list.size()>0){
				reportsWriterVb.setPdfWidth(list.get(0).getPdfWidth());
				reportsWriterVb.setPdfHeight(list.get(0).getPdfHeight());
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
		}
	}	
	public int getMaxOfRowsInHeader(PromptTreeVb promptTree) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String("SELECT max(LABEL_ROW_NUM) FROM COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SESSION_ID=? ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			return getJdbcTemplate().queryForInt(query, params);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return 1;
		}
	}
	public int getMaxOfColumCountInHeader(PromptTreeVb promptTree) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String("SELECT MAX(LABEL_COL_NUM) FROM COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SESSION_ID=? ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			return getJdbcTemplate().queryForInt(query, params);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return 1;
		}
	}
	public int getCaptionColumnCount(ReportsWriterVb vOBject) {
		setServiceDefaults();
		int intKeyFieldsCount = 1;
		String query = new String("select LABEL_COL_COUNT from report_suite where report_id = ? ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = vOBject.getReportId();
		try{
			return getJdbcTemplate().queryForInt(query, params);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return 1;
		}
	}
	public String getListReportDataForExportAsXMLStringHeader(PromptTreeVb promptTree, final List<ColumnHeadersVb> columnHeaders, long min, long max) {
		String query = "";
		try{
			query = "SELECT T1.* FROM "+promptTree.getTableName()+" T1 WHERE SORT_FIELD < 1 ORDER BY SORT_FIELD";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					String lResult="";
				     while(rs.next()){
							String value = rs.getString("FORMAT_TYPE");
							if("FHT".equalsIgnoreCase(value)){
								return lResult="FHT";
							}
				     }
					return lResult;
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
	@SuppressWarnings("unchecked")
	public List<ScheduleReportVb> getScheduleList(ScheduleReportVb dObj){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("Select RS_SCHEDULE_SEQ FROM RS_SCHEDULE "+ 
			 "Where REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_STATUS= 0" );
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportId());//[REPORT_ID]
		objParams[1] = SessionContextHolder.getContext().getVisionId();//[VISION_ID]

		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getSequenceMapper());
			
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
	private RowMapper getSequenceMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
				scheduleReportVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
				return scheduleReportVb;
			}
		};
		return mapper;
	}
	
	public List<ScheduleReportVb> getScheduleListQueryResults(ScheduleReportVb dObj, int intStatus){
		setServiceDefaults();
		List<ScheduleReportVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		
		String strQueryAppr = new String("SELECT distinct t1.REPORT_ID,t1.USER_ID,(select concat(RBI.BURST_ID,'-',RBI.BURSTID_DESCRIPTION) from RS_BURST_ID RBI where RBI.BURST_ID=t1.BURST_ID AND RBI.REPORT_ID = T1.REPORT_ID) BURST_ID, SCHEDULE_TYPE, "+
       " Format (T1.SCHEDULE_START_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULE_START_DATE, Format (T1.SCHEDULE_END_DATE, 'dd-MM-yyyy HH:mm:ss') "+
       " SCHEDULE_END_DATE,t1.RS_SCHEDULE_SEQ, t1.FORMAT_TYPE, t1.EMAIL_TO, t1.EMAIL_CC, t1.SCHEDULE_STATUS, t1.PROMPT_VALUE_1, t1.PROMPT_VALUE_2, "+
       " t1.PROMPT_VALUE_3, t1.PROMPT_VALUE_4, t1.PROMPT_VALUE_5, t1.PROMPT_VALUE_6, t1.EMAIL_STATUS, t1.RS_SCHEDULE_STATUS_NT, t1.RS_SCHEDULE_STATUS, "+
       " t1.MAKER, t1.VERIFIER, t1.NUMERICERNAL_STATUS, t1.DATE_LAST_MODIFIED, t1.DATE_CREATION, t1.RECORD_INDICATOR_NT, t1.RECORD_INDICATOR, t1.SCALLING_FACTOR, "+
       " t1.PROMPT_VALUE_1_DESC, t1.PROMPT_VALUE_2_DESC, t1.PROMPT_VALUE_3_DESC, t1.PROMPT_VALUE_4_DESC, t1.PROMPT_VALUE_5_DESC, t1.PROMPT_VALUE_6_DESC, "+
       " t1.BURST_FLAG, t1.BLANK_REPORT_FLAG FROM RS_SCHEDULE t1 "+
       " where T1.REPORT_ID = ? "
       + "AND T1.USER_ID = ? AND T1.RS_SCHEDULE_SEQ = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		try{
			objParams[0] = new String(dObj.getReportId());//[REPORT_ID]
			objParams[1] = SessionContextHolder.getContext().getVisionId();//[VISION_ID]
			objParams[2] = new String(dObj.getScheduleSequenceNo());//[Sequence Number]
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperForSelfBI());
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
	public RowMapper getMapperForSelfBI(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb vcReportGenerationVb = new ScheduleReportVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setScheduleSequenceNo(rs.getString("RS_SCHEDULE_SEQ"));
				vcReportGenerationVb.setUserId(rs.getLong("USER_ID"));
				vcReportGenerationVb.setBurstId(rs.getString("BURST_ID"));
				vcReportGenerationVb.setScheduleType(rs.getString("SCHEDULE_TYPE"));
				vcReportGenerationVb.setScheduleStartDate(rs.getString("SCHEDULE_START_DATE"));
				vcReportGenerationVb.setScheduleEndDate(rs.getString("SCHEDULE_END_DATE"));
				vcReportGenerationVb.setFormatType(rs.getString("FORMAT_TYPE"));
				vcReportGenerationVb.setEmailTo(rs.getString("EMAIL_TO"));
				vcReportGenerationVb.setEmailCc(rs.getString("EMAIL_CC"));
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
//				vcReportGenerationVb.setScalingFactorValue(rs.getString("SCALLING_FACTOR"));
				vcReportGenerationVb.setBurstFlag(rs.getString("BURST_FLAG"));
				vcReportGenerationVb.setBlankReportFlag(rs.getString("BLANK_REPORT_FLAG"));
/*				if(rs.getString("PROMPT_HASH_SCRIPT")!=null)
					vcReportGenerationVb.setPromptHashVar(rs.getString("PROMPT_HASH_SCRIPT").replaceAll("\n","").replaceAll("\r",""));
				else
					vcReportGenerationVb.setPromptHashVar("");*/
				/*vcReportGenerationVb.setFtpVarName(rs.getString("FTP_VARIABLE_NAME"));
				vcReportGenerationVb.setScheduleOption(rs.getString("SCHEDULE_OPTION"));*/
				return vcReportGenerationVb;
			}
		};
		return mapper;
	}
	public  int getCountOfRsBurst(String reportId){
		String sql = "Select Count(1) from RS_BURST_ID where RSB_STATUS= 0 and Report_ID = '"+reportId+"' ";
		int i = getJdbcTemplate().queryForInt(sql);
		return i;
	}
	public  int getCountOofRsSchedule(String reportId ,int userId){
		String sql = "Select Count(1) from RS_SCHEDULE where RS_SCHEDULE_STATUS= 0 and Report_ID = '"+reportId+"' and User_Id = '"+userId+"'  ";
		int rs = getJdbcTemplate().queryForInt(sql);
		return rs;
	}
	public List<ScheduleReportVb> getEmailBodyAndSubject(ScheduleReportVb vObject) throws DataAccessException {
		String sql = "SELECT EMAIL_SUBJECT, EMAIL_BODY FROM  RS_SCHEDULE  WHERE REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
		if("Y".equalsIgnoreCase(vObject.getBurstFlag())){
			sql = "SELECT EMAIL_SUBJECT, EMAIL_BODY FROM  rs_burst_Id WHERE REPORT_ID = ? AND BURST_ID = ? AND SEQUENCE_NO = ?";
		}
		Object[] lParams = new Object[3];
		lParams[0] = vObject.getReportId();
		lParams[1] = vObject.getUserId();
		lParams[2] = vObject.getScheduleSequenceNo();
		if("Y".equalsIgnoreCase(vObject.getBurstFlag())){
			lParams[1] = vObject.getBurstId();
			lParams[2] = vObject.getBurstSequenceNo();
		}
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
				scheduleReportVb.setReportSubject(rs.getString("EMAIL_SUBJECT"));
				scheduleReportVb.setReportBody(rs.getString("EMAIL_BODY"));
				return scheduleReportVb;
			}
		};
		List<ScheduleReportVb> scheduleReportVbs = getJdbcTemplate().query(sql, lParams, mapper);
		if(scheduleReportVbs == null || scheduleReportVbs.isEmpty()){
			scheduleReportVbs = new ArrayList<ScheduleReportVb>();
			ScheduleReportVb scheduleReportVb = new ScheduleReportVb();
			scheduleReportVb.setReportSubject("");
			scheduleReportVb.setReportBody("");
			scheduleReportVbs.add(scheduleReportVb);
		}
		return scheduleReportVbs;
	}
	public int doUpdateSchedulefortAdhocAppr(ScheduleReportVb vObject){
		String query = "UPDATE RS_SCHEDULE  SET SCHEDULE_STATUS ='D'  Where REPORT_ID = ? AND USER_ID = ? AND RS_SCHEDULE_SEQ = ?";
		Object[] args = {vObject.getReportId(), vObject.getUserId(), vObject.getScheduleSequenceNo()};
		return getJdbcTemplate().update(query,args);
	 }	


}