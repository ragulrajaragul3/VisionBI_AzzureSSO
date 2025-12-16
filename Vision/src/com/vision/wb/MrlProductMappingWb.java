package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.MrlProductMappingDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.vb.CommonVb;
import com.vision.vb.MrlProductMappingVb;



public class MrlProductMappingWb extends AbstractDynaWorkerBean<MrlProductMappingVb>{
	private MrlProductMappingDao mrlProductMappingDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getMrlProductMappingDao().getMrlLineAndDescription();
			arrListLocal.add(collTemp);
			collTemp = getMrlProductMappingDao().getProductCodesAndDescription();
			arrListLocal.add(collTemp);			
			collTemp = getMrlProductMappingDao().getAllRecords(Constants.STATUS_PENDING);
			if(collTemp == null || collTemp.isEmpty()){
				collTemp = getMrlProductMappingDao().getAllRecords(Constants.STATUS_ZERO);
			}
			arrListLocal.add(collTemp);
			
			collTemp = new ArrayList<CommonVb>();
			CommonVb commonVb = new CommonVb();
			commonVb.setStaticDelete(false);
			commonVb.setVerificationRequired(true);
			collTemp.add(commonVb);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getReviewResults(){
		try{
			List<MrlProductMappingVb> pendData = getMrlProductMappingDao().getAllRecords(1);
			List<MrlProductMappingVb> approvedData = getMrlProductMappingDao().getAllRecords(0);
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			arrListLocal.add(pendData);
			arrListLocal.add(approvedData);
			return arrListLocal;
		}catch(Exception e){
			return null;
		}
	}
	public ExceptionCode bulkApprove(List<MrlProductMappingVb> vObjects,MrlProductMappingVb queryPopObj){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlProductMappingVb> deepCopy = new DeepCopy<MrlProductMappingVb>();
		List<MrlProductMappingVb> clonedObjects = null;
		try{
			setVerifReqDeleteType(queryPopObj);
			doFormateData(vObjects);
			clonedObjects = deepCopy.copyCollection(vObjects);
			exceptionCode =  getScreenDao().bulkApprove(vObjects,queryPopObj.isStaticDelete());
			ArrayList<MrlProductMappingVb> tmpResult = (ArrayList<MrlProductMappingVb>)getMrlProductMappingDao().getAllRecords(0);
			String year = getVisionVariableValue("PLANNING_YEAR");
			String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE");
			int currentUserId = SessionContextHolder.getContext().getVisionId();
			queryPopObj.setYear(year);
			queryPopObj.setDataSource(dataSource);
			queryPopObj.setSessionId("SC"+currentUserId);
			queryPopObj.setVisionId(""+currentUserId);
			queryPopObj = getMrlProductMappingDao().callProcedureCalcLines(queryPopObj);
			exceptionCode.setResponse(tmpResult);
			exceptionCode.setOtherInfo(queryPopObj);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Bulk Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(queryPopObj);
			ArrayList<MrlProductMappingVb> tmpResult = (ArrayList<MrlProductMappingVb>)getMrlProductMappingDao().getAllRecords(1);
			exceptionCode.setResponse(tmpResult);
			return exceptionCode;
		}
	}
	public ExceptionCode bulkReject(List<MrlProductMappingVb> vObjects,MrlProductMappingVb queryPopObj){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlProductMappingVb> deepCopy = new DeepCopy<MrlProductMappingVb>();
		List<MrlProductMappingVb> clonedObjects = null;
		try{
			setVerifReqDeleteType(queryPopObj);
			clonedObjects = deepCopy.copyCollection(vObjects);
			exceptionCode =  getScreenDao().doBulkReject(vObjects);
			ArrayList<MrlProductMappingVb> tmpResult = (ArrayList<MrlProductMappingVb>)getMrlProductMappingDao().getAllRecords(0);
			exceptionCode.setResponse(tmpResult);
			exceptionCode.setOtherInfo(queryPopObj);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Bulk Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(queryPopObj);
			ArrayList<MrlProductMappingVb> tmpResult = (ArrayList<MrlProductMappingVb>)getMrlProductMappingDao().getAllRecords(1);
			exceptionCode.setResponse(tmpResult);
			return exceptionCode;
		}
	}
	public ExceptionCode insertRecord(ExceptionCode pRequestCode, List<MrlProductMappingVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<MrlProductMappingVb> deepCopy = new DeepCopy<MrlProductMappingVb>();
		List<MrlProductMappingVb> clonedObject = null;
		MrlProductMappingVb vObject = null;
		try
		{
			setAtNtValues(vObjects);
			vObject = (MrlProductMappingVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			exceptionCode = doValidate(vObjects);
			if(exceptionCode != null && exceptionCode.getErrorMsg() != ""){
				return exceptionCode;
			}			
			if(!vObject.isVerificationRequired()){
				exceptionCode = getScreenDao().doInsertApprRecord(vObjects);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObjects);
			}
			exceptionCode.setOtherInfo(vObject);
			ArrayList<MrlProductMappingVb> tmpResult = (ArrayList<MrlProductMappingVb>)getMrlProductMappingDao().getAllRecords(1);
			exceptionCode.setResponse(tmpResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			ArrayList<MrlProductMappingVb> tmpResult = (ArrayList<MrlProductMappingVb>)getMrlProductMappingDao().getAllRecords(1);
			exceptionCode.setResponse(tmpResult);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}	
	@Override
	protected void setVerifReqDeleteType(MrlProductMappingVb vObject){
		vObject.setStaticDelete(false);
		vObject.setVerificationRequired(true);
	}
	public MrlProductMappingDao getMrlProductMappingDao() {
		return mrlProductMappingDao;
	}

	public void setMrlProductMappingDao(MrlProductMappingDao mrlProductMappingDao) {
		this.mrlProductMappingDao = mrlProductMappingDao;
	}
	@Override
	protected AbstractDao<MrlProductMappingVb> getScreenDao() {
		return mrlProductMappingDao;
	}
	@Override
	protected void setAtNtValues(MrlProductMappingVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setMpmStatusNt(1);
		vObject.setMpmStatus(0);
		if(vObject.getChildren() != null && !vObject.getChildren().isEmpty()){
			for(MrlProductMappingVb vobjtemp : vObject.getChildren() ){
				vobjtemp.setRecordIndicatorNt(7);
				vobjtemp.setMpmStatusNt(1);
				vobjtemp.setMpmStatus(0);
			}
		}
	}	
}