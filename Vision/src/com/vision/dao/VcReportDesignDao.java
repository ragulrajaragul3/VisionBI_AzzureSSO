package com.vision.dao;

import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.dao.DataAccessException;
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
import com.vision.util.Paginationhelper;
import com.vision.util.ValidationUtil;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.VcReportDesignVb;
import com.vision.vb.VrdObjectPropVb;

public class VcReportDesignDao extends AbstractDao<VcReportDesignVb> {
	
	private CommonDao commonDao;
	private ReportSuiteDao reportSuiteDao;

	public CommonDao getCommonDao() {
		return commonDao;
	}

	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	
	public ReportSuiteDao getReportSuiteDao() {
		return reportSuiteDao;
	}

	public void setReportSuiteDao(ReportSuiteDao reportSuiteDao) {
		this.reportSuiteDao = reportSuiteDao;
	}

	@Override
	protected void setServiceDefaults() {
		serviceName = CommonUtils.getResourceManger().getString("alertVcReportDesign");
		serviceDesc = CommonUtils.getResourceManger().getString("alertVcReportDesign");
		tableName = "VRD_DESIGN";
		childTableName = "VRD_REPORT_DESIGN";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	public List<VcReportDesignVb> getQueryResultsFromVrdDesign(VcReportDesignVb dObj, int intStatus,
			boolean appendStatus) {
		List<VcReportDesignVb> collTemp = null;
		final int intKeyFieldsCount = 1;

		String strQueryAppr = new String(
				"SELECT TAPPR.CATALOG_ID, TAPPR.VRD_STATUS, TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR,"
						+ " TAPPR.MAKER,  TAPPR.VERIFIER,  TAPPR.INTERNAL_STATUS,  "
						+ " TO_CHAR(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "
						+ " TAPPR.QUERY_XML, TAPPR.CONDITIONAL_XML, TAPPR.REPORT_ID, TAPPR.REPORT_DESCRIPTION, TAPPR.REPORT_TITLE, "
						+ " (SELECT LISTAGG(RS_Category, '-') WITHIN GROUP (ORDER BY RS_Category) a FROM RS_REPORT_CAT_LINKER WHERE Report_ID = TAppr.Report_ID) PRE_PUBLISHMENT_DETAIL"
						+ " FROM VRD_DESIGN TAPPR " + " Where TAPPR.REPORT_ID = ?");
		String strQueryApprStatus = " AND TAppr.VRD_STATUS = " + dObj.getVrdStatus();
		String strQueryPend = new String(
				"SELECT TWIP.CATALOG_ID, TWIP.VRD_STATUS, TWIP.RECORD_INDICATOR_NT, TWIP.RECORD_INDICATOR,"
						+ " TWIP.MAKER,  TWIP.VERIFIER,  TWIP.INTERNAL_STATUS,  "
						+ " TO_CHAR(TWIP.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TWIP.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "
						+ " TWIP.QUERY_XML, TWIP.CONDITIONAL_XML, TWIP.REPORT_ID, TWIP.REPORT_DESCRIPTION, TWIP.REPORT_TITLE, "
						+ " (SELECT LISTAGG(RS_Category, '-') WITHIN GROUP (ORDER BY RS_Category) a FROM RS_REPORT_CAT_LINKER WHERE Report_ID = TWIP.Report_ID) PRE_PUBLISHMENT_DETAIL"
						+ " FROM VRD_DESIGN_WIP TWIP " + " Where TWIP.REPORT_ID = ?");
		String strQueryPendStatus = " AND TWIP.VRD_STATUS = " + dObj.getVrdStatus();

		if (appendStatus) {
			strQueryAppr += strQueryApprStatus;
			strQueryPend += strQueryPendStatus;
		}
		try {
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getReportId();

			if (intStatus == 0) {
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapperForVRD());
			} else {
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapperForVRD());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error VRD Design : getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
			return null;
		}
	}

	protected RowMapper getMapperForVRD() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vObj = new VcReportDesignVb();
				vObj.setCatalogId(rs.getString("CATALOG_ID"));
				vObj.setQueryXml(ValidationUtil.isValid(rs.getString("QUERY_XML")) ? rs.getString("QUERY_XML") : "");
				vObj.setConditionalXml(
						ValidationUtil.isValid(rs.getString("CONDITIONAL_XML")) ? rs.getString("CONDITIONAL_XML") : "");
				vObj.setReportId(rs.getString("REPORT_ID"));
				vObj.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				vObj.setReportTitle(rs.getString("REPORT_TITLE"));
				vObj.setVrdStatus(rs.getInt("VRD_STATUS"));
				vObj.setDbStatus(rs.getInt("VRD_STATUS"));
				vObj.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vObj.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vObj.setMaker(rs.getLong("MAKER"));
				vObj.setVerifier(rs.getLong("VERIFIER"));
				vObj.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vObj.setDateCreation(rs.getString("DATE_CREATION"));
				vObj.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vObj.setPrePublishmentDetail(rs.getString("PRE_PUBLISHMENT_DETAIL"));
				return vObj;
			}
		};
		return mapper;
	}

	public List<VcReportDesignVb> getQueryResultsFromVrdReportDesign(VcReportDesignVb dObj, int intStatus,
			boolean appendStatus) {
		List<VcReportDesignVb> collTemp = null;
		final int intKeyFieldsCount = 1;

		String strQueryAppr = new String(
				"SELECT TAPPR.PAGE_ID, TAPPR.SUB_REPORT_ID, TAPPR.REPORT_TYPE_AT, TAPPR.REPORT_TYPE, TAPPR.REPORT_CONTEXT,"
						+ " TAPPR.VRD_REPORT_STATUS, TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR,"
						+ " TAPPR.MAKER,  TAPPR.VERIFIER,  TAPPR.INTERNAL_STATUS,  "
						+ " TO_CHAR(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "
						+ " TAPPR.TABID, TAPPR.REPORT_ID" + " FROM VRD_REPORT_DESIGN TAPPR "
						+ " Where TAPPR.REPORT_ID = ? ");

		String strQueryApprStatus = " AND TAppr.VRD_REPORT_STATUS = " + dObj.getVrdReportStatus();

		String strQueryPend = new String(
				"SELECT TWIP.PAGE_ID, TWIP.SUB_REPORT_ID, TWIP.REPORT_TYPE_AT, TWIP.REPORT_TYPE, TWIP.REPORT_CONTEXT,"
						+ " TWIP.VRD_REPORT_STATUS, TWIP.RECORD_INDICATOR_NT, TWIP.RECORD_INDICATOR,"
						+ " TWIP.MAKER,  TWIP.VERIFIER,  TWIP.INTERNAL_STATUS,  "
						+ " TO_CHAR(TWIP.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TWIP.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "
						+ " TWIP.TABID, TWIP.REPORT_ID" + " FROM VRD_REPORT_DESIGN_WIP TWIP "
						+ " Where TWIP.REPORT_ID = ? ");

		String strQueryPendStatus = " AND TWIP.VRD_REPORT_STATUS = " + dObj.getVrdReportStatus();

		if (ValidationUtil.isValid(dObj.getSubReportId())) {
			strQueryAppr += " AND TAppr.SUB_REPORT_ID = '" + dObj.getSubReportId() + "'";
			strQueryPend += " AND TWIP.SUB_REPORT_ID = '" + dObj.getSubReportId() + "'";
		}
		if (ValidationUtil.isValid(dObj.getTabId()) && dObj.getTabId() != 0) {
			strQueryAppr += " AND TAppr.TABID = '" + dObj.getTabId() + "'";
			strQueryPend += " AND TWIP.TABID = '" + dObj.getTabId() + "'";
		}
		if (appendStatus) {
			strQueryAppr += strQueryApprStatus;
			strQueryPend += strQueryPendStatus;
		}

		strQueryAppr += " ORDER BY TAppr.TABID";
		strQueryPend += " ORDER BY TWIP.TABID";
		try {
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getReportId();

			if (intStatus == 0) {
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapperForVRDReportDesign());
			} else {
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapperForVRDReportDesign());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error VRD Report Design : getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
			return null;
		}
	}

	protected RowMapper getMapperForVRDReportDesign() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vObj = new VcReportDesignVb();
				vObj.setPageId(rs.getInt("PAGE_ID"));
				vObj.setSubReportId(rs.getString("SUB_REPORT_ID"));
				vObj.setReportTypeAT(rs.getInt("REPORT_TYPE_AT"));
				vObj.setReportType(rs.getString("REPORT_TYPE"));
				vObj.setReportContextXML(
						ValidationUtil.isValid(rs.getString("REPORT_CONTEXT")) ? rs.getString("REPORT_CONTEXT") : "");
				vObj.setReportId(rs.getString("REPORT_ID"));
				vObj.setTabId(rs.getInt("TABID"));
				vObj.setVrdReportStatus(rs.getInt("VRD_REPORT_STATUS"));
				vObj.setDbStatus(rs.getInt("VRD_REPORT_STATUS"));
				vObj.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vObj.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vObj.setMaker(rs.getLong("MAKER"));
				vObj.setVerifier(rs.getLong("VERIFIER"));
				vObj.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vObj.setDateCreation(rs.getString("DATE_CREATION"));
				vObj.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				if (ValidationUtil.isValid(vObj.getReportContextXML()))
					vObj.setQueryId(CommonUtils.getValueForXmlTag(vObj.getReportContextXML(), "vrdQuery"));
				return vObj;
			}
		};
		return mapper;
	}

	public List<VcReportDesignVb> getQueryResultsFromVRDPageDesignXML(VcReportDesignVb dObj, int intStatus,
			boolean appendStatus) {
		List<VcReportDesignVb> collTemp = null;
		final int intKeyFieldsCount = 1;

		String strQueryAppr = new String("SELECT TAPPR.REPORT_ID, TAPPR.PAGE_ID, TAPPR.PAGE_TITLE, "
				+ " TAPPR.HEADER_XML_CONTENT, TAPPR.FOOTER_XML_CONTENT, TAPPR.PROMPT_PAGE_SORT, TAPPR.REPORT_XML_CONTENT, "
				+ " TAPPR.PAGE_SORT,  TAPPR.VRD_PAGE_STATUS, TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR, "
				+ " TAPPR.MAKER,  TAPPR.VERIFIER,  TAPPR.INTERNAL_STATUS,  "
				+ " TO_CHAR(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
				+ " TO_CHAR(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION "
				+ " FROM VRD_PAGE_DESIGN TAPPR " + " Where TAPPR.REPORT_ID = ? ");
		String strQueryApprStatus = " AND TAppr.VRD_PAGE_STATUS = " + dObj.getVrdPageStatus();
		String strQueryPend = new String("SELECT TWIP.REPORT_ID, TWIP.PAGE_ID, TWIP.PAGE_TITLE, "
				+ " TWIP.HEADER_XML_CONTENT, TWIP.FOOTER_XML_CONTENT, TWIP.PROMPT_PAGE_SORT, TWIP.REPORT_XML_CONTENT, "
				+ " TWIP.PAGE_SORT, TWIP.VRD_PAGE_STATUS, TWIP.RECORD_INDICATOR_NT, TWIP.RECORD_INDICATOR, "
				+ " TWIP.MAKER,  TWIP.VERIFIER,  TWIP.INTERNAL_STATUS,  "
				+ " TO_CHAR(TWIP.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
				+ " TO_CHAR(TWIP.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION "
				+ " FROM VRD_PAGE_DESIGN_WIP TWIP " + " Where TWIP.REPORT_ID = ? ");
		String strQueryPendStatus = " AND TWIP.VRD_PAGE_STATUS = " + dObj.getVrdPageStatus();

		if (appendStatus) {
			strQueryAppr += strQueryApprStatus;
			strQueryPend += strQueryPendStatus;
		}
		try {
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getReportId();

			if (intStatus == 0) {
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, getPageDesignMapper());
			} else {
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), objParams, getPageDesignMapper());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error Page Design : getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
			return null;
		}
	}

	protected RowMapper getPageDesignMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vObj = new VcReportDesignVb();
				vObj.setReportId(rs.getString("REPORT_ID"));
				vObj.setPageId(rs.getInt("PAGE_ID"));
				vObj.setPageTitle(rs.getString("PAGE_TITLE"));
				vObj.setHeaderXMLContent(ValidationUtil.isValid(rs.getString("HEADER_XML_CONTENT"))
						? rs.getString("HEADER_XML_CONTENT") : "");
				vObj.setFooterXMLContent(ValidationUtil.isValid(rs.getString("FOOTER_XML_CONTENT"))
						? rs.getString("FOOTER_XML_CONTENT") : "");
				vObj.setPromptPageSort(rs.getString("PROMPT_PAGE_SORT"));
				vObj.setReportPageXMLContent(ValidationUtil.isValid(rs.getString("REPORT_XML_CONTENT"))
						? rs.getString("REPORT_XML_CONTENT") : "");
				vObj.setPageSort(rs.getString("PAGE_SORT"));
				vObj.setVrdPageStatus(rs.getInt("VRD_PAGE_STATUS"));
				vObj.setDbStatus(rs.getInt("VRD_PAGE_STATUS"));
				vObj.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vObj.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vObj.setMaker(rs.getLong("MAKER"));
				vObj.setVerifier(rs.getLong("VERIFIER"));
				vObj.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vObj.setDateCreation(rs.getString("DATE_CREATION"));
				vObj.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return vObj;
			}
		};
		return mapper;
	}

	@SuppressWarnings("unchecked")
	public List<VcReportDesignVb> findActiveVcQueries(String queryId) throws DataAccessException {
		if (ValidationUtil.isValid(queryId)) {
			String sql = "SELECT * FROM VC_QUERIES WHERE VCQ_STATUS = 0 and QUERY_ID =? ORDER BY QUERY_ID";
			Object[] lParams = new Object[1];
			lParams[0] = queryId;
			return getJdbcTemplate().query(sql, lParams, getMapper());
		} else {
			String sql = "SELECT * FROM VC_QUERIES WHERE VCQ_STATUS = 0 ORDER BY QUERY_ID";
			return getJdbcTemplate().query(sql, getMapper());
		}
	}

	@Override
	protected RowMapper getMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vObj = new VcReportDesignVb();
				vObj.setQueryId(rs.getString("QUERY_ID"));
				vObj.setQueryDescription(rs.getString("QUERY_DESCRIPTION"));
				vObj.setDatabaseType(rs.getString("DATABASE_TYPE"));
				vObj.setDatabaseConnectivityDetails(rs.getString("DATABASE_CONNECTIVITY_DETAILS"));
				vObj.setDatabaseConnectivityDetails1(rs.getString("STG_DATABASE_CONNECTIVITY1"));
				vObj.setDatabaseConnectivityDetails2(rs.getString("STG_DATABASE_CONNECTIVITY2"));
				vObj.setDatabaseConnectivityDetails3(rs.getString("STG_DATABASE_CONNECTIVITY3"));
				try {
					vObj.setSqlQuery(ValidationUtil.isValid(rs.getString("SQL_QUERY"))?URLEncoder.encode(rs.getString("SQL_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vObj.setStgQuery1(ValidationUtil.isValid(rs.getString("STG_QUERY1"))?URLEncoder.encode(rs.getString("STG_QUERY1"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vObj.setStgQuery2(ValidationUtil.isValid(rs.getString("STG_QUERY2"))?URLEncoder.encode(rs.getString("STG_QUERY2"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vObj.setStgQuery3(ValidationUtil.isValid(rs.getString("STG_QUERY3"))?URLEncoder.encode(rs.getString("STG_QUERY3"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				try {
					vObj.setPostQuery(ValidationUtil.isValid(rs.getString("POST_QUERY"))?URLEncoder.encode(rs.getString("POST_QUERY"),"UTF-8"):"");
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				vObj.setDbStatus(rs.getInt("VCQ_STATUS"));
				vObj.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vObj.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vObj.setMaker(rs.getLong("MAKER"));
				vObj.setVerifier(rs.getLong("VERIFIER"));
				vObj.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vObj.setDateCreation(rs.getString("DATE_CREATION"));
				vObj.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vObj.setQueryColumnXml(ValidationUtil.isValid(rs.getString("COLUMNS_METADATA"))?rs.getString("COLUMNS_METADATA"):"");
				vObj.setHashVariableScript(ValidationUtil.isValid(rs.getString("HASH_VARIABLE_SCRIPT"))?rs.getString("HASH_VARIABLE_SCRIPT"):"");
				vObj.setQueryType(rs.getString("QUERY_TYPE"));
				return vObj;
			}
		};
		return mapper;
	}

	/* Insert Record into VRD Design and VRD Report Design */
	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode doInsertApprRecordforVcReportWIP(VcReportDesignVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		List<VcReportDesignVb> collTemp = null;
		strApproveOperation = Constants.ADD;
		strErrorDesc = "";
		strCurrentOperation = Constants.ADD;
		setServiceDefaults();
		try {
			/* Check if record already published */
			collTemp = getQueryResultsFromVrdDesign(vObject, 0, false);
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() > 0) {
				int intStaticDeletionFlag = collTemp.get(0).getVrdStatus();

				/*
				 * If record already in [Published & Deleted] status, throw
				 * error
				 */
				if (intStaticDeletionFlag == Constants.PASSIVATE) {
					logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
					exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					/*
					 * Change of logic Start If record already published, set
					 * status as [Published & Work In Progress]
					 * vObject.setVcStatus(2); Change of logic End //
					 * 
					 * /* If record already published, throw error
					 */
					logger.error("Collection size is greater than zero - Duplicate record found");
					exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			} else {
				/*
				 * If record not in main table, set status as [Work In Progress]
				 */
				vObject.setVrdStatus(1);
				vObject.setVrdReportStatus(1);
				vObject.setVrdPageStatus(1);
			}
			/* Check if record exists in WIP table */
			collTemp = getQueryResultsFromVrdDesign(vObject, 1, false);
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			/* If record exists in WIP table, throw error */
			if (collTemp.size() > 0) {
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			String sysDate = getSystemDate();
			vObject.setDateCreation(sysDate);
			vObject.setDateLastModified(sysDate);
			vObject.setRecordIndicator(0);

			retVal = doInsertionApprforVRDDesignIntoWIP(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			} else {
				//vObject.setVrdReportStatus(1);
				vObject.setSubReportId(getsubReportIdForReportId(vObject.getReportId()));
				if (!ValidationUtil.isValid(vObject.getSubReportId())) {
					strErrorDesc = "Sub-Report count exceeded 1000. Please contact System Admin";
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = doInsertionApprforVRDReportDesignIntoWIP(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
				}
			}
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			logger.error("Error in Add.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	/* Insert Record into VRD Page Design */
	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode doInsertApprRecordforVcReportPageDesignWIP(VcReportDesignVb vObject)
			throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		List<VcReportDesignVb> collTemp = null;
		strApproveOperation = Constants.ADD;
		strErrorDesc = "";
		strCurrentOperation = Constants.ADD;
		setServiceDefaults();
		try {
			/* Check if record exists in WIP table */
			collTemp = getQueryResultsFromVrdDesign(vObject, 1, false);
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0) {
				moveMainDataToWIP(vObject);
				collTemp = getQueryResultsFromVrdDesign(vObject, 1, false);
				if (collTemp == null) {
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			if (collTemp.size() > 0) {
				collTemp = getQueryResultsFromVRDPageDesignXML(vObject, 1, false);
				if (collTemp == null) {
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}

				String sysDate = getSystemDate();
				vObject.setDateLastModified(sysDate);

				/* If record exists in WIP table, throw error */
				if (collTemp.size() > 0) {
					/*
					 * logger.error(
					 * "Collection size is greater than zero - Duplicate record found"
					 * ); exceptionCode =
					 * getResultObject(Constants.DUPLICATE_KEY_INSERTION); throw
					 * buildRuntimeCustomException(exceptionCode);
					 */
					vObject.setMaker(getIntCurrentUserId());
					vObject.setVerifier(getIntCurrentUserId());
					vObject.setVrdPageStatus(2);
					retVal = doUpdateApprforVRDPageDesignIntoWIP(vObject);
				} else {
					vObject.setRecordIndicator(0);
					vObject.setPromptPageTitle("Sample Page");
					vObject.setPromptPageSort("1");
					vObject.setPageSort("1");
					vObject.setDateCreation(sysDate);
					vObject.setVrdPageStatus(1);
					vObject.setHeaderXMLContent(
							"<?xml version='1.0'?><Header><Panel1><Image>Login_28_06.png</Image><Style>float:left;</Style></Panel1><Panel2><Text>ReportId</Text></Panel2><Panel3><Image>Sunoida.png</Image><Style>float:right; height:50px;</Style></Panel3></Header>");
					vObject.setFooterXMLContent(
							"<?xml version='1.0'?><Footer><Panel1><Text>Page No</Text></Panel1><Panel2><Text>Maker</Text></Panel2><Panel3><Text>Date</Text></Panel3></Footer>");
					retVal = doInsertionApprforVRDPageDesignIntoWIP(vObject);
				}
				//if (retVal != Constants.SUCCESSFUL_OPERATION) { //In chennai vss it is like this
				if (retVal < Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					vObject.setVrdPageStatus(0);
					exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
				}
			} else {
				vObject.setVrdPageStatus(0);
				exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			return exceptionCode;
		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			logger.error("Error in Add.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode doUpdateRecordVcReportDesignIntoWIP(VcReportDesignVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		try {
			return doUpdateRecordForNonTransVcReportDesignIntoWIP(vObject);
		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error in Modify.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode doUpdateRecordVcReportDesignPromptIntoWIP(VcReportDesignVb vObject)
			throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		try {
			return doUpdateRecordForNonTransVcReportDesignPromptIntoWIP(vObject);
		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error in Modify.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode doDeleteRecordVcReportDesignFromPend(VcReportDesignVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		try {
			return doDeleteRecordForNonTransVcReportDesignFromWIP(vObject);
		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			logger.error("Error in Delete.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	protected int deleteFromTablesWithVRDReportDesign(String reportId, String subReportId, String tableName,
			int tabId) {
		String query = "Delete From " + tableName + " Where REPORT_ID = ? and SUB_REPORT_ID = ? and TABID = ?";
		Object[] args = { reportId, subReportId, tabId };
		return getJdbcTemplate().update(query, args);
	}

	protected ExceptionCode doDeleteRecordForNonTransVcReportDesignFromWIP(VcReportDesignVb vObject)
			throws RuntimeCustomException {
		List<VcReportDesignVb> collTempMain = null;
		List<VcReportDesignVb> collTempWIP = null;
		List<VcReportDesignVb> collTempDesignWIP = null;
		List<VcReportDesignVb> collTempPageDesignWIP = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();

		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		VcReportDesignVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		if ("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))) {
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}

		/*
		 * If record status is Work In Progress & Published And Work In Progress
		 * -- update main table status and delete sub reports
		 */
		if (vObject.getVrdStatus() == 1 || vObject.getVrdStatus() == 2) {
			/* Fetch record from WIP table */
			collTempWIP = getQueryResultsFromVrdDesign(vObject, 1, false);
			if (collTempWIP == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			/* If record not in WIP table, throw exception */
			if (collTempWIP.size() == 0) {
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTempWIP.size() > 0) {
				/*
				 * If record exist only in pend table, delete record from VRD
				 * Design WIP table Also remove configurations from other tables
				 * based on the current REPORT_ID
				 */
				collTempDesignWIP = getQueryResultsFromVrdReportDesign(vObject, 1, false);
				if (collTempDesignWIP == null) {
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				/* If record not in WIP table, throw exception */
				if (collTempDesignWIP.size() == 0) {
					exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (collTempDesignWIP.size() > 0) {
					Matcher colMatcher = Pattern
							.compile("\\<conditionalFrmt\\>(.*?)\\<\\/conditionalFrmt\\>", Pattern.DOTALL)
							.matcher(collTempDesignWIP.get(0).getReportContextXML().replaceAll("\n", "")
									.replaceAll("\r", "").replaceAll("\\s", ""));
					while (colMatcher.find()) {
						String groupCnd = colMatcher.group(1);
						if (ValidationUtil.isValid(collTempWIP.get(0).getConditionalXml())) {
							String cndXML = collTempWIP.get(0).getConditionalXml();
							cndXML = cndXML.replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s", "");
							Matcher colMatcher2 = Pattern
									.compile("\\<" + groupCnd + "\\>(.*?)\\<\\/" + groupCnd + "\\>", Pattern.DOTALL)
									.matcher(cndXML);
							if (colMatcher2.find()) {
								cndXML = cndXML.replaceAll(colMatcher2.group(0), "");
								vObject.setConditionalXml(cndXML);
							}
						}
					}
					Matcher queryMatcher = Pattern.compile("\\<Queries\\>(.*?)\\<\\/Queries\\>", Pattern.DOTALL)
							.matcher(collTempWIP.get(0).getQueryXml().replaceAll("\n", "").replaceAll("\r", "")
									.replaceAll("\\s", ""));
					while (queryMatcher.find()) {
						vObject.setQueryXml(queryMatcher.group(1)
								.replaceFirst("<Query>" + vObject.getSubReportId() + "</Query>", ""));
					}
					vObject.setQueryXml("<Queries>" + vObject.getQueryXml() + "</Queries>");

					vObject.setRecordIndicator(0);
					vObject.setMaker(intCurrentUserId);
					vObject.setVerifier(intCurrentUserId);
					retVal = doUpdateApprForVRDdesignInPend(vObject);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					} else {
						retVal = deleteFromTablesWithVRDReportDesign(vObject.getReportId(), vObject.getSubReportId(),
								"VRD_REPORT_DESIGN_WIP", vObject.getTabId());
						if (retVal != Constants.SUCCESSFUL_OPERATION) {
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						} else {
							collTempPageDesignWIP = getQueryResultsFromVRDPageDesignXML(vObject, 1, false);

							if (collTempPageDesignWIP == null) {
								exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
								throw buildRuntimeCustomException(exceptionCode);
							}
							/* If record not in WIP table, throw exception */
							if (collTempPageDesignWIP.size() == 0) {
								// exceptionCode =
								// getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
								// throw
								// buildRuntimeCustomException(exceptionCode);
							}

							if (collTempPageDesignWIP.size() > 0) {
								Matcher pageDesignMatcher = Pattern
										.compile("\\<reportContent\\>(.*?)\\<\\/reportContent\\>", Pattern.DOTALL)
										.matcher(collTempPageDesignWIP.get(0).getReportPageXMLContent()
												.replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s", ""));
								String reportPageXMlContent = collTempPageDesignWIP.get(0).getReportPageXMLContent()
										.replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s", "");

								while (pageDesignMatcher.find()) {
									String panelStyle = CommonUtils.getValueForXmlTag(pageDesignMatcher.group(1),
											"style");
									String panelType = CommonUtils.getValueForXmlTag(pageDesignMatcher.group(1),
											"type");
									String panelText = CommonUtils.getValueForXmlTag(pageDesignMatcher.group(1),
											"text");
									String subReportId = CommonUtils.getValueForXmlTag(pageDesignMatcher.group(1),
											"subReportId");

									if (subReportId.equalsIgnoreCase(vObject.getSubReportId())
											&& panelType.equalsIgnoreCase(vObject.getReportType())) {
										reportPageXMlContent = reportPageXMlContent.replace(
												"<reportContent><style>" + panelStyle + "</style><type>" + panelType
														+ "</type><text>" + panelText + "</text><subReportId>"
														+ subReportId + "</subReportId></reportContent>",
												"");
										vObject.setReportPageXMLContent(reportPageXMlContent);
									}
								}
								retVal = doUpdateApprforVRDPageDesignIntoWIP(vObject);
								if (retVal != Constants.SUCCESSFUL_OPERATION) {
									exceptionCode = getResultObject(retVal);
									throw buildRuntimeCustomException(exceptionCode);
								}
							}
						}
					}
				}
			}
		}

		/* If record status is Published -- update main table status */
		if (vObject.getVrdStatus() == 0) {
			/* Fetch record from Main table */
			collTempMain = getQueryResultsFromVrdDesign(vObject, 0, true);
			if (collTempMain == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			/* If record not in Main table, throw exception */
			if (collTempMain.size() == 0) {
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTempMain.size() > 0) {
				vObjectlocal = collTempMain.get(0);
				vObjectlocal.setRecordIndicator(0);
				vObjectlocal.setMaker(intCurrentUserId);
				vObjectlocal.setVerifier(intCurrentUserId);
				/*vObjectlocal.setVrdStatus(9);
				retVal = doUpdateApprForVRDdesign(vObjectlocal); */

				collTempWIP = getQueryResultsFromVrdReportDesign(vObject, 0, false);
				if (collTempWIP == null) {
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				/* If record not in WIP table, throw exception */
				if (collTempWIP.size() == 0) {
					exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}

				if (collTempWIP.size() > 0) {
					vObjectlocal = collTempWIP.get(0);
					vObjectlocal.setMaker(intCurrentUserId);
					vObjectlocal.setVerifier(intCurrentUserId);
					vObjectlocal.setVrdReportStatus(9);
					vObjectlocal.setQueryId(vObject.getSubReportId());
					retVal = doUpdateApprForVRDReportdesign(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
		}

		/*
		 * If record status is Published And Deleted -- Do hard delete- Delete
		 * record from Main tables
		 */
		if (vObject.getVrdStatus() == 9) {
			/* Fetch record from Main table */
			collTempMain = getQueryResultsFromVrdDesign(vObject, 0, true);
			if (collTempMain == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			/* If record not in Main table, throw exception */
			if (collTempMain.size() == 0) {
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTempMain.size() > 0) {
				/*
				 * retVal =
				 * deleteFromTablesWithVRDReportDesign(vObject.getReportId(),
				 * vObject.getSubReportId(),"VRD_REPORT_DESIGN"); if (retVal !=
				 * Constants.SUCCESSFUL_OPERATION){ exceptionCode =
				 * getResultObject(retVal); throw
				 * buildRuntimeCustomException(exceptionCode); } retVal =
				 * deleteFromTablesWithVRDDesign(vObject.getReportId(),
				 * "VRD_REPORT_DESIGN"); if (retVal !=
				 * Constants.SUCCESSFUL_OPERATION){ exceptionCode =
				 * getResultObject(retVal); throw
				 * buildRuntimeCustomException(exceptionCode); } retVal =
				 * deleteFromTablesWithVRDReportPageDesign(vObject.getReportId()
				 * , "VRD_REPORT_DESIGN"); if (retVal !=
				 * Constants.SUCCESSFUL_OPERATION){ exceptionCode =
				 * getResultObject(retVal); throw
				 * buildRuntimeCustomException(exceptionCode); }
				 */
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg("VC Report Design - Cannot delete an inactive/delete record");
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}

	public String getConditionalXML(VcReportDesignVb vObject, List<VcReportDesignVb> collTempWIP) {
		String cndXML = "";
		String groupCnd = vObject.getConditionalFmt();

		if (ValidationUtil.isValid(collTempWIP.get(0).getConditionalXml())) {
			cndXML = collTempWIP.get(0).getConditionalXml();
			cndXML = cndXML.replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s", "");

			Pattern pattern = Pattern.compile("<" + groupCnd + ">(.*?)</" + groupCnd + ">", Pattern.DOTALL);
			Matcher matcher = pattern.matcher(cndXML);
			if (matcher.find()) {
				Pattern patternAddGroup2 = Pattern
						.compile("<Conditions><" + groupCnd + ">(.*?)</" + groupCnd + "></Conditions>", Pattern.DOTALL);
				Matcher matcherAddGroup2 = patternAddGroup2.matcher(vObject.getConditionalXml());
				if (matcherAddGroup2.find()) {
					cndXML = cndXML.substring(0, cndXML.indexOf("<" + groupCnd + ">")) + "<" + groupCnd + ">"
							+ matcherAddGroup2.group(1)
							+ cndXML.substring(cndXML.indexOf("</" + groupCnd + ">"), cndXML.length());
				}
			} else {
				StringBuffer sb = new StringBuffer();
				Pattern patternAddGroup = Pattern.compile("<Conditions>(.*?)</Conditions>", Pattern.DOTALL);
				Matcher matcherAddGroup = patternAddGroup.matcher(cndXML);
				if (matcherAddGroup.find()) {
					sb.append(matcherAddGroup.group(1).replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s", ""));

					Pattern patternAddGroup2 = Pattern.compile("<Conditions>(.*?)</Conditions>", Pattern.DOTALL);
					Matcher matcherAddGroup2 = patternAddGroup2.matcher(vObject.getConditionalXml());
					if (matcherAddGroup2.find()) {
						sb.append(matcherAddGroup2.group(1).replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s",
								""));
					}
					cndXML = "<Conditions>" + sb + "</Conditions>";
				}
			}
		}
		return cndXML;
	}

	public String getQueryXML(VcReportDesignVb vObject, List<VcReportDesignVb> collTempWIP, String action) {
		if (ValidationUtil.isValid(collTempWIP.get(0).getQueryXml())) {
			collTempWIP.get(0).setQueryXml(
					collTempWIP.get(0).getQueryXml().replaceAll("\n", "").replaceAll("\r", "").replaceAll("\\s", ""));
			String existingQueryXML = CommonUtils.getValueForXmlTag(collTempWIP.get(0).getQueryXml(), "Queries");
			String appendValueStr = "<Query>" + vObject.getQueryId() + "</Query>";
			if (existingQueryXML.indexOf(appendValueStr) == -1) {
				return "<Queries>" + existingQueryXML + "<Query>" + vObject.getQueryId() + "</Query></Queries>";
			} else {
				return collTempWIP.get(0).getQueryXml();
			}
		} else {
			return "";
		}
	}

	protected ExceptionCode doUpdateRecordForNonTransVcReportDesignIntoWIP(VcReportDesignVb vObject)
			throws RuntimeCustomException {
		List<VcReportDesignVb> collTempMain = null;
		List<VcReportDesignVb> collTempWIP = null;
		List<VcReportDesignVb> collTempDesignWIP = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if ("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))) {
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}

		/* Check record existance in main table */
		collTempMain = getQueryResultsFromVrdDesign(vObject, 0, false);
		if (collTempMain == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		if (collTempMain.size() > 0) {
			/*
			 * Check to block modification of deleted record before changing it
			 * to [Work In Progress] status
			 */
			int intStaticDeletionFlag = collTempMain.get(0).getVrdStatus();
			if (intStaticDeletionFlag == Constants.PASSIVATE && vObject.getVrdStatus() == Constants.PASSIVATE) {
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			} else if (intStaticDeletionFlag == Constants.STATUS_ZERO) {

			} else {
				vObject.setVrdStatus(2);
				vObject.setDateCreation(collTempMain.get(0).getDateCreation());
			}
		}

		/* Check record existance in _WIP table */
		collTempWIP = getQueryResultsFromVrdDesign(vObject, 1, false);
		if (collTempWIP == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		/*
		 * If record not available in both MAIN and _WIP table, throw exception
		 */
		if (collTempWIP.size() == 0 && collTempMain.size() == 0) {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		/* If record available in both MAIN and _WIP table, throw exception */
		if (vObject.getVrdStatus() == Constants.STATUS_ZERO && collTempWIP.size() == 1 && collTempMain.size() == 1) {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(
					"VC Report Design - Cannot modify record from MAIN table when parallel record exist in WIP table");
			throw buildRuntimeCustomException(exceptionCode);
		}

		/*
		 * Unless the status of record being modified is [Published & Work In
		 * Progress], the status of records in _WIP table must be [Work In
		 * Progress]
		 */
		if ((0 == vObject.getVrdStatus())) {
			vObject.setVrdStatus(2);
			vObject.setVrdPageStatus(2);
			vObject.setVrdReportStatus(2);
		}
		if (!(2 == vObject.getVrdStatus())) {
			vObject.setVrdStatus(1);
			vObject.setVrdPageStatus(1);
			vObject.setVrdReportStatus(1);
		}

		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());

		if (collTempWIP.size() > 0) {
			/* retVal = doUpdateApprForVcCatalogInPend(vObject); */
			collTempDesignWIP = getQueryResultsFromVrdReportDesign(vObject, 1, false);
			if (collTempDesignWIP.size() > 0) {

				String conditionalXML = getConditionalXML(vObject, collTempWIP);
				if (!ValidationUtil.isValid(conditionalXML)) {
					conditionalXML = vObject.getConditionalXml();
				}
				vObject.setConditionalXml(conditionalXML);
				vObject.setQueryXml(collTempWIP.get(0).getQueryXml());

				retVal = doUpdateApprForVRDdesignInPend(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					vObject.setVrdReportStatus(vObject.getVrdStatus());
					retVal = doUpdateApprForVRDReportdesignInPend(vObject);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					} else {
						vObject.setVrdStatus(2);
					}
				}
			} else {
				String queryXML = getQueryXML(vObject, collTempWIP, "Insert");
				vObject.setQueryXml(queryXML);

				String conditionalXML = getConditionalXML(vObject, collTempWIP);
				if (!ValidationUtil.isValid(conditionalXML)) {
					conditionalXML = vObject.getConditionalXml();
				}
				vObject.setConditionalXml(conditionalXML);

				retVal = doUpdateApprForVRDdesignInPend(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					String sysDate = getSystemDate();
					vObject.setDateCreation(sysDate);
					vObject.setDateLastModified(sysDate);
					vObject.setVrdReportStatus(vObject.getVrdStatus());
					retVal = doInsertionApprforVRDReportDesignIntoWIP(vObject);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					} else {
						vObject.setVrdStatus(2);
					}
				}
			}
		} else {

			/* Move WIP tables data to MAIN tables */
			moveMainDataToWIP(vObject);

			/* Check record existance in _WIP table */
			collTempWIP = getQueryResultsFromVrdDesign(vObject, 1, false);
			if (collTempWIP == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			collTempDesignWIP = getQueryResultsFromVrdReportDesign(vObject, 1, false);
			if (collTempDesignWIP.size() > 0) {

				String sysDate = getSystemDate();
				vObject.setDateCreation(sysDate);
				vObject.setDateLastModified(sysDate);

				vObject.setQueryXml(collTempWIP.get(0).getQueryXml());

				String conditionalXML = getConditionalXML(vObject, collTempWIP);
				if (!ValidationUtil.isValid(conditionalXML)) {
					conditionalXML = vObject.getConditionalXml();
				}
				vObject.setConditionalXml(conditionalXML);
				retVal = doUpdateApprForVRDdesignInPend(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					vObject.setVrdReportStatus(vObject.getVrdStatus());
					retVal = doUpdateApprForVRDReportdesignInPend(vObject);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					} else {
						vObject.setVrdStatus(2);
					}
				}
			} else {

				String queryXML = getQueryXML(vObject, collTempWIP, "Insert");
				vObject.setQueryXml(queryXML);

				String conditionalXML = getConditionalXML(vObject, collTempWIP);
				if (!ValidationUtil.isValid(conditionalXML)) {
					conditionalXML = vObject.getConditionalXml();
				}
				vObject.setConditionalXml(conditionalXML);

				retVal = doUpdateApprForVRDdesignInPend(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION) {
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				} else {
					String sysDate = getSystemDate();
					vObject.setDateCreation(sysDate);
					vObject.setDateLastModified(sysDate);
					vObject.setVrdReportStatus(vObject.getVrdStatus());
					retVal = doInsertionApprforVRDReportDesignIntoWIP(vObject);
					if (retVal != Constants.SUCCESSFUL_OPERATION) {
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					} else {
						vObject.setVrdStatus(2);
					}
				}
			}
		}
		/* If record exists in WIP table, throw error */
		/* Check if record exists in WIP table */
		List collTemp = getQueryResultsFromVRDPageDesignXML(vObject, 1, false);
		if (collTemp == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String sysDate = getSystemDate();
		vObject.setDateLastModified(sysDate);
		if (collTemp.size() > 0) {
			vObject.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setVrdPageStatus(vObject.getVrdStatus());
			retVal = doUpdateApprforVRDPageDesignIntoWIP(vObject);
			if (retVal < Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			} else {
				return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
		}

		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
	}

	protected ExceptionCode doUpdateRecordForNonTransVcReportDesignPromptIntoWIP(VcReportDesignVb vObject)
			throws RuntimeCustomException {
		List<VcReportDesignVb> collTempMain = null;
		List<VcReportDesignVb> collTempWIP = null;
		List<VcReportDesignVb> collTempDesignWIP = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if ("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))) {
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}

		/* Check record existance in main table */
		collTempMain = getQueryResultsFromVrdDesign(vObject, 0, false);
		if (collTempMain == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		if (collTempMain.size() > 0) {
			/*
			 * Check to block modification of deleted record before changing it
			 * to [Work In Progress] status
			 */
			int intStaticDeletionFlag = collTempMain.get(0).getVrdStatus();
			if (intStaticDeletionFlag == Constants.PASSIVATE && vObject.getVrdStatus() == Constants.PASSIVATE) {
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			} else if (intStaticDeletionFlag == Constants.STATUS_ZERO) {

			} else {
				vObject.setVrdStatus(2);
				vObject.setDateCreation(collTempMain.get(0).getDateCreation());
			}
		}

		/* Check record existance in _WIP table */
		collTempWIP = getQueryResultsFromVrdReportPrompt(vObject, 1, false);
		if (collTempWIP == null) {
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		/*
		 * If record not available in both MAIN and _WIP table, throw exception
		 */
		if (collTempWIP.size() == 0 && collTempMain.size() == 0) {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		/* If record available in both MAIN and _WIP table, throw exception */
		if (vObject.getVrdStatus() == Constants.STATUS_ZERO && collTempWIP.size() == 1 && collTempMain.size() == 1) {
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(
					"VC Report Design Prompts - Cannot modify record from MAIN table when parallel record exist in WIP table");
			throw buildRuntimeCustomException(exceptionCode);
		}

		/*
		 * Unless the status of record being modified is [Published & Work In
		 * Progress], the status of records in _WIP table must be [Work In
		 * Progress]
		 */
		if (!(2 == vObject.getVrdStatus())) {
			vObject.setVrdStatus(1);
		}

		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setMaker(getIntCurrentUserId());
		vObject.setVerifier(getIntCurrentUserId());
		String sysDate = getSystemDate();
		vObject.setDateCreation(sysDate);
		vObject.setDateLastModified(sysDate);
		vObject.setVrdPromptStatus(0);

		strApproveOperation = Constants.MODIFY;
		strCurrentOperation = Constants.MODIFY;

		if (collTempWIP.size() > 0) {
			/* Check record existance in _WIP table */
			retVal = doUpdateApprforVRDReportPrompts(vObject, "VRD_PROMPT_DESIGN_WIP");

		} else {
			/* Move WIP tables data to MAIN tables */
			moveMainDataToWIP(vObject);

			/* Check record existance in _WIP table */
			collTempWIP = getQueryResultsFromVrdReportPrompt(vObject, 1, false);
			if (collTempWIP == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTempWIP.size() > 0) {
				retVal = doUpdateApprforVRDReportPrompts(vObject, "VRD_PROMPT_DESIGN_WIP");
			}
		}

		if (retVal != Constants.SUCCESSFUL_OPERATION) {
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		} else {
			return getResultObject(Constants.SUCCESSFUL_OPERATION);

		}
	}

	protected int doUpdateApprForVRDdesign(VcReportDesignVb vObject) {
		String query = "UPDATE VRD_DESIGN SET QUERY_XML = ?, CONDITIONAL_XML = ?, "
				+ "VRD_STATUS = ?, RECORD_INDICATOR = ?, MAKER = ?, " + "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate "
				+ "WHERE REPORT_ID = ?";
		Object[] args = { vObject.getVrdStatus(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getReportId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getQueryXml()) ? vObject.getQueryXml() : ""; // QUERY_XML
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			clobData = ValidationUtil.isValid(vObject.getConditionalXml()) ? vObject.getConditionalXml() : ""; // CONDITIONAL_XML
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());
			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doUpdateApprForVRDdesignInPend(VcReportDesignVb vObject) {
		String query = "UPDATE VRD_DESIGN_WIP SET QUERY_XML = ?, CONDITIONAL_XML = ?, "
				+ "VRD_STATUS = ?, RECORD_INDICATOR = ?, MAKER = ?, " + "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate "
				+ "WHERE REPORT_ID = ?";
		Object[] args = { vObject.getVrdStatus(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getReportId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getQueryXml()) ? vObject.getQueryXml() : ""; // QUERY_XML
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			clobData = ValidationUtil.isValid(vObject.getConditionalXml()) ? vObject.getConditionalXml() : ""; // CONDITIONAL_XML
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());
			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	public int doUpdateApprForVRDReportdesign(VcReportDesignVb vObject) {
		String query = "UPDATE VRD_REPORT_DESIGN SET REPORT_CONTEXT = ?,"
				+ "VRD_REPORT_STATUS = ?, RECORD_INDICATOR = 0, MAKER = ?, "
				+ "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate " + "WHERE REPORT_ID = ? and SUB_REPORT_ID=? and TABID=?";
		Object[] args = { vObject.getVrdReportStatus(), vObject.getMaker(), vObject.getVerifier(),
				vObject.getReportId(), vObject.getQueryId(), vObject.getTabId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getReportContextXML()) ? vObject.getReportContextXML()
					: ""; // REPORT_CONTEXT
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	public int doUpdateApprForVRDReportdesignInPend(VcReportDesignVb vObject) {
		String query = "UPDATE VRD_REPORT_DESIGN_WIP SET REPORT_CONTEXT = ?,"
				+ "VRD_REPORT_STATUS = ?, REPORT_TYPE = ?,  RECORD_INDICATOR = 0, MAKER = ?, "
				+ "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate " + "WHERE REPORT_ID = ? and SUB_REPORT_ID=? and TABID=?";
		Object[] args = { vObject.getVrdReportStatus(), vObject.getReportType(), vObject.getMaker(), vObject.getVerifier(), vObject.getReportId(),
				vObject.getSubReportId(), vObject.getTabId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getReportContextXML()) ? vObject.getReportContextXML()
					: ""; // REPORT_CONTEXT
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doInsertionApprforVRDPageDesignIntoWIP(VcReportDesignVb vObject) {
		String query = "Insert into VRD_PAGE_DESIGN_WIP (REPORT_ID, PAGE_ID, PAGE_TITLE, PROMPT_PAGE_SORT, "
				+ " PAGE_SORT, VRD_PAGE_STATUS_NT, VRD_PAGE_STATUS, "
				+ " RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ " DATE_CREATION, HEADER_XML_CONTENT, FOOTER_XML_CONTENT,REPORT_XML_CONTENT) Values "
				+ " (?, ?, ?,?, ?, ?, ?, ?, ?, ?, ? ,?, SysDate,SysDate,?,?,?)";
		Object[] args = { vObject.getReportId(), vObject.getPageId(), vObject.getPromptPageTitle(),
				vObject.getPromptPageSort(), vObject.getPageSort(), vObject.getVrdPageStatusNT(),
				vObject.getVrdPageStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
				intCurrentUserId, intCurrentUserId, vObject.getInternalStatus() };

		int argumentLength = args.length;
		Connection con = null;
		PreparedStatement ps = null;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getHeaderXMLContent()) ? vObject.getHeaderXMLContent()
					: ""; // HEADER_XML_CONTENT
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());

			String clobFooterData = ValidationUtil.isValid(vObject.getFooterXMLContent())
					? vObject.getFooterXMLContent() : ""; // FOOTER_XML_CONTENT
			ps.setCharacterStream(++argumentLength, new StringReader(clobFooterData), clobFooterData.length());

			String clobReportData = ValidationUtil.isValid(vObject.getReportPageXMLContent())
					? vObject.getReportPageXMLContent() : ""; // REPORT_XML_CONTENT
			ps.setCharacterStream(++argumentLength, new StringReader(clobReportData), clobReportData.length());

			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doUpdateApprforVRDPageDesign(VcReportDesignVb vObject) {
		String query = "UPDATE VRD_PAGE_DESIGN SET REPORT_XML_CONTENT = ?,"
				+ "VRD_PAGE_STATUS = 0, RECORD_INDICATOR = 0, MAKER = ?, "
				+ "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate " + "WHERE REPORT_ID = ? ";
		Object[] args = { vObject.getMaker(), vObject.getVerifier(), vObject.getReportId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getReportPageXMLContent())
					? vObject.getReportPageXMLContent() : ""; // REPORT_PAGE_XML_CONTENT
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doUpdateApprforVRDPageDesignIntoWIP(VcReportDesignVb vObject) {
		String query = "UPDATE VRD_PAGE_DESIGN_WIP SET REPORT_XML_CONTENT = ?,"
				+ "VRD_PAGE_STATUS = ?, RECORD_INDICATOR = 0, MAKER = ?, "
				+ "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate WHERE REPORT_ID = ? ";
		Object[] args = { vObject.getVrdPageStatus(), vObject.getMaker(), vObject.getVerifier(),vObject.getReportId()};
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getReportPageXMLContent())
					? vObject.getReportPageXMLContent() : ""; // REPORT_PAGE_XML_CONTENT
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doInsertionApprforVRDDesignIntoWIP(VcReportDesignVb vObject) {
		String query = "Insert into VRD_DESIGN_WIP (REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, "
				+ " VRD_STATUS_NT, VRD_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ "DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR, QUERY_XML, CONDITIONAL_XML) Values "
				+ " (?, ?, ?, ?, ?, ?, ?, ?, SysDate,SysDate,?,?, ?, ?)";
		Object[] args = { vObject.getReportId(), vObject.getReportDescription(), vObject.getReportTitle(),
				"2000" , vObject.getVrdStatus(), intCurrentUserId, intCurrentUserId,
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator() };

		int argumentLength = args.length;
		Connection con = null;
		PreparedStatement ps = null;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getQueryXml()) ? vObject.getQueryXml() : ""; // QUERY_XML
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());

			clobData = ValidationUtil.isValid(vObject.getConditionalXml()) ? vObject.getConditionalXml() : ""; // CONDITIONAL_XML
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doInsertionApprforVRDReportDesignIntoWIP(VcReportDesignVb vObject) {
		String query = "Insert into VRD_REPORT_DESIGN_WIP (PAGE_ID, SUB_REPORT_ID, REPORT_ID, "
				+ " REPORT_TYPE_AT, REPORT_TYPE, TABID, "
				+ " VRD_REPORT_STATUS_NT, VRD_REPORT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ " DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR,REPORT_CONTEXT) Values "
				+ " (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate,SysDate, ?, ?, ?)";
		Object[] args = { vObject.getPageId(), vObject.getSubReportId(), vObject.getReportId(),
				vObject.getReportTypeAT(), vObject.getReportType(), vObject.getTabId(), "2000",
				vObject.getVrdReportStatus(), intCurrentUserId, intCurrentUserId, vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),
				vObject.getRecordIndicator() };

		int argumentLength = args.length;
		Connection connection = null;
		PreparedStatement ps = null;
		try {
			connection = getConnection();
			ps = connection.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getReportContextXML()) ? vObject.getReportContextXML()
					: ""; // REPORT_CONTEXT
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}

	public synchronized int getMaxVersionNumber(VcReportDesignVb vObject) {
		String sql = "";
		try {
			sql = "select MAX(VERSION_NO) VERSION_NO from VRD_DESIGN_AD where REPORT_ID='" + vObject.getReportId()
					+ "'";
			return getJdbcTemplate().queryForObject(sql, Integer.class);
		} catch (Exception e) {
			// e.printStackTrace();
			return 0;
		}
	}

	/* Publish Functionality Start */
	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode doPublishToMain(VcReportDesignVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();
		strApproveOperation = "PUBLISH";
		strErrorDesc = "";
		strCurrentOperation = "PUBLISH";
		setServiceDefaults();
		try {
			setServiceDefaults();

			/* Confirm record existence in WIP table */
			List<VcReportDesignVb> vrdDesignVbList = getQueryResultsFromVrdDesign(vObject, 1, false);
			if (vrdDesignVbList == null || vrdDesignVbList.size() != 1) {
				strErrorDesc = "Record doesnot exist or more than one record exists in VRD_DESIGN_WIP table with "
						+ vObject.getReportId() + " as Report_ID.";
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			} else {
				if ("R".equalsIgnoreCase(vObject.getPublishAs())) {
					vrdDesignVbList.get(0).setRepCategory(vObject.getRepCategory());
					vrdDesignVbList.get(0).setRepSubCategory(vObject.getRepSubCategory());
					vrdDesignVbList.get(0).setReportCatLink(vObject.getReportCatLink());
					vrdDesignVbList.get(0).setReportCategoriesHier(vObject.getReportCategoriesHier());
					vrdDesignVbList.get(0).setDeleteReportCategories(vObject.getDeleteReportCategories());
					vrdDesignVbList.get(0).setReportType("R");
					doPublishInReportSuite(vrdDesignVbList.get(0));
				} else if ("SW".equalsIgnoreCase(vObject.getPublishAs()) || "DW".equalsIgnoreCase(vObject.getPublishAs())
						|| "SH".equalsIgnoreCase(vObject.getPublishAs()) || "DH".equalsIgnoreCase(vObject.getPublishAs())) {
					vrdDesignVbList.get(0).setRepCategory(vObject.getRepCategory());
					vrdDesignVbList.get(0).setRepSubCategory(vObject.getRepSubCategory());
					vrdDesignVbList.get(0).setReportType("W");
					vrdDesignVbList.get(0).setMakerName(vObject.getReportType());
					doPublishInReportSuite(vrdDesignVbList.get(0));
					if("DW".equalsIgnoreCase(vObject.getPublishAs())){
						vObject.setWidgetWidth("Y");
					}
					if("DH".equalsIgnoreCase(vObject.getPublishAs())){
						vObject.setWidgetHeight("Y");
					}
					doInsertionApprForWidget(vrdDesignVbList.get(0), vObject.getWidgetWidth(), vObject.getWidgetHeight());
				}
			}

			/* Get version number to be used */
			int versionNumber = getMaxVersionNumber(vObject);
			versionNumber++;

			/* Move MAIN tables data to AD tables */
			moveMainDataToAD(vObject, versionNumber);

			/* Delete data from MAIN tables */
			deleteDataFromTables(vObject, true);

			/* Move WIP tables data to MAIN tables */
			moveWipDataToMain(vObject);

			/* Delete data from WIP tables */
			deleteDataFromTables(vObject, false);

		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (Exception ex) {
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}

	public int doPublishInReportSuite(VcReportDesignVb vObject) {
		int retVal = 0;
		List<ReportsWriterVb> reportLinkerlst = null;
		List<ReportsWriterVb> reportCategorylst = null;
		ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
		reportsWriterVb.setReportId(vObject.getReportId());
		reportsWriterVb.setReportDescription(vObject.getReportDescription());
		reportsWriterVb.setReportTitle(vObject.getReportTitle());
		reportsWriterVb.setReportCatLink(vObject.getReportCatLink());
		reportsWriterVb.setReportCategoriesHier(vObject.getReportCategoriesHier());
		reportsWriterVb.setDeleteReportCategories(vObject.getDeleteReportCategories());
		
		if ("R".equalsIgnoreCase(vObject.getReportType())) {
			reportsWriterVb.setReportType("V");
			reportsWriterVb.setReportCategory(vObject.getRepCategory());
			reportsWriterVb.setSubCategory(vObject.getRepSubCategory());
			reportsWriterVb.setDisplayType("");
		} else {
			reportsWriterVb.setReportType("W");
			reportsWriterVb.setReportCategory("MASKED");
			reportsWriterVb.setSubCategory("WIDGET");
			reportsWriterVb.setDisplayType(vObject.getMakerName());
		}
		reportsWriterVb.setRwStatus(0);
		reportsWriterVb.setMaker(vObject.getMaker());
		reportsWriterVb.setVerifier(vObject.getMaker());
		reportsWriterVb.setDateCreation(vObject.getDateCreation());
		reportsWriterVb.setDateLastModified(vObject.getDateLastModified());
		reportsWriterVb.setRecordIndicator(0);
		reportsWriterVb.setLabelRowCount(0);
		reportsWriterVb.setLabelColCount(0);
		reportsWriterVb.setProcedure1("NONE");
		List<ReportsWriterVb> reportWriterList = getReportSuiteDao().getQueryResults(reportsWriterVb, 0);
		if (reportWriterList != null && reportWriterList.size() > 0) {
			retVal = getReportSuiteDao().doUpdateAppr(reportsWriterVb);
		}else{
			retVal =  getReportSuiteDao().doInsertionAppr(reportsWriterVb);
		}
		//reportCategorylst = getQueryResultsCategory(vObject, Constants.STATUS_ZERO);
		if(ValidationUtil.isValid(vObject.getReportCategoriesHier())){
			String newFolderCreation[] = vObject.getReportCategoriesHier().split("\\[");
			if(newFolderCreation.length > 0){
				for(String newFolderDetail : newFolderCreation){
					if(!ValidationUtil.isValid(newFolderDetail)){
						continue;
					}
					String newFolderSub[] = newFolderDetail.split("-");
					/*if(vObject.getDeleteReportCategories().contains(newFolderSub[0])){
						continue;
					}*/
					retVal = doInsertionApprReportCatgegory(reportsWriterVb,newFolderSub[0],newFolderSub[1],newFolderSub[2]);
				}
			}
		}
		retVal = doDeleteRSLinker(reportsWriterVb);
		if(ValidationUtil.isValid(vObject.getReportCatLink())){
			String reportLink[] = vObject.getReportCatLink().split("-");
			for(String reportCat : reportLink){
				ReportsWriterVb vObjectLocal = new ReportsWriterVb();
				vObjectLocal = reportsWriterVb;
				vObjectLocal.setReportCatLink(reportCat);
				retVal = doInsertionApprReportLinker(vObjectLocal);
			}
		}
		return retVal;
	}

	private int doInsertionApprForWidget(VcReportDesignVb vObject, String width, String height) {
		String query = "SELECT COUNT(1) FROM RS_WIDGETS where REPORT_ID='" + vObject.getReportId() + "'";
		if (0 == getJdbcTemplate().queryForObject(query, Integer.class)) {
			query = "Insert into RS_WIDGETS"
					+ " (REPORT_ID, DISPLAY_ORDER, DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG, RSW_STATUS_NT, "
					+ " RSW_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, "
					+ " INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, DATE_FORMAT, HEADER_COLUMNS)" + " Values"
					+ " (?, 1, ?, ?, 1, " + " 0, 7, 0, ?, ?, " + " 0, sysdate, sysdate, NULL, NULL)";
			Object args[] = { vObject.getReportId(), width, height, vObject.getMaker(), vObject.getMaker() };

			return getJdbcTemplate().update(query, args);
		} else {
			query = "UPDATE RS_WIDGETS set MAKER = ? ,VERIFIER = ?, DOUBLE_WIDTH_FLAG = ?,  DOUBLE_HEIGHT_FLAG = ? where report_Id = ?";
			Object args[] = { vObject.getMaker(), vObject.getMaker(), width, height, vObject.getReportId() };
			return getJdbcTemplate().update(query, args);
		}

	}

	public void moveMainDataToAD(VcReportDesignVb vObject, int versionNumber) {
		/* For VRD_DESIGN */
		String sql = "SELECT COUNT(1) FROM VRD_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		int existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount > 0) {
			sql = "INSERT INTO VRD_DESIGN_AD " + "SELECT T.*,'" + versionNumber
					+ "' AS VERSION_NO FROM VRD_DESIGN T WHERE REPORT_ID='" + vObject.getReportId() + "'";
			getJdbcTemplate().update(sql);
		}

		/* For VRD_REPORT_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_REPORT_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount > 0) {
			sql = "INSERT INTO VRD_REPORT_DESIGN_AD " + "SELECT T.*,'" + versionNumber
					+ "' AS VERSION_NO FROM VRD_REPORT_DESIGN T WHERE REPORT_ID='" + vObject.getReportId() + "'";
			getJdbcTemplate().update(sql);
		}

		/* For VRD_PAGE_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_PAGE_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount > 0) {
			sql = "INSERT INTO VRD_PAGE_DESIGN_AD " + "SELECT T.*,'" + versionNumber
					+ "' AS VERSION_NO FROM VRD_PAGE_DESIGN T WHERE REPORT_ID='" + vObject.getReportId() + "'";
			getJdbcTemplate().update(sql);
		}

		/* For VRD_PROMPT_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_PROMPT_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount > 0) {
			sql = "INSERT INTO VRD_PROMPT_DESIGN_AD " + "SELECT T.*,'" + versionNumber
					+ "' AS VERSION_NO FROM VRD_PROMPT_DESIGN T WHERE REPORT_ID='" + vObject.getReportId() + "'";
			getJdbcTemplate().update(sql);
		}
	}

	public void deleteDataFromTables(VcReportDesignVb vObject, boolean mainTable) {
		if (mainTable) {
			/* For VRD_DESIGN */
			String sql = "DELETE FROM VRD_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

			/* For VRD_REPORT_DESIGN */
			sql = "DELETE FROM VRD_REPORT_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

			/* For VRD_PAGE_DESIGN */
			sql = "DELETE FROM VRD_PAGE_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

			/* For VRD_PROMPT_DESIGN */
			sql = "DELETE FROM VRD_PROMPT_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

		} else {
			/* For VRD_DESIGN_WIP */
			String sql = "DELETE FROM VRD_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

			/* For VRD_REPORT_DESIGN_WIP */
			sql = "DELETE FROM VRD_REPORT_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

			/* For VRD_PAGE_DESIGN_WIP */
			sql = "DELETE FROM VRD_PAGE_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);

			/* For VRD_PAGE_DESIGN_WIP */
			sql = "DELETE FROM VRD_PROMPT_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "' ";
			getJdbcTemplate().update(sql);
		}
	}

	public void moveWipDataToMain(VcReportDesignVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();

		/* For VRD_DESIGN */
		String sql = "SELECT COUNT(1) FROM VRD_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "'";
		int existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount == 0) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("No records in work in progress table(VRD_DESIGN_WIP)");
			throw buildRuntimeCustomException(exceptionCode);
		}
		sql = "INSERT INTO VRD_DESIGN " + "SELECT CATALOG_ID, VRD_STATUS_NT, 0 VRD_STATUS, "
				+ "RECORD_INDICATOR_NT, RECORD_INDICATOR,  " + intCurrentUserId + " as MAKER, " + intCurrentUserId
				+ " as VERIFIER, " + "INTERNAL_STATUS, sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION, "
				+ "QUERY_XML, CONDITIONAL_XML, REPORT_ID, '"+vObject.getReportDescription()+"', '"+vObject.getReportTitle()+"', REPORT_CATEGORY_AT,REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY "
				+ "FROM VRD_DESIGN_WIP " + "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		getJdbcTemplate().update(sql);

		/* For VRD_REPORT_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_REPORT_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount == 0) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("No records in work in progress table(VRD_REPORT_DESIGN_WIP)");
			throw buildRuntimeCustomException(exceptionCode);
		}
		sql = "INSERT INTO VRD_REPORT_DESIGN "
				+ "SELECT PAGE_ID, SUB_REPORT_ID, REPORT_TYPE_AT, REPORT_TYPE, REPORT_CONTEXT, "
				+ "VRD_REPORT_STATUS_NT, Case when VRD_REPORT_STATUS = 9 then VRD_REPORT_STATUS Else 0 End VRD_REPORT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,  "
				+ intCurrentUserId + " as MAKER, " + intCurrentUserId + " as VERIFIER, INTERNAL_STATUS, "
				+ "sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION, TABID, REPORT_ID FROM VRD_REPORT_DESIGN_WIP "
				+ "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		
		getJdbcTemplate().update(sql);

		/* For VRD_PAGE_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_PAGE_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount == 0) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("No records in work in progress table(VRD_PAGE_DESIGN_WIP)");
			throw buildRuntimeCustomException(exceptionCode);
		}
		sql = "INSERT INTO VRD_PAGE_DESIGN "
				+ "SELECT REPORT_ID, PAGE_ID, PAGE_TITLE, HEADER_XML_CONTENT, FOOTER_XML_CONTENT, PROMPT_PAGE_SORT, REPORT_XML_CONTENT, PAGE_SORT, "
				+ "VRD_PAGE_STATUS_NT, 0 VRD_PAGE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + intCurrentUserId
				+ " as MAKER, " + intCurrentUserId + " as VERIFIER, "
				+ "INTERNAL_STATUS, sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION "
				+ "FROM VRD_PAGE_DESIGN_WIP " + "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		getJdbcTemplate().update(sql);

		/* For VRD_PROMPT_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_PROMPT_DESIGN_WIP WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		List<VcReportDesignVb> collTemp = getQueryResultsFromVrdReportDesign(vObject, 1, false);
		if (existanceCount == 0) {
			boolean hashVarExisting = false;
			for (VcReportDesignVb subReportVb : collTemp) {
				if (!hashVarExisting) {
					if ("M".equalsIgnoreCase(
							CommonUtils.getValueForXmlTag(subReportVb.getReportContextXML(), "QueryType"))) {
						List<String> list = new ArrayList<String>(1);
						list.add(CommonUtils.getValueForXmlTag(subReportVb.getReportContextXML(), "vrdQuery"));
						VcReportDesignVb vcQueryVb = (VcReportDesignVb) findAllVcQueries(list).get(0);
						if (Integer.parseInt(((formHashList(vcQueryVb)).getResponse()).toString()) > 0)
							hashVarExisting = true;
					} else {
						List<VcReportDesignVb> vcqdVbList = findActiveVcqDQueries(
								CommonUtils.getValueForXmlTag(subReportVb.getReportContextXML(), "vrdQuery"));
						if(vcqdVbList.size()>0){
							Matcher matcherObj = Pattern.compile("#(.*?)#", Pattern.DOTALL)
									.matcher(CommonUtils.getValueForXmlTag(vcqdVbList.get(0).getQueryColumnXml(), "where"));
							if (matcherObj.find())
								hashVarExisting = true;
						}
					}
				}
			}
			if (hashVarExisting) {
				exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg("No records in work in progress table(VRD_PROMPT_DESIGN_WIP)");
				throw buildRuntimeCustomException(exceptionCode);
			}
		}else{
			Set<String> hashVarSet = new HashSet<String>();
			for (VcReportDesignVb subReportVb : collTemp) {
				String queryType = CommonUtils.getValueForXmlTag(subReportVb.getReportContextXML(), "QueryType");
				
				List<VcReportDesignVb> queryIdList = null;
				if("D".equalsIgnoreCase(queryType)){
					queryIdList = findActiveVcqDQueries(
							CommonUtils.getValueForXmlTag(subReportVb.getReportContextXML(), "vrdQuery"));
					exceptionCode = getListOfManualQueryIdsWithThisVCQD(queryIdList.get(0));
					if(exceptionCode.getErrorCode()==Constants.SUCCESSFUL_OPERATION){
						HashSet<String> manualQueryIdsSet = (HashSet<String>) exceptionCode.getResponse();
						if(manualQueryIdsSet!=null){
							for(String usedQueryId:manualQueryIdsSet){
								List<VcReportDesignVb> usedQueryIdVb = findActiveVcQueries(usedQueryId);
								ExceptionCode exceCodeHashMap = formHashList(usedQueryIdVb.get(0));
								if (exceCodeHashMap != null
										&& exceCodeHashMap.getErrorCode() == Constants.SUCCESSFUL_OPERATION) {
									String[] returnArr = (String[]) exceCodeHashMap.getOtherInfo();
									for (String hashVar : returnArr) {
										hashVarSet.add(hashVar);
									}
								}
							}
						}
					}
				}else{
					queryIdList = findActiveVcQueries(
							CommonUtils.getValueForXmlTag(subReportVb.getReportContextXML(), "vrdQuery"));
				}
				if ("D".equalsIgnoreCase(queryType)) {
					queryIdList.get(0).setSqlQuery(queryIdList.get(0).getQueryColumnXml());
				}
				ExceptionCode exceCodeHashMap = formHashList(queryIdList.get(0));
				if (exceCodeHashMap != null
						&& exceCodeHashMap.getErrorCode() == Constants.SUCCESSFUL_OPERATION) {
					String[] returnArr = (String[]) exceCodeHashMap.getOtherInfo();
					for (String hashVar : returnArr) {
						hashVarSet.add(hashVar);
					}
				}
			}
			
			collTemp = getQueryResultsFromVrdReportPrompt(vObject, 1, false);
			if (collTemp == null) {
				exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
				exceptionCode.setErrorMsg("Problem with records in Prompt table(VRD_PROMPT_DESIGN_WIP)");
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(collTemp.size()>0){
				VcReportDesignVb reportPromptDesignVb = collTemp.get(0);
				if(ValidationUtil.isValid(reportPromptDesignVb.getReportContextXML())){
					StringBuffer updateStrForPromptDesignXml = new StringBuffer();
					Matcher matObj = Pattern.compile("\\<promptValue(.*?)\\>(.*?)\\<\\/promptValue(.*?)\\>",Pattern.DOTALL).matcher(reportPromptDesignVb.getReportContextXML());
					int index = 1;
					Set<String> existingHashVarSet = new HashSet<String>();
					String promptLastIndex = "";
					while(matObj.find()){
						String promptId = CommonUtils.getValueForXmlTag(matObj.group(2),"prompt_name");
						if(hashVarSet.contains(promptId)){
							updateStrForPromptDesignXml.append("<promptValue"+index+">"+matObj.group(2)+"</promptValue"+index+">");
							existingHashVarSet.add(promptId);
						}
						promptLastIndex = matObj.group(1);
						index++;
					}
					
					
					int startIndex = reportPromptDesignVb.getReportContextXML().indexOf("<promptValue1>");
					int endIndex = reportPromptDesignVb.getReportContextXML().indexOf("</promptValue"+promptLastIndex+">");
					
					String promptDesignXml = (reportPromptDesignVb.getReportContextXML()).substring(0, startIndex)+updateStrForPromptDesignXml+(reportPromptDesignVb.getReportContextXML()).substring((endIndex+14+promptLastIndex.length()), reportPromptDesignVb.getReportContextXML().length());
					
					hashVarSet.removeAll(existingHashVarSet);
					if(hashVarSet.size()>0){
						exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
						exceptionCode.setErrorMsg("Properties for prompts corresponding to this report is not fully set"+String.valueOf(hashVarSet));
						throw buildRuntimeCustomException(exceptionCode);
					}
					
					sql = "UPDATE VRD_PROMPT_DESIGN_WIP SET PROMPT_XML_CONTENT = '"+promptDesignXml+"' WHERE REPORT_ID='"+vObject.getReportId()+"'";
					getJdbcTemplate().update(sql);
				}
			}
		}
		sql = "INSERT INTO VRD_PROMPT_DESIGN "
				+ "SELECT REPORT_ID, PROMPT_PAGE_ID, PROMPT_PAGE_TITLE, PROMPT_XML_CONTENT, PROMPT_PAGE_SORT, "
				+ "VRD_PROMPT_STATUS_NT, 0 VRD_PROMPT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, "
				+ intCurrentUserId + " as MAKER, " + intCurrentUserId + " as VERIFIER, "
				+ "INTERNAL_STATUS, sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION "
				+ "FROM VRD_PROMPT_DESIGN_WIP " + "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		getJdbcTemplate().update(sql);

	}
	/* Publish Functionality End */

	public void moveMainDataToWIP(VcReportDesignVb vObject) {
		ExceptionCode exceptionCode = new ExceptionCode();

		/* For VRD_DESIGN_WIP */
		String sql = "SELECT COUNT(1) FROM VRD_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		int existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount == 0) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("No records in work in progress table(VRD_DESIGN)");
			throw buildRuntimeCustomException(exceptionCode);
		}
		sql = "INSERT INTO VRD_DESIGN_WIP " + "SELECT CATALOG_ID, VRD_STATUS_NT, 2 VRD_STATUS, "
				+ "RECORD_INDICATOR_NT, RECORD_INDICATOR,  " + intCurrentUserId + " as MAKER, " + intCurrentUserId
				+ " as VERIFIER, " + "INTERNAL_STATUS, sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION, "
				+ "QUERY_XML, CONDITIONAL_XML, REPORT_ID, '"+vObject.getReportDescription()+"', '"+vObject.getReportTitle()+"', REPORT_CATEGORY_AT,REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY "
				+ "FROM VRD_DESIGN " + "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		getJdbcTemplate().update(sql);

		/* For VRD_REPORT_DESIGN_WIP */
		sql = "SELECT COUNT(1) FROM VRD_REPORT_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount == 0) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("No records in work in progress table(VRD_REPORT_DESIGN)");
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		sql = "INSERT INTO VRD_REPORT_DESIGN_WIP "
				+ "SELECT PAGE_ID, SUB_REPORT_ID, REPORT_TYPE_AT, REPORT_TYPE, REPORT_CONTEXT, "
				+ "VRD_REPORT_STATUS_NT,Case when VRD_REPORT_STATUS = 9 then VRD_REPORT_STATUS "
                + "Else 2 End VRD_REPORT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,  "
				+ intCurrentUserId + " as MAKER, " + intCurrentUserId + " as VERIFIER, INTERNAL_STATUS, "
				+ "sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION, TABID, REPORT_ID FROM VRD_REPORT_DESIGN "
				+ "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		getJdbcTemplate().update(sql);

		/* For VRD_PAGE_DESIGN */
		sql = "SELECT COUNT(1) FROM VRD_PAGE_DESIGN WHERE REPORT_ID='" + vObject.getReportId() + "'";
		existanceCount = getJdbcTemplate().queryForInt(sql);
		if (existanceCount == 0) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("No records in work in progress table(VRD_PAGE_DESIGN)");
			throw buildRuntimeCustomException(exceptionCode);
		}
		sql = "INSERT INTO VRD_PAGE_DESIGN_WIP "
				+ "SELECT REPORT_ID, PAGE_ID, PAGE_TITLE, HEADER_XML_CONTENT, FOOTER_XML_CONTENT, PROMPT_PAGE_SORT, REPORT_XML_CONTENT, PAGE_SORT, "
				+ "VRD_PAGE_STATUS_NT, 2 VRD_PAGE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + intCurrentUserId
				+ " as MAKER, " + intCurrentUserId + " as VERIFIER, "
				+ "INTERNAL_STATUS, sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION " + "FROM VRD_PAGE_DESIGN "
				+ "WHERE REPORT_ID='" + vObject.getReportId() + "'";
		getJdbcTemplate().update(sql);

		/* For VRD_PROMPT_DESIGN */
		/*
		 * sql = "SELECT COUNT(1) FROM VRD_PROMPT_DESIGN WHERE REPORT_ID='"
		 * +vObject.getReportId()+"'"; existanceCount =
		 * getJdbcTemplate().queryForInt(sql); if(existanceCount==0){
		 * exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
		 * exceptionCode.setErrorMsg(
		 * "No records in work in progress table(VRD_PROMPT_DESIGN)"); throw
		 * buildRuntimeCustomException(exceptionCode); }
		 */
		sql = "INSERT INTO VRD_PROMPT_DESIGN_WIP "
				+ "SELECT REPORT_ID, PROMPT_PAGE_ID, PROMPT_PAGE_TITLE, PROMPT_XML_CONTENT, PROMPT_PAGE_SORT, "
				+ "VRD_PROMPT_STATUS_NT, 2 VRD_PROMPT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, "
				+ intCurrentUserId + " as MAKER, " + intCurrentUserId + " as VERIFIER, "
				+ "INTERNAL_STATUS, sysdate as DATE_LAST_MODIFIED, sysdate as DATE_CREATION "
				+ "FROM VRD_PROMPT_DESIGN " + "WHERE REPORT_ID='" + vObject.getReportId() + "'";

		getJdbcTemplate().update(sql);
	}

	protected int doInsertionVRDReport(VcReportDesignVb vObject) {
		String query = "Insert into VRD_DESIGN (CATALOG_ID, REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, "
				+ " VRD_STATUS_NT, VRD_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ "DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR, QUERY_XML, CONDITIONAL_XML) Values "
				+ " (?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate,SysDate,?,?, ?, ?)";
		Object[] args = { vObject.getQueryId(), vObject.getReportId(), vObject.getReportDescription(),
				vObject.getReportTitle(), vObject.getVrdStatusNt(), 1, vObject.getMaker(), vObject.getVerifier(),
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator() };

		int argumentLength = args.length;
		Connection connection = null;
		PreparedStatement ps = null;
		try {
			connection = getConnection();
			ps = connection.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getQueryXml()) ? vObject.getQueryXml() : ""; // QUERY_XML
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());

			clobData = ValidationUtil.isValid(vObject.getConditionalXml()) ? vObject.getConditionalXml() : ""; // CONDITIONAL_XML
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(connection, getDataSource());
		}
	}

	protected int doInsertionVRDReportDesign(VcReportDesignVb vObject) {
		String query = "Insert into VRD_REPORT_DESIGN (PAGE_ID, SUB_REPORT_ID, REPORT_ID, REPORT_TYPE_AT, REPORT_TYPE, "
				+ "TABID, "
				+ "VRD_REPORT_STATUS_NT, VRD_REPORT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ "DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR,REPORT_CONTEXT) Values "
				+ " (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate,SysDate, ?, ?, ?)";
		Object[] args = { vObject.getPageId(), vObject.getQueryId(), vObject.getReportId(), vObject.getReportTypeAT(),
				vObject.getReportType(), vObject.getTabId(), vObject.getVrdReportStatusNt(), 0, vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),
				vObject.getRecordIndicator() };

		int argumentLength = args.length;
		Connection con = null;
		PreparedStatement ps = null;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getReportContextXML()) ? vObject.getReportContextXML()
					: ""; // REPORT_CONTEXT
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	public String getColAttributeTypeVcqDQueries(String tabId, String colId, String catalogId) {
		String sql = "select COL_ATTRIBUTE_TYPE from VC_COLUMNS where TABLE_ID='" + tabId + "' and col_ID ='"
				+ colId + "' and CATALOG_ID='" + catalogId + "'";
		return getJdbcTemplate().queryForObject(sql, String.class);
	}

	@SuppressWarnings("unchecked")
	public List<VcReportDesignVb> findActiveVcqDQueries(String queryId) throws DataAccessException {
		setServiceDefaults();
		if (ValidationUtil.isValid(queryId)) {
//			String sql = "SELECT VCQD_QUERY_ID, VCQD_QUERY_XML, CATALOG_ID FROM VCQD_QUERIES WHERE VCQD_STATUS = 0 and VCQD_QUERY_ID =? ORDER BY VCQD_QUERY_ID";
			String sql = " SELECT T3.VCQD_QUERY_ID, T3.VISION_ID,  REPORT_DESCRIPTION, VCQD_QUERY_XML, T1.CATALOG_ID  "+
		    " FROM VCQD_QUERIES T1, VC_REPORT_DEFS T2, VCQD_QUERIES_ACCESS T3  "+
		    " WHERE T1.VCQD_QUERY_ID = ? AND T2.REPORT_ID = T1.VCQD_QUERY_ID AND T2.REPORT_ID = T3.VCQD_QUERY_ID "+
		    " AND VCQD_STATUS = 0 AND VCQD_STATUS = VRD_STATUS AND VCQDA_STATUS  = VRD_STATUS "+
		    " ORDER BY VISION_ID, VCQD_QUERY_ID";
//		    " AND T3.VISION_ID = '"+intCurrentUserId+"' ORDER BY VISION_ID, VCQD_QUERY_ID";
			Object[] lParams = new Object[1];
			lParams[0] = queryId;
			return getJdbcTemplate().query(sql, lParams, getVCQDMapper());
		} else {
			String sql = " SELECT T3.VCQD_QUERY_ID, T3.VISION_ID,  REPORT_DESCRIPTION, VCQD_QUERY_XML, T1.CATALOG_ID  "+
				    " FROM VCQD_QUERIES T1, VC_REPORT_DEFS T2, VCQD_QUERIES_ACCESS T3  "+
				    " WHERE T2.REPORT_ID = T1.VCQD_QUERY_ID AND T2.REPORT_ID = T3.VCQD_QUERY_ID "+
				    " AND T1.VCQD_STATUS = 0 AND T1.VCQD_STATUS = T2.VRD_STATUS AND T3.VCQDA_STATUS  = T2.VRD_STATUS "+
				    " AND T3.VISION_ID = '"+intCurrentUserId+"' ORDER BY VISION_ID, VCQD_QUERY_ID";
			return getJdbcTemplate().query(sql, getVCQDMapper());
		}
	}

	protected RowMapper getVCQDMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vObj = new VcReportDesignVb();
				vObj.setQueryId(rs.getString("VCQD_QUERY_ID"));
				vObj.setCatalogId(rs.getString("CATALOG_ID"));
				vObj.setQueryColumnXml(ValidationUtil.isValid(rs.getString("VCQD_QUERY_XML")) ? rs.getString("VCQD_QUERY_XML") : "");
				vObj.setQueryDescription(ValidationUtil.isValid(rs.getString("REPORT_DESCRIPTION")) ? rs.getString("REPORT_DESCRIPTION") : "");
				return vObj;
			}
		};
		return mapper;
	}

	

	public String getValue(String source, String key) {
		try {
			Matcher regexMatcher = Pattern.compile("\\{" + key + ":#(.*?)\\$@!(.*?)\\#}").matcher(source);
			return regexMatcher.find() ? regexMatcher.group(2) : null;
		} catch (Exception e) {
			return null;
		}
	}

	public Connection getDbConnection(String jdbcUrl, String username, String password, String type, String version)
			throws ClassNotFoundException, SQLException, Exception {
		Connection connection = null;
		if ("ORACLE".equalsIgnoreCase(type))
			Class.forName("oracle.jdbc.driver.OracleDriver");
		else if ("MSSQL".equalsIgnoreCase(type))
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
		else if ("MYSQL".equalsIgnoreCase(type))
			Class.forName("com.mysql.jdbc.Driver");
		else if ("POSTGRESQL".equalsIgnoreCase(type))
			Class.forName("org.postgresql.Driver");
		else if ("SYBASE".equalsIgnoreCase(type))
			Class.forName("com.sybase.jdbc4.jdbc.SybDataSource");
		else if ("INFORMIX".equalsIgnoreCase(type))
			Class.forName("com.informix.jdbc.IfxDriver");

		connection = DriverManager.getConnection(jdbcUrl, username, password);
		return connection;
	}

	public List<VcReportDesignVb> getQueryPopupResultsFromVcReportDesign(VcReportDesignVb dObj) {
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(
				"SELECT TAPPR.CATALOG_ID, TAPPR.VRD_STATUS, TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR,"
						+ " TAPPR.MAKER,  TAPPR.VERIFIER,  TAPPR.INTERNAL_STATUS,  "
						+ " TO_CHAR(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "
						+ " TAPPR.QUERY_XML, TAPPR.CONDITIONAL_XML, TAPPR.REPORT_ID, TAPPR.REPORT_DESCRIPTION, TAPPR.REPORT_TITLE, "
						+ " (Select Min(Tree) from vw_rs_hierarchy where Report_ID = TAPPR.Report_ID) PRE_PUBLISHMENT_DETAIL"
						+ " FROM VRD_DESIGN TAPPR ");

		StringBuffer strBufPending = new StringBuffer(
				"SELECT TWIP.CATALOG_ID, TWIP.VRD_STATUS, TWIP.RECORD_INDICATOR_NT, TWIP.RECORD_INDICATOR,"
						+ " TWIP.MAKER,  TWIP.VERIFIER,  TWIP.INTERNAL_STATUS,  "
						+ " TO_CHAR(TWIP.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TWIP.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, "
						+ " TWIP.QUERY_XML, TWIP.CONDITIONAL_XML, TWIP.REPORT_ID, TWIP.REPORT_DESCRIPTION, TWIP.REPORT_TITLE, "
						+ " (Select Min(Tree) from vw_rs_hierarchy where Report_ID = TWIP.Report_ID) PRE_PUBLISHMENT_DETAIL"
						+ " FROM VRD_DESIGN_WIP TWIP ");
		try {

			if (ValidationUtil.isValid(dObj.getReportId())) {
				params.addElement("%" + dObj.getReportId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TWIP.REPORT_ID) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getReportDescription())) {
				params.addElement("%" + dObj.getReportDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TWIP.REPORT_DESCRIPTION) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportTitle())) {
				params.addElement("%" + dObj.getReportTitle().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_TITLE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TWIP.REPORT_TITLE) LIKE ?", strBufPending);
			}
			// check if the column [RECORD_INDICATOR] should be included in the
			// query
			if (dObj.getRecordIndicator() != -1) {
				if (dObj.getRecordIndicator() > 3) {
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TWIP.RECORD_INDICATOR > ?", strBufPending);
				} else {
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TWIP.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy = " Order By REPORT_ID ";
			return getQueryPopupResultsForVRD(dObj, strBufPending, strBufApprove, "", orderBy, params,
					getMapperForVRD());

		} catch (Exception ex) {

			ex.printStackTrace();
			logger.error(((strBufApprove == null) ? "strBufApprove is Null" : strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending == null) ? "strBufPending is Null" : strBufPending.toString()));

			if (params != null)
				for (int i = 0; i < params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}

	protected List<VcReportDesignVb> getQueryPopupResultsForVRD(VcReportDesignVb dObj, StringBuffer pendingQuery,
			StringBuffer approveQuery, String whereNotExistsQuery, String orderBy, Vector<Object> params,
			RowMapper rowMapper) {
		Object objParams[] = null;
		int Ctr = 0;
		int Ctr2 = 0;
		List<VcReportDesignVb> result;

		objParams = new Object[params.size() * 2];

		for (Ctr = 0; Ctr < params.size(); Ctr++)
			objParams[Ctr] = (Object) params.elementAt(Ctr);
		for (Ctr2 = 0; Ctr2 < params.size(); Ctr2++, Ctr++)
			objParams[Ctr] = (Object) params.elementAt(Ctr2);

		pendingQuery.append(orderBy);

		Paginationhelper<VcReportDesignVb> paginationhelper = new Paginationhelper<VcReportDesignVb>();

		if (whereNotExistsQuery != null && !whereNotExistsQuery.isEmpty() && approveQuery != null)
			CommonUtils.addToQuery(whereNotExistsQuery, approveQuery);
		String query = "";
		if (approveQuery == null || pendingQuery == null) {
			if (approveQuery == null) {
				query = pendingQuery.toString();
			} else {
				query = approveQuery.toString();
			}
		} else {
			query = approveQuery.toString() + " Union  ALL " + pendingQuery.toString();
		}
		if (dObj.getTotalRows() <= 0) {
			result = paginationhelper.fetchPage(getJdbcTemplate(), query, objParams, dObj.getCurrentPage(),
					dObj.getMaxRecords(), rowMapper == null ? getMapper() : rowMapper);
			dObj.setTotalRows(paginationhelper.getTotalRows());
		} else {
			result = paginationhelper.fetchPage(getJdbcTemplate(), query, objParams, dObj.getCurrentPage(),
					dObj.getMaxRecords(), dObj.getTotalRows(), rowMapper == null ? getMapper() : rowMapper);
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Object> findAllVcQueries(List<String> queryIdsList) throws DataAccessException {
		ArrayList<Object> Result = new ArrayList<>();
		if (queryIdsList != null && queryIdsList.size() > 0) {
			for (String queryId : queryIdsList) {
				if (ValidationUtil.isValid(queryId)) {
					String sql = "SELECT * FROM VC_QUERIES WHERE VCQ_STATUS = 0 and QUERY_ID = '" + queryId
							+ "' ORDER BY QUERY_ID";
					Result.add(getJdbcTemplate().queryForObject(sql, getMapper()));
				}
			}
			return Result;
		} else {
			String sql = "SELECT * FROM VC_QUERIES WHERE VCQ_STATUS = 0 ORDER BY QUERY_ID";
			Result.add(getJdbcTemplate().queryForObject(sql, getMapper()));
			return Result;
		}
	}

	/* Fetch Record from VRD Report Design */
	public List<VcReportDesignVb> getQueryResultsFromVrdReportPrompt(VcReportDesignVb dObj, int intStatus,
			boolean appendStatus) {
		List<VcReportDesignVb> collTemp = null;
		final int intKeyFieldsCount = 2;

		String strQueryAppr = new String(
				"SELECT TAPPR.REPORT_ID, TAPPR.PROMPT_PAGE_ID, TAPPR.PROMPT_PAGE_TITLE, TAPPR.PROMPT_XML_CONTENT, TAPPR.PROMPT_PAGE_SORT,"
						+ " TAPPR.VRD_PROMPT_STATUS, TAPPR.RECORD_INDICATOR_NT, TAPPR.RECORD_INDICATOR,"
						+ " TAPPR.MAKER,  TAPPR.VERIFIER,  TAPPR.INTERNAL_STATUS,  "
						+ " TO_CHAR(TAPPR.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TAPPR.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION "
						+ " FROM VRD_PROMPT_DESIGN TAPPR " + " Where TAPPR.REPORT_ID = ? and TAPPR.PROMPT_PAGE_ID =?");

		String strQueryApprStatus = " AND TAppr.VRD_PROMPT_STATUS = " + dObj.getVrdPromptStatus();

		String strQueryPend = new String(
				"SELECT TPEND.REPORT_ID, TPEND.PROMPT_PAGE_ID, TPEND.PROMPT_PAGE_TITLE, TPEND.PROMPT_XML_CONTENT, TPEND.PROMPT_PAGE_SORT,"
						+ " TPEND.VRD_PROMPT_STATUS, TPEND.RECORD_INDICATOR_NT, TPEND.RECORD_INDICATOR,"
						+ " TPEND.MAKER,  TPEND.VERIFIER,  TPEND.INTERNAL_STATUS,  "
						+ " TO_CHAR(TPEND.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED,  "
						+ " TO_CHAR(TPEND.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION "
						+ " FROM VRD_PROMPT_DESIGN_WIP TPEND "
						+ " Where TPEND.REPORT_ID = ? and TPEND.PROMPT_PAGE_ID =?");

		String strQueryPendStatus = " AND TWIP.VRD_PROMPT_STATUS = " + dObj.getVrdPromptStatus();

		if (appendStatus) {
			strQueryAppr += strQueryApprStatus;
			strQueryPend += strQueryPendStatus;
		}
		try {
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getReportId();
			objParams[1] = dObj.getPromptPageId();

			if (intStatus == 0) {
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(), objParams, getMapperForVRDPromptDesign());
			} else {
				collTemp = getJdbcTemplate().query(strQueryPend.toString(), objParams, getMapperForVRDPromptDesign());
			}
			return collTemp;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Error VRD Report Design : getQueryResults Exception :   ");
			if (intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
			return null;
		}
	}

	protected RowMapper getMapperForVRDPromptDesign() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vcReportDesignVb = new VcReportDesignVb();
				vcReportDesignVb.setReportId(rs.getString("REPORT_ID"));
				vcReportDesignVb.setPromptPageId(rs.getInt("PROMPT_PAGE_ID"));
				vcReportDesignVb.setPromptPageTitle(rs.getString("PROMPT_PAGE_TITLE"));
				vcReportDesignVb.setReportContextXML(rs.getString("PROMPT_XML_CONTENT"));
				vcReportDesignVb.setPromptPageSort(rs.getString("PROMPT_PAGE_SORT"));
				vcReportDesignVb.setVrdPromptStatus(rs.getInt("VRD_PROMPT_STATUS"));
				vcReportDesignVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vcReportDesignVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				vcReportDesignVb.setMaker(rs.getLong("MAKER"));
				vcReportDesignVb.setVerifier(rs.getLong("VERIFIER"));
				vcReportDesignVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vcReportDesignVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vcReportDesignVb.setDateCreation(rs.getString("DATE_CREATION"));
				return vcReportDesignVb;
			}
		};
		return mapper;
	}

	/* Insert Record into VRD Report Prompts */
	@Transactional(rollbackForClassName = { "com.vision.exception.RuntimeCustomException" })
	public ExceptionCode saveVRDReportPrompts(VcReportDesignVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		List<VcReportDesignVb> collTemp = null;
		strApproveOperation = Constants.ADD;
		strErrorDesc = "";
		strCurrentOperation = Constants.ADD;
		setServiceDefaults();
		serviceName = CommonUtils.getResourceManger().getString("alertVcReportPrompts");
		serviceDesc = CommonUtils.getResourceManger().getString("alertVcReportPrompts");
		try {
			String tableName = "VRD_PROMPT_DESIGN";

			/* Check if record already published */
			if (vObject.getVrdStatus() == 0) {
				tableName = "VRD_PROMPT_DESIGN";
				collTemp = getQueryResultsFromVrdReportPrompt(vObject, 0, false);
			} else {
				collTemp = getQueryResultsFromVrdReportPrompt(vObject, 1, false);
				tableName = "VRD_PROMPT_DESIGN_WIP";
			}
			if (collTemp == null) {
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObject.setVrdPromptStatus(0);
			vObject.setRecordIndicator(0);

			if (collTemp.size() > 0) {
				strApproveOperation = Constants.MODIFY;
				strCurrentOperation = Constants.MODIFY;
				vObject.setMaker(getIntCurrentUserId());
				vObject.setVerifier(getIntCurrentUserId());
				retVal = doUpdateApprforVRDReportPrompts(vObject, tableName);
			} else {
				retVal = doInsertionApprforVRDReportPrompts(vObject, tableName);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION) {
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			} else {
				exceptionCode = getResultObject(retVal);
			}
			return exceptionCode;
		} catch (RuntimeCustomException rcException) {
			throw rcException;
		} catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		} catch (Exception ex) {
			logger.error("Error in Add.", ex);
			logger.error(((vObject == null) ? "vObject is Null" : vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}

	protected int doInsertionApprforVRDReportPrompts(VcReportDesignVb vObject, String tableName) {
		String query = "Insert into " + tableName + " (REPORT_ID, PROMPT_PAGE_ID, PROMPT_PAGE_TITLE, PROMPT_PAGE_SORT, "
				+ "VRD_PROMPT_STATUS_NT, VRD_PROMPT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ "DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR, PROMPT_XML_CONTENT) Values "
				+ " (?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate,SysDate,?,?,?)";

		Object[] args = { vObject.getReportId(), vObject.getPromptPageId(), vObject.getReportId(), "1",
				vObject.getVrdPromptStatusNt(), vObject.getVrdPromptStatus(), intCurrentUserId, intCurrentUserId,
				vObject.getInternalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator() };

		int argumentLength = args.length;
		Connection con = null;
		PreparedStatement ps = null;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = ValidationUtil.isValid(vObject.getReportContextXML()) ? vObject.getReportContextXML()
					: ""; // REPORT_CONTEXT
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	protected int doUpdateApprforVRDReportPrompts(VcReportDesignVb vObject, String tableName) {
		String query = "UPDATE " + tableName + " SET PROMPT_XML_CONTENT = ?, "
				+ "VRD_PROMPT_STATUS = ?, RECORD_INDICATOR = ?, MAKER = ?, "
				+ "VERIFIER = ?, DATE_LAST_MODIFIED = sysdate " + "WHERE REPORT_ID = ?";
		Object[] args = { vObject.getVrdPromptStatus(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getReportId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			String clobData = ValidationUtil.isValid(vObject.getReportContextXML()) ? vObject.getReportContextXML()
					: ""; // REPORT_CONTEXT
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			return ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return Constants.ERRONEOUS_OPERATION;
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	public String getNtDescription(List<NumSubTabVb> numSubTabs, int vrdStatus) {
		// TODO Auto-generated method stub
		for (NumSubTabVb numSubTabVb : numSubTabs) {
			if (numSubTabVb.getNumSubTab() == vrdStatus)
				return numSubTabVb.getDescription();
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	public List<VcReportDesignVb> findChartTypes() throws DataAccessException {
		String sql = "select a.VRD_OBJECT_ID,B.OBJ_TAG_ID, B.OBJ_TAG_DESC from VRD_RS_OBJECTS a,VRD_OBJECT_PROPERTIES b "
				+ " where a.VRD_OBJECT_ID =b.VRD_OBJECT_ID and a.VRD_OBJECT_CATEGORY='CHART' and a.VRD_OBJECT_STATUS=0 and b.obj_tag_status=0 order by a.VRD_OBJECT_ID";
		return getJdbcTemplate().query(sql, getChartMapper());
	}

	protected RowMapper getChartMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VcReportDesignVb vObj = new VcReportDesignVb();
				vObj.setVrdObjectID(rs.getString("VRD_OBJECT_ID"));
				vObj.setVrdObjectName(rs.getString("OBJ_TAG_DESC"));
				vObj.setObjTagID(rs.getString("OBJ_TAG_ID"));
				return vObj;
			}
		};
		return mapper;
	}

	public String getChartBasedHtmlTagProperty(String objTagID) {
		try {
			String sql = "select HTML_TAG_PROPERTY from VRD_OBJECT_PROPERTIES where OBJ_TAG_ID='" + objTagID + "'";
			return getJdbcTemplate().queryForObject(sql, String.class);
		} catch (Exception e) {
			return null;
		}
	}

	

	public List<VrdObjectPropVb> findActiveColorPaletteFromObjProperties() throws DataAccessException {
		String sql = "SELECT * FROM VRD_OBJECT_PROPERTIES WHERE VRD_OBJECT_ID='Palette' AND OBJ_TAG_STATUS=0 ORDER BY OBJ_TAG_ID";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VrdObjectPropVb vObj = new VrdObjectPropVb();
				vObj.setVrdObjectId(rs.getString("VRD_OBJECT_ID"));
				vObj.setObjTagId(rs.getString("OBJ_TAG_ID"));
				if (ValidationUtil.isValid(rs.getString("HTML_TAG_PROPERTY"))) {
					vObj.setHtmlTagProperty(
							CommonUtils.getValueForXmlTag(rs.getString("HTML_TAG_PROPERTY"), "COLOR_CODE"));
					vObj.setRadiantColor(
							CommonUtils.getValueForXmlTag(rs.getString("HTML_TAG_PROPERTY"), "IS_RADIANT"));
				}
				vObj.setObjTagStatus(rs.getInt("OBJ_TAG_STATUS"));
				vObj.setObjTagDesc(rs.getString("OBJ_TAG_DESC"));
				vObj.setObjTagIconLink(rs.getString("OBJ_TAG_ICON_LINK"));
				return vObj;
			}
		};
		return getJdbcTemplate().query(sql, mapper);
	}

	public ExceptionCode addColorPaletteFromObjProperties(VrdObjectPropVb vObject) {
		setServiceDefaults();
		String query = "Insert into VRD_OBJECT_PROPERTIES "
				+ "(VRD_OBJECT_ID, OBJ_TAG_ID, OBJ_TAG_STATUS_NT, OBJ_TAG_STATUS, RECORD_INDICATOR_NT, "
				+ "RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "
				+ "DATE_CREATION, OBJ_TAG_DESC, OBJ_TAG_ICON_LINK, HTML_TAG_PROPERTY)" + " Values "
				+ "(?, ?, 1, 0, 7, 1, ?, ?, 0, sysdate, sysdate, ?, ?, ?)";
		Object[] args = { vObject.getVrdObjectId(), vObject.getObjTagId(), intCurrentUserId, intCurrentUserId,
				vObject.getObjTagDesc(), vObject.getObjTagIconLink() };
		int argumentLength = args.length;
		Connection con = null;
		PreparedStatement ps = null;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);
			for (int i = 1; i <= argumentLength; i++) {
				ps.setObject(i, args[i - 1]);
			}
			String clobData = (ValidationUtil.isValid(vObject.getRadiantColor())
					&& ("true".equalsIgnoreCase(vObject.getRadiantColor())
							|| "false".equalsIgnoreCase(vObject.getRadiantColor())))
									? "<COLOR_PROP><IS_RADIANT>" + vObject.getRadiantColor() + "</IS_RADIANT>"
									: "<COLOR_PROP><IS_RADIANT>false</IS_RADIANT>";
			clobData += ValidationUtil.isValid(vObject.getHtmlTagProperty())
					? "<COLOR_CODE>" + vObject.getHtmlTagProperty() + "</COLOR_CODE></COLOR_PROP>"
					: "<COLOR_CODE></COLOR_CODE></COLOR_PROP>"; // HTML_TAG_PROPERTY
			ps.setCharacterStream(++argumentLength, new StringReader(clobData), clobData.length());
			ps.executeUpdate();
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	public ExceptionCode updateColorPaletteFromObjProperties(VrdObjectPropVb vObject) {
		setServiceDefaults();
		String query = "UPDATE VRD_OBJECT_PROPERTIES SET HTML_TAG_PROPERTY = ?, OBJ_TAG_DESC = ?, "
				+ "MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = sysdate "
				+ "WHERE VRD_OBJECT_ID = ? AND OBJ_TAG_ID = ?";
		Object[] args = { vObject.getObjTagDesc(), intCurrentUserId, intCurrentUserId, vObject.getVrdObjectId(),
				vObject.getObjTagId() };
		Connection con = null;
		PreparedStatement ps = null;
		int psIndex = 0;
		try {
			con = getConnection();
			ps = con.prepareStatement(query);

			String clobData = (ValidationUtil.isValid(vObject.getRadiantColor())
					&& ("true".equalsIgnoreCase(vObject.getRadiantColor())
							|| "false".equalsIgnoreCase(vObject.getRadiantColor())))
									? "<COLOR_PROP><IS_RADIANT>" + vObject.getRadiantColor() + "</IS_RADIANT>"
									: "<COLOR_PROP><IS_RADIANT>false</IS_RADIANT>";
			clobData += ValidationUtil.isValid(vObject.getHtmlTagProperty())
					? "<COLOR_CODE>" + vObject.getHtmlTagProperty() + "</COLOR_CODE></COLOR_PROP>"
					: "<COLOR_CODE></COLOR_CODE></COLOR_PROP>"; // HTML_TAG_PROPERTY
			ps.setCharacterStream(++psIndex, new StringReader(clobData), clobData.length());

			for (int i = 1; i <= args.length; i++) {
				ps.setObject(++psIndex, args[i - 1]);
			}
			ps.executeUpdate();
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = e.getMessage();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		} finally {
			JdbcUtils.closeStatement(ps);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
	}

	public String getsubReportIdForReportId(String reportId) {
		String maxSubReportIdMainTbl = getMaxSubReportId(reportId, true);
		String maxSubReportIdWIPTbl = getMaxSubReportId(reportId, false);
		String maxSubReportId = "";
		if (!ValidationUtil.isValid(maxSubReportIdMainTbl) && !ValidationUtil.isValid(maxSubReportIdWIPTbl)) {
			return "001";
		} else if (ValidationUtil.isValid(maxSubReportIdMainTbl) && !ValidationUtil.isValid(maxSubReportIdWIPTbl)) {
			maxSubReportId = maxSubReportIdMainTbl;
		} else if (ValidationUtil.isValid(maxSubReportIdWIPTbl)) {
			maxSubReportId = maxSubReportIdWIPTbl;
		}
		if (ValidationUtil.isValid(maxSubReportId)) {
			String returnStr = String.valueOf(Integer.parseInt(maxSubReportId) + 1);
			if (returnStr.length() == 1) {
				returnStr = "00" + returnStr;
			} else if (returnStr.length() == 2) {
				returnStr = "0" + returnStr;
			}
			/*
			 * returnStr = (returnStr.length()==1)?("00"+returnStr)?returnStr;
			 * returnStr = (returnStr.length()==2)?("0"+returnStr):returnStr;
			 */
			if (Integer.parseInt(returnStr) > 999) {
				LinkedList<Integer> existingList = getListOfAllSubReportId(reportId);
				String leastMissingValue = findLeastMissingId(existingList);
				if (ValidationUtil.isValid(leastMissingValue))
					return leastMissingValue;
				return null;
			}
			return returnStr;
		} else {
			return "001";
		}
	}

	protected String getMaxSubReportId(String reportId, boolean isMainTable) {
		String tableName = "VRD_REPORT_DESIGN_WIP";
		if (isMainTable)
			tableName = "VRD_REPORT_DESIGN";
		String sql = "SELECT MAX(SUB_REPORT_ID) FROM " + tableName + " WHERE REPORT_ID='" + reportId + "'";
		try {
			return getJdbcTemplate().queryForObject(sql, String.class);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	protected synchronized LinkedList<Integer> getListOfAllSubReportId(String reportId) {
		final LinkedList<Integer> returnList = new LinkedList<Integer>();
		String sql = "SELECT SUB_REPORT_ID from VRD_REPORT_DESIGN_WIP WHERE REPORT_ID='" + reportId + "'";
		try {
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					returnList.add(Integer.parseInt(rs.getString("SUB_REPORT_ID")));
					return null;
				}
			};
			getJdbcTemplate().queryForObject(sql, String.class);
			return returnList;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	protected String findLeastMissingId(LinkedList<Integer> existingList) {
		int index = 1;
		for (Integer currentInt : existingList) {
			if (currentInt != index) {
				return String.valueOf(index);
			}
		}
		return null;
	}

	public ExceptionCode formHashList(VcReportDesignVb vObj) {
		ExceptionCode exceptionCode = new ExceptionCode();
		/* Use HashSet to avoid duplicates */
		HashSet<String> hashLst = new HashSet<String>();
		Pattern pattern = Pattern.compile("#(.*?)#");
		Matcher matcher = null;
		String curretSql = "";
		try {
			if (ValidationUtil.isValid(vObj.getSqlQuery())) {
				curretSql = vObj.getSqlQuery().trim();
				matcher = pattern.matcher(curretSql);
				while (matcher.find()) {
					if (CommonUtils.checkValidHash(matcher.group(1)) && ValidationUtil.isValid(matcher.group(1)))
						hashLst.add(matcher.group(1).toUpperCase().replaceAll("\\s", "\\_"));
				}
			}
			if (ValidationUtil.isValid(vObj.getStgQuery1())) {
				curretSql = vObj.getStgQuery1().trim();
				matcher = pattern.matcher(curretSql);
				while (matcher.find()) {
					if (CommonUtils.checkValidHash(matcher.group(1)) && ValidationUtil.isValid(matcher.group(1)))
						hashLst.add(matcher.group(1).toUpperCase().replaceAll("\\s", "\\_"));
				}
			}
			if (ValidationUtil.isValid(vObj.getStgQuery2())) {
				curretSql = vObj.getStgQuery2().trim();
				matcher = pattern.matcher(curretSql);
				while (matcher.find()) {
					if (CommonUtils.checkValidHash(matcher.group(1)) && ValidationUtil.isValid(matcher.group(1)))
						hashLst.add(matcher.group(1).toUpperCase().replaceAll("\\s", "\\_"));
				}
			}
			if (ValidationUtil.isValid(vObj.getStgQuery3())) {
				curretSql = vObj.getStgQuery3().trim();
				matcher = pattern.matcher(curretSql);
				while (matcher.find()) {
					if (CommonUtils.checkValidHash(matcher.group(1)) && ValidationUtil.isValid(matcher.group(1)))
						hashLst.add(matcher.group(1).toUpperCase().replaceAll("\\s", "\\_"));
				}
			}
			if (ValidationUtil.isValid(vObj.getPostQuery())) {
				curretSql = vObj.getPostQuery().trim();
				matcher = pattern.matcher(curretSql);
				while (matcher.find()) {
					if (CommonUtils.checkValidHash(matcher.group(1)) && ValidationUtil.isValid(matcher.group(1)))
						hashLst.add(matcher.group(1).toUpperCase().replaceAll("\\s", "\\_"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg("Error forming hash list");
			exceptionCode.setOtherInfo(null);
			exceptionCode.setResponse(0);
			return exceptionCode;
		}
		exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
		String[] returnArr = hashLst.toArray(new String[hashLst.size()]);
		String[] returnValArr = new String[(returnArr != null) ? returnArr.length : 0];

		if (ValidationUtil.isValid(vObj.getHashVariableScript())) {
			String hashVarValue = vObj.getHashVariableScript();
			hashVarValue = hashVarValue.replaceAll("@HASH@", "#");
			int index = 0;
			for (String varName : returnArr) {
				String value = CommonUtils.getValue(hashVarValue, varName);
				returnValArr[index] = ValidationUtil.isValid(value) ? value : "";
				index++;
			}
		}
		exceptionCode.setOtherInfo(returnArr);
		exceptionCode.setResponse((returnArr != null) ? returnArr.length : 0);
		exceptionCode.setRequest(returnValArr);
		return exceptionCode;
	}
	public ExceptionCode getListOfManualQueryIdsWithThisVCQD(VcReportDesignVb vObj){
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			HashSet<String> manualQueryIdsSet = new HashSet<String>();
			HashSet<Integer> tableIdsSet = new HashSet<Integer>();
			Matcher matchObj = Pattern.compile("\\<TableId\\>(.*?)\\<\\/TableId\\>", Pattern.DOTALL).matcher(vObj.getQueryColumnXml());
			while(matchObj.find()){
				tableIdsSet.add(Integer.parseInt(matchObj.group(1)));
			}
			for(Integer tabId:tableIdsSet){
				VcReportDesignVb tableDetailVb = getTreeDetailWithTableId(vObj.getCatalogId(), tabId);
				if("M".equalsIgnoreCase(tableDetailVb.getQueryType()) && ValidationUtil.isValid(tableDetailVb.getQueryId())){
					manualQueryIdsSet.add(tableDetailVb.getQueryId());
				}
			}
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setResponse(manualQueryIdsSet);
		}catch(Exception e){
			e.printStackTrace();
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode.setErrorMsg(e.getMessage());
		}
		return exceptionCode;
	}
	public VcReportDesignVb getTreeDetailWithTableId(String catalogId, Integer tableId){
		String sql = "SELECT * FROM VC_TREE where CATALOG_ID='"+catalogId+"' AND TABLE_ID='"+tableId+"'";
		try{
			ResultSetExtractor<VcReportDesignVb> rse = new ResultSetExtractor<VcReportDesignVb>() {
				public VcReportDesignVb extractData(ResultSet rs)  throws SQLException, DataAccessException {
					VcReportDesignVb vcReportDesignVb = new VcReportDesignVb();
					if(rs.next()){
						vcReportDesignVb.setCatalogId(rs.getString("CATALOG_ID"));
						vcReportDesignVb.setTabId(rs.getInt("TABLE_ID"));
						vcReportDesignVb.setQueryId(rs.getString("QUERY_ID"));
						vcReportDesignVb.setQueryType(rs.getString("TABLE_SOURCE_TYPE"));
					}
					return vcReportDesignVb;
				}
			};
			return getJdbcTemplate().query(sql, rse);
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	protected int doInsertionApprReportCatgegory(ReportsWriterVb vObject,String category,String CategoryDesc,String parentCategory){
		String query = "Insert Into RS_CATEGORIES( " + 
				" RS_CATEGORY, RS_CATEGORY_DESC, RS_PARENT_CATEGORY,RS_CAT_STATUS_NT, RS_CAT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
				" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR) " +
				" Values (?, ?, ?, ?, ?, ?, ?, ?, SysDate,SysDate, ?, ?)";

		Object args[] = {category, CategoryDesc ,parentCategory,1, vObject.getRwStatus(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(), vObject.getRecordIndicator()};
			 
		return getJdbcTemplate().update(query,args);
	}
	protected int doDeleteRSLinker(ReportsWriterVb vObject){
		try{
			String query = "Delete From RS_REPORT_CAT_LINKER Where REPORT_ID = ? " ;
			Object args[] = {vObject.getReportId()};
			return getJdbcTemplate().update(query,args);
		}catch(Exception e){
			return 0;
		}
	}
	public List<ReportsWriterVb> getQueryResultsReportCatLinker(ReportsWriterVb dObj, int intStatus){
		setServiceDefaults();
		List<ReportsWriterVb> collTemp = null;
		StringBuffer strQueryAppr = new StringBuffer("");
		if(ValidationUtil.isValid(dObj.getReportCatLink())){
			 strQueryAppr = new StringBuffer("SELECT TAPPR.REPORT_ID,TAPPR.RS_CATEGORY FROM RS_REPORT_CAT_LINKER TAPPR WHERE TAPPR.REPORT_ID ='"+dObj.getReportId()+"' AND TAPPR.RS_CATEGORY = '"+dObj.getReportCatLink()+"' ");
		}else{
			 strQueryAppr = new StringBuffer("SELECT TAPPR.REPORT_ID,TAPPR.RS_CATEGORY FROM RS_REPORT_CAT_LINKER TAPPR WHERE TAPPR.REPORT_ID = '"+dObj.getReportId()+"'");
		}
		try{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getReportLinkMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: dObj.getReportCatLink Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public RowMapper getReportLinkMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
				reportsWriterVb.setReportId(rs.getString("REPORT_ID"));
				reportsWriterVb.setReportCatLink(rs.getString("RS_CATEGORY"));
				return reportsWriterVb;
			}
		};
		return mapper;
	}
	protected int doInsertionApprReportLinker(ReportsWriterVb vObject){
		String query = "Insert Into RS_REPORT_CAT_LINKER( " + 
				" REPORT_ID, RS_CATEGORY, RS_LINK_STATUS_NT, RS_LINK_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
				" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR) " +
				" Values (?, ?, ?, ?, ?, ?, ?, SysDate,SysDate, ?, ?)";

		Object args[] = {vObject.getReportId(), vObject.getReportCatLink(),1, vObject.getRwStatus(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(), vObject.getRecordIndicator()};
			 
		return getJdbcTemplate().update(query,args);
	}
	
	public int getTabId(String reportId, String subReportId,String tableType){
		int i=0;
		try{
			String sql = "select tabid from vrd_report_design where report_id='"+reportId+"' and sub_report_Id='"+subReportId+"'";
			if("P".equalsIgnoreCase(tableType)){
				sql = "select tabid from vrd_report_design_WIP where report_id='"+reportId+"' and sub_report_Id='"+subReportId+"'";
			}
			i = getJdbcTemplate().queryForInt(sql);
		}catch(Exception e){
		  i=0;
		}
		return i;
	}
	
	public int getSubReportStatus(String reportId, String subReportId, String tableType){
		int i=0;
		try{
			String sql = "select VRD_REPORT_STATUS from vrd_report_design where report_id='"+reportId+"' and sub_report_Id='"+subReportId+"'";
			if("P".equalsIgnoreCase(tableType)){
				sql = "select VRD_REPORT_STATUS from vrd_report_design_WIP where report_id='"+reportId+"' and sub_report_Id='"+subReportId+"'";
			}
			i = getJdbcTemplate().queryForInt(sql);
		}catch(Exception e){
		  i=0;
		}
		return i;
	}
	
	public List<VcReportDesignVb> getQueryPopupResults(VcReportDesignVb dObj){
		dObj.setVerificationRequired(false);
		dObj.setRecordIndicator(0);
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(" SELECT * FROM VC_QUERIES TAppr ");
		try{	
			if (ValidationUtil.isValid(dObj.getQueryId())){
				strBufApprove = new StringBuffer(" SELECT * FROM VC_QUERIES TAppr where UPPER(TAppr.QUERY_ID) LIKE '%"+dObj.getQueryId().toUpperCase()+"%' OR  UPPER(TAppr.QUERY_DESCRIPTION) LIKE '%"+dObj.getQueryId().toUpperCase()+"%'");
			}
			String orderBy=" Order By QUERY_ID ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params,getMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<VcReportDesignVb> getQueryDesignPopupResults(VcReportDesignVb dObj){
		dObj.setVerificationRequired(false);
		dObj.setRecordIndicator(0);
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT T1.VCQD_QUERY_ID, T3.VISION_ID,  REPORT_DESCRIPTION, VCQD_QUERY_XML, T1.CATALOG_ID  "+
			    " FROM VCQD_QUERIES T1, VC_REPORT_DEFS T2, VCQD_QUERIES_ACCESS T3  "+
			    " WHERE T2.REPORT_ID = T1.VCQD_QUERY_ID AND T2.REPORT_ID = T3.VCQD_QUERY_ID "+
			    " AND T1.VCQD_STATUS = 0 AND T1.VCQD_STATUS = T2.VRD_STATUS AND T3.VCQDA_STATUS  = T2.VRD_STATUS "+
			    " AND T3.VISION_ID = '"+intCurrentUserId+"' ");
		try{
			
			if (ValidationUtil.isValid(dObj.getQueryId())){
				strBufApprove = new StringBuffer("SELECT T1.VCQD_QUERY_ID, T3.VISION_ID,  REPORT_DESCRIPTION, VCQD_QUERY_XML, T1.CATALOG_ID  "+
					    " FROM VCQD_QUERIES T1, VC_REPORT_DEFS T2, VCQD_QUERIES_ACCESS T3  "+
					    " WHERE T2.REPORT_ID = T1.VCQD_QUERY_ID AND T2.REPORT_ID = T3.VCQD_QUERY_ID "+
					    " AND T1.VCQD_STATUS = 0 AND T1.VCQD_STATUS = T2.VRD_STATUS AND T3.VCQDA_STATUS  = T2.VRD_STATUS "+
					    " AND T3.VISION_ID = '"+intCurrentUserId+"' AND UPPER(T1.VCQD_QUERY_ID) LIKE '%"+dObj.getQueryId().toUpperCase()+"%' OR  UPPER(REPORT_DESCRIPTION) LIKE '%"+dObj.getQueryId().toUpperCase()+"%' ");
			}
			String orderBy=" ORDER BY VISION_ID, VCQD_QUERY_ID ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params,getVCQDMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
}
