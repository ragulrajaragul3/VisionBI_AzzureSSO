package com.vision.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.vb.CEODashboard1Vb;
import com.vision.wb.CEODashboard1Wb;

public class CEODashboard1Controller extends MultiActionController{
	private CEODashboard1Wb ceoDashboard1Wb;
	public CEODashboard1Wb getCeoDashboard1Wb() {
		return ceoDashboard1Wb;
	}
	public void setCeoDashboard1Wb(CEODashboard1Wb ceoDashboard1Wb) {
		this.ceoDashboard1Wb = ceoDashboard1Wb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CEODashboard1");
			ArrayList arrayList = getCeoDashboard1Wb().getPageLoadValues();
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
			modelAndView = new ModelAndView("CEODashboard1");
			CEODashboard1Vb ceoDashboard1Vb = new CEODashboard1Vb();
			ServletRequestDataBinder binder = createBinder(request, ceoDashboard1Vb);
			binder.bind(request);			
			ArrayList arrayList = getCeoDashboard1Wb().getReportData(ceoDashboard1Vb);
			modelAndView.addObject("ChangeYearMonthDataSource", arrayList);
			modelAndView.addObject("ScreeFirstTime", "N");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
}
