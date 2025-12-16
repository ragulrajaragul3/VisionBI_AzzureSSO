package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPFinDlyHeadersDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPFinDlyHeadersVb;

public class DBPFinDlyHeadersWb extends AbstractDBPWorkerBean<DBPFinDlyHeadersVb>{
	private DBPFinDlyHeadersDao dbpFinDlyHeadersDao;
	public static Logger logger = Logger.getLogger(DBPFinDlyHeadersWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPFinDlyHeadersVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34); // accrual status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23); // source id
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22); //record type
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3); // sbu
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
	public ExceptionCode getQueryResultsForErrors(DBPFinDlyHeadersVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFinDlyHeadersVb> collTemp = getDbpFinDlyHeadersDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Headers Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Headers Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForFinDlyHeaders(DBPFinDlyHeadersVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFinDlyHeadersVb> collTemp = getDbpFinDlyHeadersDao().getQueryResultsForFinDlyHeaders(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Headers Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Headers Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<DBPFinDlyHeadersVb> getScreenDao() {
		return dbpFinDlyHeadersDao;
	}

	@Override
	protected void setAtNtValues(DBPFinDlyHeadersVb object) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void setVerifReqDeleteType(DBPFinDlyHeadersVb object) {
		object.setVerificationRequired(false);
	}
	public DBPFinDlyHeadersDao getDbpFinDlyHeadersDao() {
		return dbpFinDlyHeadersDao;
	}
	public void setDbpFinDlyHeadersDao(DBPFinDlyHeadersDao dbpFinDlyHeadersDao) {
		this.dbpFinDlyHeadersDao = dbpFinDlyHeadersDao;
	}

}
