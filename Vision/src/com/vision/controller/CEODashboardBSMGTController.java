package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.wb.CEODashboardBSMGTWb;

public class CEODashboardBSMGTController extends MultiActionController{
	private CEODashboardBSMGTWb CEODashboardBSMGTWb;
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CEODashboardBSMGT");
			List arrayList = getCEODashboardBSMGTWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			session.removeAttribute("getReportChartDataResultHandler");
			modelAndView.addObject("ScreeFirstTime", "Y");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView createChartProfitability(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			ArrayList chartDataAC = null;
			ArrayList chartColumnHeadersAC = null;
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CEODashboardBSMGT");
			List tmpListData = (ArrayList)session.getAttribute("pageLoadValues");
			ExceptionCode exceptionCode = new ExceptionCode();
			exceptionCode = (ExceptionCode)tmpListData.get(5);
			ArrayList arrayListReq = (ArrayList)exceptionCode.getRequest();
			chartDataAC = (ArrayList)arrayListReq.get(0);
			chartColumnHeadersAC = (ArrayList)arrayListReq.get(1);
			int rowIdx = 0;
			int colIdx = 0;
			String chartData = "";
			if(request.getParameter("rowIndex") != null)
				rowIdx =Integer.parseInt(request.getParameter("rowIndex"));
			if(request.getParameter("columnIndex") != null)
				colIdx =Integer.parseInt(request.getParameter("columnIndex"));
			ArrayList listReportData = new ArrayList();
			if(colIdx >= 0 && colIdx <= 3){
				listReportData.add(chartDataAC.get(rowIdx));
				listReportData.add(chartDataAC.get(rowIdx + 21));
				chartData = getCEODashboardBSMGTWb().createChartData(chartColumnHeadersAC, listReportData);
			}else if(rowIdx != 5){
				listReportData.add(chartDataAC.get(rowIdx + 11));
				listReportData.add(chartDataAC.get(rowIdx + 12 + 20));
				chartData = getCEODashboardBSMGTWb().createChartData(chartColumnHeadersAC, listReportData);
			}
			session.setAttribute("getReportChartDataResultHandler", chartData);
			modelAndView.addObject("getReportChartDataResultHandler", chartData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public CEODashboardBSMGTWb getCEODashboardBSMGTWb() {
		return CEODashboardBSMGTWb;
	}
	public void setCEODashboardBSMGTWb(CEODashboardBSMGTWb cEODashboardBSMGTWb) {
		CEODashboardBSMGTWb = cEODashboardBSMGTWb;
	}	
}
