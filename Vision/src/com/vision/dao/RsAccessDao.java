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
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.RsAccessVb;

public class RsAccessDao extends AbstractDao<RsAccessVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RsAccessVb rsAccessVb = new RsAccessVb();
				rsAccessVb.setUserGroup(rs.getString("USER_GROUP"));
				rsAccessVb.setUserProfile(rs.getString("USER_PROFILE"));
				return rsAccessVb;
			}
		};
		return mapper;
	}
	protected RowMapper getReportIdMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(rs.getString("REPORT_ID"));
				vObject.setDescription(rs.getString("REPORT_DESCRIPTION"));
				return vObject;
			}
		};
		return mapper;
	}
	protected RowMapper getReportCategoryMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb vObject = new AlphaSubTabVb();
				vObject.setAlphaSubTab(rs.getString("REPORT_CATEGORY"));
				vObject.setDescription(rs.getString("REPORT_CAT_DESC"));
				return vObject;
			}
		};
		return mapper;
	}
	protected RowMapper getCategorySubCategoryMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RsAccessVb rsAccessVb = new RsAccessVb();
				rsAccessVb.setReportCategory(rs.getString("REPORT_CATEGORY"));
				rsAccessVb.setReportCategoryDesc(rs.getString("REPORT_CATEGORY_DESC"));
				rsAccessVb.setSubCategory(rs.getString("SUB_CATEGORY"));
				rsAccessVb.setSubCategoryDesc(rs.getString("SUB_CATEGORY_DESC"));
				if(rs.getString("REPORT_ID")!=null)
					rsAccessVb.setReportId(rs.getString("REPORT_ID"));
				else
					rsAccessVb.setReportId("");
				rsAccessVb.setReportIdDesc(rs.getString("REPORT_DESCRIPTION"));
				rsAccessVb.setDisplayOrder(rs.getInt("DISPLAY_ORDER"));
				return rsAccessVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RsAccessVb rsAccessVb = new RsAccessVb();
				rsAccessVb.setReportCategoryAt(rs.getInt("REPORT_CATEGORY_AT"));
				rsAccessVb.setReportCategory(rs.getString("REPORT_CATEGORY"));
				rsAccessVb.setSubCategoryAt(rs.getInt("SUB_CATEGORY_AT"));
				rsAccessVb.setSubCategory(rs.getString("SUB_CATEGORY"));
				if(rs.getString("REPORT_ID")!=null)
					rsAccessVb.setReportId(rs.getString("REPORT_ID"));
				else
					rsAccessVb.setReportId("");
				rsAccessVb.setRaStatusNt(rs.getInt("RA_STATUS_NT"));
				rsAccessVb.setRaStatus(rs.getInt("RA_STATUS"));
				rsAccessVb.setDbStatus(rs.getInt("RA_STATUS"));
				rsAccessVb.setMaker(rs.getInt("MAKER"));
				rsAccessVb.setVerifier(rs.getInt("VERIFIER"));
				rsAccessVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				rsAccessVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				rsAccessVb.setDateCreation(rs.getString("DATE_CREATION"));
				rsAccessVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				rsAccessVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				rsAccessVb.setUserGroupAt(rs.getInt("USER_GROUP_AT"));
				rsAccessVb.setUserGroup(rs.getString("USER_GROUP"));
				rsAccessVb.setUserProfile(rs.getString("USER_PROFILE"));
				rsAccessVb.setUserProfileAt(rs.getInt("USER_PROFILE_AT"));
				return rsAccessVb;
			}
		};
		return mapper;
	}

	public List<RsAccessVb> getQueryPopupResults(RsAccessVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.USER_GROUP, " + 
			" TAppr.USER_PROFILE" + 
			" From RS_ACCESS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From RS_ACCESS_PEND TPend Where " + 
			"TAppr.REPORT_CATEGORY = TPend.REPORT_CATEGORY " + 
			"And TAppr.SUB_CATEGORY = TPend.SUB_CATEGORY " + 
			"And ISNULL(TAppr.REPORT_ID,99999) = ISNULL(TPend.REPORT_ID,99999) " + 
			"And TAppr.USER_GROUP = TPend.USER_GROUP " + 
			"And TAppr.USER_PROFILE = TPend.USER_PROFILE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.USER_GROUP, " + 
			" TPend.USER_PROFILE" + 
			" From RS_ACCESS_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getReportCategory()) && !"-1".equalsIgnoreCase(dObj.getReportCategory()))
			{
				params.addElement("%" + dObj.getReportCategory().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_CATEGORY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_CATEGORY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSubCategory()) && !"NA".equalsIgnoreCase(dObj.getSubCategory()))
			{
				params.addElement("%" + dObj.getSubCategory().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SUB_CATEGORY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SUB_CATEGORY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportId())  && !"NA".equalsIgnoreCase(dObj.getReportId()))
			{
				params.addElement("%" + dObj.getReportId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_ID) like ?", strBufPending);
			}
			if (dObj.getRaStatus() != -1)
			{
				params.addElement(dObj.getRaStatus());
				CommonUtils.addToQuery("TAppr.RA_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RA_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement("%" + dObj.getUserGroup().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.USER_GROUP) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_GROUP) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserProfile()) && !"-1".equalsIgnoreCase(dObj.getUserProfile()))
			{
				params.addElement("%" + dObj.getUserProfile().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.USER_PROFILE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_PROFILE) like ?", strBufPending);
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

		String orderBy = " Order By USER_GROUP, USER_PROFILE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<RsAccessVb> getQueryResults(RsAccessVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.REPORT_CATEGORY_AT, " + 
			"TAppr.REPORT_CATEGORY,TAppr.SUB_CATEGORY_AT,TAppr.SUB_CATEGORY,TAppr.REPORT_ID,TAppr.RA_STATUS_NT, " + 
			"TAppr.RA_STATUS,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.USER_GROUP_AT,TAppr.USER_GROUP, " + 
			"TAppr.USER_PROFILE,TAppr.USER_PROFILE_AT From RS_ACCESS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From RS_ACCESS_PEND TPend Where " + 
			"TAppr.REPORT_CATEGORY = TPend.REPORT_CATEGORY " + 
			"And TAppr.SUB_CATEGORY = TPend.SUB_CATEGORY " + 
			"And ISNULL(TAppr.REPORT_ID,99999) = ISNULL(TPend.REPORT_ID,99999) " + 
			"And TAppr.USER_GROUP = TPend.USER_GROUP " + 
			"And TAppr.USER_PROFILE = TPend.USER_PROFILE )");

		StringBuffer strBufPending = new StringBuffer("Select TPend.REPORT_CATEGORY_AT, " + 
			"TPend.REPORT_CATEGORY,TPend.SUB_CATEGORY_AT,TPend.SUB_CATEGORY,TPend.REPORT_ID,TPend.RA_STATUS_NT, " + 
			"TPend.RA_STATUS,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.USER_GROUP_AT,TPend.USER_GROUP, " + 
			"TPend.USER_PROFILE,TPend.USER_PROFILE_AT From RS_ACCESS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getReportCategory()) && !"-1".equalsIgnoreCase(dObj.getReportCategory()))
			{
				params.addElement("%" + dObj.getReportCategory().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_CATEGORY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_CATEGORY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSubCategory()) && !"NA".equalsIgnoreCase(dObj.getSubCategory()))
			{
				params.addElement("%" + dObj.getSubCategory().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SUB_CATEGORY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SUB_CATEGORY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getReportId())  && !"NA".equalsIgnoreCase(dObj.getReportId()))
			{
				params.addElement("%" + dObj.getReportId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.REPORT_ID) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.REPORT_ID) like ?", strBufPending);
			}
//			else{
//				CommonUtils.addToQuery("TAppr.REPORT_ID IS NULL", strBufApprove);
//				CommonUtils.addToQuery("TPend.REPORT_ID IS NULL", strBufPending);
//			}
			if (dObj.getRaStatus() != -1)
			{
				params.addElement(dObj.getRaStatus());
				CommonUtils.addToQuery("TAppr.RA_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RA_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement("%" + dObj.getUserGroup().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.USER_GROUP) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_GROUP) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserProfile()) && !"-1".equalsIgnoreCase(dObj.getUserProfile()))
			{
				params.addElement("%" + dObj.getUserProfile().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.USER_PROFILE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.USER_PROFILE) like ?", strBufPending);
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

			String orderBy = " Order By REPORT_CATEGORY, SUB_CATEGORY, REPORT_ID, USER_GROUP, USER_PROFILE";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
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
	}

	public List<RsAccessVb> getCategorySubCategory(){
		List<RsAccessVb> collTemp = null;
		StringBuffer strQueryAppr = new StringBuffer("select distinct report_category,(select alpha_subtab_description from alpha_sub_tab where alpha_tab = 451 and report_category = alpha_sub_tab) as REPORT_CATEGORY_DESC "+
		", sub_category,(select alpha_subtab_description from alpha_sub_tab where alpha_tab = 453 and sub_category = alpha_sub_tab) as SUB_CATEGORY_DESC, "+
		"REPORT_ID, REPORT_DESCRIPTION, DISPLAY_ORDER from report_suite  where report_category != 'MASKED' "+
		"order by 1,3,5");
		try
		{
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getCategorySubCategoryMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<RsAccessVb> getSubCategoryByCategory(String category){
		List<RsAccessVb> collTemp = null;
		StringBuffer strQueryAppr = new StringBuffer("select distinct sub_category as REPORT_CATEGORY,(select alpha_subtab_description from alpha_sub_tab where alpha_tab = 453 "
		+ "and sub_category = alpha_sub_tab) as REPORT_CAT_DESC from report_suite where report_category != 'MASKED'and report_category = '"+category+"' order by 1,2");
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getReportCategoryMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<RsAccessVb> getReportIdBySubCategory(String category, String subCategory){
		List<RsAccessVb> collTemp = null;
		StringBuffer strQueryAppr = new StringBuffer("select distinct REPORT_ID as REPORT_CATEGORY, REPORT_DESCRIPTION as REPORT_CAT_DESC from report_suite where report_category != 'MASKED' "
				+ "and report_category = '"+category+"' and sub_category = '"+subCategory+"' order by 1");
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getReportCategoryMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<RsAccessVb> getQueryResultsForReview(RsAccessVb dObj, int intStatus){
		String reportId = "99999"; 
		List<RsAccessVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		if (ValidationUtil.isValid(dObj.getReportId())) reportId = dObj.getReportId();
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.REPORT_CATEGORY_AT, " + 
			"TAppr.REPORT_CATEGORY,TAppr.SUB_CATEGORY_AT,TAppr.SUB_CATEGORY,TAppr.REPORT_ID,TAppr.RA_STATUS_NT, " + 
			"TAppr.RA_STATUS,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.USER_GROUP_AT,TAppr.USER_GROUP, " + 
			"TAppr.USER_PROFILE,TAppr.USER_PROFILE_AT From RS_ACCESS TAppr " + 
			"Where TAppr.REPORT_CATEGORY = ?  And TAppr.SUB_CATEGORY = ?  And ISNULL(TAppr.REPORT_ID,99999) = ?  And TAppr.USER_GROUP = ?  And TAppr.USER_PROFILE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.REPORT_CATEGORY_AT, " + 
			"TPend.REPORT_CATEGORY,TPend.SUB_CATEGORY_AT,TPend.SUB_CATEGORY,TPend.REPORT_ID,TPend.RA_STATUS_NT, " + 
			"TPend.RA_STATUS,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.USER_GROUP_AT,TPend.USER_GROUP, " + 
			"TPend.USER_PROFILE,TPend.USER_PROFILE_AT From RS_ACCESS_PEND TPend " + 
			"Where TPend.REPORT_CATEGORY = ?  And TPend.SUB_CATEGORY = ?  And ISNULL(TPend.REPORT_ID,99999) = ?  And TPend.USER_GROUP = ?  And TPend.USER_PROFILE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getReportCategory());	//[REPORT_CATEGORY]
		objParams[1] = new String(dObj.getSubCategory());	//[SUB_CATEGORY]
		objParams[2] = new String(reportId);	//[REPORT_ID]
		objParams[3] = new String(dObj.getUserGroup());	//[USER_GROUP]
		objParams[4] = new String(dObj.getUserProfile());	//[USER_PROFILE]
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
	public List<AlphaSubTabVb> getReportIds(){
		StringBuffer strQueryAppr = new StringBuffer("Select REPORT_ID, REPORT_DESCRIPTION " +
				"from REPORT_SUITE where REPORT_TYPE != 'D' order by REPORT_ID");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getReportIdMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	public List<AlphaSubTabVb> getReportCategory(){
		StringBuffer strQueryAppr = new StringBuffer("select distinct report_category, (select alpha_subtab_description from alpha_sub_tab where alpha_tab = 451 and report_category = alpha_sub_tab) as report_cat_desc "+ 
		"from report_suite where report_category != 'MASKED' order by report_category");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getReportCategoryMapper());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	@Override
	protected List<RsAccessVb> selectApprovedRecord(RsAccessVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<RsAccessVb> doSelectPendingRecord(RsAccessVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "RsAccess";
		serviceDesc = CommonUtils.getResourceManger().getString("RSAccess");
		tableName = "RS_ACCESS";
		childTableName = "RS_ACCESS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(RsAccessVb records){return records.getRaStatus();}

	@Override
	protected void setStatus(RsAccessVb vObject,int status){vObject.setRaStatus(status);}

	@Override
	protected int doInsertionAppr(RsAccessVb vObject){
		String query = "Insert Into RS_ACCESS( " + 
		"REPORT_CATEGORY_AT, REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY, REPORT_ID, RA_STATUS_NT, " + 
			" RA_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, USER_GROUP_AT, USER_GROUP, USER_PROFILE, " + 
			" USER_PROFILE_AT) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getReportCategoryAt(), vObject.getReportCategory(), vObject.getSubCategoryAt(),
			 vObject.getSubCategory(), vObject.getReportId(), vObject.getRaStatusNt(), vObject.getRaStatus(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getUserGroupAt(), vObject.getUserGroup(),
			 vObject.getUserProfile(), vObject.getUserProfileAt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(RsAccessVb vObject){
		String query = "Insert Into RS_ACCESS_PEND( " + 
		"REPORT_CATEGORY_AT, REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY, REPORT_ID, RA_STATUS_NT, " + 
			" RA_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, USER_GROUP_AT, USER_GROUP, USER_PROFILE, " + 
			" USER_PROFILE_AT) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(), ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getReportCategoryAt(), vObject.getReportCategory(), vObject.getSubCategoryAt(),
			 vObject.getSubCategory(), vObject.getReportId(), vObject.getRaStatusNt(), vObject.getRaStatus(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getUserGroupAt(), vObject.getUserGroup(),
			 vObject.getUserProfile(), vObject.getUserProfileAt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(RsAccessVb vObject){
		String query = "Insert Into RS_ACCESS_PEND( " + 
		"REPORT_CATEGORY_AT, REPORT_CATEGORY, SUB_CATEGORY_AT, SUB_CATEGORY, REPORT_ID, RA_STATUS_NT, " + 
			" RA_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, USER_GROUP_AT, USER_GROUP, USER_PROFILE, " + 
			" USER_PROFILE_AT) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?)";

		Object args[] = {vObject.getReportCategoryAt(), vObject.getReportCategory(), vObject.getSubCategoryAt(), 
			 vObject.getSubCategory(), vObject.getReportId(), vObject.getRaStatusNt(), vObject.getRaStatus(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(), 
			 vObject.getUserGroup(), vObject.getUserProfile(), vObject.getUserProfileAt()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(RsAccessVb vObject){
		String reportId = "99999";
		if (ValidationUtil.isValid(vObject.getReportId())) reportId = vObject.getReportId();
		String query = "Update RS_ACCESS Set " + 
		"REPORT_CATEGORY_AT = ?, SUB_CATEGORY_AT = ?, RA_STATUS_NT = ?, RA_STATUS = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, USER_GROUP_AT = ?, USER_PROFILE_AT = ? " + 
		"Where REPORT_CATEGORY = ? " +
		" And SUB_CATEGORY = ? " +
		" And ISNULL(REPORT_ID,99999) = ? " +
		" And USER_GROUP = ? " +
		" And USER_PROFILE = ? ";

		Object args[] = {vObject.getReportCategoryAt(), vObject.getSubCategoryAt(), vObject.getRaStatusNt(),
		 vObject.getRaStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(),
		 vObject.getUserProfileAt(), 
		vObject.getReportCategory(), 
		vObject.getSubCategory(), 
		reportId, 
		vObject.getUserGroup(), 
		vObject.getUserProfile()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(RsAccessVb vObject){
		String reportId = "99999";
		if (ValidationUtil.isValid(vObject.getReportId())) reportId = vObject.getReportId();
		String query = "Update RS_ACCESS_PEND Set " + 
		"REPORT_CATEGORY_AT = ?, SUB_CATEGORY_AT = ?, RA_STATUS_NT = ?, RA_STATUS = ?, MAKER = ?," +
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, USER_GROUP_AT = ?, USER_PROFILE_AT = ? " + 
		"Where REPORT_CATEGORY = ? " +
		" And SUB_CATEGORY = ? " +
		" And ISNULL(REPORT_ID,99999) = ? " +
		" And USER_GROUP = ? " +
		" And USER_PROFILE = ? ";

		Object args[] = {vObject.getReportCategoryAt(), vObject.getSubCategoryAt(), vObject.getRaStatusNt(),  
		vObject.getRaStatus(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getUserGroupAt(), 
		vObject.getUserProfileAt(), 
		vObject.getReportCategory(), 
		vObject.getSubCategory(), 
		reportId, 
		vObject.getUserGroup(), 
		vObject.getUserProfile()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(RsAccessVb vObject){
		String reportId = "99999";
		if (ValidationUtil.isValid(vObject.getReportId())) reportId = vObject.getReportId();
		String query = "Delete From RS_ACCESS Where " + 
		"REPORT_CATEGORY = ? and " + 
		"SUB_CATEGORY = ? and " + 
		"ISNULL(REPORT_ID,99999) = ? and " + 
		"USER_GROUP = ? and " + 
		"USER_PROFILE = ? " ;

		Object args[] = {vObject.getReportCategory(), vObject.getSubCategory(), reportId, 
			 vObject.getUserGroup(), vObject.getUserProfile()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(RsAccessVb vObject){
		String reportId = "99999";
		if (ValidationUtil.isValid(vObject.getReportId())) reportId = vObject.getReportId();
		String query = "Delete From RS_ACCESS_PEND Where " + 
		"REPORT_CATEGORY = ? and " + 
		"SUB_CATEGORY = ? and " + 
		"ISNULL(REPORT_ID,99999) = ? and " + 
		"USER_GROUP = ? and " + 
		"USER_PROFILE = ? " ;

		Object args[] = {vObject.getReportCategory(), vObject.getSubCategory(), reportId, 
			 vObject.getUserGroup(), vObject.getUserProfile()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(RsAccessVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " REPORT_CATEGORY:" + vObject.getReportCategory();
			strErrMsg =  strErrMsg + " SUB_CATEGORY:" + vObject.getSubCategory();
			strErrMsg =  strErrMsg + " REPORT_ID:" + vObject.getReportId();
			strErrMsg =  strErrMsg + " USER_GROUP:" + vObject.getUserGroup();
			strErrMsg =  strErrMsg + " USER_PROFILE:" + vObject.getUserProfile();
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
	protected String getAuditString(RsAccessVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getReportCategoryAt());
			strAudit.append("!|#");
			if(vObject.getReportCategory() != null)
				strAudit.append(vObject.getReportCategory().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSubCategoryAt());
			strAudit.append("!|#");
			if(vObject.getSubCategory() != null)
				strAudit.append(vObject.getSubCategory().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getReportId() != null)
				strAudit.append(vObject.getReportId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRaStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRaStatus());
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

			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getUserGroupAt());
			strAudit.append("!|#");
			if(vObject.getUserGroup() != null)
				strAudit.append(vObject.getUserGroup().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getUserProfile() != null)
				strAudit.append(vObject.getUserProfile().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getUserProfileAt());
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

}
