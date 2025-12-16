package com.vision.vb;

public class DBPFinMthBalancesVb extends CommonVb{
	private String	country = "";
	private String	leBook = "";
	private String	yearMonth = "";
	private String	sequenceFm = "";
	private String	customerId = "";
	private String	contractId = "";
	private String	customerName = "";
	private String	errorCode = "";
	private String	errorDescription = "";
	private String	dbpStatus = "-1";
	private String	dbpStatusDescription = "";
	private String	originalvalue = ""; 
	private String	originalvalueDescription = "";
	private String	correctvalue =  "";
	private String  status = "";
	private int		recordTypeNt = 0;
	private int		recordType = -1;
	private int		dbpStatusAt =  0;
	private int		errorCount = 0;
	private String	glEnrichId= "";
	private String	customerIdMgt= "";
	private String	officeAccount= "";
	private String	bsGl= "";
	private String  bsGlDes= "";
	private String	plGl= "";
	private String  plGlDes= "";
	private String	visionOuc= "";
	private int		visionSbuAt = 0;
	private String	visionSbu= "";
	private String	accountOfficer= "";
	private String	accountOfficerName= "";
	private String	costCenter= "";
	private String	currency= "";
	private String	misCurrency= "";
	private int		accrualStatusNt=  0;
	private int		accrualStatus= -1;
	private String	creditLine= "";
	private String	poolCode= "";
	private int		sourceIdNt= 0;
	private int		sourceId=  -1;
	private String	originalOuc= "";
	private String	originalOucDesc= "";
	private String	profitLossLcy=  "";
	private String	eopBalanceFcy=  "";
	private String	eopBalanceLcy=  "";
	private String	avgBalanceDrLcy=  "";
	private String	avgBalanceCrLcy=  "";
	private String	floatingPoolDrLcy=  "";
	private String	floatingPoolCrLcy=  "";
	private String	corresPoolDrLcy = "";
	private String	corresPoolCrLcy = "";
	private String	reserveAssetCostLcy= "";
	private String	financialAttribute1= "";
	private String	financialAttribute2= "";
	private String	financialAttribute3= "";
	
	private String	frlLineBs = "";	//FRL_LINE_BS
	private String	frlLineBsDesc= "";	//FRL_LINE_BS_desc
	private String	frlLinePl = "";	//FRL_LINE_PL
	private String	frlLinePlDesc= "";	//FRL_LINE_PL_desc
	private String	mrlLine = "";	//MRL_LINE
	private String	mrlLineDesc = "";	//MRL_LINE_desc
	private String	product = "";	//PRODUCT
	private String	productDesc = "";	//PRODUCT_desc
	private String	glProduct = "";	//GL_PRODUCT
	private String	glProductDesc = "";	//GL_PRODUCT_desc
	private String	oucOverride = "";	//OUC_OVERRIDE
	private String	oucOverrideDesc = "";	//OUC_OVERRIDE_desc
	private String	oucProduct = "";	//OUC_PRODUCT
	private String	oucProductDesc = "";	//OUC_PRODUCT_desc
	private String	mgtTaxLcy = "";	//MGT_TAX_LCY
	private int	tenorApplicationCodeNt =  0;	//TENOR_APPLICATION_CODE_NT
	private int	tenorApplicationCode =  0;	//TENOR_APPLICATION_CODE
	private String tenorApplicationCodeDesc = "";
	private String tenorCodeStartDesc = "";
	private String tenorCodeRemDesc = "";	//TENOR_CODE_REM_DESC
	private String	tenorCodeStart = "";	//TENOR_CODE_START
	private String	tenorCodeRem = "";	//TENOR_CODE_REM	
	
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
	public String getSequenceFm() {
		return sequenceFm;
	}
	public void setSequenceFm(String sequenceFm) {
		this.sequenceFm = sequenceFm;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}
	public String getContractId() {
		return contractId;
	}
	public void setContractId(String contractId) {
		this.contractId = contractId;
	}
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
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
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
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
	public int getDbpStatusAt() {
		return dbpStatusAt;
	}
	public void setDbpStatusAt(int dbpStatusAt) {
		this.dbpStatusAt = dbpStatusAt;
	}
	public int getErrorCount() {
		return errorCount;
	}
	public void setErrorCount(int errorCount) {
		this.errorCount = errorCount;
	}
	public String getGlEnrichId() {
		return glEnrichId;
	}
	public void setGlEnrichId(String glEnrichId) {
		this.glEnrichId = glEnrichId;
	}
	public String getCustomerIdMgt() {
		return customerIdMgt;
	}
	public void setCustomerIdMgt(String customerIdMgt) {
		this.customerIdMgt = customerIdMgt;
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
	public String getBsGlDes() {
		return bsGlDes;
	}
	public void setBsGlDes(String bsGlDes) {
		this.bsGlDes = bsGlDes;
	}
	public String getPlGl() {
		return plGl;
	}
	public void setPlGl(String plGl) {
		this.plGl = plGl;
	}
	public String getPlGlDes() {
		return plGlDes;
	}
	public void setPlGlDes(String plGlDes) {
		this.plGlDes = plGlDes;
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
	public String getAccountOfficerName() {
		return accountOfficerName;
	}
	public void setAccountOfficerName(String accountOfficerName) {
		this.accountOfficerName = accountOfficerName;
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
	public int getAccrualStatus() {
		return accrualStatus;
	}
	public void setAccrualStatus(int accrualStatus) {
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
	public int getSourceId() {
		return sourceId;
	}
	public void setSourceId(int sourceId) {
		this.sourceId = sourceId;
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
	public String getFrlLineBs() {
		return frlLineBs;
	}
	public void setFrlLineBs(String frlLineBs) {
		this.frlLineBs = frlLineBs;
	}
	public String getFrlLineBsDesc() {
		return frlLineBsDesc;
	}
	public void setFrlLineBsDesc(String frlLineBsDesc) {
		this.frlLineBsDesc = frlLineBsDesc;
	}
	public String getFrlLinePl() {
		return frlLinePl;
	}
	public void setFrlLinePl(String frlLinePl) {
		this.frlLinePl = frlLinePl;
	}
	public String getFrlLinePlDesc() {
		return frlLinePlDesc;
	}
	public void setFrlLinePlDesc(String frlLinePlDesc) {
		this.frlLinePlDesc = frlLinePlDesc;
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
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
	}
	public String getProductDesc() {
		return productDesc;
	}
	public void setProductDesc(String productDesc) {
		this.productDesc = productDesc;
	}
	public String getGlProduct() {
		return glProduct;
	}
	public void setGlProduct(String glProduct) {
		this.glProduct = glProduct;
	}
	public String getGlProductDesc() {
		return glProductDesc;
	}
	public void setGlProductDesc(String glProductDesc) {
		this.glProductDesc = glProductDesc;
	}
	public String getOucOverride() {
		return oucOverride;
	}
	public void setOucOverride(String oucOverride) {
		this.oucOverride = oucOverride;
	}
	public String getOucOverrideDesc() {
		return oucOverrideDesc;
	}
	public void setOucOverrideDesc(String oucOverrideDesc) {
		this.oucOverrideDesc = oucOverrideDesc;
	}
	public String getOucProduct() {
		return oucProduct;
	}
	public void setOucProduct(String oucProduct) {
		this.oucProduct = oucProduct;
	}
	public String getOucProductDesc() {
		return oucProductDesc;
	}
	public void setOucProductDesc(String oucProductDesc) {
		this.oucProductDesc = oucProductDesc;
	}
	public String getMgtTaxLcy() {
		return mgtTaxLcy;
	}
	public void setMgtTaxLcy(String mgtTaxLcy) {
		this.mgtTaxLcy = mgtTaxLcy;
	}
	public int getTenorApplicationCodeNt() {
		return tenorApplicationCodeNt;
	}
	public void setTenorApplicationCodeNt(int tenorApplicationCodeNt) {
		this.tenorApplicationCodeNt = tenorApplicationCodeNt;
	}
	public int getTenorApplicationCode() {
		return tenorApplicationCode;
	}
	public void setTenorApplicationCode(int tenorApplicationCode) {
		this.tenorApplicationCode = tenorApplicationCode;
	}
	public String getTenorApplicationCodeDesc() {
		return tenorApplicationCodeDesc;
	}
	public void setTenorApplicationCodeDesc(String tenorApplicationCodeDesc) {
		this.tenorApplicationCodeDesc = tenorApplicationCodeDesc;
	}
	public String getTenorCodeStartDesc() {
		return tenorCodeStartDesc;
	}
	public void setTenorCodeStartDesc(String tenorCodeStartDesc) {
		this.tenorCodeStartDesc = tenorCodeStartDesc;
	}
	public String getTenorCodeRemDesc() {
		return tenorCodeRemDesc;
	}
	public void setTenorCodeRemDesc(String tenorCodeRemDesc) {
		this.tenorCodeRemDesc = tenorCodeRemDesc;
	}
	public String getTenorCodeStart() {
		return tenorCodeStart;
	}
	public void setTenorCodeStart(String tenorCodeStart) {
		this.tenorCodeStart = tenorCodeStart;
	}
	public String getTenorCodeRem() {
		return tenorCodeRem;
	}
	public void setTenorCodeRem(String tenorCodeRem) {
		this.tenorCodeRem = tenorCodeRem;
	}
	public String getOriginalOucDesc() {
		return originalOucDesc;
	}
	public void setOriginalOucDesc(String originalOucDesc) {
		this.originalOucDesc = originalOucDesc;
	}
	

}
