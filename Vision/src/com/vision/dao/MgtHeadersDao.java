package com.vision.dao;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.Blob;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import oracle.sql.BLOB;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.CallableStatementCallback;
import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.lob.OracleLobHandler;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MgtBalancesVb;
import com.vision.vb.MgtDetailsVb;
import com.vision.vb.MgtHeadersResultVb;
import com.vision.vb.MgtHeadersVb;
import com.vision.vb.MgtValidationErrorsVb;
public class MgtHeadersDao extends AbstractDao<MgtHeadersVb> {
	private MgtDetailsDao mgtDetailsDao;
	private MgtBalancesDao mgtBalancesDao;
	private CommonDao commonDao; 
	
	@Override
	protected void setServiceDefaults(){
		serviceName = CommonUtils.getResourceManger().getString("mgtHeaders");//"MgtHeaders";
		serviceDesc = CommonUtils.getResourceManger().getString("mgtHeaders");//"MGT Headers";
		tableName = "MGT_HEADERS";
		childTableName = "MGT_HEADERS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtHeadersVb mgtHeadersVb = new MgtHeadersVb();
				mgtHeadersVb.setYear(rs.getString("YEAR"));
				mgtHeadersVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtHeadersVb.setMaDescription(rs.getString("MA_DESCRIPTION"));
				if(rs.getString("MA_NOTES")!=null)
					mgtHeadersVb.setMaNotes(rs.getString("MA_NOTES"));
				mgtHeadersVb.setDataTypeAt(rs.getInt("DATA_TYPE_AT"));
				mgtHeadersVb.setDataType(rs.getString("DATA_TYPE"));
				mgtHeadersVb.setMaSource(rs.getString("MA_SOURCE"));
				mgtHeadersVb.setCurrency(rs.getString("CURRENCY"));
				mgtHeadersVb.setUserResponsibility(rs.getString("USER_RESPONSIBILITY"));
				mgtHeadersVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				mgtHeadersVb.setMaReasonCodeNt(rs.getInt("MA_REASON_CODE_NT"));
				mgtHeadersVb.setMaReasonCode(rs.getInt("MA_REASON_CODE"));
				if(rs.getInt("BATCH_SEQUENCE")!=0)	
					mgtHeadersVb.setBatchSequence(rs.getInt("BATCH_SEQUENCE"));
				mgtHeadersVb.setUploadAllowed(rs.getString("UPLOAD_ALLOWED"));
				mgtHeadersVb.setMgtHeadersStatusNt(rs.getInt("MGT_HEADERS_STATUS_NT"));
				mgtHeadersVb.setMgtHeadersStatus(rs.getInt("MGT_HEADERS_STATUS"));
				mgtHeadersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mgtHeadersVb.setMaker(rs.getInt("MAKER"));
				mgtHeadersVb.setVerifier(rs.getInt("VERIFIER"));
				mgtHeadersVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mgtHeadersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mgtHeadersVb.setDateCreation(rs.getString("DATE_CREATION"));
				if(rs.getString("MA_FILENAME")!=null)
					mgtHeadersVb.setFileName(rs.getString("MA_FILENAME"));
				return mgtHeadersVb;
			}
		};
		return mapper;
	}
	public RowMapper getValidationErrorsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MgtValidationErrorsVb mgtValidationErrorsVb = new MgtValidationErrorsVb();
				mgtValidationErrorsVb.setYear(rs.getString("YEAR"));
				mgtValidationErrorsVb.setMgtReference(rs.getString("MGT_REFERENCE"));
				mgtValidationErrorsVb.setActionId(rs.getString("ACTION_ID"));
				mgtValidationErrorsVb.setLineNumber(rs.getString("LINE_NUMBER"));
				mgtValidationErrorsVb.setMaSequence(rs.getString("MA_SEQUENCE"));
				mgtValidationErrorsVb.setMonth(rs.getString("MONTH"));
				mgtValidationErrorsVb.setErrorDesc(rs.getString("ERROR_DESC"));
				mgtValidationErrorsVb.setErrorType(rs.getString("ERROR_TYPE"));
				mgtValidationErrorsVb.setSeverity(rs.getString("SEVERITY"));
				mgtValidationErrorsVb.setTableFlag(rs.getString("TABLE_FLAG"));
				return mgtValidationErrorsVb;
			}
		};
		return mapper;
	}
	public List<MgtHeadersVb> getQueryPopupResults(MgtHeadersVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
			"TAppr.MGT_REFERENCE, TAppr.MA_DESCRIPTION, TAppr.MA_NOTES,TAppr.MA_FILENAME," +
			" TAppr.DATA_TYPE_AT, TAppr.DATA_TYPE," +
			"TAppr.MA_SOURCE, TAppr.CURRENCY, TAppr.USER_RESPONSIBILITY," +
			"TAppr.LEGAL_VEHICLE, TAppr.MA_REASON_CODE_NT," +
			"TAppr.MA_REASON_CODE, TAppr.BATCH_SEQUENCE, TAppr.UPLOAD_ALLOWED," +
			"TAppr.MGT_HEADERS_STATUS_NT, 0 AS RECORD_INDICATOR, " +
			"TAppr.MGT_HEADERS_STATUS, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_HEADERS TAppr  Where Not Exists (Select 'X' From MGT_HEADERS_PEND TPend" +
			" Where TPend.YEAR = TAppr.YEAR" +
			" And TPend.MGT_REFERENCE = TAppr.MGT_REFERENCE) ");

		String strWhereNotExists = new String("");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
			"TPend.MGT_REFERENCE, TPend.MA_DESCRIPTION, TPend.MA_NOTES,TPend.MA_FILENAME," +
			" TPend.DATA_TYPE_AT, TPend.DATA_TYPE," +
			"TPend.MA_SOURCE, TPend.CURRENCY, TPend.USER_RESPONSIBILITY," +
			"TPend.LEGAL_VEHICLE, TPend.MA_REASON_CODE_NT," +
			"TPend.MA_REASON_CODE, TPend.BATCH_SEQUENCE, TPend.UPLOAD_ALLOWED," +
			"TPend.MGT_HEADERS_STATUS_NT," +
			"CASE WHEN (SELECT COUNT(1) FROM MGT_HEADERS WHERE YEAR = TPend.YEAR AND MGT_REFERENCE = TPend.MGT_REFERENCE)=1 THEN 1"+
			" ELSE 2"+
			" END AS RECORD_INDICATOR,"+
			"TPend.MGT_HEADERS_STATUS, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_HEADERS_PEND TPend ");

 
		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMgtReference()))
			{
				params.addElement("%" + dObj.getMgtReference().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MGT_REFERENCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MGT_REFERENCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaDescription()))
			{
				params.addElement("%" + dObj.getMaDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MA_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MA_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataType()) && !"-1".equalsIgnoreCase(dObj.getDataType()))
			{
				params.addElement("%" + dObj.getDataType().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.DATA_TYPE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DATA_TYPE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaSource()))
			{
				params.addElement("%" + dObj.getMaSource().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MA_SOURCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MA_SOURCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.CURRENCY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUserResponsibility()))
			{
				params.addElement(dObj.getUserResponsibility());
				CommonUtils.addToQuery("TAppr.USER_RESPONSIBILITY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.USER_RESPONSIBILITY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				params.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			if (dObj.getMaReasonCode() != -1)
			{
				params.addElement(dObj.getMaReasonCode());
				CommonUtils.addToQuery("TAppr.MA_REASON_CODE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MA_REASON_CODE = ?", strBufPending);
			}
			if (dObj.getBatchSequence() != -1 && dObj.getBatchSequence() != 0)
			{
				params.addElement(dObj.getBatchSequence());
				CommonUtils.addToQuery("TAppr.BATCH_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BATCH_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getUploadAllowed()) && !"-1".equalsIgnoreCase(dObj.getUploadAllowed()))
			{
				params.addElement(dObj.getUploadAllowed());
				CommonUtils.addToQuery("UPPER(TAppr.UPLOAD_ALLOWED) = ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.UPLOAD_ALLOWED) = ?", strBufPending);
			}
			if (dObj.getMgtHeadersStatus() != -1 )
			{
				params.addElement(dObj.getMgtHeadersStatus());
				CommonUtils.addToQuery("TAppr.MGT_HEADERS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MGT_HEADERS_STATUS = ?", strBufPending);
			}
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

		String orderBy = " Order By YEAR, MGT_REFERENCE ";
		return getQueryPopupResultsGroup(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}
	@Override
	public List<MgtHeadersVb> getQueryResults(MgtHeadersVb dObj, int intStatus){
		List<MgtHeadersVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR," +
			"TAppr.MGT_REFERENCE, TAppr.MA_DESCRIPTION, TAppr.MA_NOTES,TAppr.MA_FILENAME," +
			" TAppr.DATA_TYPE_AT, TAppr.DATA_TYPE," +
			"TAppr.MA_SOURCE, TAppr.CURRENCY, TAppr.USER_RESPONSIBILITY," +
			"TAppr.LEGAL_VEHICLE, TAppr.MA_REASON_CODE_NT," +
			"TAppr.MA_REASON_CODE, TAppr.BATCH_SEQUENCE, TAppr.UPLOAD_ALLOWED," +
			"TAppr.MGT_HEADERS_STATUS_NT, 0 AS RECORD_INDICATOR, " +
			"TAppr.MGT_HEADERS_STATUS, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_HEADERS TAppr  Where Not Exists (Select 'X' From MGT_HEADERS_PEND TPend" +
			" Where TPend.YEAR = TAppr.YEAR" +
			" And TPend.MGT_REFERENCE = TAppr.MGT_REFERENCE) AND TAppr.YEAR=? AND TAppr.MGT_REFERENCE=?");
		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR," +
			"TPend.MGT_REFERENCE, TPend.MA_DESCRIPTION, TPend.MA_NOTES,TPend.MA_FILENAME," +
			" TPend.DATA_TYPE_AT, TPend.DATA_TYPE," +
			"TPend.MA_SOURCE, TPend.CURRENCY, TPend.USER_RESPONSIBILITY," +
			"TPend.LEGAL_VEHICLE, TPend.MA_REASON_CODE_NT," +
			"TPend.MA_REASON_CODE, TPend.BATCH_SEQUENCE, TPend.UPLOAD_ALLOWED," +
			"TPend.MGT_HEADERS_STATUS_NT," +
			"CASE WHEN (SELECT COUNT(1) FROM MGT_HEADERS WHERE YEAR = TPend.YEAR AND MGT_REFERENCE = TPend.MGT_REFERENCE)=1 THEN 1"+
			" ELSE 2 END AS RECORD_INDICATOR,"+
			"TPend.MGT_HEADERS_STATUS, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MGT_HEADERS_PEND TPend Where TPend.YEAR=? AND TPend.MGT_REFERENCE=?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getYear());
		objParams[1] = new String(dObj.getMgtReference());
		objParams[2] = new String(dObj.getYear());
		objParams[3] = new String(dObj.getMgtReference());

		try
		{
			logger.info("Executing pending query");
			collTemp = getJdbcTemplate().query(strBufApprove.append(" Union ").append(strBufPending).toString(),objParams,getQueryPopupMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "Approve query is Null" : strBufApprove));
			logger.error(((strBufPending == null) ? "Pending query is Null" : strBufPending));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<MgtHeadersVb> selectApprovedRecord(MgtHeadersVb vObject){
		List<MgtHeadersVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strBufApprove = new StringBuffer("Select YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, MA_FILENAME, DATA_TYPE_AT, "+
				"DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, MA_REASON_CODE_NT, "+
				"MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT,  "+
				"MGT_HEADERS_STATUS, '0' AS RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') as DATE_LAST_MODIFIED, "+
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') as DATE_CREATION From MGT_HEADERS Where YEAR = ? AND MGT_REFERENCE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(vObject.getYear());
		objParams[1] = new String(vObject.getMgtReference());
		try
		{
			logger.info("Executing Approved query");
			collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getQueryPopupMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "Approve query is Null" : strBufApprove));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<MgtHeadersVb> doSelectPendingRecord(MgtHeadersVb vObject){
		List<MgtHeadersVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strBufApprove = new StringBuffer("Select YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, MA_FILENAME, DATA_TYPE_AT, "+
				"DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, MA_REASON_CODE_NT, "+
				"MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT,  "+
				"MGT_HEADERS_STATUS, '1' AS RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') AS DATE_LAST_MODIFIED, "+
				"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') AS DATE_CREATION From MGT_HEADERS_PEND Where YEAR = ? AND MGT_REFERENCE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(vObject.getYear());
		objParams[1] = new String(vObject.getMgtReference());
		try
		{
			logger.info("Executing Pending query");
			collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getQueryPopupMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "Pending query is Null" : strBufApprove));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	public List<MgtHeadersVb> getQueryResultsForReview(MgtHeadersVb dObj, int intStatus){
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0){
				logger.info("Executing approved query");
				return selectApprovedRecord(dObj);
			}else{
				logger.info("Executing pending query");
				return doSelectPendingRecord(dObj);
			}
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return new ArrayList<MgtHeadersVb>(0);
		}
	}
	public List<MgtValidationErrorsVb> selectMgtValidationErrors(MgtHeadersVb mgtHeadersVb){
		List<MgtValidationErrorsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strBufApprove = new StringBuffer("SELECT ACTION_ID, LINE_NUMBER, YEAR, MGT_REFERENCE, MA_SEQUENCE, MONTH, ERROR_DESC, " +
				"ERROR_TYPE, SEVERITY ,TABLE_FLAG FROM MGT_VALIDATION_ERRORS WHERE ACTION_ID = ? AND YEAR = ? AND MGT_REFERENCE = ? " +
				"ORDER BY MA_SEQUENCE, MONTH,SEVERITY,ERROR_TYPE,ERROR_DESC");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(mgtHeadersVb.getActionId());
		objParams[1] = new String(mgtHeadersVb.getYear());
		objParams[2] = new String(mgtHeadersVb.getMgtReference());
		try
		{
			logger.info("Executing Pending query");
			collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getValidationErrorsMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: selectMgtValidationErrors Exception :   ");
			logger.error(((strBufApprove == null) ? "Approve query is Null" : strBufApprove));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected int doDeleteAppr(MgtHeadersVb vObject){
		String query = "Delete From MGT_HEADERS Where YEAR = ? AND MGT_REFERENCE = ? " ;
		Object args[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MgtHeadersVb vObject){
		String query = "Delete From MGT_HEADERS_PEND Where YEAR = ? AND MGT_REFERENCE = ? " ;
		Object args[] = {vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	@Transactional
	public void deleteUplRecordsForUser(MgtHeadersVb pObject){
		doDeleteUpl(pObject);
		MgtDetailsVb lMgtDetailsVb = new MgtDetailsVb();
		lMgtDetailsVb.setActionId(pObject.getActionId());
		getMgtDetailsDao().doDeleteUpl(lMgtDetailsVb);
		MgtBalancesVb lMgtBalancesVb = new MgtBalancesVb();
		lMgtBalancesVb.setActionId(pObject.getActionId());
		getMgtBalancesDao().doDeleteUpl(lMgtBalancesVb);
	}
	@Transactional
	public void deletePgnRecordsForUser(MgtHeadersVb pObject){
		doDeletePgn(pObject);
		MgtDetailsVb lMgtDetailsVb = new MgtDetailsVb();
		lMgtDetailsVb.setActionId(pObject.getActionId());
		getMgtDetailsDao().doDeletePgn(lMgtDetailsVb);
		MgtBalancesVb lMgtBalancesVb = new MgtBalancesVb();
		lMgtBalancesVb.setActionId(pObject.getActionId());
		getMgtBalancesDao().doDeletePgn(lMgtBalancesVb);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertUPLData(MgtHeadersVb vObject, String currentOperation){
		ExceptionCode resultObj=null;
		setServiceDefaults();
		try{
			vObject.setMaker(getIntCurrentUserId());
			vObject.setMgtHeadersStatus(10);
			resultObj = insertMgtHeaderUpl(vObject, !(currentOperation != null && currentOperation.equalsIgnoreCase("Modify")));
			
			if (resultObj == null || resultObj.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=resultObj.getErrorMsg();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
			}
			//insertIntoUplTables
			MgtDetailsVb lMgtDetailsVb = new MgtDetailsVb();
			lMgtDetailsVb.setMgtReference(vObject.getMgtReference());
			lMgtDetailsVb.setYear(vObject.getYear());
			lMgtDetailsVb.setActionId("SC"+getIntCurrentUserId());
			getMgtDetailsDao().insertPgnToUplRecord(lMgtDetailsVb, currentOperation);
			if("Modify".equalsIgnoreCase(currentOperation)){
				//get the distinct of key fields from PGN Tables
				List<String> lModifiedMonths = getMgtBalancesDao().getDistinctModifiedMonths(vObject);
				if(lModifiedMonths != null && !lModifiedMonths.isEmpty()){
					//insert the month balances from pending tables to UPL tables where data not exists in PGN
					String months = lModifiedMonths.toString().substring(1,lModifiedMonths.toString().length()-1);
					getMgtBalancesDao().insertPendBalancesToUpl(vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), months);
					//insert the month balances from Approved tables to UPL tables where data not exists in PGN AND Pend
					getMgtBalancesDao().insertApprBalancesToUpl(vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), months);
					String currentYear =  getCommonDao().findVisionVariableValue("CURRENT_YEAR");
					String currentMonth = getCommonDao().findVisionVariableValue("CURRENT_MONTH");
					if(currentYear == null || currentMonth == null){
						logger.warn("Vision CURRENT_YEAR and/or CURRENT_MONTH are not set.");
						strErrorDesc+="CURRENT_YEAR and/or CURRENT_MONTH are not set in Vision variables.";
						throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
					}
					//Insert all the prior months balances if the changed balances are not of current month and year.
					if(currentYear != null && currentMonth != null){
						boolean movebalancestoPend = false;
						if(vObject.getYear().equalsIgnoreCase(currentYear)){
							movebalancestoPend = true;
						}
						for(String month : lModifiedMonths){
							if(Integer.parseInt(month) < Integer.parseInt(currentMonth)){
								movebalancestoPend = true;
								break;
							}
						}
						if(movebalancestoPend){
							String strMonths = "";
							for(int loopCount=1; loopCount<=Integer.parseInt(currentMonth);loopCount++){
								strMonths = strMonths+","+loopCount;
							}
							strMonths = strMonths.substring(1,strMonths.length());
							//insert the month balances from pending tables to UPL tables where data not exists in PGN
							getMgtBalancesDao().insertPendBalancesToUpl(vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), strMonths);
							//insert the month balances from Approved tables to UPL tables where data not exists in PGN AND Pend
							getMgtBalancesDao().insertApprBalancesToUpl(vObject.getActionId(), vObject.getYear(), vObject.getMgtReference(), strMonths);
							
						}
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (Exception ex) {
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}	
	}
	protected ExceptionCode insertMgtHeaderUpl(MgtHeadersVb pObject, boolean isDateCreation) {
		try {
			int count = 0;
			if(!isDateCreation){
				count = doInsertionUplWithDc(pObject);
			}else{
				count = doInsertionUpl(pObject);
			}
			if(count != 1 ){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		} catch (Exception e) {
			e.printStackTrace();
			strErrorDesc = strErrorDesc+e.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	protected int doDeleteUpl(MgtHeadersVb vObject){
		String query = "Delete From MGT_HEADERS_UPL Where ACTION_ID like ?" ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doDeletePgn(MgtHeadersVb vObject){
		String query = "Delete From MGT_HEADERS_PGN Where ACTION_ID like ?" ;
		Object args[] = {vObject.getActionId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(MgtHeadersVb vObject) throws RuntimeCustomException{
		List<MgtHeadersVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation ="Add";
		strErrorDesc  = "";
		strCurrentOperation = "Add";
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
			logger.info("Collection size is greater than zero - Duplicate record found");
			exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
			throw buildRuntimeCustomException(exceptionCode);
			
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(MgtHeadersVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		if(vObject.getMgtDetails() == null){
			throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
		}
		List<Integer> listMgtDetailsToResetOffset = new ArrayList<Integer>(); 
		List<Integer> listSeqToResetBal = new ArrayList<Integer>();
		
		exceptionCode = getMgtDetailsDao().deleteDetailsAndBalances(vObject.getMgtDetails(), listMgtDetailsToResetOffset, listSeqToResetBal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			throw buildRuntimeCustomException(exceptionCode);
		}
		//Update the status of the Header Record to Not Validated.
		vObject.setMgtHeadersStatus(10);
		if(updateMgtHeaderStatus(vObject) != Constants.SUCCESSFUL_OPERATION){
			strErrorDesc = "Unable to update the status of the Header for Year["+vObject.getYear()+"], MGT Reference["+vObject.getMgtReference()+"]";
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
		exceptionCode.setRequest(listMgtDetailsToResetOffset);
		exceptionCode.setResponse(listSeqToResetBal);
		return exceptionCode;
	}
	public ExceptionCode resetDetailsAndBalancesByOffsetSequence(MgtHeadersVb vObject, ExceptionCode pExceptionCode){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		try{
			//Insert the header to UPL
			insertMgtHeaderUpl(vObject,true);
			List<Integer> listMgtDetailsToResetOffset = (List<Integer>) pExceptionCode.getRequest();
			//Insert All the Approved Balances and Details into UPL and reset the Offset Sequence to 0
			if(listMgtDetailsToResetOffset != null && !listMgtDetailsToResetOffset.isEmpty()){
				exceptionCode = getMgtDetailsDao().reSetOffSetSeq(vObject, listMgtDetailsToResetOffset);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc += exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
				}
	
			}
			List<Integer> listSeqToResetBal = (List<Integer>) pExceptionCode.getResponse();
			if(listSeqToResetBal != null && !listSeqToResetBal.isEmpty()){
				//String strMgtSequences  = listSeqToResetBal.toString().substring(1,listSeqToResetBal.toString().length()-1);
				exceptionCode = getMgtDetailsDao().moveDetailsAndBalancesToUPL(vObject, listSeqToResetBal);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc += exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
				}
			}
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode deleteHeadersDetailsAndBalances(MgtHeadersVb vObject){
		List<MgtHeadersVb> collTemp = null;
		MgtHeadersVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		boolean isApproveRecExists = true;
		try{
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null){
				logger.error("Approved Collection is null");
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() > 0 ){
				retVal = doDeleteAppr(vObject);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					throw buildRuntimeCustomException(getResultObject(retVal));
				}
			}else{
				isApproveRecExists = false;
			}
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				logger.error("Pending Collection is null");
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(collTemp.isEmpty() && !isApproveRecExists){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(collTemp != null && !collTemp.isEmpty()){
				vObjectlocal = collTemp.get(0);
				// Delete the record from the Pending table
				if (deletePendingRecord(vObjectlocal) == 0){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			//Query and get All the details for the Header from Pending and Approved.
			List<MgtDetailsVb> lMgtDetails = getMgtDetailsDao().getAllPendAndApprDetailsForHeader(vObject);
			if(lMgtDetails == null){
				logger.error("Details Collection is null");
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if(lMgtDetails != null && !lMgtDetails.isEmpty()){
				for(MgtDetailsVb lMgtDetailsVb: lMgtDetails){
					lMgtDetailsVb.setChecked(true);
				}
				exceptionCode = getMgtDetailsDao().deleteDetailsAndBalances(lMgtDetails, null, null);
				if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			fetchMakerVerifierNames(vObject);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected int doInsertionPendWithDc(MgtHeadersVb vObject){
		String query = "Insert Into MGT_HEADERS_PEND( " + 
		"YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, DATA_TYPE_AT, DATA_TYPE, " + 
			" MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, MA_REASON_CODE_NT, MA_REASON_CODE, " + 
			" BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT, MGT_HEADERS_STATUS, MAKER, " + 
			" VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, MA_FILENAME, MA_ATTACHMENTS) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103), ?, 0x)";

		Object args[] = {vObject.getYear(), vObject.getMgtReference(), vObject.getMaDescription(), 
			 vObject.getMaNotes(), vObject.getDataTypeAt(), vObject.getDataType(), 
			 vObject.getMaSource(), vObject.getCurrency(), vObject.getUserResponsibility(), vObject.getLegalVehicle(), 
			 vObject.getMaReasonCodeNt(), vObject.getMaReasonCode(), vObject.getBatchSequence(), 
			 vObject.getUploadAllowed(), vObject.getMgtHeadersStatusNt(), vObject.getMgtHeadersStatus(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(), 
			 vObject.getFileName()};

		return getJdbcTemplate().update(query,args);
	}
	protected int updateMgtHeaderStatus(MgtHeadersVb vObject){
		String query = "UPDATE MGT_HEADERS_PEND set Mgt_Headers_Status = ? WHERE YEAR = ? AND MGT_REFERENCE = ?";
		Object args[] = {vObject.getMgtHeadersStatus(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	@Transactional
	public int deleteErrors(MgtHeadersVb vObject){
		String query = "DELETE FROM MGT_VALIDATION_ERRORS WHERE ACTION_ID=? AND YEAR = ? AND MGT_REFERENCE =?";
		Object args[] = {vObject.getActionId(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doInsertionUplWithDc(final MgtHeadersVb vObject) throws Exception{
		String query = "Insert Into MGT_HEADERS_UPL (ACTION_ID, LINE_NUMBER, YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, " +
			"MA_FILENAME, MA_ATTACHMENTS, DATA_TYPE_AT, DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE,"+
			"MA_REASON_CODE_NT, MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT,"+
			"MGT_HEADERS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED,"+
			"DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, 0x, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getActionId(),vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaDescription(), 
			 vObject.getMaNotes(), vObject.getFileName(), vObject.getDataTypeAt(), vObject.getDataType(), 
			 vObject.getMaSource(), vObject.getCurrency(), vObject.getUserResponsibility(), vObject.getLegalVehicle(), 
			 vObject.getMaReasonCodeNt(), vObject.getMaReasonCode(), vObject.getBatchSequence(), 
			 vObject.getUploadAllowed(), vObject.getMgtHeadersStatusNt(), vObject.getMgtHeadersStatus(), 
			 vObject.getMaker(), 0, vObject.getInternalStatus(), vObject.getDateCreation()};

		int retVal = getJdbcTemplate().update(query,args);
		/*if(ValidationUtil.isValid(vObject.getFileName())){
			String fileName = System.getProperty("java.io.tmpdir") + "/" + vObject.getFileName();
			query = "SELECT MA_ATTACHMENTS FROM MGT_HEADERS_UPL where ACTION_ID=? AND LINE_NUMBER=? AND YEAR=? AND MGT_REFERENCE = ? FOR UPDATE";
			args = new Object[]{ vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(),vObject.getMgtReference()}; 
			
			PreparedStatement ps= getConnection().prepareStatement(query);
			ps.setString(1, vObject.getActionId());
			ps.setString(2, vObject.getLineNumber());
			ps.setString(3, vObject.getYear());
			ps.setString(4, vObject.getMgtReference());
			ResultSet rs = ps.executeQuery();
	        int chunkSize;
	        byte[] binaryBuffer;
	        long position;
	        int bytesRead = 0;
	        int bytesWritten = 0;
	        int totbytesRead = 0;
	        int totbytesWritten = 0;
			if(rs.next()){
				BLOB blob = (BLOB) rs.getBlob(1);
				FileInputStream fis = null;
				fis = new FileInputStream(fileName);
	            chunkSize = blob.getChunkSize();
	            binaryBuffer = new byte[chunkSize];
	            
	            position = 1;
	            while ((bytesRead = fis.read(binaryBuffer)) != -1) {
	                bytesWritten = blob.set(position, binaryBuffer, bytesRead, chunkSize);
	                position += bytesRead;
	                totbytesRead += bytesRead;
	                totbytesWritten += bytesWritten;
	            }
	            while ((bytesRead = fis.read(binaryBuffer)) != -1) {
	                bytesWritten = blob.putBytes(position, binaryBuffer, bytesRead);
	                position        += bytesRead;
	                totbytesRead    += bytesRead;
	                totbytesWritten += bytesWritten;
	            }	            
	            fis.close();
			}
		}*/
		return retVal;
	}
	protected int doInsertionUpl(MgtHeadersVb vObject){
		String query = "Insert Into MGT_HEADERS_UPL (ACTION_ID, LINE_NUMBER, YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, " +
			"MA_FILENAME, MA_ATTACHMENTS, DATA_TYPE_AT, DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE,"+
			"MA_REASON_CODE_NT, MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT,"+
			"MGT_HEADERS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED,"+
			"DATE_CREATION) Values (?, ?, ?, ?, ?, ?, ?, 0x, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";

		Object args[] = {vObject.getActionId(),vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference(), vObject.getMaDescription(), 
			 vObject.getMaNotes(), vObject.getFileName(), vObject.getDataTypeAt(), vObject.getDataType(), 
			 vObject.getMaSource(), vObject.getCurrency(), vObject.getUserResponsibility(), vObject.getLegalVehicle(), 
			 vObject.getMaReasonCodeNt(), vObject.getMaReasonCode(), vObject.getBatchSequence(), 
			 vObject.getUploadAllowed(), vObject.getMgtHeadersStatusNt(), vObject.getMgtHeadersStatus(), 
			 vObject.getMaker(), 0, vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode callProcudersForInsert(MgtHeadersVb vObject){
		List<MgtHeadersVb> colltemp = null;
		ExceptionCode resultObj = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Add";
		try{
			MgtHeadersResultVb headerResultObject = callProcedureValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
			}
			if("F".equals(headerResultObject.getStatus()) || ("E".equals(headerResultObject.getStatus()) && headerResultObject.getErrorMsg().indexOf("Fx Rate not") >=0)){
				strErrorDesc+=headerResultObject.getErrorMsg();
				resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				resultObj.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(resultObj);
			}
			headerResultObject = callProcedurePostValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
				strErrorDesc+=headerResultObject.getErrorMsg();
				resultObj=getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				resultObj.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(resultObj);
			}
			resultObj = getResultObject(Constants.SUCCESSFUL_OPERATION);
			resultObj.setResponse(headerResultObject);
			if(!"CA".equalsIgnoreCase(vObject.getDataType())){
				colltemp = doSelectPendingRecord(vObject);
			}else
				colltemp = selectApprovedRecord(vObject);
			if(colltemp != null && colltemp.size() > 0){
				MgtHeadersVb vObjLocal = colltemp.get(0);
				vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
			}
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}
		return resultObj;
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode callProcudersForUpdate(MgtHeadersVb vObject){
		List<MgtHeadersVb> colltemp = null;
		ExceptionCode resultObj = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		try{
			MgtHeadersResultVb headerResultObject = callProcedureValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
				vObject.setMgtHeadersStatus(20);
			}
			if("F".equals(headerResultObject.getStatus()) || ("E".equals(headerResultObject.getStatus()) && headerResultObject.getErrorMsg().indexOf("Fx Rate not") >=0)){
				strErrorDesc+=headerResultObject.getErrorMsg();
				resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				resultObj.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(resultObj);
			}
			headerResultObject = callProcedurePostValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
				strErrorDesc+=headerResultObject.getErrorMsg();
				resultObj=getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				resultObj.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(resultObj);
			}
			resultObj = getResultObject(Constants.SUCCESSFUL_OPERATION);
			resultObj.setResponse(headerResultObject);
			colltemp = doSelectPendingRecord(vObject);
			if(colltemp != null && colltemp.size() > 0){
				MgtHeadersVb vObjLocal = colltemp.get(0);
				vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
			}
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}
		return resultObj;
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode callProcedurePostValidationForTrans(MgtHeadersVb vObject){
		ExceptionCode resultObj = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Delete";
		try{
			CallableStatementCreator creator = new PostValidateCallableStatementCreator(vObject);
			CallableStatementCallback callBack = (CallableStatementCallback)creator;
			MgtHeadersResultVb result = (MgtHeadersResultVb)getJdbcTemplate().execute(creator, callBack);
		}catch (RuntimeCustomException rcException){
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	protected MgtHeadersResultVb callProcedurePostValidation(MgtHeadersVb vObject){
		CallableStatementCreator creator = new PostValidateCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MgtHeadersResultVb result = (MgtHeadersResultVb) getJdbcTemplate().execute(creator, callBack);
		/*if(result == null || "E".equalsIgnoreCase(result.getStatus()) || "F".equalsIgnoreCase(result.getStatus())){
			strErrorDesc = result.getErrorMsg();
			ExceptionCode resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}*/
		return result;
	}
	protected MgtHeadersResultVb callProcedureValidation(MgtHeadersVb vObject){
		CallableStatementCreator creator = new ValidateCallableStatementCreator(vObject);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MgtHeadersResultVb result = (MgtHeadersResultVb) getJdbcTemplate().execute(creator, callBack);
		/*if(result == null || "E".equalsIgnoreCase(result.getStatus()) || "F".equalsIgnoreCase(result.getStatus())){
			strErrorDesc = result.getErrorMsg();
			ExceptionCode resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}*/
		return result;
	}
	protected MgtHeadersResultVb callProcedurePreAuthorization(MgtHeadersVb vObject, String month){
		CallableStatementCreator creator = new PreAuthorizationCallableStatementCreator(vObject, month);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MgtHeadersResultVb result = (MgtHeadersResultVb) getJdbcTemplate().execute(creator, callBack);
		/*if(result == null || "E".equalsIgnoreCase(result.getStatus()) || "F".equalsIgnoreCase(result.getStatus())){
			strErrorDesc = result.getErrorMsg();
			ExceptionCode resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}*/
		return result;
	}
	protected MgtHeadersResultVb callProcedureAuthorization(MgtHeadersVb vObject, String month){
		CallableStatementCreator creator = new ProcedureAuthorization(vObject, month);
		CallableStatementCallback callBack = (CallableStatementCallback)creator;
		MgtHeadersResultVb result = (MgtHeadersResultVb) getJdbcTemplate().execute(creator, callBack);
		/*if(result == null || "E".equalsIgnoreCase(result.getStatus()) || "F".equalsIgnoreCase(result.getStatus())){
			strErrorDesc = result.getErrorMsg();
			ExceptionCode resultObj = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(resultObj);
		}*/
		return result;
	}
	class ValidateCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MgtHeadersVb vObject = null;
		public ValidateCallableStatementCreator(MgtHeadersVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_VALIDATE_MIS_ADJ(?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getActionId());
			cs.registerOutParameter(2, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
	        cs.registerOutParameter(4, java.sql.Types.VARCHAR); //Error Message
	        cs.registerOutParameter(5, java.sql.Types.INTEGER); //Success Count
	        cs.registerOutParameter(6, java.sql.Types.INTEGER); //Failure Count
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
            MgtHeadersResultVb mgtHeadersResultVb = new MgtHeadersResultVb();
	        mgtHeadersResultVb.setStatus(cs.getString(2));
	        mgtHeadersResultVb.setCategory(cs.getString(3));
	        mgtHeadersResultVb.setErrorMsg(cs.getString(4));
	        mgtHeadersResultVb.setSuccessCnt(Integer.parseInt(cs.getString(5)));
	        mgtHeadersResultVb.setFailureCnt(Integer.parseInt(cs.getString(6)));
	        mgtHeadersResultVb.setActionId(vObject.getActionId());
	        mgtHeadersResultVb.setAction("Validation");
            return mgtHeadersResultVb;
		}
	}
	class PostValidateCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MgtHeadersVb vObject = null;
		public PostValidateCallableStatementCreator(MgtHeadersVb vObject){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_INSERT_MIS_ADJ_TO_PEND_TBL(?, ?, ?)}");
			cs.setString(1, vObject.getActionId());
	        cs.registerOutParameter(2, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(3, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
            MgtHeadersResultVb mgtHeadersResultVb = new MgtHeadersResultVb();
	        mgtHeadersResultVb.setStatus(cs.getString(2));
	        mgtHeadersResultVb.setErrorMsg(cs.getString(3));
	        mgtHeadersResultVb.setActionId(vObject.getActionId());
	        mgtHeadersResultVb.setAction("PostValidation");
            return mgtHeadersResultVb;
		}
	}
	class PreAuthorizationCallableStatementCreator implements CallableStatementCreator,CallableStatementCallback  {
		private MgtHeadersVb vObject = null;
		private String month = "0";
		public PreAuthorizationCallableStatementCreator(MgtHeadersVb vObject, String month){
			this.vObject = vObject;
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_PRE_AUTH_MIS_ADJ (?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getActionId());//Action Id
	        cs.setString(2, vObject.getYear());//Year
	        cs.setString(3, vObject.getMgtReference());//Mgt Reference
        	cs.setString(4, month);//Month
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
            MgtHeadersResultVb mgtHeadersResultVb = new MgtHeadersResultVb();
	        mgtHeadersResultVb.setStatus(cs.getString(5));
	        mgtHeadersResultVb.setErrorMsg(cs.getString(6));
	        mgtHeadersResultVb.setActionId(vObject.getActionId());
	        mgtHeadersResultVb.setAction("PreAuthorization");
            return mgtHeadersResultVb;
		}
	}
	class ProcedureAuthorization implements CallableStatementCreator,CallableStatementCallback  {
		private MgtHeadersVb vObject = null;
		private String month = "0";
		public ProcedureAuthorization(MgtHeadersVb vObject, String month){
			this.vObject = vObject;
			this.month = month; 
		}
		public CallableStatement createCallableStatement(Connection connection) throws SQLException {
			CallableStatement cs = connection.prepareCall("{call PR_AUTHORIZE_MIS_ADJ(?, ?, ?, ?, ?, ?)}");
			cs.setString(1, vObject.getYear());//Year
	        cs.setString(2, vObject.getMgtReference());//Mgt Reference
        	cs.setString(3, month);//Month
        	cs.setLong(4, getIntCurrentUserId());//verifier
	        cs.registerOutParameter(5, java.sql.Types.VARCHAR); //Status (C-Completed,E-Error,P-PartialCompleted(warning),F-Fatal(if table not available))
	        cs.registerOutParameter(6, java.sql.Types.VARCHAR); //Category (T-Trigger error,V-Validation Error)
			return cs;
		}

		public Object doInCallableStatement(CallableStatement cs)	throws SQLException, DataAccessException {
            cs.execute();
            MgtHeadersResultVb mgtHeadersResultVb = new MgtHeadersResultVb();
	        mgtHeadersResultVb.setStatus(cs.getString(5));
	        mgtHeadersResultVb.setErrorMsg(cs.getString(6));
	        mgtHeadersResultVb.setActionId(vObject.getActionId());
	        mgtHeadersResultVb.setAction("Authorization");
            return mgtHeadersResultVb;
		}
	}
	public ExceptionCode isMakerAuthorizing(MgtHeadersVb vObject,String month){
		strCurrentOperation = "Authorize";
		setServiceDefaults();
		int cnt = 0;
		if(month == null || "0".equalsIgnoreCase(month)){
			cnt = getMgtBalancesDao().countOfBalancesByMaker(vObject, intCurrentUserId);
		}else{
			cnt = getMgtBalancesDao().countOfBalancesByMakerAndMonth(vObject, intCurrentUserId, month);
		}
		if(cnt > 0){
			strErrorDesc+="Maker cannot Authorize Unauthorized Balances.";
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertPendingRecordsToUplForValidate(MgtHeadersVb vObject){
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try{
			retVal = insertPendingToUpl(vObject);
			retVal = insertApprovedToUpl(vObject);
			vObject.setLineNumber(1+"");
			retVal = getMgtDetailsDao().insertPendingToUpl(vObject);
 			retVal = getMgtDetailsDao().insertApprovedToUpl(vObject);
			retVal = getMgtBalancesDao().insertPendingToUpl(vObject);
			retVal =  getMgtBalancesDao().insertApprovedToUpl(vObject);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode insertPendingRecordsToUplByMonth(MgtHeadersVb vObject){
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try{
			retVal = insertPendingToUpl(vObject);
			retVal = insertApprovedToUpl(vObject);
			retVal = getMgtDetailsDao().insertPendingToUpl(vObject);
			retVal = getMgtDetailsDao().insertApprovedToUpl(vObject);
			retVal = getMgtBalancesDao().insertPendingToUplByMonth(vObject);
			retVal =  getMgtBalancesDao().insertApprovedToUplByMonth(vObject);
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode approveRecordByMonth(MgtHeadersVb vObject){
		List<MgtHeadersVb> colltemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Approve";
		try{
			MgtHeadersResultVb headerResultObject = callProcedureValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("F".equals(headerResultObject.getStatus())){	
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			if("E".equals(headerResultObject.getStatus()) || "W".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
				
				headerResultObject = callProcedurePostValidation(vObject);
				if(headerResultObject == null){
					throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
				}
				if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
					strErrorDesc += headerResultObject.getErrorMsg();
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					exceptionCode.setOtherInfo(headerResultObject);
					throw buildRuntimeCustomException(exceptionCode);
				}
				colltemp = doSelectPendingRecord(vObject);
				if(colltemp != null && colltemp.size()>0){
					MgtHeadersVb vObjLocal = colltemp.get(0);
					vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
				}
				
				strErrorDesc += "Validation Errors found,thus Authorization cannot be processed.";
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				return exceptionCode;
			}
			
			//Insert approved details into pending table before authorization
			retVal = getMgtDetailsDao().insertApprovedToPendWhereNotInPend(vObject);
	
			headerResultObject = callProcedurePreAuthorization(vObject,vObject.getMonth());
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equals(headerResultObject.getStatus())||"W".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
			}
			
			if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(exceptionCode);
			}
	
			if("W".equals(headerResultObject.getStatus()) && !vObject.isWarningsProcessed()){
				vObject.setAuthorizationEnable(true);
				strErrorDesc += "Warning messages found. Click on Proceed button to continue the authorisation.";
				return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			}
			
			headerResultObject = callProcedureAuthorization(vObject, vObject.getMonth());
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			
			if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setOtherInfo(headerResultObject);
			
			colltemp = doSelectPendingRecord(vObject);
			if(colltemp != null && colltemp.size()>0){
				MgtHeadersVb vObjLocal = colltemp.get(0);
				vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
			}else{
				colltemp = selectApprovedRecord(vObject);
				if(colltemp != null && colltemp.size()>0){
					MgtHeadersVb vObjLocal = colltemp.get(0);
					vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
					vObject.setMaker(vObjLocal.getMaker());
					vObject.setVerifier(vObjLocal.getVerifier());
					vObject.setDateCreation(vObjLocal.getDateCreation());
					vObject.setDateLastModified(vObjLocal.getDateLastModified());
				}
			}	
			return exceptionCode;
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doApproveRecord(MgtHeadersVb vObject, boolean staticDelete) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		MgtHeadersResultVb headerResultObject = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			headerResultObject = callProcedureValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("F".equals(headerResultObject.getStatus())){	
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				exceptionCode.setErrorSevr(headerResultObject.getStatus());
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			if("E".equals(headerResultObject.getStatus())||"W".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
				headerResultObject = callProcedurePostValidation(vObject);
				if(headerResultObject == null){
					throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
				}
				if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
					strErrorDesc += headerResultObject.getErrorMsg();
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					exceptionCode.setOtherInfo(headerResultObject);
				}
				List<MgtHeadersVb> colltemp = doSelectPendingRecord(vObject);
				if(colltemp!=null && colltemp.size()>0){
					MgtHeadersVb vObjLocal = colltemp.get(0);
					vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
				}
				
				strErrorDesc += " Validation Errors found,thus Authorization could not be processed.";
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setErrorSevr(headerResultObject.getStatus());
				exceptionCode.setOtherInfo(headerResultObject);
				return exceptionCode;
			}
			//Insert approved details into pending table before authorization to handle offsets.
			getMgtDetailsDao().insertApprovedToPendWhereNotInPend(vObject);

			headerResultObject = callProcedurePreAuthorization(vObject, "0");
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			if("E".equals(headerResultObject.getStatus())||"W".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
			}
			
			if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				exceptionCode.setErrorSevr(headerResultObject.getStatus());
				throw buildRuntimeCustomException(exceptionCode);
			}

			if("W".equals(headerResultObject.getStatus()) && !vObject.isWarningsProcessed()){
				vObject.setAuthorizationEnable(true);
				strErrorDesc += "Warning messages found. Click on Proceed button to continue the authorisation.";
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setErrorSevr("W");
				exceptionCode.setOtherInfo(headerResultObject);
				return exceptionCode;
			}
			headerResultObject = callProcedureAuthorization(vObject, "0");
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			
			if("E".equalsIgnoreCase(headerResultObject.getStatus()) || "F".equalsIgnoreCase(headerResultObject.getStatus())){
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				exceptionCode.setErrorSevr(headerResultObject.getStatus());
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setOtherInfo(headerResultObject);
			
			List<MgtHeadersVb> colltemp = doSelectPendingRecord(vObject);
			if(colltemp != null && colltemp.size()>0){
				MgtHeadersVb vObjLocal = colltemp.get(0);
				vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
			}else{
				colltemp = selectApprovedRecord(vObject);
				if(colltemp != null && colltemp.size()>0){
					MgtHeadersVb vObjLocal = colltemp.get(0);
					vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
					vObject.setMaker(vObjLocal.getMaker());
					vObject.setVerifier(vObjLocal.getVerifier());
					vObject.setDateCreation(vObjLocal.getDateCreation());
					vObject.setDateLastModified(vObjLocal.getDateLastModified());
				}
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
			if(exceptionCode != null){
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doValidate(MgtHeadersVb vObject){
		List<MgtHeadersVb> colltemp = null;
		ExceptionCode exceptionCode = null;
		MgtHeadersResultVb postValidResultObj = null;
		setServiceDefaults();
		strErrorDesc  = "";
		strCurrentOperation = "Validate";
		try{
			MgtHeadersResultVb headerResultObject = callProcedureValidation(vObject);
			if(headerResultObject == null){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}		
			if("E".equals(headerResultObject.getStatus())|| "W".equals(headerResultObject.getStatus())){
				vObject.setCategory(headerResultObject.getCategory());
				vObject.setStatus(headerResultObject.getStatus());
			}
			if("F".equals(headerResultObject.getStatus())){
				strErrorDesc += headerResultObject.getErrorMsg();
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setOtherInfo(headerResultObject);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if("E".equals(headerResultObject.getStatus())|| "W".equals(headerResultObject.getStatus())){
				postValidResultObj = callProcedurePostValidation(vObject);
				if(postValidResultObj == null){
					throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
				}
				colltemp = doSelectPendingRecord(vObject);
				if(colltemp != null && colltemp.size() > 0){
					MgtHeadersVb vObjLocal = colltemp.get(0);
					vObject.setMgtHeadersStatus(vObjLocal.getMgtHeadersStatus());
				}
				if("E".equals(postValidResultObj.getStatus())){
					vObject.setCategory(postValidResultObj.getCategory());
					vObject.setStatus(postValidResultObj.getStatus());
				}
				if("F".equalsIgnoreCase(postValidResultObj.getStatus())){
					strErrorDesc += postValidResultObj.getErrorMsg();
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					exceptionCode.setOtherInfo(postValidResultObj);
					return exceptionCode;
				}
			}
			if(("E".equals(headerResultObject.getStatus())|| "W".equals(headerResultObject.getStatus())
						|| "F".equals(headerResultObject.getStatus())) || (postValidResultObj != null && ("E".equals(postValidResultObj.getStatus())|| "W".equals(postValidResultObj.getStatus())
								|| "F".equals(postValidResultObj.getStatus())))){
				vObject.setMgtHeadersStatus(20);
				if(updateMgtHeaderStatus(vObject) != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc = "Unable to update the status of the Header for Year["+vObject.getYear()+"], MGT Reference["+vObject.getMgtReference()+"]";
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}else if(vObject.getMgtHeadersStatus() != 40 && "C".equals(headerResultObject.getStatus())){
				//Update the status of the MGT Header to Validated No errors only if validation errors are not found and 
				//the header is not autorized.
				vObject.setMgtHeadersStatus(30);
				if(updateMgtHeaderStatus(vObject) != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc = "Unable to update the status of the Header for Year["+vObject.getYear()+"], MGT Reference["+vObject.getMgtReference()+"]";
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			exceptionCode.setOtherInfo(headerResultObject);
			return exceptionCode;
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Delete.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(MgtHeadersVb vObject)throws RuntimeCustomException {
		strCurrentOperation = "Reject";
		setServiceDefaults();
		boolean flagBalances = true;
		boolean flagDetails = true;
		boolean flagHeader = true;
		retVal = getMgtBalancesDao().deletePendingRecordsByHeader(vObject);
		if(retVal == Constants.ERRONEOUS_OPERATION){
			flagBalances = false;
		}
		retVal = getMgtDetailsDao().deletePendingRecordsByHeader(vObject);
		if(retVal == Constants.ERRONEOUS_OPERATION){
			flagDetails = false;
		}
		retVal = deletePendingRecord(vObject);
		if(retVal == Constants.ERRONEOUS_OPERATION){
			flagHeader = false;
		}
		if(!flagBalances && !flagDetails && !flagHeader){
			return getResultObject(42);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	protected int insertPendingToUpl(MgtHeadersVb vObject){
		String query = "Insert Into MGT_HEADERS_UPL (ACTION_ID,LINE_NUMBER,YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, MA_FILENAME, "+
			"MA_ATTACHMENTS, DATA_TYPE_AT, DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, "+
			"MA_REASON_CODE_NT, MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT, "+
			"MGT_HEADERS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "+
			"DATE_CREATION)(SELECT ? AS ACTION_ID, ? AS LINE_NUMBER, YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, MA_FILENAME, MA_ATTACHMENTS, "+
			"DATA_TYPE_AT, DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, "+
			"MA_REASON_CODE_NT, MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT, "+
			"MGT_HEADERS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, GetDate(), DATE_CREATION FROM MGT_HEADERS_PEND WHERE YEAR = ? AND MGT_REFERENCE = ?)";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	protected int insertApprovedToUpl(MgtHeadersVb vObject){
		String query = "Insert Into MGT_HEADERS_UPL (ACTION_ID,LINE_NUMBER,YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, MA_FILENAME, " +
			"MA_ATTACHMENTS, DATA_TYPE_AT, DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, "+
			"MA_REASON_CODE_NT, MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT, "+
			"MGT_HEADERS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, "+
			"DATE_CREATION)(SELECT ? AS ACTION_ID,? AS LINE_NUMBER,YEAR, MGT_REFERENCE, MA_DESCRIPTION, MA_NOTES, MA_FILENAME, MA_ATTACHMENTS, "+
			"DATA_TYPE_AT, DATA_TYPE, MA_SOURCE, CURRENCY, USER_RESPONSIBILITY, LEGAL_VEHICLE, "+
			"MA_REASON_CODE_NT, MA_REASON_CODE, BATCH_SEQUENCE, UPLOAD_ALLOWED, MGT_HEADERS_STATUS_NT, "+
			"MGT_HEADERS_STATUS, MAKER, VERIFIER, INTERNAL_STATUS,GetDate(), DATE_CREATION "+
			"FROM MGT_HEADERS TAPPR WHERE YEAR = ? AND MGT_REFERENCE = ? "+
			"AND NOT EXISTS (SELECT 'X' FROM MGT_HEADERS_PEND TPEND WHERE TPEND.YEAR = TAPPR.YEAR AND TPEND.MGT_REFERENCE = TAPPR.MGT_REFERENCE))";
		Object args[] = {vObject.getActionId(), vObject.getLineNumber(), vObject.getYear(), vObject.getMgtReference()};
		return getJdbcTemplate().update(query,args);
	}
	public void readBlobFromDb(MgtHeadersVb vObject){
		if(!ValidationUtil.isValid(vObject.getYear()) || !ValidationUtil.isValid(vObject.getMgtReference())){
			return;
		}
		String query = "Select ISNULL(L1.MA_ATTACHMENTS,P1.MA_ATTACHMENTS) as MA_ATTACHMENTS, L1.MA_FILENAME "+
			"from (Select * from MGT_HEADERS WHERE YEAR= ? AND MGT_REFERENCE = ? ) P1 full outer join "+
			"(Select * from MGT_HEADERS_PEND WHERE YEAR= ? AND MGT_REFERENCE = ? ) L1 on (P1.MGT_REFERENCE = L1.MGT_REFERENCE AND L1.YEAR=P1.YEAR )";
		Object args[] = {vObject.getYear(), vObject.getMgtReference(), vObject.getYear(), vObject.getMgtReference()};
		List result = getJdbcTemplate().query(query, args, new RowMapper() {
		      public Object mapRow(ResultSet rs, int i) throws SQLException {
		          byte[] blobBytes = new OracleLobHandler().getBlobAsBytes(rs, "MA_ATTACHMENTS");
		          if(rs.getString("MA_FILENAME")!=null)
		        	  witeBlobTofile(rs);		          
		          return blobBytes;
		        }
		      });
		if(result != null && !result.isEmpty()){
			byte[] blobBytes =  (byte[]) result.get(0);
			if(blobBytes!=null)
				vObject.setMaAttachments(blobBytes.toString());
		}
		
	}
	private void witeBlobTofile(ResultSet rs){
		try{
			String filePath = System.getProperty("java.io.tmpdir");
		    Blob ph = rs.getBlob("MA_ATTACHMENTS");
		    String fileName = rs.getString("MA_FILENAME");
		    InputStream in = ph.getBinaryStream();
		    ByteArrayOutputStream out = new ByteArrayOutputStream();  
		    OutputStream outputStream = new FileOutputStream(filePath+"\\"+fileName);  
		    int length = (int) ph.length();  
		    int bufferSize = 1024;  
		    byte[] buffer = new byte[bufferSize];  
		    while ((length = in.read(buffer)) != -1) {  
		        out.write(buffer, 0, length);     
		    }
		    out.writeTo(outputStream);
		    outputStream.flush();
		    out.flush();
		    in.close();
		}catch(Exception ex){
			logger.error("Create User Profile Image Errror : "+ex.getMessage());
		}
	}
	public MgtDetailsDao getMgtDetailsDao() {
		return mgtDetailsDao;
	}
	public void setMgtDetailsDao(MgtDetailsDao mgtDetailsDao) {
		this.mgtDetailsDao = mgtDetailsDao;
	}
	public MgtBalancesDao getMgtBalancesDao() {
		return mgtBalancesDao;
	}
	public void setMgtBalancesDao(MgtBalancesDao mgtBalancesDao) {
		this.mgtBalancesDao = mgtBalancesDao;
	}
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
}
