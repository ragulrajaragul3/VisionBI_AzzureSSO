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
import com.vision.vb.PartialBaseLineVb;

public class PartialBaselineDao extends AbstractDao<PartialBaseLineVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PartialBaseLineVb partialBaselineVb = new PartialBaseLineVb();
				partialBaselineVb.setCountry(rs.getString("COUNTRY"));
				partialBaselineVb.setLeBook(rs.getString("LE_BOOK"));
				partialBaselineVb.setRunDate(rs.getString("RUN_Date"));
				return partialBaselineVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PartialBaseLineVb partialBaselineVb = new PartialBaseLineVb();
				partialBaselineVb.setCountry(rs.getString("COUNTRY"));
				partialBaselineVb.setLeBook(rs.getString("LE_BOOK"));
				partialBaselineVb.setVisionGl(rs.getString("VISION_GL"));
				partialBaselineVb.setRunStatusAt(rs.getInt("RUN_STATUS_AT"));
				partialBaselineVb.setRunStatus(rs.getString("RUN_STATUS"));
				partialBaselineVb.setRunDate(rs.getString("RUN_DATE"));
				partialBaselineVb.setBaselineStatusNt(rs.getInt("BASELINE_STATUS_NT"));
				partialBaselineVb.setBaselineStatus(rs.getInt("BASELINE_STATUS"));
				partialBaselineVb.setDbStatus(rs.getInt("BASELINE_STATUS"));
				partialBaselineVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				partialBaselineVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				partialBaselineVb.setMaker(rs.getInt("MAKER"));
				partialBaselineVb.setVerifier(rs.getInt("VERIFIER"));
				partialBaselineVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				partialBaselineVb.setDateCreation(rs.getString("DATE_CREATION"));
				partialBaselineVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return partialBaselineVb;
			}
		};
		return mapper;
	}

	public List<PartialBaseLineVb> getQueryPopupResults(PartialBaseLineVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, " + 
			" Format(TAppr.RUN_DATE, 'dd-MM-yyyy') RUN_DATE" + 
			" From PARTIAL_BASELINE TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PARTIAL_BASELINE_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.VISION_GL = TPend.VISION_GL " + 
			"And TAppr.RUN_DATE = TPend.RUN_DATE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.COUNTRY, TPend.LE_BOOK, " + 
			" Format(TPend.RUN_DATE, 'dd-MM-yyyy') RUN_DATE" + 
			" From PARTIAL_BASELINE_PEND TPend ");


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
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_GL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRunStatus()) && !"-1".equalsIgnoreCase(dObj.getRunStatus()))
			{
				params.addElement(dObj.getRunStatus());
				CommonUtils.addToQuery("UPPER(TAppr.RUN_STATUS) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RUN_STATUS) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRunDate()))
			{
				params.addElement(dObj.getRunDate());
				CommonUtils. addToQuery("TAppr.RUN_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.RUN_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}			
			if (dObj.getBaselineStatus() != -1)
			{
				params.addElement(dObj.getBaselineStatus());
				CommonUtils.addToQuery("TAppr.BASELINE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BASELINE_STATUS = ?", strBufPending);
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

		String orderBy = " Order By COUNTRY, LE_BOOK, RUN_Date";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<PartialBaseLineVb> getQueryResults(PartialBaseLineVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.VISION_GL,TAppr.RUN_STATUS_AT,TAppr.RUN_STATUS,Format(TAppr.RUN_DATE, 'dd-MM-yyyy') RUN_DATE, " + 
			"TAppr.BASELINE_STATUS_NT,TAppr.BASELINE_STATUS,TAppr.RECORD_INDICATOR,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED From PARTIAL_BASELINE TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PARTIAL_BASELINE_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.VISION_GL = TPend.VISION_GL " + 
			"And TAppr.RUN_DATE = TPend.RUN_DATE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.VISION_GL,TPend.RUN_STATUS_AT,TPend.RUN_STATUS,Format(TPend.RUN_DATE, 'dd-MM-yyyy') RUN_DATE, " + 
			"TPend.BASELINE_STATUS_NT,TPend.BASELINE_STATUS,TPend.RECORD_INDICATOR,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED From PARTIAL_BASELINE_PEND TPend ");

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
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VISION_GL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRunStatus()) && !"-1".equalsIgnoreCase(dObj.getRunStatus()))
			{
				params.addElement(dObj.getRunStatus());
				CommonUtils.addToQuery("UPPER(TAppr.RUN_STATUS) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RUN_STATUS) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRunDate()))
			{
				params.addElement(dObj.getRunDate());
				CommonUtils. addToQuery("TAppr.RUN_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.RUN_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}
			if (dObj.getBaselineStatus() != -1)
			{
				params.addElement(dObj.getBaselineStatus());
				CommonUtils.addToQuery("TAppr.BASELINE_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BASELINE_STATUS like ?", strBufPending);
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

			String orderBy = " Order By COUNTRY, LE_BOOK, VISION_GL, RUN_DATE";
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

	public List<PartialBaseLineVb> getQueryResultsForReview(PartialBaseLineVb dObj, int intStatus){

		List<PartialBaseLineVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.VISION_GL,TAppr.RUN_STATUS_AT,TAppr.RUN_STATUS,Format(TAppr.RUN_DATE, 'dd-MM-yyyy') RUN_DATE, " + 
			"TAppr.BASELINE_STATUS_NT,TAppr.BASELINE_STATUS,TAppr.RECORD_INDICATOR,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED" +
			" From PARTIAL_BASELINE TAppr " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.VISION_GL = ?  And TAppr.RUN_DATE = CONVERT(date, ?, 103) ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.VISION_GL,TPend.RUN_STATUS_AT,TPend.RUN_STATUS,Format(TPend.RUN_DATE, 'dd-MM-yyyy') RUN_DATE, " + 
			"TPend.BASELINE_STATUS_NT,TPend.BASELINE_STATUS,TPend.RECORD_INDICATOR,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED" +
			" From PARTIAL_BASELINE_PEND TPend " + 
			"Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.VISION_GL = ?  And TPend.RUN_DATE = CONVERT(date, ?, 103) ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getVisionGl());	//[VISION_GL]
		objParams[3] = new String(dObj.getRunDate());	//[RUN_DATE]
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
	protected List<PartialBaseLineVb> selectApprovedRecord(PartialBaseLineVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<PartialBaseLineVb> doSelectPendingRecord(PartialBaseLineVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "PartialBaseline";
		serviceDesc = CommonUtils.getResourceManger().getString("partialBaseLine");
		tableName = "PARTIAL_BASELINE";
		childTableName = "PARTIAL_BASELINE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(PartialBaseLineVb records){return records.getBaselineStatus();}

	@Override
	protected void setStatus(PartialBaseLineVb vObject,int status){vObject.setBaselineStatus(status);}

	@Override
	protected int doInsertionAppr(PartialBaseLineVb vObject){
		String query = "Insert Into PARTIAL_BASELINE( " + 
		"COUNTRY, LE_BOOK, VISION_GL, RUN_STATUS_AT, RUN_STATUS, RUN_DATE, BASELINE_STATUS_NT, " + 
			" BASELINE_STATUS, RECORD_INDICATOR, RECORD_INDICATOR_NT, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_CREATION, DATE_LAST_MODIFIED) " + 
			" Values (?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getVisionGl(),
			 vObject.getRunStatusAt(), vObject.getRunStatus(), vObject.getRunDate(), vObject.getBaselineStatusNt(),
			 vObject.getBaselineStatus(), vObject.getRecordIndicator(), vObject.getRecordIndicatorNt(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(PartialBaseLineVb vObject){
		String query = "Insert Into PARTIAL_BASELINE_PEND( " + 
		"COUNTRY, LE_BOOK, VISION_GL, RUN_STATUS_AT, RUN_STATUS, RUN_DATE, BASELINE_STATUS_NT, " + 
			" BASELINE_STATUS, RECORD_INDICATOR, RECORD_INDICATOR_NT, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_CREATION, DATE_LAST_MODIFIED) " + 
			" Values (?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getVisionGl(),
			 vObject.getRunStatusAt(), vObject.getRunStatus(), vObject.getRunDate(), vObject.getBaselineStatusNt(),
			 vObject.getBaselineStatus(), vObject.getRecordIndicator(), vObject.getRecordIndicatorNt(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(PartialBaseLineVb vObject){
		String query = "Insert Into PARTIAL_BASELINE_PEND( " + 
		"COUNTRY, LE_BOOK, VISION_GL, RUN_STATUS_AT, RUN_STATUS, RUN_DATE, BASELINE_STATUS_NT, " + 
			" BASELINE_STATUS, RECORD_INDICATOR, RECORD_INDICATOR_NT, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_CREATION, DATE_LAST_MODIFIED) " + 
			"Values (?, ?, ?, ?, ?,  " + 
			"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?,  " + 
			"CONVERT(datetime, ?, 103), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getVisionGl(), 
			 vObject.getRunStatusAt(), vObject.getRunStatus(), vObject.getRunDate(), vObject.getBaselineStatusNt(), 
			 vObject.getBaselineStatus(), vObject.getRecordIndicator(), vObject.getRecordIndicatorNt(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(PartialBaseLineVb vObject){
		String query = "Update PARTIAL_BASELINE Set " + 
		"RUN_STATUS_AT = ?, RUN_STATUS = ?, BASELINE_STATUS_NT = ?, BASELINE_STATUS = ?, RECORD_INDICATOR = ?, " + 
		" RECORD_INDICATOR_NT = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And VISION_GL = ? " +
		" And RUN_DATE = CONVERT(date, ?, 103) ";

		Object args[] = {vObject.getRunStatusAt(), vObject.getRunStatus(), vObject.getBaselineStatusNt(),
		 vObject.getBaselineStatus(), vObject.getRecordIndicator(), vObject.getRecordIndicatorNt(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getVisionGl(), 
		vObject.getRunDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(PartialBaseLineVb vObject){
		String query = "Update PARTIAL_BASELINE_PEND Set " + 
		" RUN_STATUS_AT = ?, RUN_STATUS = ?, BASELINE_STATUS_NT = ?, BASELINE_STATUS = ?, RECORD_INDICATOR = ?," +
		" RECORD_INDICATOR_NT = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		" Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And VISION_GL = ? " +
		" And RUN_DATE = CONVERT(date, ?, 103) ";

		Object args[] = {vObject.getRunStatusAt(), vObject.getRunStatus(), vObject.getBaselineStatusNt(),  
		 vObject.getBaselineStatus(), vObject.getRecordIndicator(), vObject.getRecordIndicatorNt(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getVisionGl(), 
		vObject.getRunDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(PartialBaseLineVb vObject){
		String query = "Delete From PARTIAL_BASELINE Where " + 
		"COUNTRY = ? And " + 
		"LE_BOOK = ? And " + 
		"VISION_GL = ? And " + 
		"RUN_DATE = CONVERT(date, ?, 103) " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getVisionGl(), 
			 vObject.getRunDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(PartialBaseLineVb vObject){
		String query = "Delete From PARTIAL_BASELINE_PEND Where " + 
		"COUNTRY = ? And " + 
		"LE_BOOK = ? And " + 
		"VISION_GL = ? And " + 
		"RUN_DATE = CONVERT(date, ?, 103) " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getVisionGl(), 
			 vObject.getRunDate()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(PartialBaseLineVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " VISION_GL:" + vObject.getVisionGl();
			strErrMsg =  strErrMsg + " RUN_DATE:" + vObject.getRunDate();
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
	protected String getAuditString(PartialBaseLineVb vObject)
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

			if(vObject.getVisionGl() != null)
				strAudit.append(vObject.getVisionGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRunStatusAt());
			strAudit.append("!|#");
			if(vObject.getRunStatus() != null)
				strAudit.append(vObject.getRunStatus().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getRunDate() != null)
				strAudit.append(vObject.getRunDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBaselineStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBaselineStatus());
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
