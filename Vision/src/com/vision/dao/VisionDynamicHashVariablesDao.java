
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
import com.vision.vb.VisionDynamicHashVariablesVb;

public class VisionDynamicHashVariablesDao extends AbstractDao<VisionDynamicHashVariablesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionDynamicHashVariablesVb visionDynamicHashVariablesVb = new VisionDynamicHashVariablesVb();
				visionDynamicHashVariablesVb = new VisionDynamicHashVariablesVb();
				visionDynamicHashVariablesVb.setVariableName(rs.getString("VARIABLE_NAME").trim());
				visionDynamicHashVariablesVb.setVariableTypeNt(rs.getInt("VARIABLE_TYPE_NT"));
				visionDynamicHashVariablesVb.setVariableType(rs.getInt("VARIABLE_TYPE"));
				visionDynamicHashVariablesVb.setScriptTypeAt(rs.getInt("SCRIPT_TYPE_AT"));
				visionDynamicHashVariablesVb.setScriptType(rs.getString("SCRIPT_TYPE"));
				visionDynamicHashVariablesVb.setVariableScript(rs.getString("VARIABLE_SCRIPT"));
				visionDynamicHashVariablesVb.setSortOrder(rs.getInt("SORT_ORDER"));
				visionDynamicHashVariablesVb.setVariableStatusNt(rs.getInt("VARIABLE_STATUS_NT"));
				visionDynamicHashVariablesVb.setVariableStatus(rs.getInt("VARIABLE_STATUS"));
				visionDynamicHashVariablesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				visionDynamicHashVariablesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				visionDynamicHashVariablesVb.setMaker(rs.getLong("MAKER"));
				visionDynamicHashVariablesVb.setVerifier(rs.getLong("VERIFIER"));
				visionDynamicHashVariablesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				visionDynamicHashVariablesVb.setDateCreation(rs.getString("DATE_CREATION"));
				visionDynamicHashVariablesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return visionDynamicHashVariablesVb;
			}
		};
		return mapper;
	}
	
	public List<VisionDynamicHashVariablesVb> getQueryPopupResults(VisionDynamicHashVariablesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.VARIABLE_NAME," +
				"TAppr.VARIABLE_TYPE_NT, TAppr.VARIABLE_TYPE," +
				"TAppr.SCRIPT_TYPE_AT, TAppr.SCRIPT_TYPE,TAppr.VARIABLE_SCRIPT,TAppr.SORT_ORDER,TAppr.VARIABLE_STATUS_NT," +
				"TAppr.VARIABLE_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From VISION_DYNAMIC_HASH_VAR TAppr ");
			String strWhereNotExists = new String( " Not Exists (Select * From VISION_DYNAMIC_HASH_VAR_PEND TPend" +
				" Where TPend.VARIABLE_NAME = TAppr.VARIABLE_NAME) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.VARIABLE_NAME," +
				"TPend.VARIABLE_TYPE_NT, TPend.VARIABLE_TYPE," +
				"TPend.SCRIPT_TYPE_AT, TPend.SCRIPT_TYPE,TPend.VARIABLE_SCRIPT,TPend.SORT_ORDER,TPend.VARIABLE_STATUS_NT," +
				"TPend.VARIABLE_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From VISION_DYNAMIC_HASH_VAR_PEND TPend ");
		try
		{
			
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getVariableStatus() != -1){
				params.addElement(new Integer(dObj.getVariableStatus()));
				CommonUtils.addToQuery("TAppr.VARIABLE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VARIABLE_STATUS = ?", strBufPending);
			}
			//check if the column [VARIABLE_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getVariableName())){
				params.addElement("%" + dObj.getVariableName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.VARIABLE_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.VARIABLE_NAME) LIKE ?", strBufPending);
			}

			//check if the column [VARIABLE_TYPE_NT] should be included in the query
			if (dObj.getVariableType()!= -1){
				params.addElement("%" + dObj.getVariableType() + "%");
				CommonUtils.addToQuery("TAppr.VARIABLE_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VARIABLE_TYPE LIKE ?", strBufPending);
			}


			//check if the column [SCRIPT_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getScriptType())&& !dObj.getScriptType().equalsIgnoreCase("-1")){
				params.addElement((dObj.getScriptType()));
				CommonUtils.addToQuery("TAppr.SCRIPT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SCRIPT_TYPE = ?", strBufPending);
			}
			//check if the column [SCRIPT_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getVariableScript())){
				params.addElement(new Integer(dObj.getScriptType()));
				CommonUtils.addToQuery("TAppr.VARIABLE_SCRIPT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VARIABLE_SCRIPT = ?", strBufPending);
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
			String orderBy=" Order By VARIABLE_NAME ";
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
	public List<VisionDynamicHashVariablesVb> getQueryResults(VisionDynamicHashVariablesVb dObj, int intStatus){

		List<VisionDynamicHashVariablesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.VARIABLE_NAME," +
				"TAppr.VARIABLE_TYPE_NT, TAppr.VARIABLE_TYPE," +
				"TAppr.SCRIPT_TYPE_AT, TAppr.SCRIPT_TYPE,TAppr.VARIABLE_SCRIPT,TAppr.SORT_ORDER,TAppr.VARIABLE_STATUS_NT," +
				"TAppr.VARIABLE_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From VISION_DYNAMIC_HASH_VAR TAppr " + 
				"Where TAppr.VARIABLE_NAME = ?");
			String strQueryPend = new String("Select TPend.VARIABLE_NAME," +
				"TPend.VARIABLE_TYPE_NT, TPend.VARIABLE_TYPE," +
				"TPend.SCRIPT_TYPE_AT, TPend.SCRIPT_TYPE,TPend.VARIABLE_SCRIPT,TPend.SORT_ORDER,TPend.VARIABLE_STATUS_NT," +
				"TPend.VARIABLE_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From VISION_DYNAMIC_HASH_VAR_PEND TPend " + 
			"Where TPend.VARIABLE_NAME = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getVariableName());//[VARIABLE]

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
	protected List<VisionDynamicHashVariablesVb> selectApprovedRecord(VisionDynamicHashVariablesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<VisionDynamicHashVariablesVb> doSelectPendingRecord(VisionDynamicHashVariablesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(VisionDynamicHashVariablesVb records){return records.getVariableStatus();}
	@Override
	protected void setStatus(VisionDynamicHashVariablesVb vObject,int status){vObject.setVariableStatus(status);}
	@Override
	protected int doInsertionAppr(VisionDynamicHashVariablesVb vObject){
		String query = "Insert Into VISION_DYNAMIC_HASH_VAR ( VARIABLE_NAME, VARIABLE_TYPE_NT, VARIABLE_TYPE,"+
			"SCRIPT_TYPE_AT, SCRIPT_TYPE, VARIABLE_SCRIPT, SORT_ORDER, VARIABLE_STATUS_NT, VARIABLE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"
			+ " Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getVariableName(), vObject.getVariableTypeNt(), vObject.getVariableType(), vObject.getScriptTypeAt(),
				vObject.getScriptType(), vObject.getVariableScript(), vObject.getSortOrder(), vObject.getVariableStatusNt(), vObject.getVariableStatus(),vObject.getRecordIndicatorNt(),
				vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(VisionDynamicHashVariablesVb vObject){
		String query = "Insert Into VISION_DYNAMIC_HASH_VAR_PEND (VARIABLE_NAME, VARIABLE_TYPE_NT, VARIABLE_TYPE,"+
			"SCRIPT_TYPE_AT, SCRIPT_TYPE,VARIABLE_SCRIPT,SORT_ORDER,VARIABLE_STATUS_NT, VARIABLE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "
			+ "Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getVariableName(), vObject.getVariableTypeNt(), vObject.getVariableType(), vObject.getScriptTypeAt(),
				vObject.getScriptType(), vObject.getVariableScript(), vObject.getSortOrder(),vObject.getVariableStatusNt(), vObject.getVariableStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int doInsertionPendWithDc(VisionDynamicHashVariablesVb vObject){
		String query = "Insert Into VISION_DYNAMIC_HASH_VAR_PEND ( VARIABLE_NAME, VARIABLE_TYPE_NT, VARIABLE_TYPE,"+
			"SCRIPT_TYPE_AT, SCRIPT_TYPE,VARIABLE_SCRIPT,SORT_ORDER,VARIABLE_STATUS_NT, VARIABLE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "
			+ "Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getVariableName(), vObject.getVariableTypeNt(), vObject.getVariableType(), vObject.getScriptTypeAt(),
				vObject.getScriptType(), vObject.getVariableScript(), vObject.getSortOrder(),vObject.getVariableStatusNt(), vObject.getVariableStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(VisionDynamicHashVariablesVb vObject){
		String query = "Update VISION_DYNAMIC_HASH_VAR Set VARIABLE_TYPE_NT = ?, VARIABLE_TYPE = ?, SCRIPT_TYPE_AT = ?, " +
				"SCRIPT_TYPE = ?,VARIABLE_SCRIPT=?, SORT_ORDER=?, VARIABLE_STATUS_NT=?,VARIABLE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " +
				"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where VARIABLE_NAME = ?";
		Object[] args = {vObject.getVariableTypeNt(), vObject.getVariableType(), vObject.getScriptTypeAt(),
				vObject.getScriptType(), vObject.getVariableScript(), vObject.getSortOrder(),vObject.getVariableStatusNt(),
				vObject.getVariableStatus(), vObject.getRecordIndicatorNt(),
				vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getVariableName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(VisionDynamicHashVariablesVb vObject){
		String query = "Update VISION_DYNAMIC_HASH_VAR_PEND Set  VARIABLE_TYPE_NT = ?, VARIABLE_TYPE = ?, SCRIPT_TYPE_AT = ?, " +
				"SCRIPT_TYPE = ?,VARIABLE_SCRIPT=?, SORT_ORDER=?,VARIABLE_STATUS_NT=?,VARIABLE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " +
				"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where VARIABLE_NAME = ?";
		Object[] args = {vObject.getVariableTypeNt(), vObject.getVariableType(), vObject.getScriptTypeAt(),
				vObject.getScriptType(), vObject.getVariableScript(), vObject.getSortOrder(),vObject.getVariableStatusNt(),
				vObject.getVariableStatus(), vObject.getRecordIndicatorNt(),
				vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getVariableName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(VisionDynamicHashVariablesVb vObject){
		String query = "Delete From VISION_DYNAMIC_HASH_VAR Where VARIABLE_NAME = ?";
		Object[] args = {vObject.getVariableName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(VisionDynamicHashVariablesVb vObject){
		String query = "Delete From VISION_DYNAMIC_HASH_VAR_PEND Where VARIABLE_NAME = ?";
		Object[] args = {vObject.getVariableName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(VisionDynamicHashVariablesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			
			strErrMsg =  strErrMsg + "VARIABLE_NAME:" + vObject.getVariableName();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
			// Return back the error message string
			return strErrMsg;
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(VisionDynamicHashVariablesVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		
		if(ValidationUtil.isValid(vObject.getVariableName()))
			strAudit.append("VARIABLE_NAME"+auditDelimiterColVal+vObject.getVariableName().trim());
		else
			strAudit.append("VARIABLE_NAME"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		strAudit.append("VARIABLE_TYPE_NT"+auditDelimiterColVal+vObject.getVariableTypeNt());
		strAudit.append(auditDelimiter);
		
		strAudit.append("VARIABLE_TYPE"+auditDelimiterColVal+vObject.getVariableType());
		strAudit.append(auditDelimiter);
		
		strAudit.append("SCRIPT_TYPE_AT"+auditDelimiterColVal+vObject.getScriptTypeAt());
		strAudit.append(auditDelimiter);
		
		strAudit.append("SCRIPT_TYPE"+auditDelimiterColVal+vObject.getScriptType());
		strAudit.append(auditDelimiter);
		
		if(ValidationUtil.isValid(vObject.getVariableScript()))
			strAudit.append("VARIABLE_SCRIPT"+auditDelimiterColVal+vObject.getVariableScript().trim());
		else
			strAudit.append("VARIABLE_SCRIPT"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		strAudit.append("SORT_ORDER"+auditDelimiterColVal+vObject.getSortOrder());
		strAudit.append(auditDelimiter);
		
		if(vObject.getVariableStatus()== -1)
			vObject.setVariableStatus(0);
		strAudit.append("VARIABLE_STATUS"+auditDelimiterColVal+vObject.getVariableStatus());
		strAudit.append(auditDelimiter);
		strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
		strAudit.append(auditDelimiter);
		if(vObject.getRecordIndicator()== -1)
			vObject.setRecordIndicator(0);
		strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
		strAudit.append(auditDelimiter);
		strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
		strAudit.append(auditDelimiter);
		strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
		strAudit.append(auditDelimiter);
		strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getDateLastModified()))
			strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());
		else
			strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);

		if(ValidationUtil.isValid(vObject.getDateCreation()))
			strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());
		else
			strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		return strAudit.toString();
	}
	
	public String getVisionBusinessDate(String connectivityDetails, String dataBaseColumn){
		  Object params[] = new Object[6];
		  params[0] = connectivityDetails;
		  params[1] = dataBaseColumn;
		  params[2] = connectivityDetails;
		  params[3] = connectivityDetails;
		  params[4] = dataBaseColumn;
		  params[5] = dataBaseColumn;
/*		  String query  = " SELECT "+
			       " Substring(Substring(STR,CHARINDEX (STR,'$@!',1)+3),1,CHARINDEX (Substring(STR,CHARINDEX (STR,'$@!',1)+3),'#}')-1) ParamVar"+
			       " FROM "+
			       " (SELECT"+ 
			       " Case When CHARINDEX ( '"+connectivityDetails+"' , '"+dataBaseColumn+"' ) > 0 Then"+ 
			       " Substring( '"+connectivityDetails+"' ,CHARINDEX ( '"+connectivityDetails+"' , '"+dataBaseColumn+"' )+LEN( '"+dataBaseColumn+"' ))"+ 
			       " Else"+
			       " NULL"+
			       " End STR"+
			       " FROM DUAL) ";*/
		  String query = "Select Substring(Substring(STR,CHARINDEX('$@!', STR,1)+3, Len('"+connectivityDetails+"')),1,CHARINDEX('#}', Substring(STR,CHARINDEX('$@!', STR,1)+3, Len('"+connectivityDetails+"')))-1) ParamVar  "
		  		+ "FROM(SELECT  "
		  		+ " Case When CHARINDEX ( '"+dataBaseColumn+"', '"+connectivityDetails+"'  ) > 0 Then "
		  		+ " Substring( '"+connectivityDetails+"' ,CHARINDEX ('"+dataBaseColumn+"',  '"+connectivityDetails+"' )+LEN( '"+dataBaseColumn+"' ), Len('"+connectivityDetails+"')) "
		  		+ " Else "
		  		+ " NULL  "
		  		+ " End STR) T1";
		  String returnValue =getJdbcTemplate().queryForObject(query,
		      String.class);
		  return (!ValidationUtil.isValid(returnValue) ? "" : returnValue);
		 }
	@Override
	protected void setServiceDefaults(){
		serviceName = "visionDynamicHashVariables";
		serviceDesc = CommonUtils.getResourceManger().getString("visionDynamicHashVariables");
		tableName = "VISION_DYNAMIC_HASH_VAR";
		childTableName = "VISION_DYNAMIC_HASH_VAR";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}