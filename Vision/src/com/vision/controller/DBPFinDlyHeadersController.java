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
import com.vision.vb.DBPFinDlyHeadersVb;
import com.vision.wb.DBPFinDlyHeadersWb;

public class DBPFinDlyHeadersController extends MultiActionController{
	private DBPFinDlyHeadersWb dbpFinDlyHeadersWb;

	public DBPFinDlyHeadersWb getDbpFinDlyHeadersWb() {
		return dbpFinDlyHeadersWb;
	}

	public void setDbpFinDlyHeadersWb(DBPFinDlyHeadersWb dbpFinDlyHeadersWb) {
		this.dbpFinDlyHeadersWb = dbpFinDlyHeadersWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPFinDlyHeaders");
			ArrayList arrayList = getDbpFinDlyHeadersWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPFinDlyHeadersPop1");
			DBPFinDlyHeadersVb finDlyTransCountVb=new DBPFinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			List<DBPFinDlyHeadersVb> queryList = getDbpFinDlyHeadersWb().getQueryPopupResults(finDlyTransCountVb);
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
			modelAndView = new ModelAndView("DBPFinDlyHeaders");
			DBPFinDlyHeadersVb dbpFinDlyHeadersVb =new DBPFinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, dbpFinDlyHeadersVb);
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
			modelAndView = new ModelAndView("DBPFinDlyHeaders");
			DBPFinDlyHeadersVb dbpFinDlyHeadersVb =new DBPFinDlyHeadersVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpFinDlyHeadersVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpFinDlyHeadersVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpFinDlyHeadersVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpFinDlyHeadersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpFinDlyHeadersWb().getQueryResults(dbpFinDlyHeadersVb);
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
			modelAndView = new ModelAndView("DBPFinDlyHeadersDetails");
			DBPFinDlyHeadersVb dbpFinDlyHeadersVb =new DBPFinDlyHeadersVb();
			ServletRequestDataBinder binder = createBinder(request, dbpFinDlyHeadersVb);
			binder.bind(request);
			ArrayList arrayList = getDbpFinDlyHeadersWb().getDetailsPageLoadValues(dbpFinDlyHeadersVb);
			ExceptionCode exceptionCode = getDbpFinDlyHeadersWb().getQueryResultsForFinDlyHeaders(dbpFinDlyHeadersVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
}
