package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlAttributesVb;
import com.vision.vb.FrlBalanceTypesVb;
import com.vision.vb.FrlCalculationsVb;
import com.vision.vb.FrlLinesVb;

public class FrlLinesDao extends AbstractDao<FrlLinesVb> {
	private FrlBalanceTypesDao frlBalanceTypesDao;
	private FrlCalculationsDao frlCalculationsDao;
	private FrlAttributesDao frlAttributesDao;
	public FrlBalanceTypesDao getFrlBalanceTypesDao() {
		return frlBalanceTypesDao;
	}
	public void setFrlBalanceTypesDao(FrlBalanceTypesDao frlBalanceTypesDao) {
		this.frlBalanceTypesDao = frlBalanceTypesDao;
	}
	public FrlCalculationsDao getFrlCalculationsDao() {
		return frlCalculationsDao;
	}
	public void setFrlCalculationsDao(FrlCalculationsDao frlCalculationsDao) {
		this.frlCalculationsDao = frlCalculationsDao;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlLinesVb frlLinesVb = new FrlLinesVb();
				frlLinesVb.setFrlLine(rs.getString("FRL_LINE"));
				frlLinesVb.setFrlDescription(rs.getString("FRL_DESCRIPTION"));
				return frlLinesVb;
			}
		};
		return mapper;
	}
	public RowMapper getMrlDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlLinesVb frlLinesVb = new FrlLinesVb();
				frlLinesVb.setMrlControlLineDesc(rs.getString("MRL_DESCRIPTION"));
				return frlLinesVb;
			}
		};
		return mapper;
	}	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlLinesVb frlLinesVb = new FrlLinesVb();
				frlLinesVb.setFrlLine(rs.getString("FRL_LINE"));
				frlLinesVb.setFrlDescription(rs.getString("FRL_DESCRIPTION"));
				frlLinesVb.setFrlShortDesc(rs.getString("FRL_SHORT_DESC"));
				frlLinesVb.setSourceTypeNt(rs.getInt("SOURCE_TYPE_NT"));
				frlLinesVb.setSourceType(rs.getInt("SOURCE_TYPE"));
				frlLinesVb.setFrlTypeNt(rs.getInt("FRL_TYPE_NT"));
				frlLinesVb.setFrlType(rs.getInt("FRL_TYPE"));
				frlLinesVb.setMrlControlLine(rs.getString("MRL_CONTROL_LINE"));
				frlLinesVb.setFrlAttribute01(rs.getString("FRL_ATTRIBUTE_01"));
				frlLinesVb.setFrlAttribute02(rs.getString("FRL_ATTRIBUTE_02"));
				frlLinesVb.setFrlAttribute03(rs.getString("FRL_ATTRIBUTE_03"));
				frlLinesVb.setFrlAttribute04(rs.getString("FRL_ATTRIBUTE_04"));
				frlLinesVb.setFrlAttribute05(rs.getString("FRL_ATTRIBUTE_05"));
				frlLinesVb.setFrlAttribute06(rs.getString("FRL_ATTRIBUTE_06"));
				frlLinesVb.setFrlAttribute07(rs.getString("FRL_ATTRIBUTE_07"));
				frlLinesVb.setFrlAttribute08(rs.getString("FRL_ATTRIBUTE_08"));
				frlLinesVb.setFrlAttribute09(rs.getString("FRL_ATTRIBUTE_09"));
				frlLinesVb.setFrlAttribute10(rs.getString("FRL_ATTRIBUTE_10"));
				frlLinesVb.setFrlAttribute11(rs.getString("FRL_ATTRIBUTE_11"));
				frlLinesVb.setFrlAttribute12(rs.getString("FRL_ATTRIBUTE_12"));
				frlLinesVb.setFrlAttribute13(rs.getString("FRL_ATTRIBUTE_13"));
				frlLinesVb.setFrlAttribute14(rs.getString("FRL_ATTRIBUTE_14"));
				frlLinesVb.setFrlAttribute15(rs.getString("FRL_ATTRIBUTE_15"));
				frlLinesVb.setFrlAttribute16(rs.getString("FRL_ATTRIBUTE_16"));
				frlLinesVb.setFrlAttribute17(rs.getString("FRL_ATTRIBUTE_17"));
				frlLinesVb.setFrlAttribute18(rs.getString("FRL_ATTRIBUTE_18"));
				frlLinesVb.setFrlAttribute19(rs.getString("FRL_ATTRIBUTE_19"));
				frlLinesVb.setFrlAttribute20(rs.getString("FRL_ATTRIBUTE_20"));
				frlLinesVb.setFrlAttribute21(rs.getString("FRL_ATTRIBUTE_21"));
				frlLinesVb.setFrlAttribute22(rs.getString("FRL_ATTRIBUTE_22"));
				frlLinesVb.setFrlAttribute23(rs.getString("FRL_ATTRIBUTE_23"));
				frlLinesVb.setFrlAttribute24(rs.getString("FRL_ATTRIBUTE_24"));
				frlLinesVb.setFrlAttribute25(rs.getString("FRL_ATTRIBUTE_25"));
				frlLinesVb.setFrlAttribute26(rs.getString("FRL_ATTRIBUTE_26"));
				frlLinesVb.setFrlAttribute27(rs.getString("FRL_ATTRIBUTE_27"));
				frlLinesVb.setFrlAttribute28(rs.getString("FRL_ATTRIBUTE_28"));
				frlLinesVb.setFrlAttribute29(rs.getString("FRL_ATTRIBUTE_29"));
				frlLinesVb.setFrlAttribute30(rs.getString("FRL_ATTRIBUTE_30"));
				frlLinesVb.setFrlStatusNt(rs.getInt("FRL_STATUS_NT"));
				frlLinesVb.setFrlStatus(rs.getInt("FRL_STATUS"));
				frlLinesVb.setDbStatus(rs.getInt("FRL_STATUS"));
				frlLinesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlLinesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlLinesVb.setMaker(rs.getInt("MAKER"));
				frlLinesVb.setVerifier(rs.getInt("VERIFIER"));
				frlLinesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlLinesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlLinesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlLinesVb;
			}
		};
		return mapper;
	}

	public List<FrlLinesVb> getQueryPopupResults(FrlLinesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.FRL_LINE, " + 
			" TAppr.FRL_DESCRIPTION" + 
			" From FRL_LINES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From FRL_LINES_PEND TPend Where " + 
			"TAppr.FRL_LINE = TPend.FRL_LINE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.FRL_LINE, " + 
			" TPend.FRL_DESCRIPTION" + 
			" From FRL_LINES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement("%" + dObj.getFrlLine().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_LINE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_LINE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlDescription()))
			{
				params.addElement("%" + dObj.getFrlDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlShortDesc()))
			{
				params.addElement("%" + dObj.getFrlShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_SHORT_DESC) like ?", strBufPending);
			}
			if (dObj.getSourceType()!=-1)
			{
				params.addElement(dObj.getSourceType());
				CommonUtils.addToQuery("TAppr.SOURCE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_TYPE = ?", strBufPending);
			}
			if (dObj.getFrlType() != -1)
			{
				params.addElement(dObj.getFrlType());
				CommonUtils.addToQuery("TAppr.FRL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlControlLine()))
			{
				params.addElement("%" + dObj.getMrlControlLine().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_CONTROL_LINE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_CONTROL_LINE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute01()))
			{
				params.addElement("%" + dObj.getFrlAttribute01().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_01) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_01) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute02()))
			{
				params.addElement("%" + dObj.getFrlAttribute02().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_02) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_02) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute03()))
			{
				params.addElement("%" + dObj.getFrlAttribute03().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_03) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_03) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute04()))
			{
				params.addElement("%" + dObj.getFrlAttribute04().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_04) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_04) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute05()))
			{
				params.addElement("%" + dObj.getFrlAttribute05().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_05) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_05) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute06()))
			{
				params.addElement("%" + dObj.getFrlAttribute06().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_06) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_06) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute07()))
			{
				params.addElement("%" + dObj.getFrlAttribute07().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_07) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_07) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute08()))
			{
				params.addElement("%" + dObj.getFrlAttribute08().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_08) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_08) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute09()))
			{
				params.addElement("%" + dObj.getFrlAttribute09().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_09) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_09) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute10()))
			{
				params.addElement("%" + dObj.getFrlAttribute10().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_10) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_10) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute11()))
			{
				params.addElement("%" + dObj.getFrlAttribute11().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_11) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_11) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute12()))
			{
				params.addElement("%" + dObj.getFrlAttribute12().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_12) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_12) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute13()))
			{
				params.addElement("%" + dObj.getFrlAttribute13().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_13) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_13) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute14()))
			{
				params.addElement("%" + dObj.getFrlAttribute14().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_14) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_14) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute15()))
			{
				params.addElement("%" + dObj.getFrlAttribute15().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_15) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_15) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute16()))
			{
				params.addElement("%" + dObj.getFrlAttribute16().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_16) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_16) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute17()))
			{
				params.addElement("%" + dObj.getFrlAttribute17().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_17) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_17) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute18()))
			{
				params.addElement("%" + dObj.getFrlAttribute18().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_18) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_18) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute19()))
			{
				params.addElement("%" + dObj.getFrlAttribute19().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_19) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_19) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute20()))
			{
				params.addElement("%" + dObj.getFrlAttribute20().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_20) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_20) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute21()))
			{
				params.addElement("%" + dObj.getFrlAttribute21().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_21) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_21) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute22()))
			{
				params.addElement("%" + dObj.getFrlAttribute22().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_22) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_22) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute23()))
			{
				params.addElement("%" + dObj.getFrlAttribute23().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_23) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_23) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute24()))
			{
				params.addElement("%" + dObj.getFrlAttribute24().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_24) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_24) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute25()))
			{
				params.addElement("%" + dObj.getFrlAttribute25().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_25) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_25) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute26()))
			{
				params.addElement("%" + dObj.getFrlAttribute26().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_26) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_26) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute27()))
			{
				params.addElement("%" + dObj.getFrlAttribute27().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_27) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_27) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute28()))
			{
				params.addElement("%" + dObj.getFrlAttribute28().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_28) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_28) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute29()))
			{
				params.addElement("%" + dObj.getFrlAttribute29().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_29) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_29) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute30()))
			{
				params.addElement("%" + dObj.getFrlAttribute30().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_30) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_30) like ?", strBufPending);
			}
			if (dObj.getFrlStatus() != -1)
			{
				params.addElement(dObj.getFrlStatus());
				CommonUtils.addToQuery("TAppr.FRL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_STATUS = ?", strBufPending);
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

		String orderBy = " Order By FRL_LINE, FRL_DESCRIPTION";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<FrlLinesVb> getQueryResultsForReview(FrlLinesVb dObj, int intStatus){

		List<FrlLinesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_LINE,TAppr.FRL_DESCRIPTION, " + 
			"TAppr.FRL_SHORT_DESC,TAppr.SOURCE_TYPE_NT,TAppr.SOURCE_TYPE,TAppr.FRL_TYPE_NT,TAppr.FRL_TYPE, " + 
			"TAppr.MRL_CONTROL_LINE,TAppr.FRL_ATTRIBUTE_01,TAppr.FRL_ATTRIBUTE_02,TAppr.FRL_ATTRIBUTE_03, " + 
			"TAppr.FRL_ATTRIBUTE_04,TAppr.FRL_ATTRIBUTE_05,TAppr.FRL_ATTRIBUTE_06,TAppr.FRL_ATTRIBUTE_07, " + 
			"TAppr.FRL_ATTRIBUTE_08,TAppr.FRL_ATTRIBUTE_09,TAppr.FRL_ATTRIBUTE_10,TAppr.FRL_ATTRIBUTE_11, " + 
			"TAppr.FRL_ATTRIBUTE_12,TAppr.FRL_ATTRIBUTE_13,TAppr.FRL_ATTRIBUTE_14,TAppr.FRL_ATTRIBUTE_15, " + 
			"TAppr.FRL_ATTRIBUTE_16,TAppr.FRL_ATTRIBUTE_17,TAppr.FRL_ATTRIBUTE_18,TAppr.FRL_ATTRIBUTE_19, " + 
			"TAppr.FRL_ATTRIBUTE_20,TAppr.FRL_ATTRIBUTE_21,TAppr.FRL_ATTRIBUTE_22,TAppr.FRL_ATTRIBUTE_23, " + 
			"TAppr.FRL_ATTRIBUTE_24,TAppr.FRL_ATTRIBUTE_25,TAppr.FRL_ATTRIBUTE_26,TAppr.FRL_ATTRIBUTE_27, " + 
			"TAppr.FRL_ATTRIBUTE_28,TAppr.FRL_ATTRIBUTE_29,TAppr.FRL_ATTRIBUTE_30,TAppr.FRL_STATUS_NT, " + 
			"TAppr.FRL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_LINES TAppr " + 
			"Where TAppr.FRL_LINE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_LINE,TPend.FRL_DESCRIPTION, " + 
			"TPend.FRL_SHORT_DESC,TPend.SOURCE_TYPE_NT,TPend.SOURCE_TYPE,TPend.FRL_TYPE_NT,TPend.FRL_TYPE, " + 
			"TPend.MRL_CONTROL_LINE,TPend.FRL_ATTRIBUTE_01,TPend.FRL_ATTRIBUTE_02,TPend.FRL_ATTRIBUTE_03, " + 
			"TPend.FRL_ATTRIBUTE_04,TPend.FRL_ATTRIBUTE_05,TPend.FRL_ATTRIBUTE_06,TPend.FRL_ATTRIBUTE_07, " + 
			"TPend.FRL_ATTRIBUTE_08,TPend.FRL_ATTRIBUTE_09,TPend.FRL_ATTRIBUTE_10,TPend.FRL_ATTRIBUTE_11, " + 
			"TPend.FRL_ATTRIBUTE_12,TPend.FRL_ATTRIBUTE_13,TPend.FRL_ATTRIBUTE_14,TPend.FRL_ATTRIBUTE_15, " + 
			"TPend.FRL_ATTRIBUTE_16,TPend.FRL_ATTRIBUTE_17,TPend.FRL_ATTRIBUTE_18,TPend.FRL_ATTRIBUTE_19, " + 
			"TPend.FRL_ATTRIBUTE_20,TPend.FRL_ATTRIBUTE_21,TPend.FRL_ATTRIBUTE_22,TPend.FRL_ATTRIBUTE_23, " + 
			"TPend.FRL_ATTRIBUTE_24,TPend.FRL_ATTRIBUTE_25,TPend.FRL_ATTRIBUTE_26,TPend.FRL_ATTRIBUTE_27, " + 
			"TPend.FRL_ATTRIBUTE_28,TPend.FRL_ATTRIBUTE_29,TPend.FRL_ATTRIBUTE_30,TPend.FRL_STATUS_NT, " + 
			"TPend.FRL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER, " + 
			"TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_LINES_PEND TPend " + 
			"Where TPend.FRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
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
	public Map<String,String> getAttributeDesc(List listAttributes, boolean verificationRequired)
	{
		Map<String,String> collTemp = null;
		Object objParams[] =null;
		String strApprQuery = new String("Select DISTINCT FRL_ATTRIBUTE,FRL_ATTRIBUTE_DESCRIPTION  From FRL_ATTRIBUTES TAppr Where FRL_ATTRIBUTE IN (");
		String strPendingQuery = new String("Select DISTINCT FRL_ATTRIBUTE,FRL_ATTRIBUTE_DESCRIPTION From FRL_ATTRIBUTES_PEND TPend Where FRL_ATTRIBUTE IN (");
		String strQuery = "";
		if(listAttributes!=null && listAttributes.size()==0){
			return null;
		}
		if(verificationRequired){
			objParams = new Object[listAttributes.size()*2];
		}else{
			objParams = new Object[listAttributes.size()];
		}
		int i =0;
		for (i = 0; i < listAttributes.size(); i++) {
			objParams[i]=""+(String)listAttributes.get(i);
			strQuery=strQuery+"? ";
			if(i!=listAttributes.size()-1)strQuery=strQuery+", ";
		}
		strApprQuery = strApprQuery + strQuery+")";
		strPendingQuery = strPendingQuery + strQuery+")";
		StringBuffer strWhereNotExists = new StringBuffer(" AND  Not Exists (Select 'X' From FRL_ATTRIBUTES_PEND TPend Where TPend.FRL_ATTRIBUTE = TAppr.FRL_ATTRIBUTE) ");
		try
		{
			if(verificationRequired){
				for(int Ctr2=0 ; Ctr2 < listAttributes.size(); Ctr2++, i++)
					objParams[i] = (Object) listAttributes.get(Ctr2);
				strApprQuery = strApprQuery + strWhereNotExists +" UNION " + strPendingQuery; 
			}
			ResultSetExtractor lRse = new ResultSetExtractor(){
				public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
					Map<String,String> result = new HashMap<String, String>(30);
					while(rs.next()){
						result.put(rs.getString("FRL_ATTRIBUTE"), rs.getString("FRL_ATTRIBUTE_DESCRIPTION"));
					}
					return result;
				}
			};
			collTemp = (Map<String, String>) getJdbcTemplate().query(strApprQuery, objParams, lRse);
			if(collTemp == null || collTemp.isEmpty())
				return null;
			return  collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}
	public String getMRLControlLineDesc(FrlLinesVb dObj)
	{
		List<FrlLinesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select MRL_DESCRIPTION From MRL_LINES Where MRL_LINE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(dObj.getMrlControlLine().isEmpty() ){
			return "";
		}
		objParams[0] =dObj.getMrlControlLine();
		try
		{
			collTemp = (List<FrlLinesVb>) getJdbcTemplate().query(strQuery, objParams, getMrlDescMapper());
			if(collTemp == null || collTemp.isEmpty())
				return "";
			return  collTemp.get(0).getMrlControlLineDesc();
		}catch(Exception ex){
			ex.printStackTrace();
			return "";
		}
	}	
	@Override
	protected List<FrlLinesVb> selectApprovedRecord(FrlLinesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FrlLinesVb> doSelectPendingRecord(FrlLinesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FrlLines";
		serviceDesc = CommonUtils.getResourceManger().getString("frlLines");
		tableName = "FRL_LINES";
		childTableName = "FRL_LINES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FrlLinesVb records){return records.getFrlStatus();}

	@Override
	protected void setStatus(FrlLinesVb vObject,int status){vObject.setFrlStatus(status);}

	@Override
	protected int doInsertionAppr(FrlLinesVb vObject){
		String query = "Insert Into FRL_LINES( " + 
		"FRL_LINE, FRL_DESCRIPTION, FRL_SHORT_DESC, SOURCE_TYPE_NT, SOURCE_TYPE, FRL_TYPE_NT, " + 
			" FRL_TYPE, MRL_CONTROL_LINE, FRL_ATTRIBUTE_01, FRL_ATTRIBUTE_02, FRL_ATTRIBUTE_03, " + 
			" FRL_ATTRIBUTE_04, FRL_ATTRIBUTE_05, FRL_ATTRIBUTE_06, FRL_ATTRIBUTE_07, FRL_ATTRIBUTE_08, " + 
			" FRL_ATTRIBUTE_09, FRL_ATTRIBUTE_10, FRL_ATTRIBUTE_11, FRL_ATTRIBUTE_12, FRL_ATTRIBUTE_13, " + 
			" FRL_ATTRIBUTE_14, FRL_ATTRIBUTE_15, FRL_ATTRIBUTE_16, FRL_ATTRIBUTE_17, FRL_ATTRIBUTE_18, " + 
			" FRL_ATTRIBUTE_19, FRL_ATTRIBUTE_20, FRL_ATTRIBUTE_21, FRL_ATTRIBUTE_22, FRL_ATTRIBUTE_23, " + 
			" FRL_ATTRIBUTE_24, FRL_ATTRIBUTE_25, FRL_ATTRIBUTE_26, FRL_ATTRIBUTE_27, FRL_ATTRIBUTE_28, " + 
			" FRL_ATTRIBUTE_29, FRL_ATTRIBUTE_30, FRL_STATUS_NT, FRL_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getFrlDescription(), vObject.getFrlShortDesc(),
			 vObject.getSourceTypeNt(), vObject.getSourceType(), vObject.getFrlTypeNt(), vObject.getFrlType(),
			 vObject.getMrlControlLine(), vObject.getFrlAttribute01(), vObject.getFrlAttribute02(),
			 vObject.getFrlAttribute03(), vObject.getFrlAttribute04(), vObject.getFrlAttribute05(),
			 vObject.getFrlAttribute06(), vObject.getFrlAttribute07(), vObject.getFrlAttribute08(),
			 vObject.getFrlAttribute09(), vObject.getFrlAttribute10(), vObject.getFrlAttribute11(),
			 vObject.getFrlAttribute12(), vObject.getFrlAttribute13(), vObject.getFrlAttribute14(),
			 vObject.getFrlAttribute15(), vObject.getFrlAttribute16(), vObject.getFrlAttribute17(),
			 vObject.getFrlAttribute18(), vObject.getFrlAttribute19(), vObject.getFrlAttribute20(),
			 vObject.getFrlAttribute21(), vObject.getFrlAttribute22(), vObject.getFrlAttribute23(),
			 vObject.getFrlAttribute24(), vObject.getFrlAttribute25(), vObject.getFrlAttribute26(),
			 vObject.getFrlAttribute27(), vObject.getFrlAttribute28(), vObject.getFrlAttribute29(),
			 vObject.getFrlAttribute30(), vObject.getFrlStatusNt(), vObject.getFrlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FrlLinesVb vObject){
		String query = "Insert Into FRL_LINES_PEND( " + 
		"FRL_LINE, FRL_DESCRIPTION, FRL_SHORT_DESC, SOURCE_TYPE_NT, SOURCE_TYPE, FRL_TYPE_NT, " + 
			" FRL_TYPE, MRL_CONTROL_LINE, FRL_ATTRIBUTE_01, FRL_ATTRIBUTE_02, FRL_ATTRIBUTE_03, " + 
			" FRL_ATTRIBUTE_04, FRL_ATTRIBUTE_05, FRL_ATTRIBUTE_06, FRL_ATTRIBUTE_07, FRL_ATTRIBUTE_08, " + 
			" FRL_ATTRIBUTE_09, FRL_ATTRIBUTE_10, FRL_ATTRIBUTE_11, FRL_ATTRIBUTE_12, FRL_ATTRIBUTE_13, " + 
			" FRL_ATTRIBUTE_14, FRL_ATTRIBUTE_15, FRL_ATTRIBUTE_16, FRL_ATTRIBUTE_17, FRL_ATTRIBUTE_18, " + 
			" FRL_ATTRIBUTE_19, FRL_ATTRIBUTE_20, FRL_ATTRIBUTE_21, FRL_ATTRIBUTE_22, FRL_ATTRIBUTE_23, " + 
			" FRL_ATTRIBUTE_24, FRL_ATTRIBUTE_25, FRL_ATTRIBUTE_26, FRL_ATTRIBUTE_27, FRL_ATTRIBUTE_28, " + 
			" FRL_ATTRIBUTE_29, FRL_ATTRIBUTE_30, FRL_STATUS_NT, FRL_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getFrlDescription(), vObject.getFrlShortDesc(),
			 vObject.getSourceTypeNt(), vObject.getSourceType(), vObject.getFrlTypeNt(), vObject.getFrlType(),
			 vObject.getMrlControlLine(), vObject.getFrlAttribute01(), vObject.getFrlAttribute02(),
			 vObject.getFrlAttribute03(), vObject.getFrlAttribute04(), vObject.getFrlAttribute05(),
			 vObject.getFrlAttribute06(), vObject.getFrlAttribute07(), vObject.getFrlAttribute08(),
			 vObject.getFrlAttribute09(), vObject.getFrlAttribute10(), vObject.getFrlAttribute11(),
			 vObject.getFrlAttribute12(), vObject.getFrlAttribute13(), vObject.getFrlAttribute14(),
			 vObject.getFrlAttribute15(), vObject.getFrlAttribute16(), vObject.getFrlAttribute17(),
			 vObject.getFrlAttribute18(), vObject.getFrlAttribute19(), vObject.getFrlAttribute20(),
			 vObject.getFrlAttribute21(), vObject.getFrlAttribute22(), vObject.getFrlAttribute23(),
			 vObject.getFrlAttribute24(), vObject.getFrlAttribute25(), vObject.getFrlAttribute26(),
			 vObject.getFrlAttribute27(), vObject.getFrlAttribute28(), vObject.getFrlAttribute29(),
			 vObject.getFrlAttribute30(), vObject.getFrlStatusNt(), vObject.getFrlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(FrlLinesVb vObject){
		String query = "Insert Into FRL_LINES_UPL( " + 
		"FRL_LINE, FRL_DESCRIPTION, FRL_SHORT_DESC, SOURCE_TYPE_NT, SOURCE_TYPE, FRL_TYPE_NT, " + 
			" FRL_TYPE, MRL_CONTROL_LINE, FRL_ATTRIBUTE_01, FRL_ATTRIBUTE_02, FRL_ATTRIBUTE_03, " + 
			" FRL_ATTRIBUTE_04, FRL_ATTRIBUTE_05, FRL_ATTRIBUTE_06, FRL_ATTRIBUTE_07, FRL_ATTRIBUTE_08, " + 
			" FRL_ATTRIBUTE_09, FRL_ATTRIBUTE_10, FRL_ATTRIBUTE_11, FRL_ATTRIBUTE_12, FRL_ATTRIBUTE_13, " + 
			" FRL_ATTRIBUTE_14, FRL_ATTRIBUTE_15, FRL_ATTRIBUTE_16, FRL_ATTRIBUTE_17, FRL_ATTRIBUTE_18, " + 
			" FRL_ATTRIBUTE_19, FRL_ATTRIBUTE_20, FRL_ATTRIBUTE_21, FRL_ATTRIBUTE_22, FRL_ATTRIBUTE_23, " + 
			" FRL_ATTRIBUTE_24, FRL_ATTRIBUTE_25, FRL_ATTRIBUTE_26, FRL_ATTRIBUTE_27, FRL_ATTRIBUTE_28, " + 
			" FRL_ATTRIBUTE_29, FRL_ATTRIBUTE_30, FRL_STATUS_NT, FRL_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getFrlDescription(), vObject.getFrlShortDesc(),
			 vObject.getSourceTypeNt(), vObject.getSourceType(), vObject.getFrlTypeNt(), vObject.getFrlType(),
			 vObject.getMrlControlLine(), vObject.getFrlAttribute01(), vObject.getFrlAttribute02(),
			 vObject.getFrlAttribute03(), vObject.getFrlAttribute04(), vObject.getFrlAttribute05(),
			 vObject.getFrlAttribute06(), vObject.getFrlAttribute07(), vObject.getFrlAttribute08(),
			 vObject.getFrlAttribute09(), vObject.getFrlAttribute10(), vObject.getFrlAttribute11(),
			 vObject.getFrlAttribute12(), vObject.getFrlAttribute13(), vObject.getFrlAttribute14(),
			 vObject.getFrlAttribute15(), vObject.getFrlAttribute16(), vObject.getFrlAttribute17(),
			 vObject.getFrlAttribute18(), vObject.getFrlAttribute19(), vObject.getFrlAttribute20(),
			 vObject.getFrlAttribute21(), vObject.getFrlAttribute22(), vObject.getFrlAttribute23(),
			 vObject.getFrlAttribute24(), vObject.getFrlAttribute25(), vObject.getFrlAttribute26(),
			 vObject.getFrlAttribute27(), vObject.getFrlAttribute28(), vObject.getFrlAttribute29(),
			 vObject.getFrlAttribute30(), vObject.getFrlStatusNt(), vObject.getFrlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FrlLinesVb vObject){
		String query = "Insert Into FRL_LINES_PEND( " + 
		"FRL_LINE, FRL_DESCRIPTION, FRL_SHORT_DESC, SOURCE_TYPE_NT, SOURCE_TYPE, FRL_TYPE_NT, " + 
			" FRL_TYPE, MRL_CONTROL_LINE, FRL_ATTRIBUTE_01, FRL_ATTRIBUTE_02, FRL_ATTRIBUTE_03, " + 
			" FRL_ATTRIBUTE_04, FRL_ATTRIBUTE_05, FRL_ATTRIBUTE_06, FRL_ATTRIBUTE_07, FRL_ATTRIBUTE_08, " + 
			" FRL_ATTRIBUTE_09, FRL_ATTRIBUTE_10, FRL_ATTRIBUTE_11, FRL_ATTRIBUTE_12, FRL_ATTRIBUTE_13, " + 
			" FRL_ATTRIBUTE_14, FRL_ATTRIBUTE_15, FRL_ATTRIBUTE_16, FRL_ATTRIBUTE_17, FRL_ATTRIBUTE_18, " + 
			" FRL_ATTRIBUTE_19, FRL_ATTRIBUTE_20, FRL_ATTRIBUTE_21, FRL_ATTRIBUTE_22, FRL_ATTRIBUTE_23, " + 
			" FRL_ATTRIBUTE_24, FRL_ATTRIBUTE_25, FRL_ATTRIBUTE_26, FRL_ATTRIBUTE_27, FRL_ATTRIBUTE_28, " + 
			" FRL_ATTRIBUTE_29, FRL_ATTRIBUTE_30, FRL_STATUS_NT, FRL_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getFrlLine(), vObject.getFrlDescription(), vObject.getFrlShortDesc(), 
			 vObject.getSourceTypeNt(), vObject.getSourceType(), vObject.getFrlTypeNt(), vObject.getFrlType(), 
			 vObject.getMrlControlLine(), vObject.getFrlAttribute01(), vObject.getFrlAttribute02(), 
			 vObject.getFrlAttribute03(), vObject.getFrlAttribute04(), vObject.getFrlAttribute05(), 
			 vObject.getFrlAttribute06(), vObject.getFrlAttribute07(), vObject.getFrlAttribute08(), 
			 vObject.getFrlAttribute09(), vObject.getFrlAttribute10(), vObject.getFrlAttribute11(), 
			 vObject.getFrlAttribute12(), vObject.getFrlAttribute13(), vObject.getFrlAttribute14(), 
			 vObject.getFrlAttribute15(), vObject.getFrlAttribute16(), vObject.getFrlAttribute17(), 
			 vObject.getFrlAttribute18(), vObject.getFrlAttribute19(), vObject.getFrlAttribute20(), 
			 vObject.getFrlAttribute21(), vObject.getFrlAttribute22(), vObject.getFrlAttribute23(), 
			 vObject.getFrlAttribute24(), vObject.getFrlAttribute25(), vObject.getFrlAttribute26(), 
			 vObject.getFrlAttribute27(), vObject.getFrlAttribute28(), vObject.getFrlAttribute29(), 
			 vObject.getFrlAttribute30(), vObject.getFrlStatusNt(), vObject.getFrlStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FrlLinesVb vObject){
		String query = "Update FRL_LINES Set " + 
		"FRL_DESCRIPTION = ?, FRL_SHORT_DESC = ?, SOURCE_TYPE_NT = ?, SOURCE_TYPE = ?, FRL_TYPE_NT = ?, " + 
		" FRL_TYPE = ?, MRL_CONTROL_LINE = ?, FRL_ATTRIBUTE_01 = ?, FRL_ATTRIBUTE_02 = ?, " + 
		" FRL_ATTRIBUTE_03 = ?, FRL_ATTRIBUTE_04 = ?, FRL_ATTRIBUTE_05 = ?, FRL_ATTRIBUTE_06 = ?, " + 
		" FRL_ATTRIBUTE_07 = ?, FRL_ATTRIBUTE_08 = ?, FRL_ATTRIBUTE_09 = ?, FRL_ATTRIBUTE_10 = ?, " + 
		" FRL_ATTRIBUTE_11 = ?, FRL_ATTRIBUTE_12 = ?, FRL_ATTRIBUTE_13 = ?, FRL_ATTRIBUTE_14 = ?, " + 
		" FRL_ATTRIBUTE_15 = ?, FRL_ATTRIBUTE_16 = ?, FRL_ATTRIBUTE_17 = ?, FRL_ATTRIBUTE_18 = ?, " + 
		" FRL_ATTRIBUTE_19 = ?, FRL_ATTRIBUTE_20 = ?, FRL_ATTRIBUTE_21 = ?, FRL_ATTRIBUTE_22 = ?, " + 
		" FRL_ATTRIBUTE_23 = ?, FRL_ATTRIBUTE_24 = ?, FRL_ATTRIBUTE_25 = ?, FRL_ATTRIBUTE_26 = ?, " + 
		" FRL_ATTRIBUTE_27 = ?, FRL_ATTRIBUTE_28 = ?, FRL_ATTRIBUTE_29 = ?, FRL_ATTRIBUTE_30 = ?, " + 
		" FRL_STATUS_NT = ?, FRL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " + 
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_LINE = ? ";

		Object args[] = {vObject.getFrlDescription(), vObject.getFrlShortDesc(), vObject.getSourceTypeNt(),
		 vObject.getSourceType(), vObject.getFrlTypeNt(), vObject.getFrlType(), vObject.getMrlControlLine(),
		 vObject.getFrlAttribute01(), vObject.getFrlAttribute02(), vObject.getFrlAttribute03(),
		 vObject.getFrlAttribute04(), vObject.getFrlAttribute05(), vObject.getFrlAttribute06(),
		 vObject.getFrlAttribute07(), vObject.getFrlAttribute08(), vObject.getFrlAttribute09(),
		 vObject.getFrlAttribute10(), vObject.getFrlAttribute11(), vObject.getFrlAttribute12(),
		 vObject.getFrlAttribute13(), vObject.getFrlAttribute14(), vObject.getFrlAttribute15(),
		 vObject.getFrlAttribute16(), vObject.getFrlAttribute17(), vObject.getFrlAttribute18(),
		 vObject.getFrlAttribute19(), vObject.getFrlAttribute20(), vObject.getFrlAttribute21(),
		 vObject.getFrlAttribute22(), vObject.getFrlAttribute23(), vObject.getFrlAttribute24(),
		 vObject.getFrlAttribute25(), vObject.getFrlAttribute26(), vObject.getFrlAttribute27(),
		 vObject.getFrlAttribute28(), vObject.getFrlAttribute29(), vObject.getFrlAttribute30(),
		 vObject.getFrlStatusNt(), vObject.getFrlStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FrlLinesVb vObject){
		String query = "Update FRL_LINES_PEND Set " + 
		"FRL_DESCRIPTION = ?, FRL_SHORT_DESC = ?, SOURCE_TYPE_NT = ?, SOURCE_TYPE = ?, FRL_TYPE_NT = ?," +
		"FRL_TYPE = ?, MRL_CONTROL_LINE = ?, FRL_ATTRIBUTE_01 = ?, FRL_ATTRIBUTE_02 = ?," +
		"FRL_ATTRIBUTE_03 = ?, FRL_ATTRIBUTE_04 = ?, FRL_ATTRIBUTE_05 = ?, FRL_ATTRIBUTE_06 = ?," +
		"FRL_ATTRIBUTE_07 = ?, FRL_ATTRIBUTE_08 = ?, FRL_ATTRIBUTE_09 = ?, FRL_ATTRIBUTE_10 = ?," +
		"FRL_ATTRIBUTE_11 = ?, FRL_ATTRIBUTE_12 = ?, FRL_ATTRIBUTE_13 = ?, FRL_ATTRIBUTE_14 = ?," +
		"FRL_ATTRIBUTE_15 = ?, FRL_ATTRIBUTE_16 = ?, FRL_ATTRIBUTE_17 = ?, FRL_ATTRIBUTE_18 = ?," +
		"FRL_ATTRIBUTE_19 = ?, FRL_ATTRIBUTE_20 = ?, FRL_ATTRIBUTE_21 = ?, FRL_ATTRIBUTE_22 = ?," +
		"FRL_ATTRIBUTE_23 = ?, FRL_ATTRIBUTE_24 = ?, FRL_ATTRIBUTE_25 = ?, FRL_ATTRIBUTE_26 = ?," +
		"FRL_ATTRIBUTE_27 = ?, FRL_ATTRIBUTE_28 = ?, FRL_ATTRIBUTE_29 = ?, FRL_ATTRIBUTE_30 = ?," +
		"FRL_STATUS_NT = ?, FRL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_LINE = ? ";

		Object args[] = {vObject.getFrlDescription(), vObject.getFrlShortDesc(), vObject.getSourceTypeNt(),  
		vObject.getSourceType(), vObject.getFrlTypeNt(), vObject.getFrlType(), vObject.getMrlControlLine(),  
		vObject.getFrlAttribute01(), vObject.getFrlAttribute02(), vObject.getFrlAttribute03(),  
		vObject.getFrlAttribute04(), vObject.getFrlAttribute05(), vObject.getFrlAttribute06(),  
		vObject.getFrlAttribute07(), vObject.getFrlAttribute08(), vObject.getFrlAttribute09(), 
		vObject.getFrlAttribute10(), vObject.getFrlAttribute11(), vObject.getFrlAttribute12(),  
		vObject.getFrlAttribute13(), vObject.getFrlAttribute14(), vObject.getFrlAttribute15(),  
		vObject.getFrlAttribute16(), vObject.getFrlAttribute17(), vObject.getFrlAttribute18(),  
		vObject.getFrlAttribute19(), vObject.getFrlAttribute20(), vObject.getFrlAttribute21(),  
		vObject.getFrlAttribute22(), vObject.getFrlAttribute23(), vObject.getFrlAttribute24(),  
		vObject.getFrlAttribute25(), vObject.getFrlAttribute26(), vObject.getFrlAttribute27(),  
		vObject.getFrlAttribute28(), vObject.getFrlAttribute29(), vObject.getFrlAttribute30(),  
		vObject.getFrlStatusNt(), vObject.getFrlStatus(), vObject.getRecordIndicatorNt(),  
		vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FrlLinesVb vObject){
		String query = "Delete From FRL_LINES Where " + 
		"FRL_LINE = ? " ;

		Object args[] = {vObject.getFrlLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FrlLinesVb vObject){
		String query = "Delete From FRL_LINES_PEND Where " + 
		"FRL_LINE = ? " ;
		Object args[] = {vObject.getFrlLine()};
		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(FrlLinesVb vObject){
		String query = "Delete From FRL_LINES_UPL Where " + 
		"FRL_LINE = ? " ;
		Object args[] = {vObject.getFrlLine()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FrlLinesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " FRL_LINE:" + vObject.getFrlLine();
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
	protected String getAuditString(FrlLinesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getFrlLine() != null)
				strAudit.append(vObject.getFrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlDescription() != null)
				strAudit.append(vObject.getFrlDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlShortDesc() != null)
				strAudit.append(vObject.getFrlShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSourceTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceType());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlType());
			strAudit.append("!|#");
			if(vObject.getMrlControlLine() != null)
				strAudit.append(vObject.getMrlControlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute01() != null)
				strAudit.append(vObject.getFrlAttribute01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute02() != null)
				strAudit.append(vObject.getFrlAttribute02().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute03() != null)
				strAudit.append(vObject.getFrlAttribute03().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute04() != null)
				strAudit.append(vObject.getFrlAttribute04().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute05() != null)
				strAudit.append(vObject.getFrlAttribute05().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute06() != null)
				strAudit.append(vObject.getFrlAttribute06().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute07() != null)
				strAudit.append(vObject.getFrlAttribute07().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute08() != null)
				strAudit.append(vObject.getFrlAttribute08().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute09() != null)
				strAudit.append(vObject.getFrlAttribute09().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute10() != null)
				strAudit.append(vObject.getFrlAttribute10().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute11() != null)
				strAudit.append(vObject.getFrlAttribute11().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute12() != null)
				strAudit.append(vObject.getFrlAttribute12().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute13() != null)
				strAudit.append(vObject.getFrlAttribute13().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute14() != null)
				strAudit.append(vObject.getFrlAttribute14().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute15() != null)
				strAudit.append(vObject.getFrlAttribute15().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute16() != null)
				strAudit.append(vObject.getFrlAttribute16().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute17() != null)
				strAudit.append(vObject.getFrlAttribute17().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute18() != null)
				strAudit.append(vObject.getFrlAttribute18().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute19() != null)
				strAudit.append(vObject.getFrlAttribute19().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute20() != null)
				strAudit.append(vObject.getFrlAttribute20().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute21() != null)
				strAudit.append(vObject.getFrlAttribute21().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute22() != null)
				strAudit.append(vObject.getFrlAttribute22().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute23() != null)
				strAudit.append(vObject.getFrlAttribute23().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute24() != null)
				strAudit.append(vObject.getFrlAttribute24().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute25() != null)
				strAudit.append(vObject.getFrlAttribute25().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute26() != null)
				strAudit.append(vObject.getFrlAttribute26().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute27() != null)
				strAudit.append(vObject.getFrlAttribute27().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute28() != null)
				strAudit.append(vObject.getFrlAttribute28().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute29() != null)
				strAudit.append(vObject.getFrlAttribute29().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttribute30() != null)
				strAudit.append(vObject.getFrlAttribute30().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFrlStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlStatus());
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(FrlLinesVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		List<FrlBalanceTypesVb> objCollection = null;
		List<FrlCalculationsVb> objCollection1 = null;
		try {
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getFrlBalanceTypeList() != null){
				for (FrlBalanceTypesVb vObjectlocal: vObject.getFrlBalanceTypeList()) {
					if(!vObjectlocal.isChecked())continue;
					vObjectlocal.setFrlLine(vObject.getFrlLine());
					retVal = getFrlBalanceTypesDao().insertUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			if(vObject.getFrlCalculationsList() != null){
				for (FrlCalculationsVb vObjectlocal: vObject.getFrlCalculationsList()) {
					if(!vObjectlocal.isChecked())continue;
					vObjectlocal.setFrlLine(vObject.getFrlLine());
					retVal = getFrlCalculationsDao().insertUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			if(Constants.MODIFY.equalsIgnoreCase(strCurrentOperation)){
				objCollection=(ArrayList)getFrlBalanceTypesDao().getPendingRecordsByFrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0){
					for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						FrlBalanceTypesVb object = (FrlBalanceTypesVb) iterator.next();
						object.setChecked(true);
					}	
					for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						FrlBalanceTypesVb object = (FrlBalanceTypesVb) iterator.next();
						for (Iterator iterator2 = vObject.getFrlBalanceTypeList().iterator(); iterator2.hasNext();) {
							FrlBalanceTypesVb lObject = (FrlBalanceTypesVb) iterator2.next();
							if(object.getBalType()==lObject.getBalType() && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					for (FrlBalanceTypesVb object: objCollection) {
						object.setChecked(true);
						doDeleteUplRecords(vObject);
						retVal = getFrlBalanceTypesDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}					
				}
			}
			if(Constants.MODIFY.equalsIgnoreCase(strCurrentOperation)){
				objCollection1=(ArrayList)getFrlCalculationsDao().getPendingRecordsByFrlLine(vObject);
				if(objCollection1!=null && objCollection1.size()>0 ){
					for (Iterator iterator = objCollection1.iterator(); iterator.hasNext();) {
						FrlCalculationsVb object = (FrlCalculationsVb) iterator.next();
						object.setChecked(true);
					}	
					for (Iterator iterator = objCollection1.iterator(); iterator.hasNext();) {
						FrlCalculationsVb object = (FrlCalculationsVb) iterator.next();
						for (Iterator iterator2 = vObject.getFrlCalculationsList().iterator(); iterator2.hasNext();) {
							FrlCalculationsVb lObject = (FrlCalculationsVb) iterator2.next();
							if(object.getBalType()==lObject.getBalType() && object.getFrlSequence().equalsIgnoreCase(lObject.getFrlSequence()) && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					exceptionCode=insertUplCalculations(vObject,objCollection1);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}					
				}
			}			
			if(Constants.APPROVE.equalsIgnoreCase(strCurrentOperation) && !isFrlBalTypesChecked(vObject.getFrlBalanceTypeList())){
				objCollection = getFrlBalanceTypesDao().getPendingRecordsByFrlLine(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (FrlBalanceTypesVb object: objCollection) {
						object.setChecked(true);
						retVal = getFrlBalanceTypesDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			} 
			List<FrlCalculationsVb> objCalCollection = null;
			if(Constants.APPROVE.equalsIgnoreCase(strCurrentOperation) && !isFrlCalcChecked(vObject.getFrlCalculationsList())){
				objCalCollection = getFrlCalculationsDao().getPendingRecordsByFrlLine(vObject);
				if(objCalCollection != null && objCalCollection.size()>0){
					for (FrlCalculationsVb object: objCalCollection) {
						object.setChecked(true);
						retVal = getFrlCalculationsDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private ExceptionCode insertUplCalculations(FrlLinesVb vObject,List<FrlCalculationsVb> objCollection1)throws Exception{
		if( objCollection1!=null && objCollection1.size()>0){
			for (Iterator iterator =objCollection1.iterator(); iterator.hasNext();) {
				FrlCalculationsVb vObjectlocal = (FrlCalculationsVb) iterator.next();
				if(!vObjectlocal.isChecked())continue;
				retVal=getFrlCalculationsDao().insertUplRecord(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
//					strErrorDesc+=exceptionCode.getErrorMsg();
					return getResultObject(Constants.ERRONEOUS_OPERATION);
				}	
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(FrlLinesVb vObject) {
		try {
			deleteUplRecord(vObject);
			getFrlBalanceTypesDao().deleteUplRecord(vObject);
			getFrlCalculationsDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	private boolean isFrlBalTypesChecked(List<FrlBalanceTypesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (FrlBalanceTypesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}
	private boolean isFrlCalcChecked(List collection){
		if(collection==null|| collection.size()==0)return false;
		for (Iterator iterator = collection.iterator(); iterator.hasNext();) {
			FrlCalculationsVb object = (FrlCalculationsVb) iterator.next();
			if(object.isChecked())return true;			
		}
		return false;
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(FrlLinesVb vObject) throws RuntimeCustomException {
		List<FrlLinesVb> collTemp = null;
		strApproveOperation = Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		FrlLinesVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		ResourceBundle rsb = CommonUtils.getResourceManger();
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
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(FrlBalanceTypesVb lObject : vObject.getFrlBalanceTypeList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getFrlBalanceTypesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getFrlBalanceTypeList());
				}else{
					exceptionCode = getFrlBalanceTypesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getFrlBalanceTypeList());
				}
			}
		}
		if(vObject.getFrlCalculationsList()!=null){
			for(FrlCalculationsVb lObject : vObject.getFrlCalculationsList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					if(lObject.isNewRecord()){
						exceptionCode = getFrlCalculationsDao().doInsertApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateofCalcChildDelete(lObject, vObject.getFrlCalculationsList());
					}else{
						exceptionCode = getFrlCalculationsDao().doUpdateApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateofCalcChildDelete(lObject, vObject.getFrlCalculationsList());
					}
				}
			}
		}
		deleteCalculationsInApproved(vObject);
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
	protected ExceptionCode doUpdateRecordForNonTrans(FrlLinesVb vObject) throws RuntimeCustomException {
		List<FrlLinesVb> collTemp = null;
		FrlLinesVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		ResourceBundle rsb = CommonUtils.getResourceManger();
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
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(FrlBalanceTypesVb lObject : vObject.getFrlBalanceTypeList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlBalanceTypesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getFrlBalanceTypeList());
				}else{
					exceptionCode = getFrlBalanceTypesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getFrlBalanceTypeList());
				}
			}
		}
		if(vObject.getFrlCalculationsList()!=null){
			for(FrlCalculationsVb lObject : vObject.getFrlCalculationsList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					if(lObject.isNewRecord()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFrlCalculationsDao().doInsertRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateofCalcChildDelete(lObject, vObject.getFrlCalculationsList());
					}else{
						exceptionCode = getFrlCalculationsDao().doUpdateRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateofCalcChildDelete(lObject, vObject.getFrlCalculationsList());
					}
				}
			}
		}
		deleteCalculationsInPending(vObject);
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
	
	private void updateofBalTypeChildDelete(FrlBalanceTypesVb vObject,List<FrlBalanceTypesVb> frlBalanceTypes){
		if(frlBalanceTypes == null || frlBalanceTypes.isEmpty() || vObject == null)
			return;
		for(FrlBalanceTypesVb lObject :frlBalanceTypes){
			if(lObject.getBalType() == vObject.getBalType()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFrlBalStatus(vObject.getFrlBalStatus());
			}
		}
	}	
	private void updateofCalcChildDelete(FrlCalculationsVb vObject,List<FrlCalculationsVb> frlCalculations){
		if(frlCalculations == null || frlCalculations.isEmpty() || vObject == null)
			return;
		for(FrlCalculationsVb lObject :frlCalculations){
			if(lObject.getFrlSequence().equalsIgnoreCase(vObject.getFrlSequence())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFrlCalcStatus(vObject.getFrlCalcStatus());
			}
		}
	}
	private void deleteCalculationsInApproved(FrlLinesVb vObject){
		try{
			ArrayList objCollection=null;
			if(!isValidDataSource(vObject)){
				objCollection=(ArrayList)getFrlCalculationsDao().getApproveRecordsByFrlLine(vObject);
				for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					FrlCalculationsVb object = (FrlCalculationsVb) iterator.next();
					getFrlCalculationsDao().doDeleteAppr(object);
				}
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public ExceptionCode doRejectRecord(FrlLinesVb vObject)throws RuntimeCustomException {
		FrlLinesVb vObjectlocal = null;
		List<FrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.REJECT;
		setServiceDefaults();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		try {
			boolean isChildSelected = false;
			FrlAttributesVb dObjVb = new FrlAttributesVb();
			dObjVb.setRecordIndicator(4);
			List<FrlAttributesVb> pList = (List<FrlAttributesVb>) getFrlAttributesDao().getQueryPopupResults(dObjVb);
			for(FrlAttributesVb frlAttributesVb:pList){
				exceptionCode = getFrlAttributesDao().doRejectRecord(frlAttributesVb);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					retVal = exceptionCode.getErrorCode();
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			if(vObject.getFrlCalculationsList()!=null){
				for(FrlCalculationsVb lObject : vObject.getFrlCalculationsList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						isChildSelected = true;
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFrlCalculationsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					   	if (retVal != Constants.SUCCESSFUL_OPERATION){
					   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}					
					}
				}
			}
			for(FrlBalanceTypesVb lObject : vObject.getFrlBalanceTypeList()){
				if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
					isChildSelected = true;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlBalanceTypesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}					
				}
			}			
			if(!isChildSelected){
				boolean isRecordApproved = isAlreadyApproved(vObject);
				if(!isRecordApproved){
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
					retVal = deletePendingRecord(vObjectlocal);
					if (retVal == 0){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
				FrlCalculationsVb dObj = new FrlCalculationsVb();
				dObj.setFrlLine(vObject.getFrlLine());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<FrlCalculationsVb> frlCalculations = (List<FrlCalculationsVb>) getFrlCalculationsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			
				for(FrlCalculationsVb lObject : frlCalculations){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlCalculationsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getFrlCalculationsList());
				}
				FrlBalanceTypesVb dObjTypesVb = new FrlBalanceTypesVb();
				dObjTypesVb.setFrlLine(vObject.getFrlLine());
				dObjTypesVb.setRecordIndicator(4);
				dObjTypesVb.setVerificationRequired(vObject.isVerificationRequired());
				dObjTypesVb.setStaticDelete(vObject.isStaticDelete());
				List<FrlBalanceTypesVb> frlBalanceTypes = (List<FrlBalanceTypesVb>) getFrlBalanceTypesDao().getQueryResults(dObjTypesVb, Constants.STATUS_PENDING);
				for(FrlBalanceTypesVb lObject : frlBalanceTypes){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlBalanceTypesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofBalTypeDelete(lObject, vObject.getFrlBalanceTypeList());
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
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(FrlLinesVb vObject) throws RuntimeCustomException{
		List<FrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		ResourceBundle rsb = CommonUtils.getResourceManger();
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
			vObject.setVerifier(0);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			vObject.setDateCreation(systemDate);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(FrlBalanceTypesVb lObject : vObject.getFrlBalanceTypeList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFrlBalanceTypesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofBalTypeDelete(lObject, vObject.getFrlBalanceTypeList());
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	if(vObject.getFrlCalculationsList()!=null){
			for(FrlCalculationsVb lObject : vObject.getFrlCalculationsList()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlCalculationsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getFrlCalculationsList());
				}
			}
	   	}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}	   	
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}

	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(FrlLinesVb vObject) throws RuntimeCustomException{
		List<FrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		ResourceBundle rsb = CommonUtils.getResourceManger();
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
		for(FrlBalanceTypesVb lObject : vObject.getFrlBalanceTypeList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFrlBalanceTypesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofBalTypeDelete(lObject, vObject.getFrlBalanceTypeList());
			}
		}
		if(vObject.getFrlCalculationsList()!=null){
			for(FrlCalculationsVb lObject : vObject.getFrlCalculationsList()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlCalculationsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getFrlCalculationsList());
				}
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
	public ExceptionCode doApproveRecord(FrlLinesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		FrlLinesVb oldContents = null;
		FrlLinesVb vObjectlocal = null;
		List<FrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.APPROVE;
		boolean flag=true;
		setServiceDefaults();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		try {
			vObject.setVerifier(intCurrentUserId);
			FrlAttributesVb dObjVb = new FrlAttributesVb();
			FrlAttributeLevelsVb vObjectLevel = new FrlAttributeLevelsVb();
			dObjVb.setRecordIndicator(4);
			List<FrlAttributesVb> pList = (List<FrlAttributesVb>) getFrlAttributesDao().getQueryPopupResults(dObjVb);
			if(pList!= null &&  !pList.isEmpty()){
				vObjectLevel.setFrlAttributesList(pList);
				exceptionCode = getFrlAttributesDao().doInsertUplRecord(vObjectLevel);
				for(FrlAttributesVb frlAttributesVb:pList){
					exceptionCode = getFrlAttributesDao().doApproveRecord(frlAttributesVb,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal = exceptionCode.getErrorCode();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			if(vObject.getFrlCalculationsList()!=null){
				for(FrlCalculationsVb lObject : vObject.getFrlCalculationsList()){
					if(isAlreadyApproved(lObject)|| !lObject.isChecked())continue;
					flag=false;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFrlCalculationsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getFrlCalculationsList());
				}
			}
			for(FrlBalanceTypesVb lObject : vObject.getFrlBalanceTypeList()){
				if(isAlreadyApproved(lObject) || !lObject.isChecked())continue;
				flag=false;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFrlBalanceTypesDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("frlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("frlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" - ", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofBalTypeDelete(lObject, vObject.getFrlBalanceTypeList());
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}				
			}			
			// See if such a pending request exists in the pending table
		   	ArrayList objCollection=null;
			//If no child records found to approve,approve the header and its childs
			//if the delete pending approval delete the header and its childs
		   	objCollection = (ArrayList)doSelectPendingRecord(vObject);
			boolean isAlreadyApproved = isAlreadyApproved(vObject);
			if(flag || (!isAlreadyApproved && vObject.getRecordIndicator() == Constants.STATUS_INSERT)){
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
				if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
				{
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doInsertionAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					vObject.setDateCreation(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = Constants.ADD;
				}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// If record already exists in the approved table, reject the addition
					if (collTemp.size() > 0 ){
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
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
					strApproveOperation = Constants.MODIFY;
				}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
					if(staticDelete){
						// Update the existing record status in the Approved table to delete
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setFrlStatus(Constants.PASSIVATE);
						retVal = doUpdateAppr(vObjectlocal);
						vObject.setFrlStatus(Constants.PASSIVATE); //monday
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
					strApproveOperation = Constants.DELETE;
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
			}
			if (objCollection != null && objCollection.size() > 0){
				FrlLinesVb vObjectLocal=(FrlLinesVb) objCollection.get(0);
				//IF the FRL Line status is INACTIVE/DELETE remove all the pending records
				if(vObjectLocal!=null && vObjectLocal.getRecordIndicator()==3){	
					objCollection=(ArrayList)getFrlBalanceTypesDao().getPendingRecordsByFrlLine(vObject);
					if(objCollection!=null && objCollection.size()>0){
						for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
							 FrlBalanceTypesVb lObjBalTypesVb = (FrlBalanceTypesVb) iterator.next();
							exceptionCode=getFrlBalanceTypesDao().doRejectRecord(lObjBalTypesVb);
						}
					}
					
					objCollection=(ArrayList)getFrlCalculationsDao().getPendingRecordsByFrlLine(vObject);
					if(objCollection!=null && objCollection.size()>0 ){
						for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
							FrlCalculationsVb lObjCalcsVb = (FrlCalculationsVb) iterator.next();
							exceptionCode=getFrlCalculationsDao().doRejectRecord(lObjCalcsVb);
						}
					}
				}
			}
			if(flag){
				objCollection=(ArrayList)getFrlBalanceTypesDao().getPendingRecordsByFrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						FrlBalanceTypesVb lObjBalTypesVb = (FrlBalanceTypesVb) iterator.next();
						exceptionCode=approveRecord(lObjBalTypesVb,vObject.isStaticDelete());
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}	
					}
				}
				
				objCollection=(ArrayList)getFrlCalculationsDao().getPendingRecordsByFrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0 ){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						FrlCalculationsVb lObjCalcsVb = (FrlCalculationsVb) iterator.next();
						exceptionCode=getFrlCalculationsDao().doApproveRecord(lObjCalcsVb,vObject.isStaticDelete());
						if (exceptionCode.getErrorCode()!=Constants.NO_SUCH_PENDING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}	
					}
				}
			}
			objCollection =(ArrayList) doSelectPendingRecord(vObject);
			if(objCollection==null || objCollection.size()==0){
				objCollection=(ArrayList)selectApprovedRecord(vObject);
				if(objCollection==null || objCollection.size()>0){
					vObject=(FrlLinesVb) objCollection.get(0);
					deleteCalculationsInApproved(vObject);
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
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}	

	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FrlLinesVb vObject){
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		if(!vObject.isVerificationRequired())
			return doDeleteApprRecordAll(vObject);
		else
			return doDeleteRecordAll(vObject);
	}	
	public ExceptionCode doDeleteApprRecordAll(FrlLinesVb vObject)
	{
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();		
		strErrorDesc  = "";
		ExceptionCode exceptionCode=null;
		boolean flag=true;
		//Try inserting FRL Calculations
		if(vObject.getFrlCalculationsList()!=null){
			for(FrlCalculationsVb lObjCalcsVb : vObject.getFrlCalculationsList()){
				if(!lObjCalcsVb.isChecked())continue;
				flag=false;
				lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode=getFrlCalculationsDao().doDeleteApprRecordForNonTrans(lObjCalcsVb);
				updateRIofChildDelete(lObjCalcsVb, vObject.getFrlCalculationsList());
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc+=exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(exceptionCode);
				}	
			}
		}
		//Try inserting FRL Balance Types
		for(FrlBalanceTypesVb lObjBalTypesVb : vObject.getFrlBalanceTypeList()){
			if(!lObjBalTypesVb.isChecked())continue;
			flag=false;
			lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
			lObjBalTypesVb.setMaker(this.intCurrentUserId);
			lObjBalTypesVb.setVerifier(this.intCurrentUserId);
			exceptionCode=deleteApprRecord(lObjBalTypesVb,vObject.isStaticDelete());
			updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getFrlBalanceTypeList());
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		
		if(flag){
			vObject.setMaker(this.intCurrentUserId);
			vObject.setVerifier(this.intCurrentUserId);
			exceptionCode=deleteApprRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}
			ArrayList objCollection=null;
			objCollection=(ArrayList)getFrlBalanceTypesDao().getApproveRecordsByFrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					FrlBalanceTypesVb lObjBalTypesVb = (FrlBalanceTypesVb) iterator.next();
					if(lObjBalTypesVb.getFrlBalStatus()==Constants.PASSIVATE)continue;
					lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getFrlBalanceTypesDao().doDeleteApprRecordForNonTrans(lObjBalTypesVb);
					updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getFrlBalanceTypeList());
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
			objCollection=(ArrayList)getFrlCalculationsDao().getApproveRecordsByFrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					FrlCalculationsVb lObjCalcsVb = (FrlCalculationsVb) iterator.next();
					if(lObjCalcsVb.getFrlCalcStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getFrlCalculationsDao().doDeleteApprRecordForNonTrans(lObjCalcsVb);
					updateRIofChildDelete(lObjCalcsVb, vObject.getFrlCalculationsList());
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	public ExceptionCode doDeleteRecordAll(FrlLinesVb vObject)
	{ 
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();		
		ExceptionCode exceptionCode=null;
		boolean flag=true;
		//Try deleting FRL Calculations
		if(vObject.getFrlCalculationsList()!=null){		
			for(FrlCalculationsVb lObjCalcsVb : vObject.getFrlCalculationsList()){
				if(!lObjCalcsVb.isChecked())continue;
				flag=false;
				lObjCalcsVb.setMaker(this.intCurrentUserId);
				lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode=getFrlCalculationsDao().doDeleteRecordForNonTrans(lObjCalcsVb);
				updateRIofChildDelete(lObjCalcsVb, vObject.getFrlCalculationsList());
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc+=exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(exceptionCode);
				}	
			}
		}		
		//Try deleting FRL Balance Types

		for(FrlBalanceTypesVb lObjBalTypesVb : vObject.getFrlBalanceTypeList()){
			if(!lObjBalTypesVb.isChecked())continue;
			flag=false;
			lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
			exceptionCode=deleteRecord(lObjBalTypesVb);
			updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getFrlBalanceTypeList());
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		//If no child record selected delete the header.
		//Once record has been deleted, remove all pending records and delete all approved records  
		if(flag){
			vObject.setMaker(this.intCurrentUserId);
			exceptionCode=doDeleteRecordForNonTrans(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			ArrayList objCollection=null;
			objCollection=(ArrayList)getFrlBalanceTypesDao().getPendingRecordsByFrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0){
				strErrorDesc+="Pending Balance Types found for the FRL Line["+vObject.getFrlLine()+"],thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			objCollection=(ArrayList)getFrlCalculationsDao().getPendingRecordsByFrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				strErrorDesc+="Pending Calculations found for the FRL Line["+vObject.getFrlLine()+"],thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			objCollection=(ArrayList)getFrlBalanceTypesDao().getApproveRecordsByFrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					FrlBalanceTypesVb lObjBalTypesVb = (FrlBalanceTypesVb) iterator.next();
					if(lObjBalTypesVb.getFrlBalStatus()==Constants.PASSIVATE)continue;
					lObjBalTypesVb.setMaker(this.intCurrentUserId);
					lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getFrlBalanceTypesDao().doDeleteRecordForNonTrans(lObjBalTypesVb);
					updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getFrlBalanceTypeList());
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
				
			objCollection=(ArrayList)getFrlCalculationsDao().getApproveRecordsByFrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					FrlCalculationsVb lObjCalcsVb = (FrlCalculationsVb) iterator.next();
					if(lObjCalcsVb.getFrlCalcStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setMaker(this.intCurrentUserId);
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getFrlCalculationsDao().doDeleteRecordForNonTrans(lObjCalcsVb);
					updateRIofChildDelete(lObjCalcsVb, vObject.getFrlCalculationsList());
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode deleteRecord(FrlBalanceTypesVb vObject)
	{
		Collection collTemp = null;
		ExceptionCode exceptionCode=null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		exceptionCode=getFrlBalanceTypesDao().doDeleteRecordForNonTrans(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			return exceptionCode;
		}
		collTemp=getFrlCalculationsDao().getPendingRecordsByFrlLineAndBalType(vObject);
		if(collTemp!=null && collTemp.size()>0){
			for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
				FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) iterator.next();
				if(frlCalculationsVb.getRecordIndicator()!=Constants.STATUS_DELETE){
					strErrorDesc+="Pending Calculations found for the Balance Type["+vObject.getBalType()+"], thus Delete operation cannot proceed.";
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		
		collTemp=getFrlCalculationsDao().getApprovedRecordsByFrlLineAndBalType(vObject);
		if(collTemp==null || collTemp.size()==0)return getResultObject(Constants.SUCCESSFUL_OPERATION);
		for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
			FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) iterator.next();
			if(frlCalculationsVb.getFrlCalcStatus()==Constants.PASSIVATE)continue;
			frlCalculationsVb.setMaker(this.intCurrentUserId);
			exceptionCode=getFrlCalculationsDao().doDeleteRecordForNonTrans(frlCalculationsVb);
			if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
				continue;
			}
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private ExceptionCode deleteApprRecord(FrlBalanceTypesVb vObject,boolean staticDeleteCalculations)
	{
		Collection collTemp = null;
		ExceptionCode exceptionCode=null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		exceptionCode=getFrlBalanceTypesDao().doDeleteApprRecordForNonTrans(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			return exceptionCode;
		}
		collTemp=getFrlCalculationsDao().getApprovedRecordsByFrlLineAndBalType(vObject);
		if(collTemp==null || collTemp.size()==0)return exceptionCode;
		for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
			FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) iterator.next();
			if(frlCalculationsVb.getFrlCalcStatus()==Constants.PASSIVATE)continue;
			frlCalculationsVb.setStaticDelete(staticDeleteCalculations);
			exceptionCode=getFrlCalculationsDao().doDeleteApprRecordForNonTrans(frlCalculationsVb);
			if (exceptionCode.getErrorCode() !=Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private ExceptionCode deleteApprRecord(FrlLinesVb vObject) throws RuntimeCustomException {
		List<FrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		FrlLinesVb vObjectlocal = null;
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
			int intStaticDeletionFlag = getStatus(((ArrayList<FrlLinesVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectlocal = ((ArrayList<FrlLinesVb>)collTemp).get(0);
			vObjectlocal.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			vObjectlocal.setVerifier(getIntCurrentUserId());
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			retVal = doUpdateAppr(vObject);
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
		if(vObject.isStaticDelete())
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}	
	private void deleteCalculationsInPending(FrlLinesVb vObject){
		try{
			ArrayList objCollection=null;
			if(!isValidDataSource(vObject)){
				objCollection=(ArrayList)getFrlCalculationsDao().getPendingRecordsByFrlLine(vObject);
				for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					FrlCalculationsVb object = (FrlCalculationsVb) iterator.next();
					getFrlCalculationsDao().doDeleteAppr(object);
				}
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}	
	private boolean isValidDataSource(FrlLinesVb vObject) throws Exception{
		
		if(vObject.getSourceType()==1 ||vObject.getSourceType()==2 ||vObject.getSourceType()==3 ||vObject.getSourceType()==4  ){
			return true;
		}
		
		return false;
		
	}	
	private void updateRIofChildDelete(FrlCalculationsVb pObject,List<FrlCalculationsVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || pObject == null)
			return;
		for(FrlCalculationsVb lObject :leBookOffsets){
			if(lObject.getBalType() ==pObject.getBalType() && lObject.getFrlSequence().equalsIgnoreCase(pObject.getFrlSequence())){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setFrlCalcStatus(pObject.getFrlCalcStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}	
	private void updateRIofBalTypeDelete(FrlBalanceTypesVb pObject,List<FrlBalanceTypesVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || pObject == null)
			return;
		for(FrlBalanceTypesVb lObject :leBookOffsets){
			if(lObject.getBalType() ==pObject.getBalType()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setFrlBalStatus(pObject.getFrlBalStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}	
	private boolean isAlreadyApproved(FrlLinesVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getQueryResultsForReview(vObject,1);
			if (collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}	
	}
	private boolean isAlreadyApproved(FrlCalculationsVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getFrlCalculationsDao().getQueryResultsForReview(vObject,1);
			if (collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}	
	}	
	private boolean isAlreadyApproved(FrlBalanceTypesVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getFrlBalanceTypesDao().getQueryResultsForReview(vObject,1);
			if (collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}	
	}
	public FrlAttributesDao getFrlAttributesDao() {
		return frlAttributesDao;
	}
	public void setFrlAttributesDao(FrlAttributesDao frlAttributesDao) {
		this.frlAttributesDao = frlAttributesDao;
	}	
	public ExceptionCode approveRecord(FrlBalanceTypesVb vObject,boolean staticDelete)
	{
		Collection collTemp = null;
		ExceptionCode resultObj=null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.APPROVE;
		try
		{

			collTemp = getFrlBalanceTypesDao().doSelectPendingRecord(vObject);
			resultObj=getFrlBalanceTypesDao().doApproveRecord(vObject,staticDelete);
			if (resultObj.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				return resultObj;
			}
			if(collTemp!=null && collTemp.size()>0 && vObject.getRecordIndicator()==Constants.STATUS_DELETE){
				collTemp=getFrlCalculationsDao().getPendingRecordsByFrlLineAndBalType(vObject);
				if(collTemp==null || collTemp.size()==0)return getResultObject(Constants.SUCCESSFUL_OPERATION);
				for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
					FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) iterator.next();
					
					if(frlCalculationsVb.getRecordIndicator()!=Constants.STATUS_DELETE){
						strErrorDesc+="Calculations for the Balance Type["+frlCalculationsVb.getBalType()+"] has Record Indicator" +
								"["+frlCalculationsVb.getRecordIndicator()+"],thus Approve operation cannot proceed.";
						return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					}
					frlCalculationsVb.setMaker(this.intCurrentUserId);
					resultObj=getFrlCalculationsDao().doApproveRecord(frlCalculationsVb,staticDelete);
					if (resultObj.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=resultObj.getErrorMsg();
						return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					}	
				}
				collTemp=getFrlCalculationsDao().getApprovedRecordsByFrlLineAndBalType(vObject);
				if(collTemp==null || collTemp.size()==0)return getResultObject(Constants.SUCCESSFUL_OPERATION);
				for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
					FrlCalculationsVb frlCalculationsVb = (FrlCalculationsVb) iterator.next();
					if(frlCalculationsVb.getFrlCalcStatus()!=Constants.PASSIVATE){
						strErrorDesc+="Calculations for the Balance Type["+frlCalculationsVb.getBalType()+"] has Record Indicator" +
						"["+frlCalculationsVb.getRecordIndicator()+"],thus Approve operation cannot proceed.";
						return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
	}	
}