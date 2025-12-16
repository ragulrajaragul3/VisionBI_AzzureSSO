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
import com.vision.vb.DBPCustomerEnrichMappingsVb;
import com.vision.wb.DBPCustomerEnrichMappingsWb;

public class DBPCustomerEnrichMappingsController extends MultiActionController{
	private DBPCustomerEnrichMappingsWb dbpCustomerEnrichMappingsWb;
	

	public DBPCustomerEnrichMappingsWb getDbpCustomerEnrichMappingsWb() {
		return dbpCustomerEnrichMappingsWb;
	}

	public void setDbpCustomerEnrichMappingsWb(
			DBPCustomerEnrichMappingsWb dbpCustomerEnrichMappingsWb) {
		this.dbpCustomerEnrichMappingsWb = dbpCustomerEnrichMappingsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPCustomerEnrichMappings");
			ArrayList arrayList = getDbpCustomerEnrichMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPCustomerEnrichMappingsPop1");
			DBPCustomerEnrichMappingsVb dbpHeadCountVb=new DBPCustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpHeadCountVb);
			binder.bind(request);
			List<DBPCustomerEnrichMappingsVb> queryList = getDbpCustomerEnrichMappingsWb().getQueryPopupResults(dbpHeadCountVb);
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
			modelAndView = new ModelAndView("DBPCustomerEnrichMappings");
			DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb =new DBPCustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("DBPCustomerEnrichMappings");
			DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb =new DBPCustomerEnrichMappingsVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpCustomerEnrichMappingsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpCustomerEnrichMappingsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpCustomerEnrichMappingsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpCustomerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpCustomerEnrichMappingsWb().getQueryResults(dbpCustomerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("DBPCustomerEnrichMappingsDetails");
			DBPCustomerEnrichMappingsVb dbpCustomerEnrichMappingsVb =new DBPCustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpCustomerEnrichMappingsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpCustomerEnrichMappingsWb().getDetailsPageLoadValues(dbpCustomerEnrichMappingsVb);
			ExceptionCode exceptionCode = getDbpCustomerEnrichMappingsWb().getQueryResultsForCustomerEnrichMap(dbpCustomerEnrichMappingsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}

