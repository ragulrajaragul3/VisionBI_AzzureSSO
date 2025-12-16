package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DataAcquisitionsForPreviousBusinessDateDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.DataAcquisitionsForPreviousBusinessDateVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class DataAcquisitionsForPreviousBusinessDateWb extends AbstractWorkerBean<DataAcquisitionsForPreviousBusinessDateVb>{
	
	private DataAcquisitionsForPreviousBusinessDateDao dataAcquisitionsForPreviousBusinessDateDao;
	public static Logger logger = Logger.getLogger(DataAcquisitionsForPreviousBusinessDateWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1084);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1079);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1082);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1083);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1081);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1077);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ADF_ACQUISITION_CONTROL");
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
	protected List<ReviewResultVb> transformToReviewResults(List<DataAcquisitionsForPreviousBusinessDateVb> approvedCollection, List<DataAcquisitionsForPreviousBusinessDateVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		
		ReviewResultVb lProcessFrequency = new ReviewResultVb(rsb.getString("processFrequency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProcessFrequency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProcessFrequency());
		lResult.add(lProcessFrequency);
		
		ReviewResultVb lTimeSlotL1 = new ReviewResultVb(rsb.getString("timeSlotL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTimeSlotL1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTimeSlotL1());
		lResult.add(lTimeSlotL1);
		
		ReviewResultVb lAlertMobNoL1 = new ReviewResultVb(rsb.getString("alertMobNoL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertMobNoL1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertMobNoL1());
		lResult.add(lAlertMobNoL1);
		
		ReviewResultVb lalertEmailIDL1 = new ReviewResultVb(rsb.getString("alertEmailIDL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertEmailIDL1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertEmailIDL1());
		lResult.add(lalertEmailIDL1);
		
		ReviewResultVb lTimeSlotL2 = new ReviewResultVb(rsb.getString("timeSlotL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTimeSlotL2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTimeSlotL2());
		lResult.add(lTimeSlotL2);
		
		ReviewResultVb lAlertMobNoL2 = new ReviewResultVb(rsb.getString("alertMobNoL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertMobNoL2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertMobNoL2());
		lResult.add(lAlertMobNoL2);
		
		ReviewResultVb lalertEmailIDL2 = new ReviewResultVb(rsb.getString("alertEmailIDL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertEmailIDL2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertEmailIDL2());
		lResult.add(lalertEmailIDL2);
		
		ReviewResultVb lTimeSlotL3 = new ReviewResultVb(rsb.getString("timeSlotL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTimeSlotL3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTimeSlotL3());
		lResult.add(lTimeSlotL3);
		
		ReviewResultVb lAlertMobNoL3 = new ReviewResultVb(rsb.getString("alertMobNoL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertMobNoL3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertMobNoL3());
		lResult.add(lAlertMobNoL3);
		
		ReviewResultVb lalertEmailIDL3 = new ReviewResultVb(rsb.getString("alertEmailIDL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertEmailIDL3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertEmailIDL3());
		lResult.add(lalertEmailIDL3);
		
		ReviewResultVb lautoAuthorizationTime = new ReviewResultVb(rsb.getString("autoAuthTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAutoAuthorizationTime(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAutoAuthorizationTime());
		lResult.add(lautoAuthorizationTime);
		
		ReviewResultVb lemailIdCompletion = new ReviewResultVb(rsb.getString("emailIdCompletion"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEmailIdCompletion(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEmailIdCompletion());
		lResult.add(lemailIdCompletion);
		
		ReviewResultVb lemailIdFailed = new ReviewResultVb(rsb.getString("emailIdFailed"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEmailIdFailed(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEmailIdFailed());
		lResult.add(lemailIdFailed);
		
		ReviewResultVb lintegrityScriptType = new ReviewResultVb(rsb.getString("integrityscripttype"),
	        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(11).getIntegrityScriptName(),
	                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(11).getIntegrityScriptName());
	    lResult.add(lintegrityScriptType);
	    
		ReviewResultVb lStatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getAcquControlstatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getAcquControlstatus()));
		lResult.add(lStatus);
		
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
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
	@Override
	protected void setVerifReqDeleteType(DataAcquisitionsForPreviousBusinessDateVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ADF_ACQUISITION_CONTROL");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public DataAcquisitionsForPreviousBusinessDateDao getDataAcquisitionsForPreviousBusinessDateDao() {
		return dataAcquisitionsForPreviousBusinessDateDao;
	}
	public void setDataAcquisitionsForPreviousBusinessDateDao(DataAcquisitionsForPreviousBusinessDateDao dataAcquisitionsForPreviousBusinessDateDao) {
		this.dataAcquisitionsForPreviousBusinessDateDao = dataAcquisitionsForPreviousBusinessDateDao;
	}
	@Override
	protected void setAtNtValues(DataAcquisitionsForPreviousBusinessDateVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAcquControlstatusnt(1);
		vObject.setProcessFrequencyat(1077);
		vObject.setMandatoryFlagAt(1201);
	}
	@Override
	protected AbstractDao<DataAcquisitionsForPreviousBusinessDateVb> getScreenDao() {
		return dataAcquisitionsForPreviousBusinessDateDao;
	}
	/*@Override
	protected void setAtNtValues(DataAcquisitionsForPreviousBusinessDateVb vObject) {
		// TODO Auto-generated method stub
		
	}
	@Override
	protected void setVerifReqDeleteType(DataAcquisitionsForPreviousBusinessDateVb vObject) {
		// TODO Auto-generated method stub
		
	}*/
}