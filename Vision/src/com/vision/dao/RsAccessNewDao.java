package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsAccessNewVb;

public class RsAccessNewDao extends AbstractDao<RsAccessNewVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
				rsAccessNewVb.setUserGroup(rs.getString("USER_GROUP"));
				rsAccessNewVb.setUserProfile(rs.getString("USER_PROFILE"));
				return rsAccessNewVb;
			}
		};
		return mapper;
	}
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
				rsAccessNewVb.setRsId(rs.getString("RS_ID"));
				rsAccessNewVb.setRsTypeAt(rs.getInt("RS_TYPE_AT"));
				rsAccessNewVb.setRsType(rs.getString("RS_TYPE"));
				rsAccessNewVb.setRaStatusNt(rs.getInt("RA_STATUS_NT"));
				rsAccessNewVb.setRaStatus(rs.getInt("RA_STATUS"));
				rsAccessNewVb.setDbStatus(rs.getInt("RA_STATUS"));
				rsAccessNewVb.setMaker(rs.getInt("MAKER"));
				rsAccessNewVb.setVerifier(rs.getInt("VERIFIER"));
				rsAccessNewVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				rsAccessNewVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				rsAccessNewVb.setDateCreation(rs.getString("DATE_CREATION"));
				rsAccessNewVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				rsAccessNewVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				rsAccessNewVb.setUserGroupAt(rs.getInt("USER_GROUP_AT"));
				rsAccessNewVb.setUserGroup(rs.getString("USER_GROUP"));
				rsAccessNewVb.setUserProfileAt(rs.getInt("USER_PROFILE_AT"));
				rsAccessNewVb.setUserProfile(rs.getString("USER_PROFILE"));
				return rsAccessNewVb;
			}
		};
		return mapper;
	}

	public List<RsAccessNewVb> getQueryPopupResults(RsAccessNewVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.USER_GROUP, " + 
			" TAppr.USER_PROFILE" + 
			" From RS_ACCESS_NEW TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From RS_ACCESS_NEW_PEND TPend Where " + 
			" TAppr.USER_GROUP = TPend.USER_GROUP " + 
			" And TAppr.USER_PROFILE = TPend.USER_PROFILE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.USER_GROUP, " + 
			" TPend.USER_PROFILE" + 
			" From RS_ACCESS_NEW_PEND TPend ");

		try
		{
			if (dObj.getRaStatus() != -1)
			{
				params.addElement(dObj.getRaStatus());
				CommonUtils.addToQuery("TAppr.RA_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RA_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement(dObj.getUserGroup().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.USER_GROUP) = ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_GROUP) = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserProfile()) && !"-1".equalsIgnoreCase(dObj.getUserProfile()))
			{
				params.addElement(dObj.getUserProfile().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.USER_PROFILE) = ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_PROFILE) = ?", strBufPending);
			}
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

		String orderBy = " Order By USER_GROUP, USER_PROFILE ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<RsAccessNewVb> getQueryResults(RsAccessNewVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults(); 
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.RS_ID, " + 
			"TAppr.RS_TYPE,TAppr.RS_TYPE_AT,TAppr.RA_STATUS_NT, " + 
			"TAppr.RA_STATUS,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.USER_GROUP_AT,TAppr.USER_GROUP, " + 
			"TAppr.USER_PROFILE,TAppr.USER_PROFILE_AT From RS_ACCESS_NEW TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From RS_ACCESS_NEW_PEND TPend Where " +  
				" TAppr.USER_GROUP = TPend.USER_GROUP " + 
				" And TAppr.USER_PROFILE = TPend.USER_PROFILE )");

		StringBuffer strBufPending = new StringBuffer("Select TPend.RS_ID, " + 
			"TPend.RS_TYPE,TPend.RS_TYPE_AT,TPend.RA_STATUS_NT, " + 
			"TPend.RA_STATUS,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.USER_GROUP_AT,TPend.USER_GROUP, " + 
			"TPend.USER_PROFILE,TPend.USER_PROFILE_AT From RS_ACCESS_NEW_PEND TPend ");

		try
		{
			if (dObj.getRaStatus() != -1)
			{
				params.addElement(dObj.getRaStatus());
				CommonUtils.addToQuery("TAppr.RA_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RA_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement("%" + dObj.getUserGroup().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.USER_GROUP) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_GROUP) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserProfile()) && !"-1".equalsIgnoreCase(dObj.getUserProfile()))
			{
				params.addElement("%" + dObj.getUserProfile().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.USER_PROFILE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_PROFILE) like ?", strBufPending);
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

			String orderBy = " Order By USER_GROUP, USER_PROFILE ";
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
	
	public List<RsAccessNewVb> getQueryResultsForReview(RsAccessNewVb dObj, int intStatus){
		List<RsAccessNewVb> collTemp = null;
		int intKeyFieldsCount = 2;
		logger.info("Executing the getQueryResultsForReview");
		StringBuffer strQueryAppr = new StringBuffer(" Select TAppr.RS_TYPE_AT, " + 
			" TAppr.RS_TYPE, TAppr.RS_ID, TAppr.RA_STATUS_NT, " + 
			" TAppr.RA_STATUS,TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			" format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			" TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.USER_GROUP_AT, TAppr.USER_GROUP, " + 
			" TAppr.USER_PROFILE_AT , TAppr.USER_PROFILE From RS_ACCESS_NEW TAppr " + 
			" Where TAppr.USER_GROUP = ?  And TAppr.USER_PROFILE = ? ");
		
		StringBuffer strQueryPend = new StringBuffer(" Select TPend.RS_TYPE_AT, " + 
			" TPend.RS_TYPE, TPend.RS_ID, TPend.RA_STATUS_NT, " + 
			" TPend.RA_STATUS, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			" format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			" TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.USER_GROUP_AT, TPend.USER_GROUP, " + 
			" TPend.USER_PROFILE_AT, TPend.USER_PROFILE From RS_ACCESS_NEW_PEND TPend " + 
			" Where  TPend.USER_GROUP = ?  And TPend.USER_PROFILE = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getUserGroup());	//[USER_GROUP]
		objParams[1] = new String(dObj.getUserProfile());	//[USER_PROFILE]
		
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
	
	public List<RsAccessNewVb> getQueryResultsForUpdate(RsAccessNewVb dObj, int intStatus){
		List<RsAccessNewVb> collTemp = null;
		int intKeyFieldsCount = 2;
		
		if(ValidationUtil.isValid(dObj.getRsId())){
			intKeyFieldsCount = 3;
		}
		logger.info("Executing the getQueryResultsForUpdate");
		StringBuffer strQueryAppr = new StringBuffer(" Select TAppr.RS_TYPE_AT, " + 
			" TAppr.RS_TYPE, TAppr.RS_ID, TAppr.RA_STATUS_NT, " + 
			" TAppr.RA_STATUS,TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			" format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			" TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR,TAppr.USER_GROUP_AT,TAppr.USER_GROUP, " + 
			" TAppr.USER_PROFILE,  TAppr.USER_PROFILE_AT  From RS_ACCESS_NEW TAppr " + 
			" Where TAppr.USER_GROUP = ?  And TAppr.USER_PROFILE = ? ");

		
		StringBuffer strQueryPend = new StringBuffer(" Select TPend.RS_TYPE_AT, " + 
			" TPend.RS_TYPE, TPend.RS_ID, TPend.RA_STATUS_NT, " + 
			" TPend.RA_STATUS, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			" format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			" TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR,TPend.USER_GROUP_AT,TPend.USER_GROUP, " + 
			" TPend.USER_PROFILE, TPend.USER_PROFILE_AT  From RS_ACCESS_NEW_PEND TPend " + 
			" Where TPend.USER_GROUP = ?  And TPend.USER_PROFILE = ?  ");

		if(ValidationUtil.isValid(dObj.getRsId())){
			strQueryAppr  = strQueryAppr.append("AND TAppr.RS_ID = ? ");
			strQueryPend  = strQueryPend.append("AND TPend.RS_ID = ? ");
		}
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getUserGroup());	 //  [USER_GROUP]
		objParams[1] = new String(dObj.getUserProfile()); // [USER_PROFILE]
		
		if(ValidationUtil.isValid(dObj.getRsId())){
			objParams[2] = new String(dObj.getRsId());     // [RS_ID]
		}
		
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
	protected List<RsAccessNewVb> selectApprovedRecord(RsAccessNewVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	protected List<RsAccessNewVb> selectApprovedRecordBasedonRsID(RsAccessNewVb vObject){
		return getQueryResultsForUpdate(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<RsAccessNewVb> doSelectPendingRecord(RsAccessNewVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "Rs Access";
		serviceDesc = CommonUtils.getResourceManger().getString("RSAccess");
		tableName = "RS_ACCESS_NEW";
		childTableName = "RS_ACCESS_NEW";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(RsAccessNewVb records){return records.getRaStatus();}

	@Override
	protected void setStatus(RsAccessNewVb vObject,int status){vObject.setRaStatus(status);}

	@Override
	protected int doInsertionAppr(RsAccessNewVb vObject){
		String query = "Insert Into RS_ACCESS_NEW( " + 
		" RS_TYPE_AT, RS_TYPE, RS_ID, RA_STATUS_NT, " + 
			" RA_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, USER_GROUP_AT, USER_GROUP, USER_PROFILE, " + 
			" USER_PROFILE_AT) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, Getdate(), Getdate(), ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getRsTypeAt(), vObject.getRsType(), 
			  vObject.getRsId(), vObject.getRaStatusNt(), vObject.getRaStatus(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getUserGroupAt(), vObject.getUserGroup(),
			 vObject.getUserProfile(), vObject.getUserProfileAt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertApprRecord(RsAccessNewVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.ADD;
		strErrorDesc  = "";
		strCurrentOperation = Constants.ADD;
		setServiceDefaults();
		try {
			return doInsertApprRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	
	@Override
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doUpdateApprRecord(RsAccessNewVb vObject) throws RuntimeCustomException  {
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		try {
			return doUpdateApprRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error in Modify.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(RsAccessNewVb vObject) throws RuntimeCustomException {
		List<RsAccessNewVb> collTemp = null;
		RsAccessNewVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		List<RsAccessNewVb> colTempUP= selectApprovedRecord(vObject);
        String[] s1= new String[colTempUP.size()];
		for(int k=0;k<colTempUP.size(); k++){
			s1[k]=colTempUP.get(k).getRsId();
		}
		if(ValidationUtil.isValid(vObject.getRsId())){
			String[] data= vObject.getRsId().split(",");
			String[] dataType= vObject.getRsType().split(",");
			String userGroup= vObject.getUserGroup();
			String userProfile= vObject.getUserProfile();
			/*Retrieving old data*/
			if(colTempUP.size()>0){
				List<String> s1List = new ArrayList(Arrays.asList(data));
				int rec=0;
				for (String s : s1) {
				  if (!s1List.contains(s)) {
				    retVal = doDeleteAppr(colTempUP.get(rec));
				    if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				  }
				  rec++;
				}
			}
			for(int k=0; k<data.length; k++){
				vObject.setRsId(data[k]);
				vObject.setRsType(dataType[k]);
				vObject.setUserGroup(userGroup);
				vObject.setUserProfile(userProfile);
				collTemp = selectApprovedRecordBasedonRsID(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				vObject.setVerifier(getIntCurrentUserId());
				if (collTemp.size() == 0){
					retVal = doInsertionAppr(vObject);	
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(RsAccessNewVb vObject) throws RuntimeCustomException {
		List<RsAccessNewVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation = Constants.ADD;		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<RsAccessNewVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		if(ValidationUtil.isValid(vObject.getRsId())){
			String[] data= vObject.getRsId().split(",");
			String[] dataType= vObject.getRsType().split(",");
			String userGroup= vObject.getUserGroup();
			String userProfile= vObject.getUserProfile();
			
			for(int k=0; k<data.length; k++){
				vObject.setRsId(data[k]);
				vObject.setRsType(dataType[k]);
				vObject.setUserGroup(userGroup);
				vObject.setUserProfile(userProfile);
				
				retVal = doInsertionAppr(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doDeleteApprRecord(RsAccessNewVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		try {
			return doDeleteApprRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(RsAccessNewVb vObject) throws RuntimeCustomException {
		List<RsAccessNewVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		RsAccessNewVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<RsAccessNewVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		vObjectlocal = ((ArrayList<RsAccessNewVb>)collTemp).get(0);
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		vObject.setStaticDelete(false);
		if(vObject.isStaticDelete()){
			vObjectlocal.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObjectlocal, Constants.PASSIVATE);
			vObjectlocal.setVerifier(getIntCurrentUserId());
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateApprDel(vObjectlocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			retVal = doDeleteApprUP(vObject);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal < Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = writeAuditLog(null,vObject);
		vObject.setRecordIndicator(-1);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected int doInsertionPend(RsAccessNewVb vObject){
		String query = " Insert Into RS_ACCESS_NEW_PEND(RS_TYPE_AT, RS_TYPE, RS_ID, RA_STATUS_NT, " + 
					" RA_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " + 
					" RECORD_INDICATOR_NT, RECORD_INDICATOR, USER_GROUP_AT, USER_GROUP, USER_PROFILE, " + 
					" USER_PROFILE_AT) " + 
					" Values (?, ?, ?, ?, ?, ?, ?, ?, Getdate(), Getdate(), ?, ?, ?, ?, ?, ?)";
		
		Object args[] = {vObject.getRsTypeAt(), vObject.getRsType(),  vObject.getRsId(), vObject.getRaStatusNt(), vObject.getRaStatus(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getUserGroupAt(), vObject.getUserGroup(),
			 vObject.getUserProfile(), vObject.getUserProfileAt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(RsAccessNewVb vObject){
		String query = " Insert Into RS_ACCESS_NEW_PEND( " + 
		" RS_TYPE_AT, RS_TYPE, RS_ID, RA_STATUS_NT, " + 
			" RA_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, USER_GROUP_AT, USER_GROUP, USER_PROFILE, " + 
			" USER_PROFILE_AT) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, Getdate(),  " + 
			"CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getRsTypeAt(), vObject.getRsType(),  
			 vObject.getRsId(), vObject.getRaStatusNt(), vObject.getRaStatus(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(), 
			 vObject.getUserGroup(), vObject.getUserProfile(), vObject.getUserProfileAt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(RsAccessNewVb vObject){
		String query = " Update RS_ACCESS_NEW Set " + 
		" RS_TYPE_AT = ?, RS_TYPE = ?, RA_STATUS_NT = ?, RA_STATUS = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = Getdate(), RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, USER_GROUP_AT = ?, USER_PROFILE_AT = ? " + 
		" Where RS_ID = ? "  +
		" And USER_GROUP = ?  " +
		" And USER_PROFILE = ?  ";

		Object args[] = {vObject.getRsTypeAt(),vObject.getRsType(),  vObject.getRaStatusNt(),
		 vObject.getRaStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(),
		 vObject.getUserProfileAt(), 
		vObject.getRsId(),
		vObject.getUserGroup(), 
		vObject.getUserProfile()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(RsAccessNewVb vObject){
		logger.info("in the doUpdatePend method()");
		String query = " Update RS_ACCESS_NEW_PEND Set " + 
		" RS_TYPE_AT = ?, RS_TYPE = ?, RA_STATUS_NT = ?, RA_STATUS = ?, MAKER = ?," +
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = Getdate(), RECORD_INDICATOR_NT = ?," +
		" RECORD_INDICATOR = ?, USER_GROUP_AT = ?, USER_PROFILE_AT = ? " + 
		" Where RS_ID = ? "  +
		" And USER_GROUP = ?  " +
		" And USER_PROFILE = ?  ";

		Object args[] = {vObject.getRsTypeAt(), vObject.getRsType(),vObject.getRaStatusNt(),  
		vObject.getRaStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(), 
		vObject.getUserProfileAt(), 
		vObject.getRsId(),
		vObject.getUserGroup(), 
		vObject.getUserProfile()};
		return getJdbcTemplate().update(query,args);
	}

	protected int doUpdateApprUP(RsAccessNewVb vObject){
		String query = " Update RS_ACCESS_NEW Set RS_TYPE_AT = ?, RS_TYPE = ?, RA_STATUS_NT = ?, " + 
		" RA_STATUS = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = Getdate(), RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, USER_GROUP_AT = ?, USER_PROFILE_AT = ?  " + 
		" Where RS_ID = ? " +
		" And USER_GROUP = ? " +
		" And USER_PROFILE = ? ";

		Object args[] = {vObject.getRsTypeAt(),vObject.getRsType(), vObject.getRaStatusNt() ,vObject.getRaStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(),
		 vObject.getUserProfileAt(), 
		vObject.getRsId(),
		vObject.getUserGroup(), 
		vObject.getUserProfile()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateApprDel(RsAccessNewVb vObject){
		String query = " Update RS_ACCESS_NEW Set RA_STATUS = ?, MAKER = ?, " + 
		" VERIFIER = ?, DATE_LAST_MODIFIED = Getdate() "+ 
		" Where USER_GROUP = ? " +
		" And USER_PROFILE = ? and RS_ID =?";
		Object args[] = {vObject.getRaStatus(), vObject.getMaker(), vObject.getVerifier(),vObject.getUserGroup(),vObject.getUserProfile(),vObject.getRsId()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(RsAccessNewVb vObject){
		String query = " Delete From RS_ACCESS_NEW Where " + 
		" USER_GROUP = ? and " + 
		" USER_PROFILE = ? and RS_ID =? " ;

		Object args[] = { vObject.getUserGroup(), vObject.getUserProfile(), vObject.getRsId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doDeleteApprUP(RsAccessNewVb vObject){
		String query = " Delete From RS_ACCESS_NEW Where " + 
		" USER_GROUP = ? and " + 
		" USER_PROFILE = ? and RS_ID =? " ;

		Object args[] = {  vObject.getUserGroup(), vObject.getUserProfile(), vObject.getRsId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(RsAccessNewVb vObject){
		String query = " Delete From RS_ACCESS_NEW_PEND Where " + 
		" USER_GROUP = ? and " + 
		" USER_PROFILE = ? and RS_ID =? " ;

		Object args[] = { vObject.getUserGroup(), vObject.getUserProfile(), vObject.getRsId()};

		return getJdbcTemplate().update(query,args);
	}
	
	public List<ReportsWriterVb> getRSAccessFolderStructure(String userGroup,String userProfile) throws SQLException{
		String columnNameErr="";
		setServiceDefaults();
		String query = "";
		try{
			
			query =	"SELECT rs_c.rs_parent_category rs_parent_category, "+ 
					" (SELECT x1.rs_category_desc  FROM rs_categories x1  "+
					" WHERE x1.rs_category =  rs_c.rs_parent_category  "+
					" AND x1.rs_cat_status = 0) rs_par_category_desc,  "+
					" rs_c.rs_category, "+
					" rs_c.rs_category_desc, "+
					" t1.rs_category a,  "+
					" 'Folder' b  "+
					" FROM rs_categories rs_c Left Outer Join "+
					" (SELECT rs_id rs_category  "+
					" FROM rs_access_new  "+
					" WHERE rs_type = 'CATEGORY'  "+
					" AND ra_status = 0  "+
					" AND user_group =  '" + userGroup + "'  "+
					" AND user_profile =  '" + userProfile + "' "+
					" and rs_id !='') t1  On "+
					" rs_c.rs_category = t1.rs_category "+
					" WHERE rs_c.rs_cat_status = 0 "+
					" Union "+
					" SELECT   rs_rcl.rs_category rs_parent_category,  rs_c.rs_category_desc rs_par_category_desc, "+
					" rs.report_id rs_category,  rs.report_description rs_category_desc, t1.report_id, 'Report' b  "+
					" FROM rs_categories rs_c, rs_report_cat_linker rs_rcl Left Outer Join  "+
					" report_suite rs On rs_rcl.report_id = rs.report_id Left Outer Join "+
					" (SELECT rs_id report_id  FROM rs_access_new  "+
					" WHERE rs_type = 'REPORT'  AND ra_status = 0  "+
					" AND user_group =  '" + userGroup + "'  AND user_profile =  '" + userProfile + "' "+
					" and rs_id !='') t1 On  rs_rcl.report_id = t1.report_id  "+
					" WHERE rs_rcl.rs_category = rs_c.rs_category  "+
					" AND rs_c.rs_cat_status = 0  "+
					" AND rs_rcl.rs_link_status = 0  "+
					" AND IsNull(rs.rs_status, 0) = 0 "+
					" and rs.report_id is not null "+
					" ORDER BY rs_parent_category, rs_category";
				List<ReportsWriterVb> tempPromptsList = getJdbcTemplate().query(query, getRSAccessTreeMapper());
				return tempPromptsList;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			strErrorDesc = strErrorDesc+" - "+columnNameErr;
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	private RowMapper getRSAccessTreeMapper() {
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
				reporterWriterVb.setReportCategory(rs.getString("RS_PARENT_CATEGORY"));
				reporterWriterVb.setReportCategoryDesc(rs.getString("RS_PAR_CATEGORY_DESC"));
				reporterWriterVb.setSubCategory(rs.getString("RS_CATEGORY"));
				reporterWriterVb.setSubCategoryDesc(rs.getString("RS_CATEGORY_DESC"));
				reporterWriterVb.setCaption1(rs.getString("A"));
				reporterWriterVb.setCaption2(rs.getString("B"));
				return reporterWriterVb;
			}
		};
		return mapper;
	}

	@Override
	protected String frameErrorMessage(RsAccessNewVb vObject, String strOperation)
	{
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " USER_GROUP:" + vObject.getUserGroup();
			strErrMsg =  strErrMsg + " USER_PROFILE:" + vObject.getUserProfile();
			strErrMsg =  strErrMsg + " RS_ID:" + vObject.getRsId();
			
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
	protected String getAuditString(RsAccessNewVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append("RS_TYPE_AT"+auditDelimiterColVal+vObject.getRsTypeAt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getRsType()) && !"-1".equalsIgnoreCase(vObject.getRsType()))
				strAudit.append("RS_TYPE"+auditDelimiterColVal+vObject.getRsType().trim());
			else
				strAudit.append("RS_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRsId()) && !"-1".equalsIgnoreCase(vObject.getRsId()) )
				strAudit.append("RS_ID"+auditDelimiterColVal+vObject.getRsId().trim());
			else
				strAudit.append("RS_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("RA_STATUS_NT"+auditDelimiterColVal+vObject.getRaStatusNt());
			strAudit.append(auditDelimiter);
			strAudit.append("RA_STATUS"+auditDelimiterColVal+vObject.getRaStatus());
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

			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			strAudit.append("USER_GROUP_AT"+auditDelimiterColVal+vObject.getUserGroupAt());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getUserGroup()) && !"-1".equalsIgnoreCase(vObject.getUserGroup()))
				strAudit.append("USER_GROUP"+auditDelimiterColVal+vObject.getUserGroup().trim());
			else
				strAudit.append("USER_GROUP"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getUserProfile()) && !"-1".equalsIgnoreCase(vObject.getUserProfile()))
				strAudit.append("USER_PROFILE"+auditDelimiterColVal+vObject.getUserProfile().trim());
			else
				strAudit.append("USER_PROFILE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("USER_PROFILE_AT"+auditDelimiterColVal+vObject.getUserProfileAt());
			strAudit.append(auditDelimiter);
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
