package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MgtLineLevelsVb;

public class MgtLineLevelsDao extends AbstractDao<MgtLineLevelsVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtLineLevelsVb mgtLineLevelsVb = new MgtLineLevelsVb();
				mgtLineLevelsVb.setMgtLineLevel(rs.getString("MGT_LINE_LEVEL"));
				mgtLineLevelsVb.setMgtLineLevelDescription(rs.getString("MGT_LINE_LEVEL_DESCRIPTION"));
				mgtLineLevelsVb.setMgtLevelStatusNt(rs.getInt("MGT_LEVEL_STATUS_NT"));
				mgtLineLevelsVb.setMgtLevelStatus(rs.getInt("MGT_LEVEL_STATUS"));
				mgtLineLevelsVb.setDbStatus(rs.getInt("MGT_LEVEL_STATUS"));
				mgtLineLevelsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mgtLineLevelsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtLineLevelsVb.setMaker(rs.getLong("MAKER"));
				mgtLineLevelsVb.setVerifier(rs.getLong("VERIFIER"));
				mgtLineLevelsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mgtLineLevelsVb.setDateCreation(rs.getString("DATE_CREATION"));
				mgtLineLevelsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return mgtLineLevelsVb;
			}
		};
		return mapper;
	}
	
	public List<MgtLineLevelsVb> getQueryPopupResults(MgtLineLevelsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MGT_LINE_LEVEL," +
				"TAppr.MGT_LINE_LEVEL_DESCRIPTION, TAppr.MGT_LEVEL_STATUS_NT," +
				"TAppr.MGT_LEVEL_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MGT_LINE_LEVELS TAppr  "); 
			String strWhereNotExists = new String(" Not Exists (Select * From MGT_LINE_LEVELS_PEND TPend" +
				" Where TPend.MGT_LINE_LEVEL = TAppr.MGT_LINE_LEVEL) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.MGT_LINE_LEVEL," +
				"TPend.MGT_LINE_LEVEL_DESCRIPTION, TPend.MGT_LEVEL_STATUS_NT," +
				"TPend.MGT_LEVEL_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MGT_LINE_LEVELS_PEND TPend ");
			try
			{
				
				//check if the column [VARIABLE_STATUS] should be included in the query
				if (dObj.getMgtLevelStatus() != -1)
				{
					params.addElement(new Integer(dObj.getMgtLevelStatus()));
					CommonUtils.addToQuery("TAppr.MGT_LEVEL_STATUS = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.MGT_LEVEL_STATUS = ?", strBufPending);
				}

				//check if the column [MGT_LINE_LEVEL] should be included in the query
				if (ValidationUtil.isValid(dObj.getMgtLineLevel())){
					params.addElement(new Integer(dObj.getMgtLineLevel()));
					CommonUtils.addToQuery("TAppr.MGT_LINE_LEVEL = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.MGT_LINE_LEVEL = ?", strBufPending);
				}

				//check if the column [MGT_LINE_LEVEL_DESCRIPTION] should be included in the query
				if (ValidationUtil.isValid(dObj.getMgtLineLevelDescription())){
					params.addElement("%" + dObj.getMgtLineLevelDescription().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(TAppr.MGT_LINE_LEVEL_DESCRIPTION) LIKE  ?", strBufApprove);
					CommonUtils.addToQuery("UPPER(TPend.MGT_LINE_LEVEL_DESCRIPTION) LIKE  ?", strBufPending);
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
				String orderBy=" Order By MGT_LINE_LEVEL ";
				return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
				
			}
			catch(Exception ex){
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
	public List<MgtLineLevelsVb> getQueryResults(MgtLineLevelsVb dObj, int intStatus){
		setServiceDefaults();
		List<MgtLineLevelsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQueryAppr = new String("Select TAppr.MGT_LINE_LEVEL," +
			"TAppr.MGT_LINE_LEVEL_DESCRIPTION, TAppr.MGT_LEVEL_STATUS_NT," +
			"TAppr.MGT_LEVEL_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_LINE_LEVELS TAppr " + 
			"Where TAppr.MGT_LINE_LEVEL = ?");
		String strQueryPend = new String("Select TPend.MGT_LINE_LEVEL," +
			"TPend.MGT_LINE_LEVEL_DESCRIPTION, TPend.MGT_LEVEL_STATUS_NT," +
			"TPend.MGT_LEVEL_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_LINE_LEVELS_PEND TPend " + 
		"Where TPend.MGT_LINE_LEVEL = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getMgtLineLevel());	//[MGT_LINE_LEVEL]
		try
		{	if(!dObj.isVerificationRequired()){intStatus =0;}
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
	protected List<MgtLineLevelsVb> selectApprovedRecord(MgtLineLevelsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<MgtLineLevelsVb> doSelectPendingRecord(MgtLineLevelsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(MgtLineLevelsVb records){return records.getMgtLevelStatus();}
	@Override
	protected void setStatus(MgtLineLevelsVb vObject,int status){vObject.setMgtLevelStatus(status);}
	@Override
	protected int doInsertionAppr(MgtLineLevelsVb vObject){
		String query = "Insert Into MGT_LINE_LEVELS ( MGT_LINE_LEVEL, MGT_LINE_LEVEL_DESCRIPTION, MGT_LEVEL_STATUS_NT,"+
			"MGT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," +
			" DATE_LAST_MODIFIED, DATE_CREATION )"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getMgtLineLevel(),vObject.getMgtLineLevelDescription(),vObject.getMgtLevelStatusNt(),vObject.getMgtLevelStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPend(MgtLineLevelsVb vObject){
		String query = "Insert Into MGT_LINE_LEVELS_PEND ( MGT_LINE_LEVEL, MGT_LINE_LEVEL_DESCRIPTION, MGT_LEVEL_STATUS_NT,"+
		"MGT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," +
		" DATE_LAST_MODIFIED, DATE_CREATION )"+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getMgtLineLevel(),vObject.getMgtLineLevelDescription(),vObject.getMgtLevelStatusNt(),vObject.getMgtLevelStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPendWithDc(MgtLineLevelsVb vObject){
		String query = "Insert Into MGT_LINE_LEVELS_PEND ( MGT_LINE_LEVEL, MGT_LINE_LEVEL_DESCRIPTION, MGT_LEVEL_STATUS_NT,"+
		"MGT_LEVEL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," +
		" DATE_LAST_MODIFIED, DATE_CREATION )"+
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getMgtLineLevel(),vObject.getMgtLineLevelDescription(),vObject.getMgtLevelStatusNt(),vObject.getMgtLevelStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(MgtLineLevelsVb vObject){
		String query = "Update MGT_LINE_LEVELS Set MGT_LINE_LEVEL_DESCRIPTION = ?, MGT_LEVEL_STATUS_NT = ?, MGT_LEVEL_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where MGT_LINE_LEVEL = ?";
		Object[] args = {vObject.getMgtLineLevelDescription(),vObject.getMgtLevelStatusNt(),vObject.getMgtLevelStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getMgtLineLevel()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doUpdatePend(MgtLineLevelsVb vObject){
		String query = "Update MGT_LINE_LEVELS_PEND Set MGT_LINE_LEVEL_DESCRIPTION = ?, MGT_LEVEL_STATUS_NT = ?, MGT_LEVEL_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where MGT_LINE_LEVEL = ?";
		Object[] args = {vObject.getMgtLineLevelDescription(),vObject.getMgtLevelStatusNt(),vObject.getMgtLevelStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getMgtLineLevel()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doDeleteAppr(MgtLineLevelsVb vObject){
		String query = "Delete From MGT_LINE_LEVELS	Where MGT_LINE_LEVEL = ?";
		Object[] args = {vObject.getMgtLineLevel()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(MgtLineLevelsVb vObject){
		String query = "Delete From MGT_LINE_LEVELS_PEND Where MGT_LINE_LEVEL = ?";
		Object[] args = {vObject.getMgtLineLevel()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MgtLineLevelsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "MGT_LINE_LEVEL: " + vObject.getMgtLineLevel();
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
	protected String getAuditString(MgtLineLevelsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getMgtLineLevel().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getMgtLineLevelDescription().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getMgtLevelStatusNt());
		strAudit.append("!|#");
		if(vObject.getMgtLevelStatus()== -1)
			vObject.setMgtLevelStatus(0);
		strAudit.append(vObject.getMgtLevelStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator()== -1)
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
		serviceName = "MgtLineLevels";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtLineLevels");
		tableName = "MGT_LINE_LEVELS";
		childTableName = "MGT_LINE_LEVELS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
