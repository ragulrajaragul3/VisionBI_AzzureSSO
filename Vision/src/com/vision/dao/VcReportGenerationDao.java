package com.vision.dao;

import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.sql.CallableStatement;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.lang.StringEscapeUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.RWAccessVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.SelfBIReportGeneraionAuditVb;
import com.vision.vb.VcConfigMainVb;
import com.vision.vb.VcForQueryColumnsVb;
import com.vision.vb.VcQueriesSrcVb;
import com.vision.vb.VcRGColumnMetadataVb;
import com.vision.vb.VcReportGenDataDisplayVb;
import com.vision.vb.VcReportGenerationRelationsVb;
import com.vision.vb.VcReportGenerationVb;
import com.vision.vb.VisionUsersVb;
import com.vision.vb.VrdObjectPropVb;

public class VcReportGenerationDao extends AbstractDao<VcReportGenerationVb> {
	
	private CommonDao commonDao;
	
	public CommonDao getCommonDao() {
		return commonDao;
	}

	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	
	public List<VcReportGenerationVb> findAllActiveReportIds() throws DataAccessException {
		String sql = "SELECT REPORT_ID, REPORT_TITLE, REPORT_DESCRIPTION, QUERY_XML, CONDITIONAL_XML FROM VRD_DESIGN WHERE VRD_STATUS = 0";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setReportTitle(rs.getString("REPORT_TITLE"));
				vcReportGenerationVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				vcReportGenerationVb.setQueryXml(rs.getString("QUERY_XML"));
				vcReportGenerationVb.setConditionalXml(rs.getString("CONDITIONAL_XML"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,mapper);
	}
	@SuppressWarnings("unchecked")
	public List<VcQueriesSrcVb> findActiveVcQueries(String queryId) throws DataAccessException {
		if(ValidationUtil.isValid(queryId)){
			String sql = "SELECT * FROM VC_QUERIES WHERE VCQ_STATUS = 0 and QUERY_ID =? ORDER BY QUERY_ID";
			Object[] lParams = new Object[1];
			lParams[0] = queryId;
			return getJdbcTemplate().query(sql, lParams, getMapper());
		}else{
			String sql = "SELECT * FROM VC_QUERIES WHERE VCQ_STATUS = 0 ORDER BY QUERY_ID";
			return getJdbcTemplate().query(sql, getMapper());
		}
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcQueriesSrcVb vcQueriesSrcVb = new VcQueriesSrcVb();
				vcQueriesSrcVb.setQueryId(rs.getString("QUERY_ID"));
				vcQueriesSrcVb.setQueryDescription(rs.getString("QUERY_DESCRIPTION"));
				vcQueriesSrcVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
				vcQueriesSrcVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				vcQueriesSrcVb.setLookupDataLoading(rs.getString("LOOKUP_DATA_LOADING"));
				try {
					vcQueriesSrcVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("SQL_QUERY"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY1"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY2"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("STG_QUERY3"));
					e.printStackTrace();
				}
				try {
					vcQueriesSrcVb.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("POST_QUERY"));
					e.printStackTrace();
				}
				vcQueriesSrcVb.setVcqStatusNt(rs.getInt("VCQ_STATUS_NT"));
				vcQueriesSrcVb.setVcqStatus(rs.getInt("VCQ_STATUS"));
				vcQueriesSrcVb.setDbStatus(rs.getInt("VCQ_STATUS"));
				vcQueriesSrcVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcQueriesSrcVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcQueriesSrcVb.setMaker(rs.getLong("MAKER"));
				vcQueriesSrcVb.setVerifier(rs.getLong("VERIFIER"));
				vcQueriesSrcVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vcQueriesSrcVb.setDateCreation(rs.getString("DATE_CREATION"));
				vcQueriesSrcVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vcQueriesSrcVb.setColumnsMetadataXML(ValidationUtil.isValid(rs.getString("COLUMNS_METADATA"))?rs.getString("COLUMNS_METADATA"):"");
				vcQueriesSrcVb.setHashVariableScript(ValidationUtil.isValid(rs.getString("HASH_VARIABLE_SCRIPT"))?rs.getString("HASH_VARIABLE_SCRIPT"):"");
				vcQueriesSrcVb.setQueryType(rs.getString("QUERY_TYPE"));
				return vcQueriesSrcVb;
			}
		};
		return mapper;
	}
	public List<VcReportGenerationVb> getVrdPromptDesign(VcReportGenerationVb dObj) throws DataAccessException {
		String sql = "Select REPORT_ID , PROMPT_PAGE_ID , PROMPT_PAGE_TITLE , PROMPT_XML_CONTENT , PROMPT_PAGE_SORT, VRD_PROMPT_STATUS_NT, VRD_PROMPT_STATUS , RECORD_INDICATOR_NT , "+
			         "RECORD_INDICATOR , MAKER , VERIFIER , INTERNAL_STATUS , DATE_LAST_MODIFIED , DATE_CREATION  FROM  VRD_PROMPT_DESIGN WHERE REPORT_ID = ? "; 
		Object[] lParams = new Object[1];
				 lParams[0] = dObj.getReportId();
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenVb = new VcReportGenerationVb();
				vcReportGenVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenVb.setPromptPageId(rs.getInt("PROMPT_PAGE_ID"));
				vcReportGenVb.setPromptPageTitle(rs.getString("PROMPT_PAGE_TITLE"));
				vcReportGenVb.setPromptXmlContent(rs.getString("PROMPT_XML_CONTENT"));
				vcReportGenVb.setPromptPageSort(rs.getString("PROMPT_PAGE_SORT"));
				vcReportGenVb.setPromptPageSort(rs.getString("PROMPT_PAGE_SORT"));
				vcReportGenVb.setVrdPromptStatusNt(rs.getInt("VRD_PROMPT_STATUS_NT"));
				vcReportGenVb.setVrdPromptStatus(rs.getInt("VRD_PROMPT_STATUS"));
				vcReportGenVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcReportGenVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcReportGenVb.setMaker(rs.getInt("MAKER"));
				vcReportGenVb.setVerifier(rs.getLong("VERIFIER"));
				vcReportGenVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vcReportGenVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vcReportGenVb.setDateCreation(rs.getString("DATE_CREATION"));
				return vcReportGenVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	 }
	
	public String getManualCalendarRange(String from, String to){
		/*if (Integer.parseInt(from) > 0) {
		    from = "+"+from; 
		} 
		if (Integer.parseInt(to) > 0) {
			to = "+"+to; 
		} 
		String calenderQuery = "select LEAST(TO_CHAR(max(sysdate) "+from+",'DD-Mon-RRRR') , "
			+ "TO_CHAR(max(sysdate) "+to+",'DD-Mon-RRRR')) || '@-@' || "
			+ "GREATEST((TO_CHAR(max(sysdate) "+from+",'DD-Mon-RRRR')) , "
			+ "TO_CHAR(max(sysdate) "+to+",'DD-Mon-RRRR'))  as BUSINESS_DATE FROM DUAL";*/
		String calenderQuery = "SELECT TO_CHAR(PREV_YEAR,'DD-MON-RRRR')|| '@-@'||TO_CHAR(FUT_YEAR,'DD-MON-RRRR') BUSINESS_DATE FROM "
				+"(SELECT TO_DATE(SYSDATE - "+from+",'DD-MON-RRRR') AS PREV_YEAR, "
				+"TO_DATE(SYSDATE + "+to+",'DD-MON-RRRR') AS FUT_YEAR FROM DUAL)";
		return getJdbcTemplate().queryForObject(calenderQuery, String.class);
	}

	public List<VcReportGenerationVb> getVrdReportDesign(VcReportGenerationVb dObj) throws DataAccessException {
		String sql = "SELECT REPORT_ID, PAGE_ID, SUB_REPORT_ID, REPORT_TYPE_AT, REPORT_TYPE, REPORT_CONTEXT, VRD_REPORT_STATUS_NT,"+
				     " VRD_REPORT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED,"+
				     " DATE_CREATION  FROM VRD_REPORT_DESIGN WHERE REPORT_ID = ? AND PAGE_ID =? AND SUB_REPORT_ID =?"; 

		Object[] lParams = new Object[3];
				 lParams[0] = dObj.getReportId();
				 lParams[1] = dObj.getPageId();
				 lParams[2] = dObj.getSubReportId();
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vObj = new VcReportGenerationVb();
				vObj.setReportId(rs.getString("REPORT_ID"));
				vObj.setPageId(rs.getInt("PAGE_ID"));
				vObj.setSubReportId(rs.getString("SUB_REPORT_ID"));
				vObj.setReportTypeAt(rs.getInt("REPORT_TYPE_AT"));
				vObj.setReportType(rs.getString("REPORT_TYPE"));
				vObj.setReportContext(rs.getString("REPORT_CONTEXT"));	
				vObj.setVrdReportStatusNt(rs.getInt("VRD_REPORT_STATUS_NT"));
				vObj.setVrdReportStatus(rs.getInt("VRD_REPORT_STATUS"));
				vObj.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vObj.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vObj.setMaker(rs.getLong("MAKER"));
				vObj.setVerifier(rs.getLong("VERIFIER"));
				vObj.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vObj.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vObj.setDateCreation(rs.getString("DATE_CREATION"));
				return vObj;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}

	public List<VcReportGenerationVb> getRptListData(VcReportGenerationVb dObj,String SessionId) throws DataAccessException {
		String sql ="SELECT REPORT_ID, SESSION_ID, VISION_ID , SUB_REPORT_ID, SQL_QUERY, COLUMN_LIST, CONDITIONAL_FORMATTING, SORT_LIST, "+
				    "SUB_TOTAL_XML , DATE_CREATED FROM RS_RPT_LIST WHERE UPPER(REPORT_ID) = UPPER(?) AND SESSION_ID = ? AND UPPER(SUB_REPORT_ID) = UPPER(?)";
		Object[] lParams = new Object[3];
				 lParams[0] = dObj.getReportId();
				 lParams[1] = SessionId;
				 lParams[2] = dObj.getSubReportId();
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setSessionId(rs.getString("SESSION_ID"));
				vcReportGenerationVb.setVisionId(rs.getInt("VISION_ID"));
				vcReportGenerationVb.setSubReportId(rs.getString("SUB_REPORT_ID"));
				try {
					vcReportGenerationVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					logger.info("Issue in encoding -:"+rs.getString("SQL_QUERY"));
					e.printStackTrace();
				}
				vcReportGenerationVb.setColumnList(rs.getString("COLUMN_LIST"));
				vcReportGenerationVb.setSortList(rs.getString("SORT_LIST"));
				/*vcReportGenerationVb.setRowSpanColumnList(rs.getString("ROW_SPAN_COLUMN_LIST"));*/
				vcReportGenerationVb.setSubTotalList(rs.getString("SUB_TOTAL_XML"));
				vcReportGenerationVb.setDateCreation(rs.getString("DATE_CREATED"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	
	public List<VcReportGenerationVb> getRptChartData(VcReportGenerationVb dObj,String SessionId) throws DataAccessException {
		String sql ="SELECT REPORT_ID, SESSION_ID, VISION_ID , SUB_REPORT_ID, SQL_QUERY, CHART_XML, "+
				    "DATE_CREATED FROM RS_RPT_CHARTS WHERE UPPER(REPORT_ID) = UPPER(?) AND SESSION_ID = ? AND UPPER(SUB_REPORT_ID) = UPPER(?)";
		Object[] lParams = new Object[3];
				 lParams[0] = dObj.getReportId();
				 lParams[1] = SessionId;
				 lParams[2] = dObj.getSubReportId();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setSessionId(rs.getString("SESSION_ID"));
				vcReportGenerationVb.setVisionId(rs.getInt("VISION_ID"));
				vcReportGenerationVb.setSubReportId(rs.getString("SUB_REPORT_ID"));
				try {
					vcReportGenerationVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				vcReportGenerationVb.setChartXML(rs.getString("CHART_XML"));
				vcReportGenerationVb.setDateCreation(rs.getString("DATE_CREATED"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	
	public ArrayList getVcTempTblAndColList(String exactQuery, String tableName,String rowNumRestriction, String reportType, String singletonXML, String singletonTableName,VcReportGenerationVb vObjMain) throws SQLException {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		ArrayList vcTempHeader =new ArrayList();
		String ColumnName ="";
		String sql ="";
		try{
			con = getConnection();
			stmt= con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			
			sql = "drop table "+tableName+" purge";
			try{stmt.executeQuery(sql);}catch(Exception e){}
			
			if("S".equalsIgnoreCase(reportType)){
	    		Matcher colMatcher = Pattern.compile("\\<SingletonXML\\>(.*?)\\<\\/SingletonXML\\>",Pattern.DOTALL).matcher(singletonXML);
	    		int ctr=0;
	    		while (colMatcher.find()) {
	    			if(ctr==0){
						String singletonData = colMatcher.group(1);
						String measure = CommonUtils.getValueForXmlTag(singletonData, "measure");
						String dimension = CommonUtils.getValueForXmlTag(singletonData, "dimension");
						String aggregate = CommonUtils.getValueForXmlTag(singletonData, "aggregate");
						String rank = CommonUtils.getValueForXmlTag(singletonData, "rank");
						String order = CommonUtils.getValueForXmlTag(singletonData, "order");
						StringBuffer strBufApprove = new StringBuffer("Select "+dimension+","+measure+" from "
								+ "(Select "+dimension+", "+aggregate+"("+measure+") "+measure+"," +
								" Row_number() OVER (ORDER BY "+aggregate+"("+measure+")) AS Rank "+
					   			" from ("+exactQuery+") Group by "+dimension+") where Rank = '"+rank+"' ORDER BY "+measure+" ");
						String query= strBufApprove.toString();
						exactQuery =query;
	    			}
					ctr++;
	    		}
			}
			if(ValidationUtil.isValid(rowNumRestriction)){
				sql = "create table "+tableName+" as select * from ("+exactQuery+") WHERE ROWNUM<= "+rowNumRestriction+"";				
			}else{
				sql = "create table "+tableName+" as select * from ("+exactQuery+")";	
			}
			stmt.executeQuery(sql);
		    String querySql ="select * from "+tableName+"";
		    rs=stmt.executeQuery(querySql);
		    int colIndex =rs.getMetaData().getColumnCount();
		    for(int i = 1; i <= colIndex; i++) {
		    	if(!ValidationUtil.isValid(ColumnName)){
		    		ColumnName =rs.getMetaData().getColumnName(i);
		    	}else{
		    		ColumnName =ColumnName+","+rs.getMetaData().getColumnName(i);
		    	}
			}
		    vcTempHeader.add(ColumnName);
		    vcTempHeader.add(tableName);
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc=ex.getMessage();
			vcTempHeader.add(strErrorDesc+"--"+sql);
		}finally{
			try{
				if(rs!=null) rs.close();
				JdbcUtils.closeStatement(stmt);
				DataSourceUtils.releaseConnection(con, getDataSource());
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		return vcTempHeader;
	}
	
	@Override
	public void setServiceDefaults(){
		serviceName = "VC Report Generation";
		serviceDesc = CommonUtils.getResourceManger().getString("vCReportGeneration");
		tableName = "VRD_DESIGN";
		childTableName = "VRD_DESIGN";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	
	public String fetchMakerName(long maker) throws DataAccessException {
		String sql = "select USER_NAME FROM Vision_Users where VISION_ID = '"+maker+"'";
		return getJdbcTemplate().queryForObject(sql, String.class);
	}
	public String getCurrentDate(){
		String sql = "SELECT To_Char(SysDate, 'DD-MM-YYYY HH24:MI:SS') AS SYSDATE1 FROM DUAL";
		return getJdbcTemplate().queryForObject(sql, String.class);
	}
	public String getLeastPageNo(String reportId){
		String sql = "select min(PAGE_SORT) from VRD_PAGE_DESIGN where Upper(REPORT_ID)=Upper('"+reportId+"')";
		return getJdbcTemplate().queryForObject(sql, String.class);
	}
	public List<VcReportGenerationVb> getVrdPageDesignData(VcReportGenerationVb vObj) throws DataAccessException {
		String sql = "SELECT REPORT_ID,PAGE_ID,PAGE_TITLE,HEADER_XML_CONTENT,FOOTER_XML_CONTENT,REPORT_XML_CONTENT,"+
				     "PAGE_SORT,VRD_PAGE_STATUS_NT,VRD_PAGE_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR,MAKER,VERIFIER,INTERNAL_STATUS,"+
				     "DATE_LAST_MODIFIED,DATE_CREATION FROM VRD_PAGE_DESIGN WHERE UPPER(REPORT_ID)= UPPER(?) AND PAGE_SORT = ? ORDER BY PAGE_SORT ";

		if(!ValidationUtil.isValid(vObj.getPageNo())){
			vObj.setPageNo("1");
		}
		Object[] lParams = {vObj.getReportId().trim(), vObj.getPageNo()};
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setPageId(rs.getInt("PAGE_ID"));
				vcReportGenerationVb.setPageTitle(rs.getString("PAGE_TITLE"));
				vcReportGenerationVb.setHeaderXmlContent(rs.getString("HEADER_XML_CONTENT"));
				vcReportGenerationVb.setFooterXmlContent(rs.getString("FOOTER_XML_CONTENT"));
				vcReportGenerationVb.setReportXmlContent(rs.getString("REPORT_XML_CONTENT"));
				vcReportGenerationVb.setPageId(rs.getInt("PAGE_SORT"));
				vcReportGenerationVb.setMaker(rs.getInt("VRD_PAGE_STATUS_NT"));
				vcReportGenerationVb.setVerifier(rs.getLong("VRD_PAGE_STATUS"));
				vcReportGenerationVb.setInternalStatus(rs.getInt("RECORD_INDICATOR_NT"));
				vcReportGenerationVb.setDateLastModified(rs.getString("RECORD_INDICATOR"));
				vcReportGenerationVb.setMaker(rs.getLong("MAKER"));
				vcReportGenerationVb.setVerifier(rs.getLong("VERIFIER"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	public List<VcReportGenerationVb> getVrdMainReportData(VcReportGenerationVb vObj){
		String sql = "SELECT * FROM VRD_DESIGN WHERE UPPER(REPORT_ID) = UPPER(?) AND VRD_STATUS = 0";
		Object lParams[] = {vObj.getReportId().trim()};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				vcReportGenerationVb.setReportTitle(rs.getString("REPORT_TITLE"));
				vcReportGenerationVb.setVrdConditionalXml(rs.getString("CONDITIONAL_XML"));
				vcReportGenerationVb.setVrdQueryXml(rs.getString("QUERY_XML"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	public List<VcReportGenerationVb> getVrdSubReportData(VcReportGenerationVb vObj){
		String sql = "SELECT * FROM VRD_REPORT_DESIGN WHERE UPPER (REPORT_ID) = UPPER (?) AND UPPER (SUB_REPORT_ID) = UPPER (?) AND VRD_REPORT_STATUS!=9";
		Object lParams[] = {vObj.getReportId(), vObj.getSubReportId()};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setSubReportId(rs.getString("SUB_REPORT_ID"));
				vcReportGenerationVb.setReportType(rs.getString("REPORT_TYPE"));
				vcReportGenerationVb.setPageId(rs.getInt("PAGE_ID"));
				vcReportGenerationVb.setReportContext(rs.getString("REPORT_CONTEXT"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	public int doInsertionRsRptChart(VcReportGenerationVb vObject){
		PreparedStatement ps = null;
		Connection con = null;
		String query = "Insert Into RS_RPT_CHARTS (REPORT_ID, SESSION_ID, VISION_ID, SUB_REPORT_ID, "+
                       "INTERNAL_STATUS, DATE_CREATED, SQL_QUERY, CHART_XML) "+
			           "Values (?, ?, ?, ?, ?, SysDate, ?, ?)";
		Object[] args = {vObject.getReportId(),vObject.getSessionId(),intCurrentUserId,vObject.getSubReportId(),vObject.getSortList()};  
		int result=0;
		int argumentLength = args.length;
		try{
			con = getConnection();
			ps = con.prepareStatement(query);
			for(int i=1;i<=argumentLength;i++){
				ps.setObject(i,args[i-1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getSqlQuery())?vObject.getSqlQuery():"";	//SQL_QUERY
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			
			clobData = ValidationUtil.isValid(vObject.getChartXML())?vObject.getChartXML():"";	//CHART_XML
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			
			result = ps.executeUpdate();
		}catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			logger.error("Update Error : "+e.getMessage());
		}finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return result;
	}
	public int doInsertionRsRptGrid(VcReportGenerationVb vObject, String levelXml){
		PreparedStatement ps = null;
		Connection con = null;
		String query = "Insert Into RS_RPT_GRID (REPORT_ID, SUB_REPORT_ID,SESSION_ID, VISION_ID,  "+
                       "LEVEL_ID, DATE_CREATED, XML_DATA)" +
			           "Values (?, ?, ?, ?, ?, SysDate, ?)";
		Object[] args = {vObject.getReportId(),vObject.getSubReportId(),vObject.getSessionId(),intCurrentUserId, vObject.getGridLevel()};  
		int result=0;
		int argumentLength = args.length;
		try{
			con = getConnection();
			ps = con.prepareStatement(query);
			for(int i=1;i<=argumentLength;i++){
				ps.setObject(i,args[i-1]);
			}
			String clobData = ValidationUtil.isValid(levelXml)?levelXml:"";	//XML_DATA
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			result = ps.executeUpdate();
		}catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			logger.error("Update Error : "+e.getMessage());
		}finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return result;
	}
	public int doInsertionRsRptList(VcReportGenerationVb vObject){
		PreparedStatement ps = null;
		Connection con = null;
		String query = "Insert Into RS_RPT_LIST (REPORT_ID, SESSION_ID, VISION_ID, SUB_REPORT_ID, "+
                       "SORT_LIST, DATE_CREATED, SQL_QUERY, COLUMN_LIST, CONDITIONAL_FORMATTING, SUB_TOTAL_XML)" +
			           "Values (?, ?, ?, ?, ?, SysDate, ?, ?, ?, ?)";
		Object[] args = {vObject.getReportId(),vObject.getSessionId(),intCurrentUserId,vObject.getSubReportId(),
				vObject.getSortList()};  
		int result=0;
		int argumentLength = args.length;
		try{
			con = getConnection();
			ps = con.prepareStatement(query);
			for(int i=1;i<=argumentLength;i++){
				ps.setObject(i,args[i-1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getSqlQuery())?vObject.getSqlQuery():"";	//SQL_QUERY
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			
			clobData = ValidationUtil.isValid(vObject.getColumnList())?vObject.getColumnList():"";	//COLUMN_LIST
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			
			clobData = ValidationUtil.isValid(vObject.getConditionalFormatting())?vObject.getConditionalFormatting():"";	//CONDITIONAL_FORMATTING
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			
			clobData = ValidationUtil.isValid(vObject.getSubTotalList())?vObject.getSubTotalList():"";	//SUB_TOTAL_XML
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			result = ps.executeUpdate();
		}catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			logger.error("Update Error : "+e.getMessage());
		}finally{
			if (ps != null) {
				try {
					ps.close();
					ps=null;
				} catch (SQLException e) {
					e.printStackTrace();
				}
			}
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return result;
	}
	public List<ReportStgVb> extractDataFromTempTableForChart(String temTbl,String ColList, ArrayList<String> dataColumns, ArrayList<String> captionColumns){
		Statement stmt = null;
		ResultSet rs =null;
		Connection con = null;
		try{
			VcReportGenerationVb vObj = null;
			String sql = "select "+ColList+" from "+temTbl;
			con = getConnection();
			stmt= con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			rs = stmt.executeQuery(sql);
			rs.last();
			int noOfRows = rs.getRow();
			int colCount = rs.getMetaData().getColumnCount();
			rs.beforeFirst();
			Map mapValuesToSetterMth = new HashMap();
			List<ReportStgVb> reportStgList = new ArrayList<ReportStgVb>();
			while(rs.next()){
				int colIndex=1;
				for(String colName:dataColumns){
					mapValuesToSetterMth.put("dataColumn"+colIndex,String.valueOf(rs.getObject(colName)));
					colIndex++;
				}
				
				colIndex=1;
				for(String colName:captionColumns){
					mapValuesToSetterMth.put("captionColumn"+colIndex,String.valueOf(rs.getObject(colName)));
					colIndex++;
				}
				
				BeanWrapper wrapper = new BeanWrapperImpl(ReportStgVb.class);
				wrapper.setPropertyValues(mapValuesToSetterMth);
				ReportStgVb repStgInstance = (ReportStgVb) wrapper.getWrappedInstance();
				reportStgList.add(repStgInstance);
			}
			return reportStgList;
		}catch(Exception e){
			JdbcUtils.closeResultSet(rs);
			JdbcUtils.closeStatement(stmt);
			return null;
		}finally{
			try{
				if(rs!=null)
					rs.close();
				JdbcUtils.closeStatement(stmt);
				DataSourceUtils.releaseConnection(con, getDataSource());
			}catch(Exception e){
				e.printStackTrace();
			}
	   	 }
	 }
	public Object[][] extractDataFromTempTable(String temTbl,String colList, ArrayList<VcRGColumnMetadataVb> colMetadataALForResponse, VcReportGenerationVb vObjMain){
		ResultSet rs =null;
		Connection con = null;
		Statement stmt = null;
		try{
			VcReportGenDataDisplayVb vObj = null;
			String sql ="";
			if(vObjMain.getReportType().equalsIgnoreCase("S")){
				sql = "SELECT * from "+temTbl;
			}else{
				StringBuffer selectStrForDirectQuery  = new StringBuffer(vObjMain.getQueryDescription());
				//System.out.println("selectStrForDirectQuery:"+selectStrForDirectQuery);
				String sQuery =selectStrForDirectQuery.toString().trim();
				String checkComma=sQuery.substring(sQuery.length()-1);
				
				if(!sQuery.contentEquals("SELECT")){
					selectStrForDirectQuery = new StringBuffer(selectStrForDirectQuery.substring(0, selectStrForDirectQuery.lastIndexOf(",")));
				}else{
					return null;
				}
				//System.out.println("1selectStrForDirectQuery:"+selectStrForDirectQuery);
				
				if(checkComma.equalsIgnoreCase(",")){
					selectStrForDirectQuery = new StringBuffer(selectStrForDirectQuery.substring(0, (selectStrForDirectQuery.length())) + " FROM ");
				}else{
					selectStrForDirectQuery  = new StringBuffer(vObjMain.getQueryDescription());	
				}
				//System.out.println("2selectStrForDirectQuery:"+selectStrForDirectQuery);
	
		
				 sql = selectStrForDirectQuery.toString()+" "+temTbl;
				//System.out.println("sql:"+sql);
	
				if(vObjMain.isSubTotalAvailable() || vObjMain.isGrandTotalAvailable()){
					sql = selectStrForDirectQuery.toString()+" "+temTbl;
					sql= sql.replace("FROM", ",VC_LEVEL_INDEX_VC FROM");
				}
			}
			
			con = getConnection();
			stmt= con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			rs = stmt.executeQuery(sql);
			rs.last();
			int noOfRows = rs.getRow();
			int colCount = rs.getMetaData().getColumnCount();
			rs.beforeFirst();
			Object multyDimArray[][] = new Object[noOfRows][colCount];
			int rowIndex=0;
			while(rs.next()){
				for(int colIndex = 1 ; colIndex<=colCount;colIndex++){
					String displayValue = String.valueOf(rs.getObject(colIndex));
					vObj = new VcReportGenDataDisplayVb();
					vObj.setDataToDisplay(displayValue);
					multyDimArray[rowIndex][colIndex - 1]=vObj;
				}
				rowIndex++;
			}
			return multyDimArray;
		}catch(Exception e){
			e.printStackTrace();
			JdbcUtils.closeResultSet(rs);
			JdbcUtils.closeStatement(stmt);
			return null;
		}finally{
			try{
				if(rs!=null)
					rs.close();
				JdbcUtils.closeStatement(stmt);
				DataSourceUtils.releaseConnection(con, getDataSource());
			}catch(Exception e){
				e.printStackTrace();
			}
	   	 }
	 }
	public Object[][] tempStyleMth(final Object[][] multiDimDataFromTempTblArr,String query, final int colIndex){
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					VcReportGenDataDisplayVb vObj = (VcReportGenDataDisplayVb) multiDimDataFromTempTblArr[rowNum][colIndex]; 
					vObj.setStyleForData(String.valueOf(rs.getObject(1)));
					multiDimDataFromTempTblArr[rowNum][colIndex] = vObj;
					return multiDimDataFromTempTblArr;
				}
			};
			getJdbcTemplate().query(query, mapper);
		}catch(Exception e){e.printStackTrace();}
		return multiDimDataFromTempTblArr;
	}
	public ExceptionCode callProcedure(VcReportGenerationVb vObjMain, String sourceTableName){
		ExceptionCode exceptionCode = new ExceptionCode();
		CallableStatement cs =  null;
		String tableName = "";
		String status = "";
		String errorMessage = "";
		String subTotFlag="N";
		String grandTotFlag="N";
		Connection connection = null;
		String proSourceTableName = "PRO_VC"+vObjMain.getReportId()+vObjMain.getSubReportId()+vObjMain.getSessionId();
		String proTargetTableName = "TAR_VC"+vObjMain.getReportId()+vObjMain.getSubReportId()+vObjMain.getSessionId();
		
		if(ValidationUtil.isValid(vObjMain.getProSortOrder())){
			subTotFlag="Y";
		}
		if(vObjMain.isGrandTotalAvailable()){
			grandTotFlag="Y";
		}
		
		/*Changed for order by*/
		//String tableCreationSql = "CREATE TABLE "+proSourceTableName+ " AS SELECT "+vObjMain.getProTableColumns()+ ", ROWNUM VC_SORT_FIELD_VC FROM " +sourceTableName;
    	String tableCreationSql = "SELECT "+vObjMain.getProTableColumns()+ " FROM " +sourceTableName;
    	if (ValidationUtil.isValid(vObjMain.getGroupBy()))
			tableCreationSql = tableCreationSql + " GROUP BY " + vObjMain.getGroupBy();
		if (ValidationUtil.isValid(vObjMain.getSortList()))
			tableCreationSql = tableCreationSql + " ORDER BY " + vObjMain.getSortList();
		
		try{
			getJdbcTemplate().execute("DROP TABLE "+proSourceTableName+" PURGE");	
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
		
		//getJdbcTemplate().execute(tableCreationSql);
		getJdbcTemplate().execute("CREATE TABLE "+proSourceTableName+ " AS select t.*, ROWNUM VC_SORT_FIELD_VC from ("+tableCreationSql+") t");
	
		try{
			connection = getConnection();
			cs = connection.prepareCall("{call PR_RS_CATALOG_TOTAL (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)}");
			cs.setString(1, vObjMain.getProSortOrder());
			cs.setString(2, vObjMain.getProMeasures());
			cs.setString(3, vObjMain.getProDimensions());
			cs.setString(4, subTotFlag);
			cs.setString(5, grandTotFlag);
			cs.setString(6, vObjMain.getGrandProMeasure());
			cs.setString(7, vObjMain.getGrandProDimension());
			cs.setString(8, proSourceTableName);
			cs.setString(9, proTargetTableName);
			cs.setString(10, vObjMain.getReportId());
			cs.setString(11, vObjMain.getSubReportId());
			cs.setString(12, vObjMain.getSessionId());
			cs.registerOutParameter(13, java.sql.Types.VARCHAR); //output table name
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Status
	        cs.registerOutParameter(15, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			tableName = cs.getString(13);
			status = cs.getString(14);
            errorMessage = cs.getString(15);
		    rs.close();
		    if("0".equalsIgnoreCase(status)){
		    	exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				exceptionCode.setResponse(tableName);
		    }else{
		    	exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg(ValidationUtil.isValid(errorMessage)?"PR_RS_CATALOG_TOTAL"+" - "+errorMessage:"Problem in executing procedure[PR_RS_CATALOG_TOTAL].");
		    }
		    return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(ex.getMessage());
			return exceptionCode;
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}
	public List<VcReportGenerationVb> getQueryIdDataFromVCQD(String queryId){
		String sql = " select VCQD_QUERY_ID,CATALOG_ID, VCQD_QUERY, VCQD_QUERY_XML from VCQD_QUERIES where UPPER(VCQD_QUERY_ID)=UPPER(?) AND VCQD_STATUS=0 ";
		Object lParams[] = {queryId};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setQueryId(rs.getString("VCQD_QUERY_ID"));
				vcReportGenerationVb.setCatalogId(rs.getString("CATALOG_ID"));
				vcReportGenerationVb.setQueryXml(ValidationUtil.isValid(rs.getString("VCQD_QUERY_XML"))?rs.getString("VCQD_QUERY_XML"):"");
				vcReportGenerationVb.setSqlQuery(ValidationUtil.isValid(rs.getString("VCQD_QUERY"))?rs.getString("VCQD_QUERY"):"");
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	public ArrayList<Object> getTableReleationsWithCatalogId(String catalogId){
		setServiceDefaults();
		final HashMap<String,VcReportGenerationRelationsVb> tableRelKeyHM = new HashMap<String,VcReportGenerationRelationsVb>();
		//Can change this method to get all fields.
		String query = new String("SELECT * FROM VC_RELATIONS WHERE UPPER(CATALOG_ID) = UPPER(?) ORDER BY CATALOG_ID, FROM_TABLE_ID, TO_TABLE_ID");
		Object[] args = {catalogId};
		try{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					List<VcReportGenerationRelationsVb> lResult = new ArrayList<VcReportGenerationRelationsVb>();
					while(rs.next()){
						VcReportGenerationRelationsVb vcRelationsVb = new VcReportGenerationRelationsVb();
						vcRelationsVb.setCatalogId(rs.getString("CATALOG_ID"));
						vcRelationsVb.setFromTableId(rs.getString("FROM_TABLE_ID"));
						vcRelationsVb.setToTableId(rs.getString("TO_TABLE_ID"));
						vcRelationsVb.setJoinType(rs.getString("JOIN_TYPE"));
						vcRelationsVb.setJoinString(ValidationUtil.reverseHtmlCompliantStringToStandardString(rs.getString("JOIN_STRING")));
						vcRelationsVb.setFilterCondition(ValidationUtil.reverseHtmlCompliantStringToStandardString(rs.getString("FILTER_CONDITION")));
						vcRelationsVb.setDirectRelation(true);
						String fromToTabIdKeyCombo = vcRelationsVb.getFromTableId()+"-"+vcRelationsVb.getToTableId();
						vcRelationsVb.setNetworkLink(fromToTabIdKeyCombo);
						tableRelKeyHM.put(fromToTabIdKeyCombo,vcRelationsVb);
						lResult.add(vcRelationsVb);
					}
					return lResult;
				}
			};
			List<VcReportGenerationRelationsVb> relationsList = (List<VcReportGenerationRelationsVb>)getJdbcTemplate().query(query, args, mapper);
			ArrayList<Object> returnAL = new ArrayList<Object>();
			returnAL.add(relationsList);
			returnAL.add(tableRelKeyHM);
			return returnAL;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public void dropTempTable(String tableName){
		try{
			getJdbcTemplate().execute("DROP TABLE "+tableName+" PURGE");
		}catch(Exception e){}
	}
	public ExceptionCode executeSql(String sql, Object[] args){
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			if(args==null)
				getJdbcTemplate().execute(sql);
			else
				getJdbcTemplate().update(sql,args);
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception e){
			if(args!=null)
				e.printStackTrace();
			exceptionCode.setErrorMsg(e.getMessage());
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		}
		return exceptionCode;
	}
	public List<ReportsWriterVb> getDistinctReportCategoryForUser(){
		setServiceDefaults();
		final int intKeyFieldsCount = 1;
		String query = new String("select DISTINCT RSA.REPORT_CATEGORY, ALPHA_SUBTAB_DESCRIPTION, ALPHA_SUB_TAB from VRD_DESIGN RSA "+ 
			" JOIN ALPHA_SUB_TAB ON ALPHA_TAB=REPORT_CATEGORY_AT AND ALPHA_SUB_TAB = REPORT_CATEGORY  "+
/*            " --JOIN Vision_Users_New VU ON RSA.USER_PROFILE = VU.USER_PROFILE AND RSA.USER_GROUP = VU.USER_GROUP "+ 
            " --JOIN REPORT_SUITE RS ON RS.REPORT_CATEGORY = RSA.REPORT_CATEGORY AND RS_STATUS =0 --AND RA_STATUS =0 "+ */
            " WHERE "+
            " ALPHA_SUB_TAB != 'MASKED' AND ALPHA_SUBTAB_STATUS =0 and VRD_STATUS = 0  ORDER BY ALPHA_SUB_TAB ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = intCurrentUserId;
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
					reporterWriterVb.setReportId(rs.getString("REPORT_CATEGORY"));
					reporterWriterVb.setReportDescription(rs.getString("ALPHA_SUBTAB_DESCRIPTION"));
					return reporterWriterVb;
				}
			};
			return  getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}	
	public List<ReportsWriterVb> getDistinctSubCategoryForUserByReportCat(String reportCategory){
		setServiceDefaults();
		//final int intKeyFieldsCount = 2;
		final int intKeyFieldsCount = 1;
/*		String query = new String("with t as ("+
				"select CASE WHEN RWAccess.SUB_CATEGORY = 'NA' THEN "+
				"concatenate_list(CURSOR(SELECT DISTINCT SUB_CATEGORY FROM REPORT_SUITE RS WHERE RS.REPORT_CATEGORY = RWAccess.REPORT_CATEGORY "
				+ " AND REPORT_TYPE IN ('L','D','R','C','X','E') AND RS_STATUS =0 ) ) "+
				"ELSE RWAccess.SUB_CATEGORY END  as SUB_CATEGORY FROM RS_ACCESS RWAccess " +
				"JOIN Vision_Users_New VU ON RWAccess.USER_PROFILE = VU.USER_PROFILE AND RWAccess.USER_GROUP = VU.USER_GROUP " +
				"where REPORT_CATEGORY = ? AND VISION_ID=? AND RWAccess.RA_STATUS = 0) "+
				"select ALPHA_SUB_TAB as REPORT_CATEGORY, ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = 453 AND ALPHA_SUB_TAB IN ( "+
				"select trim(x.column_value.extract('e/text()')) cols "+ 
				"from t t, table (xmlsequence(xmltype('<e><e>' || replace(t.SUB_CATEGORY,',','</e><e>')|| '</e></e>').extract('e/e'))) x) order by alpha_sub_Tab");
*/		
		String query = new String("with t as ("+
				"select CASE WHEN RWAccess.SUB_CATEGORY = 'NA' THEN "+
				"concatenate_list(CURSOR(SELECT DISTINCT SUB_CATEGORY FROM VRD_DESIGN RS WHERE RS.REPORT_CATEGORY = RWAccess.REPORT_CATEGORY "
				+ " AND VRD_STATUS =0 ) ) "+
				"ELSE RWAccess.SUB_CATEGORY END  as SUB_CATEGORY FROM RS_ACCESS RWAccess " +
				"JOIN Vision_Users VU ON RWAccess.USER_PROFILE = VU.USER_PROFILE AND RWAccess.USER_GROUP = VU.USER_GROUP " +
				"where REPORT_CATEGORY = ? AND RWAccess.RA_STATUS = 0) "+
				"select ALPHA_SUB_TAB as REPORT_CATEGORY, ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = 453 AND ALPHA_SUB_TAB IN ( "+
				"select trim(x.column_value.extract('e/text()')) cols "+ 
				"from t t, table (xmlsequence(xmltype('<e><e>' || replace(t.SUB_CATEGORY,',','</e><e>')|| '</e></e>').extract('e/e'))) x) order by alpha_sub_Tab");		
		Object params[] = new Object[intKeyFieldsCount];
			   params[0] = reportCategory;
			   //params[1] = intCurrentUserId;
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
					reporterWriterVb.setReportId(rs.getString("REPORT_CATEGORY"));
					reporterWriterVb.setReportDescription(rs.getString("ALPHA_SUBTAB_DESCRIPTION"));
					return reporterWriterVb;
				}
			};
			return getJdbcTemplate().query(query, params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	public List<RWAccessVb> getRwAccessForUserBy(String reportCategory, String subCategory){
		setServiceDefaults();
		final int intKeyFieldsCount = 3;
		String query = new String("SELECT REPORT_CATEGORY, SUB_CATEGORY, REPORT_ID " +
				"FROM RS_ACCESS RSA JOIN Vision_Users VU ON RSA.USER_PROFILE = VU.USER_PROFILE AND RSA.USER_GROUP = VU.USER_GROUP " +
				"WHERE  VISION_ID = ? AND REPORT_CATEGORY = ? AND SUB_CATEGORY = ?");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = intCurrentUserId;
		params[1] = reportCategory;
		params[2] = subCategory;
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					RWAccessVb rwAccessVb = new RWAccessVb();
					rwAccessVb.setReportCategory(rs.getString("REPORT_CATEGORY"));
					rwAccessVb.setSubCategory(rs.getString("SUB_CATEGORY"));
					rwAccessVb.setReportId(rs.getString("REPORT_ID"));
					return rwAccessVb;
				}
			};
			return getJdbcTemplate().query(query, params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	public List<ReportsWriterVb> getReportsBy(String reportCategory, String subCategory){
		setServiceDefaults();
		final int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, REPORT_TITLE, REPORT_DESCRIPTION, QUERY_XML, CONDITIONAL_XML FROM VRD_DESIGN WHERE VRD_STATUS = 0 AND REPORT_CATEGORY = ? AND SUB_CATEGORY = ? ");
		
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportCategory;
		params[1] = subCategory;
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportsWriterVb vcReportGenerationVb = new ReportsWriterVb();
					vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
					vcReportGenerationVb.setReportTitle(rs.getString("REPORT_TITLE"));
					vcReportGenerationVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
					vcReportGenerationVb.setDateCreation(rs.getString("QUERY_XML"));
					vcReportGenerationVb.setDateLastModified(rs.getString("CONDITIONAL_XML"));
					return vcReportGenerationVb;
				}
			};			
			return getJdbcTemplate().query(query, params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	public String getChartXmlFormObjProperties(String chartType){
		String sql = "select HTML_TAG_PROPERTY from VRD_OBJECT_PROPERTIES where "
				/*+ "VRD_OBJECT_ID='Col3D' AND "*/
				+ "UPPER(OBJ_TAG_ID)=UPPER('"+chartType+"')";
		return getJdbcTemplate().queryForObject(sql, String.class);
	}
	public Connection getAppJdbcConnection(){
		return getConnection();
	}
	public void returnAppJdbcConnection(Connection con){
		try{
			DataSourceUtils.releaseConnection(con, getDataSource());
		}catch(Exception e){e.printStackTrace();}
	}
	private String columnNameErr="";
	public String getListReportDataForExportAsXMLStringWithMultipleHeaders(String temTableName, final List<ColumnHeadersVb> columnHeaders, long min, long max, boolean isPdfExport) {
		String query = "";
		try{
			query = "SELECT T1.* FROM "+temTableName+" T1 WHERE rownum <="+max+" AND rownum >"+min +" ORDER BY rownum";
			if(isPdfExport) query = "SELECT T1.* FROM "+temTableName+" T1 ORDER BY rownum";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
				     while(rs.next()){
					    lResult.append("<tableRow>");
					    for(ColumnHeadersVb columnHeader:columnHeaders){
				    	    String value = "";
				    	    if(ValidationUtil.isValid(columnHeader.getDbColumnName())){
						    	if(columnHeader.getDbColumnName().contains(",")){
							        String[] parts = columnHeader.getDbColumnName().split(",");
									columnNameErr = parts[0];
									value = rs.getString(parts[0]);
								    if(!ValidationUtil.isValid(value)) value="";
								    lResult.append("<").append(columnNameErr).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnNameErr).append(">");
								}else{
									columnNameErr = columnHeader.getDbColumnName();
									value = rs.getString(columnHeader.getDbColumnName());
								    if(!ValidationUtil.isValid(value)) value="";
								    lResult.append("<").append(columnHeader.getDbColumnName()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getDbColumnName()).append(">");
								}
				    	    }else{
						    	if(columnHeader.getCaption().contains(",")){
							        String[] parts = columnHeader.getCaption().split(",");
									columnNameErr = parts[0];
									value = rs.getString(parts[0]);
								    if(!ValidationUtil.isValid(value)) value="";
								    lResult.append("<").append(columnNameErr).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnNameErr).append(">");
								}else{
									if(ValidationUtil.isValid(columnHeader.getCaption())){
										columnNameErr = columnHeader.getCaption();
										value = rs.getString(columnHeader.getCaption());
									    if(!ValidationUtil.isValid(value)) value="";
									    lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
									}
								}
				    	    }
					    }
						try{
							String HEADERTITLE_TEXTValue = rs.getString("HEADERTITLE_TEXT");
							if(HEADERTITLE_TEXTValue == null) HEADERTITLE_TEXTValue=""; 
							lResult.append("<").append("headerText").append(">").append(StringEscapeUtils.escapeXml(HEADERTITLE_TEXTValue)).append("</").append("headerText").append(">");
						}catch(Exception e){
							//Do nothing this is a format column
						}
						try{
							String value = rs.getString("FORMAT_TYPE");
							if(value == null) value=""; 
							lResult.append("<").append("formatType").append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append("formatType").append(">");
						}catch(Exception e){
							//Do nothing this is a format column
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
			strErrorDesc =strErrorDesc+" - "+columnNameErr;
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			strErrorDesc =strErrorDesc+" - "+columnNameErr;
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}	
	public ArrayList getData(String catalogId){
		ArrayList returnArrayList = new ArrayList(2);
		final HashMap<String,String> linkedTblsForIndividualTblHM = new HashMap<String,String>();
		final HashMap<String,String> relationHM = new HashMap<String,String>();
		String sql = "select * from VC_RELATIONS where catalog_id=? AND VCR_STATUS=0 order by FROM_TABLE_ID, TO_TABLE_ID";
		Object lParams[] = {catalogId};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				String fromId = String.valueOf(rs.getObject("FROM_TABLE_ID"));
				String toId = String.valueOf(rs.getObject("TO_TABLE_ID"));
				if(linkedTblsForIndividualTblHM.get(fromId)==null){
					linkedTblsForIndividualTblHM.put(fromId, toId);
				}else{
					String linkString = linkedTblsForIndividualTblHM.get(fromId);
					linkString = linkString + "," + toId;
					linkedTblsForIndividualTblHM.put(fromId, linkString);
				}
				
				if(linkedTblsForIndividualTblHM.get(toId)==null){
					linkedTblsForIndividualTblHM.put(toId, fromId);
				}else{
					String linkString = linkedTblsForIndividualTblHM.get(toId);
					linkString = linkString + "," + fromId;
					linkedTblsForIndividualTblHM.put(toId, linkString);
				}
				
				String key = fromId+"-"+toId;
				String relation = "";
				String filterCondition = "";
				Clob clob = rs.getClob("JOIN_STRING");
				if(clob!=null)
					relation = clob.getSubString(1, (int) clob.length());
				
				clob = rs.getClob("FILTER_CONDITION");
				if(clob!=null)
					filterCondition = clob.getSubString(1, (int) clob.length());
				if(ValidationUtil.isValid(filterCondition)){
					relation = relation + " AND " + filterCondition;
				}
				relationHM.put(key, relation);
				return vcReportGenerationVb;
			}
		};
		getJdbcTemplate().query(sql,lParams,mapper);
		returnArrayList.add(linkedTblsForIndividualTblHM);
		returnArrayList.add(relationHM);
		return returnArrayList;
	}
	public ExceptionCode returnTblStr(final String catalogId, List<Integer> usedTables, final String[] hashArr, final String[] hashValArr, final String sessionId,ArrayList<VcRGColumnMetadataVb> colMetadataAL){
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			String tableIdArgument = "";
			for(int tblId:usedTables){
				tableIdArgument = tableIdArgument+"'"+tblId+"',";
			}
			tableIdArgument = tableIdArgument.substring(0,(tableIdArgument.length()-1));
			String sql = "select * from VC_TREE where CATALOG_ID="+catalogId+" AND TABLE_ID in ("+tableIdArgument+")";
			
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public ExceptionCode extractData(ResultSet rs)  throws SQLException, DataAccessException {
					ExceptionCode exceptionCodeMapper = new ExceptionCode();
					exceptionCodeMapper.setErrorCode(Constants.SUCCESSFUL_OPERATION);
					StringBuffer returnString = new StringBuffer();
					ArrayList tableNameListToDrop = new ArrayList();
					while(rs.next()){
						String queryId = rs.getString("QUERY_ID");
						if("M".equalsIgnoreCase(rs.getString("TABLE_SOURCE_TYPE"))){
							if(ValidationUtil.isValid(queryId)){
								List<VcReportGenerationVb> queryIdDetailsList=  getQueryIdData(queryId);
								if(queryIdDetailsList!=null && queryIdDetailsList.size()>0){
									VcReportGenerationVb queryIdDetails	= queryIdDetailsList.get(0);
									if(queryIdDetails!=null){
										String dbScript = getCommonDao().getScriptValue(queryIdDetails.getDatabaseConnectivityDetails());
										ExceptionCode tblNameExpCode = createTempTableForRPT(queryIdDetails, dbScript, hashArr, hashValArr, true, "VCQD"+rs.getObject("TABLE_ID")+catalogId+sessionId,colMetadataAL);
										tableNameListToDrop.add("VCQD"+rs.getObject("TABLE_ID")+catalogId+sessionId);
										if(tblNameExpCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
											returnString.append(tblNameExpCode.getResponse()+" "+rs.getObject("ALIAS_NAME")+", ");
										}else{
											exceptionCodeMapper = tblNameExpCode;
											exceptionCodeMapper.setOtherInfo(tableNameListToDrop);
										}
									}
								}else{
									exceptionCodeMapper.setErrorCode(Constants.ERRONEOUS_OPERATION);
									exceptionCodeMapper.setOtherInfo(tableNameListToDrop);
									exceptionCodeMapper.setErrorMsg("Maintained Query_ID not available in the table - CATALOG_ID:["+rs.getObject("CATALOG_ID")+"] TABLE_ID:["+rs.getObject("TABLE_ID")+"] QUERY_ID:["+queryId+"]");
								}
							}else{
								exceptionCodeMapper.setErrorCode(Constants.ERRONEOUS_OPERATION);
								exceptionCodeMapper.setOtherInfo(tableNameListToDrop);
								exceptionCodeMapper.setErrorMsg("Query ID missing for manually created table - CATALOG_ID:["+rs.getObject("CATALOG_ID")+"] TABLE_ID["+rs.getObject("TABLE_ID")+"]");
							}
						}else{
							returnString.append(rs.getObject("TABLE_NAME")+" "+rs.getObject("ALIAS_NAME")+", ");
						}
					}
					if(Constants.ERRONEOUS_OPERATION != exceptionCodeMapper.getErrorCode())
						exceptionCodeMapper.setErrorCode(Constants.SUCCESSFUL_OPERATION);
					exceptionCodeMapper.setResponse(returnString.substring(0, returnString.lastIndexOf(",")));
					exceptionCodeMapper.setOtherInfo(tableNameListToDrop);
					return exceptionCodeMapper;
				}
			};
			return (ExceptionCode) getJdbcTemplate().query(sql, mapper);
		}catch(Exception e){
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
			return exceptionCode;
		}
	}
	public List<VrdObjectPropVb> findActiveColorPaletteFromObjProperties(String objTagId) throws DataAccessException {
		String sql = "SELECT * FROM VRD_OBJECT_PROPERTIES WHERE VRD_OBJECT_ID='Palette' AND OBJ_TAG_ID='"+objTagId+"' AND OBJ_TAG_STATUS=0 ORDER BY OBJ_TAG_ID";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VrdObjectPropVb vObj = new VrdObjectPropVb();
				vObj.setVrdObjectId(rs.getString("VRD_OBJECT_ID"));
				vObj.setObjTagId(rs.getString("OBJ_TAG_ID"));
				if(ValidationUtil.isValid(rs.getString("HTML_TAG_PROPERTY")))
					vObj.setHtmlTagProperty(CommonUtils.getValueForXmlTag(rs.getString("HTML_TAG_PROPERTY"), "COLOR_CODE"));
				vObj.setObjTagStatus(rs.getInt("OBJ_TAG_STATUS"));
				vObj.setObjTagDesc(rs.getString("OBJ_TAG_DESC"));
				vObj.setObjTagIconLink(rs.getString("OBJ_TAG_ICON_LINK"));
				return vObj;
			}
		};
		return  getJdbcTemplate().query(sql, mapper);
	}
	public ExceptionCode callProcedureForGrid(VcReportGenerationVb vObjMain){
		setServiceDefaults();
		ExceptionCode exceptionCode = new ExceptionCode();
		CallableStatement cs =  null;
		String tableName = "";
		String status = "";
		String errorMessage = "";
		Connection connection = null;
		try{
			connection = getConnection();
			cs = connection.prepareCall("{call PR_RS_CATALOG_GRID_TRANS_NEW(?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObjMain.getReportId());
			cs.setString(2, vObjMain.getSubReportId());
			cs.setString(3, vObjMain.getSessionId());
			cs.setString(4, vObjMain.getGridLevel());
			cs.registerOutParameter(5, java.sql.Types.VARCHAR); //output table name
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Status
	        cs.registerOutParameter(7, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			tableName = cs.getString(5);
			status = cs.getString(6);
            errorMessage = cs.getString(7);
		    rs.close();
		    if("0".equalsIgnoreCase(status)){
		    	exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
				exceptionCode.setResponse(tableName);
				return exceptionCode;
		    }else{
		    	exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		    	exceptionCode.setErrorMsg("Problem in executing procedure[PR_RS_CATALOG_GRID_TRANS_NEW]. Cause ["+errorMessage+"]");
		    	return exceptionCode;
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
	    	exceptionCode.setErrorMsg("Problem in executing procedure[PR_RS_CATALOG_GRID_TRANS_NEW]. Cause ["+ex.getMessage()+"]");
	    	return exceptionCode;
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}
	public ArrayList returnDataListForGridSpanning(String sourceTblName, String baseColHeaderStr, String scalingFactorString){
		Statement stmt = null;
		ResultSet rs =null;
		Connection con = null;
		scalingFactorString = (ValidationUtil.isValid(scalingFactorString) && !"null".equalsIgnoreCase(scalingFactorString))?scalingFactorString:"1";
		int scalingFactor = Integer.parseInt(scalingFactorString);
		try{
			String[] baseColHeaderArr = baseColHeaderStr.split(",");

			String sql = "SELECT COUNT(1) FROM "+sourceTblName+" where ROW_ID='1' AND COL_TYPE !='T' ORDER BY ROW_ID, COL_ID";
			
			Integer dataColCount = getJdbcTemplate().queryForObject(sql, Integer.class);
			
			sql = "SELECT * FROM "+sourceTblName+" where COL_TYPE !='T' ORDER BY ROW_ID, COL_ID";
			List<VcReportGenDataDisplayVb> dataList = new ArrayList<VcReportGenDataDisplayVb>();
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					VcReportGenDataDisplayVb vObj = new VcReportGenDataDisplayVb();
			    	vObj.setRowId(rs.getInt("ROW_ID"));
			    	vObj.setColId(rs.getInt("COL_ID"));
			    	vObj.setRowSpan(rs.getInt("ROW_SPAN"));
			    	vObj.setColSpan(rs.getInt("COL_SPAN"));
			    	vObj.setDataToDisplay(rs.getString("DATA_VALUE"));
			    	vObj.setCaption(rs.getString("CAPTION"));
			    	vObj.setColType(rs.getString("COL_TYPE"));
			    	if("N".equalsIgnoreCase(vObj.getColType())){
			    		try{
			    			String value = rs.getString("DATA_VALUE");
			    			vObj.setDataToDisplay(value);
			    		}catch(Exception e){
			    			e.printStackTrace();
			    		}
			    	}
			    	vObj.setFormatType(rs.getString("FORMAT_TYPE"));
			    	/*vObj.setColColor(rs.getString("COLUMN_COLOR"));
			    	vObj.setColBgColor(rs.getString("COLUMN_BGCOLOR"));
			    	vObj.setColSize(rs.getString("COLUMN_SIZE"));
			    	vObj.setColFormat(rs.getString("COLUMN_FORMAT"));*/
			    	vObj.setDrillThrough(rs.getString("DRILL_THROUGH"));
					return vObj;
				}
			};
			
			dataList = getJdbcTemplate().query(sql,mapper);
			
			
//			sql = "SELECT * FROM "+sourceTblName+" where COL_TYPE ='T' AND ROW_ID<201 ORDER BY ROW_ID, COL_ID";
			sql = "SELECT * FROM "+sourceTblName+" where COL_TYPE ='T' ORDER BY ROW_ID, COL_ID";
			List<VcReportGenDataDisplayVb> baseList = new ArrayList<VcReportGenDataDisplayVb>();
			baseList = getJdbcTemplate().query(sql,mapper);
			sql = "SELECT max(row_id)||'-'||max(col_id) MAX_ROW_COL_COUNT FROM "+sourceTblName+" ";
			
			String maxRowCoumCount = getJdbcTemplate().queryForObject(sql, String.class);
			
			
			ArrayList returnList = new ArrayList(4);
			returnList.add(baseColHeaderArr);
			returnList.add(dataColCount);
			returnList.add(dataList);
			returnList.add(baseList);
			returnList.add(maxRowCoumCount);
			return returnList;
		}catch(Exception e){
			JdbcUtils.closeResultSet(rs);
			JdbcUtils.closeStatement(stmt);
			return null;
		}finally{
			JdbcUtils.closeStatement(stmt);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	 }
	public ArrayList returnDataListForGridSpanningForExport(String sourceTblName, String baseColHeaderStr, VcReportGenerationVb vObjMain){
		vObjMain.setScalingFactorValue((ValidationUtil.isValid(vObjMain.getScalingFactorValue()) && !"null".equalsIgnoreCase(vObjMain.getScalingFactorValue()))?vObjMain.getScalingFactorValue():"1");
		int scalingFactor = Integer.parseInt(vObjMain.getScalingFactorValue());
		try{
			String sql = "SELECT * FROM "+sourceTblName+" ORDER BY ROW_ID, COL_ID";
			ResultSetExtractor<String> rse = new ResultSetExtractor<String>() {
				@Override
				public String extractData(ResultSet rs) throws SQLException, DataAccessException {
					try{
						DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
						DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
						
						Document doc = docBuilder.newDocument();
					    Element rootElement = doc.createElement("root");
					    doc.appendChild(rootElement);
					    Integer commonRowId = null;
					    Element row = null;
					    Element column;
						while(rs.next()){
							if(commonRowId == null){
								commonRowId = rs.getInt("ROW_ID");
								row = doc.createElement("Row"+commonRowId);
								row.setAttribute("ROW_ID", String.valueOf(commonRowId));
							}
							
							if(commonRowId == rs.getInt("ROW_ID")){
								column = doc.createElement("Column"+rs.getInt("COL_ID"));
								column.setAttribute("COL_ID", rs.getString("COL_ID"));
								column.setAttribute("ROW_ID", rs.getString("ROW_ID"));
								column.setAttribute("ROW_SPAN", rs.getString("ROW_SPAN"));
								column.setAttribute("COL_SPAN", rs.getString("COL_SPAN"));
								column.setAttribute("CAPTION", rs.getString("CAPTION"));
								column.setAttribute("COL_TYPE", rs.getString("COL_TYPE"));
								column.setAttribute("FORMAT_TYPE", rs.getString("FORMAT_TYPE"));
								column.setAttribute("DRILL_THROUGH", rs.getString("DRILL_THROUGH"));
								column.setAttribute("COLUMN_COLOR", rs.getString("COLUMN_COLOR"));
								column.setAttribute("COLUMN_BGCOLOR", rs.getString("COLUMN_BGCOLOR"));
								column.setAttribute("COLUMN_FORMAT", rs.getString("COLUMN_FORMAT"));
								column.setAttribute("COLUMN_SIZE", rs.getString("COLUMN_SIZE"));
								column.setAttribute("COLUMN_DRILL_DOWN", rs.getString("COLUMN_DRILL_DOWN"));
								if(ValidationUtil.isValid(rs.getString("DATA_VALUE")))
									column.appendChild(doc.createTextNode(rs.getString("DATA_VALUE")));
								row.appendChild(column);
							}else{
								rootElement.appendChild(row);
								commonRowId = rs.getInt("ROW_ID");
								row = doc.createElement("Row"+commonRowId);
								row.setAttribute("ROW_ID", String.valueOf(commonRowId));
								column = doc.createElement("Column"+rs.getInt("COL_ID"));
								column.setAttribute("COL_ID", rs.getString("COL_ID"));
								column.setAttribute("ROW_ID", rs.getString("ROW_ID"));
								column.setAttribute("ROW_SPAN", rs.getString("ROW_SPAN"));
								column.setAttribute("COL_SPAN", rs.getString("COL_SPAN"));
								column.setAttribute("CAPTION", rs.getString("CAPTION"));
								column.setAttribute("COL_TYPE", rs.getString("COL_TYPE"));
								column.setAttribute("FORMAT_TYPE", rs.getString("FORMAT_TYPE"));
								column.setAttribute("DRILL_THROUGH", rs.getString("DRILL_THROUGH"));
								column.setAttribute("COLUMN_COLOR", rs.getString("COLUMN_COLOR"));
								column.setAttribute("COLUMN_BGCOLOR", rs.getString("COLUMN_BGCOLOR"));
								column.setAttribute("COLUMN_FORMAT", rs.getString("COLUMN_FORMAT"));
								column.setAttribute("COLUMN_SIZE", rs.getString("COLUMN_SIZE"));
								column.setAttribute("COLUMN_DRILL_DOWN", rs.getString("COLUMN_DRILL_DOWN"));
								if(ValidationUtil.isValid(rs.getString("DATA_VALUE")))
									column.appendChild(doc.createTextNode(rs.getString("DATA_VALUE")));
								row.appendChild(column);
							}
						}
						rootElement.appendChild(row);
						return CommonUtils.transformXmlDocToString(doc);
					}catch(Exception e){
						e.printStackTrace();
						return null;
					}
				}
			};
			String dataXmlString = getJdbcTemplate().query(sql, rse);
			
			String query = new String("SELECT REPORT_ID, SESSION_ID, LABEL_ROW_NUM, LABEL_COL_NUM, CAPTION, COLUMN_WIDTH, COL_TYPE, ROW_SPAN, COL_SPAN, "
					+ "FORMAT_TYPE, NUMERIC_COLUMN_NO, DB_COLUMN " +
					"FROM VC_COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SUB_REPORT_ID = ? AND SESSION_ID like '"+vObjMain.getSessionId()+vObjMain.getBurstFlagCount()+"%' ORDER BY 3,4");
			Object params[] = new Object[2];
			params[0] = vObjMain.getReportId();
			params[1] = vObjMain.getSubReportId();
			
			ResultSetExtractor<String> rse1 = new ResultSetExtractor<String>() {

				@Override
				public String extractData(ResultSet rs) throws SQLException, DataAccessException {
					
					try{
						DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
						DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
						
						Document doc = docBuilder.newDocument();
					    Element rootElement = doc.createElement("root");
					    doc.appendChild(rootElement);
					    Integer commonRowId = null;
					    Element row = null;
					    Element column;
					    while(rs.next()){
							if(commonRowId == null){
								commonRowId = rs.getInt("LABEL_ROW_NUM");
								row = doc.createElement("Row"+commonRowId);
								row.setAttribute("LABEL_ROW_NUM", String.valueOf(commonRowId));
							}
							
							if(commonRowId == rs.getInt("LABEL_ROW_NUM")){
								column = doc.createElement("Column"+rs.getInt("LABEL_COL_NUM"));
								column.setAttribute("LABEL_COL_NUM", rs.getString("LABEL_COL_NUM"));
								column.setAttribute("LABEL_ROW_NUM", rs.getString("LABEL_ROW_NUM"));
								column.setAttribute("ROW_SPAN", rs.getString("ROW_SPAN"));
								column.setAttribute("COL_SPAN", rs.getString("COL_SPAN"));
								column.setAttribute("COL_TYPE", rs.getString("COL_TYPE"));
								column.setAttribute("FORMAT_TYPE", rs.getString("FORMAT_TYPE"));
								if(ValidationUtil.isValid(rs.getString("CAPTION")))
									column.appendChild(doc.createTextNode(rs.getString("CAPTION")));
								row.appendChild(column);
							}else{
								rootElement.appendChild(row);
								commonRowId = rs.getInt("LABEL_ROW_NUM");
								row = doc.createElement("Row"+commonRowId);
								row.setAttribute("LABEL_ROW_NUM", String.valueOf(commonRowId));
								column = doc.createElement("Column"+rs.getInt("LABEL_COL_NUM"));
								column.setAttribute("LABEL_COL_NUM", rs.getString("LABEL_COL_NUM"));
								column.setAttribute("LABEL_ROW_NUM", rs.getString("LABEL_ROW_NUM"));
								column.setAttribute("ROW_SPAN", rs.getString("ROW_SPAN"));
								column.setAttribute("COL_SPAN", rs.getString("COL_SPAN"));
								column.setAttribute("COL_TYPE", rs.getString("COL_TYPE"));
								column.setAttribute("FORMAT_TYPE", rs.getString("FORMAT_TYPE"));
								if(ValidationUtil.isValid(rs.getString("CAPTION")))
									column.appendChild(doc.createTextNode(rs.getString("CAPTION")));
								row.appendChild(column);
							}
						}
						rootElement.appendChild(row);
						return CommonUtils.transformXmlDocToString(doc);
					}catch(Exception e){
						e.printStackTrace();
						return null;
					}
				}
				
			};
			
			String headerXmlString = getJdbcTemplate().query(query, params, rse1);
			
			sql = "SELECT max(col_id) MAX_ROW_COL_COUNT FROM "+sourceTblName+" ";
			String maxcolumnCount = getJdbcTemplate().queryForObject(sql, String.class);

			sql = "SELECT max(row_id) MAX_ROW_COUNT FROM "+sourceTblName+" ";
			Integer maxrowCount = getJdbcTemplate().queryForObject(sql, Integer.class);
			
			sql = "SELECT Distinct(MAX(Label_ROW_NUM))  MAX_ROW_COUNT FROM  VC_COLUMN_HEADERS_STG WHERE REPORT_ID = '"+vObjMain.getReportId()+"' AND SUB_REPORT_ID = '"+vObjMain.getSubReportId()+"' AND SESSION_ID like '"+vObjMain.getSessionId()+vObjMain.getBurstFlagCount()+"%'";
			Integer maxHeaderRowCount = getJdbcTemplate().queryForObject(sql, Integer.class);
			
			sql = "select SUM(CASE col_span  WHEN 0 THEN 1 ELSE col_span	END) as SUM_COL_SPAN from VC_COLUMN_HEADERS_STG WHERE REPORT_ID = '"+vObjMain.getReportId()+"' AND SUB_REPORT_ID = '"+vObjMain.getSubReportId()+"' AND SESSION_ID like '"+vObjMain.getSessionId()+vObjMain.getBurstFlagCount()+"%' and label_row_num=1 and col_type='T'";
			Integer sumColSpanCount = getJdbcTemplate().queryForObject(sql, Integer.class);
				
			sql = "select SUM(Label_ROW_NUM)  MAX_ROW_COUNT from VC_COLUMN_HEADERS_STG WHERE REPORT_ID = '"+vObjMain.getReportId()+"' AND SUB_REPORT_ID = '"+vObjMain.getSubReportId()+"' AND SESSION_ID like '"+vObjMain.getSessionId()+vObjMain.getBurstFlagCount()+"%' and label_row_num=1 and col_type='T'";
			Integer sumRowSpanCount = getJdbcTemplate().queryForObject(sql, Integer.class);
			
			Integer totalRow= maxrowCount+maxHeaderRowCount;
			ArrayList<String> returnList = new ArrayList<String>(5);
			returnList.add(headerXmlString);
			returnList.add(dataXmlString);
			returnList.add(maxcolumnCount);
			returnList.add(totalRow.toString());
			returnList.add(sumColSpanCount.toString());
			returnList.add(sumRowSpanCount.toString());
			return returnList;
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	 }
	public ArrayList<Object[][]> returnDataMatrixListForGrid(String sourceTblName, String baseColHeaderStr){
		Statement stmt = null;
		ResultSet rs =null;
		Connection con = null;
		try{
			String[] baseColHeaderArr = baseColHeaderStr.split(",");
			VcReportGenDataDisplayVb vObj = null;
			String sql = "Select  'SELECT '||LISTAGG(COLUMN_NAME,', ') "
				      +"WITHIN GROUP (ORDER BY COLUMN_ID)||','||FF||' FROM "+sourceTblName+" ORDER BY SORT_FIELD'  COLUMN_NAME  "
				      +"From user_tab_columns,(select FN_LISTAGGCLOB('"+sourceTblName+"','DATA_COLUMN\\_%','Z',null,null,'LIKE','ROUND',',') FF "
				      +" FROM DUAL) T2 "
				      +"Where table_name = '"+sourceTblName+"' "
				      +"And column_name not IN ('SORT_FIELD','FORMAT_TYPE') "
				      +"AND column_name not LIKE ('DATA_COLUMN\\_%') ESCAPE '\\'";
			con = getConnection();
			stmt= con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			rs = stmt.executeQuery(getJdbcTemplate().queryForObject(sql, String.class));
//			rs = stmt.executeQuery(sql);
			rs.last();
			int noOfRows = rs.getRow();
			int colCount = rs.getMetaData().getColumnCount();
			rs.beforeFirst();
			Object multyDimBaseArray[][] = new Object[noOfRows+1][baseColHeaderArr.length];
			Object multyDimDataArray[][] = new Object[noOfRows+1][colCount-(baseColHeaderArr.length)];
			int headerColumnIndex = 0;
			for(String colHeader:baseColHeaderArr){
				vObj = new VcReportGenDataDisplayVb();
				vObj.setDataToDisplay(colHeader);
				multyDimBaseArray[0][headerColumnIndex] = vObj;
				headerColumnIndex++;
			}
			int rowIndex=1;
			while(rs.next()){
				for(int colIndex=1;colIndex<=baseColHeaderArr.length;colIndex++){
					vObj = new VcReportGenDataDisplayVb();
					String displayValue = String.valueOf(rs.getObject(colIndex));
					vObj.setDataToDisplay((ValidationUtil.isValid(displayValue) && !displayValue.equalsIgnoreCase("null"))?displayValue:"");
					multyDimBaseArray[rowIndex][colIndex - 1]=vObj;
				}
				for(int colIndex=(baseColHeaderArr.length+1);colIndex<=colCount;colIndex++){
					vObj = new VcReportGenDataDisplayVb();
					String displayValue = String.valueOf(rs.getObject(colIndex));
					vObj.setDataToDisplay((ValidationUtil.isValid(displayValue) && !displayValue.equalsIgnoreCase("null"))?displayValue:"");
					multyDimDataArray[rowIndex][(colIndex-baseColHeaderArr.length) - 1]=vObj;
				}
				rowIndex++;
			}
			ArrayList<Object[][]> returnList = new ArrayList<Object[][]>();
			returnList.add(multyDimBaseArray);
			returnList.add(multyDimDataArray);
			return returnList;
		}catch(Exception e){
			JdbcUtils.closeResultSet(rs);
			JdbcUtils.closeStatement(stmt);
			return null;
		}finally{
			JdbcUtils.closeStatement(stmt);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	 }
	public List<ColumnHeadersVb> getColumnHeadersForGrid(VcReportGenerationVb vObj) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, LABEL_ROW_NUM, LABEL_COL_NUM, CAPTION, COLUMN_WIDTH, COL_TYPE, ROW_SPAN, COL_SPAN, NUMERIC_COLUMN_NO, DB_COLUMN " +
				"FROM VC_COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SUB_REPORT_ID = ? AND SESSION_ID like '"+vObj.getSessionId()+"%' ORDER BY 3,4");
		try{
			Object params[] = new Object[intKeyFieldsCount];
			params[0] = vObj.getReportId();
			params[1] = vObj.getSubReportId();
			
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
					columnHeadersVb.setRowSpanNum(rs.getInt("ROW_SPAN"));
					columnHeadersVb.setNumericColumnNo(rs.getInt("NUMERIC_COLUMN_NO"));
					columnHeadersVb.setColSpanNum(rs.getInt("COL_SPAN"));
					columnHeadersVb.setDbColumnName(rs.getString("DB_COLUMN"));
					return columnHeadersVb;
				}
			};
			
			return getJdbcTemplate().query(query, params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public int insertAuditForReportGeneration(SelfBIReportGeneraionAuditVb vObject){
		VisionUsersVb usersVb = SessionContextHolder.getContext();
		Connection connection = null;
		PreparedStatement ps = null;
		try{
			vObject.setAuditTrailSequenceId(getMaxOfAuditSequenceId()+1);
			String query = " INSERT INTO SELFBI_RG_AUDIT_TRAIL "+
					   " (REPORT_ID, SUB_REPORT_ID, REPORT_TYPE, REPORT_GENERATION_TYPE, MAKER_ID, "+
					    " MAKER_NAME, AUDIT_TRAIL_SEQUENCE_ID, DATE_CREATION, "+
					   " AUDIT_DESCRIPTION, AUDIT_DESCRIPTION_DETAIL) "+
					 " VALUES "+
					   " ('"+vObject.getReportId()+"','"+ vObject.getSubReportId()+"','"+ vObject.getReportType()+"','"+ vObject.getReportGenerationType()+"','"+ usersVb.getVisionId()+"', "+
					    " '"+usersVb.getUserName()+"','"+ vObject.getAuditTrailSequenceId()+"', sysdate, "+
					    " ?, ?)";
			int argumentLength = 0;
			connection = getConnection();
			ps = connection.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getAuditDescription())?vObject.getAuditDescription():"";	//AUDIT_DESCRIPTION
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			
			clobData = ValidationUtil.isValid(vObject.getAuditDescriptionDetail())?vObject.getAuditDescriptionDetail():"";	//AUDIT_DESCRIPTION_DETAIL
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			ps.executeUpdate();
			return Constants.SUCCESSFUL_OPERATION;
		}catch(Exception e){
			e.printStackTrace();
			return Constants.ERRONEOUS_OPERATION;
		}finally{
			if (ps != null) {
				try {ps.close();} catch (Exception e) {e.printStackTrace();}
			}
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}
	public int getMaxOfAuditSequenceId(){
		String query = "SELECT CASE WHEN MAX(AUDIT_TRAIL_SEQUENCE_ID) IS NULL THEN 0 ELSE MAX(AUDIT_TRAIL_SEQUENCE_ID) END FROM SELFBI_RG_AUDIT_TRAIL";
		return getJdbcTemplate().queryForObject(query, Integer.class);
	}
	public ExceptionCode createTempTableForRPT(VcReportGenerationVb vObj, String dbScript, String[] hashArr, String[] hashValArr, boolean isForVcqdQuery, String tableName,ArrayList<VcRGColumnMetadataVb> colMetadataAL){
		List<VcQueriesSrcVb> list= getCommonDao().getQueryIdData(vObj.getQueryId());
		VcQueriesSrcVb vcQueriesSrcVb =list.get(0);
		vcQueriesSrcVb.setTableName(vObj.getTableName());
		vcQueriesSrcVb.setReportType(vObj.getReportType());
		vcQueriesSrcVb.setExportAs(vObj.getExportAs());
		vcQueriesSrcVb.setColMetadataAL(colMetadataAL);

		String sessionId = String.valueOf(vObj.getSessionId());
		String tempTblName = "TMP_VC"+vObj.getReportId()+vObj.getSubReportId()+vObj.getSessionId();
		String returnTblName = "RPT_VC"+vObj.getReportId()+vObj.getSubReportId()+vObj.getSessionId();
		if(isForVcqdQuery){
			setServiceDefaults();
			returnTblName = "VCQD_"+vObj.getReportId()+vObj.getSubReportId()+vObj.getSessionId();
			if(ValidationUtil.isValid(tableName))
				returnTblName = tableName;
		}
		ExceptionCode exceptionCode = getCommonDao().validateMutliSqlQuery(vcQueriesSrcVb,dbScript,hashArr,hashValArr,"R",null,sessionId,tempTblName,returnTblName);
		return exceptionCode;
	}
	
	public VcForQueryColumnsVb getColumnInfo(String catalogId, String tableId, String columnId){
		String sql = "select * from VC_COLUMNS where CATALOG_ID='"+catalogId+"' AND TABLE_ID = '"+tableId+"' AND COL_ID='"+columnId+"'";
		ResultSetExtractor mapper = new ResultSetExtractor() {
			@Override
			public VcForQueryColumnsVb extractData(ResultSet rs) throws SQLException, DataAccessException {
				VcForQueryColumnsVb vcForQueryColumnsVb = new VcForQueryColumnsVb();
				if(rs.next()){
					vcForQueryColumnsVb.setCatalogId(rs.getString("CATALOG_ID"));
					vcForQueryColumnsVb.setTableId(rs.getString("TABLE_ID"));
					//using Col name for Table Name to display in Tree
					if(rs.getString("ALIAS_NAME") == null){
						vcForQueryColumnsVb.setAlias(rs.getString("COL_NAME"));
					}else{
						vcForQueryColumnsVb.setAliasRequired(true);
						vcForQueryColumnsVb.setAlias(rs.getString("ALIAS_NAME")); 
					}
					vcForQueryColumnsVb.setColName(rs.getString("COL_NAME"));
					vcForQueryColumnsVb.setColId(rs.getString("COL_ID"));
					vcForQueryColumnsVb.setColDisplayType(rs.getString("COL_DISPLAY_TYPE"));
					vcForQueryColumnsVb.setColType(rs.getString("COL_TYPE"));
					vcForQueryColumnsVb.setJoinCondition(rs.getString("EXPERSSION_TEXT"));
					vcForQueryColumnsVb.setColExperssionType(rs.getString("COL_EXPERSSION_TYPE"));
					vcForQueryColumnsVb.setFormatTypeNt(rs.getInt("FORMAT_TYPE_NT"));
					if(ValidationUtil.isValid(rs.getString("FORMAT_TYPE"))){
						vcForQueryColumnsVb.setFormatType(rs.getInt("FORMAT_TYPE"));
					}
					vcForQueryColumnsVb.setMagEnableFlag(rs.getString("MAG_ENABLE_FLAG"));
					vcForQueryColumnsVb.setMagType(rs.getInt("MAG_TYPE"));
					vcForQueryColumnsVb.setMagSelectionType(rs.getString("MAG_SELECTION_TYPE"));
					vcForQueryColumnsVb.setMagDefault(rs.getString("MAG_DEFAULT"));
					vcForQueryColumnsVb.setMagQueryId(rs.getString("MAG_QUERY_ID"));
					vcForQueryColumnsVb.setMagDisplayColumn(rs.getString("MAG_DISPLAY_COLUMN"));
					vcForQueryColumnsVb.setMagUseColumn(rs.getString("MAG_USE_COLUMN"));
				}
				return vcForQueryColumnsVb;
			}
		};
		return (VcForQueryColumnsVb) getJdbcTemplate().query(sql, mapper);
	}
	
	public int doDeleteRptGridData(String reportId, String subReportId, String sessionId){
		String query = "Delete FROM RS_RPT_GRID t1 where report_id ='"+reportId+"' and SUB_REPORT_ID ='"+subReportId+"'  and session_id = '"+sessionId+"' ";
		return getJdbcTemplate().update(query);
	}
	public List<VcReportGenerationVb> getAllVrdSubReportDataForReportId(VcReportGenerationVb vObj){
		String sql = "SELECT * FROM VRD_REPORT_DESIGN WHERE UPPER (REPORT_ID) = UPPER (?) AND SUB_REPORT_ID in ("+vObj.getSubReportId()+") AND VRD_REPORT_STATUS = 0";
		Object lParams[] = {vObj.getReportId().trim()};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setReportId(rs.getString("REPORT_ID"));
				vcReportGenerationVb.setSubReportId(rs.getString("SUB_REPORT_ID"));
				vcReportGenerationVb.setReportType(rs.getString("REPORT_TYPE"));
				vcReportGenerationVb.setPageId(rs.getInt("PAGE_ID"));
				vcReportGenerationVb.setReportContext(rs.getString("REPORT_CONTEXT"));
				if(ValidationUtil.isValid(vcReportGenerationVb.getReportContext())){
					vcReportGenerationVb.setReportTitle(CommonUtils.getValueForXmlTag(vcReportGenerationVb.getReportContext(), "panelTitle"));
					vcReportGenerationVb.setReportDescription(vcReportGenerationVb.getReportTitle());
				}
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}
	public Map<String,String> returnScalingDisplayVal(){
		String sql = "select * from ALPHA_SUB_TAB where ALPHA_TAB=2027 order by ALPHA_SUBTAB_DESCRIPTION";
		try{
			ResultSetExtractor<Map<String,String>> rse = new ResultSetExtractor<Map<String,String>>() {
				@Override
				public Map<String, String> extractData(ResultSet rs) throws SQLException, DataAccessException {
					Map<String,String> returnMap = new HashMap<String,String>();
					while(rs.next()){
						returnMap.put(rs.getString("ALPHA_SUBTAB_DESCRIPTION"), rs.getString("ALPHA_SUB_TAB"));
					}
					return returnMap;
				}
			};
			return getJdbcTemplate().query(sql, rse);
		}catch(Exception e){e.printStackTrace();return null;}
	}
	
	public List<VcReportGenerationVb> getSubReportIdForReportId(String reportId) {
		String tmpSubRptStr = (String) getJdbcTemplate().queryForObject("select REPORT_XML_CONTENT from VRD_PAGE_DESIGN where REPORT_ID ='"+reportId+"'",String.class);
		return generateSubReportList(tmpSubRptStr);
	}
	
	private List<VcReportGenerationVb> generateSubReportList(String tmpSubRptStr) {
	    List<VcReportGenerationVb> tmpArray = new ArrayList<VcReportGenerationVb>();
		try{
			String  reportXmlContent = tmpSubRptStr;
			String  xmlDesignLayout ="";
			reportXmlContent = ValidationUtil.isValid(reportXmlContent)?reportXmlContent.replaceAll("\n", "").replaceAll("\r", ""):"";
			Pattern patternContainer = Pattern.compile("<Container>(.*?)</Container>", Pattern.DOTALL);
			Matcher matcherContainer = patternContainer.matcher(reportXmlContent);
			while (matcherContainer.find()) {
				xmlDesignLayout =matcherContainer.group(1).toString();
			}
			String reportContentStr= new String(xmlDesignLayout); 
			String reportPageContextXML = reportContentStr;
			reportPageContextXML = reportPageContextXML.replaceAll("\n", "").replaceAll("\r", "");
			reportPageContextXML = reportPageContextXML.replaceAll("&", "&amp;");
			Matcher colMatcher = Pattern
					.compile("\\<reportContent\\>(.*?)\\<\\/reportContent\\>", Pattern.DOTALL)
					.matcher(reportPageContextXML);
			while (colMatcher.find()) {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				Map<Integer,String> StyleContainer = new HashMap<Integer,String>();

				String colData = colMatcher.group(1);
				String style = CommonUtils.getValueForXmlTag(colData, "style");
				String type = CommonUtils.getValueForXmlTag(colData, "type");
				String tab = CommonUtils.getValueForXmlTag(colData, "tab");
				String subReportId = CommonUtils.getValueForXmlTag(colData, "subReportId");
				String titleOption = CommonUtils.getValueForXmlTag(colData, "titleOption");
				String borderOption = CommonUtils.getValueForXmlTag(colData, "borderOption");
				String titleColor = CommonUtils.getValueForXmlTag(colData, "titleColor");
				String subReportTitle = CommonUtils.getValueForXmlTag(colData, "text");
				
				vcReportGenerationVb.setReportType(type);
				vcReportGenerationVb.setSubReportId(subReportId);
				vcReportGenerationVb.setSubReportTitle(subReportTitle);
				if(!ValidationUtil.isValid(titleOption) || titleOption.equalsIgnoreCase("false")) {
					vcReportGenerationVb.setTitleEnable(false);
				}else {
					vcReportGenerationVb.setTitleEnable(true);
				}
				if(!ValidationUtil.isValid(borderOption) || borderOption.equalsIgnoreCase("false")) {
					vcReportGenerationVb.setBorderEnable(false);
				}else {
					vcReportGenerationVb.setBorderEnable(true);
				}
				vcReportGenerationVb.setTitleColor(titleColor);
				
				StyleContainer.put(Integer.parseInt(subReportId), style);
				vcReportGenerationVb.setStyleContainer(StyleContainer);
				tmpArray.add(vcReportGenerationVb);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpArray;
	}
	
	
	public Integer getJoinTypeInCatalog(String catalogId) {
		String sql = "SELECT JOIN_CLAUSE FROM VISION_CATALOG where catalog_id='"+catalogId+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getInt("JOIN_CLAUSE"));
			}
		};
		return (Integer) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	public ArrayList getData(String catalogId, Integer joinType){
		ArrayList returnArrayList = new ArrayList(3);
		final HashMap<String,List> linkedTblsForIndividualTblHM = new HashMap<String,List>();
		final HashMap<String,List<String>> relationHM = new HashMap<String,List<String>>();
		final HashMap<String,VcConfigMainVb> tableDetailsHM = new HashMap<String,VcConfigMainVb>();
	
		String sql="SELECT FROM_TABLE_ID, TO_TABLE_ID, JOIN_TYPE, JOIN_STRING, FILTER_CONDITION FROM  VC_RELATIONS " + 
				"WHERE CATALOG_ID = ? "+
				"ORDER BY FROM_TABLE_ID, TO_TABLE_ID" ;
		final String hyphen = "-";
		
		Object lParams[] = {catalogId};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				String fromId = String.valueOf(rs.getObject("FROM_TABLE_ID"));
				String toId = String.valueOf(rs.getObject("TO_TABLE_ID"));
				
				if(linkedTblsForIndividualTblHM.get(fromId)==null){
					linkedTblsForIndividualTblHM.put(fromId, new ArrayList<String>(Arrays.asList(toId)));
				} else {
					List linkedTblIdList = linkedTblsForIndividualTblHM.get(fromId);
					linkedTblIdList.add(toId);
					linkedTblsForIndividualTblHM.put(fromId, linkedTblIdList);
				}
				
				if(linkedTblsForIndividualTblHM.get(toId)==null) {
					linkedTblsForIndividualTblHM.put(toId, new ArrayList<String>(Arrays.asList(fromId)));
				} else {
					List linkedTblIdList = linkedTblsForIndividualTblHM.get(toId);
					linkedTblIdList.add(fromId);
					linkedTblsForIndividualTblHM.put(toId, linkedTblIdList);
				}
				
				String key = fromId+hyphen+toId;
				String relationType = rs.getString("JOIN_TYPE");
				String relation = rs.getString("JOIN_STRING");
				String filterCondition = rs.getString("FILTER_CONDITION");
				if(ValidationUtil.isValid(filterCondition))
					relation = relation + " AND " + filterCondition;
				relationHM.put(key, Arrays.asList(relationType, relation));
				return vcReportGenerationVb;
			}
		};
		getJdbcTemplate().query(sql, lParams, mapper);
		
		sql = "SELECT VC.CATALOG_ID, VCT.TABLE_ID, VCT.TABLE_NAME, VCT.ALIAS_NAME TABLE_ALIAS_NAME, VCT.BASE_TABLE_FLAG, VCT.QUERY_ID, VCT.DATABASE_TYPE, " + 
				" VCT.DATABASE_CONNECTIVITY_DETAILS, VCT.SORT_TREE, VCT.VCT_STATUS, VCT.TABLE_SOURCE_TYPE, VCT.ACCESS_CONTROL_SCRIPT, " + 
				" VCC.COL_ID, VCC.COL_NAME, VCC.ALIAS_NAME COLUMN_ALIAS_NAME, VCC.SORT_COLUMN, VCC.COL_DISPLAY_TYPE, VCC.COL_ATTRIBUTE_TYPE, " + 
				" VCC.COL_EXPERSSION_TYPE, FORMAT_TYPE, (SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_TAB = 2012 AND NUM_SUB_TAB = VCC.FORMAT_TYPE) FORMAT_TYPE_DESC, " +
				" VCC.MAG_ENABLE_FLAG, VCC.MAG_TYPE, VCC.MAG_SELECTION_TYPE, VCC.VCC_STATUS, VCC.MAG_DEFAULT, VCC.MAG_QUERY_ID, " +
				" VCC.MAG_DISPLAY_COLUMN, VCC.MAG_USE_COLUMN, VCC.FOLDER_IDS, VCC.EXPERSSION_TEXT, VCC.COL_TYPE " + 
				" FROM VISION_CATALOG VC, VC_TREE VCT, VC_COLUMNS VCC " + 
				" WHERE VC.CATALOG_ID = VCT.CATALOG_ID " + 
				" AND VCT.CATALOG_ID = VCC.CATALOG_ID " + 
				" AND VCT.TABLE_ID = VCC.TABLE_ID " + 
				" AND VC.CATALOG_ID = ? " +
				" ORDER BY CATALOG_ID, TABLE_ID, COL_ID";
		getJdbcTemplate().query(sql, lParams, new ResultSetExtractor<Object>() {
			List<VcConfigMainVb> colVbList = new ArrayList<VcConfigMainVb>();
			String chkTableId = null;
			VcConfigMainVb treeDetailsVb = new VcConfigMainVb();
//			List<UserRestrictionVb> userRestList = getRestrictionTree();
			@Override
			public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
				while(rs.next()) {
					if(chkTableId == null) {
						chkTableId = rs.getString("TABLE_ID");
						treeDetailsVb = new VcConfigMainVb();
						treeDetailsVb.setCatalogId(rs.getString("CATALOG_ID"));
						treeDetailsVb.setTableId(rs.getString("TABLE_ID"));
						treeDetailsVb.setTableName(rs.getString("TABLE_NAME"));
						treeDetailsVb.setAliasName(rs.getString("TABLE_ALIAS_NAME"));
						treeDetailsVb.setBaseTableFlag(rs.getString("BASE_TABLE_FLAG"));
						treeDetailsVb.setQueryId(rs.getString("QUERY_ID"));
						treeDetailsVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
						treeDetailsVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
						treeDetailsVb.setTableSourceType(rs.getString("TABLE_SOURCE_TYPE"));
						/*treeDetailsVb.setAccessControlScript(rs.getString("ACCESS_CONTROL_SCRIPT"));
						if (ValidationUtil.isValid(treeDetailsVb.getAccessControlScript())) {
							List<UserRestrictionVb> restrictionListToReturn = new ArrayList<UserRestrictionVb>();
							Matcher authMatchObj = Pattern.compile("<auth>(.*?)<\\/auth>", Pattern.DOTALL)
									.matcher(treeDetailsVb.getAccessControlScript());
							while (authMatchObj.find()) {
								String category = CommonUtils.getValueForXmlTag(authMatchObj.group(1), "category");
								UserRestrictionVb filteredCategoryVb = (UserRestrictionVb) userRestList.stream()
										.filter(vb -> category.equalsIgnoreCase(vb.getMacrovarName()))
										.collect(Collectors.collectingAndThen(Collectors.toList(), restrictionList -> {
											if (restrictionList != null && restrictionList.size() == 1) {
												return restrictionList.get(0);
											} else {
												return null;
											}
										}));

								if (filteredCategoryVb != null) {
									if (filteredCategoryVb.getChildren() != null) {
										Iterator childrenItr = filteredCategoryVb.getChildren().iterator();
										while (childrenItr.hasNext()) {
											UserRestrictionVb childVb = (UserRestrictionVb) childrenItr.next();
											childVb.setTagValue(CommonUtils.getValueForXmlTag(authMatchObj.group(1), childVb.getTagName()));
										}
									}
								}
								restrictionListToReturn.add(filteredCategoryVb);
							}
							treeDetailsVb.setAccessControlScriptParsed(restrictionListToReturn.size()>0?restrictionListToReturn:null);
						}*/
					}
					
					if(!chkTableId.equalsIgnoreCase(rs.getString("TABLE_ID"))) {
						
						treeDetailsVb.setChild(colVbList);
						tableDetailsHM.put(treeDetailsVb.getTableId(), treeDetailsVb);
						colVbList = new ArrayList<VcConfigMainVb>();
						chkTableId = rs.getString("TABLE_ID");
						
						treeDetailsVb = new VcConfigMainVb();
						treeDetailsVb.setCatalogId(rs.getString("CATALOG_ID"));
						treeDetailsVb.setTableId(rs.getString("TABLE_ID"));
						treeDetailsVb.setTableName(rs.getString("TABLE_NAME"));
						treeDetailsVb.setAliasName(rs.getString("TABLE_ALIAS_NAME"));
						treeDetailsVb.setBaseTableFlag(rs.getString("BASE_TABLE_FLAG"));
						treeDetailsVb.setQueryId(rs.getString("QUERY_ID"));
						treeDetailsVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
						treeDetailsVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
						treeDetailsVb.setTableSourceType(rs.getString("TABLE_SOURCE_TYPE"));
						/*treeDetailsVb.setAccessControlScript(rs.getString("ACCESS_CONTROL_SCRIPT"));
						if (treeDetailsVb != null && ValidationUtil.isValid(treeDetailsVb.getAccessControlScript())) {
							List<UserRestrictionVb> restrictionListToReturn = new ArrayList<UserRestrictionVb>();
							Matcher authMatchObj = Pattern.compile("<auth>(.*?)<\\/auth>", Pattern.DOTALL)
									.matcher(treeDetailsVb.getAccessControlScript());
							while (authMatchObj.find()) {
								String category = CommonUtils.getValueForXmlTag(authMatchObj.group(1), "category");
								UserRestrictionVb filteredCategoryVb = (UserRestrictionVb) userRestList.stream()
										.filter(vb -> category.equalsIgnoreCase(vb.getMacrovarName()))
										.collect(Collectors.collectingAndThen(Collectors.toList(), restrictionList -> {
											if (restrictionList != null && restrictionList.size() == 1) {
												return restrictionList.get(0);
											} else {
												return null;
											}
										}));

								if (filteredCategoryVb != null) {
									if (filteredCategoryVb.getChildren() != null) {
										Iterator childrenItr = filteredCategoryVb.getChildren().iterator();
										while (childrenItr.hasNext()) {
											UserRestrictionVb childVb = (UserRestrictionVb) childrenItr.next();
											childVb.setTagValue(CommonUtils.getValueForXmlTag(authMatchObj.group(1), childVb.getTagName()));
										}
									}
								}
								restrictionListToReturn.add(filteredCategoryVb);
							}
							treeDetailsVb.setAccessControlScriptParsed(restrictionListToReturn.size()>0?restrictionListToReturn:null);
						}*/
					}
					
					VcConfigMainVb columnDetailsVb = new VcConfigMainVb();
					columnDetailsVb.setCatalogId(rs.getString("CATALOG_ID"));
					columnDetailsVb.setTableId(rs.getString("TABLE_ID"));
					columnDetailsVb.setColId(rs.getString("COL_ID"));
					columnDetailsVb.setColumnName(rs.getString("COL_NAME"));
					columnDetailsVb.setAliasName(rs.getString("COLUMN_ALIAS_NAME"));
					columnDetailsVb.setSortColumn(rs.getString("SORT_COLUMN"));
					columnDetailsVb.setColDisplayType(rs.getString("COL_DISPLAY_TYPE"));
					columnDetailsVb.setColAttributeType(rs.getString("COL_ATTRIBUTE_TYPE")); 
					columnDetailsVb.setColExperssionType(rs.getString("COL_EXPERSSION_TYPE"));
					if(ValidationUtil.isValid(rs.getString("EXPERSSION_TEXT")))
						columnDetailsVb.setExperssionText(rs.getString("EXPERSSION_TEXT").replaceAll("#TABLE_ALIAS#", ValidationUtil.isValid(rs.getString("TABLE_ALIAS_NAME"))?rs.getString("TABLE_ALIAS_NAME"):rs.getString("TABLE_NAME")));
					columnDetailsVb.setFormatType(rs.getString("FORMAT_TYPE"));
					columnDetailsVb.setFormatTypeDesc(rs.getString("FORMAT_TYPE_DESC"));
					columnDetailsVb.setColType(rs.getString("COL_TYPE"));
					/*columnDetailsVb.setMaskingFlag(rs.getString("MASKING_FLAG"));
					columnDetailsVb.setMaskingScript(rs.getString("MASKING_SCRIPT"));
					if(ValidationUtil.isValid(columnDetailsVb.getMaskingScript())) {
						List<MaskingVb> maskingVbList = new ArrayList<MaskingVb>();
						Matcher maskingMatchObj = Pattern.compile("<masking>(.*?)<\\/masking>", Pattern.DOTALL)
								.matcher(columnDetailsVb.getMaskingScript());
						while(maskingMatchObj.find()) {
							String userGroup = CommonUtils.getValueForXmlTag(maskingMatchObj.group(1), "usergroup");
							String userProfile = CommonUtils.getValueForXmlTag(maskingMatchObj.group(1), "userprofile");
							String pattern = CommonUtils.getValueForXmlTag(maskingMatchObj.group(1), "pattern");
							maskingVbList.add(new MaskingVb(userGroup, userProfile, pattern));
						}
						columnDetailsVb.setMaskingScriptParsed(maskingVbList.size()>0?maskingVbList:null);
					}*/
					colVbList.add(columnDetailsVb);
				}
				treeDetailsVb.setChild(colVbList);
				tableDetailsHM.put(treeDetailsVb.getTableId(), treeDetailsVb);
				return null;
			}
		});
		returnArrayList.add(linkedTblsForIndividualTblHM);
		returnArrayList.add(relationHM);
		returnArrayList.add(tableDetailsHM);
		return returnArrayList;
	}
	
	
	public int deleteColumnHeadersVcReport(VcReportGenerationVb vObject){
		String query = "DELETE FROM VC_COLUMN_HEADERS_STG WHERE REPORT_ID = ? AND SUB_REPORT_ID = ? And SESSION_ID like '"+vObject.getSessionId()+"%'";
		Object args[] = {vObject.getReportId(),vObject.getSubReportId()};
		return getJdbcTemplate().update(query,args);
	}
	
	public List<VcReportGenerationVb> getQueryIdData(String queryId){
		String sql = "SELECT TAPPR.QUERY_ID, TAPPR.QUERY_DESCRIPTION, TAPPR.DATABASE_TYPE_AT, TAPPR.DATABASE_TYPE, TAPPR.DATABASE_CONNECTIVITY_DETAILS, "+
				" TAPPR.STG_DATABASE_CONNECTIVITY1, TAPPR.STG_DATABASE_CONNECTIVITY2,TAPPR.STG_DATABASE_CONNECTIVITY3,"+
				" TAPPR.LOOKUP_DATA_LOADING_AT, TAPPR.LOOKUP_DATA_LOADING, TAPPR.SQL_QUERY, "+
				" TAPPR.STG_QUERY1, TAPPR.STG_QUERY2, TAPPR.STG_QUERY3, TAPPR.POST_QUERY, TAPPR.VCQ_STATUS_NT, TAPPR.VCQ_STATUS, "+
				" TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR, TAPPR.MAKER, TAPPR.VERIFIER, "+
				" TAPPR.INTERNAL_STATUS, To_Char(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED, "+
				" To_Char(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "+
				" TAPPR.COLUMNS_METADATA, TAPPR.HASH_VARIABLE_SCRIPT,TAPPR.QUERY_TYPE_AT, TAPPR.QUERY_TYPE "+
				" FROM VC_QUERIES TAPPR "+
				"Where UPPER(TAppr.QUERY_ID) = UPPER(?) ";
		Object lParams[] = {queryId};
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportGenerationVb vcReportGenerationVb = new VcReportGenerationVb();
				vcReportGenerationVb.setQueryId(rs.getString("QUERY_ID"));
				vcReportGenerationVb.setQueryDescription(rs.getString("QUERY_DESCRIPTION"));
				vcReportGenerationVb.setDatabaseType(rs.getString("DATABASE_TYPE"));
				vcReportGenerationVb.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				vcReportGenerationVb.setDatabaseConnectivityDetails1(rs.getString("STG_DATABASE_CONNECTIVITY1"));
				vcReportGenerationVb.setDatabaseConnectivityDetails2(rs.getString("STG_DATABASE_CONNECTIVITY2"));
				vcReportGenerationVb.setDatabaseConnectivityDetails3(rs.getString("STG_DATABASE_CONNECTIVITY3"));
				vcReportGenerationVb.setLookupDataLoading(rs.getString("LOOKUP_DATA_LOADING"));
				try {
					vcReportGenerationVb.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vcReportGenerationVb.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vcReportGenerationVb.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vcReportGenerationVb.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vcReportGenerationVb.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				vcReportGenerationVb.setVcqStatusNt(rs.getInt("VCQ_STATUS_NT"));
				vcReportGenerationVb.setVcqStatus(rs.getInt("VCQ_STATUS"));
				vcReportGenerationVb.setDbStatus(rs.getInt("VCQ_STATUS"));
				vcReportGenerationVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcReportGenerationVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcReportGenerationVb.setMaker(rs.getLong("MAKER"));
				vcReportGenerationVb.setVerifier(rs.getLong("VERIFIER"));
				vcReportGenerationVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vcReportGenerationVb.setDateCreation(rs.getString("DATE_CREATION"));
				vcReportGenerationVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vcReportGenerationVb.setColumnsMetadataXML(ValidationUtil.isValid(rs.getString("COLUMNS_METADATA"))?rs.getString("COLUMNS_METADATA"):"");
				vcReportGenerationVb.setHashVariableScript(ValidationUtil.isValid(rs.getString("HASH_VARIABLE_SCRIPT"))?rs.getString("HASH_VARIABLE_SCRIPT"):"");
				vcReportGenerationVb.setQueryType(rs.getString("QUERY_TYPE"));
				return vcReportGenerationVb;
			}
		};
		return getJdbcTemplate().query(sql,lParams,mapper);
	}

}
