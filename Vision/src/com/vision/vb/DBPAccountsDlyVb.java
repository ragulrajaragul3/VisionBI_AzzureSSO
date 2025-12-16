package com.vision.vb;

public class DBPAccountsDlyVb extends CommonVb{
	private static final long serialVersionUID = -8159523377426480832L;
	private String	country = "";
	private String	leBook = "";
	private String	errorCode = "";
	private String	accountNo = "";
	private String 	genericOfficeAccount = "";
	private String 	oucStartPosition = "";
	private String 	oucNumOfChar = "";
	private String	errorDescription = "";
	private String	accountId = "";
	private int		dbpStatusAt =  0;
	private String	dbpStatus = "-1";
	private String	dbpStatusDescription = "";
	private String	originalvalue =  "";
	private String	originalvalueDescription = "";
	private String	correctvalue =  "";
	private String 	accountName = "";
	private int		errorCount = 0;
	private String 	description ="";
	private String 	status = "";
	private String 	tableName = "";
	private	String	customerId="";
	private	String	customerName="";
	private	String	currency="";
	private	String	visionGl="";
	private	String	visionOuc="";
	private	String	accountOfficer="";
	private	String 	accountOfficerName="";
	private	int		interestBasisNt=0;
	private	int		interestBasisDr=0;
	private	int		interestBasisCr=0;
	private	String	interestRateDr="";
	private	String	interestRateCr="";
	private	String	poolCode="";
	private	String	internalAcid="";
	private	String	creditLine="";
	private	int		salesAcquisitionChannelAt=0;
	private	String	salesAcquisitionChannel="-1";
	private	int		freezeStatusAt=0;
	private	String	freezeStatus="-1";
	private	String	marketingCampaign="";
	private	String	crosssaleReferId="";
	private	int		customerTieringAt=0;
	private	String	customerTiering="-1";
	private	int		accrualStatusNt =0;
	private	int		accrualStatus=-1;
	private	String	accrualStatusDate="";
	private	String	accountAccrualFlag="";
	private	String	accountAccrualLimitDate="";
	private	int		accountTypeAt=0;
	private	String	accountType="-1";
	private	int		accountAttribute1At=0;
	private	int		accountAttribute2At=0;
	private	int		accountAttribute3At=0;
	private	String	accountAttribute1="-1";
	private	String	accountAttribute2="-1";
	private	String	accountAttribute3="-1";
	private	String	glEnrichId="";
	private	int		accountStatusNt=0;
	private	int		accountStatus=9999;
	private	String	accountStatusDate="";
	private	String	accountOpenDate="";
	private	int		visionSbuAT=0;
	private	String	visionSbu="-1";
	private	int		accountIndicatorAt=0;
	private	String	accountIndicator="";
	private	int		sectorcodeAt=0;
	private	String	sectorcode="-1";
	private	int		subsectorcodeAt=0;
	private	String	subsectorcode="-1";
	private	int		scanmandateAt=0;
	private	String	scanmandate="-1";
	private boolean updateAll = false;	
	private	int	cbOrgCode1At=0;
	private	String	cbOrgCode1="";
	private	int	cbOrgCode2At=0;
	private	String	cbOrgCode2="";
	private	int	cbOrgCode3At=0;
	private	String	cbOrgCode3="";
	private	int schemeCodeAt = 0;
	private	String	schemeCode = "";
	private String customerOuc = "";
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
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getAccountNo() {
		return accountNo;
	}
	public void setAccountNo(String accountNo) {
		this.accountNo = accountNo;
	}
	public String getGenericOfficeAccount() {
		return genericOfficeAccount;
	}
	public void setGenericOfficeAccount(String genericOfficeAccount) {
		this.genericOfficeAccount = genericOfficeAccount;
	}
	public String getOucStartPosition() {
		return oucStartPosition;
	}
	public void setOucStartPosition(String oucStartPosition) {
		this.oucStartPosition = oucStartPosition;
	}
	public String getOucNumOfChar() {
		return oucNumOfChar;
	}
	public void setOucNumOfChar(String oucNumOfChar) {
		this.oucNumOfChar = oucNumOfChar;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getAccountId() {
		return accountId;
	}
	public void setAccountId(String accountId) {
		this.accountId = accountId;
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
	public String getDbpStatusDescription() {
		return dbpStatusDescription;
	}
	public void setDbpStatusDescription(String dbpStatusDescription) {
		this.dbpStatusDescription = dbpStatusDescription;
	}
	public String getOriginalvalue() {
		return originalvalue;
	}
	public void setOriginalvalue(String originalvalue) {
		this.originalvalue = originalvalue;
	}
	public String getOriginalvalueDescription() {
		return originalvalueDescription;
	}
	public void setOriginalvalueDescription(String originalvalueDescription) {
		this.originalvalueDescription = originalvalueDescription;
	}
	public String getCorrectvalue() {
		return correctvalue;
	}
	public void setCorrectvalue(String correctvalue) {
		this.correctvalue = correctvalue;
	}
	public String getAccountName() {
		return accountName;
	}
	public void setAccountName(String accountName) {
		this.accountName = accountName;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getTableName() {
		return tableName;
	}
	public void setTableName(String tableName) {
		this.tableName = tableName;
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getVisionGl() {
		return visionGl;
	}
	public void setVisionGl(String visionGl) {
		this.visionGl = visionGl;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
	}
	public String getAccountOfficerName() {
		return accountOfficerName;
	}
	public void setAccountOfficerName(String accountOfficerName) {
		this.accountOfficerName = accountOfficerName;
	}
	public int getInterestBasisNt() {
		return interestBasisNt;
	}
	public void setInterestBasisNt(int interestBasisNt) {
		this.interestBasisNt = interestBasisNt;
	}
	public int getInterestBasisDr() {
		return interestBasisDr;
	}
	public void setInterestBasisDr(int interestBasisDr) {
		this.interestBasisDr = interestBasisDr;
	}
	public int getInterestBasisCr() {
		return interestBasisCr;
	}
	public void setInterestBasisCr(int interestBasisCr) {
		this.interestBasisCr = interestBasisCr;
	}
	public String getInterestRateDr() {
		return interestRateDr;
	}
	public void setInterestRateDr(String interestRateDr) {
		this.interestRateDr = interestRateDr;
	}
	public String getInterestRateCr() {
		return interestRateCr;
	}
	public void setInterestRateCr(String interestRateCr) {
		this.interestRateCr = interestRateCr;
	}
	public String getPoolCode() {
		return poolCode;
	}
	public void setPoolCode(String poolCode) {
		this.poolCode = poolCode;
	}
	public String getInternalAcid() {
		return internalAcid;
	}
	public void setInternalAcid(String internalAcid) {
		this.internalAcid = internalAcid;
	}
	public String getCreditLine() {
		return creditLine;
	}
	public void setCreditLine(String creditLine) {
		this.creditLine = creditLine;
	}
	public int getSalesAcquisitionChannelAt() {
		return salesAcquisitionChannelAt;
	}
	public void setSalesAcquisitionChannelAt(int salesAcquisitionChannelAt) {
		this.salesAcquisitionChannelAt = salesAcquisitionChannelAt;
	}
	public String getSalesAcquisitionChannel() {
		return salesAcquisitionChannel;
	}
	public void setSalesAcquisitionChannel(String salesAcquisitionChannel) {
		this.salesAcquisitionChannel = salesAcquisitionChannel;
	}
	public int getFreezeStatusAt() {
		return freezeStatusAt;
	}
	public void setFreezeStatusAt(int freezeStatusAt) {
		this.freezeStatusAt = freezeStatusAt;
	}
	public String getFreezeStatus() {
		return freezeStatus;
	}
	public void setFreezeStatus(String freezeStatus) {
		this.freezeStatus = freezeStatus;
	}
	public String getMarketingCampaign() {
		return marketingCampaign;
	}
	public void setMarketingCampaign(String marketingCampaign) {
		this.marketingCampaign = marketingCampaign;
	}
	public String getCrosssaleReferId() {
		return crosssaleReferId;
	}
	public void setCrosssaleReferId(String crosssaleReferId) {
		this.crosssaleReferId = crosssaleReferId;
	}
	public int getCustomerTieringAt() {
		return customerTieringAt;
	}
	public void setCustomerTieringAt(int customerTieringAt) {
		this.customerTieringAt = customerTieringAt;
	}
	public String getCustomerTiering() {
		return customerTiering;
	}
	public void setCustomerTiering(String customerTiering) {
		this.customerTiering = customerTiering;
	}
	public int getAccrualStatusNt() {
		return accrualStatusNt;
	}
	public void setAccrualStatusNt(int accrualStatusNt) {
		this.accrualStatusNt = accrualStatusNt;
	}
	public int getAccrualStatus() {
		return accrualStatus;
	}
	public void setAccrualStatus(int accrualStatus) {
		this.accrualStatus = accrualStatus;
	}
	public String getAccrualStatusDate() {
		return accrualStatusDate;
	}
	public void setAccrualStatusDate(String accrualStatusDate) {
		this.accrualStatusDate = accrualStatusDate;
	}
	public String getAccountAccrualFlag() {
		return accountAccrualFlag;
	}
	public void setAccountAccrualFlag(String accountAccrualFlag) {
		this.accountAccrualFlag = accountAccrualFlag;
	}
	public String getAccountAccrualLimitDate() {
		return accountAccrualLimitDate;
	}
	public void setAccountAccrualLimitDate(String accountAccrualLimitDate) {
		this.accountAccrualLimitDate = accountAccrualLimitDate;
	}
	public int getAccountTypeAt() {
		return accountTypeAt;
	}
	public void setAccountTypeAt(int accountTypeAt) {
		this.accountTypeAt = accountTypeAt;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
	public int getAccountAttribute1At() {
		return accountAttribute1At;
	}
	public void setAccountAttribute1At(int accountAttribute1At) {
		this.accountAttribute1At = accountAttribute1At;
	}
	public int getAccountAttribute2At() {
		return accountAttribute2At;
	}
	public void setAccountAttribute2At(int accountAttribute2At) {
		this.accountAttribute2At = accountAttribute2At;
	}
	public int getAccountAttribute3At() {
		return accountAttribute3At;
	}
	public void setAccountAttribute3At(int accountAttribute3At) {
		this.accountAttribute3At = accountAttribute3At;
	}
	public String getAccountAttribute1() {
		return accountAttribute1;
	}
	public void setAccountAttribute1(String accountAttribute1) {
		this.accountAttribute1 = accountAttribute1;
	}
	public String getAccountAttribute2() {
		return accountAttribute2;
	}
	public void setAccountAttribute2(String accountAttribute2) {
		this.accountAttribute2 = accountAttribute2;
	}
	public String getAccountAttribute3() {
		return accountAttribute3;
	}
	public void setAccountAttribute3(String accountAttribute3) {
		this.accountAttribute3 = accountAttribute3;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public int getAccountStatusNt() {
		return accountStatusNt;
	}
	public void setAccountStatusNt(int accountStatusNt) {
		this.accountStatusNt = accountStatusNt;
	}
	public int getAccountStatus() {
		return accountStatus;
	}
	public void setAccountStatus(int accountStatus) {
		this.accountStatus = accountStatus;
	}
	public String getAccountStatusDate() {
		return accountStatusDate;
	}
	public void setAccountStatusDate(String accountStatusDate) {
		this.accountStatusDate = accountStatusDate;
	}
	public String getAccountOpenDate() {
		return accountOpenDate;
	}
	public void setAccountOpenDate(String accountOpenDate) {
		this.accountOpenDate = accountOpenDate;
	}
	public int getVisionSbuAT() {
		return visionSbuAT;
	}
	public void setVisionSbuAT(int visionSbuAT) {
		this.visionSbuAT = visionSbuAT;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public int getAccountIndicatorAt() {
		return accountIndicatorAt;
	}
	public void setAccountIndicatorAt(int accountIndicatorAt) {
		this.accountIndicatorAt = accountIndicatorAt;
	}
	public String getAccountIndicator() {
		return accountIndicator;
	}
	public void setAccountIndicator(String accountIndicator) {
		this.accountIndicator = accountIndicator;
	}
	public int getSectorcodeAt() {
		return sectorcodeAt;
	}
	public void setSectorcodeAt(int sectorcodeAt) {
		this.sectorcodeAt = sectorcodeAt;
	}
	public String getSectorcode() {
		return sectorcode;
	}
	public void setSectorcode(String sectorcode) {
		this.sectorcode = sectorcode;
	}
	public int getSubsectorcodeAt() {
		return subsectorcodeAt;
	}
	public void setSubsectorcodeAt(int subsectorcodeAt) {
		this.subsectorcodeAt = subsectorcodeAt;
	}
	public String getSubsectorcode() {
		return subsectorcode;
	}
	public void setSubsectorcode(String subsectorcode) {
		this.subsectorcode = subsectorcode;
	}
	public int getScanmandateAt() {
		return scanmandateAt;
	}
	public void setScanmandateAt(int scanmandateAt) {
		this.scanmandateAt = scanmandateAt;
	}
	public String getScanmandate() {
		return scanmandate;
	}
	public void setScanmandate(String scanmandate) {
		this.scanmandate = scanmandate;
	}
	public boolean isUpdateAll() {
		return updateAll;
	}
	public void setUpdateAll(boolean updateAll) {
		this.updateAll = updateAll;
	}
	public int getCbOrgCode1At() {
		return cbOrgCode1At;
	}
	public void setCbOrgCode1At(int cbOrgCode1At) {
		this.cbOrgCode1At = cbOrgCode1At;
	}
	public String getCbOrgCode1() {
		return cbOrgCode1;
	}
	public void setCbOrgCode1(String cbOrgCode1) {
		this.cbOrgCode1 = cbOrgCode1;
	}
	public int getCbOrgCode2At() {
		return cbOrgCode2At;
	}
	public void setCbOrgCode2At(int cbOrgCode2At) {
		this.cbOrgCode2At = cbOrgCode2At;
	}
	public String getCbOrgCode2() {
		return cbOrgCode2;
	}
	public void setCbOrgCode2(String cbOrgCode2) {
		this.cbOrgCode2 = cbOrgCode2;
	}
	public int getCbOrgCode3At() {
		return cbOrgCode3At;
	}
	public void setCbOrgCode3At(int cbOrgCode3At) {
		this.cbOrgCode3At = cbOrgCode3At;
	}
	public String getCbOrgCode3() {
		return cbOrgCode3;
	}
	public void setCbOrgCode3(String cbOrgCode3) {
		this.cbOrgCode3 = cbOrgCode3;
	}
	public int getSchemeCodeAt() {
		return schemeCodeAt;
	}
	public void setSchemeCodeAt(int schemeCodeAt) {
		this.schemeCodeAt = schemeCodeAt;
	}
	public String getSchemeCode() {
		return schemeCode;
	}
	public void setSchemeCode(String schemeCode) {
		this.schemeCode = schemeCode;
	}
	public String getCustomerOuc() {
		return customerOuc;
	}
	public void setCustomerOuc(String customerOuc) {
		this.customerOuc = customerOuc;
	}
}
