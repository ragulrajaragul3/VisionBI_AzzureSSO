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
import com.vision.vb.LvOffsetsVb;
import com.vision.vb.LegalVehiclesVb;

public class LegalVehiclesDao extends AbstractDao<LegalVehiclesVb> {

	LvOffsetsDao lvOffsetsDao;
	@Override
	protected void setServiceDefaults(){
		serviceName = "LegalVehicles";
		serviceDesc = CommonUtils.getResourceManger().getString("legalVehicles");
		tableName = "LEGAL_VEHICLES";
		childTableName = "LEGAL_VEHICLES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LegalVehiclesVb lebookVb = new LegalVehiclesVb();
				lebookVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				lebookVb.setLvDescription(rs.getString("LV_DESCRIPTION"));
				lebookVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return lebookVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LegalVehiclesVb legalVehiclesVb = new LegalVehiclesVb();
				legalVehiclesVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				legalVehiclesVb.setLvDescription(rs.getString("LV_DESCRIPTION"));
				legalVehiclesVb.setParentLv(rs.getString("PARENT_LV"));
				legalVehiclesVb.setParentLvDesc(rs.getString("PARENT_LV_DESCRIPTION"));
				legalVehiclesVb.setExtReportingCode(rs.getString("EXT_REPORTING_CODE"));
				legalVehiclesVb.setFunctionalCurrency(rs.getString("FUNCTIONAL_CURRENCY"));
				legalVehiclesVb.setDefaultCountry(rs.getString("DEFAULT_COUNTRY"));
				legalVehiclesVb.setDefaultLeBook(rs.getString("DEFAULT_LE_BOOK"));
				legalVehiclesVb.setAccountingTypeNt(rs.getInt("ACCOUNTING_TYPE_NT"));
				legalVehiclesVb.setAccountingType(rs.getInt("ACCOUNTING_TYPE"));
				legalVehiclesVb.setCountryOfInc(rs.getString("COUNTRY_OF_INC"));
				legalVehiclesVb.setAboveLineFlag(rs.getInt("ABOVE_LINE_FLAG"));
				legalVehiclesVb.setBelowLineFlag(rs.getInt("BELOW_LINE_FLAG"));
				legalVehiclesVb.setConsolidated(rs.getString("CONSOLIDATED"));
				legalVehiclesVb.setLowerTierFlag(rs.getInt("LOWER_TIER_FLAG"));
				legalVehiclesVb.setLvAttribute1At(rs.getInt("LV_ATTRIBUTE_1_AT"));
				legalVehiclesVb.setLvAttribute1(rs.getString("LV_ATTRIBUTE_1"));
				legalVehiclesVb.setLvAttribute2At(rs.getInt("LV_ATTRIBUTE_2_AT"));
				legalVehiclesVb.setLvAttribute2(rs.getString("LV_ATTRIBUTE_2"));
				legalVehiclesVb.setLvAttribute3At(rs.getInt("LV_ATTRIBUTE_3_AT"));
				legalVehiclesVb.setLvAttribute3(rs.getString("LV_ATTRIBUTE_3"));
				legalVehiclesVb.setLvTypeNt(rs.getInt("LV_TYPE_NT"));
				legalVehiclesVb.setLvType(rs.getInt("LV_TYPE"));
				legalVehiclesVb.setLvStatusNt(rs.getInt("LV_STATUS_NT"));
				legalVehiclesVb.setLvStatus(rs.getInt("LV_STATUS"));
				legalVehiclesVb.setDbStatus(rs.getInt("LV_STATUS"));
				legalVehiclesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				legalVehiclesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				legalVehiclesVb.setMaker(rs.getInt("MAKER"));
				legalVehiclesVb.setVerifier(rs.getInt("VERIFIER"));
				legalVehiclesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				legalVehiclesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				legalVehiclesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return legalVehiclesVb;
			}
		};
		return mapper;
	}
	@Override
	public List<LegalVehiclesVb> getQueryPopupResults(LegalVehiclesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(" Select TAppr.LEGAL_VEHICLE," +
				"TAppr.LV_DESCRIPTION, TAppr.RECORD_INDICATOR From LEGAL_VEHICLES TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From LEGAL_VEHICLES_PEND TPend Where TPend.LEGAL_VEHICLE = TAppr.LEGAL_VEHICLE) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.LEGAL_VEHICLE," +
				"TPend.LV_DESCRIPTION, TPend.RECORD_INDICATOR From LEGAL_VEHICLES_PEND TPend ");
		try
		{
			if (dObj.getLvStatus() != -1)
			{
				params.addElement(new Integer(dObj.getLvStatus()));
				CommonUtils.addToQuery("TAppr.LV_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LV_STATUS = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLvDescription()))
			{
				params.addElement("%" + dObj.getLvDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LV_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LV_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getParentLv()))
			{
				params.addElement("%" + dObj.getParentLv().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PARENT_LV) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PARENT_LV) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getExtReportingCode()))
			{
				params.addElement("%" + dObj.getExtReportingCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.EXT_REPORTING_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.EXT_REPORTING_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFunctionalCurrency()))
			{
				params.addElement("%" + dObj.getFunctionalCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FUNCTIONAL_CURRENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FUNCTIONAL_CURRENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDefaultCountry()))
			{
				params.addElement("%" + dObj.getDefaultCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DEFAULT_COUNTRY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEFAULT_COUNTRY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDefaultLeBook()))
			{
				params.addElement("%" + dObj.getDefaultLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DEFAULT_LE_BOOK) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEFAULT_LE_BOOK) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountingType()) && dObj.getAccountingType() != -1)
			{
				params.addElement(dObj.getAccountingType());
				CommonUtils.addToQuery("TAppr.ACCOUNTING_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNTING_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountryOfInc()))
			{
				params.addElement("%" + dObj.getCountryOfInc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY_OF_INC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY_OF_INC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAboveLineFlag()) && dObj.getAboveLineFlag() != -1)
			{
				params.addElement(dObj.getAboveLineFlag());
				CommonUtils.addToQuery("TAppr.ABOVE_LINE_FLAG = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ABOVE_LINE_FLAG = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBelowLineFlag()) && dObj.getBelowLineFlag() != -1)
			{
				params.addElement(dObj.getBelowLineFlag());
				CommonUtils.addToQuery("TAppr.BELOW_LINE_FLAG = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BELOW_LINE_FLAG = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConsolidated()) && !"-1".equalsIgnoreCase(dObj.getConsolidated()))
			{
				params.addElement("%" + dObj.getConsolidated().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CONSOLIDATED) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CONSOLIDATED) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLowerTierFlag()) && dObj.getLowerTierFlag() != -1)
			{
				params.addElement(dObj.getLowerTierFlag());
				CommonUtils.addToQuery("TAppr.LOWER_TIER_FLAG = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LOWER_TIER_FLAG = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLvAttribute1()) && !"-1".equalsIgnoreCase(dObj.getLvAttribute1()))
			{
				params.addElement("%" + dObj.getLvAttribute1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LV_ATTRIBUTE_1) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LV_ATTRIBUTE_1) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLvAttribute2())  && !"-1".equalsIgnoreCase(dObj.getLvAttribute2()))
			{
				params.addElement("%" + dObj.getLvAttribute2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LV_ATTRIBUTE_2) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LV_ATTRIBUTE_2) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLvAttribute3())  && !"-1".equalsIgnoreCase(dObj.getLvAttribute3()))
			{
				params.addElement("%" + dObj.getLvAttribute3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LV_ATTRIBUTE_3) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LV_ATTRIBUTE_3) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLvType()) && dObj.getLvType() != -1)
			{
				params.addElement(dObj.getLvType());
				CommonUtils.addToQuery("TAppr.LV_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LV_TYPE = ?", strBufPending);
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
			String orderBy = " Order By LEGAL_VEHICLE ";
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
	public List<LegalVehiclesVb> getQueryResults(LegalVehiclesVb dObj, int intStatus){

		List<LegalVehiclesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.LEGAL_VEHICLE,TAppr.LV_DESCRIPTION, " + 
			"TAppr.PARENT_LV,(SELECT LV_DESCRIPTION FROM LEGAL_VEHICLES LV WHERE LV.LEGAL_VEHICLE = TAppr.PARENT_LV) AS PARENT_LV_DESCRIPTION, TAppr.EXT_REPORTING_CODE,TAppr.FUNCTIONAL_CURRENCY,TAppr.DEFAULT_COUNTRY, " + 
			"TAppr.DEFAULT_LE_BOOK,TAppr.ACCOUNTING_TYPE_NT,TAppr.ACCOUNTING_TYPE,TAppr.COUNTRY_OF_INC, " + 
			"TAppr.ABOVE_LINE_FLAG,TAppr.BELOW_LINE_FLAG, TAppr.CONSOLIDATED, " + 
			"TAppr.LOWER_TIER_FLAG,TAppr.LV_ATTRIBUTE_1_AT,TAppr.LV_ATTRIBUTE_1,TAppr.LV_ATTRIBUTE_2_AT, " + 
			"TAppr.LV_ATTRIBUTE_2,TAppr.LV_ATTRIBUTE_3_AT,TAppr.LV_ATTRIBUTE_3,TAppr.LV_TYPE_NT, " + 
			"TAppr.LV_TYPE,TAppr.LV_STATUS_NT,TAppr.LV_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From LEGAL_VEHICLES TAppr Where TAppr.LEGAL_VEHICLE = ?");
		StringBuffer strBufPending = new StringBuffer("Select TPend.LEGAL_VEHICLE,TPend.LV_DESCRIPTION, " + 
			"TPend.PARENT_LV,(SELECT LV_DESCRIPTION FROM LEGAL_VEHICLES LV WHERE LV.LEGAL_VEHICLE = TPend.PARENT_LV) AS PARENT_LV_DESCRIPTION, TPend.EXT_REPORTING_CODE,TPend.FUNCTIONAL_CURRENCY,TPend.DEFAULT_COUNTRY, " + 
			"TPend.DEFAULT_LE_BOOK,TPend.ACCOUNTING_TYPE_NT,TPend.ACCOUNTING_TYPE,TPend.COUNTRY_OF_INC, " + 
			"TPend.ABOVE_LINE_FLAG,TPend.BELOW_LINE_FLAG, TPend.CONSOLIDATED, " + 
			"TPend.LOWER_TIER_FLAG,TPend.LV_ATTRIBUTE_1_AT,TPend.LV_ATTRIBUTE_1,TPend.LV_ATTRIBUTE_2_AT, " + 
			"TPend.LV_ATTRIBUTE_2,TPend.LV_ATTRIBUTE_3_AT,TPend.LV_ATTRIBUTE_3,TPend.LV_TYPE_NT, " + 
			"TPend.LV_TYPE,TPend.LV_STATUS_NT,TPend.LV_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From LEGAL_VEHICLES_PEND TPend Where TPend.LEGAL_VEHICLE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getLegalVehicle());//[LEGAL_VEHICLE]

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
	protected ExceptionCode doInsertRecordForNonTrans(LegalVehiclesVb vObject) throws RuntimeCustomException{
		List<LegalVehiclesVb> collTemp = null;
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
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(LvOffsetsVb lObject : vObject.getLvOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLvOffsetsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Add - Failed - ", " ");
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
	protected ExceptionCode doInsertApprRecordForNonTrans(LegalVehiclesVb vObject) throws RuntimeCustomException{
		List<LegalVehiclesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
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

		for(LvOffsetsVb lObject : vObject.getLvOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLvOffsetsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Add - Failed - ", " ");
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(LegalVehiclesVb vObject) throws RuntimeCustomException {
		List<LegalVehiclesVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		LegalVehiclesVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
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
		vObject.setDateCreation(vObjectLocal.getDateCreation());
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
		for(LvOffsetsVb lObject : vObject.getLvOffsets()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getLvOffsetsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getLvOffsetsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Add - Failed -", "-");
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
	protected ExceptionCode doUpdateRecordForNonTrans(LegalVehiclesVb vObject) throws RuntimeCustomException {
		List<LegalVehiclesVb> collTemp = null;
		LegalVehiclesVb vObjectlocal = null;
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
			vObject.setDateCreation(vObjectlocal.getDateCreation());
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
				return getResultObject(Constants.SUCCESSFUL_OPERATION);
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
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(LvOffsetsVb lObject : vObject.getLvOffsets()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getLvOffsetsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getLvOffsetsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Add - Failed -", "-");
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
	protected ExceptionCode doDeleteApprRecordForNonTrans(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(LvOffsetsVb lObject :vObject.getLvOffsets()){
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
	protected ExceptionCode doDeleteRecordForNonTrans(LegalVehiclesVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(LvOffsetsVb lObject :vObject.getLvOffsets()){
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
	private ExceptionCode doDeleteParentRecord(LegalVehiclesVb vObject) {
		List<LegalVehiclesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		LegalVehiclesVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		vObject.setLvStatus(vObject.getDbStatus());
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
			if (vObjectLocal.getLvStatus() == Constants.PASSIVATE){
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
		vObjectLocal.setVerifier(0);
		vObjectLocal.setMaker(intCurrentUserId);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		LvOffsetsVb dObj = new LvOffsetsVb();
		dObj.setLegalVehicle(vObject.getLegalVehicle());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<LvOffsetsVb> lvOff = getLvOffsetsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(LvOffsetsVb lObject : lvOff){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getLvOffsetsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofChildDelete(lObject, vObject.getLvOffsets());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(LvOffsetsVb pObject,List<LvOffsetsVb> lvOffsets){
		if(lvOffsets == null || lvOffsets.isEmpty() || pObject == null)
			return;
		for(LvOffsetsVb lObject :lvOffsets){
			if(lObject.getOffsetType() ==pObject.getOffsetType()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setLvOffsetStatus(pObject.getLvOffsetStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(LegalVehiclesVb vObject) {
		ExceptionCode exceptionCode = null;
		for(LvOffsetsVb lObject : vObject.getLvOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLvOffsetsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Delete - Failed -", "-");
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
	private ExceptionCode doDeleteApprParentRecord(LegalVehiclesVb vObject){
		List<LegalVehiclesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		LegalVehiclesVb vObjectLocal = null;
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
			if (vObjectLocal.getLvStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setLvStatus(Constants.PASSIVATE);
			vObject.setLvStatus(Constants.PASSIVATE);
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
		LvOffsetsVb dObj = new LvOffsetsVb();
		dObj.setLegalVehicle(vObject.getLegalVehicle());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<LvOffsetsVb> lvOff = getLvOffsetsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(LvOffsetsVb lObject : lvOff){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getLvOffsetsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(lObject, vObject.getLvOffsets());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setLvStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(LvOffsetsVb vObject,List<LvOffsetsVb> lvOffsets){
		if(lvOffsets == null || lvOffsets.isEmpty() || vObject == null)
			return;
		for(LvOffsetsVb lObject :lvOffsets){
			if(lObject.getOffsetType() ==vObject.getOffsetType()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setLvOffsetStatus(vObject.getLvOffsetStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(LegalVehiclesVb vObject){
		ExceptionCode exceptionCode = null;
		for(LvOffsetsVb lObject : vObject.getLvOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLvOffsetsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Delete - Failed -", "-");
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
	@Override
	public ExceptionCode doApproveRecord(LegalVehiclesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		LegalVehiclesVb oldContents = null;
		LegalVehiclesVb vObjectlocal = null;
		List<LegalVehiclesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(LvOffsetsVb lObject :vObject.getLvOffsets()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(LvOffsetsVb lObject : vObject.getLvOffsets()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getLvOffsetsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Approve - Failed -", "-");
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
			List<LvOffsetsVb> lvOff =  vObject.getLvOffsets();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				LvOffsetsVb dObj = new LvOffsetsVb();
				dObj.setLegalVehicle(vObject.getLegalVehicle());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				lvOff = getLvOffsetsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			}
			for(LvOffsetsVb lObject : lvOff){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLvOffsetsDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Approve - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Approve - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofChildDelete(lObject, vObject.getLvOffsets());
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
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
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
					vObjectlocal.setLvStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setLvStatus(Constants.PASSIVATE); //monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					vObject.setRecordIndicator(-1);//monday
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
	@Override
	public ExceptionCode doRejectRecord(LegalVehiclesVb vObject)throws RuntimeCustomException {
		LegalVehiclesVb vObjectlocal = null;
		List<LegalVehiclesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			for(LvOffsetsVb lObject :vObject.getLvOffsets()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(LvOffsetsVb lObject : vObject.getLvOffsets()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getLvOffsetsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Reject - Failed -", "-");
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
			LvOffsetsVb dObj = new LvOffsetsVb();
			dObj.setLegalVehicle(vObject.getLegalVehicle());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<LvOffsetsVb> lvOff = (List<LvOffsetsVb>) getLvOffsetsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
		
			for(LvOffsetsVb lObject : lvOff){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLvOffsetsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Legal Vehicles - Reject - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Legal Vehicles - Reject - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getLvOffsets());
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
	@Override
	protected List<LegalVehiclesVb> selectApprovedRecord(LegalVehiclesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LegalVehiclesVb> doSelectPendingRecord(LegalVehiclesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<LegalVehiclesVb> getQueryResultsForReview(LegalVehiclesVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	protected int getStatus(LegalVehiclesVb records){return records.getLvStatus();}

	@Override
	protected void setStatus(LegalVehiclesVb vObject,int status){vObject.setLvStatus(status);}
	@Override
	protected int doInsertionAppr(LegalVehiclesVb vObject){
		String query = "Insert Into LEGAL_VEHICLES( " + 
		"LEGAL_VEHICLE, LV_DESCRIPTION, PARENT_LV, EXT_REPORTING_CODE, FUNCTIONAL_CURRENCY, " + 
			" DEFAULT_COUNTRY, DEFAULT_LE_BOOK, ACCOUNTING_TYPE_NT, ACCOUNTING_TYPE, COUNTRY_OF_INC, " + 
			" ABOVE_LINE_FLAG, BELOW_LINE_FLAG, CONSOLIDATED, LOWER_TIER_FLAG, LV_ATTRIBUTE_1_AT, " + 
			" LV_ATTRIBUTE_1, LV_ATTRIBUTE_2_AT, LV_ATTRIBUTE_2, LV_ATTRIBUTE_3_AT, LV_ATTRIBUTE_3, " + 
			" LV_TYPE_NT, LV_TYPE, LV_STATUS_NT, LV_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getLvDescription(), vObject.getParentLv(),
			 vObject.getExtReportingCode(), vObject.getFunctionalCurrency(), vObject.getDefaultCountry(),
			 vObject.getDefaultLeBook(), vObject.getAccountingTypeNt(), vObject.getAccountingType(),
			 vObject.getCountryOfInc(), vObject.getAboveLineFlag(), vObject.getBelowLineFlag(),
			 vObject.getConsolidated(), vObject.getLowerTierFlag(), vObject.getLvAttribute1At(),
			 vObject.getLvAttribute1(), vObject.getLvAttribute2At(), vObject.getLvAttribute2(),
			 vObject.getLvAttribute3At(), vObject.getLvAttribute3(), vObject.getLvTypeNt(), vObject.getLvType(),
			 vObject.getLvStatusNt(), vObject.getLvStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LegalVehiclesVb vObject){
		String query = "Insert Into LEGAL_VEHICLES_PEND( " + 
		"LEGAL_VEHICLE, LV_DESCRIPTION, PARENT_LV, EXT_REPORTING_CODE, FUNCTIONAL_CURRENCY, " + 
			" DEFAULT_COUNTRY, DEFAULT_LE_BOOK, ACCOUNTING_TYPE_NT, ACCOUNTING_TYPE, COUNTRY_OF_INC, " + 
			" ABOVE_LINE_FLAG, BELOW_LINE_FLAG, CONSOLIDATED, LOWER_TIER_FLAG, LV_ATTRIBUTE_1_AT, " + 
			" LV_ATTRIBUTE_1, LV_ATTRIBUTE_2_AT, LV_ATTRIBUTE_2, LV_ATTRIBUTE_3_AT, LV_ATTRIBUTE_3, " + 
			" LV_TYPE_NT, LV_TYPE, LV_STATUS_NT, LV_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getLvDescription(), vObject.getParentLv(),
			 vObject.getExtReportingCode(), vObject.getFunctionalCurrency(), vObject.getDefaultCountry(),
			 vObject.getDefaultLeBook(), vObject.getAccountingTypeNt(), vObject.getAccountingType(),
			 vObject.getCountryOfInc(), vObject.getAboveLineFlag(), vObject.getBelowLineFlag(),
			 vObject.getConsolidated(), vObject.getLowerTierFlag(), vObject.getLvAttribute1At(),
			 vObject.getLvAttribute1(), vObject.getLvAttribute2At(), vObject.getLvAttribute2(),
			 vObject.getLvAttribute3At(), vObject.getLvAttribute3(), vObject.getLvTypeNt(), vObject.getLvType(),
			 vObject.getLvStatusNt(), vObject.getLvStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(LegalVehiclesVb vObject){
		String query = "Insert Into LEGAL_VEHICLES_PEND( " + 
			"LEGAL_VEHICLE, LV_DESCRIPTION, PARENT_LV, EXT_REPORTING_CODE, FUNCTIONAL_CURRENCY, " + 
			" DEFAULT_COUNTRY, DEFAULT_LE_BOOK, ACCOUNTING_TYPE_NT, ACCOUNTING_TYPE, COUNTRY_OF_INC, " + 
			" ABOVE_LINE_FLAG, BELOW_LINE_FLAG, CONSOLIDATED, LOWER_TIER_FLAG, LV_ATTRIBUTE_1_AT, " + 
			" LV_ATTRIBUTE_1, LV_ATTRIBUTE_2_AT, LV_ATTRIBUTE_2, LV_ATTRIBUTE_3_AT, LV_ATTRIBUTE_3, " + 
			" LV_TYPE_NT, LV_TYPE, LV_STATUS_NT, LV_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getLegalVehicle(), vObject.getLvDescription(), vObject.getParentLv(), 
			 vObject.getExtReportingCode(), vObject.getFunctionalCurrency(), vObject.getDefaultCountry(), 
			 vObject.getDefaultLeBook(), vObject.getAccountingTypeNt(), vObject.getAccountingType(), 
			 vObject.getCountryOfInc(), vObject.getAboveLineFlag(), vObject.getBelowLineFlag(), 
			 vObject.getConsolidated(), vObject.getLowerTierFlag(), vObject.getLvAttribute1At(), 
			 vObject.getLvAttribute1(), vObject.getLvAttribute2At(), vObject.getLvAttribute2(), 
			 vObject.getLvAttribute3At(), vObject.getLvAttribute3(), vObject.getLvTypeNt(), vObject.getLvType(), 
			 vObject.getLvStatusNt(), vObject.getLvStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(LegalVehiclesVb vObject){
		String query = "Update LEGAL_VEHICLES Set " + 
		"LV_DESCRIPTION = ?, PARENT_LV = ?, EXT_REPORTING_CODE = ?, FUNCTIONAL_CURRENCY = ?, " + 
		" DEFAULT_COUNTRY = ?, DEFAULT_LE_BOOK = ?, ACCOUNTING_TYPE_NT = ?, ACCOUNTING_TYPE = ?, " + 
		" COUNTRY_OF_INC = ?, ABOVE_LINE_FLAG = ?, BELOW_LINE_FLAG = ?, CONSOLIDATED = ?, " + 
		" LOWER_TIER_FLAG = ?, LV_ATTRIBUTE_1_AT = ?, LV_ATTRIBUTE_1 = ?, LV_ATTRIBUTE_2_AT = ?, " + 
		" LV_ATTRIBUTE_2 = ?, LV_ATTRIBUTE_3_AT = ?, LV_ATTRIBUTE_3 = ?, LV_TYPE_NT = ?, LV_TYPE = ?, " + 
		" LV_STATUS_NT = ?, LV_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where LEGAL_VEHICLE = ? ";

		Object args[] = {vObject.getLvDescription(), vObject.getParentLv(), vObject.getExtReportingCode(),
		 vObject.getFunctionalCurrency(), vObject.getDefaultCountry(), vObject.getDefaultLeBook(),
		 vObject.getAccountingTypeNt(), vObject.getAccountingType(), vObject.getCountryOfInc(),
		 vObject.getAboveLineFlag(), vObject.getBelowLineFlag(), vObject.getConsolidated(),
		 vObject.getLowerTierFlag(), vObject.getLvAttribute1At(), vObject.getLvAttribute1(),
		 vObject.getLvAttribute2At(), vObject.getLvAttribute2(), vObject.getLvAttribute3At(),
		 vObject.getLvAttribute3(), vObject.getLvTypeNt(), vObject.getLvType(), vObject.getLvStatusNt(),
		 vObject.getLvStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getLegalVehicle()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LegalVehiclesVb vObject){
		String query = "Update LEGAL_VEHICLES_PEND Set " + 
		"LV_DESCRIPTION = ?, PARENT_LV = ?, EXT_REPORTING_CODE = ?, FUNCTIONAL_CURRENCY = ?, "+
		"DEFAULT_COUNTRY = ?, DEFAULT_LE_BOOK = ?, ACCOUNTING_TYPE_NT = ?, ACCOUNTING_TYPE = ?, "+
		"COUNTRY_OF_INC = ?, ABOVE_LINE_FLAG = ?, BELOW_LINE_FLAG = ?, CONSOLIDATED = ?, "+
		"LOWER_TIER_FLAG = ?, LV_ATTRIBUTE_1_AT = ?, LV_ATTRIBUTE_1 = ?, LV_ATTRIBUTE_2_AT = ?, "+
		"LV_ATTRIBUTE_2 = ?, LV_ATTRIBUTE_3_AT = ?, LV_ATTRIBUTE_3 = ?, LV_TYPE_NT = ?, LV_TYPE = ?, "+
		"LV_STATUS_NT = ?, LV_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, "+
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where LEGAL_VEHICLE = ? ";

		Object args[] = {vObject.getLvDescription(), vObject.getParentLv(), vObject.getExtReportingCode(), 
		vObject.getFunctionalCurrency(), vObject.getDefaultCountry(), vObject.getDefaultLeBook(), 
		vObject.getAccountingTypeNt(), vObject.getAccountingType(), vObject.getCountryOfInc(), 
		vObject.getAboveLineFlag(), vObject.getBelowLineFlag(), vObject.getConsolidated(), 
		vObject.getLowerTierFlag(), vObject.getLvAttribute1At(), vObject.getLvAttribute1(), 
		vObject.getLvAttribute2At(), vObject.getLvAttribute2(), vObject.getLvAttribute3At(), 
		vObject.getLvAttribute3(), vObject.getLvTypeNt(), vObject.getLvType(), vObject.getLvStatusNt(), 
		vObject.getLvStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getLegalVehicle()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(LegalVehiclesVb vObject){
		String query = "Delete From LEGAL_VEHICLES Where LEGAL_VEHICLE = ? " ;
		Object args[] = {vObject.getLegalVehicle()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LegalVehiclesVb vObject){
		String query = "Delete From LEGAL_VEHICLES_PEND Where LEGAL_VEHICLE = ? " ;
		Object args[] = {vObject.getLegalVehicle()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LegalVehiclesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " LEGAL_VEHICLE:" + vObject.getLegalVehicle();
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
	protected String getAuditString(LegalVehiclesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getLegalVehicle() != null)
				strAudit.append(vObject.getLegalVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLvDescription() != null)
				strAudit.append(vObject.getLvDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getParentLv() != null)
				strAudit.append(vObject.getParentLv().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getExtReportingCode() != null)
				strAudit.append(vObject.getExtReportingCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFunctionalCurrency() != null)
				strAudit.append(vObject.getFunctionalCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDefaultCountry() != null)
				strAudit.append(vObject.getDefaultCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDefaultLeBook() != null)
				strAudit.append(vObject.getDefaultLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAccountingTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAccountingType());
			strAudit.append("!|#");
			if(vObject.getCountryOfInc() != null)
				strAudit.append(vObject.getCountryOfInc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAboveLineFlag());
			strAudit.append("!|#");
			strAudit.append(vObject.getBelowLineFlag());
			strAudit.append("!|#");
			if(vObject.getConsolidated() != null)
				strAudit.append(vObject.getConsolidated().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLowerTierFlag());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvAttribute1At());
			strAudit.append("!|#");
			if(vObject.getLvAttribute1() != null)
				strAudit.append(vObject.getLvAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLvAttribute2At());
			strAudit.append("!|#");
			if(vObject.getLvAttribute2() != null)
				strAudit.append(vObject.getLvAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLvAttribute3At());
			strAudit.append("!|#");
			if(vObject.getLvAttribute3() != null)
				strAudit.append(vObject.getLvAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLvTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvType());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvStatus());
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
	public LvOffsetsDao getLvOffsetsDao() {
		return lvOffsetsDao;
	}
	public void setLvOffsetsDao(LvOffsetsDao lvOffsetsDao) {
		this.lvOffsetsDao = lvOffsetsDao;
	}
}