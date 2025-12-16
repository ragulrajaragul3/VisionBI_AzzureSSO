package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPMergeTableVb;

public class DBPMergeTableErrorsDao extends AbstractDao<DBPMergeTableVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPMergeTableVb dbpMergeTableErrorsVb = new DBPMergeTableVb();
				dbpMergeTableErrorsVb.setCountry(rs.getString("COUNTRY"));
				dbpMergeTableErrorsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpMergeTableErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpMergeTableErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpMergeTableErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpMergeTableErrorsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPMergeTableVb dbpMergeTableErrorsVb = new DBPMergeTableVb();
				dbpMergeTableErrorsVb.setBsGl(rst.getString("BS_GL"));
				dbpMergeTableErrorsVb.setAccrualStatus(rst.getInt("ACCRUAL_STATUS"));
				dbpMergeTableErrorsVb.setDrCrMapping(rst.getString("DR_CR_MAPPING"));
				dbpMergeTableErrorsVb.setStatus(rst.getString("STATUS"));
				dbpMergeTableErrorsVb.setOriginalvalue(rst.getString("ORIGINAL_VALUE"));
				dbpMergeTableErrorsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpMergeTableErrorsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpMergeTableErrorsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpMergeTableErrorsVb.setCountry(rst.getString("COUNTRY"));
				dbpMergeTableErrorsVb.setLeBook(rst.getString("LE_BOOK"));
				dbpMergeTableErrorsVb.setSequenceMt(Integer.parseInt(rst.getString("SEQUENCE_MT")));				
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPMergeTableVb dbpMergeTableErrorsVb = new DBPMergeTableVb();
				dbpMergeTableErrorsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpMergeTableErrorsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpMergeTableErrorsVb.setOriginalvalue(rs.getString("ORIGINAL_VALUE"));
				dbpMergeTableErrorsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpMergeTableMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPMergeTableVb dbpMergeTableErrorsVb = new DBPMergeTableVb();
				dbpMergeTableErrorsVb.setCountry(rs.getString("COUNTRY"));
				dbpMergeTableErrorsVb.setLeBook(rs.getString("LE_BOOK"));				
				dbpMergeTableErrorsVb.setSequenceMt(Integer.parseInt(rs.getString("SEQUENCE_MT")));
				dbpMergeTableErrorsVb.setBsGl(rs.getString("BS_GL"));
				dbpMergeTableErrorsVb.setDrCrMapping(rs.getString("DR_CR_MAPPING"));
				dbpMergeTableErrorsVb.setPlGlStart(rs.getString("PL_GL_START"));
				dbpMergeTableErrorsVb.setPlGlEnd(rs.getString("PL_GL_END"));
				dbpMergeTableErrorsVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				dbpMergeTableErrorsVb.setMergeStatus(rs.getInt("MERGE_STATUS"));
				dbpMergeTableErrorsVb.setBsGLDesc(rs.getString("GL_DESCRIPTION"));
				dbpMergeTableErrorsVb.setPlGlStartDesc(rs.getString("PL_START_DESCRIPTION"));
				dbpMergeTableErrorsVb.setPlGlEndDesc(rs.getString("PL_END_DESCRIPTION"));
				return dbpMergeTableErrorsVb;
			}
		};
		return mapper;
	}	
	public List<DBPMergeTableVb> getQueryPopupResults(DBPMergeTableVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,A.COUNTRY,A.LE_BOOK," +
				"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,COUNT(A.ERROR_CODE) AS ERROR_COUNT"+ 
				" FROM  MERGE_TABLE_ERRORS A ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.COUNTRY) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("A.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement(dObj.getBsGl());
				CommonUtils.addToQuery("A.BS_GL = ?", strBufApprove);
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
/*			if (ValidationUtil.isValid(dObj.getOriginalValue()))
			{
				params.addElement("%" + dObj.getOriginalValue().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(A.ORIGINAL_VALUE) like ?", strBufApprove);
			}
*/		}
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
		String orderBy = " ORDER BY COUNTRY,LE_BOOK,ERROR_CODE,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}

	public List<DBPMergeTableVb> getQueryResults(DBPMergeTableVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("170-PLS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.BS_GL,B.ACCRUAL_STATUS,B.DR_CR_MAPPING,B.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='170-PLS'");
		}
		else if ("170-PLE".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.BS_GL,B.ACCRUAL_STATUS,B.DR_CR_MAPPING,B.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='170-PLE'");
		}
		else if ("170-BSGL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT B.BS_GL,B.ACCRUAL_STATUS,B.DR_CR_MAPPING,B.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='170-BSGL'");
			
		}
		else if ("287".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING,A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='287'");
	
		}
		else if ("288".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING, A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT"
					+" WHERE B.ERROR_CODE='288'");
			
		}
		else if ("289".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING,A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='289'");
			
		}
		else if ("290".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING,A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='290'");
			
		}
		else if ("291".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING,A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='291'");
			
		}
		else if ("292".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING,A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='292'");
			
		}
		else if ("008-ACS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL,A.ACCRUAL_STATUS,A.DR_CR_MAPPING,A.SEQUENCE_MT, B.ERROR_CODE,B.DBP_STATUS,"
					+"B.ORIGINAL_VALUE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"A.COUNTRY,A.LE_BOOK,A.MERGE_STATUS AS STATUS FROM MERGE_TABLE_ERRORS B "
					+"JOIN MERGE_TABLE A ON A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND A.BS_GL=B.BS_GL" +
					" AND A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "
					+"WHERE B.ERROR_CODE='008-ACS'");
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
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				strBufApprove.append(" AND UPPER(B.ORIGINAL_VALUE) like'%"+dObj.getOriginalvalue()+"%'");
			}
		
			if ("008-ACS".equalsIgnoreCase(dObj.getErrorCode()) 
					|| "289".equalsIgnoreCase(dObj.getErrorCode()) 
					|| "290".equalsIgnoreCase(dObj.getErrorCode())
					|| "008-ACS".equalsIgnoreCase(dObj.getErrorCode())
					|| "170-BGS".equalsIgnoreCase(dObj.getErrorCode())
					|| "288".equalsIgnoreCase(dObj.getErrorCode())
					|| "291".equalsIgnoreCase(dObj.getErrorCode())
					|| "292".equalsIgnoreCase(dObj.getErrorCode())
					|| "290".equalsIgnoreCase(dObj.getErrorCode()))
			
				orderBy = " ORDER BY BS_GL,SEQUENCE_MT,DR_CR_MAPPING,ACCRUAL_STATUS,COUNTRY,LE_BOOK";
				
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
		serviceName = "MergeTable";
		serviceDesc = "DBP Merge Table";
		tableName = "MERGE_TABLE_ERRORS";
		childTableName = "MERGE_TABLE_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPMergeTableVb> getQueryResultsForErrors(DBPMergeTableVb dObj){

		List<DBPMergeTableVb> collTemp = null;
		String strQuery = new String("SELECT DISTINCT A.*,C.ERROR_DESCRIPTION,B.MERGE_STATUS AS STATUS  FROM MERGE_TABLE_ERRORS A,MERGE_TABLE B,ERROR_CODES C"+
			" WHERE A.BS_GL = B.BS_GL AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND  A.DR_CR_MAPPING=B.DR_CR_MAPPING AND A.ACCRUAL_STATUS=B.ACCRUAL_STATUS AND A.SEQUENCE_MT=B.SEQUENCE_MT "+
			" AND A.ERROR_CODE=C.ERROR_CODE"+
			" AND A.BS_GL = '"+dObj.getBsGl()+"'  AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK ='"+dObj.getLeBook()+"' " +
			"AND A.DR_CR_MAPPING='"+dObj.getDrCrMapping()+"' AND A.ACCRUAL_STATUS='"+dObj.getAccrualStatus()+"' AND A.SEQUENCE_MT='"+dObj.getSequenceMt()+"' order by A.ERROR_CODE");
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
	public List<DBPMergeTableVb> getQueryResultsForMergeTable(DBPMergeTableVb dObj){

		List<DBPMergeTableVb> collTemp = null;
		String strQuery = new String("SELECT DISTINCT A.*,B.GL_DESCRIPTION,C.GL_DESCRIPTION AS PL_START_DESCRIPTION,D.GL_DESCRIPTION AS PL_END_DESCRIPTION FROM MERGE_TABLE A,GL_CODES B,GL_CODES C,GL_CODES D "+
			" WHERE A.BS_GL = '"+dObj.getBsGl()+"'AND A.COUNTRY='"+dObj.getCountry()+"' AND A.LE_BOOK='"+dObj.getLeBook()+"' " +
			"AND A.DR_CR_MAPPING='"+dObj.getDrCrMapping()+"' AND A.ACCRUAL_STATUS='"+dObj.getAccrualStatus()+"' AND A.SEQUENCE_MT='"+dObj.getSequenceMt()+"' "+
			" AND A.BS_GL=B.VISION_GL(+) AND A.COUNTRY=B.COUNTRY(+) AND A.LE_BOOK=B.LE_BOOK(+)"+
			" AND A.PL_GL_START=C.VISION_GL(+) AND A.COUNTRY=C.COUNTRY(+) AND A.LE_BOOK=C.LE_BOOK(+)"+
			" AND A.PL_GL_END=D.VISION_GL(+) AND A.COUNTRY=D.COUNTRY(+) AND A.LE_BOOK=D.LE_BOOK(+)");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpMergeTableMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForMergeTable Exception :   ");
			return null;
		}
	}	
}
