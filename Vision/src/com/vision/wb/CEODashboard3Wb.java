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
import com.vision.dao.CEODashboard3Dao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.PDFExportUtil;
import com.vision.vb.CommonVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class CEODashboard3Wb extends AbstractWorkerBean<CommonVb> {

	private CEODashboard3Dao ceoDashboard3Dao;
	public CEODashboard3Dao getCeoDashboard3Dao() {
		return ceoDashboard3Dao;
	}

	public void setCeoDashboard3Dao(CEODashboard3Dao ceoDashboard3Dao) {
		this.ceoDashboard3Dao = ceoDashboard3Dao;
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
		try{
			PromptIdsVb prompVb = new PromptIdsVb();
			prompVb.setPromptScript("PR_RS_PROMPT_PR_L30D(?,?,?,?,?)");
			prompVb.setPromptId("PR002");
			List<PromptTreeVb> result = getCeoDashboard3Dao().getComboPromptData(prompVb, null);
			arrListLocal.add(result);
			String businessDay = result.get(0).getField1();
			List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			
			//Get each sub report data in different threads.
			for(int loopCount=1;loopCount<= 3; loopCount++){
				DataFetcher fetcher = new DataFetcher(businessDay, String.valueOf(loopCount));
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
			return arrListLocal;
		}catch(Exception ex){
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}
	public ArrayList getReportData(ReportsWriterVb vObject){
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			List<DataFetcher> threads = new ArrayList<DataFetcher>(3);
			//Get each sub report data in different threads.
			for(int loopCount=1;loopCount<= 3; loopCount++){
				DataFetcher fetcher = new DataFetcher( vObject.getPromptId1(), String.valueOf(loopCount));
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
	
	public ExceptionCode exportToPdf(String imageData, ReportsWriterVb reportWriterVb){
		try {
			PDFExportUtil exportUtil = new PDFExportUtil();
			reportWriterVb.setMaker(SessionContextHolder.getContext().getVisionId());
			getCeoDashboard3Dao().fetchMakerVerifierNames(reportWriterVb);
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
		String method;
		String errorMsg = "";
		public DataFetcher(String yearMonth, String method){
			this.yearMonth = yearMonth;
			this.method = method;
		}
		@Override
		public String toString(){
			StringBuilder sb = new StringBuilder();
			sb.append("yearMonth: ").append(yearMonth);
			sb.append(", method: ").append(method);
			sb.append(" , dataFetched: ").append(dataFetched).append(" , errorOccured :").append(errorOccured);
			return sb.toString();
		}
		public void run() {
			try{
				if(METHOD_ONE.equalsIgnoreCase(method)){
					List<ReportStgVb> result= getCeoDashboard3Dao().getTableOneData(yearMonth);
					arrListLocal.add(result);
				}else if(METHOD_TWO.equalsIgnoreCase(method)){
					List<ReportStgVb> result3 = getCeoDashboard3Dao().getTableFourData(yearMonth);
					arrListLocal.add(result3);
				}else if(METHOD_THREE.equalsIgnoreCase(method)){
					List<ReportStgVb> result3 = getCeoDashboard3Dao().getTableThreeData(yearMonth);
					if(!result3.isEmpty()){
						String xmlData = createLinearGaugeChartData("","-100", "100", result3.get(0).getDataColumn1());
						String xmlData2 = createLinearGaugeChartData("","-100", "100", result3.get(0).getDataColumn2());
						String xmlData3 = createLinearGaugeChartData("","-100", "100", result3.get(0).getDataColumn3());
						String xmlData4 = createLinearGaugeChartData("","-100", "100", result3.get(0).getDataColumn4());
						arrListLocal.add(xmlData);
						arrListLocal.add(xmlData2);
						arrListLocal.add(xmlData3);
						arrListLocal.add(xmlData4);
					}else{
						arrListLocal.add(" ");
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
				arrListLocal.add(new ArrayList<ReportStgVb>(0));
			}
		}
	}
	public static String createLinearGaugeChartData(String caption, String minRange, String maxRange, 
			String ratio) throws ParserConfigurationException, TransformerException {
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		if(caption != null){
			rootElement.setAttribute("caption", caption);
		}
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
		color.setAttribute("maxValue","0");
		color.setAttribute("code", "E00000");
		colorRange.appendChild(color);
		
		org.w3c.dom.Element color1 = document.createElement("color");
		color1.setAttribute("minValue","0");
		color1.setAttribute("maxValue",maxRange);
		color1.setAttribute("code", "678000");
		colorRange.appendChild(color1);
		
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
}
