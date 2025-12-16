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
import com.vision.wb.ReportSuiteWb;
//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.ReviewResultVb;


public class ReportSuiteController extends MultiActionController {
	private ReportSuiteWb reportSuiteWb; 
	
	public ReportSuiteWb getReportSuiteWb() {
		return reportSuiteWb;
	}
	public void setReportSuiteWb(ReportSuiteWb reportSuiteWb) {
		this.reportSuiteWb = reportSuiteWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getCountryFlag())){
				reportsWriterVb.setCountryFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getLeBookFlag())){
				reportsWriterVb.setLeBookFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getLegalVehiclesFlag())){
				reportsWriterVb.setLegalVehiclesFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getRegionProvinceFlag())){
				reportsWriterVb.setRegionProvinceFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getProductSuperGroupFlag())){
				reportsWriterVb.setProductSuperGroupFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getOucAttributeFlag())){
				reportsWriterVb.setOucAttributeFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getSbuCodeFlag())){
				reportsWriterVb.setSbuCodeFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getProductAttributeFlag())){
				reportsWriterVb.setProductAttributeFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getAccountOfficerFlag())){
				reportsWriterVb.setAccountOfficerFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getSupressZeroFlag())){
				reportsWriterVb.setSupressZeroFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getBusinessGroupFlag())){
				reportsWriterVb.setBusinessGroupFlag("N");
			}
			ExceptionCode exceptionCode = getReportSuiteWb().insertRecord(reportsWriterVb);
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getCountryFlag())){
				reportsWriterVb.setCountryFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getLeBookFlag())){
				reportsWriterVb.setLeBookFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getLegalVehiclesFlag())){
				reportsWriterVb.setLegalVehiclesFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getRegionProvinceFlag())){
				reportsWriterVb.setRegionProvinceFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getProductSuperGroupFlag())){
				reportsWriterVb.setProductSuperGroupFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getOucAttributeFlag())){
				reportsWriterVb.setOucAttributeFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getSbuCodeFlag())){
				reportsWriterVb.setSbuCodeFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getProductAttributeFlag())){
				reportsWriterVb.setProductAttributeFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getAccountOfficerFlag())){
				reportsWriterVb.setAccountOfficerFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getSupressZeroFlag())){
				reportsWriterVb.setSupressZeroFlag("N");
			}
			if(!"Y".equalsIgnoreCase(reportsWriterVb.getBusinessGroupFlag())){
				reportsWriterVb.setBusinessGroupFlag("N");
			}
			ExceptionCode exceptionCode = getReportSuiteWb().modifyRecord(reportsWriterVb);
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportSuiteWb().deleteRecord(reportsWriterVb);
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportSuiteWb().reject(reportsWriterVb);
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportSuiteWb().approve(reportsWriterVb);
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
			modelAndView = new ModelAndView("ReportSuitePop1");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<ReportsWriterVb> queryList = getReportSuiteWb().getQueryPopupResults(reportsWriterVb);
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportSuiteWb().getQueryResults(reportsWriterVb);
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
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getReportSuiteWb().reviewRecord(reportsWriterVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ReportsWriterVb> list = null;
		try{
			modelAndView = new ModelAndView("ReportSuitePop1");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportSuiteWb().bulkReject(genrateLiist(request), reportsWriterVb);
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
		List<ReportsWriterVb> list = null;
		try{
			modelAndView = new ModelAndView("ReportSuitePop1");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getReportSuiteWb().bulkApprove(genrateLiist(request), reportsWriterVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ReportsWriterVb> genrateLiist(HttpServletRequest request){
		List<ReportsWriterVb> list = new ArrayList<ReportsWriterVb>();
		ReportsWriterVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ReportsWriterVb();
			if(request.getParameter("txtReportId"+i) != null)
				vObject.setReportId(request.getParameter("txtReportId"+i));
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ArrayList arrayList = getReportSuiteWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ReportSuiteConfig");
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ReportsWriterVb reportsWriterVb=new ReportsWriterVb();
			ServletRequestDataBinder binder = createBinder(request, reportsWriterVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ReportSuiteConfig");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
