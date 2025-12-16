package com.vision.wb;

import java.io.StringWriter;
import java.math.BigDecimal;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.web.context.WebApplicationContext;

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.CEODashboardBSMGTDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ExcelExportUtil;
import com.vision.util.PDFExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class CEODashboardBSMGTWb extends AbstractWorkerBean<CommonVb> implements ApplicationContextAware{

	private CEODashboardBSMGTDao cEODashboardBSMGTDao;
	public ApplicationContext applicationContext;
	
	
	public List getPageLoadValues(){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<AlphaSubTabVb> listYearToMonths = getCEODashboardBSMGTDao().getYTMonths();
			arrListLocal.add(listYearToMonths);
			String currentMonth = getCEODashboardBSMGTDao().getCurrentYearMonth();
			arrListLocal.add(currentMonth);
			List<AlphaSubTabVb> listYears = getCEODashboardBSMGTDao().getYears();
			arrListLocal.add(listYears);
			String[] months = new DateFormatSymbols().getMonths();
			List<AlphaSubTabVb> listMonths = new ArrayList<AlphaSubTabVb>(12);
			for(int i=0;i<months.length-1;i++){
				AlphaSubTabVb alphaSubTabVb = new AlphaSubTabVb();
				String alphaSubTab = (i+1)<=9 ? "0"+String.valueOf(i+1):String.valueOf(i+1);
				alphaSubTabVb.setAlphaSubTab(alphaSubTab);
				alphaSubTabVb.setDescription(months[i]);
				listMonths.add(alphaSubTabVb);
			}
			arrListLocal.add(listMonths);
			List<AlphaSubTabVb> legalVehicles=getCEODashboardBSMGTDao().getDefaultLegalVehicle();
			arrListLocal.add(legalVehicles);
			List<PromptIdsVb> prompts = new ArrayList<PromptIdsVb>(1);
			prompts.add(createPromptVb(legalVehicles.get(0).getAlphaSubTab()));
			ExceptionCode exceptionCode = getReportData(prompts);
			arrListLocal.add(exceptionCode);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	private PromptIdsVb createPromptVb(String key){
		PromptIdsVb promptIdsVb = new PromptIdsVb();
		promptIdsVb.setSelectedValue1(new PromptTreeVb());
		promptIdsVb.getSelectedValue1().setField1(key);
		return promptIdsVb;
	}
	public ExceptionCode getReportData(List<PromptIdsVb> prompts){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ExceptionCode exceptionCode = null;
		try{
			List<DataFetcher> threads = new ArrayList<DataFetcher>(2);
			long sessionid = System.currentTimeMillis(); 
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			reportsWriterVb.setReportId("CEO0003");
			reportsWriterVb.setProcedure1("PR_RS_CEO0003");
			reportsWriterVb.setSessionId(String.valueOf(sessionid));
			DataFetcher fetcher = new DataFetcher(reportsWriterVb, prompts);
			fetcher.setDaemon(true);
			fetcher.start();
			threads.add(fetcher);
			ReportsWriterVb reportsWriterVbCharts = new ReportsWriterVb();
			reportsWriterVbCharts.setReportId("CEO0004");
			reportsWriterVbCharts.setProcedure1("PR_RS_CEO0004");
			reportsWriterVbCharts.setSessionId(String.valueOf(sessionid+5));
			DataFetcher fetcher1 = new DataFetcher(reportsWriterVbCharts, prompts);
			fetcher1.setDaemon(true);
			fetcher1.start();
			threads.add(fetcher1);
			while(!fetcher.dataFetched || !fetcher1.dataFetched){
				try {
					Thread.sleep(150);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
			List<ReportStgVb> reportsStgLst = (List<ReportStgVb>) fetcher.arrListLocal.get(0);
			exceptionCode = CommonUtils.getResultObject(getCEODashboardBSMGTDao().getServiceName(), Constants.SUCCESSFUL_OPERATION, "Query", "");
			exceptionCode.setOtherInfo(reportsWriterVb);
			//Assumption of First 11 records in Grid 1
			int startSize = 6;
			if(reportsStgLst != null && reportsStgLst.size()>startSize){
				for(int i=startSize;i<reportsStgLst.size();i++){
					reportsStgLst.get(i-startSize).setDataColumn5(reportsStgLst.get(i).getCaptionColumn2());
					reportsStgLst.get(i-startSize).setDataColumn6(reportsStgLst.get(i).getDataColumn1());
					reportsStgLst.get(i-startSize).setDataColumn7(reportsStgLst.get(i).getDataColumn2());
					reportsStgLst.get(i-startSize).setDataColumn8(reportsStgLst.get(i).getDataColumn3());
					reportsStgLst.get(i-startSize).setDataColumn9(reportsStgLst.get(i).getDataColumn4());
				}
				reportsStgLst = reportsStgLst.subList(0, startSize);
			}
			exceptionCode.setRequest(fetcher1.arrListLocal);
			exceptionCode.setResponse(reportsStgLst);
			return exceptionCode;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public String createChartData(List<ColumnHeadersVb> columnHeaders, List<ReportStgVb> lstReportData) 
					throws ParserConfigurationException, TransformerException {
		try{
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbf.newDocumentBuilder();
			org.w3c.dom.Document document = db.newDocument();
			org.w3c.dom.Element rootElement = document.createElement("chart");
			document.appendChild(rootElement);
			rootElement.setAttribute("caption", lstReportData.get(0).getCaptionColumn2());
			
			org.w3c.dom.Element styles = document.createElement("styles"); 	
			org.w3c.dom.Element definition = document.createElement("definition");
			org.w3c.dom.Element style = document.createElement("style");
			style.setAttribute("name", "myCaptionFont");
			style.setAttribute("type", "font");
			style.setAttribute("font", "Verdana");
			style.setAttribute("size", "10");
			style.setAttribute("bold", "1");
			style.setAttribute("color", "00B0F0");
		
			definition.appendChild(style);
			org.w3c.dom.Element application = document.createElement("application");
			org.w3c.dom.Element apply = document.createElement("apply");
			apply.setAttribute("toObject", "Caption");
			apply.setAttribute("styles", "myCaptionFont");
			application.appendChild(apply);
			styles.appendChild(definition);
			styles.appendChild(application);
			rootElement.appendChild(styles);
			
			rootElement.setAttribute("manageResize","1");
			//rootElement.setAttribute("paletteColors", colorPallet1);
			rootElement.setAttribute("bgcolor", "FFFFFF");
			rootElement.setAttribute("showBorder","0");
			rootElement.setAttribute("showValues","0");
			rootElement.setAttribute("adjustdiv","0");
			rootElement.setAttribute("numdivlines","20");
			rootElement.setAttribute("showPrintMenuItem","0");
			rootElement.setAttribute("showAboutMenuItem","0");
					
			org.w3c.dom.Element categories = document.createElement("categories");
			for(int i=2;i<columnHeaders.size();i++){
				ColumnHeadersVb columnHeadersVb = columnHeaders.get(i);
				org.w3c.dom.Element category  = document.createElement("category");
				category.setAttribute("label", columnHeadersVb.getCaption());
				categories.appendChild(category);
			}
			rootElement.appendChild(categories);
			BigDecimal maxValue = null;
			BigDecimal minValue = null;
			for(ReportStgVb reportStgVb:lstReportData){
				org.w3c.dom.Element dataset  = document.createElement("dataset");
				dataset.setAttribute("seriesName", reportStgVb.getCaptionColumn1());
				for(int i=1;i<=columnHeaders.size()-2;i++){
					org.w3c.dom.Element set  = document.createElement("set");
					String value=ValidationUtil.replacePercentage(ValidationUtil.replaceComma(ExcelExportUtil.findValue(reportStgVb,ExcelExportUtil.DATA_COL,i)));
					if(!ValidationUtil.isValid(value)){
						value="0";
					}
					if(maxValue == null){
						maxValue = new BigDecimal(value);
						minValue = new BigDecimal(value);
					}else{
						maxValue = new BigDecimal(value).max(maxValue) ;
						minValue = new BigDecimal(value).min(minValue);
					}
					set.setAttribute("value", value);
					dataset.appendChild(set);
				}
				rootElement.appendChild(dataset);
			}
			
			rootElement.setAttribute("yaxismaxvalue",maxValue.toPlainString());
			rootElement.setAttribute("yaxisminvalue",minValue.toPlainString());
			
			return transformDOMtoString(document);
		}catch(Exception e){
			e.printStackTrace();
		}
		return "";
	}
	private static String transformDOMtoString(org.w3c.dom.Document document) throws TransformerException{
		DOMSource source = new DOMSource(document);
		TransformerFactory transformerFactory = TransformerFactory.newInstance();
		Transformer transformer = transformerFactory.newTransformer();
		StringWriter sw = new StringWriter();
		StreamResult result = new StreamResult(sw);
		transformer.transform(source, result);
		String output = sw.toString().replaceAll("\"", "'");
		output = output.replace("<?xml version='1.0' encoding='UTF-8' standalone='no'?>", "");
		return output;
	}
	public ExceptionCode exportToPdf(String imageData, ReportsWriterVb reportWriterVb){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			String imageFolderUrl = ((WebApplicationContext)applicationContext).getServletContext().getRealPath("assets");
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getCEODashboardBSMGTDao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4InteractiveDashboard(imageData, reportWriterVb, imageFolderUrl);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.applicationContext = applicationContext;
	}
	class DataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
		ArrayList<Object> arrListLocal = new ArrayList<Object>(0);
		ReportsWriterVb reportWriterVb;
		List<PromptIdsVb> prompts=null;
		List<ReportStgVb> reportsStgLst = null;
		List<ColumnHeadersVb> columnHeaders = null;
		
		String errorMsg = "";
		public DataFetcher(ReportsWriterVb pReportWriterVb, List<PromptIdsVb> pPrompts){
			reportWriterVb = pReportWriterVb;
			prompts = pPrompts;
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			sb.append(" , dataFetched: ").append(dataFetched).append(" , errorOccured :").append(errorOccured);
			return sb.toString();
		}
		public void run() {
			try{
				PromptTreeVb promptTree = getCEODashboardBSMGTDao().callProcToPopulateReportData(reportWriterVb, prompts);
				if(promptTree == null || "1".equalsIgnoreCase(promptTree.getStatus())){
					ExceptionCode exceptionCode = CommonUtils.getResultObject(getCEODashboardBSMGTDao().getServiceName(), Constants.NO_RECORDS_FOUND, "Query", "");
					dataFetched = true;
					errorOccured = true;
					errorMsg = exceptionCode.getErrorMsg();
				}
				List<ReportStgVb> reportsStgLst = getCEODashboardBSMGTDao().getReportsStgData(promptTree);
				List<ColumnHeadersVb> columnHeaders = getCEODashboardBSMGTDao().getColumnHeaders(promptTree);
				if(columnHeaders == null){
					columnHeaders = new ArrayList<ColumnHeadersVb>(0);
				}
				arrListLocal.add(reportsStgLst);
				arrListLocal.add(columnHeaders);
				getCEODashboardBSMGTDao().callProcToCleanUpTables(reportWriterVb);
				dataFetched = true;
				errorOccured = false;
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				errorMsg = e.getMessage();
			}
		}
	}
	public CEODashboardBSMGTDao getCEODashboardBSMGTDao() {
		return cEODashboardBSMGTDao;
	}

	public void setCEODashboardBSMGTDao(CEODashboardBSMGTDao dashboardBSMGTDao) {
		cEODashboardBSMGTDao = dashboardBSMGTDao;
	}

	@Override
	protected AbstractDao<CommonVb> getScreenDao() {
		return null;
	}

	@Override
	protected void setAtNtValues(CommonVb object) {

	}

	@Override
	protected void setVerifReqDeleteType(CommonVb object) {

	}
}
