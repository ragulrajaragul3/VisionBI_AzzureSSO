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
import com.vision.vb.AccountsDlyVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AccountsDlyWb;


public class AccountsDlyController extends MultiActionController {
	private AccountsDlyWb accountsDlyWb; 
	
	public AccountsDlyWb getAccountsDlyWb() {
		return accountsDlyWb;
	}
	public void setAccountsDlyWb(AccountsDlyWb accountsDlyWb) {
		this.accountsDlyWb = accountsDlyWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().insertRecord(accountsDlyVb);
			exceptionCode.setActionType("Add");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(accountsDlyVb);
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
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().modifyRecord(accountsDlyVb);
			exceptionCode.setActionType("Modify");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(accountsDlyVb);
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
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().deleteRecord(accountsDlyVb);
			exceptionCode.setActionType("Delete");
			if(exceptionCode.getErrorCode() != 1){
				exceptionCode.setOtherInfo(accountsDlyVb);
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
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().reject(accountsDlyVb);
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
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().approve(accountsDlyVb);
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
			modelAndView = new ModelAndView("AccountsDlyPop1");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			List<AccountsDlyVb> queryList = getAccountsDlyWb().getQueryPopupResults(accountsDlyVb);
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
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().getQueryResults(accountsDlyVb);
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
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAccountsDlyWb().reviewRecord(accountsDlyVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AccountsDlyVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsDlyPop1");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().bulkReject(genrateLiist(request), accountsDlyVb);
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
		List<AccountsDlyVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsDlyPop1");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsDlyWb().bulkApprove(genrateLiist(request), accountsDlyVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<AccountsDlyVb> genrateLiist(HttpServletRequest request){
		List<AccountsDlyVb> list = new ArrayList<AccountsDlyVb>();
		AccountsDlyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new AccountsDlyVb();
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
			modelAndView = new ModelAndView("AccountsDly");
			ArrayList arrayList = getAccountsDlyWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("AccountsDly");
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			AccountsDlyVb accountsDlyVb=new AccountsDlyVb();
			ServletRequestDataBinder binder = createBinder(request, accountsDlyVb);
			binder.bind(request);
			modelAndView = new ModelAndView("AccountsDly");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
