package com.vision.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.vb.ReportsWriterVb;
import com.vision.wb.CEODashboard2Wb;

public class CEODashboard2Controller extends MultiActionController{
	private CEODashboard2Wb ceoDashboard2Wb;
	public CEODashboard2Wb getCeoDashboard2Wb() {
		return ceoDashboard2Wb;
	}
	public void setCeoDashboard2Wb(CEODashboard2Wb ceoDashboard2Wb) {
		this.ceoDashboard2Wb = ceoDashboard2Wb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CEODashboard2");
			ArrayList arrayList = getCeoDashboard2Wb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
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
	public ModelAndView changeDataSourceYearMonth(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CEODashboard2");
			ReportsWriterVb ceoDashboard1Vb = new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, ceoDashboard1Vb);
			binder.bind(request);			
			ArrayList arrayList = getCeoDashboard2Wb().getReportData(ceoDashboard1Vb);
			modelAndView.addObject("ChangeYearMonthDataSource", arrayList);
			modelAndView.addObject("ScreeFirstTime", "N");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
}
