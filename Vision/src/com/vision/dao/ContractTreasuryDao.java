package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.CommonUtils;
import com.vision.util.ValidationUtil;
import com.vision.vb.ContractTreasuryVb;

public class ContractTreasuryDao extends AbstractDao<ContractTreasuryVb> {
	@Override
	protected RowMapper getMapper(){
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ContractTreasuryVb contractTreasuryVb = new ContractTreasuryVb();
				contractTreasuryVb.setContractSequenceNumber(rs.getString("CONTRACT_SEQUENCE_NUMBER"));
				contractTreasuryVb.setIssueId(rs.getString("ISSUE_ID"));
				contractTreasuryVb.setDealSequenceNumber(rs.getInt("DEAL_SEQUENCE_NUMBER"));
				contractTreasuryVb.setQtyTraded(rs.getString("QTY_TRADED"));
				contractTreasuryVb.setBuySellInd(rs.getString("BUY_SELL_IND"));
				contractTreasuryVb.setPrice(rs.getString("PRICE"));
				contractTreasuryVb.setYield(rs.getString("YIELD"));
				contractTreasuryVb.setIssueDate(rs.getString("ISSUE_DATE"));
				contractTreasuryVb.setDealDate(rs.getString("DEAL_DATE"));
				contractTreasuryVb.setValueDate(rs.getString("VALUE_DATE"));
				contractTreasuryVb.setMaturityDate(rs.getString("MATURITY_DATE"));
				contractTreasuryVb.setSettlementDate(rs.getString("SETTLEMENT_DATE"));
				contractTreasuryVb.setSettlementValue(rs.getString("SETTLEMENT_VALUE"));
				contractTreasuryVb.setDealState(rs.getString("DEAL_STATE"));
				contractTreasuryVb.setTradeCcy(rs.getString("TRADE_CCY"));
				contractTreasuryVb.setDateLastModified(rs.getString("DATE_LAST_MODIFIED"));
				contractTreasuryVb.setDateCreation(rs.getString("DATE_CREATION"));
				return contractTreasuryVb;
			}
		};
		return mapper;
	}

	public List<ContractTreasuryVb> getQueryResultsfoTreasury(ContractTreasuryVb dObj){
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("Select TAppr.CONTRACT_SEQUENCE_NUMBER, " + 
			"TAppr.ISSUE_ID,TAppr.DEAL_SEQUENCE_NUMBER,TAppr.QTY_TRADED,TAppr.BUY_SELL_IND,TAppr.PRICE, " + 
			"RTRIM(LTRIM(format(TAppr.YIELD,'N2'))) as YIELD,Format(TAppr.ISSUE_DATE, 'dd-MM-yyyy') ISSUE_DATE,Format(TAppr.DEAL_DATE, " + 
			" 'dd-MM-yyyy') DEAL_DATE,Format(TAppr.VALUE_DATE, 'dd-MM-yyyy') VALUE_DATE,Format(TAppr.MATURITY_DATE, " + 
			" 'dd-MM-yyyy') MATURITY_DATE,Format(TAppr.SETTLEMENT_DATE, 'dd-MM-yyyy') SETTLEMENT_DATE, " + 
			"TAppr.SETTLEMENT_VALUE,TAppr.DEAL_STATE,TAppr.TRADE_CCY,Format(TAppr.DATE_LAST_MODIFIED, " + 
			" 'dd-MM-yyyy HH:mm:ss') DATE_LAST_MODIFIED,Format(TAppr.DATE_CREATION, 'dd-MM-yyyy HH:mm:ss') DATE_CREATION From CONTRACT_TREASURY TAppr ");

		try
		{
			if (ValidationUtil.isValid(dObj.getContractSequenceNumber()))
			{
				params.addElement(dObj.getContractSequenceNumber());
				CommonUtils.addToQuery("TAppr.CONTRACT_SEQUENCE_NUMBER = ?", strBufApprove);
			}

			String orderBy = " Order By CONTRACT_SEQUENCE_NUMBER, ISSUE_ID, DEAL_SEQUENCE_NUMBER";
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
