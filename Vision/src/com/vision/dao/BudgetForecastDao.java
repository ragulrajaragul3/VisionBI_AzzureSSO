package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.BudgetForecastVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.VisionPlanningConfigurationVb;
import com.vision.vb.VisionPlanningDataEntryVb;



public class BudgetForecastDao extends AbstractDao<BudgetForecastVb>{
	@Override
	protected void setServiceDefaults(){
		serviceName = "VisionPlanning";
		serviceDesc = "Vision Planning";
		tableName = "PROMPTS_STG";
		childTableName = "PROMPTS_STG";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<PromptIdsVb> getOucOrder(){
		String query = new String("Select SORT_STRING FROM PROMPT_IDS WHERE PROMPT_ID = 'PR015'");
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PromptIdsVb promptIdsVb = new PromptIdsVb();
				promptIdsVb.setSortStr(rs.getString("SORT_STRING"));
				return promptIdsVb;
			}
		};
		return getJdbcTemplate().query(query, mapper);
	}
	public List<BudgetForecastVb> getDataForTree(BudgetForecastVb budgetForecastVb, String orderBy){
		setServiceDefaults();
		String query = new String("Select VISION_ID, SESSION_ID, PROMPT_ID, FIELD_1, FIELD_2" +
					", FIELD_3, FIELD_4, OUC_STATUS, MAKER, VERIFIER FROM PROMPTS_STG where VISION_ID = ? AND SESSION_ID = ? "+orderBy);
		try
		{ 
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					BudgetForecastVb budgetForecastVb = new BudgetForecastVb();
					budgetForecastVb.setField1(rs.getString("FIELD_1"));
					budgetForecastVb.setField2(rs.getString("FIELD_2"));
					budgetForecastVb.setField3(rs.getString("FIELD_3"));
					budgetForecastVb.setField4(rs.getString("FIELD_4"));
					budgetForecastVb.setMaker(rs.getLong("MAKER"));
					budgetForecastVb.setVerifier(rs.getLong("VERIFIER"));
					return budgetForecastVb;
				}
			};
			Object params[] = {intCurrentUserId, "SC"+intCurrentUserId};
			return getJdbcTemplate().query(query, params, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public List<BudgetForecastVb> getBudgetForecastTree(BudgetForecastVb budgetForecastVb){
		setServiceDefaults();
		String query = new String("Select T1.VISION_ID, T1.SESSION_ID, T1.PROMPT_ID, T1.FIELD_1, T1.FIELD_2, T1.FIELD_3, T1.FIELD_4,"+ 
						"(Select PLANNING_STATUS FROM PLANNING_OUCS WHERE VISION_OUC = T1.FIELD_1 AND YEAR = "+budgetForecastVb.getPlanYear()+" " +
						"AND DATA_SOURCE = '"+budgetForecastVb.getPlanDataSource()+"') OUC_STATUS1, T1.MAKER, T1.VERIFIER,Format(T1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED "+
						" FROM PROMPTS_STG T1"+
						" WHERE T1.VISION_ID = ? AND T1.SESSION_ID = ?");
		try
		{ 
			Object params[] = { intCurrentUserId,  "SC"+intCurrentUserId};
			return getJdbcTemplate().query(query, params, getMapper());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public int countOfNonMakersRecords(BudgetForecastVb vObject){
		String query = 	"Select COUNT(*) From PROMPTS_STG "+
		"Where VISION_ID = ? AND SESSION_ID = ? AND MAKER != ? ";

		Object args[] = {vObject.getVisionId(), vObject.getSessionId(), vObject.getMaker()};

		return getJdbcTemplate().queryForInt(query,args);
	}
	public List<VisionPlanningDataEntryVb> getPlanningStgData(VisionPlanningDataEntryVb vObject, boolean computBalTypes){
		StringBuffer strQueryWithOutPeriods = new StringBuffer("Select T1.SESSION_ID, T1.PLANNING_YEAR, T1.PLANNING_DATA_SOURCE, T1.VISION_OUC, " +
				"T1.TAB_ID, T1.SORT_FIELD, T1.TEMPLATE_ID, " +
				"T1.CALC_TYPE, T1.CALC_FORMULA, " +
				"T1.MRL_LINE, CASE WHEN (Select MRL_LINE FROM MRL_LINES T2 WHERE T1.MRL_LINE = T2.MRL_LINE ) = T1.MRL_LINE "+
				" THEN (Select MRL_SHORT_DESC FROM MRL_LINES T4 WHERE T4.MRL_LINE = T1.MRL_LINE) "+
				" ELSE ISNULL((Select MRL_ATTRIBUTE_SHORT_DESC FROM MRL_ATTRIBUTES T3 WHERE T3.MRL_ATTRIBUTE = T1.MRL_LINE),'NA') END MRL_DESC," +
				"T1.PRODUCT, (Select PRODUCT_SHORT_DESC FROM PRODUCT_CODES T2 WHERE T1.PRODUCT = T2.PRODUCT) PRODUCT_DESC, " +
				"T1.VISION_SBU, (Select ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB T2 WHERE T2.ALPHA_TAB = T1.VISION_SBU_AT AND T1.VISION_SBU =T2.ALPHA_SUB_TAB) SBU_DESC, " +
				"T1.ACCOUNT_OFFICER, T1.PERIOD, T1.MRL_TYPE, T1.EOP, T1.EOP_FLAG, T1.AVG, T1.AVG_FLAG, T1.PNL, T1.PNL_FLAG, " +
				"T1.POOL, T1.POOL_FLAG, T1.TRANS_COUNT,T1.TC_FLAG, T1.TRANS_VOL, T1.TV_FLAG, T1.CUSTOMER_RATE, T1.CUSTRATE_FLAG, " +
				"T1.POOL_RATE, T1.POOLRATE_FLAG, T1.SPREAD, T1.SPREAD_FLAG " +
//				"T1.POOL_RATE_CR, T1.POOL_RATE_DR "+
				"FROM PLANNING_STG T1 WHERE T1.PLANNING_YEAR = ? AND T1.PLANNING_DATA_SOURCE = ? " +
				"AND T1.TEMPLATE_ID = ? AND T1.TAB_ID = ? AND T1.SESSION_ID = ? AND T1.VISION_SBU = ? AND T1.ACCOUNT_OFFICER = ? " +
				"AND T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.VISION_OUC = ? ORDER BY PERIOD, SORT_FIELD");
		StringBuffer strQueryWithPeriods = new StringBuffer("Select T1.SESSION_ID, T1.PLANNING_YEAR, T1.PLANNING_DATA_SOURCE, T1.VISION_OUC, " +
				"T1.TAB_ID, T1.SORT_FIELD, T1.TEMPLATE_ID, " +
				"T1.CALC_TYPE, T1.CALC_FORMULA, " +
				"T1.MRL_LINE, CASE WHEN (Select MRL_LINE FROM MRL_LINES T2 WHERE T1.MRL_LINE = T2.MRL_LINE ) = T1.MRL_LINE "+
				" THEN (Select MRL_SHORT_DESC FROM MRL_LINES T4 WHERE T4.MRL_LINE = T1.MRL_LINE) "+
				" ELSE ISNULL((Select MRL_ATTRIBUTE_SHORT_DESC FROM MRL_ATTRIBUTES T3 WHERE T3.MRL_ATTRIBUTE = T1.MRL_LINE),'NA') END MRL_DESC," +
				"T1.PRODUCT, (Select PRODUCT_SHORT_DESC FROM PRODUCT_CODES T2 WHERE T1.PRODUCT = T2.PRODUCT) PRODUCT_DESC, " +
				"T1.VISION_SBU, (Select ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB T2 WHERE T2.ALPHA_TAB = T1.VISION_SBU_AT AND T1.VISION_SBU =T2.ALPHA_SUB_TAB) SBU_DESC, " +
				"T1.ACCOUNT_OFFICER, T1.PERIOD, T1.MRL_TYPE, " +
				"T2.NO_OF_DAYS, T1.EOP, T1.EOP_FLAG, " +
				"T1.AVG, T1.AVG_FLAG, T1.PNL, T1.PNL_FLAG, " +
				"T1.POOL, T1.POOL_FLAG, T1.TRANS_COUNT,T1.TC_FLAG, " +
				"T1.TRANS_VOL, T1.TV_FLAG, T1.CUSTOMER_RATE, T1.CUSTRATE_FLAG, " +
				"T1.POOL_RATE, T1.POOLRATE_FLAG, SPREAD, T1.SPREAD_FLAG " + 
//				"T1.POOL_RATE_CR, T1.POOL_RATE_DR "+
				"FROM PLANNING_STG T1, PERIOD_CONTROLS T2 WHERE T1.PLANNING_YEAR = ? AND T1.PLANNING_DATA_SOURCE = ? AND " +
				"SUBSTR(PERIOD,1,4) = T2.YEAR AND SUBSTR(PERIOD,5,2) = T2.MONTH " +
				"AND T1.TEMPLATE_ID = ? AND T1.TAB_ID = ? AND T1.SESSION_ID = ? AND T1.VISION_SBU = ? AND T1.ACCOUNT_OFFICER = ? " +
				"AND T1.COUNTRY = ? AND T1.LE_BOOK = ?  AND T1.VISION_OUC = ? ORDER BY PERIOD, SORT_FIELD");		
		
		try
		{
			if(vObject.getTemplateId() == 1 && computBalTypes){
				Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getTemplateId(), vObject.getTabId(),
						vObject.getSessionId(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getCountry(), vObject.getLeBook(), vObject.getVisionOuc()};
				return getJdbcTemplate().query(strQueryWithPeriods.toString(), args, getMapper2());
			}else{
				Object args[] = {vObject.getYear(), vObject.getDataSource(), vObject.getTemplateId(), vObject.getTabId(),
						vObject.getSessionId(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getCountry(), vObject.getLeBook(), vObject.getVisionOuc()};
				return getJdbcTemplate().query(strQueryWithOutPeriods.toString(), args, getMapper2());
			}
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
	public List<VisionPlanningConfigurationVb> getDistinctOfPeriod(BudgetForecastVb vObject){
		StringBuffer strQueryAppr = new StringBuffer("Select DISTINCT PERIOD FROM PLANNING_STG " +
				"WHERE PLANNING_YEAR = ? AND PLANNING_DATA_SOURCE = ? AND SESSION_ID = ? ORDER BY PERIOD");
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					VisionPlanningDataEntryVb vObj = new VisionPlanningDataEntryVb();
					vObj.setPeriod(rs.getString("PERIOD"));
					return vObj;
				}
			};
			Object[] params = {vObject.getPlanYear(),vObject.getPlanDataSource(),vObject.getSessionId()};
			return getJdbcTemplate().query(strQueryAppr.toString(), params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}
	public List<VisionPlanningConfigurationVb> getStatEndMonthsLabels(BudgetForecastVb vObject){
		StringBuffer strQueryAppr = new StringBuffer("Select DISTINCT T1.PERIOD, SUBSTR(PERIOD,1,4) AS LABEL_YEAR," +
				"SUBSTR(PERIOD,5,2) LABEL_MONTH	 FROM PLANNING_STG T1 WHERE PLANNING_YEAR = ? " +
				"AND PLANNING_DATA_SOURCE = ? AND SESSION_ID = ? ORDER BY PERIOD");
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					VisionPlanningDataEntryVb vObj = new VisionPlanningDataEntryVb();
					vObj.setLableYear(rs.getInt("label_year"));
					vObj.setLabelMonth(rs.getInt("label_Month"));
					return vObj;
				}
			};
			Object[] params = {vObject.getPlanYear(),vObject.getPlanDataSource(),vObject.getSessionId()};
			return getJdbcTemplate().query(strQueryAppr.toString(),params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}
	public List<VisionPlanningConfigurationVb> getStartYearAndEndYear(BudgetForecastVb vObject){
		StringBuffer strQueryAppr = new StringBuffer("Select START_YEAR, END_YEAR FROM VISION_PLANNING " +
				"WHERE YEAR = ? AND DATA_SOURCE = ?");
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					VisionPlanningConfigurationVb vObj = new VisionPlanningConfigurationVb();
					vObj.setStartYear(rs.getString("START_YEAR"));
					vObj.setEndYear(rs.getString("END_YEAR"));
					return vObj;
				}
			};
			Object[] params = {vObject.getPlanYear(),vObject.getPlanDataSource()};
			return getJdbcTemplate().query(strQueryAppr.toString(), params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}	
	public List<VisionPlanningDataEntryVb> getQueryForTabs(BudgetForecastVb vObject){
		StringBuffer strQueryAppr = new StringBuffer("Select DISTINCT TAB_ID, TEMPLATE_ID," +
				"EOP_FLAG, AVG_FLAG, PNL_FLAG, POOL_FLAG, TC_FLAG, TV_FLAG, CUSTRATE_FLAG, POOLRATE_FLAG, SPREAD_FLAG " +
				"FROM PLANNING_STG WHERE PLANNING_YEAR = ? AND PLANNING_DATA_SOURCE = ? " +
				"AND SESSION_ID = ? AND VISION_OUC = ? ORDER BY TAB_ID ");
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					VisionPlanningDataEntryVb vObj = new VisionPlanningDataEntryVb();
					vObj.setTabId(rs.getInt("TAB_ID"));
					vObj.setTemplateId(rs.getInt("TEMPLATE_ID"));
					vObj.setEopFlag((rs.getString("EOP_FLAG").equalsIgnoreCase("Y")) ? true : false);
					vObj.setAvgFlag(rs.getString("AVG_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setPnlFlag(rs.getString("PNL_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setPoolFlag(rs.getString("POOL_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setTransCountFlag(rs.getString("TC_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setTvFlag(rs.getString("TV_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setCustRateFlag(rs.getString("CUSTRATE_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setPoolRateFlag(rs.getString("POOLRATE_FLAG").equalsIgnoreCase("Y") ? true : false);
					vObj.setSpreadFlag(rs.getString("SPREAD_FLAG").equalsIgnoreCase("Y") ? true : false);
					return vObj;
				}
			};
			Object[] params = {vObject.getPlanYear(),vObject.getPlanDataSource(),vObject.getSessionId(), vObject.getPlanOuc()};
			return getJdbcTemplate().query(strQueryAppr.toString(), params, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
	public List<PlanningTabsVb> getTabs(BudgetForecastVb vObject){
		StringBuffer strQueryAppr = new StringBuffer("Select CAPTION, TAB_SEQUENCE FROM PLANNING_TABS WHERE YEAR = ? " +
				"AND DATA_SOURCE = ? ORDER BY TAB_SEQUENCE ");
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					PlanningTabsVb vObj = new PlanningTabsVb();
					vObj.setTabSequence(rs.getString("TAB_SEQUENCE"));
					vObj.setCaption(rs.getString("CAPTION"));
					return vObj;
				}
			};
			Object[] params = {vObject.getPlanYear(),vObject.getPlanDataSource()};
			return getJdbcTemplate().query(strQueryAppr.toString(), params, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}	
	public int validatePeriodContrlsData(int year){
		
		int count = 0;
		String strQuery = new String("Select  count(1) FROM PERIOD_CONTROLS WHERE YEAR = "+year);
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateVisionOucsData(BudgetForecastVb vObject){
		
		int count = 0;
		String strQuery = new String("Select COUNT(1) FROM PLANNING_OUCS WHERE YEAR = ? AND DATA_SOURCE =? AND VISION_OUC = ?");
		try
		{
			Object[] params = {vObject.getPlanYear(),vObject.getPlanDataSource(),vObject.getPlanOuc()};
			count = getJdbcTemplate().queryForInt(strQuery.toString(),params);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BudgetForecastVb budgetForecastVb = new BudgetForecastVb();
				budgetForecastVb.setField1(rs.getString("FIELD_1"));
				budgetForecastVb.setField2(rs.getString("FIELD_2"));
				budgetForecastVb.setField3(rs.getString("FIELD_3"));
				budgetForecastVb.setField4(rs.getString("FIELD_4"));
				budgetForecastVb.setOucStatus(rs.getString("OUC_STATUS1"));
				budgetForecastVb.setPlanningMaker(rs.getInt("MAKER"));
				budgetForecastVb.setPlanningVerifier(rs.getInt("VERIFIER"));
				budgetForecastVb.setPlanDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return budgetForecastVb;
			}
		};
		return mapper;
	}
	
	
	
	private RowMapper getMapper2(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionPlanningDataEntryVb vObj = new VisionPlanningDataEntryVb();
				vObj.setSessionId(rs.getString("SESSION_ID"));
				vObj.setYear(rs.getString("PLANNING_YEAR"));
				vObj.setDataSource(rs.getString("PLANNING_DATA_SOURCE"));
				vObj.setVisionOuc(rs.getString("VISION_OUC"));
				vObj.setTabId(rs.getInt("TAB_ID"));
				vObj.setSortField(rs.getString("SORT_FIELD"));
				vObj.setTemplateId(rs.getInt("TEMPLATE_ID"));
				vObj.setCalcType(rs.getString("CALC_TYPE"));
				if("C".equalsIgnoreCase(vObj.getCalcType())){
					vObj.setCalcType("C");
				}
				vObj.setMrlType(rs.getString("MRL_TYPE")==null?"":rs.getString("MRL_TYPE"));
				vObj.setCalcFormala(rs.getString("CALC_FORMULA")==null?"":rs.getString("CALC_FORMULA"));
				vObj.setColumnNames(rs.getString("MRL_LINE"));
				vObj.setMrlDesc(rs.getString("MRL_LINE")+" - "+rs.getString("MRL_DESC"));
				vObj.setProducts(rs.getString("PRODUCT"));
				vObj.setProductsDesc(rs.getString("PRODUCT")+" - "+rs.getString("PRODUCT_DEsc"));
				vObj.setVisionSbu(rs.getString("VISION_SBU"));
				vObj.setVisionSbuDesc(rs.getString("VISION_SBU")+" - "+rs.getString("SBU_DESC"));
				vObj.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				vObj.setPeriod(rs.getString("PERIOD"));
				if(rs.getString("EOP") != null){
					vObj.setEop(rs.getString("EOP"));
				}
				vObj.setEopFlag((rs.getString("EOP_FLAG").equalsIgnoreCase("Y")) ? true : false);
				if(rs.getString("AVG") != null){
					vObj.setAvg(rs.getString("AVG"));
				}
				vObj.setAvgFlag(rs.getString("AVG_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(rs.getString("PNL") != null){
					vObj.setPnl(rs.getString("PNL"));
				}
				vObj.setPnlFlag(rs.getString("PNL_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(rs.getString("POOL") != null){
					vObj.setPool(rs.getString("POOL"));
				}
				vObj.setPoolFlag(rs.getString("POOL_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(rs.getString("TRANS_COUNT") != null){
					vObj.setTransCount(rs.getString("TRANS_COUNT"));
				}
				vObj.setTransCountFlag(rs.getString("TC_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(rs.getString("TRANS_VOL") != null){
					vObj.setTransValume(rs.getString("TRANS_VOL"));
				}
				vObj.setTvFlag(rs.getString("TV_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(rs.getString("CUSTOMER_RATE") != null){
					vObj.setCustRate(rs.getString("CUSTOMER_RATE"));
				}
				vObj.setCustRateFlag(rs.getString("CUSTRATE_FLAG").equalsIgnoreCase("Y") ? true : false);
//				vObj.setDrPoolRate(rs.getString("POOL_RATE_DR"));
//				vObj.setCrPoolRate(rs.getString("POOL_RATE_CR"));
				vObj.setPoolRateFlag(rs.getString("POOLRATE_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(rs.getString("POOL_RATE") != null){
					vObj.setPoolRate(rs.getString("POOL_RATE"));
				}
				if(rs.getString("SPREAD") != null){
					vObj.setSpread(rs.getString("SPREAD"));
				}
				vObj.setSpreadFlag(rs.getString("SPREAD_FLAG").equalsIgnoreCase("Y") ? true : false);
				if(vObj.isCustRateFlag() || vObj.isPoolRateFlag() || vObj.isSpreadFlag())
					vObj.setNumOfDaysForMonth(rs.getInt("NO_OF_DAYS"));
				return vObj;
			}
		};
		return mapper;
	}
	
	@Override
	protected int doUpdateAppr(BudgetForecastVb vObject){
		if(vObject.getTeplateId()==3){
			String query = "Update PLANNING_STG Set EOP = ?,  AVG = ?,  PNL = ?,  "+
			"POOL = ?,  TRANS_COUNT = ?,  TRANS_VOL = ?, "+
			" CUSTOMER_RATE = ?,  SPREAD = ? Where SESSION_ID = ? AND PLANNING_YEAR = ?" +
			" AND PLANNING_DATA_SOURCE = ? AND MRL_LINE = ? " +
			"AND TAB_ID = ? AND TEMPLATE_ID = ? AND PERIOD = ? AND VISION_SBU = ? AND COUNTRY = ? " +
			"AND LE_BOOK= ? AND ACCOUNT_OFFICER = ? AND VISION_OUC = ? ";
			Object[] args = {vObject.getEop(),  vObject.getAvg(),  vObject.getPnl(),  
				vObject.getPool(),  vObject.getTcount(),  vObject.getTvolume(), 
				vObject.getCustRate(), vObject.getSpread(),  
				vObject.getSessionId(), vObject.getPlanYear(),vObject.getPlanDataSource(), 
				vObject.getMrlLine(),vObject.getTabId(), vObject.getTeplateId(),vObject.getPeriod(),vObject.getVisionSbu(),vObject.getCountry(),
				vObject.getLeBook(), vObject.getAccountOfficer(), vObject.getPlanOuc()};
			return getJdbcTemplate().update(query,args);
		}else{
			String query = "Update PLANNING_STG Set EOP = ?,  AVG = ?,  PNL = ?,  "+
			"POOL = ?, TRANS_COUNT = ?, TRANS_VOL = ?, "+
			" CUSTOMER_RATE = ?, SPREAD = ? Where SESSION_ID = ? AND PLANNING_YEAR = ?" +
			" AND PLANNING_DATA_SOURCE = ? AND MRL_LINE = ? AND PRODUCT = ? " +
			"AND TAB_ID = ? AND TEMPLATE_ID = ? AND PERIOD = ? AND VISION_SBU = ? AND COUNTRY = ? AND LE_BOOK= ? " +
			"AND ACCOUNT_OFFICER = ? AND VISION_OUC = ?  ";
			Object[] args = {vObject.getEop(), vObject.getAvg(), vObject.getPnl(),  
				vObject.getPool(),  vObject.getTcount(), vObject.getTvolume(),
				vObject.getCustRate(),  vObject.getSpread(), vObject.getSessionId(), vObject.getPlanYear(),vObject.getPlanDataSource()
				,vObject.getMrlLine(), vObject.getProduct(),vObject.getTabId(), vObject.getTeplateId(),vObject.getPeriod(),vObject.getVisionSbu(), 
				vObject.getCountry(), vObject.getLeBook(), vObject.getAccountOfficer(), vObject.getPlanOuc()};
			return getJdbcTemplate().update(query,args);
		}
	}
	private int updateVisonOucPlanStaus(BudgetForecastVb vObject){
		String query = "Update PLANNING_OUCS Set PLANNING_STATUS = ?, PLANNING_MAKER = ?, PLANNING_VERIFIER = ?, PLANNING_DATE_LAST_MODIFIED = GetDate()  Where YEAR = ?" +
		" AND DATA_SOURCE = ? AND VISION_OUC = ? ";
		Object[] args = {vObject.getPlanOucStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getPlanYear(),vObject.getPlanDataSource()
			,vObject.getPlanOuc()};
		return getJdbcTemplate().update(query,args);
	}
	private int updateForecastHeadersStaus(BudgetForecastVb vObject){ 
		String query = "update forecast_headers set PLANNING_STATUS = ?,VERIFIER = ?,DATE_LAST_MODIFIED = GetDate() where year = ? and data_source = ? and vision_ouc = ?  ";
		Object[] args = {vObject.getPlanOucStatus(), vObject.getVerifier(), vObject.getPlanYear(), vObject.getPlanDataSource() ,vObject.getPlanOuc()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(BudgetForecastVb vObject) throws RuntimeCustomException  {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isChecked())
			retVal = doUpdateAppr(vObject);
		exceptionCode = new ExceptionCode();
		exceptionCode.setErrorCode(1);
		return exceptionCode;
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode updateVisionPlanningOucStatus(BudgetForecastVb vObj) {
		ExceptionCode exceptionCode =null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Modify";
		setServiceDefaults();
		try
		{	
			vObj.setMaker(intCurrentUserId);
			retVal = updateVisonOucPlanStaus(vObj);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}			
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode updateForecastHeadersStatus(BudgetForecastVb vObj) {
		ExceptionCode exceptionCode =null;
		strErrorDesc  = "";
		retVal=1;
		strCurrentOperation = "Modify";
		setServiceDefaults();
		try
		{	
			retVal = updateForecastHeadersStaus(vObj);
			retVal = updateVisonOucPlanStaus(vObj);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(retVal);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}	
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public BudgetForecastVb callProcTopopulateData(BudgetForecastVb budgetForecastVb){
		CallableStatementCreator creator = new MyCallableStatementCreator(budgetForecastVb);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (BudgetForecastVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private BudgetForecastVb vObject = null;
		public MyCallableStatementCreator(BudgetForecastVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_PL_OUCS_HIERARCHY(?, ?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getVisionId());    //Vision Id
			cs.setString(2, vObject.getSessionId());     //Session Id
			cs.setString(3, vObject.getPlanYear());
			cs.setString(4, vObject.getPlanDataSource());
			cs.setString(5, vObject.getPromptId());
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); 	//PStatus
			cs.registerOutParameter(7, java.sql.Types.VARCHAR); 	//PErrorDes
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs) throws SQLException, DataAccessException {
            ResultSet rs = cs.executeQuery();
 	        vObject.setOucStatus(cs.getString(6));
 	        vObject.setErrorDesc(cs.getString(7));
 	        rs.close();
            return vObject;
		}
	}
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public BudgetForecastVb callProcToSaveData(BudgetForecastVb budgetForecastVb){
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
			CallableStatement cs = connection.prepareCall("{call PR_PL_SAVEPLANNINGSCHEMA(?,?,?,?,?,?,?)}");
			cs.setString(1, vObject.getSessionId());     //Vision Id
			cs.setString(2, vObject.getVisionId());     //Session Id
			cs.setString(3, vObject.getPlanYear());      //Prompt Id
			cs.setString(4, vObject.getPlanDataSource());      //Prompt Id
			cs.setString(5, vObject.getPlanOuc());      //Prompt Id
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); 	//PStatus
			cs.registerOutParameter(7, java.sql.Types.VARCHAR); 	//PErrorDes
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs) throws SQLException, DataAccessException {
            ResultSet rs = cs.executeQuery();
 	        vObject.setOucStatus(cs.getString(6));
 	        vObject.setErrorDesc(cs.getString(7));
 	        rs.close();
            return vObject;
		}
	}	
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public BudgetForecastVb callProcToLoadData(BudgetForecastVb budgetForecastVb){
		CallableStatementCreator creator = new MyCallableStatementCreator2(budgetForecastVb);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (BudgetForecastVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator2 implements CallableStatementCreator,CallableStatementCallback  {
		private BudgetForecastVb vObject = null;
		public MyCallableStatementCreator2(BudgetForecastVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_PL_LoadPlanningSchema(?,?,?,?,?,?,?,?,?,?,?,?)}");
			cs.setString(1, vObject.getVisionId());     //Vision Id
			cs.setString(2, vObject.getSessionId());     //Session Id
			cs.setString(3, vObject.getPlanYear());      //Prompt Id
			cs.setString(4, vObject.getPlanDataSource());      //Prompt Id
			cs.setString(5, vObject.getPlanOuc());      //Prompt Id
			cs.setString(6, vObject.getVisionSbu());      //Prompt Id
			cs.setString(7, vObject.getCountry());      //Prompt Id
			cs.setString(8, vObject.getLeBook());
			cs.setString(9, vObject.getAccountOfficer());
			cs.setString(10, null);
			cs.registerOutParameter(11, java.sql.Types.VARCHAR); 	//PStatus
			cs.registerOutParameter(12, java.sql.Types.VARCHAR); 	//PErrorDes
			return cs;
		}
		public Object doInCallableStatement(CallableStatement cs) throws SQLException, DataAccessException {
            ResultSet rs = cs.executeQuery();
 	        vObject.setProcStatus(cs.getString(11));
 	        vObject.setErrorDesc(cs.getString(12));
 	        rs.close();
            return vObject;
		}
	}
	public List<BudgetForecastVb> getMakerVerfierStatusDateLostModified(BudgetForecastVb dObj){

		List<BudgetForecastVb> collTemp = null;
		String strQueryAppr = new String("Select PLANNING_STATUS, PLANNING_MAKER, PLANNING_VERIFIER ," +
		"Format(PLANNING_DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') PLANNING_DATE_LAST_MODIFIED " +
		"FROM PLANNING_OUCS WHERE YEAR = ?  AND DATA_SOURCE = ? AND VISION_OUC = ? ");
		Object objParams[] ={ dObj.getPlanYear(), dObj.getPlanDataSource(), dObj.getPlanOuc()};
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					BudgetForecastVb budgetForecastVb = new BudgetForecastVb();
					budgetForecastVb.setPlanOucStatus(rs.getInt("PLANNING_STATUS"));
					budgetForecastVb.setPlanningMaker(rs.getInt("PLANNING_MAKER"));
					budgetForecastVb.setPlanningVerifier(rs.getInt("PLANNING_VERIFIER"));
					budgetForecastVb.setPlanDateLastModified(rs.getString("PLANNING_DATE_LAST_MODIFIED"));
					return budgetForecastVb;
				}
			};
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams, mapper);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	public List<AccountOfficersVb> getAccountOfficersByOUC(BudgetForecastVb pObject){
		List<AccountOfficersVb> collTemp = null;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, ACCOUNT_OFFICER, AO_NAME " +
				"FROM ACCOUNT_OFFICERS WHERE VISION_OUC = ? " +
				" UNION " +
				"Select A1.COUNTRY, A1.LE_BOOK, A1.ACCOUNT_OFFICER, AO_NAME FROM ACCOUNT_OFFICERS A1, " +
				"(Select (Select VALUE FROM VISION_VARIABLES WHERE VARIABLE ='DEFAULT_COUNTRY') COUNTRY, " +
				"(Select VALUE FROM VISION_VARIABLES WHERE VARIABLE ='DEFAULT_LE_BOOK') LE_BOOK, " +
				"(Select VALUE FROM VISION_VARIABLES WHERE VARIABLE ='DEFAULT_AO') ACCOUNT_OFFICER FROM DUAL) A2 " +
				"WHERE A1.COUNTRY = A2.COUNTRY AND A1.LE_BOOK=A2.LE_BOOK AND A1.ACCOUNT_OFFICER = A2.ACCOUNT_OFFICER ");
		Object objParams[] ={ pObject.getField1()};
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					AccountOfficersVb budgetForecastVb = new AccountOfficersVb();
					budgetForecastVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
					budgetForecastVb.setCountry(rs.getString("COUNTRY"));
					budgetForecastVb.setLeBook(rs.getString("LE_BOOK"));
					budgetForecastVb.setAoName(rs.getString("AO_NAME"));
					return budgetForecastVb;
				}
			};
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams, mapper);
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public void deletePlanningStgData(BudgetForecastVb vobVb) {
		String query = "Delete From Planning_STG Where Session_Id = ? AND VISION_OUC=? ";
		Object[] args = {vobVb.getSessionId(), vobVb.getPlanOuc()};
		getJdbcTemplate().update(query,args);
	}
}