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
import com.vision.vb.FeesConfigurationDetVb;
import com.vision.vb.FeesConfigurationVb;

public class FeesConfigurationDetDao extends AbstractDao<FeesConfigurationDetVb>{

	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FeesConfigurationDetVb feesConfigurationDetVb = new FeesConfigurationDetVb();
				feesConfigurationDetVb.setCountry(rs.getString("COUNTRY"));
				feesConfigurationDetVb.setLeBook(rs.getString("LE_BOOK"));
				feesConfigurationDetVb.setChargeID(rs.getString("CHARGE_ID"));
				feesConfigurationDetVb.setBusinessLineId(rs.getString("BUSINESS_LINE_ID"));
				feesConfigurationDetVb.setBandSequence(rs.getString("BAND_SEQUENCE"));
				feesConfigurationDetVb.setFromAmount(rs.getString("FROM_AMOUNT"));
				feesConfigurationDetVb.setToAmount(rs.getString("TO_AMOUNT"));
				if(rs.getString("UNIT_CHARGE")!=null)
					feesConfigurationDetVb.setUnitcharge(rs.getString("UNIT_CHARGE"));
				if(rs.getString("PERCENTAGE")!=null)
					feesConfigurationDetVb.setPercentage(rs.getString("PERCENTAGE"));
				if(rs.getString("MIN_AMT")!=null)
					feesConfigurationDetVb.setMinAmt(rs.getString("MIN_AMT"));
				if(rs.getString("MAX_AMT")!=null)
					feesConfigurationDetVb.setMaxAmt(rs.getString("MAX_AMT"));
				feesConfigurationDetVb.setFeesConfigDetStatusNt(rs.getInt("FEES_CONFIG_DET_STATUS_NT"));
				feesConfigurationDetVb.setFeesConfigDetStatus(rs.getInt("FEES_CONFIG_DET_STATUS"));
				feesConfigurationDetVb.setDbStatus(rs.getInt("FEES_CONFIG_DET_STATUS"));
				feesConfigurationDetVb.setRecordIndicatorNt(rs.getInt("RECORD_INDICATOR_NT"));
				feesConfigurationDetVb.setRecordIndicator(rs.getInt("RECORD_INDICATOR"));
				feesConfigurationDetVb.setMaker(rs.getInt("MAKER"));
				feesConfigurationDetVb.setVerifier(rs.getInt("VERIFIER"));
				feesConfigurationDetVb.setInternalStatus(rs.getInt("INTERNAL_STATUS"));
				feesConfigurationDetVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				feesConfigurationDetVb.setDateCreation(rs.getString("DATE_CREATION"));
				return feesConfigurationDetVb;
			}
		};
		return mapper;
	}
	public List<FeesConfigurationDetVb> getQueryResults(FeesConfigurationDetVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.CHARGE_ID, TAppr.BUSINESS_LINE_ID, TAppr.BAND_SEQUENCE, RTRIM(LTRIM(format(TAppr.FROM_AMOUNT,'999,999,999,999,999,990')) FROM_AMOUNT,RTRIM(LTRIM(format(TAppr.TO_AMOUNT,'999,999,999,999,999,990')) TO_AMOUNT, "
			+ "RTRIM(LTRIM(format(TAppr.UNIT_CHARGE,'N5'))) UNIT_CHARGE, RTRIM(LTRIM(format(TAppr.PERCENTAGE,'N2'))) PERCENTAGE,"
			+ "RTRIM(LTRIM(format(TAppr.MIN_AMT,'N5'))) MIN_AMT,RTRIM(LTRIM(format(TAppr.MAX_AMT,'N5'))) MAX_AMT, TAppr.FEES_CONFIG_DET_STATUS_NT, TAppr.FEES_CONFIG_DET_STATUS,TAppr.RECORD_INDICATOR_NT,"
			+ "TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FEES_CONFIGURATION_DET TAppr ");

		String strWhereNotExists = new String(" Not Exists (Select 'X' From FEES_CONFIGURATION_DET_PEND TPend Where " + 
			"TAppr.COUNTRY = TPend.COUNTRY " + 
			"And TAppr.LE_BOOK = TPend.LE_BOOK And TAppr.CHARGE_ID = TPend.CHARGE_ID And TAppr.BUSINESS_LINE_ID = TPend.BUSINESS_LINE_ID And TAppr.BAND_SEQUENCE = TPend.BAND_SEQUENCE)");

		StringBuffer strBufPending = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.CHARGE_ID, TPend.BUSINESS_LINE_ID, TPend.BAND_SEQUENCE, RTRIM(LTRIM(format(TPend.FROM_AMOUNT,'999,999,999,999,999,990')) FROM_AMOUNT, RTRIM(LTRIM(format(TPend.TO_AMOUNT,'999,999,999,999,999,990')) TO_AMOUNT, "
			+ "RTRIM(LTRIM(format(TPend.UNIT_CHARGE,'N5'))) UNIT_CHARGE, RTRIM(LTRIM(format(TPend.PERCENTAGE,'N2'))) PERCENTAGE, "
			+ "RTRIM(LTRIM(format(TPend.MIN_AMT,'N5'))) MIN_AMT, RTRIM(LTRIM(format(TPend.MAX_AMT,'N5'))) MAX_AMT, TPend.FEES_CONFIG_DET_STATUS_NT, TPend.FEES_CONFIG_DET_STATUS,TPend.RECORD_INDICATOR_NT,"
			+ "TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From FEES_CONFIGURATION_DET_PEND TPend ");

		try
		{
			if (dObj.getFeesConfigDetStatus() != -1)
			{
				params.addElement(new Integer(dObj.getFeesConfigDetStatus()));
				CommonUtils.addToQuery("TAppr.FEES_CONFIG_DET_STATUS = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FEES_CONFIG_DET_STATUS = ?", strBufPending);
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
			if (ValidationUtil.isValid(dObj.getBusinessLineId()))
			{
				params.addElement(dObj.getBusinessLineId().toUpperCase());
				CommonUtils.addToQuery("TAppr.BUSINESS_LINE_ID = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BUSINESS_LINE_ID = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getBandSequence()))
			{
				params.addElement(dObj.getBandSequence());
				CommonUtils.addToQuery("TAppr.BAND_SEQUENCE = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.BAND_SEQUENCE = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getFromAmount()))
			{
				params.addElement(dObj.getFromAmount());
				CommonUtils.addToQuery("TAppr.FROM_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.FROM_AMOUNT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getToAmount()))
			{
				params.addElement(dObj.getToAmount());
				CommonUtils.addToQuery("TAppr.TO_AMOUNT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.TO_AMOUNT = ?", strBufPending);
			}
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
			if (ValidationUtil.isValid(dObj.getMinAmt()))
			{
				params.addElement(dObj.getMinAmt());
				CommonUtils.addToQuery("TAppr.MIN_AMT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MIN_AMT = ?", strBufPending);
			}
			if (ValidationUtil.isValid(dObj.getMaxAmt()))
			{
				params.addElement(dObj.getMaxAmt());
				CommonUtils.addToQuery("TAppr.MAX_AMT = ?", strBufApprove);
				CommonUtils.addToQuery("TPend.MAX_AMT = ?", strBufPending);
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

			String orderBy = " Order By COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, BAND_SEQUENCE ";
			return getQueryPopupResults(dObj,strBufPending, strBufApprove, strWhereNotExists, orderBy, params, getMapper());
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
	}
	public List<FeesConfigurationDetVb> getQueryResultsForReview(FeesConfigurationDetVb dObj, int intStatus){
		List<FeesConfigurationDetVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.CHARGE_ID, TAppr.BUSINESS_LINE_ID, TAppr.BAND_SEQUENCE, RTRIM(LTRIM(format(TAppr.FROM_AMOUNT,'999,999,999,999,999,990')) FROM_AMOUNT, RTRIM(LTRIM(format(TAppr.TO_AMOUNT,'999,999,999,999,999,990')) TO_AMOUNT, "
			+ "RTRIM(LTRIM(format(TAppr.UNIT_CHARGE,'N5'))) UNIT_CHARGE, RTRIM(LTRIM(format(TAppr.PERCENTAGE,'N2'))) PERCENTAGE, "
			+ "RTRIM(LTRIM(format(TAppr.MIN_AMT,'N5'))) MIN_AMT, RTRIM(LTRIM(format(TAppr.MAX_AMT,'N5'))) MAX_AMT, TAppr.FEES_CONFIG_DET_STATUS_NT, TAppr.FEES_CONFIG_DET_STATUS,"
			+ "TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FEES_CONFIGURATION_DET TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And TAppr.CHARGE_ID = ? And BUSINESS_LINE_ID = ? And TAppr.BAND_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.CHARGE_ID, TPend.BUSINESS_LINE_ID, TPend.BAND_SEQUENCE, RTRIM(LTRIM(format(TPend.FROM_AMOUNT,'999,999,999,999,999,990')) FROM_AMOUNT, RTRIM(LTRIM(format(TPend.TO_AMOUNT,'999,999,999,999,999,990')) TO_AMOUNT, "
			+ "RTRIM(LTRIM(format(TPend.UNIT_CHARGE,'N5'))) UNIT_CHARGE, RTRIM(LTRIM(format(TPend.PERCENTAGE,'N2'))) PERCENTAGE, "
			+ "RTRIM(LTRIM(format(TPend.MIN_AMT,'N5'))) MIN_AMT, RTRIM(LTRIM(format(TPend.MAX_AMT,'N5'))) MAX_AMT, TPend.FEES_CONFIG_DET_STATUS_NT, TPend.FEES_CONFIG_DET_STATUS,"
			+ "TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FEES_CONFIGURATION_DET_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And TPend.CHARGE_ID = ? And TPend.BUSINESS_LINE_ID = ? And TPend.BAND_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new Integer(dObj.getLeBook());
		objParams[2] = new String(dObj.getChargeID());
		objParams[3] = new String(dObj.getBusinessLineId());
		objParams[4] = new Integer(dObj.getBandSequence());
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
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}
	public List<FeesConfigurationDetVb> getQueryResultsForReview1(FeesConfigurationDetVb dObj, int intStatus){
		List<FeesConfigurationDetVb> collTemp = null;
		final int intKeyFieldsCount = 5;
		StringBuffer strQueryAppr = new StringBuffer("Select TAppr.COUNTRY, TAppr.LE_BOOK, TAppr.CHARGE_ID, TAppr.BUSINESS_LINE_ID, TAppr.BAND_SEQUENCE, TAppr.FROM_AMOUNT, TAppr.TO_AMOUNT, "
			+ "TAppr.UNIT_CHARGE, TAppr.PERCENTAGE, TAppr.MIN_AMT, TAppr.MAX_AMT, TAppr.FEES_CONFIG_DET_STATUS_NT, TAppr.FEES_CONFIG_DET_STATUS,"
			+ "TAppr.RECORD_INDICATOR_NT, TAppr.RECORD_INDICATOR,TAppr.MAKER, " + 
			"TAppr.VERIFIER,TAppr.INTERNAL_STATUS,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FEES_CONFIGURATION_DET TAppr Where TAppr.COUNTRY = ?  And TAppr.LE_BOOK = ? And TAppr.CHARGE_ID = ? And TAppr.BUSINESS_LINE_ID = ? And TAppr.BAND_SEQUENCE = ? ");

		StringBuffer strQueryPend = new StringBuffer("Select TPend.COUNTRY, TPend.LE_BOOK, TPend.CHARGE_ID, TPend.BUSINESS_LINE_ID, TPend.BAND_SEQUENCE, TPend.FROM_AMOUNT, TPend.TO_AMOUNT, "
			+ "TPend.UNIT_CHARGE, TPend.PERCENTAGE, TPend.MIN_AMT, TPend.MAX_AMT, TPend.FEES_CONFIG_DET_STATUS_NT, TPend.FEES_CONFIG_DET_STATUS,"
			+ "TPend.RECORD_INDICATOR_NT, TPend.RECORD_INDICATOR,TPend.MAKER, " + 
			"TPend.VERIFIER,TPend.INTERNAL_STATUS,Format(TPend.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TPend.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION" +
			" From FEES_CONFIGURATION_DET_PEND TPend Where TPend.COUNTRY = ?  And TPend.LE_BOOK = ? And TPend.CHARGE_ID = ? And TPend.BUSINESS_LINE_ID = ? And TPend.BAND_SEQUENCE = ? ");

		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(dObj.getCountry());
		objParams[1] = new Integer(dObj.getLeBook());
		objParams[2] = new String(dObj.getChargeID());
		objParams[3] = new String(dObj.getBusinessLineId());
		objParams[4] = new Integer(dObj.getBandSequence());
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
			logger.error("Error: getQueryResultsForReview Exception :   ");
			if(intStatus == 0)
				logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));
			else
				logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

			return null;
		}
	}	
	@Override
	protected List<FeesConfigurationDetVb> selectApprovedRecord(FeesConfigurationDetVb vObject){
		return getQueryResultsForReview1(vObject, Constants.STATUS_ZERO);
	}

	@Override
	protected List<FeesConfigurationDetVb> doSelectPendingRecord(FeesConfigurationDetVb vObject){
		return getQueryResultsForReview1(vObject, Constants.STATUS_PENDING);
	}
	public void setPendingRecordCount(FeesConfigurationVb objectTemp) {
		final int intKeyFieldsCount = 4;
		int intStatus = 1;
		StringBuffer strQueryPend = new StringBuffer("Select COUNT('X')" +
			" From FEES_CONFIGURATION_DET_PEND TPend Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.CHARGE_ID = ? and TPend.BUSINESS_LINE_ID = ? ");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getChargeID());
		objParams[3] = new String(objectTemp.getBusinessLineId());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing pending query");
				int count = getJdbcTemplate().queryForInt(strQueryPend.toString(),objParams);
				objectTemp.setPendingRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryPend == null) ? "strQueryPend is null" : strQueryPend.toString()));

		}
	}
	public void setCalculationRecordCount(FeesConfigurationVb objectTemp) {
		final int intKeyFieldsCount = 4;
		int intStatus = 1;
		StringBuffer strQueryAppr = new StringBuffer("Select COUNT('X')" +
				" From FEES_CONFIGURATION_DET TPend Where TPend.COUNTRY = ? AND TPend.LE_BOOK = ? AND TPend.CHARGE_ID = ? and TPend.BUSINESS_LINE_ID = ?");
		Object objParams[] = new Object[intKeyFieldsCount];
		objParams[0] = new String(objectTemp.getCountry());
		objParams[1] = new String(objectTemp.getLeBook());
		objParams[2] = new String(objectTemp.getChargeID());
		objParams[3] = new String(objectTemp.getBusinessLineId());
		try
		{
			if(!objectTemp.isVerificationRequired()){intStatus =0;}
			if(intStatus != 0){
				logger.info("Executing approved query");
				int count = getJdbcTemplate().queryForInt(strQueryAppr.toString(),objParams);
				objectTemp.setCalculationRecordsCount(count);
			}
		}
		catch(Exception ex){
			ex.printStackTrace();
			logger.error("Error: getQueryResultsForReview Exception :   ");
			logger.error(((strQueryAppr == null) ? "strQueryAppr is null" : strQueryAppr.toString()));

		}
	}
	@Override
	protected void setServiceDefaults(){
		serviceName = "FeesConfigDetStatus";
		serviceDesc = CommonUtils.getResourceManger().getString("feesConfigDet");
		tableName = "FEES_CONFIGURATION";
		childTableName = "FEES_CONFIGURATION_DET";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}
	@Override
	protected int getStatus(FeesConfigurationDetVb records){return records.getFeesConfigDetStatus();}

	@Override
	protected void setStatus(FeesConfigurationDetVb vObject,int status){vObject.setFeesConfigDetStatus(status);}

	@Override
	protected int doInsertionAppr(FeesConfigurationDetVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_DET( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, BAND_SEQUENCE, FROM_AMOUNT, TO_AMOUNT, UNIT_CHARGE, PERCENTAGE, " +
			"MIN_AMT, MAX_AMT, FEES_CONFIG_DET_STATUS_NT, FEES_CONFIG_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," + 
			" DATE_LAST_MODIFIED, DATE_CREATION) " + 
			" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence(), vObject.getFromAmount()
				, vObject.getToAmount(), vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmt(), vObject.getMaxAmt(), vObject.getFeesConfigDetStatusNt()
				, vObject.getFeesConfigDetStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doInsertionPend(FeesConfigurationDetVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_DET_PEND( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, BAND_SEQUENCE, FROM_AMOUNT, TO_AMOUNT, UNIT_CHARGE, PERCENTAGE, " +
				"MIN_AMT, MAX_AMT, FEES_CONFIG_DET_STATUS_NT, FEES_CONFIG_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," + 
				" DATE_LAST_MODIFIED, DATE_CREATION) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence(), vObject.getFromAmount()
				, vObject.getToAmount(), vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmt(), vObject.getMaxAmt(), vObject.getFeesConfigDetStatusNt()
				, vObject.getFeesConfigDetStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	public int doInsertionUplRecord(FeesConfigurationDetVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_DET_UPL( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, BAND_SEQUENCE, FROM_AMOUNT, TO_AMOUNT, UNIT_CHARGE, PERCENTAGE, " +
				"MIN_AMT, MAX_AMT, FEES_CONFIG_DET_STATUS_NT, FEES_CONFIG_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," + 
				" DATE_LAST_MODIFIED, DATE_CREATION) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), GetDate())";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence(), vObject.getFromAmount()
				, vObject.getToAmount(), vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmt(), vObject.getMaxAmt(), vObject.getFeesConfigDetStatusNt()
				, vObject.getFeesConfigDetStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doInsertionPendWithDc(FeesConfigurationDetVb vObject){
		String query = "Insert Into FEES_CONFIGURATION_DET_PEND( COUNTRY, LE_BOOK, CHARGE_ID, BUSINESS_LINE_ID, BAND_SEQUENCE, FROM_AMOUNT, TO_AMOUNT, UNIT_CHARGE, PERCENTAGE, " +
				"MIN_AMT, MAX_AMT, FEES_CONFIG_DET_STATUS_NT, FEES_CONFIG_DET_STATUS, RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS," + 
				" DATE_LAST_MODIFIED, DATE_CREATION) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, GetDate(), CONVERT(datetime, ?, 103))";
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence(), vObject.getFromAmount()
				, vObject.getToAmount(), vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmt(), vObject.getMaxAmt(), vObject.getFeesConfigDetStatusNt()
				, vObject.getFeesConfigDetStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(),
			 vObject.getMaker(), vObject.getVerifier(), vObject.getInternalStatus(), vObject.getDateCreation()};
		return getJdbcTemplate().update(query,args);
	}
	@Override
	protected int doUpdateAppr(FeesConfigurationDetVb vObject){
		String query = "Update FEES_CONFIGURATION_DET Set " + 
		" FROM_AMOUNT = ? , TO_AMOUNT = ? , UNIT_CHARGE = ? , PERCENTAGE = ? , MIN_AMT = ? , MAX_AMT = ? , FEES_CONFIG_DET_STATUS_NT = ? , "+
		" FEES_CONFIG_DET_STATUS = ? , RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		" Where COUNTRY = ? And LE_BOOK = ? And CHARGE_ID = ? And BUSINESS_LINE_ID = ? And BAND_SEQUENCE = ?";

		Object args[] = {vObject.getFromAmount()
				, vObject.getToAmount(), vObject.getUnitcharge(), vObject.getPercentage(), vObject.getMinAmt(), vObject.getMaxAmt(), vObject.getFeesConfigDetStatusNt()
				, vObject.getFeesConfigDetStatus(),
		 vObject.getRecordIndicatorNt(), vObject.getRecordIndicator(), vObject.getMaker(),
		 vObject.getVerifier(), vObject.getInternalStatus(), 
		 vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence()};

		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doUpdatePend(FeesConfigurationDetVb vObject){
		String query = "Update FEES_CONFIGURATION_DET_PEND Set " + 
		" FROM_AMOUNT = ? , TO_AMOUNT = ? , UNIT_CHARGE = ? , PERCENTAGE = ? , MIN_AMT = ? , MAX_AMT = ? , FEES_CONFIG_DET_STATUS_NT = ? , "+
		" FEES_CONFIG_DET_STATUS = ? , RECORD_INDICATOR_NT = ?, RECORD_INDICATOR = ?, MAKER = ?, VERIFIER = ?, " + 
		" INTERNAL_STATUS = ?, DATE_LAST_MODIFIED = GetDate() " + 
		" Where COUNTRY = ?  And LE_BOOK = ? And CHARGE_ID = ? and BUSINESS_LINE_ID = ? And BAND_SEQUENCE = ?";

		Object args[] = {vObject.getFromAmount(), vObject.getToAmount(), vObject.getUnitcharge(), vObject.getPercentage(), 
		 vObject.getMinAmt(), vObject.getMaxAmt(), vObject.getFeesConfigDetStatusNt(), vObject.getFeesConfigDetStatus(), vObject.getRecordIndicatorNt(), 
		 vObject.getRecordIndicator(), vObject.getMaker(),vObject.getVerifier(), vObject.getInternalStatus(),vObject.getCountry(), 
		 vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence()};


		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(FeesConfigurationDetVb vObject){
		String query = "Delete From FEES_CONFIGURATION_DET Where COUNTRY = ? And LE_BOOK = ? And CHARGE_ID = ? and BUSINESS_LINE_ID = ? And BAND_SEQUENCE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence()};
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int deletePendingRecord(FeesConfigurationDetVb vObject){
		String query = "Delete From FEES_CONFIGURATION_DET_PEND Where COUNTRY = ? And LE_BOOK = ? And CHARGE_ID = ? and BUSINESS_LINE_ID = ? And BAND_SEQUENCE = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId(), vObject.getBandSequence()};
		return getJdbcTemplate().update(query,args);
	}
	public int deleteUplRecord(FeesConfigurationVb vObject){
		String query = "Delete From FEES_CONFIGURATION_DET_UPL Where COUNTRY = ? And LE_BOOK = ? And CHARGE_ID = ? and BUSINESS_LINE_ID = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};
		return getJdbcTemplate().update(query,args);
	}
	public void deletePendingRecordByParent(FeesConfigurationVb vObject) {
		String query = "Delete From FEES_CONFIGURATION_DET_PEND  Where COUNTRY = ? And LE_BOOK = ? And CHARGE_ID = ? and BUSINESS_LINE_ID = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};
		getJdbcTemplate().update(query,args);
	}
	public void doDeleteApprRecordByPatent(FeesConfigurationVb vObject) {
		String query = "Delete From FEES_CONFIGURATION_DET  Where COUNTRY = ? And LE_BOOK = ? And CHARGE_ID = ? and BUSINESS_LINE_ID = ? " ;
		Object args[] = {vObject.getCountry(), vObject.getLeBook(), vObject.getChargeID(), vObject.getBusinessLineId()};
		getJdbcTemplate().update(query,args);
	}
	@Override
	protected String frameErrorMessage(FeesConfigurationDetVb vObject, String strOperation)
	{
		// specify all the key fields and their values first
		String strErrMsg = new String("");
		try {
			strErrMsg =  strErrMsg + " COUNTRY:" + vObject.getCountry();
			strErrMsg =  strErrMsg + " LE_BOOK:" + vObject.getLeBook();
			strErrMsg =  strErrMsg + " CHARGE_ID:" + vObject.getChargeID();
			strErrMsg =  strErrMsg + " BUSINESS_LINE_ID:" + vObject.getBusinessLineId();
			strErrMsg =  strErrMsg + " BAND_SEQUENCE:" + vObject.getBandSequence();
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
	protected String getAuditString(FeesConfigurationDetVb vObject)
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
			
			if(vObject.getBandSequence() != null)
				strAudit.append(vObject.getBandSequence().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");	

			if(vObject.getFromAmount() != null)
				strAudit.append(vObject.getFromAmount().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");	

			if(vObject.getToAmount() != null)
				strAudit.append(vObject.getToAmount().trim());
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
			
			if(vObject.getMinAmt() != null)
				strAudit.append(vObject.getMinAmt().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");
			
			if(vObject.getMaxAmt() != null)
				strAudit.append(vObject.getMaxAmt().trim());
			else
				strAudit.append("NULL");
			strAudit.append("!|#");

			strAudit.append(vObject.getFeesConfigDetStatusNt());
			strAudit.append("!|#");
			strAudit.append(vObject.getFeesConfigDetStatus());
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
