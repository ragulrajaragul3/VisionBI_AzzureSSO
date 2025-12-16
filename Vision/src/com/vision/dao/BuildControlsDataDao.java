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
import com.vision.vb.BuildControlsDataVb;

public class BuildControlsDataDao extends AbstractDao<BuildControlsDataVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BuildControlsDataVb buildControlsDataVb = new BuildControlsDataVb();
				buildControlsDataVb.setYear(rs.getString("YEAR"));
				buildControlsDataVb.setCountry(rs.getString("COUNTRY"));
				buildControlsDataVb.setLeBook(rs.getString("LE_BOOK"));
				buildControlsDataVb.setDataSource(rs.getString("DATA_SOURCE"));
				return buildControlsDataVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				BuildControlsDataVb buildControlsDataVb = new BuildControlsDataVb();
				buildControlsDataVb.setYear(rs.getString("YEAR"));
				buildControlsDataVb.setCountry(rs.getString("COUNTRY"));
				buildControlsDataVb.setLeBook(rs.getString("LE_BOOK"));
				buildControlsDataVb.setDataSourceAt(rs.getInt("DATA_SOURCE_AT"));
				buildControlsDataVb.setDataSource(rs.getString("DATA_SOURCE"));
				buildControlsDataVb.setBuild(rs.getString("BUILD"));
				buildControlsDataVb.setBuildNumber(rs.getString("BUILD_NUMBER"));
				buildControlsDataVb.setRunItAt(rs.getInt("RUN_IT_AT"));
				buildControlsDataVb.setRunIt(rs.getString("RUN_IT"));
				buildControlsDataVb.setLastBuildDate(rs.getString("LAST_BUILD_DATE"));
				buildControlsDataVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				buildControlsDataVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				buildControlsDataVb.setMaker(rs.getInt("MAKER"));
				buildControlsDataVb.setVerifier(rs.getInt("VERIFIER"));
				buildControlsDataVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				buildControlsDataVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				buildControlsDataVb.setDateCreation(rs.getString("DATE_CREATION"));
				return buildControlsDataVb;
			}
		};
		return mapper;
	}

	public List<BuildControlsDataVb> getQueryPopupResults(BuildControlsDataVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.YEAR, TAppr.COUNTRY, " + 
			" TAppr.LE_BOOK, TAppr.DATA_SOURCE" + 
			" From BUILD_CONTROLS_DATA TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From BUILD_CONTROLS_DATA_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.BUILD = TPend.BUILD " + 
			"And TAppr.BUILD_NUMBER = TPend.BUILD_NUMBER)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.YEAR, TPend.COUNTRY, " + 
			" TPend.LE_BOOK, TPend.DATA_SOURCE" + 
			" From BUILD_CONTROLS_DATA_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("UPPER(TAppr.DATA_SOURCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DATA_SOURCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBuild()))
			{
				params.addElement("%" + dObj.getBuild().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BUILD) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BUILD) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBuildNumber()))
			{
				params.addElement(dObj.getBuildNumber());
				CommonUtils.addToQuery("TAppr.BUILD_NUMBER = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUILD_NUMBER = ?", strBufPending);
			}
/*			if (ValidationUtil.isValid(dObj.getRunIt()))
			{
				params.addElement("%" + dObj.getRunIt().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RUN_IT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RUN_IT) like ?", strBufPending);
			}*/
			if (ValidationUtil.isValid(dObj.getLastBuildDate()))
			{
				params.addElement(dObj.getLastBuildDate());
				CommonUtils.addToQuery("TAppr.LAST_BUILD_DATE = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.LAST_BUILD_DATE = CONVERT(datetime, ?, 103) ", strBufPending);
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

		String orderBy = " Order By YEAR, COUNTRY, LE_BOOK, DATA_SOURCE";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<BuildControlsDataVb> getQueryResults(BuildControlsDataVb dObj, int intStatus){
		setServiceDefaults();
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.YEAR,TAppr.COUNTRY, " + 
			"TAppr.LE_BOOK,TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.BUILD,TAppr.BUILD_NUMBER, " +
			"TAppr.RUN_IT_AT,TAppr.RUN_IT," +
			"Format(TAppr.LAST_BUILD_DATE, 'dd-MM-yyyy HH:mm:ss') LAST_BUILD_DATE, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From BUILD_CONTROLS_DATA TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From BUILD_CONTROLS_DATA_PEND TPend Where " + 
			"TAppr.YEAR = TPend.YEAR " + 
			"And TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK " + 
			"And TAppr.DATA_SOURCE = TPend.DATA_SOURCE " + 
			"And TAppr.BUILD = TPend.BUILD " + 
			"And TAppr.BUILD_NUMBER = TPend.BUILD_NUMBER) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.YEAR,TPend.COUNTRY, " + 
			"TPend.LE_BOOK,TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.BUILD,TPend.BUILD_NUMBER, " + 
			"TPend.RUN_IT_AT,TPend.RUN_IT," +
			"Format(TPend.LAST_BUILD_DATE, 'dd-MM-yyyy HH:mm:ss') LAST_BUILD_DATE, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From BUILD_CONTROLS_DATA_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getYear()))
			{
				params.addElement(dObj.getYear());
				CommonUtils.addToQuery("TAppr.YEAR = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.YEAR = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.COUNTRY) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.COUNTRY) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LE_BOOK) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LE_BOOK) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDataSource()) && !"-1".equalsIgnoreCase(dObj.getDataSource()))
			{
				params.addElement(dObj.getDataSource());
				CommonUtils.addToQuery("UPPER(TAppr.DATA_SOURCE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DATA_SOURCE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBuild()))
			{
				params.addElement("%" + dObj.getBuild().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.BUILD) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BUILD) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBuildNumber()))
			{
				params.addElement(dObj.getBuildNumber());
				CommonUtils.addToQuery("TAppr.BUILD_NUMBER = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUILD_NUMBER = ?", strBufPending);
			}
/*			if (ValidationUtil.isValid(dObj.getRunIt()))
			{
				params.addElement("%" + dObj.getRunIt().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.RUN_IT) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RUN_IT) like ?", strBufPending);
			}
*/			if (ValidationUtil.isValid(dObj.getLastBuildDate()))
			{
				params.addElement(dObj.getLastBuildDate());
				CommonUtils.addToQuery("TAppr.LAST_BUILD_DATE = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.LAST_BUILD_DATE = CONVERT(datetime, ?, 103) ", strBufPending);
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

			String orderBy = " Order By COUNTRY, LE_BOOK, YEAR, DATA_SOURCE, BUILD, BUILD_NUMBER";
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

	public List<BuildControlsDataVb> getQueryResultsForReview(BuildControlsDataVb dObj, int intStatus){

		List<BuildControlsDataVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.YEAR,TAppr.COUNTRY, " + 
			"TAppr.LE_BOOK,TAppr.DATA_SOURCE_AT,TAppr.DATA_SOURCE,TAppr.BUILD,TAppr.BUILD_NUMBER, " + 
			"TAppr.RUN_IT_AT,TAppr.RUN_IT," +
			"Format(TAppr.LAST_BUILD_DATE, 'dd-MM-yyyy HH:mm:ss') LAST_BUILD_DATE, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From BUILD_CONTROLS_DATA TAppr " + 
			"Where TAppr.YEAR = ?  And TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.DATA_SOURCE = ?  And TAppr.BUILD = ?  And TAppr.BUILD_NUMBER = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.YEAR,TPend.COUNTRY, " + 
			"TPend.LE_BOOK,TPend.DATA_SOURCE_AT,TPend.DATA_SOURCE,TPend.BUILD,TPend.BUILD_NUMBER, " + 
			"TPend.RUN_IT_AT,TPend.RUN_IT," +
			"Format(TPend.LAST_BUILD_DATE, 'dd-MM-yyyy HH:mm:ss') LAST_BUILD_DATE, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER, " + 
			"TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From BUILD_CONTROLS_DATA_PEND TPend " + 
			"Where TPend.YEAR = ?  And TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.DATA_SOURCE = ?  And TPend.BUILD = ?  And TPend.BUILD_NUMBER = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new Integer(dObj.getYear());	//[YEAR]
		objParams[1] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[2] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[3] = new String(dObj.getDataSource());	//[DATA_SOURCE]
		objParams[4] = new String(dObj.getBuild());	//[BUILD]
		objParams[5] = new Integer(dObj.getBuildNumber());	//[BUILD_NUMBER]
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
	@Override
	protected List<BuildControlsDataVb> selectApprovedRecord(BuildControlsDataVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<BuildControlsDataVb> doSelectPendingRecord(BuildControlsDataVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "BuildControlsData";
		serviceDesc = CommonUtils.getResourceManger().getString("buildControlsData");
		tableName = "BUILD_CONTROLS_DATA";
		childTableName = "BUILD_CONTROLS_DATA";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}



	@Override
	protected int doInsertionPendWithDc(BuildControlsDataVb vObject){
		String query = "Insert Into BUILD_CONTROLS_DATA_PEND( " + 
		"YEAR, COUNTRY, LE_BOOK, DATA_SOURCE_AT, DATA_SOURCE, BUILD, BUILD_NUMBER, RUN_IT_AT , RUN_IT,"+
			"LAST_BUILD_DATE, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getYear(), vObject.getCountry(), vObject.getLeBook(), 
			 vObject.getDataSourceAt(), vObject.getDataSource(), vObject.getBuild(), vObject.getBuildNumber(), 
			 vObject.getRunItAt(), vObject.getRunIt(), vObject.getLastBuildDate(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(BuildControlsDataVb vObject){
		String query = "Update BUILD_CONTROLS_DATA Set " + 
		"DATA_SOURCE_AT = ?, " +
		"RUN_IT_AT = ?, RUN_IT = ?, " +
		"LAST_BUILD_DATE = CONVERT(datetime, ?, 103), " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And DATA_SOURCE = ? " +
		" And BUILD = ? " +
		" And BUILD_NUMBER = ? ";

		Object args[] = {vObject.getDataSourceAt(), 
		vObject.getRunItAt(), vObject.getRunIt(),
		vObject.getLastBuildDate(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getDataSource(), 
		vObject.getBuild(), 
		vObject.getBuildNumber()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(BuildControlsDataVb vObject){
		String query = "Update BUILD_CONTROLS_DATA_PEND Set " + 
		"DATA_SOURCE_AT = ?, " +
		"RUN_IT_AT = ?, RUN_IT = ?, " +
		"LAST_BUILD_DATE = CONVERT(datetime, ?, 103), " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where YEAR = ? " +
		" And COUNTRY = ? " +
		" And LE_BOOK = ? " +
		" And DATA_SOURCE = ? " +
		" And BUILD = ? " +
		" And BUILD_NUMBER = ? ";

		Object args[] = {vObject.getDataSourceAt(), 
		vObject.getRunItAt(), vObject.getRunIt(), 
		vObject.getLastBuildDate(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getYear(), 
		vObject.getCountry(), 
		vObject.getLeBook(), 
		vObject.getDataSource(), 
		vObject.getBuild(), 
		vObject.getBuildNumber()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(BuildControlsDataVb vObject){
		String query = "Delete From BUILD_CONTROLS_DATA_PEND Where " + 
		"YEAR = ? And " + 
		"COUNTRY = ? And " + 
		"LE_BOOK = ? And " + 
		"DATA_SOURCE = ? And " + 
		"BUILD = ? And " + 
		"BUILD_NUMBER = ? " ;

		Object args[] = {vObject.getYear(), vObject.getCountry(), vObject.getLeBook(), 
			 vObject.getDataSource(), vObject.getBuild(), vObject.getBuildNumber()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(BuildControlsDataVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " YEAR:" + vObject.getYear();
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " DATA_SOURCE:" + vObject.getDataSource();
			strErrMsg =  strErrMsg + " BUILD:" + vObject.getBuild();
			strErrMsg =  strErrMsg + " BUILD_NUMBER:" + vObject.getBuildNumber();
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
	protected String getAuditString(BuildControlsDataVb vObject)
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
			
			strAudit.append(vObject.getYear());
			strAudit.append("!|#");
			
			strAudit.append(vObject.getDataSourceAt());
			strAudit.append("!|#");
			if(vObject.getDataSource() != null)
				strAudit.append(vObject.getDataSource().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBuild() != null)
				strAudit.append(vObject.getBuild().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBuildNumber());
			strAudit.append("!|#");
			strAudit.append(vObject.getRunItAt());
			strAudit.append("!|#");
			if(vObject.getRunIt() != null)
				strAudit.append(vObject.getRunIt().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLastBuildDate() != null)
				strAudit.append(vObject.getLastBuildDate().trim());
			else
				strAudit.append("NULL");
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
