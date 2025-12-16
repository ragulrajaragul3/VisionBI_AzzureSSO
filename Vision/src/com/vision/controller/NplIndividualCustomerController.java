package com.vision.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.NplIndividualCustomerVb;
import com.vision.wb.NplIndividualCustomerWb;

public class NplIndividualCustomerController extends MultiActionController{
	private NplIndividualCustomerWb nplIndividualCustomerWb;
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode;
		try{
			HttpSession session = request.getSession();
			NplIndividualCustomerVb  nplIndividualCustomerVb = new NplIndividualCustomerVb();
			modelAndView = new ModelAndView("NplIndividualCustomer");
//			ArrayList arrayList = getNplIndividualCustomerWb().getPageLoadValues();
			exceptionCode = getNplIndividualCustomerWb().getQueryResults(nplIndividualCustomerVb);
			session.setAttribute("pageLoadValues", exceptionCode);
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
	public NplIndividualCustomerWb getNplIndividualCustomerWb() {
		return nplIndividualCustomerWb;
	}
	public void setNplIndividualCustomerWb(
			NplIndividualCustomerWb nplIndividualCustomerWb) {
		this.nplIndividualCustomerWb = nplIndividualCustomerWb;
	}
}
