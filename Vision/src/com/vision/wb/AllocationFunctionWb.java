package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationFunctionDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.AllocationFunctionVb;

public class AllocationFunctionWb extends AbstractWorkerBean<AllocationFunctionVb>{
	private AllocationFunctionDao allocationFunctionDao;
	public static Logger logger = Logger.getLogger(AllocationFunctionWb.class);

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	
	@Override
	protected AbstractDao<AllocationFunctionVb> getScreenDao() {
		return allocationFunctionDao;
	}

	@Override
	protected void setAtNtValues(AllocationFunctionVb object) {}

	@Override
	protected void setVerifReqDeleteType(AllocationFunctionVb object) {}

	public AllocationFunctionDao getAllocationFunctionDao() {
		return allocationFunctionDao;
	}

	public void setAllocationFunctionDao(AllocationFunctionDao allocationFunctionDao) {
		this.allocationFunctionDao = allocationFunctionDao;
	}
	public ExceptionCode deleteRecord(AllocationFunctionVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getAllocationFunctionDao().callProcedureOperationDELETE(vObject);
			ResourceBundle rsb = CommonUtils.getResourceManger();
			if(!vObject.getDeleteSuccessStatus().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject(rsb.getString("allocationFunctions"), Constants.WE_HAVE_ERROR_DESCRIPTION, Constants.DELETE, vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject(rsb.getString("allocationFunctions"), 1, Constants.DELETE,vObject.getStrError());
            }
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}	
	/**
	 * Delete to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode copyRecord(AllocationFunctionVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getAllocationFunctionDao().callProcedureOperationCOPY(vObject);
			ResourceBundle rsb = CommonUtils.getResourceManger();
			if(!"C".equalsIgnoreCase(vObject.getCopySuccessStatus()) )
            {
				exceptionCode = CommonUtils.getResultObject(rsb.getString("allocationFunctions"), Constants.WE_HAVE_ERROR_DESCRIPTION, Constants.COPY, vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject(rsb.getString("allocationFunctions"), 1, Constants.COPY,vObject.getStrError());
            }
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	/**
	 * Delete to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode moveRecord(AllocationFunctionVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getAllocationFunctionDao().callProcedureOperationMOVE(vObject);
			ResourceBundle rsb = CommonUtils.getResourceManger();
			if(!vObject.getSuccessStatus().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject(rsb.getString("allocationFunctions"), Constants.WE_HAVE_ERROR_DESCRIPTION, Constants.MOVE, vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject(rsb.getString("allocationFunctions"), 1, Constants.MOVE,vObject.getStrError());
            }
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}	
}
