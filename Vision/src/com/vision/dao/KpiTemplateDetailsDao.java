package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.KpiRatingTemplateVb;

public class KpiTemplateDetailsDao extends AbstractDao<KpiTemplateDetailsVb> {
	@Override
	protected void setServiceDefaults(){
		serviceName = "KpiRatingTemplate";
		serviceDesc = CommonUtils.getResourceManger().getString("kpiRatingTemaplate");
		tableName = "KPI_RATING_TEMPLATE";
		childTableName = "KPI_RT_DETAILS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KpiTemplateDetailsVb kpiTemplateDetailsVb = new KpiTemplateDetailsVb();
				kpiTemplateDetailsVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
				kpiTemplateDetailsVb.setSequence(rs.getString("SEQUENCE"));
				kpiTemplateDetailsVb.setCaption(rs.getString("CAPTION"));
				kpiTemplateDetailsVb.setValue(rs.getString("VALUE"));
				kpiTemplateDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiTemplateDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiTemplateDetailsVb.setRtDetailStatusNt(rs.getInt("RT_STATUS_NT"));
				kpiTemplateDetailsVb.setRtDetailStatus(rs.getInt("RT_STATUS"));
				kpiTemplateDetailsVb.setDbStatus(rs.getInt("RT_STATUS"));
				kpiTemplateDetailsVb.setMaker(rs.getLong("MAKER"));
				kpiTemplateDetailsVb.setVerifier(rs.getLong("VERIFIER"));
				kpiTemplateDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiTemplateDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiTemplateDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiTemplateDetailsVb.setRatingFrom(rs.getString("RANGE_FROM"));
				kpiTemplateDetailsVb.setRatingTo(rs.getString("RANGE_TO"));
				return kpiTemplateDetailsVb;
			}
		};
		return mapper;
	}
	public List<KpiTemplateDetailsVb> getQueryResults(KpiTemplateDetailsVb dObj, int intStatus)
	{
		setServiceDefaults();
		Vector<Object> vect = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.RATING_TEMPLATE_ID," +
			"TAppr.SEQUENCE, TAppr.CAPTION, TAppr.VALUE," +
			"TAppr.RT_STATUS_NT,RTRIM(LTRIM(format(TAppr.RANGE_FROM,'N2'))) RANGE_FROM,RTRIM(LTRIM(format(TAppr.RANGE_TO,'N2'))) RANGE_TO," +
			"TAppr.RT_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From KPI_RT_DETAILS TAppr  ");
		
		String strWhereNotExists = new String( " Not Exists (Select 'X' From KPI_RT_DETAILS_PEND TPend  Where TPend.RATING_TEMPLATE_ID = TAppr.RATING_TEMPLATE_ID" +
			" And TPend.SEQUENCE = TAppr.SEQUENCE) ");
		
		StringBuffer strBufPending = new StringBuffer("Select TPend.RATING_TEMPLATE_ID," +
			"TPend.SEQUENCE, TPend.CAPTION, TPend.VALUE," +
			"TPend.RT_STATUS_NT,RTRIM(LTRIM(format(TPend.RANGE_FROM,'N2'))) RANGE_FROM,RTRIM(LTRIM(format(TPend.RANGE_TO,'N2'))) RANGE_TO," +
			"TPend.RT_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From KPI_RT_DETAILS_PEND TPend ");
		try
		{

			logger.info("Forming Dynamic query ");

			//check if the column [RT_STATUS] should be included in the query
			if (dObj.getRtDetailStatus() != -1)
			{
				vect.addElement(new Integer(dObj.getRtDetailStatus()));
				CommonUtils.addToQuery("TAppr.RT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RT_STATUS= ?", strBufPending);
			}

			//check if the column [RATING_TEMPLATE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getTemplateId()))
			{
				vect.addElement(dObj.getTemplateId());
				CommonUtils.addToQuery("TAppr.RATING_TEMPLATE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RATING_TEMPLATE_ID = ?", strBufPending);
			}
			//check if the column [SEQUENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getSequence()))
			{
				vect.addElement("%" + dObj.getSequence() + "%");
				CommonUtils.addToQuery("TAppr.SEQUENCE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SEQUENCE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCaption()))
			{
				vect.addElement("%" + dObj.getCaption() + "%");
				CommonUtils.addToQuery("TAppr.CAPTION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CAPTION LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getValue()))
			{
				vect.addElement("%" + dObj.getValue() + "%");
				CommonUtils.addToQuery("TAppr.VALUE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VALUE LIKE ?", strBufPending);
			}
			if (dObj.getRecordIndicator() != -1)
			{
				if (dObj.getRecordIndicator() > 3)
				{
					vect.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}
				else
				{
					vect.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}

			
			String orderBy = " Order By RATING_TEMPLATE_ID, SEQUENCE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, vect, getMapper());
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (vect != null)
				for(int i=0 ; i< vect.size(); i++)
					logger.error("objParams[" + i + "]" + vect.get(i).toString());
			return null;
		}
	}
	public List<KpiTemplateDetailsVb> getQueryResultsForReview(KpiTemplateDetailsVb dObj, int intStatus){

		List<KpiTemplateDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.RATING_TEMPLATE_ID,TAppr.SEQUENCE, " + 
			"TAppr.CAPTION,TAppr.VALUE,TAppr.RT_STATUS_NT,TAppr.RT_STATUS,TAppr.RANGE_FROM,TAppr.RANGE_TO, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From KPI_RT_DETAILS TAppr " + 
			"Where TAppr.RATING_TEMPLATE_ID = ?  And TAppr.SEQUENCE = ?");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.RATING_TEMPLATE_ID,TPend.SEQUENCE, " + 
			"TPend.CAPTION,TPend.VALUE,TPend.RT_STATUS_NT,TPend.RT_STATUS,TPend.RANGE_FROM,TPend.RANGE_TO, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From KPI_RT_DETAILS_PEND TPend " + 
			"Where TPend.RATING_TEMPLATE_ID = ?  And TPend.SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTemplateId());	//[RATING_TEMPLATE_ID]
		objParams[1] = new String(dObj.getSequence());	//[SEQUENCE]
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
	public void setPendingRecordCount(KpiRatingTemplateVb objectTemp) {
		final int intKeyFieldsCount = 1;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From KPI_RT_DETAILS_PEND TPend Where TPend.RATING_TEMPLATE_ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getTemplateId());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing pending query");
				int count = getJdbcTemplate().queryForInt(strQueryPend.toString(),objParams);
				objectTemp.setPendingRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

		}
	}
	public void setOffsetRecordCount(KpiRatingTemplateVb objectTemp) {
		final int intKeyFieldsCount = 1;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From KPI_RT_DETAILS TAppr Where TAppr.RATING_TEMPLATE_ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getTemplateId());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setOffsetRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryPend is null" : strQueryAppr.toString()));

		}
	}
	public Map<String,List<KpiTemplateDetailsVb>> getTemplateDetailsByIds(String templateIds)
	{
		setServiceDefaults();
		Vector<Object> vect = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.RATING_TEMPLATE_ID," +
			"TAppr.SEQUENCE, TAppr.CAPTION, RTRIM(LTRIM(FORMAT(TAppr.VALUE,'N2'))) VALUE," +
			"TAppr.RT_STATUS_NT,TAppr.RANGE_FROM,TAppr.RANGE_TO," +
			"TAppr.RT_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From KPI_RT_DETAILS TAppr WHERE TAppr.RATING_TEMPLATE_ID IN (");
		strBufApprove.append(templateIds).append(") ORDER BY TAppr.RATING_TEMPLATE_ID, TAppr.SEQUENCE ");
		ResultSetExtractor mapper = new ResultSetExtractor() {
			public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
				HashMap<String, List<KpiTemplateDetailsVb>> lResult = new HashMap<String, List<KpiTemplateDetailsVb>>();
				while(rs.next()){
					KpiTemplateDetailsVb kpiTemplateDetailsVb = new KpiTemplateDetailsVb();
					kpiTemplateDetailsVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
					kpiTemplateDetailsVb.setSequence(rs.getString("SEQUENCE"));
					kpiTemplateDetailsVb.setCaption(rs.getString("CAPTION"));
					kpiTemplateDetailsVb.setValue(rs.getString("VALUE"));
					kpiTemplateDetailsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
					kpiTemplateDetailsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
					kpiTemplateDetailsVb.setRtDetailStatusNt(rs.getInt("RT_STATUS_NT"));
					kpiTemplateDetailsVb.setRtDetailStatus(rs.getInt("RT_STATUS"));
					kpiTemplateDetailsVb.setDbStatus(rs.getInt("RT_STATUS"));
					kpiTemplateDetailsVb.setMaker(rs.getLong("MAKER"));
					kpiTemplateDetailsVb.setVerifier(rs.getLong("VERIFIER"));
					kpiTemplateDetailsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
					kpiTemplateDetailsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
					kpiTemplateDetailsVb.setDateCreation(rs.getString("DATE_CREATION"));
					kpiTemplateDetailsVb.setRatingFrom(rs.getString("RANGE_FROM"));
					kpiTemplateDetailsVb.setRatingTo(rs.getString("RANGE_TO"));
					if(lResult.get(kpiTemplateDetailsVb.getTemplateId()) == null){
						lResult.put(kpiTemplateDetailsVb.getTemplateId(), new ArrayList<KpiTemplateDetailsVb>(0));
					}
					lResult.get(kpiTemplateDetailsVb.getTemplateId()).add(kpiTemplateDetailsVb);

				}
				return lResult;
			}
		};
		return (Map<String, List<KpiTemplateDetailsVb>>) getJdbcTemplate().query(strBufApprove.toString(),mapper);
		
	}	
	@Override
	protected List<KpiTemplateDetailsVb> selectApprovedRecord(KpiTemplateDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<KpiTemplateDetailsVb> doSelectPendingRecord(KpiTemplateDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(KpiTemplateDetailsVb records){return records.getRtDetailStatus();}

	@Override
	protected void setStatus(KpiTemplateDetailsVb vObject,int status){vObject.setRtDetailStatus(status);}

	@Override
	protected int doInsertionAppr(KpiTemplateDetailsVb vObject){
		String query = "Insert Into KPI_RT_DETAILS( " + 
		"RATING_TEMPLATE_ID, SEQUENCE, CAPTION, VALUE, RT_STATUS_NT, RT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION,RANGE_FROM,RANGE_TO) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(),?,?)";

		Object args[] = {vObject.getTemplateId(), vObject.getSequence(), vObject.getCaption(),
			 vObject.getValue(),vObject.getRtDetailStatusNt(), vObject.getRtDetailStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRatingFrom(),vObject.getRatingTo()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(KpiTemplateDetailsVb vObject){
		String query = "Insert Into KPI_RT_DETAILS_PEND( " + 
		"RATING_TEMPLATE_ID, SEQUENCE, CAPTION, VALUE, RT_STATUS_NT, RT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION,RANGE_FROM,RANGE_TO) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate(),?,?)";

		Object args[] = {vObject.getTemplateId(), vObject.getSequence(), vObject.getCaption(),
				 vObject.getValue(),vObject.getRtDetailStatusNt(), vObject.getRtDetailStatus(),
				 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				 vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRatingFrom(),vObject.getRatingTo()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(KpiTemplateDetailsVb vObject){
		String query = "Insert Into KPI_RT_DETAILS_PEND( " + 
		"RATING_TEMPLATE_ID, SEQUENCE, CAPTION, VALUE, RT_STATUS_NT, RT_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION,RANGE_FROM,RANGE_TO) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), " + 
			"CONVERT(datetime, ?, 103),?,?)";

		Object args[] = {vObject.getTemplateId(), vObject.getSequence(), vObject.getCaption(),
				 vObject.getValue(),vObject.getRtDetailStatusNt(), vObject.getRtDetailStatus(),
				 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation(),vObject.getRatingFrom(),vObject.getRatingTo()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(KpiTemplateDetailsVb vObject){
		String query = "Update KPI_RT_DETAILS Set " + 
		"CAPTION = ?, VALUE = ?, RT_STATUS_NT = ?, RT_STATUS= ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate(),RANGE_FROM = ?,RANGE_TO = ? Where RATING_TEMPLATE_ID = ? And SEQUENCE = ?  ";

		Object args[] = {vObject.getCaption(), vObject.getValue(), vObject.getRtDetailStatusNt(), vObject.getRtDetailStatus(),
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRatingFrom(),vObject.getRatingTo(),vObject.getTemplateId(), vObject.getSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(KpiTemplateDetailsVb vObject){
		String query = "Update KPI_RT_DETAILS_PEND Set " + 
		"CAPTION = ?, VALUE = ?, RT_STATUS_NT = ?, RT_STATUS= ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate(),RANGE_FROM = ?,RANGE_TO = ? Where RATING_TEMPLATE_ID = ? And SEQUENCE = ?  ";
		
		Object args[] = {vObject.getCaption(), vObject.getValue(), vObject.getRtDetailStatusNt(), vObject.getRtDetailStatus(),
				vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getRatingFrom(),vObject.getRatingTo(),vObject.getTemplateId(), vObject.getSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(KpiTemplateDetailsVb vObject){
		String query = "Delete From KPI_RT_DETAILS Where " + 
		"RATING_TEMPLATE_ID = ? AND SEQUENCE = ? " ;
		Object args[] = {vObject.getTemplateId(), vObject.getSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(KpiTemplateDetailsVb vObject){
		String query = "Delete From KPI_RT_DETAILS_PEND Where " + 
		"RATING_TEMPLATE_ID = ? AND SEQUENCE = ?" ;
		Object args[] = {vObject.getTemplateId(), vObject.getSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(KpiTemplateDetailsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " RATING_TEMPLATE_ID:" + vObject.getTemplateId();
			strErrMsg =  strErrMsg + " SEQUENCE:" + vObject.getSequence();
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
	protected String getAuditString(KpiTemplateDetailsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getTemplateId() != null)
				strAudit.append(vObject.getTemplateId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getSequence() != null)
				strAudit.append(vObject.getSequence().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getCaption() != null)
				strAudit.append(vObject.getCaption().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getValue() != null)
				strAudit.append(vObject.getValue().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRtDetailStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRtDetailStatus());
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
