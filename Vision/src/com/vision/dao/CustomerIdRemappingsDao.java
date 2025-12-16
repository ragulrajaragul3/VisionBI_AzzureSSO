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
import com.vision.vb.CustomerIdRemappingsVb;

public class CustomerIdRemappingsDao extends AbstractDao<CustomerIdRemappingsVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				CustomerIdRemappingsVb customerIdRemappingsVb = new CustomerIdRemappingsVb();
				customerIdRemappingsVb.setCountry(rs.getString("COUNTRY"));
				customerIdRemappingsVb.setLeBook(rs.getString("LE_BOOK"));
				customerIdRemappingsVb.setCustomerId(rs.getString("CUSTOMER_ID"));				
				customerIdRemappingsVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				if(rs.getString("CUSTOMER_NAME") != null){
					customerIdRemappingsVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				}else{
					customerIdRemappingsVb.setCustomerName("");
				}
				if(rs.getString("NEW_CUSTOMER_ID") != null){
					customerIdRemappingsVb.setNewCustomerId(rs.getString("NEW_CUSTOMER_ID"));
				}else{
					customerIdRemappingsVb.setNewCustomerId("");
				}
				if(rs.getString("NEW_CUSTOMER_NAME") != null){
					customerIdRemappingsVb.setNewCustomerName(rs.getString("NEW_CUSTOMER_NAME"));
				}else{
					customerIdRemappingsVb.setNewCustomerName("");
				}
				customerIdRemappingsVb.setCidRemapSequence(rs.getString("CID_REMAP_SEQUENCE"));
				if(rs.getString("VISION_OUC") != null){
					customerIdRemappingsVb.setVisionOuc(rs.getString("VISION_OUC"));
				}else{
					customerIdRemappingsVb.setVisionOuc("");
				}
				if(rs.getString("VISION_OUC_DESCRIPTION") != null){
					customerIdRemappingsVb.setVisionOucDesc(rs.getString("VISION_OUC_DESCRIPTION"));
				}else{
					customerIdRemappingsVb.setVisionOucDesc("");
				}
				if(rs.getString("NEW_VISION_OUC") != null){
					customerIdRemappingsVb.setNewVisionOuc(rs.getString("NEW_VISION_OUC"));
				}else{
					customerIdRemappingsVb.setNewVisionOuc("");
				}
				if(rs.getString("NEW_VISION_OUC_DESCRIPTION") != null){
					customerIdRemappingsVb.setNewVisionOucDesc(rs.getString("NEW_VISION_OUC_DESCRIPTION"));
				}else{
					customerIdRemappingsVb.setNewVisionOucDesc("");
				}
				customerIdRemappingsVb.setVisionSbuAt(rs.getInt("VISION_SBU_AT"));
				if(rs.getString("VISION_SBU") != null){
					customerIdRemappingsVb.setVisionSbu(rs.getString("VISION_SBU"));
				}else{
					customerIdRemappingsVb.setVisionSbu("");
				}				
				if(rs.getString("NEW_VISION_SBU") != null){
					customerIdRemappingsVb.setNewVisionSbu(rs.getString("NEW_VISION_SBU"));
				}else{
					customerIdRemappingsVb.setNewVisionSbu("");
				}				
				
				if(rs.getString("ACCOUNT_OFFICER") != null){
					customerIdRemappingsVb.setAccountOfficer(rs.getString("ACCOUNT_OFFICER"));
				}else{
					customerIdRemappingsVb.setAccountOfficer("");
				}
			
				if(rs.getString("ACCOUNT_OFFICER_NAME") != null){
					customerIdRemappingsVb.setAoName(rs.getString("ACCOUNT_OFFICER_NAME"));
				}else{
					customerIdRemappingsVb.setAoName("");
				}
				
				if(rs.getString("NEW_ACCOUNT_OFFICER") != null){
					customerIdRemappingsVb.setNewAccountOfficer(rs.getString("NEW_ACCOUNT_OFFICER"));
				}else{
					customerIdRemappingsVb.setNewAccountOfficer("");
				}
				
				if(rs.getString("NEW_ACCOUNT_OFFICER_NAME") != null){
					customerIdRemappingsVb.setNewAoName(rs.getString("NEW_ACCOUNT_OFFICER_NAME"));
				}else{
					customerIdRemappingsVb.setNewAoName("");
				}
				customerIdRemappingsVb.setPostedFlag(rs.getString("POSTED_FLAG"));
				customerIdRemappingsVb.setPostedDate(rs.getString("POSTED_DATE"));
				customerIdRemappingsVb.setEffectiveDate(rs.getString("EFFECTIVE_DATE"));
				customerIdRemappingsVb.setCidRemapStatusNt(rs.getInt("CID_REMAP_STATUS_NT"));
				customerIdRemappingsVb.setCidRemapStatus(rs.getInt("CID_REMAP_STATUS"));
				customerIdRemappingsVb.setDbStatus(rs.getInt("CID_REMAP_STATUS"));
				customerIdRemappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				customerIdRemappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				customerIdRemappingsVb.setMaker(rs.getLong("MAKER"));
				customerIdRemappingsVb.setVerifier(rs.getLong("VERIFIER"));
				customerIdRemappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				customerIdRemappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				customerIdRemappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				return customerIdRemappingsVb;
			}
		};
		return mapper;
	}
	
	public List<CustomerIdRemappingsVb> getQueryPopupResults(CustomerIdRemappingsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS CUSTOMER_NAME," +
				"TAppr.NEW_CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.NEW_CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS NEW_CUSTOMER_NAME," +
				"TAppr.CID_REMAP_SEQUENCE, " +
				"TAppr.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.VISION_OUC AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS VISION_OUC_DESCRIPTION," +
				"TAppr.NEW_VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.NEW_VISION_OUC AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS NEW_VISION_OUC_DESCRIPTION," +
				"TAppr.VISION_SBU_AT, TAppr.VISION_SBU, TAppr.NEW_VISION_SBU," +
				"TAppr.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS ACCOUNT_OFFICER_NAME," +
				"TAppr.NEW_ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.NEW_ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS NEW_ACCOUNT_OFFICER_NAME," +
				"TAppr.POSTED_FLAG, Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE," +
				"Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, TAppr.CID_REMAP_STATUS_NT," +
				"TAppr.CID_REMAP_STATUS, TAppr.RECORD_INDICATOR_NT," +
				"TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER," +
				"TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CUSTOMER_ID_REMAPPINGS TAppr  "); 

		String strWhereNotExists = new String(" Not Exists (Select * From CUSTOMER_ID_REMAPPINGS_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.CUSTOMER_ID = TAppr.CUSTOMER_ID" +
				" And TPend.CID_REMAP_SEQUENCE = TAppr.CID_REMAP_SEQUENCE) ");

		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS CUSTOMER_NAME," +
				"TPend.NEW_CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.NEW_CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS NEW_CUSTOMER_NAME," +
				"TPend.CID_REMAP_SEQUENCE, " +
				"TPend.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.VISION_OUC AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS VISION_OUC_DESCRIPTION," +
				"TPend.NEW_VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.NEW_VISION_OUC AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS NEW_VISION_OUC_DESCRIPTION," +
				"TPend.VISION_SBU_AT, TPend.VISION_SBU, TPend.NEW_VISION_SBU," +
				"TPend.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS ACCOUNT_OFFICER_NAME," +
				"TPend.NEW_ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.NEW_ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS NEW_ACCOUNT_OFFICER_NAME," +
				"TPend.POSTED_FLAG, Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE," +
				"Format(TPend.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, TPend.CID_REMAP_STATUS_NT," +
				"TPend.CID_REMAP_STATUS, TPend.RECORD_INDICATOR_NT," +
				"TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER," +
				"TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED," +
				"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From CUSTOMER_ID_REMAPPINGS_PEND TPend ");

		try
		{
			logger.info("Forming Dynamic query ");

			//check if the column [CID_REMAP_STATUS] should be included in the query
			if (dObj.getCidRemapStatus() != -1)
			{
				params.addElement(new Integer(dObj.getCidRemapStatus()));
				CommonUtils.addToQuery("TAppr.CID_REMAP_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CID_REMAP_STATUS = ?", strBufPending);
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

			//check if the column [CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement("%" + dObj.getCustomerId() + "%");
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CUSTOMER_ID LIKE ?", strBufPending);
			}

			//check if the column [NEW_CUSTOMER_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewCustomerId()))
			{
				params.addElement("%" + dObj.getNewCustomerId() + "%");
				CommonUtils.addToQuery("TAppr.NEW_CUSTOMER_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_CUSTOMER_ID LIKE ?", strBufPending);
			}

			//check if the column [CID_REMAP_SEQUENCE] should be included in the query
			if (ValidationUtil.isValid(dObj.getCidRemapSequence()))
			{
				params.addElement(new Integer(dObj.getCidRemapSequence()));
				CommonUtils.addToQuery("TAppr.CID_REMAP_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CID_REMAP_SEQUENCE = ?", strBufPending);
			}

			//check if the column [VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionOuc()))
			{
				params.addElement("%" + dObj.getVisionOuc() + "%");
				CommonUtils.addToQuery("TAppr.VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_OUC LIKE ?", strBufPending);
			}

			//check if the column [NEW_VISION_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewVisionOuc()))
			{
				params.addElement("%" + dObj.getNewVisionOuc() + "%");
				CommonUtils.addToQuery("TAppr.NEW_VISION_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_VISION_OUC LIKE ?", strBufPending);
			}

			//check if the column [VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getVisionSbu()))
			{
				params.addElement("%" + dObj.getVisionSbu() + "%");
				CommonUtils.addToQuery("TAppr.VISION_SBU LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.VISION_SBU LIKE ?", strBufPending);
			}

			//check if the column [NEW_VISION_SBU] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewVisionSbu()) && !"-1".equalsIgnoreCase(dObj.getNewVisionSbu()))
			{
				params.addElement("%" + dObj.getNewVisionSbu() + "%");
				CommonUtils.addToQuery("TAppr.NEW_VISION_SBU LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_VISION_SBU LIKE ?", strBufPending);
			}

			//check if the column [ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getAccountOfficer()))
			{
				params.addElement("%" + dObj.getAccountOfficer() + "%");
				CommonUtils.addToQuery("TAppr.ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.ACCOUNT_OFFICER LIKE ?", strBufPending);
			}

			//check if the column [NEW_ACCOUNT_OFFICER] should be included in the query
			if (ValidationUtil.isValid(dObj.getNewAccountOfficer()))
			{
				params.addElement("%" + dObj.getNewAccountOfficer() + "%");
				CommonUtils.addToQuery("TAppr.NEW_ACCOUNT_OFFICER LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.NEW_ACCOUNT_OFFICER LIKE ?", strBufPending);
			}

			//check if the column [POSTED_FLAG] should be included in the query
			if (ValidationUtil.isValid(dObj.getPostedFlag()) && !"-1".equalsIgnoreCase(dObj.getPostedFlag()))
			{
				params.addElement("%" + dObj.getPostedFlag() + "%");
				CommonUtils.addToQuery("TAppr.POSTED_FLAG LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.POSTED_FLAG LIKE ?", strBufPending);
			}

			if (ValidationUtil.isValid(dObj.getPostedDate()))
			{	
				String endDate=dObj.getPostedDate();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getPostedDate());
					CommonUtils.addToQuery("TAppr.POSTED_DATE = CONVERT(datetime, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.POSTED_DATE = CONVERT(datetime, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim()+" 00:00:00");
					params.addElement(endDate.trim()+" 23:59:59");
					CommonUtils.addToQuery("TAppr.POSTED_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.POSTED_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufPending);
				}
			}
			
			if (ValidationUtil.isValid(dObj.getEffectiveDate()))
			{	
				String endDate=dObj.getEffectiveDate();
				if(endDate.trim().indexOf(" ")>-1){
					params.addElement(dObj.getEffectiveDate());
					CommonUtils.addToQuery("TAppr.EFFECTIVE_DATE = CONVERT(datetime, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.EFFECTIVE_DATE = CONVERT(datetime, ?, 103) ", strBufPending);
				}else{
					params.addElement(endDate.trim()+" 00:00:00");
					params.addElement(endDate.trim()+" 23:59:59");
					CommonUtils.addToQuery("TAppr.EFFECTIVE_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufApprove);
					CommonUtils.addToQuery("TPend.EFFECTIVE_DATE BETWEEN CONVERT(datetime, ?, 103) AND CONVERT(datetime, ?, 103) ", strBufPending);
				}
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
			String orderBy=" Order By COUNTRY, LE_BOOK, CID_REMAP_SEQUENCE, CUSTOMER_ID";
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
	public List<CustomerIdRemappingsVb> getQueryResults(CustomerIdRemappingsVb dObj, int intStatus){

		List<CustomerIdRemappingsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		String strQueryAppr = new String("Select TAppr.COUNTRY, TAppr.LE_BOOK,  " + 
				" TAppr.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS CUSTOMER_NAME,  " + 
				" TAppr.NEW_CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TAppr.NEW_CUSTOMER_ID AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS NEW_CUSTOMER_NAME,  " +
				" TAppr.CID_REMAP_SEQUENCE,   " +
				" TAppr.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.VISION_OUC AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS VISION_OUC_DESCRIPTION,  " + 
				" TAppr.NEW_VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.NEW_VISION_OUC AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS NEW_VISION_OUC_DESCRIPTION,   " +
				" TAppr.VISION_SBU_AT, TAppr.VISION_SBU, TAppr.NEW_VISION_SBU,  " +
				" TAppr.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS ACCOUNT_OFFICER_NAME,  " + 
				" TAppr.NEW_ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TAppr.NEW_ACCOUNT_OFFICER AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS NEW_ACCOUNT_OFFICER_NAME,  " + 
				" TAppr.POSTED_FLAG, Format(TAppr.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE,  " +
				" Format(TAppr.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, TAppr.CID_REMAP_STATUS_NT,  " +
				" TAppr.CID_REMAP_STATUS, TAppr.RECORD_INDICATOR_NT,  " +
				" TAppr.RECORD_INDICATOR, TAppr.MAKER, TAppr.VERIFIER,  " +
				" TAppr.INTERNAL_STATUS, Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,  " +
				" Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION  " +
				" From CUSTOMER_ID_REMAPPINGS TAppr  " + 
		" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.CUSTOMER_ID = ? AND TAppr.CID_REMAP_SEQUENCE = ?");

		String strQueryPend = new String("Select TPend.COUNTRY, TPend.LE_BOOK,  " + 
				" TPend.CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS CUSTOMER_NAME,  " + 
				" TPend.NEW_CUSTOMER_ID, (SELECT CUSTOMER_NAME FROM CUSTOMERS WHERE CUSTOMER_ID = TPend.NEW_CUSTOMER_ID AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS NEW_CUSTOMER_NAME,  " +
				" TPend.CID_REMAP_SEQUENCE,   " +
				" TPend.VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.VISION_OUC AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS VISION_OUC_DESCRIPTION,  " + 
				" TPend.NEW_VISION_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.NEW_VISION_OUC AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS NEW_VISION_OUC_DESCRIPTION,   " +
				" TPend.VISION_SBU_AT, TPend.VISION_SBU, TPend.NEW_VISION_SBU,  " +
				" TPend.ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS ACCOUNT_OFFICER_NAME,  " + 
				" TPend.NEW_ACCOUNT_OFFICER, (Select AO_NAME from ACCOUNT_OFFICERS where ACCOUNT_OFFICER = TPend.NEW_ACCOUNT_OFFICER AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS NEW_ACCOUNT_OFFICER_NAME,  " + 
				" TPend.POSTED_FLAG, Format(TPend.POSTED_DATE, 'dd-MM-yyyy') POSTED_DATE,  " +
				" Format(TPend.EFFECTIVE_DATE, 'dd-MM-yyyy') EFFECTIVE_DATE, TPend.CID_REMAP_STATUS_NT,  " +
				" TPend.CID_REMAP_STATUS, TPend.RECORD_INDICATOR_NT,  " +
				" TPend.RECORD_INDICATOR, TPend.MAKER, TPend.VERIFIER,  " +
				" TPend.INTERNAL_STATUS, Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,  " +
				" Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION  " +
				" From CUSTOMER_ID_REMAPPINGS_PEND TPend  " + 
		" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.CUSTOMER_ID = ? AND TPend.CID_REMAP_SEQUENCE = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getCustomerId());	//[CUSTOMER_ID]
		objParams[3] = new Integer(dObj.getCidRemapSequence());	//[CID_REMAP_SEQUENCE]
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
	protected List<CustomerIdRemappingsVb> selectApprovedRecord(CustomerIdRemappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<CustomerIdRemappingsVb> doSelectPendingRecord(CustomerIdRemappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(CustomerIdRemappingsVb records){return records.getCidRemapStatus();}
	@Override
	protected void setStatus(CustomerIdRemappingsVb vObject,int status){vObject.setCidRemapStatus(status);}
	@Override
	protected int doInsertionAppr(CustomerIdRemappingsVb vObject){
		String query = "Insert Into CUSTOMER_ID_REMAPPINGS ( COUNTRY, LE_BOOK, CUSTOMER_ID, NEW_CUSTOMER_ID, " +
		"CID_REMAP_SEQUENCE, VISION_OUC, NEW_VISION_OUC, VISION_SBU_AT, VISION_SBU, NEW_VISION_SBU,ACCOUNT_OFFICER," +
		" NEW_ACCOUNT_OFFICER, POSTED_FLAG, POSTED_DATE, EFFECTIVE_DATE, CID_REMAP_STATUS_NT, CID_REMAP_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  CONVERT(date, ?, 103), " +
		"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),
				vObject.getCustomerId(), vObject.getNewCustomerId(),vObject.getCidRemapSequence(),
				vObject.getVisionOuc(), vObject.getNewVisionOuc(),vObject.getVisionSbuAt(),
				vObject.getVisionSbu(),vObject.getNewVisionSbu(),vObject.getAccountOfficer(), vObject.getNewAccountOfficer(),
				vObject.getPostedFlag(),vObject.getPostedDate(),vObject.getEffectiveDate(),
				vObject.getCidRemapStatusNt(),vObject.getCidRemapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doInsertionPend(CustomerIdRemappingsVb vObject){
		String query = "Insert Into CUSTOMER_ID_REMAPPINGS_PEND ( COUNTRY, LE_BOOK, CUSTOMER_ID, NEW_CUSTOMER_ID, " +
		"CID_REMAP_SEQUENCE, VISION_OUC, NEW_VISION_OUC, VISION_SBU_AT, VISION_SBU, NEW_VISION_SBU,ACCOUNT_OFFICER," +
		" NEW_ACCOUNT_OFFICER, POSTED_FLAG, POSTED_DATE, EFFECTIVE_DATE, CID_REMAP_STATUS_NT, CID_REMAP_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  CONVERT(date, ?, 103), " +
		"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),
				vObject.getCustomerId(), vObject.getNewCustomerId(),vObject.getCidRemapSequence(),
				vObject.getVisionOuc(), vObject.getNewVisionOuc(),vObject.getVisionSbuAt(),
				vObject.getVisionSbu(),vObject.getNewVisionSbu(),vObject.getAccountOfficer(), vObject.getNewAccountOfficer(),
				vObject.getPostedFlag(),vObject.getPostedDate(),vObject.getEffectiveDate(),
				vObject.getCidRemapStatusNt(),vObject.getCidRemapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(CustomerIdRemappingsVb vObject){
		String query = "Insert Into CUSTOMER_ID_REMAPPINGS_PEND ( COUNTRY, LE_BOOK, CUSTOMER_ID, NEW_CUSTOMER_ID, " +
		"CID_REMAP_SEQUENCE, VISION_OUC, NEW_VISION_OUC, VISION_SBU_AT, VISION_SBU, NEW_VISION_SBU,ACCOUNT_OFFICER," +
		" NEW_ACCOUNT_OFFICER, POSTED_FLAG, POSTED_DATE, EFFECTIVE_DATE, CID_REMAP_STATUS_NT, CID_REMAP_STATUS, " +
		"RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," +
		"DATE_LAST_MODIFIED, DATE_CREATION) " +
		"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?,  CONVERT(date, ?, 103), " +
		"CONVERT(date, ?, 103), ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = { vObject.getCountry(),vObject.getLeBook(),
				vObject.getCustomerId(), vObject.getNewCustomerId(),vObject.getCidRemapSequence(),
				vObject.getVisionOuc(), vObject.getNewVisionOuc(),vObject.getVisionSbuAt(),
				vObject.getVisionSbu(),vObject.getNewVisionSbu(),vObject.getAccountOfficer(), vObject.getNewAccountOfficer(),
				vObject.getPostedFlag(),vObject.getPostedDate(),vObject.getEffectiveDate(),
				vObject.getCidRemapStatusNt(),vObject.getCidRemapStatus(),
				vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
				vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doUpdateAppr(CustomerIdRemappingsVb vObject){
		String query = "Update CUSTOMER_ID_REMAPPINGS Set NEW_CUSTOMER_ID = ?, VISION_OUC = ?, NEW_VISION_OUC = ?, " +
		" VISION_SBU_AT = ?, VISION_SBU = ?, NEW_VISION_SBU = ?, ACCOUNT_OFFICER = ?, NEW_ACCOUNT_OFFICER = ?," +
		" POSTED_FLAG = ?, POSTED_DATE = CONVERT(date, ?, 103), EFFECTIVE_DATE = CONVERT(date, ?, 103)," +
		" CID_REMAP_STATUS_NT = ?, CID_REMAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		" Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ? AND CID_REMAP_SEQUENCE = ?";
		Object[] args = {vObject.getNewCustomerId(),vObject.getVisionOuc(),vObject.getNewVisionOuc(), 
			vObject.getVisionSbuAt(),vObject.getVisionSbu(), vObject.getNewVisionSbu(),vObject.getAccountOfficer(), vObject.getNewAccountOfficer(),
			vObject.getPostedFlag(),vObject.getPostedDate(),vObject.getEffectiveDate(),vObject.getCidRemapStatusNt(),vObject.getCidRemapStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId(),vObject.getCidRemapSequence()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(CustomerIdRemappingsVb vObject){
		String query = "Update CUSTOMER_ID_REMAPPINGS_PEND Set NEW_CUSTOMER_ID = ?, VISION_OUC = ?, NEW_VISION_OUC = ?, " +
		" VISION_SBU_AT = ?, VISION_SBU = ?, NEW_VISION_SBU = ?, ACCOUNT_OFFICER = ?, NEW_ACCOUNT_OFFICER = ?," +
		" POSTED_FLAG = ?, POSTED_DATE = CONVERT(date, ?, 103), EFFECTIVE_DATE = CONVERT(date, ?, 103)," +
		" CID_REMAP_STATUS_NT = ?, CID_REMAP_STATUS = ?, RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?," +
		" MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " +
		" Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ? AND CID_REMAP_SEQUENCE = ?";
		Object[] args = {vObject.getNewCustomerId(),vObject.getVisionOuc(),vObject.getNewVisionOuc(), 
			vObject.getVisionSbuAt(),vObject.getVisionSbu(), vObject.getNewVisionSbu(),vObject.getAccountOfficer(), vObject.getNewAccountOfficer(),
			vObject.getPostedFlag(),vObject.getPostedDate(),vObject.getEffectiveDate(),vObject.getCidRemapStatusNt(),vObject.getCidRemapStatus(),
			vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId(),vObject.getCidRemapSequence()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int doDeleteAppr(CustomerIdRemappingsVb vObject){
		String query = "Delete From CUSTOMER_ID_REMAPPINGS Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ? AND CID_REMAP_SEQUENCE = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId(), vObject.getCidRemapSequence()};
		return getJdbcTemplate().update(query,args);
	}	
	@Override
	protected int deletePendingRecord(CustomerIdRemappingsVb vObject){
		String query = "Delete From CUSTOMER_ID_REMAPPINGS_PEND Where COUNTRY = ? AND LE_BOOK = ? AND CUSTOMER_ID = ? AND CID_REMAP_SEQUENCE = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getCustomerId(), vObject.getCidRemapSequence()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(CustomerIdRemappingsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + ",LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + ",CUSTOMER_ID:" + vObject.getCustomerId();
			strErrMsg =  strErrMsg + ",CID_REMAP_SEQUENCE:" + vObject.getCidRemapSequence();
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
	protected String getAuditString(CustomerIdRemappingsVb vObject){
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

			if(vObject.getCustomerId() != null)
				strAudit.append(vObject.getCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getNewCustomerId() != null)
				strAudit.append(vObject.getNewCustomerId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCidRemapSequence());
			strAudit.append("!|#");
			if(vObject.getVisionOuc() != null)
				strAudit.append(vObject.getVisionOuc().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getNewVisionOuc() != null)
				strAudit.append(vObject.getNewVisionOuc().trim());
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

			if(vObject.getNewVisionSbu() != null)
				strAudit.append(vObject.getNewVisionSbu().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getAccountOfficer() != null)
				strAudit.append(vObject.getAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getNewAccountOfficer() != null)
				strAudit.append(vObject.getNewAccountOfficer().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPostedFlag() != null)
				strAudit.append(vObject.getPostedFlag().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getPostedDate() != null)
				strAudit.append(vObject.getPostedDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			if(vObject.getEffectiveDate() != null)
				strAudit.append(vObject.getEffectiveDate().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getCidRemapStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getCidRemapStatus());
			strAudit.append("!|#");
			strAudit.append(vObject.getRecordIndicatorNt());
			strAudit.append("!|#");
			if(vObject.getRecordIndicator() == -1)
			{vObject.setRecordIndicator(0);}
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
		serviceName = "CustomerIdRemappings";
		serviceDesc = CommonUtils.getResourceManger().getString("CustomerIdRemappings");
		tableName = "CUSTOMER_ID_REMAPPINGS";
		childTableName = "CUSTOMER_ID_REMAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}	
	@Override
	protected String getBuildStatus(CustomerIdRemappingsVb customerIdRemappingsVb){
		return getBuildModuleStatus(customerIdRemappingsVb.getCountry(), customerIdRemappingsVb.getLeBook());
	}
	
}
