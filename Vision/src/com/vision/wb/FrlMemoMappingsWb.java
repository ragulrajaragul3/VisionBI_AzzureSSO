package com.vision.wb;

import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import org.apache.log4j.Logger;

import com.vision.dao.AbstractDao;
import com.vision.dao.FrlMemoMappingsDao;
import com.vision.dao.ProductAttributeLevelsDao;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.FrlMemoMappingsVb;
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ReviewResultVb;

public class FrlMemoMappingsWb extends AbstractWorkerBean<FrlMemoMappingsVb>{
	private FrlMemoMappingsDao frlMemoMappingsDao;
	private ProductAttributeLevelsDao productAttributeLevelsDao;
	public static Logger logger = Logger.getLogger(AccountsMappingWb.class);
	public ArrayList getPageLoadValues(){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(1);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(7);
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndNumSubTab(24,new int[]{1,2,3,4,11,12,15,60,90});//Bal_Type_NT - 24
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(24);//Source_Bal_Type_NT - 24
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(41, new int[]{0,2}, "ALPHA_SUBTAB_DESCRIPTION");//CB_Org_Code_AT -	41
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(42, new int[]{0,2}, "ALPHA_SUBTAB_DESCRIPTION");//CB_Economic_Act_Code_AT - 42
			arrListLocal.add(collTemp);
			collTemp = getNumSubTabDao().findNumSubTabsByNumTabAndStatus(23, new int[]{0,2});//Source_Id_NT	- 23
			arrListLocal.add(collTemp);			
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(82, new int[]{0,2}, "");//Issue_Category_AT	- 82
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(98, new int[]{0,2}, "");//Issue_Type_AT	- 98
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(84, new int[]{0,2}, "");//Issue_Portfolio_Type_AT - 84
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(83, new int[]{0,2}, "");//Quoted_Unquoted_AT - 83
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(85, new int[]{0,2}, "");//Issue_Govt_Nongov_AT - 85
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(86, new int[]{0,2}, "");//Issue_Market_Type_AT	- 86
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(90, new int[]{0,2}, "");//Fixed_Floating_Ind_AT	- 90
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(93, new int[]{0,2}, "");//Option_Type_AT -	93
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(94, new int[]{0,2}, "");//Put_Call_Ind_AT - 94
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(95, new int[]{0,2}, "");//Hedge_Trading_Ind_AT - 95
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(96, new int[]{0,2}, "");//Portfolio_Type_AT	- 96
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(31, new int[]{0,2}, "");//Contract_Attribute_1_AT - 31
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(32, new int[]{0,2}, "");//Contract_Attribute_2_AT - 32
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTabAndStatus(33, new int[]{0,2}, "");//Contract_Attribute_3_AT - 33
			arrListLocal.add(collTemp);
			List<AlphaSubTabVb> currencyOperandAC = new ArrayList<AlphaSubTabVb>(2);
			AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			currencyOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			currencyOperandAC.add(alphaSubTabVb);
			arrListLocal.add(currencyOperandAC);
			List<AlphaSubTabVb> domicleOperandAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			domicleOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			domicleOperandAC.add(alphaSubTabVb);
			arrListLocal.add(domicleOperandAC);
			List<AlphaSubTabVb> nationalityOperandAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			nationalityOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			nationalityOperandAC.add(alphaSubTabVb);
			arrListLocal.add(nationalityOperandAC);
			List<AlphaSubTabVb> residencyOperandAC = new ArrayList<AlphaSubTabVb>(2);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("=");
			alphaSubTabVb.setAlphaSubTab("=");
			residencyOperandAC.add(alphaSubTabVb);
			alphaSubTabVb = new AlphaSubTabVb();
			alphaSubTabVb.setDescription("!=");
			alphaSubTabVb.setAlphaSubTab("!=");
			residencyOperandAC.add(alphaSubTabVb);
			arrListLocal.add(residencyOperandAC);
			List tempList = new ArrayList<AlphaSubTabVb>();
			List<ProductAttributeLevelsVb> list  = getProductAttributeLevelsDao().getProductAttributeLevels();
			for(ProductAttributeLevelsVb lObject : list){
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(lObject.getProductAttributeLevel());
				vObject.setDescription(lObject.getProductAttributeLevel()+" - "+lObject.getProductAttributeLevelDesc());
				tempList.add(vObject);
			}
			arrListLocal.add(tempList);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(172); 
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(173);
			arrListLocal.add(collTemp);
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(174); 
			arrListLocal.add(collTemp);
			collTemp = getCommonDao().findVerificationRequiredAndStaticDelete("FRL_MEMO_MAPPINGS");
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	@Override
	protected List<ReviewResultVb> transformToReviewResults(List<FrlMemoMappingsVb> approvedCollection, List<FrlMemoMappingsVb> pendingCollection) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ArrayList collTemp = getPageLoadValues();
		if(pendingCollection != null)
			getScreenDao().fetchMakerVerifierNames(pendingCollection.get(0));
		if(approvedCollection != null)
			getScreenDao().fetchMakerVerifierNames(approvedCollection.get(0));
		ArrayList<ReviewResultVb> lResult = new ArrayList<ReviewResultVb>();
		ReviewResultVb lFrlLine = new ReviewResultVb(rsb.getString("frlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlLine());
		lResult.add(lFrlLine);
		ReviewResultVb lMapSequence = new ReviewResultVb(rsb.getString("mappingSequence"),(pendingCollection == null || pendingCollection.isEmpty())?"":String.valueOf(pendingCollection.get(0).getMappingSequence()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":String.valueOf(approvedCollection.get(0).getMappingSequence()));
		lResult.add(lMapSequence);
		ReviewResultVb lBalType = new ReviewResultVb(rsb.getString("balType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),pendingCollection.get(0).getBalType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(2),approvedCollection.get(0).getBalType()));
		lResult.add(lBalType);
		ReviewResultVb lFrlLineStart = new ReviewResultVb(rsb.getString("frlLineStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlLineStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlLineStart());
		lResult.add(lFrlLineStart);
		ReviewResultVb lFrlLineEnd = new ReviewResultVb(rsb.getString("frlLineEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFrlLineEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFrlLineEnd());
		lResult.add(lFrlLineEnd);
		ReviewResultVb lSourceBalType = new ReviewResultVb(rsb.getString("sourceBalType"),(pendingCollection == null || pendingCollection.isEmpty() || "".equalsIgnoreCase(pendingCollection.get(0).getSourceBalType()))?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),Integer.parseInt(pendingCollection.get(0).getSourceBalType())),
				(approvedCollection == null || approvedCollection.isEmpty() || "".equalsIgnoreCase(approvedCollection.get(0).getSourceBalType()))?"":getNtDescription((List<NumSubTabVb>) collTemp.get(3),Integer.parseInt(approvedCollection.get(0).getSourceBalType())));
		lResult.add(lSourceBalType);
		ReviewResultVb lMrlLine = new ReviewResultVb(rsb.getString("mrlLine"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMrlLine(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMrlLine());
		lResult.add(lMrlLine);
		ReviewResultVb lProductAttrLevel = new ReviewResultVb(rsb.getString("productAttributeLevel"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttributeLevel(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttributeLevel());
		lResult.add(lProductAttrLevel);
		ReviewResultVb lProductAttr = new ReviewResultVb(rsb.getString("productAttribute"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getProductAttribute(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getProductAttribute());
		lResult.add(lProductAttr);
		ReviewResultVb lCountry = new ReviewResultVb(rsb.getString("country"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCountry(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCountry());
		lResult.add(lCountry);
		ReviewResultVb lLeBook = new ReviewResultVb(rsb.getString("leBook"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getLeBook(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getLeBook());
		lResult.add(lLeBook);
		ReviewResultVb lBsGl = new ReviewResultVb(rsb.getString("bsGl"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getBsGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getBsGl());
		lResult.add(lBsGl);
		ReviewResultVb lPlGl = new ReviewResultVb(rsb.getString("plGL"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getPlGl(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getPlGl());
		lResult.add(lPlGl);
		ReviewResultVb lGlEnrichId = new ReviewResultVb(rsb.getString("glEnrichId"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getGlEnrichId(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getGlEnrichId());
		lResult.add(lGlEnrichId);
		ReviewResultVb lOfficeAccountStart = new ReviewResultVb(rsb.getString("officeAccountStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOfficeAccountStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOfficeAccountStart());
		lResult.add(lOfficeAccountStart);
		ReviewResultVb lOfficeAccountEnd = new ReviewResultVb(rsb.getString("officeAccountEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getOfficeAccountEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getOfficeAccountEnd());
		lResult.add(lOfficeAccountEnd);
		
		ReviewResultVb lCurrencyOperand = new ReviewResultVb(rsb.getString("currencyOperand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrencyOperand(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrencyOperand());
		lResult.add(lCurrencyOperand);
		ReviewResultVb lCurrency = new ReviewResultVb(rsb.getString("currency"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCurrency(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCurrency());
		lResult.add(lCurrency);
		ReviewResultVb lCbOrgCode = new ReviewResultVb(rsb.getString("cbOrgCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getCbOrgCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getCbOrgCode()));
		lResult.add(lCbOrgCode);
		ReviewResultVb lCbEconomicActCode = new ReviewResultVb(rsb.getString("cbEconomicActCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),pendingCollection.get(0).getCbEconomicActCode()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(5),approvedCollection.get(0).getCbEconomicActCode()));
		lResult.add(lCbEconomicActCode);
		ReviewResultVb lDomicileOperand = new ReviewResultVb(rsb.getString("domicileOperand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDomicileOperand() == ""?"":String.valueOf(pendingCollection.get(0).getDomicileOperand()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDomicileOperand() == ""?"":String.valueOf(approvedCollection.get(0).getDomicileOperand()));
		lResult.add(lDomicileOperand);
		ReviewResultVb lCbDomicile = new ReviewResultVb(rsb.getString("cbDomicile"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCbDomicile(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCbDomicile());
		lResult.add(lCbDomicile);
		ReviewResultVb lNationalityOperand = new ReviewResultVb(rsb.getString("nationalityOperand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNationalityOperand(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNationalityOperand());
		lResult.add(lNationalityOperand);
		ReviewResultVb lCbNationality = new ReviewResultVb(rsb.getString("cbNationality"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCbNationality(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCbNationality());
		lResult.add(lCbNationality);
		ReviewResultVb lResidenceOperand = new ReviewResultVb(rsb.getString("residenceOperand"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getResidenceOperand(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getResidenceOperand());
		lResult.add(lResidenceOperand);
		ReviewResultVb lCbResidence = new ReviewResultVb(rsb.getString("cbResidence"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getCbResidence(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getCbResidence());
		lResult.add(lCbResidence);
		ReviewResultVb lNaicsCode = new ReviewResultVb(rsb.getString("naicsCode"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getNaicsCode(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getNaicsCode());
		lResult.add(lNaicsCode);
		ReviewResultVb lCbOrgCode1 = new ReviewResultVb(rsb.getString("cbOrgCOde1"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getCbOrgCode1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getCbOrgCode1()));
		lResult.add(lCbOrgCode1);
		ReviewResultVb lCbOrgCode2 = new ReviewResultVb(rsb.getString("cbOrgCOde2"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getCbOrgCode2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getCbOrgCode2()));
		lResult.add(lCbOrgCode2);
		ReviewResultVb lCbOrgCode3 = new ReviewResultVb(rsb.getString("cbOrgCOde3"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),pendingCollection.get(0).getCbOrgCode3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(4),approvedCollection.get(0).getCbOrgCode3()));
		lResult.add(lCbOrgCode3);
		ReviewResultVb lDaysRemMatStart = new ReviewResultVb(rsb.getString("daysRemainingMatStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDaysRemainingMatStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDaysRemainingMatStart());
		lResult.add(lDaysRemMatStart);
		ReviewResultVb lDaysRemMatEnd = new ReviewResultVb(rsb.getString("daysRemainingMatEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDaysRemainingMatEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDaysRemainingMatEnd());
		lResult.add(lDaysRemMatEnd);
		ReviewResultVb lDaysStartMatStart = new ReviewResultVb(rsb.getString("daysStartMatStart"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDaysStartMatStart(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDaysStartMatStart());
		lResult.add(lDaysStartMatStart);
		ReviewResultVb lDaysStartMatEnd = new ReviewResultVb(rsb.getString("daysStartMatEnd"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDaysStartMatEnd(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDaysStartMatEnd());
		lResult.add(lDaysStartMatEnd);

		ReviewResultVb lSourceId = new ReviewResultVb(rsb.getString("sourceId"),(pendingCollection == null || pendingCollection.isEmpty() || "".equalsIgnoreCase(pendingCollection.get(0).getSourceId()))?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),Integer.parseInt(pendingCollection.get(0).getSourceId())),
				(approvedCollection == null || approvedCollection.isEmpty() || "".equalsIgnoreCase(approvedCollection.get(0).getSourceId()))?"":getNtDescription((List<NumSubTabVb>) collTemp.get(6),Integer.parseInt(approvedCollection.get(0).getSourceId())));		
		lResult.add(lSourceId);		
		ReviewResultVb lDealType = new ReviewResultVb(rsb.getString("DealType"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDealType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDealType());
		lResult.add(lDealType);
		ReviewResultVb lDealSubType = new ReviewResultVb(rsb.getString("DealSubType"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDealSubType(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDealSubType());
		lResult.add(lDealSubType);
		ReviewResultVb lIssueCatagory = new ReviewResultVb(rsb.getString("issueCategory"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),pendingCollection.get(0).getIssueCategory()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(7),approvedCollection.get(0).getIssueCategory()));
		lResult.add(lIssueCatagory);
		ReviewResultVb lIssueType = new ReviewResultVb(rsb.getString("issueType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),pendingCollection.get(0).getIssueType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(8),approvedCollection.get(0).getIssueType()));
		lResult.add(lIssueType);
		ReviewResultVb lIssuePortFolioType = new ReviewResultVb(rsb.getString("issuePortfolioType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),pendingCollection.get(0).getIssuePortfolioType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(9),approvedCollection.get(0).getIssuePortfolioType()));
		lResult.add(lIssuePortFolioType);
		ReviewResultVb lQuotedUnquoted = new ReviewResultVb(rsb.getString("quotedUnquoted1"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),pendingCollection.get(0).getQuotedUnquoted()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(10),approvedCollection.get(0).getQuotedUnquoted()));
		lResult.add(lQuotedUnquoted);
		ReviewResultVb lIssueGovtNonGov = new ReviewResultVb(rsb.getString("IssueGovtNongov"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),pendingCollection.get(0).getIssueGovtNongov()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(11),approvedCollection.get(0).getIssueGovtNongov()));
		lResult.add(lIssueGovtNonGov);
		ReviewResultVb lIssueMaketType = new ReviewResultVb(rsb.getString("issueMarketType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),pendingCollection.get(0).getIssueMarketType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(12),approvedCollection.get(0).getIssueMarketType()));
		lResult.add(lIssueMaketType);
		ReviewResultVb lFixedFloatingInd = new ReviewResultVb(rsb.getString("fixedFloatingInd"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),pendingCollection.get(0).getFixedFloatingInd()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(13),approvedCollection.get(0).getFixedFloatingInd()));
		lResult.add(lFixedFloatingInd);
		ReviewResultVb lOptionType = new ReviewResultVb(rsb.getString("optionType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),pendingCollection.get(0).getOptionType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(14),approvedCollection.get(0).getOptionType()));
		lResult.add(lOptionType);
		ReviewResultVb lPutCallInd = new ReviewResultVb(rsb.getString("putCallInd"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),pendingCollection.get(0).getPutCallInd()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(15),approvedCollection.get(0).getPutCallInd()));
		lResult.add(lPutCallInd);
		ReviewResultVb lHedgeTradingInd = new ReviewResultVb(rsb.getString("hedgeTradingIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(16),pendingCollection.get(0).getHedgeTradingInd()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(16),approvedCollection.get(0).getHedgeTradingInd()));
		lResult.add(lHedgeTradingInd);
		ReviewResultVb lPortfolioType = new ReviewResultVb(rsb.getString("portfolioType"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(17),pendingCollection.get(0).getPortfolioType()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(17),approvedCollection.get(0).getPortfolioType()));
		lResult.add(lPortfolioType);
		ReviewResultVb lFinAttribute1 = new ReviewResultVb(rsb.getString("financialAttribute1"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFinancialAttribute1(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFinancialAttribute1());
		lResult.add(lFinAttribute1);
		ReviewResultVb lFinAttribute2 = new ReviewResultVb(rsb.getString("financialAttribute2"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFinancialAttribute2(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFinancialAttribute2());
		lResult.add(lFinAttribute2);
		ReviewResultVb lFinAttribute3 = new ReviewResultVb(rsb.getString("financialAttribute3"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getFinancialAttribute3(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getFinancialAttribute3());
		lResult.add(lFinAttribute3);
		ReviewResultVb lContractAttribute1 = new ReviewResultVb(rsb.getString("contractAttribute1"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(18),pendingCollection.get(0).getContractAttribute1()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(18),approvedCollection.get(0).getContractAttribute1()));
		lResult.add(lContractAttribute1);
		ReviewResultVb lContractAttribute2 = new ReviewResultVb(rsb.getString("contractAttribute2"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(19),pendingCollection.get(0).getContractAttribute2()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(19),approvedCollection.get(0).getContractAttribute2()));
		lResult.add(lContractAttribute2);
		ReviewResultVb lContractAttribute3 = new ReviewResultVb(rsb.getString("contractAttribute3"),(pendingCollection == null || pendingCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(20),pendingCollection.get(0).getContractAttribute3()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getAtDescription((List<AlphaSubTabVb>)collTemp.get(20),approvedCollection.get(0).getContractAttribute3()));
		lResult.add(lContractAttribute3);
		ReviewResultVb lFrlMemoMapStatus = new ReviewResultVb(rsb.getString("frlMemoMapStatus"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),pendingCollection.get(0).getFrlMemoMapStatus()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(0),approvedCollection.get(0).getFrlMemoMapStatus()));
		lResult.add(lFrlMemoMapStatus);
		
		ReviewResultVb lRecordIndicator = new ReviewResultVb(rsb.getString("recordIndicator"),(pendingCollection == null || pendingCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),pendingCollection.get(0).getRecordIndicator()),
				(approvedCollection == null || approvedCollection.isEmpty())?"":getNtDescription((List<NumSubTabVb>) collTemp.get(1),approvedCollection.get(0).getRecordIndicator()));
		lResult.add(lRecordIndicator);
		ReviewResultVb lMaker = new ReviewResultVb(rsb.getString("maker"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getMaker() == 0?"":pendingCollection.get(0).getMakerName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getMaker() == 0?"":approvedCollection.get(0).getMakerName());
		lResult.add(lMaker);
		ReviewResultVb lVerifier = new ReviewResultVb(rsb.getString("verifier"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getVerifier() == 0?"":pendingCollection.get(0).getVerifierName(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getVerifier() == 0?"":approvedCollection.get(0).getVerifierName());
		lResult.add(lVerifier);
		ReviewResultVb lDateLastModified = new ReviewResultVb(rsb.getString("dateLastModified"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateLastModified(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateLastModified());
		lResult.add(lDateLastModified);
		ReviewResultVb lDateCreation = new ReviewResultVb(rsb.getString("dateCreation"),(pendingCollection == null || pendingCollection.isEmpty())?"":pendingCollection.get(0).getDateCreation(),
				(approvedCollection == null || approvedCollection.isEmpty())?"":approvedCollection.get(0).getDateCreation());
		lResult.add(lDateCreation);
		return lResult;
	}
	public FrlMemoMappingsDao getFrlMemoMappingsDao() {
		return frlMemoMappingsDao;
	}
	public void setFrlMemoMappingsDao(FrlMemoMappingsDao frlMemoMappingsDao) {
		this.frlMemoMappingsDao = frlMemoMappingsDao;
	}
	protected void setVerifReqDeleteType(FrlMemoMappingsVb vObject){
		ArrayList<CommonVb> lCommVbList =(ArrayList<CommonVb>) getCommonDao().findVerificationRequiredAndStaticDelete("FRL_MEMO_MAPPINGS");
		vObject.setStaticDelete(lCommVbList.get(0).isStaticDelete());
		vObject.setVerificationRequired(lCommVbList.get(0).isVerificationRequired());
	}
	@Override
	protected void setAtNtValues(FrlMemoMappingsVb vObject){
		vObject.setRecordIndicatorNt(7);
		vObject.setFrlMemoMapStatusNt(1);
		vObject.setBalTypeNt(24);
		vObject.setCbOrgCodeAt(41);
		vObject.setCbEconomicActCodeAt(42);
		vObject.setSourceIdNt(23);
		vObject.setIssueCategoryAt(82);
		vObject.setIssueTypeAt(98);
		vObject.setIssuePortfolioTypeAt(84);
		vObject.setQuotedUnquotedAt(83);
		vObject.setIssueGovtNongovAt(85);
		vObject.setIssueMarketTypeAt(86);
		vObject.setFixedFloatingIndAt(90);
		vObject.setOptionTypeAt(93);
		vObject.setPutCallIndAt(94);
		vObject.setHedgeTradingIndAt(95);
		vObject.setPortfolioTypeAt(96);
		vObject.setContractAttribute1At(31);
		vObject.setContractAttribute2At(32);
		vObject.setContractAttribute3At(33);
		vObject.setCbOrgCode1At(172);
		vObject.setCbOrgCode2At(173);
		vObject.setCbOrgCode3At(174);		
	}
	@Override
	protected AbstractDao<FrlMemoMappingsVb> getScreenDao() {
		return frlMemoMappingsDao;
	}
	@Override
	protected void doFormateData(FrlMemoMappingsVb vObject){
		if(ValidationUtil.isValid(vObject.getSourceBalType()) &&"-1".equalsIgnoreCase(vObject.getSourceBalType())){
			vObject.setSourceBalType("");
		}
		if(ValidationUtil.isValid(vObject.getProductAttributeLevel()) &&"-1".equalsIgnoreCase(vObject.getProductAttributeLevel())){
			vObject.setProductAttributeLevel("");
		}
		if(ValidationUtil.isValid(vObject.getCurrencyOperand()) &&"-1".equalsIgnoreCase(vObject.getCurrencyOperand())){
			vObject.setCurrencyOperand("");
		}
		if(ValidationUtil.isValid(vObject.getDomicileOperand()) &&"-1".equalsIgnoreCase(vObject.getDomicileOperand())){
			vObject.setDomicileOperand("");
		}
		if(ValidationUtil.isValid(vObject.getNationalityOperand()) &&"-1".equalsIgnoreCase(vObject.getNationalityOperand())){
			vObject.setNationalityOperand("");
		}		
		if(ValidationUtil.isValid(vObject.getResidenceOperand()) &&"-1".equalsIgnoreCase(vObject.getResidenceOperand())){
			vObject.setResidenceOperand("");
		}
		if(ValidationUtil.isValid(vObject.getCbOrgCode()) &&"-1".equalsIgnoreCase(vObject.getCbOrgCode())){
			vObject.setCbOrgCode("");
		}
		if(ValidationUtil.isValid(vObject.getCbEconomicActCode()) &&"-1".equalsIgnoreCase(vObject.getCbEconomicActCode())){
			vObject.setCbEconomicActCode("");
		}
		if(ValidationUtil.isValid(vObject.getCbOrgCode1()) &&"-1".equalsIgnoreCase(vObject.getCbOrgCode1())){
			vObject.setCbOrgCode1("");
		}
		if(ValidationUtil.isValid(vObject.getCbOrgCode2()) &&"-1".equalsIgnoreCase(vObject.getCbOrgCode2())){
			vObject.setCbOrgCode2("");
		}
		if(ValidationUtil.isValid(vObject.getCbOrgCode3()) &&"-1".equalsIgnoreCase(vObject.getCbOrgCode3())){
			vObject.setCbOrgCode3("");
		}
		if(ValidationUtil.isValid(vObject.getSourceId()) &&"-1".equalsIgnoreCase(vObject.getSourceId())){
			vObject.setSourceId("");
		}
		if(ValidationUtil.isValid(vObject.getIssueCategory()) &&"-1".equalsIgnoreCase(vObject.getIssueCategory())){
			vObject.setIssueCategory("");
		}
		if(ValidationUtil.isValid(vObject.getIssueType()) &&"-1".equalsIgnoreCase(vObject.getIssueType())){
			vObject.setIssueType("");
		}
		if(ValidationUtil.isValid(vObject.getIssuePortfolioType()) &&"-1".equalsIgnoreCase(vObject.getIssuePortfolioType())){
			vObject.setIssuePortfolioType("");
		}
		if(ValidationUtil.isValid(vObject.getQuotedUnquoted()) &&"-1".equalsIgnoreCase(vObject.getQuotedUnquoted())){
			vObject.setQuotedUnquoted("");
		}		
		if(ValidationUtil.isValid(vObject.getIssueGovtNongov()) &&"-1".equalsIgnoreCase(vObject.getIssueGovtNongov())){
			vObject.setIssueGovtNongov("");
		}		
		if(ValidationUtil.isValid(vObject.getIssueMarketType()) &&"-1".equalsIgnoreCase(vObject.getIssueMarketType())){
			vObject.setIssueMarketType("");
		}		
		if(ValidationUtil.isValid(vObject.getFixedFloatingInd()) &&"-1".equalsIgnoreCase(vObject.getFixedFloatingInd())){
			vObject.setFixedFloatingInd("");
		}
		if(ValidationUtil.isValid(vObject.getOptionType()) &&"-1".equalsIgnoreCase(vObject.getOptionType())){
			vObject.setOptionType("");
		}
		if(ValidationUtil.isValid(vObject.getPutCallInd()) &&"-1".equalsIgnoreCase(vObject.getPutCallInd())){
			vObject.setPutCallInd("");
		}
		if(ValidationUtil.isValid(vObject.getHedgeTradingInd()) &&"-1".equalsIgnoreCase(vObject.getHedgeTradingInd())){
			vObject.setHedgeTradingInd("");
		}
		if(ValidationUtil.isValid(vObject.getHedgeTradingInd()) &&"-1".equalsIgnoreCase(vObject.getHedgeTradingInd())){
			vObject.setHedgeTradingInd("");
		}
		if(ValidationUtil.isValid(vObject.getPortfolioType()) &&"-1".equalsIgnoreCase(vObject.getPortfolioType())){
			vObject.setPortfolioType("");
		}		
		if(ValidationUtil.isValid(vObject.getContractAttribute1()) &&"-1".equalsIgnoreCase(vObject.getContractAttribute1())){
			vObject.setContractAttribute1("");
		}
		if(ValidationUtil.isValid(vObject.getContractAttribute2()) &&"-1".equalsIgnoreCase(vObject.getContractAttribute2())){
			vObject.setContractAttribute2("");
		}
		if(ValidationUtil.isValid(vObject.getContractAttribute3()) &&"-1".equalsIgnoreCase(vObject.getContractAttribute3())){
			vObject.setContractAttribute3("");
		}		
	}	
	public ProductAttributeLevelsDao getProductAttributeLevelsDao() {
		return productAttributeLevelsDao;
	}
	public void setProductAttributeLevelsDao(
			ProductAttributeLevelsDao productAttributeLevelsDao) {
		this.productAttributeLevelsDao = productAttributeLevelsDao;
	}
}
