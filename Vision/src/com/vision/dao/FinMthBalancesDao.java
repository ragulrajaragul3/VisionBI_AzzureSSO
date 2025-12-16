package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinMthBalancesVb;
import com.vision.vb.FinMthMappingsVb;
import com.vision.vb.FinAdjPostingsVb;

public class FinMthBalancesDao extends AbstractDao<FinMthBalancesVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
				finMthBalancesVb.setCountry(rs.getString("COUNTRY"));
				finMthBalancesVb.setLeBook(rs.getString("LE_BOOK"));
				finMthBalancesVb.setYearMonth(rs.getString("YEAR_MONTH"));
				finMthBalancesVb.setSequenceFm(rs.getString("SEQUENCE_FM"));
				finMthBalancesVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finMthBalancesVb.setContractId(rs.getString("CONTRACT_ID"));
				finMthBalancesVb.setVisionOuc(rs.getString("VISION_OUC"));
				return finMthBalancesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
				finMthBalancesVb.setCountry(rst.getString("COUNTRY"));
				finMthBalancesVb.setLeBook(rst.getString("LE_BOOK"));
				finMthBalancesVb.setYearMonth(rst.getString("YEAR_MONTH"));
				finMthBalancesVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
				finMthBalancesVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				finMthBalancesVb.setContractId(rst.getString("CONTRACT_ID"));
				finMthBalancesVb.setVisionOuc(rst.getString("VISION_OUC"));
				finMthBalancesVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
				finMthBalancesVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				finMthBalancesVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				finMthBalancesVb.setBsGl(rst.getString("BS_GL"));
				finMthBalancesVb.setPlGl(rst.getString("PL_GL"));
				finMthBalancesVb.setVisionSbu(rst.getString("VISION_SBU"));
				finMthBalancesVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
				finMthBalancesVb.setCostCenter(rst.getString("COST_CENTER"));
				finMthBalancesVb.setCurrency(rst.getString("CURRENCY"));
				finMthBalancesVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				finMthBalancesVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
				finMthBalancesVb.setCreditLine(rst.getString("CREDIT_LINE"));
				finMthBalancesVb.setPoolCode(rst.getString("POOL_CODE"));
				finMthBalancesVb.setSourceId(rst.getString("SOURCE_ID"));
				finMthBalancesVb.setRecordType(rst.getString("RECORD_TYPE"));
				finMthBalancesVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
				finMthBalancesVb.setOriginalOucDesc(rst.getString("OUC_DESCRIPTION"));
				finMthBalancesVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
				finMthBalancesVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
				finMthBalancesVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
				finMthBalancesVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
				finMthBalancesVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
				finMthBalancesVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
				finMthBalancesVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
				finMthBalancesVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
				finMthBalancesVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
				finMthBalancesVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
				if(rst.getString("FINANCIAL_ATTRIBUTE_1")!=null){
					finMthBalancesVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
				}else{
					finMthBalancesVb.setFinancialAttribute1("");
				}
				if(rst.getString("FINANCIAL_ATTRIBUTE_2")!=null){
					finMthBalancesVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
				}else{
					finMthBalancesVb.setFinancialAttribute2("");
				}
				if(rst.getString("FINANCIAL_ATTRIBUTE_3")!=null){
					finMthBalancesVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				}else{
					finMthBalancesVb.setFinancialAttribute3("");
				}
				if(rst.getString("FRL_LINE_BS")!=null){
					finMthBalancesVb.setFrlLineBs(rst.getString("FRL_LINE_BS"));
				}else{
					finMthBalancesVb.setFrlLineBs("");
				}
				if(rst.getString("FRL_BS_DESCRIPTION")!=null){
					finMthBalancesVb.setFrlLineBsDesc(rst.getString("FRL_BS_DESCRIPTION"));
				}else{
					finMthBalancesVb.setFrlLineBsDesc("");
				}
				if(rst.getString("FRL_LINE_PL")!=null){
					finMthBalancesVb.setFrlLinePl(rst.getString("FRL_LINE_PL"));
				}else{
					finMthBalancesVb.setFrlLinePl("");
				}
				if(rst.getString("FRL_PL_DESCRIPTION")!=null){
					finMthBalancesVb.setFrlLinePlDesc(rst.getString("FRL_PL_DESCRIPTION"));
				}else{
					finMthBalancesVb.setFrlLinePlDesc("");	
				}
				finMthBalancesVb.setMrlLine(rst.getString("MRL_LINE"));
				finMthBalancesVb.setMrlLineDesc(rst.getString("MRL_DESCRIPTION"));
				finMthBalancesVb.setProduct(rst.getString("PRODUCT"));
				finMthBalancesVb.setProductDesc(rst.getString("PRODUCT_DESCRIPTION"));
				finMthBalancesVb.setGlProduct(rst.getString("GL_PRODUCT"));
				finMthBalancesVb.setGlProductDesc(rst.getString("PRODUCT_DESCRIPTION"));
				if(rst.getString("OUC_OVERRIDE")!=null){
					finMthBalancesVb.setOucOverride(rst.getString("OUC_OVERRIDE"));
				}else{
					finMthBalancesVb.setOucOverride("");
				}
				if(!"".equalsIgnoreCase(finMthBalancesVb.getOucOverride()) && finMthBalancesVb.getOucOverride()!=null)
					finMthBalancesVb.setOucOverrideDesc(rst.getString("OUC_DESCRIPTION"));
				if(rst.getString("OUC_PRODUCT")!=null){
					finMthBalancesVb.setOucProduct(rst.getString("OUC_PRODUCT"));
				}else{
					finMthBalancesVb.setOucProduct("");
				}
				if(!"".equalsIgnoreCase(finMthBalancesVb.getOucProduct()) && finMthBalancesVb.getOucProduct()!=null)
					finMthBalancesVb.setOucProductDesc(rst.getString("OUC_DESCRIPTION"));
				finMthBalancesVb.setMgtTaxLcy(rst.getString("MGT_TAX_LCY"));
				finMthBalancesVb.setTenorApplicationCode(rst.getString("TENOR_APPLICATION_CODE"));
				finMthBalancesVb.setTenorCodeStart(rst.getString("TENOR_CODE_START"));
				finMthBalancesVb.setTenorCodeRem(rst.getString("TENOR_CODE_REM"));
				finMthBalancesVb.setTenorApplicationCodeDesc(rst.getString("TENOR_APPCODE_DESCRIPTION"));
				finMthBalancesVb.setTenorCodeStartDesc(rst.getString("TENOR_CODE_START_DESCRIPTION"));
				finMthBalancesVb.setTenorCodeRemDesc(rst.getString("TENOR_CODE_REM_DESCRIPTION"));
				finMthBalancesVb.setBsGlDes(rst.getString("BSGL_DESCRIPTION"));
				finMthBalancesVb.setPlGlDes(rst.getString("PL_DESCRIPTION"));
				finMthBalancesVb.setAccountOfficerName(rst.getString("ACCOUNT_OFFICER_NAME"));
				return finMthBalancesVb;
			}
		};
		return mapper;
	}
	public RowMapper getFinMthBalancesMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
				finMthBalancesVb.setCountry(rst.getString("COUNTRY"));
				finMthBalancesVb.setLeBook(rst.getString("LE_BOOK"));
				finMthBalancesVb.setYearMonth(rst.getString("YEAR_MONTH"));
				finMthBalancesVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
				finMthBalancesVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				finMthBalancesVb.setContractId(rst.getString("CONTRACT_ID"));
				finMthBalancesVb.setVisionOuc(rst.getString("VISION_OUC"));
				finMthBalancesVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
				finMthBalancesVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				finMthBalancesVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				finMthBalancesVb.setBsGl(rst.getString("BS_GL"));
				finMthBalancesVb.setPlGl(rst.getString("PL_GL"));
				finMthBalancesVb.setVisionSbu(rst.getString("VISION_SBU"));
				finMthBalancesVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
				finMthBalancesVb.setCostCenter(rst.getString("COST_CENTER"));
				finMthBalancesVb.setCurrency(rst.getString("CURRENCY"));
				finMthBalancesVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				finMthBalancesVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
				finMthBalancesVb.setCreditLine(rst.getString("CREDIT_LINE"));
				finMthBalancesVb.setPoolCode(rst.getString("POOL_CODE"));
				finMthBalancesVb.setSourceId(rst.getString("SOURCE_ID"));
				finMthBalancesVb.setRecordType(rst.getString("RECORD_TYPE"));
				finMthBalancesVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
				finMthBalancesVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
				finMthBalancesVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
				finMthBalancesVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
				finMthBalancesVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
				finMthBalancesVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
				finMthBalancesVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
				finMthBalancesVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
				finMthBalancesVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
				finMthBalancesVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
				finMthBalancesVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
				finMthBalancesVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_1"));
				finMthBalancesVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
				finMthBalancesVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				return finMthBalancesVb;
			}
		};
		return mapper;
	}
		
	public RowMapper getMapperFinAdjPosting(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				FinMthBalancesVb finMthBalancesVb = new FinMthBalancesVb();
				finMthBalancesVb.setCountry(rst.getString("COUNTRY").trim());
				finMthBalancesVb.setLeBook(rst.getString("LE_BOOK").trim());
				finMthBalancesVb.setYearMonth(rst.getString("YEAR_MONTH"));
				finMthBalancesVb.setSequenceFm(rst.getString("SEQUENCE_FM"));
				finMthBalancesVb.setCustomerId(rst.getString("CUSTOMER_ID").trim());
				finMthBalancesVb.setContractId(rst.getString("CONTRACT_ID").trim());
				finMthBalancesVb.setVisionOuc(rst.getString("VISION_OUC").trim());
				finMthBalancesVb.setCustomerIdMgt(rst.getString("CUSTOMER_ID_MGT"));
				finMthBalancesVb.setOfficeAccount(rst.getString("OFFICE_ACCOUNT"));
				finMthBalancesVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				finMthBalancesVb.setBsGl(rst.getString("BS_GL"));
				finMthBalancesVb.setPlGl(rst.getString("PL_GL"));
				finMthBalancesVb.setVisionSbuAt(rst.getInt("VISION_SBU_AT"));
				finMthBalancesVb.setVisionSbu(rst.getString("VISION_SBU"));
				finMthBalancesVb.setAccountOfficer(rst.getString("ACCOUNT_OFFICER"));
				finMthBalancesVb.setCostCenter(rst.getString("COST_CENTER"));
				finMthBalancesVb.setCurrency(rst.getString("CURRENCY"));
				finMthBalancesVb.setMisCurrency(rst.getString("MIS_CURRENCY"));
				finMthBalancesVb.setAccrualStatusNt(rst.getInt("ACCRUAL_STATUS_NT"));
				finMthBalancesVb.setAccrualStatus(rst.getString("ACCRUAL_STATUS"));
				finMthBalancesVb.setCreditLine(rst.getString("CREDIT_LINE"));
				finMthBalancesVb.setPoolCode(rst.getString("POOL_CODE"));
				finMthBalancesVb.setSourceIdNt(rst.getInt("SOURCE_ID_NT"));
				finMthBalancesVb.setSourceId(rst.getString("SOURCE_ID"));
				finMthBalancesVb.setRecordTypeNt(rst.getInt("RECORD_TYPE_NT"));
				finMthBalancesVb.setRecordType(rst.getString("RECORD_TYPE"));
				finMthBalancesVb.setOriginalOuc(rst.getString("ORIGINAL_OUC"));
				finMthBalancesVb.setProfitLossLcy(rst.getString("PROFIT_LOSS_LCY"));
				finMthBalancesVb.setEopBalanceFcy(rst.getString("EOP_BALANCE_FCY"));
				finMthBalancesVb.setEopBalanceLcy(rst.getString("EOP_BALANCE_LCY"));
				finMthBalancesVb.setAvgBalanceDrLcy(rst.getString("AVG_BALANCE_DR_LCY"));
				finMthBalancesVb.setAvgBalanceCrLcy(rst.getString("AVG_BALANCE_CR_LCY"));
				finMthBalancesVb.setFloatingPoolDrLcy(rst.getString("FLOATING_POOL_DR_LCY"));
				finMthBalancesVb.setFloatingPoolCrLcy(rst.getString("FLOATING_POOL_CR_LCY"));
				finMthBalancesVb.setCorresPoolDrLcy(rst.getString("CORRES_POOL_DR_LCY"));
				finMthBalancesVb.setCorresPoolCrLcy(rst.getString("CORRES_POOL_CR_LCY"));
				finMthBalancesVb.setReserveAssetCostLcy(rst.getString("RESERVE_ASSET_COST_LCY"));
				finMthBalancesVb.setFinancialAttribute1(rst.getString("FINANCIAL_ATTRIBUTE_1"));
				finMthBalancesVb.setFinancialAttribute2(rst.getString("FINANCIAL_ATTRIBUTE_2"));
				finMthBalancesVb.setFinancialAttribute3(rst.getString("FINANCIAL_ATTRIBUTE_3"));
				finMthBalancesVb.setInternalStatus(rst.getInt("INTERNAL_STATUS"));
				finMthBalancesVb.setDateLastModified(rst.getString("DATE_LAST_MODIFIED"));
				finMthBalancesVb.setDateCreation(rst.getString("DATE_CREATION"));
				finMthBalancesVb.setBsGlDes(rst.getString("BsGl_Desc"));
				finMthBalancesVb.setPlGlDes(rst.getString("PlGl_Desc"));
				finMthBalancesVb.setAccountOfficerName(rst.getString("Account_Officer_name"));
				return finMthBalancesVb;
			}
		};
		return mapper;
	}	
	public List<FinMthBalancesVb> getQueryPopupResults(FinMthBalancesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select COUNTRY," +
			"LE_BOOK, YEAR_MONTH, SEQUENCE_FM," +
			"CUSTOMER_ID, CONTRACT_ID," +
			"VISION_OUC From FIN_MTH_BALANCES TAppr ");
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
			if (ValidationUtil.isValid(dObj.getSequenceFm()))
			{
				params.addElement(dObj.getSequenceFm());
				CommonUtils.addToQuery("TAppr.SEQUENCE_FM = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerIdMgt()))
			{
				params.addElement("%" + dObj.getCustomerIdMgt().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID_MGT) like ?", strBufApprove);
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
			if (ValidationUtil.isValid(dObj.getAccrualStatus()) && !"-1".equalsIgnoreCase(dObj.getAccrualStatus()))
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
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRecordType()) && !"-1".equalsIgnoreCase(dObj.getRecordType()))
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
			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, SEQUENCE_FM";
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
	public List<FinMthBalancesVb> getQueryResults(FinMthBalancesVb dObj, int intStatus){
		setServiceDefaults();
		List<FinMthBalancesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("SELECT A.COUNTRY, A.LE_BOOK, A.YEAR_MONTH, A.SEQUENCE_FM, A.CUSTOMER_ID, A.CUSTOMER_ID_MGT,"+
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
				" FROM FIN_MTH_BALANCES A LEFT JOIN FIN_MTH_MAPPINGS B ON A.SEQUENCE_FM=B.SEQUENCE_FM AND A.YEAR_MONTH=B.YEAR_MONTH AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK " + 
				"Where A.COUNTRY = ?  And A.LE_BOOK = ?  And A.YEAR_MONTH = ?  And A.SEQUENCE_FM = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getSequenceFm());	//[SEQUENCE_FM]
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}	
	public List<FinMthBalancesVb> getQueryResultsForPostings(FinMthMappingsVb dObj){
		List<FinMthBalancesVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("Select COUNTRY," +
				"LE_BOOK, YEAR_MONTH, SEQUENCE_FM," +
				"CUSTOMER_ID, CUSTOMER_ID_MGT, OFFICE_ACCOUNT, GL_ENRICH_ID, CONTRACT_ID," +
				"BS_GL,(select gl_description from gl_codes where vision_gl = TAppr.BS_GL AND country = TAppr.COUNTRY and le_book = TAppr.LE_BOOK) as BsGl_Desc ," +
				"PL_GL,(select gl_description from gl_codes where vision_gl = TAppr.PL_GL AND country = TAppr.COUNTRY and le_book = TAppr.LE_BOOK) as PlGl_Desc, VISION_OUC," +
				"VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER,(select Ao_name from account_officers where country= TAppr.COUNTRY and le_book =TAppr.le_book and Account_officer = TAppr.Account_Officer) as Account_Officer_name, " +
				"COST_CENTER, CURRENCY, MIS_CURRENCY," +
				"ACCRUAL_STATUS_NT, ACCRUAL_STATUS," +
				"CREDIT_LINE, POOL_CODE, SOURCE_ID_NT," +
				"SOURCE_ID, RECORD_TYPE_NT, RECORD_TYPE, ORIGINAL_OUC, " +
				"RTRIM(LTRIM(format(PROFIT_LOSS_LCY,'N2'))) as PROFIT_LOSS_LCY , RTRIM(LTRIM(format(EOP_BALANCE_FCY,'N2'))) as EOP_BALANCE_FCY ," +
				"RTRIM(LTRIM(format(EOP_BALANCE_LCY,'N2'))) as EOP_BALANCE_LCY, RTRIM(LTRIM(format(AVG_BALANCE_DR_LCY,'N2'))) as AVG_BALANCE_DR_LCY ," +
				"RTRIM(LTRIM(format(AVG_BALANCE_CR_LCY,'N2'))) as AVG_BALANCE_CR_LCY , RTRIM(LTRIM(format(FLOATING_POOL_DR_LCY,'N2'))) as FLOATING_POOL_DR_LCY," +
				"RTRIM(LTRIM(format(FLOATING_POOL_CR_LCY,'N2'))) as FLOATING_POOL_CR_LCY , RTRIM(LTRIM(format(CORRES_POOL_DR_LCY,'N2'))) as CORRES_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(CORRES_POOL_CR_LCY,'N2'))) as CORRES_POOL_CR_LCY , RTRIM(LTRIM(format(RESERVE_ASSET_COST_LCY,'N2'))) as RESERVE_ASSET_COST_LCY ," +
				"FINANCIAL_ATTRIBUTE_1, FINANCIAL_ATTRIBUTE_2,FINANCIAL_ATTRIBUTE_3,"+
				"INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"Format(DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From FIN_MTH_BALANCES TAppr " + 
				"Where COUNTRY = ? AND LE_BOOK = ? AND YEAR_MONTH = ? AND SEQUENCE_FM = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getYearMonth());	//[YEAR_MONTH]
		objParams[3] = new String(dObj.getSequenceFm());	//[SEQUENCE_FM]
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperFinAdjPosting());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<FinMthBalancesVb> getBalancesMappingsResults(FinAdjPostingsVb dObj, FinMthMappingsVb vObjectMapp,FinMthBalancesVb vobjBalancesVb, String strOffsetRecordType){
		if(strOffsetRecordType == null || strOffsetRecordType.isEmpty())
			strOffsetRecordType = "4";
		else
			strOffsetRecordType = strOffsetRecordType + ",4";		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.SEQUENCE_FM," +
				"TAppr.CUSTOMER_ID, TAppr.CUSTOMER_ID_MGT, TAppr.OFFICE_ACCOUNT, TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID," +
				"TAppr.BS_GL, TAppr.PL_GL, TAppr.VISION_OUC," +
				"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, TAppr.ACCOUNT_OFFICER," +
				"TAppr.COST_CENTER, TAppr.CURRENCY, TAppr.MIS_CURRENCY," +
				"TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC, " +
				"RTRIM(LTRIM(format(PROFIT_LOSS_LCY,'N5'))) as PROFIT_LOSS_LCY ," +
				"RTRIM(LTRIM(format(EOP_BALANCE_FCY,'N5'))) as EOP_BALANCE_FCY ," +
				"RTRIM(LTRIM(format(EOP_BALANCE_LCY,'N5'))) as EOP_BALANCE_LCY ," +
				"RTRIM(LTRIM(format(AVG_BALANCE_DR_LCY,'N5'))) as AVG_BALANCE_DR_LCY ," +
				"RTRIM(LTRIM(format(AVG_BALANCE_CR_LCY,'N5'))) as AVG_BALANCE_CR_LCY ," +
				"RTRIM(LTRIM(format(FLOATING_POOL_DR_LCY,'N5'))) as FLOATING_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(FLOATING_POOL_CR_LCY,'N5'))) as FLOATING_POOL_CR_LCY ," +
				"RTRIM(LTRIM(format(CORRES_POOL_DR_LCY,'N5'))) as CORRES_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(CORRES_POOL_CR_LCY,'N5'))) as CORRES_POOL_CR_LCY ," +
				"RTRIM(LTRIM(format(RESERVE_ASSET_COST_LCY,'N5'))) as RESERVE_ASSET_COST_LCY ," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2,TAppr.FINANCIAL_ATTRIBUTE_3,"+
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From FIN_MTH_BALANCES TAppr, FIN_MTH_MAPPINGS FMM " + 
				"Where FMM.COUNTRY=TAppr.COUNTRY AND TAppr.LE_BOOK = FMM.LE_BOOK AND TAppr.YEAR_MONTH = FMM.YEAR_MONTH AND TAppr.SEQUENCE_FM = FMM.SEQUENCE_FM AND " +
				" TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.RECORD_TYPE NOT IN ("+strOffsetRecordType+") ");

		try
		{
			params.addElement(dObj.getCountry());	//[COUNTRY]
			params.addElement(dObj.getLeBook());	//[LE_BOOK]
			params.addElement(dObj.getYearMonth());	//[YEAR_MONTH]
			logger.info("Executing approved query");
			if (ValidationUtil.isValid(dObj.getSequenceFm()))
			{
				params.addElement(dObj.getSequenceFm());
				CommonUtils.addToQuery("TAppr.SEQUENCE_FM = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerIdMgt()))
			{
				params.addElement("%" + dObj.getCustomerIdMgt().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID_MGT) like ?", strBufApprove);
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
			if (ValidationUtil.isValid(dObj.getAccrualStatus()) && !"-1".equalsIgnoreCase(dObj.getAccrualStatus()))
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
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRecordType()) && !"-1".equalsIgnoreCase(dObj.getRecordType()))
			{
				params.addElement(dObj.getRecordType());
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalOuc()))
			{
				params.addElement("%" + dObj.getOriginalOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ORIGINAL_OUC) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getProfitLossLcy()))
			{
				params.addElement(dObj.getProfitLossLcy());
				CommonUtils.addToQuery("TAppr.PROFIT_LOSS_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getEopBalanceFcy()))
			{
				params.addElement(dObj.getEopBalanceFcy());
				CommonUtils.addToQuery("TAppr.EOP_BALANCE_FCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getEopBalanceLcy()))
			{
				params.addElement(dObj.getEopBalanceLcy());
				CommonUtils.addToQuery("TAppr.EOP_BALANCE_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAvgBalanceDrLcy()))
			{
				params.addElement(dObj.getAvgBalanceDrLcy());
				CommonUtils.addToQuery("TAppr.AVG_BALANCE_DR_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAvgBalanceCrLcy()))
			{
				params.addElement(dObj.getAvgBalanceCrLcy());
				CommonUtils.addToQuery("TAppr.AVG_BALANCE_CR_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFloatingPoolDrLcy()))
			{
				params.addElement(dObj.getFloatingPoolDrLcy());
				CommonUtils.addToQuery("TAppr.FLOATING_POOL_DR_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getFloatingPoolCrLcy()))
			{
				params.addElement(dObj.getFloatingPoolCrLcy());
				CommonUtils.addToQuery("TAppr.FLOATING_POOL_CR_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCorresPoolDrLcy()))
			{
				params.addElement(dObj.getCorresPoolDrLcy());
				CommonUtils.addToQuery("TAppr.CORRES_POOL_DR_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCorresPoolCrLcy()))
			{
				params.addElement(dObj.getCorresPoolCrLcy());
				CommonUtils.addToQuery("TAppr.CORRES_POOL_CR_LCY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getReserveAssetCostLcy()))
			{
				params.addElement(dObj.getReserveAssetCostLcy());
				CommonUtils.addToQuery("TAppr.RESERVE_ASSET_COST_LCY = ?", strBufApprove);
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
			if (ValidationUtil.isValid(vObjectMapp.getFrlLineBs()))
			{
				params.addElement(vObjectMapp.getFrlLineBs());
				CommonUtils.addToQuery("FMM.FRL_LINE_BS = ?", strBufApprove);
			}

			//check if the column [FRL_LINE_PL] should be included in the query
			if (ValidationUtil.isValid(vObjectMapp.getFrlLinePl()))
			{
				params.addElement(vObjectMapp.getFrlLinePl());
				CommonUtils.addToQuery("FMM.FRL_LINE_PL = ?", strBufApprove);
			}

			//check if the column [MRL_LINE] should be included in the query
			if (ValidationUtil.isValid(vObjectMapp.getMrlLine()))
			{
				params.addElement(vObjectMapp.getMrlLine());
				CommonUtils.addToQuery("FMM.MRL_LINE = ?", strBufApprove);
			}

			//check if the column [PRODUCT] should be included in the query
			if (ValidationUtil.isValid(vObjectMapp.getProduct()))
			{
				params.addElement(vObjectMapp.getProduct());
				CommonUtils.addToQuery("FMM.PRODUCT = ?", strBufApprove);
			}

			//check if the column [GL_PRODUCT] should be included in the query
			if (ValidationUtil.isValid(vObjectMapp.getGlProduct()))
			{
				params.addElement(vObjectMapp.getGlProduct());
				CommonUtils.addToQuery("FMM.GL_PRODUCT = ?", strBufApprove);
			}

			//check if the column [OUC_OVERRIDE] should be included in the query
			if (ValidationUtil.isValid(vObjectMapp.getOucOverride()))
			{
				params.addElement(vObjectMapp.getOucOverride());
				CommonUtils.addToQuery("FMM.OUC_OVERRIDE = ?", strBufApprove);
			}

			//check if the column [OUC_PRODUCT] should be included in the query
			if (ValidationUtil.isValid(vObjectMapp.getOucProduct()))
			{
				params.addElement(vObjectMapp.getOucProduct() );
				CommonUtils.addToQuery("FMM.OUC_PRODUCT = ?", strBufApprove);
			}			
			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, SEQUENCE_FM";
			return getQueryPopupResults(vobjBalancesVb,new StringBuffer(),strBufApprove,new String(),orderBy,params,getFinMthBalancesMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			return null;
		}
	}
	
	public List<FinMthBalancesVb> getBalancesResults(FinAdjPostingsVb dObj, FinMthBalancesVb vobjBalancesVb, String strOffsetRecordType){
		vobjBalancesVb.setVerificationRequired(false);
		if(strOffsetRecordType == null || strOffsetRecordType.isEmpty())
			strOffsetRecordType = "4";
		else
			strOffsetRecordType = strOffsetRecordType + ",4";		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.YEAR_MONTH, TAppr.SEQUENCE_FM," +
				"TAppr.CUSTOMER_ID, TAppr.CUSTOMER_ID_MGT, TAppr.OFFICE_ACCOUNT, TAppr.GL_ENRICH_ID, TAppr.CONTRACT_ID," +
				"TAppr.BS_GL, TAppr.PL_GL, TAppr.VISION_OUC," +
				"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, TAppr.ACCOUNT_OFFICER," +
				"TAppr.COST_CENTER, TAppr.CURRENCY, TAppr.MIS_CURRENCY," +
				"TAppr.ACCRUAL_STATUS_NT, TAppr.ACCRUAL_STATUS," +
				"TAppr.CREDIT_LINE, TAppr.POOL_CODE, TAppr.SOURCE_ID_NT," +
				"TAppr.SOURCE_ID, TAppr.RECORD_TYPE_NT, TAppr.RECORD_TYPE," +
				"TAppr.ORIGINAL_OUC, " +
				"RTRIM(LTRIM(format(PROFIT_LOSS_LCY,'N5'))) as PROFIT_LOSS_LCY ," +
				"RTRIM(LTRIM(format(EOP_BALANCE_FCY,'N5'))) as EOP_BALANCE_FCY ," +
				"RTRIM(LTRIM(format(EOP_BALANCE_LCY,'N5'))) as EOP_BALANCE_LCY ," +
				"RTRIM(LTRIM(format(AVG_BALANCE_DR_LCY,'N5'))) as AVG_BALANCE_DR_LCY ," +
				"RTRIM(LTRIM(format(AVG_BALANCE_CR_LCY,'N5'))) as AVG_BALANCE_CR_LCY ," +
				"RTRIM(LTRIM(format(FLOATING_POOL_DR_LCY,'N5'))) as FLOATING_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(FLOATING_POOL_CR_LCY,'N5'))) as FLOATING_POOL_CR_LCY ," +
				"RTRIM(LTRIM(format(CORRES_POOL_DR_LCY,'N5'))) as CORRES_POOL_DR_LCY ," +
				"RTRIM(LTRIM(format(CORRES_POOL_CR_LCY,'N5'))) as CORRES_POOL_CR_LCY ," +
				"RTRIM(LTRIM(format(RESERVE_ASSET_COST_LCY,'N5'))) as RESERVE_ASSET_COST_LCY ," +
				"TAppr.FINANCIAL_ATTRIBUTE_1, TAppr.FINANCIAL_ATTRIBUTE_2,TAppr.FINANCIAL_ATTRIBUTE_3,"+
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From FIN_MTH_BALANCES TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.YEAR_MONTH = ? AND TAppr.RECORD_TYPE NOT IN ("+strOffsetRecordType+") ");
		try
		{
			params.addElement(dObj.getCountry());	//[COUNTRY]
			params.addElement(dObj.getLeBook());	//[LE_BOOK]
			params.addElement(dObj.getYearMonth());	//[YEAR_MONTH]
			logger.info("Executing approved query");
			if (ValidationUtil.isValid(dObj.getSequenceFm()) && dObj.getSequenceFm()!=null)
			{
				params.addElement(dObj.getSequenceFm());
				CommonUtils.addToQuery("TAppr.SEQUENCE_FM = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerIdMgt()))
			{
				params.addElement("%" + dObj.getCustomerIdMgt().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CUSTOMER_ID_MGT) like ?", strBufApprove);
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
			if (ValidationUtil.isValid(dObj.getAccrualStatus()) && !"-1".equalsIgnoreCase(dObj.getAccrualStatus()))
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
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getRecordType()) && !"-1".equalsIgnoreCase(dObj.getRecordType()))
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
			
			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR_MONTH, SEQUENCE_FM";
			return getQueryPopupResults(vobjBalancesVb,new StringBuffer(),strBufApprove,new String(),orderBy,params,getFinMthBalancesMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			return null;
		}
	}












}
