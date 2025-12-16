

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
import com.vision.vb.CustomerIdRemappingsVb;
import com.vision.vb.ReviewResultVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.CustomerIdRemappingsVb;
import com.vision.wb.CustomerIdRemappingsWb;


public class CustomerIdRemappingsController extends MultiActionController {
	private CustomerIdRemappingsWb customerIdRemappingsWb; 
	public CustomerIdRemappingsWb getCustomerIdRemappingsWb() {
		return customerIdRemappingsWb;
	}
	public void setCustomerIdRemappingsWb(CustomerIdRemappingsWb customerIdRemappingsWb) {
		this.customerIdRemappingsWb = customerIdRemappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().insertRecord(customerIdRemappingsVb);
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().modifyRecord(customerIdRemappingsVb);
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().deleteRecord(customerIdRemappingsVb);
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().reject(customerIdRemappingsVb);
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().approve(customerIdRemappingsVb);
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
			modelAndView = new ModelAndView("CustomerIdRemappingsPop1");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			List<CustomerIdRemappingsVb> queryList = getCustomerIdRemappingsWb().getQueryPopupResults(customerIdRemappingsVb);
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().getQueryResults(customerIdRemappingsVb);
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
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCustomerIdRemappingsWb().reviewRecord(customerIdRemappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CustomerIdRemappingsVb> list = null;
		
		try{
			modelAndView = new ModelAndView("CustomerIdRemappingsPop1");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().bulkReject(genrateLiist(request), customerIdRemappingsVb);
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
		List<CustomerIdRemappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomerIdRemappingsPop1");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerIdRemappingsWb().bulkApprove(genrateLiist(request), customerIdRemappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
	public List<CustomerIdRemappingsVb> genrateLiist(HttpServletRequest request){
		List<CustomerIdRemappingsVb> list = new ArrayList<CustomerIdRemappingsVb>();
		CustomerIdRemappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CustomerIdRemappingsVb();
			if(request.getParameter("txtCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtCustomerId"+i));
			if(request.getParameter("txtCidRemapSequence"+i) != null)
				vObject.setCidRemapSequence(request.getParameter("txtCidRemapSequence"+i));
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			ArrayList arrayList = getCustomerIdRemappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("CustomerIdRemappings");
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CustomerIdRemappingsVb customerIdRemappingsVb=new CustomerIdRemappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerIdRemappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("CustomerIdRemappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
