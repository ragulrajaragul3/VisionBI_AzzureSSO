package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPTransactionCodeMappingsVb;

public class DBPTransactionCodeMappingsDao extends AbstractDao<DBPTransactionCodeMappingsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPTransactionCodeMappingsVb dbpTransactionCodeMappingsVb = new DBPTransactionCodeMappingsVb();
				dbpTransactionCodeMappingsVb.setCountry(rs.getString("COUNTRY"));
				dbpTransactionCodeMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpTransactionCodeMappingsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpTransactionCodeMappingsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpTransactionCodeMappingsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpTransactionCodeMappingsVb.setErrorDescription(dbpTransactionCodeMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpTransactionCodeMappingsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpTransactionCodeMappingsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPTransactionCodeMappingsVb dbpTransactionCodeMappingsVb = new DBPTransactionCodeMappingsVb();
				dbpTransactionCodeMappingsVb.setTransactionCodeGroup(rst.getString("TRANSACTION_CODE_GROUP"));
				dbpTransactionCodeMappingsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpTransactionCodeMappingsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpTransactionCodeMappingsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpTransactionCodeMappingsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpTransactionCodeMappingsVb.setCountry(rst.getString("COUNTRY"));
				dbpTransactionCodeMappingsVb.setLeBook(rst.getString("LE_BOOK"));
				dbpTransactionCodeMappingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				return dbpTransactionCodeMappingsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPTransactionCodeMappingsVb dbpTransactionCodeMappingsVb = new DBPTransactionCodeMappingsVb();
				dbpTransactionCodeMappingsVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpTransactionCodeMappingsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpTransactionCodeMappingsVb.setErrorDescription(dbpTransactionCodeMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpTransactionCodeMappingsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpTransactionCodeMappingsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpTransactionCodeMappingsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpTransactionCodeMappingsMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPTransactionCodeMappingsVb dbpTransactionCodeMappingsVb = new DBPTransactionCodeMappingsVb();
				dbpTransactionCodeMappingsVb.setCountry(rs.getString("COUNTRY"));
				dbpTransactionCodeMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpTransactionCodeMappingsVb.setTransactionCodeGroup(rs.getString("TRANSACTION_CODE_GROUP"));
				dbpTransactionCodeMappingsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				if(rs.getString("TAX_ALLOWABLE")!=null)
					dbpTransactionCodeMappingsVb.setTaxAllowable(rs.getString("TAX_ALLOWABLE"));
				if(rs.getString("MRL_LINE_DR")!=null)
					dbpTransactionCodeMappingsVb.setMrlLineDr(rs.getString("MRL_LINE_DR"));
				if(rs.getString("MRL_LINE_CR")!=null)
					dbpTransactionCodeMappingsVb.setMrlLineCr(rs.getString("MRL_LINE_CR"));
				if(rs.getString("PRODUCT")!=null)
					dbpTransactionCodeMappingsVb.setProduct(rs.getString("PRODUCT"));
				if(rs.getString("PROCESS_OUC")!=null)
				dbpTransactionCodeMappingsVb.setProcessOuc(rs.getString("PROCESS_OUC"));
				if(rs.getString("OUC_OVERRIDE")!=null)
					dbpTransactionCodeMappingsVb.setOucOverride(rs.getString("OUC_OVERRIDE"));
				dbpTransactionCodeMappingsVb.setTransCodeMappingsStatus(rs.getInt("TRANS_CODE_MAPPINGS_STATUS"));
				if(rs.getString("TRANSACTION_CODE_GROUP_DESC")!=null)
					dbpTransactionCodeMappingsVb.setTransactionCodeGroupDesc(rs.getString("TRANSACTION_CODE_GROUP_DESC"));
				if(rs.getString("GL_ENRICH_ID_DESC")!=null)
					dbpTransactionCodeMappingsVb.setGlEnrichIdDesc(rs.getString("GL_ENRICH_ID_DESC"));
				if(rs.getString("MRL_LINE_DR_DESC")!=null)
					dbpTransactionCodeMappingsVb.setMrlLineDrDesc(rs.getString("MRL_LINE_DR_DESC"));
				if(rs.getString("MRL_LINE_CR_DESC")!=null)
					dbpTransactionCodeMappingsVb.setMrlLineCrDesc(rs.getString("MRL_LINE_CR_DESC"));
				if(rs.getString("PRODUCT_DESC")!=null)
					dbpTransactionCodeMappingsVb.setProductDesc(rs.getString("PRODUCT_DESC"));
				if(rs.getString("PROCESS_OUC_DESC")!=null)
					dbpTransactionCodeMappingsVb.setProcessOucDesc(rs.getString("PROCESS_OUC_DESC"));
				if(rs.getString("OUC_OVERRIDE_DESC")!=null)
					dbpTransactionCodeMappingsVb.setOucOverrideDesc(rs.getString("OUC_OVERRIDE_DESC"));
				return dbpTransactionCodeMappingsVb;
			}
		};
		return mapper;
	}	
	public List<DBPTransactionCodeMappingsVb> getQueryPopupResults(DBPTransactionCodeMappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.COUNTRY,A.LE_BOOK,A.ERROR_CODE,B.ERROR_DESCRIPTION,A.DBP_STATUS,"+
			" COUNT(A.ERROR_CODE)  AS ERROR_COUNT" +
			" FROM  TRANSACTION_CODE_MAP_ERRORS A,ERROR_CODES B"+
			" WHERE (A.ERROR_CODE = B.ERROR_CODE) ");		
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("A.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("A.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getErrorCode()))
			{
				params.addElement("%" + dObj.getErrorCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ERROR_CODE) like ?", strBufApprove);
			}

			if (ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equalsIgnoreCase(dObj.getDbpStatus()))
			{
				params.addElement( dObj.getDbpStatus() );
				CommonUtils.addToQuery("A.DBP_STATUS = ?", strBufApprove);
			}			
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				params.addElement("%" + dObj.getOriginalValue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ORIGINAL_VALUE) like ?", strBufApprove);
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
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE,A.COUNTRY,A.LE_BOOK,B.ERROR_DESCRIPTION ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY COUNTRY,LE_BOOK,ERROR_CODE,ERROR_DESCRIPTION,DBP_STATUS";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPTransactionCodeMappingsVb> getQueryResults(DBPTransactionCodeMappingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
	 	if("002".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME,B.ERROR_CODE, " +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.LEB_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN LE_BOOK C ON B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK "+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='002'");
		}
		else if("352".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP, ''  AS NAME, B.ERROR_CODE, " +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.TRANS_CODE_GROUP_DESC AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS, "+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN TRANSACTION_CODE_GROUPS C ON B.ORIGINAL_VALUE=C.TRANSACTION_CODE_GROUP AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK "+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='352'");
		}
		else if("252".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE, " +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.GL_ENRICH_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN GL_ENRICH_IDS C ON B.ORIGINAL_VALUE=C.GL_ENRICH_ID"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='252'");
		}
		else if("280".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP, ''  AS NAME, B.ERROR_CODE, " +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.MRL_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN MRL_LINES C ON B.ORIGINAL_VALUE=C.MRL_LINE"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='280'");
		}
		else if("282".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE, " +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.MRL_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN MRL_LINES C ON B.ORIGINAL_VALUE=C.MRL_LINE"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='282'");
		}
		else if("718".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE," +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.PRODUCT_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN PRODUCT_CODES C ON B.ORIGINAL_VALUE=C.PRODUCT"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='718'");
		}
		else if("617-POU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE, " +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.OUC_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN OUC_CODES C ON B.ORIGINAL_VALUE=C.VISION_OUC"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='617-POU'");
		}
		else if("617-OVR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE," +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.OUC_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN OUC_CODES C ON B.ORIGINAL_VALUE=C.VISION_OUC"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ALPHA_SUB_TAB D ON B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB=212"+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='617-OVR'");
		}
		else if("617-OLC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE," +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.OUC_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN OUC_CODES C ON B.ORIGINAL_VALUE=C.VISION_OUC"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='617-OLC'");
		}
		else if("617-OPC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.TRANSACTION_CODE_GROUP  AS TRANSACTION_CODE_GROUP,''  AS NAME, B.ERROR_CODE," +
				" E.ERROR_DESCRIPTION, B.DBP_STATUS, B.ORIGINAL_VALUE, C.OUC_DESCRIPTION AS ORG_DESCRIPTION, B.COUNTRY, B.LE_BOOK, A.TRANS_CODE_MAPPINGS_STATUS AS STATUS,"+
				" A.GL_ENRICH_ID FROM TRANSACTION_CODE_MAP_ERRORS B"+ 
				" LEFT JOIN OUC_CODES C ON B.ORIGINAL_VALUE=C.VISION_OUC"+
				" JOIN TRANSACTION_CODE_MAPPINGS A ON B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.TRANSACTION_CODE_GROUP=A.TRANSACTION_CODE_GROUP AND A.GL_ENRICH_ID = B.GL_ENRICH_ID "+
				" JOIN ERROR_CODES E ON B.ERROR_CODE=E.ERROR_CODE"+
				" AND B.ERROR_CODE ='617-OPC'");
			
		}else{
			return null;
		}
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry())){
				strBufApprove.append(" AND B.COUNTRY ='"+dObj.getCountry()+"'");
			}
			if (ValidationUtil.isValid(dObj.getLeBook())){
				strBufApprove.append(" AND B.LE_BOOK ='"+dObj.getLeBook()+"'");
			}
			if(ValidationUtil.isValid(dObj.getDbpStatus()) && !"-1".equals(dObj.getDbpStatus())){
				strBufApprove.append(" AND B.DBP_STATUS ='"+dObj.getDbpStatus()+"'");
			}			
			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalValue()+"%'");
			}
			orderBy = " ORDER BY TRANSACTION_CODE_GROUP, GL_ENRICH_ID ";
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
		serviceName = "TransactionCodeMappings";
		serviceDesc = "DBP Transaction Code Mappings";
		tableName = "TRANSACTION_CODE_MAPPINGS_ERRORS";
		childTableName = "TRANSACTION_CODE_MAPPINGS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPTransactionCodeMappingsVb> getQueryResultsForErrors(DBPTransactionCodeMappingsVb dObj){

		List<DBPTransactionCodeMappingsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,C.ERROR_DESCRIPTION,B.TRANS_CODE_MAPPINGS_STATUS AS STATUS  FROM TRANSACTION_CODE_MAP_ERRORS A,TRANSACTION_CODE_MAPPINGS B,ERROR_CODES C"+
		" WHERE A.COUNTRY = B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND A.TRANSACTION_CODE_GROUP =B.TRANSACTION_CODE_GROUP "+
		" AND A.ERROR_CODE=C.ERROR_CODE AND A.GL_ENRICH_ID = B.GL_ENRICH_ID"+
		" AND A.TRANSACTION_CODE_GROUP = '"+dObj.getTransactionCodeGroup()+"' AND A.COUNTRY = '"+dObj.getCountry()+"' " +
		" AND A.LE_BOOK ='"+dObj.getLeBook()+"' AND A.GL_ENRICH_ID = '"+dObj.getGlEnrichId()+"' order by A.ERROR_CODE");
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
	public List<DBPTransactionCodeMappingsVb> getQueryResultsForTransCodeMap(DBPTransactionCodeMappingsVb dObj){

		List<DBPTransactionCodeMappingsVb> collTemp = null;
		String strQuery = new String("SELECT T1.*,T2.TRANS_CODE_GROUP_DESC AS TRANSACTION_CODE_GROUP_DESC,"+
				" T3.GL_ENRICH_DESCRIPTION AS GL_ENRICH_ID_DESC,T4.MRL_DESCRIPTION AS MRL_LINE_DR_DESC,"+
				" T5.MRL_DESCRIPTION AS MRL_LINE_CR_DESC,T6.PRODUCT_DESCRIPTION AS PRODUCT_DESC,"+
				" T7.OUC_DESCRIPTION AS PROCESS_OUC_DESC,T8.OUC_DESCRIPTION AS OUC_OVERRIDE_DESC "+
				" FROM TRANSACTION_CODE_MAPPINGS T1 LEFT OUTER JOIN  "+
				" TRANSACTION_CODE_GROUPS T2 ON T1.TRANSACTION_CODE_GROUP =T2.TRANSACTION_CODE_GROUP"+
				" AND T1.COUNTRY=T2.COUNTRY AND T1.LE_BOOK =T2.LE_BOOK LEFT OUTER JOIN GL_ENRICH_IDS T3 ON T1.GL_ENRICH_ID =T3.GL_ENRICH_ID"+ 
				" LEFT OUTER JOIN MRL_LINES T4 ON T1.MRL_LINE_DR =T4.MRL_LINE LEFT OUTER JOIN "+
				" MRL_LINES T5 ON T1.MRL_LINE_CR =T5.MRL_LINE LEFT OUTER JOIN PRODUCT_CODES T6 ON T1.PRODUCT =T6.PRODUCT"+
				" LEFT OUTER JOIN OUC_CODES T7 ON T1.PROCESS_OUC =T7.VISION_OUC LEFT OUTER JOIN OUC_CODES T8 ON T1.OUC_OVERRIDE =T8.VISION_OUC"+
				" WHERE"+
				" T1.COUNTRY = '"+dObj.getCountry()+"' AND"+    
				" T1.LE_BOOK = '"+dObj.getLeBook()+"' AND"+    
				" T1.TRANSACTION_CODE_GROUP = '"+dObj.getTransactionCodeGroup()+"' AND T1.GL_ENRICH_ID = '"+dObj.getGlEnrichId()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpTransactionCodeMappingsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForTransCodeMap Exception :   ");
			return null;
		}
	}	
}
