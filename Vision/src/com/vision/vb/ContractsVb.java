package com.vision.vb;


import java.util.List;
import com.vision.vb.ContractExtrasVb;


public class ContractsVb extends CommonVb{
	private String	contractSequenceNumber  =  "";
	private String	country = "";
	private String	leBook = "";
	private String	customerId = "";
	private String	customerIdDesc = "";
	private String	contractId = "";
	private int	recordTypeNt =  0;
	private int	recordType =  -1;
	private int	sourceIdNt =  0;
	private int	sourceId =  -1;
	private String	issueId = "";
	private String	dealType = "";
	private String	dealSubType = "";
	private String	startDate = "";
	private String	maturityDate = "";
	private String	settlementDate = "";
	private String	daysRemainingMat =  "";
	private String	daysStartMat =  "";
	private int	accrualStatusNt =  0;
	private int	accrualStatus =  0;
	private int	contractStatusNt =  0;
	private int	contractStatus = -1;
	private String	principalGl = "";
	private String	principalGlDesc = "";
	private String	misCurrency = "";
	private String	poolCode = "";
	private String	interestRate =  "";
	private String	costOfFundsRate =  "";
	private String	glEnrichId = "";
	private String	dateLastModified = "";
	private String	dateCreation = "";
	private String	visionOuc = "";
	private String	visionOucDesc = "";
	private int	visionSbuAt =  0;
	private String	visionSbu = "";
	private String	accountOfficer = "";
	private String	principalAmt = ""; 
	private String	accountOfficerDesc = "";
	private int	statusNt =  0;
	private int	status = -1;
	private int legsCount = 0;
	private int extrasCount = 0;
	private int schedulesCount =0;
	private int loansCount = 0;
	private int doCount	= 0;
	private int dpdCount = 0;
	private int treasuryCount 	= 0;
	private List<ContractExtrasVb> contractExtrasList = null;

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
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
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
	public String getDateLastModified() {
		return dateLastModified;
	}
	public void setDateLastModified(String dateLastModified) {
		this.dateLastModified = dateLastModified;
	}
	public String getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(String dateCreation) {
		this.dateCreation = dateCreation;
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
	public int getLegsCount() {
		return legsCount;
	}
	public void setLegsCount(int legsCount) {
		this.legsCount = legsCount;
	}
	public int getExtrasCount() {
		return extrasCount;
	}
	public void setExtrasCount(int extrasCount) {
		this.extrasCount = extrasCount;
	}
	public int getSchedulesCount() {
		return schedulesCount;
	}
	public void setSchedulesCount(int schedulesCount) {
		this.schedulesCount = schedulesCount;
	}
	public int getLoansCount() {
		return loansCount;
	}
	public void setLoansCount(int loansCount) {
		this.loansCount = loansCount;
	}
	public int getDoCount() {
		return doCount;
	}
	public void setDoCount(int doCount) {
		this.doCount = doCount;
	}
	public int getDpdCount() {
		return dpdCount;
	}
	public void setDpdCount(int dpdCount) {
		this.dpdCount = dpdCount;
	}
	public int getTreasuryCount() {
		return treasuryCount;
	}
	public void setTreasuryCount(int treasuryCount) {
		this.treasuryCount = treasuryCount;
	}
	public List<ContractExtrasVb> getContractExtrasList() {
		return contractExtrasList;
	}
	public void setContractExtrasList(List<ContractExtrasVb> contractExtrasList) {
		this.contractExtrasList = contractExtrasList;
	}
}
