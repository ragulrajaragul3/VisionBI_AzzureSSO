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
import com.vision.vb.JobCodesVb;

public class JobCodesDao extends AbstractDao<JobCodesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				JobCodesVb jobCodesVb = new JobCodesVb();
				jobCodesVb.setJobCode(rs.getString("JOB_CODE"));
				jobCodesVb.setJobCodeDescription(rs.getString("JOB_CODE_DESCRIPTION"));
				jobCodesVb.setJobGroupNt(rs.getInt("JOB_GROUP_NT"));
				jobCodesVb.setJobGroup(rs.getInt("JOB_GROUP"));
				jobCodesVb.setJobCodeStatusNt(rs.getInt("JOB_CODE_STATUS_NT"));
				jobCodesVb.setJobCodeStatus(rs.getInt("JOB_CODE_STATUS"));
				jobCodesVb.setDbStatus(rs.getInt("JOB_CODE_STATUS"));
				jobCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				jobCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				jobCodesVb.setMaker(rs.getLong("MAKER"));
				jobCodesVb.setVerifier(rs.getLong("VERIFIER"));
				jobCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				jobCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				jobCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return jobCodesVb;
			}
		};
		return mapper;
	}
	
	public List<JobCodesVb> getQueryPopupResults(JobCodesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.JOB_CODE," +
				"TAppr.JOB_CODE_DESCRIPTION, TAppr.JOB_GROUP_NT," +
				"TAppr.JOB_GROUP, TAppr.JOB_CODE_STATUS_NT, TAppr.JOB_CODE_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From JOB_CODES TAppr  ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From JOB_CODES_PEND TPend Where TPend.JOB_CODE = TAppr.JOB_CODE)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.JOB_CODE," +
				"TPend.JOB_CODE_DESCRIPTION, TPend.JOB_GROUP_NT," +
				"TPend.JOB_GROUP, TPend.JOB_CODE_STATUS_NT, TPend.JOB_CODE_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From JOB_CODES_PEND TPend ");
		try
		{
			
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getJobCodeStatus() != -1){
				params.addElement(new Integer(dObj.getJobCodeStatus()));
				CommonUtils.addToQuery("TAppr.JOB_CODE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.JOB_CODE_STATUS = ?", strBufPending);
			}

			//check if the column [VARIABLE] should be included in the query
			if (ValidationUtil.isValid(dObj.getJobCode())){
				params.addElement("%" + dObj.getJobCode().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.JOB_CODE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.JOB_CODE) LIKE ?", strBufPending);
			}

			//check if the column [VALUE] should be included in the query
			if (ValidationUtil.isValid(dObj.getJobCodeDescription())){
				params.addElement("%" + dObj.getJobCodeDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.JOB_CODE_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.JOB_CODE_DESCRIPTION) LIKE ?", strBufPending);
			}
			if(dObj.getJobGroup() != -1){
				params.addElement(new Integer(dObj.getJobGroup()));
				CommonUtils.addToQuery("TAppr.JOB_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.JOB_GROUP = ?", strBufPending);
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
			String orderBy=" Order By JOB_CODE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}
	public List<JobCodesVb> getQueryResults(JobCodesVb dObj, int intStatus){
		setServiceDefaults();
		List<JobCodesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQueryAppr = new String("Select TAppr.JOB_CODE," +
				"TAppr.JOB_CODE_DESCRIPTION, TAppr.JOB_GROUP_NT," +
				"TAppr.JOB_GROUP, TAppr.JOB_CODE_STATUS_NT, TAppr.JOB_CODE_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From JOB_CODES TAppr Where TAppr.JOB_CODE = ?");
			String strQueryPend = new String("Select TPend.JOB_CODE," +
				"TPend.JOB_CODE_DESCRIPTION, TPend.JOB_GROUP_NT," +
				"TPend.JOB_GROUP, TPend.JOB_CODE_STATUS_NT, TPend.JOB_CODE_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From JOB_CODES_PEND TPend Where TPend.JOB_CODE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getJobCode());//[JOB_CODE]

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<JobCodesVb> selectApprovedRecord(JobCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<JobCodesVb> doSelectPendingRecord(JobCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(JobCodesVb records){return records.getJobCodeStatus();}
	@Override
	protected void setStatus(JobCodesVb vObject,int status){vObject.setJobCodeStatus(status);}
	@Override
	protected int doInsertionAppr(JobCodesVb vObject){
		String query = "Insert Into JOB_CODES (JOB_CODE, JOB_CODE_DESCRIPTION, JOB_GROUP_NT, JOB_GROUP, "+
			"JOB_CODE_STATUS_NT, JOB_CODE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getJobCode(),vObject.getJobCodeDescription(), vObject.getJobGroupNt(), vObject.getJobGroup(), vObject.getJobCodeStatusNt(),vObject.getJobCodeStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(JobCodesVb vObject){
		String query = "Insert Into JOB_CODES_PEND (JOB_CODE, JOB_CODE_DESCRIPTION, JOB_GROUP_NT, JOB_GROUP, "+
			"JOB_CODE_STATUS_NT, JOB_CODE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getJobCode(),vObject.getJobCodeDescription(), vObject.getJobGroupNt(), vObject.getJobGroup(), vObject.getJobCodeStatusNt(),vObject.getJobCodeStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(JobCodesVb vObject){
		String query = "Insert Into JOB_CODES_PEND (JOB_CODE, JOB_CODE_DESCRIPTION, JOB_GROUP_NT, JOB_GROUP, "+
			"JOB_CODE_STATUS_NT, JOB_CODE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getJobCode(),vObject.getJobCodeDescription(), vObject.getJobGroupNt(), vObject.getJobGroup(), vObject.getJobCodeStatusNt(),vObject.getJobCodeStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(JobCodesVb vObject){
		String query = "Update JOB_CODES Set JOB_CODE_DESCRIPTION = ?, JOB_GROUP_NT = ?, JOB_GROUP = ?, "+
			"JOB_CODE_STATUS_NT = ?, JOB_CODE_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where JOB_CODE = ?";
		Object[] args = {vObject.getJobCodeDescription(), vObject.getJobGroupNt(), vObject.getJobGroup(),vObject.getJobCodeStatusNt(),vObject.getJobCodeStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getJobCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(JobCodesVb vObject){
		String query = "Update JOB_CODES_PEND Set JOB_CODE_DESCRIPTION = ?, JOB_GROUP_NT = ?, JOB_GROUP = ?, "+
			"JOB_CODE_STATUS_NT = ?, JOB_CODE_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where JOB_CODE = ?";
		Object[] args = {vObject.getJobCodeDescription(), vObject.getJobGroupNt(), vObject.getJobGroup(),vObject.getJobCodeStatusNt(),vObject.getJobCodeStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getJobCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(JobCodesVb vObject){
		String query = "Delete From JOB_CODES Where JOB_CODE = ?";
		Object[] args = {vObject.getJobCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(JobCodesVb vObject){
		String query = "Delete From JOB_CODES_PEND Where JOB_CODE = ?";
		Object[] args = {vObject.getJobCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(JobCodesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "JOB_CODE:" + vObject.getJobCode();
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
	protected String getAuditString(JobCodesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getJobCode() != null)
			strAudit.append(vObject.getJobCode().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getJobCodeDescription() != null || vObject.getJobCodeDescription() != "")
			strAudit.append(vObject.getJobCodeDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getJobGroupNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getJobGroup());
		strAudit.append("!|#");
		strAudit.append(vObject.getJobCodeStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getJobCodeStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "JobCodes";
		serviceDesc = CommonUtils.getResourceManger().getString("JobCodes");
		tableName = "JOB_CODES";
		childTableName = "JOB_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}