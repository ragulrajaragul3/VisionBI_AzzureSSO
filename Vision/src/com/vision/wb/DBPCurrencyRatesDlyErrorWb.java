package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPCurrencyRatesDlyErrorDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPCurrencyRatesDlyVb;

public class DBPCurrencyRatesDlyErrorWb extends AbstractDBPWorkerBean<DBPCurrencyRatesDlyVb>{
	private DBPCurrencyRatesDlyErrorDao dbpCurrencyRatesDlyErrorDao;
	public static Logger logger = Logger.getLogger(DBPMergeTableErrorsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPCurrencyRatesDlyVb dObj){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List collTemp = null;
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);			
			ExceptionCode eCode = getQueryResultsForErrors(dObj);
			arrListLocal.add(eCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResultsForErrors(DBPCurrencyRatesDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCurrencyRatesDlyVb> collTemp = getDbpCurrencyRatesDlyErrorDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForCcyRatesDly(DBPCurrencyRatesDlyVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCurrencyRatesDlyVb> collTemp = getDbpCurrencyRatesDlyErrorDao().getQueryResultsForCcyRatesDly(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public DBPCurrencyRatesDlyErrorDao getDbpCurrencyRatesDlyErrorDao() {
		return dbpCurrencyRatesDlyErrorDao;
	}
	public void setDbpCurrencyRatesDlyErrorDao(DBPCurrencyRatesDlyErrorDao dbpCurrencyRatesDlyErrorDao) {
		this.dbpCurrencyRatesDlyErrorDao = dbpCurrencyRatesDlyErrorDao;
	}
	@Override
	protected AbstractDao<DBPCurrencyRatesDlyVb> getScreenDao() {
		return dbpCurrencyRatesDlyErrorDao;
	}
	@Override
	protected void setAtNtValues(DBPCurrencyRatesDlyVb object) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(DBPCurrencyRatesDlyVb object) {
		object.setVerificationRequired(false);
	}
}
