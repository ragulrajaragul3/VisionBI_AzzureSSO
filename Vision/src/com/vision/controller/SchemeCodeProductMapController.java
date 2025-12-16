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

import com.vision.vb.SchemeCodeProductMapVb;
import com.vision.wb.SchemeCodeProductMapWb;


public class SchemeCodeProductMapController extends MultiActionController {
	private SchemeCodeProductMapWb schemeCodeProductMapWb; 
	public SchemeCodeProductMapWb getSchemeCodeProductMapWb() {
		return schemeCodeProductMapWb;
	}
	public void setSchemeCodeProductMapWb(SchemeCodeProductMapWb schemeCodeProductMapWb) {
		this.schemeCodeProductMapWb = schemeCodeProductMapWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().insertRecord(schemeCodeProductMapVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().modifyRecord(schemeCodeProductMapVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().deleteRecord(schemeCodeProductMapVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().reject(schemeCodeProductMapVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().approve(schemeCodeProductMapVb);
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
			modelAndView = new ModelAndView("SchemeCodeProductMapPop1");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			List<SchemeCodeProductMapVb> queryList = getSchemeCodeProductMapWb().getQueryPopupResults(schemeCodeProductMapVb);
			int length = queryList.size();
			arrListLocal.add(getSchemeCodeProductMapWb().getAlphaSubTabDao().findAlphaSubTabsByAlphaSubTabs(171,"NA"));
			arrListLocal.add(queryList);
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
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().getQueryResults(schemeCodeProductMapVb);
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
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getSchemeCodeProductMapWb().reviewRecord(schemeCodeProductMapVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<SchemeCodeProductMapVb> list = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMapPop1");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().bulkReject(genrateLiist(request), schemeCodeProductMapVb);
			exceptionCode.setResponse(getSchemeCodeProductMapWb().getAlphaSubTabDao().findAlphaSubTabsByAlphaSubTabs(171,"NA"));
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<SchemeCodeProductMapVb> list = null;
		try{
			modelAndView = new ModelAndView("SchemeCodeProductMapPop1");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSchemeCodeProductMapWb().bulkApprove(genrateLiist(request), schemeCodeProductMapVb);
			exceptionCode.setResponse(getSchemeCodeProductMapWb().getAlphaSubTabDao().findAlphaSubTabsByAlphaSubTabs(171,"NA"));
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<SchemeCodeProductMapVb> genrateLiist(HttpServletRequest request){
		List<SchemeCodeProductMapVb> list = new ArrayList<SchemeCodeProductMapVb>();
		SchemeCodeProductMapVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new SchemeCodeProductMapVb();
			if(request.getParameter("lstSchemeCode"+i) != null)
				vObject.setSchemeCode(request.getParameter("lstSchemeCode"+i));
				if(request.getParameter("txtCountry"+i) != null)
					vObject.setCountry(request.getParameter("txtCountry"+i));
				if(request.getParameter("txtLeBook"+i) != null)
					vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			ArrayList arrayList = getSchemeCodeProductMapWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("SchemeCodeProductMap");
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			SchemeCodeProductMapVb schemeCodeProductMapVb=new SchemeCodeProductMapVb();
			ServletRequestDataBinder binder = createBinder(request, schemeCodeProductMapVb);
			binder.bind(request);
			modelAndView = new ModelAndView("SchemeCodeProductMap");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
