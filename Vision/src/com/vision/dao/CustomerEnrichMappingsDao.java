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
import com.vision.vb.CustomerEnrichMappingsVb;

public class CustomerEnrichMappingsDao extends AbstractDao<CustomerEnrichMappingsVb>{
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CustomerEnrichMappingsVb customerEnrichMappingsVb = new CustomerEnrichMappingsVb();
				
				customerEnrichMappingsVb.setCountry(rs.getString("COUNTRY"));
				customerEnrichMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				customerEnrichMappingsVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				customerEnrichMappingsVb.setSourceId(rs.getString("SOURCE_ID"));
				customerEnrichMappingsVb.setDealType(rs.getString("DEAL_TYPE"));
				customerEnrichMappingsVb.setDealSubType(rs.getString("DEAL_SUB_TYPE"));
				customerEnrichMappingsVb.setBsGl(rs.getString("BS_GL"));
				customerEnrichMappingsVb.setPlGl(rs.getString("PL_GL"));
				customerEnrichMappingsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				customerEnrichMappingsVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				customerEnrichMappingsVb.setContractId(rs.getString("CONTRACT_ID"));
				customerEnrichMappingsVb.setVisionOuc(rs.getString("VISION_OUC"));
				customerEnrichMappingsVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				customerEnrichMappingsVb.setVisionSbu(rs.getString("VISION_SBU"));
				customerEnrichMappingsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				customerEnrichMappingsVb.setRecordTypeNt(rs.getInt("RECORD_TYPE_NT"));
				customerEnrichMappingsVb.setRecordType(rs.getString("RECORD_TYPE"));
				customerEnrichMappingsVb.setPoolCode(rs.getString("POOL_CODE"));
				customerEnrichMappingsVb.setCustomerEmStatusNt(rs.getInt("CUSTOMER_EM_STATUS_NT"));
				customerEnrichMappingsVb.setCustomerEmStatus(rs.getInt("CUSTOMER_EM_STATUS"));
				customerEnrichMappingsVb.setDbStatus(rs.getInt("CUSTOMER_EM_STATUS"));
				customerEnrichMappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				customerEnrichMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				customerEnrichMappingsVb.setMaker(rs.getLong("MAKER"));
				customerEnrichMappingsVb.setVerifier(rs.getLong("VERIFIER"));
				customerEnrichMappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				customerEnrichMappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				customerEnrichMappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				customerEnrichMappingsVb.setBsGlDesc(rs.getString("BS_GL_DESC"));
				customerEnrichMappingsVb.setPlGlDesc(rs.getString("PL_GL_DESC"));
				customerEnrichMappingsVb.setGlEnrichIdDesc(rs.getString("GL_ENRICH_ID_DESC"));
				customerEnrichMappingsVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				customerEnrichMappingsVb.setVisionOucDesc(rs.getString("VISION_OUC_DESCRIPTION"));
				customerEnrichMappingsVb.setAoName(rs.getString("ACCOUNT_OFFICER_NAME"));
				customerEnrichMappingsVb.setPoolCodeDesc(rs.getString("POOL_CODE_DESC"));
				return customerEnrichMappingsVb;
			}
		};
		return mapper;
	}
	public List<CustomerEnrichMappingsVb> getQueryPopupResults(CustomerEnrichMappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID," +
				"TAppr.DEAL_TYPE, TAppr.DEAL_SUB_TYPE, TAppr.BS_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TAppr.BS_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS BS_GL_DESC, " +
				"TAppr.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TAppr.PL_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS PL_GL_DESC," +
				"TAppr.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID = TAppr.GL_ENRICH_ID) AS GL_ENRICH_ID_DESC, " +
				"TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS CUSTOMER_NAME, " +
				"TAppr.CONTRACT_ID, " +
				"TAppr.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.VISION_OUC AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS VISION_OUC_DESCRIPTION, " +
				"TAppr.VISION_SBU_AT," +
				"TAppr.VISION_SBU, " +
				"TAppr.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS ACCOUNT_OFFICER_NAME, " +
				"TAppr.RECORD_TYPE_NT," +
				"TAppr.RECORD_TYPE, " +
				"TAppr.POOL_CODE, (SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE = TAppr.POOL_CODE AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS POOL_CODE_DESC, " +
				" TAppr.CUSTOMER_EM_STATUS_NT," +
				"TAppr.CUSTOMER_EM_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CUSTOMER_ENRICH_MAPPINGS TAppr ");
		String strWhereNotExists = new String(" Not Exists (Select * From CUSTOMER_ENRICH_MAPPINGS_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.SOURCE_ID = TAppr.SOURCE_ID" +
				" And TPend.DEAL_TYPE = TAppr.DEAL_TYPE" +
				" And TPend.DEAL_SUB_TYPE = TAppr.DEAL_SUB_TYPE" +
				" And TPend.BS_GL = TAppr.BS_GL" +
				" And TPend.PL_GL = TAppr.PL_GL" +
				" And TPend.GL_ENRICH_ID = TAppr.GL_ENRICH_ID) ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.SOURCE_ID_NT, TPend.SOURCE_ID," +
				"TPend.DEAL_TYPE, TPend.DEAL_SUB_TYPE, TPend.BS_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TPend.BS_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS BS_GL_DESC, " +
				"TPend.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TPend.PL_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS PL_GL_DESC," +
				"TPend.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID = TPend.GL_ENRICH_ID) AS GL_ENRICH_ID_DESC, " +
				"TPend.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS CUSTOMER_NAME, " +
				"TPend.CONTRACT_ID, " +
				"TPend.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.VISION_OUC AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS VISION_OUC_DESCRIPTION, " +
				"TPend.VISION_SBU_AT," +
				"TPend.VISION_SBU, " +
				"TPend.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS ACCOUNT_OFFICER_NAME, " +
				"TPend.RECORD_TYPE_NT," +
				"TPend.RECORD_TYPE, " +
				"TPend.POOL_CODE, (SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE = TPend.POOL_CODE AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS POOL_CODE_DESC, " +
				" TPend.CUSTOMER_EM_STATUS_NT," +
				"TPend.CUSTOMER_EM_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CUSTOMER_ENRICH_MAPPINGS_PEND TPend ");

		try
		{
			//check if the column [CUSTOMER_EM_STATUS] should be included in the query
			if (dObj.getCustomerEmStatus() != -1)
			{
				params.addElement(new Integer(dObj.getCustomerEmStatus()));
				CommonUtils.addToQuery("TAppr.CUSTOMER_EM_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_EM_STATUS = ?", strBufPending);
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

			//check if the column [SOURCE_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getSourceId()) && !"-1".equalsIgnoreCase(dObj.getSourceId()))
			{
				params.addElement(new Integer(dObj.getSourceId()));
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SOURCE_ID = ?", strBufPending);
			}

			//check if the column [DEAL_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDealType()))
			{
				params.addElement("%" + dObj.getDealType() + "%");
				CommonUtils.addToQuery("TAppr.DEAL_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEAL_TYPE LIKE ?", strBufPending);
			}

			//check if the column [DEAL_SUB_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getDealSubType()))
			{
				params.addElement("%" + dObj.getDealSubType() + "%");
				CommonUtils.addToQuery("TAppr.DEAL_SUB_TYPE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.DEAL_SUB_TYPE LIKE ?", strBufPending);
			}

			//check if the column [BS_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getBsGl()))
			{
				params.addElement("%" + dObj.getBsGl() + "%");
				CommonUtils.addToQuery("TAppr.BS_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BS_GL LIKE ?", strBufPending);
			}

			//check if the column [PL_GL] should be included in the query
			if (ValidationUtil.isValid(dObj.getPlGl()))
			{
				params.addElement("%" + dObj.getPlGl() + "%");
				CommonUtils.addToQuery("TAppr.PL_GL LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PL_GL LIKE ?", strBufPending);
			}

			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId() + "%");
				CommonUtils.addToQuery("TAppr.GL_ENRICH_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ENRICH_ID LIKE ?", strBufPending);
			}

			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ID LIKE ?", strBufPending);
			}

			//check if the column [CONTRACT_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement("%" + dObj.getContractId() + "%");
				CommonUtils.addToQuery("TAppr.CONTRACT_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CONTRACT_ID LIKE ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}

			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement("%" + dObj.getVisionSbu() + "%");
				CommonUtils.addToQuery("TAppr.VISION_SBU LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU LIKE ?", strBufPending);
			}

			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer() + "%");
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_OFFICER LIKE ?", strBufPending);
			}

			//check if the column [RECORD_TYPE] should be included in the query
			if (ValidationUtil.isValid(dObj.getRecordType()) && !"-1".equalsIgnoreCase(dObj.getRecordType()))
			{
				params.addElement(new Integer(dObj.getRecordType()));
				CommonUtils.addToQuery("TAppr.RECORD_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.RECORD_TYPE = ?", strBufPending);
			}

			//check if the column [POOL_CODE] should be included in the query
			if (ValidationUtil.isValid(dObj.getPoolCode()))
			{
				params.addElement("%" + dObj.getPoolCode() + "%");
				CommonUtils.addToQuery("TAppr.POOL_CODE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POOL_CODE LIKE ?", strBufPending);
			}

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
			String orderBy=" Order By COUNTRY, LE_BOOK, SOURCE_ID, DEAL_TYPE, DEAL_SUB_TYPE, BS_GL, PL_GL, GL_ENRICH_ID";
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
	public List<CustomerEnrichMappingsVb> getQueryResults(CustomerEnrichMappingsVb dObj, int intStatus){
		List<CustomerEnrichMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 8;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY, TAppr.LE_BOOK, " + 
				" TAppr.SOURCE_ID_NT, TAppr.SOURCE_ID," +
				" TAppr.DEAL_TYPE, TAppr.DEAL_SUB_TYPE, " + 
				" TAppr.BS_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TAppr.BS_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS BS_GL_DESC, " +
				" TAppr.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TAppr.PL_GL AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS PL_GL_DESC, " +
				" TAppr.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID = TAppr.GL_ENRICH_ID) AS GL_ENRICH_ID_DESC, " + 
				" TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS CUSTOMER_NAME, " + 
				" TAppr.CONTRACT_ID, " + 
				" TAppr.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.VISION_OUC AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS VISION_OUC_DESCRIPTION, " + 
				" TAppr.VISION_SBU_AT, TAppr.VISION_SBU, " + 
				" TAppr.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS ACCOUNT_OFFICER_NAME, " +
				" TAppr.RECORD_TYPE_NT, " +
				" TAppr.RECORD_TYPE, " + 
				" TAppr.POOL_CODE, (SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE = TAppr.POOL_CODE AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS POOL_CODE_DESC, " + 
				" TAppr.CUSTOMER_EM_STATUS_NT, " +
				" TAppr.CUSTOMER_EM_STATUS, TAppr.RECORD_INDICATOR_NT, " +
				" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER, " +
				" TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CUSTOMER_ENRICH_MAPPINGS TAppr " + 
				" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.SOURCE_ID = ? AND TAppr.DEAL_TYPE = ? " + 
		" AND TAppr.DEAL_SUB_TYPE = ? AND TAppr.BS_GL = ?  AND TAppr.PL_GL = ? AND TAppr.GL_ENRICH_ID = ? ");
		String strQueryPend = new String("Select TPend.COUNTRY, TPend.LE_BOOK, " +
				" TPend.SOURCE_ID_NT, TPend.SOURCE_ID," +
				" TPend.DEAL_TYPE, TPend.DEAL_SUB_TYPE, " + 
				" TPend.BS_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TPend.BS_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS BS_GL_DESC, " +
				" TPend.PL_GL, (SELECT GL_DESCRIPTION FROM GL_CODES WHERE VISION_GL = TPend.PL_GL AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS PL_GL_DESC, " +
				" TPend.GL_ENRICH_ID, (SELECT GL_ENRICH_DESCRIPTION FROM GL_ENRICH_IDS WHERE GL_ENRICH_ID = TPend.GL_ENRICH_ID) AS GL_ENRICH_ID_DESC, " + 
				" TPend.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS CUSTOMER_NAME, " + 
				" TPend.CONTRACT_ID, " + 
				" TPend.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.VISION_OUC AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS VISION_OUC_DESCRIPTION, " + 
				" TPend.VISION_SBU_AT, TPend.VISION_SBU, " + 
				" TPend.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS ACCOUNT_OFFICER_NAME, " +
				" TPend.RECORD_TYPE_NT, " +
				" TPend.RECORD_TYPE, " + 
				" TPend.POOL_CODE, (SELECT POOL_CODE_DESCRIPTION FROM POOL_CODES WHERE POOL_CODE = TPend.POOL_CODE AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS POOL_CODE_DESC, " + 
				" TPend.CUSTOMER_EM_STATUS_NT, " +
				" TPend.CUSTOMER_EM_STATUS, TPend.RECORD_INDICATOR_NT, " +
				" TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER, " +
				" TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " +
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " +
				" From CUSTOMER_ENRICH_MAPPINGS_PEND TPend " + 
				" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.SOURCE_ID = ? AND TPend.DEAL_TYPE = ? " + 
		" AND TPend.DEAL_SUB_TYPE = ? AND TPend.BS_GL = ?  AND TPend.PL_GL = ? AND TPend.GL_ENRICH_ID = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getSourceId());	//[SOURCE_ID]
		objParams[3] = new String(dObj.getDealType());	//[DEAL_TYPE]
		objParams[4] = new String(dObj.getDealSubType());	//[DEAL_SUB_TYPE]
		objParams[5] = new String(dObj.getBsGl());	//[BS_GL]
		objParams[6] = new String(dObj.getPlGl());	//[PL_GL]
		objParams[7] = new String(dObj.getGlEnrichId());	//[GL_ENRICH_ID]

		try{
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
	protected List<CustomerEnrichMappingsVb> selectApprovedRecord(CustomerEnrichMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<CustomerEnrichMappingsVb> doSelectPendingRecord(CustomerEnrichMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CustomerEnrichMappingsVb records){return records.getCustomerEmStatus();}
	@Override
	protected void setStatus(CustomerEnrichMappingsVb vObject,int status){vObject.setCustomerEmStatus(status);}
	@Override
	protected int doInsertionAppr(CustomerEnrichMappingsVb vObject){
		String query = "Insert Into CUSTOMER_ENRICH_MAPPINGS ( COUNTRY, LE_BOOK, SOURCE_ID_NT, SOURCE_ID, " +
		"DEAL_TYPE, DEAL_SUB_TYPE, BS_GL, PL_GL, GL_ENRICH_ID, CUSTOMER_ID, CONTRACT_ID, VISION_OUC, " +
		"VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, RECORD_TYPE_NT, RECORD_TYPE, POOL_CODE," +
		"CUSTOMER_EM_STATUS_NT, CUSTOMER_EM_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR," +
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getSourceIdNt(), vObject.getSourceId(),
				vObject.getDealType(),vObject.getDealSubType(), vObject.getBsGl(),vObject.getPlGl(),
				vObject.getGlEnrichId(),vObject.getCustomerId(), vObject.getContractId(), vObject.getVisionOuc(),
				vObject.getVisionSbuAt(),vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(), vObject.getRecordType(),vObject.getPoolCode(),
				vObject.getCustomerEmStatusNt(),vObject.getCustomerEmStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(CustomerEnrichMappingsVb vObject){
		String query = "Insert Into CUSTOMER_ENRICH_MAPPINGS_PEND ( COUNTRY, LE_BOOK, SOURCE_ID_NT, SOURCE_ID, " +
		"DEAL_TYPE, DEAL_SUB_TYPE, BS_GL, PL_GL, GL_ENRICH_ID, CUSTOMER_ID, CONTRACT_ID, VISION_OUC, " +
		"VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, RECORD_TYPE_NT, RECORD_TYPE, POOL_CODE," +
		"CUSTOMER_EM_STATUS_NT, CUSTOMER_EM_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR," +
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getSourceIdNt(), vObject.getSourceId(),
				vObject.getDealType(),vObject.getDealSubType(), vObject.getBsGl(),vObject.getPlGl(),
				vObject.getGlEnrichId(),vObject.getCustomerId(), vObject.getContractId(), vObject.getVisionOuc(),
				vObject.getVisionSbuAt(),vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(), vObject.getRecordType(),vObject.getPoolCode(),
				vObject.getCustomerEmStatusNt(),vObject.getCustomerEmStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(CustomerEnrichMappingsVb vObject){
		String query = "Insert Into CUSTOMER_ENRICH_MAPPINGS_PEND ( COUNTRY, LE_BOOK, SOURCE_ID_NT, SOURCE_ID, " +
		"DEAL_TYPE, DEAL_SUB_TYPE, BS_GL, PL_GL, GL_ENRICH_ID, CUSTOMER_ID, CONTRACT_ID, VISION_OUC, " +
		"VISION_SBU_AT, VISION_SBU, ACCOUNT_OFFICER, RECORD_TYPE_NT, RECORD_TYPE, POOL_CODE," +
		"CUSTOMER_EM_STATUS_NT, CUSTOMER_EM_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR," +
		"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),vObject.getSourceIdNt(), vObject.getSourceId(),
				vObject.getDealType(),vObject.getDealSubType(), vObject.getBsGl(),vObject.getPlGl(),
				vObject.getGlEnrichId(),vObject.getCustomerId(), vObject.getContractId(), vObject.getVisionOuc(),
				vObject.getVisionSbuAt(),vObject.getVisionSbu(), vObject.getAccountOfficer(), vObject.getRecordTypeNt(), vObject.getRecordType(),vObject.getPoolCode(),
				vObject.getCustomerEmStatusNt(),vObject.getCustomerEmStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doUpdateAppr(CustomerEnrichMappingsVb vObject){
		String query = "Update CUSTOMER_ENRICH_MAPPINGS Set SOURCE_ID_NT = ?, CUSTOMER_ID = ?, CONTRACT_ID = ?, " +
		"VISION_OUC = ?, VISION_SBU_AT = ?, VISION_SBU = ?, ACCOUNT_OFFICER = ?, RECORD_TYPE_NT = ?," +
		"RECORD_TYPE = ?, POOL_CODE = ?, CUSTOMER_EM_STATUS_NT = ?, CUSTOMER_EM_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND SOURCE_ID = ? AND DEAL_TYPE = ? AND DEAL_SUB_TYPE = ? AND BS_GL = ? AND PL_GL = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getSourceIdNt(),vObject.getCustomerId(),vObject.getContractId(), vObject.getVisionOuc(),
			vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getAccountOfficer(),
			vObject.getRecordTypeNt(),vObject.getRecordType(),vObject.getPoolCode(),vObject.getCustomerEmStatusNt(),vObject.getCustomerEmStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(),
			vObject.getDealType(), vObject.getDealSubType(), vObject.getBsGl(), vObject.getPlGl(), vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(CustomerEnrichMappingsVb vObject){
		String query = "Update CUSTOMER_ENRICH_MAPPINGS_PEND Set SOURCE_ID_NT = ?, CUSTOMER_ID = ?, CONTRACT_ID = ?, " +
		"VISION_OUC = ?, VISION_SBU_AT = ?, VISION_SBU = ?, ACCOUNT_OFFICER = ?, RECORD_TYPE_NT = ?," +
		"RECORD_TYPE = ?, POOL_CODE = ?, CUSTOMER_EM_STATUS_NT = ?, CUSTOMER_EM_STATUS = ?," +
		" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		"Where COUNTRY = ? AND LE_BOOK = ? AND SOURCE_ID = ? AND DEAL_TYPE = ? AND DEAL_SUB_TYPE = ? AND BS_GL = ? AND PL_GL = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getSourceIdNt(),vObject.getCustomerId(),vObject.getContractId(), vObject.getVisionOuc(),
			vObject.getVisionSbuAt(),vObject.getVisionSbu(),vObject.getAccountOfficer(),
			vObject.getRecordTypeNt(),vObject.getRecordType(),vObject.getPoolCode(),vObject.getCustomerEmStatusNt(),vObject.getCustomerEmStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(),
			vObject.getDealType(), vObject.getDealSubType(), vObject.getBsGl(), vObject.getPlGl(), vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doDeleteAppr(CustomerEnrichMappingsVb vObject){
		String query = "Delete From CUSTOMER_ENRICH_MAPPINGS Where COUNTRY = ? AND LE_BOOK = ? " +
				"AND SOURCE_ID = ? AND DEAL_TYPE = ? AND DEAL_SUB_TYPE = ? AND BS_GL = ? AND PL_GL = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(), vObject.getDealType(),
				vObject.getDealSubType(), vObject.getBsGl(), vObject.getPlGl(), vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(CustomerEnrichMappingsVb vObject){
		String query = "Delete From CUSTOMER_ENRICH_MAPPINGS_PEND Where COUNTRY = ? AND LE_BOOK = ? " +
						"AND SOURCE_ID = ? AND DEAL_TYPE = ? AND DEAL_SUB_TYPE = ? AND BS_GL = ? AND PL_GL = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getSourceId(), vObject.getDealType(),
						vObject.getDealSubType(), vObject.getBsGl(), vObject.getPlGl(), vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CustomerEnrichMappingsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",SOURCE_ID:" + vObject.getSourceId();
			strErrMsg =  strErrMsg + ",DEAL_TYPE:" + vObject.getDealType();
			strErrMsg =  strErrMsg + ",DEAL_SUB_TYPE:" + vObject.getDealSubType();
			strErrMsg =  strErrMsg + ",BS_GL:" + vObject.getBsGl();
			strErrMsg =  strErrMsg + ",PL_GL:" + vObject.getPlGl();
			strErrMsg =  strErrMsg + ",GL_ENRICH_ID:" + vObject.getGlEnrichId();
			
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
	protected String getAuditString(CustomerEnrichMappingsVb vObject){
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

			strAudit.append(vObject.getSourceIdNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getSourceId());
			strAudit.append("!|#");
			if(vObject.getDealType() != null)
				strAudit.append(vObject.getDealType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getDealSubType() != null)
				strAudit.append(vObject.getDealSubType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getBsGl() != null)
				strAudit.append(vObject.getBsGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPlGl() != null)
				strAudit.append(vObject.getPlGl().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getGlEnrichId() != null)
				strAudit.append(vObject.getGlEnrichId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getCustomerId() != null)
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getContractId() != null)
				strAudit.append(vObject.getContractId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getVisionSbuAt());
			strAudit.append("!|#");
			if(vObject.getVisionSbu() != null)
				strAudit.append(vObject.getVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountOfficer() != null)
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getRecordTypeNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1)
			{vObject.setRecordIndicator(0);}			
			strAudit.append(vObject.getRecordType());
			strAudit.append("!|#");
			if(vObject.getPoolCode() != null)
				strAudit.append(vObject.getPoolCode().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCustomerEmStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCustomerEmStatus());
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
	@Override
	protected void setServiceDefaults(){
		serviceName = "CustomerEnrichMappings";
		serviceDesc = CommonUtils.getResourceManger().getString("CustomerEnrichMappings");
		tableName = "CUSTOMER_ENRICH_MAPPINGS";
		childTableName = "CUSTOMER_ENRICH_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected String getBuildStatus(CustomerEnrichMappingsVb customerEnrichMappingsVb){
		return getBuildModuleStatus(customerEnrichMappingsVb.getCountry(), customerEnrichMappingsVb.getLeBook());
	}
}