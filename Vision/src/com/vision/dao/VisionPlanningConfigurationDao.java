package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;




import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AllocationOucsVb;
import com.vision.vb.BudgetForecastVb;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.PlanningLinesVb;
import com.vision.vb.PlanningOucVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.VisionPlanningConfigurationVb;

public class VisionPlanningConfigurationDao extends AbstractDao<VisionPlanningConfigurationVb> {
	private PlanningLinesDao planningLinesDao;
	private PlanningOucDao planningOucDao;
	private PlanningTabsDao planningTabsDao;	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionPlanningConfigurationVb visionPlanningVb = new VisionPlanningConfigurationVb();
				visionPlanningVb.setYear(rs.getString("YEAR"));
				visionPlanningVb.setDataSource(rs.getString("DATA_SOURCE"));				
				return visionPlanningVb;
			}
		};
		return mapper; 
	}
	public RowMapper getQueryErrorMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionPlanningConfigurationVb visionPlanningConfigurationVb = new VisionPlanningConfigurationVb();
				visionPlanningConfigurationVb.setSessionId(rs.getString("SESSION_ID"));
				visionPlanningConfigurationVb.setYear(rs.getString("YEAR"));
				visionPlanningConfigurationVb.setDataSource(rs.getString("DATA_SOURCE"));
				visionPlanningConfigurationVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));				
				return visionPlanningConfigurationVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionPlanningConfigurationVb visionPlanningVb = new VisionPlanningConfigurationVb();
				visionPlanningVb.setYear(rs.getString("YEAR"));
				visionPlanningVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				visionPlanningVb.setDataSource(rs.getString("DATA_SOURCE"));
				visionPlanningVb.setStartMonth(rs.getString("START_MONTH"));
				visionPlanningVb.setStartYear(rs.getString("START_YEAR"));
				visionPlanningVb.setEndMonth(rs.getString("END_MONTH"));
				visionPlanningVb.setEndYear(rs.getString("END_YEAR"));
				visionPlanningVb.setVpStatusNt(rs.getInt("VP_STATUS_NT"));
				visionPlanningVb.setVpStatus(rs.getInt("VP_STATUS"));
				visionPlanningVb.setDbStatus(rs.getInt("VP_STATUS"));
				visionPlanningVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				visionPlanningVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				visionPlanningVb.setMaker(rs.getInt("MAKER"));
				visionPlanningVb.setVerifier(rs.getInt("VERIFIER"));
				visionPlanningVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				visionPlanningVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				visionPlanningVb.setDateCreation(rs.getString("DATE_CREATION"));
				return visionPlanningVb;
			}
		};
		return mapper;
	}

	public RowMapper getMrlAttrLevelMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlAttributeLevelsVb mrlAttributeLevelsVb = new MrlAttributeLevelsVb();
				mrlAttributeLevelsVb.setMrlAttributeLevel(rs.getString("MRL_ATTRIBUTE_LEVEL"));
				mrlAttributeLevelsVb.setMrlAttributeLevelDesc(rs.getString("MRL_ATTRIBUTE_LEVEL_DESC"));
				return mrlAttributeLevelsVb;
			}
		};
		return mapper;
	}
	
	public RowMapper getMrlAttributesMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnTwo(rs.getString("MRL_ATTRIBUTE"));
				magnifierResultVb.setColumnOne(rs.getString("MRL_ATTRIBUTE") + "-" + rs.getString("MRL_ATTRIBUTE_DESCRIPTION"));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	
	public RowMapper getMrlLineMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				magnifierResultVb.setColumnTwo(rs.getString("MRL_LINE"));
				magnifierResultVb.setColumnOne(rs.getString("MRL_LINE") + "-" + rs.getString("MRL_DESCRIPTION"));
				return magnifierResultVb;
			}
		};
		return mapper;
	}
	
	public List<MrlAttributeLevelsVb> getMrlAttrLevel(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_ATTRIBUTE_LEVEL, TAppr.MRL_ATTRIBUTE_LEVEL_DESC " + 
				"FROM MRL_ATTRIBUTE_LEVELS TAppr");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMrlAttrLevelMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getMrlAttrLevel Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	
	public List<MagnifierResultVb> getMrlAttributes(int level){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_ATTRIBUTE, TAppr.MRL_ATTRIBUTE_DESCRIPTION " + 
				"FROM MRL_ATTRIBUTES TAppr where TAppr.MRL_ATTRIBUTE_LEVEL = "+level);
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMrlAttrLevelMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getMrlAttributes Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	
	public List<MagnifierResultVb> getMrlLines(){
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE, TAppr.MRL_DESCRIPTION " + 
				"FROM MRL_LINES TAppr ");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMrlLineMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getMrlLines Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	
	public List<VisionPlanningConfigurationVb> getQueryPopupResults(VisionPlanningConfigurationVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.YEAR, TAppr.DATA_SOURCE" + 
			" From VISION_PLANNING TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_PLANNING_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.YEAR, TPend.DATA_SOURCE" + 
			" From VISION_PLANNING_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()) && !"-1".equalsIgnoreCase(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartYear()) && !"-1".equalsIgnoreCase(dObj.getStartYear()))
			{
				params.addElement(dObj.getStartYear());
				CommonUtils.addToQuery("TAppr.START_YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndMonth())&& !"-1".equalsIgnoreCase(dObj.getEndMonth()))
			{
				params.addElement(dObj.getEndMonth());
				CommonUtils.addToQuery("TAppr.END_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndYear())&& !"-1".equalsIgnoreCase(dObj.getEndYear()))
			{
				params.addElement(dObj.getEndYear());
				CommonUtils.addToQuery("TAppr.END_YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_YEAR = ?", strBufPending);
			}
			if (dObj.getVpStatus() != -1)
			{
				params.addElement(dObj.getVpStatus());
				CommonUtils.addToQuery("TAppr.VP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VP_STATUS = ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

		String orderBy = " Order By YEAR, DATA_SOURCE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<VisionPlanningConfigurationVb> getQueryResults(VisionPlanningConfigurationVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.START_MONTH,TAppr.START_YEAR,TAppr.END_MONTH,TAppr.END_YEAR, " + 
			"TAppr.VP_STATUS_NT,TAppr.VP_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From VISION_PLANNING TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_PLANNING_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.START_MONTH,TPend.START_YEAR,TPend.END_MONTH,TPend.END_YEAR, " + 
			"TPend.VP_STATUS_NT,TPend.VP_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From VISION_PLANNING_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement("%" + dObj.getYear().toUpperCase() + "%" );
				CommonUtils.addToQuery("TAppr.YEAR like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()))
			{
				params.addElement("%" + dObj.getDataSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("TAppr.DATA_SOURCE like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartYear()))
			{
				params.addElement(dObj.getStartYear());
				CommonUtils.addToQuery("TAppr.START_YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndMonth()))
			{
				params.addElement(dObj.getEndMonth());
				CommonUtils.addToQuery("TAppr.END_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndYear()))
			{
				params.addElement(dObj.getEndYear());
				CommonUtils.addToQuery("TAppr.END_YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_YEAR = ?", strBufPending);
			}
			if (dObj.getVpStatus() != -1)
			{
				params.addElement(dObj.getVpStatus());
				CommonUtils.addToQuery("TAppr.VP_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VP_STATUS like ?", strBufPending);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}

			String orderBy = " Order By YEAR, DATA_SOURCE";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}

	public List<VisionPlanningConfigurationVb> getQueryResultsForReview(VisionPlanningConfigurationVb dObj, int intStatus){

		List<VisionPlanningConfigurationVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.START_MONTH,TAppr.START_YEAR,TAppr.END_MONTH,TAppr.END_YEAR, " + 
			"TAppr.VP_STATUS_NT,TAppr.VP_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_PLANNING TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.START_MONTH,TPend.START_YEAR,TPend.END_MONTH,TPend.END_YEAR, " + 
			"TPend.VP_STATUS_NT,TPend.VP_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_PLANNING_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	public List<VisionPlanningConfigurationVb> getQueryResultsForPlanConfigErrors(VisionPlanningConfigurationVb dObj)
	{
		List<VisionPlanningConfigurationVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.SESSION_ID, TAppr.YEAR, TAppr.DATA_SOURCE, TAppr.ERROR_DESCRIPTION " +
			                                 " From PLANNING_ERRORS TAppr " +
		                                    	" Where TAppr.SESSION_ID = ? AND TAppr.YEAR = ? and TAppr.DATA_SOURCE =? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getSessionId());	//[SESSION_ID]
		objParams[1] = new String(dObj.getYear());	//[YEAR]
		objParams[2] = new String(dObj.getDataSource());	//[YEAR]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getQueryErrorMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());			
			return null;
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void deleteErrors(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		deletePlanningError(vObject);
	}
	@Override
	protected List<VisionPlanningConfigurationVb> selectApprovedRecord(VisionPlanningConfigurationVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<VisionPlanningConfigurationVb> doSelectPendingRecord(VisionPlanningConfigurationVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "VisionPlanning";
		serviceDesc = "Vision Planning";
		tableName = "VISION_PLANNING";
		childTableName = "VISION_PLANNING";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(VisionPlanningConfigurationVb records){return records.getVpStatus();}

	@Override
	protected void setStatus(VisionPlanningConfigurationVb vObject,int status){vObject.setVpStatus(status);}

	@Override
	protected int doInsertionAppr(VisionPlanningConfigurationVb vObject){
		String query = "Insert Into VISION_PLANNING( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, START_YEAR, END_MONTH, END_YEAR, " + 
			" VP_STATUS_NT, VP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getStartMonth(), vObject.getStartYear(), vObject.getEndMonth(), vObject.getEndYear(),
			 vObject.getVpStatusNt(), vObject.getVpStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(VisionPlanningConfigurationVb vObject){
		String query = "Insert Into VISION_PLANNING_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, START_YEAR, END_MONTH, END_YEAR, " + 
			" VP_STATUS_NT, VP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getStartMonth(), vObject.getStartYear(), vObject.getEndMonth(), vObject.getEndYear(),
			 vObject.getVpStatusNt(), vObject.getVpStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(VisionPlanningConfigurationVb vObject){
		String query = "Insert Into VISION_PLANNING_UPL( SESSION_ID, " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, START_YEAR, END_MONTH, END_YEAR, " + 
			" VP_STATUS_NT, VP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getSessionId(), vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getStartMonth(), vObject.getStartYear(), vObject.getEndMonth(), vObject.getEndYear(),
			 vObject.getVpStatusNt(), vObject.getVpStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(VisionPlanningConfigurationVb vObject){
		String query = "Insert Into VISION_PLANNING_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, START_MONTH, START_YEAR, END_MONTH, END_YEAR, " + 
			" VP_STATUS_NT, VP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(), 
			 vObject.getStartMonth(), vObject.getStartYear(), vObject.getEndMonth(), vObject.getEndYear(), 
			 vObject.getVpStatusNt(), vObject.getVpStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(VisionPlanningConfigurationVb vObject){
		String query = "Update VISION_PLANNING Set " + 
		"DATA_SOURCE_AT = ?, START_MONTH = ?, START_YEAR = ?, END_MONTH = ?, END_YEAR = ?, " + 
		" VP_STATUS_NT = ?, VP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getStartMonth(), vObject.getStartYear(),
		 vObject.getEndMonth(), vObject.getEndYear(), vObject.getVpStatusNt(), vObject.getVpStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(VisionPlanningConfigurationVb vObject){
		String query = "Update VISION_PLANNING_PEND Set " + 
		"DATA_SOURCE_AT = ?, START_MONTH = ?, START_YEAR = ?, END_MONTH = ?, END_YEAR = ?, " + 
		" VP_STATUS_NT = ?, VP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getStartMonth(), vObject.getStartYear(),
				 vObject.getEndMonth(), vObject.getEndYear(), vObject.getVpStatusNt(), vObject.getVpStatus(),
				 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				 vObject.getVerifier(), vObject.getInternalStatus(), 
				vObject.getYear(), 
				vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(VisionPlanningConfigurationVb vObject){
		String query = "Delete From VISION_PLANNING Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(VisionPlanningConfigurationVb vObject){
		String query = "Delete From VISION_PLANNING_PEND Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}
	
	public int deletePlanningError(VisionPlanningConfigurationVb vObject){
		String query = "Delete From PLANNING_ERRORS Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(VisionPlanningConfigurationVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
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
	protected String getAuditString(VisionPlanningConfigurationVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getDataSourceAt());
			strAudit.append("!|#");
			if(vObject.getDataSource() != null)
				strAudit.append(vObject.getDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStartMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getStartYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getEndMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getEndYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getVpStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getVpStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	public int deleteUplRecord(VisionPlanningConfigurationVb vObject){
		String query = "Delete From VISION_PLANNING_UPL " +
			"Where YEAR = ?  And DATA_SOURCE = ? ";
		Object args[] = {vObject.getYear(), vObject.getDataSource()};
		return getJdbcTemplate().update(query,args);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(VisionPlanningConfigurationVb vObject) {
		try {
			getPlanningLinesDao().deleteUplRecord(vObject);
			getPlanningOucDao().deleteUplRecord(vObject);
			getPlanningTabsDao().deleteUplRecord(vObject);
			deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}

	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		List<PlanningLinesVb> objCollection = null;
		List<PlanningOucVb> objCollection1 = null;
		List<PlanningTabsVb> objCollection2 = null;
		strCurrentOperation = vObject.getCurrentOps();
		try {
			if(vObject.getVpStatus() == -1) vObject.setVpStatus(0);
			if(vObject.getRecordIndicator() == -1) vObject.setRecordIndicator(0);
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getPlanningTabsList() != null){
				for (PlanningTabsVb vObjectlocal: vObject.getPlanningTabsList()) {
					//vObjectlocal.setChecked(true);
					if(vObjectlocal.getMrlLinesAC()!= null){
						for(PlanningLinesVb vObjLine: vObjectlocal.getMrlLinesAC()){
							if(vObjLine.getPlStatus() == -1) vObjLine.setPlStatus(0);
							if(vObjLine.getRecordIndicator() == -1) vObjLine.setRecordIndicator(0);					
							vObjLine.setSessionId(vObject.getSessionId());
							retVal = getPlanningLinesDao().insertUplRecord(vObjLine);
							if (retVal <= 0){
								throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
							}
						}
					}
					if(vObjectlocal.getPtStatus() == -1) vObjectlocal.setPtStatus(0);
					if(vObjectlocal.getRecordIndicator() == -1) vObjectlocal.setRecordIndicator(0);
					vObjectlocal.setSessionId(vObject.getSessionId());
					vObjectlocal.setYear(vObject.getYear());
					

//					if(vObjectlocal.isChecked() == true){
						if(vObjectlocal.getTabSequence() !="" ){
							retVal = getPlanningTabsDao().insertUplRecord(vObjectlocal);
							if (retVal <= 0){
								throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
							}
						}
//					}
				}
			}
			if(vObject.getPlanningOucList() != null){
				for (PlanningOucVb vObjectlocal: vObject.getPlanningOucList()) {
					if(vObjectlocal.isRecordForDel())continue;
					vObjectlocal.setYear(vObject.getYear());
					if(vObjectlocal.getPoStatus() == -1) vObjectlocal.setPoStatus(0);
					if(vObjectlocal.getRecordIndicator() == -1) vObjectlocal.setRecordIndicator(0);
					vObjectlocal.setSessionId(vObject.getSessionId());
					retVal = getPlanningOucDao().insertUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			if("Modify".equalsIgnoreCase(strCurrentOperation) || "Validate".equalsIgnoreCase(strCurrentOperation)){
				objCollection2 = (ArrayList)getPlanningTabsDao().getPendingRecordsByParent(vObject);
				if(objCollection2!=null && objCollection2.size()>0){
					for (Iterator iterator = objCollection2.iterator(); iterator.hasNext();) {
						PlanningTabsVb object = (PlanningTabsVb) iterator.next();
						object.setChecked(true);
					}
					for (Iterator iterator = objCollection2.iterator(); iterator.hasNext();) {
						PlanningTabsVb object = (PlanningTabsVb) iterator.next();
						for (Iterator iterator2 = vObject.getPlanningTabsList().iterator(); iterator2.hasNext();) {
							PlanningTabsVb lObject = (PlanningTabsVb) iterator2.next();
							if(object.getTabSequence().equalsIgnoreCase(lObject.getTabSequence())){
								object.setChecked(false);
							}
						}
					}
					for (PlanningTabsVb object: objCollection2) {
						if(object.isChecked()){
							object.setSessionId(vObject.getSessionId());
							retVal = getPlanningTabsDao().insertUplRecord(object);
							if (retVal <= 0){
								throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
							}
						}
					}
				}
				/*objCollection = (ArrayList)getPlanningLinesDao().getPendingRecordsByParent(vObject);
				if(objCollection!=null && objCollection.size()>0){
					for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						PlanningLinesVb object = (PlanningLinesVb) iterator.next();
						object.setChecked(true);
					}
					for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						PlanningLinesVb object = (PlanningLinesVb) iterator.next();
						for (Iterator iterator2 = vObject.getPlanningLinesList().iterator(); iterator2.hasNext();) {
							PlanningLinesVb lObject = (PlanningLinesVb) iterator2.next();
							if(object.getTabSequence().equalsIgnoreCase(lObject.getTabSequence()) && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					for (PlanningLinesVb object: objCollection) {
						if(!object.isChecked())continue;
						object.setSessionId(vObject.getSessionId());
						retVal = getPlanningLinesDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}			
				}
				objCollection1=(ArrayList)getPlanningOucDao().getPendingRecordsByParent(vObject);
				if(objCollection1!=null && objCollection1.size()>0){
					for (Iterator iterator = objCollection1.iterator(); iterator.hasNext();) {
						PlanningOucVb object = (PlanningOucVb) iterator.next();
						object.setChecked(true);
					}
					for (Iterator iterator = objCollection1.iterator(); iterator.hasNext();) {
						PlanningOucVb object = (PlanningOucVb) iterator.next();
						for (Iterator iterator2 = vObject.getPlanningOucList().iterator(); iterator2.hasNext();) {
							PlanningOucVb lObject = (PlanningOucVb) iterator2.next();
							if(object.getVisionOuc().equalsIgnoreCase(lObject.getVisionOuc()) && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					for (PlanningOucVb object: objCollection1) {
						object.setChecked(true);
						object.setSessionId(vObject.getSessionId());
						retVal = getPlanningOucDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}		
				}*/
			}
			List<PlanningTabsVb> objTabsCollection = null;
			if("Approve".equalsIgnoreCase(strCurrentOperation) && !isTabsChecked(vObject.getPlanningTabsList())){
			/*	objTabsCollection = getPlanningTabsDao().getPendingRecordsByParent(vObject);
				if(objTabsCollection != null && objTabsCollection.size()>0){
					for (PlanningTabsVb object: objTabsCollection) {
						object.setSessionId(vObject.getSessionId());
						retVal = getPlanningTabsDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
				objCollection = getPlanningLinesDao().getPendingRecordsByParent(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (PlanningLinesVb object: objCollection) {
						object.setSessionId(vObject.getSessionId());
						retVal = getPlanningLinesDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
				List<PlanningOucVb> objOucCollection = null;
				objOucCollection = getPlanningOucDao().getPendingRecordsByParent(vObject);
				if(objOucCollection != null && objOucCollection.size()>0){
					for (PlanningOucVb object: objOucCollection) {
						object.setSessionId(vObject.getSessionId());
						retVal = getPlanningOucDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}*/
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
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private boolean isTabsChecked(List collection){
		if(collection==null|| collection.size()==0)return false;
		for (Iterator iterator = collection.iterator(); iterator.hasNext();) {
			PlanningTabsVb object = (PlanningTabsVb) iterator.next();
			if(object.isChecked())return true;
		}
		return false;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		List<VisionPlanningConfigurationVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		VisionPlanningConfigurationVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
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
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if(vObject.getVpStatus() == 30){
				vObject.setVpStatus(40);
			}else{
				vObject.setVpStatus(vObject.getVpStatus());
			}
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(PlanningTabsVb lObject : vObject.getPlanningTabsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getPlanningTabsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getPlanningTabsList());
				}else{
					exceptionCode = getPlanningTabsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getPlanningTabsList());
				}
				for(PlanningLinesVb lObjectLine : lObject.getMrlLinesAC()){
		 			isChildSelected = true;
		 			lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
		 			lObjectLine.setStaticDelete(false);
					if(lObjectLine.isNewRecord()){
						exceptionCode = getPlanningLinesDao().doInsertApprRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else if(lObjectLine.isRecordForDel()){
						exceptionCode = getPlanningLinesDao().doDeleteApprRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else if(lObjectLine.isModifyed()){
						exceptionCode = getPlanningLinesDao().doUpdateApprRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed -", "-");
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
		}
		for(PlanningOucVb lObject : vObject.getPlanningOucList()){
 			isChildSelected = true;
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(false);
			if(lObject.isNewRecord()){
				exceptionCode = getPlanningOucDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isRecordForDel()){
				exceptionCode = getPlanningOucDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isModifyed()){
				exceptionCode = getPlanningOucDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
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
	private void updateofBalTypeChildDelete(PlanningTabsVb vObject,List<PlanningTabsVb> mrlBalanceTypes){
		if(mrlBalanceTypes == null || mrlBalanceTypes.isEmpty() || vObject == null)
			return;
		for(PlanningTabsVb lObject :mrlBalanceTypes){
			if(lObject.getTabSequence().equalsIgnoreCase(vObject.getTabSequence())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setPtStatus(vObject.getPtStatus());
			}
		}
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		List<VisionPlanningConfigurationVb> collTemp = null;
		VisionPlanningConfigurationVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = collTemp.get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_INSERT);
					retVal = doUpdatePend(vObject);
				}else{
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_UPDATE);
					retVal = doUpdatePend(vObject);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(PlanningTabsVb lObject : vObject.getPlanningTabsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getPlanningTabsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getPlanningTabsList());
				}else{
					exceptionCode = getPlanningTabsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getPlanningTabsList());
				}
				PlanningLinesVb dObjVb2 = new PlanningLinesVb();
				dObjVb2.setYear(vObject.getYear());
				dObjVb2.setDataSource(vObject.getDataSource());
				dObjVb2.setTabSequence(lObject.getTabSequence());
				List<PlanningLinesVb> planningLines = (List<PlanningLinesVb>) getPlanningLinesDao().getPendingByParentResults(dObjVb2);
				for(PlanningLinesVb vObjePend : planningLines){
					exceptionCode = getPlanningLinesDao().doRejectRecord(vObjePend);
				}
				for(PlanningLinesVb lObjectLine : lObject.getMrlLinesAC()){
//					if(lObjectLine.isNewRecord()){
						lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
						lObjectLine.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getPlanningLinesDao().doInsertRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					/*}else if(lObjectLine.isRecordForDel() && lObjectLine.isApproveRecord()){
						List<PlanningLinesVb> collTemp1= getPlanningLinesDao().doSelectPendingRecord(lObjectLine);
						if(collTemp1!=null && collTemp1.size() >0 ){
							exceptionCode = getPlanningLinesDao().doRejectRecord(lObjectLine);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Delete - Failed -");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration  - Delete - Failed -", "-");
								}else{
									strErrorDesc +=" "+exceptionCode.getErrorMsg();
								}
								exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
								throw buildRuntimeCustomException(exceptionCode);
							}
							retVal = exceptionCode.getErrorCode();
						}
						lObjectLine.setVerificationRequired(true);
//						lObjectLine.setStaticDelete(true);
						exceptionCode = getPlanningLinesDao().doDeleteRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Delete - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration  - Delete - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else if(lObjectLine.isRecordForDel()){
						exceptionCode = getPlanningLinesDao().doRejectRecord(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Delete - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration  - Delete - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else if(lObjectLine.isModifyed()){
						exceptionCode = getPlanningLinesDao().doUpdateRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Modify - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Modify - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else if(!lObjectLine.isNewRecord() && !lObjectLine.isModifyed() && !lObjectLine.isRecordForDel() && !lObjectLine.isApproveRecord()){
						exceptionCode = getPlanningLinesDao().doUpdateRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Modify - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Modify - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}*/
				}		
			}
		}
		PlanningOucVb dObjVb2 = new PlanningOucVb();
		dObjVb2.setYear(vObject.getYear());
		dObjVb2.setDataSource(vObject.getDataSource());
		List<PlanningOucVb> planningOucs = (List<PlanningOucVb>) getPlanningOucDao().getPendingRecordsByParent(vObject);
		for(PlanningOucVb vObjePend : planningOucs){
			exceptionCode = getPlanningOucDao().doRejectRecord(vObjePend);
		}		
		for(PlanningOucVb lObject : vObject.getPlanningOucList()){
			if(lObject.isNewRecord()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.getPlanningStatus()==0)
					lObject.setPlanningStatus(10);
				exceptionCode = getPlanningOucDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}/*
			else if(lObject.isRecordForDel() && lObject.isApproveRecord()){
				List<PlanningOucVb> collTemp1= getPlanningOucDao().doSelectPendingRecord(lObject);
				if(collTemp1!=null && collTemp1.size() >0 ){
					exceptionCode = getPlanningOucDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Delete - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration  - Delete - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
				lObject.setVerificationRequired(true);
//				lObject.setStaticDelete(true);
				exceptionCode = getPlanningOucDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration  - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isRecordForDel()){
				exceptionCode = getPlanningOucDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration  - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}else if(lObject.isModifyed()){
				exceptionCode = getPlanningOucDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration  - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}*/
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doRejectRecord(VisionPlanningConfigurationVb vObject)throws RuntimeCustomException {
		VisionPlanningConfigurationVb vObjectlocal = null;
		List<VisionPlanningConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			if(vObject.getPlanningTabsList()!=null){
				for(PlanningTabsVb lObject : vObject.getPlanningTabsList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						isChildSelected = true;
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getPlanningTabsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						if (retVal != Constants.SUCCESSFUL_OPERATION){
				   			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				   			throw buildRuntimeCustomException(exceptionCode);
				   		}
						for(PlanningLinesVb lObjectLine : lObject.getMrlLinesAC()){
							if(lObjectLine.isChecked() && lObjectLine.getRecordIndicator() != 0){
								lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
								lObjectLine.setStaticDelete(vObject.isStaticDelete());
								exceptionCode = getPlanningLinesDao().doRejectRecord(lObjectLine);
								if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
									int index =exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Reject - Failed -");
									if(index >=0 ){
										strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Reject - Failed -", "-");
									}else{
										strErrorDesc +=" "+exceptionCode.getErrorMsg();
									}
									exceptionCode = getResultObject(exceptionCode.getErrorCode());
									throw buildRuntimeCustomException(exceptionCode);
								}
								retVal = exceptionCode.getErrorCode();
							   	if (retVal != Constants.SUCCESSFUL_OPERATION){
							   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
									throw buildRuntimeCustomException(exceptionCode);
								}
							}
						}
					}
				}
			}
			
			if(!isChildSelected){
				if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 ){
					vObject.setRecordIndicator(0);
					vObject.setVpStatus(40);}
				else
					vObject.setRecordIndicator(-1);
				// See if such a pending request exists in the pending table
				collTemp = doSelectPendingRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (collTemp.size() == 0){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				vObjectlocal = collTemp.get(0);
				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
				if (retVal == 0){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				PlanningTabsVb dObj = new PlanningTabsVb();
				dObj.setYear(vObject.getYear());
				dObj.setDataSource(vObject.getDataSource());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<PlanningTabsVb> planningTabs = (List<PlanningTabsVb>) getPlanningTabsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			
				for(PlanningTabsVb lObject : planningTabs){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getPlanningTabsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
				PlanningLinesVb dObjVb2 = new PlanningLinesVb();
				dObjVb2.setYear(vObject.getYear());
				dObjVb2.setDataSource(vObject.getDataSource());
				List<PlanningLinesVb> planningLines = (List<PlanningLinesVb>) getPlanningLinesDao().getPendingRecordsByParent(vObject);
			
				for(PlanningLinesVb lObject : planningLines){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getPlanningLinesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
				PlanningOucVb dObjTypesVb = new PlanningOucVb();
				dObjTypesVb.setYear(vObject.getYear());
				dObjTypesVb.setDataSource(vObject.getDataSource());
				List<PlanningOucVb> planningOucs = (List<PlanningOucVb>) getPlanningOucDao().getPendingRecordsByParent(vObject);
				for(PlanningOucVb lObject : planningOucs){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getPlanningOucDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException{
		List<VisionPlanningConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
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
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (collTemp.get(0).getRecordIndicator() == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setVpStatus(vObject.getVpStatus());
			vObject.setRecordIndicator(1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(PlanningTabsVb lObject : vObject.getPlanningTabsList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getPlanningTabsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				updateRIofPlanTabsDelete(lObject, vObject.getPlanningTabsList());
				if(lObject.getMrlLinesAC()!=null){
					for(PlanningLinesVb lObjectLine : lObject.getMrlLinesAC()){
						lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
						lObjectLine.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getPlanningLinesDao().doInsertRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}			
					}
				}			
			}
		}
		for(PlanningOucVb lObject : vObject.getPlanningOucList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.getPlanningStatus()==0)
					lObject.setPlanningStatus(10);
				exceptionCode = getPlanningOucDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}		
			}
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofPlanTabsDelete(PlanningTabsVb pObject,List<PlanningTabsVb> planningTabs){
		if(planningTabs == null || planningTabs.isEmpty() || pObject == null)
			return;
		for(PlanningTabsVb lObject :planningTabs){
			if(lObject.getTabSequence().equalsIgnoreCase(pObject.getTabSequence())){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setPtStatus(pObject.getPtStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException{
		List<VisionPlanningConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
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
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		if(vObject.getVpStatus() == 30){
			vObject.setVpStatus(40);
		}else{
			vObject.setVpStatus(vObject.getVpStatus());
		}
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}

		for(PlanningTabsVb lObject : vObject.getPlanningTabsList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getPlanningTabsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofPlanTabsDelete(lObject, vObject.getPlanningTabsList());
				if(lObject.getMrlLinesAC() != null){
					for(PlanningLinesVb lObjectLine : lObject.getMrlLinesAC()){
						lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
						lObjectLine.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getPlanningLinesDao().doInsertApprRecordForNonTrans(lObjectLine);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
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
		}
		for(PlanningOucVb lObject : vObject.getPlanningOucList()){
			if(lObject.isNewRecord()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.getPlanningStatus()==0)
					lObject.setPlanningStatus(10);
				exceptionCode = getPlanningOucDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Add - Failed - ", " ");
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
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	public ExceptionCode doApproveRecord(VisionPlanningConfigurationVb vObject, boolean staticDelete) throws RuntimeCustomException {
		VisionPlanningConfigurationVb oldContents = null;
		VisionPlanningConfigurationVb vObjectlocal = null;
		List<VisionPlanningConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		boolean flag=true;
		setServiceDefaults();
		try {
			if(vObject.getPlanningTabsList()!=null){
				for(PlanningTabsVb lObject : vObject.getPlanningTabsList()){
					if(isAlreadyApproved(lObject)|| !lObject.isChecked())continue;
					flag=false;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getPlanningTabsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofPlanTabsDelete(lObject, vObject.getPlanningTabsList());
					PlanningLinesVb vobj = new PlanningLinesVb();
					vobj.setYear(vObject.getYear());
					vobj.setDataSource(vObject.getDataSource());
					vobj.setTabSequence(lObject.getTabSequence());
					List<PlanningLinesVb> pendingLines = (List<PlanningLinesVb>) getPlanningLinesDao().getPendingRecordsByTabs(vobj);
					retVal = getPlanningLinesDao().doDeleteApprByParent(vObject,lObject.getTabSequence());
					for(PlanningLinesVb lObjectLine : pendingLines){
//						if(!isPendingRecord(lObjectLine))continue;
						flag=false;
						lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
						exceptionCode = getPlanningLinesDao().doApproveRecord(lObjectLine,false);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}				
				}
			}
			// See if such a pending request exists in the pending table
		   	ArrayList objCollection=null;
		 	objCollection = (ArrayList)doSelectPendingRecord(vObject);
			//If no child records found to approve,approve the header and its childs
			//if the delete pending approval delete the header and its childs
			boolean isAlreadyApproved=isAlreadyApproved(vObject);
			
			if(flag || (!isAlreadyApproved && vObject.getRecordIndicator() == 1)){
				retVal = getPlanningOucDao().doDeleteApprByParent(vObject);
				objCollection=(ArrayList)getPlanningOucDao().getPendingRecordsByParent(vObject);
				if(objCollection!=null && objCollection.size()>0 ){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						PlanningOucVb lObjCalcsVb = (PlanningOucVb) iterator.next();
						exceptionCode=getPlanningOucDao().doApproveRecord(lObjCalcsVb,false);
						if (exceptionCode.getErrorCode()!=Constants.NO_SUCH_PENDING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
				}
				collTemp = doSelectPendingRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
	
				vObjectlocal = collTemp.get(0);
				vObjectlocal.setVerifier(intCurrentUserId);
				vObject.setVerifier(intCurrentUserId);
				if (vObjectlocal.getMaker() == intCurrentUserId){
					exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If it's NOT addition, collect the existing record contents from the
				// Approved table and keep it aside, for writing audit information later.
				if (vObjectlocal.getRecordIndicator() != 1)
				{
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					oldContents = collTemp.get(0);
				}
				collTemp = selectApprovedRecord(vObject);
				if( collTemp != null && collTemp.size() != 0)
				{
					oldContents = collTemp.get(0);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE  && collTemp.size()  == 0 ) // Add authorization
				{
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVpStatus(40);
					vObject.setVpStatus(40);
					retVal = doInsertionAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					vObject.setDateCreation(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Add";
				}else if (vObjectlocal.getRecordIndicator() == 1 && collTemp.size() != 0){  // Modify authorization
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// If record already exists in the approved table, reject the addition
					if (collTemp.size() > 0 ){
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setVpStatus(40);
						vObject.setVpStatus(40);
						retVal = doUpdateAppr(vObjectlocal);
					}
	
					// Modify the existing contents of the record in Approved table
	
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Modify";
				}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
					if(staticDelete){
						// Update the existing record status in the Approved table to delete
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setVpStatus(60);
						retVal = doUpdateAppr(vObjectlocal);
						vObject.setVpStatus(60); //monday
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}else{
						// Delete the existing record from the Approved table 
						retVal = doDeleteAppr(vObjectlocal);
						vObject.setRecordIndicator(-1);//monday
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// Set the current operation to write to audit log
					strApproveOperation = "Delete";
				}
				else{
					exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
					throw buildRuntimeCustomException(exceptionCode);
				}
	
				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
				// Set the internal status to Approved
				
				vObject.setInternalStatus(0);
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
					exceptionCode = writeAuditLog(null, oldContents);
					vObject.setRecordIndicator(-1);
				}
				else
					exceptionCode = writeAuditLog(vObjectlocal, oldContents);
	
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			if(flag){
				objCollection=(ArrayList)getPlanningTabsDao().getPendingRecordsByParent(vObject);
				if(objCollection!=null && objCollection.size()>0){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						PlanningTabsVb lObjBalTypesVb = (PlanningTabsVb) iterator.next();
						exceptionCode=getPlanningTabsDao().doApproveRecord(lObjBalTypesVb,vObject.isStaticDelete());
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = getPlanningLinesDao().doDeleteApprByParent(vObject,lObjBalTypesVb.getTabSequence());
						PlanningLinesVb dObjVb2 = new PlanningLinesVb();
						dObjVb2.setYear(vObject.getYear());
						dObjVb2.setDataSource(vObject.getDataSource());
						dObjVb2.setTabSequence(lObjBalTypesVb.getTabSequence());
						List<PlanningLinesVb> planningLinesPend = (List<PlanningLinesVb>) getPlanningLinesDao().getPendingRecordsByTabs(dObjVb2);
						for(PlanningLinesVb lObjectLine : planningLinesPend){
//							if(!isPendingRecord(lObjectLine))continue;
							flag=false;
							lObjectLine.setVerificationRequired(vObject.isVerificationRequired());
							exceptionCode = getPlanningLinesDao().doApproveRecord(lObjectLine,false);
							if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
								int index = exceptionCode.getErrorMsg().trim().indexOf("Planning Configuration - Approve - Failed -");
								if(index >=0 ){
									strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Planning Configuration - Approve - Failed -", "-");
								}else{
									strErrorDesc +=" "+exceptionCode.getErrorMsg();
								}
								exceptionCode = getResultObject(exceptionCode.getErrorCode());
								throw buildRuntimeCustomException(exceptionCode);
							}
							retVal = exceptionCode.getErrorCode();
						}						
/*						List<PlanningLinesVb> planningLinesAppr = (List<PlanningLinesVb>) getPlanningLinesDao().getApproveRecordsByTabs(dObjVb2);
						List<PlanningLinesVb> planningLinesPend = (List<PlanningLinesVb>) getPlanningLinesDao().getPendingRecordsByTabs(dObjVb2);
						for(PlanningLinesVb vObjeAppr : planningLinesAppr){
							for(PlanningLinesVb vObjePend : planningLinesPend){
								if(!vObjeAppr.getMrlAttributeLevel().equalsIgnoreCase(vObjePend.getMrlAttributeLevel())){
									if(!isAlreadyApproved(vObjeAppr))continue;
									vObjeAppr.setStaticDelete(false);
									exceptionCode = getPlanningLinesDao().doDeleteApprRecord(vObjeAppr);
								}else if(isPendingRecord(vObjeAppr) == false){
									vObjeAppr.setStaticDelete(false);
									exceptionCode = getPlanningLinesDao().doDeleteApprRecord(vObjeAppr);
								}
							}
						}*/
					}
				}
				objCollection=(ArrayList)getPlanningLinesDao().getPendingRecordsByParent(vObject);
				if(objCollection!=null && objCollection.size()>0 ){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						PlanningLinesVb lObjCalcsVb = (PlanningLinesVb) iterator.next();
						exceptionCode=getPlanningLinesDao().doApproveRecord(lObjCalcsVb,false);
						if (exceptionCode.getErrorCode()!=Constants.NO_SUCH_PENDING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
				}
				objCollection=(ArrayList)getPlanningOucDao().getPendingRecordsByParent(vObject);
				if(objCollection!=null && objCollection.size()>0 ){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						PlanningOucVb lObjCalcsVb = (PlanningOucVb) iterator.next();
						exceptionCode=getPlanningOucDao().doApproveRecord(lObjCalcsVb,false);
						if (exceptionCode.getErrorCode()!=Constants.NO_SUCH_PENDING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private boolean isAlreadyApproved(VisionPlanningConfigurationVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getQueryResultsForReview(vObject,1);
			if (collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}
	}
	private boolean isAlreadyApproved(PlanningTabsVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getPlanningTabsDao().getQueryResultsForReview(vObject,1);
			if (collTemp.isEmpty() ||collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}
	}
	private boolean isAlreadyApproved(PlanningLinesVb vObject){
		Collection collTempAppr = null;
		try
		{
			collTempAppr = getPlanningLinesDao().getQueryResultsForReview(vObject,0);
			if(collTempAppr.size()>0)
				return true;
			else
				return false;
		}catch (Exception e) {return false;}
	}
	private boolean isPendingRecord(PlanningLinesVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getPlanningLinesDao().getQueryResultsForReview(vObject,1);
			if (collTemp.size() > 0){
				return true;
			}else{
				return false;
			}
		}catch (Exception e) {return false;}
	}	
	/*private boolean isAlreadyApproved(PlanningOucVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getPlanningOucDao().getQueryResultsForReview(vObject,1);
			if (collTemp.isEmpty() ||collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}
	}*/
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(VisionPlanningConfigurationVb vObject){
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		if(!vObject.isVerificationRequired())
			return doDeleteApprRecordAll(vObject);
		else
			return doDeleteRecordAll(vObject);
	}
	public ExceptionCode doDeleteApprRecordAll(VisionPlanningConfigurationVb vObject)
	{
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();		
		strErrorDesc  = "";
		ExceptionCode exceptionCode=null;
		boolean flag=true;
		//Try inserting Planning Tabs
		if(vObject.getPlanningTabsList()!=null){
			for(PlanningTabsVb lObjPlanTabVb : vObject.getPlanningTabsList()){
				if(!lObjPlanTabVb.isChecked())continue;
				flag=false;
				lObjPlanTabVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode=getPlanningTabsDao().doDeleteApprRecordForNonTrans(lObjPlanTabVb);
				updateRIofPlanTabsDelete(lObjPlanTabVb, vObject.getPlanningTabsList());
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc+=exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(exceptionCode);
				}
				for(PlanningLinesVb lObjLineVb : lObjPlanTabVb.getMrlLinesAC()){
					lObjLineVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningLinesDao().doDeleteApprRecordForNonTrans(lObjLineVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}			
			}
		}
		//Try inserting Planning Oucs
/*		for(PlanningOucVb lObjPlanOucVb : vObject.getPlanningOucList()){
			flag=false;
			lObjPlanOucVb.setStaticDelete(vObject.isStaticDelete());
			lObjPlanOucVb.setMaker(this.intCurrentUserId);
			lObjPlanOucVb.setVerifier(this.intCurrentUserId);
			exceptionCode=getPlanningOucDao().doDeleteApprRecordForNonTrans(lObjPlanOucVb);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}
		}*/
		
		if(flag){
			vObject.setMaker(this.intCurrentUserId);
			vObject.setVerifier(this.intCurrentUserId);
			exceptionCode=deleteApprRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}
			ArrayList objCollection=null;
			objCollection=(ArrayList)getPlanningTabsDao().getApproveRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					PlanningTabsVb lObjPlanTabVb = (PlanningTabsVb) iterator.next();
					if(lObjPlanTabVb.getPtStatus()==Constants.PASSIVATE)continue;
					lObjPlanTabVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningTabsDao().doDeleteApprRecordForNonTrans(lObjPlanTabVb);
					updateRIofPlanTabsDelete(lObjPlanTabVb, vObject.getPlanningTabsList());
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			objCollection=(ArrayList)getPlanningLinesDao().getApproveRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					PlanningLinesVb lObjLineVb = (PlanningLinesVb) iterator.next();
					if(lObjLineVb.getPlStatus()==Constants.PASSIVATE)continue;
					lObjLineVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningLinesDao().doDeleteApprRecordForNonTrans(lObjLineVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			objCollection=(ArrayList)getPlanningOucDao().getApproveRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					PlanningOucVb lObjOucsVb = (PlanningOucVb) iterator.next();
					if(lObjOucsVb.getPoStatus()==Constants.PASSIVATE)continue;
					lObjOucsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningOucDao().doDeleteApprRecordForNonTrans(lObjOucsVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}		
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode doDeleteRecordAll(VisionPlanningConfigurationVb vObject)
	{ 
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();		
		ExceptionCode exceptionCode=null;
		boolean flag=true;
		vObject.setMaker(this.intCurrentUserId);
		exceptionCode=doDeleteRecordForNonTrans(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			strErrorDesc+=exceptionCode.getErrorMsg();
			throw buildRuntimeCustomException(exceptionCode);
		}		
		//Try deleting MRL Calculations
		if(vObject.getPlanningTabsList()!=null){
			for(PlanningTabsVb lObjCalcsVb : vObject.getPlanningTabsList()){
				if(!lObjCalcsVb.isChecked())continue;
				flag=false;
				lObjCalcsVb.setMaker(this.intCurrentUserId);
				lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode=getPlanningTabsDao().doDeleteRecordForNonTrans(lObjCalcsVb);
				updateofBalTypeChildDelete(lObjCalcsVb, vObject.getPlanningTabsList());
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc+=exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(exceptionCode);
				}
				for(PlanningLinesVb lObjMappingsVb : lObjCalcsVb.getMrlLinesAC()){
					lObjMappingsVb.setMaker(this.intCurrentUserId);
					lObjMappingsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningLinesDao().doDeleteRecordForNonTrans(lObjMappingsVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
		}
		//If no child record selected delete the header.
		//Once record has been deleted, remove all pending records and delete all approved records  
		if(flag){
			ArrayList objCollection=null;
			objCollection=(ArrayList)getPlanningTabsDao().getPendingRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0){
				strErrorDesc+="Pending Vision Plannings Tabs found for the Year ["+vObject.getYear()+"] and Data ["+vObject.getDataSource()+"] ,thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			objCollection=(ArrayList)getPlanningLinesDao().getPendingRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				strErrorDesc+="Pending Vision Plannings Lines found for the Year ["+vObject.getYear()+"] and Data ["+vObject.getDataSource()+"] ,thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}
			objCollection=(ArrayList)getPlanningOucDao().getPendingRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				strErrorDesc+="Pending Vision Plannings OUCs found for the Year ["+vObject.getYear()+"] and Data ["+vObject.getDataSource()+"] ,thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}		
			objCollection=(ArrayList)getPlanningTabsDao().getApproveRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					PlanningTabsVb lObjBalTypesVb = (PlanningTabsVb) iterator.next();
					if(lObjBalTypesVb.getPtStatus()==Constants.PASSIVATE)continue;
					lObjBalTypesVb.setMaker(this.intCurrentUserId);
					lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningTabsDao().doDeleteRecordForNonTrans(lObjBalTypesVb);
					updateRIofPlanTabsDelete(lObjBalTypesVb, vObject.getPlanningTabsList());
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
				
			objCollection=(ArrayList)getPlanningLinesDao().getApproveRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					PlanningLinesVb lObjCalcsVb = (PlanningLinesVb) iterator.next();
					if(lObjCalcsVb.getPlStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setMaker(this.intCurrentUserId);
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningLinesDao().doDeleteRecordForNonTrans(lObjCalcsVb);
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			objCollection=(ArrayList)getPlanningOucDao().getApproveRecordsByParent(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					PlanningOucVb lObjCalcsVb = (PlanningOucVb) iterator.next();
					if(lObjCalcsVb.getPoStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setMaker(this.intCurrentUserId);
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getPlanningOucDao().doDeleteRecordForNonTrans(lObjCalcsVb);
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}			
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode deleteApprRecord(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		List<VisionPlanningConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		VisionPlanningConfigurationVb vObjectlocal = null;
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<VisionPlanningConfigurationVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectlocal = ((ArrayList<VisionPlanningConfigurationVb>)collTemp).get(0);
			vObjectlocal.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObjectlocal, Constants.PASSIVATE);
			retVal = doUpdateAppr(vObjectlocal);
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
		if(vObject.isStaticDelete())
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doUpdateStatus(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		strApproveOperation ="Validate";
		strErrorDesc  = "";
		strCurrentOperation = "Validate";
		setServiceDefaults();
		try {
			return doUpdateStatusForNonTrans(vObject);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Validate.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected ExceptionCode doUpdateStatusForNonTrans(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		List<VisionPlanningConfigurationVb> collTemp = null;
		VisionPlanningConfigurationVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = ((ArrayList<VisionPlanningConfigurationVb>)collTemp).get(0);

			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == 1){
				vObject.setVerifier(0);
				vObject.setInternalStatus(1);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public PlanningLinesDao getPlanningLinesDao() {
		return planningLinesDao;
	}

	public void setPlanningLinesDao(PlanningLinesDao planningLinesDao) {
		this.planningLinesDao = planningLinesDao;
	}

	public PlanningOucDao getPlanningOucDao() {
		return planningOucDao;
	}

	public void setPlanningOucDao(PlanningOucDao planningOucDao) {
		this.planningOucDao = planningOucDao;
	}

	public PlanningTabsDao getPlanningTabsDao() {
		return planningTabsDao;
	}

	public void setPlanningTabsDao(PlanningTabsDao planningTabsDao) {
		this.planningTabsDao = planningTabsDao;
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public BudgetForecastVb callProcTopopulateOUCData(){
		setServiceDefaults();
		BudgetForecastVb budgetForecastVb = new BudgetForecastVb();
		budgetForecastVb.setVisionId(String.valueOf(intCurrentUserId));
		budgetForecastVb.setSessionId("SC"+intCurrentUserId);
		budgetForecastVb.setPromptId("PR015");
		CallableStatementCreator creator = new MyCallableStatementCreator1(budgetForecastVb);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (BudgetForecastVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator1 implements CallableStatementCreator,CallableStatementCallback  {
		private BudgetForecastVb vObject = null;
		public MyCallableStatementCreator1(BudgetForecastVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_RS_PROMPT_OUCS(?,?,?,?,?,?)}");
			cs.setString(1, vObject.getVisionId());     //Vision Id
			cs.setString(2, vObject.getSessionId());     //Session Id
			cs.setString(3, vObject.getPromptId());      //Prompt Id
			cs.registerOutParameter(4, java.sql.Types.VARCHAR); 	//OucAttr
			cs.registerOutParameter(5, java.sql.Types.VARCHAR); 	//PStatus
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); 	//PErrorDes
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs) throws SQLException, DataAccessException {
            cs.execute();
        	vObject.setOucAttr(cs.getString(4));
 	        vObject.setOucStatus(cs.getString(5));
 	        vObject.setErrorDesc(cs.getString(6));
            return vObject;
		}
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public VisionPlanningConfigurationVb callProcedureValidation(VisionPlanningConfigurationVb vObject){
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (VisionPlanningConfigurationVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private VisionPlanningConfigurationVb vObject = null;
		public MyCallableStatementCreator(VisionPlanningConfigurationVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_PL_CONFIG_VALIDATION(?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getSessionId());     //Session Id
			cs.setString(2, vObject.getVisionId()); 
			cs.setString(3, vObject.getYear());     //Year 
			cs.setString(4, vObject.getDataSource());     //Data Source
			cs.registerOutParameter(5, java.sql.Types.VARCHAR); // (0-Completed, 1-Partially Completed, -1-There is an Error)
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); // (-1-There is an Error)
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
        	vObject.setProStatus(cs.getString(5));
 	        vObject.setProFatelErrorDesc(cs.getString(6));
 	        return vObject;
		}
	}
	protected ExceptionCode doDeleteRecordForNonTrans(VisionPlanningConfigurationVb vObject) throws RuntimeCustomException {
		VisionPlanningConfigurationVb vObjectlocal = null;
		List<VisionPlanningConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = "Delete";
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			vObjectlocal = ((ArrayList<VisionPlanningConfigurationVb>)collTemp).get(0);
			int intStaticDeletionFlag = getStatus(vObjectlocal);
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		if(vObjectlocal==null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
		    vObjectlocal=((ArrayList<VisionPlanningConfigurationVb>)collTemp).get(0);
		    vObjectlocal.setDateCreation(vObject.getDateCreation());
		}
		vObjectlocal.setDateCreation(vObject.getDateCreation());
		vObjectlocal.setMaker(getIntCurrentUserId());
		vObjectlocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectlocal.setVerifier(0);
		vObjectlocal.setVpStatus(30);
		retVal = doInsertionPendWithDc(vObjectlocal);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setVpStatus(30);
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public int deletePromptStgData(String visionId){
		String query = " Delete From PROMPTS_STG Where VISION_ID = '"+visionId+"' AND SESSION_ID = 'SC"+visionId+"'"; 
		return getJdbcTemplate().update(query);
	}
}