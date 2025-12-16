package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.CglTranslationVb;

public class CglTranslationDao extends AbstractDao<CglTranslationVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CglTranslationVb cglTranslationVb = new CglTranslationVb();
				cglTranslationVb.setCountry(rs.getString("COUNTRY"));
				cglTranslationVb.setLeBook(rs.getString("LE_BOOK"));
				cglTranslationVb.setMappingSourceVisionGl(rs.getString("MAPPING_SOURCE_VISION_GL"));
				cglTranslationVb.setVisionGl(rs.getString("VISION_GL"));
				cglTranslationVb.setMappingSourceVisionGlDesc(rs.getString("MAPPING_SOURCE_VISION_GL_DESC"));
				cglTranslationVb.setVisionGlDesc(rs.getString("VISION_GL_DESC"));
				cglTranslationVb.setCglStatusNt(rs.getInt("CGL_STATUS_NT"));
				cglTranslationVb.setCglStatus(rs.getInt("CGL_STATUS"));
				cglTranslationVb.setDbStatus(rs.getInt("CGL_STATUS"));
				cglTranslationVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				cglTranslationVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				cglTranslationVb.setMaker(rs.getLong("MAKER"));
				cglTranslationVb.setVerifier(rs.getLong("VERIFIER"));
				cglTranslationVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				cglTranslationVb.setDateCreation(rs.getString("DATE_CREATION"));
				cglTranslationVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return cglTranslationVb;
			}
		};
		return mapper;
	}
	public List<CglTranslationVb> getQueryPopupResults(CglTranslationVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.VISION_GL, (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL = TAppr.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC," +
			"TAppr.MAPPING_SOURCE_VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL = TAppr.VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.LE_BOOK) AS VISION_GL_DESC," +
			"TAppr.CGL_STATUS_NT," +
			"TAppr.CGL_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CGL_TRANSLATION TAppr ");
		String strWhereNotExists = new String( "Not Exists (Select 'X' From CGL_TRANSLATION_PEND TPend" +
			" Where TPend.COUNTRY = TAppr.COUNTRY" +
			" And TPend.LE_BOOK = TAppr.LE_BOOK" +
			" And TPend.VISION_GL = TAppr.VISION_GL) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.VISION_GL, (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=TPend.COUNTRY AND GC.LE_BOOK=TPend.LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC," +
			"TPend.MAPPING_SOURCE_VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.VISION_GL AND GC.COUNTRY=TPend.COUNTRY AND GC.LE_BOOK=TPend.LE_BOOK) AS VISION_GL_DESC, " +
			"TPend.CGL_STATUS_NT," +
			"TPend.CGL_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CGL_TRANSLATION_PEND TPend ");
		try
		{
			//check if the column [CGL_STATUS] should be included in the query
			if (dObj.getCglStatus() != -1)
			{
				params.addElement(new Integer(dObj.getCglStatus()));
				CommonUtils.addToQuery("TAppr.CGL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CGL_STATUS = ?", strBufPending);
			}

			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement("%" + dObj.getCountry() + "%");
				CommonUtils.addToQuery("TAppr.COUNTRY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY LIKE ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement("%" + dObj.getLeBook() + "%");
				CommonUtils.addToQuery("TAppr.LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK LIKE ?", strBufPending);
			}

			//check if the column [VISION_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl() + "%");
				CommonUtils.addToQuery("TAppr.VISION_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_GL LIKE ?", strBufPending);
			}

			//check if the column [MAPPING_SOURCE_VISION_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingSourceVisionGl()))
			{
				params.addElement("%" + dObj.getMappingSourceVisionGl() + "%");
				CommonUtils.addToQuery("TAppr.MAPPING_SOURCE_VISION_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAPPING_SOURCE_VISION_GL LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, MAPPING_SOURCE_VISION_GL";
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
	public List<CglTranslationVb> getQueryResults(CglTranslationVb dObj, int intStatus){
		setServiceDefaults();
		List<CglTranslationVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.VISION_GL, " +
			"(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TAppr.VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.LE_BOOK) AS VISION_GL_DESC, " +
			"TAppr.MAPPING_SOURCE_VISION_GL," +
			"(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TAppr.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC, " +
			"TAppr.CGL_STATUS_NT," +
			"TAppr.CGL_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CGL_TRANSLATION TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.MAPPING_SOURCE_VISION_GL = ?");


		String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.VISION_GL AND GC.COUNTRY=" +
			"TPend.COUNTRY AND GC.LE_BOOK=TPend.LE_BOOK) AS VISION_GL_DESC, " +
			"TPend.MAPPING_SOURCE_VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=" +
			"TPend.COUNTRY AND GC.LE_BOOK=TPend.LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC, TPend.CGL_STATUS_NT," +
			"TPend.CGL_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From CGL_TRANSLATION_PEND TPend " + 
		"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.MAPPING_SOURCE_VISION_GL = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	
		objParams[1] = new String(dObj.getLeBook());	
		objParams[2] = new String(dObj.getMappingSourceVisionGl());	
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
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
	protected List<CglTranslationVb> selectApprovedRecord(CglTranslationVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<CglTranslationVb> doSelectPendingRecord(CglTranslationVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CglTranslationVb records){return records.getCglStatus();}
	@Override
	protected void setStatus(CglTranslationVb vObject,int status){vObject.setCglStatus(status);}
	@Override
	protected int doInsertionAppr(CglTranslationVb vObject){
		String query = "Insert Into CGL_TRANSLATION (COUNTRY, LE_BOOK, MAPPING_SOURCE_VISION_GL, VISION_GL, " +
		"CGL_STATUS_NT, CGL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl(),vObject.getVisionGl(), 
				vObject.getCglStatusNt(),vObject.getCglStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(CglTranslationVb vObject){
		String query = "Insert Into CGL_TRANSLATION_PEND (COUNTRY, LE_BOOK, MAPPING_SOURCE_VISION_GL, VISION_GL,  " +
		"CGL_STATUS_NT, CGL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl(),vObject.getVisionGl(), 
				vObject.getCglStatusNt(),vObject.getCglStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(CglTranslationVb vObject){
		String query = "Insert Into CGL_TRANSLATION_PEND (COUNTRY, LE_BOOK, MAPPING_SOURCE_VISION_GL, VISION_GL, " +
		"CGL_STATUS_NT, CGL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl(),vObject.getVisionGl(),
				vObject.getCglStatusNt(),vObject.getCglStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(CglTranslationVb vObject){
		String query = "Update CGL_TRANSLATION Set VISION_GL = ?, " +
		"CGL_STATUS_NT = ?, CGL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND MAPPING_SOURCE_VISION_GL = ?";
		Object[] args = {vObject.getVisionGl(),vObject.getCglStatusNt(),vObject.getCglStatus(),  
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(CglTranslationVb vObject){
		String query = "Update CGL_TRANSLATION_PEND Set VISION_GL = ?, " +
		"CGL_STATUS_NT = ?, CGL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND MAPPING_SOURCE_VISION_GL = ?";
		Object[] args = {vObject.getVisionGl(),vObject.getCglStatusNt(), vObject.getCglStatus(),  
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(CglTranslationVb vObject){
		String query = "Delete From CGL_TRANSLATION Where COUNTRY = ? AND LE_BOOK = ? AND MAPPING_SOURCE_VISION_GL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(CglTranslationVb vObject){
		String query = "Delete From CGL_TRANSLATION_PEND Where COUNTRY = ? AND LE_BOOK = ? AND MAPPING_SOURCE_VISION_GL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getMappingSourceVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CglTranslationVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",MAPPING_SOURCE_VISION_GL:" + vObject.getMappingSourceVisionGl();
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
	@Override
	protected String getAuditString(CglTranslationVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getCountry() != null)
				strAudit.append(vObject.getCountry().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getLeBook() != null)
				strAudit.append(vObject.getLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMappingSourceVisionGl() != null)
				strAudit.append(vObject.getMappingSourceVisionGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getVisionGl() != null)
				strAudit.append(vObject.getVisionGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCglStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCglStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if( vObject.getRecordIndicator() == -1){
				vObject.setRecordIndicator(0);
			}
			strAudit.append(vObject.getRecordIndicator());
			strAudit.append("!|#");
			strAudit.append(vObject.getMaker());
			strAudit.append("!|#");
			strAudit.append(vObject.getVerifier());
			strAudit.append("!|#");
			strAudit.append(vObject.getInternalStatus());
			strAudit.append("!|#");
			if(vObject.getDateLastModified() != null)
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDateCreation() != null)
				strAudit.append(vObject.getDateCreation().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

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
		serviceName = "CGlTranslation";
		serviceDesc = CommonUtils.getResourceManger().getString("cglTranslation");
		tableName = "CGL_TRANSLATION";
		childTableName = "CGL_TRANSLATION";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(CglTranslationVb cglTranslationVb){
		return getBuildModuleStatus(cglTranslationVb.getCountry(), cglTranslationVb.getLeBook());
	}
}