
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
import com.vision.vb.TransactionCodeGroupsVb;
import com.vision.wb.TransactionCodeGroupsWb;


public class TransactionCodeGroupsController extends MultiActionController {
	private TransactionCodeGroupsWb transactionCodeGroupsWb; 
	
	public TransactionCodeGroupsWb getTransactionCodeGroupsWb() {
		return transactionCodeGroupsWb;
	}
	public void setTransactionCodeGroupsWb(
			TransactionCodeGroupsWb transactionCodeGroupsWb) {
		this.transactionCodeGroupsWb =transactionCodeGroupsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		
		try{
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().insertRecord(transactionCodeGroupsVb);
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().modifyRecord(transactionCodeGroupsVb);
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().deleteRecord(transactionCodeGroupsVb);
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().reject(transactionCodeGroupsVb);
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().approve(transactionCodeGroupsVb);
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
			modelAndView = new ModelAndView("TransactionCodeGroupsPop1");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			List<TransactionCodeGroupsVb> queryList = getTransactionCodeGroupsWb().getQueryPopupResults(transactionCodeGroupsVb);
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().getQueryResults(transactionCodeGroupsVb);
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
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTransactionCodeGroupsWb().reviewRecord(transactionCodeGroupsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TransactionCodeGroupsVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionCodeGroupsPop1");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().bulkReject(genrateLiist(request), transactionCodeGroupsVb);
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
		List<TransactionCodeGroupsVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionCodeGroupsPop1");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeGroupsWb().bulkApprove(genrateLiist(request), transactionCodeGroupsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<TransactionCodeGroupsVb> genrateLiist(HttpServletRequest request){
		List<TransactionCodeGroupsVb> list = new ArrayList<TransactionCodeGroupsVb>();
		TransactionCodeGroupsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new TransactionCodeGroupsVb();
			if(request.getParameter("txtTransactionCodeGroup"+i) != null)
				vObject.setTransactionCodeGroup(request.getParameter("txtTransactionCodeGroup"+i));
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			ArrayList arrayList = getTransactionCodeGroupsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("TransactionCodeGroup");
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			TransactionCodeGroupsVb transactionCodeGroupsVb=new TransactionCodeGroupsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeGroupsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("TransactionCodeGroup");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
