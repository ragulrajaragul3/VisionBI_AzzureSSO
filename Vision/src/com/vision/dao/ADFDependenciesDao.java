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
import com.vision.vb.ADFDependenciesVb;

public class ADFDependenciesDao extends AbstractDao<ADFDependenciesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ADFDependenciesVb adfDependenciesVb = new ADFDependenciesVb();
				adfDependenciesVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
				adfDependenciesVb.setWaitTime(rs.getString("WAIT_TIME"));
				adfDependenciesVb.setDependentTemplate(rs.getString("DEPENDENT_TEMPLATE"));
				adfDependenciesVb.setDependencyTypeAt(rs.getInt("DEPENDENCY_TYPE_AT"));
				adfDependenciesVb.setDependencyType(rs.getString("DEPENDENCY_TYPE"));
				adfDependenciesVb.setErrorTypeAt(rs.getInt("ERROR_TYPE_AT"));
				adfDependenciesVb.setErrorType(rs.getString("ERROR_TYPE"));
				adfDependenciesVb.setAdfDepStatusNt(rs.getInt("ADF_DEP_STATUS_NT"));
				adfDependenciesVb.setAdfDepStatus(rs.getInt("ADF_DEP_STATUS"));
				adfDependenciesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				adfDependenciesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				adfDependenciesVb.setMaker(rs.getLong("MAKER"));
				adfDependenciesVb.setVerifier(rs.getLong("VERIFIER"));
				adfDependenciesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				adfDependenciesVb.setDateCreation(rs.getString("DATE_CREATION"));
				adfDependenciesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return adfDependenciesVb;
			}
		};
		return mapper;
	}
	
	public List<ADFDependenciesVb> getQueryPopupResults(ADFDependenciesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.TEMPLATE_NAME," +
				"TAppr.DEPENDENT_TEMPLATE, TAppr.WAIT_TIME," +
				"TAppr.ERROR_TYPE_AT,TAppr.ERROR_TYPE, TAppr.DEPENDENCY_TYPE_AT, TAppr.DEPENDENCY_TYPE,TAppr.ADF_DEP_STATUS_NT, TAppr.ADF_DEP_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From ADF_DEPENDENCIES TAppr  ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From ADF_DEPENDENCIES_PEND TPend Where TPend.TEMPLATE_NAME = TAppr.TEMPLATE_NAME" +
				" And TAppr.DEPENDENT_TEMPLATE = TPend.DEPENDENT_TEMPLATE) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.TEMPLATE_NAME," +
				"TPend.DEPENDENT_TEMPLATE,TPend.WAIT_TIME," +
				"TPend.ERROR_TYPE_AT,TPend.ERROR_TYPE, TPend.DEPENDENCY_TYPE_AT, TPend.DEPENDENCY_TYPE,TPend.ADF_DEP_STATUS_NT, TPend.ADF_DEP_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From ADF_DEPENDENCIES_PEND TPend ");
		try
		{
			
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (ValidationUtil.isValid(dObj.getDependencyType()) && !"-1".equalsIgnoreCase(dObj.getDependencyType()))
			{
				params.addElement(dObj.getDependencyType());
				CommonUtils.addToQuery("TAppr.DEPENDENCY_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEPENDENCY_TYPE = ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getErrorType()) && !"-1".equalsIgnoreCase(dObj.getErrorType()))
			{
				params.addElement(dObj.getErrorType());
				CommonUtils.addToQuery("TAppr.ERROR_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ERROR_TYPE = ?", strBufPending);
			}
			
			if(dObj.getAdfDepStatus() != -1){
				params.addElement(new Integer(dObj.getAdfDepStatus()));
				CommonUtils.addToQuery("TAppr.ADF_DEP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ADF_DEP_STATUS = ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getTemplateName())){
				params.addElement("%" + dObj.getTemplateName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TEMPLATE_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TEMPLATE_NAME) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getDependentTemplate())){
				params.addElement("%" + dObj.getDependentTemplate().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DEPENDENT_TEMPLATE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEPENDENT_TEMPLATE) LIKE ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getWaitTime())){
				params.addElement("%" + dObj.getWaitTime().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.WAIT_TIME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.WAIT_TIME) LIKE ?", strBufPending);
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
			String orderBy=" Order By TEMPLATE_NAME,DEPENDENT_TEMPLATE ";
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
	public List<ADFDependenciesVb> getQueryResults(ADFDependenciesVb dObj, int intStatus){

 	List<ADFDependenciesVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("Select TAppr.TEMPLATE_NAME," +
				"TAppr.DEPENDENT_TEMPLATE, TAppr.WAIT_TIME," +
				"TAppr.ERROR_TYPE_AT,TAppr.ERROR_TYPE, TAppr.DEPENDENCY_TYPE_AT, TAppr.DEPENDENCY_TYPE,TAppr.ADF_DEP_STATUS_NT, TAppr.ADF_DEP_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From ADF_DEPENDENCIES TAppr " + 
				"Where TAppr.TEMPLATE_NAME = ?  And TAppr.DEPENDENT_TEMPLATE = ? ");
			String strQueryPend = new String("Select TPend.TEMPLATE_NAME," +
					"TPend.DEPENDENT_TEMPLATE,TPend.WAIT_TIME," +
					"TPend.ERROR_TYPE_AT,TPend.ERROR_TYPE, TPend.DEPENDENCY_TYPE_AT, TPend.DEPENDENCY_TYPE,TPend.ADF_DEP_STATUS_NT, TPend.ADF_DEP_STATUS," +
					"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From ADF_DEPENDENCIES_PEND TPend " + 
				"Where TPend.TEMPLATE_NAME = ?  And TPend.DEPENDENT_TEMPLATE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTemplateName());//[ERROR_CODE]
		objParams[1] = new String(dObj.getDependentTemplate());
		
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
	protected List<ADFDependenciesVb> selectApprovedRecord(ADFDependenciesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<ADFDependenciesVb> doSelectPendingRecord(ADFDependenciesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(ADFDependenciesVb records){return records.getAdfDepStatus();}
	@Override
	protected void setStatus(ADFDependenciesVb vObject,int status){vObject.setAdfDepStatus(status);}
	@Override
	protected int doInsertionAppr(ADFDependenciesVb vObject){
		String query = "Insert Into ADF_DEPENDENCIES (TEMPLATE_NAME, DEPENDENT_TEMPLATE, WAIT_TIME, ERROR_TYPE, "+
			"ERROR_TYPE_AT, DEPENDENCY_TYPE_AT, DEPENDENCY_TYPE, ADF_DEP_STATUS_NT, ADF_DEP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, getDate(), GetDate())";
		Object[] args = {vObject.getTemplateName(),vObject.getDependentTemplate(), vObject.getWaitTime(), vObject.getErrorType(), vObject.getErrorTypeAt(), vObject.getDependencyTypeAt(), vObject.getDependencyType(), vObject.getAdfDepStatusNt(), vObject.getAdfDepStatus(),  
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(ADFDependenciesVb vObject){
		String query = "Insert Into ADF_DEPENDENCIES_PEND (TEMPLATE_NAME, DEPENDENT_TEMPLATE, WAIT_TIME, ERROR_TYPE, "+
			"ERROR_TYPE_AT, DEPENDENCY_TYPE_AT, DEPENDENCY_TYPE, ADF_DEP_STATUS_NT, ADF_DEP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getTemplateName(),vObject.getDependentTemplate(), vObject.getWaitTime(),vObject.getErrorType(), vObject.getErrorTypeAt(),vObject.getDependencyTypeAt(),vObject.getDependencyType(),vObject.getAdfDepStatusNt(),vObject.getAdfDepStatus(),  
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(ADFDependenciesVb vObject){
		String query = "Insert Into ADF_DEPENDENCIES_PEND (TEMPLATE_NAME, DEPENDENT_TEMPLATE, WAIT_TIME, ERROR_TYPE, "+
			"ERROR_TYPE_AT, DEPENDENCY_TYPE_AT, DEPENDENCY_TYPE, ADF_DEP_STATUS_NT, ADF_DEP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args ={vObject.getTemplateName(),vObject.getDependentTemplate(), vObject.getWaitTime(), vObject.getErrorType(), vObject.getErrorTypeAt(), vObject.getDependencyTypeAt(),vObject.getDependencyType(),vObject.getAdfDepStatusNt(),vObject.getAdfDepStatus(),  
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(ADFDependenciesVb vObject){
		String query = "Update ADF_DEPENDENCIES Set  WAIT_TIME = ?, "+
			"ERROR_TYPE_AT  = ?, ERROR_TYPE= ?, DEPENDENCY_TYPE_AT = ?, DEPENDENCY_TYPE = ?, ADF_DEP_STATUS_NT = ?, ADF_DEP_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? " + 
			"Where TEMPLATE_NAME = ? " +
			" And DEPENDENT_TEMPLATE = ? ";
		Object[] args = { vObject.getWaitTime(), vObject.getErrorTypeAt(), vObject.getErrorType(), vObject.getDependencyTypeAt(),vObject.getDependencyType(),vObject.getAdfDepStatusNt(),vObject.getAdfDepStatus(),  
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getTemplateName(),vObject.getDependentTemplate()};  
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(ADFDependenciesVb vObject){
 		String query =  "Update ADF_DEPENDENCIES_PEND Set  WAIT_TIME = ?, "+
				"ERROR_TYPE_AT = ?, ERROR_TYPE = ?, DEPENDENCY_TYPE_AT = ?, DEPENDENCY_TYPE = ?, ADF_DEP_STATUS_NT = ?, ADF_DEP_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
				"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? " + 
				"Where TEMPLATE_NAME = ? " +
				" And DEPENDENT_TEMPLATE = ? ";
		Object[] args = { vObject.getWaitTime(), vObject.getErrorTypeAt(), vObject.getErrorType(), vObject.getDependencyTypeAt(),vObject.getDependencyType(),vObject.getAdfDepStatusNt(),vObject.getAdfDepStatus(),  
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getTemplateName(),vObject.getDependentTemplate()};  
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(ADFDependenciesVb vObject){
		String query = "Delete From ADF_DEPENDENCIES Where TEMPLATE_NAME = ? AND " +
				"DEPENDENT_TEMPLATE = ? " ;
		Object[] args = {vObject.getTemplateName(),vObject.getDependentTemplate()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(ADFDependenciesVb vObject){
		String query = "Delete From ADF_DEPENDENCIES_PEND Where TEMPLATE_NAME = ? AND " +
				"DEPENDENT_TEMPLATE = ? " ;
		Object[] args = {vObject.getTemplateName(),vObject.getDependentTemplate()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(ADFDependenciesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + " TEMPLATE_NAME:" + vObject.getTemplateName();
			strErrMsg =  strErrMsg + " DEPENDENT_TEMPLATE:" + vObject.getDependentTemplate();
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
	
	protected String getAuditString(ADFDependenciesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getTemplateName() != null)
			strAudit.append(vObject.getTemplateName().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDependentTemplate() != null)
			strAudit.append(vObject.getDependentTemplate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getErrorTypeAt());
		strAudit.append("!|#");
		strAudit.append(vObject.getErrorType());
		strAudit.append("!|#");
		strAudit.append(vObject.getAdfDepStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getAdfDepStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getDependencyTypeAt());
		strAudit.append("!|#");
		strAudit.append(vObject.getDependencyType());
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
		serviceName = "ADF_DEPENDENCIES";
		serviceDesc = CommonUtils.getResourceManger().getString("adfDependencies");
		tableName = "ADF_DEPENDENCIES";
		childTableName = "ADF_DEPENDENCIES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}