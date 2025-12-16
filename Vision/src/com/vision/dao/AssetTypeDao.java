package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AssetTypeVb;
import com.vision.vb.AssetTypeVb;

public class AssetTypeDao extends AbstractDao<AssetTypeVb> {
	
	
	protected RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AssetTypeVb assetTypeVb = new AssetTypeVb();
				assetTypeVb.setAssettype(rs.getString("ASSET_TYPE"));
				assetTypeVb.setDescription(rs.getString("ASSET_TYPE_DESCRIPTION"));
				assetTypeVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				assetTypeVb.setGlEnrichIdDescription(rs.getString("GL_DESC"));
				assetTypeVb.setAssetCategoryAt(rs.getInt("ASSET_CATEGORY_LCY_AT"));
				assetTypeVb.setAssetCategory(rs.getString("ASSET_CATEGORY_LCY"));
				assetTypeVb.setAssetCategoryFcyAt(rs.getInt("ASSET_CATEGORY_FCY_AT"));
				assetTypeVb.setAssetCategoryFcy(rs.getString("ASSET_CATEGORY_FCY"));
				assetTypeVb.setAssetStatusNt(rs.getInt("ASSET_TYPE_STATUS_NT"));
				assetTypeVb.setAssetStatus(rs.getInt("ASSET_TYPE_STATUS"));
				assetTypeVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				assetTypeVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				assetTypeVb.setMaker(rs.getLong("MAKER"));
				assetTypeVb.setVerifier(rs.getLong("VERIFIER"));
				assetTypeVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				assetTypeVb.setDateCreation(rs.getString("DATE_CREATION"));
				assetTypeVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return assetTypeVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AssetTypeVb assetTypeVb = new AssetTypeVb();
				assetTypeVb.setAssettype(rs.getString("ASSET_TYPE"));
				assetTypeVb.setDescription(rs.getString("ASSET_TYPE_DESCRIPTION"));
				assetTypeVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				assetTypeVb.setGlEnrichIdDescription(rs.getString("GL_DESC"));
				assetTypeVb.setAssetCategoryAt(rs.getInt("ASSET_CATEGORY_LCY_AT"));
				if(rs.getString("ASSET_CATEGORY_LCY")!=null)
					assetTypeVb.setAssetCategory(rs.getString("ASSET_CATEGORY_LCY"));
				assetTypeVb.setAssetCategoryFcyAt(rs.getInt("ASSET_CATEGORY_FCY_AT"));
				if(rs.getString("ASSET_CATEGORY_FCY")!=null)
					assetTypeVb.setAssetCategoryFcy(rs.getString("ASSET_CATEGORY_FCY"));
				assetTypeVb.setAssetStatusNt(rs.getInt("ASSET_TYPE_STATUS_NT"));
				assetTypeVb.setAssetStatus(rs.getInt("ASSET_TYPE_STATUS"));
				assetTypeVb.setDbStatus(rs.getInt("ASSET_TYPE_STATUS"));
				assetTypeVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				assetTypeVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				assetTypeVb.setMaker(rs.getLong("MAKER"));
				assetTypeVb.setVerifier(rs.getLong("VERIFIER"));
				assetTypeVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				assetTypeVb.setDateCreation(rs.getString("DATE_CREATION"));
				assetTypeVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return assetTypeVb;
			}
		};
		return mapper;
	}
	
	
	public List<AssetTypeVb> getQueryPopupResults(AssetTypeVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.ASSET_TYPE," +
				" TAppr.ASSET_TYPE_DESCRIPTION, TAppr.GL_ENRICH_ID,(SELECT Gl_Enrich_Description FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID=TAPPR.GL_ENRICH_ID) GL_DESC," +
				" TAppr.ASSET_CATEGORY_LCY_AT,TAppr.ASSET_CATEGORY_LCY,TAppr.ASSET_CATEGORY_FCY_AT,TAppr.ASSET_CATEGORY_FCY,"+
				" TAppr.ASSET_TYPE_STATUS_NT,TAppr.ASSET_TYPE_STATUS," +
				" TAppr.MAKER,TAppr.VERIFIER,TAppr.RECORD_INDICATOR_NT," +
				" TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.INTERNAL_STATUS" +
				" From ASSET_TYPES TAppr");
		String strWhereNotExists = new String("Not Exists (Select 'X' From ASSET_TYPE_PEND TPend Where TPend.ASSET_TYPE = TAppr.ASSET_TYPE AND TPend.GL_ENRICH_ID=TAppr.GL_ENRICH_ID)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.ASSET_TYPE," +
				" TPend.ASSET_TYPE_DESCRIPTION, TPend.GL_ENRICH_ID,(SELECT Gl_Enrich_Description FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID=TPend.GL_ENRICH_ID) GL_DESC," +
				" TPend.ASSET_CATEGORY_LCY_AT,TPend.ASSET_CATEGORY_LCY,TPend.ASSET_CATEGORY_FCY_AT,TPend.ASSET_CATEGORY_FCY,"+
				" TPend.ASSET_TYPE_STATUS_NT,TPend.ASSET_TYPE_STATUS," +
				" TPend.MAKER,TPend.VERIFIER,TPend.RECORD_INDICATOR_NT," +
				" TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TPend.INTERNAL_STATUS" +
				" From ASSET_TYPE_PEND TPend ");
		try
		{
			if (ValidationUtil.isValid(dObj.getAssettype())){
				params.addElement("%" + dObj.getAssettype().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ASSET_TYPE) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ASSET_TYPE) LIKE ?", strBufPending);
			}		
			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getDescription())){
				params.addElement("%" + dObj.getDescription().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.ASSET_TYPE_DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.ASSET_TYPE_DESCRIPTION) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAssetCategory()) && !"-1".equalsIgnoreCase(dObj.getAssetCategory()))
			{
				params.addElement( dObj.getAssetCategory());
				CommonUtils.addToQuery("TAppr.ASSET_CATEGORY_LCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ASSET_CATEGORY_LCY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getAssetCategoryFcy()) && !"-1".equalsIgnoreCase(dObj.getAssetCategoryFcy()))
			{
				params.addElement( dObj.getAssetCategoryFcy());
				CommonUtils.addToQuery("TAppr.ASSET_CATEGORY_FCY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ASSET_CATEGORY_FCY = ?", strBufPending);
			}
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getAssetStatus() != -1){
				params.addElement(new Integer(dObj.getAssetStatus()));
				CommonUtils.addToQuery("TAppr.ASSET_TYPE_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ASSET_TYPE_STATUS = ?", strBufPending);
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
			String orderBy=" Order By ASSET_TYPE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params,getQueryPopupMapper());
			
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
	public List<AssetTypeVb> getQueryResults(AssetTypeVb dObj, int intStatus){
		setServiceDefaults();
		List<AssetTypeVb> collTemp = null;
		final int intKeyFieldsCount = 2;
		String strQueryAppr = new String("Select TAppr.ASSET_TYPE," +
				" TAppr.ASSET_TYPE_DESCRIPTION, TAppr.GL_ENRICH_ID,(SELECT Gl_Enrich_Description FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID=TAPPR.GL_ENRICH_ID) GL_DESC," +
				" TAppr.ASSET_CATEGORY_LCY_AT,TAppr.ASSET_CATEGORY_LCY,TAppr.ASSET_CATEGORY_FCY_AT,TAppr.ASSET_CATEGORY_FCY,"+
				" TAppr.ASSET_TYPE_STATUS_NT,TAppr.ASSET_TYPE_STATUS," +
				" TAppr.MAKER,TAppr.VERIFIER,TAppr.RECORD_INDICATOR_NT," +
				" TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.INTERNAL_STATUS" +
				" From ASSET_TYPES TAppr " + 
				" Where TAppr.ASSET_TYPE = ? AND TAppr.GL_ENRICH_ID = ? ");
			String strQueryPend = new String("Select TPend.ASSET_TYPE," +
				" TPend.ASSET_TYPE_DESCRIPTION, TPend.GL_ENRICH_ID,(SELECT Gl_Enrich_Description FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID=TPend.GL_ENRICH_ID) GL_DESC," +
				" TPend.ASSET_CATEGORY_LCY_AT,TPend.ASSET_CATEGORY_LCY,TPend.ASSET_CATEGORY_FCY_AT,TPend.ASSET_CATEGORY_FCY,"+
				" TPend.ASSET_TYPE_STATUS_NT,TPend.ASSET_TYPE_STATUS," +
				" TPend.MAKER,TPend.VERIFIER,TPend.RECORD_INDICATOR_NT," +
				" TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TPend.INTERNAL_STATUS" +
				" From ASSET_TYPE_PEND TPend " + 
				" Where TPend.ASSET_TYPE = ? AND TPend.GL_ENRICH_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getAssettype());
		objParams[1] = new String(dObj.getGlEnrichId());
		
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
	protected List<AssetTypeVb> selectApprovedRecord(AssetTypeVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<AssetTypeVb> doSelectPendingRecord(AssetTypeVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(AssetTypeVb records){return records.getAssetStatus();}
	@Override
	protected void setStatus(AssetTypeVb vObject,int status){vObject.setAssetStatus(status);}
	@Override
	protected int doInsertionAppr(AssetTypeVb vObject){
		String query = "Insert Into ASSET_TYPES(ASSET_TYPE,"
				+ "ASSET_TYPE_DESCRIPTION,"
				+ "GL_ENRICH_ID,"
				+ "ASSET_CATEGORY_LCY_AT,"
				+ "ASSET_CATEGORY_LCY,"
				+ "ASSET_CATEGORY_FCY_AT,"
				+ "ASSET_CATEGORY_FCY,"+
			"ASSET_TYPE_STATUS_NT,"
			+ " ASSET_TYPE_STATUS, "
			+ "RECORD_INDICATOR_NT,"
			+ " RECORD_INDICATOR,"
			+ " MAKER, "
			+ "VERIFIER,"
			+ " INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED,"
			+ " DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ? , ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getAssettype(),vObject.getDescription(),vObject.getGlEnrichId(),vObject.getAssetCategoryAt(),
				vObject.getAssetCategory(), vObject.getAssetCategoryFcyAt(), vObject.getAssetCategoryFcy(),vObject.getAssetStatusNt(),vObject.getAssetStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(AssetTypeVb vObject){
		String query = "Insert Into ASSET_TYPE_PEND(ASSET_TYPE,ASSET_TYPE_DESCRIPTION,GL_ENRICH_ID,ASSET_CATEGORY_LCY_AT,ASSET_CATEGORY_LCY,ASSET_CATEGORY_FCY_AT,ASSET_CATEGORY_FCY,"+
				"ASSET_TYPE_STATUS_NT, ASSET_TYPE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
				"DATE_LAST_MODIFIED, DATE_CREATION) "+
				"Values (?, ?, ?, ?, ?, ?, ? , ?, ?,?, ?, ?, ?, ?, GetDate(), GetDate())";
			Object[] args = {vObject.getAssettype(),vObject.getDescription(),vObject.getGlEnrichId(),vObject.getAssetCategoryAt(), vObject.getAssetCategory(),
					vObject.getAssetCategoryFcyAt(), vObject.getAssetCategoryFcy(),vObject.getAssetStatusNt(),vObject.getAssetStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};  
			return getJdbcTemplate().update(query,args); 
	}
	@Override
	protected int doInsertionPendWithDc(AssetTypeVb vObject){
		String query = "Insert Into ASSET_TYPE_PEND(ASSET_TYPE,ASSET_TYPE_DESCRIPTION,GL_ENRICH_ID,ASSET_CATEGORY_LCY_AT,ASSET_CATEGORY_LCY,ASSET_CATEGORY_FCY_AT,ASSET_CATEGORY_FCY,"+
				"ASSET_TYPE_STATUS_NT, ASSET_TYPE_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
				"DATE_LAST_MODIFIED, DATE_CREATION) "+
				"Values (?, ?, ?, ?, ?, ?, ? , ?, ?,?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getAssettype(),vObject.getDescription(),vObject.getGlEnrichId(),vObject.getAssetCategoryAt(), vObject.getAssetCategory(),
				vObject.getAssetCategoryFcyAt(), vObject.getAssetCategoryFcy(),vObject.getAssetStatusNt(),vObject.getAssetStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(AssetTypeVb vObject){
		String query = "Update ASSET_TYPES Set ASSET_TYPE_DESCRIPTION = ?, ASSET_CATEGORY_LCY = ?,ASSET_CATEGORY_FCY = ?,"+
		    "ASSET_TYPE_STATUS_NT = ?, ASSET_TYPE_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where ASSET_TYPE = ? AND GL_ENRICH_ID = ? ";
		Object[] args = {vObject.getDescription(), vObject.getAssetCategory(),vObject.getAssetCategoryFcy(),vObject.getAssetStatusNt(),vObject.getAssetStatus(),
			    vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			    vObject.getInternalStatus(), vObject.getAssettype(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(AssetTypeVb vObject){
		String query = "Update ASSET_TYPE_PEND Set ASSET_TYPE_DESCRIPTION = ?, ASSET_CATEGORY_LCY = ?,ASSET_CATEGORY_FCY = ?,"+
			    "ASSET_TYPE_STATUS_NT = ?, ASSET_TYPE_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
				"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where ASSET_TYPE = ? AND GL_ENRICH_ID = ? ";
			Object[] args = {vObject.getDescription(), vObject.getAssetCategory(),vObject.getAssetCategoryFcy(),vObject.getAssetStatusNt(),vObject.getAssetStatus(),
				    vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
				    vObject.getInternalStatus(), vObject.getAssettype(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(AssetTypeVb vObject){
		String query = "Delete From ASSET_TYPES Where ASSET_TYPE = ? AND GL_ENRICH_ID = ? ";
		Object[] args = {vObject.getAssettype(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(AssetTypeVb vObject){
		String query = "Delete From ASSET_TYPE_PEND Where ASSET_TYPE = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getAssettype(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(AssetTypeVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "ASSET_TYPE:" + vObject.getAssettype();
			strErrMsg =  strErrMsg + ",GL_ENRICH_ID:" + vObject.getGlEnrichId();
			// Now concatenate the error message that has been sent
			if ("Approve".equalsIgnoreCase(strOperation))
				strErrMsg = strErrMsg + " failed during approve Operation. Bulk Approval aborted !!";
			else
				strErrMsg = strErrMsg + " failed during reject Operation. Bulk Rejection aborted !!";
		}catch(Exception ex){
			strErrorDesc = ex.getMessage();
			strErrMsg = strErrMsg + strErrorDesc;
			logger.error(strErrMsg, ex);
		}
		// Return back the error message string
		return strErrMsg;
	}
	@Override
	protected String getAuditString(AssetTypeVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getAssettype() != null && !vObject.getAssettype().equalsIgnoreCase(""))
				strAudit.append(vObject.getAssettype().trim());
			else
				strAudit.append("NULL");
				strAudit.append("!|#");
	
			if(vObject.getDescription() != null && !vObject.getDescription().equalsIgnoreCase(""))
				strAudit.append(vObject.getDescription().trim());
			else
				strAudit.append("NULL");
				strAudit.append("!|#");
			
				strAudit.append(vObject.getAssetCategoryAt());
				strAudit.append("!|#");
			if(vObject.getAssetCategory() != null && !vObject.getAssetCategory().equalsIgnoreCase(""))
				strAudit.append(vObject.getAssetCategory().trim());
			else
				strAudit.append("NULL");
				strAudit.append("!|#");
			if(vObject.getGlEnrichId() != null && !vObject.getGlEnrichId().equalsIgnoreCase(""))
				strAudit.append(vObject.getGlEnrichId().trim());
			else
				strAudit.append("NULL");
				strAudit.append("!|#");
				strAudit.append(vObject.getAssetStatusNt());
				strAudit.append("!|#");
				strAudit.append(vObject.getAssetStatus());
				strAudit.append("!|#");
				strAudit.append(vObject.getRecordIndicatorNt());
				strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1)
				vObject.setRecordIndicator(0);
				strAudit.append(vObject.getRecordIndicator());
				strAudit.append("!|#");
				strAudit.append(vObject.getMaker());
				strAudit.append("!|#");
				strAudit.append(vObject.getVerifier());
				strAudit.append("!|#");
				strAudit.append(vObject.getInternalStatus());
				strAudit.append("!|#");
			if(vObject.getDateLastModified() != null  && !vObject.getDateLastModified().equalsIgnoreCase(""))
				strAudit.append(vObject.getDateLastModified().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
	
			if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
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
		serviceName = "AssetType";
		serviceDesc = CommonUtils.getResourceManger().getString("assetType");
		tableName = "ASSET_TYPES";
		childTableName = "ASSET_TYPES";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}