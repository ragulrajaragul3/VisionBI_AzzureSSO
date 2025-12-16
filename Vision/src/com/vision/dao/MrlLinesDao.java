package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.MrlAttributesVb;
import com.vision.vb.MrlBalanceTypesVb;
import com.vision.vb.MrlCalculationsVb;
import com.vision.vb.MrlLinesVb;
import com.vision.vb.MrlMappingsVb;

public class MrlLinesDao extends AbstractDao<MrlLinesVb> {
	private MrlBalanceTypesDao mrlBalanceTypesDao;
	private MrlCalculationsDao mrlCalculationsDao;
	private MrlAttributesDao mrlAttributesDao; 
	private MrlMappingsDao mrlMappingsDao; 
	public MrlBalanceTypesDao getMrlBalanceTypesDao() {
		return mrlBalanceTypesDao;
	}
	public void setMrlBalanceTypesDao(MrlBalanceTypesDao mrlBalanceTypesDao) {
		this.mrlBalanceTypesDao = mrlBalanceTypesDao;
	}
	public MrlCalculationsDao getMrlCalculationsDao() {
		return mrlCalculationsDao;
	}
	public void setMrlCalculationsDao(MrlCalculationsDao mrlCalculationsDao) {
		this.mrlCalculationsDao = mrlCalculationsDao;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlLinesVb mrlLinesVb = new MrlLinesVb();
				mrlLinesVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlLinesVb.setMrlDescription(rs.getString("MRL_DESCRIPTION"));
				return mrlLinesVb;
			}
		};
		return mapper;
	}
	public RowMapper getMrlBSDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlLinesVb mrlLinesVb = new MrlLinesVb();
				mrlLinesVb.setMrlControlLineBsDesc(rs.getString("MRL_DESCRIPTION"));
				return mrlLinesVb;
			}
		};
		return mapper;
	}	
	public RowMapper getMrlPLDescMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlLinesVb mrlLinesVb = new MrlLinesVb();
				mrlLinesVb.setMrlControlLinePlDesc(rs.getString("MRL_DESCRIPTION"));
				return mrlLinesVb;
			}
		};
		return mapper;
	}	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlLinesVb mrlLinesVb = new MrlLinesVb();
				mrlLinesVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlLinesVb.setMrlDescription(rs.getString("MRL_DESCRIPTION"));
				mrlLinesVb.setMrlShortDesc(rs.getString("MRL_SHORT_DESC"));
				mrlLinesVb.setSourceTypeNt(rs.getInt("SOURCE_TYPE_NT"));
				mrlLinesVb.setSourceType(rs.getInt("SOURCE_TYPE"));
				mrlLinesVb.setMrlTypeNt(rs.getInt("MRL_TYPE_NT"));
				mrlLinesVb.setMrlType(rs.getInt("MRL_TYPE"));
				mrlLinesVb.setMrlControlLineBs(rs.getString("MRL_CONTROL_LINE_BS"));
				mrlLinesVb.setMrlControlLinePl(rs.getString("MRL_CONTROL_LINE_PL"));
				mrlLinesVb.setMrlAttribute01(rs.getString("MRL_ATTRIBUTE_01"));
				mrlLinesVb.setMrlAttribute02(rs.getString("MRL_ATTRIBUTE_02"));
				mrlLinesVb.setMrlAttribute03(rs.getString("MRL_ATTRIBUTE_03"));
				mrlLinesVb.setMrlAttribute04(rs.getString("MRL_ATTRIBUTE_04"));
				mrlLinesVb.setMrlAttribute05(rs.getString("MRL_ATTRIBUTE_05"));
				mrlLinesVb.setMrlAttribute06(rs.getString("MRL_ATTRIBUTE_06"));
				mrlLinesVb.setMrlAttribute07(rs.getString("MRL_ATTRIBUTE_07"));
				mrlLinesVb.setMrlAttribute08(rs.getString("MRL_ATTRIBUTE_08"));
				mrlLinesVb.setMrlAttribute09(rs.getString("MRL_ATTRIBUTE_09"));
				mrlLinesVb.setMrlAttribute10(rs.getString("MRL_ATTRIBUTE_10"));
				mrlLinesVb.setMrlStatusNt(rs.getInt("MRL_STATUS_NT"));
				mrlLinesVb.setMrlStatus(rs.getInt("MRL_STATUS"));
				mrlLinesVb.setDbStatus(rs.getInt("MRL_STATUS"));
				mrlLinesVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlLinesVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlLinesVb.setMaker(rs.getInt("MAKER"));
				mrlLinesVb.setVerifier(rs.getInt("VERIFIER"));
				mrlLinesVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlLinesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlLinesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mrlLinesVb;
			}
		};
		return mapper;
	}

	public List<MrlLinesVb> getQueryPopupResults(MrlLinesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.MRL_LINE, " + 
			" TAppr.MRL_DESCRIPTION" + 
			" From MRL_LINES TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MRL_LINES_PEND TPend Where " + 
			"TAppr.MRL_LINE = TPend.MRL_LINE)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.MRL_LINE, " + 
			" TPend.MRL_DESCRIPTION" + 
			" From MRL_LINES_PEND TPend ");


		try
		{
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement("%" + dObj.getMrlLine().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_LINE) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_LINE) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlDescription()))
			{
				params.addElement("%" + dObj.getMrlDescription().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_DESCRIPTION) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_DESCRIPTION) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlShortDesc()))
			{
				params.addElement("%" + dObj.getMrlShortDesc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_SHORT_DESC) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_SHORT_DESC) like ?", strBufPending);
			}
			if (dObj.getSourceType()!=-1)
			{
				params.addElement(dObj.getSourceType());
				CommonUtils.addToQuery("TAppr.SOURCE_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_TYPE = ?", strBufPending);
			}
			if (dObj.getMrlType() != -1)
			{
				params.addElement(dObj.getMrlType());
				CommonUtils.addToQuery("TAppr.MRL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlControlLineBs()))
			{
				params.addElement("%" + dObj.getMrlControlLineBs().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_CONTROL_LINE_BS) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_CONTROL_LINE_BS) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlControlLinePl()))
			{
				params.addElement("%" + dObj.getMrlControlLinePl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_CONTROL_LINE_PL) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_CONTROL_LINE_PL) like ?", strBufPending);
			}			
			if (ValidationUtil.isValid(dObj.getMrlAttribute01()))
			{
				params.addElement("%" + dObj.getMrlAttribute01().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_01) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_01) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute02()))
			{
				params.addElement("%" + dObj.getMrlAttribute02().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_02) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_02) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute03()))
			{
				params.addElement("%" + dObj.getMrlAttribute03().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_03) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_03) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute04()))
			{
				params.addElement("%" + dObj.getMrlAttribute04().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_04) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_04) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute05()))
			{
				params.addElement("%" + dObj.getMrlAttribute05().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_05) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_05) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute06()))
			{
				params.addElement("%" + dObj.getMrlAttribute06().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_06) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_06) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute07()))
			{
				params.addElement("%" + dObj.getMrlAttribute07().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_07) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_07) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute08()))
			{
				params.addElement("%" + dObj.getMrlAttribute08().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_08) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_08) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute09()))
			{
				params.addElement("%" + dObj.getMrlAttribute09().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_09) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_09) like ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMrlAttribute10()))
			{
				params.addElement("%" + dObj.getMrlAttribute10().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.MRL_ATTRIBUTE_10) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.MRL_ATTRIBUTE_10) like ?", strBufPending);
			}
			if (dObj.getMrlStatus() != -1)
			{
				params.addElement(dObj.getMrlStatus());
				CommonUtils.addToQuery("TAppr.MRL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_STATUS = ?", strBufPending);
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

		String orderBy = " Order By MRL_LINE, MRL_DESCRIPTION";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}

	public List<MrlLinesVb> getQueryResultsForReview(MrlLinesVb dObj, int intStatus){

		List<MrlLinesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE,TAppr.MRL_DESCRIPTION, " + 
			"TAppr.MRL_SHORT_DESC,TAppr.SOURCE_TYPE_NT,TAppr.SOURCE_TYPE,TAppr.MRL_TYPE_NT,TAppr.MRL_TYPE, " + 
			"TAppr.MRL_CONTROL_LINE_BS,TAppr.MRL_CONTROL_LINE_PL,TAppr.MRL_ATTRIBUTE_01,TAppr.MRL_ATTRIBUTE_02,TAppr.MRL_ATTRIBUTE_03, " + 
			"TAppr.MRL_ATTRIBUTE_04,TAppr.MRL_ATTRIBUTE_05,TAppr.MRL_ATTRIBUTE_06,TAppr.MRL_ATTRIBUTE_07, " + 
			"TAppr.MRL_ATTRIBUTE_08,TAppr.MRL_ATTRIBUTE_09,TAppr.MRL_ATTRIBUTE_10,TAppr.MRL_STATUS_NT, " + 
			"TAppr.MRL_STATUS,TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, " + 
			"TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_LINES TAppr " + 
			"Where TAppr.MRL_LINE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.MRL_DESCRIPTION, " + 
			"TPend.MRL_SHORT_DESC,TPend.SOURCE_TYPE_NT,TPend.SOURCE_TYPE,TPend.MRL_TYPE_NT,TPend.MRL_TYPE, " + 
			"TPend.MRL_CONTROL_LINE_BS,TPend.MRL_CONTROL_LINE_PL,TPend.MRL_ATTRIBUTE_01,TPend.MRL_ATTRIBUTE_02,TPend.MRL_ATTRIBUTE_03, " + 
			"TPend.MRL_ATTRIBUTE_04,TPend.MRL_ATTRIBUTE_05,TPend.MRL_ATTRIBUTE_06,TPend.MRL_ATTRIBUTE_07, " + 
			"TPend.MRL_ATTRIBUTE_08,TPend.MRL_ATTRIBUTE_09,TPend.MRL_ATTRIBUTE_10,TPend.MRL_STATUS_NT, " + 
			"TPend.MRL_STATUS,TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER, " + 
			"TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_LINES_PEND TPend " + 
			"Where TPend.MRL_LINE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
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
	public Map<String,String> getAttributeDesc(List listAttributes, boolean verificationRequired)
	{
		Map<String,String> collTemp = null;
		Object objParams[] =null;
		String strApprQuery = new String("Select DISTINCT MRL_ATTRIBUTE,MRL_ATTRIBUTE_DESCRIPTION  From MRL_ATTRIBUTES TAppr Where MRL_ATTRIBUTE IN (");
		String strPendingQuery = new String("Select DISTINCT MRL_ATTRIBUTE,MRL_ATTRIBUTE_DESCRIPTION From MRL_ATTRIBUTES_PEND TPend Where MRL_ATTRIBUTE IN (");
		String strQuery = "";
		if(listAttributes!=null && listAttributes.size()==0){
			return null;
		}
		if(verificationRequired){
			objParams = new Object[listAttributes.size()*2];
		}else{
			objParams = new Object[listAttributes.size()];
		}
		int i =0;
		for (i = 0; i < listAttributes.size(); i++) {
			objParams[i]=""+(String)listAttributes.get(i);
			strQuery=strQuery+"? ";
			if(i!=listAttributes.size()-1)strQuery=strQuery+", ";
		}
		strApprQuery = strApprQuery + strQuery+")";
		strPendingQuery = strPendingQuery + strQuery+")";
		StringBuffer strWhereNotExists = new StringBuffer(" AND  Not Exists (Select 'X' From MRL_ATTRIBUTES_PEND TPend Where TPend.MRL_ATTRIBUTE = TAppr.MRL_ATTRIBUTE) ");
		try
		{
			if(verificationRequired){
				for(int Ctr2=0 ; Ctr2 < listAttributes.size(); Ctr2++, i++)
					objParams[i] = (Object) listAttributes.get(Ctr2);
				strApprQuery = strApprQuery + strWhereNotExists +" UNION " + strPendingQuery; 
			}
			ResultSetExtractor lRse = new ResultSetExtractor(){
				public Object extractData(ResultSet rs) throws SQLException, DataAccessException {
					Map<String,String> result = new HashMap<String, String>(30);
					while(rs.next()){
						result.put(rs.getString("MRL_ATTRIBUTE"), rs.getString("MRL_ATTRIBUTE_DESCRIPTION"));
					}
					return result;
				}
			};
			collTemp = (Map<String, String>) getJdbcTemplate().query(strApprQuery, objParams, lRse);
			if(collTemp == null || collTemp.isEmpty())
				return null;
			return  collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			return null;
		}
	}
	public String getMRLControlLineBsDesc(MrlLinesVb dObj)
	{
		List<MrlLinesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select MRL_DESCRIPTION From MRL_LINES Where MRL_LINE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(dObj.getMrlControlLineBs().isEmpty() ){
			return "";
		}
		objParams[0] =dObj.getMrlControlLineBs();
		try
		{
			collTemp = (List<MrlLinesVb>) getJdbcTemplate().query(strQuery, objParams, getMrlBSDescMapper());
			if(collTemp == null || collTemp.isEmpty())
				return "";
			return  collTemp.get(0).getMrlControlLineBsDesc();
		}catch(Exception ex){
			ex.printStackTrace();
			return "";
		}
	}	
	public String getMRLControlLinePlDesc(MrlLinesVb dObj)
	{
		List<MrlLinesVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select MRL_DESCRIPTION From MRL_LINES Where MRL_LINE = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(dObj.getMrlControlLinePl().isEmpty() ){
			return "";
		}
		objParams[0] =dObj.getMrlControlLinePl();
		try
		{
			collTemp = (List<MrlLinesVb>) getJdbcTemplate().query(strQuery, objParams, getMrlPLDescMapper());
			if(collTemp == null || collTemp.isEmpty())
				return "";
			return  collTemp.get(0).getMrlControlLinePlDesc();
		}catch(Exception ex){
			ex.printStackTrace();
			return "";
		}
	}	
	@Override
	protected List<MrlLinesVb> selectApprovedRecord(MrlLinesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MrlLinesVb> doSelectPendingRecord(MrlLinesVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MrlLines";
		serviceDesc = CommonUtils.getResourceManger().getString("mrlLines");//"MRL Lines";
		tableName = "MRL_LINES";
		childTableName = "MRL_LINES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MrlLinesVb records){return records.getMrlStatus();}

	@Override
	protected void setStatus(MrlLinesVb vObject,int status){vObject.setMrlStatus(status);}

	@Override
	protected int doInsertionAppr(MrlLinesVb vObject){
		String query = "Insert Into MRL_LINES( " + 
		"MRL_LINE, MRL_DESCRIPTION, MRL_SHORT_DESC, MRL_TYPE_NT, MRL_TYPE, SOURCE_TYPE_NT, " + 
			" SOURCE_TYPE, MRL_ATTRIBUTE_01, MRL_ATTRIBUTE_02, MRL_ATTRIBUTE_03, MRL_ATTRIBUTE_04, " + 
			" MRL_ATTRIBUTE_05, MRL_ATTRIBUTE_06, MRL_ATTRIBUTE_07, MRL_ATTRIBUTE_08, MRL_ATTRIBUTE_09, " + 
			" MRL_ATTRIBUTE_10, MRL_CONTROL_LINE_BS, MRL_CONTROL_LINE_PL, MRL_STATUS_NT, MRL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getMrlDescription(), vObject.getMrlShortDesc(),
			 vObject.getMrlTypeNt(), vObject.getMrlType(), vObject.getSourceTypeNt(), vObject.getSourceType(),
			 vObject.getMrlAttribute01(), vObject.getMrlAttribute02(), vObject.getMrlAttribute03(),
			 vObject.getMrlAttribute04(), vObject.getMrlAttribute05(), vObject.getMrlAttribute06(),
			 vObject.getMrlAttribute07(), vObject.getMrlAttribute08(), vObject.getMrlAttribute09(),
			 vObject.getMrlAttribute10(), vObject.getMrlControlLineBs(), vObject.getMrlControlLinePl(),
			 vObject.getMrlStatusNt(), vObject.getMrlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MrlLinesVb vObject){
		String query = "Insert Into MRL_LINES_PEND( " + 
		"MRL_LINE, MRL_DESCRIPTION, MRL_SHORT_DESC, MRL_TYPE_NT, MRL_TYPE, SOURCE_TYPE_NT, " + 
			" SOURCE_TYPE, MRL_ATTRIBUTE_01, MRL_ATTRIBUTE_02, MRL_ATTRIBUTE_03, MRL_ATTRIBUTE_04, " + 
			" MRL_ATTRIBUTE_05, MRL_ATTRIBUTE_06, MRL_ATTRIBUTE_07, MRL_ATTRIBUTE_08, MRL_ATTRIBUTE_09, " + 
			" MRL_ATTRIBUTE_10, MRL_CONTROL_LINE_BS, MRL_CONTROL_LINE_PL, MRL_STATUS_NT, MRL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getMrlDescription(), vObject.getMrlShortDesc(),
			 vObject.getMrlTypeNt(), vObject.getMrlType(), vObject.getSourceTypeNt(), vObject.getSourceType(),
			 vObject.getMrlAttribute01(), vObject.getMrlAttribute02(), vObject.getMrlAttribute03(),
			 vObject.getMrlAttribute04(), vObject.getMrlAttribute05(), vObject.getMrlAttribute06(),
			 vObject.getMrlAttribute07(), vObject.getMrlAttribute08(), vObject.getMrlAttribute09(),
			 vObject.getMrlAttribute10(), vObject.getMrlControlLineBs(), vObject.getMrlControlLinePl(),
			 vObject.getMrlStatusNt(), vObject.getMrlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(MrlLinesVb vObject){
		String query = "Insert Into MRL_LINES_UPL( " + 
		"MRL_LINE, MRL_DESCRIPTION, MRL_SHORT_DESC, MRL_TYPE_NT, MRL_TYPE, SOURCE_TYPE_NT, " + 
			" SOURCE_TYPE, MRL_ATTRIBUTE_01, MRL_ATTRIBUTE_02, MRL_ATTRIBUTE_03, MRL_ATTRIBUTE_04, " + 
			" MRL_ATTRIBUTE_05, MRL_ATTRIBUTE_06, MRL_ATTRIBUTE_07, MRL_ATTRIBUTE_08, MRL_ATTRIBUTE_09, " + 
			" MRL_ATTRIBUTE_10, MRL_CONTROL_LINE_BS, MRL_CONTROL_LINE_PL, MRL_STATUS_NT, MRL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getMrlDescription(), vObject.getMrlShortDesc(),
			 vObject.getMrlTypeNt(), vObject.getMrlType(), vObject.getSourceTypeNt(), vObject.getSourceType(),
			 vObject.getMrlAttribute01(), vObject.getMrlAttribute02(), vObject.getMrlAttribute03(),
			 vObject.getMrlAttribute04(), vObject.getMrlAttribute05(), vObject.getMrlAttribute06(),
			 vObject.getMrlAttribute07(), vObject.getMrlAttribute08(), vObject.getMrlAttribute09(),
			 vObject.getMrlAttribute10(), vObject.getMrlControlLineBs(), vObject.getMrlControlLinePl(),
			 vObject.getMrlStatusNt(), vObject.getMrlStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(MrlLinesVb vObject){
		String query = "Insert Into MRL_LINES_PEND( " + 
		"MRL_LINE, MRL_DESCRIPTION, MRL_SHORT_DESC, MRL_TYPE_NT, MRL_TYPE, SOURCE_TYPE_NT, " + 
			" SOURCE_TYPE, MRL_ATTRIBUTE_01, MRL_ATTRIBUTE_02, MRL_ATTRIBUTE_03, MRL_ATTRIBUTE_04, " + 
			" MRL_ATTRIBUTE_05, MRL_ATTRIBUTE_06, MRL_ATTRIBUTE_07, MRL_ATTRIBUTE_08, MRL_ATTRIBUTE_09, " + 
			" MRL_ATTRIBUTE_10, MRL_CONTROL_LINE_BS, MRL_CONTROL_LINE_PL, MRL_STATUS_NT, MRL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMrlLine(), vObject.getMrlDescription(), vObject.getMrlShortDesc(), 
			 vObject.getMrlTypeNt(), vObject.getMrlType(), vObject.getSourceTypeNt(), vObject.getSourceType(), 
			 vObject.getMrlAttribute01(), vObject.getMrlAttribute02(), vObject.getMrlAttribute03(), 
			 vObject.getMrlAttribute04(), vObject.getMrlAttribute05(), vObject.getMrlAttribute06(), 
			 vObject.getMrlAttribute07(), vObject.getMrlAttribute08(), vObject.getMrlAttribute09(), 
			 vObject.getMrlAttribute10(), vObject.getMrlControlLineBs(), vObject.getMrlControlLinePl(), 
			 vObject.getMrlStatusNt(), vObject.getMrlStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MrlLinesVb vObject){
		String query = "Update MRL_LINES Set " + 
		"MRL_DESCRIPTION = ?, MRL_SHORT_DESC = ?, MRL_TYPE_NT = ?, MRL_TYPE = ?, SOURCE_TYPE_NT = ?, " + 
		" SOURCE_TYPE = ?, MRL_ATTRIBUTE_01 = ?, MRL_ATTRIBUTE_02 = ?, MRL_ATTRIBUTE_03 = ?, " + 
		" MRL_ATTRIBUTE_04 = ?, MRL_ATTRIBUTE_05 = ?, MRL_ATTRIBUTE_06 = ?, MRL_ATTRIBUTE_07 = ?, " + 
		" MRL_ATTRIBUTE_08 = ?, MRL_ATTRIBUTE_09 = ?, MRL_ATTRIBUTE_10 = ?, MRL_CONTROL_LINE_BS = ?, " + 
		" MRL_CONTROL_LINE_PL = ?, MRL_STATUS_NT = ?, MRL_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? ";

		Object args[] = {vObject.getMrlDescription(), vObject.getMrlShortDesc(), vObject.getMrlTypeNt(),
		 vObject.getMrlType(), vObject.getSourceTypeNt(), vObject.getSourceType(), vObject.getMrlAttribute01(),
		 vObject.getMrlAttribute02(), vObject.getMrlAttribute03(), vObject.getMrlAttribute04(),
		 vObject.getMrlAttribute05(), vObject.getMrlAttribute06(), vObject.getMrlAttribute07(),
		 vObject.getMrlAttribute08(), vObject.getMrlAttribute09(), vObject.getMrlAttribute10(),
		 vObject.getMrlControlLineBs(), vObject.getMrlControlLinePl(), vObject.getMrlStatusNt(),
		 vObject.getMrlStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MrlLinesVb vObject){
		String query = "Update MRL_LINES_PEND Set " + 
		"MRL_DESCRIPTION = ?, MRL_SHORT_DESC = ?, MRL_TYPE_NT = ?, MRL_TYPE = ?, SOURCE_TYPE_NT = ?, " +
		"SOURCE_TYPE = ?, MRL_ATTRIBUTE_01 = ?, MRL_ATTRIBUTE_02 = ?, MRL_ATTRIBUTE_03 = ?, " +
		"MRL_ATTRIBUTE_04 = ?, MRL_ATTRIBUTE_05 = ?, MRL_ATTRIBUTE_06 = ?, MRL_ATTRIBUTE_07 = ?, " +
		"MRL_ATTRIBUTE_08 = ?, MRL_ATTRIBUTE_09 = ?, MRL_ATTRIBUTE_10 = ?, MRL_CONTROL_LINE_BS = ?, " +
		"MRL_CONTROL_LINE_PL = ?, MRL_STATUS_NT = ?, MRL_STATUS = ?, RECORD_INDICATOR_NT = ?, " +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? ";

		Object args[] = {vObject.getMrlDescription(), vObject.getMrlShortDesc(), vObject.getMrlTypeNt(), 
		vObject.getMrlType(), vObject.getSourceTypeNt(), vObject.getSourceType(), vObject.getMrlAttribute01(), 
		vObject.getMrlAttribute02(), vObject.getMrlAttribute03(), vObject.getMrlAttribute04(), 
		vObject.getMrlAttribute05(), vObject.getMrlAttribute06(), vObject.getMrlAttribute07(), 
		vObject.getMrlAttribute08(), vObject.getMrlAttribute09(), vObject.getMrlAttribute10(), 
		vObject.getMrlControlLineBs(), vObject.getMrlControlLinePl(), vObject.getMrlStatusNt(), 
		vObject.getMrlStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MrlLinesVb vObject){
		String query = "Delete From MRL_LINES Where " + 
		"MRL_LINE = ? " ;

		Object args[] = {vObject.getMrlLine()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MrlLinesVb vObject){
		String query = "Delete From MRL_LINES_PEND Where " + 
		"MRL_LINE = ? " ;
		Object args[] = {vObject.getMrlLine()};
		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MrlLinesVb vObject){
		String query = "Delete From MRL_LINES_UPL Where " + 
		"MRL_LINE = ? " ;
		Object args[] = {vObject.getMrlLine()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MrlLinesVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MRL_LINE:" + vObject.getMrlLine();
			// Now concatenate the error message that has been sent
			if (Constants.APPROVE.equalsIgnoreCase(strOperation))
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
	protected String getAuditString(MrlLinesVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getMrlLine() != null)
				strAudit.append(vObject.getMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlDescription() != null)
				strAudit.append(vObject.getMrlDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlShortDesc() != null)
				strAudit.append(vObject.getMrlShortDesc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMrlTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlType());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceType());
			strAudit.append("!|#");
			if(vObject.getMrlAttribute01() != null)
				strAudit.append(vObject.getMrlAttribute01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute02() != null)
				strAudit.append(vObject.getMrlAttribute02().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute03() != null)
				strAudit.append(vObject.getMrlAttribute03().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute04() != null)
				strAudit.append(vObject.getMrlAttribute04().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute05() != null)
				strAudit.append(vObject.getMrlAttribute05().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute06() != null)
				strAudit.append(vObject.getMrlAttribute06().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute07() != null)
				strAudit.append(vObject.getMrlAttribute07().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute08() != null)
				strAudit.append(vObject.getMrlAttribute08().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute09() != null)
				strAudit.append(vObject.getMrlAttribute09().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlAttribute10() != null)
				strAudit.append(vObject.getMrlAttribute10().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlControlLineBs() != null)
				strAudit.append(vObject.getMrlControlLineBs().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMrlControlLinePl() != null)
				strAudit.append(vObject.getMrlControlLinePl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMrlStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlStatus());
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(MrlLinesVb vObject) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		List<MrlBalanceTypesVb> objCollection = null;
		List<MrlCalculationsVb> objCollection1 = null;
		List<MrlMappingsVb> objCollection2 = null;
		try {
			retVal = insertUplRecord(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getMrlBalanceTypeList() != null){
				for (MrlBalanceTypesVb vObjectlocal: vObject.getMrlBalanceTypeList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getMrlBalanceTypesDao().insertUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			if(vObject.getMrlCalculationsList() != null){
				for (MrlCalculationsVb vObjectlocal: vObject.getMrlCalculationsList()) {
					if(!vObjectlocal.isChecked())continue;
					vObjectlocal.setMrlLine(vObject.getMrlLine());
					retVal = getMrlCalculationsDao().insertUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			if(vObject.getMrlMappingList() != null){
				for (MrlMappingsVb vObjectlocal: vObject.getMrlMappingList()) {
					if(!vObjectlocal.isChecked())continue;
					retVal = getMrlMappingsDao().insertUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			
			if(Constants.MODIFY.equalsIgnoreCase(strCurrentOperation)){
				objCollection=(ArrayList)getMrlBalanceTypesDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0){
					for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						MrlBalanceTypesVb object = (MrlBalanceTypesVb) iterator.next();
						object.setChecked(true);
					}	
					for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						MrlBalanceTypesVb object = (MrlBalanceTypesVb) iterator.next();
						for (Iterator iterator2 = vObject.getMrlBalanceTypeList().iterator(); iterator2.hasNext();) {
							MrlBalanceTypesVb lObject = (MrlBalanceTypesVb) iterator2.next();
							if(object.getBalType()==lObject.getBalType() && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					for (MrlBalanceTypesVb object: objCollection) {
						object.setChecked(true);
						doDeleteUplRecords(vObject);
						retVal = getMrlBalanceTypesDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}					
				}
			}
			if(Constants.MODIFY.equalsIgnoreCase(strCurrentOperation)){
				objCollection1=(ArrayList)getMrlCalculationsDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection1!=null && objCollection1.size()>0 ){
					for (Iterator iterator = objCollection1.iterator(); iterator.hasNext();) {
						MrlCalculationsVb object = (MrlCalculationsVb) iterator.next();
						object.setChecked(true);
					}	
					for (Iterator iterator = objCollection1.iterator(); iterator.hasNext();) {
						MrlCalculationsVb object = (MrlCalculationsVb) iterator.next();
						for (Iterator iterator2 = vObject.getMrlCalculationsList().iterator(); iterator2.hasNext();) {
							MrlCalculationsVb lObject = (MrlCalculationsVb) iterator2.next();
							if(object.getBalType()==lObject.getBalType() && object.getMrlSequence().equalsIgnoreCase(lObject.getMrlSequence()) && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					exceptionCode=insertUplCalculations(vObject,objCollection1);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}					
				}
			}
			if(Constants.MODIFY.equalsIgnoreCase(strCurrentOperation)){
				objCollection2=(ArrayList)getMrlMappingsDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection2!=null && objCollection2.size()>0 ){
					for (Iterator iterator = objCollection2.iterator(); iterator.hasNext();) {
						MrlMappingsVb object = (MrlMappingsVb) iterator.next();
						object.setChecked(true);
					}	
					for (Iterator iterator = objCollection2.iterator(); iterator.hasNext();) {
						MrlMappingsVb object = (MrlMappingsVb) iterator.next();
						for (Iterator iterator2 = vObject.getMrlMappingList().iterator(); iterator2.hasNext();) {
							MrlMappingsVb lObject = (MrlMappingsVb) iterator2.next();
							if(object.getBalType()==lObject.getBalType() && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					exceptionCode=insertUplMappings(vObject,objCollection2);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}					
				}
			}			
			if(Constants.APPROVE.equalsIgnoreCase(strCurrentOperation) && !isMrlBalTypesChecked(vObject.getMrlBalanceTypeList())){
				objCollection = getMrlBalanceTypesDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection != null && objCollection.size()>0){
					for (MrlBalanceTypesVb object: objCollection) {
						object.setChecked(true);
						retVal = getMrlBalanceTypesDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			} 
			List<MrlCalculationsVb> objCalCollection = null;
			if(Constants.APPROVE.equalsIgnoreCase(strCurrentOperation) && !isMrlCalcChecked(vObject.getMrlCalculationsList())){
				objCalCollection = getMrlCalculationsDao().getPendingRecordsByMrlLine(vObject);
				if(objCalCollection != null && objCalCollection.size()>0){
					for (MrlCalculationsVb object: objCalCollection) {
						object.setChecked(true);
						retVal = getMrlCalculationsDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			}
			List<MrlMappingsVb> objMappingCollection = null;
			if(Constants.APPROVE.equalsIgnoreCase(strCurrentOperation) && !isMrlMapChecked(vObject.getMrlMappingList())){
				objMappingCollection = getMrlMappingsDao().getPendingRecordsByMrlLine(vObject);
				if(objMappingCollection != null && objMappingCollection.size()>0){
					for (MrlMappingsVb object: objMappingCollection) {
						object.setChecked(true);
						retVal = getMrlMappingsDao().insertUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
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
	private ExceptionCode insertUplCalculations(MrlLinesVb vObject,List<MrlCalculationsVb> objCollection1)throws Exception{
		ExceptionCode exceptionCode=null;
		if( objCollection1!=null && objCollection1.size()>0){
			for (Iterator iterator =objCollection1.iterator(); iterator.hasNext();) {
				MrlCalculationsVb vObjectlocal = (MrlCalculationsVb) iterator.next();
				if(!vObjectlocal.isChecked())continue;
				retVal=getMrlCalculationsDao().insertUplRecord(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
//					strErrorDesc+=exceptionCode.getErrorMsg();
					return getResultObject(Constants.ERRONEOUS_OPERATION);
				}	
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode insertUplMappings(MrlLinesVb vObject,List<MrlMappingsVb> objCollection1)throws Exception{
		if( objCollection1!=null && objCollection1.size()>0){
			for (Iterator iterator =objCollection1.iterator(); iterator.hasNext();) {
				MrlMappingsVb vObjectlocal = (MrlMappingsVb) iterator.next();
				if(!vObjectlocal.isChecked())continue;
				retVal=getMrlMappingsDao().insertUplRecord(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					return getResultObject(Constants.ERRONEOUS_OPERATION);
				}
			}
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(MrlLinesVb vObject) {
		try {
			deleteUplRecord(vObject);
			getMrlBalanceTypesDao().deleteUplRecord(vObject);
			getMrlCalculationsDao().deleteUplRecord(vObject);
			getMrlMappingsDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	private boolean isMrlBalTypesChecked(List<MrlBalanceTypesVb> collection){
		if(collection==null|| collection.size()==0)return false;
		for (MrlBalanceTypesVb object:collection) {
			if(object.isChecked())return true;			
		}
		return false;
	}
	private boolean isMrlCalcChecked(List collection){
		if(collection==null|| collection.size()==0)return false;
		for (Iterator iterator = collection.iterator(); iterator.hasNext();) {
			MrlCalculationsVb object = (MrlCalculationsVb) iterator.next();
			if(object.isChecked())return true;			
		}
		return false;
	}
	private boolean isMrlMapChecked(List collection){
		if(collection==null|| collection.size()==0)return false;
		for (Iterator iterator = collection.iterator(); iterator.hasNext();) {
			MrlMappingsVb object = (MrlMappingsVb) iterator.next();
			if(object.isChecked())return true;			
		}
		return false;
	}	
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(MrlLinesVb vObject) throws RuntimeCustomException {
		List<MrlLinesVb> collTemp = null;
		ResourceBundle rsb = CommonUtils.getResourceManger();
		strApproveOperation = Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		MrlLinesVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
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
		vObjectLocal = collTemp.get(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(MrlBalanceTypesVb lObject : vObject.getMrlBalanceTypeList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getMrlBalanceTypesDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getMrlBalanceTypeList());
				}else{
					exceptionCode = getMrlBalanceTypesDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getMrlBalanceTypeList());
				}
			}
		}
		for(MrlCalculationsVb lObject : vObject.getMrlCalculationsList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getMrlCalculationsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofCalcChildDelete(lObject, vObject.getMrlCalculationsList());
				}else{
					exceptionCode = getMrlCalculationsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofCalcChildDelete(lObject, vObject.getMrlCalculationsList());
				}
			}
		}
		for(MrlMappingsVb lObject : vObject.getMrlMappingList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				if(lObject.isNewRecord()){
					exceptionCode = getMrlMappingsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getMrlMappingsDao().doUpdateApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		}		
		deleteCalculationsInApproved(vObject);
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(MrlLinesVb vObject) throws RuntimeCustomException {
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<MrlLinesVb> collTemp = null;
		MrlLinesVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = false;
		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null)
		{
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0)
		{
			vObjectlocal = collTemp.get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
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
			}
		
		}
		else
		{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setVerifier(0);
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		for(MrlBalanceTypesVb lObject : vObject.getMrlBalanceTypeList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlBalanceTypesDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getMrlBalanceTypeList());
				}else{
					exceptionCode = getMrlBalanceTypesDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateofBalTypeChildDelete(lObject, vObject.getMrlBalanceTypeList());
				}
			}
		}
		if(vObject.getMrlCalculationsList()!=null){
			for(MrlCalculationsVb lObject : vObject.getMrlCalculationsList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					if(lObject.isNewRecord()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getMrlCalculationsDao().doInsertRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateofCalcChildDelete(lObject, vObject.getMrlCalculationsList());
					}else{
						exceptionCode = getMrlCalculationsDao().doUpdateRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						updateofCalcChildDelete(lObject, vObject.getMrlCalculationsList());
					}
				}
			}
		}
		for(MrlMappingsVb lObject : vObject.getMrlMappingList()){
			if(lObject.isChecked()){
				isChildSelected = true;
				if(lObject.isNewRecord()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlMappingsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}else{
					exceptionCode = getMrlMappingsDao().doUpdateRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		}		
		deleteCalculationsInPending(vObject);
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	
	private void updateofBalTypeChildDelete(MrlBalanceTypesVb vObject,List<MrlBalanceTypesVb> mrlBalanceTypes){
		if(mrlBalanceTypes == null || mrlBalanceTypes.isEmpty() || vObject == null)
			return;
		for(MrlBalanceTypesVb lObject :mrlBalanceTypes){
			if(lObject.getBalType() == vObject.getBalType()){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setMrlBalStatus(vObject.getMrlBalStatus());
			}
		}
	}	
	private void updateofCalcChildDelete(MrlCalculationsVb vObject,List<MrlCalculationsVb> mrlCalculations){
		if(mrlCalculations == null || mrlCalculations.isEmpty() || vObject == null)
			return;
		for(MrlCalculationsVb lObject :mrlCalculations){
			if(lObject.getMrlSequence().equalsIgnoreCase(vObject.getMrlSequence())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setMrlCalcStatus(vObject.getMrlCalcStatus());
			}
		}
	}
	private void deleteCalculationsInApproved(MrlLinesVb vObject){
		try{
			ArrayList objCollection=null;
			if(!isValidDataSource(vObject)){
				objCollection=(ArrayList)getMrlCalculationsDao().getApproveRecordsByMrlLine(vObject);
				for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlCalculationsVb object = (MrlCalculationsVb) iterator.next();
					getMrlCalculationsDao().doDeleteAppr(object);
				}
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public ExceptionCode doRejectRecord(MrlLinesVb vObject)throws RuntimeCustomException {
		MrlLinesVb vObjectlocal = null;
		List<MrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		try {
			boolean isChildSelected = false;
			MrlAttributesVb dObjVb = new MrlAttributesVb();
			dObjVb.setRecordIndicator(4);
			List<MrlAttributesVb> pList = (List<MrlAttributesVb>) getMrlAttributesDao().getQueryPopupResults(dObjVb);
			for(MrlAttributesVb mrlAttributesVb:pList){
					exceptionCode = getMrlAttributesDao().doRejectRecord(mrlAttributesVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failed")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal = exceptionCode.getErrorCode();
						throw buildRuntimeCustomException(exceptionCode);
					}
			}
			if(vObject.getMrlCalculationsList()!=null){
				for(MrlCalculationsVb lObject : vObject.getMrlCalculationsList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						isChildSelected = true;
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getMrlCalculationsDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
						if (retVal != Constants.SUCCESSFUL_OPERATION){
				   			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				   			throw buildRuntimeCustomException(exceptionCode);
				   		}					
					}
				}
			}
			for(MrlMappingsVb lObject : vObject.getMrlMappingList()){
				if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
					isChildSelected = true;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlMappingsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}					
				}
			}			
			for(MrlBalanceTypesVb lObject : vObject.getMrlBalanceTypeList()){
				if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
					isChildSelected = true;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlBalanceTypesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}					
				}
			}			
			if(!isChildSelected){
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
				vObjectlocal = collTemp.get(0);
				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
				if (retVal == 0){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				MrlCalculationsVb dObj = new MrlCalculationsVb();
				dObj.setMrlLine(vObject.getMrlLine());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<MrlCalculationsVb> mrlCalculations = (List<MrlCalculationsVb>) getMrlCalculationsDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			
				for(MrlCalculationsVb lObject : mrlCalculations){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlCalculationsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getMrlCalculationsList());
				}
				MrlMappingsVb dObjVb2 = new MrlMappingsVb();
				dObjVb2.setMrlLine(vObject.getMrlLine());
				dObjVb2.setRecordIndicator(4);
				dObjVb2.setVerificationRequired(vObject.isVerificationRequired());
				dObjVb2.setStaticDelete(vObject.isStaticDelete());
				List<MrlMappingsVb> mrlMapppings = (List<MrlMappingsVb>) getMrlMappingsDao().getQueryResults(dObjVb2, Constants.STATUS_PENDING);
			
				for(MrlMappingsVb lObject : mrlMapppings){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlMappingsDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}				
				MrlBalanceTypesVb dObjTypesVb = new MrlBalanceTypesVb();
				dObjTypesVb.setMrlLine(vObject.getMrlLine());
				dObjTypesVb.setRecordIndicator(4);
				dObjTypesVb.setVerificationRequired(vObject.isVerificationRequired());
				dObjTypesVb.setStaticDelete(vObject.isStaticDelete());
				List<MrlBalanceTypesVb> mrlBalanceTypes = (List<MrlBalanceTypesVb>) getMrlBalanceTypesDao().getQueryResults(dObjTypesVb, Constants.STATUS_PENDING);
				for(MrlBalanceTypesVb lObject : mrlBalanceTypes){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlBalanceTypesDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("reject")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofBalTypeDelete(lObject, vObject.getMrlBalanceTypeList());
				}				
				if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}				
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
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(MrlLinesVb vObject) throws RuntimeCustomException{
		List<MrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		ResourceBundle rsb = CommonUtils.getResourceManger();
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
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
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (collTemp.get(0).getRecordIndicator() == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			vObject.setVerifier(0);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		for(MrlBalanceTypesVb lObject : vObject.getMrlBalanceTypeList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMrlBalanceTypesDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}				
				updateRIofBalTypeDelete(lObject, vObject.getMrlBalanceTypeList());
			}
		}
		if(vObject.getMrlCalculationsList()!=null){
			for(MrlCalculationsVb lObject : vObject.getMrlCalculationsList()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlCalculationsDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}				
					updateRIofChildDelete(lObject, vObject.getMrlCalculationsList());
				}
			}
		}
		for(MrlMappingsVb lObject : vObject.getMrlMappingList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMrlMappingsDao().doInsertRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}			
			}
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}

	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(MrlLinesVb vObject) throws RuntimeCustomException{
		ResourceBundle rsb = CommonUtils.getResourceManger();
		List<MrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}

		for(MrlBalanceTypesVb lObject : vObject.getMrlBalanceTypeList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMrlBalanceTypesDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofBalTypeDelete(lObject, vObject.getMrlBalanceTypeList());
			}
		}
		if(vObject.getMrlCalculationsList()!=null){
			for(MrlCalculationsVb lObject : vObject.getMrlCalculationsList()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlCalculationsDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getMrlCalculationsList());
				}
			}
		}
		for(MrlMappingsVb lObject : vObject.getMrlMappingList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMrlMappingsDao().doInsertApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index = exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("add")+" - "+rsb.getString("failed")+" - ", " ");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}		
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}	
	
	@Override
	public ExceptionCode doApproveRecord(MrlLinesVb vObject, boolean staticDelete) throws RuntimeCustomException {
		MrlLinesVb oldContents = null;
		MrlLinesVb vObjectlocal = null;
		List<MrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = Constants.APPROVE;
		boolean flag=true;
		setServiceDefaults();
		ResourceBundle rsb = CommonUtils.getResourceManger();
		try {
			MrlAttributesVb dObjVb = new MrlAttributesVb();
			MrlAttributeLevelsVb vObjectLevel = new MrlAttributeLevelsVb();
			dObjVb.setRecordIndicator(4);
			List<MrlAttributesVb> pList = (List<MrlAttributesVb>) getMrlAttributesDao().getQueryPopupResults(dObjVb);
			if(pList!= null &&  !pList.isEmpty()){
				vObjectLevel.setMrlAttributesList(pList);
				exceptionCode = getMrlAttributesDao().doInsertUplRecord(vObjectLevel);
				for(MrlAttributesVb frlAttributesVb:pList){
					exceptionCode = getMrlAttributesDao().doApproveRecord(frlAttributesVb,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						retVal = exceptionCode.getErrorCode();
						throw buildRuntimeCustomException(exceptionCode);
					}
				}
			}
			if(vObject.getMrlCalculationsList()!=null){
				for(MrlCalculationsVb lObject : vObject.getMrlCalculationsList()){
					if(isAlreadyApproved(lObject)|| !lObject.isChecked())continue;
					flag=false;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlCalculationsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getMrlCalculationsList());
				}
			}
			for(MrlMappingsVb lObject : vObject.getMrlMappingList()){
				if(lObject.isChecked()){
					flag=false;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getMrlMappingsDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}			
			for(MrlBalanceTypesVb lObject : vObject.getMrlBalanceTypeList()){
				if(isAlreadyApproved(lObject) || !lObject.isChecked())continue;
				flag=false;
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getMrlBalanceTypesDao().doApproveRecord(lObject,staticDelete);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst(rsb.getString("mrlLines")+" - "+rsb.getString("approve")+" - "+rsb.getString("failded")+" -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofBalTypeDelete(lObject, vObject.getMrlBalanceTypeList());
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}				
			}
			// See if such a pending request exists in the pending table
		   	ArrayList objCollection=null;
		 	objCollection = (ArrayList)doSelectPendingRecord(vObject);
			//If no child records found to approve,approve the header and its childs
			//if the delete pending approval delete the header and its childs
			boolean isAlreadyApproved=isAlreadyApproved(vObject);
			
			if(flag || (!isAlreadyApproved && vObject.getRecordIndicator() == Constants.STATUS_INSERT)){
				collTemp = doSelectPendingRecord(vObject);
				
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.isEmpty()){
					exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
					throw buildRuntimeCustomException(exceptionCode);
				}
	
				vObjectlocal = collTemp.get(0);
				vObjectlocal.setVerifier(intCurrentUserId);
				if (vObjectlocal.getMaker() == intCurrentUserId){
					exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If it's NOT addition, collect the existing record contents from the
				// Approved table and keep it aside, for writing audit information later.
				if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
				{
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					oldContents = collTemp.get(0);
				}
				if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
				{
					// Write the contents of the Pending table record to the Approved table
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					retVal = doInsertionAppr(vObjectlocal);
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
					vObject.setDateCreation(systemDate);
					// Set the current operation to write to audit log
					strApproveOperation = Constants.ADD;
				}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
					collTemp = selectApprovedRecord(vObject);
					if (collTemp == null){
						exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// If record already exists in the approved table, reject the addition
					if (collTemp.size() > 0 ){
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
					strApproveOperation = Constants.MODIFY;
				}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
					if(staticDelete){
						// Update the existing record status in the Approved table to delete
						vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
						vObjectlocal.setMrlStatus(Constants.PASSIVATE);
						retVal = doUpdateAppr(vObjectlocal);
						vObject.setMrlStatus(Constants.PASSIVATE); //monday
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}else{
						// Delete the existing record from the Approved table 
						retVal = doDeleteAppr(vObjectlocal);
						vObject.setRecordIndicator(-1);//monday
						String systemDate = getSystemDate();
						vObject.setDateLastModified(systemDate);
					}
					if (retVal != Constants.SUCCESSFUL_OPERATION){
						exceptionCode = getResultObject(retVal);
						throw buildRuntimeCustomException(exceptionCode);
					}
					// Set the current operation to write to audit log
					strApproveOperation = Constants.DELETE;
				}
				else{
					exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
					throw buildRuntimeCustomException(exceptionCode);
				}
	
				// Delete the record from the Pending table
				retVal = deletePendingRecord(vObjectlocal);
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
			}
			if (objCollection != null && objCollection.size() > 0){
				MrlLinesVb vObjectLocal=(MrlLinesVb) objCollection.get(0);
				//IF the MRL Line status is INACTIVE/DELETE remove all the pending records
				if(vObjectLocal!=null && vObjectLocal.getRecordIndicator()==3){	
					objCollection=(ArrayList)getMrlBalanceTypesDao().getPendingRecordsByMrlLine(vObject);
					if(objCollection!=null && objCollection.size()>0){
						for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
							 MrlBalanceTypesVb lObjBalTypesVb = (MrlBalanceTypesVb) iterator.next();
							exceptionCode=getMrlBalanceTypesDao().doRejectRecord(lObjBalTypesVb);
						}
					}
					
					objCollection=(ArrayList)getMrlCalculationsDao().getPendingRecordsByMrlLine(vObject);
					if(objCollection!=null && objCollection.size()>0 ){
						for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
							MrlCalculationsVb lObjCalcsVb = (MrlCalculationsVb) iterator.next();
							exceptionCode=getMrlCalculationsDao().doRejectRecord(lObjCalcsVb);
						}
					}
					objCollection=(ArrayList)getMrlMappingsDao().getPendingRecordsByMrlLine(vObject);
					if(objCollection!=null && objCollection.size()>0 ){
						for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
							MrlMappingsVb lObjCalcsVb = (MrlMappingsVb) iterator.next();
							exceptionCode=getMrlMappingsDao().doRejectRecord(lObjCalcsVb);
						}
					}					
				}
			}
			if(flag){
				objCollection=(ArrayList)getMrlBalanceTypesDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						MrlBalanceTypesVb lObjBalTypesVb = (MrlBalanceTypesVb) iterator.next();
						exceptionCode=getMrlBalanceTypesDao().doApproveRecord(lObjBalTypesVb,vObject.isStaticDelete());
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}	
					}
				}
				
				objCollection=(ArrayList)getMrlCalculationsDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0 ){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						MrlCalculationsVb lObjCalcsVb = (MrlCalculationsVb) iterator.next();
						exceptionCode=getMrlCalculationsDao().doApproveRecord(lObjCalcsVb,vObject.isStaticDelete());
						if (exceptionCode.getErrorCode()!=Constants.NO_SUCH_PENDING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}	
					}
				}
				objCollection=(ArrayList)getMrlMappingsDao().getPendingRecordsByMrlLine(vObject);
				if(objCollection!=null && objCollection.size()>0 ){
					for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
						MrlMappingsVb lObjCalcsVb = (MrlMappingsVb) iterator.next();
						exceptionCode=getMrlMappingsDao().doApproveRecord(lObjCalcsVb,vObject.isStaticDelete());
						if (exceptionCode.getErrorCode()!=Constants.NO_SUCH_PENDING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							strErrorDesc+=exceptionCode.getErrorMsg();
							throw buildRuntimeCustomException(exceptionCode);
						}	
					}
				}				
			}
			objCollection =(ArrayList) doSelectPendingRecord(vObject);
			if(objCollection==null || objCollection.size()==0){
				objCollection=(ArrayList)selectApprovedRecord(vObject);
				if(objCollection==null || objCollection.size() > 0){
					vObject=(MrlLinesVb) objCollection.get(0);
					deleteCalculationsInApproved(vObject);
				}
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

	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(MrlLinesVb vObject){
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		if(!vObject.isVerificationRequired())
			return doDeleteApprRecordAll(vObject);
		else
			return doDeleteRecordAll(vObject);
	}	
	public ExceptionCode doDeleteApprRecordAll(MrlLinesVb vObject)
	{
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();		
		strErrorDesc  = "";
		ExceptionCode exceptionCode=null;
		boolean flag=true;
		//Try inserting MRL Calculations
		if(vObject.getMrlCalculationsList()!=null){
			for(MrlCalculationsVb lObjCalcsVb : vObject.getMrlCalculationsList()){
				if(!lObjCalcsVb.isChecked())continue;
				flag=false;
				lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode=getMrlCalculationsDao().doDeleteApprRecordForNonTrans(lObjCalcsVb);
				updateRIofChildDelete(lObjCalcsVb, vObject.getMrlCalculationsList());
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc+=exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(exceptionCode);
				}	
			}
		}
		for(MrlMappingsVb lObjCalcsVb : vObject.getMrlMappingList()){
			if(!lObjCalcsVb.isChecked())continue;
			flag=false;
			lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
			exceptionCode=getMrlMappingsDao().doDeleteApprRecordForNonTrans(lObjCalcsVb);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		//Try inserting MRL Balance Types
		for(MrlBalanceTypesVb lObjBalTypesVb : vObject.getMrlBalanceTypeList()){
			if(!lObjBalTypesVb.isChecked())continue;
			flag=false;
			lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
			lObjBalTypesVb.setMaker(this.intCurrentUserId);
			lObjBalTypesVb.setVerifier(this.intCurrentUserId);
			exceptionCode=deleteApprRecord(lObjBalTypesVb,vObject.isStaticDelete());
			updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getMrlBalanceTypeList());
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		
		if(flag){
			vObject.setMaker(this.intCurrentUserId);
			vObject.setVerifier(this.intCurrentUserId);
			exceptionCode=deleteApprRecord(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}
			ArrayList objCollection=null;
			objCollection=(ArrayList)getMrlBalanceTypesDao().getApproveRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlBalanceTypesVb lObjBalTypesVb = (MrlBalanceTypesVb) iterator.next();
					if(lObjBalTypesVb.getMrlBalStatus()==Constants.PASSIVATE)continue;
					lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getMrlBalanceTypesDao().doDeleteApprRecordForNonTrans(lObjBalTypesVb);
					updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getMrlBalanceTypeList());
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
			objCollection=(ArrayList)getMrlCalculationsDao().getApproveRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlCalculationsVb lObjCalcsVb = (MrlCalculationsVb) iterator.next();
					if(lObjCalcsVb.getMrlCalcStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getMrlCalculationsDao().doDeleteApprRecordForNonTrans(lObjCalcsVb);
					updateRIofChildDelete(lObjCalcsVb, vObject.getMrlCalculationsList());
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
			objCollection=(ArrayList)getMrlMappingsDao().getApproveRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlMappingsVb lObjCalcsVb = (MrlMappingsVb) iterator.next();
					if(lObjCalcsVb.getMrlMapStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getMrlMappingsDao().doDeleteApprRecordForNonTrans(lObjCalcsVb);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}			
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	public ExceptionCode doDeleteRecordAll(MrlLinesVb vObject)
	{ 
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();		
		ExceptionCode exceptionCode=null;
		boolean flag=true;
		//Try deleting MRL Calculations
		if(vObject.getMrlCalculationsList()!=null){
			for(MrlCalculationsVb lObjCalcsVb : vObject.getMrlCalculationsList()){
				if(!lObjCalcsVb.isChecked())continue;
				flag=false;
				lObjCalcsVb.setMaker(this.intCurrentUserId);
				lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
				exceptionCode=getMrlCalculationsDao().doDeleteRecordForNonTrans(lObjCalcsVb);
				updateRIofChildDelete(lObjCalcsVb, vObject.getMrlCalculationsList());
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					strErrorDesc+=exceptionCode.getErrorMsg();
					throw buildRuntimeCustomException(exceptionCode);
				}	
			}
		}
		for(MrlMappingsVb lObjMappingsVb : vObject.getMrlMappingList()){
			if(!lObjMappingsVb.isChecked())continue;
			flag=false;
			lObjMappingsVb.setMaker(this.intCurrentUserId);
			lObjMappingsVb.setStaticDelete(vObject.isStaticDelete());
			exceptionCode=getMrlMappingsDao().doDeleteRecordForNonTrans(lObjMappingsVb);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}		
		//Try deleting MRL Balance Types

		for(MrlBalanceTypesVb lObjBalTypesVb : vObject.getMrlBalanceTypeList()){
			if(!lObjBalTypesVb.isChecked())continue;
			flag=false;
			lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
			exceptionCode=deleteRecord(lObjBalTypesVb);
			updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getMrlBalanceTypeList());
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		//If no child record selected delete the header.
		//Once record has been deleted, remove all pending records and delete all approved records  
		if(flag){
			vObject.setMaker(this.intCurrentUserId);
			exceptionCode=doDeleteRecordForNonTrans(vObject);
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			ArrayList objCollection=null;
			objCollection=(ArrayList)getMrlBalanceTypesDao().getPendingRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0){
				strErrorDesc+="Pending Balance Types found for the MRL Line["+vObject.getMrlLine()+"],thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			objCollection=(ArrayList)getMrlCalculationsDao().getPendingRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				strErrorDesc+="Pending Calculations found for the MRL Line["+vObject.getMrlLine()+"],thus Delete operation cannot proceed.";
				throw buildRuntimeCustomException(exceptionCode);
			}
			
			objCollection=(ArrayList)getMrlBalanceTypesDao().getApproveRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlBalanceTypesVb lObjBalTypesVb = (MrlBalanceTypesVb) iterator.next();
					if(lObjBalTypesVb.getMrlBalStatus()==Constants.PASSIVATE)continue;
					lObjBalTypesVb.setMaker(this.intCurrentUserId);
					lObjBalTypesVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getMrlBalanceTypesDao().doDeleteRecordForNonTrans(lObjBalTypesVb);
					updateRIofBalTypeDelete(lObjBalTypesVb, vObject.getMrlBalanceTypeList());
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
				
			objCollection=(ArrayList)getMrlCalculationsDao().getApproveRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlCalculationsVb lObjCalcsVb = (MrlCalculationsVb) iterator.next();
					if(lObjCalcsVb.getMrlCalcStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setMaker(this.intCurrentUserId);
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getMrlCalculationsDao().doDeleteRecordForNonTrans(lObjCalcsVb);
					updateRIofChildDelete(lObjCalcsVb, vObject.getMrlCalculationsList());
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}
			objCollection=(ArrayList)getMrlMappingsDao().getApproveRecordsByMrlLine(vObject);
			if(objCollection!=null && objCollection.size()>0 ){
				for ( Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlMappingsVb lObjCalcsVb = (MrlMappingsVb) iterator.next();
					if(lObjCalcsVb.getMrlMapStatus()==Constants.PASSIVATE)continue;
					lObjCalcsVb.setMaker(this.intCurrentUserId);
					lObjCalcsVb.setStaticDelete(vObject.isStaticDelete());
					exceptionCode=getMrlMappingsDao().doDeleteRecordForNonTrans(lObjCalcsVb);
					if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
						continue;
					}
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						strErrorDesc+=exceptionCode.getErrorMsg();
						throw buildRuntimeCustomException(exceptionCode);
					}	
				}
			}			
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	public ExceptionCode deleteRecord(MrlBalanceTypesVb vObject)
	{
		Collection collTemp = null;
		ExceptionCode exceptionCode=null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		exceptionCode=getMrlBalanceTypesDao().doDeleteRecordForNonTrans(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			return exceptionCode;
		}
		collTemp=getMrlCalculationsDao().getPendingRecordsByMrlLineAndBalType(vObject);
		if(collTemp!=null && collTemp.size()>0){
			for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
				MrlCalculationsVb mrlCalculationsVb = (MrlCalculationsVb) iterator.next();
				if(mrlCalculationsVb.getRecordIndicator()!=Constants.STATUS_DELETE){
					strErrorDesc+="Pending Calculations found for the Balance Type["+vObject.getBalType()+"], thus Delete operation cannot proceed.";
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		collTemp=getMrlMappingsDao().getPendingRecordsByMrlLineAndBalType(vObject);
		if(collTemp!=null && collTemp.size()>0){
			for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
				MrlMappingsVb mrlMapVb = (MrlMappingsVb) iterator.next();
				if(mrlMapVb.getRecordIndicator()!=Constants.STATUS_DELETE){
					strErrorDesc+="Pending Calculations found for the Balance Type["+vObject.getBalType()+"], thus Delete operation cannot proceed.";
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}		
		collTemp=getMrlCalculationsDao().getApprovedRecordsByMrlLineAndBalType(vObject);
		if(collTemp==null || collTemp.size()==0)return getResultObject(Constants.SUCCESSFUL_OPERATION);
		for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
			MrlCalculationsVb mrlCalculationsVb = (MrlCalculationsVb) iterator.next();
			if(mrlCalculationsVb.getMrlCalcStatus()==Constants.PASSIVATE)continue;
			mrlCalculationsVb.setMaker(this.intCurrentUserId);
			exceptionCode=getMrlCalculationsDao().doDeleteRecordForNonTrans(mrlCalculationsVb);
			if(exceptionCode.getErrorCode()==Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD){
				continue;
			}
			if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private ExceptionCode deleteApprRecord(MrlBalanceTypesVb vObject,boolean staticDeleteCalculations)
	{
		Collection collTemp = null;
		ExceptionCode exceptionCode=null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		exceptionCode=getMrlBalanceTypesDao().doDeleteApprRecordForNonTrans(vObject);
		if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			return exceptionCode;
		}
		collTemp=getMrlCalculationsDao().getApprovedRecordsByMrlLineAndBalType(vObject);
		if(collTemp==null || collTemp.size()==0)return exceptionCode;
		for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
			MrlCalculationsVb mrlCalculationsVb = (MrlCalculationsVb) iterator.next();
			if(mrlCalculationsVb.getMrlCalcStatus()==Constants.PASSIVATE)continue;
			mrlCalculationsVb.setStaticDelete(staticDeleteCalculations);
			exceptionCode=getMrlCalculationsDao().doDeleteApprRecordForNonTrans(mrlCalculationsVb);
			if (exceptionCode.getErrorCode() !=Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}
		collTemp=getMrlMappingsDao().getApprovedRecordsByMrlLineAndBalType(vObject);
		if(collTemp==null || collTemp.size()==0)return exceptionCode;
		for (Iterator iterator = collTemp.iterator(); iterator.hasNext();) {
			MrlMappingsVb mrlMappingVb = (MrlMappingsVb) iterator.next();
			if(mrlMappingVb.getMrlMapStatus()==Constants.PASSIVATE)continue;
			mrlMappingVb.setStaticDelete(staticDeleteCalculations);
			exceptionCode=getMrlMappingsDao().doDeleteApprRecordForNonTrans(mrlMappingVb);
			if (exceptionCode.getErrorCode() !=Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD && exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				strErrorDesc+=exceptionCode.getErrorMsg();
				throw buildRuntimeCustomException(exceptionCode);
			}	
		}		
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}	
	private ExceptionCode deleteApprRecord(MrlLinesVb vObject) throws RuntimeCustomException {
		List<MrlLinesVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strApproveOperation = Constants.DELETE;
		strErrorDesc  = "";
		strCurrentOperation = Constants.DELETE;
		setServiceDefaults();
		MrlLinesVb vObjectlocal = null;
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
			int intStaticDeletionFlag = getStatus(((ArrayList<MrlLinesVb>)collTemp).get(0));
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
			vObjectlocal = ((ArrayList<MrlLinesVb>)collTemp).get(0);
			vObjectlocal.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObject, Constants.PASSIVATE);
			vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
			setStatus(vObjectlocal, Constants.PASSIVATE);
			retVal = doUpdateAppr(vObjectlocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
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
	private void deleteCalculationsInPending(MrlLinesVb vObject){
		try{
			ArrayList objCollection=null;
			if(!isValidDataSource(vObject)){
				objCollection=(ArrayList)getMrlCalculationsDao().getPendingRecordsByMrlLine(vObject);
				for (Iterator iterator = objCollection.iterator(); iterator.hasNext();) {
					MrlCalculationsVb object = (MrlCalculationsVb) iterator.next();
					getMrlCalculationsDao().doDeleteAppr(object);
				}
			}

		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	private boolean isValidDataSource(MrlLinesVb vObject) throws Exception{
		
		if(vObject.getSourceType()==1 ||vObject.getSourceType()==2 ||vObject.getSourceType()==3 ||vObject.getSourceType()==4  ){
			return true;
		}
		
		return false;
		
	}	
	private void updateRIofChildDelete(MrlCalculationsVb pObject,List<MrlCalculationsVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || pObject == null)
			return;
		for(MrlCalculationsVb lObject :leBookOffsets){
			if(lObject.getBalType() ==pObject.getBalType() && lObject.getMrlSequence().equalsIgnoreCase(pObject.getMrlSequence())){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setMrlCalcStatus(pObject.getMrlCalcStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}	
	private void updateRIofBalTypeDelete(MrlBalanceTypesVb pObject,List<MrlBalanceTypesVb> leBookOffsets){
		if(leBookOffsets == null || leBookOffsets.isEmpty() || pObject == null)
			return;
		for(MrlBalanceTypesVb lObject :leBookOffsets){
			if(lObject.getBalType() ==pObject.getBalType()){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setMrlBalStatus(pObject.getMrlBalStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}	
	private boolean isAlreadyApproved(MrlLinesVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getQueryResultsForReview(vObject,1);
			if (collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}	
	}
	private boolean isAlreadyApproved(MrlCalculationsVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getMrlCalculationsDao().getQueryResultsForReview(vObject,1);
			if (collTemp.isEmpty() ||collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}	
	}	
	
	private boolean isAlreadyApproved(MrlBalanceTypesVb vObject){
		Collection collTemp = null;
		try
		{
			collTemp = getMrlBalanceTypesDao().getQueryResultsForReview(vObject,1);
			if (collTemp == null || collTemp.size() > 0){
				return false;
			}else{
				return true;
			}
		}catch (Exception e) {return false;}	
	}
	public MrlAttributesDao getMrlAttributesDao() {
		return mrlAttributesDao;
	}
	public void setMrlAttributesDao(MrlAttributesDao mrlAttributesDao) {
		this.mrlAttributesDao = mrlAttributesDao;
	}
	public MrlMappingsDao getMrlMappingsDao() {
		return mrlMappingsDao;
	}
	public void setMrlMappingsDao(MrlMappingsDao mrlMappingsDao) {
		this.mrlMappingsDao = mrlMappingsDao;
	}	
}
