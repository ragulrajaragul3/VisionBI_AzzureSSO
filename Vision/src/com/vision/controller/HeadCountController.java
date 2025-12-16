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
import com.vision.wb.HeadCountWb;
import com.vision.vb.HeadCountVb;
import com.vision.vb.ReviewResultVb;


public class HeadCountController extends MultiActionController {
	private HeadCountWb headCountWb; 
	
	
	public HeadCountWb getHeadCountWb() {
		return headCountWb;
	}
	public void setHeadCountWb(HeadCountWb headCountWb) {
		this.headCountWb = headCountWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().insertRecord(headCountVb);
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
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().modifyRecord(headCountVb);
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
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().deleteRecord(headCountVb);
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
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().reject(headCountVb);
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
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().approve(headCountVb);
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
			modelAndView = new ModelAndView("HeadCountPop1");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",headCountVb);
			List<HeadCountVb> queryList = getHeadCountWb().getQueryPopupResults(headCountVb);
			arrListLocal.add(getHeadCountWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(37));
			arrListLocal.add(getHeadCountWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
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
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().getQueryResults(headCountVb);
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
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getHeadCountWb().reviewRecord(headCountVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<HeadCountVb> list = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("HeadCountPop1");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().bulkReject(genrateLiist(request), headCountVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			arrListLocal.add(getHeadCountWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(37));
			arrListLocal.add(getHeadCountWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));			
			exceptionCode.setResponse(arrListLocal);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<HeadCountVb> list = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("HeadCountPop1");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getHeadCountWb().bulkApprove(genrateLiist(request), headCountVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			arrListLocal.add(getHeadCountWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(37));
			arrListLocal.add(getHeadCountWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
			exceptionCode.setResponse(arrListLocal);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<HeadCountVb> genrateLiist(HttpServletRequest request){
		List<HeadCountVb> list = new ArrayList<HeadCountVb>();
		HeadCountVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new HeadCountVb();
			
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtSequenceHc"+i) != null)
				vObject.setSequenceHc(request.getParameter("txtSequenceHc"+i));
			if(request.getParameter("lstDataSource"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstDataSource"+i)))
					vObject.setDataSource(request.getParameter("lstDataSource"+i));
			if(request.getParameter("txtYear"+i) != null)
				vObject.setYear(request.getParameter("txtYear"+i));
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
			modelAndView = new ModelAndView("HeadCount");
			ArrayList arrayList = getHeadCountWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("HeadCount");
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			HeadCountVb headCountVb=new HeadCountVb();
			ServletRequestDataBinder binder = createBinder(request, headCountVb);
			binder.bind(request);
			modelAndView = new ModelAndView("HeadCount");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
