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
import com.vision.vb.AccountsProductVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AccountsProductWb;

public class AccountsProductController extends MultiActionController {
	
	private AccountsProductWb accountsProductWb; 
	public AccountsProductWb getAccountsProductWb() {
		return accountsProductWb;
	}
	public void setAccountsProductWb(AccountsProductWb accountsProductWb) {
		this.accountsProductWb = accountsProductWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().insertRecord(accountsProductVb);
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
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().modifyRecord(accountsProductVb);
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
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().deleteRecord(accountsProductVb);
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
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().reject(accountsProductVb);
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
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().approve(accountsProductVb);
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
			modelAndView = new ModelAndView("AccountsProductPop1");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			List<AccountsProductVb> queryList = getAccountsProductWb().getQueryPopupResults(accountsProductVb);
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
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountsProductWb().getQueryResults(accountsProductVb);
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
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAccountsProductWb().reviewRecord(accountsProductVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AccountsProductVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsProductPop1");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().bulkReject(genrateLiist(request), accountsProductVb);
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
		List<AccountsProductVb> list = null;
		try{
			modelAndView = new ModelAndView("AccountsProductPop1");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			if(request.getParameter("openMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("openMonthChk"))){
					accountsProductVb.setOpenMonth("Y");
				}
			}
			if(request.getParameter("closeMonthChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("closeMonthChk"))){
					accountsProductVb.setCloseMonth("Y");
				}
			}
			ExceptionCode exceptionCode = getAccountsProductWb().bulkApprove(genrateLiist(request), accountsProductVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<AccountsProductVb> genrateLiist(HttpServletRequest request){
		List<AccountsProductVb> list = new ArrayList<AccountsProductVb>();
		AccountsProductVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new AccountsProductVb();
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
			modelAndView = new ModelAndView("AccountsProduct");
			ArrayList arrayList = getAccountsProductWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("AccountsProduct");
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			AccountsProductVb accountsProductVb=new AccountsProductVb();
			ServletRequestDataBinder binder = createBinder(request, accountsProductVb);
			binder.bind(request);
			modelAndView = new ModelAndView("AccountsProduct");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}

}
