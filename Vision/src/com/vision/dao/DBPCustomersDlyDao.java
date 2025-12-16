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
import com.vision.vb.DBPCustomersDlyVb;

public class DBPCustomersDlyDao extends AbstractDao<DBPCustomersDlyVb>{
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomersDlyVb dbpCustomersDlyVb = new DBPCustomersDlyVb();
				dbpCustomersDlyVb.setCountry(rs.getString("COUNTRY"));
				dbpCustomersDlyVb.setLeBook(rs.getString("LE_BOOK"));
				dbpCustomersDlyVb.setErrorCode(rs.getString("ERROR_CODE"));
				dbpCustomersDlyVb.setStatus(rs.getString("DBP_STATUS"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpCustomersDlyVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpCustomersDlyVb.setErrorDescription(dbpCustomersDlyVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpCustomersDlyVb.setErrorCount(rs.getInt("ERROR_COUNT"));
				return dbpCustomersDlyVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rst, int rowNum) throws SQLException {
				DBPCustomersDlyVb dbpCustomersDlyVb = new DBPCustomersDlyVb();
				dbpCustomersDlyVb.setCustomerId(rst.getString("CUSTOMER_ID"));
				dbpCustomersDlyVb.setCustomerAcronym(rst.getString("CUSTOMER_ACRONYM"));
				dbpCustomersDlyVb.setOriginalvalue(rst.getString("ORIGINAL_VALUE"));
				dbpCustomersDlyVb.setDbpStatus(rst.getString("DBP_STATUS"));
				dbpCustomersDlyVb.setErrorCode(rst.getString("ERROR_CODE"));
				if(rst.getString("ERROR_DESCRIPTION")!=null){
					dbpCustomersDlyVb.setErrorDescription(rst.getString("ERROR_DESCRIPTION"));
					dbpCustomersDlyVb.setErrorDescription(dbpCustomersDlyVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpCustomersDlyVb.setCountry(rst.getString("COUNTRY"));
				dbpCustomersDlyVb.setLeBook(rst.getString("LE_BOOK"));
				if(rst.getString("REF_DESCRIPTION")!=null){
					dbpCustomersDlyVb.setOriginalvalueDescription(rst.getString("REF_DESCRIPTION"));
					dbpCustomersDlyVb.setOriginalvalueDescription(dbpCustomersDlyVb.getOriginalvalueDescription().replaceAll("\"", ""));
				}
				dbpCustomersDlyVb.setStatus(rst.getString("STATUS"));				
				return dbpCustomersDlyVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpErrorMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomersDlyVb dbpCustomersDlyVb = new DBPCustomersDlyVb();
				dbpCustomersDlyVb.setCountry(rs.getString("COUNTRY"));
				dbpCustomersDlyVb.setLeBook(rs.getString("LE_BOOK"));
				dbpCustomersDlyVb.setCustomerId(rs.getString("CUSTOMER_ID"));				
				dbpCustomersDlyVb.setErrorCode(rs.getString("ERROR_CODE"));
				if(rs.getString("ERROR_DESCRIPTION")!=null){
					dbpCustomersDlyVb.setErrorDescription(rs.getString("ERROR_DESCRIPTION"));
					dbpCustomersDlyVb.setErrorDescription(dbpCustomersDlyVb.getErrorDescription().replaceAll("\"", ""));
				}
				dbpCustomersDlyVb.setOriginalvalue(rs.getString("ORIGINAL_VALUE"));
				dbpCustomersDlyVb.setDbpStatus(rs.getString("DBP_STATUS"));
				return dbpCustomersDlyVb;
			}
		};
		return mapper;
	}
	public RowMapper getDbpCustomerMapper(){	
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomersDlyVb customersVb = new DBPCustomersDlyVb();
				customersVb.setCountry(rs.getString("COUNTRY"));
				customersVb.setLeBook(rs.getString("LE_BOOK"));
				customersVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				if(rs.getString("CUSTOMER_ACRONYM")!=null)
					customersVb.setCustomerAcronym(rs.getString("CUSTOMER_ACRONYM"));
				customersVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				customersVb.setMaker(rs.getLong("MAKER"));
				customersVb.setVerifier(rs.getLong("VERIFIER"));
				if(rs.getString("CUSTOMER_OPEN_DATE")!=null)
					customersVb.setCustomerOpenDate(rs.getString("CUSTOMER_OPEN_DATE"));
				if(rs.getString("CUSTOMER_NAME")!=null)
					customersVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				if(rs.getString("VISION_OUC")!=null)
					customersVb.setVisionOuc(rs.getString("VISION_OUC"));
				customersVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				if(rs.getString("VISION_SBU")!=null)
					customersVb.setVisionSbu(rs.getString("VISION_SBU"));
				if(rs.getString("GLOBAL_CUSTOMER_ID")!=null)
					customersVb.setGlobalCustomerId(rs.getString("GLOBAL_CUSTOMER_ID"));
				if(rs.getString("NAICS_CODE")!=null)
					customersVb.setNaicsCode(rs.getString("NAICS_CODE"));
				customersVb.setCbOrgCodeAt(rs.getInt("CB_ORG_CODE_AT"));
				if(rs.getString("CB_ORG_CODE")!=null)
					customersVb.setCbOrgCode(rs.getString("CB_ORG_CODE"));
				customersVb.setCbEconomicActCodeAt(rs.getInt("CB_ECONOMIC_ACT_CODE_AT"));
				if(rs.getString("CB_ECONOMIC_ACT_CODE")!=null)
					customersVb.setCbEconomicActCode(rs.getString("CB_ECONOMIC_ACT_CODE"));
				if(rs.getString("CB_DOMICILE")!=null)
					customersVb.setCbDomicile(rs.getString("CB_DOMICILE"));
				if(rs.getString("CB_NATIONALITY")!=null)
					customersVb.setCbNationality(rs.getString("CB_NATIONALITY"));
				if(rs.getString("CB_NATIONALITY")!=null)
					customersVb.setCbResidence(rs.getString("CB_NATIONALITY"));
				if(rs.getString("CB_MAJOR_PARTY_INDICATOR")!=null)
					customersVb.setCbMajorPartyIndicator(rs.getString("CB_MAJOR_PARTY_INDICATOR"));
				customersVb.setCustomerIdTypeAt(rs.getInt("CUSTOMER_ID_TYPE_AT"));
				if(rs.getString("CUSTOMER_ID_TYPE")!=null)
					customersVb.setCustomerIdType(rs.getString("CUSTOMER_ID_TYPE"));
				if(rs.getString("ID_DETAILS")!=null)
					customersVb.setIdDetails(rs.getString("ID_DETAILS"));
				if(rs.getString("PRIMARY_CID")!=null)
					customersVb.setPrimaryCid(rs.getString("PRIMARY_CID"));
				if(rs.getString("PARENT_CID")!=null)
					customersVb.setParentCid(rs.getString("PARENT_CID"));
				if(rs.getString("ULTIMATE_PARENT")!=null)
					customersVb.setUltimateParent(rs.getString("ULTIMATE_PARENT"));
				if(rs.getString("CUSTOMER_HIERARCHY_1")!=null)
					customersVb.setCustomerHierarchy1(rs.getString("CUSTOMER_HIERARCHY_1"));
				if(rs.getString("CUSTOMER_HIERARCHY_2")!=null)
					customersVb.setCustomerHierarchy2(rs.getString("CUSTOMER_HIERARCHY_2"));
				if(rs.getString("CUSTOMER_HIERARCHY_3")!=null)
					customersVb.setCustomerHierarchy3(rs.getString("CUSTOMER_HIERARCHY_3"));
				if(rs.getString("ACCOUNT_OFFICER")!=null)
					customersVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				customersVb.setCreditClassificationAt(rs.getInt("CREDIT_CLASSIFICATION_AT"));
				if(rs.getString("CREDIT_CLASSIFICATION")!=null)
					customersVb.setCreditClassification(rs.getString("CREDIT_CLASSIFICATION"));
				customersVb.setExternalRiskRatingAt(rs.getInt("EXTERNAL_RISK_RATING_AT"));
				if(rs.getString("EXTERNAL_RISK_RATING")!=null)
					customersVb.setExternalRiskRating(rs.getString("EXTERNAL_RISK_RATING"));
				customersVb.setObligorRiskRatingAt(rs.getInt("OBLIGOR_RISK_RATING_AT"));
				if(rs.getString("OBLIGOR_RISK_RATING")!=null)
					customersVb.setObligorRiskRating(rs.getString("OBLIGOR_RISK_RATING"));
				customersVb.setRelatedPartyAt(rs.getInt("RELATED_PARTY_AT"));
				if(rs.getString("RELATED_PARTY")!=null)
					customersVb.setRelatedParty(rs.getString("RELATED_PARTY"));
				customersVb.setCustomerTieringAt(rs.getInt("CUSTOMER_TIERING_AT"));
				if(rs.getString("CUSTOMER_TIERING")!=null)
					customersVb.setCustomerTiering(rs.getString("CUSTOMER_TIERING"));
				customersVb.setSalesAcquisitionChannelAt(rs.getInt("SALES_ACQUISITION_CHANNEL_AT"));
				if(rs.getString("SALES_ACQUISITION_CHANNEL")!=null)
					customersVb.setSalesAcquisitionChannel(rs.getString("SALES_ACQUISITION_CHANNEL"));
				if(rs.getString("MARKETING_CAMPAIGN")!=null)
					customersVb.setMarketingCampaign(rs.getString("MARKETING_CAMPAIGN"));
				if(rs.getString("CROSSSALE_REFER_ID")!=null)
					customersVb.setCrosssaleReferId(rs.getString("CROSSSALE_REFER_ID"));
				if(rs.getString("CUSTOMER_INDICATOR")!=null)
					customersVb.setCustomerIndicator(rs.getString("CUSTOMER_INDICATOR"));
				if(rs.getString("NUM_OF_ACCOUNTS")!=null)
					customersVb.setNumOfAccounts(rs.getString("NUM_OF_ACCOUNTS"));
				if(rs.getString("CUSTOMER_ATTRIBUTE_1")!=null)
					customersVb.setCustomerAttribute1(rs.getString("CUSTOMER_ATTRIBUTE_1"));
				if(rs.getString("CUSTOMER_ATTRIBUTE_2")!=null)
					customersVb.setCustomerAttribute2(rs.getString("CUSTOMER_ATTRIBUTE_2"));
				if(rs.getString("CUSTOMER_ATTRIBUTE_3")!=null)
					customersVb.setCustomerAttribute3(rs.getString("CUSTOMER_ATTRIBUTE_3"));
				customersVb.setCustomerSexAT(rs.getInt("CUSTOMER_SEX_AT"));
				if(rs.getString("CUSTOMER_SEX")!=null)
					customersVb.setCustomerSex(rs.getString("CUSTOMER_SEX"));
				if(rs.getString("COMM_ADDRESS_1")!=null)
					customersVb.setCommAddress1(rs.getString("COMM_ADDRESS_1"));
				if(rs.getString("COMM_ADDRESS_2")!=null)
					customersVb.setCommAddress2(rs.getString("COMM_ADDRESS_2"));
				if(rs.getString("COMM_CITY")!=null)
					customersVb.setCommCity(rs.getString("COMM_CITY"));
				if(rs.getString("COMM_STATE")!=null)
					customersVb.setCommState(rs.getString("COMM_STATE"));
				if(rs.getString("COMM_PIN_CODE")!=null)
					customersVb.setCommPinCode(rs.getString("COMM_PIN_CODE"));
				if(rs.getString("PHONE_NUMBER")!=null)
					customersVb.setPhoneNumber(rs.getString("PHONE_NUMBER"));
/*				customersVb.setCommStateAt(rs.getString("COMM_STATE_AT"));
				customersVb.setCommCityAt(rs.getString("COMM_CITY_AT"));*/
				customersVb.setCustomerStatusNt(rs.getInt("CUSTOMER_STATUS_NT"));
				customersVb.setCustomerStatus(rs.getInt("CUSTOMER_STATUS"));
				customersVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				customersVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				customersVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				customersVb.setDateCreation(rs.getString("DATE_CREATION"));
				customersVb.setCustomerOpenDate(rs.getString("CUST_OPEN_DATE"));
				return customersVb;
			}
		};
		return mapper;
	}	
	public RowMapper getMapperQuery(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				DBPCustomersDlyVb customersVb = new DBPCustomersDlyVb();
				customersVb.setCountry(rs.getString("COUNTRY"));
				customersVb.setLeBook(rs.getString("LE_BOOK"));
				customersVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				return customersVb;
			}
		};
		return mapper;
	}	
	public List<DBPCustomersDlyVb> getQueryPopupResults(DBPCustomersDlyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("SELECT A.COUNTRY,A.LE_BOOK,"
					+"A.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=A.ERROR_CODE) ERROR_DESCRIPTION,A.DBP_STATUS,"
					+"COUNT(A.ERROR_CODE) AS ERROR_COUNT FROM CUSTOMERS_DLY_ERRORS A ");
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
		String orderBy = "  ORDER BY COUNTRY,LE_BOOK,ERROR_CODE,ERROR_DESCRIPTION,DBP_STATUS ";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}	
	public List<DBPCustomersDlyVb> getQueryResults(DBPCustomersDlyVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = null;
		String orderBy = "";
		setServiceDefaults();
		if ("003-DOM".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE,(SELECT COUNTRY_DESCRIPTION FROM COUNTRIES C WHERE B.ORIGINAL_VALUE = C.COUNTRY) REF_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS "
					+" FROM  CUSTOMERS A, CUSTOMERS_DLY_ERRORS B WHERE B.ERROR_CODE = '003-DOM' AND "
					+" A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK");
		}
		else if ("628".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE,(SELECT OUC_DESCRIPTION FROM OUC_CODES C WHERE B.ORIGINAL_VALUE = C.VISION_OUC AND B.LE_BOOK=C.LE_BOOK AND B.COUNTRY=C.COUNTRY)  AS REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B WHERE B.ERROR_CODE = '628' AND "
					+" A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK ");
		}
		else if ("250".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT NAICS_DESCRIPTION FROM NAICS_CODES D WHERE B.ORIGINAL_VALUE = Format(D.NAICS_CODE)) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A JOIN CUSTOMERS_DLY_ERRORS B  ON A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK "
					+" WHERE B.ERROR_CODE = '250'");
		}
		else if ("005-ORC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer(" SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =41 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) AS REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS "
					+" FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE   A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-ORC'");
		}
		else if ("005-EAC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =42 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-EAC'");
		}
		else if ("003-NAT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS, "
					+" B.ORIGINAL_VALUE,(SELECT COUNTRY_DESCRIPTION FROM COUNTRIES C WHERE B.ORIGINAL_VALUE = C.COUNTRY) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '003-NAT'");
		}
		else if ("003-RES".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS, "
					+" B.ORIGINAL_VALUE,(SELECT COUNTRY_DESCRIPTION FROM COUNTRIES C WHERE B.ORIGINAL_VALUE = C.COUNTRY) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '003-RES'");
		}
		else if ("005-CIT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =43 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-CIT'");
			
		}
		else if ("249-H1".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-H1'");
		}
		else if ("249-H2".equalsIgnoreCase(dObj.getErrorCode()))
		{
			
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-H2'");
			
			
		}
		else if ("249-H3".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-H3'");

/*		}
		else if ("222".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,E.ERROR_DESCRIPTION," +
					"B.DBP_STATUS,D.ALPHA_SUBTAB_DESCRIPTION,B.ORIGINAL_VALUE, C.AO_NAME AS REF_DESCRIPTION,B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM " +
					"CUSTOMERS A, CUSTOMERS_DLY_ERRORS B, ACCOUNT_OFFICERS C,ALPHA_SUB_TAB D,ERROR_CODES E WHERE " +
					"A.CUSTOMER_ID = B.CUSTOMER_ID   AND B.COUNTRY=A.COUNTRY AND B.LE_BOOK=A.LE_BOOK AND B.ERROR_CODE = '222' AND " +
					"B.ERROR_CODE = E.ERROR_CODE AND B.ORIGINAL_VALUE = C.ACCOUNT_OFFICER (+) AND B.COUNTRY=C.COUNTRY(+) AND B.LE_BOOK=C.LE_BOOK(+) AND " +
					"B.DBP_STATUS = D.ALPHA_SUB_TAB AND D.ALPHA_TAB = 212");
*/		}
		else if ("005-CCL".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =44 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-CCL'");
		}
		else if ("005-ERR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =45 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-ERR'");

		}
		else if ("005-ORR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =46 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-ORR'");
		}
		else if ("005-RPT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =49 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-RPT'");

		}
		else if ("005-CTR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =47 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-CTR'");

		}
		else if ("005-SAC".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =48 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-SAC'");

		}
		else if ("249-ATT1".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-ATT1'");
			
		}
		else if ("249-ATT2".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-ATT2'");
		}
		else if ("249-ATT3".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-ATT3'");

		}
		else if ("249-GLOB".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_ATTRIBUTE_NAME FROM CUSTOMER_ATTRIBUTES C WHERE C.CUSTOMER_ATTRIBUTE_NAME = B.ORIGINAL_VALUE) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '249-GLOB'");
		}
		else if ("074-PRIM".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_NAME FROM CUSTOMERS E WHERE E.CUSTOMER_ID =B.ORIGINAL_VALUE AND B.COUNTRY=E.COUNTRY AND B.LE_BOOK=E.LE_BOOK) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE  A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK = B.LE_BOOK AND B.ERROR_CODE = '074-PRIM'");
		}else if ("074-PAR".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_NAME FROM CUSTOMERS E WHERE E.CUSTOMER_ID =B.ORIGINAL_VALUE AND B.COUNTRY=E.COUNTRY AND B.LE_BOOK=E.LE_BOOK) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE  A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK = B.LE_BOOK AND B.ERROR_CODE = '074-PAR'");

		}else if ("074-ULT".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT CUSTOMER_NAME FROM CUSTOMERS E WHERE E.CUSTOMER_ID =B.ORIGINAL_VALUE AND B.COUNTRY=E.COUNTRY AND B.LE_BOOK=E.LE_BOOK) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B "
					+" WHERE  A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY = B.COUNTRY AND A.LE_BOOK = B.LE_BOOK AND B.ERROR_CODE = '074-ULT'");
			
		}
		else if ("223".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE,(SELECT AO_NAME FROM ACCOUNT_OFFICERS C WHERE  C.ACCOUNT_OFFICER =B.ORIGINAL_VALUE AND C.COUNTRY=B.COUNTRY AND C.LE_BOOK=B.LE_BOOK) AS REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE  A.CUSTOMER_ID = B.CUSTOMER_ID   AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '223'");
		}
		else if ("005-MSU".equalsIgnoreCase(dObj.getErrorCode()))
		{
			strBufApprove  = new StringBuffer("SELECT A.CUSTOMER_ID,A.CUSTOMER_ACRONYM,B.ERROR_CODE,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES EC WHERE EC.ERROR_CODE=B.ERROR_CODE) ERROR_DESCRIPTION,"
					+" B.DBP_STATUS,"
					+" B.ORIGINAL_VALUE, (SELECT ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB AST WHERE AST.ALPHA_TAB =3 AND AST.ALPHA_SUB_TAB = B.ORIGINAL_VALUE ) REF_DESCRIPTION,"
					+" B.COUNTRY,B.LE_BOOK,A.CUSTOMER_STATUS AS STATUS FROM CUSTOMERS A, CUSTOMERS_DLY_ERRORS B " 
					+" WHERE A.CUSTOMER_ID = B.CUSTOMER_ID  AND A.COUNTRY=B.COUNTRY AND A.LE_BOOK=B.LE_BOOK AND B.ERROR_CODE = '005-MSU'");
			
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
			orderBy =" ORDER BY CUSTOMER_ID ";			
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
	public List<DBPCustomersDlyVb> getQueryResultsForErrors(DBPCustomersDlyVb dObj){

		List<DBPCustomersDlyVb> collTemp = null;
		String strQuery = new String("SELECT DISTINCT B.*,(SELECT ERROR_DESCRIPTION FROM ERROR_CODES C WHERE C.ERROR_CODE=B.ERROR_CODE) " +
		"ERROR_DESCRIPTION,(SELECT CUSTOMER_STATUS FROM CUSTOMERS A WHERE A.COUNTRY=B.COUNTRY AND " +
		"A.LE_BOOK=B.LE_BOOK AND A.CUSTOMER_ID=B.CUSTOMER_ID) AS STATUS FROM CUSTOMERS_DLY_ERRORS B " +
		"WHERE B.CUSTOMER_ID = '"+dObj.getCustomerId()+"' AND B.COUNTRY = '"+dObj.getCountry()+"' AND B.LE_BOOK ='"+dObj.getLeBook()+"' order by B.ERROR_CODE");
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
	public List<DBPCustomersDlyVb> getQueryResultsForCustomer(DBPCustomersDlyVb dObj){

		List<DBPCustomersDlyVb> collTemp = null;
		String strQuery = new String("SELECT A.*,Format(A.CUSTOMER_OPEN_DATE, 'dd-MM-yyyy') AS CUST_OPEN_DATE FROM CUSTOMERS A " +
		"WHERE CUSTOMER_ID = '"+dObj.getCustomerId()+"'  AND COUNTRY = '"+dObj.getCountry()+"' AND LE_BOOK ='"+dObj.getLeBook()+"'");
		try
		{
			collTemp = getJdbcTemplate().query(strQuery.toString(),getDbpCustomerMapper());
			return collTemp;
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForCustomer Exception :   ");
			return null;
		}
	}	
	@Override
	protected int doUpdateAppr(DBPCustomersDlyVb vObject){
		String query = "";
		if("005-MSU".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET VISION_SBU = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("003-DOM".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET CB_DOMICILE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("628".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Vision_OUC = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("250".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET NAICS_Code = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID = '"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("003-NAT".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET CB_Nationality ='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("074-PAR".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET  PARENT_CID ='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("074-PRIM".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET  PRIMARY_CID ='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-ORC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET CB_Org_Code = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-EAC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET CB_Economic_Act_Code ='"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("003-RES".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET CB_Residence = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-CIT".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_ID_Type = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-H1".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Hierarchy_1 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-H2".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Hierarchy_2 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-H3".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Hierarchy_3 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("223".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Account_Officer = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-CCL".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Credit_Classification = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-ERR".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET External_Risk_Rating= '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-ORR".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Obligor_Risk_Rating = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-CTR".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Tiering= '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-SAC".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Sales_Acquisition_Channel= '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-ATT1".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Attribute_1= '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-ATT2".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Attribute_2 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-ATT3".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Customer_Attribute_3 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("249-GLOB".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Global_Customer_ID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("074-ULT".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Ultimate_Parent = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}else if("005-RPT".equalsIgnoreCase(vObject.getErrorCode())){
			query = "UPDATE CUSTOMERS SET Related_Party = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate()  WHERE CUSTOMER_ID ='"+vObject.getCustomerId()+"' AND COUNTRY = '"+vObject.getCountry()+"' AND  LE_BOOK = '"+vObject.getLeBook()+"'";
		}
		return getJdbcTemplate().update(query);
	}
	@Override
	protected List<DBPCustomersDlyVb> selectApprovedRecord(DBPCustomersDlyVb vObject){
		return getQueryResultsForReview(vObject, Constants.STATUS_ZERO);
	}	
	@Override
	protected int doDeleteAppr(DBPCustomersDlyVb vObject){
		String query = "Delete From CUSTOMERS_DLY_ERRORS Where COUNTRY = ? AND  LE_BOOK = ? AND ERROR_CODE= ? AND CUSTOMER_ID= ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getErrorCode(),vObject.getCustomerId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "DBPCustomersDly";
		serviceDesc = "DBP Customers Dly";
		tableName = "CUSTOMERS_DLY_ERRORS";
		childTableName = "CUSTOMERS_DLY_ERRORS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	public List<DBPCustomersDlyVb> getQueryResultsForReview(DBPCustomersDlyVb dObj, int intStatus){
		dObj.setVerificationRequired(false);
		List<DBPCustomersDlyVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String("select * From CUSTOMERS_DLY_ERRORS Where  COUNTRY = ? AND  LE_BOOK = ? AND CUSTOMER_ID = ? AND ERROR_CODE= ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new String(dObj.getLeBook());
		objParams[2] = new String(dObj.getCustomerId());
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
	public int validateAccountOfficer(DBPCustomersDlyVb vObjCustVb){
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1) From ACCOUNT_OFFICERS Where COUNTRY = ? AND LE_BOOK=? AND ACCOUNT_OFFICER =? AND AO_Status =0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCountry();
		objParams[1] =vObjCustVb.getLeBook();
		objParams[2] =vObjCustVb.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateMAXIMOUC(DBPCustomersDlyVb vObjCustVb){
		
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1)  From OUC_CODES Where VISION_OUC = ? AND COUNTRY = ? AND LE_BOOK=? AND OUC_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCorrectvalue();
		objParams[1] =vObjCustVb.getCountry();
		objParams[2] =vObjCustVb.getLeBook();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateNAICS(DBPCustomersDlyVb vObjCustVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From NAICS_Codes Where NAICS_Code = ? AND NAICS_status =0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateCBDomicile(String strCountry){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Countries Where Country = ? and Country_Status =0 ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =strCountry;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateGlobelCustomerId(DBPCustomersDlyVb vObjCustVb){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Customer_attributes Where customer_attribute = ? AND Customer_Att_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCorrectvalue();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validatePrimaryCID(DBPCustomersDlyVb vObjCustVb){
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? AND COUNTRY = ? AND LE_BOOK=?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCorrectvalue();
		objParams[1] =vObjCustVb.getCountry();
		objParams[2] =vObjCustVb.getLeBook();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateParentCID(DBPCustomersDlyVb vObjCustVb){
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? AND COUNTRY = ? AND LE_BOOK=?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCorrectvalue();
		objParams[1] =vObjCustVb.getCountry();
		objParams[2] =vObjCustVb.getLeBook();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateUltimateParent(DBPCustomersDlyVb vObjCustVb){
		int count = 0;
		final int intKeyFieldsCount = 3;
		String strQuery = new String("Select  count(1)  From Customers Where CUSTOMER_ID = ? AND COUNTRY = ? AND LE_BOOK=?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =vObjCustVb.getCorrectvalue();
		objParams[1] =vObjCustVb.getCountry();
		objParams[2] =vObjCustVb.getLeBook();
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateCustomerHierarchys(String vCustomerHierarchy){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Customer_Attributes Where Customer_Attribute in (?) and Customer_Att_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = vCustomerHierarchy;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateCustomerAttributes(String strCustomerAttribute){
		
		int count = 0;
		final int intKeyFieldsCount = 1;
		String strQuery = new String("Select  count(1) From Customer_Attributes Where Customer_Attribute in(?) and Customer_Att_Status=0");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] =strCustomerAttribute;
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString(),objParams);
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	public int validateAlphaSubTab(DBPCustomersDlyVb vObject,int alphsTab) {
		int count = 0;
		String strQuery = new String("SELECT COUNT(1) FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = "+alphsTab+" AND ALPHA_SUB_TAB = '"+vObject.getCorrectvalue()+"' AND ALPHA_SUBTAB_STATUS=0");
		try
		{
			count = getJdbcTemplate().queryForInt(strQuery.toString());
			return  count;
		}catch(Exception ex){
			ex.printStackTrace();
			return 0;
		}
	}	
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(DBPCustomersDlyVb vObject) throws RuntimeCustomException  {
		List<DBPCustomersDlyVb> collTemp = null;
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

	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode bulkUpdate(DBPCustomersDlyVb vObject) {
		int cnt=0;
		String updateQuery="";
		strCurrentOperation = "Modify";
		String andQuery="";
		String strQuery = "SELECT  COUNTRY,LE_BOOK,CUSTOMER_ID FROM CUSTOMERS_DLY_ERRORS WHERE " +
			"COUNTRY='"+vObject.getCountry()+"' AND LE_BOOK='"+vObject.getLeBook()+"' AND ERROR_CODE ='"+vObject.getErrorCode()+"'";
		
		if(vObject.getDbpStatus()!=null && !"".equals(vObject.getDbpStatus())){
			andQuery+=" AND DBP_STATUS ='"+vObject.getDbpStatus()+"'"; 	
		}
		
		if(vObject.getOriginalvalue()!=null && !"".equals(vObject.getOriginalvalue())){
			andQuery+=" AND ORIGINAL_VALUE ='"+vObject.getOriginalvalue()+"'"; 	
		}
		strQuery+=andQuery;
		if("250".equals(vObject.getErrorCode())){
			cnt = validateNAICS(vObject);
   		  	if (cnt>0)
   		  	{
      			updateQuery="UPDATE CUSTOMERS SET NAICS_Code = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [NAICS_CODES]";
      			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("628".equals(vObject.getErrorCode())){
			cnt= validateMAXIMOUC(vObject);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Vision_OUC = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [OUC_CODES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-ORC".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 41);
  		  	if (cnt>0){
      			updateQuery="UPDATE CUSTOMERS SET CB_Org_Code = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
			
		}else if("005-EAC".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 42);
  		  	if (cnt>0){
      			updateQuery="UPDATE CUSTOMERS SET CB_Economic_Act_Code = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}

		
		}else if("003-DOM".equals(vObject.getErrorCode())){
			cnt = validateCBDomicile(vObject.getCorrectvalue());
  		  	if (cnt>0){
      			updateQuery="UPDATE CUSTOMERS SET CB_DOMICILE = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [COUNTRIES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("003-NAT".equals(vObject.getErrorCode())){
			cnt = validateCBDomicile(vObject.getCorrectvalue());
  		  	if (cnt>0){
      			updateQuery="UPDATE CUSTOMERS SET CB_Nationality = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [COUNTRIES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("003-RES".equals(vObject.getErrorCode())){
			cnt = validateCBDomicile(vObject.getCorrectvalue());
  		  	if (cnt>0){
      			updateQuery="UPDATE CUSTOMERS SET CB_Residence = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [COUNTRIES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-CIT".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 43);
  		  	if (cnt>0){
      			updateQuery="UPDATE CUSTOMERS SET Customer_ID_Type = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-H1".equals(vObject.getErrorCode())){
			cnt = validateCustomerHierarchys(vObject.getCorrectvalue());
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Hierarchy_1 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-H2".equals(vObject.getErrorCode())){
			cnt = validateCustomerHierarchys(vObject.getCorrectvalue());
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Hierarchy_2 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-H3".equals(vObject.getErrorCode())){
			cnt = validateCustomerHierarchys(vObject.getCorrectvalue());
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Hierarchy_3 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("223".equals(vObject.getErrorCode())){
			cnt = validateAccountOfficer(vObject);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Account_Officer = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ACCOUNT_OFFICERS]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-MSU".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 3);
			if (cnt>0)
			{
				updateQuery="UPDATE CUSTOMERS SET VISION_SBU = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
			}else{
				strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
				return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			}
		}
		else if("005-CCL".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 44);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Credit_Classification = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-ERR".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 45);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET External_Risk_Rating = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-ORR".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 46);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Obligor_Risk_Rating = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-RPT".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 49);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Related_Party = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-CTR".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 47);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Tiering = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("005-SAC".equals(vObject.getErrorCode())){
			cnt = validateAlphaSubTab(vObject, 48);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Sales_Acquisition_Channel = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [ALPHA_SUB_TAB]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-ATT1".equals(vObject.getErrorCode())){
			cnt = validateCustomerAttributes(vObject.getCorrectvalue());
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Attribute_1 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-ATT2".equals(vObject.getErrorCode())){
			cnt = validateCustomerAttributes(vObject.getCorrectvalue());
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Attribute_2 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-ATT3".equals(vObject.getErrorCode())){
			cnt = validateCustomerAttributes(vObject.getCorrectvalue());
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Customer_Attribute_3 = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("249-GLOB".equals(vObject.getErrorCode())){
			cnt = validateGlobelCustomerId(vObject);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Global_Customer_ID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMER_ATTRIBUTES]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("074-PRIM".equals(vObject.getErrorCode())){
			cnt = validatePrimaryCID(vObject);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET PRIMARY_CID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("074-PAR".equals(vObject.getErrorCode())){
			cnt = validateParentCID(vObject);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET PARENT_CID = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
		}else if("074-ULT".equals(vObject.getErrorCode())){
			cnt = validateUltimateParent(vObject);
  		  	if (cnt>0)
      		{
  		  		updateQuery="UPDATE CUSTOMERS SET Ultimate_Parent = '"+vObject.getCorrectvalue()+"',DATE_LAST_MODIFIED=GetDate() WHERE (COUNTRY,LE_BOOK,CUSTOMER_ID) IN ("+strQuery+") AND CUSTOMER_STATUS!=9";
      		}else{
      			  strErrorDesc="Correct Value["+vObject.getCorrectvalue()+"] not found in the referenced table [CUSTOMERS]";
      			  return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
      		}
  		  	
		}else{
			strErrorDesc ="INVALID ERROR CODE";
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
		retVal=getJdbcTemplate().update(updateQuery);
		if(cnt==0){
			strErrorDesc ="No Rows Updated";
			return getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
		}
		String deleteQuery="DELETE FROM CUSTOMERS_DLY_ERRORS HE WHERE COUNTRY='"+vObject.getCountry()+"' AND LE_BOOK='"+vObject.getLeBook()+"' AND ERROR_CODE ='"+vObject.getErrorCode()+"'";
		deleteQuery+=andQuery+" AND EXISTS (SELECT * FROM CUSTOMERS WHERE HE.COUNTRY=COUNTRY AND HE.LE_BOOK=LE_BOOK AND HE.CUSTOMER_ID=CUSTOMER_ID AND CUSTOMER_STATUS!=9)";
		cnt=getJdbcTemplate().update(deleteQuery);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
}