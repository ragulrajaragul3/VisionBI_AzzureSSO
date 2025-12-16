package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.vb.ReviewResultVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.ForecastDeleteVb;
import com.vision.wb.ForecastDeleteWb;


public class ForecastDeleteController extends MultiActionController {
	private ForecastDeleteWb forecastDeleteWb; 
	
	
	public ForecastDeleteWb getForecastDeleteWb() {
		return forecastDeleteWb;
	}
	public void setForecastDeleteWb(ForecastDeleteWb forecastDeleteWb) {
		this.forecastDeleteWb = forecastDeleteWb;
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ForecastDelete");
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastDeleteWb().deleteRecord(forecastDeleteVb);
			exceptionCode.setActionType("Delete");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(forecastDeleteVb);
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ForecastDelete");
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastDeleteWb().approve(forecastDeleteVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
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
			modelAndView = new ModelAndView("ForecastDeletePop1");
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
			List<ForecastDeleteVb> queryList = getForecastDeleteWb().getQueryPopupResults(forecastDeleteVb);
			arrListLocal.add(getForecastDeleteWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
			arrListLocal.add(queryList);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", arrListLocal);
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
			modelAndView = new ModelAndView("ForecastDelete");
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastDeleteWb().getQueryResults(forecastDeleteVb);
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
			modelAndView = new ModelAndView("ReviewPop");
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getForecastDeleteWb().reviewRecord(forecastDeleteVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
//	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
//		ModelAndView modelAndView = null;
//		List<ForecastDeleteVb> list = null;
//		ArrayList<Object> arrListLocal = new ArrayList<Object>();
//		try{
//			modelAndView = new ModelAndView("ForecastDeletePop1");
//			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
//			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
//			binder.bind(request);
//			ExceptionCode exceptionCode = getForecastDeleteWb().bulkReject(genrateLiist(request), forecastDeleteVb);
//			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
//			if(request.getSession().getAttribute("QueryPopupResult")!=null)
//				request.getSession().setAttribute("QueryPopupResult", ""+length);
//			arrListLocal.add(getForecastDeleteWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));			
//			exceptionCode.setResponse(arrListLocal);
//			modelAndView.addObject("ExceptionCode", exceptionCode);
//		  return modelAndView;
//		}catch (Exception e) {
//			return modelAndView;
//		}
//	}
//	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
//		ModelAndView modelAndView = null;
//		List<ForecastDeleteVb> list = null;
//		ArrayList<Object> arrListLocal = new ArrayList<Object>();
//		try{
//			modelAndView = new ModelAndView("ForecastDeletePop1");
//			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
//			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
//			binder.bind(request);
//			ExceptionCode exceptionCode = getForecastDeleteWb().bulkApprove(genrateLiist(request), forecastDeleteVb);
//			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
//			if(request.getSession().getAttribute("QueryPopupResult")!=null)
//				request.getSession().setAttribute("QueryPopupResult", ""+length);
//			arrListLocal.add(getForecastDeleteWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));			
//			exceptionCode.setResponse(arrListLocal);
//			modelAndView.addObject("ExceptionCode", exceptionCode);
//		  return modelAndView;
//		}catch (Exception e) {
//			return modelAndView;
//		}
//	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ForecastDelete");
			ArrayList arrayList = getForecastDeleteWb().getPageLoadValues();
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ForecastDelete");
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ForecastDeleteVb forecastDeleteVb=new ForecastDeleteVb();
			ServletRequestDataBinder binder = createBinder(request, forecastDeleteVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ForecastDelete");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
