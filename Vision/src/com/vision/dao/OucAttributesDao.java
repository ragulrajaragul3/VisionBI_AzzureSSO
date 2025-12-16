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
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucAttributesVb;

public class OucAttributesDao extends AbstractDao<OucAttributesVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucAttributesVb oucAttributesVb = new OucAttributesVb();
				oucAttributesVb.setOucAttributeLevel(rs.getString("OUC_ATTRIBUTE_LEVEL"));
				oucAttributesVb.setOucAttribute(rs.getString("OUC_ATTRIBUTE"));
				oucAttributesVb.setOucAttrDescription(rs.getString("OUC_ATT_DESCRIPTION"));
				oucAttributesVb.setOucAttrShortDesc(rs.getString("OUC_ATT_SHORT_DESC"));
				oucAttributesVb.setOucAttrTypeNt(rs.getInt("OUC_ATTRIBUTE_TYPE_NT"));
				oucAttributesVb.setOucAttrType(rs.getInt("OUC_ATTRIBUTE_TYPE"));
				oucAttributesVb.setOucAttrStatusNt(rs.getInt("OUC_ATT_STATUS_NT"));
				oucAttributesVb.setOucAttrStatus(rs.getInt("OUC_ATT_STATUS"));
				oucAttributesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				oucAttributesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				oucAttributesVb.setMaker(rs.getInt("MAKER"));
				oucAttributesVb.setVerifier(rs.getInt("VERIFIER"));
				oucAttributesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				oucAttributesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				oucAttributesVb.setDateCreation(rs.getString("DATE_CREATION"));				
				return oucAttributesVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				OucAttributesVb oucAttributesVb = new OucAttributesVb();
				oucAttributesVb.setOucAttributeLevel(rs.getString("OUC_ATTRIBUTE_LEVEL"));
				oucAttributesVb.setOucAttributeLevelDesc(rs.getString("OUC_ATTR_LEVEL_DESC"));
				oucAttributesVb.setOucAttribute(rs.getString("OUC_ATTRIBUTE"));
				oucAttributesVb.setOucAttrDescription(rs.getString("OUC_ATT_DESCRIPTION"));
				oucAttributesVb.setOucAttrShortDesc(rs.getString("OUC_ATT_SHORT_DESC"));
				oucAttributesVb.setOucAttrTypeNt(rs.getInt("OUC_ATTRIBUTE_TYPE_NT"));
				oucAttributesVb.setOucAttrType(rs.getInt("OUC_ATTRIBUTE_TYPE"));
				oucAttributesVb.setOucAttrStatusNt(rs.getInt("OUC_ATT_STATUS_NT"));
				oucAttributesVb.setOucAttrStatus(rs.getInt("OUC_ATT_STATUS"));
				oucAttributesVb.setDbStatus(rs.getInt("OUC_ATT_STATUS"));
				oucAttributesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				oucAttributesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				oucAttributesVb.setMaker(rs.getInt("MAKER"));
				oucAttributesVb.setVerifier(rs.getInt("VERIFIER"));
				oucAttributesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				oucAttributesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				oucAttributesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return oucAttributesVb;
			}
		};
		return mapper;
	}

	public List<OucAttributesVb> getQueryPopupResults(OucAttributesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.OUC_ATTRIBUTE_LEVEL," +
				"TAppr.OUC_ATTRIBUTE, TAppr.OUC_ATT_DESCRIPTION," +
				"TAppr.OUC_ATT_SHORT_DESC, TAppr.OUC_ATTRIBUTE_TYPE_NT," +
				"TAppr.OUC_ATTRIBUTE_TYPE, TAppr.OUC_ATT_STATUS_NT," +
				"TAppr.OUC_ATT_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From OUC_ATTRIBUTES TAppr ");
			String strWhereNotExists = new String( "Not Exists (Select * From OUC_ATTRIBUTES_PEND TPend" +
				" Where TPend.OUC_ATTRIBUTE = TAppr.OUC_ATTRIBUTE) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.OUC_ATTRIBUTE_LEVEL," +
				"TPend.OUC_ATTRIBUTE, TPend.OUC_ATT_DESCRIPTION," +
				"TPend.OUC_ATT_SHORT_DESC, TPend.OUC_ATTRIBUTE_TYPE_NT," +
				"TPend.OUC_ATTRIBUTE_TYPE, TPend.OUC_ATT_STATUS_NT," +
				"TPend.OUC_ATT_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From OUC_ATTRIBUTES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getOucAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getOucAttributeLevel()))
			{
				params.addElement(dObj.getOucAttributeLevel());
				CommonUtils.addToQuery("TAppr.OUC_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute()))
			{
				params.addElement("%" + dObj.getOucAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttrDescription()))
			{
				params.addElement("%" + dObj.getOucAttrDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATT_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATT_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttrShortDesc()))
			{
				params.addElement("%" + dObj.getOucAttrShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATT_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATT_SHORT_DESC) like ?", strBufPending);
			}
			if (dObj.getOucAttrType() !=-1)
			{
				params.addElement(dObj.getOucAttrType());
				CommonUtils.addToQuery("TAppr.OUC_ATTRIBUTE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_ATTRIBUTE_TYPE = ?", strBufPending);
			}
			if (dObj.getOucAttrStatus() != -1)
			{
				params.addElement(dObj.getOucAttrStatus());
				CommonUtils.addToQuery("TAppr.OUC_ATT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_ATT_STATUS = ?", strBufPending);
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

		String orderBy = " Order By OUC_ATTRIBUTE ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<OucAttributesVb> getQueryResults(OucAttributesVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.OUC_ATTRIBUTE_LEVEL, (select OUC_ATTRIBUTE_LEVEL_DESC from OUC_ATTRIBUTE_LEVELS where OUC_ATTRIBUTE_LEVEL = TAppr.OUC_ATTRIBUTE_LEVEL) as OUC_ATTR_LEVEL_DESC," + 
			"TAppr.OUC_ATTRIBUTE,TAppr.OUC_ATT_DESCRIPTION,TAppr.OUC_ATT_SHORT_DESC, " + 
			"TAppr.OUC_ATTRIBUTE_TYPE_NT,TAppr.OUC_ATTRIBUTE_TYPE,TAppr.OUC_ATT_STATUS_NT, " + 
			"TAppr.OUC_ATT_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From OUC_ATTRIBUTES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From OUC_ATTRIBUTES_PEND TPend Where " + 
			"TAppr.OUC_ATTRIBUTE = TPend.OUC_ATTRIBUTE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.OUC_ATTRIBUTE_LEVEL, (select OUC_ATTRIBUTE_LEVEL_DESC from OUC_ATTRIBUTE_LEVELS where OUC_ATTRIBUTE_LEVEL = TPend.OUC_ATTRIBUTE_LEVEL) as OUC_ATTR_LEVEL_DESC," + 
			"TPend.OUC_ATTRIBUTE,TPend.OUC_ATT_DESCRIPTION,TPend.OUC_ATT_SHORT_DESC, " + 
			"TPend.OUC_ATTRIBUTE_TYPE_NT,TPend.OUC_ATTRIBUTE_TYPE,TPend.OUC_ATT_STATUS_NT, " + 
			"TPend.OUC_ATT_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From OUC_ATTRIBUTES_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getOucAttributeLevel()) && !"-1".equalsIgnoreCase(dObj.getOucAttributeLevel()))
			{
				params.addElement(dObj.getOucAttributeLevel());
				CommonUtils.addToQuery("TAppr.OUC_ATTRIBUTE_LEVEL = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_ATTRIBUTE_LEVEL = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttribute()))
			{
				params.addElement("%" + dObj.getOucAttribute().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATTRIBUTE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATTRIBUTE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttrDescription()))
			{
				params.addElement("%" + dObj.getOucAttrDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATT_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATT_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getOucAttrShortDesc()))
			{
				params.addElement("%" + dObj.getOucAttrShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OUC_ATT_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.OUC_ATT_SHORT_DESC) like ?", strBufPending);
			}
			if (dObj.getOucAttrType() !=-1)
			{
				params.addElement(dObj.getOucAttrType());
				CommonUtils.addToQuery("TAppr.OUC_ATTRIBUTE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_ATTRIBUTE_TYPE = ?", strBufPending);
			}
			if (dObj.getOucAttrStatus() != -1)
			{
				params.addElement(dObj.getOucAttrStatus());
				CommonUtils.addToQuery("TAppr.OUC_ATT_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_ATT_STATUS = ?", strBufPending);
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

			String orderBy = " Order By OUC_ATTRIBUTE";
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

	public List<OucAttributesVb> getQueryResultsForReview(OucAttributesVb dObj, int intStatus){

		List<OucAttributesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.OUC_ATTRIBUTE_LEVEL, (select OUC_ATTRIBUTE_LEVEL_DESC from OUC_ATTRIBUTE_LEVELS where OUC_ATTRIBUTE_LEVEL = TAppr.OUC_ATTRIBUTE_LEVEL) as OUC_ATTR_LEVEL_DESC," + 
			"TAppr.OUC_ATTRIBUTE,TAppr.OUC_ATT_DESCRIPTION,TAppr.OUC_ATT_SHORT_DESC, " + 
			"TAppr.OUC_ATTRIBUTE_TYPE_NT,TAppr.OUC_ATTRIBUTE_TYPE,TAppr.OUC_ATT_STATUS_NT, " + 
			"TAppr.OUC_ATT_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTES TAppr " + 
			"Where TAppr.OUC_ATTRIBUTE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.OUC_ATTRIBUTE_LEVEL, (select OUC_ATTRIBUTE_LEVEL_DESC from OUC_ATTRIBUTE_LEVELS where OUC_ATTRIBUTE_LEVEL = TPend.OUC_ATTRIBUTE_LEVEL) as OUC_ATTR_LEVEL_DESC," + 
			"TPend.OUC_ATTRIBUTE,TPend.OUC_ATT_DESCRIPTION,TPend.OUC_ATT_SHORT_DESC, " + 
			"TPend.OUC_ATTRIBUTE_TYPE_NT,TPend.OUC_ATTRIBUTE_TYPE,TPend.OUC_ATT_STATUS_NT, " + 
			"TPend.OUC_ATT_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTES_PEND TPend " + 
			"Where TPend.OUC_ATTRIBUTE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getOucAttribute());	//[OUC_ATTRIBUTE]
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
	public List<OucAttributesVb> getPendingRecordsByAttrLevel(OucAttributeLevelsVb dObj){

		List<OucAttributesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.OUC_ATTRIBUTE_LEVEL, (select OUC_ATTRIBUTE_LEVEL_DESC from OUC_ATTRIBUTE_LEVELS where OUC_ATTRIBUTE_LEVEL = TPend.OUC_ATTRIBUTE_LEVEL) as OUC_ATTR_LEVEL_DESC," + 
			"TPend.OUC_ATTRIBUTE,TPend.OUC_ATT_DESCRIPTION,TPend.OUC_ATT_SHORT_DESC, " + 
			"TPend.OUC_ATTRIBUTE_TYPE_NT,TPend.OUC_ATTRIBUTE_TYPE,TPend.OUC_ATT_STATUS_NT, " + 
			"TPend.OUC_ATT_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From OUC_ATTRIBUTES_PEND TPend " + 
			"Where TPend.OUC_ATTRIBUTE_LEVEL = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getOucAttributeLevel());	//[OUC_ATTRIBUTE]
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
	@Override
	protected List<OucAttributesVb> selectApprovedRecord(OucAttributesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<OucAttributesVb> doSelectPendingRecord(OucAttributesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "OucAttributes";
		serviceDesc = "Ouc Attribute Levels";
		tableName = "OUC_ATTRIBUTES";
		childTableName = "OUC_ATTRIBUTES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(OucAttributesVb records){return records.getOucAttrStatus();}

	@Override
	protected void setStatus(OucAttributesVb vObject,int status){vObject.setOucAttrStatus(status);}

	@Override
	protected int doInsertionAppr(OucAttributesVb vObject){
		String query = "Insert Into OUC_ATTRIBUTES( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION, OUC_ATT_SHORT_DESC, " + 
			" OUC_ATTRIBUTE_TYPE_NT, OUC_ATTRIBUTE_TYPE, OUC_ATT_STATUS_NT, OUC_ATT_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttribute(),
			 vObject.getOucAttrDescription(), vObject.getOucAttrShortDesc(), vObject.getOucAttrTypeNt(),
			 vObject.getOucAttrType(), vObject.getOucAttrStatusNt(), vObject.getOucAttrStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(OucAttributesVb vObject){
		String query = "Insert Into OUC_ATTRIBUTES_PEND( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION, OUC_ATT_SHORT_DESC, " + 
			" OUC_ATTRIBUTE_TYPE_NT, OUC_ATTRIBUTE_TYPE, OUC_ATT_STATUS_NT, OUC_ATT_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttribute(),
			 vObject.getOucAttrDescription(), vObject.getOucAttrShortDesc(), vObject.getOucAttrTypeNt(),
			 vObject.getOucAttrType(), vObject.getOucAttrStatusNt(), vObject.getOucAttrStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUplRecord(OucAttributesVb vObject){
		String query = "Insert Into OUC_ATTRIBUTES_UPL( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION, OUC_ATT_SHORT_DESC, " + 
			" OUC_ATTRIBUTE_TYPE_NT, OUC_ATTRIBUTE_TYPE, OUC_ATT_STATUS_NT, OUC_ATT_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttribute(),
			 vObject.getOucAttrDescription(), vObject.getOucAttrShortDesc(), vObject.getOucAttrTypeNt(),
			 vObject.getOucAttrType(), vObject.getOucAttrStatusNt(), vObject.getOucAttrStatus(),
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
			 vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(OucAttributesVb vObject){
		String query = "Insert Into OUC_ATTRIBUTES_PEND( " + 
		"OUC_ATTRIBUTE_LEVEL, OUC_ATTRIBUTE, OUC_ATT_DESCRIPTION, OUC_ATT_SHORT_DESC, " + 
			" OUC_ATTRIBUTE_TYPE_NT, OUC_ATTRIBUTE_TYPE, OUC_ATT_STATUS_NT, OUC_ATT_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttribute(), 
			 vObject.getOucAttrDescription(), vObject.getOucAttrShortDesc(), vObject.getOucAttrTypeNt(), 
			 vObject.getOucAttrType(), vObject.getOucAttrStatusNt(), vObject.getOucAttrStatus(), 
			 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(), 
			 vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(OucAttributesVb vObject){
		String query = "Update OUC_ATTRIBUTES Set " + 
		"OUC_ATTRIBUTE_LEVEL = ?, OUC_ATT_DESCRIPTION = ?, OUC_ATT_SHORT_DESC = ?, " + 
		" OUC_ATTRIBUTE_TYPE_NT = ?, OUC_ATTRIBUTE_TYPE = ?, OUC_ATT_STATUS_NT = ?, OUC_ATT_STATUS = ?, " + 
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where OUC_ATTRIBUTE = ? ";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttrDescription(),
		 vObject.getOucAttrShortDesc(), vObject.getOucAttrTypeNt(), vObject.getOucAttrType(),
		 vObject.getOucAttrStatusNt(), vObject.getOucAttrStatus(), vObject.getRecordIndicatorNt(),
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getOucAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(OucAttributesVb vObject){
		String query = "Update OUC_ATTRIBUTES_PEND Set " + 
		"OUC_ATTRIBUTE_LEVEL = ?, OUC_ATT_DESCRIPTION = ?, OUC_ATT_SHORT_DESC = ?," +
		" OUC_ATTRIBUTE_TYPE_NT = ?, OUC_ATTRIBUTE_TYPE = ?, OUC_ATT_STATUS_NT = ?, OUC_ATT_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?," +
		" DATE_LAST_MODIFIED = GetDate() " + 
		"Where OUC_ATTRIBUTE = ? ";

		Object args[] = {vObject.getOucAttributeLevel(), vObject.getOucAttrDescription(),  
		 vObject.getOucAttrShortDesc(), vObject.getOucAttrTypeNt(), vObject.getOucAttrType(),  
		 vObject.getOucAttrStatusNt(), vObject.getOucAttrStatus(), vObject.getRecordIndicatorNt(),  
		 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getOucAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	public int deleteUplRecord(OucAttributeLevelsVb vObject){
		String query = "Delete From OUC_ATTRIBUTES_UPL Where OUC_ATTRIBUTE_LEVEL = ?" ;

		Object args[] = {vObject.getOucAttributeLevel()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteAllUplRecords(){
		String query = "Delete From OUC_ATTRIBUTES_UPL " ;

		return getJdbcTemplate().update(query);
	}	
	@Override
	protected int doDeleteAppr(OucAttributesVb vObject){
		String query = "Delete From OUC_ATTRIBUTES Where " + 
		"OUC_ATTRIBUTE = ? " ;

		Object args[] = {vObject.getOucAttribute()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(OucAttributesVb vObject){
		String query = "Delete From OUC_ATTRIBUTES_PEND Where " + 
		"OUC_ATTRIBUTE = ? " ;

		Object args[] = {vObject.getOucAttribute()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected String frameErrorMessage(OucAttributesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " OUC_ATTRIBUTE:" + vObject.getOucAttribute();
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
	protected String getAuditString(OucAttributesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			strAudit.append(vObject.getOucAttributeLevel());
			strAudit.append("!|#");
			if(vObject.getOucAttribute() != null)
				strAudit.append(vObject.getOucAttribute().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttrDescription() != null)
				strAudit.append(vObject.getOucAttrDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getOucAttrShortDesc() != null)
				strAudit.append(vObject.getOucAttrShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getOucAttrTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucAttrType());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucAttrStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getOucAttrStatus());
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
	protected ExceptionCode doInsertApprRecordForNonTrans(OucAttributesVb vObject) throws RuntimeCustomException {
		List<OucAttributesVb> collTemp = null;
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
	protected ExceptionCode doUpdateApprRecordForNonTrans(OucAttributesVb vObject) throws RuntimeCustomException {
		List<OucAttributesVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		OucAttributesVb vObjectLocal = null;
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObjectLocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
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
	protected ExceptionCode doUpdateRecordForNonTrans(OucAttributesVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<OucAttributesVb> collTemp = null;
		OucAttributesVb vObjectlocal = null;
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
			vObjectlocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			// Check if the record is pending for deletion. If so return the error
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
				exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
				throw buildRuntimeCustomException(exceptionCode);
			}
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
				vObjectlocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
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
	protected ExceptionCode doInsertRecordForNonTrans(OucAttributesVb vObject) throws RuntimeCustomException{
		strApproveOperation ="Modify";
		strCurrentOperation = "Modify";		
		List<OucAttributesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int staticDeletionFlag = getStatus(((ArrayList<OucAttributesVb>)collTemp).get(0));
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
			OucAttributesVb vObjectLocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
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
	protected ExceptionCode doDeleteApprRecordForNonTrans(OucAttributesVb vObject) throws RuntimeCustomException {
		List<OucAttributesVb> collTemp = null;
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";		
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		OucAttributesVb vObjectlocal = null;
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
			int intStaticDeletionFlag = getStatus(((ArrayList<OucAttributesVb>)collTemp).get(0));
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
			vObjectlocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
			vObject.setMaker(this.intCurrentUserId);
			vObject.setVerifier(this.intCurrentUserId);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			/*vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);*/
			/*setStatus(vObjectlocal, Constants.PASSIVATE);*/
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			retVal = doUpdateAppr(vObject);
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
	protected ExceptionCode doDeleteRecordForNonTrans(OucAttributesVb vObject) throws RuntimeCustomException {
		strApproveOperation ="Delete";
		strCurrentOperation = "Delete";
		OucAttributesVb vObjectlocal = null;
		List<OucAttributesVb> collTemp = null;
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
			vObjectlocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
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
		    vObjectlocal=((ArrayList<OucAttributesVb>)collTemp).get(0);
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
	
	public ExceptionCode doRejectRecord(OucAttributesVb vObject)throws RuntimeCustomException {
		OucAttributesVb vObjectlocal = null;
		List<OucAttributesVb> collTemp = null;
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
			vObjectlocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);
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
	public ExceptionCode doApproveRecord(OucAttributesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		OucAttributesVb oldContents = null;
		OucAttributesVb vObjectlocal = null;
		List<OucAttributesVb> collTemp = null;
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

			vObjectlocal = ((ArrayList<OucAttributesVb>)collTemp).get(0);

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
				oldContents = ((ArrayList<OucAttributesVb>)collTemp).get(0);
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
	public void doDeleteUplRecords(OucAttributeLevelsVb vObject) {
		try {
			deleteAllUplRecords();
		}catch(Exception ex){
			//Do nothing
		}
	}	
	public ExceptionCode doInsertUplRecord(OucAttributeLevelsVb vObject){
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
	public ExceptionCode doInsertRecordUpl(OucAttributeLevelsVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			//insertIntoUplTables
			if(vObject.getOucAttributesList() != null){
				for (OucAttributesVb vObjectlocal: vObject.getOucAttributesList()) {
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