package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import com.vision.dao.AbstractDao;
import com.vision.dao.AccountsProductDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountsProductVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;

public class AccountsProductWb extends AbstractWorkerBean<AccountsProductVb> {

	private AccountsProductDao accountsProductDao;

	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);//Status
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);// Record Indicator
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(6);// Interest Basis
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(214);// Balance Type
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(213);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351);
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNTS_PRODUCT"); // Vision Tables
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	@Override
	protected AbstractDao<AccountsProductVb> getScreenDao() {
		// TODO Auto-generated method stub
		return accountsProductDao;
	}
	@Override
	protected void doFormateData(AccountsProductVb vObject) {
		if(ValidationUtil.isValid(vObject.getAverageBalances()) && "-1".equalsIgnoreCase(vObject.getAverageBalances()))
			vObject.setAverageBalances("");
		
		if(ValidationUtil.isValid(vObject.getAverageBalancesFee()))
			vObject.setAverageBalancesFee(vObject.getAverageBalancesFee().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getAccountsService()) && "-1".equalsIgnoreCase(vObject.getAccountsService()))
			vObject.setAccountsService("");
		
		if(ValidationUtil.isValid(vObject.getAccountsServiceFee()))
			vObject.setAccountsServiceFee(vObject.getAccountsServiceFee().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getFreeCheckBookPeriod()) && "-1".equalsIgnoreCase(vObject.getFreeCheckBookPeriod()))
			vObject.setFreeCheckBookPeriod("");
		
		if(vObject.getFreeCheckBookLeaves()==-1)
			vObject.setFreeCheckBookLeaves(0);
		
		if(ValidationUtil.isValid(vObject.getIssuePrimaryCard()))
			vObject.setIssuePrimaryCard(vObject.getIssuePrimaryCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getIssueJoinCard()))
			vObject.setIssueJoinCard(vObject.getIssueJoinCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getIssueMyDesignCard()))
			vObject.setIssueMyDesignCard(vObject.getIssueMyDesignCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getIssueChipPinEnableCard()))
			vObject.setIssueChipPinEnableCard(vObject.getIssueChipPinEnableCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getCardAnuualPrimaryCard()))
			vObject.setCardAnuualPrimaryCard(vObject.getCardAnuualPrimaryCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getCardAnnualJoinCard()))
			vObject.setCardAnnualJoinCard(vObject.getCardAnnualJoinCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getAccountCloserCharge()))
			vObject.setAccountCloserCharge(vObject.getAccountCloserCharge().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getOtpIssue()))
			vObject.setOtpIssue(vObject.getOtpIssue().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getOurBankAtm()))
			vObject.setOurBankAtm(vObject.getOurBankAtm().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getOtherBankAtm()))
			vObject.setOtherBankAtm(vObject.getOtherBankAtm().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getCashWithdrawalCountry()))
			vObject.setCashWithdrawalCountry(vObject.getCashWithdrawalCountry().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getCashWithdrawalIntnl()))
			vObject.setCashWithdrawalIntnl(vObject.getCashWithdrawalIntnl().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getBalanceEnquiryCountry()))
			vObject.setBalanceEnquiryCountry(vObject.getBalanceEnquiryCountry().replaceAll(",", ""));	
		
		if(ValidationUtil.isValid(vObject.getBalanceEnquiryIntnl()))
			vObject.setBalanceEnquiryIntnl(vObject.getBalanceEnquiryIntnl().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getCcmIntnlDebitCardTrans()))
			vObject.setCcmIntnlDebitCardTrans(vObject.getCcmIntnlDebitCardTrans().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getOutwardCheque()))
			vObject.setOutwardCheque(vObject.getOutwardCheque().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getInwardCheque()))
			vObject.setInwardCheque(vObject.getInwardCheque().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getEcsDebit()))
			vObject.setEcsDebit(vObject.getEcsDebit().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getNoOfTransaction()))
			vObject.setNoOfTransaction(vObject.getNoOfTransaction().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getTransactionAmount()))
			vObject.setTransactionAmount(vObject.getTransactionAmount().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getFeesOnCashTransaction()))
			vObject.setFeesOnCashTransaction(vObject.getFeesOnCashTransaction().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getMaxAMount()))
			vObject.setMaxAMount(vObject.getMaxAMount().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getChequeCollections()))
			vObject.setChequeCollections(vObject.getChequeCollections().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getRtgsFundTransfers()))
			vObject.setRtgsFundTransfers(vObject.getRtgsFundTransfers().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getNeftFundTransfers()))
			vObject.setNeftFundTransfers(vObject.getNeftFundTransfers().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getReplacePrimaryCard()))
			vObject.setReplacePrimaryCard(vObject.getReplacePrimaryCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getReplaceJoinCard()))
			vObject.setReplaceJoinCard(vObject.getReplaceJoinCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getReplaceMyDesignCard()))
			vObject.setReplaceMyDesignCard(vObject.getReplaceMyDesignCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getReplaceChipPinEnableCard()))
			vObject.setReplaceChipPinEnableCard(vObject.getReplaceChipPinEnableCard().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getReplaceOTPDevice()))
			vObject.setReplaceOTPDevice(vObject.getReplaceOTPDevice().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getDuplicatePin()))
			vObject.setDuplicatePin(vObject.getDuplicatePin().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getDuplicatePassbook()))
			vObject.setDuplicatePassbook(vObject.getDuplicatePassbook().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getDuplicateStatement()))
			vObject.setDuplicateStatement(vObject.getDuplicateStatement().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getStopPaymentCheque()))
			vObject.setStopPaymentCheque(vObject.getStopPaymentCheque().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getStopPaymentEcs()))
			vObject.setStopPaymentEcs(vObject.getStopPaymentEcs().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getDdCancelation()))
			vObject.setDdCancelation(vObject.getDdCancelation().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getDdRevalidatin()))
			vObject.setDdRevalidatin(vObject.getDdRevalidatin().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getDdDuplicate()))
			vObject.setDdDuplicate(vObject.getDdDuplicate().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getAdditonalChequeBook()) && "-1".equalsIgnoreCase(vObject.getAdditonalChequeBook()))
			vObject.setAdditonalChequeBook("");
		
		if(vObject.getAdditonalChqBookLeaves()==-1)
			vObject.setAdditonalChqBookLeaves(0);
		
		if(ValidationUtil.isValid(vObject.getValueAddedSMSAlert()) && "-1".equalsIgnoreCase(vObject.getValueAddedSMSAlert()))
			vObject.setValueAddedSMSAlert("");
		
		if(ValidationUtil.isValid(vObject.getValueAddedSMSAlertFee()))
			vObject.setValueAddedSMSAlertFee(vObject.getValueAddedSMSAlertFee().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getBalanceCerificate()))
			vObject.setBalanceCerificate(vObject.getBalanceCerificate().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getAddressConfirmation()))
			vObject.setAddressConfirmation(vObject.getAddressConfirmation().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getSingatureVerifications()))
			vObject.setSingatureVerifications(vObject.getSingatureVerifications().replaceAll(",", ""));
		
		if(ValidationUtil.isValid(vObject.getPhotoAttestation()))
			vObject.setPhotoAttestation(vObject.getPhotoAttestation().replaceAll(",", ""));			
			
	}

	@Override
	protected void setAtNtValues(AccountsProductVb vObject) {
		vObject.setAccountsProductStatusNt(1);
		vObject.setRecordIndicatorNt(7);
		vObject.setInterestBasisNt(6);
		vObject.setBalTypeNt(214);
		vObject.setFreeCheckBookLeavesNt(213);
		vObject.setAdditonalChqBookLeavesNt(213);
	}

	@Override
	protected void setVerifReqDeleteType(AccountsProductVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("ACCOUNTS_PRODUCT");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());		
	}
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<AccountsProductVb> approvedCollection, List<AccountsProductVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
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
		ReviewResultVb lTaxInterestRate = new ReviewResultVb(rsb.getString("taxInterestRate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTaxInterestRate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTaxInterestRate());
		lResult.add(lTaxInterestRate);
		ReviewResultVb lMinStartDate = new ReviewResultVb(rsb.getString("minStartDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMinStartDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMinStartDate());
		lResult.add(lMinStartDate);
		ReviewResultVb lMaxEndDate = new ReviewResultVb(rsb.getString("maxEndDate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxEndDate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxEndDate());
		lResult.add(lMaxEndDate);
		ReviewResultVb lOpenMonth = new ReviewResultVb(rsb.getString("openMonth"),"Y".equalsIgnoreCase(pendingCollection.get(0).getOpenMonth())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getOpenMonth())?"Yes":"No"));
		lResult.add(lOpenMonth);
		ReviewResultVb lCloseMonth = new ReviewResultVb(rsb.getString("closeMonth"),"Y".equalsIgnoreCase(pendingCollection.get(0).getCloseMonth())?"Yes":"No",
				("Y".equalsIgnoreCase(approvedCollection.get(0).getCloseMonth())?"Yes":"No"));
		lResult.add(lCloseMonth);
		ReviewResultVb lInterestbasis = new ReviewResultVb(rsb.getString("interestbasis"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getInterestBasis()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInterestBasis() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getInterestBasis()));
		lResult.add(lInterestbasis);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBalType() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3), approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lAccountProductStatus = new ReviewResultVb(rsb.getString("accountProductStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getAccountsProductStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountsProductStatus() == -1?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getAccountsProductStatus()));
		lResult.add(lAccountProductStatus);
		//for radio button
		ReviewResultVb lInterestType = new ReviewResultVb(rsb.getString("interestType"),"FX".equalsIgnoreCase(pendingCollection.get(0).getInterestType())?rsb.getString("fixed"):rsb.getString("float"),
				("FX".equalsIgnoreCase(approvedCollection.get(0).getInterestType())?rsb.getString("fixed"):rsb.getString("float")));
		lResult.add(lInterestType);
		
		ReviewResultVb lLable1 = new ReviewResultVb(rsb.getString("averageBalance"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAverageBalances(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAverageBalances());
		lResult.add(lLable1);
		
		ReviewResultVb lLable2 = new ReviewResultVb(rsb.getString("averageBalanceFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAverageBalances(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAverageBalances());
		lResult.add(lLable2);

		ReviewResultVb lLable4 = new ReviewResultVb(rsb.getString("accountService"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountsService(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountsService());
		lResult.add(lLable4);

		ReviewResultVb lLable5 = new ReviewResultVb(rsb.getString("accountServiceFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountsServiceFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountsServiceFee());
		lResult.add(lLable5);

		ReviewResultVb lLable6 = new ReviewResultVb(rsb.getString("freeChequeBookPeiod"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFreeCheckBookPeriod(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFreeCheckBookPeriod());
		lResult.add(lLable6);
	
		ReviewResultVb lLable7 = new ReviewResultVb(rsb.getString("freeChequeBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getFreeCheckBookLeaves(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getFreeCheckBookLeaves());
		lResult.add(lLable7);
	
		ReviewResultVb lLable8 = new ReviewResultVb(rsb.getString("pimaryCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIssuePrimaryCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIssuePrimaryCard());
		lResult.add(lLable8);

		ReviewResultVb lLable9 = new ReviewResultVb(rsb.getString("jointCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIssueJoinCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIssueJoinCard());
		lResult.add(lLable9);
	
		ReviewResultVb lLable10 = new ReviewResultVb(rsb.getString("myDesignCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIssueMyDesignCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIssueMyDesignCard());
		lResult.add(lLable10);
		
		ReviewResultVb lLable11 = new ReviewResultVb(rsb.getString("chipAndPINEnableCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getIssueChipPinEnableCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getIssueChipPinEnableCard());
		lResult.add(lLable11);
	
		ReviewResultVb lLable12 = new ReviewResultVb(rsb.getString("annual")+" "+rsb.getString("pimaryCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCardAnuualPrimaryCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCardAnuualPrimaryCard());
		lResult.add(lLable12);
	
		ReviewResultVb lLable13 = new ReviewResultVb(rsb.getString("annual")+" "+rsb.getString("pimaryCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCardAnnualJoinCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCardAnnualJoinCard());
		lResult.add(lLable13);
	
		ReviewResultVb lLable14 = new ReviewResultVb(rsb.getString("accountCloserCharges"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountCloserCharge(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountCloserCharge());
		lResult.add(lLable14);
	
		ReviewResultVb lLable15 = new ReviewResultVb(rsb.getString("otpIssuance"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOtpIssue(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOtpIssue());
		lResult.add(lLable15);
	
		ReviewResultVb lLable16 = new ReviewResultVb(rsb.getString("ourBankATM"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOurBankAtm(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOurBankAtm());
		lResult.add(lLable16);
	
		ReviewResultVb lLable17 = new ReviewResultVb(rsb.getString("otherBankATM"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOtherBankAtm(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOtherBankAtm());
		lResult.add(lLable17);
	
		ReviewResultVb lLable18 = new ReviewResultVb(rsb.getString("withInCountry"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCashWithdrawalCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCashWithdrawalCountry());
		lResult.add(lLable18);
	
		ReviewResultVb lLable19 = new ReviewResultVb(rsb.getString("internaltional"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCashWithdrawalIntnl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCashWithdrawalIntnl());
		lResult.add(lLable19);
	
		ReviewResultVb lLable20 = new ReviewResultVb(rsb.getString("balanceEnquiry")+" "+rsb.getString("withInCountry"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBalanceEnquiryCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBalanceEnquiryCountry());
		lResult.add(lLable20);
	
		ReviewResultVb lLable21 = new ReviewResultVb(rsb.getString("balanceEnquiry")+" "+rsb.getString("internaltional"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBalanceEnquiryIntnl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBalanceEnquiryIntnl());
		lResult.add(lLable21);

		ReviewResultVb lLable22 = new ReviewResultVb(rsb.getString("crossCurrencyMarkupOnInternationalDebitCardTransaction"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCcmIntnlDebitCardTrans(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCcmIntnlDebitCardTrans());
		lResult.add(lLable22);

		ReviewResultVb lLable23 = new ReviewResultVb(rsb.getString("outWardCheque"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOutwardCheque(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOutwardCheque());
		lResult.add(lLable23);
	
		ReviewResultVb lLable24 = new ReviewResultVb(rsb.getString("inWardCheque"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getInwardCheque(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getInwardCheque());
		lResult.add(lLable24);
	
		ReviewResultVb lLable25 = new ReviewResultVb(rsb.getString("ecsDebit"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getEcsDebit(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getEcsDebit());
		lResult.add(lLable25);
	
		ReviewResultVb lLable26 = new ReviewResultVb(rsb.getString("noOfTransaction"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNoOfTransaction(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNoOfTransaction());
		lResult.add(lLable26);
	
		ReviewResultVb lLable27 = new ReviewResultVb(rsb.getString("transactionAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getTransactionAmount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getTransactionAmount());
		lResult.add(lLable27);
	
		ReviewResultVb lLable28 = new ReviewResultVb(rsb.getString("feesOnCashTransaction"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFeesOnCashTransaction(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFeesOnCashTransaction());
		lResult.add(lLable28);
	
		ReviewResultVb lLable29 = new ReviewResultVb(rsb.getString("maxAmount"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaxAMount(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaxAMount());
		lResult.add(lLable29);
	
		ReviewResultVb lLable30 = new ReviewResultVb(rsb.getString("chequeCollectionFees"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getChequeCollections(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getChequeCollections());
		lResult.add(lLable30);
	
		ReviewResultVb lLable31 = new ReviewResultVb(rsb.getString("fundTransferFeesRTGS"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getRtgsFundTransfers(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getRtgsFundTransfers());
		lResult.add(lLable31);
	
		ReviewResultVb lLable32 = new ReviewResultVb(rsb.getString("fundTransferFeesNEFT"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNeftFundTransfers(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNeftFundTransfers());
		lResult.add(lLable32);
	
		ReviewResultVb lLable33 = new ReviewResultVb(rsb.getString("replacement")+" "+rsb.getString("pimaryCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReplacePrimaryCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReplacePrimaryCard());
		lResult.add(lLable33);
	
		ReviewResultVb lLable34 = new ReviewResultVb(rsb.getString("replacement")+" "+rsb.getString("jointCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReplaceJoinCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReplaceJoinCard());
		lResult.add(lLable34);
	
		ReviewResultVb lLable35 = new ReviewResultVb(rsb.getString("replacement")+" "+rsb.getString("myDesignCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReplaceMyDesignCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReplaceMyDesignCard());
		lResult.add(lLable35);
	
		ReviewResultVb lLable36 = new ReviewResultVb(rsb.getString("replacement")+" "+rsb.getString("chipAndPINEnableCard"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReplaceChipPinEnableCard(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReplaceChipPinEnableCard());
		lResult.add(lLable36);
	
		ReviewResultVb lLable37 = new ReviewResultVb(rsb.getString("replacement")+" "+rsb.getString("otpDevice"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getReplaceOTPDevice(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getReplaceOTPDevice());
		lResult.add(lLable37);
	
		ReviewResultVb lLable38 = new ReviewResultVb(rsb.getString("duplicate")+" "+rsb.getString("pin"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDuplicatePin(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDuplicatePin());
		lResult.add(lLable38);
	
		ReviewResultVb lLable39 = new ReviewResultVb(rsb.getString("duplicate")+" "+rsb.getString("passBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDuplicatePassbook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDuplicatePassbook());
		lResult.add(lLable39);
	
		ReviewResultVb lLable40 = new ReviewResultVb(rsb.getString("duplicate")+" "+rsb.getString("statement"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDuplicateStatement(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDuplicateStatement());
		lResult.add(lLable40);
	
		ReviewResultVb lLable41 = new ReviewResultVb(rsb.getString("cheque"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStopPaymentCheque(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStopPaymentCheque());
		lResult.add(lLable41);
	
		ReviewResultVb lLable42 = new ReviewResultVb(rsb.getString("ecs"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getStopPaymentEcs(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getStopPaymentEcs());
		lResult.add(lLable42);
	
		ReviewResultVb lLable433 = new ReviewResultVb(rsb.getString("ddIssuance"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDdIssuance(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDdIssuance());
		lResult.add(lLable433);
		
		ReviewResultVb lLable43 = new ReviewResultVb(rsb.getString("cancellation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDdCancelation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDdCancelation());
		lResult.add(lLable43);
	
		ReviewResultVb lLable44 = new ReviewResultVb(rsb.getString("revalidation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDdRevalidatin(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDdRevalidatin());
		lResult.add(lLable44);
	
		ReviewResultVb lLable45 = new ReviewResultVb(rsb.getString("duplicate"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDdDuplicate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDdDuplicate());
		lResult.add(lLable45);
	
		ReviewResultVb lLable46 = new ReviewResultVb(rsb.getString("additationalChequeBookFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAdditonalChequeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAdditonalChequeBook());
		lResult.add(lLable46);
	
		ReviewResultVb lLable47 = new ReviewResultVb(rsb.getString("chequeBookLeaves"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getAdditonalChqBookLeaves(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getAdditonalChqBookLeaves());
		lResult.add(lLable47);
	
		ReviewResultVb lLable48 = new ReviewResultVb(rsb.getString("valueAddedSMSAlert"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getValueAddedSMSAlert(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getValueAddedSMSAlert());
		lResult.add(lLable48);
	
		ReviewResultVb lLable49 = new ReviewResultVb(rsb.getString("valueAddedSMSAlertFee"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getValueAddedSMSAlertFee(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getValueAddedSMSAlertFee());
		lResult.add(lLable49);
	
		ReviewResultVb lLable50 = new ReviewResultVb(rsb.getString("balanceCertificate"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getBalanceCerificate(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getBalanceCerificate());
		lResult.add(lLable50);
	
		ReviewResultVb lLable51 = new ReviewResultVb(rsb.getString("addressConfirmation"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getAddressConfirmation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getAddressConfirmation());
		lResult.add(lLable51);
	
		ReviewResultVb lLable52 = new ReviewResultVb(rsb.getString("signatureVerification"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getSingatureVerifications(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getSingatureVerifications());
		lResult.add(lLable52);
	
		ReviewResultVb lLable53 = new ReviewResultVb(rsb.getString("photoAttestation"),(pendingCollection == null || pendingCollection.isEmpty())?"":""+pendingCollection.get(0).getPhotoAttestation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":""+approvedCollection.get(0).getPhotoAttestation());
		lResult.add(lLable53);
		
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
	public AccountsProductDao getAccountsProductDao() {
		return accountsProductDao;
	}

	public void setAccountsProductDao(AccountsProductDao accountsProductDao) {
		this.accountsProductDao = accountsProductDao;
	}
}
