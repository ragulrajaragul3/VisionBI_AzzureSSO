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
import com.vision.vb.CurrenciesVb;
import com.vision.wb.CurrenciesWb;


public class CurrenciesController extends MultiActionController {
	private CurrenciesWb currenciesWb; 
	public CurrenciesWb getCurrenciesWb() {
		return currenciesWb;
	}
	public void setCurrenciesWb(CurrenciesWb currenciesWb) {
		this.currenciesWb = currenciesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().insertRecord(currenciesVb);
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
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().modifyRecord(currenciesVb);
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
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().deleteRecord(currenciesVb);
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
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().reject(currenciesVb);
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
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().approve(currenciesVb);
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
			modelAndView = new ModelAndView("CurrenciesPop1");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			List<CurrenciesVb> queryList = getCurrenciesWb().getQueryPopupResults(currenciesVb);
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
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().getQueryResults(currenciesVb);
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
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCurrenciesWb().reviewRecord(currenciesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CurrenciesVb> list = null;
		try{
			modelAndView = new ModelAndView("CurrenciesPop1");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().bulkReject(genrateLiist(request), currenciesVb);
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
		List<CurrenciesVb> list = null;
		try{
			modelAndView = new ModelAndView("CurrenciesPop1");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrenciesWb().bulkApprove(genrateLiist(request), currenciesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<CurrenciesVb> genrateLiist(HttpServletRequest request){
		List<CurrenciesVb> list = new ArrayList<CurrenciesVb>();
		CurrenciesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CurrenciesVb();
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
			modelAndView = new ModelAndView("Currencies");
			ArrayList arrayList = getCurrenciesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("Currencies");
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CurrenciesVb currenciesVb=new CurrenciesVb();
			ServletRequestDataBinder binder = createBinder(request, currenciesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("Currencies");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
