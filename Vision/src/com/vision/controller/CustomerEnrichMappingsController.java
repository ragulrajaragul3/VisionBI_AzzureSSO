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
import com.vision.vb.CustomerEnrichMappingsVb;
import com.vision.wb.CustomerEnrichMappingsWb;


public class CustomerEnrichMappingsController extends MultiActionController {
	private CustomerEnrichMappingsWb customerEnrichMappingsWb; 
	public CustomerEnrichMappingsWb getCustomerEnrichMappingsWb() {
		return customerEnrichMappingsWb;
	}
	public void setCustomerEnrichMappingsWb(
			CustomerEnrichMappingsWb customerEnrichMappingsWb) {
		this.customerEnrichMappingsWb = customerEnrichMappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().insertRecord(customerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().modifyRecord(customerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().deleteRecord(customerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().reject(customerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().approve(customerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("CustomerEnrichMappingsPop1");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			List<CustomerEnrichMappingsVb> queryList = getCustomerEnrichMappingsWb().getQueryPopupResults(customerEnrichMappingsVb);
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().getQueryResults(customerEnrichMappingsVb);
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
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCustomerEnrichMappingsWb().reviewRecord(customerEnrichMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CustomerEnrichMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomerEnrichMappingsPop1");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().bulkReject(genrateLiist(request), customerEnrichMappingsVb);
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
		List<CustomerEnrichMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("CustomerEnrichMappingsPop1");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCustomerEnrichMappingsWb().bulkApprove(genrateLiist(request), customerEnrichMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<CustomerEnrichMappingsVb> genrateLiist(HttpServletRequest request){
		List<CustomerEnrichMappingsVb> list = new ArrayList<CustomerEnrichMappingsVb>();
		CustomerEnrichMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CustomerEnrichMappingsVb();
			if(request.getParameter("lstSourceId"+i) != null)
				vObject.setSourceId(request.getParameter("lstSourceId"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtDealType"+i) != null)
				vObject.setDealType(request.getParameter("txtDealType"+i));
			if(request.getParameter("txtBsGl"+i) != null)
				vObject.setBsGl(request.getParameter("txtBsGl"+i));
			if(request.getParameter("txtPlGl"+i) != null)
				vObject.setPlGl(request.getParameter("txtPlGl"+i));
			if(request.getParameter("txtGlEnrichId"+i) != null)
				vObject.setGlEnrichId(request.getParameter("txtGlEnrichId"+i));
			if(request.getParameter("txtDealSubType"+i) != null)
				vObject.setDealSubType(request.getParameter("txtDealSubType"+i));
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			ArrayList arrayList = getCustomerEnrichMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("CustomerEnrichMappings");
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CustomerEnrichMappingsVb customerEnrichMappingsVb=new CustomerEnrichMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, customerEnrichMappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("CustomerEnrichMappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
