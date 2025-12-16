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

public class AllocationRemapsDao extends AbstractDao<AllocationRemapsVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationRemapsVb allocationRemapsVb = new AllocationRemapsVb();
				allocationRemapsVb.setYear(rs.getString("YEAR"));
				allocationRemapsVb.setOldAllocationSequence(rs.getString("OLD_ALLOCATION_SEQUENCE"));
				allocationRemapsVb.setNewAllocationSequence(rs.getString("NEW_ALLOCATION_SEQUENCE"));
				return allocationRemapsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationRemapsVb allocationRemapsVb = new AllocationRemapsVb();
				allocationRemapsVb.setYear(rs.getString("YEAR"));
				allocationRemapsVb.setOldAllocationSequence(rs.getString("OLD_ALLOCATION_SEQUENCE"));
				allocationRemapsVb.setNewAllocationSequence(rs.getString("NEW_ALLOCATION_SEQUENCE"));
				allocationRemapsVb.setPostedFlag(rs.getString("POSTED_FLAG"));
				if(rs.getString("POSTED_DATE")!=null)
					allocationRemapsVb.setPostedDate(rs.getString("POSTED_DATE"));
				else
					allocationRemapsVb.setPostedDate("");
				allocationRemapsVb.setAllocRemapsStatusNt(rs.getInt("ALLOC_REMAPS_STATUS_NT"));
				allocationRemapsVb.setAllocRemapsStatus(rs.getInt("ALLOC_REMAPS_STATUS"));
				allocationRemapsVb.setDbStatus(rs.getInt("ALLOC_REMAPS_STATUS"));
				allocationRemapsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationRemapsVb.setMaker(rs.getInt("MAKER"));
				allocationRemapsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationRemapsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationRemapsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationRemapsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationRemapsVb;
			}
		};
		return mapper;
	}

	public List<AllocationRemapsVb> getQueryPopupResults(AllocationRemapsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.YEAR, TAppr.OLD_ALLOCATION_SEQUENCE, " + 
			" TAppr.NEW_ALLOCATION_SEQUENCE" + 
			" From ALLOCATION_REMAPS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_REMAPS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.OLD_ALLOCATION_SEQUENCE = TPend.OLD_ALLOCATION_SEQUENCE " + 
			"And TAppr.NEW_ALLOCATION_SEQUENCE = TPend.NEW_ALLOCATION_SEQUENCE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.YEAR, TPend.OLD_ALLOCATION_SEQUENCE, " + 
			" TPend.NEW_ALLOCATION_SEQUENCE" + 
			" From ALLOCATION_REMAPS_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOldAllocationSequence()))
			{
				params.addElement(dObj.getOldAllocationSequence());
				CommonUtils.addToQuery("TAppr.OLD_ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OLD_ALLOCATION_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNewAllocationSequence()))
			{
				params.addElement(dObj.getNewAllocationSequence());
				CommonUtils.addToQuery("TAppr.NEW_ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_ALLOCATION_SEQUENCE = ?", strBufPending);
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
			if (dObj.getAllocRemapsStatus() != -1)
			{
				params.addElement(dObj.getAllocRemapsStatus());
				CommonUtils.addToQuery("TAppr.ALLOC_REMAPS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOC_REMAPS_STATUS = ?", strBufPending);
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

		String orderBy = " Order By YEAR, OLD_ALLOCATION_SEQUENCE, NEW_ALLOCATION_SEQUENCE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<AllocationRemapsVb> getQueryResults(AllocationRemapsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.OLD_ALLOCATION_SEQUENCE, " + 
			"TAppr.NEW_ALLOCATION_SEQUENCE,TAppr.POSTED_FLAG,Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TAppr.ALLOC_REMAPS_STATUS_NT,TAppr.ALLOC_REMAPS_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_REMAPS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_REMAPS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.OLD_ALLOCATION_SEQUENCE = TPend.OLD_ALLOCATION_SEQUENCE " + 
			"And TAppr.NEW_ALLOCATION_SEQUENCE = TPend.NEW_ALLOCATION_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.OLD_ALLOCATION_SEQUENCE, " + 
			"TPend.NEW_ALLOCATION_SEQUENCE,TPend.POSTED_FLAG,Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TPend.ALLOC_REMAPS_STATUS_NT,TPend.ALLOC_REMAPS_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy') DATE_CREATION From ALLOCATION_REMAPS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOldAllocationSequence()))
			{
				params.addElement(dObj.getOldAllocationSequence());
				CommonUtils.addToQuery("TAppr.OLD_ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OLD_ALLOCATION_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getNewAllocationSequence()))
			{
				params.addElement(dObj.getNewAllocationSequence());
				CommonUtils.addToQuery("TAppr.NEW_ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_ALLOCATION_SEQUENCE = ?", strBufPending);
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
			if (dObj.getAllocRemapsStatus() != -1)
			{
				params.addElement(dObj.getAllocRemapsStatus());
				CommonUtils.addToQuery("TAppr.ALLOC_REMAPS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOC_REMAPS_STATUS = ?", strBufPending);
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
			String orderBy = " Order By YEAR, OLD_ALLOCATION_SEQUENCE, NEW_ALLOCATION_SEQUENCE";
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

	public List<AllocationRemapsVb> getQueryResultsForReview(AllocationRemapsVb dObj, int intStatus){

		List<AllocationRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.OLD_ALLOCATION_SEQUENCE, " + 
			"TAppr.NEW_ALLOCATION_SEQUENCE,TAppr.POSTED_FLAG,Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TAppr.ALLOC_REMAPS_STATUS_NT,TAppr.ALLOC_REMAPS_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_REMAPS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.OLD_ALLOCATION_SEQUENCE = ?  And TAppr.NEW_ALLOCATION_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.OLD_ALLOCATION_SEQUENCE, " + 
			"TPend.NEW_ALLOCATION_SEQUENCE,TPend.POSTED_FLAG,Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE, " + 
			"TPend.ALLOC_REMAPS_STATUS_NT,TPend.ALLOC_REMAPS_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_REMAPS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.OLD_ALLOCATION_SEQUENCE = ?  And TPend.NEW_ALLOCATION_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = dObj.getOldAllocationSequence();//[OLD_ALLOCATION_SEQUENCE]
		objParams[2] = dObj.getNewAllocationSequence();//[NEW_ALLOCATION_SEQUENCE]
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
	protected List<AllocationRemapsVb> selectApprovedRecord(AllocationRemapsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationRemapsVb> doSelectPendingRecord(AllocationRemapsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationRemaps";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationRemaps");
		tableName = "ALLOCATION_REMAPS";
		childTableName = "ALLOCATION_REMAPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationRemapsVb records){return records.getAllocRemapsStatus();}

	@Override
	protected void setStatus(AllocationRemapsVb vObject,int status){vObject.setAllocRemapsStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationRemapsVb vObject){
		String query = "Insert Into ALLOCATION_REMAPS( " + 
		"YEAR, OLD_ALLOCATION_SEQUENCE, NEW_ALLOCATION_SEQUENCE, POSTED_FLAG, POSTED_DATE, " + 
			" ALLOC_REMAPS_STATUS_NT, ALLOC_REMAPS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getOldAllocationSequence(), vObject.getNewAllocationSequence(),
			 vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getAllocRemapsStatusNt(), vObject.getAllocRemapsStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationRemapsVb vObject){
		String query = "Insert Into ALLOCATION_REMAPS_PEND( " + 
		"YEAR, OLD_ALLOCATION_SEQUENCE, NEW_ALLOCATION_SEQUENCE, POSTED_FLAG, POSTED_DATE, " + 
			" ALLOC_REMAPS_STATUS_NT, ALLOC_REMAPS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getOldAllocationSequence(), vObject.getNewAllocationSequence(),
			 vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getAllocRemapsStatusNt(), vObject.getAllocRemapsStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(AllocationRemapsVb vObject){
		String query = "Insert Into ALLOCATION_REMAPS_PEND( " + 
		"YEAR, OLD_ALLOCATION_SEQUENCE, NEW_ALLOCATION_SEQUENCE, POSTED_FLAG, POSTED_DATE, " + 
			" ALLOC_REMAPS_STATUS_NT, ALLOC_REMAPS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?,  " + 
			"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getOldAllocationSequence(), vObject.getNewAllocationSequence(), 
			 vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getAllocRemapsStatusNt(), vObject.getAllocRemapsStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationRemapsVb vObject){
		String query = "Update ALLOCATION_REMAPS Set " + 
		"POSTED_FLAG = ?, POSTED_DATE = CONVERT(date, ?, 103), ALLOC_REMAPS_STATUS_NT = ?, " + 
		" ALLOC_REMAPS_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And OLD_ALLOCATION_SEQUENCE = ? " +
		" And NEW_ALLOCATION_SEQUENCE = ? ";

		Object args[] = {vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getAllocRemapsStatusNt(),
		 vObject.getAllocRemapsStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getOldAllocationSequence(), 
		vObject.getNewAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationRemapsVb vObject){
		String query = "Update ALLOCATION_REMAPS_PEND Set " + 
		"POSTED_FLAG = ?, POSTED_DATE = CONVERT(date, ?, 103), ALLOC_REMAPS_STATUS_NT = ?,"+
		" ALLOC_REMAPS_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And OLD_ALLOCATION_SEQUENCE = ? " +
		" And NEW_ALLOCATION_SEQUENCE = ? ";

		Object args[] = {vObject.getPostedFlag(), vObject.getPostedDate(), vObject.getAllocRemapsStatusNt(),  
		 vObject.getAllocRemapsStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getOldAllocationSequence(), 
		vObject.getNewAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(AllocationRemapsVb vObject){
		String query = "Delete From ALLOCATION_REMAPS Where " + 
		"YEAR = ? And " + 
		"OLD_ALLOCATION_SEQUENCE = ? And " + 
		"NEW_ALLOCATION_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getOldAllocationSequence(), vObject.getNewAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationRemapsVb vObject){
		String query = "Delete From ALLOCATION_REMAPS_PEND Where " + 
		"YEAR = ? And " +
		"OLD_ALLOCATION_SEQUENCE = ? And " + 
		"NEW_ALLOCATION_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getOldAllocationSequence(), vObject.getNewAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(AllocationRemapsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " OLD_ALLOCATION_SEQUENCE:" + vObject.getOldAllocationSequence();
			strErrMsg =  strErrMsg + " NEW_ALLOCATION_SEQUENCE:" + vObject.getNewAllocationSequence();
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
	protected String getAuditString(AllocationRemapsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getOldAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getNewAllocationSequence());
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

			strAudit.append(vObject.getAllocRemapsStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocRemapsStatus());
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
