package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.ContractsDpdVb;

public class ContractDpdDao extends AbstractDao<ContractsDpdVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractsDpdVb contractDpdVb = new ContractsDpdVb();
				contractDpdVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				contractDpdVb.setYearMonth(rs.getInt("YEAR_MONTH"));
				contractDpdVb.setDaysPastDue(rs.getInt("DAYS_PAST_DUE"));
				contractDpdVb.setDpdAmount(rs.getString("DPD_AMOUNT"));
				contractDpdVb.setMovementDr(rs.getString("MOVEMENT_DR"));
				contractDpdVb.setMovementCr(rs.getString("MOVEMENT_CR"));
				contractDpdVb.setTenorApplicationCodeNt(rs.getInt("TENOR_APPLICATION_CODE_NT"));
				contractDpdVb.setTenorApplicationCode(rs.getInt("TENOR_APPLICATION_CODE"));
				contractDpdVb.setTenorCode(rs.getString("TENOR_CODE"));
				contractDpdVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				contractDpdVb.setDateCreation(rs.getString("DATE_CREATION"));
				contractDpdVb.setMinBalance(rs.getString("MIN_BALANCE"));
				contractDpdVb.setMaxBalance(rs.getString("MAX_BALANCE"));
				return contractDpdVb;
			}
		};
		return mapper;
	}

	public List<ContractsDpdVb> getQueryResultsForContractDpd(ContractsDpdVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.YEAR_MONTH,TAppr.DAYS_PAST_DUE,TAppr.DPD_AMOUNT,TAppr.MOVEMENT_DR,TAppr.MOVEMENT_CR, " + 
			"TAppr.TENOR_APPLICATION_CODE_NT,TAppr.TENOR_APPLICATION_CODE,TAppr.TENOR_CODE,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION, " + 
			"TAppr.MIN_BALANCE,TAppr.MAX_BALANCE From CONTRACT_DPD TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getContractSequenceNumber()))
			{
				params.addElement(dObj.getContractSequenceNumber());
				CommonUtils.addToQuery("TAppr.CONTRACT_SEQUENCE_NUMBER = ?", strBufApprove);
			}
			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, YEAR_MONTH";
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
