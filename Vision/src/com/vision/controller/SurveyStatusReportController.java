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
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.SurveyDefinitionsVb;
import com.vision.vb.SurveyStatusReportVb;
import com.vision.wb.MagnifierWb;
import com.vision.wb.SurveyStatusReportWb;

public class SurveyStatusReportController  extends MultiActionController {
	
	private SurveyStatusReportWb surveyStatusReportWb; 
	
	public SurveyStatusReportWb getSurveyStatusReportWb() {
		return surveyStatusReportWb;
	}
	public void setSurveyStatusReportWb(SurveyStatusReportWb surveyStatusReportWb) {
		this.surveyStatusReportWb = surveyStatusReportWb;
	}
	MagnifierWb magnifierWb;
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}
 
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SurveyStatusReport");
			ArrayList arrayList = getSurveyStatusReportWb().getPageLoadValues();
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
	
/*	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SurveyStatusReportPop1");
			SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, surveyStatusReportVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSurveyStatusReportWb().getQueryResults(surveyStatusReportVb);
			exceptionCode.setActionType("Clear");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}*/
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SurveyStatusReportPop1");
			SurveyStatusReportVb surveyStatusReportVb=new SurveyStatusReportVb();
			ServletRequestDataBinder binder = createBinder(request, surveyStatusReportVb);
			binder.bind(request);
			List<SurveyStatusReportVb> queryList = getSurveyStatusReportWb().getQueryPopupResults(surveyStatusReportVb);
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
			modelAndView = new ModelAndView("SurveyStatusReport");
			SurveyStatusReportVb surveyStatusReportVb=new SurveyStatusReportVb();
			ServletRequestDataBinder binder = createBinder(request, surveyStatusReportVb);
			binder.bind(request);
			surveyStatusReportVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getSurveyStatusReportWb().getQueryResults(surveyStatusReportVb);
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
			modelAndView = new ModelAndView("SurveyStatusReport");
			SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, surveyStatusReportVb);
			if(session.getAttribute("pageLoadValues")!=null){
				List<Object> list =  (ArrayList<Object>)session.getAttribute("pageLoadValues");
				list.remove(1);
				list.add(new SurveyStatusReportVb());
			}
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView ResultForRating(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("RatingDetailsPop1");
			SurveyStatusReportVb surveyStatusReportVb = new SurveyStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, surveyStatusReportVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSurveyStatusReportWb().getQueryResultForRating(surveyStatusReportVb);
			ArrayList<SurveyStatusReportVb> collTemp = (ArrayList)exceptionCode.getResponse();
			int category = -1;
			ArrayList tempArrayC = new ArrayList();
			if(collTemp != null && collTemp.size() > 0){
				for(SurveyStatusReportVb surveyStatuReportVb:collTemp){
					if(category != surveyStatuReportVb.getCategory()){
						SurveyStatusReportVb vObje = new SurveyStatusReportVb();
						vObje.setNewRecord(true);
						vObje.setCategory(category);
						vObje.setCategoryDesc(surveyStatuReportVb.getCategoryDesc());
						tempArrayC.add(vObje);
						surveyStatuReportVb.setCategoryDesc("");
						tempArrayC.add(surveyStatuReportVb);
						category = surveyStatuReportVb.getCategory();
					}else{
						category = surveyStatuReportVb.getCategory();
						surveyStatuReportVb.setCategoryDesc("");
						tempArrayC.add(surveyStatuReportVb);
					}
				}
				SurveyStatusReportVb tempVb = new SurveyStatusReportVb();
				tempArrayC.add(tempVb);
				exceptionCode.setResponse(tempArrayC);
			}
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("queryPopupList", exceptionCode);
		return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	

}
