package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CommonDao;
import com.vision.dao.FrlMemoMappingsNewDao;
import com.vision.dao.ReportSuiteDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.FrlMemoMappingsNewVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ReviewResultVb;

public class FrlMemoMappingsNewWb extends AbstractDynaWorkerBean<FrlMemoMappingsNewVb>{
	private FrlMemoMappingsNewDao frlMemoMappingsNewDao;
	private ReportSuiteDao reportSuiteDao;
	private CommonDao commonDao;
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	public ReportSuiteDao getReportSuiteDao() {
		return reportSuiteDao;
	}
	public void setReportSuiteDao(ReportSuiteDao reportSuiteDao) {
		this.reportSuiteDao = reportSuiteDao;
	}
	public static Logger logger = Logger.getLogger(FrlMemoMappingsNewWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24,new int[]{1,2,3,4,11,12,15,60,90});//Bal_Type_NT - 24
			arrListLocal.add(collTemp);
			collTemp = getFrlMemoMappingsNewDao().getFrlMemoMappingsTables();
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FRL_MEMO_MAPPINGS");
			arrListLocal.add(collTemp);
			String reportId = commonDao.findVisionVariableValue("FRL_MEMO_MAPPINGS_TEST_REPORT_ID");
			if(!ValidationUtil.isValid(reportId)){
				reportId = "BFIND0018";
			}
			ReportsWriterVb dObj = new ReportsWriterVb();
			dObj.setReportId(reportId);
			collTemp = getReportSuiteDao().getQueryResults(dObj, 0);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FrlMemoMappingsNewVb> approvedCollection, List<FrlMemoMappingsNewVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlLine());
		lResult.add(lFrlLine);
		ReviewResultVb lMapSequence = new ReviewResultVb(rsb.getString("mappingSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMappingSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMappingSequence()));
		lResult.add(lMapSequence);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lFrlLineStart = new ReviewResultVb(rsb.getString("filterSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterSequence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterSequence());
		lResult.add(lFrlLineStart);
		ReviewResultVb lFrlLineEnd = new ReviewResultVb(rsb.getString("filterTable"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterTable(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterTable());
		lResult.add(lFrlLineEnd);
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("filterColumn"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilterColumn(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilterColumn());
		lResult.add(lMrlLine);
		ReviewResultVb lProductAttrLevel = new ReviewResultVb(rsb.getString("conditionOperation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConditionOperation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConditionOperation());
		lResult.add(lProductAttrLevel);
		ReviewResultVb lProductAttr = new ReviewResultVb(rsb.getString("conditionValue")+" 1",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConditionValue1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConditionValue1());
		lResult.add(lProductAttr);
		ReviewResultVb lConditionValue2 = new ReviewResultVb(rsb.getString("conditionValue")+" 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConditionValue2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConditionValue2());
		lResult.add(lConditionValue2);
		ReviewResultVb lFrlMemoMapStatus = new ReviewResultVb(rsb.getString("frlMemoMapStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlMemoMapStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlMemoMapStatus()));
		lResult.add(lFrlMemoMapStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	protected void setVerifReqDeleteType(FrlMemoMappingsNewVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FRL_MEMO_MAPPINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(FrlMemoMappingsNewVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setFrlMemoMapStatusNt(1);
		vObject.setBalTypeNt(24);
	}
	@Override
	protected AbstractDao<FrlMemoMappingsNewVb> getScreenDao() {
		return frlMemoMappingsNewDao;
	}
	public FrlMemoMappingsNewDao getFrlMemoMappingsNewDao() {
		return frlMemoMappingsNewDao;
	}
	public void setFrlMemoMappingsNewDao(FrlMemoMappingsNewDao frlMemoMappingsNewDao) {
		this.frlMemoMappingsNewDao = frlMemoMappingsNewDao;
	}
	
	public ExceptionCode modifyTuneRecord(FrlMemoMappingsNewVb vObject){
		ExceptionCode exceptionCode  = null;
		DeepCopy<FrlMemoMappingsNewVb> deepCopy = new DeepCopy<FrlMemoMappingsNewVb>();
		FrlMemoMappingsNewVb clonedObject = null;
		try{
			clonedObject = deepCopy.copy(vObject);
			doFormateData(vObject);
			exceptionCode = doValidate(vObject);
			if(exceptionCode!=null && exceptionCode.getErrorMsg()!=""){
				return exceptionCode;
			}
			exceptionCode = getFrlMemoMappingsNewDao().addModifyFrlTuning(vObject);
			getScreenDao().fetchMakerVerifierNames(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObject);
			return exceptionCode;
		}
	}
}