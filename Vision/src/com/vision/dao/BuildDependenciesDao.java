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
import com.vision.vb.BuildDependenciesVb;

public class BuildDependenciesDao extends AbstractDao<BuildDependenciesVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BuildDependenciesVb buildDependenciesVb = new BuildDependenciesVb();
				buildDependenciesVb.setBuildModule(rs.getString("BUILD_MODULE"));
				buildDependenciesVb.setBuildModuleDesc(rs.getString("PROGRAM_DESCRIPTION"));
				return buildDependenciesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDesciptionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BuildDependenciesVb buildDependenciesVb = new BuildDependenciesVb();
				buildDependenciesVb.setBuildModuleDesc(rs.getString("PROGRAM_DESCRIPTION"));
				return buildDependenciesVb;
			}
		};
		return mapper;
	}	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BuildDependenciesVb buildDependenciesVb = new BuildDependenciesVb();
				buildDependenciesVb.setBuildModule(rs.getString("BUILD_MODULE"));
				buildDependenciesVb.setDependentBuild(rs.getString("DEPENDENT_BUILD"));
				buildDependenciesVb.setDependencyTypeAt(rs.getInt("DEPENDENCY_TYPE_AT"));
				buildDependenciesVb.setDependencyType(rs.getString("DEPENDENCY_TYPE"));
				buildDependenciesVb.setErrorTypeAt(rs.getInt("ERROR_TYPE_AT"));
				buildDependenciesVb.setErrorType(rs.getString("ERROR_TYPE"));
				buildDependenciesVb.setWaitTime(rs.getString("WAIT_TIME"));
				buildDependenciesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				buildDependenciesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				buildDependenciesVb.setMaker(rs.getInt("MAKER"));
				buildDependenciesVb.setVerifier(rs.getInt("VERIFIER"));
				buildDependenciesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				buildDependenciesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				buildDependenciesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return buildDependenciesVb;
			}
		};
		return mapper;
	}

	public List<BuildDependenciesVb> getQueryPopupResults(BuildDependenciesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.BUILD_MODULE, PG.PROGRAM_DESCRIPTION " + 
			" From BUILD_DEPENDENCIES TAppr join PROGRAMS PG on TAppr.BUILD_MODULE = PG.Program");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From BUILD_DEPENDENCIES_PEND TPend Where " + 
			"TAppr.BUILD_MODULE = TPend.BUILD_MODULE " + 
			"And TAppr.DEPENDENT_BUILD = TPend.DEPENDENT_BUILD)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.BUILD_MODULE, PG.PROGRAM_DESCRIPTION " +  
			" From BUILD_DEPENDENCIES_PEND TPend join PROGRAMS PG on TPend.BUILD_MODULE = PG.Program");
 
		try
		{
			if (ValidationUtil.isValid(dObj.getBuildModule()))
			{
				params.addElement("%" + dObj.getBuildModule().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BUILD_MODULE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BUILD_MODULE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDependentBuild()))
			{
				params.addElement("%" + dObj.getDependentBuild().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DEPENDENT_BUILD) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEPENDENT_BUILD) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDependencyType()) && !"-1".equalsIgnoreCase(dObj.getDependencyType()))
			{
				params.addElement(dObj.getDependencyType().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.DEPENDENCY_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEPENDENCY_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getErrorType()) && !"-1".equalsIgnoreCase(dObj.getErrorType()))
			{
				params.addElement(dObj.getErrorType());
				CommonUtils.addToQuery("UPPER(TAppr.ERROR_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ERROR_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getWaitTime()))
			{
				params.addElement(dObj.getWaitTime());
				CommonUtils.addToQuery("TAppr.WAIT_TIME = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.WAIT_TIME = ?", strBufPending);
			}
/*			if (dObj.getBuildDepStatus() != -1)
			{
				params.addElement(dObj.getBuildDepStatus());
				CommonUtils.addToQuery("TAppr.BUILD_DEP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUILD_DEP_STATUS = ?", strBufPending);
			}*/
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

		String orderBy = " Order By BUILD_MODULE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<BuildDependenciesVb> getQueryResults(BuildDependenciesVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.BUILD_MODULE,TAppr.DEPENDENT_BUILD, " + 
			"TAppr.DEPENDENCY_TYPE_AT,TAppr.DEPENDENCY_TYPE,TAppr.ERROR_TYPE_AT,TAppr.ERROR_TYPE, " + 
			"TAppr.WAIT_TIME," +
			"TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From BUILD_DEPENDENCIES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From BUILD_DEPENDENCIES_PEND TPend Where " + 
			"TAppr.BUILD_MODULE = TPend.BUILD_MODULE " + 
			"And TAppr.DEPENDENT_BUILD = TPend.DEPENDENT_BUILD) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.BUILD_MODULE,TPend.DEPENDENT_BUILD, " + 
			"TPend.DEPENDENCY_TYPE_AT,TPend.DEPENDENCY_TYPE,TPend.ERROR_TYPE_AT,TPend.ERROR_TYPE, " + 
			"TPend.WAIT_TIME," +
			"TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From BUILD_DEPENDENCIES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getBuildModule()))
			{
				params.addElement("%" + dObj.getBuildModule().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BUILD_MODULE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BUILD_MODULE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDependentBuild()))
			{
				params.addElement("%" + dObj.getDependentBuild().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DEPENDENT_BUILD) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEPENDENT_BUILD) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDependencyType()) && !"-1".equalsIgnoreCase(dObj.getDependencyType()))
			{
				params.addElement(dObj.getDependencyType());
				CommonUtils.addToQuery("UPPER(TAppr.DEPENDENCY_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEPENDENCY_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getErrorType()) && !"-1".equalsIgnoreCase(dObj.getErrorType()))
			{
				params.addElement(dObj.getErrorType());
				CommonUtils.addToQuery("UPPER(TAppr.ERROR_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ERROR_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getWaitTime()))
			{
				params.addElement(dObj.getWaitTime());
				CommonUtils.addToQuery("TAppr.WAIT_TIME = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.WAIT_TIME = ?", strBufPending);
			}
/*			if (dObj.getBuildDepStatus() != -1)
			{
				params.addElement("%" + dObj.getBuildDepStatus().toUpperCase() + "%" );
				CommonUtils.addToQuery("TAppr.BUILD_DEP_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUILD_DEP_STATUS like ?", strBufPending);
			}
*/			//check if the column [RECORD_INDICATOR] should be included in the query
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

			String orderBy = " Order By BUILD_MODULE, DEPENDENT_BUILD";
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

	public List<BuildDependenciesVb> getQueryResultsForReview(BuildDependenciesVb dObj, int intStatus){

		List<BuildDependenciesVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.BUILD_MODULE,TAppr.DEPENDENT_BUILD, " + 
			"TAppr.DEPENDENCY_TYPE_AT,TAppr.DEPENDENCY_TYPE,TAppr.ERROR_TYPE_AT,TAppr.ERROR_TYPE, " + 
			"TAppr.WAIT_TIME, TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
			" From BUILD_DEPENDENCIES TAppr Where TAppr.BUILD_MODULE = ?  And TAppr.DEPENDENT_BUILD = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.BUILD_MODULE,TPend.DEPENDENT_BUILD, " + 
			"TPend.DEPENDENCY_TYPE_AT,TPend.DEPENDENCY_TYPE,TPend.ERROR_TYPE_AT,TPend.ERROR_TYPE, " + 
			"TPend.WAIT_TIME, TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
			" From BUILD_DEPENDENCIES_PEND TPend Where TPend.BUILD_MODULE = ?  And TPend.DEPENDENT_BUILD = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getBuildModule());	//[BUILD_MODULE]
		objParams[1] = new String(dObj.getDependentBuild());	//[DEPENDENT_BUILD]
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
	public List<BuildDependenciesVb> getBuildModuleDesc(BuildDependenciesVb dObj)
	{
		List<BuildDependenciesVb> collTemp = null;
		String query = "select PROGRAM_DESCRIPTION from programs where program = '"+dObj.getBuildModule()+"'";			
		try
		{
			collTemp = getJdbcTemplate().query(query, getDesciptionMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
	@Override
	protected List<BuildDependenciesVb> selectApprovedRecord(BuildDependenciesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<BuildDependenciesVb> doSelectPendingRecord(BuildDependenciesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "BuildDependencies";
		serviceDesc = CommonUtils.getResourceManger().getString("buildDependencies");
		tableName = "BUILD_DEPENDENCIES";
		childTableName = "BUILD_DEPENDENCIES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}


	@Override
	protected int doInsertionPendWithDc(BuildDependenciesVb vObject){
		String query = "Insert Into BUILD_DEPENDENCIES_PEND( " + 
		"BUILD_MODULE, DEPENDENT_BUILD, DEPENDENCY_TYPE_AT, DEPENDENCY_TYPE, ERROR_TYPE_AT, " + 
			" ERROR_TYPE, WAIT_TIME, " +
			"RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getBuildModule(), vObject.getDependentBuild(), vObject.getDependencyTypeAt(), 
			 vObject.getDependencyType(), vObject.getErrorTypeAt(), vObject.getErrorType(), vObject.getWaitTime(), 
			 vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(BuildDependenciesVb vObject){
		String query = "Update BUILD_DEPENDENCIES Set " + 
		"DEPENDENCY_TYPE_AT = ?, DEPENDENCY_TYPE = ?, ERROR_TYPE_AT = ?, ERROR_TYPE = ?, WAIT_TIME = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where BUILD_MODULE = ? " +
		" And DEPENDENT_BUILD = ? ";

		Object args[] = {vObject.getDependencyTypeAt(), vObject.getDependencyType(), vObject.getErrorTypeAt(),
		 vObject.getErrorType(), vObject.getWaitTime(), 
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getBuildModule(), 
		vObject.getDependentBuild()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(BuildDependenciesVb vObject){
		String query = "Update BUILD_DEPENDENCIES_PEND Set " + 
		"DEPENDENCY_TYPE_AT = ?, DEPENDENCY_TYPE = ?, ERROR_TYPE_AT = ?, ERROR_TYPE = ?, WAIT_TIME = ?," +
		"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where BUILD_MODULE = ? " +
		" And DEPENDENT_BUILD = ? ";

		Object args[] = {vObject.getDependencyTypeAt(), vObject.getDependencyType(), vObject.getErrorTypeAt(), 
		 vObject.getErrorType(), vObject.getWaitTime(), 
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getBuildModule(), 
		vObject.getDependentBuild()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(BuildDependenciesVb vObject){
		String query = "Delete From BUILD_DEPENDENCIES_PEND Where " + 
		"BUILD_MODULE = ? And " + 
		"DEPENDENT_BUILD = ? " ;

		Object args[] = {vObject.getBuildModule(), vObject.getDependentBuild()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(BuildDependenciesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " BUILD_MODULE:" + vObject.getBuildModule();
			strErrMsg =  strErrMsg + " DEPENDENT_BUILD:" + vObject.getDependentBuild();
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
	protected String getAuditString(BuildDependenciesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getBuildModule() != null)
				strAudit.append(vObject.getBuildModule().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDependentBuild() != null)
				strAudit.append(vObject.getDependentBuild().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getDependencyTypeAt());
			strAudit.append("!|#");
			if(vObject.getDependencyType() != null)
				strAudit.append(vObject.getDependencyType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getErrorTypeAt());
			strAudit.append("!|#");
			if(vObject.getErrorType() != null)
				strAudit.append(vObject.getErrorType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getWaitTime());
			strAudit.append("!|#");
//			strAudit.append(vObject.getBuildDepStatusNt());
//			strAudit.append("!|#");
//			strAudit.append(vObject.getBuildDepStatus());
//			strAudit.append("!|#");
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
