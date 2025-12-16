package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.LeBookOffsetsVb;
import com.vision.vb.LeBookVb;

public class LeBookDao extends AbstractDao<LeBookVb> {

	LeBookOffsetsDao leBookOffsetsDao;
	@Override
	protected void setServiceDefaults(){
		serviceName = "LeBook";
		serviceDesc = CommonUtils.getResourceManger().getString("leBook");//"LE Book";
		tableName = "LE_BOOK";
		childTableName = "LE_BOOK";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LeBookVb lebookVb = new LeBookVb();
				lebookVb.setCountry(rs.getString("COUNTRY"));
				lebookVb.setLeBook(rs.getString("LE_BOOK"));
				lebookVb.setLebDescription(rs.getString("LEB_DESCRIPTION"));
				lebookVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return lebookVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LeBookVb lebookVb = new LeBookVb();
				lebookVb.setCountry(rs.getString("COUNTRY"));
				lebookVb.setLeBook(rs.getString("LE_BOOK"));
				lebookVb.setLebDescription(rs.getString("LEB_DESCRIPTION"));
				lebookVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				lebookVb.setMappingSourceLeBook(rs.getString("MAPPING_SOURCE_LE_BOOK"));
				lebookVb.setMappingTargetLeBook(rs.getString("MAPPING_TARGET_LE_BOOK"));
				lebookVb.setLocalCcy(rs.getString("LOCAL_CCY"));
				lebookVb.setLocalCcy2(rs.getString("LOCAL_CCY_2"));
				lebookVb.setBookCcy(rs.getString("BOOK_CCY"));
				lebookVb.setReportingCcy(rs.getString("REPORTING_CCY"));
				lebookVb.setDefaultOuc(rs.getString("DEFAULT_OUC"));
				lebookVb.setOucPrefix(rs.getString("OUC_PREFIX"));
				lebookVb.setBsGlStart(rs.getString("BS_GL_START"));
				lebookVb.setBsGlEnd(rs.getString("BS_GL_END"));
				lebookVb.setPlGlStart(rs.getString("PL_GL_START"));
				lebookVb.setPlGlEnd(rs.getString("PL_GL_END"));
				lebookVb.setContGlStart(rs.getString("CONT_GL_START"));
				lebookVb.setContGlEnd(rs.getString("CONT_GL_END"));
				lebookVb.setAssetPlStart(rs.getString("ASSET_PL_START"));
				lebookVb.setAssetPlEnd(rs.getString("ASSET_PL_END"));
				lebookVb.setLiabilityPlStart(rs.getString("LIABILITY_PL_START"));
				lebookVb.setLiabilityPlEnd(rs.getString("LIABILITY_PL_END"));
				lebookVb.setGenericAssetPlGl(rs.getString("GENERIC_ASSET_PL_GL"));
				lebookVb.setGenericLiabilityPlGl(rs.getString("GENERIC_LIABILITY_PL_GL"));
				lebookVb.setYearEndYtdPlGl(rs.getString("YEAR_END_YTD_PL_GL"));
				lebookVb.setYtdPlGl(rs.getString("YTD_PL_GL"));
				lebookVb.setMiYtdPlGl(rs.getString("MI_YTD_PL_GL"));
				lebookVb.setDataLoad(rs.getString("DATA_LOAD"));
				lebookVb.setFinancialDataRequired(rs.getString("FINANCIAL_DATA_REQUIRED"));
				lebookVb.setGenericOfficeAccount(rs.getString("GENERIC_OFFICE_ACCOUNT"));
				if(rs.getString("OUC_START_POSITION") != null){
					lebookVb.setOucStartPosition(rs.getString("OUC_START_POSITION"));
				}
				if(rs.getString("OUC_NUM_OF_CHAR") != null){
					lebookVb.setOucNumOfChar(rs.getString("OUC_NUM_OF_CHAR"));
				}
				lebookVb.setLebAttribute1At(rs.getInt("LEB_ATTRIBUTE_1_AT"));
				lebookVb.setLebAttribute1(rs.getString("LEB_ATTRIBUTE_1"));
				lebookVb.setLebAttribute2At(rs.getInt("LEB_ATTRIBUTE_2_AT"));
				lebookVb.setLebAttribute2(rs.getString("LEB_ATTRIBUTE_2"));
				lebookVb.setLebAttribute3At(rs.getInt("LEB_ATTRIBUTE_3_AT"));
				lebookVb.setLebAttribute3(rs.getString("LEB_ATTRIBUTE_3"));
				lebookVb.setMonthEndConversionNt(rs.getInt("ME_CONVERSION_NT"));
				lebookVb.setMonthEndConversion(rs.getInt("ME_CONVERSION"));
				lebookVb.setMinorityInterestPercent(rs.getString("MINORITY_INTEREST_PERCENT"));
				lebookVb.setLebStatusNt(rs.getInt("LEB_STATUS_NT"));
				lebookVb.setLebStatus(rs.getInt("LEB_STATUS"));
				lebookVb.setDbStatus(rs.getInt("LEB_STATUS"));
				lebookVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lebookVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lebookVb.setMaker(rs.getLong("MAKER"));
				lebookVb.setVerifier(rs.getLong("VERIFIER"));
				lebookVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lebookVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				lebookVb.setDateCreation(rs.getString("DATE_CREATION"));
				lebookVb.setLegalVehicleDescription(rs.getString("LV_Description"));
				return lebookVb;
			}
		};
		return mapper;
	}
	@Override
	public List<LeBookVb> getQueryPopupResults(LeBookVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.LEB_DESCRIPTION, TAppr.RECORD_INDICATOR From LE_BOOK TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From LE_BOOK_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.LEB_DESCRIPTION, TPend.RECORD_INDICATOR From LE_BOOK_PEND TPend ");
		try
		{
			if (dObj.getLebStatus() != -1)
			{
				params.addElement(new Integer(dObj.getLebStatus()));
				CommonUtils.addToQuery("TAppr.LEB_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LEB_STATUS = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) LIKE ?", strBufPending);
			}
			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [LEGAL_VEHICLE] should be included in the query
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) LIKE ?", strBufPending);
			}

			//check if the column [LEB_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getLebDescription()))
			{
				params.addElement("%" + dObj.getLebDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LEB_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEB_DESCRIPTION) LIKE ?", strBufPending);
			}

			//check if the column [MAPPING_SOURCE_LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingSourceLeBook()))
			{
				params.addElement("%" + dObj.getMappingSourceLeBook().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MAPPING_SOURCE_LE_BOOK) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MAPPING_SOURCE_LE_BOOK) LIKE ?", strBufPending);
			}
			//check if the column [MAPPING_TARGET_LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingTargetLeBook()))
			{
				params.addElement("%" + dObj.getMappingTargetLeBook().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MAPPING_TARGET_LE_BOOK) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MAPPING_TARGET_LE_BOOK) LIKE ?", strBufPending);
			}

			//check if the column [LOCAL_CCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getLocalCcy()))
			{
				params.addElement("%" + dObj.getLocalCcy().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LOCAL_CCY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LOCAL_CCY) LIKE ?", strBufPending);
			}

			//check if the column [LOCAL_CCY_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getLocalCcy2()))
			{
				params.addElement("%" + dObj.getLocalCcy2().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LOCAL_CCY_2) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LOCAL_CCY_2) LIKE ?", strBufPending);
			}

			//check if the column [BOOK_CCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getBookCcy()))
			{
				params.addElement("%" + dObj.getBookCcy().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.BOOK_CCY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BOOK_CCY) LIKE ?", strBufPending);
			}

			//check if the column [REPORTING_CCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getReportingCcy()))
			{
				params.addElement("%" + dObj.getReportingCcy().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.REPORTING_CCY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORTING_CCY) LIKE ?", strBufPending);
			}

			//check if the column [DEFAULT_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getDefaultOuc()))
			{
				params.addElement("%" + dObj.getDefaultOuc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DEFAULT_OUC) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DEFAULT_OUC) LIKE ?", strBufPending);
			}

			//check if the column [OUC_PREFIX] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucPrefix()))
			{
				params.addElement("%" + dObj.getOucPrefix().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.OUC_PREFIX) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_PREFIX) LIKE ?", strBufPending);
			}

			//check if the column [BS_GL_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGlStart()))
			{
				params.addElement("%" + dObj.getBsGlStart().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.BS_GL_START) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BS_GL_START) LIKE ?", strBufPending);
			}

			//check if the column [BS_GL_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGlEnd()))
			{
				params.addElement("%" + dObj.getBsGlEnd().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.BS_GL_END) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BS_GL_END) LIKE ?", strBufPending);
			}

			//check if the column [PL_GL_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGlStart()))
			{
				params.addElement("%" + dObj.getPlGlStart().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL_START) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PL_GL_START) LIKE ?", strBufPending);
			}

			//check if the column [PL_GL_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGlEnd()))
			{
				params.addElement("%" + dObj.getPlGlEnd().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PL_GL_END) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PL_GL_END) LIKE ?", strBufPending);
			}

			//check if the column [CONT_GL_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getContGlStart()))
			{
				params.addElement("%" + dObj.getContGlStart().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CONT_GL_START) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CONT_GL_START) LIKE ?", strBufPending);
			}

			//check if the column [CONT_GL_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getContGlEnd()))
			{
				params.addElement("%" + dObj.getContGlEnd().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.CONT_GL_END) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CONT_GL_END) LIKE ?", strBufPending);
			}

			//check if the column [ASSET_PL_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getAssetPlStart()))
			{
				params.addElement("%" + dObj.getAssetPlStart().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ASSET_PL_START) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ASSET_PL_START) LIKE ?", strBufPending);
			}

			//check if the column [ASSET_PL_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getAssetPlEnd()))
			{
				params.addElement("%" + dObj.getAssetPlEnd().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ASSET_PL_END) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ASSET_PL_END) LIKE ?", strBufPending);
			}

			//check if the column [LIABILITY_PL_START] should be included in the query
			if (ValidationUtil.isValid(dObj.getLiabilityPlStart()))
			{
				params.addElement("%" + dObj.getLiabilityPlStart().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LIABILITY_PL_START) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LIABILITY_PL_START) LIKE ?", strBufPending);
			}

			//check if the column [LIABILITY_PL_END] should be included in the query
			if (ValidationUtil.isValid(dObj.getLiabilityPlEnd()))
			{
				params.addElement("%" + dObj.getLiabilityPlEnd().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LIABILITY_PL_END) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LIABILITY_PL_END) LIKE ?", strBufPending);
			}

			//check if the column [GENERIC_ASSET_PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getGenericAssetPlGl()))
			{
				params.addElement("%" + dObj.getGenericAssetPlGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GENERIC_ASSET_PL_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GENERIC_ASSET_PL_GL) LIKE ?", strBufPending);
			}

			//check if the column [GENERIC_LIABILITY_PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getGenericLiabilityPlGl()))
			{
				params.addElement("%" + dObj.getGenericLiabilityPlGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GENERIC_LIABILITY_PL_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GENERIC_LIABILITY_PL_GL) LIKE ?", strBufPending);
			}

			//check if the column [YEAR_END_YTD_PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getYearEndYtdPlGl()))
			{
				params.addElement("%" + dObj.getYearEndYtdPlGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.YEAR_END_YTD_PL_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.YEAR_END_YTD_PL_GL) LIKE ?", strBufPending);
			}

			//check if the column [YTD_PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getYtdPlGl()))
			{
				params.addElement("%" + dObj.getYtdPlGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.YTD_PL_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.YTD_PL_GL) LIKE ?", strBufPending);
			}
			//check if the column [MI_YTD_PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getMiYtdPlGl()))
			{
				params.addElement("%" + dObj.getMiYtdPlGl().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.MI_YTD_PL_GL) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MI_YTD_PL_GL) LIKE ?", strBufPending);
			}

			//check if the column [DATA_LOAD] should be included in the query
			if (ValidationUtil.isValid(dObj.getDataLoad()))
			{
				params.addElement("%" + dObj.getDataLoad().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DATA_LOAD) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DATA_LOAD) LIKE ?", strBufPending);
			}

			//check if the column [FINANCIAL_DATA_REQUIRED] should be included in the query
			if (ValidationUtil.isValid(dObj.getFinancialDataRequired()) && !"-1".equalsIgnoreCase(dObj.getFinancialDataRequired()))
			{
				params.addElement("%" + dObj.getFinancialDataRequired().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.FINANCIAL_DATA_REQUIRED) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FINANCIAL_DATA_REQUIRED) LIKE ?", strBufPending);
			}
/*			//check if the column [GENERIC_OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getGenericOfficeAccount()) && "Y".equalsIgnoreCase(dObj.getGenericOfficeAccount()))
			{
				params.addElement("%" + dObj.getGenericOfficeAccount().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GENERIC_OFFICE_ACCOUNT) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GENERIC_OFFICE_ACCOUNT) LIKE ?", strBufPending);
			}*/

			//check if the column [OUC_START_POSITION] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucStartPosition()))
			{
				params.addElement(new Integer(dObj.getOucStartPosition()));
				CommonUtils.addToQuery("TAppr.OUC_START_POSITION  = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_START_POSITION = ?", strBufPending);
			}
			//check if the column [OUC_NUM_OF_CHAR] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucNumOfChar()))
			{
				params.addElement(new Integer(dObj.getOucNumOfChar()));
				CommonUtils.addToQuery("TAppr.OUC_NUM_OF_CHAR  = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_NUM_OF_CHAR = ?", strBufPending);
			}

			//check if the column [LEB_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getLebAttribute1()) && !"-1".equalsIgnoreCase(dObj.getLebAttribute1()))
			{
				params.addElement("%" + dObj.getLebAttribute1().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LEB_ATTRIBUTE_1) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEB_ATTRIBUTE_1) LIKE ?", strBufPending);
			}

			//check if the column [LEB_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getLebAttribute2()) && !"-1".equalsIgnoreCase(dObj.getLebAttribute2()))
			{
				params.addElement("%" + dObj.getLebAttribute2().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LEB_ATTRIBUTE_2) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEB_ATTRIBUTE_2) LIKE ?", strBufPending);
			}

			//check if the column [LEB_ATTRIBUTE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getLebAttribute3()) && !"-1".equalsIgnoreCase(dObj.getLebAttribute3()))
			{
				params.addElement("%" + dObj.getLebAttribute3().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.LEB_ATTRIBUTE_3) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEB_ATTRIBUTE_3) LIKE ?", strBufPending);
			}
			//check if the column [ME_CONVERSION] should be included in the query
			if (dObj.getMonthEndConversion() != -1){
				params.addElement(dObj.getMonthEndConversion());
				CommonUtils.addToQuery("TAppr.ME_CONVERSION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ME_CONVERSION = ?", strBufPending);
			}
			//MINORITY_INTEREST_PERCENT
			if (ValidationUtil.isValid(dObj.getMinorityInterestPercent())){
				params.addElement(dObj.getMinorityInterestPercent());
				CommonUtils.addToQuery("TAppr.MINORITY_INTEREST_PERCENT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MINORITY_INTEREST_PERCENT = ?", strBufPending);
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
			String orderBy = " Order By COUNTRY, LE_BOOK ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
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
	public List<LeBookVb> getQueryResults(LeBookVb dObj, int intStatus){

		List<LeBookVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.LEGAL_VEHICLE, TAppr.LEB_DESCRIPTION," +
				"TAppr.MAPPING_SOURCE_LE_BOOK,TAppr.MAPPING_TARGET_LE_BOOK,TAppr.ME_CONVERSION,TAppr.ME_CONVERSION_NT, TAppr.MINORITY_INTEREST_PERCENT, TAppr.LOCAL_CCY," +
				"TAppr.LOCAL_CCY_2, TAppr.BOOK_CCY, TAppr.REPORTING_CCY," +
				"TAppr.DEFAULT_OUC, TAppr.OUC_PREFIX, TAppr.BS_GL_START," +
				"TAppr.BS_GL_END, TAppr.PL_GL_START, TAppr.PL_GL_END," +
				"TAppr.CONT_GL_START, TAppr.CONT_GL_END, TAppr.ASSET_PL_START," +
				"TAppr.ASSET_PL_END, TAppr.LIABILITY_PL_START," +
				"TAppr.LIABILITY_PL_END, TAppr.GENERIC_ASSET_PL_GL," +
				"TAppr.GENERIC_LIABILITY_PL_GL, TAppr.YEAR_END_YTD_PL_GL," +
				"TAppr.YTD_PL_GL,TAppr.MI_YTD_PL_GL, TAppr.DATA_LOAD, TAppr.FINANCIAL_DATA_REQUIRED, TAppr.GENERIC_OFFICE_ACCOUNT, TAppr.OUC_START_POSITION, TAppr.OUC_NUM_OF_CHAR," +
				"TAppr.LEB_ATTRIBUTE_1_AT, TAppr.LEB_ATTRIBUTE_1," +
				"TAppr.LEB_ATTRIBUTE_2_AT, TAppr.LEB_ATTRIBUTE_2," +
				"TAppr.LEB_ATTRIBUTE_3_AT, TAppr.LEB_ATTRIBUTE_3," +
				"TAppr.LEB_STATUS_NT, TAppr.LEB_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, LV.LV_Description " +
				" From LE_BOOK TAppr JOIN Legal_Vehicles LV on LV.Legal_Vehicle=TAppr.Legal_Vehicle " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ?");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.LEGAL_VEHICLE, TPend.LEB_DESCRIPTION," +
				"TPend.MAPPING_SOURCE_LE_BOOK,TPend.MAPPING_TARGET_LE_BOOK,TPend.ME_CONVERSION,TPend.ME_CONVERSION_NT, TPend.MINORITY_INTEREST_PERCENT, TPend.LOCAL_CCY," +
				"TPend.LOCAL_CCY_2, TPend.BOOK_CCY, TPend.REPORTING_CCY," +
				"TPend.DEFAULT_OUC, TPend.OUC_PREFIX, TPend.BS_GL_START," +
				"TPend.BS_GL_END, TPend.PL_GL_START, TPend.PL_GL_END," +
				"TPend.CONT_GL_START, TPend.CONT_GL_END, TPend.ASSET_PL_START," +
				"TPend.ASSET_PL_END, TPend.LIABILITY_PL_START," +
				"TPend.LIABILITY_PL_END, TPend.GENERIC_ASSET_PL_GL," +
				"TPend.GENERIC_LIABILITY_PL_GL, TPend.YEAR_END_YTD_PL_GL," +
				"TPend.YTD_PL_GL,TPend.MI_YTD_PL_GL, TPend.DATA_LOAD, TPend.FINANCIAL_DATA_REQUIRED, TPend.GENERIC_OFFICE_ACCOUNT, TPend.OUC_START_POSITION, TPend.OUC_NUM_OF_CHAR," +
				"TPend.LEB_ATTRIBUTE_1_AT, TPend.LEB_ATTRIBUTE_1," +
				"TPend.LEB_ATTRIBUTE_2_AT, TPend.LEB_ATTRIBUTE_2," +
				"TPend.LEB_ATTRIBUTE_3_AT, TPend.LEB_ATTRIBUTE_3," +
				"TPend.LEB_STATUS_NT, TPend.LEB_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, LV.LV_Description " +
				" From LE_BOOK_PEND TPend  JOIN Legal_Vehicles LV on LV.Legal_Vehicle=TPend.Legal_Vehicle " + 
				"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE_BOOK]

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strBufPending.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove));
			else
				logger.error(((strBufPending == null) ? "strQueryPend is Null" : strBufPending));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(LeBookVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LeBookVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		if(("N".equalsIgnoreCase(vObject.getGenericOfficeAccount()) || ("".equalsIgnoreCase(vObject.getGenericOfficeAccount())))){
			vObject.setOucNumOfChar("");
			vObject.setOucStartPosition("");
		}
		if("".equalsIgnoreCase(vObject.getGenericOfficeAccount())){
			vObject.setGenericOfficeAccount("N");
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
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
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLeBookOffsetsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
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
	protected ExceptionCode doInsertApprRecordForNonTrans(LeBookVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LeBookVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(("N".equalsIgnoreCase(vObject.getGenericOfficeAccount()) || ("".equalsIgnoreCase(vObject.getGenericOfficeAccount())))){
			vObject.setOucNumOfChar("");
			vObject.setOucStartPosition("");
		}
		if("".equalsIgnoreCase(vObject.getGenericOfficeAccount())){
			vObject.setGenericOfficeAccount("N");
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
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

		for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLeBookOffsetsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(LeBookVb vObject) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LeBookVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		LeBookVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(("N".equalsIgnoreCase(vObject.getGenericOfficeAccount()) || ("".equalsIgnoreCase(vObject.getGenericOfficeAccount())))){
			vObject.setOucNumOfChar("");
			vObject.setOucStartPosition("");
		}
		if("".equalsIgnoreCase(vObject.getGenericOfficeAccount())){
			vObject.setGenericOfficeAccount("N");
		}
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
		vObjectLocal = collTemp.get(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getLeBookOffsetsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getLeBookOffsetsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", "-");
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
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(LeBookVb vObject) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LeBookVb> collTemp = null;
		LeBookVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		if(("N".equalsIgnoreCase(vObject.getGenericOfficeAccount()) || ("".equalsIgnoreCase(vObject.getGenericOfficeAccount())))){
			vObject.setOucNumOfChar("");
			vObject.setOucStartPosition("");
		}
		if("".equalsIgnoreCase(vObject.getGenericOfficeAccount())){
			vObject.setGenericOfficeAccount("N");
		}
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = collTemp.get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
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
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setVerifier(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getLeBookOffsetsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getLeBookOffsetsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", "-");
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
		//if no child is selected and header is not changed then just return success 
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
	protected ExceptionCode doDeleteApprRecordForNonTrans(LeBookVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(LeBookOffsetsVb lObject :vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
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
	protected ExceptionCode doDeleteRecordForNonTrans(LeBookVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(LeBookOffsetsVb lObject :vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(LeBookVb vObject) {
		ResourceBundle rsb = CommonUtils.getResourceManger(); 
		List<LeBookVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		LeBookVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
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
			if (vObjectLocal.getLebStatus() == Constants.PASSIVATE){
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

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// insert the record into pending table with status 3 - deletion
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		vObjectLocal.setVerifier(0);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectLocal.setMaker(intCurrentUserId);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		LeBookOffsetsVb dObj = new LeBookOffsetsVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<LeBookOffsetsVb> leBookOff = getLeBookOffsetsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(LeBookOffsetsVb lObject : leBookOff){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getLeBookOffsetsDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofChildDelete(lObject, vObject.getLeBookOffsets());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(LeBookOffsetsVb pObject,List<LeBookOffsetsVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || pObject == null)
			return;
		for(LeBookOffsetsVb lObject :leBookOffsets){
			if(lObject.getOffsetType() ==pObject.getOffsetType()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setLebOffsetStatus(pObject.getLebOffsetStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(LeBookVb vObject) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ExceptionCode exceptionCode = null;
		for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLeBookOffsetsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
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
	private ExceptionCode doDeleteApprParentRecord(LeBookVb vObject){
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LeBookVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		LeBookVb vObjectLocal = null;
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
			if (vObjectLocal.getLebStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setLebStatus(Constants.PASSIVATE);
			vObject.setLebStatus(Constants.PASSIVATE);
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
		LeBookOffsetsVb dObj = new LeBookOffsetsVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<LeBookOffsetsVb> leBookOff = getLeBookOffsetsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(LeBookOffsetsVb lObject : leBookOff){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getLeBookOffsetsDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(lObject, vObject.getLeBookOffsets());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setLebStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(LeBookOffsetsVb vObject,List<LeBookOffsetsVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || vObject == null)
			return;
		for(LeBookOffsetsVb lObject :leBookOffsets){
			if(lObject.getOffsetType() ==vObject.getOffsetType()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setLebOffsetStatus(vObject.getLebOffsetStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(LeBookVb vObject){
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ExceptionCode exceptionCode = null;
		for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLeBookOffsetsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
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
	public ExceptionCode doApproveRecord(LeBookVb vObject, boolean staticDelete) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		LeBookVb oldContents = null;
		LeBookVb vObjectlocal = null;
		List<LeBookVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(LeBookOffsetsVb lObject :vObject.getLeBookOffsets()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getLeBookOffsetsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -", "-");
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
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If record already exists in the approved table, reject the addition
			if (collTemp.isEmpty()){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = collTemp.get(0);
			vObjectlocal.setVerifier(intCurrentUserId);
			if (vObjectlocal.getMaker() == intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
			{
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = collTemp.get(0);
			}
			List<LeBookOffsetsVb> leBookOff =  vObject.getLeBookOffsets();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				LeBookOffsetsVb dObj = new LeBookOffsetsVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				leBookOff = getLeBookOffsetsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			}
			for(LeBookOffsetsVb lObject : leBookOff){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLeBookOffsetsDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofChildDelete(lObject, vObject.getLeBookOffsets());
				}
			}

			if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
			{
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Add";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(getIntCurrentUserId());
					retVal = doUpdateAppr(vObjectlocal);
				}

				// Modify the existing contents of the record in Approved table

				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setLebStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setLebStatus(Constants.PASSIVATE); //monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					vObject.setRecordIndicator(-1);//monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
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
			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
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
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(LeBookVb vObject)throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		LeBookVb vObjectlocal = null;
		List<LeBookVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			for(LeBookOffsetsVb lObject :vObject.getLeBookOffsets()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(LeBookOffsetsVb lObject : vObject.getLeBookOffsets()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getLeBookOffsetsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -", "-");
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
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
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
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			LeBookOffsetsVb dObj = new LeBookOffsetsVb();
			dObj.setCountry(vObject.getCountry());
			dObj.setLeBook(vObject.getLeBook());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<LeBookOffsetsVb> leBookOff = (List<LeBookOffsetsVb>) getLeBookOffsetsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
		
			for(LeBookOffsetsVb lObject : leBookOff){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLeBookOffsetsDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("leBook")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("leBook")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getLeBookOffsets());
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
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
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected List<LeBookVb> selectApprovedRecord(LeBookVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LeBookVb> doSelectPendingRecord(LeBookVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<LeBookVb> getQueryResultsForReview(LeBookVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	protected int getStatus(LeBookVb records){return records.getLebStatus();}

	@Override
	protected void setStatus(LeBookVb vObject,int status){vObject.setLebStatus(status);}
	@Override
	protected int doInsertionAppr(LeBookVb vObject){
		String query = "Insert Into LE_BOOK( " + 
		"COUNTRY, LE_BOOK, LEGAL_VEHICLE, LEB_DESCRIPTION, MAPPING_SOURCE_LE_BOOK, MAPPING_TARGET_LE_BOOK, " + 
			" LOCAL_CCY, LOCAL_CCY_2, BOOK_CCY, REPORTING_CCY, DEFAULT_OUC, OUC_PREFIX, BS_GL_START, " + 
			" BS_GL_END, PL_GL_START, PL_GL_END, CONT_GL_START, CONT_GL_END, ASSET_PL_START, ASSET_PL_END, " + 
			" LIABILITY_PL_START, LIABILITY_PL_END, GENERIC_ASSET_PL_GL, GENERIC_LIABILITY_PL_GL, " + 
			" YEAR_END_YTD_PL_GL, YTD_PL_GL, MI_YTD_PL_GL, DATA_LOAD, FINANCIAL_DATA_REQUIRED, " + 
			" GENERIC_OFFICE_ACCOUNT, OUC_START_POSITION, OUC_NUM_OF_CHAR, ME_CONVERSION_NT, ME_CONVERSION, " + 
			" MINORITY_INTEREST_PERCENT, LEB_ATTRIBUTE_1_AT, LEB_ATTRIBUTE_1, LEB_ATTRIBUTE_2_AT, " + 
			" LEB_ATTRIBUTE_2, LEB_ATTRIBUTE_3_AT, LEB_ATTRIBUTE_3, LEB_STATUS_NT, LEB_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getLegalVehicle(),
				 vObject.getLebDescription(), vObject.getMappingSourceLeBook(), vObject.getMappingTargetLeBook(),
				 vObject.getLocalCcy(), vObject.getLocalCcy2(), vObject.getBookCcy(), vObject.getReportingCcy(),
				 vObject.getDefaultOuc(), vObject.getOucPrefix(), vObject.getBsGlStart(), vObject.getBsGlEnd(),
				 vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getContGlStart(), vObject.getContGlEnd(),
				 vObject.getAssetPlStart(), vObject.getAssetPlEnd(), vObject.getLiabilityPlStart(),
				 vObject.getLiabilityPlEnd(), vObject.getGenericAssetPlGl(), vObject.getGenericLiabilityPlGl(),
				 vObject.getYearEndYtdPlGl(), vObject.getYtdPlGl(), vObject.getMiYtdPlGl(), vObject.getDataLoad(),
				 vObject.getFinancialDataRequired(), vObject.getGenericOfficeAccount(), vObject.getOucStartPosition(),
				 vObject.getOucNumOfChar(), vObject.getMonthEndConversionNt(), vObject.getMonthEndConversion(),
				 vObject.getMinorityInterestPercent(), vObject.getLebAttribute1At(), vObject.getLebAttribute1(),
				 vObject.getLebAttribute2At(), vObject.getLebAttribute2(), vObject.getLebAttribute3At(),
				 vObject.getLebAttribute3(), vObject.getLebStatusNt(), vObject.getLebStatus(), vObject.getRecordIndicatorNt(),
				 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LeBookVb vObject){
		String query = "Insert Into LE_BOOK_PEND( " + 
		"COUNTRY, LE_BOOK, LEGAL_VEHICLE, LEB_DESCRIPTION, MAPPING_SOURCE_LE_BOOK, MAPPING_TARGET_LE_BOOK, " + 
			" LOCAL_CCY, LOCAL_CCY_2, BOOK_CCY, REPORTING_CCY, DEFAULT_OUC, OUC_PREFIX, BS_GL_START, " + 
			" BS_GL_END, PL_GL_START, PL_GL_END, CONT_GL_START, CONT_GL_END, ASSET_PL_START, ASSET_PL_END, " + 
			" LIABILITY_PL_START, LIABILITY_PL_END, GENERIC_ASSET_PL_GL, GENERIC_LIABILITY_PL_GL, " + 
			" YEAR_END_YTD_PL_GL, YTD_PL_GL, MI_YTD_PL_GL, DATA_LOAD, FINANCIAL_DATA_REQUIRED, " + 
			" GENERIC_OFFICE_ACCOUNT, OUC_START_POSITION, OUC_NUM_OF_CHAR, ME_CONVERSION_NT, ME_CONVERSION, " + 
			" MINORITY_INTEREST_PERCENT, LEB_ATTRIBUTE_1_AT, LEB_ATTRIBUTE_1, LEB_ATTRIBUTE_2_AT, " + 
			" LEB_ATTRIBUTE_2, LEB_ATTRIBUTE_3_AT, LEB_ATTRIBUTE_3, LEB_STATUS_NT, LEB_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getLegalVehicle(),
			 vObject.getLebDescription(), vObject.getMappingSourceLeBook(), vObject.getMappingTargetLeBook(),
			 vObject.getLocalCcy(), vObject.getLocalCcy2(), vObject.getBookCcy(), vObject.getReportingCcy(),
			 vObject.getDefaultOuc(), vObject.getOucPrefix(), vObject.getBsGlStart(), vObject.getBsGlEnd(),
			 vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getContGlStart(), vObject.getContGlEnd(),
			 vObject.getAssetPlStart(), vObject.getAssetPlEnd(), vObject.getLiabilityPlStart(),
			 vObject.getLiabilityPlEnd(), vObject.getGenericAssetPlGl(), vObject.getGenericLiabilityPlGl(),
			 vObject.getYearEndYtdPlGl(), vObject.getYtdPlGl(), vObject.getMiYtdPlGl(), vObject.getDataLoad(),
			 vObject.getFinancialDataRequired(), vObject.getGenericOfficeAccount(), vObject.getOucStartPosition(),
			 vObject.getOucNumOfChar(), vObject.getMonthEndConversionNt(), vObject.getMonthEndConversion(),
			 vObject.getMinorityInterestPercent(), vObject.getLebAttribute1At(), vObject.getLebAttribute1(),
			 vObject.getLebAttribute2At(), vObject.getLebAttribute2(), vObject.getLebAttribute3At(),
			 vObject.getLebAttribute3(), vObject.getLebStatusNt(), vObject.getLebStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(LeBookVb vObject){
		String query = "Insert Into LE_BOOK_PEND( " + 
		"COUNTRY, LE_BOOK, LEGAL_VEHICLE, LEB_DESCRIPTION, MAPPING_SOURCE_LE_BOOK, MAPPING_TARGET_LE_BOOK, " + 
			" LOCAL_CCY, LOCAL_CCY_2, BOOK_CCY, REPORTING_CCY, DEFAULT_OUC, OUC_PREFIX, BS_GL_START, " + 
			" BS_GL_END, PL_GL_START, PL_GL_END, CONT_GL_START, CONT_GL_END, ASSET_PL_START, ASSET_PL_END, " + 
			" LIABILITY_PL_START, LIABILITY_PL_END, GENERIC_ASSET_PL_GL, GENERIC_LIABILITY_PL_GL, " + 
			" YEAR_END_YTD_PL_GL, YTD_PL_GL, MI_YTD_PL_GL, DATA_LOAD, FINANCIAL_DATA_REQUIRED, " + 
			" GENERIC_OFFICE_ACCOUNT, OUC_START_POSITION, OUC_NUM_OF_CHAR, ME_CONVERSION_NT, ME_CONVERSION, " + 
			" MINORITY_INTEREST_PERCENT, LEB_ATTRIBUTE_1_AT, LEB_ATTRIBUTE_1, LEB_ATTRIBUTE_2_AT, " + 
			" LEB_ATTRIBUTE_2, LEB_ATTRIBUTE_3_AT, LEB_ATTRIBUTE_3, LEB_STATUS_NT, LEB_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getLegalVehicle(), 
			 vObject.getLebDescription(), vObject.getMappingSourceLeBook(), vObject.getMappingTargetLeBook(), 
			 vObject.getLocalCcy(), vObject.getLocalCcy2(), vObject.getBookCcy(), vObject.getReportingCcy(), 
			 vObject.getDefaultOuc(), vObject.getOucPrefix(), vObject.getBsGlStart(), vObject.getBsGlEnd(), 
			 vObject.getPlGlStart(), vObject.getPlGlEnd(), vObject.getContGlStart(), vObject.getContGlEnd(), 
			 vObject.getAssetPlStart(), vObject.getAssetPlEnd(), vObject.getLiabilityPlStart(), 
			 vObject.getLiabilityPlEnd(), vObject.getGenericAssetPlGl(), vObject.getGenericLiabilityPlGl(), 
			 vObject.getYearEndYtdPlGl(), vObject.getYtdPlGl(), vObject.getMiYtdPlGl(), vObject.getDataLoad(), 
			 vObject.getFinancialDataRequired(), vObject.getGenericOfficeAccount(), vObject.getOucStartPosition(), 
			 vObject.getOucNumOfChar(), vObject.getMonthEndConversionNt(), vObject.getMonthEndConversion(), 
			 vObject.getMinorityInterestPercent(), vObject.getLebAttribute1At(), vObject.getLebAttribute1(), 
			 vObject.getLebAttribute2At(), vObject.getLebAttribute2(), vObject.getLebAttribute3At(), 
			 vObject.getLebAttribute3(), vObject.getLebStatusNt(), vObject.getLebStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(LeBookVb vObject){
		String query = "Update LE_BOOK Set " + 
		"LEGAL_VEHICLE = ?, LEB_DESCRIPTION = ?, MAPPING_SOURCE_LE_BOOK = ?, MAPPING_TARGET_LE_BOOK = ?, " + 
		" LOCAL_CCY = ?, LOCAL_CCY_2 = ?, BOOK_CCY = ?, REPORTING_CCY = ?, DEFAULT_OUC = ?, " + 
		" OUC_PREFIX = ?, BS_GL_START = ?, BS_GL_END = ?, PL_GL_START = ?, PL_GL_END = ?, " + 
		" CONT_GL_START = ?, CONT_GL_END = ?, ASSET_PL_START = ?, ASSET_PL_END = ?, LIABILITY_PL_START = ?, " + 
		" LIABILITY_PL_END = ?, GENERIC_ASSET_PL_GL = ?, GENERIC_LIABILITY_PL_GL = ?, YEAR_END_YTD_PL_GL = ?, " + 
		" YTD_PL_GL = ?, MI_YTD_PL_GL = ?, DATA_LOAD = ?, FINANCIAL_DATA_REQUIRED = ?, GENERIC_OFFICE_ACCOUNT = ?, " + 
		" OUC_START_POSITION = ?, OUC_NUM_OF_CHAR = ?, ME_CONVERSION_NT = ?, ME_CONVERSION = ?, " + 
		" MINORITY_INTEREST_PERCENT = ?, LEB_ATTRIBUTE_1_AT = ?, LEB_ATTRIBUTE_1 = ?, LEB_ATTRIBUTE_2_AT = ?, " + 
		" LEB_ATTRIBUTE_2 = ?, LEB_ATTRIBUTE_3_AT = ?, LEB_ATTRIBUTE_3 = ?, LEB_STATUS_NT = ?, " + 
		" LEB_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? ";

		Object args[] = {vObject.getLegalVehicle(), vObject.getLebDescription(), vObject.getMappingSourceLeBook(),
		 vObject.getMappingTargetLeBook(), vObject.getLocalCcy(), vObject.getLocalCcy2(),
		 vObject.getBookCcy(), vObject.getReportingCcy(), vObject.getDefaultOuc(), vObject.getOucPrefix(),
		 vObject.getBsGlStart(), vObject.getBsGlEnd(), vObject.getPlGlStart(), vObject.getPlGlEnd(),
		 vObject.getContGlStart(), vObject.getContGlEnd(), vObject.getAssetPlStart(), vObject.getAssetPlEnd(),
		 vObject.getLiabilityPlStart(), vObject.getLiabilityPlEnd(), vObject.getGenericAssetPlGl(),
		 vObject.getGenericLiabilityPlGl(), vObject.getYearEndYtdPlGl(), vObject.getYtdPlGl(),
		 vObject.getMiYtdPlGl(), vObject.getDataLoad(), vObject.getFinancialDataRequired(),
		 vObject.getGenericOfficeAccount(), vObject.getOucStartPosition(), vObject.getOucNumOfChar(),
		 vObject.getMonthEndConversionNt(), vObject.getMonthEndConversion(), vObject.getMinorityInterestPercent(),
		 vObject.getLebAttribute1At(), vObject.getLebAttribute1(), vObject.getLebAttribute2At(),
		 vObject.getLebAttribute2(), vObject.getLebAttribute3At(), vObject.getLebAttribute3(),
		 vObject.getLebStatusNt(), vObject.getLebStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getCountry(), 
		vObject.getLeBook()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LeBookVb vObject){
		String query = "Update LE_BOOK_PEND Set " + 
		"LEGAL_VEHICLE = ?, LEB_DESCRIPTION = ?, MAPPING_SOURCE_LE_BOOK = ?, MAPPING_TARGET_LE_BOOK = ?," +
		"LOCAL_CCY = ?, LOCAL_CCY_2 = ?, BOOK_CCY = ?, REPORTING_CCY = ?, DEFAULT_OUC = ?," +
		"OUC_PREFIX = ?, BS_GL_START = ?, BS_GL_END = ?, PL_GL_START = ?, PL_GL_END = ?," +
		"CONT_GL_START = ?, CONT_GL_END = ?, ASSET_PL_START = ?, ASSET_PL_END = ?, LIABILITY_PL_START = ?," +
		"LIABILITY_PL_END = ?, GENERIC_ASSET_PL_GL = ?, GENERIC_LIABILITY_PL_GL = ?, YEAR_END_YTD_PL_GL = ?," +
		"YTD_PL_GL = ?, MI_YTD_PL_GL = ?, DATA_LOAD = ?, FINANCIAL_DATA_REQUIRED = ?, GENERIC_OFFICE_ACCOUNT = ?," +
		"OUC_START_POSITION = ?, OUC_NUM_OF_CHAR = ?, ME_CONVERSION_NT = ?, ME_CONVERSION = ?," +
		"MINORITY_INTEREST_PERCENT = ?, LEB_ATTRIBUTE_1_AT = ?, LEB_ATTRIBUTE_1 = ?, LEB_ATTRIBUTE_2_AT = ?," +
		"LEB_ATTRIBUTE_2 = ?, LEB_ATTRIBUTE_3_AT = ?, LEB_ATTRIBUTE_3 = ?, LEB_STATUS_NT = ?," +
		"LEB_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?," +
		"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? And LE_BOOK = ? ";

		Object args[] = {vObject.getLegalVehicle(), vObject.getLebDescription(), vObject.getMappingSourceLeBook(), 
		 vObject.getMappingTargetLeBook(), vObject.getLocalCcy(), vObject.getLocalCcy2(), 
		 vObject.getBookCcy(), vObject.getReportingCcy(), vObject.getDefaultOuc(), vObject.getOucPrefix(), 
		 vObject.getBsGlStart(), vObject.getBsGlEnd(), vObject.getPlGlStart(), vObject.getPlGlEnd(),
		 vObject.getContGlStart(), vObject.getContGlEnd(), vObject.getAssetPlStart(), vObject.getAssetPlEnd(), 
		 vObject.getLiabilityPlStart(), vObject.getLiabilityPlEnd(), vObject.getGenericAssetPlGl(),
		 vObject.getGenericLiabilityPlGl(), vObject.getYearEndYtdPlGl(), vObject.getYtdPlGl(),
		 vObject.getMiYtdPlGl(), vObject.getDataLoad(), vObject.getFinancialDataRequired(), 
		 vObject.getGenericOfficeAccount(), vObject.getOucStartPosition(), vObject.getOucNumOfChar(), 
		 vObject.getMonthEndConversionNt(), vObject.getMonthEndConversion(), vObject.getMinorityInterestPercent(), 
		 vObject.getLebAttribute1At(), vObject.getLebAttribute1(), vObject.getLebAttribute2At(),
		 vObject.getLebAttribute2(), vObject.getLebAttribute3At(), vObject.getLebAttribute3(), 
		 vObject.getLebStatusNt(), vObject.getLebStatus(), vObject.getRecordIndicatorNt(), 
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(LeBookVb vObject){
		String query = "Delete From LE_BOOK Where " + 
		"COUNTRY = ? AND LE_BOOK = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LeBookVb vObject){
		String query = "Delete From LE_BOOK_PEND Where " + 
		"COUNTRY = ? AND LE_BOOK = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LeBookVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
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
	protected String getAuditString(LeBookVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLegalVehicle() != null)
				strAudit.append(vObject.getLegalVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLebDescription() != null)
				strAudit.append(vObject.getLebDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMappingSourceLeBook() != null)
				strAudit.append(vObject.getMappingSourceLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMappingTargetLeBook() != null)
				strAudit.append(vObject.getMappingTargetLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMonthEndConversionNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMonthEndConversion());
			strAudit.append("!|#");
			
			if(vObject.getLocalCcy() != null)
				strAudit.append(vObject.getLocalCcy().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLocalCcy2() != null)
				strAudit.append(vObject.getLocalCcy2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBookCcy() != null)
				strAudit.append(vObject.getBookCcy().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getReportingCcy() != null)
				strAudit.append(vObject.getReportingCcy().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDefaultOuc() != null)
				strAudit.append(vObject.getDefaultOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucPrefix() != null)
				strAudit.append(vObject.getOucPrefix().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBsGlStart() != null)
				strAudit.append(vObject.getBsGlStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBsGlEnd() != null)
				strAudit.append(vObject.getBsGlEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGlStart() != null)
				strAudit.append(vObject.getPlGlStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGlEnd() != null)
				strAudit.append(vObject.getPlGlEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getContGlStart() != null)
				strAudit.append(vObject.getContGlStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getContGlEnd() != null)
				strAudit.append(vObject.getContGlEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAssetPlStart() != null)
				strAudit.append(vObject.getAssetPlStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAssetPlEnd() != null)
				strAudit.append(vObject.getAssetPlEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLiabilityPlStart() != null)
				strAudit.append(vObject.getLiabilityPlStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLiabilityPlEnd() != null)
				strAudit.append(vObject.getLiabilityPlEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGenericAssetPlGl() != null)
				strAudit.append(vObject.getGenericAssetPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGenericLiabilityPlGl() != null)
				strAudit.append(vObject.getGenericLiabilityPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getYearEndYtdPlGl() != null)
				strAudit.append(vObject.getYearEndYtdPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getYtdPlGl() != null)
				strAudit.append(vObject.getYtdPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMiYtdPlGl() != null)
				strAudit.append(vObject.getMiYtdPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMinorityInterestPercent());
			strAudit.append("!|#");
			
			if(vObject.getDataLoad() != null)
				strAudit.append(vObject.getDataLoad().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFinancialDataRequired() != null)
				strAudit.append(vObject.getFinancialDataRequired().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGenericOfficeAccount() != null)
				strAudit.append(vObject.getGenericOfficeAccount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOucStartPosition());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucNumOfChar());
			strAudit.append("!|#");
			strAudit.append(vObject.getLebAttribute1At());
			strAudit.append("!|#");
			if(vObject.getLebAttribute1() != null)
				strAudit.append(vObject.getLebAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLebAttribute2At());
			strAudit.append("!|#");
			if(vObject.getLebAttribute2() != null)
				strAudit.append(vObject.getLebAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLebAttribute3At());
			strAudit.append("!|#");
			if(vObject.getLebAttribute3() != null)
				strAudit.append(vObject.getLebAttribute3().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLebStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLebStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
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

		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	public LeBookOffsetsDao getLeBookOffsetsDao() {
		return leBookOffsetsDao;
	}
	public void setLeBookOffsetsDao(LeBookOffsetsDao leBookOffsetsDao) {
		this.leBookOffsetsDao = leBookOffsetsDao;
	}
}