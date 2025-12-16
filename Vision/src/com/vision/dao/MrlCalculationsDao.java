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
import com.vision.vb.MrlBalanceTypesVb;
import com.vision.vb.MrlCalculationsVb;
import com.vision.vb.MrlLinesVb;

public class MrlCalculationsDao extends AbstractDao<MrlCalculationsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlCalculationsVb mrlCalculationsVb = new MrlCalculationsVb();
				mrlCalculationsVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlCalculationsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				mrlCalculationsVb.setBalType(rs.getInt("BAL_TYPE"));
				if(rs.getString("BAL_TYPE_DESCRIPTION") !=null)
					mrlCalculationsVb.setBalTypeDesc(rs.getString("BAL_TYPE_DESCRIPTION"));
				else
					mrlCalculationsVb.setBalTypeDesc("");
				mrlCalculationsVb.setMrlSequence(rs.getString("MRL_SEQUENCE"));
				mrlCalculationsVb.setOperand(rs.getString("OPERAND"));
				mrlCalculationsVb.setSourceMrlLineStart(rs.getString("SOURCE_MRL_LINE_START"));
				mrlCalculationsVb.setSourceMrlLineEnd(rs.getString("SOURCE_MRL_LINE_END"));
				mrlCalculationsVb.setSourceBalTypeNt(rs.getInt("SOURCE_BAL_TYPE_NT"));
				mrlCalculationsVb.setSourceBalType(rs.getInt("SOURCE_BAL_TYPE"));
				if(rs.getString("MRL_CONSTANT") != null){
					mrlCalculationsVb.setMrlConstant(rs.getString("MRL_CONSTANT"));
				}else{
					mrlCalculationsVb.setMrlConstant("");
				}				
				if(rs.getString("PERIOD_YEAR") != null){
					mrlCalculationsVb.setPeriodYear(rs.getString("PERIOD_YEAR"));
				}else{
					mrlCalculationsVb.setPeriodYear("");
				}
				if(rs.getString("PERIOD_MONTH") != null){
					mrlCalculationsVb.setPeriodMonth(rs.getString("PERIOD_MONTH"));
				}else{
					mrlCalculationsVb.setPeriodMonth("");
				}
				mrlCalculationsVb.setMrlCalcStatusNt(rs.getInt("MRL_CALC_STATUS_NT"));
				mrlCalculationsVb.setMrlCalcStatus(rs.getInt("MRL_CALC_STATUS"));
				mrlCalculationsVb.setDbStatus(rs.getInt("MRL_CALC_STATUS"));
				mrlCalculationsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlCalculationsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlCalculationsVb.setMaker(rs.getInt("MAKER"));
				mrlCalculationsVb.setVerifier(rs.getInt("VERIFIER"));
				mrlCalculationsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlCalculationsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlCalculationsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mrlCalculationsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlCalculationsVb mrlCalculationsVb = new MrlCalculationsVb();
				mrlCalculationsVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlCalculationsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				mrlCalculationsVb.setBalType(rs.getInt("BAL_TYPE"));
				mrlCalculationsVb.setMrlSequence(rs.getString("MRL_SEQUENCE"));
				mrlCalculationsVb.setOperand(rs.getString("OPERAND"));
				mrlCalculationsVb.setSourceMrlLineStart(rs.getString("SOURCE_MRL_LINE_START"));
				mrlCalculationsVb.setSourceMrlLineEnd(rs.getString("SOURCE_MRL_LINE_END"));
				mrlCalculationsVb.setSourceBalTypeNt(rs.getInt("SOURCE_BAL_TYPE_NT"));
				mrlCalculationsVb.setSourceBalType(rs.getInt("SOURCE_BAL_TYPE"));
				if(rs.getString("MRL_CONSTANT") != null){
					mrlCalculationsVb.setMrlConstant(rs.getString("MRL_CONSTANT"));
				}else{
					mrlCalculationsVb.setMrlConstant("");
				}				
				if(rs.getString("PERIOD_YEAR") != null){
					mrlCalculationsVb.setPeriodYear(rs.getString("PERIOD_YEAR"));
				}else{
					mrlCalculationsVb.setPeriodYear("");
				}
				if(rs.getString("PERIOD_MONTH") != null){
					mrlCalculationsVb.setPeriodMonth(rs.getString("PERIOD_MONTH"));
				}else{
					mrlCalculationsVb.setPeriodMonth("");
				}				
				mrlCalculationsVb.setMrlCalcStatusNt(rs.getInt("MRL_CALC_STATUS_NT"));
				mrlCalculationsVb.setMrlCalcStatus(rs.getInt("MRL_CALC_STATUS"));
				mrlCalculationsVb.setDbStatus(rs.getInt("MRL_CALC_STATUS"));
				mrlCalculationsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlCalculationsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlCalculationsVb.setMaker(rs.getInt("MAKER"));
				mrlCalculationsVb.setVerifier(rs.getInt("VERIFIER"));
				mrlCalculationsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlCalculationsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlCalculationsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mrlCalculationsVb;
			}
		};
		return mapper;
	}
	public List<MrlCalculationsVb> getQueryResults(MrlCalculationsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, "
			+ "(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_TAB = TAppr.BAL_TYPE_NT AND NUM_SUB_TAB = TAppr.BAL_TYPE) BAL_TYPE_DESCRIPTION ," + 
			"TAppr.BAL_TYPE,TAppr.MRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_MRL_LINE_START,TAppr.SOURCE_MRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.MRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.MRL_CALC_STATUS_NT,TAppr.MRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MRL_CALCULATIONS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MRL_CALCULATIONS_PEND TPend Where " + 
			"TAppr.MRL_LINE = TPend.MRL_LINE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE " + 
			"And TAppr.MRL_SEQUENCE = TPend.MRL_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, "
			+ "(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB WHERE NUM_TAB = TPend.BAL_TYPE_NT AND NUM_SUB_TAB = TPend.BAL_TYPE) BAL_TYPE_DESCRIPTION," + 
			"TPend.BAL_TYPE,TPend.MRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_MRL_LINE_START,TPend.SOURCE_MRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.MRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.MRL_CALC_STATUS_NT,TPend.MRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MRL_CALCULATIONS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement(dObj.getMrlLine());
				CommonUtils.addToQuery("TAppr.MRL_LINE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE = ?", strBufPending);
			}
			if (dObj.getBalType()!=-1)
			{
				params.addElement(dObj.getBalType());
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlSequence()))
			{
				params.addElement(dObj.getMrlSequence());
				CommonUtils.addToQuery("TAppr.MRL_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOperand()) && !"-1".equalsIgnoreCase(dObj.getOperand()))
			{
				params.addElement(dObj.getOperand());
				CommonUtils.addToQuery("TAppr.OPERAND = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OPERAND = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSourceMrlLineStart()))
			{
				params.addElement("%" + dObj.getSourceMrlLineStart().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SOURCE_MRL_LINE_START) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SOURCE_MRL_LINE_START) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSourceMrlLineEnd()))
			{
				params.addElement("%" + dObj.getSourceMrlLineEnd().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.SOURCE_MRL_LINE_END) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.SOURCE_MRL_LINE_END) like ?", strBufPending);
			}
			if (dObj.getSourceBalType()!=-1)
			{
				params.addElement(dObj.getSourceBalType());
				CommonUtils.addToQuery("TAppr.SOURCE_BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlConstant()) && !"".equalsIgnoreCase(dObj.getMrlConstant()))
			{
				params.addElement(dObj.getMrlConstant());
				CommonUtils.addToQuery("TAppr.MRL_CONSTANT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_CONSTANT = ?", strBufPending);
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
			if (dObj.getMrlCalcStatus() != -1)
			{
				params.addElement(dObj.getMrlCalcStatus());
				CommonUtils.addToQuery("TAppr.MRL_CALC_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_CALC_STATUS = ?", strBufPending);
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

			String orderBy = " Order By MRL_LINE, BAL_TYPE, MRL_SEQUENCE";
			
			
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

	public List<MrlCalculationsVb> getQueryResultsForReview(MrlCalculationsVb dObj, int intStatus){

		List<MrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.MRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_MRL_LINE_START,TAppr.SOURCE_MRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.MRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.MRL_CALC_STATUS_NT,TAppr.MRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS TAppr " + 
			"Where TAppr.MRL_LINE = ?  And TAppr.BAL_TYPE = ?  And TAppr.MRL_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.MRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_MRL_LINE_START,TPend.SOURCE_MRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.MRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.MRL_CALC_STATUS_NT,TPend.MRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS_PEND TPend " + 
			"Where TPend.MRL_LINE = ?  And TPend.BAL_TYPE = ?  And TPend.MRL_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
		objParams[1] = new Integer(dObj.getBalType());	//[BAL_TYPE]
		objParams[2] = new Integer(dObj.getMrlSequence());	//[MRL_SEQUENCE]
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
	
	public List<MrlCalculationsVb> getPendingRecordsByMrlLine(MrlLinesVb dObj){

		List<MrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.MRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_MRL_LINE_START,TPend.SOURCE_MRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.MRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.MRL_CALC_STATUS_NT,TPend.MRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS_PEND TPend " + 
			"Where TPend.MRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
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
	public List<MrlCalculationsVb> getPendingRecordsByMrlLineAndBalType(MrlBalanceTypesVb dObj){

		List<MrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.MRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_MRL_LINE_START,TAppr.SOURCE_MRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.MRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.MRL_CALC_STATUS_NT,TAppr.MRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS_PEND TAppr " + 
			"Where TAppr.MRL_LINE = ? AND TAppr.BAL_TYPE = ? ORDER BY TAppr.MRL_LINE, TAppr.BAL_TYPE, TAppr.MRL_SEQUENCE");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());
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
	public List<MrlCalculationsVb> getApprovedRecordsByMrlLineAndBalType(MrlBalanceTypesVb dObj){

		List<MrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.MRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_MRL_LINE_START,TAppr.SOURCE_MRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.MRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.MRL_CALC_STATUS_NT,TAppr.MRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS TAppr " + 
			"Where TAppr.MRL_LINE = ? AND TAppr.BAL_TYPE = ? ORDER BY TAppr.MRL_LINE, TAppr.BAL_TYPE, TAppr.MRL_SEQUENCE");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());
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
	public List<MrlCalculationsVb> getApproveRecordsByMrlLine(MrlLinesVb dObj){

		List<MrlCalculationsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.MRL_SEQUENCE,TAppr.OPERAND,TAppr.SOURCE_MRL_LINE_START,TAppr.SOURCE_MRL_LINE_END, " + 
			"TAppr.SOURCE_BAL_TYPE_NT,TAppr.SOURCE_BAL_TYPE,TAppr.MRL_CONSTANT,TAppr.PERIOD_YEAR, " + 
			"TAppr.PERIOD_MONTH,TAppr.MRL_CALC_STATUS_NT,TAppr.MRL_CALC_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS TAppr " + 
			"Where TAppr.MRL_LINE = ? ORDER BY TAppr.MRL_LINE, TAppr.BAL_TYPE, TAppr.MRL_SEQUENCE");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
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
	public int selectPendingRecordByPatent(MrlLinesVb vObject){
		String query = "Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.MRL_SEQUENCE,TPend.OPERAND,TPend.SOURCE_MRL_LINE_START,TPend.SOURCE_MRL_LINE_END, " + 
			"TPend.SOURCE_BAL_TYPE_NT,TPend.SOURCE_BAL_TYPE,TPend.MRL_CONSTANT,TPend.PERIOD_YEAR, " + 
			"TPend.PERIOD_MONTH,TPend.MRL_CALC_STATUS_NT,TPend.MRL_CALC_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_CALCULATIONS_PEND TPend " + 
			"Where TPend.MRL_LINE = ? AND TPend.MAKER != ?";

		Object args[] = {vObject.getMrlLine(), vObject.getMaker()};

		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected List<MrlCalculationsVb> selectApprovedRecord(MrlCalculationsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MrlCalculationsVb> doSelectPendingRecord(MrlCalculationsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MrlCalculations";
		serviceDesc = CommonUtils.getResourceManger().getString("mrlCalculations");//"MRL Calculations";
		tableName = "MRL_CALCULATIONS";
		childTableName = "MRL_CALCULATIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MrlCalculationsVb records){return records.getMrlCalcStatus();}

	@Override
	protected void setStatus(MrlCalculationsVb vObject,int status){vObject.setMrlCalcStatus(status);}

	@Override
	protected int doInsertionAppr(MrlCalculationsVb vObject){
		String query = "Insert Into MRL_CALCULATIONS( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MRL_SEQUENCE, OPERAND, SOURCE_MRL_LINE_START, SOURCE_MRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, MRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, MRL_CALC_STATUS_NT, " + 
			" MRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getMrlSequence(), vObject.getOperand(), vObject.getSourceMrlLineStart(),
			 vObject.getSourceMrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
			 vObject.getMrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getMrlCalcStatusNt(),
			 vObject.getMrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MrlCalculationsVb vObject){
		String query = "Insert Into MRL_CALCULATIONS_PEND( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MRL_SEQUENCE, OPERAND, SOURCE_MRL_LINE_START, SOURCE_MRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, MRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, MRL_CALC_STATUS_NT, " + 
			" MRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getMrlSequence(), vObject.getOperand(), vObject.getSourceMrlLineStart(),
			 vObject.getSourceMrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
			 vObject.getMrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getMrlCalcStatusNt(),
			 vObject.getMrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(MrlCalculationsVb vObject){
		String query = "Insert Into MRL_CALCULATIONS_UPL( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MRL_SEQUENCE, OPERAND, SOURCE_MRL_LINE_START, SOURCE_MRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, MRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, MRL_CALC_STATUS_NT, " + 
			" MRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getMrlSequence(), vObject.getOperand(), vObject.getSourceMrlLineStart(),
			 vObject.getSourceMrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
			 vObject.getMrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getMrlCalcStatusNt(),
			 vObject.getMrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(MrlCalculationsVb vObject){
		String query = "Insert Into MRL_CALCULATIONS_PEND( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MRL_SEQUENCE, OPERAND, SOURCE_MRL_LINE_START, SOURCE_MRL_LINE_END, " + 
			" SOURCE_BAL_TYPE_NT, SOURCE_BAL_TYPE, MRL_CONSTANT, PERIOD_YEAR, PERIOD_MONTH, MRL_CALC_STATUS_NT, " + 
			" MRL_CALC_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(), 
			 vObject.getMrlSequence(), vObject.getOperand(), vObject.getSourceMrlLineStart(), 
			 vObject.getSourceMrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(), 
			 vObject.getMrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getMrlCalcStatusNt(), 
			 vObject.getMrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MrlCalculationsVb vObject){
		String query = "Update MRL_CALCULATIONS Set " + 
		"BAL_TYPE_NT = ?, OPERAND = ?, SOURCE_MRL_LINE_START = ?, SOURCE_MRL_LINE_END = ?, " + 
		" SOURCE_BAL_TYPE_NT = ?, SOURCE_BAL_TYPE = ?, MRL_CONSTANT = ?, PERIOD_YEAR = ?, " + 
		" PERIOD_MONTH = ?, MRL_CALC_STATUS_NT = ?, MRL_CALC_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? " +
		" And BAL_TYPE = ? " +
		" And MRL_SEQUENCE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getOperand(), vObject.getSourceMrlLineStart(),
		 vObject.getSourceMrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),
		 vObject.getMrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getMrlCalcStatusNt(),
		 vObject.getMrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine(), 
		vObject.getBalType(), 
		vObject.getMrlSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MrlCalculationsVb vObject){
		String query = "Update MRL_CALCULATIONS_PEND Set " + 
		"BAL_TYPE_NT = ?, OPERAND = ?, SOURCE_MRL_LINE_START = ?, SOURCE_MRL_LINE_END = ?," +
		"SOURCE_BAL_TYPE_NT = ?, SOURCE_BAL_TYPE = ?, MRL_CONSTANT = ?, PERIOD_YEAR = ?," +
		"PERIOD_MONTH = ?, MRL_CALC_STATUS_NT = ?, MRL_CALC_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? " +
		" And BAL_TYPE = ? " +
		" And MRL_SEQUENCE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getOperand(), vObject.getSourceMrlLineStart(),  
		vObject.getSourceMrlLineEnd(), vObject.getSourceBalTypeNt(), vObject.getSourceBalType(),  
		vObject.getMrlConstant(), vObject.getPeriodYear(), vObject.getPeriodMonth(), vObject.getMrlCalcStatusNt(),  
		vObject.getMrlCalcStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine(), 
		vObject.getBalType(), 
		vObject.getMrlSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MrlCalculationsVb vObject){
		String query = "Delete From MRL_CALCULATIONS Where " + 
		"MRL_LINE = ? AND " + 
		"BAL_TYPE = ? AND " + 
		"MRL_SEQUENCE = ? " ;

		Object args[] = {vObject.getMrlLine(), vObject.getBalType(), vObject.getMrlSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MrlCalculationsVb vObject){
		String query = "Delete From MRL_CALCULATIONS_PEND Where " + 
		"MRL_LINE = ? AND " + 
		"BAL_TYPE = ? AND " + 
		"MRL_SEQUENCE = ? " ;

		Object args[] = {vObject.getMrlLine(), vObject.getBalType(), vObject.getMrlSequence()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MrlLinesVb vObject){
		String query = "Delete From MRL_CALCULATIONS_UPL Where " + 
		"MRL_LINE = ? " ;

		Object args[] = {vObject.getMrlLine()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MrlCalculationsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MRL_LINE:" + vObject.getMrlLine();
			strErrMsg =  strErrMsg + " BAL_TYPE:" + vObject.getBalType();
			strErrMsg =  strErrMsg + " MRL_SEQUENCE:" + vObject.getMrlSequence();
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
	protected String getAuditString(MrlCalculationsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getMrlLine() != null)
				strAudit.append(vObject.getMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalType());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlSequence());
			strAudit.append("!|#");
			if(vObject.getOperand() != null)
				strAudit.append(vObject.getOperand().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSourceMrlLineStart() != null)
				strAudit.append(vObject.getSourceMrlLineStart().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSourceMrlLineEnd() != null)
				strAudit.append(vObject.getSourceMrlLineEnd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSourceBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceBalType());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlConstant());
			strAudit.append("!|#");
			strAudit.append(vObject.getPeriodYear());
			strAudit.append("!|#");
			strAudit.append(vObject.getPeriodMonth());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlCalcStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlCalcStatus());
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
