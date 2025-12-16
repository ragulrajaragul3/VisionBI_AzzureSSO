package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPHeadCountVb;

public class DBPHeadCountDao extends AbstractDao<DBPHeadCountVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPHeadCountVb dbpHeadCountVb = new DBPHeadCountVb();
				dbpHeadCountVb.setCountry(rs.getString("COUNTRY"));
				dbpHeadCountVb.setLeBook(rs.getString("LE_BOOK"));
				dbpHeadCountVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpHeadCountVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpHeadCountVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpHeadCountVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpHeadCountVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPHeadCountVb dbpHeadCountVb = new DBPHeadCountVb();
				dbpHeadCountVb.setSequenceHc(rst.getString("SEQUENCE_HC").trim());
				dbpHeadCountVb.setDataSource(rst.getString("DATA_SOURCE").trim());
				dbpHeadCountVb.setYear(rst.getString("YEAR"));
				dbpHeadCountVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpHeadCountVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpHeadCountVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpHeadCountVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpHeadCountVb.setCountry(rst.getString("COUNTRY"));
				dbpHeadCountVb.setLeBook(rst.getString("LE_BOOK"));
				return dbpHeadCountVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPHeadCountVb dbpHeadCountVb = new DBPHeadCountVb();
				dbpHeadCountVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpHeadCountVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpHeadCountVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpHeadCountVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpHeadCountVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpHeadCountMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPHeadCountVb headCountVb = new DBPHeadCountVb();
				headCountVb.setCountry(rst.getString("COUNTRY"));
				headCountVb.setLeBook(rst.getString("LE_BOOK"));
				headCountVb.setDataSource(rst.getString("DATA_SOURCE"));
				headCountVb.setSequenceHc(rst.getString("SEQUENCE_HC"));
				headCountVb.setYear(rst.getString("YEAR"));
				headCountVb.setHeadcountType(rst.getInt("HEADCOUNT_TYPE"));
				headCountVb.setJobCode(rst.getString("JOB_CODE"));
				headCountVb.setPositionGrade(rst.getString("POSITION_GRADE"));
				headCountVb.setNationality(rst.getString("NATIONALITY"));
				headCountVb.setVisionOuc(rst.getString("VISION_OUC"));
				headCountVb.setCount01(rst.getString("COUNT_01"));
				headCountVb.setCount02(rst.getString("COUNT_02"));
				headCountVb.setCount03(rst.getString("COUNT_03"));
				headCountVb.setCount04(rst.getString("COUNT_04"));
				headCountVb.setCount05(rst.getString("COUNT_05"));
				headCountVb.setCount06(rst.getString("COUNT_06"));
				headCountVb.setCount07(rst.getString("COUNT_07"));
				headCountVb.setCount08(rst.getString("COUNT_08"));
				headCountVb.setCount09(rst.getString("COUNT_09"));
				headCountVb.setCount10(rst.getString("COUNT_10"));
				headCountVb.setCount11(rst.getString("COUNT_11"));
				headCountVb.setCount12(rst.getString("COUNT_12"));
				headCountVb.setHeadcountStatus(rst.getInt("HEADCOUNT_STATUS"));
				headCountVb.setMrlLine(rst.getString("MRL_LINE"));
				headCountVb.setMrlLineDesc(rst.getString("MRL_DESCRIPTION"));
				headCountVb.setFrlLine(rst.getString("FRL_LINE"));
				headCountVb.setFrlLineDesc(rst.getString("FRL_DESCRIPTION"));
				headCountVb.setVisionOucDesc(rst.getString("OUC_DESCRIPTION"));
				return headCountVb;
			}
		};
		return mapper;
	}	
	public List<DBPHeadCountVb> getQueryPopupResults(DBPHeadCountVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.COUNTRY,A.LE_BOOK,A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
				" COUNT(A.ERROR_CODE)  AS ERROR_COUNT FROM  HEADCOUNT_ERRORS A ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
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
				params.addElement(dObj.getDbpStatus());
				CommonUtils.addToQuery("UPPER(A.DBP_STATUS) = ?", strBufApprove);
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
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE,A.COUNTRY,A.LE_BOOK ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY  COUNTRY,LE_BOOK,ERROR_CODE,DBP_STATUS";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPHeadCountVb> getQueryResults(DBPHeadCountVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if("617".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_HC  AS SEQUENCE_HC,A.DATA_SOURCE  AS DATA_SOURCE,A.YEAR,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE  C.VISION_OUC=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.HEADCOUNT_STATUS AS STATUS "
					+"FROM HEADCOUNT_ERRORS B JOIN HEADCOUNT A ON A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.DATA_SOURCE=B.DATA_SOURCE AND A.YEAR=B.YEAR "
					+"WHERE B.ERROR_CODE ='617'");
		}
		else if ("008-HCT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_HC AS SEQUENCE_HC,A.DATA_SOURCE  AS DATA_SOURCE,A.YEAR,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM  NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=37) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.HEADCOUNT_STATUS AS STATUS "
					+"FROM HEADCOUNT_ERRORS B JOIN HEADCOUNT A ON A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.DATA_SOURCE=B.DATA_SOURCE AND A.YEAR=B.YEAR "
					+"WHERE B.ERROR_CODE ='008-HCT'");
		}
		else if ("008-HJG".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_HC AS SEQUENCE_HC,A.DATA_SOURCE  AS DATA_SOURCE,A.YEAR,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM  NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=38) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.HEADCOUNT_STATUS AS STATUS "
					+"FROM HEADCOUNT_ERRORS B JOIN HEADCOUNT A ON A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.DATA_SOURCE=B.DATA_SOURCE AND A.YEAR=B.YEAR "
					+"WHERE B.ERROR_CODE ='008-HJG'");
		}
		else if ("005-PGR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_HC  AS SEQUENCE_HC,A.DATA_SOURCE  AS DATA_SOURCE,A.YEAR,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, "
					+"(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE C.ALPHA_SUB_TAB=B.ORIGINAL_VALUE  AND C.ALPHA_TAB=18) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.HEADCOUNT_STATUS AS STATUS "
					+"FROM HEADCOUNT_ERRORS B JOIN HEADCOUNT A ON A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.DATA_SOURCE=B.DATA_SOURCE AND A.YEAR=B.YEAR "
					+"WHERE B.ERROR_CODE ='005-PGR'");
		}
		else if ("254".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_HC  AS SEQUENCE_HC,A.DATA_SOURCE  AS DATA_SOURCE,A.YEAR,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT JOB_CODE_DESCRIPTION FROM JOB_CODES C WHERE C.JOB_CODE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.HEADCOUNT_STATUS AS STATUS "
					+"FROM HEADCOUNT_ERRORS B JOIN HEADCOUNT A ON A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.DATA_SOURCE=B.DATA_SOURCE AND A.YEAR=B.YEAR "
					+"WHERE B.ERROR_CODE ='254'");
		}
		else if ("008-HCS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SEQUENCE_HC AS SEQUENCE_HC,A.DATA_SOURCE  AS DATA_SOURCE,A.YEAR,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT NUM_SUBTAB_DESCRIPTION FROM  NUM_SUB_TAB C WHERE C.NUM_SUB_TAB=B.ORIGINAL_VALUE AND C.NUM_TAB=1) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.HEADCOUNT_STATUS AS STATUS "
					+"FROM HEADCOUNT_ERRORS B JOIN HEADCOUNT A ON A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.DATA_SOURCE=B.DATA_SOURCE AND A.YEAR=B.YEAR "
					+"WHERE B.ERROR_CODE ='008-HCS'");
			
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
			if (ValidationUtil.isValid(dObj.getOriginalValue())){
				strBufApprove.append(" AND B.ORIGINAL_VALUE ='"+dObj.getOriginalValue()+"'");
			}			
			orderBy =" ORDER BY SEQUENCE_HC ,DATA_SOURCE ,YEAR ";			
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
		serviceName = "HeadCount";
		serviceDesc = "DBP HeadCount";
		tableName = "HEADCOUNT_ERRORS";
		childTableName = "HEADCOUNT_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPHeadCountVb> getQueryResultsForErrors(DBPHeadCountVb dObj){

		List<DBPHeadCountVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION,B.HEADCOUNT_STATUS AS STATUS  FROM HEADCOUNT_ERRORS A,HEADCOUNT B"+
		" WHERE A.DATA_SOURCE = B.DATA_SOURCE AND A.YEAR=B.YEAR AND A.SEQUENCE_HC=B.SEQUENCE_HC AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK =B.LE_BOOK"+
		" AND A.DATA_SOURCE = '"+dObj.getDataSource()+"' AND A.YEAR='"+dObj.getYear()+"' AND " +
		"A.SEQUENCE_HC='"+dObj.getSequenceHc()+"' AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK ='"+dObj.getLeBook()+"'");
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
	public List<DBPHeadCountVb> getQueryResultsForHeadCount(DBPHeadCountVb dObj){

		List<DBPHeadCountVb> collTemp = null;
		String strQuery = new String("SELECT T1.COUNTRY, T1.LE_BOOK, T1.DATA_SOURCE, T1.SEQUENCE_HC, T1.YEAR, T1.HEADCOUNT_TYPE,"+ 
			" T1.JOB_CODE,  T1.POSITION_GRADE, T1.NATIONALITY, T1.VISION_OUC,(SELECT OUC_DESCRIPTION FROM OUC_CODES T6 WHERE  T6.VISION_OUC=T1.VISION_OUC) OUC_DESCRIPTION,"+ 
			" RTRIM(LTRIM(format(T1.COUNT_01,'N2'))) COUNT_01,RTRIM(LTRIM(format(T1.COUNT_02,'N2'))) COUNT_02,RTRIM(LTRIM(format(T1.COUNT_03,'N2'))) COUNT_03, "+
			" RTRIM(LTRIM(format(T1.COUNT_04,'N2'))) COUNT_04,RTRIM(LTRIM(format(T1.COUNT_04,'N2'))) COUNT_05,RTRIM(LTRIM(format(T1.COUNT_06,'N2'))) COUNT_06, "+
			" RTRIM(LTRIM(format(T1.COUNT_07,'N2'))) COUNT_07,RTRIM(LTRIM(format(T1.COUNT_08,'N2'))) COUNT_08,RTRIM(LTRIM(format(T1.COUNT_09,'N2'))) COUNT_09, "+
			" RTRIM(LTRIM(format(T1.COUNT_10,'N2'))) COUNT_10, RTRIM(LTRIM(format(T1.COUNT_11,'N2'))) COUNT_11,RTRIM(LTRIM(format(T1.COUNT_12,'N2'))) COUNT_12,"+
			" T3.MRL_LINE MRL_LINE, (SELECT MRL_DESCRIPTION FROM MRL_LINES T5 WHERE T5.MRL_LINE= T3.MRL_LINE) MRL_DESCRIPTION,T3.FRL_LINE FRL_LINE, (SELECT FRL_DESCRIPTION FROM FRL_LINES T4"+ 
			" WHERE T4.FRL_LINE= T3.FRL_LINE) FRL_DESCRIPTION, T1.HEADCOUNT_STATUS FROM (SELECT P1.*, P2.JOB_GROUP FROM HEADCOUNT P1 LEFT OUTER JOIN JOB_CODES P2 ON  "+
			" P1.JOB_CODE = P2.JOB_CODE) T1 LEFT OUTER JOIN HEADCOUNT_MAPPINGS T3 ON T1.HEADCOUNT_TYPE = T3.HEADCOUNT_TYPE AND T1.JOB_GROUP = T3.JOB_GROUP WHERE"+
		    " T1.COUNTRY = '"+dObj.getCountry()+"' AND T1.LE_BOOK = '"+dObj.getLeBook()+"' AND T1.DATA_SOURCE = '"+dObj.getDataSource()+"' AND "+
		    " T1.SEQUENCE_HC = "+dObj.getSequenceHc()+" AND T1.YEAR = '"+dObj.getYear()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpHeadCountMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForHeadCount Exception :   ");
			return null;
		}
	}	
}
