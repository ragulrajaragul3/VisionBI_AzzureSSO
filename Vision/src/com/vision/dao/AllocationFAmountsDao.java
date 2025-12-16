package com.vision.dao;

import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationFAChangeVb;
import com.vision.vb.AllocationFixedAmountsVb;

public class AllocationFAmountsDao extends AbstractDao<AllocationControlsVb>{
	private AllocationFixedAmountsDao allocationFixedAmountsDao;
	private AllocationFaChangesDao allocationFaChangesDao;
	public AllocationFixedAmountsDao getAllocationFixedAmountsDao() {
		return allocationFixedAmountsDao;
	}
	public void setAllocationFixedAmountsDao(
			AllocationFixedAmountsDao allocationFixedAmountsDao) {
		this.allocationFixedAmountsDao = allocationFixedAmountsDao;
	}
	public AllocationFaChangesDao getAllocationFaChangesDao() {
		return allocationFaChangesDao;
	}
	public void setAllocationFaChangesDao(
			AllocationFaChangesDao allocationFaChangesDao) {
		this.allocationFaChangesDao = allocationFaChangesDao;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationFixedAmounts";
		serviceDesc = "Allocation Fixed Amounts";
		tableName = "ALLOCATION_FIXED_AMOUNTS";
		childTableName = "ALLOCATION_FIXED_AMOUNTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		boolean isChildSelected = false;

		for(AllocationFixedAmountsVb lObject : vObject.getAllocationFixedAmountList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationFixedAmountsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
				}else{
					exceptionCode = getAllocationFixedAmountsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
				}
			}
		}
		AllocationFixedAmountsVb dObj = new AllocationFixedAmountsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationFixedAmountsVb> allocationOucs = getAllocationFixedAmountsDao().getPgnQueryResults(dObj);
		for(AllocationFixedAmountsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationFixedAmountsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
			}else{
				exceptionCode = getAllocationFixedAmountsDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
			}
		}
		for(AllocationFAChangeVb lObject : vObject.getAllocationFAChangesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationFaChangesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
				}else{
					exceptionCode = getAllocationFaChangesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
				}
			}
		}
		AllocationFAChangeVb dObjLinesVb = new AllocationFAChangeVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setDataSource(vObject.getCommDataSource());
		dObjLinesVb.setStartMonth(vObject.getCommStartMonth());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationFAChangeVb> allocationLineList = getAllocationFaChangesDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationFAChangeVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationFaChangesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
			}else{
				exceptionCode = getAllocationFaChangesDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		boolean isChildSelected = false;
		// Search if record already exists in pending.  If it already exists, check for status
		for(AllocationFixedAmountsVb lObject : vObject.getAllocationFixedAmountList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationFixedAmountsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
				}else{
					exceptionCode = getAllocationFixedAmountsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
				}
			}
		}
		AllocationFixedAmountsVb dObj = new AllocationFixedAmountsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationFixedAmountsVb> allocationOucs = getAllocationFixedAmountsDao().getPgnQueryResults(dObj);
		for(AllocationFixedAmountsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setFixedAmountStatusNt(1);
				exceptionCode = getAllocationFixedAmountsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
			}else{
				exceptionCode = getAllocationFixedAmountsDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
			}
		}		
		for(AllocationFAChangeVb lObject : vObject.getAllocationFAChangesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationFaChangesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
				}else{
					exceptionCode = getAllocationFaChangesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
				}
			}
		}
		AllocationFAChangeVb dObjLinesVb = new AllocationFAChangeVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setDataSource(vObject.getCommDataSource());
		dObjLinesVb.setStartMonth(vObject.getCommStartMonth());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationFAChangeVb> allocationLineList = getAllocationFaChangesDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationFAChangeVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationFaChangesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
			}else{
				exceptionCode = getAllocationFaChangesDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		for(AllocationFixedAmountsVb lObject : vObject.getAllocationFixedAmountList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationFixedAmountsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
			}
		}
		for(AllocationFAChangeVb lObject : vObject.getAllocationFAChangesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationFaChangesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
			}
		}		
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(AllocationControlsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		for(AllocationFixedAmountsVb lObject : vObject.getAllocationFixedAmountList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationFixedAmountsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationFixedAmountList());
			}
		}
		for(AllocationFAChangeVb lObject : vObject.getAllocationFAChangesList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationFaChangesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Fixed Amounts - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Fixed Amounts - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationFAChangesList());
			}
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private void updateofOucChildDelete(AllocationFixedAmountsVb vObject,List<AllocationFixedAmountsVb> allocationOucs){
		if(allocationOucs == null || allocationOucs.isEmpty() || vObject == null)
			return;
		for(AllocationFixedAmountsVb lObject :allocationOucs){
			if(lObject.getFaSequence() ==vObject.getFaSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFixedAmountStatus(vObject.getFixedAmountStatus());
			}
		}
	}	
	private void updateofLineChildDelete(AllocationFAChangeVb vObject,List<AllocationFAChangeVb> allocationLines){
		if(allocationLines == null || allocationLines.isEmpty() || vObject == null)
			return;
		for(AllocationFAChangeVb lObject :allocationLines){
			if(lObject.getFaSequence() ==vObject.getFaSequence() && lObject.getDataSource().equalsIgnoreCase(vObject.getDataSource()) && lObject.getStartMonth().equalsIgnoreCase(vObject.getStartMonth())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFaChangeStatus(vObject.getFaChangeStatus());
			}
		}
	}
}
