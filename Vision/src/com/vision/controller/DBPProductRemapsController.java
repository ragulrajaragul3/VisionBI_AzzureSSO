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
import com.vision.vb.DBPProductRemapsVb;
import com.vision.wb.DBPProductRemapsWb;

public class DBPProductRemapsController extends MultiActionController{
	private DBPProductRemapsWb dbpProductRemapsWb;
	
	public DBPProductRemapsWb getDbpProductRemapsWb() {
		return dbpProductRemapsWb;
	}

	public void setDbpProductRemapsWb(DBPProductRemapsWb dbpProductRemapsWb) {
		this.dbpProductRemapsWb = dbpProductRemapsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPProductRemaps");
			ArrayList arrayList = getDbpProductRemapsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPProductRemapsPop1");
			DBPProductRemapsVb dbpProductRemapsVb=new DBPProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpProductRemapsVb);
			binder.bind(request);
			List<DBPProductRemapsVb> queryList = getDbpProductRemapsWb().getQueryPopupResults(dbpProductRemapsVb);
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
			modelAndView = new ModelAndView("DBPProductRemaps");
			DBPProductRemapsVb dbpContractsVb =new DBPProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpContractsVb);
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
			modelAndView = new ModelAndView("DBPProductRemaps");
			DBPProductRemapsVb dbpContractsVb =new DBPProductRemapsVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpContractsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpContractsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpContractsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpContractsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpProductRemapsWb().getQueryResults(dbpContractsVb);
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
			modelAndView = new ModelAndView("DBPProductRemapsDetails");
			DBPProductRemapsVb dbpContractsVb =new DBPProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpContractsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpProductRemapsWb().getDetailsPageLoadValues(dbpContractsVb);
			ExceptionCode exceptionCode = getDbpProductRemapsWb().getQueryResultsForMergeTable(dbpContractsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}

