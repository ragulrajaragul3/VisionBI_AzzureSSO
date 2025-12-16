package com.vision.dao;

import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.vb.AllocationControlsVb;
import com.vision.vb.AllocationVarKeySbusVb;
import com.vision.vb.AllocationVariableKeysVb;
import com.vision.vb.AllocationVarKeyOucsVb;
import com.vision.vb.AllocationVarKeyProductVb;

public class AllocationVarKeysDao extends AbstractDao<AllocationControlsVb>{
	private AllocationVariableKeysDao allocationVariableKeysDao;
	private AllocationVarKeyOucsDao allocationVarKeyOucsDao;
	private AllocationVarKeyProdDao allocationVarKeyProdDao;
	private AllocationVarKeySbusDao allocationVarKeySbusDao; 
	public AllocationVariableKeysDao getAllocationVariableKeysDao() {
		return allocationVariableKeysDao;
	}
	public void setAllocationVariableKeysDao(
			AllocationVariableKeysDao allocationVariableKeysDao) {
		this.allocationVariableKeysDao = allocationVariableKeysDao;
	}
	public AllocationVarKeyOucsDao getAllocationVarKeyOucsDao() {
		return allocationVarKeyOucsDao;
	}
	public void setAllocationVarKeyOucsDao(
			AllocationVarKeyOucsDao allocationVarKeyOucsDao) {
		this.allocationVarKeyOucsDao = allocationVarKeyOucsDao;
	}
	public AllocationVarKeyProdDao getAllocationVarKeyProdDao() {
		return allocationVarKeyProdDao;
	}
	public void setAllocationVarKeyProdDao(
			AllocationVarKeyProdDao allocationVarKeyProdDao) {
		this.allocationVarKeyProdDao = allocationVarKeyProdDao;
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "AllocationVarKeyProd";
		serviceDesc = "Allocation Variable Keys";
		tableName = "ALLOCATION_VAR_KEY_PROD";
		childTableName = "ALLOCATION_VAR_KEY_PROD";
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
		for(AllocationVariableKeysVb lObject : vObject.getAllocationVarKeyLineList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationVariableKeysDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
				}else{
					exceptionCode = getAllocationVariableKeysDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
				}
			}
		}
		AllocationVariableKeysVb dObjLinesVb = new AllocationVariableKeysVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVariableKeysVb> allocationLineList = getAllocationVariableKeysDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationVariableKeysVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationVariableKeysDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
			}else{
				exceptionCode = getAllocationVariableKeysDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
			}
		}
		for(AllocationVarKeyOucsVb lObject : vObject.getAllocationVarKeyOucList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationVarKeyOucsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
				}else{
					exceptionCode = getAllocationVarKeyOucsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
				}
			}
		}
		AllocationVarKeyOucsVb dObj = new AllocationVarKeyOucsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVarKeyOucsVb> allocationOucs = getAllocationVarKeyOucsDao().getPgnQueryResults(dObj);
		for(AllocationVarKeyOucsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationVarKeyOucsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
			}else{
				exceptionCode = getAllocationVarKeyOucsDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
			}
		}
		
		for(AllocationVarKeySbusVb lObject : vObject.getAllocationVarKeySbuList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationVarKeySbusDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
				}else{
					exceptionCode = getAllocationVarKeySbusDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
				}
			}
		}
		AllocationVarKeySbusVb dObjSbu = new AllocationVarKeySbusVb();
		dObjSbu.setYear(vObject.getYear());
		dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
		dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
		dObjSbu.setActionId("SC"+getIntCurrentUserId());
		dObjSbu.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVarKeySbusVb> allocationSbus = getAllocationVarKeySbusDao().getPgnQueryResults(dObjSbu);
		for(AllocationVarKeySbusVb lObject : allocationSbus){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationVarKeySbusDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
			}else{
				exceptionCode = getAllocationVarKeySbusDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
			}
		}
		
		for(AllocationVarKeyProductVb lObject : vObject.getAllocationVarKeyProdList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getAllocationVarKeyProdDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
				}else{
					exceptionCode = getAllocationVarKeyProdDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
				}
			}
		}
		AllocationVarKeyProductVb dObjProdcutsVb = new AllocationVarKeyProductVb();
		dObjProdcutsVb.setYear(vObject.getYear());
		dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjProdcutsVb.setActionId("SC"+getIntCurrentUserId());
		dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVarKeyProductVb> allocationProdList = getAllocationVarKeyProdDao().getPgnQueryResults(dObjProdcutsVb);
		for(AllocationVarKeyProductVb lObject : allocationProdList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				exceptionCode = getAllocationVarKeyProdDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
			}else{
				exceptionCode = getAllocationVarKeyProdDao().doUpdateApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Modify - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Modify - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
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
		for(AllocationVariableKeysVb lObject : vObject.getAllocationVarKeyLineList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVariableKeysDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
				}else{
					exceptionCode = getAllocationVariableKeysDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
				}
			}
		}
		AllocationVariableKeysVb dObjLinesVb = new AllocationVariableKeysVb();
		dObjLinesVb.setYear(vObject.getYear());
		dObjLinesVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjLinesVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjLinesVb.setActionId("SC"+getIntCurrentUserId());
		dObjLinesVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVariableKeysVb> allocationLineList = getAllocationVariableKeysDao().getPgnQueryResults(dObjLinesVb);
		for(AllocationVariableKeysVb lObject : allocationLineList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVariableKeysDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
			}else{
				exceptionCode = getAllocationVariableKeysDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
			}
		}		
		for(AllocationVarKeyOucsVb lObject : vObject.getAllocationVarKeyOucList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVarKeyOucsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
				}else{
					exceptionCode = getAllocationVarKeyOucsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
				}
			}
		}
		AllocationVarKeyOucsVb dObj = new AllocationVarKeyOucsVb();
		dObj.setYear(vObject.getYear());
		dObj.setAllocationSequence(vObject.getAllocationSequence());
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setActionId("SC"+getIntCurrentUserId());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVarKeyOucsVb> allocationOucs = getAllocationVarKeyOucsDao().getPgnQueryResults(dObj);
		for(AllocationVarKeyOucsVb lObject : allocationOucs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setVkOucStatusNt(1);
				exceptionCode = getAllocationVarKeyOucsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
			}else{
				exceptionCode = getAllocationVarKeyOucsDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
			}
		}		
		
		for(AllocationVarKeySbusVb lObject : vObject.getAllocationVarKeySbuList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVarKeySbusDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
				}else{
					exceptionCode = getAllocationVarKeySbusDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
				}
			}
		}
		AllocationVarKeySbusVb dObjSbu = new AllocationVarKeySbusVb();
		dObjSbu.setYear(vObject.getYear());
		dObjSbu.setAllocationSequence(vObject.getAllocationSequence());
		dObjSbu.setVerificationRequired(vObject.isVerificationRequired());
		dObjSbu.setActionId("SC"+getIntCurrentUserId());
		dObjSbu.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVarKeySbusVb> allocationSbus = getAllocationVarKeySbusDao().getPgnQueryResults(dObjSbu);
		for(AllocationVarKeySbusVb lObject : allocationSbus){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				lObject.setRecordIndicatorNt(7);
				lObject.setVkSbuStatusNt(1);
				exceptionCode = getAllocationVarKeySbusDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
			}else{
				exceptionCode = getAllocationVarKeySbusDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
			}
		}
		
		for(AllocationVarKeyProductVb lObject : vObject.getAllocationVarKeyProdList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getAllocationVarKeyProdDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
				}else{
					exceptionCode = getAllocationVarKeyProdDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
				}
			}
		}
		AllocationVarKeyProductVb dObjProdcutsVb = new AllocationVarKeyProductVb();
		dObjProdcutsVb.setYear(vObject.getYear());
		dObjProdcutsVb.setAllocationSequence(vObject.getAllocationSequence());
		dObjProdcutsVb.setVerificationRequired(vObject.isVerificationRequired());
		dObjProdcutsVb.setActionId("SC"+getIntCurrentUserId());
		dObjProdcutsVb.setStaticDelete(vObject.isStaticDelete());
		List<AllocationVarKeyProductVb> allocationProdList = getAllocationVarKeyProdDao().getPgnQueryResults(dObjProdcutsVb);
		for(AllocationVarKeyProductVb lObject : allocationProdList){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			if(lObject.getInternalStatus() == 1){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeyProdDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
			}else{
				exceptionCode = getAllocationVarKeyProdDao().doUpdateRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Add - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Add - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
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
		for(AllocationVarKeyOucsVb lObject : vObject.getAllocationVarKeyOucList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeyOucsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
			}
		}
		for(AllocationVarKeySbusVb lObject : vObject.getAllocationVarKeySbuList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeySbusDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
			}
		}
		for(AllocationVarKeyProductVb lObject : vObject.getAllocationVarKeyProdList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVarKeyProdDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
			}
		}
		for(AllocationVariableKeysVb lObject : vObject.getAllocationVarKeyLineList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getAllocationVariableKeysDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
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
		for(AllocationVarKeyOucsVb lObject : vObject.getAllocationVarKeyOucList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationVarKeyOucsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofOucChildDelete(lObject, vObject.getAllocationVarKeyOucList());
			}
		}
		for(AllocationVarKeySbusVb lObject : vObject.getAllocationVarKeySbuList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationVarKeySbusDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofSbuChildDelete(lObject, vObject.getAllocationVarKeySbuList());
			}
		}
		for(AllocationVarKeyProductVb lObject : vObject.getAllocationVarKeyProdList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationVarKeyProdDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofProdChildDelete(lObject, vObject.getAllocationVarKeyProdList());
			}
		}
		for(AllocationVariableKeysVb lObject : vObject.getAllocationVarKeyLineList()){
			if(lObject.isChecked()){
				exceptionCode = getAllocationVariableKeysDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Allocation Variable Keys - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Allocation Variable Keys - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateofLineChildDelete(lObject, vObject.getAllocationVarKeyLineList());
			}
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private void updateofOucChildDelete(AllocationVarKeyOucsVb vObject,List<AllocationVarKeyOucsVb> allocationOucs){
		if(allocationOucs == null || allocationOucs.isEmpty() || vObject == null)
			return;
		for(AllocationVarKeyOucsVb lObject :allocationOucs){
			if(lObject.getVkOucSequence() ==vObject.getVkOucSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setVkOucStatus(vObject.getVkOucStatus());
			}
		}
	}
	private void updateofSbuChildDelete(AllocationVarKeySbusVb vObject,List<AllocationVarKeySbusVb> allocationSbus){
		if(allocationSbus == null || allocationSbus.isEmpty() || vObject == null)
			return;
		for(AllocationVarKeySbusVb lObject :allocationSbus){
			if(lObject.getVkSbuSequence() ==vObject.getVkSbuSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setVkSbuStatus(vObject.getVkSbuStatus());
			}
		}
	}
	private void updateofProdChildDelete(AllocationVarKeyProductVb vObject,List<AllocationVarKeyProductVb> allocationProdcuts){
		if(allocationProdcuts == null || allocationProdcuts.isEmpty() || vObject == null)
			return;
		for(AllocationVarKeyProductVb lObject :allocationProdcuts){
			if(lObject.getVkProductSequence() ==vObject.getVkProductSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setVkProductStatus(vObject.getVkProductStatus());
			}
		}
	}	
	private void updateofLineChildDelete(AllocationVariableKeysVb vObject,List<AllocationVariableKeysVb> allocationLines){
		if(allocationLines == null || allocationLines.isEmpty() || vObject == null)
			return;
		for(AllocationVariableKeysVb lObject :allocationLines){
			if(lObject.getVkSequence() ==vObject.getVkSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setAllocVkStatus(vObject.getAllocVkStatus());
			}
		}
	}
	public AllocationVarKeySbusDao getAllocationVarKeySbusDao() {
		return allocationVarKeySbusDao;
	}
	public void setAllocationVarKeySbusDao(
			AllocationVarKeySbusDao allocationVarKeySbusDao) {
		this.allocationVarKeySbusDao = allocationVarKeySbusDao;
	}	
}
