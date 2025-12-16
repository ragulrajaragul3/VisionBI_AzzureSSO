package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;

public class RelationshipOverviewDao extends ReportWriterDao{

	public List<AccountOfficersVb> getAllActiveAcountOfficers(){
		String query="SELECT DISTINCT STAFF_ID, AO_NAME, AO_ATTRIBUTE_2 FROM ACCOUNT_OFFICERS WHERE AO_STATUS = 0 AND STAFF_ID != 'NA'" +
				"	GROUP BY STAFF_ID,ACCOUNT_OFFICER,AO_NAME,AO_ATTRIBUTE_2 ORDER BY AO_NAME";
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountOfficersVb accountOfficer = new AccountOfficersVb();
				accountOfficer.setAccountOfficer(rs.getString("STAFF_ID"));
				accountOfficer.setAoName(rs.getString("AO_NAME"));
				accountOfficer.setAoAttribute2(rs.getString("AO_ATTRIBUTE_2"));
				return accountOfficer;
			}
		};
		return getJdbcTemplate().query(query, mapper);
	}
	
	public int getCurrentQuter(){
		String query = "SELECT DATEPART(QUARTER,convert(datetime,(VALUE+'-01-'+(select value FROM VISION_VARIABLES "+ 
				" WHERE VARIABLE='CURRENT_YEAR')))) test FROM VISION_VARIABLES WHERE VARIABLE='CURRENT_MONTH'";
		return getJdbcTemplate().queryForInt(query);
	}
	
	public PromptTreeVb callProcToPopulateData(AlphaSubTabVb alphaSubTab, AccountOfficersVb accountOfficer) {
		setServiceDefaults();
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());

			con = getConnection();
			cs = con.prepareCall("{call PR_INTERACTIVE_RM_DASHBOARD(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, intCurrentUserId+"");
	        cs.setString(2, sessionId);
	        cs.setString(3, "999999");
	        cs.setString(4, "1");
	        cs.setString(5, alphaSubTab.getAlphaSubTab());
	        if(accountOfficer != null && ValidationUtil.isValid(accountOfficer.getAccountOfficer())){
	        	cs.setString(6, accountOfficer.getAccountOfficer());
	        }else{
	        	cs.setString(6, "");
	        }
	        cs.setString(7,  "");
	        cs.setString(8,  "");
	        cs.setString(9,  "");
	        cs.setString(10,  "");
	        cs.setString(11,  "");
	        cs.setString(12,  "");
	        cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Error Message
			cs.execute();
			promptTreeVb.setReportId("999999");
			promptTreeVb.setSessionId(sessionId);
            promptTreeVb.setStatus(cs.getString(13));
            promptTreeVb.setErrorMessage(cs.getString(14));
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
	public PromptTreeVb callProcToPopulateDIPDetails(ReportStgVb param) {
		setServiceDefaults();
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			String sessionId = String.valueOf(System.currentTimeMillis());

			con = getConnection();
			cs = con.prepareCall("{call PR_INTERACTIVE_RM_DASHBOARD_5(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, intCurrentUserId+"");
	        cs.setString(2, sessionId);
	        cs.setString(3, "9999999");
	        cs.setString(4, "1");
	        cs.setString(5, param.getCaptionColumn1());
        	cs.setString(6, param.getCaptionColumn2());
	        cs.setString(7, param.getCaptionColumn3());
	        cs.setString(8, param.getCaptionColumn4());
	        cs.setString(9, param.getCaptionColumn5());
	        cs.setString(10, "");
	        cs.setString(11,  "");
	        cs.setString(12,  "");
	        cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			promptTreeVb.setReportId("9999999");
			promptTreeVb.setSessionId(sessionId);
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
	public List<ReportStgVb> getPersonalDetails(ReportStgVb param){
		Object[] args = new Object[1];
		String query = "SELECT T1.* FROM PWT_PERSONAL T1 WHERE T1.ACCOUNT_OFFICER = ?";
		args[0] = param.getCaptionColumn1();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setDataColumn1(rs.getString("LEAVE_BALANCE"));
				reportStgVb.setDataColumn2(rs.getString("DIRECT_REPORTS"));
				reportStgVb.setDataColumn3(rs.getString("TRAINING_SCHEDULE"));
				return reportStgVb;
			}
		};
		return (List<ReportStgVb>) getJdbcTemplate().query(query, args, mapper);
	}
	public List<ReportStgVb> getCallMemoDetails(ReportStgVb param){
		Object[] args = new Object[1];
		String query = "select FORMAT(CONVERT(DATETIME,year+month+'01'),'MMM-yyyy') YEAR_MONTH,OVER_DUE,DUE_MONTH,"+
				" CALLS_ATTENDED from  PWT_Call_Memo "+ 
				" where CONVERT(DATETIME,year+month+'01') >= (select DATEADD(MONTH,-2,(CONVERT(DATETIME,current_year_month+'01')))"+ 
				" from V_CURR_YEAR_MONTH ) "+
				" and CONVERT(DATETIME,year+month+'01') <= (select CONVERT(DATETIME,current_year_month+'01')"+
				" from V_CURR_YEAR_MONTH ) and account_officer=? order by CONVERT(DATETIME,year+month+'01')";
							
		args[0] = param.getCaptionColumn1();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("YEAR_MONTH"));
				reportStgVb.setDataColumn1(rs.getString("OVER_DUE"));
				reportStgVb.setDataColumn2(rs.getString("DUE_MONTH"));
				reportStgVb.setDataColumn3(rs.getString("CALLS_ATTENDED"));
				return reportStgVb;
			}  
		};
		return (List<ReportStgVb>) getJdbcTemplate().query(query, args, mapper);
	}
	public List<ReportStgVb> getCreditAdminDetails(ReportStgVb param){
		Object[] args = new Object[3];
		String query = "select year,month, CA,DOC,DCD,INSURANCE,VALIDATION from PWT_Credit_Admin " +
				"where to_date(year||month,'rrrrmm') >= (select add_months(to_date(current_year_month,'rrrrmm'), - 2) " +
				"from V_CURR_YEAR_MONTH ) and to_date(year||month,'rrrrmm') <= (select to_date(current_year_month,'rrrrmm') " +
				"from V_CURR_YEAR_MONTH ) and account_officer=? UNION " +
				"select 0 year, 0 month, CASE WHEN SUM(CA) < 0 THEN 0  ELSE   SUM(CA) END CA, " +
				"CASE WHEN SUM(DOC) < 0 THEN 0  ELSE   SUM(DOC) END DOC, " +
				"CASE WHEN SUM(DCD) < 0 THEN 0  ELSE   SUM(DCD) END DCD, " +
				"CASE WHEN SUM(INSURANCE) < 0 THEN 0  ELSE SUM(INSURANCE) END INSURANCE, " +
				"CASE WHEN SUM(VALIDATION) < 0 THEN 0  ELSE SUM(VALIDATION) END VALIDATION  from(" +
				"select CA,DOC,DCD,INSURANCE,VALIDATION from PWT_Credit_Admin where " +
				"to_date(year||month,'rrrrmm') = (select add_months(to_date(current_year_month,'rrrrmm'), - 1) " +
				"from V_CURR_YEAR_MONTH ) and account_officer=? " +
				"UNION ALL select CA *-1,DOC*-1,DCD*-1,INSURANCE*-1,VALIDATION*-1 from PWT_Credit_Admin " +
				"WHERE to_date(year||month,'rrrrmm') = (select to_date(current_year_month,'rrrrmm') " +
				"from V_CURR_YEAR_MONTH ) and account_officer=? )";
		args[0] = param.getCaptionColumn1();
		args[1] = param.getCaptionColumn1();
		args[2] = param.getCaptionColumn1();
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setDataColumn1(rs.getString("CA"));
				reportStgVb.setDataColumn2(rs.getString("DOC"));
				reportStgVb.setDataColumn3(rs.getString("DCD"));
				reportStgVb.setDataColumn4(rs.getString("INSURANCE"));
				reportStgVb.setDataColumn5(rs.getString("VALIDATION"));
				return reportStgVb;
			}
		};
		return (List<ReportStgVb>) getJdbcTemplate().query(query, args, mapper);
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "ReportWriter";
		serviceDesc = "Interactive Dashboard";
		tableName = "REPORT_SUITE";
		childTableName = "REPORT_SUITE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
