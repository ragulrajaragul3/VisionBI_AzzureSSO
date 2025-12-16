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
import com.vision.vb.VisionTablesVb;

public class VisionTablesDao extends AbstractDao<VisionTablesVb> {
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				VisionTablesVb visionTablesVb = new VisionTablesVb();
				if(rs.getString("TABLE_NAME")!=null)
					visionTablesVb.setTableName(rs.getString("TABLE_NAME"));
				else
					visionTablesVb.setTableName("");
				if(rs.getString("TABLE_DESCRIPTION") != null)
					visionTablesVb.setTableDescription(rs.getString("TABLE_DESCRIPTION"));
				else
					visionTablesVb.setTableDescription("");
				if(rs.getString("DB_NAME") != null)
					visionTablesVb.setDbName(rs.getString("DB_NAME"));
				else
					visionTablesVb.setDbName("");
				if(rs.getString("DB_OWNER") != null)
					visionTablesVb.setDbOwner(rs.getString("DB_OWNER"));
				else
					visionTablesVb.setDbOwner("");
				visionTablesVb.setMenuGroupNt(rs.getInt("MENU_GROUP_NT"));
				visionTablesVb.setMenuGroup(rs.getInt("MENU_GROUP"));
				visionTablesVb.setBackupFrequency(rs.getString("BACKUP_FREQUENCY"));
				if(rs.getString("BACKUP_LOCATION") != null)
					visionTablesVb.setBackupLocation(rs.getString("BACKUP_LOCATION"));
				else
					visionTablesVb.setBackupLocation("");
				visionTablesVb.setMonthEndBackup(rs.getString("MONTH_END_BACKUP"));
				visionTablesVb.setYearEndBackup(rs.getString("YEAR_END_BACKUP"));
				visionTablesVb.setDateLastBackup(rs.getString("DATE_LAST_BACKUP"));
				visionTablesVb.setUploadAllowed(rs.getString("UPLOAD_ALLOWED"));
				visionTablesVb.setUploadGroupNt(rs.getInt("UPLOAD_GROUP_NT"));
				visionTablesVb.setUploadGroup(rs.getInt("UPLOAD_GROUP"));
				visionTablesVb.setDailyTruncate(rs.getString("DAILY_TRUNCATE"));
				visionTablesVb.setDeleteType(rs.getString("DELETE_TYPE"));
				visionTablesVb.setMonthEndTruncate(rs.getString("MONTH_END_TRUNCATE"));
				visionTablesVb.setYearlyTruncate(rs.getString("YEARLY_TRUNCATE"));
				visionTablesVb.setVerificationReqd(rs.getString("VERIFICATION_REQD"));
				if(rs.getString("TABLE_ATTRIBUTE_1") != null)
					visionTablesVb.setTableAttribute1(rs.getString("TABLE_ATTRIBUTE_1"));
				else
					visionTablesVb.setTableAttribute1("");
				if(rs.getString("TABLE_ATTRIBUTE_2") != null)
					visionTablesVb.setTableAttribute2(rs.getString("TABLE_ATTRIBUTE_2"));
				else
					visionTablesVb.setTableAttribute2("");
				visionTablesVb.setTableStatusNt(rs.getInt("TABLE_STATUS_NT"));
				visionTablesVb.setTableStatus(rs.getInt("TABLE_STATUS"));
				visionTablesVb.setDbStatus(rs.getInt("TABLE_STATUS"));
				visionTablesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				visionTablesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				visionTablesVb.setMaker(rs.getLong("MAKER"));
				visionTablesVb.setVerifier(rs.getLong("VERIFIER"));
				visionTablesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				visionTablesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				visionTablesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return visionTablesVb;
			}
		};
		return mapper;
	}
	public List<VisionTablesVb> getQueryPopupResults(VisionTablesVb dObj)
	{

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.TABLE_NAME," +
			"TAppr.TABLE_DESCRIPTION, TAppr.DB_NAME, TAppr.DB_OWNER," +
			"TAppr.MENU_GROUP_NT, TAppr.MENU_GROUP, TAppr.BACKUP_FREQUENCY," +
			"TAppr.BACKUP_LOCATION, TAppr.MONTH_END_BACKUP," +
			"TAppr.YEAR_END_BACKUP, Format(TAppr.DATE_LAST_BACKUP, 'dd-MM-yyyy') DATE_LAST_BACKUP," +
			"TAppr.UPLOAD_ALLOWED, TAppr.UPLOAD_GROUP_NT, TAppr.UPLOAD_GROUP," +
			"TAppr.DAILY_TRUNCATE, TAppr.DELETE_TYPE, TAppr.MONTH_END_TRUNCATE," +
			"TAppr.YEARLY_TRUNCATE, TAppr.VERIFICATION_REQD," +
			"TAppr.TABLE_ATTRIBUTE_1, TAppr.TABLE_ATTRIBUTE_2," +
			"TAppr.TABLE_STATUS_NT, TAppr.TABLE_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_TABLES TAppr " );
	
		String strWhereNotExists = new String( " Not Exists (Select 'X' From VISION_TABLES_PEND TPend  Where TPend.TABLE_NAME = TAppr.TABLE_NAME)  ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.TABLE_NAME," +
			"TPend.TABLE_DESCRIPTION, TPend.DB_NAME, TPend.DB_OWNER," +
			"TPend.MENU_GROUP_NT, TPend.MENU_GROUP, TPend.BACKUP_FREQUENCY," +
			"TPend.BACKUP_LOCATION, TPend.MONTH_END_BACKUP," +
			"TPend.YEAR_END_BACKUP, Format(TPend.DATE_LAST_BACKUP, 'dd-MM-yyyy') DATE_LAST_BACKUP," +
			"TPend.UPLOAD_ALLOWED, TPend.UPLOAD_GROUP_NT, TPend.UPLOAD_GROUP," +
			"TPend.DAILY_TRUNCATE, TPend.DELETE_TYPE, TPend.MONTH_END_TRUNCATE," +
			"TPend.YEARLY_TRUNCATE, TPend.VERIFICATION_REQD," +
			"TPend.TABLE_ATTRIBUTE_1, TPend.TABLE_ATTRIBUTE_2," +
			"TPend.TABLE_STATUS_NT, TPend.TABLE_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_TABLES_PEND TPend ");
		try
		{

			logger.info("Forming Dynamic query ");

			//check if the column [TABLE_STATUS] should be included in the query
			if (dObj.getTableStatus() != -1)
			{
				params.addElement(new Integer(dObj.getTableStatus()));
				CommonUtils.addToQuery("TAppr.TABLE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TABLE_STATUS = ?", strBufPending);
			}

			//check if the column [TABLE_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getTableName()))
			{
				params.addElement("%" + dObj.getTableName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TABLE_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TABLE_NAME) LIKE ?", strBufPending);
			}

			//check if the column [TABLE_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getTableDescription()))
			{
				params.addElement("%" + dObj.getTableDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TABLE_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TABLE_DESCRIPTION) LIKE ?", strBufPending);
			}

			//check if the column [DB_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getDbName()))
			{
				params.addElement("%" + dObj.getDbName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DB_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DB_NAME) LIKE ?", strBufPending);
			}

			//check if the column [DB_OWNER] should be included in the query
			if (ValidationUtil.isValid(dObj.getDbOwner()))
			{
				params.addElement("%" + dObj.getDbOwner().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DB_OWNER) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DB_OWNER) LIKE ?", strBufPending);
			}

			//check if the column [MENU_GROUP] should be included in the query
			if (dObj.getMenuGroup() != -1)
			{
				params.addElement(new Integer(dObj.getMenuGroup()));
				CommonUtils.addToQuery("TAppr.MENU_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MENU_GROUP = ?", strBufPending);
			}

			//check if the column [BACKUP_FREQUENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getBackupFrequency()) && !"-1".equalsIgnoreCase(dObj.getBackupFrequency()))
			{
				params.addElement("%" + dObj.getBackupFrequency() + "%");
				CommonUtils.addToQuery("TAppr.BACKUP_FREQUENCY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BACKUP_FREQUENCY LIKE ?", strBufPending);
			}

			//check if the column [BACKUP_LOCATION] should be included in the query
			if (ValidationUtil.isValid(dObj.getBackupLocation()))
			{
				params.addElement("%" + dObj.getBackupLocation().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.BACKUP_LOCATION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BACKUP_LOCATION) LIKE ?", strBufPending);
			}


			//check if the column [DATE_LAST_BACKUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getDateLastBackup()))
			{
				dObj.setDateLastBackup(dObj.getDateLastBackup().replaceAll("/", "-"));
				params.addElement(CommonUtils.getTableFormatDate(dObj.getDateLastBackup()));
				CommonUtils. addToQuery("TAppr.DATE_LAST_BACKUP = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.DATE_LAST_BACKUP = CONVERT(date, ?, 103) ", strBufPending);
			}

			//check if the column [UPLOAD_GROUP] should be included in the query
			if (dObj.getUploadGroup() != -1)
			{
				params.addElement(new Integer(dObj.getUploadGroup()));
				CommonUtils.addToQuery("TAppr.UPLOAD_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.UPLOAD_GROUP = ?", strBufPending);
			}


			//check if the column [DELETE_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDeleteType()) && !"-1".equalsIgnoreCase(dObj.getDeleteType()))
			{
				params.addElement(dObj.getDeleteType());
				CommonUtils.addToQuery("TAppr.DELETE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DELETE_TYPE = ?", strBufPending);
			}

			//check if the column [TABLE_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getTableAttribute1()))
			{
				params.addElement("%" + dObj.getTableAttribute1().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TABLE_ATTRIBUTE_1) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TABLE_ATTRIBUTE_1) LIKE ?", strBufPending);
			}

			//check if the column [TABLE_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getTableAttribute2()))
			{
				params.addElement("%" + dObj.getTableAttribute2().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.TABLE_ATTRIBUTE_2) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TABLE_ATTRIBUTE_2) LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getRecordIndicator()) && dObj.getRecordIndicator() != -1)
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
			String orderBy=" Order By TABLE_NAME ";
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
	public List<VisionTablesVb> getQueryResults(VisionTablesVb dObj, int intStatus){

		List<VisionTablesVb> collTemp = null;
		final int intKeyFieldsCount = 1;

		String strQueryAppr = new String("Select TAppr.TABLE_NAME," +
			"TAppr.TABLE_DESCRIPTION, TAppr.DB_NAME, TAppr.DB_OWNER," +
			"TAppr.MENU_GROUP_NT, TAppr.MENU_GROUP, TAppr.BACKUP_FREQUENCY," +
			"TAppr.BACKUP_LOCATION, TAppr.MONTH_END_BACKUP," +
			"TAppr.YEAR_END_BACKUP, Format(TAppr.DATE_LAST_BACKUP, 'dd-MM-yyyy') DATE_LAST_BACKUP," +
			"TAppr.UPLOAD_ALLOWED, TAppr.UPLOAD_GROUP_NT, TAppr.UPLOAD_GROUP," +
			"TAppr.DAILY_TRUNCATE, TAppr.DELETE_TYPE, TAppr.MONTH_END_TRUNCATE," +
			"TAppr.YEARLY_TRUNCATE, TAppr.VERIFICATION_REQD," +
			"TAppr.TABLE_ATTRIBUTE_1, TAppr.TABLE_ATTRIBUTE_2," +
			"TAppr.TABLE_STATUS_NT, TAppr.TABLE_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_TABLES TAppr " + 
			"Where TAppr.TABLE_NAME = ?");


		String strQueryPend = new String("Select TPend.TABLE_NAME," +
			"TPend.TABLE_DESCRIPTION, TPend.DB_NAME, TPend.DB_OWNER," +
			"TPend.MENU_GROUP_NT, TPend.MENU_GROUP, TPend.BACKUP_FREQUENCY," +
			"TPend.BACKUP_LOCATION, TPend.MONTH_END_BACKUP," +
			"TPend.YEAR_END_BACKUP, Format(TPend.DATE_LAST_BACKUP, 'dd-MM-yyyy') DATE_LAST_BACKUP," +
			"TPend.UPLOAD_ALLOWED, TPend.UPLOAD_GROUP_NT, TPend.UPLOAD_GROUP," +
			"TPend.DAILY_TRUNCATE, TPend.DELETE_TYPE, TPend.MONTH_END_TRUNCATE," +
			"TPend.YEARLY_TRUNCATE, TPend.VERIFICATION_REQD," +
			"TPend.TABLE_ATTRIBUTE_1, TPend.TABLE_ATTRIBUTE_2," +
			"TPend.TABLE_STATUS_NT, TPend.TABLE_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From VISION_TABLES_PEND TPend " + 
		"Where TPend.TABLE_NAME = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTableName());	//[TABLE_NAME]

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
	protected List<VisionTablesVb> selectApprovedRecord(VisionTablesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<VisionTablesVb> doSelectPendingRecord(VisionTablesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(VisionTablesVb records){return records.getTableStatus();}
	@Override
	protected void setStatus(VisionTablesVb vObject,int status){vObject.setTableStatus(status);}
	@Override
	protected int doInsertionAppr(VisionTablesVb vObject){
		String query = "Insert Into VISION_TABLES ( TABLE_NAME, TABLE_DESCRIPTION, DB_NAME, DB_OWNER, MENU_GROUP_NT," +
				"MENU_GROUP, BACKUP_FREQUENCY, BACKUP_LOCATION, MONTH_END_BACKUP, YEAR_END_BACKUP," +
				"DATE_LAST_BACKUP, UPLOAD_ALLOWED, UPLOAD_GROUP_NT, UPLOAD_GROUP, DAILY_TRUNCATE, DELETE_TYPE," +
				"MONTH_END_TRUNCATE, YEARLY_TRUNCATE, VERIFICATION_REQD, TABLE_ATTRIBUTE_1, TABLE_ATTRIBUTE_2," +
				"TABLE_STATUS_NT, TABLE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER," +
				"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getTableName(),vObject.getTableDescription(),vObject.getDbName(),vObject.getDbOwner(),
				vObject.getMenuGroupNt(),vObject.getMenuGroup(),vObject.getBackupFrequency(),vObject.getBackupLocation(),
				vObject.getMonthEndBackup(),vObject.getYearEndBackup(),vObject.getDateLastBackup(),vObject.getUploadAllowed(),
				vObject.getUploadGroupNt(),vObject.getUploadGroup(),vObject.getDailyTruncate(),vObject.getDeleteType(),
				vObject.getMonthEndTruncate(),vObject.getYearlyTruncate(),vObject.getVerificationReqd(),vObject.getTableAttribute1(),
				vObject.getTableAttribute2(),vObject.getTableStatusNt(),vObject.getTableStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(VisionTablesVb vObject){
		String query = "Insert Into VISION_TABLES_PEND ( TABLE_NAME, TABLE_DESCRIPTION, DB_NAME, DB_OWNER, MENU_GROUP_NT," +
			"MENU_GROUP, BACKUP_FREQUENCY, BACKUP_LOCATION, MONTH_END_BACKUP, YEAR_END_BACKUP," +
			"DATE_LAST_BACKUP, UPLOAD_ALLOWED, UPLOAD_GROUP_NT, UPLOAD_GROUP, DAILY_TRUNCATE, DELETE_TYPE," +
			"MONTH_END_TRUNCATE, YEARLY_TRUNCATE, VERIFICATION_REQD, TABLE_ATTRIBUTE_1, TABLE_ATTRIBUTE_2," +
			"TABLE_STATUS_NT, TABLE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER," +
			"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getTableName(),vObject.getTableDescription(),vObject.getDbName(),vObject.getDbOwner(),
				vObject.getMenuGroupNt(),vObject.getMenuGroup(),vObject.getBackupFrequency(),vObject.getBackupLocation(),
				vObject.getMonthEndBackup(),vObject.getYearEndBackup(),vObject.getDateLastBackup(),vObject.getUploadAllowed(),
				vObject.getUploadGroupNt(),vObject.getUploadGroup(),vObject.getDailyTruncate(),vObject.getDeleteType(),
				vObject.getMonthEndTruncate(),vObject.getYearlyTruncate(),vObject.getVerificationReqd(),vObject.getTableAttribute1(),
				vObject.getTableAttribute2(),vObject.getTableStatusNt(),vObject.getTableStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
		}
	@Override
	protected int doInsertionPendWithDc(VisionTablesVb vObject){
		String query = "Insert Into VISION_TABLES_PEND ( TABLE_NAME, TABLE_DESCRIPTION, DB_NAME, DB_OWNER, MENU_GROUP_NT," +
		"MENU_GROUP, BACKUP_FREQUENCY, BACKUP_LOCATION, MONTH_END_BACKUP, YEAR_END_BACKUP," +
		"DATE_LAST_BACKUP, UPLOAD_ALLOWED, UPLOAD_GROUP_NT, UPLOAD_GROUP, DAILY_TRUNCATE, DELETE_TYPE," +
		"MONTH_END_TRUNCATE, YEARLY_TRUNCATE, VERIFICATION_REQD, TABLE_ATTRIBUTE_1, TABLE_ATTRIBUTE_2," +
		"TABLE_STATUS_NT, TABLE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER," +
		"INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)" +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103))";
	Object[] args = {vObject.getTableName(),vObject.getTableDescription(),vObject.getDbName(),vObject.getDbOwner(),
			vObject.getMenuGroupNt(),vObject.getMenuGroup(),vObject.getBackupFrequency(),vObject.getBackupLocation(),
			vObject.getMonthEndBackup(),vObject.getYearEndBackup(),vObject.getDateLastBackup(),vObject.getUploadAllowed(),
			vObject.getUploadGroupNt(),vObject.getUploadGroup(),vObject.getDailyTruncate(),vObject.getDeleteType(),
			vObject.getMonthEndTruncate(),vObject.getYearlyTruncate(),vObject.getVerificationReqd(),vObject.getTableAttribute1(),
			vObject.getTableAttribute2(),vObject.getTableStatusNt(),vObject.getTableStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
			vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
	return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(VisionTablesVb vObject){
		String query = "Update VISION_TABLES Set TABLE_DESCRIPTION = ?, DB_NAME = ?, DB_OWNER = ?," +
				"MENU_GROUP_NT = ?, MENU_GROUP = ?, BACKUP_FREQUENCY = ?, BACKUP_LOCATION = ?," +
				"MONTH_END_BACKUP = ?, YEAR_END_BACKUP = ?, DATE_LAST_BACKUP = CONVERT(date, ?, 103)," +
				"UPLOAD_ALLOWED = ?, UPLOAD_GROUP_NT = ?, UPLOAD_GROUP = ?, DAILY_TRUNCATE = ?," +
				"DELETE_TYPE = ?, MONTH_END_TRUNCATE = ?, YEARLY_TRUNCATE = ?, VERIFICATION_REQD = ?," +
				"TABLE_ATTRIBUTE_1 = ?, TABLE_ATTRIBUTE_2 = ?, TABLE_STATUS_NT = ?, TABLE_STATUS = ?," +
				"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
				"DATE_LAST_MODIFIED = GetDate() Where TABLE_NAME = ?";
		Object[] args = {vObject.getTableDescription(),vObject.getDbName(),vObject.getDbOwner(),
				vObject.getMenuGroupNt(),vObject.getMenuGroup(),vObject.getBackupFrequency(),vObject.getBackupLocation(),
				vObject.getMonthEndBackup(),vObject.getYearEndBackup(),vObject.getDateLastBackup(),vObject.getUploadAllowed(),
				vObject.getUploadGroupNt(),vObject.getUploadGroup(),vObject.getDailyTruncate(),vObject.getDeleteType(),
				vObject.getMonthEndTruncate(),vObject.getYearlyTruncate(),vObject.getVerificationReqd(),vObject.getTableAttribute1(),
				vObject.getTableAttribute2(),vObject.getTableStatusNt(),vObject.getTableStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getTableName(),};  
		return getJdbcTemplate().update(query,args);				
	}
	@Override
	protected int doUpdatePend(VisionTablesVb vObject){
		String query = "Update VISION_TABLES_PEND Set TABLE_DESCRIPTION = ?, DB_NAME = ?, DB_OWNER = ?," +
			"MENU_GROUP_NT = ?, MENU_GROUP = ?, BACKUP_FREQUENCY = ?, BACKUP_LOCATION = ?," +
			"MONTH_END_BACKUP = ?, YEAR_END_BACKUP = ?, DATE_LAST_BACKUP = CONVERT(date, ?, 103)," +
			"UPLOAD_ALLOWED = ?, UPLOAD_GROUP_NT = ?, UPLOAD_GROUP = ?, DAILY_TRUNCATE = ?," +
			"DELETE_TYPE = ?, MONTH_END_TRUNCATE = ?, YEARLY_TRUNCATE = ?, VERIFICATION_REQD = ?," +
			"TABLE_ATTRIBUTE_1 = ?, TABLE_ATTRIBUTE_2 = ?, TABLE_STATUS_NT = ?, TABLE_STATUS = ?," +
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
			"DATE_LAST_MODIFIED = GetDate() Where TABLE_NAME = ?";
		Object[] args = {vObject.getTableDescription(),vObject.getDbName(),vObject.getDbOwner(),
				vObject.getMenuGroupNt(),vObject.getMenuGroup(),vObject.getBackupFrequency(),vObject.getBackupLocation(),
				vObject.getMonthEndBackup(),vObject.getYearEndBackup(),vObject.getDateLastBackup(),vObject.getUploadAllowed(),
				vObject.getUploadGroupNt(),vObject.getUploadGroup(),vObject.getDailyTruncate(),vObject.getDeleteType(),
				vObject.getMonthEndTruncate(),vObject.getYearlyTruncate(),vObject.getVerificationReqd(),vObject.getTableAttribute1(),
				vObject.getTableAttribute2(),vObject.getTableStatusNt(),vObject.getTableStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getTableName(),};  
		return getJdbcTemplate().update(query,args);				
	}
	@Override
	protected int doDeleteAppr(VisionTablesVb vObject){
		String query = "Delete From VISION_TABLES	Where TABLE_NAME = ?";
		Object[] args = {vObject.getTableName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(VisionTablesVb vObject){
		String query = "Delete From VISION_TABLES_PEND	Where TABLE_NAME = ?";
		Object[] args = {vObject.getTableName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(VisionTablesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "VISION_TABLES: " + vObject.getTableName();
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
	protected String getAuditString(VisionTablesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		if(vObject.getTableName() != null && !vObject.getTableName().equalsIgnoreCase(""))
			strAudit.append(vObject.getTableName().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getTableDescription() != null && !vObject.getTableDescription().equalsIgnoreCase(""))
			strAudit.append(vObject.getTableDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDbName() != null && !vObject.getDbName().equalsIgnoreCase(""))
			strAudit.append(vObject.getDbName().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDbOwner() != null && !vObject.getDbOwner().equalsIgnoreCase(""))
			strAudit.append(vObject.getDbOwner().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getMenuGroupNt());
		strAudit.append("!|#");
		
		strAudit.append(vObject.getMenuGroup());
		strAudit.append("!|#");
		if(vObject.getBackupFrequency().equalsIgnoreCase("W") || vObject.getBackupFrequency().equalsIgnoreCase("M")
				    || vObject.getBackupFrequency().equalsIgnoreCase("D") || vObject.getBackupFrequency().equalsIgnoreCase("Q")
				               || vObject.getBackupFrequency().equalsIgnoreCase("Y") 
				                 && !vObject.getBackupFrequency().equalsIgnoreCase("")                    )
			strAudit.append(vObject.getBackupFrequency().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getBackupLocation() != null && !vObject.getBackupLocation().equals("") )
			strAudit.append(vObject.getBackupLocation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getMonthEndBackup().equalsIgnoreCase("Y") ||vObject.getMonthEndBackup().equalsIgnoreCase("N") )
			strAudit.append(vObject.getMonthEndBackup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getYearEndBackup().equalsIgnoreCase("Y") || vObject.getYearEndBackup().equalsIgnoreCase("N") )
			strAudit.append(vObject.getYearEndBackup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateLastBackup() != null && !vObject.getDateLastBackup().equalsIgnoreCase("")){
			vObject.setDateLastBackup(vObject.getDateLastBackup().replaceAll("/", "-"));
			strAudit.append(vObject.getDateLastBackup().trim());
		}else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getUploadAllowed().equalsIgnoreCase("N") || vObject.getUploadAllowed().equalsIgnoreCase("Y") )
			strAudit.append(vObject.getUploadAllowed().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getUploadGroupNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getUploadGroup());
		strAudit.append("!|#");
		if(vObject.getDailyTruncate() != null)
			strAudit.append(vObject.getDailyTruncate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDeleteType().equalsIgnoreCase("H") || vObject.getDeleteType().equalsIgnoreCase("S") )
			strAudit.append(vObject.getDeleteType().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getMonthEndTruncate().equalsIgnoreCase("Y") || vObject.getMonthEndTruncate().equalsIgnoreCase("N"))
			strAudit.append(vObject.getMonthEndTruncate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getYearlyTruncate().equalsIgnoreCase("Y") || vObject.getYearlyTruncate().equalsIgnoreCase("N") )
			strAudit.append(vObject.getYearlyTruncate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getVerificationReqd().equalsIgnoreCase("Y") || vObject.getVerificationReqd().equalsIgnoreCase("N"))
			strAudit.append(vObject.getVerificationReqd().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getTableAttribute1() != null  && !vObject.getTableAttribute1().equalsIgnoreCase(""))
			strAudit.append(vObject.getTableAttribute1().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getTableAttribute2() != null && !vObject.getTableAttribute2().equalsIgnoreCase(""))
			strAudit.append(vObject.getTableAttribute2().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getTableStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getTableStatus());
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
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "TableMaintenance";
		serviceDesc = CommonUtils.getResourceManger().getString("TableMaintenance");
		tableName = "VISION_TABLES";
		childTableName = "VISION_TABLES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
