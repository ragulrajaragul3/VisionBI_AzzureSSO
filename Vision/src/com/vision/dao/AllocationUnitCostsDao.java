package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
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
import com.vision.vb.AllocationUnitCostChangesVb;
import com.vision.vb.AllocationUnitCostsVb;

public class AllocationUnitCostsDao extends AbstractDao<AllocationUnitCostsVb> {
	private AllocationUcChangesDao allocationUcChangesDao;
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AllocationUnitCostsVb allocationUnitCostsVb = new AllocationUnitCostsVb();
				allocationUnitCostsVb.setYear(rs.getString("YEAR"));
				allocationUnitCostsVb.setAllocationSequence(rs.getString("ALLOCATION_SEQUENCE"));
				allocationUnitCostsVb.setUcCharge(rs.getString("UC_CHARGE"));
				allocationUnitCostsVb.setUcCurrency(rs.getString("UC_CURRENCY"));
				allocationUnitCostsVb.setUnitCostStatusNt(rs.getInt("UNIT_COST_STATUS_NT"));
				allocationUnitCostsVb.setUnitCostStatus(rs.getInt("UNIT_COST_STATUS"));
				allocationUnitCostsVb.setDbStatus(rs.getInt("UNIT_COST_STATUS"));
				allocationUnitCostsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				allocationUnitCostsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				allocationUnitCostsVb.setMaker(rs.getInt("MAKER"));
				allocationUnitCostsVb.setVerifier(rs.getInt("VERIFIER"));
				allocationUnitCostsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				allocationUnitCostsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				allocationUnitCostsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return allocationUnitCostsVb;
			}
		};
		return mapper;
	}

	public List<AllocationUnitCostsVb> getQueryResults(AllocationUnitCostsVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"TAppr.UC_CHARGE,TAppr.UC_CURRENCY,TAppr.UNIT_COST_STATUS_NT,TAppr.UNIT_COST_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_UNIT_COSTS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From ALLOCATION_UNIT_COSTS_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.ALLOCATION_SEQUENCE = TPend.ALLOCATION_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.UC_CHARGE,TPend.UC_CURRENCY,TPend.UNIT_COST_STATUS_NT,TPend.UNIT_COST_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ALLOCATION_UNIT_COSTS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAllocationSequence()))
			{
				params.addElement(dObj.getAllocationSequence());
				CommonUtils.addToQuery("TAppr.ALLOCATION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ALLOCATION_SEQUENCE = ?", strBufPending);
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

			String orderBy = " Order By YEAR, ALLOCATION_SEQUENCE";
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

	public List<AllocationUnitCostsVb> getQueryResultsForReview(AllocationUnitCostsVb dObj, int intStatus){

		List<AllocationUnitCostsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.ALLOCATION_SEQUENCE, " + 
			"RTRIM(LTRIM(format(TAppr.UC_CHARGE,'N2'))) as UC_CHARGE ,TAppr.UC_CURRENCY,TAppr.UNIT_COST_STATUS_NT,TAppr.UNIT_COST_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_UNIT_COSTS TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.ALLOCATION_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"RTRIM(LTRIM(format(TPend.UC_CHARGE,'N2'))) as UC_CHARGE,TPend.UC_CURRENCY,TPend.UNIT_COST_STATUS_NT,TPend.UNIT_COST_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_UNIT_COSTS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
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
	public List<AllocationUnitCostsVb> selectPendingRecordByPatent(AllocationUnitCostsVb dObj){

		List<AllocationUnitCostsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.ALLOCATION_SEQUENCE, " + 
			"TPend.UC_CHARGE,TPend.UC_CURRENCY,TPend.UNIT_COST_STATUS_NT,TPend.UNIT_COST_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From ALLOCATION_UNIT_COSTS_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.ALLOCATION_SEQUENCE = ?  And TPend.MAKER != ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new Long(dObj.getAllocationSequence());	//[ALLOCATION_SEQUENCE]
		objParams[2] = dObj.getMaker();	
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
	protected List<AllocationUnitCostsVb> selectApprovedRecord(AllocationUnitCostsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<AllocationUnitCostsVb> doSelectPendingRecord(AllocationUnitCostsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationUnitCosts";
		serviceDesc = CommonUtils.getResourceManger().getString("allocationUnitCosts");
		tableName = "ALLOCATION_UNIT_COSTS";
		childTableName = "ALLOCATION_UNIT_COSTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(AllocationUnitCostsVb records){return records.getUnitCostStatus();}

	@Override
	protected void setStatus(AllocationUnitCostsVb vObject,int status){vObject.setUnitCostStatus(status);}

	@Override
	protected int doInsertionAppr(AllocationUnitCostsVb vObject){
		String query = "Insert Into ALLOCATION_UNIT_COSTS( " + 
		"YEAR, ALLOCATION_SEQUENCE, UC_CHARGE, UC_CURRENCY, UNIT_COST_STATUS_NT, UNIT_COST_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getUcCharge(),
			 vObject.getUcCurrency(), vObject.getUnitCostStatusNt(), vObject.getUnitCostStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(AllocationUnitCostsVb vObject){
		String query = "Insert Into ALLOCATION_UNIT_COSTS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, UC_CHARGE, UC_CURRENCY, UNIT_COST_STATUS_NT, UNIT_COST_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getUcCharge(),
			 vObject.getUcCurrency(), vObject.getUnitCostStatusNt(), vObject.getUnitCostStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(AllocationUnitCostsVb vObject){
		String query = "Insert Into ALLOCATION_UNIT_COSTS_PEND( " + 
		"YEAR, ALLOCATION_SEQUENCE, UC_CHARGE, UC_CURRENCY, UNIT_COST_STATUS_NT, UNIT_COST_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence(), vObject.getUcCharge(), 
			 vObject.getUcCurrency(), vObject.getUnitCostStatusNt(), vObject.getUnitCostStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(AllocationUnitCostsVb vObject){
		String query = "Update ALLOCATION_UNIT_COSTS Set " + 
		"UC_CHARGE = ?, UC_CURRENCY = ?, UNIT_COST_STATUS_NT = ?, UNIT_COST_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? ";

		Object args[] = {vObject.getUcCharge(), vObject.getUcCurrency(), vObject.getUnitCostStatusNt(),
		 vObject.getUnitCostStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(AllocationUnitCostsVb vObject){
		String query = "Update ALLOCATION_UNIT_COSTS_PEND Set " + 
		"UC_CHARGE = ?, UC_CURRENCY = ?, UNIT_COST_STATUS_NT = ?, UNIT_COST_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And ALLOCATION_SEQUENCE = ? ";

		Object args[] = {vObject.getUcCharge(), vObject.getUcCurrency(), vObject.getUnitCostStatusNt(), 
		vObject.getUnitCostStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(AllocationUnitCostsVb vObject){
		String query = "Delete From ALLOCATION_UNIT_COSTS Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(AllocationUnitCostsVb vObject){
		String query = "Delete From ALLOCATION_UNIT_COSTS_PEND Where " + 
		"YEAR = ? AND " + 
		"ALLOCATION_SEQUENCE = ? " ;

		Object args[] = {vObject.getYear(), vObject.getAllocationSequence()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AllocationUnitCostsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " ALLOCATION_SEQUENCE:" + vObject.getAllocationSequence();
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
	protected String getAuditString(AllocationUnitCostsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getAllocationSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getUcCharge());
			strAudit.append("!|#");
			if(vObject.getUcCurrency() != null)
				strAudit.append(vObject.getUcCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getUnitCostStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getUnitCostStatus());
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

	public AllocationUcChangesDao getAllocationUcChangesDao() {
		return allocationUcChangesDao;
	}

	public void setAllocationUcChangesDao(
			AllocationUcChangesDao allocationUcChangesDao) {
		this.allocationUcChangesDao = allocationUcChangesDao;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(AllocationUnitCostsVb vObject) throws RuntimeCustomException {
		List<AllocationUnitCostsVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		AllocationUnitCostsVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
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
		for(AllocationUnitCostChangesVb lObject : vObject.getUnitCostChangesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationUcChangesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}else{
					exceptionCode = getAllocationUcChangesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}
			}
		}
		AllocationUnitCostChangesVb dObj = new AllocationUnitCostChangesVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationUnitCostChangesVb> allocationOucs = getAllocationUcChangesDao().getPgnQueryResults(dObj);
		for(AllocationUnitCostChangesVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.isNewRecord()){
				exceptionCode = getAllocationUcChangesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofChildDelete(lObject, vObject.getUnitCostChangesList());
			}else{
				exceptionCode = getAllocationUcChangesDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofChildDelete(lObject, vObject.getUnitCostChangesList());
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
	protected ExceptionCode doUpdateRecordForNonTrans(AllocationUnitCostsVb vObject) throws RuntimeCustomException {
		List<AllocationUnitCostsVb> collTemp = null;
		AllocationUnitCostsVb vObjectlocal = null;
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
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(AllocationUnitCostChangesVb lObject : vObject.getUnitCostChangesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationUcChangesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}else{
					exceptionCode = getAllocationUcChangesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}
			}
		}
		AllocationUnitCostChangesVb dObj = new AllocationUnitCostChangesVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationUnitCostChangesVb> allocationOucs = getAllocationUcChangesDao().getPgnQueryResults(dObj);
		for(AllocationUnitCostChangesVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setUcChangesStatusNt(1);
				exceptionCode = getAllocationUcChangesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofChildDelete(lObject, vObject.getUnitCostChangesList());
			}else{
				exceptionCode = getAllocationUcChangesDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofChildDelete(lObject, vObject.getUnitCostChangesList());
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
	protected ExceptionCode doDeleteApprRecordForNonTrans(AllocationUnitCostsVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		boolean isChildSelected = false;
		for(AllocationUnitCostChangesVb lObject :vObject.getUnitCostChangesList()){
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
	private ExceptionCode doDeleteApprChildRecord(AllocationUnitCostsVb vObject){
		ExceptionCode exceptionCode = null;
		for(AllocationUnitCostChangesVb lObject : vObject.getUnitCostChangesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationUcChangesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofChildDelete(lObject, vObject.getUnitCostChangesList());
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprParentRecord(AllocationUnitCostsVb vObject){
		List<AllocationUnitCostsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		AllocationUnitCostsVb vObjectLocal = null;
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
			if (vObjectLocal.getUnitCostStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObject.setMaker(intCurrentUserId);
			vObject.setVerifier(intCurrentUserId);
			vObject.setUnitCostStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObject);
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
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(AllocationUnitCostsVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(AllocationUnitCostChangesVb lObject :vObject.getUnitCostChangesList()){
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
	private ExceptionCode doDeleteChildRecord(AllocationUnitCostsVb vObject) {
		ExceptionCode exceptionCode = null;
		for(AllocationUnitCostChangesVb lObject : vObject.getUnitCostChangesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationUcChangesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofChildDelete(lObject, vObject.getUnitCostChangesList());
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteParentRecord(AllocationUnitCostsVb vObject) {
		List<AllocationUnitCostsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		AllocationUnitCostsVb vObjectLocal = null;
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
			if (vObjectLocal.getUnitCostStatus() == Constants.PASSIVATE){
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
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		retVal = doInsertionPendWithDc(vObject);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private void updateofChildDelete(AllocationUnitCostChangesVb vObject,List<AllocationUnitCostChangesVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || vObject == null)
			return;
		for(AllocationUnitCostChangesVb lObject :leBookOffsets){
			if(lObject.getDataSource().equalsIgnoreCase(vObject.getDataSource()) && lObject.getStartMonth().equalsIgnoreCase(vObject.getStartMonth())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setUcChangesStatus(vObject.getUcChangesStatus());
			}
		}
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(AllocationUnitCostsVb vObject) throws RuntimeCustomException{
		List<AllocationUnitCostsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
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
		for(AllocationUnitCostChangesVb lObject : vObject.getUnitCostChangesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationUcChangesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}else{
					exceptionCode = getAllocationUcChangesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}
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
	protected ExceptionCode doInsertRecordForNonTrans(AllocationUnitCostsVb vObject) throws RuntimeCustomException{
		List<AllocationUnitCostsVb> collTemp = null;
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
		for(AllocationUnitCostChangesVb lObject : vObject.getUnitCostChangesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationUcChangesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}else{
					exceptionCode = getAllocationUcChangesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Unit Costs - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Unit Costs - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofChildDelete(lObject, vObject.getUnitCostChangesList());
				}
			}
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode doApproveRecord(AllocationUnitCostsVb vObject, boolean staticDelete) throws RuntimeCustomException {
		AllocationUnitCostsVb oldContents = null;
		AllocationUnitCostsVb vObjectlocal = null;
		List<AllocationUnitCostsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// See if such a pending request exists in the pending table
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = ((ArrayList<AllocationUnitCostsVb>)collTemp).get(0);
			vObjectlocal.setUcCharge(vObjectlocal.getUcCharge().replaceAll(",", ""));
			if (vObjectlocal.getMaker() == getIntCurrentUserId()){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT){
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = ((ArrayList<AllocationUnitCostsVb>)collTemp).get(0);
			}

			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){  // Add authorization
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
				strApproveOperation = "Add";
			}else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE){ // Modify authorization
			
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}	

				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					//retVal = doUpdateAppr(vObjectlocal, MISConstants.ACTIVATE);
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
			}
			else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete 
					setStatus(vObjectlocal, Constants.PASSIVATE);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					setStatus(vObject, Constants.PASSIVATE);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);

				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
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

			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}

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
}
