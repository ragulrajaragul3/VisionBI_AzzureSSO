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
import com.vision.vb.DBPMergeTableVb;
import com.vision.wb.DBPMergeTableErrorsWb;

public class DBPMergeTableErrorsController extends MultiActionController{
	private DBPMergeTableErrorsWb dbpMergeTableErrorsWb;
	
	public DBPMergeTableErrorsWb getDbpMergeTableErrorsWb() {
		return dbpMergeTableErrorsWb;
	}

	public void setDbpMergeTableErrorsWb(DBPMergeTableErrorsWb dbpMergeTableErrorsWb) {
		this.dbpMergeTableErrorsWb = dbpMergeTableErrorsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPMergeTable");
			ArrayList arrayList = getDbpMergeTableErrorsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPMergeTablePop1");
			DBPMergeTableVb finDlyTransCountVb=new DBPMergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			List<DBPMergeTableVb> queryList = getDbpMergeTableErrorsWb().getQueryPopupResults(finDlyTransCountVb);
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
			modelAndView = new ModelAndView("DBPMergeTable");
			DBPMergeTableVb dbpMergeTableVb =new DBPMergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, dbpMergeTableVb);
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
			modelAndView = new ModelAndView("DBPMergeTable");
			DBPMergeTableVb dbpMergeTableVb =new DBPMergeTableVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpMergeTableVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpMergeTableVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpMergeTableVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpMergeTableVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpMergeTableErrorsWb().getQueryResults(dbpMergeTableVb);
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
			modelAndView = new ModelAndView("DBPMergeTableDetails");
			DBPMergeTableVb dbpMergeTableVb =new DBPMergeTableVb();
			ServletRequestDataBinder binder = createBinder(request, dbpMergeTableVb);
			binder.bind(request);
			ArrayList arrayList = getDbpMergeTableErrorsWb().getDetailsPageLoadValues(dbpMergeTableVb);
			ExceptionCode exceptionCode = getDbpMergeTableErrorsWb().getQueryResultsForMergeTable(dbpMergeTableVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
