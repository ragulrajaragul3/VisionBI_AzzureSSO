package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPMergeTableErrorsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.DBPMergeTableVb;

public class DBPMergeTableErrorsWb extends AbstractDBPWorkerBean<DBPMergeTableVb>{
	private DBPMergeTableErrorsDao dbpMergeTableErrorsDao;
	public static Logger logger = Logger.getLogger(DBPMergeTableErrorsWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ArrayList<AlphaSubTabVb> alphaSubTabAC = new ArrayList<AlphaSubTabVb>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(212);
			arrListLocal.add(collTemp);
			AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
			
			alphaSubTabVb.setAlphaSubTab("D");
			alphaSubTabVb.setDescription("Debit");
			alphaSubTabAC.add(alphaSubTabVb);
			
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setAlphaSubTab("C");
			alphaSubTabVb.setDescription("Credit");
			alphaSubTabAC.add(alphaSubTabVb);
			
			arrListLocal.add(alphaSubTabAC);			
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getDetailsPageLoadValues(DBPMergeTableVb dObj){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ArrayList<AlphaSubTabVb> alphaSubTabAC = new ArrayList<AlphaSubTabVb>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();

			alphaSubTabVb.setAlphaSubTab("D");
			alphaSubTabVb.setDescription("Debit");
			alphaSubTabAC.add(alphaSubTabVb);
			
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setAlphaSubTab("C");
			alphaSubTabVb.setDescription("Credit");
			alphaSubTabAC.add(alphaSubTabVb);
			
			arrListLocal.add(alphaSubTabAC);
			
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(34);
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
	public ExceptionCode getQueryResultsForErrors(DBPMergeTableVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPMergeTableVb> collTemp = getDbpMergeTableErrorsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	public ExceptionCode getQueryResultsForMergeTable(DBPMergeTableVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPMergeTableVb> collTemp = getDbpMergeTableErrorsDao().getQueryResultsForMergeTable(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Merge Table", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPMergeTableVb> getScreenDao() {
		// TODO Auto-generated method stub
		return dbpMergeTableErrorsDao;
	}

	@Override
	protected void setAtNtValues(DBPMergeTableVb object) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void setVerifReqDeleteType(DBPMergeTableVb object) {
		object.setVerificationRequired(false);
	}

	public DBPMergeTableErrorsDao getDbpMergeTableErrorsDao() {
		return dbpMergeTableErrorsDao;
	}

	public void setDbpMergeTableErrorsDao(
			DBPMergeTableErrorsDao dbpMergeTableErrorsDao) {
		this.dbpMergeTableErrorsDao = dbpMergeTableErrorsDao;
	}
}
