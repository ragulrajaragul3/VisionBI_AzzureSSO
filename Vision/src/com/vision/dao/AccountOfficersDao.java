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
import com.vision.vb.AccountOfficersVb;

public class AccountOfficersDao extends AbstractDao<AccountOfficersVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountOfficersVb accountOfficersVb = new AccountOfficersVb();
				accountOfficersVb.setCountry(rs.getString("COUNTRY"));
				accountOfficersVb.setLeBook(rs.getString("LE_BOOK"));
				accountOfficersVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				accountOfficersVb.setAoName(rs.getString("AO_NAME"));
				if(rs.getString("AO_BACK_UP") != null){
					accountOfficersVb.setAoBackUp(rs.getString("AO_BACK_UP"));
				}else{
					accountOfficersVb.setAoBackUp("");
				}
				if(rs.getString("AO_BACK_UP_NAME")!= null){
					accountOfficersVb.setAoBackUpName(rs.getString("AO_BACK_UP_NAME"));	
				}else{
					accountOfficersVb.setAoBackUpName("");
				}
				accountOfficersVb.setVisionOUC(rs.getString("VISION_OUC"));
				accountOfficersVb.setVisionOUCDesc(rs.getString("VISION_OUC_DESC"));
				accountOfficersVb.setAoAttribute1(rs.getString("AO_ATTRIBUTE_1"));
				accountOfficersVb.setAoAttribute1AT(rs.getInt("AO_ATTRIBUTE_1_AT"));
				accountOfficersVb.setAoAttribute2(rs.getString("AO_ATTRIBUTE_2"));
				accountOfficersVb.setAoAttribute2AT(rs.getInt("AO_ATTRIBUTE_2_AT"));
				accountOfficersVb.setAoStatusNt(rs.getInt("AO_STATUS_NT"));
				accountOfficersVb.setAoStatus(rs.getInt("AO_STATUS"));
				accountOfficersVb.setDbStatus(rs.getInt("AO_STATUS"));
				accountOfficersVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				accountOfficersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				accountOfficersVb.setMaker(rs.getLong("MAKER"));
				accountOfficersVb.setVerifier(rs.getLong("VERIFIER"));
				accountOfficersVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				accountOfficersVb.setDateCreation(rs.getString("DATE_CREATION"));
				accountOfficersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return accountOfficersVb;
			}
		};
		return mapper;
	}
	
	public List<AccountOfficersVb> getQueryPopupResults(AccountOfficersVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.ACCOUNT_OFFICER, (Select OUC_DESCRIPTION FROM OUC_CODES OC  WHERE OC.VISION_OUC = TAppr.VISION_OUC ) AS VISION_OUC_DESC , TAppr.AO_NAME," +
				"TAppr.AO_BACK_UP,(select AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK and TAppr.AO_BACK_UP=ACCOUNT_OFFICER) AS AO_BACK_UP_NAME, TAppr.VISION_OUC, TAppr.AO_ATTRIBUTE_1_AT, TAppr.AO_ATTRIBUTE_1, TAppr.AO_ATTRIBUTE_2_AT, TAppr.AO_ATTRIBUTE_2, TAppr.AO_STATUS_NT, TAppr.AO_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ACCOUNT_OFFICERS TAppr ");
			String strWhereNotExists = new String( "Not Exists (Select 'X' From ACCOUNT_OFFICERS_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.ACCOUNT_OFFICER, (Select OUC_DESCRIPTION FROM OUC_CODES OC  WHERE OC.VISION_OUC = TPend.VISION_OUC ) AS VISION_OUC_DESC , " +
				"TPend.AO_NAME, TPend.AO_BACK_UP, (select AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK and TPend.AO_BACK_UP=ACCOUNT_OFFICER)AS AO_BACK_UP_NAME, TPend.VISION_OUC, TPend.AO_ATTRIBUTE_1_AT, TPend.AO_ATTRIBUTE_1, TPend.AO_ATTRIBUTE_2_AT, TPend.AO_ATTRIBUTE_2, TPend.AO_STATUS_NT, TPend.AO_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ACCOUNT_OFFICERS_PEND TPend ");
		try
		{
			
			//check if the column [AO_STATUS] should be included in the query
			if (dObj.getAoStatus() != -1)
			{
				params.addElement(new Integer(dObj.getAoStatus()));
				CommonUtils.addToQuery("TAppr.AO_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AO_STATUS = ?", strBufPending);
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

			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ACCOUNT_OFFICER) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ACCOUNT_OFFICER) LIKE ?", strBufPending);
			}

			//check if the column [AO_NAME] should be included in the query
			if (ValidationUtil.isValid(dObj.getAoName()))
			{
				params.addElement("%" + dObj.getAoName().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.AO_NAME) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AO_NAME) LIKE ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOUC()))
			{
				params.addElement("%" + dObj.getVisionOUC().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}
			
			//check if the column [AO_ATTRIBUTE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getAoAttribute1()) && !"-1".equalsIgnoreCase(dObj.getAoAttribute1()))
			{
				params.addElement(dObj.getAoAttribute1());
				CommonUtils.addToQuery("TAppr.AO_ATTRIBUTE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AO_ATTRIBUTE_1 = ?", strBufPending);
			}
			//check if the column [AO_ATTRIBUTE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getAoAttribute2()) && !"-1".equalsIgnoreCase(dObj.getAoAttribute2()))
			{
				params.addElement(dObj.getAoAttribute2());
				CommonUtils.addToQuery("TAppr.AO_ATTRIBUTE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.AO_ATTRIBUTE_2 = ?", strBufPending);
			}
			
			//check if the column [AO_BACK_UP] should be included in the query
			if (ValidationUtil.isValid(dObj.getAoBackUp())){
				params.addElement("%" + dObj.getAoBackUp().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.AO_BACK_UP) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.AO_BACK_UP) LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, ACCOUNT_OFFICER";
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
	public List<AccountOfficersVb> getQueryResults(AccountOfficersVb dObj, int intStatus){
		setServiceDefaults();
		List<AccountOfficersVb> collTemp = null;
		final int intKeyFieldsCount = 3;

		String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.ACCOUNT_OFFICER, (Select OUC_DESCRIPTION FROM OUC_CODES OC  WHERE OC.VISION_OUC = TAppr.VISION_OUC ) AS VISION_OUC_DESC ,  TAppr.AO_NAME," +
				"TAppr.AO_BACK_UP,(select AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK and TAppr.AO_BACK_UP=ACCOUNT_OFFICER)AS AO_BACK_UP_NAME, " +
				"TAppr.VISION_OUC, TAppr.AO_ATTRIBUTE_1_AT, TAppr.AO_ATTRIBUTE_1, TAppr.AO_ATTRIBUTE_2_AT, TAppr.AO_ATTRIBUTE_2, TAppr.AO_STATUS_NT, TAppr.AO_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ACCOUNT_OFFICERS TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.ACCOUNT_OFFICER = ?");


			String strQueryPend = new String("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.ACCOUNT_OFFICER, (Select OUC_DESCRIPTION FROM OUC_CODES OC  WHERE OC.VISION_OUC = TPend.VISION_OUC ) AS VISION_OUC_DESC ,  TPend.AO_NAME," +
				"TPend.AO_BACK_UP,(select AO_NAME FROM ACCOUNT_OFFICERS WHERE COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK and TPend.AO_BACK_UP=ACCOUNT_OFFICER)AS AO_BACK_UP_NAME," +
				"TPend.VISION_OUC, TPend.AO_ATTRIBUTE_1_AT, TPend.AO_ATTRIBUTE_1, TPend.AO_ATTRIBUTE_2_AT, TPend.AO_ATTRIBUTE_2, TPend.AO_STATUS_NT, TPend.AO_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From ACCOUNT_OFFICERS_PEND TPend " + 
			"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.ACCOUNT_OFFICER = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getAccountOfficer());	//[ACCOUNT_OFFICER]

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
	protected List<AccountOfficersVb> selectApprovedRecord(AccountOfficersVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<AccountOfficersVb> doSelectPendingRecord(AccountOfficersVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(AccountOfficersVb records){return records.getAoStatus();}
	@Override
	protected void setStatus(AccountOfficersVb vObject,int status){vObject.setAoStatus(status);}
	@Override
	protected int doInsertionAppr(AccountOfficersVb vObject){
		String query = "Insert Into ACCOUNT_OFFICERS ( COUNTRY, LE_BOOK, ACCOUNT_OFFICER, AO_NAME, AO_BACK_UP, VISION_OUC, " +
		"AO_ATTRIBUTE_1_AT , AO_ATTRIBUTE_1 , AO_ATTRIBUTE_2_AT , AO_ATTRIBUTE_2 , AO_STATUS_NT, AO_STATUS, RECORD_INDICATOR_NT, " +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer(), vObject.getAoName(),vObject.getAoBackUp(),vObject.getVisionOUC(), vObject.getAoAttribute1AT(),vObject.getAoAttribute1(),
				vObject.getAoAttribute2AT(),vObject.getAoAttribute2(),vObject.getAoStatusNt(),vObject.getAoStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(AccountOfficersVb vObject){
		String query = "Insert Into ACCOUNT_OFFICERS_PEND ( COUNTRY, LE_BOOK, ACCOUNT_OFFICER, AO_NAME, AO_BACK_UP, VISION_OUC, " +
		"AO_ATTRIBUTE_1_AT , AO_ATTRIBUTE_1 , AO_ATTRIBUTE_2_AT , AO_ATTRIBUTE_2 , AO_STATUS_NT, AO_STATUS, RECORD_INDICATOR_NT, " +
		"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer(), vObject.getAoName(),vObject.getAoBackUp(),vObject.getVisionOUC(), vObject.getAoAttribute1AT(),vObject.getAoAttribute1(),
				vObject.getAoAttribute2AT(),vObject.getAoAttribute2(),vObject.getAoStatusNt(),vObject.getAoStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(AccountOfficersVb vObject){
		String query = "Insert Into ACCOUNT_OFFICERS_PEND ( COUNTRY, LE_BOOK, ACCOUNT_OFFICER, AO_NAME, AO_BACK_UP, VISION_OUC, " +
				"AO_ATTRIBUTE_1_AT , AO_ATTRIBUTE_1 , AO_ATTRIBUTE_2_AT , AO_ATTRIBUTE_2 , AO_STATUS_NT, AO_STATUS, RECORD_INDICATOR_NT, " +
				"RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
				"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer(), vObject.getAoName(),vObject.getAoBackUp(),vObject.getVisionOUC(),
				vObject.getAoAttribute1AT(),vObject.getAoAttribute1(),
				vObject.getAoAttribute2AT(),vObject.getAoAttribute2(),vObject.getAoStatusNt(),vObject.getAoStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(AccountOfficersVb vObject){
		String query = "Update ACCOUNT_OFFICERS Set AO_NAME = ?, AO_BACK_UP = ?, VISION_OUC = ? , AO_ATTRIBUTE_1_AT = ? , " +
		"AO_ATTRIBUTE_1 = ? , AO_ATTRIBUTE_2_AT = ? , AO_ATTRIBUTE_2 = ? , AO_STATUS_NT = ?, AO_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_OFFICER = ?";
		Object[] args = {vObject.getAoName(),vObject.getAoBackUp(),vObject.getVisionOUC(), vObject.getAoAttribute1AT(),vObject.getAoAttribute1(),
			vObject.getAoAttribute2AT(),vObject.getAoAttribute2(),vObject.getAoStatusNt(),vObject.getAoStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(AccountOfficersVb vObject){
		String query = "Update ACCOUNT_OFFICERS_PEND Set AO_NAME = ?, AO_BACK_UP = ?, VISION_OUC = ? , AO_ATTRIBUTE_1_AT = ? , " +
				"AO_ATTRIBUTE_1 = ? , AO_ATTRIBUTE_2_AT = ? , AO_ATTRIBUTE_2 = ? , AO_STATUS_NT = ?, AO_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
				"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
				"Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_OFFICER = ?";
		Object[] args = {vObject.getAoName(),vObject.getAoBackUp(),vObject.getVisionOUC(), vObject.getAoAttribute1AT(),vObject.getAoAttribute1(),
				vObject.getAoAttribute2AT(),vObject.getAoAttribute2(),vObject.getAoStatusNt(),vObject.getAoStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AccountOfficersVb vObject){
		String query = "Delete From ACCOUNT_OFFICERS Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_OFFICER = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(AccountOfficersVb vObject){
		String query = "Delete From ACCOUNT_OFFICERS_PEND Where COUNTRY = ? AND LE_BOOK = ? AND ACCOUNT_OFFICER = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getAccountOfficer()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AccountOfficersVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",ACCOUNT_OFFICER:" + vObject.getAccountOfficer();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(AccountOfficersVb vObject){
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

			if(vObject.getAccountOfficer() != null && !vObject.getAccountOfficer().equalsIgnoreCase(""))
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAoName() != null && !vObject.getAoName().equalsIgnoreCase(""))
				strAudit.append(vObject.getAoName().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAoBackUp() != null && !vObject.getAoBackUp().equalsIgnoreCase(""))
				strAudit.append(vObject.getAoBackUp().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getAoStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getAoStatus());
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
			strAudit.append(vObject.getAoAttribute1AT());
			strAudit.append("!|#");
			if(vObject.getAoAttribute1() != null &&  !vObject.getAoAttribute1().equalsIgnoreCase(""))
				strAudit.append(vObject.getAoAttribute1().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getAoAttribute2AT());
			strAudit.append("!|#");
			if(vObject.getAoAttribute2() != null &&  !vObject.getAoAttribute2().equalsIgnoreCase(""))
				strAudit.append(vObject.getAoAttribute2().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getVisionOUC() != null &&  !vObject.getVisionOUC().equalsIgnoreCase(""))
				strAudit.append(vObject.getVisionOUC().trim());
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
		serviceName = "AccountOfficers";
		serviceDesc = CommonUtils.getResourceManger().getString("accountOfficers");
		tableName = "ACCOUNT_OFFICERS";
		childTableName = "ACCOUNT_OFFICERS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(AccountOfficersVb accountOfficerVb){
		return getBuildModuleStatus(accountOfficerVb.getCountry(), accountOfficerVb.getLeBook());
	}
}