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

import com.vision.vb.VisionVariablesVb;
import com.vision.wb.VisionVariablesWb;


public class VisionVariablesController extends MultiActionController {
	private VisionVariablesWb visionVariablesWb; 
	public VisionVariablesWb getVisionVariablesWb() {
		return visionVariablesWb;
	}
	public void setVisionVariablesWb(VisionVariablesWb visionVariablesWb) {
		this.visionVariablesWb = visionVariablesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().insertRecord(visionVariablesVb);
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
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().modifyRecord(visionVariablesVb);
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
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().deleteRecord(visionVariablesVb);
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
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().reject(visionVariablesVb);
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
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().approve(visionVariablesVb);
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
			modelAndView = new ModelAndView("VisionVariablesPop1");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			List<VisionVariablesVb> queryList = getVisionVariablesWb().getQueryPopupResults(visionVariablesVb);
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
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().getQueryResults(visionVariablesVb);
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
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getVisionVariablesWb().reviewRecord(visionVariablesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionVariablesVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionVariablesPop1");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().bulkReject(genrateLiist(request), visionVariablesVb);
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
		List<VisionVariablesVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionVariablesPop1");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionVariablesWb().bulkApprove(genrateLiist(request), visionVariablesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<VisionVariablesVb> genrateLiist(HttpServletRequest request){
		List<VisionVariablesVb> list = new ArrayList<VisionVariablesVb>();
		VisionVariablesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new VisionVariablesVb();
			if(request.getParameter("txtVariable"+i) != null)
				vObject.setVariable(request.getParameter("txtVariable"+i));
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
			modelAndView = new ModelAndView("VisionVariables");
			ArrayList arrayList = getVisionVariablesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("VisionVariables");
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			VisionVariablesVb visionVariablesVb=new VisionVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionVariablesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("VisionVariables");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
