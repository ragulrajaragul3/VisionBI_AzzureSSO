package com.vision.vb;

public class FrlMemoMappingsVb extends CommonVb{
	private String	frlLine = "";
	private String frlLineDesc = "";
	private String	mappingSequence ="";
	private int	balTypeNt =  0;
	private int	balType =  -1;
	private String	frlLineStart = "";
	private String  frlLineStartDesc = "";
	private String	frlLineEnd = "";
	private String  frlLineEndDesc = "";
	private String	sourceBalType =  "";
	private String	officeAccountStart = "";
	private String	officeAccountEnd =  "";
	private	String	officeAccountStartDesc ="";
	private	String	officeAccountEndDesc ="";
	private String	mrlLine = "";
	private String	mrlLineDesc = "";
	private String	productAttributeLevel  = "";
	private String	productAttributeLevelDesc  = "";
	private String	productAttribute = "";
	private String	country = "";
	private String	leBook = "";
	private String	bsGl = "";
	private String	bsGlDesc = "";
	private String	plGl = "";
	private String	plGlDesc = "";
	private String	glEnrichId = "";
	private String	glEnrichIdDesc = "";
	private String	currencyOperand = "";
	private String	currency = "";
	private int	cbOrgCodeAt =  0;
	private String	cbOrgCode = "";
	private int	cbEconomicActCodeAt =  0;
	private String	cbEconomicActCode = "";
	private String	domicileOperand = "";
	private String	cbDomicile = "";
	private String	nationalityOperand = "";
	private String	cbNationality = "";
	private String	residenceOperand = "";
	private String	cbResidence = "";
	private String	naicsCode =  "";
	private String	daysRemainingMatStart  =  "";
	private String	daysRemainingMatEnd =  "";
	private String	daysStartMatStart =  "";
	private String	daysStartMatEnd =  "";
	private int	sourceIdNt =  0;
	private String	sourceId =  "";
	private String	dealType = "";
	private String	dealSubType = "";
	private int	issueCategoryAt =  0;
	private String	issueCategory = "";
	private int	issueTypeAt =  0;
	private String	issueType = "";
	private int	issuePortfolioTypeAt =  0;
	private String	issuePortfolioType = "";
	private int	quotedUnquotedAt =  0;
	private String	quotedUnquoted = "";
	private int	issueGovtNongovAt =  0;
	private String	issueGovtNongov = "";
	private int	issueMarketTypeAt =  0;
	private String	issueMarketType = "";
	private int	fixedFloatingIndAt =  0;
	private String	fixedFloatingInd = "";
	private int	optionTypeAt =  0;
	private String	optionType = "";
	private int	putCallIndAt =  0;
	private String	putCallInd = "";
	private int	hedgeTradingIndAt =  0;
	private String	hedgeTradingInd = "";
	private int	portfolioTypeAt =  0;
	private String	portfolioType = "";
	private String	financialAttribute1 = "";
	private String	financialAttribute2 = "";
	private String	financialAttribute3 = "";
	private int	contractAttribute1At =  0;
	private String	contractAttribute1 = "";
	private int	contractAttribute2At =  0;
	private String	contractAttribute2 = "";
	private int	contractAttribute3At =  0;
	private String	contractAttribute3 = "";
	private int	frlMemoMapStatusNt =  0;
	private int	frlMemoMapStatus =  -1;
	private int cbOrgCode1At=0;
	private String cbOrgCode1="";
	private int cbOrgCode2At=0;
	private String cbOrgCode2="";
	private int cbOrgCode3At=0;
	private String cbOrgCode3="";
	private String cbglAccount = "";
	
	public String getCbglAccount() {
		return cbglAccount;
	}
	public void setCbglAccount(String cbglAccount) {
		this.cbglAccount = cbglAccount;
	}
	public String getFrlLine() {
		return frlLine;
	}
	public void setFrlLine(String frlLine) {
		this.frlLine = frlLine;
	}
	public String getFrlLineDesc() {
		return frlLineDesc;
	}
	public void setFrlLineDesc(String frlLineDesc) {
		this.frlLineDesc = frlLineDesc;
	}
	public String getMappingSequence() {
		return mappingSequence;
	}
	public void setMappingSequence(String mappingSequence) {
		this.mappingSequence = mappingSequence;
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
	public String getFrlLineStart() {
		return frlLineStart;
	}
	public void setFrlLineStart(String frlLineStart) {
		this.frlLineStart = frlLineStart;
	}
	public String getFrlLineStartDesc() {
		return frlLineStartDesc;
	}
	public void setFrlLineStartDesc(String frlLineStartDesc) {
		this.frlLineStartDesc = frlLineStartDesc;
	}
	public String getFrlLineEnd() {
		return frlLineEnd;
	}
	public void setFrlLineEnd(String frlLineEnd) {
		this.frlLineEnd = frlLineEnd;
	}
	public String getFrlLineEndDesc() {
		return frlLineEndDesc;
	}
	public void setFrlLineEndDesc(String frlLineEndDesc) {
		this.frlLineEndDesc = frlLineEndDesc;
	}
	public String getSourceBalType() {
		return sourceBalType;
	}
	public void setSourceBalType(String sourceBalType) {
		this.sourceBalType = sourceBalType;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getMrlLineDesc() {
		return mrlLineDesc;
	}
	public void setMrlLineDesc(String mrlLineDesc) {
		this.mrlLineDesc = mrlLineDesc;
	}
	public String getProductAttributeLevel() {
		return productAttributeLevel;
	}
	public void setProductAttributeLevel(String productAttributeLevel) {
		this.productAttributeLevel = productAttributeLevel;
	}
	public String getProductAttributeLevelDesc() {
		return productAttributeLevelDesc;
	}
	public void setProductAttributeLevelDesc(String productAttributeLevelDesc) {
		this.productAttributeLevelDesc = productAttributeLevelDesc;
	}
	public String getProductAttribute() {
		return productAttribute;
	}
	public void setProductAttribute(String productAttribute) {
		this.productAttribute = productAttribute;
	}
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
	public String getBsGl() {
		return bsGl;
	}
	public void setBsGl(String bsGl) {
		this.bsGl = bsGl;
	}
	public String getBsGlDesc() {
		return bsGlDesc;
	}
	public void setBsGlDesc(String bsGlDesc) {
		this.bsGlDesc = bsGlDesc;
	}
	public String getPlGl() {
		return plGl;
	}
	public void setPlGl(String plGl) {
		this.plGl = plGl;
	}
	public String getPlGlDesc() {
		return plGlDesc;
	}
	public void setPlGlDesc(String plGlDesc) {
		this.plGlDesc = plGlDesc;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getGlEnrichIdDesc() {
		return glEnrichIdDesc;
	}
	public void setGlEnrichIdDesc(String glEnrichIdDesc) {
		this.glEnrichIdDesc = glEnrichIdDesc;
	}
	public String getCurrencyOperand() {
		return currencyOperand;
	}
	public void setCurrencyOperand(String currencyOperand) {
		this.currencyOperand = currencyOperand;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public int getCbOrgCodeAt() {
		return cbOrgCodeAt;
	}
	public void setCbOrgCodeAt(int cbOrgCodeAt) {
		this.cbOrgCodeAt = cbOrgCodeAt;
	}
	public String getCbOrgCode() {
		return cbOrgCode;
	}
	public void setCbOrgCode(String cbOrgCode) {
		this.cbOrgCode = cbOrgCode;
	}
	public int getCbEconomicActCodeAt() {
		return cbEconomicActCodeAt;
	}
	public void setCbEconomicActCodeAt(int cbEconomicActCodeAt) {
		this.cbEconomicActCodeAt = cbEconomicActCodeAt;
	}
	public String getCbEconomicActCode() {
		return cbEconomicActCode;
	}
	public void setCbEconomicActCode(String cbEconomicActCode) {
		this.cbEconomicActCode = cbEconomicActCode;
	}
	public String getDomicileOperand() {
		return domicileOperand;
	}
	public void setDomicileOperand(String domicileOperand) {
		this.domicileOperand = domicileOperand;
	}
	public String getCbDomicile() {
		return cbDomicile;
	}
	public void setCbDomicile(String cbDomicile) {
		this.cbDomicile = cbDomicile;
	}
	public String getNationalityOperand() {
		return nationalityOperand;
	}
	public void setNationalityOperand(String nationalityOperand) {
		this.nationalityOperand = nationalityOperand;
	}
	public String getCbNationality() {
		return cbNationality;
	}
	public void setCbNationality(String cbNationality) {
		this.cbNationality = cbNationality;
	}
	public String getResidenceOperand() {
		return residenceOperand;
	}
	public void setResidenceOperand(String residenceOperand) {
		this.residenceOperand = residenceOperand;
	}
	public String getCbResidence() {
		return cbResidence;
	}
	public void setCbResidence(String cbResidence) {
		this.cbResidence = cbResidence;
	}
	public String getNaicsCode() {
		return naicsCode;
	}
	public void setNaicsCode(String naicsCode) {
		this.naicsCode = naicsCode;
	}
	public String getDaysRemainingMatStart() {
		return daysRemainingMatStart;
	}
	public void setDaysRemainingMatStart(String daysRemainingMatStart) {
		this.daysRemainingMatStart = daysRemainingMatStart;
	}
	public String getDaysRemainingMatEnd() {
		return daysRemainingMatEnd;
	}
	public void setDaysRemainingMatEnd(String daysRemainingMatEnd) {
		this.daysRemainingMatEnd = daysRemainingMatEnd;
	}
	public String getDaysStartMatStart() {
		return daysStartMatStart;
	}
	public void setDaysStartMatStart(String daysStartMatStart) {
		this.daysStartMatStart = daysStartMatStart;
	}
	public String getDaysStartMatEnd() {
		return daysStartMatEnd;
	}
	public void setDaysStartMatEnd(String daysStartMatEnd) {
		this.daysStartMatEnd = daysStartMatEnd;
	}
	public int getSourceIdNt() {
		return sourceIdNt;
	}
	public void setSourceIdNt(int sourceIdNt) {
		this.sourceIdNt = sourceIdNt;
	}
	public String getSourceId() {
		return sourceId;
	}
	public void setSourceId(String sourceId) {
		this.sourceId = sourceId;
	}
	public String getDealType() {
		return dealType;
	}
	public void setDealType(String dealType) {
		this.dealType = dealType;
	}
	public String getDealSubType() {
		return dealSubType;
	}
	public void setDealSubType(String dealSubType) {
		this.dealSubType = dealSubType;
	}
	public int getIssueCategoryAt() {
		return issueCategoryAt;
	}
	public void setIssueCategoryAt(int issueCategoryAt) {
		this.issueCategoryAt = issueCategoryAt;
	}
	public String getIssueCategory() {
		return issueCategory;
	}
	public void setIssueCategory(String issueCategory) {
		this.issueCategory = issueCategory;
	}
	public int getIssueTypeAt() {
		return issueTypeAt;
	}
	public void setIssueTypeAt(int issueTypeAt) {
		this.issueTypeAt = issueTypeAt;
	}
	public String getIssueType() {
		return issueType;
	}
	public void setIssueType(String issueType) {
		this.issueType = issueType;
	}
	public int getIssuePortfolioTypeAt() {
		return issuePortfolioTypeAt;
	}
	public void setIssuePortfolioTypeAt(int issuePortfolioTypeAt) {
		this.issuePortfolioTypeAt = issuePortfolioTypeAt;
	}
	public String getIssuePortfolioType() {
		return issuePortfolioType;
	}
	public void setIssuePortfolioType(String issuePortfolioType) {
		this.issuePortfolioType = issuePortfolioType;
	}
	public int getQuotedUnquotedAt() {
		return quotedUnquotedAt;
	}
	public void setQuotedUnquotedAt(int quotedUnquotedAt) {
		this.quotedUnquotedAt = quotedUnquotedAt;
	}
	public String getQuotedUnquoted() {
		return quotedUnquoted;
	}
	public void setQuotedUnquoted(String quotedUnquoted) {
		this.quotedUnquoted = quotedUnquoted;
	}
	public int getIssueGovtNongovAt() {
		return issueGovtNongovAt;
	}
	public void setIssueGovtNongovAt(int issueGovtNongovAt) {
		this.issueGovtNongovAt = issueGovtNongovAt;
	}
	public String getIssueGovtNongov() {
		return issueGovtNongov;
	}
	public void setIssueGovtNongov(String issueGovtNongov) {
		this.issueGovtNongov = issueGovtNongov;
	}
	public int getIssueMarketTypeAt() {
		return issueMarketTypeAt;
	}
	public void setIssueMarketTypeAt(int issueMarketTypeAt) {
		this.issueMarketTypeAt = issueMarketTypeAt;
	}
	public String getIssueMarketType() {
		return issueMarketType;
	}
	public void setIssueMarketType(String issueMarketType) {
		this.issueMarketType = issueMarketType;
	}
	public int getFixedFloatingIndAt() {
		return fixedFloatingIndAt;
	}
	public void setFixedFloatingIndAt(int fixedFloatingIndAt) {
		this.fixedFloatingIndAt = fixedFloatingIndAt;
	}
	public String getFixedFloatingInd() {
		return fixedFloatingInd;
	}
	public void setFixedFloatingInd(String fixedFloatingInd) {
		this.fixedFloatingInd = fixedFloatingInd;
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
	public String getFinancialAttribute1() {
		return financialAttribute1;
	}
	public void setFinancialAttribute1(String financialAttribute1) {
		this.financialAttribute1 = financialAttribute1;
	}
	public String getFinancialAttribute2() {
		return financialAttribute2;
	}
	public void setFinancialAttribute2(String financialAttribute2) {
		this.financialAttribute2 = financialAttribute2;
	}
	public String getFinancialAttribute3() {
		return financialAttribute3;
	}
	public void setFinancialAttribute3(String financialAttribute3) {
		this.financialAttribute3 = financialAttribute3;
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
	public int getFrlMemoMapStatusNt() {
		return frlMemoMapStatusNt;
	}
	public void setFrlMemoMapStatusNt(int frlMemoMapStatusNt) {
		this.frlMemoMapStatusNt = frlMemoMapStatusNt;
	}
	public int getFrlMemoMapStatus() {
		return frlMemoMapStatus;
	}
	public void setFrlMemoMapStatus(int frlMemoMapStatus) {
		this.frlMemoMapStatus = frlMemoMapStatus;
	}
	public String getOfficeAccountStart() {
		return officeAccountStart;
	}
	public void setOfficeAccountStart(String officeAccountStart) {
		this.officeAccountStart = officeAccountStart;
	}
	public String getOfficeAccountEnd() {
		return officeAccountEnd;
	}
	public void setOfficeAccountEnd(String officeAccountEnd) {
		this.officeAccountEnd = officeAccountEnd;
	}
	public String getOfficeAccountStartDesc() {
		return officeAccountStartDesc;
	}
	public void setOfficeAccountStartDesc(String officeAccountStartDesc) {
		this.officeAccountStartDesc = officeAccountStartDesc;
	}
	public String getOfficeAccountEndDesc() {
		return officeAccountEndDesc;
	}
	public void setOfficeAccountEndDesc(String officeAccountEndDesc) {
		this.officeAccountEndDesc = officeAccountEndDesc;
	}
	public String getCbOrgCode1() {
		return cbOrgCode1;
	}
	public void setCbOrgCode1(String cbOrgCode1) {
		this.cbOrgCode1 = cbOrgCode1;
	}
	public int getCbOrgCode1At() {
		return cbOrgCode1At;
	}
	public void setCbOrgCode1At(int cbOrgCode1At) {
		this.cbOrgCode1At = cbOrgCode1At;
	}
	public String getCbOrgCode2() {
		return cbOrgCode2;
	}
	public void setCbOrgCode2(String cbOrgCode2) {
		this.cbOrgCode2 = cbOrgCode2;
	}
	public int getCbOrgCode2At() {
		return cbOrgCode2At;
	}
	public void setCbOrgCode2At(int cbOrgCode2At) {
		this.cbOrgCode2At = cbOrgCode2At;
	}
	public String getCbOrgCode3() {
		return cbOrgCode3;
	}
	public void setCbOrgCode3(String cbOrgCode3) {
		this.cbOrgCode3 = cbOrgCode3;
	}
	public int getCbOrgCode3At() {
		return cbOrgCode3At;
	}
	public void setCbOrgCode3At(int cbOrgCode3At) {
		this.cbOrgCode3At = cbOrgCode3At;
	}
	
	

}
