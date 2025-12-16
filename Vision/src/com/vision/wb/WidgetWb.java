package com.vision.wb;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.SpreadsheetVersion;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.web.context.WebApplicationContext;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.WidgetDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.ChartUtils;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ExcelExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.SelfBIReportGeneraionAuditVb;
import com.vision.vb.VcRGColumnMetadataVb;
import com.vision.vb.VcReportGenerationArgumentHolderVb;
import com.vision.vb.VcReportGenerationVb;
import com.vision.vb.WidgetVb;

public class WidgetWb extends AbstractWorkerBean<WidgetVb> implements ApplicationContextAware
{
	public ApplicationContext applicationContext;

	private WidgetDao widgetDao;

	public WidgetDao getWidgetDao() {
		return widgetDao;
	}
	public void setWidgetDao(WidgetDao widgetDao) {
		this.widgetDao = widgetDao;
	}
	@Override
	protected AbstractDao<WidgetVb> getScreenDao() {
		return widgetDao;
	}
	@Override
	protected void setAtNtValues(WidgetVb vObject){
	}
	@Override
	protected void setVerifReqDeleteType(WidgetVb vObject){
	}
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}
	
	public List<ReportStgVb> getAllWidgets(){
		ArrayList<ReportStgVb> result = new ArrayList<ReportStgVb>();
		String reportCatagory = "WIDGET";
		ArrayList<ReportStgVb> lResultTemp = null;
		lResultTemp = getWidgetDao().getWidgetsByAccess();
		result.addAll(lResultTemp);
		/*if(lResultTemp == null || lResultTemp.isEmpty()){
			List<ReportStgVb> lResultTemp2 = getWidgetDao().getAllWidgets();
			result.addAll(lResultTemp2);
		}else{
			result.addAll(lResultTemp);
			for(ReportStgVb lResultVb:lResultTemp){
				if((lResultTemp == null || lResultTemp.isEmpty()) || ("NA".equalsIgnoreCase(lResultVb.getReportId()))){
					List<ReportStgVb> lResultTemp2 = getWidgetDao().getAllWidgets();
					result.addAll(lResultTemp2);
				}else if(!"NA".equalsIgnoreCase(lResultVb.getReportId())){
					List<ReportStgVb> lResultTemp2 = getWidgetDao().getReportsBy(reportCatagory, lResultVb.getReportId());
					result.addAll(lResultTemp2);
				}
			}
		}*/
		return result;
	}
		
	public List<ReportStgVb> getUserWidgets(){
		ArrayList<ReportStgVb> result = new ArrayList<ReportStgVb>();
		ArrayList<ReportStgVb> resulttemp = getWidgetDao().getUserWidgets();
		if(resulttemp == null){
			return result;
		}else {
			return resulttemp;
		}
	}
	public Map<String,Object> getWidgetData(List<ReportStgVb> userWidgets,String promptString1, HttpServletRequest request){
		Map<String,Object> result = new HashMap<String,Object>();
		List<WidgetsDataFetcher> threads = new ArrayList<WidgetsDataFetcher>(userWidgets.size());
		//Get each sub report data in different threads.
		for(ReportStgVb reportStgVb:userWidgets){
			reportStgVb.setFormatType(promptString1);//PromptString
			WidgetsDataFetcher fetcher = new WidgetsDataFetcher(reportStgVb, request);
			fetcher.setDaemon(true);
			fetcher.start();
			threads.add(fetcher);
		}
		//childReports = new ArrayList<ReportsWriterVb>(subreports.size());
		for(WidgetsDataFetcher df:threads){
			int count = 0;
			while(!df.dataFetched){
				try {
					Thread.sleep(150);
				} catch (InterruptedException e) {
					e.printStackTrace();
					break;
				}
				count++;
				if(count > (100*60)){
					break;
				}
			}
			if(df.errorOccured){
				result.put(df.widgetId, new ArrayList<ReportStgVb>(0));
			}else{
				result.put(df.widgetId, df.result);
			}
		}
		return result;
	}
	public List<ReportStgVb> getWidgetAccountIterations(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDepositComposition(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetInvestmentComposition(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetNonInterestIncome(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public String getWidgetRevenueBySBU(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createMultiLevelPieChartData(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetDepositTrendAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createDepositTrendAnalysis(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetAssetUnderManagement(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createAssetUnderManagement(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetCustomerLiabilityAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createCustomerLiabilityAnalysis(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetGrowthRatios(WidgetVb widgetVb){
		try{
			String chartData= "";
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			if(arrayList.size()>0){
				String chartData1 = ChartUtils.createReturnAssetRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn1(),arrayList.get(0).getDataColumn2(),arrayList.get(0).getCaptionColumn1(),"Rev",arrayList.get(0).getCaptionColumn5());
				String chartData2 = ChartUtils.createReturnAssetRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn5(),arrayList.get(0).getDataColumn6(),arrayList.get(0).getCaptionColumn3(),"Rev",arrayList.get(0).getCaptionColumn5());
				String chartData3 = ChartUtils.createReturnAssetRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn3(),arrayList.get(0).getDataColumn4(),arrayList.get(0).getCaptionColumn2(),"",arrayList.get(0).getCaptionColumn5());
				chartData=chartData1+"@-:@"+chartData2+"@-:@"+chartData3+"@-:@"+arrayList.get(0).getCaptionColumn1()+"@-:@"+arrayList.get(0).getCaptionColumn2()+"@-:@"+arrayList.get(0).getCaptionColumn3();
			}
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetEfficiencyRatio(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData= "";
			if(arrayList.size()>0){
				String chartData1 = ChartUtils.createEfficiencyRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn1(),arrayList.get(0).getDataColumn2(),arrayList.get(0).getCaptionColumn1(),"Rev",arrayList.get(0).getCaptionColumn5());
				String chartData2 = ChartUtils.createEfficiencyRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn5(),arrayList.get(0).getDataColumn6(),arrayList.get(0).getCaptionColumn3(),"Rev",arrayList.get(0).getCaptionColumn5());
				String chartData3 = ChartUtils.createEfficiencyRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn3(),arrayList.get(0).getDataColumn4(),arrayList.get(0).getCaptionColumn2(),"",arrayList.get(0).getCaptionColumn5());
				chartData=chartData1+"@-:@"+chartData2+"@-:@"+chartData3+"@-:@"+arrayList.get(0).getCaptionColumn1()+"@-:@"+arrayList.get(0).getCaptionColumn2()+"@-:@"+arrayList.get(0).getCaptionColumn3();
			}
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetWaterFallRatio(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createWaterFallChartData(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetTop5Deals(WidgetVb widgetVb1){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb1);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createTop10Deals(arrayList, reportWriterVb);
			ReportStgVb widgetVb = null;
			BigDecimal total = new BigDecimal(0);  // Succeeds			
			BigDecimal total1 = new BigDecimal(0);  // Succeeds
			BigDecimal total2 = new BigDecimal(0);  // Succeeds
			BigDecimal hundread = new BigDecimal(100);  // Succeeds
			BigDecimal newValue = new BigDecimal(0);  // Succeeds
			String finTotal="";
			 final StringBuilder sb = new StringBuilder();
			    sb.append("<table  border ='1'  class='gridView' style='width: 100%'>");
			    sb.append("<thead>");
			    sb.append("<tr><th style='background-color :#1b7faf !important'>Deal</th><th style='background-color : #1b7faf !important'>Movement</th><th style='background-color : #1b7faf !important'>%</th></tr>");
			    sb.append("<tbody>");
				NumberFormat formatter = NumberFormat.getInstance(new Locale("en_US"));
			    for (int Ctr = 0; Ctr < arrayList.size(); Ctr++)
			    {
			    		widgetVb = (ReportStgVb) arrayList.get(Ctr);	     	   
			    		if(!widgetVb.getDataColumn6().contains("#"))
			    		{
					        String mtd4=widgetVb.getDataColumn6().trim();
							BigDecimal catSumMtd = new BigDecimal(mtd4.replaceAll(",", ""));
							total= total.add(catSumMtd);
			    		   }
							total = total.setScale(4,RoundingMode.HALF_DOWN);
				}
			    newValue = total;
			    for (int Ctr = 0; Ctr < arrayList.size(); Ctr++)
			    {
			    	String mtd5 = arrayList.get(Ctr).getDataColumn6().trim();
					BigDecimal catSumMtd1 = new BigDecimal(mtd5.replaceAll(",", ""));
					total1 = catSumMtd1.divide(newValue,4, RoundingMode.HALF_DOWN);
					total = total1.multiply(hundread);
					total2 = total.setScale(4);
					finTotal=  formatter.format(total2);
					if("0".equalsIgnoreCase(finTotal)){
						finTotal="0.00";  
					  }
			    	sb.append("<tr font-weight:normal;color: #000 !important;'>"
				    			+ "<td  style='white-space: normal !important;text-align:left !important;font-weight:normal;color: #000 !important;'>"+arrayList.get(Ctr).getDataColumn3().trim()+"</td>"
				    			+ "<td style='text-align:right !important;white-space: normal !important;font-weight:normal !important;color: #000 !important;'>"+arrayList.get(Ctr).getDataColumn7().trim()+"</td>"
				    			+ "<td  style='text-align:right !important;white-space: normal !important;font-weight:normal !important;color: red !important;'>"+arrayList.get(Ctr).getDataColumn9().trim()+"%"+"</td>"
				    			+ "</tr>");
			    }
			    sb.append("</tbody>");
			    sb.append("</thead>");
			    sb.append("</table>");
			    
			String tableData = sb.toString();
			chartData = chartData +"$$$$$" + tableData;
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetDirectExpensesTrendAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createDirectExpensesTrendAnalysis(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetRevenueTrendAnalysisActualVsBudget(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createWidgetRevenueTrendAnalysisActualVsBudget(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public String getWidgetRevenueVsExpenseTrendAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createWidgetRevenueVsExpenseTrendAnalysis(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getVisionBusinessDayForExpAnalysis(String countryLeBook){
		try{
			String expData = getWidgetDao().getVisionBusinessDayForExpAnalysis(countryLeBook);
			return expData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetAssetLiabilityDistribution(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetExpAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetBranchEfficiency(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetLoanAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetBranchTopBottomPerfomers(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetMostExpensiveBranches(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetRMTopBottomPerformers(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public String getWidgetRevenuebyRegionProvince(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("WEB-INF\\classes\\country_state.properties");
			String chartData = ChartUtils.createRevenuebyRegionProvince(arrayList, reportWriterVb, assetFolderUrl);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetTop10Customers(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createTop10Customers(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetLoanExposurebySector(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createLoanExposurebySector(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetProfitPyramid(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createProfitPyramid(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetTotalRevenuActualVsBudget(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createTotalRevenuActualVsBudget(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetCapitalAdequacyRatios(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			String chartData= "";
			if(arrayList.size()>0){
				String chartData1 = ChartUtils.createReturnCapitalAdequacyRatios(arrayList.get(0).getCaptionColumn1(),"0", "100", arrayList.get(0).getDataColumn2());
				String chartData2 = ChartUtils.createReturnCapitalAdequacyRatios(arrayList.get(1).getCaptionColumn1(),"0", "100", arrayList.get(1).getDataColumn2());
				String chartData3 = ChartUtils.createReturnCapitalAdequacyRatios(arrayList.get(2).getCaptionColumn1(),"0", "100", arrayList.get(2).getDataColumn2());
				chartData=chartData1+"@-:@"+chartData2+"@-:@"+chartData3+"@-:@"+arrayList.get(0).getCaptionColumn1()+"@-:@"+arrayList.get(0).getCaptionColumn2()+"@-:@"+arrayList.get(0).getCaptionColumn3();
			}
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}	
	public List<ReportStgVb> getWidgetSBUAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetCreditToDepositRatios(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetChannelGrowth(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDepositGrowthRatios(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetSnapShotLoans(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public String getWidgetLoanDepositValue(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createWidgetLoanDepositValue(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetLoanDepositRatio(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createWidgetLoanDepositRatio(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public List<ReportStgVb> getWidgetChannelGrowthNew(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetPerformingLoans(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetSnapShotDeposits(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	/*Drill Down*/
	public List<ReportStgVb> getWidgetDrillDownAssetLiabilityDistribution(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownSnapShotLoans(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownSnapShotDeposits(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownLoanExposurebySector(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownPerformingLoans(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownNonInterestIncome(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownTop10Deals(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownRMTopBottomPerformers(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownBranchEfficiency(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownDepositComposition(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =   getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownDepositTrendAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =   getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownMostExpensiveBranches(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownAccountIterations(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownInvestmentcomposition(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownDirectExpensesTrendAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownRevenueTrendAnalysisActualVsBudget(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownRevenueVsExpenseTrendAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownExpAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownBranchTopBottomPerfomers(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownRevenuebyRegionProvince(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownTop10Customers(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownRevenueBySBU(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}	
	public List<ReportStgVb> getWidgetDrillDownAssetUnderManagement(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDrillDownCustomerLiabilityAnalysis(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
			if(arrayList!=null && arrayList.size()>0){
				ReportStgVb vObj=new ReportStgVb();vObj.setDdKeyFieldId(getWidgetDao().getDrillDownWidgetScalingFactor(widgetVb.getReportId()+1));arrayList.add(vObj);
			}
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	public List<ReportStgVb> getWidgetFundedAssetIncome(WidgetVb widgetVb){
		try{
			ArrayList<WidgetVb> dateArray =null;
			String prompt1=widgetVb.getPromptString1();
				String defCL[]=prompt1.split("-");
				String defaultCCountryLeBook= defCL[1]+"-"+defCL[2];
			ArrayList	listData = getLoadValues(defaultCCountryLeBook);
				if(listData!= null && listData.size()>0){
					listData.get(listData.size()-1);
					dateArray = (ArrayList) listData.get(listData.size()-1);
					if(dateArray!= null && dateArray.size()>0){
						if(!ValidationUtil.isValid(widgetVb.getPromptString2())){
							widgetVb.setPromptString2(dateArray.get(dateArray.size()-1).getBusinessDate());
						}
					}
				}
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc1(widgetVb);
			listData.add(arrayList);
			return listData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetNonFundedIncome(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetDepositBorrowings(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetTop10Deposit(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public String getWidgetTodaysFinMovement(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createTodaysFinMovement(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public String getWidgetTodaysDepMovement(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			String chartData = ChartUtils.createTodaysDepMovement(arrayList, reportWriterVb);
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	public List<ReportStgVb> getWidgetYtdCostOfFunds(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public List<ReportStgVb> getWidgetBranchPerfomance(WidgetVb widgetVb){
		try{
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			return arrayList;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ExceptionCode saveWidgets(List<WidgetVb> reports){
		ExceptionCode exceptionCode = null;
		try{
			exceptionCode = getWidgetDao().doInsertRecord(reports);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	class WidgetsDataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
		ExceptionCode exceptionCode;
		ReportStgVb widgetVb;
		String widgetId;
		String promptString1;
		Object result;
		HttpServletRequest request;
		
		WidgetsDataFetcher(ReportStgVb reportStgVb, HttpServletRequest request){
			this.widgetVb = reportStgVb;
			this.promptString1 = reportStgVb.getFormatType();
			this.widgetId = reportStgVb.getDataColumn1();
			this.request = request;
		}
		public void run() {
			try{
				WidgetVb widgetVbPrompt=new WidgetVb();
				widgetVbPrompt.setPromptString1(promptString1);
				// Self BI User Saved Widgets Widgets 
				if("NONE".equalsIgnoreCase(widgetVb.getDataColumn3())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					//widgetVb.setDataColumn12("C");
					//result = "NO_DATA";
//					result = runSelfBIWidgets(request, widgetVb);
					
				}
				else if("AssetLiabilityDistribution".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetAssetLiabilityDistribution(widgetVbPrompt);
				}else if("AssetUnderManagement".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetAssetUnderManagement(widgetVbPrompt);
				}else if("TotalRevenuActualVsBudget".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetTotalRevenuActualVsBudget(widgetVbPrompt);
				}else if("GrowthRatios".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetGrowthRatios(widgetVbPrompt);
				}else if("LoanAnalysis".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetLoanAnalysis(widgetVbPrompt);
				}else if("RevenueTrendActualVsBudget".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetRevenueTrendAnalysisActualVsBudget(widgetVbPrompt);
				}else if("RevenueVsExpenseTrendAnalysis".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetRevenueVsExpenseTrendAnalysis(widgetVbPrompt);
				}else if("DirectExpensesTrendAnalysis".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetDirectExpensesTrendAnalysis(widgetVbPrompt);
				}else if("Top10Customers".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetTop10Customers(widgetVbPrompt);
				}else if("RMTopBottomPerformers".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetRMTopBottomPerformers(widgetVbPrompt);
				}else if("ProfitPyramid".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetProfitPyramid(widgetVbPrompt);
				}else if("IntExpAnalysis".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetExpAnalysis(widgetVbPrompt);
				}else if("RevenueBySBU".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetRevenueBySBU(widgetVbPrompt);
				}else if("EfficiencyRatio".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetEfficiencyRatio(widgetVbPrompt);
				}else if("AccountIteration".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetAccountIterations(widgetVbPrompt);
				}else if("Top5Deals".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetTop5Deals(widgetVbPrompt);
				}else if("WaterFallRatio".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetWaterFallRatio(widgetVbPrompt);
				}else if("BranchTopBottomPerfomers".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetBranchTopBottomPerfomers(widgetVbPrompt);
				}else if("BranchEfficiency".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetBranchEfficiency(widgetVbPrompt);
				}else if("DepositTrendAnalysis".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetDepositTrendAnalysis(widgetVbPrompt);
				}else if("InvestmentComposition".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetInvestmentComposition(widgetVbPrompt);
				}else if("DepositComposition".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetDepositComposition(widgetVbPrompt);
				}else if("NonInterestIncome".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetNonInterestIncome(widgetVbPrompt);
				}else if("LoanExposurebySector".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetLoanExposurebySector(widgetVbPrompt);
				}else if("MostExpensiveBranches".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetMostExpensiveBranches(widgetVbPrompt);
				}else if("CustomerLiabilityAnalysi".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetCustomerLiabilityAnalysis(widgetVbPrompt);
				}else if("RevenuebyRegionProvince".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetRevenuebyRegionProvince(widgetVbPrompt);
				}else if("CapitalAdequacyRatios".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetCapitalAdequacyRatios(widgetVbPrompt);
				}else if("SBUAnalysis".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetSBUAnalysis(widgetVbPrompt);
				}else if("CreditToDepositRatios".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetCreditToDepositRatios(widgetVbPrompt);
				}else if("ChannelGrowth".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetChannelGrowth(widgetVbPrompt);
				}else if("DepositGrowthRatios".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetDepositGrowthRatios(widgetVbPrompt);
				}else if("ChannelGrowthNew".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetChannelGrowthNew(widgetVbPrompt);
				}else if("LoanDepositValue".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetLoanDepositValue(widgetVbPrompt);
				}else if("LoanDepositRatio".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetLoanDepositRatio(widgetVbPrompt);
				}else if("SnapShotLoans".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetSnapShotLoans(widgetVbPrompt);
				}else if("SnapShotDeposits".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetSnapShotDeposits(widgetVbPrompt);
				}else if("FundedAssetIncome".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetFundedAssetIncome(widgetVbPrompt);
				}else if("NonFundedIncome".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetNonFundedIncome(widgetVbPrompt);
				}else if("DepositBorrowings".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetDepositBorrowings(widgetVbPrompt);
				}else if("Top10Deposit".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetTop10Deposit(widgetVbPrompt);
				}else if("TodaysFinMovement".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetTodaysFinMovement(widgetVbPrompt);
				}else if("TodaysDepMovement".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetTodaysDepMovement(widgetVbPrompt);
				}else if("YtdCostOfFunds".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetYtdCostOfFunds(widgetVbPrompt);
				}else if("BranchPerfomance".equalsIgnoreCase(widgetVb.getDataColumn14())){
					widgetVbPrompt.setReportId(widgetVb.getDataColumn1());
					result = getWidgetBranchPerfomance(widgetVbPrompt);
				}
				dataFetched = true;
			}catch(RuntimeCustomException rex){
				dataFetched = true;
				errorOccured = true;
				exceptionCode = rex.getCode();
				System.out.println(rex.getMessage() +" Report Id"+ widgetId);
				logger.error(rex.getMessage() +" Report Id"+ widgetId, rex);
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				System.out.println(e.getMessage() +" Report Id"+ widgetId);
				logger.error(e.getMessage() +" Report Id"+ widgetId, e);
			}
		}
	
	}

	public ExceptionCode listDrillDownExportToXls(WidgetVb widgetVb){
		FileOutputStream fileOS = null;
		try{
			logger.info("List Report Export Excel Procedure Start at: " + widgetVb.getReportId());
			List<ReportStgVb> arrayList  = getWidgetDao().callProcToPopulateDrillDownReportData(widgetVb);
			logger.info("List Report Export Excel Procedure End at: " + widgetVb);
			if(arrayList !=null){
				widgetVb.setSessionId(arrayList.get(0).getSessionId());
			}
			List<ColumnHeadersVb> columnHeadersTemp = getWidgetDao().getColumnHeaders(widgetVb);
			List<ColumnHeadersVb> columnHeaders = new ArrayList<ColumnHeadersVb>();
			for(ColumnHeadersVb columnHeadersVb:columnHeadersTemp){
				if(!"DD_KEY_ID".equalsIgnoreCase(columnHeadersVb.getCaption()) && 
					!"DD_KEY_VALUE".equalsIgnoreCase(columnHeadersVb.getCaption()) && 
						!"SORT_FIELD".equalsIgnoreCase(columnHeadersVb.getCaption()))
							columnHeaders.add(columnHeadersVb);
			}
			columnHeadersTemp = null;
			Map<Integer,Integer> columnWidths = new HashMap<Integer,Integer>(columnHeaders.size());
			List<String> colTyps = new ArrayList<String>(columnHeaders.size());
			for(int loopCnt= 0; loopCnt < columnHeaders.size(); loopCnt++){
				ColumnHeadersVb columnHeadersVb = columnHeaders.get(loopCnt); 
				colTyps.add(columnHeadersVb.getColType());
				columnWidths.put(Integer.valueOf(loopCnt), Integer.valueOf(-1));
			}
			String filePath = System.getProperty("java.io.tmpdir");
			if(!ValidationUtil.isValid(filePath)){
				filePath = System.getenv("TMP");
			}
			if(ValidationUtil.isValid(filePath)){
				filePath = filePath + File.separator;
			}
			File lFile = new File(filePath + ValidationUtil.encode(widgetVb.getReportId())+"_"+SessionContextHolder.getContext().getVisionId()+".xlsx");
			ExcelExportUtil.createTemplateFile(lFile);
			long min = 0;
			long max = ExcelExportUtil.MAX_FETCH_RECORDS;
			int rowNum =6;
			boolean createHeadersAndFooters = true;
			OPCPackage pkg = OPCPackage.open(new FileInputStream(lFile.getAbsolutePath()));
			XSSFWorkbook workbook = new XSSFWorkbook(pkg);
			SXSSFWorkbook workBook = new SXSSFWorkbook(workbook, 500);
			Map<Integer, XSSFCellStyle> styls = ExcelExportUtil.createStyles(workbook);
			SXSSFSheet sheet = (SXSSFSheet)workBook.getSheetAt(workBook.getActiveSheetIndex());
			int headerCnt  = colTyps.size();
			columnWidths.put(0, 4800);
			columnWidths.put(6, 5000);
			
			String assetFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("images");
			widgetVb.setMaker(SessionContextHolder.getContext().getVisionId());
			ExcelExportUtil.createPromptsWidget(widgetVb,  sheet, workBook, assetFolderUrl, styls, headerCnt);
			String xmlData = getWidgetDao().getDDReportDataForExportAsXMLString(widgetVb,columnHeaders,min, max);
			do{
				if((max % SpreadsheetVersion.EXCEL2007.getMaxRows())==0){
					rowNum = 6;
					sheet = (SXSSFSheet)workBook.createSheet();
					createHeadersAndFooters = true;
				}
				//Add headers
				if(createHeadersAndFooters){
					ExcelExportUtil.writeHeadersForListData(sheet,columnHeaders, styls, rowNum, columnWidths);
					++rowNum;
				}
				rowNum = ExcelExportUtil.writeListDataModify(sheet, colTyps, styls, xmlData, rowNum, columnWidths,columnHeaders);
				createHeadersAndFooters = false;
				min = max;
				max += ExcelExportUtil.MAX_FETCH_RECORDS;
				xmlData = getWidgetDao().getDDReportDataForExportAsXMLString(widgetVb,columnHeaders,min, max);
			}while(!"<tableData></tableData>".equalsIgnoreCase(xmlData));
			for(int loopCount=0; loopCount<headerCnt;loopCount++){ 
				sheet.setColumnWidth(loopCount, columnWidths.get(loopCount));
			}
			fileOS = new FileOutputStream(lFile);
			workBook.write(fileOS);
			fileOS.flush();
			fileOS.close();
			logger.info("Widget Export Excel End at: " );
		}catch (Exception e) {
			if(fileOS != null){ 
				try{fileOS.close();}catch(Exception ex){}
			}
			logger.error("Widget Export Excel Exception at: ");
			e.printStackTrace();
			throw new RuntimeCustomException(e.getMessage());
		}finally{ 
			try{}catch (Exception ex){}
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	
	public String getWidgetReportProc(WidgetVb widgetVb){
		try{
			String chartData= "";
			List<ReportStgVb> arrayList = getWidgetDao().getWidgetReportProc(widgetVb);
			ReportsWriterVb reportWriterVb = new ReportsWriterVb();
			if(arrayList.size()>0){
				String chartData1 = ChartUtils.createReturnAssetRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn1(),arrayList.get(0).getDataColumn2(),arrayList.get(0).getCaptionColumn1(),"Rev",arrayList.get(0).getCaptionColumn5());
				String chartData2 = ChartUtils.createReturnAssetRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn5(),arrayList.get(0).getDataColumn6(),arrayList.get(0).getCaptionColumn3(),"Rev",arrayList.get(0).getCaptionColumn5());
				String chartData3 = ChartUtils.createReturnAssetRatioWidgetChartData(arrayList,reportWriterVb,arrayList.get(0).getDataColumn3(),arrayList.get(0).getDataColumn4(),arrayList.get(0).getCaptionColumn2(),"",arrayList.get(0).getCaptionColumn5());
				chartData=chartData1+"@-:@"+chartData2+"@-:@"+chartData3+"@-:@"+arrayList.get(0).getCaptionColumn1()+"@-:@"+arrayList.get(0).getCaptionColumn2()+"@-:@"+arrayList.get(0).getCaptionColumn3();
			}
			return chartData;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return "";
		}
	}
	
	public ArrayList getLoadValues(String defaultCCountryLeBook){
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			collTemp = getWidgetDao().getVisionBusinessDate(defaultCCountryLeBook);
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	//Ipe Widget
	 public List<ReportStgVb> getIncomeWiseRevLeakage(WidgetVb widgetVb){
		  try{
		   List<ReportStgVb> arrayList =  getWidgetDao().getWidgetReportProc(widgetVb);
		   return arrayList;
		  }catch(Exception ex){
		   ex.printStackTrace();
		   logger.error("Exception in getting the Page load values.", ex);
		   return null;
		  }
	}
	 
}	
