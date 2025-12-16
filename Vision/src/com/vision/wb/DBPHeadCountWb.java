package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPHeadCountDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPHeadCountVb;

public class DBPHeadCountWb extends AbstractDBPWorkerBean<DBPHeadCountVb>{
	private DBPHeadCountDao dbpHeadCountDao; 
	public static Logger logger = Logger.getLogger(DBPHeadCountWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPHeadCountVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(37); // head count type NT
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(18); // position Grade AT
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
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
	public ExceptionCode getQueryResultsForErrors(DBPHeadCountVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPHeadCountVb> collTemp = getDbpHeadCountDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForHeadCount(DBPHeadCountVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPHeadCountVb> collTemp = getDbpHeadCountDao().getQueryResultsForHeadCount(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<DBPHeadCountVb> getScreenDao() {
		return dbpHeadCountDao;
	}
	@Override
	protected void setAtNtValues(DBPHeadCountVb object) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(DBPHeadCountVb object) {
		object.setVerificationRequired(false);
	}
	public DBPHeadCountDao getDbpHeadCountDao() {
		return dbpHeadCountDao;
	}
	public void setDbpHeadCountDao(DBPHeadCountDao dbpHeadCountDao) {
		this.dbpHeadCountDao = dbpHeadCountDao;
	}
}
