package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.DBPAccountsDlyVb;

public class DBPAccountsDlyDao extends AbstractDao<DBPAccountsDlyVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPAccountsDlyVb dbpAccountsVb = new DBPAccountsDlyVb();
				dbpAccountsVb.setCountry(rs.getString("COUNTRY"));
				dbpAccountsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpAccountsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpAccountsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				dbpAccountsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpAccountsVb.setErrorDescription(dbpAccountsVb.getErrorDescription().replaceAll("\"", ""));
				dbpAccountsVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpAccountsVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPAccountsDlyVb dbpAccountsVb = new DBPAccountsDlyVb();
				dbpAccountsVb.setAccountNo(rst.getString("ID"));
				dbpAccountsVb.setAccountName(rst.getString("NAME"));
				dbpAccountsVb.setOriginalvalue(rst.getString("ORIGINAL_VALUE"));
				dbpAccountsVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpAccountsVb.setErrorCode(rst.getString("ERROR_CODE"));
				dbpAccountsVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
				dbpAccountsVb.setErrorDescription(dbpAccountsVb.getErrorDescription().replaceAll("\"", ""));
				dbpAccountsVb.setCountry(rst.getString("COUNTRY"));
				dbpAccountsVb.setLeBook(rst.getString("LE_BOOK"));
				if(rst.getString("ORG_DESCRIPTION") != null)
					dbpAccountsVb.setOriginalvalueDescription(rst.getString("ORG_DESCRIPTION"));
				else
					dbpAccountsVb.setOriginalvalueDescription("");
				dbpAccountsVb.setStatus(rst.getString("STATUS"));				
				return dbpAccountsVb;
			}
		};
		return mapper;
	}
	public RowMapper getMapperQuery(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPAccountsDlyVb accountsVb = new DBPAccountsDlyVb();
				accountsVb.setCountry(rs.getString("COUNTRY"));
				accountsVb.setLeBook(rs.getString("LE_BOOK"));
				accountsVb.setAccountNo(rs.getString("ACCOUNT_NO"));
				return accountsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPAccountsDlyVb dbpAccountsVb = new DBPAccountsDlyVb();
				dbpAccountsVb.setCountry(rs.getString("COUNTRY"));
				dbpAccountsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpAccountsVb.setAccountNo(rs.getString("ACCOUNT_NO"));				
				dbpAccountsVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpAccountsVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
				dbpAccountsVb.setErrorDescription(dbpAccountsVb.getErrorDescription().replaceAll("\"", ""));
				dbpAccountsVb.setOriginalvalue(rs.getString("ORIGINAL_VALUE"));
				dbpAccountsVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpAccountsVb;
			}
		};
		return mapper;
	}	
	public RowMapper getDbpAccountsMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPAccountsDlyVb dbpAccountsVb = new DBPAccountsDlyVb();
				dbpAccountsVb.setCountry(rs.getString("COUNTRY"));
				dbpAccountsVb.setLeBook(rs.getString("LE_BOOK"));
				dbpAccountsVb.setAccountNo(rs.getString("ACCOUNT_NO"));
				dbpAccountsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				dbpAccountsVb.setCurrency(rs.getString("CURRENCY"));
				dbpAccountsVb.setAccountName(rs.getString("ACCOUNT_NAME"));
				dbpAccountsVb.setVisionGl(rs.getString("VISION_GL"));
				dbpAccountsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				dbpAccountsVb.setInterestBasisNt(rs.getInt("INTEREST_BASIS_NT"));
				dbpAccountsVb.setInterestBasisDr(rs.getInt("INTEREST_BASIS_DR"));
				dbpAccountsVb.setInterestBasisCr(rs.getInt("INTEREST_BASIS_CR"));
				if(rs.getString("INTEREST_RATE_DR")!= null){
					dbpAccountsVb.setInterestRateDr((rs.getString("INTEREST_RATE_DR")));
				}else{
					dbpAccountsVb.setInterestRateDr("");
				}
				if(rs.getString("INTEREST_RATE_CR")!= null){
					dbpAccountsVb.setInterestRateCr((rs.getString("INTEREST_RATE_CR")));
				}else{
					dbpAccountsVb.setInterestRateCr("");
				}
				dbpAccountsVb.setPoolCode(rs.getString("POOL_CODE"));
				if(rs.getString("INTERNAL_ACID")!= null){
					dbpAccountsVb.setInternalAcid((rs.getString("INTERNAL_ACID")));
				}else{
					dbpAccountsVb.setInternalAcid("");
				}
				if(rs.getString("CREDIT_LINE")!= null){
					dbpAccountsVb.setCreditLine((rs.getString("CREDIT_LINE")));
				}else{
					dbpAccountsVb.setCreditLine("");
				}
				dbpAccountsVb.setSalesAcquisitionChannelAt(rs.getInt("SALES_ACQUISITION_CHANNEL_AT"));
				if(rs.getString("SALES_ACQUISITION_CHANNEL") != null){
					dbpAccountsVb.setSalesAcquisitionChannel(rs.getString("SALES_ACQUISITION_CHANNEL"));
				}else{
					dbpAccountsVb.setSalesAcquisitionChannel("");
				}
				if(rs.getString("MARKETING_CAMPAIGN") != null){
					dbpAccountsVb.setMarketingCampaign(rs.getString("MARKETING_CAMPAIGN"));
				}else{
					dbpAccountsVb.setMarketingCampaign("");	
				}
				if(rs.getString("CROSSSALE_REFER_ID") != null){
					dbpAccountsVb.setCrosssaleReferId(rs.getString("CROSSSALE_REFER_ID"));
				}else{
					dbpAccountsVb.setCrosssaleReferId("");	
				}
				dbpAccountsVb.setCustomerTieringAt(rs.getInt("CUSTOMER_TIERING_AT"));
				if(rs.getString("CUSTOMER_TIERING") != null){
					dbpAccountsVb.setCustomerTiering(rs.getString("CUSTOMER_TIERING"));
				}else{
					dbpAccountsVb.setCustomerTiering("");
				}				
				dbpAccountsVb.setAccrualStatusNt(rs.getInt("ACCRUAL_STATUS_NT"));
				dbpAccountsVb.setAccrualStatus(rs.getInt("ACCRUAL_STATUS"));
				if(rs.getString("ACCRUAL_STATUS_DATE")!=null)
					dbpAccountsVb.setAccrualStatusDate(rs.getString("ACCRUAL_STATUS_DATE"));
				else
					dbpAccountsVb.setAccrualStatusDate("");
				if(rs.getString("ACCOUNT_ACCRUAL_FLAG") != null){
					dbpAccountsVb.setAccountAccrualFlag(rs.getString("ACCOUNT_ACCRUAL_FLAG"));
				}else{
					dbpAccountsVb.setAccountAccrualFlag("");
				}
				if(rs.getString("ACCOUNT_ACCRUAL_LIMIT_DATE") != null)
					dbpAccountsVb.setAccountAccrualLimitDate(rs.getString("ACCOUNT_ACCRUAL_LIMIT_DATE"));
				else
					dbpAccountsVb.setAccountAccrualLimitDate("");
				dbpAccountsVb.setAccountTypeAt(rs.getInt("ACCOUNT_TYPE_AT"));
				if(rs.getString("ACCOUNT_TYPE") != null){
					dbpAccountsVb.setAccountType(rs.getString("ACCOUNT_TYPE"));
				}else{
					dbpAccountsVb.setAccountType("");
				}				
				dbpAccountsVb.setAccountAttribute1At(rs.getInt("ACCOUNT_ATTRIBUTE_1_AT"));
				dbpAccountsVb.setAccountAttribute2At(rs.getInt("ACCOUNT_ATTRIBUTE_2_AT"));
				dbpAccountsVb.setAccountAttribute3At(rs.getInt("ACCOUNT_ATTRIBUTE_3_AT"));
				if(rs.getString("ACCOUNT_ATTRIBUTE_1") != null){
					dbpAccountsVb.setAccountAttribute1(rs.getString("ACCOUNT_ATTRIBUTE_1"));
				}else{
					dbpAccountsVb.setAccountAttribute1("");
				}
				if(rs.getString("ACCOUNT_ATTRIBUTE_2") != null){
					dbpAccountsVb.setAccountAttribute2(rs.getString("ACCOUNT_ATTRIBUTE_2"));
				}else{
					dbpAccountsVb.setAccountAttribute2("");
				}
				if(rs.getString("ACCOUNT_ATTRIBUTE_3") != null){
					dbpAccountsVb.setAccountAttribute3(rs.getString("ACCOUNT_ATTRIBUTE_3"));
				}else{
					dbpAccountsVb.setAccountAttribute3("");
				}
				dbpAccountsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				dbpAccountsVb.setGenericOfficeAccount(rs.getString("GENERIC_OFFICE_ACCOUNT"));
				if(rs.getString("OUC_START_POSITION") != null){
					dbpAccountsVb.setOucStartPosition(rs.getString("OUC_START_POSITION"));
				}else{
					dbpAccountsVb.setOucStartPosition("");
				}
				if(rs.getString("OUC_NUM_OF_CHAR") != null){
					dbpAccountsVb.setOucNumOfChar(rs.getString("OUC_NUM_OF_CHAR"));
				}else{
					dbpAccountsVb.setOucNumOfChar("");	
				}
				dbpAccountsVb.setAccountStatusNt(rs.getInt("ACCOUNT_STATUS_NT"));
				dbpAccountsVb.setAccountStatus(rs.getInt("ACCOUNT_STATUS"));
				dbpAccountsVb.setDbStatus(rs.getInt("ACCOUNT_STATUS"));
				dbpAccountsVb.setAccountStatusDate(rs.getString("ACCOUNT_STATUS_DATE"));
				dbpAccountsVb.setAccountOpenDate(rs.getString("ACCOUNT_OPEN_DATE"));
				dbpAccountsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				dbpAccountsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				dbpAccountsVb.setAccountIndicatorAt(rs.getInt("ACCOUNT_INDICATOR_AT"));
				dbpAccountsVb.setFreezeStatusAt(rs.getInt("FREEZE_STATUS_AT"));
				if(rs.getString("FREEZE_STATUS") != null){
					dbpAccountsVb.setFreezeStatus(rs.getString("FREEZE_STATUS"));
				}else{
					dbpAccountsVb.setFreezeStatus("");
				}				
				if(rs.getString("ACCOUNT_INDICATOR") != null){
					dbpAccountsVb.setAccountIndicator(rs.getString("ACCOUNT_INDICATOR"));
				}else{
					dbpAccountsVb.setAccountIndicator("");
				}				
				dbpAccountsVb.setVisionOuc(rs.getString("VISION_OUC"));
				dbpAccountsVb.setVisionSbuAT(rs.getInt("VISION_SBU_AT"));
				dbpAccountsVb.setVisionSbu(rs.getString("VISION_SBU"));
				dbpAccountsVb.setSchemeCodeAt(rs.getInt("SCHEME_CODE_AT"));
				if(rs.getString("SCHEME_CODE") != null){
					dbpAccountsVb.setSchemeCode(rs.getString("SCHEME_CODE"));
				}else{
					dbpAccountsVb.setSchemeCode("");
				}
				dbpAccountsVb.setCbOrgCode1At(rs.getInt("CB_ORG_CODE_1_AT"));
				if(rs.getString("CB_ORG_CODE_1") != null){
					dbpAccountsVb.setCbOrgCode1(rs.getString("CB_ORG_CODE_1"));
				}else{
					dbpAccountsVb.setCbOrgCode1("");
				}
				dbpAccountsVb.setCbOrgCode2At(rs.getInt("CB_ORG_CODE_2_AT"));
				if(rs.getString("CB_ORG_CODE_2") != null){
					dbpAccountsVb.setCbOrgCode2(rs.getString("CB_ORG_CODE_2"));
				}else{
					dbpAccountsVb.setCbOrgCode2("");
				}
				dbpAccountsVb.setCbOrgCode3At(rs.getInt("CB_ORG_CODE_3_AT"));
				if(rs.getString("CB_ORG_CODE_3") != null){
					dbpAccountsVb.setCbOrgCode3(rs.getString("CB_ORG_CODE_3"));
				}else{
					dbpAccountsVb.setCbOrgCode3("");
				}
				dbpAccountsVb.setMaker(rs.getLong("MAKER"));
				dbpAccountsVb.setVerifier(rs.getLong("VERIFIER"));
				dbpAccountsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				dbpAccountsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				dbpAccountsVb.setDateCreation(rs.getString("DATE_CREATION"));
				dbpAccountsVb.setCustomerName(rs.getString("CUSTOMER_ID_DESC"));
				dbpAccountsVb.setAccountOfficerName(rs.getString("ACCOUNT_OFFICER_DESC"));
				dbpAccountsVb.setAccountAccrualLimitDate(rs.getString("ACC_LIMIT_DATE"));
				dbpAccountsVb.setAccrualStatusDate(rs.getString("ACC_STATUS_DATE"));
				dbpAccountsVb.setAccountStatusDate(rs.getString("STATUS_DATE"));
				dbpAccountsVb.setAccountOpenDate(rs.getString("ACC_OPEN_DATE"));
				return dbpAccountsVb;
			}
		};
		return mapper;
	}	
	public List<DBPAccountsDlyVb> getQueryPopupResults(DBPAccountsDlyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.ERROR_CODE,A.COUNTRY,A.LE_BOOK,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES B WHERE B.ERROR_CODE = A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"+
			" COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM ACCOUNTS_DLY_ERRORS A ");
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
			if (ValidationUtil.isValid(dObj.getOriginalvalue()))
			{
				params.addElement("%" + dObj.getOriginalvalue().toUpperCase() + "%" );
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
	public List<DBPAccountsDlyVb> getQueryResults(DBPAccountsDlyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("074".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE C.CUSTOMER_ID= B.ORIGINAL_VALUE AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK =C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B " 
					+"WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND B.ERROR_CODE = '074'");
		}
		else if ("032".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT CCY_DESCRIPTION FROM CURRENCIES C WHERE B.ORIGINAL_VALUE = C.CURRENCY) AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS "
					+"FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK = B.LE_BOOK "
					+"AND B.ERROR_CODE = '032'");
		}
		else if ("170".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION, "
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT GL_DESCRIPTION FROM GL_CODES C WHERE B.ORIGINAL_VALUE = C.VISION_GL AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK =C.LE_BOOK) AS ORG_DESCRIPTION, "
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND B.ERROR_CODE = '170'");
		}
		else if ("222".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT AO_NAME FROM ACCOUNT_OFFICERS C WHERE B.ORIGINAL_VALUE = C.ACCOUNT_OFFICER AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK =C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND B.ERROR_CODE = '222'");
		}
		else if ("008-IBD".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.NUM_SUB_TAB AND C.NUM_TAB=6) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B " 
					+"WHERE B.ACCOUNT_NO=A.ACCOUNT_NO AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.ERROR_CODE ='008-IBD'");
		}
		else if ("008-IBC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT NUM_SUBTAB_DESCRIPTION FROM NUM_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.NUM_SUB_TAB AND C.NUM_TAB=6) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B " 
					+"WHERE B.ACCOUNT_NO=A.ACCOUNT_NO AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.ERROR_CODE ='008-IBC'");
			
		}
		else if ("155".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES C WHERE B.ORIGINAL_VALUE = C.POOL_CODE AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK =C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK =B.LE_BOOK AND B.ERROR_CODE = '155'");
		}
		else if ("253".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("	SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE, (SELECT DESCRIPTION FROM CREDIT_LINES C WHERE C.CREDIT_LINE=B.ORIGINAL_VALUE) AS ORG_DESCRIPTION, "
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B " 
					+"WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '253'");
		}
		else if ("005-SAC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=48) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-SAC'");
		}else if ("617".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE B.ORIGINAL_VALUE = C.VISION_OUC AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK =C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B " 
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND B.ERROR_CODE ='617'");
		}
		else if ("005-MSU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=3) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-MSU'");
			
		}
		else if ("005-ACT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=50) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-ACT'");
		}
		else if ("384".equalsIgnoreCase(dObj.getErrorCode()))
		{
					
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION," +
					 " B.DBP_STATUS,B.ORIGINAL_VALUE,'' AS ORG_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS"+ 
					 " FROM  ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "+
					 " WHERE A.ACCOUNT_NO = B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK =B.LE_BOOK  AND B.ERROR_CODE = '384'");
		}
		else if ("005-CUT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=47) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-CUT'");
			
		}
		else if ("005-AA1".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=34) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-AA1'");
		}
		else if ("005-AA2".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=35) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-AA2'");
		}
		else if ("005-AA3".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=36) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005-AA3'");
		}
		else if ("005_SCH".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=171) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005_SCH'");
		}
		else if ("005_CBOC1".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=172) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005_CBOC1'");
		}
		else if ("005_CBOC2".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=173) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005_CBOC2'");
		}else if ("005_CBOC3".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=174) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005_CBOC3'");
		}else if ("005_SECC".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=59) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005_SECC'");
		}else if ("005_SSECC".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB C WHERE B.ORIGINAL_VALUE = C.ALPHA_SUB_TAB AND C.ALPHA_TAB=60) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='005_SSECC'");
		}else if ("252".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS C WHERE B.ORIGINAL_VALUE = C.GL_ENRICH_ID) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B "
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE ='252'");
		}else if ("617_COUC".equalsIgnoreCase(dObj.getErrorCode())){
			strBufApprove  = new StringBuffer("SELECT DISTINCT A.ACCOUNT_NO AS ID,A.ACCOUNT_NAME AS NAME,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+"B.DBP_STATUS,B.ORIGINAL_VALUE,(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE B.ORIGINAL_VALUE = C.VISION_OUC AND B.COUNTRY=C.COUNTRY AND B.LE_BOOK =C.LE_BOOK) AS ORG_DESCRIPTION,"
					+"B.COUNTRY,B.LE_BOOK,A.ACCOUNT_STATUS AS STATUS FROM ACCOUNTS_DLY A, ACCOUNTS_DLY_ERRORS B " 
					+"WHERE A.ACCOUNT_NO=B.ACCOUNT_NO AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK  AND B.ERROR_CODE ='617_COUC'");
		}
		else{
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
			orderBy =" ORDER BY ID ";			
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
	public List<DBPAccountsDlyVb> getQueryResultsForErrors(DBPAccountsDlyVb dObj){

		List<DBPAccountsDlyVb> collTemp = null;
		String strQuery = new String("SELECT B.*,A.ACCOUNT_STATUS AS STATUS, (SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE " +
		"C.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION FROM ACCOUNTS_DLY A,ACCOUNTS_DLY_ERRORS B WHERE A.ACCOUNT_NO=B.ACCOUNT_NO " +
		"AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ACCOUNT_NO = '"+dObj.getAccountNo()+"' AND B.COUNTRY = '"+dObj.getCountry()+"' AND B.LE_BOOK ='"+dObj.getLeBook()+"'");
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
	public List<DBPAccountsDlyVb> getQueryResultsForAccountsDly(DBPAccountsDlyVb dObj){

		List<DBPAccountsDlyVb> collTemp = null;
		String strQuery = new String("SELECT A.*,"
			+"(SELECT AO_NAME FROM ACCOUNT_OFFICERS B WHERE A.ACCOUNT_OFFICER=B.ACCOUNT_OFFICER AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK) AS ACCOUNT_OFFICER_DESC,"
			+"(SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE A.CUSTOMER_ID=C.CUSTOMER_ID AND A.COUNTRY=C.COUNTRY AND A.LE_BOOK=C.LE_BOOK) AS CUSTOMER_ID_DESC,"
			+"Format(A.ACCOUNT_ACCRUAL_LIMIT_DATE, 'dd-MM-yyyy') AS ACC_LIMIT_DATE ,"
			+"Format(A.ACCRUAL_STATUS_DATE, 'dd-MM-yyyy') AS ACC_STATUS_DATE,"
			+"Format(A.ACCOUNT_STATUS_DATE, 'dd-MM-yyyy') AS STATUS_DATE,Format(A.ACCOUNT_OPEN_DATE, 'dd-MM-yyyy') AS ACC_OPEN_DATE "
			+"FROM ACCOUNTS_DLY A "
			+"WHERE A.ACCOUNT_NO = '"+dObj.getAccountNo()+"' AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK = '"+dObj.getLeBook()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpAccountsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForAccounts Exception :   ");
			return null;
		}
	}	
	@Override
	protected int doUpdateAppr(DBPAccountsDlyVb vObject){
		String query = "";
		if("005-MSU".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET VISION_SBU= '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-ACT".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET ACCOUNT_TYPE='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("617".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET VISION_OUC = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("253".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CREDIT_LINE = '"+vObject.getCorrectvalue()+"', DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-CUT".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CUSTOMER_TIERING='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-AA1".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET ACCOUNT_ATTRIBUTE_1='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-AA2".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET ACCOUNT_ATTRIBUTE_2='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-AA3".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET ACCOUNT_ATTRIBUTE_3='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("252".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET GL_ENRICH_ID='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("384".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET OUC_START_POSITION="+vObject.getCorrectvalue()+",DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("074".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CUSTOMER_ID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("032".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CURRENCY = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("170".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET VISION_GL = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("222".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET ACCOUNT_OFFICER = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("008-IBC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET INTEREST_BASIS_CR = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("008-IBD".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET INTEREST_BASIS_DR = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("155".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET POOL_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-SAC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET SALES_ACQUISITION_CHANNEL = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005_SCH".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET SCHEME_CODE='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005_CBOC1".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CB_ORG_CODE_1='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005_CBOC2".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CB_ORG_CODE_2='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005_CBOC3".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CB_ORG_CODE_3='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("617_COUC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET CUSTOMER_OUC = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005_SECC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET SECTOR_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005_SSECC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE ACCOUNTS_DLY SET SUB_SECTOR_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE ACCOUNT_NO ='"+vObject.getAccountNo()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}	
		
		return getJdbcTemplate().update(query);
	}
	public int getCountOfCustomers(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 3;
		String strQuery = new String("SELECT COUNT(1) FROM CUSTOMERS WHERE CUSTOMER_ID=? AND COUNTRY=? AND LE_BOOK=? AND CUSTOMER_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		objParams[1] =vObject.getCountry();
		objParams[2] =vObject.getLeBook();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}		
	}
	public int getCountOfCurrency(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM CURRENCIES WHERE CURRENCY=? AND CCY_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	
	public int getCountOfVisionGl(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 3;
		String strQuery = new String("SELECT COUNT(1) FROM GL_CODES WHERE VISION_GL=? AND COUNTRY=? AND LE_BOOK=? AND GL_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		objParams[1] =vObject.getCountry();
		objParams[2] =vObject.getLeBook();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	
	public int getCountOfAccountOfficers(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 3;
		String strQuery = new String("SELECT COUNT(1) FROM ACCOUNT_OFFICERS WHERE ACCOUNT_OFFICER=? AND COUNTRY=? AND LE_BOOK=? AND AO_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		objParams[1] =vObject.getCountry();
		objParams[2] =vObject.getLeBook();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}

	public int getCountOfInterestBasis(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM NUM_SUB_TAB WHERE NUM_TAB=6 AND NUM_SUB_TAB=? AND NUM_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfPoolCodes(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 3;
		String strQuery = new String("SELECT COUNT(1) FROM POOL_CODES WHERE POOL_CODE=? AND COUNTRY=? AND LE_BOOK=? AND POOL_CODE_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		objParams[1] =vObject.getCountry();
		objParams[2] =vObject.getLeBook();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}

	public int getCountOfSalesAcquisitionChl(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=48 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfVisionOuc(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM OUC_CODES WHERE VISION_OUC=? AND OUC_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfVisionSbu(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=3 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfAcoount_Type(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=50 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfUnmatchedValidation(String stQuery,String correctValue) {
		String strQuery = new String("SELECT COUNT(1) FROM (SELECT CASE WHEN SUBSTR(A.ACCOUNT_NO,"+correctValue+",A.OUC_NUM_OF_CHAR)=SUBSTR(A.VISION_OUC,7) THEN 1 ELSE 0 END AS X FROM ACCOUNTS_DLY A WHERE A.ACCOUNT_STATUS!=9 AND A.GENERIC_OFFICE_ACCOUNT ='Y' AND (A.COUNTRY,A.LE_BOOK,A.ACCOUNT_NO) IN ("+stQuery+")) GROUP BY X HAVING X=0");
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery);
		}
		catch(Exception ex)
		{
			return 1;
		}
	}
	public int getCountOfCustomer_Tiering(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=47 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfAccount_Attribute_1(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=34 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfAccount_Attribute_2(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=35 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfAccount_Attribute_3(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB=36 AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfCBOrgSchmeCode(DBPAccountsDlyVb vObject, int alphaValue) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB="+alphaValue+" AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfSectSubSectCode(DBPAccountsDlyVb vObject, int alphaValue) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB="+alphaValue+" AND ALPHA_SUB_TAB=? AND ALPHA_SUBTAB_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int getCountOfGl_Enrich_Id(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("SELECT COUNT(1) FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID=? AND GL_ENRICH_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int getCountOfOuc_Start_Position(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		String strQuery = new String("");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			return  getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode bulkUpdate(DBPAccountsDlyVb vObject) {
		int cnt=0;
		String updateQuery="";
		strCurrentOperation = "Modify";
		String andQuery="";
			String strQuery = "SELECT  COUNTRY,LE_BOOK,ACCOUNT_NO FROM ACCOUNTS_DLY_ERRORS WHERE " +
				"COUNTRY='"+vObject.getCountry()+"' AND LE_BOOK='"+vObject.getLeBook()+"' AND ERROR_CODE ='"+vObject.getErrorCode()+"'";
			
			if(vObject.getDbpStatus()!=null && !"".equals(vObject.getDbpStatus())){
				andQuery+=" AND DBP_STATUS ='"+vObject.getDbpStatus()+"'"; 	
			}
			
			if(vObject.getOriginalvalue()!=null && !"".equals(vObject.getOriginalvalue())){
				andQuery+=" AND ORIGINAL_VALUE ='"+vObject.getOriginalvalue()+"'"; 	
			}
			strQuery+=andQuery;
			if("074".equals(vObject.getErrorCode())){
		    	cnt =getCountOfCustomers(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET CUSTOMER_ID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
			}else if("032".equals(vObject.getErrorCode())){
		    	cnt =getCountOfCurrency(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET CURRENCY = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CURRENCIES]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
			}else if("170".equals(vObject.getErrorCode())){
		    	cnt =getCountOfVisionGl(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET VISION_GL = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [GL_CODES]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
				
			}
			else if("222".equals(vObject.getErrorCode())){
		    	cnt =getCountOfAccountOfficers(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET ACCOUNT_OFFICER = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ACCOUNT_OFFICERS]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}

			
			}else if("008-IBD".equals(vObject.getErrorCode())){
		    	cnt =getCountOfInterestBasis(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET INTEREST_BASIS_DR = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [NUM_SUB_TAB]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
			}else if("008-IBC".equals(vObject.getErrorCode())){
		    	cnt =getCountOfInterestBasis(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET INTEREST_BASIS_CR = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [NUM_SUB_TAB]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
			}else if("155".equals(vObject.getErrorCode())){
		    	cnt =getCountOfPoolCodes(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET POOL_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [POOL_CODES]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
			}else if("253".equals(vObject.getErrorCode())){
				updateQuery="UPDATE ACCOUNTS_DLY SET CREDIT_LINE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
			}else if("005-SAC".equals(vObject.getErrorCode())){
		    	cnt =getCountOfSalesAcquisitionChl(vObject);
	      		if (cnt>0)
	      		{
	      			updateQuery="UPDATE ACCOUNTS_DLY SET SALES_ACQUISITION_CHANNEL = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
	      		}else{
	      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
	      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
	      		}
			}else if("617".equals(vObject.getErrorCode())){
				cnt =getCountOfVisionOuc(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET VISION_OUC = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [OUC_CODES]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else if("005-MSU".equals(vObject.getErrorCode())){
				cnt =getCountOfVisionSbu(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET VISION_SBU= '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else if("005-ACT".equals(vObject.getErrorCode())){
				cnt =getCountOfAcoount_Type(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET ACCOUNT_TYPE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else if("384".equals(vObject.getErrorCode())){
	      		
				cnt= getCountOfUnmatchedValidation(strQuery,vObject.getCorrectvalue());
				
				if(cnt>0){//if Un Matched Validation records count > 0 terminate the process
					strErrorDesc="Un-Matched validation found for the Correct Value["+vObject.getCorrectvalue()+"]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}else
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET OUC_START_POSITION = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9 AND GENERIC_OFFICE_ACCOUNT ='Y'";
				}
			}
			else if("005-CUT".equals(vObject.getErrorCode())){
				cnt =getCountOfCustomer_Tiering(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET CUSTOMER_TIERING = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else if("005-AA1".equals(vObject.getErrorCode())){
				cnt =getCountOfAccount_Attribute_1(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET ACCOUNT_ATTRIBUTE_1 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else if("005-AA2".equals(vObject.getErrorCode())){
				cnt =getCountOfAccount_Attribute_2(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET ACCOUNT_ATTRIBUTE_2 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else if("005-AA3".equals(vObject.getErrorCode())){
				cnt =getCountOfAccount_Attribute_3(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET ACCOUNT_ATTRIBUTE_3 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("005_SCH".equals(vObject.getErrorCode())){
				cnt =getCountOfCBOrgSchmeCode(vObject,171);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET SCHEME_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("005_CBOC1".equals(vObject.getErrorCode())){
				cnt =getCountOfCBOrgSchmeCode(vObject,172);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET CB_ORG_CODE_1 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("005_CBOC2".equals(vObject.getErrorCode())){
				cnt =getCountOfCBOrgSchmeCode(vObject,173);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET CB_ORG_CODE_2 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("005_CBOC3".equals(vObject.getErrorCode())){
				cnt =getCountOfCBOrgSchmeCode(vObject,174);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET CB_ORG_CODE_3 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("005_SECC".equals(vObject.getErrorCode())){
				cnt =getCountOfSectSubSectCode(vObject,59);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET SECTOR_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("005_SSECC".equals(vObject.getErrorCode())){
				cnt =getCountOfSectSubSectCode(vObject,60);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET SUB_SECTOR_CODE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("252".equals(vObject.getErrorCode())){
				cnt =getCountOfGl_Enrich_Id(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET GL_ENRICH_ID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [GL_ENRICH_IDS]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}else if("617_COUC ".equals(vObject.getErrorCode())){
				cnt =getCountOfVisionOuc(vObject);
				if (cnt>0)
				{
					updateQuery="UPDATE ACCOUNTS_DLY SET CUSTOMER_OUC = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,ACCOUNT_NO) IN ("+strQuery+") AND ACCOUNT_STATUS!=9";
				}else{
					strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [OUC_CODES]";
					return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
				}
			}
			else{
				strErrorDesc ="INVALID ERROR CODE";
				return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			}
			retVal=getJdbcTemplate().update(updateQuery);
			if(cnt==0){
				strErrorDesc ="No Rows Updated";
				return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			}
			
			String deleteQuery="DELETE FROM ACCOUNTS_DLY_ERRORS HE WHERE COUNTRY='"+vObject.getCountry()+"' AND LE_BOOK='"+vObject.getLeBook()+"' AND ERROR_CODE ='"+vObject.getErrorCode()+"'";
			deleteQuery+=andQuery+" AND EXISTS (SELECT * FROM ACCOUNTS_DLY WHERE HE.COUNTRY=COUNTRY AND HE.LE_BOOK=LE_BOOK AND HE.ACCOUNT_NO=ACCOUNT_NO AND ACCOUNT_STATUS!=9)";
			cnt=getJdbcTemplate().update(deleteQuery);
			
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
			
	}
	@Override
	protected List<DBPAccountsDlyVb> selectApprovedRecord(DBPAccountsDlyVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}	
	@Override
	protected int doDeleteAppr(DBPAccountsDlyVb vObject){
		String query = "Delete From ACCOUNTS_DLY_ERRORS Where COUNTRY = ? AND  LE_BOOK = ? AND ERROR_CODE= ? AND ACCOUNT_NO= ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getErrorCode(),vObject.getAccountNo()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "DBPAccountsDly";
		serviceDesc = "DBP Accounts Dly";
		tableName = "ACCOUNTS_DLY_ERRORS";
		childTableName = "ACCOUNTS_DLY_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	public List<DBPAccountsDlyVb> getQueryResultsForReview(DBPAccountsDlyVb dObj, int intStatus){
		dObj.setVerificationRequired(false);
		List<DBPAccountsDlyVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("select * From ACCOUNTS_DLY_ERRORS Where  COUNTRY = ? AND  LE_BOOK = ? AND ACCOUNT_NO = ? AND ERROR_CODE= ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new String(dObj.getLeBook());
		objParams[2] = new String(dObj.getAccountNo());
		objParams[3] = new String(dObj.getErrorCode());
		try
		{if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strQueryAppr.toString(),objParams,getMapperQuery());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is Null" : strQueryAppr.toString()));
			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public int validateAccountOfficer(DBPAccountsDlyVb vObject){
		
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1) From ACCOUNT_OFFICERS Where COUNTRY = ? AND LE_BOOK=? AND ACCOUNT_OFFICER =? AND AO_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObject.getCountry() == null || vObject.getLeBook() == null || vObject.getAccountOfficer() == null){
			return 0;
		}
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateVisionGl(DBPAccountsDlyVb vObject){
		
		final int intKeyFieldsCount = 3;
		int count = 0;
		String strQuery = new String("Select  count(1) From GL_Codes Where COUNTRY = ? AND LE_BOOK=? AND VISION_GL =? AND Gl_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObject.getCountry() == null || vObject.getLeBook() == null || vObject.getVisionGl() == null){
			return 0;
		}
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validatePoolCode(DBPAccountsDlyVb vObject){
		
		final int intKeyFieldsCount = 3;
		int count = 0;
		String strQuery = new String("Select  count(1) From Pool_Codes Where COUNTRY = ? AND LE_BOOK=? AND POOL_CODE =? AND Pool_Code_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObject.getCountry() == null || vObject.getLeBook() == null || vObject.getPoolCode() == null){
			return 1;
		}
		objParams[0] =vObject.getCountry();
		objParams[1] =vObject.getLeBook();
		objParams[2] =vObject.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateCustomer(DBPAccountsDlyVb vObject){
		final int intKeyFieldsCount = 3;
		int count = 0;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? AND COUNTRY = ? AND LE_BOOK=? AND Customer_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		if(vObject.getCountry() == null || vObject.getLeBook() == null || vObject.getCustomerId() == null){
			return 0;
		}
		objParams[0] =vObject.getCorrectvalue();
		objParams[1] =vObject.getCountry();
		objParams[2] =vObject.getLeBook();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateCurrency(DBPAccountsDlyVb vObject){
		
		final int intKeyFieldsCount = 1;
		int count = 0;
		String strQuery = new String("Select  count(1) From CURRENCIES Where CURRENCY = ? AND CCY_STATUS=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateGlEnrichId(DBPAccountsDlyVb vObject) {
		final int intKeyFieldsCount = 1;
		int count = 0;
		String strQuery = new String("Select  count(1)  From GL_ENRICH_IDS Where GL_ENRICH_ID = ? AND Gl_Enrich_Status =0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObject.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateInterestBasis(DBPAccountsDlyVb vObject) {
		int count = 0;
		String strQuery = new String("SELECT COUNT(1) FROM NUM_SUB_TAB WHERE NUM_TAB=6 AND NUM_SUB_TAB= "+vObject.getCorrectvalue()+" AND NUM_SUBTAB_STATUS=0");
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}
	public int validateVisionOuc(DBPAccountsDlyVb vObject) {
		int count = 0;
		String strQuery = new String("SELECT COUNT(1) FROM OUC_CODES WHERE VISION_OUC = '"+vObject.getCorrectvalue()+"' AND OUC_STATUS=0");
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateAlphaSubTab(DBPAccountsDlyVb vObject,int alphsTab) {
		int count = 0;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = '"+alphsTab+"' AND ALPHA_SUB_TAB = '"+vObject.getCorrectvalue()+"' AND ALPHA_SUBTAB_STATUS=0");
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public List<DBPAccountsDlyVb> getAccountByAccNoAndCountryAndLebook(DBPAccountsDlyVb dObj) {
		List<DBPAccountsDlyVb> collTemp = null;
		String strQuery = new String("SELECT A.*,"
			+"(SELECT AO_NAME FROM ACCOUNT_OFFICERS B WHERE A.ACCOUNT_OFFICER=B.ACCOUNT_OFFICER AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK) AS ACCOUNT_OFFICER_DESC,"
			+"(SELECT CUSTOMER_NAME FROM CUSTOMERS C WHERE A.CUSTOMER_ID=C.CUSTOMER_ID AND A.COUNTRY=C.COUNTRY AND A.LE_BOOK=C.LE_BOOK) AS CUSTOMER_ID_DESC,"
			+"Format(A.ACCOUNT_ACCRUAL_LIMIT_DATE, 'dd-MM-yyyy') AS ACC_LIMIT_DATE ,"
			+"Format(A.ACCRUAL_STATUS_DATE, 'dd-MM-yyyy') AS ACC_STATUS_DATE,"
			+"Format(A.ACCOUNT_STATUS_DATE, 'dd-MM-yyyy') AS STATUS_DATE,Format(A.ACCOUNT_OPEN_DATE, 'dd-MM-yyyy') AS ACC_OPEN_DATE "
			+"FROM ACCOUNTS_DLY A "
			+"WHERE A.ACCOUNT_NO = '"+dObj.getAccountNo()+"' AND A.COUNTRY = '"+dObj.getCountry()+"' AND A.LE_BOOK = '"+dObj.getLeBook()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpAccountsMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getAccountByAccNoAndCountryAndLebook Exception :   ");
			return null;
		}
	}	
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(DBPAccountsDlyVb vObject) throws RuntimeCustomException  {
		List<DBPAccountsDlyVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// Even if record is not there in Appr. table reject the record
		if (collTemp.size() == 0){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(intCurrentUserId);
		retVal = doUpdateAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}else{
			retVal = doDeleteAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				exceptionCode = getResultObject(retVal);
			}	
		}
			
		return exceptionCode;
	}	
}