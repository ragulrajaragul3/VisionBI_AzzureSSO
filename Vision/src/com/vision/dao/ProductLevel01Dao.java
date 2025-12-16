package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.vb.ProductLevelVb;

public class ProductLevel01Dao extends AbstractDao<ProductLevelVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductLevelVb productLevel01Vb = new ProductLevelVb();
				productLevel01Vb.setProductCurrentLevel(rs.getString("PRODUCT_LEVEL_01"));
				productLevel01Vb.setProductCurrentLevelDesc(rs.getString("PRODUCT_LEVEL_01_DESC"));
				productLevel01Vb.setProductNextLevel(rs.getString("PRODUCT_LEVEL_02"));
				productLevel01Vb.setProductNextLevelDesc(rs.getString("PRODUCT_LEVEL_02_DESC"));
				productLevel01Vb.setProductLevelStatusNt(rs.getInt("PRODUCT_LEVEL_STATUS_NT"));
				
				productLevel01Vb.setProductLevelStatus(rs.getInt("PRODUCT_LEVEL_STATUS"));
				productLevel01Vb.setDbStatus(rs.getInt("PRODUCT_LEVEL_STATUS"));
				productLevel01Vb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				productLevel01Vb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				productLevel01Vb.setMaker(rs.getInt("MAKER"));
				productLevel01Vb.setVerifier(rs.getInt("VERIFIER"));
				productLevel01Vb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				productLevel01Vb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				productLevel01Vb.setDateCreation(rs.getString("DATE_CREATION"));
				return productLevel01Vb;
			}
		};
		return mapper;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ProductLevelVb productLevel01Vb = new ProductLevelVb();
				productLevel01Vb.setProductCurrentLevel(rs.getString("PRODUCT_LEVEL_01"));
				productLevel01Vb.setProductNextLevel(rs.getString("PRODUCT_LEVEL_02"));
				return productLevel01Vb;
			}
		};
		return mapper;
	}	
	public List<ProductLevelVb> getQueryPopupResults(ProductLevelVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.PRODUCT_LEVEL_01, TAppr.PRODUCT_LEVEL_02 " + 
			" From PRODUCT_LEVEL_01 TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From PRODUCT_LEVEL_01_PEND TPend Where " + 
			"TAppr.PRODUCT_LEVEL_01 = TPend.PRODUCT_LEVEL_01)");

		StringBuffer strBufPending = new StringBuffer("Select Distinct TPend.PRODUCT_LEVEL_01, TPend.PRODUCT_LEVEL_02 " + 
			" From PRODUCT_LEVEL_01_PEND TPend ");

		try
		{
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
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error(((strBufApprove==null)? "strBufApprove is null":strBufApprove.toString()));
			logger.error("UNION");
			logger.error(((strBufPending==null)? "strBufPending is Null":strBufPending.toString()));

			if (params != null)
				for(int i=0 ; i< params.size(); i++)
					logger.error("objParams[" + i + "]" + params.get(i).toString());
			return null;
		}

		String orderBy = " Order By PRODUCT_LEVEL_01 ";
		return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
	}
	public List<ProductLevelVb> getQueryResults(ProductLevelVb dObj, int intStatus){
		setServiceDefaults();
		List<ProductLevelVb> collTemp = null;
		final int intKeyFieldsCount = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.PRODUCT_LEVEL_01,(Select PRODUCT_ATTR_DESCRIPTION  From product_attributes Where PRODUCT_ATTRIBUTE = TAppr.PRODUCT_LEVEL_01) as PRODUCT_LEVEL_01_DESC," +
			"TAppr.PRODUCT_LEVEL_02,(Select PRODUCT_ATTR_DESCRIPTION  From product_attributes Where PRODUCT_ATTRIBUTE = TAppr.PRODUCT_LEVEL_02) as PRODUCT_LEVEL_02_DESC," + 
			"TAppr.PRODUCT_LEVEL_STATUS_NT,TAppr.PRODUCT_LEVEL_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_LEVEL_01 TAppr " + 
			"Where TAppr.PRODUCT_LEVEL_01 = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.PRODUCT_LEVEL_01,(Select PRODUCT_ATTR_DESCRIPTION  From product_attributes Where PRODUCT_ATTRIBUTE = TPend.PRODUCT_LEVEL_01) as PRODUCT_LEVEL_01_DESC," +
			"TPend.PRODUCT_LEVEL_02,(Select PRODUCT_ATTR_DESCRIPTION  From product_attributes Where PRODUCT_ATTRIBUTE = TPend.PRODUCT_LEVEL_02) as PRODUCT_LEVEL_02_DESC," + 
			"TPend.PRODUCT_LEVEL_STATUS_NT,TPend.PRODUCT_LEVEL_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From PRODUCT_LEVEL_01_PEND TPend " + 
			"Where TPend.PRODUCT_LEVEL_01 = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getProductCurrentLevel());	//[PRODUCT_LEVEL_01]
		try
		{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getMapper());
			}
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	@Override
	protected List<ProductLevelVb> selectApprovedRecord(ProductLevelVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<ProductLevelVb> doSelectPendingRecord(ProductLevelVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}

	@Override
	protected void setServiceDefaults(){
		serviceName = "ProductLevel01";
		serviceDesc = CommonUtils.getResourceManger().getString("productLevel");
		tableName = "PRODUCT_LEVEL_01";
		childTableName = "PRODUCT_LEVEL_01";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	@Override
	protected int getStatus(ProductLevelVb records){return records.getProductLevelStatus();}

	@Override
	protected void setStatus(ProductLevelVb vObject,int status){vObject.setProductLevelStatus(status);}

	@Override
	protected int doInsertionAppr(ProductLevelVb vObject){
		String query = "Insert Into PRODUCT_LEVEL_01( " + 
		"PRODUCT_LEVEL_01, PRODUCT_LEVEL_02, PRODUCT_LEVEL_STATUS_NT, PRODUCT_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProductCurrentLevel(), vObject.getProductNextLevel(), vObject.getProductLevelStatusNt(),
			 vObject.getProductLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(ProductLevelVb vObject){
		String query = "Insert Into PRODUCT_LEVEL_01_PEND( " + 
		"PRODUCT_LEVEL_01, PRODUCT_LEVEL_02, PRODUCT_LEVEL_STATUS_NT, PRODUCT_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProductCurrentLevel(), vObject.getProductNextLevel(), vObject.getProductLevelStatusNt(),
			 vObject.getProductLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(ProductLevelVb vObject){
		String query = "Insert Into PRODUCT_LEVEL_01_UPL( " + 
		"PRODUCT_LEVEL_01, PRODUCT_LEVEL_02, PRODUCT_LEVEL_STATUS_NT, PRODUCT_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";

		Object args[] = {vObject.getProductCurrentLevel(), vObject.getProductNextLevel(), vObject.getProductLevelStatusNt(),
			 vObject.getProductLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(ProductLevelVb vObject){
		String query = "Insert Into PRODUCT_LEVEL_01_PEND( " + 
		"PRODUCT_LEVEL_01, PRODUCT_LEVEL_02, PRODUCT_LEVEL_STATUS_NT, PRODUCT_LEVEL_STATUS, " + 
			" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, " + 
			" DATE_CREATION) " + 
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(),  " + 
			"CONVERT(datetime, ?, 103))";

		Object args[] = {vObject.getProductCurrentLevel(), vObject.getProductNextLevel(), vObject.getProductLevelStatusNt(), 
			 vObject.getProductLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), 
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(ProductLevelVb vObject){
		String query = "Update PRODUCT_LEVEL_01 Set " + 
		"PRODUCT_LEVEL_02 = ?, PRODUCT_LEVEL_STATUS_NT = ?, PRODUCT_LEVEL_STATUS = ?, RECORD_INDICATOR_NT = ?, " + 
		" RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where PRODUCT_LEVEL_01 = ? ";

		Object args[] = {vObject.getProductNextLevel(), vObject.getProductLevelStatusNt(),
		 vObject.getProductLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
		 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getProductCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(ProductLevelVb vObject){
		String query = "Update PRODUCT_LEVEL_01_PEND Set " + 
		"PRODUCT_LEVEL_02 = ?, PRODUCT_LEVEL_STATUS_NT = ?, PRODUCT_LEVEL_STATUS = ?, RECORD_INDICATOR_NT = ?," +
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		"Where PRODUCT_LEVEL_01 = ? ";

		Object args[] = {vObject.getProductNextLevel(), vObject.getProductLevelStatusNt(), 
		vObject.getProductLevelStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),  
		vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), 
		vObject.getProductCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(ProductLevelVb vObject){
		String query = "Delete From PRODUCT_LEVEL_01 Where " + 
		"PRODUCT_LEVEL_01 = ? " ;

		Object args[] = {vObject.getProductCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(ProductLevelVb vObject){
		String query = "Delete From PRODUCT_LEVEL_01_PEND Where " + 
		"PRODUCT_LEVEL_01 = ? " ;

		Object args[] = {vObject.getProductCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}

	public int deleteUplRecord(ProductLevelVb vObject){
		String query = "Delete From PRODUCT_LEVEL_01_UPL Where " + 
		"PRODUCT_LEVEL_01 = ? " ;

		Object args[] = {vObject.getProductCurrentLevel()};

		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected String frameErrorMessage(ProductLevelVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " PRODUCT_LEVEL_01:" + vObject.getProductCurrentLevel();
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
	protected String getAuditString(ProductLevelVb vObject)
	{
		StringBuffer strAudit = new StringBuffer("");
		try
		{
			if(vObject.getProductCurrentLevel() != null)
				strAudit.append(vObject.getProductCurrentLevel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getProductNextLevel() != null)
				strAudit.append(vObject.getProductNextLevel().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getProductLevelStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getProductLevelStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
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

}
