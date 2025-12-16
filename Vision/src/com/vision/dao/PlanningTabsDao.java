package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;


import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.VisionPlanningConfigurationVb;


public class PlanningTabsDao extends AbstractDao<PlanningTabsVb>{
	public List<PlanningTabsVb> getPendingRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningTabsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.CAPTION,TAppr.PLANNING_TEMPLATE_NT,TAppr.PLANNING_TEMPLATE, " + 
			"TAppr.PLANNING_BAL_TYPE_NT,TAppr.PLANNING_BAL_TYPE,TAppr.INT_RATE_FLAG,TAppr.POOL_RATE_FLAG, " + 
			"TAppr.SPREAD_FLAG,TAppr.OUC_TYPES,TAppr.PT_STATUS_NT,TAppr.PT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
			" From PLANNING_TABS_PEND TAppr where TAppr.Year = ? and TAppr.DATA_SOURCE = ? ");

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
	public List<PlanningTabsVb> getUplRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningTabsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.CAPTION,TAppr.PLANNING_TEMPLATE_NT,TAppr.PLANNING_TEMPLATE, " + 
			"TAppr.PLANNING_BAL_TYPE_NT,TAppr.PLANNING_BAL_TYPE,TAppr.INT_RATE_FLAG,TAppr.POOL_RATE_FLAG, " + 
			"TAppr.SPREAD_FLAG,TAppr.OUC_TYPES,TAppr.PT_STATUS_NT,TAppr.PT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
			" From PLANNING_TABS_UPL TAppr where TAppr.Year = ? and TAppr.DATA_SOURCE = ? ");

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
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PlanningTabsVb planningTabsVb = new PlanningTabsVb();
				planningTabsVb.setYear(rs.getString("YEAR"));
				planningTabsVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				planningTabsVb.setDataSource(rs.getString("DATA_SOURCE"));
				planningTabsVb.setTabSequence(rs.getString("TAB_SEQUENCE"));
				planningTabsVb.setCaption(rs.getString("CAPTION"));
				planningTabsVb.setTemplateNt(rs.getInt("PLANNING_TEMPLATE_NT"));
				planningTabsVb.setTemplate(rs.getInt("PLANNING_TEMPLATE"));
				planningTabsVb.setPlanningBalTypeNt(rs.getInt("PLANNING_BAL_TYPE_NT"));
				planningTabsVb.setPlanningBalType(rs.getString("PLANNING_BAL_TYPE"));
				planningTabsVb.setInterestRateFlag(rs.getString("INT_RATE_FLAG"));
				planningTabsVb.setPoolRateFlag(rs.getString("POOL_RATE_FLAG"));
				planningTabsVb.setSpreadFlag(rs.getString("SPREAD_FLAG"));
				planningTabsVb.setOucType(rs.getString("OUC_TYPES"));
				planningTabsVb.setPtStatusNt(rs.getInt("PT_STATUS_NT"));
				planningTabsVb.setPtStatus(rs.getInt("PT_STATUS"));
				planningTabsVb.setDbStatus(rs.getInt("PT_STATUS"));
				planningTabsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				planningTabsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				planningTabsVb.setMaker(rs.getInt("MAKER"));
				planningTabsVb.setVerifier(rs.getInt("VERIFIER"));
				planningTabsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				planningTabsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				planningTabsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return planningTabsVb;
			}
		};
		return mapper;
	}

	public List<PlanningTabsVb> getQueryResults(PlanningTabsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.CAPTION,TAppr.PLANNING_TEMPLATE_NT,TAppr.PLANNING_TEMPLATE, " + 
			"TAppr.PLANNING_BAL_TYPE_NT,TAppr.PLANNING_BAL_TYPE,TAppr.INT_RATE_FLAG,TAppr.POOL_RATE_FLAG, " + 
			"TAppr.SPREAD_FLAG,TAppr.OUC_TYPES,TAppr.PT_STATUS_NT,TAppr.PT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PLANNING_TABS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PLANNING_TABS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.TAB_SEQUENCE = TPend.TAB_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.CAPTION,TPend.PLANNING_TEMPLATE_NT,TPend.PLANNING_TEMPLATE, " + 
			"TPend.PLANNING_BAL_TYPE_NT,TPend.PLANNING_BAL_TYPE,TPend.INT_RATE_FLAG,TPend.POOL_RATE_FLAG, " + 
			"TPend.SPREAD_FLAG,TPend.OUC_TYPES,TPend.PT_STATUS_NT,TPend.PT_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PLANNING_TABS_PEND TPend ");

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
			if (ValidationUtil.isValid(dObj.getTabSequence()))
			{
				params.addElement(dObj.getTabSequence());
				CommonUtils.addToQuery("TAppr.TAB_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TAB_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCaption()))
			{
				params.addElement("%" + dObj.getCaption().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CAPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CAPTION) like ?", strBufPending);
			}
			if (dObj.getTemplate() != -1)
			{
				params.addElement(dObj.getTemplate());
				CommonUtils.addToQuery("TAppr.PLANNING_TEMPLATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PLANNING_TEMPLATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPlanningBalType()))
			{
				params.addElement(dObj.getPlanningBalType());
				CommonUtils.addToQuery("TAppr.PLANNING_BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PLANNING_BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestRateFlag()))
			{
				params.addElement("%" + dObj.getInterestRateFlag().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.INT_RATE_FLAG) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INT_RATE_FLAG) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPoolRateFlag()))
			{
				params.addElement("%" + dObj.getPoolRateFlag().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POOL_RATE_FLAG) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POOL_RATE_FLAG) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSpreadFlag()))
			{
				params.addElement("%" + dObj.getSpreadFlag().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SPREAD_FLAG) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SPREAD_FLAG) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucType()))
			{
				params.addElement("%" + dObj.getOucType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_TYPES) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_TYPES) like ?", strBufPending);
			}
			if (dObj.getPtStatus() != -1)
			{
				params.addElement(dObj);
				CommonUtils.addToQuery("TAppr.PT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PT_STATUS = ?", strBufPending);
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

			String orderBy = " Order By YEAR, DATA_SOURCE, TAB_SEQUENCE";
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

	public List<PlanningTabsVb> getQueryResultsForReview(PlanningTabsVb dObj, int intStatus){

		List<PlanningTabsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.CAPTION,TAppr.PLANNING_TEMPLATE_NT,TAppr.PLANNING_TEMPLATE, " + 
			"TAppr.PLANNING_BAL_TYPE_NT,TAppr.PLANNING_BAL_TYPE,TAppr.INT_RATE_FLAG,TAppr.POOL_RATE_FLAG, " + 
			"TAppr.SPREAD_FLAG,TAppr.OUC_TYPES,TAppr.PT_STATUS_NT,TAppr.PT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_TABS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.DATA_SOURCE = ?  And TAppr.TAB_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.TAB_SEQUENCE,TPend.CAPTION,TPend.PLANNING_TEMPLATE_NT,TPend.PLANNING_TEMPLATE, " + 
			"TPend.PLANNING_BAL_TYPE_NT,TPend.PLANNING_BAL_TYPE,TPend.INT_RATE_FLAG,TPend.POOL_RATE_FLAG, " + 
			"TPend.SPREAD_FLAG,TPend.OUC_TYPES,TPend.PT_STATUS_NT,TPend.PT_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PLANNING_TABS_PEND TPend " + 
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
	public List<NumSubTabVb> getReviewResultsOucTypesBalTypes(String oucType, int numTab) {
		List<NumSubTabVb> collTemp = null;
		if(oucType.endsWith(","))oucType = oucType.substring(0, oucType.length()-1);
		StringBuffer strQueryAppr = new StringBuffer("Select NUM_SUB_TAB , NUM_SUBTAB_DESCRIPTION from NUM_SUB_TAB WHERE NUM_TAB = "+numTab +
				" AND  NUM_SUB_TAB IN (").append(oucType).append(")");
		try{
			if(oucType == null || oucType.isEmpty()){
				return new ArrayList<NumSubTabVb>();
			}else{
				logger.info("Executing pending query");
				ResultSetExtractor mapper =  new ResultSetExtractor(){
					List<NumSubTabVb> lResult= new ArrayList<NumSubTabVb>(); 
					public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
						while(rs.next()){
							NumSubTabVb lnumsubTab = new NumSubTabVb();
							lnumsubTab.setNumSubTab(rs.getInt("NUM_SUB_TAB"));
							lnumsubTab.setDescription(rs.getString("NUM_SUBTAB_DESCRIPTION"));
							lResult.add(lnumsubTab);
						}
						return lResult;
					}
				};
				collTemp = (List<NumSubTabVb>) getJdbcTemplate().query(strQueryAppr.toString(),mapper);
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}

	@Override
	protected List<PlanningTabsVb> selectApprovedRecord(PlanningTabsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<PlanningTabsVb> doSelectPendingRecord(PlanningTabsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "PlanningTabs";
		serviceDesc = "Planning Tabs";
		tableName = "PLANNING_TABS";
		childTableName = "PLANNING_TABS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(PlanningTabsVb records){return records.getPtStatus();}

	@Override
	protected void setStatus(PlanningTabsVb vObject,int status){vObject.setPtStatus(status);}

	@Override
	protected int doInsertionAppr(PlanningTabsVb vObject){
		String query = "Insert Into PLANNING_TABS( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, CAPTION, PLANNING_TEMPLATE_NT, PLANNING_TEMPLATE, " + 
			" PLANNING_BAL_TYPE_NT, PLANNING_BAL_TYPE, INT_RATE_FLAG, POOL_RATE_FLAG, SPREAD_FLAG, " + 
			" OUC_TYPES, PT_STATUS_NT, PT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getTabSequence(), vObject.getCaption(), vObject.getTemplateNt(),
			 vObject.getTemplate(), vObject.getPlanningBalTypeNt(), vObject.getPlanningBalType(),
			 vObject.getInterestRateFlag(), vObject.getPoolRateFlag(), vObject.getSpreadFlag(), vObject.getOucType(),
			 vObject.getPtStatusNt(), vObject.getPtStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(PlanningTabsVb vObject){
		String query = "Insert Into PLANNING_TABS_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, CAPTION, PLANNING_TEMPLATE_NT, PLANNING_TEMPLATE, " + 
			" PLANNING_BAL_TYPE_NT, PLANNING_BAL_TYPE, INT_RATE_FLAG, POOL_RATE_FLAG, SPREAD_FLAG, " + 
			" OUC_TYPES, PT_STATUS_NT, PT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getTabSequence(), vObject.getCaption(), vObject.getTemplateNt(),
			 vObject.getTemplate(), vObject.getPlanningBalTypeNt(), vObject.getPlanningBalType(),
			 vObject.getInterestRateFlag(), vObject.getPoolRateFlag(), vObject.getSpreadFlag(), vObject.getOucType(),
			 vObject.getPtStatusNt(), vObject.getPtStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(VisionPlanningConfigurationVb vObject){
		String query = "Delete From PLANNING_TABS_UPL " +
			"Where YEAR = ?  And DATA_SOURCE = ? ";
		Object args[] = {vObject.getYear(), vObject.getDataSource()};
		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(PlanningTabsVb vObject){
		String query = "Insert Into PLANNING_TABS_UPL( " + 
		"SESSION_ID, YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, CAPTION, PLANNING_TEMPLATE_NT, PLANNING_TEMPLATE, " + 
			" PLANNING_BAL_TYPE_NT, PLANNING_BAL_TYPE, INT_RATE_FLAG, POOL_RATE_FLAG, SPREAD_FLAG, " + 
			" OUC_TYPES, PT_STATUS_NT, PT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getSessionId(), vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getTabSequence(), vObject.getCaption(), vObject.getTemplateNt(),
			 vObject.getTemplate(), vObject.getPlanningBalTypeNt(), vObject.getPlanningBalType(),
			 vObject.getInterestRateFlag(), vObject.getPoolRateFlag(), vObject.getSpreadFlag(), vObject.getOucType(),
			 vObject.getPtStatusNt(), vObject.getPtStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectPendingRecordByPatent(VisionPlanningConfigurationVb vObject){
		String query = "Select COUNT(1) From PLANNING_TABS_PEND Where YEAR = ? AND DATA_SOURCE = ? AND MAKER != ? ";

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getMaker()};

		return getJdbcTemplate().queryForInt(query,args);
	}	
	@Override
	protected int doInsertionPendWithDc(PlanningTabsVb vObject){
		String query = "Insert Into PLANNING_TABS_PEND( " + 
		"YEAR, DATA_SOURCE_AT, DATA_SOURCE, TAB_SEQUENCE, CAPTION, PLANNING_TEMPLATE_NT, PLANNING_TEMPLATE, " + 
			" PLANNING_BAL_TYPE_NT, PLANNING_BAL_TYPE, INT_RATE_FLAG, POOL_RATE_FLAG, SPREAD_FLAG, " + 
			" OUC_TYPES, PT_STATUS_NT, PT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getDataSourceAt(), vObject.getDataSource(), 
			 vObject.getTabSequence(), vObject.getCaption(), vObject.getTemplateNt(), 
			 vObject.getTemplate(), vObject.getPlanningBalTypeNt(), vObject.getPlanningBalType(), 
			 vObject.getInterestRateFlag(), vObject.getPoolRateFlag(), vObject.getSpreadFlag(), vObject.getOucType(), 
			 vObject.getPtStatusNt(), vObject.getPtStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(PlanningTabsVb vObject){
		String query = "Update PLANNING_TABS Set " + 
		"DATA_SOURCE_AT = ?, CAPTION = ?, PLANNING_TEMPLATE_NT = ?, PLANNING_TEMPLATE = ?, " + 
		" PLANNING_BAL_TYPE_NT = ?, PLANNING_BAL_TYPE = ?, INT_RATE_FLAG = ?, POOL_RATE_FLAG = ?, " + 
		" SPREAD_FLAG = ?, OUC_TYPES = ?, PT_STATUS_NT = ?, PT_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? " +
		" And TAB_SEQUENCE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getCaption(), vObject.getTemplateNt(),
		 vObject.getTemplate(), vObject.getPlanningBalTypeNt(), vObject.getPlanningBalType(),
		 vObject.getInterestRateFlag(), vObject.getPoolRateFlag(), vObject.getSpreadFlag(), vObject.getOucType(),
		 vObject.getPtStatusNt(), vObject.getPtStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource(), 
		vObject.getTabSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(PlanningTabsVb vObject){
		String query = "Update PLANNING_TABS_PEND Set " + 
		"DATA_SOURCE_AT = ?, CAPTION = ?, PLANNING_TEMPLATE_NT = ?, PLANNING_TEMPLATE = ?," + 
		"PLANNING_BAL_TYPE_NT = ?, PLANNING_BAL_TYPE = ?, INT_RATE_FLAG = ?, POOL_RATE_FLAG = ?," + 
		"SPREAD_FLAG = ?, OUC_TYPES = ?, PT_STATUS_NT = ?, PT_STATUS = ?, RECORD_INDICATOR_NT = ?," + 
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And DATA_SOURCE = ? " +
		" And TAB_SEQUENCE = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getCaption(), vObject.getTemplateNt(), 
		vObject.getTemplate(), vObject.getPlanningBalTypeNt(), vObject.getPlanningBalType(),  
		vObject.getInterestRateFlag(), vObject.getPoolRateFlag(), vObject.getSpreadFlag(), vObject.getOucType(),  
		vObject.getPtStatusNt(), vObject.getPtStatus(), vObject.getRecordIndicatorNt(), 
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getDataSource(), 
		vObject.getTabSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(PlanningTabsVb vObject){
		String query = "Delete From PLANNING_TABS Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"TAB_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getTabSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(PlanningTabsVb vObject){
		String query = "Delete From PLANNING_TABS_PEND Where " + 
		"YEAR = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"TAB_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getTabSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(PlanningTabsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " TAB_SEQUENCE:" + vObject.getTabSequence();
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
	protected String getAuditString(PlanningTabsVb vObject)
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
			if(vObject.getCaption() != null)
				strAudit.append(vObject.getCaption().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getTemplateNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getTemplate());
			strAudit.append("!|#");
			strAudit.append(vObject.getPlanningBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPlanningBalType());
			strAudit.append("!|#");
			if(vObject.getInterestRateFlag() != null)
				strAudit.append(vObject.getInterestRateFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPoolRateFlag() != null)
				strAudit.append(vObject.getPoolRateFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSpreadFlag() != null)
				strAudit.append(vObject.getSpreadFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucType() != null)
				strAudit.append(vObject.getOucType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPtStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPtStatus());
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
	public List<PlanningTabsVb> getApproveRecordsByParent(VisionPlanningConfigurationVb dObj){

		List<PlanningTabsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.YEAR,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.TAB_SEQUENCE,TAppr.CAPTION,TAppr.PLANNING_TEMPLATE_NT,TAppr.PLANNING_TEMPLATE, " + 
			"TAppr.PLANNING_BAL_TYPE_NT,TAppr.PLANNING_BAL_TYPE,TAppr.INT_RATE_FLAG,TAppr.POOL_RATE_FLAG, " + 
			"TAppr.SPREAD_FLAG,TAppr.OUC_TYPES,TAppr.PT_STATUS_NT,TAppr.PT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
			" From PLANNING_TABS TAppr where TAppr.Year = ? and TAppr.DATA_SOURCE = ? ");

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
}