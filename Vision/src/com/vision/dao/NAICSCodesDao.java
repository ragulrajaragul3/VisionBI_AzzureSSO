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
import com.vision.vb.NAICSCodesVb;

public class NAICSCodesDao extends AbstractDao<NAICSCodesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				NAICSCodesVb naicsCodesVb = new NAICSCodesVb();
				naicsCodesVb.setNaicsCode(rs.getString("NAICS_CODE"));
				naicsCodesVb.setNaicsDescription(rs.getString("NAICS_DESCRIPTION"));
				naicsCodesVb.setManagementIndustryCodeNt(rs.getInt("MANAGEMENT_INDUSTRY_CODE_NT"));
				naicsCodesVb.setManagementIndustryCode(rs.getInt("MANAGEMENT_INDUSTRY_CODE"));
				naicsCodesVb.setNaicsAttribute1At(rs.getInt("NAICS_ATTRIBUTE_1_AT"));
				naicsCodesVb.setNaicsAttribute1(rs.getString("NAICS_ATTRIBUTE_1"));
				naicsCodesVb.setNaicsAttribute2At(rs.getInt("NAICS_ATTRIBUTE_2_AT"));
				naicsCodesVb.setNaicsAttribute2(rs.getString("NAICS_ATTRIBUTE_2"));
				naicsCodesVb.setNaicsStatusNt(rs.getInt("NAICS_STATUS_NT"));
				naicsCodesVb.setNaicsStatus(rs.getInt("NAICS_STATUS"));
				naicsCodesVb.setDbStatus(rs.getInt("NAICS_STATUS"));
				naicsCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				naicsCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				naicsCodesVb.setMaker(rs.getLong("MAKER"));
				naicsCodesVb.setVerifier(rs.getLong("VERIFIER"));
				naicsCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				naicsCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				naicsCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return naicsCodesVb;
			}
		};
		return mapper;
	}
	
	public List<NAICSCodesVb> getQueryPopupResults(NAICSCodesVb dObj){
		
		Vector<Object> params =  new Vector<Object>();
		StringBuffer strBufApprove  = new StringBuffer("Select TAppr.NAICS_CODE," +
				"TAppr.NAICS_DESCRIPTION, TAppr.MANAGEMENT_INDUSTRY_CODE_NT," +
				"TAppr.MANAGEMENT_INDUSTRY_CODE, TAppr.NAICS_ATTRIBUTE_1_AT," +
				"TAppr.NAICS_ATTRIBUTE_1, TAppr.NAICS_ATTRIBUTE_2_AT," +
				"TAppr.NAICS_ATTRIBUTE_2, TAppr.NAICS_STATUS_NT," +
				"TAppr.NAICS_STATUS, TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From NAICS_CODES TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From NAICS_CODES_PEND TPend" +
				"  Where TPend.NAICS_CODE = TAppr.NAICS_CODE) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.NAICS_CODE," +
				"TPend.NAICS_DESCRIPTION, TPend.MANAGEMENT_INDUSTRY_CODE_NT," +
				"TPend.MANAGEMENT_INDUSTRY_CODE, TPend.NAICS_ATTRIBUTE_1_AT," +
				"TPend.NAICS_ATTRIBUTE_1, TPend.NAICS_ATTRIBUTE_2_AT," +
				"TPend.NAICS_ATTRIBUTE_2, TPend.NAICS_STATUS_NT," +
				"TPend.NAICS_STATUS, TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From NAICS_CODES_PEND TPend ");
		try
		{
			
			//check if the column [NAICS_STATUS] should be included in the query
			if (dObj.getNaicsStatus() != -1){
				params.addElement(new Integer(dObj.getNaicsStatus()));
				CommonUtils.addToQuery("TAppr.NAICS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NAICS_STATUS = ?", strBufPending);
			}

			//check if the column [NAICS_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getNaicsCode())){
				params.addElement(new Integer(dObj.getNaicsCode()));
				CommonUtils.addToQuery("TAppr.NAICS_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NAICS_CODE = ?", strBufPending);
			}

			//check if the column [NAICS_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getNaicsDescription())){
				params.addElement("%" + dObj.getNaicsDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.NAICS_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.NAICS_DESCRIPTION) LIKE ?", strBufPending);
			}

			//check if the column [MANAGEMENT_INDUSTRY_CODE] should be included in the query
			if (dObj.getManagementIndustryCode() != -1)
			{
				params.addElement(new Integer(dObj.getManagementIndustryCode()));
				CommonUtils.addToQuery("TAppr.MANAGEMENT_INDUSTRY_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MANAGEMENT_INDUSTRY_CODE = ?", strBufPending);
			}

			//check if the column [NAICS_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getNaicsAttribute1()) && !"-1".equalsIgnoreCase(dObj.getNaicsAttribute1()))
			{
				params.addElement("%" + dObj.getNaicsAttribute1() + "%");
				CommonUtils.addToQuery("TAppr.NAICS_ATTRIBUTE_1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NAICS_ATTRIBUTE_1 LIKE ?", strBufPending);
			}

			//check if the column [NAICS_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getNaicsAttribute2()) && !"-1".equalsIgnoreCase(dObj.getNaicsAttribute2()))
			{
				params.addElement("%" + dObj.getNaicsAttribute2() + "%");
				CommonUtils.addToQuery("TAppr.NAICS_ATTRIBUTE_2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NAICS_ATTRIBUTE_2 LIKE ?", strBufPending);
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
			String orderBy=" Order By NAICS_CODE ";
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
	public List<NAICSCodesVb> getQueryResults(NAICSCodesVb dObj, int intStatus){

		List<NAICSCodesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.NAICS_CODE," +
				"TAppr.NAICS_DESCRIPTION, TAppr.MANAGEMENT_INDUSTRY_CODE_NT," +
				"TAppr.MANAGEMENT_INDUSTRY_CODE, TAppr.NAICS_ATTRIBUTE_1_AT," +
				"TAppr.NAICS_ATTRIBUTE_1, TAppr.NAICS_ATTRIBUTE_2_AT," +
				"TAppr.NAICS_ATTRIBUTE_2, TAppr.NAICS_STATUS_NT," +
				"TAppr.NAICS_STATUS, TAppr.INTERNAL_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From NAICS_CODES TAppr " + 
				"Where TAppr.NAICS_CODE = ?");
		String strQueryPend = new String("Select TPend.NAICS_CODE," +
				"TPend.NAICS_DESCRIPTION, TPend.MANAGEMENT_INDUSTRY_CODE_NT," +
				"TPend.MANAGEMENT_INDUSTRY_CODE, TPend.NAICS_ATTRIBUTE_1_AT," +
				"TPend.NAICS_ATTRIBUTE_1, TPend.NAICS_ATTRIBUTE_2_AT," +
				"TPend.NAICS_ATTRIBUTE_2, TPend.NAICS_STATUS_NT," +
				"TPend.NAICS_STATUS, TPend.INTERNAL_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From NAICS_CODES_PEND TPend " + 
				"Where TPend.NAICS_CODE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getNaicsCode();//[NAICS_CODE]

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
	protected List<NAICSCodesVb> selectApprovedRecord(NAICSCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<NAICSCodesVb> doSelectPendingRecord(NAICSCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(NAICSCodesVb records){return records.getNaicsStatus();}
	@Override
	protected void setStatus(NAICSCodesVb vObject,int status){vObject.setNaicsStatus(status);}
	@Override
	protected int doInsertionAppr(NAICSCodesVb vObject){
		String query = "Insert Into NAICS_CODES ( NAICS_CODE, NAICS_DESCRIPTION, MANAGEMENT_INDUSTRY_CODE_NT, "+
			"MANAGEMENT_INDUSTRY_CODE, NAICS_ATTRIBUTE_1_AT, NAICS_ATTRIBUTE_1, NAICS_ATTRIBUTE_2_AT, "+
			"NAICS_ATTRIBUTE_2, NAICS_STATUS_NT, NAICS_STATUS, INTERNAL_STATUS, RECORD_INDICATOR_NT, "+
			"RECORD_INDICATOR, MAKER, VERIFIER, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getNaicsCode(),vObject.getNaicsDescription(), vObject.getManagementIndustryCodeNt(),vObject.getManagementIndustryCode(), 
			vObject.getNaicsAttribute1At(),vObject.getNaicsAttribute1(),vObject.getNaicsAttribute2At(),vObject.getNaicsAttribute2(), 
			vObject.getNaicsStatusNt(),vObject.getNaicsStatus(), vObject.getInternalStatus() , vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier()};  
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(NAICSCodesVb vObject){
		String query = "Insert Into NAICS_CODES_PEND ( NAICS_CODE, NAICS_DESCRIPTION, MANAGEMENT_INDUSTRY_CODE_NT, "+
			"MANAGEMENT_INDUSTRY_CODE, NAICS_ATTRIBUTE_1_AT, NAICS_ATTRIBUTE_1, NAICS_ATTRIBUTE_2_AT, "+
			"NAICS_ATTRIBUTE_2, NAICS_STATUS_NT, NAICS_STATUS, INTERNAL_STATUS, RECORD_INDICATOR_NT, "+
			"RECORD_INDICATOR, MAKER, VERIFIER, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getNaicsCode(),vObject.getNaicsDescription(), vObject.getManagementIndustryCodeNt(),vObject.getManagementIndustryCode(), 
			vObject.getNaicsAttribute1At(),vObject.getNaicsAttribute1(),vObject.getNaicsAttribute2At(),vObject.getNaicsAttribute2(), 
			vObject.getNaicsStatusNt(),vObject.getNaicsStatus(), vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier()};  
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(NAICSCodesVb vObject){
		String query = "Insert Into NAICS_CODES_PEND ( NAICS_CODE, NAICS_DESCRIPTION, MANAGEMENT_INDUSTRY_CODE_NT, "+
			"MANAGEMENT_INDUSTRY_CODE, NAICS_ATTRIBUTE_1_AT, NAICS_ATTRIBUTE_1, NAICS_ATTRIBUTE_2_AT, "+
			"NAICS_ATTRIBUTE_2, NAICS_STATUS_NT, NAICS_STATUS, RECORD_INDICATOR_NT, "+
			"RECORD_INDICATOR, MAKER, VERIFIER,INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getNaicsCode(),vObject.getNaicsDescription(), vObject.getManagementIndustryCodeNt(),vObject.getManagementIndustryCode(), 
			vObject.getNaicsAttribute1At(),vObject.getNaicsAttribute1(),vObject.getNaicsAttribute2At(),vObject.getNaicsAttribute2(), 
			vObject.getNaicsStatusNt(),vObject.getNaicsStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(NAICSCodesVb vObject){
		String query = "Update NAICS_CODES Set NAICS_DESCRIPTION = ?, MANAGEMENT_INDUSTRY_CODE_NT = ?, "+
			"MANAGEMENT_INDUSTRY_CODE = ?, NAICS_ATTRIBUTE_1_AT = ?, NAICS_ATTRIBUTE_1 = ?, "+
			"NAICS_ATTRIBUTE_2_AT = ?, NAICS_ATTRIBUTE_2 = ?, NAICS_STATUS_NT = ?, NAICS_STATUS = ?, "+
			"INTERNAL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate() Where NAICS_CODE = ?";
		Object[] args = {vObject.getNaicsDescription(),vObject.getManagementIndustryCodeNt(),vObject.getManagementIndustryCode(), 
			vObject.getNaicsAttribute1At(),vObject.getNaicsAttribute1(),vObject.getNaicsAttribute2At(),vObject.getNaicsAttribute2(), 
			vObject.getNaicsStatusNt(),vObject.getNaicsStatus(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getNaicsCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(NAICSCodesVb vObject){
		String query = "Update NAICS_CODES_PEND Set NAICS_DESCRIPTION = ?, MANAGEMENT_INDUSTRY_CODE_NT = ?, "+
			"MANAGEMENT_INDUSTRY_CODE = ?, NAICS_ATTRIBUTE_1_AT = ?, NAICS_ATTRIBUTE_1 = ?, "+
			"NAICS_ATTRIBUTE_2_AT = ?, NAICS_ATTRIBUTE_2 = ?, NAICS_STATUS_NT = ?, NAICS_STATUS = ?, "+
			"INTERNAL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate() Where NAICS_CODE = ?";
		Object[] args = {vObject.getNaicsDescription(),vObject.getManagementIndustryCodeNt(),vObject.getManagementIndustryCode(), 
			vObject.getNaicsAttribute1At(),vObject.getNaicsAttribute1(),vObject.getNaicsAttribute2At(),vObject.getNaicsAttribute2(), 
			vObject.getNaicsStatusNt(),vObject.getNaicsStatus(), vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getNaicsCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(NAICSCodesVb vObject){
		String query = "Delete From NAICS_CODES Where NAICS_CODE = ?";
		Object[] args = {vObject.getNaicsCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(NAICSCodesVb vObject){
		String query = "Delete From NAICS_CODES_PEND Where NAICS_CODE = ?";
		Object[] args = {vObject.getNaicsCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(NAICSCodesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "NAICS_CODE: " + vObject.getNaicsCode();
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
	protected String getAuditString(NAICSCodesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getNaicsCode());
		strAudit.append("!|#");
		if(vObject.getNaicsDescription() != null && !vObject.getNaicsDescription().equalsIgnoreCase(""))
			strAudit.append(vObject.getNaicsDescription().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getManagementIndustryCodeNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getManagementIndustryCode());
		strAudit.append("!|#");
		strAudit.append(vObject.getNaicsAttribute1At());
		strAudit.append("!|#");
		if(vObject.getNaicsAttribute1() != null && !vObject.getNaicsAttribute1().equalsIgnoreCase(""))
			strAudit.append(vObject.getNaicsAttribute1().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getNaicsAttribute2At());
		strAudit.append("!|#");
		if(vObject.getNaicsAttribute2() != null && !vObject.getNaicsAttribute2().equalsIgnoreCase(""))
			strAudit.append(vObject.getNaicsAttribute2().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getNaicsStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getNaicsStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
		{vObject.setRecordIndicator(0);}
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase(""))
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
		serviceName = "NAICS Codes";
		serviceDesc = CommonUtils.getResourceManger().getString("naicsCodes");//"NAICS Codes";
		tableName = "NAICS_CODES";
		childTableName = "NAICS_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}