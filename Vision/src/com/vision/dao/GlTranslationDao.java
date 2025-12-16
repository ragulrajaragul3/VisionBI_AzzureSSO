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
import com.vision.vb.GLTranslationVb;

public class GlTranslationDao extends AbstractDao<GLTranslationVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				GLTranslationVb glTranslationVb = new GLTranslationVb();
				glTranslationVb.setCountry(rs.getString("COUNTRY"));
				glTranslationVb.setLeBook(rs.getString("LE_BOOK"));
				glTranslationVb.setVisionGl(rs.getString("VISION_GL"));
				glTranslationVb.setMappingSourceLeBook(rs.getString("MAPPING_SOURCE_LE_BOOK"));
				glTranslationVb.setMappingSourceVisionGl(rs.getString("MAPPING_SOURCE_VISION_GL"));
				glTranslationVb.setMappingSourceVisionGlDesc(rs.getString("MAPPING_SOURCE_VISION_GL_DESC"));
				glTranslationVb.setVisionGlDesc(rs.getString("VISION_GL_DESC"));
				glTranslationVb.setGlStatusNt(rs.getInt("GL_STATUS_NT"));
				glTranslationVb.setGlStatus(rs.getInt("GL_STATUS"));
				glTranslationVb.setDbStatus(rs.getInt("GL_STATUS"));
				glTranslationVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				glTranslationVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				glTranslationVb.setMaker(rs.getLong("MAKER"));
				glTranslationVb.setVerifier(rs.getLong("VERIFIER"));
				glTranslationVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				glTranslationVb.setDateCreation(rs.getString("DATE_CREATION"));
				glTranslationVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return glTranslationVb;
			}
		};
		return mapper;
	}
	public List<GLTranslationVb> getQueryPopupResults(GLTranslationVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.VISION_GL, TAppr.MAPPING_SOURCE_LE_BOOK,  (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TAppr.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.MAPPING_SOURCE_LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC," +
			"TAppr.MAPPING_SOURCE_VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TAppr.VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.LE_BOOK) AS VISION_GL_DESC," +
			"TAppr.GL_STATUS_NT," +
			"TAppr.GL_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From GL_TRANSLATION TAppr ");
		String strWhereNotExists = new String( "Not Exists (Select 'X' From GL_TRANSLATION_PEND TPend" +
			" Where TPend.COUNTRY = TAppr.COUNTRY" +
			" And TPend.LE_BOOK = TAppr.LE_BOOK" +
			" And TPend.VISION_GL = TAppr.VISION_GL) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.VISION_GL, TPend.MAPPING_SOURCE_LE_BOOK, (SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=TPend.COUNTRY AND GC.LE_BOOK=TPend.MAPPING_SOURCE_LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC," +
			"TPend.MAPPING_SOURCE_VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.VISION_GL AND GC.COUNTRY=TPend.COUNTRY AND GC.LE_BOOK=TPend.LE_BOOK) AS VISION_GL_DESC, " +
			"TPend.GL_STATUS_NT," +
			"TPend.GL_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From GL_TRANSLATION_PEND TPend ");
		try
		{
			//check if the column [GL_STATUS] should be included in the query
			if (dObj.getGlStatus() != -1)
			{
				params.addElement(new Integer(dObj.getGlStatus()));
				CommonUtils.addToQuery("TAppr.GL_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_STATUS = ?", strBufPending);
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

			//check if the column [MAPPING_SOURCE_LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getMappingSourceLeBook()))
			{
				params.addElement("%" + dObj.getMappingSourceLeBook() + "%");
				CommonUtils.addToQuery("TAppr.MAPPING_SOURCE_LE_BOOK LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAPPING_SOURCE_LE_BOOK LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, VISION_GL";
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
	public List<GLTranslationVb> getQueryResults(GLTranslationVb dObj, int intStatus){
		List<GLTranslationVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY," +
			"TAppr.LE_BOOK, TAppr.VISION_GL, " +
			"(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TAppr.VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.LE_BOOK) AS VISION_GL_DESC, " +
			"TAppr.MAPPING_SOURCE_LE_BOOK," +
			"TAppr.MAPPING_SOURCE_VISION_GL," +
			"(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TAppr.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=TAppr.COUNTRY AND GC.LE_BOOK=TAppr.MAPPING_SOURCE_LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC, " +
			"TAppr.GL_STATUS_NT," +
			"TAppr.GL_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
			"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
			"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From GL_TRANSLATION TAppr " + 
			"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.VISION_GL = ?");


		String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK, TPend.VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.VISION_GL AND GC.COUNTRY=" +
			"TPend.COUNTRY AND GC.LE_BOOK=TPend.LE_BOOK) AS VISION_GL_DESC, TPend.MAPPING_SOURCE_LE_BOOK," +
			"TPend.MAPPING_SOURCE_VISION_GL,(SELECT GL_DESCRIPTION FROM GL_CODES GC WHERE GC.VISION_GL=TPend.MAPPING_SOURCE_VISION_GL AND GC.COUNTRY=" +
			"TPend.COUNTRY AND GC.LE_BOOK=TPend.MAPPING_SOURCE_LE_BOOK) AS MAPPING_SOURCE_VISION_GL_DESC, TPend.GL_STATUS_NT," +
			"TPend.GL_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
			"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From GL_TRANSLATION_PEND TPend " + 
		"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.VISION_GL = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	
		objParams[1] = new String(dObj.getLeBook());	
		objParams[2] = new String(dObj.getVisionGl());	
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
	protected List<GLTranslationVb> selectApprovedRecord(GLTranslationVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<GLTranslationVb> doSelectPendingRecord(GLTranslationVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(GLTranslationVb records){return records.getGlStatus();}
	@Override
	protected void setStatus(GLTranslationVb vObject,int status){vObject.setGlStatus(status);}
	@Override
	protected int doInsertionAppr(GLTranslationVb vObject){
		String query = "Insert Into GL_TRANSLATION ( COUNTRY, LE_BOOK, VISION_GL, MAPPING_SOURCE_LE_BOOK, MAPPING_SOURCE_VISION_GL, " +
		"GL_STATUS_NT, GL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl(), vObject.getMappingSourceLeBook(),vObject.getMappingSourceVisionGl(),
				vObject.getGlStatusNt(),vObject.getGlStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(GLTranslationVb vObject){
		String query = "Insert Into GL_TRANSLATION_PEND ( COUNTRY, LE_BOOK, VISION_GL, MAPPING_SOURCE_LE_BOOK, MAPPING_SOURCE_VISION_GL, " +
		"GL_STATUS_NT, GL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl(), vObject.getMappingSourceLeBook(),vObject.getMappingSourceVisionGl(),
				vObject.getGlStatusNt(),vObject.getGlStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(GLTranslationVb vObject){
		String query = "Insert Into GL_TRANSLATION_PEND ( COUNTRY, LE_BOOK, VISION_GL, MAPPING_SOURCE_LE_BOOK, MAPPING_SOURCE_VISION_GL, " +
		"GL_STATUS_NT, GL_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, " +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl(), vObject.getMappingSourceLeBook(),vObject.getMappingSourceVisionGl(),
				vObject.getGlStatusNt(),vObject.getGlStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(GLTranslationVb vObject){
		String query = "Update GL_TRANSLATION Set MAPPING_SOURCE_LE_BOOK = ?, MAPPING_SOURCE_VISION_GL = ?, " +
		"GL_STATUS_NT = ?, GL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = {vObject.getMappingSourceLeBook(),vObject.getMappingSourceVisionGl(),vObject.getGlStatusNt(), 
			vObject.getGlStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(GLTranslationVb vObject){
		String query = "Update GL_TRANSLATION_PEND Set MAPPING_SOURCE_LE_BOOK = ?, MAPPING_SOURCE_VISION_GL = ?, " +
		"GL_STATUS_NT = ?, GL_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, " +
		"MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = {vObject.getMappingSourceLeBook(),vObject.getMappingSourceVisionGl(),vObject.getGlStatusNt(), 
			vObject.getGlStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(GLTranslationVb vObject){
		String query = "Delete From GL_TRANSLATION Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(GLTranslationVb vObject){
		String query = "Delete From GL_TRANSLATION_PEND Where COUNTRY = ? AND LE_BOOK = ? AND VISION_GL = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getVisionGl()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(GLTranslationVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",VISION_GL:" + vObject.getVisionGl();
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
	protected String getAuditString(GLTranslationVb vObject){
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

			if(vObject.getVisionGl() != null)
				strAudit.append(vObject.getVisionGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMappingSourceLeBook() != null)
				strAudit.append(vObject.getMappingSourceLeBook().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getMappingSourceVisionGl() != null)
				strAudit.append(vObject.getMappingSourceVisionGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getGlStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getGlStatus());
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
		serviceName = "GlTranslation";
		serviceDesc = CommonUtils.getResourceManger().getString("glTranslation");
		tableName = "GL_TRANSLATION";
		childTableName = "GL_TRANSLATION";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(GLTranslationVb glTranslationVb){
		return getBuildModuleStatus(glTranslationVb.getCountry(), glTranslationVb.getLeBook());
	}
	
	






}
