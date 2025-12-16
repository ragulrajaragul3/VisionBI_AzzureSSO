package com.vision.wb;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.MISFunctionsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.MISFunctionsVb;

public class MISFunctionsWb extends AbstractWorkerBean<MISFunctionsVb>{
	private MISFunctionsDao misFunctionsDao;
	public static Logger logger = Logger.getLogger(MISFunctionsWb.class);
	public MISFunctionsDao getMisFunctionsDao() {
		return misFunctionsDao;
	}

	public void setMisFunctionsDao(MISFunctionsDao misFunctionsDao) {
		this.misFunctionsDao = misFunctionsDao;
	}

	@Override
	protected AbstractDao<MISFunctionsVb> getScreenDao() {
		return misFunctionsDao;
	}

	@Override
	protected void setAtNtValues(MISFunctionsVb object) {}

	@Override
	protected void setVerifReqDeleteType(MISFunctionsVb object) {}
	/**
	 * Delete to be called from other Business classes 
	 * object. 
	 * @param vObject
	 * @return 
	 */
	public ExceptionCode deleteRecord(MISFunctionsVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getMisFunctionsDao().callProcedureOperationDELETE(vObject);
			if(!vObject.getDeleteSuccessStatus().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("misFunctions"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Delete", vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("misFunctions"), 1, "Delete",vObject.getStrError());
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
	public ExceptionCode copyRecord(MISFunctionsVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getMisFunctionsDao().callProcedureOperationCOPY(vObject);
			if(!vObject.getCopySuccessStatus().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("misFunctions"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Copy", vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("misFunctions"), 1, "Copy",vObject.getStrError());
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
	public ExceptionCode moveRecord(MISFunctionsVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getMisFunctionsDao().callProcedureOperationMOVE(vObject);
			if(!vObject.getSuccessStatus().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("misFunctions"), Constants.WE_HAVE_ERROR_DESCRIPTION, "Move", vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("misFunctions"), 1, "Move",vObject.getStrError());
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
