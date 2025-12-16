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
import com.vision.vb.PoolCodesVb;

public class PoolCodesDao extends AbstractDao<PoolCodesVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PoolCodesVb poolCodesVb = new PoolCodesVb();
				poolCodesVb.setCountry(rs.getString("COUNTRY"));
				poolCodesVb.setLeBook(rs.getString("LE_BOOK"));
				poolCodesVb.setPoolCode(rs.getString("POOL_CODE"));
				poolCodesVb.setPoolCodeDescription(rs.getString("POOL_CODE_DESCRIPTION"));
				poolCodesVb.setPoolCodeStatusNt(rs.getInt("POOL_CODE_STATUS_NT"));
				poolCodesVb.setPoolCodeStatus(rs.getInt("POOL_CODE_STATUS"));
				poolCodesVb.setDbStatus(rs.getInt("POOL_CODE_STATUS"));
				poolCodesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				poolCodesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				poolCodesVb.setMaker(rs.getLong("MAKER"));
				poolCodesVb.setVerifier(rs.getLong("VERIFIER"));
				poolCodesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				poolCodesVb.setDateCreation(rs.getString("DATE_CREATION"));
				poolCodesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return poolCodesVb;
			}
		};
		return mapper;
	}
	
	public List<PoolCodesVb> getQueryPopupResults(PoolCodesVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.POOL_CODE, TAppr.POOL_CODE_DESCRIPTION," +
				"TAppr.POOL_CODE_STATUS_NT, TAppr.POOL_CODE_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From POOL_CODES TAppr  ");
			String strWhereNotExists = new String( "  Not Exists (Select * From POOL_CODES_PEND TPend " +
				"  Where TPend.COUNTRY = TAppr.COUNTRY  And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.POOL_CODE = TAppr.POOL_CODE) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.POOL_CODE, TPend.POOL_CODE_DESCRIPTION," +
				"TPend.POOL_CODE_STATUS_NT, TPend.POOL_CODE_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From POOL_CODES_PEND TPend ");
		try
		{
			
			//check if the column [POOL_CODE_STATUS] should be included in the query
			if (dObj.getPoolCodeStatus() != -1)
			{
				params.addElement(new Integer(dObj.getPoolCodeStatus()));
				CommonUtils.addToQuery("TAppr.POOL_CODE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POOL_CODE_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}

			//check if the column [POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.POOL_CODE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POOL_CODE) LIKE ?", strBufPending);
			}

			//check if the column [POOL_CODE_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getPoolCodeDescription()))
			{
				params.addElement("%" + dObj.getPoolCodeDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.POOL_CODE_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.POOL_CODE_DESCRIPTION) LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, POOL_CODE";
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
	public List<PoolCodesVb> getQueryResults(PoolCodesVb dObj, int intStatus){

		List<PoolCodesVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.POOL_CODE, TAppr.POOL_CODE_DESCRIPTION," +
				"TAppr.POOL_CODE_STATUS_NT, TAppr.POOL_CODE_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From POOL_CODES TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.POOL_CODE = ?");
		String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.POOL_CODE, TPend.POOL_CODE_DESCRIPTION," +
				"TPend.POOL_CODE_STATUS_NT, TPend.POOL_CODE_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From POOL_CODES_PEND TPend " + 
				"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.POOL_CODE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getPoolCode());	//[POOL_CODE]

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
	protected List<PoolCodesVb> selectApprovedRecord(PoolCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<PoolCodesVb> doSelectPendingRecord(PoolCodesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(PoolCodesVb records){return records.getPoolCodeStatus();}
	@Override
	protected void setStatus(PoolCodesVb vObject,int status){vObject.setPoolCodeStatus(status);}
	@Override
	protected int doInsertionAppr(PoolCodesVb vObject){
		String query = "Insert Into POOL_CODES ( COUNTRY, LE_BOOK, POOL_CODE, POOL_CODE_DESCRIPTION, POOL_CODE_STATUS_NT, POOL_CODE_STATUS, RECORD_INDICATOR_NT, " +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode(), vObject.getPoolCodeDescription(),
				vObject.getPoolCodeStatusNt(),vObject.getPoolCodeStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(PoolCodesVb vObject){
		String query = "Insert Into POOL_CODES_PEND ( COUNTRY, LE_BOOK, POOL_CODE, POOL_CODE_DESCRIPTION, POOL_CODE_STATUS_NT, POOL_CODE_STATUS, RECORD_INDICATOR_NT, " +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode(), vObject.getPoolCodeDescription(),
				vObject.getPoolCodeStatusNt(),vObject.getPoolCodeStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(PoolCodesVb vObject){
		String query = "Insert Into POOL_CODES_PEND ( COUNTRY, LE_BOOK, POOL_CODE, POOL_CODE_DESCRIPTION, POOL_CODE_STATUS_NT, POOL_CODE_STATUS, RECORD_INDICATOR_NT, " +
				"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode(), vObject.getPoolCodeDescription(),
				vObject.getPoolCodeStatusNt(),vObject.getPoolCodeStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(PoolCodesVb vObject){
		String query = "Update POOL_CODES Set POOL_CODE_DESCRIPTION = ?, POOL_CODE_STATUS_NT = ?, POOL_CODE_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND POOL_CODE = ?";
		Object[] args = {vObject.getPoolCodeDescription(), vObject.getPoolCodeStatusNt(),vObject.getPoolCodeStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(PoolCodesVb vObject){
		String query = "Update POOL_CODES_PEND Set POOL_CODE_DESCRIPTION = ?, POOL_CODE_STATUS_NT = ?, POOL_CODE_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
				"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
				"Where COUNTRY = ? AND LE_BOOK = ? AND POOL_CODE = ?";
		Object[] args = {vObject.getPoolCodeDescription(),vObject.getPoolCodeStatusNt(),vObject.getPoolCodeStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(PoolCodesVb vObject){
		String query = "Delete From POOL_CODES Where COUNTRY = ? AND LE_BOOK = ? AND POOL_CODE = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(PoolCodesVb vObject){
		String query = "Delete From POOL_CODES_PEND Where COUNTRY = ? AND LE_BOOK = ? AND POOL_CODE = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getPoolCode()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(PoolCodesVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",POOL_CODE:" + vObject.getPoolCode();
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
	protected String getAuditString(PoolCodesVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if((vObject.getCountry() != null) && !vObject.getCountry().equalsIgnoreCase(""))
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null && !vObject.getLeBook().equalsIgnoreCase(""))
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPoolCode() != null && !vObject.getPoolCode().equalsIgnoreCase(""))
				strAudit.append(vObject.getPoolCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPoolCodeDescription() != null && !vObject.getPoolCodeDescription().equalsIgnoreCase(""))
				strAudit.append(vObject.getPoolCodeDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getPoolCodeStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getPoolCodeStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if( vObject.getRecordIndicator() == -1){
				vObject.setRecordIndicator(0);
			}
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

			if(vObject.getDateCreation() != null &&  !vObject.getDateCreation().equalsIgnoreCase(""))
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "PoolCodes";
		serviceDesc = CommonUtils.getResourceManger().getString("poolCodes");//"Pool Codes";
		tableName = "POOL_CODES";
		childTableName = "POOL_CODES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(PoolCodesVb accountOfficerVb){
		return getBuildModuleStatus(accountOfficerVb.getCountry(), accountOfficerVb.getLeBook());
	}
}