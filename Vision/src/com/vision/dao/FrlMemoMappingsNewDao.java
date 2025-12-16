package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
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
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.FrlMemoMappingsNewVb;

public class FrlMemoMappingsNewDao extends AbstractDao<FrlMemoMappingsNewVb>{
	public RowMapper getQueryPopMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
				frlMemoMappingsNewVb.setFrlLine(rs.getString("FRL_LINE"));
				if(rs.getString("FRL_DESCRIPTION")!=null)
					frlMemoMappingsNewVb.setFrlLineDesc(rs.getString("FRL_DESCRIPTION"));
				else
					frlMemoMappingsNewVb.setFrlLineDesc("");
				/*frlMemoMappingsNewVb.setMappingSequence(rs.getString("MAPPING_SEQUENCE"));*/
				frlMemoMappingsNewVb.setBalType(rs.getInt("BAL_TYPE"));
				return frlMemoMappingsNewVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlMemoMappingsNewVb frlMemoMappingsNewVb = new FrlMemoMappingsNewVb();
				frlMemoMappingsNewVb.setFrlLine(rs.getString("FRL_LINE"));
				frlMemoMappingsNewVb.setFrlLineDesc(rs.getString("FRL_DESCRIPTION"));
				frlMemoMappingsNewVb.setMappingSequence(rs.getString("MAPPING_SEQUENCE"));
				frlMemoMappingsNewVb.setBalTypeNt(rs.getInt("BAL_TYPE_NT"));
				frlMemoMappingsNewVb.setBalType(rs.getInt("BAL_TYPE"));
				frlMemoMappingsNewVb.setFilterSequence(rs.getString("FILTER_SEQUENCE"));
				frlMemoMappingsNewVb.setFilterTable(rs.getString("FILTER_TABLE"));
				frlMemoMappingsNewVb.setFilterColumn(rs.getString("FILTER_COLUMN"));
				frlMemoMappingsNewVb.setConditionOperation(rs.getString("CONDITION_OPERATION"));
				if(rs.getString("CONDITION_VALUE1")!=null)
					frlMemoMappingsNewVb.setConditionValue1(rs.getString("CONDITION_VALUE1"));
				else
					frlMemoMappingsNewVb.setConditionValue1("");
				
				if(rs.getString("CONDITION_VALUE2") != null)
					frlMemoMappingsNewVb.setConditionValue2(rs.getString("CONDITION_VALUE2"));
				else
					frlMemoMappingsNewVb.setConditionValue2("");
				frlMemoMappingsNewVb.setFrlMemoMapStatusNt(rs.getInt("FRL_MEMO_MAP_STATUS_NT"));
				frlMemoMappingsNewVb.setFrlMemoMapStatus(rs.getInt("FRL_MEMO_MAP_STATUS"));
				frlMemoMappingsNewVb.setDbStatus(rs.getInt("FRL_MEMO_MAP_STATUS"));
				frlMemoMappingsNewVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				frlMemoMappingsNewVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				frlMemoMappingsNewVb.setMaker(rs.getLong("MAKER"));
				frlMemoMappingsNewVb.setVerifier(rs.getLong("VERIFIER"));
				frlMemoMappingsNewVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				frlMemoMappingsNewVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				frlMemoMappingsNewVb.setDateCreation(rs.getString("DATE_CREATION"));
				return frlMemoMappingsNewVb;
			}
		};
		return mapper;
	}	
	public List<FrlMemoMappingsNewVb> getQueryPopupResults(FrlMemoMappingsNewVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select distinct TAppr.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
				" TAppr.BAL_TYPE From FRL_MEMO_MAPPINGS TAppr ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From FRL_MEMO_MAPPINGS_PEND TPend" +
			" Where TPend.FRL_LINE = TAppr.FRL_LINE" +
			" And TPend.MAPPING_SEQUENCE = TAppr.MAPPING_SEQUENCE" +
			" And TPend.FILTER_SEQUENCE = TAppr.FILTER_SEQUENCE" +
			" And TPend.BAL_TYPE = TAppr.BAL_TYPE)");
		StringBuffer strBufPending = new StringBuffer("Select distinct TPend.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE) AS FRL_DESCRIPTION," +
				" TPend.BAL_TYPE From FRL_MEMO_MAPPINGS_PEND TPend ");
		try
		{
			//check if the column [FRL_MEMO_MAP_STATUS] should be included in the query
			if (dObj.getFrlMemoMapStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFrlMemoMapStatus()));
				CommonUtils.addToQuery("TAppr.FRL_MEMO_MAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_MEMO_MAP_STATUS = ?", strBufPending);
			}

			//check if the column [FRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement("%" + dObj.getFrlLine() + "%");
				CommonUtils.addToQuery("TAppr.FRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [MAPPING_SEQUENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingSequence()))
			{
				params.addElement(new Integer(dObj.getMappingSequence()));
				CommonUtils.addToQuery("TAppr.MAPPING_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAPPING_SEQUENCE = ?", strBufPending);
			}

			//check if the column [BAL_TYPE] should be included in the query
			if (dObj.getBalType() != -1)
			{
				params.addElement(new Integer(dObj.getBalType()));
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterSequence()))
			{
				params.addElement(new Integer(dObj.getFilterSequence()));
				CommonUtils.addToQuery("TAppr.FILTER_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterTable()) && !"-1".equalsIgnoreCase(dObj.getFilterTable()))
			{
				params.addElement(dObj.getFilterTable());
				CommonUtils.addToQuery("TAppr.FILTER_TABLE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_TABLE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterColumn()))
			{
				params.addElement("%" + dObj.getFilterColumn() + "%");
				CommonUtils.addToQuery("TAppr.FILTER_COLUMN LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_COLUMN LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionOperation()) && !"-1".equalsIgnoreCase(dObj.getConditionOperation()))
			{
				params.addElement(dObj.getConditionOperation());
				CommonUtils.addToQuery("TAppr.CONDITION_OPERATION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_OPERATION LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionValue1()))
			{
				params.addElement("%" + dObj.getConditionValue1() + "%");
				CommonUtils.addToQuery("TAppr.CONDITION_VALUE1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_VALUE1 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionValue2()))
			{
				params.addElement("%" + dObj.getConditionValue2() + "%");
				CommonUtils.addToQuery("TAppr.CONDITION_VALUE2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_VALUE2 LIKE ?", strBufPending);
			}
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
			String orderBy=" Order By FRL_LINE,BAL_TYPE";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopMapper());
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
	public List<FrlMemoMappingsNewVb> getQueryResults(FrlMemoMappingsNewVb dObj, int status){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
				" TAppr.MAPPING_SEQUENCE, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, TAppr.FILTER_SEQUENCE, TAppr.FILTER_TABLE, TAppr.FILTER_COLUMN, "
				+ "TAppr.CONDITION_OPERATION, TAppr.CONDITION_VALUE1, TAppr.CONDITION_VALUE2, TAppr.FRL_MEMO_MAP_STATUS_NT, TAppr.FRL_MEMO_MAP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_MEMO_MAPPINGS TAppr ");
		String strWhereNotExists = new String( " Not Exists (Select 'X' From FRL_MEMO_MAPPINGS_PEND TPend" +
			" Where TPend.FRL_LINE = TAppr.FRL_LINE" +
			" And TPend.MAPPING_SEQUENCE = TAppr.MAPPING_SEQUENCE" +
			" And TPend.FILTER_SEQUENCE = TAppr.FILTER_SEQUENCE" +
			" And TPend.BAL_TYPE = TAppr.BAL_TYPE)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE) AS FRL_DESCRIPTION," +
				" TPend.MAPPING_SEQUENCE, TPend.BAL_TYPE_NT, TPend.BAL_TYPE, TPend.FILTER_SEQUENCE, TPend.FILTER_TABLE, TPend.FILTER_COLUMN, "
				+ "TPend.CONDITION_OPERATION, TPend.CONDITION_VALUE1, TPend.CONDITION_VALUE2, TPend.FRL_MEMO_MAP_STATUS_NT, TPend.FRL_MEMO_MAP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_MEMO_MAPPINGS_PEND TPend ");
		try
		{
			//check if the column [FRL_MEMO_MAP_STATUS] should be included in the query
			if (dObj.getFrlMemoMapStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFrlMemoMapStatus()));
				CommonUtils.addToQuery("TAppr.FRL_MEMO_MAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_MEMO_MAP_STATUS = ?", strBufPending);
			}

			//check if the column [FRL_LINE] should be included in the query
			if (ValidationUtil.isValid(dObj.getFrlLine()))
			{
				params.addElement("%" + dObj.getFrlLine() + "%");
				CommonUtils.addToQuery("TAppr.FRL_LINE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FRL_LINE LIKE ?", strBufPending);
			}

			//check if the column [MAPPING_SEQUENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingSequence()))
			{
				params.addElement(new Integer(dObj.getMappingSequence()));
				CommonUtils.addToQuery("TAppr.MAPPING_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAPPING_SEQUENCE = ?", strBufPending);
			}

			//check if the column [BAL_TYPE] should be included in the query
			if (dObj.getBalType() != -1)
			{
				params.addElement(new Integer(dObj.getBalType()));
				CommonUtils.addToQuery("TAppr.BAL_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAL_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterSequence()))
			{
				params.addElement(new Integer(dObj.getFilterSequence()));
				CommonUtils.addToQuery("TAppr.FILTER_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterTable()) && !"-1".equalsIgnoreCase(dObj.getFilterTable()))
			{
				params.addElement(dObj.getFilterTable());
				CommonUtils.addToQuery("TAppr.FILTER_TABLE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_TABLE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFilterColumn()))
			{
				params.addElement("%" + dObj.getFilterColumn() + "%");
				CommonUtils.addToQuery("TAppr.FILTER_COLUMN LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FILTER_COLUMN LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionOperation()) && !"-1".equalsIgnoreCase(dObj.getConditionOperation()))
			{
				params.addElement(dObj.getConditionOperation());
				CommonUtils.addToQuery("TAppr.CONDITION_OPERATION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_OPERATION LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionValue1()))
			{
				params.addElement("%" + dObj.getConditionValue1() + "%");
				CommonUtils.addToQuery("TAppr.CONDITION_VALUE1 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_VALUE1 LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getConditionValue2()))
			{
				params.addElement("%" + dObj.getConditionValue2() + "%");
				CommonUtils.addToQuery("TAppr.CONDITION_VALUE2 LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONDITION_VALUE2 LIKE ?", strBufPending);
			}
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
			String orderBy=" Order By FRL_LINE,BAL_TYPE, MAPPING_SEQUENCE, FILTER_SEQUENCE";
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
	public List<FrlMemoMappingsNewVb> getQueryResultsForReview(FrlMemoMappingsNewVb dObj, int intStatus){
		List<FrlMemoMappingsNewVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		String strQueryAppr = "Select TAppr.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TAppr.FRL_LINE) AS FRL_DESCRIPTION," +
				" TAppr.MAPPING_SEQUENCE, TAppr.BAL_TYPE_NT, TAppr.BAL_TYPE, TAppr.FILTER_SEQUENCE, TAppr.FILTER_TABLE, TAppr.FILTER_COLUMN, "
				+ "TAppr.CONDITION_OPERATION, TAppr.CONDITION_VALUE1, TAppr.CONDITION_VALUE2, TAppr.FRL_MEMO_MAP_STATUS_NT, TAppr.FRL_MEMO_MAP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_MEMO_MAPPINGS TAppr Where TAppr.FRL_LINE = ? AND TAppr.MAPPING_SEQUENCE = ? AND TAppr.BAL_TYPE = ? and TAppr.FILTER_SEQUENCE = ? ";
		String strQueryPend = "Select TPend.FRL_LINE,(select FRL_DESCRIPTION from FRL_LINES where FRL_LINE= TPend.FRL_LINE) AS FRL_DESCRIPTION," +
				" TPend.MAPPING_SEQUENCE, TPend.BAL_TYPE_NT, TPend.BAL_TYPE, TPend.FILTER_SEQUENCE, TPend.FILTER_TABLE, TPend.FILTER_COLUMN, "
				+ "TPend.CONDITION_OPERATION, TPend.CONDITION_VALUE1, TPend.CONDITION_VALUE2, TPend.FRL_MEMO_MAP_STATUS_NT, TPend.FRL_MEMO_MAP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From FRL_MEMO_MAPPINGS_PEND TPend Where TPend.FRL_LINE = ? AND TPend.MAPPING_SEQUENCE = ? AND TPend.BAL_TYPE = ? and TPend.FILTER_SEQUENCE = ? ";		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getFrlLine());	//[FRL_LINE]
		objParams[1] = new String(dObj.getMappingSequence());	//[MAPPING_SEQUENCE]
		objParams[2] = new Integer(dObj.getBalType());	//[BAL_TYPE]
		objParams[3] = dObj.getFilterSequence();	//[BAL_TYPE]
		try{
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
	protected List<FrlMemoMappingsNewVb> selectApprovedRecord(FrlMemoMappingsNewVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<FrlMemoMappingsNewVb> doSelectPendingRecord(FrlMemoMappingsNewVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(FrlMemoMappingsNewVb records){return records.getFrlMemoMapStatus();}
	@Override
	protected void setStatus(FrlMemoMappingsNewVb vObject,int status){vObject.setFrlMemoMapStatus(status);}
	@Override
	protected int doInsertionAppr(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FRL_MEMO_MAPPINGS ( FRL_LINE, MAPPING_SEQUENCE, BAL_TYPE_NT, BAL_TYPE, FILTER_SEQUENCE, FILTER_TABLE, FILTER_COLUMN, "
				+ "CONDITION_OPERATION, CONDITION_VALUE1, CONDITION_VALUE2, FRL_MEMO_MAP_STATUS_NT,FRL_MEMO_MAP_STATUS," +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		"DATE_CREATION)" +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalTypeNt(),vObject.getBalType(),
				vObject.getFilterSequence(),vObject.getFilterTable(),vObject.getFilterColumn(),vObject.getConditionOperation(),vObject.getConditionValue1(),
				vObject.getConditionValue2(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPend(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FRL_MEMO_MAPPINGS_PEND ( FRL_LINE, MAPPING_SEQUENCE, BAL_TYPE_NT, BAL_TYPE, FILTER_SEQUENCE, FILTER_TABLE, FILTER_COLUMN, "
				+ "CONDITION_OPERATION, CONDITION_VALUE1, CONDITION_VALUE2, FRL_MEMO_MAP_STATUS_NT,FRL_MEMO_MAP_STATUS," +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		"DATE_CREATION)" +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalTypeNt(),vObject.getBalType(),
				vObject.getFilterSequence(),vObject.getFilterTable(),vObject.getFilterColumn(),vObject.getConditionOperation(),vObject.getConditionValue1(),
				vObject.getConditionValue2(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FRL_MEMO_MAPPINGS_PEND ( FRL_LINE, MAPPING_SEQUENCE, BAL_TYPE_NT, BAL_TYPE, FILTER_SEQUENCE, FILTER_TABLE, FILTER_COLUMN, "
				+ "CONDITION_OPERATION, CONDITION_VALUE1, CONDITION_VALUE2, FRL_MEMO_MAP_STATUS_NT,FRL_MEMO_MAP_STATUS," +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED," +
		"DATE_CREATION)" +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalTypeNt(),vObject.getBalType(),
				vObject.getFilterSequence(),vObject.getFilterTable(),vObject.getFilterColumn(),vObject.getConditionOperation(),vObject.getConditionValue1(),
				vObject.getConditionValue2(),vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(), vObject.getDateCreation()};		
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(FrlMemoMappingsNewVb vObject){
		String query =  "Update FRL_MEMO_MAPPINGS Set BAL_TYPE_NT = ?, FILTER_TABLE = ? ,"+
		"FILTER_COLUMN = ?, CONDITION_OPERATION = ?, CONDITION_VALUE1 = ?, CONDITION_VALUE2 = ?, FRL_MEMO_MAP_STATUS_NT = ?,"+
		"FRL_MEMO_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()"+
		" Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ? AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getBalTypeNt(),vObject.getFilterTable(),vObject.getFilterColumn(),
				vObject.getConditionOperation(),vObject.getConditionValue1(),vObject.getConditionValue2(), vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType(), vObject.getFilterSequence()};
			return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(FrlMemoMappingsNewVb vObject){
		String query =  "Update FRL_MEMO_MAPPINGS_PEND Set BAL_TYPE_NT = ?, FILTER_TABLE = ? ,"+
		"FILTER_COLUMN = ?, CONDITION_OPERATION = ?, CONDITION_VALUE1 = ?, CONDITION_VALUE2 = ?, FRL_MEMO_MAP_STATUS_NT = ?,"+
		"FRL_MEMO_MAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?,"+
		"VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()"+
		" Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ? AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getBalTypeNt(),vObject.getFilterTable(),vObject.getFilterColumn(),
				vObject.getConditionOperation(),vObject.getConditionValue1(),vObject.getConditionValue2(), vObject.getFrlMemoMapStatusNt(),vObject.getFrlMemoMapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
				vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType(), vObject.getFilterSequence()};
			return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doDeleteAppr(FrlMemoMappingsNewVb vObject){
		String query = "Delete From FRL_MEMO_MAPPINGS Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ?  AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType(), vObject.getFilterSequence()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(FrlMemoMappingsNewVb vObject){
		String query = "Delete From FRL_MEMO_MAPPINGS_PEND Where FRL_LINE = ? AND MAPPING_SEQUENCE = ? AND BAL_TYPE = ?  AND FILTER_SEQUENCE = ? ";
		Object[] args = {vObject.getFrlLine(),vObject.getMappingSequence(),vObject.getBalType(), vObject.getFilterSequence()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FrlMemoMappingsNewVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "FRL_LINE:" + vObject.getFrlLine();
			strErrMsg =  strErrMsg + ",MAPPING_SEQUENCE:" + vObject.getMappingSequence();
			strErrMsg =  strErrMsg + ",BAL_TYPE:" + vObject.getBalType();
			strErrMsg =  strErrMsg + ",FILTER_SEQUENCE:" + vObject.getFilterSequence();
			
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation.  Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation.  Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	protected String getAuditString(FrlMemoMappingsNewVb vObject){
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();

		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getFrlLine()))
				strAudit.append("FRL_LINE"+auditDelimiterColVal+vObject.getFrlLine().trim());
			else
				strAudit.append("FRL_LINE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getMappingSequence()))
				strAudit.append("MAPPING_SEQUENCE"+auditDelimiterColVal+vObject.getMappingSequence().trim());
			else
				strAudit.append("MAPPING_SEQUENCE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("BAL_TYPE_NT"+auditDelimiterColVal+vObject.getBalTypeNt());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getBalType()))
			strAudit.append("BAL_TYPE"+auditDelimiterColVal+vObject.getBalType());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getFilterSequence()))
				strAudit.append("FILTER_SEQUENCE"+auditDelimiterColVal+vObject.getFilterSequence().trim());
			else
				strAudit.append("FILTER_SEQUENCE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
           
			if(ValidationUtil.isValid(vObject.getFilterTable()))
				strAudit.append("FILTER_TABLE"+auditDelimiterColVal+vObject.getFilterTable().trim());
			else
				strAudit.append("FILTER_TABLE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getFilterColumn()))
				strAudit.append("FILTER_COLUMN"+auditDelimiterColVal+vObject.getFilterColumn());
			else
				strAudit.append("FILTER_COLUMN"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getConditionOperation()))
				strAudit.append("CONDITION_OPERATION"+auditDelimiterColVal+vObject.getConditionOperation().trim());
			else
				strAudit.append("CONDITION_OPERATION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getConditionValue1()))
				strAudit.append("CONDITION_VALUE1"+auditDelimiterColVal+vObject.getConditionValue1().trim());
			else
				strAudit.append("CONDITION_VALUE1"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(ValidationUtil.isValid(vObject.getConditionValue2()))
				strAudit.append("CONDITION_VALUE2"+auditDelimiterColVal+vObject.getConditionValue2().trim());
			else
				strAudit.append("CONDITION_VALUE2"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			strAudit.append("FRL_MEMO_MAP_STATUS_NT"+auditDelimiterColVal+vObject.getFrlMemoMapStatusNt());
			strAudit.append(auditDelimiter);
			if(vObject.getFrlMemoMapStatus() != -1)
				strAudit.append("FRL_MEMO_MAP_STATUS"+auditDelimiterColVal+vObject.getFrlMemoMapStatus());
			else
				strAudit.append("FRL_MEMO_MAP_STATUS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			
			if(vObject.getRecordIndicator() == -1){vObject.setRecordIndicator(0);}
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			
			strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
			strAudit.append(auditDelimiter);
			strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
			strAudit.append(auditDelimiter);
			strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
			strAudit.append(auditDelimiter);
			if(vObject.getDateLastModified() != null)
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());
			else
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);

			if(vObject.getDateCreation() != null)
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+vObject.getDateCreation().trim());
			else
				strAudit.append("DATE_CREATION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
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
		serviceName = "FrlMemoMappings";
		serviceDesc = CommonUtils.getResourceManger().getString("FRLMemoMappings");
		tableName = "FRL_MEMO_MAPPINGS";
		childTableName = "FRL_MEMO_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<AlphaSubTabVb> getFrlMemoMappingsTables(){
		StringBuffer strQueryAppr = new StringBuffer("SELECT Rtrim(TABLE_NAME) as TABLE_NAME FROM SOURCE_TABLE_MAPPINGS WHERE TABLE_STATUS = 0 order by 1");
		try{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
					alphaSubTabVb.setAlphaSubTab(rs.getString("TABLE_NAME"));
					alphaSubTabVb.setDescription(rs.getString("TABLE_NAME"));
					return alphaSubTabVb;
				}
			};			
			return getJdbcTemplate().query(strQueryAppr.toString(), mapper);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			return null;
		}
	}
	protected int deleteFtpTuning(FrlMemoMappingsNewVb vObject){
		String query = "DELETE FROM FRL_MEMO_MAP_HINT WHERE FRL_LINE = ? AND MAPPING_SEQUENCE = ? "; 
		Object args[] = {vObject.getFrlLine(), vObject.getMappingSequence()};
		return getJdbcTemplate().update(query,args);
	}
	public List<FrlMemoMappingsNewVb> getQueryResultTuning(FrlMemoMappingsNewVb dObj){
		List<FrlMemoMappingsNewVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strBufApprove = new String("SELECT FRL_LINE, MAPPING_SEQUENCE, DAILY_ORACLE_HINT, MONTH_ORACLE_HINT, HISTORY_ORACLE_HINT, FRL_MEMO_STATUS_NT, FRL_MEMO_STATUS, "
				 +" RECORD_INDICATOR_NT,RECORD_INDICATOR from FRL_MEMO_MAP_HINT WHERE FRL_LINE = ? and MAPPING_SEQUENCE = ? ");
		
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = dObj.getFrlLine();
		objParams[1] = dObj.getMappingSequence();

		try
		{
			collTemp = getJdbcTemplate().query(strBufApprove, objParams, getFrlTuningMapper());
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove.toString()));
			return null;
		}
	}
	protected RowMapper getFrlTuningMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FrlMemoMappingsNewVb vObject = new FrlMemoMappingsNewVb();
				if(rs.getString("FRL_LINE")!= null){ 
					vObject.setFrlLine(rs.getString("FRL_LINE"));
				}else{
					vObject.setFrlLine("");
				}
				if(rs.getString("MAPPING_SEQUENCE")!= null){ 
					vObject.setMappingSequence(rs.getString("MAPPING_SEQUENCE"));
				}else{
					vObject.setMappingSequence("");
				}
				if(rs.getString("DAILY_ORACLE_HINT")!= null){ 
					vObject.setDailyOracleHint(rs.getString("DAILY_ORACLE_HINT"));
				}else{
					vObject.setDailyOracleHint("");
				}
				if(rs.getString("MONTH_ORACLE_HINT")!= null){ 
					vObject.setMonthOracleHint(rs.getString("MONTH_ORACLE_HINT"));
				}else{
					vObject.setMonthOracleHint("");
				}
				if(rs.getString("HISTORY_ORACLE_HINT")!= null){ 
					vObject.setHistoryOracleHint(rs.getString("HISTORY_ORACLE_HINT"));
				}else{
					vObject.setHistoryOracleHint("");
				}
				vObject.setFrlMemoStatusNt(rs.getInt("FRL_MEMO_STATUS_NT"));
				vObject.setFrlMemoStatus(rs.getInt("FRL_MEMO_STATUS"));
				vObject.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				vObject.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				/*vObject.setMaker(rs.getLong("MAKER"));
				vObject.setVerifier(rs.getLong("VERIFIER"));
				vObject.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				vObject.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				vObject.setDateCreation(rs.getString("DATE_CREATION"));*/
				return vObject;
			}
		};
		return mapper;
	}
	protected int doInsertionFrlTuning(FrlMemoMappingsNewVb vObject){
		String query = "Insert Into FRL_MEMO_MAP_HINT( " + 
				" FRL_LINE, MAPPING_SEQUENCE, DAILY_ORACLE_HINT, MONTH_ORACLE_HINT, HISTORY_ORACLE_HINT, FRL_MEMO_STATUS_NT, " + 
				" FRL_MEMO_STATUS,RECORD_INDICATOR_NT,RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),GetDate())";

			Object args[] = {vObject.getFrlLine(),vObject.getMappingSequence(),
				 vObject.getDailyOracleHint(), vObject.getMonthOracleHint(), vObject.getHistoryOracleHint(), vObject.getFrlMemoStatusNt(),
				 vObject.getFrlMemoStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
				 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
			return getJdbcTemplate().update(query,args);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode addModifyFrlTuning(FrlMemoMappingsNewVb vObject){
		List<FrlMemoMappingsNewVb> collTemp = null;
		ExceptionCode exceptionCode =null;
		strApproveOperation =Constants.MODIFY;
		strErrorDesc  = "";
		strCurrentOperation = Constants.MODIFY;
		setServiceDefaults();
		try{
			vObject.setMaker(getIntCurrentUserId());
			int retVal = 0;
			collTemp  = getQueryResultTuning(vObject);
			if (collTemp!=null && collTemp.size() > 0){
				retVal = deleteFtpTuning(vObject);
				if(retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					return exceptionCode;
				}
			}
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setMaker(getIntCurrentUserId());
			vObject.setVerifier(getIntCurrentUserId());
			retVal = doInsertionFrlTuning(vObject);
			if(retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				return exceptionCode;
			}
			exceptionCode = getResultObject(retVal);
			return exceptionCode;
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
}