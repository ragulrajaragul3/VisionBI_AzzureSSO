
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.DataAcquTimeslotsDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.DataAcquTimeslotsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;


public class DataAcquTimeslotsWb extends AbstractWorkerBean<DataAcquTimeslotsVb>{
    private final String CBD="CBD";	
    private final String ADF_ACQUISITION_TIMESLOT = "ADF_ACQUISITION_TIMESLOT";
    
	private DataAcquTimeslotsDao dataAcquTimeslotsDao;
	public static Logger logger = Logger.getLogger(DataAcquTimeslotsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1074);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1077);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1079);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete(ADF_ACQUISITION_TIMESLOT);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<DataAcquTimeslotsVb> approvedCollection, List<DataAcquTimeslotsVb> pendingCollection) {
		ResourceBundle rsb=CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		
		ReviewResultVb lcategorytype = new ReviewResultVb(rsb.getString("businessCategory"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getCategorytype()),
						(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getCategorytype()));
		lResult.add(lcategorytype);
		
		ReviewResultVb lprocessFrequency = new ReviewResultVb(rsb.getString("processFrequency"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),pendingCollection.get(0).getFrequencyprocess()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(3),approvedCollection.get(0).getFrequencyprocess()));
		lResult.add(lprocessFrequency);
		
		ReviewResultVb lProcesType = new ReviewResultVb(rsb.getString("acquisitionProcessType"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getFrequencyprocess()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getFrequencyprocess()));
		lResult.add(lProcesType);
		
		String Time2Pend=pendingCollection.get(0).getAdfStartDay();
		String Time2Value=pendingCollection.get(0).getAdfStartDay();
		ReviewResultVb lADFStartTime = new ReviewResultVb(rsb.getString("ADFStartTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time2Pend+" ("+(pendingCollection.get(0).getAdfstarttime() == null ? "" : pendingCollection.get(0).getAdfstarttime())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time2Value+" ("+( approvedCollection.get(0).getAdfstarttime() == null ? "" : approvedCollection.get(0).getAdfstarttime())+")");
		lResult.add(lADFStartTime);


		String AEDValuePend=pendingCollection.get(0).getAdfEndDay();
		String AEDValue=pendingCollection.get(0).getAdfEndDay();
		ReviewResultVb lADFEndTime = new ReviewResultVb(rsb.getString("ADFEndTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":AEDValuePend+" ("+(pendingCollection.get(0).getAdfendtime() == null ? "" : pendingCollection.get(0).getAdfendtime())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":AEDValue+" ("+( approvedCollection.get(0).getAdfendtime() == null ? "" : approvedCollection.get(0).getAdfendtime())+")");
		lResult.add(lADFEndTime);
		
		String Time1Pend = pendingCollection.get(0).getTimeslotDay1();
		String Time1Value = approvedCollection.get(0).getTimeslotDay1();
		
		ReviewResultVb lTimeSlotL1 = new ReviewResultVb(rsb.getString("timeSlotL1"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time1Pend+" ("+(pendingCollection.get(0).getTimeSlotL1() == null ? "" : pendingCollection.get(0).getTimeSlotL1())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time1Value+" ("+ (approvedCollection.get(0).getTimeSlotL1() == null ? "" : approvedCollection.get(0).getTimeSlotL1())+")");
		lResult.add(lTimeSlotL1);
		
		Time2Pend=pendingCollection.get(0).getTimeslotDay2();
		Time2Value=pendingCollection.get(0).getTimeslotDay2();
		ReviewResultVb lTimeSlotL2 = new ReviewResultVb(rsb.getString("timeSlotL2"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time2Pend+" ("+(pendingCollection.get(0).getTimeSlotL2() == null ? "" : pendingCollection.get(0).getTimeSlotL2())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time2Value+" ("+( approvedCollection.get(0).getTimeSlotL2() == null ? "" : approvedCollection.get(0).getTimeSlotL2())+")");
		lResult.add(lTimeSlotL2);		
		
		String Time3Pend=pendingCollection.get(0).getTimeslotDay3();
		String Time3Value=approvedCollection.get(0).getTimeslotDay3();
		ReviewResultVb lTimeSlotL3 = new ReviewResultVb(rsb.getString("timeSlotL3"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time3Pend+" ("+(pendingCollection.get(0).getTimeSlotL3() == null ? "" : pendingCollection.get(0).getTimeSlotL3())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time3Value+" ("+(approvedCollection.get(0).getTimeSlotL3() == null ? "" : approvedCollection.get(0).getTimeSlotL3())+")");
		lResult.add(lTimeSlotL3);

		String Time4Pend=pendingCollection.get(0).getAutoAuthorizationDay();
		String Time4Value=approvedCollection.get(0).getAutoAuthorizationDay();
		ReviewResultVb lautoAuthorizationTime = new ReviewResultVb(rsb.getString("autoAuthTime"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":Time4Pend+" ("+(pendingCollection.get(0).getAutoAuthorizationTime() == null ? "" : pendingCollection.get(0).getAutoAuthorizationTime())+")",
				(approvedCollection == null || approvedCollection.isEmpty())?"":Time4Value+" ("+(approvedCollection.get(0).getAutoAuthorizationTime() == null ? "" : approvedCollection.get(0).getAutoAuthorizationTime())+")");
		lResult.add(lautoAuthorizationTime);		

		ReviewResultVb lstatus = new ReviewResultVb(rsb.getString("status"),
				(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAcqutimeslotstatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAcqutimeslotstatus()));
		lResult.add(lstatus);
		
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
	protected void setVerifReqDeleteType(DataAcquTimeslotsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete(ADF_ACQUISITION_TIMESLOT);
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public DataAcquTimeslotsDao getDataAcquTimeslotsDao() {
		return dataAcquTimeslotsDao;
	}
	public void setDataAcquTimeslotsDao(DataAcquTimeslotsDao dataAcquTimeslotsDao) {
		this.dataAcquTimeslotsDao = dataAcquTimeslotsDao;
	}
	@Override
	protected void setAtNtValues(DataAcquTimeslotsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setAcqutimeslotstatus(0);
		vObject.setAcqutimeslotstatusnt(1);
	}
	@Override
	protected AbstractDao<DataAcquTimeslotsVb> getScreenDao() {
		return dataAcquTimeslotsDao;
	}
}