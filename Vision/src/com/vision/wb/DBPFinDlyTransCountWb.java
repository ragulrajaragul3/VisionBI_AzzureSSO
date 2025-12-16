package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPFinDlyTransCountDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPFinDlyTransCountVb;

public class DBPFinDlyTransCountWb extends AbstractDBPWorkerBean<DBPFinDlyTransCountVb>{
	private DBPFinDlyTransCountDao dbpFinDlyTransCountDao;
	public static Logger logger = Logger.getLogger(DBPFinDlyTransCountWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
			arrListLocal.add(collTemp);			
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPFinDlyTransCountVb dObj){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List collTemp = null;
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(251);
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
	public ExceptionCode getQueryResultsForErrors(DBPFinDlyTransCountVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFinDlyTransCountVb> collTemp = getDbpFinDlyTransCountDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Trans Count Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Trans Count Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForFinDlyTransCount(DBPFinDlyTransCountVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPFinDlyTransCountVb> collTemp = getDbpFinDlyTransCountDao().getQueryResultsForFinDlyTransCount(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Trans Count", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Fin Dly Trans Count", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPFinDlyTransCountVb> getScreenDao() {
		return dbpFinDlyTransCountDao;
	}

	@Override
	protected void setAtNtValues(DBPFinDlyTransCountVb object) {}

	@Override
	protected void setVerifReqDeleteType(DBPFinDlyTransCountVb object) {
		object.setVerificationRequired(false);
	}

	public DBPFinDlyTransCountDao getDbpFinDlyTransCountDao() {
		return dbpFinDlyTransCountDao;
	}

	public void setDbpFinDlyTransCountDao(
			DBPFinDlyTransCountDao dbpFinDlyTransCountDao) {
		this.dbpFinDlyTransCountDao = dbpFinDlyTransCountDao;
	}

}
