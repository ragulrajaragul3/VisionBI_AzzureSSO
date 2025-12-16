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
import com.vision.vb.FrlBalanceTypesVb;
import com.vision.vb.FrlCalculationsVb;
import com.vision.vb.FrlLinesVb;

public class FrlCalculationsDao extends AbstractDao<FrlCalculationsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlCalculationsVb frlCalculationsVb = new FrlCalculationsVb();
				frlCalculationsVb.setFrlLine(rs.getString("FRL_LINE"));
				frlCalculationsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				frlCalculationsVb.setBalType(rs.getInt("BAL_TYPE"));
				frlCalculationsVb.setFrlSequence(rs.getString("FRL_SEQUENCE"));
				frlCalculationsVb.setOperand(rs.getString("OPERAND"));
				frlCalculationsVb.setSourceFrlLineStart(rs.getString("SOURCE_FRL_LINE_START"));
				frlCalculationsVb.setSourceFrlLineEnd(rs.getString("SOURCE_FRL_LINE_END"));
				frlCalculationsVb.setSourceBalTypeNt(rs.getInt("SOURCE_BAL_TYPE_NT"));
				frlCalculationsVb.setSourceBalType(rs.getInt("SOURCE_BAL_TYPE"));
				if(rs.getString("BAL_TYPE_DESCRIPTION") !=null)
					frlCalculationsVb.setBalTypeDesc(rs.getString("BAL_TYPE_DESCRIPTION"));
				else
					frlCalculationsVb.setBalTypeDesc("");
				if(rs.getString("FRL_CONSTANT") != null){
					frlCalculationsVb.setFrlConstant(rs.getString("FRL_CONSTANT"));
				}else{
					frlCalculationsVb.setFrlConstant("");
				}				
				if(rs.getString("PERIOD_YEAR") != null){
					frlCalculationsVb.setPeriodYear(rs.getString("PERIOD_YEAR"));
				}else{
					frlCalculationsVb.setPeriodYear("");
				}
				if(rs.getString("PERIOD_MONTH") != null){
					frlCalculationsVb.setPeriodMonth(rs.getString("PERIOD_MONTH"));
				}else{
					frlCalculationsVb.setPeriodMonth("");
				}				
				frlCalculationsVb.setFrlCalcStatusNt(rs.getInt("FRL_CALC_STATUS_NT"));
				frlCalculationsVb.setFrlCalcStatus(rs.getInt("FRL_CALC_STATUS"));
				frlCalculationsVb.setDbStatus(rs.getInt("FRL_CALC_STATUS"));
				frlCalculationsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlCalculationsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlCalculationsVb.setMaker(rs.getInt("MAKER"));
				frlCalculationsVb.setVerifier(rs.getInt("VERIFIER"));
				frlCalculationsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlCalculationsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlCalculationsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlCalculationsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlCalculationsVb frlCalculationsVb = new FrlCalculationsVb();
				frlCalculationsVb.setFrlLine(rs.getString("FRL_LINE"));
				frlCalculationsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				frlCalculationsVb.setBalType(rs.getInt("BAL_TYPE"));
				frlCalculationsVb.setFrlSequence(rs.getString("FRL_SEQUENCE"));
				frlCalculationsVb.setOperand(rs.getString("OPERAND"));
				frlCalculationsVb.setSourceFrlLineStart(rs.getString("SOURCE_FRL_LINE_START"));
				frlCalculationsVb.setSourceFrlLineEnd(rs.getString("SOURCE_FRL_LINE_END"));
				frlCalculationsVb.setSourceBalTypeNt(rs.getInt("SOURCE_BAL_TYPE_NT"));
				frlCalculationsVb.setSourceBalType(rs.getInt("SOURCE_BAL_TYPE"));
				if(rs.getString("FRL_CONSTANT") != null){
					frlCalculationsVb.setFrlConstant(rs.getString("FRL_CONSTANT"));
				}else{
					frlCalculationsVb.setFrlConstant("");
				}				
				if(rs.getString("PERIOD_YEAR") != null){
					frlCalculationsVb.setPeriodYear(rs.getString("PERIOD_YEAR"));
				}else{
					frlCalculationsVb.setPeriodYear("");
				}
				if(rs.getString("PERIOD_MONTH") != null){
					frlCalculationsVb.setPeriodMonth(rs.getString("PERIOD_MONTH"));
				}else{
					frlCalculationsVb.setPeriodMonth("");
				}				
				frlCalculationsVb.setFrlCalcStatusNt(rs.getInt("FRL_CALC_STATUS_NT"));
				frlCalculationsVb.setFrlCalcStatus(rs.getInt("FRL_CALC_STATUS"));
				frlCalculationsVb.setDbStatus(rs.getInt("FRL_CALC_STATUS"));
				frlCalculationsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlCalculationsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlCalculationsVb.setMaker(rs.getInt("MAKER"));
				frlCalculationsVb.setVerifier(rs.getInt("VERIFIER"));
				frlCalculationsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlCalculationsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlCalculationsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlCalculationsVb;
			}
		};
		return mapper;
	}
	public List<FrlCalculationsVb> getQueryResults(FrlCalculationsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, "
			+ "(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_TAB = TAppr.BAL_TYPE_NT AND NUM_SUB_TAB = TAppr.BAL_TYPE) BAL_TYPE_DESCRIPTION ,"+ 
			"TAppr.BAL_TYPE,TAppr.FRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_FRL_LINE_START,TAppr.SOURCE_FRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.FRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.FRL_CALC_STATUS_NT,TAppr.FRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FRL_CALCULATIONS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From FRL_CALCULATIONS_PEND TPend Where " + 
			"TAppr.FRL_LINE = TPend.FRL_LINE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE " + 
			"And TAppr.FRL_SEQUENCE = TPend.FRL_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " +
			"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_TAB = TPend.BAL_TYPE_NT AND NUM_SUB_TAB = TPend.BAL_TYPE) BAL_TYPE_DESCRIPTION," +
			"TPend.BAL_TYPE,TPend.FRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_FRL_LINE_START,TPend.SOURCE_FRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.FRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.FRL_CALC_STATUS_NT,TPend.FRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FRL_CALCULATIONS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement(dObj.getFrlLine());
				CommonUtils.addToQuery("TAppr.FRL_LINE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE = ?", strBufPending);
			}
			if (dObj.getBalType()!=-1)
			{
				params.addElement(dObj.getBalType());
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlSequence()))
			{
				params.addElement(dObj.getFrlSequence());
				CommonUtils.addToQuery("TAppr.FRL_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOperand()) && !"-1".equalsIgnoreCase(dObj.getOperand()))
			{
				params.addElement(dObj.getOperand());
				CommonUtils.addToQuery("TAppr.OPERAND = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OPERAND = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSourceFrlLineStart()))
			{
				params.addElement("%" + dObj.getSourceFrlLineStart().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SOURCE_FRL_LINE_START) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SOURCE_FRL_LINE_START) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSourceFrlLineEnd()))
			{
				params.addElement("%" + dObj.getSourceFrlLineEnd().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SOURCE_FRL_LINE_END) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SOURCE_FRL_LINE_END) like ?", strBufPending);
			}
			if (dObj.getSourceBalType()!=-1)
			{
				params.addElement(dObj.getSourceBalType());
				CommonUtils.addToQuery("TAppr.SOURCE_BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlConstant()) && !"".equalsIgnoreCase(dObj.getFrlConstant()))
			{
				params.addElement(dObj.getFrlConstant());
				CommonUtils.addToQuery("TAppr.FRL_CONSTANT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_CONSTANT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPeriodYear()) && !"".equalsIgnoreCase(dObj.getPeriodYear()))
			{
				params.addElement(dObj.getPeriodYear());
				CommonUtils.addToQuery("TAppr.PERIOD_YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PERIOD_YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPeriodMonth()) && !"".equalsIgnoreCase(dObj.getPeriodMonth()))
			{
				params.addElement(dObj.getPeriodMonth());
				CommonUtils.addToQuery("TAppr.PERIOD_MONTH = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PERIOD_MONTH = ?", strBufPending);
			}
			if (dObj.getFrlCalcStatus() != -1)
			{
				params.addElement(dObj.getFrlCalcStatus());
				CommonUtils.addToQuery("TAppr.FRL_CALC_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_CALC_STATUS = ?", strBufPending);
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

			String orderBy = " Order By FRL_LINE, BAL_TYPE, FRL_SEQUENCE";
			
			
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

	public List<FrlCalculationsVb> getQueryResultsForReview(FrlCalculationsVb dObj, int intStatus){

		List<FrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.FRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_FRL_LINE_START,TAppr.SOURCE_FRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.FRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.FRL_CALC_STATUS_NT,TAppr.FRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS TAppr " + 
			"Where TAppr.FRL_LINE = ?  And TAppr.BAL_TYPE = ?  And TAppr.FRL_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.FRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_FRL_LINE_START,TPend.SOURCE_FRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.FRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.FRL_CALC_STATUS_NT,TPend.FRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS_PEND TPend " + 
			"Where TPend.FRL_LINE = ?  And TPend.BAL_TYPE = ?  And TPend.FRL_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		objParams[1] = new Integer(dObj.getBalType());	//[BAL_TYPE]
		objParams[2] = new Integer(dObj.getFrlSequence());	//[FRL_SEQUENCE]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper1());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper1());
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
	
	public List<FrlCalculationsVb> getPendingRecordsByFrlLine(FrlLinesVb dObj){

		List<FrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.FRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_FRL_LINE_START,TPend.SOURCE_FRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.FRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.FRL_CALC_STATUS_NT,TPend.FRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS_PEND TPend " + 
			"Where TPend.FRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper1());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public List<FrlCalculationsVb> getPendingRecordsByFrlLineAndBalType(FrlBalanceTypesVb dObj){

		List<FrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.FRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_FRL_LINE_START,TAppr.SOURCE_FRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.FRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.FRL_CALC_STATUS_NT,TAppr.FRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS_PEND TAppr " + 
			"Where TAppr.FRL_LINE = ? AND TAppr.BAL_TYPE = ? ORDER BY TAppr.FRL_LINE, TAppr.BAL_TYPE, TAppr.FRL_SEQUENCE");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());
		objParams[1] = new Integer(dObj.getBalType());
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper1());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public List<FrlCalculationsVb> getApprovedRecordsByFrlLineAndBalType(FrlBalanceTypesVb dObj){

		List<FrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.FRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_FRL_LINE_START,TAppr.SOURCE_FRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.FRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.FRL_CALC_STATUS_NT,TAppr.FRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS TAppr " + 
			"Where TAppr.FRL_LINE = ? AND TAppr.BAL_TYPE = ? ORDER BY TAppr.FRL_LINE, TAppr.BAL_TYPE, TAppr.FRL_SEQUENCE");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());
		objParams[1] = new Integer(dObj.getBalType());
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper1());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	public List<FrlCalculationsVb> getApproveRecordsByFrlLine(FrlLinesVb dObj){

		List<FrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.FRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_FRL_LINE_START,TAppr.SOURCE_FRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.FRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.FRL_CALC_STATUS_NT,TAppr.FRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS TAppr " + 
			"Where TAppr.FRL_LINE = ? ORDER BY TAppr.FRL_LINE, TAppr.BAL_TYPE, TAppr.FRL_SEQUENCE");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper1());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public int selectPendingRecordByPatent(FrlLinesVb vObject){
		String query = "Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.FRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_FRL_LINE_START,TPend.SOURCE_FRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.FRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.FRL_CALC_STATUS_NT,TPend.FRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_CALCULATIONS_PEND TPend " + 
			"Where TPend.FRL_LINE = ? AND TPend.MAKER != ?";

		Object args[] = {vObject.getFrlLine(), vObject.getMaker()};

		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected List<FrlCalculationsVb> selectApprovedRecord(FrlCalculationsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FrlCalculationsVb> doSelectPendingRecord(FrlCalculationsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FrlCalculations";
		serviceDesc = CommonUtils.getResourceManger().getString("frlCalculations");
		tableName = "FRL_CALCULATIONS";
		childTableName = "FRL_CALCULATIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FrlCalculationsVb records){return records.getFrlCalcStatus();}

	@Override
	protected void setStatus(FrlCalculationsVb vObject,int status){vObject.setFrlCalcStatus(status);}

	@Override
	protected int doInsertionAppr(FrlCalculationsVb vObject){
		String query = "Insert Into FRL_CALCULATIONS( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, FRL_SEQUENCE, OPERAND, SOURCE_FRL_LINE_START, SOURCE_FRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, FRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, FRL_CALC_STATUS_NT, " + 
			" FRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getFrlSequence(), vObject.getOperand(), vObject.getSourceFrlLineStart(),
			 vObject.getSourceFrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
			 vObject.getFrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getFrlCalcStatusNt(),
			 vObject.getFrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FrlCalculationsVb vObject){
		String query = "Insert Into FRL_CALCULATIONS_PEND( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, FRL_SEQUENCE, OPERAND, SOURCE_FRL_LINE_START, SOURCE_FRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, FRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, FRL_CALC_STATUS_NT, " + 
			" FRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getFrlSequence(), vObject.getOperand(), vObject.getSourceFrlLineStart(),
			 vObject.getSourceFrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
			 vObject.getFrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getFrlCalcStatusNt(),
			 vObject.getFrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(FrlCalculationsVb vObject){
		String query = "Insert Into FRL_CALCULATIONS_UPL( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, FRL_SEQUENCE, OPERAND, SOURCE_FRL_LINE_START, SOURCE_FRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, FRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, FRL_CALC_STATUS_NT, " + 
			" FRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getFrlSequence(), vObject.getOperand(), vObject.getSourceFrlLineStart(),
			 vObject.getSourceFrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
			 vObject.getFrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getFrlCalcStatusNt(),
			 vObject.getFrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FrlCalculationsVb vObject){
		String query = "Insert Into FRL_CALCULATIONS_PEND( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, FRL_SEQUENCE, OPERAND, SOURCE_FRL_LINE_START, SOURCE_FRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, FRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, FRL_CALC_STATUS_NT, " + 
			" FRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(), 
			 vObject.getFrlSequence(), vObject.getOperand(), vObject.getSourceFrlLineStart(), 
			 vObject.getSourceFrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(), 
			 vObject.getFrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getFrlCalcStatusNt(), 
			 vObject.getFrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FrlCalculationsVb vObject){
		String query = "Update FRL_CALCULATIONS Set " + 
		"BAL_TYPE_NT = ?, OPERAND = ?, SOURCE_FRL_LINE_START = ?, SOURCE_FRL_LINE_END = ?, " + 
		" SOURCE_BAL_TYPE_NT = ?, SOURCE_BAL_TYPE = ?, FRL_CONSTANT = ?, PERIOD_YEAR = ?, " + 
		" PERIOD_MONTH = ?, FRL_CALC_STATUS_NT = ?, FRL_CALC_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_LINE = ? " +
		" And BAL_TYPE = ? " +
		" And FRL_SEQUENCE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getOperand(), vObject.getSourceFrlLineStart(),
		 vObject.getSourceFrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
		 vObject.getFrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getFrlCalcStatusNt(),
		 vObject.getFrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlLine(), 
		vObject.getBalType(), 
		vObject.getFrlSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FrlCalculationsVb vObject){
		String query = "Update FRL_CALCULATIONS_PEND Set " + 
		"BAL_TYPE_NT = ?, OPERAND = ?, SOURCE_FRL_LINE_START = ?, SOURCE_FRL_LINE_END = ?," +
		"SOURCE_BAL_TYPE_NT = ?, SOURCE_BAL_TYPE = ?, FRL_CONSTANT = ?, PERIOD_YEAR = ?," +
		"PERIOD_MONTH = ?, FRL_CALC_STATUS_NT = ?, FRL_CALC_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_LINE = ? " +
		" And BAL_TYPE = ? " +
		" And FRL_SEQUENCE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getOperand(), vObject.getSourceFrlLineStart(),  
		vObject.getSourceFrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),  
		vObject.getFrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getFrlCalcStatusNt(),  
		vObject.getFrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlLine(), 
		vObject.getBalType(), 
		vObject.getFrlSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FrlCalculationsVb vObject){
		String query = "Delete From FRL_CALCULATIONS Where " + 
		"FRL_LINE = ? AND " + 
		"BAL_TYPE = ? AND " + 
		"FRL_SEQUENCE = ? " ;

		Object args[] = {vObject.getFrlLine(), vObject.getBalType(), vObject.getFrlSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FrlCalculationsVb vObject){
		String query = "Delete From FRL_CALCULATIONS_PEND Where " + 
		"FRL_LINE = ? AND " + 
		"BAL_TYPE = ? AND " + 
		"FRL_SEQUENCE = ? " ;

		Object args[] = {vObject.getFrlLine(), vObject.getBalType(), vObject.getFrlSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(FrlLinesVb vObject){
		String query = "Delete From FRL_CALCULATIONS_UPL Where " + 
		"FRL_LINE = ? " ;

		Object args[] = {vObject.getFrlLine()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FrlCalculationsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " FRL_LINE:" + vObject.getFrlLine();
			strErrMsg =  strErrMsg + " BAL_TYPE:" + vObject.getBalType();
			strErrMsg =  strErrMsg + " FRL_SEQUENCE:" + vObject.getFrlSequence();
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
	protected String getAuditString(FrlCalculationsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getFrlLine() != null)
				strAudit.append(vObject.getFrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalType());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlSequence());
			strAudit.append("!|#");
			if(vObject.getOperand() != null)
				strAudit.append(vObject.getOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSourceFrlLineStart() != null)
				strAudit.append(vObject.getSourceFrlLineStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSourceFrlLineEnd() != null)
				strAudit.append(vObject.getSourceFrlLineEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSourceBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceBalType());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlConstant());
			strAudit.append("!|#");
			strAudit.append(vObject.getPeriodYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getPeriodMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlCalcStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlCalcStatus());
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
