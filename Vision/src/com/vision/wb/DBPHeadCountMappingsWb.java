package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPHeadCountMappingsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPHeadCountMappingsVb;

public class DBPHeadCountMappingsWb extends AbstractDBPWorkerBean<DBPHeadCountMappingsVb>{
	private DBPHeadCountMappingsDao dbpHeadCountMappingsDao;
	public static Logger logger = Logger.getLogger(DBPHeadCountMappingsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(37);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(38);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPHeadCountMappingsVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(37);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(38);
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
	public ExceptionCode getQueryResultsForErrors(DBPHeadCountMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPHeadCountMappingsVb> collTemp = getDbpHeadCountMappingsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count Map Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count Map Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForHeadCountMap(DBPHeadCountMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPHeadCountMappingsVb> collTemp = getDbpHeadCountMappingsDao().getQueryResultsForHeadCountMap(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count Map", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Head Count Map", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPHeadCountMappingsVb> getScreenDao() {
		return dbpHeadCountMappingsDao;
	}

	@Override
	protected void setAtNtValues(DBPHeadCountMappingsVb object) {
		// TODO Auto-generated method stub
	}

	@Override
	protected void setVerifReqDeleteType(DBPHeadCountMappingsVb object) {
		object.setVerificationRequired(false);
	}

	public DBPHeadCountMappingsDao getDbpHeadCountMappingsDao() {
		return dbpHeadCountMappingsDao;
	}

	public void setDbpHeadCountMappingsDao(
			DBPHeadCountMappingsDao dbpHeadCountMappingsDao) {
		this.dbpHeadCountMappingsDao = dbpHeadCountMappingsDao;
	}

}
