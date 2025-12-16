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
import com.vision.vb.DBPCurrencyRatesDlyVb;
public class DBPCurrencyRatesDlyErrorDao extends AbstractDao<DBPCurrencyRatesDlyVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCurrencyRatesDlyVb dbpCcyRatesDlyErrorsVb = new DBPCurrencyRatesDlyVb();
				dbpCcyRatesDlyErrorsVb.setCountry(rs.getString("COUNTRY"));
				dbpCcyRatesDlyErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpCcyRatesDlyErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpCcyRatesDlyErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpCcyRatesDlyErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpCcyRatesDlyErrorsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpCcyRatesDlyErrorsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPCurrencyRatesDlyVb dbpCcyRatesDlyErrorsVb = new DBPCurrencyRatesDlyVb();
				dbpCcyRatesDlyErrorsVb.setCurrency(rst.getString("CURRENCY"));
				dbpCcyRatesDlyErrorsVb.setYearMonth(rst.getString("YEAR_MONTH"));
				dbpCcyRatesDlyErrorsVb.setOriginalvalue(rst.getString("ORIGINAL_VALUE"));
				dbpCcyRatesDlyErrorsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpCcyRatesDlyErrorsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpCcyRatesDlyErrorsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpCcyRatesDlyErrorsVb.setCountry(rst.getString("COUNTRY"));
				dbpCcyRatesDlyErrorsVb.setCurrencyDescription(rst.getString("CCY_DESCRIPTION"));
				dbpCcyRatesDlyErrorsVb.setLeBook(rst.getString("LE_BOOK"));
				return dbpCcyRatesDlyErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCurrencyRatesDlyVb dbpCcyRatesDlyErrorsVb = new DBPCurrencyRatesDlyVb();
				dbpCcyRatesDlyErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpCcyRatesDlyErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpCcyRatesDlyErrorsVb.setOriginalvalue(rs.getString("ORIGINAL_VALUE"));
				dbpCcyRatesDlyErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpCcyRatesDlyErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpCcyRatesDlyMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCurrencyRatesDlyVb dbpCcyRatesDlyErrorsVb = new DBPCurrencyRatesDlyVb();
				dbpCcyRatesDlyErrorsVb.setCountry(rs.getString("COUNTRY"));
				dbpCcyRatesDlyErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpCcyRatesDlyErrorsVb.setYearMonth(rs.getString("YEAT_MONTH"));
				dbpCcyRatesDlyErrorsVb.setCurrency(rs.getString("CURRENCY"));
				return dbpCcyRatesDlyErrorsVb;
			}
		};
		return mapper;
	}	
	public List<DBPCurrencyRatesDlyVb> getQueryPopupResults(DBPCurrencyRatesDlyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(" SELECT CRDE.COUNTRY,CRDE.LE_BOOK," +
				"CRDE.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = CRDE.ERROR_CODE) ERROR_DESCRIPTION,CRDE.DBP_STATUS,COUNT (CRDE.ERROR_CODE) " +
				"AS ERROR_COUNT FROM CURRENCY_RATES_DAILY_ERRORS CRDE");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(CRDE.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("CRDE.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(CRDE.ERROR_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(CRDE.DBP_STATUS) = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				params.addElement("%" + dObj.getOriginalvalue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(CRDE.ORIGINAL_VALUE) like ?", strBufApprove);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
		String groupBy = " GROUP BY CRDE.DBP_STATUS,CRDE.ERROR_CODE,CRDE.COUNTRY,CRDE.LE_BOOK ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY COUNTRY,LE_BOOK,ERROR_CODE,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPCurrencyRatesDlyVb> getQueryResults(DBPCurrencyRatesDlyVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("032".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT B.CURRENCY,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.CURRENCY) AS CCY_DESCRIPTION,"
					+"B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.ORIGINAL_VALUE) AS REF_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK FROM  CURRENCY_RATES_DAILY_ERRORS B "
					+"JOIN CURRENCY_RATES_DAILY A ON A.CURRENCY = B.CURRENCY AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.YEAR_MONTH=B.YEAR_MONTH "
					+"WHERE B.ERROR_CODE = '032'");
		}
		else if ("032-COL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT B.CURRENCY,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.CURRENCY) AS CCY_DESCRIPTION,"
					+"B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.ORIGINAL_VALUE) AS REF_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK FROM  CURRENCY_RATES_DAILY_ERRORS B "
					+"JOIN CURRENCY_RATES_DAILY A ON A.CURRENCY = B.CURRENCY AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.YEAR_MONTH=B.YEAR_MONTH "
					+"WHERE B.ERROR_CODE = '032-COL'");
			
		}
		else if ("032-ACB".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT B.CURRENCY,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.CURRENCY) AS CCY_DESCRIPTION,"
					+"B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.ORIGINAL_VALUE) AS REF_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK FROM  CURRENCY_RATES_DAILY_ERRORS B "
					+"JOIN CURRENCY_RATES_DAILY A ON A.CURRENCY = B.CURRENCY AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.YEAR_MONTH=B.YEAR_MONTH "
					+"WHERE B.ERROR_CODE = '032-ACB'");
		}
		else if ("032-MIS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT B.CURRENCY,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.CURRENCY) AS CCY_DESCRIPTION,"
					+"B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY = B.ORIGINAL_VALUE) AS REF_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK FROM  CURRENCY_RATES_DAILY_ERRORS B "
					+"JOIN CURRENCY_RATES_DAILY A ON A.CURRENCY = B.CURRENCY AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.YEAR_MONTH=B.YEAR_MONTH "
					+"WHERE B.ERROR_CODE = '032-'");
		}else{
			return null;
		}
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry())){
				strBufApprove.append(" AND B.COUNTRY = '"+dObj.getCountry()+"'");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				strBufApprove.append(" AND B.LE_BOOK ='"+dObj.getLeBook()+"'");
			}
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}			
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalvalue()+"%'");
			}
			orderBy = " ORDER BY YEAR_MONTH,CURRENCY ";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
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
		serviceName = "CurrencyRatesDly";
		serviceDesc = "DBP Currency Rates Dly";
		tableName = "CURRENCY_RATES_DLY_ERRORS";
		childTableName = "CURRENCY_RATES_DLY_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPCurrencyRatesDlyVb> getQueryResultsForErrors(DBPCurrencyRatesDlyVb dObj){

		List<DBPCurrencyRatesDlyVb> collTemp = null;
		String strQuery = new String("SELECT B.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) " +
		"ERROR_DESCRIPTION FROM CURRENCY_RATES_DAILY_ERRORS B WHERE B.CURRENCY= '"+dObj.getCurrency()+"' AND B.COUNTRY = '"+dObj.getCountry()+"' " +
		"AND B.LE_BOOK ='"+dObj.getLeBook()+"' AND B.YEAR_MONTH ='"+dObj.getYearMonth()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpErrorMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForErrors Exception :   ");
			return null;
		}
	}	
	public List<DBPCurrencyRatesDlyVb> getQueryResultsForCcyRatesDly(DBPCurrencyRatesDlyVb dObj){

		final String currentMonth = dObj.getYearMonth().substring(4, 6);
		final String currentYear = dObj.getYearMonth().substring(0, 4);		
		String strQuery = new String("select * from CURRENCY_RATES_DAILY where currency='"+dObj.getCurrency()+"' AND COUNTRY='"+dObj.getCountry()+"' " +
		"AND LE_BOOK='"+dObj.getLeBook()+"' AND YEAR_MONTH = '"+dObj.getYearMonth()+"'");
		try
		{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
					List<DBPCurrencyRatesDlyVb> lCurrencyRatesDaily = new java.util.ArrayList<DBPCurrencyRatesDlyVb>();
					String sufix = "RATE_";
					if(rs.next()){
						for(int count = 1; count <= 31; count++){
							DBPCurrencyRatesDlyVb lCurrencyRatesDailyVb = new DBPCurrencyRatesDlyVb();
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
			return (List<DBPCurrencyRatesDlyVb>) getJdbcTemplate().query(strQuery.toString(), mapper);			
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForCcyRatesDly Exception :   ");
			return null;
		}
	}	
}

