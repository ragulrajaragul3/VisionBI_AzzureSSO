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
import com.vision.vb.AccountBucketsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AccountBucketsWb;

public class AccountBucketsController extends MultiActionController{
	private AccountBucketsWb accountBucketsWb;
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AccountBucketsVb> accountBucketsList = new ArrayList<AccountBucketsVb>();
		try{
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			accountBucketsList = genrateLiist(request, accountBucketsVb);
			exceptionCode.setOtherInfo(accountBucketsVb);
			ExceptionCode exceptionCode1 = getAccountBucketsWb().insertRecord(exceptionCode, accountBucketsList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AccountBucketsVb> accountBucketsList = new ArrayList<AccountBucketsVb>();
		try{
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			accountBucketsList = genrateLiist(request, accountBucketsVb);
			exceptionCode.setOtherInfo(accountBucketsVb);
			ExceptionCode exceptionCode1 = getAccountBucketsWb().modifyRecord(exceptionCode, accountBucketsList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<AccountBucketsVb> accountBucketsList = new ArrayList<AccountBucketsVb>();
		try{
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			accountBucketsList = genrateLiist(request, accountBucketsVb);
			exceptionCode.setOtherInfo(accountBucketsVb);
			ExceptionCode exceptionCode1 = getAccountBucketsWb().deleteRecord(exceptionCode, accountBucketsList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<AccountBucketsVb> accountBucketsList = new ArrayList<AccountBucketsVb>();
		try{
			
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			accountBucketsList = genrateLiist(request, accountBucketsVb);
			ExceptionCode exceptionCode = getAccountBucketsWb().bulkReject(accountBucketsList, accountBucketsVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AccountBucketsVb> accountBucketsList = new ArrayList<AccountBucketsVb>();
		try{
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			accountBucketsList = genrateLiist(request, accountBucketsVb);
			ExceptionCode exceptionCode = getAccountBucketsWb().bulkApprove(accountBucketsList, accountBucketsVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AccountBucketsPop1");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",accountBucketsVb);
			List<AccountBucketsVb> queryList = getAccountBucketsWb().getQueryPopupResults(accountBucketsVb);
			arrListLocal.add(getAccountBucketsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(9));
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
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
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAccountBucketsWb().getQueryResults(accountBucketsVb);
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("AccountBuckets");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			String local = (String)request.getSession().getAttribute("locale");
			AccountBucketsVb accountBucketsVb=new AccountBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, accountBucketsVb);
			binder.bind(request);
			accountBucketsVb.setLocale(local);
			List<ReviewResultVb> reviewList = getAccountBucketsWb().reviewRecord(accountBucketsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AccountBuckets");
			ArrayList arrayList = getAccountBucketsWb().getPageLoadValues();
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
	public List<AccountBucketsVb> genrateLiist(HttpServletRequest request, AccountBucketsVb vObjMain){
		List<AccountBucketsVb> list = new ArrayList<AccountBucketsVb>();
		AccountBucketsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AccountBucketsVb();
			vObject.setAcBucketApplicationCode(vObjMain.getAcBucketApplicationCode());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			

			if(request.getParameter("lstAccountBucketStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAccountBucketStatus"+i)))
					vObject.setAcBucketStatus(Integer.parseInt(request.getParameter("lstAccountBucketStatus"+i)));
			
			if(request.getParameter("txtAccountBucketCode"+i) != null)
				vObject.setAcBucketCode(request.getParameter("txtAccountBucketCode"+i));
			
			if(request.getParameter("txtAccountBucketDescription"+i) != null)
				vObject.setAcBucketDescription(request.getParameter("txtAccountBucketDescription"+i).trim());			
			
			if(request.getParameter("txtAmountStart"+i) != null){
				vObject.setAmountStart(request.getParameter("txtAmountStart"+i));
				vObject.setAmountStart(vObject.getAmountStart().replaceAll(",", ""));
			}
			if(request.getParameter("txtAmountEnd"+i) != null){
				vObject.setAmountEnd(request.getParameter("txtAmountEnd"+i));
				vObject.setAmountEnd(vObject.getAmountEnd().replaceAll(",", ""));
			}
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public AccountBucketsWb getAccountBucketsWb() {
		return accountBucketsWb;
	}
	public void setAccountBucketsWb(AccountBucketsWb accountBucketsWb) {
		this.accountBucketsWb = accountBucketsWb;
	}
	
}
