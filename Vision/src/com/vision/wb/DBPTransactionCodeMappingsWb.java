package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPTransactionCodeMappingsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPTransactionCodeMappingsVb;

public class DBPTransactionCodeMappingsWb extends AbstractDBPWorkerBean<DBPTransactionCodeMappingsVb>{
	private DBPTransactionCodeMappingsDao dbpTransactionCodeMappingsDao;
	
	public static Logger logger = Logger.getLogger(DBPTransactionCodeMappingsWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPTransactionCodeMappingsVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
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
	public ExceptionCode getQueryResultsForErrors(DBPTransactionCodeMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPTransactionCodeMappingsVb> collTemp = getDbpTransactionCodeMappingsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Trans Code Map Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Trans Code Map Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForTransCodeMap(DBPTransactionCodeMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPTransactionCodeMappingsVb> collTemp = getDbpTransactionCodeMappingsDao().getQueryResultsForTransCodeMap(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Trans Code Map", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Trans Code Map", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<DBPTransactionCodeMappingsVb> getScreenDao() {
		return dbpTransactionCodeMappingsDao;
	}

	@Override
	protected void setAtNtValues(DBPTransactionCodeMappingsVb object) {
		
	}

	@Override
	protected void setVerifReqDeleteType(DBPTransactionCodeMappingsVb object) {
		object.setVerificationRequired(false);
	}

	public DBPTransactionCodeMappingsDao getDbpTransactionCodeMappingsDao() {
		return dbpTransactionCodeMappingsDao;
	}

	public void setDbpTransactionCodeMappingsDao(
			DBPTransactionCodeMappingsDao dbpTransactionCodeMappingsDao) {
		this.dbpTransactionCodeMappingsDao = dbpTransactionCodeMappingsDao;
	}

}
