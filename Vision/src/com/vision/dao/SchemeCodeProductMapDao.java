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
import com.vision.vb.SchemeCodeProductMapVb;
public class SchemeCodeProductMapDao extends AbstractDao<SchemeCodeProductMapVb>{
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SchemeCodeProductMapVb schemeCodeProductMapVb = new SchemeCodeProductMapVb();
				schemeCodeProductMapVb.setCountry(rs.getString("COUNTRY"));
				schemeCodeProductMapVb.setLeBook(rs.getString("LE_BOOK"));
				schemeCodeProductMapVb.setProductDr(rs.getString("PRODUCT_DR"));
				schemeCodeProductMapVb.setProductCr(rs.getString("PRODUCT_CR"));
				schemeCodeProductMapVb.setSchemeCodeAt(rs.getInt("SCHEME_CODE_AT"));
				schemeCodeProductMapVb.setSchemeCode(rs.getString("SCHEME_CODE"));
				schemeCodeProductMapVb.setSchemeProductMapStatusNt(rs.getInt("MAPPING_STATUS_NT"));
				schemeCodeProductMapVb.setSchemeProductMapStatus(rs.getInt("MAPPING_STATUS"));
				schemeCodeProductMapVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				schemeCodeProductMapVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				schemeCodeProductMapVb.setMaker(rs.getInt("MAKER"));
				schemeCodeProductMapVb.setVerifier(rs.getInt("VERIFIER"));
				schemeCodeProductMapVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				schemeCodeProductMapVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				schemeCodeProductMapVb.setDateCreation(rs.getString("DATE_CREATION"));
				return schemeCodeProductMapVb;
			}
		};
		return mapper;
	}
	private RowMapper getQueryMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				SchemeCodeProductMapVb schemeCodeProductMapVb = new SchemeCodeProductMapVb();
				schemeCodeProductMapVb.setCountry(rs.getString("COUNTRY"));
				schemeCodeProductMapVb.setLeBook(rs.getString("LE_BOOK"));
				schemeCodeProductMapVb.setProductDr(rs.getString("PRODUCT_DR"));
				schemeCodeProductMapVb.setProductCr(rs.getString("PRODUCT_CR"));
				schemeCodeProductMapVb.setSchemeCodeAt(rs.getInt("SCHEME_CODE_AT"));
				schemeCodeProductMapVb.setSchemeCode(rs.getString("SCHEME_CODE"));
				schemeCodeProductMapVb.setSchemeProductMapStatusNt(rs.getInt("MAPPING_STATUS_NT"));
				schemeCodeProductMapVb.setSchemeProductMapStatus(rs.getInt("MAPPING_STATUS"));
				schemeCodeProductMapVb.setDbStatus(rs.getInt("MAPPING_STATUS"));
				schemeCodeProductMapVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				schemeCodeProductMapVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				schemeCodeProductMapVb.setMaker(rs.getInt("MAKER"));
				schemeCodeProductMapVb.setVerifier(rs.getInt("VERIFIER"));
				schemeCodeProductMapVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				schemeCodeProductMapVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				schemeCodeProductMapVb.setDateCreation(rs.getString("DATE_CREATION"));
				schemeCodeProductMapVb.setProductDrDesc(rs.getString("PRODUCT_DR_DESC"));
				schemeCodeProductMapVb.setProductCrDesc(rs.getString("PRODUCT_CR_DESC"));
				return schemeCodeProductMapVb;
			}
		};
		return mapper;
		}
			
		public List<SchemeCodeProductMapVb> getQueryPopupResults(SchemeCodeProductMapVb dObj){
		
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK,TAppr.SCHEME_CODE,TAppr.SCHEME_CODE_AT," +
				"TAppr.PRODUCT_DR,TAppr.PRODUCT_CR,TAppr.MAPPING_STATUS_NT,TAppr.MAPPING_STATUS," +
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER,TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED,'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION,'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.INTERNAL_STATUS" +
				" From SCHEME_PRODUCT_MAPPINGS TAppr");
		String strWhereNotExists = new String( "Not Exists (Select 'X' From SCHEME_PRODUCT_MAPPINGS_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.SCHEME_CODE = TAppr.SCHEME_CODE) ");		
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK,TPend.SCHEME_CODE,TPend.SCHEME_CODE_AT," +
				"TPend.PRODUCT_DR,TPend.PRODUCT_CR,TPend.MAPPING_STATUS_NT,TPend.MAPPING_STATUS," +
				"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR," +
				"TPend.MAKER,TPend.VERIFIER," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TPend.INTERNAL_STATUS" +
				" From SCHEME_PRODUCT_MAPPINGS_PEND TPend ");
		try
		{
			
			//check if the column [VARIABLE_STATUS] should be included in the query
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
			//check if the column [VALUE] should be included in the query
			if (ValidationUtil.isValid(dObj.getSchemeCode()) && !"-1".equalsIgnoreCase(dObj.getSchemeCode()))
			{
				params.addElement("%" + dObj.getSchemeCode().toUpperCase() + "%");
				CommonUtils.addToQuery("TAppr.SCHEME_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SCHEME_CODE LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductDr()))
			{
				params.addElement("%" + dObj.getProductDr()+ "%");
				CommonUtils.addToQuery("TAppr.PRODUCT_DR LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_DR LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getProductCr()))
			{
				params.addElement("%" + dObj.getProductCr()+ "%");
				CommonUtils.addToQuery("TAppr.PRODUCT_CR LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT_CR LIKE ?", strBufPending);
			}
			if (dObj.getSchemeProductMapStatus()!=-1)
			{
				params.addElement(dObj.getSchemeProductMapStatus());
				CommonUtils.addToQuery("TAppr.MAPPING_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAPPING_STATUS = ?", strBufPending);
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
			String orderBy=" Order By COUNTRY,LE_BOOK,SCHEME_CODE ";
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
public List<SchemeCodeProductMapVb> getQueryResults(SchemeCodeProductMapVb dObj, int intStatus){
	List<SchemeCodeProductMapVb> collTemp = null;
	final int intKeyFieldsCount = 3;
	setServiceDefaults();
	String strQueryAppr = new String("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK,TAppr.SCHEME_CODE,TAppr.SCHEME_CODE_AT," +
				"TAppr.MAPPING_STATUS_NT,TAppr.MAPPING_STATUS," +
				"TAppr.PRODUCT_DR,(SELECT Product_Description FROM PRODUCT_CODES WHERE PRODUCT=TAppr.PRODUCT_DR) AS PRODUCT_DR_DESC," +
				"TAppr.PRODUCT_CR,(SELECT Product_Description FROM PRODUCT_CODES WHERE PRODUCT=TAppr.PRODUCT_CR) AS PRODUCT_CR_DESC," +
				"TAppr.RECORD_INDICATOR_NT,TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER,TAppr.VERIFIER," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TAppr.INTERNAL_STATUS" +
				" From SCHEME_PRODUCT_MAPPINGS TAppr "+
		"Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.SCHEME_CODE = ? ");
	
	String strQueryPend = new String("Select TPend.COUNTRY," +
			"TPend.LE_BOOK,TPend.SCHEME_CODE,TPend.SCHEME_CODE_AT," +
			"TPend.MAPPING_STATUS_NT,TPend.MAPPING_STATUS," +
			"TPend.PRODUCT_DR,(SELECT Product_Description FROM PRODUCT_CODES WHERE PRODUCT=TPend.PRODUCT_DR) AS PRODUCT_DR_DESC," +
			"TPend.PRODUCT_CR,(SELECT Product_Description FROM PRODUCT_CODES WHERE PRODUCT=TPend.PRODUCT_CR) AS PRODUCT_CR_DESC," +
			"TPend.RECORD_INDICATOR_NT,TPend.RECORD_INDICATOR," +
			"TPend.MAKER,TPend.VERIFIER," +
			"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,TPend.INTERNAL_STATUS" +
			" From SCHEME_PRODUCT_MAPPINGS_PEND TPend "+
	"Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.SCHEME_CODE = ? ");
	
	Object objParams[] = new Object[intKeyFieldsCount];
	objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
	objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
	objParams[2] = new String(dObj.getSchemeCode());//[SCHEME_CODE]
	
	try
	{if(!dObj.isVerificationRequired()){intStatus =0;}
		if(intStatus == 0)
		{
			logger.info("Executing approved query");
			collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getQueryMapper());
		}else{
			logger.info("Executing pending query");
			collTemp = getJdbcTemplate().query(strQueryPend.toString(),objParams,getQueryMapper());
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
protected List<SchemeCodeProductMapVb> selectApprovedRecord(SchemeCodeProductMapVb vObject){
	return getQueryResults(vObject, Constants.STATUS_ZERO);
}
@Override
protected List<SchemeCodeProductMapVb> doSelectPendingRecord(SchemeCodeProductMapVb vObject){
	return getQueryResults(vObject, Constants.STATUS_PENDING);
}
@Override
protected int getStatus(SchemeCodeProductMapVb records){return records.getSchemeProductMapStatus();}
@Override
protected void setStatus(SchemeCodeProductMapVb vObject,int status){vObject.setSchemeProductMapStatus(status);
}
@Override
protected int doInsertionAppr(SchemeCodeProductMapVb vObject){
	String query = "Insert Into SCHEME_PRODUCT_MAPPINGS(COUNTRY,LE_BOOK,SCHEME_CODE_AT,SCHEME_CODE,PRODUCT_DR,PRODUCT_CR,"+
					"MAPPING_STATUS_NT,MAPPING_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,"+
				"RECORD_INDICATOR_NT,RECORD_INDICATOR)"+
				"Values (?,?,?,?,?,?,?,?,?,?,?,GetDate(),GetDate(),?,?)";
	
	Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCodeAt(),
			vObject.getSchemeCode(),vObject.getProductDr(),vObject.getProductCr(),
			vObject.getSchemeProductMapStatusNt(),vObject.getSchemeProductMapStatus(),vObject.getMaker(),vObject.getVerifier(),
			vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};
			return getJdbcTemplate().update(query,args);
}
@Override
protected int doInsertionPend(SchemeCodeProductMapVb vObject){
	String query = "Insert Into SCHEME_PRODUCT_MAPPINGS_PEND(COUNTRY,LE_BOOK,SCHEME_CODE_AT,SCHEME_CODE,PRODUCT_DR,PRODUCT_CR,"+
					"MAPPING_STATUS_NT,MAPPING_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,DATE_LAST_MODIFIED,DATE_CREATION,"+
				"RECORD_INDICATOR_NT,RECORD_INDICATOR)"+
				"Values (?,?,?,?,?,?,?,?,?,?,?,GetDate(),GetDate(),?,?)";
	
	Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCodeAt(),
			vObject.getSchemeCode(),vObject.getProductDr(),vObject.getProductCr(),
			vObject.getSchemeProductMapStatusNt(),vObject.getSchemeProductMapStatus(),vObject.getMaker(),vObject.getVerifier(),
			vObject.getInternalStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator()};
			return getJdbcTemplate().update(query,args);
}
@Override
protected int doInsertionPendWithDc(SchemeCodeProductMapVb vObject){
	String query = "Insert Into SCHEME_PRODUCT_MAPPINGS_PEND(COUNTRY,LE_BOOK,SCHEME_CODE_AT,SCHEME_CODE,PRODUCT_DR,PRODUCT_CR,"+
				"MAPPING_STATUS_NT,MAPPING_STATUS,MAKER,VERIFIER,INTERNAL_STATUS,"+
				"DATE_LAST_MODIFIED,DATE_CREATION,RECORD_INDICATOR_NT,RECORD_INDICATOR)"+
				"Values (?,?,?,?,?,?,?,?,?,?,?,GetDate(),CONVERT(datetime, ?, 103),?,?)";
	
	Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCodeAt(),vObject.getSchemeCode(),
			vObject.getProductDr(),vObject.getProductCr(),
			vObject.getSchemeProductMapStatusNt(),vObject.getSchemeProductMapStatus(),vObject.getMaker(),vObject.getVerifier(),
			vObject.getInternalStatus(),vObject.getDateCreation(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),};
	return getJdbcTemplate().update(query,args);
}
protected int doUpdateAppr(SchemeCodeProductMapVb vObject){
	String query = "Update SCHEME_PRODUCT_MAPPINGS set SCHEME_CODE_AT=?,PRODUCT_DR = ?,PRODUCT_CR = ?,"+
				"MAPPING_STATUS_NT=?,MAPPING_STATUS=?,MAKER=?,VERIFIER=?,INTERNAL_STATUS = ?,"+
				"DATE_LAST_MODIFIED=GetDate(),RECORD_INDICATOR_NT=?,RECORD_INDICATOR=?"+
				" Where COUNTRY=? AND LE_BOOK=? AND SCHEME_CODE=?";
	Object[] args = {vObject.getSchemeCodeAt(),vObject.getProductDr(),vObject.getProductCr(),vObject.getSchemeProductMapStatusNt(),vObject.getSchemeProductMapStatus(),
					vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
					vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
					vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCode()};
	return getJdbcTemplate().update(query,args);
}
protected int doUpdatePend(SchemeCodeProductMapVb vObject){
	String query = "Update SCHEME_PRODUCT_MAPPINGS_PEND set SCHEME_CODE_AT=?,PRODUCT_DR = ?,PRODUCT_CR = ?,"+
				"MAPPING_STATUS_NT=?,MAPPING_STATUS=?,MAKER=?,VERIFIER=?,INTERNAL_STATUS = ?,"+
				"DATE_LAST_MODIFIED=GetDate(),RECORD_INDICATOR_NT=?,RECORD_INDICATOR=?"+
				" Where COUNTRY=? AND LE_BOOK=? AND SCHEME_CODE=?";
	Object[] args = {vObject.getSchemeCodeAt(),vObject.getProductDr(),vObject.getProductCr(),vObject.getSchemeProductMapStatusNt(),vObject.getSchemeProductMapStatus(),
					vObject.getMaker(),vObject.getVerifier(),vObject.getInternalStatus(),
					vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),
					vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCode()};
return getJdbcTemplate().update(query,args);
}
@Override
protected int doDeleteAppr(SchemeCodeProductMapVb vObject){
	String query = "Delete From SCHEME_PRODUCT_MAPPINGS Where COUNTRY=? AND LE_BOOK=? AND SCHEME_CODE=? ";
	Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCode()};
	return getJdbcTemplate().update(query,args);
}
@Override
protected int deletePendingRecord(SchemeCodeProductMapVb vObject){
	String query = "Delete From SCHEME_PRODUCT_MAPPINGS_PEND Where COUNTRY=? AND LE_BOOK=? AND SCHEME_CODE=? ";
	Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSchemeCode()};
	return getJdbcTemplate().update(query,args);
}
@Override
protected String frameErrorMessage(SchemeCodeProductMapVb vObject, String strOperation){
	// specify all the key fields and their values first
	String strErrMsg = new String("");
	try{
		strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
		strErrMsg =  strErrMsg + "LE_BOOK:" + vObject.getLeBook();
		strErrMsg =  strErrMsg + "SCHEME_CODE:" + vObject.getSchemeCode();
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
protected String getAuditString(SchemeCodeProductMapVb vObject){
	StringBuffer strAudit = new StringBuffer("");
	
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
		strAudit.append(vObject.getSchemeCodeAt());
		strAudit.append("!|#");
		if(vObject.getSchemeCode() != null && !vObject.getSchemeCode().equalsIgnoreCase(""))
			strAudit.append(vObject.getSchemeCode().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getProductDr() != null && !vObject.getProductDr().equalsIgnoreCase(""))
			strAudit.append(vObject.getProductDr().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		if(vObject.getProductCr() != null && !vObject.getProductCr().equalsIgnoreCase(""))
				strAudit.append(vObject.getProductCr().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		
		strAudit.append(vObject.getSchemeProductMapStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getSchemeProductMapStatus());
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
		if(vObject.getDateLastModified() != null && !vObject.getDateLastModified().equalsIgnoreCase("")){
			vObject.setDateLastModified(vObject.getDateLastModified().replaceAll("/", "-"));
			strAudit.append(vObject.getDateLastModified().trim());
		}else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getDateCreation() != null && !vObject.getDateCreation().equalsIgnoreCase(""))
			strAudit.append(vObject.getDateCreation().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");
		return strAudit.toString();

	}
@Override
protected void setServiceDefaults(){
	serviceName = "SchemeCodeProductMap";
	serviceDesc = CommonUtils.getResourceManger().getString("schemeCodeProductMap");
	tableName = "SCHEME_PRODUCT_MAPPINGS";
	childTableName = "SCHEME_PRODUCT_MAPPINGS";
	intCurrentUserId = SessionContextHolder.getContext().getVisionId();
}

	
	
}