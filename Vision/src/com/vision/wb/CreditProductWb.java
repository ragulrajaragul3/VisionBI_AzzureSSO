package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.CreditProductDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.CreditProductVb;
import com.vision.vb.DepositProductVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;


public class CreditProductWb extends AbstractWorkerBean<CreditProductVb> {
	
	private CreditProductDao creditProductDao;
	

	public CreditProductDao getCreditProductDao() {
		return creditProductDao;
	}

	public void setCreditProductDao(CreditProductDao creditProductDao) {
		this.creditProductDao = creditProductDao;
	}

	@Override
	protected AbstractDao<CreditProductVb> getScreenDao() {
		// TODO Auto-generated method stub
		return creditProductDao;
	}
	
	@Override
	protected void doFormateData(CreditProductVb vObject) {
		if(ValidationUtil.isValid(vObject.getMinInterestRate()))
			vObject.setMinInterestRate(vObject.getMinInterestRate().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getMaxInterestRate()))
			vObject.setMaxInterestRate(vObject.getMaxInterestRate().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getInterestSpread()))
			vObject.setInterestSpread(vObject.getInterestSpread().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getMinCreditAmount()))
			vObject.setMinCreditAmount(vObject.getMinCreditAmount().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getMaxCreditAmount()))
			vObject.setMaxCreditAmount(vObject.getMaxCreditAmount().replaceAll(",", ""));		
	}

	@Override
	protected void setAtNtValues(CreditProductVb vObject) {
		vObject.setInterestBasisNt(6);
		vObject.setForwardBackwardKeyAt(605);
		vObject.setBaseDateAt(606);
		vObject.setRepaymentFrequencyAt(351);
		vObject.setCreditProductStatusNt(1);
		vObject.setRecordIndicatorNt(7);		
	}

	@Override
	protected void setVerifReqDeleteType(CreditProductVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("CREDIT_PRODUCT");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);//Status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6);//Interest Basis
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(605);//Forward Backward Key
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(606);//Base Date
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351);//R Frequency
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);//Record Indicator
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("CREDIT_PRODUCT"); // Vision Tables
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<CreditProductVb> approvedCollection, List<CreditProductVb> pendingCollection) {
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
		ReviewResultVb lInterestRateChargeId = new ReviewResultVb(rsb.getString("interestRateChargeId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestRateChargeId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestRateChargeId());
		lResult.add(lInterestRateChargeId);
		ReviewResultVb lTaxInterestChargeId = new ReviewResultVb(rsb.getString("taxInterestChargeId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTaxInterestChargeId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTaxInterestChargeId());
		lResult.add(lTaxInterestChargeId);
		ReviewResultVb lInterestSpread = new ReviewResultVb(rsb.getString("interestSpread"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInterestSpread(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestSpread());
		lResult.add(lInterestSpread);
		ReviewResultVb lMinInterestRate = new ReviewResultVb(rsb.getString("minInterestRate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinInterestRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinInterestRate());
		lResult.add(lMinInterestRate);
		ReviewResultVb lMaxInterestRate = new ReviewResultVb(rsb.getString("maxInterestRate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxInterestRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxInterestRate());
		lResult.add(lMaxInterestRate);
		ReviewResultVb lMinCreditAmount = new ReviewResultVb(rsb.getString("minCreditAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinCreditAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinCreditAmount());
		lResult.add(lMinCreditAmount);
		ReviewResultVb lMaxCreditAmount = new ReviewResultVb(rsb.getString("maxCreditAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxCreditAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxCreditAmount());
		lResult.add(lMaxCreditAmount);
		ReviewResultVb lMinDepositTermValue = new ReviewResultVb(rsb.getString("minDepositTermValue"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinDepositTermValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinDepositTermValue());
		lResult.add(lMinDepositTermValue);
		ReviewResultVb lMinDepositTerm = new ReviewResultVb(rsb.getString("minDepositTerm"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinDepositTerm(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinDepositTerm());
		lResult.add(lMinDepositTerm);
		ReviewResultVb lMaxDepositTermValue = new ReviewResultVb(rsb.getString("maxDepositTermValue"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxDepositTermValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxDepositTermValue());
		lResult.add(lMaxDepositTermValue);
		ReviewResultVb lMaxDepositTerm = new ReviewResultVb(rsb.getString("maxDepositTerm"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxDepositTerm(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxDepositTerm());
		lResult.add(lMaxDepositTerm);
		ReviewResultVb lPenaltyEarlyClosure = new ReviewResultVb(rsb.getString("penaltyEarlyClosure"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPenaltyEarlyClosure())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getPenaltyEarlyClosure())?"Yes":"No"));
		lResult.add(lPenaltyEarlyClosure);
		ReviewResultVb lPenaltyChargeId = new ReviewResultVb(rsb.getString("penaltyChargeId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPenaltyChargeId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPenaltyChargeId());
		lResult.add(lPenaltyChargeId);
		
		//for AT & NT
		ReviewResultVb lInterestbasis = new ReviewResultVb(rsb.getString("interestbasis"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getInterestBasis()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestBasis() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getInterestBasis()));
		lResult.add(lInterestbasis);
		ReviewResultVb lForwardBackwardKey = new ReviewResultVb(rsb.getString("forwardBackwardKey"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), pendingCollection.get(0).getForwardBackwardKey()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getForwardBackwardKey() == "-1"?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), approvedCollection.get(0).getForwardBackwardKey()));
		lResult.add(lForwardBackwardKey);
		ReviewResultVb lBaseDate = new ReviewResultVb(rsb.getString("baseDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), pendingCollection.get(0).getBaseDate()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBaseDate() == "-1"?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), approvedCollection.get(0).getBaseDate()));
		lResult.add(lBaseDate);
		ReviewResultVb lRepaymentFrequency = new ReviewResultVb(rsb.getString("repaymentFrequency"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4), pendingCollection.get(0).getRepaymentFrequency()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRepaymentFrequency() == "-1"?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4), approvedCollection.get(0).getRepaymentFrequency()));
		lResult.add(lRepaymentFrequency);
		
		//for multiple radio buttons(>2)
		String interestTypeAppr = approvedCollection.get(0).getInterestType();
		String interestTypePend = pendingCollection.get(0).getInterestType();
		String apprLabel = rsb.getString("fixed");
		String pendLabel = rsb.getString("fixed");
		if("FL".equalsIgnoreCase(interestTypeAppr)){
			apprLabel = rsb.getString("float");
		}else if("PR".equalsIgnoreCase(interestTypeAppr)){
			apprLabel = rsb.getString("periodic");
		}else{
			apprLabel = rsb.getString("fixed");
		}
		if("FL".equalsIgnoreCase(interestTypePend)){
			pendLabel = rsb.getString("float");
		}else if("PR".equalsIgnoreCase(interestTypePend)){
			pendLabel = rsb.getString("periodic");
		}else{
			pendLabel = rsb.getString("fixed");
		}
		//for radio button
		ReviewResultVb lInterestType = new ReviewResultVb(rsb.getString("interestType"),pendLabel,
				(apprLabel));
		lResult.add(lInterestType);
		ReviewResultVb lCreditProductStatus = new ReviewResultVb(rsb.getString("creditProductStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getCreditProductStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCreditProductStatus() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getCreditProductStatus()));
		lResult.add(lCreditProductStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(5), approvedCollection.get(0).getRecordIndicator()));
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
