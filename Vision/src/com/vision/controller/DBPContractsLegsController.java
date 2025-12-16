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
import com.vision.vb.DBPContractsLegsVb;
import com.vision.wb.DBPContractsLegsWb;

public class DBPContractsLegsController extends MultiActionController{
	private DBPContractsLegsWb dbpContractsLegsWb;
	
	public DBPContractsLegsWb getDbpContractsLegsWb() {
		return dbpContractsLegsWb;
	}

	public void setDbpContractsLegsWb(DBPContractsLegsWb dbpContractsLegsWb) {
		this.dbpContractsLegsWb = dbpContractsLegsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DBPContractsLegs");
			ArrayList arrayList = getDbpContractsLegsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DBPContractsLegsPop1");
			DBPContractsLegsVb finDlyTransCountVb=new DBPContractsLegsVb();
			ServletRequestDataBinder binder = createBinder(request, finDlyTransCountVb);
			binder.bind(request);
			List<DBPContractsLegsVb> queryList = getDbpContractsLegsWb().getQueryPopupResults(finDlyTransCountVb);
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
			modelAndView = new ModelAndView("DBPContractsLegs");
			DBPContractsLegsVb dbpContractsLegsVb =new DBPContractsLegsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpContractsLegsVb);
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
			modelAndView = new ModelAndView("DBPContractsLegs");
			DBPContractsLegsVb dbpContractsLegsVb =new DBPContractsLegsVb();
			if(request.getParameter("MainPageInternalStatus")!=null)
				dbpContractsLegsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					dbpContractsLegsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				dbpContractsLegsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ServletRequestDataBinder binder = createBinder(request, dbpContractsLegsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDbpContractsLegsWb().getQueryResults(dbpContractsLegsVb);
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
			modelAndView = new ModelAndView("DBPContractsLegsDetails");
			DBPContractsLegsVb dbpContractsLegsVb =new DBPContractsLegsVb();
			ServletRequestDataBinder binder = createBinder(request, dbpContractsLegsVb);
			binder.bind(request);
			ArrayList arrayList = getDbpContractsLegsWb().getDetailsPageLoadValues(dbpContractsLegsVb);
			ExceptionCode exceptionCode = getDbpContractsLegsWb().getQueryResultsForContractLegs(dbpContractsLegsVb);
			exceptionCode.setRequest(arrayList);
			session.setAttribute("DetailsExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
