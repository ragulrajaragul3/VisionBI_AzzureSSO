package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPProductRemapsVb;

public class DBPProductRemapsDao extends AbstractDao<DBPProductRemapsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductRemapsVb dbpProductRemapsErrorsVb = new DBPProductRemapsVb();
				dbpProductRemapsErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpProductRemapsErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpProductRemapsErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPProductRemapsVb dbpProductRemapsErrorsVb = new DBPProductRemapsVb();
				dbpProductRemapsErrorsVb.setGlProduct(rst.getString("GL_PRODUCT"));
				dbpProductRemapsErrorsVb.setOucProduct(rst.getString("OUC_PRODUCT"));
				dbpProductRemapsErrorsVb.setStatus(rst.getInt("STATUS"));
				dbpProductRemapsErrorsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpProductRemapsErrorsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpProductRemapsErrorsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductRemapsVb dbpProductRemapsErrorsVb = new DBPProductRemapsVb();
				dbpProductRemapsErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpProductRemapsErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpProductRemapsErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpProdRemapsMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductRemapsVb dbpProductRemapsErrorsVb = new DBPProductRemapsVb();
				dbpProductRemapsErrorsVb.setGlProduct(rs.getString("GL_PRODUCT"));
				dbpProductRemapsErrorsVb.setOucProduct(rs.getString("OUC_PRODUCT"));				
				dbpProductRemapsErrorsVb.setProduct(rs.getString("PRODUCT"));
				dbpProductRemapsErrorsVb.setStatus(rs.getInt("PROD_REMAP_STATUS"));
				dbpProductRemapsErrorsVb.setGlDesc(rs.getString("GL_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setBusinessGroupDesc(rs.getString("OUC_DESCRIPTION"));
				dbpProductRemapsErrorsVb.setProductDesc(rs.getString("PRODUCT_DESCRIPTION"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}	
	public List<DBPProductRemapsVb> getQueryPopupResults(DBPProductRemapsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS," +
		" COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM PRODUCT_REMAPS_ERRORS A ");
		try{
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
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(A.DBP_STATUS) = ?", strBufApprove);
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
		String orderBy = " ORDER BY ERROR_CODE,DBP_STATUS";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPProductRemapsVb> getQueryResults(DBPProductRemapsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("718".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.GL_PRODUCT,A.OUC_PRODUCT,A.PROD_REMAP_STATUS AS STATUS,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS DESCRIPTION "
					+"FROM PRODUCT_REMAPS_ERRORS B JOIN PRODUCT_REMAPS A ON A.GL_PRODUCT=B.GL_PRODUCT AND A.OUC_PRODUCT=B.OUC_PRODUCT "
					+"WHERE B.ERROR_CODE ='718'");
		}
		else if ("718-GLP".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.GL_PRODUCT,A.OUC_PRODUCT,A.PROD_REMAP_STATUS AS STATUS,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS DESCRIPTION "
					+"FROM PRODUCT_REMAPS_ERRORS B JOIN PRODUCT_REMAPS A ON A.GL_PRODUCT=B.GL_PRODUCT AND A.OUC_PRODUCT=B.OUC_PRODUCT "
					+"WHERE B.ERROR_CODE ='718-GLP'");

		}
		else if ("718-OUP".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.GL_PRODUCT,A.OUC_PRODUCT,A.PROD_REMAP_STATUS AS STATUS,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS DESCRIPTION "
					+"FROM PRODUCT_REMAPS_ERRORS B JOIN PRODUCT_REMAPS A ON A.GL_PRODUCT=B.GL_PRODUCT AND A.OUC_PRODUCT=B.OUC_PRODUCT "
					+"WHERE B.ERROR_CODE ='718-OUP'");
		}
		else{
			return null;
		}
		try
		{
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}			
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalValue()+"%'");
			}
			orderBy =" ORDER BY GL_PRODUCT,OUC_PRODUCT ";			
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
		serviceName = "ProductRemaps";
		serviceDesc = "DBP Product Remaps";
		tableName = "PRODUCT_REMAPS_ERRORS";
		childTableName = "PRODUCT_REMAPS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPProductRemapsVb> getQueryResultsForErrors(DBPProductRemapsVb dObj){

		List<DBPProductRemapsVb> collTemp = null;
		String strQuery = new String("SELECT DISTINCT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION FROM PRODUCT_REMAPS_ERRORS A,PRODUCT_REMAPS B"+ 
		" WHERE B.OUC_PRODUCT=A.OUC_PRODUCT AND B.GL_PRODUCT=A.GL_PRODUCT AND A.GL_PRODUCT = '"+dObj.getGlProduct()+"' " +
		"AND A.OUC_PRODUCT='"+dObj.getOucProduct()+"' ORDER BY A.ERROR_CODE");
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
	public List<DBPProductRemapsVb> getQueryResultsForProductRemaps(DBPProductRemapsVb dObj){

		List<DBPProductRemapsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,"
			+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=A.GL_PRODUCT) AS GL_DESCRIPTION, "
			+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=A.OUC_PRODUCT) AS OUC_DESCRIPTION,"
			+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=A.PRODUCT) PRODUCT_DESCRIPTION  FROM PRODUCT_REMAPS A "
			+"WHERE A.GL_PRODUCT='"+dObj.getGlProduct()+"' AND A.OUC_PRODUCT='"+dObj.getOucProduct()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpProdRemapsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForProductRemaps Exception :   ");
			return null;
		}
	}	
}
