package com.vision.wb;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.jdbc.core.RowMapper;

import com.vision.dao.AbstractDao;
import com.vision.dao.DBPProductBusinessRemapsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.CommonUtils;
import com.vision.vb.DBPProductBusinessRemapsVb;
import com.vision.vb.DBPProductRemapsVb;

public class DBPProductBusinessRemapsWb extends AbstractDBPWorkerBean<DBPProductBusinessRemapsVb>{
	private DBPProductBusinessRemapsDao dbpProductBusinessRemapsDao; 
	public DBPProductBusinessRemapsDao getDbpProductBusinessRemapsDao() {
		return dbpProductBusinessRemapsDao;
	}
	public void setDbpProductBusinessRemapsDao(
			DBPProductBusinessRemapsDao dbpProductBusinessRemapsDao) {
		this.dbpProductBusinessRemapsDao = dbpProductBusinessRemapsDao;
	}
	public static Logger logger = Logger.getLogger(DBPProductBusinessRemapsWb.class);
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
	public ArrayList getDetailsPageLoadValues(DBPProductBusinessRemapsVb dObj){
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
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductRemapsVb dbpProductRemapsErrorsVb = new DBPProductRemapsVb();
				dbpProductRemapsErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpProductRemapsErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpProductRemapsErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpMergeTableMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductRemapsVb dbpProductRemapsErrorsVb = new DBPProductRemapsVb();
				dbpProductRemapsErrorsVb.setGlProduct(rs.getString("GL_PRODUCT"));
				dbpProductRemapsErrorsVb.setOucProduct(rs.getString("OUC_PRODUCT"));				
				dbpProductRemapsErrorsVb.setProduct(rs.getString("PRODUCT"));
				dbpProductRemapsErrorsVb.setProductDesc(rs.getString("PROD_REMAP_STATUS"));
				dbpProductRemapsErrorsVb.setGlDesc(rs.getString("GL_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setBusinessGroupDesc(rs.getString("OUC_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setProductDesc(rs.getString("PRODUCT_DESCRIPTION"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}	
	public ExceptionCode getQueryResultsForErrors(DBPProductBusinessRemapsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPProductBusinessRemapsVb> collTemp = getDbpProductBusinessRemapsDao().getQueryResultsForErrors(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Business Remaps Errors", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Business Remaps Errors", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryResultsForMergeTable(DBPProductBusinessRemapsVb dobj){
		dobj.setVerificationRequired(false);
		List<DBPProductBusinessRemapsVb> collTemp = getDbpProductBusinessRemapsDao().getQueryResultsForProductBusinessRemaps(dobj);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Business Remaps", 16, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject("DBP Product Business Remaps", 1, "Query", "");
			exceptionCode.setOtherInfo(dobj);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}	
	@Override
	protected AbstractDao<DBPProductBusinessRemapsVb> getScreenDao() {
		return dbpProductBusinessRemapsDao;
	}
	@Override
	protected void setAtNtValues(DBPProductBusinessRemapsVb object) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(DBPProductBusinessRemapsVb object) {
		object.setVerificationRequired(false);
	}
}
