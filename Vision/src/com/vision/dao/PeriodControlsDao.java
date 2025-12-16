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
import com.vision.vb.PeriodControlsVb;

public class PeriodControlsDao extends AbstractDao<PeriodControlsVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				PeriodControlsVb periodControlsVb = new PeriodControlsVb();
				periodControlsVb.setYear(rs.getInt("YEAR"));
				periodControlsVb.setMonth(rs.getInt("MONTH"));
				periodControlsVb.setGlobalTaxRate(rs.getString("GLOBAL_TAX_RATE"));
				if(rs.getString("GLOBAL_TAX_RATE")!= null){
					periodControlsVb.setGlobalTaxRate((rs.getString("GLOBAL_TAX_RATE")));
				}else{
					periodControlsVb.setGlobalTaxRate("");
				}
				if(rs.getString("CAPITAL_POOL_RATE")!= null){
					periodControlsVb.setCapitalPoolRate((rs.getString("CAPITAL_POOL_RATE")));
				}else{
					periodControlsVb.setCapitalPoolRate("");
				}
				periodControlsVb.setNoOfDays(rs.getInt("NO_OF_DAYS"));
				periodControlsVb.setCapitalPoolRate(rs.getString("CAPITAL_POOL_RATE"));
				periodControlsVb.setReportingDate(rs.getString("REPORTING_DATE"));
				periodControlsVb.setDbStatus(rs.getInt("PC_STATUS"));
				if(rs.getString("PC_RATE_1")!= null){
					periodControlsVb.setPcRate1((rs.getString("PC_RATE_1")));
				}else{
					periodControlsVb.setPcRate1("");
				}
				if(rs.getString("PC_RATE_2")!= null){
					periodControlsVb.setPcRate2((rs.getString("PC_RATE_2")));
				}else{
					periodControlsVb.setPcRate2("");
				}
				if(rs.getString("PC_RATE_3")!= null){
					periodControlsVb.setPcRate3((rs.getString("PC_RATE_3")));
				}else{
					periodControlsVb.setPcRate3("");
				}
				if(rs.getString("PC_FIELD_4")!= null){
					periodControlsVb.setPcField4((rs.getString("PC_FIELD_4")));
				}else{
					periodControlsVb.setPcField4("");
				}
				if(rs.getString("PC_FIELD_5")!= null){
					periodControlsVb.setPcField5((rs.getString("PC_FIELD_5")));
				}else{
					periodControlsVb.setPcField5("");
				}
				periodControlsVb.setPcStatusNt(rs.getInt("PC_STATUS_NT"));
				periodControlsVb.setPcStatus(rs.getInt("PC_STATUS"));
				periodControlsVb.setDbStatus(rs.getInt("PC_STATUS"));
				periodControlsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				periodControlsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				periodControlsVb.setMaker(rs.getLong("MAKER"));
				periodControlsVb.setVerifier(rs.getLong("VERIFIER"));
				periodControlsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				periodControlsVb.setDateCreation(rs.getString("DATE_CREATION"));
				periodControlsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return periodControlsVb;
			}
		};
		return mapper;
	}
	
	public List<PeriodControlsVb> getQueryPopupResults(PeriodControlsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
				"TAppr.MONTH, TAppr.GLOBAL_TAX_RATE, TAppr.NO_OF_DAYS," +
				"TAppr.CAPITAL_POOL_RATE, Format(TAppr.REPORTING_DATE, 'dd-MM-yyyy') REPORTING_DATE," +
				"TAppr.PC_RATE_1, TAppr.PC_RATE_2, TAppr.PC_RATE_3," +
				"TAppr.PC_FIELD_4, TAppr.PC_FIELD_5, TAppr.PC_STATUS_NT," +
				"TAppr.PC_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From PERIOD_CONTROLS TAppr  ");
			
			String strWhereNotExists = new String(" Not Exists (Select 'X' From PERIOD_CONTROLS_PEND TPend" +
				" Where TPend.YEAR = TAppr.YEAR And TPend.MONTH = TAppr.MONTH) ");
			
			StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
				"TPend.MONTH, TPend.GLOBAL_TAX_RATE, TPend.NO_OF_DAYS," +
				"TPend.CAPITAL_POOL_RATE, Format(TPend.REPORTING_DATE, 'dd-MM-yyyy') REPORTING_DATE," +
				"TPend.PC_RATE_1, TPend.PC_RATE_2, TPend.PC_RATE_3," +
				"TPend.PC_FIELD_4, TPend.PC_FIELD_5, TPend.PC_STATUS_NT," +
				"TPend.PC_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From PERIOD_CONTROLS_PEND TPend ");
		try
		{
			
			
			//check if the column [PC_STATUS] should be included in the query
			if (dObj.getPcStatus() != -1)
			{
				params.addElement(new Integer(dObj.getPcStatus()));
				CommonUtils.addToQuery("TAppr.PC_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PC_STATUS = ?", strBufPending);
			}
			//check if the column [YEAR] should be included in the query
			if (dObj.getYear() > 0)
			{
				params.addElement(new Integer(dObj.getYear()));
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}

			//check if the column [MONTH] should be included in the query
			if (dObj.getMonth()  > 0)
			{
				params.addElement(new Integer(dObj.getMonth()));
				CommonUtils.addToQuery("TAppr.MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MONTH = ?", strBufPending);
			}

			//check if the column [GLOBAL_TAX_RATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlobalTaxRate()) && Float.parseFloat(dObj.getGlobalTaxRate()) > 0)
			{
				params.addElement(dObj.getGlobalTaxRate());
				CommonUtils.addToQuery("TAppr.GLOBAL_TAX_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GLOBAL_TAX_RATE = ?", strBufPending);
			}

			//check if the column [NO_OF_DAYS] should be included in the query
			if (dObj.getNoOfDays() > 0)
			{
				params.addElement(new Integer(dObj.getNoOfDays()));
				CommonUtils.addToQuery("TAppr.NO_OF_DAYS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NO_OF_DAYS = ?", strBufPending);
			}

			//check if the column [CAPITAL_POOL_RATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCapitalPoolRate()) && Float.parseFloat(dObj.getCapitalPoolRate()) > 0)
			{
				params.addElement(dObj.getCapitalPoolRate());
				CommonUtils.addToQuery("TAppr.CAPITAL_POOL_RATE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CAPITAL_POOL_RATE = ?", strBufPending);
			}

			//check if the column [REPORTING_DATE] should be included in the query
			if (ValidationUtil.isValid(dObj.getReportingDate()))
			{
				params.addElement(dObj.getReportingDate());
				CommonUtils. addToQuery("TAppr.REPORTING_DATE = CONVERT(date, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.REPORTING_DATE = CONVERT(date, ?, 103) ", strBufPending);
			}

			//check if the column [PC_RATE_1] should be included in the query
			if (ValidationUtil.isValid(dObj.getPcRate1()) && Double.parseDouble(dObj.getPcRate1()) > 0)
			{
				params.addElement(dObj.getPcRate1());
				CommonUtils.addToQuery("TAppr.PC_RATE_1 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PC_RATE_1 = ?", strBufPending);
			}

			//check if the column [PC_RATE_2] should be included in the query
			if (ValidationUtil.isValid(dObj.getPcRate2()) && Double.parseDouble(dObj.getPcRate2()) > 0)
			{
				params.addElement(dObj.getPcRate2());
				CommonUtils.addToQuery("TAppr.PC_RATE_2 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PC_RATE_2 = ?", strBufPending);
			}

			//check if the column [PC_RATE_3] should be included in the query
			if (ValidationUtil.isValid(dObj.getPcRate3()) && Double.parseDouble(dObj.getPcRate3()) > 0)
			{
				params.addElement(dObj.getPcRate3());
				CommonUtils.addToQuery("TAppr.PC_RATE_3 = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PC_RATE_3 = ?", strBufPending);
			}

			//check if the column [PC_FIELD_4] should be included in the query
			if (ValidationUtil.isValid(dObj.getPcField4()))
			{
				params.addElement("%" + dObj.getPcField4().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PC_FIELD_4) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PC_FIELD_4) LIKE ?", strBufPending);
			}

			//check if the column [PC_FIELD_5] should be included in the query
			if (ValidationUtil.isValid(dObj.getPcField5()))
			{
				params.addElement("%" + dObj.getPcField5().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.PC_FIELD_5) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PC_FIELD_5) LIKE ?", strBufPending);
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
			String orderBy=" Order By YEAR, MONTH ";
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
	public List<PeriodControlsVb> getQueryResults(PeriodControlsVb dObj, int intStatus){
		setServiceDefaults();
		List<PeriodControlsVb> collTemp = null;
		final int intKeyFieldsCount = 2;

		String strQueryAppr = new String("Select TAppr.YEAR," +
			"TAppr.MONTH, RTRIM(LTRIM(Format(TAppr.GLOBAL_TAX_RATE,'N4'))) GLOBAL_TAX_RATE, TAppr.NO_OF_DAYS," +
			"RTRIM(LTRIM(Format(TAppr.CAPITAL_POOL_RATE,'N4'))) CAPITAL_POOL_RATE, Format(TAppr.REPORTING_DATE, 'dd-MM-yyyy') REPORTING_DATE," +
			"RTRIM(LTRIM(Format(TAppr.PC_RATE_1,'N7'))) PC_RATE_1,RTRIM(LTRIM(Format(TAppr.PC_RATE_2,'N7'))) PC_RATE_2," +
			"RTRIM(LTRIM(Format(TAppr.PC_RATE_3,'N7'))) PC_RATE_3,TAppr.PC_FIELD_4, TAppr.PC_FIELD_5, TAppr.PC_STATUS_NT," +
			"TAppr.PC_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PERIOD_CONTROLS TAppr " + 
			"Where TAppr.YEAR = ? AND TAppr.MONTH = ?");

		String strQueryPend = new String("Select TPend.YEAR," +
			"TPend.MONTH,RTRIM(LTRIM(Format(TPend.GLOBAL_TAX_RATE,'N4'))) GLOBAL_TAX_RATE, TPend.NO_OF_DAYS," +
			"RTRIM(LTRIM(Format(TPend.CAPITAL_POOL_RATE,'N4'))) CAPITAL_POOL_RATE, Format(TPend.REPORTING_DATE, 'dd-MM-yyyy') REPORTING_DATE," +
			"RTRIM(LTRIM(Format(TPend.PC_RATE_1,'N7'))) PC_RATE_1, RTRIM(LTRIM(Format(TPend.PC_RATE_2,'N7'))) PC_RATE_2," +
			"RTRIM(LTRIM(Format( TPend.PC_RATE_3,'N7'))) PC_RATE_3,TPend.PC_FIELD_4, TPend.PC_FIELD_5, TPend.PC_STATUS_NT," +
			"TPend.PC_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PERIOD_CONTROLS_PEND TPend " + 
			"Where TPend.YEAR = ? AND TPend.MONTH = ?");
	
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());//[YEAR]
		objParams[1] = new Integer(dObj.getMonth());//[MONTH]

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
	public int getNoOfDaysInYear(int year){
		int noOfDaysInYear = 0;
		StringBuffer strBufApprove = new StringBuffer("Select sum(NO_OF_DAYS) From PERIOD_CONTROLS TAppr where TAppr.YEAR = "+year);
		try
		{
			logger.info("Executing the query");
			return getJdbcTemplate().queryForInt(strBufApprove.toString());
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			return noOfDaysInYear;
		}
	}	
	@Override
	protected List<PeriodControlsVb> selectApprovedRecord(PeriodControlsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<PeriodControlsVb> doSelectPendingRecord(PeriodControlsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(PeriodControlsVb records){return records.getPcStatus();}
	@Override
	protected void setStatus(PeriodControlsVb vObject,int status){vObject.setPcStatus(status);}
	@Override
	protected int doInsertionAppr(PeriodControlsVb vObject){
		String query = "Insert Into PERIOD_CONTROLS ( YEAR, MONTH, GLOBAL_TAX_RATE, NO_OF_DAYS, CAPITAL_POOL_RATE, "+
			"REPORTING_DATE, PC_RATE_1, PC_RATE_2, PC_RATE_3, PC_FIELD_4, PC_FIELD_5, PC_STATUS_NT, "+
			"PC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getYear(), vObject.getMonth(), vObject.getGlobalTaxRate(), vObject.getNoOfDays(), vObject.getCapitalPoolRate(),
			vObject.getReportingDate(), vObject.getPcRate1(), vObject.getPcRate2(), vObject.getPcRate3(), vObject.getPcField4(), vObject.getPcField5(), 
			vObject.getPcStatusNt(),vObject.getPcStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(PeriodControlsVb vObject){
		String query = "Insert Into PERIOD_CONTROLS_PEND ( YEAR, MONTH, GLOBAL_TAX_RATE, NO_OF_DAYS, CAPITAL_POOL_RATE, "+
			"REPORTING_DATE, PC_RATE_1, PC_RATE_2, PC_RATE_3, PC_FIELD_4, PC_FIELD_5, PC_STATUS_NT, "+
			"PC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";
		Object[] args = {vObject.getYear(), vObject.getMonth(), vObject.getGlobalTaxRate(), vObject.getNoOfDays(), vObject.getCapitalPoolRate(),
			vObject.getReportingDate(), vObject.getPcRate1(), vObject.getPcRate2(), vObject.getPcRate3(), vObject.getPcField4(), vObject.getPcField5(), 
			vObject.getPcStatusNt(),vObject.getPcStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(PeriodControlsVb vObject){
		String query = "Insert Into PERIOD_CONTROLS_PEND ( YEAR, MONTH, GLOBAL_TAX_RATE, NO_OF_DAYS, CAPITAL_POOL_RATE, "+
			"REPORTING_DATE, PC_RATE_1, PC_RATE_2, PC_RATE_3, PC_FIELD_4, PC_FIELD_5, PC_STATUS_NT, "+
			"PC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getYear(), vObject.getMonth(), vObject.getGlobalTaxRate(), vObject.getNoOfDays(), vObject.getCapitalPoolRate(),
			vObject.getReportingDate(), vObject.getPcRate1(), vObject.getPcRate2(), vObject.getPcRate3(), vObject.getPcField4(), vObject.getPcField5(), 
			vObject.getPcStatusNt(),vObject.getPcStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(PeriodControlsVb vObject){
		String query = "Update PERIOD_CONTROLS Set GLOBAL_TAX_RATE = ?, NO_OF_DAYS = ?, CAPITAL_POOL_RATE = ?, "+
			"REPORTING_DATE = CONVERT(date, ?, 103), PC_RATE_1 = ?, PC_RATE_2 = ?, PC_RATE_3 = ?, PC_FIELD_4 = ?, PC_FIELD_5 = ?, PC_STATUS_NT = ?, PC_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where YEAR = ? AND MONTH = ?";
		Object[] args = {vObject.getGlobalTaxRate(), vObject.getNoOfDays(), vObject.getCapitalPoolRate(),
			vObject.getReportingDate(), vObject.getPcRate1(), vObject.getPcRate2(), vObject.getPcRate3(), vObject.getPcField4(), vObject.getPcField5(), 
			vObject.getPcStatusNt(),vObject.getPcStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getYear(), vObject.getMonth()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(PeriodControlsVb vObject){
		String query = "Update PERIOD_CONTROLS_PEND	Set GLOBAL_TAX_RATE = ?, NO_OF_DAYS = ?, CAPITAL_POOL_RATE = ?, "+
			"REPORTING_DATE = CONVERT(date, ?, 103), PC_RATE_1 = ?, PC_RATE_2 = ?, PC_RATE_3 = ?, PC_FIELD_4 = ?, PC_FIELD_5 = ?, PC_STATUS_NT = ?, PC_STATUS = ?, "+
			"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() Where YEAR = ? AND MONTH = ?";
		Object[] args = {vObject.getGlobalTaxRate(), vObject.getNoOfDays(), vObject.getCapitalPoolRate(),
			vObject.getReportingDate(), vObject.getPcRate1(), vObject.getPcRate2(), vObject.getPcRate3(), vObject.getPcField4(), vObject.getPcField5(), 
			vObject.getPcStatusNt(),vObject.getPcStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getYear(), vObject.getMonth()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(PeriodControlsVb vObject){
		String query = "Delete From PERIOD_CONTROLS Where YEAR = ? AND MONTH = ?";
		Object[] args = {vObject.getYear(),vObject.getMonth()};
		return getJdbcTemplate().update(query,args);	
	}
	@Override
	protected int deletePendingRecord(PeriodControlsVb vObject){
		String query = "Delete From PERIOD_CONTROLS_PEND Where YEAR = ? AND MONTH = ?";
		Object[] args = {vObject.getYear(),vObject.getMonth()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(PeriodControlsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + ",MONTH:" + vObject.getMonth();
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
	protected String getAuditString(PeriodControlsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		strAudit.append(vObject.getYear());
		strAudit.append("!|#");
		strAudit.append(vObject.getMonth());
		strAudit.append("!|#");
		strAudit.append(vObject.getGlobalTaxRate());
		strAudit.append("!|#");
		strAudit.append(vObject.getNoOfDays());
		strAudit.append("!|#");
		strAudit.append(vObject.getCapitalPoolRate());
		strAudit.append("!|#");
		if(vObject.getReportingDate() != null && !vObject.getReportingDate().equalsIgnoreCase(""))
			strAudit.append(vObject.getReportingDate().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getPcRate1());
		strAudit.append("!|#");
		strAudit.append(vObject.getPcRate2());
		strAudit.append("!|#");
		strAudit.append(vObject.getPcRate3());
		strAudit.append("!|#");
		if(vObject.getPcField4() != null && !vObject.getPcField4().equalsIgnoreCase(""))
			strAudit.append(vObject.getPcField4().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getPcField5() != null && !vObject.getPcField5().equalsIgnoreCase(""))
			strAudit.append(vObject.getPcField5().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getPcStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getPcStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
		{ vObject.setRecordIndicator(0);}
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
		serviceName = "PeriodControls";
		serviceDesc = CommonUtils.getResourceManger().getString("periodControls");//"Period Controls";
		tableName = "PERIOD_CONTROLS";
		childTableName = "PERIOD_CONTROLS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}