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
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.KpiRatingTemplateVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.KpiRatingTemplateWb;

public class KpiRatingTemplateController extends MultiActionController{
	private KpiRatingTemplateWb kpiRatingTemplateWb; 
	public KpiRatingTemplateWb getKpiRatingTemplateWb() {
		return kpiRatingTemplateWb;
	}
	public void setKpiRatingTemplateWb(KpiRatingTemplateWb kpiRatingTemplateWb) {
		this.kpiRatingTemplateWb = kpiRatingTemplateWb;
	}
	List<KpiTemplateDetailsVb> templateDetailsList = new ArrayList<KpiTemplateDetailsVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			templateDetailsList = genrateLiist(request, kpiRatingTemplateVb);
			kpiRatingTemplateVb.setKpiTemplateDetails(templateDetailsList);
			exceptionCode = getKpiRatingTemplateWb().insertRecord(kpiRatingTemplateVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			templateDetailsList = genrateLiist(request, kpiRatingTemplateVb);
			kpiRatingTemplateVb.setKpiTemplateDetails(templateDetailsList);
			exceptionCode = getKpiRatingTemplateWb().modifyRecord(kpiRatingTemplateVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			templateDetailsList = genrateLiist(request, kpiRatingTemplateVb);
			kpiRatingTemplateVb.setKpiTemplateDetails(templateDetailsList);
			exceptionCode = getKpiRatingTemplateWb().deleteRecord(kpiRatingTemplateVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			templateDetailsList = genrateLiist(request, kpiRatingTemplateVb);
			kpiRatingTemplateVb.setKpiTemplateDetails(templateDetailsList);
			ExceptionCode exceptionCode = getKpiRatingTemplateWb().reject(kpiRatingTemplateVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			templateDetailsList = genrateLiist(request, kpiRatingTemplateVb);
			kpiRatingTemplateVb.setKpiTemplateDetails(templateDetailsList);
			ExceptionCode exceptionCode = getKpiRatingTemplateWb().approve(kpiRatingTemplateVb);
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
			modelAndView = new ModelAndView("KpiRatingTemplatePop1");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			List<KpiRatingTemplateVb> queryList = getKpiRatingTemplateWb().getQueryPopupResults(kpiRatingTemplateVb);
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
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				kpiRatingTemplateVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					kpiRatingTemplateVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				kpiRatingTemplateVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getKpiRatingTemplateWb().getQueryResults(kpiRatingTemplateVb);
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
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("KpiRatingTemplate");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			KpiRatingTemplateVb kpiRatingTemplateVb=new KpiRatingTemplateVb();
			ServletRequestDataBinder binder = createBinder(request, kpiRatingTemplateVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getKpiRatingTemplateWb().reviewRecord(kpiRatingTemplateVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			KpiTemplateDetailsVb offsetVb=new KpiTemplateDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, offsetVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getKpiRatingTemplateWb().reviewRecordChild(offsetVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KpiRatingTemplate");
			ArrayList arrayList = getKpiRatingTemplateWb().getPageLoadValues();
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
	public List<KpiTemplateDetailsVb> genrateLiist(HttpServletRequest request, KpiRatingTemplateVb vObjMain){
		List<KpiTemplateDetailsVb> list = new ArrayList<KpiTemplateDetailsVb>();
		KpiTemplateDetailsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KpiTemplateDetailsVb();
			vObject.setTemplateId(vObjMain.getTemplateId());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstRtDetailStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRtDetailStatus"+i)))
					vObject.setRtDetailStatus(Integer.parseInt(request.getParameter("lstRtDetailStatus"+i)));

			if(request.getParameter("txtTemplateId"+i) != null)
					vObject.setTemplateId(request.getParameter("txtTemplateId"+i));
			
			if(request.getParameter("txtSequence"+i) != null)
				vObject.setSequence(request.getParameter("txtSequence"+i));
			
			if(request.getParameter("txtCaption"+i) != null)
				vObject.setCaption(request.getParameter("txtCaption"+i));
			
			if(request.getParameter("txtValue"+i) != null)
				vObject.setValue(request.getParameter("txtValue"+i));
			
			if(vObjMain.getRatingType().equalsIgnoreCase("R")){
				if(request.getParameter("txtRatingFrom"+i) != null)
					vObject.setRatingFrom(request.getParameter("txtRatingFrom"+i));
	
				if(request.getParameter("txtRatingTo"+i) != null)
					vObject.setRatingTo(request.getParameter("txtRatingTo"+i));
			}
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
}
