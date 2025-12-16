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
import com.vision.vb.PoolRatesVb;

public class PoolRatesSbuDao extends AbstractDao<PoolRatesVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PoolRatesVb poolRatesVb = new PoolRatesVb();
				poolRatesVb.setDataSource(rs.getString("DATA_SOURCE"));
				poolRatesVb.setVisionSbu(rs.getString("VISION_SBU"));
				poolRatesVb.setYear(rs.getString("YEAR"));
				poolRatesVb.setMonth(rs.getString("MONTH"));
				poolRatesVb.setCountry(rs.getString("COUNTRY"));
				poolRatesVb.setLeBook(rs.getString("LE_BOOK"));
				poolRatesVb.setPoolCode(rs.getString("POOL_CODE"));
				if(rs.getString("INT_RATE_START")==null)
					poolRatesVb.setInterestRateStart("");
				else
					poolRatesVb.setInterestRateStart(rs.getString("INT_RATE_START"));
				if(rs.getString("INT_RATE_END")==null)
					poolRatesVb.setInterestRateEnd("");
				else
					poolRatesVb.setInterestRateEnd(rs.getString("INT_RATE_END"));
				if(rs.getString("AVG_START")==null)
					poolRatesVb.setAvgStart("");
				else
					poolRatesVb.setAvgStart(rs.getString("AVG_START"));
				if(rs.getString("AVG_END")==null)
					poolRatesVb.setAvgEnd("");
				else
					poolRatesVb.setAvgEnd(rs.getString("AVG_END"));
				return poolRatesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDesciptionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PoolRatesVb poolRatesVb = new PoolRatesVb();
				poolRatesVb.setPoolCodeDesc(rs.getString("POOL_CODE_DESCRIPTION"));
				return poolRatesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PoolRatesVb poolRatesVb = new PoolRatesVb();
				poolRatesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				poolRatesVb.setDataSource(rs.getString("DATA_SOURCE"));
				poolRatesVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				poolRatesVb.setVisionSbu(rs.getString("VISION_SBU"));
				poolRatesVb.setYear(rs.getString("YEAR"));
				poolRatesVb.setMonth(rs.getString("MONTH"));
				poolRatesVb.setCountry(rs.getString("COUNTRY"));
				poolRatesVb.setLeBook(rs.getString("LE_BOOK"));
				poolRatesVb.setCurrency(rs.getString("CURRENCY"));
				poolRatesVb.setPoolCode(rs.getString("POOL_CODE"));
				if(rs.getString("INT_RATE_START")==null)
					poolRatesVb.setInterestRateStart("");
				else
					poolRatesVb.setInterestRateStart(rs.getString("INT_RATE_START"));
				if(rs.getString("INT_RATE_END")==null)
					poolRatesVb.setInterestRateEnd("");
				else
					poolRatesVb.setInterestRateEnd(rs.getString("INT_RATE_END"));
				if(rs.getString("AVG_START")==null)
					poolRatesVb.setAvgStart("");
				else
					poolRatesVb.setAvgStart(rs.getString("AVG_START"));
				if(rs.getString("AVG_END")==null)
					poolRatesVb.setAvgEnd("");
				else
					poolRatesVb.setAvgEnd(rs.getString("AVG_END"));
				poolRatesVb.setDebitPoolRate(rs.getString("DEBIT_POOL_RATE"));
				poolRatesVb.setCreditPoolRate(rs.getString("CREDIT_POOL_RATE"));
				poolRatesVb.setPoolRateStatusNt(rs.getInt("POOL_RATE_STATUS_NT"));
				poolRatesVb.setPoolRateStatus(rs.getInt("POOL_RATE_STATUS"));
				poolRatesVb.setDbStatus(rs.getInt("POOL_RATE_STATUS"));
				poolRatesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				poolRatesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				poolRatesVb.setMaker(rs.getInt("MAKER"));
				poolRatesVb.setVerifier(rs.getInt("VERIFIER"));
				poolRatesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				poolRatesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				poolRatesVb.setDateCreation(rs.getString("DATE_CREATION"));
				poolRatesVb.setPoolCodeDesc(rs.getString("POOL_CODE_DESCRIPTION"));
				
				return poolRatesVb;
			}
		};
		return mapper;
	}

	public List<PoolRatesVb> getQueryPopupResults(PoolRatesVb dObj){
		if(ValidationUtil.isValid(dObj.getAvgStart())){
			dObj.setAvgStart(dObj.getAvgStart().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(dObj.getAvgEnd())){
			dObj.setAvgEnd(dObj.getAvgEnd().replaceAll(",", ""));
		}
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.DATA_SOURCE, TAppr.VISION_SBU, " + 
			" TAppr.YEAR, TAppr.MONTH, TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.POOL_CODE, " +
			"RTRIM(LTRIM(format(TAppr.INT_RATE_START,'N2'))) INT_RATE_START, RTRIM(LTRIM(format(TAppr.INT_RATE_END,'N2'))) INT_RATE_END, " +
			"RTRIM(LTRIM(format(TAppr.AVG_START,'N5')))  AVG_START, RTRIM(LTRIM(format(TAppr.AVG_END,'N5'))) AVG_END" + 
			" From POOL_RATES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From POOL_RATES_PEND TPend Where " + 
			"TAppr.DATA_SOURCE = TPend.DATA_SOURCE " +
			"And TAppr.VISION_SBU = TPend.VISION_SBU " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.CURRENCY = TPend.CURRENCY " +
			"And ISNULL(TAppr.INT_RATE_START,0) = ISNULL(TPend.INT_RATE_START,0) " +
			"And ISNULL(TAppr.INT_RATE_END,0) = ISNULL(TPend.INT_RATE_END,0) " +
			"And ISNULL(TAppr.AVG_START,0) = ISNULL(TPend.AVG_START,0) " +
			"And ISNULL(TAppr.AVG_END,0) = ISNULL(TPend.AVG_END,0) " +
			"And TAppr.POOL_CODE = TPend.POOL_CODE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.DATA_SOURCE, TPend.VISION_SBU, " + 
			" TPend.YEAR, TPend.MONTH, TPend.COUNTRY, TPend.LE_BOOK, TPend.POOL_CODE, " +
			"RTRIM(LTRIM(format(TPend.INT_RATE_START,'N2'))) INT_RATE_START, RTRIM(LTRIM(format(TPend.INT_RATE_END,'N2'))) INT_RATE_END, " +
			"RTRIM(LTRIM(format(TPend.AVG_START,'N5')))  AVG_START, RTRIM(LTRIM(format(TPend.AVG_END,'N5'))) AVG_END" +  
			" From POOL_RATES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement(dObj.getVisionSbu());
				CommonUtils.addToQuery("TAppr.VISION_SBU = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU = ?", strBufPending);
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
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POOL_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POOL_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestRateStart()))
			{
				params.addElement(dObj.getInterestRateStart());
				CommonUtils.addToQuery("TAppr.INT_RATE_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INT_RATE_START = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestRateEnd()))
			{
				params.addElement(dObj.getInterestRateEnd());
				CommonUtils.addToQuery("TAppr.INT_RATE_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INT_RATE_END = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAvgStart()))
			{
				params.addElement(dObj.getAvgStart().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AVG_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AVG_START = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAvgEnd()))
			{
				params.addElement(dObj.getAvgEnd().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AVG_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AVG_END = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDebitPoolRate()))
			{
				params.addElement(dObj.getDebitPoolRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.DEBIT_POOL_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEBIT_POOL_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCreditPoolRate()))
			{
				params.addElement(dObj.getCreditPoolRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.CREDIT_POOL_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CREDIT_POOL_RATE = ?", strBufPending);
			}
			if (dObj.getPoolRateStatus() != -1)
			{
				params.addElement(dObj.getPoolRateStatus());
				CommonUtils.addToQuery("TAppr.POOL_RATE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POOL_RATE_STATUS = ?", strBufPending);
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

		String orderBy = " Order By DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, POOL_CODE, VISION_SBU, INT_RATE_START, INT_RATE_END, AVG_START, AVG_END ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<PoolRatesVb> getQueryResults(PoolRatesVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE, VISION_SBU_AT, VISION_SBU, " + 
			"TAppr.YEAR,TAppr.MONTH,TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CURRENCY,TAppr.POOL_CODE, " +
			"RTRIM(LTRIM(format(TAppr.INT_RATE_START,'N2'))) INT_RATE_START, RTRIM(LTRIM(format(TAppr.INT_RATE_END,'N2'))) INT_RATE_END, " +
			"RTRIM(LTRIM(format(TAppr.AVG_START,'N5')))  AVG_START, RTRIM(LTRIM(format(TAppr.AVG_END,'N5'))) AVG_END," + 
			" RTRIM(LTRIM(format(TAppr.DEBIT_POOL_RATE,'N7'))) AS DEBIT_POOL_RATE, RTRIM(LTRIM(format(TAppr.CREDIT_POOL_RATE,'N7'))) AS CREDIT_POOL_RATE,TAppr.POOL_RATE_STATUS_NT,TAppr.POOL_RATE_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, PO.POOL_CODE_DESCRIPTION From POOL_RATES TAppr Join Pool_Codes PO on PO.COUNTRY = TAppr.COUNTRY AND PO.LE_BOOK = TAppr.LE_BOOK AND PO.POOL_CODE = TAppr.POOL_CODE ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From POOL_RATES_PEND TPend Where " + 
			"TAppr.DATA_SOURCE = TPend.DATA_SOURCE " +
			"And TAppr.VISION_SBU = TPend.VISION_SBU " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.CURRENCY = TPend.CURRENCY " + 
			"And ISNULL(TAppr.INT_RATE_START,0) = ISNULL(TPend.INT_RATE_START,0) " +
			"And ISNULL(TAppr.INT_RATE_END,0) = ISNULL(TPend.INT_RATE_END,0) " +
			"And ISNULL(TAppr.AVG_START,0) = ISNULL(TPend.AVG_START,0) " +
			"And ISNULL(TAppr.AVG_END,0) = ISNULL(TPend.AVG_END,0) " +
			"And TAppr.POOL_CODE = TPend.POOL_CODE)");

		StringBuffer strBufPending = new StringBuffer("Select TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE, TPend.VISION_SBU_AT, TPend.VISION_SBU, " + 
			"TPend.YEAR,TPend.MONTH,TPend.COUNTRY,TPend.LE_BOOK,TPend.CURRENCY,TPend.POOL_CODE, " +
			"RTRIM(LTRIM(format(TPend.INT_RATE_START,'N2'))) INT_RATE_START, RTRIM(LTRIM(format(TPend.INT_RATE_END,'N2'))) INT_RATE_END, " +
			"RTRIM(LTRIM(format(TPend.AVG_START,'N5')))  AVG_START, RTRIM(LTRIM(format(TPend.AVG_END,'N5'))) AVG_END," +  
			"RTRIM(LTRIM(format(TPend.DEBIT_POOL_RATE,'N7'))) AS DEBIT_POOL_RATE, RTRIM(LTRIM(format(TPend.CREDIT_POOL_RATE,'N7'))) AS CREDIT_POOL_RATE,TPend.POOL_RATE_STATUS_NT,TPend.POOL_RATE_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, PO.POOL_CODE_DESCRIPTION From POOL_RATES_PEND TPend Join Pool_Codes PO on PO.COUNTRY = TPend.COUNTRY AND PO.LE_BOOK = TPend.LE_BOOK AND PO.POOL_CODE = TPend.POOL_CODE ");

		try
		{
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement("%" + dObj.getDataSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("TAppr.DATA_SOURCE like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement(dObj.getVisionSbu());
				CommonUtils.addToQuery("TAppr.VISION_SBU = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU = ?", strBufPending);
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
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POOL_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POOL_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestRateStart()))
			{
				params.addElement(dObj.getInterestRateStart());
				CommonUtils.addToQuery("TAppr.INT_RATE_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INT_RATE_START = ?", strBufPending);
			}else{
				CommonUtils.addToQuery("TAppr.INT_RATE_START IS NULL", strBufApprove);
				CommonUtils.addToQuery("TPend.INT_RATE_START IS NULL", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getInterestRateEnd()))
			{
				params.addElement(dObj.getInterestRateEnd());
				CommonUtils.addToQuery("TAppr.INT_RATE_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INT_RATE_END = ?", strBufPending);
			}else{
				CommonUtils.addToQuery("TAppr.INT_RATE_END IS NULL", strBufApprove);
				CommonUtils.addToQuery("TPend.INT_RATE_END IS NULL", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAvgStart()))
			{
				params.addElement(dObj.getAvgStart().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AVG_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AVG_START = ?", strBufPending);
			}else{
				CommonUtils.addToQuery("TAppr.AVG_START IS NULL", strBufApprove);
				CommonUtils.addToQuery("TPend.AVG_START IS NULL", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAvgEnd()))
			{
				params.addElement(dObj.getAvgEnd().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.AVG_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AVG_END = ?", strBufPending);
			}else{
				CommonUtils.addToQuery("TAppr.AVG_END IS NULL", strBufApprove);
				CommonUtils.addToQuery("TPend.AVG_END IS NULL", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDebitPoolRate()))
			{
				params.addElement(dObj.getDebitPoolRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.DEBIT_POOL_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEBIT_POOL_RATE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCreditPoolRate()))
			{
				params.addElement(dObj.getCreditPoolRate().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.CREDIT_POOL_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CREDIT_POOL_RATE = ?", strBufPending);
			}
			if (dObj.getPoolRateStatus() != -1)
			{
				params.addElement(dObj.getPoolRateStatus());
				CommonUtils.addToQuery("TAppr.POOL_RATE_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POOL_RATE_STATUS like ?", strBufPending);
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

			String orderBy = " Order By DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, POOL_CODE, VISION_SBU, INT_RATE_START, INT_RATE_END, AVG_START, AVG_END";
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

	public List<PoolRatesVb> getQueryResultsForReview(PoolRatesVb dObj, int intStatus){
		List<PoolRatesVb> collTemp = null;
		String intRateStart = "0";
		String intRateEnd = "0";
		String avgStart = "0";
		String avgEnd = "0";
		if (ValidationUtil.isValid(dObj.getInterestRateStart())) intRateStart = dObj.getInterestRateStart();
		if (ValidationUtil.isValid(dObj.getInterestRateEnd())) intRateEnd = dObj.getInterestRateEnd();
		if (ValidationUtil.isValid(dObj.getAvgStart())) avgStart = dObj.getAvgStart();
		if (ValidationUtil.isValid(dObj.getAvgEnd())) avgEnd = dObj.getAvgEnd();
		avgStart = avgStart.replaceAll(",", "");
		avgEnd = avgEnd.replaceAll(",", "");
		final int intKeyFieldsCount = 12;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE, TAppr.VISION_SBU_AT, TAppr.VISION_SBU, " + 
			"TAppr.YEAR,TAppr.MONTH,TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CURRENCY,TAppr.POOL_CODE, " +
			"RTRIM(LTRIM(format(TAppr.INT_RATE_START,'N2'))) AS INT_RATE_START, " +
			"RTRIM(LTRIM(format(TAppr.INT_RATE_END,'N2'))) AS INT_RATE_END, " +
			"RTRIM(LTRIM(format(TAppr.AVG_START,'N5'))) AS AVG_START, " +
			"RTRIM(LTRIM(format(TAppr.AVG_END,'N5'))) AS AVG_END, " + 
			"RTRIM(LTRIM(format(TAppr.DEBIT_POOL_RATE,'N7'))) AS DEBIT_POOL_RATE, RTRIM(LTRIM(format(TAppr.CREDIT_POOL_RATE,'N7'))) AS CREDIT_POOL_RATE,TAppr.POOL_RATE_STATUS_NT,TAppr.POOL_RATE_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, PO.POOL_CODE_DESCRIPTION " +
			" From POOL_RATES TAppr Join Pool_Codes PO on PO.COUNTRY = TAppr.COUNTRY AND PO.LE_BOOK = TAppr.LE_BOOK AND PO.POOL_CODE = TAppr.POOL_CODE " + 
			" Where TAppr.DATA_SOURCE = ?  And TAppr.YEAR = ?  And TAppr.MONTH = ?  And TAppr.COUNTRY = ?  " +
			" And TAppr.LE_BOOK = ?  And TAppr.CURRENCY = ?  " +
			" And TAppr.POOL_CODE = ?" +
			" And ISNULL(TAppr.INT_RATE_START,0) = ? " +
			" And ISNULL(TAppr.INT_RATE_END,0) = ? " +
			" And ISNULL(TAppr.AVG_START,0) = ? " +
			" And ISNULL(TAppr.AVG_END,0) = ?" +
			" And TAppr.VISION_SBU = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE, TPend.VISION_SBU_AT, TPend.VISION_SBU, " + 
			"TPend.YEAR,TPend.MONTH,TPend.COUNTRY,TPend.LE_BOOK,TPend.CURRENCY,TPend.POOL_CODE, " +
			"RTRIM(LTRIM(format(TPend.INT_RATE_START,'N2'))) AS INT_RATE_START, " +
			"RTRIM(LTRIM(format(TPend.INT_RATE_END,'N2'))) AS INT_RATE_END, " +
			"RTRIM(LTRIM(format(TPend.AVG_START,'N5'))) AS AVG_START, " +
			"RTRIM(LTRIM(format(TPend.AVG_END,'N5'))) AS AVG_END, " +
			"RTRIM(LTRIM(format(TPend.DEBIT_POOL_RATE,'N7'))) AS DEBIT_POOL_RATE, RTRIM(LTRIM(format(TPend.CREDIT_POOL_RATE,'N7'))) AS CREDIT_POOL_RATE,TPend.POOL_RATE_STATUS_NT,TPend.POOL_RATE_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, PO.POOL_CODE_DESCRIPTION " +
			" From POOL_RATES_PEND TPend Join Pool_Codes PO on PO.COUNTRY = TPend.COUNTRY AND PO.LE_BOOK = TPend.LE_BOOK AND PO.POOL_CODE = TPend.POOL_CODE " + 
			" Where TPend.DATA_SOURCE = ?  " + 
			" And TPend.YEAR = ?  " + 
			" And TPend.MONTH = ?  " + 
			" And TPend.COUNTRY = ?  " + 
			" And TPend.LE_BOOK = ?  " + 
			" And TPend.CURRENCY = ?  " + 
			" And TPend.POOL_CODE = ? " +
			" And ISNULL(TPend.INT_RATE_START,0) = ? " +
			" And ISNULL(TPend.INT_RATE_END,0) = ? " +
			" And ISNULL(TPend.AVG_START,0) = ? " +
			" And ISNULL(TPend.AVG_END,0) = ?" +
			" And TPend.VISION_SBU = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[1] = new Integer(dObj.getYear());	//[YEAR]
		objParams[2] = new Integer(dObj.getMonth());	//[MONTH]
		objParams[3] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[4] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[5] = new String(dObj.getCurrency());	//[CURRENCY]
		objParams[6] = new String(dObj.getPoolCode());	//[POOL_CODE]
		objParams[7] = new String(intRateStart);
		objParams[8] = new String(intRateEnd);
		objParams[9] = new String(avgStart);
		objParams[10] = new String(avgEnd);
		objParams[11] = dObj.getVisionSbu();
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
	protected List<PoolRatesVb> selectApprovedRecord(PoolRatesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<PoolRatesVb> doSelectPendingRecord(PoolRatesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "PoolRates";
		serviceDesc = CommonUtils.getResourceManger().getString("poolRates");
		tableName = "POOL_RATES";
		childTableName = "POOL_RATES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(PoolRatesVb records){return records.getPoolRateStatus();}

	@Override
	protected void setStatus(PoolRatesVb vObject,int status){vObject.setPoolRateStatus(status);}

	@Override
	protected int doInsertionAppr(PoolRatesVb vObject){
		if(ValidationUtil.isValid(vObject.getAvgStart())){
			vObject.setAvgStart(vObject.getAvgStart().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAvgEnd())){
			vObject.setAvgEnd(vObject.getAvgEnd().replaceAll(",", ""));
		}
		String query = "Insert Into POOL_RATES( " + 
		"DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, POOL_CODE, VISION_SBU_AT, VISION_SBU, INT_RATE_START, INT_RATE_END, AVG_START, AVG_END, " + 
			" DEBIT_POOL_RATE, CREDIT_POOL_RATE, POOL_RATE_STATUS_NT, POOL_RATE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ? , ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getYear(),
			 vObject.getMonth(), vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(),
			 vObject.getPoolCode(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getInterestRateStart(), vObject.getInterestRateEnd(),
			 vObject.getAvgStart(), vObject.getAvgEnd(), vObject.getDebitPoolRate(), vObject.getCreditPoolRate(),
			 vObject.getPoolRateStatusNt(), vObject.getPoolRateStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(PoolRatesVb vObject){
		if(ValidationUtil.isValid(vObject.getAvgStart())){
			vObject.setAvgStart(vObject.getAvgStart().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAvgEnd())){
			vObject.setAvgEnd(vObject.getAvgEnd().replaceAll(",", ""));
		}
		String query = "Insert Into POOL_RATES_PEND( " + 
		"DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, POOL_CODE, VISION_SBU_AT, VISION_SBU, INT_RATE_START, INT_RATE_END, AVG_START, AVG_END, " + 
			" DEBIT_POOL_RATE, CREDIT_POOL_RATE, POOL_RATE_STATUS_NT, POOL_RATE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getYear(),
			 vObject.getMonth(), vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(),
			 vObject.getPoolCode(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getInterestRateStart(), vObject.getInterestRateEnd(),vObject.getAvgStart(),
			 vObject.getAvgEnd(), vObject.getDebitPoolRate(), vObject.getCreditPoolRate(),
			 vObject.getPoolRateStatusNt(), vObject.getPoolRateStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(PoolRatesVb vObject){
		if(ValidationUtil.isValid(vObject.getAvgStart())){
			vObject.setAvgStart(vObject.getAvgStart().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAvgEnd())){
			vObject.setAvgEnd(vObject.getAvgEnd().replaceAll(",", ""));
		}
		String query = "Insert Into POOL_RATES_PEND( " + 
		"DATA_SOURCE_AT, DATA_SOURCE, YEAR, MONTH, COUNTRY, LE_BOOK, CURRENCY, POOL_CODE, VISION_SBU_AT, VISION_SBU, INT_RATE_START, INT_RATE_END, AVG_START, AVG_END, " + 
			" DEBIT_POOL_RATE, CREDIT_POOL_RATE, POOL_RATE_STATUS_NT, POOL_RATE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getYear(), 
			 vObject.getMonth(), vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(), 
			 vObject.getPoolCode(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getInterestRateStart(), vObject.getInterestRateEnd(), vObject.getAvgStart()
			 , vObject.getAvgEnd(), vObject.getDebitPoolRate(), vObject.getCreditPoolRate(), 
			 vObject.getPoolRateStatusNt(), vObject.getPoolRateStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(PoolRatesVb vObject){
		String intRateStart = "0";
		String intRateEnd = "0";
		String avgStart = "0"; 
		String avgEnd = "0";
		if (ValidationUtil.isValid(vObject.getInterestRateStart())) intRateStart = vObject.getInterestRateStart();
		if (ValidationUtil.isValid(vObject.getInterestRateEnd())) intRateEnd = vObject.getInterestRateEnd();
		if (ValidationUtil.isValid(vObject.getAvgStart())) avgStart = vObject.getAvgStart();
		if (ValidationUtil.isValid(vObject.getAvgEnd())) avgEnd = vObject.getAvgEnd();
		avgStart = avgStart.replaceAll(",", "");
		avgEnd = avgEnd.replaceAll(",", "");
		String query = "Update POOL_RATES Set " + 
		"DATA_SOURCE_AT = ?, DEBIT_POOL_RATE = ?, CREDIT_POOL_RATE = ?, POOL_RATE_STATUS_NT = ?, " + 
		" POOL_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where DATA_SOURCE = ? " +
		" And YEAR = ? " +
		" And MONTH = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And CURRENCY = ? " +
		" And POOL_CODE = ? " +
		" And ISNULL(INT_RATE_START,0) = ? " +
		" And ISNULL(INT_RATE_END,0) = ?" +
		" And ISNULL(AVG_START,0) = ? " +
		" And ISNULL(AVG_END,0) = ? " +
		" And VISION_SBU = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDebitPoolRate(), vObject.getCreditPoolRate(),
		 vObject.getPoolRateStatusNt(), vObject.getPoolRateStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getDataSource(), 
		vObject.getYear(), 
		vObject.getMonth(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getCurrency(), 
		vObject.getPoolCode(), intRateStart, intRateEnd, avgStart, avgEnd, vObject.getVisionSbu()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(PoolRatesVb vObject){
		String intRateStart = "0";
		String intRateEnd = "0";
		String avgStart = "0";
		String avgEnd = "0";
		if (ValidationUtil.isValid(vObject.getInterestRateStart())) intRateStart = vObject.getInterestRateStart();
		if (ValidationUtil.isValid(vObject.getInterestRateEnd())) intRateEnd = vObject.getInterestRateEnd();
		if (ValidationUtil.isValid(vObject.getAvgStart())) avgStart = vObject.getAvgStart();
		if (ValidationUtil.isValid(vObject.getAvgEnd())) avgEnd = vObject.getAvgEnd();
		avgStart = avgStart.replaceAll(",", "");
		avgEnd = avgEnd.replaceAll(",", "");
		String query = "Update POOL_RATES_PEND Set " + 
		"DATA_SOURCE_AT = ?, DEBIT_POOL_RATE = ?, CREDIT_POOL_RATE = ?, POOL_RATE_STATUS_NT = ?, " + 
		" POOL_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where DATA_SOURCE = ? " +
		" And YEAR = ? " +
		" And MONTH = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And CURRENCY = ? " +
		" And POOL_CODE = ? " +
		" And ISNULL(INT_RATE_START,0) = ? " +
		" And ISNULL(INT_RATE_END,0) = ?" +
		" And ISNULL(AVG_START,0) = ? " +
		" And ISNULL(AVG_END,0) = ? " +
		" And VISION_SBU = ? ";

		Object args[] = {vObject.getDataSourceAt(), vObject.getDebitPoolRate(), vObject.getCreditPoolRate(),
		 vObject.getPoolRateStatusNt(), vObject.getPoolRateStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getDataSource(), 
		vObject.getYear(), 
		vObject.getMonth(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getCurrency(), 
		vObject.getPoolCode(), intRateStart, intRateEnd, avgStart, avgEnd, vObject.getVisionSbu()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(PoolRatesVb vObject){
		String intReateStart = "0";
		String intReateEnd = "0";
		String avgEnd = "0";
		String avgStart = "0";
		if(vObject.getInterestRateStart()!="") 
			intReateStart = vObject.getInterestRateStart();
		if(vObject.getInterestRateEnd()!="") 
			intReateEnd = vObject.getInterestRateEnd();
		if(vObject.getAvgStart()!="") 
			avgStart = vObject.getAvgStart();
		if(vObject.getAvgEnd()!="") 
			avgEnd = vObject.getAvgEnd();
		avgStart = avgStart.replaceAll(",", "");
		avgEnd = avgEnd.replaceAll(",", "");
		String query = "Delete From POOL_RATES Where " + 
		"DATA_SOURCE = ? " + 
		"And YEAR = ? " + 
		"And MONTH = ? " + 
		"And COUNTRY = ? " + 
		"And LE_BOOK = ? " + 
		"And CURRENCY = ? " + 
		"And POOL_CODE = ? " +
		" And ISNULL(INT_RATE_START,0) = ? " +
		" And ISNULL(INT_RATE_END,0) = ?" +
		" And ISNULL(AVG_START,0) = ? " +
		" And ISNULL(AVG_END,0) = ?" +
		" And VISION_SBU = ? ";
		Object args[] = {vObject.getDataSource(), vObject.getYear(), vObject.getMonth(), 
			 vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(), vObject.getPoolCode()
			 , intReateStart, intReateEnd, avgStart, avgEnd, vObject.getVisionSbu()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(PoolRatesVb vObject){
		String intReateStart = "0";
		String intReateEnd = "0";
		String avgEnd = "0";
		String avgStart = "0";
		if(vObject.getInterestRateStart()!="") 
			intReateStart = vObject.getInterestRateStart();
		if(vObject.getInterestRateEnd()!="") 
			intReateEnd = vObject.getInterestRateEnd();
		if(vObject.getAvgStart()!="") 
			avgStart = vObject.getAvgStart();
		if(vObject.getAvgEnd()!="") 
			avgEnd = vObject.getAvgEnd();
		avgStart = avgStart.replaceAll(",", "");
		avgEnd = avgEnd.replaceAll(",", "");
		String query = "Delete From POOL_RATES_PEND Where " + 
		"DATA_SOURCE = ? " + 
		"And YEAR = ? " + 
		"And MONTH = ? " + 
		"And COUNTRY = ? " + 
		"And LE_BOOK = ? " + 
		"And CURRENCY = ? " + 
		"And POOL_CODE = ? " +
		" And ISNULL(INT_RATE_START,0) = ? " +
		" And ISNULL(INT_RATE_END,0) = ?" +
		" And ISNULL(AVG_START,0) = ? " +
		" And ISNULL(AVG_END,0) = ? " +
		" And VISION_SBU = ? ";
		Object args[] = {vObject.getDataSource(), vObject.getYear(), vObject.getMonth(), 
			 vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(), vObject.getPoolCode()
			 , intReateStart, intReateEnd, avgStart, avgEnd, vObject.getVisionSbu()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(PoolRatesVb vObject, String strOperation)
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
			strErrMsg =  strErrMsg + " POOL_CODE:" + vObject.getPoolCode();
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
	protected String getAuditString(PoolRatesVb vObject)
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

			if(vObject.getPoolCode() != null)
				strAudit.append(vObject.getPoolCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getInterestRateStart() != null)
				strAudit.append(vObject.getInterestRateStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getInterestRateEnd() != null)
				strAudit.append(vObject.getInterestRateEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getAvgStart() != null)
				strAudit.append(vObject.getAvgStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getAvgEnd() != null)
				strAudit.append(vObject.getAvgEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getDebitPoolRate());
			strAudit.append("!|#");
			strAudit.append(vObject.getCreditPoolRate());
			strAudit.append("!|#");
			strAudit.append(vObject.getPoolRateStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPoolRateStatus());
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
			strAudit.append(vObject.getVisionSbuAt());
			strAudit.append("!|#");
			if(vObject.getVisionSbu() != null)
				strAudit.append(vObject.getVisionSbu().trim());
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
	public List<PoolRatesVb> getPoolCodeDescription(PoolRatesVb dObj)
	{
		List<PoolRatesVb> collTemp = null;
		String query = "select POOL_CODE_DESCRIPTION from POOL_CODES where COUNTRY = '"+dObj.getCountry()+"' AND LE_BOOK = '"+dObj.getLeBook()+"' AND POOL_CODE = '"+dObj.getPoolCode()+"'";			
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
