package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.LegalVehicleRatesDao;
import com.vision.dao.PeriodControlsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.LegalVehicleRatesVb;
import com.vision.vb.ReviewResultVb;
public class LegalVehicleRatesWb extends AbstractDynaWorkerBean<LegalVehicleRatesVb>{
	private LegalVehicleRatesDao legalVehicleRatesDao;
	private PeriodControlsDao periodControlsDao; 
	public static Logger logger = Logger.getLogger(LegalVehicleRatesWb.class);
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LEGAL_VEHICLE_RATES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<LegalVehicleRatesVb> approvedCollection, List<LegalVehicleRatesVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
        ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
        ReviewResultVb lLegalVehicle = new ReviewResultVb(rsb.getString("legalVehicle"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLegalVehicle(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLegalVehicle());
        lResult.add(lLegalVehicle);
        ReviewResultVb lDataSource = new ReviewResultVb(rsb.getString("dataSource"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),pendingCollection.get(0).getDataSource()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(2),approvedCollection.get(0).getDataSource()));
        lResult.add(lDataSource);
        ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());        
        lResult.add(lYear);
        ReviewResultVb lMonth = new ReviewResultVb(rsb.getString("month"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMonth(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMonth());
        lResult.add(lMonth);
        ReviewResultVb lBusinessTaxRate = new ReviewResultVb(rsb.getString("businessTaxRate"),
        		(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBusinessTaxRate(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBusinessTaxRate());
        lResult.add(lBusinessTaxRate);
        ReviewResultVb lFxRate = new ReviewResultVb(rsb.getString("fxRate"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFxRate(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFxRate());
        lResult.add(lFxRate);
        ReviewResultVb lRate1 = new ReviewResultVb(rsb.getString("rate1"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRate1(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRate1());
        lResult.add(lRate1);
        ReviewResultVb lRate2 = new ReviewResultVb(rsb.getString("rate2"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRate1(),
                (approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRate1());
        lResult.add(lRate2);   
        ReviewResultVb lLvRateStatus = new ReviewResultVb(rsb.getString("LVRateStatus"),
    			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getLvRateStatus()),
                (approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getLvRateStatus()));
        lResult.add(lLvRateStatus);   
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
		public LegalVehicleRatesDao getLegalVehicleRatesDao() {
			return legalVehicleRatesDao;
		}
		public void setLegalVehicleRatesDao(LegalVehicleRatesDao legalVehicleRatesDao) {
			this.legalVehicleRatesDao = legalVehicleRatesDao;
		}
		@Override
		protected AbstractDao<LegalVehicleRatesVb> getScreenDao() {
			return legalVehicleRatesDao;
		}
		@Override
		protected void setAtNtValues(LegalVehicleRatesVb vObject) {
			vObject.setDataSourceAt(10);
			vObject.setLvRateStatusNt(1);
			vObject.setRecordIndicatorNt(7);			
		}
		@Override
		protected void setVerifReqDeleteType(LegalVehicleRatesVb object) {
			ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LEGAL_VEHICLE_RATES");
			object.setStaticDelete(lCommVbList.get(0).isStaticDelete());
			object.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		}
		public PeriodControlsDao getPeriodControlsDao() {
			return periodControlsDao;
		}
		public void setPeriodControlsDao(PeriodControlsDao periodControlsDao) {
			this.periodControlsDao = periodControlsDao;
		}
		@Override
		protected void doSetDesctiptionsAfterQuery(LegalVehicleRatesVb vObject){
			List<LegalVehicleRatesVb> lResult = getLegalVehicleRatesDao().getLegalVehicleRatesDesc(vObject);
			if(lResult != null && !lResult.isEmpty()){
				vObject.setLvDescription(lResult.get(0).getLvDescription());
			}
		}
}
