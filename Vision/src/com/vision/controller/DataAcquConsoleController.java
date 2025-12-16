package com.vision.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.DataAcquConsoleVb;
import com.vision.wb.DataAcquConsoleWb;

public class DataAcquConsoleController extends MultiActionController {
	
	private DataAcquConsoleWb dataAcquConsoleWb;

	public DataAcquConsoleWb getDataAcquConsoleWb() {
		return dataAcquConsoleWb;
	}

	public void setDataAcquConsoleWb(DataAcquConsoleWb dataAcquConsoleWb) {
		this.dataAcquConsoleWb = dataAcquConsoleWb;
	}
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquConsole");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			dataAcquConsoleVb.setReportId("ACQCON001");
			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getPageLoadValues(dataAcquConsoleVb);
			modelAndView.addObject("dataAcqPageLoadValues", exceptionCode);
			
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownCategoryType(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquConsoleCategoryType");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			dataAcquConsoleVb.setMaxRecords(40);
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getDrillDownCategoryTypeValues(dataAcquConsoleVb);
			modelAndView.addObject("dataAcqDrillDownPageLoadValues", exceptionCode);
			
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownStakeHolder(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquConsoleStakeHolder");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getDrillDownStakeHolderValues(dataAcquConsoleVb);
			modelAndView.addObject("dataAcqDrillDownStakeHolderValues", exceptionCode);
			
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownSms(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquAlertSmsConsole");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			int loopCnt=0;
			if(request.getParameter("loopCnt") != null)
				loopCnt=Integer.parseInt(request.getParameter("loopCnt"));
		
			if(request.getParameter("template"+loopCnt) != null)
				dataAcquConsoleVb.setTemplate(request.getParameter("template"+loopCnt));
				
			dataAcquConsoleVb.setReportId("ACQ_ALERT");
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getDrillDownAlertValues(dataAcquConsoleVb);
			modelAndView.addObject("DataAcquAlertSmsConsole", exceptionCode);
			
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownEmail(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquAlertEmailConsole");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			int loopCnt=0;
			if(request.getParameter("loopCnt") != null)
				loopCnt=Integer.parseInt(request.getParameter("loopCnt"));
		
			if(request.getParameter("template"+loopCnt) != null)
				dataAcquConsoleVb.setTemplate(request.getParameter("template"+loopCnt));
			
			dataAcquConsoleVb.setReportId("ACQ_ALERT");
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getDrillDownAlertValues(dataAcquConsoleVb);
			modelAndView.addObject("DataAcquAlertEmailConsole", exceptionCode);
			
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownAudit(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquAlertAuditConsole");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			int loopCnt=0;
			if(request.getParameter("loopCnt") != null)
				loopCnt=Integer.parseInt(request.getParameter("loopCnt"));
		
			if(request.getParameter("template") != null)
				dataAcquConsoleVb.setTemplate(request.getParameter("template"));
			
			if(request.getParameter("leBook") != null)
				dataAcquConsoleVb.setLeBook(request.getParameter("leBook"));
			
			if(request.getParameter("stakeHolderBusinessDate") != null)
				dataAcquConsoleVb.setBusinessDate(request.getParameter("stakeHolderBusinessDate"));
			
			if(request.getParameter("stakeHolderBusinessDate") != null)
				dataAcquConsoleVb.setBusinessDate1(request.getParameter("stakeHolderBusinessDate"));
			
			dataAcquConsoleVb.setReportId("ACQ_ALERT");
			
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getDrillDownAlertValues(dataAcquConsoleVb);
			modelAndView.addObject("DataAcquAlertAuditConsole", exceptionCode);
			
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownTemplate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquAlertTemplate");
			
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			ArrayList arrayList = getDataAcquConsoleWb().getTemplatePageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			
			if(request.getParameter("leBook") != null)
				dataAcquConsoleVb.setLeBook(request.getParameter("leBook"));
		
			if(request.getParameter("templateName") != null)
				dataAcquConsoleVb.setTemplate(request.getParameter("templateName"));
			
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getQueryResults(dataAcquConsoleVb);
			modelAndView.addObject("DataAcquAlertTemplateConsole", exceptionCode);
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView drillDownAcquistionData(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquStatus");
			DataAcquConsoleVb dataAcquConsoleVb=new DataAcquConsoleVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquConsoleVb);
			binder.bind(request);
			
			if(request.getParameter("categoryType") != null)
				dataAcquConsoleVb.setCategoryType(request.getParameter("categoryType"));
		
			ExceptionCode exceptionCode = getDataAcquConsoleWb().getDrillDownDataStatus(dataAcquConsoleVb);
			modelAndView.addObject("DataAcquConsoleDataStatus", exceptionCode);
		    request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
}