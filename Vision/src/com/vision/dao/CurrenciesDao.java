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
import com.vision.vb.CurrenciesVb;

public class CurrenciesDao extends AbstractDao<CurrenciesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CurrenciesVb currenciesVb = new CurrenciesVb();
				currenciesVb.setCurrency(rs.getString("CURRENCY"));
				currenciesVb.setCcyDescription(rs.getString("CCY_DESCRIPTION"));
				currenciesVb.setCbMajorCcyNt(rs.getInt("CB_MAJOR_CCY_NT"));
				currenciesVb.setCbMajorCcy(rs.getInt("CB_MAJOR_CCY"));
				currenciesVb.setFinMajorCcyNt(rs.getInt("FIN_MAJOR_CCY_NT"));
				currenciesVb.setFinMajorCcy(rs.getInt("FIN_MAJOR_CCY"));
				currenciesVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				currenciesVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				currenciesVb.setUnitsPrecision(rs.getString("UNITS_PRECISION"));
				currenciesVb.setCountry(rs.getString("COUNTRY"));
				currenciesVb.setCountryDesc(rs.getString("COUNTRY_DESCRIPTION"));
				currenciesVb.setCcyAttribute1At(rs.getInt("CCY_ATTRIBUTE_1_AT"));
				currenciesVb.setCcyAttribute1(rs.getString("CCY_ATTRIBUTE_1"));
				currenciesVb.setCcyAttribute2At(rs.getInt("CCY_ATTRIBUTE_2_AT"));
				currenciesVb.setCcyAttribute2(rs.getString("CCY_ATTRIBUTE_2"));
				currenciesVb.setCcyAttribute3At(rs.getInt("CCY_ATTRIBUTE_3_AT"));
				currenciesVb.setCcyAttribute3(rs.getString("CCY_ATTRIBUTE_3"));
				currenciesVb.setCcyAttribute4At(rs.getInt("CCY_ATTRIBUTE_4_AT"));
				currenciesVb.setCcyAttribute4(rs.getString("CCY_ATTRIBUTE_4"));
				currenciesVb.setCcyAttribute5At(rs.getInt("CCY_ATTRIBUTE_5_AT"));
				currenciesVb.setCcyAttribute5(rs.getString("CCY_ATTRIBUTE_5"));
				currenciesVb.setCcyAttribute6At(rs.getInt("CCY_ATTRIBUTE_6_AT"));
				currenciesVb.setCcyAttribute6(rs.getString("CCY_ATTRIBUTE_6"));
				currenciesVb.setCcyAttribute7At(rs.getInt("CCY_ATTRIBUTE_7_AT"));
				currenciesVb.setCcyAttribute7(rs.getString("CCY_ATTRIBUTE_7"));
				currenciesVb.setCcyAttribute8At(rs.getInt("CCY_ATTRIBUTE_8_AT"));
				currenciesVb.setCcyAttribute8(rs.getString("CCY_ATTRIBUTE_8"));
				currenciesVb.setCcyAttribute9At(rs.getInt("CCY_ATTRIBUTE_9_AT"));
				currenciesVb.setCcyAttribute9(rs.getString("CCY_ATTRIBUTE_9"));
				currenciesVb.setCcyAttribute10At(rs.getInt("CCY_ATTRIBUTE_10_AT"));
				currenciesVb.setCcyAttribute10(rs.getString("CCY_ATTRIBUTE_10"));
				currenciesVb.setCcyAttribute11At(rs.getInt("CCY_ATTRIBUTE_11_AT"));
				currenciesVb.setCcyAttribute11(rs.getString("CCY_ATTRIBUTE_11"));
				currenciesVb.setCcyAttribute12At(rs.getInt("CCY_ATTRIBUTE_12_AT"));
				currenciesVb.setCcyAttribute12(rs.getString("CCY_ATTRIBUTE_12"));
				currenciesVb.setCcyAttribute13At(rs.getInt("CCY_ATTRIBUTE_13_AT"));
				currenciesVb.setCcyAttribute13(rs.getString("CCY_ATTRIBUTE_13"));
				currenciesVb.setCcyAttribute14At(rs.getInt("CCY_ATTRIBUTE_14_AT"));
				currenciesVb.setCcyAttribute14(rs.getString("CCY_ATTRIBUTE_14"));
				currenciesVb.setCcyAttribute15At(rs.getInt("CCY_ATTRIBUTE_15_AT"));
				currenciesVb.setCcyAttribute15(rs.getString("CCY_ATTRIBUTE_15"));
				currenciesVb.setCcyAttribute16At(rs.getInt("CCY_ATTRIBUTE_16_AT"));
				currenciesVb.setCcyAttribute16(rs.getString("CCY_ATTRIBUTE_16"));
				currenciesVb.setCcyAttribute17At(rs.getInt("CCY_ATTRIBUTE_17_AT"));
				currenciesVb.setCcyAttribute17(rs.getString("CCY_ATTRIBUTE_17"));
				currenciesVb.setCcyAttribute18At(rs.getInt("CCY_ATTRIBUTE_18_AT"));
				currenciesVb.setCcyAttribute18(rs.getString("CCY_ATTRIBUTE_18"));
				currenciesVb.setCcyAttribute19At(rs.getInt("CCY_ATTRIBUTE_19_AT"));
				currenciesVb.setCcyAttribute19(rs.getString("CCY_ATTRIBUTE_19"));
				currenciesVb.setCcyAttribute20At(rs.getInt("CCY_ATTRIBUTE_20_AT"));
				currenciesVb.setCcyAttribute20(rs.getString("CCY_ATTRIBUTE_20"));
				currenciesVb.setCcyAttribute21At(rs.getInt("CCY_ATTRIBUTE_21_AT"));
				currenciesVb.setCcyAttribute21(rs.getString("CCY_ATTRIBUTE_21"));
				currenciesVb.setCcyAttribute22At(rs.getInt("CCY_ATTRIBUTE_22_AT"));
				currenciesVb.setCcyAttribute22(rs.getString("CCY_ATTRIBUTE_22"));
				currenciesVb.setCcyAttribute23At(rs.getInt("CCY_ATTRIBUTE_23_AT"));
				currenciesVb.setCcyAttribute23(rs.getString("CCY_ATTRIBUTE_23"));
				currenciesVb.setCcyAttribute24At(rs.getInt("CCY_ATTRIBUTE_24_AT"));
				currenciesVb.setCcyAttribute24(rs.getString("CCY_ATTRIBUTE_24"));
				currenciesVb.setCcyAttribute25At(rs.getInt("CCY_ATTRIBUTE_25_AT"));
				currenciesVb.setCcyAttribute25(rs.getString("CCY_ATTRIBUTE_25"));
				currenciesVb.setCcyAttribute26At(rs.getInt("CCY_ATTRIBUTE_26_AT"));
				currenciesVb.setCcyAttribute26(rs.getString("CCY_ATTRIBUTE_26"));
				currenciesVb.setCcyAttribute27At(rs.getInt("CCY_ATTRIBUTE_27_AT"));
				currenciesVb.setCcyAttribute27(rs.getString("CCY_ATTRIBUTE_27"));
				currenciesVb.setCcyAttribute28At(rs.getInt("CCY_ATTRIBUTE_28_AT"));
				currenciesVb.setCcyAttribute28(rs.getString("CCY_ATTRIBUTE_28"));
				currenciesVb.setCcyAttribute29At(rs.getInt("CCY_ATTRIBUTE_29_AT"));
				currenciesVb.setCcyAttribute29(rs.getString("CCY_ATTRIBUTE_29"));
				currenciesVb.setCcyAttribute30At(rs.getInt("CCY_ATTRIBUTE_30_AT"));
				currenciesVb.setCcyAttribute30(rs.getString("CCY_ATTRIBUTE_30"));
				currenciesVb.setCcyStatusNt(rs.getInt("CCY_STATUS_NT"));
				currenciesVb.setCcyStatus(rs.getInt("CCY_STATUS"));
				currenciesVb.setDbStatus(rs.getInt("CCY_STATUS"));
				currenciesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				currenciesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				currenciesVb.setMaker(rs.getLong("MAKER"));
				currenciesVb.setVerifier(rs.getLong("VERIFIER"));
				currenciesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				currenciesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				currenciesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return currenciesVb;
			}
		};
		return mapper;
	}
	
	public List<CurrenciesVb> getQueryPopupResults(CurrenciesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CURRENCY," +
				"TAppr.CCY_DESCRIPTION, TAppr.CB_MAJOR_CCY_NT," +
				"TAppr.CB_MAJOR_CCY, TAppr.FIN_MAJOR_CCY_NT, TAppr.FIN_MAJOR_CCY," +
				"TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS," +
				"TAppr.UNITS_PRECISION, TAppr.COUNTRY, (Select COUNTRY_DESCRIPTION  From COUNTRIES Where Country = TAppr.COUNTRY) as COUNTRY_DESCRIPTION, TAppr.CCY_ATTRIBUTE_1_AT," +
				"TAppr.CCY_ATTRIBUTE_1, TAppr.CCY_ATTRIBUTE_2_AT,TAppr.CCY_ATTRIBUTE_2, TAppr.CCY_ATTRIBUTE_3_AT," +
				"TAppr.CCY_ATTRIBUTE_3, TAppr.CCY_ATTRIBUTE_4_AT,TAppr.CCY_ATTRIBUTE_4, TAppr.CCY_ATTRIBUTE_5_AT," +
				"TAppr.CCY_ATTRIBUTE_5, TAppr.CCY_ATTRIBUTE_6_AT,TAppr.CCY_ATTRIBUTE_6, TAppr.CCY_ATTRIBUTE_7_AT," +
				"TAppr.CCY_ATTRIBUTE_7, TAppr.CCY_ATTRIBUTE_8_AT,TAppr.CCY_ATTRIBUTE_8, TAppr.CCY_ATTRIBUTE_9_AT," +
				"TAppr.CCY_ATTRIBUTE_9, TAppr.CCY_ATTRIBUTE_10_AT,TAppr.CCY_ATTRIBUTE_10, TAppr.CCY_ATTRIBUTE_11_AT," +
				"TAppr.CCY_ATTRIBUTE_11, TAppr.CCY_ATTRIBUTE_12_AT,TAppr.CCY_ATTRIBUTE_12, TAppr.CCY_ATTRIBUTE_13_AT," +
				"TAppr.CCY_ATTRIBUTE_13, TAppr.CCY_ATTRIBUTE_14_AT,TAppr.CCY_ATTRIBUTE_14, TAppr.CCY_ATTRIBUTE_15_AT," +
				"TAppr.CCY_ATTRIBUTE_15, TAppr.CCY_ATTRIBUTE_16_AT,TAppr.CCY_ATTRIBUTE_16, TAppr.CCY_ATTRIBUTE_17_AT," +
				"TAppr.CCY_ATTRIBUTE_17, TAppr.CCY_ATTRIBUTE_18_AT,TAppr.CCY_ATTRIBUTE_18, TAppr.CCY_ATTRIBUTE_19_AT," +
				"TAppr.CCY_ATTRIBUTE_19, TAppr.CCY_ATTRIBUTE_20_AT,TAppr.CCY_ATTRIBUTE_20, TAppr.CCY_ATTRIBUTE_21_AT," +
				"TAppr.CCY_ATTRIBUTE_21, TAppr.CCY_ATTRIBUTE_22_AT,TAppr.CCY_ATTRIBUTE_22, TAppr.CCY_ATTRIBUTE_23_AT," +
				"TAppr.CCY_ATTRIBUTE_23, TAppr.CCY_ATTRIBUTE_24_AT,TAppr.CCY_ATTRIBUTE_24, TAppr.CCY_ATTRIBUTE_25_AT," +
				"TAppr.CCY_ATTRIBUTE_25, TAppr.CCY_ATTRIBUTE_26_AT,TAppr.CCY_ATTRIBUTE_26, TAppr.CCY_ATTRIBUTE_27_AT," +
				"TAppr.CCY_ATTRIBUTE_27, TAppr.CCY_ATTRIBUTE_28_AT,TAppr.CCY_ATTRIBUTE_28, TAppr.CCY_ATTRIBUTE_29_AT," +
				"TAppr.CCY_ATTRIBUTE_29, TAppr.CCY_ATTRIBUTE_30_AT,TAppr.CCY_ATTRIBUTE_30, TAppr.CCY_STATUS_NT, TAppr.CCY_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR,TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From CURRENCIES TAppr  ");
			String strWhereNotExists = new String( " Not Exists (Select 'X' From CURRENCIES_PEND TPend Where TPend.CURRENCY = TAppr.CURRENCY)");
			StringBuffer strBufPending = new StringBuffer("Select TPend.CURRENCY," +
				"TPend.CCY_DESCRIPTION, TPend.CB_MAJOR_CCY_NT," +
				"TPend.CB_MAJOR_CCY, TPend.FIN_MAJOR_CCY_NT, TPend.FIN_MAJOR_CCY," +
				"TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS," +
				"TPend.UNITS_PRECISION, TPend.COUNTRY, (Select COUNTRY_DESCRIPTION  From COUNTRIES Where Country = TPend.COUNTRY) as COUNTRY_DESCRIPTION, TPend.CCY_ATTRIBUTE_1_AT," +
				"TPend.CCY_ATTRIBUTE_1, TPend.CCY_ATTRIBUTE_2_AT, TPend.CCY_ATTRIBUTE_2, TPend.CCY_ATTRIBUTE_3_AT," +
				"TPend.CCY_ATTRIBUTE_3, TPend.CCY_ATTRIBUTE_4_AT,TPend.CCY_ATTRIBUTE_4, TPend.CCY_ATTRIBUTE_5_AT," +
				"TPend.CCY_ATTRIBUTE_5, TPend.CCY_ATTRIBUTE_6_AT,TPend.CCY_ATTRIBUTE_6, TPend.CCY_ATTRIBUTE_7_AT," +
				"TPend.CCY_ATTRIBUTE_7, TPend.CCY_ATTRIBUTE_8_AT,TPend.CCY_ATTRIBUTE_8, TPend.CCY_ATTRIBUTE_9_AT," +
				"TPend.CCY_ATTRIBUTE_9, TPend.CCY_ATTRIBUTE_10_AT,TPend.CCY_ATTRIBUTE_10, TPend.CCY_ATTRIBUTE_11_AT," +
				"TPend.CCY_ATTRIBUTE_11, TPend.CCY_ATTRIBUTE_12_AT,TPend.CCY_ATTRIBUTE_12, TPend.CCY_ATTRIBUTE_13_AT," +
				"TPend.CCY_ATTRIBUTE_13, TPend.CCY_ATTRIBUTE_14_AT,TPend.CCY_ATTRIBUTE_14, TPend.CCY_ATTRIBUTE_15_AT," +
				"TPend.CCY_ATTRIBUTE_15, TPend.CCY_ATTRIBUTE_16_AT,TPend.CCY_ATTRIBUTE_16, TPend.CCY_ATTRIBUTE_17_AT," +
				"TPend.CCY_ATTRIBUTE_17, TPend.CCY_ATTRIBUTE_18_AT,TPend.CCY_ATTRIBUTE_18, TPend.CCY_ATTRIBUTE_19_AT," +
				"TPend.CCY_ATTRIBUTE_19, TPend.CCY_ATTRIBUTE_20_AT,TPend.CCY_ATTRIBUTE_20, TPend.CCY_ATTRIBUTE_21_AT," +
				"TPend.CCY_ATTRIBUTE_21, TPend.CCY_ATTRIBUTE_22_AT,TPend.CCY_ATTRIBUTE_22, TPend.CCY_ATTRIBUTE_23_AT," +
				"TPend.CCY_ATTRIBUTE_23, TPend.CCY_ATTRIBUTE_24_AT,TPend.CCY_ATTRIBUTE_24, TPend.CCY_ATTRIBUTE_25_AT," +
				"TPend.CCY_ATTRIBUTE_25, TPend.CCY_ATTRIBUTE_26_AT,TPend.CCY_ATTRIBUTE_26, TPend.CCY_ATTRIBUTE_27_AT," +
				"TPend.CCY_ATTRIBUTE_27, TPend.CCY_ATTRIBUTE_28_AT,TPend.CCY_ATTRIBUTE_28, TPend.CCY_ATTRIBUTE_29_AT," +
				"TPend.CCY_ATTRIBUTE_29, TPend.CCY_ATTRIBUTE_30_AT,TPend.CCY_ATTRIBUTE_30, TPend.CCY_STATUS_NT, TPend.CCY_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR,TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From CURRENCIES_PEND TPend ");
		try
		{
			
			//check if the column [CCY_STATUS] should be included in the query
			if (dObj.getCcyStatus() != -1){
				params.addElement(new Integer(dObj.getCcyStatus()));
				CommonUtils.addToQuery("TAppr.CCY_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_STATUS = ?", strBufPending);
			}
			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency())){
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CURRENCY) LIKE ?", strBufPending);
			}
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) LIKE ?", strBufPending);
			}

			//check if the column [CCY_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getCcyDescription())){
				params.addElement("%" + dObj.getCcyDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CCY_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CCY_DESCRIPTION) LIKE ?", strBufPending);
			}
			if(-1 !=dObj.getCbMajorCcy()){
				params.addElement(dObj.getCbMajorCcy());
				CommonUtils.addToQuery("TAppr.CB_MAJOR_CCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CB_MAJOR_CCY = ?", strBufPending);
			}
			if(-1 !=dObj.getInterestBasis()){
				params.addElement(dObj.getInterestBasis());
				CommonUtils.addToQuery("TAppr.INTEREST_BASIS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_BASIS = ?", strBufPending);
			}
			if(-1 !=dObj.getFinMajorCcy()){
				params.addElement(dObj.getFinMajorCcy());
				CommonUtils.addToQuery("TAppr.FIN_MAJOR_CCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIN_MAJOR_CCY = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute1()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute1())){
				params.addElement(dObj.getCcyAttribute1());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_1 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute2()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute2())){
				params.addElement(dObj.getCcyAttribute2());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_2 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute3()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute3())){
				params.addElement(dObj.getCcyAttribute3());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_3 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute4()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute4())){
				params.addElement(dObj.getCcyAttribute4());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_4 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_4 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute5()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute5())){
				params.addElement(dObj.getCcyAttribute5());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_5 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_5 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute6()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute6())){
				params.addElement(dObj.getCcyAttribute6());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_6 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_6 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute7()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute7())){
				params.addElement(dObj.getCcyAttribute7());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_7 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_7 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute8()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute8())){
				params.addElement(dObj.getCcyAttribute8());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_8 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_8 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute9()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute9())){
				params.addElement(dObj.getCcyAttribute9());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_9 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_9 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute10()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute10())){
				params.addElement(dObj.getCcyAttribute10());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_10 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_10 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute11()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute11())){
				params.addElement(dObj.getCcyAttribute11());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_11 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_11 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute12()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute12())){
				params.addElement(dObj.getCcyAttribute12());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_12 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_12 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute13()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute13())){
				params.addElement(dObj.getCcyAttribute13());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_13 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_13 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute14()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute14())){
				params.addElement(dObj.getCcyAttribute14());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_14 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_14 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute15()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute15())){
				params.addElement(dObj.getCcyAttribute15());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_15 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_15 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute16()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute16())){
				params.addElement(dObj.getCcyAttribute16());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_16 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_16 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute17()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute17())){
				params.addElement(dObj.getCcyAttribute17());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_17 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_17 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute18()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute18())){
				params.addElement(dObj.getCcyAttribute18());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_18 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_18 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute19()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute19())){
				params.addElement(dObj.getCcyAttribute19());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_19 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_19 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute20()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute20())){
				params.addElement(dObj.getCcyAttribute20());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_20 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_20 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute21()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute21())){
				params.addElement(dObj.getCcyAttribute21());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_21 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_21 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute22()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute22())){
				params.addElement(dObj.getCcyAttribute22());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_22 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_22 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute23()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute23())){
				params.addElement(dObj.getCcyAttribute23());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_23 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_23 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute24()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute24())){
				params.addElement(dObj.getCcyAttribute24());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_24 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_24 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute25()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute25())){
				params.addElement(dObj.getCcyAttribute25());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_25 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_25 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute26()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute26())){
				params.addElement(dObj.getCcyAttribute26());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_26 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_26 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute27()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute27())){
				params.addElement(dObj.getCcyAttribute27());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_27 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_27 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute28()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute28())){
				params.addElement(dObj.getCcyAttribute28());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_28 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_28 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute29()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute29())){
				params.addElement(dObj.getCcyAttribute29());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_29 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_29 = ?", strBufPending);
			}
			if(ValidationUtil.isValid(dObj.getCcyAttribute30()) && !"-1".equalsIgnoreCase(dObj.getCcyAttribute30())){
				params.addElement(dObj.getCcyAttribute30());
				CommonUtils.addToQuery("TAppr.CCY_ATTRIBUTE_30 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CCY_ATTRIBUTE_30 = ?", strBufPending);
			}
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
			String orderBy=" Order By CURRENCY ";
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
	public List<CurrenciesVb> getQueryResults(CurrenciesVb dObj, int intStatus){

		List<CurrenciesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.CURRENCY," +
				"TAppr.CCY_DESCRIPTION, TAppr.CB_MAJOR_CCY_NT," +
				"TAppr.CB_MAJOR_CCY, TAppr.FIN_MAJOR_CCY_NT, TAppr.FIN_MAJOR_CCY," +
				"TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS," +
				"TAppr.UNITS_PRECISION, TAppr.COUNTRY, (Select COUNTRY_DESCRIPTION  From COUNTRIES Where Country = TAppr.COUNTRY) as COUNTRY_DESCRIPTION, TAppr.CCY_ATTRIBUTE_1_AT," +
				"TAppr.CCY_ATTRIBUTE_1, TAppr.CCY_ATTRIBUTE_2_AT," +
				"TAppr.CCY_ATTRIBUTE_2, TAppr.CCY_ATTRIBUTE_3_AT," +
				"TAppr.CCY_ATTRIBUTE_3, TAppr.CCY_ATTRIBUTE_4_AT," +
				"TAppr.CCY_ATTRIBUTE_4, TAppr.CCY_ATTRIBUTE_5_AT," +
				"TAppr.CCY_ATTRIBUTE_5, TAppr.CCY_ATTRIBUTE_6_AT," +
				"TAppr.CCY_ATTRIBUTE_6, TAppr.CCY_ATTRIBUTE_7_AT," +
				"TAppr.CCY_ATTRIBUTE_7, TAppr.CCY_ATTRIBUTE_8_AT," +
				"TAppr.CCY_ATTRIBUTE_8, TAppr.CCY_ATTRIBUTE_9_AT," +
				"TAppr.CCY_ATTRIBUTE_9, TAppr.CCY_ATTRIBUTE_10_AT," +
				"TAppr.CCY_ATTRIBUTE_10, TAppr.CCY_ATTRIBUTE_11_AT," +
				"TAppr.CCY_ATTRIBUTE_11, TAppr.CCY_ATTRIBUTE_12_AT," +
				"TAppr.CCY_ATTRIBUTE_12, TAppr.CCY_ATTRIBUTE_13_AT," +
				"TAppr.CCY_ATTRIBUTE_13, TAppr.CCY_ATTRIBUTE_14_AT," +
				"TAppr.CCY_ATTRIBUTE_14, TAppr.CCY_ATTRIBUTE_15_AT," +
				"TAppr.CCY_ATTRIBUTE_15, TAppr.CCY_ATTRIBUTE_16_AT," +
				"TAppr.CCY_ATTRIBUTE_16, TAppr.CCY_ATTRIBUTE_17_AT," +
				"TAppr.CCY_ATTRIBUTE_17, TAppr.CCY_ATTRIBUTE_18_AT," +
				"TAppr.CCY_ATTRIBUTE_18, TAppr.CCY_ATTRIBUTE_19_AT," +
				"TAppr.CCY_ATTRIBUTE_19, TAppr.CCY_ATTRIBUTE_20_AT," +
				"TAppr.CCY_ATTRIBUTE_20, TAppr.CCY_ATTRIBUTE_21_AT," +
				"TAppr.CCY_ATTRIBUTE_21, TAppr.CCY_ATTRIBUTE_22_AT," +
				"TAppr.CCY_ATTRIBUTE_22, TAppr.CCY_ATTRIBUTE_23_AT," +
				"TAppr.CCY_ATTRIBUTE_23, TAppr.CCY_ATTRIBUTE_24_AT," +
				"TAppr.CCY_ATTRIBUTE_24, TAppr.CCY_ATTRIBUTE_25_AT," +
				"TAppr.CCY_ATTRIBUTE_25, TAppr.CCY_ATTRIBUTE_26_AT," +
				"TAppr.CCY_ATTRIBUTE_26, TAppr.CCY_ATTRIBUTE_27_AT," +
				"TAppr.CCY_ATTRIBUTE_27, TAppr.CCY_ATTRIBUTE_28_AT," +
				"TAppr.CCY_ATTRIBUTE_28, TAppr.CCY_ATTRIBUTE_29_AT," +
				"TAppr.CCY_ATTRIBUTE_29, TAppr.CCY_ATTRIBUTE_30_AT," +
				"TAppr.CCY_ATTRIBUTE_30, TAppr.CCY_STATUS_NT, TAppr.CCY_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CURRENCIES TAppr " + 
				"Where TAppr.CURRENCY = ?");


			String strQueryPend = new String("Select TPend.CURRENCY," +
				"TPend.CCY_DESCRIPTION, TPend.CB_MAJOR_CCY_NT," +
				"TPend.CB_MAJOR_CCY, TPend.FIN_MAJOR_CCY_NT, TPend.FIN_MAJOR_CCY," +
				"TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS," +
				"TPend.UNITS_PRECISION, TPend.COUNTRY, (Select COUNTRY_DESCRIPTION  From COUNTRIES Where Country = TPend.COUNTRY) as COUNTRY_DESCRIPTION, TPend.CCY_ATTRIBUTE_1_AT," +
				"TPend.CCY_ATTRIBUTE_1, TPend.CCY_ATTRIBUTE_2_AT," +
				"TPend.CCY_ATTRIBUTE_2, TPend.CCY_ATTRIBUTE_3_AT," +
				"TPend.CCY_ATTRIBUTE_3, TPend.CCY_ATTRIBUTE_4_AT," +
				"TPend.CCY_ATTRIBUTE_4, TPend.CCY_ATTRIBUTE_5_AT," +
				"TPend.CCY_ATTRIBUTE_5, TPend.CCY_ATTRIBUTE_6_AT," +
				"TPend.CCY_ATTRIBUTE_6, TPend.CCY_ATTRIBUTE_7_AT," +
				"TPend.CCY_ATTRIBUTE_7, TPend.CCY_ATTRIBUTE_8_AT," +
				"TPend.CCY_ATTRIBUTE_8, TPend.CCY_ATTRIBUTE_9_AT," +
				"TPend.CCY_ATTRIBUTE_9, TPend.CCY_ATTRIBUTE_10_AT," +
				"TPend.CCY_ATTRIBUTE_10, TPend.CCY_ATTRIBUTE_11_AT," +
				"TPend.CCY_ATTRIBUTE_11, TPend.CCY_ATTRIBUTE_12_AT," +
				"TPend.CCY_ATTRIBUTE_12, TPend.CCY_ATTRIBUTE_13_AT," +
				"TPend.CCY_ATTRIBUTE_13, TPend.CCY_ATTRIBUTE_14_AT," +
				"TPend.CCY_ATTRIBUTE_14, TPend.CCY_ATTRIBUTE_15_AT," +
				"TPend.CCY_ATTRIBUTE_15, TPend.CCY_ATTRIBUTE_16_AT," +
				"TPend.CCY_ATTRIBUTE_16, TPend.CCY_ATTRIBUTE_17_AT," +
				"TPend.CCY_ATTRIBUTE_17, TPend.CCY_ATTRIBUTE_18_AT," +
				"TPend.CCY_ATTRIBUTE_18, TPend.CCY_ATTRIBUTE_19_AT," +
				"TPend.CCY_ATTRIBUTE_19, TPend.CCY_ATTRIBUTE_20_AT," +
				"TPend.CCY_ATTRIBUTE_20, TPend.CCY_ATTRIBUTE_21_AT," +
				"TPend.CCY_ATTRIBUTE_21, TPend.CCY_ATTRIBUTE_22_AT," +
				"TPend.CCY_ATTRIBUTE_22, TPend.CCY_ATTRIBUTE_23_AT," +
				"TPend.CCY_ATTRIBUTE_23, TPend.CCY_ATTRIBUTE_24_AT," +
				"TPend.CCY_ATTRIBUTE_24, TPend.CCY_ATTRIBUTE_25_AT," +
				"TPend.CCY_ATTRIBUTE_25, TPend.CCY_ATTRIBUTE_26_AT," +
				"TPend.CCY_ATTRIBUTE_26, TPend.CCY_ATTRIBUTE_27_AT," +
				"TPend.CCY_ATTRIBUTE_27, TPend.CCY_ATTRIBUTE_28_AT," +
				"TPend.CCY_ATTRIBUTE_28, TPend.CCY_ATTRIBUTE_29_AT," +
				"TPend.CCY_ATTRIBUTE_29, TPend.CCY_ATTRIBUTE_30_AT," +
				"TPend.CCY_ATTRIBUTE_30, TPend.CCY_STATUS_NT, TPend.CCY_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CURRENCIES_PEND TPend " + 
			"Where TPend.CURRENCY = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCurrency());//[COUNTRY]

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
	@Override
	protected List<CurrenciesVb> selectApprovedRecord(CurrenciesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<CurrenciesVb> doSelectPendingRecord(CurrenciesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CurrenciesVb records){return records.getCcyStatus();}
	@Override
	protected void setStatus(CurrenciesVb vObject,int status){vObject.setCcyStatus(status);}
	@Override
	protected int doInsertionAppr(CurrenciesVb vObject){
		String query = "Insert Into CURRENCIES ( CURRENCY, CCY_DESCRIPTION, CB_MAJOR_CCY_NT, CB_MAJOR_CCY, "+
			"FIN_MAJOR_CCY_NT, FIN_MAJOR_CCY, INTEREST_BASIS_NT, INTEREST_BASIS, UNITS_PRECISION,"+
			"COUNTRY, CCY_ATTRIBUTE_1_AT, CCY_ATTRIBUTE_1, CCY_ATTRIBUTE_2_AT, CCY_ATTRIBUTE_2,"+
			"CCY_ATTRIBUTE_3_AT, CCY_ATTRIBUTE_3, CCY_ATTRIBUTE_4_AT, CCY_ATTRIBUTE_4, CCY_ATTRIBUTE_5_AT,"+
			"CCY_ATTRIBUTE_5, CCY_ATTRIBUTE_6_AT, CCY_ATTRIBUTE_6, CCY_ATTRIBUTE_7_AT, CCY_ATTRIBUTE_7,"+
			"CCY_ATTRIBUTE_8_AT, CCY_ATTRIBUTE_8, CCY_ATTRIBUTE_9_AT, CCY_ATTRIBUTE_9, CCY_ATTRIBUTE_10_AT,"+
			"CCY_ATTRIBUTE_10, CCY_ATTRIBUTE_11_AT, CCY_ATTRIBUTE_11, CCY_ATTRIBUTE_12_AT, CCY_ATTRIBUTE_12,"+
			"CCY_ATTRIBUTE_13_AT, CCY_ATTRIBUTE_13, CCY_ATTRIBUTE_14_AT, CCY_ATTRIBUTE_14, CCY_ATTRIBUTE_15_AT,"+
			"CCY_ATTRIBUTE_15, CCY_ATTRIBUTE_16_AT, CCY_ATTRIBUTE_16, CCY_ATTRIBUTE_17_AT, CCY_ATTRIBUTE_17,"+
			"CCY_ATTRIBUTE_18_AT, CCY_ATTRIBUTE_18, CCY_ATTRIBUTE_19_AT, CCY_ATTRIBUTE_19, CCY_ATTRIBUTE_20_AT,"+
			"CCY_ATTRIBUTE_20, CCY_ATTRIBUTE_21_AT, CCY_ATTRIBUTE_21, CCY_ATTRIBUTE_22_AT, CCY_ATTRIBUTE_22,"+
			"CCY_ATTRIBUTE_23_AT, CCY_ATTRIBUTE_23, CCY_ATTRIBUTE_24_AT, CCY_ATTRIBUTE_24, CCY_ATTRIBUTE_25_AT,"+
			"CCY_ATTRIBUTE_25, CCY_ATTRIBUTE_26_AT, CCY_ATTRIBUTE_26, CCY_ATTRIBUTE_27_AT, CCY_ATTRIBUTE_27,"+
			"CCY_ATTRIBUTE_28_AT, CCY_ATTRIBUTE_28, CCY_ATTRIBUTE_29_AT, CCY_ATTRIBUTE_29, CCY_ATTRIBUTE_30_AT,"+
			"CCY_ATTRIBUTE_30, CCY_STATUS_NT, CCY_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"+ 
			"GetDate(), GetDate())";
		Object[] args = {vObject.getCurrency(), vObject.getCcyDescription(), vObject.getCbMajorCcyNt(),vObject.getCbMajorCcy(), vObject.getFinMajorCcyNt(), vObject.getFinMajorCcy(),
				vObject.getInterestBasisNt(), vObject.getInterestBasis(), vObject.getUnitsPrecision(), vObject.getCountry(),
				vObject.getCcyAttribute1At(), vObject.getCcyAttribute1(), vObject.getCcyAttribute2At(), vObject.getCcyAttribute2(),
				vObject.getCcyAttribute3At(), vObject.getCcyAttribute3(), vObject.getCcyAttribute4At(), vObject.getCcyAttribute4(),
				vObject.getCcyAttribute5At(), vObject.getCcyAttribute5(), vObject.getCcyAttribute6At(), vObject.getCcyAttribute6(),
				vObject.getCcyAttribute7At(), vObject.getCcyAttribute7(), vObject.getCcyAttribute8At(), vObject.getCcyAttribute8(),
				vObject.getCcyAttribute9At(), vObject.getCcyAttribute9(), vObject.getCcyAttribute10At(), vObject.getCcyAttribute10(),
				vObject.getCcyAttribute11At(), vObject.getCcyAttribute11(), vObject.getCcyAttribute12At(), vObject.getCcyAttribute12(),
				vObject.getCcyAttribute13At(), vObject.getCcyAttribute13(),	vObject.getCcyAttribute14At(), vObject.getCcyAttribute14(),
				vObject.getCcyAttribute15At(), vObject.getCcyAttribute15(),	vObject.getCcyAttribute16At(), vObject.getCcyAttribute16(),
				vObject.getCcyAttribute17At(), vObject.getCcyAttribute17(),	vObject.getCcyAttribute18At(), vObject.getCcyAttribute18(),
				vObject.getCcyAttribute19At(), vObject.getCcyAttribute19(),	vObject.getCcyAttribute20At(), vObject.getCcyAttribute20(),
				vObject.getCcyAttribute21At(), vObject.getCcyAttribute21(),	vObject.getCcyAttribute22At(), vObject.getCcyAttribute22(),
				vObject.getCcyAttribute23At(), vObject.getCcyAttribute23(),	vObject.getCcyAttribute24At(), vObject.getCcyAttribute24(),
				vObject.getCcyAttribute25At(), vObject.getCcyAttribute25(),	vObject.getCcyAttribute26At(), vObject.getCcyAttribute26(),
				vObject.getCcyAttribute27At(), vObject.getCcyAttribute27(),	vObject.getCcyAttribute28At(), vObject.getCcyAttribute28(),
				vObject.getCcyAttribute29At(), vObject.getCcyAttribute29(),	vObject.getCcyAttribute30At(), vObject.getCcyAttribute30(),
				vObject.getCcyStatusNt(),vObject.getCcyStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(CurrenciesVb vObject){
		String query = "Insert Into CURRENCIES_PEND ( CURRENCY, CCY_DESCRIPTION, CB_MAJOR_CCY_NT, CB_MAJOR_CCY, "+
			"FIN_MAJOR_CCY_NT, FIN_MAJOR_CCY, INTEREST_BASIS_NT, INTEREST_BASIS, UNITS_PRECISION,"+
			"COUNTRY, CCY_ATTRIBUTE_1_AT, CCY_ATTRIBUTE_1, CCY_ATTRIBUTE_2_AT, CCY_ATTRIBUTE_2,"+
			"CCY_ATTRIBUTE_3_AT, CCY_ATTRIBUTE_3, CCY_ATTRIBUTE_4_AT, CCY_ATTRIBUTE_4, CCY_ATTRIBUTE_5_AT,"+
			"CCY_ATTRIBUTE_5, CCY_ATTRIBUTE_6_AT, CCY_ATTRIBUTE_6, CCY_ATTRIBUTE_7_AT, CCY_ATTRIBUTE_7,"+
			"CCY_ATTRIBUTE_8_AT, CCY_ATTRIBUTE_8, CCY_ATTRIBUTE_9_AT, CCY_ATTRIBUTE_9, CCY_ATTRIBUTE_10_AT,"+
			"CCY_ATTRIBUTE_10, CCY_ATTRIBUTE_11_AT, CCY_ATTRIBUTE_11, CCY_ATTRIBUTE_12_AT, CCY_ATTRIBUTE_12,"+
			"CCY_ATTRIBUTE_13_AT, CCY_ATTRIBUTE_13, CCY_ATTRIBUTE_14_AT, CCY_ATTRIBUTE_14, CCY_ATTRIBUTE_15_AT,"+
			"CCY_ATTRIBUTE_15, CCY_ATTRIBUTE_16_AT, CCY_ATTRIBUTE_16, CCY_ATTRIBUTE_17_AT, CCY_ATTRIBUTE_17,"+
			"CCY_ATTRIBUTE_18_AT, CCY_ATTRIBUTE_18, CCY_ATTRIBUTE_19_AT, CCY_ATTRIBUTE_19, CCY_ATTRIBUTE_20_AT,"+
			"CCY_ATTRIBUTE_20, CCY_ATTRIBUTE_21_AT, CCY_ATTRIBUTE_21, CCY_ATTRIBUTE_22_AT, CCY_ATTRIBUTE_22,"+
			"CCY_ATTRIBUTE_23_AT, CCY_ATTRIBUTE_23, CCY_ATTRIBUTE_24_AT, CCY_ATTRIBUTE_24, CCY_ATTRIBUTE_25_AT,"+
			"CCY_ATTRIBUTE_25, CCY_ATTRIBUTE_26_AT, CCY_ATTRIBUTE_26, CCY_ATTRIBUTE_27_AT, CCY_ATTRIBUTE_27,"+
			"CCY_ATTRIBUTE_28_AT, CCY_ATTRIBUTE_28, CCY_ATTRIBUTE_29_AT, CCY_ATTRIBUTE_29, CCY_ATTRIBUTE_30_AT,"+
			"CCY_ATTRIBUTE_30, CCY_STATUS_NT, CCY_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"+ 
			"GetDate(), GetDate())";
		Object[] args = {vObject.getCurrency(), vObject.getCcyDescription(), vObject.getCbMajorCcyNt(),vObject.getCbMajorCcy(), vObject.getFinMajorCcyNt(), vObject.getFinMajorCcy(),
				vObject.getInterestBasisNt(), vObject.getInterestBasis(), vObject.getUnitsPrecision(), vObject.getCountry(),
				vObject.getCcyAttribute1At(), vObject.getCcyAttribute1(), vObject.getCcyAttribute2At(), vObject.getCcyAttribute2(),
				vObject.getCcyAttribute3At(), vObject.getCcyAttribute3(), vObject.getCcyAttribute4At(), vObject.getCcyAttribute4(),
				vObject.getCcyAttribute5At(), vObject.getCcyAttribute5(), vObject.getCcyAttribute6At(), vObject.getCcyAttribute6(),
				vObject.getCcyAttribute7At(), vObject.getCcyAttribute7(), vObject.getCcyAttribute8At(), vObject.getCcyAttribute8(),
				vObject.getCcyAttribute9At(), vObject.getCcyAttribute9(), vObject.getCcyAttribute10At(), vObject.getCcyAttribute10(),
				vObject.getCcyAttribute11At(), vObject.getCcyAttribute11(), vObject.getCcyAttribute12At(), vObject.getCcyAttribute12(),
				vObject.getCcyAttribute13At(), vObject.getCcyAttribute13(),	vObject.getCcyAttribute14At(), vObject.getCcyAttribute14(),
				vObject.getCcyAttribute15At(), vObject.getCcyAttribute15(),	vObject.getCcyAttribute16At(), vObject.getCcyAttribute16(),
				vObject.getCcyAttribute17At(), vObject.getCcyAttribute17(),	vObject.getCcyAttribute18At(), vObject.getCcyAttribute18(),
				vObject.getCcyAttribute19At(), vObject.getCcyAttribute19(),	vObject.getCcyAttribute20At(), vObject.getCcyAttribute20(),
				vObject.getCcyAttribute21At(), vObject.getCcyAttribute21(),	vObject.getCcyAttribute22At(), vObject.getCcyAttribute22(),
				vObject.getCcyAttribute23At(), vObject.getCcyAttribute23(),	vObject.getCcyAttribute24At(), vObject.getCcyAttribute24(),
				vObject.getCcyAttribute25At(), vObject.getCcyAttribute25(),	vObject.getCcyAttribute26At(), vObject.getCcyAttribute26(),
				vObject.getCcyAttribute27At(), vObject.getCcyAttribute27(),	vObject.getCcyAttribute28At(), vObject.getCcyAttribute28(),
				vObject.getCcyAttribute29At(), vObject.getCcyAttribute29(),	vObject.getCcyAttribute30At(), vObject.getCcyAttribute30(),
				vObject.getCcyStatusNt(),vObject.getCcyStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(CurrenciesVb vObject){
		String query = "Insert Into CURRENCIES_PEND ( CURRENCY, CCY_DESCRIPTION, CB_MAJOR_CCY_NT, CB_MAJOR_CCY, "+
			"FIN_MAJOR_CCY_NT, FIN_MAJOR_CCY, INTEREST_BASIS_NT, INTEREST_BASIS, UNITS_PRECISION,"+
			"COUNTRY, CCY_ATTRIBUTE_1_AT, CCY_ATTRIBUTE_1, CCY_ATTRIBUTE_2_AT, CCY_ATTRIBUTE_2,"+
			"CCY_ATTRIBUTE_3_AT, CCY_ATTRIBUTE_3, CCY_ATTRIBUTE_4_AT, CCY_ATTRIBUTE_4, CCY_ATTRIBUTE_5_AT,"+
			"CCY_ATTRIBUTE_5, CCY_ATTRIBUTE_6_AT, CCY_ATTRIBUTE_6, CCY_ATTRIBUTE_7_AT, CCY_ATTRIBUTE_7,"+
			"CCY_ATTRIBUTE_8_AT, CCY_ATTRIBUTE_8, CCY_ATTRIBUTE_9_AT, CCY_ATTRIBUTE_9, CCY_ATTRIBUTE_10_AT,"+
			"CCY_ATTRIBUTE_10, CCY_ATTRIBUTE_11_AT, CCY_ATTRIBUTE_11, CCY_ATTRIBUTE_12_AT, CCY_ATTRIBUTE_12,"+
			"CCY_ATTRIBUTE_13_AT, CCY_ATTRIBUTE_13, CCY_ATTRIBUTE_14_AT, CCY_ATTRIBUTE_14, CCY_ATTRIBUTE_15_AT,"+
			"CCY_ATTRIBUTE_15, CCY_ATTRIBUTE_16_AT, CCY_ATTRIBUTE_16, CCY_ATTRIBUTE_17_AT, CCY_ATTRIBUTE_17,"+
			"CCY_ATTRIBUTE_18_AT, CCY_ATTRIBUTE_18, CCY_ATTRIBUTE_19_AT, CCY_ATTRIBUTE_19, CCY_ATTRIBUTE_20_AT,"+
			"CCY_ATTRIBUTE_20, CCY_ATTRIBUTE_21_AT, CCY_ATTRIBUTE_21, CCY_ATTRIBUTE_22_AT, CCY_ATTRIBUTE_22,"+
			"CCY_ATTRIBUTE_23_AT, CCY_ATTRIBUTE_23, CCY_ATTRIBUTE_24_AT, CCY_ATTRIBUTE_24, CCY_ATTRIBUTE_25_AT,"+
			"CCY_ATTRIBUTE_25, CCY_ATTRIBUTE_26_AT, CCY_ATTRIBUTE_26, CCY_ATTRIBUTE_27_AT, CCY_ATTRIBUTE_27,"+
			"CCY_ATTRIBUTE_28_AT, CCY_ATTRIBUTE_28, CCY_ATTRIBUTE_29_AT, CCY_ATTRIBUTE_29, CCY_ATTRIBUTE_30_AT,"+
			"CCY_ATTRIBUTE_30, CCY_STATUS_NT, CCY_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,"+ 
			"GetDate(), CONVERT(datetime, ?, 103) )";
		Object[] args = {vObject.getCurrency(), vObject.getCcyDescription(), vObject.getCbMajorCcyNt(),vObject.getCbMajorCcy(), vObject.getFinMajorCcyNt(), vObject.getFinMajorCcy(),
				vObject.getInterestBasisNt(), vObject.getInterestBasis(), vObject.getUnitsPrecision(), vObject.getCountry(),
				vObject.getCcyAttribute1At(), vObject.getCcyAttribute1(), vObject.getCcyAttribute2At(), vObject.getCcyAttribute2(),
				vObject.getCcyAttribute3At(), vObject.getCcyAttribute3(), vObject.getCcyAttribute4At(), vObject.getCcyAttribute4(),
				vObject.getCcyAttribute5At(), vObject.getCcyAttribute5(), vObject.getCcyAttribute6At(), vObject.getCcyAttribute6(),
				vObject.getCcyAttribute7At(), vObject.getCcyAttribute7(), vObject.getCcyAttribute8At(), vObject.getCcyAttribute8(),
				vObject.getCcyAttribute9At(), vObject.getCcyAttribute9(), vObject.getCcyAttribute10At(), vObject.getCcyAttribute10(),
				vObject.getCcyAttribute11At(), vObject.getCcyAttribute11(), vObject.getCcyAttribute12At(), vObject.getCcyAttribute12(),
				vObject.getCcyAttribute13At(), vObject.getCcyAttribute13(),	vObject.getCcyAttribute14At(), vObject.getCcyAttribute14(),
				vObject.getCcyAttribute15At(), vObject.getCcyAttribute15(),	vObject.getCcyAttribute16At(), vObject.getCcyAttribute16(),
				vObject.getCcyAttribute17At(), vObject.getCcyAttribute17(),	vObject.getCcyAttribute18At(), vObject.getCcyAttribute18(),
				vObject.getCcyAttribute19At(), vObject.getCcyAttribute19(),	vObject.getCcyAttribute20At(), vObject.getCcyAttribute20(),
				vObject.getCcyAttribute21At(), vObject.getCcyAttribute21(),	vObject.getCcyAttribute22At(), vObject.getCcyAttribute22(),
				vObject.getCcyAttribute23At(), vObject.getCcyAttribute23(),	vObject.getCcyAttribute24At(), vObject.getCcyAttribute24(),
				vObject.getCcyAttribute25At(), vObject.getCcyAttribute25(),	vObject.getCcyAttribute26At(), vObject.getCcyAttribute26(),
				vObject.getCcyAttribute27At(), vObject.getCcyAttribute27(),	vObject.getCcyAttribute28At(), vObject.getCcyAttribute28(),
				vObject.getCcyAttribute29At(), vObject.getCcyAttribute29(),	vObject.getCcyAttribute30At(), vObject.getCcyAttribute30(),
				vObject.getCcyStatusNt(),vObject.getCcyStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(CurrenciesVb vObject){
		String query = "Update CURRENCIES Set CCY_DESCRIPTION = ?, CB_MAJOR_CCY_NT = ?, CB_MAJOR_CCY = ?, "+
			"FIN_MAJOR_CCY_NT = ?, FIN_MAJOR_CCY = ?, INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, "+
			"UNITS_PRECISION = ?, COUNTRY = ?, CCY_ATTRIBUTE_1_AT = ?, CCY_ATTRIBUTE_1 = ?, "+
			"CCY_ATTRIBUTE_2_AT = ?, CCY_ATTRIBUTE_2 = ?, CCY_ATTRIBUTE_3_AT = ?, CCY_ATTRIBUTE_3 = ?, "+
			"CCY_ATTRIBUTE_4_AT = ?, CCY_ATTRIBUTE_4 = ?, CCY_ATTRIBUTE_5_AT = ?, CCY_ATTRIBUTE_5 = ?, "+
			"CCY_ATTRIBUTE_6_AT = ?, CCY_ATTRIBUTE_6 = ?, CCY_ATTRIBUTE_7_AT = ?, CCY_ATTRIBUTE_7 = ?, "+
			"CCY_ATTRIBUTE_8_AT = ?, CCY_ATTRIBUTE_8 = ?, CCY_ATTRIBUTE_9_AT = ?, CCY_ATTRIBUTE_9 = ?, "+
			"CCY_ATTRIBUTE_10_AT = ?, CCY_ATTRIBUTE_10 = ?, CCY_ATTRIBUTE_11_AT = ?, CCY_ATTRIBUTE_11 = ?, "+
			"CCY_ATTRIBUTE_12_AT = ?, CCY_ATTRIBUTE_12 = ?, CCY_ATTRIBUTE_13_AT = ?, CCY_ATTRIBUTE_13 = ?, "+
			"CCY_ATTRIBUTE_14_AT = ?, CCY_ATTRIBUTE_14 = ?, CCY_ATTRIBUTE_15_AT = ?, CCY_ATTRIBUTE_15 = ?, "+
			"CCY_ATTRIBUTE_16_AT = ?, CCY_ATTRIBUTE_16 = ?, CCY_ATTRIBUTE_17_AT = ?, CCY_ATTRIBUTE_17 = ?, "+
			"CCY_ATTRIBUTE_18_AT = ?, CCY_ATTRIBUTE_18 = ?, CCY_ATTRIBUTE_19_AT = ?, CCY_ATTRIBUTE_19 = ?, "+
			"CCY_ATTRIBUTE_20_AT = ?, CCY_ATTRIBUTE_20 = ?, CCY_ATTRIBUTE_21_AT = ?, CCY_ATTRIBUTE_21 = ?, "+
			"CCY_ATTRIBUTE_22_AT = ?, CCY_ATTRIBUTE_22 = ?, CCY_ATTRIBUTE_23_AT = ?, CCY_ATTRIBUTE_23 = ?, "+
			"CCY_ATTRIBUTE_24_AT = ?, CCY_ATTRIBUTE_24 = ?, CCY_ATTRIBUTE_25_AT = ?, CCY_ATTRIBUTE_25 = ?, "+
			"CCY_ATTRIBUTE_26_AT = ?, CCY_ATTRIBUTE_26 = ?, CCY_ATTRIBUTE_27_AT = ?, CCY_ATTRIBUTE_27 = ?, "+
			"CCY_ATTRIBUTE_28_AT = ?, CCY_ATTRIBUTE_28 = ?, CCY_ATTRIBUTE_29_AT = ?, CCY_ATTRIBUTE_29 = ?, "+
			"CCY_ATTRIBUTE_30_AT = ?, CCY_ATTRIBUTE_30 = ?, CCY_STATUS_NT = ?, CCY_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where CURRENCY = ?";
		Object[] args = {vObject.getCcyDescription(), vObject.getCbMajorCcyNt(),vObject.getCbMajorCcy(), vObject.getFinMajorCcyNt(), vObject.getFinMajorCcy(),
			vObject.getInterestBasisNt(), vObject.getInterestBasis(), vObject.getUnitsPrecision(), vObject.getCountry(),
			vObject.getCcyAttribute1At(), vObject.getCcyAttribute1(), vObject.getCcyAttribute2At(), vObject.getCcyAttribute2(),
			vObject.getCcyAttribute3At(), vObject.getCcyAttribute3(), vObject.getCcyAttribute4At(), vObject.getCcyAttribute4(),
			vObject.getCcyAttribute5At(), vObject.getCcyAttribute5(), vObject.getCcyAttribute6At(), vObject.getCcyAttribute6(),
			vObject.getCcyAttribute7At(), vObject.getCcyAttribute7(), vObject.getCcyAttribute8At(), vObject.getCcyAttribute8(),
			vObject.getCcyAttribute9At(), vObject.getCcyAttribute9(), vObject.getCcyAttribute10At(), vObject.getCcyAttribute10(),
			vObject.getCcyAttribute11At(), vObject.getCcyAttribute11(), vObject.getCcyAttribute12At(), vObject.getCcyAttribute12(),
			vObject.getCcyAttribute13At(), vObject.getCcyAttribute13(),	vObject.getCcyAttribute14At(), vObject.getCcyAttribute14(),
			vObject.getCcyAttribute15At(), vObject.getCcyAttribute15(),	vObject.getCcyAttribute16At(), vObject.getCcyAttribute16(),
			vObject.getCcyAttribute17At(), vObject.getCcyAttribute17(),	vObject.getCcyAttribute18At(), vObject.getCcyAttribute18(),
			vObject.getCcyAttribute19At(), vObject.getCcyAttribute19(),	vObject.getCcyAttribute20At(), vObject.getCcyAttribute20(),
			vObject.getCcyAttribute21At(), vObject.getCcyAttribute21(),	vObject.getCcyAttribute22At(), vObject.getCcyAttribute22(),
			vObject.getCcyAttribute23At(), vObject.getCcyAttribute23(),	vObject.getCcyAttribute24At(), vObject.getCcyAttribute24(),
			vObject.getCcyAttribute25At(), vObject.getCcyAttribute25(),	vObject.getCcyAttribute26At(), vObject.getCcyAttribute26(),
			vObject.getCcyAttribute27At(), vObject.getCcyAttribute27(),	vObject.getCcyAttribute28At(), vObject.getCcyAttribute28(),
			vObject.getCcyAttribute29At(), vObject.getCcyAttribute29(),	vObject.getCcyAttribute30At(), vObject.getCcyAttribute30(),
			vObject.getCcyStatusNt(),vObject.getCcyStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(CurrenciesVb vObject){
		String query = "Update CURRENCIES_PEND Set CCY_DESCRIPTION = ?, CB_MAJOR_CCY_NT = ?, CB_MAJOR_CCY = ?, "+
			"FIN_MAJOR_CCY_NT = ?, FIN_MAJOR_CCY = ?, INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, "+
			"UNITS_PRECISION = ?, COUNTRY = ?, CCY_ATTRIBUTE_1_AT = ?, CCY_ATTRIBUTE_1 = ?, "+
			"CCY_ATTRIBUTE_2_AT = ?, CCY_ATTRIBUTE_2 = ?, CCY_ATTRIBUTE_3_AT = ?, CCY_ATTRIBUTE_3 = ?, "+
			"CCY_ATTRIBUTE_4_AT = ?, CCY_ATTRIBUTE_4 = ?, CCY_ATTRIBUTE_5_AT = ?, CCY_ATTRIBUTE_5 = ?, "+
			"CCY_ATTRIBUTE_6_AT = ?, CCY_ATTRIBUTE_6 = ?, CCY_ATTRIBUTE_7_AT = ?, CCY_ATTRIBUTE_7 = ?, "+
			"CCY_ATTRIBUTE_8_AT = ?, CCY_ATTRIBUTE_8 = ?, CCY_ATTRIBUTE_9_AT = ?, CCY_ATTRIBUTE_9 = ?, "+
			"CCY_ATTRIBUTE_10_AT = ?, CCY_ATTRIBUTE_10 = ?, CCY_ATTRIBUTE_11_AT = ?, CCY_ATTRIBUTE_11 = ?, "+
			"CCY_ATTRIBUTE_12_AT = ?, CCY_ATTRIBUTE_12 = ?, CCY_ATTRIBUTE_13_AT = ?, CCY_ATTRIBUTE_13 = ?, "+
			"CCY_ATTRIBUTE_14_AT = ?, CCY_ATTRIBUTE_14 = ?, CCY_ATTRIBUTE_15_AT = ?, CCY_ATTRIBUTE_15 = ?, "+
			"CCY_ATTRIBUTE_16_AT = ?, CCY_ATTRIBUTE_16 = ?, CCY_ATTRIBUTE_17_AT = ?, CCY_ATTRIBUTE_17 = ?, "+
			"CCY_ATTRIBUTE_18_AT = ?, CCY_ATTRIBUTE_18 = ?, CCY_ATTRIBUTE_19_AT = ?, CCY_ATTRIBUTE_19 = ?, "+
			"CCY_ATTRIBUTE_20_AT = ?, CCY_ATTRIBUTE_20 = ?, CCY_ATTRIBUTE_21_AT = ?, CCY_ATTRIBUTE_21 = ?, "+
			"CCY_ATTRIBUTE_22_AT = ?, CCY_ATTRIBUTE_22 = ?, CCY_ATTRIBUTE_23_AT = ?, CCY_ATTRIBUTE_23 = ?, "+
			"CCY_ATTRIBUTE_24_AT = ?, CCY_ATTRIBUTE_24 = ?, CCY_ATTRIBUTE_25_AT = ?, CCY_ATTRIBUTE_25 = ?, "+
			"CCY_ATTRIBUTE_26_AT = ?, CCY_ATTRIBUTE_26 = ?, CCY_ATTRIBUTE_27_AT = ?, CCY_ATTRIBUTE_27 = ?, "+
			"CCY_ATTRIBUTE_28_AT = ?, CCY_ATTRIBUTE_28 = ?, CCY_ATTRIBUTE_29_AT = ?, CCY_ATTRIBUTE_29 = ?, "+
			"CCY_ATTRIBUTE_30_AT = ?, CCY_ATTRIBUTE_30 = ?, CCY_STATUS_NT = ?, CCY_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, "+
			"DATE_LAST_MODIFIED = GetDate() Where CURRENCY = ?";
		Object[] args = {vObject.getCcyDescription(), vObject.getCbMajorCcyNt(),vObject.getCbMajorCcy(), vObject.getFinMajorCcyNt(), vObject.getFinMajorCcy(),
				vObject.getInterestBasisNt(), vObject.getInterestBasis(), vObject.getUnitsPrecision(), vObject.getCountry(),
				vObject.getCcyAttribute1At(), vObject.getCcyAttribute1(), vObject.getCcyAttribute2At(), vObject.getCcyAttribute2(),
				vObject.getCcyAttribute3At(), vObject.getCcyAttribute3(), vObject.getCcyAttribute4At(), vObject.getCcyAttribute4(),
				vObject.getCcyAttribute5At(), vObject.getCcyAttribute5(), vObject.getCcyAttribute6At(), vObject.getCcyAttribute6(),
				vObject.getCcyAttribute7At(), vObject.getCcyAttribute7(), vObject.getCcyAttribute8At(), vObject.getCcyAttribute8(),
				vObject.getCcyAttribute9At(), vObject.getCcyAttribute9(), vObject.getCcyAttribute10At(), vObject.getCcyAttribute10(),
				vObject.getCcyAttribute11At(), vObject.getCcyAttribute11(), vObject.getCcyAttribute12At(), vObject.getCcyAttribute12(),
				vObject.getCcyAttribute13At(), vObject.getCcyAttribute13(),	vObject.getCcyAttribute14At(), vObject.getCcyAttribute14(),
				vObject.getCcyAttribute15At(), vObject.getCcyAttribute15(),	vObject.getCcyAttribute16At(), vObject.getCcyAttribute16(),
				vObject.getCcyAttribute17At(), vObject.getCcyAttribute17(),	vObject.getCcyAttribute18At(), vObject.getCcyAttribute18(),
				vObject.getCcyAttribute19At(), vObject.getCcyAttribute19(),	vObject.getCcyAttribute20At(), vObject.getCcyAttribute20(),
				vObject.getCcyAttribute21At(), vObject.getCcyAttribute21(),	vObject.getCcyAttribute22At(), vObject.getCcyAttribute22(),
				vObject.getCcyAttribute23At(), vObject.getCcyAttribute23(),	vObject.getCcyAttribute24At(), vObject.getCcyAttribute24(),
				vObject.getCcyAttribute25At(), vObject.getCcyAttribute25(),	vObject.getCcyAttribute26At(), vObject.getCcyAttribute26(),
				vObject.getCcyAttribute27At(), vObject.getCcyAttribute27(),	vObject.getCcyAttribute28At(), vObject.getCcyAttribute28(),
				vObject.getCcyAttribute29At(), vObject.getCcyAttribute29(),	vObject.getCcyAttribute30At(), vObject.getCcyAttribute30(),
				vObject.getCcyStatusNt(),vObject.getCcyStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),	vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(CurrenciesVb vObject){
		String query = "Delete From CURRENCIES Where CURRENCY = ?";
		Object[] args = {vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(CurrenciesVb vObject){
		String query = "Delete From CURRENCIES_PEND	Where CURRENCY = ?";
		Object[] args = {vObject.getCurrency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CurrenciesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "CURRENCY:" + vObject.getCurrency();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
			// Return back the error message string
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(CurrenciesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getCurrency() != null && !vObject.getCurrency().equalsIgnoreCase(""))
			strAudit.append(vObject.getCurrency().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getCcyDescription() != null && !vObject.getCcyDescription().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCbMajorCcyNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getCbMajorCcy());
		strAudit.append("!|#");
		strAudit.append(vObject.getFinMajorCcyNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getFinMajorCcy());
		strAudit.append("!|#");
		strAudit.append(vObject.getInterestBasisNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getInterestBasis());
		strAudit.append("!|#");
		strAudit.append(vObject.getUnitsPrecision());
		strAudit.append("!|#");
		if(vObject.getCountry() != null && !vObject.getCountry().equalsIgnoreCase(""))
			strAudit.append(vObject.getCountry().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute1At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute1() != null && !vObject.getCcyAttribute1().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute1().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute2At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute2() != null && !vObject.getCcyAttribute2().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute2().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute3At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute3() != null && !vObject.getCcyAttribute3().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute3().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute4At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute4() != null && !vObject.getCcyAttribute4().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute4().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute5At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute5() != null)
			strAudit.append(vObject.getCcyAttribute5().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute6At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute6() != null && !vObject.getCcyAttribute6().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute6().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute7At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute7() != null && !vObject.getCcyAttribute7().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute7().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute8At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute8() != null && !vObject.getCcyAttribute8().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute8().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute9At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute9() != null && !vObject.getCcyAttribute9().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute9().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute10At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute10() != null && !vObject.getCcyAttribute10().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute10().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute11At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute11() != null && !vObject.getCcyAttribute11().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute11().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute12At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute12() != null && !vObject.getCcyAttribute12().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute12().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute13At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute13() != null && !vObject.getCcyAttribute13().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute13().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute14At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute14() != null && !vObject.getCcyAttribute14().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute14().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute15At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute15() != null && !vObject.getCcyAttribute15().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute15().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute16At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute16() != null  && !vObject.getCcyAttribute16().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute16().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute17At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute17() != null && !vObject.getCcyAttribute17().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute17().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute18At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute18() != null && !vObject.getCcyAttribute18().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute18().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute19At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute19() != null && !vObject.getCcyAttribute19().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute19().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute20At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute20() != null && !vObject.getCcyAttribute20().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute20().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute21At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute21() != null && !vObject.getCcyAttribute21().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute21().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute22At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute22() != null && !vObject.getCcyAttribute22().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute22().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute23At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute23() != null && !vObject.getCcyAttribute23().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute23().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute24At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute24() != null && !vObject.getCcyAttribute24().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute24().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute25At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute25() != null && !vObject.getCcyAttribute25().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute25().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute26At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute26() != null && !vObject.getCcyAttribute26().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute26().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute27At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute27() != null && !vObject.getCcyAttribute27().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute27().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute28At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute28() != null && !vObject.getCcyAttribute28().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute28().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute29At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute29() != null && !vObject.getCcyAttribute29().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute29().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyAttribute30At());
		strAudit.append("!|#");
		if(vObject.getCcyAttribute30() != null && !vObject.getCcyAttribute30().equalsIgnoreCase(""))
			strAudit.append(vObject.getCcyAttribute30().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getCcyStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getCcyStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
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
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "Currencies";
		serviceDesc = CommonUtils.getResourceManger().getString("currencies");
		tableName = "CURRENCIES";
		childTableName = "CURRENCIES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}