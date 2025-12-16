package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.KPIProcessDefinitionDao;
import com.vision.dao.KpiFunctionsDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.KpiFunctionsVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;

public class KpiFunctionsWb extends AbstractWorkerBean<KpiFunctionsVb>{
	private KpiFunctionsDao kpiFunctionsDao;
	private KPIProcessDefinitionDao kpiProcessDefinitionDao;
	private KPIProcessDefinitionWb kpiProcessDefinitionWb;
	public static Logger logger = Logger.getLogger(KpiFunctionsWb.class);
	public KpiFunctionsDao getKpiFunctionsDao() {
		return kpiFunctionsDao;
	}

	public void setKpiFunctionsDao(KpiFunctionsDao kpiFunctionsDao) {
		this.kpiFunctionsDao = kpiFunctionsDao;
	}

	@Override
	protected AbstractDao<KpiFunctionsVb> getScreenDao() {
		return kpiFunctionsDao;
	}

	@Override
	protected void setAtNtValues(KpiFunctionsVb object) {}

	@Override
	protected void setVerifReqDeleteType(KpiFunctionsVb object) {}
	public ExceptionCode getPageLoadValues(){
		ExceptionCode exceptionCode = new ExceptionCode();
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		KPIProcessDefinitionVb kpiProcessDefinitionVb = new KPIProcessDefinitionVb();
		try{
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
		    if(!ValidationUtil.isValid(visionUsersVb.getStaffId())){
		    	exceptionCode.setErrorMsg("Staff Id not mapped to the User Account. Please contact system admin.");
		    }
			String versionId=getCommonDao().findVisionVariableValue("ACTIVE_KPI_VERSION_"+visionUsersVb.getStfcountry()+"_"+visionUsersVb.getStfleBook());
			kpiProcessDefinitionVb.setStaffId(visionUsersVb.getStaffId());
			kpiProcessDefinitionVb.setCountry(visionUsersVb.getStfcountry());
			kpiProcessDefinitionVb.setLeBook(visionUsersVb.getStfleBook());
			List<SelfAppraisalReviewVb> selfAppraisalReviewList = getKpiProcessDefinitionDao().getKpiVersionDescription(versionId, visionUsersVb);
			if(selfAppraisalReviewList!=null && selfAppraisalReviewList.size()>0){
				kpiProcessDefinitionVb.setKpiVersionId(selfAppraisalReviewList.get(0).getVersionId());
				kpiProcessDefinitionVb.setKpiVersionDescription(selfAppraisalReviewList.get(0).getVersionName());
				kpiProcessDefinitionVb.setValidityStart(selfAppraisalReviewList.get(0).getPeriodStart());
				kpiProcessDefinitionVb.setValidityEnd(selfAppraisalReviewList.get(0).getPeriodEnd());
			}
			arrListLocal.add(kpiProcessDefinitionVb);
			exceptionCode.setResponse(arrListLocal);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public ExceptionCode copyRecord(KpiFunctionsVb vObject){
		ExceptionCode exceptionCode  = null;
		try{
			setVerifReqDeleteType(vObject);
			vObject = getKpiFunctionsDao().callProcedureOperationCOPY(vObject);
			if(!vObject.getCopySuccessStatus().equalsIgnoreCase("C") )
            {
				exceptionCode = CommonUtils.getResultObject("KPI Functions", Constants.WE_HAVE_ERROR_DESCRIPTION, "Copy", vObject.getStrError());
				exceptionCode.setOtherInfo(vObject);
            	return exceptionCode;
            }else{
            	exceptionCode = CommonUtils.getResultObject("KPI Functions ", 1, "Copy",vObject.getStrError());
            }
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	public ExceptionCode approve(KpiFunctionsVb pObject){
		ExceptionCode exceptionCode  = null;
		KPIProcessDefinitionVb clonedObject = null;
		ArrayList<KPIProcessDefinitionVb> errors = new ArrayList<KPIProcessDefinitionVb>();
		try{
			KPIProcessDefinitionVb vObj = new KPIProcessDefinitionVb();
			vObj.setCountry(pObject.getCountry());
			vObj.setLeBook(pObject.getLeBook());
			vObj.setKpiVersionId(pObject.getVersionid());
			vObj.setKpiProcessDefId(pObject.getKpiProcessDefId());
			vObj.setAssignmentType("INDIVIDUAL");
			vObj.setProcessStatus(0);
			vObj.setVerificationRequired(false);
			List<KPIProcessDefinitionVb> result = getKpiProcessDefinitionDao().getQueryPopupResults(vObj);
			if(result == null || result.isEmpty()){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 41, "Approve", "");
				exceptionCode.setOtherInfo(pObject);
				return exceptionCode;
			}
			boolean allProcessSuccess = true;
			for(KPIProcessDefinitionVb vObject : result){
				exceptionCode = getKpiProcessDefinitionWb().approve(vObject);
				if(exceptionCode == null || exceptionCode.getErrorCode() != 1){
					vObject.setErrorDescription(exceptionCode.getErrorMsg());
					allProcessSuccess = false;
				}else{
					vObject.setErrorDescription("Success");
				}
				errors.add(vObject);
			}
			if(allProcessSuccess){
				exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Approve", "");
				exceptionCode.setResponse(errors);
			}else{
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorCode(2);
				exceptionCode.setErrorMsg("Faild to authorize some of the KPI Process");
				exceptionCode.setResponse(errors);
			}
			exceptionCode.setOtherInfo(pObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			exceptionCode.setResponse(clonedObject.getKpiProcessDetails());
			return exceptionCode;
		}
	}
	public KPIProcessDefinitionDao getKpiProcessDefinitionDao() {
		return kpiProcessDefinitionDao;
	}

	public void setKpiProcessDefinitionDao(
			KPIProcessDefinitionDao kpiProcessDefinitionDao) {
		this.kpiProcessDefinitionDao = kpiProcessDefinitionDao;
	}

	public KPIProcessDefinitionWb getKpiProcessDefinitionWb() {
		return kpiProcessDefinitionWb;
	}

	public void setKpiProcessDefinitionWb(
			KPIProcessDefinitionWb kpiProcessDefinitionWb) {
		this.kpiProcessDefinitionWb = kpiProcessDefinitionWb;
	}
	
	}	

