package com.vision.vb;

public class DBPContractsVb extends CommonVb{
	private String 	contractSequenceNumber = "";
	private String 	country = "";
	private String 	leBook = "";
	private String 	customerName = "";
	private String 	customerId = "";
	private String 	errorCode = "";
	private String 	errorDescription = "";
	private int 	dbpStatusAt = 0;
	private String 	dbpStatus = "-1";
	private String 	dbpStatusDescription = "";
	private String 	customerIdDesc = "";
	private String 	contractId = "";
	private String 	visionOuc = "";
	private String 	visionOucDesc = "";
	private int 	visionSbuAt = 0;
	private String 	visionSbu = "-1";
	private String 	accountOfficer = "";
	private String 	principalAmt = "";
	private String 	accountOfficerDesc = "";
	private String 	recordstatus = "";
	private String 	operator = "";
	private String 	originalvalue = "";
	private String 	originalvalueDescription = "";
	private String 	correctvalue = "";
	private String 	description = "";
	private int		recordTypeNt=0;
	private int		recordType=-1;
	private int		sourceIdNt=0;
	private int		sourceId=-1;
	private String	issueId="";
	private String	dealType="";
	private String	dealSubType="";
	private String	startDate="";
	private String	maturityDate="";
	private String	settlementDate="";
	private String	daysRemainingMat="";
	private String	daysStartMat="";
	private int		accrualStatusNt=0;
	private int		accrualStatus=-1;
	private int		contractStatusNt=0;
	private int		contractStatus=-1;
	private String	principalGl="";
	private String	principalGlDesc="";
	private String	misCurrency="";
	private String	poolCode ="";
	private String	interestRate="";
	private String	costOfFundsRate="";
	private String	glEnrichId="";
	private int		statusNt =  0;
	private int		status = -1;
	private int 	errorCount=0;
	public String getContractSequenceNumber() {
		return contractSequenceNumber;
	}
	public void setContractSequenceNumber(String contractSequenceNumber) {
		this.contractSequenceNumber = contractSequenceNumber;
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
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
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
	public String getCustomerIdDesc() {
		return customerIdDesc;
	}
	public void setCustomerIdDesc(String customerIdDesc) {
		this.customerIdDesc = customerIdDesc;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public int getVisionSbuAt() {
		return visionSbuAt;
	}
	public void setVisionSbuAt(int visionSbuAt) {
		this.visionSbuAt = visionSbuAt;
	}
	public String getVisionSbu() {
		return visionSbu;
	}
	public void setVisionSbu(String visionSbu) {
		this.visionSbu = visionSbu;
	}
	public String getAccountOfficer() {
		return accountOfficer;
	}
	public void setAccountOfficer(String accountOfficer) {
		this.accountOfficer = accountOfficer;
	}
	public String getPrincipalAmt() {
		return principalAmt;
	}
	public void setPrincipalAmt(String principalAmt) {
		this.principalAmt = principalAmt;
	}
	public String getAccountOfficerDesc() {
		return accountOfficerDesc;
	}
	public void setAccountOfficerDesc(String accountOfficerDesc) {
		this.accountOfficerDesc = accountOfficerDesc;
	}
	public String getRecordstatus() {
		return recordstatus;
	}
	public void setRecordstatus(String recordstatus) {
		this.recordstatus = recordstatus;
	}
	public String getOperator() {
		return operator;
	}
	public void setOperator(String operator) {
		this.operator = operator;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public int getRecordTypeNt() {
		return recordTypeNt;
	}
	public void setRecordTypeNt(int recordTypeNt) {
		this.recordTypeNt = recordTypeNt;
	}
	public int getRecordType() {
		return recordType;
	}
	public void setRecordType(int recordType) {
		this.recordType = recordType;
	}
	public int getSourceIdNt() {
		return sourceIdNt;
	}
	public void setSourceIdNt(int sourceIdNt) {
		this.sourceIdNt = sourceIdNt;
	}
	public int getSourceId() {
		return sourceId;
	}
	public void setSourceId(int sourceId) {
		this.sourceId = sourceId;
	}
	public String getIssueId() {
		return issueId;
	}
	public void setIssueId(String issueId) {
		this.issueId = issueId;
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
	public String getStartDate() {
		return startDate;
	}
	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}
	public String getMaturityDate() {
		return maturityDate;
	}
	public void setMaturityDate(String maturityDate) {
		this.maturityDate = maturityDate;
	}
	public String getSettlementDate() {
		return settlementDate;
	}
	public void setSettlementDate(String settlementDate) {
		this.settlementDate = settlementDate;
	}
	public String getDaysRemainingMat() {
		return daysRemainingMat;
	}
	public void setDaysRemainingMat(String daysRemainingMat) {
		this.daysRemainingMat = daysRemainingMat;
	}
	public String getDaysStartMat() {
		return daysStartMat;
	}
	public void setDaysStartMat(String daysStartMat) {
		this.daysStartMat = daysStartMat;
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
	public int getContractStatusNt() {
		return contractStatusNt;
	}
	public void setContractStatusNt(int contractStatusNt) {
		this.contractStatusNt = contractStatusNt;
	}
	public int getContractStatus() {
		return contractStatus;
	}
	public void setContractStatus(int contractStatus) {
		this.contractStatus = contractStatus;
	}
	public String getPrincipalGl() {
		return principalGl;
	}
	public void setPrincipalGl(String principalGl) {
		this.principalGl = principalGl;
	}
	public String getPrincipalGlDesc() {
		return principalGlDesc;
	}
	public void setPrincipalGlDesc(String principalGlDesc) {
		this.principalGlDesc = principalGlDesc;
	}
	public String getMisCurrency() {
		return misCurrency;
	}
	public void setMisCurrency(String misCurrency) {
		this.misCurrency = misCurrency;
	}
	public String getPoolCode() {
		return poolCode;
	}
	public void setPoolCode(String poolCode) {
		this.poolCode = poolCode;
	}
	public String getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(String interestRate) {
		this.interestRate = interestRate;
	}
	public String getCostOfFundsRate() {
		return costOfFundsRate;
	}
	public void setCostOfFundsRate(String costOfFundsRate) {
		this.costOfFundsRate = costOfFundsRate;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public int getStatusNt() {
		return statusNt;
	}
	public void setStatusNt(int statusNt) {
		this.statusNt = statusNt;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
}
