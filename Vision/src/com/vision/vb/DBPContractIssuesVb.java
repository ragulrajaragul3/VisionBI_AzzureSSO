package com.vision.vb;

public class DBPContractIssuesVb extends CommonVb{
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	issueId = "";
	private String  issueCcy = "";
	private String 	issueName = "";
	private int	 	dbpStatusAt = 0;
	private String	dbpStatus = "-1";
	private String	originalValue = ""; 
	private String	originalValueDescription = "";
	private String	correctValue = ""; 
	private int	 	errorCount = 0;
	private String	nextCouponDate="";
	private String	couponRate="";
	private int	 	couponFrequencyAt=0;
	private String	couponFrequency="-1";
	private String	issueDate="";
	private String	issueType="";
	private int	 	issueCategoryAt=0;
	private String	issueCategory="-1";
	private String	issueShortName="";
	private String	issuerCode="";
	private String	issueMaturityDate="";
	private int	 	quotedUnquotedAt=0;
	private String	quotedUnquoted="-1";
	private int	 	issuePortfolioTypeAt=0;
	private String	issuePortfolioType="-1";
	private int	 	issueGovtNongovAt=0;
	private String	issueGovtNongov="-1";
	private int	 	issueMarketTypeAt=0;
	private String	issueMarketType="-1";
	private String	guarantor="";
	private int	 	couponIndexAt=0;
	private String	couponIndex="-1";
	private String	lastCouponDate="";
	private int	 	interestBasisNt=0;
	private int	 	accrualBasis=-1;
	private String	yieldBasis="";
	private int	 	issueAttribute1At=0;
	private String	issueAttribute1="-1";
	private int	 	issueAttribute2At=0;
	private String	issueAttribute2="-1";
	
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
	public String getIssueId() {
		return issueId;
	}
	public void setIssueId(String issueId) {
		this.issueId = issueId;
	}
	public String getIssueCcy() {
		return issueCcy;
	}
	public void setIssueCcy(String issueCcy) {
		this.issueCcy = issueCcy;
	}
	public String getIssueName() {
		return issueName;
	}
	public void setIssueName(String issueName) {
		this.issueName = issueName;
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
	public String getNextCouponDate() {
		return nextCouponDate;
	}
	public void setNextCouponDate(String nextCouponDate) {
		this.nextCouponDate = nextCouponDate;
	}
	public String getCouponRate() {
		return couponRate;
	}
	public void setCouponRate(String couponRate) {
		this.couponRate = couponRate;
	}
	public int getCouponFrequencyAt() {
		return couponFrequencyAt;
	}
	public void setCouponFrequencyAt(int couponFrequencyAt) {
		this.couponFrequencyAt = couponFrequencyAt;
	}
	public String getCouponFrequency() {
		return couponFrequency;
	}
	public void setCouponFrequency(String couponFrequency) {
		this.couponFrequency = couponFrequency;
	}
	public String getIssueDate() {
		return issueDate;
	}
	public void setIssueDate(String issueDate) {
		this.issueDate = issueDate;
	}
	public String getIssueType() {
		return issueType;
	}
	public void setIssueType(String issueType) {
		this.issueType = issueType;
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
	public String getIssueShortName() {
		return issueShortName;
	}
	public void setIssueShortName(String issueShortName) {
		this.issueShortName = issueShortName;
	}
	public String getIssuerCode() {
		return issuerCode;
	}
	public void setIssuerCode(String issuerCode) {
		this.issuerCode = issuerCode;
	}
	public String getIssueMaturityDate() {
		return issueMaturityDate;
	}
	public void setIssueMaturityDate(String issueMaturityDate) {
		this.issueMaturityDate = issueMaturityDate;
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
	public String getGuarantor() {
		return guarantor;
	}
	public void setGuarantor(String guarantor) {
		this.guarantor = guarantor;
	}
	public int getCouponIndexAt() {
		return couponIndexAt;
	}
	public void setCouponIndexAt(int couponIndexAt) {
		this.couponIndexAt = couponIndexAt;
	}
	public String getCouponIndex() {
		return couponIndex;
	}
	public void setCouponIndex(String couponIndex) {
		this.couponIndex = couponIndex;
	}
	public String getLastCouponDate() {
		return lastCouponDate;
	}
	public void setLastCouponDate(String lastCouponDate) {
		this.lastCouponDate = lastCouponDate;
	}
	public int getInterestBasisNt() {
		return interestBasisNt;
	}
	public void setInterestBasisNt(int interestBasisNt) {
		this.interestBasisNt = interestBasisNt;
	}
	public int getAccrualBasis() {
		return accrualBasis;
	}
	public void setAccrualBasis(int accrualBasis) {
		this.accrualBasis = accrualBasis;
	}
	public String getYieldBasis() {
		return yieldBasis;
	}
	public void setYieldBasis(String yieldBasis) {
		this.yieldBasis = yieldBasis;
	}
	public int getIssueAttribute1At() {
		return issueAttribute1At;
	}
	public void setIssueAttribute1At(int issueAttribute1At) {
		this.issueAttribute1At = issueAttribute1At;
	}
	public String getIssueAttribute1() {
		return issueAttribute1;
	}
	public void setIssueAttribute1(String issueAttribute1) {
		this.issueAttribute1 = issueAttribute1;
	}
	public int getIssueAttribute2At() {
		return issueAttribute2At;
	}
	public void setIssueAttribute2At(int issueAttribute2At) {
		this.issueAttribute2At = issueAttribute2At;
	}
	public String getIssueAttribute2() {
		return issueAttribute2;
	}
	public void setIssueAttribute2(String issueAttribute2) {
		this.issueAttribute2 = issueAttribute2;
	}
}
