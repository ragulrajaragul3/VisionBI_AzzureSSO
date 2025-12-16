package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.Paginationhelper;
import com.vision.util.ValidationUtil;
import com.vision.vb.AuditTrailDataVb;
import com.vision.vb.CommonVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.TableColumnsVb;

public class TableColumnsDao extends AbstractDao<TableColumnsVb> {
	private String owner;
	public int retVal = 0;
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				tableColumnsVb.setTableName(rs.getString("TABLE_NAME"));
				/*tableColumnsVb.setColSeq(rs.getString("COLUMN_SEQUENCE"));
				tableColumnsVb.setColName(rs.getString("COLUMN_NAME"));*/
				return tableColumnsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				
				tableColumnsVb.setTableName(rs.getString("TABLE_NAME"));
				tableColumnsVb.setColSeq(rs.getString("COLUMN_SEQUENCE"));
				tableColumnsVb.setColName(rs.getString("COLUMN_NAME"));
				tableColumnsVb.setColDesc(rs.getString("COLUMN_DESCRIPTION"));
				if(rs.getString("COLUMN_PRIMARYKEY")!=null)
					tableColumnsVb.setPrimaryKey(rs.getString("COLUMN_PRIMARYKEY"));
				tableColumnsVb.setManFlagNt(rs.getInt("MANDATORY_FLAG_NT"));
				if(rs.getString("MANDATORY_FLAG")!=null)
					tableColumnsVb.setManFlag(rs.getInt("MANDATORY_FLAG"));
				if(rs.getString("VALIDATION_RULE_IDS")!=null)
					tableColumnsVb.setValRuleId(rs.getString("VALIDATION_RULE_IDS"));
				if(rs.getString("LOOKUP_TABLE")!=null)
					tableColumnsVb.setLookUpTable(rs.getString("LOOKUP_TABLE"));
				/*if(rs.getString("MACRO_MAPPINGS")!=null)
					tableColumnsVb.setHidMacMap(rs.getString("MACRO_MAPPINGS"));
				*/
				if(rs.getString("MACRO_MAPPINGS")!=null){
				if(ValidationUtil.isValid(rs.getString("MACRO_MAPPINGS"))){
					tableColumnsVb.setHidMacMap(rs.getString("MACRO_MAPPINGS"));
					if(rs.getString("MACRO_MAPPINGS").contains("\n")){
						tableColumnsVb.setHidMacMap(rs.getString("MACRO_MAPPINGS").replaceAll("\n", ""));
					}
					if(rs.getString("MACRO_MAPPINGS").contains("\r")){
						tableColumnsVb.setHidMacMap(rs.getString("MACRO_MAPPINGS").replaceAll("\r", ""));
					}
					if(rs.getString("MACRO_MAPPINGS").contains("\r\n")){
						tableColumnsVb.setHidMacMap(rs.getString("MACRO_MAPPINGS").replaceAll("\r\n", ""));
					}
				}else{
					tableColumnsVb.setHidMacMap(rs.getString("MACRO_MAPPINGS"));
				 }
				}
				tableColumnsVb.setLookUpDataLoadAt(rs.getInt("LOOKUP_DATA_LOADING_AT"));
				if(rs.getString("LOOKUP_DATA_LOADING")!=null)
					tableColumnsVb.setLookUpDataLoad(rs.getString("LOOKUP_DATA_LOADING"));
				tableColumnsVb.setValueTrimAt(rs.getInt("VALUE_TRIM_FLAG_AT"));
				if(rs.getString("VALUE_TRIM_FLAG")!=null)
					tableColumnsVb.setValueTrim(rs.getString("VALUE_TRIM_FLAG"));
				if(rs.getString("EFFECTIVE_DATE")!=null)
					tableColumnsVb.setEffectiveDate(rs.getString("EFFECTIVE_DATE"));
				if(rs.getString("DEFAULT_VALUE")!=null)
					tableColumnsVb.setDefValue(rs.getString("DEFAULT_VALUE"));
				if(rs.getString("INVALID_VALUE")!=null)
					tableColumnsVb.setInValValue(rs.getString("INVALID_VALUE"));
				tableColumnsVb.setTableColumnStatusNt(rs.getInt("TABLE_COLUMN_STATUS_NT"));
				if(rs.getString("TABLE_COLUMN_STATUS")!=null)
					tableColumnsVb.setTableColumnStatus(rs.getInt("TABLE_COLUMN_STATUS"));
				tableColumnsVb.setDbStatus(rs.getInt("TABLE_COLUMN_STATUS"));
				tableColumnsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				if(rs.getString("RECORD_INDICATOR")!=null){
					tableColumnsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
					tableColumnsVb.setChecked(true);
				}else{
					tableColumnsVb.setNewRecord(true);
					tableColumnsVb.setNewRec(true);
					tableColumnsVb.setChecked(false);
				}
				tableColumnsVb.setMaker(rs.getInt("MAKER"));
				tableColumnsVb.setVerifier(rs.getInt("VERIFIER"));
				tableColumnsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				tableColumnsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				tableColumnsVb.setDateCreation(rs.getString("DATE_CREATION"));
				if(rs.getString("ENABLE_AUDIT")!=null)
					tableColumnsVb.setEnableAudit(rs.getString("ENABLE_AUDIT"));
				return tableColumnsVb;
			}
		};
		return mapper;
	}
	
	protected RowMapper getMapperRowCol(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				tableColumnsVb.setTableName(rs.getString("TNAME"));
				tableColumnsVb.setColSeq(rs.getString("COLUMN_ID"));
				tableColumnsVb.setColName(rs.getString("COLUMN_NAME"));
				tableColumnsVb.setColDesc(rs.getString("DESCRIPTION"));
				return tableColumnsVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapperRowColNotBind(){
		RowMapper mapper = new RowMapper() {

			@Override
			public Object mapRow(ResultSet arg0, int arg1) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				return tableColumnsVb;
			}
		};
		return mapper;
	}
	public List<TableColumnsVb> getQueryPopupResults(TableColumnsVb dObj){
		Vector<Object> params = new Vector<Object>();
		/*StringBuffer strBufApprove = new StringBuffer("SELECT DISTINCT TAppr.TABLE_NAME, TAppr.COLUMN_SEQUENCE, TAppr.COLUMN_NAME FROM VISION_DBP_COLUMNS TAppr ");
		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_DBP_COLUMNS_PEND TPend Where " + 
			"TAppr.TABLE_NAME = TPend.TABLE_NAME " + 
			"And TAppr.COLUMN_NAME = TPend.COLUMN_NAME )");
		StringBuffer strBufPending = new StringBuffer("SELECT DISTINCT TPend.TABLE_NAME, TPend.COLUMN_SEQUENCE, TPend.COLUMN_NAME FROM VISION_DBP_COLUMNS_PEND TPend ");*/
		StringBuffer strBufApprove = new StringBuffer("SELECT DISTINCT T1.TABLE_NAME FROM all_tab_cols T1, VISION_DBP_COLUMNS TAppr "+
				" where T1.TABLE_NAME=TAppr.TABLE_NAME(+) AND UPPER(T1.OWNER)=UPPER('"+owner+"') ");
		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_DBP_COLUMNS_PEND TPend Where " + 
			"TAppr.TABLE_NAME = TPend.TABLE_NAME )");
		StringBuffer strBufPending = new StringBuffer("SELECT DISTINCT T1.TABLE_NAME FROM all_tab_cols T1, VISION_DBP_COLUMNS_PEND TPend "+
				" where T1.TABLE_NAME=TPend.TABLE_NAME(+) AND UPPER(T1.OWNER)=UPPER('"+owner+"') ");

		try
		{
			if (ValidationUtil.isValid(dObj.getTableName()))
			{
				params.addElement("%" + dObj.getTableName().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(T1.TABLE_NAME) like ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(T1.TABLE_NAME) like ?", strBufPending);
			}
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getTableColumnStatus() != -1){
				params.addElement(new Integer(dObj.getTableColumnStatus()));
				CommonUtils.addToQuery("TAppr.TABLE_COLUMN_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TABLE_COLUMN_STATUS = ?", strBufPending);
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

		String orderBy = " Order By TABLE_NAME ";
		return getQueryPopupResults1(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper(), false);
	}

	public List<TableColumnsVb> getQueryResults(TableColumnsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("SELECT T1.TABLE_NAME, T1.COLUMN_ID AS COLUMN_SEQUENCE, T1.COLUMN_NAME, NVL(TAppr.COLUMN_DESCRIPTION,T1.COLUMN_NAME) AS COLUMN_DESCRIPTION, " +
			" TAppr.COLUMN_PRIMARYKEY, TAppr.MANDATORY_FLAG_NT, TAppr.MANDATORY_FLAG, TAppr.VALIDATION_RULE_IDS, TAppr.LOOKUP_TABLE, " +
			" TAppr.MACRO_MAPPINGS, TAppr.LOOKUP_DATA_LOADING_AT, TAppr.LOOKUP_DATA_LOADING, TAppr.DEFAULT_VALUE, TAppr.INVALID_VALUE, To_Char(TAppr.EFFECTIVE_DATE, 'DD-MM-RRRR') EFFECTIVE_DATE, " +
			" TAppr.TABLE_COLUMN_STATUS_NT, TAppr.TABLE_COLUMN_STATUS,TAppr.VALUE_TRIM_FLAG_AT,TAppr.VALUE_TRIM_FLAG, TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT, " +
			" TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS,To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, " +
			" To_Char(TAppr.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION, TAppr.ENABLE_AUDIT FROM all_tab_cols T1,VISION_DBP_COLUMNS TAppr " +
			" WHERE T1.COLUMN_NAME=TAPPR.COLUMN_NAME(+) AND T1.TABLE_NAME=TAPPR.TABLE_NAME(+) AND T1.TABLE_NAME='"+dObj.getTableName()+"' " +
			" AND  UPPER(T1.OWNER)=UPPER(?) "); 
		String strWhereNotExists = new String(" Not Exists (Select 'X' From VISION_DBP_COLUMNS_PEND TPend Where " + 
			"T1.TABLE_NAME = TPend.TABLE_NAME " + 
			"And T1.COLUMN_NAME = TPend.COLUMN_NAME )");
		StringBuffer strBufPending = new StringBuffer("SELECT T1.TABLE_NAME, T1.COLUMN_ID AS COLUMN_SEQUENCE, T1.COLUMN_NAME, NVL(TPend.COLUMN_DESCRIPTION,T1.COLUMN_NAME) AS COLUMN_DESCRIPTION, " +
			" TPend.COLUMN_PRIMARYKEY, TPend.MANDATORY_FLAG_NT, TPend.MANDATORY_FLAG, TPend.VALIDATION_RULE_IDS, TPend.LOOKUP_TABLE, " +
			" TPend.MACRO_MAPPINGS, TPend.LOOKUP_DATA_LOADING_AT, TPend.LOOKUP_DATA_LOADING, TPend.DEFAULT_VALUE, TPend.INVALID_VALUE, To_Char(TPend.EFFECTIVE_DATE, 'DD-MM-RRRR') EFFECTIVE_DATE, " +
			" TPend.TABLE_COLUMN_STATUS_NT, TPend.TABLE_COLUMN_STATUS,Tpend.VALUE_TRIM_FLAG_AT,Tpend.VALUE_TRIM_FLAG, TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT, " +
			" TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS,To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, " +
			" To_Char(TPend.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION, TPend.ENABLE_AUDIT "+
			" FROM all_tab_cols T1,VISION_DBP_COLUMNS_PEND TPend " +
			" WHERE T1.COLUMN_NAME=TPend.COLUMN_NAME AND T1.TABLE_NAME=TPend.TABLE_NAME AND T1.TABLE_NAME='"+dObj.getTableName()+"' " +
			" AND  UPPER(T1.OWNER)=UPPER(?) ");
		try{
				params.addElement(owner.trim());
				String orderBy = " Order by COLUMN_SEQUENCE";
				return getQueryPopupResults1(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, true);
		}catch(Exception ex){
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
	protected <E extends CommonVb> List<E> getQueryPopupResults1(E dObj,StringBuffer pendingQuery, StringBuffer approveQuery, 
			String whereNotExistsQuery,	String orderBy, Vector<Object> params, boolean queryResults){
		return getQueryPopupResults1(dObj, pendingQuery, approveQuery, whereNotExistsQuery, orderBy, params, getMapper(), queryResults);
	}
	protected <E extends CommonVb> List<E> getQueryPopupResults1(E dObj,StringBuffer pendingQuery, StringBuffer approveQuery, 
			String whereNotExistsQuery,	String orderBy, Vector<Object> params, RowMapper rowMapper, boolean queryResults){
		Object objParams[]=null;
		int Ctr = 0;
		int Ctr2 = 0;
		List<E> result;
		// Now the params are ready with the values.Create an object array and insert the values into it
		if(dObj.isVerificationRequired() && dObj.getRecordIndicator() != 0){
			if(params.size()>0)
				objParams = new Object[params.size()*2];
		}else{
			if(params.size()>0)
				objParams = new Object[params.size()];
		}
		for(Ctr=0; Ctr < params.size(); Ctr++)
			objParams[Ctr] = (Object) params.elementAt(Ctr);
		
		Paginationhelper<E> paginationhelper = new Paginationhelper<E>(); 
		if(dObj.isVerificationRequired() && dObj.getRecordIndicator() != 0){
			//Same set of parameters are needed for the Pending table query too
			//So add another set of similar values to the objects array
			for(Ctr2=0 ; Ctr2 < params.size(); Ctr2++, Ctr++)
				objParams[Ctr] = (Object) params.elementAt(Ctr2);
			if(whereNotExistsQuery != null && !whereNotExistsQuery.isEmpty() && approveQuery != null)
				CommonUtils.addToQuery(whereNotExistsQuery, approveQuery);
			approveQuery.append(orderBy);
			String query = "";
			query = pendingQuery.toString() + " Union " + approveQuery.toString();
//			query = approveQuery.toString() + " Union " + pendingQuery.toString();
			if(queryResults){
				result = getJdbcTemplate().query(query.toString(),objParams,getMapper());
			}else{
				if(((CommonVb) dObj).getTotalRows()  <= 0){
					result = paginationhelper.fetchPage(getJdbcTemplate(), query, 
							objParams, ((CommonVb) dObj).getCurrentPage(), ((CommonVb) dObj).getMaxRecords(), rowMapper == null ? getMapper(): rowMapper);
					((CommonVb) dObj).setTotalRows(paginationhelper.getTotalRows());
				}else{
					result = paginationhelper.fetchPage(getJdbcTemplate(), query, 
							objParams, ((CommonVb) dObj).getCurrentPage(), ((CommonVb) dObj).getMaxRecords(), ((CommonVb) dObj).getTotalRows(), rowMapper == null ? getMapper(): rowMapper); 
				}				
			}
		}else{
			if(dObj.getTotalRows()  <= 0){
				if(queryResults){
					result = getJdbcTemplate().query(approveQuery.toString()+orderBy,objParams,getMapper());
				}else{
					result = paginationhelper.fetchPage(getJdbcTemplate(), approveQuery.toString()+orderBy, 
							objParams, dObj.getCurrentPage(), dObj.getMaxRecords(), rowMapper == null ? getMapper(): rowMapper);
					dObj.setTotalRows(paginationhelper.getTotalRows());
				}
			}else{
				if(queryResults){
					result = getJdbcTemplate().query(approveQuery.toString()+orderBy,objParams,getMapper());
				}else{
					result = paginationhelper.fetchPage(getJdbcTemplate(), approveQuery.toString()+orderBy, 
							objParams, dObj.getCurrentPage(), dObj.getMaxRecords(), dObj.getTotalRows(), rowMapper == null ? getMapper(): rowMapper);
				}
			}
		}
		return result;
	}
	public List<TableColumnsVb> getQueryResultsForReview(TableColumnsVb dObj, int intStatus){
		List<TableColumnsVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		StringBuffer strQueryAppr = new StringBuffer("SELECT TABLE_NAME, TAppr.COLUMN_SEQUENCE, TAppr.COLUMN_NAME, TAppr.COLUMN_DESCRIPTION, TAppr.COLUMN_PRIMARYKEY, TAppr.MANDATORY_FLAG_NT, TAppr.MANDATORY_FLAG, " +
			"TAppr.VALIDATION_RULE_IDS, TAppr.LOOKUP_TABLE, TAppr.MACRO_MAPPINGS, TAppr.LOOKUP_DATA_LOADING_AT, TAppr.LOOKUP_DATA_LOADING, TAppr.DEFAULT_VALUE, TAppr.INVALID_VALUE, To_Char(TAppr.EFFECTIVE_DATE, 'DD-MM-RRRR') EFFECTIVE_DATE, " +
			"TAppr.TABLE_COLUMN_STATUS_NT, TAppr.TABLE_COLUMN_STATUS,TAppr.VALUE_TRIM_FLAG_AT,TAppr.VALUE_TRIM_FLAG, TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS, " + 
			"To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, To_Char(TAppr.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION,TAppr.ENABLE_AUDIT FROM VISION_DBP_COLUMNS TAppr Where TAppr.TABLE_NAME=? AND TAppr.COLUMN_NAME=?");
		StringBuffer strQueryPend = new StringBuffer("SELECT TABLE_NAME, TPend.COLUMN_SEQUENCE, TPend.COLUMN_NAME, TPend.COLUMN_DESCRIPTION, TPend.COLUMN_PRIMARYKEY, TPend.MANDATORY_FLAG_NT, TPend.MANDATORY_FLAG, " +
			"TPend.VALIDATION_RULE_IDS, TPend.LOOKUP_TABLE, TPend.MACRO_MAPPINGS, TPend.LOOKUP_DATA_LOADING_AT, TPend.LOOKUP_DATA_LOADING, TPend.DEFAULT_VALUE, TPend.INVALID_VALUE, To_Char(TPend.EFFECTIVE_DATE, 'DD-MM-RRRR') EFFECTIVE_DATE, " +
			"TPend.TABLE_COLUMN_STATUS_NT, TPend.TABLE_COLUMN_STATUS,Tpend.VALUE_TRIM_FLAG_AT,Tpend.VALUE_TRIM_FLAG, TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS, " +
			"To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, To_Char(TPend.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION, TPend.ENABLE_AUDIT FROM VISION_DBP_COLUMNS_PEND TPend Where TPend.TABLE_NAME=? AND TPend.COLUMN_NAME=?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTableName());	//[TABLE_NAME]
		objParams[1] = new String(dObj.getColName());   //[COLUMN_NAME]
		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0){
				logger.info(strQueryAppr.toString());
				logger.info(objParams[0]+" "+objParams[1]);
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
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
	public List<TableColumnsVb> selectApprovedRecord(TableColumnsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<TableColumnsVb> doSelectPendingRecord(TableColumnsVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_PENDING);
	}

	@Override
	public void setServiceDefaults(){
		serviceName = "TableColumns";
		serviceDesc = CommonUtils.getResourceManger().getString("tableColumns");
		tableName = "VISION_DBP_COLUMNS";
		childTableName = "VISION_DBP_COLUMNS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(TableColumnsVb records){return records.getTableColumnStatus();}

	@Override
	protected void setStatus(TableColumnsVb vObject,int status){vObject.setTableColumnStatus(status);}

	@Override
	public int doInsertionAppr(TableColumnsVb vObject){
		String query = "INSERT INTO VISION_DBP_COLUMNS(TABLE_NAME,COLUMN_SEQUENCE,COLUMN_NAME,COLUMN_DESCRIPTION,COLUMN_PRIMARYKEY,MANDATORY_FLAG_NT, " +
			"MANDATORY_FLAG,VALIDATION_RULE_IDS,LOOKUP_TABLE,MACRO_MAPPINGS,LOOKUP_DATA_LOADING_AT,LOOKUP_DATA_LOADING,DEFAULT_VALUE," +
			"INVALID_VALUE,EFFECTIVE_DATE,VALUE_TRIM_FLAG_AT,VALUE_TRIM_FLAG,TABLE_COLUMN_STATUS_NT,TABLE_COLUMN_STATUS,MAKER,VERIFIER,RECORD_INDICATOR_NT,RECORD_INDICATOR," +
			"INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION, ENABLE_AUDIT) Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, To_Date(?, 'DD-MM-RRRR'), ?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE, SYSDATE, ?)";
		Object args[] = {vObject.getTableName(),vObject.getColSeq(),vObject.getColName(),vObject.getColDesc(),vObject.getPrimaryKey(),vObject.getManFlagNt(),
				vObject.getManFlag(),vObject.getValRuleId(),vObject.getLookUpTable(),vObject.getHidMacMap(),vObject.getLookUpDataLoadAt(),vObject.getLookUpDataLoad(),vObject.getDefValue(),
				vObject.getInValValue(),vObject.getEffectiveDate(),vObject.getValueTrimAt(),vObject.getValueTrim(),vObject.getTableColumnStatusNt(),vObject.getTableColumnStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getInternalStatus(), vObject.getEnableAudit()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(TableColumnsVb vObject){
		String query = "INSERT INTO VISION_DBP_COLUMNS_PEND(TABLE_NAME,COLUMN_SEQUENCE,COLUMN_NAME,COLUMN_DESCRIPTION,COLUMN_PRIMARYKEY,MANDATORY_FLAG_NT, " +
			"MANDATORY_FLAG,VALIDATION_RULE_IDS,LOOKUP_TABLE,MACRO_MAPPINGS,LOOKUP_DATA_LOADING_AT,LOOKUP_DATA_LOADING,DEFAULT_VALUE, " +
			"INVALID_VALUE,EFFECTIVE_DATE,VALUE_TRIM_FLAG_AT,VALUE_TRIM_FLAG,TABLE_COLUMN_STATUS_NT,TABLE_COLUMN_STATUS,MAKER,VERIFIER,RECORD_INDICATOR_NT,RECORD_INDICATOR, " +
			"INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION, ENABLE_AUDIT) Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, To_Date(?, 'DD-MM-RRRR'),?, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE, SYSDATE, ?)";
		Object args[] = {vObject.getTableName(),vObject.getColSeq(),vObject.getColName(),vObject.getColDesc(),vObject.getPrimaryKey(),vObject.getManFlagNt(),
				vObject.getManFlag(),vObject.getValRuleId(),vObject.getLookUpTable(),vObject.getHidMacMap(),vObject.getLookUpDataLoadAt(),vObject.getLookUpDataLoad(),vObject.getDefValue(),
				vObject.getInValValue(),vObject.getEffectiveDate(),vObject.getValueTrimAt(),vObject.getValueTrim(),vObject.getTableColumnStatusNt(),vObject.getTableColumnStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getInternalStatus(), vObject.getEnableAudit()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPendWithDc(TableColumnsVb vObject){
		String query = "INSERT INTO VISION_DBP_COLUMNS_PEND(TABLE_NAME,COLUMN_SEQUENCE,COLUMN_NAME,COLUMN_DESCRIPTION,COLUMN_PRIMARYKEY,MANDATORY_FLAG_NT, " +
			"MANDATORY_FLAG,VALIDATION_RULE_IDS,LOOKUP_TABLE,MACRO_MAPPINGS,LOOKUP_DATA_LOADING_AT,LOOKUP_DATA_LOADING,DEFAULT_VALUE, " +
			"INVALID_VALUE,EFFECTIVE_DATE,VALUE_TRIM_FLAG_AT,VALUE_TRIM_FLAG,TABLE_COLUMN_STATUS_NT,TABLE_COLUMN_STATUS,MAKER,VERIFIER,RECORD_INDICATOR_NT,RECORD_INDICATOR, " +
			"INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION, ENABLE_AUDIT) Values ( ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, To_Date(?, 'DD-MM-YYYY'), ? ,?, ?, ?, ?, ?, ?, ?, ?, SYSDATE, To_Date(?,'DD-MM-YYYY HH24:MI:SS'), ?)";
		Object args[] = {vObject.getTableName(),vObject.getColSeq(),vObject.getColName(),vObject.getColDesc(),vObject.getPrimaryKey(),vObject.getManFlagNt(),
				vObject.getManFlag(),vObject.getValRuleId(),vObject.getLookUpTable(),vObject.getHidMacMap(),vObject.getLookUpDataLoadAt(),vObject.getLookUpDataLoad(),vObject.getDefValue(),
				vObject.getInValValue(),vObject.getEffectiveDate(),vObject.getValueTrimAt(),vObject.getValueTrim(),vObject.getTableColumnStatusNt(),vObject.getTableColumnStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getInternalStatus(), vObject.getDateCreation(), vObject.getEnableAudit()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(TableColumnsVb vObject){
		String query = "UPDATE VISION_DBP_COLUMNS SET COLUMN_SEQUENCE=?,COLUMN_NAME=?, COLUMN_DESCRIPTION=?, COLUMN_PRIMARYKEY=?, MANDATORY_FLAG_NT=?, MANDATORY_FLAG=?, " +
			 "VALIDATION_RULE_IDS=?, LOOKUP_TABLE=?, MACRO_MAPPINGS=?, LOOKUP_DATA_LOADING_AT=?, LOOKUP_DATA_LOADING=?, DEFAULT_VALUE=?, " +
			 "INVALID_VALUE=?, EFFECTIVE_DATE=To_Date(?, 'DD-MM-RRRR'), VALUE_TRIM_FLAG_AT = ? ,VALUE_TRIM_FLAG =?,TABLE_COLUMN_STATUS_NT=?, TABLE_COLUMN_STATUS=?, MAKER=?, VERIFIER=?, RECORD_INDICATOR_NT=?, RECORD_INDICATOR=?, " +
			 "INTERNAL_STATUS=?, DATE_LAST_MODIFIED=SYSDATE, ENABLE_AUDIT = ? WHERE TABLE_NAME=? AND COLUMN_NAME=? ";
		Object args[] = {vObject.getColSeq(),vObject.getColName(),vObject.getColDesc(),vObject.getPrimaryKey(),vObject.getManFlagNt(),
				vObject.getManFlag(),vObject.getValRuleId(),vObject.getLookUpTable(),vObject.getHidMacMap(),vObject.getLookUpDataLoadAt(),vObject.getLookUpDataLoad(),vObject.getDefValue(),
				vObject.getInValValue(),vObject.getEffectiveDate(),vObject.getValueTrimAt(),vObject.getValueTrim(),vObject.getTableColumnStatusNt(),vObject.getTableColumnStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getInternalStatus(), vObject.getEnableAudit(), vObject.getTableName(),vObject.getColName()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(TableColumnsVb vObject){
		String query = "UPDATE VISION_DBP_COLUMNS_PEND SET COLUMN_SEQUENCE=?,COLUMN_NAME=?, COLUMN_DESCRIPTION=?, COLUMN_PRIMARYKEY=?, MANDATORY_FLAG_NT=?, MANDATORY_FLAG=?, " +
			" VALIDATION_RULE_IDS=?, LOOKUP_TABLE=?, MACRO_MAPPINGS=?, LOOKUP_DATA_LOADING_AT=?, LOOKUP_DATA_LOADING=?, DEFAULT_VALUE=?, " +
			" INVALID_VALUE=?, EFFECTIVE_DATE=To_Date(?, 'DD-MM-RRRR'),VALUE_TRIM_FLAG_AT = ?,VALUE_TRIM_FLAG =?, TABLE_COLUMN_STATUS_NT=?, TABLE_COLUMN_STATUS=?, MAKER=?, VERIFIER=?, RECORD_INDICATOR_NT=?, RECORD_INDICATOR=?, " +
			"INTERNAL_STATUS=?, DATE_LAST_MODIFIED=SYSDATE, ENABLE_AUDIT = ? WHERE TABLE_NAME=? AND COLUMN_NAME=? ";
		Object args[] = {vObject.getColSeq(),vObject.getColName(),vObject.getColDesc(),vObject.getPrimaryKey(),vObject.getManFlagNt(),
				vObject.getManFlag(),vObject.getValRuleId(),vObject.getLookUpTable(),vObject.getHidMacMap(),vObject.getLookUpDataLoadAt(),vObject.getLookUpDataLoad(),vObject.getDefValue(),
				vObject.getInValValue(),vObject.getEffectiveDate(),vObject.getValueTrimAt(),vObject.getValueTrim(),vObject.getTableColumnStatusNt(),vObject.getTableColumnStatus(),vObject.getMaker(),vObject.getVerifier(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
				vObject.getInternalStatus(), vObject.getEnableAudit(), vObject.getTableName(),vObject.getColName()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(TableColumnsVb vObject){
		String query = "DELETE FROM VISION_DBP_COLUMNS WHERE TABLE_NAME=? AND COLUMN_NAME=? " ;
		Object args[] = {vObject.getTableName(),vObject.getColName()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(TableColumnsVb vObject){
		String query = "DELETE FROM VISION_DBP_COLUMNS_PEND WHERE TABLE_NAME=? AND COLUMN_NAME=? " ;
		Object args[] = {vObject.getTableName(),vObject.getColName()};
		return getJdbcTemplate().update(query,args);
	}
	
	
	
	public List<TableColumnsVb> checkForRecordExist(TableColumnsVb dObj, int intStatus){

		List<TableColumnsVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("SELECT TABLE_NAME, TAppr.COLUMN_SEQUENCE, TAppr.COLUMN_NAME, TAppr.COLUMN_DESCRIPTION, TAppr.COLUMN_PRIMARYKEY, TAppr.MANDATORY_FLAG_NT, TAppr.MANDATORY_FLAG, " +
			"TAppr.VALIDATION_RULE_IDS, TAppr.LOOKUP_TABLE, TAppr.MACRO_MAPPINGS, TAppr.LOOKUP_DATA_LOADING_AT, TAppr.LOOKUP_DATA_LOADING, TAppr.DEFAULT_VALUE, TAppr.INVALID_VALUE, To_Char(TAppr.EFFECTIVE_DATE, 'DD-MM-RRRR') EFFECTIVE_DATE, " +
			"TAppr.VALUE_TRIM_FLAG_AT,TAppr.VALUE_TRIM_FLAG,TAppr.TABLE_COLUMN_STATUS_NT, TAppr.TABLE_COLUMN_STATUS, TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, TAppr.INTERNAL_STATUS, " + 
			"To_Char(TAppr.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, To_Char(TAppr.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION, TAppr.ENABLE_AUDIT FROM VISION_DBP_COLUMNS TAppr Where TAppr.TABLE_NAME=? ");
		StringBuffer strQueryPend = new StringBuffer("SELECT TABLE_NAME, TPend.COLUMN_SEQUENCE, TPend.COLUMN_NAME, TPend.COLUMN_DESCRIPTION, TPend.COLUMN_PRIMARYKEY, TPend.MANDATORY_FLAG_NT, TPend.MANDATORY_FLAG, " +
			"TPend.VALIDATION_RULE_IDS, TPend.LOOKUP_TABLE, TPend.MACRO_MAPPINGS, TPend.LOOKUP_DATA_LOADING_AT, TPend.LOOKUP_DATA_LOADING, TPend.DEFAULT_VALUE, TPend.INVALID_VALUE, To_Char(TPend.EFFECTIVE_DATE, 'DD-MM-RRRR') EFFECTIVE_DATE, " +
			"Tpend.VALUE_TRIM_FLAG_AT,Tpend.VALUE_TRIM_FLAG,TPend.TABLE_COLUMN_STATUS_NT, TPend.TABLE_COLUMN_STATUS, TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, TPend.INTERNAL_STATUS, " +
			"To_Char(TPend.DATE_LAST_MODIFIED, 'DD-MM-RRRR HH24:MI:SS') DATE_LAST_MODIFIED, To_Char(TPend.DATE_CREATION, 'DD-MM-RRRR HH24:MI:SS') DATE_CREATION, TPend.ENABLE_AUDIT FROM VISION_DBP_COLUMNS_PEND TPend Where TPend.TABLE_NAME=? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getTableName());	//[TENOR_APPLICATION_CODE]
		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperRowColNotBind());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapperRowColNotBind());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	public List<TableColumnsVb> doResultsrowcolForTransaction(TableColumnsVb dObj){
		StringBuffer strQueryAppr =null;
		StringBuffer strQuery =null;
		String union="";
		String query ="";
		ExceptionCode exceptionCode =null;
		List<TableColumnsVb> collTemp = null;
		List<TableColumnsVb> collTemp1 = null;
		final int intKeyFieldsCount;
		StringBuilder builder = new StringBuilder();
		collTemp = checkForRecordExist(dObj, Constants.STATUS_PENDING);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0 && dObj.isVerificationRequired()){
			collTemp = getQueryResults(dObj,1);
			return collTemp;
			
		}else{
			collTemp = null;
			collTemp = checkForRecordExist(dObj,Constants.STATUS_ZERO);

			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() > 0){
				collTemp = getQueryResults(dObj,0);
				return collTemp;
				
			}else if (collTemp.size() == 0){
				collTemp = getQueryResults(dObj,0);
				return collTemp;
			}
		}
		return null;
	}
	
	@Override
	protected String getAuditString(TableColumnsVb vObject)
	{
		final String auditDelimiter = vObject.getAuditDelimiter();
		final String auditDelimiterColVal = vObject.getAuditDelimiterColVal();
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(ValidationUtil.isValid(vObject.getTableName()))
				strAudit.append("TABLE_NAME"+auditDelimiterColVal+vObject.getTableName().trim());
			else
				strAudit.append("TABLE_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("COLUMN_SEQUENCE"+auditDelimiterColVal+vObject.getColSeq());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getColName()))
				strAudit.append("COLUMN_NAME"+auditDelimiterColVal+vObject.getColName().trim());
			else
				strAudit.append("COLUMN_NAME"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getColDesc()))
				strAudit.append("COLUMN_DESCRIPTION"+auditDelimiterColVal+vObject.getColDesc().trim());
			else
				strAudit.append("COLUMN_DESCRIPTION"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getPrimaryKey()))
				strAudit.append("COLUMN_PRIMARYKEY"+auditDelimiterColVal+vObject.getPrimaryKey().trim());
			else
				strAudit.append("COLUMN_PRIMARYKEY"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("MANDATORY_FLAG_NT"+auditDelimiterColVal+vObject.getManFlagNt());
			strAudit.append(auditDelimiter);
			strAudit.append("MANDATORY_FLAG"+auditDelimiterColVal+vObject.getManFlag());
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getValRuleId()))
				strAudit.append("VALIDATION_RULE_IDS"+auditDelimiterColVal+vObject.getValRuleId().trim());
			else
				strAudit.append("VALIDATION_RULE_IDS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getHidMacMap()))
				strAudit.append("MACRO_MAPPINGS"+auditDelimiterColVal+vObject.getHidMacMap().trim());
			else
				strAudit.append("MACRO_MAPPINGS"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getLookUpTable()))
				strAudit.append("LOOKUP_TABLE"+auditDelimiterColVal+vObject.getLookUpTable().trim());
			else
				strAudit.append("LOOKUP_TABLE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("LOOKUP_DATA_LOADING_AT"+auditDelimiterColVal+vObject.getLookUpDataLoadAt());
			strAudit.append(auditDelimiter);
			strAudit.append("LOOKUP_DATA_LOADING"+auditDelimiterColVal+vObject.getLookUpDataLoad());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getDefValue()))
				strAudit.append("DEFAULT_VALUE"+auditDelimiterColVal+vObject.getDefValue().trim());
			else
				strAudit.append("DEFAULT_VALUE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getInValValue()))
				strAudit.append("INVALID_VALUE"+auditDelimiterColVal+vObject.getInValValue().trim());
			else
				strAudit.append("INVALID_VALUE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("VALUE_TRIM_FLAG_AT"+auditDelimiterColVal+vObject.getValueTrimAt());
			strAudit.append(auditDelimiter);
			/*strAudit.append(vObject.getValueTrim());
			strAudit.append(auditDelimiter);*/
			
			if(ValidationUtil.isValid(vObject.getValueTrimFlag()))
				strAudit.append("VALUE_TRIM_FLAG"+auditDelimiterColVal+vObject.getValueTrim().trim());
			else
				strAudit.append("VALUE_TRIM_FLAG"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getEffectiveDate()))
				strAudit.append("EFFECTIVE_DATE"+auditDelimiterColVal+vObject.getEffectiveDate().trim());
			else
				strAudit.append("EFFECTIVE_DATE"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			strAudit.append("TABLE_COLUMN_STATUS_NT"+auditDelimiterColVal+vObject.getTableColumnStatusNt());
			strAudit.append(auditDelimiter);
			strAudit.append("TABLE_COLUMN_STATUS"+auditDelimiterColVal+vObject.getTableColumnStatus());
			strAudit.append(auditDelimiter);      
			strAudit.append("MAKER"+auditDelimiterColVal+vObject.getMaker());
			strAudit.append(auditDelimiter);
			strAudit.append("VERIFIER"+auditDelimiterColVal+vObject.getVerifier());
			strAudit.append(auditDelimiter);
			strAudit.append("RECORD_INDICATOR_NT"+auditDelimiterColVal+vObject.getRecordIndicatorNt());
			strAudit.append(auditDelimiter);
			strAudit.append("RECORD_INDICATOR"+auditDelimiterColVal+vObject.getRecordIndicator());
			strAudit.append(auditDelimiter);
			strAudit.append("INTERNAL_STATUS"+auditDelimiterColVal+vObject.getInternalStatus());
			strAudit.append(auditDelimiter);
			if(ValidationUtil.isValid(vObject.getDateLastModified()))
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+vObject.getDateLastModified().trim());
			else
				strAudit.append("DATE_LAST_MODIFIED"+auditDelimiterColVal+"NULL");
			strAudit.append(auditDelimiter);
			
			if(ValidationUtil.isValid(vObject.getDateCreation()))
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
	
	public List<TableColumnsVb> findTableColumns(TableColumnsVb tableColumnsVb) throws DataAccessException {
		String tableName="";
		if((tableColumnsVb.getTableName()!=null && tableColumnsVb.getTableName()!="")){
			 tableName= (tableColumnsVb.getTableName());
		}
		String sql = "SELECT COLUMN_NAME FROM ALL_TAB_COLS WHERE TABLE_NAME='"+tableName+"'  AND UPPER(OWNER)='"+owner.toUpperCase()+"' ORDER BY COLUMN_ID";
		return getJdbcTemplate().query(sql,  getTableColumns());
	}
	@SuppressWarnings("unchecked")
	public List<TableColumnsVb> findMacroMappingsParam(TableColumnsVb tableColumnsVb) throws DataAccessException {
		String validationRuleId="";
		if((tableColumnsVb.getValRuleId()!=null && tableColumnsVb.getValRuleId()!="")){
			validationRuleId= (tableColumnsVb.getValRuleId().replaceAll(",", "','"));
		}
		String sql = "SELECT VALIDATION_RULE_ID,VALIDATION_RULE_DESCRIPTION,MACRO_PARAMETER_LIST,ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES WHERE ERROR_CODE=VISION_DBP_RULES.ERROR_CODE) AS ERROR_DESCRIPTION ,ERROR_CODE_OVERRIDE,RECORD_STATUS_MAPPING_FLAG,OVERRIDE_INVALID_VALUE FROM VISION_DBP_RULES WHERE VALIDATION_RULE_ID IN ('"+validationRuleId+"') ";
		if(tableColumnsVb.getValRuleId().contains(",")){
			sql =sql+ " ORDER BY CASE VALIDATION_RULE_ID ";
			String[] orderArr = tableColumnsVb.getValRuleId().split(",");
			for(int i=0;i<orderArr.length;i++){
				int j=i+1;
				sql=sql+" WHEN '"+orderArr[i].replace("'", "").trim()+"' THEN "+j;
			}
			sql=sql+" END";
		}else{
			sql = sql+" ORDER BY VALIDATION_RULE_ID ";
		}
		
		return getJdbcTemplate().query(sql,  getMacroMapper());
	}
	public RowMapper getMacroMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				tableColumnsVb.setMacMap(rs.getString("MACRO_PARAMETER_LIST"));
				tableColumnsVb.setErrorCode(rs.getString("ERROR_CODE"));
				tableColumnsVb.setErrorCodeDesc(rs.getString("ERROR_DESCRIPTION"));
				tableColumnsVb.setErrorCodeOverride(rs.getString("ERROR_CODE_OVERRIDE"));
				tableColumnsVb.setRecordStatusMappingFlag(rs.getString("RECORD_STATUS_MAPPING_FLAG"));
				tableColumnsVb.setOverrideInvalidValue(rs.getString("OVERRIDE_INVALID_VALUE"));
				tableColumnsVb.setValRuleIdDesc(rs.getString("VALIDATION_RULE_DESCRIPTION"));
				return tableColumnsVb;
			}
		};
		return mapper;
	}
	public RowMapper getTableColumns(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				tableColumnsVb.setColumnList(rs.getString("COLUMN_NAME"));
				return tableColumnsVb;
			}
		};
		return mapper;
	}
	
	@SuppressWarnings("unchecked")
	public List<TableColumnsVb> findValidationRuleIdDesc(TableColumnsVb tableColumnsVb) throws DataAccessException {
		String validationRuleId="";
		if((tableColumnsVb.getValRuleId()!=null && tableColumnsVb.getValRuleId()!="")){
			validationRuleId= (tableColumnsVb.getValRuleId().replaceAll(",", "','"));
		}
		String sql = "SELECT VALIDATION_RULE_ID,VALIDATION_RULE_DESCRIPTION FROM VISION_DBP_RULES WHERE VALIDATION_RULE_ID IN ('"+validationRuleId+"') ";
			sql = sql+" ORDER BY VALIDATION_RULE_ID ";
		return getJdbcTemplate().query(sql,  getTableColumnsRuleIDDesc());
	}
	
	public RowMapper getTableColumnsRuleIDDesc(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TableColumnsVb tableColumnsVb = new TableColumnsVb();
				tableColumnsVb.setValRuleIdDesc(rs.getString("VALIDATION_RULE_DESCRIPTION"));
				return tableColumnsVb;
			}
		};
		return mapper;
	}
}
