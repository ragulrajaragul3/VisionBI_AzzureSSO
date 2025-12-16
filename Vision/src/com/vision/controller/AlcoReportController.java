package com.vision.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.ColumnHeadersVb;
import com.vision.vb.PromptIdsVb;
import com.vision.vb.PromptTreeVb;
import com.vision.vb.RCReportFieldsVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.wb.AlcoReportWb;
import com.vision.wb.ReportWriterWb;

public class AlcoReportController extends MultiActionController{
	private AlcoReportWb alcoReportWb;
	private ReportWriterWb reportWriterWb;
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AlcoReport");
			logger.info("ALCO Report Reditect: ");
//			ArrayList arrayList = getAlcoReportWb().getPageLoadValues();
//			session.setAttribute("pageLoadValues", arrayList);
			logger.info("ALCO Report Reditect: 11");
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			ReportsWriterVb vObject = new ReportsWriterVb();
			vObject.setReportId("ALCO001");
			ReportsWriterVb reportsWriterVb = getReportWriterWb().getReportDetail(vObject);
			ExceptionCode exceptionCode = getReportWriterWb().getQueryForPrompts(reportsWriterVb);
			//modelAndView.addObject("promptsPageLoadValues", exceptionCode);
			session.setAttribute("MPRPromptsValues", exceptionCode);
			
			request.getSession().removeAttribute("QueryPopupResult");
			modelAndView.addObject("ScreeFirstTime", "Y");
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			logger.info("ALCO Report Reditect: "+e.getMessage());
			return modelAndView;
		}
	}
	
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AlcoReport");
			ReportsWriterVb reportsWriterVb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ArrayList arrayList = getAlcoReportWb().getReportsData1(reportsWriterVb);
			ExceptionCode exceptionCode = CommonUtils.getResultObject("", Constants.SUCCESSFUL_OPERATION, "", "");
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			exceptionCode.setOtherInfo(reportsWriterVb);
			exceptionCode.setResponse(arrayList);
			exceptionCode.setActionType(query);
			session.setAttribute("QueryResults", arrayList);
			modelAndView.addObject("QueryResults", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public List<PromptIdsVb> getPdfPromptLstDrillDown(ReportsWriterVb executiveDashboardVb){
		 List<PromptIdsVb> promptlst = new ArrayList<PromptIdsVb>();	
		 PromptIdsVb vObject = new PromptIdsVb();
		 vObject.setPromptType("TEXT");
		 PromptTreeVb vObject1 = new PromptTreeVb();
		 vObject.setPromptString("Legal Vehicle");
		 vObject1 = new PromptTreeVb();
		 
		 vObject1.setField1(executiveDashboardVb.getMakerName().trim());
		 vObject1.setField2(executiveDashboardVb.getMakerName().trim());
		 vObject.setSelectedValue1(vObject1);
		 promptlst.add(vObject);
	
		 vObject = new PromptIdsVb();
		 vObject.setPromptString("Frequencey");
		 vObject.setPromptType("TEXT");
		 vObject1 = new PromptTreeVb();
		
		 vObject1.setField1(executiveDashboardVb.getReportSubject().trim());
		 vObject1.setField2(executiveDashboardVb.getReportSubject().trim());
		 vObject.setSelectedValue1(vObject1);
		 promptlst.add(vObject);
		 
		 vObject = new PromptIdsVb();
		 vObject.setPromptString("Reporting Date");
		 vObject.setPromptType("TEXT");
		 vObject1 = new PromptTreeVb();
		
		 vObject1.setField1(executiveDashboardVb.getVerifierName().trim());
		 vObject1.setField2(executiveDashboardVb.getVerifierName().trim());
		 vObject.setSelectedValue1(vObject1);
		 promptlst.add(vObject);
		 
		 vObject = new PromptIdsVb();
		 vObject.setPromptString("Previous Date");
		 vObject.setPromptType("TEXT");
		 vObject1 = new PromptTreeVb();
		
		 vObject1.setField1(executiveDashboardVb.getReportBody().trim());
		 vObject1.setField2(executiveDashboardVb.getReportBody().trim());
		 vObject.setSelectedValue1(vObject1);
		 promptlst.add(vObject);
		 

		return promptlst;
	}
	
	public void getMPRDashboardXlsExport(HttpServletRequest request,HttpServletResponse response){
		ExceptionCode exceptionCode = null;
		HttpSession session = request.getSession();
		try{
			PromptTreeVb promptTreeVb =new PromptTreeVb();
			ServletRequestDataBinder binder = createBinder(request, promptTreeVb);
			binder.bind(request);
			ReportsWriterVb reportsWriterVb =new ReportsWriterVb();
			binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			reportsWriterVb.setReportTitle(promptTreeVb.getPromptId());
			
			List<String> imageDataList = new ArrayList<String>();
			imageDataList.clear();			
			String exportString0 = request.getParameter("JSONKey0");
			if ( (!"".equalsIgnoreCase(exportString0)) && (exportString0 !=null)) {
				String expoString0[] = exportString0.split(",");
				if(expoString0.length>1)
					imageDataList.add(expoString0[1]);
			 }else{
				 imageDataList.add("");
			 }
			String exportString1 = request.getParameter("JSONKey1");
			if ( (!"".equalsIgnoreCase(exportString1)) && (exportString1 !=null)) {
				String expoString0[] = exportString1.split(",");
				if(expoString0.length>1)
					imageDataList.add(expoString0[1]);
			 }else{
				 imageDataList.add("");
			 }
			String exportString2 = request.getParameter("JSONKey2");
			if ( (!"".equalsIgnoreCase(exportString2)) && (exportString2 !=null)) {
				String expoString0[] = exportString2.split(",");
				if(expoString0.length>1)
					imageDataList.add(expoString0[1]);
			 }else{
				 imageDataList.add("");
			 }
			String exportString3 = request.getParameter("JSONKey3");
			if ( (!"".equalsIgnoreCase(exportString3)) && (exportString3 !=null)) {
				String expoString0[] = exportString3.split(",");
				if(expoString0.length>1)
					imageDataList.add(expoString0[1]);
			 }
			String exportString4 = request.getParameter("JSONKey4");
			if ( (!"".equalsIgnoreCase(exportString4)) && (exportString4 !=null)) {
				String expoString0[] = exportString4.split(",");
				if(expoString0.length>1)
					imageDataList.add(expoString0[1]);
			 }
			exceptionCode = new ExceptionCode();
			List<PromptIdsVb> prompts = getPdfPromptLstDrillDown(reportsWriterVb);
			if(session.getAttribute("QueryResults") == null)
				return;
			ArrayList list = (ArrayList)session.getAttribute("QueryResults");
			ExceptionCode exceptionCodeTemp = getAlcoReportWb().exportALCODashboardToXls(reportsWriterVb, exceptionCode, list, prompts, 
					SessionContextHolder.getContext().getVisionId(), imageDataList);
			System.out.println(exceptionCodeTemp.getErrorMsg());
			if(exceptionCodeTemp.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch(RuntimeCustomException re){
			re.printStackTrace();
			response.setStatus(404);
			System.out.println(re.getMessage());
			try {
				if(ValidationUtil.isValid(exceptionCode.getRequest())){
					response.getWriter().write((String)exceptionCode.getRequest());

				}
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
	
	/*public void getMPRDashboardXlsExport1(HttpServletRequest request,HttpServletResponse response){
		ExceptionCode exceptionCode = null;
		HttpSession session = request.getSession();
		try{
			PromptTreeVb promptTreeVb =new PromptTreeVb();
			ServletRequestDataBinder binder = createBinder(request, promptTreeVb);
			binder.bind(request);
			ReportsWriterVb reportsWriterVb =new ReportsWriterVb();
			reportsWriterVb.setReportTitle(promptTreeVb.getPromptId());
			exceptionCode = new ExceptionCode();
			promptTreeVb = (PromptTreeVb) exceptionCode.getOtherInfo();
//			List<PromptIdsVb> prompts = getPdfPromptLstDrillDown(promptTreeVb, true);
//			List<Object> columnHeadersList = new ArrayList<Object>();
			List<Object> columnHeadersList = new ArrayList<Object>();
			List<List<ColumnHeadersVb>> columnHeadersSubList = new ArrayList<List<ColumnHeadersVb>>();
			List<ColumnHeadersVb> tab1And2ColumnHeadersList = createColumnHeadersForSheet1And2("Nov-2019", "Oct-2019", "Nov-2018");
			columnHeadersList.add(tab1And2ColumnHeadersList); // Tab 1
			
			columnHeadersList.add(tab1And2ColumnHeadersList); // Tab 2
			
			List<ColumnHeadersVb> tab3ColumnHeadersList = createColumnHeadersForSheet3();
			columnHeadersList.add(tab3ColumnHeadersList); // Tab 3
			
			List<ColumnHeadersVb> tab41ColumnHeadersList = createColumnHeadersForSheet4And5("LOCAL CURRENCY DEPOSITS (N' Million)");
			columnHeadersSubList.add(tab41ColumnHeadersList); // Tab 4 1
			
			List<ColumnHeadersVb> tab42ColumnHeadersList = createColumnHeadersForSheet4And5("FOREIGN CURRENCY DEPOSITS ($'Million)");
			columnHeadersSubList.add(tab42ColumnHeadersList); // Tab 4 2
			
			List<ColumnHeadersVb> tab43ColumnHeadersList = createColumnHeadersForSheet4And5("TOTAL DEPOSITS (N'Million)");
			columnHeadersSubList.add(tab43ColumnHeadersList); // Tab 4 3
			
			columnHeadersList.add(columnHeadersSubList); // Tab 4
			
			columnHeadersList.add(columnHeadersSubList);  // Tab 5
			
			List<ColumnHeadersVb> tab6ColumnHeadersList = createColumnHeadersForSheet6And14And11And17And18("Nov-2019", true); 
			columnHeadersList.add(tab6ColumnHeadersList); // Tab 6
			
			List<ColumnHeadersVb> tab7ColumnHeadersList = createColumnHeadersForSheet7And8And9("Maturity Buckets (Amount in N'm)");
			columnHeadersList.add(tab7ColumnHeadersList); // Tab 7
			
			List<ColumnHeadersVb> tab8ColumnHeadersList = createColumnHeadersForSheet7And8And9("Maturity Buckets (Amount in $'m)");
			columnHeadersList.add(tab8ColumnHeadersList); // Tab 8
			
			List<ColumnHeadersVb> tab9ColumnHeadersList = createColumnHeadersForSheet7And8And9("Maturity Buckets");
			columnHeadersList.add(tab9ColumnHeadersList); // Tab 9
			
			List<ColumnHeadersVb> tab10ColumnHeadersList = createColumnHeadersForSheet10();
			columnHeadersList.add(tab10ColumnHeadersList); // Tab 10
			
			List<ColumnHeadersVb> tab11ColumnHeadersList = createColumnHeadersForSheet6And14And11And17And18("Nov-2019", false);
			columnHeadersList.add(tab11ColumnHeadersList); // Tab 11
			
			List<ColumnHeadersVb> tab12ColumnHeadersList = createColumnHeadersForSheet12And13();
			columnHeadersList.add(tab12ColumnHeadersList); // Tab 12
			
			columnHeadersList.add(tab12ColumnHeadersList); // Tab 13
			
			List<ColumnHeadersVb> tab14ColumnHeadersList = createColumnHeadersForSheet6And14And11And17And18("Nov-2019", true);
			columnHeadersList.add(tab14ColumnHeadersList); // Tab 14
			
			List<ColumnHeadersVb> tab151ColumnHeadersList = createColumnHeadersForSheet15And16("Large Funds Providers (LCY)");
			columnHeadersSubList = new ArrayList<List<ColumnHeadersVb>>();
			
			columnHeadersSubList.add(tab151ColumnHeadersList); // Tab 15 1
			
			List<ColumnHeadersVb> tab152ColumnHeadersList = createColumnHeadersForSheet15And16("Large Funds Providers (FCY)"); 
			columnHeadersSubList.add(tab152ColumnHeadersList); // Tab 15 2
			
			columnHeadersList.add(columnHeadersSubList); // Tab 15 
			
			columnHeadersSubList = new ArrayList<List<ColumnHeadersVb>>();
			
			List<ColumnHeadersVb> tab161ColumnHeadersList = createColumnHeadersForSheet15And16("Large Funds Providers (LCY)"); 
			columnHeadersSubList.add(tab161ColumnHeadersList);// Tab 16 1
			
			List<ColumnHeadersVb> tab162ColumnHeadersList = createColumnHeadersForSheet15And16("Large Funds Providers (FCY)"); 
			columnHeadersSubList.add(tab162ColumnHeadersList);// Tab 16 1
			
			List<ColumnHeadersVb> tab163ColumnHeadersList = createColumnHeadersForSheet15And16("Large Risk and Treasury Assets (LCY)"); 
			columnHeadersSubList.add(tab163ColumnHeadersList);// Tab 16 1
			
			List<ColumnHeadersVb> tab164ColumnHeadersList = createColumnHeadersForSheet15And16("Large Risk and Treasury Assets (FCY)"); 
			columnHeadersSubList.add(tab164ColumnHeadersList);// Tab 16 1
			
			columnHeadersList.add(columnHeadersSubList); // Tab 16
			
			List<ColumnHeadersVb> tab17ColumnHeadersList = createColumnHeadersForSheet6And14And11And17And18("Nov-2019", true);
			columnHeadersList.add(tab17ColumnHeadersList);// Tab 17
			
			List<ColumnHeadersVb> tab18ColumnHeadersList = createColumnHeadersForSheet6And14And11And17And18("Nov-2019", true);
			columnHeadersList.add(tab18ColumnHeadersList); // Tab 18
			
			List<ColumnHeadersVb> tab19ColumnHeadersList = createColumnHeadersForSheet19And20("List of Deposits Above Market Rates");
			columnHeadersList.add(tab19ColumnHeadersList);// Tab 19
			
			List<ColumnHeadersVb> tab20ColumnHeadersList = createColumnHeadersForSheet19And20("List of Assets Above Market Rates");
			columnHeadersList.add(tab20ColumnHeadersList);// Tab 20
			
			
			ExceptionCode exceptionCodeTemp = getAlcoReportWb().exportMprDashboardToXls(reportsWriterVb, exceptionCode, columnHeadersList, null, null, 
					SessionContextHolder.getContext().getVisionId());
			if(exceptionCodeTemp.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch(RuntimeCustomException re){
			response.setStatus(404);
			try {
				response.getWriter().write((String)exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}*/
	public void getMPRDashboardXlsExport2(HttpServletRequest request,HttpServletResponse response){
		ExceptionCode exceptionCode = null;
		HttpSession session = request.getSession();
		try{
			PromptTreeVb promptTreeVb =new PromptTreeVb();
			ServletRequestDataBinder binder = createBinder(request, promptTreeVb);
			binder.bind(request);
			ReportsWriterVb reportsWriterVb =new ReportsWriterVb();
			reportsWriterVb.setReportTitle(promptTreeVb.getPromptId());
			exceptionCode = new ExceptionCode();
			promptTreeVb = (PromptTreeVb) exceptionCode.getOtherInfo();
//			List<PromptIdsVb> prompts = getPdfPromptLstDrillDown(promptTreeVb, true);
//			List<Object> columnHeadersList = new ArrayList<Object>();
			List<Object> columnHeadersList = new ArrayList<Object>();
			List<List<ColumnHeadersVb>> columnHeadersSubList = new ArrayList<List<ColumnHeadersVb>>();
			
			reportsWriterVb.setSessionId("Temp1");
//			List<RCReportFieldsVb> templateStgData = getAlcoReportWb().getAlcoReportDao().getAlcoReportData(reportsWriterVb);
			List<RCReportFieldsVb> templateStgData =  null;
			ExceptionCode exceptionCodeTemp = getAlcoReportWb().exportMprDashboardToXls(reportsWriterVb, templateStgData, columnHeadersList, null, 
					SessionContextHolder.getContext().getVisionId());
			if(exceptionCodeTemp.getErrorCode()==1){
				response.setStatus(HttpServletResponse.SC_OK);
			}else{
				response.setStatus(404);
			}
			response.getWriter().write(exceptionCodeTemp.getErrorCode());
			response.getWriter().flush();
			response.getWriter().close();
			return;
		}catch(RuntimeCustomException re){
			response.setStatus(404);
			try {
				response.getWriter().write((String)exceptionCode.getRequest());
				response.getWriter().flush();
				response.getWriter().close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
	
	public AlcoReportWb getAlcoReportWb() {
		return alcoReportWb;
	}
	public void setAlcoReportWb(AlcoReportWb alcoReportWb) {
		this.alcoReportWb = alcoReportWb;
	}
	
	public List<ColumnHeadersVb> createColumnHeadersForSheet1And2(String month, String prevMonth, String prevYearMonth){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Date");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);
		int colNumber = 1;
		for(int loopCount =1; loopCount<4; loopCount++){
			columnHeadersVb = new ColumnHeadersVb();
			columnHeadersVb.setCaption(month);
			columnHeadersVb.setLabelRowNum(1);
			columnHeadersVb.setLabelColNum((loopCount+colNumber));
			columnHeadersVb.setColType("N");
			columnHeadersList.add(columnHeadersVb);
			colNumber++;
			columnHeadersVb = new ColumnHeadersVb();
			columnHeadersVb.setCaption(prevMonth);
			columnHeadersVb.setLabelRowNum(1);
			columnHeadersVb.setLabelColNum((loopCount+colNumber));
			columnHeadersVb.setColType("N");
			columnHeadersList.add(columnHeadersVb);
			colNumber++;
			columnHeadersVb = new ColumnHeadersVb();
			columnHeadersVb.setCaption("Variance ("+month+")");
			columnHeadersVb.setLabelRowNum(1);
			columnHeadersVb.setLabelColNum((loopCount+colNumber));
			columnHeadersVb.setColType("N");
			columnHeadersList.add(columnHeadersVb);
			colNumber++;
			columnHeadersVb = new ColumnHeadersVb();
			columnHeadersVb.setCaption(prevYearMonth);
			columnHeadersVb.setLabelRowNum(1);
			columnHeadersVb.setLabelColNum((loopCount+colNumber));
			columnHeadersVb.setColType("N");
			columnHeadersList.add(columnHeadersVb);
		}
		
		return columnHeadersList;
	}
	public List<ColumnHeadersVb> createColumnHeadersForSheet3(){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Date");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("USD");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("GBP");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("EUR");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(4);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Others");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Total FCY");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		return columnHeadersList;
	}
	public List<ColumnHeadersVb> createColumnHeadersForSheet4And5(String title){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(title);
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersVb.setColSpanNum(7);
		columnHeadersVb.setColspan(7);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Month");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-1");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-2");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(4);
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-3");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Last FYE");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-12");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		return columnHeadersList;
	}
	public List<ColumnHeadersVb> createColumnHeadersForSheet6And14And11And17And18(String month, boolean isLimit){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Month");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(month);
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-1");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-2");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(4);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-3");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Last FYE");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("M-12");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		if(isLimit){
			columnHeadersVb = new ColumnHeadersVb();
			columnHeadersVb.setCaption("Limits");
			columnHeadersVb.setLabelRowNum(1);;
			columnHeadersVb.setLabelColNum(8);
			columnHeadersList.add(columnHeadersVb);
		}
		return columnHeadersList;
	}
	
	public List<ColumnHeadersVb> createColumnHeadersForSheet7And8And9(String title){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(title);
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("0 - 1 Day");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("2 - 7 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("8 - 15 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(4);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("16 - 30 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("31 - 60 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("61 - 90 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("91 - 180 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(8);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("181 - 365 Days");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(9);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(">= 1 - 2 Years");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(10);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(">2 Years");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(11);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Total");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(12);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		return columnHeadersList;
	}
	
	public List<ColumnHeadersVb> createColumnHeadersForSheet10(){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Currency");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Stress Level");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Net Cash Outflow");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Liquidity Buffer");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(4);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Coverage Ratio");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Survival Horizon (Days)");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Status");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Contingency Funding");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(8);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		return columnHeadersList;
	}
	
	public List<ColumnHeadersVb> createColumnHeadersForSheet12And13(){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Bucket");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("< 1 Month");
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("1-3 Months");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("3-6 Months");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(4);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("6-12 Months");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(">= 1 - 2 Years");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(">= 2 - 5 Years");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(">5 Years");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(8);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Non-Interest Bearing");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(9);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Total");
		columnHeadersVb.setLabelRowNum(1);;
		columnHeadersVb.setLabelColNum(10);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		return columnHeadersList;
	}
	
	public List<ColumnHeadersVb> createColumnHeadersForSheet15And16(String title){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(title);
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersVb.setColSpanNum(8);
		columnHeadersVb.setColspan(8);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("S/n");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Customer Name");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("% of Deposits");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Average Rate");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(4);
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Tenor");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("On Market/ Off Market");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Sector");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Volatile/ Non volatile");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(8);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		return columnHeadersList;
	}
	
	public List<ColumnHeadersVb> createColumnHeadersForSheet19And20(String title){
		List<ColumnHeadersVb> columnHeadersList = new ArrayList<ColumnHeadersVb>();
		ColumnHeadersVb columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption(title);
		columnHeadersVb.setLabelRowNum(1);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersVb.setColSpanNum(8);
		columnHeadersVb.setColspan(8);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("S/n");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(1);
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Product");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(2);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Customer Names");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(3);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Principal Amount");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(4);
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Rate");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(5);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);

		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Maturity Date");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(6);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Market Deposits Rate");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(7);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		columnHeadersVb = new ColumnHeadersVb();
		columnHeadersVb.setCaption("Difference");
		columnHeadersVb.setLabelRowNum(2);
		columnHeadersVb.setLabelColNum(8);
		columnHeadersVb.setColType("N");
		columnHeadersList.add(columnHeadersVb);
		
		return columnHeadersList;
	}

	public ReportWriterWb getReportWriterWb() {
		return reportWriterWb;
	}

	public void setReportWriterWb(ReportWriterWb reportWriterWb) {
		this.reportWriterWb = reportWriterWb;
	}
	
}
