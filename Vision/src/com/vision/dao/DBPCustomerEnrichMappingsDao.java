package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPCustomerEnrichMappingsVb;

public class DBPCustomerEnrichMappingsDao extends AbstractDao<DBPCustomerEnrichMappingsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb = new DBPCustomerEnrichMappingsVb();
				dbpCustomerEnrichMappingsVb.setCountry(rs.getString("COUNTRY"));
				dbpCustomerEnrichMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpCustomerEnrichMappingsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpCustomerEnrichMappingsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpCustomerEnrichMappingsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpCustomerEnrichMappingsVb.setErrorDescription(dbpCustomerEnrichMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpCustomerEnrichMappingsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpCustomerEnrichMappingsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb = new DBPCustomerEnrichMappingsVb();
				dbpCustomerEnrichMappingsVb.setSourceId(rst.getInt("SOURCE_ID"));
				dbpCustomerEnrichMappingsVb.setDealType(rst.getString("DEAL_TYPE"));
				dbpCustomerEnrichMappingsVb.setDealSubType(rst.getString("DEAL_SUB_TYPE"));
				dbpCustomerEnrichMappingsVb.setBsGl(rst.getString("BS_GL"));
				dbpCustomerEnrichMappingsVb.setPlGl(rst.getString("PL_GL"));
				dbpCustomerEnrichMappingsVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				if(rst.getString("ORIGINAL_VALUE")!=null)
					dbpCustomerEnrichMappingsVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpCustomerEnrichMappingsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpCustomerEnrichMappingsVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpCustomerEnrichMappingsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpCustomerEnrichMappingsVb.setErrorDescription(dbpCustomerEnrichMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpCustomerEnrichMappingsVb.setCountry(rst.getString("COUNTRY"));
				dbpCustomerEnrichMappingsVb.setLeBook(rst.getString("LE_BOOK"));
				if(rst.getString("ORG_DESCRIPTION")!=null){
					dbpCustomerEnrichMappingsVb.setOriginalValueDescription(rst.getString("ORG_DESCRIPTION"));
					dbpCustomerEnrichMappingsVb.setOriginalValueDescription(dbpCustomerEnrichMappingsVb.getOriginalValueDescription().replaceAll("\"", ""));
				}
				dbpCustomerEnrichMappingsVb.setCustomerEmStatus(rst.getInt("STATUS"));
				return dbpCustomerEnrichMappingsVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb = new DBPCustomerEnrichMappingsVb();
				dbpCustomerEnrichMappingsVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpCustomerEnrichMappingsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpCustomerEnrichMappingsVb.setErrorDescription(dbpCustomerEnrichMappingsVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpCustomerEnrichMappingsVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpCustomerEnrichMappingsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpCustomerEnrichMappingsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpCustomerEnrichMap(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomerEnrichMappingsVb customerEnrichMappingsVb = new DBPCustomerEnrichMappingsVb();
				customerEnrichMappingsVb.setCountry(rs.getString("COUNTRY"));
				customerEnrichMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				customerEnrichMappingsVb.setSourceId(rs.getInt("SOURCE_ID"));
				customerEnrichMappingsVb.setDealType(rs.getString("DEAL_TYPE"));
				customerEnrichMappingsVb.setDealSubType(rs.getString("DEAL_SUB_TYPE"));
				if(rs.getString("BS_GL") != null)
					customerEnrichMappingsVb.setBsGl(rs.getString("BS_GL"));
				if(rs.getString("PL_GL") != null)
					customerEnrichMappingsVb.setPlGl(rs.getString("PL_GL"));
				if(rs.getString("GL_ENRICH_ID") != null)
					customerEnrichMappingsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				if(rs.getString("CUSTOMER_ID") != null)
					customerEnrichMappingsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				if(rs.getString("CONTRACT_ID") != null)
					customerEnrichMappingsVb.setContractId(rs.getString("CONTRACT_ID"));
				if(rs.getString("VISION_OUC") != null)
					customerEnrichMappingsVb.setVisionOuc(rs.getString("VISION_OUC"));
				customerEnrichMappingsVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				if(rs.getString("VISION_SBU") != null)
					customerEnrichMappingsVb.setVisionSbu(rs.getString("VISION_SBU"));
				if(rs.getString("ACCOUNT_OFFICER") != null)
					customerEnrichMappingsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				customerEnrichMappingsVb.setRecordTypeNt(rs.getInt("RECORD_TYPE_NT"));
				customerEnrichMappingsVb.setRecordType(rs.getInt("RECORD_TYPE"));
				if(rs.getString("POOL_CODE") != null)
					customerEnrichMappingsVb.setPoolCode(rs.getString("POOL_CODE"));
				customerEnrichMappingsVb.setCustomerEmStatusNt(rs.getInt("CUSTOMER_EM_STATUS_NT"));
				customerEnrichMappingsVb.setCustomerEmStatus(rs.getInt("CUSTOMER_EM_STATUS"));
				if(rs.getString("BS_GL_DESC") != null)
					customerEnrichMappingsVb.setBsGlDesc(rs.getString("BS_GL_DESC"));
				if(rs.getString("PL_GL_DESC") != null)
					customerEnrichMappingsVb.setPlGlDesc(rs.getString("PL_GL_DESC"));
				if(rs.getString("GL_ENRICH_ID_DESC") != null)
					customerEnrichMappingsVb.setGlEnrichIdDesc(rs.getString("GL_ENRICH_ID_DESC"));
				if(rs.getString("CUSTOMER_NAME") != null)
					customerEnrichMappingsVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				if(rs.getString("VISION_OUC_DESCRIPTION") != null)
					customerEnrichMappingsVb.setVisionOucDesc(rs.getString("VISION_OUC_DESCRIPTION"));
				if(rs.getString("ACCOUNT_OFFICER_NAME") != null)
					customerEnrichMappingsVb.setAoName(rs.getString("ACCOUNT_OFFICER_NAME"));
				if(rs.getString("POOL_CODE_DESC") != null)
					customerEnrichMappingsVb.setPoolCodeDesc(rs.getString("POOL_CODE_DESC"));
				return customerEnrichMappingsVb;
			}
		};
		return mapper;
	}	
	public List<DBPCustomerEnrichMappingsVb> getQueryPopupResults(DBPCustomerEnrichMappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.COUNTRY,A.LE_BOOK,A.ERROR_CODE," +
				"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
				" COUNT(A.ERROR_CODE)  AS ERROR_COUNT FROM  CUSTOMER_ENRICH_MAPPING_ERRORS A ");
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
		String orderBy = " ORDER BY COUNTRY,LE_BOOK,ERROR_CODE,DBP_STATUS";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}
	public List<DBPCustomerEnrichMappingsVb> getQueryResults(DBPCustomerEnrichMappingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
	 	if("008-SID".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB D WHERE B.ORIGINAL_VALUE=convert(varchar,D.NUM_SUB_TAB) AND D.NUM_TAB=23) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='008-SID'");
		}
		else if("170-BSGL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE B.ORIGINAL_VALUE=C.VISION_GL AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='170-BSGL'");
			
		}
		else if("170-PLGL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE B.ORIGINAL_VALUE=C.VISION_GL AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='170-PLGL'");
			
			
		}
		else if("252".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS C WHERE B.ORIGINAL_VALUE=C.GL_ENRICH_ID) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS "
					+"FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='252'");
			
		}
		else if("074-CUS".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT CUSTOMER_NAME FROM CUSTOMERS C where B.ORIGINAL_VALUE=C.CUSTOMER_ID AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='074-CUS'");
			
		}
		else if("257-ACC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,'' AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS "
					+"FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='257-ACC'");
			
		}
		else if("617".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE B.ORIGINAL_VALUE=C.VISION_OUC AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS "
					+"FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='617'");
			
		}
		else if("005-MSU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB D WHERE B.ORIGINAL_VALUE=D.ALPHA_SUB_TAB AND D.ALPHA_TAB=3) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='005-MSU'");
			
		}
		else if("222".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT AO_NAME FROM ACCOUNT_OFFICERS C WHERE B.ORIGINAL_VALUE=C.ACCOUNT_OFFICER AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK=C.LE_BOOK ) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='222'");
			
		}
		else if("008-RCT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB D WHERE B.ORIGINAL_VALUE=convert(varchar,D.NUM_SUB_TAB) AND D.NUM_TAB=22) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='008-RCT'");
			
		}
		else if("155".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.SOURCE_ID  AS SOURCE_ID,A.DEAL_TYPE AS DEAL_TYPE,A.DEAL_SUB_TYPE ,A.BS_GL, A.PL_GL, A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES C WHERE C.POOL_CODE=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.CUSTOMER_EM_STATUS AS STATUS "
					+"FROM CUSTOMER_ENRICH_MAPPINGS A, CUSTOMER_ENRICH_MAPPING_ERRORS B "
					+"WHERE A.SOURCE_ID=B.SOURCE_ID AND A.DEAL_TYPE=B.DEAL_TYPE AND A.DEAL_SUB_TYPE=B.DEAL_SUB_TYPE AND A.BS_GL=B.BS_GL AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID AND  B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK " 
					+"AND B.ERROR_CODE ='155'");
			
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

			orderBy =" ORDER BY SOURCE_ID,DEAL_TYPE,DEAL_SUB_TYPE ,BS_GL, PL_GL, GL_ENRICH_ID ";			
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
		serviceName = "CustomerEnrichMappings";
		serviceDesc = "DBP Customer Enrich Mappings";
		tableName = "CUSTOMER_ENRICH_MAPPINGS_ERRORS";
		childTableName = "CUSTOMER_ENRICH_MAPPINGS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPCustomerEnrichMappingsVb> getQueryResultsForErrors(DBPCustomerEnrichMappingsVb dObj){

		List<DBPCustomerEnrichMappingsVb> collTemp = null;
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION," +
		"(SELECT CUSTOMER_EM_STATUS FROM CUSTOMER_ENRICH_MAPPINGS B WHERE B.SOURCE_ID=A.SOURCE_ID AND B.DEAL_TYPE=A.DEAL_TYPE " +
		"AND B.DEAL_SUB_TYPE=A.DEAL_SUB_TYPE AND B.BS_GL=A.BS_GL AND B.PL_GL=A.PL_GL AND B.GL_ENRICH_ID=A.GL_ENRICH_ID " +
		"AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK) AS STATUS FROM CUSTOMER_ENRICH_MAPPING_ERRORS A WHERE " +
		"A.COUNTRY= '"+dObj.getCountry()+"' AND A.LE_BOOK= '"+dObj.getLeBook()+"' AND A.SOURCE_ID= '"+dObj.getSourceId()+"' " +
		"AND A.DEAL_TYPE= '"+dObj.getDealType()+"' AND A.DEAL_SUB_TYPE= '"+dObj.getDealSubType()+"' AND A.BS_GL= '"+dObj.getBsGl()+"' AND A.PL_GL= '"+dObj.getPlGl()+"' " +
		"AND A.GL_ENRICH_ID= '"+dObj.getGlEnrichId()+"' order by A.ERROR_CODE"  );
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
	public List<DBPCustomerEnrichMappingsVb> getQueryResultsForCustomerEnrichMap(DBPCustomerEnrichMappingsVb dObj){

		List<DBPCustomerEnrichMappingsVb> collTemp = null;
		String strQuery = new String("SELECT T1.*"+
		",(SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = T1.BS_GL AND COUNTRY = T1.COUNTRY AND LE_BOOK = T1.LE_BOOK) AS BS_GL_DESC"+
		",(SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = T1.PL_GL AND COUNTRY = T1.COUNTRY AND LE_BOOK = T1.LE_BOOK) AS PL_GL_DESC"+
		",(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID = T1.GL_ENRICH_ID) AS GL_ENRICH_ID_DESC" + 
		",(SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = T1.CUSTOMER_ID AND COUNTRY = T1.COUNTRY AND LE_BOOK = T1.LE_BOOK) AS CUSTOMER_NAME" + 
		",(Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = T1.VISION_OUC AND COUNTRY = T1.COUNTRY AND LE_BOOK = T1.LE_BOOK) AS VISION_OUC_DESCRIPTION" + 
		",(Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = T1.ACCOUNT_OFFICER AND COUNTRY = T1.COUNTRY AND LE_BOOK = T1.LE_BOOK) AS ACCOUNT_OFFICER_NAME" +
		",(SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE = T1.POOL_CODE AND COUNTRY = T1.COUNTRY AND LE_BOOK = T1.LE_BOOK) AS POOL_CODE_DESC" + 
		" FROM CUSTOMER_ENRICH_MAPPINGS T1 WHERE"+
		" T1.COUNTRY= '"+dObj.getCountry()+"' AND T1.LE_BOOK= '"+dObj.getLeBook()+"' AND T1.SOURCE_ID= '"+dObj.getSourceId()+"' " +
		" AND T1.DEAL_TYPE= '"+dObj.getDealType()+"' AND T1.DEAL_SUB_TYPE= '"+dObj.getDealSubType()+"' AND T1.BS_GL= '"+dObj.getBsGl()+"' AND T1.PL_GL= '"+dObj.getPlGl()+"' " +
		" AND T1.GL_ENRICH_ID= '"+dObj.getGlEnrichId()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpCustomerEnrichMap());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForCustomerEnrichMap Exception :   ");
			return null;
		}
	}	
}
