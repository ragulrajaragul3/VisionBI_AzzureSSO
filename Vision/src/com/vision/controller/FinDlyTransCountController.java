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
import com.vision.vb.FinDlyTransCountVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FinDlyTransCountWb;

public class FinDlyTransCountController extends MultiActionController{
	private FinDlyTransCountWb finDlyTransCountWb;
	List<FinDlyTransCountVb> legalVehicleRatesList = new ArrayList<FinDlyTransCountVb>();
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyTransCountPop1");
			FinDlyTransCountVb finDlyTransCountVb=new FinDlyTransCountVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			List<FinDlyTransCountVb> queryList = getFinDlyTransCountWb().getQueryPopupResults(finDlyTransCountVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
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
			modelAndView = new ModelAndView("FinDlyTransCount");
			FinDlyTransCountVb finDlyTransCountVb=new FinDlyTransCountVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				finDlyTransCountVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					finDlyTransCountVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				finDlyTransCountVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getFinDlyTransCountWb().getQueryResults(finDlyTransCountVb);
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("FinDlyTransCount");
			FinDlyTransCountVb finDlyTransCountVb=new FinDlyTransCountVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinDlyTransCount");
			ArrayList arrayList = getFinDlyTransCountWb().getPageLoadValues();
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
	public FinDlyTransCountWb getFinDlyTransCountWb() {
		return finDlyTransCountWb;
	}
	public void setFinDlyTransCountWb(FinDlyTransCountWb finDlyTransCountWb) {
		this.finDlyTransCountWb = finDlyTransCountWb;
	}

}
