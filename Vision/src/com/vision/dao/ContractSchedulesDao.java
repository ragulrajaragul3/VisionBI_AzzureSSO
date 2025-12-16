package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.ContractSchedulesVb;

public class ContractSchedulesDao extends AbstractDao<ContractSchedulesVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractSchedulesVb contractSchedulesVb = new ContractSchedulesVb();
				contractSchedulesVb.setContractSequenceNumber(rs.getInt("CONTRACT_SEQUENCE_NUMBER"));
				contractSchedulesVb.setScheduleDate(rs.getString("SCHEDULE_DATE"));
				contractSchedulesVb.setPaymentDate(rs.getString("PAYMENT_DATE"));
				contractSchedulesVb.setPrincipalAmountDue(rs.getString("PRINCIPAL_AMOUNT_DUE"));
				contractSchedulesVb.setPrincipalAmountPaid(rs.getString("PRINCIPAL_AMOUNT_PAID"));
				contractSchedulesVb.setIntAmountDue(rs.getString("INT_AMOUNT_DUE"));
				contractSchedulesVb.setIntAmountPaid(rs.getString("INT_AMOUNT_PAID"));
				contractSchedulesVb.setOutstandingAmount(rs.getString("OUTSTANDING_AMOUNT"));
				contractSchedulesVb.setTenorCode(rs.getString("TENOR_CODE"));
				contractSchedulesVb.setTenorApplicationCodeNt(rs.getInt("TENOR_APPLICATION_CODE_NT"));
				contractSchedulesVb.setTenorApplicationCode(rs.getInt("TENOR_APPLICATION_CODE"));
				contractSchedulesVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				contractSchedulesVb.setDateCreation(rs.getString("DATE_CREATION"));
				return contractSchedulesVb;
			}
		};
		return mapper;
	}
	public List<ContractSchedulesVb> getQueryResultsfoSchedules(ContractSchedulesVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, TAppr.TENOR_CODE," + 
			"Format(TAppr.SCHEDULE_DATE, 'dd-MM-yyyy') SCHEDULE_DATE,Format(TAppr.PAYMENT_DATE, " + 
			" 'dd-MM-yyyy') PAYMENT_DATE," +
			"RTRIM(LTRIM(format(TAppr.PRINCIPAL_AMOUNT_DUE,'N5'))) as PRINCIPAL_AMOUNT_DUE," +
			"RTRIM(LTRIM(format(TAppr.PRINCIPAL_AMOUNT_PAID,'N5'))) as  PRINCIPAL_AMOUNT_PAID, " + 
			"RTRIM(LTRIM(format(TAppr.INT_AMOUNT_DUE,'N5'))) as INT_AMOUNT_DUE," +
			"RTRIM(LTRIM(format(TAppr.INT_AMOUNT_PAID,'N5'))) as INT_AMOUNT_PAID," +
			"RTRIM(LTRIM(format(TAppr.OUTSTANDING_AMOUNT,'N5'))) as OUTSTANDING_AMOUNT," +
			"TAppr.TENOR_APPLICATION_CODE_NT, " + 
			"TAppr.TENOR_APPLICATION_CODE,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CONTRACT_SCHEDULES TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getContractSequenceNumber()))
			{
				params.addElement(dObj.getContractSequenceNumber());
				CommonUtils.addToQuery("TAppr.CONTRACT_SEQUENCE_NUMBER = ?", strBufApprove);
			}

			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, SCHEDULE_DATE";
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
}
