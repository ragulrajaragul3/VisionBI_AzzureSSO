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
import com.vision.vb.DepositProductVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.DepositProductWb;

public class DepositProductController extends MultiActionController {
	
	private DepositProductWb depositProductWb;

	public DepositProductWb getDepositProductWb() {
		return depositProductWb;
	}

	public void setDepositProductWb(DepositProductWb depositProductWb) {
		this.depositProductWb = depositProductWb;
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().insertRecord(depositProductVb);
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
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().modifyRecord(depositProductVb);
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
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().deleteRecord(depositProductVb);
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
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().reject(depositProductVb);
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
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().approve(depositProductVb);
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
			modelAndView = new ModelAndView("DepositProductPop1");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			List<DepositProductVb> queryList = getDepositProductWb().getQueryPopupResults(depositProductVb);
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
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDepositProductWb().getQueryResults(depositProductVb);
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
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getDepositProductWb().reviewRecord(depositProductVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<DepositProductVb> list = null;
		try{
			modelAndView = new ModelAndView("DepositProductPop1");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().bulkReject(genrateLiist(request), depositProductVb);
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
		List<DepositProductVb> list = null;
		try{
			modelAndView = new ModelAndView("DepositProductPop1");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			if(request.getParameter("rollOverChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("rollOverChk"))){
					depositProductVb.setRollOver("Y");
				}
			}
			if(request.getParameter("partialWithdrawalChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("partialWithdrawalChk"))){
					depositProductVb.setPartialWithdrawal("Y");
				}
			}
			if(request.getParameter("penaltyEarlyClosureChk")!=null){
				if("on".equalsIgnoreCase(request.getParameter("penaltyEarlyClosureChk"))){
					depositProductVb.setPenaltyEarlyClosure("Y");
				}
			}
			ExceptionCode exceptionCode = getDepositProductWb().bulkApprove(genrateLiist(request), depositProductVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<DepositProductVb> genrateLiist(HttpServletRequest request){
		List<DepositProductVb> list = new ArrayList<DepositProductVb>();
		DepositProductVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new DepositProductVb();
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
			modelAndView = new ModelAndView("DepositProduct");
			ArrayList arrayList = getDepositProductWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DepositProduct");
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			DepositProductVb depositProductVb=new DepositProductVb();
			ServletRequestDataBinder binder = createBinder(request, depositProductVb);
			binder.bind(request);
			modelAndView = new ModelAndView("DepositProduct");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}

}
