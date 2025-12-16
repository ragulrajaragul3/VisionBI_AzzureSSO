package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountsProductVb;

public class AccountsProductDao extends AbstractDao<AccountsProductVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				
				AccountsProductVb accountsProductVb = new AccountsProductVb();
				accountsProductVb.setCountry(rs.getString("COUNTRY"));
				accountsProductVb.setLeBook(rs.getString("LE_BOOK"));
				accountsProductVb.setProductCode(rs.getString("PRODUCT_CODE"));
				accountsProductVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				accountsProductVb.setCurrency(rs.getString("CURRENCY"));
				accountsProductVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				accountsProductVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				accountsProductVb.setInterestType(rs.getString("INTEREST_TYPE"));
				if(rs.getString("INTEREST_RATE_CHARGE_ID")!=null)
					accountsProductVb.setInterestRateChargeId(rs.getString("INTEREST_RATE_CHARGE_ID"));
				if(rs.getString("TAX_INTEREST_RATE")!=null)
					accountsProductVb.setTaxInterestRate(rs.getString("TAX_INTEREST_RATE"));
				accountsProductVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				accountsProductVb.setBalType(rs.getInt("BAL_TYPE"));
				accountsProductVb.setMinStartDate(rs.getString("MIN_START_DATE"));
				accountsProductVb.setMaxEndDate(rs.getString("MAX_END_DATE"));
				accountsProductVb.setOpenMonth(rs.getString("OPEN_MONTH"));
				accountsProductVb.setCloseMonth(rs.getString("CLOSE_MONTH"));
				if(rs.getString("AVERAGE_BALANCES")!=null)
					accountsProductVb.setAverageBalances(rs.getString("AVERAGE_BALANCES"));
				if(rs.getString("AVERAGE_BALANCES_FEE") != null)
					accountsProductVb.setAverageBalancesFee(rs.getString("AVERAGE_BALANCES_FEE"));
				if(rs.getString("ACCOUNTS_SERVICE") != null)
					accountsProductVb.setAccountsService(rs.getString("ACCOUNTS_SERVICE"));
				if(rs.getString("ACCOUNTS_SERVICE_FEE") != null)
					accountsProductVb.setAccountsServiceFee(rs.getString("ACCOUNTS_SERVICE_FEE"));
				if(rs.getString("FREE_CHECK_BOOK_PERIOD") != null)
					accountsProductVb.setFreeCheckBookPeriod(rs.getString("FREE_CHECK_BOOK_PERIOD"));
				accountsProductVb.setFreeCheckBookLeavesNt(rs.getInt("FREE_CHECK_BOOK_LEAVES_NT"));
				accountsProductVb.setFreeCheckBookLeaves(rs.getInt("FREE_CHECK_BOOK_LEAVES"));
				if(rs.getString("ISSUE_PRIMARY_CARD") != null)
					accountsProductVb.setIssuePrimaryCard(rs.getString("ISSUE_PRIMARY_CARD"));
				if(rs.getString("ISSUE_JOIN_CARD") != null)
					accountsProductVb.setIssueJoinCard(rs.getString("ISSUE_JOIN_CARD"));
				if(rs.getString("ISSUE_MY_DESIGN_CARD") != null)
					accountsProductVb.setIssueMyDesignCard(rs.getString("ISSUE_MY_DESIGN_CARD"));
				if(rs.getString("ISSUE_CHIP_PIN_ENABLE_CARD") != null)
					accountsProductVb.setIssueChipPinEnableCard(rs.getString("ISSUE_CHIP_PIN_ENABLE_CARD"));
				if(rs.getString("CARD_ANUUAL_PRIMARY_CARD") != null)
					accountsProductVb.setCardAnuualPrimaryCard(rs.getString("CARD_ANUUAL_PRIMARY_CARD"));
				if(rs.getString("CARD_ANNUAL_JOIN_CARD") != null)
					accountsProductVb.setCardAnnualJoinCard(rs.getString("CARD_ANNUAL_JOIN_CARD"));
				if(rs.getString("ACCOUNT_CLOSER_CHARGE") != null)
					accountsProductVb.setAccountCloserCharge(rs.getString("ACCOUNT_CLOSER_CHARGE"));
				if(rs.getString("OTP_ISSUE") != null)
					accountsProductVb.setOtpIssue(rs.getString("OTP_ISSUE"));
				if(rs.getString("OUR_BANK_ATM") != null)
					accountsProductVb.setOurBankAtm(rs.getString("OUR_BANK_ATM"));
				if(rs.getString("OTHER_BANK_ATM") != null)
					accountsProductVb.setOtherBankAtm(rs.getString("OTHER_BANK_ATM"));
				if(rs.getString("CASH_WITHDRAWAL_COUNTRY") != null)
					accountsProductVb.setCashWithdrawalCountry(rs.getString("CASH_WITHDRAWAL_COUNTRY"));
				if(rs.getString("CASH_WITHDRAWAL_INTNL") != null)
					accountsProductVb.setCashWithdrawalIntnl(rs.getString("CASH_WITHDRAWAL_INTNL"));
				if(rs.getString("BALANCE_ENQUIRY_COUNTRY") != null)
					accountsProductVb.setBalanceEnquiryCountry(rs.getString("BALANCE_ENQUIRY_COUNTRY"));
				if(rs.getString("BALANCE_ENQUIRY_INTNL") != null)
					accountsProductVb.setBalanceEnquiryIntnl(rs.getString("BALANCE_ENQUIRY_INTNL"));
				if(rs.getString("CCM_INTNL_DEBIT_CARD_TRANS") != null)
					accountsProductVb.setCcmIntnlDebitCardTrans(rs.getString("CCM_INTNL_DEBIT_CARD_TRANS"));
				if(rs.getString("OUTWARD_CHEQUE") != null)
					accountsProductVb.setOutwardCheque(rs.getString("OUTWARD_CHEQUE"));
				if(rs.getString("INWARD_CHEQUE") != null)
					accountsProductVb.setInwardCheque(rs.getString("INWARD_CHEQUE"));
				if(rs.getString("ECS_DEBIT") != null)
					accountsProductVb.setEcsDebit(rs.getString("ECS_DEBIT"));
				if(rs.getString("NO_OF_TRANSACTION") != null)
					accountsProductVb.setNoOfTransaction(rs.getString("NO_OF_TRANSACTION"));
				if(rs.getString("TRANSACTION_AMOUNT") != null)
					accountsProductVb.setTransactionAmount(rs.getString("TRANSACTION_AMOUNT"));
				if(rs.getString("FEES_ON_CASH_TRANSACTION") != null)
					accountsProductVb.setFeesOnCashTransaction(rs.getString("FEES_ON_CASH_TRANSACTION"));
				if(rs.getString("MAX_AMOUNT") != null)
					accountsProductVb.setMaxAMount(rs.getString("MAX_AMOUNT"));
				if(rs.getString("CHEQUE_COLLECTION") != null)
					accountsProductVb.setChequeCollections(rs.getString("CHEQUE_COLLECTION"));
				if(rs.getString("RTGS_FUND_TRANSFER") != null)
					accountsProductVb.setRtgsFundTransfers(rs.getString("RTGS_FUND_TRANSFER"));
				if(rs.getString("NEFT_FUND_TRANSFER") != null)
					accountsProductVb.setNeftFundTransfers(rs.getString("NEFT_FUND_TRANSFER"));
				if(rs.getString("REPLACE_PRIMARY_CARD") != null)
					accountsProductVb.setReplacePrimaryCard(rs.getString("REPLACE_PRIMARY_CARD"));
				if(rs.getString("REPLACE_JOIN_CARD") != null)
					accountsProductVb.setReplaceJoinCard(rs.getString("REPLACE_JOIN_CARD"));
				if(rs.getString("REPLACE_MY_DESIGN_CARD") != null)
					accountsProductVb.setReplaceMyDesignCard(rs.getString("REPLACE_MY_DESIGN_CARD"));
				if(rs.getString("REPLACE_CHIP_PIN_ENABLE_CARD") != null)
					accountsProductVb.setReplaceChipPinEnableCard(rs.getString("REPLACE_CHIP_PIN_ENABLE_CARD"));
				if(rs.getString("REPLACE_OTP_DEVICE") != null)
					accountsProductVb.setReplaceOTPDevice(rs.getString("REPLACE_OTP_DEVICE"));
				if(rs.getString("DUPLICATE_PIN") != null)
					accountsProductVb.setDuplicatePin(rs.getString("DUPLICATE_PIN"));
				if(rs.getString("DUPLICATE_PASSBOOK") != null)
					accountsProductVb.setDuplicatePassbook(rs.getString("DUPLICATE_PASSBOOK"));
				if(rs.getString("DUPLICATE_STATEMENT") != null)
					accountsProductVb.setDuplicateStatement(rs.getString("DUPLICATE_STATEMENT"));
				if(rs.getString("STOP_PAYMENT_CHEQUE") != null)
					accountsProductVb.setStopPaymentCheque(rs.getString("STOP_PAYMENT_CHEQUE"));
				if(rs.getString("STOP_PAYMENT_ECS") != null)
					accountsProductVb.setStopPaymentEcs(rs.getString("STOP_PAYMENT_ECS"));
				if(rs.getString("DD_CANCELATION") != null)
					accountsProductVb.setDdCancelation(rs.getString("DD_CANCELATION"));
				if(rs.getString("DD_ISSUANCE") != null)
					accountsProductVb.setDdCancelation(rs.getString("DD_ISSUANCE"));
				if(rs.getString("DD_REVALIDATIN") != null)
					accountsProductVb.setDdRevalidatin(rs.getString("DD_REVALIDATIN"));
				if(rs.getString("DD_DUPLICATE") != null)
					accountsProductVb.setDdDuplicate(rs.getString("DD_DUPLICATE"));
				accountsProductVb.setAdditonalChqBookLeavesNt(rs.getInt("ADDITONAL_CHQ_BOOK_LEAVES_NT"));
				accountsProductVb.setAdditonalChqBookLeaves(rs.getInt("ADDITONAL_CHQ_BOOK_LEAVES"));
				if(rs.getString("ADDITONAL_CHQ_BOOK") != null)
					accountsProductVb.setAdditonalChequeBook(rs.getString("ADDITONAL_CHQ_BOOK"));
				if(rs.getString("VALUE_ADDED_SMS_ALERT") != null)
					accountsProductVb.setValueAddedSMSAlert(rs.getString("VALUE_ADDED_SMS_ALERT"));
				if(rs.getString("VALUE_ADDED_SMS_ALERT_FEE") != null)
					accountsProductVb.setValueAddedSMSAlertFee(rs.getString("VALUE_ADDED_SMS_ALERT_FEE"));
				if(rs.getString("BALANCE_CERIFICATE") != null)
					accountsProductVb.setBalanceCerificate(rs.getString("BALANCE_CERIFICATE"));
				if(rs.getString("ADDRESS_CONFIRMATION") != null)
					accountsProductVb.setAddressConfirmation(rs.getString("ADDRESS_CONFIRMATION"));
				if(rs.getString("ADDRESS_CONFIRMATION") != null)
					accountsProductVb.setSingatureVerifications(rs.getString("SINGATURE_VERIFICATION"));
				if(rs.getString("PHOTO_ATTESTATION") != null)
					accountsProductVb.setPhotoAttestation(rs.getString("PHOTO_ATTESTATION"));
				accountsProductVb.setAccountsProductStatusNt(rs.getInt("ACCOUNTS_PRODUCT_STATUS_NT"));
				accountsProductVb.setAccountsProductStatus(rs.getInt("ACCOUNTS_PRODUCT_STATUS"));
				accountsProductVb.setDbStatus(rs.getInt("ACCOUNTS_PRODUCT_STATUS"));
				accountsProductVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				accountsProductVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				accountsProductVb.setMaker(rs.getLong("MAKER"));
				accountsProductVb.setVerifier(rs.getLong("VERIFIER"));
				accountsProductVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				accountsProductVb.setDateCreation(rs.getString("DATE_CREATION"));
				accountsProductVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return accountsProductVb;
			}
		};
		return mapper;
	}
	public List<AccountsProductVb> getQueryPopupResults(AccountsProductVb dObj){
			Vector<Object> params = new Vector<Object>();
			StringBuffer strBufApprove = new StringBuffer("Select COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_CODE, (Select PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT_CODE) PRODUCT_CODE_DESC, TAppr.CURRENCY, "+
					"TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS, TAppr.INTEREST_TYPE, TAppr.INTEREST_RATE_CHARGE_ID, TAppr.TAX_INTEREST_RATE,"+
					"TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, Format(TAppr.MIN_START_DATE, 'dd-MM-yyyy') MIN_START_DATE , Format(TAppr.MAX_END_DATE, 'dd-MM-yyyy') MAX_END_DATE, "+
					"TAppr.OPEN_MONTH, TAppr.CLOSE_MONTH, TAppr.AVERAGE_BALANCES, TAppr.AVERAGE_BALANCES_FEE, TAppr.ACCOUNTS_SERVICE,"+
					"TAppr.ACCOUNTS_SERVICE_FEE, TAppr.FREE_CHECK_BOOK_PERIOD, TAppr.FREE_CHECK_BOOK_LEAVES_NT, TAppr.FREE_CHECK_BOOK_LEAVES, TAppr.ISSUE_PRIMARY_CARD, "+
					"TAppr.ISSUE_JOIN_CARD, TAppr.ISSUE_MY_DESIGN_CARD, TAppr.ISSUE_CHIP_PIN_ENABLE_CARD, TAppr.CARD_ANUUAL_PRIMARY_CARD, TAppr.CARD_ANNUAL_JOIN_CARD, "+
					"TAppr.ACCOUNT_CLOSER_CHARGE, TAppr.OTP_ISSUE, TAppr.OUR_BANK_ATM, TAppr.OTHER_BANK_ATM, TAppr.CASH_WITHDRAWAL_COUNTRY, TAppr.CASH_WITHDRAWAL_INTNL, "+
					"TAppr.BALANCE_ENQUIRY_COUNTRY, TAppr.BALANCE_ENQUIRY_INTNL, TAppr.CCM_INTNL_DEBIT_CARD_TRANS, TAppr.OUTWARD_CHEQUE, TAppr.INWARD_CHEQUE, TAppr.ECS_DEBIT, "+
					"TAppr.NO_OF_TRANSACTION, TAppr.TRANSACTION_AMOUNT, TAppr.FEES_ON_CASH_TRANSACTION, TAppr.MAX_AMOUNT, TAppr.CHEQUE_COLLECTION, TAppr.RTGS_FUND_TRANSFER, "+
					"TAppr.NEFT_FUND_TRANSFER, TAppr.REPLACE_PRIMARY_CARD, TAppr.REPLACE_JOIN_CARD, TAppr.REPLACE_MY_DESIGN_CARD, TAppr.REPLACE_CHIP_PIN_ENABLE_CARD, "+
					"TAppr.REPLACE_OTP_DEVICE, TAppr.DUPLICATE_PIN, TAppr.DUPLICATE_PASSBOOK, TAppr.DUPLICATE_STATEMENT, TAppr.STOP_PAYMENT_CHEQUE, TAppr.STOP_PAYMENT_ECS,"+
					"TAppr.DD_CANCELATION, TAppr.DD_ISSUANCE, TAppr.DD_REVALIDATIN, TAppr.DD_DUPLICATE, TAppr.ADDITONAL_CHQ_BOOK_LEAVES_NT, TAppr.ADDITONAL_CHQ_BOOK_LEAVES, TAppr.ADDITONAL_CHQ_BOOK, TAppr.VALUE_ADDED_SMS_ALERT,"+
					"TAppr.VALUE_ADDED_SMS_ALERT_FEE, TAppr.BALANCE_CERIFICATE, TAppr.ADDRESS_CONFIRMATION, TAppr.SINGATURE_VERIFICATION, TAppr.PHOTO_ATTESTATION, TAppr.ACCOUNTS_PRODUCT_STATUS_NT, TAppr.ACCOUNTS_PRODUCT_STATUS," +
					"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
					"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
					"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
					" From ACCOUNTS_PRODUCT TAppr ");
			String strWhereNotExists = new String( " Not Exists (Select 'X' From ACCOUNTS_PRODUCT_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY AND "
					+ " TPend.LE_BOOK = TAppr.LE_BOOK AND TPend.PRODUCT_CODE = TAppr.PRODUCT_CODE AND TPend.CURRENCY = TAppr.CURRENCY)");
			StringBuffer strBufPending = new StringBuffer("Select  COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_CODE, (Select PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT_CODE) PRODUCT_CODE_DESC, TPend.CURRENCY, "+
					"TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS, TPend.INTEREST_TYPE, TPend.INTEREST_RATE_CHARGE_ID, TPend.TAX_INTEREST_RATE,"+
					"TPend.BAL_TYPE_NT, TPend.BAL_TYPE, Format(TPend.MIN_START_DATE, 'dd-MM-yyyy') MIN_START_DATE , Format(TPend.MAX_END_DATE, 'dd-MM-yyyy') MAX_END_DATE, "+
					"TPend.OPEN_MONTH, TPend.CLOSE_MONTH, TPend.AVERAGE_BALANCES, TPend.AVERAGE_BALANCES_FEE, TPend.ACCOUNTS_SERVICE,"+
					"TPend.ACCOUNTS_SERVICE_FEE, TPend.FREE_CHECK_BOOK_PERIOD, TPend.FREE_CHECK_BOOK_LEAVES_NT, TPend.FREE_CHECK_BOOK_LEAVES, TPend.ISSUE_PRIMARY_CARD, "+
					"TPend.ISSUE_JOIN_CARD, TPend.ISSUE_MY_DESIGN_CARD, TPend.ISSUE_CHIP_PIN_ENABLE_CARD, TPend.CARD_ANUUAL_PRIMARY_CARD, TPend.CARD_ANNUAL_JOIN_CARD, "+
					"TPend.ACCOUNT_CLOSER_CHARGE, TPend.OTP_ISSUE, TPend.OUR_BANK_ATM, TPend.OTHER_BANK_ATM, TPend.CASH_WITHDRAWAL_COUNTRY, TPend.CASH_WITHDRAWAL_INTNL, "+
					"TPend.BALANCE_ENQUIRY_COUNTRY, TPend.BALANCE_ENQUIRY_INTNL, TPend.CCM_INTNL_DEBIT_CARD_TRANS, TPend.OUTWARD_CHEQUE, TPend.INWARD_CHEQUE, TPend.ECS_DEBIT, "+
					"TPend.NO_OF_TRANSACTION, TPend.TRANSACTION_AMOUNT, TPend.FEES_ON_CASH_TRANSACTION, TPend.MAX_AMOUNT, TPend.CHEQUE_COLLECTION, TPend.RTGS_FUND_TRANSFER, "+
					"TPend.NEFT_FUND_TRANSFER, TPend.REPLACE_PRIMARY_CARD, TPend.REPLACE_JOIN_CARD, TPend.REPLACE_MY_DESIGN_CARD, TPend.REPLACE_CHIP_PIN_ENABLE_CARD, "+
					"TPend.REPLACE_OTP_DEVICE, TPend.DUPLICATE_PIN, TPend.DUPLICATE_PASSBOOK, TPend.DUPLICATE_STATEMENT, TPend.STOP_PAYMENT_CHEQUE, TPend.STOP_PAYMENT_ECS,"+
					"TPend.DD_CANCELATION, TPebd.DD_ISSUANCE, TPend.DD_REVALIDATIN, TPend.DD_DUPLICATE, TPend.ADDITONAL_CHQ_BOOK_LEAVES_NT, TPend.ADDITONAL_CHQ_BOOK_LEAVES, TPend.ADDITONAL_CHQ_BOOK, TPend.VALUE_ADDED_SMS_ALERT,"+
					"TPend.VALUE_ADDED_SMS_ALERT_FEE, TPend.BALANCE_CERIFICATE, TPend.ADDRESS_CONFIRMATION, TPend.SINGATURE_VERIFICATION, TPend.PHOTO_ATTESTATION, TPend.ACCOUNTS_PRODUCT_STATUS_NT, TPend.ACCOUNTS_PRODUCT_STATUS," +
					"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
					"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
					"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
					" From ACCOUNTS_PRODUCT_PEND TPend ");
			try
			{
				
				//check if the column [COUNTRY] should be included in the query
				if (ValidationUtil.isValid(dObj.getCountry())){
					params.addElement(dObj.getCountry().toUpperCase());
					CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
				}
	
				//check if the column [LE_BOOK] should be included in the query
				if (ValidationUtil.isValid(dObj.getLeBook())){
					params.addElement(dObj.getLeBook().toUpperCase());
					CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
				}
				
				//check if the column [PRODUCT_CODE] should be included in the query
				if (ValidationUtil.isValid(dObj.getProductCode())){
					params.addElement("%" + dObj.getProductCode().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_CODE) LIKE ?", strBufApprove);
					CommonUtils.addToQuery("UPPER(TPend.PRODUCT_CODE) LIKE ?", strBufPending);
				}
				
				//check if the column [CURRENCY] should be included in the query
				if (ValidationUtil.isValid(dObj.getCurrency())){
					params.addElement(dObj.getCurrency().toUpperCase());
					CommonUtils.addToQuery("TAppr.CURRENCY = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.CURRENCY) = ?", strBufPending);
				}
				
				//check if the column [INTEREST_RATE_CHARGE_ID] should be included in the query
				if (ValidationUtil.isValid(dObj.getInterestRateChargeId())){
					params.addElement("%" + dObj.getInterestRateChargeId().toUpperCase() + "%");
					CommonUtils.addToQuery("UPPER(TAppr.INTEREST_RATE_CHARGE_ID) LIKE ?", strBufApprove);
					CommonUtils.addToQuery("UPPER(TPend.INTEREST_RATE_CHARGE_ID) LIKE ?", strBufPending);
				}
				if (dObj.getInterestBasis() != -1){
					params.addElement(dObj.getInterestBasis());
					CommonUtils.addToQuery("Appr.INTEREST_BASIS = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.INTEREST_BASIS = ?", strBufPending);
				}
				
				if (ValidationUtil.isValid(dObj.getTaxInterestRate())){
					params.addElement(dObj.getTaxInterestRate());
					CommonUtils.addToQuery("TAppr.TAX_INTEREST_RATE = TO_NUMBER(?,'90.99999')", strBufApprove);
					CommonUtils.addToQuery("TPend.TAX_INTEREST_RATE = TO_NUMBER(?,'90.99999')", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAverageBalances()) && !"-1".equalsIgnoreCase(dObj.getAverageBalances())){
					params.addElement(dObj.getAverageBalances());
					CommonUtils.addToQuery("TAppr.AVERAGE_BALANCES = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.AVERAGE_BALANCES = ?", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAverageBalancesFee()))
				{
					params.addElement(dObj.getAverageBalancesFee());
					CommonUtils.addToQuery("TAppr.AVERAGE_BALANCES_FEE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.AVERAGE_BALANCES_FEE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAccountsService()) && !"-1".equalsIgnoreCase(dObj.getAccountsService())){
					params.addElement(dObj.getAccountsService());
					CommonUtils.addToQuery("TAppr.ACCOUNTS_SERVICE = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNTS_SERVICE = ?", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAccountsServiceFee()))
				{
					params.addElement(dObj.getAccountsServiceFee());
					CommonUtils.addToQuery("TAppr.ACCOUNTS_SERVICE_FEE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNTS_SERVICE_FEE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getFreeCheckBookPeriod()) && !"-1".equalsIgnoreCase(dObj.getFreeCheckBookPeriod())){
					params.addElement(dObj.getFreeCheckBookPeriod());
					CommonUtils.addToQuery("TAppr.FREE_CHECK_BOOK_PERIOD = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.FREE_CHECK_BOOK_PERIOD = ?", strBufPending);
				}
				if (dObj.getFreeCheckBookLeaves() != -1){
					params.addElement(dObj.getFreeCheckBookLeaves());
					CommonUtils.addToQuery("TAppr.FREE_CHECK_BOOK_LEAVES = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.FREE_CHECK_BOOK_LEAVES = ?", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getIssuePrimaryCard()))
				{
					params.addElement(dObj.getIssuePrimaryCard());
					CommonUtils.addToQuery("TAppr.ISSUE_PRIMARY_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ISSUE_PRIMARY_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getIssueJoinCard()))
				{
					params.addElement(dObj.getIssueJoinCard());
					CommonUtils.addToQuery("TAppr.ISSUE_JOIN_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ISSUE_JOIN_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getIssueMyDesignCard()))
				{
					params.addElement(dObj.getIssueMyDesignCard());
					CommonUtils.addToQuery("TAppr.ISSUE_MY_DESIGN_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ISSUE_MY_DESIGN_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getIssueChipPinEnableCard()))
				{
					params.addElement(dObj.getIssueChipPinEnableCard());
					CommonUtils.addToQuery("TAppr.ISSUE_CHIP_PIN_ENABLE_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ISSUE_CHIP_PIN_ENABLE_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getCardAnuualPrimaryCard()))
				{
					params.addElement(dObj.getCardAnuualPrimaryCard());
					CommonUtils.addToQuery("TAppr.CARD_ANUUAL_PRIMARY_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.CARD_ANUUAL_PRIMARY_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getCardAnnualJoinCard()))
				{
					params.addElement(dObj.getCardAnnualJoinCard());
					CommonUtils.addToQuery("TAppr.CARD_ANNUAL_JOIN_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.CARD_ANNUAL_JOIN_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAccountCloserCharge()))
				{
					params.addElement(dObj.getAccountCloserCharge());
					CommonUtils.addToQuery("TAppr.ACCOUNT_CLOSER_CHARGE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNT_CLOSER_CHARGE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getOtpIssue()))
				{
					params.addElement(dObj.getOtpIssue());
					CommonUtils.addToQuery("TAppr.OTP_ISSUE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.OTP_ISSUE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getOurBankAtm()))
				{
					params.addElement(dObj.getOurBankAtm());
					CommonUtils.addToQuery("TAppr.OUR_BANK_ATM = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.OUR_BANK_ATM = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getOtherBankAtm()))
				{
					params.addElement(dObj.getOtherBankAtm());
					CommonUtils.addToQuery("TAppr.OTHER_BANK_ATM = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.OTHER_BANK_ATM = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getCashWithdrawalCountry()))
				{
					params.addElement(dObj.getCashWithdrawalCountry());
					CommonUtils.addToQuery("TAppr.CASH_WITHDRAWAL_COUNTRY = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.CASH_WITHDRAWAL_COUNTRY = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getCashWithdrawalIntnl()))
				{
					params.addElement(dObj.getCashWithdrawalIntnl());
					CommonUtils.addToQuery("TAppr.CASH_WITHDRAWAL_INTNL = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.CASH_WITHDRAWAL_INTNL = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getBalanceEnquiryCountry()))
				{
					params.addElement(dObj.getBalanceEnquiryCountry());
					CommonUtils.addToQuery("TAppr.BALANCE_ENQUIRY_COUNTRY = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.BALANCE_ENQUIRY_COUNTRY = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getBalanceEnquiryIntnl()))
				{
					params.addElement(dObj.getBalanceEnquiryIntnl());
					CommonUtils.addToQuery("TAppr.BALANCE_ENQUIRY_INTNL = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.BALANCE_ENQUIRY_INTNL = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getCcmIntnlDebitCardTrans()))
				{
					params.addElement(dObj.getCcmIntnlDebitCardTrans());
					CommonUtils.addToQuery("TAppr.CCM_INTNL_DEBIT_CARD_TRANS = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.CCM_INTNL_DEBIT_CARD_TRANS = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getOutwardCheque()))
				{
					params.addElement(dObj.getOutwardCheque());
					CommonUtils.addToQuery("TAppr.OUTWARD_CHEQUE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.OUTWARD_CHEQUE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getInwardCheque()))
				{
					params.addElement(dObj.getInwardCheque());
					CommonUtils.addToQuery("TAppr.INWARD_CHEQUE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.INWARD_CHEQUE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getEcsDebit()))
				{
					params.addElement(dObj.getEcsDebit());
					CommonUtils.addToQuery("TAppr.ECS_DEBIT = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ECS_DEBIT = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getNoOfTransaction()))
				{
					params.addElement(dObj.getNoOfTransaction());
					CommonUtils.addToQuery("TAppr.NO_OF_TRANSACTION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.NO_OF_TRANSACTION = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getTransactionAmount()))
				{
					params.addElement(dObj.getTransactionAmount());
					CommonUtils.addToQuery("TAppr.TRANSACTION_AMOUNT = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.TRANSACTION_AMOUNT = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getFeesOnCashTransaction()))
				{
					params.addElement(dObj.getFeesOnCashTransaction());
					CommonUtils.addToQuery("TAppr.FEES_ON_CASH_TRANSACTION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.FEES_ON_CASH_TRANSACTION = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getMaxAMount()))
				{
					params.addElement(dObj.getMaxAMount());
					CommonUtils.addToQuery("TAppr.MAX_AMOUNT = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.MAX_AMOUNT = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getChequeCollections()))
				{
					params.addElement(dObj.getChequeCollections());
					CommonUtils.addToQuery("TAppr.CHEQUE_COLLECTION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.CHEQUE_COLLECTION = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getRtgsFundTransfers()))
				{
					params.addElement(dObj.getRtgsFundTransfers());
					CommonUtils.addToQuery("TAppr.RTGS_FUND_TRANSFER = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.RTGS_FUND_TRANSFER = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getNeftFundTransfers()))
				{
					params.addElement(dObj.getNeftFundTransfers());
					CommonUtils.addToQuery("TAppr.NEFT_FUND_TRANSFER = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.NEFT_FUND_TRANSFER = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getReplacePrimaryCard()))
				{
					params.addElement(dObj.getReplacePrimaryCard());
					CommonUtils.addToQuery("TAppr.REPLACE_PRIMARY_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.REPLACE_PRIMARY_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getReplaceJoinCard()))
				{
					params.addElement(dObj.getReplaceJoinCard());
					CommonUtils.addToQuery("TAppr.REPLACE_JOIN_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.REPLACE_JOIN_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getReplaceMyDesignCard()))
				{
					params.addElement(dObj.getReplaceMyDesignCard());
					CommonUtils.addToQuery("TAppr.REPLACE_MY_DESIGN_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.REPLACE_MY_DESIGN_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getReplaceChipPinEnableCard()))
				{
					params.addElement(dObj.getReplaceChipPinEnableCard());
					CommonUtils.addToQuery("TAppr.REPLACE_CHIP_PIN_ENABLE_CARD = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.REPLACE_CHIP_PIN_ENABLE_CARD = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getReplaceOTPDevice()))
				{
					params.addElement(dObj.getReplaceOTPDevice());
					CommonUtils.addToQuery("TAppr.REPLACE_OTP_DEVICE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.REPLACE_OTP_DEVICE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDuplicatePin()))
				{
					params.addElement(dObj.getDuplicatePin());
					CommonUtils.addToQuery("TAppr.DUPLICATE_PIN = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DUPLICATE_PIN = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDuplicatePassbook()))
				{
					params.addElement(dObj.getDuplicatePassbook());
					CommonUtils.addToQuery("TAppr.DUPLICATE_PASSBOOK = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DUPLICATE_PASSBOOK = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDuplicateStatement()))
				{
					params.addElement(dObj.getDuplicateStatement());
					CommonUtils.addToQuery("TAppr.DUPLICATE_STATEMENT = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DUPLICATE_STATEMENT = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getStopPaymentCheque()))
				{
					params.addElement(dObj.getStopPaymentCheque());
					CommonUtils.addToQuery("TAppr.STOP_PAYMENT_CHEQUE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.STOP_PAYMENT_CHEQUE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getStopPaymentEcs()))
				{
					params.addElement(dObj.getStopPaymentEcs());
					CommonUtils.addToQuery("TAppr.STOP_PAYMENT_ECS = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.STOP_PAYMENT_ECS = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDdCancelation()))
				{
					params.addElement(dObj.getDdCancelation());
					CommonUtils.addToQuery("TAppr.DD_CANCELATION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DD_CANCELATION = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDdRevalidatin()))
				{
					params.addElement(dObj.getDdRevalidatin());
					CommonUtils.addToQuery("TAppr.DD_REVALIDATIN = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DD_REVALIDATIN = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDdDuplicate()))
				{
					params.addElement(dObj.getDdDuplicate());
					CommonUtils.addToQuery("TAppr.DD_DUPLICATE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DD_DUPLICATE = format( ?,'N5') ", strBufPending);
				}
				if (dObj.getAdditonalChqBookLeaves() != -1)
				{
					params.addElement(dObj.getAdditonalChqBookLeaves());
					CommonUtils.addToQuery("TAppr.ADDITONAL_CHQ_BOOK_LEAVES = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ADDITONAL_CHQ_BOOK_LEAVES = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAdditonalChequeBook()))
				{
					params.addElement(dObj.getAdditonalChequeBook());
					CommonUtils.addToQuery("TAppr.ADDITONAL_CHQ_BOOK = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ADDITONAL_CHQ_BOOK = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getValueAddedSMSAlert()) && !"-1".equalsIgnoreCase(dObj.getValueAddedSMSAlert()))
				{
					params.addElement(dObj.getValueAddedSMSAlert());
					CommonUtils.addToQuery("TAppr.VALUE_ADDED_SMS_ALERT = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.VALUE_ADDED_SMS_ALERT = ?", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getValueAddedSMSAlertFee()))
				{
					params.addElement(dObj.getValueAddedSMSAlertFee());
					CommonUtils.addToQuery("TAppr.VALUE_ADDED_SMS_ALERT_FEE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.VALUE_ADDED_SMS_ALERT_FEE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getBalanceCerificate()))
				{
					params.addElement(dObj.getBalanceCerificate());
					CommonUtils.addToQuery("TAppr.BALANCE_CERIFICATE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.BALANCE_CERIFICATE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getAddressConfirmation()))
				{
					params.addElement(dObj.getAddressConfirmation());
					CommonUtils.addToQuery("TAppr.ADDRESS_CONFIRMATION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.ADDRESS_CONFIRMATION = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getSingatureVerifications()))
				{
					params.addElement(dObj.getSingatureVerifications());
					CommonUtils.addToQuery("TAppr.SINGATURE_VERIFICATION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.SINGATURE_VERIFICATION = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getDdIssuance()))
				{
					params.addElement(dObj.getDdIssuance());
					CommonUtils.addToQuery("TAppr.DD_ISSUANCE = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.DD_ISSUANCE = format( ?,'N5') ", strBufPending);
				}
				if (ValidationUtil.isValid(dObj.getPhotoAttestation()))
				{
					params.addElement(dObj.getPhotoAttestation());
					CommonUtils.addToQuery("TAppr.PHOTO_ATTESTATION = format( ?,'N5') ", strBufApprove);
					CommonUtils.addToQuery("TPend.PHOTO_ATTESTATION = format( ?,'N5') ", strBufPending);
				}
				
				//check if the column [BAL_TYPE] should be included in the query
				if (dObj.getBalType() != -1){
					params.addElement(dObj.getBalType());
					CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
				}
				
				//check if the column [MIN_START_DATE] should be included in the query
				if (ValidationUtil.isValid(dObj.getMinStartDate()))
				{
					params.addElement(dObj.getMinStartDate());
					CommonUtils. addToQuery("TAppr.MIN_START_DATE = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.MIN_START_DATE = CONVERT(date, ?, 103) ", strBufPending);
				}
				
				//check if the column [MAX_END_DATE] should be included in the query
				if (ValidationUtil.isValid(dObj.getMaxEndDate()))
				{
					params.addElement(dObj.getMaxEndDate());
					CommonUtils. addToQuery("TAppr.MAX_END_DATE = CONVERT(date, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.MAX_END_DATE = CONVERT(date, ?, 103) ", strBufPending);
				}
				//check if the column [ACCOUNTS_PRODUCT_STATUS] should be included in the query
				if (dObj.getAccountsProductStatus() != -1){
					params.addElement(dObj.getAccountsProductStatus());
					CommonUtils.addToQuery("TAppr.ACCOUNTS_PRODUCT_STATUS = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.ACCOUNTS_PRODUCT_STATUS = ?", strBufPending);
				}
				
				
				//check if the column [RECORD_INDICATOR] should be included in the query
				if (dObj.getRecordIndicator() != -1){
					if (dObj.getRecordIndicator() > 3){
						params.addElement(new Integer(0));
						CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
						CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
					}else{
						params.addElement(new Integer(dObj.getRecordIndicator()));
						CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
						CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
					}
				}
				String orderBy=" Order By COUNTRY, CURRENCY, LE_BOOK, PRODUCT_CODE ";
				return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
				
			}catch(Exception ex){
				
				ex.printStackTrace();
				logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
				logger.error("UNION");
				logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));
	
				if (params != null)
					for(int i=0 ; i< params.size(); i++)
						logger.error("objParams[" + i + "]" + params.get(i).toString());
				return null;
	
			}
		}
	public List<AccountsProductVb> getQueryResults(AccountsProductVb dObj, int intStatus){
		setServiceDefaults();
		List<AccountsProductVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, PRODUCT_CODE, (Select PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = PRODUCT_CODE) PRODUCT_CODE_DESC, CURRENCY, "+
			"INTEREST_BASIS_NT, INTEREST_BASIS, INTEREST_TYPE, INTEREST_RATE_CHARGE_ID, TAX_INTEREST_RATE,"+
			"BAL_TYPE_NT, BAL_TYPE, Format(MIN_START_DATE, 'dd-MM-yyyy') MIN_START_DATE , Format(MAX_END_DATE, 'dd-MM-yyyy') MAX_END_DATE, "+
			"OPEN_MONTH, CLOSE_MONTH, "+
			"AVERAGE_BALANCES,"+
			"RTRIM(LTRIM(format(AVERAGE_BALANCES_FEE,'N5'))) AVERAGE_BALANCES_FEE,"+
			"ACCOUNTS_SERVICE,"+
			"RTRIM(LTRIM(format(ACCOUNTS_SERVICE_FEE,'N5'))) ACCOUNTS_SERVICE_FEE,"+
			"FREE_CHECK_BOOK_PERIOD,"+
			"FREE_CHECK_BOOK_LEAVES_NT,"+
			"FREE_CHECK_BOOK_LEAVES,"+
			"RTRIM(LTRIM(format(ISSUE_PRIMARY_CARD,'N5'))) ISSUE_PRIMARY_CARD,"+
			"RTRIM(LTRIM(format(ISSUE_JOIN_CARD,'N5')))ISSUE_JOIN_CARD,"+
			"RTRIM(LTRIM(format(ISSUE_MY_DESIGN_CARD,'N5'))) ISSUE_MY_DESIGN_CARD,"+
			"RTRIM(LTRIM(format(ISSUE_CHIP_PIN_ENABLE_CARD,'N5'))) ISSUE_CHIP_PIN_ENABLE_CARD,"+
			"RTRIM(LTRIM(format(CARD_ANUUAL_PRIMARY_CARD,'N5'))) CARD_ANUUAL_PRIMARY_CARD,"+
			"RTRIM(LTRIM(format(CARD_ANNUAL_JOIN_CARD,'N5')))CARD_ANNUAL_JOIN_CARD,"+
			"RTRIM(LTRIM(format(ACCOUNT_CLOSER_CHARGE,'N5')))ACCOUNT_CLOSER_CHARGE,"+
			"RTRIM(LTRIM(format(OTP_ISSUE,'N5')))OTP_ISSUE,"+
			"RTRIM(LTRIM(format(OUR_BANK_ATM,'N5'))) OUR_BANK_ATM,"+
			"RTRIM(LTRIM(format(OTHER_BANK_ATM,'N5'))) OTHER_BANK_ATM,"+
			"RTRIM(LTRIM(format(CASH_WITHDRAWAL_COUNTRY,'N5')))CASH_WITHDRAWAL_COUNTRY,"+
			"RTRIM(LTRIM(format(CASH_WITHDRAWAL_INTNL,'N5')))CASH_WITHDRAWAL_INTNL,"+
			"RTRIM(LTRIM(format(BALANCE_ENQUIRY_COUNTRY,'N5')))BALANCE_ENQUIRY_COUNTRY,"+
			"RTRIM(LTRIM(format(BALANCE_ENQUIRY_INTNL,'N5')))BALANCE_ENQUIRY_INTNL,"+
			"RTRIM(LTRIM(format(CCM_INTNL_DEBIT_CARD_TRANS,'N5'))) CCM_INTNL_DEBIT_CARD_TRANS,"+
			"RTRIM(LTRIM(format(OUTWARD_CHEQUE,'N5'))) OUTWARD_CHEQUE,"+
			"RTRIM(LTRIM(format(INWARD_CHEQUE,'N5')))INWARD_CHEQUE,"+
			"RTRIM(LTRIM(format(ECS_DEBIT,'N5')))ECS_DEBIT,"+
			"RTRIM(LTRIM(format(NO_OF_TRANSACTION,'N5')))NO_OF_TRANSACTION,"+
			"RTRIM(LTRIM(format(TRANSACTION_AMOUNT,'N5'))) TRANSACTION_AMOUNT,"+
			"RTRIM(LTRIM(format(FEES_ON_CASH_TRANSACTION,'N5'))) FEES_ON_CASH_TRANSACTION,"+
			"RTRIM(LTRIM(format(MAX_AMOUNT,'N5'))) MAX_AMOUNT,"+
			"RTRIM(LTRIM(format(CHEQUE_COLLECTION,'N5')))CHEQUE_COLLECTION,"+
			"RTRIM(LTRIM(format(RTGS_FUND_TRANSFER,'N5'))) RTGS_FUND_TRANSFER,"+
			"RTRIM(LTRIM(format(NEFT_FUND_TRANSFER,'N5'))) NEFT_FUND_TRANSFER,"+
			"RTRIM(LTRIM(format(REPLACE_PRIMARY_CARD,'N5'))) REPLACE_PRIMARY_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_JOIN_CARD,'N5')))REPLACE_JOIN_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_MY_DESIGN_CARD,'N5'))) REPLACE_MY_DESIGN_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_CHIP_PIN_ENABLE_CARD,'N5'))) REPLACE_CHIP_PIN_ENABLE_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_OTP_DEVICE,'N5'))) REPLACE_OTP_DEVICE,"+
			"RTRIM(LTRIM(format(DUPLICATE_PIN,'N5')))DUPLICATE_PIN,"+
			"RTRIM(LTRIM(format(DUPLICATE_PASSBOOK,'N5'))) DUPLICATE_PASSBOOK,"+
			"RTRIM(LTRIM(format(DUPLICATE_STATEMENT,'N5')))DUPLICATE_STATEMENT,"+
			"RTRIM(LTRIM(format(STOP_PAYMENT_CHEQUE,'N5')))STOP_PAYMENT_CHEQUE,"+
			"RTRIM(LTRIM(format(STOP_PAYMENT_ECS,'N5'))) STOP_PAYMENT_ECS,"+
			"RTRIM(LTRIM(format(DD_CANCELATION,'N5'))) DD_CANCELATION,"+
			"RTRIM(LTRIM(format(DD_ISSUANCE,'N5'))) DD_ISSUANCE,"+
			"RTRIM(LTRIM(format(DD_REVALIDATIN,'N5'))) DD_REVALIDATIN,"+
			"RTRIM(LTRIM(format(DD_DUPLICATE,'N5'))) DD_DUPLICATE,"+
			"ADDITONAL_CHQ_BOOK_LEAVES_NT,"+
			"ADDITONAL_CHQ_BOOK_LEAVES,"+
			"RTRIM(LTRIM(format(ADDITONAL_CHQ_BOOK,'N5'))) ADDITONAL_CHQ_BOOK,"+
			"RTRIM(LTRIM(format(VALUE_ADDED_SMS_ALERT,'N5')))VALUE_ADDED_SMS_ALERT,"+
			"RTRIM(LTRIM(format(VALUE_ADDED_SMS_ALERT_FEE,'N5')))VALUE_ADDED_SMS_ALERT_FEE,"+
			"RTRIM(LTRIM(format(BALANCE_CERIFICATE,'N5'))) BALANCE_CERIFICATE,"+
			"RTRIM(LTRIM(format(ADDRESS_CONFIRMATION,'N5'))) ADDRESS_CONFIRMATION,"+
			"RTRIM(LTRIM(format(SINGATURE_VERIFICATION,'N5'))) SINGATURE_VERIFICATION,"+
			"RTRIM(LTRIM(format(PHOTO_ATTESTATION,'N5')))PHOTO_ATTESTATION,"+		
			"ACCOUNTS_PRODUCT_STATUS_NT, ACCOUNTS_PRODUCT_STATUS," +
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
			"Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ACCOUNTS_PRODUCT " + 
			" Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?");
		String strQueryPend = new String("Select COUNTRY, LE_BOOK, PRODUCT_CODE,(Select PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = PRODUCT_CODE) PRODUCT_CODE_DESC, CURRENCY, "+
			"INTEREST_BASIS_NT, INTEREST_BASIS, INTEREST_TYPE, INTEREST_RATE_CHARGE_ID, TAX_INTEREST_RATE,"+
			"BAL_TYPE_NT, BAL_TYPE, Format(MIN_START_DATE, 'dd-MM-yyyy') MIN_START_DATE , Format(MAX_END_DATE, 'dd-MM-yyyy') MAX_END_DATE, "+
			"OPEN_MONTH, CLOSE_MONTH, "+
			"AVERAGE_BALANCES,"+
			"RTRIM(LTRIM(format(AVERAGE_BALANCES_FEE,'N5'))) AVERAGE_BALANCES_FEE,"+
			" ACCOUNTS_SERVICE,"+
			"RTRIM(LTRIM(format(ACCOUNTS_SERVICE_FEE,'N5'))) ACCOUNTS_SERVICE_FEE,"+
			" FREE_CHECK_BOOK_PERIOD,"+
			"FREE_CHECK_BOOK_LEAVES_NT,"+
			"FREE_CHECK_BOOK_LEAVES,"+
			"RTRIM(LTRIM(format(ISSUE_PRIMARY_CARD,'N5'))) ISSUE_PRIMARY_CARD,"+
			"RTRIM(LTRIM(format(ISSUE_JOIN_CARD,'N5')))ISSUE_JOIN_CARD,"+
			"RTRIM(LTRIM(format(ISSUE_MY_DESIGN_CARD,'N5'))) ISSUE_MY_DESIGN_CARD,"+
			"RTRIM(LTRIM(format(ISSUE_CHIP_PIN_ENABLE_CARD,'N5'))) ISSUE_CHIP_PIN_ENABLE_CARD,"+
			"RTRIM(LTRIM(format(CARD_ANUUAL_PRIMARY_CARD,'N5'))) CARD_ANUUAL_PRIMARY_CARD,"+
			"RTRIM(LTRIM(format(CARD_ANNUAL_JOIN_CARD,'N5')))CARD_ANNUAL_JOIN_CARD,"+
			"RTRIM(LTRIM(format(ACCOUNT_CLOSER_CHARGE,'N5')))ACCOUNT_CLOSER_CHARGE,"+
			"RTRIM(LTRIM(format(OTP_ISSUE,'N5')))OTP_ISSUE,"+
			"RTRIM(LTRIM(format(OUR_BANK_ATM,'N5'))) OUR_BANK_ATM,"+
			"RTRIM(LTRIM(format(OTHER_BANK_ATM,'N5'))) OTHER_BANK_ATM,"+
			"RTRIM(LTRIM(format(CASH_WITHDRAWAL_COUNTRY,'N5')))CASH_WITHDRAWAL_COUNTRY,"+
			"RTRIM(LTRIM(format(CASH_WITHDRAWAL_INTNL,'N5')))CASH_WITHDRAWAL_INTNL,"+
			"RTRIM(LTRIM(format(BALANCE_ENQUIRY_COUNTRY,'N5')))BALANCE_ENQUIRY_COUNTRY,"+
			"RTRIM(LTRIM(format(BALANCE_ENQUIRY_INTNL,'N5')))BALANCE_ENQUIRY_INTNL,"+
			"RTRIM(LTRIM(format(CCM_INTNL_DEBIT_CARD_TRANS,'N5'))) CCM_INTNL_DEBIT_CARD_TRANS,"+
			"RTRIM(LTRIM(format(OUTWARD_CHEQUE,'N5'))) OUTWARD_CHEQUE,"+
			"RTRIM(LTRIM(format(INWARD_CHEQUE,'N5')))INWARD_CHEQUE,"+
			"RTRIM(LTRIM(format(ECS_DEBIT,'N5')))ECS_DEBIT,"+
			"RTRIM(LTRIM(format(NO_OF_TRANSACTION,'N5')))NO_OF_TRANSACTION,"+
			"RTRIM(LTRIM(format(TRANSACTION_AMOUNT,'N5'))) TRANSACTION_AMOUNT,"+
			"RTRIM(LTRIM(format(FEES_ON_CASH_TRANSACTION,'N5'))) FEES_ON_CASH_TRANSACTION,"+
			"RTRIM(LTRIM(format(MAX_AMOUNT,'N5'))) MAX_AMOUNT,"+
			"RTRIM(LTRIM(format(CHEQUE_COLLECTION,'N5')))CHEQUE_COLLECTION,"+
			"RTRIM(LTRIM(format(RTGS_FUND_TRANSFER,'N5'))) RTGS_FUND_TRANSFER,"+
			"RTRIM(LTRIM(format(NEFT_FUND_TRANSFER,'N5'))) NEFT_FUND_TRANSFER,"+
			"RTRIM(LTRIM(format(REPLACE_PRIMARY_CARD,'N5'))) REPLACE_PRIMARY_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_JOIN_CARD,'N5')))REPLACE_JOIN_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_MY_DESIGN_CARD,'N5'))) REPLACE_MY_DESIGN_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_CHIP_PIN_ENABLE_CARD,'N5'))) REPLACE_CHIP_PIN_ENABLE_CARD,"+
			"RTRIM(LTRIM(format(REPLACE_OTP_DEVICE,'N5'))) REPLACE_OTP_DEVICE,"+
			"RTRIM(LTRIM(format(DUPLICATE_PIN,'N5')))DUPLICATE_PIN,"+
			"RTRIM(LTRIM(format(DUPLICATE_PASSBOOK,'N5'))) DUPLICATE_PASSBOOK,"+
			"RTRIM(LTRIM(format(DUPLICATE_STATEMENT,'N5')))DUPLICATE_STATEMENT,"+
			"RTRIM(LTRIM(format(STOP_PAYMENT_CHEQUE,'N5')))STOP_PAYMENT_CHEQUE,"+
			"RTRIM(LTRIM(format(STOP_PAYMENT_ECS,'N5'))) STOP_PAYMENT_ECS,"+
			"RTRIM(LTRIM(format(DD_CANCELATION,'N5'))) DD_CANCELATION,"+
			"RTRIM(LTRIM(format(DD_ISSUANCE,'N5'))) DD_ISSUANCE,"+
			"RTRIM(LTRIM(format(DD_REVALIDATIN,'N5'))) DD_REVALIDATIN,"+
			"RTRIM(LTRIM(format(DD_DUPLICATE,'N5'))) DD_DUPLICATE,"+
			"ADDITONAL_CHQ_BOOK_LEAVES_NT,"+
			"ADDITONAL_CHQ_BOOK_LEAVES,"+
			"RTRIM(LTRIM(format(ADDITONAL_CHQ_BOOK,'N5'))) ADDITONAL_CHQ_BOOK,"+
			"RTRIM(LTRIM(format(VALUE_ADDED_SMS_ALERT,'N5')))VALUE_ADDED_SMS_ALERT,"+
			"RTRIM(LTRIM(format(VALUE_ADDED_SMS_ALERT_FEE,'N5')))VALUE_ADDED_SMS_ALERT_FEE,"+
			"RTRIM(LTRIM(format(BALANCE_CERIFICATE,'N5'))) BALANCE_CERIFICATE,"+
			"RTRIM(LTRIM(format(ADDRESS_CONFIRMATION,'N5'))) ADDRESS_CONFIRMATION,"+
			"RTRIM(LTRIM(format(SINGATURE_VERIFICATION,'N5'))) SINGATURE_VERIFICATION,"+
			"RTRIM(LTRIM(format(PHOTO_ATTESTATION,'N5')))PHOTO_ATTESTATION,"+		
			"ACCOUNTS_PRODUCT_STATUS_NT, ACCOUNTS_PRODUCT_STATUS," +
			"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
			"Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ACCOUNTS_PRODUCT_pend  " + 
			" Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?");
	
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE BOOK]
		objParams[2] = new String(dObj.getProductCode());//[PRODUCT CODE]
		objParams[3] = new String(dObj.getCurrency());//[CURRENCY]
	
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
	
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public List<AccountsProductVb> getQueryResults1(AccountsProductVb dObj, int intStatus){
		setServiceDefaults();
		List<AccountsProductVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select  TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.PRODUCT_CODE, (Select PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT_CODE) PRODUCT_CODE_DESC, TAppr.CURRENCY, "+
			"TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS, TAppr.INTEREST_TYPE, TAppr.INTEREST_RATE_CHARGE_ID, TAppr.TAX_INTEREST_RATE,"+
			"TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, Format(TAppr.MIN_START_DATE, 'dd-MM-yyyy') MIN_START_DATE , Format(TAppr.MAX_END_DATE, 'dd-MM-yyyy') MAX_END_DATE, "+
			"TAppr.OPEN_MONTH, TAppr.CLOSE_MONTH, TAppr.AVERAGE_BALANCES, TAppr.AVERAGE_BALANCES_FEE, TAppr.ACCOUNTS_SERVICE,"+
			"TAppr.ACCOUNTS_SERVICE_FEE, TAppr.FREE_CHECK_BOOK_PERIOD, TAppr.FREE_CHECK_BOOK_LEAVES_NT, TAppr.FREE_CHECK_BOOK_LEAVES, TAppr.ISSUE_PRIMARY_CARD, "+
			"TAppr.ISSUE_JOIN_CARD, TAppr.ISSUE_MY_DESIGN_CARD, TAppr.ISSUE_CHIP_PIN_ENABLE_CARD, TAppr.CARD_ANUUAL_PRIMARY_CARD, TAppr.CARD_ANNUAL_JOIN_CARD, "+
			"TAppr.ACCOUNT_CLOSER_CHARGE, TAppr.OTP_ISSUE, TAppr.OUR_BANK_ATM, TAppr.OTHER_BANK_ATM, TAppr.CASH_WITHDRAWAL_COUNTRY, TAppr.CASH_WITHDRAWAL_INTNL, "+
			"TAppr.BALANCE_ENQUIRY_COUNTRY, TAppr.BALANCE_ENQUIRY_INTNL, TAppr.CCM_INTNL_DEBIT_CARD_TRANS, TAppr.OUTWARD_CHEQUE, TAppr.INWARD_CHEQUE, TAppr.ECS_DEBIT, "+
			"TAppr.NO_OF_TRANSACTION, TAppr.TRANSACTION_AMOUNT, TAppr.FEES_ON_CASH_TRANSACTION, TAppr.MAX_AMOUNT, TAppr.CHEQUE_COLLECTION, TAppr.RTGS_FUND_TRANSFER, "+
			"TAppr.NEFT_FUND_TRANSFER, TAppr.REPLACE_PRIMARY_CARD, TAppr.REPLACE_JOIN_CARD, TAppr.REPLACE_MY_DESIGN_CARD, TAppr.REPLACE_CHIP_PIN_ENABLE_CARD, "+
			"TAppr.REPLACE_OTP_DEVICE, TAppr.DUPLICATE_PIN, TAppr.DUPLICATE_PASSBOOK, TAppr.DUPLICATE_STATEMENT, TAppr.STOP_PAYMENT_CHEQUE, TAppr.STOP_PAYMENT_ECS,"+
			"TAppr.DD_CANCELATION, TAppr.DD_ISSUANCE, TAppr.DD_REVALIDATIN, TAppr.DD_DUPLICATE, TAppr.ADDITONAL_CHQ_BOOK_LEAVES_NT, TAppr.ADDITONAL_CHQ_BOOK_LEAVES, TAppr.ADDITONAL_CHQ_BOOK, TAppr.VALUE_ADDED_SMS_ALERT,"+
			"TAppr.VALUE_ADDED_SMS_ALERT_FEE, TAppr.BALANCE_CERIFICATE, TAppr.ADDRESS_CONFIRMATION, TAppr.SINGATURE_VERIFICATION, TAppr.PHOTO_ATTESTATION, TAppr.ACCOUNTS_PRODUCT_STATUS_NT, TAppr.ACCOUNTS_PRODUCT_STATUS," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ACCOUNTS_PRODUCT TAppr " + 
			" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.PRODUCT_CODE = ? AND TAppr.CURRENCY = ?");
		String strQueryPend = new String("Select  TPend.COUNTRY, TPend.LE_BOOK, TPend.PRODUCT_CODE, (Select PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT_CODE) PRODUCT_CODE_DESC, TPend.CURRENCY, "+
			"TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS, TPend.INTEREST_TYPE, TPend.INTEREST_RATE_CHARGE_ID, TPend.TAX_INTEREST_RATE,"+
			"TPend.BAL_TYPE_NT, TPend.BAL_TYPE, Format(TPend.MIN_START_DATE, 'dd-MM-yyyy') MIN_START_DATE , Format(TPend.MAX_END_DATE, 'dd-MM-yyyy') MAX_END_DATE, "+
			"TPend.OPEN_MONTH, TPend.CLOSE_MONTH, TPend.AVERAGE_BALANCES, TPend.AVERAGE_BALANCES_FEE, TPend.ACCOUNTS_SERVICE,"+
			"TPend.ACCOUNTS_SERVICE_FEE, TPend.FREE_CHECK_BOOK_PERIOD, TPend.FREE_CHECK_BOOK_LEAVES_NT, TPend.FREE_CHECK_BOOK_LEAVES, TPend.ISSUE_PRIMARY_CARD, "+
			"TPend.ISSUE_JOIN_CARD, TPend.ISSUE_MY_DESIGN_CARD, TPend.ISSUE_CHIP_PIN_ENABLE_CARD, TPend.CARD_ANUUAL_PRIMARY_CARD, TPend.CARD_ANNUAL_JOIN_CARD, "+
			"TPend.ACCOUNT_CLOSER_CHARGE, TPend.OTP_ISSUE, TPend.OUR_BANK_ATM, TPend.OTHER_BANK_ATM, TPend.CASH_WITHDRAWAL_COUNTRY, TPend.CASH_WITHDRAWAL_INTNL, "+
			"TPend.BALANCE_ENQUIRY_COUNTRY, TPend.BALANCE_ENQUIRY_INTNL, TPend.CCM_INTNL_DEBIT_CARD_TRANS, TPend.OUTWARD_CHEQUE, TPend.INWARD_CHEQUE, TPend.ECS_DEBIT, "+
			"TPend.NO_OF_TRANSACTION, TPend.TRANSACTION_AMOUNT, TPend.FEES_ON_CASH_TRANSACTION, TPend.MAX_AMOUNT, TPend.CHEQUE_COLLECTION, TPend.RTGS_FUND_TRANSFER, "+
			"TPend.NEFT_FUND_TRANSFER, TPend.REPLACE_PRIMARY_CARD, TPend.REPLACE_JOIN_CARD, TPend.REPLACE_MY_DESIGN_CARD, TPend.REPLACE_CHIP_PIN_ENABLE_CARD, "+
			"TPend.REPLACE_OTP_DEVICE, TPend.DUPLICATE_PIN, TPend.DUPLICATE_PASSBOOK, TPend.DUPLICATE_STATEMENT, TPend.STOP_PAYMENT_CHEQUE, TPend.STOP_PAYMENT_ECS,"+
			"TPend.DD_CANCELATION, TPend.DD_ISSUANCE, TPend.DD_REVALIDATIN, TPend.DD_DUPLICATE, TPend.ADDITONAL_CHQ_BOOK_LEAVES_NT, TPend.ADDITONAL_CHQ_BOOK_LEAVES, TPend.ADDITONAL_CHQ_BOOK, TPend.VALUE_ADDED_SMS_ALERT,"+
			"TPend.VALUE_ADDED_SMS_ALERT_FEE, TPend.BALANCE_CERIFICATE, TPend.ADDRESS_CONFIRMATION, TPend.SINGATURE_VERIFICATION, TPend.PHOTO_ATTESTATION, TPend.ACCOUNTS_PRODUCT_STATUS_NT, TPend.ACCOUNTS_PRODUCT_STATUS," +
			"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From ACCOUNTS_PRODUCT_PEND TPend " + 
			" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.PRODUCT_CODE = ? AND TPend.CURRENCY = ?");
	
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE BOOK]
		objParams[2] = new String(dObj.getProductCode());//[PRODUCT CODE]
		objParams[3] = new String(dObj.getCurrency());//[CURRENCY]
	
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));
	
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<AccountsProductVb> selectApprovedRecord(AccountsProductVb vObject){
		return getQueryResults1(vObject, Constants.STATUS_ZERO);
	}
	
	@Override
	protected List<AccountsProductVb> doSelectPendingRecord(AccountsProductVb vObject){
		return getQueryResults1(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(AccountsProductVb records){return records.getAccountsProductStatus();}
	@Override
	protected void setStatus(AccountsProductVb vObject,int status){vObject.setAccountsProductStatus(status);}
	@Override
	protected int doInsertionAppr(AccountsProductVb vObject){
		String query = "Insert Into ACCOUNTS_PRODUCT ( COUNTRY, LE_BOOK, PRODUCT_CODE, CURRENCY, INTEREST_BASIS_NT, INTEREST_BASIS, INTEREST_TYPE, "
			+ "INTEREST_RATE_CHARGE_ID, TAX_INTEREST_RATE,BAL_TYPE_NT, BAL_TYPE, MIN_START_DATE , MAX_END_DATE,OPEN_MONTH, CLOSE_MONTH, "
			+ "AVERAGE_BALANCES, AVERAGE_BALANCES_FEE, ACCOUNTS_SERVICE,ACCOUNTS_SERVICE_FEE, FREE_CHECK_BOOK_PERIOD, FREE_CHECK_BOOK_LEAVES_NT, "
			+ "FREE_CHECK_BOOK_LEAVES, ISSUE_PRIMARY_CARD,ISSUE_JOIN_CARD, ISSUE_MY_DESIGN_CARD, ISSUE_CHIP_PIN_ENABLE_CARD, CARD_ANUUAL_PRIMARY_CARD, "
			+ "CARD_ANNUAL_JOIN_CARD,ACCOUNT_CLOSER_CHARGE, OTP_ISSUE, OUR_BANK_ATM, OTHER_BANK_ATM, CASH_WITHDRAWAL_COUNTRY, CASH_WITHDRAWAL_INTNL,"
			+ "BALANCE_ENQUIRY_COUNTRY, BALANCE_ENQUIRY_INTNL, CCM_INTNL_DEBIT_CARD_TRANS, OUTWARD_CHEQUE, INWARD_CHEQUE, ECS_DEBIT,NO_OF_TRANSACTION, "
			+ "TRANSACTION_AMOUNT, FEES_ON_CASH_TRANSACTION, MAX_AMOUNT, CHEQUE_COLLECTION, RTGS_FUND_TRANSFER,NEFT_FUND_TRANSFER, REPLACE_PRIMARY_CARD, "
			+ "REPLACE_JOIN_CARD, REPLACE_MY_DESIGN_CARD, REPLACE_CHIP_PIN_ENABLE_CARD,REPLACE_OTP_DEVICE, DUPLICATE_PIN, DUPLICATE_PASSBOOK, "
			+ "DUPLICATE_STATEMENT, STOP_PAYMENT_CHEQUE, STOP_PAYMENT_ECS,DD_CANCELATION, DD_ISSUANCE, DD_REVALIDATIN, DD_DUPLICATE, ADDITONAL_CHQ_BOOK_LEAVES_NT,"
			+ " ADDITONAL_CHQ_BOOK_LEAVES, ADDITONAL_CHQ_BOOK, VALUE_ADDED_SMS_ALERT,VALUE_ADDED_SMS_ALERT_FEE, BALANCE_CERIFICATE, ADDRESS_CONFIRMATION, "
			+ "SINGATURE_VERIFICATION, PHOTO_ATTESTATION, ACCOUNTS_PRODUCT_STATUS_NT, ACCOUNTS_PRODUCT_STATUS,RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, "
			+ "VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
			+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(), vObject.getInterestBasis(),
			vObject.getInterestType(), vObject.getInterestRateChargeId(), vObject.getTaxInterestRate(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getMinStartDate(),
			vObject.getMaxEndDate(), vObject.getOpenMonth(), vObject.getCloseMonth(), vObject.getAverageBalances(), vObject.getAverageBalancesFee(), vObject.getAccountsService(),
			vObject.getAccountsServiceFee(), vObject.getFreeCheckBookPeriod(), vObject.getFreeCheckBookLeavesNt(), vObject.getFreeCheckBookLeaves(),
			vObject.getIssuePrimaryCard(), vObject.getIssueJoinCard(), vObject.getIssueMyDesignCard(), vObject.getIssueChipPinEnableCard(), vObject.getCardAnuualPrimaryCard(),
			vObject.getCardAnnualJoinCard(), vObject.getAccountCloserCharge(), vObject.getOtpIssue(), vObject.getOurBankAtm(), vObject.getOtherBankAtm(), vObject.getCashWithdrawalCountry(),
			vObject.getCashWithdrawalIntnl(), vObject.getBalanceEnquiryCountry(), vObject.getBalanceEnquiryIntnl(), vObject.getCcmIntnlDebitCardTrans(), vObject.getOutwardCheque(),
			vObject.getInwardCheque(), vObject.getEcsDebit(), vObject.getNoOfTransaction(), vObject.getTransactionAmount(), vObject.getFeesOnCashTransaction(),
			vObject.getMaxAMount(), vObject.getChequeCollections(), vObject.getRtgsFundTransfers(), vObject.getNeftFundTransfers(), vObject.getReplacePrimaryCard(),
			vObject.getReplaceJoinCard(), vObject.getReplaceMyDesignCard(), vObject.getReplaceChipPinEnableCard(), vObject.getReplaceOTPDevice(), vObject.getDuplicatePin(),
			vObject.getDuplicatePassbook(), vObject.getDuplicateStatement(), vObject.getStopPaymentCheque(), vObject.getStopPaymentEcs(), vObject.getDdCancelation(),
			vObject.getDdIssuance(),vObject.getDdRevalidatin(), vObject.getDdDuplicate(), vObject.getAdditonalChqBookLeavesNt(), vObject.getAdditonalChqBookLeaves(), vObject.getAdditonalChequeBook(),
			vObject.getValueAddedSMSAlert(), vObject.getValueAddedSMSAlertFee(), vObject.getBalanceCerificate(), vObject.getAddressConfirmation(),
			vObject.getSingatureVerifications(), vObject.getPhotoAttestation(),vObject.getAccountsProductStatusNt(),vObject.getAccountsProductStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator() ,vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPend(AccountsProductVb vObject){
		String query = "Insert Into ACCOUNTS_PRODUCT_PEND ( COUNTRY, LE_BOOK, PRODUCT_CODE, CURRENCY, INTEREST_BASIS_NT, INTEREST_BASIS, INTEREST_TYPE, "
			+ "INTEREST_RATE_CHARGE_ID, TAX_INTEREST_RATE,BAL_TYPE_NT, BAL_TYPE, MIN_START_DATE , MAX_END_DATE,OPEN_MONTH, CLOSE_MONTH, "
			+ "AVERAGE_BALANCES, AVERAGE_BALANCES_FEE, ACCOUNTS_SERVICE,ACCOUNTS_SERVICE_FEE, FREE_CHECK_BOOK_PERIOD, FREE_CHECK_BOOK_LEAVES_NT, "
			+ "FREE_CHECK_BOOK_LEAVES, ISSUE_PRIMARY_CARD,ISSUE_JOIN_CARD, ISSUE_MY_DESIGN_CARD, ISSUE_CHIP_PIN_ENABLE_CARD, CARD_ANUUAL_PRIMARY_CARD, "
			+ "CARD_ANNUAL_JOIN_CARD,ACCOUNT_CLOSER_CHARGE, OTP_ISSUE, OUR_BANK_ATM, OTHER_BANK_ATM, CASH_WITHDRAWAL_COUNTRY, CASH_WITHDRAWAL_INTNL,"
			+ "BALANCE_ENQUIRY_COUNTRY, BALANCE_ENQUIRY_INTNL, CCM_INTNL_DEBIT_CARD_TRANS, OUTWARD_CHEQUE, INWARD_CHEQUE, ECS_DEBIT,NO_OF_TRANSACTION, "
			+ "TRANSACTION_AMOUNT, FEES_ON_CASH_TRANSACTION, MAX_AMOUNT, CHEQUE_COLLECTION, RTGS_FUND_TRANSFER,NEFT_FUND_TRANSFER, REPLACE_PRIMARY_CARD, "
			+ "REPLACE_JOIN_CARD, REPLACE_MY_DESIGN_CARD, REPLACE_CHIP_PIN_ENABLE_CARD,REPLACE_OTP_DEVICE, DUPLICATE_PIN, DUPLICATE_PASSBOOK, "
			+ "DUPLICATE_STATEMENT, STOP_PAYMENT_CHEQUE, STOP_PAYMENT_ECS,DD_CANCELATION, DD_ISSUANCE, DD_REVALIDATIN, DD_DUPLICATE, ADDITONAL_CHQ_BOOK_LEAVES_NT,"
			+ " ADDITONAL_CHQ_BOOK_LEAVES, ADDITONAL_CHQ_BOOK, VALUE_ADDED_SMS_ALERT,VALUE_ADDED_SMS_ALERT_FEE, BALANCE_CERIFICATE, ADDRESS_CONFIRMATION, "
			+ "SINGATURE_VERIFICATION, PHOTO_ATTESTATION, ACCOUNTS_PRODUCT_STATUS_NT, ACCOUNTS_PRODUCT_STATUS,RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, "
			+ "VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
			+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(), vObject.getInterestBasis(),
			vObject.getInterestType(), vObject.getInterestRateChargeId(), vObject.getTaxInterestRate(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getMinStartDate(),
			vObject.getMaxEndDate(), vObject.getOpenMonth(), vObject.getCloseMonth(), vObject.getAverageBalances(), vObject.getAverageBalancesFee(), vObject.getAccountsService(),
			vObject.getAccountsServiceFee(), vObject.getFreeCheckBookPeriod(), vObject.getFreeCheckBookLeavesNt(), vObject.getFreeCheckBookLeaves(),
			vObject.getIssuePrimaryCard(), vObject.getIssueJoinCard(), vObject.getIssueMyDesignCard(), vObject.getIssueChipPinEnableCard(), vObject.getCardAnuualPrimaryCard(),
			vObject.getCardAnnualJoinCard(), vObject.getAccountCloserCharge(), vObject.getOtpIssue(), vObject.getOurBankAtm(), vObject.getOtherBankAtm(), vObject.getCashWithdrawalCountry(),
			vObject.getCashWithdrawalIntnl(), vObject.getBalanceEnquiryCountry(), vObject.getBalanceEnquiryIntnl(), vObject.getCcmIntnlDebitCardTrans(), vObject.getOutwardCheque(),
			vObject.getInwardCheque(), vObject.getEcsDebit(), vObject.getNoOfTransaction(), vObject.getTransactionAmount(), vObject.getFeesOnCashTransaction(),
			vObject.getMaxAMount(), vObject.getChequeCollections(), vObject.getRtgsFundTransfers(), vObject.getNeftFundTransfers(), vObject.getReplacePrimaryCard(),
			vObject.getReplaceJoinCard(), vObject.getReplaceMyDesignCard(), vObject.getReplaceChipPinEnableCard(), vObject.getReplaceOTPDevice(), vObject.getDuplicatePin(),
			vObject.getDuplicatePassbook(), vObject.getDuplicateStatement(), vObject.getStopPaymentCheque(), vObject.getStopPaymentEcs(), vObject.getDdCancelation(),
			vObject.getDdIssuance(),vObject.getDdRevalidatin(), vObject.getDdDuplicate(), vObject.getAdditonalChqBookLeavesNt(), vObject.getAdditonalChqBookLeaves(), vObject.getAdditonalChequeBook(),
			vObject.getValueAddedSMSAlert(), vObject.getValueAddedSMSAlertFee(), vObject.getBalanceCerificate(), vObject.getAddressConfirmation(),
			vObject.getSingatureVerifications(), vObject.getPhotoAttestation(),vObject.getAccountsProductStatusNt(),vObject.getAccountsProductStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator() ,vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doInsertionPendWithDc(AccountsProductVb vObject){
		String query = "Insert Into ACCOUNTS_PRODUCT_PEND ( COUNTRY, LE_BOOK, PRODUCT_CODE, CURRENCY, INTEREST_BASIS_NT, INTEREST_BASIS, INTEREST_TYPE, "
			+ "INTEREST_RATE_CHARGE_ID, TAX_INTEREST_RATE,BAL_TYPE_NT, BAL_TYPE, MIN_START_DATE , MAX_END_DATE,OPEN_MONTH, CLOSE_MONTH, "
			+ "AVERAGE_BALANCES, AVERAGE_BALANCES_FEE, ACCOUNTS_SERVICE,ACCOUNTS_SERVICE_FEE, FREE_CHECK_BOOK_PERIOD, FREE_CHECK_BOOK_LEAVES_NT, "
			+ "FREE_CHECK_BOOK_LEAVES, ISSUE_PRIMARY_CARD,ISSUE_JOIN_CARD, ISSUE_MY_DESIGN_CARD, ISSUE_CHIP_PIN_ENABLE_CARD, CARD_ANUUAL_PRIMARY_CARD, "
			+ "CARD_ANNUAL_JOIN_CARD,ACCOUNT_CLOSER_CHARGE, OTP_ISSUE, OUR_BANK_ATM, OTHER_BANK_ATM, CASH_WITHDRAWAL_COUNTRY, CASH_WITHDRAWAL_INTNL,"
			+ "BALANCE_ENQUIRY_COUNTRY, BALANCE_ENQUIRY_INTNL, CCM_INTNL_DEBIT_CARD_TRANS, OUTWARD_CHEQUE, INWARD_CHEQUE, ECS_DEBIT,NO_OF_TRANSACTION, "
			+ "TRANSACTION_AMOUNT, FEES_ON_CASH_TRANSACTION, MAX_AMOUNT, CHEQUE_COLLECTION, RTGS_FUND_TRANSFER,NEFT_FUND_TRANSFER, REPLACE_PRIMARY_CARD, "
			+ "REPLACE_JOIN_CARD, REPLACE_MY_DESIGN_CARD, REPLACE_CHIP_PIN_ENABLE_CARD,REPLACE_OTP_DEVICE, DUPLICATE_PIN, DUPLICATE_PASSBOOK, "
			+ "DUPLICATE_STATEMENT, STOP_PAYMENT_CHEQUE, STOP_PAYMENT_ECS,DD_CANCELATION, DD_ISSUANCE, DD_REVALIDATIN, DD_DUPLICATE, ADDITONAL_CHQ_BOOK_LEAVES_NT,"
			+ " ADDITONAL_CHQ_BOOK_LEAVES, ADDITONAL_CHQ_BOOK, VALUE_ADDED_SMS_ALERT,VALUE_ADDED_SMS_ALERT_FEE, BALANCE_CERIFICATE, ADDRESS_CONFIRMATION, "
			+ "SINGATURE_VERIFICATION, PHOTO_ATTESTATION, ACCOUNTS_PRODUCT_STATUS_NT, ACCOUNTS_PRODUCT_STATUS,RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, "
			+ "VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"
			+ " ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency(),vObject.getInterestBasisNt(), vObject.getInterestBasis(),
			vObject.getInterestType(), vObject.getInterestRateChargeId(), vObject.getTaxInterestRate(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getMinStartDate(),
			vObject.getMaxEndDate(), vObject.getOpenMonth(), vObject.getCloseMonth(), vObject.getAverageBalances(), vObject.getAverageBalancesFee(), vObject.getAccountsService(),
			vObject.getAccountsServiceFee(), vObject.getFreeCheckBookPeriod(), vObject.getFreeCheckBookLeavesNt(), vObject.getFreeCheckBookLeaves(),
			vObject.getIssuePrimaryCard(), vObject.getIssueJoinCard(), vObject.getIssueMyDesignCard(), vObject.getIssueChipPinEnableCard(), vObject.getCardAnuualPrimaryCard(),
			vObject.getCardAnnualJoinCard(), vObject.getAccountCloserCharge(), vObject.getOtpIssue(), vObject.getOurBankAtm(), vObject.getOtherBankAtm(), vObject.getCashWithdrawalCountry(),
			vObject.getCashWithdrawalIntnl(), vObject.getBalanceEnquiryCountry(), vObject.getBalanceEnquiryIntnl(), vObject.getCcmIntnlDebitCardTrans(), vObject.getOutwardCheque(),
			vObject.getInwardCheque(), vObject.getEcsDebit(), vObject.getNoOfTransaction(), vObject.getTransactionAmount(), vObject.getFeesOnCashTransaction(),
			vObject.getMaxAMount(), vObject.getChequeCollections(), vObject.getRtgsFundTransfers(), vObject.getNeftFundTransfers(), vObject.getReplacePrimaryCard(),
			vObject.getReplaceJoinCard(), vObject.getReplaceMyDesignCard(), vObject.getReplaceChipPinEnableCard(), vObject.getReplaceOTPDevice(), vObject.getDuplicatePin(),
			vObject.getDuplicatePassbook(), vObject.getDuplicateStatement(), vObject.getStopPaymentCheque(), vObject.getStopPaymentEcs(), vObject.getDdCancelation(),
			vObject.getDdIssuance(),vObject.getDdRevalidatin(), vObject.getDdDuplicate(), vObject.getAdditonalChqBookLeavesNt(), vObject.getAdditonalChqBookLeaves(), vObject.getAdditonalChequeBook(),
			vObject.getValueAddedSMSAlert(), vObject.getValueAddedSMSAlertFee(), vObject.getBalanceCerificate(), vObject.getAddressConfirmation(),
			vObject.getSingatureVerifications(), vObject.getPhotoAttestation(),vObject.getAccountsProductStatusNt(),vObject.getAccountsProductStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator() ,vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doUpdateAppr(AccountsProductVb vObject){
		String query = "Update ACCOUNTS_PRODUCT Set INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, INTEREST_TYPE = ?, "
			+ "INTEREST_RATE_CHARGE_ID = ?, TAX_INTEREST_RATE = ?, BAL_TYPE_NT = ?, BAL_TYPE = ?, MIN_START_DATE  = CONVERT(date, ?, 103), MAX_END_DATE = CONVERT(date, ?, 103), OPEN_MONTH = ?,  CLOSE_MONTH = ?, "
			+ "AVERAGE_BALANCES = ?, AVERAGE_BALANCES_FEE = ?, ACCOUNTS_SERVICE = ?, ACCOUNTS_SERVICE_FEE = ?, FREE_CHECK_BOOK_PERIOD = ?, FREE_CHECK_BOOK_LEAVES_NT = ?, "
			+ "FREE_CHECK_BOOK_LEAVES = ?, ISSUE_PRIMARY_CARD = ?, ISSUE_JOIN_CARD = ?, ISSUE_MY_DESIGN_CARD = ?, ISSUE_CHIP_PIN_ENABLE_CARD = ?, CARD_ANUUAL_PRIMARY_CARD = ?, "
			+ "CARD_ANNUAL_JOIN_CARD = ?, ACCOUNT_CLOSER_CHARGE = ?, OTP_ISSUE = ?, OUR_BANK_ATM = ?, OTHER_BANK_ATM = ?, CASH_WITHDRAWAL_COUNTRY = ?, CASH_WITHDRAWAL_INTNL = ?, "
			+ "BALANCE_ENQUIRY_COUNTRY = ?, BALANCE_ENQUIRY_INTNL = ?, CCM_INTNL_DEBIT_CARD_TRANS = ?, OUTWARD_CHEQUE = ?, INWARD_CHEQUE = ?, ECS_DEBIT = ?,NO_OF_TRANSACTION = ?, "
			+ "TRANSACTION_AMOUNT = ?, FEES_ON_CASH_TRANSACTION = ?, MAX_AMOUNT = ?, CHEQUE_COLLECTION = ?, RTGS_FUND_TRANSFER = ?, NEFT_FUND_TRANSFER = ?, REPLACE_PRIMARY_CARD = ?, "
			+ "REPLACE_JOIN_CARD = ?, REPLACE_MY_DESIGN_CARD = ?, REPLACE_CHIP_PIN_ENABLE_CARD = ?, REPLACE_OTP_DEVICE = ?, DUPLICATE_PIN = ?, DUPLICATE_PASSBOOK = ?, "
			+ "DUPLICATE_STATEMENT = ?, STOP_PAYMENT_CHEQUE = ?, STOP_PAYMENT_ECS = ?, DD_CANCELATION = ?, = DD_ISSUANCE = ?, DD_REVALIDATIN = ?, DD_DUPLICATE = ?, ADDITONAL_CHQ_BOOK_LEAVES_NT = ?, "
			+ " ADDITONAL_CHQ_BOOK_LEAVES = ?, ADDITONAL_CHQ_BOOK = ?, VALUE_ADDED_SMS_ALERT = ?, VALUE_ADDED_SMS_ALERT_FEE = ?, BALANCE_CERIFICATE = ?, ADDRESS_CONFIRMATION = ?, "
			+ "SINGATURE_VERIFICATION = ?, PHOTO_ATTESTATION = ?, ACCOUNTS_PRODUCT_STATUS_NT = ?, ACCOUNTS_PRODUCT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, "
			+ "VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getInterestBasisNt(), vObject.getInterestBasis(),
				vObject.getInterestType(), vObject.getInterestRateChargeId(), vObject.getTaxInterestRate(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getMinStartDate(),
				vObject.getMaxEndDate(), vObject.getOpenMonth(), vObject.getCloseMonth(), vObject.getAverageBalances(), vObject.getAverageBalancesFee(), vObject.getAccountsService(),
				vObject.getAccountsServiceFee(), vObject.getFreeCheckBookPeriod(), vObject.getFreeCheckBookLeavesNt(), vObject.getFreeCheckBookLeaves(),
				vObject.getIssuePrimaryCard(), vObject.getIssueJoinCard(), vObject.getIssueMyDesignCard(), vObject.getIssueChipPinEnableCard(), vObject.getCardAnuualPrimaryCard(),
				vObject.getCardAnnualJoinCard(), vObject.getAccountCloserCharge(), vObject.getOtpIssue(), vObject.getOurBankAtm(), vObject.getOtherBankAtm(), vObject.getCashWithdrawalCountry(),
				vObject.getCashWithdrawalIntnl(), vObject.getBalanceEnquiryCountry(), vObject.getBalanceEnquiryIntnl(), vObject.getCcmIntnlDebitCardTrans(), vObject.getOutwardCheque(),
				vObject.getInwardCheque(), vObject.getEcsDebit(), vObject.getNoOfTransaction(), vObject.getTransactionAmount(), vObject.getFeesOnCashTransaction(),
				vObject.getMaxAMount(), vObject.getChequeCollections(), vObject.getRtgsFundTransfers(), vObject.getNeftFundTransfers(), vObject.getReplacePrimaryCard(),
				vObject.getReplaceJoinCard(), vObject.getReplaceMyDesignCard(), vObject.getReplaceChipPinEnableCard(), vObject.getReplaceOTPDevice(), vObject.getDuplicatePin(),
				vObject.getDuplicatePassbook(), vObject.getDuplicateStatement(), vObject.getStopPaymentCheque(), vObject.getStopPaymentEcs(), vObject.getDdCancelation(),
				vObject.getDdIssuance(),vObject.getDdRevalidatin(), vObject.getDdDuplicate(), vObject.getAdditonalChqBookLeavesNt(), vObject.getAdditonalChqBookLeaves(), vObject.getAdditonalChequeBook(),
				vObject.getValueAddedSMSAlert(), vObject.getValueAddedSMSAlertFee(), vObject.getBalanceCerificate(), vObject.getAddressConfirmation(),
				vObject.getSingatureVerifications(), vObject.getPhotoAttestation(),vObject.getAccountsProductStatusNt(),vObject.getAccountsProductStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator() ,vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(), 
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(AccountsProductVb vObject){
		String query = "Update ACCOUNTS_PRODUCT_PEND Set INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, INTEREST_TYPE = ?, "
			+ "INTEREST_RATE_CHARGE_ID = ?, TAX_INTEREST_RATE = ?, BAL_TYPE_NT = ?, BAL_TYPE = ?, MIN_START_DATE  = CONVERT(date, ?, 103), MAX_END_DATE = CONVERT(date, ?, 103), OPEN_MONTH = ?,  CLOSE_MONTH = ?, "
			+ "AVERAGE_BALANCES = ?, AVERAGE_BALANCES_FEE = ?, ACCOUNTS_SERVICE = ?, ACCOUNTS_SERVICE_FEE = ?, FREE_CHECK_BOOK_PERIOD = ?, FREE_CHECK_BOOK_LEAVES_NT = ?, "
			+ "FREE_CHECK_BOOK_LEAVES = ?, ISSUE_PRIMARY_CARD = ?, ISSUE_JOIN_CARD = ?, ISSUE_MY_DESIGN_CARD = ?, ISSUE_CHIP_PIN_ENABLE_CARD = ?, CARD_ANUUAL_PRIMARY_CARD = ?, "
			+ "CARD_ANNUAL_JOIN_CARD = ?, ACCOUNT_CLOSER_CHARGE = ?, OTP_ISSUE = ?, OUR_BANK_ATM = ?, OTHER_BANK_ATM = ?, CASH_WITHDRAWAL_COUNTRY = ?, CASH_WITHDRAWAL_INTNL = ?, "
			+ "BALANCE_ENQUIRY_COUNTRY = ?, BALANCE_ENQUIRY_INTNL = ?, CCM_INTNL_DEBIT_CARD_TRANS = ?, OUTWARD_CHEQUE = ?, INWARD_CHEQUE = ?, ECS_DEBIT = ?,NO_OF_TRANSACTION = ?, "
			+ "TRANSACTION_AMOUNT = ?, FEES_ON_CASH_TRANSACTION = ?, MAX_AMOUNT = ?, CHEQUE_COLLECTION = ?, RTGS_FUND_TRANSFER = ?, NEFT_FUND_TRANSFER = ?, REPLACE_PRIMARY_CARD = ?, "
			+ "REPLACE_JOIN_CARD = ?, REPLACE_MY_DESIGN_CARD = ?, REPLACE_CHIP_PIN_ENABLE_CARD = ?, REPLACE_OTP_DEVICE = ?, DUPLICATE_PIN = ?, DUPLICATE_PASSBOOK = ?, "
			+ "DUPLICATE_STATEMENT = ?, STOP_PAYMENT_CHEQUE = ?, STOP_PAYMENT_ECS = ?, DD_CANCELATION = ?, DD_ISSUANCE = ?, DD_REVALIDATIN = ?, DD_DUPLICATE = ?, ADDITONAL_CHQ_BOOK_LEAVES_NT = ?, "
			+ " ADDITONAL_CHQ_BOOK_LEAVES = ?, ADDITONAL_CHQ_BOOK = ?, VALUE_ADDED_SMS_ALERT = ?, VALUE_ADDED_SMS_ALERT_FEE = ?, BALANCE_CERIFICATE = ?, ADDRESS_CONFIRMATION = ?, "
			+ "SINGATURE_VERIFICATION = ?, PHOTO_ATTESTATION = ?, ACCOUNTS_PRODUCT_STATUS_NT = ?, ACCOUNTS_PRODUCT_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, "
			+ "VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ? ";
		Object[] args = {vObject.getInterestBasisNt(), vObject.getInterestBasis(),
				vObject.getInterestType(), vObject.getInterestRateChargeId(), vObject.getTaxInterestRate(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getMinStartDate(),
				vObject.getMaxEndDate(), vObject.getOpenMonth(), vObject.getCloseMonth(), vObject.getAverageBalances(), vObject.getAverageBalancesFee(), vObject.getAccountsService(),
				vObject.getAccountsServiceFee(), vObject.getFreeCheckBookPeriod(), vObject.getFreeCheckBookLeavesNt(), vObject.getFreeCheckBookLeaves(),
				vObject.getIssuePrimaryCard(), vObject.getIssueJoinCard(), vObject.getIssueMyDesignCard(), vObject.getIssueChipPinEnableCard(), vObject.getCardAnuualPrimaryCard(),
				vObject.getCardAnnualJoinCard(), vObject.getAccountCloserCharge(), vObject.getOtpIssue(), vObject.getOurBankAtm(), vObject.getOtherBankAtm(), vObject.getCashWithdrawalCountry(),
				vObject.getCashWithdrawalIntnl(), vObject.getBalanceEnquiryCountry(), vObject.getBalanceEnquiryIntnl(), vObject.getCcmIntnlDebitCardTrans(), vObject.getOutwardCheque(),
				vObject.getInwardCheque(), vObject.getEcsDebit(), vObject.getNoOfTransaction(), vObject.getTransactionAmount(), vObject.getFeesOnCashTransaction(),
				vObject.getMaxAMount(), vObject.getChequeCollections(), vObject.getRtgsFundTransfers(), vObject.getNeftFundTransfers(), vObject.getReplacePrimaryCard(),
				vObject.getReplaceJoinCard(), vObject.getReplaceMyDesignCard(), vObject.getReplaceChipPinEnableCard(), vObject.getReplaceOTPDevice(), vObject.getDuplicatePin(),
				vObject.getDuplicatePassbook(), vObject.getDuplicateStatement(), vObject.getStopPaymentCheque(), vObject.getStopPaymentEcs(), vObject.getDdCancelation(),
				vObject.getDdIssuance(), vObject.getDdRevalidatin(), vObject.getDdDuplicate(), vObject.getAdditonalChqBookLeavesNt(), vObject.getAdditonalChqBookLeaves(), vObject.getAdditonalChequeBook(),
				vObject.getValueAddedSMSAlert(), vObject.getValueAddedSMSAlertFee(), vObject.getBalanceCerificate(), vObject.getAddressConfirmation(),
				vObject.getSingatureVerifications(), vObject.getPhotoAttestation(),vObject.getAccountsProductStatusNt(),vObject.getAccountsProductStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator() ,vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(), 
				vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(AccountsProductVb vObject){
		String query = "Delete From ACCOUNTS_PRODUCT	Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(AccountsProductVb vObject){
		String query = "Delete From ACCOUNTS_PRODUCT_PEND Where COUNTRY = ? AND LE_BOOK = ? AND PRODUCT_CODE = ? AND CURRENCY = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getProductCode(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected String frameErrorMessage(AccountsProductVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY: " + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK: " + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",PRODUCT_CODE: " + vObject.getProductCode();
			strErrMsg =  strErrMsg + ",CURRENCY: " + vObject.getCurrency();
			
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	
	@Override
	protected String getAuditString(AccountsProductVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getCountry() != null)
		    strAudit.append(vObject.getCountry().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getLeBook() != null)
		    strAudit.append(vObject.getLeBook().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getProductCode() != null)
			strAudit.append(vObject.getProductCode().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCurrency() != null)
			strAudit.append(vObject.getCurrency().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getInterestBasisNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getInterestBasis());
		strAudit.append("!|#");
		
		if(vObject.getInterestType() != null)
			strAudit.append(vObject.getInterestType().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getInterestRateChargeId() != null)
			strAudit.append(vObject.getInterestRateChargeId().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getTaxInterestRate() != null)
			strAudit.append(vObject.getTaxInterestRate().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getBalTypeNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getBalType());
		strAudit.append("!|#");
		
		if(vObject.getMinStartDate() != null)
			strAudit.append(vObject.getMinStartDate().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getMaxEndDate() != null)
			strAudit.append(vObject.getMaxEndDate().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getOpenMonth() != null)
			strAudit.append(vObject.getOpenMonth().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getCloseMonth() != null)
			strAudit.append(vObject.getCloseMonth().trim());
		else
		    strAudit.append("NULL");
		strAudit.append("!|#");
		
		if(vObject.getAverageBalances() != null)
				strAudit.append(vObject.getAverageBalances().trim());
		strAudit.append("!|#");
		if(vObject.getAverageBalances() != null)
			strAudit.append(vObject.getAverageBalancesFee().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAccountsService() != null)
			strAudit.append(vObject.getAccountsService().trim());
		else
			strAudit.append("NULL");		
		strAudit.append("!|#");
		if(vObject.getAccountsServiceFee() != null)
			strAudit.append(vObject.getAccountsServiceFee().trim());
		else
			strAudit.append("NULL");		
		strAudit.append("!|#");
		if(vObject.getFreeCheckBookPeriod() != null)
			strAudit.append(vObject.getFreeCheckBookPeriod().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getFreeCheckBookLeavesNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getFreeCheckBookLeaves());
		strAudit.append("!|#");
		if(vObject.getIssuePrimaryCard() != null)
			strAudit.append(vObject.getIssuePrimaryCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getIssueJoinCard() != null)
			strAudit.append(vObject.getIssueJoinCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getIssueMyDesignCard() != null)
			strAudit.append(vObject.getIssueMyDesignCard().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getIssueChipPinEnableCard() != null)
			strAudit.append(vObject.getIssueChipPinEnableCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getCardAnuualPrimaryCard() != null)
			strAudit.append(vObject.getCardAnuualPrimaryCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getCardAnnualJoinCard() != null)
			strAudit.append(vObject.getCardAnnualJoinCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAccountCloserCharge() != null)
			strAudit.append(vObject.getAccountCloserCharge().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getOtpIssue() != null)
			strAudit.append(vObject.getOtpIssue().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getOurBankAtm() != null)
			strAudit.append(vObject.getOurBankAtm().trim());
		else
			strAudit.append("NULL");		
		strAudit.append("!|#");
		if(vObject.getOtherBankAtm() != null)
			strAudit.append(vObject.getOtherBankAtm().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getCashWithdrawalCountry() != null)
			strAudit.append(vObject.getCashWithdrawalCountry().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getCashWithdrawalIntnl() != null)
			strAudit.append(vObject.getCashWithdrawalIntnl().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getBalanceEnquiryCountry() != null)
			strAudit.append(vObject.getBalanceEnquiryCountry().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getBalanceEnquiryIntnl() != null)
			strAudit.append(vObject.getBalanceEnquiryIntnl().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getCcmIntnlDebitCardTrans() != null)
			strAudit.append(vObject.getCcmIntnlDebitCardTrans().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getOutwardCheque() != null)
			strAudit.append(vObject.getOutwardCheque().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getInwardCheque() != null)
			strAudit.append(vObject.getInwardCheque().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getEcsDebit() != null)
			strAudit.append(vObject.getEcsDebit().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getNoOfTransaction() != null)
			strAudit.append(vObject.getNoOfTransaction().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getTransactionAmount() != null)
			strAudit.append(vObject.getTransactionAmount().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getFeesOnCashTransaction() != null)
			strAudit.append(vObject.getFeesOnCashTransaction().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getMaxAMount() != null)
			strAudit.append(vObject.getMaxAMount().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getChequeCollections() != null)
			strAudit.append(vObject.getChequeCollections().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getRtgsFundTransfers() != null)
			strAudit.append(vObject.getRtgsFundTransfers().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getNeftFundTransfers() != null)
			strAudit.append(vObject.getNeftFundTransfers().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getReplacePrimaryCard() != null)
			strAudit.append(vObject.getReplacePrimaryCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getReplaceJoinCard() != null)
			strAudit.append(vObject.getReplaceJoinCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getReplaceMyDesignCard() != null)
			strAudit.append(vObject.getReplaceMyDesignCard().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getReplaceChipPinEnableCard() != null)
			strAudit.append(vObject.getReplaceChipPinEnableCard(). trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getReplaceOTPDevice() != null)
			strAudit.append(vObject.getReplaceOTPDevice().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDuplicatePin() != null)
			strAudit.append(vObject.getDuplicatePin().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDuplicatePassbook() != null)
			strAudit.append(vObject.getDuplicatePassbook().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDuplicateStatement() != null)
			strAudit.append(vObject.getDuplicateStatement().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStopPaymentCheque() != null)
			strAudit.append(vObject.getStopPaymentCheque().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStopPaymentEcs() != null)
			strAudit.append(vObject.getStopPaymentEcs().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDdCancelation() != null)
			strAudit.append(vObject.getDdCancelation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDdRevalidatin() != null)
			strAudit.append(vObject.getDdRevalidatin().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDdDuplicate() != null)
			strAudit.append(vObject.getDdDuplicate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getAdditonalChqBookLeavesNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getAdditonalChqBookLeaves());
		strAudit.append("!|#");
		if(vObject.getAdditonalChequeBook() != null)
			strAudit.append(vObject.getAdditonalChequeBook().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getValueAddedSMSAlert() != null)
			strAudit.append(vObject.getValueAddedSMSAlert().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getValueAddedSMSAlertFee() != null)
			strAudit.append(vObject.getValueAddedSMSAlertFee().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getBalanceCerificate() != null)
			strAudit.append(vObject.getBalanceCerificate().trim()) ;
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAddressConfirmation() != null)
			strAudit.append(vObject.getAddressConfirmation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getSingatureVerifications() != null)
			strAudit.append(vObject.getSingatureVerifications().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getPhotoAttestation() != null)
			strAudit.append(vObject.getPhotoAttestation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getAccountsProductStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getAccountsProductStatus());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		
		if(vObject.getRecordIndicator()== -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
	
		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getDdIssuance() != null  && !vObject.getDdIssuance().equalsIgnoreCase(""))
			strAudit.append(vObject.getDdIssuance().trim());
		else
			strAudit.append("NULL");		
		strAudit.append("!|#");
		return strAudit.toString();
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "AccountsProduct";
		serviceDesc = CommonUtils.getResourceManger().getString("accountsProduct");
		tableName = "ACCOUNTS_PRODUCT";
		childTableName = "ACCOUNTS_PRODUCT";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}