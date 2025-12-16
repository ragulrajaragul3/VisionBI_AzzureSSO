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
import com.vision.vb.CreditCardChargesConfigVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.CreditCardChargesConfigWb;

public class CreditCardChargesConfigController extends MultiActionController {
	
	private CreditCardChargesConfigWb creditCardChargesConfigWb;

	public CreditCardChargesConfigWb getCreditCardChargesConfigWb() {
		return creditCardChargesConfigWb;
	}

	public void setCreditCardChargesConfigWb(
			CreditCardChargesConfigWb creditCardChargesConfigWb) {
		this.creditCardChargesConfigWb = creditCardChargesConfigWb;
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().insertRecord(creditCardChargesConfigVb);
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().modifyRecord(creditCardChargesConfigVb);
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().deleteRecord(creditCardChargesConfigVb);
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().reject(creditCardChargesConfigVb);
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().approve(creditCardChargesConfigVb);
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
			modelAndView = new ModelAndView("CreditCardChargesConfigPop1");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			List<CreditCardChargesConfigVb> queryList = getCreditCardChargesConfigWb().getQueryPopupResults(creditCardChargesConfigVb);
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().getQueryResults(creditCardChargesConfigVb);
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
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCreditCardChargesConfigWb().reviewRecord(creditCardChargesConfigVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CreditCardChargesConfigVb> list = null;
		try{
			modelAndView = new ModelAndView("CreditCardChargesConfigPop1");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().bulkReject(genrateLiist(request), creditCardChargesConfigVb);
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
		List<CreditCardChargesConfigVb> list = null;
		try{
			modelAndView = new ModelAndView("CreditCardChargesConfigPop1");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditCardChargesConfigWb().bulkApprove(genrateLiist(request), creditCardChargesConfigVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<CreditCardChargesConfigVb> genrateLiist(HttpServletRequest request){
		List<CreditCardChargesConfigVb> list = new ArrayList<CreditCardChargesConfigVb>();
		CreditCardChargesConfigVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CreditCardChargesConfigVb();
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			ArrayList arrayList = getCreditCardChargesConfigWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("CreditCardChargesConfig");
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CreditCardChargesConfigVb creditCardChargesConfigVb=new CreditCardChargesConfigVb();
			ServletRequestDataBinder binder = createBinder(request, creditCardChargesConfigVb);
			binder.bind(request);
			modelAndView = new ModelAndView("CreditCardChargesConfig");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}

}
