package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.wb.AllocationFrequencyWb;
import com.vision.wb.KpiFunctionsWb;
import com.vision.exception.ExceptionCode;
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.KpiFunctionsVb;
import com.vision.vb.MISFunctionsVb;


public class KpiFunctionsController extends MultiActionController {
	private KpiFunctionsWb kpiFunctionsWb; 
	
	public KpiFunctionsWb getKpiFunctionsWb() {
		return kpiFunctionsWb;
	}
 
	public void setKpiFunctionsWb(KpiFunctionsWb kpiFunctionsWb) {
		this.kpiFunctionsWb = kpiFunctionsWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KPIFunctions");
			ExceptionCode exceptionCode = getKpiFunctionsWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", exceptionCode);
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
	public ModelAndView copy(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("KPIFunctions");
			KpiFunctionsVb kpiFunctionsVb=new KpiFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiFunctionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiFunctionsWb().copyRecord(kpiFunctionsVb);
			exceptionCode.setActionType("Copy");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KPIFunctions");
			KpiFunctionsVb kpiFunctionsVb=new KpiFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiFunctionsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			KpiFunctionsVb kpiFunctionsVb=new KpiFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiFunctionsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("KPIFunctions");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			KpiFunctionsVb kpiFunctionsVb=new KpiFunctionsVb();
			modelAndView = new ModelAndView("KPIFunctions");
			if(request.getParameter("countryApp")!=null)
				kpiFunctionsVb.setCountry(request.getParameter("countryApp"));
			if(request.getParameter("leBookApp")!=null)
				kpiFunctionsVb.setLeBook(request.getParameter("leBookApp"));
			if(request.getParameter("versionIdApp")!=null)
				kpiFunctionsVb.setVersionid(request.getParameter("versionIdApp"));
			if(request.getParameter("fromAppPeriod")!=null)
				kpiFunctionsVb.setFromPeriod(request.getParameter("fromAppPeriod"));
			if(request.getParameter("toPeriodApp")!=null)
				kpiFunctionsVb.setToPeriod(request.getParameter("toPeriodApp"));
			if(request.getParameter("kpiProcessDefId")!=null)
				kpiFunctionsVb.setKpiProcessDefId(request.getParameter("kpiProcessDefId"));
			ExceptionCode exceptionCode = getKpiFunctionsWb().approve(kpiFunctionsVb);
			exceptionCode.setActionType("ApproveResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView error(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KpiFunctionsErrors");
			KpiFunctionsVb kpiFunctionsVb=new KpiFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiFunctionsVb);
			String errorList = (String)session.getAttribute("errorDesc");
			binder.bind(request);
			modelAndView.addObject("errorList", errorList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
