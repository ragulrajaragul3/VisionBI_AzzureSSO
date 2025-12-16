package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import com.vision.util.ValidationUtil;
import com.vision.vb.ReportStgVb;

public class CEODashboard2Dao extends ReportWriterDao {
	public List<ReportStgVb> getTableTwoData(String businessDay, String dataSource){
		String query="  select sbu, CASE WHEN Asset_Current_Day=0 THEN '-' ELSE Format(Asset_Current_Day/1000000,'999,999,990.90') END Asset_Current_Day, "+ 
			" CASE WHEN Asset_Prev_Day=0 THEN '-' ELSE Format(Asset_Prev_Day/1000000,'999,999,990.90') END Asset_Prev_Day, "+
			" CASE WHEN Asset_Prev_Day=0 then '-' ELSE Format(((abs(Asset_Current_Day) - abs(Asset_Prev_Day))/case when Asset_Prev_Day = 0 then 1 else abs(Asset_Prev_Day) end) *100,'9,990.90') end Asset_Growth_Perct, "+
			" CASE WHEN Liability_Current_Day=0 THEN '-' ELSE Format(Liability_Current_Day/1000000,'999,999,990.90') END Liability_Current_Day, "+
			" CASE WHEN Liability_Prev_Day=0 THEN '-' ELSE Format(Liability_Prev_Day/1000000,'999,999,990.90') END Liability_Prev_Day, "+
			" CASE WHEN Liability_Prev_Day=0 then '-' else Format(((abs(Liability_Current_Day) - abs(Liability_Prev_Day))/case when Liability_Prev_Day = 0 then 1 else abs(Liability_Prev_Day) end)*100,'9,990.90') end Liability_Growth_Perct "+ 
			" from  (Select T1.Vision_SBU, T3.Alpha_subtab_Description SBU, SUM(case when T1.Period = t2.end_date and T1.Asset_Liability='Asset' then Amount else 0 end) Asset_Current_Day,  "+
		   " SUM(case when T1.Period = t2.start_date and T1.Asset_Liability='Asset' then Amount else 0 end) Asset_Prev_Day,  "+
			" SUM(case when T1.Period = t2.end_date and T1.Asset_Liability='Liability' then Amount else 0 end) Liability_Current_Day, "+ 
			" SUM(case when T1.Period = t2.start_date and T1.Asset_Liability='Liability' then Amount else 0 end) Liability_Prev_Day From  "+ 
			" Cog_Fin_Dly_BS T1, "+ 
			" (select Format(trunc(TO_DATE('"+businessDay+"','DD/MM/RRRR'),'month')-1,'YYYYMMDD') start_date,Format(TO_DATE('"+businessDay+"','DD/MM/RRRR') ,'YYYYMMDD') end_date  from DUAL) t2, "+
			" (select * from alpha_sub_tab where alpha_tab=3 and alpha_sub_tab<>'NA') t3,  "+
			" (Select * from frl_lines where source_type =0 and frl_type in (10,20)) t4  Where T1.LE_BOOK = '10100-KE-01'  "+ 
			" And T1.Period in (start_date, end_date)  "+
			" And T1.Vision_SBU = T3.alpha_Sub_tab and T1.frl_line = T4.frl_line  "+ 
			" group by T1.Vision_SBU, T3.Alpha_subtab_Description)  ";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("SBU"));
				reportStgVb.setDataColumn1(rs.getString("Asset_Current_Day"));
				if(ValidationUtil.isValid(rs.getString("Asset_Growth_Perct")))
					reportStgVb.setDataColumn2(rs.getString("Asset_Growth_Perct"));
				else
					reportStgVb.setDataColumn2("-");
				reportStgVb.setDataColumn3(rs.getString("Liability_Current_Day"));
				if(ValidationUtil.isValid(rs.getString("Liability_Growth_Perct")))
					reportStgVb.setDataColumn4(rs.getString("Liability_Growth_Perct"));
				else
					reportStgVb.setDataColumn4("-");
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
	public List<ReportStgVb> getTableFourData(String businessDay, String dataSource){
		String query=" Select  "+
		"        CASE  "+
		" When t1.TRAN_CCY = 'LCY' Then 1 "+
		" When t1.TRAN_CCY = 'USD' Then 2 "+
		" When t1.TRAN_CCY = 'GBP' Then 3 "+
		" When t1.TRAN_CCY = 'EUR' Then 4 "+
		"       END category,  "+
		"       CASE  "+
		"When t1.TRAN_CCY = 'LCY' Then 'Kenyan Shilling (KES)' "+
		"When t1.TRAN_CCY = 'USD' Then 'US Dollar (USD)'  "+
		"When t1.TRAN_CCY = 'GBP' Then 'Pound Sterling (GBP)' "+
		"When t1.TRAN_CCY = 'EUR' Then 'Euro (EUR)'    "+
		"        END Description,  "+
		"       Format(abs(SUM(Case When T5.frl_line = 'F2999999' Then Amount Else 0 End))/1000000,'999,999,990.00') Actual_Deposit_Amt, "+
		"       Format(abs(SUM(Case When T5.frl_line = 'F1599999' Then Amount Else 0 End))/1000000,'999,999,990.00') Actual_Loan_Amt, "+
		"       Format(abs(SUM(Case When T5.frl_line = 'F1599999' Then Amount Else 0 End)/SUM(Case When T5.frl_line = 'F2999999' Then Amount Else 0 End)),'990.00') Actual_Growth_perct  "+
		" From  "+
		"       Cog_Fin_Dly_BS T1,  "+
		"        (select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from dual) t2, "+
		"       (Select * from FRL_Expanded Where  FRL_Line in ('F2999999','F1599999') and bal_type=1) T5  "+
		" Where  "+
		"       T1.Frl_Line = T5.Source_Frl_Line  "+
		"       And T5.SOURCE_BAL_TYPE = 1  "+
		"       AND T1.LE_BOOK = '10100-KE-01'  "+
		"       AND T1.Period = end_date "+
		"       and T1.tran_ccy in ('LCY','USD','GBP','EUR') "+
		"       group by CASE  "+
		" When t1.TRAN_CCY = 'LCY' Then 1 "+
		" When t1.TRAN_CCY = 'USD' Then 2 "+
		" When t1.TRAN_CCY = 'GBP' Then 3 "+
		" When t1.TRAN_CCY = 'EUR' Then 4 "+
		"       END,   "+
		"       CASE  "+
		" When t1.TRAN_CCY = 'LCY' Then 'Kenyan Shilling (KES)' "+
		" When t1.TRAN_CCY = 'USD' Then 'US Dollar (USD)'  "+
		" When t1.TRAN_CCY = 'GBP' Then 'Pound Sterling (GBP)' "+
		" When t1.TRAN_CCY = 'EUR' Then 'Euro (EUR)'    "+
		"        END  "+
		"     order by 1    ";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Description"));
				reportStgVb.setDataColumn1(rs.getString("Actual_Growth_perct"));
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
	
	public List<ReportStgVb> getTableOneData(String businessDay, String dataSource){
		String query=" Select FRL_Category Category,  "+
		"FRL_Description Description,"+
		"case when sum(Budget_Current_day) =0 then '-' else Format( sum(Budget_Current_day),'999,999,990.00') end  Budget_Current_Day, "+
		"case when sum(Budget_Prev_day) =0 then '-' else Format(sum(Budget_Prev_day),'999,999,990.00') end Budget_Prev_day, "+
		"case when sum(Budget_Growth_perct)=0 then '-' else Format(sum(Budget_Growth_perct),'990.00') end  Budget_Growth_perct, "+
		"Format(sum(Actual_Current_day),'999,999,990.00') Actual_Current_day, "+
		"Format(sum(Actual_Prev_day),'999,999,990.00') Actual_Prev_day, "+
		"Format(sum(Actual_Growth_perct),'990.00') Actual_Growth_perct "+
		" from "+
		" ("+
		" Select  "+
		"FRL_Category, "+
		"FRL_Description, "+
		"0 Budget_Current_day, "+
		"0 Budget_Prev_day, "+
		"0 Budget_Growth_perct, "+
		"Balance_LCY1/1000000 Actual_Current_Day,   "+
		"Balance_LCY0/1000000 Actual_Prev_Day, "+
		"(Balance_LCY1 - Balance_LCY0)/Balance_LCY0 * 100 Actual_Growth_perct"+
		" From "+
		" ( "+
		" Select "+
		" CASE  "+
		" When T5.FRL_Line = 'F2110999' Then 1 "+
		" When T5.FRL_Line in ('F2110199','F2110299') Then 2 "+
		" When T5.FRL_Line = 'F2119999' Then 3 "+
		" END FRL_CATEGORY, "+
		" CASE    "+
		" When T5.FRL_Line = 'F2110999' Then 'High Cost Deposits'  "+
		" When T5.FRL_Line in ('F2110199','F2110299') Then 'Low Cost Deposits' "+
		" When T5.FRL_Line = 'F2119999' Then 'Customer Deposits'    "+
		" END FRL_DESCRIPTION,  "+
		" SUM(Case When Period = t2.start_date Then Amount Else 0 End) Balance_Lcy0, "+
		" SUM(Case When Period = t2.end_date Then Amount Else 0 End) Balance_Lcy1 "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select Format(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'month')-1,'YYYYMMDD') start_date, "+
		"  				Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'YYYYMMDD') end_date, "+
		"  Format(trunc(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'),-1),'month'),'YYYYMMDD') prev_start_date,  "+
		" Format(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'month')-1,'YYYYMMDD') prev_end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line in ('F2119999','F2110999','F2110199','F2110299') and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period in (start_date,end_date)    "+
		" GROUP BY "+
		"  CASE  "+
		" When T5.FRL_Line = 'F2110999' Then 1 "+
		" When T5.FRL_Line in ('F2110199','F2110299') Then 2 "+
		" When T5.FRL_Line = 'F2119999' Then 3 "+
		" END , "+
		" CASE    "+
		" When T5.FRL_Line = 'F2110999' Then 'High Cost Deposits'  "+
		" When T5.FRL_Line in ('F2110199','F2110299') Then 'Low Cost Deposits' "+
		" When T5.FRL_Line = 'F2119999' Then 'Customer Deposits'    "+
		"  END)  "+
		" union "+
		"  Select "+
		" 4 FRL_CATEGORY, "+
		" 'High Cost : Low Cost Deposits' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line = 'F2110999'  Then Amount Else 0 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line in ('F2110199','F2110299')  Then Amount Else 0 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line = 'F2110999' Then Amount Else 0 End) / "+
		"   SUM(Case When T5.frl_line in ('F2110199','F2110299')  Then Amount Else 0 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'YYYYMMDD') end_date from DUAL ) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line in ('F2110999','F2110199','F2110299') and bal_type=1) T5  "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period = end_date "+
		" Union "+
		" Select "+
		" 5 FRL_CATEGORY, "+
		" 'Mix of Term & Call Deposits' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line in ('F2110070','F2110080') Then Amount Else 0 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line in ('F2110310','F2110320')  Then Amount Else 0 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line in ('F2110070','F2110080') Then Amount Else 0 End) / "+
		" SUM(Case When T5.frl_line in ('F2110310','F2110320')  Then Amount Else 0 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line in ('F2110070','F2110080','F2110310','F2110320') and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period = end_date    "+
		" union    "+
		"  Select "+
		" 6 FRL_CATEGORY, "+
		" 'LCY : FCY Customer Deposits' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY = 'LCY' Then Amount Else 0 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 0 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY = 'LCY' Then Amount Else 0 End) / "+
		" SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 0 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line ='F2119999' and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period = end_date"+
		" Union "+
		" Select "+
		" 7 FRL_CATEGORY, "+
		" 'LCY : FCY Customer Loans' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY = 'LCY' Then Amount Else 0 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 0 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY = 'LCY' Then Amount Else 0 End) / "+
		" SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 0 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line ='F1500999' and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period = end_date  "+
		" union "+
		" Select  "+
		"category, "+
		"Description, "+
		"Budget_Current_Day/1000000 Budget_Current_day,  "+
		"Budget_Prev_Day/1000000 Budget_Prev_day,  "+
		"(Budget_Prev_Day - Budget_Current_Day)/Budget_Current_Day * 100 Budget_Growth_perct, "+
		"0 Actual_Current_day, "+
		"0 Actual_Prev_day, "+
		"0 Actual_Growth_perct "+
		" From "+
		" (Select   "+
		" CASE  "+
		" When T3.MGT_Line = 'G012020' Then 1 "+
		" When T3.MGT_Line = 'G012010' Then 2 "+
		" END CATEGORY,   "+
		"CASE    "+
		" When T3.MGT_Line = 'G012020' Then 'High Cost Deposits'  "+
		" When T3.MGT_Line = 'G012010' Then 'Low Cost Deposits'    "+
		" END DESCRIPTION,"+
		" Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		" Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period,Format(Add_Months(To_Date(Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period  "+
		"from DUAL) T2 , "+
		"(Select * from Mgt_Expanded Where Mgt_Line in ('G012020','G012010') and Bal_Type = 1)  t3 "+
		" Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period in  (start_period, end_period )  "+
		" group by  "+
		" CASE  "+
		" When T3.MGT_Line = 'G012020' Then 1 "+
		" When T3.MGT_Line = 'G012010' Then 2 "+
		" END ,   "+
		"CASE    "+
		" When T3.MGT_Line = 'G012020' Then 'High Cost Deposits'  "+
		" When T3.MGT_Line = 'G012010' Then 'Low Cost Deposits'    "+
		" END  "+
		" )  "+
		" union "+
		" Select  "+
		"3 CATEGORY, "+
		"'Customer Deposits' DESCRIPTION, "+
		" Budget_Current_Day/1000000 Budget_Current_day,  "+
		" Budget_Prev_Day/1000000 Budget_Prev_day,  "+
		" (Budget_Prev_Day - Budget_Current_Day)/Budget_Current_Day * 100 Budget_Growth_perct, "+
		" 0 Actual_Current_day, "+
		" 0 Actual_Prev_day, "+
		" 0 Actual_Growth_perct "+
		" From "+
		" (Select"+
		" Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		" Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period,Format(Add_Months(To_Date(Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period  "+
		" from DUAL) T2 , "+
		" (Select * from MGT_Expanded Where Mgt_Line in ('G012020','G012010') and Bal_Type = 1)  t3 "+
		" Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period in (start_period, end_period )  "+
		" ) "+
		" union "+
		" Select  "+
		" 4 CATEGORY, "+
		" 'High Cost : Low Cost Deposits' DESCRIPTION, "+
		" Budget_Current_Day/1000000 Budget_Current_day,  "+
		" Budget_Prev_Day/1000000 Budget_Prev_day,   "+
		" (Budget_Current_Day/case when Budget_Prev_Day =0 then Budget_Current_Day else Budget_Prev_Day end) Budget_Growth_perct,  "+
		" 0 Actual_Current_day, "+
		" 0 Actual_Prev_day, "+
		" 0 Actual_Growth_perct "+
		" From "+
		" (Select "+
		" Sum(Case When t3.mgt_line = 'G012020' Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		" Sum(Case When  t3.mgt_line = 'G012010' Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM')|| '01' End_Period   from DUAL) T2 , "+
		"(Select * from MGT_Expanded Where Mgt_Line in ('G012020','G012010') and Bal_Type = 1)  t3 "+
		" Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		" AND T1.Period = end_period "+
		" )"+
		"   Union "+
		"   Select "+
		" 5 FRL_CATEGORY, "+
		" 'Mix of Term & Call Deposits' FRL_DESCRIPTION,   "+
		" Budget_Current_Day/1000000 Budget_Current_day,  "+
		" Budget_Prev_Day/1000000 Budget_Prev_day,   "+
		"(Budget_Current_Day/case when Budget_Prev_Day =0 then Budget_Current_Day else Budget_Prev_Day end)*100 Budget_Growth_perct,  "+
		" 0 Actual_Current_day, "+
		" 0 Actual_Prev_day, "+
		" 0 Actual_Growth_perct "+
		"   From "+
		"    (Select"+
		"  Sum(Case When t3.Mrl_Line in ('M213070','M213080') Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		"  Sum(Case When t3.Mrl_Line in ('M213100','M213110') Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		"    From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period   from DUAL) T2 , "+
		" (Select * from Mrl_Expanded Where Mrl_Line in ('M213070','M213080','M213100','M213110') and Bal_Type = 1)  t3 "+
		"   Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-KE-01' "+
		") "+
		"    ) "+
		"    group by  "+
		"    FRL_Category , "+
		"FRL_Description"+
		"    order by 1 ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Description"));
				if(ValidationUtil.isValid(rs.getString("Budget_Growth_perct")))
					reportStgVb.setDataColumn1(rs.getString("Budget_Growth_perct"));
				else
					reportStgVb.setDataColumn1("-");
				if(ValidationUtil.isValid(rs.getString("Actual_Growth_perct")))
					reportStgVb.setDataColumn2(rs.getString("Actual_Growth_perct"));
				else
					reportStgVb.setDataColumn2("-");
				return reportStgVb;
			}
		};
		try{
			System.out.println(query);
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
	public List<ReportStgVb> getTableThreeData(String businessDay, String dataSource){
		String query=" Select   "+
		"     FRL_Category Category, "+
		"     FRL_Description Description,  "+
		"    case when '"+dataSource+"' = 'K' then '-' else Format(sum(Budget_Current_day),'999,999,990.90') end Budget_Current_Day, "+
		"     Format(sum(Budget_Prev_day),'999,999,990.90') Budget_Prev_day, "+
		"     Format(sum(Budget_Growth_perct),'990.90')  Budget_Growth_perct, "+
		"     Format(sum(Actual_Current_day),'999,999,990.90') Actual_Current_day, "+
		"     Format(sum(Actual_Prev_day),'999,999,990.90') Actual_Prev_day, "+
		"     Format(sum(Actual_Growth_perct),'990.90') Actual_Growth_perct "+
		" from  "+
		" ( "+
		" Select  "+
		"     FRL_Category, "+
		"     FRL_Description, "+
		"     0 Budget_Current_day, "+
		"     0 Budget_Prev_day, "+
		"     0 Budget_Growth_perct, "+
		"     Actual_Current_Day/1000000  Actual_Current_Day, "+
		"     Actual_Prev_Day/1000000  Actual_Prev_Day,  "+
		"     (Actual_Current_Day - Actual_Prev_Day)/Actual_Prev_Day * 100 Actual_Growth_perct  "+
		" From "+
		" ( "+
		" Select "+
		"        CASE When T1.Asset_Liability='Asset' Then 1    "+
		"         When T1.Asset_Liability<>'Asset' then 2 "+
		"         END FRL_CATEGORY, "+
		"         CASE When T1.Asset_Liability='Asset'  then 'Total Assets'   "+
		"              When T1.Asset_Liability<>'Asset' Then 'Total Liabilities' "+
		"         END FRL_DESCRIPTION, "+
		"       SUM(case when T1.Period = t2.end_date then Amount else 0 end) Actual_Current_Day, "+
		"       SUM(case when T1.Period = t2.start_date then Amount else 0 end) Actual_Prev_Day "+
		" From "+
		"        Cog_Fin_Dly_BS T1, "+
		"         (select Format(trunc(business_date,'month')-1,'YYYYMMDD') start_date,Format(business_date ,'YYYYMMDD') end_date    "+
		"          from vision_business_day where country='KE' and le_book='01') t2, "+
		"         (Select * from frl_lines where source_type =0  ) t4  "+
		" Where   "+
		"            T1.LE_BOOK = '10100-KE-01'   "+
		"        And T1.Period in (start_date, end_date) "+
		"        and T1.frl_line = T4.frl_line  "+
		"  Group by  "+
		"         CASE When T1.Asset_Liability='Asset' Then 1  "+
		"             When T1.Asset_Liability<>'Asset' then 2 "+
		"         END , "+
		"         CASE When T1.Asset_Liability='Asset'  then 'Total Assets'   "+
		"              When T1.Asset_Liability<>'Asset' Then 'Total Liabilities' "+
		"         END  "+
		" Union "+
		" Select "+
		"        4 FRL_CATEGORY, "+
		"        'Gross NPA' FRL_DESCRIPTION, "+
		"        SUM(Case When Period = t2.start_date Then Amount Else 0 End) Actual_Prev_Day, "+
		"        SUM(Case When Period = t2.end_date Then Amount Else 0 End) Actual_Current_Day "+
		" From "+
		"        Cog_Fin_Dly_BS T1, "+
		" 			 (select Format(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'month')-1,'YYYYMMDD') start_date,Format(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date, "+ 
		" 			 Format(trunc(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'),-1),'month'),'YYYYMMDD') prev_start_date, "+ 
		" 			 Format(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'month')-1,'YYYYMMDD') prev_end_date from DUAL) t2, "+ 
		" 			(Select * from FRL_Expanded Where  FRL_Line in ('F1500212','F1500222','F1500272','F1500282','F1500292','F1500302','F1500312','F1500322') and bal_type=1) T5   "+
		" Where   "+
		"        T1.Frl_Line = T5.Source_Frl_Line   "+
		"        And T5.SOURCE_BAL_TYPE = 1   "+
		"        AND T1.LE_BOOK = '10100-KE-01'   "+
		"        AND T1.Period in (start_date,end_date)  )   "+
		" union "+
		" Select  "+
		"     3 FRL_CATEGORY,   "+
		"     'Loans and Advances' FRL_DESCRIPTION,   "+
		"     0 Budget_Current_day, "+
		"     0 Budget_Prev_day, "+
		"     0 Budget_Growth_perct, "+
		"     Balance_LCY1/1000000  Actual_Current_Day,  "+
		"     Balance_LCY0/1000000 Actual_Prev_Day,  "+
		"     (Balance_LCY1 - Balance_LCY0)/Balance_LCY0 * 100 Actual_Growth_perct   "+
		" From "+
		" (Select   "+
		"        SUM(Case When Period = t2.start_date Then Amount Else 0 End) Balance_Lcy0,   "+
		"        SUM(Case When Period = t2.end_date Then Amount Else 0 End) Balance_Lcy1   "+
		" From   "+
		"        Cog_Fin_Dly_BS T1,   "+
		"        (select Format(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'month')-1,'YYYYMMDD') start_date,Format(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date, "+ 
		" 			 Format(trunc(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'),-1),'month'),'YYYYMMDD') prev_start_date, "+ 
		" 			 Format(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'month')-1,'YYYYMMDD') prev_end_date from DUAL) t2, "+ 
		"        (Select * from FRL_Expanded Where  FRL_Line in ('F1500999') and bal_type=1) T5   "+
		" Where   "+
		"        T1.Frl_Line = T5.Source_Frl_Line    "+
		"        And T5.SOURCE_BAL_TYPE = 1  "+
		"        AND T1.LE_BOOK = '10100-KE-01'   "+
		"        AND T1.Period in (t2.start_date,t2.end_date ) "+
		" ) "+
		" union "+
		" Select  "+
		"     1 CATEGORY,   "+
		"     'Total Assets' DESCRIPTION,   "+
		"     Budget_Current_Day/1000000 Budget_Current_Day,  "+
		"     Budget_Prev_Day/1000000 Budget_Prev_Day,  "+
		"     (Budget_Prev_Day - Budget_Current_Day)/Budget_Current_Day * 100 Budget_Growth_perct, "+
		"     0 Actual_Current_day, "+
		"     0 Actual_Prev_day, "+
		"     0 Actual_Growth_perct "+
		" From "+
		" (Select    "+
		"       Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		"       Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From   "+
		"        Cog_Fin_mgt_mis T1,   "+
		"        (Select Current_Year_Month || '01' End_Period,Format(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period  "+
		"       from V_Curr_Year_Month) T2 , "+
		"       (Select * from Mgt_Expanded Where Mgt_Line in ('G011999','G013149') and Bal_Type = 1)  t3  "+
		" Where   "+
		"         T1.MRL_Line = T3.Source_MRL_Line   "+
		"        And T1.data_source = '"+dataSource+"'  "+
		"        AND T1.LE_BOOK = '10100-KE-01'   "+
		"        AND T1.Period in  (start_period, end_period )  "+
		"        )  "+
		" union "+
		" Select  "+
		"     2 CATEGORY,   "+
		"     'Total Liabilities' DESCRIPTION,   "+
		"     Budget_Current_Day/1000000 Budget_Current_Day,  "+
		"     Budget_Prev_Day/1000000 Budget_Prev_Day,  "+
		"     (Budget_Prev_Day - Budget_Current_Day)/Budget_Current_Day * 100 Budget_Growth_perct, "+
		"     0 Actual_Current_day, "+
		"     0 Actual_Prev_day, "+
		"     0 Actual_Growth_perct "+
		" From "+
		" (Select    "+
		"       Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		"       Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From   "+
		"        Cog_Fin_mgt_mis T1,   "+
		"       (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period, Format(Add_Months(To_Date(Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period "+ 
		" 			       from dual) T2 , "+ 
		"       (Select * from Mgt_Expanded Where Mgt_Line in ('G012999','G013199') and Bal_Type = 1)  t3  "+
		" Where   "+
		"         T1.MRL_Line = T3.Source_MRL_Line   "+
		"        And T1.data_source = '"+dataSource+"'  "+
		"        AND T1.LE_BOOK = '10100-KE-01'   "+
		"        AND T1.Period in  (start_period, end_period )  "+
		"        )  "+
		" union "+
		" Select  "+
		"     3 CATEGORY,   "+
		"     'Loans and Advances' DESCRIPTION,   "+
		"     Budget_Current_Day/1000000 Budget_Current_Day,  "+
		"     Budget_Prev_Day/1000000 Budget_Prev_Day,  "+
		"     (Budget_Prev_Day - Budget_Current_Day)/Budget_Current_Day * 100 Budget_Growth_perct, "+
		"     0 Actual_Current_day, "+
		"     0 Actual_Prev_day, "+
		"     0 Actual_Growth_perct "+
		" From "+
		" (Select    "+
		"       Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		"       Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From   "+
		"        Cog_Fin_mgt_mis T1,   "+
		"       (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period, Format(Add_Months(To_Date(Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period "+ 
		" 			       from dual) T2 , "+ 
		"       (Select * from Mgt_Expanded Where Mgt_Line in ('G021030','G021060') and Bal_Type = 1)  t3  "+
		" Where   "+
		"         T1.MRL_Line = T3.Source_MRL_Line   "+
		"        And T1.data_source = '"+dataSource+"'  "+
		"        AND T1.LE_BOOK = '10100-KE-01'   "+
		"        AND T1.Period in  (start_period, end_period )  "+
		"        ) "+
		" union     "+
		" Select  "+
		"     4 CATEGORY,   "+
		"     'Gross NPA' DESCRIPTION,   "+
		"     Budget_Current_Day/1000000 Budget_Current_Day,  "+
		"     Budget_Prev_Day/1000000 Budget_Prev_Day,  "+
		"     (Budget_Prev_Day - Budget_Current_Day)/Budget_Current_Day * 100 Budget_Growth_perct, "+
		"     0 Actual_Current_day, "+
		"     0 Actual_Prev_day, "+
		"     0 Actual_Growth_perct "+
		" From "+
		" (Select    "+
		"       Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 0 End) Budget_Current_Day, "+
		"       Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 0 End) Budget_Prev_Day "+
		" From   "+
		"        Cog_Fin_mgt_mis T1,   "+
		"      (Select Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period, Format(Add_Months(To_Date(Format(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period "+ 
		" 		        from dual) T2 , "+ 
		"       (Select * from Mrl_Expanded Where Mrl_Line in ('M151030','M151040','M151070','M151080','M151110','M151120','M151150','M151160','M151190','M151200','M151230','M151240','M151290','M151300','M151320','M151350','M151360') and Bal_Type = 1)  t3  "+
		" Where   "+
		"         T1.MRL_Line = T3.Source_MRL_Line   "+
		"        And T1.data_source = '"+dataSource+"'  "+
		"        AND T1.LE_BOOK = '10100-KE-01'   "+
		"        AND T1.Period in  (start_period, end_period )  "+
		"        ) "+
		" )         "+
		" group by   "+
		"       FRL_Category, "+
		"       FRL_Description "+
		" order by 1 ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Description"));
				reportStgVb.setDataColumn1(rs.getString("Budget_Current_Day"));
				reportStgVb.setDataColumn2(rs.getString("Budget_Growth_perct"));
				reportStgVb.setDataColumn3(rs.getString("Actual_Current_day"));
				reportStgVb.setDataColumn4(rs.getString("Actual_Growth_perct"));
				return reportStgVb;
			}
		};
		try{
			System.out.println(query);
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
}
