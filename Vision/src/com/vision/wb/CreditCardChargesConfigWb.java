package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.CreditCardChargesConfigDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.CreditCardChargesConfigVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class CreditCardChargesConfigWb extends AbstractWorkerBean<CreditCardChargesConfigVb>  {
	
	private CreditCardChargesConfigDao creditCardChargesConfigDao;
	public CreditCardChargesConfigDao getCreditCardChargesConfigDao() {
		return creditCardChargesConfigDao;
	}

	public void setCreditCardChargesConfigDao(
			CreditCardChargesConfigDao creditCardChargesConfigDao) {
		this.creditCardChargesConfigDao = creditCardChargesConfigDao;
	}

	@Override
	protected AbstractDao<CreditCardChargesConfigVb> getScreenDao() {
		return creditCardChargesConfigDao;
	}

	@Override
	protected void setAtNtValues(CreditCardChargesConfigVb vObject) {
		vObject.setCreditCardChagesStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		
	}

	@Override
	protected void setVerifReqDeleteType(CreditCardChargesConfigVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CR_CARD_CHARGES_CONFIG");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);//Status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);//Record Indicator
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CR_CARD_CHARGES_CONFIG"); // Vision Tables
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CreditCardChargesConfigVb> approvedCollection, List<CreditCardChargesConfigVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		
		//for String
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBooks = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBooks);
		ReviewResultVb lProductCode = new ReviewResultVb(rsb.getString("productCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductCode());
		lResult.add(lProductCode);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lStandardJoiningFee = new ReviewResultVb(rsb.getString("standardJoiningFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStandardJoiningFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStandardJoiningFee());
		lResult.add(lStandardJoiningFee);
		ReviewResultVb lStandardAnnualFee = new ReviewResultVb(rsb.getString("standardAnnualFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStandardAnnualFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStandardAnnualFee());
		lResult.add(lStandardAnnualFee);
		ReviewResultVb lStandardAddCardJoiningFee = new ReviewResultVb(rsb.getString("standardAddCardJoiningFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStandardAddCardJoiningFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStandardAddCardJoiningFee());
		lResult.add(lStandardAddCardJoiningFee);
		ReviewResultVb lStandardAddCardAnnualFee = new ReviewResultVb(rsb.getString("standardAddCardAnnualFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStandardAddCardAnnualFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStandardAddCardAnnualFee());
		lResult.add(lStandardAddCardAnnualFee);
		ReviewResultVb lFinanceCharges = new ReviewResultVb(rsb.getString("financeCharges"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFinanceCharges(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFinanceCharges());
		lResult.add(lFinanceCharges);
		ReviewResultVb lCashWithdrawalFee = new ReviewResultVb(rsb.getString("cashWithdrawalFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCashWithdrawalFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCashWithdrawalFee());
		lResult.add(lCashWithdrawalFee);
		ReviewResultVb lCashPaymentFee = new ReviewResultVb(rsb.getString("cashPaymentFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCashPaymentFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCashPaymentFee());
		lResult.add(lCashPaymentFee);
		ReviewResultVb lCardReplacementFee = new ReviewResultVb(rsb.getString("cardReplacementFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCardReplacementFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCardReplacementFee());
		lResult.add(lCardReplacementFee);
		ReviewResultVb lDuplicateStatementFee = new ReviewResultVb(rsb.getString("duplicateStatementFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDuplicateStatementFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDuplicateStatementFee());
		lResult.add(lDuplicateStatementFee);
		ReviewResultVb lEmergencyCardReplacementFee = new ReviewResultVb(rsb.getString("emergencyCardReplacementFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEmergencyCardReplacementFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEmergencyCardReplacementFee());
		lResult.add(lEmergencyCardReplacementFee);
		ReviewResultVb lLatePaymentFee = new ReviewResultVb(rsb.getString("latePaymentFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLatePaymentFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLatePaymentFee());
		lResult.add(lLatePaymentFee);
		ReviewResultVb lOverLimitPenalityFee = new ReviewResultVb(rsb.getString("overLimitPenalityFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOverLimitPenalityFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOverLimitPenalityFee());
		lResult.add(lOverLimitPenalityFee);
		ReviewResultVb lChargeSlipRetrievalFee = new ReviewResultVb(rsb.getString("chargeSlipRetrievalFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChargeSlipRetrievalFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChargeSlipRetrievalFee());
		lResult.add(lChargeSlipRetrievalFee);
		ReviewResultVb lChequeReturnFee = new ReviewResultVb(rsb.getString("chequeReturnFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChequeReturnFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChequeReturnFee());
		lResult.add(lChequeReturnFee);
		ReviewResultVb lForeignCurrencyTransFee = new ReviewResultVb(rsb.getString("foreignCurrencyTransFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getForeignCurrencyTransFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getForeignCurrencyTransFee());
		lResult.add(lForeignCurrencyTransFee);
		ReviewResultVb lMobileAlertTransFee = new ReviewResultVb(rsb.getString("mobileAlertTransFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMobileAlertTransFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMobileAlertTransFee());
		lResult.add(lMobileAlertTransFee);
		ReviewResultVb lHotlistingChargesFee = new ReviewResultVb(rsb.getString("hotlistingChargesFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getHotlistingChargesFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getHotlistingChargesFee());
		lResult.add(lHotlistingChargesFee);
		ReviewResultVb lBalanceEquireChargesFee = new ReviewResultVb(rsb.getString("balanceEquireChargesFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBalanceEquireChargesFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBalanceEquireChargesFee());
		lResult.add(lBalanceEquireChargesFee);
		//for AT & NT
		ReviewResultVb lCreditCardChagesStatus = new ReviewResultVb(rsb.getString("creditCardChagesStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getCreditCardChagesStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCreditCardChagesStatus() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getCreditCardChagesStatus()));
		lResult.add(lCreditCardChagesStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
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

}
