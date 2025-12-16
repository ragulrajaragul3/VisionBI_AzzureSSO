package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.CurrencyPairingsDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.CurrencyPairingsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class CurrencyPairingsWb extends AbstractDynaWorkerBean<CurrencyPairingsVb>{
	private CurrencyPairingsDao currencyPairingsDao;
	public static Logger logger = Logger.getLogger(CurrencyPairingsWb.class);
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CURRENCY_PAIRINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CurrencyPairingsVb> approvedCollection, List<CurrencyPairingsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lForeignCcy = new ReviewResultVb(rsb.getString("foreignCcy"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getForeignCcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getForeignCcy());
		lResult.add(lForeignCcy);
		ReviewResultVb lLocalCcy = new ReviewResultVb(rsb.getString("localCcy"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLocalCcy(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLocalCcy());
		lResult.add(lLocalCcy);
		ReviewResultVb lEffectiveDate = new ReviewResultVb(rsb.getString("effectiveDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEffectiveDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEffectiveDate());
		lResult.add(lEffectiveDate);
		ReviewResultVb lCcyConversion = new ReviewResultVb(rsb.getString("ccyConversion"),"0".equalsIgnoreCase(pendingCollection.get(0).getCcyConversion())?"Multiply":"Divide",
				("0".equalsIgnoreCase(approvedCollection.get(0).getCcyConversion())?"Multiply":"Divide"));
		lResult.add(lCcyConversion);		
		ReviewResultVb lQuotation = new ReviewResultVb(rsb.getString("quotation"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getQuotation()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getQuotation()));
		lResult.add(lQuotation);
		ReviewResultVb lCcyPairStatus = new ReviewResultVb(rsb.getString("ccyPairStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getCcyPairStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getCcyPairStatus()));
		lResult.add(lCcyPairStatus);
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
	protected void setAtNtValues(CurrencyPairingsVb vObject) {
		vObject.setCcyPairStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}

	@Override
	protected void setVerifReqDeleteType(CurrencyPairingsVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CURRENCY_PAIRINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}

	@Override
	protected AbstractDao<CurrencyPairingsVb> getScreenDao() {
		return currencyPairingsDao;
	}
	
	public CurrencyPairingsDao getCurrencyPairingsDao() {
		return currencyPairingsDao;
	}
	public void setCurrencyPairingsDao(CurrencyPairingsDao currencyPairingsDao) {
		this.currencyPairingsDao = currencyPairingsDao;
	}
}
