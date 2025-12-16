package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.KriDefinitionsDao;
import com.vision.dao.KriDefinitionsDetDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.KriDefinitionsDetVb;
import com.vision.vb.KriDefinitionsVb;

public class KriDefinitionsWb  extends AbstractWorkerBean<KriDefinitionsVb> {
	private KriDefinitionsDao kriDefinitionsDao;
	private KriDefinitionsDetDao kriDefinitionsDetDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(501);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(502);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(503);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(504);
			arrListLocal.add(collTemp);
			collTemp = getKriDefinitionsDao().getComboData("LOSSEVENTCATEGORY");
			arrListLocal.add(collTemp);
			collTemp = getKriDefinitionsDao().getComboData("LOSSEVENTSUBCATEGORY");
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(512);//Regular Bus Line
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(509);// Business Activity
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(508);
			arrListLocal.add(collTemp);			
			collTemp = getKriDefinitionsDao().getComboData("KRIVARIABLE"); //KRI variables
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	@Override
	protected AbstractDao<KriDefinitionsVb> getScreenDao() {
		return kriDefinitionsDao;
	}

	@Override
	protected void setAtNtValues(KriDefinitionsVb vObject) {}

	@Override
	protected void setVerifReqDeleteType(KriDefinitionsVb vObject) {
		vObject.setVerificationRequired(false);		
	}

	public KriDefinitionsDao getKriDefinitionsDao() {
		return kriDefinitionsDao;
	}

	public void setKriDefinitionsDao(KriDefinitionsDao kriDefinitionsDao) {
		this.kriDefinitionsDao = kriDefinitionsDao;
	}
	@Override
	protected void doFormateData(KriDefinitionsVb vObject){
		if(ValidationUtil.isValid(vObject.getAcceptableRiskMin())){
			vObject.setAcceptableRiskMin(vObject.getAcceptableRiskMin().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getAcceptableRiskMax())){
			vObject.setAcceptableRiskMax(vObject.getAcceptableRiskMax().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getLowRiskMin())){
			vObject.setLowRiskMin(vObject.getLowRiskMin().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getLowRiskMax())){
			vObject.setLowRiskMax(vObject.getLowRiskMax().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getMediumRiskMin())){
			vObject.setMediumRiskMin(vObject.getMediumRiskMin().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getMediumRiskMax())){
			vObject.setMediumRiskMax(vObject.getMediumRiskMax().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getHighRiskMin())){
			vObject.setHighRiskMin(vObject.getHighRiskMin().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getHighRiskMax())){
			vObject.setHighRiskMax(vObject.getHighRiskMax().replaceAll(",", ""));
		}
		for(KriDefinitionsDetVb detVb : vObject.getKriDefinitionsDetList()){
			if(ValidationUtil.isValid(detVb.getAmount())){
				detVb.setAmount(detVb.getAmount().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(detVb.getBenchMark())){
				detVb.setBenchMark(detVb.getBenchMark().replaceAll(",", ""));
			}
		}
	}
	@Override
	public ExceptionCode getQueryResults(KriDefinitionsVb vObject){
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<KriDefinitionsVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if(collTemp == null || collTemp.isEmpty()){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			KriDefinitionsVb vObjectTemp = collTemp.get(0);
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			KriDefinitionsDetVb kriDefinitionsDetVb = new KriDefinitionsDetVb();
			kriDefinitionsDetVb.setTotalRows(vObject.getTotalRows());
			kriDefinitionsDetVb.setCurrentPage(vObject.getCurrentPage());
			kriDefinitionsDetVb.setInternalStatus(vObject.getInternalStatus());
			kriDefinitionsDetVb.setKriId(vObject.getId());
			kriDefinitionsDetVb.setVerificationRequired(vObject.isVerificationRequired());
			List<KriDefinitionsDetVb> mgtCalculations = getKriDefinitionsDetDao().getQueryResults(kriDefinitionsDetVb);
			exceptionCode.setResponse(mgtCalculations);
			vObjectTemp.setTotalRows(kriDefinitionsDetVb.getTotalRows());
			vObjectTemp.setCurrentPage(kriDefinitionsDetVb.getCurrentPage());
			vObjectTemp.setInternalStatus(kriDefinitionsDetVb.getInternalStatus());
			vObjectTemp.setVerificationRequired(vObject.isVerificationRequired());
			vObjectTemp.setStaticDelete(vObject.isStaticDelete());
			getScreenDao().fetchMakerVerifierNames(vObjectTemp);
			exceptionCode.setOtherInfo(vObjectTemp);
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode insertRecord(KriDefinitionsVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<KriDefinitionsVb> deepCopy = new DeepCopy<KriDefinitionsVb>();
		KriDefinitionsVb clonedObject = null;
		try
		{
			setAtNtValues(vObject);
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			getScreenDao().setStrCurrentOperation("Add");
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			vObject.setId(getKriDefinitionsDao().getMaxId()+"");
			exceptionCode = getScreenDao().doInsertApprRecord(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObject.getKriDefinitionsDetList());
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKriDefinitionsDetList());
			return exceptionCode;
		}
	}	
	public KriDefinitionsDetDao getKriDefinitionsDetDao() {
		return kriDefinitionsDetDao;
	}

	public void setKriDefinitionsDetDao(KriDefinitionsDetDao kriDefinitionsDetDao) {
		this.kriDefinitionsDetDao = kriDefinitionsDetDao;
	}
}
