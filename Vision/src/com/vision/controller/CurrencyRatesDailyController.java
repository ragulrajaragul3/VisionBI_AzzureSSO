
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
import com.vision.vb.ReviewResultVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.CurrencyRatesDailyVb;
import com.vision.wb.CurrencyRatesDailyWb;


public class CurrencyRatesDailyController extends MultiActionController {
	private CurrencyRatesDailyWb currencyRatesDailyWb; 
	
	public CurrencyRatesDailyWb getCurrencyRatesDailyWb() {
		return currencyRatesDailyWb;
	}
	public void setCurrencyRatesDailyWb(CurrencyRatesDailyWb currencyRatesDailyWb) {
		this.currencyRatesDailyWb = currencyRatesDailyWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CurrencyRatesDaily");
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
	public ModelAndView queryResultsByDate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("CurrencyRatesDaily");
			CurrencyRatesDailyVb currencyRatesDailyVb=new CurrencyRatesDailyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesDailyVb);
			binder.bind(request);
			String value=currencyRatesDailyVb.getCcyRatesDate();  
			if (value !=null && value.length()>=2){  
			   String lastTwo=value.substring(0, 2);
			  currencyRatesDailyVb.setCurrencyDate(lastTwo);
			}
			ExceptionCode exceptionCode = getCurrencyRatesDailyWb().getQueryResults(currencyRatesDailyVb);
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
	public ModelAndView queryResultsByCurrency(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("CurrencyRatesDaily");
			CurrencyRatesDailyVb currencyRatesDailyVb=new CurrencyRatesDailyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesDailyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrencyRatesDailyWb().getQueryResultsByCurrency(currencyRatesDailyVb);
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
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("CurrencyRatesDaily");
			CurrencyRatesDailyVb currencyRatesDailyVb=new CurrencyRatesDailyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesDailyVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
}
