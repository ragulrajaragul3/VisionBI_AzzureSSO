package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.ContractLoansVb;

public class ContractLoansDao extends AbstractDao<ContractLoansVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractLoansVb contractLoansVb = new ContractLoansVb();
				contractLoansVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				contractLoansVb.setLoanSequenceNumber(rs.getInt("LOAN_SEQUENCE_NUMBER"));
				contractLoansVb.setScheduleDate(rs.getString("EFFETIVE_DATE"));
				contractLoansVb.setEmiAmount(rs.getString("LIMIT_AMOUNT"));
				contractLoansVb.setDueAmount(rs.getString("DISBURSEMENT_AMOUNT"));
				contractLoansVb.setDpdString(rs.getString("LIMIT_TYPE"));
				contractLoansVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				contractLoansVb.setDateCreation(rs.getString("DATE_CREATION"));
				return contractLoansVb;
			}
		};
		return mapper;
	}

	public List<ContractLoansVb> getQueryResultsForLoans(ContractLoansVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, "+ 
	            " TAppr.LOAN_SEQUENCE_NUMBER, "+
	            " Format(TAppr.EFFETIVE_DATE, 'dd-MM-yyyy') EFFETIVE_DATE, "+
	            " TAppr.LIMIT_TYPE,TAppr.LIMIT_AMOUNT,TAppr.DISBURSEMENT_AMOUNT, "+
	            " Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, "+ 
	            " Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CONTRACT_LOANS TAppr ");
		try
		{
			if (ValidationUtil.isValid(dObj.getContractSequenceNumber()))
			{
				params.addElement(dObj.getContractSequenceNumber());
				CommonUtils.addToQuery("TAppr.CONTRACT_SEQUENCE_NUMBER = ?", strBufApprove);
			}

			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, LOAN_SEQUENCE_NUMBER ";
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
