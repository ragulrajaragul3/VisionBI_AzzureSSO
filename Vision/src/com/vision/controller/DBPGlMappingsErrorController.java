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
import com.vision.vb.DBPGlMappingsVb;
import com.vision.wb.DBPGlMappingsErrorWb;

public class DBPGlMappingsErrorController extends MultiActionController{
	private DBPGlMappingsErrorWb dbpGlMappingsErrorWb;

	public DBPGlMappingsErrorWb getDbpGlMappingsErrorWb() {
		return dbpGlMappingsErrorWb;
	}

	public void setDbpGlMappingsErrorWb(DBPGlMappingsErrorWb dbpGlMappingsErrorWb) {
		this.dbpGlMappingsErrorWb = dbpGlMappingsErrorWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPGlMappings");
			ArrayList arrayList = getDbpGlMappingsErrorWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPGlMappingsPop1");
			DBPGlMappingsVb finDlyTransCountVb=new DBPGlMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			List<DBPGlMappingsVb> queryList = getDbpGlMappingsErrorWb().getQueryPopupResults(finDlyTransCountVb);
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
			modelAndView = new ModelAndView("DBPGlMappings");
			DBPGlMappingsVb dbpGlMappingsVb =new DBPGlMappingsVb();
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
			modelAndView = new ModelAndView("DBPGlMappings");
			DBPGlMappingsVb dbpGlMappingsVb =new DBPGlMappingsVb();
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
			ExceptionCode exceptionCode = getDbpGlMappingsErrorWb().getQueryResults(dbpGlMappingsVb);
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
			modelAndView = new ModelAndView("DBPGlMappingDetails");
			DBPGlMappingsVb dbpGlMappingsVb =new DBPGlMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpGlMappingsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpGlMappingsErrorWb().getDetailsPageLoadValues(dbpGlMappingsVb);
			ExceptionCode exceptionCode = getDbpGlMappingsErrorWb().getQueryResultsForGlMappings(dbpGlMappingsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
