package com.vision.vb;

import java.util.ArrayList;
import java.util.List;

public class FinDlyHeadersVb extends CommonVb{
	private	String	country="";
	private	String	leBook="";
	private	String	yearMonth="";
	private	String	sequenceFd="";
	private	String	customerId="";
	private	String	glEnrichId="";
	private	String	contractId="";
	private	String	bsGl="";
	private	String	bsGlDes="";
	private	String	plGl="";
	private	String 	plGlDes="";
	private	String	visionOuc="";
	private	int		visionSbuAt=0;
	private	String	visionSbu="-1";
	private	String	costCenter="";
	private	String	currency="";
	private	String	misCurrency="";
	private	int		accrualStatusNt=0;
	private	int		accrualStatus=-1;
	private	String	creditLine="";
	private	String	poolCode="";
	private	int		sourceIdNt=0;
	private	int		sourceId=-1;
	private	int		recordTypeNt=0;
	private	int		recordType=-1;
	private	String	originalOuc="";
	private	String	financialAttribute1="";
	private	String	financialAttribute2="";
	private	String	financialAttribute3="";
	private	String	accountOfficer="";
	private	String	accountOfficerName="";
	private	String	officeAccount="";
	private String	frlLineBs = "";
	private String	frlLineBsDesc = "";
	private String	frlLinePl = "";
	private String	frlLinePlDesc = "";
	private String	mrlLine = "";
	private String	mrlLineDesc = "";
	private String	product = "";
	private String	productDesc = "";
	private String	glProduct = "";
	private String	glProductDesc = "";
	private String	oucOverride = "";
	private String	oucOverrideDesc = "";
	private String	oucProduct = "";
	private String	oucProductDesc = "";
	private List<FinDlyAuditVb> finDlyAudit = new ArrayList<FinDlyAuditVb>(0);
	private List<FinDlyBalancesVb> finDlyBalances = new ArrayList<FinDlyBalancesVb>(0);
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
	public String getSequenceFd() {
		return sequenceFd;
	}
	public void setSequenceFd(String sequenceFd) {
		this.sequenceFd = sequenceFd;
	}
	public String getCustomerId() {
		return customerId;
	}
	public void setCustomerId(String customerId) {
		this.customerId = customerId;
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
	public String getOriginalOuc() {
		return originalOuc;
	}
	public void setOriginalOuc(String originalOuc) {
		this.originalOuc = originalOuc;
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
	public String getOfficeAccount() {
		return officeAccount;
	}
	public void setOfficeAccount(String officeAccount) {
		this.officeAccount = officeAccount;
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
	public List<FinDlyAuditVb> getFinDlyAudit() {
		return finDlyAudit;
	}
	public void setFinDlyAudit(List<FinDlyAuditVb> finDlyAudit) {
		this.finDlyAudit = finDlyAudit;
	}
	public List<FinDlyBalancesVb> getFinDlyBalances() {
		return finDlyBalances;
	}
	public void setFinDlyBalances(List<FinDlyBalancesVb> finDlyBalances) {
		this.finDlyBalances = finDlyBalances;
	}
}
