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
import com.vision.wb.CustomersDlyCHBWb;
//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;
import com.vision.vb.CustomersDlyVb;
import com.vision.vb.ReviewResultVb;


public class CustomersDlyCHBController extends MultiActionController {
	private CustomersDlyCHBWb customersDlyCHBWb; 
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().insertRecord(customersDlyVb);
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().modifyRecord(customersDlyVb);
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().deleteRecord(customersDlyVb);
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().reject(customersDlyVb);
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().approve(customersDlyVb);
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
			modelAndView = new ModelAndView("CustomersDlyPop1");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			List<CustomersDlyVb> queryList = getCustomersDlyCHBWb().getQueryPopupResults(customersDlyVb);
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().getQueryResults(customersDlyVb);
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
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCustomersDlyCHBWb().reviewRecord(customersDlyVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CustomersDlyVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomersDlyPop1");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().bulkReject(genrateLiist(request), customersDlyVb);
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
		List<CustomersDlyVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomersDlyPop1");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomersDlyCHBWb().bulkApprove(genrateLiist(request), customersDlyVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<CustomersDlyVb> genrateLiist(HttpServletRequest request){
		List<CustomersDlyVb> list = new ArrayList<CustomersDlyVb>();
		CustomersDlyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CustomersDlyVb();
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			ArrayList arrayList = getCustomersDlyCHBWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("CustomersDlyCHB");
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CustomersDlyVb customersDlyVb=new CustomersDlyVb();
			ServletRequestDataBinder binder = createBinder(request, customersDlyVb);
			binder.bind(request);
			modelAndView = new ModelAndView("CustomersDlyCHB");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
	public CustomersDlyCHBWb getCustomersDlyCHBWb() {
		return customersDlyCHBWb;
	}
	public void setCustomersDlyCHBWb(CustomersDlyCHBWb customersDlyCHBWb) {
		this.customersDlyCHBWb = customersDlyCHBWb;
	}
}
