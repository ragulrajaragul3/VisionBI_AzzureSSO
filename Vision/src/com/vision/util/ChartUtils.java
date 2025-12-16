package com.vision.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import jespa.security.SecurityProviderException;

import com.vision.vb.CommonVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;

public class ChartUtils{
	
	private static String[] colors = {"FFC266","e8eaa3","C2A1C4","BDC89C","9DBECF","63C0C0","E2D5AB","C295F2","333333","00ACE8","99CC00","AB5252","693B69","ECCC69","006600","A186BE","FDC689","6DCFF6","8BBA00","86A0B4","A6C156","0066CC","FF8E46","008E8E","D64646","8E468E","588526","B3AA00"};
	private static String[] colorPallet4={"C295F2","333333","00ACE8","99CC00","AB5252","693B69","ECCC69","006600","A186BE","FDC689","6DCFF6","8BBA00","86A0B4","A6C156","0066CC","D95000","E4A379","9B72CF","FF9966","CC6600","FDC689","ABA000","F26D7D","FFF200","0054A6","F7941C","CC3300","AFD8F8","F6BD0F","8BBA00","FF8E46","008E8E","D64646","8E468E","588526","B3AA00","008ED6","9D080D","A186BE"};
	private static String[] colorsDepos = {"1B6AA5", "#ee0808","#F6BD0F","#A8B1B8"};
	private static String[] colorsStacked = {"#158ABB","#A66EDD","#F984A1","#CFCA39","#ED9234","#DF2E1F"};
	
	public static String createMultiLevelPieChartData(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
	
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		
		org.w3c.dom.Element styles = document.createElement("styles"); 	
		org.w3c.dom.Element definition = document.createElement("definition");
		org.w3c.dom.Element style = document.createElement("style");
		style.setAttribute("name", "myCaptionFont");
		style.setAttribute("type", "font");
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "12");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "000000");
		style.setAttribute("showToolTip", "1");
		definition.appendChild(style);
		org.w3c.dom.Element application = document.createElement("application");
		org.w3c.dom.Element apply = document.createElement("apply");
		apply.setAttribute("toObject", "Caption");
		apply.setAttribute("styles", "myCaptionFont");
		application.appendChild(apply);
		styles.appendChild(definition);
		styles.appendChild(application);
		rootElement.appendChild(styles);
		
		rootElement.setAttribute("palette",1+"");
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("hoverFillColor", "EEEEEE");
		rootElement.setAttribute("plotborderColor", "CCCCCC");
		rootElement.setAttribute("showPlotBorder", "1");
		rootElement.setAttribute("useHoverColor", "1");
		rootElement.setAttribute("showToolTip", "1");

		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("showcanvasborder", "0");
		rootElement.setAttribute("showplotborder", "0");
		rootElement.setAttribute("labelDisplay", "Auto");
		rootElement.setAttribute("useEllipsesWhenOverflow", "0");

	    	  
//		rootElement.setAttribute("caption", "Chart Testing");
//		rootElement.setAttribute("width","500");
//		rootElement.setAttribute("height","300");
		rootElement.setAttribute("showValues", "0");
		rootElement.setAttribute("showLabels", "1");
		rootElement.setAttribute("showLegend", "1");
//		rootElement.setAttribute("formatNumberScale", "1");
		rootElement.setAttribute("legendPosition", "RIGHT");
		rootElement.setAttribute("animation", "1");
		rootElement.setAttribute("theme", "fint");
//		rootElement.setAttribute("pieSliceDepth", "30");
//		rootElement.setAttribute("startingAngle", "125");
//		rootElement.setAttribute("chartrightmargin", "40");
//		rootElement.setAttribute("bgalpha", "70");
//		rootElement.setAttribute("startingAngle", "125");
//		rootElement.setAttribute("startingAngle", "125");
		

		org.w3c.dom.Element categoriesMain = document.createElement("category");
		categoriesMain.setAttribute("color", "FFFFFF");
		rootElement.appendChild(categoriesMain);
		
		org.w3c.dom.Element categories = document.createElement("category");
		categoriesMain.appendChild(categories);
		
		String resultCatagory = result.get(0).getCaptionColumn1() ;
		categories.setAttribute("label", resultCatagory);
		categories.setAttribute("color", "4285F4");
		
		BigDecimal catSum = new BigDecimal(0.0d);
		int count = 0;
		for(ReportStgVb vObject: result){
			if(!resultCatagory.equalsIgnoreCase(vObject.getCaptionColumn1())){
				categories.setAttribute("value", catSum.toString());
				catSum = new BigDecimal(0.0d);
				categories = document.createElement("category");
				categories.setAttribute("label", vObject.getCaptionColumn1());
				resultCatagory =vObject.getCaptionColumn1();
				categoriesMain.appendChild(categories);
				categories.setAttribute("color", "34A853");
			}
			org.w3c.dom.Element subCategories = document.createElement("category");
			categories.appendChild(subCategories);
			count++;
			subCategories.setAttribute("color", colors[count]);
			subCategories.setAttribute("label", vObject.getCaptionColumn2());
			subCategories.setAttribute("tooltext", vObject.getCaptionColumn2()+" - "+vObject.getDataColumn3());
			subCategories.setAttribute("value", vObject.getDataColumn1());
			subCategories.setAttribute("link", "JavaScript:fnClickOnRevenuebySBU(\""+vObject.getDataColumn2()+"\",\""+vObject.getCaptionColumn2()+"\");");
			if(ValidationUtil.isNumericDecimal(vObject.getDataColumn1())){
				catSum = catSum.add(new BigDecimal(vObject.getDataColumn1())); 
			}
		}
		categories.setAttribute("value", catSum.toString());
		return transformDOMtoString(document);
		
	}	
	
	public static String createAssetUnderManagement(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);

		rootElement.setAttribute("showValues", "0");
		rootElement.setAttribute("showpercentvalues", "1");
		rootElement.setAttribute("showpercentintooltip", "0");
		rootElement.setAttribute("bgcolor", "#FFFFFF");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("basefontcolor", "2F2F2F");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("animation", "0");
		rootElement.setAttribute("palettecolors", "#E0D43E,#F4A261,#0AED69,#EE6C4D,#DFC0B1,#030458");
		rootElement.setAttribute("showToolTip", "1");

		//rootElement.setAttribute("palettecolors", "005C8E,00759B,0296D2,40C7F9,00496C");
		rootElement.setAttribute("showLabels", "0");
		rootElement.setAttribute("showLegend", "1");
		rootElement.setAttribute("legendPosition", "Right");
		
		for (int i = 0; i < result.size(); i++) {
			org.w3c.dom.Element categories = document.createElement("set");
			categories.setAttribute("label", result.get(i).getCaptionColumn2());
			categories.setAttribute("value", result.get(i).getCaptionColumn3());
			categories.setAttribute("link", "JavaScript:fnClickOnAssetUnderMgtCharts(\""+result.get(i).getCaptionColumn1()+"\",\""+result.get(i).getCaptionColumn2()+"\");");
			rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}	
	
	public static String createCustomerLiabilityAnalysis(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("showValues", "0");
		rootElement.setAttribute("showpercentageinlabel", "1");
		rootElement.setAttribute("showpercentintooltip", "0");
		rootElement.setAttribute("bgcolor", "#FFFFFF");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("showLabels", "0");
		rootElement.setAttribute("showLegend", "1");
		rootElement.setAttribute("legendPosition", "RIGHT");
		rootElement.setAttribute("showToolTip", "1");

		//rootElement.setAttribute("palettecolors", "FFF200,0054A6,F7941C,CC3300,006600,663300,A186BE,CC6600,FDC689,ABA000,F26D7D,");
		rootElement.setAttribute("palettecolors", "4249AD,AD42A2,#9E3337,D4AC31,429EAD,E0D0D0");

		for (int i = 0; i < result.size(); i++) {
			org.w3c.dom.Element categories = document.createElement("set");
			categories.setAttribute("label", result.get(i).getCaptionColumn2());
			categories.setAttribute("value", result.get(i).getCaptionColumn3());
			categories.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnCustomerLiabilityCharts(\""+result.get(i).getCaptionColumn1()+"\",\""+result.get(i).getCaptionColumn2()+"\");");
			rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}	
	
	
	public static String createDirectExpensesTrendAnalysis(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("showvalues","0");
		rootElement.setAttribute("plotfillalpha", "95");
		rootElement.setAttribute("formatnumberscale", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);
		
		HashMap<String,List<String>> seriesValues = new HashMap<String, List<String>>();
		List<String> months = new ArrayList<String>();
		for (int i = 0; i < result.size(); i++) {
			if(!months.contains(result.get(i).getDataColumn3())){
				months.add(result.get(i).getDataColumn3());
			}
			if(!seriesValues.containsKey(result.get(i).getDataColumn4())){
				seriesValues.put(result.get(i).getDataColumn4(),  new ArrayList<String>());
				seriesValues.get(result.get(i).getDataColumn4()).add(result.get(i).getDataColumn5());
			}else{
				seriesValues.get(result.get(i).getDataColumn4()).add(result.get(i).getDataColumn5());
			}
		}
  		for (String key : seriesValues.keySet()) {
  			org.w3c.dom.Element dataset = document.createElement("dataset");
  			dataset.setAttribute("seriesname", key);
  			int loopCnt=0;
  			for(String value : seriesValues.get(key)){
  				org.w3c.dom.Element set = document.createElement("set");
  				set.setAttribute("value", value);
  				set.setAttribute("formatNumberScale", "0");
  				set.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnDrillDownDirectExpensesTrendAnalysis(\""+months.get(loopCnt)+"\");");
  				dataset.appendChild(set);
  				loopCnt++;
  			}

  			rootElement.appendChild(dataset);
  		}
  		for (String str : months) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", str);
			categoriesMain.appendChild(category1);
		}

		return transformDOMtoString(document);
	}
	
	public static String createWidgetRevenueTrendAnalysisActualVsBudget(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		rootElement.setAttribute("rotateValues", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("placeValuesInside", "1");
		rootElement.setAttribute("forceYAxisValueDecimals", "0");
		rootElement.setAttribute("yAxisValueDecimals", "2");
		rootElement.setAttribute("theme", "fint");
		rootElement.setAttribute("paletteColors", "#0075c2,#1aaf5d,#f2c500,#f45b00,#8e0000,#0e948c,#8cbb2c,#f3de00,#c02d00,#5b0101");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);

		List<String> months = new ArrayList<String>();
		for (int i = 0; i < result.size(); i++) {
			if(!months.contains(result.get(i).getDataColumn3())){
				months.add(result.get(i).getDataColumn3());
			}
		}
  	
  		for (String str : months) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", str);
			categoriesMain.appendChild(category1);
		}
		org.w3c.dom.Element categories = document.createElement("dataset");
		rootElement.appendChild(categories);
		
		org.w3c.dom.Element categories1 = document.createElement("dataset");
		rootElement.appendChild(categories1);
	
			String resultCatagory = result.get(0).getDataColumn1();
			categories.setAttribute("seriesname", resultCatagory);
			categories.setAttribute("showValues", "0");
			String resultCatagory1 = result.get(result.size()-1).getDataColumn1();
			categories1.setAttribute("seriesname", resultCatagory1);
			categories1.setAttribute("showValues", "0");
		
		for(ReportStgVb vObject: result){
			if(resultCatagory.equalsIgnoreCase(vObject.getDataColumn1())){
				org.w3c.dom.Element set = document.createElement("set");
				set.setAttribute("value", vObject.getDataColumn5());
				set.setAttribute("color", "004674");
				set.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnRevenueTrendActualVsBudgetCharts(\""+vObject.getDataColumn2()+"\",\""+vObject.getDataColumn3()+"\");");
				categories.appendChild(set);
			}else{
				org.w3c.dom.Element subSet = document.createElement("set");
				subSet.setAttribute("value", vObject.getDataColumn5());
				subSet.setAttribute("color", "0f6937");
				subSet.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnRevenueTrendActualVsBudgetCharts(\""+vObject.getDataColumn2()+"\",\""+vObject.getDataColumn3()+"\");");
				categories1.appendChild(subSet);
			}
		}
 
		return transformDOMtoString(document);
	}
	
	public static String createWidgetRevenueVsExpenseTrendAnalysis(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
	
		rootElement.setAttribute("rotateValues", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("placeValuesInside", "1");
		rootElement.setAttribute("forceYAxisValueDecimals", "0");
		rootElement.setAttribute("yAxisValueDecimals", "2");
		rootElement.setAttribute("theme", "fint");
	//	rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);

		List<String> months = new ArrayList<String>();
		for (int i = 0; i < result.size(); i++) {
			if(!months.contains(result.get(i).getDataColumn3())){
				months.add(result.get(i).getDataColumn3());
			}
		}
  	
  		for (String str : months) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", str);
			categoriesMain.appendChild(category1);
		}
		org.w3c.dom.Element categories = document.createElement("dataset");
		rootElement.appendChild(categories);
		
		org.w3c.dom.Element categories1 = document.createElement("dataset");
		rootElement.appendChild(categories1);
	
			String resultCatagory = result.get(0).getDataColumn4();
			categories.setAttribute("seriesname", resultCatagory);
			categories.setAttribute("showValues", "0");
			//categories.setAttribute("color","A66EDD");
			categories.setAttribute("color","CE0000");

			String resultCatagory1 = result.get(result.size()-1).getDataColumn4();
			categories1.setAttribute("seriesname", resultCatagory1);
			categories1.setAttribute("showValues", "0");
			//categories1.setAttribute("color","F6BD0F");
			categories1.setAttribute("color","5F5F5F");

		for(ReportStgVb vObject: result){
			if(resultCatagory.equalsIgnoreCase(vObject.getDataColumn4())){
				org.w3c.dom.Element set = document.createElement("set");
				set.setAttribute("value", vObject.getDataColumn5());
				//set.setAttribute("color", "A66EDD");
				set.setAttribute("color", "CE0000");
				set.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnRevCharts(\""+vObject.getDataColumn2()+"\",\""+vObject.getDataColumn3()+"\");");
				categories.appendChild(set);
			}else{
				org.w3c.dom.Element subSet = document.createElement("set");
				subSet.setAttribute("value", vObject.getDataColumn5());
				//subSet.setAttribute("color", "F6BD0F");
				subSet.setAttribute("color", "5F5F5F");
				subSet.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnRevCharts(\""+vObject.getDataColumn2()+"\",\""+vObject.getDataColumn3()+"\");");
				categories1.appendChild(subSet);
			}
		}
		
		return transformDOMtoString(document);
	}
	
	public static String createDepositTrendAnalysis(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
	
		rootElement.setAttribute("rotateValues", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("placeValuesInside", "1");
		rootElement.setAttribute("forceYAxisValueDecimals", "0");
		rootElement.setAttribute("yAxisValueDecimals", "2");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);

		List<String> months = new ArrayList<String>();
		for (int i = 0; i < result.size(); i++) {
			if(!months.contains(result.get(i).getDataColumn1())){
				months.add(result.get(i).getDataColumn1());
			}
		}
  	
  		for (String str : months) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", str);
			categoriesMain.appendChild(category1);
		}
		org.w3c.dom.Element categories = document.createElement("dataset");
		rootElement.appendChild(categories);
		
		org.w3c.dom.Element categories1 = document.createElement("dataset");
		rootElement.appendChild(categories1);
	
			String resultCatagory = result.get(0).getDataColumn3();
			categories.setAttribute("seriesname", resultCatagory);
			categories.setAttribute("showValues", "0");
			//categories.setAttribute("color","A66EDD");
			categories.setAttribute("color","#F8BD19");
			
			String resultCatagory1 = result.get(result.size()-1).getDataColumn3();
			categories1.setAttribute("seriesname", resultCatagory1);
			categories1.setAttribute("showValues", "0");
			//categories1.setAttribute("color","F6BD0F");
			categories1.setAttribute("color","#008EE4");

		for(ReportStgVb vObject: result){
			if(resultCatagory.equalsIgnoreCase(vObject.getDataColumn3())){
				org.w3c.dom.Element set = document.createElement("set");
				set.setAttribute("value", vObject.getDataColumn4());
				//set.setAttribute("color", "A66EDD");
				set.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnDepositTrendAnalysisCharts(\""+vObject.getDataColumn5()+"\");");
				set.setAttribute("color", "#F8BD19");
				categories.appendChild(set);
			}else{
				org.w3c.dom.Element subSet = document.createElement("set");
				subSet.setAttribute("value", vObject.getDataColumn4());
				//subSet.setAttribute("color", "F6BD0F");
				subSet.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnDepositTrendAnalysisCharts(\""+vObject.getDataColumn5()+"\");");
				subSet.setAttribute("color", "#008EE4");
				categories1.appendChild(subSet);
			}
		}
		
		return transformDOMtoString(document);
	}
	

	public static String createWaterFallChartData(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		
		org.w3c.dom.Element styles = document.createElement("styles"); 	
		org.w3c.dom.Element definition = document.createElement("definition");
		org.w3c.dom.Element style = document.createElement("style");
		style.setAttribute("name", "myCaptionFont");
		style.setAttribute("type", "font");
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "10");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "000000");
		style.setAttribute("showToolTip", "1");
		
		definition.appendChild(style);
		org.w3c.dom.Element application = document.createElement("application");
		org.w3c.dom.Element apply = document.createElement("apply");
		apply.setAttribute("toObject", "Caption");
		apply.setAttribute("styles", "myCaptionFont");
		application.appendChild(apply);
		styles.appendChild(definition);
		styles.appendChild(application);
		rootElement.appendChild(styles);
		
		rootElement.setAttribute("palette",1+"");
		//rootElement.setAttribute("paletteColors", colorPallet1);
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("showsumatend","0");
		rootElement.setAttribute("showvalues","1");
		rootElement.setAttribute("showplotborder","0");
		rootElement.setAttribute("placevaluesinside","1");
		rootElement.setAttribute("canvasborderthickness","1");
		rootElement.setAttribute("canvasbordercolor","B4BBC1");
		rootElement.setAttribute("canvasborderalpha","0");
		rootElement.setAttribute("borderthickness","1");
		rootElement.setAttribute("connectordashed","1");
		rootElement.setAttribute("showborder","0");
		rootElement.setAttribute("plotgradientcolor"," ");
		rootElement.setAttribute("showalternatehgridcolor","0");
		rootElement.setAttribute("labeldisplay","WRAP");
		rootElement.setAttribute("divlinecolor","CCCCCC");
		rootElement.setAttribute("showcanvasborder","0");
		rootElement.setAttribute("basefontcolor","FFFFFF");
		rootElement.setAttribute("outcnvbasefontcolor","333333");
		rootElement.setAttribute("tooltipcolor","333333");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories = document.createElement("set");
		
		//rootElement.setAttribute("yAxisName",resultCatagory);

		for(ReportStgVb vObject: result){
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn8());
				categories.setAttribute("value", vObject.getDataColumn1());
				categories.setAttribute("color", "6baa01");
				rootElement.appendChild(categories);
				
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn9());
				categories.setAttribute("value", vObject.getDataColumn2());
				categories.setAttribute("color", "6baa01");
				rootElement.appendChild(categories);
			
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn10());
				categories.setAttribute("value", vObject.getDataColumn3());
				categories.setAttribute("color", "6baa01");
				//categories.setAttribute("isSum", "1");
				rootElement.appendChild(categories);
				
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn11());
				categories.setAttribute("value", vObject.getDataColumn4());
				categories.setAttribute("color", "CE3132");
				rootElement.appendChild(categories);
				
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn12());
				categories.setAttribute("value", vObject.getDataColumn5());
				categories.setAttribute("color", "CE3132");
				rootElement.appendChild(categories);
				
				
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn13());
				categories.setAttribute("value", vObject.getDataColumn6());
				categories.setAttribute("cumulative", "0");
				categories.setAttribute("color", "CE3132");
				//categories.setAttribute("isSum", "1");
				rootElement.appendChild(categories);
				
				
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn14());
				categories.setAttribute("value", vObject.getDataColumn7());
				categories.setAttribute("cumulative", "1");
				categories.setAttribute("color", "008EE4");
				//categories.setAttribute("isSum", "1");
				rootElement.appendChild(categories);
				
		}
		return transformDOMtoString(document);
	}

	public static String createReturnAssetRatioWidgetChartData(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb,String minRange,String maxRange,String ratio,String Rev,String margin) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		
		org.w3c.dom.Element styles = document.createElement("styles"); 	
		org.w3c.dom.Element definition = document.createElement("definition");
		org.w3c.dom.Element style = document.createElement("style");
		style.setAttribute("name", "myCaptionFont");
		style.setAttribute("type", "font");
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "10");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "000000");
		style.setAttribute("showToolTip", "1");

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
		rootElement.setAttribute("origW","420");
		rootElement.setAttribute("origH","90");
		rootElement.setAttribute("numberSuffix","%");
		rootElement.setAttribute("showBorder","0");
		rootElement.setAttribute("bgColor","FFFFFF");
		rootElement.setAttribute("ticksBelowGauge","1");
		rootElement.setAttribute("valuePadding","0");
		rootElement.setAttribute("showToolTip", "1");

		rootElement.setAttribute("gaugeFillMix","");
		rootElement.setAttribute("showGaugeBorder","0");
		rootElement.setAttribute("pointerOnTop","0");
		rootElement.setAttribute("pointerRadius","5");
		rootElement.setAttribute("pointerBorderColor","000000");
		rootElement.setAttribute("pointerBgColor","000000");
		rootElement.setAttribute("annRenderDelay","0");
		rootElement.setAttribute("showShadow","0");
		rootElement.setAttribute("minorTMNumber","0");
		rootElement.setAttribute("baseFontColor","000000");
		rootElement.setAttribute("animation","0");
		
		org.w3c.dom.Element categ = document.createElement("annotations");

		//rootElement.setAttribute("yAxisName",resultCatagory);

		for(ReportStgVb vObject: result){
			
			rootElement.setAttribute("lowerLimit",minRange);
			rootElement.setAttribute("upperLimit",maxRange);
		
			
			org.w3c.dom.Element colorRange = document.createElement("colorRange");
			org.w3c.dom.Element color = document.createElement("color");
			color.setAttribute("minValue","0");
			color.setAttribute("maxValue","100");
			color.setAttribute("alpha", "0");
			colorRange.appendChild(color);
			rootElement.appendChild(colorRange);

			org.w3c.dom.Element pointers = document.createElement("pointers");
			org.w3c.dom.Element pointer = document.createElement("pointer");
			pointer.setAttribute("value",ratio.trim());
			pointers.appendChild(pointer);
			rootElement.appendChild(pointers);
			org.w3c.dom.Element categories = document.createElement("annotationGroup");
			org.w3c.dom.Element categories1 = document.createElement("annotation");
			categories.setAttribute("showBelow","0");
			categories.setAttribute("x", "210");
			categories.setAttribute("y", "-765");
			categories1.setAttribute("type", "circle");
			categories1.setAttribute("radius", "800");
			categories1.setAttribute("color", "FFFFFF");
			categories.appendChild(categories1);
			categ.appendChild(categories);
				
			org.w3c.dom.Element categories21 = document.createElement("annotationGroup");
			org.w3c.dom.Element categories2 = document.createElement("annotation");
			categories21.setAttribute("showBelow","1");
			categories2.setAttribute("type", "rectangle");
			categories2.setAttribute("x", "$gaugeStartX");
			categories2.setAttribute("y", "$gaugeStartY");
			categories2.setAttribute("toX", "$gaugeEndX");
			categories2.setAttribute("toY", "$gaugeEndY");
			if("margin".equalsIgnoreCase(margin)){
				categories2.setAttribute("fillColor", "E00000,FCEF27,678000");
			}else{
				if(Rev==""){
					categories2.setAttribute("fillColor", "678000,FCEF27,E00000");
				}else{
					categories2.setAttribute("fillColor", "E00000,FCEF27,678000");
				}

			}
			categories21.appendChild(categories2);
			categ.appendChild(categories21);

			org.w3c.dom.Element categories31 = document.createElement("annotationGroup");
			org.w3c.dom.Element categories3 = document.createElement("annotation");
			org.w3c.dom.Element categories4 = document.createElement("annotation");
			
			categories31.setAttribute("showBelow","0");
			categories3.setAttribute("type", "text");
			categories3.setAttribute("x", "$gaugeStartX+25");
			categories3.setAttribute("y", "40");
			categories3.setAttribute("size", "10");
			categories3.setAttribute("color", "FFFFFF");
			categories3.setAttribute("bold", "1");
			if("margin".equalsIgnoreCase(margin)){
				categories3.setAttribute("label", "Bad");
			}else{
				String disp="Bad";
				if(Rev==""){
					disp="Good";
				}
				categories3.setAttribute("label", disp);
			}
			categories4.setAttribute("type", "text");
			categories4.setAttribute("x", "$gaugeEndX-25");
			categories4.setAttribute("y", "40");
			categories4.setAttribute("size", "10");
			categories4.setAttribute("color", "FFFFFF");
			categories4.setAttribute("bold", "1");
			if("margin".equalsIgnoreCase(margin)){
				categories4.setAttribute("label", "Good");
			}else{
				String disp1="Good";
				if(Rev==""){
					disp1="Bad";
				}
				categories4.setAttribute("label", disp1);
			}
		
			categories31.appendChild(categories3);
			categories31.appendChild(categories4);
			categ.appendChild(categories31);
			
			rootElement.appendChild(categ);

		}
		return transformDOMtoString(document);
	}

	public static String createTop10Deals(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("showLegend", "0");
		rootElement.setAttribute("legendPosition", "Right");
		rootElement.setAttribute("showLabels", "0");
		rootElement.setAttribute("showLegend", "0");
		rootElement.setAttribute("showValues", "0");
		//rootElement.setAttribute("showPercentagevalues", "0");
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("showplotborder", "0");
		rootElement.setAttribute("isSmartLineSlanted","0");
		rootElement.setAttribute("showshadow","0");
		rootElement.setAttribute("showborder","0");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories = document.createElement("set");
		int count = 1;
		for(ReportStgVb vObject: result){
				categories = document.createElement("set");
				
				categories.setAttribute("label", vObject.getDataColumn3()+"-"+vObject.getDataColumn5());
				categories.setAttribute("value", vObject.getDataColumn9());
				categories.setAttribute("link", "javaScript:isJavaScriptCall=true;fnDrillDownTop10Deals(\""+vObject.getDataColumn1()+"\",\""+vObject.getDataColumn3()+"\",\""+vObject.getDataColumn8()+"\");");
				count++;
				categories.setAttribute("color", colorPallet4[count]);
				rootElement.appendChild(categories);
		}

		return transformDOMtoString(document);
	}

	public static String createTop10Customers(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("showplotborder", "0");
		rootElement.setAttribute("divlinecolor", "FFFFFF");
		rootElement.setAttribute("showvalues", "1");
		rootElement.setAttribute("showcanvasborder", "0");
		rootElement.setAttribute("canvasbordercolor", "FFFFFF");
		rootElement.setAttribute("canvasborderthickness", "1");
		rootElement.setAttribute("showyaxisvalues", "0");
		rootElement.setAttribute("showlegend", "1");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("labelsepchar", ": ");
		rootElement.setAttribute("basefontcolor", "000000");
		rootElement.setAttribute("labeldisplay", "AUTO");
		rootElement.setAttribute("plotgradientcolor","");
		rootElement.setAttribute("numberscalevalue", "1000,1000,1000");
		rootElement.setAttribute("numberscaleunit", "K,M,B");
		rootElement.setAttribute("palettecolors", "#d8b2d8,#cc99cc,#bf7fbf,#b266b2,#a64ca6,#993299,#8c198c,#800080,#730073,#660066");
		rootElement.setAttribute("showborder","0");
		rootElement.setAttribute("showAlternateVGridColor","0");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories = document.createElement("set");
		for(ReportStgVb vObject: result){
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn1());
				categories.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnCharts(\""+vObject.getDataColumn2()+"\",\""+vObject.getDataColumn1()+"\",\""+vObject.getDataColumn4()+"\");");
				categories.setAttribute("value", vObject.getDataColumn3());
				rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}

	public static String createLoanExposurebySector(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("showplotborder", "0");
		rootElement.setAttribute("divlinecolor", "FFFFFF");
		rootElement.setAttribute("showvalues", "1");
		rootElement.setAttribute("showcanvasborder", "0");
		rootElement.setAttribute("canvasbordercolor", "CCCCCC");
		rootElement.setAttribute("canvasborderthickness", "1");
		rootElement.setAttribute("showyaxisvalues", "0");
		rootElement.setAttribute("showlegend", "1");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("labelsepchar", ": ");
		rootElement.setAttribute("basefontcolor", "000000");
		rootElement.setAttribute("labeldisplay", "AUTO");
		rootElement.setAttribute("plotgradientcolor","");
		rootElement.setAttribute("numberscalevalue", "1000,1000,1000");
		rootElement.setAttribute("numberscaleunit", "K,M,B");
		rootElement.setAttribute("showAlternateVGridColor","0");
		rootElement.setAttribute("showToolTip", "1");
		rootElement.setAttribute("palettecolors", "#A35107,#B55A07,#C86307,#DA6D06,#F07704,#FF7F0A,#F88B26,#F99438,#F6A24A,#F8A95C");
		rootElement.setAttribute("showborder","0");
	  
		org.w3c.dom.Element categories = document.createElement("set");
		for(ReportStgVb vObject: result){
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn1());
			    categories.setAttribute("link", "javaScript:isJavaScriptCall=true;fnClickOnLoanExposurebySector(\""+vObject.getDataColumn2()+"\",\""+vObject.getDataColumn1()+"\");");
				categories.setAttribute("value", vObject.getDataColumn3());
				rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}
	
	public static String createProfitPyramid(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
				
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("manageResize", "1");
		rootElement.setAttribute("origW", "500");
		rootElement.setAttribute("origH", "350");
		rootElement.setAttribute("showBorder", "0");
		rootElement.setAttribute("showValues", "1");
		rootElement.setAttribute("showLabels", "1");
		rootElement.setAttribute("isSliced", "0");
		rootElement.setAttribute("showToolTip", "1");
		rootElement.setAttribute("annRenderDelay", "1.5");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories5 = document.createElement("set");
		categories5.setAttribute("value", result.get(0).getDataColumn1().trim());
		categories5.setAttribute("label", "");
		categories5.setAttribute("color", "AFD8F8");
		categories5.setAttribute("name", result.get(0).getCaptionColumn1().trim());
		
		org.w3c.dom.Element categories6 = document.createElement("set");
		categories6.setAttribute("value", result.get(0).getDataColumn2().trim());
		categories6.setAttribute("label", "");
		categories6.setAttribute("color", "8BBA00");
		categories6.setAttribute("name", result.get(0).getCaptionColumn2().trim());
		
		org.w3c.dom.Element categories7 = document.createElement("set");
		categories7.setAttribute("value", result.get(0).getDataColumn3().trim());
		categories7.setAttribute("label", "");
		categories7.setAttribute("color", "A66EDD");
		categories7.setAttribute("name", result.get(0).getCaptionColumn3().trim());
		
		org.w3c.dom.Element categories8 = document.createElement("set");
		categories8.setAttribute("value", result.get(0).getDataColumn4().trim());
		categories8.setAttribute("label", "");
		categories8.setAttribute("color", "F984A1");
		categories8.setAttribute("name", result.get(0).getCaptionColumn4().trim());
		
	/*	org.w3c.dom.Element categories9 = document.createElement("set");
		categories9.setAttribute("value", result.get(0).getDataColumn5().trim());
		categories9.setAttribute("label", "");
		categories9.setAttribute("color", "CCCCCC");
		categories9.setAttribute("name", result.get(0).getCaptionColumn5().trim());

		rootElement.appendChild(categories9);*/
		rootElement.appendChild(categories8);
		rootElement.appendChild(categories7);
		rootElement.appendChild(categories6);
		rootElement.appendChild(categories5);
		
		org.w3c.dom.Element styles = document.createElement("styles"); 	
		org.w3c.dom.Element definition = document.createElement("definition");
		org.w3c.dom.Element style = document.createElement("style");
		style.setAttribute("name", "myCaptionFont");
		style.setAttribute("type", "font");
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "10");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "000000");
				
		definition.appendChild(style);
		org.w3c.dom.Element application = document.createElement("application");
		org.w3c.dom.Element apply = document.createElement("apply");
		apply.setAttribute("toObject", "Caption");
		apply.setAttribute("styles", "myCaptionFont");
		application.appendChild(apply);
		styles.appendChild(definition);
		styles.appendChild(application);
		rootElement.appendChild(styles);
		
		
		return transformDOMtoString(document);
	}
	
	
	public static String createRevenuebyRegionProvince(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb,String assetFolderUrl) throws ParserConfigurationException, TransformerException, SecurityProviderException, IOException {
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("map");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("animation", "0");
		rootElement.setAttribute("showbevel", "0");
		rootElement.setAttribute("usehovercolor", "1");
		rootElement.setAttribute("canvasbordercolor", "FFFFFF");
		rootElement.setAttribute("bordercolor", "FFFFFF");
		rootElement.setAttribute("showLegend", "1");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("legendPosition", "BOTTOM");
		rootElement.setAttribute("legendborderalpha", "0");
		rootElement.setAttribute("fillColor", "D7F4FF");
		rootElement.setAttribute("legendbordercolor", "ffffff");
		rootElement.setAttribute("legendallowdrag", "0");
		rootElement.setAttribute("legendshadow", "0");
		rootElement.setAttribute("connectorcolor", "000000");
		rootElement.setAttribute("fillalpha","80");
		rootElement.setAttribute("hovercolor","CCCCCC");
		rootElement.setAttribute("showborder","0");
		rootElement.setAttribute("formatNumber","1");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories2 = document.createElement("colorrange");
		categories2.setAttribute("startlabel", "Low");
		categories2.setAttribute("endlabel", "High");
		categories2.setAttribute("code", "#e44a00");
		categories2.setAttribute("gradient", "1");
	
		org.w3c.dom.Element categories = document.createElement("data");
		org.w3c.dom.Element categories21 = document.createElement("color");

		Map<String,String> m1 = new HashMap<String,String>(); 
	
	  BufferedReader in = new BufferedReader(new FileReader(assetFolderUrl));
      String line = "";
      String min="";
      String max="";
      while ((line = in.readLine()) != null) {
          String parts[] = line.split("=");
          m1.put(parts[0], parts[1]);
      }
      in.close();
		categories2.setAttribute("formatNumber","1");
		min=result.get(result.size()-1).getDataColumn3().trim();
		max=result.get(0).getDataColumn3().trim();
		if(min.equalsIgnoreCase(max))
		{
			min="0";
		}
		categories2.setAttribute("minvalue",min);
		org.w3c.dom.Element categories22 = document.createElement("color");
		categories22.setAttribute("formatNumber","1");
		categories22.setAttribute("maxvalue",result.get(0).getDataColumn3().trim());
		categories22.setAttribute("code","#6baa01");
		categories2.appendChild(categories22);
		
		BigDecimal sum = new BigDecimal(result.get(result.size()-1).getDataColumn3().trim());
		sum = sum.add(new BigDecimal(result.get(0).getDataColumn3().trim()));
		sum = sum.divide(new BigDecimal("2"));
		
		categories21.setAttribute("formatNumber","1");
		categories21.setAttribute("maxvalue",sum.toString());
		categories21.setAttribute("displayvalue","Average");
		categories21.setAttribute("code","#f8bd19");
		categories2.appendChild(categories21);
		
		for(ReportStgVb vObject: result){
			rootElement.appendChild(categories2);
			org.w3c.dom.Element	categories1 = document.createElement("entity");
			//String searchKey =country+"."+vObject.getDataColumn1().trim();
			String searchKey =vObject.getDataColumn1().trim();
			if(m1.containsKey(searchKey)){
				categories1.setAttribute("id",(String) m1.get(searchKey));
			}
			categories1.setAttribute("value", vObject.getDataColumn3().trim());
			categories1.setAttribute("link", "javaScript:isJavaScriptCall=true;fnDrillDownRevenuebyRegionCharts(\""+vObject.getDataColumn1()+"\",\""+vObject.getDataColumn2()+"\");");
			categories.appendChild(categories1);			
		}
		rootElement.appendChild(categories2);
		rootElement.appendChild(categories);
		return transformDOMtoString(document);
	}

	public static String createTotalRevenuActualVsBudget(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 1 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);

		BigDecimal actual=new BigDecimal(result.get(0).getDataColumn2().trim());
		BigDecimal budget=new BigDecimal(result.get(1).getDataColumn2().trim());
		BigDecimal budget30per = budget.multiply(new BigDecimal(30).divide(new BigDecimal(100)));
		BigDecimal budget70per = budget.multiply(new BigDecimal(70).divide(new BigDecimal(100)));
		BigDecimal compare =new BigDecimal(actual.compareTo(budget));
		BigDecimal dial=null;
		if(compare.equals(1)){
			dial=budget;
		}else{
			dial=actual;
		}
		rootElement.setAttribute("manageResize","1");
		rootElement.setAttribute("origW","400");
		rootElement.setAttribute("origH","250");
		rootElement.setAttribute("manageValueOverlapping", "1");
		rootElement.setAttribute("autoAlignTickValues", "1");
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("fillangle", "45");
		
		rootElement.setAttribute("upperlimit",budget.toString());
		rootElement.setAttribute("lowerLimit","0");
		rootElement.setAttribute("majorTMNumber","10");
		rootElement.setAttribute("majorTMHeight","8");
		rootElement.setAttribute("showGaugeBorder","0");
		rootElement.setAttribute("gaugeOuterRadius","140");
		rootElement.setAttribute("gaugeOriginX","205");
		rootElement.setAttribute("gaugeOriginY","206");
		rootElement.setAttribute("gaugeInnerRadius","2");
		rootElement.setAttribute("formatNumberScale","1");
		rootElement.setAttribute("decimals","0");
		rootElement.setAttribute("tickMarkDecimals","1");
		rootElement.setAttribute("pivotRadius","10");
		rootElement.setAttribute("showPivotBorder","1");
		rootElement.setAttribute("pivotBorderColor","000000");
		rootElement.setAttribute("pivotBorderThickness","10");
		rootElement.setAttribute("pivotFillMix","666666");
		rootElement.setAttribute("tickValueDistance","10");
		rootElement.setAttribute("showBorder","0");
		rootElement.setAttribute("valuebelowpivot","1");
		rootElement.setAttribute("showvalue","1");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories2 = document.createElement("colorrange");
		org.w3c.dom.Element categories21 = document.createElement("color");
		categories21.setAttribute("minvalue", "0");
		categories21.setAttribute("maxvalue", budget30per.toString());
		categories21.setAttribute("code", "e44a00");
		org.w3c.dom.Element categories22 = document.createElement("color");
		categories22.setAttribute("minvalue", budget30per.toString());
		categories22.setAttribute("maxvalue", budget70per.toString());
		categories22.setAttribute("code", "f8bd19");
		org.w3c.dom.Element categories23 = document.createElement("color");
		categories23.setAttribute("minvalue", budget70per.toString());
		categories23.setAttribute("maxvalue", budget.toString());
		categories23.setAttribute("code", "6baa01");
		categories2.appendChild(categories21);
		categories2.appendChild(categories22);
		categories2.appendChild(categories23);
		rootElement.appendChild(categories2);

		org.w3c.dom.Element categories3 = document.createElement("dials");
		org.w3c.dom.Element categories31 = document.createElement("dial");
		categories31.setAttribute("value", dial.toString());
		categories31.setAttribute("borderalpha", "0");
		categories31.setAttribute("bgcolor", "000000");
		categories31.setAttribute("basewidth", "20");
		categories31.setAttribute("topwidth", "1");
		categories31.setAttribute("radius", "130");
		categories3.appendChild(categories31);
		rootElement.appendChild(categories3);

		org.w3c.dom.Element categories4 = document.createElement("annotations");
		org.w3c.dom.Element categories41 = document.createElement("annotationGroup");
		categories41.setAttribute("x", "205");
		categories41.setAttribute("y", "207.5");
		
		org.w3c.dom.Element categories42 = document.createElement("annotation");
		categories42.setAttribute("type", "circle");
		categories42.setAttribute("radius", "150");
		categories42.setAttribute("x", "0");
		categories42.setAttribute("y", "2.5");
		categories42.setAttribute("startangle", "0");
		categories42.setAttribute("endangle", "180");
		categories42.setAttribute("fillpattern", "linear");
		categories42.setAttribute("fillasgradient", "1");
		categories42.setAttribute("fillcolor", "dddddd,666666");
		categories42.setAttribute("fillalpha", "100,100");
		categories42.setAttribute("fillratio", "50,50");
		categories42.setAttribute("fillangle", "0");
		categories42.setAttribute("showborder", "1");
		categories42.setAttribute("bordercolor", "444444");
		categories42.setAttribute("borderthickness", "2");

		org.w3c.dom.Element categories43 = document.createElement("annotation");
		categories43.setAttribute("type", "circle");
		categories43.setAttribute("radius", "145");
		categories43.setAttribute("x", "0");
		categories43.setAttribute("y", "0");
		categories43.setAttribute("startangle", "0");
		categories43.setAttribute("endangle", "180");
		categories43.setAttribute("fillpattern", "linear");
		categories43.setAttribute("fillasgradient", "1");
		categories43.setAttribute("fillcolor", "dddddd,666666");
		categories43.setAttribute("fillalpha", "100,100");
		categories43.setAttribute("fillratio", "50,50");
		categories43.setAttribute("fillangle", "0");
		
		categories41.appendChild(categories42);
		categories41.appendChild(categories43);

		categories4.appendChild(categories41);
			
		rootElement.appendChild(categories4);

		return transformDOMtoString(document);
	}
	public static String createReturnCapitalAdequacyRatios(String caption, String minRange, String maxRange, 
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
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "12");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "008EE4");
		style.setAttribute("showToolTip", "1");
		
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
		rootElement.setAttribute("showToolTip", "1");

		
		org.w3c.dom.Element colorRange = document.createElement("colorRange");
		org.w3c.dom.Element color = document.createElement("color");
		color.setAttribute("minValue",minRange);
		color.setAttribute("maxValue",maxRange);
		color.setAttribute("code", "FF654F");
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
	
	public static String createWidgetLoanDepositValue(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
			
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}

		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
	
		rootElement.setAttribute("rotateValues", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("placeValuesInside", "1");
		rootElement.setAttribute("forceYAxisValueDecimals", "0");
		rootElement.setAttribute("yAxisValueDecimals", "2");
		rootElement.setAttribute("theme", "fint");
		rootElement.setAttribute("showvalues","0");

	//	rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", "LOANS");
			categoriesMain.appendChild(category1);
			
			org.w3c.dom.Element category2 = document.createElement("category");
			category2.setAttribute("label", "DEPOSITS");
			categoriesMain.appendChild(category2);
			
			org.w3c.dom.Element category3 = document.createElement("category");
			category3.setAttribute("label", "DEPOSITS+MTN");
			categoriesMain.appendChild(category3);
			
			org.w3c.dom.Element category4 = document.createElement("category");
			category4.setAttribute("label", "DEPOSITS+MTN+DFI");
			categoriesMain.appendChild(category4);
			
			rootElement.appendChild(categoriesMain);
			for(int m=0; m<result.size(); m++){
				org.w3c.dom.Element dataset = document.createElement("dataset");
					dataset.setAttribute("seriesname", result.get(m).getDataColumn1());

					org.w3c.dom.Element set = document.createElement("set");
					set.setAttribute("value", result.get(m).getDataColumn2());
					set.setAttribute("showValues", "0");
					set.setAttribute("color", colorsDepos[m]);
					dataset.appendChild(set);
					
					org.w3c.dom.Element set1 = document.createElement("set");
					set1.setAttribute("value", result.get(m).getDataColumn3());
					set1.setAttribute("showValues", "0");
					set1.setAttribute("color", colorsDepos[m]);
					dataset.appendChild(set1);
					
					org.w3c.dom.Element set2 = document.createElement("set");
					set2.setAttribute("value", result.get(m).getDataColumn4());
					set2.setAttribute("showValues", "0");
					set2.setAttribute("color", colorsDepos[m]);
					dataset.appendChild(set2);
					
					org.w3c.dom.Element set3 = document.createElement("set");
					set3.setAttribute("value", result.get(m).getDataColumn5());
					set3.setAttribute("showValues", "0");
					set3.setAttribute("color", colorsDepos[m]);

					dataset.appendChild(set3);
				rootElement.appendChild(dataset);
			}

		return transformDOMtoString(document);
	}
	
	public static String createWidgetLoanDepositRatio(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
	
		rootElement.setAttribute("rotateValues", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("placeValuesInside", "1");
		rootElement.setAttribute("forceYAxisValueDecimals", "0");
		rootElement.setAttribute("yAxisValueDecimals", "2");
		rootElement.setAttribute("theme", "fint");
		rootElement.setAttribute("numbersuffix", "%");
		rootElement.setAttribute("showvalues","0");
	//	rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", "L/D");
			categoriesMain.appendChild(category1);
			
			org.w3c.dom.Element category2 = document.createElement("category");
			category2.setAttribute("label", "L/D(DEP+MTN)");
			categoriesMain.appendChild(category2);
			
			org.w3c.dom.Element category3 = document.createElement("category");
			category3.setAttribute("label", "L/D(DEP+MTN+DFI)");
			categoriesMain.appendChild(category3);
			
			rootElement.appendChild(categoriesMain);
			
			for(int m=0; m<result.size(); m++){
				org.w3c.dom.Element dataset = document.createElement("dataset");
					dataset.setAttribute("seriesname", result.get(m).getDataColumn1());

					org.w3c.dom.Element set = document.createElement("set");
					set.setAttribute("value", result.get(m).getDataColumn2());
					set.setAttribute("showValues", "0");
					set.setAttribute("color", colorsDepos[m]);
					dataset.appendChild(set);
					
					org.w3c.dom.Element set1 = document.createElement("set");
					set1.setAttribute("value", result.get(m).getDataColumn3());
					set1.setAttribute("showValues", "0");
					set1.setAttribute("color", colorsDepos[m]);
					dataset.appendChild(set1);
					
					org.w3c.dom.Element set2 = document.createElement("set");
					set2.setAttribute("value", result.get(m).getDataColumn4());
					set2.setAttribute("showValues", "0");
					set2.setAttribute("color", colorsDepos[m]);
					dataset.appendChild(set2);
					
				rootElement.appendChild(dataset);
			}

		return transformDOMtoString(document);
	}
	
	public static String createIncomeDerivedFromAssets(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("showvalues","0");
		rootElement.setAttribute("plotfillalpha", "95");
		rootElement.setAttribute("formatnumberscale", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("showToolTip", "1");
		rootElement.setAttribute("useroundedges", "1");
				 
				 
		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);
		
		HashMap<String,List<String>> seriesValues = new HashMap<String, List<String>>();
		List<String> months = new ArrayList<String>();
		for (int i = 0; i < result.size(); i++) {
			if(!months.contains(result.get(i).getDataColumn1())){
				months.add(result.get(i).getDataColumn1());
			}
			if(!seriesValues.containsKey(result.get(i).getDataColumn2())){
				seriesValues.put(result.get(i).getDataColumn2(),  new ArrayList<String>());
				seriesValues.get(result.get(i).getDataColumn2()).add(result.get(i).getDataColumn3());
			}else{
				seriesValues.get(result.get(i).getDataColumn2()).add(result.get(i).getDataColumn3());
			}
		}
		int count = 0;
  		for (String key : seriesValues.keySet()) {
  			org.w3c.dom.Element dataset = document.createElement("dataset");
  			dataset.setAttribute("seriesname", key);
  			dataset.setAttribute("color", colorsStacked[count]);
  			for(String value : seriesValues.get(key)){
  				org.w3c.dom.Element set = document.createElement("set");
  				set.setAttribute("value", value);
  				set.setAttribute("color", colorsStacked[count]);
  				set.setAttribute("formatNumberScale", "0");
  				dataset.appendChild(set);
  			}

  			rootElement.appendChild(dataset);
  			count++;
  		}
		int cnt = 0;
  		for (String str : months) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("color", colorsStacked[cnt]);
			category1.setAttribute("label", str);
			categoriesMain.appendChild(category1);
  			cnt++;
		}

		return transformDOMtoString(document);
	}
	
	public static String createRevenueByBusinessSegments(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);

		rootElement.setAttribute("showValues", "0");
		rootElement.setAttribute("showpercentvalues", "1");
		rootElement.setAttribute("showpercentintooltip", "0");
		rootElement.setAttribute("bgcolor", "#FFFFFF");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("basefontcolor", "2F2F2F");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("animation", "0");
		rootElement.setAttribute("palettecolors", "#F27180,#FDB724,#87C979,#00BBCE");
		rootElement.setAttribute("showToolTip", "1");
		rootElement.setAttribute("showpercentvalues", "1");
		rootElement.setAttribute("showLabels", "0");
		rootElement.setAttribute("showLegend", "1");
		rootElement.setAttribute("legendPosition", "Right");
		rootElement.setAttribute("numberSuffix", "%");
		
		for (int i = 0; i < result.size(); i++) {
			org.w3c.dom.Element categories = document.createElement("set");
			categories.setAttribute("label", result.get(i).getCaptionColumn1());
			categories.setAttribute("value", result.get(i).getCaptionColumn2());
			rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}
	
	public static String createWidgetEquityUnderwritingGrossSpread(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		rootElement.setAttribute("rotateValues", "1");
		rootElement.setAttribute("showborder", "0");
		rootElement.setAttribute("placeValuesInside", "1");
		rootElement.setAttribute("forceYAxisValueDecimals", "0");
		rootElement.setAttribute("yAxisValueDecimals", "2");
		rootElement.setAttribute("theme", "fint");
		rootElement.setAttribute("paletteColors", "#0075c2,#1aaf5d,#f2c500,#f45b00,#8e0000,#0e948c,#8cbb2c,#f3de00,#c02d00,#5b0101");
		rootElement.setAttribute("showToolTip", "1");
	
		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);
	
		List<String> months = new ArrayList<String>();
		for (int i = 0; i < result.size(); i++) {
			if(!months.contains(result.get(i).getDataColumn2())){
				months.add(result.get(i).getDataColumn2());
			}
		}
		
			for (String str : months) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", str);
			categoriesMain.appendChild(category1);
		}
		org.w3c.dom.Element categories = document.createElement("dataset");
		rootElement.appendChild(categories);
		
		org.w3c.dom.Element categories1 = document.createElement("dataset");
		rootElement.appendChild(categories1);
	
		org.w3c.dom.Element categories2 = document.createElement("dataset");
		rootElement.appendChild(categories2);
	
		org.w3c.dom.Element categories3 = document.createElement("dataset");
		rootElement.appendChild(categories3);
		
			String resultCatagory = result.get(0).getDataColumn1();
			categories.setAttribute("seriesname", resultCatagory);
			categories.setAttribute("showValues", "0");
			categories.setAttribute("color", "#1AFFFF");

			String resultCatagory1 = result.get(3).getDataColumn1();
			categories1.setAttribute("seriesname", resultCatagory1);
			categories1.setAttribute("showValues", "0");
			categories1.setAttribute("color", "#395D6F");
			
			categories2.setAttribute("seriesname", "2014");
			categories2.setAttribute("showValues", "0");
			categories2.setAttribute("parentyaxis", "S");
			categories2.setAttribute("renderas", "Line");
			categories2.setAttribute("color", "#FFBD00");

			categories3.setAttribute("seriesname", "2015");
			categories3.setAttribute("showValues", "0");
			categories3.setAttribute("parentyaxis", "S");
			categories3.setAttribute("renderas", "Line");
			categories3.setAttribute("color", "#610200");

			
		for(ReportStgVb vObject: result){
			if(resultCatagory.equalsIgnoreCase(vObject.getDataColumn1())){
				org.w3c.dom.Element set = document.createElement("set");
				set.setAttribute("value", vObject.getDataColumn3());
				set.setAttribute("color", "#1AFFFF");
				categories.appendChild(set);
			}else if("2015".equalsIgnoreCase(vObject.getDataColumn1())){
				org.w3c.dom.Element subSet = document.createElement("set");
				subSet.setAttribute("value", vObject.getDataColumn3());
				subSet.setAttribute("color", "#395D6F");
				categories1.appendChild(subSet);
			}else if("Volume".equalsIgnoreCase(vObject.getDataColumn1())){
				org.w3c.dom.Element subSet1 = document.createElement("set");
				subSet1.setAttribute("value", vObject.getDataColumn3());
				subSet1.setAttribute("color", "#FFBD00");
				categories2.appendChild(subSet1);
			}else{
				org.w3c.dom.Element subSet2 = document.createElement("set");
				subSet2.setAttribute("value", vObject.getDataColumn3());
				subSet2.setAttribute("color", "#610200");
				categories3.appendChild(subSet2);
			}
		}
		return transformDOMtoString(document);
	}
	
	public static String createLeagueTable(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
			
			if(result == null || result.size() <= 0 || reportsWriterVb==null){
				return "";
			}
			
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder db = dbf.newDocumentBuilder();
			org.w3c.dom.Document document = db.newDocument();
			org.w3c.dom.Element rootElement = document.createElement("chart");
			document.appendChild(rootElement);
			//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		
			rootElement.setAttribute("rotateValues", "1");
			rootElement.setAttribute("showborder", "0");
			rootElement.setAttribute("placeValuesInside", "1");
			rootElement.setAttribute("forceYAxisValueDecimals", "0");
			rootElement.setAttribute("yAxisValueDecimals", "2");
			rootElement.setAttribute("showToolTip", "1");
			rootElement.setAttribute("useroundedges", "1");
			rootElement.setAttribute("numberScaleValue", "1000,1000,1000");
			rootElement.setAttribute("numberScaleUnit", "K,M,B");
			
			org.w3c.dom.Element categoriesMain = document.createElement("categories");
			rootElement.appendChild(categoriesMain);
	
			List<String> months = new ArrayList<String>();
			for (int i = 0; i < result.size(); i++) {
				if(!months.contains(result.get(i).getDataColumn1())){
					months.add(result.get(i).getDataColumn1());
				}
			}
	  	
	  		for (String str : months) {
				org.w3c.dom.Element category1 = document.createElement("category");
				category1.setAttribute("label", str);
				categoriesMain.appendChild(category1);
			}
			org.w3c.dom.Element categories = document.createElement("dataset");
			rootElement.appendChild(categories);
			
			org.w3c.dom.Element categories1 = document.createElement("dataset");
			rootElement.appendChild(categories1);
		
				String resultCatagory = result.get(0).getDataColumn3();
				categories.setAttribute("seriesname", resultCatagory);
				categories.setAttribute("showValues", "0");
				categories.setAttribute("color","#A66EDD");
				
				String resultCatagory1 = result.get(result.size()-1).getDataColumn3();
				categories1.setAttribute("seriesname", resultCatagory1);
				categories1.setAttribute("showValues", "0");
				categories1.setAttribute("color","#F6BD0F");
	
			for(ReportStgVb vObject: result){
				if(resultCatagory.equalsIgnoreCase(vObject.getDataColumn3())){
					org.w3c.dom.Element set = document.createElement("set");
					set.setAttribute("value", vObject.getDataColumn4());
					set.setAttribute("color", "#A66EDD");
					categories.appendChild(set);
				}else{
					org.w3c.dom.Element subSet = document.createElement("set");
					subSet.setAttribute("value", vObject.getDataColumn4());
					subSet.setAttribute("color", "#F6BD0F");
					categories1.appendChild(subSet);
				}
			}
			
			return transformDOMtoString(document);
		}
		public static String createTodaysFinMovement(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("showplotborder", "0");
		rootElement.setAttribute("divlinecolor", "FFFFFF");
		rootElement.setAttribute("showvalues", "1");
		rootElement.setAttribute("showcanvasborder", "0");
		rootElement.setAttribute("canvasbordercolor", "FFFFFF");
		rootElement.setAttribute("canvasborderthickness", "1");
		rootElement.setAttribute("showyaxisvalues", "0");
		rootElement.setAttribute("showlegend", "1");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("labelsepchar", ": ");
		rootElement.setAttribute("basefontcolor", "000000");
		rootElement.setAttribute("labeldisplay", "AUTO");
		rootElement.setAttribute("plotgradientcolor","");
		rootElement.setAttribute("numberscalevalue", "1000,1000000,10000000");
		rootElement.setAttribute("numberscaleunit", "K,M,B");

		rootElement.setAttribute("palettecolors", "#e5c2c2,#deb1b1,#c97f7f,#b47272,#b75454,#a52a2a,#842121");
		rootElement.setAttribute("showborder","0");
		rootElement.setAttribute("showAlternateVGridColor","0");
		rootElement.setAttribute("showToolTip", "1");

		org.w3c.dom.Element categories = document.createElement("set");
		for(ReportStgVb vObject: result){
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn1());
				categories.setAttribute("value", vObject.getDataColumn2());
				rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}
	public static String createTodaysDepMovement(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("bgcolor", "FFFFFF");
		rootElement.setAttribute("showplotborder", "0");
		rootElement.setAttribute("divlinecolor", "FFFFFF");
		rootElement.setAttribute("showvalues", "1");
		rootElement.setAttribute("showcanvasborder", "0");
		rootElement.setAttribute("canvasbordercolor", "FFFFFF");
		rootElement.setAttribute("canvasborderthickness", "1");
		rootElement.setAttribute("showyaxisvalues", "0");
		rootElement.setAttribute("showlegend", "1");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("labelsepchar", ": ");
		rootElement.setAttribute("basefontcolor", "000000");
		rootElement.setAttribute("labeldisplay", "AUTO");
		rootElement.setAttribute("plotgradientcolor","");
		rootElement.setAttribute("numberscalevalue", "1000,1000000,10000000");
		rootElement.setAttribute("numberscaleunit", "K,M,B");
	
		rootElement.setAttribute("palettecolors", "#551a8b,#7647a2,#885ead,#9975b9,#aa8cc5,#bba3d0,#ccbadc");
		rootElement.setAttribute("showborder","0");
		rootElement.setAttribute("showAlternateVGridColor","0");
		rootElement.setAttribute("showToolTip", "1");
	
		org.w3c.dom.Element categories = document.createElement("set");
		for(ReportStgVb vObject: result){
				categories = document.createElement("set");
				categories.setAttribute("label", vObject.getDataColumn1());
				categories.setAttribute("value", vObject.getDataColumn2());
				rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}
	

	public static String createEfficiencyRatioWidgetChartData(List<ReportStgVb> result, ReportsWriterVb reportsWriterVb,String minRange,String maxRange,String ratio,String Rev,String margin) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		//rootElement.setAttribute("caption", reportsWriterVb.getReportTitle());
		
		org.w3c.dom.Element styles = document.createElement("styles"); 	
		org.w3c.dom.Element definition = document.createElement("definition");
		org.w3c.dom.Element style = document.createElement("style");
		style.setAttribute("name", "myCaptionFont");
		style.setAttribute("type", "font");
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "10");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "000000");
		style.setAttribute("showToolTip", "1");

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
		rootElement.setAttribute("origW","420");
		rootElement.setAttribute("origH","90");
		rootElement.setAttribute("numberSuffix","%");
		rootElement.setAttribute("showBorder","0");
		rootElement.setAttribute("bgColor","FFFFFF");
		rootElement.setAttribute("ticksBelowGauge","1");
		rootElement.setAttribute("valuePadding","0");
		rootElement.setAttribute("showToolTip", "1");

		rootElement.setAttribute("gaugeFillMix","");
		rootElement.setAttribute("showGaugeBorder","0");
		rootElement.setAttribute("pointerOnTop","0");
		rootElement.setAttribute("pointerRadius","5");
		rootElement.setAttribute("pointerBorderColor","000000");
		rootElement.setAttribute("pointerBgColor","000000");
		rootElement.setAttribute("annRenderDelay","0");
		rootElement.setAttribute("showShadow","0");
		rootElement.setAttribute("minorTMNumber","0");
		rootElement.setAttribute("baseFontColor","000000");
		rootElement.setAttribute("animation","0");
		
		org.w3c.dom.Element categ = document.createElement("annotations");

		//rootElement.setAttribute("yAxisName",resultCatagory);

		for(ReportStgVb vObject: result){
			
			rootElement.setAttribute("lowerLimit",minRange);
			rootElement.setAttribute("upperLimit",maxRange);
		
			
			org.w3c.dom.Element colorRange = document.createElement("colorRange");
			org.w3c.dom.Element color = document.createElement("color");
			color.setAttribute("minValue","0");
			color.setAttribute("maxValue","100");
			color.setAttribute("alpha", "0");
			colorRange.appendChild(color);
			rootElement.appendChild(colorRange);

			org.w3c.dom.Element pointers = document.createElement("pointers");
			org.w3c.dom.Element pointer = document.createElement("pointer");
			pointer.setAttribute("value",ratio.trim());
			pointers.appendChild(pointer);
			rootElement.appendChild(pointers);
			org.w3c.dom.Element categories = document.createElement("annotationGroup");
			org.w3c.dom.Element categories1 = document.createElement("annotation");
			categories.setAttribute("showBelow","0");
			categories.setAttribute("x", "210");
			categories.setAttribute("y", "-765");
			categories1.setAttribute("type", "circle");
			categories1.setAttribute("radius", "800");
			categories1.setAttribute("color", "FFFFFF");
			categories.appendChild(categories1);
			categ.appendChild(categories);
				
			org.w3c.dom.Element categories21 = document.createElement("annotationGroup");
			org.w3c.dom.Element categories2 = document.createElement("annotation");
			categories21.setAttribute("showBelow","1");
			categories2.setAttribute("type", "rectangle");
			categories2.setAttribute("x", "$gaugeStartX");
			categories2.setAttribute("y", "$gaugeStartY");
			categories2.setAttribute("toX", "$gaugeEndX");
			categories2.setAttribute("toY", "$gaugeEndY");
			if("margin".equalsIgnoreCase(margin)){
				categories2.setAttribute("fillColor", "#688dcc,#002b60,#cb0435");
			}else{
				if(Rev==""){
					categories2.setAttribute("fillColor", "#cb0435,#002b60,#688dcc");
				}else{
					categories2.setAttribute("fillColor", "#688dcc,#002b60,#cb0435");
				}

			}
			categories21.appendChild(categories2);
			categ.appendChild(categories21);

			org.w3c.dom.Element categories31 = document.createElement("annotationGroup");
			org.w3c.dom.Element categories3 = document.createElement("annotation");
			org.w3c.dom.Element categories4 = document.createElement("annotation");
			
			categories31.setAttribute("showBelow","0");
			categories3.setAttribute("type", "text");
			categories3.setAttribute("x", "$gaugeStartX+25");
			categories3.setAttribute("y", "40");
			categories3.setAttribute("size", "10");
			categories3.setAttribute("color", "FFFFFF");
			categories3.setAttribute("bold", "1");
			if("margin".equalsIgnoreCase(margin)){
				categories3.setAttribute("label", "Bad");
			}else{
				String disp="Bad";
				if(Rev==""){
					disp="Good";
				}
				categories3.setAttribute("label", disp);
			}
			categories4.setAttribute("type", "text");
			categories4.setAttribute("x", "$gaugeEndX-25");
			categories4.setAttribute("y", "40");
			categories4.setAttribute("size", "10");
			categories4.setAttribute("color", "FFFFFF");
			categories4.setAttribute("bold", "1");
			if("margin".equalsIgnoreCase(margin)){
				categories4.setAttribute("label", "Good");
			}else{
				String disp1="Good";
				if(Rev==""){
					disp1="Bad";
				}
				categories4.setAttribute("label", disp1);
			}
		
			categories31.appendChild(categories3);
			categories31.appendChild(categories4);
			categ.appendChild(categories31);
			
			rootElement.appendChild(categ);

		}
		return transformDOMtoString(document);
	}

}
