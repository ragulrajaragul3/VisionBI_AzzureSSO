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
import com.vision.vb.TransactionCodesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.TransactionCodesWb;


public class TransactionCodesController extends MultiActionController {
	private TransactionCodesWb transactionCodesWb; 
	
	public TransactionCodesWb getTransactionCodesWb() {
		return transactionCodesWb;
	}
	public void setTransactionCodesWb(TransactionCodesWb transactionCodesWb) {
		this.transactionCodesWb = transactionCodesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().insertRecord(transactionCodesVb);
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
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().modifyRecord(transactionCodesVb);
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
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().deleteRecord(transactionCodesVb);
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
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().reject(transactionCodesVb);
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
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().approve(transactionCodesVb);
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
			modelAndView = new ModelAndView("TransactionCodePop1");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			List<TransactionCodesVb> queryList = getTransactionCodesWb().getQueryPopupResults(transactionCodesVb);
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
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().getQueryResults(transactionCodesVb);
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
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTransactionCodesWb().reviewRecord(transactionCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TransactionCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionCodePop1");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().bulkReject(genrateLiist(request), transactionCodesVb);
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
		List<TransactionCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("TransactionCodePop1");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTransactionCodesWb().bulkApprove(genrateLiist(request), transactionCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<TransactionCodesVb> genrateLiist(HttpServletRequest request){
		List<TransactionCodesVb> list = new ArrayList<TransactionCodesVb>();
		TransactionCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new TransactionCodesVb();
			if(request.getParameter("lstSourceId"+i) != null)
				vObject.setSourceId(request.getParameter("lstSourceId"+i));
			if(request.getParameter("txtTransactionCode"+i) != null)
				vObject.setTransactionCode(request.getParameter("txtTransactionCode"+i));
			if(request.getParameter("lstTransactionChannel"+i) != null)
				vObject.setTransactionChannel(request.getParameter("lstTransactionChannel"+i));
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
			modelAndView = new ModelAndView("TransactionCode");
			ArrayList arrayList = getTransactionCodesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("TransactionCode");
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			TransactionCodesVb transactionCodesVb=new TransactionCodesVb();
			ServletRequestDataBinder binder = createBinder(request, transactionCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("TransactionCode");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
