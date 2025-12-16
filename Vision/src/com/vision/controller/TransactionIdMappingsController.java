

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
import com.vision.vb.SchemeCodeProductMapVb;
import com.vision.vb.TransactionIdMappingsVb;
import com.vision.wb.TransactionIdMappingsWb;


public class TransactionIdMappingsController extends MultiActionController {
	private TransactionIdMappingsWb transactionIdMappingsWb;
	
	public TransactionIdMappingsWb getTransactionIdMappingsWb() {
		return transactionIdMappingsWb;
	}
	public void setTransactionIdMappingsWb(
			TransactionIdMappingsWb transactionIdMappingsWb) {
		this.transactionIdMappingsWb = transactionIdMappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
  		ModelAndView modelAndView = null;
		
		try{
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().insertRecord(transactionIdMappingsVb);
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().modifyRecord(transactionIdMappingsVb);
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().deleteRecord(transactionIdMappingsVb);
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().reject(transactionIdMappingsVb);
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().approve(transactionIdMappingsVb);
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
			modelAndView = new ModelAndView("TransactionIdMappingsPop1");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			List<TransactionIdMappingsVb> queryList = getTransactionIdMappingsWb().getQueryPopupResults(transactionIdMappingsVb);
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().getQueryResults(transactionIdMappingsVb);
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
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTransactionIdMappingsWb().reviewRecord(transactionIdMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TransactionIdMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionIdMappingsPop1");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().bulkReject(genrateLiist(request),transactionIdMappingsVb);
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
		List<TransactionIdMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionIdMappingsPop1");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionIdMappingsWb().bulkApprove(genrateLiist(request), transactionIdMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<TransactionIdMappingsVb> genrateLiist(HttpServletRequest request){
		List<TransactionIdMappingsVb> list = new ArrayList<TransactionIdMappingsVb>();
		TransactionIdMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new TransactionIdMappingsVb();
			if(request.getParameter("lstSourceSystem"+i) != null)
				vObject.setSourceSystem(request.getParameter("lstSourceSystem"+i));
			if(request.getParameter("txtProcessSequence"+i) != null)
				vObject.setProcessSequence(request.getParameter("txtProcessSequence"+i));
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			ArrayList arrayList = getTransactionIdMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("TransactionIdMappings");
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			TransactionIdMappingsVb transactionIdMappingsVb=new TransactionIdMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, transactionIdMappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("TransactionIdMappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
