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
import com.vision.vb.MrlLinesVb;

public class MrlBalanceTypesDao extends AbstractDao<MrlBalanceTypesVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlBalanceTypesVb mrlBalanceTypesVb = new MrlBalanceTypesVb();
				mrlBalanceTypesVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlBalanceTypesVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				mrlBalanceTypesVb.setBalType(rs.getInt("BAL_TYPE"));
				mrlBalanceTypesVb.setYtdCalcNt(rs.getInt("YTD_CALC_NT"));
				mrlBalanceTypesVb.setYtdCalc(rs.getInt("YTD_CALC"));
				mrlBalanceTypesVb.setSignChange(rs.getString("SIGN_CHANGE"));
				mrlBalanceTypesVb.setBetterWorseInd(rs.getString("BETTER_WORSE_IND"));
				mrlBalanceTypesVb.setConversion(rs.getString("CONVERSION"));
				mrlBalanceTypesVb.setMrlBalStatusNt(rs.getInt("MRL_BAL_STATUS_NT"));
				mrlBalanceTypesVb.setMrlBalStatus(rs.getInt("MRL_BAL_STATUS"));
				mrlBalanceTypesVb.setDbStatus(rs.getInt("MRL_BAL_STATUS"));
				mrlBalanceTypesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlBalanceTypesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlBalanceTypesVb.setMaker(rs.getInt("MAKER"));
				mrlBalanceTypesVb.setVerifier(rs.getInt("VERIFIER"));
				mrlBalanceTypesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlBalanceTypesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlBalanceTypesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mrlBalanceTypesVb;
			}
		};
		return mapper;
	}

	public List<MrlBalanceTypesVb> getQueryResults(MrlBalanceTypesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.YTD_CALC_NT,TAppr.YTD_CALC,TAppr.SIGN_CHANGE,TAppr.BETTER_WORSE_IND, " + 
			"TAppr.CONVERSION,TAppr.MRL_BAL_STATUS_NT,TAppr.MRL_BAL_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MRL_BALANCE_TYPES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MRL_BALANCE_TYPES_PEND TPend Where " + 
			"TAppr.MRL_LINE = TPend.MRL_LINE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.MRL_BAL_STATUS_NT,TPend.MRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MRL_BALANCE_TYPES_PEND TPend ");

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
			if (dObj.getYtdCalc()!=-2)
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
			if (dObj.getMrlBalStatus() != -1)
			{
				params.addElement(dObj.getMrlBalStatus());
				CommonUtils.addToQuery("TAppr.MRL_BAL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_BAL_STATUS = ?", strBufPending);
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

			String orderBy = " Order By MRL_LINE, BAL_TYPE";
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

	public List<MrlBalanceTypesVb> getQueryResultsForReview(MrlBalanceTypesVb dObj, int intStatus){

		List<MrlBalanceTypesVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.YTD_CALC_NT,TAppr.YTD_CALC,TAppr.SIGN_CHANGE,TAppr.BETTER_WORSE_IND, " + 
			"TAppr.CONVERSION,TAppr.MRL_BAL_STATUS_NT,TAppr.MRL_BAL_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_BALANCE_TYPES TAppr " + 
			"Where TAppr.MRL_LINE = ?  And TAppr.BAL_TYPE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.MRL_BAL_STATUS_NT,TPend.MRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_BALANCE_TYPES_PEND TPend " + 
			"Where TPend.MRL_LINE = ?  And TPend.BAL_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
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
	public List<MrlBalanceTypesVb> getPendingRecordsByMrlLine(MrlLinesVb dObj){

		List<MrlBalanceTypesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.MRL_BAL_STATUS_NT,TPend.MRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_BALANCE_TYPES_PEND TPend " + 
			"Where TPend.MRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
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
	public List<MrlBalanceTypesVb> getApproveRecordsByMrlLine(MrlLinesVb dObj){

		List<MrlBalanceTypesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.MRL_BAL_STATUS_NT,TPend.MRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_BALANCE_TYPES TPend " + 
			"Where TPend.MRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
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
	protected List<MrlBalanceTypesVb> selectApprovedRecord(MrlBalanceTypesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MrlBalanceTypesVb> doSelectPendingRecord(MrlBalanceTypesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MrlBalanceTypes";
		serviceDesc = CommonUtils.getResourceManger().getString("mrlBalanceTypes");//"Mrl Balance Types";
		tableName = "MRL_BALANCE_TYPES";
		childTableName = "MRL_BALANCE_TYPES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MrlBalanceTypesVb records){return records.getMrlBalStatus();}

	@Override
	protected void setStatus(MrlBalanceTypesVb vObject,int status){vObject.setMrlBalStatus(status);}

	@Override
	protected int doInsertionAppr(MrlBalanceTypesVb vObject){
		String query = "Insert Into MRL_BALANCE_TYPES( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, MRL_BAL_STATUS_NT, MRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getMrlBalStatusNt(), vObject.getMrlBalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MrlBalanceTypesVb vObject){
		String query = "Insert Into MRL_BALANCE_TYPES_PEND( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, MRL_BAL_STATUS_NT, MRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getMrlBalStatusNt(), vObject.getMrlBalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(MrlBalanceTypesVb vObject){
		String query = "Insert Into MRL_BALANCE_TYPES_UPL( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, MRL_BAL_STATUS_NT, MRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getMrlBalStatusNt(), vObject.getMrlBalStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int selectPendingRecordByPatent(MrlLinesVb vObject){
		String query = "Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND, " + 
			"TPend.CONVERSION,TPend.MRL_BAL_STATUS_NT,TPend.MRL_BAL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_BALANCE_TYPES_PEND TPend " + 
			"Where TPend.MRL_LINE = ? AND TPend.MAKER != ?";

		Object args[] = {vObject.getMrlLine(), vObject.getMaker()};

		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPendWithDc(MrlBalanceTypesVb vObject){
		String query = "Insert Into MRL_BALANCE_TYPES_PEND( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, " + 
			" CONVERSION, MRL_BAL_STATUS_NT, MRL_BAL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(), 
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(), 
			 vObject.getConversion(), vObject.getMrlBalStatusNt(), vObject.getMrlBalStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MrlBalanceTypesVb vObject){
		String query = "Update MRL_BALANCE_TYPES Set " + 
		"BAL_TYPE_NT = ?, YTD_CALC_NT = ?, YTD_CALC = ?, SIGN_CHANGE = ?, BETTER_WORSE_IND = ?, " + 
		" CONVERSION = ?, MRL_BAL_STATUS_NT = ?, MRL_BAL_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getYtdCalcNt(), vObject.getYtdCalc(),
		 vObject.getSignChange(), vObject.getBetterWorseInd(), vObject.getConversion(), vObject.getMrlBalStatusNt(),
		 vObject.getMrlBalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MrlBalanceTypesVb vObject){
		String query = "Update MRL_BALANCE_TYPES_PEND Set " + 
		"BAL_TYPE_NT = ?, YTD_CALC_NT = ?, YTD_CALC = ?, SIGN_CHANGE = ?, BETTER_WORSE_IND = ?," +
		"CONVERSION = ?, MRL_BAL_STATUS_NT = ?, MRL_BAL_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getYtdCalcNt(), vObject.getYtdCalc(),  
		vObject.getSignChange(), vObject.getBetterWorseInd(), vObject.getConversion(), vObject.getMrlBalStatusNt(), 
		vObject.getMrlBalStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MrlBalanceTypesVb vObject){
		String query = "Delete From MRL_BALANCE_TYPES Where " + 
		"MRL_LINE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getMrlLine(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MrlBalanceTypesVb vObject){
		String query = "Delete From MRL_BALANCE_TYPES_PEND Where " + 
		"MRL_LINE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getMrlLine(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MrlLinesVb vObject){
		String query = "Delete From MRL_BALANCE_TYPES_UPL Where " + 
		"MRL_LINE = ? " ;
		Object args[] = {vObject.getMrlLine()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MrlBalanceTypesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MRL_LINE:" + vObject.getMrlLine();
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
	protected String getAuditString(MrlBalanceTypesVb vObject)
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

			strAudit.append(vObject.getMrlBalStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlBalStatus());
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
