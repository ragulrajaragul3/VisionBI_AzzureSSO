package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPGlMappingsErrorDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPGlMappingsVb;

public class DBPGlMappingsErrorWb extends AbstractDBPWorkerBean<DBPGlMappingsVb>{
	private DBPGlMappingsErrorDao dbpGlMappingsErrorDao;
	public static Logger logger = Logger.getLogger(DBPGlMappingsErrorWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPGlMappingsVb dObj){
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
	public ExceptionCode getQueryResultsForErrors(DBPGlMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPGlMappingsVb> collTemp = getDbpGlMappingsErrorDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP GL Mapping Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP GL Mapping Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForGlMappings(DBPGlMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPGlMappingsVb> collTemp = getDbpGlMappingsErrorDao().getQueryResultsForGLMapping(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP GL Mapping", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP GL Mapping", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public DBPGlMappingsErrorDao getDbpGlMappingsErrorDao() {
		return dbpGlMappingsErrorDao;
	}

	public void setDbpGlMappingsErrorDao(DBPGlMappingsErrorDao dbpGlMappingsErrorDao) {
		this.dbpGlMappingsErrorDao = dbpGlMappingsErrorDao;
	}

	@Override
	protected AbstractDao<DBPGlMappingsVb> getScreenDao() {
		return dbpGlMappingsErrorDao;
	}

	@Override
	protected void setAtNtValues(DBPGlMappingsVb object) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void setVerifReqDeleteType(DBPGlMappingsVb object) {
		object.setVerificationRequired(false);
	}
}
