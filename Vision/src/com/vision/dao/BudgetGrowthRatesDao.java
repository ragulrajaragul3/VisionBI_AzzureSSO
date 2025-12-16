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
import com.vision.vb.BudgetGrowthRatesVb;
import com.vision.util.ValidationUtil;

public class BudgetGrowthRatesDao extends AbstractDao<BudgetGrowthRatesVb> {
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BudgetGrowthRatesVb budgetGrowthRatesVb = new BudgetGrowthRatesVb();
				budgetGrowthRatesVb.setYear(rs.getString("YEAR"));
				budgetGrowthRatesVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				budgetGrowthRatesVb.setDataSource(rs.getString("DATA_SOURCE"));
				budgetGrowthRatesVb.setCountry(rs.getString("COUNTRY"));
				budgetGrowthRatesVb.setLeBook(rs.getString("LE_BOOK"));
				budgetGrowthRatesVb.setVisionOuc(rs.getString("VISION_OUC"));
				budgetGrowthRatesVb.setVisionOucDesc(rs.getString("OUC_DESCRIPTION"));
				budgetGrowthRatesVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				budgetGrowthRatesVb.setVisionSbu(rs.getString("VISION_SBU"));
				budgetGrowthRatesVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				budgetGrowthRatesVb.setAccountOfficerDesc(rs.getString("AO_NAME"));
				budgetGrowthRatesVb.setCurrency(rs.getString("CURRENCY"));
				budgetGrowthRatesVb.setMrlLine(rs.getString("MRL_LINE"));
				budgetGrowthRatesVb.setMgtLine(rs.getString("MGT_LINE"));
				budgetGrowthRatesVb.setProduct(rs.getString("PRODUCT"));
				budgetGrowthRatesVb.setProductDesc(rs.getString("PRODUCT_DESCRIPTION"));
				budgetGrowthRatesVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				budgetGrowthRatesVb.setBalType(rs.getInt("BAL_TYPE"));
				budgetGrowthRatesVb.setGrowthRate01(rs.getString("GROWTH_RATE_01"));
				budgetGrowthRatesVb.setGrowthRate02(rs.getString("GROWTH_RATE_02"));
				budgetGrowthRatesVb.setGrowthRate03(rs.getString("GROWTH_RATE_03"));
				budgetGrowthRatesVb.setGrowthRate04(rs.getString("GROWTH_RATE_04"));
				budgetGrowthRatesVb.setGrowthRate05(rs.getString("GROWTH_RATE_05"));
				budgetGrowthRatesVb.setGrowthRate06(rs.getString("GROWTH_RATE_06"));
				budgetGrowthRatesVb.setGrowthRate07(rs.getString("GROWTH_RATE_07"));
				budgetGrowthRatesVb.setGrowthRate08(rs.getString("GROWTH_RATE_08"));
				budgetGrowthRatesVb.setGrowthRate09(rs.getString("GROWTH_RATE_09"));
				budgetGrowthRatesVb.setGrowthRate10(rs.getString("GROWTH_RATE_10"));
				budgetGrowthRatesVb.setGrowthRate11(rs.getString("GROWTH_RATE_11"));
				budgetGrowthRatesVb.setGrowthRate12(rs.getString("GROWTH_RATE_12"));
				budgetGrowthRatesVb.setProfitRate01(rs.getString("PROFIT_RATE_01"));
				budgetGrowthRatesVb.setProfitRate02(rs.getString("PROFIT_RATE_02"));
				budgetGrowthRatesVb.setProfitRate03(rs.getString("PROFIT_RATE_03"));
				budgetGrowthRatesVb.setProfitRate04(rs.getString("PROFIT_RATE_04"));
				budgetGrowthRatesVb.setProfitRate05(rs.getString("PROFIT_RATE_05"));
				budgetGrowthRatesVb.setProfitRate06(rs.getString("PROFIT_RATE_06"));
				budgetGrowthRatesVb.setProfitRate07(rs.getString("PROFIT_RATE_07"));
				budgetGrowthRatesVb.setProfitRate08(rs.getString("PROFIT_RATE_08"));
				budgetGrowthRatesVb.setProfitRate09(rs.getString("PROFIT_RATE_09"));
				budgetGrowthRatesVb.setProfitRate10(rs.getString("PROFIT_RATE_10"));
				budgetGrowthRatesVb.setProfitRate11(rs.getString("PROFIT_RATE_11"));
				budgetGrowthRatesVb.setProfitRate12(rs.getString("PROFIT_RATE_12"));
				if(rs.getString("ACCOUNT_FEES_01")!=null)
					budgetGrowthRatesVb.setAccountFees01(rs.getString("ACCOUNT_FEES_01"));
				else
					budgetGrowthRatesVb.setAccountFees01("");
				if(rs.getString("ACCOUNT_FEES_02")!=null)
					budgetGrowthRatesVb.setAccountFees02(rs.getString("ACCOUNT_FEES_02"));
				else
					budgetGrowthRatesVb.setAccountFees02("");
				if(rs.getString("ACCOUNT_FEES_03")!=null)
					budgetGrowthRatesVb.setAccountFees03(rs.getString("ACCOUNT_FEES_03"));
				else
					budgetGrowthRatesVb.setAccountFees03("");
				if(rs.getString("ACCOUNT_FEES_04")!=null)
					budgetGrowthRatesVb.setAccountFees04(rs.getString("ACCOUNT_FEES_04"));
				else
					budgetGrowthRatesVb.setAccountFees04("");
				if(rs.getString("ACCOUNT_FEES_05")!=null)
					budgetGrowthRatesVb.setAccountFees05(rs.getString("ACCOUNT_FEES_05"));
				else
					budgetGrowthRatesVb.setAccountFees05("");
				if(rs.getString("ACCOUNT_FEES_06")!=null)
					budgetGrowthRatesVb.setAccountFees06(rs.getString("ACCOUNT_FEES_06"));
				else
					budgetGrowthRatesVb.setAccountFees06("");
				if(rs.getString("ACCOUNT_FEES_07")!=null)
					budgetGrowthRatesVb.setAccountFees07(rs.getString("ACCOUNT_FEES_07"));
				else
					budgetGrowthRatesVb.setAccountFees07("");
				if(rs.getString("ACCOUNT_FEES_08")!=null)
					budgetGrowthRatesVb.setAccountFees08(rs.getString("ACCOUNT_FEES_08"));
				else
					budgetGrowthRatesVb.setAccountFees08("");
				if(rs.getString("ACCOUNT_FEES_09")!=null)
					budgetGrowthRatesVb.setAccountFees09(rs.getString("ACCOUNT_FEES_09"));
				else
					budgetGrowthRatesVb.setAccountFees09("");
				if(rs.getString("ACCOUNT_FEES_10")!=null)
					budgetGrowthRatesVb.setAccountFees10(rs.getString("ACCOUNT_FEES_10"));
				else
					budgetGrowthRatesVb.setAccountFees10("");
				if(rs.getString("ACCOUNT_FEES_11")!=null)
					budgetGrowthRatesVb.setAccountFees11(rs.getString("ACCOUNT_FEES_11"));
				else
					budgetGrowthRatesVb.setAccountFees11("");
				if(rs.getString("ACCOUNT_FEES_12")!=null)
					budgetGrowthRatesVb.setAccountFees12(rs.getString("ACCOUNT_FEES_12"));
				else
					budgetGrowthRatesVb.setAccountFees12("");
				budgetGrowthRatesVb.setFixedAmount01(rs.getString("FIXED_AMOUNT_01"));
				budgetGrowthRatesVb.setFixedAmount02(rs.getString("FIXED_AMOUNT_02"));
				budgetGrowthRatesVb.setFixedAmount03(rs.getString("FIXED_AMOUNT_03"));
				budgetGrowthRatesVb.setFixedAmount04(rs.getString("FIXED_AMOUNT_04"));
				budgetGrowthRatesVb.setFixedAmount05(rs.getString("FIXED_AMOUNT_05"));
				budgetGrowthRatesVb.setFixedAmount06(rs.getString("FIXED_AMOUNT_06"));
				budgetGrowthRatesVb.setFixedAmount07(rs.getString("FIXED_AMOUNT_07"));
				budgetGrowthRatesVb.setFixedAmount08(rs.getString("FIXED_AMOUNT_08"));
				budgetGrowthRatesVb.setFixedAmount09(rs.getString("FIXED_AMOUNT_09"));
				budgetGrowthRatesVb.setFixedAmount10(rs.getString("FIXED_AMOUNT_10"));
				budgetGrowthRatesVb.setFixedAmount11(rs.getString("FIXED_AMOUNT_11"));
				budgetGrowthRatesVb.setFixedAmount12(rs.getString("FIXED_AMOUNT_12"));
				if(rs.getString("PY_DEC_BAL")!=null)
					budgetGrowthRatesVb.setPyDecBal(rs.getString("PY_DEC_BAL"));
				else
					budgetGrowthRatesVb.setPyDecBal("");
				budgetGrowthRatesVb.setBudgetRateStatusNt(rs.getInt("BUDGET_RATE_STATUS_NT"));
				budgetGrowthRatesVb.setBudgetRateStatus(rs.getInt("BUDGET_RATE_STATUS"));
				budgetGrowthRatesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				budgetGrowthRatesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				budgetGrowthRatesVb.setMaker(rs.getLong("MAKER"));
				budgetGrowthRatesVb.setVerifier(rs.getLong("VERIFIER"));
				budgetGrowthRatesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				budgetGrowthRatesVb.setDateCreation(rs.getString("DATE_CREATION"));
				budgetGrowthRatesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
			/*	budgetGrowthRatesVb.setpillars3At(rs.getInt("PILLARS3_AT"));
				if(rs.getString("PILLARS3") != null)
					budgetGrowthRatesVb.setpillars3(rs.getString("PILLARS3"));
			*/	
				return budgetGrowthRatesVb;
			}
		};
		return mapper;
	}
	public List<BudgetGrowthRatesVb> getQueryPopupResults(BudgetGrowthRatesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR, TAppr.DATA_SOURCE_AT, TAppr.DATA_SOURCE, TAppr.COUNTRY, " +
				"TAppr.LE_BOOK, TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC = TAppr.VISION_OUC) AS OUC_DESCRIPTION," +
				"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, " +
				"TAppr.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK AND ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER) AS AO_NAME, TAppr.CURRENCY, " +
				"TAppr.MRL_LINE, " +
				"(CASE WHEN TAPPR.BAL_TYPE = 1 THEN " +
				"(SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TAPPR.MRL_LINE AND SOURCE_BAL_TYPE = TAPPR.BAL_TYPE  AND SOURCE_TYPE = 0 AND MGT_LINE_LEVEL = 3) " +
				"ELSE (SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TAPPR.MRL_LINE AND SOURCE_BAL_TYPE = TAPPR.BAL_TYPE  AND SOURCE_TYPE = 0 AND MGT_LINE_LEVEL = 2) END) AS MGT_LINE," +
				"TAppr.PRODUCT, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT) AS PRODUCT_DESCRIPTION, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, " +
				"trim(to_char(TAppr.GROWTH_RATE_01,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_01, trim(to_char(TAppr.GROWTH_RATE_02,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_02, " +
				"trim(to_char(TAppr.GROWTH_RATE_03,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_03, trim(to_char(TAppr.GROWTH_RATE_04,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_04, " +
				"trim(to_char(TAppr.GROWTH_RATE_05,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_05, trim(to_char(TAppr.GROWTH_RATE_06,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_06, " +
				"trim(to_char(TAppr.GROWTH_RATE_07,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_07, trim(to_char(TAppr.GROWTH_RATE_08,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_08, " +
				"trim(to_char(TAppr.GROWTH_RATE_09,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_09, trim(to_char(TAppr.GROWTH_RATE_10,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_10, " +
				"trim(to_char(TAppr.GROWTH_RATE_11,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_11, trim(to_char(TAppr.GROWTH_RATE_12,'9,999,999,999,999,990.9999999')) as GROWTH_RATE_12, " +
				"trim(to_char(TAppr.PROFIT_RATE_01,'999,999,999,999,999,990.99999')) as PROFIT_RATE_01, trim(to_char(TAppr.PROFIT_RATE_02,'999,999,999,999,999,990.99999')) as PROFIT_RATE_02, " +
				"trim(to_char(TAppr.PROFIT_RATE_03,'999,999,999,999,999,990.99999')) as PROFIT_RATE_03,trim(to_char(TAppr.PROFIT_RATE_04,'999,999,999,999,999,990.99999')) as PROFIT_RATE_04, " +
				"trim(to_char(TAppr.PROFIT_RATE_05,'999,999,999,999,999,990.99999')) as PROFIT_RATE_05, trim(to_char(TAppr.PROFIT_RATE_06,'999,999,999,999,999,990.99999')) as PROFIT_RATE_06, " +
				"trim(to_char(TAppr.PROFIT_RATE_07,'999,999,999,999,999,990.99999')) as PROFIT_RATE_07, trim(to_char(TAppr.PROFIT_RATE_08,'999,999,999,999,999,990.99999')) as PROFIT_RATE_08, " +
				"trim(to_char(TAppr.PROFIT_RATE_09,'999,999,999,999,999,990.99999')) as PROFIT_RATE_09, trim(to_char(TAppr.PROFIT_RATE_10,'999,999,999,999,999,990.99999')) as PROFIT_RATE_10, " +
				"trim(to_char(TAppr.PROFIT_RATE_11,'999,999,999,999,999,990.99999')) as PROFIT_RATE_11, trim(to_char(TAppr.PROFIT_RATE_12,'999,999,999,999,999,990.99999')) as PROFIT_RATE_12, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_01,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_01, trim(to_char(TAppr.ACCOUNT_FEES_02,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_02, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_03,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_03,trim(to_char(TAppr.ACCOUNT_FEES_04,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_04, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_05,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_05, trim(to_char(TAppr.ACCOUNT_FEES_06,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_06, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_07,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_07, trim(to_char(TAppr.ACCOUNT_FEES_08,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_08, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_09,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_09, trim(to_char(TAppr.ACCOUNT_FEES_10,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_10, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_11,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_11, trim(to_char(TAppr.ACCOUNT_FEES_12,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_12, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_01,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_01, trim(to_char(TAppr.FIXED_AMOUNT_02,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_02, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_03,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_03,trim(to_char(TAppr.FIXED_AMOUNT_04,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_04, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_05,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_05, trim(to_char(TAppr.FIXED_AMOUNT_06,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_06, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_07,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_07, trim(to_char(TAppr.FIXED_AMOUNT_08,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_08, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_09,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_09, trim(to_char(TAppr.FIXED_AMOUNT_10,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_10, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_11,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_11, trim(to_char(TAppr.FIXED_AMOUNT_12,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_12, " +
				"trim(to_char(TAppr.PY_DEC_BAL,'999,999,999,999,999,990.99999')) as PY_DEC_BAL, TAppr.BUDGET_RATE_STATUS_NT, TAppr.BUDGET_RATE_STATUS, " +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED," +
				//"To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TAppr.INTERNAL_STATUS, TAppr.PILLARS3_AT, TAppr.PILLARS3 " +
				"To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From BUDGET_GROWTH_RATE_NEW TAppr  ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From BUDGET_GROWTH_RATE_NEW_PEND TPend Where TPend.YEAR = TAppr.YEAR " +
				"And TPend.DATA_SOURCE = TAppr.DATA_SOURCE And TPend.COUNTRY = TAppr.COUNTRY And TPend.LE_BOOK = TAppr.LE_BOOK " +
				"And TPend.VISION_OUC = TAppr.VISION_OUC " +
				"And TPend.MRL_LINE = TAppr.MRL_LINE And TPend.BAL_TYPE = TAppr.BAL_TYPE)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR, TPend.DATA_SOURCE_AT, TPend.DATA_SOURCE, TPend.COUNTRY, " +
				"TPend.LE_BOOK, TPend.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC = TPend.VISION_OUC) AS OUC_DESCRIPTION," +
				"TPend.VISION_SBU_AT, TPend.VISION_SBU," +
				"TPend.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK AND ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER) AS AO_NAME, TPend.CURRENCY, " +
				"TPend.MRL_LINE, " +
				"(CASE WHEN TPend.BAL_TYPE = 1 THEN " +
				"(SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TPend.MRL_LINE AND SOURCE_BAL_TYPE = TPend.BAL_TYPE  AND SOURCE_TYPE = 0 AND MGT_LINE_LEVEL = 3) " +
				"ELSE (SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TPend.MRL_LINE AND SOURCE_BAL_TYPE = TPend.BAL_TYPE  AND SOURCE_TYPE = 0 AND MGT_LINE_LEVEL = 2) END) AS MGT_LINE," +
				"TPend.PRODUCT, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT) AS PRODUCT_DESCRIPTION, TPend.BAL_TYPE_NT, TPend.BAL_TYPE, " +
				"trim(to_char(TPend.GROWTH_RATE_01,'999,999,999,999,999,990.99999')) as GROWTH_RATE_01, trim(to_char(TPend.GROWTH_RATE_02,'999,999,999,999,999,990.99999')) as GROWTH_RATE_02, " +
				"trim(to_char(TPend.GROWTH_RATE_03,'999,999,999,999,999,990.99999')) as GROWTH_RATE_03,trim(to_char(TPend.GROWTH_RATE_04,'999,999,999,999,999,990.99999')) as GROWTH_RATE_04, " +
				"trim(to_char(TPend.GROWTH_RATE_05,'999,999,999,999,999,990.99999')) as GROWTH_RATE_05, trim(to_char(TPend.GROWTH_RATE_06,'999,999,999,999,999,990.99999')) as GROWTH_RATE_06, " +
				"trim(to_char(TPend.GROWTH_RATE_07,'999,999,999,999,999,990.99999')) as GROWTH_RATE_07, trim(to_char(TPend.GROWTH_RATE_08,'999,999,999,999,999,990.99999')) as GROWTH_RATE_08, " +
				"trim(to_char(TPend.GROWTH_RATE_09,'999,999,999,999,999,990.99999')) as GROWTH_RATE_09, trim(to_char(TPend.GROWTH_RATE_10,'999,999,999,999,999,990.99999')) as GROWTH_RATE_10, " +
				"trim(to_char(TPend.GROWTH_RATE_11,'999,999,999,999,999,990.99999')) as GROWTH_RATE_11, trim(to_char(TPend.GROWTH_RATE_12,'999,999,999,999,999,990.99999')) as GROWTH_RATE_12, " +
				"trim(to_char(TPend.PROFIT_RATE_01,'999,999,999,999,999,990.99999')) as PROFIT_RATE_01, trim(to_char(TPend.PROFIT_RATE_02,'999,999,999,999,999,990.99999')) as PROFIT_RATE_02, " +
				"trim(to_char(TPend.PROFIT_RATE_03,'999,999,999,999,999,990.99999')) as PROFIT_RATE_03,trim(to_char(TPend.PROFIT_RATE_04,'999,999,999,999,999,990.99999')) as PROFIT_RATE_04, " +
				"trim(to_char(TPend.PROFIT_RATE_05,'999,999,999,999,999,990.99999')) as PROFIT_RATE_05, trim(to_char(TPend.PROFIT_RATE_06,'999,999,999,999,999,990.99999')) as PROFIT_RATE_06, " +
				"trim(to_char(TPend.PROFIT_RATE_07,'999,999,999,999,999,990.99999')) as PROFIT_RATE_07, trim(to_char(TPend.PROFIT_RATE_08,'999,999,999,999,999,990.99999')) as PROFIT_RATE_08, " +
				"trim(to_char(TPend.PROFIT_RATE_09,'999,999,999,999,999,990.99999')) as PROFIT_RATE_09, trim(to_char(TPend.PROFIT_RATE_10,'999,999,999,999,999,990.99999')) as PROFIT_RATE_10, " +
				"trim(to_char(TPend.PROFIT_RATE_11,'999,999,999,999,999,990.99999')) as PROFIT_RATE_11, trim(to_char(TPend.PROFIT_RATE_12,'999,999,999,999,999,990.99999')) as PROFIT_RATE_12, " +
				"trim(to_char(TPend.ACCOUNT_FEES_01,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_01, trim(to_char(TPend.ACCOUNT_FEES_02,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_02, " +
				"trim(to_char(TPend.ACCOUNT_FEES_03,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_03,trim(to_char(TPend.ACCOUNT_FEES_04,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_04, " +
				"trim(to_char(TPend.ACCOUNT_FEES_05,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_05, trim(to_char(TPend.ACCOUNT_FEES_06,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_06, " +
				"trim(to_char(TPend.ACCOUNT_FEES_07,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_07, trim(to_char(TPend.ACCOUNT_FEES_08,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_08, " +
				"trim(to_char(TPend.ACCOUNT_FEES_09,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_09, trim(to_char(TPend.ACCOUNT_FEES_10,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_10, " +
				"trim(to_char(TPend.ACCOUNT_FEES_11,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_11, trim(to_char(TPend.ACCOUNT_FEES_12,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_12, " +
				"trim(to_char(TPend.FIXED_AMOUNT_01,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_01, trim(to_char(TPend.FIXED_AMOUNT_02,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_02, " +
				"trim(to_char(TPend.FIXED_AMOUNT_03,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_03,trim(to_char(TPend.FIXED_AMOUNT_04,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_04, " +
				"trim(to_char(TPend.FIXED_AMOUNT_05,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_05, trim(to_char(TPend.FIXED_AMOUNT_06,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_06, " +
				"trim(to_char(TPend.FIXED_AMOUNT_07,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_07, trim(to_char(TPend.FIXED_AMOUNT_08,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_08, " +
				"trim(to_char(TPend.FIXED_AMOUNT_09,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_09, trim(to_char(TPend.FIXED_AMOUNT_10,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_10, " +
				"trim(to_char(TPend.FIXED_AMOUNT_11,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_11, trim(to_char(TPend.FIXED_AMOUNT_12,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_12, " +
				"trim(to_char(TPend.PY_DEC_BAL,'999,999,999,999,999,990.99999')) as PY_DEC_BAL, TPend.BUDGET_RATE_STATUS_NT, TPend.BUDGET_RATE_STATUS, " +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED," +
				//"To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TPend.INTERNAL_STATUS, TPend.PILLARS3_AT, TPend.PILLARS3 " +
				"To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From BUDGET_GROWTH_RATE_NEW_PEND TPend ");
		try
		{
			
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getBudgetRateStatus() != -1){
				params.addElement(new Integer(dObj.getBudgetRateStatus()));
				CommonUtils.addToQuery("TAppr.BUDGET_RATE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUDGET_RATE_STATUS = ?", strBufPending);
			}

			//check if the column [VARIABLE] should be included in the query
			if (ValidationUtil.isValid(dObj.getYear())){
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource())){
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("TAppr.DATA_SOURCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DATA_SOURCE = ?", strBufPending);
			}
			//check if the column [VALUE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) = ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement(dObj.getVisionSbu().toUpperCase());
				CommonUtils.addToQuery("TAppr.VISION_SBU =  ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU =  ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_OFFICER LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.CURRENCY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement("%" + dObj.getMrlLine().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.MRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProduct()))
			{
				params.addElement("%" + dObj.getProduct().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.PRODUCT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT LIKE ?", strBufPending);
			}
			if(dObj.getBalType() != -1){
				params.addElement(new Integer(dObj.getBalType()));
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate01()))
			{
				params.addElement(dObj.getGrowthRate01());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_01 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_01 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate02()))
			{
				params.addElement(dObj.getGrowthRate02());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_02 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_02 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate03()))
			{
				params.addElement(dObj.getGrowthRate03());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_03 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_03 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate04()))
			{
				params.addElement(dObj.getGrowthRate04());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_04 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_04 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate05()))
			{
				params.addElement(dObj.getGrowthRate05());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_05 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_05 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate06()))
			{
				params.addElement(dObj.getGrowthRate06());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_06 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_06= ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate07()))
			{
				params.addElement(dObj.getGrowthRate07());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_07 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_07 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate08()))
			{
				params.addElement(dObj.getGrowthRate08());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_08 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_08 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate09()))
			{
				params.addElement(dObj.getGrowthRate09());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_09 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_09 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate10()))
			{
				params.addElement(dObj.getGrowthRate10());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_10 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_10 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate11()))
			{
				params.addElement(dObj.getGrowthRate11());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_11 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_11 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGrowthRate12()))
			{
				params.addElement(dObj.getGrowthRate12());
				CommonUtils.addToQuery("TAppr.GROWTH_RATE_12 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROWTH_RATE_12 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate01()))
			{
				params.addElement(dObj.getProfitRate01());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_01 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_01 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate02()))
			{
				params.addElement(dObj.getProfitRate02());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_02 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_02 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate03()))
			{
				params.addElement(dObj.getProfitRate03());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_03 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_03 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate04()))
			{
				params.addElement(dObj.getProfitRate04());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_04 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_04 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate05()))
			{
				params.addElement(dObj.getProfitRate05());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_05 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_05 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate06()))
			{
				params.addElement(dObj.getProfitRate06());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_06 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_06= ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate07()))
			{
				params.addElement(dObj.getProfitRate07());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_07 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_07 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate08()))
			{
				params.addElement(dObj.getProfitRate08());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_08 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_08 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate09()))
			{
				params.addElement(dObj.getProfitRate09());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_09 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_09 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate10()))
			{
				params.addElement(dObj.getProfitRate10());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_10 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_10 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate11()))
			{
				params.addElement(dObj.getProfitRate11());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_11 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_11 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfitRate12()))
			{
				params.addElement(dObj.getProfitRate12());
				CommonUtils.addToQuery("TAppr.PROFIT_RATE_12 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFIT_RATE_12 = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getAccountFees01()))
			{
				params.addElement(dObj.getAccountFees01());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_01 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_01 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees02()))
			{
				params.addElement(dObj.getAccountFees02());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_02 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_02 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees03()))
			{
				params.addElement(dObj.getAccountFees03());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_03 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_03 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees04()))
			{
				params.addElement(dObj.getAccountFees04());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_04 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_04 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees05()))
			{
				params.addElement(dObj.getAccountFees05());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_05 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_05 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees06()))
			{
				params.addElement(dObj.getAccountFees06());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_06 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_06= ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees07()))
			{
				params.addElement(dObj.getAccountFees07());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_07 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_07 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees08()))
			{
				params.addElement(dObj.getAccountFees08());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_08 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_08 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees09()))
			{
				params.addElement(dObj.getAccountFees09());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_09 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_09 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees10()))
			{
				params.addElement(dObj.getAccountFees10());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_10 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_10 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees11()))
			{
				params.addElement(dObj.getAccountFees11());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_11 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_11 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAccountFees12()))
			{
				params.addElement(dObj.getAccountFees12());
				CommonUtils.addToQuery("TAppr.ACCOUNT_FEES_12 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_FEES_12 = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getFixedAmount01()))
			{
				params.addElement(dObj.getFixedAmount01());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_01 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_01 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount02()))
			{
				params.addElement(dObj.getFixedAmount02());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_02 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_02 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount03()))
			{
				params.addElement(dObj.getFixedAmount03());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_03 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_03 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount04()))
			{
				params.addElement(dObj.getFixedAmount04());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_04 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_04 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount05()))
			{
				params.addElement(dObj.getFixedAmount05());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_05 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_05 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount06()))
			{
				params.addElement(dObj.getFixedAmount06());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_06 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_06= ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount07()))
			{
				params.addElement(dObj.getFixedAmount07());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_07 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_07 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount08()))
			{
				params.addElement(dObj.getFixedAmount08());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_08 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_08 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount09()))
			{
				params.addElement(dObj.getFixedAmount09());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_09 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_09 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount10()))
			{
				params.addElement(dObj.getFixedAmount10());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_10 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_10 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount11()))
			{
				params.addElement(dObj.getFixedAmount11());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_11 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_11 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFixedAmount12()))
			{
				params.addElement(dObj.getFixedAmount12());
				CommonUtils.addToQuery("TAppr.FIXED_AMOUNT_12 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIXED_AMOUNT_12 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPyDecBal()))
			{
				params.addElement(dObj.getPyDecBal());
				CommonUtils.addToQuery("TAppr.PY_DEC_BAL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PY_DEC_BAL = ?", strBufPending);
			}
			/*if(ValidationUtil.isValid(dObj.getpillars3()) && !"-1".equalsIgnoreCase(dObj.getpillars3())){
				params.addElement(dObj.getpillars3());
				CommonUtils.addToQuery("TAppr.PILLARS3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PILLARS3 = ?", strBufPending);				
			}*/
			//check if the column [RECORD_INDICATOR] should be included in the query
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
			String orderBy=" Order By DATA_SOURCE, YEAR, COUNTRY, LE_BOOK, VISION_OUC, MRL_LINE, BAL_TYPE";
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
	public List<BudgetGrowthRatesVb> getQueryResults(BudgetGrowthRatesVb dObj, int intStatus){
		setServiceDefaults();
		List<BudgetGrowthRatesVb> collTemp = null;
		final int intKeyFieldsCount = 7;
		String strQueryAppr = new String("Select TAppr.YEAR, TAppr.DATA_SOURCE_AT, TAppr.DATA_SOURCE, TAppr.COUNTRY, " +
				"TAppr.LE_BOOK, TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC = TAppr.VISION_OUC) AS OUC_DESCRIPTION," +
				"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, " +
				"TAppr.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK AND ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER) AS AO_NAME, TAppr.CURRENCY, " +
				"TAppr.MRL_LINE, " +
				"(SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TAppr.MRL_LINE AND MGT_LINE_LEVEL = case when 1 = TAppr.BAL_TYPE then 3 else 2 end AND SOURCE_BAL_TYPE = TAppr.BAL_TYPE  AND SOURCE_TYPE = 0 AND ROWNUM<=1) AS MGT_LINE," +
				"TAppr.PRODUCT, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT) AS PRODUCT_DESCRIPTION, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, " +
				"trim(to_char(TAppr.GROWTH_RATE_01,'999,999,999,999,999,990.99999')) as GROWTH_RATE_01, trim(to_char(TAppr.GROWTH_RATE_02,'999,999,999,999,999,990.99999')) as GROWTH_RATE_02, " +
				"trim(to_char(TAppr.GROWTH_RATE_03,'999,999,999,999,999,990.99999')) as GROWTH_RATE_03,trim(to_char(TAppr.GROWTH_RATE_04,'999,999,999,999,999,990.99999')) as GROWTH_RATE_04, " +
				"trim(to_char(TAppr.GROWTH_RATE_05,'999,999,999,999,999,990.99999')) as GROWTH_RATE_05, trim(to_char(TAppr.GROWTH_RATE_06,'999,999,999,999,999,990.99999')) as GROWTH_RATE_06, " +
				"trim(to_char(TAppr.GROWTH_RATE_07,'999,999,999,999,999,990.99999')) as GROWTH_RATE_07, trim(to_char(TAppr.GROWTH_RATE_08,'999,999,999,999,999,990.99999')) as GROWTH_RATE_08, " +
				"trim(to_char(TAppr.GROWTH_RATE_09,'999,999,999,999,999,990.99999')) as GROWTH_RATE_09, trim(to_char(TAppr.GROWTH_RATE_10,'999,999,999,999,999,990.99999')) as GROWTH_RATE_10, " +
				"trim(to_char(TAppr.GROWTH_RATE_11,'999,999,999,999,999,990.99999')) as GROWTH_RATE_11, trim(to_char(TAppr.GROWTH_RATE_12,'999,999,999,999,999,990.99999')) as GROWTH_RATE_12, " +
				"trim(to_char(TAppr.PROFIT_RATE_01,'999,999,999,999,999,990.99999')) as PROFIT_RATE_01, trim(to_char(TAppr.PROFIT_RATE_02,'999,999,999,999,999,990.99999')) as PROFIT_RATE_02, " +
				"trim(to_char(TAppr.PROFIT_RATE_03,'999,999,999,999,999,990.99999')) as PROFIT_RATE_03,trim(to_char(TAppr.PROFIT_RATE_04,'999,999,999,999,999,990.99999')) as PROFIT_RATE_04, " +
				"trim(to_char(TAppr.PROFIT_RATE_05,'999,999,999,999,999,990.99999')) as PROFIT_RATE_05, trim(to_char(TAppr.PROFIT_RATE_06,'999,999,999,999,999,990.99999')) as PROFIT_RATE_06, " +
				"trim(to_char(TAppr.PROFIT_RATE_07,'999,999,999,999,999,990.99999')) as PROFIT_RATE_07, trim(to_char(TAppr.PROFIT_RATE_08,'999,999,999,999,999,990.99999')) as PROFIT_RATE_08, " +
				"trim(to_char(TAppr.PROFIT_RATE_09,'999,999,999,999,999,990.99999')) as PROFIT_RATE_09, trim(to_char(TAppr.PROFIT_RATE_10,'999,999,999,999,999,990.99999')) as PROFIT_RATE_10, " +
				"trim(to_char(TAppr.PROFIT_RATE_11,'999,999,999,999,999,990.99999')) as PROFIT_RATE_11, trim(to_char(TAppr.PROFIT_RATE_12,'999,999,999,999,999,990.99999')) as PROFIT_RATE_12, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_01,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_01, trim(to_char(TAppr.ACCOUNT_FEES_02,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_02, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_03,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_03,trim(to_char(TAppr.ACCOUNT_FEES_04,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_04, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_05,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_05, trim(to_char(TAppr.ACCOUNT_FEES_06,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_06, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_07,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_07, trim(to_char(TAppr.ACCOUNT_FEES_08,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_08, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_09,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_09, trim(to_char(TAppr.ACCOUNT_FEES_10,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_10, " +
				"trim(to_char(TAppr.ACCOUNT_FEES_11,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_11, trim(to_char(TAppr.ACCOUNT_FEES_12,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_12, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_01,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_01, trim(to_char(TAppr.FIXED_AMOUNT_02,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_02, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_03,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_03,trim(to_char(TAppr.FIXED_AMOUNT_04,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_04, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_05,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_05, trim(to_char(TAppr.FIXED_AMOUNT_06,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_06, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_07,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_07, trim(to_char(TAppr.FIXED_AMOUNT_08,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_08, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_09,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_09, trim(to_char(TAppr.FIXED_AMOUNT_10,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_10, " +
				"trim(to_char(TAppr.FIXED_AMOUNT_11,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_11, trim(to_char(TAppr.FIXED_AMOUNT_12,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_12, " +
				"trim(to_char(TAppr.PY_DEC_BAL,'999,999,999,999,999,990.99999')) as PY_DEC_BAL, TAppr.BUDGET_RATE_STATUS_NT, TAppr.BUDGET_RATE_STATUS, " +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED," +
				//"To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TAppr.INTERNAL_STATUS, TAppr.PILLARS3_AT, TAppr.PILLARS3 " +
				"To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From BUDGET_GROWTH_RATE_NEW TAppr " + 
				"Where TAppr.YEAR = ? AND TAppr.DATA_SOURCE = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.VISION_OUC = ? " +
				"AND TAppr.MRL_LINE = ? AND " +
				"TAppr.BAL_TYPE = ?");
			String strQueryPend = new String("Select TPend.YEAR, TPend.DATA_SOURCE_AT, TPend.DATA_SOURCE, TPend.COUNTRY, " +
				"TPend.LE_BOOK, TPend.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC = TPend.VISION_OUC) AS OUC_DESCRIPTION," +
				"TPend.VISION_SBU_AT, TPend.VISION_SBU," +
				"TPend.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK AND ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER) AS AO_NAME, TPend.CURRENCY, " +
				"TPend.MRL_LINE, " +
				"(SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TPend.MRL_LINE AND MGT_LINE_LEVEL = case when 1 = TPend.BAL_TYPE then 3 else 2 end AND SOURCE_BAL_TYPE = TPend.BAL_TYPE  AND SOURCE_TYPE = 0 AND ROWNUM<=1) AS MGT_LINE, " +
				"TPend.PRODUCT, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT) AS PRODUCT_DESCRIPTION, TPend.BAL_TYPE_NT, TPend.BAL_TYPE, " +
				"trim(to_char(TPend.GROWTH_RATE_01,'999,999,999,999,999,990.99999')) as GROWTH_RATE_01, trim(to_char(TPend.GROWTH_RATE_02,'999,999,999,999,999,990.99999')) as GROWTH_RATE_02, " +
				"trim(to_char(TPend.GROWTH_RATE_03,'999,999,999,999,999,990.99999')) as GROWTH_RATE_03,trim(to_char(TPend.GROWTH_RATE_04,'999,999,999,999,999,990.99999')) as GROWTH_RATE_04, " +
				"trim(to_char(TPend.GROWTH_RATE_05,'999,999,999,999,999,990.99999')) as GROWTH_RATE_05, trim(to_char(TPend.GROWTH_RATE_06,'999,999,999,999,999,990.99999')) as GROWTH_RATE_06, " +
				"trim(to_char(TPend.GROWTH_RATE_07,'999,999,999,999,999,990.99999')) as GROWTH_RATE_07, trim(to_char(TPend.GROWTH_RATE_08,'999,999,999,999,999,990.99999')) as GROWTH_RATE_08, " +
				"trim(to_char(TPend.GROWTH_RATE_09,'999,999,999,999,999,990.99999')) as GROWTH_RATE_09, trim(to_char(TPend.GROWTH_RATE_10,'999,999,999,999,999,990.99999')) as GROWTH_RATE_10, " +
				"trim(to_char(TPend.GROWTH_RATE_11,'999,999,999,999,999,990.99999')) as GROWTH_RATE_11, trim(to_char(TPend.GROWTH_RATE_12,'999,999,999,999,999,990.99999')) as GROWTH_RATE_12, " +
				"trim(to_char(TPend.PROFIT_RATE_01,'999,999,999,999,999,990.99999')) as PROFIT_RATE_01, trim(to_char(TPend.PROFIT_RATE_02,'999,999,999,999,999,990.99999')) as PROFIT_RATE_02, " +
				"trim(to_char(TPend.PROFIT_RATE_03,'999,999,999,999,999,990.99999')) as PROFIT_RATE_03,trim(to_char(TPend.PROFIT_RATE_04,'999,999,999,999,999,990.99999')) as PROFIT_RATE_04, " +
				"trim(to_char(TPend.PROFIT_RATE_05,'999,999,999,999,999,990.99999')) as PROFIT_RATE_05, trim(to_char(TPend.PROFIT_RATE_06,'999,999,999,999,999,990.99999')) as PROFIT_RATE_06, " +
				"trim(to_char(TPend.PROFIT_RATE_07,'999,999,999,999,999,990.99999')) as PROFIT_RATE_07, trim(to_char(TPend.PROFIT_RATE_08,'999,999,999,999,999,990.99999')) as PROFIT_RATE_08, " +
				"trim(to_char(TPend.PROFIT_RATE_09,'999,999,999,999,999,990.99999')) as PROFIT_RATE_09, trim(to_char(TPend.PROFIT_RATE_10,'999,999,999,999,999,990.99999')) as PROFIT_RATE_10, " +
				"trim(to_char(TPend.PROFIT_RATE_11,'999,999,999,999,999,990.99999')) as PROFIT_RATE_11, trim(to_char(TPend.PROFIT_RATE_12,'999,999,999,999,999,990.99999')) as PROFIT_RATE_12, " +
				"trim(to_char(TPend.ACCOUNT_FEES_01,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_01, trim(to_char(TPend.ACCOUNT_FEES_02,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_02, " +
				"trim(to_char(TPend.ACCOUNT_FEES_03,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_03,trim(to_char(TPend.ACCOUNT_FEES_04,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_04, " +
				"trim(to_char(TPend.ACCOUNT_FEES_05,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_05, trim(to_char(TPend.ACCOUNT_FEES_06,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_06, " +
				"trim(to_char(TPend.ACCOUNT_FEES_07,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_07, trim(to_char(TPend.ACCOUNT_FEES_08,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_08, " +
				"trim(to_char(TPend.ACCOUNT_FEES_09,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_09, trim(to_char(TPend.ACCOUNT_FEES_10,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_10, " +
				"trim(to_char(TPend.ACCOUNT_FEES_11,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_11, trim(to_char(TPend.ACCOUNT_FEES_12,'999,999,999,999,999,990.99999')) as ACCOUNT_FEES_12, " +
				"trim(to_char(TPend.FIXED_AMOUNT_01,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_01, trim(to_char(TPend.FIXED_AMOUNT_02,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_02, " +
				"trim(to_char(TPend.FIXED_AMOUNT_03,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_03,trim(to_char(TPend.FIXED_AMOUNT_04,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_04, " +
				"trim(to_char(TPend.FIXED_AMOUNT_05,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_05, trim(to_char(TPend.FIXED_AMOUNT_06,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_06, " +
				"trim(to_char(TPend.FIXED_AMOUNT_07,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_07, trim(to_char(TPend.FIXED_AMOUNT_08,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_08, " +
				"trim(to_char(TPend.FIXED_AMOUNT_09,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_09, trim(to_char(TPend.FIXED_AMOUNT_10,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_10, " +
				"trim(to_char(TPend.FIXED_AMOUNT_11,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_11, trim(to_char(TPend.FIXED_AMOUNT_12,'999,999,999,999,999,990.99999')) as FIXED_AMOUNT_12, " +
				"trim(to_char(TPend.PY_DEC_BAL,'999,999,999,999,999,990.99999')) as PY_DEC_BAL, TPend.BUDGET_RATE_STATUS_NT, TPend.BUDGET_RATE_STATUS, " +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED," +
				//"To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TPend.INTERNAL_STATUS, TPend.PILLARS3_AT, TPend.PILLARS3 " +
				"To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TPend.INTERNAL_STATUS " +
				" From BUDGET_GROWTH_RATE_NEW_PEND TPend " + 
				"Where TPend.YEAR = ? AND TPend.DATA_SOURCE = ? AND TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.VISION_OUC = ? " +
				"AND TPend.MRL_LINE = ? AND " +
				"TPend.BAL_TYPE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getYear());
		objParams[1] = new String(dObj.getDataSource());
		objParams[2] = new String(dObj.getCountry());
		objParams[3] = new String(dObj.getLeBook());
		objParams[4] = new String(dObj.getVisionOuc());
		objParams[5] = new String(dObj.getMrlLine());
		objParams[6] = dObj.getBalType();

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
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
	public List<BudgetGrowthRatesVb> getQueryResultsReview(BudgetGrowthRatesVb dObj, int intStatus){
		setServiceDefaults();
		List<BudgetGrowthRatesVb> collTemp = null;
		final int intKeyFieldsCount = 7;
		String strQueryAppr = new String("Select TAppr.YEAR, TAppr.DATA_SOURCE_AT, TAppr.DATA_SOURCE, TAppr.COUNTRY, " +
				"TAppr.LE_BOOK, TAppr.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC = TAppr.VISION_OUC) AS OUC_DESCRIPTION," +
				"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, " +
				"TAppr.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK AND ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER) AS AO_NAME, TAppr.CURRENCY, " +
				"TAppr.MRL_LINE, " +
				"(SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TAppr.MRL_LINE AND MGT_LINE_LEVEL = case when 1 = TAppr.BAL_TYPE then 3 else 1 end AND SOURCE_BAL_TYPE = TAppr.BAL_TYPE  AND SOURCE_TYPE = 0 AND ROWNUM<=1) AS MGT_LINE," +
				"TAppr.PRODUCT, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TAppr.PRODUCT) AS PRODUCT_DESCRIPTION, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, " +
				"TAppr.GROWTH_RATE_01 as GROWTH_RATE_01, TAppr.GROWTH_RATE_02 as GROWTH_RATE_02, " +
				"TAppr.GROWTH_RATE_03 as GROWTH_RATE_03,TAppr.GROWTH_RATE_04 as GROWTH_RATE_04, " +
				"TAppr.GROWTH_RATE_05 as GROWTH_RATE_05, TAppr.GROWTH_RATE_06 as GROWTH_RATE_06, " +
				"TAppr.GROWTH_RATE_07 as GROWTH_RATE_07, TAppr.GROWTH_RATE_08 as GROWTH_RATE_08, " +
				"TAppr.GROWTH_RATE_09 as GROWTH_RATE_09, TAppr.GROWTH_RATE_10 as GROWTH_RATE_10, " +
				"TAppr.GROWTH_RATE_11 as GROWTH_RATE_11, TAppr.GROWTH_RATE_12 as GROWTH_RATE_12, " +
				"TAppr.PROFIT_RATE_01 as PROFIT_RATE_01, TAppr.PROFIT_RATE_02 as PROFIT_RATE_02, " +
				"TAppr.PROFIT_RATE_03 as PROFIT_RATE_03,TAppr.PROFIT_RATE_04 as PROFIT_RATE_04, " +
				"TAppr.PROFIT_RATE_05 as PROFIT_RATE_05, TAppr.PROFIT_RATE_06 as PROFIT_RATE_06, " +
				"TAppr.PROFIT_RATE_07 as PROFIT_RATE_07, TAppr.PROFIT_RATE_08 as PROFIT_RATE_08, " +
				"TAppr.PROFIT_RATE_09 as PROFIT_RATE_09, TAppr.PROFIT_RATE_10 as PROFIT_RATE_10, " +
				"TAppr.PROFIT_RATE_11 as PROFIT_RATE_11, TAppr.PROFIT_RATE_12 as PROFIT_RATE_12, " +
				"TAppr.ACCOUNT_FEES_01 as ACCOUNT_FEES_01, TAppr.ACCOUNT_FEES_02 as ACCOUNT_FEES_02, " +
				"TAppr.ACCOUNT_FEES_03 as ACCOUNT_FEES_03,TAppr.ACCOUNT_FEES_04 as ACCOUNT_FEES_04, " +
				"TAppr.ACCOUNT_FEES_05 as ACCOUNT_FEES_05, TAppr.ACCOUNT_FEES_06 as ACCOUNT_FEES_06, " +
				"TAppr.ACCOUNT_FEES_07 as ACCOUNT_FEES_07, TAppr.ACCOUNT_FEES_08 as ACCOUNT_FEES_08, " +
				"TAppr.ACCOUNT_FEES_09 as ACCOUNT_FEES_09, TAppr.ACCOUNT_FEES_10 as ACCOUNT_FEES_10, " +
				"TAppr.ACCOUNT_FEES_11 as ACCOUNT_FEES_11, TAppr.ACCOUNT_FEES_12 as ACCOUNT_FEES_12, " +
				"TAppr.FIXED_AMOUNT_01 as FIXED_AMOUNT_01, TAppr.FIXED_AMOUNT_02 as FIXED_AMOUNT_02, " +
				"TAppr.FIXED_AMOUNT_03 as FIXED_AMOUNT_03,TAppr.FIXED_AMOUNT_04 as FIXED_AMOUNT_04, " +
				"TAppr.FIXED_AMOUNT_05 as FIXED_AMOUNT_05, TAppr.FIXED_AMOUNT_06 as FIXED_AMOUNT_06, " +
				"TAppr.FIXED_AMOUNT_07 as FIXED_AMOUNT_07, TAppr.FIXED_AMOUNT_08 as FIXED_AMOUNT_08, " +
				"TAppr.FIXED_AMOUNT_09 as FIXED_AMOUNT_09, TAppr.FIXED_AMOUNT_10 as FIXED_AMOUNT_10, " +
				"TAppr.FIXED_AMOUNT_11 as FIXED_AMOUNT_11, TAppr.FIXED_AMOUNT_12 as FIXED_AMOUNT_12, " +
				"TAppr.PY_DEC_BAL as PY_DEC_BAL, TAppr.BUDGET_RATE_STATUS_NT, TAppr.BUDGET_RATE_STATUS, " +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED," +
				//"To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TAppr.INTERNAL_STATUS, TAppr.PILLARS3_AT, TAppr.PILLARS3 " +
				"To_Char(TAppr.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From BUDGET_GROWTH_RATE_NEW TAppr " + 
				"Where TAppr.YEAR = ? AND TAppr.DATA_SOURCE = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.VISION_OUC = ? " +
				"AND TAppr.MRL_LINE = ? AND " +
				"TAppr.BAL_TYPE = ?");
			String strQueryPend = new String("Select TPend.YEAR, TPend.DATA_SOURCE_AT, TPend.DATA_SOURCE, TPend.COUNTRY, " +
				"TPend.LE_BOOK, TPend.VISION_OUC, (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC = TPend.VISION_OUC) AS OUC_DESCRIPTION," +
				"TPend.VISION_SBU_AT, TPend.VISION_SBU," +
				"TPend.ACCOUNT_OFFICER, (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK AND ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER) AS AO_NAME, TPend.CURRENCY, " +
				"TPend.MRL_LINE," +
				"(SELECT MGT_LINE FROM MGT_EXPANDED WHERE MRL_LINE = TPend.MRL_LINE AND MGT_LINE_LEVEL = case when 1 = TPend.BAL_TYPE then 3 else 2 end AND SOURCE_BAL_TYPE = TPend.BAL_TYPE  AND SOURCE_TYPE = 0 AND ROWNUM<=1) AS MGT_LINE, " +
				"TPend.PRODUCT, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE PRODUCT = TPend.PRODUCT) AS PRODUCT_DESCRIPTION, TPend.BAL_TYPE_NT, TPend.BAL_TYPE, " +
				"TPend.GROWTH_RATE_01 as GROWTH_RATE_01, TPend.GROWTH_RATE_02 as GROWTH_RATE_02, " +
				"TPend.GROWTH_RATE_03 as GROWTH_RATE_03,TPend.GROWTH_RATE_04 as GROWTH_RATE_04, " +
				"TPend.GROWTH_RATE_05 as GROWTH_RATE_05, TPend.GROWTH_RATE_06 as GROWTH_RATE_06, " +
				"TPend.GROWTH_RATE_07 as GROWTH_RATE_07, TPend.GROWTH_RATE_08 as GROWTH_RATE_08, " +
				"TPend.GROWTH_RATE_09 as GROWTH_RATE_09, TPend.GROWTH_RATE_10 as GROWTH_RATE_10, " +
				"TPend.GROWTH_RATE_11 as GROWTH_RATE_11, TPend.GROWTH_RATE_12 as GROWTH_RATE_12, " +
				"TPend.PROFIT_RATE_01 as PROFIT_RATE_01, TPend.PROFIT_RATE_02 as PROFIT_RATE_02, " +
				"TPend.PROFIT_RATE_03 as PROFIT_RATE_03,TPend.PROFIT_RATE_04 as PROFIT_RATE_04, " +
				"TPend.PROFIT_RATE_05 as PROFIT_RATE_05, TPend.PROFIT_RATE_06 as PROFIT_RATE_06, " +
				"TPend.PROFIT_RATE_07 as PROFIT_RATE_07, TPend.PROFIT_RATE_08 as PROFIT_RATE_08, " +
				"TPend.PROFIT_RATE_09 as PROFIT_RATE_09, TPend.PROFIT_RATE_10 as PROFIT_RATE_10, " +
				"TPend.PROFIT_RATE_11 as PROFIT_RATE_11, TPend.PROFIT_RATE_12 as PROFIT_RATE_12, " +
				"TPend.ACCOUNT_FEES_01 as ACCOUNT_FEES_01, TPend.ACCOUNT_FEES_02 as ACCOUNT_FEES_02, " +
				"TPend.ACCOUNT_FEES_03 as ACCOUNT_FEES_03,TPend.ACCOUNT_FEES_04 as ACCOUNT_FEES_04, " +
				"TPend.ACCOUNT_FEES_05 as ACCOUNT_FEES_05, TPend.ACCOUNT_FEES_06 as ACCOUNT_FEES_06, " +
				"TPend.ACCOUNT_FEES_07 as ACCOUNT_FEES_07, TPend.ACCOUNT_FEES_08 as ACCOUNT_FEES_08, " +
				"TPend.ACCOUNT_FEES_09 as ACCOUNT_FEES_09, TPend.ACCOUNT_FEES_10 as ACCOUNT_FEES_10, " +
				"TPend.ACCOUNT_FEES_11 as ACCOUNT_FEES_11, TPend.ACCOUNT_FEES_12 as ACCOUNT_FEES_12, " +
				"TPend.FIXED_AMOUNT_01 as FIXED_AMOUNT_01, TPend.FIXED_AMOUNT_02 as FIXED_AMOUNT_02, " +
				"TPend.FIXED_AMOUNT_03 as FIXED_AMOUNT_03,TPend.FIXED_AMOUNT_04 as FIXED_AMOUNT_04, " +
				"TPend.FIXED_AMOUNT_05 as FIXED_AMOUNT_05, TPend.FIXED_AMOUNT_06 as FIXED_AMOUNT_06, " +
				"TPend.FIXED_AMOUNT_07 as FIXED_AMOUNT_07, TPend.FIXED_AMOUNT_08 as FIXED_AMOUNT_08, " +
				"TPend.FIXED_AMOUNT_09 as FIXED_AMOUNT_09, TPend.FIXED_AMOUNT_10 as FIXED_AMOUNT_10, " +
				"TPend.FIXED_AMOUNT_11 as FIXED_AMOUNT_11, TPend.FIXED_AMOUNT_12 as FIXED_AMOUNT_12, " +
				"TPend.PY_DEC_BAL as PY_DEC_BAL, TPend.BUDGET_RATE_STATUS_NT, TPend.BUDGET_RATE_STATUS, " +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-YYYY HH24:MI:SS') DATE_LAST_MODIFIED," +
				//"To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TPend.INTERNAL_STATUS, TPend.PILLARS3_AT, TPend.PILLARS3 " +
				"To_Char(TPend.DATE_CREATION, 'DD-MM-YYYY HH24:MI:SS') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From BUDGET_GROWTH_RATE_NEW_PEND TPend " + 
				"Where TPend.YEAR = ? AND TPend.DATA_SOURCE = ? AND TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.VISION_OUC = ? " +
				"AND TPend.MRL_LINE = ? AND " +
				"TPend.BAL_TYPE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getYear());
		objParams[1] = new String(dObj.getDataSource());
		objParams[2] = new String(dObj.getCountry());
		objParams[3] = new String(dObj.getLeBook());
		objParams[4] = new String(dObj.getVisionOuc());
		objParams[5] = new String(dObj.getMrlLine());
		objParams[6] = dObj.getBalType();

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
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
			logger.error("Error: getQueryResultsReview Exception :   ");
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
	protected List<BudgetGrowthRatesVb> selectApprovedRecord(BudgetGrowthRatesVb vObject){
		return getQueryResultsReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<BudgetGrowthRatesVb> doSelectPendingRecord(BudgetGrowthRatesVb vObject){
		return getQueryResultsReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(BudgetGrowthRatesVb records){return records.getBudgetRateStatus();}
	@Override
	protected void setStatus(BudgetGrowthRatesVb vObject,int status){vObject.setBudgetRateStatus(status);}
	@Override
	protected int doInsertionAppr(BudgetGrowthRatesVb vObject){
		String query = "Insert Into BUDGET_GROWTH_RATE_NEW (YEAR, DATA_SOURCE_AT, DATA_SOURCE, COUNTRY, LE_BOOK, VISION_OUC, VISION_SBU_AT, " +
		"VISION_SBU, ACCOUNT_OFFICER, CURRENCY, MRL_LINE, PRODUCT, BAL_TYPE_NT,  " +
			"BAL_TYPE, GROWTH_RATE_01, GROWTH_RATE_02, GROWTH_RATE_03, GROWTH_RATE_04, GROWTH_RATE_05, GROWTH_RATE_06, GROWTH_RATE_07, " +
			"GROWTH_RATE_08, GROWTH_RATE_09, GROWTH_RATE_10, GROWTH_RATE_11, GROWTH_RATE_12, PROFIT_RATE_01, PROFIT_RATE_02, PROFIT_RATE_03, " +
			"PROFIT_RATE_04, PROFIT_RATE_05, PROFIT_RATE_06, PROFIT_RATE_07, PROFIT_RATE_08, PROFIT_RATE_09, PROFIT_RATE_10, PROFIT_RATE_11, " +
			"PROFIT_RATE_12, ACCOUNT_FEES_01, ACCOUNT_FEES_02, ACCOUNT_FEES_03, ACCOUNT_FEES_04, ACCOUNT_FEES_05, " + 
			"ACCOUNT_FEES_06, ACCOUNT_FEES_07, ACCOUNT_FEES_08, ACCOUNT_FEES_09, ACCOUNT_FEES_10, ACCOUNT_FEES_11, ACCOUNT_FEES_12, " +
			"FIXED_AMOUNT_01, FIXED_AMOUNT_02, FIXED_AMOUNT_03, FIXED_AMOUNT_04, FIXED_AMOUNT_05, FIXED_AMOUNT_06, FIXED_AMOUNT_07, " +
			"FIXED_AMOUNT_08, FIXED_AMOUNT_09, FIXED_AMOUNT_10, FIXED_AMOUNT_11,  " +
			"FIXED_AMOUNT_12, PY_DEC_BAL, BUDGET_RATE_STATUS_NT, BUDGET_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " +
			"MAKER, VERIFIER, INTERNAL_STATUS, "+
			//"DATE_LAST_MODIFIED, DATE_CREATION, PILLARS3_AT, PILLARS3) "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, " +
			"?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, Sysdate)";
			//"?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, Sysdate, ?, ?)";
		Object[] args = {vObject.getYear(),vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getVisionOuc(),vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getCurrency(),
			vObject.getMrlLine(), vObject.getProduct(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getGrowthRate01(), vObject.getGrowthRate02()
			, vObject.getGrowthRate03(), vObject.getGrowthRate04(), vObject.getGrowthRate05(), vObject.getGrowthRate06(), vObject.getGrowthRate07()
			, vObject.getGrowthRate08(), vObject.getGrowthRate09(), vObject.getGrowthRate10(), vObject.getGrowthRate11(), vObject.getGrowthRate12()
			, vObject.getProfitRate01(), vObject.getProfitRate02(), vObject.getProfitRate03(), vObject.getProfitRate04(), vObject.getProfitRate05()
			, vObject.getProfitRate06(), vObject.getProfitRate07(), vObject.getProfitRate08(), vObject.getProfitRate09(), vObject.getProfitRate10()
			, vObject.getProfitRate11(), vObject.getProfitRate12(), vObject.getAccountFees01(), vObject.getAccountFees02(), vObject.getAccountFees03()
			, vObject.getAccountFees04(), vObject.getAccountFees05(), vObject.getAccountFees06(), vObject.getAccountFees07(), vObject.getAccountFees08()
			, vObject.getAccountFees09(), vObject.getAccountFees10(), vObject.getAccountFees11(), vObject.getAccountFees12()
			, vObject.getFixedAmount01(), vObject.getFixedAmount02(), vObject.getFixedAmount03(), vObject.getFixedAmount04(), vObject.getFixedAmount05()
			, vObject.getFixedAmount06(), vObject.getFixedAmount07(), vObject.getFixedAmount08(), vObject.getFixedAmount09(), vObject.getFixedAmount10()
			, vObject.getFixedAmount11(), vObject.getFixedAmount12(), vObject.getPyDecBal(), vObject.getBudgetRateStatusNt(), vObject.getBudgetRateStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};
			//vObject.getVerifier(), vObject.getInternalStatus(), vObject.getpillars3At(), vObject.getpillars3()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(BudgetGrowthRatesVb vObject){
		String query = "Insert Into BUDGET_GROWTH_RATE_NEW_PEND (YEAR, DATA_SOURCE_AT, DATA_SOURCE, COUNTRY, LE_BOOK, VISION_OUC, VISION_SBU_AT, " +
				"VISION_SBU, ACCOUNT_OFFICER, CURRENCY, MRL_LINE, PRODUCT, BAL_TYPE_NT,  " +
			"BAL_TYPE, GROWTH_RATE_01, GROWTH_RATE_02, GROWTH_RATE_03, GROWTH_RATE_04, GROWTH_RATE_05, GROWTH_RATE_06, GROWTH_RATE_07, " +
			"GROWTH_RATE_08, GROWTH_RATE_09, GROWTH_RATE_10, GROWTH_RATE_11, GROWTH_RATE_12, PROFIT_RATE_01, PROFIT_RATE_02, PROFIT_RATE_03, " +
			"PROFIT_RATE_04, PROFIT_RATE_05, PROFIT_RATE_06, PROFIT_RATE_07, PROFIT_RATE_08, PROFIT_RATE_09, PROFIT_RATE_10, PROFIT_RATE_11, " +
			"PROFIT_RATE_12, ACCOUNT_FEES_01, ACCOUNT_FEES_02, ACCOUNT_FEES_03, ACCOUNT_FEES_04, ACCOUNT_FEES_05, " + 
			"ACCOUNT_FEES_06, ACCOUNT_FEES_07, ACCOUNT_FEES_08, ACCOUNT_FEES_09, ACCOUNT_FEES_10, ACCOUNT_FEES_11, ACCOUNT_FEES_12, " +
			"FIXED_AMOUNT_01, FIXED_AMOUNT_02, FIXED_AMOUNT_03, FIXED_AMOUNT_04, FIXED_AMOUNT_05, FIXED_AMOUNT_06, FIXED_AMOUNT_07, " +
			"FIXED_AMOUNT_08, FIXED_AMOUNT_09, FIXED_AMOUNT_10, FIXED_AMOUNT_11,  " +
			"FIXED_AMOUNT_12, PY_DEC_BAL, BUDGET_RATE_STATUS_NT, BUDGET_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " +
			"MAKER, VERIFIER, INTERNAL_STATUS, "+
			//"DATE_LAST_MODIFIED, DATE_CREATION, PILLARS3_AT, PILLARS3) "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, " +
			"?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, Sysdate)";
			//"?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, Sysdate, ?, ?)";
		Object[] args = {vObject.getYear(),vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getVisionOuc(),vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getCurrency(),
			vObject.getMrlLine(), vObject.getProduct(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getGrowthRate01(), vObject.getGrowthRate02()
			, vObject.getGrowthRate03(), vObject.getGrowthRate04(), vObject.getGrowthRate05(), vObject.getGrowthRate06(), vObject.getGrowthRate07()
			, vObject.getGrowthRate08(), vObject.getGrowthRate09(), vObject.getGrowthRate10(), vObject.getGrowthRate11(), vObject.getGrowthRate12()
			, vObject.getProfitRate01(), vObject.getProfitRate02(), vObject.getProfitRate03(), vObject.getProfitRate04(), vObject.getProfitRate05()
			, vObject.getProfitRate06(), vObject.getProfitRate07(), vObject.getProfitRate08(), vObject.getProfitRate09(), vObject.getProfitRate10()
			, vObject.getProfitRate11(), vObject.getProfitRate12(), vObject.getAccountFees01(), vObject.getAccountFees02(), vObject.getAccountFees03()
			, vObject.getAccountFees04(), vObject.getAccountFees05(), vObject.getAccountFees06(), vObject.getAccountFees07(), vObject.getAccountFees08()
			, vObject.getAccountFees09(), vObject.getAccountFees10(), vObject.getAccountFees11(), vObject.getAccountFees12()
			, vObject.getFixedAmount01(), vObject.getFixedAmount02(), vObject.getFixedAmount03(), vObject.getFixedAmount04(), vObject.getFixedAmount05()
			, vObject.getFixedAmount06(), vObject.getFixedAmount07(), vObject.getFixedAmount08(), vObject.getFixedAmount09(), vObject.getFixedAmount10()
			, vObject.getFixedAmount11(), vObject.getFixedAmount12(), vObject.getPyDecBal(), vObject.getBudgetRateStatusNt(), vObject.getBudgetRateStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};
			//vObject.getVerifier(), vObject.getInternalStatus(), vObject.getpillars3At(), vObject.getpillars3()};  
			
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(BudgetGrowthRatesVb vObject){
		String query = "Insert Into BUDGET_GROWTH_RATE_NEW_PEND (YEAR, DATA_SOURCE_AT, DATA_SOURCE, COUNTRY, LE_BOOK, VISION_OUC, VISION_SBU_AT, " +
				"VISION_SBU, ACCOUNT_OFFICER, CURRENCY, MRL_LINE, PRODUCT, BAL_TYPE_NT,  " +
			"BAL_TYPE, GROWTH_RATE_01, GROWTH_RATE_02, GROWTH_RATE_03, GROWTH_RATE_04, GROWTH_RATE_05, GROWTH_RATE_06, GROWTH_RATE_07, " +
			"GROWTH_RATE_08, GROWTH_RATE_09, GROWTH_RATE_10, GROWTH_RATE_11, GROWTH_RATE_12, PROFIT_RATE_01, PROFIT_RATE_02, PROFIT_RATE_03, " +
			"PROFIT_RATE_04, PROFIT_RATE_05, PROFIT_RATE_06, PROFIT_RATE_07, PROFIT_RATE_08, PROFIT_RATE_09, PROFIT_RATE_10, PROFIT_RATE_11, " +
			"PROFIT_RATE_12, ACCOUNT_FEES_01, ACCOUNT_FEES_02, ACCOUNT_FEES_03, ACCOUNT_FEES_04, ACCOUNT_FEES_05, " + 
			"ACCOUNT_FEES_06, ACCOUNT_FEES_07, ACCOUNT_FEES_08, ACCOUNT_FEES_09, ACCOUNT_FEES_10, ACCOUNT_FEES_11, ACCOUNT_FEES_12, " +
			"FIXED_AMOUNT_01, FIXED_AMOUNT_02, FIXED_AMOUNT_03, FIXED_AMOUNT_04, FIXED_AMOUNT_05, FIXED_AMOUNT_06, FIXED_AMOUNT_07, " +
			"FIXED_AMOUNT_08, FIXED_AMOUNT_09, FIXED_AMOUNT_10, FIXED_AMOUNT_11,  " +
			"FIXED_AMOUNT_12, PY_DEC_BAL, BUDGET_RATE_STATUS_NT, BUDGET_RATE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " +
			"MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			//"DATE_LAST_MODIFIED, DATE_CREATION, PILLARS3_AT, PILLARS3) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, " +
			"?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, To_Date(?, 'DD-MM-YYYY HH24:MI:SS'))";
			//"?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, To_Date(?, 'DD-MM-YYYY HH24:MI:SS'), ?, ?)";
		Object[] args = {vObject.getYear(),vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getVisionOuc(),vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getCurrency(),
				vObject.getMrlLine(), vObject.getProduct(), vObject.getBalTypeNt(), vObject.getBalType(), vObject.getGrowthRate01(), vObject.getGrowthRate02()
				, vObject.getGrowthRate03(), vObject.getGrowthRate04(), vObject.getGrowthRate05(), vObject.getGrowthRate06(), vObject.getGrowthRate07()
				, vObject.getGrowthRate08(), vObject.getGrowthRate09(), vObject.getGrowthRate10(), vObject.getGrowthRate11(), vObject.getGrowthRate12()
				, vObject.getProfitRate01(), vObject.getProfitRate02(), vObject.getProfitRate03(), vObject.getProfitRate04(), vObject.getProfitRate05()
				, vObject.getProfitRate06(), vObject.getProfitRate07(), vObject.getProfitRate08(), vObject.getProfitRate09(), vObject.getProfitRate10()
				, vObject.getProfitRate11(), vObject.getProfitRate12(), vObject.getAccountFees01(), vObject.getAccountFees02(), vObject.getAccountFees03()
				, vObject.getAccountFees04(), vObject.getAccountFees05(), vObject.getAccountFees06(), vObject.getAccountFees07(), vObject.getAccountFees08()
				, vObject.getAccountFees09(), vObject.getAccountFees10(), vObject.getAccountFees11(), vObject.getAccountFees12()
				, vObject.getFixedAmount01(), vObject.getFixedAmount02(), vObject.getFixedAmount03(), vObject.getFixedAmount04(), vObject.getFixedAmount05()
				, vObject.getFixedAmount06(), vObject.getFixedAmount07(), vObject.getFixedAmount08(), vObject.getFixedAmount09(), vObject.getFixedAmount10()
				, vObject.getFixedAmount11(), vObject.getFixedAmount12(), vObject.getPyDecBal(), vObject.getBudgetRateStatusNt(), vObject.getBudgetRateStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
				//vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(), vObject.getpillars3At(), vObject.getpillars3()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(BudgetGrowthRatesVb vObject){
		String query = "Update BUDGET_GROWTH_RATE_NEW Set DATA_SOURCE_AT = ?, VISION_SBU_AT = ?, VISION_SBU = ? , ACCOUNT_OFFICER = ? , " +
				"CURRENCY = ?, PRODUCT = ?, BAL_TYPE_NT = ?,  " +
			"GROWTH_RATE_01 = ?, GROWTH_RATE_02 = ?, GROWTH_RATE_03 = ?, GROWTH_RATE_04 = ?, GROWTH_RATE_05 = ?, GROWTH_RATE_06 = ?," +
			" GROWTH_RATE_07 = ?, " +
			"GROWTH_RATE_08 = ?, GROWTH_RATE_09 = ?, GROWTH_RATE_10 = ?, GROWTH_RATE_11 = ?, GROWTH_RATE_12 = ?, PROFIT_RATE_01 = ?, " +
			"PROFIT_RATE_02 = ?, PROFIT_RATE_03 = ?, " +
			"PROFIT_RATE_04 = ?, PROFIT_RATE_05 = ?, PROFIT_RATE_06 = ?, PROFIT_RATE_07 = ?, PROFIT_RATE_08 = ?, PROFIT_RATE_09 = ?, " +
			"PROFIT_RATE_10 = ?, PROFIT_RATE_11 = ?, " +
			"PROFIT_RATE_12 = ?, ACCOUNT_FEES_01 = ?, ACCOUNT_FEES_02 = ?, ACCOUNT_FEES_03 = ?, ACCOUNT_FEES_04 = ?, ACCOUNT_FEES_05 = ?, " + 
			"ACCOUNT_FEES_06 = ?, ACCOUNT_FEES_07 = ?, ACCOUNT_FEES_08 = ?, ACCOUNT_FEES_09 = ?, ACCOUNT_FEES_10 = ?, ACCOUNT_FEES_11 = ?, " +
			"ACCOUNT_FEES_12 = ?, " +
			"FIXED_AMOUNT_01 = ?, FIXED_AMOUNT_02 = ?, FIXED_AMOUNT_03 = ?, FIXED_AMOUNT_04 = ?, FIXED_AMOUNT_05 = ?, FIXED_AMOUNT_06 = ?, " +
			"FIXED_AMOUNT_07 = ?, " +
			"FIXED_AMOUNT_08 = ?, FIXED_AMOUNT_09 = ?, FIXED_AMOUNT_10 = ?, FIXED_AMOUNT_11 = ?,  " +
			"FIXED_AMOUNT_12 = ?, PY_DEC_BAL = ?, BUDGET_RATE_STATUS_NT = ?, BUDGET_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
			"RECORD_INDICATOR = ?, " +
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			//"DATE_LAST_MODIFIED = SysDate, PILLARS3_AT = ?, PILLARS3 = ? Where YEAR = ? AND DATA_SOURCE = ? AND COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND " +
			"DATE_LAST_MODIFIED = SysDate Where YEAR = ? AND DATA_SOURCE = ? AND COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND " +
			"MRL_LINE = ? AND BAL_TYPE = ?";
		
		Object[] args = {vObject.getDataSourceAt(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(),
				vObject.getCurrency(),
				vObject.getProduct(),
				vObject.getBalTypeNt(), vObject.getGrowthRate01(), vObject.getGrowthRate02()
				, vObject.getGrowthRate03(), vObject.getGrowthRate04(), vObject.getGrowthRate05(), vObject.getGrowthRate06(), vObject.getGrowthRate07()
				, vObject.getGrowthRate08(), vObject.getGrowthRate09(), vObject.getGrowthRate10(), vObject.getGrowthRate11(), vObject.getGrowthRate12()
				, vObject.getProfitRate01(), vObject.getProfitRate02(), vObject.getProfitRate03(), vObject.getProfitRate04(), vObject.getProfitRate05()
				, vObject.getProfitRate06(), vObject.getProfitRate07(), vObject.getProfitRate08(), vObject.getProfitRate09(), vObject.getProfitRate10()
				, vObject.getProfitRate11(), vObject.getProfitRate12(), vObject.getAccountFees01(), vObject.getAccountFees02(), vObject.getAccountFees03()
				, vObject.getAccountFees04(), vObject.getAccountFees05(), vObject.getAccountFees06(), vObject.getAccountFees07(), vObject.getAccountFees08()
				, vObject.getAccountFees09(), vObject.getAccountFees10(), vObject.getAccountFees11(), vObject.getAccountFees12()
				, vObject.getFixedAmount01(), vObject.getFixedAmount02(), vObject.getFixedAmount03(), vObject.getFixedAmount04(), vObject.getFixedAmount05()
				, vObject.getFixedAmount06(), vObject.getFixedAmount07(), vObject.getFixedAmount08(), vObject.getFixedAmount09(), vObject.getFixedAmount10()
				, vObject.getFixedAmount11(), vObject.getFixedAmount12(), vObject.getPyDecBal(), vObject.getBudgetRateStatusNt(), vObject.getBudgetRateStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getYear(),vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
				//vObject.getVerifier(), vObject.getInternalStatus(), vObject.getpillars3At(), vObject.getpillars3() ,vObject.getYear(),vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getVisionOuc(), vObject.getMrlLine(),  
				vObject.getBalType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(BudgetGrowthRatesVb vObject){
		String query = "Update BUDGET_GROWTH_RATE_NEW_PEND Set DATA_SOURCE_AT = ?, VISION_SBU_AT = ?, VISION_SBU = ? , ACCOUNT_OFFICER = ? , " +
			"CURRENCY = ?, PRODUCT = ?, BAL_TYPE_NT = ?,  " +
			"GROWTH_RATE_01 = ?, GROWTH_RATE_02 = ?, GROWTH_RATE_03 = ?, GROWTH_RATE_04 = ?, GROWTH_RATE_05 = ?, GROWTH_RATE_06 = ?," +
			" GROWTH_RATE_07 = ?, " +
			"GROWTH_RATE_08 = ?, GROWTH_RATE_09 = ?, GROWTH_RATE_10 = ?, GROWTH_RATE_11 = ?, GROWTH_RATE_12 = ?, PROFIT_RATE_01 = ?, " +
			"PROFIT_RATE_02 = ?, PROFIT_RATE_03 = ?, " +
			"PROFIT_RATE_04 = ?, PROFIT_RATE_05 = ?, PROFIT_RATE_06 = ?, PROFIT_RATE_07 = ?, PROFIT_RATE_08 = ?, PROFIT_RATE_09 = ?, " +
			"PROFIT_RATE_10 = ?, PROFIT_RATE_11 = ?, " +
			"PROFIT_RATE_12 = ?, ACCOUNT_FEES_01 = ?, ACCOUNT_FEES_02 = ?, ACCOUNT_FEES_03 = ?, ACCOUNT_FEES_04 = ?, ACCOUNT_FEES_05 = ?, " + 
			"ACCOUNT_FEES_06 = ?, ACCOUNT_FEES_07 = ?, ACCOUNT_FEES_08 = ?, ACCOUNT_FEES_09 = ?, ACCOUNT_FEES_10 = ?, ACCOUNT_FEES_11 = ?, " +
			"ACCOUNT_FEES_12 = ?, " +
			"FIXED_AMOUNT_01 = ?, FIXED_AMOUNT_02 = ?, FIXED_AMOUNT_03 = ?, FIXED_AMOUNT_04 = ?, FIXED_AMOUNT_05 = ?, FIXED_AMOUNT_06 = ?, " +
			"FIXED_AMOUNT_07 = ?, " +
			"FIXED_AMOUNT_08 = ?, FIXED_AMOUNT_09 = ?, FIXED_AMOUNT_10 = ?, FIXED_AMOUNT_11 = ?,  " +
			"FIXED_AMOUNT_12 = ?, PY_DEC_BAL = ?, BUDGET_RATE_STATUS_NT = ?, BUDGET_RATE_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
			"RECORD_INDICATOR = ?, " +
			"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = SysDate Where YEAR = ? AND DATA_SOURCE = ? AND COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND " +
			//"DATE_LAST_MODIFIED = SysDate, PILLARS3_AT= ? , PILLARS3 = ? Where YEAR = ? AND DATA_SOURCE = ? AND COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND " +
			"MRL_LINE = ? AND BAL_TYPE = ?";
		
		Object[] args = {vObject.getDataSourceAt(), vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(),
				vObject.getCurrency(),
				vObject.getProduct(),
				vObject.getBalTypeNt(), vObject.getGrowthRate01(), vObject.getGrowthRate02()
				, vObject.getGrowthRate03(), vObject.getGrowthRate04(), vObject.getGrowthRate05(), vObject.getGrowthRate06(), vObject.getGrowthRate07()
				, vObject.getGrowthRate08(), vObject.getGrowthRate09(), vObject.getGrowthRate10(), vObject.getGrowthRate11(), vObject.getGrowthRate12()
				, vObject.getProfitRate01(), vObject.getProfitRate02(), vObject.getProfitRate03(), vObject.getProfitRate04(), vObject.getProfitRate05()
				, vObject.getProfitRate06(), vObject.getProfitRate07(), vObject.getProfitRate08(), vObject.getProfitRate09(), vObject.getProfitRate10()
				, vObject.getProfitRate11(), vObject.getProfitRate12(), vObject.getAccountFees01(), vObject.getAccountFees02(), vObject.getAccountFees03()
				, vObject.getAccountFees04(), vObject.getAccountFees05(), vObject.getAccountFees06(), vObject.getAccountFees07(), vObject.getAccountFees08()
				, vObject.getAccountFees09(), vObject.getAccountFees10(), vObject.getAccountFees11(), vObject.getAccountFees12()
				, vObject.getFixedAmount01(), vObject.getFixedAmount02(), vObject.getFixedAmount03(), vObject.getFixedAmount04(), vObject.getFixedAmount05()
				, vObject.getFixedAmount06(), vObject.getFixedAmount07(), vObject.getFixedAmount08(), vObject.getFixedAmount09(), vObject.getFixedAmount10()
				, vObject.getFixedAmount11(), vObject.getFixedAmount12(), vObject.getPyDecBal(), vObject.getBudgetRateStatusNt(), vObject.getBudgetRateStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getYear(),vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
				//vObject.getVerifier(), vObject.getInternalStatus(), vObject.getpillars3At(), vObject.getpillars3(),vObject.getYear(),vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getVisionOuc(), vObject.getMrlLine(),  
				vObject.getBalType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(BudgetGrowthRatesVb vObject){
		String query = "Delete From BUDGET_GROWTH_RATE_NEW Where YEAR = ? AND DATA_SOURCE = ? AND COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND " +
			"MRL_LINE = ? AND BAL_TYPE = ?";
		Object[] args = {vObject.getYear(),vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
				vObject.getVisionOuc(),vObject.getMrlLine(), vObject.getBalType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(BudgetGrowthRatesVb vObject){
		String query = "Delete From BUDGET_GROWTH_RATE_NEW_PEND Where YEAR = ? AND DATA_SOURCE = ? AND COUNTRY = ? AND LE_BOOK = ? AND VISION_OUC = ? AND " +
		"MRL_LINE = ? AND BAL_TYPE = ?";
		Object[] args = {vObject.getYear(),vObject.getDataSource(), vObject.getCountry(), vObject.getLeBook(),
			vObject.getVisionOuc(),vObject.getMrlLine(), vObject.getBalType()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(BudgetGrowthRatesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + ",DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + ",COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",VISION_OUC:" + vObject.getVisionOuc();
			strErrMsg =  strErrMsg + ",MRL_LINE:" + vObject.getMrlLine();
			strErrMsg =  strErrMsg + ",BAL_TYPE:" + vObject.getBalType();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(BudgetGrowthRatesVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		
		if(vObject.getYear() != null)
			strAudit.append("YEAR"+auditDelimiterColVal+vObject.getYear().trim());
		else
			strAudit.append("YEAR"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		strAudit.append("DATA_SOURCE_AT"+auditDelimiterColVal+vObject.getDataSourceAt());
		strAudit.append(auditDelimiter);
		if(vObject.getDataSource() != null)
			strAudit.append("DATA_SOURCE"+auditDelimiterColVal+vObject.getDataSource().trim());
		else
			strAudit.append("DATA_SOURCE"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);

		if(vObject.getCountry() != null || vObject.getCountry() != "")
			strAudit.append("COUNTRY"+auditDelimiterColVal+vObject.getCountry().trim());
		else
			strAudit.append("COUNTRY"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(vObject.getLeBook() != null || vObject.getLeBook() != "")
			strAudit.append("LE_BOOK"+auditDelimiterColVal+vObject.getLeBook().trim());
		else
			strAudit.append("LE_BOOK"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(vObject.getVisionOuc() != null || vObject.getVisionOuc() != "")
			strAudit.append("VISION_OUC"+auditDelimiterColVal+vObject.getVisionOuc().trim());
		else
			strAudit.append("VISION_OUC"+auditDelimiterColVal+"NULL");
		strAudit.append("VISION_SBU_AT"+auditDelimiterColVal+vObject.getVisionSbuAt());
		strAudit.append(auditDelimiter);
		if(vObject.getVisionSbu() != null || vObject.getVisionSbu() != "")
			strAudit.append("VISION_SBU"+auditDelimiterColVal+vObject.getVisionSbu().trim());
		else
			strAudit.append("VISION_SBU"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(vObject.getAccountOfficer() != null || vObject.getAccountOfficer() != "")
			strAudit.append("ACCOUNT_OFFICER"+auditDelimiterColVal+vObject.getAccountOfficer().trim());
		else
			strAudit.append("ACCOUNT_OFFICER"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(vObject.getCurrency() != null || vObject.getCurrency() != "")
			strAudit.append("CURRENCY"+auditDelimiterColVal+vObject.getCurrency().trim());
		else
			strAudit.append("CURRENCY"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(vObject.getMrlLine() != null || vObject.getMrlLine() != "")
			strAudit.append("MRL_LINE"+auditDelimiterColVal+vObject.getMrlLine().trim());
		else
			strAudit.append("MRL_LINE"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(vObject.getProduct() != null || vObject.getProduct() != "")
			strAudit.append("PRODUCT"+auditDelimiterColVal+vObject.getProduct().trim());
		else
			strAudit.append("PRODUCT"+auditDelimiterColVal+"NULL");
		strAudit.append("BAL_TYPE_NT"+auditDelimiterColVal+vObject.getBalTypeNt());
		strAudit.append(auditDelimiter);
		strAudit.append("BAL_TYPE"+auditDelimiterColVal+vObject.getBalType());
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate01()))
			strAudit.append("GROWTH_RATE_01"+auditDelimiterColVal+vObject.getGrowthRate01().trim());
		else
			strAudit.append("GROWTH_RATE_01"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate02()))
			strAudit.append("GROWTH_RATE_02"+auditDelimiterColVal+vObject.getGrowthRate02().trim());
		else
			strAudit.append("GROWTH_RATE_02"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate03()))
			strAudit.append("GROWTH_RATE_03"+auditDelimiterColVal+vObject.getGrowthRate03().trim());
		else
			strAudit.append("GROWTH_RATE_03"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate04()))
			strAudit.append("GROWTH_RATE_04"+auditDelimiterColVal+vObject.getGrowthRate04().trim());
		else
			strAudit.append("GROWTH_RATE_04"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate05()))
			strAudit.append("GROWTH_RATE_05"+auditDelimiterColVal+vObject.getGrowthRate05().trim());
		else
			strAudit.append("GROWTH_RATE_05"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate06()))
			strAudit.append("GROWTH_RATE_06"+auditDelimiterColVal+vObject.getGrowthRate06().trim());
		else
			strAudit.append("GROWTH_RATE_06"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate07()))
			strAudit.append("GROWTH_RATE_07"+auditDelimiterColVal+vObject.getGrowthRate07().trim());
		else
			strAudit.append("GROWTH_RATE_07"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate08()))
			strAudit.append("GROWTH_RATE_08"+auditDelimiterColVal+vObject.getGrowthRate08().trim());
		else
			strAudit.append("GROWTH_RATE_08"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate09()))
			strAudit.append("GROWTH_RATE_09"+auditDelimiterColVal+vObject.getGrowthRate09().trim());
		else
			strAudit.append("GROWTH_RATE_09"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
	
		if(ValidationUtil.isValid(vObject.getGrowthRate10()))
			strAudit.append("GROWTH_RATE_10"+auditDelimiterColVal+vObject.getGrowthRate10().trim());
		else
			strAudit.append("GROWTH_RATE_10"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate11()))
			strAudit.append("GROWTH_RATE_11"+auditDelimiterColVal+vObject.getGrowthRate11().trim());
		else
			strAudit.append("GROWTH_RATE_11"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getGrowthRate12()))
			strAudit.append("GROWTH_RATE_12"+auditDelimiterColVal+vObject.getGrowthRate12().trim());
		else
			strAudit.append("GROWTH_RATE_12"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate01()))
			strAudit.append("PROFIT_RATE_01"+auditDelimiterColVal+vObject.getProfitRate01().trim());
		else
			strAudit.append("PROFIT_RATE_01"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate02()))
			strAudit.append("PROFIT_RATE_02"+auditDelimiterColVal+vObject.getProfitRate02().trim());
		else
			strAudit.append("PROFIT_RATE_02"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate03()))
			strAudit.append("PROFIT_RATE_03"+auditDelimiterColVal+vObject.getProfitRate03().trim());
		else
			strAudit.append("PROFIT_RATE_03"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate04()))
			strAudit.append("PROFIT_RATE_04"+auditDelimiterColVal+vObject.getProfitRate04().trim());
		else
			strAudit.append("PROFIT_RATE_04"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate05()))
			strAudit.append("PROFIT_RATE_05"+auditDelimiterColVal+vObject.getProfitRate05().trim());
		else
			strAudit.append("PROFIT_RATE_05"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate06()))
			strAudit.append("PROFIT_RATE_06"+auditDelimiterColVal+vObject.getProfitRate06().trim());
		else
			strAudit.append("PROFIT_RATE_06"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate07()))
			strAudit.append("PROFIT_RATE_07"+auditDelimiterColVal+vObject.getProfitRate07().trim());
		else
			strAudit.append("PROFIT_RATE_07"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate08()))
			strAudit.append("PROFIT_RATE_08"+auditDelimiterColVal+vObject.getProfitRate08().trim());
		else
			strAudit.append("PROFIT_RATE_08"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate09()))
			strAudit.append("PROFIT_RATE_09"+auditDelimiterColVal+vObject.getProfitRate09().trim());
		else
			strAudit.append("PROFIT_RATE_09"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate10()))
			strAudit.append("PROFIT_RATE_10"+auditDelimiterColVal+vObject.getProfitRate10().trim());
		else
			strAudit.append("PROFIT_RATE_10"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate11()))
			strAudit.append("PROFIT_RATE_11"+auditDelimiterColVal+vObject.getProfitRate11().trim());
		else
			strAudit.append("PROFIT_RATE_11"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getProfitRate12()))
			strAudit.append("PROFIT_RATE_12"+auditDelimiterColVal+vObject.getProfitRate12().trim());
		else
			strAudit.append("PROFIT_RATE_12"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees01()))
			strAudit.append("ACCOUNT_FEES_01"+auditDelimiterColVal+vObject.getAccountFees01().trim());
		else
			strAudit.append("ACCOUNT_FEES_01"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees02()))
			strAudit.append("ACCOUNT_FEES_02"+auditDelimiterColVal+vObject.getAccountFees02().trim());
		else
			strAudit.append("ACCOUNT_FEES_02"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees03()))
			strAudit.append("ACCOUNT_FEES_03"+auditDelimiterColVal+vObject.getAccountFees03().trim());
		else
			strAudit.append("ACCOUNT_FEES_03"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees04()))
			strAudit.append("ACCOUNT_FEES_04"+auditDelimiterColVal+vObject.getAccountFees04().trim());
		else
			strAudit.append("ACCOUNT_FEES_04"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees05()))
			strAudit.append("ACCOUNT_FEES_05"+auditDelimiterColVal+vObject.getAccountFees05().trim());
		else
			strAudit.append("ACCOUNT_FEES_05"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees06()))
			strAudit.append("ACCOUNT_FEES_06"+auditDelimiterColVal+vObject.getAccountFees06().trim());
		else
			strAudit.append("ACCOUNT_FEES_06"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees07()))
			strAudit.append("ACCOUNT_FEES_07"+auditDelimiterColVal+vObject.getAccountFees07().trim());
		else
			strAudit.append("ACCOUNT_FEES_07"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees08()))
			strAudit.append("ACCOUNT_FEES_08"+auditDelimiterColVal+vObject.getAccountFees08().trim());
		else
			strAudit.append("ACCOUNT_FEES_08"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees09()))
			strAudit.append("ACCOUNT_FEES_09"+auditDelimiterColVal+vObject.getAccountFees09().trim());
		else
			strAudit.append("ACCOUNT_FEES_09"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees10()))
			strAudit.append("ACCOUNT_FEES_10"+auditDelimiterColVal+vObject.getAccountFees10().trim());
		else
			strAudit.append("ACCOUNT_FEES_10"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees11()))
			strAudit.append("ACCOUNT_FEES_11"+auditDelimiterColVal+vObject.getAccountFees11().trim());
		else
			strAudit.append("ACCOUNT_FEES_11"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getAccountFees12()))
			strAudit.append("ACCOUNT_FEES_12"+auditDelimiterColVal+vObject.getAccountFees12().trim());
		else
			strAudit.append("ACCOUNT_FEES_12"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);		
		if(ValidationUtil.isValid(vObject.getFixedAmount01()))
			strAudit.append("FIXED_AMOUNT_01"+auditDelimiterColVal+vObject.getFixedAmount01().trim());
		else
			strAudit.append("FIXED_AMOUNT_01"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount02()))
			strAudit.append("FIXED_AMOUNT_02"+auditDelimiterColVal+vObject.getFixedAmount02().trim());
		else
			strAudit.append("FIXED_AMOUNT_02"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount03()))
			strAudit.append("FIXED_AMOUNT_03"+auditDelimiterColVal+vObject.getFixedAmount03().trim());
		else
			strAudit.append("FIXED_AMOUNT_03"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount04()))
			strAudit.append("FIXED_AMOUNT_04"+auditDelimiterColVal+vObject.getFixedAmount04().trim());
		else
			strAudit.append("FIXED_AMOUNT_04"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount05()))
			strAudit.append("FIXED_AMOUNT_05"+auditDelimiterColVal+vObject.getFixedAmount05().trim());
		else
			strAudit.append("FIXED_AMOUNT_05"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount06()))
			strAudit.append("FIXED_AMOUNT_06"+auditDelimiterColVal+vObject.getFixedAmount06().trim());
		else
			strAudit.append("FIXED_AMOUNT_06"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount07()))
			strAudit.append("FIXED_AMOUNT_07"+auditDelimiterColVal+vObject.getFixedAmount07().trim());
		else
			strAudit.append("FIXED_AMOUNT_07"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount08()))
			strAudit.append("FIXED_AMOUNT_08"+auditDelimiterColVal+vObject.getFixedAmount08().trim());
		else
			strAudit.append("FIXED_AMOUNT_08"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount09()))
			strAudit.append("FIXED_AMOUNT_09"+auditDelimiterColVal+vObject.getFixedAmount09().trim());
		else
			strAudit.append("FIXED_AMOUNT_09"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount10()))
			strAudit.append("FIXED_AMOUNT_10"+auditDelimiterColVal+vObject.getFixedAmount10().trim());
		else
			strAudit.append("FIXED_AMOUNT_10"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount11()))
			strAudit.append("FIXED_AMOUNT_11"+auditDelimiterColVal+vObject.getFixedAmount11().trim());
		else
			strAudit.append("FIXED_AMOUNT_11"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		if(ValidationUtil.isValid(vObject.getFixedAmount12()))
			strAudit.append("FIXED_AMOUNT_12"+auditDelimiterColVal+vObject.getFixedAmount12().trim());
		else
			strAudit.append("FIXED_AMOUNT_12"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		
		if(vObject.getPyDecBal() != null || vObject.getPyDecBal() != "")
			strAudit.append("PY_DEC_BAL"+auditDelimiterColVal+vObject.getPyDecBal().trim());
		else
			strAudit.append("PY_DEC_BAL"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);
		strAudit.append("BUDGET_RATE_STATUS_NT"+auditDelimiterColVal+vObject.getBudgetRateStatusNt());
		strAudit.append(auditDelimiter);
		strAudit.append("BUDGET_RATE_STATUS"+auditDelimiterColVal+vObject.getBudgetRateStatus());
		strAudit.append(auditDelimiter);
		strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
		strAudit.append(auditDelimiter);
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
		strAudit.append(auditDelimiter);
		strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
		strAudit.append(auditDelimiter);
		strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
		strAudit.append(auditDelimiter);
		strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
		strAudit.append(auditDelimiter);
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());
		else
			strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");
		strAudit.append(auditDelimiter);

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());
		else
			strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");
/*		strAudit.append(auditDelimiter);
		
		strAudit.append(vObject.getpillars3At());
		strAudit.append(auditDelimiter);
		
		if(vObject.getpillars3() != null && !vObject.getpillars3().equalsIgnoreCase(""))
			strAudit.append(vObject.getpillars3().trim());
		else
			strAudit.append("NULL");
		strAudit.append(auditDelimiter);	*/	
		
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "BudgetGrowthRates";
		serviceDesc = "Budget Growth Rates";
		tableName = "BUDGET_GROWTH_RATE_NEW";
		childTableName = "BUDGET_GROWTH_RATE_NEW";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public String getMrlLineByMgtLine(BudgetGrowthRatesVb budgetGrowthRatesVb){
		int mgtLineLevel = 0;
		int sourceBalType = 0;
		List<BudgetGrowthRatesVb> collTemp = null;
		String sql = "";
		String mgtLines = "G031020,G031030,G031040,G031050,G031060,G031070,G031080,G032010,G032020,G032030,G032040,G031110,G031120,G022180,G032060";
		if(budgetGrowthRatesVb.getBalType() == 1){
			mgtLineLevel = 3;
			sourceBalType = 1;
		}else if(budgetGrowthRatesVb.getBalType() == 3){
			mgtLineLevel = 2;
			sourceBalType = 3;
		}
		if(mgtLines.indexOf(budgetGrowthRatesVb.getMgtLine())>=0){
			if("KES".equalsIgnoreCase(budgetGrowthRatesVb.getCurrency())){
				sql ="SELECT T1.MRL_LINE FROM MGT_EXPANDED T1, MRL_LINES T2 WHERE MGT_LINE = '"+budgetGrowthRatesVb.getMgtLine()+"' " +
						"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+"  AND T1.SOURCE_TYPE = 0 " +
						"AND SOURCE_MRL_LINE = T2.MRL_LINE AND MRL_ATTRIBUTE_04 = 'M4'||SUBSTR(T2.MRL_ATTRIBUTE_04,3,6)";		
			}else{
				sql ="SELECT T1.MRL_LINE FROM MGT_EXPANDED T1, MRL_LINES T2 WHERE MGT_LINE = '"+budgetGrowthRatesVb.getMgtLine()+"' " +
					"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+"  AND T1.SOURCE_TYPE = 0 " +
					"AND SOURCE_MRL_LINE = T2.MRL_LINE AND MRL_ATTRIBUTE_05 = 'M5'||SUBSTR(T2.MRL_ATTRIBUTE_05,3,6)";
			}
		}else{
			sql = "SELECT MRL_LINE FROM MGT_EXPANDED WHERE MGT_LINE = '"+budgetGrowthRatesVb.getMgtLine()+"' " +
				  "AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+"  AND SOURCE_TYPE = 0 AND ROWNUM<=1";
		}
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BudgetGrowthRatesVb budgetGrowthRatesVb = new BudgetGrowthRatesVb();
				budgetGrowthRatesVb.setMrlLine(rs.getString("MRL_LINE")); 
				return budgetGrowthRatesVb;
			}
		};
		collTemp  = getJdbcTemplate().query(sql, mapper);
		if(collTemp.size()==0){
			return "";
		}
		return collTemp.get(0).getMrlLine();
	}
	public BudgetGrowthRatesVb getMgtLineByMrlLine(BudgetGrowthRatesVb budgetGrowthRatesVb){
		int mgtLineLevel = 0;
		int sourceBalType = 0;
		List<BudgetGrowthRatesVb> collTemp = null;
		String mgtLines = "G031020,G031030,G031040,G031050,G031060,G031070,G031080,G032010,G032020,G032030,G032040,G031110,G031120,G022180,G032060";
		String sql ="";
		if(budgetGrowthRatesVb.getBalType() == 1){
			mgtLineLevel = 3;
			sourceBalType = 1;
		}else if(budgetGrowthRatesVb.getBalType() == 3){
			mgtLineLevel = 2;
			sourceBalType = 3;
		}
		if(mgtLines.indexOf(budgetGrowthRatesVb.getMgtLine())>=0){
			if("KES".equalsIgnoreCase(budgetGrowthRatesVb.getCurrency())){
				sql ="SELECT T1.mgt_LINE, t1.mgt_line_description FROM MGT_EXPANDED T1, MRL_LINES T2 WHERE t1.mrl_LINE = '"+budgetGrowthRatesVb.getMrlLine()+"' " +
					"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+" AND T1.SOURCE_TYPE = 0 " +
					"AND SOURCE_MRL_LINE = T2.MRL_LINE AND MRL_ATTRIBUTE_04 = 'M4'||SUBSTR(T2.MRL_ATTRIBUTE_04,3,6)";
			}else{
				sql ="SELECT T1.mgt_LINE, t1.mgt_line_description FROM MGT_EXPANDED T1, MRL_LINES T2 WHERE t1.mrl_LINE = '"+budgetGrowthRatesVb.getMrlLine()+"' " +
						"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+" AND T1.SOURCE_TYPE = 0 " +
						"AND SOURCE_MRL_LINE = T2.MRL_LINE AND MRL_ATTRIBUTE_05 = 'M5'||SUBSTR(T2.MRL_ATTRIBUTE_05,3,6)";
			}
		}else{
			sql = "SELECT MGT_LINE, MGT_LINE_DESCRIPTION FROM MGT_EXPANDED WHERE MRL_LINE = '"+budgetGrowthRatesVb.getMrlLine()+"' " +
				"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+"  AND SOURCE_TYPE = 0 AND ROWNUM<=1";
		}		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BudgetGrowthRatesVb budgetGrowthRatesVb = new BudgetGrowthRatesVb();
				budgetGrowthRatesVb.setMrlLine(rs.getString("MGT_LINE"));
				budgetGrowthRatesVb.setMrlLineDesc(rs.getString("MGT_LINE_DESCRIPTION"));
				return budgetGrowthRatesVb;
			}
		};
		collTemp  = getJdbcTemplate().query(sql, mapper);
		if(collTemp == null || collTemp.isEmpty()){
			return new BudgetGrowthRatesVb();
		}
		return collTemp.get(0);
	}
	public BudgetGrowthRatesVb getMgtLineByMrlLine1(BudgetGrowthRatesVb budgetGrowthRatesVb){
		int mgtLineLevel = 0;
		int sourceBalType = 0;
		List<BudgetGrowthRatesVb> collTemp = null;
		String mgtLines = "G031020,G031030,G031040,G031050,G031060,G031070,G031080,G032010,G032020,G032030,G032040,G031110,G031120,G022180,G032060";
		String sql ="";
		if(budgetGrowthRatesVb.getBalType() == 1){
			mgtLineLevel = 3;
			sourceBalType = 1;
		}else if(budgetGrowthRatesVb.getBalType() == 3){
			mgtLineLevel = 2;
			sourceBalType = 3;
		}
		if(budgetGrowthRatesVb.getMgtLine() != null && mgtLines.indexOf(budgetGrowthRatesVb.getMgtLine())>=0){
			if("KES".equalsIgnoreCase(budgetGrowthRatesVb.getCurrency())){
				sql ="SELECT T1.mgt_LINE, t1.mgt_line_description FROM MGT_EXPANDED T1, MRL_LINES T2 WHERE t1.mrl_LINE = '"+budgetGrowthRatesVb.getMrlLine()+"' " +
					"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+" AND T1.SOURCE_TYPE = 0 " +
					"AND SOURCE_MRL_LINE = T2.MRL_LINE AND MRL_ATTRIBUTE_04 = 'M4'||SUBSTR(T2.MRL_ATTRIBUTE_04,3,6)";
			}else{
				sql ="SELECT T1.mgt_LINE, t1.mgt_line_description FROM MGT_EXPANDED T1, MRL_LINES T2 WHERE t1.mrl_LINE = '"+budgetGrowthRatesVb.getMrlLine()+"' " +
						"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+" AND T1.SOURCE_TYPE = 0 " +
						"AND SOURCE_MRL_LINE = T2.MRL_LINE AND MRL_ATTRIBUTE_05 = 'M5'||SUBSTR(T2.MRL_ATTRIBUTE_05,3,6)";
			}
		}else{
			sql = "SELECT MGT_LINE, MGT_LINE_DESCRIPTION FROM MGT_EXPANDED WHERE MRL_LINE = '"+budgetGrowthRatesVb.getMrlLine()+"' " +
				"AND MGT_LINE_LEVEL = "+mgtLineLevel+" AND SOURCE_BAL_TYPE = "+sourceBalType+"  AND SOURCE_TYPE = 0 AND ROWNUM<=1";
		}		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BudgetGrowthRatesVb budgetGrowthRatesVb = new BudgetGrowthRatesVb();
				budgetGrowthRatesVb.setMrlLine(rs.getString("MGT_LINE"));
				budgetGrowthRatesVb.setMrlLineDesc(rs.getString("MGT_LINE_DESCRIPTION"));
				return budgetGrowthRatesVb;
			}
		};
		collTemp  = getJdbcTemplate().query(sql, mapper);
		if(collTemp == null || collTemp.isEmpty()){
			return budgetGrowthRatesVb;
		}
		budgetGrowthRatesVb.setMgtLine(collTemp.get(0).getMrlLine());
		return budgetGrowthRatesVb;
	}	
	public String getAccountOfficerName(String country, String leBook, String accountOfficer){
		String sql = "SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = '"+country+"' AND LE_BOOK = '"+leBook+"' AND ACCOUNT_OFFICER = '"+accountOfficer+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("AO_NAME"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	public String getProductDescription(String product){
		String sql = "SELECT PRODUCT_SHORT_DESC FROM PRODUCT_CODES WHERE PRODUCT = '"+product+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("PRODUCT_SHORT_DESC"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
	public String getLocalCurrency(String country, String leBook){
		String sql = "SELECT LOCAL_CCY FROM LE_BOOK WHERE COUNTRY = '"+country+"' AND LE_BOOK = '"+leBook+"'";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("LOCAL_CCY"));
			}
		};
		return (String) getJdbcTemplate().queryForObject(sql, null, mapper);
	}
}
