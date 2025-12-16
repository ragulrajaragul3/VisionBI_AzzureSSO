package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.util.Constants;

import com.vision.dao.AbstractDao;
import com.vision.dao.ForecastDeleteDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.DeepCopy;
import com.vision.vb.ForecastDeleteVb;

public class ForecastDeleteWb extends AbstractWorkerBean<ForecastDeleteVb>{
	private ForecastDeleteDao forecastDeleteDao;
	public static Logger logger = Logger.getLogger(ForecastDeleteWb.class);
	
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
	public ForecastDeleteDao getForecastDeleteDao() {
		return forecastDeleteDao;
	}
	public void setForecastDeleteDao(ForecastDeleteDao forecastDeleteDao) {
		this.forecastDeleteDao = forecastDeleteDao;
	}
	@Override
	protected AbstractDao<ForecastDeleteVb> getScreenDao() {
		return forecastDeleteDao;
	}
	@Override
	protected void setAtNtValues(ForecastDeleteVb object) {}
	@Override
	protected void setVerifReqDeleteType(ForecastDeleteVb object) {}
	public ExceptionCode deleteRecord(ForecastDeleteVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<ForecastDeleteVb> deepCopy = new DeepCopy<ForecastDeleteVb>();
		ForecastDeleteVb clonedObject = null;
		try{
			clonedObject = deepCopy.copy(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			ArrayList lRecCount = (ArrayList) getForecastDeleteDao().getQueryResultForForcast(vObject);
			if(lRecCount == null){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("foreCastDeleteFunction"), Constants.ERRONEOUS_OPERATION, "Query", "");	
			}else if(lRecCount.size() <=0){
				exceptionCode = CommonUtils.getResultObject(CommonUtils.getResourceManger().getString("foreCastDeleteFunction"), Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD, "Delete", "");
			}else{
				exceptionCode = getScreenDao().doDeleteRecord(vObject);
			}			
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Delete Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}	
}
