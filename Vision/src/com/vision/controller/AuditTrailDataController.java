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
import com.vision.vb.AuditTrailDataVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AuditTrailDataWb;

public class AuditTrailDataController extends MultiActionController{
	private AuditTrailDataWb auditTrailDataWb;
	
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("AuditTrail");
			AuditTrailDataVb auditTrailDataVb=new AuditTrailDataVb();
			ServletRequestDataBinder binder = createBinder(request, auditTrailDataVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				auditTrailDataVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					auditTrailDataVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				auditTrailDataVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getAuditTrailDataWb().getQueryResults(auditTrailDataVb);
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
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("AuditTrail");
			AuditTrailDataVb auditTrailDataVb=new AuditTrailDataVb();
			ServletRequestDataBinder binder = createBinder(request, auditTrailDataVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AuditTrailReviewPop");
			AuditTrailDataVb auditTrailDataVb=new AuditTrailDataVb();
			ServletRequestDataBinder binder = createBinder(request, auditTrailDataVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAuditTrailDataWb().getAuditTrailData(auditTrailDataVb);
			modelAndView.addObject("arryReviewList", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AuditTrail");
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
	public AuditTrailDataWb getAuditTrailDataWb() {
		return auditTrailDataWb;
	}
	public void setAuditTrailDataWb(AuditTrailDataWb auditTrailDataWb) {
		this.auditTrailDataWb = auditTrailDataWb;
	}	
	

}
