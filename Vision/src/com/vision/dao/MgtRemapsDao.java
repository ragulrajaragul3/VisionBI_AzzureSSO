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
import com.vision.vb.AllocationRemapsVb;
import com.vision.vb.MgtRemapsVb;

public class MgtRemapsDao extends AbstractDao<MgtRemapsVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtRemapsVb mgtRemapsVb = new MgtRemapsVb();
				mgtRemapsVb.setYear(rs.getString("YEAR"));
				mgtRemapsVb.setOldMgtReference(rs.getString("OLD_MGT_REFERENCE"));
				mgtRemapsVb.setNewMgtReference(rs.getString("NEW_MGT_REFERENCE"));
				return mgtRemapsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtRemapsVb mgtRemapsVb = new MgtRemapsVb();
				mgtRemapsVb.setYear(rs.getString("YEAR"));
				mgtRemapsVb.setOldMgtReference(rs.getString("OLD_MGT_REFERENCE"));
				mgtRemapsVb.setNewMgtReference(rs.getString("NEW_MGT_REFERENCE"));
				mgtRemapsVb.setPostedFlag(rs.getString("POSTED_FLAG"));
				if(rs.getString("POSTED_DATE")!=null)
					mgtRemapsVb.setPostedDate(rs.getString("POSTED_DATE"));
				else
					mgtRemapsVb.setPostedDate("");
				mgtRemapsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mgtRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtRemapsVb.setMaker(rs.getInt("MAKER"));
				mgtRemapsVb.setVerifier(rs.getInt("VERIFIER"));
				mgtRemapsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mgtRemapsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtRemapsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtRemapsVb;
			}
		};
		return mapper;
	}

	public List<MgtRemapsVb> getQueryPopupResults(MgtRemapsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.YEAR, TAppr.OLD_MGT_REFERENCE, " + 
			" TAppr.NEW_MGT_REFERENCE" + 
			" From MGT_REMAPS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MGT_REMAPS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.OLD_MGT_REFERENCE = TPend.OLD_MGT_REFERENCE " + 
			"And TAppr.NEW_MGT_REFERENCE = TPend.NEW_MGT_REFERENCE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.YEAR, TPend.OLD_MGT_REFERENCE, " + 
			" TPend.NEW_MGT_REFERENCE" + 
			" From MGT_REMAPS_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOldMgtReference()))
			{
				params.addElement("%" + dObj.getOldMgtReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OLD_MGT_REFERENCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OLD_MGT_REFERENCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNewMgtReference()))
			{
				params.addElement("%" + dObj.getNewMgtReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.NEW_MGT_REFERENCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NEW_MGT_REFERENCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPostedFlag()) && !"-1".equalsIgnoreCase(dObj.getPostedFlag()))
			{
				params.addElement("%" + dObj.getPostedFlag().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POSTED_FLAG) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POSTED_FLAG) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPostedDate()))
			{
				params.addElement(dObj.getPostedDate());
				CommonUtils.addToQuery("TAppr.POSTED_DATE = CONVERT(date, ?, 103)", strBufApprove);
				CommonUtils.addToQuery("TPend.POSTED_DATE = CONVERT(date, ?, 103)", strBufPending);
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

		String orderBy = " Order By YEAR, OLD_MGT_REFERENCE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}
	public List<MgtRemapsVb> getQueryResults(MgtRemapsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.OLD_MGT_REFERENCE, " + 
			"TAppr.NEW_MGT_REFERENCE,TAppr.POSTED_FLAG,Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MGT_REMAPS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MGT_REMAPS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.OLD_MGT_REFERENCE = TPend.OLD_MGT_REFERENCE " + 
			"And TAppr.NEW_MGT_REFERENCE = TPend.NEW_MGT_REFERENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.OLD_MGT_REFERENCE, " + 
			"TPend.NEW_MGT_REFERENCE,TPend.POSTED_FLAG,Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy') DATE_CREATION From MGT_REMAPS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOldMgtReference()))
			{
				params.addElement(dObj.getOldMgtReference());
				CommonUtils.addToQuery("TAppr.OLD_MGT_REFERENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OLD_MGT_REFERENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNewMgtReference()))
			{
				params.addElement(dObj.getNewMgtReference());
				CommonUtils.addToQuery("TAppr.NEW_MGT_REFERENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_MGT_REFERENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPostedFlag()) && !"-1".equalsIgnoreCase(dObj.getPostedFlag()))
			{
				params.addElement("%" + dObj.getPostedFlag().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POSTED_FLAG) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POSTED_FLAG) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPostedDate()))
			{
				params.addElement(dObj.getPostedDate());
				CommonUtils.addToQuery("TAppr.POSTED_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.POSTED_DATE = CONVERT(date, ?, 103) ", strBufPending);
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
			String orderBy = " Order By YEAR, OLD_MGT_REFERENCE, NEW_MGT_REFERENCE";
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
	public List<MgtRemapsVb> getQueryResultsForReview(MgtRemapsVb dObj, int intStatus){

		List<MgtRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.OLD_MGT_REFERENCE, " + 
			"TAppr.NEW_MGT_REFERENCE,TAppr.POSTED_FLAG,Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_REMAPS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.OLD_MGT_REFERENCE = ?  And TAppr.NEW_MGT_REFERENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.OLD_MGT_REFERENCE, " + 
			"TPend.NEW_MGT_REFERENCE,TPend.POSTED_FLAG,Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER, " + 
			"TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_REMAPS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.OLD_MGT_REFERENCE = ?  And TPend.NEW_MGT_REFERENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getOldMgtReference());	//[OLD_MGT_REFERENCE]
		objParams[2] = new String(dObj.getNewMgtReference());	//[NEW_MGT_REFERENCE]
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
	protected List<MgtRemapsVb> selectApprovedRecord(MgtRemapsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MgtRemapsVb> doSelectPendingRecord(MgtRemapsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MgtRemaps";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtRemaps");
		tableName = "MGT_REMAPS";
		childTableName = "MGT_REMAPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int doInsertionAppr(MgtRemapsVb vObject){
		String query = "Insert Into MGT_REMAPS( " + 
		"YEAR, OLD_MGT_REFERENCE, NEW_MGT_REFERENCE, POSTED_FLAG, POSTED_DATE, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getOldMgtReference(), vObject.getNewMgtReference(),
			 vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MgtRemapsVb vObject){
		String query = "Insert Into MGT_REMAPS_PEND( " + 
		"YEAR, OLD_MGT_REFERENCE, NEW_MGT_REFERENCE, POSTED_FLAG, POSTED_DATE, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getOldMgtReference(), vObject.getNewMgtReference(),
			 vObject.getPostedFlag(), vObject.getPostedDate(),vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(MgtRemapsVb vObject){
		String query = "Insert Into MGT_REMAPS_PEND( " + 
		"YEAR, OLD_MGT_REFERENCE, NEW_MGT_REFERENCE, POSTED_FLAG, POSTED_DATE, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?,  " + 
			"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getOldMgtReference(), vObject.getNewMgtReference(), 
			 vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MgtRemapsVb vObject){
		String query = "Update MGT_REMAPS Set " + 
		"POSTED_FLAG = ?, POSTED_DATE = CONVERT(date, ?, 103), RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And OLD_MGT_REFERENCE = ? " +
		" And NEW_MGT_REFERENCE = ? ";

		Object args[] = {vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getOldMgtReference(), 
		vObject.getNewMgtReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MgtRemapsVb vObject){
		String query = "Update MGT_REMAPS_PEND Set " + 
		"POSTED_FLAG = ?, POSTED_DATE = CONVERT(date, ?, 103), RECORD_INDICATOR_NT = ?,"+
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And OLD_MGT_REFERENCE = ? " +
		" And NEW_MGT_REFERENCE = ? ";

		Object args[] = {vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getRecordIndicatorNt(),  
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getOldMgtReference(), 
		vObject.getNewMgtReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MgtRemapsVb vObject){
		String query = "Delete From MGT_REMAPS Where " + 
		"YEAR = ? And " + 
		"OLD_MGT_REFERENCE = ? And " + 
		"NEW_MGT_REFERENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getOldMgtReference(), vObject.getNewMgtReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MgtRemapsVb vObject){
		String query = "Delete From MGT_REMAPS_PEND Where " + 
		"YEAR = ? And " + 
		"OLD_MGT_REFERENCE = ? And " + 
		"NEW_MGT_REFERENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getOldMgtReference(), vObject.getNewMgtReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(MgtRemapsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " OLD_MGT_REFERENCE:" + vObject.getOldMgtReference();
			strErrMsg =  strErrMsg + " NEW_MGT_REFERENCE:" + vObject.getNewMgtReference();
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
	protected String getAuditString(MgtRemapsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			if(vObject.getOldMgtReference() != null)
				strAudit.append(vObject.getOldMgtReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getNewMgtReference() != null)
				strAudit.append(vObject.getNewMgtReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPostedFlag() != null)
				strAudit.append(vObject.getPostedFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPostedDate() != null)
				strAudit.append(vObject.getPostedDate().trim());
			else
				strAudit.append("NULL");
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
