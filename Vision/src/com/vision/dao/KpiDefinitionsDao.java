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
import com.vision.vb.KpiDefinitionsVb;

public class KpiDefinitionsDao extends AbstractDao<KpiDefinitionsVb> {
	
	
	protected RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KpiDefinitionsVb kpiDefinitionsVb = new KpiDefinitionsVb();
				kpiDefinitionsVb.setCountry(rs.getString("COUNTRY"));
				kpiDefinitionsVb.setLeBook(rs.getString("LE_BOOK"));
				kpiDefinitionsVb.setKPIId(rs.getString("KPI_ID"));
				kpiDefinitionsVb.setKPIIdDesc(rs.getString("DESCRIPTION"));
				kpiDefinitionsVb.setDefaultWeightage(rs.getString("DEFAULT_WEIGHTAGE"));
				kpiDefinitionsVb.setTypeAt(rs.getInt("KPI_TYPE_AT"));
				kpiDefinitionsVb.setType(rs.getString("KPI_TYPE"));
				kpiDefinitionsVb.setQuery1(rs.getString("QUERY"));
				kpiDefinitionsVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
				kpiDefinitionsVb.setKPIStatusNt(rs.getInt("KPI_STATUS_NT"));
				kpiDefinitionsVb.setKPIStatus(rs.getInt("KPI_STATUS"));
				kpiDefinitionsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiDefinitionsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiDefinitionsVb.setMaker(rs.getLong("MAKER"));
				kpiDefinitionsVb.setVerifier(rs.getLong("VERIFIER"));
				kpiDefinitionsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiDefinitionsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiDefinitionsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiDefinitionsVb.setCategory(rs.getInt("CATEGORY"));
				kpiDefinitionsVb.setSubCategory(rs.getInt("SUB_CATEGORY"));
				kpiDefinitionsVb.setBudgetQuery(rs.getString("BUDGET_QUERY"));
				return kpiDefinitionsVb;
			}
		};
		return mapper;
	}
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				KpiDefinitionsVb kpiDefinitionsVb = new KpiDefinitionsVb();
				kpiDefinitionsVb.setCountry(rs.getString("COUNTRY"));
				kpiDefinitionsVb.setLeBook(rs.getString("LE_BOOK"));
				kpiDefinitionsVb.setKPIId(rs.getString("KPI_ID"));
				kpiDefinitionsVb.setKPIIdDesc(rs.getString("DESCRIPTION"));
				if(rs.getString("DEFAULT_WEIGHTAGE") != null){
					kpiDefinitionsVb.setDefaultWeightage(rs.getString("DEFAULT_WEIGHTAGE"));
				}else{
					kpiDefinitionsVb.setDefaultWeightage("");
				}
				kpiDefinitionsVb.setTypeAt(rs.getInt("KPI_TYPE_AT"));
				kpiDefinitionsVb.setType(rs.getString("KPI_TYPE"));
				if(rs.getString("QUERY") != null){
					kpiDefinitionsVb.setQuery1(rs.getString("QUERY"));
				}else{
					kpiDefinitionsVb.setQuery1("");
				}
				if(rs.getString("RATING_TEMPLATE_ID")!=null){
					kpiDefinitionsVb.setTemplateId(rs.getString("RATING_TEMPLATE_ID"));
					kpiDefinitionsVb.setTemplateDesc(rs.getString("RATING_TEMPLATE_DESCRIPTION"));
				}else{
					kpiDefinitionsVb.setTemplateId("");
					kpiDefinitionsVb.setTemplateDesc("");
				}
				kpiDefinitionsVb.setKPIStatusNt(rs.getInt("KPI_STATUS_NT"));
				kpiDefinitionsVb.setKPIStatus(rs.getInt("KPI_STATUS"));
				kpiDefinitionsVb.setDbStatus(rs.getInt("KPI_STATUS"));
				kpiDefinitionsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				kpiDefinitionsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				kpiDefinitionsVb.setMaker(rs.getLong("MAKER"));
				kpiDefinitionsVb.setVerifier(rs.getLong("VERIFIER"));
				kpiDefinitionsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				kpiDefinitionsVb.setDateCreation(rs.getString("DATE_CREATION"));
				kpiDefinitionsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				kpiDefinitionsVb.setCategory(rs.getInt("CATEGORY"));
				kpiDefinitionsVb.setSubCategory(rs.getInt("SUB_CATEGORY"));
				if(rs.getString("BUDGET_QUERY") != null){
					kpiDefinitionsVb.setBudgetQuery(rs.getString("BUDGET_QUERY"));
				}else{
					kpiDefinitionsVb.setBudgetQuery("");
				}
				return kpiDefinitionsVb;
			}
		};
		return mapper;
	}
	
	
	public List<KpiDefinitionsVb> getQueryPopupResults(KpiDefinitionsVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.KPI_ID," +
				"TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.DESCRIPTION, RTRIM(LTRIM(format((TAppr.DEFAULT_WEIGHTAGE),'N2'))) DEFAULT_WEIGHTAGE, TAppr.KPI_TYPE_AT,TAppr.KPI_TYPE,(TAppr.QUERY) QUERY,"+
				"TAppr.RATING_TEMPLATE_ID,(TAppr.BUDGET_QUERY) BUDGET_QUERY,TAppr.CATEGORY_NT,TAppr.CATEGORY,TAppr.SUB_CATEGORY_NT,TAppr.SUB_CATEGORY,"+
				"TAppr.KPI_STATUS_NT,TAppr.KPI_STATUS," +
				"TAppr.MAKER,TAppr.VERIFIER,TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.INTERNAL_STATUS" +
				" From KPI_DEFINITIONS TAppr");
		String strWhereNotExists = new String("Not Exists (Select 'X' From KPI_DEFINITIONS_PEND TPend Where TPend.KPI_ID = TAppr.KPI_ID AND TPend.COUNTRY=TAppr.COUNTRY AND TPend.LE_BOOK=TAppr.LE_BOOK)");
		StringBuffer strBufPending = new StringBuffer("Select TPend.KPI_ID," +
				"TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.DESCRIPTION, RTRIM(LTRIM(format((TPend.DEFAULT_WEIGHTAGE),'N2'))) DEFAULT_WEIGHTAGE,TPend.KPI_TYPE_AT,TPend.KPI_TYPE,(TPend.QUERY) QUERY,"+
				"TPend.RATING_TEMPLATE_ID,(TPend.BUDGET_QUERY) BUDGET_QUERY,TPend.CATEGORY_NT,TPend.CATEGORY,TPend.SUB_CATEGORY_NT,TPend.SUB_CATEGORY,"+
				"TPend.KPI_STATUS_NT, TPend.KPI_STATUS," +
				"TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From KPI_DEFINITIONS_PEND TPend ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement( dObj.getCountry().toUpperCase() );
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}

			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement( dObj.getLeBook().toUpperCase() );
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getKPIId())){
				params.addElement("%" + dObj.getKPIId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.KPI_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.KPI_ID) LIKE ?", strBufPending);
			} 
			if (ValidationUtil.isValid(dObj.getKPIIdDesc())){
				params.addElement("%" + dObj.getKPIIdDesc().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.DESCRIPTION) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.DESCRIPTION) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getDefaultWeightage())){
				params.addElement(dObj.getDefaultWeightage());
				CommonUtils.addToQuery("TAppr.DEFAULT_WEIGHTAGE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEFAULT_WEIGHTAGE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getType()) && !"-1".equalsIgnoreCase(dObj.getType()))
			{
				params.addElement( dObj.getType());
				CommonUtils.addToQuery("TAppr.KPI_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KPI_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTemplateId())){
				params.addElement("%" + dObj.getTemplateId().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.RATING_TEMPLATE_ID) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.RATING_TEMPLATE_ID) LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getQuery1())){
				params.addElement("%" + dObj.getQuery1().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.QUERY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.QUERY) LIKE ?", strBufPending);
			} 	
			//check if the column [VARIABLE_STATUS] should be included in the query
			if (dObj.getKPIStatus() != -1){
				params.addElement(new Integer(dObj.getKPIStatus()));
				CommonUtils.addToQuery("TAppr.KPI_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.KPI_STATUS = ?", strBufPending);
			}
			if (dObj.getCategory() != -1){
				params.addElement(new Integer(dObj.getCategory()));
				CommonUtils.addToQuery("TAppr.CATEGORY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CATEGORY = ?", strBufPending);
			}
			if (dObj.getSubCategory() != -1){
				params.addElement(new Integer(dObj.getSubCategory()));
				CommonUtils.addToQuery("TAppr.SUB_CATEGORY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SUB_CATEGORY = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBudgetQuery())){
				params.addElement("%" + dObj.getBudgetQuery().toUpperCase() + "%");
				CommonUtils.addToQuery("UPPER(TAppr.BUDGET_QUERY) LIKE ?", strBufApprove);
				CommonUtils.addToQuery("UPPER(TPend.BUDGET_QUERY) LIKE ?", strBufPending);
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
			String orderBy=" Order By KPI_ID ";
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
	public List<KpiDefinitionsVb> getQueryResults(KpiDefinitionsVb dObj, int intStatus){
		setServiceDefaults();
		List<KpiDefinitionsVb> collTemp = null;
		final int intKeyFieldsCount = 3;
		String strQueryAppr = new String("Select TAppr.KPI_ID," +
				"TAppr.COUNTRY, TAppr.LE_BOOK," +
				"TAppr.DESCRIPTION, RTRIM(LTRIM(format((TAppr.DEFAULT_WEIGHTAGE),'N2'))) DEFAULT_WEIGHTAGE,TAppr.KPI_TYPE_AT,TAppr.KPI_TYPE,(TAppr.QUERY) QUERY,"+
				"TAppr.RATING_TEMPLATE_ID,(Select DESCRIPTION from KPI_RATING_TEMPLATE where RATING_TEMPLATE_ID = TAppr.RATING_TEMPLATE_ID ) AS RATING_TEMPLATE_DESCRIPTION ,"+
				" TAppr.KPI_STATUS_NT, TAppr.KPI_STATUS,(TAppr.BUDGET_QUERY) BUDGET_QUERY,TAppr.CATEGORY_NT,TAppr.CATEGORY," +
				"TAppr.SUB_CATEGORY_NT,TAppr.SUB_CATEGORY,TAppr.MAKER, TAppr.VERIFIER, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TAppr.INTERNAL_STATUS" +
				" From KPI_DEFINITIONS TAppr " + 
				"Where TAppr.KPI_ID = ? AND TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ?");
			String strQueryPend = new String("Select TPend.KPI_ID," +
				"TPend.COUNTRY, TPend.LE_BOOK," +
				"TPend.DESCRIPTION, RTRIM(LTRIM(format((TPend.DEFAULT_WEIGHTAGE),'N2'))) DEFAULT_WEIGHTAGE, TPend.KPI_TYPE_AT,TPend.KPI_TYPE,(TPend.QUERY) QUERY,"+
				"TPend.RATING_TEMPLATE_ID,(Select DESCRIPTION from KPI_RATING_TEMPLATE where RATING_TEMPLATE_ID = TPend.RATING_TEMPLATE_ID ) AS RATING_TEMPLATE_DESCRIPTION, "+
				"TPend.KPI_STATUS_NT, TPend.KPI_STATUS,(TPend.BUDGET_QUERY) BUDGET_QUERY,TPend.CATEGORY_NT,TPend.CATEGORY," +
				"TPend.SUB_CATEGORY_NT,TPend.SUB_CATEGORY,TPend.MAKER, TPend.VERIFIER, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, TPend.INTERNAL_STATUS" +
				" From KPI_DEFINITIONS_PEND TPend " + 
				"Where TPend.KPI_ID = ? AND TPend.COUNTRY = ? AND TPend.LE_BOOK = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getKPIId());
		objParams[1] = new String(dObj.getCountry());
		objParams[2] = new String(dObj.getLeBook());
		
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
	protected List<KpiDefinitionsVb> selectApprovedRecord(KpiDefinitionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<KpiDefinitionsVb> doSelectPendingRecord(KpiDefinitionsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(KpiDefinitionsVb records){return records.getKPIStatus();}
	@Override
	protected void setStatus(KpiDefinitionsVb vObject,int status){vObject.setKPIStatus(status);}
	@Override
	protected int doInsertionAppr(KpiDefinitionsVb vObject){
		String query = "Insert Into KPI_DEFINITIONS(KPI_ID,COUNTRY,LE_BOOK,DESCRIPTION, DEFAULT_WEIGHTAGE,KPI_TYPE_AT,KPI_TYPE,"+
		    "QUERY, RATING_TEMPLATE_ID,CATEGORY_NT,CATEGORY,SUB_CATEGORY_NT,SUB_CATEGORY,BUDGET_QUERY,"+
			"KPI_STATUS_NT, KPI_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ? , ?, ?,?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook(),vObject.getKPIIdDesc(), vObject.getDefaultWeightage(),
			vObject.getTypeAt(), vObject.getType(),vObject.getQuery1(),
			vObject.getTemplateId(),vObject.getCategoryNt(),vObject.getCategory(),vObject.getSubCategoryNt(),vObject.getSubCategory(),
			vObject.getBudgetQuery(),vObject.getKPIStatusNt(),vObject.getKPIStatus(), 
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(KpiDefinitionsVb vObject){
		String query = "Insert Into KPI_DEFINITIONS_PEND(KPI_ID,COUNTRY,LE_BOOK,DESCRIPTION, DEFAULT_WEIGHTAGE,KPI_TYPE_AT, KPI_TYPE,"+
		    "QUERY, RATING_TEMPLATE_ID,CATEGORY_NT,CATEGORY,SUB_CATEGORY_NT,SUB_CATEGORY,BUDGET_QUERY,"+
			"KPI_STATUS_NT, KPI_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
			"DATE_LAST_MODIFIED, DATE_CREATION) "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object[] args = {vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook(),vObject.getKPIIdDesc(), vObject.getDefaultWeightage(),
				vObject.getTypeAt(), vObject.getType(),vObject.getQuery1(),
				vObject.getTemplateId(),vObject.getCategoryNt(),vObject.getCategory(),vObject.getSubCategoryNt(),vObject.getSubCategory(),
				vObject.getBudgetQuery(),vObject.getKPIStatusNt(),vObject.getKPIStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()}; 
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(KpiDefinitionsVb vObject){
		String query = "Insert Into KPI_DEFINITIONS_PEND(KPI_ID,COUNTRY,LE_BOOK,DESCRIPTION, DEFAULT_WEIGHTAGE,KPI_TYPE_AT, KPI_TYPE,"+
	    "QUERY, RATING_TEMPLATE_ID,CATEGORY_NT,CATEGORY,SUB_CATEGORY_NT,SUB_CATEGORY,BUDGET_QUERY,"+
		"KPI_STATUS_NT, KPI_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, "+
		"DATE_LAST_MODIFIED, DATE_CREATION)  "+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook(),vObject.getKPIIdDesc(), vObject.getDefaultWeightage(),
				vObject.getTypeAt(), vObject.getType(),vObject.getQuery1(),
				vObject.getTemplateId(),vObject.getCategoryNt(),vObject.getCategory(),vObject.getSubCategoryNt(),vObject.getSubCategory(),
				vObject.getBudgetQuery(),vObject.getKPIStatusNt(),vObject.getKPIStatus(), 
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(KpiDefinitionsVb vObject){
		String query = "Update KPI_DEFINITIONS Set DESCRIPTION = ?, DEFAULT_WEIGHTAGE = ?, KPI_TYPE_AT = ?, KPI_TYPE = ?, "+
			"QUERY = ?, RATING_TEMPLATE_ID = ?,CATEGORY_NT = ?,CATEGORY = ?, SUB_CATEGORY_NT = ?,SUB_CATEGORY = ?, BUDGET_QUERY = ?,"+
		    "KPI_STATUS_NT = ?, KPI_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getKPIIdDesc(), vObject.getDefaultWeightage(), vObject.getTypeAt(), vObject.getType(),vObject.getQuery1(),
				vObject.getTemplateId(),vObject.getCategoryNt(),vObject.getCategory(),vObject.getSubCategoryNt(),vObject.getSubCategory(),
				vObject.getBudgetQuery(),vObject.getKPIStatusNt(),vObject.getKPIStatus(),
			    vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(), vObject.getVerifier(),
			    vObject.getInternalStatus(), vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(KpiDefinitionsVb vObject){
		String query = "Update KPI_DEFINITIONS_PEND Set DESCRIPTION = ?, DEFAULT_WEIGHTAGE = ?, KPI_TYPE_AT = ?, KPI_TYPE = ?, "+
		"QUERY = ?, RATING_TEMPLATE_ID = ?,CATEGORY_NT = ?,CATEGORY = ?, SUB_CATEGORY_NT = ?,SUB_CATEGORY = ?, BUDGET_QUERY = ?,"+
	    "KPI_STATUS_NT = ?, KPI_STATUS = ?, RECORD_INDICATOR_NT = ?,"+
		"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, DATE_LAST_MODIFIED = GetDate(), INTERNAL_STATUS = ? Where KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getKPIIdDesc(), vObject.getDefaultWeightage(),vObject.getTypeAt(),vObject.getType(),vObject.getQuery1(),
				vObject.getTemplateId(),vObject.getCategoryNt(),vObject.getCategory(),vObject.getSubCategoryNt(),vObject.getSubCategory(),
				vObject.getBudgetQuery(),vObject.getKPIStatusNt(),vObject.getKPIStatus(),
			    vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),vObject.getVerifier(),
			    vObject.getInternalStatus(),vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doDeleteAppr(KpiDefinitionsVb vObject){
		String query = "Delete From KPI_DEFINITIONS Where KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(KpiDefinitionsVb vObject){
		String query = "Delete From KPI_DEFINITIONS_PEND Where KPI_ID = ? AND COUNTRY = ? AND LE_BOOK = ?";
		Object[] args = {vObject.getKPIId(),vObject.getCountry(),vObject.getLeBook()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(KpiDefinitionsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",KPI_ID:" + vObject.getKPIId();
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
	protected String getAuditString(KpiDefinitionsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
		try
		{
		if(vObject.getCountry() != null && !vObject.getCountry().equalsIgnoreCase(""))
		strAudit.append(vObject.getCountry().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getLeBook() != null && !vObject.getLeBook().equalsIgnoreCase(""))
		strAudit.append(vObject.getLeBook().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKPIId() != null && !vObject.getKPIId().equalsIgnoreCase(""))
		strAudit.append(vObject.getKPIId().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getKPIIdDesc() != null && !vObject.getKPIIdDesc().equalsIgnoreCase(""))
		strAudit.append(vObject.getKPIIdDesc().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getTypeAt());
		strAudit.append("!|#");
		if(vObject.getType() != null && !vObject.getType().equalsIgnoreCase(""))
		strAudit.append(vObject.getType().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getTemplateId() != null && !vObject.getTemplateId().equalsIgnoreCase(""))
		strAudit.append(vObject.getTemplateId().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getQuery1() != null && !vObject.getQuery1().equalsIgnoreCase(""))
		strAudit.append(vObject.getQuery1().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getKPIStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getKPIStatus());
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
		if(vObject.getDefaultWeightage() != null && !vObject.getDefaultWeightage().equalsIgnoreCase(""))
			strAudit.append(vObject.getDefaultWeightage().trim());
		else
		strAudit.append("NULL");
		strAudit.append("!|#");
		strAudit.append(vObject.getCategoryNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getCategory());
		strAudit.append("!|#");
		strAudit.append(vObject.getSubCategoryNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSubCategory());
		strAudit.append("!|#");
		if(vObject.getBudgetQuery() != null && !vObject.getBudgetQuery().equalsIgnoreCase(""))
			strAudit.append(vObject.getBudgetQuery().trim());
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
		serviceName = "KpiDefinitions";
		serviceDesc = CommonUtils.getResourceManger().getString("kpiDefinitions");
		tableName = "KPI_DEFINITIONS";
		childTableName = "KPI_DEFINITIONS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}