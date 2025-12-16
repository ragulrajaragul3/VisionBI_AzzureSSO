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
import com.vision.vb.KpiVersionsVb;

public class KpiVersionsDao extends AbstractDao<KpiVersionsVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KpiVersionsVb kpiVersionsVb = new KpiVersionsVb();
				kpiVersionsVb.setCountry(rs.getString("COUNTRY"));
				kpiVersionsVb.setLeBook(rs.getString("LE_BOOK"));
				kpiVersionsVb.setVersionId(rs.getString("KPI_VERSION_ID"));
				kpiVersionsVb.setVersionIdDesc(rs.getString("DESCRIPTION"));
				kpiVersionsVb.setStartDate(rs.getString("START_DATE"));
				kpiVersionsVb.setEndDate(rs.getString("END_DATE"));
				kpiVersionsVb.setKPIStatusNt(rs.getInt("KPI_VERSION_STATUS_NT"));
				kpiVersionsVb.setKPIStatus(rs.getInt("KPI_VERSION_STATUS"));
				kpiVersionsVb.setDbStatus(rs.getInt("KPI_VERSION_STATUS"));
				kpiVersionsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiVersionsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiVersionsVb.setMaker(rs.getLong("MAKER"));
				kpiVersionsVb.setVerifier(rs.getLong("VERIFIER"));
				kpiVersionsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiVersionsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiVersionsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return kpiVersionsVb;
			}
		};
		return mapper;
	}
	
	public List<KpiVersionsVb> getQueryPopupResults(KpiVersionsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.KPI_VERSION_ID," +
				"TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.DESCRIPTION,TAppr.START_DATE,TAppr.END_DATE,"+
				" TAppr.KPI_VERSION_STATUS_NT, TAppr.KPI_VERSION_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From KPI_VERSIONS TAppr");
		String strWhereNotExists = new String("Not Exists (Select 'X' From KPI_VERSIONS_PEND TPend Where TPend.KPI_VERSION_ID = TAppr.KPI_VERSION_ID AND TPend.COUNTRY=TAppr.COUNTRY AND TPend.LE_BOOK=TAppr.LE_BOOK)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.KPI_VERSION_ID," +
				"TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.DESCRIPTION,TPend.START_DATE,TPend.END_DATE,"+
				"TPend.KPI_VERSION_STATUS_NT, TPend.KPI_VERSION_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From KPI_VERSIONS_PEND TPend ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getVersionId())){
				params.addElement("%" + dObj.getVersionId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.KPI_VERSION_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.KPI_VERSION_ID) LIKE ?", strBufPending);
			} 
			if (ValidationUtil.isValid(dObj.getVersionIdDesc())){
				params.addElement("%" + dObj.getVersionIdDesc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DESCRIPTION) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getStartDate()))
			{
				params.addElement( dObj.getStartDate());
				CommonUtils.addToQuery("TAppr.START_DATE = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.START_DATE = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getEndDate()))
			{
				params.addElement( dObj.getEndDate());
				CommonUtils.addToQuery("TAppr.END_DATE = CONVERT(datetime, ?, 103) ", strBufApprove);
				CommonUtils.addToQuery("TPend.END_DATE = CONVERT(datetime, ?, 103) ", strBufPending);
			}
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getKPIStatus() != -1){
				params.addElement(new Integer(dObj.getKPIStatus()));
				CommonUtils.addToQuery("TAppr.KPI_VERSION_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KPI_VERSION_STATUS = ?", strBufPending);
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
			String orderBy=" Order By KPI_VERSION_ID ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params);
			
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
	public List<KpiVersionsVb> getQueryResults(KpiVersionsVb dObj, int intStatus){
		setServiceDefaults();
		List<KpiVersionsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.KPI_VERSION_ID," +
				"TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.DESCRIPTION,Format(TAppr.START_DATE, 'dd-MM-yyyy') START_DATE,Format(TAppr.END_DATE, 'dd-MM-yyyy') END_DATE,"+
				" TAppr.KPI_VERSION_STATUS_NT, TAppr.KPI_VERSION_STATUS," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From KPI_VERSIONS TAppr " + 
				"Where TAppr.KPI_VERSION_ID = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ?");
			String strQueryPend = new String("Select TPend.KPI_VERSION_ID," +
				"TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.DESCRIPTION,Format(TPend.START_DATE, 'dd-MM-yyyy') START_DATE,Format(TPend.END_DATE, 'dd-MM-yyyy') END_DATE,"+
				"TPend.KPI_VERSION_STATUS_NT, TPend.KPI_VERSION_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From KPI_VERSIONS_PEND TPend " + 
				"Where TPend.KPI_VERSION_ID = ? AND TPend.COUNTRY = ? AND TPend.LE_BOOK = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getVersionId());
		objParams[1] = new String(dObj.getCountry());
		objParams[2] = new String(dObj.getLeBook());
		
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is Null" : strQueryPend.toString()));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected List<KpiVersionsVb> selectApprovedRecord(KpiVersionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<KpiVersionsVb> doSelectPendingRecord(KpiVersionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(KpiVersionsVb records){return records.getKPIStatus();}
	@Override
	protected void setStatus(KpiVersionsVb vObject,int status){vObject.setKPIStatus(status);}
	@Override
	protected int doInsertionAppr(KpiVersionsVb vObject){
		String query = "Insert Into KPI_VERSIONS(KPI_VERSION_ID,COUNTRY,LE_BOOK,DESCRIPTION,START_DATE,END_DATE,"+
		    "KPI_VERSION_STATUS_NT, KPI_VERSION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = {vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook(),vObject.getVersionIdDesc(),
			vObject.getStartDate(), vObject.getEndDate(),vObject.getKPIStatusNt(),vObject.getKPIStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(KpiVersionsVb vObject){
		String query = "Insert Into KPI_VERSIONS_PEND(KPI_VERSION_ID,COUNTRY,LE_BOOK,DESCRIPTION,START_DATE,END_DATE,"+
		    "KPI_VERSION_STATUS_NT, KPI_VERSION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = {vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook(),vObject.getVersionIdDesc(),
				vObject.getStartDate(), vObject.getEndDate(),vObject.getKPIStatusNt(),vObject.getKPIStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(KpiVersionsVb vObject){
		String query = "Insert Into KPI_VERSIONS_PEND(KPI_VERSION_ID,COUNTRY,LE_BOOK,DESCRIPTION,START_DATE,END_DATE,"+
		    "KPI_VERSION_STATUS_NT, KPI_VERSION_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION)  "+
			"Values (?, ?, ?, ?, CONVERT(datetime, ?, 103), CONVERT(datetime, ?, 103), ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook(),vObject.getVersionIdDesc(),
				vObject.getStartDate(), vObject.getEndDate(),vObject.getKPIStatusNt(),vObject.getKPIStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(KpiVersionsVb vObject){
		String query = "Update KPI_VERSIONS Set DESCRIPTION = ?,START_DATE= CONVERT(datetime, ?, 103),END_DATE= CONVERT(datetime, ?, 103),"+
			"KPI_VERSION_STATUS_NT = ?, KPI_VERSION_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where KPI_VERSION_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getVersionIdDesc(), vObject.getStartDate(), vObject.getEndDate(),
				vObject.getKPIStatusNt(),vObject.getKPIStatus(),
			    vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			    vObject.getInternalStatus(), vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(KpiVersionsVb vObject){
		String query = "Update KPI_VERSIONS_PEND Set DESCRIPTION = ?,START_DATE= CONVERT(datetime, ?, 103),END_DATE= CONVERT(datetime, ?, 103),"+
			"KPI_VERSION_STATUS_NT = ?, KPI_VERSION_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where KPI_VERSION_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getVersionIdDesc(), vObject.getStartDate(), vObject.getEndDate(),
				vObject.getKPIStatusNt(),vObject.getKPIStatus(),
			    vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			    vObject.getInternalStatus(), vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KpiVersionsVb vObject){
		String query = "Delete From KPI_VERSIONS Where KPI_VERSION_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(KpiVersionsVb vObject){
		String query = "Delete From KPI_VERSIONS_PEND Where KPI_VERSION_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getVersionId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(KpiVersionsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",KPI_VERSION_ID:" + vObject.getVersionId();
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
	protected String getAuditString(KpiVersionsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
		if(vObject.getCountry() != null && !vObject.getCountry().equalsIgnoreCase(""))
		strAudit.append(vObject.getCountry().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getLeBook() != null && !vObject.getLeBook().equalsIgnoreCase(""))
		strAudit.append(vObject.getLeBook().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getVersionId() != null && !vObject.getVersionId().equalsIgnoreCase(""))
		strAudit.append(vObject.getVersionId().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getVersionIdDesc() != null && !vObject.getVersionIdDesc().equalsIgnoreCase(""))
		strAudit.append(vObject.getVersionIdDesc().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStartDate() != null && !vObject.getStartDate().equalsIgnoreCase(""))
		strAudit.append(vObject.getStartDate().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getEndDate() != null && !vObject.getEndDate().equalsIgnoreCase(""))
		strAudit.append(vObject.getEndDate().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getKPIStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getKPIStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator() == -1)
			vObject.setRecordIndicator(0);
		strAudit.append(vObject.getRecordIndicator());
		strAudit.append("!|#");
		strAudit.append(vObject.getMaker());
		strAudit.append("!|#");
		strAudit.append(vObject.getVerifier());
		strAudit.append("!|#");
		strAudit.append(vObject.getInternalStatus());
		strAudit.append("!|#");
		if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateLastModified().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "KpiVersions";
		serviceDesc = CommonUtils.getResourceManger().getString("kpiVersion");
		tableName = "KPI_VERSIONS";
		childTableName = "KPI_VERSIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}