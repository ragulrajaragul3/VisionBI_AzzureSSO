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
import com.vision.vb.FrlLinesVb;

public class FrlBalanceTypesDao extends AbstractDao<FrlBalanceTypesVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlBalanceTypesVb frlBalanceTypesVb = new FrlBalanceTypesVb();
				frlBalanceTypesVb.setFrlLine(rs.getString("FRL_LINE"));
				frlBalanceTypesVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				frlBalanceTypesVb.setBalType(rs.getInt("BAL_TYPE"));
				frlBalanceTypesVb.setYtdCalcNt(rs.getInt("YTD_CALC_NT"));
				frlBalanceTypesVb.setYtdCalc(rs.getInt("YTD_CALC"));
				frlBalanceTypesVb.setSignChange(rs.getString("SIGN_CHANGE"));
				frlBalanceTypesVb.setBetterWorseInd(rs.getString("BETTER_WORSE_IND"));
				frlBalanceTypesVb.setConversion(rs.getString("CONVERSION"));
				frlBalanceTypesVb.setFrlBalStatusNt(rs.getInt("FRL_BAL_STATUS_NT"));
				frlBalanceTypesVb.setFrlBalStatus(rs.getInt("FRL_BAL_STATUS"));
				frlBalanceTypesVb.setDbStatus(rs.getInt("FRL_BAL_STATUS"));
				frlBalanceTypesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlBalanceTypesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlBalanceTypesVb.setMaker(rs.getInt("MAKER"));
				frlBalanceTypesVb.setVerifier(rs.getInt("VERIFIER"));
				frlBalanceTypesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlBalanceTypesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlBalanceTypesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlBalanceTypesVb;
			}
		};
		return mapper;
	}

	public List<FrlBalanceTypesVb> getQueryResults(FrlBalanceTypesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.YTD_CALC_NT,TAppr.YTD_CALC,TAppr.SIGN_CHANGE,TAppr.BETTER_WORSE_IND, " + 
			"TAppr.CONVERSION,TAppr.FRL_BAL_STATUS_NT,TAppr.FRL_BAL_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FRL_BALANCE_TYPES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From FRL_BALANCE_TYPES_PEND TPend Where " + 
			"TAppr.FRL_LINE = TPend.FRL_LINE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.FRL_BAL_STATUS_NT,TPend.FRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FRL_BALANCE_TYPES_PEND TPend ");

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
			if (dObj.getYtdCalc()!=-1)
			{
				params.addElement(dObj.getYtdCalc());
				CommonUtils.addToQuery("TAppr.YTD_CALC = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YTD_CALC = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getSignChange()) && !"0".equalsIgnoreCase(dObj.getSignChange()))
			{
				params.addElement(dObj.getSignChange());
				CommonUtils.addToQuery("TAppr.SIGN_CHANGE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SIGN_CHANGE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBetterWorseInd()) && !"-1".equalsIgnoreCase(dObj.getBetterWorseInd()))
			{
				params.addElement("%" + dObj.getBetterWorseInd().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BETTER_WORSE_IND) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BETTER_WORSE_IND) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConversion()) && !"-1".equalsIgnoreCase(dObj.getConversion()))
			{
				params.addElement("%" + dObj.getConversion().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CONVERSION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CONVERSION) like ?", strBufPending);
			}
			if (dObj.getFrlBalStatus() != -1)
			{
				params.addElement(dObj.getFrlBalStatus());
				CommonUtils.addToQuery("TAppr.FRL_BAL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_BAL_STATUS = ?", strBufPending);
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

			String orderBy = " Order By FRL_LINE, BAL_TYPE";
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

	public List<FrlBalanceTypesVb> getQueryResultsForReview(FrlBalanceTypesVb dObj, int intStatus){

		List<FrlBalanceTypesVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.YTD_CALC_NT,TAppr.YTD_CALC,TAppr.SIGN_CHANGE,TAppr.BETTER_WORSE_IND, " + 
			"TAppr.CONVERSION,TAppr.FRL_BAL_STATUS_NT,TAppr.FRL_BAL_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_BALANCE_TYPES TAppr " + 
			"Where TAppr.FRL_LINE = ?  And TAppr.BAL_TYPE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.FRL_BAL_STATUS_NT,TPend.FRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_BALANCE_TYPES_PEND TPend " + 
			"Where TPend.FRL_LINE = ?  And TPend.BAL_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		objParams[1] = new Integer(dObj.getBalType());	//[BAL_TYPE]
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
	public List<FrlBalanceTypesVb> getPendingRecordsByFrlLine(FrlLinesVb dObj){

		List<FrlBalanceTypesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.FRL_BAL_STATUS_NT,TPend.FRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_BALANCE_TYPES_PEND TPend " + 
			"Where TPend.FRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public List<FrlBalanceTypesVb> getApproveRecordsByFrlLine(FrlLinesVb dObj){

		List<FrlBalanceTypesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.FRL_BAL_STATUS_NT,TPend.FRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_BALANCE_TYPES TPend " + 
			"Where TPend.FRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}	
	@Override
	protected List<FrlBalanceTypesVb> selectApprovedRecord(FrlBalanceTypesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FrlBalanceTypesVb> doSelectPendingRecord(FrlBalanceTypesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FrlBalanceTypes";
		serviceDesc = CommonUtils.getResourceManger().getString("frlBalanceTypes");
		tableName = "FRL_BALANCE_TYPES";
		childTableName = "FRL_BALANCE_TYPES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FrlBalanceTypesVb records){return records.getFrlBalStatus();}

	@Override
	protected void setStatus(FrlBalanceTypesVb vObject,int status){vObject.setFrlBalStatus(status);}

	@Override
	protected int doInsertionAppr(FrlBalanceTypesVb vObject){
		String query = "Insert Into FRL_BALANCE_TYPES( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, FRL_BAL_STATUS_NT, FRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getFrlBalStatusNt(), vObject.getFrlBalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FrlBalanceTypesVb vObject){
		String query = "Insert Into FRL_BALANCE_TYPES_PEND( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, FRL_BAL_STATUS_NT, FRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getFrlBalStatusNt(), vObject.getFrlBalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(FrlBalanceTypesVb vObject){
		String query = "Insert Into FRL_BALANCE_TYPES_UPL( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, FRL_BAL_STATUS_NT, FRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getFrlBalStatusNt(), vObject.getFrlBalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectPendingRecordByPatent(FrlLinesVb vObject){
		String query = "Select TPend.FRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.FRL_BAL_STATUS_NT,TPend.FRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_BALANCE_TYPES_PEND TPend " + 
			"Where TPend.FRL_LINE = ? AND TPend.MAKER != ?";

		Object args[] = {vObject.getFrlLine(), vObject.getMaker()};

		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPendWithDc(FrlBalanceTypesVb vObject){
		String query = "Insert Into FRL_BALANCE_TYPES_PEND( " + 
		"FRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, FRL_BAL_STATUS_NT, FRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getFrlLine(), vObject.getBalTypeNt(), vObject.getBalType(), 
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(), 
			 vObject.getConversion(), vObject.getFrlBalStatusNt(), vObject.getFrlBalStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FrlBalanceTypesVb vObject){
		String query = "Update FRL_BALANCE_TYPES Set " + 
		"BAL_TYPE_NT = ?, YTD_CALC_NT = ?, YTD_CALC = ?, SIGN_CHANGE = ?, BETTER_WORSE_IND = ?, " + 
		" CONVERSION = ?, FRL_BAL_STATUS_NT = ?, FRL_BAL_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_LINE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getYtdCalcNt(), vObject.getYtdCalc(),
		 vObject.getSignChange(), vObject.getBetterWorseInd(), vObject.getConversion(), vObject.getFrlBalStatusNt(),
		 vObject.getFrlBalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlLine(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FrlBalanceTypesVb vObject){
		String query = "Update FRL_BALANCE_TYPES_PEND Set " + 
		"BAL_TYPE_NT = ?, YTD_CALC_NT = ?, YTD_CALC = ?, SIGN_CHANGE = ?, BETTER_WORSE_IND = ?," +
		"CONVERSION = ?, FRL_BAL_STATUS_NT = ?, FRL_BAL_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_LINE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getYtdCalcNt(), vObject.getYtdCalc(),  
		vObject.getSignChange(), vObject.getBetterWorseInd(), vObject.getConversion(), vObject.getFrlBalStatusNt(), 
		vObject.getFrlBalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlLine(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FrlBalanceTypesVb vObject){
		String query = "Delete From FRL_BALANCE_TYPES Where " + 
		"FRL_LINE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getFrlLine(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FrlBalanceTypesVb vObject){
		String query = "Delete From FRL_BALANCE_TYPES_PEND Where " + 
		"FRL_LINE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getFrlLine(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(FrlLinesVb vObject){
		String query = "Delete From FRL_BALANCE_TYPES_UPL Where " + 
		"FRL_LINE = ? " ;
		Object args[] = {vObject.getFrlLine()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FrlBalanceTypesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " FRL_LINE:" + vObject.getFrlLine();
			strErrMsg =  strErrMsg + " BAL_TYPE:" + vObject.getBalType();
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
	protected String getAuditString(FrlBalanceTypesVb vObject)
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
			strAudit.append(vObject.getYtdCalcNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getYtdCalc());
			strAudit.append("!|#");
			strAudit.append(vObject.getSignChange());
			strAudit.append("!|#");
			if(vObject.getBetterWorseInd() != null)
				strAudit.append(vObject.getBetterWorseInd().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getConversion() != null)
				strAudit.append(vObject.getConversion().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFrlBalStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlBalStatus());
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
