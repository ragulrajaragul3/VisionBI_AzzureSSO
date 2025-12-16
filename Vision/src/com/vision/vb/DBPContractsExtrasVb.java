package com.vision.vb;

public class DBPContractsExtrasVb extends CommonVb{
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	contractSeqNumber = "";
	private String  contractId = "";
	private String  customerId = "";
	private String  customerName = "";
	private int		dbpStatusAt = 0;
	private String	dbpStatus = "";
	private String	originalValue = ""; 
	private String	originalValueDescription = "";
	private String	correctValue = ""; 
	private int		errorCount = 0;
	private String	numberOfUnits="";
	private String	strikePrice="";
	private String	vega="";
	private String	gamma="";
	private String	delta="";
	private int		optionTypeAt=0;
	private String	optionType="-1";
	private int		putCallIndAt=0;
	private String	putCallInd="-1";
	private int		hedgeTradingIndAt=0;
	private String	hedgeTradingInd="-1";
	private int		portfolioTypeAt=0;
	private String	portfolioType="-1";
	private String	volatilityIndexBasket="";
	private String	undlyVolIndexBasket="";
	private String	underlying="";
	private String	tradeRefNo="";
	private int		tradeProductStatusAt=0;
	private String	tradeProductStatus="-1";
	private String	optionDescription="";
	private String	traderId="";
	private String	purpose="";
	private String	underlyingMaturityDate="";
	private String	underlyingStartDate="";
	private String	yield="";
	private String	hedgePAndL="";
	private String	agent="";
	private String	commisssonCcy="";
	private String	cashCollateralPercentage="";
	private String	commissionPercentage="";
	private String	currentAccountNo="";
	private String	extensionDate="";
	private String	lastNegotiationDate="";
	private String	beneficiary="";
	private int		caCreditLimitAt=0;
	private String	caCreditLimit="-1";
	private String  supercedeFlag="";
	private String	creditLine="";
	private String	guarantorCreditLine="";
	private String	guarantorCustomerId="";
	private String	lcyEquivInception="";
	private String	exchangeRate="";
	private String	optionExerciseDate="";
	private String	futuresMarketPrice="";
	private String	futuresCostPrice="";
	private String	futVarMargin="";
	private int		contractAttribute1At=0;
	private String	contractAttribute1="-1";
	private int		contractAttribute2At=0;
	private String	contractAttribute2="-1";
	private int		contractAttribute3At=0;
	private String	contractAttribute3="-1";
	private int	 	borrowerCategoryCodeAT = 0;
	private String  borrowerCategoryCode = "-1";
	private int	 	purposeOfAdvanceAT = 0;
	private String  purposeOfAdvance = "-1";
	private int	 	typeOfAdvanceAT = 0;
	private String  typeOfAdvance = "-1";
	private int	 	natureOfAdvanceAT = 0;
	private String  natureOfAdvance = "-1";
	private int	 	guaranteeCoverCodeAT = 0;
	private String  guaranteeCoverCode = "-1";
	private int	 	performanceClassAT = 0;
	private String  performanceClass = "-1";
	
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getContractSeqNumber() {
		return contractSeqNumber;
	}
	public void setContractSeqNumber(String contractSeqNumber) {
		this.contractSeqNumber = contractSeqNumber;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public int getDbpStatusAt() {
		return dbpStatusAt;
	}
	public void setDbpStatusAt(int dbpStatusAt) {
		this.dbpStatusAt = dbpStatusAt;
	}
	public String getDbpStatus() {
		return dbpStatus;
	}
	public void setDbpStatus(String dbpStatus) {
		this.dbpStatus = dbpStatus;
	}
	public String getOriginalValue() {
		return originalValue;
	}
	public void setOriginalValue(String originalValue) {
		this.originalValue = originalValue;
	}
	public String getOriginalValueDescription() {
		return originalValueDescription;
	}
	public void setOriginalValueDescription(String originalValueDescription) {
		this.originalValueDescription = originalValueDescription;
	}
	public String getCorrectValue() {
		return correctValue;
	}
	public void setCorrectValue(String correctValue) {
		this.correctValue = correctValue;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getNumberOfUnits() {
		return numberOfUnits;
	}
	public void setNumberOfUnits(String numberOfUnits) {
		this.numberOfUnits = numberOfUnits;
	}
	public String getStrikePrice() {
		return strikePrice;
	}
	public void setStrikePrice(String strikePrice) {
		this.strikePrice = strikePrice;
	}
	public String getVega() {
		return vega;
	}
	public void setVega(String vega) {
		this.vega = vega;
	}
	public String getGamma() {
		return gamma;
	}
	public void setGamma(String gamma) {
		this.gamma = gamma;
	}
	public String getDelta() {
		return delta;
	}
	public void setDelta(String delta) {
		this.delta = delta;
	}
	public int getOptionTypeAt() {
		return optionTypeAt;
	}
	public void setOptionTypeAt(int optionTypeAt) {
		this.optionTypeAt = optionTypeAt;
	}
	public String getOptionType() {
		return optionType;
	}
	public void setOptionType(String optionType) {
		this.optionType = optionType;
	}
	public int getPutCallIndAt() {
		return putCallIndAt;
	}
	public void setPutCallIndAt(int putCallIndAt) {
		this.putCallIndAt = putCallIndAt;
	}
	public String getPutCallInd() {
		return putCallInd;
	}
	public void setPutCallInd(String putCallInd) {
		this.putCallInd = putCallInd;
	}
	public int getHedgeTradingIndAt() {
		return hedgeTradingIndAt;
	}
	public void setHedgeTradingIndAt(int hedgeTradingIndAt) {
		this.hedgeTradingIndAt = hedgeTradingIndAt;
	}
	public String getHedgeTradingInd() {
		return hedgeTradingInd;
	}
	public void setHedgeTradingInd(String hedgeTradingInd) {
		this.hedgeTradingInd = hedgeTradingInd;
	}
	public int getPortfolioTypeAt() {
		return portfolioTypeAt;
	}
	public void setPortfolioTypeAt(int portfolioTypeAt) {
		this.portfolioTypeAt = portfolioTypeAt;
	}
	public String getPortfolioType() {
		return portfolioType;
	}
	public void setPortfolioType(String portfolioType) {
		this.portfolioType = portfolioType;
	}
	public String getVolatilityIndexBasket() {
		return volatilityIndexBasket;
	}
	public void setVolatilityIndexBasket(String volatilityIndexBasket) {
		this.volatilityIndexBasket = volatilityIndexBasket;
	}
	public String getUndlyVolIndexBasket() {
		return undlyVolIndexBasket;
	}
	public void setUndlyVolIndexBasket(String undlyVolIndexBasket) {
		this.undlyVolIndexBasket = undlyVolIndexBasket;
	}
	public String getUnderlying() {
		return underlying;
	}
	public void setUnderlying(String underlying) {
		this.underlying = underlying;
	}
	public String getTradeRefNo() {
		return tradeRefNo;
	}
	public void setTradeRefNo(String tradeRefNo) {
		this.tradeRefNo = tradeRefNo;
	}
	public int getTradeProductStatusAt() {
		return tradeProductStatusAt;
	}
	public void setTradeProductStatusAt(int tradeProductStatusAt) {
		this.tradeProductStatusAt = tradeProductStatusAt;
	}
	public String getTradeProductStatus() {
		return tradeProductStatus;
	}
	public void setTradeProductStatus(String tradeProductStatus) {
		this.tradeProductStatus = tradeProductStatus;
	}
	public String getOptionDescription() {
		return optionDescription;
	}
	public void setOptionDescription(String optionDescription) {
		this.optionDescription = optionDescription;
	}
	public String getTraderId() {
		return traderId;
	}
	public void setTraderId(String traderId) {
		this.traderId = traderId;
	}
	public String getPurpose() {
		return purpose;
	}
	public void setPurpose(String purpose) {
		this.purpose = purpose;
	}
	public String getUnderlyingMaturityDate() {
		return underlyingMaturityDate;
	}
	public void setUnderlyingMaturityDate(String underlyingMaturityDate) {
		this.underlyingMaturityDate = underlyingMaturityDate;
	}
	public String getUnderlyingStartDate() {
		return underlyingStartDate;
	}
	public void setUnderlyingStartDate(String underlyingStartDate) {
		this.underlyingStartDate = underlyingStartDate;
	}
	public String getYield() {
		return yield;
	}
	public void setYield(String yield) {
		this.yield = yield;
	}
	public String getHedgePAndL() {
		return hedgePAndL;
	}
	public void setHedgePAndL(String hedgePAndL) {
		this.hedgePAndL = hedgePAndL;
	}
	public String getAgent() {
		return agent;
	}
	public void setAgent(String agent) {
		this.agent = agent;
	}
	public String getCommisssonCcy() {
		return commisssonCcy;
	}
	public void setCommisssonCcy(String commisssonCcy) {
		this.commisssonCcy = commisssonCcy;
	}
	public String getCashCollateralPercentage() {
		return cashCollateralPercentage;
	}
	public void setCashCollateralPercentage(String cashCollateralPercentage) {
		this.cashCollateralPercentage = cashCollateralPercentage;
	}
	public String getCommissionPercentage() {
		return commissionPercentage;
	}
	public void setCommissionPercentage(String commissionPercentage) {
		this.commissionPercentage = commissionPercentage;
	}
	public String getCurrentAccountNo() {
		return currentAccountNo;
	}
	public void setCurrentAccountNo(String currentAccountNo) {
		this.currentAccountNo = currentAccountNo;
	}
	public String getExtensionDate() {
		return extensionDate;
	}
	public void setExtensionDate(String extensionDate) {
		this.extensionDate = extensionDate;
	}
	public String getLastNegotiationDate() {
		return lastNegotiationDate;
	}
	public void setLastNegotiationDate(String lastNegotiationDate) {
		this.lastNegotiationDate = lastNegotiationDate;
	}
	public String getBeneficiary() {
		return beneficiary;
	}
	public void setBeneficiary(String beneficiary) {
		this.beneficiary = beneficiary;
	}
	public int getCaCreditLimitAt() {
		return caCreditLimitAt;
	}
	public void setCaCreditLimitAt(int caCreditLimitAt) {
		this.caCreditLimitAt = caCreditLimitAt;
	}
	public String getCaCreditLimit() {
		return caCreditLimit;
	}
	public void setCaCreditLimit(String caCreditLimit) {
		this.caCreditLimit = caCreditLimit;
	}
	public String getSupercedeFlag() {
		return supercedeFlag;
	}
	public void setSupercedeFlag(String supercedeFlag) {
		this.supercedeFlag = supercedeFlag;
	}
	public String getCreditLine() {
		return creditLine;
	}
	public void setCreditLine(String creditLine) {
		this.creditLine = creditLine;
	}
	public String getGuarantorCreditLine() {
		return guarantorCreditLine;
	}
	public void setGuarantorCreditLine(String guarantorCreditLine) {
		this.guarantorCreditLine = guarantorCreditLine;
	}
	public String getGuarantorCustomerId() {
		return guarantorCustomerId;
	}
	public void setGuarantorCustomerId(String guarantorCustomerId) {
		this.guarantorCustomerId = guarantorCustomerId;
	}
	public String getLcyEquivInception() {
		return lcyEquivInception;
	}
	public void setLcyEquivInception(String lcyEquivInception) {
		this.lcyEquivInception = lcyEquivInception;
	}
	public String getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public String getOptionExerciseDate() {
		return optionExerciseDate;
	}
	public void setOptionExerciseDate(String optionExerciseDate) {
		this.optionExerciseDate = optionExerciseDate;
	}
	public String getFuturesMarketPrice() {
		return futuresMarketPrice;
	}
	public void setFuturesMarketPrice(String futuresMarketPrice) {
		this.futuresMarketPrice = futuresMarketPrice;
	}
	public String getFuturesCostPrice() {
		return futuresCostPrice;
	}
	public void setFuturesCostPrice(String futuresCostPrice) {
		this.futuresCostPrice = futuresCostPrice;
	}
	public String getFutVarMargin() {
		return futVarMargin;
	}
	public void setFutVarMargin(String futVarMargin) {
		this.futVarMargin = futVarMargin;
	}
	public int getContractAttribute1At() {
		return contractAttribute1At;
	}
	public void setContractAttribute1At(int contractAttribute1At) {
		this.contractAttribute1At = contractAttribute1At;
	}
	public String getContractAttribute1() {
		return contractAttribute1;
	}
	public void setContractAttribute1(String contractAttribute1) {
		this.contractAttribute1 = contractAttribute1;
	}
	public int getContractAttribute2At() {
		return contractAttribute2At;
	}
	public void setContractAttribute2At(int contractAttribute2At) {
		this.contractAttribute2At = contractAttribute2At;
	}
	public String getContractAttribute2() {
		return contractAttribute2;
	}
	public void setContractAttribute2(String contractAttribute2) {
		this.contractAttribute2 = contractAttribute2;
	}
	public int getContractAttribute3At() {
		return contractAttribute3At;
	}
	public void setContractAttribute3At(int contractAttribute3At) {
		this.contractAttribute3At = contractAttribute3At;
	}
	public String getContractAttribute3() {
		return contractAttribute3;
	}
	public void setContractAttribute3(String contractAttribute3) {
		this.contractAttribute3 = contractAttribute3;
	}
	public int getBorrowerCategoryCodeAT() {
		return borrowerCategoryCodeAT;
	}
	public void setBorrowerCategoryCodeAT(int borrowerCategoryCodeAT) {
		this.borrowerCategoryCodeAT = borrowerCategoryCodeAT;
	}
	public String getBorrowerCategoryCode() {
		return borrowerCategoryCode;
	}
	public void setBorrowerCategoryCode(String borrowerCategoryCode) {
		this.borrowerCategoryCode = borrowerCategoryCode;
	}
	public int getPurposeOfAdvanceAT() {
		return purposeOfAdvanceAT;
	}
	public void setPurposeOfAdvanceAT(int purposeOfAdvanceAT) {
		this.purposeOfAdvanceAT = purposeOfAdvanceAT;
	}
	public String getPurposeOfAdvance() {
		return purposeOfAdvance;
	}
	public void setPurposeOfAdvance(String purposeOfAdvance) {
		this.purposeOfAdvance = purposeOfAdvance;
	}
	public int getTypeOfAdvanceAT() {
		return typeOfAdvanceAT;
	}
	public void setTypeOfAdvanceAT(int typeOfAdvanceAT) {
		this.typeOfAdvanceAT = typeOfAdvanceAT;
	}
	public String getTypeOfAdvance() {
		return typeOfAdvance;
	}
	public void setTypeOfAdvance(String typeOfAdvance) {
		this.typeOfAdvance = typeOfAdvance;
	}
	public int getNatureOfAdvanceAT() {
		return natureOfAdvanceAT;
	}
	public void setNatureOfAdvanceAT(int natureOfAdvanceAT) {
		this.natureOfAdvanceAT = natureOfAdvanceAT;
	}
	public String getNatureOfAdvance() {
		return natureOfAdvance;
	}
	public void setNatureOfAdvance(String natureOfAdvance) {
		this.natureOfAdvance = natureOfAdvance;
	}
	public int getGuaranteeCoverCodeAT() {
		return guaranteeCoverCodeAT;
	}
	public void setGuaranteeCoverCodeAT(int guaranteeCoverCodeAT) {
		this.guaranteeCoverCodeAT = guaranteeCoverCodeAT;
	}
	public String getGuaranteeCoverCode() {
		return guaranteeCoverCode;
	}
	public void setGuaranteeCoverCode(String guaranteeCoverCode) {
		this.guaranteeCoverCode = guaranteeCoverCode;
	}
	public int getPerformanceClassAT() {
		return performanceClassAT;
	}
	public void setPerformanceClassAT(int performanceClassAT) {
		this.performanceClassAT = performanceClassAT;
	}
	public String getPerformanceClass() {
		return performanceClass;
	}
	public void setPerformanceClass(String performanceClass) {
		this.performanceClass = performanceClass;
	}		

}
