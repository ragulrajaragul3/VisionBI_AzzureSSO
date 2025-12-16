package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.KPIProcessRoutingDetailsVb;

public class KPIProcessRoutingDetailsDao extends AbstractDao<KPIProcessRoutingDetailsVb>{
	
	
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KPIProcessRoutingDetailsVb kpiProcessRoutingVb = new KPIProcessRoutingDetailsVb();
				kpiProcessRoutingVb.setCountry(rs.getString("COUNTRY"));
				kpiProcessRoutingVb.setLeBook(rs.getString("LE_BOOK"));				
				kpiProcessRoutingVb.setKpiProcessDefId(rs.getString("DEFINITION_ID"));
				kpiProcessRoutingVb.setKpiVersionId(rs.getString("KPI_VERSION_ID"));
				kpiProcessRoutingVb.setStaffId(rs.getString("STAFF_ID"));
				kpiProcessRoutingVb.setAppraiserStaffId(rs.getString("APPRAISER_STAFF_ID"));
				kpiProcessRoutingVb.setKpiId(rs.getString("KPI_ID"));
				kpiProcessRoutingVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiProcessRoutingVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiProcessRoutingVb.setKpiDesc(rs.getString("DESCRIPTION"));
				return kpiProcessRoutingVb;
			}
		};
		return mapper;
	}
	public List<KPIProcessRoutingDetailsVb> getQueryResults(KPIProcessRoutingDetailsVb dObj, int intStatus){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.DEFINITION_ID, TAppr.KPI_VERSION_ID, TAppr.STAFF_ID, TAppr.KPI_ID,"+ 
			       " TAppr.APPRAISER_STAFF_ID, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,"+
			       " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,(SELECT DESCRIPTION FROM KPI_DEFINITIONS WHERE COUNTRY=TAPPR.COUNTRY "+
			       " AND LE_BOOK=TAPPR.LE_BOOK AND KPI_ID=TAPPR.KPI_ID) DESCRIPTION From KPI_ROUTING_DET TAppr");
		try
		{
			if (ValidationUtil.isValid(dObj.getKpiProcessDefId())){
				params.addElement(dObj.getKpiProcessDefId());
				CommonUtils.addToQuery("TAppr.DEFINITION_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCountry())){
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKpiVersionId())){
				params.addElement(dObj.getKpiVersionId());
				CommonUtils.addToQuery("TAppr.KPI_VERSION_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getStaffId())){
				params.addElement(dObj.getStaffId());
				CommonUtils.addToQuery("TAppr.STAFF_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getKpiId())){
				params.addElement(dObj.getKpiId());
				CommonUtils.addToQuery("TAppr.KPI_ID  = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getAppraiserStaffId())){
				params.addElement(dObj.getAppraiserStaffId());
				CommonUtils.addToQuery("TAppr.APPRAISER_STAFF_ID = ?", strBufApprove);
			}
			Object objParams[] = new Object[params.size()];
			for(int Ctr=0; Ctr < params.size(); Ctr++)
				objParams[Ctr] = (Object) params.elementAt(Ctr);
			String orderBy=" Order By COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, APPRAISER_STAFF_ID, KPI_ID ";
			strBufApprove.append(orderBy);
			return getJdbcTemplate().query(strBufApprove.toString(),objParams,getMapper());
			}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is Null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;

		}
	}	
	public List<KPIProcessRoutingDetailsVb> getQueryResultsForReview(KPIProcessRoutingDetailsVb dObj, int intStatus){
		setServiceDefaults();
		List<KPIProcessRoutingDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 7;
		String strQueryAppr = new String("Select t1.COUNTRY, t1.LE_BOOK, t1.DEFINITION_ID, t1.KPI_VERSION_ID, t1.STAFF_ID, t1.KPI_ID,(SELECT DESCRIPTION FROM KPI_DEFINITIONS WHERE COUNTRY=t1.COUNTRY "+
	        "AND LE_BOOK=t1.LE_BOOK AND KPI_ID=t1.KPI_ID) DESCRIPTION, "+
	        "t1.APPRAISER_STAFF_ID, Format(t1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, "+
	        "Format(t1.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From KPI_ROUTING_DET t1 "+
	        "Where T1.DEFINITION_ID = ? AND T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.STAFF_ID = ? AND T1.KPI_VERSION_ID = ? AND T1.APPRAISER_STAFF_ID = ? AND T1.KPI_ID= ?");
		
		String strQueryPend = new String("Select t1.COUNTRY, t1.LE_BOOK, t1.DEFINITION_ID, t1.KPI_VERSION_ID, t1.STAFF_ID, t1.KPI_ID,(SELECT DESCRIPTION FROM KPI_DEFINITIONS WHERE COUNTRY=t1.COUNTRY "+
	        "AND LE_BOOK=t1.LE_BOOK AND KPI_ID=t1.KPI_ID) DESCRIPTION, "+
	        "t1.APPRAISER_STAFF_ID, Format(t1.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, "+
	        "Format(t1.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From KPI_ROUTING_DET t1 "+
	        "Where T1.DEFINITION_ID = ? AND T1.COUNTRY = ? AND T1.LE_BOOK = ? AND T1.STAFF_ID = ? AND T1.KPI_VERSION_ID = ? AND T1.APPRAISER_STAFF_ID = ? AND T1.KPI_ID= ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();
		objParams[5] = dObj.getAppraiserStaffId();
		objParams[6] = dObj.getKpiId();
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
	protected List<KPIProcessRoutingDetailsVb> selectApprovedRecord(KPIProcessRoutingDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<KPIProcessRoutingDetailsVb> doSelectPendingRecord(KPIProcessRoutingDetailsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}	
	@Override
	protected int doInsertionAppr(KPIProcessRoutingDetailsVb vObject){
	String query = "Insert Into KPI_ROUTING_DET ( COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, KPI_ID, " +
		"APPRAISER_STAFF_ID, DATE_LAST_MODIFIED, DATE_CREATION) "+
		"Values (?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
	Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
		vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getKpiId(), vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(KPIProcessRoutingDetailsVb vObject){
		String query = "Update KPI_ROUTING_DET Set DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? AND KPI_ID = ?";
	Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
			vObject.getKpiVersionId(), vObject.getStaffId(), vObject.getAppraiserStaffId() ,vObject.getKpiId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KPIProcessRoutingDetailsVb vObject){
		String query = "Delete From KPI_ROUTING_DET Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ? AND KPI_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
				vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId(), vObject.getKpiId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteApprByKpiId(KPIProcessRoutingDetailsVb vObject){
		String query = "Delete From KPI_ROUTING_DET Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND  KPI_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
				vObject.getKpiVersionId(), vObject.getStaffId(), vObject.getKpiId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteApprByAppraiserId(KPIProcessRoutingDetailsVb vObject){
		String query = "Delete From KPI_ROUTING_DET Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND APPRAISER_STAFF_ID = ?  ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
				vObject.getKpiVersionId(), vObject.getStaffId(),vObject.getAppraiserStaffId()};
		return getJdbcTemplate().update(query,args);
	}
	public int doDeleteApprByParrent(KPIProcessDefinitionVb vObject){
		String query = "Delete From KPI_ROUTING_DET Where COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? ";
		Object[] args = {vObject.getCountry(), vObject.getLeBook(),vObject.getKpiProcessDefId(),
				vObject.getKpiVersionId(), vObject.getStaffId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(KPIProcessRoutingDetailsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "DEFINITION_ID:" + vObject.getKpiProcessDefId();
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + "STAFF_ID:" + vObject.getStaffId();
			strErrMsg =  strErrMsg + "KPI_VERSION_ID:" + vObject.getKpiVersionId();
			strErrMsg =  strErrMsg + "APPRAISER_STAFF_ID:" + vObject.getAppraiserStaffId();
			strErrMsg =  strErrMsg + "KPI_ID:" + vObject.getKpiId();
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
	protected String getAuditString(KPIProcessRoutingDetailsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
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
		if(vObject.getKpiProcessDefId() != null)
			strAudit.append(vObject.getKpiProcessDefId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiVersionId() != null)
			strAudit.append(vObject.getKpiVersionId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getStaffId() != null)
			strAudit.append(vObject.getStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getAppraiserStaffId() != null)
			strAudit.append(vObject.getAppraiserStaffId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKpiId() != null)
			strAudit.append(vObject.getKpiId().trim());
		else
			strAudit.append("NULL");		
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
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "KPIRoutingDet";
		serviceDesc = "KPI Routing Det";
		tableName = "KPI_ROUTING_DET";
		childTableName = "KPI_ROUTING_DET";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<KPIProcessRoutingDetailsVb> getApproveByParentResults(KPIProcessRoutingDetailsVb dObj){
		List<KPIProcessRoutingDetailsVb> collTemp = null;
		final int intKeyFieldsCount = 6;
		String strQueryAppr = new String("Select COUNTRY, LE_BOOK, DEFINITION_ID, KPI_VERSION_ID, STAFF_ID, KPI_ID, " +
		"APPRAISER_STAFF_ID, Format(DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
		"Format(DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From KPI_ROUTING_DET " + 
		"Where DEFINITION_ID = ? AND COUNTRY = ? AND LE_BOOK = ? AND STAFF_ID = ? AND KPI_VERSION_ID = ? AND APPRAISER_STAFF_ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getKpiProcessDefId();
		objParams[1] = dObj.getCountry();
		objParams[2] = dObj.getLeBook();
		objParams[3] = dObj.getStaffId();
		objParams[4] = dObj.getKpiVersionId();
		objParams[5] = dObj.getAppraiserStaffId();
		try
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public int deleteRoutingDetailsByAppraiser(KPIProcessRoutingDetailsVb detailsVb){
		String query = "DELETE FROM KPI_ROUTING_DET "+
			" WHERE  COUNTRY = ? AND LE_BOOK = ? AND DEFINITION_ID = ? AND KPI_VERSION_ID = ? AND STAFF_ID = ? AND  APPRAISER_STAFF_ID = ?";
		Object[] args= { detailsVb.getCountry(), detailsVb.getLeBook(), detailsVb.getKpiProcessDefId(), detailsVb.getKpiVersionId(),
				detailsVb.getStaffId(), detailsVb.getAppraiserStaffId()};
		return getJdbcTemplate().update(query, args);
	}
}
	
