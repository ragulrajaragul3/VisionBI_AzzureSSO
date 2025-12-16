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
import com.vision.vb.DBPFinMthBalancesVb;
import com.vision.wb.DBPFinMthBalancesWb;

public class DBPFinMthBalancesController extends MultiActionController{
	private DBPFinMthBalancesWb dbpFinMthBalancesWb;

	public DBPFinMthBalancesWb getDbpFinMthBalancesWb(){
		return dbpFinMthBalancesWb;
	}

	public void setDbpFinMthBalancesWb(DBPFinMthBalancesWb dbpFinMthBalancesWb){
		this.dbpFinMthBalancesWb = dbpFinMthBalancesWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPFinMthBalances");
			ArrayList arrayList = getDbpFinMthBalancesWb().getPageLoadValues();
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
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPFinMthBalancesPop1");
			DBPFinMthBalancesVb dbpFinMthBalancesVb=new DBPFinMthBalancesVb();
			ServletRequestDataBinder binder = createBinder(request, dbpFinMthBalancesVb);
			binder.bind(request);
			List<DBPFinMthBalancesVb> queryList = getDbpFinMthBalancesWb().getQueryPopupResults(dbpFinMthBalancesVb);
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DBPFinMthBalances");
			DBPFinMthBalancesVb dbpFinMthBalancesVb =new DBPFinMthBalancesVb();
			ServletRequestDataBinder binder = createBinder(request, dbpFinMthBalancesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DBPFinMthBalances");
			DBPFinMthBalancesVb dbpFinMthBalancesVb =new DBPFinMthBalancesVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpFinMthBalancesVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpFinMthBalancesVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpFinMthBalancesVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpFinMthBalancesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpFinMthBalancesWb().getQueryResults(dbpFinMthBalancesVb);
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
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPFinMthBalancesDetails");
			DBPFinMthBalancesVb dbpFinMthBalancesVb =new DBPFinMthBalancesVb();
			ServletRequestDataBinder binder = createBinder(request, dbpFinMthBalancesVb);
			binder.bind(request);
			ArrayList arrayList = getDbpFinMthBalancesWb().getDetailsPageLoadValues(dbpFinMthBalancesVb);
			ExceptionCode exceptionCode = getDbpFinMthBalancesWb().getQueryResultsForFinMthBalance(dbpFinMthBalancesVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
