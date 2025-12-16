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

import com.vision.vb.CustomersVb;
import com.vision.wb.CustomersWb;


public class CustomersController extends MultiActionController {
	private CustomersWb customersWb; 
	
	
	public CustomersWb getCustomersWb() {
		return customersWb;
	}
	public void setCustomersWb(CustomersWb customersWb) {
		this.customersWb = customersWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().insertRecord(customersVb);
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
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().modifyRecord(customersVb);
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
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().deleteRecord(customersVb);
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
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().reject(customersVb);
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
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().approve(customersVb);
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
			modelAndView = new ModelAndView("CustomersPop1");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			List<CustomersVb> queryList = getCustomersWb().getQueryPopupResults(customersVb);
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
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().getQueryResults(customersVb);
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
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCustomersWb().reviewRecord(customersVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CustomersVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomersPop1");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().bulkReject(genrateLiist(request), customersVb);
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
		List<CustomersVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomersPop1");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersWb().bulkApprove(genrateLiist(request), customersVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<CustomersVb> genrateLiist(HttpServletRequest request){
		List<CustomersVb> list = new ArrayList<CustomersVb>();
		CustomersVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CustomersVb();
			if(request.getParameter("txtCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtCustomerId"+i));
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
			modelAndView = new ModelAndView("Customers");
			ArrayList arrayList = getCustomersWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("Customers");
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CustomersVb customersVb=new CustomersVb();
			ServletRequestDataBinder binder = createBinder(request, customersVb);
			binder.bind(request);
			modelAndView = new ModelAndView("Customers");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
