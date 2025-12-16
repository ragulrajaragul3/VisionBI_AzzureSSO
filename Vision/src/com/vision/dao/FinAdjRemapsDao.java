package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinAdjRemapsVb;
import com.vision.vb.FrlMemoMappingsNewVb;
import com.vision.vb.VisionUsersVb;

public class FinAdjRemapsDao extends AbstractDao<FinAdjRemapsVb> {
	FinAdjFilterRemapsDao finAdjFilterRemapsDao;
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinAdjRemaps";
		serviceDesc = CommonUtils.getResourceManger().getString("finAdjRemaps");
		tableName = "FIN_ADJ_REMAPS";
		childTableName = "FIN_ADJ_REMAPS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjRemapsVb finAdjRemapsVb = new FinAdjRemapsVb();
				finAdjRemapsVb.setCountry(rs.getString("COUNTRY"));
				finAdjRemapsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjRemapsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjRemapsVb.setSupplement(rs.getString("SUPPLEMENT"));
				finAdjRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return finAdjRemapsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjRemapsVb finAdjRemapsVb = new FinAdjRemapsVb();
				if(rs.getString("COUNTRY")!=null)
					finAdjRemapsVb.setCountry(rs.getString("COUNTRY"));
				else
					finAdjRemapsVb.setCountry("");
				if(rs.getString("LE_BOOK")!=null)
					finAdjRemapsVb.setLeBook(rs.getString("LE_BOOK"));
				else
					finAdjRemapsVb.setLeBook("");
				if(rs.getString("ADJ_REFERENCE") != null)
					finAdjRemapsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				else
					finAdjRemapsVb.setAdjReference("");
				finAdjRemapsVb.setFaReasonCodeNt(rs.getInt("FA_REASON_CODE_NT"));
				finAdjRemapsVb.setFaReasonCode(rs.getInt("FA_REASON_CODE"));
				if(rs.getString("ORIGINATING_OUC")!=null)
					finAdjRemapsVb.setOriginatingOuc(rs.getString("ORIGINATING_OUC"));
				else
					finAdjRemapsVb.setOriginatingOuc("");
				
				if(rs.getString("OUC_DESCRIPTION")!=null)
					finAdjRemapsVb.setOriginatingOucDesc(rs.getString("OUC_DESCRIPTION"));
				else
					finAdjRemapsVb.setOriginatingOucDesc("");
				
				if(rs.getString("SUPPLEMENT") != null)
					finAdjRemapsVb.setSupplement(rs.getString("SUPPLEMENT"));
				else
					finAdjRemapsVb.setSupplement("");
				if(rs.getString("REMAP_CUSTOMER_ID_MGT")!=null)
					finAdjRemapsVb.setRemapCustomerIdMgt(rs.getString("REMAP_CUSTOMER_ID_MGT"));
				else
					finAdjRemapsVb.setRemapCustomerIdMgt("");
				if(rs.getString("REMAP_CUSTOMER_ID")!=null)
					finAdjRemapsVb.setRemapCustomerId(rs.getString("REMAP_CUSTOMER_ID"));
				else
					finAdjRemapsVb.setRemapCustomerId("");
				if(rs.getString("REMAP_GL_ENRICH_ID")!=null)
					finAdjRemapsVb.setRemapGlEnrichId(rs.getString("REMAP_GL_ENRICH_ID"));
				else
					finAdjRemapsVb.setRemapGlEnrichId("");
				if(rs.getString("REMAP_PL_GL")!= null)
					finAdjRemapsVb.setRemapPlGl(rs.getString("REMAP_PL_GL"));
				else
					finAdjRemapsVb.setRemapPlGl("");
				if(rs.getString("REMAP_BS_GL")!=null)
					finAdjRemapsVb.setRemapBsGl(rs.getString("REMAP_BS_GL"));
				else
					finAdjRemapsVb.setRemapBsGl("");
				if(rs.getString("REMAP_VISION_OUC")!=null)
					finAdjRemapsVb.setRemapVisionOuc(rs.getString("REMAP_VISION_OUC"));
				else
					finAdjRemapsVb.setRemapVisionOuc("");
				if(rs.getString("REMAP_VISION_SBU") != null){
					finAdjRemapsVb.setRemapVisionSbu(rs.getString("REMAP_VISION_SBU"));
				}else{
					finAdjRemapsVb.setRemapVisionSbu("");
				}
				if(rs.getString("REMAP_ACCOUNT_OFFICER")!=null)
					finAdjRemapsVb.setRemapAccountOfficer(rs.getString("REMAP_ACCOUNT_OFFICER"));
				else
					finAdjRemapsVb.setRemapAccountOfficer("");
				if(rs.getString("REMAP_COST_CENTER")!=null)
					finAdjRemapsVb.setRemapCostCenter(rs.getString("REMAP_COST_CENTER"));
				else
					finAdjRemapsVb.setRemapCostCenter("");
				if(rs.getString("REMAP_CONTRACT_ID")!=null)
					finAdjRemapsVb.setRemapContractId(rs.getString("REMAP_CONTRACT_ID"));
				else
					finAdjRemapsVb.setRemapContractId("");
				if(rs.getString("REMAP_OFFICE_ACCOUNT")!=null)
					finAdjRemapsVb.setRemapOfficeAccount(rs.getString("REMAP_OFFICE_ACCOUNT"));
				else
					finAdjRemapsVb.setRemapOfficeAccount("");
				if(rs.getString("REMAP_POOL_CODE")!=null)
					finAdjRemapsVb.setRemapPoolCode(rs.getString("REMAP_POOL_CODE"));
				else
					finAdjRemapsVb.setRemapPoolCode("");
				if(rs.getString("REMAP_FINANCIAL_ATTRIBUTE_1")!=null)
					finAdjRemapsVb.setRemapFinancialAttribute1(rs.getString("REMAP_FINANCIAL_ATTRIBUTE_1"));
				else
					finAdjRemapsVb.setRemapFinancialAttribute1("");
				if(rs.getString("REMAP_FINANCIAL_ATTRIBUTE_2")!=null)
					finAdjRemapsVb.setRemapFinancialAttribute2(rs.getString("REMAP_FINANCIAL_ATTRIBUTE_2"));
				else
					finAdjRemapsVb.setRemapFinancialAttribute2("");
				if(rs.getString("REMAP_FINANCIAL_ATTRIBUTE_3")!=null)
					finAdjRemapsVb.setRemapFinancialAttribute3(rs.getString("REMAP_FINANCIAL_ATTRIBUTE_3"));
				else
					finAdjRemapsVb.setRemapFinancialAttribute3("");
				if(rs.getString("FINANCIALS_MONTHLY")!=null)
					finAdjRemapsVb.setFinancialsMonthly(rs.getString("FINANCIALS_MONTHLY"));
				else
					finAdjRemapsVb.setFinancialsMonthly("");
				if(rs.getString("FINANCIALS_DAILY")!=null)
					finAdjRemapsVb.setFinancialsDaily(rs.getString("FINANCIALS_DAILY"));
				else
					finAdjRemapsVb.setFinancialsDaily("");
				if(rs.getString("FINANCIALS_HISTORY")!=null)
					finAdjRemapsVb.setFinancialsHistory(rs.getString("FINANCIALS_HISTORY"));
				else
					finAdjRemapsVb.setFinancialsHistory("");
				if(rs.getString("YEAR_MONTH_START")!=null)
					finAdjRemapsVb.setYearMonthStart(rs.getString("YEAR_MONTH_START"));
				else
					finAdjRemapsVb.setYearMonthStart("");
				if(rs.getString("YEAR_MONTH_END")!=null)
					finAdjRemapsVb.setYearMonthEnd(rs.getString("YEAR_MONTH_END"));
				else
					finAdjRemapsVb.setYearMonthEnd("");
				finAdjRemapsVb.setPostedStatusAt(rs.getInt("POSTED_STATUS_AT"));
				if(rs.getString("POSTED_STATUS") != null){
					finAdjRemapsVb.setPostedStatus(rs.getString("POSTED_STATUS"));
				}else{
					finAdjRemapsVb.setPostedStatus("");
				}				
				finAdjRemapsVb.setPostedDate(rs.getString("POSTED_DATE"));
				finAdjRemapsVb.setFinAdjRemapsStatusNt(rs.getInt("FIN_ADJ_REMAPS_STATUS_NT"));
				finAdjRemapsVb.setFinAdjRemapsStatus(rs.getInt("FIN_ADJ_REMAPS_STATUS"));
				finAdjRemapsVb.setDbStatus(rs.getInt("FIN_ADJ_REMAPS_STATUS"));
				finAdjRemapsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finAdjRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finAdjRemapsVb.setMaker(rs.getInt("MAKER"));
				finAdjRemapsVb.setVerifier(rs.getInt("VERIFIER"));
				finAdjRemapsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finAdjRemapsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finAdjRemapsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return finAdjRemapsVb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryErrorMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjRemapsVb finAdjRemapsVb = new FinAdjRemapsVb();
				finAdjRemapsVb.setCountry(rs.getString("COUNTRY"));
				finAdjRemapsVb.setLeBook(rs.getString("LE_BOOK"));
				finAdjRemapsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				finAdjRemapsVb.setErrorDesc(rs.getString("ERROR_DESC"));				
				return finAdjRemapsVb;
			}
		};
		return mapper;
	}
	public List<FinAdjRemapsVb> getQueryPopupResults(FinAdjRemapsVb dObj){
		Vector<Object> params = new Vector<Object>();
	
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, " + 
			" TAppr.ADJ_REFERENCE, TAppr.SUPPLEMENT, TAppr.RECORD_INDICATOR" + 
			" From FIN_ADJ_REMAPS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From FIN_ADJ_REMAPS_PEND TPend Where " + 
			" TAppr.COUNTRY = TPend.COUNTRY " + 
			" And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			" And TAppr.ADJ_REFERENCE = TPend.ADJ_REFERENCE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.COUNTRY, TPend.LE_BOOK, " + 
			" TPend.ADJ_REFERENCE, TPend.SUPPLEMENT, TPend.RECORD_INDICATOR " + 
			" From FIN_ADJ_REMAPS_PEND TPend ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAdjReference()))
			{
				params.addElement("%" + dObj.getAdjReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ADJ_REFERENCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ADJ_REFERENCE) like ?", strBufPending);
			}
			if (dObj.getFaReasonCode() != -1){
				params.addElement(dObj.getFaReasonCode());
				CommonUtils.addToQuery("TAppr.FA_REASON_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FA_REASON_CODE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOriginatingOuc()))
			{
				params.addElement("%" + dObj.getOriginatingOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.ORIGINATING_OUC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ORIGINATING_OUC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSupplement()))
			{
				params.addElement("%" + dObj.getSupplement().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SUPPLEMENT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SUPPLEMENT) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getYearMonthStart()))
			{
				params.addElement(new Integer(dObj.getYearMonthStart()));
				CommonUtils.addToQuery("TAppr.YEAR_MONTH_START = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR_MONTH_START = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getYearMonthEnd()))
			{
				params.addElement(new Integer(dObj.getYearMonthEnd()));
				CommonUtils.addToQuery("TAppr.YEAR_MONTH_END = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR_MONTH_END = ?", strBufPending);
			}
			if (dObj.getRecordIndicator() != -1)
			{
				if (dObj.getRecordIndicator() > 3)
				{
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}
				else
				{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			if (dObj.getFinAdjRemapsStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFinAdjRemapsStatus()));
				CommonUtils.addToQuery("TAppr.FIN_ADJ_REMAPS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIN_ADJ_REMAPS_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRemapCustomerIdMgt()))
			{
				params.addElement("%" + dObj.getRemapCustomerIdMgt() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_CUSTOMER_ID_MGT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_CUSTOMER_ID_MGT LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRemapCustomerId()))
			{
				params.addElement("%" + dObj.getRemapCustomerId() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_CUSTOMER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_CUSTOMER_ID LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getRemapGlEnrichId()))
			{
				params.addElement("%" + dObj.getRemapGlEnrichId() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_GL_ENRICH_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_GL_ENRICH_ID LIKE ?", strBufPending);
			}
			//check if the column [REMAP_PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapPlGl()))
			{
				params.addElement("%" + dObj.getRemapPlGl() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_PL_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_PL_GL LIKE ?", strBufPending);
			}
			//check if the column [REMAP_BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapBsGl()))
			{
				params.addElement("%" + dObj.getRemapBsGl() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_BS_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_BS_GL LIKE ?", strBufPending);
			}
			//check if the column [REMAP_VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapVisionOuc()))
			{
				params.addElement("%" + dObj.getRemapVisionOuc() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_VISION_OUC LIKE ?", strBufPending);
			}
			//check if the column [REMAP_VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getRemapVisionSbu()))
			{
				params.addElement("%" + dObj.getRemapVisionSbu() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_VISION_SBU LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_VISION_SBU LIKE ?", strBufPending);
			}
			//check if the column [REMAP_ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapAccountOfficer()))
			{
				params.addElement("%" + dObj.getRemapAccountOfficer() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_ACCOUNT_OFFICER LIKE ?", strBufPending);
			}
			//check if the column [REMAP_COST_CENTER] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapCostCenter()))
			{
				params.addElement("%" + dObj.getRemapCostCenter() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_COST_CENTER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_COST_CENTER LIKE ?", strBufPending);
			}
			//check if the column [REMAP_CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapContractId()))
			{
				params.addElement("%" + dObj.getRemapContractId() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_CONTRACT_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_CONTRACT_ID LIKE ?", strBufPending);
			}
			//check if the column [REMAP_OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapOfficeAccount()))
			{
				params.addElement("%" + dObj.getRemapOfficeAccount() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_OFFICE_ACCOUNT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_OFFICE_ACCOUNT LIKE ?", strBufPending);
			}
			//check if the column [REMAP_POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapPoolCode()))
			{
				params.addElement("%" + dObj.getRemapPoolCode() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_POOL_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_POOL_CODE LIKE ?", strBufPending);
			}
			//check if the column [REMAP_FINANCIAL_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapFinancialAttribute1()))
			{
				params.addElement("%" + dObj.getRemapFinancialAttribute1() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_FINANCIAL_ATTRIBUTE_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_FINANCIAL_ATTRIBUTE_1 LIKE ?", strBufPending);
			}
			//check if the column [REMAP_FINANCIAL_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapFinancialAttribute2()))
			{
				params.addElement("%" + dObj.getRemapFinancialAttribute2() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_FINANCIAL_ATTRIBUTE_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_FINANCIAL_ATTRIBUTE_2 LIKE ?", strBufPending);
			}
			//check if the column [REMAP_FINANCIAL_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getRemapFinancialAttribute3()))
			{
				params.addElement("%" + dObj.getRemapFinancialAttribute3() + "%");
				CommonUtils.addToQuery("TAppr.REMAP_FINANCIAL_ATTRIBUTE_3 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REMAP_FINANCIAL_ATTRIBUTE_3 LIKE ?", strBufPending);
			}
			
			//Update Restriction - UBA
			VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
			if(("Y".equalsIgnoreCase(visionUsersVb.getUpdateRestriction()))){
				if(ValidationUtil.isValid(visionUsersVb.getCountry())){
					CommonUtils.addToQuery("TAppr.COUNTRY||'-'||TAppr.LE_BOOK IN ("+visionUsersVb.getCountry()+") ", strBufApprove);
				}
			}
	}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
		String orderBy = " Order By COUNTRY, LE_BOOK, ADJ_REFERENCE, SUPPLEMENT";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<FinAdjRemapsVb> getQueryResults(FinAdjRemapsVb dObj, int intStatus){
		setServiceDefaults();
		List<FinAdjRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer(" SELECT tappr.country, tappr.le_book, tappr.adj_reference,     "+
				"        tappr.fa_reason_code_nt, tappr.fa_reason_code, tappr.originating_ouc, " + 
				" (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.ORIGINATING_OUC And OC.MIS_COUNTRY = tappr.country And OC.MIS_LE_BOOK = tappr.le_book) AS OUC_DESCRIPTION,  "+  
				"        tappr.supplement, tappr.remap_customer_id_mgt, tappr.remap_customer_id,"+
				"        tappr.remap_gl_enrich_id, tappr.remap_pl_gl, tappr.remap_bs_gl,        "+
				"        tappr.remap_vision_ouc, tappr.remap_vision_sbu,                        "+
				"        tappr.remap_account_officer, tappr.remap_cost_center,                  "+
				"        tappr.remap_contract_id, tappr.remap_office_account,                   "+
				"        tappr.remap_pool_code, tappr.remap_financial_attribute_1,              "+
				"        tappr.remap_financial_attribute_2, tappr.remap_financial_attribute_3,  "+
				"        tappr.financials_monthly, tappr.financials_daily,                      "+
				"        tappr.financials_history, tappr.year_month_start, tappr.year_month_end,"+
				"        tappr.posted_status_at, tappr.posted_status,  tappr.POSTED_DATE,       "+
				"        tappr.fin_adj_remaps_status_nt, tappr.fin_adj_remaps_status,           "+
				"        tappr.record_indicator_nt, tappr.record_indicator, tappr.maker,        "+
				"        tappr.verifier, tappr.internal_status,       "+
				 "	 	 Format(TAppr.date_last_modified, 'dd-MM-yyyy HH:mm:ss') date_last_modified, "+
				"        Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				"   	FROM fin_adj_remaps tappr                                           "+
				" Where tappr.COUNTRY = ?  And tappr.LE_BOOK = ?  And tappr.ADJ_REFERENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer(" SELECT tPend.country, tPend.le_book, tPend.adj_reference,    "+
				"        tPend.fa_reason_code_nt, tPend.fa_reason_code, tPend.originating_ouc,  "+
				" (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = tPend.ORIGINATING_OUC And OC.MIS_COUNTRY = tPend.country And OC.MIS_LE_BOOK = tPend.le_book) AS OUC_DESCRIPTION,  "+
				"        tPend.supplement, tPend.remap_customer_id_mgt, tPend.remap_customer_id,"+
				"        tPend.remap_gl_enrich_id, tPend.remap_pl_gl, tPend.remap_bs_gl,        "+
				"        tPend.remap_vision_ouc, tPend.remap_vision_sbu,                        "+
				"        tPend.remap_account_officer, tPend.remap_cost_center,                  "+
				"        tPend.remap_contract_id, tPend.remap_office_account,                   "+
				"        tPend.remap_pool_code, tPend.remap_financial_attribute_1,              "+
				"        tPend.remap_financial_attribute_2, tPend.remap_financial_attribute_3,  "+
				"        tPend.financials_monthly, tPend.financials_daily,                      "+
				"        tPend.financials_history, tPend.year_month_start, tPend.year_month_end,"+
				"        tPend.posted_status_at, tPend.posted_status,    tPend.POSTED_DATE,     "+
				"        tPend.fin_adj_remaps_status_nt, tPend.fin_adj_remaps_status,           "+
				"        tPend.record_indicator_nt, tPend.record_indicator, tPend.maker,        "+
				"        tPend.verifier, tPend.internal_status,       "+
				"	 	 Format(tPend.date_last_modified, 'dd-MM-yyyy HH:mm:ss') date_last_modified, "+
				"        Format(tPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				"   	FROM fin_adj_remaps_pend tPend                                           "+
				" Where tPend.COUNTRY = ?  And tPend.LE_BOOK = ?  And tPend.ADJ_REFERENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]
		try
		{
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
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	
	public List<FinAdjRemapsVb> getQueryResultsForReview(FinAdjRemapsVb dObj, int intStatus){
		
		setServiceDefaults();
		List<FinAdjRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer(" SELECT tappr.country, tappr.le_book, tappr.adj_reference,     "+
				"        tappr.fa_reason_code_nt, tappr.fa_reason_code, tappr.originating_ouc, " + 
				" (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = TAppr.ORIGINATING_OUC And OC.MIS_COUNTRY = tappr.country And OC.MIS_LE_BOOK = tappr.le_book) AS OUC_DESCRIPTION,  "+  
				"        tappr.supplement, tappr.remap_customer_id_mgt, tappr.remap_customer_id,"+
				"        tappr.remap_gl_enrich_id, tappr.remap_pl_gl, tappr.remap_bs_gl,        "+
				"        tappr.remap_vision_ouc, tappr.remap_vision_sbu,                        "+
				"        tappr.remap_account_officer, tappr.remap_cost_center,                  "+
				"        tappr.remap_contract_id, tappr.remap_office_account,                   "+
				"        tappr.remap_pool_code, tappr.remap_financial_attribute_1,              "+
				"        tappr.remap_financial_attribute_2, tappr.remap_financial_attribute_3,  "+
				"        tappr.financials_monthly, tappr.financials_daily,                      "+
				"        tappr.financials_history, tappr.year_month_start, tappr.year_month_end,"+
				"        tappr.posted_status_at, tappr.posted_status,  tappr.POSTED_DATE,       "+
				"        tappr.fin_adj_remaps_status_nt, tappr.fin_adj_remaps_status,           "+
				"        tappr.record_indicator_nt, tappr.record_indicator, tappr.maker,        "+
				"        tappr.verifier, tappr.internal_status,       "+
				 "	 	 Format(TAppr.date_last_modified, 'dd-MM-yyyy HH:mm:ss') date_last_modified, "+
				"        Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				"   	FROM fin_adj_remaps tappr                                           "+
				" Where tappr.COUNTRY = ?  And tappr.LE_BOOK = ?  And tappr.ADJ_REFERENCE = ? ");
		
		StringBuffer strQueryPend = new StringBuffer(" SELECT tPend.country, tPend.le_book, tPend.adj_reference,    "+
				"        tPend.fa_reason_code_nt, tPend.fa_reason_code, tPend.originating_ouc,  "+
				" (SELECT OUC_DESCRIPTION FROM OUC_CODES OC WHERE OC.VISION_OUC = tPend.ORIGINATING_OUC And OC.MIS_COUNTRY = tPend.country And OC.MIS_LE_BOOK = tPend.le_book) AS OUC_DESCRIPTION,  "+
				"        tPend.supplement, tPend.remap_customer_id_mgt, tPend.remap_customer_id,"+
				"        tPend.remap_gl_enrich_id, tPend.remap_pl_gl, tPend.remap_bs_gl,        "+
				"        tPend.remap_vision_ouc, tPend.remap_vision_sbu,                        "+
				"        tPend.remap_account_officer, tPend.remap_cost_center,                  "+
				"        tPend.remap_contract_id, tPend.remap_office_account,                   "+
				"        tPend.remap_pool_code, tPend.remap_financial_attribute_1,              "+
				"        tPend.remap_financial_attribute_2, tPend.remap_financial_attribute_3,  "+
				"        tPend.financials_monthly, tPend.financials_daily,                      "+
				"        tPend.financials_history, tPend.year_month_start, tPend.year_month_end,"+
				"        tPend.posted_status_at, tPend.posted_status,    tPend.POSTED_DATE,     "+
				"        tPend.fin_adj_remaps_status_nt, tPend.fin_adj_remaps_status,           "+
				"        tPend.record_indicator_nt, tPend.record_indicator, tPend.maker,        "+
				"        tPend.verifier, tPend.internal_status,       "+
				"	 	 Format(tPend.date_last_modified, 'dd-MM-yyyy HH:mm:ss') date_last_modified, "+
				"        Format(tPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				"   	FROM fin_adj_remaps_pend tPend                                           "+
				" Where tPend.COUNTRY = ?  And tPend.LE_BOOK = ?  And tPend.ADJ_REFERENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	
		objParams[1] = new String(dObj.getLeBook());	
		objParams[2] = new String(dObj.getAdjReference());	
		try
		{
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
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	
	@Override
	protected List<FinAdjRemapsVb> selectApprovedRecord(FinAdjRemapsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<FinAdjRemapsVb> doSelectPendingRecord(FinAdjRemapsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(FinAdjRemapsVb records){return records.getFinAdjRemapsStatus();}
	@Override
	protected void setStatus(FinAdjRemapsVb vObject,int status){vObject.setFinAdjRemapsStatus(status);}
	@Override
	protected int doInsertionAppr(FinAdjRemapsVb vObject){
		String query = "Insert Into FIN_ADJ_REMAPS( " + 
		" COUNTRY, LE_BOOK, ADJ_REFERENCE, FA_REASON_CODE_NT, FA_REASON_CODE, ORIGINATING_OUC, " + 
			" SUPPLEMENT, REMAP_CUSTOMER_ID_MGT, REMAP_CUSTOMER_ID, REMAP_GL_ENRICH_ID, " + 
			" REMAP_PL_GL, REMAP_BS_GL, REMAP_VISION_OUC, REMAP_VISION_SBU, REMAP_ACCOUNT_OFFICER, " + 
			" REMAP_COST_CENTER, REMAP_CONTRACT_ID, REMAP_OFFICE_ACCOUNT, REMAP_POOL_CODE, REMAP_FINANCIAL_ATTRIBUTE_1, " + 
			" REMAP_FINANCIAL_ATTRIBUTE_2, REMAP_FINANCIAL_ATTRIBUTE_3, FINANCIALS_MONTHLY, FINANCIALS_DAILY, " + 
			" FINANCIALS_HISTORY, YEAR_MONTH_START, YEAR_MONTH_END, POSTED_STATUS_AT, POSTED_STATUS, POSTED_DATE, " + 
			" FIN_ADJ_REMAPS_STATUS_NT, FIN_ADJ_REMAPS_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference(),
			 vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getOriginatingOuc(),
			 vObject.getSupplement(), vObject.getRemapCustomerIdMgt(),
			 vObject.getRemapCustomerId(), vObject.getRemapGlEnrichId(), vObject.getRemapPlGl(),
			 vObject.getRemapBsGl(), vObject.getRemapVisionOuc(), vObject.getRemapVisionSbu(),
			 vObject.getRemapAccountOfficer(), vObject.getRemapCostCenter(), vObject.getRemapContractId(),
			 vObject.getRemapOfficeAccount(), vObject.getRemapPoolCode(), vObject.getRemapFinancialAttribute1(),
			 vObject.getRemapFinancialAttribute2(), vObject.getRemapFinancialAttribute3(), vObject.getFinancialsMonthly(),
			 vObject.getFinancialsDaily(), vObject.getFinancialsHistory(), vObject.getYearMonthStart(),
			 vObject.getYearMonthEnd(), vObject.getPostedStatusAt(), vObject.getPostedStatus(), vObject.getPostedDate(),
			 vObject.getFinAdjRemapsStatusNt(), vObject.getFinAdjRemapsStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FinAdjRemapsVb vObject){
		String query = "Insert Into FIN_ADJ_REMAPS_PEND( " + 
		" COUNTRY, LE_BOOK, ADJ_REFERENCE, FA_REASON_CODE_NT, FA_REASON_CODE, ORIGINATING_OUC, " + 
			" SUPPLEMENT, REMAP_CUSTOMER_ID_MGT, REMAP_CUSTOMER_ID, REMAP_GL_ENRICH_ID, " + 
			" REMAP_PL_GL, REMAP_BS_GL, REMAP_VISION_OUC, REMAP_VISION_SBU, REMAP_ACCOUNT_OFFICER, " + 
			" REMAP_COST_CENTER, REMAP_CONTRACT_ID, REMAP_OFFICE_ACCOUNT, REMAP_POOL_CODE, REMAP_FINANCIAL_ATTRIBUTE_1, " + 
			" REMAP_FINANCIAL_ATTRIBUTE_2, REMAP_FINANCIAL_ATTRIBUTE_3, FINANCIALS_MONTHLY, FINANCIALS_DAILY, " + 
			" FINANCIALS_HISTORY, YEAR_MONTH_START, YEAR_MONTH_END, POSTED_STATUS_AT, POSTED_STATUS, POSTED_DATE, " + 
			" FIN_ADJ_REMAPS_STATUS_NT, FIN_ADJ_REMAPS_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference(),
			 vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getOriginatingOuc(),
			 vObject.getSupplement(), vObject.getRemapCustomerIdMgt(),
			 vObject.getRemapCustomerId(), vObject.getRemapGlEnrichId(), vObject.getRemapPlGl(),
			 vObject.getRemapBsGl(), vObject.getRemapVisionOuc(), vObject.getRemapVisionSbu(),
			 vObject.getRemapAccountOfficer(), vObject.getRemapCostCenter(), vObject.getRemapContractId(),
			 vObject.getRemapOfficeAccount(), vObject.getRemapPoolCode(), vObject.getRemapFinancialAttribute1(),
			 vObject.getRemapFinancialAttribute2(), vObject.getRemapFinancialAttribute3(), vObject.getFinancialsMonthly(),
			 vObject.getFinancialsDaily(), vObject.getFinancialsHistory(), vObject.getYearMonthStart(),
			 vObject.getYearMonthEnd(), vObject.getPostedStatusAt(), vObject.getPostedStatus(), vObject.getPostedDate(),
			 vObject.getFinAdjRemapsStatusNt(), vObject.getFinAdjRemapsStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(FinAdjRemapsVb vObject){
		String query = "Insert Into FIN_ADJ_REMAPS_PEND( " + 
		" COUNTRY, LE_BOOK, ADJ_REFERENCE, FA_REASON_CODE_NT, FA_REASON_CODE, ORIGINATING_OUC, " + 
			" SUPPLEMENT, REMAP_CUSTOMER_ID_MGT, REMAP_CUSTOMER_ID, REMAP_GL_ENRICH_ID, " + 
			" REMAP_PL_GL, REMAP_BS_GL, REMAP_VISION_OUC, REMAP_VISION_SBU, REMAP_ACCOUNT_OFFICER, " + 
			" REMAP_COST_CENTER, REMAP_CONTRACT_ID, REMAP_OFFICE_ACCOUNT, REMAP_POOL_CODE, REMAP_FINANCIAL_ATTRIBUTE_1, " + 
			" REMAP_FINANCIAL_ATTRIBUTE_2, REMAP_FINANCIAL_ATTRIBUTE_3, FINANCIALS_MONTHLY, FINANCIALS_DAILY, " + 
			" FINANCIALS_HISTORY, YEAR_MONTH_START, YEAR_MONTH_END, POSTED_STATUS_AT, POSTED_STATUS, POSTED_DATE, " + 
			" FIN_ADJ_REMAPS_STATUS_NT, FIN_ADJ_REMAPS_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, " + 
			" GetDate(),  " + 
			" CONVERT(datetime, ?, 103) )";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference(), 
			 vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getOriginatingOuc(), 
			 vObject.getSupplement(), vObject.getRemapCustomerIdMgt(), 
			 vObject.getRemapCustomerId(), vObject.getRemapGlEnrichId(), vObject.getRemapPlGl(), 
			 vObject.getRemapBsGl(), vObject.getRemapVisionOuc(), vObject.getRemapVisionSbu(), 
			 vObject.getRemapAccountOfficer(), vObject.getRemapCostCenter(), vObject.getRemapContractId(), 
			 vObject.getRemapOfficeAccount(), vObject.getRemapPoolCode(), vObject.getRemapFinancialAttribute1(), 
			 vObject.getRemapFinancialAttribute2(), vObject.getRemapFinancialAttribute3(), vObject.getFinancialsMonthly(), 
			 vObject.getFinancialsDaily(), vObject.getFinancialsHistory(), vObject.getYearMonthStart(), 
			 vObject.getYearMonthEnd(), vObject.getPostedStatusAt(), vObject.getPostedStatus(), vObject.getPostedDate(),
			 vObject.getFinAdjRemapsStatusNt(), vObject.getFinAdjRemapsStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FinAdjRemapsVb vObject){
		String query = "Update FIN_ADJ_REMAPS Set " + 
		" FA_REASON_CODE_NT = ?, FA_REASON_CODE = ?, ORIGINATING_OUC = ?, SUPPLEMENT = ?, REMAP_CUSTOMER_ID_MGT = ?, REMAP_CUSTOMER_ID = ?, REMAP_GL_ENRICH_ID = ?, " + 
		" REMAP_PL_GL = ?, REMAP_BS_GL = ?, REMAP_VISION_OUC = ?, REMAP_VISION_SBU = ?, REMAP_ACCOUNT_OFFICER = ?, " + 
		" REMAP_COST_CENTER = ?, REMAP_CONTRACT_ID = ?, REMAP_OFFICE_ACCOUNT = ?, REMAP_POOL_CODE = ?, " + 
		" REMAP_FINANCIAL_ATTRIBUTE_1 = ?, REMAP_FINANCIAL_ATTRIBUTE_2 = ?, REMAP_FINANCIAL_ATTRIBUTE_3 = ?, " + 
		" FINANCIALS_MONTHLY = ?, FINANCIALS_DAILY = ?, FINANCIALS_HISTORY = ?, YEAR_MONTH_START = ?, " + 
		" YEAR_MONTH_END = ?, POSTED_STATUS_AT = ?, POSTED_STATUS = ?, POSTED_DATE = ?, " +
		" FIN_ADJ_REMAPS_STATUS_NT = ?, FIN_ADJ_REMAPS_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		" Where COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And ADJ_REFERENCE = ? ";

		Object args[] = {vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getOriginatingOuc(),
		 vObject.getSupplement(), vObject.getRemapCustomerIdMgt(),
		 vObject.getRemapCustomerId(), vObject.getRemapGlEnrichId(), vObject.getRemapPlGl(),
		 vObject.getRemapBsGl(), vObject.getRemapVisionOuc(), vObject.getRemapVisionSbu(),
		 vObject.getRemapAccountOfficer(), vObject.getRemapCostCenter(), vObject.getRemapContractId(),
		 vObject.getRemapOfficeAccount(), vObject.getRemapPoolCode(), vObject.getRemapFinancialAttribute1(),
		 vObject.getRemapFinancialAttribute2(), vObject.getRemapFinancialAttribute3(), vObject.getFinancialsMonthly(),
		 vObject.getFinancialsDaily(), vObject.getFinancialsHistory(), vObject.getYearMonthStart(),
		 vObject.getYearMonthEnd(), vObject.getPostedStatusAt(), vObject.getPostedStatus(), vObject.getPostedDate(), 
		 vObject.getFinAdjRemapsStatusNt(), vObject.getFinAdjRemapsStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		 vObject.getCountry(), 
		 vObject.getLeBook(), 
		 vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	public int doUpdatePend(FinAdjRemapsVb vObject){
		String query = " Update FIN_ADJ_REMAPS_PEND Set " + 
		 " FA_REASON_CODE_NT = ?, FA_REASON_CODE = ?, ORIGINATING_OUC = ?, SUPPLEMENT = ?, REMAP_CUSTOMER_ID_MGT = ?, REMAP_CUSTOMER_ID = ?, REMAP_GL_ENRICH_ID = ?," +
		 " REMAP_PL_GL = ?, REMAP_BS_GL = ?, REMAP_VISION_OUC = ?, REMAP_VISION_SBU = ?, REMAP_ACCOUNT_OFFICER = ?," +
		 " REMAP_COST_CENTER = ?, REMAP_CONTRACT_ID = ?, REMAP_OFFICE_ACCOUNT = ?, REMAP_POOL_CODE = ?," +
		 " REMAP_FINANCIAL_ATTRIBUTE_1 = ?, REMAP_FINANCIAL_ATTRIBUTE_2 = ?, REMAP_FINANCIAL_ATTRIBUTE_3 = ?," +
		 " FINANCIALS_MONTHLY = ?, FINANCIALS_DAILY = ?, FINANCIALS_HISTORY = ?, YEAR_MONTH_START = ?," +
		 " YEAR_MONTH_END = ?, POSTED_STATUS_AT = ?, POSTED_STATUS = ?, POSTED_DATE = ?, " +
		 " FIN_ADJ_REMAPS_STATUS_NT = ?, FIN_ADJ_REMAPS_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		 " RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		 " Where COUNTRY = ? " +
		 " And LE_BOOK = ? " +
		 " And ADJ_REFERENCE = ? ";

		Object args[] = {vObject.getFaReasonCodeNt(), vObject.getFaReasonCode(), vObject.getOriginatingOuc(), 
		 vObject.getSupplement(), vObject.getRemapCustomerIdMgt(),   
		 vObject.getRemapCustomerId(), vObject.getRemapGlEnrichId(), vObject.getRemapPlGl(),   
		 vObject.getRemapBsGl(), vObject.getRemapVisionOuc(), vObject.getRemapVisionSbu(),   
		 vObject.getRemapAccountOfficer(), vObject.getRemapCostCenter(), vObject.getRemapContractId(),   
		 vObject.getRemapOfficeAccount(), vObject.getRemapPoolCode(), vObject.getRemapFinancialAttribute1(),   
		 vObject.getRemapFinancialAttribute2(), vObject.getRemapFinancialAttribute3(), vObject.getFinancialsMonthly(),   
		 vObject.getFinancialsDaily(), vObject.getFinancialsHistory(), vObject.getYearMonthStart(),   
		 vObject.getYearMonthEnd(), vObject.getPostedStatusAt(), vObject.getPostedStatus(), vObject.getPostedDate(), 
		 vObject.getFinAdjRemapsStatusNt(), vObject.getFinAdjRemapsStatus(),   
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),   
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		 vObject.getCountry(), 
		 vObject.getLeBook(), 
		 vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FinAdjRemapsVb vObject){
		String query = "Delete From FIN_ADJ_REMAPS Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FinAdjRemapsVb vObject){
		String query = "Delete From FIN_ADJ_REMAPS_PEND Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(FinAdjRemapsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " ADJ_REFERENCE:" + vObject.getAdjReference();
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
	protected String getAuditString(FinAdjRemapsVb vObject)
	{
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getCountry()))
				strAudit.append("COUNTRY"+auditDelimiterColVal+vObject.getCountry().trim());
			else
				strAudit.append("COUNTRY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getLeBook()))
				strAudit.append("LE_BOOK"+auditDelimiterColVal+vObject.getLeBook().trim());
			else
				strAudit.append("LE_BOOK"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAdjReference()))
				strAudit.append("ADJ_REFERNCE"+auditDelimiterColVal+vObject.getAdjReference().trim());
			else
				strAudit.append("ADJ_REFERNCE"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			strAudit.append("FA_REASON_CODE_NT"+auditDelimiterColVal+vObject.getFaReasonCodeNt());
			strAudit.append(auditDelimiter);
			
			strAudit.append("FA_REASON_CODE"+auditDelimiterColVal+vObject.getFaReasonCode());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getOriginatingOuc()))
				strAudit.append("ORIGINATING_OUC"+auditDelimiterColVal+vObject.getOriginatingOuc().trim());
			else
				strAudit.append("ORIGINATING_OUC"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getSupplement()))
				strAudit.append("SUPPLEMENT"+auditDelimiterColVal+vObject.getSupplement().trim());
			else
				strAudit.append("SUPPLEMENT"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapCustomerIdMgt()))
				strAudit.append("REMAP_CUSTOMER_ID_MGT"+auditDelimiterColVal+vObject.getRemapCustomerIdMgt().trim());
			else
				strAudit.append("REMAP_CUSTOMER_ID_MGT"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapCustomerId()))
				strAudit.append("REMAP_CUSTOMER_ID"+auditDelimiterColVal+vObject.getRemapCustomerId().trim());
			else
				strAudit.append("REMAP_CUSTOMER_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapGlEnrichId()))
				strAudit.append("REMAP_GL_ENRICH_ID"+auditDelimiterColVal+vObject.getRemapGlEnrichId().trim());
			else
				strAudit.append("REMAP_GL_ENRICH_ID"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapPlGl()))
				strAudit.append("REMAP_PL_GL"+auditDelimiterColVal+vObject.getRemapPlGl().trim());
			else
				strAudit.append("REMAP_PL_GL"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapBsGl()))
				strAudit.append("REMAP_BS_GL"+auditDelimiterColVal+vObject.getRemapBsGl().trim());
			else
				strAudit.append("REMAP_BS_GL"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapVisionOuc()))
				strAudit.append("REMAP_VISION_OUC"+auditDelimiterColVal+vObject.getRemapVisionOuc().trim());
			else
				strAudit.append("REMAP_VISION_OUC"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapVisionSbu()))
				strAudit.append("REMAP_VISION_SBU"+auditDelimiterColVal+vObject.getRemapVisionSbu().trim());
			else
				strAudit.append("REMAP_VISION_SBU"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapAccountOfficer()))
				strAudit.append("REMAP_ACCOUNT_OFFICERS"+auditDelimiterColVal+vObject.getRemapAccountOfficer().trim());
			else
				strAudit.append("REMAP_ACCOUNT_OFFICERS"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValidId(vObject.getRemapCostCenter()))
				strAudit.append("REMAP_COST_SEQUENCE"+auditDelimiterColVal+vObject.getRemapCostCenter().trim());
			else
				strAudit.append("REMAP_COST_SEQUENCE"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapContractId()))
				strAudit.append("REMAP_CONTRACT_ID"+auditDelimiterColVal+vObject.getRemapContractId().trim());
			else
				strAudit.append("REMAP_CONTRACT_ID"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapOfficeAccount()))
				strAudit.append("REMAP_OFFICE_ACCOUNT"+auditDelimiterColVal+vObject.getRemapOfficeAccount().trim());
			else
				strAudit.append("REMAP_OFFICE_ACCOUNT"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapPoolCode()))
				strAudit.append("REMAP_POOL_CODE"+auditDelimiterColVal+vObject.getRemapPoolCode().trim());
			else
				strAudit.append("REMAP_POOL_CODE"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapFinancialAttribute1()))
				strAudit.append("REMAP_FINANCIAL_ATTRIBUTE1"+auditDelimiterColVal+vObject.getRemapFinancialAttribute1().trim());
			else
				strAudit.append("REMAP_FINANCIAL_ATTRIBUTE1"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapFinancialAttribute2()))
				strAudit.append("REMAP_FIANCIAL_ATTRIBUTE2"+auditDelimiterColVal+vObject.getRemapFinancialAttribute2().trim());
			else
				strAudit.append("REMAP_FIANCIAL_ATTRIBUTE2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRemapFinancialAttribute3()))
				strAudit.append("REMAP_FINANCIAL_ATTRIBUTE3"+auditDelimiterColVal+vObject.getRemapFinancialAttribute3().trim());
			else
				strAudit.append("REMAP_FINANCIAL_ATTRIBUTE3"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getFinancialsMonthly()))
				strAudit.append("FINANCIAL_MONTHLY"+auditDelimiterColVal+vObject.getFinancialsMonthly().trim());
			else
				strAudit.append("FINANCIAL_MONTHLY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getFinancialsDaily()))
				strAudit.append("FINANCIALS_DAILY"+auditDelimiterColVal+vObject.getFinancialsDaily().trim());
			else
				strAudit.append("FINANCIALS_DAILY"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getFinancialsHistory()))
				strAudit.append("FINACIALS_HISTORY"+auditDelimiterColVal+vObject.getFinancialsHistory().trim());
			else
				strAudit.append("FINACIALS_HISTORY"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			strAudit.append("YEAR_MONTH_START"+auditDelimiterColVal+vObject.getYearMonthStart());
			strAudit.append(auditDelimiter);
			
			strAudit.append("YEAR_MONTH_END"+auditDelimiterColVal+vObject.getYearMonthEnd());
			strAudit.append(auditDelimiter);
			
			strAudit.append("POSTED_STATUS_AT"+auditDelimiterColVal+vObject.getPostedStatusAt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPostedStatus()))
				strAudit.append("POSTED_STATUS"+auditDelimiterColVal+vObject.getPostedStatus().trim());
			else
				strAudit.append("POSTED_STATUS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("FIN_ADJ_REMAPS_STATUS"+auditDelimiterColVal+vObject.getFinAdjRemapsStatus());
			strAudit.append(auditDelimiter);
			
			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			if(vObject.getRecordIndicator()== -1)
				vObject.setRecordIndicator(0);
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
			strAudit.append(auditDelimiter);
			strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
			strAudit.append(auditDelimiter);
			strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getDateLastModified()))
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());
			else
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getDateCreation()))
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());
			else
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");
				strAudit.append(auditDelimiter);
				
			strAudit.append(auditDelimiter);

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	
	@Transactional(rollbackForClassName={"java.lang.Exception"})
	public FinAdjRemapsVb callProcedureValidation(FinAdjRemapsVb vObject){
		CallableStatementCreator creator = new MyCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		return  (FinAdjRemapsVb) getJdbcTemplate().execute(creator, callBack);
	}
	class MyCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private FinAdjRemapsVb vObject = null;
		public MyCallableStatementCreator(FinAdjRemapsVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_FIN_ADJ_REMAP_VALIDATION(?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getCountry());     //Country
			cs.setString(2, vObject.getLeBook());     //LE Book
			cs.setString(3, vObject.getAdjReference());     //Adj_Reference
			cs.registerOutParameter(4, java.sql.Types.VARCHAR); // 20 or 30 status
			cs.registerOutParameter(5, java.sql.Types.VARCHAR); // (C-Completed, E-Error, P-Partial Completed(warning), F-Fatal(if table not available etc.))
			cs.registerOutParameter(6, java.sql.Types.VARCHAR); // Fatel Error Message
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
/*            ResultSet rs = cs.executeQuery();
        	vObject.setFinAdjRemapsStatus(cs.getInt(4));
 	        vObject.setProStatusDesc(cs.getString(5));
 	        vObject.setProFatelErrorDesc(cs.getString(6));
 	        rs.close();*/
			cs.execute();
        	vObject.setFinAdjRemapsStatus(cs.getInt(4));
 	        vObject.setProStatusDesc(cs.getString(5));
 	        vObject.setProFatelErrorDesc(cs.getString(6));
 	       /* List<FrlMemoMappingsNewVb> frlMemoMappinglst = new ArrayList<FrlMemoMappingsNewVb>();
 	       if(vObject.getFrlMemoMappingsNewVb()!= null && vObject.getFrlMemoMappingsNewVb().size() > 0){
				for(FrlMemoMappingsNewVb vObjMain : vObject.getFrlMemoMappingsNewVb()){
					vObjMain.setNewRecord(false);
					frlMemoMappinglst.add(vObjMain);
				}
				vObject.setFrlMemoMappingsNewVb(frlMemoMappinglst);
			}*/
            return vObject;
		}
	}
	public List<FinAdjRemapsVb> getQueryResultsForFinAdjErrors(FinAdjRemapsVb dObj)
	{
		List<FinAdjRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.ADJ_REFERENCE, TAppr.ERROR_DESC " +
			                                 " From FIN_ADJ_REMAPS_VAL_ERRORS TAppr " +
		                                    	" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.ADJ_REFERENCE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getAdjReference());	//[ADJ_REFERENCE]

		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getQueryErrorMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());			
			return null;
		}
	}
	@Override
	public ExceptionCode doApproveForTransaction(FinAdjRemapsVb vObject, boolean staticDelete) throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		setServiceDefaults();
		return doApproveRecord(vObject,staticDelete);
	}
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doValidateRecord(FinAdjRemapsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		try {
			return doValidateRecordForNonTrans(vObject);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Modify.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected ExceptionCode doValidateRecordForNonTrans(FinAdjRemapsVb vObject) throws RuntimeCustomException {
		List<FinAdjRemapsVb> collTemp = null;
		FinAdjRemapsVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = ((ArrayList<FinAdjRemapsVb>)collTemp).get(0);

			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public FinAdjFilterRemapsDao getFinAdjFilterRemapsDao() {
		return finAdjFilterRemapsDao;
	}
	public void setFinAdjFilterRemapsDao(FinAdjFilterRemapsDao finAdjFilterRemapsDao) {
		this.finAdjFilterRemapsDao = finAdjFilterRemapsDao;
	}
	
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(FinAdjRemapsVb vObject) throws RuntimeCustomException{
		List<FinAdjRemapsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		vObject.setMaker(intCurrentUserId);
		vObject.setRecordIndicator(1);
		vObject.setFinAdjRemapsStatus(10);
		vObject.setPostedStatus("N");
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0 ){
			int staticDeletionFlag = getStatus(((ArrayList<FinAdjRemapsVb>)collTemp).get(0));
			if (staticDeletionFlag == Constants.PASSIVATE){
				logger.info("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			else
			{
				logger.info("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);
		
		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			FinAdjRemapsVb vObjectLocal = ((ArrayList<FinAdjRemapsVb>)collTemp).get(0);
			if (vObjectLocal.getRecordIndicator() == 1){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			logger.error("Collection size is greater than zero - Duplicate record found");
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{
			// Try inserting the record
			vObject.setVerifier(0);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			vObject.setRecordIndicator(Constants.STATUS_UPDATE);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Fin Adj Hint insertion
		int	retValHint;
		List<FinAdjRemapsVb> collTempHint = null;
		collTempHint = selectApprovedRecordForHint(vObject);
		if (collTempHint == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTempHint = null;
		collTempHint = doSelectPendingRecordForHint(vObject);
		if (collTempHint == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTempHint.size() > 0)
		{
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{
			if(ValidationUtil.isValid(vObject.getDailyOracleHint()) || ValidationUtil.isValid(vObject.getMonthOracleHint()) || ValidationUtil.isValid(vObject.getHistoryOracleHint())){
				retValHint = doInsertionPendForHint(vObject);
				if (retValHint != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}	
			}
		}
		//FRL Memo Mapping Filter table insertion	
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb : vObject.getFrlMemoMappingsNewVb()){
			if(frlMemoMappingsNewVb.isChecked()){
				frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
				frlMemoMappingsNewVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinAdjFilterRemapsDao().doInsertRecordForNonTrans(frlMemoMappingsNewVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps - Add - Failed - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps - Add - Failed - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(FinAdjRemapsVb vObject) throws RuntimeCustomException {
		List<FinAdjRemapsVb> collTemp = null;
		FinAdjRemapsVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = ((ArrayList<FinAdjRemapsVb>)collTemp).get(0);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() > 0){
				vObjectlocal = ((ArrayList<FinAdjRemapsVb>)collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
		}
		// update record into fin adj remaps hint 		
		int	retValHint;
		List<FinAdjRemapsVb> collTempHint = null;
		FinAdjRemapsVb vObjectlocalHint = null;
		collTempHint = doSelectPendingRecordForHint(vObject);
		if (collTempHint.size() == 0)
		{
			//if collTempHint is empty, then insert record into pend table 
			if(ValidationUtil.isValid(vObject.getDailyOracleHint()) || ValidationUtil.isValid(vObject.getMonthOracleHint()) || ValidationUtil.isValid(vObject.getHistoryOracleHint())){
				retValHint = doInsertionPendForHint(vObject);
				if (retValHint != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}	
			}
			
		}
		if (collTempHint.size() > 0)
		{
			//if collTempHint is not empty, then update the pending record 
			
			vObjectlocalHint = collTempHint.get(0);
			vObject.setDateCreation(vObjectlocalHint.getDateCreation());
			if(!vObject.compare(vObjectlocalHint)){
				if (vObjectlocalHint.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					retValHint = doUpdatePendForHint(vObject);
				}else{
					vObject.setVerifier(0);
					retValHint = doUpdatePendForHint(vObject);
				}
				if (retValHint != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retValHint);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		else
		{
			collTempHint = null;
			collTempHint = selectApprovedRecordForHint(vObject);
			if (collTempHint.size() > 0){
				vObjectlocalHint = collTempHint.get(0);//This is required for Audit Trail.
				vObject.setDateCreation(vObjectlocalHint.getDateCreation());
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDcForHint(vObjectlocalHint); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			
		}
		if(vObject.getFrlMemoMappingsNewVb() != null && vObject.getFrlMemoMappingsNewVb().size() > 0){
			for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewVb()){
				if(lObject.isChecked()){
					isChildSelected = true;
					if(lObject.isNewRecord()){
						lObject.setCountry(vObject.getCountry());
						lObject.setLeBook(vObject.getLeBook());
						lObject.setAdjReference(vObject.getAdjReference());
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjFilterRemapsDao().doInsertRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps  - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps  - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else{
						exceptionCode = getFinAdjFilterRemapsDao().doUpdateRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps  - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps  - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			}
		}
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb :vObject.getFrlMemoMappingsNewVb()){
			if(frlMemoMappingsNewVb.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(FinAdjRemapsVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb :vObject.getFrlMemoMappingsNewVb()){
			if(frlMemoMappingsNewVb.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(FinAdjRemapsVb vObject) {
		List<FinAdjRemapsVb> collTemp = null;  
		ExceptionCode exceptionCode = null;
		FinAdjRemapsVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		vObject.setFinFrmFilterStatus(vObject.getDbStatus());
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getFinFrmFilterStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// insert the record into pending table with status 3 - deletion
		vObjectLocal.setVerifier(0);
		vObjectLocal.setMaker(intCurrentUserId);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		retVal = doInsertionPendWithDc(vObjectLocal);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		//Delete record from Fin ADj Remaps Hint Table 
		
		int	retValHint;
		List<FinAdjRemapsVb> collTempHint = null;
		collTempHint = selectApprovedRecordForHint(vObject);
		/*if (collTempHint == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}*/
		/*if (collTempHint.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}*/
		if(collTempHint.size() != 0){
			vObjectLocal = collTempHint.get(0);
			if (vObjectLocal.getFinFrmFilterStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		collTempHint = doSelectPendingRecordForHint(vObject);
		
		if (collTempHint.size() != 0){
			retValHint = doInsertionPendWithDcForHint(vObjectLocal);
		 	if (retValHint != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retValHint);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		
	 	// Delete record from Fin Adj Remaps Filter Table 
	 	
	   	FrlMemoMappingsNewVb dObj = new FrlMemoMappingsNewVb();
	   	dObj.setCountry(vObject.getCountry());
	   	dObj.setLeBook(vObject.getLeBook());
	   	dObj.setAdjReference(vObject.getAdjReference());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<FrlMemoMappingsNewVb> frlMemoMappingsNewVbs = getFinAdjFilterRemapsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(FrlMemoMappingsNewVb lObject : frlMemoMappingsNewVbs){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getFinAdjFilterRemapsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofChildDelete(lObject, vObject.getFrlMemoMappingsNewVb());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(FrlMemoMappingsNewVb pObject,List<FrlMemoMappingsNewVb> frList){
		if(frList == null || frList.isEmpty() || pObject == null)
			return;
		for(FrlMemoMappingsNewVb lObject :frList){
			if(lObject.getFilterSequence() == pObject.getFilterSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setFinFrmFilterStatus(pObject.getFinFrmFilterStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(FinAdjRemapsVb vObject) {
		ExceptionCode exceptionCode = null;
		for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewVb()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinAdjFilterRemapsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprParentRecord(FinAdjRemapsVb vObject){
		List<FinAdjRemapsVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		FinAdjRemapsVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (vObjectLocal.getFinFrmFilterStatus()== Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setFinFrmFilterStatus(Constants.PASSIVATE);
			vObject.setFinFrmFilterStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
		frlMemoMappingsNewVb.setCountry(vObject.getCountry());
		frlMemoMappingsNewVb.setLeBook(vObject.getLeBook());
		frlMemoMappingsNewVb.setAdjReference(vObject.getAdjReference());
		frlMemoMappingsNewVb.setRecordIndicator(0);
		frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
		frlMemoMappingsNewVb.setStaticDelete(vObject.isStaticDelete());
		List<FrlMemoMappingsNewVb> frlMemoMappingsNewVbs = getFinAdjFilterRemapsDao().getQueryResults(frlMemoMappingsNewVb, Constants.STATUS_ZERO);
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb2 : frlMemoMappingsNewVbs){
			frlMemoMappingsNewVb2.setVerificationRequired(vObject.isVerificationRequired());
			frlMemoMappingsNewVb2.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getFinAdjFilterRemapsDao().doDeleteApprRecordForNonTrans(frlMemoMappingsNewVb2);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps - Delete - Failed -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps - Delete - Failed -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(frlMemoMappingsNewVb2, vObject.getFrlMemoMappingsNewVb());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setFinFrmFilterStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	private void updateofChildDelete(FrlMemoMappingsNewVb vObject,List<FrlMemoMappingsNewVb> frlMemoMappingsNewVbs){
		if(frlMemoMappingsNewVbs == null || frlMemoMappingsNewVbs.isEmpty() || vObject == null)
			return;
		for(FrlMemoMappingsNewVb lObject :frlMemoMappingsNewVbs){
			if(lObject.getCountry() == vObject.getCountry()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFinFrmFilterStatus(vObject.getFinFrmFilterStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(FinAdjRemapsVb vObject){
		ExceptionCode exceptionCode = null;
		for(FrlMemoMappingsNewVb frlMemoMappingsNewVb  : vObject.getFrlMemoMappingsNewVb()){
			if(frlMemoMappingsNewVb.isChecked()){
				frlMemoMappingsNewVb.setVerificationRequired(vObject.isVerificationRequired());
				frlMemoMappingsNewVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFinAdjFilterRemapsDao().doDeleteApprRecordForNonTrans(frlMemoMappingsNewVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fin Adj Remaps - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fin Adj Remaps - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doApproveRecord(FinAdjRemapsVb vObject, boolean staticDelete) throws RuntimeCustomException {
		FinAdjRemapsVb oldContents = null;
		FinAdjRemapsVb vObjectlocal = null;
		List<FinAdjRemapsVb> collTempPend = null;
		List<FinAdjRemapsVb> collTempOrg = null;
		ExceptionCode exceptionCode = null;
		FinAdjRemapsVb vObjectlocalHint = null;
		List<FinAdjRemapsVb> collTempHint = null;
		int	retValHint;
		
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(FrlMemoMappingsNewVb lObject :vObject.getFrlMemoMappingsNewVb()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(!isChildSelected){
				if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
					exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// See if such a pending request exists in the pending table
				vObject.setVerifier(intCurrentUserId);//monday
				vObject.setRecordIndicator(Constants.STATUS_ZERO);//monday
				collTempPend = doSelectPendingRecord(vObject);
				if (collTempPend == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (collTempPend.size() == 0){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				vObjectlocal = collTempPend.get(0);
				if (vObjectlocal.getMaker() == intCurrentUserId){
					exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
			//hint
				collTempHint = doSelectPendingRecordForHint(vObject);
				if(collTempHint.size() > 0){
					vObjectlocalHint = collTempHint.get(0);
					if (vObjectlocalHint.getMaker() == intCurrentUserId){
						exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
				// If it's NOT addition, collect the existing record contents from the
				// Approved table and keep it aside, for writing audit information later.
				collTempOrg = selectApprovedRecord(vObject);
				
				if( collTempOrg != null && collTempOrg.size() != Constants.STATUS_ZERO)
				{
					oldContents = collTempOrg.get(0);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE  && collTempOrg.size()  == 0 ){
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setFinAdjRemapsStatus(Constants.FIN_ADJ_APPROVE_STATUS);
					vObjectlocal.setVerifier(intCurrentUserId);
					retVal = doInsertionAppr(vObjectlocal);
					if(collTempHint.size() > 0){
						vObjectlocalHint = collTempHint.get(0);
						vObjectlocalHint.setVerifier(intCurrentUserId);
						retValHint = doInsertionApprForHint(vObjectlocalHint);
						if (retValHint != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retValHint);
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					vObject.setDateCreation(systemDate);
					strApproveOperation = "Add";
				}else if (vObjectlocal.getRecordIndicator() == 1 && collTempOrg.size() !=0){  // Modify authorization
					vObjectlocal.setFinAdjRemapsStatus(Constants.FIN_ADJ_APPROVE_STATUS);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(intCurrentUserId);
					// Modify the existing contents of the record in Approved table
					retVal = doUpdateAppr(vObjectlocal);
					if(collTempHint.size() > 0){
						vObjectlocalHint = collTempHint.get(0);
						retValHint = doUpdateApprForHint(vObjectlocalHint);
						if (retValHint != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retValHint);
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Modify";
				}else if (vObjectlocal.getRecordIndicator() == 2  && collTempOrg.size() !=0  ){  // Modify authorization
					vObjectlocal.setFinAdjRemapsStatus(Constants.FIN_ADJ_INACTIVE_STATUS);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(intCurrentUserId);
					// Modify the existing contents of the record in Approved table
					retVal = doUpdateAppr(vObjectlocal);
					if(collTempHint.size() > 0){
						vObjectlocalHint = collTempHint.get(0);
						
						retValHint = doUpdateApprForHint(vObjectlocalHint);
						if (retValHint != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retValHint);
							throw buildRuntimeCustomException(exceptionCode);
						}
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = "Modify";
				}else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){  // Delete authorization
					if(vObject.isStaticDelete()){
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setFinAdjRemapsStatus(Constants.FIN_ADJ_DELETE_STATUS);
						vObjectlocal.setVerifier(intCurrentUserId);
						// Update the existing record status in the Approved table to delete 
						retVal = doUpdateAppr(vObjectlocal);
						if(collTempHint.size() > 0){
							vObjectlocalHint = collTempHint.get(0);
							retValHint = doUpdateApprForHint(vObjectlocalHint);
							if (retValHint != Constants.SUCCESSFUL_OPERATION){
								exceptionCode = getResultObject(retValHint);
								throw buildRuntimeCustomException(exceptionCode);
							}
						}
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
						vObject.setFinAdjRemapsStatus(60);
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}else{
						// Delete the existing record from the Approved table 
						retVal = doDeleteAppr(vObjectlocal);
						if(collTempHint.size() > 0){
							vObjectlocalHint = collTempHint.get(0);
							retValHint = doDeleteApprForHint(vObjectlocalHint);
							if (retValHint != Constants.SUCCESSFUL_OPERATION){
								exceptionCode = getResultObject(retValHint);
								throw buildRuntimeCustomException(exceptionCode);
							}
						}
						if (retVal != Constants.SUCCESSFUL_OPERATION){
							exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
						vObject.setRecordIndicator(-1);
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}
					// Set the current operation to write to audit log
					strApproveOperation = "Delete";
				}
				else{
					exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
					throw buildRuntimeCustomException(exceptionCode);
				}

				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
				if( vObjectlocalHint != null ){
					retValHint = deletePendingRecordForHint(vObjectlocalHint);
				}

				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Set the internal status to Approved
				vObject.setRecordIndicator(Constants.STATUS_ZERO);
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()) 
					exceptionCode = writeAuditLog(null, oldContents);
				else
					exceptionCode = writeAuditLog(vObject, oldContents);
				if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
					throw buildRuntimeCustomException(exceptionCode);
				}
				List<FrlMemoMappingsNewVb> lvOff =  vObject.getFrlMemoMappingsNewVb();
				//If None of the child is selected make a query and get all leboffsets for lebook.
				FrlMemoMappingsNewVb dObj = new FrlMemoMappingsNewVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setAdjReference(vObject.getAdjReference());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				lvOff = getFinAdjFilterRemapsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
				for(FrlMemoMappingsNewVb lObject : lvOff){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFinAdjFilterRemapsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Remaps - Approve - Failed ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Remaps - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					if(!isChildSelected){
						updateofChildDelete(lObject, vObject.getFrlMemoMappingsNewVb());
					}
				}
			}
			if(isChildSelected){
				for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewVb()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjFilterRemapsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Remaps - Approve - Failed ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Remaps - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(FinAdjRemapsVb vObject)throws RuntimeCustomException {
		FinAdjRemapsVb vObjectlocal = null;
		FinAdjRemapsVb vObjectlocalHint = null;
		List<FinAdjRemapsVb> collTemp = null;
		List<FinAdjRemapsVb> collTempHint = null;
		int	retValHint;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			if(vObject.getFrlMemoMappingsNewVb() != null && vObject.getFrlMemoMappingsNewVb().size() > 0){
				for(FrlMemoMappingsNewVb lObject :vObject.getFrlMemoMappingsNewVb()){
					if(lObject.isChecked()){
						isChildSelected = true;
					}
				}
			}
			if(isChildSelected){
				for(FrlMemoMappingsNewVb lObject : vObject.getFrlMemoMappingsNewVb()){
					if(lObject  != null  && lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjFilterRemapsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Remaps - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Remaps - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			else{
				collTemp = doSelectPendingRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (collTemp.size() == 0){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
				vObjectlocal = collTemp.get(0);
				if (deletePendingRecord(vObjectlocal) == 0){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				collTempHint = doSelectPendingRecordForHint(vObject);
				if (collTempHint.size() != 0){
					vObjectlocalHint = collTempHint.get(0);
					if (deletePendingRecordForHint(vObjectlocalHint) == 0){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
				FrlMemoMappingsNewVb dObj = new FrlMemoMappingsNewVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setAdjReference(vObject.getAdjReference());
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<FrlMemoMappingsNewVb> frlMemoMappingsLst = (List<FrlMemoMappingsNewVb>) getFinAdjFilterRemapsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
				if(frlMemoMappingsLst != null && frlMemoMappingsLst.size() > 0){
					for(FrlMemoMappingsNewVb lObject : frlMemoMappingsLst){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFinAdjFilterRemapsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Financial Remaps - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Financial Remaps - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateRIofChildDelete(lObject, vObject.getFrlMemoMappingsNewVb());
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
				   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected List<FinAdjRemapsVb> selectApprovedRecordForHint(FinAdjRemapsVb vObject){
		return getQueryResultsForHint(vObject, Constants.STATUS_ZERO);
	}
	protected List<FinAdjRemapsVb> doSelectPendingRecordForHint(FinAdjRemapsVb vObject){
		return getQueryResultsForHint(vObject, Constants.STATUS_PENDING);
	}
	
	public List<FinAdjRemapsVb> getQueryResultsForHint(FinAdjRemapsVb dObj, int intStatus){
		setServiceDefaults();
		List<FinAdjRemapsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer(" SELECT tappr.country, tappr.le_book, tappr.adj_reference,  "+
				"        tappr.DAILY_ORACLE_HINT, tappr.MONTH_ORACLE_HINT, tappr.HISTORY_ORACLE_HINT,  "+
				"        tappr.FIN_FRM_FILTER_STATUS_NT, tappr.FIN_FRM_FILTER_STATUS,           "+
				"        tappr.record_indicator_nt, tappr.record_indicator, tappr.maker,        "+
				"        tappr.verifier, tappr.internal_status, " +
				"	 	 Format(TAppr.date_last_modified, 'dd-MM-yyyy HH:mm:ss') date_last_modified, "+
				"        Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				"   	FROM FIN_ADJ_REMAP_HINT tappr                                           "+
				" Where tappr.COUNTRY = ?  And tappr.LE_BOOK = ?  And tappr.ADJ_REFERENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer(" SELECT tPend.country, tPend.le_book, tPend.adj_reference,   "+
				"        tPend.DAILY_ORACLE_HINT, tPend.MONTH_ORACLE_HINT, tPend.HISTORY_ORACLE_HINT,  "+
				"        tPend.FIN_FRM_FILTER_STATUS_NT, tPend.FIN_FRM_FILTER_STATUS,           "+
				"        tPend.record_indicator_nt, tPend.record_indicator, tPend.maker,        "+
				"        tPend.verifier, tPend.internal_status,     "+
				"	 	 Format(tPend.date_last_modified, 'dd-MM-yyyy HH:mm:ss') date_last_modified, "+
				"        Format(tPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION "+
				"   	FROM FIN_ADJ_REMAP_HINT_PEND tPend                                    "+
				" Where tPend.COUNTRY = ?  And tPend.LE_BOOK = ?  And tPend.ADJ_REFERENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	
		objParams[1] = new String(dObj.getLeBook());	
		objParams[2] = new String(dObj.getAdjReference());	
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperForHint());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperForHint());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForHint Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	
	protected int doInsertionApprForHint(FinAdjRemapsVb vObject){
		vObject.setRecordIndicatorNt(7);
		String query = "Insert Into FIN_ADJ_REMAP_HINT( " + 
				" COUNTRY, LE_BOOK, ADJ_REFERENCE, DAILY_ORACLE_HINT, MONTH_ORACLE_HINT, HISTORY_ORACLE_HINT, FIN_FRM_FILTER_STATUS_NT, " + 
				" FIN_FRM_FILTER_STATUS, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";

		Object args[] = {vObject.getCountry(),vObject.getLeBook(), vObject.getAdjReference(), 
				 vObject.getDailyOracleHint(), vObject.getMonthOracleHint(), vObject.getHistoryOracleHint(), vObject.getFinFrmFilterStatusNt(),
				 vObject.getFinFrmFilterStatus(), vObject.getRecordIndicator(),
				 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
			return getJdbcTemplate().update(query,args);
	}
	
	protected int doInsertionPendForHint(FinAdjRemapsVb vObject){
		vObject.setRecordIndicatorNt(7);
		String query = "Insert Into FIN_ADJ_REMAP_HINT_PEND( " + 
				" COUNTRY, LE_BOOK, ADJ_REFERENCE, DAILY_ORACLE_HINT, MONTH_ORACLE_HINT, HISTORY_ORACLE_HINT, FIN_FRM_FILTER_STATUS_NT, " + 
				" FIN_FRM_FILTER_STATUS,  RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";

		Object args[] = {vObject.getCountry(),vObject.getLeBook(), vObject.getAdjReference(), 
				 vObject.getDailyOracleHint(), vObject.getMonthOracleHint(), vObject.getHistoryOracleHint(), vObject.getFinFrmFilterStatusNt(),
				 vObject.getFinFrmFilterStatus(), vObject.getRecordIndicator(),
				 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
			return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateApprForHint(FinAdjRemapsVb vObject){
		vObject.setRecordIndicatorNt(7);
		String query = " Update FIN_ADJ_REMAP_HINT Set " + 
			" DAILY_ORACLE_HINT = ?, MONTH_ORACLE_HINT = ?, HISTORY_ORACLE_HINT = ?, " + 
			" FIN_FRM_FILTER_STATUS_NT = ?, FIN_FRM_FILTER_STATUS = ?, " + 
			" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
			" Where COUNTRY = ? " +
			" And LE_BOOK = ? " +
			" And ADJ_REFERENCE = ? ";

		Object args[] = { vObject.getDailyOracleHint(), vObject.getMonthOracleHint(), vObject.getHistoryOracleHint(),
				 vObject.getFinFrmFilterStatusNt(), vObject.getFinFrmFilterStatus(), vObject.getRecordIndicator(), 
				 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
				 vObject.getCountry(),  vObject.getLeBook(),  vObject.getAdjReference()};
		return getJdbcTemplate().update(query,args);
	}

	protected int doUpdatePendForHint(FinAdjRemapsVb vObject){
		vObject.setRecordIndicatorNt(7);
		String query = " Update FIN_ADJ_REMAP_HINT_PEND Set " + 
				" DAILY_ORACLE_HINT = ?, MONTH_ORACLE_HINT = ?, HISTORY_ORACLE_HINT = ?, " + 
				" FIN_FRM_FILTER_STATUS_NT = ?, FIN_FRM_FILTER_STATUS = ?, " + 
				" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
				" Where COUNTRY = ? " +
				" And LE_BOOK = ? " +
				" And ADJ_REFERENCE = ? ";

		Object args[] = { vObject.getDailyOracleHint(), vObject.getMonthOracleHint(), vObject.getHistoryOracleHint(),
				 vObject.getFinFrmFilterStatusNt(), vObject.getFinFrmFilterStatus(), vObject.getRecordIndicator(), 
				 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
				 vObject.getCountry(),  vObject.getLeBook(),  vObject.getAdjReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected RowMapper getMapperForHint(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinAdjRemapsVb finAdjRemapsVb = new FinAdjRemapsVb();
				if(rs.getString("COUNTRY")!=null)
					finAdjRemapsVb.setCountry(rs.getString("COUNTRY"));
				else
					finAdjRemapsVb.setCountry("");
				if(rs.getString("LE_BOOK")!=null)
					finAdjRemapsVb.setLeBook(rs.getString("LE_BOOK"));
				else
					finAdjRemapsVb.setLeBook("");
				if(rs.getString("ADJ_REFERENCE") != null)
					finAdjRemapsVb.setAdjReference(rs.getString("ADJ_REFERENCE"));
				else
					finAdjRemapsVb.setAdjReference("");
				
				if(rs.getString("DAILY_ORACLE_HINT")!=null)
					finAdjRemapsVb.setDailyOracleHint(rs.getString("DAILY_ORACLE_HINT"));
				else
					finAdjRemapsVb.setDailyOracleHint("");
				
				if(rs.getString("MONTH_ORACLE_HINT") != null)
					finAdjRemapsVb.setMonthOracleHint(rs.getString("MONTH_ORACLE_HINT"));
				else
					finAdjRemapsVb.setMonthOracleHint("");
				
				if(rs.getString("HISTORY_ORACLE_HINT") != null)
					finAdjRemapsVb.setHistoryOracleHint(rs.getString("HISTORY_ORACLE_HINT"));
				else
					finAdjRemapsVb.setHistoryOracleHint("");
				finAdjRemapsVb.setFinAdjRemapsStatusNt(rs.getInt("FIN_FRM_FILTER_STATUS_NT"));
				finAdjRemapsVb.setFinAdjRemapsStatus(rs.getInt("FIN_FRM_FILTER_STATUS"));
				finAdjRemapsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finAdjRemapsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finAdjRemapsVb.setMaker(rs.getInt("MAKER"));
				finAdjRemapsVb.setVerifier(rs.getInt("VERIFIER"));
				finAdjRemapsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finAdjRemapsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				finAdjRemapsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return finAdjRemapsVb;
			}
		};
		return mapper;
	}
	
	protected int doDeleteApprForHint(FinAdjRemapsVb vObject){
		String query = "Delete From FIN_ADJ_REMAP_HINT Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference()};
		return getJdbcTemplate().update(query,args);
	}
	
	protected int deletePendingRecordForHint(FinAdjRemapsVb vObject){
		String query = "Delete From FIN_ADJ_REMAP_HINT_PEND Where " + 
		"COUNTRY = ? AND " + 
		"LE_BOOK = ? AND " + 
		"ADJ_REFERENCE = ? " ;

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getAdjReference()};
		return getJdbcTemplate().update(query,args);
	}
	
	protected int doInsertionPendWithDcForHint(FinAdjRemapsVb vObject){
		vObject.setRecordIndicatorNt(7);
		String query = "Insert Into FIN_ADJ_REMAP_HINT_PEND( " + 
				" COUNTRY, LE_BOOK, ADJ_REFERENCE, DAILY_ORACLE_HINT, MONTH_ORACLE_HINT, HISTORY_ORACLE_HINT, FIN_FRM_FILTER_STATUS_NT, " + 
				" FIN_FRM_FILTER_STATUS, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION ) " +
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate()," + 
			" To_Date(?, 'dd-MM-yyyy HH:mm:ss'))";

		Object args[] = {vObject.getCountry(),vObject.getLeBook(), vObject.getAdjReference(), 
				 vObject.getDailyOracleHint(), vObject.getMonthOracleHint(), vObject.getHistoryOracleHint(), vObject.getFinFrmFilterStatusNt(),
				 vObject.getFinFrmFilterStatus(), vObject.getRecordIndicator(),
				 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	
}