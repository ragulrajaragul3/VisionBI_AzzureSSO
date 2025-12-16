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
import com.vision.vb.MrlToleranceVb;

public class MrlToleranceDao extends AbstractDao<MrlToleranceVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlToleranceVb mrlToleranceVb = new MrlToleranceVb();
				mrlToleranceVb.setMrlAttribute(rs.getString("MRL_ATTRIBUTE"));
				mrlToleranceVb.setMrlAttributeDesc(rs.getString("MRL_ATTRIBUTE_DESCRIPTION"));
				return mrlToleranceVb;
			}
		};
		return mapper;
	}
	public RowMapper getDesciptionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlToleranceVb mrlToleranceVb = new MrlToleranceVb();
				mrlToleranceVb.setMrlAttributeDesc(rs.getString("MRL_ATTRIBUTE_DESCRIPTION"));
				return mrlToleranceVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlToleranceVb mrlToleranceVb = new MrlToleranceVb();
				mrlToleranceVb.setMrlAttribute(rs.getString("MRL_ATTRIBUTE"));
				mrlToleranceVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				mrlToleranceVb.setBalType(rs.getInt("BAL_TYPE"));
				if(rs.getString("TOLERANCE") != null){
					mrlToleranceVb.setTolerance(rs.getString("TOLERANCE"));	
				}else{
					mrlToleranceVb.setTolerance("");
				}
				if(rs.getString("TOLERANCE_PERCENT") != null){
					mrlToleranceVb.setTolerancePercent(rs.getString("TOLERANCE_PERCENT"));
				}else{
					mrlToleranceVb.setTolerancePercent("");
				}
				mrlToleranceVb.setMrlTolStatusNt(rs.getInt("MRL_TOL_STATUS_NT"));
				mrlToleranceVb.setMrlTolStatus(rs.getInt("MRL_TOL_STATUS"));
				mrlToleranceVb.setDbStatus(rs.getInt("MRL_TOL_STATUS"));
				mrlToleranceVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlToleranceVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlToleranceVb.setMaker(rs.getInt("MAKER"));
				mrlToleranceVb.setVerifier(rs.getInt("VERIFIER"));
				mrlToleranceVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlToleranceVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlToleranceVb.setDateCreation(rs.getString("DATE_CREATION"));
				mrlToleranceVb.setMrlAttributeDesc(rs.getString("MRL_ATTRIBUTE_DESCRIPTION"));
				return mrlToleranceVb;
			}
		};
		return mapper;
	}
	public List<MrlToleranceVb> getQueryPopupResults(MrlToleranceVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.MRL_ATTRIBUTE,MR.MRL_ATTRIBUTE_DESCRIPTION" + 
			" From MRL_TOLERANCE TAppr Join MRL_ATTRIBUTES MR ON MR.MRL_ATTRIBUTE = TAppr.MRL_ATTRIBUTE ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MRL_TOLERANCE_PEND TPend Where " + 
			"TAppr.MRL_ATTRIBUTE = TPend.MRL_ATTRIBUTE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.MRL_ATTRIBUTE,MR.MRL_ATTRIBUTE_DESCRIPTION" + 
			" From MRL_TOLERANCE_PEND TPend Join MRL_ATTRIBUTES MR ON MR.MRL_ATTRIBUTE = TPend.MRL_ATTRIBUTE ");


		try
		{
			if (ValidationUtil.isValid(dObj.getMrlAttribute()))
			{
				params.addElement("%" + dObj.getMrlAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE) like ?", strBufPending);
			}
			if (dObj.getBalType() != -1)
			{
				params.addElement(dObj.getBalType());
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTolerance()))
			{
				params.addElement(dObj.getTolerance().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.TOLERANCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TOLERANCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTolerancePercent()))
			{
				params.addElement(dObj.getTolerancePercent().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.TOLERANCE_PERCENT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TOLERANCE_PERCENT = ?", strBufPending);
			}
			if (dObj.getMrlTolStatus() != -1)
			{
				params.addElement(dObj.getMrlTolStatus());
				CommonUtils.addToQuery("TAppr.MRL_TOL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_TOL_STATUS = ?", strBufPending);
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

		String orderBy = " Order By MRL_ATTRIBUTE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}
	public List<MrlToleranceVb> getQueryResults(MrlToleranceVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MRL_ATTRIBUTE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,RTRIM(LTRIM(Format(TAppr.TOLERANCE,'N5'))) AS TOLERANCE,RTRIM(LTRIM(Format(TAppr.TOLERANCE_PERCENT,'N2'))) AS TOLERANCE_PERCENT,TAppr.MRL_TOL_STATUS_NT,TAppr.MRL_TOL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION ,MR.MRL_ATTRIBUTE_DESCRIPTION  " +
			"From MRL_TOLERANCE TAppr Join MRL_ATTRIBUTES MR ON MR.MRL_ATTRIBUTE = TAppr.MRL_ATTRIBUTE ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MRL_TOLERANCE_PEND TPend Where " + 
			"TAppr.MRL_ATTRIBUTE = TPend.MRL_ATTRIBUTE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.MRL_ATTRIBUTE,TPend.BAL_TYPE_NT, " +
			"TPend.BAL_TYPE,RTRIM(LTRIM(Format(TPend.TOLERANCE,'N5'))) AS TOLERANCE,RTRIM(LTRIM(Format(TPend.TOLERANCE_PERCENT,'N2'))) AS TOLERANCE_PERCENT,TPend.MRL_TOL_STATUS_NT,TPend.MRL_TOL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, MR.MRL_ATTRIBUTE_DESCRIPTION " +
			"From MRL_TOLERANCE_PEND TPend Join MRL_ATTRIBUTES MR ON MR.MRL_ATTRIBUTE = TPend.MRL_ATTRIBUTE ");

		try
		{
			if (ValidationUtil.isValid(dObj.getMrlAttribute()))
			{
				params.addElement("%" + dObj.getMrlAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE) like ?", strBufPending);
			}
			if (dObj.getBalType() != -1)
			{
				params.addElement("%" + dObj.getBalType() + "%" );
				CommonUtils.addToQuery("TAppr.BAL_TYPE like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTolerance()))
			{
				params.addElement(dObj.getTolerance().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.TOLERANCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TOLERANCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTolerancePercent()))
			{
				params.addElement(dObj.getTolerancePercent().replaceAll(",", ""));
				CommonUtils.addToQuery("TAppr.TOLERANCE_PERCENT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TOLERANCE_PERCENT = ?", strBufPending);
			}
			if (dObj.getMrlTolStatus() != -1)
			{
				params.addElement("%" + dObj.getMrlTolStatus()+ "%" );
				CommonUtils.addToQuery("TAppr.MRL_TOL_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_TOL_STATUS like ?", strBufPending);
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

			String orderBy = " Order By MRL_ATTRIBUTE, BAL_TYPE";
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
	public List<MrlToleranceVb> getQueryResultsForReview(MrlToleranceVb dObj, int intStatus){

		List<MrlToleranceVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_ATTRIBUTE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,RTRIM(LTRIM(Format(TAppr.TOLERANCE,'N5'))) AS TOLERANCE,RTRIM(LTRIM(Format(TAppr.TOLERANCE_PERCENT,'N2'))) AS TOLERANCE_PERCENT,TAppr.MRL_TOL_STATUS_NT,TAppr.MRL_TOL_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, MR.MRL_ATTRIBUTE_DESCRIPTION" +
			" From MRL_TOLERANCE TAppr Join MRL_ATTRIBUTES MR ON MR.MRL_ATTRIBUTE = TAppr.MRL_ATTRIBUTE " + 
			"Where TAppr.MRL_ATTRIBUTE = ?  And TAppr.BAL_TYPE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_ATTRIBUTE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,RTRIM(LTRIM(Format(TPend.TOLERANCE,'N5'))) AS TOLERANCE,RTRIM(LTRIM(Format(TPend.TOLERANCE_PERCENT,'N2'))) AS TOLERANCE_PERCENT,TPend.MRL_TOL_STATUS_NT,TPend.MRL_TOL_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, MR.MRL_ATTRIBUTE_DESCRIPTION" +
			" From MRL_TOLERANCE_PEND TPend Join MRL_ATTRIBUTES MR ON MR.MRL_ATTRIBUTE = TPend.MRL_ATTRIBUTE " + 
			"Where TPend.MRL_ATTRIBUTE = ?  And TPend.BAL_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlAttribute());	//[MRL_ATTRIBUTE]
		objParams[1] = new Integer(dObj.getBalType());	//[BAL_TYPE]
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
	protected List<MrlToleranceVb> selectApprovedRecord(MrlToleranceVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MrlToleranceVb> doSelectPendingRecord(MrlToleranceVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MrlTolerance";
		serviceDesc = CommonUtils.getResourceManger().getString("mrlTolerance");
		tableName = "MRL_TOLERANCE";
		childTableName = "MRL_TOLERANCE";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MrlToleranceVb records){return records.getMrlTolStatus();}

	@Override
	protected void setStatus(MrlToleranceVb vObject,int status){vObject.setMrlTolStatus(status);}

	@Override
	protected int doInsertionAppr(MrlToleranceVb vObject){
		String query = "Insert Into MRL_TOLERANCE( " + 
		"MRL_ATTRIBUTE, BAL_TYPE_NT, BAL_TYPE, TOLERANCE, TOLERANCE_PERCENT, MRL_TOL_STATUS_NT, " + 
			" MRL_TOL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlAttribute(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getTolerance(), vObject.getTolerancePercent(), vObject.getMrlTolStatusNt(),
			 vObject.getMrlTolStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MrlToleranceVb vObject){
		String query = "Insert Into MRL_TOLERANCE_PEND( " + 
		"MRL_ATTRIBUTE, BAL_TYPE_NT, BAL_TYPE, TOLERANCE, TOLERANCE_PERCENT, MRL_TOL_STATUS_NT, " + 
			" MRL_TOL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlAttribute(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getTolerance(), vObject.getTolerancePercent(), vObject.getMrlTolStatusNt(),
			 vObject.getMrlTolStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(MrlToleranceVb vObject){
		String query = "Insert Into MRL_TOLERANCE_PEND( " + 
		"MRL_ATTRIBUTE, BAL_TYPE_NT, BAL_TYPE, TOLERANCE, TOLERANCE_PERCENT, MRL_TOL_STATUS_NT, " + 
			" MRL_TOL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMrlAttribute(), vObject.getBalTypeNt(), vObject.getBalType(), 
			 vObject.getTolerance(), vObject.getTolerancePercent(), vObject.getMrlTolStatusNt(), 
			 vObject.getMrlTolStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MrlToleranceVb vObject){
		String query = "Update MRL_TOLERANCE Set " + 
		"BAL_TYPE_NT = ?, TOLERANCE = ?, TOLERANCE_PERCENT = ?, MRL_TOL_STATUS_NT = ?, MRL_TOL_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_ATTRIBUTE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getTolerance(), vObject.getTolerancePercent(),
		 vObject.getMrlTolStatusNt(), vObject.getMrlTolStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlAttribute(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MrlToleranceVb vObject){
		String query = "Update MRL_TOLERANCE_PEND Set " + 
		"BAL_TYPE_NT = ?, TOLERANCE = ?, TOLERANCE_PERCENT = ?, MRL_TOL_STATUS_NT = ?, MRL_TOL_STATUS = ?,"+
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?,"+
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_ATTRIBUTE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getTolerance(), vObject.getTolerancePercent(), 
		 vObject.getMrlTolStatusNt(), vObject.getMrlTolStatus(), vObject.getRecordIndicatorNt(),  
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlAttribute(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MrlToleranceVb vObject){
		String query = "Delete From MRL_TOLERANCE Where " + 
		"MRL_ATTRIBUTE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getMrlAttribute(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MrlToleranceVb vObject){
		String query = "Delete From MRL_TOLERANCE_PEND Where " + 
		"MRL_ATTRIBUTE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getMrlAttribute(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(MrlToleranceVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MRL_ATTRIBUTE:" + vObject.getMrlAttribute();
			strErrMsg =  strErrMsg + " BAL_TYPE:" + vObject.getBalType();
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
	protected String getAuditString(MrlToleranceVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getMrlAttribute() != null)
				strAudit.append(vObject.getMrlAttribute().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalType());
			strAudit.append("!|#");
			strAudit.append(vObject.getTolerance());
			strAudit.append("!|#");
			strAudit.append(vObject.getTolerancePercent());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlTolStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlTolStatus());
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
	public List<MrlToleranceVb> getMrlAttributeDesciption(MrlToleranceVb dObj)
	{
		List<MrlToleranceVb> collTemp = null;
		String query = "SELECT MRL_ATTRIBUTE_DESCRIPTION FROM MRL_ATTRIBUTES WHERE MRL_ATTRIBUTE = '"+dObj.getMrlAttribute()+"'";			
		try
		{
			collTemp = getJdbcTemplate().query(query, getDesciptionMapper());
			return collTemp;
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return null;
		}
	}
}
