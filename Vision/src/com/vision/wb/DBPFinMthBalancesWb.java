package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPFinMthBalancesDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPFinMthBalancesVb;

public class DBPFinMthBalancesWb extends AbstractDBPWorkerBean<DBPFinMthBalancesVb>{
	private DBPFinMthBalancesDao dbpFinMthBalancesDao;
	public static Logger logger = Logger.getLogger(DBPFinMthBalancesWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPFinMthBalancesVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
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
	public ExceptionCode getQueryResultsForErrors(DBPFinMthBalancesVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFinMthBalancesVb> collTemp = getDbpFinMthBalancesDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Monthly Balance Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Monthly Balance Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForFinMthBalance(DBPFinMthBalancesVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFinMthBalancesVb> collTemp = getDbpFinMthBalancesDao().getQueryResultsForFinMthBalance(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Monthly Balance Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Monthly Balance Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<DBPFinMthBalancesVb> getScreenDao() {
		return dbpFinMthBalancesDao;
	}

	@Override
	protected void setAtNtValues(DBPFinMthBalancesVb object) {}

	@Override
	protected void setVerifReqDeleteType(DBPFinMthBalancesVb object) {
		object.setVerificationRequired(false);
	}

	public DBPFinMthBalancesDao getDbpFinMthBalancesDao() {
		return dbpFinMthBalancesDao;
	}

	public void setDbpFinMthBalancesDao(DBPFinMthBalancesDao dbpFinMthBalancesDao) {
		this.dbpFinMthBalancesDao = dbpFinMthBalancesDao;
	}

}
