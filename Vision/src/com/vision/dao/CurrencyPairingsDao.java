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
import com.vision.vb.CurrencyPairingsVb;

public class CurrencyPairingsDao extends AbstractDao<CurrencyPairingsVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyPairingsVb currencyPairingsVb = new CurrencyPairingsVb();
				currencyPairingsVb.setForeignCcy(rs.getString("FOREIGN_CCY"));
				currencyPairingsVb.setLocalCcy(rs.getString("LOCAL_CCY"));
				currencyPairingsVb.setCurrencyDesc(rs.getString("CCY_DESCRIPTION"));
				return currencyPairingsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrencyPairingsVb currencyPairingsVb = new CurrencyPairingsVb();
				currencyPairingsVb.setForeignCcy(rs.getString("FOREIGN_CCY"));
				currencyPairingsVb.setLocalCcy(rs.getString("LOCAL_CCY"));
				currencyPairingsVb.setEffectiveDate(rs.getString("EFFECTIVE_DATE"));
				currencyPairingsVb.setCcyConversion(rs.getString("CCY_CONVERSION"));
				currencyPairingsVb.setQuotation(rs.getString("QUOTATION"));
				currencyPairingsVb.setCcyPairStatusNt(rs.getInt("CCY_PAIR_STATUS_NT"));
				currencyPairingsVb.setCcyPairStatus(rs.getInt("CCY_PAIR_STATUS"));
				currencyPairingsVb.setDbStatus(rs.getInt("CCY_PAIR_STATUS"));
				currencyPairingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				currencyPairingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				currencyPairingsVb.setMaker(rs.getInt("MAKER"));
				currencyPairingsVb.setVerifier(rs.getInt("VERIFIER"));
				currencyPairingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				currencyPairingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				currencyPairingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return currencyPairingsVb;
			}
		};
		return mapper;
	}

	public List<CurrencyPairingsVb> getQueryPopupResults(CurrencyPairingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.FOREIGN_CCY, " + 
			" TAppr.LOCAL_CCY, CC.CCY_DESCRIPTION " + 
			" From CURRENCY_PAIRINGS TAppr JOIN CURRENCIES CC on CC.CURRENCY = TAppr.FOREIGN_CCY ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From CURRENCY_PAIRINGS_PEND TPend Where " + 
			"TAppr.FOREIGN_CCY = TPend.FOREIGN_CCY " + 
			"And TAppr.LOCAL_CCY = TPend.LOCAL_CCY " + 
			"And TAppr.EFFECTIVE_DATE = TPend.EFFECTIVE_DATE) " );

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.FOREIGN_CCY, " + 
			" TPend.LOCAL_CCY, CC.CCY_DESCRIPTION" + 
			" From CURRENCY_PAIRINGS_PEND TPend JOIN CURRENCIES CC on CC.CURRENCY = TPend.FOREIGN_CCY ");


		try
		{
			if (ValidationUtil.isValid(dObj.getForeignCcy()))
			{
				params.addElement("%" + dObj.getForeignCcy().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FOREIGN_CCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FOREIGN_CCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLocalCcy()))
			{
				params.addElement("%" + dObj.getLocalCcy().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LOCAL_CCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LOCAL_CCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEffectiveDate()))
			{
				params.addElement(dObj.getEffectiveDate());
				CommonUtils. addToQuery("TAppr.EFFECTIVE_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.EFFECTIVE_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCcyConversion()) && !"-1".equalsIgnoreCase(dObj.getCcyConversion()))
			{
				params.addElement(dObj.getCcyConversion());
				CommonUtils.addToQuery("TAppr.CCY_CONVERSION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_CONVERSION = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getQuotation()) && !"-1".equalsIgnoreCase(dObj.getQuotation()))
			{
				params.addElement(dObj.getQuotation());
				CommonUtils.addToQuery("TAppr.QUOTATION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.QUOTATION = ?", strBufPending);
			}
			if (dObj.getCcyPairStatus() != -1)
			{
				params.addElement(dObj.getCcyPairStatus());
				CommonUtils.addToQuery("TAppr.CCY_PAIR_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_PAIR_STATUS = ?", strBufPending);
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

		String orderBy = " Order By FOREIGN_CCY, LOCAL_CCY ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<CurrencyPairingsVb> getQueryResults(CurrencyPairingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FOREIGN_CCY,TAppr.LOCAL_CCY, " + 
			"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE,TAppr.CCY_CONVERSION, " + 
			"TAppr.QUOTATION,TAppr.CCY_PAIR_STATUS_NT,TAppr.CCY_PAIR_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CURRENCY_PAIRINGS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From CURRENCY_PAIRINGS_PEND TPend Where " + 
			"TAppr.FOREIGN_CCY = TPend.FOREIGN_CCY " + 
			"And TAppr.LOCAL_CCY = TPend.LOCAL_CCY " + 
			"And TAppr.EFFECTIVE_DATE = TPend.EFFECTIVE_DATE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.FOREIGN_CCY,TPend.LOCAL_CCY, " + 
			"Format(TPend.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE,TPend.CCY_CONVERSION, " + 
			"TPend.QUOTATION,TPend.CCY_PAIR_STATUS_NT,TPend.CCY_PAIR_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CURRENCY_PAIRINGS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getForeignCcy()))
			{
				params.addElement("%" + dObj.getForeignCcy().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FOREIGN_CCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FOREIGN_CCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLocalCcy()))
			{
				params.addElement("%" + dObj.getLocalCcy().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LOCAL_CCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LOCAL_CCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEffectiveDate()))
			{
				params.addElement(dObj.getEffectiveDate());
				CommonUtils. addToQuery("TAppr.EFFECTIVE_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.EFFECTIVE_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCcyConversion()) && !"-1".equalsIgnoreCase(dObj.getCcyConversion()))
			{
				params.addElement(dObj.getCcyConversion());
				CommonUtils.addToQuery("TAppr.CCY_CONVERSION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_CONVERSION = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getQuotation()) && !"-1".equalsIgnoreCase(dObj.getQuotation()))
			{
				params.addElement(dObj.getQuotation());
				CommonUtils.addToQuery("TAppr.QUOTATION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.QUOTATION = ?", strBufPending);
			}
			if (dObj.getCcyPairStatus() != -1)
			{
				params.addElement(dObj.getCcyPairStatus());
				CommonUtils.addToQuery("TAppr.CCY_PAIR_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_PAIR_STATUS = ?", strBufPending);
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
		
			String orderBy = " Order By FOREIGN_CCY, LOCAL_CCY, EFFECTIVE_DATE";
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

	public List<CurrencyPairingsVb> getQueryResultsForReview(CurrencyPairingsVb dObj, int intStatus){

		List<CurrencyPairingsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FOREIGN_CCY,TAppr.LOCAL_CCY, " + 
			"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE," +
			"TAppr.CCY_CONVERSION, " + 
			"TAppr.QUOTATION,TAppr.CCY_PAIR_STATUS_NT,TAppr.CCY_PAIR_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CURRENCY_PAIRINGS TAppr " + 
			"Where TAppr.FOREIGN_CCY = ?  And TAppr.LOCAL_CCY = ?  And TAppr.EFFECTIVE_DATE = CONVERT(date, ?, 103) ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FOREIGN_CCY,TPend.LOCAL_CCY, " + 
			"Format(TPend.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE," +
			"TPend.CCY_CONVERSION, " + 
			"TPend.QUOTATION,TPend.CCY_PAIR_STATUS_NT,TPend.CCY_PAIR_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CURRENCY_PAIRINGS_PEND TPend " + 
			"Where TPend.FOREIGN_CCY = ?  And TPend.LOCAL_CCY = ?  And TPend.EFFECTIVE_DATE = CONVERT(date, ?, 103) ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getForeignCcy());	//[FOREIGN_CCY]
		objParams[1] = new String(dObj.getLocalCcy());	//[LOCAL_CCY]
		objParams[2] = new String(dObj.getEffectiveDate());	//[EFFECTIVE_DATE]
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
		}
		return null;
	}
	@Override
	protected List<CurrencyPairingsVb> selectApprovedRecord(CurrencyPairingsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<CurrencyPairingsVb> doSelectPendingRecord(CurrencyPairingsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "CurrencyPairings";
		serviceDesc = CommonUtils.getResourceManger().getString("currencyPairings");
		tableName = "CURRENCY_PAIRINGS";
		childTableName = "CURRENCY_PAIRINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(CurrencyPairingsVb records){return records.getCcyPairStatus();}

	@Override
	protected void setStatus(CurrencyPairingsVb vObject,int status){vObject.setCcyPairStatus(status);}

	@Override
	protected int doInsertionAppr(CurrencyPairingsVb vObject){
		String query = "Insert Into CURRENCY_PAIRINGS( " + 
		"FOREIGN_CCY, LOCAL_CCY, EFFECTIVE_DATE, CCY_CONVERSION, QUOTATION, CCY_PAIR_STATUS_NT, " + 
			" CCY_PAIR_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate(),
			 vObject.getCcyConversion(), vObject.getQuotation(), vObject.getCcyPairStatusNt(),
			 vObject.getCcyPairStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(CurrencyPairingsVb vObject){
		String query = "Insert Into CURRENCY_PAIRINGS_PEND( " + 
		"FOREIGN_CCY, LOCAL_CCY, EFFECTIVE_DATE, CCY_CONVERSION, QUOTATION, CCY_PAIR_STATUS_NT, " + 
			" CCY_PAIR_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate(),
			 vObject.getCcyConversion(), vObject.getQuotation(), vObject.getCcyPairStatusNt(),
			 vObject.getCcyPairStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(CurrencyPairingsVb vObject){
		String query = "Insert Into CURRENCY_PAIRINGS_PEND( " + 
		"FOREIGN_CCY, LOCAL_CCY, EFFECTIVE_DATE, CCY_CONVERSION, QUOTATION, CCY_PAIR_STATUS_NT, " + 
			" CCY_PAIR_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate(), 
			 vObject.getCcyConversion(), vObject.getQuotation(), vObject.getCcyPairStatusNt(), 
			 vObject.getCcyPairStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(CurrencyPairingsVb vObject){
		String query = "Update CURRENCY_PAIRINGS Set " + 
		"CCY_CONVERSION = ?, QUOTATION = ?, CCY_PAIR_STATUS_NT = ?, CCY_PAIR_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FOREIGN_CCY = ? " +
		" And LOCAL_CCY = ? " +
		" And EFFECTIVE_DATE = CONVERT(date, ?, 103) ";

		Object args[] = {vObject.getCcyConversion(), vObject.getQuotation(), vObject.getCcyPairStatusNt(),
		vObject.getCcyPairStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(CurrencyPairingsVb vObject){
		String query = "Update CURRENCY_PAIRINGS_PEND Set " + 
		"CCY_CONVERSION = ?, QUOTATION = ?, CCY_PAIR_STATUS_NT = ?, CCY_PAIR_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FOREIGN_CCY = ? " +
		" And LOCAL_CCY = ? " +
		" And EFFECTIVE_DATE = CONVERT(date, ?, 103) ";

		Object args[] = {vObject.getCcyConversion(), vObject.getQuotation(), vObject.getCcyPairStatusNt(),
		vObject.getCcyPairStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(CurrencyPairingsVb vObject){
		String query = "Delete From CURRENCY_PAIRINGS Where " + 
		"FOREIGN_CCY = ? AND " + 
		"LOCAL_CCY = ? AND " + 
		"EFFECTIVE_DATE =CONVERT(date, ?, 103) " ;

		Object args[] = {vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(CurrencyPairingsVb vObject){
		String query = "Delete From CURRENCY_PAIRINGS_PEND Where " + 
		"FOREIGN_CCY = ? AND " + 
		"LOCAL_CCY = ? AND " + 
		"EFFECTIVE_DATE = CONVERT(date, ?, 103) " ;

		Object args[] = {vObject.getForeignCcy(), vObject.getLocalCcy(), vObject.getEffectiveDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(CurrencyPairingsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " FOREIGN_CCY:" + vObject.getForeignCcy();
			strErrMsg =  strErrMsg + " LOCAL_CCY:" + vObject.getLocalCcy();
			strErrMsg =  strErrMsg + " EFFECTIVE_DATE:" + vObject.getEffectiveDate();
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
	protected String getAuditString(CurrencyPairingsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getForeignCcy() != null)
				strAudit.append(vObject.getForeignCcy().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLocalCcy() != null)
				strAudit.append(vObject.getLocalCcy().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getEffectiveDate() != null)
				strAudit.append(vObject.getEffectiveDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCcyConversion() != null)
				strAudit.append(vObject.getCcyConversion().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getQuotation());
			strAudit.append("!|#");
			strAudit.append(vObject.getCcyPairStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCcyPairStatus());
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
