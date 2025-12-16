package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPCustomerEnrichMappingsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPCustomerEnrichMappingsVb;

public class DBPCustomerEnrichMappingsWb extends AbstractDBPWorkerBean<DBPCustomerEnrichMappingsVb>{
	private DBPCustomerEnrichMappingsDao dbpCustomerEnrichMappingsDao;
	public static Logger logger = Logger.getLogger(DBPCustomerEnrichMappingsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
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
	public ArrayList getDetailsPageLoadValues(DBPCustomerEnrichMappingsVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(22);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(3);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(23);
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
	public ExceptionCode getQueryResultsForErrors(DBPCustomerEnrichMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCustomerEnrichMappingsVb> collTemp = getDbpCustomerEnrichMappingsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customer Enrich Map Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customer Enrich Map Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForCustomerEnrichMap(DBPCustomerEnrichMappingsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPCustomerEnrichMappingsVb> collTemp = getDbpCustomerEnrichMappingsDao().getQueryResultsForCustomerEnrichMap(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customer Enrich Map", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Customer Enrich Map", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPCustomerEnrichMappingsVb> getScreenDao() {
		return dbpCustomerEnrichMappingsDao;
	}

	@Override
	protected void setAtNtValues(DBPCustomerEnrichMappingsVb object) {
		
	}

	@Override
	protected void setVerifReqDeleteType(DBPCustomerEnrichMappingsVb object) {
		object.setVerificationRequired(false);
	}

	public DBPCustomerEnrichMappingsDao getDbpCustomerEnrichMappingsDao() {
		return dbpCustomerEnrichMappingsDao;
	}

	public void setDbpCustomerEnrichMappingsDao(
			DBPCustomerEnrichMappingsDao dbpCustomerEnrichMappingsDao) {
		this.dbpCustomerEnrichMappingsDao = dbpCustomerEnrichMappingsDao;
	}

}
