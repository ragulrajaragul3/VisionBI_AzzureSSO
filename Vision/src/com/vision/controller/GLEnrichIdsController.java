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
import com.vision.vb.GLEnrichIdsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.GLEnrichIdsWb;


public class GLEnrichIdsController extends MultiActionController {
	private GLEnrichIdsWb glEnrichIdsWb; 
	
	public GLEnrichIdsWb getGlEnrichIdsWb() {
		return glEnrichIdsWb;
	}
	public void setGlEnrichIdsWb(GLEnrichIdsWb glEnrichIdsWb) {
		this.glEnrichIdsWb = glEnrichIdsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().insertRecord(glEnrichIdsWb);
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
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().modifyRecord(glEnrichIdsWb);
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
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().deleteRecord(glEnrichIdsWb);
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
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().reject(glEnrichIdsWb);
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
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().approve(glEnrichIdsWb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("GLEnrichIdsPop1");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			List<GLEnrichIdsVb> queryList = getGlEnrichIdsWb().getQueryPopupResults(glEnrichIdsWb);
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
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().getQueryResults(glEnrichIdsWb);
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
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getGlEnrichIdsWb().reviewRecord(glEnrichIdsWb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<GLEnrichIdsVb> list = null;
		try{
			modelAndView = new ModelAndView("GLEnrichIdsPop1");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().bulkReject(genrateLiist(request), glEnrichIdsWb);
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
		List<GLEnrichIdsVb> list = null;
		try{
			modelAndView = new ModelAndView("GLEnrichIdsPop1");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlEnrichIdsWb().bulkApprove(genrateLiist(request), glEnrichIdsWb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<GLEnrichIdsVb> genrateLiist(HttpServletRequest request){
		List<GLEnrichIdsVb> list = new ArrayList<GLEnrichIdsVb>();
		GLEnrichIdsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new GLEnrichIdsVb();
			if(request.getParameter("txtGlEnrichId"+i) != null)
				vObject.setGlEnrichId(request.getParameter("txtGlEnrichId"+i));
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
			modelAndView = new ModelAndView("GLEnrichIds");
			ArrayList arrayList = getGlEnrichIdsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("GLEnrichIds");
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			GLEnrichIdsVb glEnrichIdsWb=new GLEnrichIdsVb();
			ServletRequestDataBinder binder = createBinder(request, glEnrichIdsWb);
			binder.bind(request);
			modelAndView = new ModelAndView("GLEnrichIds");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
