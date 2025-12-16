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

import com.vision.vb.KpiVersionsVb;
import com.vision.wb.KpiVersionsWb;


public class KpiVersionsController extends MultiActionController {
	private KpiVersionsWb kpiVersionsWb; 
		
	public KpiVersionsWb getKpiVersionsWb() {
		return kpiVersionsWb;
	}
	public void setKpiVersionsWb(KpiVersionsWb kpiVersionsWb) {
		this.kpiVersionsWb = kpiVersionsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().insertRecord(kpiVersionsVb);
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
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().modifyRecord(kpiVersionsVb);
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
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().deleteRecord(kpiVersionsVb);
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
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().reject(kpiVersionsVb);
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
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().approve(kpiVersionsVb);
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
			modelAndView = new ModelAndView("KpiVersionsPop1");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			List<KpiVersionsVb> queryList = getKpiVersionsWb().getQueryPopupResults(kpiVersionsVb);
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
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().getQueryResults(kpiVersionsVb);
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
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getKpiVersionsWb().reviewRecord(kpiVersionsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<KpiVersionsVb> list = null;
		try{
			modelAndView = new ModelAndView("KpiVersionsPop1");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().bulkReject(genrateLiist(request), kpiVersionsVb);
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
		List<KpiVersionsVb> list = null;
		try{
			modelAndView = new ModelAndView("KpiVersionsPop1");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getKpiVersionsWb().bulkApprove(genrateLiist(request), kpiVersionsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<KpiVersionsVb> genrateLiist(HttpServletRequest request){
		List<KpiVersionsVb> list = new ArrayList<KpiVersionsVb>();
		KpiVersionsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new KpiVersionsVb();
			if(request.getParameter("txtVersionId"+i) != null)
				vObject.setVersionId(request.getParameter("txtVersionId"+i));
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
			modelAndView = new ModelAndView("KpiVersions");
			ArrayList arrayList = getKpiVersionsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("KpiVersions");
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			KpiVersionsVb kpiVersionsVb=new KpiVersionsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiVersionsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("KpiVersions");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
