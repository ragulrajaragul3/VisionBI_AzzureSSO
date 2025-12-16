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
import com.vision.vb.LeBookOffsetsVb;
import com.vision.vb.LeBookVb;

public class LeBookOffsetsDao extends AbstractDao<LeBookOffsetsVb> {
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "LeBook";
		serviceDesc = "LE Book";
		tableName = "LE_BOOK";
		childTableName = "LE_BOOK_OFFSETS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				LeBookOffsetsVb leOffsetsVb = new LeBookOffsetsVb();
				leOffsetsVb.setCountry(rs.getString("COUNTRY"));
				leOffsetsVb.setLeBook(rs.getString("LE_BOOK"));
				leOffsetsVb.setOffsetType(rs.getInt("OFFSET_TYPE"));
				leOffsetsVb.setOffsetTypeNt(rs.getInt("OFFSET_TYPE_NT"));
				leOffsetsVb.setContractId(rs.getString("CONTRACT_ID"));
				leOffsetsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				leOffsetsVb.setBsGl(rs.getString("BS_GL"));
				leOffsetsVb.setPlGl(rs.getString("PL_GL"));
				leOffsetsVb.setVisionOuc(rs.getString("VISION_OUC"));
				leOffsetsVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				leOffsetsVb.setVisionSbu(rs.getString("VISION_SBU"));
				leOffsetsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				leOffsetsVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				leOffsetsVb.setRecordTypeNt(rs.getInt("RECORD_TYPE_NT"));
				leOffsetsVb.setRecordType(rs.getInt("RECORD_TYPE"));
				leOffsetsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				leOffsetsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				leOffsetsVb.setLebOffsetStatusNt(rs.getInt("LEB_OFFSET_STATUS_NT"));
				leOffsetsVb.setLebOffsetStatus(rs.getInt("LEB_OFFSET_STATUS"));
				leOffsetsVb.setDbStatus(rs.getInt("LEB_OFFSET_STATUS"));
				leOffsetsVb.setMaker(rs.getLong("MAKER"));
				leOffsetsVb.setVerifier(rs.getLong("VERIFIER"));
				leOffsetsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				leOffsetsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				leOffsetsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return leOffsetsVb;
			}
		};
		return mapper;
	}
	public List<LeBookOffsetsVb> getQueryResults(LeBookOffsetsVb dObj, int intStatus)
	{
		setServiceDefaults();
		Vector vect = new Vector();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.OFFSET_TYPE_NT, TAppr.OFFSET_TYPE," +
			"TAppr.CONTRACT_ID, TAppr.CUSTOMER_ID, TAppr.BS_GL," +
			"TAppr.PL_GL, TAppr.VISION_OUC, TAppr.VISION_SBU_AT, TAppr.VISION_SBU, TAppr.ACCOUNT_OFFICER, TAppr.OFFICE_ACCOUNT, TAppr.RECORD_TYPE_NT," +
			"TAppr.RECORD_TYPE, TAppr.LEB_OFFSET_STATUS_NT," +
			"TAppr.LEB_OFFSET_STATUS, TAppr.RECORD_INDICATOR_NT," +
			"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
			"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LE_BOOK_OFFSETS TAppr  ");
		
		String strWhereNotExists = new String( " Not Exists (Select 'X' From LE_BOOK_OFFSETS_PEND TPend  Where TPend.COUNTRY = TAppr.COUNTRY" +
			" And TPend.LE_BOOK = TAppr.LE_BOOK And TPend.OFFSET_TYPE = TAppr.OFFSET_TYPE) ");
		
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.OFFSET_TYPE_NT, TPend.OFFSET_TYPE," +
			"TPend.CONTRACT_ID, TPend.CUSTOMER_ID, TPend.BS_GL," +
			"TPend.PL_GL, TPend.VISION_OUC, TPend.VISION_SBU_AT, TPend.VISION_SBU, TPend.ACCOUNT_OFFICER, TPend.OFFICE_ACCOUNT, TPend.RECORD_TYPE_NT," +
			"TPend.RECORD_TYPE, TPend.LEB_OFFSET_STATUS_NT," +
			"TPend.LEB_OFFSET_STATUS, TPend.RECORD_INDICATOR_NT," +
			"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
			"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LE_BOOK_OFFSETS_PEND TPend ");
		try
		{

			logger.info("Forming Dynamic query ");

			//check if the column [LEB_OFFSET_STATUS] should be included in the query
			if (dObj.getLebOffsetStatus() != -1)
			{
				vect.addElement(new Integer(dObj.getLebOffsetStatus()));
				CommonUtils.addToQuery("TAppr.LEB_OFFSET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LEB_OFFSET_STATUS = ?", strBufPending);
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

			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				vect.addElement("%" + dObj.getAccountOfficer() + "%");
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_OFFICER LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				vect.addElement("%" + dObj.getOfficeAccount() + "%");
				CommonUtils.addToQuery("TAppr.OFFICE_ACCOUNT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OFFICE_ACCOUNT LIKE ?", strBufPending);
			}
			if (!"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				vect.addElement("%" + dObj.getVisionSbu() + "%");
				CommonUtils.addToQuery("TAppr.VISION_SBU LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU LIKE ?", strBufPending);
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
	public List<LeBookOffsetsVb> getQueryResultsForReview(LeBookOffsetsVb dObj, int intStatus){

		List<LeBookOffsetsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.OFFSET_TYPE_NT,TAppr.OFFSET_TYPE,TAppr.CONTRACT_ID,TAppr.OFFICE_ACCOUNT,TAppr.CUSTOMER_ID, " + 
			"TAppr.BS_GL,TAppr.PL_GL,TAppr.VISION_OUC,TAppr.VISION_SBU_AT,TAppr.VISION_SBU,TAppr.ACCOUNT_OFFICER, " + 
			"TAppr.RECORD_TYPE_NT,TAppr.RECORD_TYPE,TAppr.LEB_OFFSET_STATUS_NT,TAppr.LEB_OFFSET_STATUS, " + 
			"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS, " + 
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LE_BOOK_OFFSETS TAppr " + 
			"Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?  And TAppr.OFFSET_TYPE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY,TPend.LE_BOOK, " + 
			"TPend.OFFSET_TYPE_NT,TPend.OFFSET_TYPE,TPend.CONTRACT_ID,TPend.OFFICE_ACCOUNT,TPend.CUSTOMER_ID, " + 
			"TPend.BS_GL,TPend.PL_GL,TPend.VISION_OUC,TPend.VISION_SBU_AT,TPend.VISION_SBU,TPend.ACCOUNT_OFFICER, " + 
			"TPend.RECORD_TYPE_NT,TPend.RECORD_TYPE,TPend.LEB_OFFSET_STATUS_NT,TPend.LEB_OFFSET_STATUS, " + 
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS, " + 
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From LE_BOOK_OFFSETS_PEND TPend " + 
			"Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ?  And TPend.OFFSET_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new Integer(dObj.getOffsetType());	//[OFFSET_TYPE]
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
	public void setPendingRecordCount(LeBookVb objectTemp) {
		final int intKeyFieldsCount = 2;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From LE_BOOK_OFFSETS_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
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
	public void setOffsetRecordCount(LeBookVb objectTemp) {
		final int intKeyFieldsCount = 2;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
			" From LE_BOOK_OFFSETS TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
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
	@Override
	protected List<LeBookOffsetsVb> selectApprovedRecord(LeBookOffsetsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<LeBookOffsetsVb> doSelectPendingRecord(LeBookOffsetsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected int getStatus(LeBookOffsetsVb records){return records.getLebOffsetStatus();}

	@Override
	protected void setStatus(LeBookOffsetsVb vObject,int status){vObject.setLebOffsetStatus(status);}

	@Override
	protected int doInsertionAppr(LeBookOffsetsVb vObject){
		String query = "Insert Into LE_BOOK_OFFSETS( " + 
		"COUNTRY, LE_BOOK, OFFSET_TYPE_NT, OFFSET_TYPE, CONTRACT_ID, OFFICE_ACCOUNT, CUSTOMER_ID, " + 
			" BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, RECORD_TYPE_NT, " + 
			" RECORD_TYPE, LEB_OFFSET_STATUS_NT, LEB_OFFSET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetTypeNt(),
			 vObject.getOffsetType(), vObject.getContractId(), vObject.getOfficeAccount(), vObject.getCustomerId(),
			 vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), vObject.getVisionSbuAt(),
			 vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(),
			 vObject.getRecordType(), vObject.getLebOffsetStatusNt(), vObject.getLebOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(LeBookOffsetsVb vObject){
		String query = "Insert Into LE_BOOK_OFFSETS_PEND( " + 
		"COUNTRY, LE_BOOK, OFFSET_TYPE_NT, OFFSET_TYPE, CONTRACT_ID, OFFICE_ACCOUNT, CUSTOMER_ID, " + 
			" BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, RECORD_TYPE_NT, " + 
			" RECORD_TYPE, LEB_OFFSET_STATUS_NT, LEB_OFFSET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetTypeNt(),
			 vObject.getOffsetType(), vObject.getContractId(), vObject.getOfficeAccount(), vObject.getCustomerId(),
			 vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), vObject.getVisionSbuAt(),
			 vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(),
			 vObject.getRecordType(), vObject.getLebOffsetStatusNt(), vObject.getLebOffsetStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(LeBookOffsetsVb vObject){
		String query = "Insert Into LE_BOOK_OFFSETS_PEND( " + 
		"COUNTRY, LE_BOOK, OFFSET_TYPE_NT, OFFSET_TYPE, CONTRACT_ID, OFFICE_ACCOUNT, CUSTOMER_ID, " + 
			" BS_GL, PL_GL, VISION_OUC, VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, RECORD_TYPE_NT, " + 
			" RECORD_TYPE, LEB_OFFSET_STATUS_NT, LEB_OFFSET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, " + 
			" MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetTypeNt(), 
			 vObject.getOffsetType(), vObject.getContractId(), vObject.getOfficeAccount(), vObject.getCustomerId(), 
			 vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), vObject.getVisionSbuAt(), 
			 vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(), 
			 vObject.getRecordType(), vObject.getLebOffsetStatusNt(), vObject.getLebOffsetStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(LeBookOffsetsVb vObject){
		String query = "Update LE_BOOK_OFFSETS Set " + 
		"OFFSET_TYPE_NT = ?, CONTRACT_ID = ?, OFFICE_ACCOUNT = ?, CUSTOMER_ID = ?, BS_GL = ?, " + 
		" PL_GL = ?, VISION_OUC = ?, VISION_SBU_AT = ?, VISION_SBU = ?, ACCOUNT_OFFICER = ?, " + 
		" RECORD_TYPE_NT = ?, RECORD_TYPE = ?, LEB_OFFSET_STATUS_NT = ?, LEB_OFFSET_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? And LE_BOOK = ? And OFFSET_TYPE = ? ";

		Object args[] = {vObject.getOffsetTypeNt(), vObject.getContractId(), vObject.getOfficeAccount(),
		vObject.getCustomerId(), vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(),
		vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(),
		vObject.getRecordType(), vObject.getLebOffsetStatusNt(), vObject.getLebOffsetStatus(),
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(),	vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(LeBookOffsetsVb vObject){
		String query = "Update LE_BOOK_OFFSETS_PEND Set " + 
		"OFFSET_TYPE_NT = ?, CONTRACT_ID = ?, OFFICE_ACCOUNT = ?, CUSTOMER_ID = ?, BS_GL = ?, " +
		"PL_GL = ?, VISION_OUC = ?, VISION_SBU_AT = ?, VISION_SBU = ?, ACCOUNT_OFFICER = ?, " +
		"RECORD_TYPE_NT = ?, RECORD_TYPE = ?, LEB_OFFSET_STATUS_NT = ?, LEB_OFFSET_STATUS = ?, " +
		"RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " +
		"DATE_LAST_MODIFIED = GetDate() Where COUNTRY = ? And LE_BOOK = ? And OFFSET_TYPE = ? ";
		Object args[] = {vObject.getOffsetTypeNt(), vObject.getContractId(), vObject.getOfficeAccount(), 
		vObject.getCustomerId(), vObject.getBsGl(), vObject.getPlGl(), vObject.getVisionOuc(), 
		vObject.getVisionSbuAt(), vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(), 
		vObject.getRecordType(), vObject.getLebOffsetStatusNt(), vObject.getLebOffsetStatus(),
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetType()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(LeBookOffsetsVb vObject){
		String query = "Delete From LE_BOOK_OFFSETS Where " + 
		"COUNTRY = ? AND LE_BOOK = ? AND OFFSET_TYPE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetType()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(LeBookOffsetsVb vObject){
		String query = "Delete From LE_BOOK_OFFSETS_PEND Where " + 
		"COUNTRY = ? AND LE_BOOK = ? AND OFFSET_TYPE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getOffsetType()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(LeBookOffsetsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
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
	protected String getAuditString(LeBookOffsetsVb vObject)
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

			strAudit.append(vObject.getOffsetTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOffsetType());
			strAudit.append("!|#");
			if(vObject.getContractId() != null)
				strAudit.append(vObject.getContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOfficeAccount() != null)
				strAudit.append(vObject.getOfficeAccount().trim());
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

			strAudit.append(vObject.getVisionSbuAt());
			strAudit.append("!|#");
			if(vObject.getVisionSbu() != null)
				strAudit.append(vObject.getVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountOfficer() != null)
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRecordTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordType());
			strAudit.append("!|#");
			strAudit.append(vObject.getLebOffsetStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getLebOffsetStatus());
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