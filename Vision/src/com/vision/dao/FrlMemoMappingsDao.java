package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;

import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FrlMemoMappingsVb;

public class FrlMemoMappingsDao extends AbstractDao<FrlMemoMappingsVb>{
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlMemoMappingsVb frlMemoMappingsVb = new FrlMemoMappingsVb();
				frlMemoMappingsVb.setFrlLine(rs.getString("FRL_LINE"));
				frlMemoMappingsVb.setFrlLineDesc(rs.getString("FRL_DESCRIPTION"));
				frlMemoMappingsVb.setMappingSequence(rs.getString("MAPPING_SEQUENCE"));
				frlMemoMappingsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				frlMemoMappingsVb.setBalType(rs.getInt("BAL_TYPE"));
				if(rs.getString("FRL_LINE_START") != null){
					frlMemoMappingsVb.setFrlLineStart(rs.getString("FRL_LINE_START"));
					frlMemoMappingsVb.setFrlLineStartDesc(rs.getString("Frl_Start_Description"));
				}else{
					frlMemoMappingsVb.setFrlLineStart("");
					frlMemoMappingsVb.setFrlLineStartDesc("");
				}
				if(rs.getString("FRL_LINE_END") != null){
					frlMemoMappingsVb.setFrlLineEnd(rs.getString("FRL_LINE_END"));
					frlMemoMappingsVb.setFrlLineEndDesc(rs.getString("Frl_End_Description"));
				}else{
					frlMemoMappingsVb.setFrlLineEnd("");
					frlMemoMappingsVb.setFrlLineEndDesc("");
				}
				if(rs.getString("SOURCE_BAL_TYPE") != null){
					frlMemoMappingsVb.setSourceBalType(rs.getString("SOURCE_BAL_TYPE"));
				}else{
					frlMemoMappingsVb.setSourceBalType("");
				}
				if(rs.getString("MRL_LINE") != null){
					frlMemoMappingsVb.setMrlLine(rs.getString("MRL_LINE"));
					frlMemoMappingsVb.setMrlLineDesc(rs.getString("Mrl_Description"));
				}else{
					frlMemoMappingsVb.setMrlLine("");
					frlMemoMappingsVb.setMrlLineDesc("");
				}
				if(rs.getString("PRODUCT_ATTRIBUTE_LEVEL")!=null){
					frlMemoMappingsVb.setProductAttributeLevel(rs.getString("PRODUCT_ATTRIBUTE_LEVEL"));
				}else{
					frlMemoMappingsVb.setProductAttributeLevel("");
				}
				if(rs.getString("PRODUCT_ATTRIBUTE")!=null){
					frlMemoMappingsVb.setProductAttribute(rs.getString("PRODUCT_ATTRIBUTE"));
				}else{
					frlMemoMappingsVb.setProductAttribute("");
				}
				frlMemoMappingsVb.setCountry(rs.getString("COUNTRY"));
				frlMemoMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				if(rs.getString("BS_GL")!=null){
					frlMemoMappingsVb.setBsGl(rs.getString("BS_GL"));
					frlMemoMappingsVb.setBsGlDesc(rs.getString("BS_GL_Desc"));
				}else{
					frlMemoMappingsVb.setBsGl("");
					frlMemoMappingsVb.setBsGlDesc("");
				}
				if(rs.getString("PL_GL")!=null){
					frlMemoMappingsVb.setPlGl(rs.getString("PL_GL"));
					frlMemoMappingsVb.setPlGlDesc(rs.getString("PL_GL_Desc"));
				}else{
					frlMemoMappingsVb.setPlGl("");
					frlMemoMappingsVb.setPlGlDesc("");
				}
				if(rs.getString("GL_ENRICH_ID")!=null){
					frlMemoMappingsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
					frlMemoMappingsVb.setGlEnrichIdDesc(rs.getString("Gl_Enrich_Description"));
				}else{
					frlMemoMappingsVb.setGlEnrichId("");
					frlMemoMappingsVb.setGlEnrichIdDesc("");
				}
				if(rs.getString("OFFICE_ACCOUNT_START")!=null){
					frlMemoMappingsVb.setOfficeAccountStart(rs.getString("OFFICE_ACCOUNT_START"));
					frlMemoMappingsVb.setOfficeAccountStartDesc(rs.getString("Off_Start_Description"));
				}else{
					frlMemoMappingsVb.setOfficeAccountStart("");
					frlMemoMappingsVb.setOfficeAccountStartDesc("");
				}
				if(rs.getString("OFFICE_ACCOUNT_END")!=null){
					frlMemoMappingsVb.setOfficeAccountEnd(rs.getString("OFFICE_ACCOUNT_END"));
					frlMemoMappingsVb.setOfficeAccountEndDesc(rs.getString("Off_End_Description"));
				}else{
					frlMemoMappingsVb.setOfficeAccountEnd("");
					frlMemoMappingsVb.setOfficeAccountEndDesc("");
				}
				if(rs.getString("CURRENCY_OPERAND")!=null){
					frlMemoMappingsVb.setCurrencyOperand(rs.getString("CURRENCY_OPERAND"));
				}else{
					frlMemoMappingsVb.setCurrencyOperand("");
				}
				if(rs.getString("CURRENCY")!=null){
					frlMemoMappingsVb.setCurrency(rs.getString("CURRENCY"));
				}else{
					frlMemoMappingsVb.setCurrency("");
				}
				frlMemoMappingsVb.setCbOrgCodeAt(rs.getInt("CB_ORG_CODE_AT"));
				if(rs.getString("CB_ORG_CODE") != null){
					frlMemoMappingsVb.setCbOrgCode(rs.getString("CB_ORG_CODE"));
				}else{
					frlMemoMappingsVb.setCbOrgCode("");
				}
				frlMemoMappingsVb.setCbEconomicActCodeAt(rs.getInt("CB_ECONOMIC_ACT_CODE_AT"));
				if(rs.getString("CB_ECONOMIC_ACT_CODE") != null){
					frlMemoMappingsVb.setCbEconomicActCode(rs.getString("CB_ECONOMIC_ACT_CODE"));
				}else{
					frlMemoMappingsVb.setCbEconomicActCode("");
				}				
				if(rs.getString("DOMICILE_OPERAND") != null){
					frlMemoMappingsVb.setDomicileOperand(rs.getString("DOMICILE_OPERAND"));
				}else{
					frlMemoMappingsVb.setDomicileOperand("");
				}
				if(rs.getString("CB_DOMICILE") != null){
					frlMemoMappingsVb.setCbDomicile(rs.getString("CB_DOMICILE"));
				}else{
					frlMemoMappingsVb.setCbDomicile("");
				}
				if(rs.getString("NATIONALITY_OPERAND") != null){
					frlMemoMappingsVb.setNationalityOperand(rs.getString("NATIONALITY_OPERAND"));
				}else{
					frlMemoMappingsVb.setNationalityOperand("");
				}
				if(rs.getString("CB_NATIONALITY") != null){
					frlMemoMappingsVb.setCbNationality(rs.getString("CB_NATIONALITY"));
				}else{
					frlMemoMappingsVb.setCbNationality("");
				}
				if(rs.getString("RESIDENCE_OPERAND") != null){
					frlMemoMappingsVb.setResidenceOperand(rs.getString("RESIDENCE_OPERAND"));
				}else{
					frlMemoMappingsVb.setResidenceOperand("");
				}
				if(rs.getString("CB_RESIDENCE") != null){
					frlMemoMappingsVb.setCbResidence(rs.getString("CB_RESIDENCE"));
				}else{
					frlMemoMappingsVb.setCbResidence("");
				}
				if(rs.getString("NAICS_CODE") != null){
					frlMemoMappingsVb.setNaicsCode(rs.getString("NAICS_CODE"));
				}else{
					frlMemoMappingsVb.setNaicsCode("");
				}
				if(rs.getString("DAYS_REMAINING_MAT_START") != null){
					frlMemoMappingsVb.setDaysRemainingMatStart(rs.getString("DAYS_REMAINING_MAT_START"));
				}else{
					frlMemoMappingsVb.setDaysRemainingMatStart("");
				}
				if(rs.getString("DAYS_REMAINING_MAT_END") != null){
					frlMemoMappingsVb.setDaysRemainingMatEnd(rs.getString("DAYS_REMAINING_MAT_END"));
				}else{
					frlMemoMappingsVb.setDaysRemainingMatEnd("");
				}
				if(rs.getString("DAYS_START_MAT_START") != null){
					frlMemoMappingsVb.setDaysStartMatStart(rs.getString("DAYS_START_MAT_START"));
				}else{
					frlMemoMappingsVb.setDaysStartMatStart("");
				}
				if(rs.getString("DAYS_START_MAT_END") != null){
					frlMemoMappingsVb.setDaysStartMatEnd(rs.getString("DAYS_START_MAT_END"));
				}else{
					frlMemoMappingsVb.setDaysStartMatEnd("");
				}
				frlMemoMappingsVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				if(rs.getString("SOURCE_ID") != null){
					frlMemoMappingsVb.setSourceId(rs.getString("SOURCE_ID"));
				}else{
					frlMemoMappingsVb.setSourceId("");
				}
				if(rs.getString("DEAL_TYPE") != null){
					frlMemoMappingsVb.setDealType(rs.getString("DEAL_TYPE"));
				}else{
					frlMemoMappingsVb.setDealType("");
				}
				if(rs.getString("DEAL_SUB_TYPE") != null){
					frlMemoMappingsVb.setDealSubType(rs.getString("DEAL_SUB_TYPE"));
				}else{
					frlMemoMappingsVb.setDealSubType("");
				}
				frlMemoMappingsVb.setIssueCategoryAt(rs.getInt("ISSUE_CATEGORY_AT"));
				if(rs.getString("ISSUE_CATEGORY") != null){
					frlMemoMappingsVb.setIssueCategory(rs.getString("ISSUE_CATEGORY"));
				}else{
					frlMemoMappingsVb.setIssueCategory("");
				}				
				frlMemoMappingsVb.setIssueTypeAt(rs.getInt("ISSUE_TYPE_AT"));
				if(rs.getString("ISSUE_TYPE") != null){
					frlMemoMappingsVb.setIssueType(rs.getString("ISSUE_TYPE"));
				}else{
					frlMemoMappingsVb.setIssueType("");
				}				
				frlMemoMappingsVb.setIssuePortfolioTypeAt(rs.getInt("ISSUE_PORTFOLIO_TYPE_AT"));
				if(rs.getString("ISSUE_PORTFOLIO_TYPE") != null){
					frlMemoMappingsVb.setIssuePortfolioType(rs.getString("ISSUE_PORTFOLIO_TYPE"));
				}else{
					frlMemoMappingsVb.setIssuePortfolioType("");
				}
				frlMemoMappingsVb.setQuotedUnquotedAt(rs.getInt("QUOTED_UNQUOTED_AT"));
				if(rs.getString("QUOTED_UNQUOTED") != null){
					frlMemoMappingsVb.setQuotedUnquoted(rs.getString("QUOTED_UNQUOTED"));
				}else{
					frlMemoMappingsVb.setQuotedUnquoted("");
				}
				frlMemoMappingsVb.setIssueGovtNongovAt(rs.getInt("ISSUE_GOVT_NONGOV_AT"));
				if(rs.getString("ISSUE_GOVT_NONGOV") != null){
					frlMemoMappingsVb.setIssueGovtNongov(rs.getString("ISSUE_GOVT_NONGOV"));
				}else{
					frlMemoMappingsVb.setIssueGovtNongov("");
				}				
				frlMemoMappingsVb.setIssueMarketTypeAt(rs.getInt("ISSUE_MARKET_TYPE_AT"));
				if(rs.getString("ISSUE_MARKET_TYPE") != null){
					frlMemoMappingsVb.setIssueMarketType(rs.getString("ISSUE_MARKET_TYPE"));
				}else{
					frlMemoMappingsVb.setIssueMarketType("");
				}				
				frlMemoMappingsVb.setFixedFloatingIndAt(rs.getInt("FIXED_FLOATING_IND_AT"));
				if(rs.getString("FIXED_FLOATING_IND") != null){
					frlMemoMappingsVb.setFixedFloatingInd(rs.getString("FIXED_FLOATING_IND"));
				}else{
					frlMemoMappingsVb.setFixedFloatingInd("");
				}				
				frlMemoMappingsVb.setOptionTypeAt(rs.getInt("OPTION_TYPE_AT"));
				if(rs.getString("OPTION_TYPE") != null){
					frlMemoMappingsVb.setOptionType(rs.getString("OPTION_TYPE"));
				}else{
					frlMemoMappingsVb.setOptionType("");
				}
				frlMemoMappingsVb.setPutCallIndAt(rs.getInt("PUT_CALL_IND_AT"));
				if(rs.getString("PUT_CALL_IND") != null){
					frlMemoMappingsVb.setPutCallInd(rs.getString("PUT_CALL_IND"));
				}else{
					frlMemoMappingsVb.setPutCallInd("");
				}
				frlMemoMappingsVb.setHedgeTradingIndAt(rs.getInt("HEDGE_TRADING_IND_AT"));
				if(rs.getString("HEDGE_TRADING_IND") != null){
					frlMemoMappingsVb.setHedgeTradingInd(rs.getString("HEDGE_TRADING_IND"));
				}else{
					frlMemoMappingsVb.setHedgeTradingInd("");
				}
				frlMemoMappingsVb.setPortfolioTypeAt(rs.getInt("PORTFOLIO_TYPE_AT"));
				if(rs.getString("PORTFOLIO_TYPE") != null){
					frlMemoMappingsVb.setPortfolioType(rs.getString("PORTFOLIO_TYPE"));
				}else{
					frlMemoMappingsVb.setPortfolioType("");
				}				
				if(rs.getString("FINANCIAL_ATTRIBUTE_1") != null){
					frlMemoMappingsVb.setFinancialAttribute1(rs.getString("FINANCIAL_ATTRIBUTE_1"));
				}else{
					frlMemoMappingsVb.setFinancialAttribute1("");
				}
				if(rs.getString("FINANCIAL_ATTRIBUTE_2") != null){
					frlMemoMappingsVb.setFinancialAttribute2(rs.getString("FINANCIAL_ATTRIBUTE_2"));
				}else{
					frlMemoMappingsVb.setFinancialAttribute2("");
				}
				if(rs.getString("FINANCIAL_ATTRIBUTE_3") != null){
					frlMemoMappingsVb.setFinancialAttribute3(rs.getString("FINANCIAL_ATTRIBUTE_3"));
				}else{
					frlMemoMappingsVb.setFinancialAttribute3("");
				}				
				frlMemoMappingsVb.setContractAttribute1At(rs.getInt("CONTRACT_ATTRIBUTE_1_AT"));
				if(rs.getString("CONTRACT_ATTRIBUTE_1") != null){
					frlMemoMappingsVb.setContractAttribute1(rs.getString("CONTRACT_ATTRIBUTE_1"));
				}else{
					frlMemoMappingsVb.setContractAttribute1("");
				}				
				frlMemoMappingsVb.setContractAttribute2At(rs.getInt("CONTRACT_ATTRIBUTE_2_AT"));
				if(rs.getString("CONTRACT_ATTRIBUTE_2") != null){
					frlMemoMappingsVb.setContractAttribute2(rs.getString("CONTRACT_ATTRIBUTE_2"));
				}else{
					frlMemoMappingsVb.setContractAttribute2("");
				}
				frlMemoMappingsVb.setContractAttribute3At(rs.getInt("CONTRACT_ATTRIBUTE_3_AT"));
				if(rs.getString("CONTRACT_ATTRIBUTE_3") != null){
					frlMemoMappingsVb.setContractAttribute3(rs.getString("CONTRACT_ATTRIBUTE_3"));
				}else{
					frlMemoMappingsVb.setContractAttribute3("");
				}
				frlMemoMappingsVb.setCbOrgCode1At(rs.getInt("CB_ORG_CODE_1_AT"));
				if(rs.getString("CB_ORG_CODE_1") != null){
					frlMemoMappingsVb.setCbOrgCode1(rs.getString("CB_ORG_CODE_1"));
				}else{
					frlMemoMappingsVb.setCbOrgCode1("");
				}
				frlMemoMappingsVb.setCbOrgCode2At(rs.getInt("CB_ORG_CODE_2_AT"));
				if(rs.getString("CB_ORG_CODE_2") != null){
					frlMemoMappingsVb.setCbOrgCode2(rs.getString("CB_ORG_CODE_2"));
				}else{
					frlMemoMappingsVb.setCbOrgCode2("");
				}
				frlMemoMappingsVb.setCbOrgCode3At(rs.getInt("CB_ORG_CODE_3_AT"));
				if(rs.getString("CB_ORG_CODE_3") != null){
					frlMemoMappingsVb.setCbOrgCode3(rs.getString("CB_ORG_CODE_3"));
				}else{
					frlMemoMappingsVb.setCbOrgCode3("");
				}
				frlMemoMappingsVb.setFrlMemoMapStatusNt(rs.getInt("FRL_MEMO_MAP_STATUS_NT"));
				frlMemoMappingsVb.setFrlMemoMapStatus(rs.getInt("FRL_MEMO_MAP_STATUS"));
				frlMemoMappingsVb.setDbStatus(rs.getInt("FRL_MEMO_MAP_STATUS"));
				frlMemoMappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlMemoMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlMemoMappingsVb.setMaker(rs.getLong("MAKER"));
				frlMemoMappingsVb.setVerifier(rs.getLong("VERIFIER"));
				frlMemoMappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlMemoMappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlMemoMappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlMemoMappingsVb;
			}
		};
		return mapper;
	}
	public List<FrlMemoMappingsVb> getQueryPopupResults(FrlMemoMappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
				"TAppr.MAPPING_SEQUENCE, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE," +
				"TAppr.FRL_LINE_START,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE_START) AS Frl_Start_Description, " +
				"TAppr.FRL_LINE_END,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE_END) AS Frl_End_Description, TAppr.SOURCE_BAL_TYPE," +
				"TAppr.MRL_LINE,(select Mrl_Description from MRL_LINES where MRL_LINE= TAppr.MRL_LINE) AS Mrl_Description,  " +
				"TAppr.PRODUCT_ATTRIBUTE_LEVEL," +
				"TAppr.PRODUCT_ATTRIBUTE, TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.BS_GL,(select Gl_Description from GL_CODES where VISION_GL= TAppr.BS_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK) AS BS_GL_Desc, " +
				"TAppr.PL_GL, (select Gl_Description from GL_CODES where VISION_GL= TAppr.PL_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK) AS PL_GL_Desc, " +
				"TAppr.GL_ENRICH_ID, (select Gl_Enrich_Description from GL_ENRICH_IDS where GL_ENRICH_ID= TAppr.GL_ENRICH_ID) AS Gl_Enrich_Description, " +
				"TAppr.OFFICE_ACCOUNT_START, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TAppr.OFFICE_ACCOUNT_START AND COUNTRY= TAppr.COUNTRY AND LE_BOOK= TAppr.LE_BOOK) AS Off_Start_Description, " +
				"TAppr.OFFICE_ACCOUNT_END, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TAppr.OFFICE_ACCOUNT_END AND COUNTRY= TAppr.COUNTRY AND LE_BOOK= TAppr.LE_BOOK) AS Off_End_Description, " +
				"TAppr.CURRENCY_OPERAND, TAppr.CURRENCY, TAppr.CB_ORG_CODE_AT," +
				"TAppr.CB_ORG_CODE, TAppr.CB_ECONOMIC_ACT_CODE_AT," +
				"TAppr.CB_ECONOMIC_ACT_CODE, TAppr.DOMICILE_OPERAND," +
				"TAppr.CB_DOMICILE, TAppr.NATIONALITY_OPERAND," +
				"TAppr.CB_NATIONALITY, TAppr.RESIDENCE_OPERAND," +
				"TAppr.CB_RESIDENCE, TAppr.NAICS_CODE,TAppr.CB_ORG_CODE_1_AT,"+
				"TAppr.CB_ORG_CODE_1,TAppr.CB_ORG_CODE_2_AT,"+
				"TAppr.CB_ORG_CODE_2,TAppr.CB_ORG_CODE_3_AT,"+
				"TAppr.CB_ORG_CODE_3," +
				" TAppr.DAYS_REMAINING_MAT_START," +
				"TAppr.DAYS_REMAINING_MAT_END, TAppr.DAYS_START_MAT_START," +
				"TAppr.DAYS_START_MAT_END, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.DEAL_TYPE, TAppr.DEAL_SUB_TYPE," +
				"TAppr.ISSUE_CATEGORY_AT, TAppr.ISSUE_CATEGORY," +
				"TAppr.ISSUE_TYPE_AT, TAppr.ISSUE_TYPE, TAppr.ISSUE_PORTFOLIO_TYPE_AT," +
				"TAppr.ISSUE_PORTFOLIO_TYPE, TAppr.QUOTED_UNQUOTED_AT," +
				"TAppr.QUOTED_UNQUOTED, TAppr.ISSUE_GOVT_NONGOV_AT," +
				"TAppr.ISSUE_GOVT_NONGOV, TAppr.ISSUE_MARKET_TYPE_AT," +
				"TAppr.ISSUE_MARKET_TYPE, TAppr.FIXED_FLOATING_IND_AT," +
				"TAppr.FIXED_FLOATING_IND, TAppr.OPTION_TYPE_AT," +
				"TAppr.OPTION_TYPE, TAppr.PUT_CALL_IND_AT, TAppr.PUT_CALL_IND," +
				"TAppr.HEDGE_TRADING_IND_AT, TAppr.HEDGE_TRADING_IND," +
				"TAppr.PORTFOLIO_TYPE_AT, TAppr.PORTFOLIO_TYPE," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
				"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.CONTRACT_ATTRIBUTE_1_AT," +
				"TAppr.CONTRACT_ATTRIBUTE_1, TAppr.CONTRACT_ATTRIBUTE_2_AT," +
				"TAppr.CONTRACT_ATTRIBUTE_2, TAppr.CONTRACT_ATTRIBUTE_3_AT," +
				"TAppr.CONTRACT_ATTRIBUTE_3, TAppr.FRL_MEMO_MAP_STATUS_NT," +
				"TAppr.FRL_MEMO_MAP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_MEMO_MAPPINGS TAppr ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From FRL_MEMO_MAPPINGS_PEND TPend" +
			" Where TPend.FRL_LINE = TAppr.FRL_LINE" +
			" And TPend.MAPPING_SEQUENCE = TAppr.MAPPING_SEQUENCE" +
			" And TPend.BAL_TYPE = TAppr.BAL_TYPE)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE) AS FRL_DESCRIPTION," +
				"TPend.MAPPING_SEQUENCE, TPend.BAL_TYPE_NT, TPend.BAL_TYPE," +
				"TPend.FRL_LINE_START,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE_START) AS Frl_Start_Description, " +
				"TPend.FRL_LINE_END,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE_END) AS Frl_End_Description, TPend.SOURCE_BAL_TYPE," +
				"TPend.MRL_LINE,(select Mrl_Description from MRL_LINES where MRL_LINE= TPend.MRL_LINE) AS Mrl_Description,  " +
				"TPend.PRODUCT_ATTRIBUTE_LEVEL," +
				"TPend.PRODUCT_ATTRIBUTE, TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.BS_GL,(select Gl_Description from GL_CODES where VISION_GL= TPend.BS_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK=TPend.LE_BOOK) AS BS_GL_Desc, " +
				"TPend.PL_GL, (select Gl_Description from GL_CODES where VISION_GL= TPend.PL_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK=TPend.LE_BOOK) AS PL_GL_Desc, " +
				"TPend.GL_ENRICH_ID, (select Gl_Enrich_Description from GL_ENRICH_IDS where GL_ENRICH_ID= TPend.GL_ENRICH_ID) AS Gl_Enrich_Description, " +
				"TPend.OFFICE_ACCOUNT_START, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TPend.OFFICE_ACCOUNT_START AND COUNTRY= TPend.COUNTRY AND LE_BOOK= TPend.LE_BOOK) AS Off_Start_Description, " +
				"TPend.OFFICE_ACCOUNT_END, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TPend.OFFICE_ACCOUNT_END AND COUNTRY= TPend.COUNTRY AND LE_BOOK= TPend.LE_BOOK) AS Off_End_Description, " +
				"TPend.CURRENCY_OPERAND, TPend.CURRENCY, TPend.CB_ORG_CODE_AT," +
				"TPend.CB_ORG_CODE, TPend.CB_ECONOMIC_ACT_CODE_AT," +
				"TPend.CB_ECONOMIC_ACT_CODE, TPend.DOMICILE_OPERAND," +
				"TPend.CB_DOMICILE, TPend.NATIONALITY_OPERAND," +
				"TPend.CB_NATIONALITY, TPend.RESIDENCE_OPERAND," +
				"TPend.CB_RESIDENCE, TPend.NAICS_CODE,TPend.CB_ORG_CODE_1_AT,"+
				"TPend.CB_ORG_CODE_1,TPend.CB_ORG_CODE_2_AT,"+
				"TPend.CB_ORG_CODE_2,TPend.CB_ORG_CODE_3_AT,"+
				"TPend.CB_ORG_CODE_3," +
				" TPend.DAYS_REMAINING_MAT_START," +
				"TPend.DAYS_REMAINING_MAT_END, TPend.DAYS_START_MAT_START," +
				"TPend.DAYS_START_MAT_END, TPend.SOURCE_ID_NT," +
				"TPend.SOURCE_ID, TPend.DEAL_TYPE, TPend.DEAL_SUB_TYPE," +
				"TPend.ISSUE_CATEGORY_AT, TPend.ISSUE_CATEGORY," +
				"TPend.ISSUE_TYPE_AT, TPend.ISSUE_TYPE, TPend.ISSUE_PORTFOLIO_TYPE_AT," +
				"TPend.ISSUE_PORTFOLIO_TYPE, TPend.QUOTED_UNQUOTED_AT," +
				"TPend.QUOTED_UNQUOTED, TPend.ISSUE_GOVT_NONGOV_AT," +
				"TPend.ISSUE_GOVT_NONGOV, TPend.ISSUE_MARKET_TYPE_AT," +
				"TPend.ISSUE_MARKET_TYPE, TPend.FIXED_FLOATING_IND_AT," +
				"TPend.FIXED_FLOATING_IND, TPend.OPTION_TYPE_AT," +
				"TPend.OPTION_TYPE, TPend.PUT_CALL_IND_AT, TPend.PUT_CALL_IND," +
				"TPend.HEDGE_TRADING_IND_AT, TPend.HEDGE_TRADING_IND," +
				"TPend.PORTFOLIO_TYPE_AT, TPend.PORTFOLIO_TYPE," +
				"TPend.FINANCIAL_ATTRIBUTE_1, TPend.FINANCIAL_ATTRIBUTE_2," +
				"TPend.FINANCIAL_ATTRIBUTE_3, TPend.CONTRACT_ATTRIBUTE_1_AT," +
				"TPend.CONTRACT_ATTRIBUTE_1, TPend.CONTRACT_ATTRIBUTE_2_AT," +
				"TPend.CONTRACT_ATTRIBUTE_2, TPend.CONTRACT_ATTRIBUTE_3_AT," +
				"TPend.CONTRACT_ATTRIBUTE_3," +
				" TPend.FRL_MEMO_MAP_STATUS_NT," +
				"TPend.FRL_MEMO_MAP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_MEMO_MAPPINGS_PEND TPend ");
		try
		{
			//check if the column [FRL_MEMO_MAP_STATUS] should be included in the query
			if (dObj.getFrlMemoMapStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFrlMemoMapStatus()));
				CommonUtils.addToQuery("TAppr.FRL_MEMO_MAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_MEMO_MAP_STATUS = ?", strBufPending);
			}

			//check if the column [FRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement("%" + dObj.getFrlLine() + "%");
				CommonUtils.addToQuery("TAppr.FRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [MAPPING_SEQUENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingSequence()))
			{
				params.addElement(new Integer(dObj.getMappingSequence()));
				CommonUtils.addToQuery("TAppr.MAPPING_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAPPING_SEQUENCE = ?", strBufPending);
			}

			//check if the column [BAL_TYPE] should be included in the query
			if (dObj.getBalType() != -1)
			{
				params.addElement(new Integer(dObj.getBalType()));
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}

			//check if the column [FRL_LINE_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLineStart()))
			{
				params.addElement("%" + dObj.getFrlLineStart() + "%");
				CommonUtils.addToQuery("TAppr.FRL_LINE_START LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE_START LIKE ?", strBufPending);
			}

			//check if the column [FRL_LINE_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLineEnd()))
			{
				params.addElement("%" + dObj.getFrlLineEnd() + "%");
				CommonUtils.addToQuery("TAppr.FRL_LINE_END LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE_END LIKE ?", strBufPending);
			}

			//check if the column [SOURCE_BAL_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceBalType()) && !"-1".equalsIgnoreCase(dObj.getSourceBalType()))
			{
				params.addElement(new Integer(dObj.getSourceBalType()));
				CommonUtils.addToQuery("TAppr.SOURCE_BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_BAL_TYPE = ?", strBufPending);
			}

			//check if the column [MRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement("%" + dObj.getMrlLine() + "%");
				CommonUtils.addToQuery("TAppr.MRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [PRODUCT_ATTRIBUTE_LEVEL] should be included in the query
			if (ValidationUtil.isValid(dObj.getProductAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getProductAttributeLevel()))
			{
				params.addElement("%" + dObj.getProductAttributeLevel() + "%");
				CommonUtils.addToQuery("TAppr.PRODUCT_ATTRIBUTE_LEVEL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_ATTRIBUTE_LEVEL LIKE ?", strBufPending);
			}

			//check if the column [PRODUCT_ATTRIBUTE] should be included in the query
			if (ValidationUtil.isValid(dObj.getProductAttribute()))
			{
				params.addElement("%" + dObj.getProductAttribute() + "%");
				CommonUtils.addToQuery("TAppr.PRODUCT_ATTRIBUTE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_ATTRIBUTE LIKE ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY LIKE ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement("%" + dObj.getBsGl() + "%");
				CommonUtils.addToQuery("TAppr.BS_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BS_GL LIKE ?", strBufPending);
			}

			//check if the column [PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGl()))
			{
				params.addElement("%" + dObj.getPlGl() + "%");
				CommonUtils.addToQuery("TAppr.PL_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PL_GL LIKE ?", strBufPending);
			}

			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId() + "%");
				CommonUtils.addToQuery("TAppr.GL_ENRICH_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ENRICH_ID LIKE ?", strBufPending);
			}
			
			
			//check if the column [OFFICE_ACCOUNT_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getOfficeAccountStart()))
			{
				params.addElement("%" + dObj.getOfficeAccountStart() + "%");
				CommonUtils.addToQuery("TAppr.OFFICE_ACCOUNT_START LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OFFICE_ACCOUNT_START LIKE ?", strBufPending);
			}
			
			//check if the column [OFFICE_ACCOUNT_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getOfficeAccountEnd()))
			{
				params.addElement("%" + dObj.getOfficeAccountEnd() + "%");
				CommonUtils.addToQuery("TAppr.OFFICE_ACCOUNT_END LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OFFICE_ACCOUNT_END LIKE ?", strBufPending);
			}

			//check if the column [CURRENCY_OPERAND] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrencyOperand()) && !"-1".equalsIgnoreCase(dObj.getCurrencyOperand()))
			{
				params.addElement("%" + dObj.getCurrencyOperand() + "%");
				CommonUtils.addToQuery("TAppr.CURRENCY_OPERAND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY_OPERAND LIKE ?", strBufPending);
			}

			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency() + "%");
				CommonUtils.addToQuery("TAppr.CURRENCY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY LIKE ?", strBufPending);
			}

			//check if the column [CB_ORG_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbOrgCode()) && !"-1".equalsIgnoreCase(dObj.getCbOrgCode()))
			{
				params.addElement("%" + dObj.getCbOrgCode() + "%");
				CommonUtils.addToQuery("TAppr.CB_ORG_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ORG_CODE LIKE ?", strBufPending);
			}

			//check if the column [CB_ECONOMIC_ACT_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbEconomicActCode()) && !"-1".equalsIgnoreCase(dObj.getCbEconomicActCode()))
			{
				params.addElement("%" + dObj.getCbEconomicActCode() + "%");
				CommonUtils.addToQuery("TAppr.CB_ECONOMIC_ACT_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ECONOMIC_ACT_CODE LIKE ?", strBufPending);
			}

			//check if the column [DOMICILE_OPERAND] should be included in the query
			if (ValidationUtil.isValid(dObj.getDomicileOperand()) && !"-1".equalsIgnoreCase(dObj.getDomicileOperand()))
			{
				params.addElement("%" + dObj.getDomicileOperand() + "%");
				CommonUtils.addToQuery("TAppr.DOMICILE_OPERAND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DOMICILE_OPERAND LIKE ?", strBufPending);
			}

			//check if the column [CB_DOMICILE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbDomicile()))
			{
				params.addElement("%" + dObj.getCbDomicile() + "%");
				CommonUtils.addToQuery("TAppr.CB_DOMICILE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_DOMICILE LIKE ?", strBufPending);
			}

			//check if the column [NATIONALITY_OPERAND] should be included in the query
			if (ValidationUtil.isValid(dObj.getNationalityOperand()) && !"-1".equalsIgnoreCase(dObj.getNationalityOperand()))
			{
				params.addElement("%" + dObj.getNationalityOperand() + "%");
				CommonUtils.addToQuery("TAppr.NATIONALITY_OPERAND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NATIONALITY_OPERAND LIKE ?", strBufPending);
			}

			//check if the column [CB_NATIONALITY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbNationality()))
			{
				params.addElement("%" + dObj.getCbNationality() + "%");
				CommonUtils.addToQuery("TAppr.CB_NATIONALITY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_NATIONALITY LIKE ?", strBufPending);
			}

			//check if the column [RESIDENCE_OPERAND] should be included in the query
			if (ValidationUtil.isValid(dObj.getResidenceOperand()) && !"-1".equalsIgnoreCase(dObj.getResidenceOperand()))
			{
				params.addElement("%" + dObj.getResidenceOperand() + "%");
				CommonUtils.addToQuery("TAppr.RESIDENCE_OPERAND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RESIDENCE_OPERAND LIKE ?", strBufPending);
			}

			//check if the column [CB_RESIDENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCbResidence()))
			{
				params.addElement("%" + dObj.getCbResidence() + "%");
				CommonUtils.addToQuery("TAppr.CB_RESIDENCE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_RESIDENCE LIKE ?", strBufPending);
			}

			//check if the column [NAICS_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getNaicsCode()))
			{
				params.addElement(new Integer(dObj.getNaicsCode()));
				CommonUtils.addToQuery("TAppr.NAICS_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NAICS_CODE = ?", strBufPending);
			}

			//check if the column [DAYS_REMAINING_MAT_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getDaysRemainingMatStart()))
			{
				params.addElement(new Integer(dObj.getDaysRemainingMatStart()));
				CommonUtils.addToQuery("TAppr.DAYS_REMAINING_MAT_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DAYS_REMAINING_MAT_START = ?", strBufPending);
			}

			//check if the column [DAYS_REMAINING_MAT_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getDaysRemainingMatEnd()))
			{
				params.addElement(new Integer(dObj.getDaysRemainingMatEnd()));
				CommonUtils.addToQuery("TAppr.DAYS_REMAINING_MAT_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DAYS_REMAINING_MAT_END = ?", strBufPending);
			}

			//check if the column [DAYS_START_MAT_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getDaysStartMatStart()))
			{
				params.addElement(new Integer(dObj.getDaysStartMatStart()));
				CommonUtils.addToQuery("TAppr.DAYS_START_MAT_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DAYS_START_MAT_START = ?", strBufPending);
			}

			//check if the column [DAYS_START_MAT_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getDaysStartMatEnd()))
			{
				params.addElement(new Integer(dObj.getDaysStartMatEnd()));
				CommonUtils.addToQuery("TAppr.DAYS_START_MAT_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DAYS_START_MAT_END = ?", strBufPending);
			}

			//check if the column [SOURCE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(new Integer(dObj.getSourceId()));
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
			}

			//check if the column [DEAL_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDealType()))
			{
				params.addElement("%" + dObj.getDealType() + "%");
				CommonUtils.addToQuery("TAppr.DEAL_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEAL_TYPE LIKE ?", strBufPending);
			}

			//check if the column [DEAL_SUB_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDealSubType()))
			{
				params.addElement("%" + dObj.getDealSubType() + "%");
				CommonUtils.addToQuery("TAppr.DEAL_SUB_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEAL_SUB_TYPE LIKE ?", strBufPending);
			}

			//check if the column [ISSUE_CATEGORY] should be included in the query
			if (ValidationUtil.isValid(dObj.getIssueCategory()) && !"-1".equalsIgnoreCase(dObj.getIssueCategory()))
			{
				params.addElement("%" + dObj.getIssueCategory() + "%");
				CommonUtils.addToQuery("TAppr.ISSUE_CATEGORY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ISSUE_CATEGORY LIKE ?", strBufPending);
			}

			//check if the column [ISSUE_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getIssueType()) && !"-1".equalsIgnoreCase(dObj.getIssueType()))
			{
				params.addElement("%" + dObj.getIssueType() + "%");
				CommonUtils.addToQuery("TAppr.ISSUE_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ISSUE_TYPE LIKE ?", strBufPending);
			}

			//check if the column [ISSUE_PORTFOLIO_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getIssuePortfolioType()) && !"-1".equalsIgnoreCase(dObj.getIssuePortfolioType()))
			{
				params.addElement("%" + dObj.getIssuePortfolioType() + "%");
				CommonUtils.addToQuery("TAppr.ISSUE_PORTFOLIO_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ISSUE_PORTFOLIO_TYPE LIKE ?", strBufPending);
			}

			//check if the column [QUOTED_UNQUOTED] should be included in the query
			if (ValidationUtil.isValid(dObj.getQuotedUnquoted()) && !"-1".equalsIgnoreCase(dObj.getQuotedUnquoted()))
			{
				params.addElement("%" + dObj.getQuotedUnquoted() + "%");
				CommonUtils.addToQuery("TAppr.QUOTED_UNQUOTED LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.QUOTED_UNQUOTED LIKE ?", strBufPending);
			}

			//check if the column [ISSUE_GOVT_NONGOV] should be included in the query
			if (ValidationUtil.isValid(dObj.getIssueGovtNongov()) && !"-1".equalsIgnoreCase(dObj.getIssueGovtNongov()))
			{
				params.addElement("%" + dObj.getIssueGovtNongov() + "%");
				CommonUtils.addToQuery("TAppr.ISSUE_GOVT_NONGOV LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ISSUE_GOVT_NONGOV LIKE ?", strBufPending);
			}

			//check if the column [ISSUE_MARKET_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getIssueMarketType()) && !"-1".equalsIgnoreCase(dObj.getIssueMarketType()))
			{
				params.addElement("%" + dObj.getIssueMarketType() + "%");
				CommonUtils.addToQuery("TAppr.ISSUE_MARKET_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ISSUE_MARKET_TYPE LIKE ?", strBufPending);
			}

			//check if the column [FIXED_FLOATING_IND] should be included in the query
			if (ValidationUtil.isValid(dObj.getFixedFloatingInd()) && !"-1".equalsIgnoreCase(dObj.getFixedFloatingInd()))
			{
				params.addElement("%" + dObj.getFixedFloatingInd() + "%");
				CommonUtils.addToQuery("TAppr.FIXED_FLOATING_IND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_FLOATING_IND LIKE ?", strBufPending);
			}

			//check if the column [OPTION_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getOptionType()) && !"-1".equalsIgnoreCase(dObj.getOptionType()))
			{
				params.addElement("%" + dObj.getOptionType() + "%");
				CommonUtils.addToQuery("TAppr.OPTION_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OPTION_TYPE LIKE ?", strBufPending);
			}

			//check if the column [PUT_CALL_IND] should be included in the query
			if (ValidationUtil.isValid(dObj.getPutCallInd()) && !"-1".equalsIgnoreCase(dObj.getPutCallInd()))
			{
				params.addElement("%" + dObj.getPutCallInd() + "%");
				CommonUtils.addToQuery("TAppr.PUT_CALL_IND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PUT_CALL_IND LIKE ?", strBufPending);
			}

			//check if the column [HEDGE_TRADING_IND] should be included in the query
			if (ValidationUtil.isValid(dObj.getHedgeTradingInd()) && !"-1".equalsIgnoreCase(dObj.getHedgeTradingInd()))
			{
				params.addElement("%" + dObj.getHedgeTradingInd() + "%");
				CommonUtils.addToQuery("TAppr.HEDGE_TRADING_IND LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.HEDGE_TRADING_IND LIKE ?", strBufPending);
			}

			//check if the column [PORTFOLIO_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPortfolioType()) && !"-1".equalsIgnoreCase(dObj.getPortfolioType()))
			{
				params.addElement("%" + dObj.getPortfolioType() + "%");
				CommonUtils.addToQuery("TAppr.PORTFOLIO_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PORTFOLIO_TYPE LIKE ?", strBufPending);
			}

			//check if the column [FINANCIAL_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getFinancialAttribute1()))
			{
				params.addElement("%" + dObj.getFinancialAttribute1() + "%");
				CommonUtils.addToQuery("TAppr.FINANCIAL_ATTRIBUTE_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FINANCIAL_ATTRIBUTE_1 LIKE ?", strBufPending);
			}

			//check if the column [FINANCIAL_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getFinancialAttribute2()))
			{
				params.addElement("%" + dObj.getFinancialAttribute2() + "%");
				CommonUtils.addToQuery("TAppr.FINANCIAL_ATTRIBUTE_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FINANCIAL_ATTRIBUTE_2 LIKE ?", strBufPending);
			}

			//check if the column [FINANCIAL_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getFinancialAttribute3()))
			{
				params.addElement("%" + dObj.getFinancialAttribute3() + "%");
				CommonUtils.addToQuery("TAppr.FINANCIAL_ATTRIBUTE_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FINANCIAL_ATTRIBUTE_3 LIKE ?", strBufPending);
			}

			//check if the column [CONTRACT_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractAttribute1()) && !"-1".equalsIgnoreCase(dObj.getContractAttribute1()))
			{
				params.addElement("%" + dObj.getContractAttribute1() + "%");
				CommonUtils.addToQuery("TAppr.CONTRACT_ATTRIBUTE_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_ATTRIBUTE_1 LIKE ?", strBufPending);
			}

			//check if the column [CONTRACT_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractAttribute2()) && !"-1".equalsIgnoreCase(dObj.getContractAttribute2()))
			{
				params.addElement("%" + dObj.getContractAttribute2() + "%");
				CommonUtils.addToQuery("TAppr.CONTRACT_ATTRIBUTE_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_ATTRIBUTE_2 LIKE ?", strBufPending);
			}

			//check if the column [CONTRACT_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractAttribute3()) && !"-1".equalsIgnoreCase(dObj.getContractAttribute3()))
			{
				params.addElement("%" + dObj.getContractAttribute3() + "%");
				CommonUtils.addToQuery("TAppr.CONTRACT_ATTRIBUTE_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_ATTRIBUTE_3 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCbOrgCode1()) && !"-1".equalsIgnoreCase(dObj.getCbOrgCode1()))
			{
				params.addElement("%" + dObj.getCbOrgCode1().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CB_ORG_CODE_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ORG_CODE_1 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCbOrgCode2()) && !"-1".equalsIgnoreCase(dObj.getCbOrgCode2()))
			{
				params.addElement("%" + dObj.getCbOrgCode2().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CB_ORG_CODE_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ORG_CODE_2 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCbOrgCode3()) && !"-1".equalsIgnoreCase(dObj.getCbOrgCode3()))
			{
				params.addElement("%" + dObj.getCbOrgCode3().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CB_ORG_CODE_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_ORG_CODE_3 LIKE ?", strBufPending);
			}

			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			String orderBy=" Order By FRL_LINE,MAPPING_SEQUENCE, BAL_TYPE";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}	
	public List<FrlMemoMappingsVb> getQueryResults(FrlMemoMappingsVb dObj, int intStatus){
		List<FrlMemoMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
			"TAppr.MAPPING_SEQUENCE, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE," +
			"TAppr.FRL_LINE_START,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE_START) AS Frl_Start_Description, " +
			"TAppr.FRL_LINE_END,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE_END) AS Frl_End_Description, TAppr.SOURCE_BAL_TYPE," +
			"TAppr.MRL_LINE,(select Mrl_Description from MRL_LINES where MRL_LINE= TAppr.MRL_LINE) AS Mrl_Description,  " +
			"TAppr.PRODUCT_ATTRIBUTE_LEVEL," +
			"TAppr.PRODUCT_ATTRIBUTE, TAppr.COUNTRY, TAppr.LE_BOOK," +
			"TAppr.BS_GL,(select Gl_Description from GL_CODES where VISION_GL= TAppr.BS_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK) AS BS_GL_Desc, " +
			"TAppr.PL_GL, (select Gl_Description from GL_CODES where VISION_GL= TAppr.PL_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK) AS PL_GL_Desc, " +
			"TAppr.GL_ENRICH_ID, (select Gl_Enrich_Description from GL_ENRICH_IDS where GL_ENRICH_ID= TAppr.GL_ENRICH_ID) AS Gl_Enrich_Description, " +
			"TAppr.OFFICE_ACCOUNT_START, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TAppr.OFFICE_ACCOUNT_START AND COUNTRY= TAppr.COUNTRY AND LE_BOOK= TAppr.LE_BOOK) AS Off_Start_Description, " +
			"TAppr.OFFICE_ACCOUNT_END, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TAppr.OFFICE_ACCOUNT_END AND COUNTRY= TAppr.COUNTRY AND LE_BOOK= TAppr.LE_BOOK) AS Off_End_Description, " +
			"TAppr.CURRENCY_OPERAND, TAppr.CURRENCY, TAppr.CB_ORG_CODE_AT," +
			"TAppr.CB_ORG_CODE, TAppr.CB_ECONOMIC_ACT_CODE_AT," +
			"TAppr.CB_ECONOMIC_ACT_CODE, TAppr.DOMICILE_OPERAND," +
			"TAppr.CB_DOMICILE, TAppr.NATIONALITY_OPERAND," +
			"TAppr.CB_NATIONALITY, TAppr.RESIDENCE_OPERAND," +
			"TAppr.CB_RESIDENCE,TAppr.NAICS_CODE,TAppr.CB_ORG_CODE_1_AT,"+
			"TAppr.CB_ORG_CODE_1,TAppr.CB_ORG_CODE_2_AT,"+
			"TAppr.CB_ORG_CODE_2,TAppr.CB_ORG_CODE_3_AT,"+
			"TAppr.CB_ORG_CODE_3," +
			" TAppr.DAYS_REMAINING_MAT_START," +
			"TAppr.DAYS_REMAINING_MAT_END, TAppr.DAYS_START_MAT_START," +
			"TAppr.DAYS_START_MAT_END, TAppr.SOURCE_ID_NT," +
			"TAppr.SOURCE_ID, TAppr.DEAL_TYPE, TAppr.DEAL_SUB_TYPE," +
			"TAppr.ISSUE_CATEGORY_AT, TAppr.ISSUE_CATEGORY," +
			"TAppr.ISSUE_TYPE_AT, TAppr.ISSUE_TYPE, TAppr.ISSUE_PORTFOLIO_TYPE_AT," +
			"TAppr.ISSUE_PORTFOLIO_TYPE, TAppr.QUOTED_UNQUOTED_AT," +
			"TAppr.QUOTED_UNQUOTED, TAppr.ISSUE_GOVT_NONGOV_AT," +
			"TAppr.ISSUE_GOVT_NONGOV, TAppr.ISSUE_MARKET_TYPE_AT," +
			"TAppr.ISSUE_MARKET_TYPE, TAppr.FIXED_FLOATING_IND_AT," +
			"TAppr.FIXED_FLOATING_IND, TAppr.OPTION_TYPE_AT," +
			"TAppr.OPTION_TYPE, TAppr.PUT_CALL_IND_AT, TAppr.PUT_CALL_IND," +
			"TAppr.HEDGE_TRADING_IND_AT, TAppr.HEDGE_TRADING_IND," +
			"TAppr.PORTFOLIO_TYPE_AT, TAppr.PORTFOLIO_TYPE," +
			"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2," +
			"TAppr.FINANCIAL_ATTRIBUTE_3, TAppr.CONTRACT_ATTRIBUTE_1_AT," +
			"TAppr.CONTRACT_ATTRIBUTE_1, TAppr.CONTRACT_ATTRIBUTE_2_AT," +
			"TAppr.CONTRACT_ATTRIBUTE_2, TAppr.CONTRACT_ATTRIBUTE_3_AT," +
			"TAppr.CONTRACT_ATTRIBUTE_3,"+
			"TAppr.FRL_MEMO_MAP_STATUS_NT," +
			"TAppr.FRL_MEMO_MAP_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_MEMO_MAPPINGS TAppr " + 
			"Where TAppr.FRL_LINE = ? AND TAppr.MAPPING_SEQUENCE = ? AND TAppr.BAL_TYPE = ?");
		String strQueryPend = new String("Select TPend.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE) AS FRL_DESCRIPTION," +
			"TPend.MAPPING_SEQUENCE, TPend.BAL_TYPE_NT, TPend.BAL_TYPE," +
			"TPend.FRL_LINE_START,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE_START) AS Frl_Start_Description, " +
			"TPend.FRL_LINE_END,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE_END) AS Frl_End_Description, TPend.SOURCE_BAL_TYPE," +
			"TPend.MRL_LINE,(select Mrl_Description from MRL_LINES where MRL_LINE= TPend.MRL_LINE) AS Mrl_Description,  " +
			"TPend.PRODUCT_ATTRIBUTE_LEVEL," +
			"TPend.PRODUCT_ATTRIBUTE, TPend.COUNTRY, TPend.LE_BOOK," +
			"TPend.BS_GL,(select Gl_Description from GL_CODES where VISION_GL= TPend.BS_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK=TPend.LE_BOOK) AS BS_GL_Desc, " +
			"TPend.PL_GL, (select Gl_Description from GL_CODES where VISION_GL= TPend.PL_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK=TPend.LE_BOOK) AS PL_GL_Desc, " +
			"TPend.GL_ENRICH_ID, (select Gl_Enrich_Description from GL_ENRICH_IDS where GL_ENRICH_ID= TPend.GL_ENRICH_ID) AS Gl_Enrich_Description, " +
			"TPend.OFFICE_ACCOUNT_START, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TPend.OFFICE_ACCOUNT_START AND COUNTRY= TPend.COUNTRY AND LE_BOOK= TPend.LE_BOOK) AS Off_Start_Description, " +
			"TPend.OFFICE_ACCOUNT_END, (select ACCOUNT_NAME from ACCOUNTS_MAPPING_EXPANDED where ACCOUNT_NO_MAP= TPend.OFFICE_ACCOUNT_END AND COUNTRY= TPend.COUNTRY AND LE_BOOK= TPend.LE_BOOK) AS Off_End_Description, " +
			"TPend.CURRENCY_OPERAND, TPend.CURRENCY, TPend.CB_ORG_CODE_AT," +
			"TPend.CB_ORG_CODE, TPend.CB_ECONOMIC_ACT_CODE_AT," +
			"TPend.CB_ECONOMIC_ACT_CODE, TPend.DOMICILE_OPERAND," +
			"TPend.CB_DOMICILE, TPend.NATIONALITY_OPERAND," +
			"TPend.CB_NATIONALITY, TPend.RESIDENCE_OPERAND," +
			"TPend.CB_RESIDENCE, TPend.NAICS_CODE,TPend.CB_ORG_CODE_1_AT,"+
			"TPend.CB_ORG_CODE_1,TPend.CB_ORG_CODE_2_AT,"+
			"TPend.CB_ORG_CODE_2,TPend.CB_ORG_CODE_3_AT,"+
			"TPend.CB_ORG_CODE_3," +
			"TPend.DAYS_REMAINING_MAT_START," +
			"TPend.DAYS_REMAINING_MAT_END, TPend.DAYS_START_MAT_START," +
			"TPend.DAYS_START_MAT_END, TPend.SOURCE_ID_NT," +
			"TPend.SOURCE_ID, TPend.DEAL_TYPE, TPend.DEAL_SUB_TYPE," +
			"TPend.ISSUE_CATEGORY_AT, TPend.ISSUE_CATEGORY," +
			"TPend.ISSUE_TYPE_AT, TPend.ISSUE_TYPE, TPend.ISSUE_PORTFOLIO_TYPE_AT," +
			"TPend.ISSUE_PORTFOLIO_TYPE, TPend.QUOTED_UNQUOTED_AT," +
			"TPend.QUOTED_UNQUOTED, TPend.ISSUE_GOVT_NONGOV_AT," +
			"TPend.ISSUE_GOVT_NONGOV, TPend.ISSUE_MARKET_TYPE_AT," +
			"TPend.ISSUE_MARKET_TYPE, TPend.FIXED_FLOATING_IND_AT," +
			"TPend.FIXED_FLOATING_IND, TPend.OPTION_TYPE_AT," +
			"TPend.OPTION_TYPE, TPend.PUT_CALL_IND_AT, TPend.PUT_CALL_IND," +
			"TPend.HEDGE_TRADING_IND_AT, TPend.HEDGE_TRADING_IND," +
			"TPend.PORTFOLIO_TYPE_AT, TPend.PORTFOLIO_TYPE," +
			"TPend.FINANCIAL_ATTRIBUTE_1, TPend.FINANCIAL_ATTRIBUTE_2," +
			"TPend.FINANCIAL_ATTRIBUTE_3, TPend.CONTRACT_ATTRIBUTE_1_AT," +
			"TPend.CONTRACT_ATTRIBUTE_1, TPend.CONTRACT_ATTRIBUTE_2_AT," +
			"TPend.CONTRACT_ATTRIBUTE_2, TPend.CONTRACT_ATTRIBUTE_3_AT," +
			"TPend.CONTRACT_ATTRIBUTE_3,"+
			"TPend.FRL_MEMO_MAP_STATUS_NT," +
			"TPend.FRL_MEMO_MAP_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_MEMO_MAPPINGS_PEND TPend " + 
			"Where TPend.FRL_LINE = ? AND TPend.MAPPING_SEQUENCE = ? AND TPend.BAL_TYPE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		objParams[1] = new String(dObj.getMappingSequence());	//[MAPPING_SEQUENCE]
		objParams[2] = new Integer(dObj.getBalType());	//[BAL_TYPE]
		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	 }
	@Override
	protected List<FrlMemoMappingsVb> selectApprovedRecord(FrlMemoMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<FrlMemoMappingsVb> doSelectPendingRecord(FrlMemoMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(FrlMemoMappingsVb records){return records.getFrlMemoMapStatus();}
	@Override
	protected void setStatus(FrlMemoMappingsVb vObject,int status){vObject.setFrlMemoMapStatus(status);}
	@Override
	protected int doInsertionAppr(FrlMemoMappingsVb vObject){
		String query = "Insert Into FRL_MEMO_MAPPINGS ( FRL_LINE, MAPPING_SEQUENCE, BAL_TYPE_NT, BAL_TYPE," +
		"FRL_LINE_START, FRL_LINE_END, SOURCE_BAL_TYPE, MRL_LINE, PRODUCT_ATTRIBUTE_LEVEL," +
		"PRODUCT_ATTRIBUTE, COUNTRY, LE_BOOK, BS_GL, PL_GL, GL_ENRICH_ID, OFFICE_ACCOUNT_START, OFFICE_ACCOUNT_END, " +
		" CURRENCY_OPERAND, CURRENCY, CB_ORG_CODE_AT, CB_ORG_CODE, CB_ECONOMIC_ACT_CODE_AT, CB_ECONOMIC_ACT_CODE," +
		"DOMICILE_OPERAND, CB_DOMICILE, NATIONALITY_OPERAND, CB_NATIONALITY, RESIDENCE_OPERAND," +
		"CB_RESIDENCE, NAICS_CODE,CB_ORG_CODE_1_AT,CB_ORG_CODE_1,CB_ORG_CODE_2_AT,CB_ORG_CODE_2,"+
		"CB_ORG_CODE_3_AT,CB_ORG_CODE_3,DAYS_REMAINING_MAT_START, DAYS_REMAINING_MAT_END, DAYS_START_MAT_START," +
		"DAYS_START_MAT_END, SOURCE_ID_NT, SOURCE_ID, DEAL_TYPE, DEAL_SUB_TYPE, ISSUE_CATEGORY_AT," +
		"ISSUE_CATEGORY, ISSUE_TYPE_AT, ISSUE_TYPE, ISSUE_PORTFOLIO_TYPE_AT, ISSUE_PORTFOLIO_TYPE," +
		"QUOTED_UNQUOTED_AT, QUOTED_UNQUOTED, ISSUE_GOVT_NONGOV_AT, ISSUE_GOVT_NONGOV, ISSUE_MARKET_TYPE_AT," +
		"ISSUE_MARKET_TYPE, FIXED_FLOATING_IND_AT, FIXED_FLOATING_IND, OPTION_TYPE_AT, OPTION_TYPE," +
		"PUT_CALL_IND_AT, PUT_CALL_IND, HEDGE_TRADING_IND_AT, HEDGE_TRADING_IND, PORTFOLIO_TYPE_AT," +
		"PORTFOLIO_TYPE, FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3," +
		"CONTRACT_ATTRIBUTE_1_AT, CONTRACT_ATTRIBUTE_1, CONTRACT_ATTRIBUTE_2_AT, CONTRACT_ATTRIBUTE_2," +
		"CONTRACT_ATTRIBUTE_3_AT, CONTRACT_ATTRIBUTE_3,"+
		" FRL_MEMO_MAP_STATUS_NT, FRL_MEMO_MAP_STATUS," +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		"DATE_CREATION)" +
		"Values (?,?,?,?,?,?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate() , GetDate())";
		Object[] args = { vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalTypeNt(),vObject.getBalType(),
				vObject.getFrlLineStart(),vObject.getFrlLineEnd(),vObject.getSourceBalType(),vObject.getMrlLine(),vObject.getProductAttributeLevel(),
				vObject.getProductAttribute(),vObject.getCountry(),vObject.getLeBook(),vObject.getBsGl(),vObject.getPlGl(),vObject.getGlEnrichId(),
				vObject.getOfficeAccountStart(),vObject.getOfficeAccountEnd(), vObject.getCurrencyOperand(), vObject.getCurrency(),
				vObject.getCbOrgCodeAt(),vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),
				vObject.getDomicileOperand(),vObject.getCbDomicile(),vObject.getNationalityOperand(),vObject.getCbNationality(),vObject.getResidenceOperand(),
				vObject.getCbResidence(),vObject.getNaicsCode(),vObject.getCbOrgCode1At(),vObject.getCbOrgCode1(),vObject.getCbOrgCode2At(),vObject.getCbOrgCode2(),
				vObject.getCbOrgCode3At(),vObject.getCbOrgCode3(),vObject.getDaysRemainingMatStart(),vObject.getDaysRemainingMatEnd(),vObject.getDaysStartMatStart(),
				vObject.getDaysStartMatEnd(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getDealType(),vObject.getDealSubType(),vObject.getIssueCategoryAt(),
				vObject.getIssueCategory(),vObject.getIssueTypeAt(),vObject.getIssueType(),vObject.getIssuePortfolioTypeAt(),vObject.getIssuePortfolioType(),
				vObject.getQuotedUnquotedAt(),vObject.getQuotedUnquoted(),vObject.getIssueGovtNongovAt(),vObject.getIssueGovtNongov(),vObject.getIssueMarketTypeAt(),
				vObject.getIssueMarketType(),vObject.getFixedFloatingIndAt(),vObject.getFixedFloatingInd(),vObject.getOptionTypeAt(),vObject.getOptionType(),
				vObject.getPutCallIndAt(),vObject.getPutCallInd(),vObject.getHedgeTradingIndAt(),vObject.getHedgeTradingInd(),vObject.getPortfolioTypeAt(),
				vObject.getPortfolioType(),vObject.getFinancialAttribute1(),vObject.getFinancialAttribute2(),vObject.getFinancialAttribute3(),
				vObject.getContractAttribute1At(),vObject.getContractAttribute1(),vObject.getContractAttribute2At(),vObject.getContractAttribute2(),
				vObject.getContractAttribute3At(),vObject.getContractAttribute3(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPend(FrlMemoMappingsVb vObject){
		String query = "Insert Into FRL_MEMO_MAPPINGS_PEND ( FRL_LINE, MAPPING_SEQUENCE, BAL_TYPE_NT, BAL_TYPE," +
		"FRL_LINE_START, FRL_LINE_END, SOURCE_BAL_TYPE, MRL_LINE, PRODUCT_ATTRIBUTE_LEVEL," +
		"PRODUCT_ATTRIBUTE, COUNTRY, LE_BOOK, BS_GL, PL_GL, GL_ENRICH_ID, OFFICE_ACCOUNT_START, OFFICE_ACCOUNT_END, CURRENCY_OPERAND," +
		"CURRENCY, CB_ORG_CODE_AT, CB_ORG_CODE, CB_ECONOMIC_ACT_CODE_AT, CB_ECONOMIC_ACT_CODE," +
		"DOMICILE_OPERAND, CB_DOMICILE, NATIONALITY_OPERAND, CB_NATIONALITY, RESIDENCE_OPERAND," +
		"CB_RESIDENCE, NAICS_CODE,CB_ORG_CODE_1_AT,CB_ORG_CODE_1,CB_ORG_CODE_2_AT,CB_ORG_CODE_2,"+
		"CB_ORG_CODE_3_AT,CB_ORG_CODE_3,DAYS_REMAINING_MAT_START, DAYS_REMAINING_MAT_END, DAYS_START_MAT_START," +
		"DAYS_START_MAT_END, SOURCE_ID_NT, SOURCE_ID, DEAL_TYPE, DEAL_SUB_TYPE, ISSUE_CATEGORY_AT," +
		"ISSUE_CATEGORY, ISSUE_TYPE_AT, ISSUE_TYPE, ISSUE_PORTFOLIO_TYPE_AT, ISSUE_PORTFOLIO_TYPE," +
		"QUOTED_UNQUOTED_AT, QUOTED_UNQUOTED, ISSUE_GOVT_NONGOV_AT, ISSUE_GOVT_NONGOV, ISSUE_MARKET_TYPE_AT," +
		"ISSUE_MARKET_TYPE, FIXED_FLOATING_IND_AT, FIXED_FLOATING_IND, OPTION_TYPE_AT, OPTION_TYPE," +
		"PUT_CALL_IND_AT, PUT_CALL_IND, HEDGE_TRADING_IND_AT, HEDGE_TRADING_IND, PORTFOLIO_TYPE_AT," +
		"PORTFOLIO_TYPE, FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3," +
		"CONTRACT_ATTRIBUTE_1_AT, CONTRACT_ATTRIBUTE_1, CONTRACT_ATTRIBUTE_2_AT, CONTRACT_ATTRIBUTE_2," +
		"CONTRACT_ATTRIBUTE_3_AT, CONTRACT_ATTRIBUTE_3, FRL_MEMO_MAP_STATUS_NT, FRL_MEMO_MAP_STATUS," +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		"DATE_CREATION)" +
		"Values (?,?,?,?,?,?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate() , GetDate())";
		Object[] args = { vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalTypeNt(),vObject.getBalType(),
				vObject.getFrlLineStart(),vObject.getFrlLineEnd(),vObject.getSourceBalType(),vObject.getMrlLine(),vObject.getProductAttributeLevel(),
				vObject.getProductAttribute(),vObject.getCountry(),vObject.getLeBook(),vObject.getBsGl(),vObject.getPlGl(),vObject.getGlEnrichId(),
				vObject.getOfficeAccountStart(),vObject.getOfficeAccountEnd(), vObject.getCurrencyOperand(), vObject.getCurrency(),vObject.getCbOrgCodeAt(),vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),vObject.getCbEconomicActCode(),
				vObject.getDomicileOperand(),vObject.getCbDomicile(),vObject.getNationalityOperand(),vObject.getCbNationality(),vObject.getResidenceOperand(),
				vObject.getCbResidence(),vObject.getNaicsCode(),vObject.getCbOrgCode1At(),vObject.getCbOrgCode1(),vObject.getCbOrgCode2At(),vObject.getCbOrgCode2(),
				vObject.getCbOrgCode3At(),vObject.getCbOrgCode3(),vObject.getDaysRemainingMatStart(),vObject.getDaysRemainingMatEnd(),vObject.getDaysStartMatStart(),
				vObject.getDaysStartMatEnd(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getDealType(),vObject.getDealSubType(),vObject.getIssueCategoryAt(),
				vObject.getIssueCategory(),vObject.getIssueTypeAt(),vObject.getIssueType(),vObject.getIssuePortfolioTypeAt(),vObject.getIssuePortfolioType(),
				vObject.getQuotedUnquotedAt(),vObject.getQuotedUnquoted(),vObject.getIssueGovtNongovAt(),vObject.getIssueGovtNongov(),vObject.getIssueMarketTypeAt(),
				vObject.getIssueMarketType(),vObject.getFixedFloatingIndAt(),vObject.getFixedFloatingInd(),vObject.getOptionTypeAt(),vObject.getOptionType(),
				vObject.getPutCallIndAt(),vObject.getPutCallInd(),vObject.getHedgeTradingIndAt(),vObject.getHedgeTradingInd(),vObject.getPortfolioTypeAt(),
				vObject.getPortfolioType(),vObject.getFinancialAttribute1(),vObject.getFinancialAttribute2(),vObject.getFinancialAttribute3(),
				vObject.getContractAttribute1At(),vObject.getContractAttribute1(),vObject.getContractAttribute2At(),vObject.getContractAttribute2(),
				vObject.getContractAttribute3At(),vObject.getContractAttribute3(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FrlMemoMappingsVb vObject){
		String query = "Insert Into FRL_MEMO_MAPPINGS_PEND ( FRL_LINE, MAPPING_SEQUENCE, BAL_TYPE_NT, BAL_TYPE," +
		"FRL_LINE_START, FRL_LINE_END, SOURCE_BAL_TYPE, MRL_LINE, PRODUCT_ATTRIBUTE_LEVEL," +
		"PRODUCT_ATTRIBUTE, COUNTRY, LE_BOOK, BS_GL, PL_GL, GL_ENRICH_ID, OFFICE_ACCOUNT_START , OFFICE_ACCOUNT_END , " +
		"CURRENCY_OPERAND, CURRENCY, CB_ORG_CODE_AT, CB_ORG_CODE, CB_ECONOMIC_ACT_CODE_AT, CB_ECONOMIC_ACT_CODE," +
		"DOMICILE_OPERAND, CB_DOMICILE, NATIONALITY_OPERAND, CB_NATIONALITY, RESIDENCE_OPERAND," +
		"CB_RESIDENCE, NAICS_CODE,CB_ORG_CODE_1_AT,CB_ORG_CODE_1,CB_ORG_CODE_2_AT,CB_ORG_CODE_2,"+
		"CB_ORG_CODE_3_AT,CB_ORG_CODE_3, DAYS_REMAINING_MAT_START, DAYS_REMAINING_MAT_END, DAYS_START_MAT_START," +
		"DAYS_START_MAT_END, SOURCE_ID_NT, SOURCE_ID, DEAL_TYPE, DEAL_SUB_TYPE, ISSUE_CATEGORY_AT," +
		"ISSUE_CATEGORY, ISSUE_TYPE_AT, ISSUE_TYPE, ISSUE_PORTFOLIO_TYPE_AT, ISSUE_PORTFOLIO_TYPE," +
		"QUOTED_UNQUOTED_AT, QUOTED_UNQUOTED, ISSUE_GOVT_NONGOV_AT, ISSUE_GOVT_NONGOV, ISSUE_MARKET_TYPE_AT," +
		"ISSUE_MARKET_TYPE, FIXED_FLOATING_IND_AT, FIXED_FLOATING_IND, OPTION_TYPE_AT, OPTION_TYPE," +
		"PUT_CALL_IND_AT, PUT_CALL_IND, HEDGE_TRADING_IND_AT, HEDGE_TRADING_IND, PORTFOLIO_TYPE_AT," +
		"PORTFOLIO_TYPE, FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2, FINANCIAL_ATTRIBUTE_3," +
		"CONTRACT_ATTRIBUTE_1_AT, CONTRACT_ATTRIBUTE_1, CONTRACT_ATTRIBUTE_2_AT, CONTRACT_ATTRIBUTE_2," +
		"CONTRACT_ATTRIBUTE_3_AT, CONTRACT_ATTRIBUTE_3, FRL_MEMO_MAP_STATUS_NT, FRL_MEMO_MAP_STATUS," +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		"DATE_CREATION)" +
		"Values (?,?,?,?,?,?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
				"?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " +
				"?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalTypeNt(),vObject.getBalType(),
				vObject.getFrlLineStart(),vObject.getFrlLineEnd(),vObject.getSourceBalType(),vObject.getMrlLine(),vObject.getProductAttributeLevel(),
				vObject.getProductAttribute(),vObject.getCountry(),vObject.getLeBook(),vObject.getBsGl(),vObject.getPlGl(),vObject.getGlEnrichId(),vObject.getCurrencyOperand(),
				vObject.getOfficeAccountStart(),vObject.getOfficeAccountEnd(), vObject.getCurrency(),vObject.getCbOrgCodeAt(),vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(), 
				vObject.getCbEconomicActCode(), vObject.getDomicileOperand(),vObject.getCbDomicile(),vObject.getNationalityOperand(),vObject.getCbNationality(),vObject.getResidenceOperand(),
				vObject.getCbResidence(),vObject.getNaicsCode(),vObject.getCbOrgCode1At(),vObject.getCbOrgCode1(),vObject.getCbOrgCode2At(),vObject.getCbOrgCode2(),
				vObject.getCbOrgCode3At(),vObject.getCbOrgCode3(),vObject.getDaysRemainingMatStart(),vObject.getDaysRemainingMatEnd(),vObject.getDaysStartMatStart(),
				vObject.getDaysStartMatEnd(),vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getDealType(),vObject.getDealSubType(),vObject.getIssueCategoryAt(),
				vObject.getIssueCategory(),vObject.getIssueTypeAt(),vObject.getIssueType(),vObject.getIssuePortfolioTypeAt(),vObject.getIssuePortfolioType(),
				vObject.getQuotedUnquotedAt(),vObject.getQuotedUnquoted(),vObject.getIssueGovtNongovAt(),vObject.getIssueGovtNongov(),vObject.getIssueMarketTypeAt(),
				vObject.getIssueMarketType(),vObject.getFixedFloatingIndAt(),vObject.getFixedFloatingInd(),vObject.getOptionTypeAt(),vObject.getOptionType(),
				vObject.getPutCallIndAt(),vObject.getPutCallInd(),vObject.getHedgeTradingIndAt(),vObject.getHedgeTradingInd(),vObject.getPortfolioTypeAt(),
				vObject.getPortfolioType(),vObject.getFinancialAttribute1(),vObject.getFinancialAttribute2(),vObject.getFinancialAttribute3(),
				vObject.getContractAttribute1At(),vObject.getContractAttribute1(),vObject.getContractAttribute2At(),vObject.getContractAttribute2(),
				vObject.getContractAttribute3At(),vObject.getContractAttribute3(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(FrlMemoMappingsVb vObject){
		String query =  "Update FRL_MEMO_MAPPINGS Set BAL_TYPE_NT = ?, FRL_LINE_START = ?, FRL_LINE_END = ?,"+
		"SOURCE_BAL_TYPE = ?, MRL_LINE = ?, PRODUCT_ATTRIBUTE_LEVEL = ?, PRODUCT_ATTRIBUTE = ?,"+
		"COUNTRY = ?, LE_BOOK = ?, BS_GL = ?, PL_GL = ?, GL_ENRICH_ID = ?, OFFICE_ACCOUNT_START = ?, OFFICE_ACCOUNT_END = ?, " +
		"CURRENCY_OPERAND = ?, CURRENCY = ?, CB_ORG_CODE_AT = ?, CB_ORG_CODE = ?, CB_ECONOMIC_ACT_CODE_AT = ?,"+
		"CB_ECONOMIC_ACT_CODE = ?, DOMICILE_OPERAND = ?, CB_DOMICILE = ?, NATIONALITY_OPERAND = ?,"+
		"CB_NATIONALITY = ?, RESIDENCE_OPERAND = ?, CB_RESIDENCE = ?, NAICS_CODE = ?,CB_ORG_CODE_1_AT = ?,CB_ORG_CODE_1 = ?,"+
		"CB_ORG_CODE_2_AT = ?,CB_ORG_CODE_2 = ?,CB_ORG_CODE_3_AT = ?,CB_ORG_CODE_3 = ?,"+
		"DAYS_REMAINING_MAT_START = ?, DAYS_REMAINING_MAT_END = ?, DAYS_START_MAT_START = ?,"+
		"DAYS_START_MAT_END = ?, SOURCE_ID_NT = ?, SOURCE_ID = ?, DEAL_TYPE = ?, DEAL_SUB_TYPE = ?,"+
		"ISSUE_CATEGORY_AT = ?, ISSUE_CATEGORY = ?, ISSUE_TYPE_AT = ?, ISSUE_TYPE = ?,"+
		"ISSUE_PORTFOLIO_TYPE_AT = ?, ISSUE_PORTFOLIO_TYPE = ?, QUOTED_UNQUOTED_AT = ?,"+
		"QUOTED_UNQUOTED = ?, ISSUE_GOVT_NONGOV_AT = ?, ISSUE_GOVT_NONGOV = ?, ISSUE_MARKET_TYPE_AT = ?,"+
		"ISSUE_MARKET_TYPE = ?, FIXED_FLOATING_IND_AT = ?, FIXED_FLOATING_IND = ?, OPTION_TYPE_AT = ?,"+
		"OPTION_TYPE = ?, PUT_CALL_IND_AT = ?, PUT_CALL_IND = ?, HEDGE_TRADING_IND_AT = ?,"+
		"HEDGE_TRADING_IND = ?, PORTFOLIO_TYPE_AT = ?, PORTFOLIO_TYPE = ?, FINANCIAL_ATTRIBUTE_1 = ?,"+
		"FINANCIAL_ATTRIBUTE_2 = ?, FINANCIAL_ATTRIBUTE_3 = ?, CONTRACT_ATTRIBUTE_1_AT = ?,"+
		"CONTRACT_ATTRIBUTE_1 = ?, CONTRACT_ATTRIBUTE_2_AT = ?, CONTRACT_ATTRIBUTE_2 = ?,"+
		"CONTRACT_ATTRIBUTE_3_AT = ?, CONTRACT_ATTRIBUTE_3 = ?, FRL_MEMO_MAP_STATUS_NT = ?,"+
		"FRL_MEMO_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()"+
		" Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ?";
		Object[] args = {vObject.getBalTypeNt(),vObject.getFrlLineStart(),vObject.getFrlLineEnd(),
				vObject.getSourceBalType(),vObject.getMrlLine(),vObject.getProductAttributeLevel(),vObject.getProductAttribute(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getBsGl(),vObject.getPlGl(),vObject.getGlEnrichId(),
				vObject.getOfficeAccountStart(),vObject.getOfficeAccountEnd(), vObject.getCurrencyOperand(),
				vObject.getCurrency(),vObject.getCbOrgCodeAt(),vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),
				vObject.getCbEconomicActCode(),vObject.getDomicileOperand(),vObject.getCbDomicile(),vObject.getNationalityOperand(),
				vObject.getCbNationality(),vObject.getResidenceOperand(),vObject.getCbResidence(),vObject.getNaicsCode(),
				vObject.getCbOrgCode1At(),vObject.getCbOrgCode1(),vObject.getCbOrgCode2At(),vObject.getCbOrgCode2(),
				vObject.getCbOrgCode3At(),vObject.getCbOrgCode3(),
				vObject.getDaysRemainingMatStart(),vObject.getDaysRemainingMatEnd(),vObject.getDaysStartMatStart(),vObject.getDaysStartMatEnd(),
				vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getDealType(),vObject.getDealSubType(),
				vObject.getIssueCategoryAt(),vObject.getIssueCategory(),vObject.getIssueTypeAt(),vObject.getIssueType(),
				vObject.getIssuePortfolioTypeAt(),vObject.getIssuePortfolioType(),vObject.getQuotedUnquotedAt(),
				vObject.getQuotedUnquoted(),vObject.getIssueGovtNongovAt(),vObject.getIssueGovtNongov(),vObject.getIssueMarketTypeAt(),
				vObject.getIssueMarketType(),vObject.getFixedFloatingIndAt(),vObject.getFixedFloatingInd(),vObject.getOptionTypeAt(),
				vObject.getOptionType(),vObject.getPutCallIndAt(),vObject.getPutCallInd(),vObject.getHedgeTradingIndAt(),vObject.getHedgeTradingInd(),
				vObject.getPortfolioTypeAt(),vObject.getPortfolioType(),vObject.getFinancialAttribute1(),vObject.getFinancialAttribute2(),vObject.getFinancialAttribute3(),
				vObject.getContractAttribute1At(),vObject.getContractAttribute1(),vObject.getContractAttribute2At(),vObject.getContractAttribute2(),
				vObject.getContractAttribute3At(),vObject.getContractAttribute3(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType()};
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(FrlMemoMappingsVb vObject){
		String query =  "Update FRL_MEMO_MAPPINGS_PEND Set BAL_TYPE_NT = ?, FRL_LINE_START = ?, FRL_LINE_END = ?,"+
		"SOURCE_BAL_TYPE = ?, MRL_LINE = ?, PRODUCT_ATTRIBUTE_LEVEL = ?, PRODUCT_ATTRIBUTE = ?,"+
		"COUNTRY = ?, LE_BOOK = ?, BS_GL = ?, PL_GL = ?, GL_ENRICH_ID = ?, OFFICE_ACCOUNT_START = ?, OFFICE_ACCOUNT_END = ?," +
		" CURRENCY_OPERAND = ?, CURRENCY = ?, CB_ORG_CODE_AT = ?, CB_ORG_CODE = ?, CB_ECONOMIC_ACT_CODE_AT = ?,"+
		"CB_ECONOMIC_ACT_CODE = ?, DOMICILE_OPERAND = ?, CB_DOMICILE = ?, NATIONALITY_OPERAND = ?,"+
		"CB_NATIONALITY = ?, RESIDENCE_OPERAND = ?, CB_RESIDENCE = ?, NAICS_CODE = ?,CB_ORG_CODE_1_AT = ?,CB_ORG_CODE_1 = ?,"+
		"CB_ORG_CODE_2_AT = ?,CB_ORG_CODE_2 = ?,CB_ORG_CODE_3_AT = ?,CB_ORG_CODE_3 = ?,"+
		"DAYS_REMAINING_MAT_START = ?, DAYS_REMAINING_MAT_END = ?, DAYS_START_MAT_START = ?,"+
		"DAYS_START_MAT_END = ?, SOURCE_ID_NT = ?, SOURCE_ID = ?, DEAL_TYPE = ?, DEAL_SUB_TYPE = ?,"+
		"ISSUE_CATEGORY_AT = ?, ISSUE_CATEGORY = ?, ISSUE_TYPE_AT = ?, ISSUE_TYPE = ?,"+
		"ISSUE_PORTFOLIO_TYPE_AT = ?, ISSUE_PORTFOLIO_TYPE = ?, QUOTED_UNQUOTED_AT = ?,"+
		"QUOTED_UNQUOTED = ?, ISSUE_GOVT_NONGOV_AT = ?, ISSUE_GOVT_NONGOV = ?, ISSUE_MARKET_TYPE_AT = ?,"+
		"ISSUE_MARKET_TYPE = ?, FIXED_FLOATING_IND_AT = ?, FIXED_FLOATING_IND = ?, OPTION_TYPE_AT = ?,"+
		"OPTION_TYPE = ?, PUT_CALL_IND_AT = ?, PUT_CALL_IND = ?, HEDGE_TRADING_IND_AT = ?,"+
		"HEDGE_TRADING_IND = ?, PORTFOLIO_TYPE_AT = ?, PORTFOLIO_TYPE = ?, FINANCIAL_ATTRIBUTE_1 = ?,"+
		"FINANCIAL_ATTRIBUTE_2 = ?, FINANCIAL_ATTRIBUTE_3 = ?, CONTRACT_ATTRIBUTE_1_AT = ?,"+
		"CONTRACT_ATTRIBUTE_1 = ?, CONTRACT_ATTRIBUTE_2_AT = ?, CONTRACT_ATTRIBUTE_2 = ?,"+
		"CONTRACT_ATTRIBUTE_3_AT = ?, CONTRACT_ATTRIBUTE_3 = ?, FRL_MEMO_MAP_STATUS_NT = ?,"+
		"FRL_MEMO_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()"+
		" Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ?";
		Object[] args = {vObject.getBalTypeNt(),vObject.getFrlLineStart(),vObject.getFrlLineEnd(),
				vObject.getSourceBalType(),vObject.getMrlLine(),vObject.getProductAttributeLevel(),vObject.getProductAttribute(),
				vObject.getCountry(),vObject.getLeBook(),vObject.getBsGl(),vObject.getPlGl(),vObject.getGlEnrichId(),
				vObject.getOfficeAccountStart(),vObject.getOfficeAccountEnd(), vObject.getCurrencyOperand(),
				vObject.getCurrency(),vObject.getCbOrgCodeAt(),vObject.getCbOrgCode(),vObject.getCbEconomicActCodeAt(),
				vObject.getCbEconomicActCode(),vObject.getDomicileOperand(),vObject.getCbDomicile(),vObject.getNationalityOperand(),
				vObject.getCbNationality(),vObject.getResidenceOperand(),vObject.getCbResidence(),vObject.getNaicsCode(),
				vObject.getCbOrgCode1At(),vObject.getCbOrgCode1(),vObject.getCbOrgCode2At(),vObject.getCbOrgCode2(),
				vObject.getCbOrgCode3At(),vObject.getCbOrgCode3(),
				vObject.getDaysRemainingMatStart(),vObject.getDaysRemainingMatEnd(),vObject.getDaysStartMatStart(),vObject.getDaysStartMatEnd(),
				vObject.getSourceIdNt(),vObject.getSourceId(),vObject.getDealType(),vObject.getDealSubType(),
				vObject.getIssueCategoryAt(),vObject.getIssueCategory(),vObject.getIssueTypeAt(),vObject.getIssueType(),
				vObject.getIssuePortfolioTypeAt(),vObject.getIssuePortfolioType(),vObject.getQuotedUnquotedAt(),
				vObject.getQuotedUnquoted(),vObject.getIssueGovtNongovAt(),vObject.getIssueGovtNongov(),vObject.getIssueMarketTypeAt(),
				vObject.getIssueMarketType(),vObject.getFixedFloatingIndAt(),vObject.getFixedFloatingInd(),vObject.getOptionTypeAt(),
				vObject.getOptionType(),vObject.getPutCallIndAt(),vObject.getPutCallInd(),vObject.getHedgeTradingIndAt(),vObject.getHedgeTradingInd(),
				vObject.getPortfolioTypeAt(),vObject.getPortfolioType(),vObject.getFinancialAttribute1(),vObject.getFinancialAttribute2(),vObject.getFinancialAttribute3(),
				vObject.getContractAttribute1At(),vObject.getContractAttribute1(),vObject.getContractAttribute2At(),vObject.getContractAttribute2(),
				vObject.getContractAttribute3At(),vObject.getContractAttribute3(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType()};
			return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doDeleteAppr(FrlMemoMappingsVb vObject){
		String query = "Delete From FRL_MEMO_MAPPINGS Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ? ";
		Object[] args = {vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(FrlMemoMappingsVb vObject){
		String query = "Delete From FRL_MEMO_MAPPINGS_PEND Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ? ";
		Object[] args = {vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FrlMemoMappingsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "FRL_LINE:" + vObject.getFrlLine();
			strErrMsg =  strErrMsg + ",MAPPING_SEQUENCE:" + vObject.getMappingSequence();
			strErrMsg =  strErrMsg + ",BAL_TYPE:" + vObject.getBalType();
			
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	protected String getAuditString(FrlMemoMappingsVb vObject){

		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getFrlLine() != null)
				strAudit.append(vObject.getFrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMappingSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalType());
			strAudit.append("!|#");
			if(vObject.getFrlLineStart() != null && !vObject.getFrlLineStart().isEmpty() )
				strAudit.append(vObject.getFrlLineStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlLineEnd() != null && !vObject.getFrlLineEnd().isEmpty())
				strAudit.append(vObject.getFrlLineEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getSourceBalType() != null && !vObject.getSourceBalType().isEmpty())
				strAudit.append(vObject.getSourceBalType());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getMrlLine() != null && !vObject.getMrlLine().isEmpty())
				strAudit.append(vObject.getMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getProductAttributeLevel() != null && !vObject.getProductAttributeLevel().isEmpty())
				strAudit.append(vObject.getProductAttributeLevel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductAttribute() != null && !vObject.getProductAttribute().isEmpty())
				strAudit.append(vObject.getProductAttribute().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCountry() != null && !vObject.getCountry().isEmpty())
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null && !vObject.getLeBook().isEmpty())
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBsGl() != null && !vObject.getBsGl().isEmpty())
				strAudit.append(vObject.getBsGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGl() != null && !vObject.getPlGl().isEmpty())
				strAudit.append(vObject.getPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGlEnrichId() != null && !vObject.getGlEnrichId().isEmpty())
				strAudit.append(vObject.getGlEnrichId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOfficeAccountStart() != null && !vObject.getOfficeAccountStart().isEmpty())
				strAudit.append(vObject.getOfficeAccountStart().trim());
			else
				strAudit.append("NULL");
			
			strAudit.append("!|#");

			if(vObject.getOfficeAccountEnd() != null && !vObject.getOfficeAccountEnd().isEmpty())
				strAudit.append(vObject.getOfficeAccountEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCurrencyOperand() != null && !vObject.getCurrencyOperand().isEmpty())
				strAudit.append(vObject.getCurrencyOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCurrency() != null && !vObject.getCurrency().isEmpty() )
				strAudit.append(vObject.getCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCbOrgCodeAt());
			strAudit.append("!|#");
			if(vObject.getCbOrgCode() != null && !vObject.getCbOrgCode().isEmpty())
				strAudit.append(vObject.getCbOrgCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCbEconomicActCodeAt());
			strAudit.append("!|#");
			if(vObject.getCbEconomicActCode() != null && !vObject.getCbEconomicActCode().isEmpty())
				strAudit.append(vObject.getCbEconomicActCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getDomicileOperand() != null && !vObject.getDomicileOperand().isEmpty())
				strAudit.append(vObject.getDomicileOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbDomicile() != null && !vObject.getCbDomicile().isEmpty())
				strAudit.append(vObject.getCbDomicile().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getNationalityOperand() != null && !vObject.getNationalityOperand().isEmpty())
				strAudit.append(vObject.getNationalityOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbNationality() != null && !vObject.getCbNationality().isEmpty())
				strAudit.append(vObject.getCbNationality().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getResidenceOperand() != null && !vObject.getResidenceOperand().isEmpty())
				strAudit.append(vObject.getResidenceOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCbResidence() != null && !vObject.getCbResidence().isEmpty())
				strAudit.append(vObject.getCbResidence().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getNaicsCode() != null && !vObject.getNaicsCode().isEmpty())
				strAudit.append(vObject.getNaicsCode());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getDaysRemainingMatStart() != null && !vObject.getDaysRemainingMatStart().isEmpty())
				strAudit.append(vObject.getDaysRemainingMatStart());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getDaysRemainingMatEnd() != null && !vObject.getDaysRemainingMatEnd().isEmpty())
				strAudit.append(vObject.getDaysRemainingMatEnd());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getDaysStartMatStart() != null && !vObject.getDaysStartMatStart().isEmpty())
				strAudit.append(vObject.getDaysStartMatStart());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getDaysStartMatEnd() != null && !vObject.getDaysStartMatEnd().isEmpty())
				strAudit.append(vObject.getDaysStartMatEnd());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getSourceIdNt() != 0)
				strAudit.append(vObject.getSourceIdNt());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getSourceId() != null && !vObject.getSourceId().isEmpty())
				strAudit.append(vObject.getSourceId());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getDealType() != null && !vObject.getDealType().isEmpty())
				strAudit.append(vObject.getDealType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDealSubType() != null && !vObject.getDealSubType().isEmpty())
				strAudit.append(vObject.getDealSubType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getIssueCategoryAt() != 0)
				strAudit.append(vObject.getIssueCategoryAt());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getIssueCategory() != null && !vObject.getIssueCategory().isEmpty())
				strAudit.append(vObject.getIssueCategory().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getIssueTypeAt());
			strAudit.append("!|#");
			if(vObject.getIssueType() != null && !vObject.getIssueType().isEmpty())
				strAudit.append(vObject.getIssueType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getIssuePortfolioTypeAt());
			strAudit.append("!|#");
			if(vObject.getIssuePortfolioType() != null && !vObject.getIssuePortfolioType().isEmpty())
				strAudit.append(vObject.getIssuePortfolioType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getQuotedUnquotedAt());
			strAudit.append("!|#");
			if(vObject.getQuotedUnquoted() != null && !vObject.getQuotedUnquoted().isEmpty())
				strAudit.append(vObject.getQuotedUnquoted().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getIssueGovtNongovAt());
			strAudit.append("!|#");
			if(vObject.getIssueGovtNongov() != null && !vObject.getIssueGovtNongov().isEmpty())
				strAudit.append(vObject.getIssueGovtNongov().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getIssueMarketTypeAt());
			strAudit.append("!|#");
			if(vObject.getIssueMarketType() != null && !vObject.getIssueMarketType().isEmpty())
				strAudit.append(vObject.getIssueMarketType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFixedFloatingIndAt());
			strAudit.append("!|#");
			if(vObject.getFixedFloatingInd() != null && !vObject.getFixedFloatingInd().isEmpty())
				strAudit.append(vObject.getFixedFloatingInd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOptionTypeAt());
			strAudit.append("!|#");
			if(vObject.getOptionType() != null && !vObject.getOptionType().isEmpty())
				strAudit.append(vObject.getOptionType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getPutCallIndAt());
			strAudit.append("!|#");
			if(vObject.getPutCallInd() != null && !vObject.getPutCallInd().isEmpty())
				strAudit.append(vObject.getPutCallInd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getHedgeTradingIndAt());
			strAudit.append("!|#");
			if(vObject.getHedgeTradingInd() != null && !vObject.getHedgeTradingInd().isEmpty())
				strAudit.append(vObject.getHedgeTradingInd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPortfolioTypeAt());
			strAudit.append("!|#");
			if(vObject.getPortfolioType() != null && !vObject.getPortfolioType().isEmpty())
				strAudit.append(vObject.getPortfolioType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFinancialAttribute1() != null && !vObject.getFinancialAttribute1().isEmpty())
				strAudit.append(vObject.getFinancialAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFinancialAttribute2() != null && !vObject.getFinancialAttribute2().isEmpty())
				strAudit.append(vObject.getFinancialAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getFinancialAttribute3() != null && !vObject.getFinancialAttribute3().isEmpty())
				strAudit.append(vObject.getFinancialAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getContractAttribute1At());
			strAudit.append("!|#");
			if(vObject.getContractAttribute1() != null && !vObject.getContractAttribute1().isEmpty())
				strAudit.append(vObject.getContractAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getContractAttribute2At());
			strAudit.append("!|#");
			if(vObject.getContractAttribute2() != null && !vObject.getContractAttribute2().isEmpty())
				strAudit.append(vObject.getContractAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getContractAttribute3At() );
			strAudit.append("!|#");
			if(vObject.getContractAttribute3() != null && !vObject.getContractAttribute3().isEmpty())
				strAudit.append(vObject.getContractAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getFrlMemoMapStatusNt());
			strAudit.append("!|#");
			if(vObject.getFrlMemoMapStatus() != -1)
				strAudit.append(vObject.getFrlMemoMapStatus());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1)
			{vObject.setRecordIndicator(0);}
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCbOrgCode1At());
			strAudit.append("!|#");
			if(vObject.getCbOrgCode1() != null && !vObject.getCbOrgCode1().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbOrgCode1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCbOrgCode2At());
			strAudit.append("!|#");
			if(vObject.getCbOrgCode2() != null && !vObject.getCbOrgCode2().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbOrgCode2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getCbOrgCode3At());
			strAudit.append("!|#");
			if(vObject.getCbOrgCode3() != null && !vObject.getCbOrgCode3().equalsIgnoreCase(""))
				strAudit.append(vObject.getCbOrgCode3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FrlMemoMappings";
		serviceDesc = CommonUtils.getResourceManger().getString("FRLMemoMappings");
		tableName = "FRL_MEMO_MAPPINGS";
		childTableName = "FRL_MEMO_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(FrlMemoMappingsVb frlMemoMappingsVb){
		return getBuildModuleStatus(frlMemoMappingsVb.getCountry(), frlMemoMappingsVb.getLeBook());
	}
}