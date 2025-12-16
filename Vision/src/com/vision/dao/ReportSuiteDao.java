package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ReportsWriterVb;

public class ReportSuiteDao extends AbstractDao<ReportsWriterVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
				reportsWriterVb.setReportId(rs.getString("REPORT_ID"));
				reportsWriterVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				reportsWriterVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				reportsWriterVb.setMaker(rs.getLong("MAKER"));
				reportsWriterVb.setVerifier(rs.getLong("VERIFIER"));
				return reportsWriterVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
				reportsWriterVb.setReportId(rs.getString("REPORT_ID"));
				reportsWriterVb.setReportDescription(rs.getString("REPORT_DESCRIPTION"));
				reportsWriterVb.setReportCatLink(rs.getString("RS_CATEGORY_LINK"));
				reportsWriterVb.setReportTitle(rs.getString("REPORT_TITLE"));
				reportsWriterVb.setReportCategoryAt(rs.getString("REPORT_CATEGORY_AT"));
				reportsWriterVb.setReportCategory(rs.getString("REPORT_CATEGORY"));
				reportsWriterVb.setSubCategoryAt(rs.getString("SUB_CATEGORY_AT"));
				reportsWriterVb.setSubCategory(rs.getString("SUB_CATEGORY"));
				reportsWriterVb.setLabelRowCount(rs.getInt("LABEL_ROW_COUNT"));
				reportsWriterVb.setLabelColCount(rs.getInt("LABEL_COL_COUNT"));
				reportsWriterVb.setProcedure1(rs.getString("REP_PROCEDURE"));
				if(rs.getString("FILTER_STRING")!=null){
					reportsWriterVb.setFilterString(rs.getString("FILTER_STRING"));	
				}else{
					reportsWriterVb.setFilterString("");	
				}
				if(rs.getString("PROMPT_ID_1")!=null){
					reportsWriterVb.setPromptId1(rs.getString("PROMPT_ID_1"));	
				}else{
					reportsWriterVb.setPromptId1("");
				}
				if(rs.getString("PROMPT_ID_2")!=null){
					reportsWriterVb.setPromptId2(rs.getString("PROMPT_ID_2"));
				}else{
					reportsWriterVb.setPromptId2("");
				}
				if(rs.getString("PROMPT_ID_3")!=null){
					reportsWriterVb.setPromptId3(rs.getString("PROMPT_ID_3"));
				}else{
					reportsWriterVb.setPromptId3("");
				}
				if(rs.getString("PROMPT_ID_4")!=null){
					reportsWriterVb.setPromptId4(rs.getString("PROMPT_ID_4"));
				}else{
					reportsWriterVb.setPromptId4("");
				}
				if(rs.getString("PROMPT_ID_5")!=null){
					reportsWriterVb.setPromptId5(rs.getString("PROMPT_ID_5"));
				}else{
					reportsWriterVb.setPromptId5("");
				}
				if(rs.getString("PROMPT_ID_1_DESC")!=null){
					reportsWriterVb.setPromptId1Desc(rs.getString("PROMPT_ID_1_DESC"));
				}else{
					reportsWriterVb.setPromptId1Desc("");
				}
				if(rs.getString("PROMPT_ID_2_DESC")!=null){
					reportsWriterVb.setPromptId2Desc(rs.getString("PROMPT_ID_2_DESC"));
				}else{
					reportsWriterVb.setPromptId2Desc("");
				}
				if(rs.getString("PROMPT_ID_3_DESC")!=null){
					reportsWriterVb.setPromptId3Desc(rs.getString("PROMPT_ID_3_DESC"));
				}else{
					reportsWriterVb.setPromptId3Desc("");
				}
				if(rs.getString("PROMPT_ID_4_DESC")!=null){
					reportsWriterVb.setPromptId4Desc(rs.getString("PROMPT_ID_4_DESC"));
				}else{
					reportsWriterVb.setPromptId4Desc("");
				}
				if(rs.getString("PROMPT_ID_5_DESC")!=null){
					reportsWriterVb.setPromptId5Desc(rs.getString("PROMPT_ID_5_DESC"));
				}else{
					reportsWriterVb.setPromptId5Desc("");
				}
				if(rs.getString("PROMPT_LABEL_1")!=null){
					reportsWriterVb.setPromptLabel1(rs.getString("PROMPT_LABEL_1"));
				}else{
					reportsWriterVb.setPromptLabel1("");
				}
				if(rs.getString("PROMPT_LABEL_2")!=null){
					reportsWriterVb.setPromptLabel2(rs.getString("PROMPT_LABEL_2"));
				}else{
					reportsWriterVb.setPromptLabel2("");
				}
				if(rs.getString("PROMPT_LABEL_3")!=null){
					reportsWriterVb.setPromptLabel3(rs.getString("PROMPT_LABEL_3"));
				}else{
					reportsWriterVb.setPromptLabel3("");
				}
				if(rs.getString("PROMPT_LABEL_4")!=null){
					reportsWriterVb.setPromptLabel4(rs.getString("PROMPT_LABEL_4"));
				}else{
					reportsWriterVb.setPromptLabel4("");
				}
				if(rs.getString("PROMPT_LABEL_5")!=null){
					reportsWriterVb.setPromptLabel5(rs.getString("PROMPT_LABEL_5"));
				}else{
					reportsWriterVb.setPromptLabel5("");
				}
				if(rs.getString("PROMPT_LABEL_6")!=null){
					reportsWriterVb.setPromptLabel6(rs.getString("PROMPT_LABEL_6"));
				}else{
					reportsWriterVb.setPromptLabel6("");
				}
				if(rs.getString("PROMPT_POSITION_1")!=null){
					reportsWriterVb.setPromptPosition1(rs.getString("PROMPT_POSITION_1"));
				}else{
					reportsWriterVb.setPromptPosition1("");
				}
				if(rs.getString("PROMPT_POSITION_2")!=null){
					reportsWriterVb.setPromptPosition2(rs.getString("PROMPT_POSITION_2"));
				}else{
					reportsWriterVb.setPromptPosition2("");
				}
				if(rs.getString("PROMPT_POSITION_3")!=null){
					reportsWriterVb.setPromptPosition3(rs.getString("PROMPT_POSITION_3"));
				}else{
					reportsWriterVb.setPromptPosition3("");
				}
				if(rs.getString("PROMPT_POSITION_4")!=null){
					reportsWriterVb.setPromptPosition4(rs.getString("PROMPT_POSITION_4"));
				}else{
					reportsWriterVb.setPromptPosition4("");
				}
				if(rs.getString("PROMPT_POSITION_5")!=null){
					reportsWriterVb.setPromptPosition5(rs.getString("PROMPT_POSITION_5"));
				}else{
					reportsWriterVb.setPromptPosition5("");
				}
				if(rs.getString("PROMPT_POSITION_6")!=null){
					reportsWriterVb.setPromptPosition6(rs.getString("PROMPT_POSITION_6"));
				}else{
					reportsWriterVb.setPromptPosition6("");
				}
				if(rs.getString("PROMPT_MACRO_MAPPINGS_1")!=null){
					reportsWriterVb.setPromptMacroMappings1(rs.getString("PROMPT_MACRO_MAPPINGS_1"));
				}else{
					reportsWriterVb.setPromptMacroMappings1("");
				}
				if(rs.getString("PROMPT_MACRO_MAPPINGS_2")!=null){
					reportsWriterVb.setPromptMacroMappings2(rs.getString("PROMPT_MACRO_MAPPINGS_2"));
				}else{
					reportsWriterVb.setPromptMacroMappings2("");
				}
				if(rs.getString("PROMPT_MACRO_MAPPINGS_3")!=null){
					reportsWriterVb.setPromptMacroMappings3(rs.getString("PROMPT_MACRO_MAPPINGS_3"));
				}else{
					reportsWriterVb.setPromptMacroMappings3("");
				}
				if(rs.getString("PROMPT_MACRO_MAPPINGS_4")!=null){
					reportsWriterVb.setPromptMacroMappings4(rs.getString("PROMPT_MACRO_MAPPINGS_4"));
				}else{
					reportsWriterVb.setPromptMacroMappings4("");
				}
				if(rs.getString("PROMPT_MACRO_MAPPINGS_5")!=null){
					reportsWriterVb.setPromptMacroMappings5(rs.getString("PROMPT_MACRO_MAPPINGS_5"));
				}else{
					reportsWriterVb.setPromptMacroMappings5("");
				}
				if(rs.getString("PROMPT_MACRO_MAPPINGS_6")!=null){
					reportsWriterVb.setPromptMacroMappings6(rs.getString("PROMPT_MACRO_MAPPINGS_6"));
				}else{
					reportsWriterVb.setPromptMacroMappings6("");
				}
				reportsWriterVb.setCountryFlag(rs.getString("COUNTRY_FLAG"));
				reportsWriterVb.setLeBookFlag(rs.getString("LE_BOOK_FLAG"));
				reportsWriterVb.setLegalVehiclesFlag(rs.getString("LEGAL_VEHICLES_FLAG"));
				reportsWriterVb.setRegionProvinceFlag(rs.getString("REGION_PROVINCE_FLAG"));
				reportsWriterVb.setBusinessGroupFlag(rs.getString("BUSINESS_GROUP_FLAG"));
				reportsWriterVb.setProductSuperGroupFlag(rs.getString("PRODUCT_SUPER_GROUP_FLAG"));
				reportsWriterVb.setOucAttributeFlag(rs.getString("OUC_ATTRIBUTE_FLAG"));
				reportsWriterVb.setSbuCodeFlag(rs.getString("SBU_CODE_FLAG"));
				reportsWriterVb.setProductAttributeFlag(rs.getString("PRODUCT_ATTRIBUTE_FLAG"));
				reportsWriterVb.setAccountOfficerFlag(rs.getString("ACCOUNT_OFFICER_FLAG"));
				reportsWriterVb.setRwStatusNt(rs.getInt("RS_STATUS_NT"));
				reportsWriterVb.setRwStatus(rs.getInt("RS_STATUS"));
				reportsWriterVb.setDbStatus(rs.getInt("RS_STATUS"));
				reportsWriterVb.setMaker(rs.getLong("MAKER"));
				reportsWriterVb.setVerifier(rs.getLong("VERIFIER"));
				reportsWriterVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				reportsWriterVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				reportsWriterVb.setDateCreation(rs.getString("DATE_CREATION"));
				reportsWriterVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				reportsWriterVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				reportsWriterVb.setOrientation(rs.getString("ORIENTATION"));
				if(rs.getString("CAPTION_COL_1_LABEL")!=null){
					reportsWriterVb.setCaption1(rs.getString("CAPTION_COL_1_LABEL"));	
				}else{
					reportsWriterVb.setCaption1("");
				}
				if(rs.getString("CAPTION_COL_2_LABEL")!=null){
					reportsWriterVb.setCaption2(rs.getString("CAPTION_COL_2_LABEL"));	
				}else{
					reportsWriterVb.setCaption2("");
				}
				if(rs.getString("CAPTION_COL_3_LABEL")!=null){
					reportsWriterVb.setCaption3(rs.getString("CAPTION_COL_3_LABEL"));	
				}else{
					reportsWriterVb.setCaption3("");
				}
				if(rs.getString("PARAMETER_1")!=null){
					reportsWriterVb.setParameter1(rs.getString("PARAMETER_1"));	
				}else{
					reportsWriterVb.setParameter1("");
				}
				if(rs.getString("PARAMETER_2")!=null){
					reportsWriterVb.setParameter2(rs.getString("PARAMETER_2"));	
				}else{
					reportsWriterVb.setParameter2("");
				}
				if(rs.getString("PARAMETER_3")!=null){
					reportsWriterVb.setParameter3(rs.getString("PARAMETER_3"));	
				}else{
					reportsWriterVb.setParameter3("");
				}
				if(rs.getString("PARAMETER_4")!=null){
					reportsWriterVb.setParameter4(rs.getString("PARAMETER_4"));	
				}else{
					reportsWriterVb.setParameter4("");
				}
				if(rs.getString("PARAMETER_5")!=null){
					reportsWriterVb.setParameter5(rs.getString("PARAMETER_5"));	
				}else{
					reportsWriterVb.setParameter5("");
				}
				
				reportsWriterVb.setSupressZeroFlag(rs.getString("SUPPRESS_ZEROS_FLAG"));
				reportsWriterVb.setReportType(rs.getString("REPORT_TYPE"));
				reportsWriterVb.setDisplayType(rs.getString("DISPLAY_TYPE"));
				if(rs.getString("BURST_FLAG")!=null)
					reportsWriterVb.setBurstFlag(rs.getString("BURST_FLAG"));
				reportsWriterVb.setPdfWidth(rs.getInt("PDF_WIDTH"));
				reportsWriterVb.setPdfHeight(rs.getInt("PDF_HEIGHT"));
				reportsWriterVb.setDisplayOrder(rs.getInt("DISPLAY_ORDER"));
				reportsWriterVb.setScallingFactor(rs.getString("SCALLING_FACTOR"));
				if(rs.getString("PROMPT_ID_6")!=null){
					reportsWriterVb.setPromptId6(rs.getString("PROMPT_ID_6"));
				}else{
					reportsWriterVb.setPromptId6("");
				}
				reportsWriterVb.setDdFlag(rs.getString("DD_FLAG"));
				if(rs.getString("DD_REPORT_ID")!=null){
					reportsWriterVb.setDdReportId(rs.getString("DD_REPORT_ID"));
				}else{
					reportsWriterVb.setDdReportId("");
				}
				if(rs.getString("TEMPLATE_NAME")!=null){
					reportsWriterVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
				}else{
					reportsWriterVb.setTemplateName("");
				}
				return reportsWriterVb;
			}
		};
		return mapper;
	}
	public List<ReportsWriterVb> getQueryPopupResults(ReportsWriterVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.REPORT_ID , TAppr.REPORT_DESCRIPTION, TAppr.RECORD_INDICATOR," + 
			"TAppr.MAKER, TAppr.VERIFIER From REPORT_SUITE TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From REPORT_SUITE_PEND TPend Where " + 
			"TAppr.REPORT_ID = TPend.REPORT_ID)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.REPORT_ID , TPend.REPORT_DESCRIPTION, TPend.RECORD_INDICATOR," + 
			"TPend.MAKER, TPend.VERIFIER From REPORT_SUITE_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getReportId()))
			{
				params.addElement("%" + dObj.getReportId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_ID) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportDescription()))
			{
				params.addElement("%" + dObj.getReportDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportTitle()))
			{
				params.addElement("%" + dObj.getReportTitle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_TITLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_TITLE) like ?", strBufPending);
			}
			/*if (ValidationUtil.isValid(dObj.getReportCategory()) && !"-1".equalsIgnoreCase(dObj.getReportCategory()))
			{
				params.addElement(dObj.getReportCategory());
				CommonUtils.addToQuery("TAppr.REPORT_CATEGORY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORT_CATEGORY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSubCategory()) && !"-1".equalsIgnoreCase(dObj.getSubCategory()))
			{
				params.addElement(dObj.getSubCategory());
				CommonUtils.addToQuery("TAppr.SUB_CATEGORY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SUB_CATEGORY = ?", strBufPending);
			}*/
			/*if (dObj.getLabelRowCount() != -1)
			{
				params.addElement(dObj.getLabelRowCount());
				CommonUtils.addToQuery("TAppr.LABEL_ROW_COUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LABEL_ROW_COUNT = ?", strBufPending);
			}
			if (dObj.getLabelColCount() != -1)
			{
				params.addElement(dObj.getLabelColCount());
				CommonUtils.addToQuery("TAppr.LABEL_COL_COUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LABEL_COL_COUNT = ?", strBufPending);
			}*/
			if (ValidationUtil.isValid(dObj.getProcedure1()))
			{
				params.addElement("%" + dObj.getProcedure1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REP_PROCEDURE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REP_PROCEDURE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterString()))
			{
				params.addElement("%" + dObj.getFilterString().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FILTER_STRING) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FILTER_STRING) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptId1()))
			{
				params.addElement("%" + dObj.getPromptId1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_ID_1) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_ID_1) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptId2()))
			{
				params.addElement("%" + dObj.getPromptId2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_ID_2) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_ID_2) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptId3()))
			{
				params.addElement("%" + dObj.getPromptId3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_ID_3) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_ID_3) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptId4()))
			{
				params.addElement("%" + dObj.getPromptId4().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_ID_4) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_ID_4) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptId5()))
			{
				params.addElement("%" + dObj.getPromptId5().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_ID_5) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_ID_5) like ?", strBufPending);
			}
			if (dObj.getRwStatus() != -1)
			{
				params.addElement(dObj.getRwStatus());
				CommonUtils.addToQuery("TAppr.RS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RS_STATUS = ?", strBufPending);
			}
			/*if (ValidationUtil.isValid(dObj.getOrientation()) && !"-1".equalsIgnoreCase(dObj.getOrientation()))
			{
				params.addElement(dObj.getOrientation());
				CommonUtils.addToQuery("TAppr.ORIENTATION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ORIENTATION = ?", strBufPending);
			}*/
			if (ValidationUtil.isValid(dObj.getCaption1()))
			{
				params.addElement("%" + dObj.getCaption1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CAPTION_COL_1_LABEL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CAPTION_COL_1_LABEL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCaption2()))
			{
				params.addElement("%" + dObj.getCaption2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CAPTION_COL_2_LABEL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CAPTION_COL_2_LABEL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCaption3()))
			{
				params.addElement("%" + dObj.getCaption3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CAPTION_COL_3_LABEL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CAPTION_COL_3_LABEL) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getParameter1()))
			{
				params.addElement("%" + dObj.getParameter1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PARAMETER_1) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PARAMETER_1) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getParameter2()))
			{
				params.addElement("%" + dObj.getParameter2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PARAMETER_2) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PARAMETER_2) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getParameter3()))
			{
				params.addElement("%" + dObj.getParameter3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PARAMETER_3) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PARAMETER_3) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getParameter4()))
			{
				params.addElement("%" + dObj.getParameter4().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PARAMETER_4) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PARAMETER_4) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getParameter5()))
			{
				params.addElement("%" + dObj.getParameter5().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PARAMETER_5) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PARAMETER_5) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportType()) && !"-1".equalsIgnoreCase(dObj.getReportType()))
			{
				params.addElement("%" + dObj.getReportType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDisplayType()) && !"-1".equalsIgnoreCase(dObj.getDisplayType()))
			{
				params.addElement("%" + dObj.getDisplayType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DISPLAY_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DISPLAY_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPdfWidth()) && dObj.getPdfWidth() != 0)
			{
				params.addElement(dObj.getPdfWidth());
				CommonUtils.addToQuery("TAppr.PDF_WIDTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PDF_WIDTH = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPdfHeight()) && dObj.getPdfHeight() != 0)
			{
				params.addElement(dObj.getPdfHeight());
				CommonUtils.addToQuery("TAppr.PDF_HEIGHT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PDF_HEIGHT = ?", strBufPending);
			}
			
			if (dObj.getDisplayOrder() != -1)
			{
				params.addElement(dObj.getDisplayOrder());
				CommonUtils.addToQuery("TAppr.DISPLAY_ORDER = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DISPLAY_ORDER = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDdReportId()))
			{
				params.addElement(dObj.getDdReportId());
				CommonUtils.addToQuery("TAppr.DD_REPORT_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DD_REPORT_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptId6()))
			{
				params.addElement(dObj.getPromptId6());
				CommonUtils.addToQuery("TAppr.PROMPT_ID_6 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROMPT_ID_6 = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptLabel1()))
			{
				params.addElement("%" + dObj.getPromptLabel1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_LABEL_1) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_LABEL_1) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptLabel2()))
			{
				params.addElement("%" + dObj.getPromptLabel2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_LABEL_2) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_LABEL_2) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptLabel3()))
			{
				params.addElement("%" + dObj.getPromptLabel3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_LABEL_3) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_LABEL_3) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptLabel4()))
			{
				params.addElement("%" + dObj.getPromptLabel4().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_LABEL_4) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_LABEL_4) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptLabel5()))
			{
				params.addElement("%" + dObj.getPromptLabel5().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_LABEL_5) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_LABEL_5) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptLabel6()))
			{
				params.addElement("%" + dObj.getPromptLabel6().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_LABEL_6) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_LABEL_6) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptPosition1()))
			{
				params.addElement("%" + dObj.getPromptPosition1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_POSITION_1) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_POSITION_1) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptPosition2()))
			{
				params.addElement("%" + dObj.getPromptPosition2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_POSITION_2) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_POSITION_2) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptPosition3()))
			{
				params.addElement("%" + dObj.getPromptPosition3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_POSITION_3) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_POSITION_3) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptPosition4()))
			{
				params.addElement("%" + dObj.getPromptPosition4().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_POSITION_4) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_POSITION_4) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptPosition5()))
			{
				params.addElement("%" + dObj.getPromptPosition5().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_POSITION_5) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_POSITION_5) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptPosition6()))
			{
				params.addElement("%" + dObj.getPromptPosition6().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_POSITION_6) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_POSITION_6) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptMacroMappings1()))
			{
				params.addElement("%" + dObj.getPromptMacroMappings1().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_MACRO_MAPPINGS_1) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_MACRO_MAPPINGS_1) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptMacroMappings2()))
			{
				params.addElement("%" + dObj.getPromptMacroMappings2().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_MACRO_MAPPINGS_2) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_MACRO_MAPPINGS_2) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptMacroMappings3()))
			{
				params.addElement("%" + dObj.getPromptMacroMappings3().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_MACRO_MAPPINGS_3) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_MACRO_MAPPINGS_3) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptMacroMappings4()))
			{
				params.addElement("%" + dObj.getPromptMacroMappings4().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_MACRO_MAPPINGS_4) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_MACRO_MAPPINGS_4) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptMacroMappings5()))
			{
				params.addElement("%" + dObj.getPromptMacroMappings5().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_MACRO_MAPPINGS_5) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_MACRO_MAPPINGS_5) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPromptMacroMappings6()))
			{
				params.addElement("%" + dObj.getPromptMacroMappings6().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROMPT_MACRO_MAPPINGS_6) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PROMPT_MACRO_MAPPINGS_6) like ?", strBufPending);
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

		String orderBy = " Order By REPORT_ID ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<ReportsWriterVb> getQueryResults(ReportsWriterVb dObj, int intStatus){
		setServiceDefaults();
		List<ReportsWriterVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.REPORT_ID,TAppr.REPORT_DESCRIPTION, " + 
			" (SELECT LISTAGG(RS_Category, '-') WITHIN GROUP (ORDER BY RS_Category) a FROM RS_REPORT_CAT_LINKER WHERE Report_ID = TAppr.Report_ID)   RS_Category_Link,"+
			"TAppr.REPORT_TITLE,TAppr.REPORT_CATEGORY_AT,TAppr.REPORT_CATEGORY,TAppr.SUB_CATEGORY_AT, " + 
			"TAppr.SUB_CATEGORY,TAppr.LABEL_ROW_COUNT,TAppr.LABEL_COL_COUNT,TAppr.REP_PROCEDURE, " + 
			"TAppr.FILTER_STRING," +
			"TAppr.PROMPT_ID_1,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TAppr.PROMPT_ID_1) as PROMPT_ID_1_DESC," +
			"TAppr.PROMPT_ID_2,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TAppr.PROMPT_ID_2) as PROMPT_ID_2_DESC," +
			"TAppr.PROMPT_ID_3,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TAppr.PROMPT_ID_3) as PROMPT_ID_3_DESC," +
			"TAppr.PROMPT_ID_4,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TAppr.PROMPT_ID_4) as PROMPT_ID_4_DESC," + 
			"TAppr.PROMPT_ID_5,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TAppr.PROMPT_ID_5) as PROMPT_ID_5_DESC,"+
			"TAppr.PROMPT_LABEL_1, TAppr.PROMPT_LABEL_2, TAppr.PROMPT_LABEL_3, TAppr.PROMPT_LABEL_4, TAppr.PROMPT_LABEL_5, TAppr.PROMPT_LABEL_6," +
			"TAppr.PROMPT_POSITION_1, TAppr.PROMPT_POSITION_2, TAppr.PROMPT_POSITION_3, TAppr.PROMPT_POSITION_4, TAppr.PROMPT_POSITION_5, TAppr.PROMPT_POSITION_6," +
			"TAppr.PROMPT_MACRO_MAPPINGS_1, TAppr.PROMPT_MACRO_MAPPINGS_2, TAppr.PROMPT_MACRO_MAPPINGS_3, TAppr.PROMPT_MACRO_MAPPINGS_4, TAppr.PROMPT_MACRO_MAPPINGS_5, TAppr.PROMPT_MACRO_MAPPINGS_6," +
			"TAppr.COUNTRY_FLAG,TAppr.LE_BOOK_FLAG,TAppr.LEGAL_VEHICLES_FLAG, " + 
			"TAppr.REGION_PROVINCE_FLAG,TAppr.BUSINESS_GROUP_FLAG,TAppr.PRODUCT_SUPER_GROUP_FLAG, " + 
			"TAppr.OUC_ATTRIBUTE_FLAG,TAppr.SBU_CODE_FLAG,TAppr.PRODUCT_ATTRIBUTE_FLAG,TAppr.ACCOUNT_OFFICER_FLAG, " + 
			"TAppr.RS_STATUS_NT,TAppr.RS_STATUS,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION," +
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.ORIENTATION,TAppr.CAPTION_COL_1_LABEL,TAppr.CAPTION_COL_2_LABEL,TAppr.CAPTION_COL_3_LABEL, " + 
			"TAppr.PARAMETER_1,TAppr.PARAMETER_2,TAppr.PARAMETER_3,TAppr.PARAMETER_4,TAppr.PARAMETER_5, " + 
			"TAppr.SUPPRESS_ZEROS_FLAG,TAppr.REPORT_TYPE,TAppr.DISPLAY_TYPE, TAppr.BURST_FLAG, TAppr.PDF_WIDTH, TAppr.PDF_HEIGHT,"
			+ " TAppr.DD_REPORT_ID,TAppr.TEMPLATE_NAME,TAppr.PROMPT_ID_6,TAppr.DISPLAY_ORDER,TAppr.SCALLING_FACTOR,TAppr.DD_FLAG From REPORT_SUITE TAppr " + 
			"Where TAppr.REPORT_ID = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.REPORT_ID,TPend.REPORT_DESCRIPTION, " +
			" (SELECT LISTAGG(RS_Category, '-') WITHIN GROUP (ORDER BY RS_Category) a FROM RS_REPORT_CAT_LINKER WHERE Report_ID = TPend.Report_ID)   RS_Category_Link,"+
			"TPend.REPORT_TITLE,TPend.REPORT_CATEGORY_AT,TPend.REPORT_CATEGORY,TPend.SUB_CATEGORY_AT, " + 
			"TPend.SUB_CATEGORY,TPend.LABEL_ROW_COUNT,TPend.LABEL_COL_COUNT,TPend.REP_PROCEDURE, " + 
			"TPend.FILTER_STRING," +
			"TPend.PROMPT_ID_1,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TPend.PROMPT_ID_1) as PROMPT_ID_1_DESC," +
			"TPend.PROMPT_ID_2,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TPend.PROMPT_ID_2) as PROMPT_ID_2_DESC," +
			"TPend.PROMPT_ID_3,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TPend.PROMPT_ID_3) as PROMPT_ID_3_DESC," +
			"TPend.PROMPT_ID_4,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TPend.PROMPT_ID_4) as PROMPT_ID_4_DESC," + 
			"TPend.PROMPT_ID_5,(SELECT PROMPT_DESC FROM PROMPT_IDS WHERE PROMPT_ID = TPend.PROMPT_ID_5) as PROMPT_ID_5_DESC," +
			"TPend.PROMPT_LABEL_1, TPend.PROMPT_LABEL_2, TPend.PROMPT_LABEL_3, TPend.PROMPT_LABEL_4, TPend.PROMPT_LABEL_5, TPend.PROMPT_LABEL_6," +
			"TPend.PROMPT_POSITION_1, TPend.PROMPT_POSITION_2, TPend.PROMPT_POSITION_3, TPend.PROMPT_POSITION_4, TPend.PROMPT_POSITION_5, TPend.PROMPT_POSITION_6, " +
			"TPend.PROMPT_MACRO_MAPPINGS_1, TPend.PROMPT_MACRO_MAPPINGS_2, TPend.PROMPT_MACRO_MAPPINGS_3, TPend.PROMPT_MACRO_MAPPINGS_4, TPend.PROMPT_MACRO_MAPPINGS_5, TPend.PROMPT_MACRO_MAPPINGS_6, " +
			"TPend.COUNTRY_FLAG,TPend.LE_BOOK_FLAG,TPend.LEGAL_VEHICLES_FLAG, " + 
			"TPend.REGION_PROVINCE_FLAG,TPend.BUSINESS_GROUP_FLAG,TPend.PRODUCT_SUPER_GROUP_FLAG, " + 
			"TPend.OUC_ATTRIBUTE_FLAG,TPend.SBU_CODE_FLAG,TPend.PRODUCT_ATTRIBUTE_FLAG,TPend.ACCOUNT_OFFICER_FLAG, " + 
			"TPend.RS_STATUS_NT,TPend.RS_STATUS,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION," +
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.ORIENTATION,TPend.CAPTION_COL_1_LABEL,TPend.CAPTION_COL_2_LABEL,TPend.CAPTION_COL_3_LABEL, " + 
			"TPend.PARAMETER_1,TPend.PARAMETER_2,TPend.PARAMETER_3,TPend.PARAMETER_4,TPend.PARAMETER_5, " + 
			"TPend.SUPPRESS_ZEROS_FLAG,TPend.REPORT_TYPE,TPend.DISPLAY_TYPE, TPend.BURST_FLAG, TPend.PDF_WIDTH, TPend.PDF_HEIGHT ,"
			+ " TPend.DD_REPORT_ID,TPend.TEMPLATE_NAME,TPend.PROMPT_ID_6,TPend.DISPLAY_ORDER,TPend.SCALLING_FACTOR,TPend.DD_FLAG From REPORT_SUITE_PEND TPend " + 
			"Where TPend.REPORT_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportId());	//[REPORT_ID]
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
	protected List<ReportsWriterVb> selectApprovedRecord(ReportsWriterVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<ReportsWriterVb> doSelectPendingRecord(ReportsWriterVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "ReportSuite";
		serviceDesc = CommonUtils.getResourceManger().getString("reportSuiteConfiguration");
		tableName = "REPORT_SUITE";
		childTableName = "REPORT_SUITE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected int getStatus(ReportsWriterVb records){return records.getRwStatus();}
	@Override
	protected void setStatus(ReportsWriterVb vObject,int status){vObject.setRwStatus(status);}
	@Override
	protected int doInsertionAppr(ReportsWriterVb vObject){
		String query = "Insert Into REPORT_SUITE( " + 
		    "REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, REPORT_CATEGORY_AT, REPORT_CATEGORY, " + 
			" SUB_CATEGORY_AT, SUB_CATEGORY, LABEL_ROW_COUNT, LABEL_COL_COUNT, REP_PROCEDURE, " + 
			" FILTER_STRING, PROMPT_ID_1, PROMPT_ID_2, PROMPT_ID_3, PROMPT_ID_4, PROMPT_ID_5, " + 
			" COUNTRY_FLAG, LE_BOOK_FLAG, LEGAL_VEHICLES_FLAG, REGION_PROVINCE_FLAG, BUSINESS_GROUP_FLAG, " + 
			" PRODUCT_SUPER_GROUP_FLAG, OUC_ATTRIBUTE_FLAG, SBU_CODE_FLAG, PRODUCT_ATTRIBUTE_FLAG, " + 
			" ACCOUNT_OFFICER_FLAG, RS_STATUS_NT, RS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR, ORIENTATION, " + 
			" CAPTION_COL_1_LABEL, CAPTION_COL_2_LABEL, CAPTION_COL_3_LABEL, PARAMETER_1, PARAMETER_2, " + 
			" PARAMETER_3, PARAMETER_4, PARAMETER_5, SUPPRESS_ZEROS_FLAG, REPORT_TYPE, DISPLAY_TYPE, BURST_FLAG, PDF_WIDTH, PDF_HEIGHT,"
			+ "DD_REPORT_ID,TEMPLATE_NAME,PROMPT_ID_6,DISPLAY_ORDER,SCALLING_FACTOR,DD_FLAG, "
			+ "PROMPT_LABEL_1, PROMPT_LABEL_2, PROMPT_LABEL_3, PROMPT_LABEL_4, PROMPT_LABEL_5, PROMPT_LABEL_6, " 
			+ "PROMPT_POSITION_1, PROMPT_POSITION_2, PROMPT_POSITION_3, PROMPT_POSITION_4, PROMPT_POSITION_5, PROMPT_POSITION_6, " 
			+ "PROMPT_MACRO_MAPPINGS_1, PROMPT_MACRO_MAPPINGS_2, PROMPT_MACRO_MAPPINGS_3, PROMPT_MACRO_MAPPINGS_4, PROMPT_MACRO_MAPPINGS_5, PROMPT_MACRO_MAPPINGS_6) " +
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), "
			+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getReportId(), vObject.getReportDescription(), vObject.getReportTitle(),
			 vObject.getReportCategoryAt(), vObject.getReportCategory(), vObject.getSubCategoryAt(),
			 vObject.getSubCategory(), vObject.getLabelRowCount(), vObject.getLabelColCount(),
			 vObject.getProcedure1(), vObject.getFilterString(), vObject.getPromptId1(), vObject.getPromptId2(),
			 vObject.getPromptId3(), vObject.getPromptId4(), vObject.getPromptId5(), vObject.getCountryFlag(),
			 vObject.getLeBookFlag(), vObject.getLegalVehiclesFlag(), vObject.getRegionProvinceFlag(),
			 vObject.getBusinessGroupFlag(), vObject.getProductSuperGroupFlag(), vObject.getOucAttributeFlag(),
			 vObject.getSbuCodeFlag(), vObject.getProductAttributeFlag(), vObject.getAccountOfficerFlag(),
			 vObject.getRwStatusNt(), vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getOrientation(),
			 vObject.getCaption1(), vObject.getCaption2(), vObject.getCaption3(),
			 vObject.getParameter1(), vObject.getParameter2(), vObject.getParameter3(), vObject.getParameter4(),
			 vObject.getParameter5(), vObject.getSupressZeroFlag(), vObject.getReportType(),
			 vObject.getDisplayType(), vObject.getBurstFlag(), vObject.getPdfWidth(), vObject.getPdfHeight(),
			 vObject.getDdReportId(),vObject.getTemplateName(),vObject.getPromptId6(),vObject.getDisplayOrder(),
			 vObject.getScallingFactor(),vObject.getDdFlag(), vObject.getPromptLabel1(), vObject.getPromptLabel2(), vObject.getPromptLabel3(), vObject.getPromptLabel4(), vObject.getPromptLabel5(), vObject.getPromptLabel6(),
			 vObject.getPromptPosition1(),vObject.getPromptPosition2(),vObject.getPromptPosition3(),vObject.getPromptPosition4(),vObject.getPromptPosition5(),vObject.getPromptPosition6(),
			 vObject.getPromptMacroMappings1(),vObject.getPromptMacroMappings2(),vObject.getPromptMacroMappings3(),vObject.getPromptMacroMappings4(),vObject.getPromptMacroMappings5(),vObject.getPromptMacroMappings6()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(ReportsWriterVb vObject){
		String query = "Insert Into REPORT_SUITE_PEND( " + 
		"REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, REPORT_CATEGORY_AT, REPORT_CATEGORY, " + 
			" SUB_CATEGORY_AT, SUB_CATEGORY, LABEL_ROW_COUNT, LABEL_COL_COUNT, REP_PROCEDURE, " + 
			" FILTER_STRING, PROMPT_ID_1, PROMPT_ID_2, PROMPT_ID_3, PROMPT_ID_4, PROMPT_ID_5, " + 
			" COUNTRY_FLAG, LE_BOOK_FLAG, LEGAL_VEHICLES_FLAG, REGION_PROVINCE_FLAG, BUSINESS_GROUP_FLAG, " + 
			" PRODUCT_SUPER_GROUP_FLAG, OUC_ATTRIBUTE_FLAG, SBU_CODE_FLAG, PRODUCT_ATTRIBUTE_FLAG, " + 
			" ACCOUNT_OFFICER_FLAG, RS_STATUS_NT, RS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR, ORIENTATION, " + 
			" CAPTION_COL_1_LABEL, CAPTION_COL_2_LABEL, CAPTION_COL_3_LABEL, PARAMETER_1, PARAMETER_2, " + 
			" PARAMETER_3, PARAMETER_4, PARAMETER_5, SUPPRESS_ZEROS_FLAG, REPORT_TYPE, DISPLAY_TYPE, BURST_FLAG, PDF_WIDTH, PDF_HEIGHT,"
			+ "DD_REPORT_ID,TEMPLATE_NAME,PROMPT_ID_6,DISPLAY_ORDER,SCALLING_FACTOR,DD_FLAG, "
			+ "PROMPT_LABEL_1, PROMPT_LABEL_2, PROMPT_LABEL_3, PROMPT_LABEL_4, PROMPT_LABEL_5, PROMPT_LABEL_6, " 
			+ "PROMPT_POSITION_1, PROMPT_POSITION_2, PROMPT_POSITION_3, PROMPT_POSITION_4, PROMPT_POSITION_5, PROMPT_POSITION_6, " 
			+ "PROMPT_MACRO_MAPPINGS_1, PROMPT_MACRO_MAPPINGS_2, PROMPT_MACRO_MAPPINGS_3, PROMPT_MACRO_MAPPINGS_4, PROMPT_MACRO_MAPPINGS_5, PROMPT_MACRO_MAPPINGS_6) " +
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), "
			+ "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
		Object args[] = {vObject.getReportId(), vObject.getReportDescription(), vObject.getReportTitle(),
			 vObject.getReportCategoryAt(), vObject.getReportCategory(), vObject.getSubCategoryAt(),
			 vObject.getSubCategory(), vObject.getLabelRowCount(), vObject.getLabelColCount(),
			 vObject.getProcedure1(), vObject.getFilterString(), vObject.getPromptId1(), vObject.getPromptId2(),
			 vObject.getPromptId3(), vObject.getPromptId4(), vObject.getPromptId5(), vObject.getCountryFlag(),
			 vObject.getLeBookFlag(), vObject.getLegalVehiclesFlag(), vObject.getRegionProvinceFlag(),
			 vObject.getBusinessGroupFlag(), vObject.getProductSuperGroupFlag(), vObject.getOucAttributeFlag(),
			 vObject.getSbuCodeFlag(), vObject.getProductAttributeFlag(), vObject.getAccountOfficerFlag(),
			 vObject.getRwStatusNt(), vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getOrientation(),
			 vObject.getCaption1(), vObject.getCaption2(), vObject.getCaption3(),
			 vObject.getParameter1(), vObject.getParameter2(), vObject.getParameter3(), vObject.getParameter4(),
			 vObject.getParameter5(), vObject.getSupressZeroFlag(), vObject.getReportType(),
			 vObject.getDisplayType(), vObject.getBurstFlag(), vObject.getPdfWidth(), vObject.getPdfHeight(),
			 vObject.getDdReportId(),vObject.getTemplateName(),vObject.getPromptId6(),vObject.getDisplayOrder(),vObject.getScallingFactor(),vObject.getDdFlag(),
			 vObject.getPromptLabel1(), vObject.getPromptLabel2(), vObject.getPromptLabel3(), vObject.getPromptLabel4(), vObject.getPromptLabel5(), vObject.getPromptLabel6(),
			 vObject.getPromptPosition1(),vObject.getPromptPosition2(),vObject.getPromptPosition3(),vObject.getPromptPosition4(),vObject.getPromptPosition5(),vObject.getPromptPosition6(),
			 vObject.getPromptMacroMappings1(),vObject.getPromptMacroMappings2(),vObject.getPromptMacroMappings3(),vObject.getPromptMacroMappings4(),vObject.getPromptMacroMappings5(),vObject.getPromptMacroMappings6()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(ReportsWriterVb vObject){
		String query = "Insert Into REPORT_SUITE_PEND( " + 
		"REPORT_ID, REPORT_DESCRIPTION, REPORT_TITLE, REPORT_CATEGORY_AT, REPORT_CATEGORY, " + 
			" SUB_CATEGORY_AT, SUB_CATEGORY, LABEL_ROW_COUNT, LABEL_COL_COUNT, REP_PROCEDURE, " + 
			" FILTER_STRING, PROMPT_ID_1, PROMPT_ID_2, PROMPT_ID_3, PROMPT_ID_4, PROMPT_ID_5, " + 
			" COUNTRY_FLAG, LE_BOOK_FLAG, LEGAL_VEHICLES_FLAG, REGION_PROVINCE_FLAG, BUSINESS_GROUP_FLAG, " + 
			" PRODUCT_SUPER_GROUP_FLAG, OUC_ATTRIBUTE_FLAG, SBU_CODE_FLAG, PRODUCT_ATTRIBUTE_FLAG, " + 
			" ACCOUNT_OFFICER_FLAG, RS_STATUS_NT, RS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR, ORIENTATION, " + 
			" CAPTION_COL_1_LABEL, CAPTION_COL_2_LABEL, CAPTION_COL_3_LABEL, PARAMETER_1, PARAMETER_2, " + 
			" PARAMETER_3, PARAMETER_4, PARAMETER_5, SUPPRESS_ZEROS_FLAG, REPORT_TYPE, DISPLAY_TYPE, BURST_FLAG, PDF_WIDTH, PDF_HEIGHT, "
			+ "DD_REPORT_ID,TEMPLATE_NAME,PROMPT_ID_6,DISPLAY_ORDER,SCALLING_FACTOR,DD_FLAG, "
			+ "PROMPT_LABEL_1, PROMPT_LABEL_2, PROMPT_LABEL_3, PROMPT_LABEL_4, PROMPT_LABEL_5, PROMPT_LABEL_6, " 
			+ "PROMPT_POSITION_1, PROMPT_POSITION_2, PROMPT_POSITION_3, PROMPT_POSITION_4, PROMPT_POSITION_5, PROMPT_POSITION_6, " 
			+ "PROMPT_MACRO_MAPPINGS_1, PROMPT_MACRO_MAPPINGS_2, PROMPT_MACRO_MAPPINGS_3, PROMPT_MACRO_MAPPINGS_4, PROMPT_MACRO_MAPPINGS_5, PROMPT_MACRO_MAPPINGS_6) " +
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  " + 
			" ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getReportId(), vObject.getReportDescription(), vObject.getReportTitle(), 
			 vObject.getReportCategoryAt(), vObject.getReportCategory(), vObject.getSubCategoryAt(), 
			 vObject.getSubCategory(), vObject.getLabelRowCount(), vObject.getLabelColCount(), 
			 vObject.getProcedure1(), vObject.getFilterString(), vObject.getPromptId1(), vObject.getPromptId2(), 
			 vObject.getPromptId3(), vObject.getPromptId4(), vObject.getPromptId5(), vObject.getCountryFlag(), 
			 vObject.getLeBookFlag(), vObject.getLegalVehiclesFlag(), vObject.getRegionProvinceFlag(), 
			 vObject.getBusinessGroupFlag(), vObject.getProductSuperGroupFlag(), vObject.getOucAttributeFlag(), 
			 vObject.getSbuCodeFlag(), vObject.getProductAttributeFlag(), vObject.getAccountOfficerFlag(), 
			 vObject.getRwStatusNt(), vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getOrientation(), vObject.getCaption1(), vObject.getCaption2(), 
			 vObject.getCaption3(), vObject.getParameter1(), vObject.getParameter2(), 
			 vObject.getParameter3(), vObject.getParameter4(), vObject.getParameter5(), vObject.getSupressZeroFlag(), 
			 vObject.getReportType(), vObject.getDisplayType(), vObject.getBurstFlag(), vObject.getPdfWidth(), vObject.getPdfHeight(),
			 vObject.getDdReportId(),vObject.getTemplateName(),vObject.getPromptId6(),vObject.getDisplayOrder(),vObject.getScallingFactor(),vObject.getDdFlag()
			 , vObject.getPromptLabel1(), vObject.getPromptLabel2(), vObject.getPromptLabel3(), vObject.getPromptLabel4(), vObject.getPromptLabel5(), vObject.getPromptLabel6(),
			 vObject.getPromptPosition1(),vObject.getPromptPosition2(),vObject.getPromptPosition3(),vObject.getPromptPosition4(),vObject.getPromptPosition5(),vObject.getPromptPosition6(),
			 vObject.getPromptMacroMappings1(),vObject.getPromptMacroMappings2(),vObject.getPromptMacroMappings3(),vObject.getPromptMacroMappings4(),vObject.getPromptMacroMappings5(),vObject.getPromptMacroMappings6()};
			 
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(ReportsWriterVb vObject){
		String query = "Update REPORT_SUITE Set " + 
		"REPORT_DESCRIPTION = ?, REPORT_TITLE = ?, REPORT_CATEGORY_AT = ?, REPORT_CATEGORY = ?, " + 
		" SUB_CATEGORY_AT = ?, SUB_CATEGORY = ?, LABEL_ROW_COUNT = ?, LABEL_COL_COUNT = ?, " + 
		" REP_PROCEDURE = ?, FILTER_STRING = ?, PROMPT_ID_1 = ?, PROMPT_ID_2 = ?, PROMPT_ID_3 = ?, " + 
		" PROMPT_ID_4 = ?, PROMPT_ID_5 = ?, COUNTRY_FLAG = ?, LE_BOOK_FLAG = ?, LEGAL_VEHICLES_FLAG = ?, " + 
		" REGION_PROVINCE_FLAG = ?, BUSINESS_GROUP_FLAG = ?, PRODUCT_SUPER_GROUP_FLAG = ?, " + 
		" OUC_ATTRIBUTE_FLAG = ?, SBU_CODE_FLAG = ?, PRODUCT_ATTRIBUTE_FLAG = ?, ACCOUNT_OFFICER_FLAG = ?, " + 
		" RS_STATUS_NT = ?, RS_STATUS = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" ORIENTATION = ?, CAPTION_COL_1_LABEL = ?, CAPTION_COL_2_LABEL = ?, CAPTION_COL_3_LABEL = ?, " + 
		" PARAMETER_1 = ?, PARAMETER_2 = ?, PARAMETER_3 = ?, PARAMETER_4 = ?, PARAMETER_5 = ?, " + 
		" SUPPRESS_ZEROS_FLAG = ?, REPORT_TYPE = ?, DISPLAY_TYPE = ?, BURST_FLAG = ? , PDF_WIDTH = ? , PDF_HEIGHT = ? ," + 
		" DD_REPORT_ID= ?,TEMPLATE_NAME= ?,PROMPT_ID_6= ?,DISPLAY_ORDER= ?,SCALLING_FACTOR= ?,DD_FLAG= ?, "
		+ "PROMPT_LABEL_1 = ?, PROMPT_LABEL_2 = ?, PROMPT_LABEL_3 = ?, PROMPT_LABEL_4 = ?, PROMPT_LABEL_5 = ?, PROMPT_LABEL_6 = ?, "
		+ "PROMPT_POSITION_1 = ?, PROMPT_POSITION_2 = ?, PROMPT_POSITION_3 = ?, PROMPT_POSITION_4 = ?, PROMPT_POSITION_5 = ?, PROMPT_POSITION_6 = ?, "
		+ "PROMPT_MACRO_MAPPINGS_1 = ?, PROMPT_MACRO_MAPPINGS_2 = ?, PROMPT_MACRO_MAPPINGS_3 = ?, PROMPT_MACRO_MAPPINGS_4 = ?, PROMPT_MACRO_MAPPINGS_5 = ?, PROMPT_MACRO_MAPPINGS_6 = ? "+
		"Where REPORT_ID = ? ";

		Object args[] = {vObject.getReportDescription(), vObject.getReportTitle(), vObject.getReportCategoryAt(),
		 vObject.getReportCategory(), vObject.getSubCategoryAt(), vObject.getSubCategory(),
		 vObject.getLabelRowCount(), vObject.getLabelColCount(), vObject.getProcedure1(),
		 vObject.getFilterString(), vObject.getPromptId1(), vObject.getPromptId2(), vObject.getPromptId3(),
		 vObject.getPromptId4(), vObject.getPromptId5(), vObject.getCountryFlag(), vObject.getLeBookFlag(),
		 vObject.getLegalVehiclesFlag(), vObject.getRegionProvinceFlag(), vObject.getBusinessGroupFlag(),
		 vObject.getProductSuperGroupFlag(), vObject.getOucAttributeFlag(), vObject.getSbuCodeFlag(),
		 vObject.getProductAttributeFlag(), vObject.getAccountOfficerFlag(), vObject.getRwStatusNt(),
		 vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getOrientation(),
		 vObject.getCaption1(), vObject.getCaption2(), vObject.getCaption3(),
		 vObject.getParameter1(), vObject.getParameter2(), vObject.getParameter3(), vObject.getParameter4(),
		 vObject.getParameter5(), vObject.getSupressZeroFlag(), vObject.getReportType(),
		 vObject.getDisplayType(), vObject.getBurstFlag(), vObject.getPdfWidth(), vObject.getPdfHeight(), 
		 vObject.getDdReportId(),vObject.getTemplateName(),vObject.getPromptId6(),vObject.getDisplayOrder(),
		 vObject.getScallingFactor(),vObject.getDdFlag()
		 , vObject.getPromptLabel1(), vObject.getPromptLabel2(), vObject.getPromptLabel3(), vObject.getPromptLabel4(), vObject.getPromptLabel5(), vObject.getPromptLabel6(),
		 vObject.getPromptPosition1(),vObject.getPromptPosition2(),vObject.getPromptPosition3(),vObject.getPromptPosition4(),vObject.getPromptPosition5(),vObject.getPromptPosition6(),
		 vObject.getPromptMacroMappings1(),vObject.getPromptMacroMappings2(),vObject.getPromptMacroMappings3(),vObject.getPromptMacroMappings4(),vObject.getPromptMacroMappings5(),vObject.getPromptMacroMappings6(),
		vObject.getReportId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(ReportsWriterVb vObject){
		String query = "Update REPORT_SUITE_PEND Set " + 
		"REPORT_DESCRIPTION = ?, REPORT_TITLE = ?, REPORT_CATEGORY_AT = ?, REPORT_CATEGORY = ?, " + 
		" SUB_CATEGORY_AT = ?, SUB_CATEGORY = ?, LABEL_ROW_COUNT = ?, LABEL_COL_COUNT = ?, " + 
		" REP_PROCEDURE = ?, FILTER_STRING = ?, PROMPT_ID_1 = ?, PROMPT_ID_2 = ?, PROMPT_ID_3 = ?, " + 
		" PROMPT_ID_4 = ?, PROMPT_ID_5 = ?, COUNTRY_FLAG = ?, LE_BOOK_FLAG = ?, LEGAL_VEHICLES_FLAG = ?, " + 
		" REGION_PROVINCE_FLAG = ?, BUSINESS_GROUP_FLAG = ?, PRODUCT_SUPER_GROUP_FLAG = ?, " + 
		" OUC_ATTRIBUTE_FLAG = ?, SBU_CODE_FLAG = ?, PRODUCT_ATTRIBUTE_FLAG = ?, ACCOUNT_OFFICER_FLAG = ?, " + 
		" RS_STATUS_NT = ?, RS_STATUS = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" ORIENTATION = ?, CAPTION_COL_1_LABEL = ?, CAPTION_COL_2_LABEL = ?, CAPTION_COL_3_LABEL = ?, " + 
		" PARAMETER_1 = ?, PARAMETER_2 = ?, PARAMETER_3 = ?, PARAMETER_4 = ?, PARAMETER_5 = ?, " + 
		" SUPPRESS_ZEROS_FLAG = ?, REPORT_TYPE = ?, DISPLAY_TYPE = ?, BURST_FLAG = ? , PDF_WIDTH = ? , PDF_HEIGHT = ? ," + 
		" DD_REPORT_ID= ?,TEMPLATE_NAME= ?,PROMPT_ID_6= ?,DISPLAY_ORDER= ?,SCALLING_FACTOR= ?,DD_FLAG= ?, "
		+ "PROMPT_LABEL_1 = ?, PROMPT_LABEL_2 = ?, PROMPT_LABEL_3 = ?, PROMPT_LABEL_4 = ?, PROMPT_LABEL_5 = ?, PROMPT_LABEL_6 = ?, "
		+ "PROMPT_POSITION_1 = ?, PROMPT_POSITION_2 = ?, PROMPT_POSITION_3 = ?, PROMPT_POSITION_4 = ?, PROMPT_POSITION_5 = ?, PROMPT_POSITION_6 = ?, "
		+ "PROMPT_MACRO_MAPPINGS_1 = ?, PROMPT_MACRO_MAPPINGS_2 = ?, PROMPT_MACRO_MAPPINGS_3 = ?, PROMPT_MACRO_MAPPINGS_4 = ?, PROMPT_MACRO_MAPPINGS_5 = ?, PROMPT_MACRO_MAPPINGS_6 = ? "+
		"Where REPORT_ID = ? ";

		Object args[] = {vObject.getReportDescription(), vObject.getReportTitle(), vObject.getReportCategoryAt(),
		 vObject.getReportCategory(), vObject.getSubCategoryAt(), vObject.getSubCategory(),
		 vObject.getLabelRowCount(), vObject.getLabelColCount(), vObject.getProcedure1(),
		 vObject.getFilterString(), vObject.getPromptId1(), vObject.getPromptId2(), vObject.getPromptId3(),
		 vObject.getPromptId4(), vObject.getPromptId5(), vObject.getCountryFlag(), vObject.getLeBookFlag(),
		 vObject.getLegalVehiclesFlag(), vObject.getRegionProvinceFlag(), vObject.getBusinessGroupFlag(),
		 vObject.getProductSuperGroupFlag(), vObject.getOucAttributeFlag(), vObject.getSbuCodeFlag(),
		 vObject.getProductAttributeFlag(), vObject.getAccountOfficerFlag(), vObject.getRwStatusNt(),
		 vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getOrientation(),
		 vObject.getCaption1(), vObject.getCaption2(), vObject.getCaption3(),
		 vObject.getParameter1(), vObject.getParameter2(), vObject.getParameter3(), vObject.getParameter4(),
		 vObject.getParameter5(), vObject.getSupressZeroFlag(), vObject.getReportType(),
		 vObject.getDisplayType(), vObject.getBurstFlag(), vObject.getPdfWidth(), vObject.getPdfHeight(), 
		 vObject.getDdReportId(),vObject.getTemplateName(),vObject.getPromptId6(),vObject.getDisplayOrder(),
		 vObject.getScallingFactor(),vObject.getDdFlag()
		 , vObject.getPromptLabel1(), vObject.getPromptLabel2(), vObject.getPromptLabel3(), vObject.getPromptLabel4(), vObject.getPromptLabel5(), vObject.getPromptLabel6(),
		 vObject.getPromptPosition1(),vObject.getPromptPosition2(),vObject.getPromptPosition3(),vObject.getPromptPosition4(),vObject.getPromptPosition5(),vObject.getPromptPosition6(),
		 vObject.getPromptMacroMappings1(),vObject.getPromptMacroMappings2(),vObject.getPromptMacroMappings3(),vObject.getPromptMacroMappings4(),vObject.getPromptMacroMappings5(),vObject.getPromptMacroMappings6(),
		vObject.getReportId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(ReportsWriterVb vObject){
		String query = "Delete From REPORT_SUITE Where " + 
		"REPORT_ID = ? " ;

		Object args[] = {vObject.getReportId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doDeleteRSLinker(ReportsWriterVb vObject){
		try{
			String query = "Delete From RS_REPORT_CAT_LINKER Where REPORT_ID = ? " ;
			Object args[] = {vObject.getReportId()};
			return getJdbcTemplate().update(query,args);
		}catch(Exception e){
			return 0;
		}
	}

	@Override
	protected int deletePendingRecord(ReportsWriterVb vObject){
		String query = "Delete From REPORT_SUITE_PEND Where " + 
		"REPORT_ID = ? " ;

		Object args[] = {vObject.getReportId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(ReportsWriterVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " REPORT_ID:" + vObject.getReportId();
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
	protected String getAuditString(ReportsWriterVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getReportId()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getReportId().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getReportDescription()))
				strAudit.append("REPORT_DESCRIPTION"+auditDelimiterColVal+vObject.getReportDescription().trim());
			else
				strAudit.append("REPORT_DESCRIPTION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getReportTitle()))
				strAudit.append("REPORT_TITLE"+auditDelimiterColVal+vObject.getReportTitle().trim());
			else
				strAudit.append("REPORT_TITLE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("REPORT_CATEGORY_AT"+auditDelimiterColVal+vObject.getReportCategoryAt());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getReportCategory()))
				strAudit.append("REPORT_CATEGORY"+auditDelimiterColVal+vObject.getReportCategory().trim());
			else
				strAudit.append("REPORT_CATEGORY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("SUB_CATEGORY_AT"+auditDelimiterColVal+vObject.getSubCategoryAt());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getSubCategory()))
				strAudit.append("SUB_CATEGORY"+auditDelimiterColVal+vObject.getSubCategory().trim());
			else
				strAudit.append("SUB_CATEGORY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("LABEL_ROW_COUNT"+auditDelimiterColVal+vObject.getLabelRowCount());
			strAudit.append(auditDelimiter);
			strAudit.append("LABEL_COL_COUNT"+auditDelimiterColVal+vObject.getLabelColCount());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getProcedure1()))
				strAudit.append("REP_PROCEDURE"+auditDelimiterColVal+vObject.getProcedure1().trim());
			else
				strAudit.append("REP_PROCEDURE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getFilterString()))
				strAudit.append("FILTER_STRING"+auditDelimiterColVal+vObject.getFilterString().trim());
			else
				strAudit.append("FILTER_STRING"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getPromptId1()))
				strAudit.append("PROMPT_ID_1"+auditDelimiterColVal+vObject.getPromptId1().trim());
			else
				strAudit.append("PROMPT_ID_1"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptLabel1()))
				strAudit.append("PROMPT_LABEL_1"+auditDelimiterColVal+vObject.getPromptLabel1().trim());
			else
				strAudit.append("PROMPT_LABEL_1"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptMacroMappings1()))
				strAudit.append("PROMPT_MACRO_MAPPINGS_1"+auditDelimiterColVal+vObject.getPromptMacroMappings1().trim());
			else
				strAudit.append("PROMPT_MACRO_MAPPINGS_1"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getPromptId2()))
				strAudit.append("PROMPT_ID_2"+auditDelimiterColVal+vObject.getPromptId2().trim());
			else
				strAudit.append("PROMPT_ID_2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptLabel2()))
				strAudit.append("PROMPT_LABEL_2"+auditDelimiterColVal+vObject.getPromptLabel2().trim());
			else
				strAudit.append("PROMPT_LABEL_2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptMacroMappings2()))
				strAudit.append("PROMPT_MACRO_MAPPINGS_2"+auditDelimiterColVal+vObject.getPromptMacroMappings2().trim());
			else
				strAudit.append("PROMPT_MACRO_MAPPINGS_2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getPromptId3()))
				strAudit.append("PROMPT_ID_3"+auditDelimiterColVal+vObject.getPromptId3().trim());
			else
				strAudit.append("PROMPT_ID_3"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptLabel3()))
				strAudit.append("PROMPT_LABEL_3"+auditDelimiterColVal+vObject.getPromptLabel3().trim());
			else
				strAudit.append("PROMPT_LABEL_3"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptMacroMappings3()))
				strAudit.append("PROMPT_MACRO_MAPPINGS_3"+auditDelimiterColVal+vObject.getPromptMacroMappings3().trim());
			else
				strAudit.append("PROMPT_MACRO_MAPPINGS_3"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getPromptId4()))
				strAudit.append("PROMPT_ID_4"+auditDelimiterColVal+vObject.getPromptId4().trim());
			else
				strAudit.append("PROMPT_ID_4"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptLabel4()))
				strAudit.append("PROMPT_LABEL_4"+auditDelimiterColVal+vObject.getPromptLabel4().trim());
			else
				strAudit.append("PROMPT_LABEL_4"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptMacroMappings4()))
				strAudit.append("PROMPT_MACRO_MAPPINGS_4"+auditDelimiterColVal+vObject.getPromptMacroMappings4().trim());
			else
				strAudit.append("PROMPT_MACRO_MAPPINGS_4"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getPromptId5()))
				strAudit.append("PROMPT_ID_5"+auditDelimiterColVal+vObject.getPromptId5().trim());
			else
				strAudit.append("PROMPT_ID_5"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptLabel5()))
				strAudit.append("PROMPT_LABEL_5"+auditDelimiterColVal+vObject.getPromptLabel5().trim());
			else
				strAudit.append("PROMPT_LABEL_5"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptMacroMappings5()))
				strAudit.append("PROMPT_MACRO_MAPPINGS_5"+auditDelimiterColVal+vObject.getPromptMacroMappings5().trim());
			else
				strAudit.append("PROMPT_MACRO_MAPPINGS_5"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptId6()))
				strAudit.append("PROMPT_ID_6"+auditDelimiterColVal+vObject.getPromptId6().trim());
			else
				strAudit.append("PROMPT_ID_6"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptLabel6()))
				strAudit.append("PROMPT_LABEL_6"+auditDelimiterColVal+vObject.getPromptLabel6().trim());
			else
				strAudit.append("PROMPT_LABEL_6"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPromptMacroMappings6()))
				strAudit.append("PROMPT_MACRO_MAPPINGS_6"+auditDelimiterColVal+vObject.getPromptMacroMappings6().trim());
			else
				strAudit.append("PROMPT_MACRO_MAPPINGS_6"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getCountryFlag()))
				strAudit.append("COUNTRY_FLAG"+auditDelimiterColVal+vObject.getCountryFlag().trim());
			else
				strAudit.append("COUNTRY_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getLeBookFlag()))
				strAudit.append("LE_BOOK_FLAG"+auditDelimiterColVal+vObject.getLeBookFlag().trim());
			else
				strAudit.append("LE_BOOK_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getLegalVehiclesFlag()))
				strAudit.append("LEGAL_VEHICLES_FLAG"+auditDelimiterColVal+vObject.getLegalVehiclesFlag().trim());
			else
				strAudit.append("LEGAL_VEHICLES_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getRegionProvinceFlag()))
				strAudit.append("REGION_PROVINCE_FLAG"+auditDelimiterColVal+vObject.getRegionProvinceFlag().trim());
			else
				strAudit.append("REGION_PROVINCE_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getBusinessGroupFlag()))
				strAudit.append("BUSINESS_GROUP_FLAG"+auditDelimiterColVal+vObject.getBusinessGroupFlag().trim());
			else
				strAudit.append("BUSINESS_GROUP_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getProductSuperGroupFlag()))
				strAudit.append("PRODUCT_SUPER_GROUP_FLAG"+auditDelimiterColVal+vObject.getProductSuperGroupFlag().trim());
			else
				strAudit.append("PRODUCT_SUPER_GROUP_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getOucAttributeFlag()))
				strAudit.append("OUC_ATTRIBUTE_FLAG"+auditDelimiterColVal+vObject.getOucAttributeFlag().trim());
			else
				strAudit.append("OUC_ATTRIBUTE_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getSbuCodeFlag()))
				strAudit.append("SBU_CODE_FLAG"+auditDelimiterColVal+vObject.getSbuCodeFlag().trim());
			else
				strAudit.append("SBU_CODE_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getProductAttributeFlag()))
				strAudit.append("PRODUCT_ATTRIBUTE_FLAG"+auditDelimiterColVal+vObject.getProductAttributeFlag().trim());
			else
				strAudit.append("PRODUCT_ATTRIBUTE_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getAccountOfficerFlag()))
				strAudit.append("ACCOUNT_OFFICER_FLAG"+auditDelimiterColVal+vObject.getAccountOfficerFlag().trim());
			else
				strAudit.append("ACCOUNT_OFFICER_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("RS_STATUS_NT"+auditDelimiterColVal+vObject.getRwStatusNt());
			strAudit.append(auditDelimiter);
			strAudit.append("RS_STATUS"+auditDelimiterColVal+vObject.getRwStatus());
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

			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getOrientation()))
				strAudit.append("ORIENTATION"+auditDelimiterColVal+vObject.getOrientation().trim());
			else
				strAudit.append("ORIENTATION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getCaption1()))
				strAudit.append("CAPTION_COL_1_LABEL"+auditDelimiterColVal+vObject.getCaption1().trim());
			else
				strAudit.append("CAPTION_COL_1_LABEL"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getCaption2()))
				strAudit.append("CAPTION_COL_2_LABEL"+auditDelimiterColVal+vObject.getCaption2().trim());
			else
				strAudit.append("CAPTION_COL_2_LABEL"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getCaption3()))
				strAudit.append("CAPTION_COL_3_LABEL"+auditDelimiterColVal+vObject.getCaption3().trim());
			else
				strAudit.append("CAPTION_COL_3_LABEL"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getParameter1()))
				strAudit.append("PARAMETER_1"+auditDelimiterColVal+vObject.getParameter1().trim());
			else
				strAudit.append("PARAMETER_1"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getParameter2()))
				strAudit.append("PARAMETER_2"+auditDelimiterColVal+vObject.getParameter2().trim());
			else
				strAudit.append("PARAMETER_2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getParameter3()))
				strAudit.append("PARAMETER_3"+auditDelimiterColVal+vObject.getParameter3().trim());
			else
				strAudit.append("PARAMETER_3"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getParameter4()))
				strAudit.append("PARAMETER_4"+auditDelimiterColVal+vObject.getParameter4().trim());
			else
				strAudit.append("PARAMETER_4"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getParameter5()))
				strAudit.append("PARAMETER_5"+auditDelimiterColVal+vObject.getParameter5().trim());
			else
				strAudit.append("PARAMETER_5"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getSupressZeroFlag()))
				strAudit.append("SUPPRESS_ZEROS_FLAG"+auditDelimiterColVal+vObject.getSupressZeroFlag().trim());
			else
				strAudit.append("SUPPRESS_ZEROS_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getReportType()))
				strAudit.append("REPORT_TYPE"+auditDelimiterColVal+vObject.getReportType().trim());
			else
				strAudit.append("REPORT_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getDisplayType()))
				strAudit.append("DISPLAY_TYPE"+auditDelimiterColVal+vObject.getDisplayType().trim());
			else
				strAudit.append("DISPLAY_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("DISPLAY_ORDER"+auditDelimiterColVal+vObject.getDisplayOrder());
			strAudit.append(auditDelimiter);	
			strAudit.append("SCALLING_FACTOR"+auditDelimiterColVal+vObject.getScallingFactor());
			strAudit.append(auditDelimiter);	
			
			if(ValidationUtil.isValid(vObject.getDdFlag()))
				strAudit.append("DD_FLAG"+auditDelimiterColVal+vObject.getDdFlag().trim());
			else
				strAudit.append("DD_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDdReportId()))
				strAudit.append("DD_REPORT_ID"+auditDelimiterColVal+vObject.getDdReportId().trim());
			else
				strAudit.append("DD_REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getTemplateName()))
				strAudit.append("TEMPLATE_NAME"+auditDelimiterColVal+vObject.getTemplateName().trim());
			else
				strAudit.append("TEMPLATE_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getBurstFlag()))
				strAudit.append("BURST_FLAG"+auditDelimiterColVal+vObject.getBurstFlag().trim());
			else
				strAudit.append("BURST_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			strAudit.append("PDF_WIDTH"+auditDelimiterColVal+vObject.getPdfWidth());
			strAudit.append(auditDelimiter);
			strAudit.append("PDF_HEIGHT"+auditDelimiterColVal+vObject.getPdfHeight());
			strAudit.append(auditDelimiter);
			/*if(ValidationUtil.isValid(vObject.getPromptLabel1()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getPromptLabel1().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getPromptLabel2()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getPromptLabel2().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getPromptLabel3()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getPromptLabel3().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getPromptLabel4()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getPromptLabel4().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getPromptLabel5()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getPromptLabel5().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getPromptLabel6()))
				strAudit.append("REPORT_ID"+auditDelimiterColVal+vObject.getPromptLabel6().trim());
			else
				strAudit.append("REPORT_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);*/
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	public List<ReportsWriterVb> getQueryResultsReportCatLinker(ReportsWriterVb dObj, int intStatus){
		setServiceDefaults();
		List<ReportsWriterVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("SELECT TAPPR.REPORT_ID,TAPPR.RS_CATEGORY FROM RS_REPORT_CAT_LINKER TAPPR WHERE TAPPR.REPORT_ID = ? AND TAPPR.RS_CATEGORY = ? ");

		StringBuffer strQueryPend = new StringBuffer("SELECT TPend.REPORT_ID,TPend.RS_CATEGORY FROM RS_REPORT_CAT_LINKER_PEND TPend Where TPend.REPORT_ID = ? AND TPEND.RS_CATEGORY = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportId());	//[REPORT_ID]
		objParams[1] = new String(dObj.getReportCatLink());	//[REPORT_Category]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getReportLinkMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getReportLinkMapper());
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
	public RowMapper getReportLinkMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
				reportsWriterVb.setReportId(rs.getString("REPORT_ID"));
				reportsWriterVb.setReportCatLink(rs.getString("RS_CATEGORY"));
				return reportsWriterVb;
			}
		};
		return mapper;
	}
	protected int doUpdatePendReportLink(ReportsWriterVb vObject){
		String query = "Update RS_REPORT_CAT_LINKER_PEND Set " + 
		" RS_CATEGORY = ?, RS_LINK_STATUS_NT = ?, RS_LINK_STATUS = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ? "+
		" Where REPORT_ID = ? ";

		Object args[] = {vObject.getReportCatLink(),vObject.getRwStatusNt(),
		 vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),vObject.getReportId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateApprReportLink(ReportsWriterVb vObject){
		String query = "Update RS_REPORT_CAT_LINKER Set " + 
		" RS_CATEGORY = ?, RS_LINK_STATUS_NT = ?, RS_LINK_STATUS = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ? "+
		" Where REPORT_ID = ? ";

		Object args[] = {vObject.getReportCatLink(),vObject.getRwStatusNt(),
		 vObject.getRwStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),vObject.getReportId()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionReportLinkPendWithDc(ReportsWriterVb vObject){
		String query = "Insert Into RS_REPORT_CAT_LINKER_PEND( " + 
				" REPORT_ID, RS_CATEGORY, RS_LINK_STATUS_NT, RS_LINK_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
				" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR) " +
				" Values (?, ?, ?, ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103), ?, ?)";

		Object args[] = {vObject.getReportId(), vObject.getReportCatLink(),
			 vObject.getRwStatusNt(), vObject.getRwStatus(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator()};
			 
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionApprReportLinker(ReportsWriterVb vObject){
		String query = "Insert Into RS_REPORT_CAT_LINKER( " + 
				" REPORT_ID, RS_CATEGORY, RS_LINK_STATUS_NT, RS_LINK_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
				" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR) " +
				" Values (?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate(), ?, ?)";

		Object args[] = {vObject.getReportId(), vObject.getReportCatLink(),vObject.getRwStatusNt(), vObject.getRwStatus(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(), vObject.getRecordIndicator()};
			 
		return getJdbcTemplate().update(query,args);
	}
	public List<ReportsWriterVb> getQueryResultsCategory(ReportsWriterVb dObj, int intStatus){
		setServiceDefaults();
		List<ReportsWriterVb> collTemp = null;
		final int intKeyFieldsCount = 0;
		StringBuffer strQueryAppr = new StringBuffer("Select RS_CATEGORY||'-'||RS_PARENT_CATEGORY RS_CATEGORY from RS_CATEGORIES WHERE RS_CATEGORY||'-'||RS_PARENT_CATEGORY = '"+dObj.getReportCategoriesHier()+"' ");
		Object objParams[] = new Object[intKeyFieldsCount];
		try
		{
			logger.info("Executing approved query for Report category and Parent Category");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getReportCategoryMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	protected int doInsertionApprReportCatgegory(ReportsWriterVb vObject,String category,String CategoryDesc,String parentCategory){
		String query = "Insert Into RS_CATEGORIES( " + 
				" RS_CATEGORY, RS_CATEGORY_DESC, RS_PARENT_CATEGORY,RS_CAT_STATUS_NT, RS_CAT_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, " + 
				" DATE_LAST_MODIFIED, DATE_CREATION, RECORD_INDICATOR_NT, RECORD_INDICATOR) " +
				" Values (?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate(), ?, ?)";

		Object args[] = {category, CategoryDesc ,parentCategory,vObject.getRwStatusNt(), vObject.getRwStatus(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(), vObject.getRecordIndicator()};
			 
		return getJdbcTemplate().update(query,args);
	}
	public RowMapper getReportCategoryMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
				reportsWriterVb.setReportCategoriesHier(rs.getString("RS_CATEGORY"));
				return reportsWriterVb;
			}
		};
		return mapper;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(ReportsWriterVb vObject) throws RuntimeCustomException  {
		List<ReportsWriterVb> collTemp = null;
		List<ReportsWriterVb> reportLinkerlst = null;
		List<ReportsWriterVb> reportCategorylst = null;
		ReportsWriterVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		vObject.setReportCategory("NA");
		vObject.setSubCategory("NA");
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<ReportsWriterVb>)collTemp).get(0);
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		//reportCategorylst = getQueryResultsCategory(vObject, Constants.STATUS_ZERO);
		if(ValidationUtil.isValid(vObject.getReportCategoriesHier())){
			String newFolderCreation[] = vObject.getReportCategoriesHier().split("\\[");
			if(newFolderCreation.length > 0){
				for(String newFolderDetail : newFolderCreation){
					if(!ValidationUtil.isValid(newFolderDetail)){
						continue;
					}
					String newFolderSub[] = newFolderDetail.split("-");
					/*if(vObject.getDeleteReportCategories().contains(newFolderSub[0])){
						continue;
					}*/
					retVal = doInsertionApprReportCatgegory(vObject,newFolderSub[0],newFolderSub[1],newFolderSub[2]);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
		}
		retVal = doDeleteRSLinker(vObject);
		if(ValidationUtil.isValid(vObject.getReportCatLink())){
			String reportLink[] = vObject.getReportCatLink().split("-");
			for(String reportCat : reportLink){
				ReportsWriterVb vObjectLocal = new ReportsWriterVb();
				vObjectLocal = vObject;
				vObjectLocal.setReportCatLink(reportCat);
				//reportLinkerlst = getQueryResultsReportCatLinker(vObjectLocal, Constants.STATUS_ZERO);
				retVal = doInsertionApprReportLinker(vObjectLocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectlocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(ReportsWriterVb vObject) throws RuntimeCustomException {
		List<ReportsWriterVb> collTemp = null;
		List<ReportsWriterVb> reportLinkerlst = null;
		ReportsWriterVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = ((ArrayList<ReportsWriterVb>)collTemp).get(0);

			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_INSERT);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			reportLinkerlst = getQueryResults(vObject, Constants.STATUS_PENDING);
		}else{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);

			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//This is required for Audit Trail.
			if (collTemp.size() > 0){
				vObjectlocal = ((ArrayList<ReportsWriterVb>)collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
		    vObject.setDateCreation(vObjectlocal.getDateCreation());
		 // Record is there in approved, but not in pending.  So add it to pending
		    vObject.setVerifier(0);
		    vObject.setRecordIndicator(Constants.STATUS_UPDATE);
		    retVal = doInsertionPendWithDc(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		/*Insert or update Report Linker Table - Deepak kumaran - UBA*/
		reportLinkerlst = getQueryResultsReportCatLinker(vObject, Constants.STATUS_PENDING);
		if(reportLinkerlst != null && reportLinkerlst.size() > 0){
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_INSERT);
				retVal = doUpdatePendReportLink(vObject);
			}else{
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doUpdatePendReportLink(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}else{
			vObject.setRecordIndicator(Constants.STATUS_UPDATE);
		    retVal = doInsertionReportLinkPendWithDc(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public List<ReportsWriterVb> getReportCategories(ReportsWriterVb vObject){
		setServiceDefaults();
		final int intKeyFieldsCount = 0;
		String query = new String("Select t1.rs_Parent_category,(Select t2.RS_Category_Desc from rs_categories t2 where t2.rs_category = t1.rs_Parent_category) Parent_cat_desc,"+ 
				" t1.rs_category,t1.rs_category_desc from rs_categories T1 ");
		Object params[] = new Object[intKeyFieldsCount];
		/*params[0] = intCurrentUserId;*/
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
					reporterWriterVb.setReportCategory(rs.getString("rs_Parent_category"));
					reporterWriterVb.setReportCategoryDesc(rs.getString("Parent_cat_desc"));
					reporterWriterVb.setSubCategory(rs.getString("rs_category"));
					reporterWriterVb.setSubCategoryDesc(rs.getString("rs_category_desc"));
					return reporterWriterVb;
				}
			};
			return  (ArrayList)getJdbcTemplate().query(query, params, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(ReportsWriterVb vObject) throws RuntimeCustomException {
		List<ReportsWriterVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		List<ReportsWriterVb> reportLinkerlst = null;
		List<ReportsWriterVb> reportCategorylst = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		vObject.setReportCategory("NA");
		vObject.setSubCategory("NA");
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<ReportsWriterVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(ValidationUtil.isValid(vObject.getReportCategoriesHier())){
			String newFolderCreation[] = vObject.getReportCategoriesHier().split("\\[");
			if(newFolderCreation.length > 0){
				for(String newFolderDetail : newFolderCreation){
					if(!ValidationUtil.isValid(newFolderDetail)){
						continue;
					}
					String newFolderSub[] = newFolderDetail.split("-");
					/*if(vObject.getDeleteReportCategories().contains(newFolderSub[0])){
						continue;
					}*/
					retVal = doInsertionApprReportCatgegory(vObject,newFolderSub[0],newFolderSub[1],newFolderSub[2]);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
		}
		retVal = doDeleteRSLinker(vObject);
		if(ValidationUtil.isValid(vObject.getReportCatLink())){
			String reportLink[] = vObject.getReportCatLink().split("-");
			for(String reportCat : reportLink){
				ReportsWriterVb vObjectLocal = new ReportsWriterVb();
				vObjectLocal = vObject;
				vObjectLocal.setReportCatLink(reportCat);
				reportLinkerlst = getQueryResultsReportCatLinker(vObjectLocal, Constants.STATUS_ZERO);
				retVal = doInsertionApprReportLinker(vObjectLocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(ReportsWriterVb vObject) throws RuntimeCustomException {
		List<ReportsWriterVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		ReportsWriterVb vObjectlocal = null;
		vObject.setMaker(getIntCurrentUserId());
		vObject.setReportCategory("NA");
		vObject.setSubCategory("NA");
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<ReportsWriterVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<ReportsWriterVb>)collTemp).get(0);
		vObject.setDateCreation(vObjectlocal.getDateCreation());
		if(vObject.isStaticDelete()){
			vObjectlocal.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
//			setStatus(vObject, Constants.PASSIVATE);
			setStatus(vObjectlocal, Constants.PASSIVATE);
			vObjectlocal.setVerifier(getIntCurrentUserId());
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectlocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			retVal = doUpdateApprReportLink(vObjectlocal); // Set Delete Status to Report Linker
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			retVal = doDeleteRSLinker(vObject);
//			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			setStatus(vObjectlocal, Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
}
