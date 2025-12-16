package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang.StringEscapeUtils;
import org.springframework.dao.DataAccessException;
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
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.VisionUsersVb;
import com.vision.vb.WidgetVb;

public class WidgetDao extends AbstractDao<WidgetVb>{

	public String getQuery(String reportId){
		String sql = "select REPORT_ID, WIDGETS_QUERY  from RS_WIDGETS where report_Id='"+reportId+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("WIDGETS_QUERY"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	
	public String getDrillDownQuery(String reportId){
		String sql = "select REPORT_ID, DD_WIDGETS_QUERY  from RS_WIDGETS where report_Id='"+reportId+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("DD_WIDGETS_QUERY"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	
	public String getMinVisionBusinessDay(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("Select format(Min(BUSINESS_DATE),'dd-MMM-yyyy') StartDate From Vision_Business_Day WHERE Country-LE_Book = ? ",
				args,String.class);
	}
	
	public ArrayList<ReportStgVb> getAllWidgets() {
		setServiceDefaults();
		/*String sql = "Select T2.Date_Format,T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID,"
				+" DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER from report_suite t1, rs_widgets t2 where"
				+" t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 "
				+ "ORDER BY T2.DISPLAY_ORDER";*/
		String sql = "Select T2.Date_Format,T1.SCALLING_FACTOR,T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID,"
				+" DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER,REPORT_DESCRIPTION, T1.DISPLAY_TYPE from report_suite t1, rs_widgets t2 where"
				+" t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 "
				+ "ORDER BY T2.DISPLAY_ORDER";		
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
				widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
				widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
				widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
				widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
				widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
				widgetVb.setDataColumn8(rs.getString("MAKER"));
				widgetVb.setDataColumn9(rs.getString("VERIFIER"));
				widgetVb.setDataColumn13(rs.getString("Date_Format"));
				widgetVb.setDataColumn14(rs.getString("REPORT_DESCRIPTION"));
				widgetVb.setDataColumn15(rs.getString("DISPLAY_TYPE"));
				widgetVb.setDataColumn16(rs.getString("SCALLING_FACTOR"));
				return widgetVb;
			}
		};
		return (ArrayList<ReportStgVb>) getJdbcTemplate().query(sql, mapper);
	}
	
	public ArrayList<ReportStgVb> getWidgetsByAccess(){
		setServiceDefaults();
		final int intKeyFieldsCount = 2;
/*		String query = new String("with t as ("+
				"select CASE WHEN RWAccess.SUB_CATEGORY = 'NA' THEN "+
				"concatenate_list(CURSOR(SELECT DISTINCT SUB_CATEGORY FROM REPORT_SUITE RS WHERE RS.REPORT_CATEGORY = RWAccess.REPORT_CATEGORY "
				+ " AND REPORT_TYPE = 'W' AND RS_STATUS =0 ) ) "+
				"ELSE RWAccess.SUB_CATEGORY END  as SUB_CATEGORY FROM RS_ACCESS RWAccess, " +
				"Vision_Users_New VU where REPORT_CATEGORY = ? AND VISION_ID=? AND " +
				"RWAccess.RA_STATUS = 0 AND RWAccess.USER_GROUP - RWAccess.USER_PROFILE = VU.USER_GRP_PROFILE) "+
				"select ALPHA_SUB_TAB as REPORT_CATEGORY, ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = 453 AND ALPHA_SUB_TAB IN ( "+
				"select trim(x.column_value.extract('e/text()')) cols "+ 
				"from t t, table (xmlsequence(xmltype('<e><e>' || replace(t.SUB_CATEGORY,',','</e><e>')|| '</e></e>').extract('e/e'))) x) order by alpha_sub_Tab");*/
		
		String query = new String("SELECT T2.DATE_FORMAT,T1.SCALLING_FACTOR,T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID,"
		+ " DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER,REPORT_DESCRIPTION, T1.DISPLAY_TYPE "
		+ " FROM REPORT_SUITE T1, RS_WIDGETS T2, RS_ACCESS_NEW RA, VISION_USERS VU WHERE "
		+ " T1.REPORT_ID=T2.REPORT_ID AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 "
		+ " AND  (T1.REPORT_ID=RA.RS_ID or RA.RS_ID  = 'WIDGET') "
		+ " AND RA.USER_GROUP = VU.USER_GROUP"
		+ " AND RA.USER_PROFILE = VU.USER_PROFILE"
		+ " AND VU.VISION_ID = "+intCurrentUserId+" "
		+ " ORDER BY T2.DISPLAY_ORDER ");
		
		Object params[] = new Object[intKeyFieldsCount];
/*		params[0] = reportCategory;
		params[1] = intCurrentUserId;*/
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
					widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
					widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
					widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
					widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
					widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
					widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
					widgetVb.setDataColumn8(rs.getString("MAKER"));
					widgetVb.setDataColumn9(rs.getString("VERIFIER"));
					widgetVb.setDataColumn13(rs.getString("Date_Format"));
					widgetVb.setDataColumn14(rs.getString("REPORT_DESCRIPTION"));
					widgetVb.setDataColumn15(rs.getString("DISPLAY_TYPE"));
					widgetVb.setDataColumn16(rs.getString("SCALLING_FACTOR"));
					return widgetVb;
				}
			};
			return (ArrayList<ReportStgVb>) getJdbcTemplate().query(query, mapper);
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
	
	public List<ReportStgVb> getReportsBy(String reportCategory, String subCategory){
		setServiceDefaults();
		final int intKeyFieldsCount = 2;
		String query = new String("SELECT T2.Date_Format,T1.SCALLING_FACTOR,T1.REPORT_ID, T1.REPORT_DESCRIPTION, T1.REPORT_TITLE, T1.REPORT_CATEGORY_AT, T1.REPORT_CATEGORY, T1.SUB_CATEGORY_AT, "+
				"T1.SUB_CATEGORY, T1.LABEL_ROW_COUNT, T1.LABEL_COL_COUNT, T1.REP_PROCEDURE, T1.FILTER_STRING, " +
				"T1.PROMPT_ID_1, T1.PROMPT_ID_2, T1.PROMPT_ID_3, T1.PROMPT_ID_4, T1.PROMPT_ID_5, T1.PROMPT_ID_6, T1.ORIENTATION, T1.RS_STATUS_NT, " +
				"T1.RS_STATUS, T1.MAKER, T1.VERIFIER, T1.INTERNAL_STATUS, T1.DATE_LAST_MODIFIED, T1.DATE_CREATION, T1.RECORD_INDICATOR_NT, " +
				"T1.RECORD_INDICATOR, T1.REPORT_TYPE, T1.DISPLAY_TYPE, T1.DD_FLAG, T1.DD_REPORT_ID, T1.SCALLING_FACTOR, T1.TEMPLATE_NAME, T2.DOUBLE_WIDTH_FLAG, T2.DOUBLE_HEIGHT_FLAG " +
				"FROM REPORT_SUITE T1, RS_WIDGETS T2 WHERE T1.REPORT_CATEGORY = ? AND T1.SUB_CATEGORY = ? AND T1.RS_STATUS=0 AND " +
				"  T1.REPORT_ID=T2.REPORT_ID AND T1.REPORT_TYPE='W' ORDER BY T1.DISPLAY_ORDER ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportCategory;
		params[1] = subCategory;
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
					widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
					widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
					widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
					widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
					widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
					widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
					widgetVb.setDataColumn8(rs.getString("MAKER"));
					widgetVb.setDataColumn9(rs.getString("VERIFIER"));
					widgetVb.setDataColumn13(rs.getString("Date_Format"));
					widgetVb.setDataColumn16(rs.getString("SCALLING_FACTOR"));
					return widgetVb;
				}
			};
			return getJdbcTemplate().query(query, params, mapper);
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
	
	public ArrayList<ReportStgVb> getUserWidgets() {
		setServiceDefaults();
		/*String sql = "Select T1.REP_PROCEDURE, T3.SEQUENCE_NO, T3.SUB_SEQUENCE_NO, T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID, "
					+"DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER, T1.DISPLAY_TYPE from report_suite t1, " 
					+"rs_widgets t2,user_pref_reports t3  where T3.VISION_ID = ? AND "
					+"t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 AND t1.report_id=t3.report_id "
					+"ORDER BY T3.SUB_SEQUENCE_NO";
	*/	String sql = "Select t2.Date_Format,T1.REP_PROCEDURE, T3.SEQUENCE_NO, T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID, "
				+"DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER, T1.DISPLAY_TYPE,T1.REPORT_DESCRIPTION from report_suite t1, " 
				+"rs_widgets t2,user_pref_reports t3, RS_ACCESS_NEW RA, VISION_USERS VU  where T3.VISION_ID = ? AND "
				+"t1.report_id=t2.report_id AND REPORT_TYPE='W' "
				+ " AND  (T1.REPORT_ID=RA.RS_ID or RA.RS_ID  = 'WIDGET') "
				+ " AND t3.VISION_ID = VU.VISION_ID "
				+ " AND RA.USER_GROUP = VU.USER_GROUP"
				+ " AND RA.USER_PROFILE = VU.USER_PROFILE "
				+ " AND  RS_STATUS=0 AND RSW_STATUS=0 AND t1.report_id=t3.report_id "
				+"ORDER BY T3.SEQUENCE_NO";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
				widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
				widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
				widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
				widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
				widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
				widgetVb.setDataColumn8(rs.getString("MAKER"));
				widgetVb.setDataColumn9(rs.getString("VERIFIER"));
				widgetVb.setDataColumn10(rs.getString("SEQUENCE_NO"));
				widgetVb.setDataColumn11(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn12(rs.getString("DISPLAY_TYPE"));
				widgetVb.setDataColumn13(rs.getString("DATE_FORMAT"));
				widgetVb.setDataColumn14(rs.getString("REPORT_DESCRIPTION"));
				//widgetVb.setDataColumn13(rs.getString("SUB_SEQUENCE_NO"));
				return widgetVb;
			}
		};
		Object[] ags = {intCurrentUserId};
		return (ArrayList<ReportStgVb>) getJdbcTemplate().query(sql, ags, mapper);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecord(List<WidgetVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.SAVE;
		setServiceDefaults();
		try {
			//Delete all the current preferences and insert new preferences
			//Null parameter to take the Vision Id from Session Context
			doDeleteAppr(null);
				for(WidgetVb vObject : vObjects){
						retVal = doInsertionAppr(vObject);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
					   		exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
				}
								return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected int doInsertionAppr(WidgetVb vObject){
		String query = "Insert Into USER_PREF_REPORTS( " + 
				"VISION_ID, SEQUENCE_NO, REPORT_ID, USER_PREF_REPORT_STATUS_NT, USER_PREF_REPORT_STATUS, " + 
				" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {intCurrentUserId, vObject.getSequenceNo(), vObject.getReportId(),
			vObject.getUserPrefReportStatusNt(), vObject.getUserPrefReportStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicatr(),
			intCurrentUserId, intCurrentUserId, vObject.getInternalStatus()};
			
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(WidgetVb vObject){
		String query = "Delete From USER_PREF_REPORTS Where VISION_ID = ? " ;
		Object args[] = {intCurrentUserId};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "USER_PREF_REPORTS";
		serviceDesc = CommonUtils.getResourceManger().getString("userPrefReport");
		tableName = "USER_PREF_REPORTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	public String getVisionBusinessDayForExpAnalysis(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("select format(BUSINESS_DATE,'MMM-yyyy') BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY-LE_BOOK=?",
				args,String.class);
	}
	
	public String getDDReportDataForExportAsXMLString(WidgetVb widgetVb, final List<ColumnHeadersVb> columnHeaders, long min, long max) {
		String query = "";
		try{
			query = "SELECT T1.* FROM "+widgetVb.getTableName()+" T1 WHERE SORT_FIELD <="+max+" AND SORT_FIELD >"+min +" ORDER BY SORT_FIELD";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
				     while(rs.next()){
					    lResult.append("<tableRow>");
					    for(ColumnHeadersVb columnHeader:columnHeaders){
				    	    String value = "";
					    	if(columnHeader.getCaption().contains(","))
							{
						        String[] parts = columnHeader.getCaption().split(",");
								value = rs.getString(parts[0]);
							    if(value == null) value="";
							    lResult.append("<").append(parts[1]).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(parts[1]).append(">");
							}else{
								value = rs.getString(columnHeader.getCaption());
							    if(value == null) value="";
							    lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
							}
  					 }
					    try{
					    	String HEADERTITLE_TEXTValue = rs.getString("HEADERTITLE_TEXT");
							if(HEADERTITLE_TEXTValue == null) HEADERTITLE_TEXTValue=""; 
							lResult.append("<").append("headerText").append(">").append(StringEscapeUtils.escapeXml(HEADERTITLE_TEXTValue)).append("</").append("headerText").append(">");
						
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
//			ResultSet rs = cs.executeQuery();
	        cs.execute();
			//Comenting the below code bcos we dont need the return data. 
			//vObj.setErrorStatus(cs.getString(4));
			//vObj.setErrorMessage(cs.getString(5));
		    cs.close();
		}catch(Exception ex){
			ex.printStackTrace();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	
	public List<ColumnHeadersVb> getColumnHeaders(WidgetVb widgetVb) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, LABEL_ROW_NUM, LABEL_COL_NUM, CAPTION, COLUMN_WIDTH, COL_TYPE " +
				"FROM COLUMN_HEADERS_STG WHERE REPORT_ID = ? and SESSION_ID = ? ORDER BY 3,4");
		Object params[] = new Object[2];
		params[0] = widgetVb.getReportId(); 
		params[1] = widgetVb.getSessionId();
		try{
			return getJdbcTemplate().query(query, params, getColumnHeadersMapper());
		}catch(Exception ex){
			ex.printStackTrace(); 
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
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
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> callProcToPopulateDrillDownReportData(WidgetVb widgetVb) throws DataAccessException {
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		String query = "SELECT * from ?";
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());
			con = getConnection();
			if(ValidationUtil.isValid(widgetVb.getPromptString2())){
				cs = con.prepareCall("{call PR_RS_"+widgetVb.getReportId()+"1(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        	}else{
    			cs = con.prepareCall("{call PR_RS_"+widgetVb.getReportId()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        	}
			if(ValidationUtil.isValid(widgetVb.getSessionId())){
				sessionId = widgetVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis());
			}
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, sessionId);//Session Id
	        if(ValidationUtil.isValid(widgetVb.getPromptString2())){
		        cs.setString(3, widgetVb.getReportId()+"1");//Report Id
        	}else{
    	        cs.setString(3, widgetVb.getReportId());//Report Id
        	}
	    	
        	cs.setString(4, "1");//P_Scaling_Factor
        	cs.setString(5, widgetVb.getPromptString1());//P_Prompt_Value_1
        	if(ValidationUtil.isValid(widgetVb.getPromptString2())){
        		cs.setString(6, widgetVb.getPromptString2());//P_Prompt_Value_2	
        	}else{
        		cs.setString(6, "");//P_Prompt_Value_2
        	}
        	cs.setString(7, "");//P_Prompt_Value_3
        	cs.setString(8, "");//P_Prompt_Value_4
        	cs.setString(9, "");//P_Prompt_Value_5
        	cs.setString(10, "");//P_Prompt_Value_6
        	cs.setString(11, "");//P_Prompt_Value_7
        	cs.setString(12, "");//P_Prompt_Value_8
        	cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Table Name
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Status 
	          /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(15, java.sql.Types.VARCHAR); //Error Message
// 			ResultSet rs = cs.executeQuery();
	        cs.execute();
 			widgetVb.setSessionId(sessionId);
 			widgetVb.setReportId(widgetVb.getReportId());
 			if(ValidationUtil.isValid(widgetVb.getPromptString2())){
	 			widgetVb.setReportId(widgetVb.getReportId()+"1");
			}
 			widgetVb.setTableName(cs.getString(13));
 			widgetVb.setStatus(cs.getString(14));
 			widgetVb.setErrorMessage(cs.getString(15));
 		    cs.close();
		    
 		    if(widgetVb != null && "1".equalsIgnoreCase(widgetVb.getStatus())){
				return new ArrayList<ReportStgVb>(0);
		    }
		    if("1".equalsIgnoreCase(widgetVb.getStatus())){
		    	strErrorDesc = widgetVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(widgetVb.getStatus())){
		    	strErrorDesc = widgetVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(widgetVb != null && "0".equalsIgnoreCase(widgetVb.getStatus())){
		    	if(ValidationUtil.isValid(widgetVb.getTableName())){
					query = query.replace("?", widgetVb.getTableName());
				}
		    	return getJdbcTemplate().query(query, getMapperData(widgetVb));
			}else if(widgetVb != null && "1".equalsIgnoreCase(widgetVb.getStatus())){
				return new ArrayList<ReportStgVb>(0);
			}
			throw new RuntimeCustomException(widgetVb.getErrorMessage());
		}catch(SQLException ex){
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","",ex));
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> getWidgetReportProc1(WidgetVb widgetVb) throws DataAccessException {
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		String query = "SELECT * from ?";
		try{
			  
			String sessionId = String.valueOf(System.nanoTime());
			con = getConnection();
			if(ValidationUtil.isValid(widgetVb.getPromptString2())){
				cs = con.prepareCall("{call PR_RS_"+widgetVb.getReportId()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        	}else{
    			cs = con.prepareCall("{call PR_RS_"+widgetVb.getReportId()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        	}
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, sessionId);//Session Id
	        if(ValidationUtil.isValid(widgetVb.getPromptString2())){
    	        cs.setString(3, widgetVb.getReportId());//Report Id
        	}else{
    	        cs.setString(3, widgetVb.getReportId());//Report Id
        	}
        	cs.setString(4, "1");//P_Scaling_Factor
        	cs.setString(5, widgetVb.getPromptString1());//P_Prompt_Value_1
        	if(ValidationUtil.isValid(widgetVb.getPromptString2())){
        		cs.setString(6, widgetVb.getPromptString2());//P_Prompt_Value_2
        	}else{
        		cs.setString(6, widgetVb.getPromptString2());//P_Prompt_Value_2
        	}
        	cs.setString(7, "");//P_Prompt_Value_3
        	cs.setString(8, "");//P_Prompt_Value_4
        	cs.setString(9, "");//P_Prompt_Value_5
        	cs.setString(10, "");//P_Prompt_Value_6
        	cs.setString(11, "");//P_Prompt_Value_7
        	cs.setString(12, "");//P_Prompt_Value_8
        	cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Table Name
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Status 
	          /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(15, java.sql.Types.VARCHAR); //Error Message
// 			ResultSet rs = cs.executeQuery();
	        cs.execute();
 			widgetVb.setSessionId(sessionId);
 			widgetVb.setReportId(widgetVb.getReportId());
 			widgetVb.setTableName(cs.getString(13));
 			widgetVb.setStatus(cs.getString(14));
 			widgetVb.setErrorMessage(cs.getString(15));
 		    cs.close();
		    
 		    if(widgetVb != null && "1".equalsIgnoreCase(widgetVb.getStatus())){
				return new ArrayList<ReportStgVb>(0);
		    }
		    if("1".equalsIgnoreCase(widgetVb.getStatus())){
		    	strErrorDesc = widgetVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(widgetVb.getStatus())){
		    	strErrorDesc = widgetVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(widgetVb != null && "0".equalsIgnoreCase(widgetVb.getStatus())){
		    	if(ValidationUtil.isValid(widgetVb.getTableName())){
					query = query.replace("?", widgetVb.getTableName());
				}
		    	return getJdbcTemplate().query(query, getMapperData(widgetVb));
			}else if(widgetVb != null && "1".equalsIgnoreCase(widgetVb.getStatus())){
				return new ArrayList<ReportStgVb>(0);
			}
			throw new RuntimeCustomException(widgetVb.getErrorMessage());
		}catch(SQLException ex){
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","",ex));
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> getWidgetReportProc(WidgetVb widgetVb) throws DataAccessException {
		Connection con = null;
		strCurrentOperation = "Prompts";
		CallableStatement cs =  null;
		String query = "SELECT * from ?";
		try{
			  
			String sessionId = String.valueOf(System.nanoTime());
			con = getConnection();
			if(ValidationUtil.isValid(widgetVb.getPromptString2())){
				cs = con.prepareCall("{call PR_RS_"+widgetVb.getReportId()+"1(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        	}else{
    			cs = con.prepareCall("{call PR_RS_"+widgetVb.getReportId()+"(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
        	}
			cs.setString(1, String.valueOf(intCurrentUserId));//VisionId
	        cs.setString(2, sessionId);//Session Id
	        if(ValidationUtil.isValid(widgetVb.getPromptString2())){
		        cs.setString(3, widgetVb.getReportId()+"1");//Report Id
        	}else{
    	        cs.setString(3, widgetVb.getReportId());//Report Id
        	}
        	cs.setString(4, "1");//P_Scaling_Factor
        	cs.setString(5, widgetVb.getPromptString1());//P_Prompt_Value_1
        	if(ValidationUtil.isValid(widgetVb.getPromptString2())){
        		cs.setString(6, widgetVb.getPromptString2());//P_Prompt_Value_2	
        	}else{
        		cs.setString(6, "");//P_Prompt_Value_2
        	}
        	cs.setString(7, "");//P_Prompt_Value_3
        	cs.setString(8, "");//P_Prompt_Value_4
        	cs.setString(9, "");//P_Prompt_Value_5
        	cs.setString(10, "");//P_Prompt_Value_6
        	cs.setString(11, "");//P_Prompt_Value_7
        	cs.setString(12, "");//P_Prompt_Value_8
        	cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Table Name
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Status 
	          /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(15, java.sql.Types.VARCHAR); //Error Message
// 			ResultSet rs = cs.executeQuery();
 			cs.execute();
 			
 			widgetVb.setSessionId(sessionId);
 			widgetVb.setReportId(widgetVb.getReportId());
 			widgetVb.setTableName(cs.getString(13));
 			widgetVb.setStatus(cs.getString(14));
 			widgetVb.setErrorMessage(cs.getString(15));
 			cs.close();
		    
 		    if(widgetVb != null && "1".equalsIgnoreCase(widgetVb.getStatus())){
				return new ArrayList<ReportStgVb>(0);
		    }
		    if("1".equalsIgnoreCase(widgetVb.getStatus())){
		    	strErrorDesc = widgetVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if("-1".equalsIgnoreCase(widgetVb.getStatus())){
		    	strErrorDesc = widgetVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		    if(widgetVb != null && "0".equalsIgnoreCase(widgetVb.getStatus())){
		    	if(ValidationUtil.isValid(widgetVb.getTableName())){
					query = query.replace("?", widgetVb.getTableName());
					query = query + " ORDER BY SORT_FIELD";
				}
		    	return getJdbcTemplate().query(query, getMapperData(widgetVb));
			}else if(widgetVb != null && "1".equalsIgnoreCase(widgetVb.getStatus())){
				return new ArrayList<ReportStgVb>(0);
			}
			throw new RuntimeCustomException(widgetVb.getErrorMessage());
		}catch(SQLException ex){
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException("","",ex));
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	
	protected RowMapper getMapperData(final WidgetVb widgetVbPrompt){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setSessionId(widgetVbPrompt.getSessionId());
				if("WIDG0012".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("RATIO_1"));
					widgetVb.setDataColumn1(rs.getString("MIN_RANGE1"));
					widgetVb.setDataColumn2(rs.getString("MAX_RANGE1"));
					widgetVb.setCaptionColumn2(rs.getString("RATIO_2"));
					widgetVb.setDataColumn3(rs.getString("MIN_RANGE2"));
					widgetVb.setDataColumn4(rs.getString("MAX_RANGE2"));
					widgetVb.setCaptionColumn3(rs.getString("RATIO_3"));
					widgetVb.setDataColumn5(rs.getString("MIN_RANGE3"));
					widgetVb.setDataColumn6(rs.getString("MAX_RANGE3"));
					widgetVb.setCaptionColumn4(rs.getString("CATEGORY"));
					widgetVb.setCaptionColumn5(rs.getString("MARGIN"));
				}else if("WIDG0026".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){ //Deposit Trend Analysis
					widgetVb.setDataColumn1(rs.getString("vision_ouc"));
					widgetVb.setDataColumn2(rs.getString("product_codes"));
					widgetVb.setDataColumn3(rs.getString("EOP_BALANCE"));
					widgetVb.setDataColumn4(rs.getString("AVG_BALANCE"));
					widgetVb.setDataColumn5(rs.getString("Interest_Income"));
				}else if("WIDG0026".equalsIgnoreCase(widgetVbPrompt.getReportId())){ //Deposit Trend Analysis
					widgetVb.setDataColumn1(rs.getString("DISPLAY_PERIOD"));
					widgetVb.setDataColumn2(rs.getString("MGT_LINE"));
					widgetVb.setDataColumn3(rs.getString("MGT_LINE_SHORT_DESC"));
					widgetVb.setDataColumn4(rs.getString("AMOUNT"));
					widgetVb.setDataColumn5(rs.getString("DD_KEY"));
				}else if("WIDG0016".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("STAFF_EXPENSES"));
					widgetVb.setDataColumn3(rs.getString("PREMISES_EXPENSE"));
					widgetVb.setDataColumn4(rs.getString("OPERATING_EXPENSES"));
					widgetVb.setDataColumn5(rs.getString("Allocations"));
					widgetVb.setDataColumn6(rs.getString("TOTAL_DIRECT_EXP_ACT"));
					widgetVb.setDataColumn7(rs.getString("TOTAL_DIRECT_EXP_BUD"));
					widgetVb.setDataColumn8(rs.getString("VARIANCE"));
					widgetVb.setDataColumn9(rs.getString("VARIANCE_PERCENTAGE"));
				}else if("WIDG0016".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("DATA_SOURCE_DESC"));
					widgetVb.setDataColumn2(rs.getString("SORT_PERIOD"));
					widgetVb.setDataColumn3(rs.getString("PERIOD"));
					widgetVb.setDataColumn4(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn5(rs.getString("PL_BALANCE"));
				}else if("WIDG0001".equalsIgnoreCase(widgetVbPrompt.getReportId()) && !ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("FRL_CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("FRL_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("TODAY"));
					widgetVb.setDataColumn4(rs.getString("YESTERDAY"));
					widgetVb.setDataColumn5(rs.getString("VARIANCE"));
					widgetVb.setDataColumn6(rs.getString("TODAY_DATE"));
					widgetVb.setDataColumn7(rs.getString("YESTERDAY_DATE"));
					widgetVb.setDataColumn8(rs.getString("DD_KEY"));
				}else if("WIDG0001".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					 widgetVb.setDataColumn1(rs.getString("FRL_LINE_BS"));
				     widgetVb.setDataColumn2(rs.getString("VISION_OUC"));
				     widgetVb.setDataColumn8(rs.getString("TRAN_CCY"));
				     widgetVb.setDataColumn3(rs.getString("TODAY"));
				     widgetVb.setDataColumn4(rs.getString("YESTERDAY"));
				     widgetVb.setDataColumn5(rs.getString("VARRIANCE"));
				     widgetVb.setDataColumn6(rs.getString("TODAY_DATE"));
				     widgetVb.setDataColumn7(rs.getString("YESTERDAY_DATE"));
				}else if("WIDG0005".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("DATE1"));
					widgetVb.setDataColumn2(rs.getString("PRODUCT"));
					widgetVb.setDataColumn3(rs.getString("OPENED_TODAY"));
					widgetVb.setDataColumn4(rs.getString("CLOSED_TODAY"));
					widgetVb.setDataColumn5(rs.getString("OPENED_MTD"));
					widgetVb.setDataColumn6(rs.getString("CLOSED_MTD"));
				}else if("WIDG0028".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("PRODUCT"));
					widgetVb.setDataColumn3(rs.getString("EOP_Current_Month"));
					widgetVb.setDataColumn4(rs.getString("AVG_Current_Month"));
					widgetVb.setDataColumn5(rs.getString("EOP_Previous_Month"));
					widgetVb.setDataColumn6(rs.getString("AVG_Previous_Month"));
					widgetVb.setDataColumn7(rs.getString("variance"));
					widgetVb.setDataColumn8(rs.getString("VARIANCE_PERCENTAGE"));
				}else if("WIDG0028".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("MGT_LINE"));
					widgetVb.setDataColumn2(rs.getString("DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("CURRENT_MONTH"));
					widgetVb.setDataColumn4(rs.getString("PREVIOUS_MONTH"));
					widgetVb.setDataColumn5(rs.getString("VAR"));
					widgetVb.setCaptionColumn1(rs.getString("CUR_MTH"));
					widgetVb.setCaptionColumn2(rs.getString("PRV_MTH"));
				}else if("WIDG0027".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("vision_ouc"));
					widgetVb.setDataColumn2(rs.getString("product_codes"));
					widgetVb.setDataColumn3(rs.getString("EOP_balance_current_month"));
					widgetVb.setDataColumn4(rs.getString("Avg_balance_current_month"));
					widgetVb.setDataColumn5(rs.getString("EOP_balance_previous_month"));
					widgetVb.setDataColumn6(rs.getString("Avg_balance_previous_month"));
					widgetVb.setDataColumn7(rs.getString("VARIANCE"));
					widgetVb.setDataColumn8(rs.getString("VARIANCE_PERCENTAGE"));
				}else if("WIDG0027".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("MRL_LINE"));
					widgetVb.setDataColumn2(rs.getString("DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("CURRENT_MONTH"));
					widgetVb.setDataColumn4(rs.getString("PREVIOUS_MONTH"));
					widgetVb.setDataColumn5(rs.getString("VAR"));
					widgetVb.setCaptionColumn1(rs.getString("CUR_MTH"));
					widgetVb.setCaptionColumn2(rs.getString("PRV_MTH"));
				}else if("WIDG0029".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("product"));
					widgetVb.setDataColumn3(rs.getString("Current_Month"));
					widgetVb.setDataColumn4(rs.getString("Previous_Month"));
					widgetVb.setDataColumn5(rs.getString("SMPY"));
					widgetVb.setDataColumn6(rs.getString("VARIANCE"));
					widgetVb.setDataColumn7(rs.getString("VARIANCE_PERCENTAGE"));
					/*widgetVb.setDataColumn7(rs.getString("CUR_MTH"));
					widgetVb.setDataColumn8(rs.getString("VARIANCE"));*/
				}else if("WIDG0029".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("MGT_LINE"));
					widgetVb.setDataColumn2(rs.getString("DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("CURRENT_MONTH"));
					widgetVb.setDataColumn4(rs.getString("PREVIOUS_MONTH"));
					widgetVb.setDataColumn5(rs.getString("SMPY"));
					widgetVb.setCaptionColumn1(rs.getString("CUR_MTH"));
					widgetVb.setCaptionColumn2(rs.getString("PRV_MTH"));
				}else if("WIDG0003".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setCaptionColumn1(rs.getString("Product_Code"));
					widgetVb.setDataColumn1(rs.getString("Interest_Income"));
					widgetVb.setDataColumn2(rs.getString("FEE_COMM_Income"));
					widgetVb.setDataColumn3(rs.getString("Other_Income"));
					widgetVb.setDataColumn4(rs.getString("Total_Income_ACT"));
					widgetVb.setDataColumn5(rs.getString("Total_Income_BUD"));
					widgetVb.setDataColumn6(rs.getString("Variance"));
					widgetVb.setDataColumn7(rs.getString("Variance_Percentage"));
				}else if("WIDG0003".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("DataSource_Desc"));
					widgetVb.setCaptionColumn2(rs.getString("SBU_Desc"));
					widgetVb.setCaptionColumn3(rs.getString("DATA_SOURCE"));
					widgetVb.setDataColumn1(rs.getString("Balance"));
					widgetVb.setDataColumn3(rs.getString("ToolText_Balance"));
					widgetVb.setDataColumn2(rs.getString("Vision_SBU"));
				}else if("WIDG0026".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("DISPLAY_PERIOD"));
					widgetVb.setDataColumn2(rs.getString("MGT_LINE"));
					widgetVb.setDataColumn3(rs.getString("MGT_LINE_SHORT_DESC"));
					widgetVb.setDataColumn4(rs.getString("AMOUNT"));
				}else if("WIDG0024".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setCaptionColumn1(rs.getString("PRODUCT"));
					widgetVb.setCaptionColumn2(rs.getString("EOP_BALANCE"));
					widgetVb.setCaptionColumn3(rs.getString("AVERAGE_BALANCE"));
					widgetVb.setCaptionColumn4(rs.getString("INTEREST_EXPENSE_ACT"));
					widgetVb.setDataColumn1(rs.getString("INTEREST_EXPENSE_BUD"));
					widgetVb.setDataColumn2(rs.getString("VARIANCE"));
					widgetVb.setDataColumn3(rs.getString("VARIANCE_PERCENTAGE"));
				}else if("WIDG0024".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("MGT_LINE"));
					widgetVb.setCaptionColumn2(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setCaptionColumn3(rs.getString("AMOUNT"));
				}else if("WIDG0025".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setCaptionColumn1(rs.getString("PRODUCT"));
					widgetVb.setCaptionColumn2(rs.getString("EOP_BALANCE"));
					widgetVb.setCaptionColumn3(rs.getString("AVERAGE_BALANCE"));
					widgetVb.setCaptionColumn4(rs.getString("INTEREST_EXPENSE_ACT"));
					widgetVb.setCaptionColumn5(rs.getString("INTEREST_EXPENSE_BUD"));
					widgetVb.setCaptionColumn6(rs.getString("VARIANCE"));
					widgetVb.setDataColumn1(rs.getString("VARIANCE_PERCENTAGE"));	
				}else if("WIDG0025".equalsIgnoreCase(widgetVbPrompt.getReportId()) ){
					widgetVb.setCaptionColumn1(rs.getString("MGT_LINE"));
					widgetVb.setCaptionColumn2(rs.getString("MGT_LINE_SHORT_DESC"));
					widgetVb.setCaptionColumn3(rs.getString("AMOUNT"));
				}else if("WIDG0004".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("RATIO_1"));
					widgetVb.setDataColumn1(rs.getString("MIN_RANGE1"));
					widgetVb.setDataColumn2(rs.getString("MAX_RANGE1"));
					widgetVb.setCaptionColumn2(rs.getString("RATIO_2"));
					widgetVb.setDataColumn3(rs.getString("MIN_RANGE2"));
					widgetVb.setDataColumn4(rs.getString("MAX_RANGE2"));
					widgetVb.setCaptionColumn3(rs.getString("RATIO_3"));
					widgetVb.setDataColumn5(rs.getString("MIN_RANGE3"));
					widgetVb.setDataColumn6(rs.getString("MAX_RANGE3"));
					widgetVb.setCaptionColumn4(rs.getString("CATEGORY"));
					widgetVb.setCaptionColumn5(rs.getString("MARGIN"));
				}else if("WIDG0007".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("INTEREST_INCOME"));
					widgetVb.setDataColumn2(rs.getString("OTHER_INCOME"));
					widgetVb.setDataColumn3(rs.getString("TOTAL_INCOME"));
					widgetVb.setDataColumn4(rs.getString("INTEREST_EXPENSE"));
					widgetVb.setDataColumn5(rs.getString("DIRECT_EXPENSE"));
					widgetVb.setDataColumn6(rs.getString("TOTAL_EXPENSE"));
					widgetVb.setDataColumn7(rs.getString("NET_INCOME"));
					widgetVb.setCaptionColumn1("Waterfall Chart - Company Profit");
					widgetVb.setDataColumn8(rs.getString("COLUMN_1"));
					widgetVb.setDataColumn9(rs.getString("COLUMN_2"));
					widgetVb.setDataColumn10(rs.getString("COLUMN_3"));
					widgetVb.setDataColumn11(rs.getString("COLUMN_4"));
					widgetVb.setDataColumn12(rs.getString("COLUMN_5"));
					widgetVb.setDataColumn13(rs.getString("COLUMN_6"));
					widgetVb.setDataColumn14(rs.getString("COLUMN_7"));
				}else if("WIDG0006".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){ //Top 5deals of the day
					widgetVb.setDataColumn1(rs.getString("PRODUCT"));
					widgetVb.setDataColumn2(rs.getString("Vision_Sbu"));
					widgetVb.setDataColumn3(rs.getString("Eop_Balance"));
				}else if("WIDG0006".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("CUSTOMER_ID"));
					widgetVb.setDataColumn2(rs.getString("CONTRACT_ID"));
					widgetVb.setDataColumn3(rs.getString("ACCOUNT_NAME"));
					widgetVb.setDataColumn4(rs.getString("PRODUCT"));
					widgetVb.setDataColumn5(rs.getString("PRODUCT_DESCRIPTION"));
					widgetVb.setDataColumn6(rs.getString("ABS_MOVEMENT"));
					widgetVb.setDataColumn7(rs.getString("MOVEMENT"));
					widgetVb.setDataColumn8(rs.getString("DD_Key"));
					widgetVb.setDataColumn9(rs.getString("MOVEMENT_Per"));
				}else if("WIDG0014".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){//Top 5deals of the day
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("Interest_Income"));
					widgetVb.setDataColumn3(rs.getString("FEE_COMM_Income"));
					widgetVb.setDataColumn4(rs.getString("Other_Income"));
					widgetVb.setDataColumn5(rs.getString("Total_Income_ACT"));
					widgetVb.setDataColumn6(rs.getString("Total_Income_BUD"));
					widgetVb.setDataColumn7(rs.getString("VARIANCE"));
					widgetVb.setDataColumn8(rs.getString("Variance_Percentage"));
				}else if("WIDG0014".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("DATA_SOURCE_DESC"));
					widgetVb.setDataColumn2(rs.getString("SORT_PERIOD"));
					widgetVb.setDataColumn3(rs.getString("PERIOD"));
					widgetVb.setDataColumn4(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn5(rs.getString("PL_Balance"));
				}else if("WIDG0015".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("Interest_Income"));
					widgetVb.setDataColumn3(rs.getString("FEE_COMM_Income"));
					widgetVb.setDataColumn4(rs.getString("Other_Income"));
					widgetVb.setDataColumn5(rs.getString("Total_Income"));
					widgetVb.setDataColumn6(rs.getString("Interest_Exp"));
					widgetVb.setDataColumn7(rs.getString("Direct_Exp"));
					widgetVb.setDataColumn8(rs.getString("Allocations"));
					widgetVb.setDataColumn9(rs.getString("Total_Exp"));
					widgetVb.setDataColumn10(rs.getString("INC_Vs_EXP"));
				}else if("WIDG0015".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("DATA_SOURCE_DESC"));
					widgetVb.setDataColumn2(rs.getString("SORT_PERIOD"));
					widgetVb.setDataColumn3(rs.getString("PERIOD"));
					widgetVb.setDataColumn4(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn5(rs.getString("PL_Balance"));
				}else if("WIDG0002".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("MTD"));
					widgetVb.setDataColumn4(rs.getString("FORECAST"));
					widgetVb.setDataColumn5(rs.getString("VARIANCE"));
					widgetVb.setDataColumn3(rs.getString("Variance1"));
				}else if("WIDG0002".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("MTD"));
					widgetVb.setDataColumn3(rs.getString("FORECAST"));
					widgetVb.setDataColumn4(rs.getString("VARIANCE"));
					widgetVb.setDataColumn5(rs.getString("VARIANCE1"));
					widgetVb.setDataColumn6(rs.getString("DD_KEY"));
				}else if("WIDG0009".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_SBU"));
					widgetVb.setDataColumn2(rs.getString("Interest_Income"));
					widgetVb.setDataColumn3(rs.getString("Other_income"));
					widgetVb.setDataColumn4(rs.getString("Total_income"));
					widgetVb.setDataColumn5(rs.getString("Interest_expense"));
					widgetVb.setDataColumn6(rs.getString("Direct_Expense"));
					widgetVb.setDataColumn7(rs.getString("Total_expense"));
					widgetVb.setDataColumn8(rs.getString("net_income"));
					widgetVb.setDataColumn9(rs.getString("Efficiency"));
					widgetVb.setDataColumn10(rs.getString("vision_ouc"));
				}else if("WIDG0009".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("OUC_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("EFFICIENCY1"));
				}else if("WIDG0013".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("AMOUNT"));
				}else if("WIDG0008".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn2(rs.getString("PRODUCTS"));
					widgetVb.setDataColumn3(rs.getString("TOTAL_LOANS"));
					widgetVb.setDataColumn4(rs.getString("TOTAL_DEPOSITS"));
					widgetVb.setDataColumn5(rs.getString("INTEREST_INCOME"));
					widgetVb.setDataColumn6(rs.getString("FEE_COMM_INCOME"));
					widgetVb.setDataColumn7(rs.getString("OTHER_INCOME"));
					widgetVb.setDataColumn8(rs.getString("TOTAL_INCOME"));
					widgetVb.setDataColumn9(rs.getString("INTEREST_EXPENSE"));
					widgetVb.setDataColumn10(rs.getString("DIRECT_EXPENSE"));
					widgetVb.setDataColumn11(rs.getString("ALLOCATIONS"));
					widgetVb.setDataColumn12(rs.getString("NET_INCOME"));
					widgetVb.setDataColumn13(rs.getString("FTP_PAID"));
					widgetVb.setDataColumn14(rs.getString("FTP_RECEIVED"));
				}else if("WIDG0008".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("OUC_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("NET_INCOME1"));
				}else if("WIDG0020".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					//widgetVb.setDataColumn1(rs.getString("OUC_Description"));
					widgetVb.setDataColumn2(rs.getString("VISION_SBU"));
					widgetVb.setDataColumn3(rs.getString("PRODUCT"));
					widgetVb.setDataColumn4(rs.getString("Interest_Expenses"));
					widgetVb.setDataColumn5(rs.getString("Staff_Expenses"));
					widgetVb.setDataColumn6(rs.getString("Premises_Expenses"));
					widgetVb.setDataColumn7(rs.getString("Other_Operating_Expenses"));
					widgetVb.setDataColumn8(rs.getString("Total_Expenses"));
					widgetVb.setDataColumn9(rs.getString("Allocations"));
				}else if("WIDG0020".equalsIgnoreCase(widgetVbPrompt.getReportId()) ){
					widgetVb.setDataColumn1(rs.getString("OUC_Description"));
					widgetVb.setDataColumn2(rs.getString("DIRECT_EXP"));
					widgetVb.setDataColumn3(rs.getString("Vision_OUC"));
				}else if("WIDG0018".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){//Top / Bottom Relationship Managers (MTD)
					/*widgetVb.setDataColumn1(rs.getString("RM"));
					widgetVb.setDataColumn2(rs.getString("CUSTOMER_NAME"));
					widgetVb.setDataColumn3(rs.getString("PRODUCT"));
					widgetVb.setDataColumn4(rs.getString("Interest_Income"));
					widgetVb.setDataColumn5(rs.getString("Fees_Commission"));
					widgetVb.setDataColumn6(rs.getString("Comm_Fx"));
					widgetVb.setDataColumn7(rs.getString("Other_Income"));
					widgetVb.setDataColumn8(rs.getString("Interest_Expense"));
					widgetVb.setDataColumn9(rs.getString("Direct_Expense"));
					widgetVb.setDataColumn10(rs.getString("Net_Income"));*/
					widgetVb.setDataColumn1(rs.getString("CUSTOMER_NAME"));
					widgetVb.setDataColumn2(rs.getString("TOTAL_LOANS"));
					widgetVb.setDataColumn3(rs.getString("TOTAL_DEPOSITS"));
					widgetVb.setDataColumn4(rs.getString("INTEREST_INCOME"));
			    	widgetVb.setDataColumn5(rs.getString("FEE_COMM_INCOME"));
					widgetVb.setDataColumn6(rs.getString("OTHER_INCOME"));
					widgetVb.setDataColumn7(rs.getString("TOTAL_INCOME"));
					widgetVb.setDataColumn8(rs.getString("INTEREST_EXPENSE"));
					widgetVb.setDataColumn9(rs.getString("DIRECT_EXPENSE"));
					widgetVb.setDataColumn10(rs.getString("ALLOCATIONS"));
					widgetVb.setDataColumn11(rs.getString("NET_INCOME"));
					widgetVb.setDataColumn12(rs.getString("FTP_PAID"));
					widgetVb.setDataColumn13(rs.getString("FTP_RECEIVED"));
				}else if("WIDG0018".equalsIgnoreCase(widgetVbPrompt.getReportId())){//Top / Bottom Relationship Managers (MTD)
					widgetVb.setDataColumn1(rs.getString("ACCOUNT_OFFICER"));
					widgetVb.setDataColumn2(rs.getString("AO_NAME"));
					widgetVb.setDataColumn3(rs.getString("NET_INCOME1"));
				}else if("WIDG0010".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("vision_ouc"));
					widgetVb.setDataColumn2(rs.getString("vision_sbu"));
					widgetVb.setDataColumn3(rs.getString("Interest_Income"));
					widgetVb.setDataColumn4(rs.getString("Other_Income"));
					widgetVb.setDataColumn5(rs.getString("Total_Income"));
					widgetVb.setDataColumn6(rs.getString("Total_Expenses"));
					widgetVb.setDataColumn7(rs.getString("Net_Income_A"));
					widgetVb.setDataColumn8(rs.getString("Net_Income_B"));
					widgetVb.setDataColumn9(rs.getString("Variance"));
					widgetVb.setDataColumn10(rs.getString("VARIANCE_PERCENTAGE"));
				}else if("WIDG0010".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("REGION_PROVINCE"));
					widgetVb.setDataColumn2(rs.getString("Region_Province_Desc"));
					widgetVb.setDataColumn3(rs.getString("NET_INCOME"));
				}else if("WIDG0017".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("BRANCH"));
					widgetVb.setDataColumn2(rs.getString("ACCOUNT_NO"));
					widgetVb.setDataColumn3(rs.getString("PRODUCT"));
					widgetVb.setDataColumn4(rs.getString("AVG"));
					widgetVb.setDataColumn5(rs.getString("FEE"));
					widgetVb.setDataColumn6(rs.getString("Commission"));
					widgetVb.setDataColumn7(rs.getString("Other_Income"));
					widgetVb.setDataColumn8(rs.getString("FTP"));
					widgetVb.setDataColumn9(rs.getString("FX"));
					widgetVb.setDataColumn10(rs.getString("Income_EXP"));
					widgetVb.setDataColumn11(rs.getString("Net_Income"));
				}else if("WIDG0017".equalsIgnoreCase(widgetVbPrompt.getReportId()) ){
					widgetVb.setDataColumn1(rs.getString("CUSTOMER_NAME"));
					widgetVb.setDataColumn2(rs.getString("CUSTOMER"));
					widgetVb.setDataColumn3(rs.getString("NET_INCOME"));
					widgetVb.setDataColumn4(rs.getString("AO_NAME"));
				}else if("WIDG0019".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("NORMAL"));
					widgetVb.setDataColumn3(rs.getString("WATCH"));
					widgetVb.setDataColumn4(rs.getString("SUB_STANDARD"));
			    	widgetVb.setDataColumn5(rs.getString("DOUBTFUL"));
					widgetVb.setDataColumn6(rs.getString("LOSS"));
					widgetVb.setDataColumn7(rs.getString("NOT_APPLICABLE"));
					widgetVb.setDataColumn8(rs.getString("TOTAL"));
				}else if("WIDG0019".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("CB_ORG_DESCRIPTION"));
					widgetVb.setDataColumn2(rs.getString("CB_ORG_CODE"));
					widgetVb.setDataColumn3(rs.getString("AMOUNT"));
					widgetVb.setDataColumn4(rs.getString("Rnk"));
				}else if("WIDG0021".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("TOTAL_INCOME"));
					widgetVb.setDataColumn2(rs.getString("EBIT"));
					widgetVb.setDataColumn3(rs.getString("PBT"));
					widgetVb.setDataColumn4(rs.getString("NET_PROFIT"));
					widgetVb.setCaptionColumn1(rs.getString("COLUMN1"));
					widgetVb.setCaptionColumn2(rs.getString("COLUMN2"));
					widgetVb.setCaptionColumn3(rs.getString("COLUMN3"));
					widgetVb.setCaptionColumn4(rs.getString("COLUMN4"));
				}else if("WIDG0011".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("TOTAL_REVENUE"));
				}else if("WIDG0030".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("Line_Description"));
					widgetVb.setDataColumn2(rs.getString("Ratio"));
				}else if("WIDG0031".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("SBU"));
					widgetVb.setDataColumn1(rs.getString("Asset_Current_Day"));
					if(ValidationUtil.isValid(rs.getString("Asset_Growth_Perct")))
						widgetVb.setDataColumn2(rs.getString("Asset_Growth_Perct"));
					else
						widgetVb.setDataColumn2("-");
					widgetVb.setDataColumn3(rs.getString("Liability_Current_Day"));
					if(ValidationUtil.isValid(rs.getString("Liability_Growth_Perct")))
						widgetVb.setDataColumn4(rs.getString("Liability_Growth_Perct"));
					else
						widgetVb.setDataColumn4("-");
				}else if("WIDG0032".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("Description"));
					widgetVb.setDataColumn1(rs.getString("Actual_Growth_perct"));
				}else if("WIDG0033".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("TRANSACTION_CHANNEL"));
					widgetVb.setDataColumn1(rs.getString("CUST_Growth"));
					widgetVb.setDataColumn2(rs.getString("TRAN_Growth"));
					widgetVb.setDataColumn3(rs.getString("CURR_CUST_COUNT"));
					widgetVb.setDataColumn4(rs.getString("CURR_Trans_Count"));
				}else if("WIDG0034".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setCaptionColumn1(rs.getString("Description"));
					widgetVb.setCaptionColumn2(rs.getString("Category"));
					if(ValidationUtil.isValid(rs.getString("Budget_Growth_perct")))
						widgetVb.setDataColumn1(rs.getString("Budget_Growth_perct"));
					else
						widgetVb.setDataColumn1("-");
					if(ValidationUtil.isValid(rs.getString("Actual_Growth_perct")))
						widgetVb.setDataColumn2(rs.getString("Actual_Growth_perct"));
					else
						widgetVb.setDataColumn2("-");
				}else if("WIDG0050".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("Vision_OUC"));
					widgetVb.setDataColumn3(rs.getString("Avg_CM"));
					widgetVb.setDataColumn4(rs.getString("Avg_Budget"));
					widgetVb.setDataColumn5(rs.getString("Achieved1"));
					widgetVb.setDataColumn6(rs.getString("PNL_CM"));
					widgetVb.setDataColumn7(rs.getString("PNL_Budget"));
					widgetVb.setDataColumn8(rs.getString("Achieved2"));
					widgetVb.setDataColumn9(rs.getString("Yield"));
				}else if("WIDG0050".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("Mgt_Line_Description"));
					widgetVb.setDataColumn2(rs.getString("Volume"));
					widgetVb.setDataColumn3(rs.getString("Budget"));
					widgetVb.setDataColumn4(rs.getString("Achieved1"));
					widgetVb.setDataColumn5(rs.getString("PL"));
					widgetVb.setDataColumn6(rs.getString("PLBudget"));
					widgetVb.setDataColumn7(rs.getString("Achieved2"));
					widgetVb.setDataColumn8(rs.getString("Yield"));
					widgetVb.setDataColumn9(rs.getString("Mgt_Line"));
				}else if("WIDG0049".equalsIgnoreCase(widgetVbPrompt.getReportId()) && ValidationUtil.isValid(widgetVbPrompt.getPromptString2())){
					widgetVb.setDataColumn1(rs.getString("Vision_OUC"));
					widgetVb.setDataColumn3(rs.getString("Avg_CM"));
					widgetVb.setDataColumn4(rs.getString("Avg_Budget"));
					widgetVb.setDataColumn5(rs.getString("Achieved1"));
					widgetVb.setDataColumn6(rs.getString("PNL_CM"));
					widgetVb.setDataColumn7(rs.getString("PNL_Budget"));
					widgetVb.setDataColumn8(rs.getString("Achieved2"));
					widgetVb.setDataColumn9(rs.getString("Yield"));
				}else if("WIDG0049".equalsIgnoreCase(widgetVbPrompt.getReportId())){
					widgetVb.setDataColumn1(rs.getString("Mgt_Line_Description"));
					widgetVb.setDataColumn2(rs.getString("Volume"));
					widgetVb.setDataColumn3(rs.getString("Budget"));
					widgetVb.setDataColumn4(rs.getString("Achieved1"));
					widgetVb.setDataColumn5(rs.getString("PL"));
					widgetVb.setDataColumn6(rs.getString("PLBudget"));
					widgetVb.setDataColumn7(rs.getString("Achieved2"));
					widgetVb.setDataColumn8(rs.getString("Yield"));
					widgetVb.setDataColumn9(rs.getString("Mgt_Line"));
					widgetVb.setDataColumn10(rs.getString("DD_KEY"));
				}else if("WIDG0089".equalsIgnoreCase(widgetVbPrompt.getReportId())){ //Non Funded Income - Aliz
					widgetVb.setDataColumn1(rs.getString("VISION_SBU"));
					widgetVb.setDataColumn2(rs.getString("ACT"));
					widgetVb.setDataColumn3(rs.getString("PLAN"));
					widgetVb.setDataColumn4(rs.getString("Achievement"));
					widgetVb.setDataColumn10(rs.getString("CURR_DT"));
					widgetVb.setDataColumn11(rs.getString("PLAN_DT"));
				}else if("WIDG0088".equalsIgnoreCase(widgetVbPrompt.getReportId())){//Funded Asset&Income - Aliz
					widgetVb.setDataColumn1(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn2(rs.getString("ACT_ASSET"));
					widgetVb.setDataColumn3(rs.getString("PLN_ASSET"));
					widgetVb.setDataColumn4(rs.getString("ACH_ASSET"));
					widgetVb.setDataColumn5(rs.getString("ACT_INC"));
					widgetVb.setDataColumn6(rs.getString("PROJ_INC"));
					widgetVb.setDataColumn7(rs.getString("PLN_INC"));
					widgetVb.setDataColumn8(rs.getString("BET_WRS_INC"));
					widgetVb.setDataColumn9(rs.getString("ACH_INC"));
					widgetVb.setDataColumn10(rs.getString("CURR_DT"));
					widgetVb.setDataColumn11(rs.getString("PLAN_DT"));
				}else if("WIDG0090".equalsIgnoreCase(widgetVbPrompt.getReportId())){//Deposit&Borrowings - Aliz
					widgetVb.setDataColumn1(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn2(rs.getString("ACT"));
					widgetVb.setDataColumn3(rs.getString("PLAN"));
					widgetVb.setDataColumn4(rs.getString("Achievement"));
					widgetVb.setDataColumn10(rs.getString("CURR_DT"));
					widgetVb.setDataColumn11(rs.getString("PLAN_DT"));
				}else if("WIDG0091".equalsIgnoreCase(widgetVbPrompt.getReportId())){//Top10Deposits - Aliz
					widgetVb.setDataColumn1(rs.getString("CUSTOMER"));
					widgetVb.setDataColumn2(rs.getString("DEPOSIT_AMT"));
					widgetVb.setDataColumn10(rs.getString("CURR_DT"));
					widgetVb.setDataColumn11(rs.getString("PLAN_DT"));
				}else if("WIDG0092".equalsIgnoreCase(widgetVbPrompt.getReportId()) || "WIDG0093".equalsIgnoreCase(widgetVbPrompt.getReportId())){ //TodaysFinMovement - Aliz
				     widgetVb.setDataColumn1(rs.getString("MGT_LINE_DESCRIPTION"));
				     widgetVb.setDataColumn2(rs.getString("BAL"));
				}else if("WIDG0094".equalsIgnoreCase(widgetVbPrompt.getReportId())){//Branch Wise Performance
					widgetVb.setDataColumn1(rs.getString("ALL_BRANCHES"));
					widgetVb.setDataColumn2(rs.getString("YDAY_INC"));
					widgetVb.setDataColumn3(rs.getString("YTD_ACTUAL"));
					widgetVb.setDataColumn4(rs.getString("PLAN"));
					widgetVb.setDataColumn5(rs.getString("PLAN_INC"));
					widgetVb.setDataColumn6(rs.getString("FY_PLAN"));
				}else if("WIDG0095".equalsIgnoreCase(widgetVbPrompt.getReportId())){//YTD yeild of Cost/COF
					widgetVb.setDataColumn1(rs.getString("YIELD_COF"));
					widgetVb.setDataColumn2(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("YIELD_COF_BAL"));
				}else if("WIDG0052".equalsIgnoreCase(widgetVbPrompt.getReportId())){//IPE Widget
				     widgetVb.setDataColumn1(rs.getString("INCOME_TYPE"));
				     widgetVb.setDataColumn2(rs.getString("TRANSACTION_AMOUNT"));
				     widgetVb.setDataColumn3(rs.getString("ACTUAL"));
				     widgetVb.setDataColumn4(rs.getString("EXPECTED"));
				     widgetVb.setDataColumn5(rs.getString("VARIANCE"));
				}
				return widgetVb;
				
			}
		};
		return mapper;
	}
	
	@SuppressWarnings("unchecked")
	public List<WidgetVb> getVisionBusinessDate(String defaultCCountryLeBook) throws DataAccessException {
		String sql="WITH rn AS ( "
					+"  SELECT level AS id "
					+" FROM   dual "
					+" CONNECT BY level <= (SELECT BUSINESS_DATE-trunc((BUSINESS_DATE),'month') "
					+" FROM VISION_BUSINESS_DAY WHERE COUNTRY-LE_BOOK='"+defaultCCountryLeBook+"') "
					+" UNION ALL Select 0 ) "
					+" SELECT format(trunc((BUSINESS_DATE),'month')+id,'DD-MON-RRRR') DT "
					+" FROM rn,VISION_BUSINESS_DAY WHERE COUNTRY-LE_BOOK='"+defaultCCountryLeBook+"' order by 1";
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				WidgetVb widgetVb = new WidgetVb();
				widgetVb.setBusinessDate(rs.getString("DT"));
				return widgetVb;
			}
		};
		return (ArrayList<WidgetVb>) getJdbcTemplate().query(sql, mapper);
	}
	public String getDrillDownWidgetScalingFactor(String widgetid){
		Object args[] = {widgetid};
		return getJdbcTemplate().queryForObject("select SCALLING_FACTOR  from REPORT_SUITE  WHERE REPORT_ID =?",
				args,String.class);
	}
}