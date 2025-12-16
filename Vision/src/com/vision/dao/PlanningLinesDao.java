package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.PlanningLinesVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.VisionPlanningConfigurationVb;
 

public class PlanningLinesDao extends AbstractDao<PlanningLinesVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningLinesVb planningLinesVb = new PlanningLinesVb();
				planningLinesVb.setYear(rs.getString("YEAR"));
				planningLinesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				planningLinesVb.setDataSource(rs.getString("DATA_SOURCE"));
				planningLinesVb.setTabSequence(rs.getString("TAB_SEQUENCE"));
				planningLinesVb.setMrlAttributeLevel(rs.getString("MRL_ATTRIBUTE_LEVEL"));
				planningLinesVb.setMrlAttribute(rs.getString("MRL_ATTRIBUTE"));
				planningLinesVb.setPlStatusNt(rs.getInt("PL_STATUS_NT"));
				planningLinesVb.setPlStatus(rs.getInt("PL_STATUS"));
				planningLinesVb.setDbStatus(rs.getInt("PL_STATUS"));
				planningLinesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				planningLinesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				planningLinesVb.setMaker(rs.getLong("MAKER"));
				planningLinesVb.setVerifier(rs.getLong("VERIFIER"));
				planningLinesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				planningLinesVb.setDateCreation(rs.getString("DATE_CREATION"));
				planningLinesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return planningLinesVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperReview(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningLinesVb planningLinesVb = new PlanningLinesVb();
				planningLinesVb.setMrlAttribute(rs.getString("MRL_ATTRIBUTE") +" - "+rs.getString("DESCRIPTION"));
				return planningLinesVb;
			}
		};
		return mapper;
	}	
	public List<PlanningLinesVb> getPendingRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT,TAppr.PL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_PEND TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource()); //[DATA_SOURCE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public List<PlanningLinesVb> getApproveRecordsByTabs(PlanningLinesVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT,TAppr.PL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ? And TAppr.TAB_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource()); //[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getTabSequence());		
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public List<PlanningLinesVb> getPendingRecordsByTabs(PlanningLinesVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT,TAppr.PL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_PEND TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ? And TAppr.TAB_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource()); //[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getTabSequence());		
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public List<PlanningLinesVb> getUplRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT,TAppr.PL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_UPL TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource()); //[DATA_SOURCE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningLinesVb planningLinesVb = new PlanningLinesVb();
				return planningLinesVb;
			}
		};
		return mapper;
	}

	public List<PlanningLinesVb> getQueryResults(PlanningLinesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT,TAppr.PL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PLANNING_LINES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PLANNING_LINES_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.TAB_SEQUENCE = TPend.TAB_SEQUENCE " + 
			"And TAppr.MRL_ATTRIBUTE = TPend.MRL_ATTRIBUTE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE, " + 
			"TPend.PL_STATUS_NT,TPend.PL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PLANNING_LINES_PEND TPend ");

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
			if (ValidationUtil.isValid(dObj.getTabSequence()))
			{
				params.addElement(dObj.getTabSequence());
				CommonUtils.addToQuery("TAppr.TAB_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TAB_SEQUENCE = ?", strBufPending);
			}
/*			if (ValidationUtil.isValid(dObj.getMrlAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getMrlAttributeLevel()))
			{
				params.addElement(dObj.getMrlAttributeLevel());
				CommonUtils.addToQuery("TAppr.MRL_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute()))
			{
				params.addElement("%" + dObj.getMrlAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE) like ?", strBufPending);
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
			}*/
			params.addElement(3);
			CommonUtils.addToQuery("TAppr.RECORD_INDICATOR != ?", strBufApprove);
			CommonUtils.addToQuery("TPend.RECORD_INDICATOR != ?", strBufPending);		
			String orderBy = " Order By YEAR, DATA_SOURCE, TAB_SEQUENCE, MRL_ATTRIBUTE";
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

	public List<PlanningLinesVb> getQueryResultsForReview(PlanningLinesVb dObj, int intStatus){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR, TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE, TAppr.TAB_SEQUENCE, TAppr.MRL_ATTRIBUTE_LEVEL, TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT, TAppr.PL_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?  And TAppr.TAB_SEQUENCE = ?  And TAppr.MRL_ATTRIBUTE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE, " + 
			"TPend.PL_STATUS_NT,TPend.PL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ?  And TPend.TAB_SEQUENCE = ?  And TPend.MRL_ATTRIBUTE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getTabSequence());	//[TAB_SEQUENCE]
		objParams[3] = new String(dObj.getMrlAttribute());	//[MRL_ATTRIBUTE]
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
	public List<PlanningLinesVb> getQueryResultsByParent(PlanningLinesVb dObj, int intStatus){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR, TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE, TAppr.TAB_SEQUENCE, TAppr.MRL_ATTRIBUTE_LEVEL, TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT, TAppr.PL_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?  And TAppr.TAB_SEQUENCE = ?");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE, " + 
			"TPend.PL_STATUS_NT,TPend.PL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ?  And TPend.TAB_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getTabSequence());	//[TAB_SEQUENCE]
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
	public List<PlanningLinesVb> getPendingResults(PlanningLinesVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE, " + 
			"TPend.PL_STATUS_NT,TPend.PL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ?  And TPend.TAB_SEQUENCE = ? And TPend.MRL_ATTRIBUTE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getTabSequence());	//[TAB_SEQUENCE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public List<PlanningLinesVb> getPendingByParentResults(PlanningLinesVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.MRL_ATTRIBUTE_LEVEL,TPend.MRL_ATTRIBUTE, " + 
			"TPend.PL_STATUS_NT,TPend.PL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_LINES_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ? and TAB_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new String(dObj.getTabSequence());	//[DATA_SOURCE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public List<PlanningLinesVb> getReviewResults(PlanningTabsVb dObj, int intStatus){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("select TAppr.MRL_ATTRIBUTE, " +
				"(CASE WHEN MRL_ATTRIBUTE_LEVEL=0 THEN (SELECT MRL_DESCRIPTION FROM MRL_LINES ML WHERE ML.MRL_LINE=TAppr.MRL_ATTRIBUTE) "+
				"ELSE  (SELECT MRL_ATTRIBUTE_DESCRIPTION FROM MRL_ATTRIBUTES MA WHERE MA.MRL_ATTRIBUTE=TAppr.MRL_ATTRIBUTE " +
				"AND MA.MRL_ATTRIBUTE_LEVEL = TAppr.MRL_ATTRIBUTE_LEVEL) END) AS Description "+
				"from PLANNING_LINES TAppr " + 
				"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?  And TAppr.TAB_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("select TPend.MRL_ATTRIBUTE, " +
				"(CASE WHEN MRL_ATTRIBUTE_LEVEL=0 THEN (SELECT MRL_DESCRIPTION FROM MRL_LINES ML WHERE ML.MRL_LINE=TPend.MRL_ATTRIBUTE) "+
				"ELSE  (SELECT MRL_ATTRIBUTE_DESCRIPTION FROM MRL_ATTRIBUTES MA WHERE MA.MRL_ATTRIBUTE=TPend.MRL_ATTRIBUTE " +
				"AND MA.MRL_ATTRIBUTE_LEVEL = TPend.MRL_ATTRIBUTE_LEVEL) END) AS Description "+
				"from PLANNING_LINES_PEND TPend " +
				"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ?  And TPend.TAB_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getTabSequence());	//[TAB_SEQUENCE]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperReview());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperReview());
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
	@Override
	protected List<PlanningLinesVb> selectApprovedRecord(PlanningLinesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<PlanningLinesVb> doSelectPendingRecord(PlanningLinesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "PlanningLines";
		serviceDesc = "Planning Lines";
		tableName = "PLANNING_LINES";
		childTableName = "PLANNING_LINES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(PlanningLinesVb records){return records.getPlStatus();}

	@Override
	protected void setStatus(PlanningLinesVb vObject,int status){vObject.setPlStatus(status);}

	@Override
	protected int doInsertionAppr(PlanningLinesVb vObject){
		String query = "Insert Into PLANNING_LINES( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, " + 
			" PL_STATUS_NT, PL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getTabSequence(), vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(),
			 vObject.getPlStatusNt(), vObject.getPlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(PlanningLinesVb vObject){
		String query = "Insert Into PLANNING_LINES_UPL( " + 
		"SESSION_ID, YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, " + 
			" PL_STATUS_NT, PL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getSessionId(), vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getTabSequence(), vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(),
			 vObject.getPlStatusNt(), vObject.getPlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}	
	public int selectPendingRecordByPatent(VisionPlanningConfigurationVb vObject){
		String query = "Select count(1) From PLANNING_LINES_PEND Where YEAR = ? AND DATA_SOURCE = ? AND MAKER != ?";

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getMaker()};

		return getJdbcTemplate().queryForInt(query,args);
	}
	@Override
	protected int doInsertionPend(PlanningLinesVb vObject){
		String query = "Insert Into PLANNING_LINES_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, " + 
			" PL_STATUS_NT, PL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getTabSequence(), vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(),
			 vObject.getPlStatusNt(), vObject.getPlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(PlanningLinesVb vObject){
		String query = "Insert Into PLANNING_LINES_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, MRL_ATTRIBUTE_LEVEL, MRL_ATTRIBUTE, " + 
			" PL_STATUS_NT, PL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"GetDate())";
			//"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(), 
			 vObject.getTabSequence(), vObject.getMrlAttributeLevel(), vObject.getMrlAttribute(), 
			 vObject.getPlStatusNt(), vObject.getPlStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()}; 
			 //vObject.getDateCreation()

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(PlanningLinesVb vObject){
		String query = "Update PLANNING_LINES Set " + 
		"DATA_SOURCE_AT = ?, MRL_ATTRIBUTE_LEVEL = ?, PL_STATUS_NT = ?, PL_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? " +
		" And TAB_SEQUENCE = ? " +
		" And MRL_ATTRIBUTE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getMrlAttributeLevel(), vObject.getPlStatusNt(),
		 vObject.getPlStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource(), 
		vObject.getTabSequence(), 
		vObject.getMrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(PlanningLinesVb vObject){
		String query = "Update PLANNING_LINES_PEND Set " + 
		"DATA_SOURCE_AT = ?, MRL_ATTRIBUTE_LEVEL = ?, PL_STATUS_NT = ?, PL_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? " +
		" And TAB_SEQUENCE = ? " +
		" And MRL_ATTRIBUTE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getMrlAttributeLevel(), vObject.getPlStatusNt(),  
		vObject.getPlStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource(), 
		vObject.getTabSequence(), 
		vObject.getMrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(PlanningLinesVb vObject){
		String query = "Delete From PLANNING_LINES Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"TAB_SEQUENCE = ? AND " + 
		"MRL_ATTRIBUTE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getTabSequence(), 
			 vObject.getMrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteApprByParent(VisionPlanningConfigurationVb vObject, String tabSequence){
		String query = "Delete From PLANNING_LINES Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"TAB_SEQUENCE = ? ";

		Object args[] = {vObject.getYear(), vObject.getDataSource(), tabSequence};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(PlanningLinesVb vObject){
		String query = "Delete From PLANNING_LINES_PEND Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"TAB_SEQUENCE = ? AND " + 
		"MRL_ATTRIBUTE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getTabSequence(), 
			 vObject.getMrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(VisionPlanningConfigurationVb vObject){
		String query = "Delete From PLANNING_LINES_UPL " +
			"Where YEAR = ?  And DATA_SOURCE = ? ";
		Object args[] = {vObject.getYear(), vObject.getDataSource()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(PlanningLinesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " TAB_SEQUENCE:" + vObject.getTabSequence();
			strErrMsg =  strErrMsg + " MRL_ATTRIBUTE:" + vObject.getMrlAttribute();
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
	protected String getAuditString(PlanningLinesVb vObject)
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

			strAudit.append(vObject.getTabSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getMrlAttribute() != null)
				strAudit.append(vObject.getMrlAttribute().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPlStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPlStatus());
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
	public List<PlanningLinesVb> getApproveRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningLinesVb> collTemp = null;
		final int intKeyFieldsCount = 2; 
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.MRL_ATTRIBUTE_LEVEL,TAppr.MRL_ATTRIBUTE, " + 
			"TAppr.PL_STATUS_NT,TAppr.PL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') " +
			"DATE_CREATION From PLANNING_LINES TAppr where TAppr.YEAR = ? and TAppr.DATA_SOURCE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getYear());
		objParams[1] = new String(dObj.getDataSource());
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	@Override 
	protected ExceptionCode doInsertRecordForNonTrans(PlanningLinesVb vObject) throws RuntimeCustomException{
		List<PlanningLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Add";
		strErrorDesc  = "";
		strCurrentOperation = "Add";
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0){
			//PlanningLinesVb vObjectLocal = collTemp.get(0);
			//Do nothing bcoz record already exists. 
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			return exceptionCode;
		}else{
			// Try inserting the record
			vObject.setVerifier(0);
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}
	}
	public ExceptionCode doApproveRecord(PlanningLinesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			// Write the contents of the Pending table record to the Approved table
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(getIntCurrentUserId());
			retVal = doInsertionAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = deletePendingRecord(vObject);
			// Set the internal status to Approved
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
}