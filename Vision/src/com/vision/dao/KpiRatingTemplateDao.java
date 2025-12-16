package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.KpiRatingTemplateVb;


public class KpiRatingTemplateDao extends AbstractDao<KpiRatingTemplateVb> {

	KpiTemplateDetailsDao kpiTemplateDetailsDao;
	protected void setServiceDefaults(){
		serviceName = "KpiRatingTemplate";
		serviceDesc = CommonUtils.getResourceManger().getString("kpiRatingTemaplate");
		tableName = "KPI_RATING_TEMPLATE";
		childTableName = "KPI_RATING_TEMPLATE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
public RowMapper getQueryPopupMapper(){
	RowMapper mapper = new RowMapper() {
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			KpiRatingTemplateVb kpiRatingTemplateVb = new KpiRatingTemplateVb();
			kpiRatingTemplateVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
			kpiRatingTemplateVb.setTemplateIdDesc(rs.getString("DESCRIPTION"));
			kpiRatingTemplateVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
			return kpiRatingTemplateVb;
		}
	};
	return mapper;
}
public RowMapper getMapper(){
	RowMapper mapper = new RowMapper() {
		public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
			KpiRatingTemplateVb kpiRatingTemplateVb = new KpiRatingTemplateVb();
			kpiRatingTemplateVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
			kpiRatingTemplateVb.setTemplateIdDesc(rs.getString("DESCRIPTION"));
			kpiRatingTemplateVb.setRtStatusNt(rs.getInt("RT_STATUS_NT"));
			kpiRatingTemplateVb.setRtStatus(rs.getInt("RT_STATUS"));
			kpiRatingTemplateVb.setDbStatus(rs.getInt("RT_STATUS"));
			kpiRatingTemplateVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
			kpiRatingTemplateVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
			kpiRatingTemplateVb.setMaker(rs.getLong("MAKER"));
			kpiRatingTemplateVb.setVerifier(rs.getLong("VERIFIER"));
			kpiRatingTemplateVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
			kpiRatingTemplateVb.setDateCreation(rs.getString("DATE_CREATION"));
			kpiRatingTemplateVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
			kpiRatingTemplateVb.setRatingType(rs.getString("RATING_TYPE"));
			kpiRatingTemplateVb.setTarget(rs.getString("TARGET"));
			return kpiRatingTemplateVb;
		}
	};
	return mapper;
}
@Override
public List<KpiRatingTemplateVb> getQueryPopupResults(KpiRatingTemplateVb dObj){
	Vector<Object> params = new Vector<Object>();
	StringBuffer strBufApprove = new StringBuffer("Select TAppr.RATING_TEMPLATE_ID," +
			"TAppr.DESCRIPTION,TAppr.RECORD_INDICATOR From KPI_RATING_TEMPLATE TAppr");
		String strWhereNotExists = new String(" Not Exists (Select 'X' From KPI_RATING_TEMPLATE_PEND TPend Where TPend.RATING_TEMPLATE_ID = TAppr.RATING_TEMPLATE_ID)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.RATING_TEMPLATE_ID," +
	"TPend.DESCRIPTION,TPend.RECORD_INDICATOR From KPI_RATING_TEMPLATE_PEND TPend");
	try
	{
		if (dObj.getRtStatus() != -1)
		{
			params.addElement(new Integer(dObj.getRtStatus()));
			CommonUtils.addToQuery("TAppr.RT_STATUS = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.RT_STATUS = ?", strBufPending);
		}
		if (ValidationUtil.isValid(dObj.getTemplateId())){
			params.addElement("%" + dObj.getTemplateId().toUpperCase() + "%");
			CommonUtils.addToQuery("UPPER(TAppr.RATING_TEMPLATE_ID) LIKE ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TPend.RATING_TEMPLATE_ID) LIKE ?", strBufPending);
		} 
		if (ValidationUtil.isValid(dObj.getTemplateIdDesc())){
			params.addElement("%" + dObj.getTemplateIdDesc().toUpperCase() + "%");
			CommonUtils.addToQuery("UPPER(TAppr.DESCRIPTION) LIKE ?", strBufApprove);
			CommonUtils.addToQuery("UPPER(TPend.DESCRIPTION) LIKE ?", strBufPending);
		}
		if (ValidationUtil.isValid(dObj.getRatingType()) && !"-1".equalsIgnoreCase(dObj.getRatingType())){
			params.addElement(dObj.getRatingType());
			CommonUtils.addToQuery("TAppr.RATING_TYPE = ?", strBufApprove);
			CommonUtils.addToQuery("TPend.RATING_TYPE = ?", strBufPending);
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
		String orderBy = " Order By RATING_TEMPLATE_ID ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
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
public List<KpiRatingTemplateVb> getQueryResults(KpiRatingTemplateVb dObj, int intStatus){

	List<KpiRatingTemplateVb> collTemp = null;
	final int intKeyFieldsCount = 1;
	setServiceDefaults();
	StringBuffer strBufApprove = new StringBuffer("Select TAppr.RATING_TEMPLATE_ID," +
			"TAppr.DESCRIPTION," +
			"TAppr.RT_STATUS_NT, TAppr.RT_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.RATING_TYPE, RTRIM(LTRIM(format(TAppr.TARGET,'N2'))) TARGET " +
			" From KPI_RATING_TEMPLATE TAppr " + 
			"Where TAppr.RATING_TEMPLATE_ID = ?");
	StringBuffer strBufPending = new StringBuffer("Select TPend.RATING_TEMPLATE_ID," +
			"TPend.DESCRIPTION," +
			"TPend.RT_STATUS_NT, TPend.RT_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.RATING_TYPE, RTRIM(LTRIM(format( TPend.TARGET,'N2'))) TARGET " +
			" From KPI_RATING_TEMPLATE_PEND TPend " + 
			"Where TPend.RATING_TEMPLATE_ID = ?");

	Object objParams[] = new Object[intKeyFieldsCount];
	objParams[0] = new String(dObj.getTemplateId());//[COUNTRY]
	
	try
	{if(!dObj.isVerificationRequired()){intStatus =0;}
		if(intStatus == 0)
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getMapper());
		}else{
			logger.info("Executing pending query");
			collTemp = getJdbcTemplate().query(strBufPending.toString(),objParams,getMapper());
		}
		return collTemp;
	}catch(Exception ex){
		ex.printStackTrace();
		logger.error("Error: getQueryResults Exception :   ");
		if(intStatus == 0)
			logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove));
		else
			logger.error(((strBufPending == null) ? "strQueryPend is Null" : strBufPending));

		if (objParams != null)
			for(int i=0 ; i< objParams.length; i++)
				logger.error("objParams[" + i + "]" + objParams[i].toString());
		return null;
	}
}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(KpiRatingTemplateVb vObject) throws RuntimeCustomException{
		List<KpiRatingTemplateVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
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
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getKpiTemplateDetailsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(KpiRatingTemplateVb vObject) throws RuntimeCustomException{
		List<KpiRatingTemplateVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getTemplateId(),vObject.getTemplateIdDesc()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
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
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}

		for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getKpiTemplateDetailsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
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
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(KpiRatingTemplateVb vObject) throws RuntimeCustomException {
		List<KpiRatingTemplateVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		KpiRatingTemplateVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getTemplateId(),vObject.getTemplateIdDesc()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectLocal = collTemp.get(0);
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getKpiTemplateDetailsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getKpiTemplateDetailsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(KpiRatingTemplateVb vObject) throws RuntimeCustomException {
		List<KpiRatingTemplateVb> collTemp = null;
		KpiRatingTemplateVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = collTemp.get(0);
			if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_INSERT);
					retVal = doUpdatePend(vObject);
				}else{
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_UPDATE);
					retVal = doUpdatePend(vObject);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getKpiTemplateDetailsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getKpiTemplateDetailsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getTemplateId(),vObject.getTemplateIdDesc()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(KpiTemplateDetailsVb lObject :vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(KpiRatingTemplateVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(KpiTemplateDetailsVb lObject :vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(KpiRatingTemplateVb vObject) {
		List<KpiRatingTemplateVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		KpiRatingTemplateVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getRtStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		vObjectLocal.setVerifier(0);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectLocal.setMaker(intCurrentUserId);
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		KpiTemplateDetailsVb dObj = new KpiTemplateDetailsVb();
		dObj.setTemplateId(vObject.getTemplateId());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<KpiTemplateDetailsVb> kpiTempDetails = getKpiTemplateDetailsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(KpiTemplateDetailsVb lObject : kpiTempDetails){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getKpiTemplateDetailsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofChildDelete(lObject, vObject.getKpiTemplateDetails());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(KpiTemplateDetailsVb pObject,List<KpiTemplateDetailsVb> kpiTemplateDetails){
		if(kpiTemplateDetails == null || kpiTemplateDetails.isEmpty() || pObject == null)
			return;
		for(KpiTemplateDetailsVb lObject :kpiTemplateDetails){
			if(lObject.getTemplateId() ==pObject.getTemplateId()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setRtDetailStatus(pObject.getRtDetailStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
		private ExceptionCode doDeleteChildRecord(KpiRatingTemplateVb vObject) {
			ExceptionCode exceptionCode = null;
			for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getKpiTemplateDetailsDao().doDeleteRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Delete - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Delete - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
	
	private ExceptionCode doDeleteApprParentRecord(KpiRatingTemplateVb vObject){
		List<KpiRatingTemplateVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		KpiRatingTemplateVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getRtStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setRtStatus(Constants.PASSIVATE);
			vObject.setRtStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		KpiTemplateDetailsVb dObj = new KpiTemplateDetailsVb();
		dObj.setTemplateId(vObject.getTemplateId());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<KpiTemplateDetailsVb> kpiTempDetails = getKpiTemplateDetailsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(KpiTemplateDetailsVb lObject : kpiTempDetails){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getKpiTemplateDetailsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(lObject, vObject.getKpiTemplateDetails());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setRtStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(KpiTemplateDetailsVb vObject,List<KpiTemplateDetailsVb> kpiTemplateDetails){
		if(kpiTemplateDetails == null || kpiTemplateDetails.isEmpty() || vObject == null)
			return;
		for(KpiTemplateDetailsVb lObject :kpiTemplateDetails){
			if(lObject.getTemplateId() ==vObject.getTemplateId()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setRtDetailStatus(vObject.getRtDetailStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(KpiRatingTemplateVb vObject){
		ExceptionCode exceptionCode = null;
		for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getKpiTemplateDetailsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode doApproveRecord(KpiRatingTemplateVb vObject, boolean staticDelete) throws RuntimeCustomException {
		KpiRatingTemplateVb oldContents = null;
		KpiRatingTemplateVb vObjectlocal = null;
		List<KpiRatingTemplateVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getTemplateId(),vObject.getTemplateIdDesc()))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(KpiTemplateDetailsVb lObject :vObject.getKpiTemplateDetails()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getKpiTemplateDetailsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If record already exists in the approved table, reject the addition
			if (collTemp.isEmpty()){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = collTemp.get(0);
			vObjectlocal.setVerifier(intCurrentUserId);
			if (vObjectlocal.getMaker() == intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
			{
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = collTemp.get(0);
			}
			List<KpiTemplateDetailsVb> kpiTempDetails =  vObject.getKpiTemplateDetails();
			//If None of the child is selected make a query and get all Rating Template Details for Rating Template
			if(!isChildSelected){
				KpiTemplateDetailsVb dObj = new KpiTemplateDetailsVb();
				dObj.setTemplateId(vObject.getTemplateId());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				kpiTempDetails = getKpiTemplateDetailsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			}
			for(KpiTemplateDetailsVb lObject : kpiTempDetails){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getKpiTemplateDetailsDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template- Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofChildDelete(lObject, vObject.getKpiTemplateDetails());
				}
			}

			if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
			{
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Add";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					retVal = doUpdateAppr(vObjectlocal);
				}

				// Modify the existing contents of the record in Approved table

				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setRtStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setRtStatus(Constants.PASSIVATE); 
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					vObject.setRecordIndicator(-1);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);
			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public ExceptionCode doRejectRecord(KpiRatingTemplateVb vObject)throws RuntimeCustomException {
		KpiRatingTemplateVb vObjectlocal = null;
		List<KpiRatingTemplateVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			for(KpiTemplateDetailsVb lObject :vObject.getKpiTemplateDetails()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(KpiTemplateDetailsVb lObject : vObject.getKpiTemplateDetails()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getKpiTemplateDetailsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			KpiTemplateDetailsVb dObj = new KpiTemplateDetailsVb();
			dObj.setTemplateId(vObject.getTemplateId());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<KpiTemplateDetailsVb> kpiTempDetails = (List<KpiTemplateDetailsVb>) getKpiTemplateDetailsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
		
			for(KpiTemplateDetailsVb lObject : kpiTempDetails){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getKpiTemplateDetailsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("KPI Rating Template - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("KPI Rating Template - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getKpiTemplateDetails());
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected List<KpiRatingTemplateVb> selectApprovedRecord(KpiRatingTemplateVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<KpiRatingTemplateVb> doSelectPendingRecord(KpiRatingTemplateVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<KpiRatingTemplateVb> getQueryResultsForReview(KpiRatingTemplateVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	protected int getStatus(KpiRatingTemplateVb records){return records.getRtStatus();}

	@Override
	protected void setStatus(KpiRatingTemplateVb vObject,int status){vObject.setRtStatus(status);}
	@Override
	protected int doInsertionAppr(KpiRatingTemplateVb vObject){
		String query = "Insert Into KPI_RATING_TEMPLATE( " + 
		"RATING_TEMPLATE_ID,DESCRIPTION, RT_STATUS_NT, RT_STATUS," + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION, RATING_TYPE, TARGET) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?)";

		Object args[] = {vObject.getTemplateId(), vObject.getTemplateIdDesc(), 
				 vObject.getRtStatusNt(), vObject.getRtStatus(), vObject.getRecordIndicatorNt(),
				 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
				 vObject.getRatingType(), vObject.getTarget()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(KpiRatingTemplateVb vObject){
		String query = "Insert Into KPI_RATING_TEMPLATE_PEND( " + 
		"RATING_TEMPLATE_ID,DESCRIPTION, RT_STATUS_NT, RT_STATUS," + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION, RATING_TYPE) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?)";
		Object args[] = {vObject.getTemplateId(), vObject.getTemplateIdDesc(), 
				 vObject.getRtStatusNt(), vObject.getRtStatus(), vObject.getRecordIndicatorNt(),
				 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRatingType()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionPendWithDc(KpiRatingTemplateVb vObject){
		String query = "Insert Into KPI_RATING_TEMPLATE_PEND( " + 
		"RATING_TEMPLATE_ID,DESCRIPTION, RT_STATUS_NT, RT_STATUS," + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION, RATING_TYPE, TARGET ) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103), ?, ?)";

		Object args[] = {vObject.getTemplateId(), vObject.getTemplateIdDesc(), 
				 vObject.getRtStatusNt(), vObject.getRtStatus(), vObject.getRecordIndicatorNt(),
				 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
				 vObject.getDateCreation(), vObject.getRatingType(), vObject.getTarget()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateAppr(KpiRatingTemplateVb vObject){
		String query = "Update KPI_RATING_TEMPLATE Set " + 
		"DESCRIPTION = ?,RT_STATUS_NT = ?," + 
		" RT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), TARGET = ? " + 
		"Where RATING_TEMPLATE_ID = ? ";
		Object args[] = {vObject.getTemplateIdDesc(), 
				 vObject.getRtStatusNt(), vObject.getRtStatus(), vObject.getRecordIndicatorNt(),
				 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
				 vObject.getTarget(), vObject.getTemplateId() };

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdatePend(KpiRatingTemplateVb vObject){
		String query = "Update KPI_RATING_TEMPLATE_PEND Set " + 
		"DESCRIPTION = ?,RT_STATUS_NT = ?," + 
		" RT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), TARGET = ? " + 
		"Where RATING_TEMPLATE_ID = ? ";
		Object args[] = {vObject.getTemplateIdDesc(), 
				 vObject.getRtStatusNt(), vObject.getRtStatus(), vObject.getRecordIndicatorNt(),
				 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
				 vObject.getTarget(), vObject.getTemplateId()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KpiRatingTemplateVb vObject){
		String query = "Delete From KPI_RATING_TEMPLATE Where " + 
		"RATING_TEMPLATE_ID = ?" ;
		Object args[] = {vObject.getTemplateId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(KpiRatingTemplateVb vObject){
		String query = "Delete From KPI_RATING_TEMPLATE_PEND Where " + 
		"RATING_TEMPLATE_ID = ? " ;
		Object args[] = {vObject.getTemplateId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(KpiRatingTemplateVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " RATING_TEMPLATE_ID:" + vObject.getTemplateId();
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
	protected String getAuditString(KpiRatingTemplateVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getTemplateId()!= null)
				strAudit.append(vObject.getTemplateId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getTemplateIdDesc() != null)
				strAudit.append(vObject.getTemplateIdDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getRtStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRtStatus());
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
			if(vObject.getRatingType() != null)
				strAudit.append(vObject.getRatingType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getTarget() != null)
				strAudit.append(vObject.getTarget().trim());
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
	public KpiTemplateDetailsDao getKpiTemplateDetailsDao() {
		return kpiTemplateDetailsDao;
	}
	public void setKpiTemplateDetailsDao(KpiTemplateDetailsDao kpiTemplateDetailsDao) {
		this.kpiTemplateDetailsDao = kpiTemplateDetailsDao;
	}
}
	