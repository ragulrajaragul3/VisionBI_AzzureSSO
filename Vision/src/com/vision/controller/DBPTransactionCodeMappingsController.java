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
import com.vision.vb.DBPTransactionCodeMappingsVb;
import com.vision.wb.DBPTransactionCodeMappingsWb;

public class DBPTransactionCodeMappingsController extends MultiActionController{
	private DBPTransactionCodeMappingsWb dbpTransactionCodeMappingsWb;
	public DBPTransactionCodeMappingsWb getDbpTransactionCodeMappingsWb() {
		return dbpTransactionCodeMappingsWb;
	}

	public void setDbpTransactionCodeMappingsWb(
			DBPTransactionCodeMappingsWb dbpTransactionCodeMappingsWb) {
		this.dbpTransactionCodeMappingsWb = dbpTransactionCodeMappingsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPTransactionCodeMappings");
			ArrayList arrayList = getDbpTransactionCodeMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPTransactionCodeMappingsPop1");
			DBPTransactionCodeMappingsVb dbpTransactionCodeMappingsVb=new DBPTransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpTransactionCodeMappingsVb);
			binder.bind(request);
			List<DBPTransactionCodeMappingsVb> queryList = getDbpTransactionCodeMappingsWb().getQueryPopupResults(dbpTransactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("DBPTransactionCodeMappings");
			DBPTransactionCodeMappingsVb dbpGlMappingsVb =new DBPTransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpGlMappingsVb);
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
			modelAndView = new ModelAndView("DBPTransactionCodeMappings");
			DBPTransactionCodeMappingsVb dbpGlMappingsVb =new DBPTransactionCodeMappingsVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpGlMappingsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpGlMappingsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpGlMappingsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpGlMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpTransactionCodeMappingsWb().getQueryResults(dbpGlMappingsVb);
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
			modelAndView = new ModelAndView("DBPTransactionCodeMappingsDetails");
			DBPTransactionCodeMappingsVb dbpGlMappingsVb =new DBPTransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpGlMappingsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpTransactionCodeMappingsWb().getDetailsPageLoadValues(dbpGlMappingsVb);
			ExceptionCode exceptionCode = getDbpTransactionCodeMappingsWb().getQueryResultsForTransCodeMap(dbpGlMappingsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}