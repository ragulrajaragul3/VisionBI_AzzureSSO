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
import com.vision.vb.LEBookVariablesVb;

public class LeBookVariablesDao extends AbstractDao<LEBookVariablesVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LEBookVariablesVb leBookVariablesVb = new LEBookVariablesVb();
				leBookVariablesVb.setCountry(rs.getString("COUNTRY"));
				leBookVariablesVb.setLeBook(rs.getString("LE_BOOK"));
				leBookVariablesVb.setYear(rs.getString("YEAR"));
				return leBookVariablesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LEBookVariablesVb leBookVariablesVb = new LEBookVariablesVb();
				leBookVariablesVb.setCountry(rs.getString("COUNTRY"));
				leBookVariablesVb.setLeBook(rs.getString("LE_BOOK"));
				leBookVariablesVb.setYear(rs.getString("YEAR"));
				leBookVariablesVb.setMonth(rs.getString("MONTH"));
				leBookVariablesVb.setLastBusinessDate(rs.getString("LAST_BUSINESS_DATE"));
				leBookVariablesVb.setLevStatusNt(rs.getInt("LEV_STATUS_NT"));
				leBookVariablesVb.setLevStatus(rs.getInt("LEV_STATUS"));
				leBookVariablesVb.setDbStatus(rs.getInt("LEV_STATUS"));
				leBookVariablesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				leBookVariablesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				leBookVariablesVb.setMaker(rs.getInt("MAKER"));
				leBookVariablesVb.setVerifier(rs.getInt("VERIFIER"));
				leBookVariablesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				leBookVariablesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				leBookVariablesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return leBookVariablesVb;
			}
		};
		return mapper;
	}
	public List<LEBookVariablesVb> getQueryPopupResults(LEBookVariablesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, " + 
			" TAppr.YEAR" + 
			" From LE_BOOK_VARIABLES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From LE_BOOK_VARIABLES_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.COUNTRY, TPend.LE_BOOK, " + 
			" TPend.YEAR" + 
			" From LE_BOOK_VARIABLES_PEND TPend ");


		try
		{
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
			if (ValidationUtil.isValid(dObj.getLastBusinessDate()))
			{
				params.addElement(dObj.getLastBusinessDate());
				CommonUtils.addToQuery("TAppr.LAST_BUSINESS_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.LAST_BUSINESS_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (dObj.getLevStatus() != -1)
			{
				params.addElement(dObj.getLevStatus());
				CommonUtils.addToQuery("TAppr.LEV_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LEV_STATUS = ?", strBufPending);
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

		String orderBy = " Order By COUNTRY, LE_BOOK, YEAR";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<LEBookVariablesVb> getQueryResults(LEBookVariablesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.YEAR,TAppr.MONTH,Format(TAppr.LAST_BUSINESS_DATE, 'dd-MM-yyyy') LAST_BUSINESS_DATE, " + 
			"TAppr.LEV_STATUS_NT,TAppr.LEV_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From LE_BOOK_VARIABLES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From LE_BOOK_VARIABLES_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " +
			"And TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.MONTH = TPend.MONTH )");

		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.YEAR,TPend.MONTH,Format(TPend.LAST_BUSINESS_DATE, 'dd-MM-yyyy') LAST_BUSINESS_DATE, " + 
			"TPend.LEV_STATUS_NT,TPend.LEV_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From LE_BOOK_VARIABLES_PEND TPend ");

		try
		{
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
			if (ValidationUtil.isValid(dObj.getLastBusinessDate()))
			{
				params.addElement(dObj.getLastBusinessDate());
				CommonUtils.addToQuery("TAppr.LAST_BUSINESS_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.LAST_BUSINESS_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (dObj.getLevStatus() != -1)
			{
				params.addElement(dObj.getLevStatus());
				CommonUtils.addToQuery("TAppr.LEV_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LEV_STATUS = ?", strBufPending);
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

			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR, MONTH";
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

	public List<LEBookVariablesVb> getQueryResultsForReview(LEBookVariablesVb dObj, int intStatus){

		List<LEBookVariablesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.YEAR,TAppr.MONTH,Format(TAppr.LAST_BUSINESS_DATE, 'dd-MM-yyyy') LAST_BUSINESS_DATE, " + 
			"" +
			"TAppr.LEV_STATUS_NT,TAppr.LEV_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LE_BOOK_VARIABLES TAppr " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.YEAR = ?  And TAppr.MONTH = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.YEAR,TPend.MONTH,Format(TPend.LAST_BUSINESS_DATE, 'dd-MM-yyyy') LAST_BUSINESS_DATE, " + 
			"" +
			"TPend.LEV_STATUS_NT,TPend.LEV_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LE_BOOK_VARIABLES_PEND TPend " + 
			"Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.YEAR = ?  And TPend.MONTH = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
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
	protected List<LEBookVariablesVb> selectApprovedRecord(LEBookVariablesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LEBookVariablesVb> doSelectPendingRecord(LEBookVariablesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "LeBookVariables";
		serviceDesc = CommonUtils.getResourceManger().getString("leBookVariables");//"LE Book Variables";
		tableName = "LE_BOOK_VARIABLES";
		childTableName = "LE_BOOK_VARIABLES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(LEBookVariablesVb records){return records.getLevStatus();}

	@Override
	protected void setStatus(LEBookVariablesVb vObject,int status){vObject.setLevStatus(status);}

	@Override
	protected int doInsertionAppr(LEBookVariablesVb vObject){
		String query = "Insert Into LE_BOOK_VARIABLES( " + 
		"COUNTRY, LE_BOOK, YEAR, MONTH, LAST_BUSINESS_DATE, LEV_STATUS_NT, LEV_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYear(),
			 vObject.getMonth(), vObject.getLastBusinessDate(),vObject.getLevStatusNt(), vObject.getLevStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LEBookVariablesVb vObject){
		String query = "Insert Into LE_BOOK_VARIABLES_PEND( " + 
		"COUNTRY, LE_BOOK, YEAR, MONTH, LAST_BUSINESS_DATE, LEV_STATUS_NT, LEV_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYear(),
			 vObject.getMonth(), vObject.getLastBusinessDate(),vObject.getLevStatusNt(), vObject.getLevStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(LEBookVariablesVb vObject){
		String query = "Insert Into LE_BOOK_VARIABLES_PEND( " + 
		"COUNTRY, LE_BOOK, YEAR, MONTH, LAST_BUSINESS_DATE, LEV_STATUS_NT, LEV_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?,  " + 
			"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYear(), 
			 vObject.getMonth(), vObject.getLastBusinessDate() , vObject.getLevStatusNt(), vObject.getLevStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(LEBookVariablesVb vObject){
		String query = "Update LE_BOOK_VARIABLES Set " + 
		"LAST_BUSINESS_DATE = CONVERT(date, ?, 103), LEV_STATUS_NT = ?, LEV_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And YEAR = ? " +
		" And MONTH = ? ";

		Object args[] = {vObject.getLastBusinessDate(), vObject.getLevStatusNt(), vObject.getLevStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getYear(), 
		vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LEBookVariablesVb vObject){
		String query = "Update LE_BOOK_VARIABLES_PEND Set " + 
		" LAST_BUSINESS_DATE = CONVERT(date, ?, 103), LEV_STATUS_NT = ?, LEV_STATUS = ?,"+
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?,"+
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And YEAR = ? " +
		" And MONTH = ? ";

		Object args[] = {vObject.getLastBusinessDate(), vObject.getLevStatusNt(), vObject.getLevStatus(), 
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getYear(), 
		vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(LEBookVariablesVb vObject){
		String query = "Delete From LE_BOOK_VARIABLES Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"YEAR = ? AND " + 
		"MONTH = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYear(), 
			 vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LEBookVariablesVb vObject){
		String query = "Delete From LE_BOOK_VARIABLES_PEND Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"YEAR = ? AND " + 
		"MONTH = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getYear(), 
			 vObject.getMonth()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LEBookVariablesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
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
	protected String getAuditString(LEBookVariablesVb vObject)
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

			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getMonth());
			strAudit.append("!|#");
			if(vObject.getLastBusinessDate() != null)
				strAudit.append(vObject.getLastBusinessDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLevStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLevStatus());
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
