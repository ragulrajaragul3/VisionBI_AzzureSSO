package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ForecastInputControlsVb;

public class ForecastInputControlsDao extends AbstractDao<ForecastInputControlsVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ForecastInputControlsVb forecastInputControlsVb = new ForecastInputControlsVb();
				forecastInputControlsVb.setYear(rs.getString("YEAR"));
				forecastInputControlsVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				forecastInputControlsVb.setDataSource(rs.getString("DATA_SOURCE"));
				forecastInputControlsVb.setCutOfDate(rs.getString("CUT_OFF_DATE"));
				forecastInputControlsVb.setEarliestMonth(rs.getString("EARLIEST_MONTH"));
				forecastInputControlsVb.setSourceYear(rs.getString("SOURCE_YEAR"));
				forecastInputControlsVb.setSourceDataSource(rs.getString("SOURCE_DATA_SOURCE"));
				forecastInputControlsVb.setForecastInputStatusNt(rs.getInt("FORECAST_INPUT_STATUS_NT"));
				forecastInputControlsVb.setForecastInputStatus(rs.getInt("FORECAST_INPUT_STATUS"));
				forecastInputControlsVb.setDbStatus(rs.getInt("FORECAST_INPUT_STATUS"));
				forecastInputControlsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				forecastInputControlsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				forecastInputControlsVb.setMaker(rs.getLong("MAKER"));
				forecastInputControlsVb.setVerifier(rs.getLong("VERIFIER"));
				forecastInputControlsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				forecastInputControlsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				forecastInputControlsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return forecastInputControlsVb;
			}
		};
		return mapper;
	}
	public List<ForecastInputControlsVb> getQueryPopupResults(ForecastInputControlsVb dObj){

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
			"TAppr.DATA_SOURCE_AT, TAppr.DATA_SOURCE, Format(TAppr.CUT_OFF_DATE, 'DD/MM/YYYY') CUT_OFF_DATE," +
			"TAppr.EARLIEST_MONTH, TAppr.SOURCE_YEAR, TAppr.SOURCE_DATA_SOURCE," +
			"TAppr.FORECAST_INPUT_STATUS_NT, TAppr.FORECAST_INPUT_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FORECAST_INPUT_CONTROLS TAppr ");
		String strWhereNotExists = new String( "Not Exists (Select 'X' From FORECAST_INPUT_CONTROLS_PEND TPend" +
			" Where TPend.YEAR = TAppr.YEAR" +
			" And TPend.DATA_SOURCE = TAppr.DATA_SOURCE AND TAppr.EARLIEST_MONTH = TPend.EARLIEST_MONTH ) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
			"TPend.DATA_SOURCE_AT, TPend.DATA_SOURCE, Format(TPend.CUT_OFF_DATE, 'DD/MM/YYYY') CUT_OFF_DATE," +
			"TPend.EARLIEST_MONTH, TPend.SOURCE_YEAR, TPend.SOURCE_DATA_SOURCE," +
			"TPend.FORECAST_INPUT_STATUS_NT, TPend.FORECAST_INPUT_STATUS," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FORECAST_INPUT_CONTROLS_PEND TPend ");
		try
		{
			logger.info("Forming Dynamic query ");

			//check if the column [FORECAST_INPUT_STATUS] should be included in the query
			if (dObj.getForecastInputStatus() != -1)
			{
				params.addElement(new Integer(dObj.getForecastInputStatus()));
				CommonUtils.addToQuery("TAppr.FORECAST_INPUT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FORECAST_INPUT_STATUS = ?", strBufPending);
			}

			//check if the column [YEAR] should be included in the query
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(new Integer(dObj.getYear()));
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}

			//check if the column [DATA_SOURCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}

			//check if the column [CUT_OFF_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCutOfDate()))
			{
				params.addElement(dObj.getCutOfDate());
				CommonUtils.addToQuery("TAppr.CUT_OFF_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.CUT_OFF_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}

			//check if the column [EARLIEST_MONTH] should be included in the query
			if (ValidationUtil.isValid(dObj.getEarliestMonth()) && !"-1".equalsIgnoreCase(dObj.getEarliestMonth()))
			{
				params.addElement(new Integer(dObj.getEarliestMonth()));
				CommonUtils.addToQuery("TAppr.EARLIEST_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.EARLIEST_MONTH = ?", strBufPending);
			}

			//check if the column [SOURCE_YEAR] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceYear()))
			{
				params.addElement(new Integer(dObj.getSourceYear()));
				CommonUtils.addToQuery("TAppr.SOURCE_YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_YEAR = ?", strBufPending);
			}

			//check if the column [SOURCE_DATA_SOURCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceDataSource()) && !"-1".equalsIgnoreCase(dObj.getSourceDataSource()))
			{
				params.addElement(dObj.getSourceDataSource());
				CommonUtils.addToQuery("TAppr.SOURCE_DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_DATA_SOURCE = ?", strBufPending);
			}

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
			String orderBy=" Order By YEAR, DATA_SOURCE, EARLIEST_MONTH";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<ForecastInputControlsVb> getQueryResults(ForecastInputControlsVb dObj, int intStatus){
		setServiceDefaults();
		List<ForecastInputControlsVb> collTemp = null;
		final int intKeyFieldsCount = 3;

		String strQueryAppr = new String("Select TAppr.YEAR," +
			"TAppr.DATA_SOURCE_AT, TAppr.DATA_SOURCE, Format(TAppr.CUT_OFF_DATE, 'dd-MM-yyyy') CUT_OFF_DATE," +
			"TAppr.EARLIEST_MONTH, TAppr.SOURCE_YEAR, TAppr.SOURCE_DATA_SOURCE," +
			"TAppr.FORECAST_INPUT_STATUS_NT, TAppr.FORECAST_INPUT_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FORECAST_INPUT_CONTROLS TAppr " + 
			"Where TAppr.YEAR = ? AND TAppr.DATA_SOURCE = ? AND TAppr.EARLIEST_MONTH = ?");

		String strQueryPend = new String("Select TPend.YEAR," +
			"TPend.DATA_SOURCE_AT, TPend.DATA_SOURCE, Format(TPend.CUT_OFF_DATE, 'dd-MM-yyyy') CUT_OFF_DATE," +
			"TPend.EARLIEST_MONTH, TPend.SOURCE_YEAR, TPend.SOURCE_DATA_SOURCE," +
			"TPend.FORECAST_INPUT_STATUS_NT, TPend.FORECAST_INPUT_STATUS," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FORECAST_INPUT_CONTROLS_PEND TPend " + 
		"Where TPend.YEAR = ? AND TPend.DATA_SOURCE = ? AND TPend.EARLIEST_MONTH = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getEarliestMonth());//[EARLIEST_MONTH]
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<ForecastInputControlsVb> selectApprovedRecord(ForecastInputControlsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<ForecastInputControlsVb> doSelectPendingRecord(ForecastInputControlsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(ForecastInputControlsVb records){return records.getForecastInputStatus();}
	@Override
	protected void setStatus(ForecastInputControlsVb vObject,int status){vObject.setForecastInputStatus(status);}
	@Override
	protected int doInsertionAppr(ForecastInputControlsVb vObject){
		String query = "Insert Into FORECAST_INPUT_CONTROLS ( YEAR, DATA_SOURCE_AT, DATA_SOURCE, CUT_OFF_DATE, " +
		" EARLIEST_MONTH, SOURCE_YEAR, SOURCE_DATA_SOURCE, FORECAST_INPUT_STATUS_NT, FORECAST_INPUT_STATUS," +
		" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " +
		" DATE_CREATION)" +
		" Values (?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate()) ";
		Object[] args = { vObject.getYear(),vObject.getDataSourceAt(),vObject.getDataSource(), vObject.getCutOfDate(),
				vObject.getEarliestMonth(), vObject.getSourceYear(), vObject.getSourceDataSource(),vObject.getForecastInputStatusNt(),
				vObject.getForecastInputStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPend(ForecastInputControlsVb vObject){
		String query = "Insert Into FORECAST_INPUT_CONTROLS_PEND ( YEAR, DATA_SOURCE_AT, DATA_SOURCE, CUT_OFF_DATE, " +
		" EARLIEST_MONTH, SOURCE_YEAR, SOURCE_DATA_SOURCE, FORECAST_INPUT_STATUS_NT, FORECAST_INPUT_STATUS," +
		" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " +
		" DATE_CREATION)" +
		" Values (?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate()) ";
		Object[] args = { vObject.getYear(),vObject.getDataSourceAt(),vObject.getDataSource(), vObject.getCutOfDate(),
				vObject.getEarliestMonth(), vObject.getSourceYear(), vObject.getSourceDataSource(),vObject.getForecastInputStatusNt(),
				vObject.getForecastInputStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
		
	}
	@Override
	protected int doInsertionPendWithDc(ForecastInputControlsVb vObject){
		String query = "Insert Into FORECAST_INPUT_CONTROLS_PEND ( YEAR, DATA_SOURCE_AT, DATA_SOURCE, CUT_OFF_DATE, " +
		" EARLIEST_MONTH, SOURCE_YEAR, SOURCE_DATA_SOURCE, FORECAST_INPUT_STATUS_NT, FORECAST_INPUT_STATUS," +
		" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " +
		" DATE_CREATION)" +
		" Values (?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getYear(),vObject.getDataSourceAt(),vObject.getDataSource(), vObject.getCutOfDate(),
				vObject.getEarliestMonth(), vObject.getSourceYear(), vObject.getSourceDataSource(),vObject.getForecastInputStatusNt(),
				vObject.getForecastInputStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(ForecastInputControlsVb vObject){
		String query = "Update FORECAST_INPUT_CONTROLS	Set DATA_SOURCE_AT = ?, CUT_OFF_DATE = CONVERT(date, ?, 103), " +
		" SOURCE_YEAR = ?, SOURCE_DATA_SOURCE = ?, FORECAST_INPUT_STATUS_NT = ?," +
		" FORECAST_INPUT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		" Where YEAR = ? AND DATA_SOURCE = ? AND EARLIEST_MONTH = ?";
		Object[] args = {vObject.getDataSourceAt(),vObject.getCutOfDate(), 
			vObject.getSourceYear(),vObject.getSourceDataSource(), vObject.getForecastInputStatusNt(),vObject.getForecastInputStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getYear(),vObject.getDataSource(),vObject.getEarliestMonth()};
		return getJdbcTemplate().update(query,args);
	}		
	@Override
	protected int doUpdatePend(ForecastInputControlsVb vObject){
		String query = "Update FORECAST_INPUT_CONTROLS_PEND	Set DATA_SOURCE_AT = ?, CUT_OFF_DATE = CONVERT(date, ?, 103), " +
		" SOURCE_YEAR = ?, SOURCE_DATA_SOURCE = ?, FORECAST_INPUT_STATUS_NT = ?," +
		" FORECAST_INPUT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		" Where YEAR = ? AND DATA_SOURCE = ? AND EARLIEST_MONTH = ?";
		Object[] args = {vObject.getDataSourceAt(),vObject.getCutOfDate(), 
			vObject.getSourceYear(),vObject.getSourceDataSource(), vObject.getForecastInputStatusNt(),vObject.getForecastInputStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getYear(),vObject.getDataSource(),vObject.getEarliestMonth()};
		return getJdbcTemplate().update(query,args);
		
	}
	@Override
	protected int doDeleteAppr(ForecastInputControlsVb vObject){
		String query = "Delete From FORECAST_INPUT_CONTROLS Where YEAR = ? AND DATA_SOURCE = ? AND EARLIEST_MONTH = ?";
		Object[] args = {vObject.getYear(),vObject.getDataSource(),vObject.getEarliestMonth()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int deletePendingRecord(ForecastInputControlsVb vObject){
		String query = "Delete From FORECAST_INPUT_CONTROLS_PEND Where YEAR = ? AND DATA_SOURCE = ? AND EARLIEST_MONTH = ?";
		Object[] args = {vObject.getYear(),vObject.getDataSource(),vObject.getEarliestMonth()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(ForecastInputControlsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + ",DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + ",EARLIEST_MONTH:" + vObject.getEarliestMonth();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}	
	@Override
	protected String getAuditString(ForecastInputControlsVb vObject){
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
			strAudit.append(vObject.getEarliestMonth());
			strAudit.append("!|#");
			if(vObject.getCutOfDate() != null)
				strAudit.append(vObject.getCutOfDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSourceYear());
			strAudit.append("!|#");
			if(vObject.getSourceDataSource() != null)
				strAudit.append(vObject.getSourceDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getForecastInputStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getForecastInputStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if( vObject.getRecordIndicator() == -1)
				vObject.setRecordIndicator(0);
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
	
	
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "ForecastInputControls";
		serviceDesc = CommonUtils.getResourceManger().getString("ForecastInputControls");
		tableName = "FORECAST_INPUT_CONTROLS";
		childTableName = "FORECAST_INPUT_CONTROLS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
}
