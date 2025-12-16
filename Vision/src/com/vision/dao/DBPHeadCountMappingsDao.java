package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPHeadCountMappingsVb;

public class DBPHeadCountMappingsDao extends AbstractDao<DBPHeadCountMappingsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPHeadCountMappingsVb dbpHeadCountMappingsVb = new DBPHeadCountMappingsVb();
				dbpHeadCountMappingsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpHeadCountMappingsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpHeadCountMappingsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpHeadCountMappingsVb.setErrorDescription(dbpHeadCountMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpHeadCountMappingsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpHeadCountMappingsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPHeadCountMappingsVb dbpHeadCountMappingsVb = new DBPHeadCountMappingsVb();
				dbpHeadCountMappingsVb.setHeadCountType(rst.getInt("HEADCOUNT_TYPE"));
				dbpHeadCountMappingsVb.setJobGroup(rst.getInt("JOB_GROUP"));
				dbpHeadCountMappingsVb.setHeadcountMappingsStatus(rst.getInt("STATUS"));
				dbpHeadCountMappingsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpHeadCountMappingsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				if(rst.getString("ORG_DESCRIPTION")!=null)
					dbpHeadCountMappingsVb.setOriginalValueDescription(rst.getString("ORG_DESCRIPTION"));				
				dbpHeadCountMappingsVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpHeadCountMappingsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpHeadCountMappingsVb.setErrorDescription(dbpHeadCountMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				return dbpHeadCountMappingsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPHeadCountMappingsVb dbpHeadCountMappingsVb = new DBPHeadCountMappingsVb();
				dbpHeadCountMappingsVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpHeadCountMappingsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpHeadCountMappingsVb.setErrorDescription(dbpHeadCountMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpHeadCountMappingsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpHeadCountMappingsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpHeadCountMappingsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpHeadCountMapMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPHeadCountMappingsVb headCountMappingsVb = new DBPHeadCountMappingsVb();
				headCountMappingsVb.setHeadCountType(rs.getInt("HEADCOUNT_TYPE"));
				headCountMappingsVb.setJobGroup(rs.getInt("JOB_GROUP"));
				headCountMappingsVb.setMrlLine(rs.getString("MRL_LINE"));
				headCountMappingsVb.setFrlLine(rs.getString("FRL_LINE"));
				headCountMappingsVb.setHeadcountMappingsStatus(rs.getInt("HEADCOUNT_MAPPINGS_STATUS"));
				if(rs.getString("MRL_DESCRIPTION")!=null)
					headCountMappingsVb.setMrlLineDesc(rs.getString("MRL_DESCRIPTION"));
				if(rs.getString("FRL_DESCRIPTION")!=null)
					headCountMappingsVb.setFrlLineDesc(rs.getString("FRL_DESCRIPTION"));
				return headCountMappingsVb;
			}
		};
		return mapper;
	}	
	public List<DBPHeadCountMappingsVb> getQueryPopupResults(DBPHeadCountMappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
				" COUNT(A.ERROR_CODE)  AS ERROR_COUNT FROM  HEADCOUNT_MAPPINGS_ERRORS A ");
		try
		{
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ERROR_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				params.addElement("%" + dObj.getOriginalValue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ORIGINAL_VALUE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement("%" + dObj.getDbpStatus().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.DBP_STATUS) like ?", strBufApprove);
			}			
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY ERROR_CODE,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPHeadCountMappingsVb> getQueryResults(DBPHeadCountMappingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("008-HCT".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.HEADCOUNT_TYPE  AS HEADCOUNT_TYPE,A.JOB_GROUP AS JOB_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE convert(varchar,C.NUM_SUB_TAB) =B.ORIGINAL_VALUE AND C.NUM_TAB=37) AS ORG_DESCRIPTION,A.HEADCOUNT_MAPPINGS_STATUS AS STATUS "
					+"FROM HEADCOUNT_MAPPINGS_ERRORS B JOIN HEADCOUNT_MAPPINGS A ON A.HEADCOUNT_TYPE=B.HEADCOUNT_TYPE AND A.JOB_GROUP=B.JOB_GROUP "
					+"WHERE B.ERROR_CODE ='008-HCT'");
		}else if ("008-HJG".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.HEADCOUNT_TYPE  AS HEADCOUNT_TYPE,A.JOB_GROUP AS JOB_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE convert(varchar,C.NUM_SUB_TAB) =B.ORIGINAL_VALUE AND C.NUM_TAB=38) AS ORG_DESCRIPTION,A.HEADCOUNT_MAPPINGS_STATUS AS STATUS "
					+"FROM HEADCOUNT_MAPPINGS_ERRORS B JOIN HEADCOUNT_MAPPINGS A ON A.HEADCOUNT_TYPE=B.HEADCOUNT_TYPE AND A.JOB_GROUP=B.JOB_GROUP "
					+"WHERE B.ERROR_CODE ='008-HJG'");
			
		}else if ("273".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.HEADCOUNT_TYPE  AS HEADCOUNT_TYPE,A.JOB_GROUP AS JOB_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT MRL_DESCRIPTION FROM MRL_LINES C WHERE C.MRL_LINE = B.ORIGINAL_VALUE ) AS ORG_DESCRIPTION,A.HEADCOUNT_MAPPINGS_STATUS AS STATUS "
					+"FROM HEADCOUNT_MAPPINGS_ERRORS B JOIN HEADCOUNT_MAPPINGS A ON A.HEADCOUNT_TYPE=B.HEADCOUNT_TYPE AND A.JOB_GROUP=B.JOB_GROUP "
					+"WHERE B.ERROR_CODE ='273'");
		}else if ("274".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.HEADCOUNT_TYPE  AS HEADCOUNT_TYPE,A.JOB_GROUP AS JOB_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE = B.ORIGINAL_VALUE ) AS ORG_DESCRIPTION,A.HEADCOUNT_MAPPINGS_STATUS AS STATUS "
					+"FROM HEADCOUNT_MAPPINGS_ERRORS B JOIN HEADCOUNT_MAPPINGS A ON A.HEADCOUNT_TYPE=B.HEADCOUNT_TYPE AND A.JOB_GROUP=B.JOB_GROUP "
					+"WHERE B.ERROR_CODE ='274'");
		}else if ("008-HCS".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.HEADCOUNT_TYPE  AS HEADCOUNT_TYPE,A.JOB_GROUP AS JOB_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE  convert(varchar,C.NUM_SUB_TAB) =B.ORIGINAL_VALUE AND C.NUM_TAB=1) AS ORG_DESCRIPTION,A.HEADCOUNT_MAPPINGS_STATUS AS STATUS "
					+"FROM HEADCOUNT_MAPPINGS_ERRORS B JOIN HEADCOUNT_MAPPINGS A ON A.HEADCOUNT_TYPE=B.HEADCOUNT_TYPE AND A.JOB_GROUP=B.JOB_GROUP "
					+"WHERE B.ERROR_CODE ='008-HCS'");
		}else{
			return null;
		}
		try
		{
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}
			if (ValidationUtil.isValid(dObj.getOriginalValue())){
				strBufApprove.append(" AND B.ORIGINAL_VALUE ='"+dObj.getOriginalValue()+"'");
			}			
			orderBy =" ORDER BY HEADCOUNT_TYPE ,JOB_GROUP ";			
			return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params);
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "HeadCountMappings";
		serviceDesc = "DBP HeadCount Mappings";
		tableName = "HEADCOUNT_MAPPINGS_ERRORS";
		childTableName = "HEADCOUNT_MAPPINGS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPHeadCountMappingsVb> getQueryResultsForErrors(DBPHeadCountMappingsVb dObj){

		List<DBPHeadCountMappingsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=A.ERROR_CODE) AS error_description,B.HEADCOUNT_MAPPINGS_STATUS AS STATUS  FROM HEADCOUNT_MAPPINGS_ERRORS A,HEADCOUNT_MAPPINGS B "+
		" WHERE A.HEADCOUNT_TYPE = B.HEADCOUNT_TYPE AND A.JOB_GROUP=B.JOB_GROUP"+
		" AND A.HEADCOUNT_TYPE = "+dObj.getHeadCountType()+" AND A.JOB_GROUP = "+dObj.getJobGroup()+"");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpErrorMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForErrors Exception :   ");
			return null;
		}
	}
	public List<DBPHeadCountMappingsVb> getQueryResultsForHeadCountMap(DBPHeadCountMappingsVb dObj){

		List<DBPHeadCountMappingsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE = A.FRL_LINE ) AS FRL_DESCRIPTION," +
		"(SELECT MRL_DESCRIPTION FROM MRL_LINES C WHERE C.MRL_LINE = A.MRL_LINE ) AS MRL_DESCRIPTION FROM HEADCOUNT_MAPPINGS A WHERE "+
		" A.HEADCOUNT_TYPE = "+dObj.getHeadCountType()+" AND A.JOB_GROUP = "+dObj.getJobGroup()+ "");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpHeadCountMapMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForHeadCountMap Exception :   ");
			return null;
		}
	}	
}
