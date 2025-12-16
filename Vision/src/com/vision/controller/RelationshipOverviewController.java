package com.vision.controller;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.vb.AccountOfficersVb;
import com.vision.vb.AlphaSubTabVb;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.RelationshipPortfolioVb;
import com.vision.vb.ReportStgVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.wb.RelationshipOverviewWb;

public class RelationshipOverviewController extends MultiActionController{
	private RelationshipOverviewWb relationshipOverviewWb;

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			session.removeAttribute("vObjQueryCriteria");
			modelAndView = new ModelAndView("RelationshipOverview");
			ArrayList arrayList = (ArrayList) getRelationshipOverviewWb().getPageLoadValues();
			
			ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
			String selectedYear = (String)arrayList.get(1);
			String quarter = (String)arrayList.get(2);
			
			String msColumn3dData = createMSColumn3DData((List<ReportStgVb>) arrayList.get(5), (List<ColumnHeadersVb>)arrayList.get(6), selectedYear,  quarter);
			arrayList.add(msColumn3dData);
			
			String msColumn3DLineDYData = createMSColumn3DLineDYData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(8), selectedYear, quarter);
			arrayList.add(msColumn3DLineDYData);
			
			
			session.setAttribute("pageLoadValues", arrayList);
			
			session.setAttribute("ExceptionPageLoadValues", arrayList);
			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			modelAndView.addObject("ScreeFirstTime", "Y");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView changeDivisionalHeadAccountOfficer(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList arrayListTemp = new ArrayList();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("RelationshipOverview");
			RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
			ServletRequestDataBinder binder = createBinder(request, relationshipPortfolioVb);
			binder.bind(request);
			AlphaSubTabVb alphaSubTab = new AlphaSubTabVb();
			alphaSubTab.setAlphaSubTab(relationshipPortfolioVb.getDivisionalHead());
			AccountOfficersVb accountOfficersVb = new AccountOfficersVb();
			accountOfficersVb.setAccountOfficer(relationshipPortfolioVb.getRelationShipManager());			
			ArrayList arrayList = (ArrayList) getRelationshipOverviewWb().getReportDataByAO(alphaSubTab, accountOfficersVb);
			
			ReportsWriterVb reportsWriterVb= new ReportsWriterVb();

			String msColumn3dData = createMSColumn3DData((List<ReportStgVb>) arrayList.get(1), (List<ColumnHeadersVb>)arrayList.get(2), relationshipPortfolioVb.getSelectYear(),  relationshipPortfolioVb.getSelectMonth());
			arrayList.add(msColumn3dData);
			
			String msColumn3DLineDYData = createMSColumn3DLineDYData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(4), relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth());
			arrayList.add(msColumn3DLineDYData);
			arrayListTemp.add(relationshipPortfolioVb);
			arrayListTemp.add(arrayList);
			modelAndView.addObject("ChangeDivisionHeadAo", arrayListTemp);
			session.setAttribute("ExceptionChangeDivisionHeadAo", arrayList);
			modelAndView.addObject("ScreeFirstTime", "N");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView changeYearAndQuarter(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList arrayListTemp = new ArrayList();
		String screenFirstTime = "Y";
		ArrayList arrayList = null;
		ArrayList arrayListFinal = new ArrayList();
		List<ColumnHeadersVb> columnHeadersList= null;
		List<ReportStgVb> resultList = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("RelationshipOverview");
			RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
			ServletRequestDataBinder binder = createBinder(request, relationshipPortfolioVb);
			binder.bind(request);
			
			if(request.getParameter("ScreeLoadFirstTime") != null)
				screenFirstTime = request.getParameter("ScreeLoadFirstTime");
			
			if("Y".equalsIgnoreCase(screenFirstTime)){
				
				arrayList = (ArrayList)session.getAttribute("ExceptionPageLoadValues");
				// for Main Grid
				arrayListFinal.add(arrayList.get(4));
				// for Data Grid 1
				arrayListFinal.add(arrayList.get(7));
				// for Data Grid 2
				arrayListFinal.add(arrayList.get(9));
				
				ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
				columnHeadersList = (List<ColumnHeadersVb>)arrayList.get(6);
				resultList = (List<ReportStgVb>) arrayList.get(5);
				
				String msColumn3dData = createMSColumn3DData(resultList, columnHeadersList, relationshipPortfolioVb.getSelectYear(),  relationshipPortfolioVb.getSelectMonth());
				arrayListFinal.add(msColumn3dData);
				
				resultList = (List<ReportStgVb>) arrayList.get(8);
				
				String msColumn3DLineDYData = createMSColumn3DLineDYData(reportsWriterVb, resultList, relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth());
				arrayListFinal.add(msColumn3DLineDYData);
				
			}else{
				arrayList = (ArrayList)session.getAttribute("ExceptionChangeDivisionHeadAo");
				// for Main Grid
				arrayListFinal.add(arrayList.get(0));
				// for Data Grid 1
				arrayListFinal.add(arrayList.get(3));
				// for Data Grid 2
				arrayListFinal.add(arrayList.get(5));
				
				ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
				resultList = (List<ReportStgVb>) arrayList.get(1);
				columnHeadersList = (List<ColumnHeadersVb>)arrayList.get(2);
				
				String msColumn3dData = createMSColumn3DData(resultList, columnHeadersList, relationshipPortfolioVb.getSelectYear(),  relationshipPortfolioVb.getSelectMonth());
				arrayListFinal.add(msColumn3dData);
				
				resultList = (List<ReportStgVb>) arrayList.get(4);
				
				String msColumn3DLineDYData = createMSColumn3DLineDYData(reportsWriterVb, resultList, relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth());
				arrayListFinal.add(msColumn3DLineDYData);				
			}
			arrayListTemp.add(relationshipPortfolioVb);
			arrayListTemp.add(arrayListFinal);
			modelAndView.addObject("ChangeYearAndQuarter", arrayListTemp);
			modelAndView.addObject("ScreeFirstTime", screenFirstTime);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView openChildScreens(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ReportStgVb> resultList = null;
		try{
			modelAndView = new ModelAndView("RelationshipOverviewPopup");
			ReportStgVb reportStgVb = new ReportStgVb();
			ServletRequestDataBinder binder = createBinder(request, reportStgVb);
			binder.bind(request);
			if("1".equalsIgnoreCase(reportStgVb.getFormatType())){
				
				resultList = getRelationshipOverviewWb().getCallMemoDetails(reportStgVb);
				modelAndView.addObject("CallMemoDetailsException", resultList);
			
			}else if("2".equalsIgnoreCase(reportStgVb.getFormatType())){
				
				ReportStgVb reportStgTempVb= getRelationshipOverviewWb().getPersonalDetails(reportStgVb);
				modelAndView.addObject("PersonalDetailsException", reportStgTempVb);
			
			}else if("3".equalsIgnoreCase(reportStgVb.getFormatType())){
				
				resultList = getRelationshipOverviewWb().getCreditAdminDetails(reportStgVb);
				modelAndView.addObject("CreditAdminDetailsException", resultList);
			
			}else if("4".equalsIgnoreCase(reportStgVb.getFormatType())){
				
				resultList = getRelationshipOverviewWb().getDIPDetails(reportStgVb);
				modelAndView.addObject("DIPDetailsException", resultList);
			}
			modelAndView.addObject("ScreenType", reportStgVb.getFormatType());			
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public String createMSColumn3DLineDYData(ReportsWriterVb reportsWriterVb, List<ReportStgVb> result, String currentYear, String currentQuarter) throws TransformerException, ParserConfigurationException{
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		reportsWriterVb.setReportsData(result);
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("alternateVGridColor","AFD8F8");
		rootElement.setAttribute("baseFontColor","114B78");
		rootElement.setAttribute("toolTipBorderColor", "114B78");
		rootElement.setAttribute("toolTipBgColor", "E7EFF6");
		rootElement.setAttribute("legendPosition", "RIGHT");
		
		rootElement.setAttribute("plotBorderDashed", "0");
		rootElement.setAttribute("plotBorderDashLen", "2");
		rootElement.setAttribute("plotBorderDashGap", "2");
		rootElement.setAttribute("useRoundEdges", "1");
		rootElement.setAttribute("showBorder", "0");
		rootElement.setAttribute("bgColor", "FFFFFF,FFFFFF");
		rootElement.setAttribute("paletteColors", "FFDB58,CC6600");
		
		rootElement.setAttribute("PYAxisName", "Volume");
		rootElement.setAttribute("SYAxisName", "Revenue");
		rootElement.setAttribute("xAxisName", "Probability");
		rootElement.setAttribute("decimals", "0");
		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);
		
  		for (int cat = 1; cat<5; cat++) {
			org.w3c.dom.Element category1 = document.createElement("category");
			if(cat == 1)
				category1.setAttribute("label", "100");
			else if(cat == 2)
				category1.setAttribute("label", "75");
			else if(cat == 3)
				category1.setAttribute("label", "50");
			else if(cat == 4)
				category1.setAttribute("label", "25");
			
			categoriesMain.appendChild(category1);			
		}
		int loopCount = 0;		
		for(ReportStgVb objRData2 : reportsWriterVb.getReportsData()){
			if(objRData2.getCaptionColumn1().equalsIgnoreCase(currentYear) && objRData2.getCaptionColumn2().equalsIgnoreCase(currentQuarter)){
				org.w3c.dom.Element dataset = document.createElement("dataset");
				dataset.setAttribute("seriesname", objRData2.getCaptionColumn3());
				if(loopCount == 1)  dataset.setAttribute("parentYAxis", "S");
				loopCount++;
				for(int cnt2 = 0; cnt2 < 4; cnt2++){
					org.w3c.dom.Element set = document.createElement("set");
					String value = findValue(objRData2, cnt2+1);
					value = value.replaceAll(",", "");
					set.setAttribute("link", "JavaScript:fnClickOnCharts(\"S-"+(cnt2+1)+"\");");
					set.setAttribute("value", Math.abs(Double.parseDouble(value))+"");
					dataset.appendChild(set);
				}
				rootElement.appendChild(dataset);
			}
  		}
		return transformDOMtoString(document);
	}
	public String createMSColumn3DData(List<ReportStgVb> result, List<ColumnHeadersVb> columnHeadersList, String currentYear, String currentQuarter) throws ParserConfigurationException, TransformerException {
		
		if(result == null || result.size() <= 0){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
	
		rootElement.setAttribute("alternateVGridColor","AFD8F8");
		rootElement.setAttribute("baseFontColor","114B78");
		rootElement.setAttribute("toolTipBorderColor","114B78"); 
		rootElement.setAttribute("toolTipBgColor","E7EFF6"); 
		rootElement.setAttribute("legendPosition","RIGHT"); 
		rootElement.setAttribute("plotBorderDashed","0");
		rootElement.setAttribute("plotBorderDashLen","2"); 
		rootElement.setAttribute("plotBorderDashGap","2");  
		//rootElement.setAttribute("useRoundEdges","1");
		rootElement.setAttribute("showBorder","0");
		rootElement.setAttribute("bgColor","FFFFFF,FFFFFF"); 
		rootElement.setAttribute("paletteColors","9D080D,25357A"); 
		rootElement.setAttribute("decimals","0");
		//rootElement.setAttribute("formatNumberScale","1");

		org.w3c.dom.Element styles = document.createElement("styles"); 	
		org.w3c.dom.Element definition = document.createElement("definition");
		org.w3c.dom.Element style = document.createElement("style");
		style.setAttribute("name", "MyFirstFontStyle");
		style.setAttribute("type", "font");
		style.setAttribute("font", "Arial");
		style.setAttribute("size", "14");
		style.setAttribute("bold", "1");
		style.setAttribute("color", "6E6E6E");
		definition.appendChild(style);
		
		org.w3c.dom.Element application = document.createElement("application");
		org.w3c.dom.Element apply = document.createElement("apply");
		apply.setAttribute("toObject", "DataPlot");
		apply.setAttribute("styles", "MyFirstFontStyle");
		application.appendChild(apply);
		
		styles.appendChild(definition);
		styles.appendChild(application);
		rootElement.appendChild(styles);
		
		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);

  		for (ColumnHeadersVb columnHeadersVb : columnHeadersList) {
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", columnHeadersVb.getCaption());
			categoriesMain.appendChild(category1);
		}
		org.w3c.dom.Element dataSetsActual = document.createElement("dataset");
		rootElement.appendChild(dataSetsActual);
		
		org.w3c.dom.Element dataSetsBudget = document.createElement("dataset");
		rootElement.appendChild(dataSetsBudget);

		dataSetsActual.setAttribute("seriesname", "Actual");
		dataSetsActual.setAttribute("showValues", "1");
		dataSetsActual.setAttribute("color","#F8BD19");
		dataSetsActual.setAttribute("formatNumberScale","1");
		
		dataSetsBudget.setAttribute("seriesname", "Budget");
		dataSetsBudget.setAttribute("showValues", "1");
		dataSetsBudget.setAttribute("formatNumberScale","1");
		dataSetsBudget.setAttribute("color","#008EE4");

		for(ReportStgVb vObject: result){
			if(vObject.getCaptionColumn1().equalsIgnoreCase(currentYear) && vObject.getCaptionColumn2().equalsIgnoreCase(currentQuarter)){
				for(int cnt2 = 0; cnt2<columnHeadersList.size(); cnt2++){
					org.w3c.dom.Element set = document.createElement("set");
					String value = findValue(vObject, cnt2+1);
					value = value.replaceAll(",", "");
					set.setAttribute("value", Math.abs(Long.parseLong(value))+"");
					if("A".equalsIgnoreCase(vObject.getCaptionColumn3())){
						dataSetsActual.appendChild(set);
					}else{
						dataSetsBudget.appendChild(set);
					}
				}
			}
		}
		return transformDOMtoString(document);
	}	
	public String transformDOMtoString(org.w3c.dom.Document document) throws TransformerException{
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
	private String findValue(ReportStgVb reportsStgs, int index){
		switch(index){
			case 1 : return reportsStgs.getDataColumn1()  == null? "": reportsStgs.getDataColumn1() ;
			case 2 : return reportsStgs.getDataColumn2()  == null? "": reportsStgs.getDataColumn2() ;
			case 3 : return reportsStgs.getDataColumn3()  == null? "": reportsStgs.getDataColumn3() ;
			case 4 : return reportsStgs.getDataColumn4()  == null? "": reportsStgs.getDataColumn4() ;
			case 5 : return reportsStgs.getDataColumn5()  == null? "": reportsStgs.getDataColumn5() ;
			case 6 : return reportsStgs.getDataColumn6()  == null? "": reportsStgs.getDataColumn6() ;
			case 7 : return reportsStgs.getDataColumn7()  == null? "": reportsStgs.getDataColumn7() ;
			case 8 : return reportsStgs.getDataColumn8()  == null? "": reportsStgs.getDataColumn8() ;
			case 9 : return reportsStgs.getDataColumn9()  == null? "": reportsStgs.getDataColumn9() ;
			case 10: return reportsStgs.getDataColumn10() == null? "": reportsStgs.getDataColumn10(); 
			case 11: return reportsStgs.getDataColumn11() == null? "": reportsStgs.getDataColumn11(); 
			case 12: return reportsStgs.getDataColumn12() == null? "": reportsStgs.getDataColumn12(); 
			case 13: return reportsStgs.getDataColumn13() == null? "": reportsStgs.getDataColumn13(); 
			case 14: return reportsStgs.getDataColumn14() == null? "": reportsStgs.getDataColumn14(); 
			case 15: return reportsStgs.getDataColumn15() == null? "": reportsStgs.getDataColumn15(); 
			case 16: return reportsStgs.getDataColumn16() == null? "": reportsStgs.getDataColumn16(); 
			case 17: return reportsStgs.getDataColumn17() == null? "": reportsStgs.getDataColumn17(); 
			case 18: return reportsStgs.getDataColumn18() == null? "": reportsStgs.getDataColumn18(); 
			case 19: return reportsStgs.getDataColumn19() == null? "": reportsStgs.getDataColumn19(); 
			case 20: return reportsStgs.getDataColumn20() == null? "": reportsStgs.getDataColumn20(); 
			case 21: return reportsStgs.getDataColumn21() == null? "": reportsStgs.getDataColumn21(); 
			case 22: return reportsStgs.getDataColumn22() == null? "": reportsStgs.getDataColumn22(); 
			case 23: return reportsStgs.getDataColumn23() == null? "": reportsStgs.getDataColumn23(); 
			case 24: return reportsStgs.getDataColumn24() == null? "": reportsStgs.getDataColumn24(); 
			case 25: return reportsStgs.getDataColumn25() == null? "": reportsStgs.getDataColumn25(); 
			case 26: return reportsStgs.getDataColumn26() == null? "": reportsStgs.getDataColumn26(); 
			case 27: return reportsStgs.getDataColumn27() == null? "": reportsStgs.getDataColumn27(); 
			case 28: return reportsStgs.getDataColumn28() == null? "": reportsStgs.getDataColumn28(); 
			case 29: return reportsStgs.getDataColumn29() == null? "": reportsStgs.getDataColumn29(); 
			case 30: return reportsStgs.getDataColumn30() == null? "": reportsStgs.getDataColumn30(); 
			case 31: return reportsStgs.getDataColumn31() == null? "": reportsStgs.getDataColumn31(); 
			case 32: return reportsStgs.getDataColumn32() == null? "": reportsStgs.getDataColumn32(); 
			case 33: return reportsStgs.getDataColumn33() == null? "": reportsStgs.getDataColumn33(); 
			case 34: return reportsStgs.getDataColumn34() == null? "": reportsStgs.getDataColumn34(); 
			case 35: return reportsStgs.getDataColumn35() == null? "": reportsStgs.getDataColumn35(); 
			case 36: return reportsStgs.getDataColumn36() == null? "": reportsStgs.getDataColumn36(); 
			case 37: return reportsStgs.getDataColumn37() == null? "": reportsStgs.getDataColumn37(); 
			case 38: return reportsStgs.getDataColumn38() == null? "": reportsStgs.getDataColumn38(); 
			case 39: return reportsStgs.getDataColumn39() == null? "": reportsStgs.getDataColumn39(); 
			case 40: return reportsStgs.getDataColumn40() == null? "": reportsStgs.getDataColumn40();
		}
		return "";
	}
	public RelationshipOverviewWb getRelationshipOverviewWb() {
		return relationshipOverviewWb;
	}

	public void setRelationshipOverviewWb(
			RelationshipOverviewWb relationshipOverviewWb) {
		this.relationshipOverviewWb = relationshipOverviewWb;
	}
}
