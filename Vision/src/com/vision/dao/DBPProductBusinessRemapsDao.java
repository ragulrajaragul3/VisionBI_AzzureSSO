package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPProductBusinessRemapsVb;

public class DBPProductBusinessRemapsDao extends AbstractDao<DBPProductBusinessRemapsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductBusinessRemapsVb dbpProductBusinessRemapsErrorsVb = new DBPProductBusinessRemapsVb();
				dbpProductBusinessRemapsErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpProductBusinessRemapsErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpProductBusinessRemapsErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpProductBusinessRemapsErrorsVb.setErrorDescription(dbpProductBusinessRemapsErrorsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpProductBusinessRemapsErrorsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpProductBusinessRemapsErrorsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPProductBusinessRemapsVb dbpProductBusinessRemapsErrorsVb = new DBPProductBusinessRemapsVb();
				dbpProductBusinessRemapsErrorsVb.setGlProduct(rst.getString("GL_PRODUCT"));
				dbpProductBusinessRemapsErrorsVb.setBusinessGroup(rst.getString("BUSINESS_GROUP"));
				dbpProductBusinessRemapsErrorsVb.setStatus(rst.getString("STATUS"));
				dbpProductBusinessRemapsErrorsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpProductBusinessRemapsErrorsVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpProductBusinessRemapsErrorsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpProductBusinessRemapsErrorsVb.setErrorDescription(dbpProductBusinessRemapsErrorsVb.getErrorDescription().replaceAll("\"", ""));
				}
				if(rst.getString("ORIGINAL_VALUE")!=null)
					dbpProductBusinessRemapsErrorsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				if(rst.getString("DESCRIPTION")!=null)
					dbpProductBusinessRemapsErrorsVb.setOriginalValueDescription(rst.getString("DESCRIPTION"));
				return dbpProductBusinessRemapsErrorsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductBusinessRemapsVb dbpProductRemapsErrorsVb = new DBPProductBusinessRemapsVb();
				dbpProductRemapsErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpProductRemapsErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpProductRemapsErrorsVb.setErrorDescription(dbpProductRemapsErrorsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpProductRemapsErrorsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpProductRemapsErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpProdBusRemapsMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPProductBusinessRemapsVb dbpProductRemapsErrorsVb = new DBPProductBusinessRemapsVb();
				dbpProductRemapsErrorsVb.setGlProduct(rs.getString("GL_PRODUCT"));
				dbpProductRemapsErrorsVb.setBusinessGroup(rs.getString("BUSINESS_GROUP"));				
				dbpProductRemapsErrorsVb.setProduct(rs.getString("PRODUCT"));
				if(rs.getString("PROD_BUSMAP_STATUS")!=null){
					dbpProductRemapsErrorsVb.setStatus(rs.getString("PROD_BUSMAP_STATUS"));
				}else{
					dbpProductRemapsErrorsVb.setStatus("-1");
				}
				if(rs.getString("OUC_ATT_DESCRIPTION")!=null)
					dbpProductRemapsErrorsVb.setBusinessGroupDesc(rs.getString("OUC_ATT_DESCRIPTION"));
				if(rs.getString("PRODUCT_DESCRIPTION")!=null)
					dbpProductRemapsErrorsVb.setProductDesc(rs.getString("PRODUCT_DESCRIPTION"));
				if(rs.getString("GL_DESCRIPTION")!=null)
					dbpProductRemapsErrorsVb.setGlProductDesc(rs.getString("GL_DESCRIPTION"));
				return dbpProductRemapsErrorsVb;
			}
		};
		return mapper;
	}
	public List<DBPProductBusinessRemapsVb> getQueryPopupResults(DBPProductBusinessRemapsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS," +
			"COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM  PRODUCT_BUSINESS_REMAPS_ERRORS A ");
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
	public List<DBPProductBusinessRemapsVb> getQueryResults(DBPProductBusinessRemapsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("601-BGR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.GL_PRODUCT,A.BUSINESS_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_ATT_DESCRIPTION FROM OUC_ATTRIBUTES C WHERE C.OUC_Attribute=B.ORIGINAL_VALUE AND C.OUC_Attribute_level='13') AS DESCRIPTION, "
					+"A.PROD_BUSMAP_STATUS AS STATUS FROM PRODUCT_BUSINESS_REMAPS_ERRORS B "
					+"JOIN PRODUCT_BUSINESS_REMAPS A ON A.GL_PRODUCT=B.GL_PRODUCT AND A.BUSINESS_GROUP=B.BUSINESS_GROUP "
					+"WHERE B.ERROR_CODE ='601-BGR'");
		}
		else if ("718-GLP".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.GL_PRODUCT,A.BUSINESS_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, "
					+"(SELECT PRODUCT_SHORT_DESC FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS DESCRIPTION,A.PROD_BUSMAP_STATUS AS STATUS "
					+"FROM PRODUCT_BUSINESS_REMAPS_ERRORS B JOIN PRODUCT_BUSINESS_REMAPS A ON A.GL_PRODUCT=B.GL_PRODUCT AND A.BUSINESS_GROUP=B.BUSINESS_GROUP "
					+"WHERE B.ERROR_CODE ='718-GLP'");
		}
		else if ("718".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.GL_PRODUCT,A.BUSINESS_GROUP,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, "
					+"(SELECT PRODUCT_SHORT_DESC FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS DESCRIPTION,A.PROD_BUSMAP_STATUS AS STATUS "
					+"FROM PRODUCT_BUSINESS_REMAPS_ERRORS B JOIN PRODUCT_BUSINESS_REMAPS A ON A.GL_PRODUCT=B.GL_PRODUCT AND A.BUSINESS_GROUP=B.BUSINESS_GROUP "
					+"WHERE B.ERROR_CODE ='718'");
			
		}else{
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
			orderBy =" ORDER BY GL_PRODUCT,BUSINESS_GROUP ";			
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
		serviceName = "ProductBusinessRemaps";
		serviceDesc = "DBP Product Business Remaps";
		tableName = "PRODUCT_BUSINESS_REMAPS_ERRORS";
		childTableName = "PRODUCT_BUSINESS_REMAPS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPProductBusinessRemapsVb> getQueryResultsForErrors(DBPProductBusinessRemapsVb dObj){

		List<DBPProductBusinessRemapsVb> collTemp = null;
		String strQuery = new String("SELECT DISTINCT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION,B.PROD_BUSMAP_STATUS AS STATUS " 
			+"FROM PRODUCT_BUSINESS_REMAPS_ERRORS A,PRODUCT_BUSINESS_REMAPS B WHERE "+
			 " A.BUSINESS_GROUP=B.BUSINESS_GROUP AND A.GL_PRODUCT=B.GL_PRODUCT"+
		 	 " AND A.GL_PRODUCT = '"+dObj.getGlProduct()+"' AND A.BUSINESS_GROUP='"+dObj.getBusinessGroup()+"' ORDER BY A.ERROR_CODE");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpErrorMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}
	public List<DBPProductBusinessRemapsVb> getQueryResultsForProductBusinessRemaps(DBPProductBusinessRemapsVb dObj){

		List<DBPProductBusinessRemapsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,B.OUC_ATT_DESCRIPTION,D.PRODUCT_DESCRIPTION ,C.PRODUCT_DESCRIPTION AS GL_DESCRIPTION"+ 
			" FROM PRODUCT_BUSINESS_REMAPS A"+
			" LEFT JOIN OUC_ATTRIBUTES B ON B.OUC_ATTRIBUTE_LEVEL='13' AND A.BUSINESS_GROUP=B.OUC_ATTRIBUTE"+ 
			" LEFT JOIN PRODUCT_CODES C ON A.GL_PRODUCT=C.PRODUCT"+
			" LEFT JOIN PRODUCT_CODES D ON A.PRODUCT=D.PRODUCT"+
			" WHERE A.GL_PRODUCT='"+dObj.getGlProduct()+"' AND A.BUSINESS_GROUP='"+dObj.getBusinessGroup()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpProdBusRemapsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}	
}
