package com.vision.dao;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;



import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.BuildSchedulesDetailsVb;
import com.vision.vb.BuildSchedulesVb;

public class BuildSchedulesDao extends AbstractDao<BuildSchedulesVb> {

	private BuildControlsDao buildControlsDao;
	private BuildSchedulesDetailsDao buildSchedulesDetailsDao;
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "BuildSchedules";
		serviceDesc = CommonUtils.getResourceManger().getString("BuildSchedules");
		tableName = "BUILD_SCHEDULES";
		childTableName = "BUILD_SCHEDULES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	
	public long getLastFetchIntervel(){
		String strBufApprove = new String("SELECT DATEDIFF(MINUTE, LAST_FETCH_TIME,GetDate())  Fetch_Intvl  FROM BUILD_CRON_FETCH_DET ");
		try
		{
			return getJdbcTemplate().queryForLong(strBufApprove);
			
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			return 3;
		}
	}
	protected RowMapper getQueryResultsMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BuildSchedulesVb buildSchedulesVb = new BuildSchedulesVb();
				buildSchedulesVb.setBuild(rs.getString("BUILD"));
				buildSchedulesVb.setScheduledDate(rs.getString("SCHEDULED_DATE"));
				buildSchedulesVb.setBuildNumber(rs.getString("BUILD_NUMBER"));
				buildSchedulesVb.setSubmitterId(rs.getInt("SUBMITTER_ID"));
				buildSchedulesVb.setSupportContact(rs.getString("SUPPORT_CONTACT"));
				buildSchedulesVb.setNotify(rs.getString("NOTIFY"));
				buildSchedulesVb.setBuildScheduleStatusAt(rs.getInt("BUILD_SCHEDULE_STATUS_AT"));
				buildSchedulesVb.setBuildScheduleStatus(rs.getString("BUILD_SCHEDULE_STATUS"));
				buildSchedulesVb.setParallelProcsCount(rs.getInt("PARALLEL_PROCS_COUNT"));
				buildSchedulesVb.setRecurringFrequencyAt(rs.getInt("RECURRING_FREQUENCY_AT"));
				buildSchedulesVb.setRecurringFrequency(rs.getString("RECURRING_FREQUENCY"));
				buildSchedulesVb.setStartTime(rs.getString("START_TIME"));
				buildSchedulesVb.setEndTime(rs.getString("END_TIME"));
				buildSchedulesVb.setDuration(rs.getString("Duration"));
				buildSchedulesVb.setCountry(rs.getString("COUNTRY"));
				buildSchedulesVb.setLeBook(rs.getString("LE_BOOK"));
				buildSchedulesVb.setDateCreation(rs.getString("DATE_CREATION"));
				buildSchedulesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return buildSchedulesVb;
			}
		};
		return mapper;
	}
	public List<BuildSchedulesVb> getQueryResults(BuildSchedulesVb dObj, int status)
	{
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();

		StringBuffer strBufApprove = new StringBuffer("Select TAppr.BUILD," +
				"Format(TAppr.SCHEDULED_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULED_DATE, TAppr.BUILD_NUMBER," +
				"TAppr.PARALLEL_PROCS_COUNT, TAppr.NOTIFY, TAppr.SUPPORT_CONTACT," +
				"TAppr.SUBMITTER_ID, Format(TAppr.START_TIME, 'dd-MM-yyyy HH:mm:ss') START_TIME," +
				"Format(TAppr.END_TIME, 'dd-MM-yyyy HH:mm:ss') END_TIME, TAppr.BUILD_SCHEDULE_STATUS_AT," +
				"TAppr.BUILD_SCHEDULE_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION, TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.RECURRING_FREQUENCY_AT, TAppr.RECURRING_FREQUENCY, " +
				" DATEDIFF(hour,start_time, GetDate() )  Duration  " +
				" From BUILD_SCHEDULES TAppr, PROGRAMS TPAppr Where TAppr.BUILD = TPAppr.PROGRAM and TPAppr.PROGRAM_TYPE = 'MAJORBLD'");

		try
		{
			
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
				strBufApprove.append(" AND TAppr.COUNTRY = ?");
			}

			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook().toUpperCase());
				strBufApprove.append(" AND TAppr.LE_BOOK = ?");
			}
			
			if (ValidationUtil.isValid(dObj.getBuild()))
			{
				params.addElement("%"+ dObj.getBuild().toUpperCase() +"%");
				strBufApprove.append(" AND UPPER(TAppr.BUILD) LIKE ?");
			}
			if (ValidationUtil.isValid(dObj.getBuildNumber()))
			{
				params.addElement(dObj.getBuildNumber());
				strBufApprove.append(" AND TAppr.BUILD_NUMBER = ?");
			}
			if (ValidationUtil.isValid(dObj.getBuildScheduleStatus()) && !"-1".equalsIgnoreCase(dObj.getBuildScheduleStatus())){
				params.addElement(dObj.getBuildScheduleStatus());
				strBufApprove.append(" AND TAppr.BUILD_SCHEDULE_STATUS = ?");
			}
			String orderBy = " Order By BUILD, BUILD_NUMBER, SCHEDULED_DATE";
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
	
	public BuildSchedulesVb getQueryResultsForDetails(String buildNumber, String build)
	{
		
		final int intKeyFieldsCount = 2;
		String strBufApprove = new String("Select TAppr.BUILD," +
			"Format(TAppr.SCHEDULED_DATE, 'dd-MM-yyyy HH:mm:ss') SCHEDULED_DATE, TAppr.BUILD_NUMBER," +
			"TAppr.PARALLEL_PROCS_COUNT, TAppr.NOTIFY, TAppr.SUPPORT_CONTACT," +
			"TAppr.SUBMITTER_ID, Format(TAppr.START_TIME, 'dd-MM-yyyy HH:mm:ss') START_TIME," +
			"Format(TAppr.END_TIME, 'dd-MM-yyyy HH:mm:ss') END_TIME, TAppr.BUILD_SCHEDULE_STATUS_AT," +
			"TAppr.BUILD_SCHEDULE_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION, TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.RECURRING_FREQUENCY_AT, TAppr.RECURRING_FREQUENCY, " +
			//" round((decode(BUILD_SCHEDULE_STATUS,'I',GetDate(),end_time) - start_time) * (24 * 60))  Duration " +
			" case when BUILD_SCHEDULE_STATUS  = 'I' then (DATEDIFF(MINUTE,start_time ,GetDate() ))  else (DATEDIFF(MINUTE,start_time,end_time)) end Duration "+
			" From BUILD_SCHEDULES TAppr " +
			"Where TAppr.BUILD_NUMBER = ? AND TAppr.BUILD = ?");

		Object params[] = new Object[intKeyFieldsCount];
		params[0] = buildNumber;//[BUILD_NUMBER]
		params[1] = build;//[BUILD]

		try
		{
			List<BuildSchedulesVb> result = getJdbcTemplate().query(strBufApprove, params, getQueryResultsMapper());
			if(result == null || result.isEmpty()){
				return null;
			}else{
				return result.get(0);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(BuildSchedulesVb buildSchedulesVb) throws RuntimeCustomException{
		ExceptionCode exceptionCode = null;
		buildSchedulesVb.setMaker(intCurrentUserId);
		int recCount = checkBuildForCtryLeBook(buildSchedulesVb.getBuild(),buildSchedulesVb.getCountry(),buildSchedulesVb.getLeBook());
		if(recCount <= 0){
			strErrorDesc = "Cannot run this build["+buildSchedulesVb.getBuild()+"] for Country["+buildSchedulesVb.getCountry()+"] and LE Book["+buildSchedulesVb.getLeBook()+"]";
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(!("P".equalsIgnoreCase(buildSchedulesVb.getBuildScheduleStatus()) || "E".equalsIgnoreCase(buildSchedulesVb.getBuildScheduleStatus()))){
			strErrorDesc = "Build must be in Pending or Error Status. " ;
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode); 
		}
		if("P".equalsIgnoreCase(buildSchedulesVb.getBuildScheduleStatus())){
			long lScheduleDate = getDateTimeInMS(buildSchedulesVb.getScheduledDate(),"dd-MM-yyyy HH:mm:ss");
			long lCurrentDate = getDateTimeInMS(getSystemDate(),"dd/MM/yyyy HH:mm:ss");
			if( (lScheduleDate - lCurrentDate) <  (2*60*1000) ){
				strErrorDesc = "Cannot modify build, scheduled to run in less than 2 minutes.";
				exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		buildSchedulesVb.setBuildScheduleStatus("P");
		retVal = doUpdateAppr(buildSchedulesVb);
	    if(retVal != Constants.SUCCESSFUL_OPERATION){
	    	exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
	    }
	    
	    //Delete ALL Detail records before insert.
	    BuildSchedulesDetailsVb lBuildSchedulesDetailsVb = new BuildSchedulesDetailsVb();
	    lBuildSchedulesDetailsVb.setBuildNumber(buildSchedulesVb.getBuildNumber());
	    exceptionCode = getBuildSchedulesDetailsDao().doDeleteApprRecordForNonTrans(lBuildSchedulesDetailsVb);
	    
	    if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			strErrorDesc = exceptionCode.getErrorMsg();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode); 
		}
	    //Insert the Detail records
	    for (BuildSchedulesDetailsVb vBCObject: buildSchedulesVb.getBuildSchedulesDetails()) {
	    	vBCObject.setBuildNumber(buildSchedulesVb.getBuildNumber());
	    	exceptionCode = getBuildSchedulesDetailsDao().doInsertApprRecordForNonTrans(vBCObject);
	    	if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				throw buildRuntimeCustomException(exceptionCode); 
			}
		}
		
		if(retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(BuildSchedulesVb buildSchedulesVb) throws RuntimeCustomException{
		ExceptionCode exceptionCode = null;
		buildSchedulesVb.setMaker(intCurrentUserId);
		int recCount = checkBuildForCtryLeBook(buildSchedulesVb.getBuild(),buildSchedulesVb.getCountry(),buildSchedulesVb.getLeBook());
		if(recCount <= 0){
			strErrorDesc = "Cannot run this build["+buildSchedulesVb.getBuild()+"] for Country["+buildSchedulesVb.getCountry()+"] and LE Book["+buildSchedulesVb.getLeBook()+"]";
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		Long seq = getBuildControlsDao().getMaxBuildNumber();
		seq++;
		buildSchedulesVb.setBuildNumber(seq+"");
		retVal = doInsertionAppr(buildSchedulesVb);
		
		if(retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		for (BuildSchedulesDetailsVb vBCObject: buildSchedulesVb.getBuildSchedulesDetails()) {
			vBCObject.setBuildNumber(seq+"");
			exceptionCode = getBuildSchedulesDetailsDao().doInsertApprRecordForNonTrans(vBCObject);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				throw buildRuntimeCustomException(exceptionCode); 
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(BuildSchedulesVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		BuildSchedulesVb vObjectlocal = null;
		vObjectlocal = getQueryResultsForDetails(vObject.getBuildNumber(), vObject.getBuild());
		if (vObjectlocal == null){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		long lScheduleDate = getDateTimeInMS(vObjectlocal.getScheduledDate(),"dd-MM-yyyy HH:mm:ss");
		long lCurrentDate = getDateTimeInMS(getSystemDate(),"dd/MM/yyyy HH:mm:ss");
		if( !"E".equalsIgnoreCase(vObjectlocal.getBuildScheduleStatus()) && !"K".equalsIgnoreCase(vObjectlocal.getBuildScheduleStatus())
				&& (lScheduleDate - lCurrentDate) <  (2*60*1000)){
			strErrorDesc = "Cannot delete build, scheduled to run in less than 2 minutes.";
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode); 
		}
		BuildSchedulesDetailsVb lBuildSchedulesDetailsVb = new BuildSchedulesDetailsVb();
		lBuildSchedulesDetailsVb.setBuildNumber(vObject.getBuildNumber());
		
		exceptionCode = getBuildControlsDao().updateBuildControls(lBuildSchedulesDetailsVb);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			throw buildRuntimeCustomException(exceptionCode); 
		}
		ExceptionCode lResultObject = getBuildSchedulesDetailsDao().doDeleteApprRecordForNonTrans(lBuildSchedulesDetailsVb);
		if(lResultObject.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			strErrorDesc = lResultObject.getErrorMsg();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		retVal = doDeleteAppr(vObjectlocal);
		if(retVal != Constants.SUCCESSFUL_OPERATION){
			strErrorDesc = "Unable to delete the record.";
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode reInitiate(List<BuildSchedulesVb> vObjects){
		BuildSchedulesVb vObjectlocal = null;
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Re-Initiate";
		try
		{
			
			for(BuildSchedulesVb vObject : vObjects){
				if(vObject.isChecked()){
					// check to see if the record already exists in the approved table
					vObjectlocal = getQueryResultsForDetails(vObject.getBuildNumber(),vObject.getBuild());

					// If records are there, check for the status and decide what error to return back
					if (vObjectlocal == null){
						exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
						throw buildRuntimeCustomException(exceptionCode);
					}	
					if(!("E".equalsIgnoreCase(vObjectlocal.getBuildScheduleStatus()) || "K".equalsIgnoreCase(vObjectlocal.getBuildScheduleStatus()))){
						strErrorDesc = "You can only Re-Initiate builds with status Errored or Terminated.";
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					//First run the build Control Query
					BuildSchedulesDetailsVb lBuildSchedulesDetailsVb = new BuildSchedulesDetailsVb();
					lBuildSchedulesDetailsVb.setBuildNumber(vObject.getBuildNumber());
					exceptionCode = getBuildControlsDao().updateBuildControls(lBuildSchedulesDetailsVb);
					if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						throw buildRuntimeCustomException(exceptionCode); 
					}
					lBuildSchedulesDetailsVb = new BuildSchedulesDetailsVb();
					lBuildSchedulesDetailsVb.setBuildNumber(vObject.getBuildNumber());
					exceptionCode = getBuildSchedulesDetailsDao().updateStatusOfNonCompletedBuilds(lBuildSchedulesDetailsVb);
					if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						throw buildRuntimeCustomException(exceptionCode); 
					}
					vObjectlocal.setSubmitterId((int)intCurrentUserId);
					vObjectlocal.setBuildScheduleStatus("P");
					retVal = updateBuildSchedulesStatus(vObjectlocal);
					if(retVal != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc = "Unable to reset the record status to 'P'.";
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch(Exception ex){
			strErrorDesc = ex.getMessage().trim();
			ex.printStackTrace();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	private long getDateTimeInMS(String date, String formate){
		DateFormat lFormat = new SimpleDateFormat(formate);
		try {
			Date lDate = lFormat.parse(date);
			return lDate.getTime();
		} catch (Exception e) {
			return System.currentTimeMillis();
		}
	}
	private int checkBuildForCtryLeBook(String buildName,String country,String leBook) // Build Controls Details
	{
		final int intKeyFieldsCount = 3;
		String query = new String("SELECT count(1) FROM BUILD_CONTROLS WHERE BUILD = ? AND COUNTRY = ? AND LE_BOOK = ?"); 
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = buildName; 
		params[1] = country;
		params[2] = leBook; 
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
	public int checkExpandFlagFor(BuildSchedulesVb vObject){
		final int intKeyFieldsCount = 1;
		String query = new String("select count(1) from BUILD_SCHEDULES_DETAILS BSD JOIN BUILD_CONTROLS  BC ON ASSOCIATED_BUILD = BUILD AND " +
				"BC.BUILD_MODULE=BSD.BUILD_MODULE WHERE BSD.BUILD_NUMBER=? AND EXPAND_FLAG = 'Y'"); 
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = vObject.getBuildNumber(); 
		try
		{
			return getJdbcTemplate().queryForInt(query,params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return 0;
		}
	}
	@Override
	protected int doInsertionAppr(BuildSchedulesVb vObject){
		String query = "Insert Into BUILD_SCHEDULES ( BUILD, SCHEDULED_DATE, BUILD_NUMBER, PARALLEL_PROCS_COUNT,"+
						"NOTIFY, SUPPORT_CONTACT, SUBMITTER_ID, START_TIME, END_TIME, BUILD_SCHEDULE_STATUS_AT, "+
						"BUILD_SCHEDULE_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, COUNTRY, LE_BOOK, RECURRING_FREQUENCY_AT,"+
						"RECURRING_FREQUENCY) Values (?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?, ?, ?, "+
						"GetDate(), GetDate(), ?, ?, ?, ?)";
		Object[] args = {vObject.getBuild(), vObject.getScheduledDate(), vObject.getBuildNumber(),
				vObject.getParallelProcsCount(), vObject.getNotify(), vObject.getSupportContact(),
				vObject.getSubmitterId(),vObject.getStartTime(),vObject.getEndTime(),vObject.getBuildScheduleStatusAt(),
				vObject.getBuildScheduleStatus(),vObject.getCountry(),vObject.getLeBook(),vObject.getRecurringFrequencyAt(),
				vObject.getRecurringFrequency()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(BuildSchedulesVb vObject){
		String query = "Update BUILD_SCHEDULES Set SCHEDULED_DATE = CONVERT(datetime, ?, 103),"+
			"PARALLEL_PROCS_COUNT = ?, NOTIFY = ?, SUPPORT_CONTACT = ?, SUBMITTER_ID = ?, START_TIME = NULL,"+
			"END_TIME = NULL, BUILD_SCHEDULE_STATUS = ?, DATE_LAST_MODIFIED = GetDate(), COUNTRY = ?, LE_BOOK = ?,"+
			"RECURRING_FREQUENCY = ? Where BUILD = ? AND BUILD_NUMBER = ?";
		Object[] args = {vObject.getScheduledDate(), vObject.getParallelProcsCount(), vObject.getNotify(), vObject.getSupportContact(),
			vObject.getSubmitterId(), vObject.getBuildScheduleStatus(), vObject.getCountry(), vObject.getLeBook(), 
			vObject.getRecurringFrequency(), vObject.getBuild(), vObject.getBuildNumber()};
		return getJdbcTemplate().update(query,args);
	}
	private int updateBuildSchedulesStatus(BuildSchedulesVb buildSchedulesDetailsVb){
		final int intKeyFieldsCount = 4;
		String query = new String("Update BUILD_SCHEDULES Set SUBMITTER_ID = ?, BUILD_SCHEDULE_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+
				"Where BUILD = ? AND BUILD_NUMBER = ?");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = buildSchedulesDetailsVb.getSubmitterId();
		params[1] = buildSchedulesDetailsVb.getBuildScheduleStatus();
		params[2] = buildSchedulesDetailsVb.getBuild();
		params[3] = buildSchedulesDetailsVb.getBuildNumber();
		try
		{
			return getJdbcTemplate().update(query,params);
		}catch(Exception ex){
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			logger.error(ex.getMessage(), ex);
			return 0;
		}
		
	}
	@Override
	protected int doDeleteAppr(BuildSchedulesVb vObject){
		String query = "Delete From BUILD_SCHEDULES Where BUILD = ? AND BUILD_NUMBER = ?";
		Object[] args = {vObject.getBuild(),vObject.getBuildNumber()};
		return getJdbcTemplate().update(query,args);
	}
	public BuildControlsDao getBuildControlsDao() {
		return buildControlsDao;
	}

	public void setBuildControlsDao(BuildControlsDao buildControlsDao) {
		this.buildControlsDao = buildControlsDao;
	}

	public BuildSchedulesDetailsDao getBuildSchedulesDetailsDao() {
		return buildSchedulesDetailsDao;
	}

	public void setBuildSchedulesDetailsDao(
			BuildSchedulesDetailsDao buildSchedulesDetailsDao) {
		this.buildSchedulesDetailsDao = buildSchedulesDetailsDao;
	}
}