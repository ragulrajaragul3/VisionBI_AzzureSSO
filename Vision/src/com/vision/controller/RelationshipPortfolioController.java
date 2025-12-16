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
import com.vision.wb.RelationshipPortfolioWb;

public class RelationshipPortfolioController  extends MultiActionController{
	private RelationshipPortfolioWb relationshipPortfolioWb;
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			session.removeAttribute("vObjQueryCriteria");
			modelAndView = new ModelAndView("RelationshipPortfolio");
			ArrayList arrayList = (ArrayList) getRelationshipPortfolioWb().getPageLoadValues();
			
			ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
			String StackPieData = createPiData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(9));
			arrayList.remove(9);
			arrayList.add(9, StackPieData);
			
			String StackStackColumnData = createStackColumnData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(6), (List<ColumnHeadersVb>)arrayList.get(7));
			arrayList.remove(6);
			arrayList.add(6, StackStackColumnData);
			
			
			session.setAttribute("pageLoadValues", arrayList);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView changeDivisionalHead(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList arrayListTemp = new ArrayList();
		List arrayList = null;
		String isAccountOfficer = "N";
		try{
			modelAndView = new ModelAndView("RelationshipPortfolio");
			RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
			ServletRequestDataBinder binder = createBinder(request, relationshipPortfolioVb);
			binder.bind(request);
			if(request.getParameter("AccountOfficer")!=null){
				isAccountOfficer = request.getParameter("AccountOfficer");
			}
			AlphaSubTabVb alphaSubTab = new AlphaSubTabVb();
			alphaSubTab.setAlphaSubTab(relationshipPortfolioVb.getDivisionalHead());
			if("N".equalsIgnoreCase(isAccountOfficer)){
				arrayList = getRelationshipPortfolioWb().getReportDataByAO(alphaSubTab, null, relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth());
			}else{
				AccountOfficersVb accountOfficersVb = new AccountOfficersVb();
				accountOfficersVb.setAccountOfficer(relationshipPortfolioVb.getRelationShipManager());
				arrayList = getRelationshipPortfolioWb().getReportDataByAO(alphaSubTab, accountOfficersVb, relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth());
			}
			
			ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
			String PieData = createPiData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(5));
			arrayList.remove(5);
			arrayList.add(5, PieData);
			
			String StackStackColumnData = createStackColumnData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(2), (List<ColumnHeadersVb>)arrayList.get(3));
			arrayList.remove(2);
			arrayList.add(2, StackStackColumnData);
			
			
			arrayListTemp.add(relationshipPortfolioVb);
			arrayListTemp.add(arrayList);
			modelAndView.addObject("ExceptionCode", arrayListTemp);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView changeCusomer(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList arrayListTemp = new ArrayList();
		List arrayList = null;
		try{
			modelAndView = new ModelAndView("RelationshipPortfolio");
			RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
			ServletRequestDataBinder binder = createBinder(request, relationshipPortfolioVb);
			binder.bind(request);
			
			arrayList = getRelationshipPortfolioWb().getReportDataByCustomerId(relationshipPortfolioVb, relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth());

			ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
			String PieData = createPiData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(4));
			arrayList.remove(4);
			arrayList.add(4, PieData);
			
			String StackStackColumnData = createStackColumnData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(1), (List<ColumnHeadersVb>)arrayList.get(2));
			arrayList.remove(1);
			arrayList.add(1, StackStackColumnData);
			
			
			arrayListTemp.add(relationshipPortfolioVb);
			arrayListTemp.add(arrayList);
			modelAndView.addObject("CustomerIdExceptionCode", arrayListTemp);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reportDataByProduct(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList arrayListTemp = new ArrayList();
		List arrayList = null;
		String product = "";
		try{
			modelAndView = new ModelAndView("RelationshipPortfolio");
			RelationshipPortfolioVb relationshipPortfolioVb = new RelationshipPortfolioVb();
			ServletRequestDataBinder binder = createBinder(request, relationshipPortfolioVb);
			binder.bind(request);
			
			if(request.getParameter("SeletedProduct")!=null){
				product = request.getParameter("SeletedProduct");
			}			
			arrayList = getRelationshipPortfolioWb().getReportDataByProduct(relationshipPortfolioVb, relationshipPortfolioVb.getSelectYear(), relationshipPortfolioVb.getSelectMonth(), product);

			ReportsWriterVb reportsWriterVb= new ReportsWriterVb();
			String PieData = createPiData(reportsWriterVb, (List<ReportStgVb>) arrayList.get(0));
			
			modelAndView.addObject("PieCharExceptionCode", PieData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	

	public RelationshipPortfolioWb getRelationshipPortfolioWb() {
		return relationshipPortfolioWb;
	}
	public void setRelationshipPortfolioWb(
			RelationshipPortfolioWb relationshipPortfolioWb) {
		this.relationshipPortfolioWb = relationshipPortfolioWb;
	}
	
	public String createPiData(ReportsWriterVb reportsWriterVb, List<ReportStgVb> result) throws TransformerException, ParserConfigurationException{
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		
		rootElement.setAttribute("caption","P&L for "+(result.get(0)).getCaptionColumn3());
		rootElement.setAttribute("showValues", "1");
		rootElement.setAttribute("showpercentvalues", "1");
		rootElement.setAttribute("showpercentintooltip", "1");
		rootElement.setAttribute("bgcolor", "#FFFFFF");
		rootElement.setAttribute("showborder", "1");
		rootElement.setAttribute("basefontcolor", "2F2F2F");
		rootElement.setAttribute("showshadow", "0");
		rootElement.setAttribute("animation", "0");
		rootElement.setAttribute("palettecolors", "#BE3243,#986667,#BE6F71,#CB999A,#DFC0B1,#E0D0D0");

		//rootElement.setAttribute("palettecolors", "005C8E,00759B,0296D2,40C7F9,00496C");
		rootElement.setAttribute("showLabels", "1");
		rootElement.setAttribute("showLegend", "1");
		rootElement.setAttribute("legendPosition", "Bottom");
		
		for (int i = 0; i < result.size(); i++) {
			org.w3c.dom.Element categories = document.createElement("set");
			categories.setAttribute("label", result.get(i).getCaptionColumn2());
			categories.setAttribute("value", result.get(i).getDataColumn1());
			categories.setAttribute("displayValue", result.get(i).getDataColumn1());
			rootElement.appendChild(categories);
		}
		return transformDOMtoString(document);
	}
	public String createStackColumnData(ReportsWriterVb reportsWriterVb, List<ReportStgVb> result, List<ColumnHeadersVb> columnHeadersList) throws TransformerException, ParserConfigurationException{
		
		if(result == null || result.size() <= 0 || reportsWriterVb==null){
			return "";
		}
		reportsWriterVb.setReportsData(result);
		reportsWriterVb.setColumnHeaders(columnHeadersList);
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		org.w3c.dom.Document document = db.newDocument();
		org.w3c.dom.Element rootElement = document.createElement("chart");
		document.appendChild(rootElement);
		rootElement.setAttribute("caption","Trend Analysis by Product for P&L");
		
		rootElement.setAttribute("formatNumberScale","1");
		rootElement.setAttribute("showvalues","1");
		rootElement.setAttribute("plotfillalpha", "95");
		rootElement.setAttribute("formatnumberscale", "0");
		rootElement.setAttribute("showborder", "1");

		org.w3c.dom.Element categoriesMain = document.createElement("categories");
		rootElement.appendChild(categoriesMain);
		
		Boolean firstLoop = true;
		ArrayList<List<org.w3c.dom.Element>> serAC = new ArrayList<List<org.w3c.dom.Element>>();
		ArrayList<org.w3c.dom.Element> catAC = new ArrayList<org.w3c.dom.Element>();
		for(int cnt=0;cnt< reportsWriterVb.getReportsData().size();cnt++){
  			org.w3c.dom.Element dataset = document.createElement("dataset");
  			ReportStgVb objRData2 = reportsWriterVb.getReportsData().get(cnt);
  			dataset.setAttribute("seriesname", objRData2.getCaptionColumn2());
  			catAC.add(dataset);
			for(int cnt2 = 0;cnt2<columnHeadersList.size();cnt2++){
				ColumnHeadersVb headerObject = columnHeadersList.get(cnt2);
				org.w3c.dom.Element set = document.createElement("set");
				String value = findValue(objRData2, cnt2+1);
				value = value.replaceAll(",", "");
				set.setAttribute("link", "JavaScript:fnClickOnCharts(\""+objRData2.getCaptionColumn1()+','+headerObject.getCaption()+"\");");
				set.setAttribute("value", Math.abs(Double.parseDouble(value))+"");
				if(firstLoop){
					serAC.add(new ArrayList<org.w3c.dom.Element>());
				}
				serAC.get(cnt2).add(set);
			}  			
  			firstLoop = false;
  			rootElement.appendChild(dataset);
  		}
		for(int cnt5=0;cnt5<catAC.size();cnt5++){
			org.w3c.dom.Element seriesXML1 = catAC.get(cnt5);
			for(List<org.w3c.dom.Element> tmpAC: serAC){
				seriesXML1.appendChild(tmpAC.get(cnt5));
			}
			rootElement.appendChild(seriesXML1);
		}  		
  		for(ColumnHeadersVb columnHeadersVb: columnHeadersList){
			org.w3c.dom.Element category1 = document.createElement("category");
			category1.setAttribute("label", columnHeadersVb.getCaption());
			categoriesMain.appendChild(category1);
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

}
