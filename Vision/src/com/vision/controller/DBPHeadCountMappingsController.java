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
import com.vision.vb.DBPHeadCountMappingsVb;
import com.vision.wb.DBPHeadCountMappingsWb;

public class DBPHeadCountMappingsController extends MultiActionController{
	private DBPHeadCountMappingsWb dbpHeadCountMappingsWb; 

	public DBPHeadCountMappingsWb getDbpHeadCountMappingsWb() {
		return dbpHeadCountMappingsWb;
	}

	public void setDbpHeadCountMappingsWb(
			DBPHeadCountMappingsWb dbpHeadCountMappingsWb) {
		this.dbpHeadCountMappingsWb = dbpHeadCountMappingsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPHeadCountMappings");
			ArrayList arrayList = getDbpHeadCountMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPHeadCountMappingsPop1");
			DBPHeadCountMappingsVb dbpHeadCountVb=new DBPHeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpHeadCountVb);
			binder.bind(request);
			List<DBPHeadCountMappingsVb> queryList = getDbpHeadCountMappingsWb().getQueryPopupResults(dbpHeadCountVb);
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
			modelAndView = new ModelAndView("DBPHeadCountMappings");
			DBPHeadCountMappingsVb dbpHeadCountMappingsVb =new DBPHeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpHeadCountMappingsVb);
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
			modelAndView = new ModelAndView("DBPHeadCountMappings");
			DBPHeadCountMappingsVb dbpHeadCountMappingsVb =new DBPHeadCountMappingsVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpHeadCountMappingsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpHeadCountMappingsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpHeadCountMappingsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpHeadCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpHeadCountMappingsWb().getQueryResults(dbpHeadCountMappingsVb);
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
			modelAndView = new ModelAndView("DBPHeadCountMappingsDetails");
			DBPHeadCountMappingsVb dbpHeadCountMappingsVb =new DBPHeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpHeadCountMappingsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpHeadCountMappingsWb().getDetailsPageLoadValues(dbpHeadCountMappingsVb);
			ExceptionCode exceptionCode = getDbpHeadCountMappingsWb().getQueryResultsForHeadCountMap(dbpHeadCountMappingsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}

