package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPProductRemapsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPProductRemapsVb;

public class DBPProductRemapsWb extends AbstractDBPWorkerBean<DBPProductRemapsVb>{
	private DBPProductRemapsDao dbpProductRemapsDao;
	public DBPProductRemapsDao getDbpProductRemapsDao() {
		return dbpProductRemapsDao;
	}
	public void setDbpProductRemapsDao(DBPProductRemapsDao dbpProductRemapsDao) {
		this.dbpProductRemapsDao = dbpProductRemapsDao;
	}
	public static Logger logger = Logger.getLogger(DBPProductRemapsWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPProductRemapsVb dObj){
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
	public ExceptionCode getQueryResultsForErrors(DBPProductRemapsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPProductRemapsVb> collTemp = getDbpProductRemapsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Remaps Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Remaps Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForMergeTable(DBPProductRemapsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPProductRemapsVb> collTemp = getDbpProductRemapsDao().getQueryResultsForProductRemaps(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Remaps", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Remaps", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	

	@Override
	protected AbstractDao<DBPProductRemapsVb> getScreenDao() {
		return dbpProductRemapsDao;
	}
	@Override
	protected void setAtNtValues(DBPProductRemapsVb object) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(DBPProductRemapsVb object) {
		object.setVerificationRequired(false);
	}
}
