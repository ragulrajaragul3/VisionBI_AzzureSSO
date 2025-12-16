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
import com.vision.vb.LineBusinessConfigDetVb;
import com.vision.vb.LineBusinessConfigVb;

public class LineBusinessConfigDetDao extends AbstractDao<LineBusinessConfigDetVb>{
	@Override
	protected void setServiceDefaults(){
		serviceName = "LeBook";
		serviceDesc = "LE Book";
		tableName = "LE_BOOK";
		childTableName = "LINE_BUSINESS_CONFIG_DET";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LineBusinessConfigDetVb leOffsetsVb = new LineBusinessConfigDetVb();
				leOffsetsVb.setCountry(rs.getString("COUNTRY"));
				leOffsetsVb.setLeBook(rs.getString("LE_BOOK"));
				leOffsetsVb.setIncomeLineId(rs.getString("INCOME_LINE_ID"));
				leOffsetsVb.setFeesId(rs.getString("FEES_ID"));
				leOffsetsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				leOffsetsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				leOffsetsVb.setLineBusinessDetStatusNt(rs.getInt("LINE_BUS_CONF_DET_STATUS_NT"));
				leOffsetsVb.setLineBusinessDetStatus(rs.getInt("LINE_BUS_CONF_DET_STATUS"));
				leOffsetsVb.setDbStatus(rs.getInt("LINE_BUS_CONF_DET_STATUS"));
				leOffsetsVb.setMaker(rs.getLong("MAKER"));
				leOffsetsVb.setVerifier(rs.getLong("VERIFIER"));
				leOffsetsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				leOffsetsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				leOffsetsVb.setDateCreation(rs.getString("DATE_CREATION"));
				leOffsetsVb.setFeesCalculationBasis(rs.getString("CALCULATION_BASIS"));
				leOffsetsVb.setFeesCalculationTyp(rs.getString("CALCULATION_TYPE"));
				leOffsetsVb.setFeesFlatAmount(rs.getString("FLAT_AMOUNT"));
				leOffsetsVb.setFeesIdDesc(rs.getString("CHARGE_DESCRIPTION"));
				leOffsetsVb.setFeesTax(rs.getString("TAX"));
				if(rs.getString("UNIT_CHARGE")!=null)
					leOffsetsVb.setFeesUnitCharge(rs.getString("UNIT_CHARGE"));
				
				return leOffsetsVb;
			}
		};
		return mapper;
	}
	public List<LineBusinessConfigDetVb> getQueryResults(LineBusinessConfigDetVb dObj, int intStatus)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.INCOME_LINE_ID, TAppr.FEES_ID, TAppr.LINE_BUS_CONF_DET_STATUS_NT, TAppr.LINE_BUS_CONF_DET_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
			" T1.CHARGE_DESCRIPTION, T1.FLAT_AMOUNT, T1.TAX, (case when T1.CALCULATION_BASIS = 'U' then 'Unit' else 'Percentage' end)as CALCULATION_BASIS,(CASE WHEN T1.CALCULATION_TYPE = 'F' THEN 'Flat' else (case when T1.CALCULATION_TYPE = 'B' then 'Band' else 'Range' end) end) AS CALCULATION_TYPE, (case when T1.CALCULATION_BASIS = 'U' THEN T1.UNIT_CHARGE else T1.PERCENTAGE END) as UNIT_CHARGE " +
			" From LINE_BUSINESS_CONFIG_DET TAppr JOIN FEES_CONFIGURATION T1 ON T1.COUNTRY = TAppr.COUNTRY AND T1.LE_BOOK = TAppr.LE_BOOK AND T1.CHARGE_ID = TAppr.FEES_ID ");
		
		String strWhereNotExists = new String( " Not Exists (Select 'X' From LINE_BUSINESS_CONFIG_DET_PEND TPend  Where TPend.COUNTRY = TAppr.COUNTRY" +
			" And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.FEES_ID = TAppr.FEES_ID) ");
		
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.INCOME_LINE_ID, TPend.FEES_ID, TPend.LINE_BUS_CONF_DET_STATUS_NT, TPend.LINE_BUS_CONF_DET_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
			" T1.CHARGE_DESCRIPTION, T1.FLAT_AMOUNT, T1.TAX, (case when T1.CALCULATION_BASIS = 'U' then 'Unit' else 'Percentage' end)as CALCULATION_BASIS,(CASE WHEN T1.CALCULATION_TYPE = 'F' THEN 'Flat' else (case when T1.CALCULATION_TYPE = 'B' then 'Band' else 'Range' end) end) AS CALCULATION_TYPE, (case when T1.CALCULATION_BASIS = 'U' THEN T1.UNIT_CHARGE else T1.PERCENTAGE END) as UNIT_CHARGE " +
			" From LINE_BUSINESS_CONFIG_DET_PEND TPend JOIN FEES_CONFIGURATION T1 ON T1.COUNTRY = TPend.COUNTRY AND T1.LE_BOOK = TPend.LE_BOOK AND T1.CHARGE_ID = TPend.FEES_ID ");
		try
		{

			logger.info("Forming Dynamic query ");

			//check if the column [LINE_BUS_CONF_DET_STATUS] should be included in the query
			if (dObj.getLineBusinessDetStatus() != -1)
			{
				vect.addElement(new Integer(dObj.getLineBusinessDetStatus()));
				CommonUtils.addToQuery("TAppr.LINE_BUS_CONF_DET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LINE_BUS_CONF_DET_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				vect.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY LIKE ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				vect.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [FEES_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getFeesId()))
			{
				vect.addElement("%" + dObj.getFeesId() + "%");
				CommonUtils.addToQuery("TAppr.FEES_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FEES_ID = ?", strBufPending);
			}

			//check if the column [CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getIncomeLineId()))
			{
				vect.addElement("%" + dObj.getIncomeLineId() + "%");
				CommonUtils.addToQuery("TAppr.INCOME_LINE_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INCOME_LINE_ID LIKE ?", strBufPending);
			}

			if (dObj.getRecordIndicator() != -1)
			{
				if (dObj.getRecordIndicator() > 3)
				{
					vect.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}
				else
				{
					vect.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}

			
			String orderBy = " Order By COUNTRY, LE_BOOK Desc, FEES_ID";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, vect, getMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}
	public List<LineBusinessConfigDetVb> getQueryResultsForReview(LineBusinessConfigDetVb dObj, int intStatus){
		List<LineBusinessConfigDetVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.INCOME_LINE_ID, TAppr.FEES_ID, TAppr.LINE_BUS_CONF_DET_STATUS_NT, TAppr.LINE_BUS_CONF_DET_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
			" T1.CHARGE_DESCRIPTION, T1.FLAT_AMOUNT, T1.TAX, (case when T1.CALCULATION_BASIS = 'U' then 'Unit' else 'Percentage' end)as CALCULATION_BASIS,(CASE WHEN T1.CALCULATION_TYPE = 'F' THEN 'Flat' else (case when T1.CALCULATION_TYPE = 'B' then 'Band' else 'Range' end) end) AS CALCULATION_TYPE, (case when T1.CALCULATION_BASIS = 'U' THEN T1.UNIT_CHARGE else T1.PERCENTAGE END) as UNIT_CHARGE " +
			" From LINE_BUSINESS_CONFIG_DET TAppr JOIN FEES_CONFIGURATION T1 ON T1.COUNTRY = TAppr.COUNTRY AND T1.LE_BOOK = TAppr.LE_BOOK AND T1.CHARGE_ID = TAppr.FEES_ID " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And INCOME_LINE_ID = ? And TAppr.FEES_ID = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.INCOME_LINE_ID, TPend.FEES_ID, TPend.LINE_BUS_CONF_DET_STATUS_NT, TPend.LINE_BUS_CONF_DET_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
			" T1.CHARGE_DESCRIPTION, T1.FLAT_AMOUNT, T1.TAX, (case when T1.CALCULATION_BASIS = 'U' then 'Unit' else 'Percentage' end)as CALCULATION_BASIS,(CASE WHEN T1.CALCULATION_TYPE = 'F' THEN 'Flat' else (case when T1.CALCULATION_TYPE = 'B' then 'Band' else 'Range' end) end) AS CALCULATION_TYPE, (case when T1.CALCULATION_BASIS = 'U' THEN T1.UNIT_CHARGE else T1.PERCENTAGE END) as UNIT_CHARGE " +
			" From LINE_BUSINESS_CONFIG_DET_PEND TPend JOIN FEES_CONFIGURATION T1 ON T1.COUNTRY = TPend.COUNTRY AND T1.LE_BOOK = TPend.LE_BOOK AND T1.CHARGE_ID = TPend.FEES_ID " + 
			"Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And INCOME_LINE_ID = ? And TPend.FEES_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getIncomeLineId());
		objParams[3] = new String(dObj.getFeesId());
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
	/*public void setPendingRecordCount(LineBusinessConfigVb objectTemp){
		final int intKeyFieldsCount = 3;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From LINE_BUSINESS_CONFIG_DET_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And INCOME_LINE_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getIncomeLineId());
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
	public void setOffsetRecordCount(LineBusinessConfigVb objectTemp) {
		final int intKeyFieldsCount = 3;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From LINE_BUSINESS_CONFIG_DET TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And INCOME_LINE_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getIncomeLineId());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setOffsetRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryPend is null" : strQueryAppr.toString()));

		}
	}*/
	@Override
	protected List<LineBusinessConfigDetVb> selectApprovedRecord(LineBusinessConfigDetVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LineBusinessConfigDetVb> doSelectPendingRecord(LineBusinessConfigDetVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(LineBusinessConfigDetVb records){return records.getLineBusinessDetStatus();}

	@Override
	protected void setStatus(LineBusinessConfigDetVb vObject,int status){vObject.setLineBusinessDetStatus(status);}

	@Override
	protected int doInsertionAppr(LineBusinessConfigDetVb vObject){
		String query = "Insert Into LINE_BUSINESS_CONFIG_DET( " + 
		" COUNTRY, LE_BOOK, INCOME_LINE_ID, FEES_ID, LINE_BUS_CONF_DET_STATUS_NT, LINE_BUS_CONF_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
		" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
		" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(),
			 vObject.getFeesId(), vObject.getLineBusinessDetStatusNt(), vObject.getLineBusinessDetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LineBusinessConfigDetVb vObject){
		String query = "Insert Into LINE_BUSINESS_CONFIG_DET_PEND( " + 
		" COUNTRY, LE_BOOK, INCOME_LINE_ID, FEES_ID, LINE_BUS_CONF_DET_STATUS_NT, LINE_BUS_CONF_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
		" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
		" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(),
			 vObject.getFeesId(), vObject.getLineBusinessDetStatusNt(), vObject.getLineBusinessDetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(LineBusinessConfigDetVb vObject){
		String query = "Insert Into LINE_BUSINESS_CONFIG_DET_PEND( " + 
		" COUNTRY, LE_BOOK, INCOME_LINE_ID, FEES_ID, LINE_BUS_CONF_DET_STATUS_NT, LINE_BUS_CONF_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
		" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
		" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(),
			 vObject.getFeesId(), vObject.getLineBusinessDetStatusNt(), vObject.getLineBusinessDetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(LineBusinessConfigDetVb vObject){
		String query = "Update LINE_BUSINESS_CONFIG_DET Set " + 
		"LINE_BUS_CONF_DET_STATUS_NT = ?, LINE_BUS_CONF_DET_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? And LE_BOOK = ? And INCOME_LINE_ID = ? And FEES_ID = ? ";

		Object args[] = {vObject.getLineBusinessDetStatusNt(), vObject.getLineBusinessDetStatus(),
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(),	vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(), vObject.getFeesId()};
		
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LineBusinessConfigDetVb vObject){
		String query = "Update LINE_BUSINESS_CONFIG_DET_PEND Set " + 
		"LINE_BUS_CONF_DET_STATUS_NT = ?, LINE_BUS_CONF_DET_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? And LE_BOOK = ? And INCOME_LINE_ID = ? And FEES_ID = ? ";

		Object args[] = {vObject.getLineBusinessDetStatusNt(), vObject.getLineBusinessDetStatus(),
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(),	vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(), vObject.getFeesId()};
		
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(LineBusinessConfigDetVb vObject){
		String query = "Delete From LINE_BUSINESS_CONFIG_DET Where " + 
		" COUNTRY = ? And LE_BOOK = ? And INCOME_LINE_ID = ? And FEES_ID = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(), vObject.getFeesId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LineBusinessConfigDetVb vObject){
		String query = "Delete From LINE_BUSINESS_CONFIG_DET_PEND Where " + 
		" COUNTRY = ? And LE_BOOK = ? And INCOME_LINE_ID = ? And FEES_ID = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(), vObject.getFeesId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LineBusinessConfigDetVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " INCOME_LINE_ID:" + vObject.getIncomeLineId();
			strErrMsg =  strErrMsg + " FEES_ID:" + vObject.getFeesId();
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
	protected String getAuditString(LineBusinessConfigDetVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getIncomeLineId() != null)
				strAudit.append(vObject.getIncomeLineId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFeesId() != null)
				strAudit.append(vObject.getFeesId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getLineBusinessDetStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLineBusinessDetStatus());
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
