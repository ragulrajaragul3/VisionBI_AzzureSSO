package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import com.vision.vb.ReportStgVb;

public class CEODashboard3Dao extends ReportWriterDao {
	public List<ReportStgVb> getTableOneData(String businessDay){
		String query=" Select  "+
		" TRANSACTION_CHANNEL, Sum(CURR_Cust_Count) CURR_CUST_COUNT ,sum(CURR_Trans_Count) CURR_TRANS_COUNT, "+
		" Format(Round((Case when Sum(Prev_Cust_Count) = 0 then 0 else ((Sum(CURR_Cust_Count) - Sum(Prev_Cust_Count))/Sum(Prev_Cust_Count))*100 end),2),'9,990.00') CUST_Growth, " +
		" Format(Round((Case when Sum(Prev_Trans_Count) = 0 then 0 else ((Sum(CURR_Trans_Count) - Sum(Prev_Trans_Count))/Sum(Prev_Trans_Count))*100 end),2),'9,990.00') TRAN_Growth "+
		" From "+
		" ( "+
		" select   "+
		"  TRANSACTION_CHANNEL,  "+
		"  sum(TRANS_COUNT_CR + TRANS_COUNT_DR) CURR_Trans_Count, "+
		"  0 Prev_Trans_Count, "+
	    "  count(distinct Customer_id) CURR_Cust_Count, "+
	    "  0 Prev_Cust_Count "+
		" from  "+
		"     fin_dly_trans_Count T1, "+
		"     (Select TO_DATE('"+businessDay+"','DD-MON-RRRR') business_date from DUAL) T2 "+
		" where  "+
		"     Country = 'KE' "+
		" and le_book = '01' "+
		" and TRANSACTION_CHANNEL != 'SYSTEM' "+
		" and T1.business_date = T2.business_date "+
		" Group by "+
		"     TRANSACTION_CHANNEL "+
		" UNION "+
		" select   "+
		"  TRANSACTION_CHANNEL,  "+
		"  0 CURR_Trans_Count, "+
		"  sum(TRANS_COUNT_CR + TRANS_COUNT_DR) Prev_Trans_Count, "+
		"  0 CURR_Cust_Count, "+
	    "  count(distinct Customer_id) Prev_Cust_Count "+
		" from  "+
		"     fin_dly_trans_Count T1, "+
		"     (Select Last_day(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'), -1)) business_date from DUAL) T2 "+
		" where  "+
		"     Country = 'KE' "+
		" and le_book = '01' "+
		" and TRANSACTION_CHANNEL != 'SYSTEM' "+
		" and T1.business_date = T2.business_date "+
		" Group by "+
		"     TRANSACTION_CHANNEL     "+
		" UNION "+
		" Select ALPHA_SUB_TAB TRANSACTION_CHANNEL, 0 Curr_Trans_Count, 0 Prev_Trans_Count, 0 CURR_Cust_Count,0 Prev_Cust_Count " +
		" from alpha_sub_tab where alpha_tab = 251 and ALPHA_SUB_TAB not in ('SYSTEM','NA','NRD') "+
		" ) "+
		" Group by "+
		"     TRANSACTION_CHANNEL "+
		" order by 1 ";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("TRANSACTION_CHANNEL"));
				reportStgVb.setDataColumn1(rs.getString("CUST_Growth"));
				reportStgVb.setDataColumn2(rs.getString("TRAN_Growth"));
				reportStgVb.setDataColumn3(rs.getString("CURR_CUST_COUNT"));
				reportStgVb.setDataColumn4(rs.getString("CURR_Trans_Count"));
				
				return reportStgVb;
			}
		};
		try{
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
	public List<ReportStgVb> getTableFourData(String businessDay){
		String query=" Select "+
		" sum(acc_count) Accounts, "+
		" Format(sum(Balance), '9,999,999,999,990.90') Balance "+
		" From "+
		"  ( "+
		"  Select  "+
		"       Count(1) acc_count, "+
		"       0 Balance "+
		"  From  "+
		"       Accounts_dly A "+
		"  where "+
		"    exists (select 1 from customers_dly B where a.country = b.country and a.le_book = b.le_book  "+
		"               and a.customer_id = b.customer_id and b.CUSTOMER_ATTRIBUTE_3 = 'DIASP') "+
		"    and account_open_date <= To_date('"+businessDay+"','DD-MON-RRRR')     "+
		" UNION "+
		"  Select  "+
		"      0 acc_count, "+
		"      Round(sum(t2.balance_"+businessDay.substring(0, 2)+" * t4.rate_"+businessDay.substring(0, 2)+"),2) Balance "+
		"  from "+
		"      fin_dly_headers t1, "+
		"      fin_dly_balances t2, "+
		"      Currency_Rates_Daily t4, "+
		"      (select * from customers_dly where CUSTOMER_ATTRIBUTE_3 = 'DIASP') T5, "+
		"      (select * from Accounts_dly where account_open_date <= To_date('"+businessDay+"','DD-MON-RRRR')) T6 "+
		"  where "+
		"          t1.country = t2.country "+
		"      and t1.le_book = t2.le_book "+
		"      and t1.year_month = t2.year_month "+
		"      and t1.sequence_fd= t2.sequence_fd "+
		"      AND T1.COUNTRY = 'KE' "+
		"      AND T1.LE_BOOK = '01' "+
		"      AND T1.YEAR_MONTH = 201406 "+
		"      AND T1.RECORD_Type != 9999 "+
		"      AND T2.BAL_TYPE = 51 "+
		"      AND T1.COUNTRY = T4.COUNTRY "+
		"      AND T1.LE_BOOK = T4.LE_BOOK "+
		"      AND T1.YEAR_MONTH= T4.YEAR_MONTH "+
		"      AND T1.CURRENCY = T4.CURRENCY "+
		"      And t1.country = t5.country "+
		"      and t1.le_book = t5.le_book "+
		"      and t1.customer_id = t5.customer_id "+
		"      And t1.country = t6.country(+) "+
		"      and t1.le_book = t6.le_book(+) "+
		"      and (CASE WHEN T1.CONTRACT_ID = '0' THEN T1.OFFICE_ACCOUNT ELSE T1.CONTRACT_ID END) = t6.account_no(+) "+
		"    ) ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setDataColumn1(rs.getString("Accounts"));
				reportStgVb.setDataColumn2(rs.getString("Balance"));
				return reportStgVb;
			}
		};
		try{
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
	public List<ReportStgVb> getTableThreeData(String businessDay){
		String query="select 'Actual' item,  "+
			"          Format(SUM(CASE WHEN  TRANSACTION_CHANNEL = 'ATM' THEN T1.Growth ELSE 0 END),'990.00') ATM,  "+
			"          Format(SUM(CASE WHEN  TRANSACTION_CHANNEL = 'CIB' THEN T1.Growth ELSE 0 END),'990.00') CIB,  "+
			"          Format(SUM(CASE WHEN  TRANSACTION_CHANNEL = 'MBL' THEN T1.Growth ELSE 0 END),'990.00') MBL,  "+
			"          Format(SUM(CASE WHEN  TRANSACTION_CHANNEL = 'RIB' THEN T1.Growth ELSE 0 END),'990.00') RIB FROM (   "+
			" Select "+
			" TRANSACTION_CHANNEL, "+
			" Sum(CURR_Income) CURR_Income, "+
			" Sum(Prev_Income) Prev_Income, "+
			" Round((Case when (Sum(Prev_Income) = 0 and Sum(Curr_Income) = 0) then 0  "+
			"             when (Sum(Curr_Income) != 0 and Sum(Prev_Income) = 0) then ((Sum(CURR_Income) - Sum(Prev_Income))/Sum(Curr_Income))*100   "+
			"             when (Sum(Prev_Income) != 0 and Sum(Curr_Income) = 0) then ((Sum(CURR_Income) - Sum(Prev_Income))/Sum(Prev_Income))*100 "+
			"             when (Sum(Prev_Income) != 0 and Sum(Curr_Income) != 0) then ((Sum(CURR_Income) - Sum(Prev_Income))/Sum(Prev_Income))*100  end),2) Growth "+
			" From "+
			" ( "+
			" select  "+
			"     Case when vision_gl = '47010' then 'ATM' "+
			"          when vision_gl = '49025' then 'MBL' "+
			"          when vision_gl = '49026' and office_account = '999490260000104' then 'RIB' "+
			"          when vision_gl = '49026' and office_account = '999490260000105' then 'CIB' End TRANSACTION_CHANNEL,  "+
			"     sum(TRANS_VOLUME_DR+TRANS_VOLUME_CR) CURR_Income, "+
			"     0 Prev_Income "+
			" from  "+
			"     fin_dly_trans_Count T1, "+
			"     (Select TO_DATE('"+businessDay+"','DD-MON-RRRR') business_date from DUAL) T2 "+
			" where "+
			"     Country = 'KE' "+
			" and le_book = '01' "+
			" and vision_gl in ('47010','49025','49026') "+
			" and T1.business_date = T2.business_date "+
			" Group by "+
			"     Case when vision_gl = '47010' then 'ATM' "+
			"          when vision_gl = '49025' then 'MBL' "+
			"          when vision_gl = '49026' and office_account = '999490260000104' then 'RIB' "+
			"          when vision_gl = '49026' and office_account = '999490260000105' then 'CIB' End "+
			" UNION "+
			" select /*+ (fin_dly_trans_Count TRANSACTION_CHANNEL_IDX) */   "+
			"     Case when vision_gl = '47010' then 'ATM' "+
			"          when vision_gl = '49025' then 'MBL' "+
			"          when vision_gl = '49026' and office_account = '999490260000104' then 'RIB' "+
			"          when vision_gl = '49026' and office_account = '999490260000105' then 'CIB' End TRANSACTION_CHANNEL,  "+
			"     0 CURR_Income, "+
			"     sum(TRANS_VOLUME_DR+TRANS_VOLUME_CR) Prev_Income "+
			" from  "+
			"     fin_dly_trans_Count T1, "+
			"     (Select Last_day(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'), -1)) business_date from DUAL) T2 "+
			" where "+
			"     Country = 'KE' "+
			" and le_book = '01' "+
			" and vision_gl in ('47010','49025','49026') "+
			" and T1.business_date = T2.business_date "+
			" Group by "+
			"     Case when vision_gl = '47010' then 'ATM' "+
			"          when vision_gl = '49025' then 'MBL' "+
			"          when vision_gl = '49026' and office_account = '999490260000104' then 'RIB' "+
			"          when vision_gl = '49026' and office_account = '999490260000105' then 'CIB' End "+
			" UNION "+
			" Select ALPHA_SUB_TAB TRANSACTION_CHANNEL, 0 Curr_Income, 0 Prev_Income from alpha_sub_tab where alpha_tab = 251  "+
			" and ALPHA_SUB_TAB != 'SYSTEM' "+
			" ) "+
			" Group by "+
			"     TRANSACTION_CHANNEL     "+
			" order by 1) T1 ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("item"));
				reportStgVb.setDataColumn1(rs.getString("ATM"));
				reportStgVb.setDataColumn2(rs.getString("CIB"));
				reportStgVb.setDataColumn3(rs.getString("MBL"));
				reportStgVb.setDataColumn4(rs.getString("RIB"));
				return reportStgVb;
			}
		};
		try{
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
}
