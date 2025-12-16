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
import com.vision.vb.LegalVehiclesVb;
import com.vision.vb.LvOffsetsVb;

public class LvOffsetsDao extends AbstractDao<LvOffsetsVb> {
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "LegalVehicles";
		serviceDesc = "Legal Vehicles";
		tableName = "LEGAL_VEHICLES";
		childTableName = "LV_OFFSETS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LvOffsetsVb lvOffsetsVb = new LvOffsetsVb();
				lvOffsetsVb.setLegalVehicle(rs.getString("LEGAL_VEHICLE"));
				lvOffsetsVb.setOffsetTypeNt(rs.getInt("OFFSET_TYPE_NT"));
				lvOffsetsVb.setOffsetType(rs.getInt("OFFSET_TYPE"));
				lvOffsetsVb.setCountry(rs.getString("COUNTRY"));
				lvOffsetsVb.setLeBook(rs.getString("LE_BOOK"));
				lvOffsetsVb.setContractId(rs.getString("CONTRACT_ID"));
				lvOffsetsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				lvOffsetsVb.setBsGl(rs.getString("BS_GL"));
				lvOffsetsVb.setPlGl(rs.getString("PL_GL"));
				lvOffsetsVb.setVisionOuc(rs.getString("VISION_OUC"));
				lvOffsetsVb.setRecordTypeNt(rs.getInt("RECORD_TYPE_NT"));
				lvOffsetsVb.setRecordType(rs.getInt("RECORD_TYPE"));
				lvOffsetsVb.setLvOffsetStatusNt(rs.getInt("LV_OFFSET_STATUS_NT"));
				lvOffsetsVb.setLvOffsetStatus(rs.getInt("LV_OFFSET_STATUS"));
				lvOffsetsVb.setDbStatus(rs.getInt("LV_OFFSET_STATUS"));
				lvOffsetsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				lvOffsetsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				lvOffsetsVb.setMaker(rs.getInt("MAKER"));
				lvOffsetsVb.setVerifier(rs.getInt("VERIFIER"));
				lvOffsetsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				lvOffsetsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				lvOffsetsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return lvOffsetsVb;
			}
		};
		return mapper;
	}
	public List<LvOffsetsVb> getQueryResults(LvOffsetsVb dObj, int intStatus)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.LEGAL_VEHICLE,TAppr.OFFSET_TYPE_NT, " +
			"TAppr.OFFSET_TYPE,TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CONTRACT_ID,TAppr.CUSTOMER_ID, " +
			"TAppr.BS_GL,TAppr.PL_GL,TAppr.VISION_OUC,TAppr.RECORD_TYPE_NT,TAppr.RECORD_TYPE, " +
			"TAppr.LV_OFFSET_STATUS_NT,TAppr.LV_OFFSET_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " +
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " +
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From LV_OFFSETS TAppr");
		
		String strWhereNotExists = new String( " Not Exists (Select 'X' From LV_OFFSETS_PEND TPend Where " + 
			"TAppr.LEGAL_VEHICLE = TPend.LEGAL_VEHICLE " + 
			"And TAppr.OFFSET_TYPE = TPend.OFFSET_TYPE) ");
		
		StringBuffer strBufPending = new StringBuffer("Select TPend.LEGAL_VEHICLE,TPend.OFFSET_TYPE_NT, " + 
			"TPend.OFFSET_TYPE,TPend.COUNTRY,TPend.LE_BOOK,TPend.CONTRACT_ID,TPend.CUSTOMER_ID, " + 
			"TPend.BS_GL,TPend.PL_GL,TPend.VISION_OUC,TPend.RECORD_TYPE_NT,TPend.RECORD_TYPE, " + 
			"TPend.LV_OFFSET_STATUS_NT,TPend.LV_OFFSET_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From LV_OFFSETS_PEND TPend ");
		try
		{

			logger.info("Forming Dynamic query ");

			//check if the column [LV_OFFSET_STATUS] should be included in the query
			if (dObj.getLvOffsetStatus() != -1)
			{
				vect.addElement(new Integer(dObj.getLvOffsetStatus()));
				CommonUtils.addToQuery("TAppr.LV_OFFSET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LV_OFFSET_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getLegalVehicle()))
			{
				vect.addElement("%" + dObj.getLegalVehicle().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.LEGAL_VEHICLE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.LEGAL_VEHICLE) like ?", strBufPending);
			}
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				vect.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY LIKE ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				vect.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [OFFSET_TYPE] should be included in the query
			if (dObj.getOffsetType() != -1)
			{
				vect.addElement(new Integer(dObj.getOffsetType()));
				CommonUtils.addToQuery("TAppr.OFFSET_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OFFSET_TYPE = ?", strBufPending);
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

			//check if the column [PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGl()))
			{
				vect.addElement("%" + dObj.getPlGl() + "%");
				CommonUtils.addToQuery("TAppr.PL_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PL_GL LIKE ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				vect.addElement("%" + dObj.getVisionOuc() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}

			//check if the column [RECORD_TYPE] should be included in the query
			if (dObj.getRecordType() != -1)
			{
				vect.addElement(new Integer(dObj.getRecordType()));
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECORD_TYPE = ?", strBufPending);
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

			
			String orderBy = " Order By COUNTRY, LE_BOOK Desc, OFFSET_TYPE";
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
	public List<LvOffsetsVb> getQueryResultsForReview(LvOffsetsVb dObj, int intStatus){

		List<LvOffsetsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.LEGAL_VEHICLE,TAppr.OFFSET_TYPE_NT, " + 
			"TAppr.OFFSET_TYPE,TAppr.COUNTRY,TAppr.LE_BOOK,TAppr.CONTRACT_ID,TAppr.CUSTOMER_ID, " + 
			"TAppr.BS_GL,TAppr.PL_GL,TAppr.VISION_OUC,TAppr.RECORD_TYPE_NT,TAppr.RECORD_TYPE, " + 
			"TAppr.LV_OFFSET_STATUS_NT,TAppr.LV_OFFSET_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR, " + 
			"TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LV_OFFSETS TAppr Where TAppr.LEGAL_VEHICLE = ?  And TAppr.OFFSET_TYPE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.LEGAL_VEHICLE,TPend.OFFSET_TYPE_NT, " + 
			"TPend.OFFSET_TYPE,TPend.COUNTRY,TPend.LE_BOOK,TPend.CONTRACT_ID,TPend.CUSTOMER_ID, " + 
			"TPend.BS_GL,TPend.PL_GL,TPend.VISION_OUC,TPend.RECORD_TYPE_NT,TPend.RECORD_TYPE, " + 
			"TPend.LV_OFFSET_STATUS_NT,TPend.LV_OFFSET_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR, " + 
			"TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LV_OFFSETS_PEND TPend Where TPend.LEGAL_VEHICLE = ?  And TPend.OFFSET_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getLegalVehicle());	//[LEGAL_VEHICLE]
		objParams[1] = new Integer(dObj.getOffsetType());	//[OFFSET_TYPE]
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
	public void setPendingRecordCount(LegalVehiclesVb objectTemp) {
		final int intKeyFieldsCount = 1;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From LV_OFFSETS_PEND TPend Where TPend.LEGAL_VEHICLE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getLegalVehicle());//[LEGAL_VEHICLE]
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
	public void setOffsetRecordCount(LegalVehiclesVb objectTemp) {
		final int intKeyFieldsCount = 1;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From LV_OFFSETS TAppr Where TAppr.LEGAL_VEHICLE = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getLegalVehicle());//[LEGAL_VEHICLE]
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
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));

		}
	}
	@Override
	protected List<LvOffsetsVb> selectApprovedRecord(LvOffsetsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LvOffsetsVb> doSelectPendingRecord(LvOffsetsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(LvOffsetsVb records){return records.getLvOffsetStatus();}

	@Override
	protected void setStatus(LvOffsetsVb vObject,int status){vObject.setLvOffsetStatus(status);}

	@Override
	protected int doInsertionAppr(LvOffsetsVb vObject){
		String query = "Insert Into LV_OFFSETS( " + 
			"LEGAL_VEHICLE, OFFSET_TYPE_NT, OFFSET_TYPE, COUNTRY, LE_BOOK, CONTRACT_ID, CUSTOMER_ID, " + 
			" BS_GL, PL_GL, VISION_OUC, RECORD_TYPE_NT, RECORD_TYPE, LV_OFFSET_STATUS_NT, LV_OFFSET_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getOffsetTypeNt(), vObject.getOffsetType(),
			 vObject.getCountry(), vObject.getLeBook(), vObject.getContractId(), vObject.getCustomerId(),
			 vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), vObject.getRecordTypeNt(),
			 vObject.getRecordType(), vObject.getLvOffsetStatusNt(), vObject.getLvOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LvOffsetsVb vObject){
		String query = "Insert Into LV_OFFSETS_PEND( " + 
			"LEGAL_VEHICLE, OFFSET_TYPE_NT, OFFSET_TYPE, COUNTRY, LE_BOOK, CONTRACT_ID, CUSTOMER_ID, " + 
			" BS_GL, PL_GL, VISION_OUC, RECORD_TYPE_NT, RECORD_TYPE, LV_OFFSET_STATUS_NT, LV_OFFSET_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getLegalVehicle(), vObject.getOffsetTypeNt(), vObject.getOffsetType(),
			 vObject.getCountry(), vObject.getLeBook(), vObject.getContractId(), vObject.getCustomerId(),
			 vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), vObject.getRecordTypeNt(),
			 vObject.getRecordType(), vObject.getLvOffsetStatusNt(), vObject.getLvOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(LvOffsetsVb vObject){
		String query = "Insert Into LV_OFFSETS_PEND( " + 
			"LEGAL_VEHICLE, OFFSET_TYPE_NT, OFFSET_TYPE, COUNTRY, LE_BOOK, CONTRACT_ID, CUSTOMER_ID, " + 
			" BS_GL, PL_GL, VISION_OUC, RECORD_TYPE_NT, RECORD_TYPE, LV_OFFSET_STATUS_NT, LV_OFFSET_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getLegalVehicle(), vObject.getOffsetTypeNt(), vObject.getOffsetType(), 
			 vObject.getCountry(), vObject.getLeBook(), vObject.getContractId(), vObject.getCustomerId(), 
			 vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), vObject.getRecordTypeNt(), 
			 vObject.getRecordType(), vObject.getLvOffsetStatusNt(), vObject.getLvOffsetStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(LvOffsetsVb vObject){
		String query = "Update LV_OFFSETS Set " + 
		"OFFSET_TYPE_NT = ?, COUNTRY = ?, LE_BOOK = ?, CONTRACT_ID = ?, CUSTOMER_ID = ?, BS_GL = ?, " + 
		" PL_GL = ?, VISION_OUC = ?, RECORD_TYPE_NT = ?, RECORD_TYPE = ?, LV_OFFSET_STATUS_NT = ?, " + 
		" LV_OFFSET_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, " + 
		" VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where LEGAL_VEHICLE = ? " +
		" And OFFSET_TYPE = ? ";

		Object args[] = {vObject.getOffsetTypeNt(), vObject.getCountry(), vObject.getLeBook(),
		 vObject.getContractId(), vObject.getCustomerId(), vObject.getBsGl(), vObject.getPlGl(),
		 vObject.getVisionOuc(), vObject.getRecordTypeNt(), vObject.getRecordType(), vObject.getLvOffsetStatusNt(),
		 vObject.getLvOffsetStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getLegalVehicle(), vObject.getOffsetType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LvOffsetsVb vObject){
		String query = "Update LV_OFFSETS_PEND Set " + 
		"OFFSET_TYPE_NT = ?, COUNTRY = ?, LE_BOOK = ?, CONTRACT_ID = ?, CUSTOMER_ID = ?, BS_GL = ?,"+
		"PL_GL = ?, VISION_OUC = ?, RECORD_TYPE_NT = ?, RECORD_TYPE = ?, LV_OFFSET_STATUS_NT = ?,"+
		"LV_OFFSET_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		" Where LEGAL_VEHICLE = ? " +
		" And OFFSET_TYPE = ? ";

		Object args[] = {vObject.getOffsetTypeNt(), vObject.getCountry(), vObject.getLeBook(), 
		vObject.getContractId(), vObject.getCustomerId(), vObject.getBsGl(), vObject.getPlGl(), 
		vObject.getVisionOuc(), vObject.getRecordTypeNt(), vObject.getRecordType(), vObject.getLvOffsetStatusNt(), 
		vObject.getLvOffsetStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getLegalVehicle(), vObject.getOffsetType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(LvOffsetsVb vObject){
		String query = "Delete From LV_OFFSETS Where " + 
		"LEGAL_VEHICLE = ? AND OFFSET_TYPE = ? " ;
		Object args[] = {vObject.getLegalVehicle(), vObject.getOffsetType()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LvOffsetsVb vObject){
		String query = "Delete From LV_OFFSETS_PEND Where " + 
		"LEGAL_VEHICLE = ? AND OFFSET_TYPE = ? " ;
		Object args[] = {vObject.getLegalVehicle(), vObject.getOffsetType()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LvOffsetsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " LEGAL_VEHICLE:" + vObject.getLegalVehicle();
			strErrMsg =  strErrMsg + " OFFSET_TYPE:" + vObject.getOffsetType();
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
	protected String getAuditString(LvOffsetsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getLegalVehicle() != null)
				strAudit.append(vObject.getLegalVehicle().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOffsetTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOffsetType());
			strAudit.append("!|#");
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

			if(vObject.getContractId() != null)
				strAudit.append(vObject.getContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerId() != null)
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBsGl() != null)
				strAudit.append(vObject.getBsGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGl() != null)
				strAudit.append(vObject.getPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRecordTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordType());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvOffsetStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLvOffsetStatus());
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