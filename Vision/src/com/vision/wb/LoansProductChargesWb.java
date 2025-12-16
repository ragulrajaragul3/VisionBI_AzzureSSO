package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.LoansProductChargesDao;
import com.vision.util.CommonUtils;
import com.vision.vb.CommonVb;
import com.vision.vb.LoansProductChargesVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class LoansProductChargesWb extends AbstractWorkerBean<LoansProductChargesVb>{
	
	private LoansProductChargesDao loansProductChargesDao;
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("LOANS_PRODUCT_CHARGES");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected AbstractDao<LoansProductChargesVb> getScreenDao(){
		return loansProductChargesDao;
	}

	@Override
	protected void setAtNtValues(LoansProductChargesVb vObject) {
		vObject.setLoanProdChagesStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setInterestBasisNt(6);
	}

	@Override
	protected void setVerifReqDeleteType(LoansProductChargesVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("LOANS_PRODUCT_CHARGES");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	
	public LoansProductChargesDao getLoansProductChargesDao(){
		return loansProductChargesDao;
	}
	
	public void setLoansProductChargesDao(LoansProductChargesDao loansProductChargesDao){
		this.loansProductChargesDao = loansProductChargesDao;
	}
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<LoansProductChargesVb> approvedCollection, List<LoansProductChargesVb> pendingCollection) {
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
		ReviewResultVb lInterestbasis = new ReviewResultVb(rsb.getString("interestbasis"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getInterestBasis()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestBasis() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getInterestBasis()));
		lResult.add(lInterestbasis);
		ReviewResultVb lStandardJoiningFee = new ReviewResultVb(rsb.getString("outstandingBalanceType"),(pendingCollection == null || pendingCollection.isEmpty())?"":Integer.parseInt(pendingCollection.get(0).getOutstandingBalanceType())==1?rsb.getString("daily"):rsb.getString("monthly"),
				(approvedCollection == null || approvedCollection.isEmpty())?"":Integer.parseInt(approvedCollection.get(0).getOutstandingBalanceType())==1?rsb.getString("daily"):rsb.getString("monthly"));
		lResult.add(lStandardJoiningFee);
		String intTypePend =pendingCollection.get(0).getInterestType();
		String pendLabel = rsb.getString("fixed");
		String intTypeAppr =approvedCollection.get(0).getInterestType();
		String apprLabel = rsb.getString("fixed");		
		if("FL".equalsIgnoreCase(intTypePend)){
			pendLabel = rsb.getString("float");
		}else if("BT".equalsIgnoreCase(intTypePend)){
			pendLabel = rsb.getString("both");
		}
		if("FL".equalsIgnoreCase(intTypeAppr)){
			apprLabel = rsb.getString("float");
		}else if("BT".equalsIgnoreCase(intTypeAppr)){
			apprLabel = rsb.getString("both");
		}		
		ReviewResultVb lInterestType = new ReviewResultVb(rsb.getString("interestType"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendLabel,
				(approvedCollection == null || approvedCollection.isEmpty())?"":apprLabel);		
		lResult.add(lInterestType);		
		ReviewResultVb lStandardAnnualFee = new ReviewResultVb(rsb.getString("rateOfInterestFloat"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFlRateOfInterest(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFlRateOfInterest());
		lResult.add(lStandardAnnualFee);
		ReviewResultVb lStandardAddCardJoiningFee = new ReviewResultVb(rsb.getString("rateOfInterestFixed"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFxRateOfInterest(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFxRateOfInterest());
		lResult.add(lStandardAddCardJoiningFee);
		ReviewResultVb lStandardAddCardAnnualFee = new ReviewResultVb(rsb.getString("loanProcessingFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLoanProcessingFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLoanProcessingFee());
		lResult.add(lStandardAddCardAnnualFee);
		ReviewResultVb lFinanceCharges = new ReviewResultVb(rsb.getString("chequeReturnCharges"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChequeReturnCharges(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChequeReturnCharges());
		lResult.add(lFinanceCharges);
		ReviewResultVb lCashWithdrawalFee = new ReviewResultVb(rsb.getString("lateRepaymentPenalityFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLateRePaymentPenaltyFees(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLateRePaymentPenaltyFees());
		lResult.add(lCashWithdrawalFee);
		ReviewResultVb lCashPaymentFee = new ReviewResultVb(rsb.getString("prepaymentChargesforFloatingRateLoan"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPermChargeFloatRateLoan(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPermChargeFloatRateLoan());
		lResult.add(lCashPaymentFee);
		ReviewResultVb lCardReplacementFee = new ReviewResultVb(rsb.getString("prepaymentChargesforFixedRateLoan"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPermChargeFixedRateLoan(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPermChargeFixedRateLoan());
		lResult.add(lCardReplacementFee);
		ReviewResultVb lDuplicateStatementFee = new ReviewResultVb(rsb.getString("loanCancellationReBooking"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLoanCancellationCharge(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLoanCancellationCharge());
		lResult.add(lDuplicateStatementFee);
		ReviewResultVb lEmergencyCardReplacementFee = new ReviewResultVb(rsb.getString("foreclosureCharges"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getForceClosureCharge(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getForceClosureCharge());
		lResult.add(lEmergencyCardReplacementFee);
		ReviewResultVb lLatePaymentFee = new ReviewResultVb(rsb.getString("chequeInstrumentSwapFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChequeSwapFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChequeSwapFee());
		lResult.add(lLatePaymentFee);
		ReviewResultVb lOverLimitPenalityFee = new ReviewResultVb(rsb.getString("duplicateStatementFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDupStatementFees(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDupStatementFees());
		lResult.add(lOverLimitPenalityFee);
		ReviewResultVb lChargeSlipRetrievalFee = new ReviewResultVb(rsb.getString("duplicateInterstestCertificateFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDupInterestCertificateFees(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDupInterestCertificateFees());
		lResult.add(lChargeSlipRetrievalFee);
		ReviewResultVb lChequeReturnFee = new ReviewResultVb(rsb.getString("duplicateAmortizationScheduleFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDupAmortizeScheduleFees(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDupAmortizeScheduleFees());
		lResult.add(lChequeReturnFee);
		ReviewResultVb lForeignCurrencyTransFee = new ReviewResultVb(rsb.getString("photocopyofTitledocumentsIssuanceFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDocumentissuanceFees(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDocumentissuanceFees());
		lResult.add(lForeignCurrencyTransFee);
		ReviewResultVb lMobileAlertTransFee = new ReviewResultVb(rsb.getString("customerRequestforCopiesofdocumentsFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCustReqDocumentFees(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCustReqDocumentFees());
		lResult.add(lMobileAlertTransFee);
		ReviewResultVb lHotlistingChargesFee = new ReviewResultVb(rsb.getString("noDueCertificate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNoDueCerificate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNoDueCerificate());
		lResult.add(lHotlistingChargesFee);
		ReviewResultVb lBalanceEquireChargesFee = new ReviewResultVb(rsb.getString("issuanceofCreditReport"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIssuanceOfCreditRep(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIssuanceOfCreditRep());
		lResult.add(lBalanceEquireChargesFee);
		ReviewResultVb lCreditCardChagesStatus = new ReviewResultVb(rsb.getString("loanProductChargesStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getLoanProdChagesStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLoanProdChagesStatus() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getLoanProdChagesStatus()));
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