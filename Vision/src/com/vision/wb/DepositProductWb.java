package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.DepositProductDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.DepositProductVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class DepositProductWb extends AbstractWorkerBean<DepositProductVb> {
	private DepositProductDao depositProductDao;
	public DepositProductDao getDepositProductDao() {
		return depositProductDao;
	}

	public void setDepositProductDao(DepositProductDao depositProductDao) {
		this.depositProductDao = depositProductDao;
	}

	@Override
	protected AbstractDao<DepositProductVb> getScreenDao() {
		return depositProductDao;
	}
	
	@Override
	protected void doFormateData(DepositProductVb vObject) {
		if(ValidationUtil.isValid(vObject.getMinInterestRate()))
			vObject.setMinInterestRate(vObject.getMinInterestRate().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getMaxInterestRate()))
			vObject.setMaxInterestRate(vObject.getMaxInterestRate().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getInterestSpread()))
			vObject.setInterestSpread(vObject.getInterestSpread().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getMinDepositAmount()))
			vObject.setMinDepositAmount(vObject.getMinDepositAmount().replaceAll(",", ""));
		if(ValidationUtil.isValid(vObject.getMaxDepositAmount()))
			vObject.setMaxDepositAmount(vObject.getMaxDepositAmount().replaceAll(",", ""));
		if("-1".equalsIgnoreCase(vObject.getMinDepositTerm())){
			vObject.setMinDepositTerm("");
		}
		if("-1".equalsIgnoreCase(vObject.getMaxDepositTerm())){
			vObject.setMaxDepositTerm("");
		}
	}

	@Override
	protected void setVerifReqDeleteType(DepositProductVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("DEPOSIT_PRODUCT");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}
	
	@Override
	protected void setAtNtValues(DepositProductVb vObject) {
		vObject.setInterestBasisNt(6);
		vObject.setForwardBackwardKeyAt(605);
		vObject.setBaseDateAt(606);
		vObject.setInterestPaymentFrequencyAt(351);
		vObject.setDepositProductStatusNt(1);
		vObject.setRecordIndicatorNt(7);		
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
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351);//IP Frequency
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);//Record Indicator
			arrListLocal.add(collTemp);			
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("DEPOSIT_PRODUCT"); // Vision Tables
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<DepositProductVb> approvedCollection, List<DepositProductVb> pendingCollection) {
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
		ReviewResultVb lInterestbasis = new ReviewResultVb(rsb.getString("interestbasis"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getInterestBasis()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestBasis() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getInterestBasis()));
		lResult.add(lInterestbasis);
		ReviewResultVb lInterestType = new ReviewResultVb(rsb.getString("interestType"),"FX".equalsIgnoreCase(pendingCollection.get(0).getInterestType())?rsb.getString("fixed"):rsb.getString("float"),
				("FX".equalsIgnoreCase(approvedCollection.get(0).getInterestType())?rsb.getString("fixed"):rsb.getString("float")));
		lResult.add(lInterestType);		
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
		ReviewResultVb lMinDepositAmount = new ReviewResultVb(rsb.getString("minDepositAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinDepositAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinDepositAmount());
		lResult.add(lMinDepositAmount);
		ReviewResultVb lMaxDepositAmount = new ReviewResultVb(rsb.getString("maxDepositAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxDepositAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxDepositAmount());
		lResult.add(lMaxDepositAmount);
		ReviewResultVb lMinDepositTerm = new ReviewResultVb(rsb.getString("minDepositTerm"),(pendingCollection == null || pendingCollection.isEmpty())?"":("D".equalsIgnoreCase(pendingCollection.get(0).getMinDepositTerm())?rsb.getString("days"):("M".equalsIgnoreCase(pendingCollection.get(0).getMinDepositTerm())?rsb.getString("months"):rsb.getString("years")) ),
				(approvedCollection == null || approvedCollection.isEmpty())?"":("D".equalsIgnoreCase(approvedCollection.get(0).getMinDepositTerm())?rsb.getString("days"):("M".equalsIgnoreCase(approvedCollection.get(0).getMinDepositTerm())?rsb.getString("months"):rsb.getString("years")) ));
		lResult.add(lMinDepositTerm);		
		ReviewResultVb lMinDepositTermValue = new ReviewResultVb(rsb.getString("minDepositTermValue"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinDepositTermValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinDepositTermValue());
		lResult.add(lMinDepositTermValue);
		ReviewResultVb lMaxDepositTerm = new ReviewResultVb(rsb.getString("minDepositTerm"),(pendingCollection == null || pendingCollection.isEmpty())?"":("D".equalsIgnoreCase(pendingCollection.get(0).getMaxDepositTerm())?rsb.getString("days"):("M".equalsIgnoreCase(pendingCollection.get(0).getMaxDepositTerm())?rsb.getString("months"):rsb.getString("years")) ),
				(approvedCollection == null || approvedCollection.isEmpty())?"":("D".equalsIgnoreCase(approvedCollection.get(0).getMaxDepositTerm())?rsb.getString("days"):("M".equalsIgnoreCase(approvedCollection.get(0).getMaxDepositTerm())?rsb.getString("months"):rsb.getString("years")) ));
		lResult.add(lMaxDepositTerm);
		ReviewResultVb lMaxDepositTermValue = new ReviewResultVb(rsb.getString("maxDepositTermValue"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxDepositTermValue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxDepositTermValue());
		lResult.add(lMaxDepositTermValue);
		ReviewResultVb lRollover = new ReviewResultVb(rsb.getString("rollOver"),"Y".equalsIgnoreCase(pendingCollection.get(0).getRollOver())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getRollOver())?"Yes":"No"));
		lResult.add(lRollover);
		ReviewResultVb lPartialWithdrawal = new ReviewResultVb(rsb.getString("partialWithdrawal"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPartialWithdrawal())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getPartialWithdrawal())?"Yes":"No"));
		lResult.add(lPartialWithdrawal);
		ReviewResultVb lPenaltyEarlyClosure = new ReviewResultVb(rsb.getString("penaltyEarlyClosure"),"Y".equalsIgnoreCase(pendingCollection.get(0).getPenaltyEarlyClosure())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getPenaltyEarlyClosure())?"Yes":"No"));
		lResult.add(lPenaltyEarlyClosure);
		ReviewResultVb lPenaltyChargeId = new ReviewResultVb(rsb.getString("penaltyChargeId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPenaltyChargeId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPenaltyChargeId());
		lResult.add(lPenaltyChargeId);
		
		ReviewResultVb lForwardBackwardKey = new ReviewResultVb(rsb.getString("forwardBackwardKey"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), pendingCollection.get(0).getForwardBackwardKey()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getForwardBackwardKey() == "-1"?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(2), approvedCollection.get(0).getForwardBackwardKey()));
		lResult.add(lForwardBackwardKey);
		ReviewResultVb lBaseDate = new ReviewResultVb(rsb.getString("baseDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), pendingCollection.get(0).getBaseDate()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBaseDate() == "-1"?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), approvedCollection.get(0).getBaseDate()));
		lResult.add(lBaseDate);
		ReviewResultVb lInterestPaymentFrequency = new ReviewResultVb(rsb.getString("interestPaymentFrequency"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4), pendingCollection.get(0).getInterestPaymentFrequency()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestPaymentFrequency() == "-1"?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(4), approvedCollection.get(0).getInterestPaymentFrequency()));
		lResult.add(lInterestPaymentFrequency);
		ReviewResultVb lDepositProductStatus = new ReviewResultVb(rsb.getString("depositProductStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getDepositProductStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDepositProductStatus() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getDepositProductStatus()));
		lResult.add(lDepositProductStatus);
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
