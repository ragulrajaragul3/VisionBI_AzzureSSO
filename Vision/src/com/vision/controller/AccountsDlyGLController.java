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
import com.vision.vb.AccountsDlyGLVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AccountsDlyGLWb;


public class AccountsDlyGLController extends MultiActionController {
	private AccountsDlyGLWb accountsDlyGLWb; 
	
	public AccountsDlyGLWb getAccountsDlyGLWb() {
		return accountsDlyGLWb;
	}
	public void setAccountsDlyGLWb(AccountsDlyGLWb accountsDlyGLWb) {
		this.accountsDlyGLWb = accountsDlyGLWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().insertRecord(accountsDlyGLVb);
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().modifyRecord(accountsDlyGLVb);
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().deleteRecord(accountsDlyGLVb);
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().reject(accountsDlyGLVb);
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().approve(accountsDlyGLVb);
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
			modelAndView = new ModelAndView("AccountsDlyGLPop1");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			List<AccountsDlyGLVb> queryList = getAccountsDlyGLWb().getQueryPopupResults(accountsDlyGLVb);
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().getQueryResults(accountsDlyGLVb);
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
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAccountsDlyGLWb().reviewRecord(accountsDlyGLVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AccountsDlyGLVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsDlyGLPop1");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().bulkReject(genrateLiist(request), accountsDlyGLVb);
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
		List<AccountsDlyGLVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsDlyGLPop1");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyGLWb().bulkApprove(genrateLiist(request), accountsDlyGLVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<AccountsDlyGLVb> genrateLiist(HttpServletRequest request){
		List<AccountsDlyGLVb> list = new ArrayList<AccountsDlyGLVb>();
		AccountsDlyGLVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new AccountsDlyGLVb();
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			ArrayList arrayList = getAccountsDlyGLWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("AccountsDlyGL");
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			AccountsDlyGLVb accountsDlyGLVb=new AccountsDlyGLVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyGLVb);
			binder.bind(request);
			modelAndView = new ModelAndView("AccountsDlyGL");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
