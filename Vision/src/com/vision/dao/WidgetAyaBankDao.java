package com.vision.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.UncategorizedSQLException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.transaction.annotation.Transactional;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.WidgetVb;

public class WidgetAyaBankDao extends AbstractDao<WidgetVb>{

	@SuppressWarnings("unchecked")
	public List<ReportStgVb> getAccountIterations(String countryLeBook) throws DataAccessException {
		String sql="Select"
				 + " to_char(BUSINESS_DATE,'DD-Mon-RRRR') Date1,"  
				 + " Case When T4.Mgt_Line in ('G011020','G012010') Then 1"    
				 + " When T4.Mgt_Line in ('G012020') Then 2"
				 + " When T4.Mgt_Line in ('G011030','G011040') Then 3 End Display,"
				 + " Case When T4.Mgt_Line in ('G011020','G012010') Then 'CA / SA'"     
				 + " When T4.Mgt_Line in ('G012020') Then 'Term Deposits'"
				 + " When T4.Mgt_Line in ('G011030','G011040') Then 'Loans & Advances' End Product,"
				 + " Sum(Case When T1.Account_Open_Date = (T5.BUSINESS_DATE) Then 1 Else 0 End) Opened_Today,"     
				 + " Sum(Case When T1.Account_Closing_Date =(T5.BUSINESS_DATE) And Account_Status = 2 Then 1 Else 0 End) Closed_Today,"
				 + " Sum(Case When To_CHAR(T1.Account_Open_Date,'MM-RRRR') =To_CHAR(T5.BUSINESS_DATE,'MM-RRRR') Then 1 Else 0 End) Opened_MTD,"  
				 + " Sum(Case When To_CHAR(T1.Account_Closing_Date,'MM-RRRR') = To_CHAR(T5.BUSINESS_DATE,'MM-RRRR') And Account_Status = 2 Then 1 Else 0 End) Closed_MTD"     
				 + " From"       
				 + " Accounts_Dly_view T1,"   
				 + " GL_Codes T2,"    
				 + " GL_Mappings T3,"    
				 + " Mgt_Expanded T4,"   
				 + " Vision_Business_Day T5"    
				 + " Where"   
				 + " T1.Country = T2.Country" 
				 + " And T1.LE_Book = T2.LE_Book"  
				 + " And T1.Vision_GL = T2.Vision_GL"   
				 + " And T2.Country = T3.Country" 
				 + " And T2.LE_Book = T3.LE_Book"   
				 + " And T2.Vision_GL = T3.BS_GL"  
				 + " And T3.MRL_Line_Cr = T4.Source_MRL_Line"    
				 + " And T1.Country = T5.Country"   
				 + " And T1.LE_Book = T5.LE_Book" 
				 + " And T1.Country ||'-'||T1.LE_Book = ?"   
				 + " And T1.Account_Indicator = 'C'"   
				 + " And T2.GL_Type in (10,20)"   
				 + " And T3.GL_Enrich_ID = '0'"    
				 + " And T4.Mgt_Line_Level = 1"   
				 + " And T4.Mgt_Line in ('G011020','G011030','G011040','G012010','G012020')"  
				 + " And T4.Bal_Type = 1"   
				 + " Group by"         
				 + " Case When T4.Mgt_Line in ('G011020','G012010') Then 1"    
				 + " When T4.Mgt_Line in ('G012020') Then 2"
				 + " When T4.Mgt_Line in ('G011030','G011040') Then 3 End,"
				 + " Case When T4.Mgt_Line in ('G011020','G012010') Then 'CA / SA'"     
				 + " When T4.Mgt_Line in ('G012020') Then 'Term Deposits'"
				 + " When T4.Mgt_Line in ('G011030','G011040') Then 'Loans & Advances' End,"
				 + " to_char(BUSINESS_DATE,'DD-Mon-RRRR')"
				 + " Order by 2";
				
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("DATE1"));
					widgetVb.setDataColumn2(rs.getString("PRODUCT"));
					widgetVb.setDataColumn3(rs.getString("OPENED_TODAY"));
					widgetVb.setDataColumn4(rs.getString("CLOSED_TODAY"));
					widgetVb.setDataColumn5(rs.getString("OPENED_MTD"));
					widgetVb.setDataColumn6(rs.getString("CLOSED_MTD"));
					return widgetVb;
				}
			};
		Object[] args = {countryLeBook};
		logger.error("Start -Account Iterations");
		logger.error("Sql:"+sql);
		logger.error("args:"+countryLeBook);
		logger.error("End -Account Iterations");
		return getJdbcTemplate().query(sql, args, mapper);
	}

	@SuppressWarnings("unchecked")
	public List<ReportStgVb> getWidgetDepositComposition(String countryLeBook) throws DataAccessException {
		String sql="Select"
				+" Mgt_Line,"
				+" Description,"
				+" TO_CHAR((Current_Month/1000000),'999,999,999,999,990') Current_Month,"
				+" TO_CHAR((Previous_Month/1000000),'999,999,999,999,990') Previous_Month,"
				+" TO_CHAR((Current_Month - Previous_Month)/Current_Month * 100,'999,999,990.99') Var,"
				+" (Select TO_CHAR(TO_DATE(Current_Year_Month || '01','YYYYMMDD'),'Mon-RR') from V_Curr_Year_Month) CUR_MTH,"
				+" (Select To_Char(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'Mon-RR') from V_Curr_Year_Month) PRV_MTH"
				+" From"
				+" ("     
				+" Select"
				+" T2.Mgt_Line,"   
				+" T2.Mgt_Line_Short_Desc Description,"
				+" Sum(Case When T1.Period = T4.End_Period Then (EOP_Balance) Else 0 End) Current_Month,"
				+" Sum(Case When T1.Period = T6.Start_Period Then (EOP_Balance)  Else 0 End) Previous_Month"
				+" From "   
				+" Cog_Fin_Mgt_MIS T1,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G012010','G012020','G012050','G012060','G012070') and Bal_Type = 1) T2,"
				+" (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T4,"
				+" (Select To_Char(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6,"
				+" LE_Book T5"
				+" Where "  
				+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
				+" And T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.LE_Book = ?"
				+" And T1.Period <= T4.End_period"
				+" And T1.Period >= T6.Start_Period" 
				+" And T1.Data_Source='A'"
				+" Group by"
				+" T2.Mgt_Line," 
				+" T2.Mgt_Line_Short_Desc,"
				+" T6.Start_Period, T4.End_Period"
				+" Having Sum(Case When T1.Period = T4.End_Period Then (EOP_Balance *-1/1000000) Else 0 End) + "
				+"        Sum(Case When T1.Period = T6.Start_Period Then (EOP_Balance *-1/1000000)  Else 0 End)<>0"
				+" Order by 1)";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("MGT_LINE"));
					widgetVb.setDataColumn2(rs.getString("DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("CURRENT_MONTH"));
					widgetVb.setDataColumn4(rs.getString("PREVIOUS_MONTH"));
					widgetVb.setDataColumn5(rs.getString("VAR"));
					widgetVb.setCaptionColumn1(rs.getString("CUR_MTH"));
					widgetVb.setCaptionColumn2(rs.getString("PRV_MTH"));
					return widgetVb;
				}
			};
		Object[] args={"10100-"+countryLeBook};
		logger.error("Start -DepositComposition");
		logger.error("Sql:"+sql);
		logger.error("args:"+"10100-"+countryLeBook);
		logger.error("End -DepositComposition");
	
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> getWidgetInvestmentComposition(String countryLeBook) throws DataAccessException {
		String sql=
				"Select"  
					+" T2.Mgt_Line ,"   
					+" T2.Mgt_Line_Short_Desc Description,"
					+" TO_CHAR(abs(round(Sum(Case When T1.Period = T4.End_Period Then (EOP_BALANCE /1000000)  Else 0 End),0)),'999,999,999') Current_Month, "
					+" TO_CHAR(abs(round(Sum(Case When T1.Period = T6.Start_Period Then (EOP_BALANCE /1000000) Else 0 End),0)),'999,999,999') Previous_Month,"
					+" T6.Start_Period, T4.End_Period"
					+" From"    
					+" Cog_Fin_Mgt_MIS T1,"
					+" (Select * from Mgt_Expanded Where MGT_LINE_LEVEL = 3 and Mgt_Line <> 'G030000' and Mgt_Line in ('G031115','G031110') and Bal_Type = 1) T2,"
					+" (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T4,"
					+" (Select To_Char(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6, "
					+" LE_Book T5"
					+" Where "   
					+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
					+" And T1.MRL_Line = T2.Source_MRL_Line"
					+" And T1.LE_Book = ?"
					+" And T1.Period in (T4.End_period, T6.Start_Period)" 
					+" Group by"     
					+" T2.Mgt_Line,"   
					+" T2.Mgt_Line_Short_Desc,"
					+" T6.Start_Period, T4.End_Period"
					+" Order by 1";		
			
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("Mgt_Line"));
					widgetVb.setDataColumn2(rs.getString("DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("CURRENT_MONTH"));
					widgetVb.setDataColumn4(rs.getString("PREVIOUS_MONTH"));
					/*widgetVb.setDataColumn5(rs.getString("VAR"));*/
					widgetVb.setCaptionColumn1(rs.getString("Start_Period"));
					widgetVb.setCaptionColumn2(rs.getString("End_Period"));
					return widgetVb;
				}
			};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -InvestmentComposition");
			logger.error("Sql:"+sql);
			logger.error("args:"+"10100-"+countryLeBook);
			logger.error("End -InvestmentComposition");
		
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> getWidgetNonInterestIncome(String countryLeBook) throws DataAccessException {
		
		String sql="Select"  
				+" T2.Mgt_Line,"   
				+" T2.Mgt_Line_Short_Desc Description,"
				+" TO_CHAR(round(Sum(Case When T1.Period = T6.Start_Period Then (PL_Balance /1000) Else 0 End),0),'999,999,999') Current_Month,"
				+" TO_CHAR(round(Sum(Case When T1.Period = T4.End_Period Then (PL_Balance /1000)  Else 0 End),0),'999,999,999') Previous_Month, "
				+" TO_CHAR(round(Sum(Case When T1.Period = T7.SMPY Then (PL_Balance /1000)  Else 0 End),0),'999,999,999') SMPY, "
				+" TO_CHAR(TO_DATE(T6.Start_Period,'YYYYMMDD'),'Mon-RR') CUR_MTH,  TO_CHAR(TO_DATE(T4.End_Period,'YYYYMMDD'),'Mon-RR') PRV_MTH"
				+" From"    
				+" Cog_Fin_Mgt_MIS T1,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G201120','G201130','G201140','G201150','G201160') and Bal_Type = 3) T2,"
				+" (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T4,"
				+" (Select To_Char(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6,"
				+" (Select To_Char(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-12),'YYYYMMDD') SMPY from V_Curr_Year_Month) T7,"
				+" LE_Book T5"
				+" Where "   
				+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
				+" And T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.LE_Book = ?"
				+" And T1.Period in (T4.End_period, T6.Start_Period, T7.SMPY)" 
				+" Group by"     
				+" T2.Mgt_Line,"   
				+" T2.Mgt_Line_Short_Desc,"
				+" T6.Start_Period, T4.End_Period"
				+" Order by 1";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("MGT_LINE"));
					widgetVb.setDataColumn2(rs.getString("DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("CURRENT_MONTH"));
					widgetVb.setDataColumn4(rs.getString("PREVIOUS_MONTH"));
					widgetVb.setDataColumn5(rs.getString("SMPY"));
					widgetVb.setCaptionColumn1(rs.getString("CUR_MTH"));
					widgetVb.setCaptionColumn2(rs.getString("PRV_MTH"));
					return widgetVb;
				}
			};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -NonInterestIncome");
			logger.error("Sql:"+sql);
			logger.error("args:"+"10100-"+countryLeBook);
			logger.error("End -NonInterestIncome");
		
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRevenueBySBU(String countryLeBook) throws DataAccessException {
		String sql="Select " 
				 + " T1.Data_Source,"
				 + " T1.Vision_SBU Vision_SBU,"
				 + " T4.Alpha_SubTab_Description Vision_SBU,"
				 + " T7.Alpha_SubTab_Description DataSource_Desc,"
			   //+ " Sum(PL_Balance) Balance"
				 + " abs(trunc(Sum(PL_Balance),2)) Balance" 
				 + " From  "
				 + " Cog_Fin_Mgt_MIS T1," 
				 + " (Select * from MGT_Expanded Where Mgt_Line = 'G201999' and Bal_Type=3) T3,"
 				 + " (Select Alpha_Sub_Tab, Alpha_SubTab_Description from Alpha_Sub_Tab Where Alpha_Tab = 3) T4,"
 				 + " (Select Alpha_Sub_Tab, Alpha_SubTab_Description from Alpha_Sub_Tab Where Alpha_Tab = 10) T7,"
 				 + " (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T5, "
 				 + " LE_Book T6 "
 				 + " Where "
 				 + " T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book" 
    			 + " And T1.Period = T5.End_period  "
    			 + " And T1.MRL_Line = T3.Source_MRL_Line"
    			 + " And T1.Vision_SBU = T4.Alpha_Sub_Tab"
    			 + " And T1.LE_Book = ?"
    			 + " And T1.Data_Source in ('A','B')"
    			 + " AND T1.DATA_SOURCE = t7.ALPHA_SUB_TAB"
    			 + " Group by  "
    			 + " T1.Data_Source,"
    			 + " T1.Vision_SBU,"
    			 + " T4.Alpha_SubTab_Description,"
    			 + " T7.Alpha_SubTab_Description"
    			 + " Order by 1";
	
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setCaptionColumn1(rs.getString("DataSource_Desc"));
						widgetVb.setCaptionColumn2(rs.getString("SBU_Desc"));
						widgetVb.setCaptionColumn3(rs.getString("DATA_SOURCE"));
						widgetVb.setDataColumn1(rs.getString("Balance"));
						widgetVb.setDataColumn2(rs.getString("Vision_SBU"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook};
				logger.error("Start -RevenueBySBU");
				logger.error("Sql:"+sql);
				logger.error("args:"+"10100-"+countryLeBook);
				logger.error("End -RevenueBySBU");
			
		return getJdbcTemplate().query(sql,args,mapper);
	}
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownRevenueBySBU(String countryLeBook,String sbu) throws DataAccessException {
		String sql=" Select "
					+" Product_Code,"
					+" Interest_Income,"
					+" FEE_COMM_Income,"
					+" Other_Income,"
					+" Total_Income_ACT,"
					+" Total_Income_BUD,"
					+" (Total_Income_ACT-Total_Income_BUD) Variance,"
					+" Case when Total_Income_ACT = 0 then 0 "
					+"      else round(((Total_Income_ACT-Total_Income_BUD)/Total_Income_ACT) *100,2) end Variance_Percentage"
					+" From"
					+" ("
					+" Select  "
					+"        T1.PRODUCT || '-' || T8.PRODUCT_DESCRIPTION Product_Code, "
					+"        sum(Case when T3.Mgt_Line = 'G201010' AND T1.Data_Source = 'A' then PL_Balance else 0 end) Interest_Income,"
					+"        sum(Case when T3.Mgt_Line in ('G201020','G201030') AND T1.Data_Source = 'A' then PL_Balance else 0 end) FEE_COMM_Income,"
					+"        sum(Case when T3.Mgt_Line in ('G201040','G201050','G201060') AND T1.Data_Source = 'A' then PL_Balance else 0 end) Other_Income, "
					+"        sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'A' then PL_Balance else 0 end) Total_Income_ACT,"
					+"        sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'B' then PL_Balance else 0 end) Total_Income_BUD"
					+"        From  "
					+"        Cog_Fin_Mgt_MIS T1, "
					+"        (Select * from MGT_Expanded Where Mgt_Line in ('G201010','G201020','G201030','G201040','G201050','G201060','G201999') and mgt_line_level = 20 and Bal_Type=3) T3,"
					+"         (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T5,"
					+"         PRODUCT_CODES T8,"
					+"         LE_Book T6 "
					+"         Where "
					+"         T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book "
					+"           And T1.Period = T5.End_period  "
					+"           And T1.MRL_Line = T3.Source_MRL_Line"
					+"           And T1.Data_Source in ('A','B')"
					+"           AND T1.Product = T8.Product"
					+"           AND T1.Vision_SBU = ?"
					+"           And T1.LE_Book = ?"
					+"           Group by "
					+"           T1.PRODUCT || '-' || T8.PRODUCT_DESCRIPTION"
					+" ) Order by 1";
	 	
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setCaptionColumn1(rs.getString("Product_Code"));
						widgetVb.setDataColumn1(rs.getString("Interest_Income"));
						widgetVb.setDataColumn2(rs.getString("FEE_COMM_Income"));
						widgetVb.setDataColumn3(rs.getString("Other_Income"));
						widgetVb.setDataColumn4(rs.getString("Total_Income_ACT"));
						widgetVb.setDataColumn5(rs.getString("Total_Income_BUD"));
						widgetVb.setDataColumn6(rs.getString("Variance"));
						widgetVb.setDataColumn7(rs.getString("Variance_Percentage"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook,sbu};
				logger.error("Start -DrillDownRevenueBySBU");
				logger.error("Sql:"+sql);
				logger.error("args:"+sbu+"--"+countryLeBook);
				logger.error("End -DrillDownRevenueBySBU");
		return getJdbcTemplate().query(sql,args,mapper);
	}
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDepositTrendAnalysis(String countryLeBook) throws DataAccessException {
		
			String sql="Select"  
					+" T1.Period,"
				    +" T2.Mgt_Line,"
				    +" TO_CHAR(TO_DATE(T1.PERIOD,'RRRRMMDD'),'Mon RRRR') DISPLAY_PERIOD, " 
				    +" T2.Mgt_Line_Short_Desc,"
					+" ABS(round(Sum(EOP_Balance))) Amount"
					+" From    "
					+" Cog_Fin_Mgt_MIS T1,"
					+" (Select * from Mgt_Expanded Where Mgt_Line in ('G012010','G012020') and Bal_Type = 1) T2,"
					+" (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T4,"
					+" (Select To_Char(Add_Months(To_Date(Current_Year_Month || '01','yyyymmdd'),-5),'YYYYMMDD') Start_Period from V_Curr_Year_Month) T6,"
					+" LE_Book T5"
					+" Where    "
					+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
					+" And T1.MRL_Line = T2.Source_MRL_Line"
					+" And T1.LE_Book = ?"
					+" And T1.Period <= T4.End_period"
					+" And T1.Period >= T6.Start_Period" 
					+" AND T1.DATA_SOURCE='A'"
					+" Group by "
					+" T1.Period,"
					+" T2.Mgt_Line,"   
					+" T2.Mgt_Line_Short_Desc"
					+" Order by 1,2";
			
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setDataColumn1(rs.getString("DISPLAY_PERIOD"));
						widgetVb.setDataColumn2(rs.getString("MGT_LINE"));
						widgetVb.setDataColumn3(rs.getString("MGT_LINE_SHORT_DESC"));
						widgetVb.setDataColumn4(rs.getString("AMOUNT"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook};
				logger.error("Start -DepositTrendAnalysis");
				logger.error("Sql:"+sql);
				logger.error("args:"+"10100-"+countryLeBook);
				logger.error("End -DepositTrendAnalysis");
			
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetAssetUnderManagement(String countryLeBook) throws DataAccessException {
		
		String sql="Select"  
				+" T2.Mgt_Line,"   
				+" T2.Mgt_Line_Description,"
				+" Sum(EOP_Balance /1) Amount"
				+" From "   
				+" Cog_Fin_Mgt_MIS T1,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G011020','G011030','G011040','G011070','G011090') and Bal_Type = 1) T2,"
				+" (Select * from V_Curr_Year_Month) T4,"
				+" LE_Book T5"
				+" Where "   
				+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
				+" And T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.LE_Book = ?"
				+" And T1.Period = T4.Current_Year_Month || '01'" 
				+" and T1.DATA_SOURCE='A'"
				+" Group by "    
				+" T2.Mgt_Line,"   
				+" T2.Mgt_Line_Description"
				+" Order by 1";
		
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setCaptionColumn1(rs.getString("MGT_LINE"));
						widgetVb.setCaptionColumn2(rs.getString("MGT_LINE_DESCRIPTION"));
						widgetVb.setCaptionColumn3(rs.getString("AMOUNT"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook};
				logger.error("Start -AssetUnderManagement");
				logger.error("Sql:"+sql);
				logger.error("args:"+"10100-"+countryLeBook);
				logger.error("End -AssetUnderManagement");
			
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownAssetUnderManagement(String countryLeBook,String mgtLine) throws DataAccessException {
		
			String sql=" SELECT "
						+" 	Product, "
						+" 	Average_Balance, "
						+" 	Interest_Expense_Act, "
						+" 	Interest_Expense_Bud, "
						+" 	(Interest_Expense_Act - Interest_Expense_Bud) Variance,"
						+" 	Case when Interest_Expense_Act = 0 then 0 "
						+" 	     else round(((Interest_Expense_Act-Interest_Expense_Bud)/Interest_Expense_Act) *100,2) end Variance_Percentage"
						+" FROM  "
						+" ( "
						+" 	SELECT T1.Product||' '||T6.Product_Description Product, "
						+"               SUM(CASE WHEN T1.data_source = 'A' AND T2.Bal_Type = 1 THEN avg_balance ELSE 0 END) Average_Balance, "
						+"               SUM(CASE WHEN T1.data_source = 'A' AND T2.Bal_Type = 3 THEN  pl_balance ELSE 0 END) Interest_Expense_Act, "
						+"               SUM(CASE WHEN T1.data_source = 'B' AND T2.Bal_Type = 3 THEN  pl_balance ELSE 0 END) Interest_Expense_Bud "
						+" 	FROM   Cog_Fin_Mgt_MIS T1, "
						+" 	       (Select * from Mgt_Expanded where Mgt_Line = ? And Bal_type in (1,3) ) T2,"
						+" 	       V_Curr_Year_Month T4, "
						+" 	       LE_Book T5, "
						+" 	       Product_Codes T6"
						+" 	WHERE      "
						+" 					T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
						+" 					And T1.MRL_Line = T2.Source_MRL_Line"
						+" 					And T1.Period >= T4.Current_Year_Month || '01' "
						+" 	        AND T1.Product = T6.Product(+) "
						+" 	        AND T1.Data_Source IN ( 'A', 'B' )"
						+" 	        AND T1.LE_Book = ? "
						+" 	GROUP BY "
						+" 					T1.product||' '||T6.product_description"
						+" ) "
						+" ORDER  BY 1 ";
						
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setCaptionColumn1(rs.getString("PRODUCT"));
						widgetVb.setCaptionColumn2(rs.getString("Average_Balance"));
						widgetVb.setCaptionColumn3(rs.getString("Interest_Expense_Act"));
						widgetVb.setDataColumn1(rs.getString("Interest_Expense_Bud"));
						widgetVb.setDataColumn2(rs.getString("Variance"));
						widgetVb.setDataColumn3(rs.getString("percentage"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook,mgtLine};
				logger.error("Start -DrillDownAssetUnderManagement");
				logger.error("Sql:"+sql);
				logger.error("args:"+mgtLine+"--"+countryLeBook);
				logger.error("End -DrillDownAssetUnderManagement");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetCustomerLiabilityAnalysis(String countryLeBook) throws DataAccessException {
		
		String sql="Select"  
				+" T2.Mgt_Line,   "
				+" T2.Mgt_Line_Short_Desc,"
				+" Sum(EOP_Balance) Amount"
				+" From "    
				+" Cog_Fin_Mgt_MIS T1,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G012010','G012020','G012050','G012070','G012060') and Bal_Type = 1) T2,"
				+" (Select * from V_Curr_Year_Month) T4,"
				+" LE_Book T5"
				+" Where "   
				+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
				+" And T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.LE_Book = ?"
				+" And T1.Period = T4.Current_Year_Month || '01'" 
				+" And T1.Data_Source='A'"
				+" Group by"     
				+" T2.Mgt_Line,"   
				+" T2.Mgt_Line_Short_Desc"
				+" Order by 1";
		
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setCaptionColumn1(rs.getString("MGT_LINE"));
						widgetVb.setCaptionColumn2(rs.getString("MGT_LINE_SHORT_DESC"));
						widgetVb.setCaptionColumn3(rs.getString("AMOUNT"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook};
				logger.error("Start -CustomerLiabilityAnalysis");
				logger.error("Sql:"+sql);
				logger.error("args:"+"10100-"+countryLeBook);
				logger.error("End -CustomerLiabilityAnalysis");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownCustomerLiabilityAnalysis(String countryLeBook,String mgtLine) throws DataAccessException {
		
			String sql=" SELECT "
						+" 	Product, "
						+" 	Average_Balance, "
						+" 	Interest_Expense_Act, "
						+" 	Interest_Expense_Bud, "
						+" 	(Interest_Expense_Act - Interest_Expense_Bud) Variance,"
						+" 	Case when Interest_Expense_Act = 0 then 0 "
						+" 	     else round(((Interest_Expense_Act-Interest_Expense_Bud)/Interest_Expense_Act) *100,2) end Variance_Percentage"
						+" FROM  "
						+" ( "
						+" 	SELECT T1.Product||' '||T6.Product_Description Product, "
						+"               SUM(CASE WHEN T1.data_source = 'A' AND T2.Bal_Type = 1 THEN avg_balance ELSE 0 END) Average_Balance, "
						+"               SUM(CASE WHEN T1.data_source = 'A' AND T2.Bal_Type = 3 THEN ( pl_balance *- 1 ) ELSE 0 END) Interest_Expense_Act, "
						+"               SUM(CASE WHEN T1.data_source = 'B' AND T2.Bal_Type = 3 THEN ( pl_balance *- 1 ) ELSE 0 END) Interest_Expense_Bud "
						+" 	FROM   Cog_Fin_Mgt_MIS T1, "
						+" 	       (Select * from Mgt_Expanded where Mgt_Line = ? And Bal_type in (1,3) ) T2,"
						+" 	       V_Curr_Year_Month T4, "
						+" 	       LE_Book T5, "
						+" 	       Product_Codes T6"
						+" 	WHERE      "
						+" 					T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
						+" 					And T1.MRL_Line = T2.Source_MRL_Line"
						+" 					And T1.Period >= T4.Current_Year_Month || '01' "
						+" 	        AND T1.Product = T6.Product(+) "
						+" 	        AND T1.Data_Source IN ( 'A', 'B' )"
						+" 	        AND T1.LE_Book = ? "
						+" 	GROUP BY "
						+" 					T1.product||' '||T6.product_description"
						+" ) "
						+" ORDER  BY 1 ";
						
			RowMapper mapper = new RowMapper() {
					public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
						ReportStgVb widgetVb = new ReportStgVb();
						widgetVb.setCaptionColumn1(rs.getString("PRODUCT"));
						widgetVb.setCaptionColumn2(rs.getString("Average_Balance"));
						widgetVb.setCaptionColumn3(rs.getString("Interest_Expense_Act"));
						widgetVb.setCaptionColumn4(rs.getString("Interest_Expense_Bud"));
						widgetVb.setCaptionColumn5(rs.getString("Variance"));
						widgetVb.setDataColumn1(rs.getString("percentage"));
						return widgetVb;
					}
				};
				Object[] args={"10100-"+countryLeBook,mgtLine};
				logger.error("Start -DrillDownCustomerLiabilityAnalysis");
				logger.error("Sql:"+sql);
				logger.error("args:"+mgtLine+"--"+countryLeBook);
				logger.error("End -DrillDownCustomerLiabilityAnalysis");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRatio(String countryLeBook,String yearMonth) throws DataAccessException {
		
			String sql="Select"	   												
				+ " Category,'ratio' as Margin, -6 as min_range1, 6 as max_range1,"	   												
				+ " to_char(round((Dividend_1 / DECODE(Divisor_1,0,1,Divisor_1)) * 100 *-1,2),'90.90') Ratio_1," 
				+ " 0 as min_range2, 100 as max_range2,   round((Dividend_2 / DECODE(Divisor_2,0,1,Divisor_2)) * 100 *-1,0) Ratio_2, 40 as min_range3, 100 as max_range3,"  
				+ " round((Dividend_3 / DECODE(Divisor_3,0,1, Divisor_3)) * 100 *-1,0) Ratio_3" 
				+ " From"													
				+ " ("													
				+ " Select"     													
		        + " 'Ratio Widget' Category,"  													
		        + " Sum(Case When T2.Bal_Type = 3 Then Balance_"+yearMonth.substring(4)+" Else 0 End) Dividend_1,"													
		        + " Sum(Case When T1.FRL_Line_BS like 'F1%' And T2.Bal_Type = 1 Then Balance_"+yearMonth.substring(4)+" Else 0 End) Divisor_1,"													
		        + " Sum(Case When T3.FRL_Attribute_06 = 'FA060600' And T2.Bal_Type = 3 Then Balance_"+yearMonth.substring(4)+" Else 0 End) Dividend_2,"													
		        + " Sum(Case When T3.FRL_Attribute_06 in ('FA060100','FA060400') And T2.Bal_Type = 3 Then Balance_"+yearMonth.substring(4)+" Else 0 End) Divisor_2,"													
		        + " Sum(Case When T4.FRL_Attribute_05 = 'FA051050' And T2.Bal_Type = 1 Then Balance_"+yearMonth.substring(4)+" Else 0 End) Dividend_3,"													
		        + " Sum(Case When T4.FRL_Attribute_05 = 'FA052010' And T2.Bal_Type = 1 Then Balance_"+yearMonth.substring(4)+" Else 0 End) Divisor_3"													
		        + " From"    	                                                
		        + " Fin_History_Headers T1,"                                                    
		        + " Fin_History_Balances T2,"                                                    
		        + " FRL_Lines T3,"                                                    
		        + " FRL_Lines T4 "                                                   
		        + " Where "                                                       
		        + " T1.Year = T2.Year "                                                    
		        + " And T1.Sequence_FH = T2.Sequence_FH "                                                   
		        + " And T1.FRL_Line_PL = T3.FRL_Line"                                                    
		        + " And T1.FRL_Line_BS = T4.FRL_Line"                                                    
		        + " And T1.Year = ? "      
				+ " And T1.Country ||'-'||T1.LE_Book = ?"   
		        + " Group by"                                                         
		        + " 'Ratio Widget') S1";       
		   
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setCaptionColumn1(rs.getString("RATIO_1"));
					widgetVb.setDataColumn1(rs.getString("MIN_RANGE1"));
					widgetVb.setDataColumn2(rs.getString("MAX_RANGE1"));
					widgetVb.setCaptionColumn2(rs.getString("RATIO_2"));
					widgetVb.setDataColumn3(rs.getString("MIN_RANGE2"));
					widgetVb.setDataColumn4(rs.getString("MAX_RANGE2"));
					widgetVb.setCaptionColumn3(rs.getString("RATIO_3"));
					widgetVb.setDataColumn5(rs.getString("MIN_RANGE3"));
					widgetVb.setDataColumn6(rs.getString("MAX_RANGE3"));
					widgetVb.setCaptionColumn4(rs.getString("CATEGORY"));
					widgetVb.setCaptionColumn5(rs.getString("MARGIN"));
					return widgetVb;
				}
			};
			Object[] args = {yearMonth.substring(0, 4),countryLeBook};
			logger.error("Start -WidgetRatio");
			logger.error("Sql:"+sql);
			logger.error("args:"+yearMonth.substring(0, 4)+"----"+countryLeBook);
			logger.error("End -WidgetRatio");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRatio2(String countryLeBook) throws DataAccessException {
			    
		String sql="Select "+
			 "Category,'margin' as Margin,"+
				" 0 as min_range1, 60 as max_range1,"+                                                      
			    " -10 as min_range2, 10 as max_range2,"+                                                      
				" -2 as min_range3, 5 as max_range3, "+
				" case when Total_Income=0 then '0' else to_char((Net_Income / Total_Income * 100),'99.99') end RATIO_1,"+    
				" to_char((Total_Income / Total_Asset * -100),'99.99') RATIO_2,"+    
				" to_char((Net_Income / Total_Equity * 100),'99.99') RATIO_3     "+   
				" From    "+
				" (        "+
				" Select    "+
				" Category,   "+ 
			    " Sum(Net_Income) Net_Income,"+    
				" Sum(Total_Income) Total_Income,"+    
				" Sum(Total_Asset) Total_Asset,    "+
				" Sum(Total_Equity) Total_Equity    "+
				" From    "+
				" (        "+
				" Select    "+
			    " 'Ratio Widget' Category,"+    
			    " Sum(Case When T2.FRL_Attribute in ('FA060100','FA060200','FA060400','FA060600') Then Amount Else 0 End) Net_Income,"+    
			    " Sum(Case When T2.FRL_Attribute in ('FA060100','FA060400') Then Amount Else 0 End) Total_Income,    "+
			    " Sum(0) Total_Asset,    "+
			    " Sum(0) Total_Equity    "+
			    " From    "+
			    " Cog_Fin_His_PL T1,    "+
			    " FRL_Narrow T2,    "+
			    " LE_Book T3,    "+
			    " (Select Current_Year_Month || '01' Period from V_Curr_Year_Month) T4"+    
			    " Where    "+
			    " T1.FRL_Line = T2.Source_FRL_Line"+    
			    " And T2.FRL_Attribute in ('FA060100','FA060200','FA060400','FA060600')"+          
			    " And T1.LE_Book = T3.Legal_Vehicle || '-' || T3.Country || '-' || T3.LE_Book"+    
			    " And T1.HDate = T4.Period    "+
			    " And T2.FRL_Attribute_Level = 6"+    
			    " And T2.Source_Bal_Type = 3    "+
			    " And T3.Country ||'-'||T3.LE_Book = ?    "+
			    " Group by     "+
			    " 'Ratio Widget' "+   
			" Union       "+
			" Select    "+
			    " 'Ratio Widget' Category,"+    
			    " Sum(0) Net_Income,    "+
			    " Sum(0) Total_Income,    "+
			    " Sum(Case When T2.FRL_Attribute like 'FA051%' Then Amount Else 0 End) Total_Asset,"+    
			    " Sum(Case When T2.FRL_Attribute = 'FA052040' Then Amount Else 0 End) Total_Equity   "+ 
			    " From    "+
			    " Cog_Fin_His_BS T1,"+    
			    " FRL_Narrow T2,    "+
			    " LE_Book T3,    "+
			    " (Select Current_Year_Month || '01' Period from V_Curr_Year_Month) T4"+    
			    " Where    "+
			    " T1.FRL_Line = T2.Source_FRL_Line"+    
			    " And T1.LE_Book = T3.Legal_Vehicle || '-' || T3.Country || '-' || T3.LE_Book"+    
			    " And T1.HDate = T4.Period    "+
			    " And T2.FRL_Attribute_Level = 5"+    
			    " And T2.Source_Bal_Type = 1    "+
			    " And T3.Country ||'-'||T3.LE_Book = ?  "+
			    " Group by     "+
			    " 'Ratio Widget' "+   
			    " )    "+
			    " Group by"+     
			    " Category  "+  
			    " )";
  
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setCaptionColumn1(rs.getString("RATIO_1"));
					widgetVb.setDataColumn1(rs.getString("MIN_RANGE1"));
					widgetVb.setDataColumn2(rs.getString("MAX_RANGE1"));
					widgetVb.setCaptionColumn2(rs.getString("RATIO_2"));
					widgetVb.setDataColumn3(rs.getString("MIN_RANGE2"));
					widgetVb.setDataColumn4(rs.getString("MAX_RANGE2"));
					widgetVb.setCaptionColumn3(rs.getString("RATIO_3"));
					widgetVb.setDataColumn5(rs.getString("MIN_RANGE3"));
					widgetVb.setDataColumn6(rs.getString("MAX_RANGE3"));
					widgetVb.setCaptionColumn4(rs.getString("CATEGORY"));
					widgetVb.setCaptionColumn5(rs.getString("MARGIN"));
					return widgetVb;
				}
			};
			Object[] args = {countryLeBook, countryLeBook};
			
			logger.error("Start -WidgetRatio2");
			logger.error("Sql:"+sql);
			logger.error("args:"+countryLeBook+"----"+countryLeBook);
			logger.error("End -WidgetRatio2");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetWaterFallRatio(String countryLeBook) throws DataAccessException {
		
		String sql="Select  "        
				  + " 'Waterfall Chart - Company Profit',"        
			      + " trunc(Sum(Case When T3.Mgt_Line = 'G201099' Then PL_Balance Else 0 End),2) Interest_Income,           "
			      + " trunc(Sum(Case When T3.Mgt_Line Between 'G201114' And 'G201160' Then PL_Balance Else 0 End),2) Other_Income,    "
			      + " trunc(Sum(Case When T3.Mgt_Line = 'G201999' Then PL_Balance Else 0 End),2) Total_Income,                     "
			      + " trunc(Sum(Case When T3.Mgt_Line = 'G202099' Then PL_Balance Else 0 End),2) Interest_Expense,                 "
			      + " trunc(Sum(Case When T3.Mgt_Line = 'G202199' Then PL_Balance Else 0 End),2) Direct_Expense,                   "
			      + " trunc(Sum(Case When T3.Mgt_Line = 'G202999' Then PL_Balance Else 0 End),2) Total_Expense,                    "
			      + " trunc(Sum(Case When T3.Mgt_Line in ('G201999', 'G202999') Then PL_Balance Else 0 End),2) Net_Income,         "
			      + " 'Int Inc' COLUMN_1, 'Oth Inc' COLUMN_2, 'Total Income' COLUMN_3, 'Int Exp' COLUMN_4, " 
				  + " 'Direct Exp' COLUMN_5, 'Total Expense' COLUMN_6, 'Net Income' COLUMN_7" 
				  + " From  "    
			      + " Cog_Fin_Mgt_MIS T1,"    
			      + " (Select * from MGT_Expanded Where Mgt_Line_Level = 20 and Bal_Type = 3) T3," 
			      + " (Select Current_Year_Month || '01' End_Period from V_Curr_Year_Month) T5, "    
			      + " LE_Book T6  "   
			      + " Where  "   
			      + " T1.LE_Book = T6.Legal_Vehicle || '-' || T6.Country || '-' || T6.LE_Book "    
			      + " And T1.Period = T5.End_period "     
			      + " And T1.MRL_Line = T3.Source_MRL_Line" 
 			  + " And T1.LE_Book = ? "    
 			  + " And T1.Data_Source = 'A'" 
 			  + " Group by "     
 			  + " 'Waterfall Chart - Company Profit'";
   	

    		RowMapper mapper = new RowMapper() {
    			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
    				ReportStgVb widgetVb = new ReportStgVb();
    				widgetVb.setDataColumn1(rs.getString("INTEREST_INCOME"));
    				widgetVb.setDataColumn2(rs.getString("OTHER_INCOME"));
    				widgetVb.setDataColumn3(rs.getString("TOTAL_INCOME"));
    				widgetVb.setDataColumn4(rs.getString("INTEREST_EXPENSE"));
    				widgetVb.setDataColumn5(rs.getString("DIRECT_EXPENSE"));
    				widgetVb.setDataColumn6(rs.getString("TOTAL_EXPENSE"));
    				widgetVb.setDataColumn7(rs.getString("NET_INCOME"));
    				widgetVb.setCaptionColumn1("Waterfall Chart - Company Profit");
    				widgetVb.setDataColumn8(rs.getString("COLUMN_1"));
    				widgetVb.setDataColumn9(rs.getString("COLUMN_2"));
    				widgetVb.setDataColumn10(rs.getString("COLUMN_3"));
    				widgetVb.setDataColumn11(rs.getString("COLUMN_4"));
    				widgetVb.setDataColumn12(rs.getString("COLUMN_5"));
    				widgetVb.setDataColumn13(rs.getString("COLUMN_6"));
    				widgetVb.setDataColumn14(rs.getString("COLUMN_7"));
    				return widgetVb;
    			}
    		};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -WaterFallRatio");
			logger.error("Sql:"+sql);
			logger.error("args:"+"10100-"+countryLeBook);
			logger.error("End -WaterFallRatio");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	 public List<ReportStgVb> findWidgetTop10Deals(String countryLeBook,String yearMonth,String visionBusinessDay) throws DataAccessException {
		String[] parts = visionBusinessDay.split("/");
		String string2 = parts[1]; // 034556
		visionBusinessDay    =string2;
		int visionMinusBusinessDay1=Integer.parseInt(string2)-1;
		String visionMinusBusinessDay = (visionMinusBusinessDay1<9?"0"+visionMinusBusinessDay1:""+visionMinusBusinessDay1);
	
		String sql="Select"	
				+ " S1.Customer_ID,"
				+ " S1.Contract_ID," 
				+ " S1.Account_Name,"
				+ " S1.Product,"
				+ " S2.Product_Description,"
				+ " S1.Abs_Movement,"
				+ " S1.Movement"
				+ " From"	
				+ " ("	
				+ " Select" 	
				+ " T1.Customer_ID,"
				+ " T1.Contract_ID, "
				+ " T6.Account_Name,"
				+ " T3.Product,"
				+ " Sum(Abs((Balance_"+visionBusinessDay+") - (Balance_"+visionMinusBusinessDay+"))) Abs_Movement,"
				+ " Sum((Balance_"+visionBusinessDay+") - (Balance_"+visionMinusBusinessDay+")) Movement"
				+ " From" 	
				+ " Fin_Dly_Headers T1,"
				+ " Fin_Dly_Balances T2,"
				+ " Fin_Dly_Mappings T3,"
				+ " GL_Codes T4,"
				+ " Currency_Rates_Daily T5,"
				+ " Accounts_Dly T6"
				+ " where "	
				+ " T1.Country = T2.Country"
				+ " And T1.LE_Book = T2.LE_Book"
				+ " And T1.Year_Month = T2.Year_Month"
				+ " And T1.Sequence_FD = T2.Sequence_FD"
				+ " And T2.Country = T3.Country"
				+ " And T2.LE_Book = T3.LE_Book"
			 	+ " And T2.Year_Month = T3.Year_Month"
			 	+ " And T2.Sequence_FD = T3.Sequence_FD"
			 	+ " And T2.Dr_Cr_Bal_Ind = T3.Dr_Cr_Bal_Ind"
			 	+ " And T1.Country = T4.Country"
			 	+ " And T1.LE_Book = T4.LE_Book"
			 	+ " And T1.BS_GL = T4.Vision_GL"
			 	+ " And T1.Country = T5.Country"
			 	+ " And T1.LE_Book = T5.LE_Book"
			 	+ " And T1.Year_Month = T5.Year_Month"
			 	+ " And T1.Currency = T5.Currency"
				+ " And T1.Country = T6.Country"
				+ " And T1.LE_Book = T6.LE_Book"
				+ " And T1.Contract_ID = T6.Account_No"
				+ " And T2.Bal_Type = 51"
	 		  + " And T1.Country ||'-'||T1.LE_Book = ?"   
				+ " And T1.Year_Month = ?"
				+ " And T1.Customer_ID != 'D000'"
				+ " And T1.RECORD_TYPE != 99 "
				+ " And T4.GL_Type in (10,20)"
				+ " And Balance_"+visionBusinessDay+" != Balance_"+visionMinusBusinessDay+""
				+ " Group by "	
				+ " T1.Customer_ID,"
				+ " T1.Contract_ID," 
				+ " T6.Account_Name,"
				+ " T3.Product"
				+ " Having 	"
				+ " Sum(Balance_"+visionBusinessDay+" - Balance_"+visionMinusBusinessDay+") != 0 "
				+ " Order by 5 Desc	"
				+ " ) S1,"	
				+ " Product_Codes S2"	
				+ " Where" 	
				+ " S1.Product = S2.Product"
				+ " And Rownum <= 5";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("CUSTOMER_ID"));
					widgetVb.setDataColumn2(rs.getString("CONTRACT_ID"));
					widgetVb.setDataColumn3(rs.getString("ACCOUNT_NAME"));
					widgetVb.setDataColumn4(rs.getString("PRODUCT"));
					widgetVb.setDataColumn5(rs.getString("PRODUCT_DESCRIPTION"));
					widgetVb.setDataColumn6(rs.getString("ABS_MOVEMENT"));
					widgetVb.setDataColumn7(rs.getString("MOVEMENT"));
					return widgetVb;
				}
			};
			Object[] args = {countryLeBook, yearMonth};
			logger.error("Start -Top10Deals");
			logger.error("Sql:"+sql);
			logger.error("End - Top10Deals");
	  return getJdbcTemplate().query(sql,args, mapper);
	 }


	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDirectExpensesTrendAnalysis(String countryLeBook) throws DataAccessException {
		
		String sql="Select" 
			    +" T4.Data_Source_Desc,"
			    +" To_Date(T1.Period,'YYYYMMDD') Sort_Period,"
			    +" To_Char(To_Date(T1.Period,'YYYYMMDD'),'Mon YYYY') Period,"
			    +" T2.Mgt_Line_Description,"
			    +" round(Sum(PL_Balance)*-1) PL_BALANCE"  
			    +" From "
			    +" Cog_Fin_Mgt_MIS T1,"
			    +" Mgt_Expanded T2,"
			    +" (Select Alpha_Sub_Tab Data_Source, Alpha_SubTab_Description Data_Source_Desc from Alpha_Sub_Tab Where Alpha_Tab = 10) T4,"
			    +" (Select Current_Year_Month Period from V_Curr_Year_Month) T5"
			    +" Where"
			    +" T1.MRL_Line = T2.Source_MRL_Line"
			    +" And T1.Period >= To_Char(Add_Months(To_Date(T5.Period || '01','YYYYMMDD'),-5),'YYYYMM')" 
			    +" And T1.Period <= T5.Period || '01'"
			    +" And T2.Mgt_Line in ('G202120','G202130','G202140','G202145')"
			    +" And T1.Data_Source = T4.Data_Source"
			    +" And T1.Data_Source = 'A'"
			    +" and T2.BAL_TYPE = 3 "
			    +" Group by"
			    +" T4.Data_Source_Desc,"
			    +" To_Date(T1.Period,'YYYYMMDD'),"
			    +" To_Char(To_Date(T1.Period,'YYYYMMDD'),'Mon YYYY'),"
			    +" T2.Mgt_Line_Description"
			    +" Order by 1,2,4";
		

		

			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("DATA_SOURCE_DESC"));
					widgetVb.setDataColumn2(rs.getString("SORT_PERIOD"));
					widgetVb.setDataColumn3(rs.getString("PERIOD"));
					widgetVb.setDataColumn4(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn5(rs.getString("PL_BALANCE"));
					return widgetVb;
				}
			}; 
			  	logger.error("Start -DirectExpensesTrendAnalysis");
				logger.error("Sql:"+sql);
				logger.error("End - DirectExpensesTrendAnalysis");
			return getJdbcTemplate().query(sql, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRevenueTrendAnalysisActualVsBudget(String countryLeBook) throws DataAccessException {
	
		String sql="select Data_Source_Desc,"
				+" Sort_Period,"
				+" Period,"
				+" Mgt_Line_Description,"
				+" round(Sum(PL_Balance)/1) PL_Balance"
				+" from"    
				+" (Select "
				+" T4.Data_Source_Desc,"
				+" To_date(T1.Period,'YYYYMMDD') Sort_Period,"
				+" To_Char(To_Date(T1.Period,'YYYYMMDD'),'Mon YYYY') Period,"
				+" T2.Mgt_Line_Description,"
				+" Sum(PL_Balance)  PL_Balance"
				+" From "
				+" Cog_Fin_Mgt_MIS T1,"
				+" Mgt_Expanded T2,"
				+" (Select Alpha_Sub_Tab Data_Source, Alpha_SubTab_Description Data_Source_Desc from Alpha_Sub_Tab Where Alpha_Tab = 10) T4,"
				+" (Select Current_Year_Month Period from V_Curr_Year_Month) T5"
				+" Where"
				+" T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.Period >= To_Char(Add_Months(To_Date(T5.Period || '01','YYYYMMDD'),-5),'YYYYMM')" 
				+" And T1.Period <= T5.Period || '01'"
				+" And T2.Mgt_Line = 'G201999'"
				+" and t2.mgt_line_level = 20 "
				+" and t2.bal_type = 3 "
				+" And T1.Data_Source = T4.Data_Source"
				+" And T1.Data_Source in ('A','B')"
				+" Group by"
				+" T4.Data_Source_Desc,"
				+" To_date(T1.Period,'YYYYMMDD'),"
				+" To_Char(To_Date(T1.Period,'YYYYMMDD'),'Mon YYYY'),"
				+" T2.Mgt_Line_Description "   
				+" union all "
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),0) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),0),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-1) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-1),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-2) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-2),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-3) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-3),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-4) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-4),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-5) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-5),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Actual' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-5) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-5),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Budget' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),0) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),0),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Budget' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-1) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-1),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Budget' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-2) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-2),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Budget' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-3) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-3),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Budget' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-4) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-4),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month union all"
				+" select 'Budget' Data_Source_Desc,Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-5) Sort_Period,To_Char(Add_Months(To_Date(Current_Year_Month || '01','YYYYMMDD'),-5),'Mon YYYY')  Period,'Total Income' Mgt_Line_Description ,0 PL_Balance from V_Curr_Year_Month"			                  
				+" )"
				+" group by Data_Source_Desc,"
				+" Sort_Period,"
				+" Period,"
				+" Mgt_Line_Description"
				+" Order by 1,2,4";
		
		RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("DATA_SOURCE_DESC"));
					widgetVb.setDataColumn2(rs.getString("SORT_PERIOD"));
					widgetVb.setDataColumn3(rs.getString("PERIOD"));
					widgetVb.setDataColumn4(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn5(rs.getString("PL_Balance"));
					return widgetVb;
				}
			};
			logger.error("Start -RevenueTrendAnalysisActualVsBudget");
			logger.error("Sql:"+sql);
			logger.error("End - RevenueTrendAnalysisActualVsBudget");
		return getJdbcTemplate().query(sql, mapper);
	}

	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownRevenueTrendAnalysisActualVsBudget(String period,String countryLeBook) throws DataAccessException {
		String sql=" Select"  
				     +"  T1.Vision_OUC || '-' || T8.OUC_DESCRIPTION VISION_OUC, "
				     +"  sum(Case when T3.Mgt_Line = 'G201010' AND T1.Data_Source = 'A' then PL_Balance else 0 end) Interest_Income,"
				     +"  sum(Case when T3.Mgt_Line in ('G201020','G201030') AND T1.Data_Source = 'A' then PL_Balance else 0 end) FEE_COMM_Income,"
				     +"  sum(Case when T3.Mgt_Line in ('G201040','G201050','G201060') AND T1.Data_Source = 'A' then PL_Balance else 0 end) Other_Income, "
				     +"  sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'A' then PL_Balance else 0 end) Total_Income_ACT, "
				     +"  sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'B' then PL_Balance else 0 end) Total_Income_BUD, "
				     +"  sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'A' then PL_BALANCE when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'B' then "
				     +"  -(PL_BALANCE) else 0 end) Variance, "
				     +"  (sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'A' then PL_BALANCE when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'B' then "
				     +"  -(PL_BALANCE) else 0 end)/sum(Case when T3.Mgt_Line = 'G201999' AND T1.Data_Source = 'A' then PL_Balance else 0 end))*100 Variance_Percentage "
				     +" From  "
				     +"   Cog_Fin_Mgt_MIS T1, "
				     +"   (Select * from MGT_Expanded Where Mgt_Line in ('G201010','G201020','G201030','G201040','G201050','G201060','G201999') and mgt_line_level = 20 and Bal_Type=3) T3,"
				     +"   OUC_CODES T8 "
				     +"  Where T1.Period = '"+period+"' "  
				     +"    And T1.LE_Book = '10100-"+countryLeBook+"' " 
				     +"    And T1.MRL_Line = T3.Source_MRL_Line "
				     +"    And T1.Data_Source in ('A','B')"
				     +"    AND T1.Vision_OUC = T8.Vision_OUC "
				     +"    AND Substr(T1.LE_BOOK,1,5) = T8.Legal_vehicle "
				     +"  Group by "
				     +"  T1.Vision_OUC || '-' || T8.OUC_DESCRIPTION "
				     +"  Order by 1 ";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("Interest_Income"));
					widgetVb.setDataColumn3(rs.getString("FEE_COMM_Income"));
					widgetVb.setDataColumn4(rs.getString("Other_Income"));
					widgetVb.setDataColumn5(rs.getString("Total_Income_ACT"));
					widgetVb.setDataColumn6(rs.getString("Total_Income_BUD"));
					widgetVb.setDataColumn7(rs.getString("VARIANCE"));
					widgetVb.setDataColumn8(rs.getString("Variance_Percentage"));
					return widgetVb;
				}
			};
			logger.error("Start -DrillDownRevenueTrendAnalysisActualVsBudget");
			logger.error("Sql:"+sql);
			logger.error("args:"+period);
			logger.error("End - DrillDownRevenueTrendAnalysisActualVsBudget");
		 return getJdbcTemplate().query(sql, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRevenueVsExpenseTrendAnalysis() throws DataAccessException {
		
		String sql="Select" 
				+" T4.Data_Source_Desc,"
				+" To_Date(T1.Period,'YYYYMMDD') Sort_Period,"
				+" To_Char(To_Date(T1.Period,'YYYYMMDD'),'Mon YYYY') Period,"
				+" T2.Mgt_Line_Description,"
				+" ABS(round(Sum(PL_Balance))) PL_Balance"
				+" From "
				+" Cog_Fin_Mgt_MIS T1,"
				+" Mgt_Expanded T2,"
				+" (Select Alpha_Sub_Tab Data_Source, Alpha_SubTab_Description Data_Source_Desc from Alpha_Sub_Tab Where Alpha_Tab = 10) T4,"
				+" (Select Current_Year_Month Period from V_Curr_Year_Month) T5"
				+" Where"
				+" T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.Period >= To_Char(Add_Months(To_Date(T5.Period || '01','YYYYMMDD'),-5),'YYYYMM')" 
				+" And T1.Period <= T5.Period || '01'"
				+" And T2.Mgt_Line in ('G201999','G202999')"
				+" And T1.Data_Source = T4.Data_Source"
				+" And T1.Data_Source = 'A'"
				+" AND T2.SOURCE_BAL_TYPE=3"	
				+" Group by"
				+" T4.Data_Source_Desc,"
				+" To_Date(T1.Period,'YYYYMMDD'),"
				+" To_Char(To_Date(T1.Period,'YYYYMMDD'),'Mon YYYY'),"
				+" T2.Mgt_Line_Description"
				+" Order by 1,2,4";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("DATA_SOURCE_DESC"));
					widgetVb.setDataColumn2(rs.getString("SORT_PERIOD"));
					widgetVb.setDataColumn3(rs.getString("PERIOD"));
					widgetVb.setDataColumn4(rs.getString("MGT_LINE_DESCRIPTION"));
					widgetVb.setDataColumn5(rs.getString("PL_Balance"));
					return widgetVb;
				}
			};
			logger.error("Start -RevenueVsExpenseTrendAnalysis");
			logger.error("Sql:"+sql);
			logger.error("End - RevenueVsExpenseTrendAnalysis");
		return getJdbcTemplate().query(sql, mapper);
	}
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownRevenueVsExpenseTrendAnalysis(String period) throws DataAccessException {
	
		String sql="Select "                                                                                                                                                  
	              +"   T1.VISION_OUC,"                                                                                                                       
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line = 'G201010' then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Interest_Income,"                                                    
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line in ('G201020','G201030') then PL_Balance else 0 end)/ 1000, '999,999,990.90')) FEE_COMM_Income,"                                       
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line in ('G201040','G201050','G201060') then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Other_Income,"                                
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line = 'G201999' then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Total_Income,"                                                       
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line = 'G202010' then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Interest_Exp,"                                                       
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line = 'G202899' then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Direct_Exp,"                                                         
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line = 'G202050' then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Allocations,"                                                        
	              +"  trim(TO_CHAR (sum(Case when T2.Mgt_Line = 'G202999' then PL_Balance else 0 end)/ 1000, '999,999,990.90')) Total_Exp,"                                                          
	              +" TRIM(TO_CHAR((sum(Case when T2.Mgt_Line = 'G201999' then PL_Balance else 0 end)/"                                                                    
	               +" (case when sum(Case when T2.Mgt_Line = 'G202999' then PL_Balance else 0 end) =0 then 1 else"                                                       
	               +" sum(Case when T2.Mgt_Line = 'G202999' then PL_Balance else 0 end) end ) ),'999,999,990.90')) INC_Vs_EXP"                                                               
	                            +"  From "                                                                                                                                
				               +"  Cog_Fin_Mgt_MIS T1,"                                                                                                                  
				               +"  Mgt_Expanded T2,"                                                                                                                     
				               +"  (Select Alpha_Sub_Tab Data_Source, Alpha_SubTab_Description Data_Source_Desc from Alpha_Sub_Tab Where Alpha_Tab = 10) T4"             
				               +"  Where"                                                                                                                                
				               +"  T1.MRL_Line = T2.Source_MRL_Line"                                                                                                     
				               +"  And T1.Period = '"+period+"' "                                                                                                        
				               +"  And T2.Mgt_Line in ('G201010','G201020','G201040','G201030','G201050','G201060','G201999','G202010','G202899','G202050','G202999')"   
				  +" And T1.Data_Source = T4.Data_Source"                                                                                                              
				  +" And T1.Data_Source = 'A'"                                                                                                                         
				  +" AND T2.SOURCE_BAL_TYPE=3 "                                                                                                                        
				  +" Group by T1.VISION_OUC"                                                                                                                           
				  +" having (abs(sum(Case when T2.Mgt_Line = 'G202999' then PL_Balance else 0 end))+"                                                        
	              +" sum(Case when T2.Mgt_Line = 'G201999' then PL_Balance else 0 end) ) >1";
			
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("Interest_Income"));
					widgetVb.setDataColumn3(rs.getString("FEE_COMM_Income"));
					widgetVb.setDataColumn4(rs.getString("Other_Income"));
					widgetVb.setDataColumn5(rs.getString("Total_Income"));
					widgetVb.setDataColumn6(rs.getString("Interest_Exp"));
					widgetVb.setDataColumn7(rs.getString("Direct_Exp"));
					widgetVb.setDataColumn8(rs.getString("Allocations"));
					widgetVb.setDataColumn9(rs.getString("Total_Exp"));
					widgetVb.setDataColumn10(rs.getString("INC_Vs_EXP"));
					return widgetVb;
				}
			};
			logger.error("Start -DrillDownRevenueVsExpenseTrendAnalysis");
			logger.error("Sql:"+sql);
			logger.error("args:"+period);
			logger.error("End - DrillDownRevenueVsExpenseTrendAnalysis");
		return getJdbcTemplate().query(sql, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDailyBalanceSheet(String countryLeBook,String yearMonth) throws DataAccessException {
		String sql="Select" 
				+" FRL_Category,"
				+" FRL_Description,"
				+" To_Char(Balance_LCY0/1000000,'999,999,990.99') Today,"    
				+" To_Char(Balance_LCY1/1000000,'999,999,990.99') Yesterday,"
				+" To_Char(case when Balance_LCY0=0 then 0 else (Balance_LCY0 - Balance_LCY1)/Balance_LCY0 * 100 end,'990.99' ) Varriance,"
				+" To_CHAR(Business_Date,'DD-Mon-RRRR') Today_date,"
				+" To_CHAR(Business_Date-1,'DD-Mon-RRRR') Yesterday_date"
				+" From"
				+" ("
				+" Select"            
				+" CASE WHEN FRL_ATTRIBUTE_05 IN ('FA051010') THEN 1"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051020','FA051030','FA051040') THEN 2"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051050','FA051060') THEN 3"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051070','FA051080','FA051090','FA051100') THEN 4"            
				+" When T5.FRL_Line in ('F1999999') Then 5"
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052010') THEN 7"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052020') THEN 8"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052040') THEN 9"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052030','FA052035','FA053030') THEN 10"            
				+" When T5.FRL_Line in ('F3999999','F9110999') Then 11"
				+" END FRL_CATEGORY,"            
				+" CASE WHEN FRL_ATTRIBUTE_05 IN ('FA051010') THEN 'Cash And Bank Balances'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051020','FA051030','FA051040') THEN 'Investment Securities'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051050','FA051060') THEN 'Gross Advances & Impairment'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051070','FA051080','FA051090','FA051100') THEN 'Other Assets'"            
				+" When T5.FRL_Line in ('F1999999') Then 'Total Assets'"
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052010') THEN 'Customer Deposits'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052020') THEN 'Borrowings'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052040') THEN 'Equity'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052030','FA052035','FA053030') THEN 'Other Liabilities'"             
				+" When T5.FRL_Line in ('F3999999','F9110999') Then 'Total Liabilities'"
				+" END FRL_DESCRIPTION,"        
				+" SUM(Case When Period = To_Char(Business_Date,'YYYYMMDD') Then Amount Else 0 End) Balance_Lcy0,"            
				+" SUM(Case When Period = To_Char(Business_Date-1,'YYYYMMDD') Then Amount Else 0 End) Balance_Lcy1"            
				+" From "           
				+" Cog_Fin_Dly_BS T1,"            
				+" Vision_Business_Day T2,"
				+" (Select * from FRL_Expanded Where FRL_ATTRIBUTE_05 NOT IN ('FA050000','FA053010','FA053020') OR FRL_Line in ('F1999999','F3999999','F9110999')) T5"            
				+" Where"            
				+" T1.Frl_Line = T5.Source_Frl_Line"            
				+" And T5.SOURCE_BAL_TYPE = 1" 
				+" And T2.Country ||'-'||T2.LE_Book = ?"   
				+" AND T1.LE_BOOK = ? "           
				+" AND T1.Period in (To_Char(Business_Date,'YYYYMMDD'),To_Char(Business_Date-1,'YYYYMMDD'))"            
				+" AND (T5.FRL_ATTRIBUTE_05 NOT IN ('FA050000','FA053010','FA053020') OR T5.FRL_Line in ('F1999999','F3999999','F9110999'))"            
				+" GROUP BY"            
				+" CASE WHEN FRL_ATTRIBUTE_05 IN ('FA051010') THEN 1"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051020','FA051030','FA051040') THEN 2"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051050','FA051060') THEN 3"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051070','FA051080','FA051090','FA051100') THEN 4"            
				+" When T5.FRL_Line in ('F1999999') Then 5"
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052010') THEN 7"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052020') THEN 8 "           
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052040') THEN 9"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052030','FA052035','FA053030') THEN 10"            
				+" When T5.FRL_Line in ('F3999999','F9110999') Then 11"
				+" END,"            
				+" CASE WHEN FRL_ATTRIBUTE_05 IN ('FA051010') THEN 'Cash And Bank Balances' "           
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051020','FA051030','FA051040') THEN 'Investment Securities'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051050','FA051060') THEN 'Gross Advances & Impairment'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA051070','FA051080','FA051090','FA051100') THEN 'Other Assets'"            
				+" When T5.FRL_Line in ('F1999999') Then 'Total Assets'"
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052010') THEN 'Customer Deposits'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052020') THEN 'Borrowings'"            
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052040') THEN 'Equity' "           
				+" WHEN FRL_ATTRIBUTE_05 IN ('FA052030','FA052035','FA053030') THEN 'Other Liabilities'"             
				+" When T5.FRL_Line in ('F3999999','F9110999') Then 'Total Liabilities'"
				+" END"
				+" Order by 1"            
				+" ) T1, VISION_BUSINESS_DAY T2 WHERE T2.Country ||'-'||T2.LE_Book = ?";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("FRL_CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("FRL_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("TODAY"));
					widgetVb.setDataColumn4(rs.getString("YESTERDAY"));
					widgetVb.setDataColumn5(rs.getString("VARRIANCE"));
					widgetVb.setDataColumn6(rs.getString("TODAY_DATE"));
					widgetVb.setDataColumn7(rs.getString("YESTERDAY_DATE"));
					return widgetVb;
				}
			};
			Object[] args = {countryLeBook, "10100-"+countryLeBook,countryLeBook};
			logger.error("Start -DailyBalanceSheet");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - DailyBalanceSheet");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownDailyBalanceSheet(String countryLeBook,String yearMonth,String frlAttr) throws DataAccessException {
		
		String sql="Select  FRL_LINE_BS, VISION_OUC,TRAN_CCY, trim(To_Char(Balance_LCY0/1000,'999,999,990.90')) Today, "
				+" trim(To_Char(Balance_LCY1/1000,'999,999,990.90')) Yesterday,"
				+" case when Balance_LCY0=0 then '0' else trim(To_Char((Balance_LCY0 - Balance_LCY1)/Balance_LCY0 * 100,'990.90')) end Varriance,"
				+" To_CHAR(Business_Date,'DD-Mon-RRRR') Today_date, To_CHAR(Business_Date-1,'DD-Mon-RRRR') Yesterday_date From "
				+" (  Select  t1.FRL_LINE||' '||t1.FRL_DESCRIPTION FRL_LINE_BS,  T1.VISION_OUC VISION_OUC,TRAN_CCY,"
				+" SUM(Case When Period = To_Char(Business_Date,'YYYYMMDD') Then Amount Else 0 End) Balance_Lcy0, "
				+" SUM(Case When Period = To_Char(Business_Date-1,'YYYYMMDD') Then Amount Else 0 End) Balance_Lcy1"
				+" From             Cog_Fin_Dly_BS T1,"
				+" Vision_Business_Day T2, "
				+" (Select * from FRL_Expanded Where FRL_ATTRIBUTE_05 NOT IN ('FA050000','FA053010','FA053020') OR FRL_Line in ('F1999999','F3999999','F9110999')) T5" 
				+" Where  T1.Frl_Line = T5.Source_Frl_Line  "
				+" And T5.SOURCE_BAL_TYPE = 1 "
				+" And T2.Country ||'-'||T2.LE_Book = ?"  
				+" AND T1.LE_BOOK = ?"  
				+" ANd t5.FRL_ATTRIBUTE_05  IN ("+frlAttr+")"
				+" AND T1.Period in (To_Char(Business_Date,'YYYYMMDD'),To_Char(Business_Date-1,'YYYYMMDD'))" 
				+" AND (T5.FRL_ATTRIBUTE_05 NOT IN ('FA050000','FA053010','FA053020') OR T5.FRL_Line in ('F1999999','F3999999','F9110999'))" 
				+" GROUP BY            "
				+" t1.FRL_LINE||' '||t1.FRL_DESCRIPTION ,"  
				+" T1.VISION_OUC ,TRAN_CCY"
				+" Order by 1 ) T1, VISION_BUSINESS_DAY T2 WHERE"             
				+" T2.Country ||'-'||T2.LE_Book = ?";           
			
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("FRL_LINE_BS"));
					widgetVb.setDataColumn2(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn8(rs.getString("TRAN_CCY"));
					widgetVb.setDataColumn3(rs.getString("TODAY"));
					widgetVb.setDataColumn4(rs.getString("YESTERDAY"));
					widgetVb.setDataColumn5(rs.getString("VARRIANCE"));
					widgetVb.setDataColumn6(rs.getString("TODAY_DATE"));
					widgetVb.setDataColumn7(rs.getString("YESTERDAY_DATE"));
					return widgetVb;
				}
			};
			Object[] args = {countryLeBook,"10100-"+countryLeBook,countryLeBook};
			logger.error("Start -DrillDownDailyBalanceSheet");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - DrillDownDailyBalanceSheet");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetExpAnalysis(String countryLeBook,String yearMonth) throws DataAccessException {
		String sql = "Select     "
				+" Category,    "
				+"                       TO_CHAR(Sum(MTD_Income)/1000,'999,999,999,999,990') MTD,    "
				+"                       TO_CHAR(Sum(Forecast_Income)/1000,'999,999,999,999,990') Forecast,    "
				+"                       TO_CHAR(Sum(MTD_Income - Forecast_Income)/1000,'999,999,999,999,990') Variance,"
				+"                       CASE WHEN  SORT_ORDER > 5 THEN "
				+"          (TO_CHAR(((Sum(MTD_Income - Forecast_Income)/1000)/(Sum(Forecast_Income)/1000)*-100),'990.99')||'%')"
				+"         ELSE  (TO_CHAR(((Sum(MTD_Income - Forecast_Income)/1000)/(Sum(Forecast_Income)/1000)*100),'990.99')||'%') END Variance1"
				+" From        "
				+" (        "
				+" Select        "
				+"       Case When T5.Mgt_Line in   ('G201099')           Then 'Interest Income'     "
				+"              When T5.Mgt_Line in ('G201120','G201130') Then 'Fees & Commission' "
				+"              When T5.Mgt_Line in ('G201140','G201150') Then 'Fx & Trading Inc' "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')           Then 'Other Income' "
				+"              When T5.Mgt_Line in ('G201999')           Then 'Total Income' "
				+"              When T5.Mgt_Line in ('G202099')           Then 'Interest Expense' "
				+"              When T5.Mgt_Line in ('G202120')           Then 'Staff Expense' "
				+"              When T5.Mgt_Line in ('G202130')           Then 'Premises Expense' "
				+"              When T5.Mgt_Line in ('G202140','G202145') Then 'Operating Expense' "
				+"              When T5.Mgt_Line in ('G202999')           Then 'Total Expense' "
				+"       End Category,     "
				+"       Case When T5.Mgt_Line in   ('G201099')            Then 1     "
				+"              When T5.Mgt_Line in ('G201120','G201130')  Then 2 "
				+"              When T5.Mgt_Line in ('G201140','G201150')  Then 3 "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')            Then 4 "
				+"              When T5.Mgt_Line in ('G201999')            Then 5 "
				+"              When T5.Mgt_Line in ('G202099')            Then 6 "
				+"              When T5.Mgt_Line in ('G202120')            Then 7 "
				+"              When T5.Mgt_Line in ('G202130')            Then 8 "
				+"              When T5.Mgt_Line in ('G202140','G202145')  Then 9 "
				+"              When T5.Mgt_Line in ('G202999')            Then 10 "
				+"       End SORT_ORDER,         "
				+"       Sum(PL) MTD_Income,    "
				+"       0 Forecast_Income    "
				+" From        "
				+"     Cog_Fin_Dly_MIS T1,   "
				+"     LE_Book T2,"
				+"     Vision_Business_Day T3,"
				+"     (Select * from Mgt_Expanded Where Source_Bal_Type=3 and Mgt_Line_Level=20 and Mgt_Line in ('G201099','G201120','G201130','G201140','G201150','G201160','G201114','G201115','G201999','G202099','G202120','G202130','G202140','G202145','G202999')) T5    "
				+" Where        "
				+"      T1.LE_Book = T2.Legal_Vehicle || '-' || T2.Country || '-' || T2.LE_Book    "
				+"      And T2.Country = T3.Country        "
				+"      And T2.Le_Book = T3.Le_Book        "
				+"      And T1.Period >= To_Char(T3.Business_Date,'YYYYMM') || '01'"
				+"      And T1.Period <= To_Char(T3.Business_Date,'YYYYMMDD')"
				+"      And T1.MRL_Line = T5.Source_MRL_Line        "
				+"      And T1.Le_Book = '10100-"+countryLeBook+"'"
				+" Group by        "
				+"       Case When T5.Mgt_Line in   ('G201099')           Then 'Interest Income'     "
				+"              When T5.Mgt_Line in ('G201120','G201130') Then 'Fees & Commission' "
				+"              When T5.Mgt_Line in ('G201140','G201150') Then 'Fx & Trading Inc' "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')           Then 'Other Income' "
				+"              When T5.Mgt_Line in ('G201999')           Then 'Total Income' "
				+"              When T5.Mgt_Line in ('G202099')           Then 'Interest Expense' "
				+"              When T5.Mgt_Line in ('G202120')           Then 'Staff Expense' "
				+"              When T5.Mgt_Line in ('G202130')           Then 'Premises Expense' "
				+"              When T5.Mgt_Line in ('G202140','G202145') Then 'Operating Expense' "
				+"              When T5.Mgt_Line in ('G202999')           Then 'Total Expense' "
				+"       End ,     "
				+"       Case When T5.Mgt_Line in   ('G201099')            Then 1     "
				+"              When T5.Mgt_Line in ('G201120','G201130')  Then 2 "
				+"              When T5.Mgt_Line in ('G201140','G201150')  Then 3 "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')            Then 4 "
				+"              When T5.Mgt_Line in ('G201999')            Then 5 "
				+"              When T5.Mgt_Line in ('G202099')            Then 6 "
				+"              When T5.Mgt_Line in ('G202120')            Then 7 "
				+"              When T5.Mgt_Line in ('G202130')            Then 8 "
				+"              When T5.Mgt_Line in ('G202140','G202145')  Then 9 "
				+"              When T5.Mgt_Line in ('G202999')            Then 10 "
				+"       End "
				+" Union      "
				+" Select        "
				+"       Case When T5.Mgt_Line in   ('G201099')           Then 'Interest Income'     "
				+"              When T5.Mgt_Line in ('G201120','G201130') Then 'Fees & Commission' "
				+"              When T5.Mgt_Line in ('G201140','G201150') Then 'Fx & Trading Inc' "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')           Then 'Other Income' "
				+"              When T5.Mgt_Line in ('G201999')           Then 'Total Income' "
				+"              When T5.Mgt_Line in ('G202099')           Then 'Interest Expense' "
				+"              When T5.Mgt_Line in ('G202120')           Then 'Staff Expense' "
				+"              When T5.Mgt_Line in ('G202130')           Then 'Premises Expense' "
				+"              When T5.Mgt_Line in ('G202140','G202145') Then 'Operating Expense' "
				+"              When T5.Mgt_Line in ('G202999')           Then 'Total Expense' "
				+"       End Category,     "
				+"       Case When T5.Mgt_Line in   ('G201099')            Then 1     "
				+"              When T5.Mgt_Line in ('G201120','G201130')  Then 2 "
				+"              When T5.Mgt_Line in ('G201140','G201150')  Then 3 "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')            Then 4 "
				+"              When T5.Mgt_Line in ('G201999')            Then 5 "
				+"              When T5.Mgt_Line in ('G202099')            Then 6 "
				+"              When T5.Mgt_Line in ('G202120')            Then 7 "
				+"              When T5.Mgt_Line in ('G202130')            Then 8 "
				+"              When T5.Mgt_Line in ('G202140','G202145')  Then 9 "
				+"              When T5.Mgt_Line in ('G202999')            Then 10 "
				+"       End SORT_ORDER,         "
				+"       0 MTD,        "
				+"       Sum(PL_Balance) Forecast            "
				+" From        "
				+"      Cog_Fin_Mgt_MIS T1,"
				+"     (Select Current_Year_Month from V_CURR_YEAR_MONTH) T2,"
				+"     (Select * from Mgt_Expanded Where Source_Bal_Type=3 and Mgt_Line_Level=20 and Mgt_Line in ('G201099','G201120','G201130','G201140','G201150','G201160','G201114','G201115','G201999','G202099','G202120','G202130','G202140','G202145','G202999')) T5    "
				+" Where        "
				+"       T1.Period = To_Char(T2.Current_Year_Month)||'01'       "
				+"       And T1.Data_Source = 'B'        "
				+"       And T1.Le_Book = '10100-"+countryLeBook+"'"
				+"       And T1.MRL_Line = T5.Source_MRL_Line        "
				+" Group by        "
				+"       Case When T5.Mgt_Line in   ('G201099')           Then 'Interest Income'     "
				+"              When T5.Mgt_Line in ('G201120','G201130') Then 'Fees & Commission' "
				+"              When T5.Mgt_Line in ('G201140','G201150') Then 'Fx & Trading Inc' "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')           Then 'Other Income' "
				+"              When T5.Mgt_Line in ('G201999')           Then 'Total Income' "
				+"              When T5.Mgt_Line in ('G202099')           Then 'Interest Expense' "
				+"              When T5.Mgt_Line in ('G202120')           Then 'Staff Expense' "
				+"              When T5.Mgt_Line in ('G202130')           Then 'Premises Expense' "
				+"              When T5.Mgt_Line in ('G202140','G202145') Then 'Operating Expense' "
				+"              When T5.Mgt_Line in ('G202999')           Then 'Total Expense' "
				+"       End ,     "
				+"       Case When T5.Mgt_Line in   ('G201099')            Then 1     "
				+"              When T5.Mgt_Line in ('G201120','G201130')  Then 2 "
				+"              When T5.Mgt_Line in ('G201140','G201150')  Then 3 "
				+"              When T5.Mgt_Line in ('G201160','G201114','G201115')            Then 4 "
				+"              When T5.Mgt_Line in ('G201999')            Then 5 "
				+"              When T5.Mgt_Line in ('G202099')            Then 6 "
				+"              When T5.Mgt_Line in ('G202120')            Then 7 "
				+"              When T5.Mgt_Line in ('G202130')            Then 8 "
				+"              When T5.Mgt_Line in ('G202140','G202145')  Then 9 "
				+"              When T5.Mgt_Line in ('G202999')            Then 10 "
				+"       End "
				+" ) S1         "
				+" Group by Category,SORT_ORDER order by  SORT_ORDER        ";
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("MTD"));
					widgetVb.setDataColumn3(rs.getString("FORECAST"));
					widgetVb.setDataColumn4(rs.getString("VARIANCE"));
					widgetVb.setDataColumn5(rs.getString("VARIANCE1"));
					return widgetVb;
				}
			};
			Object[] args = {countryLeBook,yearMonth,yearMonth.substring(0, 4),countryLeBook};  	   
			logger.error("Start -WidgetExpAnalysis");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - WidgetExpAnalysis");
		return getJdbcTemplate().query(sql, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownExpAnalysis(String countryLeBook,String yearMonth,String mgtLine) throws DataAccessException {
		String sql = " Select        "
				+"       OUC_Description VISION_OUC,    "
				+"       TO_CHAR(Sum(MTD_Income),'999,999,999,999,990.90') MTD,    "
				+"       TO_CHAR(Sum(Forecast_Income),'999,999,999,999,990.90') Forecast,    "
				+"       TO_CHAR(Sum(MTD_Income - Forecast_Income),'999,999,999,999,990.90') Variance ,"
				+"       TRIM(CASE WHEN Sum(MTD_Income)=0 OR Sum(Forecast_Income)=0 THEN '0.00%' ELSE"
				+"       (TO_CHAR(((Sum(MTD_Income - Forecast_Income))/(Sum(Forecast_Income))*100),'9,990.99')||'%') END) Variance1   "
				+" From        "
				+" (        "
				+" Select        "
				+"     OUC_Description,"
				+"     Sum(PL) MTD_Income,    "
				+"     0 Forecast_Income    "
				+" From        "
				+"     Cog_Fin_Dly_MIS T1,   "
				+"     LE_Book T2,"
				+"     Vision_Business_Day T3,"
				+"     (Select * from Mgt_Expanded Where Source_Bal_Type=3 and Mgt_Line_Level=20 and Mgt_Line in("+mgtLine+")) T5    "
				+" Where        "
				+"      T1.LE_Book = T2.Legal_Vehicle || '-' || T2.Country || '-' || T2.LE_Book    "
				+"      And T2.Country = T3.Country        "
				+"      And T2.Le_Book = T3.Le_Book        "
				+"      And T1.Period >= To_Char(T3.Business_Date,'YYYYMM') || '01'"
				+"      And T1.Period <= To_Char(T3.Business_Date,'YYYYMMDD')"
				+"      And T1.MRL_Line = T5.Source_MRL_Line        "
				+"      And T1.Le_Book = '10100-"+countryLeBook+"'"
				+" Group by        "
				+"     OUC_Description"
				+" Union      "
				+" Select        "
				+"     T1.Vision_OUC || ' - ' || T3.OUC_Description OUC_Description,"
				+"     0 MTD,        "
				+"     Sum(PL_Balance) Forecast            "
				+" From        "
				+"     Cog_Fin_Mgt_MIS T1,"
				+"     OUC_Codes T3,"
				+"     (Select Current_Year_Month from V_CURR_YEAR_MONTH) T2,"
				+"     (Select * from Mgt_Expanded Where Source_Bal_Type=3 and Mgt_Line_Level=20 and Mgt_Line in ("+mgtLine+")) T5    "
				+" Where        "
				+"       T1.Period = To_Char(T2.Current_Year_Month)||'01'       "
				+"       And T1.Vision_OUC = T3.Vision_OUC"
				+"       And T1.Data_Source = 'B'        "
				+"       And T1.Le_Book = '10100-"+countryLeBook+"'"
				+"       And T1.MRL_Line = T5.Source_MRL_Line        "
				+" Group by        "
				+"     T1.Vision_OUC || ' - ' || T3.OUC_Description"
				+" ) S1        "
				+" Group by OUC_Description ORDER BY 1";
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("MTD"));
					widgetVb.setDataColumn4(rs.getString("FORECAST"));
					widgetVb.setDataColumn5(rs.getString("VARIANCE"));
					widgetVb.setDataColumn3(rs.getString("Variance1"));
					return widgetVb;
				}
			};
			logger.error("Start -DrillDownExpAnalysis");
			logger.error("Sql:"+sql);
			logger.error("End - DrillDownExpAnalysis");
		return getJdbcTemplate().query(sql, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetBranchEfficiency(String countryLeBook) throws DataAccessException {
	
		String sql="Select * From "
				+" ( "
				+" Select "    
				+" Vision_OUC, "
				+" OUC_Description, "
				+" TO_CHAR(Direct_Exp / (Case When Net_Income = 0 Then 1 Else Net_Income End) * 100,'990.99' ) Efficiency1,"
				+" Direct_Exp / (Case When Net_Income = 0 Then 1 Else Net_Income End) * 100 Efficiency"
				+" From "      
				+" ( "    
				+" Select "    
				+" T1.Vision_OUC,"
				+" T3.OUC_Description,"
				+" Sum(Case When T2.Mgt_Line = 'G202199' Then PL_Balance *-1 Else 0 End) Direct_Exp,"
				+" Sum(Case When T2.Mgt_Line = 'G203999' Then PL_Balance + Pool_Balance Else 0 End) Net_Income"
				+" From "   
				+" Cog_Fin_Mgt_MIS T1,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G202199','G203999') and Bal_Type in (3,4)) T2,"
				+" OUC_Codes T3,"
				+" (Select * from V_Curr_Year_Month) T4,"
				+" LE_Book T5"
				+" Where "   
				+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
				+" And T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.LE_Book = ?"
				+" And T1.Period >= T4.Current_Year_Month || '01'" 
				+" And T1.Vision_OUC = T3.Vision_OUC"
				+" Group by"     
				+" T1.Vision_OUC,"
				+" T3.OUC_Description"
				+" )"
				+" Order by 3" 
				+" )"
				+" Where "
				+" Efficiency > 0 And Rownum <= 10"
				+" Order by 3 desc";
			
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("OUC_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("EFFICIENCY1"));
					return widgetVb;
				}
			};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -BranchEfficiency");
			logger.error("Sql:"+sql);
			logger.error("End - BranchEfficiency");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetLoanAnalysis(String countryLeBook) throws DataAccessException {
	
		String sql="Select "
				+" 1 SORT_ORDER,"
				+" 'Active Customers (Count)' Category,"
			    +" To_Char(Count(0),'999,999,999,999') Amount"
			    +" From "
			    +" Customers_Dly T1"
			    +" Where "
			    +" T1.Customer_Status = 0"
				+" And T1.Country ||'-'||T1.LE_Book = ?"   
			    +" Union"
			    +" Select "
			    +" 2 SORT_ORDER,"
			    +" 'Outstanding Loans (Count)' Category,"
			    +" To_Char(Count(T1.Contract_ID),'999,999,999,999') Amount"
			    +" From "
			    +" Fin_Dly_Headers T1,"
			    +" GL_Codes T6,"
			    +" Vision_Business_Day T5"
			    +" Where "
			    +" T1.Year_Month = To_Char(T5.Business_Date,'YYYYMM')" 
			    +" And T1.Country = T5.Country"
			    +" And T1.LE_Book = T5.LE_Book"
			    +" And T1.Country = T6.Country"
			    +" And T1.LE_Book = T6.LE_Book "
			    +" And T1.BS_GL = T6.Vision_GL"
					+" And T1.Country ||'-'||T1.LE_Book = ?"   
			    +" And T1.PL_GL = '0'"
			    +" And T6.GL_Type = 10"
			    +" And T1.Source_ID in (7,8)"
			    +" Union"
			    +" Select"
			    +" 3 SORT_ORDER," 
			    +" 'Outstanding Loans (Amount)' Category,"
			    +" To_Char(Sum(T1.Amount*-1/1000000),'999,999,999,999') Amount"
			    +" From "
			    +" Cog_Fin_Dly_BS T1," 
			    +" FRL_Lines T2,"
			    +" GL_Codes T3,"
			    +" LE_Book T4,"
			    +" Vision_Business_Day T5"
			    +" Where "
			    +" T1.LE_Book = T4.Legal_Vehicle || '-' || T4.Country || '-' || T4.LE_Book"
			    +" And T1.Period = To_Char(T5.Business_Date,'YYYYMMDD') "
			    +" And T1.FRL_Line = T2.FRL_Line"
			    +" And T3.Country = T4.Country"
			    +" And T3.LE_Book = T4.LE_Book"
			    +" And T5.Country = T4.Country"
			    +" And T5.LE_Book = T4.LE_Book "
			    +" And T3.Vision_GL = T1.Vision_GL"
			    +" And T2.FRL_Attribute_05 = 'FA051050'"
				+" And T4.Country ||'-'||T4.LE_Book = ?"   
			    +" And T3.GL_Type = 10"
			    +" Union"
			    +" Select" 
			    +" 4 SORT_ORDER,"
			    +" 'Loans Disbursed  (Count)' Category,"
			    +" To_Char(Count(Contract_id),'999,999,999,999') Amount"
			    +" From "
			    +" Contracts T1,"
			    +" Vision_Business_Day T3"
			    +" Where"
			    +"  To_Char(Start_Date,'YYYYMM') = To_Char(T3.Business_Date,'YYYYMM')  "
			    +" And T1.Country = T3.Country"
			    +" And T1.LE_Book = T3.LE_Book"
				+" And T1.Country ||'-'||T1.LE_Book = ?"   
				+" And T1.Source_id in (7,8) "
			    +" Union"
			    +" Select"
			    +" 5 SORT_ORDER, "
			    +" 'Loans Disbursed  (Amount)' Category,"
			    +" To_Char(Sum(Principal_Amount/1000000),'999,999,999,999') Amount"
			    +" From "
			    +" Contracts T1,"
			    +" Vision_Business_Day T3"
			    +" Where"
			    +"     To_Char(Start_Date,'YYYYMM') = To_Char(T3.Business_Date,'YYYYMM')  "
			    +" And T1.Country = T3.Country"
			    +" And T1.LE_Book = T3.LE_Book"
				+" And T1.Country ||'-'||T1.LE_Book = ?"
				+" And T1.Source_id in (7,8) ";   
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("CATEGORY"));
					widgetVb.setDataColumn2(rs.getString("AMOUNT"));
					return widgetVb;
				}
			};
			Object[] args={countryLeBook,countryLeBook,countryLeBook,countryLeBook,countryLeBook};
			logger.error("Start -LoanAnalysis");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - LoanAnalysis");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetBranchTopBottomPerfomers(String countryLeBook) throws DataAccessException {
		
		String sql="Select" 
				+" Vision_OUC,"
				+" OUC_Description,"
				+" TO_CHAR((Net_Income/1000000),'999,999,999,999,999,990') ||' M' Net_Income1,"
				+" Net_Income"
			    +" From" 
			    +" ("
			    +" Select "
			    +" Substr(OUC_Description,1,10) Vision_OUC,"
			    +" Substr(OUC_Description,14,45) OUC_Description,"
			    +" Sum(PL) Net_Income"
			    +" From "
			    +" Cog_Fin_Dly_MIS T1,"
			    +" Vision_Business_Day T2,"
			    +" LE_Book T3"
			    +" Where"
			    +" T1.LE_Book = T3.Legal_Vehicle || '-' || T3.Country || '-' || T3.LE_Book"
			    +" And T2.Country = T3.Country"
			    +" And T2.LE_Book = T3.LE_Book "
			    +" And T1.LE_Book = ?"
			    +" And T1.Period >= To_Char(T2.Business_Date,'YYYYMM') || '01' "
			    +" And T1.Period <= To_Char(T2.Business_Date,'YYYYMMDD') "
			    +" And T1.PL != 0"
			    +" Group by "
			    +" Substr(OUC_Description,1,10),"
			    +" Substr(OUC_Description,14,45)"
			    +" Order by Net_Income Desc"
			    +" )"
			    +" Where Rownum <= 5"
				+" Union"
				+" Select" 
			    +" Vision_OUC,"
			    +" OUC_Description,"
			    +" TO_CHAR((Net_Income/1000000),'999,999,999,999,999,990') ||' M' Net_Income1,"
			    +" Net_Income"
			    +" From "
			    +" ("
			    +" Select "
			    +" Substr(OUC_Description,1,10) Vision_OUC,"
			    +" Substr(OUC_Description,14,45) OUC_Description,"
			    +" Sum(PL) Net_Income"
			    +" From "
			    +" Cog_Fin_Dly_MIS T1,"
			    +" Vision_Business_Day T2,"
			    +" LE_Book T3"
			    +" Where"
			    +" T1.LE_Book = T3.Legal_Vehicle || '-' || T3.Country || '-' || T3.LE_Book"
			    +" And T2.Country = T3.Country"
			    +" And T2.LE_Book = T3.LE_Book "
			    +" And T1.LE_Book = ?"
			    +" And T1.Period >= To_Char(T2.Business_Date,'YYYYMM') || '01' "
			    +" And T1.Period <= To_Char(T2.Business_Date,'YYYYMMDD')" 
			    +" And T1.PL != 0"
			    +" Group by "
			    +" Substr(OUC_Description,1,10),"
			    +" Substr(OUC_Description,14,45)"
			    +" Order by 3 Asc"
			    +" )"
			    +" Where Rownum <= 5"
			    +" Order by Net_Income Desc";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("VISION_OUC"));
					widgetVb.setDataColumn2(rs.getString("OUC_DESCRIPTION"));
					widgetVb.setDataColumn3(rs.getString("NET_INCOME1"));
					return widgetVb;
				}
			};
			Object[] args={"10100-"+countryLeBook,"10100-"+countryLeBook};
			logger.error("Start -BranchTopBottomPerfomers");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - BranchTopBottomPerfomers");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetMostExpensiveBranches(String countryLeBook) throws DataAccessException {
		
		String sql="Select OUC_Description, TO_CHAR(DIRECT_EXP,'999,999,999,999,999') DIRECT_EXP From"
				+" ("
				+" Select"     
				+" T1.Vision_OUC,"
				+" T3.OUC_Description,"
				+" Sum(Case When T2.Mgt_Line = 'G035999' Then (PL_Balance *-1)/1000 Else 0 End) Direct_Exp"
				+" From "   
				+" Cog_Fin_Mgt_MIS T1,"
				+" (Select * from Mgt_Expanded Where Mgt_Line = 'G035999' and Bal_Type = 3) T2,"
				+" OUC_Codes T3,"
				+" (Select * from V_Curr_Year_Month) T4,"
				+" LE_Book T5"
				+" Where"    
				+" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
				+" And T1.MRL_Line = T2.Source_MRL_Line"
				+" And T1.LE_Book = ?"
				+" And T1.Period >= T4.Current_Year_Month || '01'" 
				+" And T1.Vision_OUC = T3.Vision_OUC"
				+" Group by "    
				+" T1.Vision_OUC,"
				+" T3.OUC_Description"
				+" Order by 3 Desc"
				+" )"
				+" Where" 
				+" Rownum <= 10";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("OUC_Description"));
					widgetVb.setDataColumn2(rs.getString("DIRECT_EXP"));
					return widgetVb;
				}
			};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -MostExpensiveBranches");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - MostExpensiveBranches");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRMTopBottomPerformers(String countryLeBook) throws DataAccessException {
		
		String sql="Select" 
				+" Account_Officer,"
				+" AO_Name,"
				+" Net_Income/1000,"
				+" TO_CHAR((Net_Income/1000),'999,999,999,999,999,990') Net_Income1"
				+" From "
				+" ("
				+" Select "
				+" T5.Staff_ID Account_Officer,"
				+" T5.Staff_Name AO_Name,"
				+" Sum(PL) Net_Income"
				+" From "
				+" Cog_Fin_Dly_MIS T1,"
				+" Vision_Business_Day T2,"
				+" LE_Book T3,"
				+" Account_Officers T4, "
				+" Staff_ID T5"
				+" Where"
				+" T1.LE_Book = T3.Legal_Vehicle || '-' || T3.Country || '-' || T3.LE_Book"
				+" And T2.Country = T3.Country"
				+" And T2.LE_Book = T3.LE_Book "
				+" And T4.Country = T3.Country"
				+" And T4.LE_Book = T3.LE_Book"
				+" And T5.Country = T3.Country"
				+" And T5.LE_Book = T3.LE_Book" 
				+" And T4.Account_Officer = T1.Account_Officer"
				+" And T4.Staff_ID = T5.Staff_ID"
				+" And T1.LE_Book =  '10100-"+countryLeBook+"'"
				+" And T1.Period >= To_Char(T2.Business_Date,'YYYYMM') || '01'" 
				+" And T1.Period <= To_Char(T2.Business_Date,'YYYYMMDD') "
				+" And T1.PL != 0"
				+" And T1.Account_Officer != 'NA'"
				+" And T5.Staff_ID != 'NA'"
				+" Group by "
				+" T5.Staff_ID,"
				+" T5.Staff_Name"
				+" Order by 3 Desc"
				+" )"
				+" Where Rownum <= 5"
				+" Union"
				+" Select "
				+" Account_Officer,"
				+" AO_Name,"
				+" Net_Income,"
			    +" TO_CHAR((Net_Income/1000),'999,999,999,999,999,990') Net_Income1"
				+" From "
				+" ("
				+" Select "
				+" T5.Staff_ID Account_Officer,"
				+" T5.Staff_Name AO_Name,"
				+" Sum(PL) Net_Income"
				+" From "
				+" Cog_Fin_Dly_MIS T1,"
				+" Vision_Business_Day T2,"
				+" LE_Book T3,"
				+" Account_Officers T4, "
				+" Staff_ID T5"
				+" Where"
				+" T1.LE_Book = T3.Legal_Vehicle || '-' || T3.Country || '-' || T3.LE_Book"
				+" And T2.Country = T3.Country"
				+" And T2.LE_Book = T3.LE_Book "
				+" And T4.Country = T3.Country"
				+" And T4.LE_Book = T3.LE_Book"
				+" And T5.Country = T3.Country"
				+" And T5.LE_Book = T3.LE_Book "
				+" And T4.Account_Officer = T1.Account_Officer"
				+" And T4.Staff_ID = T5.Staff_ID"
				+" And T1.LE_Book =  '10100-"+countryLeBook+"'"
    			+" And T1.Period >= To_Char(T2.Business_Date,'YYYYMM') || '01' "
    			+" And T1.Period <= To_Char(T2.Business_Date,'YYYYMMDD') "
    			+" And T1.PL != 0"
    			+" And T1.Account_Officer != 'NA'"
    			+" And T5.Staff_ID != 'NA'"
    			+" Group by "
    			+" T5.Staff_ID,"
    			+" T5.Staff_Name"
    			+" Order by 3 Asc"
    			+" )"
    			+" Where Rownum <= 5"
    			+" Order by 3 Desc";
		
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("ACCOUNT_OFFICER"));
					widgetVb.setDataColumn2(rs.getString("AO_NAME"));
					widgetVb.setDataColumn3(rs.getString("NET_INCOME1"));
					return widgetVb;
				}
			};
			logger.error("Start -RMTopBottomPerformers");
			logger.error("Sql:"+sql);
			logger.error("End - RMTopBottomPerformers");
		return getJdbcTemplate().query(sql, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetRevenuebyRegionProvince(String countryLeBook) throws DataAccessException {
	       
		String sql="Select "    
			       +" T3.REGION_PROVINCE Region_Province,"
			       +" T3.REGION_PROVINCE_DESC Region_Province_Desc,"
			       +" round(SUM(CASE WHEN mgt_line in ('G031999','G032999','G035999','G036010','G034999') THEN PL_Balance ELSE 0 END)/1000000) Net_Income "
			       +" From"    
			       +" Cog_Fin_Mgt_MIS T1,"
			       +" (Select * from Mgt_Expanded Where MGT_LINE_LEVEL = 3 and Mgt_Line <> 'G030000' and MGT_Line in ('G031999','G032999','G035999','G036010','G034999') and Bal_Type in (3)) T2,"
			       +" OUC_Expanded T3,"
			       +" (Select * from V_Curr_Year_Month) T4,"
			       +" LE_Book T5"
			       +" Where "   
			       +" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
			       +" And T1.MRL_Line = T2.Source_MRL_Line"
			       +" And T1.LE_Book = ?"
			       +" And T1.Period = T4.Current_Year_Month || '01' "
			       +" And T1.Vision_OUC = T3.Vision_OUC"
			       +" And T1.Data_Source = 'A'"
			       +" AND t3.REGION_PROVINCE<>'RP000000'"
			       +" Group by  "   
			       +" T3.REGION_PROVINCE,"
			       +" T3.REGION_PROVINCE_DESC"
			       +" Order by 3 Desc";
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("REGION_PROVINCE"));
				widgetVb.setDataColumn2(rs.getString("Region_Province_Desc"));
				widgetVb.setDataColumn3(rs.getString("NET_INCOME"));
				return widgetVb;
			}
		};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -RevenuebyRegionProvince");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - RevenuebyRegionProvince");
		return getJdbcTemplate().query(sql,args, mapper);
	}

	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetProfitPyramid(String countryLeBook) throws DataAccessException {
	       
		String sql="Select "
			    +" Total_Income  Total_Income,"
			    +" (Total_Income + Direct_Exp - Taxes)  EBIT,"
			    +" (Total_Income + Direct_Exp + Interest_Exp - Taxes)  PBT,"
			    +" (Total_Income + Direct_Exp + Interest_Exp ) Net_Profit,"
			    +" 'Total Income' as column1 ,"
			    +" 'EBIT' as column2,"
			    +" 'PBT' as column3,"
			    +" 'Net Profit' as column4" 
			    +" From"
			    +" ("    
			    +" Select"  
			    +" 'Category',"
			    +" Sum(Case When Mgt_Line = 'G193160' Then PL_Balance Else 0 End) Taxes,"
			    +" Sum(Case When Mgt_Line = 'G202099' Then PL_Balance Else 0 End) Interest_Exp,"
			    +" Sum(Case When Mgt_Line = 'G202199' Then PL_Balance Else 0 End) Direct_Exp,"
			    +" Sum(Case When Mgt_Line = 'G201999' Then PL_Balance Else 0 End) Total_Income"
			    +" From"    
			    +" Cog_Fin_Mgt_MIS T1,"
			    +" (Select * from Mgt_Expanded Where Mgt_Line in ('G201999','G202199','G202099','G193160') and Bal_Type = 3) T2,"
			    +" (Select * from V_Curr_Year_Month) T4,"
			    +" LE_Book T5"
			    +" Where "
			    +" T1.LE_Book = T5.Legal_Vehicle || '-' || T5.Country || '-' || T5.LE_Book"
			    +" And T1.MRL_Line = T2.Source_MRL_Line"
			    +" And T1.LE_Book = ?"
			    +" And T1.Period = T4.Current_Year_Month || '01'" 
			    +" And T1.Data_Source = 'A'"
			    +" Group by "    
			    +" 'Category'"
			    +" )";					
					
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("TOTAL_INCOME"));
				widgetVb.setDataColumn2(rs.getString("EBIT"));
				widgetVb.setDataColumn3(rs.getString("PBT"));
				widgetVb.setDataColumn4(rs.getString("NET_PROFIT"));
				widgetVb.setCaptionColumn1(rs.getString("COLUMN1"));
				widgetVb.setCaptionColumn2(rs.getString("COLUMN2"));
				widgetVb.setCaptionColumn3(rs.getString("COLUMN3"));
				widgetVb.setCaptionColumn4(rs.getString("COLUMN4"));
				return widgetVb;
			}
		};
			Object[] args={"10100-"+countryLeBook};
			logger.error("Start -ProfitPyramid");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - ProfitPyramid");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetTop10Customers(String countryLeBook,String yearMonth) throws DataAccessException {
		
		String sql=" SELECT customer_name, customer customer, net_income, ao_name"
				+" FROM (SELECT   s5.customer_name customer_name, s1.customer_id customer,"
                +" SUM (s2.balance_"+yearMonth.substring(4)+") net_income, s6.ao_name"
            +" FROM mgt_result_headers s1,"
                 +" mgt_result_balances s2,"
                 +" mgt_expanded s3,"
                 +" customers s5,"
                 +" account_officers s6"
           +" WHERE s1.data_source = 'A'"
           +" AND s1.YEAR = s2.YEAR"
           +" AND s1.data_source = s2.data_source"
           +" AND s1.sequence_mr = s2.sequence_mr"
             +" AND s1.mrl_line = s3.source_mrl_line"
             +" AND s2.bal_type = s3.source_bal_type"
             +" AND s3.mgt_line_level = 20"
             +" AND s3.mgt_line = 'G203999'"
             +" AND s1.YEAR ="+yearMonth.substring(0,4)+" "
             +" AND s2.bal_type = 3 "           
             +" and S1.record_type<>'9999' "
             +" AND s1.country = s5.country"
             +" AND s1.le_book = s5.le_book"
             +" AND s1.customer_id = s5.customer_id"
             +" and S5.country=S6.country"
             +" and S5.le_book=S6.le_book"
             +" AND s5.account_officer = s6.account_officer"
			 +" And S1.Country ||'-'||S1.LE_Book = '"+countryLeBook+"'"   
			 +" And s5.customer_id != 'D000'"
        +" GROUP BY s5.customer_name, s1.customer_id, s6.ao_name"
        +" ORDER BY 3 DESC)"
+" WHERE ROWNUM < 11";
		 
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("CUSTOMER_NAME"));
				widgetVb.setDataColumn2(rs.getString("CUSTOMER"));
				widgetVb.setDataColumn3(rs.getString("NET_INCOME"));
				widgetVb.setDataColumn4(rs.getString("AO_NAME"));
				return widgetVb;
			}
		};
		logger.error("Start -Top10Customers");
		logger.error("Sql:"+sql);
		logger.error("End - Top10Customers");
			return getJdbcTemplate().query(sql,mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetDrillDownTop10Customers(String countryLeBook,String yearMonth,String customerID) throws DataAccessException {

		String sql="SELECT   s1.vision_ouc || ' - ' || s6.ouc_description branch, "
			      +"  s1.contract_id account_no,"
			      +"  s1.product || ' - ' || s7.product_description product,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s2.bal_type = 2  THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END) / 1000, '999,999,990.90')) AVG,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line = 'G201020' AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END ) / 1000, '999,999,990.90')) fee,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line = 'G201030' AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END ) / 1000, '999,999,990.90')) Commission,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line IN ('G201050', 'G201060') AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END ) / 1000, '999,999,990.90')) other_income,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line IN ('G203010', 'G203020') AND s2.bal_type = 4 and S3.source_type=0 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END ) / 1000, '999,999,990.90')) ftp,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line = 'G201040' AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END  ) / 1000, '999,999,990.90')) fx,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line IN ('G201010', 'G202010') AND s2.bal_type = 3  and S3.source_type=0 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END ) / 1000, '999,999,990.90')) income_exp,"
			      +"  trim(TO_CHAR (SUM (CASE WHEN s3.mgt_line = 'G203999' AND s2.bal_type = 3 and S3.source_type=1 THEN s2.balance_"+yearMonth.substring(4)+" ELSE 0 END  )/1000, '999,999,990.90'))  net_income"
			   +" FROM mgt_result_headers s1,"
			      +"  mgt_result_balances s2,"
			      +" (select * from mgt_expanded where mgt_line_level=20) s3,"
			      +"  customers s5,"
			      +"  ouc_expanded s6,"
			      +"  product_codes s7"
			  +" WHERE s1.data_source = 'A'"
			    +"   AND s1.YEAR = s2.YEAR"
			    +" AND s1.data_source = s2.data_source"
			    +" AND s1.sequence_mr = s2.sequence_mr"
			    +" AND s1.mrl_line = s3.source_mrl_line"
			    +" AND s2.bal_type = s3.source_bal_type"
			    +" AND S1.record_type<>'9999'"
			    +" AND s1.YEAR ="+yearMonth.substring(0,4)+" "
			    +" AND s1.country = s5.country(+)"
			    +" AND s1.le_book = s5.le_book(+)"
			    +" AND s1.customer_id = s5.customer_id(+)"
		        +" AND S1.Customer_Id = '"+customerID+"'"
			    +" AND s1.country = s6.country"
			    +" AND s1.le_book = s6.le_book"
			    +" AND s1.vision_ouc = s6.vision_ouc"
			    +" AND s1.product = s7.product(+)"
			   +" And S1.Country ||'-'||S1.LE_Book = '"+countryLeBook+"'"   
			    +" GROUP BY s1.vision_ouc || ' - ' || s6.ouc_description,"
			    	+"   s1.contract_id,"
			    	+"   s1.product || ' - ' || s7.product_description"
			    	+" having "              
			    	+" SUM (CASE WHEN s2.bal_type = 2  THEN s2.balance_05 ELSE 0 END)+"
			        +" SUM (CASE WHEN s3.mgt_line = 'G201020' AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_05 ELSE 0 END ) +"
			        +" SUM (CASE WHEN s3.mgt_line = 'G201030' AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_05 ELSE 0 END )+"
			        +" SUM (CASE WHEN s3.mgt_line IN ('G201050', 'G201060') AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_05 ELSE 0 END ) +"
			        +" SUM (CASE WHEN s3.mgt_line IN ('G203010', 'G203020') AND s2.bal_type = 4 and S3.source_type=0 THEN s2.balance_05 ELSE 0 END ) +"
			        +" SUM (CASE WHEN s3.mgt_line = 'G201040' AND s2.bal_type = 3 and S3.source_type=0 THEN s2.balance_05 ELSE 0 END  )+"
			        +" SUM (CASE WHEN s3.mgt_line IN ('G201010', 'G202010') AND s2.bal_type = 3  and S3.source_type=0 THEN s2.balance_05 ELSE 0 END )+"
			        +" SUM (CASE WHEN s3.mgt_line = 'G203999' AND s2.bal_type = 3 and S3.source_type=1 THEN s2.balance_05 ELSE 0 END  ) !=0";
      		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("BRANCH"));
				widgetVb.setDataColumn2(rs.getString("ACCOUNT_NO"));
				widgetVb.setDataColumn3(rs.getString("PRODUCT"));
				widgetVb.setDataColumn4(rs.getString("AVG"));
				widgetVb.setDataColumn5(rs.getString("FEE"));
				widgetVb.setDataColumn6(rs.getString("Commission"));
				widgetVb.setDataColumn7(rs.getString("Other_Income"));
				widgetVb.setDataColumn8(rs.getString("FTP"));
				widgetVb.setDataColumn9(rs.getString("FX"));
				widgetVb.setDataColumn10(rs.getString("Income_EXP"));
				widgetVb.setDataColumn11(rs.getString("Net_Income"));
				return widgetVb;
			}
		};
		logger.error("Start -DrillDownTop10Customers");
		logger.error("Sql:"+sql);
		logger.error("End - DrillDownTop10Customers");
			return getJdbcTemplate().query(sql,mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetLoanExposurebySector(String countryLeBook) throws DataAccessException {
	       
		String sql="SELECT RNK,CB_ORG_CODE,CB_ORG_DESCRIPTION,round(TO_CHAR(SUM(AMOUNT/1000))) AMOUNT"
				+" FROM"
				+" ("
				+" SELECT "
				+" RNK,"
				+" CB_ORG_CODE,CB_ORG_DESCRIPTION,"
				+" CASE WHEN RNK < 10   THEN AMOUNT ELSE OTHERS_AMOUNT END AMOUNT"
				+" FROM "
				+" ("
				+" SELECT "
				+" CASE WHEN RNK < 10 THEN RNK ELSE 10  END RNK,"
				+" CASE WHEN RNK < 10 THEN CB_ORG_CODE ELSE 'OA' END CB_ORG_CODE,"
				+" CASE WHEN RNK < 10 THEN Alpha_SubTab_Description ELSE 'Any Other Activities' END CB_ORG_DESCRIPTION,"
				+" SUM(CASE WHEN RNK < 10 THEN AMOUNT  ELSE 0 END) AMOUNT,"
				+" SUM(CASE WHEN RNK >= 10   THEN AMOUNT  ELSE 0 END) OTHERS_AMOUNT"
				+" FROM "
				+" ("
				+" select "
				+" RANK() OVER   (ORDER BY AMOUNT DESC ) RNK,"
				+" CB_Org_Code,"
				+" Alpha_SubTab_Description,"
				+" AMOUNT"
				+" FROM "
				+" ("
				+" Select"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'OA' ELSE T3.CB_ECONOMIC_ACT_CODE  END CB_Org_Code,"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'Any Other Activities' ELSE T6.Alpha_SubTab_Description END Alpha_SubTab_Description,"
				+" Sum(T1.EOP_Balance_LCY*-1) Amount"
				+" From"
				+" Fin_Mth_Balances T1,"
				+" Fin_Mth_Mappings T2,"
				+" Customers T3,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G011020','G011030','G011040') and Bal_Type = 1) T4,"
				+" (Select Current_Year_Month Period from V_Curr_Year_Month) T5,"
				+" (Select * from Alpha_Sub_Tab Where Alpha_Tab = 42) T6,"
				+" GL_Codes T7"
				+" Where"
				+" T1.Country = T2.Country"
				+" And T1.LE_Book = T2.LE_Book"
				+" And T1.Year_Month = T2.Year_Month"
				+" And T1.Sequence_FM = T2.Sequence_FM"
				+" And T1.Country = T3.Country"
				+" And T1.LE_Book = T3.LE_Book"
				+" And T1.Customer_ID = T3.Customer_ID"
				+" And T1.Year_Month = T5.Period"
				+" And T2.MRL_Line = T4.Source_MRL_Line"
				+" And T3.CB_ECONOMIC_ACT_CODE  = T6.Alpha_Sub_Tab"
				+" And T1.Country = T7.Country"
				+" And T1.LE_Book = T7.LE_Book"
				+" And T1.BS_GL = T7.Vision_GL"
				+" And T1.Country ||'-'||T1.LE_Book = ?" 
				+" Group by"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'OA' ELSE T3.CB_ECONOMIC_ACT_CODE  END ,"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'Any Other Activities' ELSE T6.Alpha_SubTab_Description END"
				+" Order by 3"
				+" )"
				+" WHERE CB_Org_Code != 'OA'"
				+" )"
				+" GROUP BY"
				+" CASE WHEN RNK < 10 THEN RNK ELSE 10  END,"
				+" CASE WHEN RNK < 10 THEN CB_ORG_CODE ELSE 'OA' END ,"
				+" CASE WHEN RNK < 10THEN Alpha_SubTab_Description ELSE 'Any Other Activities' END "
				+" ORDER BY 1 "
				+" )"
				+" UNION"
				+" SELECT "
				+" 10 RNK, "
				+" CB_Org_Code,"
				+" Alpha_SubTab_Description,"
				+" AMOUNT"
				+" FROM"
				+" ("
				+" Select"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'OA' ELSE T3.CB_ECONOMIC_ACT_CODE  END CB_Org_Code,"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'Any Other Activities' ELSE T6.Alpha_SubTab_Description END Alpha_SubTab_Description,"
				+" Sum(T1.EOP_Balance_LCY*-1) Amount"
				+" From"
				+" Fin_Mth_Balances T1,"
				+" Fin_Mth_Mappings T2,"
				+" Customers T3,"
				+" (Select * from Mgt_Expanded Where Mgt_Line in ('G011020','G011030','G011040') and Bal_Type = 1) T4,"
				+" (Select Current_Year_Month Period from V_Curr_Year_Month) T5,"
				+" (Select * from Alpha_Sub_Tab Where Alpha_Tab = 42) T6,"
				+" GL_Codes T7"
				+" Where"
				+" T1.Country = T2.Country"
				+" And T1.LE_Book = T2.LE_Book"
				+" And T1.Year_Month = T2.Year_Month"
				+" And T1.Sequence_FM = T2.Sequence_FM"
				+" And T1.Country = T3.Country"
				+" And T1.LE_Book = T3.LE_Book"
				+" And T1.Customer_ID = T3.Customer_ID"
				+" And T1.Year_Month = T5.Period"
				+" And T2.MRL_Line = T4.Source_MRL_Line"
				+" And T3.CB_ECONOMIC_ACT_CODE  = T6.Alpha_Sub_Tab"
				+" And T1.Country = T7.Country"
				+" And T1.LE_Book = T7.LE_Book"
				+" And T1.BS_GL = T7.Vision_GL"
				+" And T1.Country ||'-'||T1.LE_Book = ?"   
				+" Group by"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'OA' ELSE T3.CB_ECONOMIC_ACT_CODE  END ,"
				+" CASE WHEN T3.CB_ECONOMIC_ACT_CODE  ='NA' THEN 'Any Other Activities' ELSE T6.Alpha_SubTab_Description END"
				+" Order by 3"
				+" )"
				+" WHERE CB_Org_Code = 'OA'"
				+" )"
				+" GROUP BY RNK,CB_ORG_CODE,CB_ORG_DESCRIPTION"
				+" ORDER BY RNK";
				
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("CB_ORG_DESCRIPTION"));
				widgetVb.setDataColumn2(rs.getString("CB_ORG_CODE"));
				widgetVb.setDataColumn3(rs.getString("AMOUNT"));
				return widgetVb;
			}
		};
			Object[] args={countryLeBook,countryLeBook};
			logger.error("Start -LoanExposurebySector");
			logger.error("Sql:"+sql);
			logger.error("args:"+args);
			logger.error("End - LoanExposurebySector");
		return getJdbcTemplate().query(sql,args, mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetTotalRevenuActualVsBudget(String countryLeBook, String yearMonth) throws DataAccessException {
		String sql="Select /*+ USE_HASH(T3,T4,T2,T1) */ "
				+" 'Actual' Category,"
				+" round(Sum(PL)) Total_Revenue"
			    +" From "
			    +" Cog_Fin_Dly_MIS T1, "
			    +" Vision_Business_Day T2, "
			    +" LE_Book T4, "
			    +" (Select * from MGT_Expanded Where Mgt_Line = 'G201999' and Source_Bal_Type = 3) T3"
			    +" Where "
			    +" T1.LE_Book = T4.Legal_Vehicle || '-' || T4.Country || '-' || T4.LE_Book "
			    +" And T1.Period >= To_Char(T2.Business_Date,'YYYYMM') || '01' "
			    +" And T1.Period <= To_Char(T2.Business_Date,'YYYYMMDD') "
			    +" And T1.MRL_Line = T3.Source_MRL_Line "
			    +" And T2.Country = T4.Country "
			    +" And T2.LE_Book = T4.LE_Book " 
				+" And T4.Country ||'-'||T4.LE_Book = ?"   
			    +" Group by "
			    +" 'Actual' "
			    +" Union "
		    	+" Select /*+ USE_HASH(T3,T4,T2,T1) */"
			    +" 'Budget' Category, "
				+" round(Sum(Balance_"+yearMonth.substring(4)+")) Total_Revenue"
			    +" From " 
			    +" MGT_Result_Headers T1, "
			    +" MGT_Result_Balances T2, "
			    +" (Select * from MGT_Expanded Where Mgt_Line = 'G201999' and Source_Bal_Type=3) T3 "
			    +" Where "
			    +" T1.Year = T2.Year "  
			    +" And T1.Data_Source = T2.Data_Source "
			    +" And T1.Sequence_MR = T2.Sequence_MR "
			    +" And T1.MRL_Line = T3.Source_MRL_Line "
			    +" And T2.Bal_Type = T3.Source_Bal_Type "
			    +" And T1.Year= "+yearMonth.substring(0, 4)
			    +" And T1.Data_Source = 'B' "
				+" And T1.Country ||'-'||T1.LE_Book = ?"   
			    +" And T2.Bal_Type = 3 "
			    +" Group by " 
			    +" 'Budget' "
			    +" Union "  
			+" Select "
			    +" 'Budget' Category, "
				+" 0 Total_Revenue"
			    +" From Dual" 			    
			    +" Order by 1";
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("CATEGORY"));
				widgetVb.setDataColumn2(rs.getString("TOTAL_REVENUE"));
				return widgetVb;
			}
		}; 
		
		Object[] args={countryLeBook,countryLeBook};
		logger.error("Start -TotalRevenuActualVsBudget");
		logger.error("Sql:"+sql);
		logger.error("args:"+args+"--"+yearMonth.substring(0, 4));
		logger.error("End - TotalRevenuActualVsBudget");
		return getJdbcTemplate().query(sql, args,mapper);
	}
	
	@SuppressWarnings("unchecked")
	public List<ReportStgVb> findWidgetCapitalAdequacyRatios(String countryLeBook, String yearMonth) throws DataAccessException {
		
		String sql="Select "+
			"     1 sort_order, "+
			"     'Capital Adequacy - Core Capital to Risk Weighted Assets' Line_Description,  "+
			"     to_char((Case when sum(Risk_weighted_Assets_Balance) = 0 then 0 else Round(sum(Core_Capital_Balance)/sum(Risk_weighted_Assets_Balance)*100,5) end),'990.00') Ratio "+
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
			"    AND t1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
			"    AND t1.LE_BOOK = '10100-"+countryLeBook+"'"+
			"     ) "+
			"UNION      "+
			"    Select "+
			"      2 sort_order, "+
			"     'Capital Adequacy - Total Capital to Risk Weighted Assets' Line_Description,  "+
			"     to_char((Case when sum(Risk_weighted_Assets_Balance) = 0 then 0 else Round(sum(SH_Capital_Balance)/sum(Risk_weighted_Assets_Balance)*100,5) end),'990.00')  Ratio "+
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
			"    AND t1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
			"    AND t1.LE_BOOK = '10100-"+countryLeBook+"'"+
			"     ) "+
			"UNION      "+
			"   Select "+
			"     3 sort_order, "+
			"     'Capital Adequacy - Core Capital to Deposits' Line_Description,  "+
			"     to_char((Case when sum(Total_Deposits_Balance) = 0 then 0 else Round(sum(Total_Core_Capital)/sum(Total_Deposits_Balance)*100,5) end),'990.00') Ratio "+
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
			"    AND t1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
			"    AND t1.LE_BOOK = '10100-"+countryLeBook+"'"+
			"     ) ORDER BY SORT_ORDER";
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb reportStgVb = new ReportStgVb();
				reportStgVb.setCaptionColumn1(rs.getString("Line_Description"));
				reportStgVb.setDataColumn2(rs.getString("Ratio"));
				return reportStgVb;
			}
		};
		logger.error("Start -CapitalAdequacyRatios");
		logger.error("Sql:"+sql);
		logger.error("End - CapitalAdequacyRatios");
		return getJdbcTemplate().query(sql, mapper);
	}
	
	public List<ReportStgVb> findWidgetSBUAnalysis(String businessDay, String dataSource, String countryLeBook){
		String query="SELECT sbu, "+
		    " CASE WHEN asset_current_day = 0 THEN '-' ELSE TO_CHAR (ABS (asset_current_day) / 1000000,'999,999,990.90') END asset_current_day,"+
			" CASE WHEN asset_prev_day = 0 THEN '-' ELSE TO_CHAR (ABS (asset_prev_day) / 1000000,'999,999,990.90') END asset_prev_day,"+
			" CASE WHEN asset_prev_day = 0 THEN '-' ELSE TO_CHAR (  (  (ABS (asset_current_day) - ABS (asset_prev_day))/ CASE WHEN asset_prev_day = 0 THEN 1 ELSE ABS (asset_prev_day) END)* 100,'9,990.90') END asset_growth_perct,"+
			" CASE WHEN liability_current_day = 0 THEN '-' ELSE TO_CHAR (liability_current_day / 1000000,'999,999,990.90') END liability_current_day,"+
			" CASE WHEN liability_prev_day = 0 THEN '-' ELSE TO_CHAR (liability_prev_day / 1000000, '999,999,990.90') END liability_prev_day,"+
			" CASE WHEN liability_prev_day = 0 THEN '-' ELSE TO_CHAR (  (  (ABS (liability_current_day) - ABS (liability_prev_day))/ CASE WHEN liability_prev_day = 0 THEN 1 ELSE ABS (liability_prev_day) END)* 100,'9,990.90') END liability_growth_perct "+
			" FROM (SELECT   t1.vision_sbu, t3.alpha_subtab_description sbu, SUM (CASE WHEN t1.period = t2.end_date AND t1.asset_liability = 'Asset' THEN amount ELSE 1 END ) asset_current_day,SUM (CASE WHEN t1.period = t2.start_date AND t1.asset_liability = 'Asset' THEN amount ELSE 1 END) asset_prev_day,"+
			" SUM(CASE WHEN t1.period = t2.end_date AND t1.asset_liability = 'Liability' THEN amount ELSE 1 END) liability_current_day,"+
			" SUM (CASE WHEN t1.period = t2.start_date AND t1.asset_liability = 'Liability' THEN amount ELSE 1 END) liability_prev_day"+
			" FROM cog_fin_dly_bs t1, (SELECT TO_CHAR(  TRUNC (TO_DATE ('"+businessDay+"', 'DD/MM/RRRR'), 'month')- 1, 'YYYYMMDD') start_date,"+
			" TO_CHAR (TO_DATE ('"+businessDay+"', 'DD/MM/RRRR'),'YYYYMMDD') end_date FROM DUAL) t2,"+
			" (SELECT * FROM alpha_sub_tab WHERE alpha_tab = 3 AND alpha_sub_tab <> 'NA') t3,"+
			" (SELECT * FROM frl_lines WHERE source_type = 0 AND frl_type IN (10, 20)) t4 WHERE t1.le_book = '10100-"+countryLeBook+"' AND t1.period IN (start_date, end_date) AND t1.vision_sbu = t3.alpha_sub_tab AND t1.frl_line = t4.frl_line GROUP BY t1.vision_sbu, t3.alpha_subtab_description)  ";
		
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
			logger.error("Start -SBUAnalysis");
			logger.error("Sql:"+query);
			logger.error("End - SBUAnalysis");
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
	public List<ReportStgVb> findWidgetCreditToDepositRatios(String businessDay, String dataSource, String countryLeBook){
		String query=" Select  "+
				"        CASE  "+
				" When t1.TRAN_CCY = 'LCY' Then 1 "+
				" When t1.TRAN_CCY = 'USD' Then 2 "+
				" When t1.TRAN_CCY = 'GBP' Then 3 "+
				" When t1.TRAN_CCY = 'EUR' Then 4 "+
				"       END category,  "+
				"       CASE  "+
				"When t1.TRAN_CCY = 'LCY' Then 'Kyats (MMK)' "+
				"When t1.TRAN_CCY = 'USD' Then 'US Dollar (USD)'  "+
				"When t1.TRAN_CCY = 'GBP' Then 'Pound Sterling (GBP)' "+
				"When t1.TRAN_CCY = 'EUR' Then 'Euro (EUR)'    "+
				"        END Description,  "+
				"       To_char(abs(SUM(Case When T5.frl_line = 'F2999999' Then Amount else 1 End))/1000000,'999,999,990.00') Actual_Deposit_Amt, "+
				"       To_char(abs(SUM(Case When T5.frl_line = 'F1599999' Then Amount else 1 End))/1000000,'999,999,990.00') Actual_Loan_Amt, "+
				"       To_char(abs(SUM(Case When T5.frl_line = 'F1599999' Then Amount else 1 End)/SUM(Case When T5.frl_line = 'F2999999' Then Amount else 1 End)),'990.00') Actual_Growth_perct  "+
				" From  "+
				"       Cog_Fin_Dly_BS T1,  "+
				"        (select to_char(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from dual) t2, "+
				"       (Select * from FRL_Expanded Where  FRL_Line in ('F2999999','F1599999') and bal_type=1) T5  "+
				" Where  "+
				"       T1.Frl_Line = T5.Source_Frl_Line  "+
				"       And T5.SOURCE_BAL_TYPE = 1  "+
				"       AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
				"       AND T1.Period = end_date "+
				"       and T1.tran_ccy in ('LCY','USD','GBP','EUR') "+
				"       group by CASE  "+
				" When t1.TRAN_CCY = 'LCY' Then 1 "+
				" When t1.TRAN_CCY = 'USD' Then 2 "+
				" When t1.TRAN_CCY = 'GBP' Then 3 "+
				" When t1.TRAN_CCY = 'EUR' Then 4 "+
				"       END,   "+
				"       CASE  "+
				" When t1.TRAN_CCY = 'LCY' Then 'Kyats (MMK)' "+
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
			logger.error("Start -CreditToDepositRatios");
			logger.error("Sql:"+query);
			logger.error("End - CreditToDepositRatios");
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}
	public List<ReportStgVb> findWidgetChannelGrowth(String businessDay, String countryLeBook){
		String query=" Select  "+
				" ( select ALPHA_SUBTAB_DESCRIPTION from alpha_sub_tab where alpha_tab = 251 and ALPHA_SUB_TAB not in ('SYSTEM','NA','NRD') and alpha_sub_tab = TRANSACTION_CHANNEL) TRANSACTION_CHANNEL "
				+ ", Sum(CURR_Cust_Count) CURR_CUST_COUNT ,sum(CURR_Trans_Count) CURR_TRANS_COUNT, "+
				" TO_CHAR(Round((Case when Sum(Prev_Cust_Count) = 0 then 0 else ((Sum(CURR_Cust_Count) - Sum(Prev_Cust_Count))/Sum(Prev_Cust_Count))*100 end),2),'9,990.00') CUST_Growth, " +
				" TO_CHAR(Round((Case when Sum(Prev_Trans_Count) = 0 then 0 else ((Sum(CURR_Trans_Count) - Sum(Prev_Trans_Count))/Sum(Prev_Trans_Count))*100 end),2),'9,990.00') TRAN_Growth "+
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
				"     (Select trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR')) start_date, TO_DATE('"+businessDay+"','DD-MON-RRRR') business_date from DUAL) T2 "+
				" where  "+
				" Country ||'-'|| LE_Book = '"+countryLeBook+"'"+   
				" and TRANSACTION_CHANNEL != 'SYSTEM' "+
				" and T1.business_date between t2.start_date and T2.business_date  "+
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
				"     (Select trunc(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'), -1)) start_date, Last_day(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'), -1)) business_date from DUAL) T2 "+
				" where  "+
				" Country ||'-'|| LE_Book = '"+countryLeBook+"'"+   
				" and TRANSACTION_CHANNEL != 'SYSTEM' "+
				" and T1.business_date between t2.start_date and T2.business_date  "+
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
			logger.error("Start -ChannelGrowth");
			logger.error("Sql:"+query);
			logger.error("End - ChannelGrowth");
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}	
	public List<ReportStgVb> findWidgetDepositGrowthRatios(String businessDay, String dataSource, String countryLeBook){
		String query=" Select FRL_Category Category,  "+
		"FRL_Description Description,"+
		"case when sum(Budget_Current_day) =0 and FRL_Category not in (5,6,7)  then '-' else to_char( sum(Budget_Current_day),'999,999,990.00') end  Budget_Current_Day, "+
		"case when sum(Budget_Prev_day) =0 and FRL_Category not in (5,6,7)  then '-' else to_char(sum(Budget_Prev_day),'999,999,990.00') end Budget_Prev_day, "+
//		"case when sum(Budget_Growth_perct)=0 then '-' else to_char(sum(Budget_Growth_perct),'990.00') end  Budget_Growth_perct, "+
		" case when FRL_Category in (5,6,7) and sum(Budget_Growth_perct) is not null and sum(Budget_Growth_perct) !=0.00  then "
		+ "case when sum(Budget_Current_day) > sum(Budget_Prev_day) then trim(to_char(sum(Budget_Growth_perct),'990')) ||' : 1 ' else  '1 : '||trim(to_char(sum(Budget_Growth_perct),'990')) end when FRL_Category not in (5,6,7) then to_char(sum(Budget_Growth_perct),'990.00') end Budget_Growth_perct, "+		
		"to_char(sum(Actual_Current_day),'999,999,990.00') Actual_Current_day, "+
		"to_char(sum(Actual_Prev_day),'999,999,990.00') Actual_Prev_day, "+
//		"to_char(sum(Actual_Growth_perct),'990.00') Actual_Growth_perct "+
		" case when FRL_Category in (5,6,7) and sum(Actual_Growth_perct) is not null and sum(Actual_Growth_perct) !=0.00 then "
		+ " case when sum(Actual_Current_day)>sum(Actual_Prev_day) then trim(to_char(sum(Actual_Growth_perct),'990')) ||' : 1 ' else  '1 : '||trim(to_char(sum(Actual_Growth_perct),'990')) end "
		+ " when FRL_Category not in (5,6,7) then to_char(sum(Actual_Growth_perct),'990.00') end Actual_Growth_perct "+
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
		" SUM(Case When Period = t2.start_date Then Amount Else 1 End) Balance_Lcy0, "+
		" SUM(Case When Period = t2.end_date Then Amount Else 1 End) Balance_Lcy1 "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select To_CHAR(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'month')-1,'YYYYMMDD') start_date, "+
		"  				to_char(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'YYYYMMDD') end_date, "+
		"  to_char(trunc(add_months(TO_DATE('"+businessDay+"','DD-MON-RRRR'),-1),'month'),'YYYYMMDD') prev_start_date,  "+
		" to_char(trunc(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'month')-1,'YYYYMMDD') prev_end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line in ('F2119999','F2110999','F2110199','F2110299') and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
		" 5 FRL_CATEGORY, "+
		" 'High Cost : Low Cost Deposits' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line = 'F2110999'  Then Amount Else 1 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line in ('F2110199','F2110299')  Then Amount Else 1 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line = 'F2110999' Then Amount Else 1 End) / "+
		"   SUM(Case When T5.frl_line in ('F2110199','F2110299')  Then Amount Else 1 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select to_char(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'YYYYMMDD') end_date from DUAL ) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line in ('F2110999','F2110199','F2110299') and bal_type=1) T5  "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
		" AND T1.Period = end_date "+
		" Union "+
		" Select "+
		" 4 FRL_CATEGORY, "+
		" 'Mix of Term & Call Deposits' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line in ('F2110070','F2110080') Then Amount Else 1 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line in ('F2110310','F2110320')  Then Amount Else 1 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line in ('F2110070','F2110080') Then Amount Else 1 End) / "+
		" SUM(Case When T5.frl_line in ('F2110310','F2110320')  Then Amount Else 1 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select to_char(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line in ('F2110070','F2110080','F2110310','F2110320') and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
		" AND T1.Period = end_date    "+
		" union    "+
		"  Select "+
		" 6 FRL_CATEGORY, "+
		" 'LCY : FCY Customer Deposits' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY = 'LCY' Then Amount Else 1 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 1 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY = 'LCY' Then Amount Else 1 End) / "+
		" SUM(Case When T5.frl_line = 'F2119999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 1 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select to_char(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line ='F2119999' and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
		" AND T1.Period = end_date"+
		" Union "+
		" Select "+
		" 7 FRL_CATEGORY, "+
		" 'LCY : FCY Customer Loans' FRL_DESCRIPTION,   "+
		" 0 Budget_Current_day, "+
		" 0 Budget_Prev_day, "+
		" 0 Budget_Growth_perct,"+
		" SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY = 'LCY' Then Amount Else 1 End)/1000000 Actual_Current_day, "+
		" SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 1 End)/1000000 Actual_Prev_day, "+
		" (SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY = 'LCY' Then Amount Else 1 End) / "+
		" SUM(Case When T5.frl_line = 'F1500999' and t1.TRAN_CCY <> 'LCY' Then Amount Else 1 End) ) Actual_Growth_perct "+
		" From "+
		" Cog_Fin_Dly_BS T1, "+
		"  (select to_char(TO_DATE('"+businessDay+"','DD-MON-RRRR') ,'YYYYMMDD') end_date from DUAL) t2, "+
		" (Select * from FRL_Expanded Where  FRL_Line ='F1500999' and bal_type=1) T5 "+
		" Where "+
		" T1.Frl_Line = T5.Source_Frl_Line "+
		" And T5.SOURCE_BAL_TYPE = 1 "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
		" Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 1 End) Budget_Current_Day, "+
		" Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 1 End) Budget_Prev_Day "+
		" From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select To_CHAR(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period,To_Char(Add_Months(To_Date(To_CHAR(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period  "+
		"from DUAL) T2 , "+
		"(Select * from Mgt_Expanded Where Mgt_Line in ('G012020','G012010') and Bal_Type = 1)  t3 "+
		" Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
		" Sum(Case When T1.Period = end_period Then (EOP_Balance) Else 1 End) Budget_Current_Day, "+
		" Sum(Case When T1.Period = start_period Then (EOP_Balance) Else 1 End) Budget_Prev_Day "+
		" From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select To_CHAR(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period,To_Char(Add_Months(To_Date(To_CHAR(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01','yyyymmdd'),-1),'YYYYMMDD') Start_Period  "+
		" from DUAL) T2 , "+
		" (Select * from MGT_Expanded Where Mgt_Line in ('G012020','G012010') and Bal_Type = 1)  t3 "+
		" Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
		" AND T1.Period in (start_period, end_period )  "+
		" ) "+
		" union "+
		" Select  "+
		" 5 CATEGORY, "+
		" 'High Cost : Low Cost Deposits' DESCRIPTION, "+
		" Budget_Current_Day/1000000 Budget_Current_day,  "+
		" Budget_Prev_Day/1000000 Budget_Prev_day,   "+
		" (Budget_Current_Day/case when Budget_Prev_Day =0 then Budget_Current_Day else Budget_Prev_Day end) Budget_Growth_perct,  "+
		" 0 Actual_Current_day, "+
		" 0 Actual_Prev_day, "+
		" 0 Actual_Growth_perct "+
		" From "+
		" (Select "+
		" Sum(Case When t3.mgt_line = 'G012020' Then (EOP_Balance) Else 1 End) Budget_Current_Day, "+
		" Sum(Case When  t3.mgt_line = 'G012010' Then (EOP_Balance) Else 1 End) Budget_Prev_Day "+
		" From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select To_CHAR(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM')|| '01' End_Period   from DUAL) T2 , "+
		"(Select * from MGT_Expanded Where Mgt_Line in ('G012020','G012010') and Bal_Type = 1)  t3 "+
		" Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
		" AND T1.Period = end_period "+
		" )"+
		"   Union "+
		"   Select "+
		" 4 FRL_CATEGORY, "+
		" 'Mix of Term & Call Deposits' FRL_DESCRIPTION,   "+
		" Budget_Current_Day/1000000 Budget_Current_day,  "+
		" Budget_Prev_Day/1000000 Budget_Prev_day,   "+
		"(Budget_Current_Day/case when Budget_Prev_Day =0 then Budget_Current_Day else Budget_Prev_Day end)*100 Budget_Growth_perct,  "+
		" 0 Actual_Current_day, "+
		" 0 Actual_Prev_day, "+
		" 0 Actual_Growth_perct "+
		"   From "+
		"    (Select"+
		"  Sum(Case When t3.Mrl_Line in ('M213070','M213080') Then (EOP_Balance) Else 1 End) Budget_Current_Day, "+
		"  Sum(Case When t3.Mrl_Line in ('M213100','M213110') Then (EOP_Balance) Else 1 End) Budget_Prev_Day "+
		"    From "+
		" Cog_Fin_mgt_mis T1, "+
		" (Select To_CHAR(TO_DATE('"+businessDay+"','DD-MON-RRRR'),'RRRRMM') || '01' End_Period   from DUAL) T2 , "+
		" (Select * from Mrl_Expanded Where Mrl_Line in ('M213070','M213080','M213100','M213110') and Bal_Type = 1)  t3 "+
		"   Where "+
		"  T1.MRL_Line = T3.Source_MRL_Line   "+
		" And T1.data_source = '"+dataSource+"'  "+
		" AND T1.LE_BOOK = '10100-"+countryLeBook+"'"+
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
				reportStgVb.setCaptionColumn2(rs.getString("Category"));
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
			logger.error("Start -DepositGrowthRatios");
			logger.error("Sql:"+query);
			logger.error("args:"+businessDay);
			logger.error("End - DepositGrowthRatios");
			return getJdbcTemplate().query(query, mapper);
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			return new java.util.ArrayList<ReportStgVb>(0);
		}
	}	
	public String getMinVisionBusinessDay(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("Select TO_CHAR(Min(BUSINESS_DATE),'DD-MON-RRRR') StartDate From Vision_Business_Day WHERE Country ||'-'||LE_Book = ? ",
				args,String.class);
	}
	public ArrayList<ReportStgVb> getAllWidgets() {
		setServiceDefaults();
		String sql = "Select T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID,"
				+" DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER from report_suite t1, rs_widgets t2 where"
				+" t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 "
				+ "ORDER BY T2.DISPLAY_ORDER";
		
		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
				widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
				widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
				widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
				widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
				widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
				widgetVb.setDataColumn8(rs.getString("MAKER"));
				widgetVb.setDataColumn9(rs.getString("VERIFIER"));
				return widgetVb;
			}
		};
		return (ArrayList<ReportStgVb>) getJdbcTemplate().query(sql, mapper);
	}
	public List<ReportsWriterVb> getDistinctSubCategoryForUserByReportCat(String reportCategory){
		setServiceDefaults();
		final int intKeyFieldsCount = 2;
		String query = new String("with t as ("+
				"select CASE WHEN RWAccess.SUB_CATEGORY = 'NA' THEN "+
				"concatenate_list(CURSOR(SELECT DISTINCT SUB_CATEGORY FROM REPORT_SUITE RS WHERE RS.REPORT_CATEGORY = RWAccess.REPORT_CATEGORY "
				+ " AND REPORT_TYPE = 'W' AND RS_STATUS =0 ) ) "+
				"ELSE RWAccess.SUB_CATEGORY END  as SUB_CATEGORY FROM RS_ACCESS RWAccess " +
				"JOIN VISION_USERS VU ON RWAccess.USER_PROFILE = VU.USER_PROFILE AND RWAccess.USER_GROUP = VU.USER_GROUP " +
				"where REPORT_CATEGORY = ? AND VISION_ID=? AND RWAccess.RA_STATUS = 0) "+
				"select ALPHA_SUB_TAB as REPORT_CATEGORY, ALPHA_SUBTAB_DESCRIPTION FROM ALPHA_SUB_TAB WHERE ALPHA_TAB = 453 AND ALPHA_SUB_TAB IN ( "+
				"select trim(x.column_value.extract('e/text()')) cols "+ 
				"from t t, table (xmlsequence(xmltype('<e><e>' || replace(t.SUB_CATEGORY,',','</e><e>')|| '</e></e>').extract('e/e'))) x) order by alpha_sub_Tab");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportCategory;
		params[1] = intCurrentUserId;
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportsWriterVb reporterWriterVb = new ReportsWriterVb();
					reporterWriterVb.setReportId(rs.getString("REPORT_CATEGORY"));
					reporterWriterVb.setReportDescription(rs.getString("ALPHA_SUBTAB_DESCRIPTION"));
					return reporterWriterVb;
				}
			};
			return getJdbcTemplate().query(query, params, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	public List<ReportStgVb> getReportsBy(String reportCategory, String subCategory){
		setServiceDefaults();
		
		final int intKeyFieldsCount = 2;
		String query = new String("SELECT T1.REPORT_ID, T1.REPORT_DESCRIPTION, T1.REPORT_TITLE, T1.REPORT_CATEGORY_AT, T1.REPORT_CATEGORY, T1.SUB_CATEGORY_AT, "+
				"T1.SUB_CATEGORY, T1.LABEL_ROW_COUNT, T1.LABEL_COL_COUNT, T1.REP_PROCEDURE, T1.FILTER_STRING, " +
				"T1.PROMPT_ID_1, T1.PROMPT_ID_2, T1.PROMPT_ID_3, T1.PROMPT_ID_4, T1.PROMPT_ID_5, T1.PROMPT_ID_6, T1.ORIENTATION, T1.RS_STATUS_NT, " +
				"T1.RS_STATUS, T1.MAKER, T1.VERIFIER, T1.INTERNAL_STATUS, T1.DATE_LAST_MODIFIED, T1.DATE_CREATION, T1.RECORD_INDICATOR_NT, " +
				"T1.RECORD_INDICATOR, T1.REPORT_TYPE, T1.DISPLAY_TYPE, T1.DD_FLAG, T1.DD_REPORT_ID, T1.SCALLING_FACTOR, T1.TEMPLATE_NAME, T2.DOUBLE_WIDTH_FLAG, T2.DOUBLE_HEIGHT_FLAG " +
				"FROM REPORT_SUITE T1, RS_WIDGETS T2 WHERE T1.REPORT_CATEGORY = ? AND T1.SUB_CATEGORY = ? AND T1.RS_STATUS=0 AND " +
				"  T1.REPORT_ID=T2.REPORT_ID AND T1.REPORT_TYPE='W' ORDER BY T1.DISPLAY_ORDER ");
		Object params[] = new Object[intKeyFieldsCount];
		params[0] = reportCategory;
		params[1] = subCategory;
		try
		{
			RowMapper mapper = new RowMapper() {
				public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
					ReportStgVb widgetVb = new ReportStgVb();
					widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
					widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
					widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
					widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
					widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
					widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
					widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
					widgetVb.setDataColumn8(rs.getString("MAKER"));
					widgetVb.setDataColumn9(rs.getString("VERIFIER"));
					return widgetVb;
				}
			};
			return getJdbcTemplate().query(query, params, mapper);
		}
		catch(Exception ex)
		{
			ex.printStackTrace();
			logger.error(((query==null)? "query is Null":query));
			if (params != null)
				for(int i=0 ; i< params.length; i++)
					logger.error("objParams[" + i + "]" + params[i].toString());
			return null;
		}
	}
	
	public ArrayList<ReportStgVb> getUserWidgets() {
		setServiceDefaults();
		/*String sql = "Select T1.REP_PROCEDURE, T3.SEQUENCE_NO, T3.SUB_SEQUENCE_NO, T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID, "
					+"DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER, T1.DISPLAY_TYPE from report_suite t1, " 
					+"rs_widgets t2,user_pref_reports t3  where T3.VISION_ID = ? AND "
					+"t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 AND t1.report_id=t3.report_id "
					+"ORDER BY T3.SUB_SEQUENCE_NO";
	*/	String sql = "Select T2.Date_Format,T1.REP_PROCEDURE, T3.SEQUENCE_NO, T1.REPORT_ID,REPORT_TITLE,REP_PROCEDURE,DD_FLAG,DD_REPORT_ID, "
				+"DOUBLE_WIDTH_FLAG, DOUBLE_HEIGHT_FLAG,T1.MAKER,T1.VERIFIER, T1.DISPLAY_TYPE from report_suite t1, " 
				+"rs_widgets t2,user_pref_reports t3  where T3.VISION_ID = ? AND "
				+"t1.report_id=t2.report_id AND REPORT_TYPE='W' AND  RS_STATUS=0 AND RSW_STATUS=0 AND t1.report_id=t3.report_id "
				+"ORDER BY T3.SEQUENCE_NO";

		RowMapper mapper = new RowMapper() {
			public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
				ReportStgVb widgetVb = new ReportStgVb();
				widgetVb.setDataColumn1(rs.getString("REPORT_ID"));
				widgetVb.setDataColumn2(rs.getString("REPORT_TITLE"));
				widgetVb.setDataColumn3(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn4(rs.getString("DD_FLAG"));
				widgetVb.setDataColumn5(rs.getString("DD_REPORT_ID"));
				widgetVb.setDataColumn6(rs.getString("DOUBLE_WIDTH_FLAG"));
				widgetVb.setDataColumn7(rs.getString("DOUBLE_HEIGHT_FLAG"));
				widgetVb.setDataColumn8(rs.getString("MAKER"));
				widgetVb.setDataColumn9(rs.getString("VERIFIER"));
				widgetVb.setDataColumn10(rs.getString("SEQUENCE_NO"));
				widgetVb.setDataColumn11(rs.getString("REP_PROCEDURE"));
				widgetVb.setDataColumn12(rs.getString("DISPLAY_TYPE"));
				widgetVb.setDataColumn14(rs.getString("Date_Format"));
				//widgetVb.setDataColumn13(rs.getString("SUB_SEQUENCE_NO"));
				return widgetVb;
			}
		};
		Object[] ags = {intCurrentUserId};
		return (ArrayList<ReportStgVb>) getJdbcTemplate().query(sql, ags, mapper);
	}
	@Transactional(rollbackForClassName={"com.vision.exception.RuntimeCustomException"})
	public ExceptionCode doInsertRecord(List<WidgetVb> vObjects) throws RuntimeCustomException {
		ExceptionCode exceptionCode = null;
		strErrorDesc  = "";
		strCurrentOperation = Constants.SAVE;
		setServiceDefaults();
		try {
			//Delete all the current preferences and insert new preferences
			//Null parameter to take the Vision Id from Session Context
			doDeleteAppr(null);
				for(WidgetVb vObject : vObjects){
						retVal = doInsertionAppr(vObject);
						if (retVal != Constants.SUCCESSFUL_OPERATION){
					   		exceptionCode = getResultObject(retVal);
							throw buildRuntimeCustomException(exceptionCode);
						}
				}
								return getResultObject(Constants.SUCCESSFUL_OPERATION);
		}catch (RuntimeCustomException rcException) {
			throw rcException;
		}catch (UncategorizedSQLException uSQLEcxception) {
			strErrorDesc = parseErrorMsg(uSQLEcxception);
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}catch(Exception ex){
			logger.error("Error in Add.",ex);
			strErrorDesc = ex.getMessage();
			exceptionCode = getResultObject(Constants.WE_HAVE_ERROR_DESCRIPTION);
			throw buildRuntimeCustomException(exceptionCode);
		}
	}
	protected int doInsertionAppr(WidgetVb vObject){
	/*	String query = "Insert Into USER_PREF_REPORTS( " + 
				"VISION_ID, SEQUENCE_NO, REPORT_ID, USER_PREF_REPORT_STATUS_NT, USER_PREF_REPORT_STATUS, " + 
				" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION, SUB_SEQUENCE_NO) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, SysDate,1)";
*/		String query = "Insert Into USER_PREF_REPORTS( " + 
				"VISION_ID, SEQUENCE_NO, REPORT_ID, USER_PREF_REPORT_STATUS_NT, USER_PREF_REPORT_STATUS, " + 
				" RECORD_INDICATOR_NT, RECORD_INDICATOR, MAKER, VERIFIER, INTERNAL_STATUS, DATE_LAST_MODIFIED, DATE_CREATION) " + 
				" Values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, SysDate, SysDate)";


		Object args[] = {intCurrentUserId, vObject.getSequenceNo(), vObject.getReportId(),
			vObject.getUserPrefReportStatusNt(), vObject.getUserPrefReportStatus(), vObject.getRecordIndicatorNt(), vObject.getRecordIndicatr(),
			intCurrentUserId, intCurrentUserId, vObject.getInternalStatus()};
			
		return getJdbcTemplate().update(query,args);
	}

	@Override
	protected int doDeleteAppr(WidgetVb vObject){
		String query = "Delete From USER_PREF_REPORTS Where VISION_ID = ? " ;
		Object args[] = {intCurrentUserId};
		return getJdbcTemplate().update(query,args);
	}
	
	@Override
	protected void setServiceDefaults(){
		serviceName = "USER_PREF_REPORTS";
		serviceDesc = CommonUtils.getResourceManger().getString("userPrefReport");
		tableName = "USER_PREF_REPORTS";
		intCurrentUserId = SessionContextHolder.getContext().getVisionId();
	}

	public String getVisionBusinessDayForExpAnalysis(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("select TO_CHAR(BUSINESS_DATE,'Mon-RRRR') BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY ||'-'|| LE_BOOK=?",
				args,String.class);
	}
	
	public String getVisionBusinessDate(String countryLeBook){
		Object args[] = {countryLeBook};
		return getJdbcTemplate().queryForObject("select TO_CHAR(BUSINESS_DATE,'DD-MON-RRRR') BUSINESS_DATE  from Vision_Business_Day  WHERE COUNTRY ||'-'|| LE_BOOK=?",
				args,String.class);
	}
	
	public String getVisionCurrentYearMonth(){
		return getJdbcTemplate().queryForObject("select to_char(to_date(CURRENT_YEAR_MONTH,'RRRRMM'),'MON-RRRR') CURRENT_YEAR_MONTH  from V_Curr_Year_Month",
				String.class);
	}
	
	
}
