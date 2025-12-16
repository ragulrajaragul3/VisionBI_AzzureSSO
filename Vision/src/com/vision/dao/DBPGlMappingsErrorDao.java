package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPGlMappingsVb;

public class DBPGlMappingsErrorDao extends AbstractDao<DBPGlMappingsVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPGlMappingsVb dbpGlMappingsErrorVb = new DBPGlMappingsVb();
				dbpGlMappingsErrorVb.setCountry(rs.getString("COUNTRY"));
				dbpGlMappingsErrorVb.setLeBook(rs.getString("LE_BOOK"));
				dbpGlMappingsErrorVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpGlMappingsErrorVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpGlMappingsErrorVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpGlMappingsErrorVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpGlMappingsErrorVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPGlMappingsVb dbpGlMappingsErrorVb = new DBPGlMappingsVb();
				dbpGlMappingsErrorVb.setBsGl(rst.getString("BS_GL"));
				dbpGlMappingsErrorVb.setPlGl(rst.getString("PL_GL"));
				dbpGlMappingsErrorVb.setGlEnrichId(rst.getString("GL_ENRICH_ID"));
				dbpGlMappingsErrorVb.setOriginalValue(rst.getString("ORIGINAL_VALUE"));
				dbpGlMappingsErrorVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpGlMappingsErrorVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpGlMappingsErrorVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpGlMappingsErrorVb.setCountry(rst.getString("COUNTRY"));
				dbpGlMappingsErrorVb.setLeBook(rst.getString("LE_BOOK"));
				if(rst.getString("ORG_DESCRIPTION") != null)
					dbpGlMappingsErrorVb.setOriginalValueDescription(rst.getString("ORG_DESCRIPTION"));
				else
					dbpGlMappingsErrorVb.setOriginalValueDescription("");
				dbpGlMappingsErrorVb.setStatus(rst.getString("STATUS"));				
				return dbpGlMappingsErrorVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPGlMappingsVb dbpGlMappingsErrorVb = new DBPGlMappingsVb();
				dbpGlMappingsErrorVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpGlMappingsErrorVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpGlMappingsErrorVb.setOriginalValue(rs.getString("ORIGINAL_VALUE"));
				dbpGlMappingsErrorVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpGlMappingsErrorVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpGlMappingMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPGlMappingsVb glMappingsVb = new DBPGlMappingsVb();
				glMappingsVb.setCountry(rs.getString("COUNTRY"));
				glMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				glMappingsVb.setBsGl(rs.getString("BS_GL"));
				glMappingsVb.setPlGl(rs.getString("PL_GL"));
				glMappingsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				glMappingsVb.setProductDr(rs.getString("PRODUCT_DR"));
				glMappingsVb.setProductCr(rs.getString("PRODUCT_CR"));
				glMappingsVb.setFrlLineBsDr(rs.getString("FRL_LINE_BS_DR"));
				glMappingsVb.setFrlLineBsCr(rs.getString("FRL_LINE_BS_CR"));
				glMappingsVb.setFrlLinePlDr(rs.getString("FRL_LINE_PL_DR"));
				glMappingsVb.setFrlLinePlCr(rs.getString("FRL_LINE_PL_CR"));
				glMappingsVb.setMrlLineDr(rs.getString("MRL_LINE_DR"));
				glMappingsVb.setMrlLineCr(rs.getString("MRL_LINE_CR"));
				if(rs.getString("OUC_OVERRIDE")!=null)
					glMappingsVb.setOucOverride(rs.getString("OUC_OVERRIDE"));
				else
					glMappingsVb.setOucOverride("");
				if(rs.getString("TAX_ALLOWABLE")!=null)
					glMappingsVb.setTaxAllowable(rs.getString("TAX_ALLOWABLE"));
				else
					glMappingsVb.setTaxAllowable("");
				glMappingsVb.setStatus(rs.getString("GL_MAP_STATUS"));
				if(rs.getString("BS_GL_DESCRIPTION")!=null)
					glMappingsVb.setBsGlDesc(rs.getString("BS_GL_DESCRIPTION"));
				else
					glMappingsVb.setBsGlDesc("");
				if(rs.getString("PL_GL_DESCRIPTION") != null)
					glMappingsVb.setPlGlDesc(rs.getString("PL_GL_DESCRIPTION"));
				else
					glMappingsVb.setPlGlDesc("");
				if(rs.getString("GL_ENRICH_DESCRIPTION")!=null)
					glMappingsVb.setGlEnrichIdDesc(rs.getString("GL_ENRICH_DESCRIPTION"));
				else
					glMappingsVb.setGlEnrichIdDesc("");
				if(rs.getString("DR_PRODUCT_DESCRIPTION") != null)
					glMappingsVb.setProductDrDesc(rs.getString("DR_PRODUCT_DESCRIPTION"));
				else
					glMappingsVb.setProductDrDesc("");
				if(rs.getString("CR_PRODUCT_DESCRIPTION")!=null)
					glMappingsVb.setProductCrDesc(rs.getString("CR_PRODUCT_DESCRIPTION"));
				else
					glMappingsVb.setProductCrDesc("");
				if(rs.getString("BS_DR_FRL_DESCRIPTION")!=null)
					glMappingsVb.setFrlLineBsDrDes(rs.getString("BS_DR_FRL_DESCRIPTION"));
				else
					glMappingsVb.setFrlLineBsDrDes("");
				if(rs.getString("BS_CR_FRL_DESCRIPTION")!=null)
					glMappingsVb.setFrlLineBsCrDesc(rs.getString("BS_CR_FRL_DESCRIPTION"));
				else
					glMappingsVb.setFrlLineBsCrDesc("");
				if(rs.getString("PL_DR_FRL_DESCRIPTION")!=null)
					glMappingsVb.setFrlLinePlDrDesc(rs.getString("PL_DR_FRL_DESCRIPTION"));
				else
					glMappingsVb.setFrlLinePlDrDesc("");
				if(rs.getString("PL_CR_FRL_DESCRIPTION")!=null)
					glMappingsVb.setFrlLinePlCrDesc(rs.getString("PL_CR_FRL_DESCRIPTION"));
				else
					glMappingsVb.setFrlLinePlCrDesc("");
				if(rs.getString("DR_MRL_DESCRIPTION")!=null)
					glMappingsVb.setMrlLineDrDesc(rs.getString("DR_MRL_DESCRIPTION"));
				else
					glMappingsVb.setMrlLineDrDesc("");
				if(rs.getString("CR_MRL_DESCRIPTION")!=null)
					glMappingsVb.setMrlLineCrDesc(rs.getString("CR_MRL_DESCRIPTION"));
				else
					glMappingsVb.setMrlLineCrDesc("");
				if(rs.getString("OUC_SHORT_DESC")!=null)
					glMappingsVb.setOucOverrideDesc(rs.getString("OUC_SHORT_DESC"));
				else
					glMappingsVb.setOucOverrideDesc("");
				return glMappingsVb;
			}
		};
		return mapper;
	}	
	public List<DBPGlMappingsVb> getQueryPopupResults(DBPGlMappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("  SELECT A.COUNTRY,A.LE_BOOK,A.ERROR_CODE," +
				"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
				" COUNT(A.ERROR_CODE)  AS ERROR_COUNT FROM  GL_MAPPINGS_ERRORS A ");		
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
		String groupBy = " GROUP BY A.DBP_STATUS,A.ERROR_CODE,A.COUNTRY,A.LE_BOOK ";
		strBufApprove.append(groupBy);
		String orderBy = " ORDER BY COUNTRY,LE_BOOK,ERROR_CODE,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPGlMappingsVb> getQueryResults(DBPGlMappingsVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("275".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, "
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='275'");
		}else if("278".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='278'");
		}else if("279".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT PRODUCT_DESCRIPTION FROM PRODUCT_CODES C WHERE C.PRODUCT=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='279'");
		}else if("281".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT MRL_DESCRIPTION FROM MRL_LINES C WHERE C.MRL_LINE=B.ORIGINAL_VALUE ) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='281'");
		}else if("283".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT MRL_DESCRIPTION FROM MRL_LINES C WHERE  C.MRL_LINE=B.ORIGINAL_VALUE ) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='283'");
			
		}else if("284".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='284'");
		}else if("285".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='285'");
		}else if("504-BCR".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='504-BCR'");
			
		}else if("504-BDR".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='504-BDR'");
			
		}else if("504-PLD".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='504-PLD'");
			
		}else if("504-PLC".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='504-PLC'");
			
		}else if("286-OCR".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='286-OCR'");
		}else if("286-ODR".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='286-ODR'");
		}else if("172".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE C.VISION_OUC=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='172'");
		}else if("280".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT MRL_DESCRIPTION FROM MRL_LINES C WHERE C.MRL_LINE=B.ORIGINAL_VALUE ) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='280'");
		}else if("282".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT MRL_DESCRIPTION FROM MRL_LINES C WHERE C.MRL_LINE=B.ORIGINAL_VALUE ) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='282'");
		}else if("170-BSGL".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, "
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='170-BSGL'");
		}else if("170-PLGL".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE, "
					+"(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE  C.VISION_GL=B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='170-PLGL'");
		}else if("284-BDR".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='284-BDR'");
		}else if("285-PCR".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT FRL_DESCRIPTION FROM FRL_LINES C WHERE C.FRL_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='285-PCR'");
		}else if("252".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.BS_GL AS BS_GL,A.PL_GL AS PL_GL,A.GL_ENRICH_ID,B.ERROR_CODE,"
					+"(SELECT ERROR_DESCRIPTION FROM ERROR_CODES E WHERE E.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,B.DBP_STATUS,B.ORIGINAL_VALUE,"
					+"(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS C WHERE C.GL_ENRICH_ID=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.GL_MAP_STATUS AS STATUS "
					+"FROM GL_MAPPINGS_ERRORS B JOIN GL_MAPPINGS A ON A.BS_GL=B.BS_GL AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND A.PL_GL=B.PL_GL AND A.GL_ENRICH_ID=B.GL_ENRICH_ID "
					+"WHERE B.ERROR_CODE ='252'");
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
			orderBy = " ORDER BY BS_GL ,PL_GL ,GL_ENRICH_ID ";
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
		serviceName = "GlMappings";
		serviceDesc = "DBP Gl Mappings";
		tableName = "GL_MAPPINGS_ERRORS";
		childTableName = "GL_MAPPINGS_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	public List<DBPGlMappingsVb> getQueryResultsForErrors(DBPGlMappingsVb dObj){

		List<DBPGlMappingsVb> collTemp = null;
		
		String strQuery = new String("SELECT A.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=A.ERROR_CODE) AS ERROR_DESCRIPTION,B.GL_MAP_STATUS AS STATUS  FROM GL_MAPPINGS_ERRORS A,GL_MAPPINGS B"+
			" WHERE B.BS_GL = A.BS_GL AND B.PL_GL=A.PL_GL AND B.GL_ENRICH_ID=A.GL_ENRICH_ID AND B.COUNTRY = A.COUNTRY AND B.LE_BOOK =A.LE_BOOK "+
			" AND A.BS_GL = '"+dObj.getBsGl()+"' AND A.PL_GL='"+dObj.getPlGl()+"' AND A.GL_ENRICH_ID='"+dObj.getGlEnrichId()+"'" +
			"AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK ='"+dObj.getLeBook()+"' order by A.ERROR_CODE");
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
	public List<DBPGlMappingsVb> getQueryResultsForGLMapping(DBPGlMappingsVb dObj){

		List<DBPGlMappingsVb> collTemp = null;
		String strQuery = new String("SELECT A.*"+
		",(SELECT GL_DESCRIPTION FROM GL_CODES B WHERE B.VISION_GL=A.BS_GL AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK)AS BS_GL_DESCRIPTION"+
		",(SELECT GL_DESCRIPTION FROM GL_CODES B WHERE B.VISION_GL=A.PL_GL AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK) AS PL_GL_DESCRIPTION "+
		",(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS D WHERE D.GL_ENRICH_ID = A.GL_ENRICH_ID) AS GL_ENRICH_DESCRIPTION"+
		",(SELECT FRL_DESCRIPTION FROM FRL_LINES B WHERE B.FRL_LINE=A.FRL_LINE_BS_DR) AS BS_DR_FRL_DESCRIPTION"+
		",(SELECT FRL_DESCRIPTION FROM FRL_LINES B WHERE B.FRL_LINE=A.FRL_LINE_BS_CR) AS BS_CR_FRL_DESCRIPTION"+
		",(SELECT FRL_DESCRIPTION FROM FRL_LINES B WHERE B.FRL_LINE=A.FRL_LINE_PL_DR) AS PL_DR_FRL_DESCRIPTION"+
		",(SELECT FRL_DESCRIPTION FROM FRL_LINES B WHERE B.FRL_LINE=A.FRL_LINE_PL_CR) AS PL_CR_FRL_DESCRIPTION"+
		",(SELECT MRL_DESCRIPTION FROM MRL_LINES B WHERE B.MRL_LINE=A.MRL_LINE_DR) AS DR_MRL_DESCRIPTION"+
		",(SELECT MRL_DESCRIPTION FROM MRL_LINES B WHERE B.MRL_LINE=A.MRL_LINE_CR) AS CR_MRL_DESCRIPTION"+
		",(SELECT PRODUCT_SHORT_DESC FROM PRODUCT_CODES B WHERE B.PRODUCT=A.PRODUCT_DR) AS DR_PRODUCT_DESCRIPTION"+
		",(SELECT PRODUCT_SHORT_DESC FROM PRODUCT_CODES B WHERE B.PRODUCT=A.PRODUCT_CR) AS CR_PRODUCT_DESCRIPTION"+
		",(SELECT OUC_SHORT_DESC FROM OUC_CODES B WHERE B.VISION_OUC=A.OUC_OVERRIDE) AS OUC_SHORT_DESC"+
		" FROM GL_MAPPINGS A WHERE A.BS_GL = '"+dObj.getBsGl()+"' AND A.PL_GL='"+dObj.getPlGl()+"' AND A.GL_ENRICH_ID='"+dObj.getGlEnrichId()+"' " +
		"AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK ='"+dObj.getLeBook()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpGlMappingMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			return null;
		}
	}	
}
