package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.vb.AlphaSubTabVb;

public class CEODashboardBSMGTDao extends ReportWriterDao {
	@Override
	protected void setServiceDefaults(){
		serviceName = "CEODashboardBSMGT";
		serviceDesc = "CEO Dashboard BS Management Threshold Ratio";
		tableName = "REPORT_SUITE";
		childTableName = "REPORT_SUITE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<AlphaSubTabVb> getYTMonths(){
		String query="SELECT INITCAP(TRIM(Format(((SELECT ADD_MONTHS(TO_DATE(CURRENT_YEAR_MONTH,'RRRRMM'),1) FROM " +
				"V_CURR_YEAR_MONTH)) - NUMTOYMINTERVAL(LEVEL,'MONTH'),'MONTH'))||' - '||(SELECT SUBSTR(CURRENT_YEAR_MONTH,0,4) FROM V_CURR_YEAR_MONTH)) AS MONTH," +
				" (SELECT SUBSTR(CURRENT_YEAR_MONTH,0,4) FROM V_CURR_YEAR_MONTH)||LPAD((SELECT TO_NUMBER(SUBSTR(CURRENT_YEAR_MONTH,-2)) DT " +
				"FROM V_CURR_YEAR_MONTH)+1-LEVEL,2,'0') AS YEARMONTH FROM DUAL " +
				"CONNECT BY LEVEL <=  (SELECT TO_NUMBER(SUBSTR(CURRENT_YEAR_MONTH,-2)) DT FROM V_CURR_YEAR_MONTH) " +
				"ORDER BY  YEARMONTH";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				alphaSubTabVb.setDescription(rs.getString("MONTH"));
				alphaSubTabVb.setAlphaSubTab(rs.getString("YEARMONTH"));
				return alphaSubTabVb;
			}
		};
		try{
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new ArrayList<AlphaSubTabVb>(0);
		}
	}
	public String getCurrentYearMonth(){
		String query="SELECT CURRENT_YEAR_MONTH FROM V_CURR_YEAR_MONTH";
		try{
			return (String) getJdbcTemplate().queryForObject(query, String.class);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return "";
		}
	}
	public List<AlphaSubTabVb> getYears(){
		String query="SELECT TO_NUMBER(SUBSTR((SELECT CURRENT_YEAR_MONTH FROM V_CURR_YEAR_MONTH),0,4)-(LEVEL-1)) AS YEAR " +
				" FROM DUAL CONNECT BY LEVEL <= (TO_NUMBER(SUBSTR((SELECT CURRENT_YEAR_MONTH FROM V_CURR_YEAR_MONTH),0,4))-2009)";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				alphaSubTabVb.setDescription(rs.getString("YEAR"));
				alphaSubTabVb.setAlphaSubTab(rs.getString("YEAR"));
				return alphaSubTabVb;
			}
		};
		try{
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new ArrayList<AlphaSubTabVb>(0);
		}
	}
	public List<AlphaSubTabVb> getDefaultLegalVehicle(){
		String query="SELECT LEGAL_VEHICLE||'-'||COUNTRY||'-'||LE_BOOK||'-zzzz' ALPHA_SUB_TAB, LEB_DESCRIPTION ALPHA_SUBTAB_DESCRIPTION FROM LE_BOOK WHERE LEGAL_VEHICLE = '10000'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				alphaSubTabVb.setDescription(rs.getString("ALPHA_SUBTAB_DESCRIPTION"));
				alphaSubTabVb.setAlphaSubTab(rs.getString("ALPHA_SUB_TAB"));
				return alphaSubTabVb;
			}
		};
		try{
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new ArrayList<AlphaSubTabVb>(0);
		}
	}
	
}
