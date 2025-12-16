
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
import com.vision.vb.DBPCurrencyRatesDlyVb;
import com.vision.vb.DBPProductRemapsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.DBPCurrencyRatesDlyErrorWb;

public class DBPCurrencyRatesDlyController extends MultiActionController{
	private DBPCurrencyRatesDlyErrorWb dbpCurrencyRatesDlyErrorWb;
	
	public DBPCurrencyRatesDlyErrorWb getDbpCurrencyRatesDlyErrorWb() {
		return dbpCurrencyRatesDlyErrorWb;
	}

	public void setDbpCurrencyRatesDlyErrorWb(
			DBPCurrencyRatesDlyErrorWb dbpCurrencyRatesDlyErrorWb) {
		this.dbpCurrencyRatesDlyErrorWb = dbpCurrencyRatesDlyErrorWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPCurrencyRatesDly");
			ArrayList arrayList = getDbpCurrencyRatesDlyErrorWb().getPageLoadValues();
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
	
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPCurrencyRatesDlyPop1");
			DBPCurrencyRatesDlyVb currencyRatesDlyVb=new DBPCurrencyRatesDlyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesDlyVb);
			binder.bind(request);
			List<DBPCurrencyRatesDlyVb> queryList =getDbpCurrencyRatesDlyErrorWb().getQueryPopupResults(currencyRatesDlyVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DBPCurrencyRatesDly");
			DBPCurrencyRatesDlyVb dbpCurrencyRatesDlyVb =new DBPCurrencyRatesDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCurrencyRatesDlyVb);
			binder.bind(request);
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
			modelAndView = new ModelAndView("DBPCurrencyRatesDly");
			DBPCurrencyRatesDlyVb dbpCurrencyRatesDlyVb =new DBPCurrencyRatesDlyVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCurrencyRatesDlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCurrencyRatesDlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCurrencyRatesDlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpCurrencyRatesDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode =getDbpCurrencyRatesDlyErrorWb().getQueryResults(dbpCurrencyRatesDlyVb);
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
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPCurrencyRatesDlyDetails");
			DBPCurrencyRatesDlyVb dbpCurrencyRatesDlyVb =new DBPCurrencyRatesDlyVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCurrencyRatesDlyVb);
			binder.bind(request);
			ArrayList arrayList = getDbpCurrencyRatesDlyErrorWb().getDetailsPageLoadValues(dbpCurrencyRatesDlyVb);
			ExceptionCode exceptionCode = getDbpCurrencyRatesDlyErrorWb().getQueryResultsForCcyRatesDly(dbpCurrencyRatesDlyVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
}