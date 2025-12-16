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
import com.vision.vb.LoansProductChargesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.LoansProductChargesWb;

public class LoansProductChargesController  extends MultiActionController {
	private LoansProductChargesWb loansProductChargesWb;
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().insertRecord(depositProductVb);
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
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().modifyRecord(depositProductVb);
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
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().deleteRecord(depositProductVb);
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
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().reject(depositProductVb);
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
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().approve(depositProductVb);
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
			modelAndView = new ModelAndView("LoansProductChargesPop1");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			List<LoansProductChargesVb> queryList = getLoansProductChargesWb().getQueryPopupResults(depositProductVb);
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
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().getQueryResults(depositProductVb);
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
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLoansProductChargesWb().reviewRecord(depositProductVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<LoansProductChargesVb> list = null;
		try{
			modelAndView = new ModelAndView("LoansProductChargesPop1");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().bulkReject(genrateLiist(request), depositProductVb);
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
		List<LoansProductChargesVb> list = null;
		try{
			modelAndView = new ModelAndView("LoansProductChargesPop1");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLoansProductChargesWb().bulkApprove(genrateLiist(request), depositProductVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<LoansProductChargesVb> genrateLiist(HttpServletRequest request){
		List<LoansProductChargesVb> list = new ArrayList<LoansProductChargesVb>();
		LoansProductChargesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new LoansProductChargesVb();
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtProductCode"+i) != null)
				vObject.setProductCode(request.getParameter("txtProductCode"+i));
			if(request.getParameter("txtCurrency"+i) != null)
				vObject.setCurrency(request.getParameter("txtCurrency"+i));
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
			modelAndView = new ModelAndView("LoansProductCharges");
			ArrayList arrayList = getLoansProductChargesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("LoansProductCharges");
			LoansProductChargesVb depositProductVb=new LoansProductChargesVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public LoansProductChargesWb getLoansProductChargesWb() {
		return loansProductChargesWb;
	}

	public void setLoansProductChargesWb(LoansProductChargesWb loansProductChargesWb) {
		this.loansProductChargesWb = loansProductChargesWb;
	}
}
