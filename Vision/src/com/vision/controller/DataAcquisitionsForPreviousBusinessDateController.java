package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.DataAcquisitionsForPreviousBusinessDateVb;
import com.vision.wb.DataAcquisitionsForPreviousBusinessDateWb;

public class DataAcquisitionsForPreviousBusinessDateController extends MultiActionController {
	
	private DataAcquisitionsForPreviousBusinessDateWb dataAcquisitionsForPreviousBusinessDateWb; 
	
	public DataAcquisitionsForPreviousBusinessDateWb getDataAcquisitionsForPreviousBusinessDateWb() {
		return dataAcquisitionsForPreviousBusinessDateWb;
	}
	public void setDataAcquisitionsForPreviousBusinessDateWb(
			DataAcquisitionsForPreviousBusinessDateWb dataAcquisitionsForPreviousBusinessDateWb) {
		this.dataAcquisitionsForPreviousBusinessDateWb = dataAcquisitionsForPreviousBusinessDateWb;
	}
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquisitionsForPreviousBusinessDatePop1");
			ArrayList arrayList = getDataAcquisitionsForPreviousBusinessDateWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			DataAcquisitionsForPreviousBusinessDateVb dataAcquisitionsForPreviousBusinessDateVb=new DataAcquisitionsForPreviousBusinessDateVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsForPreviousBusinessDateVb);
			binder.bind(request);
			List<DataAcquisitionsForPreviousBusinessDateVb> queryList = getDataAcquisitionsForPreviousBusinessDateWb().getQueryPopupResults(dataAcquisitionsForPreviousBusinessDateVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DataAcquisitionsPrevBusDate");
			DataAcquisitionsForPreviousBusinessDateVb dataAcquisitionsForPreviousBusinessDateVb=new DataAcquisitionsForPreviousBusinessDateVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsForPreviousBusinessDateVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquisitionsForPreviousBusinessDateWb().getQueryResults(dataAcquisitionsForPreviousBusinessDateVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquisitionsPrevBusDate");
			ArrayList arrayList = getDataAcquisitionsForPreviousBusinessDateWb().getPageLoadValues();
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsPrevBusDate");
			DataAcquisitionsForPreviousBusinessDateVb dataAcquisitionsForPreviousBusinessDateVb=new DataAcquisitionsForPreviousBusinessDateVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsForPreviousBusinessDateVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			DataAcquisitionsForPreviousBusinessDateVb dataAcquisitionsForPreviousBusinessDateVb=new DataAcquisitionsForPreviousBusinessDateVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsForPreviousBusinessDateVb);
			binder.bind(request);
			modelAndView = new ModelAndView("DataAcquisitionsPrevBusDate");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}