package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;

import com.vision.vb.ReportStgVb;

public class CEODashboard1Dao extends ReportWriterDao {
	public List<ReportStgVb> getTableTwoData(String yearMonth, String dataSource){
		String query="select "+
		"     'PBT' Line_Description,"+
		"   case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,"+
		"    Actual_Current_Month Actual,"+
		"    case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00') end Budget_perct,"+
		"    case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00') end Actual_perct"+
		" from ("+
		" Select"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Budget_Current_Month,"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Budget_Prev_Month,    "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Actual_Current_Month,"+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Actual_Prev_Month"+
		" From    "+
		"    Cog_Fin_Mgt_MIS T1," +
		"    (Select * from Mgt_Expanded Where Mgt_Line ='G017999' and Bal_Type = 3) T2,"+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4,"+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from DUAL) T6,"+
		"    LE_Book T5"+
		" Where    "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"+
		"    And T1.MRL_Line = T2.Source_MRL_Line"+
		"    And T1.LE_Book = '10100-KE-01'"+
		"    And T1.Period in (T6.Start_Period,T4.End_period)" +
		"    And T1.Data_Source in ('A','"+dataSource+"'))"+
		" Union"+
		" select "+
		"    'Int Income' Line_Description,"+
		"    case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,"+
		"    Actual_Current_Month Actual,"+
		"    case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else  Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00') end Budget_perct,"+
		"    case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else  Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00') end Actual_perct"+
		" from ("+
		"  Select"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Budget_Current_Month,"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Budget_Prev_Month,    "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Actual_Current_Month,"+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Actual_Prev_Month"+
		" From    "+
		"    Cog_Fin_Mgt_MIS T1,"+
		"    (Select * from Mgt_Expanded Where Mgt_Line ='G201010' and Bal_Type = 3) T2,"+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4,"+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period "+
		"      from DUAL) T6,"+
		"    LE_Book T5"+
		" Where    "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"+
		"    And T1.MRL_Line = T2.Source_MRL_Line"+
		"    And T1.LE_Book = '10100-KE-01'"+
		"    And T1.Period in (T6.Start_Period,T4.End_period)" +
		"    And T1.Data_Source in ('A','"+dataSource+"'))"+
		" Union"+
		" select "+
		"     'Non Int Income' Line_Description,"+
		"    case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,"+
		"    Actual_Current_Month Actual,"+
		"    case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00') end  Budget_perct,"+
		"    case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00') end  Actual_perct"+
		" from ("+
		" Select"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Budget_Current_Month,"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Budget_Prev_Month,    "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Actual_Current_Month,"+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Actual_Prev_Month"+
		" From    "+
		"    Cog_Fin_Mgt_MIS T1,"+
		"    (Select * from Mgt_Expanded Where Mgt_Line in ('G201020','G201030','G201040','G201050','G201060')  and Bal_Type = 3) T2,"+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4,"+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period "+
		"      from DUAL) T6,"+
		"    LE_Book T5"+
		" Where    "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"+
		"    And T1.MRL_Line = T2.Source_MRL_Line"+
		"    And T1.LE_Book = '10100-KE-01'"+
		"    And T1.Period in (T6.Start_Period,T4.End_period)" +
		"	 And T1.Data_Source in ('A','"+dataSource+"'))"+
		" Union"+
		" select "+
		"     'Treasury Bond Income' Line_Description,"+
		"    case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,"+
		"    Actual_Current_Month Actual,"+
		"    case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00')  end Budget_perct,"+
		"    case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00')  end Actual_perct"+
		" from ("+
		" Select"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Budget_Current_Month,"+
		"    Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Budget_Prev_Month,    "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (PL_Balance) Else 0 End) Actual_Current_Month,"+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (PL_Balance) Else 0 End) Actual_Prev_Month"+
		" From    "+
		"    Cog_Fin_Mgt_MIS T1,"+
		"    (Select * from Mgt_Expanded Where Mgt_Line ='G201050' and Bal_Type = 3) T2,"+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4,"+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period "+
		"      from DUAL) T6,"+
		"    LE_Book T5"+
		" Where    "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"+
		"    And T1.MRL_Line = T2.Source_MRL_Line"+
		"    And T1.LE_Book = '10100-KE-01'"+
		"    And T1.Period in (T6.Start_Period,T4.End_period)" +
		"    And T1.Data_Source in ('A','"+dataSource+"') ) "+
		" Union"+
		" select "+
		"        'Profitability Per Employee' Line_Description,    "+
		"       case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,"+
		"       Actual_Current_Month Actual,"+
		"    case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00') end  Budget_perct,"+
		"    case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00') end  Actual_perct"+
		" From        "+
		"  ( Select      "+
		"       round(Budget_Current_Month/(select COUNT(1) from staff_id where STF_STATUS=0),2) Budget_Current_Month,"+
		"       round(Actual_Current_Month/(select COUNT(1) from staff_id where STF_STATUS=0),2) Actual_Current_Month,"+
		"       round(Bugdet_Prev_Month/(select COUNT(1) from staff_id where STF_STATUS=0),2) Budget_Prev_Month,"+
		"       round(Actual_Prev_Month/(select COUNT(1) from staff_id where STF_STATUS=0),2) Actual_Prev_Month       "+
		" from (Select     "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and T1.period = T4.End_Period then T1.PL_BALANCE else 0 end )  Budget_Current_Month,"+
		"    sum(case when T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period then T1.PL_BALANCE else 0 end ) Bugdet_Prev_Month,"+
		"    sum(case when T1.Data_Source='A' and T1.period = T4.End_Period then T1.PL_BALANCE else 0 end )  Actual_Current_Month,"+
		"    sum(case when T1.Data_Source='A' and T1.Period = T6.Start_Period then T1.PL_BALANCE else 0 end )  Actual_Prev_Month"+
		"    From     "+
		"    Cog_Fin_Mgt_MIS T1,    "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G203999') and Bal_Type=3) T3,"+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4,"+
		"    (Select Format(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6,         "+
		"    LE_Book T5"+
		" Where    "+
		"        T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book    "+
		"    And T1.Period in (T6.Start_Period,T4.End_period) "+
		"    And T1.MRL_Line = T3.Source_MRL_Line"+
		"    And T1.LE_Book = '10100-KE-01'    "+
		"    And T1.Data_Source in ('A','"+dataSource+"'))) "+
		" Union"+
	    " select "+ 
	    "     'PAT' Line_Description,     "+ 
	    "     case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,"+  
	    "     Actual_Current_Month Actual,"+ 
	    "     case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00') end  Budget_perct,"+ 
	    "     case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00') end  Actual_perct"+ 
	    "  From    "+ 
	    "  (Select "+  
	    "     Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T4.End_Period Then (PL_BALANCE) Else 0 End) Budget_Current_Month,"+ 
	    "     Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period Then (PL_BALANCE) Else 0 End) Budget_Prev_Month, "+   
	    "     Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (PL_BALANCE) Else 0 End) Actual_Current_Month,"+ 
	    "     Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (PL_BALANCE) Else 0 End) Actual_Prev_Month  "+ 
	    " From    "+  
	    "     Cog_Fin_Mgt_MIS T1, "+ 
	    "     (Select * from Mgt_Expanded Where Mgt_Line ='G203999' and Bal_Type =3) T2, "+ 
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4,"+
		"    (Select Format(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6,         "+
	    "     LE_Book T5 "+ 
	    " Where    "+ 
	    "         T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book   "+ 
	    "     And T1.MRL_Line = T2.Source_MRL_Line "+ 
	    "     And T1.LE_Book = '10100-KE-01' "+ 
	    "     And T1.Period in (T4.End_period, T6.Start_Period) And T1.Data_Source in ('A','"+dataSource+"') ) "+ 
	    " Union  "+
	    " select "+ 
	    "     'Treasury FX Income' Line_Description,  "+
	    "     case when '"+dataSource+"' = 'K' then '-' else Format(Budget_Current_Month, '999,999,999,999,999,990.90') end Budget,  "+
	    "     Actual_Current_Month Actual,  "+
	    "    case when ISNULL(Budget_Prev_Month,0) = 0 then '-' else  Format(abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2)),'990.00') end  Budget_perct, "+
	    "     case when ISNULL(Actual_Prev_Month,0) = 0 then '-' else Format(abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2)),'990.00') end  Actual_perct  "+
	    "  from "+  
	    " ( Select "+
	    "     Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T4.End_Period Then (PL_BALANCE) Else 0 End) Budget_Current_Month, "+
	    "     Sum(Case When T1.Data_Source='"+dataSource+"' and T1.Period = T6.Start_Period Then (PL_BALANCE) Else 0 End) Budget_Prev_Month,  "+  
	    "     Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (PL_BALANCE) Else 0 End) Actual_Current_Month, "+
	    "     Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (PL_BALANCE) Else 0 End) Actual_Prev_Month   "+
	    " From    "+
	    "     Cog_Fin_Mgt_MIS T1, "+
	    "     (Select * from Mgt_Expanded Where Mgt_Line ='G201040' and Bal_Type =3) T2, "+
	    "     (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T4,  "+ 
	    "     (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6, "+ 
	    "     LE_Book T5  "+
	    " Where    "+
	    "     T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book  "+
	    "     And T1.MRL_Line = T2.Source_MRL_Line  "+
	    "     And T1.LE_Book = '10100-KE-01'  "+
	    "     And T1.Period in (T4.End_period, T6.Start_Period) And T1.Data_Source in ('A','"+dataSource+"')) "+
	    "     ";    

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Line_Description"));
				reportStgVb.setDataColumn1(rs.getString("Budget"));
				reportStgVb.setDataColumn2(rs.getString("Budget_perct"));
				reportStgVb.setDataColumn3(rs.getString("Actual"));
				reportStgVb.setDataColumn4(rs.getString("Actual_perct"));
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
	public List<ReportStgVb> getTableOneData(String yearMonth, String dataSource){
		String query="select  "+
		"      1 SORT_ORDER, "+
		"       'Revenue Mix' Line_Description, "+
		"      case when ISNULL(((Budget_Interest_Income-Budget_Interest_Exp)+(Budget_Total_Income-Budget_Interest_Income)),0) = 0 then '-' else  Format(round(((Budget_Total_Income-Budget_Interest_Income)/((Budget_Interest_Income-Budget_Interest_Exp)+(Budget_Total_Income-Budget_Interest_Income))),2),'990.00') end Budget, "+
		"      case when ISNULL(((Actual_Interest_Income-Actual_Interest_Exp)+(Actual_Total_Income-Actual_Interest_Income)),0) = 0 then '-' else Format(round(((Actual_Total_Income-Actual_Interest_Income)/((Actual_Interest_Income-Actual_Interest_Exp)+(Actual_Total_Income-Actual_Interest_Income))),2),'990.00') end Actual "+
		" from( "+
		" Select      "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G202010' then t1.PL_BALANCE else 0 end ) Budget_Interest_Exp, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G202010' then t1.PL_BALANCE else 0 end ) Actual_Interest_Exp, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Budget_Interest_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Actual_Interest_Income,    "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Budget_Total_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Actual_Total_Income "+
		" From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G201999','G201010','G202010') and Bal_Type=3) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		" Where     "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book     "+
		"    And T1.Period = T5.End_period      "+
		"    And T1.MRL_Line = T3.Source_MRL_Line "+
		"      And T1.LE_Book = '10100-KE-01'     "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"Union "+
		"select "+
		"       2 SORT_ORDER, "+
		"       'Non Int Income to Op. Costs' Line_Description,       "+
		"      case when ISNULL((Budget_Operating_Expense-Budget_Loan_Loss_Prov),0) = 0 then '-' else Format(abs(round(((Budget_Total_Income-Budget_Interest_Income)/(Budget_Operating_Expense-Budget_Loan_Loss_Prov)),2)),'990.00') end Budget, "+
		"      case when ISNULL((Actual_Operating_Expense-Actual_Loan_Loss_Prov),0) = 0 then '-' else Format(abs(round(((Actual_Total_Income-Actual_Interest_Income)/(Actual_Operating_Expense-Actual_Loan_Loss_Prov)),2)),'990.00') end Actual "+
		"from( "+
		"Select      "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Budget_Interest_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Actual_Interest_Income, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Budget_Total_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Actual_Total_Income, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G193999' then t1.PL_BALANCE else 0 end ) Budget_Operating_Expense, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G193999' then t1.PL_BALANCE else 0 end ) Actual_Operating_Expense, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G017025' then t1.PL_BALANCE else 0 end ) Budget_Loan_Loss_Prov, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G017025' then t1.PL_BALANCE else 0 end ) Actual_Loan_Loss_Prov "+
		"From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G201999','G201010','G193999','G017025') and Bal_Type=3) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		"Where     "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book     "+
		"    And T1.Period = T5.End_period      "+
		"    And T1.MRL_Line = T3.Source_MRL_Line "+
		"      And T1.LE_Book = '10100-KE-01'     "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"union     "+
		"select  "+
		"      3 SORT_ORDER, "+
		"       'Non-Interest Income/Net Interest Income' Line_Description, "+
		"      case when ISNULL(Budget_Interest_Income,0) = 0 then '-' else Format(round(((Budget_Total_Income-Budget_Interest_Income)/Budget_Interest_Income),2),'990.00') end Budget, "+
		"      case when ISNULL(Actual_Interest_Income,0)= 0 then '-' else Format(round(((Actual_Total_Income-Actual_Interest_Income)/Actual_Interest_Income),2),'990.00') end Actual "+
		"from( "+
		"Select      "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Budget_Interest_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Actual_Interest_Income, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Budget_Total_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Actual_Total_Income "+
		"From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G201999','G201010') and Bal_Type=3) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		"Where     "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book     "+
		"    And T1.Period = T5.End_period      "+
		"    And T1.MRL_Line = T3.Source_MRL_Line "+
		"      And T1.LE_Book = '10100-KE-01'     "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"Union "+
		"select "+
		"       4 SORT_ORDER, "+
		"       'Non-Interest Income/Operating Expenses' Line_Description,       "+
		"      case when ISNULL(Budget_Operating_Expense,0) = 0 then '-' else Format(abs(round(((Budget_Total_Income-Budget_Interest_Income)/Budget_Operating_Expense),2)),'990.00') end Budget, "+
		"      case when ISNULL(Actual_Operating_Expense,0) = 0 then '-' else Format(abs(round(((Actual_Total_Income-Actual_Interest_Income)/Actual_Operating_Expense),2)),'990.00') end Actual "+
		"from( "+
		"Select      "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Budget_Interest_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201010' then t1.PL_BALANCE else 0 end ) Actual_Interest_Income, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Budget_Total_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Actual_Total_Income, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G193999' then t1.PL_BALANCE else 0 end ) Budget_Operating_Expense, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G193999' then t1.PL_BALANCE else 0 end ) Actual_Operating_Expense "+
		"From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G201999','G201010','G193999') and Bal_Type=3) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		"Where     "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book     "+
		"    And T1.Period = T5.End_period      "+
		"    And T1.MRL_Line = T3.Source_MRL_Line "+
		"      And T1.LE_Book = '10100-KE-01'     "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"Union "+
		"select  "+
		"       5 SORT_ORDER, "+
		"       'Efficiency Ratio' Line_Description,       "+
		"      case when ISNULL(Budget_Revenue,0) = 0 then '-' else Format(abs(round(((Budget_Expenses/Budget_Revenue)),2)),'990.00') end Budget, "+
		"      case when ISNULL(Actual_Revenue,0) = 0 then '-' else Format(abs(round(((Actual_Expenses/Actual_Revenue)),2)),'990.00') end Actual "+
		"from( "+
		"Select      "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G202899' then t1.PL_BALANCE else 0 end ) Budget_Expenses, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G202899' then t1.PL_BALANCE else 0 end ) Actual_Expenses, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Budget_Revenue, "+
		"    sum(case when T1.Data_Source='A' and t3.mgt_line='G201999' then t1.PL_BALANCE else 0 end ) Actual_Revenue "+
		"From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G202899','G201999') and Bal_Type=3) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		"Where     "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book     "+
		"    And T1.Period = T5.End_period      "+
		"    And T1.MRL_Line = T3.Source_MRL_Line "+
		"    And T1.LE_Book = '10100-KE-01'     "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"Union     "+
		"select  "+
		"      6 SORT_ORDER, "+
		"      'NIM' Line_Description,   "+
		"      case when ISNULL(Budget_Interest_Expenses,0) = 0 then '-' else Format(abs(round(((Budget_Interest_Revenue/Budget_Interest_Expenses)),2)),'990.00') end Budget, "+
		"      case when ISNULL(Actual_Interest_Expenses,0) = 0 then '-' else Format(abs(round(((Actual_Interest_Revenue/Actual_Interest_Expenses)),2)),'990.00') end Actual "+
		"from (Select      "+
		"   sum(case when T1.Data_Source='"+dataSource+"' and t3.bal_type =3 and T3.mgt_line='G201010' then T1.PL_BALANCE else 0 end ) Budget_Interest_Revenue, "+
		"    sum(case when T1.Data_Source='A' and t3.bal_type =3 and T3.mgt_line='G201010' then T1.PL_BALANCE else 0 end ) Actual_Interest_Revenue, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.bal_type =3 and T3.mgt_line='G202010' then T1.PL_BALANCE else 0 end ) Budget_Interest_Expenses, "+
		"    sum(case when T1.Data_Source='A' and t3.bal_type =3 and T3.mgt_line='G202010' then t1.PL_BALANCE else 0 end ) Actual_Interest_Expenses   "+
		"From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G201010','G202010') ) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		"Where     "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book     "+
		"    And T1.Period = T5.End_period      "+
		"    And T1.MRL_Line = T3.Source_MRL_Line "+
		"      And T1.LE_Book = '10100-KE-01'     "+
		"    And T1.Data_Source in ('A','"+dataSource+"'))     "+
		"Union     "+
		"select  "+
		"       7 SORT_ORDER, "+
		"       'ROA' Line_Description,   "+
		"     case when ISNULL(Budget_Total_Assets,0) = 0 then '-' else Format(round((( Budget_Net_Income/Budget_Total_Assets)),2),'990.00') end Budget, "+
		"     case when ISNULL(Actual_Total_Assets,0) = 0 then '-' else Format(round(((Actual_Net_Income/Actual_Total_Assets)),2),'990.00') end Actual "+
		"from( "+
		"Select      "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.bal_type =1 and t3.mgt_line<>'G203999' then t1.PL_BALANCE else 0 end ) Budget_Total_Assets, "+
		"    sum(case when T1.Data_Source='A' and t3.bal_type =1 and t3.mgt_line<>'G203999' then t1.PL_BALANCE else 0 end ) Actual_Total_Assets, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.bal_type =3 and t3.mgt_line='G203999' then t1.PL_BALANCE else 0 end ) Budget_Net_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.bal_type =3 and t3.mgt_line='G203999' then t1.PL_BALANCE else 0 end ) Actual_Net_Income "+
		"From      "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G203999','G011999','G013149') ) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6   "+
		"Where "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book "+
		"    And T1.Period = T5.End_period "+
		"    And T1.MRL_Line= T3.Source_MRL_Line "+
		"    And T1.LE_Book = '10100-KE-01' "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"Union "+
		"select  "+
		"    8 SORT_ORDER, "+
		"    'ROE' Line_Description,   "+
		"    case when ISNULL(Budget_Equity,0) = 0 then '-' else Format(round((( Budget_Net_Income/Budget_Equity)),2),'990.00') end Budget, "+
		"    case when ISNULL(Actual_Equity,0) = 0 then '-' else Format(round(((Actual_Net_Income/Actual_Equity)),2),'990.00') end Actual "+
		"from( "+
		"Select  "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.bal_type =1 and t3.mgt_line<>'G203999' then t1.EOP_BALANCE else 0 end ) Budget_Equity, "+
		"    sum(case when T1.Data_Source='A' and t3.bal_type =1 and t3.mgt_line<>'G203999' then t1.EOP_BALANCE else 0 end ) Actual_Equity, "+
		"    sum(case when T1.Data_Source='"+dataSource+"' and t3.bal_type =3 and  t3.mgt_line='G203999' then t1.PL_BALANCE else 0 end ) Budget_Net_Income, "+
		"    sum(case when T1.Data_Source='A' and t3.bal_type =3 and t3.mgt_line='G203999' then t1.PL_BALANCE else 0 end ) Actual_Net_Income "+
		"From "+
		"    Cog_Fin_Mgt_MIS T1,     "+
		"    (Select * from MGT_Expanded Where Mgt_Line in ('G203999','G013160') ) T3, "+
		"   (Select '"+yearMonth+"' || '01' End_Period from DUAL) T5,     "+
		"    LE_Book T6     "+
		"Where "+
		"    T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book "+
		"    And T1.Period = T5.End_period "+
		"    And T1.MRL_Line= T3.Source_MRL_Line "+
		"    And T1.LE_Book = '10100-KE-01' "+
		"    And T1.Data_Source in ('A','"+dataSource+"')) "+
		"    ORDER BY SORT_ORDER ";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Line_Description"));
				reportStgVb.setDataColumn1(rs.getString("Budget"));
				reportStgVb.setDataColumn2(rs.getString("Actual"));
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
	public List<ReportStgVb> getTableThreeData(String yearMonth, String dataSource){
		String query="Select "+
		"     1 sort_order, "+
		"     'Capital Adequacy - Core Capital to Risk Weighted Assets' Line_Description,  "+
		"     Format((Case when sum(Risk_weighted_Assets_Balance) = 0 then 0 else Round(sum(Core_Capital_Balance)/sum(Risk_weighted_Assets_Balance)*100,5) end),'990.00') Ratio "+
		"   From   "+
		"     (  "+
		"    Select "+
		"        Sum(t1.EOP_Balance) Core_Capital_Balance, "+
		"        0 Risk_weighted_Assets_Balance "+
		"   From             "+
		"       Cog_Fin_mgt_mis t1, "+
		"       (Select '"+yearMonth+"' || '01' End_Period from DUAL) T2, "+
		"       (Select * from Mrl_Expanded Where Bal_Type = 1 AND mrl_line = 'M311999')  t3    "+
		"   where  "+
		"        T1.MRL_Line = T3.Source_MRL_Line   "+
		"    AND T1.Period = end_period     "+
		"    AND t1.data_source = 'A'   "+
		"    AND t1.LE_BOOK = '10100-KE-01'  "+
		"  UNION "+
		"    Select     "+
		"        0 Core_Capital_Balance, "+
		"        Sum(t1.EOP_Balance*MRL_ATT_05_DESCRIPTION)*-1 Risk_weighted_Assets_Balance "+
		"   From             "+
		"       Cog_Fin_mgt_mis t1, "+
		"       (Select '"+yearMonth+"' || '01' End_Period from DUAL) T2, "+
		"       (Select * from Mrl_Expanded Where Bal_Type = 1 and Source_type = 0 and mrl_attribute_05 != 'MA05000')  t3    "+
		"   where  "+
		"        T1.MRL_Line = T3.Source_MRL_Line       "+
		"    AND T1.Period = end_period     "+
		"    AND t1.data_source = 'A'   "+
		"    AND t1.LE_BOOK = '10100-KE-01'  "+
		"     ) "+
		"UNION      "+
		"    Select "+
		"      2 sort_order, "+
		"     'Capital Adequacy - Total Capital to Risk Weighted Assets' Line_Description,  "+
		"     Format((Case when sum(Risk_weighted_Assets_Balance) = 0 then 0 else Round(sum(SH_Capital_Balance)/sum(Risk_weighted_Assets_Balance)*100,5) end),'990.00')  Ratio "+
		"   From   "+
		"     (  "+
		"    Select              "+
		"        Sum(t1.EOP_Balance) SH_Capital_Balance, "+
		"        0 Risk_weighted_Assets_Balance "+
		"   From             "+
		"       Cog_Fin_mgt_mis t1, "+
		"       (Select '"+yearMonth+"' || '01' End_Period from DUAL) T2, "+
		"       (Select * from Mrl_Expanded Where Bal_Type = 1 AND mrl_line = 'M319999')  t3    "+
		"   where  "+
		"        T1.MRL_Line = T3.Source_MRL_Line   "+
		"    AND T1.Period = end_period     "+
		"    AND t1.data_source = 'A'   "+
		"    AND t1.LE_BOOK = '10100-KE-01'  "+
		"  UNION "+
		"    Select  "+
		"        0 SH_Capital_Balance, "+
		"        Sum(t1.EOP_Balance*MRL_ATT_05_DESCRIPTION)*-1 Risk_weighted_Assets_Balance "+
		"   From "+
		"       Cog_Fin_mgt_mis t1, "+
		"      (Select '"+yearMonth+"' || '01' End_Period from DUAL) T2, "+
		"       (Select * from Mrl_Expanded Where Bal_Type = 1 and Source_type = 0 and mrl_attribute_05 != 'MA05000')  t3    "+
		"   where  "+
		"        T1.MRL_Line = T3.Source_MRL_Line "+
		"    AND T1.Period = end_period  "+
		"    AND t1.data_source = 'A' "+
		"    AND t1.LE_BOOK = '10100-KE-01'  "+
		"     ) "+
		"UNION      "+
		"   Select "+
		"     3 sort_order, "+
		"     'Capital Adequacy - Core Capital to Deposits' Line_Description,  "+
		"     Format((Case when sum(Total_Deposits_Balance) = 0 then 0 else Round(sum(Total_Core_Capital)/sum(Total_Deposits_Balance)*100,5) end),'990.00') Ratio "+
		"   From "+
		"     (  "+
		"    Select     "+
		"        0 Total_Core_Capital, "+
		"        Sum(t1.EOP_Balance) Total_Deposits_Balance "+
		"   From             "+
		"       Cog_Fin_mgt_mis t1, "+
		"       (Select '"+yearMonth+"' || '01' End_Period from DUAL) T2, "+
		"       (Select * from Mrl_Expanded Where Bal_Type = 1 AND mrl_line = 'M219999')  t3    "+
		"   where  "+
		"        T1.MRL_Line = T3.Source_MRL_Line   "+
		"    AND T1.Period = end_period     "+
		"    AND t1.data_source = 'A'   "+
		"    AND t1.LE_BOOK = '10100-KE-01'  "+
		"  UNION "+
		"    Select     "+
		"        Sum(t1.EOP_Balance) Total_Core_Capital, "+
		"        0 Total_Deposits_Balance "+
		"   From             "+
		"       Cog_Fin_mgt_mis t1, "+
		"       (Select '"+yearMonth+"' || '01' End_Period from DUAL) T2, "+
		"       (Select * from Mrl_Expanded Where Bal_Type = 1 AND mrl_line = 'M311999')  t3    "+
		"   where  "+
		"        T1.MRL_Line = T3.Source_MRL_Line   "+
		"    AND T1.Period = end_period     "+
		"    AND t1.data_source = 'A'   "+
		"    AND t1.LE_BOOK = '10100-KE-01' "+
		"     ) ORDER BY SORT_ORDER";

		/*String query="select  "+
		"     1 sort_order, "+
		"    'Growth in Total Assets' Line_Description, "+
		"    Budget_Current_Month Budget, "+
		"    Actual_Current_Month Actual, "+
		"    abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2))  Budget_perct, "+
		"    abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2))  Actual_perct "+
		" from ( "+
		"Select "+
		"    Sum(Case When T1.Data_Source='B' and T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Budget_Current_Month, "+
		"    Sum(Case When T1.Data_Source='B' and T1.Period = T6.Start_Period Then (EOP_Balance) Else 0 End) Budget_Prev_Month,     "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Actual_Current_Month, "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (EOP_Balance) Else 0 End) Actual_Prev_Month "+
		"From     "+
		"    Cog_Fin_Mgt_MIS T1, "+
		"    (Select * from Mgt_Expanded Where Mgt_Line in ('G011999','G013149') and Bal_Type = 1) T2, "+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4, "+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from DUAL) T6, "+
		"    LE_Book T5 "+
		"Where     "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book "+
		"    And T1.MRL_Line = T2.Source_MRL_Line "+
		"    And T1.LE_Book = '10100-KE-01' "+
		"    And T1.Period in (T6.Start_Period,T4.End_period)) "+
		"Union   "+
		"select  "+
		"     2 sort_order, "+
		"    'Growth in Total Deposits' Line_Description, "+
		"    Budget_Current_Month Budget, "+
		"    Actual_Current_Month Actual, "+
		"    abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2))  Budget_perct, "+
		"    abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2))  Actual_perct "+
		" from ( "+
		"Select "+
		"    Sum(Case When T1.Data_Source='B' and T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Budget_Current_Month, "+
		"    Sum(Case When T1.Data_Source='B' and T1.Period = T6.Start_Period Then (EOP_Balance) Else 0 End) Budget_Prev_Month,     "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Actual_Current_Month, "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (EOP_Balance) Else 0 End) Actual_Prev_Month "+
		"From     "+
		"    Cog_Fin_Mgt_MIS T1, "+
		"    (Select * from Mgt_Expanded Where Mgt_Line in ('G012020','G012010')  and Bal_Type = 1) T2, "+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4, "+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from DUAL) T6, "+
		"    LE_Book T5 "+
		"Where     "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book "+
		"    And T1.MRL_Line = T2.Source_MRL_Line "+
		"    And T1.LE_Book = '10100-KE-01' "+
		"    And T1.Period in (T6.Start_Period,T4.End_period)) "+
		"Union "+
		"select  "+
		"     3 sort_order, "+
		"    'Growth in Total Loans' Line_Description, "+
		"    Budget_Current_Month Budget, "+
		"    Actual_Current_Month Actual, "+
		"    abs(round(((Budget_Current_Month-Budget_Prev_Month)/Budget_Prev_Month)*100,2))  Budget_perct, "+
		"    abs(round(((Actual_Current_Month-Actual_Prev_Month)/Actual_Prev_Month)*100,2))  Actual_perct "+
		" from ( "+
		"Select "+
		"    Sum(Case When T1.Data_Source='B' and T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Budget_Current_Month, "+
		"    Sum(Case When T1.Data_Source='B' and T1.Period = T6.Start_Period Then (EOP_Balance) Else 0 End) Budget_Prev_Month,     "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Actual_Current_Month, "+
		"    Sum(Case When T1.Data_Source='A' and T1.Period = T6.Start_Period Then (EOP_Balance) Else 0 End) Actual_Prev_Month "+
		"From     "+
		"    Cog_Fin_Mgt_MIS T1, "+
		"    (Select * from Mgt_Expanded Where Mgt_Line in ('G021030','G021060') and Bal_Type = 1) T2, "+
		"    (Select '"+yearMonth+"' || '01' End_Period from DUAL) T4, "+
		"    (Select Format(Add_Months(To_Date('"+yearMonth+"' || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from DUAL) T6, "+
		"    LE_Book T5 "+
		"Where     "+
		"    T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book "+
		"    And T1.MRL_Line = T2.Source_MRL_Line "+
		"    And T1.LE_Book = '10100-KE-01' "+
		"    And T1.Period in (T6.Start_Period,T4.End_period))  "+
		"     order by sort_order ";*/

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Line_Description"));
				//reportStgVb.setDataColumn1(rs.getString("Budget_perct"));
				reportStgVb.setDataColumn2(rs.getString("Ratio"));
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
