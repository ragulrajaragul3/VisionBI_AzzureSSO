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
import com.vision.vb.CreditProductVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.CreditProductWb;

public class CreditProductController extends MultiActionController {
	
	private CreditProductWb creditProductWb;

	public CreditProductWb getCreditProductWb() {
		return creditProductWb;
	}

	public void setCreditProductWb(CreditProductWb creditProductWb) {
		this.creditProductWb = creditProductWb;
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().insertRecord(creditProductVb);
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
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().modifyRecord(creditProductVb);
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
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().deleteRecord(creditProductVb);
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
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().reject(creditProductVb);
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
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().approve(creditProductVb);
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
			modelAndView = new ModelAndView("CreditProductPop1");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			List<CreditProductVb> queryList = getCreditProductWb().getQueryPopupResults(creditProductVb);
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
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCreditProductWb().getQueryResults(creditProductVb);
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
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCreditProductWb().reviewRecord(creditProductVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CreditProductVb> list = null;
		try{
			modelAndView = new ModelAndView("CreditProductPop1");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().bulkReject(genrateLiist(request), creditProductVb);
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
		List<CreditProductVb> list = null;
		try{
			modelAndView = new ModelAndView("CreditProductPop1");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					creditProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getCreditProductWb().bulkApprove(genrateLiist(request), creditProductVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<CreditProductVb> genrateLiist(HttpServletRequest request){
		List<CreditProductVb> list = new ArrayList<CreditProductVb>();
		CreditProductVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CreditProductVb();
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
			modelAndView = new ModelAndView("CreditProduct");
			ArrayList arrayList = getCreditProductWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("CreditProduct");
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CreditProductVb creditProductVb=new CreditProductVb();
			ServletRequestDataBinder binder = createBinder(request, creditProductVb);
			binder.bind(request);
			modelAndView = new ModelAndView("CreditProduct");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}

}
