package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.OucLevelVb;

public class OucLevel02Dao extends AbstractDao<OucLevelVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucLevelVb oucLevel02Vb = new OucLevelVb();
				oucLevel02Vb.setOucCurrentLevel(rs.getString("OUC_LEVEL_02"));
				oucLevel02Vb.setOucCurrentLevelDesc(rs.getString("OUC_LEVEL_02_DESC"));
				oucLevel02Vb.setOucNextLevel(rs.getString("OUC_LEVEL_03"));
				oucLevel02Vb.setOucNextLevelDesc(rs.getString("OUC_LEVEL_03_DESC"));
				oucLevel02Vb.setOucLevelStatusNt(rs.getInt("OUC_LEVEL_STATUS_NT"));
				oucLevel02Vb.setOucLevelStatus(rs.getInt("OUC_LEVEL_STATUS"));
				oucLevel02Vb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				oucLevel02Vb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				oucLevel02Vb.setMaker(rs.getInt("MAKER"));
				oucLevel02Vb.setVerifier(rs.getInt("VERIFIER"));
				oucLevel02Vb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				oucLevel02Vb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				oucLevel02Vb.setDateCreation(rs.getString("DATE_CREATION"));
				return oucLevel02Vb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucLevelVb oucLevel01Vb = new OucLevelVb();
				oucLevel01Vb.setOucCurrentLevel(rs.getString("OUC_LEVEL_02"));
				oucLevel01Vb.setOucNextLevel(rs.getString("OUC_LEVEL_03"));
				return oucLevel01Vb;
			}
		};
		return mapper;
	}	
	public List<OucLevelVb> getQueryPopupResults(OucLevelVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.OUC_LEVEL_02, TAppr.OUC_LEVEL_03 " + 
			" From OUC_LEVEL_02 TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From OUC_LEVEL_02_PEND TPend Where " + 
			"TAppr.OUC_LEVEL_02 = TPend.OUC_LEVEL_02)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.OUC_LEVEL_02, TPend.OUC_LEVEL_03 " + 
			" From OUC_LEVEL_02_PEND TPend ");

		try
		{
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

		String orderBy = " Order By OUC_LEVEL_02 ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}
	public List<OucLevelVb> getQueryResults(OucLevelVb dObj, int intStatus){
		setServiceDefaults();
		List<OucLevelVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.OUC_LEVEL_02,(Select OUC_ATT_DESCRIPTION From ouc_attributes Where OUC_ATTRIBUTE = TAppr.OUC_LEVEL_02) as OUC_LEVEL_02_DESC," +
			"TAppr.OUC_LEVEL_03,(Select OUC_ATT_DESCRIPTION  From OUC_ATTRIBUTES Where OUC_ATTRIBUTE = TAppr.OUC_LEVEL_03) as OUC_LEVEL_03_DESC," + 
			"TAppr.OUC_LEVEL_STATUS_NT,TAppr.OUC_LEVEL_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_LEVEL_02 TAppr " + 
			"Where TAppr.OUC_LEVEL_02 = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.OUC_LEVEL_02,(Select OUC_ATT_DESCRIPTION From ouc_attributes Where OUC_ATTRIBUTE = TPend.OUC_LEVEL_02) as OUC_LEVEL_02_DESC," +
			"TPend.OUC_LEVEL_03,(Select OUC_ATT_DESCRIPTION  From OUC_ATTRIBUTES Where OUC_ATTRIBUTE = TPend.OUC_LEVEL_03) as OUC_LEVEL_03_DESC," + 
			"TPend.OUC_LEVEL_STATUS_NT,TPend.OUC_LEVEL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_LEVEL_02_PEND TPend " + 
			"Where TPend.OUC_LEVEL_02 = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getOucCurrentLevel());	//[OUC_LEVEL_02]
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
	@Override
	protected List<OucLevelVb> selectApprovedRecord(OucLevelVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<OucLevelVb> doSelectPendingRecord(OucLevelVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "OucLevel";
		serviceDesc = CommonUtils.getResourceManger().getString("oucLevel");
		tableName = "OUC_LEVEL_02";
		childTableName = "OUC_LEVEL_02";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(OucLevelVb records){return records.getOucLevelStatus();}

	@Override
	protected void setStatus(OucLevelVb vObject,int status){vObject.setOucLevelStatus(status);}

	@Override
	protected int doInsertionAppr(OucLevelVb vObject){
		String query = "Insert Into OUC_LEVEL_02( " + 
		"OUC_LEVEL_02, OUC_LEVEL_03, OUC_LEVEL_STATUS_NT, OUC_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucCurrentLevel(), vObject.getOucNextLevel(), vObject.getOucLevelStatusNt(),
			 vObject.getOucLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(OucLevelVb vObject){
		String query = "Insert Into OUC_LEVEL_02_PEND( " + 
		"OUC_LEVEL_02, OUC_LEVEL_03, OUC_LEVEL_STATUS_NT, OUC_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucCurrentLevel(), vObject.getOucNextLevel(), vObject.getOucLevelStatusNt(),
			 vObject.getOucLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(OucLevelVb vObject){
		String query = "Insert Into OUC_LEVEL_02_UPL( " + 
		"OUC_LEVEL_02, OUC_LEVEL_03, OUC_LEVEL_STATUS_NT, OUC_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucCurrentLevel(), vObject.getOucNextLevel(), vObject.getOucLevelStatusNt(),
			 vObject.getOucLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(OucLevelVb vObject){
		String query = "Insert Into OUC_LEVEL_02_PEND( " + 
		"OUC_LEVEL_02, OUC_LEVEL_03, OUC_LEVEL_STATUS_NT, OUC_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getOucCurrentLevel(), vObject.getOucNextLevel(), vObject.getOucLevelStatusNt(), 
			 vObject.getOucLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(OucLevelVb vObject){
		String query = "Update OUC_LEVEL_02 Set " + 
		"OUC_LEVEL_03 = ?, OUC_LEVEL_STATUS_NT = ?, OUC_LEVEL_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where OUC_LEVEL_02 = ? ";

		Object args[] = {vObject.getOucNextLevel(), vObject.getOucLevelStatusNt(),
		 vObject.getOucLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getOucCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(OucLevelVb vObject){
		String query = "Update OUC_LEVEL_02_PEND Set " + 
		"OUC_LEVEL_03 = ?, OUC_LEVEL_STATUS_NT = ?, OUC_LEVEL_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where OUC_LEVEL_02 = ? ";

		Object args[] = {vObject.getOucNextLevel(), vObject.getOucLevelStatusNt(), 
		vObject.getOucLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getOucCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(OucLevelVb vObject){
		String query = "Delete From OUC_LEVEL_02 Where " + 
		"OUC_LEVEL_02 = ? " ;

		Object args[] = {vObject.getOucCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(OucLevelVb vObject){
		String query = "Delete From OUC_LEVEL_02_PEND Where " + 
		"OUC_LEVEL_02 = ? " ;

		Object args[] = {vObject.getOucCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	public int deleteUplRecord(OucLevelVb vObject){
		String query = "Delete From OUC_LEVEL_02_UPL Where " + 
		"OUC_LEVEL_02 = ? " ;
		Object args[] = {vObject.getOucCurrentLevel()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(OucLevelVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " OUC_LEVEL_02:" + vObject.getOucCurrentLevel();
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
	protected String getAuditString(OucLevelVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getOucCurrentLevel() != null)
				strAudit.append(vObject.getOucCurrentLevel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucNextLevel() != null)
				strAudit.append(vObject.getOucNextLevel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOucLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucLevelStatus());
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
