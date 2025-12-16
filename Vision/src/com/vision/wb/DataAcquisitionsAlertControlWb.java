package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DataAcquisitionsAlertControlDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.DataAcquisitionsAlertControlVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;


public class DataAcquisitionsAlertControlWb extends AbstractWorkerBean<DataAcquisitionsAlertControlVb>{
	
	private DataAcquisitionsAlertControlDao dataAcquisitionsAlertControlDao;
	private final String CBD="CBD";	
	public static Logger logger = Logger.getLogger(DataAcquisitionsAlertControlWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1077);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1079);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ADF_ACQUISITION_CONTROL");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<DataAcquisitionsAlertControlVb> approvedCollection, List<DataAcquisitionsAlertControlVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);		
		
		ReviewResultVb lProcessFrequency = new ReviewResultVb(rsb.getString("processFrequency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProcessFrequency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProcessFrequency());
		lResult.add(lProcessFrequency);
		
		ReviewResultVb lAcquisitionProcessType = new ReviewResultVb(rsb.getString("acquisitionProcessType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAcquisitionProcessType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAcquisitionProcessType());
		lResult.add(lAcquisitionProcessType);
		
		ReviewResultVb lMajorBuild = new ReviewResultVb(rsb.getString("majorBuild"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMajorBuild(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMajorBuild());
		lResult.add(lMajorBuild);		
		
		String Time1Pend = pendingCollection.get(0).getTimeslotDay1();
		String Time1Value = approvedCollection.get(0).getTimeslotDay1();
		
		ReviewResultVb lTimeSlotL1 = new ReviewResultVb(rsb.getString("timeSlotL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time1Pend+" ("+(pendingCollection.get(0).getTimeSlotL1() == null ? "" : pendingCollection.get(0).getTimeSlotL1())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time1Value+" ("+ (approvedCollection.get(0).getTimeSlotL1() == null ? "" : approvedCollection.get(0).getTimeSlotL1())+")");
		lResult.add(lTimeSlotL1);
		
		ReviewResultVb lAlertMobNoL1 = new ReviewResultVb(rsb.getString("alertMobNoL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertMobNoL1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertMobNoL1());
		lResult.add(lAlertMobNoL1);
		
		ReviewResultVb lalertEmailIDL1 = new ReviewResultVb(rsb.getString("alertEmailIDL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertEmailIDL1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertEmailIDL1());
		lResult.add(lalertEmailIDL1);
		
		String Time2Pend=pendingCollection.get(0).getTimeslotDay2();
		String Time2Value=pendingCollection.get(0).getTimeslotDay2();
		ReviewResultVb lTimeSlotL2 = new ReviewResultVb(rsb.getString("timeSlotL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time2Pend+" ("+(pendingCollection.get(0).getTimeSlotL2() == null ? "" : pendingCollection.get(0).getTimeSlotL2())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time2Value+" ("+( approvedCollection.get(0).getTimeSlotL2() == null ? "" : approvedCollection.get(0).getTimeSlotL2())+")");
		lResult.add(lTimeSlotL2);	
		ReviewResultVb lAlertMobNoL2 = new ReviewResultVb(rsb.getString("alertMobNoL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertMobNoL2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertMobNoL2());
		lResult.add(lAlertMobNoL2);
		
		ReviewResultVb lalertEmailIDL2 = new ReviewResultVb(rsb.getString("alertEmailIDL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertEmailIDL2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertEmailIDL2());
		lResult.add(lalertEmailIDL2);
		
		String Time3Pend=pendingCollection.get(0).getTimeslotDay3();
		String Time3Value=approvedCollection.get(0).getTimeslotDay3();
		ReviewResultVb lTimeSlotL3 = new ReviewResultVb(rsb.getString("timeSlotL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time3Pend+" ("+(pendingCollection.get(0).getTimeSlotL3() == null ? "" : pendingCollection.get(0).getTimeSlotL3())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time3Value+" ("+(approvedCollection.get(0).getTimeSlotL3() == null ? "" : approvedCollection.get(0).getTimeSlotL3())+")");
		lResult.add(lTimeSlotL3);
		
		ReviewResultVb lAlertMobNoL3 = new ReviewResultVb(rsb.getString("alertMobNoL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertMobNoL3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertMobNoL3());
		lResult.add(lAlertMobNoL3);
		
		ReviewResultVb lalertEmailIDL3 = new ReviewResultVb(rsb.getString("alertEmailIDL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAlertEmailIDL3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAlertEmailIDL3());
		lResult.add(lalertEmailIDL3);
		
		String Time4Pend=pendingCollection.get(0).getAutoAuthorizationDay();
		String Time4Value=approvedCollection.get(0).getAutoAuthorizationDay();
		ReviewResultVb lautoAuthorizationTime = new ReviewResultVb(rsb.getString("autoAuthTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time4Pend+" ("+(pendingCollection.get(0).getAutoAuthorizationTime() == null ? "" : pendingCollection.get(0).getAutoAuthorizationTime())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time4Value+" ("+(approvedCollection.get(0).getAutoAuthorizationTime() == null ? "" : approvedCollection.get(0).getAutoAuthorizationTime())+")");
		lResult.add(lautoAuthorizationTime);
		
		ReviewResultVb lemailIdCompletion = new ReviewResultVb(rsb.getString("emailIdCompletion"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEmailIdCompletion(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEmailIdCompletion());
		lResult.add(lemailIdCompletion);
		
		ReviewResultVb lemailIdFailed = new ReviewResultVb(rsb.getString("emailIdFailed"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEmailIdFailed(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEmailIdFailed());
		lResult.add(lemailIdFailed);
		
		String ASDValuePend=pendingCollection.get(0).getAdfStartDay();//ADFStartTimePending
		String ASDValue=approvedCollection.get(0).getAdfStartDay();//ADFStartTimeApproved
		ReviewResultVb lADFStartTime = new ReviewResultVb(rsb.getString("ADFStartTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":ASDValuePend+" ("+(pendingCollection.get(0).getAdfstarttime() == null ? "" : pendingCollection.get(0).getAdfstarttime())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":ASDValue+" ("+(approvedCollection.get(0).getAdfstarttime() == null ? "" : approvedCollection.get(0).getAdfstarttime())+")");
		lResult.add(lADFStartTime);

		String AEDValuePend=pendingCollection.get(0).getAdfEndDay();//ADFEndTimePending
		String AEDValue=approvedCollection.get(0).getAdfEndDay();//ADFEndTimeApproved
		ReviewResultVb lADFEndTime = new ReviewResultVb(rsb.getString("ADFEndTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":AEDValuePend+" ("+(pendingCollection.get(0).getAdfendtime() == null ? "" : pendingCollection.get(0).getAdfendtime())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":AEDValue+" ("+(approvedCollection.get(0).getAdfendtime() == null ? "" : approvedCollection.get(0).getAdfendtime())+")");
		lResult.add(lADFEndTime);

		ReviewResultVb lCbemailIds = new ReviewResultVb(rsb.getString("cbEmailIds"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCbEmailIds(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCbEmailIds());
		lResult.add(lCbemailIds);
		
		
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
	protected void setVerifReqDeleteType(DataAcquisitionsAlertControlVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ADF_ACQUISITION_CONTROL");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public DataAcquisitionsAlertControlDao getDataAcquisitionsAlertControlDao() {
		return dataAcquisitionsAlertControlDao;
	}
	public void setDataAcquisitionsAlertControlDao(DataAcquisitionsAlertControlDao dataAcquisitionsAlertControlDao) {
		this.dataAcquisitionsAlertControlDao = dataAcquisitionsAlertControlDao;
	}
	@Override
	protected void setAtNtValues(DataAcquisitionsAlertControlVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAcquControlstatusnt(1);
		vObject.setProcessFrequencyat(1077);
		vObject.setAcquisitionProcessTypeAT(1079);
	}
	@Override
	protected AbstractDao<DataAcquisitionsAlertControlVb> getScreenDao() {
		return dataAcquisitionsAlertControlDao;
	}
}