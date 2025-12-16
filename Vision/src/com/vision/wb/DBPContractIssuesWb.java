package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPContractIssuesDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPContractIssuesVb;

public class DBPContractIssuesWb extends AbstractDBPWorkerBean<DBPContractIssuesVb>{
	private DBPContractIssuesDao dbpContractIssuesDao;
	public static Logger logger = Logger.getLogger(DBPContractIssuesWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPContractIssuesVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(81);
			arrListLocal.add(collTemp);				
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(98);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(82);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(83);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(84);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(85);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(86);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(87);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(88);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(89);
			arrListLocal.add(collTemp);			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6); 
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
	public ExceptionCode getQueryResultsForErrors(DBPContractIssuesVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPContractIssuesVb> collTemp = getDbpContractIssuesDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Issues Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Issues Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForContractIssues(DBPContractIssuesVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPContractIssuesVb> collTemp = getDbpContractIssuesDao().getQueryResultsForContractIssues(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Issues Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Contract Issues Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	@Override
	protected AbstractDao<DBPContractIssuesVb> getScreenDao() {
		return dbpContractIssuesDao;
	}
	@Override
	protected void setAtNtValues(DBPContractIssuesVb object) {
		// TODO Auto-generated method stub
	}

	@Override
	protected void setVerifReqDeleteType(DBPContractIssuesVb object) {
		object.setVerificationRequired(false);
	}

	public DBPContractIssuesDao getDbpContractIssuesDao() {
		return dbpContractIssuesDao;
	}

	public void setDbpContractIssuesDao(DBPContractIssuesDao dbpContractIssuesDao) {
		this.dbpContractIssuesDao = dbpContractIssuesDao;
	}

}
