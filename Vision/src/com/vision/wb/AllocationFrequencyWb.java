package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.AllocationFrequencyDao;
import com.vision.util.CommonUtils;
import com.vision.vb.AllocationFrequencyVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AllocationFrequencyWb extends AbstractDynaWorkerBean<AllocationFrequencyVb>{
	private AllocationFrequencyDao allocationFrequencyDao;
	public static Logger logger = Logger.getLogger(AllocationFrequencyWb.class);
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351);
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_FREQUENCY");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AllocationFrequencyVb> approvedCollection, List<AllocationFrequencyVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
        ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
        ReviewResultVb lAllocationFrequency = new ReviewResultVb(rsb.getString("allocationFrequency"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),pendingCollection.get(0).getAllocationFrequency()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2),approvedCollection.get(0).getAllocationFrequency()));
        lResult.add(lAllocationFrequency);
        ReviewResultVb lBusinessTaxRate = new ReviewResultVb(rsb.getString("reportingMonth"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportingMonth(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportingMonth());
        lResult.add(lBusinessTaxRate);
        ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),pendingCollection.get(0).getDataSource()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3),approvedCollection.get(0).getDataSource()));
        lResult.add(lDataSource);
        ReviewResultVb lStartMonth = new ReviewResultVb(rsb.getString("startMonth"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStartMonth(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStartMonth());
        lResult.add(lStartMonth);
        ReviewResultVb lEndMonth = new ReviewResultVb(rsb.getString("endMonth"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEndMonth(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEndMonth());
        lResult.add(lEndMonth);
        ReviewResultVb lBalanceSign = new ReviewResultVb(rsb.getString("balanceSign"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBalanceSign(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBalanceSign());
        lResult.add(lBalanceSign);
        ReviewResultVb lAllocationFreqStatusStatus = new ReviewResultVb(rsb.getString("allocationFreqStatus"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getAllocationFreqStatus()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getAllocationFreqStatus()));
        lResult.add(lAllocationFreqStatusStatus);   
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
	public AllocationFrequencyDao getAllocationFrequencyDao() {
		return allocationFrequencyDao;
	}
	public void setAllocationFrequencyDao(
			AllocationFrequencyDao allocationFrequencyDao) {
		this.allocationFrequencyDao = allocationFrequencyDao;
	}
	@Override
	protected AbstractDao<AllocationFrequencyVb> getScreenDao() {
		return allocationFrequencyDao;
	}
	@Override
	protected void setAtNtValues(AllocationFrequencyVb vObject) {
		vObject.setDataSourceAt(10);
		vObject.setAllocationFrequencyAt(351);
		vObject.setAllocationFreqStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected void setVerifReqDeleteType(AllocationFrequencyVb object) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ALLOCATION_FREQUENCY");
		object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}	
}
