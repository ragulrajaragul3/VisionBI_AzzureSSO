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
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.FinMthBalancesVb;
import com.vision.wb.FinMthBalancesWb;

public class FinMthBalancesController extends MultiActionController {
	
	private FinMthBalancesWb finMthBalancesWb;
	public FinMthBalancesWb getFinMthBalancesWb() {
		return finMthBalancesWb;
	}
	public void setFinMthBalancesWb(FinMthBalancesWb finMthBalancesWb) {
		this.finMthBalancesWb = finMthBalancesWb;
	}

	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinMthBalances");
			ArrayList arrayList = getFinMthBalancesWb().getPageLoadValues();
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
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("FinMthBalancesPop1");
			FinMthBalancesVb finMthBalancesVb=new FinMthBalancesVb();
			ServletRequestDataBinder binder = createBinder(request, finMthBalancesVb);
			binder.bind(request);
			List<FinMthBalancesVb> queryList = getFinMthBalancesWb().getQueryPopupResults(finMthBalancesVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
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
			modelAndView = new ModelAndView("FinMthBalances");
			FinMthBalancesVb finMthBalancesVb =new FinMthBalancesVb();
			ServletRequestDataBinder binder = createBinder(request, finMthBalancesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFinMthBalancesWb().getQueryResults(finMthBalancesVb);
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
	
public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
	ModelAndView modelAndView = null;
	try{
		HttpSession session = request.getSession();
		modelAndView = new ModelAndView("FinMthBalances");
		FinMthBalancesVb finMthBalancesVb =new FinMthBalancesVb();
		ServletRequestDataBinder binder = createBinder(request, finMthBalancesVb);
		binder.bind(request);
	  return modelAndView;
	}catch (Exception e) {
		return modelAndView;
	}
}

}
