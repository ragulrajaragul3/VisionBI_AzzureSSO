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
import com.vision.vb.AllocationFrequencyVb;

public class AllocationFrequencyDao extends AbstractDao<AllocationFrequencyVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationFrequencyVb allocationFrequencyVb = new AllocationFrequencyVb();
				allocationFrequencyVb.setAllocationFrequency(rs.getString("ALLOCATION_FREQUENCY"));
				allocationFrequencyVb.setReportingMonth(rs.getString("REPORTING_MONTH"));
				return allocationFrequencyVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationFrequencyVb allocationFrequencyVb = new AllocationFrequencyVb();
				allocationFrequencyVb.setAllocationFrequencyAt(rs.getInt("ALLOCATION_FREQUENCY_AT"));
				allocationFrequencyVb.setAllocationFrequency(rs.getString("ALLOCATION_FREQUENCY"));
				allocationFrequencyVb.setReportingMonth(rs.getString("REPORTING_MONTH"));
				allocationFrequencyVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				allocationFrequencyVb.setDataSource(rs.getString("DATA_SOURCE"));
				allocationFrequencyVb.setStartMonth(rs.getString("START_MONTH"));
				allocationFrequencyVb.setEndMonth(rs.getString("END_MONTH"));
				allocationFrequencyVb.setBalanceSign(rs.getString("BALANCE_SIGN"));
				allocationFrequencyVb.setAllocationFreqStatusNt(rs.getInt("ALLOCATION_FREQ_STATUS_NT"));
				allocationFrequencyVb.setAllocationFreqStatus(rs.getInt("ALLOCATION_FREQ_STATUS"));
				allocationFrequencyVb.setDbStatus(rs.getInt("ALLOCATION_FREQ_STATUS"));
				allocationFrequencyVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationFrequencyVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationFrequencyVb.setMaker(rs.getInt("MAKER"));
				allocationFrequencyVb.setVerifier(rs.getInt("VERIFIER"));
				allocationFrequencyVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationFrequencyVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationFrequencyVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationFrequencyVb;
			}
		};
		return mapper;
	}

	public List<AllocationFrequencyVb> getQueryPopupResults(AllocationFrequencyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.ALLOCATION_FREQUENCY, " + 
			" TAppr.REPORTING_MONTH" + 
			" From ALLOCATION_FREQUENCY TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_FREQUENCY_PEND TPend Where " + 
			"TAppr.ALLOCATION_FREQUENCY = TPend.ALLOCATION_FREQUENCY " + 
			"And TAppr.REPORTING_MONTH = TPend.REPORTING_MONTH " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.ALLOCATION_FREQUENCY, " + 
			" TPend.REPORTING_MONTH" + 
			" From ALLOCATION_FREQUENCY_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getAllocationFrequency()) && !"-1".equalsIgnoreCase(dObj.getAllocationFrequency()))
			{
				params.addElement("%" + dObj.getAllocationFrequency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ALLOCATION_FREQUENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALLOCATION_FREQUENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportingMonth()) && !"-1".equalsIgnoreCase(dObj.getReportingMonth()))
			{
				params.addElement(dObj.getReportingMonth());
				CommonUtils.addToQuery("TAppr.REPORTING_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORTING_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement("%" + dObj.getDataSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DATA_SOURCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DATA_SOURCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()) && !"-1".equalsIgnoreCase(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndMonth()) && !"-1".equalsIgnoreCase(dObj.getEndMonth()))
			{
				params.addElement(dObj.getEndMonth());
				CommonUtils.addToQuery("TAppr.END_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBalanceSign()) && !"0".equalsIgnoreCase(dObj.getBalanceSign()))
			{
				params.addElement(dObj.getBalanceSign());
				CommonUtils.addToQuery("TAppr.BALANCE_SIGN = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BALANCE_SIGN = ?", strBufPending);
			}
			if (dObj.getAllocationFreqStatus()!=-1)
			{
				params.addElement(dObj.getAllocationFreqStatus());
				CommonUtils.addToQuery("TAppr.ALLOCATION_FREQ_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_FREQ_STATUS = ?", strBufPending);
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

		String orderBy = " Order By ALLOCATION_FREQUENCY, REPORTING_MONTH";

		
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<AllocationFrequencyVb> getQueryResults(AllocationFrequencyVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.ALLOCATION_FREQUENCY_AT, " + 
			"TAppr.ALLOCATION_FREQUENCY,TAppr.REPORTING_MONTH,TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE, " + 
			"TAppr.START_MONTH,TAppr.END_MONTH,TAppr.BALANCE_SIGN,TAppr.ALLOCATION_FREQ_STATUS_NT, " + 
			"TAppr.ALLOCATION_FREQ_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_FREQUENCY TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_FREQUENCY_PEND TPend Where " + 
			"TAppr.ALLOCATION_FREQUENCY = TPend.ALLOCATION_FREQUENCY " + 
			"And TAppr.REPORTING_MONTH = TPend.REPORTING_MONTH " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE)");

		StringBuffer strBufPending = new StringBuffer("Select TPend.ALLOCATION_FREQUENCY_AT, " + 
			"TPend.ALLOCATION_FREQUENCY,TPend.REPORTING_MONTH,TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE, " + 
			"TPend.START_MONTH,TPend.END_MONTH,TPend.BALANCE_SIGN,TPend.ALLOCATION_FREQ_STATUS_NT, " + 
			"TPend.ALLOCATION_FREQ_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_FREQUENCY_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getAllocationFrequency()) && !"-1".equalsIgnoreCase(dObj.getAllocationFrequency()))
			{
				params.addElement("%" + dObj.getAllocationFrequency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ALLOCATION_FREQUENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ALLOCATION_FREQUENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportingMonth()) && !"-1".equalsIgnoreCase(dObj.getReportingMonth()))
			{
				params.addElement(dObj.getReportingMonth());
				CommonUtils.addToQuery("TAppr.REPORTING_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORTING_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement("%" + dObj.getDataSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DATA_SOURCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DATA_SOURCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartMonth()) && !"-1".equalsIgnoreCase(dObj.getStartMonth()))
			{
				params.addElement(dObj.getStartMonth());
				CommonUtils.addToQuery("TAppr.START_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.START_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndMonth()) && !"-1".equalsIgnoreCase(dObj.getEndMonth()))
			{
				params.addElement(dObj.getEndMonth());
				CommonUtils.addToQuery("TAppr.END_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.END_MONTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBalanceSign()) && !"0".equalsIgnoreCase(dObj.getBalanceSign()))
			{
				params.addElement(dObj.getBalanceSign());
				CommonUtils.addToQuery("TAppr.BALANCE_SIGN = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BALANCE_SIGN = ?", strBufPending);
			}
			if (dObj.getAllocationFreqStatus()!=-1)
			{
				params.addElement(dObj.getAllocationFreqStatus());
				CommonUtils.addToQuery("TAppr.ALLOCATION_FREQ_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_FREQ_STATUS = ?", strBufPending);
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

			String orderBy = " Order By ALLOCATION_FREQUENCY, REPORTING_MONTH, DATA_SOURCE";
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

	public List<AllocationFrequencyVb> getQueryResultsForReview(AllocationFrequencyVb dObj, int intStatus){

		List<AllocationFrequencyVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.ALLOCATION_FREQUENCY_AT, " + 
			"TAppr.ALLOCATION_FREQUENCY,TAppr.REPORTING_MONTH,TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE, " + 
			"TAppr.START_MONTH,TAppr.END_MONTH,TAppr.BALANCE_SIGN,TAppr.ALLOCATION_FREQ_STATUS_NT, " + 
			"TAppr.ALLOCATION_FREQ_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FREQUENCY TAppr " + 
			"Where TAppr.ALLOCATION_FREQUENCY = ?  And TAppr.REPORTING_MONTH = ?  And TAppr.DATA_SOURCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.ALLOCATION_FREQUENCY_AT, " + 
			"TPend.ALLOCATION_FREQUENCY,TPend.REPORTING_MONTH,TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE, " + 
			"TPend.START_MONTH,TPend.END_MONTH,TPend.BALANCE_SIGN,TPend.ALLOCATION_FREQ_STATUS_NT, " + 
			"TPend.ALLOCATION_FREQ_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_FREQUENCY_PEND TPend " + 
			"Where TPend.ALLOCATION_FREQUENCY = ?  And TPend.REPORTING_MONTH = ?  And TPend.DATA_SOURCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getAllocationFrequency());	//[ALLOCATION_FREQUENCY]
		objParams[1] = new Integer(dObj.getReportingMonth());	//[REPORTING_MONTH]
		objParams[2] = new String(dObj.getDataSource());	//[DATA_SOURCE]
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
	protected List<AllocationFrequencyVb> selectApprovedRecord(AllocationFrequencyVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationFrequencyVb> doSelectPendingRecord(AllocationFrequencyVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationFrequency";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationFrequency");
		tableName = "ALLOCATION_FREQUENCY";
		childTableName = "ALLOCATION_FREQUENCY";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationFrequencyVb records){return records.getAllocationFreqStatus();}

	@Override
	protected void setStatus(AllocationFrequencyVb vObject,int status){vObject.setAllocationFreqStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationFrequencyVb vObject){
		String query = "Insert Into ALLOCATION_FREQUENCY( " + 
		"ALLOCATION_FREQUENCY_AT, ALLOCATION_FREQUENCY, REPORTING_MONTH, DATA_SOURCE_AT, DATA_SOURCE, " + 
			" START_MONTH, END_MONTH, BALANCE_SIGN, ALLOCATION_FREQ_STATUS_NT, ALLOCATION_FREQ_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getAllocationFrequencyAt(), vObject.getAllocationFrequency(),
			 vObject.getReportingMonth(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getStartMonth(), vObject.getEndMonth(), vObject.getBalanceSign(), vObject.getAllocationFreqStatusNt(),
			 vObject.getAllocationFreqStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationFrequencyVb vObject){
		String query = "Insert Into ALLOCATION_FREQUENCY_PEND( " + 
		"ALLOCATION_FREQUENCY_AT, ALLOCATION_FREQUENCY, REPORTING_MONTH, DATA_SOURCE_AT, DATA_SOURCE, " + 
			" START_MONTH, END_MONTH, BALANCE_SIGN, ALLOCATION_FREQ_STATUS_NT, ALLOCATION_FREQ_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getAllocationFrequencyAt(), vObject.getAllocationFrequency(),
			 vObject.getReportingMonth(), vObject.getDataSourceAt(), vObject.getDataSource(),
			 vObject.getStartMonth(), vObject.getEndMonth(), vObject.getBalanceSign(), vObject.getAllocationFreqStatusNt(),
			 vObject.getAllocationFreqStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(AllocationFrequencyVb vObject){
		String query = "Insert Into ALLOCATION_FREQUENCY_PEND( " + 
		"ALLOCATION_FREQUENCY_AT, ALLOCATION_FREQUENCY, REPORTING_MONTH, DATA_SOURCE_AT, DATA_SOURCE, " + 
			" START_MONTH, END_MONTH, BALANCE_SIGN, ALLOCATION_FREQ_STATUS_NT, ALLOCATION_FREQ_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getAllocationFrequencyAt(), vObject.getAllocationFrequency(), 
			 vObject.getReportingMonth(), vObject.getDataSourceAt(), vObject.getDataSource(), 
			 vObject.getStartMonth(), vObject.getEndMonth(), vObject.getBalanceSign(), vObject.getAllocationFreqStatusNt(), 
			 vObject.getAllocationFreqStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationFrequencyVb vObject){
		String query = "Update ALLOCATION_FREQUENCY Set " + 
		"ALLOCATION_FREQUENCY_AT = ?, DATA_SOURCE_AT = ?, START_MONTH = ?, END_MONTH = ?, " + 
		" BALANCE_SIGN = ?, ALLOCATION_FREQ_STATUS_NT = ?, ALLOCATION_FREQ_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where ALLOCATION_FREQUENCY = ? " +
		" And REPORTING_MONTH = ? " +
		" And DATA_SOURCE = ? ";

		Object args[] = {vObject.getAllocationFrequencyAt(), vObject.getDataSourceAt(),
		 vObject.getStartMonth(), vObject.getEndMonth(), vObject.getBalanceSign(), vObject.getAllocationFreqStatusNt(),
		 vObject.getAllocationFreqStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getAllocationFrequency(), 
		vObject.getReportingMonth(), 
		vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationFrequencyVb vObject){
		String query = "Update ALLOCATION_FREQUENCY_PEND Set " + 
		"ALLOCATION_FREQUENCY_AT = ?, DATA_SOURCE_AT = ?, START_MONTH = ?, END_MONTH = ?," +
		" BALANCE_SIGN = ?, ALLOCATION_FREQ_STATUS_NT = ?, ALLOCATION_FREQ_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where ALLOCATION_FREQUENCY = ? " +
		" And REPORTING_MONTH = ? " +
		" And DATA_SOURCE = ? ";

		Object args[] = {vObject.getAllocationFrequencyAt(), vObject.getDataSourceAt(), 
		 vObject.getStartMonth(), vObject.getEndMonth(), vObject.getBalanceSign(), vObject.getAllocationFreqStatusNt(),  
		 vObject.getAllocationFreqStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getAllocationFrequency(), 
		vObject.getReportingMonth(), 
		vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(AllocationFrequencyVb vObject){
		String query = "Delete From ALLOCATION_FREQUENCY Where " + 
		"ALLOCATION_FREQUENCY = ? And " + 
		"REPORTING_MONTH = ? And " + 
		"DATA_SOURCE = ? " ;

		Object args[] = {vObject.getAllocationFrequency(), vObject.getReportingMonth(), 
			 vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationFrequencyVb vObject){
		String query = "Delete From ALLOCATION_FREQUENCY_PEND Where " + 
		"ALLOCATION_FREQUENCY = ? And " + 
		"REPORTING_MONTH = ? And " + 
		"DATA_SOURCE = ? " ;

		Object args[] = {vObject.getAllocationFrequency(), vObject.getReportingMonth(), 
			 vObject.getDataSource()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(AllocationFrequencyVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " ALLOCATION_FREQUENCY:" + vObject.getAllocationFrequency();
			strErrMsg =  strErrMsg + " REPORTING_MONTH:" + vObject.getReportingMonth();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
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
	protected String getAuditString(AllocationFrequencyVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getAllocationFrequencyAt());
			strAudit.append("!|#");
			if(vObject.getAllocationFrequency() != null)
				strAudit.append(vObject.getAllocationFrequency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getReportingMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getDataSourceAt());
			strAudit.append("!|#");
			if(vObject.getDataSource() != null)
				strAudit.append(vObject.getDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getStartMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getEndMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalanceSign());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationFreqStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationFreqStatus());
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
