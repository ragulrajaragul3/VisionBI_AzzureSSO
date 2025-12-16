package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.vb.VisionUsersVb;

public class AppraisalStatusReportDao extends AbstractDao<AppraisalStatusReportVb> {
	
	protected RowMapper getQueryResultsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb();
				appraisalStatusReportVb.setCountry(rs.getString("COUNTRY"));
				appraisalStatusReportVb.setLeBook(rs.getString("LE_BOOK"));
				appraisalStatusReportVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				appraisalStatusReportVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				appraisalStatusReportVb.setKpiVersionDescription(rs.getString("KPI_DESC"));
				appraisalStatusReportVb.setValidityStart(rs.getString("START_DATE"));
				appraisalStatusReportVb.setValidityEnd(rs.getString("END_DATE"));
				appraisalStatusReportVb.setStaffId(rs.getString("STAFF_ID"));
				appraisalStatusReportVb.setStaffIdName(rs.getString("STAFF_NAME"));
				appraisalStatusReportVb.setDoj(rs.getString("DOJ"));
				appraisalStatusReportVb.setDesignation(rs.getString("DESIGNATION"));
				appraisalStatusReportVb.setVisionOuc(rs.getString("VISION_OUC"));
				appraisalStatusReportVb.setVisionOucDesc(rs.getString("VISION_OUC_DESC"));
				appraisalStatusReportVb.setAppraisalStatusNt(rs.getInt("PROCESS_STATUS_NT"));
				appraisalStatusReportVb.setAppraisalStatus(rs.getInt("PROCESS_STATUS"));
				appraisalStatusReportVb.setPendingWith(rs.getString("PENDING_WITH"));
				appraisalStatusReportVb.setFinalScore(rs.getString("FINAL_SCORE"));
				appraisalStatusReportVb.setMaker(rs.getLong("MAKER"));
				//Bulk Review And Close
				if(rs.getInt("PROCESS_STATUS") == 5){
					appraisalStatusReportVb.setRecordIndicator(1);
				}else{
					appraisalStatusReportVb.setRecordIndicator(0);
				}
				return appraisalStatusReportVb;
			}
		};
		return mapper;
	}
	protected RowMapper getWorkFlowViewMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb();
				appraisalStatusReportVb.setSequence(rs.getString("ROUTING_SEQUENCE"));
				appraisalStatusReportVb.setCountry(rs.getString("COUNTRY"));
				appraisalStatusReportVb.setLeBook(rs.getString("LE_BOOK"));
				appraisalStatusReportVb.setStaffId(rs.getString("STAFF_ID"));
				appraisalStatusReportVb.setStaffIdName(rs.getString("STAFF_NAME"));
				appraisalStatusReportVb.setDoj(rs.getString("DOJ"));
				appraisalStatusReportVb.setDesignation(rs.getString("DESIGNATION"));
				appraisalStatusReportVb.setAppraiserId(rs.getString("APPRAISER_STAFF_ID"));
				appraisalStatusReportVb.setAppraiserName(rs.getString("APPRAISER_NAME"));
				appraisalStatusReportVb.setAppraiserDOJ(rs.getString("APPRAISER_DOJ"));
				appraisalStatusReportVb.setAppraiserDesignation(rs.getString("APPRAISER_DESIGNATION"));
				appraisalStatusReportVb.setDefinitionId(rs.getString("DEFINITION_ID"));
				appraisalStatusReportVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				appraisalStatusReportVb.setCompletionDate(rs.getString("COMPLETION_DATE"));
				appraisalStatusReportVb.setWorkFlowStatusNt(rs.getInt("ASSESSTMENT_STATUS_NT"));
				appraisalStatusReportVb.setWorkFlowStatus(rs.getInt("ASSESSTMENT_STATUS"));
				appraisalStatusReportVb.setFinalScore(rs.getString("FINAL_SCORE"));
				
				return appraisalStatusReportVb;
			}
		};
		return mapper;
	}
	protected RowMapper getRecommendationViewMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb();
				appraisalStatusReportVb.setFinalScore(rs.getString("FINAL_SCORE"));
				appraisalStatusReportVb.setFeedBack(rs.getString("FEEDBACK"));
				appraisalStatusReportVb.setActionPlan(rs.getString("ACTION_PLAN"));
				appraisalStatusReportVb.setTrainingNeeds(rs.getString("TRAINING_NEEDS"));
				appraisalStatusReportVb.setComments(rs.getString("COMMENTS"));
				appraisalStatusReportVb.setAppraiseeComments(rs.getString("APPRAISEE_COMMENTS"));
				return appraisalStatusReportVb;
			}
		};
		return mapper;
	}
	protected RowMapper getRatingViewMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb();
				appraisalStatusReportVb.setSequence(rs.getString("DEF_SEQUENCE"));
				appraisalStatusReportVb.setKpiId(rs.getString("KPI_ID"));
				appraisalStatusReportVb.setKpiIdDescription(rs.getString("KPI_DESCRIPTION"));
				appraisalStatusReportVb.setWeigtage(rs.getString("WEIGHTAGE"));
				appraisalStatusReportVb.setTarget(rs.getString("TARGET"));
				appraisalStatusReportVb.setDisplayTarget(rs.getString("DISPLAY_TARGET"));
				appraisalStatusReportVb.setActual(rs.getString("VALUE"));
				appraisalStatusReportVb.setActualPercent(rs.getString("COMPUTED_VALUE"));
				appraisalStatusReportVb.setActualWeightage(rs.getString("COMPUTED_WEIGHTAGE"));
				appraisalStatusReportVb.setAchivements(rs.getString("ACHIEVEMENTS"));
				appraisalStatusReportVb.setRemarks(rs.getString("REMARKS"));
				appraisalStatusReportVb.setSelfAppraisal(rs.getString("SELF_APP_COMMENTS"));
				appraisalStatusReportVb.setCategoryNt(rs.getInt("CATEGORY_NT"));
				appraisalStatusReportVb.setCategory(rs.getInt("CATEGORY"));
				appraisalStatusReportVb.setSubCategoryNt(rs.getInt("SUB_CATEGORY_NT"));
				appraisalStatusReportVb.setSubCategory(rs.getInt("SUB_CATEGORY"));
				return appraisalStatusReportVb;
			}
		};
		return mapper;
	}
	protected RowMapper getVersionDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SelfAppraisalReviewVb selfAppraisalReviewVb = new SelfAppraisalReviewVb();
				selfAppraisalReviewVb.setVersionId(rs.getString("KPI_VERSION_ID"));
				selfAppraisalReviewVb.setVersionName(rs.getString("DESCRIPTION"));
				selfAppraisalReviewVb.setPeriodStart(rs.getString("START_DATE"));
				selfAppraisalReviewVb.setPeriodEnd(rs.getString("END_DATE"));
				return selfAppraisalReviewVb;
			}
		};
		return mapper;
	}	
	public List<SelfAppraisalReviewVb> getKpiVersionDescription(String versionId, VisionUsersVb visionUsersVb)
	{
		List<SelfAppraisalReviewVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strBufApprove = new String("Select KPI_VERSION_ID,DESCRIPTION,Format(START_DATE,'dd-MM-yyyy') START_DATE,Format(END_DATE,'dd-MM-yyyy') END_DATE "+
										"FROM KPI_VERSIONS WHERE KPI_VERSION_ID=? AND COUNTRY = ? AND LE_BOOK = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = versionId;
		objParams[1] = visionUsersVb.getStfcountry();
		objParams[2] = visionUsersVb.getStfleBook();
		
		try
		{
			collTemp = getJdbcTemplate().query(strBufApprove, objParams, getVersionDescMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove.toString()));
			return null;
		}
	}
	public List<AppraisalStatusReportVb> getQueryResultForWorkFlow(AppraisalStatusReportVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove  = new StringBuffer("Select A.ROUTING_SEQUENCE, A.COUNTRY, A.LE_BOOK, A.STAFF_ID, STF.STAFF_NAME,Format (STF.DATE_OF_EMPLOYMENT, 'dd-MM-yyyy') DOJ, "+
		" (Select ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_SUB_TAB = STF.ROLE_CODE "+
        " AND ALPHA_TAB = STF.ROLE_CODE_AT) DESIGNATION,A.APPRAISER_STAFF_ID,(Select STAFF_NAME FROM STAFF_ID "+
        " WHERE STAFF_ID = A.APPRAISER_STAFF_ID AND COUNTRY = A.COUNTRY AND LE_BOOK = A.LE_BOOK) APPRAISER_NAME," +
        " (Select Format(DATE_OF_EMPLOYMENT,'dd-MM-yyyy') "+
        " FROM STAFF_ID WHERE STAFF_ID = A.APPRAISER_STAFF_ID AND COUNTRY = A.COUNTRY AND LE_BOOK = A.LE_BOOK) APPRAISER_DOJ, "+
		" (Select ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = STF.ROLE_CODE_AT AND ALPHA_SUB_TAB IN (Select ROLE_CODE "+
		" FROM STAFF_ID WHERE STAFF_ID = A.APPRAISER_STAFF_ID AND COUNTRY = A.COUNTRY AND LE_BOOK = A.LE_BOOK)) APPRAISER_DESIGNATION," +
		" A.DEFINITION_ID,A.KPI_VERSION_ID,Format(A.COMPLETION_DATE,'dd-MM-yyyy') COMPLETION_DATE, "+   
		" A.ASSESSTMENT_STATUS_NT, A.ASSESSTMENT_STATUS, RTRIM(LTRIM(format(C.FINAL_SCORE,'N2'))) FINAL_SCORE "+
		" FROM KPI_ROUTING A LEFT OUTER JOIN KPI_APPRAISER_RESULTS C ON A.COUNTRY = C.COUNTRY AND A.LE_BOOK = C.LE_BOOK AND A.APPRAISER_STAFF_ID=C.APPRAISER_STAFF_ID "+ 
		" AND  A.DEFINITION_ID = C.DEFINITION_ID AND A.KPI_VERSION_ID = C.KPI_VERSION_ID AND A.STAFF_ID = C.STAFF_ID,STAFF_ID STF WHERE STF.STAFF_ID = A.STAFF_ID AND STF.COUNTRY = A.COUNTRY"+ 
		" AND STF.LE_BOOK = A.LE_BOOK AND A.ROUTING_STATUS=0");
		try{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				strBufApprove.append(" AND A.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strBufApprove.append(" AND A.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId()))
			{
				params.addElement(dObj.getStaffId());
				strBufApprove.append(" AND A.STAFF_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getDefinitionId()))
			{
				params.addElement(dObj.getDefinitionId());
				strBufApprove.append(" AND A.DEFINITION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId()))
			{
				params.addElement(dObj.getKpiVersionId());
				strBufApprove.append(" AND A.KPI_VERSION_ID = ? ");
			}
			String orderBy = " Order By ROUTING_SEQUENCE";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getWorkFlowViewMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public void getQueryResultForScore(AppraisalStatusReportVb dObj){
		setServiceDefaults();
		StringBuilder strQueryAppr = new StringBuilder("select RTRIM(LTRIM(format(C.FINAL_SCORE,'N2'))) FINAL_SCORE, " +
				"RTRIM(LTRIM(format(C.OVERALL_SCORE,'N2'))) OVERALL_SCORE, RTRIM(LTRIM(format(C.DISCIPLINARY_SCORE,'N2'))) DISCIPLINARY_SCORE," +
				"RTRIM(LTRIM(format(C.COMMENDATION_SCORE,'N2'))) COMMENDATION_SCORE  FROM "+ 
				"KPI_PROCESS_RESULTS C WHERE C.COUNTRY = ? AND C.LE_BOOK = ? AND C.DEFINITION_ID = ? "+
				"AND C.KPI_VERSION_ID = ? AND C.STAFF_ID= ? ");

		try{
			ResultSetExtractor mapper = new ResultSetExtractor() {
				public Object extractData(ResultSet rs) throws SQLException {
					while(rs.next()){
						AppraisalStatusReportVb dObj = new  AppraisalStatusReportVb();
						dObj.setTotalScore(rs.getString("FINAL_SCORE"));
						dObj.setOverAllScore(rs.getString("OVERALL_SCORE"));
						dObj.setDisciplinaryScore(rs.getString("DISCIPLINARY_SCORE"));
						dObj.setCommendationScore(rs.getString("COMMENDATION_SCORE"));
						return dObj;
					}
					return null;
				}
			};
			Object[] args = {dObj.getCountry(),dObj.getLeBook(),dObj.getDefinitionId(),dObj.getKpiVersionId(),dObj.getStaffId()};
			AppraisalStatusReportVb vObject = (AppraisalStatusReportVb) getJdbcTemplate().query(strQueryAppr.toString(), args, mapper);
			if(vObject != null){
				dObj.setTotalScore(vObject.getTotalScore());
				dObj.setOverAllScore(vObject.getOverAllScore());
				dObj.setDisciplinaryScore(vObject.getDisciplinaryScore());
				dObj.setCommendationScore(vObject.getCommendationScore());
			}
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
		}
	}
	public List<AppraisalStatusReportVb> getQueryResults(AppraisalStatusReportVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove  = new StringBuffer("Select A.COUNTRY, A.LE_BOOK,A.DEFINITION_ID,A.KPI_VERSION_ID,"+ 
			  " D.DESCRIPTION  KPI_DESC,Format(D.START_DATE,'dd-MM-yyyy') START_DATE, Format(D.END_DATE,'dd-MM-yyyy') END_DATE,"+
			  " A.STAFF_ID,STF.STAFF_NAME, Format(STF.DATE_OF_EMPLOYMENT,'dd-MM-yyyy') DOJ,"+
			  " (Select ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB "+
			  " WHERE ALPHA_SUB_TAB=STF.ROLE_CODE AND ALPHA_TAB=STF.ROLE_CODE_AT) DESIGNATION,"+ 
			  " A.VISION_OUC,(Select OUC_DESCRIPTION FROM OUC_CODES WHERE VISION_OUC=A.VISION_OUC) VISION_OUC_DESC,"+ 
			  " A.PROCESS_STATUS_NT,A.PROCESS_STATUS,"+
			  " (Select COUNT(APPRAISER_STAFF_ID) FROM KPI_ROUTING WHERE COUNTRY=A.COUNTRY AND LE_BOOK=A.LE_BOOK"+ 
			  " AND KPI_VERSION_ID=A.KPI_VERSION_ID AND DEFINITION_ID=A.DEFINITION_ID AND STAFF_ID=A.STAFF_ID "+
			  " AND ASSESSTMENT_STATUS in (1,2,4,5) "+
			  " and ROUTING_STATUS=0 AND PARENT_SEQUENCE IS NULL) PENDING_WITH,"+
			  " RTRIM(LTRIM(format(C.FINAL_SCORE,'N2'))) FINAL_SCORE, "+
			  " A.MAKER FROM KPI_PROCESS_DEF A left outer join KPI_PROCESS_RESULTS C on"+
			  " A.COUNTRY=C.COUNTRY AND A.LE_BOOK=C.LE_BOOK AND A.DEFINITION_ID=C.DEFINITION_ID"+
			  " AND A.KPI_VERSION_ID=C.KPI_VERSION_ID AND A.STAFF_ID=C.STAFF_ID"+
			  " left outer join KPI_VERSIONS D on A.KPI_VERSION_ID = D.KPI_VERSION_ID"+ 
			  " AND  A.COUNTRY = D.COUNTRY AND A.LE_BOOK = D.LE_BOOK, STAFF_ID STF"+
			  " WHERE STF.COUNTRY=A.COUNTRY AND STF.LE_BOOK=A.LE_BOOK AND STF.STAFF_ID=A.STAFF_ID");
		
		try{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				strBufApprove.append(" AND A.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strBufApprove.append(" AND A.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement(dObj.getVisionOuc());
				strBufApprove.append(" AND A.VISION_OUC = ? ");
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId()))
			{
				params.addElement(dObj.getKpiVersionId());
				strBufApprove.append(" AND A.KPI_VERSION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId()))
			{
				params.addElement(dObj.getStaffId());
				strBufApprove.append(" AND A.STAFF_ID = ? ");
			}
			if (dObj.getAppraisalStatus() != -1)
			{
				params.addElement(dObj.getAppraisalStatus());
				strBufApprove.append(" AND A.PROCESS_STATUS=? ");
			}
			String orderBy = " Order By STAFF_ID";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getQueryResultsMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	public List<AppraisalStatusReportVb> getQueryResultForRecommendation(AppraisalStatusReportVb dObj){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("select RTRIM(LTRIM(format(C.FINAL_SCORE,'N2'))) FINAL_SCORE, C.FEEDBACK, C.ACTION_PLAN," +
										"C.COMMENTS,C.TRAINING_NEEDS,C.APPRAISEE_COMMENTS  FROM KPI_Appraiser_RESULTS C ");

		try{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				strBufApprove.append("WHERE C.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				strBufApprove.append("AND C.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getDefinitionId())){
				params.addElement(dObj.getDefinitionId());
				strBufApprove.append("AND C.DEFINITION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId())){
				params.addElement(dObj.getKpiVersionId());
				strBufApprove.append("AND C.KPI_VERSION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				strBufApprove.append("AND C.STAFF_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getAppraiserId())){
				params.addElement(dObj.getAppraiserId());
				strBufApprove.append("AND C.APPRAISER_STAFF_ID = ? ");
			}
		String orderBy = " ORDER BY FINAL_SCORE";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getRecommendationViewMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			return null;
		}
	}
	public int getCountOfCompletedRecords(AppraisalStatusReportVb dObj) // Build Controls Details
	{
		final int intKeyFieldsCount = 5;
		String query = new String("Select COUNT(1) FROM KPI_ROUTING WHERE ASSESSTMENT_STATUS !=3 AND COUNTRY=? AND LE_BOOK=? "+ 
						" AND STAFF_ID=? AND KPI_VERSION_ID=? AND DEFINITION_ID=? and ROUTING_STATUS=0 AND PARENT_SEQUENCE IS NULL "); 
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = dObj.getCountry(); 
		params[1] = dObj.getLeBook();
		params[2] = dObj.getStaffId();
		params[3] = dObj.getKpiVersionId();
		params[4] = dObj.getDefinitionId();
		try
		{
			return getJdbcTemplate().queryForInt(query,params);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return 0;
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode reviewAndClose(AppraisalStatusReportVb vObject) throws RuntimeCustomException {
		return doReviewAndClose(vObject);
	}	
	private ExceptionCode doReviewAndClose(AppraisalStatusReportVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = "Review & Close";
		strApproveOperation ="Review & Close";
		setServiceDefaults();
		try {
			vObject.setVerifier(getIntCurrentUserId());
			retVal = doUpdateReviewProcess(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			retVal = doUpdateProcessResult(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.SUCCESSFUL_OPERATION);
			return exceptionCode;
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode bulkReviewAndClose(List<AppraisalStatusReportVb> vObjects)throws RuntimeCustomException {
		strErrorDesc  = "";
		strCurrentOperation = "Review & Close";
		strApproveOperation ="Review & Close";
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		try {
			boolean foundFlag = false;
			for(AppraisalStatusReportVb object : vObjects){
				if (object.getRecordIndicator() > 0 && object.isChecked()){
					foundFlag = true;
					strErrorDesc = frameErrorMessage(object, strCurrentOperation);
					exceptionCode = doReviewAndClose(object);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(serviceDesc+" - Review & Close - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(serviceDesc+" - Review & Close - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						break;
					}
				}
			}
			if (foundFlag == false){
				logger.error("No Records To Review & Close");
				exceptionCode = getResultObject(Constants.NO_RECORDS_TO_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// When it has come out of the loop, check whether it has exited successfully or with error
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				logger.error("Error in Bulk Review & Close. "+exceptionCode.getErrorMsg());
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Bulk Review & Close.",ex);
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private int doUpdateReviewProcess(AppraisalStatusReportVb vObject){
		String query = "UPDATE KPI_PROCESS_DEF SET PROCESS_STATUS=6, VERIFIER=?, DATE_LAST_MODIFIED = GetDate() WHERE COUNTRY=? AND LE_BOOK=? AND STAFF_ID=? "+
					   "AND KPI_VERSION_ID=? AND DEFINITION_ID=?";
		Object args[] = {vObject.getVerifier(), vObject.getCountry(), vObject.getLeBook(),vObject.getStaffId(), 
						 vObject.getKpiVersionId(), vObject.getDefinitionId()};
		return getJdbcTemplate().update(query,args);
	}
	private int doUpdateProcessResult(AppraisalStatusReportVb vObject){
		String query = "UPDATE KPI_PROCESS_RESULTS SET FINAL_SCORE = (isnull(KPR.OVERALL_SCORE, 0) + isnull(KPR.COMMENDATION_SCORE, 0) - isnull(KPR.DISCIPLINARY_SCORE, 0)),"+ 
			" COMMENDATION_SCORE = (SELECT sum(SAL.SCORE) AS expr FROM STAFF_APPRAISAL_LETTERS  AS SAL, KPI_VERSIONS  AS KPV"+
			" WHERE SAL.TYPE = 'C' AND SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY = KPR.COUNTRY AND SAL.LE_BOOK = KPR.LE_BOOK AND "+
			" KPV.COUNTRY = KPR.COUNTRY AND KPV.LE_BOOK = KPR.LE_BOOK AND KPV.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE), "+
			" DISCIPLINARY_SCORE = (SELECT sum(SAL.SCORE) AS expr FROM STAFF_APPRAISAL_LETTERS  AS SAL, KPI_VERSIONS  AS KPV"+
			" WHERE SAL.TYPE = 'D' AND SAL.STAFF_ID = KPR.STAFF_ID AND SAL.COUNTRY = KPR.COUNTRY AND SAL.LE_BOOK = KPR.LE_BOOK AND KPV.COUNTRY = KPR.COUNTRY AND "+
			" KPV.LE_BOOK = KPR.LE_BOOK AND KPV.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND SAL.ISSUE_DATE BETWEEN KPV.START_DATE AND KPV.END_DATE), "+
			" OVERALL_SCORE = (SELECT sum(KAR.FINAL_SCORE * isnull(KRT.APPRAISER_WEIGHTAGE, 100)) / sum(isnull(KRT.APPRAISER_WEIGHTAGE, 100)) AS FINAL_SCORE"+
			" FROM KPI_APPRAISER_RESULTS  AS KAR, KPI_ROUTING  AS KRT WHERE KAR.COUNTRY = KRT.COUNTRY AND KAR.LE_BOOK = KRT.LE_BOOK AND KAR.KPI_VERSION_ID = KRT.KPI_VERSION_ID AND "+
			" KAR.DEFINITION_ID = KRT.DEFINITION_ID AND KAR.STAFF_ID = KRT.STAFF_ID AND KAR.APPRAISER_STAFF_ID = KRT.APPRAISER_STAFF_ID AND KAR.COUNTRY = KPR.COUNTRY AND "+
			" KAR.LE_BOOK = KPR.LE_BOOK AND KAR.KPI_VERSION_ID = KPR.KPI_VERSION_ID AND KAR.DEFINITION_ID = KPR.DEFINITION_ID AND KAR.STAFF_ID = KPR.STAFF_ID AND "+
			" KRT.ROUTING_STATUS = 0 AND KRT.PARENT_SEQUENCE IS NULL ) FROM KPI_PROCESS_RESULTS  AS KPR WHERE KPR.COUNTRY = ? AND KPR.LE_BOOK = ? AND "+
			" KPR.DEFINITION_ID = ? AND KPR.KPI_VERSION_ID = ? AND KPR.STAFF_ID = ? ";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(), vObject.getDefinitionId(), vObject.getKpiVersionId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	public List<AppraisalStatusReportVb> getQueryResultForRating(AppraisalStatusReportVb dObj, int intStatus){
		
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove  = new StringBuffer("SELECT DISTINCT KPDD.DEF_SEQUENCE, KPDD.KPI_ID, KD.CATEGORY_NT, KD.CATEGORY, KD.SUB_CATEGORY_NT, KD.SUB_CATEGORY, "+
			" (SELECT KPI_DEFINITIONS.DESCRIPTION FROM KPI_DEFINITIONS WHERE KPI_DEFINITIONS.COUNTRY = KPDD.COUNTRY AND "+
			" KPI_DEFINITIONS.LE_BOOK = KPDD.LE_BOOK AND KPI_DEFINITIONS.KPI_ID = KPDD.KPI_ID) AS KPI_DESCRIPTION, "+
			" RTRIM(LTRIM(FORMAT(KPDD.WEIGHTAGE, 'N2'))) AS WEIGHTAGE, RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2'))) AS TARGET, "+
			" CASE WHEN KD.KPI_TYPE = 'QT' AND KD.BUDGET_QUERY IS NOT NULL THEN RTRIM(LTRIM(FORMAT(KPBR.BUDGET_VALUE, 'N2')))"+
			" WHEN KD.KPI_TYPE = 'QT' AND KD.RATING_TEMPLATE_ID IS NULL THEN RTRIM(LTRIM(FORMAT(KPDD.TARGET, 'N2'))) ELSE "+
			" (SELECT ISNULL(CAST(min(KRD.VALUE) AS nvarchar(max)), '') + ' - ' + ISNULL(CAST(max(KRD.VALUE) AS nvarchar(max)), '') AS expr"+
			" FROM KPI_RT_DETAILS  AS KRD WHERE KRD.RATING_TEMPLATE_ID = KD.RATING_TEMPLATE_ID ) END AS DISPLAY_TARGET, "+
			" RTRIM(LTRIM(FORMAT(KPRD.VALUE, 'N2'))) AS VALUE, RTRIM(LTRIM(FORMAT(KPRD.COMPUTED_VALUE, 'N2'))) AS COMPUTED_VALUE, "+
			" RTRIM(LTRIM(FORMAT(KPRD.COMPUTED_WEIGHTAGE, 'N2'))) AS COMPUTED_WEIGHTAGE, KPRD.ACHIEVEMENTS, KPRD.REMARKS, KPRD.SELF_APP_COMMENTS"+
			" FROM KPI_DEFINITIONS  AS KD, KPI_PROCESS_DET  AS KPDD, KPI_ROUTING  AS KR, KPI_ROUTING_DET  AS KRD LEFT OUTER JOIN KPI_PROCESS_RESULTS_DET  AS KPRD "+
			" ON KRD.COUNTRY = KPRD.COUNTRY AND KRD.LE_BOOK = KPRD.LE_BOOK AND KRD.DEFINITION_ID = KPRD.DEFINITION_ID AND KRD.KPI_VERSION_ID = KPRD.KPI_VERSION_ID AND "+
			" KRD.STAFF_ID = KPRD.STAFF_ID AND KRD.KPI_ID = KPRD.KPI_ID AND KRD.APPRAISER_STAFF_ID = KPRD.APPRAISER_STAFF_ID LEFT OUTER JOIN KPI_PROCESS_BUILD_RESULTS  AS KPBR "+
			" ON KRD.COUNTRY = KPBR.COUNTRY AND KRD.LE_BOOK = KPBR.LE_BOOK AND KRD.DEFINITION_ID = KPBR.DEFINITION_ID AND KRD.KPI_VERSION_ID = KPBR.KPI_VERSION_ID AND "+
			" KRD.STAFF_ID = KPBR.STAFF_ID AND KRD.KPI_ID = KPBR.KPI_ID, KPI_PROCESS_DEF  AS KPD"+
			" WHERE KPDD.KPI_VERSION_ID = KRD.KPI_VERSION_ID AND KPDD.STAFF_ID = KRD.STAFF_ID AND KPDD.KPI_ID = KRD.KPI_ID AND "+
			" KR.COUNTRY = KRD.COUNTRY AND KR.LE_BOOK = KRD.LE_BOOK AND KR.DEFINITION_ID = KRD.DEFINITION_ID AND KR.KPI_VERSION_ID = KRD.KPI_VERSION_ID AND "+
			" KR.STAFF_ID = KRD.STAFF_ID AND KR.APPRAISER_STAFF_ID = KRD.APPRAISER_STAFF_ID AND KPD.COUNTRY = KRD.COUNTRY AND "+
			" KPD.LE_BOOK = KRD.LE_BOOK AND KPD.DEFINITION_ID = KRD.DEFINITION_ID AND KPD.KPI_VERSION_ID = KRD.KPI_VERSION_ID AND "+
			" KPD.STAFF_ID = KRD.STAFF_ID AND KD.KPI_ID = KPDD.KPI_ID AND KD.LE_BOOK = KPDD.LE_BOOK AND KD.COUNTRY = KPDD.COUNTRY AND "+
			" ((KPD.PROCESS_STATUS IN ( 1, 3, 4 ) AND KPDD.KPI_PROCESS_DET_STATUS = 0) OR (KPD.PROCESS_STATUS NOT IN ( 1, 3, 4 ) AND "+
			" KPDD.KPI_PROCESS_DET_STATUS IN (0, 1, 2, 3, 9 ))) AND KPDD.COUNTRY = KRD.COUNTRY AND KPDD.LE_BOOK = KRD.LE_BOOK AND KPDD.DEFINITION_ID = KRD.DEFINITION_ID");
                			
		try{
			if (ValidationUtil.isValid(dObj.getAppraiserId()))
			{
				params.addElement(dObj.getAppraiserId());
				strBufApprove.append(" AND KRD.APPRAISER_STAFF_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				strBufApprove.append(" AND KRD.COUNTRY = ? ");
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				strBufApprove.append(" AND KRD.LE_BOOK = ? ");
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId()))
			{
				params.addElement(dObj.getKpiVersionId());
				strBufApprove.append(" AND KRD.KPI_VERSION_ID = ? ");
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				strBufApprove.append(" AND KRD.STAFF_ID = ? ");
			}
			String orderBy = " Order By CATEGORY,DEF_SEQUENCE";
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, "", orderBy, params, getRatingViewMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			return null;
		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "Performance Appraisal";
		serviceDesc = "Performance Appraisal";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}