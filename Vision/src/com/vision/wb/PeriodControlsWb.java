/**
 * 
 */
package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.PeriodControlsDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.PeriodControlsVb;
import com.vision.vb.ReviewResultVb;

/**
 * @author Kiran-Kumar.Karra
 *
 */
public class PeriodControlsWb extends AbstractWorkerBean<PeriodControlsVb>{
	
	private PeriodControlsDao periodControlsDao;
	public static Logger logger = Logger.getLogger(PeriodControlsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("PERIOD_CONTROLS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<PeriodControlsVb> approvedCollection, List<PeriodControlsVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		if(pendingCollection != null) 
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lYear = new ReviewResultVb(rsb.getString("year"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear() == -1?"":String.valueOf(pendingCollection.get(0).getYear()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear() == -1?"":String.valueOf(approvedCollection.get(0).getYear()));
		lResult.add(lYear);
		ReviewResultVb lMonth = new ReviewResultVb(rsb.getString("month"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMonth() == -1?"":String.valueOf(pendingCollection.get(0).getMonth()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMonth() == -1?"":String.valueOf(approvedCollection.get(0).getMonth()));
		lResult.add(lMonth);
		ReviewResultVb lGlobalTaxRate = new ReviewResultVb(rsb.getString("GlobalTaxRate"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlobalTaxRate(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlobalTaxRate());
		lResult.add(lGlobalTaxRate);
		ReviewResultVb lNoOfDays = new ReviewResultVb(rsb.getString("NoOfDays"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNoOfDays() == -1?"":String.valueOf(pendingCollection.get(0).getNoOfDays()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNoOfDays() == -1?"":String.valueOf(approvedCollection.get(0).getNoOfDays()));
		lResult.add(lNoOfDays);
		ReviewResultVb lCapitalPoolRate = new ReviewResultVb(rsb.getString("CapitalPoolRate"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCapitalPoolRate(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCapitalPoolRate());
		lResult.add(lCapitalPoolRate);
		ReviewResultVb lReportingDate = new ReviewResultVb(rsb.getString("ReportingDate"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReportingDate(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReportingDate());
		lResult.add(lReportingDate);
		ReviewResultVb lPcRate1 = new ReviewResultVb(rsb.getString("pcRate1"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPcRate1(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPcRate1());
		lResult.add(lPcRate1);   
		ReviewResultVb lPcRate2 = new ReviewResultVb(rsb.getString("pcRate2"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPcRate2(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPcRate2());
		lResult.add(lPcRate2); 
		ReviewResultVb lPcRate3 = new ReviewResultVb(rsb.getString("pcRate3"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPcRate3(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPcRate3());
		lResult.add(lPcRate3); 
		ReviewResultVb lPcField4 = new ReviewResultVb(rsb.getString("pcField4"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPcField4(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPcField4());
		lResult.add(lPcField4); 
		ReviewResultVb lPcField5 = new ReviewResultVb(rsb.getString("pcField5"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPcField5(),
			(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPcField5());
		lResult.add(lPcField5); 
		ReviewResultVb lPCStatus = new ReviewResultVb(rsb.getString("pcStatus"),
			(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getPcStatus()),
			(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getPcStatus()));
		lResult.add(lPCStatus);   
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
	@Override
	protected void setVerifReqDeleteType(PeriodControlsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("PERIOD_CONTROLS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	public PeriodControlsDao getPeriodControlsDao() {
		return periodControlsDao;
	}
	public void setPeriodControlsDao(PeriodControlsDao periodControlsDao) {
		this.periodControlsDao = periodControlsDao;
	}
	@Override
	protected void setAtNtValues(PeriodControlsVb vObject){
		vObject.setPcStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	protected AbstractDao<PeriodControlsVb> getScreenDao() {
		return periodControlsDao;
	}
	@Override
	protected void doFormateData(PeriodControlsVb vObject){
		if(ValidationUtil.isValid(vObject.getGlobalTaxRate())){
			vObject.setGlobalTaxRate(vObject.getGlobalTaxRate().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getCapitalPoolRate())){
			vObject.setCapitalPoolRate(vObject.getCapitalPoolRate().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getPcRate1())){
			vObject.setPcRate1(vObject.getPcRate1().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getPcRate2())){
			vObject.setPcRate2(vObject.getPcRate2().replaceAll(",", ""));
		}
		if(ValidationUtil.isValid(vObject.getPcRate3())){
			vObject.setPcRate3(vObject.getPcRate3().replaceAll(",", ""));
		}
	}
}