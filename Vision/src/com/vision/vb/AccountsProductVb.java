package com.vision.vb;

public class AccountsProductVb extends CommonVb  {
	private String country = "";
	private String leBook = "";
	private String productCode  = "";
	private String productCodeDesc  = "";
	private String currency = "";
	private int accountsProductStatusNt = 1;
	private int accountsProductStatus = -1;	
	private int interestBasisNt = 0;
	private int interestBasis = -1;
	private String interestType = "FX";
	private String interestRateChargeId = "";
	private String interestRateChargeIdDesc = "";
	private String taxInterestRate = "";
	private int balTypeNt = 214;
	private int balType = -1;
	private String minStartDate = "";
	private String maxEndDate = "";
	private String openMonth = "N";
	private String closeMonth = "N";
	private String averageBalances = "";
	private String averageBalancesFee = "";
	private String accountsService = "";
	private String accountsServiceFee = "";
	private String freeCheckBookPeriod = "";
	private int freeCheckBookLeavesNt = 213;
	private int freeCheckBookLeaves = -1;
	private String issuePrimaryCard = "";
	private String issueJoinCard = "";
	private String issueMyDesignCard = "";
	private String issueChipPinEnableCard = "";
	private String cardAnuualPrimaryCard = "";
	private String cardAnnualJoinCard = "";
	private String accountCloserCharge = "";
	private String otpIssue = "";
	private String ourBankAtm = "";
	private String otherBankAtm = "";
	private String cashWithdrawalCountry = "";
	private String cashWithdrawalIntnl = "";
	private String balanceEnquiryCountry = "";
	private String balanceEnquiryIntnl = "";
	private String ccmIntnlDebitCardTrans = "";
	private String outwardCheque = "";
	private String inwardCheque = "";
	private String ecsDebit = "";
	private String noOfTransaction = "";
	private String transactionAmount = "";
	private String feesOnCashTransaction = "";
	private String maxAMount = "";
	private String chequeCollections = "";
	private String rtgsFundTransfers = "";
	private String neftFundTransfers = "";
	private String replacePrimaryCard = "";
	private String replaceJoinCard = "";
	private String replaceMyDesignCard = "";
	private String replaceChipPinEnableCard = "";
	private String replaceOTPDevice = "";
	private String duplicatePin = "";
	private String duplicatePassbook = "";
	private String duplicateStatement = "";
	private String stopPaymentCheque = "";
	private String stopPaymentEcs = "";
	private String ddCancelation = "";
	private String ddRevalidatin = "";
	private String ddDuplicate = "";
	private String ddIssuance = "";
	private int additonalChqBookLeavesNt = 213;
	private int additonalChqBookLeaves = -1;
	private String additonalChequeBook = "";
	private String valueAddedSMSAlert = "";
	private String valueAddedSMSAlertFee = "";
	private String balanceCerificate = "";
	private String addressConfirmation = "";
	private String singatureVerifications = "";
	private String photoAttestation = "";
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getLeBook() {
		return leBook;
	}
	public void setLeBook(String leBook) {
		this.leBook = leBook;
	}
	public String getProductCode() {
		return productCode;
	}
	public void setProductCode(String productCode) {
		this.productCode = productCode;
	}
	public String getProductCodeDesc() {
		return productCodeDesc;
	}
	public void setProductCodeDesc(String productCodeDesc) {
		this.productCodeDesc = productCodeDesc;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public int getAccountsProductStatusNt() {
		return accountsProductStatusNt;
	}
	public void setAccountsProductStatusNt(int accountsProductStatusNt) {
		this.accountsProductStatusNt = accountsProductStatusNt;
	}
	public int getAccountsProductStatus() {
		return accountsProductStatus;
	}
	public void setAccountsProductStatus(int accountsProductStatus) {
		this.accountsProductStatus = accountsProductStatus;
	}
	public int getInterestBasisNt() {
		return interestBasisNt;
	}
	public void setInterestBasisNt(int interestBasisNt) {
		this.interestBasisNt = interestBasisNt;
	}
	public int getInterestBasis() {
		return interestBasis;
	}
	public void setInterestBasis(int interestBasis) {
		this.interestBasis = interestBasis;
	}
	public String getInterestType() {
		return interestType;
	}
	public void setInterestType(String interestType) {
		this.interestType = interestType;
	}
	public String getInterestRateChargeId() {
		return interestRateChargeId;
	}
	public void setInterestRateChargeId(String interestRateChargeId) {
		this.interestRateChargeId = interestRateChargeId;
	}
	public String getTaxInterestRate() {
		return taxInterestRate;
	}
	public void setTaxInterestRate(String taxInterestRate) {
		this.taxInterestRate = taxInterestRate;
	}
	public int getBalTypeNt() {
		return balTypeNt;
	}
	public void setBalTypeNt(int balTypeNt) {
		this.balTypeNt = balTypeNt;
	}
	public int getBalType() {
		return balType;
	}
	public void setBalType(int balType) {
		this.balType = balType;
	}
	public String getMinStartDate() {
		return minStartDate;
	}
	public void setMinStartDate(String minStartDate) {
		this.minStartDate = minStartDate;
	}
	public String getMaxEndDate() {
		return maxEndDate;
	}
	public void setMaxEndDate(String maxEndDate) {
		this.maxEndDate = maxEndDate;
	}
	public String getCloseMonth() {
		return closeMonth;
	}
	public void setCloseMonth(String closeMonth) {
		this.closeMonth = closeMonth;
	}
	public String getAverageBalances() {
		return averageBalances;
	}
	public void setAverageBalances(String averageBalances) {
		this.averageBalances = averageBalances;
	}
	public String getAverageBalancesFee() {
		return averageBalancesFee;
	}
	public void setAverageBalancesFee(String averageBalancesFee) {
		this.averageBalancesFee = averageBalancesFee;
	}
	public String getAccountsService() {
		return accountsService;
	}
	public void setAccountsService(String accountsService) {
		this.accountsService = accountsService;
	}
	public String getAccountsServiceFee() {
		return accountsServiceFee;
	}
	public void setAccountsServiceFee(String accountsServiceFee) {
		this.accountsServiceFee = accountsServiceFee;
	}
	public String getFreeCheckBookPeriod() {
		return freeCheckBookPeriod;
	}
	public void setFreeCheckBookPeriod(String freeCheckBookPeriod) {
		this.freeCheckBookPeriod = freeCheckBookPeriod;
	}
	public int getFreeCheckBookLeavesNt() {
		return freeCheckBookLeavesNt;
	}
	public void setFreeCheckBookLeavesNt(int freeCheckBookLeavesNt) {
		this.freeCheckBookLeavesNt = freeCheckBookLeavesNt;
	}
	public int getFreeCheckBookLeaves() {
		return freeCheckBookLeaves;
	}
	public void setFreeCheckBookLeaves(int freeCheckBookLeaves) {
		this.freeCheckBookLeaves = freeCheckBookLeaves;
	}
	public String getIssuePrimaryCard() {
		return issuePrimaryCard;
	}
	public void setIssuePrimaryCard(String issuePrimaryCard) {
		this.issuePrimaryCard = issuePrimaryCard;
	}
	public String getIssueJoinCard() {
		return issueJoinCard;
	}
	public void setIssueJoinCard(String issueJoinCard) {
		this.issueJoinCard = issueJoinCard;
	}
	public String getIssueMyDesignCard() {
		return issueMyDesignCard;
	}
	public void setIssueMyDesignCard(String issueMyDesignCard) {
		this.issueMyDesignCard = issueMyDesignCard;
	}
	public String getIssueChipPinEnableCard() {
		return issueChipPinEnableCard;
	}
	public void setIssueChipPinEnableCard(String issueChipPinEnableCard) {
		this.issueChipPinEnableCard = issueChipPinEnableCard;
	}
	public String getCardAnuualPrimaryCard() {
		return cardAnuualPrimaryCard;
	}
	public void setCardAnuualPrimaryCard(String cardAnuualPrimaryCard) {
		this.cardAnuualPrimaryCard = cardAnuualPrimaryCard;
	}
	public String getCardAnnualJoinCard() {
		return cardAnnualJoinCard;
	}
	public void setCardAnnualJoinCard(String cardAnnualJoinCard) {
		this.cardAnnualJoinCard = cardAnnualJoinCard;
	}
	public String getAccountCloserCharge() {
		return accountCloserCharge;
	}
	public void setAccountCloserCharge(String accountCloserCharge) {
		this.accountCloserCharge = accountCloserCharge;
	}
	public String getOurBankAtm() {
		return ourBankAtm;
	}
	public void setOurBankAtm(String ourBankAtm) {
		this.ourBankAtm = ourBankAtm;
	}
	public String getOtherBankAtm() {
		return otherBankAtm;
	}
	public void setOtherBankAtm(String otherBankAtm) {
		this.otherBankAtm = otherBankAtm;
	}
	public String getCashWithdrawalCountry() {
		return cashWithdrawalCountry;
	}
	public void setCashWithdrawalCountry(String cashWithdrawalCountry) {
		this.cashWithdrawalCountry = cashWithdrawalCountry;
	}
	public String getCashWithdrawalIntnl() {
		return cashWithdrawalIntnl;
	}
	public void setCashWithdrawalIntnl(String cashWithdrawalIntnl) {
		this.cashWithdrawalIntnl = cashWithdrawalIntnl;
	}
	public String getBalanceEnquiryCountry() {
		return balanceEnquiryCountry;
	}
	public void setBalanceEnquiryCountry(String balanceEnquiryCountry) {
		this.balanceEnquiryCountry = balanceEnquiryCountry;
	}
	public String getBalanceEnquiryIntnl() {
		return balanceEnquiryIntnl;
	}
	public void setBalanceEnquiryIntnl(String balanceEnquiryIntnl) {
		this.balanceEnquiryIntnl = balanceEnquiryIntnl;
	}
	public String getCcmIntnlDebitCardTrans() {
		return ccmIntnlDebitCardTrans;
	}
	public void setCcmIntnlDebitCardTrans(String ccmIntnlDebitCardTrans) {
		this.ccmIntnlDebitCardTrans = ccmIntnlDebitCardTrans;
	}
	public String getOutwardCheque() {
		return outwardCheque;
	}
	public void setOutwardCheque(String outwardCheque) {
		this.outwardCheque = outwardCheque;
	}
	public String getInwardCheque() {
		return inwardCheque;
	}
	public void setInwardCheque(String inwardCheque) {
		this.inwardCheque = inwardCheque;
	}
	public String getEcsDebit() {
		return ecsDebit;
	}
	public void setEcsDebit(String ecsDebit) {
		this.ecsDebit = ecsDebit;
	}
	public String getNoOfTransaction() {
		return noOfTransaction;
	}
	public void setNoOfTransaction(String noOfTransaction) {
		this.noOfTransaction = noOfTransaction;
	}
	public String getTransactionAmount() {
		return transactionAmount;
	}
	public void setTransactionAmount(String transactionAmount) {
		this.transactionAmount = transactionAmount;
	}
	public String getFeesOnCashTransaction() {
		return feesOnCashTransaction;
	}
	public void setFeesOnCashTransaction(String feesOnCashTransaction) {
		this.feesOnCashTransaction = feesOnCashTransaction;
	}
	public String getMaxAMount() {
		return maxAMount;
	}
	public void setMaxAMount(String maxAMount) {
		this.maxAMount = maxAMount;
	}
	public String getChequeCollections() {
		return chequeCollections;
	}
	public void setChequeCollections(String chequeCollections) {
		this.chequeCollections = chequeCollections;
	}
	public String getNeftFundTransfers() {
		return neftFundTransfers;
	}
	public void setNeftFundTransfers(String neftFundTransfers) {
		this.neftFundTransfers = neftFundTransfers;
	}
	public String getReplacePrimaryCard() {
		return replacePrimaryCard;
	}
	public void setReplacePrimaryCard(String replacePrimaryCard) {
		this.replacePrimaryCard = replacePrimaryCard;
	}
	public String getReplaceJoinCard() {
		return replaceJoinCard;
	}
	public void setReplaceJoinCard(String replaceJoinCard) {
		this.replaceJoinCard = replaceJoinCard;
	}
	public String getReplaceMyDesignCard() {
		return replaceMyDesignCard;
	}
	public void setReplaceMyDesignCard(String replaceMyDesignCard) {
		this.replaceMyDesignCard = replaceMyDesignCard;
	}
	public String getReplaceChipPinEnableCard() {
		return replaceChipPinEnableCard;
	}
	public void setReplaceChipPinEnableCard(String replaceChipPinEnableCard) {
		this.replaceChipPinEnableCard = replaceChipPinEnableCard;
	}
	public String getReplaceOTPDevice() {
		return replaceOTPDevice;
	}
	public void setReplaceOTPDevice(String replaceOTPDevice) {
		this.replaceOTPDevice = replaceOTPDevice;
	}
	public String getDuplicatePin() {
		return duplicatePin;
	}
	public void setDuplicatePin(String duplicatePin) {
		this.duplicatePin = duplicatePin;
	}
	public String getDuplicateStatement() {
		return duplicateStatement;
	}
	public void setDuplicateStatement(String duplicateStatement) {
		this.duplicateStatement = duplicateStatement;
	}
	public String getStopPaymentCheque() {
		return stopPaymentCheque;
	}
	public void setStopPaymentCheque(String stopPaymentCheque) {
		this.stopPaymentCheque = stopPaymentCheque;
	}
	public String getStopPaymentEcs() {
		return stopPaymentEcs;
	}
	public void setStopPaymentEcs(String stopPaymentEcs) {
		this.stopPaymentEcs = stopPaymentEcs;
	}
	public String getDdCancelation() {
		return ddCancelation;
	}
	public void setDdCancelation(String ddCancelation) {
		this.ddCancelation = ddCancelation;
	}
	public String getDdRevalidatin() {
		return ddRevalidatin;
	}
	public void setDdRevalidatin(String ddRevalidatin) {
		this.ddRevalidatin = ddRevalidatin;
	}
	public String getDdDuplicate() {
		return ddDuplicate;
	}
	public void setDdDuplicate(String ddDuplicate) {
		this.ddDuplicate = ddDuplicate;
	}
	public int getAdditonalChqBookLeavesNt() {
		return additonalChqBookLeavesNt;
	}
	public void setAdditonalChqBookLeavesNt(int additonalChqBookLeavesNt) {
		this.additonalChqBookLeavesNt = additonalChqBookLeavesNt;
	}
	public int getAdditonalChqBookLeaves() {
		return additonalChqBookLeaves;
	}
	public void setAdditonalChqBookLeaves(int additonalChqBookLeaves) {
		this.additonalChqBookLeaves = additonalChqBookLeaves;
	}
	public String getAdditonalChequeBook() {
		return additonalChequeBook;
	}
	public void setAdditonalChequeBook(String additonalChequeBook) {
		this.additonalChequeBook = additonalChequeBook;
	}
	public String getValueAddedSMSAlert() {
		return valueAddedSMSAlert;
	}
	public void setValueAddedSMSAlert(String valueAddedSMSAlert) {
		this.valueAddedSMSAlert = valueAddedSMSAlert;
	}
	public String getValueAddedSMSAlertFee() {
		return valueAddedSMSAlertFee;
	}
	public void setValueAddedSMSAlertFee(String valueAddedSMSAlertFee) {
		this.valueAddedSMSAlertFee = valueAddedSMSAlertFee;
	}
	public String getBalanceCerificate() {
		return balanceCerificate;
	}
	public void setBalanceCerificate(String balanceCerificate) {
		this.balanceCerificate = balanceCerificate;
	}
	public String getAddressConfirmation() {
		return addressConfirmation;
	}
	public void setAddressConfirmation(String addressConfirmation) {
		this.addressConfirmation = addressConfirmation;
	}
	public String getSingatureVerifications() {
		return singatureVerifications;
	}
	public void setSingatureVerifications(String singatureVerifications) {
		this.singatureVerifications = singatureVerifications;
	}
	public String getPhotoAttestation() {
		return photoAttestation;
	}
	public void setPhotoAttestation(String photoAttestation) {
		this.photoAttestation = photoAttestation;
	}
	public String getOpenMonth() {
		return openMonth;
	}
	public void setOpenMonth(String openMonth) {
		this.openMonth = openMonth;
	}
	public String getOtpIssue() {
		return otpIssue;
	}
	public void setOtpIssue(String otpIssue) {
		this.otpIssue = otpIssue;
	}
	public String getInterestRateChargeIdDesc() {
		return interestRateChargeIdDesc;
	}
	public void setInterestRateChargeIdDesc(String interestRateChargeIdDesc) {
		this.interestRateChargeIdDesc = interestRateChargeIdDesc;
	}
	public String getRtgsFundTransfers() {
		return rtgsFundTransfers;
	}
	public void setRtgsFundTransfers(String rtgsFundTransfers) {
		this.rtgsFundTransfers = rtgsFundTransfers;
	}
	public String getDuplicatePassbook() {
		return duplicatePassbook;
	}
	public void setDuplicatePassbook(String duplicatePassbook) {
		this.duplicatePassbook = duplicatePassbook;
	}
	public String getDdIssuance() {
		return ddIssuance;
	}
	public void setDdIssuance(String ddIssuance) {
		this.ddIssuance = ddIssuance;
	}	
}
