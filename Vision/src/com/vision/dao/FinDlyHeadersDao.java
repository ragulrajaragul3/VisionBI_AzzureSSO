package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyAuditVb;
import com.vision.vb.FinDlyBalancesVb;
import com.vision.vb.FinDlyHeadersVb;

public class FinDlyHeadersDao extends AbstractDao<FinDlyHeadersVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyHeadersVb finDlyHeadersVb = new FinDlyHeadersVb();
				finDlyHeadersVb.setCountry(rs.getString("COUNTRY"));
				finDlyHeadersVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyHeadersVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finDlyHeadersVb.setSequenceFd(rs.getString("SEQUENCE_FD"));
				finDlyHeadersVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyHeadersVb.setContractId(rs.getString("CONTRACT_ID"));
				finDlyHeadersVb.setVisionOuc(rs.getString("VISION_OUC"));
				finDlyHeadersVb.setCurrency(rs.getString("CURRENCY"));
				return finDlyHeadersVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinDlyHeadersVb finDlyHeadersVb = new FinDlyHeadersVb();
				finDlyHeadersVb.setCountry(rst.getString("COUNTRY"));
				finDlyHeadersVb.setLeBook(rst.getString("LE_BOOK"));
				finDlyHeadersVb.setYearMonth(rst.getString("YEAR_MONTH"));
				finDlyHeadersVb.setSequenceFd(rst.getString("SEQUENCE_FD"));
				finDlyHeadersVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				finDlyHeadersVb.setContractId(rst.getString("CONTRACT_ID"));
				finDlyHeadersVb.setVisionOuc(rst.getString("VISION_OUC"));
				finDlyHeadersVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				finDlyHeadersVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				finDlyHeadersVb.setBsGl(rst.getString("BS_GL"));
				finDlyHeadersVb.setBsGlDes(rst.getString("BsGl_Desc"));
				finDlyHeadersVb.setPlGl(rst.getString("PL_GL"));
				finDlyHeadersVb.setPlGlDes(rst.getString("PlGl_Desc"));
				finDlyHeadersVb.setVisionSbu(rst.getString("VISION_SBU"));
				finDlyHeadersVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
				finDlyHeadersVb.setCostCenter(rst.getString("COST_CENTER"));
				finDlyHeadersVb.setCurrency(rst.getString("CURRENCY"));
				finDlyHeadersVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				finDlyHeadersVb.setAccrualStatus(rst.getInt("ACCRUAL_STATUS"));
				finDlyHeadersVb.setCreditLine(rst.getString("CREDIT_LINE"));
				finDlyHeadersVb.setPoolCode(rst.getString("POOL_CODE"));
				finDlyHeadersVb.setSourceId(rst.getInt("SOURCE_ID"));
				finDlyHeadersVb.setRecordType(rst.getInt("RECORD_TYPE"));
				finDlyHeadersVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
				if(rst.getString("FINANCIAL_ATTRIBUTE_1")!=null){
					finDlyHeadersVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_1"));
				}else{
					finDlyHeadersVb.setFinancialAttribute2("");
				}
				if(rst.getString("FINANCIAL_ATTRIBUTE_2")!=null){
					finDlyHeadersVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
				}else{
					finDlyHeadersVb.setFinancialAttribute2("");
				}
				if(rst.getString("FINANCIAL_ATTRIBUTE_3")!=null){
					finDlyHeadersVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				}else{
					finDlyHeadersVb.setFinancialAttribute3("");
				}
				finDlyHeadersVb.setFrlLineBs(rst.getString("FRL_LINE_BS"));
				finDlyHeadersVb.setFrlLineBsDesc(rst.getString("FRL_BS_DESCRIPTION"));
				finDlyHeadersVb.setFrlLinePl(rst.getString("FRL_LINE_PL"));
				finDlyHeadersVb.setFrlLinePlDesc(rst.getString("FRL_PL_DESCRIPTION"));
				finDlyHeadersVb.setMrlLine(rst.getString("MRL_LINE"));
				finDlyHeadersVb.setMrlLineDesc(rst.getString("MRL_DESCRIPTION"));
				finDlyHeadersVb.setProduct(rst.getString("PRODUCT"));
				finDlyHeadersVb.setProductDesc(rst.getString("PRODUCT_DESCRIPTION"));
				finDlyHeadersVb.setGlProduct(rst.getString("GL_PRODUCT"));
				finDlyHeadersVb.setGlProductDesc(rst.getString("PRODUCT_DESCRIPTION"));
				if(rst.getString("OUC_OVERRIDE")!=null){
					finDlyHeadersVb.setOucOverride(rst.getString("OUC_OVERRIDE"));
				}else{
					finDlyHeadersVb.setOucOverride("");
				}
				if(!"".equalsIgnoreCase(finDlyHeadersVb.getOucOverride()) && finDlyHeadersVb.getOucOverride()!=null)
					finDlyHeadersVb.setOucOverrideDesc(rst.getString("OUC_DESCRIPTION"));
				if(rst.getString("OUC_PRODUCT")!=null){
					finDlyHeadersVb.setOucProduct(rst.getString("OUC_PRODUCT"));
				}else{
					finDlyHeadersVb.setOucProduct("");
				}
				if(!"".equalsIgnoreCase(finDlyHeadersVb.getOucProduct()) && finDlyHeadersVb.getOucProduct()!=null)
					finDlyHeadersVb.setOucProductDesc(rst.getString("OUC_DESCRIPTION"));
				finDlyHeadersVb.setBsGlDes(rst.getString("BSGL_DESCRIPTION"));
				finDlyHeadersVb.setPlGlDes(rst.getString("PL_DESCRIPTION"));
				finDlyHeadersVb.setAccountOfficerName(rst.getString("ACCOUNT_OFFICER_NAME"));
				return finDlyHeadersVb;
			}
		};
		return mapper;
	}	
	public RowMapper getMapperForAudit(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinDlyAuditVb finAuditVb = new FinDlyAuditVb();
				finAuditVb.setAdjRefSeq(rst.getString("AdjRefSeq"));
				finAuditVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				finAuditVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				finAuditVb.setContractId(rst.getString("CONTRACT_ID"));
				finAuditVb.setBsGl(rst.getString("BS_GL"));
				finAuditVb.setAccountOfficer(rst.getString("Account_Officer"));
				finAuditVb.setPlGl(rst.getString("PL_GL"));
				finAuditVb.setVisionOuc(rst.getString("VISION_OUC"));
				finAuditVb.setVisionSbu(rst.getString("VISION_SBU"));
				finAuditVb.setCostCenter(rst.getString("COST_CENTER"));
				finAuditVb.setCurrency(rst.getString("CURRENCY"));
				finAuditVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				finAuditVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
				finAuditVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
				finAuditVb.setCreditLine(rst.getString("CREDIT_LINE"));
				finAuditVb.setPoolCode(rst.getString("POOL_CODE"));
				finAuditVb.setSourceIdNt(rst.getInt("SOURCE_ID_NT"));
				finAuditVb.setSourceId(rst.getString("SOURCE_ID"));
				finAuditVb.setRecordTypeNt(rst.getInt("RECORD_TYPE_NT"));
				finAuditVb.setRecordType(rst.getString("RECORD_TYPE"));
				finAuditVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
				finAuditVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
				finAuditVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
				finAuditVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				return finAuditVb;
			}
		};
		return mapper;
	}	
	public RowMapper getMapperForBalances(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinDlyBalancesVb finBalVb = new FinDlyBalancesVb();
				finBalVb.setBalType(rst.getInt("bal_type"));
				finBalVb.setBalTypeDesc(rst.getString("balnce_type_desc"));
				finBalVb.setDrCrBalInd(rst.getInt("DR_CR_BAL_IND"));
				finBalVb.setBalance01(rst.getString("BALANCE_01"));
				finBalVb.setBalance02(rst.getString("BALANCE_02"));
				finBalVb.setBalance03(rst.getString("BALANCE_03"));
				finBalVb.setBalance04(rst.getString("BALANCE_04"));
				finBalVb.setBalance05(rst.getString("BALANCE_05"));
				finBalVb.setBalance06(rst.getString("BALANCE_06"));
				finBalVb.setBalance07(rst.getString("BALANCE_07"));
				finBalVb.setBalance08(rst.getString("BALANCE_08"));
				finBalVb.setBalance09(rst.getString("BALANCE_09"));
				finBalVb.setBalance10(rst.getString("BALANCE_10"));
				finBalVb.setBalance11(rst.getString("BALANCE_11"));
				finBalVb.setBalance12(rst.getString("BALANCE_12"));
				finBalVb.setBalance13(rst.getString("BALANCE_13"));
				finBalVb.setBalance14(rst.getString("BALANCE_14"));
				finBalVb.setBalance15(rst.getString("BALANCE_15"));
				finBalVb.setBalance16(rst.getString("BALANCE_16"));
				finBalVb.setBalance17(rst.getString("BALANCE_17"));
				finBalVb.setBalance18(rst.getString("BALANCE_18"));
				finBalVb.setBalance19(rst.getString("BALANCE_19"));
				finBalVb.setBalance20(rst.getString("BALANCE_20"));
				finBalVb.setBalance21(rst.getString("BALANCE_21"));
				finBalVb.setBalance22(rst.getString("BALANCE_22"));
				finBalVb.setBalance23(rst.getString("BALANCE_23"));
				finBalVb.setBalance24(rst.getString("BALANCE_24"));
				finBalVb.setBalance25(rst.getString("BALANCE_25"));
				finBalVb.setBalance26(rst.getString("BALANCE_26"));
				finBalVb.setBalance27(rst.getString("BALANCE_27"));
				finBalVb.setBalance28(rst.getString("BALANCE_28"));
				finBalVb.setBalance29(rst.getString("BALANCE_29"));
				finBalVb.setBalance30(rst.getString("BALANCE_30"));
				finBalVb.setBalance31(rst.getString("BALANCE_31"));
				finBalVb.setBalCcy01(rst.getString("Balance1"));
				finBalVb.setBalCcy02(rst.getString("Balance2"));
				finBalVb.setBalCcy03(rst.getString("Balance3"));
				finBalVb.setBalCcy04(rst.getString("Balance4"));
				finBalVb.setBalCcy05(rst.getString("Balance5"));
				finBalVb.setBalCcy06(rst.getString("Balance6"));
				finBalVb.setBalCcy07(rst.getString("Balance7"));
				finBalVb.setBalCcy08(rst.getString("Balance8"));
				finBalVb.setBalCcy09(rst.getString("Balance9"));
				finBalVb.setBalCcy10(rst.getString("Balance10"));
				finBalVb.setBalCcy11(rst.getString("Balance11"));
				finBalVb.setBalCcy12(rst.getString("Balance12"));
				finBalVb.setBalCcy13(rst.getString("Balance13"));
				finBalVb.setBalCcy14(rst.getString("Balance14"));
				finBalVb.setBalCcy15(rst.getString("Balance15"));
				finBalVb.setBalCcy16(rst.getString("Balance16"));
				finBalVb.setBalCcy17(rst.getString("Balance17"));
				finBalVb.setBalCcy18(rst.getString("Balance18"));
				finBalVb.setBalCcy19(rst.getString("Balance19"));
				finBalVb.setBalCcy20(rst.getString("Balance20"));
				finBalVb.setBalCcy21(rst.getString("Balance21"));
				finBalVb.setBalCcy22(rst.getString("Balance22"));
				finBalVb.setBalCcy23(rst.getString("Balance23"));
				finBalVb.setBalCcy24(rst.getString("Balance24"));
				finBalVb.setBalCcy25(rst.getString("Balance25"));
				finBalVb.setBalCcy26(rst.getString("Balance26"));
				finBalVb.setBalCcy27(rst.getString("Balance27"));
				finBalVb.setBalCcy28(rst.getString("Balance28"));
				finBalVb.setBalCcy29(rst.getString("Balance29"));
				finBalVb.setBalCcy30(rst.getString("Balance30"));
				finBalVb.setBalCcy31(rst.getString("Balance31"));
				return finBalVb;
			}
		};
		return mapper;
	}
	public List<FinDlyHeadersVb> getQueryPopupResults(FinDlyHeadersVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select COUNTRY," +
			"LE_BOOK, YEAR_MONTH, SEQUENCE_FD," +
			"CUSTOMER_ID, CONTRACT_ID," +
			"VISION_OUC, CURRENCY From FIN_DLY_HEADERS TAppr ");
		try
		{
			
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getYearMonth()))
			{
				params.addElement(dObj.getYearMonth());
				CommonUtils.addToQuery("TAppr.YEAR_MONTH = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getSequenceFd()))
			{
				params.addElement(dObj.getSequenceFd());
				CommonUtils.addToQuery("TAppr.SEQUENCE_FD = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GL_ENRICH_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement("%" + dObj.getContractId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CONTRACT_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				params.addElement("%" + dObj.getOfficeAccount().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OFFICE_ACCOUNT) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement("%" + dObj.getBsGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BS_GL) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getPlGl()))
			{
				params.addElement("%" + dObj.getPlGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_OUC) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement("%" + dObj.getVisionSbu().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_SBU) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_OFFICER) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCostCenter()))
			{
				params.addElement("%" + dObj.getCostCenter().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COST_CENTER) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getMisCurrency()))
			{
				params.addElement("%" + dObj.getMisCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MIS_CURRENCY) like ?", strBufApprove);
			}
			if (dObj.getAccrualStatus()!=-1)
			{
				params.addElement(dObj.getAccrualStatus());
				CommonUtils.addToQuery("TAppr.ACCRUAL_STATUS = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCreditLine()))
			{
				params.addElement("%" + dObj.getCreditLine().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CREDIT_LINE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.POOL_CODE) like ?", strBufApprove);
			}
			if (dObj.getSourceId()!=-1)
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (dObj.getRecordType()!=-1)
			{
				params.addElement(dObj.getRecordType());
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalOuc()))
			{
				params.addElement("%" + dObj.getOriginalOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ORIGINAL_OUC) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFinancialAttribute1()))
			{
				params.addElement("%" + dObj.getFinancialAttribute1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FINANCIAL_ATTRIBUTE_1) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFinancialAttribute2()))
			{
				params.addElement("%" + dObj.getFinancialAttribute2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FINANCIAL_ATTRIBUTE_2) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFinancialAttribute3()))
			{
				params.addElement("%" + dObj.getFinancialAttribute3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FINANCIAL_ATTRIBUTE_3) like ?", strBufApprove);
			}
			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, SEQUENCE_FD";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
			
		}catch(Exception ex){
			
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}	
	public List<FinDlyHeadersVb> getQueryResults(FinDlyHeadersVb dObj){
		setServiceDefaults();
		List<FinDlyHeadersVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.SEQUENCE_FD," +
			"TAppr.CUSTOMER_ID, TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID," +
			"TAppr.BS_GL,(select gl_description from gl_codes where vision_gl = TAppr.BS_GL AND country = TAppr.COUNTRY and le_book = TAppr.LE_BOOK) as BsGl_Desc ,TAppr.PL_GL,(select gl_description from gl_codes where vision_gl = TAppr.PL_GL AND country = TAppr.COUNTRY and le_book = TAppr.LE_BOOK) as PlGl_Desc, TAppr.VISION_OUC," +
			"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, TAppr.COST_CENTER," +
			"TAppr.CURRENCY, TAppr.MIS_CURRENCY,TAppr.Account_Officer, TAppr.Office_Account, (select Ao_name from account_officers where country= TAppr.COUNTRY and le_book =TAppr.le_book and Account_officer = TAppr.Account_Officer)as Account_Officer_name, " +
			"TAppr.ACCRUAL_STATUS_NT," +
			"TAppr.ACCRUAL_STATUS, TAppr.CREDIT_LINE, TAppr.POOL_CODE," +
			"TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT," +
			"TAppr.RECORD_TYPE, TAppr.ORIGINAL_OUC, TAppr.FINANCIAL_ATTRIBUTE_1," +
			"TAppr.FINANCIAL_ATTRIBUTE_2, TAppr.FINANCIAL_ATTRIBUTE_3," +
			"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
			" (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL=TAppr.BS_GL AND COUNTRY=TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK)AS BSGL_DESCRIPTION,"+
			" (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL=TAppr.PL_GL AND COUNTRY=TAppr.COUNTRY AND LE_BOOK=TAppr.LE_BOOK)AS PL_DESCRIPTION,"+
			" (SELECT OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC=TAppr.ORIGINAL_OUC )AS OUC_DESCRIPTION,"+
			" (SELECT AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY= TAppr.COUNTRY AND LE_BOOK =TAppr.LE_BOOK AND ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER)AS ACCOUNT_OFFICER_NAME,"+
			" (SELECT FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_LINE=B.FRL_LINE_BS)AS FRL_BS_DESCRIPTION,B.FRL_LINE_BS,B.FRL_LINE_PL,B.MRL_LINE,B.PRODUCT,B.GL_PRODUCT,B.OUC_OVERRIDE,B.OUC_PRODUCT,"+
			" (SELECT FRL_DESCRIPTION FROM FRL_LINES WHERE FRL_LINE=B.FRL_LINE_PL)AS FRL_PL_DESCRIPTION,"+
			" (SELECT MRL_DESCRIPTION FROM MRL_LINES WHERE MRL_LINE=B.MRL_LINE)AS MRL_DESCRIPTION,"+
			" (SELECT PRODUCT_DESCRIPTION FROM  PRODUCT_CODES WHERE PRODUCT=B.PRODUCT)AS PRODUCT_DESCRIPTION"+
			" FROM FIN_DLY_HEADERS TAppr LEFT JOIN FIN_DLY_MAPPINGS B ON TAppr.SEQUENCE_FD=B.SEQUENCE_FD AND TAppr.YEAR_MONTH=B.YEAR_MONTH AND TAppr.COUNTRY=B.COUNTRY AND TAppr.LE_BOOK=B.LE_BOOK " + 
			" Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.YEAR_MONTH = ?  And TAppr.SEQUENCE_FD = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new Integer(dObj.getSequenceFd());	//[SEQUENCE_FD]
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	public List<FinDlyAuditVb> getQueryResultsForAudit(FinDlyHeadersVb dObj)
	{

		List<FinDlyAuditVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQuery = new String("Select "+
			"(cast(TAppr.ADJ_SEQUENCE as nvarchar(6))+' - '+ TAppr.ADJ_REFERENCE) as AdjRefSeq, TAppr.CUSTOMER_ID," +
			"TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID, TAppr.BS_GL," +
			"TAppr.PL_GL, TAppr.VISION_OUC, TAppr.CURRENCY,TAppr.Account_Officer, " +
			"TAppr.MIS_CURRENCY, TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
			"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT,TAppr.VISION_SBU, TAppr.COST_CENTER," +
			"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
			"TAppr.ORIGINAL_OUC, TAppr.FINANCIAL_ATTRIBUTE_1," +
			"TAppr.FINANCIAL_ATTRIBUTE_2, TAppr.FINANCIAL_ATTRIBUTE_3" +
			" From FIN_DLY_AUDIT TAppr " + 
			"Where TAppr.ADJ_SEQUENCE!=0 AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.SEQUENCE_FD = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new Integer(dObj.getSequenceFd());	//[SEQUENCE_FD]


		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),objParams,getMapperForAudit());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForAudit Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	public List<FinDlyBalancesVb> getQueryResultsForBalnces(FinDlyHeadersVb dObj)
	{

		List<FinDlyBalancesVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		String strQuery = new String("select bal_type," +
				"(select num_subtab_description from num_sub_tab where num_sub_tab = bal_type and num_tab = 24)as balnce_type_desc,  " +
				" case dr_cr_bal_ind when 1 then 'Dr' when 2 then 'Cr' when 0 then 'NA' end, RTRIM(LTRIM(format(balance_01,'N2'))) as balance_01,RTRIM(LTRIM(format(balance_02,'N2'))) as balance_02,RTRIM(LTRIM(format(balance_03,'N2'))) as balance_03,RTRIM(LTRIM(format(balance_04,'N2'))) as balance_04,RTRIM(LTRIM(format((balance_01*rate_01),'N2'))) as Balance1,RTRIM(LTRIM(format((balance_02*rate_02),'N2'))) as Balance2,RTRIM(LTRIM(format((balance_03*rate_03),'N2'))) as Balance3,RTRIM(LTRIM(format((balance_04*rate_04),'N2'))) as Balance4 " +
				",RTRIM(LTRIM(format(balance_05,'N2'))) as balance_05,RTRIM(LTRIM(format(balance_06,'N2'))) as balance_06,RTRIM(LTRIM(format(balance_07,'N2'))) as balance_07,RTRIM(LTRIM(format(balance_08,'N2'))) as balance_08,RTRIM(LTRIM(format(balance_09,'N2'))) as balance_09,RTRIM(LTRIM(format(balance_10,'N2'))) as balance_10,RTRIM(LTRIM(format(balance_11,'N2'))) as balance_11,RTRIM(LTRIM(format(balance_12,'N2'))) as balance_12,RTRIM(LTRIM(format(balance_13,'N2'))) as balance_13,RTRIM(LTRIM(format(balance_14,'N2'))) as balance_14,RTRIM(LTRIM(format(balance_15,'N2'))) as balance_15"+
				",RTRIM(LTRIM(format((balance_05*rate_05),'N2'))) as Balance5,RTRIM(LTRIM(format((balance_06*rate_06),'N2'))) as Balance6,RTRIM(LTRIM(format((balance_07*rate_07),'N2'))) as Balance7,RTRIM(LTRIM(format((balance_08*rate_08),'N2'))) as Balance8,RTRIM(LTRIM(format((balance_09*rate_09),'N2'))) as Balance9,RTRIM(LTRIM(format((balance_10*rate_10),'N2'))) as Balance10,RTRIM(LTRIM(format((balance_11*rate_11),'N2'))) as Balance11,RTRIM(LTRIM(format((balance_12*rate_12),'N2'))) as Balance12,RTRIM(LTRIM(format((balance_13*rate_13),'N2'))) as Balance13,RTRIM(LTRIM(format((balance_14*rate_14),'N2'))) as Balance14,RTRIM(LTRIM(format((balance_15*rate_15),'N2'))) as Balance15"+
				",RTRIM(LTRIM(format(balance_16,'N2'))) as balance_16,RTRIM(LTRIM(format(balance_17,'N2'))) as balance_17,RTRIM(LTRIM(format(balance_18,'N2'))) as balance_18,RTRIM(LTRIM(format(balance_19,'N2'))) as balance_19,RTRIM(LTRIM(format(balance_20,'N2'))) as balance_20,RTRIM(LTRIM(format(balance_21,'N2'))) as balance_21,RTRIM(LTRIM(format(balance_22,'N2'))) as balance_22,RTRIM(LTRIM(format(balance_23,'N2'))) as balance_23,RTRIM(LTRIM(format(balance_24,'N2'))) as balance_24,RTRIM(LTRIM(format(balance_25,'N2'))) as balance_25,RTRIM(LTRIM(format(balance_26,'N2'))) as balance_26"+
				",RTRIM(LTRIM(format((balance_16*rate_16),'N2'))) as Balance16,RTRIM(LTRIM(format((balance_17*rate_17),'N2'))) as Balance17,RTRIM(LTRIM(format((balance_18*rate_18),'N2'))) as Balance18,RTRIM(LTRIM(format((balance_19*rate_19),'N2'))) as Balance19,RTRIM(LTRIM(format((balance_20*rate_20),'N2'))) as Balance20,RTRIM(LTRIM(format((balance_21*rate_21),'N2'))) as Balance21,RTRIM(LTRIM(format((balance_22*rate_22),'N2'))) as Balance22,RTRIM(LTRIM(format((balance_23*rate_23),'N2'))) as Balance23,RTRIM(LTRIM(format((balance_24*rate_24),'N2'))) as Balance24,RTRIM(LTRIM(format((balance_25*rate_25),'N2'))) as Balance25,RTRIM(LTRIM(format((balance_26*rate_26),'N2'))) as Balance26"+
				",RTRIM(LTRIM(format(balance_27,'N2'))) as balance_27,RTRIM(LTRIM(format(balance_28,'N2'))) as balance_28,RTRIM(LTRIM(format(balance_29,'N2'))) as balance_29,RTRIM(LTRIM(format(balance_30,'N2'))) as balance_30,RTRIM(LTRIM(format(balance_31,'N2'))) as balance_31, DR_CR_BAL_IND"+	
				",RTRIM(LTRIM(format((balance_27*rate_27),'N2'))) as Balance27,RTRIM(LTRIM(format((balance_28*rate_28),'N2'))) as Balance28,RTRIM(LTRIM(format((balance_29*rate_29),'N2'))) as Balance29,RTRIM(LTRIM(format((balance_30*rate_30),'N2'))) as Balance30,RTRIM(LTRIM(format((balance_31*rate_31),'N2'))) as Balance31"+
				" from fin_dly_balances TAppr, currency_rates_daily t2" + 
				" Where TAppr.country = t2.country and TAppr.le_book = t2.le_book  and TAppr.year_month = t2.year_month and t2.currency = ? and  TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.SEQUENCE_FD = ? ");

			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCurrency());	//[SEQUENCE_FD]
			objParams[1] = new String(dObj.getCountry());	//[COUNTRY]
			objParams[2] = new String(dObj.getLeBook());	//[LE_BOOK]
			objParams[3] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
			objParams[4] = new Integer(dObj.getSequenceFd());	//[SEQUENCE_FD]
			
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),objParams,getMapperForBalances());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForAudit Exception :   ");
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
}