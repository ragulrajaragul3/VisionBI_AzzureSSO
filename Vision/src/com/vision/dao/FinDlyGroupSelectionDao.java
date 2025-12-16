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
import com.vision.vb.FinDlyGroupSelectionVb;
import com.vision.vb.FinDlyGroupsVb;


public class FinDlyGroupSelectionDao extends AbstractDao<FinDlyGroupSelectionVb> {
	
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyGroupSelectionVb finDlyGroupSelectionVb = new FinDlyGroupSelectionVb();
				finDlyGroupSelectionVb.setCountry(rs.getString("COUNTRY"));
				finDlyGroupSelectionVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyGroupSelectionVb.setGroupReference(rs.getString("GROUP_REFERENCE"));
				finDlyGroupSelectionVb.setSelectionSequence(rs.getInt("SELECTION_SEQUENCE"));
				if(rs.getString("BS_GL") != null)
					finDlyGroupSelectionVb.setBsGl(rs.getString("BS_GL"));
				if(rs.getString("GL_ENRICH_ID")!=null)
					finDlyGroupSelectionVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				if(rs.getString("CONTRACT_ID") != null)
					finDlyGroupSelectionVb.setContractId(rs.getString("CONTRACT_ID"));
				if(rs.getString("CUSTOMER_ID") != null)
					finDlyGroupSelectionVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				if(rs.getString("OFFICE_ACCOUNT") != null)
					finDlyGroupSelectionVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				if(rs.getString("VISION_OUC") != null)
					finDlyGroupSelectionVb.setVisionOuc(rs.getString("VISION_OUC"));
				if(rs.getString("CURRENCY") != null)
					finDlyGroupSelectionVb.setCurrency(rs.getString("CURRENCY"));
				finDlyGroupSelectionVb.setFinDlyGroupSelectionStatusNt(rs.getInt("FIN_DLY_GROUP_STATUS_NT"));
				finDlyGroupSelectionVb.setFinDlyGroupSelectionStatus(rs.getInt("FIN_DLY_GROUP_STATUS"));
				finDlyGroupSelectionVb.setDbStatus(rs.getInt("FIN_DLY_GROUP_STATUS"));
				finDlyGroupSelectionVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				finDlyGroupSelectionVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				finDlyGroupSelectionVb.setMaker(rs.getLong("MAKER"));
				finDlyGroupSelectionVb.setVerifier(rs.getLong("VERIFIER"));
				finDlyGroupSelectionVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				finDlyGroupSelectionVb.setDateCreation(rs.getString("DATE_CREATION"));
				finDlyGroupSelectionVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return finDlyGroupSelectionVb;
			}
		};
		return mapper;
	}

	public List<FinDlyGroupSelectionVb> getQueryResults(FinDlyGroupSelectionVb dObj, int intStatus)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("SELECT TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.GROUP_REFERENCE,TAppr.SELECTION_SEQUENCE,TAppr.BS_GL,TAppr.GL_ENRICH_ID," +
				"TAppr.CONTRACT_ID,TAppr.CUSTOMER_ID, TAppr.OFFICE_ACCOUNT,TAppr.VISION_OUC,TAppr.CURRENCY,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,"+
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
				"TAppr.FIN_DLY_GROUP_STATUS_NT,TAppr.FIN_DLY_GROUP_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR From FIN_DLY_GRP_SELECTIONS TAppr ");
		
		String strWhereNotExists = new String( " Not Exists (Select 'X' From FIN_DLY_GRP_SELECTIONS_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY AND TAppr.LE_BOOK = TPend.LE_BOOK " +
		"AND TAppr.GROUP_REFERENCE = TPend.GROUP_REFERENCE AND TAppr.SELECTION_SEQUENCE = TPend.SELECTION_SEQUENCE) ");
		
		StringBuffer strBufPending = new StringBuffer("SELECT TPend.COUNTRY,TPend.LE_BOOK,TPend.GROUP_REFERENCE,TPend.SELECTION_SEQUENCE,TPend.BS_GL,TPend.GL_ENRICH_ID,TPend.CONTRACT_ID,TPend.CUSTOMER_ID,"+
				"TPend.OFFICE_ACCOUNT,TPend.VISION_OUC,TPend.CURRENCY,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,"+
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
				"TPend.FIN_DLY_GROUP_STATUS_NT,TPend.FIN_DLY_GROUP_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR From FIN_DLY_GRP_SELECTIONS_PEND TPend ");
		try
		{

			logger.info("Forming Dynamic query ");


			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				vect.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				vect.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			
			//check if the column [GROUP_REFERENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getGroupReference()))
			{
				vect.addElement(dObj.getGroupReference());
				CommonUtils.addToQuery("TAppr.GROUP_REFERENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GROUP_REFERENCE = ?", strBufPending);
			}
			
			//check if the column [SELECTION_SEQUENCE] should be included in the query
			if (dObj.getSelectionSequence() != 0)
			{
				vect.addElement(dObj.getSelectionSequence());
				CommonUtils.addToQuery("TAppr.SELECTION_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SELECTION_SEQUENCE = ?", strBufPending);
			}
			
			//check if the column [CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				vect.addElement("%" + dObj.getContractId() + "%");
				CommonUtils.addToQuery("TAppr.CONTRACT_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_ID LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				vect.addElement("%" + dObj.getCustomerId() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ID LIKE ?", strBufPending);
			}

			//check if the column [BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				vect.addElement("%" + dObj.getBsGl() + "%");
				CommonUtils.addToQuery("TAppr.BS_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BS_GL LIKE ?", strBufPending);
			}

			//check if the column [OFFICE_ACCOUNT] should be included in the query
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				vect.addElement("%" + dObj.getOfficeAccount() + "%");
				CommonUtils.addToQuery("TAppr.OFFICE_ACCOUNT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OFFICE_ACCOUNT LIKE ?", strBufPending);
			}
			
			//check if the column [CURRENCY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				vect.addElement("%" + dObj.getCurrency() + "%");
				CommonUtils.addToQuery("TAppr.CURRENCY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CURRENCY LIKE ?", strBufPending);
			}
			
			//check if the column [FIN_DLY_GROUP_STATUS] should be included in the query
			if (dObj.getFinDlyGroupSelectionStatus() != -1)
			{
				vect.addElement(new Integer(dObj.getFinDlyGroupSelectionStatus()));
				CommonUtils.addToQuery("TAppr.FIN_DLY_GROUP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FIN_DLY_GROUP_STATUS = ?", strBufPending);
			}

			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					vect.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR > ?", strBufPending);
				}else{
					vect.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
					CommonUtils.addToQuery("TPend.RECORD_INDICATOR = ?", strBufPending);
				}
			}
			
			String orderBy = " Order By COUNTRY, LE_BOOK, GROUP_REFERENCE, SELECTION_SEQUENCE";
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
	public List<FinDlyGroupSelectionVb> getQueryResultsForReview(FinDlyGroupSelectionVb dObj, int intStatus){

		List<FinDlyGroupSelectionVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		StringBuffer strQueryAppr = new StringBuffer("SELECT TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.GROUP_REFERENCE,TAppr.SELECTION_SEQUENCE,TAppr.BS_GL,TAppr.GL_ENRICH_ID,TAppr.CONTRACT_ID,TAppr.CUSTOMER_ID,"+
				"TAppr.OFFICE_ACCOUNT,TAppr.VISION_OUC,TAppr.CURRENCY,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,"+
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
				"TAppr.FIN_DLY_GROUP_STATUS_NT,TAppr.FIN_DLY_GROUP_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR From FIN_DLY_GRP_SELECTIONS TAppr " + 
				"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And TAppr.GROUP_REFERENCE = ? And TAppr.SELECTION_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("SELECT TPend.COUNTRY,TPend.LE_BOOK,TPend.GROUP_REFERENCE,TPend.SELECTION_SEQUENCE,TPend.BS_GL,TPend.GL_ENRICH_ID,TPend.CONTRACT_ID,TPend.CUSTOMER_ID,"+
				"TPend.OFFICE_ACCOUNT,TPend.VISION_OUC,TPend.CURRENCY,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,"+
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"+
				"TPend.FIN_DLY_GROUP_STATUS_NT,TPend.FIN_DLY_GROUP_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR From FIN_DLY_GRP_SELECTIONS_PEND TPend " + 
				"Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And TPend.GROUP_REFERENCE = ? And TPend.SELECTION_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getGroupReference());	//[GROUP_REFERENCE]
		objParams[3] = new Integer(dObj.getSelectionSequence());	//[SELECTION_SEQUENCE]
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
	public void setPendingRecordCount(FinDlyGroupsVb objectTemp) {
		final int intKeyFieldsCount = 3;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From FIN_DLY_GRP_SELECTIONS_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And TPend.GROUP_REFERENCE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getGroupReference());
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
	public void setFinDlyGrpSelectionRecordCount(FinDlyGroupsVb objectTemp) {
		final int intKeyFieldsCount = 3;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From FIN_DLY_GRP_SELECTIONS TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And TAppr.GROUP_REFERENCE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getGroupReference());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setFinDlyGrpSeleRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryPend is null" : strQueryAppr.toString()));

		}
	}
	
	@Override
	protected List<FinDlyGroupSelectionVb> selectApprovedRecord(FinDlyGroupSelectionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FinDlyGroupSelectionVb> doSelectPendingRecord(FinDlyGroupSelectionVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(FinDlyGroupSelectionVb records){return records.getFinDlyGroupSelectionStatus();}

	@Override
	protected void setStatus(FinDlyGroupSelectionVb vObject,int status){vObject.setFinDlyGroupSelectionStatus(status);}
	
	@Override
	protected int doInsertionAppr(FinDlyGroupSelectionVb vObject){
		String query = "Insert Into FIN_DLY_GRP_SELECTIONS(COUNTRY, LE_BOOK, GROUP_REFERENCE, SELECTION_SEQUENCE, BS_GL, " + 
			" GL_ENRICH_ID, CONTRACT_ID, CUSTOMER_ID, OFFICE_ACCOUNT, VISION_OUC, CURRENCY, MAKER, VERIFIER, FIN_DLY_GROUP_STATUS_NT, " +
			" FIN_DLY_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +  
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence(),
			 vObject.getBsGl(), vObject.getGlEnrichId(), vObject.getContractId(), vObject.getCustomerId(), vObject.getOfficeAccount(), 
			 vObject.getVisionOuc(),vObject.getCurrency(),vObject.getMaker(),vObject.getVerifier(),vObject.getFinDlyGroupSelectionStatusNt(), 
			 vObject.getFinDlyGroupSelectionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FinDlyGroupSelectionVb vObject){
		String query = "Insert Into FIN_DLY_GRP_SELECTIONS_PEND(COUNTRY, LE_BOOK, GROUP_REFERENCE, SELECTION_SEQUENCE, BS_GL, " + 
			" GL_ENRICH_ID, CONTRACT_ID, CUSTOMER_ID, OFFICE_ACCOUNT, VISION_OUC, CURRENCY, MAKER, VERIFIER, FIN_DLY_GROUP_STATUS_NT, " +
			" FIN_DLY_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence(),
				 vObject.getBsGl(), vObject.getGlEnrichId(), vObject.getContractId(), vObject.getCustomerId(), vObject.getOfficeAccount(), 
				 vObject.getVisionOuc(),vObject.getCurrency(),vObject.getMaker(),vObject.getVerifier(),vObject.getFinDlyGroupSelectionStatusNt(), 
				 vObject.getFinDlyGroupSelectionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(FinDlyGroupSelectionVb vObject){
		String query = "Insert Into FIN_DLY_GRP_SELECTIONS_PEND(COUNTRY, LE_BOOK, GROUP_REFERENCE, SELECTION_SEQUENCE, BS_GL, " + 
			" GL_ENRICH_ID, CONTRACT_ID, CUSTOMER_ID, OFFICE_ACCOUNT, VISION_OUC, CURRENCY, MAKER, VERIFIER, FIN_DLY_GROUP_STATUS_NT, " +
			" FIN_DLY_GROUP_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence(),
				 vObject.getBsGl(), vObject.getGlEnrichId(), vObject.getContractId(), vObject.getCustomerId(), vObject.getOfficeAccount(), 
				 vObject.getVisionOuc(),vObject.getCurrency(),vObject.getMaker(),vObject.getVerifier(),vObject.getFinDlyGroupSelectionStatusNt(), 
				 vObject.getFinDlyGroupSelectionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				 vObject.getInternalStatus(),vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FinDlyGroupSelectionVb vObject){
		String query = "Update FIN_DLY_GRP_SELECTIONS Set BS_GL = ?,GL_ENRICH_ID = ?, CONTRACT_ID = ?, CUSTOMER_ID = ?, OFFICE_ACCOUNT = ?, "+ 
		 " VISION_OUC = ?,CURRENCY = ?, MAKER = ?, VERIFIER = ?, FIN_DLY_GROUP_STATUS_NT = ?, FIN_DLY_GROUP_STATUS = ?, "+   
	     " RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?,INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+ 
		 " Where COUNTRY = ? And LE_BOOK = ? And GROUP_REFERENCE = ? And SELECTION_SEQUENCE = ? ";

		Object args[] = {vObject.getBsGl(), vObject.getGlEnrichId(), vObject.getContractId(), vObject.getCustomerId(), vObject.getOfficeAccount(), 
				vObject.getVisionOuc(),vObject.getCurrency(),vObject.getMaker(),vObject.getVerifier(),vObject.getFinDlyGroupSelectionStatusNt(),  
				vObject.getFinDlyGroupSelectionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(), 
				vObject.getCountry(),vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FinDlyGroupSelectionVb vObject){
		String query = "Update FIN_DLY_GRP_SELECTIONS_PEND Set " + 
		"BS_GL = ?,GL_ENRICH_ID = ?, CONTRACT_ID = ?, CUSTOMER_ID = ?, OFFICE_ACCOUNT = ?, "+ 
		" VISION_OUC = ?,CURRENCY = ?, MAKER = ?, VERIFIER = ?, FIN_DLY_GROUP_STATUS_NT = ?, FIN_DLY_GROUP_STATUS = ?, "+   
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?,INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() "+ 
		" Where COUNTRY = ? And LE_BOOK = ? And GROUP_REFERENCE = ? And SELECTION_SEQUENCE = ? ";
		Object args[] = {vObject.getBsGl(), vObject.getGlEnrichId(), vObject.getContractId(), vObject.getCustomerId(), vObject.getOfficeAccount(), 
				vObject.getVisionOuc(),vObject.getCurrency(),vObject.getMaker(),vObject.getVerifier(),vObject.getFinDlyGroupSelectionStatusNt(),  
				vObject.getFinDlyGroupSelectionStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getInternalStatus(), 
				vObject.getCountry(),vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FinDlyGroupSelectionVb vObject){
		String query = "Delete From FIN_DLY_GRP_SELECTIONS Where " + 
		"COUNTRY = ? And LE_BOOK = ? And GROUP_REFERENCE = ? And SELECTION_SEQUENCE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FinDlyGroupSelectionVb vObject){
		String query = "Delete From FIN_DLY_GRP_SELECTIONS_PEND Where " + 
		"COUNTRY = ? And LE_BOOK = ? And GROUP_REFERENCE = ? And SELECTION_SEQUENCE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getGroupReference(), vObject.getSelectionSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(FinDlyGroupSelectionVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " GROUP_REFERENCE:" + vObject.getGroupReference();
			strErrMsg =  strErrMsg + " SELECTION_SEQUENCE:" + vObject.getSelectionSequence();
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
	protected String getAuditString(FinDlyGroupSelectionVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getCountry()))
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(ValidationUtil.isValid(vObject.getLeBook()))
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getGroupReference()))
				strAudit.append(vObject.getGroupReference().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getSelectionSequence() != 0)
				strAudit.append(vObject.getSelectionSequence());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getContractId()))
				strAudit.append(vObject.getContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getCustomerId()))
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getBsGl()))
				strAudit.append(vObject.getBsGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getVisionOuc()))
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
						
			if(ValidationUtil.isValid(vObject.getOfficeAccount()))
				strAudit.append(vObject.getOfficeAccount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getGlEnrichId()))
				strAudit.append(vObject.getGlEnrichId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(ValidationUtil.isValid(vObject.getCurrency()))
				strAudit.append(vObject.getCurrency().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			strAudit.append(vObject.getFinDlyGroupSelectionStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFinDlyGroupSelectionStatus());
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "FinDlyGrpSelections";
		serviceDesc = CommonUtils.getResourceManger().getString("finDlyGrpSelections");
		tableName = "FIN_DLY_GRP_SELECTIONS";
		childTableName = "FIN_DLY_GRP_SELECTIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}