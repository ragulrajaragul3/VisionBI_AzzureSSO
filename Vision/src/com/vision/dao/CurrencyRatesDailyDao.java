package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.CurrencyRatesDailyVb;


public class CurrencyRatesDailyDao extends AbstractDao<CurrencyRatesDailyVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyRatesDailyVb currencyRatesDailyVb = new CurrencyRatesDailyVb();
				currencyRatesDailyVb.setCurrency(rs.getString(1));
				currencyRatesDailyVb.setRateStartMonth(rs.getString(2));
				return currencyRatesDailyVb;
			}
		};
		return mapper;
	}

	public List<CurrencyRatesDailyVb> getQueryResults(CurrencyRatesDailyVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		String category="";
		setServiceDefaults();
		category="TAppr.RATE_"+dObj.getCurrencyDate();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.Currency, "+ category + "  From CURRENCY_RATES_DAILY TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getYearMonth()))
			{
				params.addElement(dObj.getYearMonth());
				CommonUtils.addToQuery("TAppr.YEAR_MONTH = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
			}
			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, CURRENCY";
			return getJdbcTemplate().query(strBufApprove.toString() + orderBy,params.toArray(), getMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<CurrencyRatesDailyVb> getQueryResultsByCurrency(CurrencyRatesDailyVb dObj){
		Vector<Object> params = new Vector<Object>();
		final String sufix = "TAppr.RATE_";
		String category="";
		final String currentMonth = dObj.getYearMonth().substring(4, 6);
		final String currentYear = dObj.getYearMonth().substring(0, 4); 
		final int day= dObj.getIntDay();
		for(int count = 1; count <= day; count++){
			if(count <=9) category += sufix+ "0"+count +", ";
			else category += sufix+count +", ";
			
		}
		category =category.substring(0,(category.length()-2));
		StringBuffer strBufApprove = new StringBuffer(" Select  "+ category  + "  From CURRENCY_RATES_DAILY TAppr ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getYearMonth()))
			{
				params.addElement(dObj.getYearMonth());
				CommonUtils.addToQuery("TAppr.YEAR_MONTH = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRateStartMonth()))
			{
				params.addElement(dObj.getRateStartMonth());
				CommonUtils.addToQuery("TAppr.RATE_START_MONTH = ?", strBufApprove);
			}

			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, CURRENCY";
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<CurrencyRatesDailyVb> lCurrencyRatesDaily = new java.util.ArrayList<CurrencyRatesDailyVb>();
					String sufix = "RATE_";
					if(rs.next()){
						for(int count = 1; count <= day; count++){
							CurrencyRatesDailyVb lCurrencyRatesDailyVb = new CurrencyRatesDailyVb();
							if(count <=9){
								lCurrencyRatesDailyVb.setRateStartMonth(rs.getString(sufix+ "0"+count));
								lCurrencyRatesDailyVb.setCcyRatesDate("0"+count+"-"+currentMonth+"-"+currentYear);
							}else{
								lCurrencyRatesDailyVb.setRateStartMonth(rs.getString(sufix+ count));
								lCurrencyRatesDailyVb.setCcyRatesDate(count+"-"+currentMonth+"-"+currentYear);
							}
							lCurrencyRatesDaily.add(lCurrencyRatesDailyVb);
						}
					}	
					return lCurrencyRatesDaily;
				}
			};
			return (List<CurrencyRatesDailyVb>) getJdbcTemplate().query(strBufApprove.toString() + orderBy,params.toArray(), mapper);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "CurrencyRatesDaily";
		serviceDesc = CommonUtils.getResourceManger().getString("CurrencyRatesDaily");
		tableName = "CURRENCY_RATES_DAILY";
		childTableName = "CURRENCY_RATES_DAILY";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
