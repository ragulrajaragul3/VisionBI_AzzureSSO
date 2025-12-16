package com.vision.dao;

import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationKeyChangesVb;
import com.vision.vb.AllocationKeysVb;

public class AllocationKeyDao extends AbstractDao<AllocationControlsVb>{
	private AllocationKeysDao allocationKeysDao;
	private AllocationKeyChangesDao allocationKeyChangesDao;
	public AllocationKeysDao getAllocationKeysDao() {
		return allocationKeysDao;
	}
	public void setAllocationKeysDao(AllocationKeysDao allocationKeysDao) {
		this.allocationKeysDao = allocationKeysDao;
	}
	public AllocationKeyChangesDao getAllocationKeyChangesDao() {
		return allocationKeyChangesDao;
	}
	public void setAllocationKeyChangesDao(AllocationKeyChangesDao allocationKeyChangesDao) {
		this.allocationKeyChangesDao = allocationKeyChangesDao;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationKeys";
		serviceDesc = "Allocation Keys";
		tableName = "ALLOCATION_KEYS";
		childTableName = "ALLOCATION_KEYS";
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

		for(AllocationKeysVb lObject : vObject.getAllocationKeyList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationKeysDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
				}else{
					exceptionCode = getAllocationKeysDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
				}
			}
		}
		AllocationKeysVb dObj = new AllocationKeysVb();
		dObj.setYear(vObject.getYear());
		dObj.setKeyId(vObject.getKeyId());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationKeysVb> allocationOucs = getAllocationKeysDao().getPgnQueryResults(dObj);
		for(AllocationKeysVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationKeysDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
			}else{
				exceptionCode = getAllocationKeysDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
			}
		}
		for(AllocationKeyChangesVb lObject : vObject.getAllocationKeyChangesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationKeyChangesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
				}else{
					exceptionCode = getAllocationKeyChangesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
				}
			}
		}
		AllocationKeyChangesVb dObjLinesVb = new AllocationKeyChangesVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setKeyId(vObject.getKeyId());
		dObjLinesVb.setDataSource(vObject.getCommDataSource());
		dObjLinesVb.setStartMonth(vObject.getCommStartMonth());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationKeyChangesVb> allocationLineList = getAllocationKeyChangesDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationKeyChangesVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationKeyChangesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
			}else{
				exceptionCode = getAllocationKeyChangesDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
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
		for(AllocationKeysVb lObject : vObject.getAllocationKeyList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationKeysDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
				}else{
					exceptionCode = getAllocationKeysDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
				}
			}
		}
		AllocationKeysVb dObj = new AllocationKeysVb();
		dObj.setYear(vObject.getYear());
		dObj.setKeyId(vObject.getKeyId());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationKeysVb> allocationOucs = getAllocationKeysDao().getPgnQueryResults(dObj);
		for(AllocationKeysVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setAllocationKeysStatusNt(1);
				exceptionCode = getAllocationKeysDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
			}else{
				exceptionCode = getAllocationKeysDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
			}
		}		
		for(AllocationKeyChangesVb lObject : vObject.getAllocationKeyChangesList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationKeyChangesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
				}else{
					exceptionCode = getAllocationKeyChangesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
				}
			}
		}
		AllocationKeyChangesVb dObjLinesVb = new AllocationKeyChangesVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setKeyId(vObject.getKeyId());
		dObjLinesVb.setDataSource(vObject.getCommDataSource());
		dObjLinesVb.setStartMonth(vObject.getCommStartMonth());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationKeyChangesVb> allocationLineList = getAllocationKeyChangesDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationKeyChangesVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationKeyChangesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
			}else{
				exceptionCode = getAllocationKeyChangesDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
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
		for(AllocationKeysVb lObject : vObject.getAllocationKeyList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationKeysDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
			}
		}
		for(AllocationKeyChangesVb lObject : vObject.getAllocationKeyChangesList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationKeyChangesDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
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
		for(AllocationKeysVb lObject : vObject.getAllocationKeyList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationKeysDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationKeyList());
			}
		}
		for(AllocationKeyChangesVb lObject : vObject.getAllocationKeyChangesList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationKeyChangesDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationKeyChangesList());
			}
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	
	private void updateofOucChildDelete(AllocationKeysVb vObject,List<AllocationKeysVb> allocationKeys){
		if(allocationKeys == null || allocationKeys.isEmpty() || vObject == null)
			return;
		for(AllocationKeysVb lObject :allocationKeys){
			if(lObject.getKeySequence() ==vObject.getKeySequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setAllocationKeysStatus(vObject.getAllocationKeysStatus());
			}
		}
	}	
	private void updateofLineChildDelete(AllocationKeyChangesVb vObject,List<AllocationKeyChangesVb> allocationLines){
		if(allocationLines == null || allocationLines.isEmpty() || vObject == null)
			return;
		for(AllocationKeyChangesVb lObject :allocationLines){
			if(lObject.getKeySequence() ==vObject.getKeySequence() && lObject.getDataSource().equalsIgnoreCase(vObject.getDataSource()) && lObject.getStartMonth().equalsIgnoreCase(vObject.getStartMonth())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setKeyChangesStatus(vObject.getKeyChangesStatus());
			}
		}
	}
}