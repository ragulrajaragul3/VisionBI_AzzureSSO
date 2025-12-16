package com.vision.wb;

import java.util.ArrayList;
import java.util.List;


import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.FinDlyEnrichmentsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyEnrichmentsVb;

public class FinDlyEnrichmentsWb extends AbstractDynaWorkerBean<FinDlyEnrichmentsVb> {

	private FinDlyEnrichmentsDao finDlyEnrichmentsDao;
	
	public FinDlyEnrichmentsDao getFinDlyEnrichmentsDao() {
		return finDlyEnrichmentsDao;
	}

	public void setFinDlyEnrichmentsDao(FinDlyEnrichmentsDao finDlyEnrichmentsDao) {
		this.finDlyEnrichmentsDao = finDlyEnrichmentsDao;
	}

	@Override
	protected AbstractDao getScreenDao() {
		return finDlyEnrichmentsDao;
	}

	@Override
	protected void setAtNtValues(FinDlyEnrichmentsVb object) {
		object.setFdeStatusNT(101);
		object.setRecordIndicatorNt(7);
	}

	@Override
	protected void setVerifReqDeleteType(FinDlyEnrichmentsVb object) {
		object.setVerificationRequired(false);
	}
	protected void doFormateData(FinDlyEnrichmentsVb vObject){
		vObject.setTranAmt(ValidationUtil.replaceComma(vObject.getTranAmt()));
	}
	protected void doFormateData(List<FinDlyEnrichmentsVb> vObjects){
		for(FinDlyEnrichmentsVb vObject:vObjects){
			vObject.setTranAmt(ValidationUtil.replaceComma(vObject.getTranAmt()));
		}
	}
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		String currentMonth = "";
		String defalutCountry = "";
		String defalutLeBook = "";
		ArrayList<Object> arrListLocal = new ArrayList<Object>(); 
		try{
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FIN_DLY_ENRICHMENTS");
			arrListLocal.add(collTemp);
			defalutCountry = getCommonDao().findVisionVariableValue("DEFAULT_COUNTRY");
			arrListLocal.add(defalutCountry);
			defalutLeBook = getCommonDao().findVisionVariableValue("DEFAULT_LE_BOOK");
			arrListLocal.add(defalutLeBook);
			FinDlyEnrichmentsVb vObject = new FinDlyEnrichmentsVb();
			vObject.setCountry(defalutCountry);
			vObject.setLeBook(defalutLeBook);
			currentMonth = getFinDlyEnrichmentsDao().getVisionBussinessDay(vObject);
			arrListLocal.add(currentMonth);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(101);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode getQueryResults(FinDlyEnrichmentsVb vObject){
		int intStatus = 0;
		setVerifReqDeleteType(vObject);
		List<FinDlyEnrichmentsVb> collTemp = getFinDlyEnrichmentsDao().getQueryResults(vObject,intStatus);
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), Constants.NO_RECORDS_FOUND, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}
	}
	public ExceptionCode getQueryForAdj(FinDlyEnrichmentsVb vObject){
		setVerifReqDeleteType(vObject);
		List collTemp = null;
		ExceptionCode exceptionCode = null;
		try{
			if("N".equalsIgnoreCase(vObject.getRunStatus())){
				collTemp = getFinDlyEnrichmentsDao().getQueryForAdjPend(vObject);
				/*vObject.setEnrichSeq("0");*/
				if(collTemp != null && !collTemp.isEmpty()){
					getFinDlyEnrichmentsDao().getPendingRecordCountByMaker(vObject);
					getFinDlyEnrichmentsDao().updateImbalanceAndStatus(vObject);
				}
				getFinDlyEnrichmentsDao().updateEnableCostCenter(vObject);
			}else{
				collTemp = getFinDlyEnrichmentsDao().getQueryForAdj(vObject);
			}
			exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(collTemp);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode saveRecords(FinDlyEnrichmentsVb vObject, ArrayList<FinDlyEnrichmentsVb> arrPostings){
		ExceptionCode exceptionCode  = null;
		try
		{
			doFormateData(arrPostings);
			setAtNtValues(arrPostings);
			exceptionCode = getFinDlyEnrichmentsDao().addOrUpdatePORecords(arrPostings);
			if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				ExceptionCode exceptionCodeTmp =  getQueryForAdj(vObject);
				exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
				exceptionCode.setResponse(exceptionCodeTmp.getResponse());
			}
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}
	public ExceptionCode deleteRecord(FinDlyEnrichmentsVb vObject,FinDlyEnrichmentsVb vQueryObject){
		ExceptionCode exceptionCode  = null; 
		try
		{
			doFormateData(vObject);
			setAtNtValues(vObject);
			exceptionCode = getFinDlyEnrichmentsDao().deletePORecords(vObject);
			if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				ExceptionCode exceptionCodeTmp =  getQueryForAdj(vQueryObject);
				exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
				exceptionCode.setResponse(exceptionCodeTmp.getResponse());
			}
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}
	public ExceptionCode bulkAuthorize(FinDlyEnrichmentsVb vObject,ArrayList<FinDlyEnrichmentsVb> arrPostings){
		ExceptionCode exceptionCode  = null;
		try
		{
			doFormateData(arrPostings);
			setAtNtValues(arrPostings);
			long currentUserId = SessionContextHolder.getContext().getVisionId();
			getFinDlyEnrichmentsDao().updateActionIdForSelectedRecords(arrPostings,"SC"+currentUserId);
			exceptionCode = getFinDlyEnrichmentsDao().bulkAuthorize(vObject);
			if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				ExceptionCode exceptionCodeTmp =  getQueryResults(vObject);
				exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
				exceptionCode.setResponse(exceptionCodeTmp.getResponse());
			}
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}finally{
			getFinDlyEnrichmentsDao().updateActionIdForSelectedRecords(arrPostings,"");
		}
	}
	public ExceptionCode authorize(FinDlyEnrichmentsVb vObject){
		ExceptionCode exceptionCode  = null;
		try
		{
			doFormateData(vObject);
			setAtNtValues(vObject);
			exceptionCode = getFinDlyEnrichmentsDao().authorize(vObject);
			if(exceptionCode.getErrorCode() == Constants.SUCCESSFUL_OPERATION){
				vObject.setRunStatus("Y");
				vObject.setFdeStatus(40);
				ExceptionCode exceptionCodeTmp =  getQueryForAdj(vObject);
				exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
				exceptionCode.setResponse(exceptionCodeTmp.getResponse());
			}
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			return exceptionCode;
		}
	}

}