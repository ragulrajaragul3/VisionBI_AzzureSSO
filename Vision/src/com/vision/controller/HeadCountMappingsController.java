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
import com.vision.vb.AccountBucketsVb;
import com.vision.vb.ReviewResultVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.HeadCountMappingsVb;
import com.vision.wb.HeadCountMappingsWb;


public class HeadCountMappingsController extends MultiActionController {
	private HeadCountMappingsWb headCountMappingsWb; 
	
	public HeadCountMappingsWb getHeadCountMappingsWb() {
		return headCountMappingsWb;
	}
	public void setHeadCountMappingsWb(HeadCountMappingsWb headCountMappingsWb) {
		this.headCountMappingsWb = headCountMappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().insertRecord(headCountMappingsVb);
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
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().modifyRecord(headCountMappingsVb);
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
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().deleteRecord(headCountMappingsVb);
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
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().reject(headCountMappingsVb);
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
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().approve(headCountMappingsVb);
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
			modelAndView = new ModelAndView("HeadCountMappingsPop1");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",headCountMappingsVb);
			List<HeadCountMappingsVb> queryList = getHeadCountMappingsWb().getQueryPopupResults(headCountMappingsVb);
			arrListLocal.add(getHeadCountMappingsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(37));
			arrListLocal.add(getHeadCountMappingsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(38));
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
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
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().getQueryResults(headCountMappingsVb);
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
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getHeadCountMappingsWb().reviewRecord(headCountMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<HeadCountMappingsVb> list = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("HeadCountMappingsPop1");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().bulkReject(genrateLiist(request), headCountMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			arrListLocal.add(getHeadCountMappingsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(37));
			arrListLocal.add(getHeadCountMappingsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(38));			
			exceptionCode.setResponse(arrListLocal);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<HeadCountMappingsVb> list = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("HeadCountMappingsPop1");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountMappingsWb().bulkApprove(genrateLiist(request), headCountMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			arrListLocal.add(getHeadCountMappingsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(37));
			arrListLocal.add(getHeadCountMappingsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(38));
			exceptionCode.setResponse(arrListLocal);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<HeadCountMappingsVb> genrateLiist(HttpServletRequest request){
		List<HeadCountMappingsVb> list = new ArrayList<HeadCountMappingsVb>();
		HeadCountMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new HeadCountMappingsVb();
			
			if(request.getParameter("lstHeadcountType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstHeadcountType"+i)))
					vObject.setHeadcountType(Integer.parseInt(request.getParameter("lstHeadcountType"+i)));
			
			if(request.getParameter("lstJobGroup"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstJobGroup"+i)))
					vObject.setJobGroup(Integer.parseInt(request.getParameter("lstJobGroup"+i)));
			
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
			modelAndView = new ModelAndView("HeadCountMappings");
			ArrayList arrayList = getHeadCountMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("HeadCountMappings");
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			HeadCountMappingsVb headCountMappingsVb=new HeadCountMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, headCountMappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("HeadCountMappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
