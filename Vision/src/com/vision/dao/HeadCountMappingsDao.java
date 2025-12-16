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
import com.vision.vb.AccountBucketsVb;
import com.vision.vb.HeadCountMappingsVb;

public class HeadCountMappingsDao extends AbstractDao<HeadCountMappingsVb> {
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				HeadCountMappingsVb headCountMappingsVb = new HeadCountMappingsVb();
				headCountMappingsVb = new HeadCountMappingsVb();
				headCountMappingsVb.setHeadcountTypeNt(rs.getInt("HEADCOUNT_TYPE_NT"));
				headCountMappingsVb.setHeadcountType(rs.getInt("HEADCOUNT_TYPE"));
				headCountMappingsVb.setJobGroupNt(rs.getInt("JOB_GROUP_NT"));
				headCountMappingsVb.setJobGroup(rs.getInt("JOB_GROUP"));
				headCountMappingsVb.setMrlLine(rs.getString("MRL_LINE"));
				headCountMappingsVb.setFrlLine(rs.getString("FRL_LINE"));
				headCountMappingsVb.setHeadcountMappingsStatusNt(rs.getInt("HEADCOUNT_MAPPINGS_STATUS_NT"));
				headCountMappingsVb.setHeadcountMappingsStatus(rs.getInt("HEADCOUNT_MAPPINGS_STATUS"));
				headCountMappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				headCountMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				headCountMappingsVb.setMaker(rs.getLong("MAKER"));
				headCountMappingsVb.setVerifier(rs.getLong("VERIFIER"));
				headCountMappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				headCountMappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				headCountMappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				headCountMappingsVb.setMrlLineDesc(rs.getString("MRL_DESCRIPTION"));
				headCountMappingsVb.setFrlLineDesc(rs.getString("FRL_DESCRIPTION"));
				return headCountMappingsVb;
			}
		};
		return mapper;
	}
	
	public List<HeadCountMappingsVb> getQueryPopupResults(HeadCountMappingsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.HEADCOUNT_TYPE_NT," +
				"TAppr.HEADCOUNT_TYPE, TAppr.JOB_GROUP_NT, TAppr.JOB_GROUP," +
				"TAppr.MRL_LINE, (Select MRL_DESCRIPTION From MRL_Lines MRL Where MRL.MRL_LINE  = TAppr.MRL_LINE) AS MRL_DESCRIPTION," +
				"TAppr.FRL_LINE, (Select FRL_DESCRIPTION From FRL_Lines FRL Where FRL.FRL_LINE  = TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
				"TAppr.HEADCOUNT_MAPPINGS_STATUS_NT, TAppr.HEADCOUNT_MAPPINGS_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From HEADCOUNT_MAPPINGS TAppr  ");
			String strWhereNotExists = new String( "   Not Exists (Select 'X' From HEADCOUNT_MAPPINGS_PEND TPend" +
				                 "  Where TPend.HEADCOUNT_TYPE = TAppr.HEADCOUNT_TYPE And TPend.JOB_GROUP = TAppr.JOB_GROUP) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.HEADCOUNT_TYPE_NT," +
				"TPend.HEADCOUNT_TYPE, TPend.JOB_GROUP_NT, TPend.JOB_GROUP," +
				"TPend.MRL_LINE, (Select MRL_DESCRIPTION From MRL_Lines MRL Where MRL.MRL_LINE  = TPend.MRL_LINE) AS MRL_DESCRIPTION," +
				"TPend.FRL_LINE, (Select FRL_DESCRIPTION From FRL_Lines FRL Where FRL.FRL_LINE  = TPend.FRL_LINE) AS FRL_DESCRIPTION," +
				"TPend.HEADCOUNT_MAPPINGS_STATUS_NT, TPend.HEADCOUNT_MAPPINGS_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From HEADCOUNT_MAPPINGS_PEND TPend ");
		try
		{
			
			//check if the column [HEADCOUNT_MAPPINGS_STATUS] should be included in the query
			if (dObj.getHeadcountMappingsStatus() != -1)
			{
				params.addElement(new Integer(dObj.getHeadcountMappingsStatus()));
				CommonUtils.addToQuery("TAppr.HEADCOUNT_MAPPINGS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.HEADCOUNT_MAPPINGS_STATUS = ?", strBufPending);
			}

			//check if the column [HEADCOUNT_TYPE] should be included in the query
			if (dObj.getHeadcountType()!= -1)
			{
				params.addElement(new Integer(dObj.getHeadcountType()));
				CommonUtils.addToQuery("TAppr.HEADCOUNT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.HEADCOUNT_TYPE = ?", strBufPending);
			}

			//check if the column [JOB_GROUP] should be included in the query
			if (dObj.getJobGroup() != -1)
			{
				params.addElement(new Integer(dObj.getJobGroup()));
				CommonUtils.addToQuery("TAppr.JOB_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.JOB_GROUP = ?", strBufPending);
			}

			//check if the column [MRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement("%" + dObj.getMrlLine() + "%");
				CommonUtils.addToQuery("TAppr.MRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [FRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement("%" + dObj.getFrlLine() + "%");
				CommonUtils.addToQuery("TAppr.FRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE LIKE ?", strBufPending);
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
			String orderBy=" Order By HEADCOUNT_TYPE, JOB_GROUP";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params,getMapper());
			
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
	public List<HeadCountMappingsVb> getQueryResults(HeadCountMappingsVb dObj, int intStatus){

		List<HeadCountMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 2;

		String strQueryAppr = new String("Select TAppr.HEADCOUNT_TYPE_NT," +
			"TAppr.HEADCOUNT_TYPE, TAppr.JOB_GROUP_NT, TAppr.JOB_GROUP," +
			"TAppr.MRL_LINE, (Select MRL_DESCRIPTION From MRL_Lines MRL Where MRL.MRL_LINE  = TAppr.MRL_LINE) AS MRL_DESCRIPTION," +
			"TAppr.FRL_LINE, (Select FRL_DESCRIPTION From FRL_Lines FRL Where FRL.FRL_LINE  = TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
			"TAppr.HEADCOUNT_MAPPINGS_STATUS_NT, TAppr.HEADCOUNT_MAPPINGS_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From HEADCOUNT_MAPPINGS TAppr " + 
			"Where TAppr.HEADCOUNT_TYPE = ? AND TAppr.JOB_GROUP = ?");
		String strQueryPend = new String("Select TPend.HEADCOUNT_TYPE_NT," +
			"TPend.HEADCOUNT_TYPE, TPend.JOB_GROUP_NT, TPend.JOB_GROUP," +
			"TPend.MRL_LINE, (Select MRL_DESCRIPTION From MRL_Lines MRL Where MRL.MRL_LINE  = TPend.MRL_LINE) AS MRL_DESCRIPTION," +
			"TPend.FRL_LINE, (Select FRL_DESCRIPTION From FRL_Lines FRL Where FRL.FRL_LINE  = TPend.FRL_LINE) AS FRL_DESCRIPTION," +
			"TPend.HEADCOUNT_MAPPINGS_STATUS_NT, TPend.HEADCOUNT_MAPPINGS_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From HEADCOUNT_MAPPINGS_PEND TPend " + 
			"Where TPend.HEADCOUNT_TYPE = ? AND TPend.JOB_GROUP = ?");
	
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new Integer(dObj.getHeadcountType());//[HEADCOUNT_TYPE]
			objParams[1] = new Integer(dObj.getJobGroup());	//[JOB_GROUP]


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
	protected List<HeadCountMappingsVb> selectApprovedRecord(HeadCountMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<HeadCountMappingsVb> doSelectPendingRecord(HeadCountMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(HeadCountMappingsVb records){return records.getHeadcountMappingsStatus();}
	@Override
	protected void setStatus(HeadCountMappingsVb vObject,int status){vObject.setHeadcountMappingsStatus(status);}
	@Override
	protected int doInsertionAppr(HeadCountMappingsVb vObject){
		String query = "Insert Into HEADCOUNT_MAPPINGS ( HEADCOUNT_TYPE_NT, HEADCOUNT_TYPE, JOB_GROUP_NT, "+
			"JOB_GROUP, MRL_LINE, FRL_LINE, HEADCOUNT_MAPPINGS_STATUS_NT, HEADCOUNT_MAPPINGS_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getHeadcountTypeNt(),vObject.getHeadcountType(), vObject.getJobGroupNt(), vObject.getJobGroup(),
			vObject.getMrlLine(),vObject.getFrlLine(),vObject.getHeadcountMappingsStatusNt(), vObject.getHeadcountMappingsStatus(),
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(HeadCountMappingsVb vObject){
		String query = "Insert Into HEADCOUNT_MAPPINGS_PEND ( HEADCOUNT_TYPE_NT, HEADCOUNT_TYPE, JOB_GROUP_NT, "+
			"JOB_GROUP, MRL_LINE, FRL_LINE, HEADCOUNT_MAPPINGS_STATUS_NT, HEADCOUNT_MAPPINGS_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getHeadcountTypeNt(),vObject.getHeadcountType(), vObject.getJobGroupNt(), vObject.getJobGroup(),
			vObject.getMrlLine(),vObject.getFrlLine(),vObject.getHeadcountMappingsStatusNt(), vObject.getHeadcountMappingsStatus(),
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(HeadCountMappingsVb vObject){
		String query = "Insert Into HEADCOUNT_MAPPINGS_PEND ( HEADCOUNT_TYPE_NT, HEADCOUNT_TYPE, JOB_GROUP_NT, "+
			"JOB_GROUP, MRL_LINE, FRL_LINE, HEADCOUNT_MAPPINGS_STATUS_NT, HEADCOUNT_MAPPINGS_STATUS, "+
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getHeadcountTypeNt(),vObject.getHeadcountType(), vObject.getJobGroupNt(), vObject.getJobGroup(),
			vObject.getMrlLine(),vObject.getFrlLine(),vObject.getHeadcountMappingsStatusNt(), vObject.getHeadcountMappingsStatus(),
			vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(HeadCountMappingsVb vObject){
		String query = "Update HEADCOUNT_MAPPINGS Set HEADCOUNT_TYPE_NT = ?, JOB_GROUP_NT = ?, "+
			"MRL_LINE = ?, FRL_LINE = ?, HEADCOUNT_MAPPINGS_STATUS_NT = ?, HEADCOUNT_MAPPINGS_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where HEADCOUNT_TYPE = ? AND JOB_GROUP = ?";
		Object[] args = { vObject.getHeadcountTypeNt(),vObject.getJobGroupNt(), vObject.getMrlLine(),vObject.getFrlLine(),vObject.getHeadcountMappingsStatusNt(), 
			vObject.getHeadcountMappingsStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
			vObject.getInternalStatus(), vObject.getHeadcountType(), vObject.getJobGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(HeadCountMappingsVb vObject){
		String query = "Update HEADCOUNT_MAPPINGS_PEND Set HEADCOUNT_TYPE_NT = ?, JOB_GROUP_NT = ?, "+
			"MRL_LINE = ?, FRL_LINE = ?, HEADCOUNT_MAPPINGS_STATUS_NT = ?, HEADCOUNT_MAPPINGS_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where HEADCOUNT_TYPE = ? AND JOB_GROUP = ?";
		Object[] args = { vObject.getHeadcountTypeNt(),vObject.getJobGroupNt(), vObject.getMrlLine(),vObject.getFrlLine(),vObject.getHeadcountMappingsStatusNt(), 
			vObject.getHeadcountMappingsStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(),
			vObject.getInternalStatus(), vObject.getHeadcountType(), vObject.getJobGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(HeadCountMappingsVb vObject){
		String query = "Delete From HEADCOUNT_MAPPINGS Where HEADCOUNT_TYPE = ? AND JOB_GROUP = ?";
		Object[] args = {vObject.getHeadcountType(),vObject.getJobGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(HeadCountMappingsVb vObject){
		String query = "Delete From HEADCOUNT_MAPPINGS_PEND Where HEADCOUNT_TYPE = ? AND JOB_GROUP = ?";
		Object[] args = {vObject.getHeadcountType(),vObject.getJobGroup()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(HeadCountMappingsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + ",HEADCOUNT_TYPE:" + vObject.getHeadcountType();
			strErrMsg =  strErrMsg + ",JOB_GROUP:" + vObject.getJobGroup();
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
		return strErrMsg;
	}
	@Override
	protected String getAuditString(HeadCountMappingsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getHeadcountTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getHeadcountType());
			strAudit.append("!|#");
			strAudit.append(vObject.getJobGroupNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getJobGroup());
			strAudit.append("!|#");
			if(vObject.getMrlLine() != null)
				strAudit.append(vObject.getMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getFrlLine() != null)
				strAudit.append(vObject.getFrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getHeadcountMappingsStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getHeadcountMappingsStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1)
				{vObject.setRecordIndicator(0);}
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "HeadCountMappings";
		serviceDesc = "Head Count Mappings";
		tableName = "HEADCOUNT_MAPPINGS";
		childTableName = "HEADCOUNT_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}