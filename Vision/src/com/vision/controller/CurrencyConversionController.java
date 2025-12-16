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
import com.vision.vb.CurrencyConversionVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.CurrencyConversionWb;

public class CurrencyConversionController extends MultiActionController{
	
	private CurrencyConversionWb currencyConversionWb;
	List<CurrencyConversionVb> currencyConversionList = new ArrayList<CurrencyConversionVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			currencyConversionList = genrateLiist(request, currencyConversionVb);
			exceptionCode.setOtherInfo(currencyConversionVb);
			ExceptionCode exceptionCode1 = getCurrencyConversionWb().insertRecord(exceptionCode, currencyConversionList);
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
		try{
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			currencyConversionList = genrateLiist(request, currencyConversionVb);
			exceptionCode.setOtherInfo(currencyConversionVb);
			ExceptionCode exceptionCode1 = getCurrencyConversionWb().modifyRecord(exceptionCode, currencyConversionList);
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
		try{
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			currencyConversionList = genrateLiist(request, currencyConversionVb);
			exceptionCode.setOtherInfo(currencyConversionVb);
			ExceptionCode exceptionCode1 = getCurrencyConversionWb().deleteRecord(exceptionCode, currencyConversionList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			currencyConversionList = genrateLiist(request, currencyConversionVb);
			ExceptionCode exceptionCode = getCurrencyConversionWb().bulkReject(currencyConversionList, currencyConversionVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			currencyConversionList = genrateLiist(request, currencyConversionVb);
			ExceptionCode exceptionCode = getCurrencyConversionWb().bulkApprove(currencyConversionList, currencyConversionVb);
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
			modelAndView = new ModelAndView("CurrencyConversionPop1");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",currencyConversionVb);
			List<CurrencyConversionVb> queryList = getCurrencyConversionWb().getQueryPopupResults(currencyConversionVb);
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
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCurrencyConversionWb().getQueryResults(currencyConversionVb);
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
			modelAndView = new ModelAndView("CurrencyConversion");
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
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
			CurrencyConversionVb currencyConversionVb=new CurrencyConversionVb();
			ServletRequestDataBinder binder = createBinder(request, currencyConversionVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCurrencyConversionWb().reviewRecord(currencyConversionVb);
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
			modelAndView = new ModelAndView("CurrencyConversion");
			ArrayList arrayList = getCurrencyConversionWb().getPageLoadValues();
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
	public List<CurrencyConversionVb> genrateLiist(HttpServletRequest request, CurrencyConversionVb vObjMain){
		List<CurrencyConversionVb> list = new ArrayList<CurrencyConversionVb>();
		CurrencyConversionVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new CurrencyConversionVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstCcyConvStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstCcyConvStatus"+i)))
					vObject.setCcyConvStatus(Integer.parseInt(request.getParameter("lstCcyConvStatus"+i)));

			if(request.getParameter("txtCurrency"+i) != null)
				vObject.setCurrency(request.getParameter("txtCurrency"+i));
			
			if(request.getParameter("txtExternalCcy"+i) != null)
				vObject.setExternalCcy(request.getParameter("txtExternalCcy"+i));			
		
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
	public CurrencyConversionWb getCurrencyConversionWb() {
		return currencyConversionWb;
	}
	public void setCurrencyConversionWb(CurrencyConversionWb currencyConversionWb) {
		this.currencyConversionWb = currencyConversionWb;
	}
	
}
