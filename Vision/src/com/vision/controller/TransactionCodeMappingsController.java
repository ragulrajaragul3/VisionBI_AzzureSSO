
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
import com.vision.vb.TransactionCodeMappingsVb;
import com.vision.wb.TransactionCodeMappingsWb;


public class TransactionCodeMappingsController extends MultiActionController {
	private TransactionCodeMappingsWb transactionCodeMappingsWb; 
	
	public TransactionCodeMappingsWb getTransactionCodeMappingsWb() {
		return transactionCodeMappingsWb;
	}
	public void setTransactionCodeMappingsWb(
			TransactionCodeMappingsWb transactionCodeMappingsWb) {
		this.transactionCodeMappingsWb = transactionCodeMappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		
		try{
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().insertRecord(transactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().modifyRecord(transactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().deleteRecord(transactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().reject(transactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().approve(transactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("TransactionCodeMappingsPop1");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			List<TransactionCodeMappingsVb> queryList = getTransactionCodeMappingsWb().getQueryPopupResults(transactionCodeMappingsVb);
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().getQueryResults(transactionCodeMappingsVb);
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
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTransactionCodeMappingsWb().reviewRecord(transactionCodeMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TransactionCodeMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionCodeMappingsPop1");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().bulkReject(genrateLiist(request), transactionCodeMappingsVb);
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
		List<TransactionCodeMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionCodeMappingsPop1");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodeMappingsWb().bulkApprove(genrateLiist(request), transactionCodeMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<TransactionCodeMappingsVb> genrateLiist(HttpServletRequest request){
		List<TransactionCodeMappingsVb> list = new ArrayList<TransactionCodeMappingsVb>();
		TransactionCodeMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new TransactionCodeMappingsVb();
			if(request.getParameter("txtTransactionCodeGroup"+i) != null)
				vObject.setTransactionCodeGroup(request.getParameter("txtTransactionCodeGroup"+i));
			if(request.getParameter("txtGlEnrichId"+i) != null)
				vObject.setGlEnrichId(request.getParameter("txtGlEnrichId"+i));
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			ArrayList arrayList = getTransactionCodeMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("TransactionCodeMappings");
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			TransactionCodeMappingsVb transactionCodeMappingsVb=new TransactionCodeMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodeMappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("TransactionCodeMappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
