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
import com.vision.vb.PlanningOucVb;
import com.vision.vb.VisionPlanningConfigurationVb;


public class PlanningOucDao extends AbstractDao<PlanningOucVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningOucVb planningOucVb = new PlanningOucVb();
				planningOucVb.setYear(rs.getString("YEAR"));
				planningOucVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				planningOucVb.setDataSource(rs.getString("DATA_SOURCE"));
				planningOucVb.setVisionOuc(rs.getString("VISION_OUC"));
				planningOucVb.setPoStatusNt(rs.getInt("PO_STATUS_NT"));
				planningOucVb.setPoStatus(rs.getInt("PO_STATUS"));
				planningOucVb.setDbStatus(rs.getInt("PO_STATUS"));
				planningOucVb.setPlanningStatusNt(rs.getInt("PLANNING_STATUS_NT"));
				planningOucVb.setPlanningStatus(rs.getInt("PLANNING_STATUS"));
				planningOucVb.setPlanningMaker(rs.getString("PLANNING_MAKER"));
				planningOucVb.setPlanningVerifier(rs.getString("PLANNING_VERIFIER"));
				planningOucVb.setPlanningDateLastModified(rs.getString("PLANNING_DATE_LAST_MODIFIED"));
				planningOucVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				planningOucVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				planningOucVb.setMaker(rs.getLong("MAKER"));
				planningOucVb.setVerifier(rs.getLong("VERIFIER"));
				planningOucVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				planningOucVb.setDateCreation(rs.getString("DATE_CREATION"));
				planningOucVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return planningOucVb;
			}
		}; 
		return mapper;
	}
	public RowMapper getReViewMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningOucVb planningOucVb = new PlanningOucVb();
				planningOucVb.setVisionOuc(rs.getString("VISION_OUC")+" - "+rs.getString("OUC_DESC"));
				return planningOucVb;
			}
		};
		return mapper;
	}	
	public RowMapper getMapperUpl(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningOucVb planningOucVb = new PlanningOucVb();
				planningOucVb.setSessionId(rs.getString("SESSION_ID"));
				planningOucVb.setYear(rs.getString("YEAR"));
				planningOucVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				planningOucVb.setDataSource(rs.getString("DATA_SOURCE"));
				planningOucVb.setVisionOuc(rs.getString("VISION_OUC"));
				planningOucVb.setPoStatusNt(rs.getInt("PO_STATUS_NT"));
				planningOucVb.setPoStatus(rs.getInt("PO_STATUS"));
				planningOucVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				planningOucVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				planningOucVb.setMaker(rs.getLong("MAKER"));
				planningOucVb.setVerifier(rs.getLong("VERIFIER"));
				planningOucVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				planningOucVb.setDateCreation(rs.getString("DATE_CREATION"));
				planningOucVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return planningOucVb;
			}
		};
		return mapper;
	}	
	public int deleteUplRecord(VisionPlanningConfigurationVb vObject){
		String query = "Delete From PLANNING_OUCS_UPL " +
			"Where YEAR = ?  And DATA_SOURCE = ? ";
		Object args[] = {vObject.getYear(), vObject.getDataSource()};
		return getJdbcTemplate().update(query,args);
	}
	public List<PlanningOucVb> getPendingRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningOucVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.VISION_OUC,TAppr.PLANNING_STATUS_NT,TAppr.PLANNING_STATUS, " + 
			"TAppr.PLANNING_MAKER,TAppr.PLANNING_VERIFIER,Format(TAppr.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED," +
			"TAppr.PO_STATUS_NT,TAppr.PO_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_OUCS_PEND TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?");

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
	public List<PlanningOucVb> getUplRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningOucVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select SESSION_ID, " +
			"YEAR, DATA_SOURCE_AT, DATA_SOURCE, VISION_OUC, PO_STATUS_NT, PO_STATUS, RECORD_INDICATOR_NT, " +
			"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
			"Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_OUCS_UPL  " + 
			"Where YEAR = ?  And DATA_SOURCE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getYear());
		objParams[1] = new String(dObj.getDataSource());
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperUpl());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public List<PlanningOucVb> getQueryResults(PlanningOucVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.VISION_OUC,TAppr.PLANNING_STATUS_NT,TAppr.PLANNING_STATUS, " + 
			"TAppr.PLANNING_MAKER,TAppr.PLANNING_VERIFIER,Format(TAppr.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED,TAppr.PO_STATUS_NT,TAppr.PO_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PLANNING_OUCS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PLANNING_OUCS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.VISION_OUC = TPend.VISION_OUC) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.VISION_OUC,TPend.PLANNING_STATUS_NT,TPend.PLANNING_STATUS, " + 
			"TPend.PLANNING_MAKER,TPend.PLANNING_VERIFIER,Format(TPend.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED,TPend.PO_STATUS_NT,TPend.PO_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PLANNING_OUCS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}
			String orderBy = " Order By YEAR, DATA_SOURCE, VISION_OUC";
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

	public List<PlanningOucVb> getQueryResultsForReview(PlanningOucVb dObj, int intStatus){

		List<PlanningOucVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.VISION_OUC,TAppr.PLANNING_STATUS_NT,TAppr.PLANNING_STATUS, " + 
			"TAppr.PLANNING_MAKER,TAppr.PLANNING_VERIFIER,Format(TAppr.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED," +
			"TAppr.PO_STATUS_NT,TAppr.PO_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_OUCS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?  And TAppr.VISION_OUC = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.VISION_OUC,TPend.PLANNING_STATUS_NT,TPend.PLANNING_STATUS, " + 
			"TPend.PLANNING_MAKER,TPend.PLANNING_VERIFIER,Format(TPend.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED," +
			"TPend.PO_STATUS_NT,TPend.PO_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_OUCS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ?  And TPend.VISION_OUC = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new String(dObj.getVisionOuc());	//[VISION_OUC]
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
	public List<PlanningOucVb> getQueryResult(PlanningOucVb dObj, int intStatus){

		List<PlanningOucVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.VISION_OUC,TAppr.PLANNING_STATUS_NT,TAppr.PLANNING_STATUS, " + 
			"TAppr.PLANNING_MAKER,TAppr.PLANNING_VERIFIER,Format(TAppr.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED," +
			"TAppr.PO_STATUS_NT,TAppr.PO_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_OUCS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.VISION_OUC,TPend.PLANNING_STATUS_NT,TPend.PLANNING_STATUS, " + 
			"TPend.PLANNING_MAKER,TPend.PLANNING_VERIFIER,Format(TPend.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED," +
			"TPend.PO_STATUS_NT,TPend.PO_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_OUCS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.DATA_SOURCE = ?");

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
	public List<PlanningOucVb> getReviewResultsFor(VisionPlanningConfigurationVb dObj, int intStatus){

		List<PlanningOucVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.VISION_OUC, (select ouc_description from ouc_codes T1 where T1.VISION_OUC = TAppr.VISION_OUC ) as OUC_DESC " +
			" From PLANNING_OUCS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.VISION_OUC, ( select ouc_description from ouc_codes T1 where T1.VISION_OUC = TPend.VISION_OUC ) as OUC_DESC " +
			" From PLANNING_OUCS_PEND TPend " + 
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
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getReViewMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getReViewMapper());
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
	protected List<PlanningOucVb> selectApprovedRecord(PlanningOucVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<PlanningOucVb> doSelectPendingRecord(PlanningOucVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "PlanningOucs";
		serviceDesc = "Planning Oucs";
		tableName = "PLANNING_OUCS";
		childTableName = "PLANNING_OUCS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(PlanningOucVb records){return records.getPoStatus();}

	@Override
	protected void setStatus(PlanningOucVb vObject,int status){vObject.setPoStatus(status);}

	@Override
	protected int doInsertionAppr(PlanningOucVb vObject){
		String query = "Insert Into PLANNING_OUCS( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, VISION_OUC, PLANNING_STATUS_NT, PLANNING_STATUS, " + 
			" PLANNING_MAKER, PLANNING_VERIFIER, PLANNING_DATE_LAST_MODIFIED, PO_STATUS_NT, PO_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, GetDate(), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getVisionOuc(), vObject.getPlanningStatusNt(), vObject.getPlanningStatus(),
			 vObject.getPlanningMaker(), vObject.getPlanningVerifier(), vObject.getPoStatusNt(),
			 vObject.getPoStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(PlanningOucVb vObject){
		vObject.setPlanningMaker(""+vObject.getMaker());
		String query = "Insert Into PLANNING_OUCS_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, VISION_OUC, PLANNING_STATUS_NT, PLANNING_STATUS, " + 
			" PLANNING_MAKER, PLANNING_VERIFIER, PLANNING_DATE_LAST_MODIFIED, PO_STATUS_NT, PO_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, GetDate(), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getVisionOuc(), vObject.getPlanningStatusNt(), vObject.getPlanningStatus(),
			 vObject.getPlanningMaker(), vObject.getPlanningVerifier(), vObject.getPoStatusNt(),
			 vObject.getPoStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectPendingRecordByPatent(VisionPlanningConfigurationVb vObject){
		String query = "Select count(1) From PLANNING_OUCS_PEND Where YEAR = ? AND DATA_SOURCE = ? AND MAKER != ?";

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getMaker()};

		return getJdbcTemplate().queryForInt(query,args);
	}	
	public int insertUplRecord1(PlanningOucVb vObject){
		String query = "Insert Into PLANNING_OUCS_UPL( " + 
		"SESSION_ID, YEAR, DATA_SOURCE_AT, DATA_SOURCE, VISION_OUC, " +
			"PLANNING_STATUS_NT, PLANNING_STATUS, " + 
			" PLANNING_MAKER, PLANNING_VERIFIER, PLANNING_DATE_LAST_MODIFIED, " +
			"PO_STATUS_NT, PO_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
 			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getSessionId(), vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getVisionOuc(), 
			 vObject.getPlanningStatusNt(), vObject.getPlanningStatus(),
			 vObject.getPlanningMaker(), vObject.getPlanningVerifier(), vObject.getPlanningDateLastModified(), 
			 vObject.getPoStatusNt(),
			 vObject.getPoStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}	
	public int insertUplRecord(PlanningOucVb vObject){
		String query = "Insert Into PLANNING_OUCS_UPL( " + 
		"SESSION_ID, YEAR, DATA_SOURCE_AT, DATA_SOURCE, VISION_OUC, " +
			"PO_STATUS_NT, PO_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getSessionId(), vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getVisionOuc(), 
			 vObject.getPoStatusNt(),
			 vObject.getPoStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPendWithDc(PlanningOucVb vObject){
		String query = "Insert Into PLANNING_OUCS_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, VISION_OUC, PLANNING_STATUS_NT, PLANNING_STATUS, " + 
			" PLANNING_MAKER, PLANNING_VERIFIER, PLANNING_DATE_LAST_MODIFIED, PO_STATUS_NT, PO_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?,  " + 
			"CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(), 
			 vObject.getVisionOuc(), vObject.getPlanningStatusNt(), vObject.getPlanningStatus(), 
			 vObject.getPlanningMaker(), vObject.getPlanningVerifier(), vObject.getPlanningDateLastModified(), vObject.getPoStatusNt(), 
			 vObject.getPoStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(PlanningOucVb vObject){
		String query = "Update PLANNING_OUCS Set " + 
		"DATA_SOURCE_AT = ?, PLANNING_STATUS_NT = ?, PLANNING_STATUS = ?, PLANNING_MAKER = ?, " + 
		" PLANNING_VERIFIER = ?, PLANNING_DATE_LAST_MODIFIED = CONVERT(datetime, ?, 103), PO_STATUS_NT = ?, " + 
		" PO_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? " +
		" And VISION_OUC = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getPlanningStatusNt(), vObject.getPlanningStatus(),
		 vObject.getPlanningMaker(), vObject.getPlanningVerifier(), vObject.getPlanningDateLastModified(),
		 vObject.getPoStatusNt(), vObject.getPoStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource(), 
		vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(PlanningOucVb vObject){
		String query = "Update PLANNING_OUCS_PEND Set " + 
		"DATA_SOURCE_AT = ?, PLANNING_STATUS_NT = ?, PLANNING_STATUS = ?, PLANNING_MAKER = ?," + 
		"PLANNING_VERIFIER = ?, PLANNING_DATE_LAST_MODIFIED = CONVERT(datetime, ?, 103), PO_STATUS_NT = ?," + 
		"PO_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?," + 
		"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? " +
		" And VISION_OUC = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getPlanningStatusNt(), vObject.getPlanningStatus(),  
		vObject.getPlanningMaker(), vObject.getPlanningVerifier(), vObject.getPlanningDateLastModified(),  
		vObject.getPoStatusNt(), vObject.getPoStatus(), vObject.getRecordIndicatorNt(), 
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource(), 
		vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(PlanningOucVb vObject){
		String query = "Delete From PLANNING_OUCS Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"VISION_OUC = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteApprByParent(VisionPlanningConfigurationVb vObject){
		String query = "Delete From PLANNING_OUCS Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(PlanningOucVb vObject){
		String query = "Delete From PLANNING_OUCS_PEND Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"VISION_OUC = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getVisionOuc()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(PlanningOucVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " VISION_OUC:" + vObject.getVisionOuc();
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
	protected String getAuditString(PlanningOucVb vObject)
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

			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPlanningStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPlanningStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getPlanningMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getPlanningVerifier());
			strAudit.append("!|#");
			if(vObject.getPlanningDateLastModified() != null)
				strAudit.append(vObject.getPlanningDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPoStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPoStatus());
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
	public List<PlanningOucVb> getApproveRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningOucVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.VISION_OUC,TAppr.PLANNING_STATUS_NT,TAppr.PLANNING_STATUS, " + 
			"TAppr.PLANNING_MAKER,TAppr.PLANNING_VERIFIER,Format(TAppr.PLANNING_DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED,TAppr.PO_STATUS_NT,TAppr.PO_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') " +
			"DATE_CREATION From PLANNING_OUCS TAppr WHERE TAppr.YEAR = ? AND TAppr.DATA_SOURCE = ? ");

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
	protected ExceptionCode doInsertRecordForNonTrans(PlanningOucVb vObject) throws RuntimeCustomException{
		List<PlanningOucVb> collTemp = null;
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
		// If record already exists in the approved table, reject the addition
/*		if (collTemp.size() > 0 ){
			int staticDeletionFlag = getStatus(collTemp.get(0));
			if (staticDeletionFlag == Constants.PASSIVATE){
				logger.info("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			else
			{
				logger.info("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}*/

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
			//PlanningOucVb vObjectLocal = collTemp.get(0);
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
	public ExceptionCode doApproveRecord(PlanningOucVb vObject, boolean staticDelete) throws RuntimeCustomException {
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