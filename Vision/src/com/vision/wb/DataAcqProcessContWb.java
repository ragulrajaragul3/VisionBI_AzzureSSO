package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DataAcqProcessContDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.DataAcqProcessContVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class DataAcqProcessContWb extends AbstractWorkerBean<DataAcqProcessContVb>{
	
	private DataAcqProcessContDao dataAcqProcessContDao;
	public DataAcqProcessContDao getDataAcqProcessContDao() {
		return dataAcqProcessContDao;
	}
	public void setDataAcqProcessContDao(DataAcqProcessContDao dataAcqProcessContDao) {
		this.dataAcqProcessContDao = dataAcqProcessContDao;
	}
	public static Logger logger = Logger.getLogger(DataAcqProcessContWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1076);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1079);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1077);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1084);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1081);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1082);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ADF_PROCESS_CONTROL");
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1201);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<DataAcqProcessContVb> approvedCollection, List<DataAcqProcessContVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLebook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLebook());
		lResult.add(lLeBook);
		ReviewResultVb lAdfNumber = new ReviewResultVb(rsb.getString("adfNumber"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAdfNumber(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAdfNumber());
		lResult.add(lAdfNumber);	
		ReviewResultVb lSubAdfNumber = new ReviewResultVb(rsb.getString("subAdfNumber"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSubAdfNumber(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSubAdfNumber());
		lResult.add(lSubAdfNumber);	
		ReviewResultVb lAStatusDate = new ReviewResultVb(rsb.getString("businessDate"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessdate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessdate());
		lResult.add(lAStatusDate);	
		ReviewResultVb lTemplateName = new ReviewResultVb(rsb.getString("templateName"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getTemplatename()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getTemplatename()));
	   lResult.add(lTemplateName);
		ReviewResultVb connectivitytype = new ReviewResultVb(rsb.getString("connectivitytype"),
		        (pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConnectivitytype(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConnectivitytype());
		lResult.add(connectivitytype);
		ReviewResultVb lIBan = new ReviewResultVb(rsb.getString("connectivitydetails"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getConnectivitydetails(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getConnectivitydetails());
		lResult.add(lIBan);
		ReviewResultVb lAccountInd = new ReviewResultVb(rsb.getString("databasetype"),
			    (pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDatabasetype(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDatabasetype());
		lResult.add(lAccountInd);
		ReviewResultVb Sourcescripttype = new ReviewResultVb(rsb.getString("sourcescripttype"),
				  (pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getSourcescripttype(),
				  (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getSourcescripttype());
		lResult.add(Sourcescripttype);
		ReviewResultVb lOucNumOfChar = new ReviewResultVb(rsb.getString("accesspermision"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccesspermision(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccesspermision());
		lResult.add(lOucNumOfChar);
	    ReviewResultVb lFilePattern = new ReviewResultVb(rsb.getString("filePattern"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFilePattern(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFilePattern());
		lResult.add(lFilePattern);
		ReviewResultVb lExcelTemplateID = new ReviewResultVb(rsb.getString("excelTemplateId"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getExcelTemplateId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getExcelTemplateId());
		lResult.add(lExcelTemplateID);
		
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("starttime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStarttime(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStarttime());
		lResult.add(lGlEnrichId);		
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("endtime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEndtime(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEndtime());
		lResult.add(lCurrency);	
		
		ReviewResultVb lAccountName = new ReviewResultVb(rsb.getString("nextProcessTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNextprocesstime(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNextprocesstime());
		lResult.add(lAccountName);	
		
		ReviewResultVb lFreezeStatus = new ReviewResultVb(rsb.getString("acquisitionProcessType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getAcquisitionprocesstype()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getAcquisitionprocesstype()));
		lResult.add(lFreezeStatus);
		ReviewResultVb lTargetScriptType = new ReviewResultVb(rsb.getString("targetScriptType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getTargetScriptType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getTargetScriptType()));
		lResult.add(lTargetScriptType);
		ReviewResultVb lPreactivityScriptType = new ReviewResultVb(rsb.getString("preactivityScriptType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getPreactivityScriptType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getPreactivityScriptType()));
		lResult.add(lPreactivityScriptType);
		ReviewResultVb lReadinessScriptsType = new ReviewResultVb("Readiness Scripts Type",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getReadinessScriptsType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getReadinessScriptsType()));
		lResult.add(lReadinessScriptsType);
		ReviewResultVb lVisionSbu = new ReviewResultVb(rsb.getString("frequencyprocess"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getFrequencyprocess()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getFrequencyprocess()));
		lResult.add(lVisionSbu);
		ReviewResultVb lMonth = new ReviewResultVb(rsb.getString("processSequence"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProcesssequence() == -1?"":String.valueOf(pendingCollection.get(0).getProcesssequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProcesssequence() == -1?"":String.valueOf(approvedCollection.get(0).getProcesssequence()));
		lResult.add(lMonth);
		
		 ReviewResultVb recordsfetchedcount = new ReviewResultVb(rsb.getString("recordsFetchedCount"),
					(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRecordsfetchedcount() == -1?"":String.valueOf(pendingCollection.get(0).getRecordsfetchedcount()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRecordsfetchedcount() == -1?"":String.valueOf(approvedCollection.get(0).getRecordsfetchedcount()));
		lResult.add(recordsfetchedcount);
		ReviewResultVb lacquisitionstatus = new ReviewResultVb(rsb.getString("acquisitionStatus"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getAcquisitionstatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getAcquisitionstatus()));
		lResult.add(lacquisitionstatus);			
		ReviewResultVb lEODInitiatedFlag = new ReviewResultVb("EOD Initiated Flag","Y".equalsIgnoreCase(pendingCollection.get(0).getEodInitiatedFlag())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getEodInitiatedFlag())?"Yes":"No"));
		lResult.add(lEODInitiatedFlag);
		ReviewResultVb lmandatory = new ReviewResultVb(rsb.getString("mandatory"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),pendingCollection.get(0).getMandatoryFlag()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),approvedCollection.get(0).getMandatoryFlag()));
		lResult.add(lmandatory);
	    ReviewResultVb lAuthId = new ReviewResultVb(rsb.getString("authID"),
					(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRecordsfetchedcount() == -1?"":String.valueOf(pendingCollection.get(0).getRecordsfetchedcount()),
					(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRecordsfetchedcount() == -1?"":String.valueOf(approvedCollection.get(0).getRecordsfetchedcount()));
		lResult.add(lAuthId);
		 ReviewResultVb lauthTime = new ReviewResultVb(rsb.getString("authTime"),
	        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAuthTime(),
	                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAuthTime());
	     lResult.add(lauthTime);
	    ReviewResultVb lnodeRequest = new ReviewResultVb(rsb.getString("nodeRequest"),
        		((pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNodeRequestTime()).toString(),
                ((approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNodeRequestTime()).toString());
        lResult.add(lnodeRequest);
        ReviewResultVb lnodeOverride = new ReviewResultVb(rsb.getString("nodeOverride"),
        		((pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNodeOverride()).toString(),
                ((approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNodeOverride()).toString());
        lResult.add(lnodeOverride);
        ReviewResultVb lnodeRequestTime = new ReviewResultVb(rsb.getString("nodeRequestTime"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNodeRequestTime(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNodeRequestTime());
       lResult.add(lnodeRequestTime);
       ReviewResultVb lnodeOverrideTime = new ReviewResultVb(rsb.getString("nodeOverrideTime"),
     		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNodeOverrideTime(),
             (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNodeOverrideTime());
       lResult.add(lnodeOverrideTime);
       ReviewResultVb lIntergrityScriptsType = new ReviewResultVb(rsb.getString("integrityScriptName"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),pendingCollection.get(0).getIntergrityScriptsType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),approvedCollection.get(0).getIntergrityScriptsType()));
		lResult.add(lIntergrityScriptsType);
		ReviewResultVb lAccountsStatus = new ReviewResultVb("Acqu proc cont status",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAcquprocontstatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAcquprocontstatus()));
		lResult.add(lAccountsStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	@Override
	protected void setVerifReqDeleteType(DataAcqProcessContVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ADF_PROCESS_CONTROL");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(DataAcqProcessContVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAcquprocontstatusnt(1);
		vObject.setTemplatenameat(1076);
		vObject.setAcquisitionprocesstypeat(1079);
		vObject.setFrequencyprocessat(1077);
		vObject.setAcquisitionstatusat(1084);
		vObject.setConnectivitytypeat(1081);
		vObject.setDatabasetypeat(1082);
		vObject.setSourcescripttypeat(1083);
		vObject.setMandatoryFlagAt(1201);
	}
	@Override
	protected AbstractDao<DataAcqProcessContVb> getScreenDao() {
		return dataAcqProcessContDao;
	}
		
}
