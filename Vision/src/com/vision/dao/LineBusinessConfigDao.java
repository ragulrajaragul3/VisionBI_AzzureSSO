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
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.LineBusinessConfigVb;

public class LineBusinessConfigDao extends AbstractDao<LineBusinessConfigVb>{
	//private LineBusinessConfigDetDao lineBusinessConfigDetDao;
	@Override
	protected void setServiceDefaults(){
		serviceName = "LineBusinessConfig";
		serviceDesc = CommonUtils.getResourceManger().getString("lineBusinessConfig");//"LE Book";
		tableName = "LINE_BUSINESS_CONFIG";
		childTableName = "LINE_BUSINESS_CONFIG";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LineBusinessConfigVb lineBusinessConfigVb = new LineBusinessConfigVb();
				lineBusinessConfigVb.setCountry(rs.getString("COUNTRY"));
				lineBusinessConfigVb.setLeBook(rs.getString("LE_BOOK"));
				lineBusinessConfigVb.setIncomeLineId(rs.getString("INCOME_LINE_ID"));
				lineBusinessConfigVb.setIncomeLineIdDescription(rs.getString("INCOME_LINE_DESCRIPTION"));
				lineBusinessConfigVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return lineBusinessConfigVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LineBusinessConfigVb lineBusinessConfigVb = new LineBusinessConfigVb();
				lineBusinessConfigVb.setCountry(rs.getString("COUNTRY"));
				lineBusinessConfigVb.setLeBook(rs.getString("LE_BOOK"));
				lineBusinessConfigVb.setIncomeLineId(rs.getString("INCOME_LINE_ID"));
				lineBusinessConfigVb.setIncomeLineIdDescription(rs.getString("INCOME_LINE_DESCRIPTION"));
				lineBusinessConfigVb.setProductGroup(rs.getString("PRODUCT_GROUP"));
				lineBusinessConfigVb.setProductCode(rs.getString("PRODUCT_CODE"));
				lineBusinessConfigVb.setProductCodeDesc(rs.getString("PRODUCT_CODE_DESC"));
				lineBusinessConfigVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				lineBusinessConfigVb.setSourceId(rs.getString("SOURCE_ID"));
				lineBusinessConfigVb.setTransactionChannelAt(rs.getInt("TRANSACTION_CHANNEL_AT"));
				lineBusinessConfigVb.setTransactionChannel(rs.getString("TRANSACTION_CHANNEL"));
				lineBusinessConfigVb.setLineType(rs.getString("LINE_TYPE"));
				lineBusinessConfigVb.setCurrecny(rs.getString("CURRENCY"));
				lineBusinessConfigVb.setProcessingType(rs.getString("PROCESSING_TYPE"));
				lineBusinessConfigVb.setRecurringFrequencyAt(rs.getInt("RECURRING_FREQUENCY_AT"));
				lineBusinessConfigVb.setRecurringFrequency(rs.getString("RECURRING_FREQUENCY"));
				if(rs.getString("TRANSACTION_QUERY") != null)
					lineBusinessConfigVb.setTransactionQuery(rs.getString("TRANSACTION_QUERY"));
				if(rs.getString("NEXT_PROCESS_DATE") != null)
					lineBusinessConfigVb.setNextProcessDate(rs.getString("NEXT_PROCESS_DATE"));
				lineBusinessConfigVb.setLineBusConfigStatusNt(rs.getInt("LINE_BUS_CONFIG_STATUS_NT"));
				lineBusinessConfigVb.setLineBusConfigStatus(rs.getInt("LINE_BUS_CONFIG_STATUS"));
				lineBusinessConfigVb.setDbStatus(rs.getInt("LINE_BUS_CONFIG_STATUS"));
				lineBusinessConfigVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lineBusinessConfigVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lineBusinessConfigVb.setMaker(rs.getLong("MAKER"));
				lineBusinessConfigVb.setVerifier(rs.getLong("VERIFIER"));
				lineBusinessConfigVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lineBusinessConfigVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				lineBusinessConfigVb.setDateCreation(rs.getString("DATE_CREATION"));
				return lineBusinessConfigVb;
			}
		};
		return mapper;
	}
	@Override
	public List<LineBusinessConfigVb> getQueryPopupResults(LineBusinessConfigVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.INCOME_LINE_ID, TAppr.INCOME_LINE_DESCRIPTION, TAppr.RECORD_INDICATOR From LINE_BUSINESS_CONFIG TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From LINE_BUSINESS_CONFIG_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.INCOME_LINE_ID = TAppr.INCOME_LINE_ID) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.INCOME_LINE_ID, TPend.INCOME_LINE_DESCRIPTION, TPend.RECORD_INDICATOR From LINE_BUSINESS_CONFIG_PEND TPend ");
		try
		{
			if (dObj.getLineBusConfigStatus() != -1)
			{
				params.addElement(new Integer(dObj.getLineBusConfigStatus()));
				CommonUtils.addToQuery("TAppr.LINE_BUS_CONFIG_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LINE_BUS_CONFIG_STATUS = ?", strBufPending);
			}
			
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) LIKE ?", strBufPending);
			}
			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [LEGAL_VEHICLE] should be included in the query
			if (ValidationUtil.isValid(dObj.getIncomeLineId()))
			{
				params.addElement("%" + dObj.getIncomeLineId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.INCOME_LINE_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INCOME_LINE_ID) LIKE ?", strBufPending);
			}

			//check if the column [LEB_DESCRIPTION] should be included in the query
			if (ValidationUtil.isValid(dObj.getIncomeLineIdDescription()))
			{
				params.addElement("%" + dObj.getIncomeLineIdDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.INCOME_LINE_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.INCOME_LINE_DESCRIPTION) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductGroup()) && !"-1".equalsIgnoreCase(dObj.getProductGroup()))
			{
				params.addElement(dObj.getProductGroup());
				CommonUtils.addToQuery("TAppr.PRODUCT_GROUP = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_GROUP = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductCode()))
			{
				params.addElement("%"+dObj.getProductCode().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.PRODUCT_CODE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.PRODUCT_CODE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCurrecny()))
			{
				params.addElement("%"+dObj.getCurrecny().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CURRENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionChannel()) && !"-1".equalsIgnoreCase(dObj.getTransactionChannel()))
			{
				params.addElement(dObj.getTransactionChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CHANNEL = ?", strBufPending);
			}
			if (ValidationUtil.isValidId(dObj.getSourceId())  && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(new Integer(dObj.getSourceId()));
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValidId(dObj.getRecurringFrequency())  && !"-1".equalsIgnoreCase(dObj.getRecurringFrequency()))
			{
				params.addElement(dObj.getRecurringFrequency());
				CommonUtils.addToQuery("TAppr.RECURRING_FREQUENCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECURRING_FREQUENCY = ?", strBufPending);
			}
			if (ValidationUtil.isValidId(dObj.getProcessingType())  && !"-1".equalsIgnoreCase(dObj.getProcessingType()))
			{
				params.addElement(dObj.getProcessingType());
				CommonUtils.addToQuery("TAppr.PROCESSING_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROCESSING_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTransactionQuery()))
			{
				params.addElement("%"+dObj.getTransactionQuery().toUpperCase()+"%");
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_QUERY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.TRANSACTION_QUERY) like ?", strBufPending);
			}
			if (ValidationUtil.isValidId(dObj.getNextProcessDate()))
			{
				params.addElement(dObj.getNextProcessDate());
				CommonUtils.addToQuery("TAppr.NEXT_PROCESS_DATE = to_date(?,'DD-MM-RRRR')", strBufApprove);
				CommonUtils.addToQuery("TPend.NEXT_PROCESS_DATE = to_date(?,'DD-MM-RRRR')", strBufPending);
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
			String orderBy = " Order By COUNTRY, LE_BOOK ";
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
	public List<LineBusinessConfigVb> getQueryResults(LineBusinessConfigVb dObj, int intStatus){

		List<LineBusinessConfigVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.INCOME_LINE_ID, TAppr.INCOME_LINE_DESCRIPTION, TAppr.PRODUCT_GROUP, "+
				"TAppr.PRODUCT_CODE, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE  PRODUCT = TAppr.PRODUCT_CODE) PRODUCT_CODE_DESC, TAppr.SOURCE_ID_NT,"+ 
				"TAppr.SOURCE_ID, TAppr.TRANSACTION_CHANNEL_AT, TAppr.TRANSACTION_CHANNEL, TAppr.LINE_TYPE, TAppr.CURRENCY, TAppr.PROCESSING_TYPE, TAppr.RECURRING_FREQUENCY_AT, TAppr.RECURRING_FREQUENCY, TAppr.TRANSACTION_QUERY, Format(TAppr.NEXT_PROCESS_DATE, 'DD-MM-RRRR') NEXT_PROCESS_DATE, TAppr.LINE_BUS_CONFIG_STATUS_NT, TAppr.LINE_BUS_CONFIG_STATUS, "+
				"TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION"+				" From LINE_BUSINESS_CONFIG TAppr " + 
				"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? and TAppr.INCOME_LINE_ID = ? ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.INCOME_LINE_ID, TPend.INCOME_LINE_DESCRIPTION, TPend.PRODUCT_GROUP, "+
				"TPend.PRODUCT_CODE, (SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES WHERE  PRODUCT = TPend.PRODUCT_CODE) PRODUCT_CODE_DESC, TPend.SOURCE_ID_NT,"+ 
				"TPend.SOURCE_ID, TPend.TRANSACTION_CHANNEL_AT, TPend.TRANSACTION_CHANNEL, TPend.LINE_TYPE, TPend.CURRENCY, TPend.PROCESSING_TYPE, TPend.RECURRING_FREQUENCY_AT, TPend.RECURRING_FREQUENCY, TPend.TRANSACTION_QUERY, Format(TPend.NEXT_PROCESS_DATE, 'DD-MM-RRRR') NEXT_PROCESS_DATE, TPend.LINE_BUS_CONFIG_STATUS_NT, TPend.LINE_BUS_CONFIG_STATUS, "+
				"TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From LINE_BUSINESS_CONFIG_PEND TPend " + 
				"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? and TPend.INCOME_LINE_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());//[LE_BOOK]
		objParams[2] = new String(dObj.getIncomeLineId());//[LE_BOOK]

		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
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
	/*@Override
	protected ExceptionCode doInsertRecordForNonTrans(LineBusinessConfigVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LineBusinessConfigVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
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
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLineBusinessConfigDetDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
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
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(LineBusinessConfigVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LineBusinessConfigVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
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
		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLineBusinessConfigDetDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(LineBusinessConfigVb vObject) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LineBusinessConfigVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		LineBusinessConfigVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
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
		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getLineBusinessConfigDetDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getLineBusinessConfigDetDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", "-");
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
	protected ExceptionCode doUpdateRecordForNonTrans(LineBusinessConfigVb vObject) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LineBusinessConfigVb> collTemp = null;
		LineBusinessConfigVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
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
			}
		}
		else
		{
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
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setVerifier(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getLineBusinessConfigDetDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getLineBusinessConfigDetDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("Add")+" - "+rsb.getString("failed")+" - ", "-");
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
	protected ExceptionCode doDeleteApprRecordForNonTrans(LineBusinessConfigVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = false;
		for(LineBusinessConfigDetVb lObject :vObject.getDetailsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(LineBusinessConfigVb vObject){
		setServiceDefaults();
		boolean isChildSelected = false;
		for(LineBusinessConfigDetVb lObject :vObject.getDetailsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
			}
		}
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(LineBusinessConfigVb vObject) {
		ResourceBundle rsb = CommonUtils.getResourceManger(); 
		List<LineBusinessConfigVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		LineBusinessConfigVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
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
			if (vObjectLocal.getLineBusConfigStatus() == Constants.PASSIVATE){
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

		// insert the record into pending table with status 3 - deletion
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		vObjectLocal.setVerifier(0);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectLocal.setMaker(intCurrentUserId);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		LineBusinessConfigDetVb dObj = new LineBusinessConfigDetVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<LineBusinessConfigDetVb> leBookOff = getLineBusinessConfigDetDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(LineBusinessConfigDetVb lObject : leBookOff){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getLineBusinessConfigDetDao().doDeleteRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();
			updateRIofChildDelete(lObject, vObject.getDetailsList());
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(LineBusinessConfigDetVb pObject,List<LineBusinessConfigDetVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || pObject == null)
			return;
		for(LineBusinessConfigDetVb lObject :leBookOffsets){
			if(lObject.getFeesId().equalsIgnoreCase(pObject.getFeesId())){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setLineBusinessDetStatus(pObject.getLineBusinessDetStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(LineBusinessConfigVb vObject) {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ExceptionCode exceptionCode = null;
		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLineBusinessConfigDetDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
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
	private ExceptionCode doDeleteApprParentRecord(LineBusinessConfigVb vObject){
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<LineBusinessConfigVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		LineBusinessConfigVb vObjectLocal = null;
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
			if (vObjectLocal.getLineBusConfigStatus() == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setLineBusConfigStatus(Constants.PASSIVATE);
			vObject.setLineBusConfigStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		LineBusinessConfigDetVb dObj = new LineBusinessConfigDetVb();
		dObj.setCountry(vObject.getCountry());
		dObj.setLeBook(vObject.getLeBook());
		dObj.setRecordIndicator(0);
		dObj.setVerificationRequired(vObject.isVerificationRequired());
		dObj.setStaticDelete(vObject.isStaticDelete());
		List<LineBusinessConfigDetVb> leBookOff = getLineBusinessConfigDetDao().getQueryResults(dObj, Constants.STATUS_ZERO);
		for(LineBusinessConfigDetVb lObject : leBookOff){
			lObject.setVerificationRequired(vObject.isVerificationRequired());
			lObject.setStaticDelete(vObject.isStaticDelete());
			exceptionCode = getLineBusinessConfigDetDao().doDeleteApprRecordForNonTrans(lObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
				if(index >=0 ){
					strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
				}else{
					strErrorDesc +=" "+exceptionCode.getErrorMsg();
				}
				exceptionCode = getResultObject(exceptionCode.getErrorCode());
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = exceptionCode.getErrorCode();			
			updateofChildDelete(lObject, vObject.getDetailsList());	
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setLineBusConfigStatus(0);
			exceptionCode = writeAuditLog(vObject,vObjectLocal);
		}else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(LineBusinessConfigDetVb vObject,List<LineBusinessConfigDetVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || vObject == null)
			return;
		for(LineBusinessConfigDetVb lObject :leBookOffsets){
			if(lObject.getFeesId().equalsIgnoreCase(vObject.getFeesId())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setLineBusinessDetStatus(vObject.getLineBusinessDetStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(LineBusinessConfigVb vObject){
		ResourceBundle rsb = CommonUtils.getResourceManger();
		ExceptionCode exceptionCode = null;
		for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLineBusinessConfigDetDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("delete")+" - "+rsb.getString("failed")+" -", "-");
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
	public ExceptionCode doApproveRecord(LineBusinessConfigVb vObject, boolean staticDelete) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		LineBusinessConfigVb oldContents = null;
		LineBusinessConfigVb vObjectlocal = null;
		List<LineBusinessConfigVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildModuleStatus(vObject.getCountry(),vObject.getLeBook()))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = false;
			for(LineBusinessConfigDetVb lObject :vObject.getDetailsList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getLineBusinessConfigDetDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -", "-");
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
			List<LineBusinessConfigDetVb> leBookOff =  vObject.getDetailsList();
			//If None of the child is selected make a query and get all leboffsets for lebook.
			if(!isChildSelected){
				LineBusinessConfigDetVb dObj = new LineBusinessConfigDetVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				leBookOff = getLineBusinessConfigDetDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			}
			for(LineBusinessConfigDetVb lObject : leBookOff){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLineBusinessConfigDetDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("approve")+" - "+rsb.getString("failed")+" -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if(!isChildSelected){
					updateofChildDelete(lObject, vObject.getDetailsList());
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
					vObjectlocal.setVerifier(getIntCurrentUserId());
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
					vObjectlocal.setLineBusConfigStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setLineBusConfigStatus(Constants.PASSIVATE); //monday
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
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(LineBusinessConfigVb vObject)throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		LineBusinessConfigVb vObjectlocal = null;
		List<LineBusinessConfigVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = false;
			for(LineBusinessConfigDetVb lObject :vObject.getDetailsList()){
				if(lObject.isChecked()){
					isChildSelected = true;
				}
			}
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(LineBusinessConfigDetVb lObject : vObject.getDetailsList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getLineBusinessConfigDetDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -", "-");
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
			LineBusinessConfigDetVb dObj = new LineBusinessConfigDetVb();
			dObj.setCountry(vObject.getCountry());
			dObj.setLeBook(vObject.getLeBook());
			dObj.setRecordIndicator(4);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<LineBusinessConfigDetVb> leBookOff = (List<LineBusinessConfigDetVb>) getLineBusinessConfigDetDao().getQueryResults(dObj, Constants.STATUS_PENDING);
		
			for(LineBusinessConfigDetVb lObject : leBookOff){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getLineBusinessConfigDetDao().doRejectRecord(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("lineBusinessConfig")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getDetailsList());
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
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
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}*/
	@Override
	protected List<LineBusinessConfigVb> selectApprovedRecord(LineBusinessConfigVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LineBusinessConfigVb> doSelectPendingRecord(LineBusinessConfigVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<LineBusinessConfigVb> getQueryResultsForReview(LineBusinessConfigVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	protected int getStatus(LineBusinessConfigVb records){return records.getLineBusConfigStatus();}

	@Override
	protected void setStatus(LineBusinessConfigVb vObject,int status){vObject.setLineBusConfigStatus(status);}
	@Override
	protected int doInsertionAppr(LineBusinessConfigVb vObject){
		String query = "Insert Into LINE_BUSINESS_CONFIG (COUNTRY, LE_BOOK, INCOME_LINE_ID, INCOME_LINE_DESCRIPTION, PRODUCT_GROUP, PRODUCT_CODE, "+
			"SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, LINE_TYPE, CURRENCY, PROCESSING_TYPE, RECURRING_FREQUENCY_AT, RECURRING_FREQUENCY, TRANSACTION_QUERY, NEXT_PROCESS_DATE, LINE_BUS_CONFIG_STATUS_NT, LINE_BUS_CONFIG_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(),
			vObject.getIncomeLineIdDescription(), vObject.getProductGroup(), vObject.getProductCode(), vObject.getSourceIdNt(), vObject.getSourceId(),
			vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getLineType(), vObject.getCurrecny(), vObject.getProcessingType(),
			vObject.getRecurringFrequencyAt(), vObject.getRecurringFrequency(), vObject.getTransactionQuery(), vObject.getNextProcessDate(),
			vObject.getLineBusConfigStatusNt(), vObject.getLineBusConfigStatus(),vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LineBusinessConfigVb vObject){
		String query = "Insert Into LINE_BUSINESS_CONFIG_PEND(COUNTRY, LE_BOOK, INCOME_LINE_ID, INCOME_LINE_DESCRIPTION, PRODUCT_GROUP, PRODUCT_CODE, "+
			"SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, LINE_TYPE, CURRENCY, PROCESSING_TYPE, RECURRING_FREQUENCY_AT, RECURRING_FREQUENCY, TRANSACTION_QUERY, NEXT_PROCESS_DATE, LINE_BUS_CONFIG_STATUS_NT, LINE_BUS_CONFIG_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(),
			vObject.getIncomeLineIdDescription(), vObject.getProductGroup(), vObject.getProductCode(), vObject.getSourceIdNt(), vObject.getSourceId(),
			vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getLineType(), vObject.getCurrecny(), vObject.getProcessingType(),
			vObject.getRecurringFrequencyAt(), vObject.getRecurringFrequency(), vObject.getTransactionQuery(), vObject.getNextProcessDate(),
			vObject.getLineBusConfigStatusNt(), vObject.getLineBusConfigStatus(),vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(LineBusinessConfigVb vObject){
		String query = "Insert Into LINE_BUSINESS_CONFIG_PEND(COUNTRY, LE_BOOK, INCOME_LINE_ID, INCOME_LINE_DESCRIPTION, PRODUCT_GROUP, PRODUCT_CODE, "+
			"SOURCE_ID_NT, SOURCE_ID, TRANSACTION_CHANNEL_AT, TRANSACTION_CHANNEL, LINE_TYPE, CURRENCY, PROCESSING_TYPE, RECURRING_FREQUENCY_AT, RECURRING_FREQUENCY, TRANSACTION_QUERY, NEXT_PROCESS_DATE, LINE_BUS_CONFIG_STATUS_NT, LINE_BUS_CONFIG_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId(),
			vObject.getIncomeLineIdDescription(), vObject.getProductGroup(), vObject.getProductCode(), vObject.getSourceIdNt(), vObject.getSourceId(),
			vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getLineType(), vObject.getCurrecny(), vObject.getProcessingType(),
			vObject.getRecurringFrequencyAt(), vObject.getRecurringFrequency(), vObject.getTransactionQuery(), vObject.getNextProcessDate(),
			vObject.getLineBusConfigStatusNt(), vObject.getLineBusConfigStatus(),vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);		
	}
	@Override
	protected int doUpdateAppr(LineBusinessConfigVb vObject){
		String query = "Update LINE_BUSINESS_CONFIG Set " + 
		" INCOME_LINE_DESCRIPTION = ?, PRODUCT_GROUP = ?, PRODUCT_CODE = ?, SOURCE_ID_NT = ?, SOURCE_ID = ?, TRANSACTION_CHANNEL_AT = ?, TRANSACTION_CHANNEL = ?, "
		+ "LINE_TYPE = ?, CURRENCY = ?, PROCESSING_TYPE = ?, RECURRING_FREQUENCY_AT = ?, RECURRING_FREQUENCY = ?, TRANSACTION_QUERY = ?, NEXT_PROCESS_DATE = CONVERT(datetime, ?, 103), LINE_BUS_CONFIG_STATUS_NT = ?, LINE_BUS_CONFIG_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where COUNTRY = ? " +
		" And LE_BOOK = ? and INCOME_LINE_ID = ? ";
		Object args[] = {vObject.getIncomeLineIdDescription(), vObject.getProductGroup(), vObject.getProductCode(), vObject.getSourceIdNt(), vObject.getSourceId(),
			vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getLineType(), vObject.getCurrecny(), vObject.getProcessingType(),
			vObject.getRecurringFrequencyAt(), vObject.getRecurringFrequency(), vObject.getTransactionQuery(), vObject.getNextProcessDate(),
			vObject.getLineBusConfigStatusNt(), vObject.getLineBusConfigStatus(),vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(LineBusinessConfigVb vObject){
		String query = "Update LINE_BUSINESS_CONFIG_PEND Set " + 
			" INCOME_LINE_DESCRIPTION = ?, PRODUCT_GROUP = ?, PRODUCT_CODE = ?, SOURCE_ID_NT = ?, SOURCE_ID = ?, TRANSACTION_CHANNEL_AT = ?, TRANSACTION_CHANNEL = ?, "+
			"LINE_TYPE = ?, CURRENCY = ?, PROCESSING_TYPE = ?, RECURRING_FREQUENCY_AT = ?, RECURRING_FREQUENCY = ?, TRANSACTION_QUERY = ?, "+
			"NEXT_PROCESS_DATE = CONVERT(datetime, ?, 103), LINE_BUS_CONFIG_STATUS_NT = ?, LINE_BUS_CONFIG_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
			" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
			"Where COUNTRY = ? " +
			" And LE_BOOK = ? and INCOME_LINE_ID = ? ";
		Object args[] = {vObject.getIncomeLineIdDescription(), vObject.getProductGroup(), vObject.getProductCode(), vObject.getSourceIdNt(), vObject.getSourceId(),
			vObject.getTransactionChannelAt(), vObject.getTransactionChannel(), vObject.getLineType(), vObject.getCurrecny(), vObject.getProcessingType(),
			vObject.getRecurringFrequencyAt(), vObject.getRecurringFrequency(), vObject.getTransactionQuery(), vObject.getNextProcessDate(),
			vObject.getLineBusConfigStatusNt(), vObject.getLineBusConfigStatus(),vObject.getRecordIndicatorNt(),
			vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(LineBusinessConfigVb vObject){
		String query = "Delete From LINE_BUSINESS_CONFIG Where " + 
		"COUNTRY = ? AND LE_BOOK = ? and INCOME_LINE_ID = ?" ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(LineBusinessConfigVb vObject){
		String query = "Delete From LINE_BUSINESS_CONFIG_PEND Where " + 
		"COUNTRY = ? AND LE_BOOK = ? and INCOME_LINE_ID = ?" ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getIncomeLineId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LineBusinessConfigVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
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
	protected String getAuditString(LineBusinessConfigVb vObject)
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

			if(vObject.getIncomeLineIdDescription() != null)
				strAudit.append(vObject.getIncomeLineIdDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductGroup() != null)
				strAudit.append(vObject.getProductGroup().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductCode() != null)
				strAudit.append(vObject.getProductCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getSourceIdNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceId());
			strAudit.append("!|#");

			strAudit.append(vObject.getTransactionChannelAt());
			strAudit.append("!|#");
			strAudit.append(vObject.getTransactionChannel());
			strAudit.append("!|#");
			
			if(vObject.getProcessingType() != null)
				strAudit.append(vObject.getProcessingType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLineType() != null)
				strAudit.append(vObject.getLineType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getCurrecny() != null)
				strAudit.append(vObject.getCurrecny().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getRecurringFrequencyAt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecurringFrequency());
			strAudit.append("!|#");			
			
			if(vObject.getTransactionQuery() != null)
				strAudit.append(vObject.getTransactionQuery().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getLineBusConfigStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLineBusConfigStatus());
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
	public RowMapper getMapper1(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AlphaSubTabVb transTypeConfigVb = new AlphaSubTabVb();
				transTypeConfigVb.setAlphaSubTab(rs.getString("PRODUCT_LEVEL_01"));
				transTypeConfigVb.setDescription(rs.getString("PRODUCT_LEVEL_01")+" - "+rs.getString("PRODUCT_LEVEL_01_DESC"));
				return transTypeConfigVb;
			}
		};
		return mapper;
	}		
	public List<AlphaSubTabVb> getProductLevel1(){
		StringBuffer strQueryAppr = new StringBuffer("SELECT PRODUCT_LEVEL_01, "+
			"(SELECT PRODUCT_ATTR_SHORT_DESC FROM PRODUCT_ATTRIBUTES WHERE PRODUCT_ATTRIBUTE = PRODUCT_LEVEL_01 AND PRODUCT_ATTRIBUTE_LEVEL = 1 AND PRODUCT_ATTR_STATUS = 0 ) PRODUCT_LEVEL_01_DESC "
			+ "FROM PRODUCT_LEVEL_01 where PRODUCT_LEVEL_STATUS = 0 order by PRODUCT_LEVEL_01");
		try
		{ 
			return getJdbcTemplate().query(strQueryAppr.toString(),getMapper1());
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	/*public LineBusinessConfigDetDao getLineBusinessConfigDetDao() {
		return lineBusinessConfigDetDao;
	}
	public void setLineBusinessConfigDetDao(
			LineBusinessConfigDetDao lineBusinessConfigDetDao) {
		this.lineBusinessConfigDetDao = lineBusinessConfigDetDao;
	}*/	
}
