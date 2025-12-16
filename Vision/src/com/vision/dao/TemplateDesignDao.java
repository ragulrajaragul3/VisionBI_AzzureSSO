package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringEscapeUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.BadSqlGrammarException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.TableColumnsVb;
import com.vision.vb.TemplateNameVb;

public class TemplateDesignDao extends AbstractDao<TemplateNameVb> {
	private final String separator="!|#";
	private static String owner = "";
	private RowMapper getTemplateDesignMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb = new TemplateNameVb();
				templateNameVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
				if(rs.getString("COLUMN_NAME") != null){
					templateNameVb.setColumnName(rs.getString("COLUMN_NAME"));
				}else{
					templateNameVb.setColumnName("");
				}		
				if(rs.getString("COLUMN_ID") != null){
					templateNameVb.setColumnId(rs.getString("COLUMN_ID"));
				}else{
					templateNameVb.setColumnId("");
				}	
				if(rs.getString("DATA_TYPE") != null){
					templateNameVb.setDataType(rs.getString("DATA_TYPE"));
				}else{
					templateNameVb.setDataType("");
				}	
				if(rs.getString("CHAR_USED") != null){
					templateNameVb.setCharUsed(rs.getString("CHAR_USED"));
				}else{
					templateNameVb.setCharUsed("");
				}	
				if(rs.getString("DATA_LENGTH") != null){
					templateNameVb.setDataLength(rs.getString("DATA_LENGTH"));
				}else{
					templateNameVb.setDataLength("");
				}	
				if(rs.getString("DATA_SCALING") != null){
					templateNameVb.setDataScaling(rs.getString("DATA_SCALING"));
				}else{
					templateNameVb.setDataScaling("");
				}	
				if(rs.getString("DATA_INDEX") != null){
					templateNameVb.setDataIndex(rs.getString("DATA_INDEX"));
				}else{
					templateNameVb.setDataIndex("");
				}	
				if(rs.getString("GUIDELINES") != null){
					templateNameVb.setGuidelines(rs.getString("GUIDELINES"));
				}else{
					templateNameVb.setGuidelines("");
				}	
				templateNameVb.setMandatoryFlag(rs.getInt("MANDATORY_FLAG"));
				if(rs.getString("DEFAULT_VALUES") != null){
					templateNameVb.setDefaultValues(rs.getString("DEFAULT_VALUES"));
				}else{
					templateNameVb.setDefaultValues("");
				}	
				if(rs.getString("COLUMN_DESCRIPTION") != null){
					templateNameVb.setColumnDescription(rs.getString("COLUMN_DESCRIPTION"));
				}else{
					templateNameVb.setColumnDescription("");
				}
				if(rs.getString("DATA_SAMPLE") != null){
					templateNameVb.setDataSample(rs.getString("DATA_SAMPLE"));
				}else{
					templateNameVb.setDataSample("");
				}
				if(rs.getString("EFFECTIVE_DATE") != null){
					templateNameVb.setEffectiveDate(rs.getString("EFFECTIVE_DATE"));
				}else{
					templateNameVb.setEffectiveDate("");
				}
				if(rs.getString("ERROR_DESCRIPTION") != null)
					templateNameVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				else
					templateNameVb.setErrorDescription("");
				templateNameVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				templateNameVb.setTemplateDesignStatus(rs.getInt("TEMPLATE_DESIGN_STATUS"));

				return templateNameVb;
			}
		};
		return mapper;
	}
	
	public List<TemplateNameVb> getQueryResultsPopup(TemplateNameVb dObj, int intStatus){
		List<TemplateNameVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("SELECT TAPPR.VERSION_NO,TAPPR.TEMPLATE_NAME ,TAPPR.COLUMN_NAME ,TAPPR.COLUMN_ID ,TAPPR.DATA_TYPE ,TAPPR.CHAR_USED ,TAPPR.DATA_LENGTH ,TAPPR.DATA_SCALING ," +
				"TAPPR.DATA_INDEX ,TAPPR.GUIDELINES ,TAPPR.MANDATORY_FLAG ,TAPPR.DEFAULT_VALUES ,TAPPR.COLUMN_DESCRIPTION ," +
				"TAPPR.DATA_SAMPLE ," +
				"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, ERROR_DESCRIPTION " +
				" FROM TEMPLATE_DESIGN_AD TAPPR Where TAppr.VERSION_NO = ? AND  TAppr.TEMPLATE_NAME = ? AND TAppr.COLUMN_NAME = ? ORDER BY TAPPR.COLUMN_ID");
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getCurrVersionNo());//[TEMPLATE_NAME]
			objParams[1] = new String(dObj.getTemplateName());
			objParams[2] = new String(dObj.getColumnName());	//[COLUMN_NAME]
		try{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getTemplateDesignMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public int getInternalStatus(TemplateNameVb dObj){
		int count = 0;
		final int intKeyFieldsCount = 2;
		String strQuery = new String("Select  NLV(INTERNAL_STATUS, 0) FROM TEMPLATE_DESIGN TAPPR Where TAppr.TEMPLATE_NAME = ? AND TAppr.COLUMN_NAME = ? ORDER BY TAPPR.COLUMN_ID ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTemplateName());	//[TEMPLATE_NAME]
		objParams[1] = new String(dObj.getColumnName());	//[COLUMN_NAME]
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	@Override
	protected List<TemplateNameVb> selectApprovedRecord(TemplateNameVb vObject){
		return getQueryResultsForPopup(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<TemplateNameVb> doSelectPendingRecord(TemplateNameVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	protected List<TemplateNameVb> doSelectPendingRecordPopup(TemplateNameVb vObject){
		return getQueryResultsPopup(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(TemplateNameVb records){return records.getTemplateStatus();}
	
	@Override
	protected void setStatus(TemplateNameVb vObject,int status){vObject.setTemplateStatus(status);}
	
	@Override
	protected int doInsertionPendWithDc(TemplateNameVb vObject){
		String query = "Insert Into TEMPLATE_NAMES_PEND(TEMPLATE_NAME, GENERAL_DESCRIPTION, FEED_CATEGORY, PROGRAM, DEFAULT_ACQ_PROCESS_TYPE_AT, "+
			"DEFAULT_ACQ_PROCESS_TYPE,TEMPLATE_STATUS_NT,TEMPLATE_STATUS,PROCESS_SEQUENCE,FILE_PATTERN,EXCEL_FILE_PATTERN,EXCEL_TEMPLATE_ID,CURR_VERSION_NO,EFFECTIVE_DATE,SUB_ADF_NUMBER,"+
			"RECORD_INDICATOR_NT,RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, FEED_STG_NAME, VIEW_NAME) "+
				"Values (?, ?, ?, ?, ?,?,?,?, ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103),?,?, ?, ?,?,?,  GetDate(),GetDate(), ?, ?)";
			
		Object[] args = {vObject.getTemplateName(), vObject.getGeneralDescription(), vObject.getFeedCategory(), vObject.getProgram(),
			vObject.getDefaultAcquProcessTypeAT(),vObject.getDefaultAcquProcessType(),vObject.getTemplateStatusNt(),vObject.getTemplateStatus(),
			vObject.getProcessSequence(),vObject.getFilePattern(),vObject.getExcelFilePattern(),vObject.getExcelTemplateId(),vObject.getCurrVersionNo(),vObject.getEffectiveDate(),vObject.getSubAdfNumber(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getFeedStgName(),vObject.getViewName()};
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(TemplateNameVb vObject){
		String query = "Update TEMPLATE_NAMES Set GENERAL_DESCRIPTION = ?, FEED_CATEGORY = ?, "+
			"PROGRAM = ?,"+
			"DEFAULT_ACQ_PROCESS_TYPE_AT = ?, DEFAULT_ACQ_PROCESS_TYPE = ?,  TEMPLATE_STATUS_NT=?,TEMPLATE_STATUS=? ,"+
			"PROCESS_SEQUENCE = ?,FILE_PATTERN = ?,EXCEL_FILE_PATTERN = ?,EXCEL_TEMPLATE_ID = ? ,CURR_VERSION_NO=?, EFFECTIVE_DATE = CONVERT(datetime, ?, 103),SUB_ADF_NUMBER=?, "+
			"INTERNAL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), FEED_STG_NAME = ?, VIEW_NAME = ? Where TEMPLATE_NAME = ?";
		Object[] args = { vObject.getGeneralDescription(), vObject.getFeedCategory(), vObject.getProgram(),
				 vObject.getDefaultAcquProcessTypeAT(),vObject.getDefaultAcquProcessType(), vObject.getTemplateStatusNt(),vObject.getTemplateStatus(),
				 vObject.getProcessSequence(),vObject.getFilePattern(),vObject.getExcelFilePattern(),vObject.getExcelTemplateId(),vObject.getCurrVersionNo(),vObject.getEffectiveDate(),vObject.getSubAdfNumber(),
				 vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				 vObject.getVerifier(), vObject.getFeedStgName(), vObject.getViewName(), vObject.getTemplateName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(TemplateNameVb vObject){
		String query = "Update TEMPLATE_NAMES_PEND Set  GENERAL_DESCRIPTION = ?, FEED_CATEGORY = ?, "+
				"PROGRAM = ?,"+
				"DEFAULT_ACQ_PROCESS_TYPE_AT = ?, DEFAULT_ACQ_PROCESS_TYPE = ?,   TEMPLATE_STATUS_NT=?,TEMPLATE_STATUS=?, "+
				"PROCESS_SEQUENCE = ?,FILE_PATTERN = ?,EXCEL_FILE_PATTERN = ?,EXCEL_TEMPLATE_ID = ? ,CURR_VERSION_NO=?, EFFECTIVE_DATE = CONVERT(datetime, ?, 103),SUB_ADF_NUMBER=?, "+
			"INTERNAL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), FEED_STG_NAME = ?, VIEW_NAME = ? Where TEMPLATE_NAME = ?";
		Object[] args = {vObject.getGeneralDescription(), vObject.getFeedCategory(), vObject.getProgram(),
				 vObject.getDefaultAcquProcessTypeAT(),vObject.getDefaultAcquProcessType(), vObject.getTemplateStatusNt(),vObject.getTemplateStatus(),
				 vObject.getProcessSequence(),vObject.getFilePattern(),vObject.getExcelFilePattern(),vObject.getExcelTemplateId(),vObject.getCurrVersionNo(),vObject.getEffectiveDate(),vObject.getSubAdfNumber(),
				 vObject.getInternalStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getFeedStgName(), vObject.getViewName(), vObject.getTemplateName()};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected int doDeleteAppr(TemplateNameVb vObject){
		String query = "Delete From TEMPLATE_NAMES Where TEMPLATE_NAME = ?";
		Object[] args = {vObject.getTemplateName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(TemplateNameVb vObject){
		String query = "Delete From TEMPLATE_NAMES_PEND Where TEMPLATE_NAME = ?";
		Object[] args = {vObject.getTemplateName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(TemplateNameVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "TEMPLATE_NAME:" + vObject.getTemplateName();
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
	protected void setServiceDefaults(){
		serviceName = "templateDesign";
		serviceDesc = CommonUtils.getResourceManger().getString("templateDesign");
		tableName = "TEMPLATE_DESIGN";
		childTableName = "TEMPLATE_DESIGN";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(TemplateNameVb templateNameVb){
		return getBuildModuleStatus(templateNameVb.getTemplateName(), templateNameVb.getTemplateName());
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb = new TemplateNameVb();
				return templateNameVb;
			}
		};
		return mapper;
	}
	public List<TemplateNameVb> getTemplatePopUp(TemplateNameVb dObj){
		setServiceDefaults();
		String query = new String("SELECT TAPPR.TEMPLATE_NAME , TAPPR.COLUMN_NAME ,TAPPR.COLUMN_ID ,TAPPR.DATA_TYPE ,TAPPR.CHAR_USED ,TAPPR.DATA_LENGTH ,TAPPR.DATA_SCALING ," +
			"TAPPR.DATA_INDEX ,TAPPR.GUIDELINES ,TAPPR.MANDATORY_FLAG ,TAPPR.DEFAULT_VALUES ,TAPPR.COLUMN_DESCRIPTION ," +
			"TAPPR.DATA_SAMPLE ,INTERNAL_STATUS, " +
			"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, ERROR_DESCRIPTION,TEMPLATE_DESIGN_STATUS " +
			" FROM TEMPLATE_DESIGN TAPPR Where TAppr.TEMPLATE_NAME = '"+dObj.getTemplateName()+"' AND isnull(TAppr.INTERNAL_STATUS,0) <> 3 ORDER BY TAPPR.COLUMN_ID ");
		try{
			return getJdbcTemplate().query(query, getTemplateDesignMapper());
		}catch(Exception ex){
			ex.printStackTrace(); 
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	public int getMaxColumnId(String templateName){
		String strQuery = new String("select max(COLUMN_id)+1 FROM TEMPLATE_DESIGN  where TEMPLATE_NAME = '"+templateName+"' ");
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString());
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getMaxIndex(String templateName){
		String strQuery = new String("select max(DATA_INDEX)+1 FROM TEMPLATE_DESIGN  WHERE TEMPLATE_NAME = '"+templateName+"' ");
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString());
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public int doInsertionTemplateNamesAppr(TemplateNameVb vObject){
		String query = "Insert Into TEMPLATE_DESIGN(TEMPLATE_NAME, COLUMN_NAME, COLUMN_ID, DATA_TYPE, CHAR_USED, DATA_LENGTH, DATA_SCALING, DATA_INDEX, GUIDELINES, MANDATORY_FLAG_NT, "
			+ "MANDATORY_FLAG , DEFAULT_VALUES, COLUMN_DESCRIPTION, DATA_SAMPLE, EFFECTIVE_DATE, TEMPLATE_DESIGN_STATUS_NT, TEMPLATE_DESIGN_STATUS,"+
			"RECORD_INDICATOR_NT,RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, FEED_STG_NAME, VIEW_NAME) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = { vObject.getTemplateName(), vObject.getColumnName(), vObject.getColumnId(), vObject.getDataType(), vObject.getCharUsed(), vObject.getDataLength(), vObject.getDataScaling(),
				vObject.getDataIndex(), vObject.getGuidelines(), vObject.getMandatoryFlagNt(), vObject.getMandatoryFlag(), vObject.getDefaultValues(), vObject.getColumnDescription(), 
				vObject.getDataSample(), vObject.getEffectiveDate(), 1, 0, 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getFeedStgName(),vObject.getViewName()};
			return getJdbcTemplate().update(query,args);
	}
	public int doUpdateTemplateNamesAppr(TemplateNameVb vObject){
			String query = "Update TEMPLATE_DESIGN Set  TEMPLATE_DESIGN_STATUS = ?, " 
				+ " DATE_LAST_MODIFIED = GetDate() WHERE TEMPLATE_NAME = ? AND COLUMN_NAME = ? ";
		Object[] args = { vObject.getTemplateDesignStatus(), vObject.getTemplateName(),vObject.getColumnName()};
			return getJdbcTemplate().update(query,args);
	}
	protected int doDeleteTemplateNamesAppr(TemplateNameVb vObject){
		String query = "Delete From TEMPLATE_DESIGN Where TEMPLATE_NAME = ? AND COLUMN_NAME = ? ";
		Object[] args = {vObject.getTemplateName(), vObject.getColumnName()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	public ExceptionCode doInsertApprRecordForNonTrans(TemplateNameVb vObject) throws RuntimeCustomException {
		List<TemplateNameVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<TemplateNameVb>)collTemp).get(0));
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
		vObject.setInternalStatus(1);
		retVal = doInsertionApprPopup(vObject);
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	protected int doInsertionApprPopup(TemplateNameVb vObject){
		int columnId = getMaxColumnId(vObject.getTemplateName());
		int indexId =  getMaxIndex(vObject.getTemplateName());
		if(ValidationUtil.isValid(vObject.getDataIndex())){
			vObject.setDataIndex(""+indexId);
		}
		String query = "Insert Into TEMPLATE_DESIGN(TEMPLATE_NAME, COLUMN_NAME, COLUMN_ID, DATA_TYPE, CHAR_USED, "+
			"DATA_LENGTH,DATA_SCALING,DATA_INDEX,GUIDELINES,MANDATORY_FLAG_NT,MANDATORY_FLAG,DEFAULT_VALUES,COLUMN_DESCRIPTION,"+
			"DATA_SAMPLE,EFFECTIVE_DATE, TEMPLATE_DESIGN_STATUS_NT, TEMPLATE_DESIGN_STATUS, MAKER, VERIFIER, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?,?,?,?, ?, ?, ?, ?, ?, ?,CONVERT(datetime, ?, 103), ?,?, ?,?,?,?,?, GetDate(),GetDate())";
		Object[] args = { vObject.getTemplateName(), vObject.getColumnName(), columnId, vObject.getDataType(),
			vObject.getCharUsed(),vObject.getDataLength(),vObject.getDataScaling(),vObject.getDataIndex(),
			vObject.getGuidelines(),vObject.getMandatoryFlagNt(),vObject.getMandatoryFlag(),vObject.getDefaultValues(),vObject.getColumnDescription(),
			vObject.getDataSample(),vObject.getEffectiveDate(), vObject.getTemplateDesignStatusNt(), vObject.getTemplateDesignStatus(), vObject.getMaker(),vObject.getVerifier(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};
			return getJdbcTemplate().update(query,args);
	}
	public List<TemplateNameVb> getQueryResultsForPopup(TemplateNameVb dObj, int intStatus){
		List<TemplateNameVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.TEMPLATE_NAME, TAppr.COLUMN_NAME, TAppr.COLUMN_ID," +
				"TAppr.DATA_TYPE, " +
				"TAppr.CHAR_USED, " +
				"TAppr.DATA_LENGTH,TAppr.DATA_SCALING,TAppr.DATA_INDEX," +
				"TAppr.GUIDELINES,TAppr.MANDATORY_FLAG_NT,TAppr.MANDATORY_FLAG ,TAppr.DEFAULT_VALUES , TAppr.COLUMN_DESCRIPTION," +
				"TAppr.DATA_SAMPLE," +
				"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, "+
				"TAppr.TEMPLATE_DESIGN_STATUS_NT," +
				"TAppr.TEMPLATE_DESIGN_STATUS," +
				"TAppr.MAKER," +
				"TAppr.VERIFIER," + 
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " +
				"TAppr.INTERNAL_STATUS, To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"To_Char(TAppr.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION,TAppr.ERROR_DESCRIPTION" +
				" From TEMPLATE_DESIGN TAppr Where TAppr.TEMPLATE_NAME = ? AND TAppr.COLUMN_NAME = ?"); 
	
			Object objParams[] = new Object[intKeyFieldsCount];
			objParams[0] = new String(dObj.getTemplateName());	//[TEMPLATE_NAME]
			objParams[1] = new String(dObj.getColumnName());	//[COLUMN_NAME]

		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getTemplateDesignMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertApprRecordForNonTransPopup(TemplateNameVb vObject) throws RuntimeCustomException {
		List<TemplateNameVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.ADD;
		strApproveOperation =Constants.ADD;		
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecordPopup(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<TemplateNameVb>)collTemp).get(0));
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
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		vObject.setInternalStatus(1);
		retVal = doInsertionApprPopup(vObject);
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

	protected List<TemplateNameVb> selectApprovedRecordPopup(TemplateNameVb vObject){
		return getQueryResultsForPopup(vObject, Constants.STATUS_ZERO);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doUpdateApprRecordPopup(List<TemplateNameVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
				for(TemplateNameVb vObject : vObjects){
					if(vObject.isChecked()){
						if(vObject.isNewRecord()){
							strCurrentOperation = Constants.ADD;
							exceptionCode = doInsertApprRecordForNonTransPopup(vObject);
							if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
								throw buildRuntimeCustomException(exceptionCode);
							}
						}else{
							strCurrentOperation = Constants.MODIFY;
							exceptionCode = doUpdateApprRecordForNonTransPopup(vObject);
							if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
								throw buildRuntimeCustomException(exceptionCode);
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
			logger.error("Error in Modify.",ex);
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	protected ExceptionCode doUpdateApprRecordForNonTransPopup(TemplateNameVb vObject) throws RuntimeCustomException  {
		List<TemplateNameVb> collTemp = null;
		TemplateNameVb vObjectlocal = null;
		TemplateNameVb auditlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectlocal = ((ArrayList<TemplateNameVb>)collTemp).get(0);
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		
		/*if(!vObjectlocal.compare(vObject)){*/
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(vObject.getInternalStatus() == 1){ 
				vObject.setInternalStatus(1);
			}else{
				vObject.setInternalStatus(2);
			}
			retVal = doUpdateApprPopup(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
			exceptionCode = writeAuditLog(vObject, vObjectlocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
		/*}*/
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	protected int doUpdateApprPopup(TemplateNameVb vObject){
		if(!"".equalsIgnoreCase(vObject.getDataIndex())){
			int indexId =  getMaxIndex(vObject.getTemplateName());
			if(ValidationUtil.isValid(vObject.getDataIndex())){
				vObject.setDataIndex(""+indexId);
			}
		}
		String query = "Update TEMPLATE_DESIGN Set COLUMN_ID = ?, DATA_TYPE = ?, "+
				"CHAR_USED = ?,DATA_LENGTH = ?,DATA_SCALING = ?,DATA_INDEX = ?,GUIDELINES = ?,"+
				"MANDATORY_FLAG = ?,DEFAULT_VALUES = ?,COLUMN_DESCRIPTION = ?,DATA_SAMPLE = ?,EFFECTIVE_DATE = CONVERT(datetime, ?, 103),"+
				"TEMPLATE_DESIGN_STATUS = ?,"+ 
				"MAKER = ?, VERIFIER = ?, RECORD_INDICATOR = ?,INTERNAL_STATUS = ?,"+ 
				"DATE_LAST_MODIFIED = GetDate() Where TEMPLATE_NAME = ? AND COLUMN_NAME = ?";
		
		Object[] args = {vObject.getColumnId(), vObject.getDataType(),
				vObject.getCharUsed(),vObject.getDataLength(),vObject.getDataScaling(),vObject.getDataIndex(),
				vObject.getGuidelines(),vObject.getMandatoryFlag(),vObject.getDefaultValues(),vObject.getColumnDescription(),
				vObject.getDataSample(),vObject.getEffectiveDate(), vObject.getTemplateDesignStatus(), 
				vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicator(),
				vObject.getInternalStatus(),vObject.getTemplateName(), vObject.getColumnName()};
		
		return getJdbcTemplate().update(query,args);
	}
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doDeleteRecordPopup(List<TemplateNameVb> vObjects, TemplateNameVb vObjectParam) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		strApproveOperation =Constants.DELETE;
		strErrorDesc  = "";
		setServiceDefaults();
		strCurrentOperation = Constants.DELETE;
		try {
				for(TemplateNameVb vObject : vObjects){
					if(vObject.isChecked()){
						vObject.setStaticDelete(vObjectParam.isStaticDelete());
						vObject.setVerificationRequired(vObjectParam.isVerificationRequired());
						exceptionCode = doDeleteRecordForNonTransPopup(vObject);
						if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
							throw buildRuntimeCustomException(exceptionCode);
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
			logger.error("Error in Delete.",ex);
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected ExceptionCode doDeleteRecordForNonTrans(TemplateNameVb vObject) throws RuntimeCustomException {
		TemplateNameVb vObjectlocal = null;
		List<TemplateNameVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		collTemp = selectApprovedRecordPopup(vObject);
		if (collTemp == null){
			logger.error("Collection is null");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			vObjectlocal = ((ArrayList<TemplateNameVb>)collTemp).get(0);
			int intStaticDeletionFlag = getStatus(vObjectlocal);
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecordPopup(vObject);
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
		if(vObjectlocal==null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
		    vObjectlocal=((ArrayList<TemplateNameVb>)collTemp).get(0);
		    vObjectlocal.setDateCreation(vObject.getDateCreation());
		}
		//vObjectlocal.setDateCreation(vObject.getDateCreation());
		vObjectlocal.setMaker(getIntCurrentUserId());
		vObjectlocal.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectlocal.setVerifier(0);
		retVal = doInsertionPendWithDc(vObjectlocal);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	protected ExceptionCode doDeleteRecordForNonTransPopup(TemplateNameVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		vObject.setTemplateDesignStatus(9);
		/*if(vObject.getInternalStatus() == 1){ 
			vObject.setInternalStatus(1);
			retVal = doDeleteTemplateNamesAppr(vObject);
		}else{
			vObject.setInternalStatus(3);*/
			retVal = doUpdateTemplateNamesAppr(vObject);
//		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObject.setVerifier(0);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	public List<TableColumnsVb> findGuidelineDesc(TemplateNameVb templateNameVb) throws DataAccessException {
		String refTable=templateNameVb.getRefTable();
		String sql = "SELECT DISTINCT COLUMN_NAME,COLUMN_ID FROM ALL_TAB_COLUMNS WHERE TABLE_NAME='"+refTable+"' ORDER BY COLUMN_ID ";
		return getJdbcTemplate().query(sql,  getTableColumnsDesc());
	}
	public RowMapper getTableColumnsDesc(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb = new TemplateNameVb();
				templateNameVb.setRefColumn(rs.getString("COLUMN_NAME"));
				return templateNameVb;
			}
		};
		return mapper;
	}	
	public RowMapper getColumnNamesMapper(final boolean isDataSample){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
				columnHeadersVb.setCaption(ValidationUtil.isValid(rs.getString("COLUMN_NAME"))?rs.getString("COLUMN_NAME"):"");
				if(isDataSample)
					columnHeadersVb.setDbColumnName(ValidationUtil.isValid(rs.getString("DATA_SAMPLE"))?rs.getString("DATA_SAMPLE"):"");
				columnHeadersVb.setColType("T");
				return columnHeadersVb;
			}
		};
		return mapper;
	}
	public RowMapper getDataNamesMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb templateNameVb = new ReportStgVb();
				if(rs.getString("COLUMN_NAME")!=null)
					templateNameVb.setDataColumn1(rs.getString("COLUMN_NAME"));
				else
					templateNameVb.setDataColumn1("");
				if(rs.getString("DATA_TYPE")!=null)
					templateNameVb.setDataColumn2(rs.getString("DATA_TYPE"));
				else
					templateNameVb.setDataColumn2("");
				if(rs.getString("DATA_LENGTH")!=null)
					templateNameVb.setDataColumn3(rs.getString("DATA_LENGTH"));
				else
					templateNameVb.setDataColumn3("");
				if(rs.getString("DATA_INDEX")!=null)
					templateNameVb.setDataColumn4(rs.getString("DATA_INDEX"));
				else
					templateNameVb.setDataColumn4("");
				if(rs.getString("GUIDELINES")!=null)
					templateNameVb.setDataColumn5(rs.getString("GUIDELINES"));
				else
					templateNameVb.setDataColumn5("");
				if(rs.getString("MANDATORY_FLAG")!=null)
					templateNameVb.setDataColumn6(rs.getString("MANDATORY_FLAG"));
				else
					templateNameVb.setDataColumn6("");
				if(rs.getString("COLUMN_DESCRIPTION")!=null)
					templateNameVb.setDataColumn7(rs.getString("COLUMN_DESCRIPTION"));
				else
					templateNameVb.setDataColumn7("");
				if(rs.getString("DATA_SAMPLE")!=null)
					templateNameVb.setDataColumn8(rs.getString("DATA_SAMPLE"));
				else
					templateNameVb.setDataColumn8("");
				
				return templateNameVb;
			}
		};
		return mapper;
	}

	public List<ColumnHeadersVb> getTableColumnsForTemplate(TemplateNameVb dObj,String mainTableName){
		List<ColumnHeadersVb> collTemp = null;
		if("TEMPLATE_DESIGN".equalsIgnoreCase(mainTableName)){
			String strQueryAppr = new String("SELECT COLUMN_NAME, DATA_TYPE, DATA_LENGTH, DATA_SAMPLE from "+mainTableName+" where template_name= ? AND "+
                    " COLUMN_NAME NOT IN('RECORD_INDICATOR_NT', 'RECORD_INDICATOR', 'MAKER', 'VERIFIER', 'INTERNAL_STATUS', 'DATE_LAST_MODIFIED', 'DATE_CREATION') "+  
                    " and (COLUMN_NAME not like '%\\_NT' escape '\\' and  column_name not like '%\\_AT' escape '\\') "+
                    " ORDER BY COLUMN_ID ");	
			Object objParams[] = new Object[1];
			objParams[0] = new String(dObj.getTemplateName().toUpperCase());
	
			try
			{
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getColumnNamesMapper(true));
				return collTemp;
			}catch(Exception ex){
				ex.printStackTrace();
				logger.error("Error: getTableColumnsForTemplate Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
				if (objParams != null)
					for(int i=0 ; i< objParams.length; i++)
						logger.error("objParams[" + i + "]" + objParams[i].toString());
				return null;
			}
		}else{
			String strQueryAppr = new String("SELECT COLUMN_NAME, DATA_TYPE, DATA_LENGTH, DATA_SAMPLE from "+mainTableName+" where template_name= ? AND VERSION_NO = '"+dObj.getCurrVersionNo()+"' AND "+
	                " COLUMN_NAME NOT IN('RECORD_INDICATOR_NT', 'RECORD_INDICATOR', 'MAKER', 'VERIFIER', 'INTERNAL_STATUS', 'DATE_LAST_MODIFIED', 'DATE_CREATION') "+  
	                " and (COLUMN_NAME not like '%\\_NT' escape '\\' and  column_name not like '%\\_AT' escape '\\') "+
	                " ORDER BY COLUMN_ID ");	
			Object objParams[] = new Object[1];
			objParams[0] = new String(dObj.getTemplateName().toUpperCase());
	
			try
			{
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getColumnNamesMapper(true));
				return collTemp;
			}catch(Exception ex){
				ex.printStackTrace();
				logger.error("Error: getTableColumnsForTemplate Exception :   ");
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
				if (objParams != null)
					for(int i=0 ; i< objParams.length; i++)
						logger.error("objParams[" + i + "]" + objParams[i].toString());
				return null;
			}
		}
	}
	public List<ColumnHeadersVb> getTableHeadersForTemplate(TemplateNameVb dObj,String mainTableName){
		List<ColumnHeadersVb> collTemp = null;
		String strQueryAppr = new String("select COLUMN_NAME,DATA_TYPE,DATA_LENGTH from ALL_TAB_COLUMNS where table_name = '"+mainTableName+"' "+
										"and column_name in ('COLUMN_NAME','DATA_TYPE','DATA_LENGTH' ,'DATA_INDEX' ,'GUIDELINES' ,'MANDATORY_FLAG' , 'COLUMN_DESCRIPTION' ,'DATA_SAMPLE','EFFECTIVE_DATE','INTERNAL_STATUS') "+
										"and owner = '"+owner+"' AND  COLUMN_NAME NOT IN('RECORD_INDICATOR_NT', 'RECORD_INDICATOR', 'MAKER', 'VERIFIER', 'DATE_LAST_MODIFIED', 'DATE_CREATION') "+ 
										"and (COLUMN_NAME not like '%\\_NT' escape '\\' and  column_name not like '%\\_AT' escape '\\')  "+
										"ORDER BY COLUMN_ID ");	

		try{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),getColumnNamesMapper(false));
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getTableColumnsForTemplate Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			return null;
		}
	}
	public String getListReportDataForExportAsXMLStringWithMultipleHeaders(TemplateNameVb templateNameVb, final List<ColumnHeadersVb> columnHeaders, long min, long max,String mainTableName) {
		String query = "";
		try{
			if("TEMPLATE_DESIGN".equalsIgnoreCase(mainTableName)){
				query = "SELECT COLUMN_NAME,DATA_TYPE,DATA_LENGTH,DATA_INDEX,case when GUIDELINES is not null then 'Y' else null end GUIDELINES, "+
						 "case when MANDATORY_FLAG = '1' then 'Y' else 'N' end MANDATORY_FLAG, COLUMN_DESCRIPTION,DATA_SAMPLE, To_Char(EFFECTIVE_DATE, 'DD-MM-YYYY') EFFECTIVE_DATE, isnull(INTERNAL_STATUS,0) INTERNAL_STATUS from "+mainTableName+" "+  
						 " where template_name= '"+templateNameVb.getTemplateName().toUpperCase()+"' AND " +
			              " COLUMN_NAME NOT IN('RECORD_INDICATOR_NT', 'RECORD_INDICATOR', 'MAKER', 'VERIFIER', 'INTERNAL_STATUS', 'DATE_LAST_MODIFIED', 'DATE_CREATION') "+ 
			              " and (COLUMN_NAME not like '%\\_NT' escape '\\' and  column_name not like '%\\_AT' escape '\\') "+
			              " ORDER BY COLUMN_ID ";
			}else{
				query = "SELECT COLUMN_NAME,DATA_TYPE,DATA_LENGTH,DATA_INDEX,case when GUIDELINES is not null then 'Y' else null end GUIDELINES, "+
						 "case when MANDATORY_FLAG = '1' then 'Y' else 'N' end MANDATORY_FLAG, COLUMN_DESCRIPTION,DATA_SAMPLE, To_Char(EFFECTIVE_DATE, 'DD-MM-YYYY') EFFECTIVE_DATE, isnull(INTERNAL_STATUS,0) INTERNAL_STATUS from "+mainTableName+" "+  
						 " where template_name= '"+templateNameVb.getTemplateName().toUpperCase()+"' AND VERSION_NO = '"+templateNameVb.getCurrVersionNo()+"' AND " +
			              " COLUMN_NAME NOT IN('RECORD_INDICATOR_NT', 'RECORD_INDICATOR', 'MAKER', 'VERIFIER', 'INTERNAL_STATUS', 'DATE_LAST_MODIFIED', 'DATE_CREATION') "+ 
			              " and (COLUMN_NAME not like '%\\_NT' escape '\\' and  column_name not like '%\\_AT' escape '\\') "+
			              " ORDER BY COLUMN_ID ";
			}
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
				     while(rs.next()){
					    lResult.append("<tableRow>");
					    for(ColumnHeadersVb columnHeader:columnHeaders){
				    	    String value = "";
				    	    if(ValidationUtil.isValid(columnHeader.getCaption())){
									value = rs.getString(columnHeader.getCaption());
								    if(!ValidationUtil.isValid(value)) value="";
								    lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
				    	    }
						}
					    try{
							String value = rs.getString("FORMAT_TYPE");
							if(!ValidationUtil.isValid(value)) value=""; 
							lResult.append("<").append("formatType").append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append("formatType").append(">");
						}catch(Exception e){
							//Do nothing this is a format column
						}
					    lResult.append("</tableRow>");
				     }
				     lResult.append("</tableData>");
					return lResult.toString();
				}
			};
			return (String)getJdbcTemplate().query(query, mapper);
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException())); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	
	@Override
	protected String getAuditString(TemplateNameVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		try
		{	
			if(ValidationUtil.isValid(vObject.getTemplateName()))
				strAudit.append("TEMPLATE_NAME"+auditDelimiterColVal+vObject.getTemplateName().trim());
			else
				strAudit.append("TEMPLATE_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			 
			if(ValidationUtil.isValid(vObject.getColumnName()))
				strAudit.append("COLUMN_NAME"+auditDelimiterColVal+vObject.getColumnName().trim());
			else
				strAudit.append("COLUMN_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getColumnDescription()))
				strAudit.append("COLUMN_DESCRIPTION"+auditDelimiterColVal+vObject.getColumnDescription().trim());
			else
				strAudit.append("COLUMN_DESCRIPTION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getColumnId()))
				strAudit.append("COLUMN_ID"+auditDelimiterColVal+vObject.getColumnId().trim());
			else
				strAudit.append("COLUMN_ID"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDataType()))
				strAudit.append("DATA_TYPE"+auditDelimiterColVal+vObject.getDataType().trim());
			else
				strAudit.append("DATA_TYPE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getCharUsed()))
				strAudit.append("CHAR_USED"+auditDelimiterColVal+vObject.getCharUsed().trim());
			else
				strAudit.append("CHAR_USED"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDataScaling()))
				strAudit.append("DATA_SCALING"+auditDelimiterColVal+vObject.getDataScaling().trim());
			else
				strAudit.append("DATA_SCALING"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDataIndex()))
				strAudit.append("DATA_INDEX"+auditDelimiterColVal+vObject.getDataIndex().trim());
			else
				strAudit.append("DATA_INDEX"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getGuidelines()))
				strAudit.append("GUIDELINES"+auditDelimiterColVal+vObject.getGuidelines().trim());
			else
				strAudit.append("GUIDELINES"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("MANDATORY_FLAG_NT"+auditDelimiterColVal+vObject.getMandatoryFlagNt());
			strAudit.append(auditDelimiter);
			
			strAudit.append("MANDATORY_FLAG"+auditDelimiterColVal+vObject.getMandatoryFlag());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDefaultValues()))
				strAudit.append("DEFAULT_VALUES"+auditDelimiterColVal+vObject.getDefaultValues().trim());
			else
				strAudit.append("DEFAULT_VALUES"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDataSample()))
				strAudit.append("DATA_SAMPLE"+auditDelimiterColVal+vObject.getDataSample().trim());
			else
				strAudit.append("DATA_SAMPLE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getEffectiveDate()))
				strAudit.append("EFFECTIVE_DATE"+auditDelimiterColVal+vObject.getEffectiveDate().trim());
			else
				strAudit.append("EFFECTIVE_DATE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("TEMPLATE_DESIGN_STATUS_NT"+auditDelimiterColVal+vObject.getTemplateDesignStatusNt());
			strAudit.append(auditDelimiter);
			
			strAudit.append("TEMPLATE_DESIGN_STATUS"+auditDelimiterColVal+vObject.getTemplateDesignStatus());
			strAudit.append(auditDelimiter);
			
			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			
			if(vObject.getRecordIndicator() == -1){vObject.setRecordIndicator(0);}
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			
			strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
			strAudit.append(auditDelimiter);
			
			strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
			strAudit.append(auditDelimiter);
			
			strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDateLastModified()))
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());                                    
			else                                                                                      
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");                                                                
			strAudit.append(auditDelimiter);     
			
			if(ValidationUtil.isValid(vObject.getDateCreation()))
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());                                    
			else                                                                                      
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");                                                                
			strAudit.append(auditDelimiter); 
		}
		catch(Exception ex)
		{
			strErrorDesc = ex.getMessage();
			strAudit = strAudit.append(strErrorDesc);
			ex.printStackTrace();
		}
		return strAudit.toString();
	}
	@Override
	public void fetchMakerVerifierNames(TemplateNameVb object){
		String sql = " select USER_NAME FROM Vision_Users_New where VISION_ID = ?";
		ArrayList<String> lLocaList = new ArrayList<String>(1);
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				return (rs.getString("USER_NAME"));
			}
		};
		if(object.getMaker() >0){
			Object[] args = {object.getMaker()};
			lLocaList = (ArrayList<String>) getJdbcTemplate().query(sql, args, mapper);
			if(lLocaList == null || lLocaList.isEmpty()){
				object.setMakerName("");
			}else{
				object.setMakerName(lLocaList.get(0));
			}
			
		}
		if(object.getVerifier() > 0){
			Object[] args = {object.getVerifier()};
			lLocaList = (ArrayList<String>) getJdbcTemplate().query(sql, args, mapper);
			if(lLocaList == null || lLocaList.isEmpty()){
				object.setVerifierName("");
			}else{
				object.setVerifierName(lLocaList.get(0));
			}
		}
		
	}
	public List<TemplateNameVb> getGuideLine(TemplateNameVb templateNameVb,String mainTableName) throws DataAccessException {
		if("TEMPLATE_DESIGN".equalsIgnoreCase(mainTableName)){
			String sql = "Select COLUMN_NAME,GUIDELINES from "+mainTableName+" where TEMPLATE_NAME = '"+templateNameVb.getTemplateName()+"' and GUIDELINES is not null ORDER BY COLUMN_ID";
			return getJdbcTemplate().query(sql,  getGuideLine());
		}else{
			String sql = "Select COLUMN_NAME,GUIDELINES from "+mainTableName+" where TEMPLATE_NAME = '"+templateNameVb.getTemplateName()+"' and VERSION_NO = '"+templateNameVb.getCurrVersionNo()+"' and GUIDELINES is not null ORDER BY COLUMN_ID";
			return getJdbcTemplate().query(sql,  getGuideLine());
		}
	}
	public RowMapper getGuideLine(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb = new TemplateNameVb();
				templateNameVb.setColumnName(rs.getString("COLUMN_NAME"));
				templateNameVb.setGuidelines(rs.getString("GUIDELINES"));
				return templateNameVb;
			}
		};
		return mapper;
	}
	
	public String getListReportDataForExportAsXMLStringGuideLines(String tableName,String ColumnName,String ColumnDesc,String Cndtn, final List<ColumnHeadersVb> columnHeaders, long min, long max) {
		String query = "";
		try{
			if(ValidationUtil.isValid(Cndtn) && !"#".equalsIgnoreCase(Cndtn)){
				query = "Select "+ColumnName+"  , "+ColumnDesc+" from "+tableName+" where "+Cndtn+"";	
			}else{
				query = "Select "+ColumnName+" , "+ColumnDesc+" from "+tableName+"";
			}
			
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs)  throws SQLException, DataAccessException {
					StringBuffer lResult = new StringBuffer("");
					lResult.append("<tableData>");
				     while(rs.next()){
					    lResult.append("<tableRow>");
					    for(ColumnHeadersVb columnHeader:columnHeaders){
				    	    String value = "";
				    	    if(ValidationUtil.isValid(columnHeader.getCaption())){
				    	    	if(columnHeader.getCaption().contains(",")){
				    				String[] parts = columnHeader.getCaption().split(",");
				    				columnHeader.setCaption(parts[0]);
				    			}
									value = rs.getString(columnHeader.getCaption());
								    if(value == null) value="";
								    lResult.append("<").append(columnHeader.getCaption()).append(">").append(StringEscapeUtils.escapeXml(value)).append("</").append(columnHeader.getCaption()).append(">");
				    	    }
						}
					    lResult.append("</tableRow>");
				     }
				     lResult.append("</tableData>");
					return lResult.toString();
				}
			};
			return (String)getJdbcTemplate().query(query, mapper);
		}catch(BadSqlGrammarException ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = parseErrorMsg(new UncategorizedSQLException( "","", ex.getSQLException()));
			return "";
			//throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			strErrorDesc = ex.getMessage(); 
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}
	}
	public List<TemplateNameVb> getCurrVersionListForPopUp(TemplateNameVb dObj){
		String query = new String("SELECT DISTINCT isnull(CURR_VERSION_NO,1) CURR_VERSION_NO FROM TEMPLATE_NAMES WHERE TEMPLATE_NAME= '"+dObj.getTemplateName()+"' ORDER BY 1");
			return getJdbcTemplate().query(query, getVersionMapperPop());
	}
	public RowMapper getVersionMapperPop(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb1 = new TemplateNameVb();
				templateNameVb1.setCurrVersionNo(rs.getString("CURR_VERSION_NO"));
				return templateNameVb1;
			}
		};
		return mapper;
	}
	public List<TemplateNameVb> getCurrVersionList(TemplateNameVb dObj){
		String query = new String("SELECT DISTINCT VERSION_NO  FROM TEMPLATE_DESIGN_AD WHERE TEMPLATE_NAME= '"+dObj.getTemplateName()+"' ORDER BY 1");
			return getJdbcTemplate().query(query, getVersionMapper());
	}
	public RowMapper getVersionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb1 = new TemplateNameVb();
				templateNameVb1.setCurrVersionNo(rs.getString("VERSION_NO"));
				return templateNameVb1;
			}
		};
		return mapper;
	}
	public List<TemplateNameVb> getTemplateNamesPopUpForCurrVersion(TemplateNameVb dObj){
		setServiceDefaults();
		String query = new String("SELECT TAPPR.TEMPLATE_NAME ,TAPPR.COLUMN_NAME ,TAPPR.COLUMN_ID ,TAPPR.DATA_TYPE ,TAPPR.CHAR_USED ,TAPPR.DATA_LENGTH ,TAPPR.DATA_SCALING ," +
			"TAPPR.DATA_INDEX ,TAPPR.GUIDELINES ,TAPPR.MANDATORY_FLAG ,TAPPR.DEFAULT_VALUES ,TAPPR.COLUMN_DESCRIPTION ," +
			"TAPPR.DATA_SAMPLE ,INTERNAL_STATUS, " +
			"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE " +
			" FROM TEMPLATE_DESIGN_AD TAPPR Where TAppr.TEMPLATE_NAME = '"+dObj.getTemplateName()+"' AND VERSION_NO = '"+dObj.getCurrVersionNo()+"' ORDER BY TAPPR.COLUMN_ID ");
		try{
			return getJdbcTemplate().query(query, getCurrVersionMapper());
		}catch(Exception ex){
			ex.printStackTrace(); 
			logger.error(((query==null)? "query is Null":query));
			return null;
		}
	}
	
	public ExceptionCode updateCurrVersionToAD(List<TemplateNameVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode =null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
				for(TemplateNameVb vObject : vObjects){
							strCurrentOperation = Constants.MODIFY;
							exceptionCode = updateAD(vObject);
							if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION ){
								throw buildRuntimeCustomException(exceptionCode);
							}
				}
				return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception ex){
			logger.error("Error in Modify.",ex);
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	protected ExceptionCode updateAD(TemplateNameVb vObject) throws RuntimeCustomException  {
		List<TemplateNameVb> collTemp = null;
		TemplateNameVb vObjectlocal = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		    vObject.setMaker(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(getIntCurrentUserId());
			if(vObject.getInternalStatus() == 1){ 
				vObject.setInternalStatus(1);
			}else{
				vObject.setInternalStatus(2);
			}
			retVal = updateRecordsAD(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	protected int updateRecordsAD(TemplateNameVb vObject){
		String query = "Insert Into TEMPLATE_DESIGN_AD (TEMPLATE_NAME,VERSION_NO,COLUMN_NAME,COLUMN_ID,DATA_TYPE,CHAR_USED,DATA_LENGTH,DATA_SCALING,DATA_INDEX,"
			       + "GUIDELINES,MANDATORY_FLAG, DEFAULT_VALUES,COLUMN_DESCRIPTION,DATA_SAMPLE,EFFECTIVE_DATE,TEMPLATE_DESIGN_AD_STATUS,"
			       + "MAKER,VERIFIER,RECORD_INDICATOR_NT,RECORD_INDICATOR,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION) "+
	               "Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?,GetDate(),GetDate())";
		
		Object[] args = {vObject.getTemplateName(), vObject.getCurrVersionNo(),vObject.getColumnName(),vObject.getColumnId(), vObject.getDataType(),
				vObject.getCharUsed(),vObject.getDataLength(),vObject.getDataScaling(),vObject.getDataIndex(),
				vObject.getGuidelines(),vObject.getMandatoryFlag(),vObject.getDefaultValues(),vObject.getColumnDescription(),
				vObject.getDataSample(),vObject.getEffectiveDate(), vObject.getTemplateDesignStatus(), 
				vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getInternalStatus()};
		
		return getJdbcTemplate().update(query,args);
	}
	public int updateVersionNo(TemplateNameVb vObject){
		String version = vObject.getCurrVersionNo();
		String version2 = version.substring(0, 1);
		float version1;
		DecimalFormat df = new DecimalFormat("0.00");
		df.setMaximumFractionDigits(2);
		if("Major".equalsIgnoreCase(vObject.getVersionType())){
			version1 = Float.parseFloat(version2) +1;
		}else{
			version1 = Float.parseFloat(version)+Float.parseFloat("0.01");
		}
		String query = "Update TEMPLATE_NAMES Set CURR_VERSION_NO='"+version1+"' Where TEMPLATE_NAME = '"+vObject.getTemplateName()+"'";
		Object[] args = {};
		return getJdbcTemplate().update(query,args);
	}
	
	private RowMapper getCurrVersionMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TemplateNameVb templateNameVb = new TemplateNameVb();
				templateNameVb.setTemplateName(rs.getString("TEMPLATE_NAME"));
				if(rs.getString("COLUMN_NAME") != null){
					templateNameVb.setColumnName(rs.getString("COLUMN_NAME"));
				}else{
					templateNameVb.setColumnName("");
				}		
				if(rs.getString("COLUMN_ID") != null){
					templateNameVb.setColumnId(rs.getString("COLUMN_ID"));
				}else{
					templateNameVb.setColumnId("");
				}	
				if(rs.getString("DATA_TYPE") != null){
					templateNameVb.setDataType(rs.getString("DATA_TYPE"));
				}else{
					templateNameVb.setDataType("");
				}	
				if(rs.getString("CHAR_USED") != null){
					templateNameVb.setCharUsed(rs.getString("CHAR_USED"));
				}else{
					templateNameVb.setCharUsed("");
				}	
				if(rs.getString("DATA_LENGTH") != null){
					templateNameVb.setDataLength(rs.getString("DATA_LENGTH"));
				}else{
					templateNameVb.setDataLength("");
				}	
				if(rs.getString("DATA_SCALING") != null){
					templateNameVb.setDataScaling(rs.getString("DATA_SCALING"));
				}else{
					templateNameVb.setDataScaling("");
				}	
				if(rs.getString("DATA_INDEX") != null){
					templateNameVb.setDataIndex(rs.getString("DATA_INDEX"));
				}else{
					templateNameVb.setDataIndex("");
				}	
				if(rs.getString("GUIDELINES") != null){
					templateNameVb.setGuidelines(rs.getString("GUIDELINES"));
				}else{
					templateNameVb.setGuidelines("");
				}	
				templateNameVb.setMandatoryFlag(rs.getInt("MANDATORY_FLAG"));
				if(rs.getString("DEFAULT_VALUES") != null){
					templateNameVb.setDefaultValues(rs.getString("DEFAULT_VALUES"));
				}else{
					templateNameVb.setDefaultValues("");
				}	
				if(rs.getString("COLUMN_DESCRIPTION") != null){
					templateNameVb.setColumnDescription(rs.getString("COLUMN_DESCRIPTION"));
				}else{
					templateNameVb.setColumnDescription("");
				}
				if(rs.getString("DATA_SAMPLE") != null){
					templateNameVb.setDataSample(rs.getString("DATA_SAMPLE"));
				}else{
					templateNameVb.setDataSample("");
				}
				if(rs.getString("EFFECTIVE_DATE") != null){
					templateNameVb.setEffectiveDate(rs.getString("EFFECTIVE_DATE"));
				}else{
					templateNameVb.setEffectiveDate("");
				}
				templateNameVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				
				return templateNameVb;
			}
		};
		return mapper;
	}
	public static String getOwner() {
		return owner;
	}

	public static void setOwner(String owner) {
		TemplateDesignDao.owner = owner;
	}
}