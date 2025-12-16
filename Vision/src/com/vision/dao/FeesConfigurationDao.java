 package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.FeesConfigurationDetVb;
import com.vision.vb.FeesConfigurationVb;

public class FeesConfigurationDao extends AbstractDao<FeesConfigurationVb> {
	
	private FeesConfigurationDetDao feesConfigurationDetDao;
	
	public FeesConfigurationDetDao getFeesConfigurationDetDao() {
		return feesConfigurationDetDao;
	}
	public void setFeesConfigurationDetDao(
			FeesConfigurationDetDao feesConfigurationDetDao) {
		this.feesConfigurationDetDao = feesConfigurationDetDao;
	}
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FeesConfigurationVb feesConfigurationVb = new FeesConfigurationVb();
				feesConfigurationVb.setCountry(rs.getString("COUNTRY"));
				feesConfigurationVb.setLeBook(rs.getString("LE_BOOK"));
				feesConfigurationVb.setChargeID(rs.getString("CHARGE_ID"));
				feesConfigurationVb.setBusinessLineId(rs.getString("BUSINESS_LINE_ID"));
				feesConfigurationVb.setChargeDescription(rs.getString("CHARGE_DESCRIPTION"));
				feesConfigurationVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				return feesConfigurationVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FeesConfigurationVb feesConfigurationVb = new FeesConfigurationVb();
				feesConfigurationVb.setCountry(rs.getString("COUNTRY"));
				feesConfigurationVb.setLeBook(rs.getString("LE_BOOK"));
				feesConfigurationVb.setChargeID(rs.getString("CHARGE_ID"));
				feesConfigurationVb.setBusinessLineId(rs.getString("BUSINESS_LINE_ID"));
				feesConfigurationVb.setBusinessLineIdDesc(rs.getString("BUSINESS_LINE_ID_DESC"));
				feesConfigurationVb.setInterestBasisNT(rs.getInt("INTEREST_BASIS_NT"));
				feesConfigurationVb.setInterestBasis(rs.getInt("INTEREST_BASIS"));
				if(rs.getString("INCOME_EXP_QUERY")!=null)
					feesConfigurationVb.setIncomeExpQuery(rs.getString("INCOME_EXP_QUERY"));
				feesConfigurationVb.setChargeDescription(rs.getString("CHARGE_DESCRIPTION"));
				feesConfigurationVb.setShortDescription(rs.getString("SHORT_DESCRIPTION"));
				feesConfigurationVb.setFlatAmount(rs.getString("FLAT_AMOUNT"));
				feesConfigurationVb.setTax(rs.getString("TAX"));
				feesConfigurationVb.setCalculationBasis(rs.getString("CALCULATION_BASIS"));
				feesConfigurationVb.setCalculationType(rs.getString("CALCULATION_TYPE"));
				if(rs.getString("UNIT_CHARGE")!=null)
					feesConfigurationVb.setUnitcharge(rs.getString("UNIT_CHARGE"));
				if(rs.getString("PERCENTAGE")!=null)
					feesConfigurationVb.setPercentage(rs.getString("PERCENTAGE"));
				if(rs.getString("MIN_AMOUNT")!=null)
					feesConfigurationVb.setMinAmount(rs.getString("MIN_AMOUNT"));
				if(rs.getString("MAX_AMOUNT")!=null)
					feesConfigurationVb.setMaxAmount(rs.getString("MAX_AMOUNT"));
				feesConfigurationVb.setFeesConfigStatusNt(rs.getInt("FEES_CONFIG_STATUS_NT"));
				feesConfigurationVb.setFeesConfigStatus(rs.getInt("FEES_CONFIG_STATUS"));
				feesConfigurationVb.setFeesTypeAt(rs.getInt("FEES_TYPE_AT"));
				feesConfigurationVb.setFeesType(rs.getString("FEES_TYPE"));
				feesConfigurationVb.setDbStatus(rs.getInt("FEES_CONFIG_STATUS"));
				feesConfigurationVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				feesConfigurationVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				feesConfigurationVb.setMaker(rs.getInt("MAKER"));
				feesConfigurationVb.setVerifier(rs.getInt("VERIFIER"));
				feesConfigurationVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				feesConfigurationVb.setDateCreation(rs.getString("DATE_CREATION"));
				return feesConfigurationVb;
			}
		};
		return mapper;
	}
	@Override
	protected List<FeesConfigurationVb> selectApprovedRecord(FeesConfigurationVb vObject){
		return getQueryResultsReview(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FeesConfigurationVb> doSelectPendingRecord(FeesConfigurationVb vObject){
		return getQueryResultsReview(vObject, Constants.STATUS_PENDING);
	}
	@Override
	public List<FeesConfigurationVb> getQueryResultsForReview(FeesConfigurationVb obj, int status) {
		return getQueryResults(obj, status);
	}
	@Override
	public List<FeesConfigurationVb> getQueryPopupResults(FeesConfigurationVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY," +
				" TAppr.LE_BOOK, TAppr.CHARGE_ID, TAppr.BUSINESS_LINE_ID, TAppr.CHARGE_DESCRIPTION, TAppr.RECORD_INDICATOR From FEES_CONFIGURATION TAppr  ");
			String strWhereNotExists = new String(" Not Exists (Select 'X' From FEES_CONFIGURATION_PEND TPend Where TPend.COUNTRY = TAppr.COUNTRY And TAppr.LE_BOOK = TPend.LE_BOOK And TAppr.CHARGE_ID = TPend.CHARGE_ID) ");
			StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY," +
				" TPend.LE_BOOK, TPend.CHARGE_ID, TPend.BUSINESS_LINE_ID, TPend.CHARGE_DESCRIPTION, TPend.RECORD_INDICATOR From FEES_CONFIGURATION_PEND TPend ");
		try
		{
			if (dObj.getFeesConfigStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFeesConfigStatus()));
				CommonUtils.addToQuery("TAppr.FEES_CONFIG_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FEES_CONFIG_STATUS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFeesType()) && "".equalsIgnoreCase(dObj.getFeesType()))
			{
				params.addElement(dObj.getFeesType());
				CommonUtils.addToQuery("TAppr.FEES_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FEES_TYPE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBusinessLineId()))
			{
				params.addElement("%" + dObj.getBusinessLineId() + "%");
				CommonUtils.addToQuery("TAppr.BUSINESS_LINE_ID LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUSINESS_LINE_ID LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getIncomeExpQuery()))
			{
				params.addElement("%" + dObj.getIncomeExpQuery() + "%");
				CommonUtils.addToQuery("TAppr.INCOME_EXP_QUERY LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INCOME_EXP_QUERY LIKE ?", strBufPending);
			}
			if (dObj.getInterestBasis()!=-1)
			{
				params.addElement(dObj.getInterestBasis());
				CommonUtils.addToQuery("TAppr.INTEREST_BASIS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.INTEREST_BASIS = ?", strBufPending);
			}
			//check if the column [COUNTRY] should be included in the query
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry().toUpperCase());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.COUNTRY = ?", strBufPending);
			}
			//check if the column [LE_BOOK] should be included in the query
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook().toUpperCase());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.LE_BOOK = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getChargeID()))
			{
				params.addElement(dObj.getChargeID().toUpperCase());
				CommonUtils.addToQuery("TAppr.CHARGE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CHARGE_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getChargeDescription()))
			{
				params.addElement("%" + dObj.getChargeDescription() + "%");
				CommonUtils.addToQuery("TAppr.CHARGE_DESCRIPTION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CHARGE_DESCRIPTION LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getShortDescription()))
			{
				params.addElement("%" + dObj.getShortDescription() + "%");
				CommonUtils.addToQuery("TAppr.SHORT_DESCRIPTION LIKE ?", strBufApprove);
				CommonUtils.addToQuery("TPend.SHORT_DESCRIPTION LIKE ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFlatAmount()))
			{
				params.addElement(dObj.getFlatAmount());
				CommonUtils.addToQuery("TAppr.FLAT_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FLAT_AMOUNT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getTax()))
			{
				params.addElement(dObj.getTax());
				CommonUtils.addToQuery("TAppr.TAX = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TAX = ?", strBufPending);
			}
			/*if (ValidationUtil.isValid(dObj.getCalculationBasis()))
			{
				params.addElement(dObj.getCalculationBasis());
				CommonUtils.addToQuery("TAppr.CALCULATION_BASIS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CALCULATION_BASIS = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getCalculationType()))
			{
				params.addElement(dObj.getTax());
				CommonUtils.addToQuery("TAppr.CALCULATION_TYPE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.CALCULATION_TYPE = ?", strBufPending);
			}*/
			if (ValidationUtil.isValid(dObj.getUnitcharge()))
			{
				params.addElement(dObj.getUnitcharge());
				CommonUtils.addToQuery("TAppr.UNIT_CHARGE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.UNIT_CHARGE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getPercentage()))
			{
				params.addElement(dObj.getPercentage());
				CommonUtils.addToQuery("TAppr.PERCENTAGE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.PERCENTAGE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMinAmount()))
			{
				params.addElement(dObj.getMinAmount());
				CommonUtils.addToQuery("TAppr.MIN_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MIN_AMOUNT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaxAmount()))
			{
				params.addElement(dObj.getMaxAmount());
				CommonUtils.addToQuery("TAppr.MAX_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAX_AMOUNT = ?", strBufPending);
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
			String orderBy = " Order By COUNTRY, LE_BOOK, CHARGE_ID ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getQueryPopupMapper());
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
	public List<FeesConfigurationVb> getQueryResults(FeesConfigurationVb dObj, int intStatus){

		List<FeesConfigurationVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.CHARGE_ID, TAppr.CHARGE_DESCRIPTION, TAppr.SHORT_DESCRIPTION, "+
			" TAppr.BUSINESS_LINE_ID, (SELECT INCOME_LINE_DESCRIPTION FROM LINE_BUSINESS_CONFIG where INCOME_LINE_ID = TAppr.BUSINESS_LINE_ID) BUSINESS_LINE_ID_DESC, TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS, TAppr.INCOME_EXP_QUERY, "+
			"RTRIM(LTRIM(format(TAppr.FLAT_AMOUNT,'N5'))) FLAT_AMOUNT, RTRIM(LTRIM(format(TAppr.TAX,'N2'))) TAX, TAppr.CALCULATION_BASIS, TAppr.CALCULATION_TYPE, "
			+ "RTRIM(LTRIM(format(TAppr.UNIT_CHARGE,'N5'))) UNIT_CHARGE, RTRIM(LTRIM(format(TAppr.PERCENTAGE,'N2'))) PERCENTAGE, "
			+ "RTRIM(LTRIM(format(TAppr.MIN_AMOUNT,'N5'))) MIN_AMOUNT, RTRIM(LTRIM(format(TAppr.MAX_AMOUNT,'N5'))) MAX_AMOUNT, TAppr.FEES_CONFIG_STATUS_NT, "+
			"TAppr.FEES_CONFIG_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER, Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION,"
			+ "TAppr.FEES_TYPE_AT, TAppr.FEES_TYPE " +
			" From FEES_CONFIGURATION TAppr Where TAppr.COUNTRY = ? And TAppr.LE_BOOK = ? And TAppr.CHARGE_ID = ? And BUSINESS_LINE_ID = ? ");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.CHARGE_ID, TPend.CHARGE_DESCRIPTION, TPend.SHORT_DESCRIPTION, "+
			" TPend.BUSINESS_LINE_ID, (SELECT INCOME_LINE_DESCRIPTION FROM LINE_BUSINESS_CONFIG where INCOME_LINE_ID = TPend.BUSINESS_LINE_ID) BUSINESS_LINE_ID_DESC, TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS, TPend.INCOME_EXP_QUERY, "+
			"RTRIM(LTRIM(format(TPend.FLAT_AMOUNT,'N5'))) FLAT_AMOUNT, RTRIM(LTRIM(format(TPend.TAX,'N2'))) TAX, TPend.CALCULATION_BASIS, TPend.CALCULATION_TYPE, "
			+ "RTRIM(LTRIM(format(TPend.UNIT_CHARGE,'N5'))) UNIT_CHARGE, RTRIM(LTRIM(format(TPend.PERCENTAGE,'N2'))) PERCENTAGE, "
			+ "RTRIM(LTRIM(format(TPend.MIN_AMOUNT,'N5'))) MIN_AMOUNT, RTRIM(LTRIM(format(TPend.MAX_AMOUNT,'N5'))) MAX_AMOUNT, TPend.FEES_CONFIG_STATUS_NT, "+
			"TPend.FEES_CONFIG_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, "+
			"TPend.FEES_TYPE_AT, TPend.FEES_TYPE " +
			" From FEES_CONFIGURATION_PEND TPend Where TPend.COUNTRY = ? And TPend.LE_BOOK = ? And TPend.CHARGE_ID = ? And BUSINESS_LINE_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new String(dObj.getLeBook());
		objParams[2] = new String(dObj.getChargeID());
		objParams[3] = new String(dObj.getBusinessLineId());

		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strBufPending.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove));
			else
				logger.error(((strBufPending == null) ? "strQueryPend is Null" : strBufPending));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	public List<FeesConfigurationVb> getQueryResultsReview(FeesConfigurationVb dObj, int intStatus){

		List<FeesConfigurationVb> collTemp = null;
		final int intKeyFieldsCount = 4;
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.CHARGE_ID, TAppr.CHARGE_DESCRIPTION, TAppr.SHORT_DESCRIPTION, "+
			" TAppr.BUSINESS_LINE_ID, (SELECT INCOME_LINE_DESCRIPTION FROM LINE_BUSINESS_CONFIG where INCOME_LINE_ID = TAppr.BUSINESS_LINE_ID) BUSINESS_LINE_ID_DESC, TAppr.INTEREST_BASIS_NT, TAppr.INTEREST_BASIS, TAppr.INCOME_EXP_QUERY, "+
			"TAppr.FLAT_AMOUNT, TAppr.TAX, TAppr.CALCULATION_BASIS, TAppr.CALCULATION_TYPE, "
			+ "TAppr.UNIT_CHARGE, TAppr.PERCENTAGE, "
			+ "TAppr.MIN_AMOUNT, TAppr.MAX_AMOUNT, TAppr.FEES_CONFIG_STATUS_NT, "+
			"TAppr.FEES_CONFIG_STATUS,TAppr.RECORD_INDICATOR_NT, " + 
			"TAppr.RECORD_INDICATOR,TAppr.MAKER,TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
			" TAppr.FEES_TYPE_AT, TAppr.FEES_TYPE " +
			" From FEES_CONFIGURATION TAppr Where TAppr.COUNTRY = ? And TAppr.LE_BOOK = ? And TAppr.CHARGE_ID = ? And BUSINESS_LINE_ID = ?");
		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.CHARGE_ID, TPend.CHARGE_DESCRIPTION, TPend.SHORT_DESCRIPTION, "+
			" TPend.BUSINESS_LINE_ID, (SELECT INCOME_LINE_DESCRIPTION FROM LINE_BUSINESS_CONFIG where INCOME_LINE_ID = TPend.BUSINESS_LINE_ID) BUSINESS_LINE_ID_DESC, TPend.INTEREST_BASIS_NT, TPend.INTEREST_BASIS, TPend.INCOME_EXP_QUERY, "+
			"TPend.FLAT_AMOUNT, TPend.TAX, TPend.CALCULATION_BASIS, TPend.CALCULATION_TYPE, "
			+ "TPend.UNIT_CHARGE, TPend.PERCENTAGE , "
			+ "TPend.MIN_AMOUNT, TPend.MAX_AMOUNT, TPend.FEES_CONFIG_STATUS_NT, "+
			"TPend.FEES_CONFIG_STATUS,TPend.RECORD_INDICATOR_NT, " + 
			"TPend.RECORD_INDICATOR,TPend.MAKER,TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " +
			"TPend.FEES_TYPE_AT, TPend.FEES_TYPE " +
			" From FEES_CONFIGURATION_PEND TPend Where TPend.COUNTRY = ? And TPend.LE_BOOK = ? And TPend.CHARGE_ID = ? And BUSINESS_LINE_ID = ?");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new String(dObj.getLeBook());
		objParams[2] = new String(dObj.getChargeID());
		objParams[3] = new String(dObj.getBusinessLineId());

		try{
			if(!dObj.isVerificationRequired()){intStatus =0;}
			if(intStatus == 0)
			{
				logger.info("Executing approved query");
				collTemp = getJdbcTemplate().query(strBufApprove.toString(),objParams,getMapper());
			}else{
				logger.info("Executing pending query");
				collTemp = getJdbcTemplate().query(strBufPending.toString(),objParams,getMapper());
			}
			return collTemp;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResults Exception :   ");
			if(intStatus == 0)
				logger.error(((strBufApprove == null) ? "strQueryAppr is Null" : strBufApprove));
			else
				logger.error(((strBufPending == null) ? "strQueryPend is Null" : strBufPending));

			if (objParams != null)
				for(int i=0 ; i< objParams.length; i++)
					logger.error("objParams[" + i + "]" + objParams[i].toString());
			return null;
		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FeesConfiguration";
		serviceDesc = CommonUtils.getResourceManger().getString("feesConfiguration");
		tableName = "FEES_CONFIGURATION";
		childTableName = "FEES_CONFIGURATION";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
/*	private boolean isHavingValidData(FeesConfigurationDetVb vObjCalcs){
		if(!ValidationUtil.isValid(vObjCalcs.getMgtLineLevel()) || vObjCalcs.getMgtLineLevel() == -1 || !ValidationUtil.isValid(vObjCalcs.getMgtLine()) 
				||!ValidationUtil.isValid(vObjCalcs.getOperand()) || "-1".equalsIgnoreCase(vObjCalcs.getOperand()) || !ValidationUtil.isValid(vObjCalcs.getMgtSequence())
				||!ValidationUtil.isValid(vObjCalcs.getMgtLineStart()) || !ValidationUtil.isValid(vObjCalcs.getMgtLineEnd())
				||!ValidationUtil.isValid(vObjCalcs.getMgtCalcStatus()) || vObjCalcs.getMgtCalcStatus() == -1){
			return false;
		}
		return true;
	}*/
	private boolean isChildSelected(List<FeesConfigurationDetVb> feesConfigurationDetails) {
		if(feesConfigurationDetails != null && !feesConfigurationDetails.isEmpty()){
			for (FeesConfigurationDetVb vObjectlocal: feesConfigurationDetails) {
				if(vObjectlocal.isChecked()) return true;
			}
		}
		return false;
	}
	@Override
	protected ExceptionCode doInsertRecordForNonTrans(FeesConfigurationVb vObject) throws RuntimeCustomException{
		List<FeesConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try to see if the record already exists in the pending table, but not in approved table
		collTemp = null;
		collTemp = doSelectPendingRecord(vObject);

		// The collTemp variable could not be null.  If so, there is no problem fetching data
		// return back error code to calling routine
		if (collTemp == null){
			logger.error("Collection is null for Select Pending Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// if record already exists in pending table, modify the record
		if (collTemp.size() > 0)
		{
			if (getStatus(collTemp.get(0)) == Constants.STATUS_INSERT){
				exceptionCode = getResultObject(Constants.PENDING_FOR_ADD_ALREADY);
				throw buildRuntimeCustomException(exceptionCode);
			}
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		else
		{

			// Try inserting the record
			vObject.setRecordIndicator(Constants.STATUS_INSERT);
			retVal = doInsertionPend(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.getFeesConfigurationDetList() != null && ("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType()))){
			for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFeesConfigurationDetDao().doInsertRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doInsertApprRecordForNonTrans(FeesConfigurationVb vObject) throws RuntimeCustomException{
		List<FeesConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		vObject.setMaker(getIntCurrentUserId());
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			logger.error("Collection is null for Select Approved Record");
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If record already exists in the approved table, reject the addition
		if (collTemp.size() > 0 ){
			int intStaticDeletionFlag = getStatus(collTemp.get(0));
			if (intStaticDeletionFlag == Constants.PASSIVATE){
				logger.error("Collection size is greater than zero - Duplicate record found, but inactive");
				exceptionCode = getResultObject(Constants.RECORD_ALREADY_PRESENT_BUT_INACTIVE);
				throw buildRuntimeCustomException(exceptionCode);
			}else{
				logger.error("Collection size is greater than zero - Duplicate record found");
				exceptionCode = getResultObject(Constants.DUPLICATE_KEY_INSERTION);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// Try inserting the record
		vObject.setRecordIndicator(Constants.STATUS_ZERO);
		vObject.setVerifier(getIntCurrentUserId());
		retVal = doInsertionAppr(vObject);
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if(vObject.getFeesConfigurationDetList() != null && ("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType()))){
			for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
				if(lObject.isChecked()){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFeesConfigurationDetDao().doInsertApprRecordForNonTrans(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index = exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Add - Failed - ");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Add - Failed - ", " ");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
				}
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		vObject.setDateCreation(systemDate);
		exceptionCode = writeAuditLog(vObject, null);
		if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
			throw buildRuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}
	@Override
	protected ExceptionCode doDeleteApprRecordForNonTrans(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode = null;
		setServiceDefaults();
		if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
			exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING);
			throw buildRuntimeCustomException(exceptionCode);
		}
		boolean isChildSelected = (("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())) && isChildSelected(vObject.getFeesConfigurationDetList()));
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteApprChildRecord(vObject);
		else
			return doDeleteApprParentRecord(vObject);
	}
	@Override
	protected ExceptionCode doDeleteRecordForNonTrans(FeesConfigurationVb vObject){
		setServiceDefaults();
		boolean isChildSelected = (("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())) && isChildSelected(vObject.getFeesConfigurationDetList()));
		vObject.setMaker(intCurrentUserId);
		if(isChildSelected)
			return doDeleteChildRecord(vObject);
		else
			return doDeleteParentRecord(vObject);
	}
	private ExceptionCode doDeleteParentRecord(FeesConfigurationVb vObject) {
		List<FeesConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		FeesConfigurationVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		vObject.setFeesConfigStatus(vObject.getDbStatus());
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (getStatus(vObjectLocal) == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		// check to see if the record already exists in the pending table
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}

		// If records are there, check for the status and decide what error to return back
		if (collTemp.size() > 0){
			exceptionCode = getResultObject(Constants.TRYING_TO_DELETE_APPROVAL_PENDING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())){
			FeesConfigurationDetVb dObj = new FeesConfigurationDetVb();
			dObj.setCountry(vObject.getCountry());
			dObj.setLeBook(vObject.getLeBook());
			dObj.setChargeID(vObject.getChargeID());
			dObj.setBusinessLineId(vObject.getBusinessLineId());
			dObj.setRecordIndicator(0);
			dObj.setFeesConfigDetStatus(0);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<FeesConfigurationDetVb> feesConfigurationDetails = getFeesConfigurationDetDao().getQueryResults(dObj, Constants.STATUS_ZERO);
			for(FeesConfigurationDetVb lObject : feesConfigurationDetails){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFeesConfigurationDetDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
				updateRIofChildDelete(lObject, vObject.getFeesConfigurationDetList());
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
		   		exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
	   	}
		// insert the record into pending table with status 3 - deletion
		vObject.setVerifier(0);
		vObject.setRecordIndicator(Constants.STATUS_DELETE);
		vObjectLocal.setVerifier(0);
		vObjectLocal.setMaker(intCurrentUserId);
		vObjectLocal.setRecordIndicator(Constants.STATUS_DELETE);
		retVal = doInsertionPendWithDc(vObjectLocal);
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateRIofChildDelete(FeesConfigurationDetVb pObject,List<FeesConfigurationDetVb> feesConfigurationDetails){
		if(feesConfigurationDetails == null || feesConfigurationDetails.isEmpty() || pObject == null)
			return;
		for(FeesConfigurationDetVb lObject :feesConfigurationDetails){
			if(Integer.parseInt(lObject.getBandSequence()) == Integer.parseInt(pObject.getBandSequence())){
				lObject.setRecordIndicator(pObject.getRecordIndicator());
				lObject.setFeesConfigDetStatus(pObject.getFeesConfigDetStatus());
				lObject.setMaker(intCurrentUserId);
				lObject.setVerifier(0);
			}
		}
	}
	private ExceptionCode doDeleteChildRecord(FeesConfigurationVb vObject) {
		ExceptionCode exceptionCode = null;
		for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFeesConfigurationDetDao().doDeleteRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private ExceptionCode doDeleteApprParentRecord(FeesConfigurationVb vObject){
		List<FeesConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		FeesConfigurationVb vObjectLocal = null;
		collTemp = selectApprovedRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		// If record already exists in the approved table, reject the addition
		if (collTemp.isEmpty()){
			exceptionCode = getResultObject(Constants.ATTEMPT_TO_DELETE_UNEXISTING_RECORD);
			throw buildRuntimeCustomException(exceptionCode);

		}
		else{
			vObjectLocal = collTemp.get(0);
			if (getStatus(vObjectLocal) == Constants.PASSIVATE){
				exceptionCode = getResultObject(Constants.CANNOT_DELETE_AN_INACTIVE_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())){
			FeesConfigurationDetVb dObj = new FeesConfigurationDetVb();
			dObj.setCountry(vObject.getCountry());
			dObj.setLeBook(vObject.getLeBook());
			dObj.setChargeID(vObject.getChargeID());
			dObj.setBusinessLineId(vObject.getBusinessLineId());
			dObj.setRecordIndicator(0);
			dObj.setFeesConfigDetStatus(0);
			dObj.setVerificationRequired(vObject.isVerificationRequired());
			dObj.setStaticDelete(vObject.isStaticDelete());
			List<FeesConfigurationDetVb> feesConfigurationDetails = getFeesConfigurationDetDao().getQueryResults(dObj, Constants.STATUS_ZERO);
			for(FeesConfigurationDetVb lObject : feesConfigurationDetails){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFeesConfigurationDetDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();			
				updateofChildDelete(lObject, vObject.getFeesConfigurationDetList());	
			}
		   	if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if(vObject.isStaticDelete()){
			vObjectLocal.setMaker(intCurrentUserId);
			vObjectLocal.setVerifier(intCurrentUserId);
			vObjectLocal.setFeesConfigStatus(Constants.PASSIVATE);			
			vObject.setFeesConfigStatus(Constants.PASSIVATE);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			retVal = doUpdateAppr(vObjectLocal);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}else{
			//delete the record from the Approve Table
			vObject.setDateCreation(vObjectLocal.getDateCreation());
			retVal = doDeleteAppr(vObject);
			vObject.setRecordIndicator(-1);
			String systemDate = getSystemDate();
			vObject.setDateLastModified(systemDate);
		}
		if (retVal != Constants.SUCCESSFUL_OPERATION){
			exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	private void updateofChildDelete(FeesConfigurationDetVb vObject,List<FeesConfigurationDetVb> feesConfigurationDetails){
		if(feesConfigurationDetails == null || feesConfigurationDetails.isEmpty() || vObject == null)
			return;
		for(FeesConfigurationDetVb lObject :feesConfigurationDetails){
			if(Integer.parseInt(lObject.getBandSequence()) == Integer.parseInt(vObject.getBandSequence())){
				lObject.setRecordIndicator(vObject.getRecordIndicator());
				lObject.setFeesConfigDetStatus(vObject.getFeesConfigDetStatus());
			}
		}
	}
	private ExceptionCode doDeleteApprChildRecord(FeesConfigurationVb vObject){
		ExceptionCode exceptionCode = null;
		for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
			if(lObject.isChecked()){
				lObject.setVerificationRequired(vObject.isVerificationRequired());
				lObject.setStaticDelete(vObject.isStaticDelete());
				exceptionCode = getFeesConfigurationDetDao().doDeleteApprRecordForNonTrans(lObject);
				if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
					int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Delete - Failed -");
					if(index >=0 ){
						strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Delete - Failed -", "-");
					}else{
						strErrorDesc +=" "+exceptionCode.getErrorMsg();
					}
					exceptionCode = getResultObject(exceptionCode.getErrorCode());
					throw buildRuntimeCustomException(exceptionCode);
				}
				retVal = exceptionCode.getErrorCode();
			}
		}
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
	   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	public ExceptionCode doApproveRecord(FeesConfigurationVb vObject, boolean staticDelete) throws RuntimeCustomException {
		FeesConfigurationVb oldContents = null;
		FeesConfigurationVb vObjectlocal = null;
		List<FeesConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Approve";
		setServiceDefaults();
		try {
			if("RUNNING".equalsIgnoreCase(getBuildStatus(vObject))){
				exceptionCode = getResultObject(Constants.BUILD_IS_RUNNING_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			boolean isChildSelected = (("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())) && isChildSelected(vObject.getFeesConfigurationDetList()));
			if(isChildSelected && vObject.getRecordIndicator() != 2){
				for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
					if(lObject.isChecked()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFeesConfigurationDetDao().doApproveRecord(lObject,staticDelete);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Approve - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Approve - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If record already exists in the approved table, reject the addition
			if (collTemp.isEmpty()){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}

			vObjectlocal = collTemp.get(0);
			vObjectlocal.setVerifier(intCurrentUserId);
			if (vObjectlocal.getMaker() == intCurrentUserId){
				exceptionCode = getResultObject(Constants.MAKER_CANNOT_APPROVE);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// If it's NOT addition, collect the existing record contents from the
			// Approved table and keep it aside, for writing audit information later.
			if (vObjectlocal.getRecordIndicator() != Constants.STATUS_INSERT)
			{
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				oldContents = collTemp.get(0);
			}
			if("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())){
				List<FeesConfigurationDetVb> feesConfigurationDetails =  vObject.getFeesConfigurationDetList();
				//If None of the child is selected make a query and get all MgtCalculations for mgt Line.
				if(!isChildSelected){
					FeesConfigurationDetVb dObj = new FeesConfigurationDetVb();
					dObj.setCountry(vObject.getCountry());
					dObj.setLeBook(vObject.getLeBook());
					dObj.setChargeID(vObject.getChargeID());
					dObj.setBusinessLineId(vObject.getBusinessLineId());
					dObj.setRecordIndicator(4);
					dObj.setVerificationRequired(vObject.isVerificationRequired());
					dObj.setStaticDelete(vObject.isStaticDelete());
					feesConfigurationDetails = getFeesConfigurationDetDao().getQueryResults(dObj, Constants.STATUS_PENDING);
				}
				for(FeesConfigurationDetVb lObject : feesConfigurationDetails){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFeesConfigurationDetDao().doApproveRecord(lObject,staticDelete);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Approve - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Approve - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					if(!isChildSelected){
						updateofChildDelete(lObject, vObject.getFeesConfigurationDetList());
					}
				}
			}
			if (vObject.getRecordIndicator() == Constants.STATUS_INSERT)  // Add authorization
			{
				if("F".equalsIgnoreCase(vObjectlocal.getCalculationType())){
					getFeesConfigurationDetDao().deletePendingRecordByParent(vObjectlocal);
					getFeesConfigurationDetDao().doDeleteApprRecordByPatent(vObjectlocal);
				}
				// Write the contents of the Pending table record to the Approved table
				vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
				vObjectlocal.setVerifier(getIntCurrentUserId());
				retVal = doInsertionAppr(vObjectlocal);
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				vObject.setDateCreation(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Add";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_UPDATE){  // Modify authorization
				collTemp = selectApprovedRecord(vObject);
				if (collTemp == null){
					exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// If record already exists in the approved table, reject the addition
				if (collTemp.size() > 0 ){
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					if("F".equalsIgnoreCase(vObjectlocal.getCalculationType())){
						getFeesConfigurationDetDao().doDeleteApprRecordByPatent(vObjectlocal);
						getFeesConfigurationDetDao().deletePendingRecordByParent(vObjectlocal);
					}
					vObjectlocal.setVerifier(getIntCurrentUserId());
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);					
					retVal = doUpdateAppr(vObjectlocal);
				}

				// Modify the existing contents of the record in Approved table

				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				String systemDate = getSystemDate();
				vObject.setDateLastModified(systemDate);
				// Set the current operation to write to audit log
				strApproveOperation = "Modify";
			}else if (vObject.getRecordIndicator() == Constants.STATUS_DELETE){ // Delete authorization
				if(staticDelete){
					// Update the existing record status in the Approved table to delete
					vObjectlocal.setRecordIndicator(Constants.STATUS_ZERO);
					vObjectlocal.setFeesConfigStatus(Constants.PASSIVATE);
					retVal = doUpdateAppr(vObjectlocal);
					vObject.setFeesConfigStatus(Constants.PASSIVATE); //monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}else{
					// Delete the existing record from the Approved table 
					retVal = doDeleteAppr(vObjectlocal);
					vObject.setRecordIndicator(-1);//monday
					String systemDate = getSystemDate();
					vObject.setDateLastModified(systemDate);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				// Set the current operation to write to audit log
				strApproveOperation = "Delete";
			}
			else{
				exceptionCode = getResultObject(Constants.INVALID_STATUS_FLAG_IN_DATABASE);
				throw buildRuntimeCustomException(exceptionCode);
			}

			// Delete the record from the Pending table
			retVal = deletePendingRecord(vObjectlocal);
			// Set the internal status to Approved
			vObject.setInternalStatus(0);
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE && !vObject.isStaticDelete()){
				exceptionCode = writeAuditLog(null, oldContents);
				vObject.setRecordIndicator(-1);
			}
			else
				exceptionCode = writeAuditLog(vObjectlocal, oldContents);

			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Approve.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	public ExceptionCode doRejectRecord(FeesConfigurationVb vObject)throws RuntimeCustomException {
		FeesConfigurationVb vObjectlocal = null;
		List<FeesConfigurationVb> collTemp = null;
		ExceptionCode exceptionCode = null;
		strCurrentOperation = "Reject";
		setServiceDefaults();
		try {
			boolean isChildSelected = (("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())) && isChildSelected(vObject.getFeesConfigurationDetList()));
			if(isChildSelected || vObject.getRecordIndicator() == 0 ){
				for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
					if(lObject.isChecked() && lObject.getRecordIndicator() != 0){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFeesConfigurationDetDao().doRejectRecord(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Reject - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Reject - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(exceptionCode.getErrorCode());
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			   	return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
			if(vObject.getRecordIndicator() == 1 || vObject.getRecordIndicator() == 3 )
			    vObject.setRecordIndicator(0);
			    else
				   vObject.setRecordIndicator(-1);
			// See if such a pending request exists in the pending table
			collTemp = doSelectPendingRecord(vObject);
			if (collTemp == null){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.NO_SUCH_PENDING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);
			// Delete the record from the Pending table
			if (deletePendingRecord(vObjectlocal) == 0){
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			if("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())){
				FeesConfigurationDetVb dObj = new FeesConfigurationDetVb();
				dObj.setCountry(vObject.getCountry());
				dObj.setLeBook(vObject.getLeBook());
				dObj.setChargeID(vObject.getChargeID());
				dObj.setBusinessLineId(vObject.getBusinessLineId());
				dObj.setRecordIndicator(4);
				dObj.setVerificationRequired(vObject.isVerificationRequired());
				dObj.setStaticDelete(vObject.isStaticDelete());
				List<FeesConfigurationDetVb> feesConfigurationDetails = getFeesConfigurationDetDao().getQueryResults(dObj, Constants.STATUS_PENDING);
			
				for(FeesConfigurationDetVb lObject : feesConfigurationDetails){
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					exceptionCode = getFeesConfigurationDetDao().doRejectRecord(lObject);
					if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
						int index =exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Reject - Failed -");
						if(index >=0 ){
							strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Reject - Failed -", "-");
						}else{
							strErrorDesc +=" "+exceptionCode.getErrorMsg();
						}
						exceptionCode = getResultObject(exceptionCode.getErrorCode());
						throw buildRuntimeCustomException(exceptionCode);
					}
					retVal = exceptionCode.getErrorCode();
					updateRIofChildDelete(lObject, vObject.getFeesConfigurationDetList());
				}
			   	if (retVal != Constants.SUCCESSFUL_OPERATION){
			   		exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
			if(vObject.getRecordIndicator() == 2){
				//Delete the calculations for the MGT Line
				getFeesConfigurationDetDao().deletePendingRecordByParent(vObjectlocal);
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Reject.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	@Override
	protected ExceptionCode doUpdateApprRecordForNonTrans(FeesConfigurationVb vObject) throws RuntimeCustomException {
		List<FeesConfigurationVb> collTemp = null;
		strApproveOperation ="Modify";
		strErrorDesc  = "";
		strCurrentOperation = "Modify";
		setServiceDefaults();
		ExceptionCode exceptionCode = null;
		FeesConfigurationVb vObjectLocal = null;
		boolean updateMain = false;
		boolean isChildSelected = false;
		vObject.setMaker(intCurrentUserId);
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
		vObjectLocal = collTemp.get(0);
		vObject.setDateCreation(vObjectLocal.getDateCreation());
		if(!vObjectLocal.compare(vObject)){
			updateMain = true;
			vObject.setRecordIndicator(Constants.STATUS_ZERO);
			vObject.setVerifier(intCurrentUserId);
			retVal = doUpdateAppr(vObject);
			if (retVal != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(retVal);
				throw buildRuntimeCustomException(exceptionCode);
			}
		}
		if("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())){
			for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					lObject.setVerificationRequired(vObject.isVerificationRequired());
					lObject.setStaticDelete(vObject.isStaticDelete());
					if(lObject.isNewRecord()){
						exceptionCode = getFeesConfigurationDetDao().doInsertApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else{
						exceptionCode = getFeesConfigurationDetDao().doUpdateApprRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			}
		}else if("F".equalsIgnoreCase(vObjectLocal.getCalculationType())){
			//Delete the calculations for the MGT Line
			getFeesConfigurationDetDao().deletePendingRecordByParent(vObjectLocal);
			getFeesConfigurationDetDao().doDeleteApprRecordByPatent(vObjectLocal);
		}
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && !updateMain)
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		if(updateMain){
			exceptionCode =  writeAuditLog(vObject, vObjectLocal);
			if(exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
				exceptionCode = getResultObject(Constants.AUDIT_TRAIL_ERROR);
				throw buildRuntimeCustomException(exceptionCode);
			}
			return exceptionCode;
		}
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected ExceptionCode doUpdateRecordForNonTrans(FeesConfigurationVb vObject) throws RuntimeCustomException {
		List<FeesConfigurationVb> collTemp = null;
		FeesConfigurationVb vObjectlocal = null;
		ExceptionCode exceptionCode =null;
		setServiceDefaults();
		vObject.setMaker(intCurrentUserId);
		boolean isChildSelected = (("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())) && isChildSelected(vObject.getFeesConfigurationDetList()));

		// Search if record already exists in pending.  If it already exists, check for status
		collTemp = doSelectPendingRecord(vObject);
		if (collTemp == null){
			exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
			throw buildRuntimeCustomException(exceptionCode);
		}
		if (collTemp.size() > 0){
			vObjectlocal = collTemp.get(0);
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Check if the record is pending for deletion. If so return the error
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_DELETE){
					exceptionCode = getResultObject(Constants.RECORD_PENDING_FOR_DELETION);
					throw buildRuntimeCustomException(exceptionCode);
				}
				if (vObjectlocal.getRecordIndicator() == Constants.STATUS_INSERT){
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_INSERT);
					retVal = doUpdatePend(vObject);
				}else{
					vObject.setVerifier(0);
					vObject.setRecordIndicator(Constants.STATUS_UPDATE);
					retVal = doUpdatePend(vObject);
				}
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
				//return getResultObject(Constants.SUCCESSFUL_OPERATION);
			}
		
		}else{
			collTemp = null;
			collTemp = selectApprovedRecord(vObject);
			if (collTemp == null)
			{
				exceptionCode = getResultObject(Constants.ERRONEOUS_OPERATION);
				throw buildRuntimeCustomException(exceptionCode);
			}
			// Even if record is not there in Appr. table reject the record
			if (collTemp.size() == 0){
				exceptionCode = getResultObject(Constants.ATTEMPT_TO_MODIFY_UNEXISTING_RECORD);
				throw buildRuntimeCustomException(exceptionCode);
			}
			vObjectlocal = collTemp.get(0);//This is required for Audit Trail.
			vObject.setDateCreation(vObjectlocal.getDateCreation());
			if(!vObject.compare(vObjectlocal)){
				// Record is there in approved, but not in pending. So add it to pending
				vObject.setRecordIndicator(Constants.STATUS_UPDATE);
				vObject.setVerifier(0);
				retVal = doInsertionPendWithDc(vObject); // For dateCreation Logic
				if (retVal != Constants.SUCCESSFUL_OPERATION){
					exceptionCode = getResultObject(retVal);
					throw buildRuntimeCustomException(exceptionCode);
				}
			}
		}
		if(("S".equalsIgnoreCase(vObject.getCalculationType()) || "R".equalsIgnoreCase(vObject.getCalculationType())) && vObject.getFeesConfigurationDetList() != null){
			for(FeesConfigurationDetVb lObject : vObject.getFeesConfigurationDetList()){
				if(lObject.isChecked()){
					isChildSelected = true;
					if(lObject.isNewRecord()){
						lObject.setVerificationRequired(vObject.isVerificationRequired());
						lObject.setStaticDelete(vObject.isStaticDelete());
						exceptionCode = getFeesConfigurationDetDao().doInsertRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Add - Failed - ");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Add - Failed - ", " ");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}else{
						exceptionCode = getFeesConfigurationDetDao().doUpdateRecordForNonTrans(lObject);
						if (exceptionCode.getErrorCode() != Constants.SUCCESSFUL_OPERATION){
							int index = exceptionCode.getErrorMsg().trim().indexOf("Fees Config Details - Add - Failed -");
							if(index >=0 ){
								strErrorDesc +=" "+exceptionCode.getErrorMsg().replaceFirst("Fees Config Details - Add - Failed -", "-");
							}else{
								strErrorDesc +=" "+exceptionCode.getErrorMsg();
							}
							exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
							throw buildRuntimeCustomException(exceptionCode);
						}
						retVal = exceptionCode.getErrorCode();
					}
				}
			}
		}
		
		//if no child is selected and header is not changed then just return success 
		if(!isChildSelected && vObjectlocal.compare(vObject))
			retVal = Constants.SUCCESSFUL_OPERATION;
	   	if (retVal != Constants.SUCCESSFUL_OPERATION){
	   		exceptionCode = getResultObject(retVal);
			throw buildRuntimeCustomException(exceptionCode);
		}
		String systemDate = getSystemDate();
		vObject.setDateLastModified(systemDate);
		return getResultObject(Constants.SUCCESSFUL_OPERATION);
	}
	@Override
	protected int getStatus(FeesConfigurationVb records){return records.getFeesConfigStatus();}

	@Override
	protected void setStatus(FeesConfigurationVb vObject,int status){vObject.setFeesConfigStatus(status);}

	@Override
	protected int doInsertionAppr(FeesConfigurationVb vObject){
		String query = "Insert Into FEES_CONFIGURATION( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, INTEREST_BASIS_NT, INTEREST_BASIS, INCOME_EXP_QUERY, CHARGE_DESCRIPTION, SHORT_DESCRIPTION, "+
			" FLAT_AMOUNT, TAX, CALCULATION_BASIS, FEES_TYPE_AT, FEES_TYPE, CALCULATION_TYPE, UNIT_CHARGE, PERCENTAGE, MIN_AMOUNT, MAX_AMOUNT, FEES_CONFIG_STATUS_NT, "+
			" FEES_CONFIG_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getInterestBasisNT(), vObject.getInterestBasis(),
				vObject.getIncomeExpQuery(), 
			 vObject.getChargeDescription(), vObject.getShortDescription(),
			 vObject.getFlatAmount(), vObject.getTax(), vObject.getCalculationBasis(), vObject.getFeesTypeAt(), vObject.getFeesType(), vObject.getCalculationType(),
			 vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmount(), vObject.getMaxAmount(),
			 vObject.getFeesConfigStatusNt(), vObject.getFeesConfigStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FeesConfigurationVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_PEND( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, INTEREST_BASIS_NT, INTEREST_BASIS, INCOME_EXP_QUERY, CHARGE_DESCRIPTION, SHORT_DESCRIPTION, "+
			" FLAT_AMOUNT, TAX, CALCULATION_BASIS, FEES_TYPE_AT, FEES_TYPE, CALCULATION_TYPE, UNIT_CHARGE, PERCENTAGE, MIN_AMOUNT, MAX_AMOUNT, FEES_CONFIG_STATUS_NT, "+
			" FEES_CONFIG_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getInterestBasisNT(), vObject.getInterestBasis(),
				vObject.getIncomeExpQuery(), 
			 vObject.getChargeDescription(), vObject.getShortDescription(),
			 vObject.getFlatAmount(), vObject.getTax(), vObject.getCalculationBasis(), vObject.getFeesTypeAt(), vObject.getFeesType(), vObject.getCalculationType(),
			 vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmount(), vObject.getMaxAmount(),
			 vObject.getFeesConfigStatusNt(), vObject.getFeesConfigStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FeesConfigurationVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_PEND( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, INTEREST_BASIS_NT, INTEREST_BASIS, INCOME_EXP_QUERY, CHARGE_DESCRIPTION, SHORT_DESCRIPTION, "+
			" FLAT_AMOUNT, TAX, CALCULATION_BASIS, FEES_TYPE_AT, FEES_TYPE, CALCULATION_TYPE, UNIT_CHARGE, PERCENTAGE, MIN_AMOUNT, MAX_AMOUNT, FEES_CONFIG_STATUS_NT, "+
			" FEES_CONFIG_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getIncomeExpQuery(), 
			 vObject.getChargeDescription(), vObject.getShortDescription(),
			 vObject.getFlatAmount(), vObject.getTax(), vObject.getCalculationBasis(), vObject.getFeesTypeAt(), vObject.getFeesType(), vObject.getCalculationType(),
			 vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmount(), vObject.getMaxAmount(),
			 vObject.getFeesConfigStatusNt(), vObject.getFeesConfigStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(),vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdateAppr(FeesConfigurationVb vObject){
		String query = "Update FEES_CONFIGURATION Set INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, INCOME_EXP_QUERY = ?, CHARGE_DESCRIPTION = ?, SHORT_DESCRIPTION = ?, "+
			" FLAT_AMOUNT = ?, TAX = ?, CALCULATION_BASIS = ?, FEES_TYPE_AT = ?, FEES_TYPE = ?, CALCULATION_TYPE = ?, UNIT_CHARGE = ?, PERCENTAGE = ?, MIN_AMOUNT = ?, "+
			" MAX_AMOUNT = ?, FEES_CONFIG_STATUS_NT = ?,  FEES_CONFIG_STATUS = ?, " + 
			" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
			" DATE_LAST_MODIFIED = GetDate() " + 
			" Where COUNTRY = ? AND LE_BOOK = ? AND CHARGE_ID = ? AND BUSINESS_LINE_ID = ?";
		Object args[] = {vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getIncomeExpQuery(), vObject.getChargeDescription(), vObject.getShortDescription(), 
			 vObject.getFlatAmount(), vObject.getTax(), vObject.getCalculationBasis(), vObject.getFeesTypeAt(), vObject.getFeesType(),  vObject.getCalculationType(),
			 vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmount(), vObject.getMaxAmount(),
			 vObject.getFeesConfigStatusNt(), vObject.getFeesConfigStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FeesConfigurationVb vObject){
		String query = "Update FEES_CONFIGURATION_PEND Set INTEREST_BASIS_NT = ?, INTEREST_BASIS = ?, INCOME_EXP_QUERY = ?, CHARGE_DESCRIPTION = ?, SHORT_DESCRIPTION = ?, "+
			" FLAT_AMOUNT = ?, TAX = ?, CALCULATION_BASIS = ?, FEES_TYPE_AT = ?, FEES_TYPE = ?, CALCULATION_TYPE = ?, UNIT_CHARGE = ?, PERCENTAGE = ?, MIN_AMOUNT = ?, "+
			" MAX_AMOUNT = ?, FEES_CONFIG_STATUS_NT = ?,  FEES_CONFIG_STATUS = ?, " + 
			" RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, INTERNAL_STATUS = ?, " + 
			" DATE_LAST_MODIFIED = GetDate() " + 
			" Where COUNTRY = ? AND LE_BOOK = ? AND CHARGE_ID = ? AND BUSINESS_LINE_ID = ?";
		Object args[] = {vObject.getInterestBasisNT(), vObject.getInterestBasis(), vObject.getIncomeExpQuery(), vObject.getChargeDescription(), vObject.getShortDescription(), 
			 vObject.getFlatAmount(), vObject.getTax(), vObject.getCalculationBasis(), vObject.getFeesTypeAt(), vObject.getFeesType(),  vObject.getCalculationType(),
			 vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmount(), vObject.getMaxAmount(),
			 vObject.getFeesConfigStatusNt(), vObject.getFeesConfigStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};


		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FeesConfigurationVb vObject){
		String query = "Delete From FEES_CONFIGURATION Where COUNTRY = ? AND LE_BOOK = ? AND CHARGE_ID = ? AND BUSINESS_LINE_ID = ?" ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FeesConfigurationVb vObject){
		String query = "Delete From FEES_CONFIGURATION_PEND Where COUNTRY = ? AND LE_BOOK = ? AND CHARGE_ID = ? AND BUSINESS_LINE_ID = ?" ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FeesConfigurationVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " CHARGE_ID:" + vObject.getChargeID();
			strErrMsg =  strErrMsg + " BUSINESS_LINE_ID:" + vObject.getBusinessLineId();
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
	protected String getAuditString(FeesConfigurationVb vObject)
	{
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

			if(vObject.getChargeID() != null)
				strAudit.append(vObject.getChargeID().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getBusinessLineId() != null)
				strAudit.append(vObject.getBusinessLineId().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getInterestBasisNT());
			strAudit.append("!|#");
			strAudit.append(vObject.getInterestBasis());
			strAudit.append("!|#");
			if(vObject.getIncomeExpQuery() != null)
				strAudit.append(vObject.getIncomeExpQuery().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getChargeDescription() != null)
				strAudit.append(vObject.getChargeDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getShortDescription() != null)
				strAudit.append(vObject.getShortDescription().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getFlatAmount() != null)
				strAudit.append(vObject.getFlatAmount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getTax() != null)
				strAudit.append(vObject.getTax().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getCalculationBasis() != null)
				strAudit.append(vObject.getCalculationBasis().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getCalculationType() != null)
				strAudit.append(vObject.getCalculationType().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getUnitcharge() != null)
				strAudit.append(vObject.getUnitcharge().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getPercentage() != null)
				strAudit.append(vObject.getPercentage().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getMinAmount() != null)
				strAudit.append(vObject.getMinAmount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			if(vObject.getMaxAmount() != null)
				strAudit.append(vObject.getMaxAmount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			strAudit.append(vObject.getFeesConfigStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFeesConfigStatus());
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
			strAudit.append(vObject.getFeesTypeAt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFeesType());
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
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public void doDeleteUplRecords(FeesConfigurationVb vObject) {
		try {
			deleteUplRecord(vObject);
			getFeesConfigurationDetDao().deleteUplRecord(vObject);
		}catch(Exception ex){
			//Do nothing
		}
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecordUpl(FeesConfigurationVb vObject) throws RuntimeCustomException {
		
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		setServiceDefaults();
		try {
			retVal = doInsertionUpl(vObject);
			if(retVal < 0){
				throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
			}
			//insertIntoUplTables
			if(vObject.getFeesConfigurationDetList() != null){
				for (FeesConfigurationDetVb vObjectlocal: vObject.getFeesConfigurationDetList()) {
					if(!vObjectlocal.isChecked() || !isHavingValidData(vObjectlocal))continue;
					retVal = getFeesConfigurationDetDao().doInsertionUplRecord(vObjectlocal);
					if (retVal <= 0){
						throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
					}
				}
			}
			List<FeesConfigurationDetVb> objCollection = null;
			if("Approve".equalsIgnoreCase(getStrCurrentOperation()) && !isChildSelected(vObject.getFeesConfigurationDetList())){
				FeesConfigurationDetVb vObjectlocal = new FeesConfigurationDetVb();
				vObjectlocal.setRecordIndicator(Constants.STATUS_PENDING);
				vObjectlocal.setCountry(vObject.getCountry());
				vObjectlocal.setLeBook(vObject.getLeBook());
				vObjectlocal.setChargeID(vObject.getChargeID());
				vObjectlocal.setBusinessLineId(vObject.getBusinessLineId());
				objCollection = getFeesConfigurationDetDao().getQueryResults(vObjectlocal,Constants.STATUS_PENDING);
				if(objCollection != null && objCollection.size()>0){
					for (FeesConfigurationDetVb object: objCollection) {
						object.setChecked(true);
						retVal = getFeesConfigurationDetDao().doInsertionUplRecord(object);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			}
			if("Modify".equalsIgnoreCase(getStrCurrentOperation())){
				FeesConfigurationDetVb vObjectlocal = new FeesConfigurationDetVb();
				vObjectlocal.setRecordIndicator(Constants.STATUS_PENDING);
				vObjectlocal.setCountry(vObject.getCountry());
				vObjectlocal.setLeBook(vObject.getLeBook());
				vObjectlocal.setChargeID(vObject.getChargeID());
				vObjectlocal.setBusinessLineId(vObject.getBusinessLineId());
				objCollection = getFeesConfigurationDetDao().getQueryResults(vObjectlocal,Constants.STATUS_PENDING);
				if(objCollection != null && !objCollection.isEmpty()){
					for (FeesConfigurationDetVb object : objCollection) {
						object.setChecked(true);
					}	
					for (FeesConfigurationDetVb object : objCollection) {
						for (FeesConfigurationDetVb lObject: vObject.getFeesConfigurationDetList()) {
							if(object.getCountry().equalsIgnoreCase(lObject.getCountry()) && 
									object.getLeBook().equalsIgnoreCase(lObject.getLeBook()) &&
									object.getBusinessLineId().equalsIgnoreCase(lObject.getBusinessLineId()) &&
									object.getChargeID().equalsIgnoreCase(lObject.getChargeID()) && lObject.isChecked()){
								object.setChecked(false);
							}
						}
					}
					for (FeesConfigurationDetVb object: objCollection) {
						if(!vObjectlocal.isChecked() || !isHavingValidData(object))continue;
						retVal = getFeesConfigurationDetDao().doInsertionUplRecord(vObjectlocal);
						if (retVal <= 0){
							throw buildRuntimeCustomException(getResultObject(Constants.ERRONEOUS_OPERATION));
						}
					}
				}
			}
			return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			logger.error( ((vObject==null)? "vObject is Null":vObject.toString()));
			strErrorDesc = ex.getMessage();
			strErrorDesc = parseErrorMsg(ex);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	public int deleteUplRecord(FeesConfigurationVb vObject){
		String query = "Delete From FEES_CONFIGURATION_UPL Where COUNTRY = ? AND LE_BOOK = ? AND CHARGE_ID = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID()};

		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUpl(FeesConfigurationVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_UPL( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, INTEREST_BASIS_NT, INTEREST_BASIS, INCOME_EXP_QUERY, CHARGE_DESCRIPTION, SHORT_DESCRIPTION, "+
			" FLAT_AMOUNT, TAX, CALCULATION_BASIS, FEES_TYPE_AT, FEES_TYPE, CALCULATION_TYPE, UNIT_CHARGE, PERCENTAGE, MIN_AMOUNT, MAX_AMOUNT, FEES_CONFIG_STATUS_NT, "+
			" FEES_CONFIG_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, " + 
			" INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getInterestBasisNT(), vObject.getInterestBasis(),
				vObject.getIncomeExpQuery(), 
			 vObject.getChargeDescription(), vObject.getShortDescription(),
			 vObject.getFlatAmount(), vObject.getTax(), vObject.getCalculationBasis(), vObject.getFeesTypeAt(), vObject.getFeesType(), vObject.getCalculationType(),
			 vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmount(), vObject.getMaxAmount(),
			 vObject.getFeesConfigStatusNt(), vObject.getFeesConfigStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);			
	}
	private boolean isHavingValidData(FeesConfigurationDetVb vObjCalcs){
		if(!ValidationUtil.isValid(vObjCalcs.getCountry()) || !ValidationUtil.isValid(vObjCalcs.getLeBook()) || !ValidationUtil.isValid(vObjCalcs.getChargeID())  
				|| !ValidationUtil.isValid(vObjCalcs.getBandSequence())
				|| !ValidationUtil.isValid(vObjCalcs.getFromAmount()) || !ValidationUtil.isValid(vObjCalcs.getToAmount())
				|| !(!ValidationUtil.isValid(vObjCalcs.getUnitcharge()) || !ValidationUtil.isValid(vObjCalcs.getPercentage()))
				||!ValidationUtil.isValid(vObjCalcs.getFeesConfigDetStatus()) || vObjCalcs.getFeesConfigDetStatus() == -1){
			return false;
		}
		return true;
	}
}
