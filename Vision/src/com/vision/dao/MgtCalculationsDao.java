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
import com.vision.vb.MgtCalculationsVb;
import com.vision.vb.MgtLinesVb;

public class MgtCalculationsDao extends AbstractDao<MgtCalculationsVb> {

	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtCalculationsVb mgtCalculationsVb = new MgtCalculationsVb();
				mgtCalculationsVb.setMgtLineLevel(rs.getInt("MGT_LINE_LEVEL"));
				mgtCalculationsVb.setMgtLine(rs.getString("MGT_LINE"));
				mgtCalculationsVb.setMgtSequence(rs.getInt("MGT_SEQUENCE"));
				mgtCalculationsVb.setOperand(rs.getString("OPERAND"));
				mgtCalculationsVb.setMgtLineStart(rs.getString("MGT_LINE_START"));
				mgtCalculationsVb.setMgtLineEnd(rs.getString("MGT_LINE_END"));
				mgtCalculationsVb.setMgtCalcStatusNt(rs.getInt("MGT_CALC_STATUS_NT"));
				mgtCalculationsVb.setMgtCalcStatus(rs.getInt("MGT_CALC_STATUS"));
				mgtCalculationsVb.setDbStatus(rs.getInt("MGT_CALC_STATUS"));
				mgtCalculationsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mgtCalculationsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtCalculationsVb.setMaker(rs.getInt("MAKER"));
				mgtCalculationsVb.setVerifier(rs.getInt("VERIFIER"));
				mgtCalculationsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mgtCalculationsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtCalculationsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtCalculationsVb;
			}
		};
		return mapper;
	}
	public List<MgtCalculationsVb> getQueryResults(MgtCalculationsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MGT_LINE_LEVEL,TAppr.MGT_LINE, " + 
			"TAppr.MGT_SEQUENCE,TAppr.OPERAND,TAppr.MGT_LINE_START,TAppr.MGT_LINE_END,TAppr.MGT_CALC_STATUS_NT, " + 
			"TAppr.MGT_CALC_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MGT_CALCULATIONS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MGT_CALCULATIONS_PEND TPend Where " + 
			"TAppr.MGT_LINE = TPend.MGT_LINE " + 
			"And TAppr.MGT_SEQUENCE = TPend.MGT_SEQUENCE)");

		StringBuffer strBufPending = new StringBuffer("Select TPend.MGT_LINE_LEVEL,TPend.MGT_LINE, " + 
			"TPend.MGT_SEQUENCE,TPend.OPERAND,TPend.MGT_LINE_START,TPend.MGT_LINE_END,TPend.MGT_CALC_STATUS_NT, " + 
			"TPend.MGT_CALC_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MGT_CALCULATIONS_PEND TPend ");

		try
		{
			if (dObj.getMgtLineLevel() != -1)
			{
				params.addElement(dObj.getMgtLineLevel());
				CommonUtils.addToQuery("TAppr.MGT_LINE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_LINE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtLine()))
			{
				params.addElement(dObj.getMgtLine().toUpperCase());
				CommonUtils.addToQuery("TAppr.MGT_LINE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_LINE = ?", strBufPending);
			}
			if (dObj.getMgtSequence() != 0)
			{
				params.addElement(dObj.getMgtSequence());
				CommonUtils.addToQuery("TAppr.MGT_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_SEQUENCE = ?", strBufPending);
			}
			if (!"-1".equalsIgnoreCase(dObj.getOperand()))
			{
				params.addElement(dObj.getOperand());
				CommonUtils.addToQuery("TAppr.OPERAND = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OPERAND = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtLineStart()))
			{
				params.addElement("%" + dObj.getMgtLineStart().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_LINE_START) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_LINE_START) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtLineEnd()))
			{
				params.addElement("%" + dObj.getMgtLineEnd().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_LINE_END) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_LINE_END) like ?", strBufPending);
			}
			if (dObj.getMgtCalcStatus() != -1)
			{
				params.addElement(dObj.getMgtCalcStatus());
				CommonUtils.addToQuery("TAppr.MGT_CALC_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_CALC_STATUS = ?", strBufPending);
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

			String orderBy = " Order By MGT_LINE, MGT_SEQUENCE";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getMapper());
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
	public List<MgtCalculationsVb> getQueryResultsForReview(MgtCalculationsVb dObj, int intStatus){
		List<MgtCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MGT_LINE_LEVEL,TAppr.MGT_LINE, " + 
			"TAppr.MGT_SEQUENCE,TAppr.OPERAND,TAppr.MGT_LINE_START,TAppr.MGT_LINE_END,TAppr.MGT_CALC_STATUS_NT, " + 
			"TAppr.MGT_CALC_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_CALCULATIONS TAppr Where TAppr.MGT_LINE = ?  And TAppr.MGT_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MGT_LINE_LEVEL,TPend.MGT_LINE, " + 
			"TPend.MGT_SEQUENCE,TPend.OPERAND,TPend.MGT_LINE_START,TPend.MGT_LINE_END,TPend.MGT_CALC_STATUS_NT, " + 
			"TPend.MGT_CALC_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_CALCULATIONS_PEND TPend Where TPend.MGT_LINE = ?  And TPend.MGT_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMgtLine());	//[MGT_LINE]
		objParams[1] = new Integer(dObj.getMgtSequence());	//[MGT_SEQUENCE]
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
	protected List<MgtCalculationsVb> selectApprovedRecord(MgtCalculationsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MgtCalculationsVb> doSelectPendingRecord(MgtCalculationsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	public void setPendingRecordCount(MgtLinesVb objectTemp) {
		final int intKeyFieldsCount = 1;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From MGT_CALCULATIONS_PEND TPend Where TPend.MGT_LINE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getMgtLine());//[MGT_LINE]
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing pending query");
				int count = getJdbcTemplate().queryForInt(strQueryPend.toString(),objParams);
				objectTemp.setPendingRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

		}
	}
	public void setCalculationRecordCount(MgtLinesVb objectTemp) {
		final int intKeyFieldsCount = 1;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From MGT_CALCULATIONS TAppr Where TAppr.MGT_LINE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getMgtLine());//[MGT_LINE]
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setCalculationRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));

		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "MgtCalculations";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtCalculations");
		tableName = "MGT_LINES";
		childTableName = "MGT_CALCULATIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected int getStatus(MgtCalculationsVb records){return records.getMgtCalcStatus();}

	@Override
	protected void setStatus(MgtCalculationsVb vObject,int status){vObject.setMgtCalcStatus(status);}

	@Override
	protected int doInsertionAppr(MgtCalculationsVb vObject){
		String query = "Insert Into MGT_CALCULATIONS( " + 
		"MGT_LINE_LEVEL, MGT_LINE, MGT_SEQUENCE, OPERAND, MGT_LINE_START, MGT_LINE_END, MGT_CALC_STATUS_NT, " + 
			" MGT_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getMgtLine(), vObject.getMgtSequence(),
			 vObject.getOperand(), vObject.getMgtLineStart(), vObject.getMgtLineEnd(), vObject.getMgtCalcStatusNt(),
			 vObject.getMgtCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MgtCalculationsVb vObject){
		String query = "Insert Into MGT_CALCULATIONS_PEND( " + 
		"MGT_LINE_LEVEL, MGT_LINE, MGT_SEQUENCE, OPERAND, MGT_LINE_START, MGT_LINE_END, MGT_CALC_STATUS_NT, " + 
			" MGT_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getMgtLine(), vObject.getMgtSequence(),
			 vObject.getOperand(), vObject.getMgtLineStart(), vObject.getMgtLineEnd(), vObject.getMgtCalcStatusNt(),
			 vObject.getMgtCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(MgtCalculationsVb vObject){
		String query = "Insert Into MGT_CALCULATIONS_PEND( " + 
		"MGT_LINE_LEVEL, MGT_LINE, MGT_SEQUENCE, OPERAND, MGT_LINE_START, MGT_LINE_END, MGT_CALC_STATUS_NT, " + 
			" MGT_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getMgtLine(), vObject.getMgtSequence(), 
			 vObject.getOperand(), vObject.getMgtLineStart(), vObject.getMgtLineEnd(), vObject.getMgtCalcStatusNt(), 
			 vObject.getMgtCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionUplRecord(MgtCalculationsVb vObject){
		String query = "Insert Into MGT_CALCULATIONS_UPL( " + 
		"MGT_LINE_LEVEL, MGT_LINE, MGT_SEQUENCE, OPERAND, MGT_LINE_START, MGT_LINE_END, MGT_CALC_STATUS_NT, " + 
			" MGT_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getMgtLine(), vObject.getMgtSequence(),
			 vObject.getOperand(), vObject.getMgtLineStart(), vObject.getMgtLineEnd(), vObject.getMgtCalcStatusNt(),
			 vObject.getMgtCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(MgtCalculationsVb vObject){
		String query = "Update MGT_CALCULATIONS Set " + 
		"MGT_LINE_LEVEL = ?, OPERAND = ?, MGT_LINE_START = ?, MGT_LINE_END = ?, MGT_CALC_STATUS_NT = ?, " + 
		" MGT_CALC_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MGT_LINE = ? " +
		" And MGT_SEQUENCE = ? ";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getOperand(), vObject.getMgtLineStart(),
		 vObject.getMgtLineEnd(), vObject.getMgtCalcStatusNt(), vObject.getMgtCalcStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMgtLine(), 
		vObject.getMgtSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MgtCalculationsVb vObject){
		String query = "Update MGT_CALCULATIONS_PEND Set MGT_LINE_LEVEL = ?, OPERAND = ?, MGT_LINE_START = ?, MGT_LINE_END = ?, " +
		 "MGT_CALC_STATUS_NT = ?, MGT_CALC_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " +
		 "INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		 "Where MGT_LINE = ? And MGT_SEQUENCE = ? ";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getOperand(), vObject.getMgtLineStart(),
		vObject.getMgtLineEnd(), vObject.getMgtCalcStatusNt(), vObject.getMgtCalcStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMgtLine(), 
		vObject.getMgtSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MgtCalculationsVb vObject){
		String query = "Delete From MGT_CALCULATIONS Where " + 
		"MGT_LINE = ? AND MGT_SEQUENCE = ? " ;
		Object args[] = {vObject.getMgtLine(), vObject.getMgtSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MgtCalculationsVb vObject){
		String query = "Delete From MGT_CALCULATIONS_PEND Where " + 
		"MGT_LINE = ? AND MGT_SEQUENCE = ? " ;
		Object args[] = {vObject.getMgtLine(), vObject.getMgtSequence()};
		return getJdbcTemplate().update(query,args);
	}
	public void deletePendingRecordByParent(MgtLinesVb vObject) {
		String query = "Delete From MGT_CALCULATIONS_PEND Where MGT_LINE = ? " ;
		Object args[] = {vObject.getMgtLine()};
		getJdbcTemplate().update(query,args);
	}
	public void doDeleteApprRecordByPatent(MgtLinesVb vObject) {
		String query = "Delete From MGT_CALCULATIONS Where MGT_LINE = ? " ;
		Object args[] = {vObject.getMgtLine()};
		getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MgtLinesVb vObject){
		String query = "Delete From MGT_CALCULATIONS_UPL Where MGT_LINE = ?" ;
		Object args[] = {vObject.getMgtLine()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MgtCalculationsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MGT_LINE:" + vObject.getMgtLine();
			strErrMsg =  strErrMsg + " MGT_SEQUENCE:" + vObject.getMgtSequence();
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
	protected String getAuditString(MgtCalculationsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getMgtLineLevel());
			strAudit.append("!|#");
			if(vObject.getMgtLine() != null)
				strAudit.append(vObject.getMgtLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMgtSequence());
			strAudit.append("!|#");
			if(vObject.getOperand() != null)
				strAudit.append(vObject.getOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLineStart() != null)
				strAudit.append(vObject.getMgtLineStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLineEnd() != null)
				strAudit.append(vObject.getMgtLineEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMgtCalcStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMgtCalcStatus());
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
