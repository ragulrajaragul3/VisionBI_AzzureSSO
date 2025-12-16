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
import com.vision.vb.AccountsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AccountsWb;


public class AccountsController extends MultiActionController {
	private AccountsWb accountsWb; 
	
	public AccountsWb getAccountsWb() {
		return accountsWb;
	}
	public void setAccountsWb(AccountsWb accountsWb) {
		this.accountsWb = accountsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().insertRecord(accountsGLVb);
			exceptionCode.setActionType("Add");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(accountsGLVb);
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().modifyRecord(accountsGLVb);
			exceptionCode.setActionType("Modify");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(accountsGLVb);
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().deleteRecord(accountsGLVb);
			exceptionCode.setActionType("Delete");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(accountsGLVb);
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().reject(accountsGLVb);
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
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().approve(accountsGLVb);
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
			modelAndView = new ModelAndView("AccountsPop1");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			List<AccountsVb> queryList = getAccountsWb().getQueryPopupResults(accountsGLVb);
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
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().getQueryResults(accountsGLVb);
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
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAccountsWb().reviewRecord(accountsGLVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AccountsVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsPop1");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().bulkReject(genrateLiist(request), accountsGLVb);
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
		List<AccountsVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsPop1");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsWb().bulkApprove(genrateLiist(request), accountsGLVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<AccountsVb> genrateLiist(HttpServletRequest request){
		List<AccountsVb> list = new ArrayList<AccountsVb>();
		AccountsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new AccountsVb();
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
			modelAndView = new ModelAndView("Accounts");
			ArrayList arrayList = getAccountsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("Accounts");
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			AccountsVb accountsGLVb=new AccountsVb();
			ServletRequestDataBinder binder = createBinder(request, accountsGLVb);
			binder.bind(request);
			modelAndView = new ModelAndView("Accounts");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
