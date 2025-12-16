package com.vision.wb;

import java.io.StringWriter;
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

import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.CEODashboard1Dao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.PDFExportUtil;
import com.vision.util.ValidationUtil;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.CEODashboard1Vb;
import com.vision.vb.CommonVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class CEODashboard1Wb extends AbstractWorkerBean<CommonVb> {

	private CEODashboard1Dao ceoDashboard1Dao;
	public CEODashboard1Dao getCeoDashboard1Dao() {
		return ceoDashboard1Dao;
	}

	public void setCeoDashboard1Dao(CEODashboard1Dao ceoDashboard1Dao) {
		this.ceoDashboard1Dao = ceoDashboard1Dao;
	}
	private final String METHOD_ONE = "1";
	private final String METHOD_TWO = "2";
	private final String METHOD_THREE = "3";
	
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
	public ArrayList getPageLoadValues(){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List collTemp = null;
		try{
			String currentYear = getCommonDao().findVisionVariableValue("CURRENT_YEAR");
			arrListLocal.add(currentYear);
			String currentMonth = getCommonDao().findVisionVariableValue("CURRENT_MONTH");
			if(ValidationUtil.isValid(currentMonth) && Integer.parseInt(currentMonth)<10){
				currentMonth = "0"+Integer.parseInt(currentMonth);
			}
			arrListLocal.add(currentMonth);
			String yearMonth = currentYear+currentMonth;
			collTemp = getAlphaSubTabDao().findAlphaSubTabsByAlphaSubTabs(10,"A");
			AlphaSubTabVb alphaSubTabVb =(AlphaSubTabVb)collTemp.get(0); 
			String dataSource = alphaSubTabVb.getAlphaSubTab();			
			List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			
			//Get each sub report data in different threads.
			for(int loopCount=1;loopCount<= 3; loopCount++){
				DataFetcher fetcher = new DataFetcher( yearMonth, String.valueOf(loopCount), dataSource);
				fetcher.setDaemon(true);
				fetcher.start();
				threads.add(fetcher);
			}
			//childReports = new ArrayList<ReportsWriterVb>(subreports.size());
			for(DataFetcher df:threads){
				while(!df.dataFetched){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				arrListLocal.addAll(df.arrListLocal);
			}
			arrListLocal.add(collTemp);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getReportData(CEODashboard1Vb vObject){
		String year = vObject.getSelectYear();
		String month = vObject.getSelectMonth();
		String dataSource = vObject.getDataSource();
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		List collTemp = null;
		try{
			String yearMonth = year+month;
			List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			
			//Get each sub report data in different threads.
			for(int loopCount=1;loopCount<= 3; loopCount++){
				DataFetcher fetcher = new DataFetcher( yearMonth, String.valueOf(loopCount), dataSource);
				fetcher.setDaemon(true);
				fetcher.start();
				threads.add(fetcher);
			}
			//childReports = new ArrayList<ReportsWriterVb>(subreports.size());
			for(DataFetcher df:threads){
				while(!df.dataFetched){
					try {
						Thread.sleep(150);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
				arrListLocal.addAll(df.arrListLocal);
			}
			arrListLocal.add(vObject);
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public static String createReturnAssetRatioWidgetChartData(String caption, String minRange, String maxRange, 
			String ratio) throws ParserConfigurationException, TransformerException {
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		rootElement.setAttribute("caption", caption);
		rootElement.setAttribute("forceDecimals", "5");
		rootElement.setAttribute("decimals", "5");
		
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
		rootElement.setAttribute("numberSuffix","%");
		rootElement.setAttribute("showBorder","0");
		rootElement.setAttribute("lowerLimit",minRange);
		rootElement.setAttribute("upperLimit",maxRange);
	
		
		org.w3c.dom.Element colorRange = document.createElement("colorRange");
		org.w3c.dom.Element color = document.createElement("color");
		color.setAttribute("minValue",minRange);
		color.setAttribute("maxValue",maxRange);
		color.setAttribute("code", "F6BD0F");
		colorRange.appendChild(color);
		
		rootElement.appendChild(colorRange);

		org.w3c.dom.Element pointers = document.createElement("pointers");
		org.w3c.dom.Element pointer = document.createElement("pointer");
		pointer.setAttribute("value",ratio);
		pointers.appendChild(pointer);
		rootElement.appendChild(pointers);
		return transformDOMtoString(document);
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
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getCeoDashboard1Dao().fetchMakerVerifierNames(reportWriterVb);
			exportUtil.exportToPdf4InteractiveDashboard(imageData, reportWriterVb);
		} catch (Exception e) {
			throw new RuntimeCustomException(e.getMessage());
		}
		return CommonUtils.getResultObject("", 1, "", "");
	}
	class DataFetcher extends Thread {
		boolean dataFetched = false;
		boolean errorOccured = false;
		ArrayList<Object> arrListLocal = new ArrayList<Object>(0);
		String yearMonth;
		String dataSource;
		String method;
		String errorMsg = "";
		public DataFetcher(String yearMonth, String method, String dataSource){
			this.yearMonth = yearMonth;
			this.method = method;
			this.dataSource = dataSource;
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			sb.append("yearMonth: ").append(yearMonth);
			sb.append(", dataSource: ").append(dataSource);
			sb.append(", method: ").append(method);
			sb.append(" , dataFetched: ").append(dataFetched).append(" , errorOccured :").append(errorOccured);
			return sb.toString();
		}
		public void run() {
			try{
				if(METHOD_ONE.equalsIgnoreCase(method)){
					List<ReportStgVb> result= getCeoDashboard1Dao().getTableOneData(yearMonth, dataSource);
					arrListLocal.add(result);

				}else if(METHOD_TWO.equalsIgnoreCase(method)){
					List<ReportStgVb> result1= getCeoDashboard1Dao().getTableTwoData(yearMonth, dataSource);
					arrListLocal.add(result1);
				}else if(METHOD_THREE.equalsIgnoreCase(method)){
					List<ReportStgVb> result3 = getCeoDashboard1Dao().getTableThreeData(yearMonth, dataSource);
					if(result3.size() > 2){
						String xmlData = createReturnAssetRatioWidgetChartData(result3.get(0).getCaptionColumn1(),"0", "100", result3.get(0).getDataColumn2());
						String xmlData2 = createReturnAssetRatioWidgetChartData(result3.get(1).getCaptionColumn1(),"0", "100", result3.get(1).getDataColumn2());
						String xmlData3 = createReturnAssetRatioWidgetChartData(result3.get(2).getCaptionColumn1(),"0", "100", result3.get(2).getDataColumn2());
						arrListLocal.add(xmlData);
						arrListLocal.add(xmlData2);
						arrListLocal.add(xmlData3);
					}else{
						arrListLocal.add(" ");
						arrListLocal.add(" ");
						arrListLocal.add(" ");
					}
				}
				dataFetched = true;
				errorOccured = false;
			}catch(Exception e){
				dataFetched = true;
				errorOccured = true;
				errorMsg = e.getMessage();
				if(METHOD_ONE.equalsIgnoreCase(method) || METHOD_TWO.equalsIgnoreCase(method)){
					arrListLocal.add(new ArrayList<ReportStgVb>(0));
				}else if(METHOD_THREE.equalsIgnoreCase(method)){
					arrListLocal.add(" ");
					arrListLocal.add(" ");
					arrListLocal.add(" ");
				}
			}
		}
	}	
}
