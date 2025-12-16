package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.ContractOdsVb;

public class ContractOdsDao extends AbstractDao<ContractOdsVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractOdsVb contractOdsVb = new ContractOdsVb();
				contractOdsVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				contractOdsVb.setOdSequenceNumber(rs.getString("OD_SEQUENCE_NUMBER"));
				contractOdsVb.setOdStatus(rs.getString("OD_STATUS"));
				contractOdsVb.setSupercedeFlag(rs.getString("SUPERCEDE_FLAG"));
				contractOdsVb.setSanctionLimit(rs.getString("SANCTION_LIMIT"));
				contractOdsVb.setLimitSancDate(rs.getString("LIMIT_SANC_DATE"));
				contractOdsVb.setLimitExpDate(rs.getString("LIMIT_EXP_DATE"));
				contractOdsVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				contractOdsVb.setDateCreation(rs.getString("DATE_CREATION"));
				return contractOdsVb;
			}
		};
		return mapper;
	}

	public List<ContractOdsVb> getQueryResultsforContractOds(ContractOdsVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.OD_SEQUENCE_NUMBER,TAppr.OD_STATUS,TAppr.SUPERCEDE_FLAG,TAppr.SANCTION_LIMIT, " + 
			"Format(TAppr.LIMIT_SANC_DATE, 'dd-MM-yyyy') LIMIT_SANC_DATE,Format(TAppr.LIMIT_EXP_DATE, " + 
			" 'dd-MM-yyyy') LIMIT_EXP_DATE,Format(TAppr.DATE_LAST_MODIFIED, 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED, " + 
			"Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CONTRACT_ODS TAppr ");
		try
		{
			if (ValidationUtil.isValid(dObj.getContractSequenceNumber()))
			{
				params.addElement(dObj.getContractSequenceNumber());
				CommonUtils.addToQuery("TAppr.CONTRACT_SEQUENCE_NUMBER = ?", strBufApprove);
			}
			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, OD_SEQUENCE_NUMBER";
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
