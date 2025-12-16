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
import com.vision.vb.MrlBalanceTypesVb;
import com.vision.vb.MrlLinesVb;
import com.vision.vb.MrlMappingsVb;

public class MrlMappingsDao extends AbstractDao<MrlMappingsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				MrlMappingsVb mrlMappingsVb = new MrlMappingsVb();
				mrlMappingsVb.setMrlLine(rs.getString("MRL_LINE"));
				mrlMappingsVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				mrlMappingsVb.setBalType(rs.getInt("BAL_TYPE"));
				mrlMappingsVb.setMgtLine01(rs.getString("MGT_LINE_01"));
				mrlMappingsVb.setMgtLine02(rs.getString("MGT_LINE_02"));
				mrlMappingsVb.setMgtLine03(rs.getString("MGT_LINE_03"));
				mrlMappingsVb.setMgtLine04(rs.getString("MGT_LINE_04"));
				mrlMappingsVb.setMgtLine05(rs.getString("MGT_LINE_05"));
				mrlMappingsVb.setMgtLine06(rs.getString("MGT_LINE_06"));
				mrlMappingsVb.setMgtLine07(rs.getString("MGT_LINE_07"));
				mrlMappingsVb.setMgtLine08(rs.getString("MGT_LINE_08"));
				mrlMappingsVb.setMgtLine09(rs.getString("MGT_LINE_09"));
				mrlMappingsVb.setMgtLine10(rs.getString("MGT_LINE_10"));
				mrlMappingsVb.setMgtLine11(rs.getString("MGT_LINE_11"));
				mrlMappingsVb.setMgtLine12(rs.getString("MGT_LINE_12"));
				mrlMappingsVb.setMgtLine13(rs.getString("MGT_LINE_13"));
				mrlMappingsVb.setMgtLine14(rs.getString("MGT_LINE_14"));
				mrlMappingsVb.setMgtLine15(rs.getString("MGT_LINE_15"));
				mrlMappingsVb.setMgtLine16(rs.getString("MGT_LINE_16"));
				mrlMappingsVb.setMgtLine17(rs.getString("MGT_LINE_17"));
				mrlMappingsVb.setMgtLine18(rs.getString("MGT_LINE_18"));
				mrlMappingsVb.setMgtLine19(rs.getString("MGT_LINE_19"));
				mrlMappingsVb.setMgtLine20(rs.getString("MGT_LINE_20"));
				mrlMappingsVb.setMrlMapStatusNt(rs.getInt("MRL_MAP_STATUS_NT"));
				mrlMappingsVb.setMrlMapStatus(rs.getInt("MRL_MAP_STATUS"));
				mrlMappingsVb.setDbStatus(rs.getInt("MRL_MAP_STATUS"));
				mrlMappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				mrlMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				mrlMappingsVb.setMaker(rs.getInt("MAKER"));
				mrlMappingsVb.setVerifier(rs.getInt("VERIFIER"));
				mrlMappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				mrlMappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				mrlMappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return mrlMappingsVb;
			}
		};
		return mapper;
	}

	public List<MrlMappingsVb> getQueryResults(MrlMappingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.MGT_LINE_01,TAppr.MGT_LINE_02,TAppr.MGT_LINE_03,TAppr.MGT_LINE_04, " + 
			"TAppr.MGT_LINE_05,TAppr.MGT_LINE_06,TAppr.MGT_LINE_07,TAppr.MGT_LINE_08,TAppr.MGT_LINE_09, " + 
			"TAppr.MGT_LINE_10,TAppr.MGT_LINE_11,TAppr.MGT_LINE_12,TAppr.MGT_LINE_13,TAppr.MGT_LINE_14, " + 
			"TAppr.MGT_LINE_15,TAppr.MGT_LINE_16,TAppr.MGT_LINE_17,TAppr.MGT_LINE_18,TAppr.MGT_LINE_19, " + 
			"TAppr.MGT_LINE_20,TAppr.MRL_MAP_STATUS_NT,TAppr.MRL_MAP_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MRL_MAPPINGS TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From MRL_MAPPINGS_PEND TPend Where " + 
			"TAppr.MRL_LINE = TPend.MRL_LINE " + 
			"And TAppr.BAL_TYPE = TPend.BAL_TYPE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.MGT_LINE_01,TPend.MGT_LINE_02,TPend.MGT_LINE_03,TPend.MGT_LINE_04, " + 
			"TPend.MGT_LINE_05,TPend.MGT_LINE_06,TPend.MGT_LINE_07,TPend.MGT_LINE_08,TPend.MGT_LINE_09, " + 
			"TPend.MGT_LINE_10,TPend.MGT_LINE_11,TPend.MGT_LINE_12,TPend.MGT_LINE_13,TPend.MGT_LINE_14, " + 
			"TPend.MGT_LINE_15,TPend.MGT_LINE_16,TPend.MGT_LINE_17,TPend.MGT_LINE_18,TPend.MGT_LINE_19, " + 
			"TPend.MGT_LINE_20,TPend.MRL_MAP_STATUS_NT,TPend.MRL_MAP_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From MRL_MAPPINGS_PEND TPend ");

		try
		{
			if (ValidationUtil.isValid(dObj.getMrlLine()))
			{
				params.addElement(dObj.getMrlLine().toUpperCase());
				CommonUtils.addToQuery("TAppr.MRL_LINE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE = ?", strBufPending);
			}
			if (dObj.getBalType()!=-1)
			{
				params.addElement(dObj.getBalType());
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (dObj.getMrlMapStatus() != -1)
			{
				params.addElement(dObj.getMrlMapStatus());
				CommonUtils.addToQuery("TAppr.MRL_MAP_STATUS like ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_MAP_STATUS like ?", strBufPending);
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

			String orderBy = " Order By MRL_LINE, BAL_TYPE";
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

	public List<MrlMappingsVb> getQueryResultsForReview(MrlMappingsVb dObj, int intStatus){

		List<MrlMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
			"TAppr.BAL_TYPE,TAppr.MGT_LINE_01,TAppr.MGT_LINE_02,TAppr.MGT_LINE_03,TAppr.MGT_LINE_04, " + 
			"TAppr.MGT_LINE_05,TAppr.MGT_LINE_06,TAppr.MGT_LINE_07,TAppr.MGT_LINE_08,TAppr.MGT_LINE_09, " + 
			"TAppr.MGT_LINE_10,TAppr.MGT_LINE_11,TAppr.MGT_LINE_12,TAppr.MGT_LINE_13,TAppr.MGT_LINE_14, " + 
			"TAppr.MGT_LINE_15,TAppr.MGT_LINE_16,TAppr.MGT_LINE_17,TAppr.MGT_LINE_18,TAppr.MGT_LINE_19, " + 
			"TAppr.MGT_LINE_20,TAppr.MRL_MAP_STATUS_NT,TAppr.MRL_MAP_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_MAPPINGS TAppr " + 
			"Where TAppr.MRL_LINE = ?  And TAppr.BAL_TYPE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
			"TPend.BAL_TYPE,TPend.MGT_LINE_01,TPend.MGT_LINE_02,TPend.MGT_LINE_03,TPend.MGT_LINE_04, " + 
			"TPend.MGT_LINE_05,TPend.MGT_LINE_06,TPend.MGT_LINE_07,TPend.MGT_LINE_08,TPend.MGT_LINE_09, " + 
			"TPend.MGT_LINE_10,TPend.MGT_LINE_11,TPend.MGT_LINE_12,TPend.MGT_LINE_13,TPend.MGT_LINE_14, " + 
			"TPend.MGT_LINE_15,TPend.MGT_LINE_16,TPend.MGT_LINE_17,TPend.MGT_LINE_18,TPend.MGT_LINE_19, " + 
			"TPend.MGT_LINE_20,TPend.MRL_MAP_STATUS_NT,TPend.MRL_MAP_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From MRL_MAPPINGS_PEND TPend " + 
			"Where TPend.MRL_LINE = ?  And TPend.BAL_TYPE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
		objParams[1] = new Integer(dObj.getBalType());	//[BAL_TYPE]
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
	public List<MrlMappingsVb> getPendingRecordsByMrlLine(MrlLinesVb dObj){

		List<MrlMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
				"TAppr.BAL_TYPE,TAppr.MGT_LINE_01,TAppr.MGT_LINE_02,TAppr.MGT_LINE_03,TAppr.MGT_LINE_04, " + 
				"TAppr.MGT_LINE_05,TAppr.MGT_LINE_06,TAppr.MGT_LINE_07,TAppr.MGT_LINE_08,TAppr.MGT_LINE_09, " + 
				"TAppr.MGT_LINE_10,TAppr.MGT_LINE_11,TAppr.MGT_LINE_12,TAppr.MGT_LINE_13,TAppr.MGT_LINE_14, " + 
				"TAppr.MGT_LINE_15,TAppr.MGT_LINE_16,TAppr.MGT_LINE_17,TAppr.MGT_LINE_18,TAppr.MGT_LINE_19, " + 
				"TAppr.MGT_LINE_20,TAppr.MRL_MAP_STATUS_NT,TAppr.MRL_MAP_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
				"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MRL_MAPPINGS_PEND TAppr " + 
				"Where TAppr.MRL_LINE = ?  ");		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
		try
		{
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryPend is null" : strQueryAppr.toString()));
			return null;
		}
	}	
	public List<MrlMappingsVb> getApproveRecordsByMrlLine(MrlLinesVb dObj){

		List<MrlMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryPend = new StringBuffer("Select TPend.MRL_LINE,TPend.BAL_TYPE_NT, " + 
				"TPend.BAL_TYPE,TPend.MGT_LINE_01,TPend.MGT_LINE_02,TPend.MGT_LINE_03,TPend.MGT_LINE_04, " + 
				"TPend.MGT_LINE_05,TPend.MGT_LINE_06,TPend.MGT_LINE_07,TPend.MGT_LINE_08,TPend.MGT_LINE_09, " + 
				"TPend.MGT_LINE_10,TPend.MGT_LINE_11,TPend.MGT_LINE_12,TPend.MGT_LINE_13,TPend.MGT_LINE_14, " + 
				"TPend.MGT_LINE_15,TPend.MGT_LINE_16,TPend.MGT_LINE_17,TPend.MGT_LINE_18,TPend.MGT_LINE_19, " + 
				"TPend.MGT_LINE_20,TPend.MRL_MAP_STATUS_NT,TPend.MRL_MAP_STATUS,TPend.RECORD_INDICATOR_NT, " + 
				"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MRL_MAPPINGS TPend " + 
				"Where TPend.MRL_LINE = ?  ORDER BY TPend.MRL_LINE, TPend.BAL_TYPE ");		

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());	//[MRL_LINE]
		try
		{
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
	
	public List<MrlMappingsVb> getApprovedRecordsByMrlLineAndBalType(MrlBalanceTypesVb dObj){
		List<MrlMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
				"TAppr.BAL_TYPE,TAppr.MGT_LINE_01,TAppr.MGT_LINE_02,TAppr.MGT_LINE_03,TAppr.MGT_LINE_04, " + 
				"TAppr.MGT_LINE_05,TAppr.MGT_LINE_06,TAppr.MGT_LINE_07,TAppr.MGT_LINE_08,TAppr.MGT_LINE_09, " + 
				"TAppr.MGT_LINE_10,TAppr.MGT_LINE_11,TAppr.MGT_LINE_12,TAppr.MGT_LINE_13,TAppr.MGT_LINE_14, " + 
				"TAppr.MGT_LINE_15,TAppr.MGT_LINE_16,TAppr.MGT_LINE_17,TAppr.MGT_LINE_18,TAppr.MGT_LINE_19, " + 
				"TAppr.MGT_LINE_20,TAppr.MRL_MAP_STATUS_NT,TAppr.MRL_MAP_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
				"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MRL_MAPPINGS TAppr " + 
				"Where TAppr.MRL_LINE = ? AND TAppr.BAL_TYPE = ? ORDER BY TAppr.MRL_LINE, TAppr.BAL_TYPE ");		

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());
		objParams[1] = new Integer(dObj.getBalType());
		try
		{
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
	public List<MrlMappingsVb> getPendingRecordsByMrlLineAndBalType(MrlBalanceTypesVb dObj){

		List<MrlMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryPend = new StringBuffer("Select TAppr.MRL_LINE,TAppr.BAL_TYPE_NT, " + 
				"TAppr.BAL_TYPE,TAppr.MGT_LINE_01,TAppr.MGT_LINE_02,TAppr.MGT_LINE_03,TAppr.MGT_LINE_04, " + 
				"TAppr.MGT_LINE_05,TAppr.MGT_LINE_06,TAppr.MGT_LINE_07,TAppr.MGT_LINE_08,TAppr.MGT_LINE_09, " + 
				"TAppr.MGT_LINE_10,TAppr.MGT_LINE_11,TAppr.MGT_LINE_12,TAppr.MGT_LINE_13,TAppr.MGT_LINE_14, " + 
				"TAppr.MGT_LINE_15,TAppr.MGT_LINE_16,TAppr.MGT_LINE_17,TAppr.MGT_LINE_18,TAppr.MGT_LINE_19, " + 
				"TAppr.MGT_LINE_20,TAppr.MRL_MAP_STATUS_NT,TAppr.MRL_MAP_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
				"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
				" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From MRL_MAPPINGS_PEND TAppr " + 
				"Where TAppr.MRL_LINE = ? AND TAppr.BAL_TYPE = ? ORDER BY TAppr.MRL_LINE, TAppr.BAL_TYPE ");		

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getMrlLine());
		objParams[1] = new Integer(dObj.getBalType());
		try
		{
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
	protected List<MrlMappingsVb> selectApprovedRecord(MrlMappingsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<MrlMappingsVb> doSelectPendingRecord(MrlMappingsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "MrlMappings";
		serviceDesc = CommonUtils.getResourceManger().getString("mrlMappings");//"Mrl Mappings";
		tableName = "MRL_MAPPINGS";
		childTableName = "MRL_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(MrlMappingsVb records){return records.getMrlMapStatus();}

	@Override
	protected void setStatus(MrlMappingsVb vObject,int status){vObject.setMrlMapStatus(status);}

	@Override
	protected int doInsertionAppr(MrlMappingsVb vObject){
		String query = "Insert Into MRL_MAPPINGS( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MGT_LINE_01, MGT_LINE_02, MGT_LINE_03, MGT_LINE_04, " + 
			" MGT_LINE_05, MGT_LINE_06, MGT_LINE_07, MGT_LINE_08, MGT_LINE_09, MGT_LINE_10, MGT_LINE_11, " + 
			" MGT_LINE_12, MGT_LINE_13, MGT_LINE_14, MGT_LINE_15, MGT_LINE_16, MGT_LINE_17, MGT_LINE_18, " + 
			" MGT_LINE_19, MGT_LINE_20, MRL_MAP_STATUS_NT, MRL_MAP_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getMgtLine01(), vObject.getMgtLine02(), vObject.getMgtLine03(), vObject.getMgtLine04(),
			 vObject.getMgtLine05(), vObject.getMgtLine06(), vObject.getMgtLine07(), vObject.getMgtLine08(),
			 vObject.getMgtLine09(), vObject.getMgtLine10(), vObject.getMgtLine11(), vObject.getMgtLine12(),
			 vObject.getMgtLine13(), vObject.getMgtLine14(), vObject.getMgtLine15(), vObject.getMgtLine16(),
			 vObject.getMgtLine17(), vObject.getMgtLine18(), vObject.getMgtLine19(), vObject.getMgtLine20(),
			 vObject.getMrlMapStatusNt(), vObject.getMrlMapStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(MrlMappingsVb vObject){
		String query = "Insert Into MRL_MAPPINGS_PEND( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MGT_LINE_01, MGT_LINE_02, MGT_LINE_03, MGT_LINE_04, " + 
			" MGT_LINE_05, MGT_LINE_06, MGT_LINE_07, MGT_LINE_08, MGT_LINE_09, MGT_LINE_10, MGT_LINE_11, " + 
			" MGT_LINE_12, MGT_LINE_13, MGT_LINE_14, MGT_LINE_15, MGT_LINE_16, MGT_LINE_17, MGT_LINE_18, " + 
			" MGT_LINE_19, MGT_LINE_20, MRL_MAP_STATUS_NT, MRL_MAP_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getMgtLine01(), vObject.getMgtLine02(), vObject.getMgtLine03(), vObject.getMgtLine04(),
			 vObject.getMgtLine05(), vObject.getMgtLine06(), vObject.getMgtLine07(), vObject.getMgtLine08(),
			 vObject.getMgtLine09(), vObject.getMgtLine10(), vObject.getMgtLine11(), vObject.getMgtLine12(),
			 vObject.getMgtLine13(), vObject.getMgtLine14(), vObject.getMgtLine15(), vObject.getMgtLine16(),
			 vObject.getMgtLine17(), vObject.getMgtLine18(), vObject.getMgtLine19(), vObject.getMgtLine20(),
			 vObject.getMrlMapStatusNt(), vObject.getMrlMapStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int insertUplRecord(MrlMappingsVb vObject){
		String query = "Insert Into MRL_MAPPINGS_UPL( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MGT_LINE_01, MGT_LINE_02, MGT_LINE_03, MGT_LINE_04, " + 
			" MGT_LINE_05, MGT_LINE_06, MGT_LINE_07, MGT_LINE_08, MGT_LINE_09, MGT_LINE_10, MGT_LINE_11, " + 
			" MGT_LINE_12, MGT_LINE_13, MGT_LINE_14, MGT_LINE_15, MGT_LINE_16, MGT_LINE_17, MGT_LINE_18, " + 
			" MGT_LINE_19, MGT_LINE_20, MRL_MAP_STATUS_NT, MRL_MAP_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(),
			 vObject.getMgtLine01(), vObject.getMgtLine02(), vObject.getMgtLine03(), vObject.getMgtLine04(),
			 vObject.getMgtLine05(), vObject.getMgtLine06(), vObject.getMgtLine07(), vObject.getMgtLine08(),
			 vObject.getMgtLine09(), vObject.getMgtLine10(), vObject.getMgtLine11(), vObject.getMgtLine12(),
			 vObject.getMgtLine13(), vObject.getMgtLine14(), vObject.getMgtLine15(), vObject.getMgtLine16(),
			 vObject.getMgtLine17(), vObject.getMgtLine18(), vObject.getMgtLine19(), vObject.getMgtLine20(),
			 vObject.getMrlMapStatusNt(), vObject.getMrlMapStatus(), vObject.getRecordIndicatorNt(),
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(MrlMappingsVb vObject){
		String query = "Insert Into MRL_MAPPINGS_PEND( " + 
		"MRL_LINE, BAL_TYPE_NT, BAL_TYPE, MGT_LINE_01, MGT_LINE_02, MGT_LINE_03, MGT_LINE_04, " + 
			" MGT_LINE_05, MGT_LINE_06, MGT_LINE_07, MGT_LINE_08, MGT_LINE_09, MGT_LINE_10, MGT_LINE_11, " + 
			" MGT_LINE_12, MGT_LINE_13, MGT_LINE_14, MGT_LINE_15, MGT_LINE_16, MGT_LINE_17, MGT_LINE_18, " + 
			" MGT_LINE_19, MGT_LINE_20, MRL_MAP_STATUS_NT, MRL_MAP_STATUS, RECORD_INDICATOR_NT, " + 
			" RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getMrlLine(), vObject.getBalTypeNt(), vObject.getBalType(), 
			 vObject.getMgtLine01(), vObject.getMgtLine02(), vObject.getMgtLine03(), vObject.getMgtLine04(), 
			 vObject.getMgtLine05(), vObject.getMgtLine06(), vObject.getMgtLine07(), vObject.getMgtLine08(), 
			 vObject.getMgtLine09(), vObject.getMgtLine10(), vObject.getMgtLine11(), vObject.getMgtLine12(), 
			 vObject.getMgtLine13(), vObject.getMgtLine14(), vObject.getMgtLine15(), vObject.getMgtLine16(), 
			 vObject.getMgtLine17(), vObject.getMgtLine18(), vObject.getMgtLine19(), vObject.getMgtLine20(), 
			 vObject.getMrlMapStatusNt(), vObject.getMrlMapStatus(), vObject.getRecordIndicatorNt(), 
			 vObject.getRecordIndicator(), vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
			 vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(MrlMappingsVb vObject){
		String query = "Update MRL_MAPPINGS Set " + 
		"BAL_TYPE_NT = ?, MGT_LINE_01 = ?, MGT_LINE_02 = ?, MGT_LINE_03 = ?, MGT_LINE_04 = ?, " + 
		" MGT_LINE_05 = ?, MGT_LINE_06 = ?, MGT_LINE_07 = ?, MGT_LINE_08 = ?, MGT_LINE_09 = ?, " + 
		" MGT_LINE_10 = ?, MGT_LINE_11 = ?, MGT_LINE_12 = ?, MGT_LINE_13 = ?, MGT_LINE_14 = ?, " + 
		" MGT_LINE_15 = ?, MGT_LINE_16 = ?, MGT_LINE_17 = ?, MGT_LINE_18 = ?, MGT_LINE_19 = ?, " + 
		" MGT_LINE_20 = ?, MRL_MAP_STATUS_NT = ?, MRL_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getMgtLine01(), vObject.getMgtLine02(),
		 vObject.getMgtLine03(), vObject.getMgtLine04(), vObject.getMgtLine05(), vObject.getMgtLine06(),
		 vObject.getMgtLine07(), vObject.getMgtLine08(), vObject.getMgtLine09(), vObject.getMgtLine10(),
		 vObject.getMgtLine11(), vObject.getMgtLine12(), vObject.getMgtLine13(), vObject.getMgtLine14(),
		 vObject.getMgtLine15(), vObject.getMgtLine16(), vObject.getMgtLine17(), vObject.getMgtLine18(),
		 vObject.getMgtLine19(), vObject.getMgtLine20(), vObject.getMrlMapStatusNt(), vObject.getMrlMapStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(MrlMappingsVb vObject){
		String query = "Update MRL_MAPPINGS_PEND Set " + 
		"BAL_TYPE_NT = ?, MGT_LINE_01 = ?, MGT_LINE_02 = ?, MGT_LINE_03 = ?, MGT_LINE_04 = ?," +
		"MGT_LINE_05 = ?, MGT_LINE_06 = ?, MGT_LINE_07 = ?, MGT_LINE_08 = ?, MGT_LINE_09 = ?," +
		"MGT_LINE_10 = ?, MGT_LINE_11 = ?, MGT_LINE_12 = ?, MGT_LINE_13 = ?, MGT_LINE_14 = ?," +
		"MGT_LINE_15 = ?, MGT_LINE_16 = ?, MGT_LINE_17 = ?, MGT_LINE_18 = ?, MGT_LINE_19 = ?," +
		"MGT_LINE_20 = ?, MRL_MAP_STATUS_NT = ?, MRL_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where MRL_LINE = ? " +
		" And BAL_TYPE = ? ";

		Object args[] = {vObject.getBalTypeNt(), vObject.getMgtLine01(), vObject.getMgtLine02(),  
		vObject.getMgtLine03(), vObject.getMgtLine04(), vObject.getMgtLine05(), vObject.getMgtLine06(),  
		vObject.getMgtLine07(), vObject.getMgtLine08(), vObject.getMgtLine09(), vObject.getMgtLine10(),  
		vObject.getMgtLine11(), vObject.getMgtLine12(), vObject.getMgtLine13(), vObject.getMgtLine14(),  
		vObject.getMgtLine15(), vObject.getMgtLine16(), vObject.getMgtLine17(), vObject.getMgtLine18(),  
		vObject.getMgtLine19(), vObject.getMgtLine20(), vObject.getMrlMapStatusNt(), vObject.getMrlMapStatus(), 
		vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),  
		vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getMrlLine(), 
		vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(MrlMappingsVb vObject){
		String query = "Delete From MRL_MAPPINGS Where " + 
		"MRL_LINE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getMrlLine(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(MrlMappingsVb vObject){
		String query = "Delete From MRL_MAPPINGS_PEND Where " + 
		"MRL_LINE = ? AND " + 
		"BAL_TYPE = ? " ;

		Object args[] = {vObject.getMrlLine(), vObject.getBalType()};

		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(MrlLinesVb vObject){
		String query = "Delete From MRL_MAPPINGS_UPL Where " + 
		"MRL_LINE = ? " ;

		Object args[] = {vObject.getMrlLine()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(MrlMappingsVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " MRL_LINE:" + vObject.getMrlLine();
			strErrMsg =  strErrMsg + " BAL_TYPE:" + vObject.getBalType();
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
	protected String getAuditString(MrlMappingsVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getMrlLine() != null)
				strAudit.append(vObject.getMrlLine().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getBalTypeNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getBalType());
			strAudit.append("!|#");
			if(vObject.getMgtLine01() != null)
				strAudit.append(vObject.getMgtLine01().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine02() != null)
				strAudit.append(vObject.getMgtLine02().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine03() != null)
				strAudit.append(vObject.getMgtLine03().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine04() != null)
				strAudit.append(vObject.getMgtLine04().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine05() != null)
				strAudit.append(vObject.getMgtLine05().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine06() != null)
				strAudit.append(vObject.getMgtLine06().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine07() != null)
				strAudit.append(vObject.getMgtLine07().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine08() != null)
				strAudit.append(vObject.getMgtLine08().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine09() != null)
				strAudit.append(vObject.getMgtLine09().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine10() != null)
				strAudit.append(vObject.getMgtLine10().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine11() != null)
				strAudit.append(vObject.getMgtLine11().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine12() != null)
				strAudit.append(vObject.getMgtLine12().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine13() != null)
				strAudit.append(vObject.getMgtLine13().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine14() != null)
				strAudit.append(vObject.getMgtLine14().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine15() != null)
				strAudit.append(vObject.getMgtLine15().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine16() != null)
				strAudit.append(vObject.getMgtLine16().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine17() != null)
				strAudit.append(vObject.getMgtLine17().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine18() != null)
				strAudit.append(vObject.getMgtLine18().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine19() != null)
				strAudit.append(vObject.getMgtLine19().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMgtLine20() != null)
				strAudit.append(vObject.getMgtLine20().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getMrlMapStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getMrlMapStatus());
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
