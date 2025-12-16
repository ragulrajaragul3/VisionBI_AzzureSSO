package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPContractsExtrasDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPContractsExtrasVb;

public class DBPContractsExtrasWb extends AbstractDBPWorkerBean<DBPContractsExtrasVb>{
	private DBPContractsExtrasDao dbpContractsExtrasDao;
	public static Logger logger = Logger.getLogger(DBPContractsExtrasWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPContractsExtrasVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(93);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(94);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(95);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(96);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(97);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(61);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(62);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(63);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(64);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(65);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(58);
			arrListLocal.add(collTemp);
/*			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(69);
			arrListLocal.add(collTemp);*/
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(31);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(32);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(33);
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
	public ExceptionCode getQueryResultsForErrors(DBPContractsExtrasVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPContractsExtrasVb> collTemp = getDbpContractsExtrasDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Extras Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Extras Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForContractExtras(DBPContractsExtrasVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPContractsExtrasVb> collTemp = getDbpContractsExtrasDao().getQueryResultsForContractExtras(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Extras Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Extras Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	
	@Override
	protected AbstractDao<DBPContractsExtrasVb> getScreenDao() {
		return dbpContractsExtrasDao;
	}

	@Override
	protected void setAtNtValues(DBPContractsExtrasVb object) {}

	@Override
	protected void setVerifReqDeleteType(DBPContractsExtrasVb object) {
		object.setVerificationRequired(false);
	}

	public DBPContractsExtrasDao getDbpContractsExtrasDao() {
		return dbpContractsExtrasDao;
	}

	public void setDbpContractsExtrasDao(DBPContractsExtrasDao dbpContractsExtrasDao) {
		this.dbpContractsExtrasDao = dbpContractsExtrasDao;
	}

}
