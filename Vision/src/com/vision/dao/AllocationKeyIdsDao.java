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
import com.vision.vb.AllocationKeyIdsVb;

public class AllocationKeyIdsDao extends AbstractDao<AllocationKeyIdsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationKeyIdsVb allocationKeyIdsVb = new AllocationKeyIdsVb();
				allocationKeyIdsVb.setKeyId(rs.getString("KEY_ID"));
				allocationKeyIdsVb.setKeyDescription(rs.getString("KEY_DESCRIPTION"));
				allocationKeyIdsVb.setKeyIdStatusNt(rs.getInt("KEY_ID_STATUS_NT"));
				allocationKeyIdsVb.setKeyIdStatus(rs.getInt("KEY_ID_STATUS"));
				allocationKeyIdsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationKeyIdsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationKeyIdsVb.setMaker(rs.getInt("MAKER"));
				allocationKeyIdsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationKeyIdsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationKeyIdsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationKeyIdsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationKeyIdsVb;
			}
		};
		return mapper;
	}

	public List<AllocationKeyIdsVb> getQueryResults(AllocationKeyIdsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.KEY_ID,TAppr.KEY_DESCRIPTION, " + 
			"TAppr.KEY_ID_STATUS_NT,TAppr.KEY_ID_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_KEY_IDS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_KEY_IDS_PEND TPend Where " + 
			"TAppr.KEY_ID = TPend.KEY_ID) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.KEY_ID,TPend.KEY_DESCRIPTION, " + 
			"TPend.KEY_ID_STATUS_NT,TPend.KEY_ID_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_KEY_IDS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getKeyId()))
			{
				params.addElement(dObj.getKeyId());
				CommonUtils.addToQuery("TAppr.KEY_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KEY_ID = ?", strBufPending);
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

			String orderBy = " Order By KEY_ID";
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
	public List<AllocationKeyIdsVb> getQueryResultsForReview(AllocationKeyIdsVb dObj, int intStatus){

		List<AllocationKeyIdsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.KEY_ID,TAppr.KEY_DESCRIPTION, " + 
			"TAppr.KEY_ID_STATUS_NT,TAppr.KEY_ID_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy  HH24:MI:SS') DATE_CREATION" +
			" From ALLOCATION_KEY_IDS TAppr Where TAppr.KEY_ID = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.KEY_ID,TPend.KEY_DESCRIPTION, " + 
			"TPend.KEY_ID_STATUS_NT,TPend.KEY_ID_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy  HH24:MI:SS') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEY_IDS_PEND TPend Where TPend.KEY_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Long(dObj.getKeyId());	//[KEY_ID]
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
	public List<AllocationKeyIdsVb> selectPendingRecordByPatent(AllocationKeyIdsVb dObj){

		List<AllocationKeyIdsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.KEY_ID,TPend.KEY_DESCRIPTION, " + 
			"TPend.KEY_ID_STATUS_NT,TPend.KEY_ID_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_KEY_IDS_PEND TPend " +
			"Where TPend.MAKER != ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getMaker();	
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	@Override
	protected List<AllocationKeyIdsVb> selectApprovedRecord(AllocationKeyIdsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationKeyIdsVb> doSelectPendingRecord(AllocationKeyIdsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationKeyIds";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationKeyIds");
		tableName = "ALLOCATION_KEY_IDS";
		childTableName = "ALLOCATION_KEY_IDS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationKeyIdsVb records){return records.getKeyIdStatus();}

	@Override
	protected void setStatus(AllocationKeyIdsVb vObject,int status){vObject.setKeyIdStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationKeyIdsVb vObject){
		String query = "Insert Into ALLOCATION_KEY_IDS( " + 
		"KEY_ID, KEY_DESCRIPTION, KEY_ID_STATUS_NT, KEY_ID_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getKeyId(), vObject.getKeyDescription(), vObject.getKeyIdStatusNt(),
			 vObject.getKeyIdStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationKeyIdsVb vObject){
		String query = "Insert Into ALLOCATION_KEY_IDS_PEND( " + 
		"KEY_ID, KEY_DESCRIPTION, KEY_ID_STATUS_NT, KEY_ID_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getKeyId(), vObject.getKeyDescription(), vObject.getKeyIdStatusNt(),
			 vObject.getKeyIdStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(AllocationKeyIdsVb vObject){
		String query = "Insert Into ALLOCATION_KEY_IDS_PEND( " + 
		"KEY_ID, KEY_DESCRIPTION, KEY_ID_STATUS_NT, KEY_ID_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getKeyId(), vObject.getKeyDescription(), vObject.getKeyIdStatusNt(), 
			 vObject.getKeyIdStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationKeyIdsVb vObject){
		String query = "Update ALLOCATION_KEY_IDS Set " + 
		"KEY_DESCRIPTION = ?, KEY_ID_STATUS_NT = ?, KEY_ID_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where KEY_ID = ? ";

		Object args[] = {vObject.getKeyDescription(), vObject.getKeyIdStatusNt(), vObject.getKeyIdStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getKeyId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationKeyIdsVb vObject){
		String query = "Update ALLOCATION_KEY_IDS_PEND Set " + 
		"KEY_DESCRIPTION = ?, KEY_ID_STATUS_NT = ?, KEY_ID_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where KEY_ID = ? ";

		Object args[] = {vObject.getKeyDescription(), vObject.getKeyIdStatusNt(), vObject.getKeyIdStatus(),  
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getKeyId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(AllocationKeyIdsVb vObject){
		String query = "Delete From ALLOCATION_KEY_IDS Where " + 
		"KEY_ID = ? " ;

		Object args[] = {vObject.getKeyId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationKeyIdsVb vObject){
		String query = "Delete From ALLOCATION_KEY_IDS_PEND Where " + 
		"KEY_ID = ? " ;

		Object args[] = {vObject.getKeyId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(AllocationKeyIdsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " KEY_ID:" + vObject.getKeyId();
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
	protected String getAuditString(AllocationKeyIdsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getKeyId());
			strAudit.append("!|#");
			if(vObject.getKeyDescription() != null)
				strAudit.append(vObject.getKeyDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getKeyIdStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getKeyIdStatus());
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
