package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;


import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlAttributesVb;

public class FrlAttributesDao extends AbstractDao<FrlAttributesVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlAttributesVb frlAttributesVb = new FrlAttributesVb();
				frlAttributesVb.setFrlAttributeLevel(rs.getString("FRL_ATTRIBUTE_LEVEL"));
				frlAttributesVb.setFrlAttribute(rs.getString("FRL_ATTRIBUTE"));
				frlAttributesVb.setFrlAttrDescription(rs.getString("FRL_ATTRIBUTE_DESCRIPTION"));
				frlAttributesVb.setFrlAttrShortDesc(rs.getString("FRL_ATTRIBUTE_SHORT_DESC"));
				frlAttributesVb.setFrlAttrTypeNt(rs.getInt("FRL_ATTRIBUTE_TYPE_NT"));
				frlAttributesVb.setFrlAttrType(rs.getInt("FRL_ATTRIBUTE_TYPE"));
				frlAttributesVb.setFrlAttrStatusNt(rs.getInt("FRL_ATTRIBUTE_STATUS_NT"));
				frlAttributesVb.setFrlAttrStatus(rs.getInt("FRL_ATTRIBUTE_STATUS"));
				frlAttributesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlAttributesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlAttributesVb.setMaker(rs.getInt("MAKER"));
				frlAttributesVb.setVerifier(rs.getInt("VERIFIER"));
				frlAttributesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlAttributesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlAttributesVb.setDateCreation(rs.getString("DATE_CREATION"));				
				return frlAttributesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlAttributesVb frlAttributesVb = new FrlAttributesVb();
				frlAttributesVb.setFrlAttributeLevel(rs.getString("FRL_ATTRIBUTE_LEVEL"));
				frlAttributesVb.setFrlAttributeLevelDesc(rs.getString("FRL_ATTR_LEVEL_DESC"));
				frlAttributesVb.setFrlAttribute(rs.getString("FRL_ATTRIBUTE"));
				frlAttributesVb.setFrlAttrDescription(rs.getString("FRL_ATTRIBUTE_DESCRIPTION"));
				frlAttributesVb.setFrlAttrShortDesc(rs.getString("FRL_ATTRIBUTE_SHORT_DESC"));
				frlAttributesVb.setFrlAttrTypeNt(rs.getInt("FRL_ATTRIBUTE_TYPE_NT"));
				frlAttributesVb.setFrlAttrType(rs.getInt("FRL_ATTRIBUTE_TYPE"));
				frlAttributesVb.setFrlAttrStatusNt(rs.getInt("FRL_ATTRIBUTE_STATUS_NT"));
				frlAttributesVb.setFrlAttrStatus(rs.getInt("FRL_ATTRIBUTE_STATUS"));
				frlAttributesVb.setDbStatus(rs.getInt("FRL_ATTRIBUTE_STATUS"));
				frlAttributesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlAttributesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlAttributesVb.setMaker(rs.getInt("MAKER"));
				frlAttributesVb.setVerifier(rs.getInt("VERIFIER"));
				frlAttributesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlAttributesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlAttributesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlAttributesVb;
			}
		};
		return mapper;
	}

	public List<FrlAttributesVb> getQueryPopupResults(FrlAttributesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FRL_ATTRIBUTE_LEVEL," +
				"TAppr.FRL_ATTRIBUTE, TAppr.FRL_ATTRIBUTE_DESCRIPTION," +
				"TAppr.FRL_ATTRIBUTE_SHORT_DESC, TAppr.FRL_ATTRIBUTE_TYPE_NT," +
				"TAppr.FRL_ATTRIBUTE_TYPE, TAppr.FRL_ATTRIBUTE_STATUS_NT," +
				"TAppr.FRL_ATTRIBUTE_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From FRL_ATTRIBUTES TAppr ");
			String strWhereNotExists = new String( "Not Exists (Select * From FRL_ATTRIBUTES_PEND TPend" +
				" Where TPend.FRL_ATTRIBUTE = TAppr.FRL_ATTRIBUTE) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.FRL_ATTRIBUTE_LEVEL," +
				"TPend.FRL_ATTRIBUTE, TPend.FRL_ATTRIBUTE_DESCRIPTION," +
				"TPend.FRL_ATTRIBUTE_SHORT_DESC, TPend.FRL_ATTRIBUTE_TYPE_NT," +
				"TPend.FRL_ATTRIBUTE_TYPE, TPend.FRL_ATTRIBUTE_STATUS_NT," +
				"TPend.FRL_ATTRIBUTE_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'DD/MM/RRRR HH24:MI:SS') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'DD/MM/RRRR HH24:MI:SS') DATE_CREATION" +
				" From FRL_ATTRIBUTES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getFrlAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getFrlAttributeLevel()))
			{
				params.addElement(dObj.getFrlAttributeLevel());
				CommonUtils.addToQuery("TAppr.FRL_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute()))
			{
				params.addElement("%" + dObj.getFrlAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttrDescription()))
			{
				params.addElement("%" + dObj.getFrlAttrDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttrShortDesc()))
			{
				params.addElement("%" + dObj.getFrlAttrShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_SHORT_DESC) like ?", strBufPending);
			}
			if (dObj.getFrlAttrType() !=-1)
			{
				params.addElement(dObj.getFrlAttrType());
				CommonUtils.addToQuery("TAppr.FRL_ATTRIBUTE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_ATTRIBUTE_TYPE = ?", strBufPending);
			}
			if (dObj.getFrlAttrStatus() != -1)
			{
				params.addElement(dObj.getFrlAttrStatus());
				CommonUtils.addToQuery("TAppr.FRL_ATTRIBUTE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_ATTRIBUTE_STATUS = ?", strBufPending);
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

		String orderBy = " Order By FRL_ATTRIBUTE ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<FrlAttributesVb> getQueryResults(FrlAttributesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FRL_ATTRIBUTE_LEVEL, (select FRL_ATTRIBUTE_LEVEL_DESC from FRL_ATTRIBUTE_LEVELS where FRL_ATTRIBUTE_LEVEL = TAppr.FRL_ATTRIBUTE_LEVEL) as FRL_ATTR_LEVEL_DESC," + 
			"TAppr.FRL_ATTRIBUTE,TAppr.FRL_ATTRIBUTE_DESCRIPTION,TAppr.FRL_ATTRIBUTE_SHORT_DESC, " + 
			"TAppr.FRL_ATTRIBUTE_TYPE_NT,TAppr.FRL_ATTRIBUTE_TYPE,TAppr.FRL_ATTRIBUTE_STATUS_NT, " + 
			"TAppr.FRL_ATTRIBUTE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FRL_ATTRIBUTES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From FRL_ATTRIBUTES_PEND TPend Where " + 
			"TAppr.FRL_ATTRIBUTE = TPend.FRL_ATTRIBUTE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.FRL_ATTRIBUTE_LEVEL, (select FRL_ATTRIBUTE_LEVEL_DESC from FRL_ATTRIBUTE_LEVELS where FRL_ATTRIBUTE_LEVEL = TPend.FRL_ATTRIBUTE_LEVEL) as FRL_ATTR_LEVEL_DESC," + 
			"TPend.FRL_ATTRIBUTE,TPend.FRL_ATTRIBUTE_DESCRIPTION,TPend.FRL_ATTRIBUTE_SHORT_DESC, " + 
			"TPend.FRL_ATTRIBUTE_TYPE_NT,TPend.FRL_ATTRIBUTE_TYPE,TPend.FRL_ATTRIBUTE_STATUS_NT, " + 
			"TPend.FRL_ATTRIBUTE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FRL_ATTRIBUTES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getFrlAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getFrlAttributeLevel()))
			{
				params.addElement(dObj.getFrlAttributeLevel());
				CommonUtils.addToQuery("TAppr.FRL_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttribute()))
			{
				params.addElement("%" + dObj.getFrlAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttrDescription()))
			{
				params.addElement("%" + dObj.getFrlAttrDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFrlAttrShortDesc()))
			{
				params.addElement("%" + dObj.getFrlAttrShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.FRL_ATTRIBUTE_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.FRL_ATTRIBUTE_SHORT_DESC) like ?", strBufPending);
			}
			if (dObj.getFrlAttrType() !=-1)
			{
				params.addElement(dObj.getFrlAttrType());
				CommonUtils.addToQuery("TAppr.FRL_ATTRIBUTE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_ATTRIBUTE_TYPE = ?", strBufPending);
			}
			if (dObj.getFrlAttrStatus() != -1)
			{
				params.addElement(dObj.getFrlAttrStatus());
				CommonUtils.addToQuery("TAppr.FRL_ATTRIBUTE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_ATTRIBUTE_STATUS = ?", strBufPending);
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

			String orderBy = " Order By FRL_ATTRIBUTE";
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
	public List<FrlAttributesVb> getPendingRecordsByAttrLevel(FrlAttributeLevelsVb dObj){

		List<FrlAttributesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_ATTRIBUTE_LEVEL, (select FRL_ATTRIBUTE_LEVEL_DESC from FRL_ATTRIBUTE_LEVELS where FRL_ATTRIBUTE_LEVEL = TPend.FRL_ATTRIBUTE_LEVEL) as FRL_ATTR_LEVEL_DESC," + 
				"TPend.FRL_ATTRIBUTE,TPend.FRL_ATTRIBUTE_DESCRIPTION,TPend.FRL_ATTRIBUTE_SHORT_DESC, " + 
				"TPend.FRL_ATTRIBUTE_TYPE_NT,TPend.FRL_ATTRIBUTE_TYPE,TPend.FRL_ATTRIBUTE_STATUS_NT, " + 
				"TPend.FRL_ATTRIBUTE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
				"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_ATTRIBUTES_PEND TPend " + 
				"Where TPend.FRL_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlAttributeLevel());	//[PRODUCT_ATTRIBUTE]
		try
		{
			logger.info("Executing pending query");
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));
			return null;
		}
	}
	public List<FrlAttributesVb> getQueryResultsForReview(FrlAttributesVb dObj, int intStatus){

		List<FrlAttributesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.FRL_ATTRIBUTE_LEVEL, (select FRL_ATTRIBUTE_LEVEL_DESC from FRL_ATTRIBUTE_LEVELS where FRL_ATTRIBUTE_LEVEL = TAppr.FRL_ATTRIBUTE_LEVEL) as FRL_ATTR_LEVEL_DESC," + 
			"TAppr.FRL_ATTRIBUTE,TAppr.FRL_ATTRIBUTE_DESCRIPTION,TAppr.FRL_ATTRIBUTE_SHORT_DESC, " + 
			"TAppr.FRL_ATTRIBUTE_TYPE_NT,TAppr.FRL_ATTRIBUTE_TYPE,TAppr.FRL_ATTRIBUTE_STATUS_NT, " + 
			"TAppr.FRL_ATTRIBUTE_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_ATTRIBUTES TAppr " + 
			"Where TAppr.FRL_ATTRIBUTE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.FRL_ATTRIBUTE_LEVEL, (select FRL_ATTRIBUTE_LEVEL_DESC from FRL_ATTRIBUTE_LEVELS where FRL_ATTRIBUTE_LEVEL = TPend.FRL_ATTRIBUTE_LEVEL) as FRL_ATTR_LEVEL_DESC," + 
			"TPend.FRL_ATTRIBUTE,TPend.FRL_ATTRIBUTE_DESCRIPTION,TPend.FRL_ATTRIBUTE_SHORT_DESC, " + 
			"TPend.FRL_ATTRIBUTE_TYPE_NT,TPend.FRL_ATTRIBUTE_TYPE,TPend.FRL_ATTRIBUTE_STATUS_NT, " + 
			"TPend.FRL_ATTRIBUTE_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FRL_ATTRIBUTES_PEND TPend " + 
			"Where TPend.FRL_ATTRIBUTE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlAttribute());	//[FRL_ATTRIBUTE]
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
	protected List<FrlAttributesVb> selectApprovedRecord(FrlAttributesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FrlAttributesVb> doSelectPendingRecord(FrlAttributesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "FrlAttributes";
		serviceDesc = CommonUtils.getResourceManger().getString("frlAttributeLevels");
		tableName = "FRL_ATTRIBUTES";
		childTableName = "FRL_ATTRIBUTES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(FrlAttributesVb records){return records.getFrlAttrStatus();}

	@Override
	protected void setStatus(FrlAttributesVb vObject,int status){vObject.setFrlAttrStatus(status);}

	@Override
	protected int doInsertionAppr(FrlAttributesVb vObject){
		String query = "Insert Into FRL_ATTRIBUTES( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION, FRL_ATTRIBUTE_SHORT_DESC, " + 
			" FRL_ATTRIBUTE_TYPE_NT, FRL_ATTRIBUTE_TYPE, FRL_ATTRIBUTE_STATUS_NT, FRL_ATTRIBUTE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttribute(),
			 vObject.getFrlAttrDescription(), vObject.getFrlAttrShortDesc(), vObject.getFrlAttrTypeNt(),
			 vObject.getFrlAttrType(), vObject.getFrlAttrStatusNt(), vObject.getFrlAttrStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FrlAttributesVb vObject){
		String query = "Insert Into FRL_ATTRIBUTES_PEND( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION, FRL_ATTRIBUTE_SHORT_DESC, " + 
			" FRL_ATTRIBUTE_TYPE_NT, FRL_ATTRIBUTE_TYPE, FRL_ATTRIBUTE_STATUS_NT, FRL_ATTRIBUTE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttribute(),
			 vObject.getFrlAttrDescription(), vObject.getFrlAttrShortDesc(), vObject.getFrlAttrTypeNt(),
			 vObject.getFrlAttrType(), vObject.getFrlAttrStatusNt(), vObject.getFrlAttrStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUplRecord(FrlAttributesVb vObject){
		String query = "Insert Into FRL_ATTRIBUTES_UPL( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION, FRL_ATTRIBUTE_SHORT_DESC, " + 
			" FRL_ATTRIBUTE_TYPE_NT, FRL_ATTRIBUTE_TYPE, FRL_ATTRIBUTE_STATUS_NT, FRL_ATTRIBUTE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttribute(),
			 vObject.getFrlAttrDescription(), vObject.getFrlAttrShortDesc(), vObject.getFrlAttrTypeNt(),
			 vObject.getFrlAttrType(), vObject.getFrlAttrStatusNt(), vObject.getFrlAttrStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FrlAttributesVb vObject){
		String query = "Insert Into FRL_ATTRIBUTES_PEND( " + 
		"FRL_ATTRIBUTE_LEVEL, FRL_ATTRIBUTE, FRL_ATTRIBUTE_DESCRIPTION, FRL_ATTRIBUTE_SHORT_DESC, " + 
			" FRL_ATTRIBUTE_TYPE_NT, FRL_ATTRIBUTE_TYPE, FRL_ATTRIBUTE_STATUS_NT, FRL_ATTRIBUTE_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttribute(), 
			 vObject.getFrlAttrDescription(), vObject.getFrlAttrShortDesc(), vObject.getFrlAttrTypeNt(), 
			 vObject.getFrlAttrType(), vObject.getFrlAttrStatusNt(), vObject.getFrlAttrStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FrlAttributesVb vObject){
		String query = "Update FRL_ATTRIBUTES Set " + 
		"FRL_ATTRIBUTE_LEVEL = ?, FRL_ATTRIBUTE_DESCRIPTION = ?, FRL_ATTRIBUTE_SHORT_DESC = ?, " + 
		" FRL_ATTRIBUTE_TYPE_NT = ?, FRL_ATTRIBUTE_TYPE = ?, FRL_ATTRIBUTE_STATUS_NT = ?, FRL_ATTRIBUTE_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_ATTRIBUTE = ? ";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttrDescription(),
		 vObject.getFrlAttrShortDesc(), vObject.getFrlAttrTypeNt(), vObject.getFrlAttrType(),
		 vObject.getFrlAttrStatusNt(), vObject.getFrlAttrStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FrlAttributesVb vObject){
		String query = "Update FRL_ATTRIBUTES_PEND Set " + 
		"FRL_ATTRIBUTE_LEVEL = ?, FRL_ATTRIBUTE_DESCRIPTION = ?, FRL_ATTRIBUTE_SHORT_DESC = ?," +
		" FRL_ATTRIBUTE_TYPE_NT = ?, FRL_ATTRIBUTE_TYPE = ?, FRL_ATTRIBUTE_STATUS_NT = ?, FRL_ATTRIBUTE_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where FRL_ATTRIBUTE = ? ";

		Object args[] = {vObject.getFrlAttributeLevel(), vObject.getFrlAttrDescription(),  
		 vObject.getFrlAttrShortDesc(), vObject.getFrlAttrTypeNt(), vObject.getFrlAttrType(),  
		 vObject.getFrlAttrStatusNt(), vObject.getFrlAttrStatus(), vObject.getRecordIndicatorNt(),  
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getFrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	public int deleteUplRecord(FrlAttributeLevelsVb vObject){
		String query = "Delete From FRL_ATTRIBUTES_UPL Where FRL_ATTRIBUTE_LEVEL = ?" ;

		Object args[] = {vObject.getFrlAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteAllUplRecords(FrlAttributeLevelsVb vObject){
		String query = "Delete From FRL_ATTRIBUTES_UPL " ;

		return getJdbcTemplate().update(query);
	}
	@Override
	protected int doDeleteAppr(FrlAttributesVb vObject){
		String query = "Delete From FRL_ATTRIBUTES Where " + 
		"FRL_ATTRIBUTE = ? " ;

		Object args[] = {vObject.getFrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(FrlAttributesVb vObject){
		String query = "Delete From FRL_ATTRIBUTES_PEND Where " + 
		"FRL_ATTRIBUTE = ? " ;

		Object args[] = {vObject.getFrlAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(FrlAttributesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " FRL_ATTRIBUTE:" + vObject.getFrlAttribute();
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
	protected String getAuditString(FrlAttributesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getFrlAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getFrlAttribute() != null)
				strAudit.append(vObject.getFrlAttribute().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttrDescription() != null)
				strAudit.append(vObject.getFrlAttrDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getFrlAttrShortDesc() != null)
				strAudit.append(vObject.getFrlAttrShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFrlAttrTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlAttrType());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlAttrStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFrlAttrStatus());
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
	protected ExceptionCode doInsertApprRecordForNonTrans(FrlAttributesVb vObject) throws RuntimeCustomException {
		List<FrlAttributesVb> collTemp = null;
		strApproveOperation ="Add";
		strErrorDesc  = "";
		strCurrentOperation = "Add";
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null)
		{
			return getResultObject(Constants.ERRONEOUS_OPERATION);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 )
		{
			return getResultObject(Constants.DUPLICATE_KEY_INSERTION);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(intCurrentUserId);		
		retVal = doInsertionAppr(vObject);
		if(retVal != Constants.SUCCESSFUL_OPERATION)
		{
			return getResultObject(Constants.ERRONEOUS_OPERATION);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		return getResultObject(retVal);
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(FrlAttributesVb vObject) throws RuntimeCustomException {
		List<FrlAttributesVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		FrlAttributesVb vObjectLocal = null;
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectLocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
		vObject.setVerifier(intCurrentUserId);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		retVal = doUpdateAppr(vObject);
		if(retVal != Constants.SUCCESSFUL_OPERATION)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		exceptionCode = writeAuditLog(vObject, vObjectLocal);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}		
		return getResultObject(retVal);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(FrlAttributesVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<FrlAttributesVb> collTemp = null;
		FrlAttributesVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);

			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_INSERT);
				retVal = doUpdatePend(vObject);
			}else{
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doUpdatePend(vObject);
			}
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}else{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);

			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			//This is required for Audit Trail.
			if (collTemp.size() > 0){
				vObjectlocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
				vObject.setDateCreation(vObjectlocal.getDateCreation());
			}
		    vObject.setDateCreation(vObjectlocal.getDateCreation());
		 // Record is there in approved, but not in pending.  So add it to pending
		    vObject.setVerifier(0);
		    vObject.setRecordIndicator(Constants.STATUS_UPDATE);
		    retVal = doInsertionPendWithDc(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(FrlAttributesVb vObject) throws RuntimeCustomException{
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<FrlAttributesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		vObject.setMaker(intCurrentUserId);
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int staticDeletionFlag = getStatus(((ArrayList<FrlAttributesVb>)collTemp).get(0));
			if (staticDeletionFlag == Constants.PASSIVATE){
				logger.info("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			else
			{
				logger.info("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}

		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0){
			FrlAttributesVb vObjectLocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
			if (vObjectLocal.getRecordIndicator() == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}else{
			// Try inserting the record
			vObject.setVerifier(0);
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FrlAttributesVb vObject) throws RuntimeCustomException {
		List<FrlAttributesVb> collTemp = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		FrlAttributesVb vObjectlocal = null;
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(((ArrayList<FrlAttributesVb>)collTemp).get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete()){
			vObjectlocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
			vObjectlocal.setMaker(this.intCurrentUserId);
			vObject.setVerifier(this.intCurrentUserId);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			vObjectlocal.setVerifier(this.intCurrentUserId);
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObjectlocal, Constants.PASSIVATE);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			retVal = doUpdateAppr(vObjectlocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);

		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.isStaticDelete())
			exceptionCode = writeAuditLog(vObject,vObjectlocal);
		else{
			exceptionCode = writeAuditLog(null,vObject);
			vObject.setRecordIndicator(-1);
		}
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(FrlAttributesVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";
		FrlAttributesVb vObjectlocal = null;
		List<FrlAttributesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			vObjectlocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
			int intStaticDeletionFlag = getStatus(vObjectlocal);
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		else{
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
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
		    vObjectlocal=((ArrayList<FrlAttributesVb>)collTemp).get(0);
		    vObjectlocal.setDateCreation(vObject.getDateCreation());
		}
		vObjectlocal.setDateCreation(vObject.getDateCreation());
		vObjectlocal.setMaker(this.intCurrentUserId);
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
	
	public ExceptionCode doRejectRecord(FrlAttributesVb vObject)throws RuntimeCustomException {
		FrlAttributesVb vObjectlocal = null;
		List<FrlAttributesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if ("Bulk Rejection".equalsIgnoreCase(strCurrentOperation) != true){
			strErrorDesc  = "";
			strCurrentOperation = "Reject";
		}
		try {
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public ExceptionCode doApproveRecord(FrlAttributesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		FrlAttributesVb oldContents = null;
		FrlAttributesVb vObjectlocal = null;
		List<FrlAttributesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		strCurrentOperation = "Approve";
		if (strCurrentOperation.equalsIgnoreCase("Bulk Approval") != true){
			strErrorDesc  = "";
			strCurrentOperation = "Approve";
		}
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// See if such a pending request exists in the pending table
			vObject.setVerifier(this.intCurrentUserId);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}

			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = ((ArrayList<FrlAttributesVb>)collTemp).get(0);

			if (vObjectlocal.getMaker() == this.intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT){
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = ((ArrayList<FrlAttributesVb>)collTemp).get(0);
			}

			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){  // Add authorization
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(intCurrentUserId);
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}

				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				strApproveOperation = "Add";
			}else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_UPDATE){ // Modify authorization
			
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null || collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}	

				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					//retVal = doUpdateAppr(vObjectlocal, MISConstants.ACTIVATE);
					vObjectlocal.setVerifier(this.intCurrentUserId);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doUpdateAppr(vObjectlocal);
				}
				// Modify the existing contents of the record in Approved table
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}
			else if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete 
					setStatus(vObjectlocal, Constants.PASSIVATE);
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setVerifier(intCurrentUserId);
					retVal = doUpdateAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					setStatus(vObject, Constants.PASSIVATE);
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);

				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}	

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);

			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(FrlAttributeLevelsVb vObject) {
		try {
			deleteAllUplRecords(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}	
	public ExceptionCode doInsertUplRecord(FrlAttributeLevelsVb vObject){
		ExceptionCode exceptionCode = null;
		try{
			
			doDeleteUplRecords(vObject);
			exceptionCode = doInsertRecordUpl(vObject);
			if(exceptionCode == null || exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				doDeleteUplRecords(vObject);
				exceptionCode.setOtherInfo(vObject);
				return exceptionCode;
			}
		}catch(RuntimeCustomException rex){
			logger.error("Modify Exception " + rex.getCode().getErrorMsg());
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			exceptionCode = rex.getCode();
			doDeleteUplRecords(vObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
		return null;
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(FrlAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			//insertIntoUplTables
			if(vObject.getFrlAttributesList() != null){
				for (FrlAttributesVb vObjectlocal: vObject.getFrlAttributesList()) {
					retVal = doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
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
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
}