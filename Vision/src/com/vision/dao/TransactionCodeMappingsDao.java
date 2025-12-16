package com.vision.dao;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.TransactionCodeMappingsVb;

public class TransactionCodeMappingsDao extends AbstractDao<TransactionCodeMappingsVb>{
	
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				TransactionCodeMappingsVb transactionCodeMappingsVb = new TransactionCodeMappingsVb();
				transactionCodeMappingsVb.setCountry(rs.getString("COUNTRY"));
				transactionCodeMappingsVb.setLeBook(rs.getString("LE_BOOK"));
				transactionCodeMappingsVb.setTransactionCodeGroup(rs.getString("TRANSACTION_CODE_GROUP"));
				transactionCodeMappingsVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				transactionCodeMappingsVb.setTaxAllowable(rs.getString("TAX_ALLOWABLE"));
				transactionCodeMappingsVb.setMrlLineDr(rs.getString("MRL_LINE_DR"));
				transactionCodeMappingsVb.setMrlLineCr(rs.getString("MRL_LINE_CR"));
				transactionCodeMappingsVb.setProduct(rs.getString("PRODUCT"));
				transactionCodeMappingsVb.setProcessOuc(rs.getString("PROCESS_OUC"));
				if(rs.getString("OUC_OVERRIDE")!= null){
					transactionCodeMappingsVb.setOucOverride((rs.getString("OUC_OVERRIDE")));
				}else{
					transactionCodeMappingsVb.setOucOverride("");
				}
				transactionCodeMappingsVb.setTransCodeMappingsStatusNt(rs.getInt("TRANS_CODE_MAPPINGS_STATUS_NT"));
				transactionCodeMappingsVb.setTransCodeMappingsStatus(rs.getInt("TRANS_CODE_MAPPINGS_STATUS"));
				transactionCodeMappingsVb.setDbStatus(rs.getInt("TRANS_CODE_MAPPINGS_STATUS"));
				transactionCodeMappingsVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				transactionCodeMappingsVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				transactionCodeMappingsVb.setMaker(rs.getLong("MAKER"));
				transactionCodeMappingsVb.setVerifier(rs.getLong("VERIFIER"));
				transactionCodeMappingsVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				transactionCodeMappingsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				transactionCodeMappingsVb.setDateCreation(rs.getString("DATE_CREATION"));
				transactionCodeMappingsVb.setTransactionCodeGroupDesc(rs.getString("TRANS_CODE_GROUP_DESC"));
				transactionCodeMappingsVb.setGlEnrichIdDesc(rs.getString("GL_ENRICH_DESCRIPTION"));
				transactionCodeMappingsVb.setMrlLineDrDesc(rs.getString("MRL_LINE_DR_DESCRIPTION"));
				transactionCodeMappingsVb.setMrlLineCrDesc(rs.getString("MRL_LINE_CR_DESCRIPTION"));
				transactionCodeMappingsVb.setProductDesc(rs.getString("PRODUCT_DESCRIPTION"));
				transactionCodeMappingsVb.setProcessOucDesc(rs.getString("PROCESS_OUC_DESCRIPTION"));
				transactionCodeMappingsVb.setOucOverrideDesc(rs.getString("OUC_OVERRIDE_DESCRIPTION"));
				if(rs.getString("OUC_OVERRIDE_DESCRIPTION")!= null){
					transactionCodeMappingsVb.setOucOverrideDesc((rs.getString("OUC_OVERRIDE_DESCRIPTION")));
				}else{
					transactionCodeMappingsVb.setOucOverrideDesc("");
				}
				return transactionCodeMappingsVb;
			}
		};
		return mapper;
	}
	public List<TransactionCodeMappingsVb> getQueryPopupResults(TransactionCodeMappingsVb dObj){

		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				"TAppr.LE_BOOK, TAppr.TRANSACTION_CODE_GROUP, (Select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS where TRANSACTION_CODE_GROUP = TAppr.TRANSACTION_CODE_GROUP AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS TRANS_CODE_GROUP_DESC," +
				"TAppr.GL_ENRICH_ID, (Select GL_ENRICH_DESCRIPTION from GL_ENRICH_IDS where GL_ENRICH_ID = TAppr.GL_ENRICH_ID) AS GL_ENRICH_DESCRIPTION," +
				"TAppr.TAX_ALLOWABLE, TAppr.MRL_LINE_DR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TAppr.MRL_LINE_DR) AS MRL_LINE_DR_DESCRIPTION," +
				"TAppr.MRL_LINE_CR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TAppr.MRL_LINE_CR) AS MRL_LINE_CR_DESCRIPTION," +
				"TAppr.PRODUCT, (Select PRODUCT_DESCRIPTION from PRODUCT_CODES where PRODUCT = TAppr.PRODUCT) AS PRODUCT_DESCRIPTION," +
				"TAppr.PROCESS_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.PROCESS_OUC) AS PROCESS_OUC_DESCRIPTION," +
				"TAppr.OUC_OVERRIDE, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.OUC_OVERRIDE) AS OUC_OVERRIDE_DESCRIPTION," +
				"TAppr.TRANS_CODE_MAPPINGS_STATUS_NT, TAppr.TRANS_CODE_MAPPINGS_STATUS," +
				"TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR," +
				"TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS," +
				"Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODE_MAPPINGS TAppr ");
		String strWhereNotExists = new String(" Not Exists (Select * From TRANSACTION_CODE_MAPPINGS_PEND TPend" +
				" Where TPend.COUNTRY = TAppr.COUNTRY" +
				" And TPend.LE_BOOK = TAppr.LE_BOOK" +
				" And TPend.GL_ENRICH_ID = TAppr.GL_ENRICH_ID" +
				" And TPend.TRANSACTION_CODE_GROUP = TAppr.TRANSACTION_CODE_GROUP) "); 
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				"TPend.LE_BOOK, TPend.TRANSACTION_CODE_GROUP, (Select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS where TRANSACTION_CODE_GROUP = TPend.TRANSACTION_CODE_GROUP AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS TRANS_CODE_GROUP_DESC," +
				"TPend.GL_ENRICH_ID, (Select GL_ENRICH_DESCRIPTION from GL_ENRICH_IDS where GL_ENRICH_ID = TPend.GL_ENRICH_ID) AS GL_ENRICH_DESCRIPTION," +
				"TPend.TAX_ALLOWABLE, TPend.MRL_LINE_DR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TPend.MRL_LINE_DR) AS MRL_LINE_DR_DESCRIPTION," +
				"TPend.MRL_LINE_CR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TPend.MRL_LINE_CR) AS MRL_LINE_CR_DESCRIPTION," +
				"TPend.PRODUCT, (Select PRODUCT_DESCRIPTION from PRODUCT_CODES where PRODUCT = TPend.PRODUCT) AS PRODUCT_DESCRIPTION," +
				"TPend.PROCESS_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.PROCESS_OUC) AS PROCESS_OUC_DESCRIPTION," +
				"TPend.OUC_OVERRIDE, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.OUC_OVERRIDE) AS OUC_OVERRIDE_DESCRIPTION," +
				"TPend.TRANS_CODE_MAPPINGS_STATUS_NT, TPend.TRANS_CODE_MAPPINGS_STATUS," +
				"TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR," +
				"TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS," +
				"Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
				" From TRANSACTION_CODE_MAPPINGS_PEND TPend ");

		try
		{
			//check if the column [TRANS_CODE_MAPPINGS_STATUS] should be included in the query
			if (dObj.getTransCodeMappingsStatus() != -1)
			{
				params.addElement(new Integer(dObj.getTransCodeMappingsStatus()));
				CommonUtils.addToQuery("TAppr.TRANS_CODE_MAPPINGS_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANS_CODE_MAPPINGS_STATUS = ?", strBufPending);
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

			//check if the column [TRANSACTION_CODE_GROUP] should be included in the query
			if (ValidationUtil.isValid(dObj.getTransactionCodeGroup()))
			{
				params.addElement("%" + dObj.getTransactionCodeGroup() + "%");
				CommonUtils.addToQuery("TAppr.TRANSACTION_CODE_GROUP LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TRANSACTION_CODE_GROUP LIKE ?", strBufPending);
			}

			//check if the column [GL_ENRICH_ID] should be included in the query
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId() + "%");
				CommonUtils.addToQuery("TAppr.GL_ENRICH_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.GL_ENRICH_ID LIKE ?", strBufPending);
			}

			//check if the column [TAX_ALLOWABLE] should be included in the query
			if (ValidationUtil.isValid(dObj.getTaxAllowable()))
			{
				params.addElement(new BigDecimal(dObj.getTaxAllowable()));
				CommonUtils.addToQuery("TAppr.TAX_ALLOWABLE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TAX_ALLOWABLE = ?", strBufPending);
			}

			//check if the column [MRL_LINE_DR] should be included in the query
			if (ValidationUtil.isValid(dObj.getMrlLineDr()))
			{
				params.addElement("%" + dObj.getMrlLineDr() + "%");
				CommonUtils.addToQuery("TAppr.MRL_LINE_DR LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE_DR LIKE ?", strBufPending);
			}

			//check if the column [MRL_LINE_CR] should be included in the query
			if (ValidationUtil.isValid(dObj.getMrlLineCr()))
			{
				params.addElement("%" + dObj.getMrlLineCr() + "%");
				CommonUtils.addToQuery("TAppr.MRL_LINE_CR LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MRL_LINE_CR LIKE ?", strBufPending);
			}

			//check if the column [PRODUCT] should be included in the query
			if (ValidationUtil.isValid(dObj.getProduct()))
			{
				params.addElement("%" + dObj.getProduct() + "%");
				CommonUtils.addToQuery("TAppr.PRODUCT LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PRODUCT LIKE ?", strBufPending);
			}

			//check if the column [PROCESS_OUC] should be included in the query
			if (ValidationUtil.isValid(dObj.getProcessOuc()))
			{
				params.addElement("%" + dObj.getProcessOuc() + "%");
				CommonUtils.addToQuery("TAppr.PROCESS_OUC LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PROCESS_OUC LIKE ?", strBufPending);
			}

			//check if the column [OUC_OVERRIDE] should be included in the query
			if (ValidationUtil.isValid(dObj.getOucOverride()))
			{
				params.addElement("%" + dObj.getOucOverride() + "%");
				CommonUtils.addToQuery("TAppr.OUC_OVERRIDE LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.OUC_OVERRIDE LIKE ?", strBufPending);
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
			String orderBy=" Order By COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP, GL_ENRICH_ID ";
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
	public List<TransactionCodeMappingsVb> getQueryResults(TransactionCodeMappingsVb dObj, int intStatus){
		setServiceDefaults();
		List<TransactionCodeMappingsVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		String strQueryAppr = new String(" Select TAppr.COUNTRY, TAppr.LE_BOOK, " +   
				" TAppr.TRANSACTION_CODE_GROUP, (Select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS where TRANSACTION_CODE_GROUP = TAppr.TRANSACTION_CODE_GROUP AND COUNTRY = TAppr.COUNTRY AND LE_BOOK = TAppr.LE_BOOK) AS TRANS_CODE_GROUP_DESC, " +   
				" TAppr.GL_ENRICH_ID, (Select GL_ENRICH_DESCRIPTION from GL_ENRICH_IDS where GL_ENRICH_ID = TAppr.GL_ENRICH_ID) AS GL_ENRICH_DESCRIPTION,  " + 
				" RTRIM(LTRIM(format(TAppr.TAX_ALLOWABLE,'N2'))) TAX_ALLOWABLE," +  
				" TAppr.MRL_LINE_DR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TAppr.MRL_LINE_DR) AS MRL_LINE_DR_DESCRIPTION, " +  
				" TAppr.MRL_LINE_CR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TAppr.MRL_LINE_CR) AS MRL_LINE_CR_DESCRIPTION, " + 
				" TAppr.PRODUCT, (Select PRODUCT_DESCRIPTION from PRODUCT_CODES where PRODUCT = TAppr.PRODUCT) AS PRODUCT_DESCRIPTION,  " + 
				" TAppr.PROCESS_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.PROCESS_OUC) AS PROCESS_OUC_DESCRIPTION, " + 
				" TAppr.OUC_OVERRIDE,  (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TAppr.OUC_OVERRIDE) AS OUC_OVERRIDE_DESCRIPTION, " + 
				" TAppr.TRANS_CODE_MAPPINGS_STATUS_NT, TAppr.TRANS_CODE_MAPPINGS_STATUS, TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR, " + 
				" TAppr.MAKER, TAppr.VERIFIER, TAppr.INTERNAL_STATUS, " + 
				" Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " + 
				" From TRANSACTION_CODE_MAPPINGS TAppr  " + 
		" Where TAppr.COUNTRY = ? AND TAppr.LE_BOOK = ? AND TAppr.TRANSACTION_CODE_GROUP = ?  AND TAppr.GL_ENRICH_ID = ?");

		String strQueryPend = new String(" Select TPend.COUNTRY, TPend.LE_BOOK, " +   
				" TPend.TRANSACTION_CODE_GROUP, (Select TRANS_CODE_GROUP_DESC from TRANSACTION_CODE_GROUPS where TRANSACTION_CODE_GROUP = TPend.TRANSACTION_CODE_GROUP AND COUNTRY = TPend.COUNTRY AND LE_BOOK = TPend.LE_BOOK) AS TRANS_CODE_GROUP_DESC, " +   
				" TPend.GL_ENRICH_ID, (Select GL_ENRICH_DESCRIPTION from GL_ENRICH_IDS where GL_ENRICH_ID = TPend.GL_ENRICH_ID) AS GL_ENRICH_DESCRIPTION,  " + 
				" RTRIM(LTRIM(format(TPend.TAX_ALLOWABLE,'N2'))) TAX_ALLOWABLE, " +  
				" TPend.MRL_LINE_DR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TPend.MRL_LINE_DR) AS MRL_LINE_DR_DESCRIPTION, " +  
				" TPend.MRL_LINE_CR, (Select MRL_DESCRIPTION from MRL_LINES where MRL_LINE = TPend.MRL_LINE_CR) AS MRL_LINE_CR_DESCRIPTION, " + 
				" TPend.PRODUCT, (Select PRODUCT_DESCRIPTION from PRODUCT_CODES where PRODUCT = TPend.PRODUCT) AS PRODUCT_DESCRIPTION,  " + 
				" TPend.PROCESS_OUC, (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.PROCESS_OUC) AS PROCESS_OUC_DESCRIPTION, " + 
				" TPend.OUC_OVERRIDE,  (Select OUC_DESCRIPTION from OUC_CODES where VISION_OUC = TPend.OUC_OVERRIDE) AS OUC_OVERRIDE_DESCRIPTION, " + 
				" TPend.TRANS_CODE_MAPPINGS_STATUS_NT, TPend.TRANS_CODE_MAPPINGS_STATUS, TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR, " + 
				" TPend.MAKER, TPend.VERIFIER, TPend.INTERNAL_STATUS, " + 
				" Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION " + 
				" From TRANSACTION_CODE_MAPPINGS_PEND TPend  " + 
		" Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.TRANSACTION_CODE_GROUP = ? AND TPend.GL_ENRICH_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());	//[COUNTRY]
		objParams[1] = new String(dObj.getLeBook());	//[LE_BOOK]
		objParams[2] = new String(dObj.getTransactionCodeGroup());	//[TRANSACTION_CODE_GROUP]
		objParams[3] = new String(dObj.getGlEnrichId());	//[GL_ENRICH_ID]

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
	protected List<TransactionCodeMappingsVb> selectApprovedRecord(TransactionCodeMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_ZERO);
	}
	@Override
	protected List<TransactionCodeMappingsVb> doSelectPendingRecord(TransactionCodeMappingsVb vObject){
		return getQueryResults(vObject, Constants.STATUS_PENDING);
	}
	@Override
	protected int getStatus(TransactionCodeMappingsVb records){return records.getTransCodeMappingsStatus();}
	@Override
	protected void setStatus(TransactionCodeMappingsVb vObject,int status){vObject.setTransCodeMappingsStatus(status);}
	@Override
	protected int doInsertionAppr(TransactionCodeMappingsVb vObject){
		String query = "Insert Into TRANSACTION_CODE_MAPPINGS ( COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP,"+
			"GL_ENRICH_ID, TAX_ALLOWABLE, MRL_LINE_DR, MRL_LINE_CR, PRODUCT, PROCESS_OUC, OUC_OVERRIDE, " +
			"TRANS_CODE_MAPPINGS_STATUS_NT, TRANS_CODE_MAPPINGS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR," +
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(), vObject.getTransactionCodeGroup(), vObject.getGlEnrichId(),
				vObject.getTaxAllowable(), vObject.getMrlLineDr(),vObject.getMrlLineCr(), vObject.getProduct(),vObject.getProcessOuc(),vObject.getOucOverride(),
				vObject.getTransCodeMappingsStatusNt(),vObject.getTransCodeMappingsStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPend(TransactionCodeMappingsVb vObject){
		String query = "Insert Into TRANSACTION_CODE_MAPPINGS_PEND ( COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP,"+
			"GL_ENRICH_ID, TAX_ALLOWABLE, MRL_LINE_DR, MRL_LINE_CR, PRODUCT, PROCESS_OUC, OUC_OVERRIDE, " +
			"TRANS_CODE_MAPPINGS_STATUS_NT, TRANS_CODE_MAPPINGS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR," +
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , GetDate())";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(), vObject.getTransactionCodeGroup(), vObject.getGlEnrichId(),
			vObject.getTaxAllowable(), vObject.getMrlLineDr(),vObject.getMrlLineCr(), vObject.getProduct(),vObject.getProcessOuc(),vObject.getOucOverride(),
			vObject.getTransCodeMappingsStatusNt(),vObject.getTransCodeMappingsStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(TransactionCodeMappingsVb vObject){
		String query = "Insert Into TRANSACTION_CODE_MAPPINGS_PEND ( COUNTRY, LE_BOOK, TRANSACTION_CODE_GROUP,"+
			"GL_ENRICH_ID, TAX_ALLOWABLE, MRL_LINE_DR, MRL_LINE_CR, PRODUCT, PROCESS_OUC, OUC_OVERRIDE, " +
			"TRANS_CODE_MAPPINGS_STATUS_NT, TRANS_CODE_MAPPINGS_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR," +
			"MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION)"+
			"Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate() , CONVERT(datetime, ?, 103))";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(), vObject.getTransactionCodeGroup(), vObject.getGlEnrichId(),
			vObject.getTaxAllowable(), vObject.getMrlLineDr(),vObject.getMrlLineCr(), vObject.getProduct(),vObject.getProcessOuc(),vObject.getOucOverride(),
			vObject.getTransCodeMappingsStatusNt(),vObject.getTransCodeMappingsStatus(),vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};  
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(TransactionCodeMappingsVb vObject){
		String query = "Update TRANSACTION_CODE_MAPPINGS Set TAX_ALLOWABLE = ?, MRL_LINE_DR = ?, MRL_LINE_CR = ?, PRODUCT = ?, PROCESS_OUC = ?, OUC_OVERRIDE = ?, "+
			"TRANS_CODE_MAPPINGS_STATUS_NT = ?, TRANS_CODE_MAPPINGS_STATUS = ?, RECORD_INDICATOR_NT = ?, "+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()" +
			" Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getTaxAllowable(),vObject.getMrlLineDr(),vObject.getMrlLineCr(),vObject.getProduct(),vObject.getProcessOuc(),
			vObject.getOucOverride(),
			vObject.getTransCodeMappingsStatusNt(),vObject.getTransCodeMappingsStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdatePend(TransactionCodeMappingsVb vObject){
		String query = "Update TRANSACTION_CODE_MAPPINGS_PEND Set TAX_ALLOWABLE = ?, MRL_LINE_DR = ?, MRL_LINE_CR = ?, PRODUCT = ?, PROCESS_OUC = ?, OUC_OVERRIDE = ?, "+
			"TRANS_CODE_MAPPINGS_STATUS_NT = ?, TRANS_CODE_MAPPINGS_STATUS = ?, RECORD_INDICATOR_NT = ?, "+
			"RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate()" +
			" Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getTaxAllowable(),vObject.getMrlLineDr(),vObject.getMrlLineCr(),vObject.getProduct(),vObject.getProcessOuc(),
			vObject.getOucOverride(),
			vObject.getTransCodeMappingsStatusNt(),vObject.getTransCodeMappingsStatus(), vObject.getRecordIndicatorNt(),vObject.getRecordIndicator(),vObject.getMaker(),
			vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	protected int doDeleteAppr(TransactionCodeMappingsVb vObject){
		String query = "Delete From TRANSACTION_CODE_MAPPINGS	Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int deletePendingRecord(TransactionCodeMappingsVb vObject){
		String query = "Delete From TRANSACTION_CODE_MAPPINGS_PEND	Where COUNTRY = ? AND LE_BOOK = ? AND TRANSACTION_CODE_GROUP = ? AND GL_ENRICH_ID = ?";
		Object[] args = {vObject.getCountry(),vObject.getLeBook(),vObject.getTransactionCodeGroup(),vObject.getGlEnrichId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(TransactionCodeMappingsVb vObject, String strOperation){
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try{
			strErrMsg =  strErrMsg + "COUNTRY: " + vObject.getCountry();
			strErrMsg =  strErrMsg + "LE_BOOK: " + vObject.getLeBook();
			strErrMsg =  strErrMsg + "TRANSACTION_CODE_GROUP: " + vObject.getTransactionCodeGroup();
			strErrMsg =  strErrMsg + "GL_ENRICH_ID: " + vObject.getGlEnrichId();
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
	protected String getAuditString(TransactionCodeMappingsVb vObject){
		StringBuffer strAudit = new StringBuffer("");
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

		if(vObject.getTransactionCodeGroup() != null)
			strAudit.append(vObject.getTransactionCodeGroup().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getGlEnrichId() != null)
			strAudit.append(vObject.getGlEnrichId().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getTaxAllowable());
		strAudit.append("!|#");
		if(vObject.getMrlLineDr() != null)
			strAudit.append(vObject.getMrlLineDr().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getMrlLineCr() != null)
			strAudit.append(vObject.getMrlLineCr().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getProduct() != null)
			strAudit.append(vObject.getProduct().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getProcessOuc() != null)
			strAudit.append(vObject.getProcessOuc().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		if(vObject.getOucOverride() != null)
			strAudit.append(vObject.getOucOverride().trim());
		else
			strAudit.append("NULL");
		strAudit.append("!|#");

		strAudit.append(vObject.getTransCodeMappingsStatusNt());
		strAudit.append("!|#");
		strAudit.append(vObject.getTransCodeMappingsStatus());
		strAudit.append("!|#");
		strAudit.append(vObject.getRecordIndicatorNt());
		strAudit.append("!|#");
		if(vObject.getRecordIndicator()==-1)
			vObject.setRecordIndicator(0);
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
		return strAudit.toString();
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "TransactionCodeMappings";
		serviceDesc = CommonUtils.getResourceManger().getString("transactionCodeMappings");//"Transaction Code Mappings";
		tableName = "TRANSACTION_CODE_MAPPINGS";
		childTableName = "TRANSACTION_CODE_MAPPINGS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
}
