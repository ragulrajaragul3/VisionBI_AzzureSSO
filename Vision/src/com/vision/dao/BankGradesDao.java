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
import com.vision.vb.BankGradesVb;

public class BankGradesDao extends AbstractDao<BankGradesVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BankGradesVb bankGradesVb = new BankGradesVb();
				bankGradesVb.setGradeCode(rs.getString("GRADE_CODE"));
				bankGradesVb.setGradeDescription(rs.getString("GRADE_DESCRIPTION"));
				bankGradesVb.setGradeSequence(rs.getString("GRADE_SEQUENCE"));
				bankGradesVb.setGradeStatusNt(rs.getInt("GRADE_STATUS_NT"));
				bankGradesVb.setGradeStatus(rs.getInt("GRADE_STATUS"));
				bankGradesVb.setDbStatus(rs.getInt("GRADE_STATUS"));
				bankGradesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				bankGradesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				bankGradesVb.setMaker(rs.getInt("MAKER"));
				bankGradesVb.setVerifier(rs.getInt("VERIFIER"));
				bankGradesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				bankGradesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				bankGradesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return bankGradesVb;
			}
		};
		return mapper;
	}

	public List<BankGradesVb> getQueryResults(BankGradesVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.GRADE_CODE,TAppr.GRADE_DESCRIPTION, " + 
			"TAppr.GRADE_SEQUENCE,TAppr.GRADE_STATUS_NT,TAppr.GRADE_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From BANK_GRADES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From BANK_GRADES_PEND TPend Where " + 
			"TAppr.GRADE_CODE = TPend.GRADE_CODE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.GRADE_CODE,TPend.GRADE_DESCRIPTION, " + 
			"TPend.GRADE_SEQUENCE,TPend.GRADE_STATUS_NT,TPend.GRADE_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From BANK_GRADES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getGradeCode()))
			{
				params.addElement("%" + dObj.getGradeCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GRADE_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GRADE_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGradeDescription()))
			{
				params.addElement("%" + dObj.getGradeDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GRADE_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.GRADE_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getGradeSequence()))
			{
				params.addElement(dObj.getGradeSequence());
				CommonUtils.addToQuery("TAppr.GRADE_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GRADE_SEQUENCE = ?", strBufPending);
			}
			if (dObj.getGradeStatus() != -1)
			{
				params.addElement(dObj.getGradeStatus());
				CommonUtils.addToQuery("TAppr.GRADE_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GRADE_STATUS like ?", strBufPending);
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

			String orderBy = " Order By GRADE_CODE";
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

	public List<BankGradesVb> getQueryResultsForReview(BankGradesVb dObj, int intStatus){

		List<BankGradesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.GRADE_CODE,TAppr.GRADE_DESCRIPTION, " + 
			"TAppr.GRADE_SEQUENCE,TAppr.GRADE_STATUS_NT,TAppr.GRADE_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From BANK_GRADES TAppr " + 
			"Where TAppr.GRADE_CODE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.GRADE_CODE,TPend.GRADE_DESCRIPTION, " + 
			"TPend.GRADE_SEQUENCE,TPend.GRADE_STATUS_NT,TPend.GRADE_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From BANK_GRADES_PEND TPend " + 
			"Where TPend.GRADE_CODE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getGradeCode());	//[GRADE_CODE]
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
	protected List<BankGradesVb> selectApprovedRecord(BankGradesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<BankGradesVb> doSelectPendingRecord(BankGradesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "BankGrades";
		serviceDesc = CommonUtils.getResourceManger().getString("bankGrades");//"Bank Grades";
		tableName = "BANK_GRADES";
		childTableName = "BANK_GRADES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(BankGradesVb records){return records.getGradeStatus();}

	@Override
	protected void setStatus(BankGradesVb vObject,int status){vObject.setGradeStatus(status);}

	@Override
	protected int doInsertionAppr(BankGradesVb vObject){
		String query = "Insert Into BANK_GRADES( " + 
		"GRADE_CODE, GRADE_DESCRIPTION, GRADE_SEQUENCE, GRADE_STATUS_NT, GRADE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getGradeCode(), vObject.getGradeDescription(), vObject.getGradeSequence(),
			 vObject.getGradeStatusNt(), vObject.getGradeStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(BankGradesVb vObject){
		String query = "Insert Into BANK_GRADES_PEND( " + 
		"GRADE_CODE, GRADE_DESCRIPTION, GRADE_SEQUENCE, GRADE_STATUS_NT, GRADE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getGradeCode(), vObject.getGradeDescription(), vObject.getGradeSequence(),
			 vObject.getGradeStatusNt(), vObject.getGradeStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(BankGradesVb vObject){
		String query = "Insert Into BANK_GRADES_PEND( " + 
		"GRADE_CODE, GRADE_DESCRIPTION, GRADE_SEQUENCE, GRADE_STATUS_NT, GRADE_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getGradeCode(), vObject.getGradeDescription(), vObject.getGradeSequence(), 
			 vObject.getGradeStatusNt(), vObject.getGradeStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(BankGradesVb vObject){
		String query = "Update BANK_GRADES Set " + 
		"GRADE_DESCRIPTION = ?, GRADE_SEQUENCE = ?, GRADE_STATUS_NT = ?, GRADE_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where GRADE_CODE = ? ";

		Object args[] = {vObject.getGradeDescription(), vObject.getGradeSequence(), vObject.getGradeStatusNt(),
		 vObject.getGradeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getGradeCode()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(BankGradesVb vObject){
		String query = "Update BANK_GRADES_PEND Set " + 
		"GRADE_DESCRIPTION = ?, GRADE_SEQUENCE = ?, GRADE_STATUS_NT = ?, GRADE_STATUS = ?, " +
		"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		"DATE_LAST_MODIFIED = GetDate() " + 
		"Where GRADE_CODE = ? ";

		Object args[] = {vObject.getGradeDescription(), vObject.getGradeSequence(), vObject.getGradeStatusNt(),  
		 vObject.getGradeStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getGradeCode()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(BankGradesVb vObject){
		String query = "Delete From BANK_GRADES Where " + 
		"GRADE_CODE = ? " ;

		Object args[] = {vObject.getGradeCode()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(BankGradesVb vObject){
		String query = "Delete From BANK_GRADES_PEND Where " + 
		"GRADE_CODE = ? " ;

		Object args[] = {vObject.getGradeCode()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(BankGradesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " GRADE_CODE:" + vObject.getGradeCode();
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
	protected String getAuditString(BankGradesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getGradeCode() != null)
				strAudit.append(vObject.getGradeCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGradeDescription() != null)
				strAudit.append(vObject.getGradeDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGradeSequence());
			strAudit.append("!|#");
			strAudit.append(vObject.getGradeStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getGradeStatus());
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
