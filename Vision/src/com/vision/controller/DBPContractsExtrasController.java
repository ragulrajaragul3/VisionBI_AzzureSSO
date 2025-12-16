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
import com.vision.vb.DBPContractsExtrasVb;
import com.vision.wb.DBPContractsExtrasWb;

public class DBPContractsExtrasController extends MultiActionController{
	private DBPContractsExtrasWb dbpContractsExtrasWb;
	
	public DBPContractsExtrasWb getDbpContractsExtrasWb() {
		return dbpContractsExtrasWb;
	}

	public void setDbpContractsExtrasWb(DBPContractsExtrasWb dbpContractsExtrasWb) {
		this.dbpContractsExtrasWb = dbpContractsExtrasWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPContractsExtras");
			ArrayList arrayList = getDbpContractsExtrasWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPContractsExtrasPop1");
			DBPContractsExtrasVb dbpContractsExtrasVb=new DBPContractsExtrasVb();
			ServletRequestDataBinder binder = createBinder(request, dbpContractsExtrasVb);
			binder.bind(request);
			List<DBPContractsExtrasVb> queryList = getDbpContractsExtrasWb().getQueryPopupResults(dbpContractsExtrasVb);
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
			modelAndView = new ModelAndView("DBPContractsExtras");
			DBPContractsExtrasVb dbpContractsVb =new DBPContractsExtrasVb();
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
			modelAndView = new ModelAndView("DBPContractsExtras");
			DBPContractsExtrasVb dbpContractsVb =new DBPContractsExtrasVb();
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
			ExceptionCode exceptionCode = getDbpContractsExtrasWb().getQueryResults(dbpContractsVb);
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
			modelAndView = new ModelAndView("DBPContractsExtrasDetails");
			DBPContractsExtrasVb dbpContractsVb =new DBPContractsExtrasVb();
			ServletRequestDataBinder binder = createBinder(request, dbpContractsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpContractsExtrasWb().getDetailsPageLoadValues(dbpContractsVb);
			ExceptionCode exceptionCode = getDbpContractsExtrasWb().getQueryResultsForContractExtras(dbpContractsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
