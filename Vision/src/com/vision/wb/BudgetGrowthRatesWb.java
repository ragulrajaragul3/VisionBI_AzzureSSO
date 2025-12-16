package com.vision.wb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.BudgetGrowthRatesDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.BudgetGrowthRatesVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
public class BudgetGrowthRatesWb extends AbstractWorkerBean<BudgetGrowthRatesVb>{
	private BudgetGrowthRatesDao budgetGrowthRatesDao;
	public static Logger logger = Logger.getLogger(BudgetGrowthRatesWb.class);
	
	
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);//Status
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7); 
			arrListLocal.add(collTemp);// Record Indicator
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24, new int[]{1,3});
			arrListLocal.add(collTemp);// Ball Type
			String dataSource = getVisionVariableValue("PLANNING_DATA_SOURCE");
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(10, new String[]{dataSource}, null);
			arrListLocal.add(collTemp);// Data Source
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(3, new String[]{"NA"}, null);
			arrListLocal.add(collTemp); // Vision SBU
			String defaultAccountOfficer = getVisionVariableValue("DEFAULT_AO");
			arrListLocal.add(defaultAccountOfficer); // Account Office
			String restrictedMgtLines ="G031020,G031030,G031040,G031050,G031060,G031070,G031080,G032010,G032020,G032030,G032040,G031110,G031120,G022180,G032060"; 
			arrListLocal.add(restrictedMgtLines);// MGT Lines
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("BUDGET_GROWTH_RATE_NEW"); 
			arrListLocal.add(collTemp);			//Verfication Requred
			String year = getVisionVariableValue("PLANNING_YEAR");
			arrListLocal.add(year);// Year
			arrListLocal.add(dataSource);//Data Source
			String defaultCountry = getVisionVariableValue("DEFAULT_COUNTRY"); 
			arrListLocal.add(defaultCountry);// Country
			String defaultLeBook = getVisionVariableValue("DEFAULT_LE_BOOK"); 
			arrListLocal.add(defaultLeBook);// le book
			String defaultProduct = getVisionVariableValue("DEFAULT_PRODUCT");
			arrListLocal.add(defaultProduct); // Product
			String accountOfficerName = getBudgetGrowthRatesDao().getAccountOfficerName(defaultCountry, defaultLeBook, defaultAccountOfficer);
			arrListLocal.add(accountOfficerName); // Account office name
			String productDesc = getBudgetGrowthRatesDao().getProductDescription(defaultProduct);
			arrListLocal.add(productDesc); //Product Desc
			String localCurrency = getBudgetGrowthRatesDao().getLocalCurrency(defaultCountry, defaultLeBook);
			arrListLocal.add(localCurrency);//Currencey
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(612);
			arrListLocal.add(collTemp);//Pillars3
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<BudgetGrowthRatesVb> approvedCollection, List<BudgetGrowthRatesVb> pendingCollection) {
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lyear = new ReviewResultVb("Year",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getYear(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getYear());
		lResult.add(lyear);		
		ReviewResultVb lABApplicationCode = new ReviewResultVb("Data Source",(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), pendingCollection.get(0).getDataSource()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>) collTemp.get(3), approvedCollection.get(0).getDataSource()));
		lResult.add(lABApplicationCode);
		ReviewResultVb lCountry = new ReviewResultVb("Country",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb("LE Book",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lVisionOuc = new ReviewResultVb("Vision OUC",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVisionOuc(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVisionOuc());
		lResult.add(lVisionOuc);		
		ReviewResultVb lVisionSbu = new ReviewResultVb("Vision SBU",
				(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getVisionSbu()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getVisionSbu()));
		lResult.add(lVisionSbu);
		ReviewResultVb lCurrency = new ReviewResultVb("Currency",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lAccountOfficer = new ReviewResultVb("Account Officer",
				(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountOfficer(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountOfficer());
		lResult.add(lAccountOfficer);
		ReviewResultVb lAccountBucketsCode = new ReviewResultVb("MGT Line",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMgtLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMgtLine());
		lResult.add(lAccountBucketsCode);
		ReviewResultVb lACBucketDesc = new ReviewResultVb("Product",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProduct(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProduct());
		lResult.add(lACBucketDesc);
		ReviewResultVb lBalType = new ReviewResultVb("Bal Type",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2), approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);		
		ReviewResultVb lAmountStart = new ReviewResultVb("PY Dec Bal",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPyDecBal(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPyDecBal());
		lResult.add(lAmountStart);
		ReviewResultVb lPillars3 = new ReviewResultVb("Pillars 3",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getpillars3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getpillars3() );
		lResult.add(lPillars3);
		ReviewResultVb lGrowthRate1 = new ReviewResultVb("Growth Rate 1",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate01(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate01());
		lResult.add(lGrowthRate1);
		ReviewResultVb lGrowthRate2 = new ReviewResultVb("Growth Rate 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate02(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate02());
		lResult.add(lGrowthRate2);
		ReviewResultVb lGrowthRate3 = new ReviewResultVb("Growth Rate 3",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate03(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate03());
		lResult.add(lGrowthRate3);
		ReviewResultVb lGrowthRate4 = new ReviewResultVb("Growth Rate 4",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate04(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate04());
		lResult.add(lGrowthRate4);
		ReviewResultVb lGrowthRate5 = new ReviewResultVb("Growth Rate 5",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate05(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate05());
		lResult.add(lGrowthRate5);
		ReviewResultVb lGrowthRate6 = new ReviewResultVb("Growth Rate 6",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate06(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate06());
		lResult.add(lGrowthRate6);
		ReviewResultVb lGrowthRate7 = new ReviewResultVb("Growth Rate 7",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate07(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate07());
		lResult.add(lGrowthRate7);
		ReviewResultVb lGrowthRate8 = new ReviewResultVb("Growth Rate 8",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate08(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate08());
		lResult.add(lGrowthRate8);
		ReviewResultVb lGrowthRate9 = new ReviewResultVb("Growth Rate 9",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate09(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate09());
		lResult.add(lGrowthRate9);
		ReviewResultVb lGrowthRate10 = new ReviewResultVb("Growth Rate 10",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate10(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate10());
		lResult.add(lGrowthRate10);
		ReviewResultVb lGrowthRate11 = new ReviewResultVb("Growth Rate 11",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate11(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate11());
		lResult.add(lGrowthRate11);
		ReviewResultVb lGrowthRate12 = new ReviewResultVb("Growth Rate 12",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGrowthRate12(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGrowthRate12());
		lResult.add(lGrowthRate12);
		
		ReviewResultVb lProfitRate1 = new ReviewResultVb("Profit Rate 1",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate01(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate01());
		lResult.add(lProfitRate1);
		ReviewResultVb lProfitRate2 = new ReviewResultVb("Profit Rate 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate02(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate02());
		lResult.add(lProfitRate2);
		ReviewResultVb lProfitRate3 = new ReviewResultVb("Profit Rate 3",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate03(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate03());
		lResult.add(lProfitRate3);
		ReviewResultVb lProfitRate4 = new ReviewResultVb("Profit Rate 4",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate04(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate04());
		lResult.add(lProfitRate4);
		ReviewResultVb lProfitRate5 = new ReviewResultVb("Profit Rate 5",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate05(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate05());
		lResult.add(lProfitRate5);
		ReviewResultVb lProfitRate6 = new ReviewResultVb("Profit Rate 6",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate06(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate06());
		lResult.add(lProfitRate6);
		ReviewResultVb lProfitRate7 = new ReviewResultVb("Profit Rate 7",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate07(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate07());
		lResult.add(lProfitRate7);
		ReviewResultVb lProfitRate8 = new ReviewResultVb("Profit Rate 8",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate08(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate08());
		lResult.add(lProfitRate8);
		ReviewResultVb lProfitRate9 = new ReviewResultVb("Profit Rate 9",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate09(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate09());
		lResult.add(lProfitRate9);
		ReviewResultVb lProfitRate10 = new ReviewResultVb("Profit Rate 10",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate10(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate10());
		lResult.add(lProfitRate10);
		ReviewResultVb lProfitRate11 = new ReviewResultVb("Profit Rate 11",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate11(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate11());
		lResult.add(lProfitRate11);
		ReviewResultVb lProfitRate12 = new ReviewResultVb("Profit Rate 12",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProfitRate12(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProfitRate12());
		lResult.add(lProfitRate12);
		ReviewResultVb lAccountFees1 = new ReviewResultVb("Account Fees 1",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees01(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees01());
		lResult.add(lAccountFees1);
		ReviewResultVb lAccountFees2 = new ReviewResultVb("Account Fees 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees02(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees02());
		lResult.add(lAccountFees2);
		ReviewResultVb lAccountFees3 = new ReviewResultVb("Account Fees 3",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees03(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees03());
		lResult.add(lAccountFees3);
		ReviewResultVb lAccountFees4 = new ReviewResultVb("Account Fees 4",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees04(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees04());
		lResult.add(lAccountFees4);
		ReviewResultVb lAccountFees5 = new ReviewResultVb("Account Fees 5",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees05(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees05());
		lResult.add(lAccountFees5);
		ReviewResultVb lAccountFees6 = new ReviewResultVb("Account Fees 6",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees06(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees06());
		lResult.add(lAccountFees6);
		ReviewResultVb lAccountFees7 = new ReviewResultVb("Account Fees 7",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees07(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees07());
		lResult.add(lAccountFees7);
		ReviewResultVb lAccountFees8 = new ReviewResultVb("Account Fees 8",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees08(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees08());
		lResult.add(lAccountFees8);
		ReviewResultVb lAccountFees9 = new ReviewResultVb("Account Fees 9",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees09(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees09());
		lResult.add(lAccountFees9);
		ReviewResultVb lAccountFees10 = new ReviewResultVb("Account Fees 10",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees10(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees10());
		lResult.add(lAccountFees10);
		ReviewResultVb lAccountFees11 = new ReviewResultVb("Account Fees 11",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees11(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees11());
		lResult.add(lAccountFees11);
		ReviewResultVb lAccountFees12 = new ReviewResultVb("Account Fees 12",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getAccountFees12(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getAccountFees12());
		lResult.add(lAccountFees12);

		ReviewResultVb lFixedAmount1 = new ReviewResultVb("Fixed Amount 1",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount01(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount01());
		lResult.add(lFixedAmount1);
		ReviewResultVb lFixedAmount2 = new ReviewResultVb("Fixed Amount 2",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount02(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount02());
		lResult.add(lFixedAmount2);
		ReviewResultVb lFixedAmount3 = new ReviewResultVb("Fixed Amount 3",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount03(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount03());
		lResult.add(lFixedAmount3);
		ReviewResultVb lFixedAmount4 = new ReviewResultVb("Fixed Amount 4",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount04(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount04());
		lResult.add(lFixedAmount4);
		ReviewResultVb lFixedAmount5 = new ReviewResultVb("Fixed Amount 5",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount05(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount05());
		lResult.add(lFixedAmount5);
		ReviewResultVb lFixedAmount6 = new ReviewResultVb("Fixed Amount 6",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount06(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount06());
		lResult.add(lFixedAmount6);
		ReviewResultVb lFixedAmount7 = new ReviewResultVb("Fixed Amount 7",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount07(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount07());
		lResult.add(lFixedAmount7);
		ReviewResultVb lFixedAmount8 = new ReviewResultVb("Fixed Amount 8",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount08(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount08());
		lResult.add(lFixedAmount8);
		ReviewResultVb lFixedAmount9 = new ReviewResultVb("Fixed Amount 9",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount09(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount09());
		lResult.add(lFixedAmount9);
		ReviewResultVb lFixedAmount10 = new ReviewResultVb("Fixed Amount 10",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount10(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount10());
		lResult.add(lFixedAmount10);
		ReviewResultVb lFixedAmount11 = new ReviewResultVb("Fixed Amount 11",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount11(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount11());
		lResult.add(lFixedAmount11);
		ReviewResultVb lFixedAmount12 = new ReviewResultVb("Fixed Amount 12",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFixedAmount12(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFixedAmount12());
		lResult.add(lFixedAmount12);
		
		ReviewResultVb lAcBucketStatus = new ReviewResultVb("Budget Growth Rate Status",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), pendingCollection.get(0).getBudgetRateStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0), approvedCollection.get(0).getBudgetRateStatus()));
		lResult.add(lAcBucketStatus);
		ReviewResultVb lRecordIndicator = new ReviewResultVb("Record Indicator",(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1), approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb("Maker",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb("Verifier",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb("Date Last Modified",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb("Date Creation",(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}

	@Override
	protected void setAtNtValues(BudgetGrowthRatesVb vObject) {
		vObject.setDataSourceAt(10);
		vObject.setVisionSbuAt(3);
		vObject.setBalTypeNt(24);
		vObject.setBudgetRateStatusNt(1);
		vObject.setRecordIndicatorNt(7);
	}
	@Override
	public List<ReviewResultVb> reviewRecord(BudgetGrowthRatesVb vObject){
		
		try{
			/*MRL_line is gained by using MGT_line */
			String mrlLine = getBudgetGrowthRatesDao().getMrlLineByMgtLine(vObject);
			vObject.setMrlLine(mrlLine);
			List<BudgetGrowthRatesVb> approvedCollection = getScreenDao().getQueryResults(vObject,1);
			List<BudgetGrowthRatesVb> pendingCollection = getScreenDao().getQueryResults(vObject,0);
			return transformToReviewResults(approvedCollection,pendingCollection);
		}catch(Exception exceptionCode){
			return null;
		}
	}
	@Override
	public ExceptionCode getQueryResults(BudgetGrowthRatesVb vObject){
		/*MRL_line is gained by using MGT_line */
		String mrlLine = getBudgetGrowthRatesDao().getMrlLineByMgtLine(vObject);
		if(!ValidationUtil.isValid(mrlLine)){
			ExceptionCode exceptionCode = new ExceptionCode();
				String msg ="MRL Line does not exists for the MGT Line["+vObject.getMgtLine()+"] in MGT_EXPAND table.";			
				exceptionCode.setErrorMsg(msg);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
		}
		vObject.setMrlLine(mrlLine);
		int intStatus = 1;
		setVerifReqDeleteType(vObject);
		List<BudgetGrowthRatesVb> collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		if (collTemp.size() == 0){
			intStatus = 0;
			collTemp = getScreenDao().getQueryResults(vObject,intStatus);
		}
		if(collTemp.size() == 0){
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 16, "Query", "");
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}else{
			doSetDesctiptionsAfterQuery(((ArrayList<BudgetGrowthRatesVb>)collTemp).get(0));
			ExceptionCode exceptionCode = CommonUtils.getResultObject(getScreenDao().getServiceDesc(), 1, "Query", "");
			getScreenDao().fetchMakerVerifierNames(((ArrayList<BudgetGrowthRatesVb>)collTemp).get(0));
			((ArrayList<BudgetGrowthRatesVb>)collTemp).get(0).setVerificationRequired(vObject.isVerificationRequired());
			((ArrayList<BudgetGrowthRatesVb>)collTemp).get(0).setStaticDelete(vObject.isStaticDelete());
			exceptionCode.setOtherInfo(((ArrayList<BudgetGrowthRatesVb>)collTemp).get(0));
			return exceptionCode;
		}
	}
	/*@Override
	public ExceptionCode bulkReject(List<BudgetGrowthRatesVb> vObjects,BudgetGrowthRatesVb queryPopObj){
		ExceptionCode exceptionCode  = null;
		DeepCopy<BudgetGrowthRatesVb> deepCopy = new DeepCopy<BudgetGrowthRatesVb>();
		List<BudgetGrowthRatesVb> clonedObjects = null;
		try{
			setVerifReqDeleteType(queryPopObj);
			clonedObjects = deepCopy.copyCollection(vObjects);
			exceptionCode =  getScreenDao().doBulkReject(vObjects);
			ArrayList<BudgetGrowthRatesVb> tmpResult = (ArrayList<BudgetGrowthRatesVb>) getQueryPopupResults(queryPopObj);
			exceptionCode.setOtherInfo(tmpResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Bulk Reject Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObjects);
			return exceptionCode;
		}
	}
	@Override
	public ExceptionCode bulkApprove(List<BudgetGrowthRatesVb> vObjects,BudgetGrowthRatesVb queryPopObj){
		ExceptionCode exceptionCode  = null;
		DeepCopy<BudgetGrowthRatesVb> deepCopy = new DeepCopy<BudgetGrowthRatesVb>();
		List<BudgetGrowthRatesVb> clonedObjects = null;
		try{
			setVerifReqDeleteType(queryPopObj);
			clonedObjects = deepCopy.copyCollection(vObjects);
			exceptionCode =  getScreenDao().bulkApprove(vObjects,queryPopObj.isStaticDelete());
			ArrayList<BudgetGrowthRatesVb> tmpResult = (ArrayList<BudgetGrowthRatesVb>) getQueryPopupResults(queryPopObj);
			exceptionCode.setOtherInfo(tmpResult);
			return exceptionCode;
		}catch(RuntimeCustomException rex){
			logger.error("Bulk Approve Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setOtherInfo(clonedObjects);
			return exceptionCode;
		}
	}*/
	@Override
	protected  ExceptionCode doValidate(BudgetGrowthRatesVb vObject){
		vObject.setPyDecBal(vObject.getPyDecBal().replaceAll(",", ""));
		vObject.setGrowthRate01(vObject.getGrowthRate01().replaceAll(",", ""));
		vObject.setGrowthRate02(vObject.getGrowthRate02().replaceAll(",", ""));
		vObject.setGrowthRate03(vObject.getGrowthRate03().replaceAll(",", ""));
		vObject.setGrowthRate04(vObject.getGrowthRate04().replaceAll(",", ""));
		vObject.setGrowthRate05(vObject.getGrowthRate05().replaceAll(",", ""));
		vObject.setGrowthRate06(vObject.getGrowthRate06().replaceAll(",", ""));
		vObject.setGrowthRate07(vObject.getGrowthRate07().replaceAll(",", ""));
		vObject.setGrowthRate08(vObject.getGrowthRate08().replaceAll(",", ""));
		vObject.setGrowthRate09(vObject.getGrowthRate09().replaceAll(",", ""));
		vObject.setGrowthRate10(vObject.getGrowthRate10().replaceAll(",", ""));
		vObject.setGrowthRate11(vObject.getGrowthRate11().replaceAll(",", ""));
		vObject.setGrowthRate12(vObject.getGrowthRate12().replaceAll(",", ""));
		
		/*vObject.setAccountFees01(vObject.getAccountFees01().replaceAll(",", ""));
		vObject.setAccountFees02(vObject.getAccountFees02().replaceAll(",", ""));
		vObject.setAccountFees03(vObject.getAccountFees03().replaceAll(",", ""));
		vObject.setAccountFees04(vObject.getAccountFees04().replaceAll(",", ""));
		vObject.setAccountFees05(vObject.getAccountFees05().replaceAll(",", ""));
		vObject.setAccountFees06(vObject.getAccountFees06().replaceAll(",", ""));
		vObject.setAccountFees07(vObject.getAccountFees07().replaceAll(",", ""));
		vObject.setAccountFees08(vObject.getAccountFees08().replaceAll(",", ""));
		vObject.setAccountFees09(vObject.getAccountFees09().replaceAll(",", ""));
		vObject.setAccountFees10(vObject.getAccountFees10().replaceAll(",", ""));
		vObject.setAccountFees11(vObject.getAccountFees11().replaceAll(",", ""));
		vObject.setAccountFees12(vObject.getAccountFees12().replaceAll(",", ""));*/
		
		vObject.setFixedAmount01(vObject.getFixedAmount01().replaceAll(",", ""));
		vObject.setFixedAmount02(vObject.getFixedAmount02().replaceAll(",", ""));
		vObject.setFixedAmount03(vObject.getFixedAmount03().replaceAll(",", ""));
		vObject.setFixedAmount04(vObject.getFixedAmount04().replaceAll(",", ""));
		vObject.setFixedAmount05(vObject.getFixedAmount05().replaceAll(",", ""));
		vObject.setFixedAmount06(vObject.getFixedAmount06().replaceAll(",", ""));
		vObject.setFixedAmount07(vObject.getFixedAmount07().replaceAll(",", ""));
		vObject.setFixedAmount08(vObject.getFixedAmount08().replaceAll(",", ""));
		vObject.setFixedAmount09(vObject.getFixedAmount09().replaceAll(",", ""));
		vObject.setFixedAmount10(vObject.getFixedAmount10().replaceAll(",", ""));
		vObject.setFixedAmount11(vObject.getFixedAmount11().replaceAll(",", ""));
		vObject.setFixedAmount12(vObject.getFixedAmount12().replaceAll(",", ""));

		vObject.setProfitRate01(vObject.getProfitRate01().replaceAll(",", ""));
		vObject.setProfitRate02(vObject.getProfitRate02().replaceAll(",", ""));
		vObject.setProfitRate03(vObject.getProfitRate03().replaceAll(",", ""));
		vObject.setProfitRate04(vObject.getProfitRate04().replaceAll(",", ""));
		vObject.setProfitRate05(vObject.getProfitRate05().replaceAll(",", ""));
		vObject.setProfitRate06(vObject.getProfitRate06().replaceAll(",", ""));
		vObject.setProfitRate07(vObject.getProfitRate07().replaceAll(",", ""));
		vObject.setProfitRate08(vObject.getProfitRate08().replaceAll(",", ""));
		vObject.setProfitRate09(vObject.getProfitRate09().replaceAll(",", ""));
		vObject.setProfitRate10(vObject.getProfitRate10().replaceAll(",", ""));
		vObject.setProfitRate11(vObject.getProfitRate11().replaceAll(",", ""));
		vObject.setProfitRate12(vObject.getProfitRate12().replaceAll(",", ""));
		if(!ValidationUtil.isValid(vObject.getMrlLine())){
			String mrlLine = getBudgetGrowthRatesDao().getMrlLineByMgtLine(vObject);
			if(!ValidationUtil.isValid(mrlLine)){
				ExceptionCode exceptionCode = new ExceptionCode();
					String msg ="MRL Line does not exists for the MGT Line["+vObject.getMgtLine()+"] in MGT_EXPAND table.";			
					exceptionCode.setErrorMsg(msg);
					exceptionCode.setOtherInfo(vObject);
					return exceptionCode;
			}
			vObject.setMrlLine(mrlLine);
		}
		return  null;
	}
	@Override
	protected void setVerifReqDeleteType(BudgetGrowthRatesVb vObject) {
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("BUDGET_GROWTH_RATE");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
		
	}
	@Override
	protected void doSetDesctiptionsAfterQuery(BudgetGrowthRatesVb vObject) {
		BudgetGrowthRatesVb vObj = getBudgetGrowthRatesDao().getMgtLineByMrlLine(vObject);
		//vObject.setMrlLine(vObj.getMrlLine());
		vObject.setMrlLineDesc(vObj.getMrlLineDesc());
	}
	private void doSetMgtLine(List<BudgetGrowthRatesVb> vObjects){
		if(vObjects!=null){
			for(BudgetGrowthRatesVb vObj:vObjects){
				getBudgetGrowthRatesDao().getMgtLineByMrlLine1(vObj);
			}
		}
	}
	@Override
	public List<BudgetGrowthRatesVb> getQueryPopupResults(BudgetGrowthRatesVb queryPopupObj){
		List<BudgetGrowthRatesVb> arrListLocal = new ArrayList<BudgetGrowthRatesVb>();
		try{
			setVerifReqDeleteType(queryPopupObj);
			List<BudgetGrowthRatesVb> arrListResult = getScreenDao().getQueryPopupResults(queryPopupObj);
			doSetMgtLine(arrListResult);
			if(arrListResult == null){
				arrListLocal.add(queryPopupObj);
			}else{
				arrListLocal.add(queryPopupObj);
				arrListLocal.addAll(arrListResult);
			}
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the QueryPopup results.", ex);
			return null;
		}
	}	
	@Override
	protected AbstractDao<BudgetGrowthRatesVb> getScreenDao() {
		return budgetGrowthRatesDao;
	}

	public BudgetGrowthRatesDao getBudgetGrowthRatesDao() {
		return budgetGrowthRatesDao;
	}

	public void setBudgetGrowthRatesDao(BudgetGrowthRatesDao budgetGrowthRatesDao) {
		this.budgetGrowthRatesDao = budgetGrowthRatesDao;
	}
}
