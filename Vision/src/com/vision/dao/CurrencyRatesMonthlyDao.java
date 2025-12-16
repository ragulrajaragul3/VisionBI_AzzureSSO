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
import com.vision.vb.CurrencyRatesMonthlyVb;

public class CurrencyRatesMonthlyDao extends AbstractDao<CurrencyRatesMonthlyVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyRatesMonthlyVb currencyRatesMonthlyVb = new CurrencyRatesMonthlyVb();
				currencyRatesMonthlyVb.setDataSource(rs.getString("DATA_SOURCE"));
				currencyRatesMonthlyVb.setYear(rs.getString("YEAR"));
				currencyRatesMonthlyVb.setMonth(rs.getString("MONTH"));
				currencyRatesMonthlyVb.setCountry(rs.getString("COUNTRY"));
				currencyRatesMonthlyVb.setLeBook(rs.getString("LE_BOOK"));
				return currencyRatesMonthlyVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyRatesMonthlyVb currencyRatesMonthlyVb = new CurrencyRatesMonthlyVb();
				currencyRatesMonthlyVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				currencyRatesMonthlyVb.setDataSource(rs.getString("DATA_SOURCE"));
				currencyRatesMonthlyVb.setYear(rs.getString("YEAR"));
				currencyRatesMonthlyVb.setMonth(rs.getString("MONTH"));
				currencyRatesMonthlyVb.setCountry(rs.getString("COUNTRY"));
				currencyRatesMonthlyVb.setLeBook(rs.getString("LE_BOOK"));
				currencyRatesMonthlyVb.setCurrency(rs.getString("CURRENCY"));
				currencyRatesMonthlyVb.setWashRate(rs.getString("WASH_RATE"));
				currencyRatesMonthlyVb.setCcyRateStatusNt(rs.getInt("CCY_RATE_STATUS_NT"));
				currencyRatesMonthlyVb.setCcyRateStatus(rs.getInt("CCY_RATE_STATUS"));
				currencyRatesMonthlyVb.setDbStatus(rs.getInt("CCY_RATE_STATUS"));
				currencyRatesMonthlyVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				currencyRatesMonthlyVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				currencyRatesMonthlyVb.setMaker(rs.getInt("MAKER"));
				currencyRatesMonthlyVb.setVerifier(rs.getInt("VERIFIER"));
				currencyRatesMonthlyVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				currencyRatesMonthlyVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				currencyRatesMonthlyVb.setDateCreation(rs.getString("DATE_CREATION"));
				return currencyRatesMonthlyVb;
			}
		};
		return mapper;
	}

	public List<CurrencyRatesMonthlyVb> getQueryPopupResults(CurrencyRatesMonthlyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.DATA_SOURCE, " + 
			" TAppr.YEAR, TAppr.MONTH, TAppr.COUNTRY, TAppr.LE_BOOK" + 
			" From CURRENCY_RATES_MONTHLY TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From CURRENCY_RATES_MONTHLY_PEND TPend Where " + 
			"TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.CURRENCY = TPend.CURRENCY)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.DATA_SOURCE, " + 
			" TPend.YEAR, TPend.MONTH, TPend.COUNTRY, TPend.LE_BOOK" + 
			" From CURRENCY_RATES_MONTHLY_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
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
			if (ValidationUtil.isValid(dObj.getMonth()))
			{
				params.addElement(dObj.getMonth());
				CommonUtils.addToQuery("TAppr.MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CURRENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getWashRate()))
			{
				params.addElement(dObj.getWashRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.WASH_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.WASH_RATE = ?", strBufPending);
			}
			if (dObj.getCcyRateStatus() != -1)
			{
				params.addElement(dObj.getCcyRateStatus());
				CommonUtils.addToQuery("TAppr.CCY_RATE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_RATE_STATUS = ?", strBufPending);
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

		String orderBy = " Order By DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<CurrencyRatesMonthlyVb> getQueryResults(CurrencyRatesMonthlyVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE, " + 
			"TAppr.YEAR,TAppr.MONTH,TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CURRENCY,  RTRIM(LTRIM(Format(TAppr.WASH_RATE,'N7'))) AS WASH_RATE, " + 
			"TAppr.CCY_RATE_STATUS_NT,TAppr.CCY_RATE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CURRENCY_RATES_MONTHLY TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From CURRENCY_RATES_MONTHLY_PEND TPend Where " + 
			"TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.CURRENCY = TPend.CURRENCY) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE, " + 
			"TPend.YEAR,TPend.MONTH,TPend.COUNTRY,TPend.LE_BOOK,TPend.CURRENCY,RTRIM(LTRIM(Format(TPend.WASH_RATE,'N7'))) AS WASH_RATE, " + 
			"TPend.CCY_RATE_STATUS_NT,TPend.CCY_RATE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CURRENCY_RATES_MONTHLY_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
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
			if (ValidationUtil.isValid(dObj.getMonth()))
			{
				params.addElement(dObj.getMonth());
				CommonUtils.addToQuery("TAppr.MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getWashRate()))
			{
				params.addElement(dObj.getWashRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.WASH_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.WASH_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CURRENCY) like ?", strBufPending);
			}
			if (dObj.getCcyRateStatus() != -1)
			{
				params.addElement(dObj.getCcyRateStatus());
				CommonUtils.addToQuery("TAppr.CCY_RATE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_RATE_STATUS = ?", strBufPending);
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
			String orderBy = " Order By DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY";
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

	public List<CurrencyRatesMonthlyVb> getQueryResultsForReview(CurrencyRatesMonthlyVb dObj, int intStatus){

		List<CurrencyRatesMonthlyVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE, " + 
			"TAppr.YEAR,TAppr.MONTH,TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CURRENCY,RTRIM(LTRIM(Format(TAppr.WASH_RATE,'N7'))) AS WASH_RATE, " + 
			"TAppr.CCY_RATE_STATUS_NT,TAppr.CCY_RATE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CURRENCY_RATES_MONTHLY TAppr " + 
			"Where TAppr.DATA_SOURCE = ?  And TAppr.YEAR = ?  And TAppr.MONTH = ?  And TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.CURRENCY = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE, " + 
			"TPend.YEAR,TPend.MONTH,TPend.COUNTRY,TPend.LE_BOOK,TPend.CURRENCY, RTRIM(LTRIM(Format(TPend.WASH_RATE,'N7'))) AS WASH_RATE, " + 
			"TPend.CCY_RATE_STATUS_NT,TPend.CCY_RATE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CURRENCY_RATES_MONTHLY_PEND TPend " + 
			"Where TPend.DATA_SOURCE = ?  And TPend.YEAR = ?  And TPend.MONTH = ?  And TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.CURRENCY = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[1] = new Integer(dObj.getYear());	//[YEAR]
		objParams[2] = new Integer(dObj.getMonth());	//[MONTH]
		objParams[3] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[4] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[5] = new String(dObj.getCurrency());	//[CURRENCY]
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
	protected List<CurrencyRatesMonthlyVb> selectApprovedRecord(CurrencyRatesMonthlyVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<CurrencyRatesMonthlyVb> doSelectPendingRecord(CurrencyRatesMonthlyVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "CurrencyRatesMonthly";
		serviceDesc = CommonUtils.getResourceManger().getString("currencyRatesMonthly");
		tableName = "CURRENCY_RATES_MONTHLY";
		childTableName = "CURRENCY_RATES_MONTHLY";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(CurrencyRatesMonthlyVb records){return records.getCcyRateStatus();}

	@Override
	protected void setStatus(CurrencyRatesMonthlyVb vObject,int status){vObject.setCcyRateStatus(status);}

	@Override
	protected int doInsertionAppr(CurrencyRatesMonthlyVb vObject){
		String query = "Insert Into CURRENCY_RATES_MONTHLY( " + 
		"DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, WASH_RATE, " + 
			" CCY_RATE_STATUS_NT, CCY_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getYear(),
			 vObject.getMonth(), vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(),
			 vObject.getWashRate(), vObject.getCcyRateStatusNt(), vObject.getCcyRateStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(CurrencyRatesMonthlyVb vObject){
		String query = "Insert Into CURRENCY_RATES_MONTHLY_PEND( " + 
		"DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, WASH_RATE, " + 
			" CCY_RATE_STATUS_NT, CCY_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getYear(),
			 vObject.getMonth(), vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(),
			 vObject.getWashRate(), vObject.getCcyRateStatusNt(), vObject.getCcyRateStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(CurrencyRatesMonthlyVb vObject){
		String query = "Insert Into CURRENCY_RATES_MONTHLY_PEND( " + 
		"DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, WASH_RATE, " + 
			" CCY_RATE_STATUS_NT, CCY_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getYear(), 
			 vObject.getMonth(), vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(), 
			 vObject.getWashRate(), vObject.getCcyRateStatusNt(), vObject.getCcyRateStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(CurrencyRatesMonthlyVb vObject){
		String query = "Update CURRENCY_RATES_MONTHLY Set " + 
		"DATA_SOURCE_AT = ?, WASH_RATE = ?, CCY_RATE_STATUS_NT = ?, CCY_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where DATA_SOURCE = ? " +
		" And YEAR = ? " +
		" And MONTH = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And CURRENCY = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getWashRate(), vObject.getCcyRateStatusNt(),
		 vObject.getCcyRateStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getDataSource(), 
		vObject.getYear(), 
		vObject.getMonth(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getCurrency()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(CurrencyRatesMonthlyVb vObject){
		String query = "Update CURRENCY_RATES_MONTHLY_PEND Set " + 
		"DATA_SOURCE_AT = ?, WASH_RATE = ?, CCY_RATE_STATUS_NT = ?, CCY_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where DATA_SOURCE = ? " +
		" And YEAR = ? " +
		" And MONTH = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And CURRENCY = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getWashRate(), vObject.getCcyRateStatusNt(),  
		 vObject.getCcyRateStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getDataSource(), 
		vObject.getYear(), 
		vObject.getMonth(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getCurrency()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(CurrencyRatesMonthlyVb vObject){
		String query = "Delete From CURRENCY_RATES_MONTHLY Where " + 
		"DATA_SOURCE = ? AND " + 
		"YEAR = ? AND " +
		"MONTH = ? AND " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"CURRENCY = ? " ;

		Object args[] = {vObject.getDataSource(), vObject.getYear(), vObject.getMonth(), 
			 vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(CurrencyRatesMonthlyVb vObject){
		String query = "Delete From CURRENCY_RATES_MONTHLY_PEND Where " + 
		"DATA_SOURCE = ? AND " + 
		"YEAR = ? AND " +
		"MONTH = ? AND " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"CURRENCY = ? " ;

		Object args[] = {vObject.getDataSource(), vObject.getYear(), vObject.getMonth(), 
			 vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(CurrencyRatesMonthlyVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " MONTH:" + vObject.getMonth();
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " CURRENCY:" + vObject.getCurrency();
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
	protected String getAuditString(CurrencyRatesMonthlyVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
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
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCurrency() != null)
				strAudit.append(vObject.getCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getWashRate());
			strAudit.append("!|#");
			strAudit.append(vObject.getCcyRateStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCcyRateStatus());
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

}
