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
import com.vision.vb.LegalVehicleRatesVb;

public class LegalVehicleRatesDao extends AbstractDao<LegalVehicleRatesVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LegalVehicleRatesVb legalVehicleRatesVb = new LegalVehicleRatesVb();
				legalVehicleRatesVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				legalVehicleRatesVb.setDataSource(rs.getString("DATA_SOURCE"));
				legalVehicleRatesVb.setYear(rs.getString("YEAR"));
				return legalVehicleRatesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDesciptionMapper(){
	RowMapper mapper = new RowMapper() {
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			LegalVehicleRatesVb legalVehicleRatesVb = new LegalVehicleRatesVb();
			legalVehicleRatesVb.setLvDescription(rs.getString("LV_DESCRIPTION"));
			return legalVehicleRatesVb;
		}
	};
	return mapper;
}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LegalVehicleRatesVb legalVehicleRatesVb = new LegalVehicleRatesVb();
				legalVehicleRatesVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				legalVehicleRatesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				legalVehicleRatesVb.setDataSource(rs.getString("DATA_SOURCE"));
				legalVehicleRatesVb.setYear(rs.getString("YEAR"));
				legalVehicleRatesVb.setMonth(rs.getString("MONTH"));
				legalVehicleRatesVb.setBusinessTaxRate(rs.getString("BUSINESS_TAX_RATE"));
				legalVehicleRatesVb.setFxRate(rs.getString("FX_RATE"));
				legalVehicleRatesVb.setRate1(rs.getString("RATE1"));
				legalVehicleRatesVb.setRate2(rs.getString("RATE2"));
				legalVehicleRatesVb.setLvRateStatusNt(rs.getInt("LV_RATE_STATUS_NT"));
				legalVehicleRatesVb.setLvRateStatus(rs.getInt("LV_RATE_STATUS"));
				legalVehicleRatesVb.setDbStatus(rs.getInt("LV_RATE_STATUS"));
				legalVehicleRatesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				legalVehicleRatesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				legalVehicleRatesVb.setMaker(rs.getInt("MAKER"));
				legalVehicleRatesVb.setVerifier(rs.getInt("VERIFIER"));
				legalVehicleRatesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				legalVehicleRatesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				legalVehicleRatesVb.setDateCreation(rs.getString("DATE_CREATION"));
				legalVehicleRatesVb.setLvDescription(rs.getString("LV_DESCRIPTION"));
				return legalVehicleRatesVb;
			}
		};
		return mapper;
	}

	public List<LegalVehicleRatesVb> getQueryPopupResults(LegalVehicleRatesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.LEGAL_VEHICLE, " + 
			" TAppr.DATA_SOURCE, TAppr.YEAR" + 
			" From LEGAL_VEHICLE_RATES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From LEGAL_VEHICLE_RATES_PEND TPend Where " + 
			"TAppr.LEGAL_VEHICLE = TPend.LEGAL_VEHICLE " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.LEGAL_VEHICLE, " + 
			" TPend.DATA_SOURCE, TPend.YEAR" + 
			" From LEGAL_VEHICLE_RATES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) &&  !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMonth()) && !"-1".equalsIgnoreCase(dObj.getMonth()))
			{
				params.addElement(dObj.getMonth());
				CommonUtils.addToQuery("TAppr.MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBusinessTaxRate()))
			{
				params.addElement(dObj.getBusinessTaxRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.BUSINESS_TAX_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUSINESS_TAX_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFxRate()))
			{
				params.addElement(dObj.getFxRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.FX_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FX_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRate1()))
			{
				params.addElement(dObj.getRate1().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.RATE1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RATE1 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRate2()))
			{
				params.addElement(dObj.getRate2().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.RATE2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RATE2 = ?", strBufPending);
			}
			if (dObj.getLvRateStatus() != -1)
			{
				params.addElement(dObj.getLvRateStatus());
				CommonUtils.addToQuery("TAppr.LV_RATE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LV_RATE_STATUS = ?", strBufPending);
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

		String orderBy = " Order By LEGAL_VEHICLE, DATA_SOURCE, YEAR";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<LegalVehicleRatesVb> getQueryResults(LegalVehicleRatesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.LEGAL_VEHICLE,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.YEAR,TAppr.MONTH,RTRIM(LTRIM(Format(TAppr.BUSINESS_TAX_RATE,'N7'))) AS BUSINESS_TAX_RATE,RTRIM(LTRIM(Format(TAppr.FX_RATE,'N7'))) AS FX_RATE,RTRIM(LTRIM(Format(TAppr.RATE1,'N7'))) AS RATE1, " + 
			"RTRIM(LTRIM(Format(TAppr.RATE2,'N7'))) AS RATE2,TAppr.LV_RATE_STATUS_NT,TAppr.LV_RATE_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, LV.LV_DESCRIPTION From LEGAL_VEHICLE_RATES TAppr " +
			"JOIN LEGAL_VEHICLES LV ON LV.LEGAL_VEHICLE = TAppr.LEGAL_VEHICLE");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From LEGAL_VEHICLE_RATES_PEND TPend Where " + 
			"TAppr.LEGAL_VEHICLE = TPend.LEGAL_VEHICLE " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.LEGAL_VEHICLE,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.YEAR,TPend.MONTH,RTRIM(LTRIM(Format(TPend.BUSINESS_TAX_RATE,'N7'))) AS BUSINESS_TAX_RATE,RTRIM(LTRIM(Format(TPend.FX_RATE,'N7'))) AS FX_RATE,RTRIM(LTRIM(Format(TPend.RATE1,'N7'))) AS RATE1, " + 
			"RTRIM(LTRIM(Format(TPend.RATE2,'N7'))) AS RATE2,TPend.LV_RATE_STATUS_NT,TPend.LV_RATE_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, LV.LV_DESCRIPTION From LEGAL_VEHICLE_RATES_PEND TPend " +
			" JOIN LEGAL_VEHICLES LV ON LV.LEGAL_VEHICLE = TPend.LEGAL_VEHICLE");

		try
		{
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) &&  !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement("%" + dObj.getDataSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("TAppr.DATA_SOURCE like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMonth()) && !"-1".equalsIgnoreCase(dObj.getMonth()))
			{
				params.addElement(dObj.getMonth());
				CommonUtils.addToQuery("TAppr.MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBusinessTaxRate()))
			{
				params.addElement(dObj.getBusinessTaxRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.BUSINESS_TAX_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUSINESS_TAX_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFxRate()))
			{
				params.addElement(dObj.getFxRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.FX_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FX_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRate1()))
			{
				params.addElement(dObj.getRate1().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.RATE1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RATE1 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRate2()))
			{
				params.addElement(dObj.getRate2().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.RATE2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RATE2 = ?", strBufPending);
			}
			if (dObj.getLvRateStatus() != -1)
			{
				params.addElement(dObj.getLvRateStatus());
				CommonUtils.addToQuery("TAppr.LV_RATE_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LV_RATE_STATUS like ?", strBufPending);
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

			String orderBy = " Order By LEGAL_VEHICLE, DATA_SOURCE, YEAR, MONTH";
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
	public List<LegalVehicleRatesVb> getQueryResultsForReview(LegalVehicleRatesVb dObj, int intStatus){

		List<LegalVehicleRatesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.LEGAL_VEHICLE,TAppr.DATA_SOURCE_AT, " + 
			"TAppr.DATA_SOURCE,TAppr.YEAR,TAppr.MONTH,RTRIM(LTRIM(Format(TAppr.BUSINESS_TAX_RATE,'N7'))) AS BUSINESS_TAX_RATE,RTRIM(LTRIM(Format(TAppr.FX_RATE,'N7'))) AS FX_RATE,RTRIM(LTRIM(Format(TAppr.RATE1,'N7'))) AS RATE1, " + 
			"RTRIM(LTRIM(Format(TAppr.RATE2,'N7'))) AS RATE2,TAppr.LV_RATE_STATUS_NT,TAppr.LV_RATE_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, LV.LV_DESCRIPTION " +
			" From LEGAL_VEHICLE_RATES TAppr JOIN LEGAL_VEHICLES LV ON LV.LEGAL_VEHICLE = TAppr.LEGAL_VEHICLE" + 
			" Where TAppr.LEGAL_VEHICLE = ?  And TAppr.DATA_SOURCE = ?  And TAppr.YEAR = ?  And TAppr.MONTH = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.LEGAL_VEHICLE,TPend.DATA_SOURCE_AT, " + 
			"TPend.DATA_SOURCE,TPend.YEAR,TPend.MONTH,RTRIM(LTRIM(Format(TPend.BUSINESS_TAX_RATE,'N7'))) AS BUSINESS_TAX_RATE,RTRIM(LTRIM(Format(TPend.FX_RATE,'N7'))) AS FX_RATE,RTRIM(LTRIM(Format(TPend.RATE1,'N7'))) AS RATE1, " + 
			"RTRIM(LTRIM(Format(TPend.RATE2,'N7'))) AS RATE2,TPend.LV_RATE_STATUS_NT,TPend.LV_RATE_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION , LV.LV_DESCRIPTION" +
			" From LEGAL_VEHICLE_RATES_PEND TPend JOIN LEGAL_VEHICLES LV ON LV.LEGAL_VEHICLE = TPend.LEGAL_VEHICLE " + 
			" Where TPend.LEGAL_VEHICLE = ?  And TPend.DATA_SOURCE = ?  And TPend.YEAR = ?  And TPend.MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getLegalVehicle());	//[LEGAL_VEHICLE]
		objParams[1] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[2] = new Integer(dObj.getYear());	//[YEAR]
		objParams[3] = new Integer(dObj.getMonth());	//[MONTH]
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
	@Override
	protected List<LegalVehicleRatesVb> selectApprovedRecord(LegalVehicleRatesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LegalVehicleRatesVb> doSelectPendingRecord(LegalVehicleRatesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "LegalVehicleRates";
		serviceDesc = CommonUtils.getResourceManger().getString("legalVehicleRates");
		tableName = "LEGAL_VEHICLE_RATES";
		childTableName = "LEGAL_VEHICLE_RATES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(LegalVehicleRatesVb records){return records.getLvRateStatus();}

	@Override
	protected void setStatus(LegalVehicleRatesVb vObject,int status){vObject.setLvRateStatus(status);}

	@Override
	protected int doInsertionAppr(LegalVehicleRatesVb vObject){
		String query = "Insert Into LEGAL_VEHICLE_RATES( " + 
		"LEGAL_VEHICLE, DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, BUSINESS_TAX_RATE, FX_RATE, " + 
			" RATE1, RATE2, LV_RATE_STATUS_NT, LV_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getYear(), vObject.getMonth(), vObject.getBusinessTaxRate(), vObject.getFxRate(),
			 vObject.getRate1(), vObject.getRate2(), vObject.getLvRateStatusNt(), vObject.getLvRateStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LegalVehicleRatesVb vObject){
		String query = "Insert Into LEGAL_VEHICLE_RATES_PEND( " + 
		"LEGAL_VEHICLE, DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, BUSINESS_TAX_RATE, FX_RATE, " + 
			" RATE1, RATE2, LV_RATE_STATUS_NT, LV_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getYear(), vObject.getMonth(), vObject.getBusinessTaxRate(), vObject.getFxRate(),
			 vObject.getRate1(), vObject.getRate2(), vObject.getLvRateStatusNt(), vObject.getLvRateStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(LegalVehicleRatesVb vObject){
		String query = "Insert Into LEGAL_VEHICLE_RATES_PEND( " + 
		"LEGAL_VEHICLE, DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, BUSINESS_TAX_RATE, FX_RATE, " + 
			" RATE1, RATE2, LV_RATE_STATUS_NT, LV_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),"+ 
			" CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getLegalVehicle(), vObject.getDataSourceAt(), vObject.getDataSource(), 
			 vObject.getYear(), vObject.getMonth(), vObject.getBusinessTaxRate(), vObject.getFxRate(), 
			 vObject.getRate1(), vObject.getRate2(), vObject.getLvRateStatusNt(), vObject.getLvRateStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(LegalVehicleRatesVb vObject){
		String query = "Update LEGAL_VEHICLE_RATES Set " + 
		"DATA_SOURCE_AT = ?, BUSINESS_TAX_RATE = ?, FX_RATE = ?, RATE1 = ?, RATE2 = ?, LV_RATE_STATUS_NT = ?, " + 
		" LV_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where LEGAL_VEHICLE = ? " +
		" And DATA_SOURCE = ? " +
		" And YEAR = ? " +
		" And MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getBusinessTaxRate(), vObject.getFxRate(),
		 vObject.getRate1(), vObject.getRate2(), vObject.getLvRateStatusNt(), vObject.getLvRateStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getLegalVehicle(), 
		vObject.getDataSource(), 
		vObject.getYear(), 
		vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LegalVehicleRatesVb vObject){
		String query = "Update LEGAL_VEHICLE_RATES_PEND Set " + 
		"DATA_SOURCE_AT = ?, BUSINESS_TAX_RATE = ?, FX_RATE = ?, RATE1 = ?, RATE2 = ?, LV_RATE_STATUS_NT = ?," +
		" LV_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?," +
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where LEGAL_VEHICLE = ? " +
		" And DATA_SOURCE = ? " +
		" And YEAR = ? " +
		" And MONTH = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getBusinessTaxRate(), vObject.getFxRate(),  
		 vObject.getRate1(), vObject.getRate2(), vObject.getLvRateStatusNt(), vObject.getLvRateStatus(),  
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getLegalVehicle(), 
		vObject.getDataSource(), 
		vObject.getYear(), 
		vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(LegalVehicleRatesVb vObject){
		String query = "Delete From LEGAL_VEHICLE_RATES Where " + 
		"LEGAL_VEHICLE = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"YEAR = ? AND " + 
		"MONTH = ? " ;

		Object args[] = {vObject.getLegalVehicle(), vObject.getDataSource(), vObject.getYear(), 
			 vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LegalVehicleRatesVb vObject){
		String query = "Delete From LEGAL_VEHICLE_RATES_PEND Where " + 
		"LEGAL_VEHICLE = ? AND " + 
		"DATA_SOURCE = ? AND " + 
		"YEAR = ? AND " + 
		"MONTH = ? " ;

		Object args[] = {vObject.getLegalVehicle(), vObject.getDataSource(), vObject.getYear(), 
			 vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LegalVehicleRatesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " LEGAL_VEHICLE:" + vObject.getLegalVehicle();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " MONTH:" + vObject.getMonth();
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
	protected String getAuditString(LegalVehicleRatesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getLegalVehicle() != null)
				strAudit.append(vObject.getLegalVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getDataSourceAt());
			strAudit.append("!|#");
			if(vObject.getDataSource() != null)
				strAudit.append(vObject.getDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getBusinessTaxRate());
			strAudit.append("!|#");
			strAudit.append(vObject.getFxRate());
			strAudit.append("!|#");
			strAudit.append(vObject.getRate1());
			strAudit.append("!|#");
			strAudit.append(vObject.getRate2());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvRateStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvRateStatus());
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
	public List<LegalVehicleRatesVb> getLegalVehicleRatesDesc(LegalVehicleRatesVb dObj)
	{
		List<LegalVehicleRatesVb> collTemp = null;
		String query = "select LV_DESCRIPTION from LEGAL_VEHICLES where LEGAL_VEHICLE = '"+dObj.getLegalVehicle()+"'";			
		try
		{
			collTemp = getJdbcTemplate().query(query, getDesciptionMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
}
