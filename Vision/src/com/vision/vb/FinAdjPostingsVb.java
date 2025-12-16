package com.vision.vb;

public class FinAdjPostingsVb extends CommonVb {
	private static final long serialVersionUID = -4836257615349882239L;
	private String country = "";
	private String leBook = "";
	private String yearMonth = "";
	private int  adjSourceAt = 402;
	private String adjSource = "";
	private String sequenceFm = "";
	private String adjReference = "";
	private int adjId = 0;
	private String sequenceFa = "";
	private String valueDate = "";
	private String associatedGl = "";
	private String interestRate = "";
	private String reversalPosting = "";
	private String calcPoolRate = "";
	private String calcPool = "N";
	private String customerId = "";
	private String customerIdMgt = "";
	private String glEnrichId = "";
	private String contractId = "";
	private String officeAccount = "";
	private String bsGl = "";
	private String plGl = "";
	private String visionOuc = "";
	private int visionSbuAt = 3;
	private String visionSbu = "-1";
	private String accountOfficer = "";
	private String costCenter = "";
	private String currency = "";
	private String misCurrency = "";
	private int accrualStatusNt = 34;
	private String accrualStatus = "-1";
	private String creditLine = "";
	private String poolCode = "";
	private int sourceIdNt = 23;
	private String sourceId = "-1";
	private int recordTypeNt = 22;
	private String recordType = "-1";
	private String originalOuc = "";
	private String profitLossLcy = "";
	private String eopBalanceFcy = "";
	private String eopBalanceLcy = "";
	private String avgBalanceDrLcy = "";
	private String avgBalanceCrLcy = "";
	private String floatingPoolDrLcy = "";
	private String floatingPoolCrLcy = "";
	private String corresPoolDrLcy = "";
	private String corresPoolCrLcy = "";
	private String reserveAssetCostLcy = "";
	private String financialAttribute1 = "";
	private String financialAttribute2 = "";
	private String financialAttribute3 = "";
	private String sourceFlag = "";
	private String recordstatus = "";
	private String operator = "";
	private String supplement = "";
	private String customerName = "";
	private String customerNameMgt = "";
	private String bsGlDesc = "";
	private String plGlDesc = "";
	private String glEnrichIdDesc = "";
	private String visionOucDesc = "";
	private String originalOucDesc = "";
	private String costCenterDesc = "";
	private String accountOfficerName = "";
	private String associatedGlDesc = "";
	private FinMthMappingsVb finMthMappings = null;
	private FinMthBalancesVb finMthBalances = null;
	private String inputMode = "";
	private boolean pendExistsForSeqFm = false;
	private boolean enableApplyAll = false;
	//private boolean isSearchByMappings = false;
	private String actionId = "";
	private String newRecordFlag = "Y";
	private String bulkUpdateFlag = "";
	private String lineNumber = "";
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
	public String getYearMonth() {
		return yearMonth;
	}
	public void setYearMonth(String yearMonth) {
		this.yearMonth = yearMonth;
	}
	public int getAdjSourceAt() {
		return adjSourceAt;
	}
	public void setAdjSourceAt(int adjSourceAt) {
		this.adjSourceAt = adjSourceAt;
	}
	public String getAdjSource() {
		return adjSource;
	}
	public void setAdjSource(String adjSource) {
		this.adjSource = adjSource;
	}
	public String getSequenceFm() {
		return sequenceFm;
	}
	public void setSequenceFm(String sequenceFm) {
		this.sequenceFm = sequenceFm;
	}
	public String getAdjReference() {
		return adjReference;
	}
	public void setAdjReference(String adjReference) {
		this.adjReference = adjReference;
	}
	public int getAdjId() {
		return adjId;
	}
	public void setAdjId(int adjId) {
		this.adjId = adjId;
	}
	public String getSequenceFa() {
		return sequenceFa;
	}
	public void setSequenceFa(String sequenceFa) {
		this.sequenceFa = sequenceFa;
	}
	public String getValueDate() {
		return valueDate;
	}
	public void setValueDate(String valueDate) {
		this.valueDate = valueDate;
	}
	public String getAssociatedGl() {
		return associatedGl;
	}
	public void setAssociatedGl(String associatedGl) {
		this.associatedGl = associatedGl;
	}
	public String getInterestRate() {
		return interestRate;
	}
	public void setInterestRate(String interestRate) {
		this.interestRate = interestRate;
	}
	public String getReversalPosting() {
		return reversalPosting;
	}
	public void setReversalPosting(String reversalPosting) {
		this.reversalPosting = reversalPosting;
	}
	public String getCalcPoolRate() {
		return calcPoolRate;
	}
	public void setCalcPoolRate(String calcPoolRate) {
		this.calcPoolRate = calcPoolRate;
	}
	public String getCalcPool() {
		return calcPool;
	}
	public void setCalcPool(String calcPool) {
		this.calcPool = calcPool;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getCustomerIdMgt() {
		return customerIdMgt;
	}
	public void setCustomerIdMgt(String customerIdMgt) {
		this.customerIdMgt = customerIdMgt;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getOfficeAccount() {
		return officeAccount;
	}
	public void setOfficeAccount(String officeAccount) {
		this.officeAccount = officeAccount;
	}
	public String getBsGl() {
		return bsGl;
	}
	public void setBsGl(String bsGl) {
		this.bsGl = bsGl;
	}
	public String getPlGl() {
		return plGl;
	}
	public void setPlGl(String plGl) {
		this.plGl = plGl;
	}
	public String getVisionOuc() {
		return visionOuc;
	}
	public void setVisionOuc(String visionOuc) {
		this.visionOuc = visionOuc;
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
	public String getCostCenter() {
		return costCenter;
	}
	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getMisCurrency() {
		return misCurrency;
	}
	public void setMisCurrency(String misCurrency) {
		this.misCurrency = misCurrency;
	}
	public int getAccrualStatusNt() {
		return accrualStatusNt;
	}
	public void setAccrualStatusNt(int accrualStatusNt) {
		this.accrualStatusNt = accrualStatusNt;
	}
	public String getAccrualStatus() {
		return accrualStatus;
	}
	public void setAccrualStatus(String accrualStatus) {
		this.accrualStatus = accrualStatus;
	}
	public String getCreditLine() {
		return creditLine;
	}
	public void setCreditLine(String creditLine) {
		this.creditLine = creditLine;
	}
	public String getPoolCode() {
		return poolCode;
	}
	public void setPoolCode(String poolCode) {
		this.poolCode = poolCode;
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
	public int getRecordTypeNt() {
		return recordTypeNt;
	}
	public void setRecordTypeNt(int recordTypeNt) {
		this.recordTypeNt = recordTypeNt;
	}
	public String getRecordType() {
		return recordType;
	}
	public void setRecordType(String recordType) {
		this.recordType = recordType;
	}
	public String getOriginalOuc() {
		return originalOuc;
	}
	public void setOriginalOuc(String originalOuc) {
		this.originalOuc = originalOuc;
	}
	public String getProfitLossLcy() {
		return profitLossLcy;
	}
	public void setProfitLossLcy(String profitLossLcy) {
		this.profitLossLcy = profitLossLcy;
	}
	public String getEopBalanceFcy() {
		return eopBalanceFcy;
	}
	public void setEopBalanceFcy(String eopBalanceFcy) {
		this.eopBalanceFcy = eopBalanceFcy;
	}
	public String getEopBalanceLcy() {
		return eopBalanceLcy;
	}
	public void setEopBalanceLcy(String eopBalanceLcy) {
		this.eopBalanceLcy = eopBalanceLcy;
	}
	public String getAvgBalanceDrLcy() {
		return avgBalanceDrLcy;
	}
	public void setAvgBalanceDrLcy(String avgBalanceDrLcy) {
		this.avgBalanceDrLcy = avgBalanceDrLcy;
	}
	public String getAvgBalanceCrLcy() {
		return avgBalanceCrLcy;
	}
	public void setAvgBalanceCrLcy(String avgBalanceCrLcy) {
		this.avgBalanceCrLcy = avgBalanceCrLcy;
	}
	public String getFloatingPoolDrLcy() {
		return floatingPoolDrLcy;
	}
	public void setFloatingPoolDrLcy(String floatingPoolDrLcy) {
		this.floatingPoolDrLcy = floatingPoolDrLcy;
	}
	public String getFloatingPoolCrLcy() {
		return floatingPoolCrLcy;
	}
	public void setFloatingPoolCrLcy(String floatingPoolCrLcy) {
		this.floatingPoolCrLcy = floatingPoolCrLcy;
	}
	public String getCorresPoolDrLcy() {
		return corresPoolDrLcy;
	}
	public void setCorresPoolDrLcy(String corresPoolDrLcy) {
		this.corresPoolDrLcy = corresPoolDrLcy;
	}
	public String getCorresPoolCrLcy() {
		return corresPoolCrLcy;
	}
	public void setCorresPoolCrLcy(String corresPoolCrLcy) {
		this.corresPoolCrLcy = corresPoolCrLcy;
	}
	public String getReserveAssetCostLcy() {
		return reserveAssetCostLcy;
	}
	public void setReserveAssetCostLcy(String reserveAssetCostLcy) {
		this.reserveAssetCostLcy = reserveAssetCostLcy;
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
	public String getSourceFlag() {
		return sourceFlag;
	}
	public void setSourceFlag(String sourceFlag) {
		this.sourceFlag = sourceFlag;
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
	public String getSupplement() {
		return supplement;
	}
	public void setSupplement(String supplement) {
		this.supplement = supplement;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getCustomerNameMgt() {
		return customerNameMgt;
	}
	public void setCustomerNameMgt(String customerNameMgt) {
		this.customerNameMgt = customerNameMgt;
	}
	public String getBsGlDesc() {
		return bsGlDesc;
	}
	public void setBsGlDesc(String bsGlDesc) {
		this.bsGlDesc = bsGlDesc;
	}
	public String getPlGlDesc() {
		return plGlDesc;
	}
	public void setPlGlDesc(String plGlDesc) {
		this.plGlDesc = plGlDesc;
	}
	public String getGlEnrichIdDesc() {
		return glEnrichIdDesc;
	}
	public void setGlEnrichIdDesc(String glEnrichIdDesc) {
		this.glEnrichIdDesc = glEnrichIdDesc;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public String getOriginalOucDesc() {
		return originalOucDesc;
	}
	public void setOriginalOucDesc(String originalOucDesc) {
		this.originalOucDesc = originalOucDesc;
	}
	public String getCostCenterDesc() {
		return costCenterDesc;
	}
	public void setCostCenterDesc(String costCenterDesc) {
		this.costCenterDesc = costCenterDesc;
	}
	public String getAccountOfficerName() {
		return accountOfficerName;
	}
	public void setAccountOfficerName(String accountOfficerName) {
		this.accountOfficerName = accountOfficerName;
	}
	public String getAssociatedGlDesc() {
		return associatedGlDesc;
	}
	public void setAssociatedGlDesc(String associatedGlDesc) {
		this.associatedGlDesc = associatedGlDesc;
	}
	public String getInputMode() {
		return inputMode;
	}
	public void setInputMode(String inputMode) {
		this.inputMode = inputMode;
	}
	public String getActionId() {
		return actionId;
	}
	public void setActionId(String actionId) {
		this.actionId = actionId;
	}
	public String getLineNumber() {
		return lineNumber;
	}
	public void setLineNumber(String lineNumber) {
		this.lineNumber = lineNumber;
	}
	public FinMthMappingsVb getFinMthMappings() {
		return finMthMappings;
	}
	public void setFinMthMappings(FinMthMappingsVb finMthMappings) {
		this.finMthMappings = finMthMappings;
	}
	public FinMthBalancesVb getFinMthBalances() {
		return finMthBalances;
	}
	public void setFinMthBalances(FinMthBalancesVb finMthBalances) {
		this.finMthBalances = finMthBalances;
	}
	public boolean isEnableApplyAll() {
		return enableApplyAll;
	}
	public void setEnableApplyAll(boolean enableApplyAll) {
		this.enableApplyAll = enableApplyAll;
	}
	public String getNewRecordFlag() {
		return newRecordFlag;
	}
	public void setNewRecordFlag(String newRecordFlag) {
		this.newRecordFlag = newRecordFlag;
	}
	public String getBulkUpdateFlag() {
		return bulkUpdateFlag;
	}
	public void setBulkUpdateFlag(String bulkUpdateFlag) {
		this.bulkUpdateFlag = bulkUpdateFlag;
	}
	public static long getSerialVersionUID() {
		return serialVersionUID;
	}
	public boolean isPendExistsForSeqFm() {
		return pendExistsForSeqFm;
	}
	public void setPendExistsForSeqFm(boolean pendExistsForSeqFm) {
		this.pendExistsForSeqFm = pendExistsForSeqFm;
	}

}
