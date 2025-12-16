package com.vision.dao;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MgtCalculationsVb;
import com.vision.vb.MgtLinesVb;

public class MgtLinesDao extends AbstractDao<MgtLinesVb> {
	
	private MgtCalculationsDao mgtCalculationsDao;
	
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtLinesVb mgtLinesVb = new MgtLinesVb();
				mgtLinesVb.setMgtLineLevel(rs.getInt("MGT_LINE_LEVEL"));
				mgtLinesVb.setMgtLine(rs.getString("MGT_LINE"));
				mgtLinesVb.setMgtLineDescription(rs.getString("MGT_LINE_DESCRIPTION"));
				mgtLinesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return mgtLinesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtLinesVb mgtLinesVb = new MgtLinesVb();
				mgtLinesVb.setMgtLineLevel(rs.getInt("MGT_LINE_LEVEL"));
				mgtLinesVb.setMgtLineLevelDesc(rs.getString("MGT_LINE_LEVEL_DESC"));
				mgtLinesVb.setSourceTypeNt(rs.getInt("SOURCE_TYPE_NT"));
				mgtLinesVb.setSourceType(rs.getInt("SOURCE_TYPE"));
				mgtLinesVb.setMgtLine(rs.getString("MGT_LINE"));
				mgtLinesVb.setMgtLineShortDesc(rs.getString("MGT_LINE_SHORT_DESC"));
				mgtLinesVb.setMgtLineDescription(rs.getString("MGT_LINE_DESCRIPTION"));
				mgtLinesVb.setYtdCalcNt(rs.getInt("YTD_CALC_NT"));
				mgtLinesVb.setYtdCalc(rs.getInt("YTD_CALC"));
				mgtLinesVb.setSignChange(rs.getInt("SIGN_CHANGE"));
				mgtLinesVb.setBetterWorseInd(rs.getString("BETTER_WORSE_IND"));
				mgtLinesVb.setConversion(rs.getString("CONVERSION"));
				mgtLinesVb.setMgtTypeNt(rs.getInt("MGT_TYPE_NT"));
				mgtLinesVb.setMgtType(rs.getInt("MGT_TYPE"));
				mgtLinesVb.setMgtStatusNt(rs.getInt("MGT_STATUS_NT"));
				mgtLinesVb.setMgtStatus(rs.getInt("MGT_STATUS"));
				mgtLinesVb.setDbStatus(rs.getInt("MGT_STATUS"));
				mgtLinesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mgtLinesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtLinesVb.setMaker(rs.getInt("MAKER"));
				mgtLinesVb.setVerifier(rs.getInt("VERIFIER"));
				mgtLinesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mgtLinesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtLinesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mgtLinesVb;
			}
		};
		return mapper;
	}
	@Override
	protected List<MgtLinesVb> selectApprovedRecord(MgtLinesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MgtLinesVb> doSelectPendingRecord(MgtLinesVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<MgtLinesVb> getQueryResultsForReview(MgtLinesVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	public List<MgtLinesVb> getQueryPopupResults(MgtLinesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MGT_LINE_LEVEL," +
				"TAppr.MGT_LINE, TAppr.MGT_LINE_DESCRIPTION, TAppr.RECORD_INDICATOR From MGT_LINES TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From MGT_LINES_PEND TPend Where TPend.MGT_LINE = TAppr.MGT_LINE) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.MGT_LINE_LEVEL," +
				"TPend.MGT_LINE, TPend.MGT_LINE_DESCRIPTION, TPend.RECORD_INDICATOR From MGT_LINES_PEND TPend ");
		try
		{
			if (dObj.getMgtStatus() != -1)
			{
				params.addElement(dObj.getMgtStatus());
				CommonUtils.addToQuery("TAppr.MGT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_STATUS = ?", strBufPending);
			}
			
			if (dObj.getMgtLineLevel() != -1 &&  dObj.getMgtLineLevel() != 0)
			{
				params.addElement(dObj.getMgtLineLevel());
				CommonUtils.addToQuery("TAppr.MGT_LINE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_LINE_LEVEL = ?", strBufPending);
			}
			if (dObj.getSourceType() != -1)
			{
				params.addElement(dObj.getSourceType());
				CommonUtils.addToQuery("TAppr.SOURCE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtLine()))
			{
				params.addElement("%" + dObj.getMgtLine()+ "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_LINE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_LINE) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtLineShortDesc()))
			{
				params.addElement("%" + dObj.getMgtLineShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_LINE_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_LINE_SHORT_DESC) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtLineDescription().toUpperCase()))
			{
				params.addElement("%" + dObj.getMgtLineDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_LINE_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_LINE_DESCRIPTION) like ?", strBufPending);
			}
			if (dObj.getYtdCalc() != -1)
			{
				params.addElement(dObj.getYtdCalc());
				CommonUtils.addToQuery("TAppr.YTD_CALC = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YTD_CALC = ?", strBufPending);
			}
			if (dObj.getSignChange() != 0)
			{
				params.addElement(dObj.getSignChange());
				CommonUtils.addToQuery("TAppr.SIGN_CHANGE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SIGN_CHANGE = ?", strBufPending);
			}
			if (!"-1".equalsIgnoreCase(dObj.getBetterWorseInd()) && ValidationUtil.isValid(dObj.getBetterWorseInd()))
			{
				params.addElement(dObj.getBetterWorseInd().toUpperCase());
				CommonUtils.addToQuery("TAppr.BETTER_WORSE_IND = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BETTER_WORSE_IND = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConversion()))
			{
				params.addElement(dObj.getConversion().toUpperCase());
				CommonUtils.addToQuery("TAppr.CONVERSION = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONVERSION = ?", strBufPending);
			}
			if (dObj.getMgtType() != -1 && dObj.getMgtType() != 0)
			{
				params.addElement(dObj.getMgtType());
				CommonUtils.addToQuery("TAppr.MGT_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_TYPE = ?", strBufPending);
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
			String orderBy = " Order By MGT_LINE_LEVEL, MGT_LINE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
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
	public List<MgtLinesVb> getQueryResults(MgtLinesVb dObj, int intStatus){

		List<MgtLinesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MGT_LINE_LEVEL," +
			"(SELECT MGT_LINE_LEVEL_DESCRIPTION FROM MGT_LINE_LEVELS MGLL WHERE MGLL.MGT_LINE_LEVEL= TAppr.MGT_LINE_LEVEL) AS MGT_LINE_LEVEL_DESC, TAppr.SOURCE_TYPE_NT, " + 
			"TAppr.SOURCE_TYPE,TAppr.MGT_LINE,TAppr.MGT_LINE_SHORT_DESC,TAppr.MGT_LINE_DESCRIPTION, " + 
			"TAppr.YTD_CALC_NT,TAppr.YTD_CALC,TAppr.SIGN_CHANGE,TAppr.BETTER_WORSE_IND,TAppr.CONVERSION, " + 
			"TAppr.MGT_TYPE_NT,TAppr.MGT_TYPE,TAppr.MGT_STATUS_NT,TAppr.MGT_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_LINES TAppr Where TAppr.MGT_LINE = ?");
		StringBuffer strBufPending = new StringBuffer("Select TPend.MGT_LINE_LEVEL,TPend.SOURCE_TYPE_NT," +
			"(SELECT MGT_LINE_LEVEL_DESCRIPTION FROM MGT_LINE_LEVELS MGLL WHERE MGLL.MGT_LINE_LEVEL= TPend.MGT_LINE_LEVEL) AS MGT_LINE_LEVEL_DESC," + 
			"TPend.SOURCE_TYPE,TPend.MGT_LINE,TPend.MGT_LINE_SHORT_DESC,TPend.MGT_LINE_DESCRIPTION, " + 
			"TPend.YTD_CALC_NT,TPend.YTD_CALC,TPend.SIGN_CHANGE,TPend.BETTER_WORSE_IND,TPend.CONVERSION, " + 
			"TPend.MGT_TYPE_NT,TPend.MGT_TYPE,TPend.MGT_STATUS_NT,TPend.MGT_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_LINES_PEND TPend Where TPend.MGT_LINE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMgtLine());//[MGT_LINE]

		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strBufPending.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove));
			else
				logger.error(((strBufPending == null) ? "strQueryPend is Null" : strBufPending));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "MgtLines";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtLines");
		tableName = "MGT_LINES";
		childTableName = "MGT_LINES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(MgtLinesVb vObject) {
		try {
			deleteUplRecord(vObject);
			getMgtCalculationsDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(MgtLinesVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getMgtCalculations() != null){
				for (MgtCalculationsVb vObjectlocal: vObject.getMgtCalculations()) {
					if(!vObjectlocal.isChecked() || !isHavingValidData(vObjectlocal))continue;
					retVal = getMgtCalculationsDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<MgtCalculationsVb> objCollection = null;
			if("Approve".equalsIgnoreCase(getStrCurrentOperation()) && !isChildSelected(vObject.getMgtCalculations())){
				MgtCalculationsVb vObjectlocal = new MgtCalculationsVb();
				vObjectlocal.setRecordIndicator(Constants.STATUS_PENDING);
				vObjectlocal.setMgtLine(vObject.getMgtLine());
				objCollection = getMgtCalculationsDao().getQueryResults(vObjectlocal,Constants.STATUS_PENDING);
				if(objCollection != null && objCollection.size()>0){
					for (MgtCalculationsVb object: objCollection) {
						object.setChecked(true);
						retVal = getMgtCalculationsDao().doInsertionUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			}
			if("Modify".equalsIgnoreCase(getStrCurrentOperation())){
				MgtCalculationsVb vObjectlocal = new MgtCalculationsVb();
				vObjectlocal.setRecordIndicator(Constants.STATUS_PENDING);
				vObjectlocal.setMgtLine(vObject.getMgtLine());
				objCollection = getMgtCalculationsDao().getQueryResults(vObjectlocal,Constants.STATUS_PENDING);
				if(objCollection != null && !objCollection.isEmpty()){
					for (MgtCalculationsVb object : objCollection) {
						object.setChecked(true);
					}	
					for (MgtCalculationsVb object : objCollection) {
						for (MgtCalculationsVb lObject: vObject.getMgtCalculations()) {
							if(object.getMgtLine().equalsIgnoreCase(lObject.getMgtLine()) && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					for (MgtCalculationsVb object: objCollection) {
						if(!vObjectlocal.isChecked() || !isHavingValidData(object))continue;
						retVal = getMgtCalculationsDao().doInsertionUplRecord(vObjectlocal);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private boolean isHavingValidData(MgtCalculationsVb vObjCalcs){
		if(!ValidationUtil.isValid(vObjCalcs.getMgtLineLevel()) || vObjCalcs.getMgtLineLevel() == -1 || !ValidationUtil.isValid(vObjCalcs.getMgtLine()) 
				||!ValidationUtil.isValid(vObjCalcs.getOperand()) || "-1".equalsIgnoreCase(vObjCalcs.getOperand()) || !ValidationUtil.isValid(vObjCalcs.getMgtSequence())
				||!ValidationUtil.isValid(vObjCalcs.getMgtLineStart()) || !ValidationUtil.isValid(vObjCalcs.getMgtLineEnd())
				||!ValidationUtil.isValid(vObjCalcs.getMgtCalcStatus()) || vObjCalcs.getMgtCalcStatus() == -1){
			return false;
		}
		return true;
	}
	private boolean isChildSelected(List<MgtCalculationsVb> mgtCalculations) {
		if(mgtCalculations != null && !mgtCalculations.isEmpty()){
			for (MgtCalculationsVb vObjectlocal: mgtCalculations) {
				if(vObjectlocal.isChecked()) return true;
			}
		}
		return false;
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(MgtLinesVb vObject) throws RuntimeCustomException{
		List<MgtLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			vObject.setVerifier(0);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.getMgtCalculations() != null && vObject.getSourceType() == 1){
			for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMgtCalculationsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(MgtLinesVb vObject) throws RuntimeCustomException{
		List<MgtLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.getMgtCalculations() != null && vObject.getSourceType() == 1){
			for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMgtCalculationsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(MgtLinesVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = vObject.getSourceType() ==1 && isChildSelected(vObject.getMgtCalculations());
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(MgtLinesVb vObject){
		setServiceDefaults();
		boolean isChildSelected = vObject.getSourceType() ==1 && isChildSelected(vObject.getMgtCalculations());
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(MgtLinesVb vObject) {
		List<MgtLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		MgtLinesVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		vObject.setMgtStatus(vObject.getDbStatus());
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (getStatus(vObjectLocal) == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObjectLocal.getSourceType() == 1){
			MgtCalculationsVb dObj = new MgtCalculationsVb();
			dObj.setMgtLine(vObject.getMgtLine());
			dObj.setMgtLineLevel(vObject.getMgtLineLevel());
			dObj.setRecordIndicator(0);
			dObj.setMgtCalcStatus(0);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<MgtCalculationsVb> mgtCalculations = getMgtCalculationsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
			for(MgtCalculationsVb lObject : mgtCalculations){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMgtCalculationsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getMgtCalculations());
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
	   	}
		// insert the record into pending table with status 3 - deletion
		vObject.setVerifier(0);
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectLocal.setVerifier(0);
		vObjectLocal.setMaker(intCurrentUserId);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(MgtCalculationsVb pObject,List<MgtCalculationsVb> mgtCalculations){
		if(mgtCalculations == null || mgtCalculations.isEmpty() || pObject == null)
			return;
		for(MgtCalculationsVb lObject :mgtCalculations){
			if(lObject.getMgtSequence() ==pObject.getMgtSequence()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setMgtCalcStatus(pObject.getMgtCalcStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(MgtLinesVb vObject) {
		ExceptionCode exceptionCode = null;
		for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMgtCalculationsDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprParentRecord(MgtLinesVb vObject){
		List<MgtLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		MgtLinesVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (getStatus(vObjectLocal) == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObjectLocal.getSourceType() == 1){
			MgtCalculationsVb dObj = new MgtCalculationsVb();
			dObj.setMgtLine(vObject.getMgtLine());
			dObj.setMgtLineLevel(vObject.getMgtLineLevel());
			dObj.setRecordIndicator(0);
			dObj.setMgtCalcStatus(0);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<MgtCalculationsVb> mgtCalculations = getMgtCalculationsDao().getQueryResults(dObj, Constants.STATUS_ZERO);
			for(MgtCalculationsVb lObject : mgtCalculations){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMgtCalculationsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();			
				updateofChildDelete(lObject, vObject.getMgtCalculations());	
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setMgtStatus(Constants.PASSIVATE);			
			vObject.setMgtStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(MgtCalculationsVb vObject,List<MgtCalculationsVb> mgtCalculations){
		if(mgtCalculations == null || mgtCalculations.isEmpty() || vObject == null)
			return;
		for(MgtCalculationsVb lObject :mgtCalculations){
			if(lObject.getMgtSequence() ==vObject.getMgtSequence()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setMgtCalcStatus(vObject.getMgtCalcStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(MgtLinesVb vObject){
		ExceptionCode exceptionCode = null;
		for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMgtCalculationsDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doApproveRecord(MgtLinesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		MgtLinesVb oldContents = null;
		MgtLinesVb vObjectlocal = null;
		List<MgtLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = vObject.getSourceType() == 1 && isChildSelected(vObject.getMgtCalculations());
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getMgtCalculationsDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If record already exists in the approved table, reject the addition
			if (collTemp.isEmpty()){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = collTemp.get(0);
			vObjectlocal.setVerifier(intCurrentUserId);
			if (vObjectlocal.getMaker() == intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
			{
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = collTemp.get(0);
			}
			if(vObjectlocal.getSourceType() == 1){
				List<MgtCalculationsVb> mgtCalculations =  vObject.getMgtCalculations();
				//If None of the child is selected make a query and get all MgtCalculations for mgt Line.
				if(!isChildSelected){
					MgtCalculationsVb dObj = new MgtCalculationsVb();
					dObj.setMgtLine(vObject.getMgtLine());
					dObj.setMgtLineLevel(vObject.getMgtLineLevel());
					dObj.setRecordIndicator(4);
					dObj.setVerificationRequired(vObject.isVerificationRequired());
					dObj.setStaticDelete(vObject.isStaticDelete());
					mgtCalculations = getMgtCalculationsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
				}
				for(MgtCalculationsVb lObject : mgtCalculations){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMgtCalculationsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					if(!isChildSelected){
						updateofChildDelete(lObject, vObject.getMgtCalculations());
					}
				}
			}
			if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
			{
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Add";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					if(vObject.getSourceType() != 1 && vObjectlocal.getSourceType() != 1){
						getMgtCalculationsDao().deletePendingRecordByParent(vObjectlocal);
						getMgtCalculationsDao().doDeleteApprRecordByPatent(vObjectlocal);
					}
					vObjectlocal.setVerifier(getIntCurrentUserId());
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);					
					retVal = doUpdateAppr(vObjectlocal);
				}

				// Modify the existing contents of the record in Approved table

				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setMgtStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setMgtStatus(Constants.PASSIVATE); //monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					vObject.setRecordIndicator(-1);//monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);
			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setVerifier(intCurrentUserId);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(MgtLinesVb vObject)throws RuntimeCustomException {
		MgtLinesVb vObjectlocal = null;
		List<MgtLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = vObject.getSourceType() == 1 && isChildSelected(vObject.getMgtCalculations());
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getMgtCalculationsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(vObjectlocal.getSourceType() == 1){
				MgtCalculationsVb dObj = new MgtCalculationsVb();
				dObj.setMgtLine(vObject.getMgtLine());
				dObj.setMgtLineLevel(vObject.getMgtLineLevel());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<MgtCalculationsVb> mgtCalculations = getMgtCalculationsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			
				for(MgtCalculationsVb lObject : mgtCalculations){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMgtCalculationsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getMgtCalculations());
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(MgtLinesVb vObject) throws RuntimeCustomException {
		List<MgtLinesVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		MgtLinesVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectLocal = collTemp.get(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.getSourceType() == 1){
			for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
				if(lObject.isChecked()){
					isChildSelected = true;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					if(lObject.isNewRecord()){
						exceptionCode = getMgtCalculationsDao().doInsertApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else{
						exceptionCode = getMgtCalculationsDao().doUpdateApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			}
		}else if(vObjectLocal.getSourceType() == 1 && vObject.getSourceType() != 1){
			//Delete the calculations for the MGT Line
			getMgtCalculationsDao().deletePendingRecordByParent(vObjectLocal);
			getMgtCalculationsDao().doDeleteApprRecordByPatent(vObjectLocal);
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(MgtLinesVb vObject) throws RuntimeCustomException {
		List<MgtLinesVb> collTemp = null;
		MgtLinesVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = vObject.getSourceType() == 1 && isChildSelected(vObject.getMgtCalculations());

		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = collTemp.get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_INSERT);
					retVal = doUpdatePend(vObject);
				}else{
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_UPDATE);
					retVal = doUpdatePend(vObject);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
		
		}else{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		if(vObjectlocal.getSourceType() == 1 && vObjectlocal.getMgtCalculations() != null){
			for(MgtCalculationsVb lObject : vObject.getMgtCalculations()){
				if(lObject.isChecked()){
					isChildSelected = true;
					if(lObject.isNewRecord()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getMgtCalculationsDao().doInsertRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else{
						exceptionCode = getMgtCalculationsDao().doUpdateRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("MGT Calculations - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("MGT Calculations - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			}
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected int getStatus(MgtLinesVb records){return records.getMgtStatus();}

	@Override
	protected void setStatus(MgtLinesVb vObject,int status){vObject.setMgtStatus(status);}

	@Override
	protected int doInsertionAppr(MgtLinesVb vObject){
		String query = "Insert Into MGT_LINES( " + 
		"MGT_LINE_LEVEL, SOURCE_TYPE_NT, SOURCE_TYPE, MGT_LINE, MGT_LINE_SHORT_DESC, MGT_LINE_DESCRIPTION, " + 
			" YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, CONVERSION, MGT_TYPE_NT, MGT_TYPE, " + 
			" MGT_STATUS_NT, MGT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getSourceTypeNt(), vObject.getSourceType(),
			 vObject.getMgtLine(), vObject.getMgtLineShortDesc(), vObject.getMgtLineDescription(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getMgtTypeNt(), vObject.getMgtType(), vObject.getMgtStatusNt(),
			 vObject.getMgtStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MgtLinesVb vObject){
		String query = "Insert Into MGT_LINES_PEND( " + 
		"MGT_LINE_LEVEL, SOURCE_TYPE_NT, SOURCE_TYPE, MGT_LINE, MGT_LINE_SHORT_DESC, MGT_LINE_DESCRIPTION, " + 
			" YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, CONVERSION, MGT_TYPE_NT, MGT_TYPE, " + 
			" MGT_STATUS_NT, MGT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getSourceTypeNt(), vObject.getSourceType(),
			 vObject.getMgtLine(), vObject.getMgtLineShortDesc(), vObject.getMgtLineDescription(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getMgtTypeNt(), vObject.getMgtType(), vObject.getMgtStatusNt(),
			 vObject.getMgtStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(MgtLinesVb vObject){
		String query = "Insert Into MGT_LINES_UPL( " + 
			"MGT_LINE_LEVEL, SOURCE_TYPE_NT, SOURCE_TYPE, MGT_LINE, MGT_LINE_SHORT_DESC, MGT_LINE_DESCRIPTION, " + 
			" YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, CONVERSION, MGT_TYPE_NT, MGT_TYPE, " + 
			" MGT_STATUS_NT, MGT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getSourceTypeNt(), vObject.getSourceType(),
			 vObject.getMgtLine(), vObject.getMgtLineShortDesc(), vObject.getMgtLineDescription(),
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(),
			 vObject.getConversion(), vObject.getMgtTypeNt(), vObject.getMgtType(), vObject.getMgtStatusNt(),
			 vObject.getMgtStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(MgtLinesVb vObject){
		String query = "Insert Into MGT_LINES_PEND( " + 
		"MGT_LINE_LEVEL, SOURCE_TYPE_NT, SOURCE_TYPE, MGT_LINE, MGT_LINE_SHORT_DESC, MGT_LINE_DESCRIPTION, " + 
			" YTD_CALC_NT, YTD_CALC, SIGN_CHANGE, BETTER_WORSE_IND, CONVERSION, MGT_TYPE_NT, MGT_TYPE, " + 
			" MGT_STATUS_NT, MGT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getSourceTypeNt(), vObject.getSourceType(), 
			 vObject.getMgtLine(), vObject.getMgtLineShortDesc(), vObject.getMgtLineDescription(), 
			 vObject.getYtdCalcNt(), vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(), 
			 vObject.getConversion(), vObject.getMgtTypeNt(), vObject.getMgtType(), vObject.getMgtStatusNt(), 
			 vObject.getMgtStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MgtLinesVb vObject){
		String query = "Update MGT_LINES Set " + 
		"MGT_LINE_LEVEL = ?, SOURCE_TYPE_NT = ?, SOURCE_TYPE = ?, MGT_LINE_SHORT_DESC = ?, " + 
		" MGT_LINE_DESCRIPTION = ?, YTD_CALC_NT = ?, YTD_CALC = ?, SIGN_CHANGE = ?, BETTER_WORSE_IND = ?, " + 
		" CONVERSION = ?, MGT_TYPE_NT = ?, MGT_TYPE = ?, MGT_STATUS_NT = ?, MGT_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where MGT_LINE = ? ";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getSourceTypeNt(), vObject.getSourceType(),
		 vObject.getMgtLineShortDesc(), vObject.getMgtLineDescription(), vObject.getYtdCalcNt(),
		 vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(), vObject.getConversion(),
		 vObject.getMgtTypeNt(), vObject.getMgtType(), vObject.getMgtStatusNt(), vObject.getMgtStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMgtLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MgtLinesVb vObject){
		String query = "Update MGT_LINES_PEND Set " + 
		"MGT_LINE_LEVEL = ?, SOURCE_TYPE_NT = ?, SOURCE_TYPE = ?, MGT_LINE_SHORT_DESC = ?, " +
		"MGT_LINE_DESCRIPTION = ?, YTD_CALC_NT = ?, YTD_CALC = ?, SIGN_CHANGE = ?, BETTER_WORSE_IND = ?, " +
		"CONVERSION = ?, MGT_TYPE_NT = ?, MGT_TYPE = ?, MGT_STATUS_NT = ?, MGT_STATUS = ?, " +
		"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " +
		"DATE_LAST_MODIFIED = GetDate() " + 
		"Where MGT_LINE = ? ";

		Object args[] = {vObject.getMgtLineLevel(), vObject.getSourceTypeNt(), vObject.getSourceType(), 
		vObject.getMgtLineShortDesc(), vObject.getMgtLineDescription(), vObject.getYtdCalcNt(),
		vObject.getYtdCalc(), vObject.getSignChange(), vObject.getBetterWorseInd(), vObject.getConversion(), 
		vObject.getMgtTypeNt(), vObject.getMgtType(), vObject.getMgtStatusNt(), vObject.getMgtStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
		vObject.getVerifier(), vObject.getInternalStatus(),	vObject.getMgtLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MgtLinesVb vObject){
		String query = "Delete From MGT_LINES Where MGT_LINE = ? " ;
		Object args[] = {vObject.getMgtLine()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MgtLinesVb vObject){
		String query = "Delete From MGT_LINES_PEND Where MGT_LINE = ? " ;
		Object args[] = {vObject.getMgtLine()};
		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MgtLinesVb vObject){
		String query = "Delete From MGT_LINES_UPL Where " + 
		"MGT_LINE = ? " ;

		Object args[] = {vObject.getMgtLine()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MgtLinesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MGT_LINE:" + vObject.getMgtLine();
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
	protected String getAuditString(MgtLinesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getMgtLineLevel());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceType());
			strAudit.append("!|#");
			if(vObject.getMgtLine() != null)
				strAudit.append(vObject.getMgtLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLineShortDesc() != null)
				strAudit.append(vObject.getMgtLineShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLineDescription() != null)
				strAudit.append(vObject.getMgtLineDescription().trim());
			else
				strAudit.append("NULL");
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

			strAudit.append(vObject.getMgtTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMgtType());
			strAudit.append("!|#");
			strAudit.append(vObject.getMgtStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMgtStatus());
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
	public MgtCalculationsDao getMgtCalculationsDao() {
		return mgtCalculationsDao;
	}
	public void setMgtCalculationsDao(MgtCalculationsDao mgtCalculationsDao) {
		this.mgtCalculationsDao = mgtCalculationsDao;
	}
}
