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
import com.vision.vb.VisionTablesVb;
import com.vision.wb.VisionTablesWb;


public class VisionTablsController extends MultiActionController {
	private VisionTablesWb visionTablesWb; 
	public VisionTablesWb getVisionTablesWb() {
		return visionTablesWb;
	}
	public void setVisionTablesWb(VisionTablesWb visionTablesWb) {
		this.visionTablesWb = visionTablesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().insertRecord(visionTablesVb);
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
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().modifyRecord(visionTablesVb);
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
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().deleteRecord(visionTablesVb);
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
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().reject(visionTablesVb);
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
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().approve(visionTablesVb);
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
			modelAndView = new ModelAndView("VisionTablesPop1");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			List<VisionTablesVb> queryList = getVisionTablesWb().getQueryPopupResults(visionTablesVb);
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
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().getQueryResults(visionTablesVb);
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
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getVisionTablesWb().reviewRecord(visionTablesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionTablesVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionTablesPop1");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().bulkReject(genrateLiist(request), visionTablesVb);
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
		List<VisionTablesVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionTablesPop1");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionTablesWb().bulkApprove(genrateLiist(request), visionTablesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<VisionTablesVb> genrateLiist(HttpServletRequest request){
		List<VisionTablesVb> list = new ArrayList<VisionTablesVb>();
		VisionTablesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new VisionTablesVb();
			if(request.getParameter("txtTableName"+i) != null)
				vObject.setTableName(request.getParameter("txtTableName"+i));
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
			modelAndView = new ModelAndView("VisionTables");
			ArrayList arrayList = getVisionTablesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("VisionTables");
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			VisionTablesVb visionTablesVb=new VisionTablesVb();
			ServletRequestDataBinder binder = createBinder(request, visionTablesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("VisionTables");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
