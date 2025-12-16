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
import com.vision.vb.ProfileData;

public class ProfilePrivilegesDao extends AbstractDao<ProfileData> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProfileData profilePrivilegesVb = new ProfileData();
				profilePrivilegesVb.setUserGroup(rs.getString("USER_GROUP"));
				profilePrivilegesVb.setUserProfile(rs.getString("USER_PROFILE"));
				return profilePrivilegesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProfileData profilePrivilegesVb = new ProfileData();
				profilePrivilegesVb.setUserGroupAt(rs.getInt("USER_GROUP_AT"));
				profilePrivilegesVb.setUserGroup(rs.getString("USER_GROUP"));
				profilePrivilegesVb.setUserProfileAt(rs.getInt("USER_PROFILE_AT"));
				profilePrivilegesVb.setUserProfile(rs.getString("USER_PROFILE"));
				profilePrivilegesVb.setMenuGroupNt(rs.getInt("MENU_GROUP_NT"));
				profilePrivilegesVb.setMenuGroup(rs.getInt("MENU_GROUP"));
				profilePrivilegesVb.setMenuIcon(rs.getString("MENU_ICON"));
				profilePrivilegesVb.setProfileAdd(rs.getString("P_ADD"));
				profilePrivilegesVb.setProfileModify(rs.getString("P_MODIFY"));
				profilePrivilegesVb.setProfileDelete(rs.getString("P_DELETE"));
				profilePrivilegesVb.setProfileInquiry(rs.getString("P_INQUIRY"));
				profilePrivilegesVb.setProfileVerification(rs.getString("P_VERIFICATION"));
				profilePrivilegesVb.setProfileUpload(rs.getString("P_EXCEL_UPLOAD"));
				profilePrivilegesVb.setProfileStatusNt(rs.getInt("PROFILE_STATUS_NT"));
				profilePrivilegesVb.setProfileStatus(rs.getInt("PROFILE_STATUS"));
				profilePrivilegesVb.setDbStatus(rs.getInt("PROFILE_STATUS"));
				profilePrivilegesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				profilePrivilegesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				profilePrivilegesVb.setMaker(rs.getInt("MAKER"));
				profilePrivilegesVb.setVerifier(rs.getInt("VERIFIER"));
				profilePrivilegesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				profilePrivilegesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				profilePrivilegesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return profilePrivilegesVb;
			}
		};
		return mapper;
	}

	public List<ProfileData> getQueryPopupResults(ProfileData dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.USER_GROUP, " + 
			" TAppr.USER_PROFILE" + 
			" From PROFILE_PRIVILEGES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PROFILE_PRIVILEGES_PEND TPend Where " + 
			"TAppr.USER_GROUP = TPend.USER_GROUP " + 
			"And TAppr.USER_PROFILE = TPend.USER_PROFILE " + 
			"And TAppr.MENU_GROUP = TPend.MENU_GROUP)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.USER_GROUP, " + 
			" TPend.USER_PROFILE" + 
			" From PROFILE_PRIVILEGES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement(dObj.getUserGroup());
				CommonUtils.addToQuery("TAppr.USER_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.USER_GROUP = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserProfile()) && !"-1".equalsIgnoreCase(dObj.getUserProfile()))
			{
				params.addElement(dObj.getUserProfile().toUpperCase());
				CommonUtils.addToQuery("TAppr.USER_PROFILE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.USER_PROFILE = ?", strBufPending);
			}
			if (dObj.getMenuGroup()!=-1)
			{
				params.addElement(dObj.getMenuGroup());
				CommonUtils.addToQuery("TAppr.MENU_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_GROUP = ?", strBufPending);
			}
/*			if (ValidationUtil.isValid(dObj.getProfileAdd()))
			{
				params.addElement(dObj.getProfileAdd());
				CommonUtils.addToQuery("TAppr.P_ADD = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_ADD = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileModify()))
			{
				params.addElement(dObj.getProfileModify());
				CommonUtils.addToQuery("TAppr.P_MODIFY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_MODIFY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileDelete()))
			{
				params.addElement(dObj.getProfileDelete());
				CommonUtils.addToQuery("TAppr.P_DELETE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_DELETE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileInquiry()))
			{
				params.addElement(dObj.getProfileInquiry());
				CommonUtils.addToQuery("TAppr.P_INQUIRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_INQUIRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileVerification()))
			{
				params.addElement(dObj.getProfileVerification());
				CommonUtils.addToQuery("TAppr.P_VERIFICATION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_VERIFICATION = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileUpload()))
			{
				params.addElement(dObj.getProfileUpload());
				CommonUtils.addToQuery("TAppr.P_EXCEL_UPLOAD = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_EXCEL_UPLOAD = ?", strBufPending);
			}
			*/
			if (dObj.getProfileStatus() != -1)
			{
				params.addElement(dObj.getProfileStatus());
				CommonUtils.addToQuery("TAppr.PROFILE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFILE_STATUS = ?", strBufPending);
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

	public List<ProfileData> getQueryResults(ProfileData dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.USER_GROUP_AT,TAppr.USER_GROUP, " + 
			"TAppr.USER_PROFILE_AT,TAppr.USER_PROFILE,TAppr.MENU_GROUP_NT,TAppr.MENU_GROUP,TAppr.P_ADD, " + 
			"TAppr.P_MODIFY,TAppr.P_DELETE,TAppr.P_INQUIRY,TAppr.P_VERIFICATION,TAppr.P_EXCEL_UPLOAD, " + 
			"TAppr.PROFILE_STATUS_NT,TAppr.PROFILE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,TAppr.MENU_ICON," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PROFILE_PRIVILEGES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PROFILE_PRIVILEGES_PEND TPend Where " + 
			"TAppr.USER_GROUP = TPend.USER_GROUP " + 
			"And TAppr.USER_PROFILE = TPend.USER_PROFILE " + 
			"And TAppr.MENU_GROUP = TPend.MENU_GROUP) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.USER_GROUP_AT,TPend.USER_GROUP, " + 
			"TPend.USER_PROFILE_AT,TPend.USER_PROFILE,TPend.MENU_GROUP_NT,TPend.MENU_GROUP,TPend.P_ADD, " + 
			"TPend.P_MODIFY,TPend.P_DELETE,TPend.P_INQUIRY,TPend.P_VERIFICATION,TPend.P_EXCEL_UPLOAD, " + 
			"TPend.PROFILE_STATUS_NT,TPend.PROFILE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,TPend.MENU_ICON," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From PROFILE_PRIVILEGES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getUserGroup()) && !"-1".equalsIgnoreCase(dObj.getUserGroup()))
			{
				params.addElement(dObj.getUserGroup());
				CommonUtils.addToQuery("TAppr.USER_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.USER_GROUP = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserProfile()) && !"-1".equalsIgnoreCase(dObj.getUserProfile()))
			{
				params.addElement(dObj.getUserProfile().toUpperCase());
				CommonUtils.addToQuery("TAppr.USER_PROFILE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.USER_PROFILE = ?", strBufPending);
			}
			if (dObj.getMenuGroup()!=-1)
			{
				params.addElement(dObj.getMenuGroup());
				CommonUtils.addToQuery("TAppr.MENU_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_GROUP = ?", strBufPending);
			}
/*			if (ValidationUtil.isValid(dObj.getProfileAdd()))
			{
				params.addElement(dObj.getProfileAdd());
				CommonUtils.addToQuery("TAppr.P_ADD = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_ADD = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileModify()))
			{
				params.addElement(dObj.getProfileModify());
				CommonUtils.addToQuery("TAppr.P_MODIFY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_MODIFY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileDelete()))
			{
				params.addElement(dObj.getProfileDelete());
				CommonUtils.addToQuery("TAppr.P_DELETE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_DELETE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileInquiry()))
			{
				params.addElement(dObj.getProfileInquiry());
				CommonUtils.addToQuery("TAppr.P_INQUIRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_INQUIRY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileVerification()))
			{
				params.addElement(dObj.getProfileVerification());
				CommonUtils.addToQuery("TAppr.P_VERIFICATION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_VERIFICATION = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProfileUpload()))
			{
				params.addElement(dObj.getProfileUpload());
				CommonUtils.addToQuery("TAppr.P_EXCEL_UPLOAD = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.P_EXCEL_UPLOAD = ?", strBufPending);
			}
*/			
			if (dObj.getProfileStatus() != -1)
			{
				params.addElement(dObj.getProfileStatus());
				CommonUtils.addToQuery("TAppr.PROFILE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROFILE_STATUS = ?", strBufPending);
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

			String orderBy = " Order By USER_GROUP, USER_PROFILE, MENU_GROUP";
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

	public List<ProfileData> getQueryResultsForReview(ProfileData dObj, int intStatus){

		List<ProfileData> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.USER_GROUP_AT,TAppr.USER_GROUP, " + 
			"TAppr.USER_PROFILE_AT,TAppr.USER_PROFILE,TAppr.MENU_GROUP_NT,TAppr.MENU_GROUP,TAppr.P_ADD, " + 
			"TAppr.P_MODIFY,TAppr.P_DELETE,TAppr.P_INQUIRY,TAppr.P_VERIFICATION,TAppr.P_EXCEL_UPLOAD, " + 
			"TAppr.PROFILE_STATUS_NT,TAppr.PROFILE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,TAppr.MENU_ICON," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PROFILE_PRIVILEGES TAppr " + 
			"Where TAppr.USER_GROUP = ?  And TAppr.USER_PROFILE = ?  And TAppr.MENU_GROUP = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.USER_GROUP_AT,TPend.USER_GROUP, " + 
			"TPend.USER_PROFILE_AT,TPend.USER_PROFILE,TPend.MENU_GROUP_NT,TPend.MENU_GROUP,TPend.P_ADD, " + 
			"TPend.P_MODIFY,TPend.P_DELETE,TPend.P_INQUIRY,TPend.P_VERIFICATION,TPend.P_EXCEL_UPLOAD, " + 
			"TPend.PROFILE_STATUS_NT,TPend.PROFILE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,TPend.MENU_ICON," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PROFILE_PRIVILEGES_PEND TPend " + 
			"Where TPend.USER_GROUP = ?  And TPend.USER_PROFILE = ?  And TPend.MENU_GROUP = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getUserGroup());	//[USER_GROUP]
		objParams[1] = new String(dObj.getUserProfile());	//[USER_PROFILE]
		objParams[2] = new Integer(dObj.getMenuGroup());	//[MENU_GROUP]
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
	protected List<ProfileData> selectApprovedRecord(ProfileData vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<ProfileData> doSelectPendingRecord(ProfileData vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "ProfilePrivileges";
		serviceDesc = CommonUtils.getResourceManger().getString("ProfilePrivileges");
		tableName = "PROFILE_PRIVILEGES";
		childTableName = "PROFILE_PRIVILEGES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(ProfileData records){return records.getProfileStatus();}

	@Override
	protected void setStatus(ProfileData vObject,int status){vObject.setProfileStatus(status);}

	@Override
	protected int doInsertionAppr(ProfileData vObject){
		String query = "Insert Into PROFILE_PRIVILEGES( " + 
		"USER_GROUP_AT, USER_GROUP, USER_PROFILE_AT, USER_PROFILE, MENU_GROUP_NT, MENU_GROUP, " + 
			" P_ADD, P_MODIFY, P_DELETE, P_INQUIRY, P_VERIFICATION, P_EXCEL_UPLOAD, PROFILE_STATUS_NT, " + 
			" PROFILE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,MENU_ICON, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getUserGroupAt(), vObject.getUserGroup(), vObject.getUserProfileAt(),
			 vObject.getUserProfile(), vObject.getMenuGroupNt(), vObject.getMenuGroup(), vObject.getProfileAdd(),
			 vObject.getProfileModify(), vObject.getProfileDelete(), vObject.getProfileInquiry(), vObject.getProfileVerification(),
			 vObject.getProfileUpload(), vObject.getProfileStatusNt(), vObject.getProfileStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getMenuIcon()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(ProfileData vObject){
		String query = "Insert Into PROFILE_PRIVILEGES_PEND( " + 
		"USER_GROUP_AT, USER_GROUP, USER_PROFILE_AT, USER_PROFILE, MENU_GROUP_NT, MENU_GROUP, " + 
			" P_ADD, P_MODIFY, P_DELETE, P_INQUIRY, P_VERIFICATION, P_EXCEL_UPLOAD, PROFILE_STATUS_NT, " + 
			" PROFILE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,MENU_ICON, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getUserGroupAt(), vObject.getUserGroup(), vObject.getUserProfileAt(),
			 vObject.getUserProfile(), vObject.getMenuGroupNt(), vObject.getMenuGroup(), vObject.getProfileAdd(),
			 vObject.getProfileModify(), vObject.getProfileDelete(), vObject.getProfileInquiry(), vObject.getProfileVerification(),
			 vObject.getProfileUpload(), vObject.getProfileStatusNt(), vObject.getProfileStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getMenuIcon()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(ProfileData vObject){
		String query = "Insert Into PROFILE_PRIVILEGES_PEND( " + 
		"USER_GROUP_AT, USER_GROUP, USER_PROFILE_AT, USER_PROFILE, MENU_GROUP_NT, MENU_GROUP, " + 
			" P_ADD, P_MODIFY, P_DELETE, P_INQUIRY, P_VERIFICATION, P_EXCEL_UPLOAD, PROFILE_STATUS_NT, " + 
			" PROFILE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS,MENU_ICON, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getUserGroupAt(), vObject.getUserGroup(), vObject.getUserProfileAt(), 
			 vObject.getUserProfile(), vObject.getMenuGroupNt(), vObject.getMenuGroup(), vObject.getProfileAdd(), 
			 vObject.getProfileModify(), vObject.getProfileDelete(), vObject.getProfileInquiry(), vObject.getProfileVerification(), 
			 vObject.getProfileUpload(), vObject.getProfileStatusNt(), vObject.getProfileStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getMenuIcon(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(ProfileData vObject){
		String query = "Update PROFILE_PRIVILEGES Set " + 
		"USER_GROUP_AT = ?, USER_PROFILE_AT = ?, MENU_GROUP_NT = ?, P_ADD = ?, P_MODIFY = ?, " + 
		" P_DELETE = ?, P_INQUIRY = ?, P_VERIFICATION = ?, P_EXCEL_UPLOAD = ?, PROFILE_STATUS_NT = ?, " + 
		" PROFILE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?,MENU_ICON = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where USER_GROUP = ? " +
		" And USER_PROFILE = ? " +
		" And MENU_GROUP = ? ";

		Object args[] = {vObject.getUserGroupAt(), vObject.getUserProfileAt(), vObject.getMenuGroupNt(),
		 vObject.getProfileAdd(), vObject.getProfileModify(), vObject.getProfileDelete(), vObject.getProfileInquiry(),
		 vObject.getProfileVerification(), vObject.getProfileUpload(), vObject.getProfileStatusNt(),
		 vObject.getProfileStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getMenuIcon(),
		vObject.getUserGroup(), 
		vObject.getUserProfile(), 
		vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(ProfileData vObject){
		String query = "Update PROFILE_PRIVILEGES_PEND Set " + 
		"USER_GROUP_AT = ?, USER_PROFILE_AT = ?, MENU_GROUP_NT = ?, P_ADD = ?, P_MODIFY = ?," + 
		" P_DELETE = ?, P_INQUIRY = ?, P_VERIFICATION = ?, P_EXCEL_UPLOAD = ?, PROFILE_STATUS_NT = ?," + 
		" PROFILE_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?," + 
		" INTERNAL_STATUS = ?,MENU_ICON = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where USER_GROUP = ? " +
		" And USER_PROFILE = ? " +
		" And MENU_GROUP = ? ";

		Object args[] = {vObject.getUserGroupAt(), vObject.getUserProfileAt(), vObject.getMenuGroupNt(), 
		 vObject.getProfileAdd(), vObject.getProfileModify(), vObject.getProfileDelete(), vObject.getProfileInquiry(),  
		 vObject.getProfileVerification(), vObject.getProfileUpload(), vObject.getProfileStatusNt(),  
		 vObject.getProfileStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getMenuIcon(), 
		vObject.getUserGroup(), 
		vObject.getUserProfile(), 
		vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(ProfileData vObject){
		String query = "Delete From PROFILE_PRIVILEGES Where " + 
		"USER_GROUP = ? And " + 
		"USER_PROFILE = ? And " + 
		"MENU_GROUP = ? " ;

		Object args[] = {vObject.getUserGroup(), vObject.getUserProfile(), vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(ProfileData vObject){
		String query = "Delete From PROFILE_PRIVILEGES_PEND Where " + 
		"USER_GROUP = ? And " + 
		"USER_PROFILE = ? And " + 
		"MENU_GROUP = ? " ;

		Object args[] = {vObject.getUserGroup(), vObject.getUserProfile(), vObject.getMenuGroup()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(ProfileData vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " USER_GROUP:" + vObject.getUserGroup();
			strErrMsg =  strErrMsg + " USER_PROFILE:" + vObject.getUserProfile();
			strErrMsg =  strErrMsg + " MENU_GROUP:" + vObject.getMenuGroup();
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
	protected String getAuditString(ProfileData vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getUserGroupAt());
			strAudit.append("!|#");
			if(vObject.getUserGroup() != null)
				strAudit.append(vObject.getUserGroup().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getUserProfileAt());
			strAudit.append("!|#");
			if(vObject.getUserProfile() != null)
				strAudit.append(vObject.getUserProfile().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMenuGroupNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMenuGroup());
			strAudit.append("!|#");
			if(vObject.getProfileAdd() != null)
				strAudit.append(vObject.getProfileAdd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProfileModify() != null)
				strAudit.append(vObject.getProfileModify().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProfileDelete() != null)
				strAudit.append(vObject.getProfileDelete().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProfileInquiry() != null)
				strAudit.append(vObject.getProfileInquiry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProfileVerification() != null)
				strAudit.append(vObject.getProfileVerification().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProfileUpload() != null)
				strAudit.append(vObject.getProfileUpload().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getProfileStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getProfileStatus());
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

}
