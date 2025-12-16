package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import com.vision.dao.AbstractDao;
import com.vision.dao.WidgetConfigurationDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.DeepCopy;
import com.vision.vb.ReportStgVb;
import com.vision.vb.WidgetConfigurationVb;

public class WidgetConfigurationWb  extends AbstractDynaWorkerBean<WidgetConfigurationVb>{
	public WidgetConfigurationDao widgetConfigurationDao;
	
	public List<ReportStgVb> getAllWidgets(){
		ArrayList<ReportStgVb> result = new ArrayList<ReportStgVb>();
		List<ReportStgVb> lResultAllWidgets = getWidgetConfigurationDao().getAllWidgets();
		result.addAll(lResultAllWidgets);		
		
		/*String reportCatagory = "WIDGET";
		List<ReportsWriterVb> lResultTemp = getWidgetConfigurationDao().getDistinctSubCategoryForUserByReportCat(reportCatagory);
		if(lResultTemp == null || lResultTemp.isEmpty()){
			List<ReportStgVb> lResultTemp2 = getWidgetConfigurationDao().getAllWidgets();
			result.addAll(lResultTemp2);
		}else{
			for(ReportsWriterVb lResultVb:lResultTemp){
				if((lResultTemp == null || lResultTemp.isEmpty()) || ("NA".equalsIgnoreCase(lResultVb.getReportId()))){
					List<ReportStgVb> lResultTemp2 = getWidgetConfigurationDao().getAllWidgets();
					result.addAll(lResultTemp2);
				}else if(!"NA".equalsIgnoreCase(lResultVb.getReportId())){
					List<ReportStgVb> lResultTemp2 = getWidgetConfigurationDao().getReportsBy(reportCatagory, lResultVb.getReportId());
					result.addAll(lResultTemp2);
				}
			}

		}*/
		return result;
	}
	@Override
	public ExceptionCode insertRecord(ExceptionCode pRequestCode, List<WidgetConfigurationVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<WidgetConfigurationVb> deepCopy = new DeepCopy<WidgetConfigurationVb>();
		List<WidgetConfigurationVb> clonedObject = null;
		WidgetConfigurationVb vObject = null;
		try
		{
			setAtNtValues(vObjects);
			vObject = (WidgetConfigurationVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			exceptionCode = doValidate(vObjects);
			if(exceptionCode != null && exceptionCode.getErrorMsg() != ""){
				return exceptionCode;
			}			
			if(!vObject.isVerificationRequired()){
				exceptionCode = getWidgetConfigurationDao().doInsertApprRecord(vObject, vObjects);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObjects);
			}
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(clonedObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode modifyRecord(ExceptionCode pRequestCode, List<WidgetConfigurationVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<WidgetConfigurationVb> deepCopy = new DeepCopy<WidgetConfigurationVb>();
		List<WidgetConfigurationVb> clonedObject = null;
		WidgetConfigurationVb vObject = null;
		try
		{
			setAtNtValues(vObjects);
			vObject = (WidgetConfigurationVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			exceptionCode = doValidate(vObjects);
			if(exceptionCode != null && exceptionCode.getErrorMsg() != ""){
				return exceptionCode;
			}			
			if(!vObject.isVerificationRequired()){
				exceptionCode = getWidgetConfigurationDao().doInsertApprRecord(vObject, vObjects);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObjects);
			}
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(clonedObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode deleteRecord(ExceptionCode pRequestCode, List<WidgetConfigurationVb> vObjects){
		ExceptionCode exceptionCode  = null;
		DeepCopy<WidgetConfigurationVb> deepCopy = new DeepCopy<WidgetConfigurationVb>();
		List<WidgetConfigurationVb> clonedObject = null;
		WidgetConfigurationVb vObject = null;
		try
		{
			setAtNtValues(vObjects);
			vObject = (WidgetConfigurationVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			exceptionCode = doValidate(vObjects);
			if(exceptionCode != null && exceptionCode.getErrorMsg() != ""){
				return exceptionCode;
			}			
			if(!vObject.isVerificationRequired()){
				exceptionCode = getWidgetConfigurationDao().doInsertApprRecord(vObject, vObjects);
			}else{
				exceptionCode = getScreenDao().doInsertRecord(vObjects);
			}
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(clonedObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}
	@Override
	protected void setAtNtValues(WidgetConfigurationVb vObject) {
		vObject.setRecordIndicatorNt(7);
		vObject.setUserPrefReportStatusNt(1);
	}

	@Override
	protected void setVerifReqDeleteType(WidgetConfigurationVb vObject) {
		vObject.setVerificationRequired(false);
		vObject.setStaticDelete(false);
	}

	@Override
	protected AbstractDao<WidgetConfigurationVb> getScreenDao() {
		return widgetConfigurationDao;
	}

	public WidgetConfigurationDao getWidgetConfigurationDao() {
		return widgetConfigurationDao;
	}

	public void setWidgetConfigurationDao(
			WidgetConfigurationDao widgetConfigurationDao) {
		this.widgetConfigurationDao = widgetConfigurationDao;
	}
}
