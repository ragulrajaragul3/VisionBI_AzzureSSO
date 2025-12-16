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

import com.vision.vb.AccountsMappingVb;
import com.vision.wb.AccountsMappingWb;


public class AccountsMappingController extends MultiActionController {
	private AccountsMappingWb accountsMappingWb; 
	
	public AccountsMappingWb getAccountsMappingWb() {
		return accountsMappingWb;
	}
	public void setAccountsMappingWb(AccountsMappingWb accountsMappingWb) {
		this.accountsMappingWb = accountsMappingWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().insertRecord(accountsMappingVb);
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
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().modifyRecord(accountsMappingVb);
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
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().deleteRecord(accountsMappingVb);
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
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().reject(accountsMappingVb);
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
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().approve(accountsMappingVb);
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
			modelAndView = new ModelAndView("AccountsMappingPop1");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			List<AccountsMappingVb> queryList = getAccountsMappingWb().getQueryPopupResults(accountsMappingVb);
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
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().getQueryResults(accountsMappingVb);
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
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAccountsMappingWb().reviewRecord(accountsMappingVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AccountsMappingVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsMappingPop1");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().bulkReject(genrateLiist(request), accountsMappingVb);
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
		List<AccountsMappingVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsMappingPop1");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsMappingWb().bulkApprove(genrateLiist(request), accountsMappingVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<AccountsMappingVb> genrateLiist(HttpServletRequest request){
		List<AccountsMappingVb> list = new ArrayList<AccountsMappingVb>();
		AccountsMappingVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new AccountsMappingVb();
			if(request.getParameter("txtAccountNo"+i) != null)
				vObject.setAccountNo(request.getParameter("txtAccountNo"+i));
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
			modelAndView = new ModelAndView("AccountsMapping");
			ArrayList arrayList = getAccountsMappingWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("AccountsMapping");
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			AccountsMappingVb accountsMappingVb=new AccountsMappingVb();
			ServletRequestDataBinder binder = createBinder(request, accountsMappingVb);
			binder.bind(request);
			modelAndView = new ModelAndView("AccountsMapping");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
