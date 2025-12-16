package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.CommonVb;
import com.vision.vb.LeBookVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.VisionUsersVb;

public class AlcoReportDao extends AbstractDao<CommonVb>{
	
	private RowMapper getReportsStgMapper(){
		RowMapper mapper = new RowMapper(){
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setReportId(rs.getString("REPORT_ID"));
				reportStgVb.setCaptionColumn1(rs.getString("CAPTION_COLUMN_1"));
				reportStgVb.setCaptionColumn2(rs.getString("CAPTION_COLUMN_2"));
				reportStgVb.setCaptionColumn3(rs.getString("CAPTION_COLUMN_3"));
				reportStgVb.setCaptionColumn4(rs.getString("CAPTION_COLUMN_4"));
				reportStgVb.setCaptionColumn5(rs.getString("CAPTION_COLUMN_5"));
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
				if(rs.getString("DD_KEY_VALUE")!=null)
					reportStgVb.setDdKeyFieldValue(rs.getString("DD_KEY_VALUE"));
				else
					reportStgVb.setDdKeyFieldValue("");
				if(rs.getString("DD_KEY_LABEL")!=null)
					reportStgVb.setDdKeyFieldLabel(rs.getString("DD_KEY_LABEL"));
				else
					reportStgVb.setDdKeyFieldLabel("");

				return reportStgVb;
			}
		};
		return mapper;
	}
	public List<ReportStgVb> getReportsStgData(PromptTreeVb promptTree) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String(
			 "SELECT REPORT_ID, "
			 +" SESSION_ID, "
			 +"  CAPTION_COLUMN_1, " 
			 +" CAPTION_COLUMN_2, " 
			 +" CAPTION_COLUMN_3, " 
			 +" CAPTION_COLUMN_4, "
			 +" CAPTION_COLUMN_5, "   
			 +" rtrim(ltrim(DATA_COLUMN_1)) DATA_COLUMN_1,"
			 +" rtrim(ltrim(DATA_COLUMN_2)) DATA_COLUMN_2," 
			 +" rtrim(ltrim(DATA_COLUMN_3)) DATA_COLUMN_3,"
			 +" rtrim(ltrim(DATA_COLUMN_4)) DATA_COLUMN_4,"
			 +" rtrim(ltrim(DATA_COLUMN_5)) DATA_COLUMN_5, "
			 +" rtrim(ltrim(DATA_COLUMN_6)) DATA_COLUMN_6, "
			 +" rtrim(ltrim(DATA_COLUMN_7)) DATA_COLUMN_7, "
			 +" rtrim(ltrim(DATA_COLUMN_8)) DATA_COLUMN_8, "
			 +" rtrim(ltrim(DATA_COLUMN_9)) DATA_COLUMN_9, "
			 +" rtrim(ltrim(DATA_COLUMN_10)) DATA_COLUMN_10, " 
			 +" rtrim(ltrim(DATA_COLUMN_11)) DATA_COLUMN_11, "  
			 +" rtrim(ltrim(DATA_COLUMN_12)) DATA_COLUMN_12, " 
			 +" rtrim(ltrim(DATA_COLUMN_13)) DATA_COLUMN_13, " 
			 +" rtrim(ltrim(DATA_COLUMN_14)) DATA_COLUMN_14, " 
			 +" rtrim(ltrim(DATA_COLUMN_15)) DATA_COLUMN_15, " 
			 +" rtrim(ltrim(DATA_COLUMN_16)) DATA_COLUMN_16, " 
			 +" rtrim(ltrim(DATA_COLUMN_17)) DATA_COLUMN_17, " 
			 +" rtrim(ltrim(DATA_COLUMN_18)) DATA_COLUMN_18, " 
			 +" rtrim(ltrim(DATA_COLUMN_19)) DATA_COLUMN_19, "  
			 +" rtrim(ltrim(DATA_COLUMN_20)) DATA_COLUMN_20, " 
			 +" rtrim(ltrim(DATA_COLUMN_21)) DATA_COLUMN_21, " 
			 +" rtrim(ltrim(DATA_COLUMN_22)) DATA_COLUMN_22, " 
			 +" rtrim(ltrim(DATA_COLUMN_23)) DATA_COLUMN_23, " 
			 +" rtrim(ltrim(DATA_COLUMN_24)) DATA_COLUMN_24, " 
			 +" rtrim(ltrim(DATA_COLUMN_25)) DATA_COLUMN_25, " 
			 +" rtrim(ltrim(DATA_COLUMN_26)) DATA_COLUMN_26, " 
			 +" rtrim(ltrim(DATA_COLUMN_27)) DATA_COLUMN_27, "  
			 +" rtrim(ltrim(DATA_COLUMN_28)) DATA_COLUMN_28, " 
			 +" rtrim(ltrim(DATA_COLUMN_29)) DATA_COLUMN_29, " 
			 +" rtrim(ltrim(DATA_COLUMN_30)) DATA_COLUMN_30, " 
			 +" rtrim(ltrim(DATA_COLUMN_31)) DATA_COLUMN_31, " 
			 +" rtrim(ltrim(DATA_COLUMN_32)) DATA_COLUMN_32, " 
			 +" rtrim(ltrim(DATA_COLUMN_33)) DATA_COLUMN_33, " 
			 +" rtrim(ltrim(DATA_COLUMN_34)) DATA_COLUMN_34, " 
			 +" rtrim(ltrim(DATA_COLUMN_35)) DATA_COLUMN_35, "  
			 +" rtrim(ltrim(DATA_COLUMN_36)) DATA_COLUMN_36, " 
			 +" rtrim(ltrim(DATA_COLUMN_37)) DATA_COLUMN_37, " 
			 +" rtrim(ltrim(DATA_COLUMN_38)) DATA_COLUMN_38, " 
			 +" rtrim(ltrim(DATA_COLUMN_39)) DATA_COLUMN_39, " 
			 +" rtrim(ltrim(DATA_COLUMN_40)) DATA_COLUMN_40, "
			 +" FORMAT_TYPE, "
			 +" DD_KEY_ID,   "
			 +" DD_KEY_VALUE, " 
			 +" DD_KEY_LABEL " 
			 +" FROM REPORTS_STG "
			 +" WHERE REPORT_ID = ? "
			 +" AND SESSION_ID= ? "
			 +" ORDER BY SORT_FIELD");
				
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
	public List<ReportStgVb> getLeBookData() {
		setServiceDefaults();
		String query = new String("SELECT COUNTRY||'-'||LE_BOOK LE_BOOK, LEB_DESCRIPTION||' ('||COUNTRY||'-'||LE_BOOK||')' LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0 ORDER BY COUNTRY, LE_BOOK");
				
		try{
			return getJdbcTemplate().query(query, getQueryPopupMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				alphaSubTabVb.setAlphaSubTab(rs.getString("LE_BOOK"));
				alphaSubTabVb.setDescription(rs.getString("LEB_DESCRIPTION"));
				return alphaSubTabVb;
			}
		};
		return mapper;
	}
	public int getMaxOfRowsCountInHeader(PromptTreeVb promptTree) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String("SELECT MAX(ROW_ID) FROM "+promptTree.getTableName()+" WHERE REPORT_ID = ? AND SESSION_ID=? ");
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
	public List<RCReportFieldsVb> getAlcoReportData(PromptTreeVb promptTree) {
		String query = "";
		try{
			query = "SELECT TAB_ID, ROW_ID, COL_ID, CELL_DATA, COL_TYPE, CREATE_NEW,SHEET_NAME,FORMAT_TYPE,FILE_NAME, ROW_SPAN, COL_SPAN, BACKGROUND_COLOR, FORGROUND_COLOR "
					+ "FROM "+promptTree.getTableName()+" WHERE  SESSION_ID=? ORDER BY TAB_ID, TEMPLATE_ID, COL_ID, ROW_ID";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					List<RCReportFieldsVb> result = new ArrayList<RCReportFieldsVb>();
					while(rs.next()){
						RCReportFieldsVb fieldsVb = new RCReportFieldsVb();
						fieldsVb.setTabelId(rs.getString("TAB_ID"));
						fieldsVb.setRowId(rs.getString("ROW_ID"));
						fieldsVb.setColId(rs.getString("COL_ID"));
						if(rs.getString("CELL_DATA")!=null)
							fieldsVb.setValue1(rs.getString("CELL_DATA"));
						fieldsVb.setColType(rs.getString("COL_TYPE"));
						fieldsVb.setSheetName(rs.getString("SHEET_NAME"));
						fieldsVb.setRowStyle(rs.getString("FORMAT_TYPE"));
						fieldsVb.setRowSpanNum(rs.getInt("ROW_SPAN"));
						fieldsVb.setColSpanNum(rs.getInt("COL_SPAN"));
						if(rs.getString("BACKGROUND_COLOR") !=null)
							fieldsVb.setBackgroundColor(rs.getString("BACKGROUND_COLOR"));
						if(rs.getString("FORGROUND_COLOR") != null)
							fieldsVb.setForegroundColor(rs.getString("FORGROUND_COLOR"));
//						fieldsVb.setExcelFileName(rs.getString("FILE_NAME"));
//						fieldsVb.setCreateNew("Y".equalsIgnoreCase(rs.getString("CREATE_NEW")) || "M".equalsIgnoreCase(rs.getString("CREATE_NEW")) ? true:false);
//						fieldsVb.setCreateNewRow(rs.getString("CREATE_NEW"));
						result.add(fieldsVb);
					}
					return result;
				}
			};
			Object[] promptValues = new Object[1];
			promptValues[0] = promptTree.getSessionId();
			return (List<RCReportFieldsVb>)getJdbcTemplate().query(query, promptValues, mapper);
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
	
	public PromptTreeVb callProcToPopulateReportData(ReportsWriterVb reportsWriterVb, String countryLeBook, String reportingDate) {
		setServiceDefaults();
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
			
			String sessionId = "";
			//For the dash boards the session id will be set by the caller.
			if(ValidationUtil.isValid(reportsWriterVb.getSessionId())){
				sessionId = reportsWriterVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis());
			}
			con = getConnection();
			cs = con.prepareCall("{call "+reportsWriterVb.getProcedure1()+"(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1, String.valueOf(intCurrentUserId));
	        cs.setString(2, sessionId);
	        cs.setString(3, reportsWriterVb.getReportId());
        	cs.setString(4, scalingFactor);//P_Scaling_Factor
        	cs.setString(5, countryLeBook);//P_Prompt_Value_1   //"10000-KE-01"
        	cs.setString(6, reportingDate);//P_Prompt_Value_2
        	cs.setString(7, "");//P_Prompt_Value_3
        	cs.setString(8, "");//P_Prompt_Value_4
        	cs.setString(9, "");//P_Prompt_Value_5
        	cs.setString(10, "");//P_Prompt_Value_6
        	cs.setString(11, "");//P_Prompt_Value_7
        	cs.setString(12, "");//P_Prompt_Value_8
        	cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR);
//	        cs.registerOutParameter(15, java.sql.Types.VARCHAR);
//			ResultSet rs = cs.executeQuery();
	        cs.execute();
			promptTreeVb.setSessionId(sessionId);
			promptTreeVb.setReportId(reportsWriterVb.getReportId());
//			promptTreeVb.setTableName(cs.getString(13));
            promptTreeVb.setStatus(cs.getString(13));
            promptTreeVb.setErrorMessage(cs.getString(14));
		    cs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
		    	logger.info(" Error for the Id["+reportsWriterVb.getReportId()+"]");
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
//		    System.out.println("Table : "+promptTreeVb.getTableName());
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
	public PromptTreeVb callListProcToPopulateReportData(ReportsWriterVb reportsWriterVb, String countryLeBook, String reportingDate) {
		setServiceDefaults();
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
			
			String sessionId = "";
			//For the dash boards the session id will be set by the caller.
			if(ValidationUtil.isValid(reportsWriterVb.getSessionId())){
				sessionId = reportsWriterVb.getSessionId();
			}else{
				sessionId = String.valueOf(System.currentTimeMillis());
			}
			con = getConnection();
			cs = con.prepareCall("{call "+reportsWriterVb.getProcedure1()+"(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1, String.valueOf(intCurrentUserId));
	        cs.setString(2, sessionId);
	        cs.setString(3, reportsWriterVb.getReportId());
        	cs.setString(4, scalingFactor);//P_Scaling_Factor
        	cs.setString(5, countryLeBook);//P_Prompt_Value_1   //"10000-KE-01"
        	cs.setString(6, reportingDate);//P_Prompt_Value_2
        	cs.setString(7, "");//P_Prompt_Value_3
        	cs.setString(8, "");//P_Prompt_Value_4
        	cs.setString(9, "");//P_Prompt_Value_5
        	cs.setString(10, "");//P_Prompt_Value_6
        	cs.setString(11, "");//P_Prompt_Value_7
        	cs.setString(12, "");//P_Prompt_Value_8
        	cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR);
	        cs.registerOutParameter(15, java.sql.Types.VARCHAR);
	        cs.execute();
			promptTreeVb.setSessionId(sessionId);
			promptTreeVb.setReportId(reportsWriterVb.getReportId());
			promptTreeVb.setTableName(cs.getString(13));
            promptTreeVb.setStatus(cs.getString(14));
            promptTreeVb.setErrorMessage(cs.getString(15));
		    cs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
		    	logger.info(" Error for the Id["+reportsWriterVb.getReportId()+"]");
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
//		    System.out.println("Table : "+promptTreeVb.getTableName());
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
	
	public List<ReportStgVb> getNotesData(PromptTreeVb promptTree) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String(
			 "SELECT DESCRIPTION, "
			 +" FORMAT_TYPE, SORT_FIELD "
			 +" FROM "+promptTree.getTableName()+" "
			 +" ORDER BY SORT_FIELD");
				
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = promptTree.getReportId();
		params[1] = promptTree.getSessionId();
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb reportStgVb = new ReportStgVb();
					if(rs.getString("DESCRIPTION")!=null)
						reportStgVb.setDataColumn1(rs.getString("DESCRIPTION"));
					if(rs.getString("FORMAT_TYPE")!=null)
						reportStgVb.setFormatType(rs.getString("FORMAT_TYPE"));
					return reportStgVb;
				}
			};
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public List<ColumnHeadersVb> getColumnHeaders(PromptTreeVb promptTree) {
		setServiceDefaults();
		int intKeyFieldsCount = 2;
		String query = new String("SELECT REPORT_ID, SESSION_ID, LABEL_ROW_NUM, LABEL_COL_NUM, CAPTION, COLUMN_WIDTH, COL_TYPE, ROW_SPAN, COL_SPAN, NUMERIC_COLUMN_NO, DB_COLUMN " +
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
				columnHeadersVb.setRowspan(rs.getInt("ROW_SPAN"));
				columnHeadersVb.setRowSpanNum(rs.getInt("ROW_SPAN"));
				columnHeadersVb.setNumericColumnNo(rs.getInt("NUMERIC_COLUMN_NO"));
				columnHeadersVb.setColSpanNum(rs.getInt("COL_SPAN"));
				columnHeadersVb.setColspan(rs.getInt("COL_SPAN"));
				columnHeadersVb.setDbColumnName(rs.getString("DB_COLUMN"));
				return columnHeadersVb;
			}
		};
		return mapper;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "AlcoDashboardd";
		serviceDesc = "ALCO Dashboard"; //CommonUtils.getResourceManger().getString("reportWriter");
		tableName = "REPORT_SUITE";
		childTableName = "REPORT_SUITE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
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
//	    	ResultSet rs = cs.executeQuery();
	        cs.execute();
		    cs.close();
		}catch(Exception ex){
			ex.printStackTrace();
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}
	public List<ReportStgVb> getYearMonth() {
		setServiceDefaults();
		String query = new String("SELECT TO_CHAR(ADD_MONTHS(SYSDATE, -level), 'Mon-RRRR') AS MONTH_YEAR, "
				+ "  TO_CHAR(ADD_MONTHS(SYSDATE, -level), 'RRRRMM') AS YEARMONTH"
				+ "  FROM dual"
				+ "  CONNECT BY LEVEL < 4");
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
					alphaSubTabVb.setAlphaSubTab(rs.getString("YEARMONTH"));
					alphaSubTabVb.setDescription(rs.getString("MONTH_YEAR"));
					return alphaSubTabVb;
				}
			};
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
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
}
