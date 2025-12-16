package com.vision.vb;

public class BudgetGrowthRatesVb extends CommonVb{
	private String year="";
	private int dataSourceAt = 10;
	private String dataSource= "-1";
	private String country="";
	private String leBook="";
	private String visionOuc="";
	private String visionOucDesc="";
	private int visionSbuAt = 3;
	private String visionSbu = "-1";
	private String accountOfficer="";
	private String accountOfficerDesc="";
	private String currency="";
	private String name="";
	private String mrlLine="";
	private String mrlLineDesc="";
	private String mgtLine="";
	private String product="";
	private String productDesc = "";
	private int balTypeNt = 24;
	private int balType = -1;
	private String pillars3 = "-1";
	private int pillars3At = 612;	
	private String growthRate01="";
	private String growthRate02="";
	private String growthRate03="";
	private String growthRate04="";
	private String growthRate05="";
	private String growthRate06="";
	private String growthRate07="";
	private String growthRate08="";
	private String growthRate09="";
	private String growthRate10="";
	private String growthRate11="";
	private String growthRate12="";
	private String profitRate01="";
	private String profitRate02="";
	private String profitRate03="";
	private String profitRate04="";
	private String profitRate05="";
	private String profitRate06="";
	private String profitRate07="";
	private String profitRate08="";
	private String profitRate09="";
	private String profitRate10="";
	private String profitRate11="";
	private String profitRate12="";
	private String accountFees01="";
	private String accountFees02="";
	private String accountFees03="";
	private String accountFees04="";
	private String accountFees05="";
	private String accountFees06="";
	private String accountFees07="";
	private String accountFees08="";
	private String accountFees09="";
	private String accountFees10="";
	private String accountFees11="";
	private String accountFees12="";
	private String fixedAmount01="";
	private String fixedAmount02="";
	private String fixedAmount03="";
	private String fixedAmount04="";
	private String fixedAmount05="";
	private String fixedAmount06="";
	private String fixedAmount07="";
	private String fixedAmount08="";
	private String fixedAmount09="";
	private String fixedAmount10="";
	private String fixedAmount11="";
	private String fixedAmount12="";
	private String pyDecBal="";
	private int budgetRateStatusNt = 1;
	private int budgetRateStatus = -1;
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public int getDataSourceAt() {
		return dataSourceAt;
	}
	public void setDataSourceAt(int dataSourceAt) {
		this.dataSourceAt = dataSourceAt;
	}
	public String getDataSource() {
		return dataSource;
	}
	public void setDataSource(String dataSource) {
		this.dataSource = dataSource;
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
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getMrlLine() {
		return mrlLine;
	}
	public void setMrlLine(String mrlLine) {
		this.mrlLine = mrlLine;
	}
	public String getProduct() {
		return product;
	}
	public void setProduct(String product) {
		this.product = product;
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
	public String getGrowthRate01() {
		return growthRate01;
	}
	public void setGrowthRate01(String growthRate01) {
		this.growthRate01 = growthRate01;
	}
	public String getGrowthRate02() {
		return growthRate02;
	}
	public void setGrowthRate02(String growthRate02) {
		this.growthRate02 = growthRate02;
	}
	public String getGrowthRate03() {
		return growthRate03;
	}
	public void setGrowthRate03(String growthRate03) {
		this.growthRate03 = growthRate03;
	}
	public String getGrowthRate04() {
		return growthRate04;
	}
	public void setGrowthRate04(String growthRate04) {
		this.growthRate04 = growthRate04;
	}
	public String getGrowthRate05() {
		return growthRate05;
	}
	public void setGrowthRate05(String growthRate05) {
		this.growthRate05 = growthRate05;
	}
	public String getGrowthRate06() {
		return growthRate06;
	}
	public void setGrowthRate06(String growthRate06) {
		this.growthRate06 = growthRate06;
	}
	public String getGrowthRate07() {
		return growthRate07;
	}
	public void setGrowthRate07(String growthRate07) {
		this.growthRate07 = growthRate07;
	}
	public String getGrowthRate08() {
		return growthRate08;
	}
	public void setGrowthRate08(String growthRate08) {
		this.growthRate08 = growthRate08;
	}
	public String getGrowthRate09() {
		return growthRate09;
	}
	public void setGrowthRate09(String growthRate09) {
		this.growthRate09 = growthRate09;
	}
	public String getGrowthRate10() {
		return growthRate10;
	}
	public void setGrowthRate10(String growthRate10) {
		this.growthRate10 = growthRate10;
	}
	public String getGrowthRate11() {
		return growthRate11;
	}
	public void setGrowthRate11(String growthRate11) {
		this.growthRate11 = growthRate11;
	}
	public String getGrowthRate12() {
		return growthRate12;
	}
	public void setGrowthRate12(String growthRate12) {
		this.growthRate12 = growthRate12;
	}
	public String getProfitRate01() {
		return profitRate01;
	}
	public void setProfitRate01(String profitRate01) {
		this.profitRate01 = profitRate01;
	}
	public String getProfitRate02() {
		return profitRate02;
	}
	public void setProfitRate02(String profitRate02) {
		this.profitRate02 = profitRate02;
	}
	public String getProfitRate03() {
		return profitRate03;
	}
	public void setProfitRate03(String profitRate03) {
		this.profitRate03 = profitRate03;
	}
	public String getProfitRate04() {
		return profitRate04;
	}
	public void setProfitRate04(String profitRate04) {
		this.profitRate04 = profitRate04;
	}
	public String getProfitRate05() {
		return profitRate05;
	}
	public void setProfitRate05(String profitRate05) {
		this.profitRate05 = profitRate05;
	}
	public String getProfitRate06() {
		return profitRate06;
	}
	public void setProfitRate06(String profitRate06) {
		this.profitRate06 = profitRate06;
	}
	public String getProfitRate07() {
		return profitRate07;
	}
	public void setProfitRate07(String profitRate07) {
		this.profitRate07 = profitRate07;
	}
	public String getProfitRate08() {
		return profitRate08;
	}
	public void setProfitRate08(String profitRate08) {
		this.profitRate08 = profitRate08;
	}
	public String getProfitRate09() {
		return profitRate09;
	}
	public void setProfitRate09(String profitRate09) {
		this.profitRate09 = profitRate09;
	}
	public String getProfitRate10() {
		return profitRate10;
	}
	public void setProfitRate10(String profitRate10) {
		this.profitRate10 = profitRate10;
	}
	public String getProfitRate11() {
		return profitRate11;
	}
	public void setProfitRate11(String profitRate11) {
		this.profitRate11 = profitRate11;
	}
	public String getProfitRate12() {
		return profitRate12;
	}
	public void setProfitRate12(String profitRate12) {
		this.profitRate12 = profitRate12;
	}
	public String getAccountFees01() {
		return accountFees01;
	}
	public void setAccountFees01(String accountFees01) {
		this.accountFees01 = accountFees01;
	}
	public String getAccountFees02() {
		return accountFees02;
	}
	public void setAccountFees02(String accountFees02) {
		this.accountFees02 = accountFees02;
	}
	public String getAccountFees03() {
		return accountFees03;
	}
	public void setAccountFees03(String accountFees03) {
		this.accountFees03 = accountFees03;
	}
	public String getAccountFees04() {
		return accountFees04;
	}
	public void setAccountFees04(String accountFees04) {
		this.accountFees04 = accountFees04;
	}
	public String getAccountFees05() {
		return accountFees05;
	}
	public void setAccountFees05(String accountFees05) {
		this.accountFees05 = accountFees05;
	}
	public String getAccountFees06() {
		return accountFees06;
	}
	public void setAccountFees06(String accountFees06) {
		this.accountFees06 = accountFees06;
	}
	public String getAccountFees07() {
		return accountFees07;
	}
	public void setAccountFees07(String accountFees07) {
		this.accountFees07 = accountFees07;
	}
	public String getAccountFees08() {
		return accountFees08;
	}
	public void setAccountFees08(String accountFees08) {
		this.accountFees08 = accountFees08;
	}
	public String getAccountFees09() {
		return accountFees09;
	}
	public void setAccountFees09(String accountFees09) {
		this.accountFees09 = accountFees09;
	}
	public String getAccountFees10() {
		return accountFees10;
	}
	public void setAccountFees10(String accountFees10) {
		this.accountFees10 = accountFees10;
	}
	public String getAccountFees11() {
		return accountFees11;
	}
	public void setAccountFees11(String accountFees11) {
		this.accountFees11 = accountFees11;
	}
	public String getAccountFees12() {
		return accountFees12;
	}
	public void setAccountFees12(String accountFees12) {
		this.accountFees12 = accountFees12;
	}
	public String getFixedAmount01() {
		return fixedAmount01;
	}
	public void setFixedAmount01(String fixedAmount01) {
		this.fixedAmount01 = fixedAmount01;
	}
	public String getFixedAmount02() {
		return fixedAmount02;
	}
	public void setFixedAmount02(String fixedAmount02) {
		this.fixedAmount02 = fixedAmount02;
	}
	public String getFixedAmount03() {
		return fixedAmount03;
	}
	public void setFixedAmount03(String fixedAmount03) {
		this.fixedAmount03 = fixedAmount03;
	}
	public String getFixedAmount04() {
		return fixedAmount04;
	}
	public void setFixedAmount04(String fixedAmount04) {
		this.fixedAmount04 = fixedAmount04;
	}
	public String getFixedAmount05() {
		return fixedAmount05;
	}
	public void setFixedAmount05(String fixedAmount05) {
		this.fixedAmount05 = fixedAmount05;
	}
	public String getFixedAmount06() {
		return fixedAmount06;
	}
	public void setFixedAmount06(String fixedAmount06) {
		this.fixedAmount06 = fixedAmount06;
	}
	public String getFixedAmount07() {
		return fixedAmount07;
	}
	public void setFixedAmount07(String fixedAmount07) {
		this.fixedAmount07 = fixedAmount07;
	}
	public String getFixedAmount08() {
		return fixedAmount08;
	}
	public void setFixedAmount08(String fixedAmount08) {
		this.fixedAmount08 = fixedAmount08;
	}
	public String getFixedAmount09() {
		return fixedAmount09;
	}
	public void setFixedAmount09(String fixedAmount09) {
		this.fixedAmount09 = fixedAmount09;
	}
	public String getFixedAmount10() {
		return fixedAmount10;
	}
	public void setFixedAmount10(String fixedAmount10) {
		this.fixedAmount10 = fixedAmount10;
	}
	public String getFixedAmount11() {
		return fixedAmount11;
	}
	public void setFixedAmount11(String fixedAmount11) {
		this.fixedAmount11 = fixedAmount11;
	}
	public String getFixedAmount12() {
		return fixedAmount12;
	}
	public void setFixedAmount12(String fixedAmount12) {
		this.fixedAmount12 = fixedAmount12;
	}
	public int getBudgetRateStatusNt() {
		return budgetRateStatusNt;
	}
	public void setBudgetRateStatusNt(int budgetRateStatusNt) {
		this.budgetRateStatusNt = budgetRateStatusNt;
	}
	public int getBudgetRateStatus() {
		return budgetRateStatus;
	}
	public void setBudgetRateStatus(int budgetRateStatus) {
		this.budgetRateStatus = budgetRateStatus;
	}
	public String getPyDecBal() {
		return pyDecBal;
	}
	public void setPyDecBal(String pyDecBal) {
		this.pyDecBal = pyDecBal;
	}
	public String getVisionOucDesc() {
		return visionOucDesc;
	}
	public void setVisionOucDesc(String visionOucDesc) {
		this.visionOucDesc = visionOucDesc;
	}
	public String getAccountOfficerDesc() {
		return accountOfficerDesc;
	}
	public void setAccountOfficerDesc(String accountOfficerDesc) {
		this.accountOfficerDesc = accountOfficerDesc;
	}
	public String getMrlLineDesc() {
		return mrlLineDesc;
	}
	public void setMrlLineDesc(String mrlLineDesc) {
		this.mrlLineDesc = mrlLineDesc;
	}
	public String getProductDesc() {
		return productDesc;
	}
	public void setProductDesc(String productDesc) {
		this.productDesc = productDesc;
	}
	public String getMgtLine() {
		return mgtLine;
	}
	public void setMgtLine(String mgtLine) {
		this.mgtLine = mgtLine;
	}
	public int getpillars3At() {
		return pillars3At;
	}
	public void setpillars3At(int pillars3At) {
		this.pillars3At = pillars3At;
	}
	public String getpillars3() {
		return pillars3;
	}
	public void setpillars3(String pillars3) {
		this.pillars3 = pillars3;
	}
}
