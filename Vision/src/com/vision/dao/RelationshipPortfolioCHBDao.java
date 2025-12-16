package com.vision.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Vector;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.datasource.DataSourceUtils;
import org.springframework.jdbc.support.JdbcUtils;

import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RelationshipPortfolioVb;

public class RelationshipPortfolioCHBDao extends RelationshipPortfolioDao{

	public List<AccountOfficersVb> getAllActiveAcountOfficers(){
		String query="SELECT DISTINCT STAFF_ID, AO_NAME, AO_ATTRIBUTE_2 FROM ACCOUNT_OFFICERS WHERE AO_STATUS = 0 AND STAFF_ID != 'NA'" +
				"	GROUP BY STAFF_ID,ACCOUNT_OFFICER,AO_NAME,AO_ATTRIBUTE_2 ORDER BY AO_NAME";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				AccountOfficersVb accountOfficer = new AccountOfficersVb();
				accountOfficer.setAccountOfficer(rs.getString("STAFF_ID"));
				accountOfficer.setAoName(rs.getString("AO_NAME"));
				accountOfficer.setAoAttribute2(rs.getString("AO_ATTRIBUTE_2"));
				return accountOfficer;
			}
		};
		return getJdbcTemplate().query(query, mapper);
	}
	public List<AccountOfficersVb> getLatestTransactionActivityData(String customerId){
		String query="SELECT CONTRACT_ID, Format(business_date,'DD-MM-RRRR') BUSINESS_DATE, CURRENCY, RTRIM(LTRIM(format(AMOUNT,'N2'))) AMOUNT FROM ( SELECT ROWNUM SORT_ORDER ,T1.* FROM(" +
		"SELECT CONTRACT_ID, BUSINESS_DATE, CURRENCY, TRANS_VOLUME_DR+TRANS_VOLUME_CR AMOUNT FROM FIN_DLY_TRANS_COUNT " +
		"WHERE TRANSACTION_CODE !='TC29999' AND VISION_GL BETWEEN '20000' AND '39999' AND CUSTOMER_ID  = '"+customerId+"' ORDER BY CONTRACT_ID DESC ) T1) WHERE SORT_ORDER <= 5";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
				relationshipPortfolioVb.setAccountName(rs.getString("CONTRACT_ID"));
				relationshipPortfolioVb.setCurrency(rs.getString("CURRENCY"));
				relationshipPortfolioVb.setDealDate(rs.getString("BUSINESS_DATE"));
				relationshipPortfolioVb.setEop(rs.getString("AMOUNT"));
				return relationshipPortfolioVb;
			}
		};
		return getJdbcTemplate().query(query, mapper);
	}
	public List<RelationshipPortfolioVb> getDistinctOfCustomesProducts(String country, String leBook, String aoAttribute2, String yearMonth, String accountOfficer){
		Object[] args = null;
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer("select DISTINCT T1.COUNTRY, T1.LE_BOOK, T1.CUSTOMER_ID, CD.CUSTOMER_ACRONYM   " +
		" from fin_dly_headers t1,fin_dly_balances t2,"+
		" fin_dly_mappings t3,ACCOUNT_OFFICERS T4, CUSTOMERS_DLY CD "+
		" where t1.country =t2.country"+
		" and t1.le_book = t2.le_book"+
		" and t1.year_month =t2.year_month"+
		" and t1.sequence_fd = t2.sequence_fd"+
		" and t2.country =t3.country"+
		" and t2.le_book = t3.le_book"+
		" and t2.year_month =t3.year_month"+
		" and t2.sequence_fd = t3.sequence_fd"+
		" and t2.dr_cr_bal_ind = t3.dr_cr_bal_ind"+
		" AND T1.CUSTOMER_ID !='D000'"+
		" AND T1.RECORD_TYPE !=9999"+
		" AND T1.COUNTRY =T4.COUNTRY"+
		" AND T1.LE_BOOK = T4.LE_BOOK"+
		" AND T1.ACCOUNT_OFFICER =T4.ACCOUNT_OFFICER"+
		" AND CD.CUSTOMER_ID = T1.CUSTOMER_ID"+
		" AND CD.COUNTRY = T1.COUNTRY"+
		" AND CD.CUSTOMER_MASK = 'N'"+
		" AND CD.LE_BOOK = T1.LE_BOOK");
		if (ValidationUtil.isValid(country)){
			params.add(country.toUpperCase());
			CommonUtils.addToQuerySpecialCase("UPPER(T1.COUNTRY)  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(leBook)){
			params.add(leBook);
			CommonUtils.addToQuerySpecialCase("T1.LE_BOOK  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(yearMonth)){
			params.add(yearMonth);
			CommonUtils.addToQuerySpecialCase("T1.YEAR_MONTH = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(aoAttribute2)){
			params.add(aoAttribute2.toUpperCase());
			CommonUtils.addToQuerySpecialCase("UPPER(T4.AO_ATTRIBUTE_2)  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(accountOfficer)){
			params.add(accountOfficer);
			CommonUtils.addToQuerySpecialCase("T4.STAFF_ID  = ?", strBufApprove);
		}
		strBufApprove.append(" order by T1.CUSTOMER_ID ");
		args = new Object[params.size()];
		
		for(int Ctr=0; Ctr < params.size(); Ctr++)
			args[Ctr] = (Object) params.elementAt(Ctr);		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
				//relationshipPortfolioVb.setCountry(rs.getString("COUNTRY"));
				//relationshipPortfolioVb.setLeBook(rs.getString("LE_BOOK"));
				relationshipPortfolioVb.setCutomerId(rs.getString("CUSTOMER_ID"));
				relationshipPortfolioVb.setCustomerName(rs.getString("CUSTOMER_ACRONYM"));
				//relationshipPortfolioVb.setProduct(rs.getString("PRODUCT"));
				//relationshipPortfolioVb.setProductDesc(rs.getString("PRODUCT_SHORT_DESC"));
				return relationshipPortfolioVb;
			}
		};
		return getJdbcTemplate().query(strBufApprove.toString(), args, mapper);
	}
	public List<RelationshipPortfolioVb> getAccountsDetails(String country, String leBook, 
		String yearMonth, String customerId, String product, String divisionalHead, String accountOfficer){
		Object[] args = null;
		Vector<Object> params = new Vector<Object>();
		StringBuffer strBufApprove = new StringBuffer(" SELECT FDH.CUSTOMER_ID, FDH.CONTRACT_ID, AD.ACCOUNT_NAME, FDM.PRODUCT, PC.PRODUCT_SHORT_DESC, FDH.CURRENCY, " +
		" RTRIM(LTRIM(format(SUM(CASE WHEN FDB.BAL_TYPE = 51 THEN BALANCE_31 ELSE 0 End),'N2')))  EOP ,"+
		" RTRIM(LTRIM(format(SUM(CASE WHEN FDB.BAL_TYPE = 54 THEN (BALANCE_01 + BALANCE_02 + BALANCE_03 + BALANCE_04 + BALANCE_05 + BALANCE_06 + BALANCE_07 + BALANCE_08 + BALANCE_09 +"+                    
		" BALANCE_10 + BALANCE_11 + BALANCE_12 + BALANCE_13 + BALANCE_14 + BALANCE_15 + BALANCE_16 + BALANCE_17 + BALANCE_18 + BALANCE_19 + BALANCE_20 +"+
		" BALANCE_21 + BALANCE_22 + BALANCE_23 + BALANCE_24 + BALANCE_25 + BALANCE_26 + BALANCE_27 + BALANCE_28 + BALANCE_29 + BALANCE_30  + BALANCE_31) ELSE 0 End),'N2')))  PNL_BALANCE"+
		" FROM FIN_DLY_HEADERS FDH, FIN_DLY_BALANCES FDB, ACCOUNTS_DLY AD, FIN_DLY_MAPPINGS FDM, ACCOUNT_OFFICERS AO, PRODUCT_CODES PC "+
		" WHERE FDH.COUNTRY = FDB.COUNTRY"+
		" AND FDH.LE_BOOK = FDB.LE_BOOK"+
		" AND FDH.YEAR_MONTH = FDB.YEAR_MONTH"+
		" AND FDH.SEQUENCE_FD = FDB.SEQUENCE_FD"+
		" AND FDH.COUNTRY = AD.COUNTRY "+
		" AND FDH.LE_BOOK = AD.LE_BOOK"+
		" AND FDH.CONTRACT_ID = AD.ACCOUNT_NO"+
		" AND FDB.COUNTRY = FDM.COUNTRY"+
		" AND FDB.LE_BOOK = FDM.LE_BOOK"+
		" AND FDB.YEAR_MONTH = FDM.YEAR_MONTH"+
		" AND FDB.SEQUENCE_FD = FDM.SEQUENCE_FD"+
		" AND FDB.DR_CR_BAL_IND = FDM.DR_CR_BAL_IND"+
		" AND FDH.COUNTRY = AO.COUNTRY"+
		" AND FDH.LE_BOOK = AO.LE_BOOK"+
		" AND FDH.CUSTOMER_ID !='D000'"+
		" AND FDH.RECORD_TYPE !=9999 "+
		" AND PC.PRODUCT = FDM.PRODUCT");
		if (ValidationUtil.isValid(country)){
			params.add(country.toUpperCase());
			CommonUtils.addToQuerySpecialCase("UPPER(FDH.COUNTRY)  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(leBook)){
			params.add(leBook);
			CommonUtils.addToQuerySpecialCase("FDH.LE_BOOK  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(yearMonth)){
			params.add(yearMonth);
			CommonUtils.addToQuerySpecialCase("FDH.YEAR_MONTH = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(customerId)){
			params.add(customerId.toUpperCase());
			CommonUtils.addToQuerySpecialCase("UPPER(FDH.CUSTOMER_ID)  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(product)){
			params.add(product.toUpperCase());
			CommonUtils.addToQuerySpecialCase("UPPER(FDM.PRODUCT)  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(divisionalHead)){
			params.add(divisionalHead.toUpperCase());
			CommonUtils.addToQuerySpecialCase("UPPER(AO.AO_ATTRIBUTE_2)  = ?", strBufApprove);
		}
		if (ValidationUtil.isValid(accountOfficer)){
			params.add(accountOfficer);
			CommonUtils.addToQuerySpecialCase("AO.STAFF_ID  = ?", strBufApprove);
		}
		strBufApprove.append(" GROUP BY FDH.CUSTOMER_ID, FDH.CONTRACT_ID, AD.ACCOUNT_NAME, FDM.PRODUCT, PC.PRODUCT_SHORT_DESC, FDH.CURRENCY");

		args = new Object[params.size()];
		
		for(int Ctr=0; Ctr < params.size(); Ctr++)
			args[Ctr] = (Object) params.elementAt(Ctr);		

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
				relationshipPortfolioVb.setAccountName(rs.getString("ACCOUNT_NAME"));
				relationshipPortfolioVb.setProductDesc(rs.getString("PRODUCT_SHORT_DESC"));
				relationshipPortfolioVb.setCurrency(rs.getString("CURRENCY"));
				relationshipPortfolioVb.setEop(rs.getString("EOP"));
				relationshipPortfolioVb.setPnl(rs.getString("PNL_BALANCE"));
				return relationshipPortfolioVb;
			}
		};
		return getJdbcTemplate().query(strBufApprove.toString(), args, mapper);
	}
	public List<RelationshipPortfolioVb> getOpportunityDetails(String country, String leBook, 
			String yearMonth, String customerName, String product){
		Object[] args = new Object[4];
		String query="SELECT DP.CUSTOMER_NAME, PC.PRODUCT_SHORT_DESC,  Format(DP.DEAL_DATE,'DD-Mon-RRRR') DEAL_DATE, RTRIM(LTRIM(format(DP.AVG_BALANCE,'N2'))) AVG_BALANCE, RTRIM(LTRIM(format(DP.PROFIT_LOSS_BALANCE,'N2'))) PROFIT_LOSS_BALANCE, DP.PROBABILITY " +
		"FROM DEALS_PIPELINE DP, PRODUCT_CODES PC WHERE PC.PRODUCT = DP.PRODUCT AND DP.COUNTRY = ? AND DP.LE_BOOK = ? AND DP.CUSTOMER_NAME LIKE ? " +
		"AND Format(DP.DEAL_DATE,'RRRRMM') = ? ORDER BY AVG_BALANCE, DP.DEAL_DATE, DP.PRODUCT ";
		args[0] = country;
		args[1] = leBook;
		args[2] = "%"+customerName+"%";
		args[3] = yearMonth;
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
				relationshipPortfolioVb.setCustomerName(rs.getString("CUSTOMER_NAME"));
				relationshipPortfolioVb.setProductDesc(rs.getString("PRODUCT_SHORT_DESC"));
				relationshipPortfolioVb.setCurrency(rs.getString("AVG_BALANCE"));
				relationshipPortfolioVb.setEop(rs.getString("PROBABILITY"));
				relationshipPortfolioVb.setPnl(rs.getString("PROFIT_LOSS_BALANCE"));
				relationshipPortfolioVb.setDealDate(rs.getString("DEAL_DATE"));
				return relationshipPortfolioVb;
			}
		};
		return getJdbcTemplate().query(query, args, mapper);
	}	
	public PromptTreeVb callProcToPopulateData(String country, String leBook, String yearMonth, String customerId) {
		setServiceDefaults();
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			String sessionId = String.valueOf("SC"+intCurrentUserId);

			con = getConnection();
			cs = con.prepareCall("{call PR_INTERACTIVE_RM_PFO_DB(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, intCurrentUserId+"");
	        cs.setString(2, sessionId);
	        cs.setString(3, "9999999");//Report Id
	        cs.setString(4, "1");// Scalling Factor
	        cs.setString(5, country);// Coun, le_book, yearmonth, customer id, 
        	cs.setString(6, leBook);
	        cs.setString(7,  yearMonth);
	        cs.setString(8,  customerId);
	        cs.setString(9,  "");
	        cs.setString(10,  "");
	        cs.setString(11,  "");
	        cs.setString(12,  "");
	        cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			promptTreeVb.setReportId("9999999");
			promptTreeVb.setSessionId(sessionId);
            promptTreeVb.setStatus(cs.getString(13));
            promptTreeVb.setErrorMessage(cs.getString(14));
		    rs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb;
	}
	public PromptTreeVb callProcToPopulateProductsData(String country, String leBook, String yearMonth, String customerId, String productLevel3) {
		setServiceDefaults();
		strCurrentOperation = "Query";
		strErrorDesc = "";
		Connection con = null;
		CallableStatement cs =  null;
		PromptTreeVb promptTreeVb = new PromptTreeVb();
		try{
			String sessionId = String.valueOf("SC"+intCurrentUserId);

			con = getConnection();
			cs = con.prepareCall("{call PR_INTERACTIVE_RM_PFO_DB_3(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)}");
	        cs.setString(1, intCurrentUserId+"");
	        cs.setString(2, sessionId);
	        cs.setString(3, "RMPFOPROD");//Report Id
	        cs.setString(4, "1");// Scalling Factor
	        cs.setString(5, country);// Coun, le_book, yearmonth, customer id, 
        	cs.setString(6, leBook);
	        cs.setString(7,  yearMonth);
	        cs.setString(8,  customerId);
	        cs.setString(9,  productLevel3);
	        cs.setString(10,  "");
	        cs.setString(11,  "");
	        cs.setString(12,  "");
	        cs.registerOutParameter(13, java.sql.Types.VARCHAR); //Status 
	        /*P_Status = -1, if there is an error; P_ErrorMsg will contain the error string
				p_Status =  0, if procedure executes successfully. P_ErrorMsg will contain nothing in this case
				p_Status =  1, Procedure has fetched NO records for the given query criteria. P_ErrorMsg will contain nothing.*/
	        cs.registerOutParameter(14, java.sql.Types.VARCHAR); //Error Message
			ResultSet rs = cs.executeQuery();
			promptTreeVb.setReportId("RMPFOPROD");
			promptTreeVb.setSessionId(sessionId);
            promptTreeVb.setStatus(cs.getString(13));
            promptTreeVb.setErrorMessage(cs.getString(14));
		    rs.close();
		    if("-1".equalsIgnoreCase(promptTreeVb.getStatus())){
		    	strErrorDesc = promptTreeVb.getErrorMessage();
				throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		    }
		}catch(Exception ex){
			ex.printStackTrace();
			strErrorDesc = ex.getMessage().trim();
			throw buildRuntimeCustomException(getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION));
		}finally{
			JdbcUtils.closeStatement(cs);
			DataSourceUtils.releaseConnection(con, getDataSource());
		}
		return promptTreeVb;
	}	
	
	
}
