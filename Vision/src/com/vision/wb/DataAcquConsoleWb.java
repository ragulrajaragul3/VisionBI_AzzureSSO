package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DataAcquConsoleDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.CommonVb;
import com.vision.vb.DataAcquConsoleVb;

public class DataAcquConsoleWb extends AbstractWorkerBean<DataAcquConsoleVb>{

	public static Logger logger = Logger.getLogger(DataAcquConsoleWb.class);
	
	private DataAcquConsoleDao dataAcquConsoleDao;
	
	public DataAcquConsoleDao getDataAcquConsoleDao() {
		return dataAcquConsoleDao;
	}
	public void setDataAcquConsoleDao(DataAcquConsoleDao dataAcquConsoleDao) {
		this.dataAcquConsoleDao = dataAcquConsoleDao;
	}
	
	public ExceptionCode getPageLoadValues(DataAcquConsoleVb dataAcquConsoleVb){
		List collTemp = null;
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataAcquConsoleVb> dataAcqu = null;
			logger.info("ADF Acq console Start at: " + dataAcquConsoleVb.getReportId());
			dataAcqu = getDataAcquConsoleDao().getAcqData(dataAcquConsoleVb);
			logger.info("ADF Acq console End at: " + dataAcquConsoleVb.getReportId());
			arrListLocal.add(dataAcqu);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ADF_PROCESS_CONTROL");
			arrListLocal.add(collTemp);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setRequest(dataAcqu);
			exceptionCode.setOtherInfo(dataAcquConsoleVb);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	
	public ExceptionCode getDrillDownCategoryTypeValues(DataAcquConsoleVb dataAcquConsoleVb){
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataAcquConsoleVb> dataAcqu = null;
			dataAcqu = getDataAcquConsoleDao().getDrillDownAcqData(dataAcquConsoleVb);
			arrListLocal.add(dataAcqu);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(dataAcquConsoleVb);
			exceptionCode.setRequest(dataAcqu);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	
	public ExceptionCode getDrillDownStakeHolderValues(DataAcquConsoleVb dataAcquConsoleVb){
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataAcquConsoleVb> dataAcqu = null;
			dataAcqu = getDataAcquConsoleDao().getDrillDownAcqDataStakeHolder(dataAcquConsoleVb);
			arrListLocal.add(dataAcqu);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(dataAcquConsoleVb);
			exceptionCode.setRequest(dataAcqu);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	
	public ExceptionCode getDrillDownAlertValues(DataAcquConsoleVb dataAcquConsoleVb){
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataAcquConsoleVb> dataAcqu = null;
			dataAcqu = getDataAcquConsoleDao().getDrillDownAcqAlertData(dataAcquConsoleVb);
			arrListLocal.add(dataAcqu);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(dataAcquConsoleVb);
			exceptionCode.setRequest(dataAcqu);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	
	public ArrayList getTemplatePageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1084);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1079);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1082);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1081);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1077);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	public ExceptionCode getDrillDownDataStatus(DataAcquConsoleVb dataAcquConsoleVb){
		ExceptionCode exceptionCode = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataAcquConsoleVb> dataAcqu = null;
			dataAcqu = getDataAcquConsoleDao().getDrillDownAcqDataStakeHolder(dataAcquConsoleVb);
			arrListLocal.add(dataAcqu);
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(dataAcquConsoleVb);
			exceptionCode.setRequest(dataAcqu);
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
		return exceptionCode;
	}
	
	@Override
	protected void setVerifReqDeleteType(DataAcquConsoleVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ADF_PROCESS_CONTROL");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	
	@Override
	protected void setAtNtValues(DataAcquConsoleVb vObject){
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected AbstractDao<DataAcquConsoleVb> getScreenDao() {
		return dataAcquConsoleDao;
	}
	public ExceptionCode getQueryResults(DataAcquConsoleVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<DataAcquConsoleVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(((ArrayList<DataAcquConsoleVb>)collTemp).get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			getScreenDao().fetchMakerVerifierNames(((ArrayList<DataAcquConsoleVb>)collTemp).get(0));
			((ArrayList<DataAcquConsoleVb>)collTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<DataAcquConsoleVb>)collTemp).get(0).setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setOtherInfo(((ArrayList<DataAcquConsoleVb>)collTemp).get(0));
			return exceptionCode;
		}
	}	
}