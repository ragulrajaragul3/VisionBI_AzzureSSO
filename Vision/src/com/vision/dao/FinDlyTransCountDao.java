package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.authentication.SessionContextHolder;
import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.FinDlyTransCountVb;

public class FinDlyTransCountDao extends AbstractDao<FinDlyTransCountVb> {
	public RowMapper getQueryPopupMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyTransCountVb finDlyTransCountVb = new FinDlyTransCountVb();
				finDlyTransCountVb.setCountry(rs.getString("COUNTRY"));
				finDlyTransCountVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyTransCountVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyTransCountVb.setContractId(rs.getString("CONTRACT_ID"));
				return finDlyTransCountVb;
			}
		};
		return mapper;
	}
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				FinDlyTransCountVb finDlyTransCountVb = new FinDlyTransCountVb();
				finDlyTransCountVb.setCountry(rs.getString("COUNTRY"));
				finDlyTransCountVb.setLeBook(rs.getString("LE_BOOK"));
				finDlyTransCountVb.setCurrency(rs.getString("CURRENCY"));
				finDlyTransCountVb.setSourceId(rs.getInt("SOURCE_ID"));
				finDlyTransCountVb.setSourceIdNt(rs.getInt("SOURCE_ID_NT"));
				finDlyTransCountVb.setChannelAt(rs.getInt("TRANSACTION_CHANNEL_AT"));
				finDlyTransCountVb.setChannel(rs.getString("TRANSACTION_CHANNEL"));
				finDlyTransCountVb.setBusinessDate(rs.getString("BUSINESS_DATE"));
				finDlyTransCountVb.setTransCountDr(rs.getString("TRANS_COUNT_DR"));
				finDlyTransCountVb.setTransCountCr(rs.getString("TRANS_COUNT_CR"));
				finDlyTransCountVb.setTransFailure(rs.getString("TRANS_FAILURE"));
				finDlyTransCountVb.setProcessOuc(rs.getString("PROCESS_OUC"));
				finDlyTransCountVb.setTransactionCode(rs.getString("TRANSACTION_CODE"));
				finDlyTransCountVb.setCustomerId(rs.getString("CUSTOMER_ID"));
				finDlyTransCountVb.setContractId(rs.getString("CONTRACT_ID"));
				finDlyTransCountVb.setTransVolumeCr(rs.getString("TRANS_VOLUME_CR"));
				finDlyTransCountVb.setTransVolumeDr(rs.getString("TRANS_VOLUME_DR"));
				finDlyTransCountVb.setOfficeAccount(rs.getString("OFFICE_ACCOUNT"));
				finDlyTransCountVb.setVisionGl(rs.getString("VISION_GL"));
				finDlyTransCountVb.setGlEnrichId(rs.getString("GL_ENRICH_ID"));
				finDlyTransCountVb.setValueDate(rs.getString("VALUE_DATE"));
				return finDlyTransCountVb;
			}
		};
		return mapper;
	}
	public List<FinDlyTransCountVb> getQueryPopupResults(FinDlyTransCountVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select Distinct TAppr.COUNTRY, TAppr.LE_BOOK, " + 
			" TAppr.CUSTOMER_ID, TAppr.CONTRACT_ID" + 
			" From FIN_DLY_TRANS_COUNT TAppr ");
		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement(dObj.getCustomerId());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement(dObj.getContractId());
				CommonUtils.addToQuery("TAppr.CONTRACT_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
			}
			if (dObj.getSourceId() != -1)
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getChannel()) && !"-1".equalsIgnoreCase(dObj.getChannel()))
			{
				params.addElement(dObj.getChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBusinessDate()))
			{
				params.addElement(dObj.getBusinessDate());
				CommonUtils.addToQuery("TAppr.BUSINESS_DATE = CONVERT(date, ?, 103)", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransCountDr()))
			{
				params.addElement(dObj.getTransCountDr());
				CommonUtils.addToQuery("TAppr.TRANS_COUNT_DR = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransCountCr()))
			{
				params.addElement(dObj.getTransCountCr());
				CommonUtils.addToQuery("TAppr.TRANS_COUNT_CR = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransFailure()))
			{
				params.addElement(dObj.getTransFailure());
				CommonUtils.addToQuery("TAppr.TRANS_FAILURE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getProcessOuc()))
			{
				params.addElement("%" + dObj.getProcessOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROCESS_OUC) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				params.addElement("%" + dObj.getOfficeAccount().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OFFICE_ACCOUNT) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getValueDate()))
			{
				params.addElement(dObj.getValueDate());
				CommonUtils.addToQuery("TAppr.VALUE_DATE = CONVERT(date, ?, 103)", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GL_ENRICH_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransactionCode()))
			{
				params.addElement("%" + dObj.getTransactionCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransVolumeCr()))
			{
				params.addElement(dObj.getTransVolumeCr());
				CommonUtils.addToQuery("TAppr.TRANS_VOLUME_CR = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransVolumeDr()))
			{
				params.addElement(dObj.getTransVolumeDr());
				CommonUtils.addToQuery("TAppr.TRANS_VOLUME_DR = ?", strBufApprove);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
				}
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

		String orderBy = " Order By COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID";
		return getQueryPopupResults(dObj,new StringBuffer(), strBufApprove, new String(), orderBy, params, getQueryPopupMapper());
	}

	public List<FinDlyTransCountVb> getQueryResults(FinDlyTransCountVb dObj, int intStatus){
		Vector<Object> params = new Vector<Object>();
		setServiceDefaults();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.COUNTRY,TAppr.LE_BOOK, " + 
			"TAppr.CURRENCY,TAppr.SOURCE_ID,TAppr.SOURCE_ID_NT,TAppr.TRANSACTION_CHANNEL_AT,TAppr.TRANSACTION_CHANNEL,TAppr.OFFICE_ACCOUNT," + 
			"RTRIM(LTRIM(format(TAppr.BUSINESS_DATE, 'dd-MM-yyyy'))) BUSINESS_DATE,TAppr.TRANS_COUNT_DR, TAppr.TRANS_COUNT_CR,TAppr.TRANS_FAILURE,RTRIM(LTRIM(format(TAppr.VALUE_DATE, 'dd-MM-yyyy'))) VALUE_DATE, " + 
			"TAppr.PROCESS_OUC,TAppr.TRANSACTION_CODE,TAppr.CUSTOMER_ID,TAppr.CONTRACT_ID, " +
			"RTRIM(LTRIM(format(TAppr.TRANS_VOLUME_CR,'N2'))) AS TRANS_VOLUME_CR,TAppr.VISION_GL,TAppr.GL_ENRICH_ID, " + 
			"RTRIM(LTRIM(format(TAppr.TRANS_VOLUME_DR,'N2'))) AS TRANS_VOLUME_DR From FIN_DLY_TRANS_COUNT TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getCountry()))
			{
				params.addElement(dObj.getCountry());
				CommonUtils.addToQuery("TAppr.COUNTRY = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getLeBook()))
			{
				params.addElement(dObj.getLeBook());
				CommonUtils.addToQuery("TAppr.LE_BOOK = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCustomerId()))
			{
				params.addElement(dObj.getCustomerId());
				CommonUtils.addToQuery("TAppr.CUSTOMER_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getContractId()))
			{
				params.addElement(dObj.getContractId());
				CommonUtils.addToQuery("TAppr.CONTRACT_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getCurrency()))
			{
				params.addElement("%" + dObj.getCurrency().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.CURRENCY) like ?", strBufApprove);
			}
			if (dObj.getSourceId() != -1)
			{
				params.addElement(dObj.getSourceId());
				CommonUtils.addToQuery("TAppr.SOURCE_ID = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getChannel()) && !"-1".equalsIgnoreCase(dObj.getChannel()))
			{
				params.addElement(dObj.getChannel());
				CommonUtils.addToQuery("TAppr.TRANSACTION_CHANNEL = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getBusinessDate()))
			{
				params.addElement(dObj.getBusinessDate());
				CommonUtils.addToQuery("TAppr.BUSINESS_DATE = CONVERT(date, ?, 103)", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransCountDr()))
			{
				params.addElement(dObj.getTransCountDr());
				CommonUtils.addToQuery("TAppr.TRANS_COUNT_DR = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransCountCr()))
			{
				params.addElement(dObj.getTransCountCr());
				CommonUtils.addToQuery("TAppr.TRANS_COUNT_CR = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransFailure()))
			{
				params.addElement(dObj.getTransFailure());
				CommonUtils.addToQuery("TAppr.TRANS_FAILURE = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getProcessOuc()))
			{
				params.addElement("%" + dObj.getProcessOuc().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.PROCESS_OUC) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getOfficeAccount()))
			{
				params.addElement("%" + dObj.getOfficeAccount().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.OFFICE_ACCOUNT) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getVisionGl()))
			{
				params.addElement("%" + dObj.getVisionGl().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.VISION_GL) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getValueDate()))
			{
				params.addElement(dObj.getValueDate());
				CommonUtils.addToQuery("TAppr.VALUE_DATE = CONVERT(date, ?, 103)", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getGlEnrichId()))
			{
				params.addElement("%" + dObj.getGlEnrichId().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.GL_ENRICH_ID) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransactionCode()))
			{
				params.addElement("%" + dObj.getTransactionCode().toUpperCase() + "%" );
				CommonUtils.addToQuery("UPPER(TAppr.TRANSACTION_CODE) like ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransVolumeCr()))
			{
				params.addElement(dObj.getTransVolumeCr());
				CommonUtils.addToQuery("TAppr.TRANS_VOLUME_CR = ?", strBufApprove);
			}
			if (ValidationUtil.isValid(dObj.getTransVolumeDr()))
			{
				params.addElement(dObj.getTransVolumeDr());
				CommonUtils.addToQuery("TAppr.TRANS_VOLUME_DR = ?", strBufApprove);
			}
			//check if the column [RECORD_INDICATOR] should be included in the query
			if (dObj.getRecordIndicator() != -1){
				if (dObj.getRecordIndicator() > 3){
					params.addElement(new Integer(0));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR > ?", strBufApprove);
				}else{
					params.addElement(new Integer(dObj.getRecordIndicator()));
					CommonUtils.addToQuery("TAppr.RECORD_INDICATOR = ?", strBufApprove);
				}
			}

			String orderBy = " Order By COUNTRY, LE_BOOK, CUSTOMER_ID, CONTRACT_ID, OFFICE_ACCOUNT, VISION_GL, GL_ENRICH_ID, TRANSACTION_CHANNEL, BUSINESS_DATE, VALUE_DATE, TRANSACTION_CODE, PROCESS_OUC";
			return getQueryPopupResults(dObj, new StringBuffer(), strBufApprove,  new String(), orderBy, params);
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

	@Override
	protected void setServiceDefaults(){
		serviceName = "FinDlyTransCount";
		serviceDesc = CommonUtils.getResourceManger().getString("finDlyTransCount");
		tableName = "FIN_DLY_TRANS_COUNT";
		childTableName = "FIN_DLY_TRANS_COUNT";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}


}
