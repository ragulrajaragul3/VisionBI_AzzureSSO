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
import com.vision.vb.GLEnrichIdsVb;

public class GLEnrichIdsDao extends AbstractDao<GLEnrichIdsVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				GLEnrichIdsVb glEnrichIdsVb = new GLEnrichIdsVb();
				glEnrichIdsVb = new GLEnrichIdsVb();
				glEnrichIdsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID").trim());
				glEnrichIdsVb.setGlEnrichDescription(rs.getString("GL_ENRICH_DESCRIPTION").trim());
				glEnrichIdsVb.setGlEnrichTypeNt(rs.getInt("GL_ENRICH_TYPE_NT"));
				glEnrichIdsVb.setGlEnrichType(rs.getInt("GL_ENRICH_TYPE"));
				glEnrichIdsVb.setGlEnrichStatusNt(rs.getInt("GL_ENRICH_STATUS_NT"));
				glEnrichIdsVb.setGlEnrichStatus(rs.getInt("GL_ENRICH_STATUS"));
				glEnrichIdsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				glEnrichIdsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				glEnrichIdsVb.setMaker(rs.getLong("MAKER"));
				glEnrichIdsVb.setVerifier(rs.getLong("VERIFIER"));
				glEnrichIdsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				glEnrichIdsVb.setDateCreation(rs.getString("DATE_CREATION"));
				glEnrichIdsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return glEnrichIdsVb;
			}
		};
		return mapper;
	}
	
	public List<GLEnrichIdsVb> getQueryPopupResults(GLEnrichIdsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.GL_ENRICH_ID," +
				"TAppr.GL_ENRICH_DESCRIPTION, TAppr.GL_ENRICH_TYPE_NT," +
				"TAppr.GL_ENRICH_TYPE, TAppr.GL_ENRICH_STATUS_NT," +
				"TAppr.GL_ENRICH_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_ENRICH_IDS TAppr ");
			String strWhereNotExists = new String( " Not Exists (Select * From GL_ENRICH_IDS_PEND TPend" +
				" Where TPend.GL_ENRICH_ID = TAppr.GL_ENRICH_ID) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.GL_ENRICH_ID," +
				"TPend.GL_ENRICH_DESCRIPTION, TPend.GL_ENRICH_TYPE_NT," +
				"TPend.GL_ENRICH_TYPE, TPend.GL_ENRICH_STATUS_NT," +
				"TPend.GL_ENRICH_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_ENRICH_IDS_PEND TPend ");
		try
		{
			
			//check if the column [GL_ENRICH_STATUS] should be included in the query
			if (dObj.getGlEnrichStatus() != -1){
				params.addElement(new Integer(dObj.getGlEnrichStatus()));
				CommonUtils.addToQuery("TAppr.GL_ENRICH_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ENRICH_STATUS = ?", strBufPending);
			}

			//check if the column [GL_ENRICH_TYPE] should be included in the query
			if (dObj.getGlEnrichType() != -1){
				params.addElement(new Integer(dObj.getGlEnrichType()));
				CommonUtils.addToQuery("TAppr.GL_ENRICH_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ENRICH_TYPE = ?", strBufPending);
			}
			
			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId())){
				params.addElement("%" + dObj.getGlEnrichId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.GL_ENRICH_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GL_ENRICH_ID) LIKE ?", strBufPending);
			}

			//check if the column [GL_ENRICH_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichDescription())){
				params.addElement("%" + dObj.getGlEnrichDescription() + "%");
				CommonUtils.addToQuery("TAppr.GL_ENRICH_DESCRIPTION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ENRICH_DESCRIPTION LIKE ?", strBufPending);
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
			String orderBy=" Order By GL_ENRICH_ID ";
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
	public List<GLEnrichIdsVb> getQueryResults(GLEnrichIdsVb dObj, int intStatus){

		List<GLEnrichIdsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.GL_ENRICH_ID," +
				"TAppr.GL_ENRICH_DESCRIPTION, TAppr.GL_ENRICH_TYPE_NT," +
				"TAppr.GL_ENRICH_TYPE, TAppr.GL_ENRICH_STATUS_NT," +
				"TAppr.GL_ENRICH_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_ENRICH_IDS TAppr " + 
				"Where TAppr.GL_ENRICH_ID = ?");
			String strQueryPend = new String("Select TPend.GL_ENRICH_ID," +
				"TPend.GL_ENRICH_DESCRIPTION, TPend.GL_ENRICH_TYPE_NT," +
				"TPend.GL_ENRICH_TYPE, TPend.GL_ENRICH_STATUS_NT," +
				"TPend.GL_ENRICH_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From GL_ENRICH_IDS_PEND TPend " + 
			"Where TPend.GL_ENRICH_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getGlEnrichId());//[VARIABLE]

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
	protected List<GLEnrichIdsVb> selectApprovedRecord(GLEnrichIdsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<GLEnrichIdsVb> doSelectPendingRecord(GLEnrichIdsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(GLEnrichIdsVb records){return records.getGlEnrichStatus();}
	@Override
	protected void setStatus(GLEnrichIdsVb vObject,int status){vObject.setGlEnrichStatus(status);}
	@Override
	protected int doInsertionAppr(GLEnrichIdsVb vObject){
		String query = "Insert Into GL_ENRICH_IDS ( GL_ENRICH_ID, GL_ENRICH_DESCRIPTION, GL_ENRICH_TYPE_NT,"+
			"GL_ENRICH_TYPE, GL_ENRICH_STATUS_NT, GL_ENRICH_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getGlEnrichId(), vObject.getGlEnrichDescription(), vObject.getGlEnrichTypeNt(), vObject.getGlEnrichType(),
				vObject.getGlEnrichStatusNt(), vObject.getGlEnrichStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(GLEnrichIdsVb vObject){
		String query = "Insert Into GL_ENRICH_IDS_PEND ( GL_ENRICH_ID, GL_ENRICH_DESCRIPTION, GL_ENRICH_TYPE_NT,"+
			"GL_ENRICH_TYPE, GL_ENRICH_STATUS_NT, GL_ENRICH_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getGlEnrichId(), vObject.getGlEnrichDescription(), vObject.getGlEnrichTypeNt(), vObject.getGlEnrichType(),
			vObject.getGlEnrichStatusNt(), vObject.getGlEnrichStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int doInsertionPendWithDc(GLEnrichIdsVb vObject){
		String query = "Insert Into GL_ENRICH_IDS_PEND ( GL_ENRICH_ID, GL_ENRICH_DESCRIPTION, GL_ENRICH_TYPE_NT,"+
			"GL_ENRICH_TYPE, GL_ENRICH_STATUS_NT, GL_ENRICH_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR,"+
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getGlEnrichId(), vObject.getGlEnrichDescription(), vObject.getGlEnrichTypeNt(), vObject.getGlEnrichType(),
			vObject.getGlEnrichStatusNt(), vObject.getGlEnrichStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(GLEnrichIdsVb vObject){
		String query = "Update GL_ENRICH_IDS Set GL_ENRICH_DESCRIPTION = ?, GL_ENRICH_TYPE_NT = ?, GL_ENRICH_TYPE = ?, " +
				"GL_ENRICH_STATUS_NT = ?, GL_ENRICH_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " +
				"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where GL_ENRICH_ID = ?";
		Object[] args = {vObject.getGlEnrichDescription(), vObject.getGlEnrichTypeNt(), vObject.getGlEnrichType(),
				vObject.getGlEnrichStatusNt(), vObject.getGlEnrichStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(GLEnrichIdsVb vObject){
		String query = "Update GL_ENRICH_IDS_PEND Set GL_ENRICH_DESCRIPTION = ?, GL_ENRICH_TYPE_NT = ?, GL_ENRICH_TYPE = ?, " +
			"GL_ENRICH_STATUS_NT = ?, GL_ENRICH_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " +
			"INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where GL_ENRICH_ID = ?";
		Object[] args = {vObject.getGlEnrichDescription(), vObject.getGlEnrichTypeNt(), vObject.getGlEnrichType(),
			vObject.getGlEnrichStatusNt(), vObject.getGlEnrichStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(GLEnrichIdsVb vObject){
		String query = "Delete From GL_ENRICH_IDS Where GL_ENRICH_ID = ?";
		Object[] args = {vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(GLEnrichIdsVb vObject){
		String query = "Delete From GL_ENRICH_IDS_PEND Where GL_ENRICH_ID = ?";
		Object[] args = {vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(GLEnrichIdsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			
			strErrMsg =  strErrMsg + "GL_ENRICH_ID:" + vObject.getGlEnrichId();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
			// Return back the error message string
			return strErrMsg;
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(GLEnrichIdsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getGlEnrichId().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getGlEnrichDescription().trim());
		strAudit.append("!|#");
		strAudit.append(vObject.getGlEnrichTypeNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getGlEnrichType());
		strAudit.append("!|#");
		strAudit.append(vObject.getGlEnrichStatusNt());
		strAudit.append("!|#");
		if(vObject.getGlEnrichStatus()== -1)
			vObject.setGlEnrichStatus(0);
		strAudit.append(vObject.getGlEnrichStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator()== -1)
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
		serviceName = "GLEnrichIds";
		serviceDesc = CommonUtils.getResourceManger().getString("glEnrichIds");//"GL Enrich Ids";
		tableName = "GL_ENRICH_IDS";
		childTableName = "GL_ENRICH_IDS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}