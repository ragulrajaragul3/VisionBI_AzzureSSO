package com.vision.dao;

import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsChartsVb;
import com.vision.vb.RsDashboardVb;

public class DashboardDao extends ReportWriterDao {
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
	public List<ReportsWriterVb> getSubReportsForReport(ReportsWriterVb reportsWriterVb) {
		setServiceDefaults();
		final int intKeyFieldsCount = 1;
		String query = new String("SELECT PROMPT_POSITION_1,PROMPT_POSITION_2,PROMPT_POSITION_3,PROMPT_POSITION_4,PROMPT_POSITION_5,PROMPT_POSITION_6, RS.REPORT_ID, RS.REPORT_DESCRIPTION, RS.REPORT_TITLE, RS.REPORT_CATEGORY_AT, RS.REPORT_CATEGORY, RS.SUB_CATEGORY_AT, " +
				"RS.SUB_CATEGORY, RS.LABEL_ROW_COUNT, RS.LABEL_COL_COUNT, RS.REP_PROCEDURE, RS.FILTER_STRING, " +
				"RS.PROMPT_ID_1, RS.PROMPT_ID_2, RS.PROMPT_ID_3, RS.PROMPT_ID_4, RS.PROMPT_ID_5, RS.PROMPT_ID_6, RS.ORIENTATION, " +
				"RS.RS_STATUS_NT, RS.RS_STATUS, RS.MAKER, RS.VERIFIER, RS.INTERNAL_STATUS, RS.DATE_LAST_MODIFIED, RS.DATE_CREATION, RS.RECORD_INDICATOR_NT, " +
				"RS.RECORD_INDICATOR, RS.REPORT_TYPE, RS.DISPLAY_TYPE, RS.DD_FLAG, RS.DD_REPORT_ID, RS.SCALLING_FACTOR, RS.TEMPLATE_NAME, RS.BURST_FLAG, " +
				"PROMPT_LABEL_1, PROMPT_LABEL_2, PROMPT_LABEL_3, PROMPT_LABEL_4, PROMPT_LABEL_5, PROMPT_LABEL_6 " +
				"FROM REPORT_SUITE RS JOIN RS_DASHBOARDS RSD on RSD.REPORT_ID=RS.REPORT_ID WHERE RSD.GROUP_REPORT_ID = ? AND RS_STATUS = 0 ORDER BY RSD.DISPLAY_ORDER");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportsWriterVb.getReportId();
		try
		{
			return getJdbcTemplate().query(query, params, getMapper());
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

	public RsDashboardVb getDashboard(ReportsWriterVb parentReportsWriterVb, ReportsWriterVb reportsWriterVb) {
		setServiceDefaults();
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
	public List<RsChartsVb> getChartTypes(String chartIds) {
		setServiceDefaults();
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
	
	public int deleteColumnHeaders(ReportsWriterVb vObject){
		String query = "DELETE FROM COLUMN_HEADERS_STG WHERE REPORT_ID = ?  And SESSION_ID = ? ";
		Object args[] = {vObject.getReportId(), vObject.getSessionId()};
		return getJdbcTemplate().update(query,args);
	}
}
