package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.vb.FinDlyHeadersVb;
import com.vision.vb.FinDlyAuditVb;
import com.vision.vb.FinDlyBalancesVb;
import com.vision.wb.FinDlyHeadersWb;


public class FinDlyHeadersController extends MultiActionController {
	private FinDlyHeadersWb finDlyHeadersWb; 
	
	
	public FinDlyHeadersWb getFinDlyHeadersWb() {
		return finDlyHeadersWb;
	}
	public void setFinDlyHeadersWb(FinDlyHeadersWb finDlyHeadersWb) {
		this.finDlyHeadersWb = finDlyHeadersWb;
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyHeadersPop1");
			FinDlyHeadersVb finDlyHeadersVb=new FinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyHeadersVb);
			binder.bind(request);
			List<FinDlyHeadersVb> queryList = getFinDlyHeadersWb().getQueryPopupResults(finDlyHeadersVb);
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
			modelAndView = new ModelAndView("FinDlyHeaders");
			FinDlyHeadersVb finDlyHeadersVb=new FinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyHeadersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFinDlyHeadersWb().getQueryResults(finDlyHeadersVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			Object finDlyBalAC=exceptionCode.getResponse();
			arrListLocal.add(finDlyBalAC);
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
			modelAndView = new ModelAndView("FinDlyHeaders");
			ArrayList arrayList = getFinDlyHeadersWb().getPageLoadValues();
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyHeaders");
			FinDlyHeadersVb finDlyHeadersVb=new FinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyHeadersVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			FinDlyHeadersVb finDlyHeadersVb=new FinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyHeadersVb);
			binder.bind(request);
			modelAndView = new ModelAndView("FinDlyHeaders");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
