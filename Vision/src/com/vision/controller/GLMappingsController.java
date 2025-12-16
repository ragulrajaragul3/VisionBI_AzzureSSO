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

import com.vision.vb.GLMappingsVb;
import com.vision.wb.GLMappingsWb;


public class GLMappingsController extends MultiActionController {
	private GLMappingsWb glMappingsWb; 
	
	
	public GLMappingsWb getGlMappingsWb() {
		return glMappingsWb;
	}
	public void setGlMappingsWb(GLMappingsWb glMappingsWb) {
		this.glMappingsWb = glMappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().insertRecord(glMappingsVb);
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
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().modifyRecord(glMappingsVb);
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
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().deleteRecord(glMappingsVb);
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
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().reject(glMappingsVb);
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
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().approve(glMappingsVb);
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
			modelAndView = new ModelAndView("GLMappingsPop1");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			List<GLMappingsVb> queryList = getGlMappingsWb().getQueryPopupResults(glMappingsVb);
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
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().getQueryResults(glMappingsVb);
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
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getGlMappingsWb().reviewRecord(glMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<GLMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("GLMappingsPop1");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().bulkReject(genrateLiist(request), glMappingsVb);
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
		List<GLMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("GLMappingsPop1");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getGlMappingsWb().bulkApprove(genrateLiist(request), glMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<GLMappingsVb> genrateLiist(HttpServletRequest request){
		List<GLMappingsVb> list = new ArrayList<GLMappingsVb>();
		GLMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new GLMappingsVb();
			if(request.getParameter("txtBsGl"+i) != null)
				vObject.setBsGl(request.getParameter("txtBsGl"+i));
			if(request.getParameter("txtPlGl"+i) != null)
				vObject.setPlGl(request.getParameter("txtPlGl"+i));
			if(request.getParameter("txtGLEnrichId"+i) != null)
				vObject.setGlEnrichId(request.getParameter("txtGLEnrichId"+i));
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
			modelAndView = new ModelAndView("GLMappings");
			ArrayList arrayList = getGlMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("GLMappings");
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			GLMappingsVb glMappingsVb=new GLMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, glMappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("GLMappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
