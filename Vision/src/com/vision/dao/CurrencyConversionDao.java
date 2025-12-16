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
import com.vision.vb.CurrencyConversionVb;

public class CurrencyConversionDao extends AbstractDao<CurrencyConversionVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyConversionVb currencyConversionVb = new CurrencyConversionVb();
				currencyConversionVb.setCountry(rs.getString("COUNTRY"));
				currencyConversionVb.setLeBook(rs.getString("LE_BOOK"));
				currencyConversionVb.setLeBookDesc(rs.getString("LEB_Description"));
				return currencyConversionVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyConversionVb currencyConversionVb = new CurrencyConversionVb();
				currencyConversionVb.setCcyConvStatus(rs.getInt("CCY_CONV_STATUS"));
				currencyConversionVb.setDbStatus(rs.getInt("CCY_CONV_STATUS"));
				currencyConversionVb.setCountry(rs.getString("COUNTRY"));
				currencyConversionVb.setLeBook(rs.getString("LE_BOOK"));
				currencyConversionVb.setCurrency(rs.getString("CURRENCY"));
				currencyConversionVb.setExternalCcy(rs.getString("EXTERNAL_CCY"));
				currencyConversionVb.setCcyConvStatusNt(rs.getInt("CCY_CONV_STATUS_NT"));
				currencyConversionVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				currencyConversionVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				currencyConversionVb.setMaker(rs.getInt("MAKER"));
				currencyConversionVb.setVerifier(rs.getInt("VERIFIER"));
				currencyConversionVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				currencyConversionVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				currencyConversionVb.setDateCreation(rs.getString("DATE_CREATION"));
				return currencyConversionVb;
			}
		};
		return mapper;
	}

	public List<CurrencyConversionVb> getQueryPopupResults(CurrencyConversionVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, LE.LEB_Description"+
			" From CURRENCY_CONVERSION TAppr JOIN LE_Book LE ON LE.COUNTRY = TAppr.COUNTRY AND " +
				" TAppr.LE_BOOK=LE.LE_BOOK  ");
		String strWhereNotExists = new String("  Not Exists (Select 'X' From CURRENCY_CONVERSION_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY "+
			"And TAppr.LE_BOOK = TPend.LE_BOOK " +
			"And TAppr.CURRENCY = TPend.CURRENCY " +
			"And TAppr.EXTERNAL_CCY = TPend.EXTERNAL_CCY ) ");
		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.COUNTRY,TPend.LE_BOOK, LE.LEB_Description" +
			" From CURRENCY_CONVERSION_PEND TPend JOIN LE_Book LE ON LE.COUNTRY = TPend.COUNTRY AND " +
			" TPend.LE_BOOK=LE.LE_BOOK ");


		try
		{
			if (dObj.getCcyConvStatus()!=-1)
			{
				params.addElement(dObj.getCcyConvStatus());
				CommonUtils.addToQuery("UPPER(TAppr.CCY_CONV_STATUS) = ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CCY_CONV_STATUS) = ?", strBufPending);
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
			if (ValidationUtil.isValid(dObj.getExternalCcy()))
			{
				params.addElement("%" + dObj.getExternalCcy().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.EXTERNAL_CCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.EXTERNAL_CCY) like ?", strBufPending);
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

		String orderBy = " Order By COUNTRY, LE_BOOK";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<CurrencyConversionVb> getQueryResults(CurrencyConversionVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CCY_CONV_STATUS,TAppr.COUNTRY, " + 
			"TAppr.LE_BOOK,TAppr.CURRENCY,TAppr.EXTERNAL_CCY,TAppr.CCY_CONV_STATUS_NT,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CURRENCY_CONVERSION TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From CURRENCY_CONVERSION_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.CURRENCY = TPend.CURRENCY " + 
			"And TAppr.EXTERNAL_CCY = TPend.EXTERNAL_CCY )");

		StringBuffer strBufPending = new StringBuffer("Select TPend.CCY_CONV_STATUS,TPend.COUNTRY, "+
			"TPend.LE_BOOK,TPend.CURRENCY,TPend.EXTERNAL_CCY,TPend.CCY_CONV_STATUS_NT,TPend.RECORD_INDICATOR_NT, "+
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, "+
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CURRENCY_CONVERSION_PEND TPend ");

		try
		{
			if (dObj.getCcyConvStatus()!=-1)
			{
				params.addElement(dObj.getCcyConvStatus());
				CommonUtils.addToQuery("TAppr.CCY_CONV_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_CONV_STATUS = ?", strBufPending);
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
			if (ValidationUtil.isValid(dObj.getExternalCcy()))
			{
				params.addElement("%" + dObj.getExternalCcy().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.EXTERNAL_CCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.EXTERNAL_CCY) like ?", strBufPending);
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

			String orderBy = " Order By COUNTRY, LE_BOOK, CURRENCY, EXTERNAL_CCY";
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

	public List<CurrencyConversionVb> getQueryResultsForReview(CurrencyConversionVb dObj, int intStatus){

		List<CurrencyConversionVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.CCY_CONV_STATUS,TAppr.COUNTRY, "+
			"TAppr.LE_BOOK,TAppr.CURRENCY,TAppr.EXTERNAL_CCY,TAppr.CCY_CONV_STATUS_NT,TAppr.RECORD_INDICATOR_NT, "+
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CURRENCY_CONVERSION TAppr "+
			" Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.CURRENCY = ?  And TAppr.EXTERNAL_CCY = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.CCY_CONV_STATUS,TPend.COUNTRY,TPend.LE_BOOK," +
			"TPend.CURRENCY,TPend.EXTERNAL_CCY,TPend.CCY_CONV_STATUS_NT,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR," +
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CURRENCY_CONVERSION_PEND TPend "+
			" Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.CURRENCY = ?  And TPend.EXTERNAL_CCY = ? ");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = dObj.getCountry();	//[COUNTRY]
			objParams[1] = dObj.getLeBook();	//[LE_BOOK]
			objParams[2] = dObj.getCurrency();	//[CURRENCY]
			objParams[3] = dObj.getExternalCcy();	//[EXTERNAL_CCY]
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
	protected List<CurrencyConversionVb> selectApprovedRecord(CurrencyConversionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<CurrencyConversionVb> doSelectPendingRecord(CurrencyConversionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "CurrencyConversion";
		serviceDesc = CommonUtils.getResourceManger().getString("currencyConversion");
		tableName = "CURRENCY_CONVERSION";
		childTableName = "CURRENCY_CONVERSION";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(CurrencyConversionVb records){return records.getCcyConvStatus();}

	@Override
	protected void setStatus(CurrencyConversionVb vObject,int status){vObject.setCcyConvStatus(status);}

	@Override
	protected int doInsertionAppr(CurrencyConversionVb vObject){
	String query = "Insert Into CURRENCY_CONVERSION( "+
		"CCY_CONV_STATUS, COUNTRY, LE_BOOK, CURRENCY, EXTERNAL_CCY, CCY_CONV_STATUS_NT, RECORD_INDICATOR_NT,"+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCcyConvStatus(), vObject.getCountry(), vObject.getLeBook(),
		vObject.getCurrency(), vObject.getExternalCcy(), vObject.getCcyConvStatusNt(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(CurrencyConversionVb vObject){
	String query = "Insert Into CURRENCY_CONVERSION_PEND("+
		"CCY_CONV_STATUS, COUNTRY, LE_BOOK, CURRENCY, EXTERNAL_CCY, CCY_CONV_STATUS_NT, RECORD_INDICATOR_NT,"+
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCcyConvStatus(), vObject.getCountry(), vObject.getLeBook(),
		vObject.getCurrency(), vObject.getExternalCcy(), vObject.getCcyConvStatusNt(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(CurrencyConversionVb vObject){
	String query = "Insert Into CURRENCY_CONVERSION_PEND( " +
		"CCY_CONV_STATUS, COUNTRY, LE_BOOK, CURRENCY, EXTERNAL_CCY, CCY_CONV_STATUS_NT, RECORD_INDICATOR_NT," +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), " +
		"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCcyConvStatus(), vObject.getCountry(), vObject.getLeBook(),
		vObject.getCurrency(), vObject.getExternalCcy(), vObject.getCcyConvStatusNt(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(CurrencyConversionVb vObject){
		String query = "Update CURRENCY_CONVERSION Set " +
		"CCY_CONV_STATUS = ?, CCY_CONV_STATUS_NT = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? " +
		"And LE_BOOK = ? " +
		"And CURRENCY = ? " + 
		"And EXTERNAL_CCY = ? ";

		Object args[] = {vObject.getCcyConvStatus(), vObject.getCcyConvStatusNt(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(), vObject.getExternalCcy()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(CurrencyConversionVb vObject){
		String query = "Update CURRENCY_CONVERSION_PEND Set " +
		"CCY_CONV_STATUS = ?, CCY_CONV_STATUS_NT = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? " +
		"And LE_BOOK = ? " +
		"And CURRENCY = ? " + 
		"And EXTERNAL_CCY = ? ";

		Object args[] = {vObject.getCcyConvStatus(), vObject.getCcyConvStatusNt(), vObject.getRecordIndicatorNt(),
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(), vObject.getExternalCcy()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(CurrencyConversionVb vObject){
		String query = "Delete From CURRENCY_CONVERSION Where "+
		"COUNTRY = ? " +
		"And LE_BOOK = ? " +
		"And CURRENCY = ? " +
		"And EXTERNAL_CCY = ? ";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(),vObject.getExternalCcy()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(CurrencyConversionVb vObject){
		String query = "Delete From CURRENCY_CONVERSION_PEND Where " +
		"COUNTRY = ? " +
		"And LE_BOOK = ? " +
		"And CURRENCY = ? " + 
		"And EXTERNAL_CCY = ? ";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getCurrency(),
		vObject.getExternalCcy()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(CurrencyConversionVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " CURRENCY:" + vObject.getCurrency();
			strErrMsg =  strErrMsg + " EXTERNAL_CCY:" + vObject.getExternalCcy();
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
	protected String getAuditString(CurrencyConversionVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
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

			if(vObject.getExternalCcy() != null)
				strAudit.append(vObject.getExternalCcy().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCcyConvStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCcyConvStatus());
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
