package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPFinMthBalancesVb;

public class DBPFinMthBalancesDao extends AbstractDao<DBPFinMthBalancesVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinMthBalancesVb dbpFinMthBalancesVb = new DBPFinMthBalancesVb();
				dbpFinMthBalancesVb.setCountry(rs.getString("COUNTRY"));
				dbpFinMthBalancesVb.setLeBook(rs.getString("LE_BOOK"));
				dbpFinMthBalancesVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpFinMthBalancesVb.setDbpStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpFinMthBalancesVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpFinMthBalancesVb.setErrorDescription(dbpFinMthBalancesVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpFinMthBalancesVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpFinMthBalancesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPFinMthBalancesVb dbpFinMthBalancesVb = new DBPFinMthBalancesVb();
				dbpFinMthBalancesVb.setCountry(rst.getString("COUNTRY"));
				dbpFinMthBalancesVb.setLeBook(rst.getString("LE_BOOK"));
				dbpFinMthBalancesVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
				dbpFinMthBalancesVb.setYearMonth(rst.getString("YEAR_MONTH"));
				if(rst.getString("ORIGINAL_VALUE")!=null)
					dbpFinMthBalancesVb.setOriginalvalue(rst.getString("ORIGINAL_VALUE"));
				dbpFinMthBalancesVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpFinMthBalancesVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpFinMthBalancesVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpFinMthBalancesVb.setErrorDescription(dbpFinMthBalancesVb.getErrorDescription().replaceAll("\"", ""));
				}
				if(rst.getString("ORG_DESCRIPTION")!=null)
					dbpFinMthBalancesVb.setOriginalvalueDescription(rst.getString("ORG_DESCRIPTION"));				
				return dbpFinMthBalancesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPFinMthBalancesVb dbpFinMthBalancesVb = new DBPFinMthBalancesVb();
				dbpFinMthBalancesVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpFinMthBalancesVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpFinMthBalancesVb.setErrorDescription(dbpFinMthBalancesVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpFinMthBalancesVb.setOriginalvalue(rs.getString("ORIGINAL_VALUE"));
				dbpFinMthBalancesVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpFinMthBalancesVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpFinMthBalanceMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPFinMthBalancesVb dbpFinMthBalancesVb = new DBPFinMthBalancesVb();
				dbpFinMthBalancesVb.setCountry(rst.getString("COUNTRY"));
				dbpFinMthBalancesVb.setLeBook(rst.getString("LE_BOOK"));
				dbpFinMthBalancesVb.setYearMonth(rst.getString("YEAR_MONTH"));
				if(rst.getString("SEQUENCE_FM") != null)
					dbpFinMthBalancesVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
				if(rst.getString("CUSTOMER_ID") != null)
					dbpFinMthBalancesVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				if(rst.getString("CONTRACT_ID") != null)
					dbpFinMthBalancesVb.setContractId(rst.getString("CONTRACT_ID"));
				if(rst.getString("VISION_OUC") != null)
					dbpFinMthBalancesVb.setVisionOuc(rst.getString("VISION_OUC"));
				if(rst.getString("CUSTOMER_ID_MGT") != null)
					dbpFinMthBalancesVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
				if(rst.getString("OFFICE_ACCOUNT") != null)
					dbpFinMthBalancesVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				if(rst.getString("GL_ENRICH_ID") != null)
					dbpFinMthBalancesVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				if(rst.getString("BS_GL") != null)
					dbpFinMthBalancesVb.setBsGl(rst.getString("BS_GL"));
				if(rst.getString("PL_GL") != null)
					dbpFinMthBalancesVb.setPlGl(rst.getString("PL_GL"));
				if(rst.getString("VISION_SBU") != null)
					dbpFinMthBalancesVb.setVisionSbu(rst.getString("VISION_SBU"));
				if(rst.getString("ACCOUNT_OFFICER") != null)
					dbpFinMthBalancesVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
				if(rst.getString("COST_CENTER") != null)
					dbpFinMthBalancesVb.setCostCenter(rst.getString("COST_CENTER"));
				if(rst.getString("CURRENCY") != null)
					dbpFinMthBalancesVb.setCurrency(rst.getString("CURRENCY"));
				if(rst.getString("MIS_CURRENCY") != null)
					dbpFinMthBalancesVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				dbpFinMthBalancesVb.setAccrualStatus(rst.getInt("ACCRUAL_STATUS"));
				if(rst.getString("CREDIT_LINE") != null)
					dbpFinMthBalancesVb.setCreditLine(rst.getString("CREDIT_LINE"));
				if(rst.getString("POOL_CODE") != null)
					dbpFinMthBalancesVb.setPoolCode(rst.getString("POOL_CODE"));
				dbpFinMthBalancesVb.setSourceId(rst.getInt("SOURCE_ID"));
				dbpFinMthBalancesVb.setRecordType(rst.getInt("RECORD_TYPE"));
				if(rst.getString("ORIGINAL_OUC") != null)
					dbpFinMthBalancesVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
				if(rst.getString("OUC_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setOriginalOucDesc(rst.getString("OUC_DESCRIPTION"));
				if(rst.getString("PROFIT_LOSS_LCY") != null)
					dbpFinMthBalancesVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
				if(rst.getString("EOP_BALANCE_FCY") != null)
					dbpFinMthBalancesVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
				if(rst.getString("EOP_BALANCE_LCY") != null)
					dbpFinMthBalancesVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
				if(rst.getString("AVG_BALANCE_DR_LCY") != null)
					dbpFinMthBalancesVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
				if(rst.getString("AVG_BALANCE_CR_LCY") != null)
					dbpFinMthBalancesVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
				if(rst.getString("FLOATING_POOL_DR_LCY") != null)
					dbpFinMthBalancesVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
				if(rst.getString("FLOATING_POOL_CR_LCY") != null)
					dbpFinMthBalancesVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
				if(rst.getString("CORRES_POOL_DR_LCY") != null)
					dbpFinMthBalancesVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
				if(rst.getString("CORRES_POOL_CR_LCY") != null)
					dbpFinMthBalancesVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
				if(rst.getString("RESERVE_ASSET_COST_LCY") != null)
					dbpFinMthBalancesVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
				if(rst.getString("FINANCIAL_ATTRIBUTE_1") != null)
					dbpFinMthBalancesVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_1"));
				if(rst.getString("FINANCIAL_ATTRIBUTE_2") != null)
					dbpFinMthBalancesVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
				if(rst.getString("FINANCIAL_ATTRIBUTE_3") != null)
					dbpFinMthBalancesVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				if(rst.getString("FRL_LINE_BS") != null)
					dbpFinMthBalancesVb.setFrlLineBs(rst.getString("FRL_LINE_BS"));
				if(rst.getString("FRL_BS_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setFrlLineBsDesc(rst.getString("FRL_BS_DESCRIPTION"));
				if(rst.getString("FRL_LINE_PL") != null)
					dbpFinMthBalancesVb.setFrlLinePl(rst.getString("FRL_LINE_PL"));
				if(rst.getString("FRL_PL_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setFrlLinePlDesc(rst.getString("FRL_PL_DESCRIPTION"));
				if(rst.getString("MRL_LINE") != null)
					dbpFinMthBalancesVb.setMrlLine(rst.getString("MRL_LINE"));
				if(rst.getString("MRL_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setMrlLineDesc(rst.getString("MRL_DESCRIPTION"));
				if(rst.getString("PRODUCT") != null)
					dbpFinMthBalancesVb.setProduct(rst.getString("PRODUCT"));
				if(rst.getString("PRODUCT_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setProductDesc(rst.getString("PRODUCT_DESCRIPTION"));
				if(rst.getString("GL_PRODUCT") != null)
					dbpFinMthBalancesVb.setGlProduct(rst.getString("GL_PRODUCT"));
				if(rst.getString("PRODUCT_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setGlProductDesc(rst.getString("PRODUCT_DESCRIPTION"));
				if(rst.getString("OUC_OVERRIDE") != null)
					dbpFinMthBalancesVb.setOucOverride(rst.getString("OUC_OVERRIDE"));
				if(!"".equalsIgnoreCase(dbpFinMthBalancesVb.getOucOverride()) && dbpFinMthBalancesVb.getOucOverride()!=null)
					dbpFinMthBalancesVb.setOucOverrideDesc(rst.getString("OUC_DESCRIPTION"));
				if(rst.getString("OUC_PRODUCT") != null)
					dbpFinMthBalancesVb.setOucProduct(rst.getString("OUC_PRODUCT"));
				if(!"".equalsIgnoreCase(dbpFinMthBalancesVb.getOucProduct()) && dbpFinMthBalancesVb.getOucProduct()!=null)
					dbpFinMthBalancesVb.setOucProductDesc(rst.getString("OUC_DESCRIPTION"));
				if(rst.getString("MGT_TAX_LCY") != null)
					dbpFinMthBalancesVb.setMgtTaxLcy(rst.getString("MGT_TAX_LCY"));
				dbpFinMthBalancesVb.setTenorApplicationCode(rst.getInt("TENOR_APPLICATION_CODE"));
				if(rst.getString("TENOR_CODE_START") != null)
					dbpFinMthBalancesVb.setTenorCodeStart(rst.getString("TENOR_CODE_START"));
				if(rst.getString("TENOR_CODE_REM") != null)
					dbpFinMthBalancesVb.setTenorCodeRem(rst.getString("TENOR_CODE_REM"));
				if(rst.getString("TENOR_APPCODE_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setTenorApplicationCodeDesc(rst.getString("TENOR_APPCODE_DESCRIPTION"));
				if(rst.getString("TENOR_CODE_START_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setTenorCodeStartDesc(rst.getString("TENOR_CODE_START_DESCRIPTION"));
				if(rst.getString("TENOR_CODE_REM_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setTenorCodeRemDesc(rst.getString("TENOR_CODE_REM_DESCRIPTION"));
				if(rst.getString("BSGL_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setBsGlDes(rst.getString("BSGL_DESCRIPTION"));
				if(rst.getString("PL_DESCRIPTION") != null)
					dbpFinMthBalancesVb.setPlGlDes(rst.getString("PL_DESCRIPTION"));
				if(rst.getString("ACCOUNT_OFFICER_NAME") != null)
					dbpFinMthBalancesVb.setAccountOfficerName(rst.getString("ACCOUNT_OFFICER_NAME"));
				return dbpFinMthBalancesVb;
			}
		};
		return mapper;
	}	
	public List<DBPFinMthBalancesVb> getQueryPopupResults(DBPFinMthBalancesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,A.COUNTRY,A.LE_BOOK,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION, A.DBP_STATUS,"+
			" COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM  FIN_MTH_BALANCES_ERRORS A ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("A.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ERROR_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(A.DBP_STATUS) = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				params.addElement("%" + dObj.getOriginalvalue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ORIGINAL_VALUE) like ?", strBufApprove);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
		String groupBy = " GROUP BY A.DBP_STATUS, A.COUNTRY,A.LE_BOOK,A.ERROR_CODE ";
		strBufApprove.append(groupBy);
		String orderBy = "  ORDER BY COUNTRY,LE_BOOK ,ERROR_CODE, DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPFinMthBalancesVb> getQueryResults(DBPFinMthBalancesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("074".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer(" SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE," +
					"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK," 
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.CUSTOMER_ID=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM " 
					+"AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='074'");
		}else if ("658".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer(" SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE," +
					"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK," 
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.CUSTOMER_ID=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM " 
					+"AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='658'");

		}else if ("252".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS C WHERE C.GL_ENRICH_ID=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='252'");
			
		}else if ("257-ACC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,'' AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='257-ACC'");
	
		}else if ("005-MSU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE AND C.ALPHA_TAB=3) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B "
					+"JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='005-MSU'");
			
		}else if ("170-BSGL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer(" SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='170-BSGL'");
			
		}else if ("170-PLGL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer(" SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='170-PLGL'");
			
		}else if ("617".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='617'");
			
		}else if ("032-MIS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE C.CURRENCY=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='032-MIS'");
			
		}else if ("617-OOU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='617-OOU'");
			
			
		}else if ("155".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES C WHERE C.POOL_CODE=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE ='155'");
		}else if ("008-SID".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=23) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='008-SID'");
		}else if ("008-RCT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=22) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='008-RCT'");
		}else if ("253".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,'' AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " 
					+"AND B.ERROR_CODE = '253'");
		}else if ("223".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT AO_NAME FROM ACCOUNT_OFFICERS C WHERE C.ACCOUNT_OFFICER=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='223'");
			
		}else if ("671".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.SEQUENCE_FM,B.YEAR_MONTH, B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS, B.ORIGINAL_VALUE, B.COUNTRY,B.LE_BOOK,(SELECT ACCOUNT_NAME FROM ACCOUNTS C WHERE C.ACCOUNT_NO=B.ORIGINAL_VALUE AND C.COUNTRY = B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION "
					+"FROM FIN_MTH_BALANCES_ERRORS B JOIN FIN_MTH_BALANCES A ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+"AND B.ERROR_CODE ='671'");
		}else{
			return null;
		}
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry())){
				strBufApprove.append(" AND A.COUNTRY ='"+dObj.getCountry()+"'");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				strBufApprove.append(" AND A.LE_BOOK ='"+dObj.getLeBook()+"'");
			}
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}			
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalvalue()+"%'");
			}
			orderBy =" ORDER BY YEAR_MONTH,SEQUENCE_FM,COUNTRY,LE_BOOK ";			
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinMthBalances";
		serviceDesc = "DBP Fin Mth Balances";
		tableName = "FIN_MTH_BALANCES_ERRORS";
		childTableName = "FIN_MTH_BALANCES_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	public List<DBPFinMthBalancesVb> getQueryResultsForErrors(DBPFinMthBalancesVb dObj){

		List<DBPFinMthBalancesVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION  FROM FIN_MTH_BALANCES_ERRORS A,FIN_MTH_BALANCES B"+
			 	" WHERE A.COUNTRY = B.COUNTRY AND A.LE_BOOK =B.LE_BOOK  "+
				" AND A.YEAR_MONTH=B.YEAR_MONTH AND A.SEQUENCE_FM=B.SEQUENCE_FM"+ 
				" AND A.SEQUENCE_FM= '"+dObj.getSequenceFm()+"' AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK ='"+dObj.getLeBook()+"'AND A.YEAR_MONTH='"+dObj.getYearMonth()+"' ORDER BY A.ERROR_CODE");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpErrorMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForErrors Exception :   ");
			return null;
		}
	}
	public List<DBPFinMthBalancesVb> getQueryResultsForFinMthBalance(DBPFinMthBalancesVb dObj){

		List<DBPFinMthBalancesVb> collTemp = null;
		String strQuery = new String("SELECT A.COUNTRY, A.LE_BOOK, A.YEAR_MONTH, A.SEQUENCE_FM, A.CUSTOMER_ID, A.CUSTOMER_ID_MGT,"+
	          	" A.GL_ENRICH_ID, A.CONTRACT_ID, A.OFFICE_ACCOUNT, A.BS_GL, A.PL_GL, A.VISION_OUC,"+
	          	" A.VISION_SBU, A.ACCOUNT_OFFICER,A.COST_CENTER, A.CURRENCY,A.MIS_CURRENCY,A.ACCRUAL_STATUS, A.CREDIT_LINE, A.POOL_CODE,"+ 
			  	"  A.SOURCE_ID, A.RECORD_TYPE, A.ORIGINAL_OUC, A.FINANCIAL_ATTRIBUTE_1, A.FINANCIAL_ATTRIBUTE_2,A.FINANCIAL_ATTRIBUTE_3,"+
			  	" B.PRODUCT,B.GL_PRODUCT,B.OUC_OVERRIDE,B.OUC_PRODUCT,B.TENOR_APPLICATION_CODE,"+
		   		" B.TENOR_CODE_START,B.TENOR_CODE_REM,B.FRL_LINE_BS,B.FRL_LINE_PL,B.MRL_LINE,"+
			 	" (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL=A.BS_GL AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK)AS BSGL_DESCRIPTION,"+
			 	" (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL=A.PL_GL AND COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK)AS PL_DESCRIPTION,"+
			 	" (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC=A.ORIGINAL_OUC )AS OUC_DESCRIPTION,"+
			 	" (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY= A.COUNTRY AND LE_BOOK =A.LE_BOOK AND ACCOUNT_OFFICER = A.ACCOUNT_OFFICER)AS ACCOUNT_OFFICER_NAME,"+
			 	" (SELECT FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_LINE=B.FRL_LINE_BS)AS FRL_BS_DESCRIPTION,"+
			 	" (SELECT FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_LINE=B.FRL_LINE_PL)AS FRL_PL_DESCRIPTION,"+
			 	" (SELECT MRL_DESCRIPTION FROM MRL_LINES WHERE MRL_LINE=B.MRL_LINE)AS MRL_DESCRIPTION,"+
				" (SELECT PRODUCT_DESCRIPTION FROM  PRODUCT_CODES WHERE PRODUCT=B.PRODUCT)AS PRODUCT_DESCRIPTION,"+
				" (SELECT TENOR_DESCRIPTION FROM  TENOR_BUCKETS WHERE TENOR_CODE=B.TENOR_CODE_START AND TENOR_APPLICATION_CODE=B.TENOR_APPLICATION_CODE )AS TENOR_CODE_START_DESCRIPTION,"+
			   	" (SELECT TENOR_DESCRIPTION FROM  TENOR_BUCKETS WHERE TENOR_CODE=B.TENOR_CODE_REM AND TENOR_APPLICATION_CODE=B.TENOR_APPLICATION_CODE)AS TENOR_CODE_REM_DESCRIPTION,"+
			   	" (SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_TAB=8 AND NUM_SUB_TAB=B.TENOR_APPLICATION_CODE)AS TENOR_APPCODE_DESCRIPTION,"+
				" RTRIM(LTRIM(format(A.EOP_BALANCE_FCY,'N2'))) as EOP_BALANCE_FCY,"+ 
				" RTRIM(LTRIM(format(A.PROFIT_LOSS_LCY,'N2'))) as PROFIT_LOSS_LCY,"+
				" RTRIM(LTRIM(format(A.EOP_BALANCE_LCY,'N2'))) as EOP_BALANCE_LCY,"+
			 	" RTRIM(LTRIM(format(A.AVG_BALANCE_DR_LCY,'N2'))) as AVG_BALANCE_DR_LCY," +
				" RTRIM(LTRIM(format(A.AVG_BALANCE_CR_LCY,'N2'))) as AVG_BALANCE_CR_LCY,"+
				" RTRIM(LTRIM(format(A.FLOATING_POOL_DR_LCY,'N2'))) as FLOATING_POOL_DR_LCY," +
				" RTRIM(LTRIM(format(A.FLOATING_POOL_CR_LCY,'N2'))) as FLOATING_POOL_CR_LCY,"+
				" RTRIM(LTRIM(format(A.CORRES_POOL_DR_LCY,'N2'))) as CORRES_POOL_DR_LCY," +
				" RTRIM(LTRIM(format(A.CORRES_POOL_CR_LCY,'N2'))) as CORRES_POOL_CR_LCY,"+
				" RTRIM(LTRIM(format(A.RESERVE_ASSET_COST_LCY,'N2'))) as RESERVE_ASSET_COST_LCY," +
				" RTRIM(LTRIM(format(B.MGT_TAX_LCY,'N2'))) as MGT_TAX_LCY "+
			" FROM FIN_MTH_BALANCES A LEFT JOIN FIN_MTH_MAPPINGS B ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "+
			" WHERE A.SEQUENCE_FM= '"+dObj.getSequenceFm()+"' AND A.YEAR_MONTH='"+dObj.getYearMonth()+"'AND A.COUNTRY='"+dObj.getCountry()+"'AND A.LE_BOOK='"+dObj.getLeBook()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpFinMthBalanceMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForFinMthBalance Exception :   ");
			return null;
		}
	}	
}
