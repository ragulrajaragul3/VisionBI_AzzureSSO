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
import com.vision.vb.CurrencyPairingsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.CurrencyPairingsWb;

public class CurrencyPairingsController extends MultiActionController{
	private CurrencyPairingsWb currencyPairingsWb;
	List<CurrencyPairingsVb> currencyPairingsList = new ArrayList<CurrencyPairingsVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			currencyPairingsList = genrateLiist(request, currencyPairingsVb);
			exceptionCode.setOtherInfo(currencyPairingsVb);
			ExceptionCode exceptionCode1 = getCurrencyPairingsWb().insertRecord(exceptionCode, currencyPairingsList);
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
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			currencyPairingsList = genrateLiist(request, currencyPairingsVb);
			exceptionCode.setOtherInfo(currencyPairingsVb);
			ExceptionCode exceptionCode1 = getCurrencyPairingsWb().modifyRecord(exceptionCode, currencyPairingsList);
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
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			currencyPairingsList = genrateLiist(request, currencyPairingsVb);
			exceptionCode.setOtherInfo(currencyPairingsVb);
			ExceptionCode exceptionCode1 = getCurrencyPairingsWb().deleteRecord(exceptionCode, currencyPairingsList);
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
			
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			currencyPairingsList = genrateLiist(request, currencyPairingsVb);
			ExceptionCode exceptionCode = getCurrencyPairingsWb().bulkReject(currencyPairingsList, currencyPairingsVb);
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
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			currencyPairingsList = genrateLiist(request, currencyPairingsVb);
			ExceptionCode exceptionCode = getCurrencyPairingsWb().bulkApprove(currencyPairingsList, currencyPairingsVb);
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
			modelAndView = new ModelAndView("CurrencyPairingsPop1");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			List<CurrencyPairingsVb> queryList = getCurrencyPairingsWb().getQueryPopupResults(currencyPairingsVb);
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
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				currencyPairingsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					currencyPairingsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				currencyPairingsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getCurrencyPairingsWb().getQueryResults(currencyPairingsVb);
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
			modelAndView = new ModelAndView("CurrencyPairings");
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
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
			CurrencyPairingsVb currencyPairingsVb=new CurrencyPairingsVb();
			ServletRequestDataBinder binder = createBinder(request, currencyPairingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCurrencyPairingsWb().reviewRecord(currencyPairingsVb);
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
			modelAndView = new ModelAndView("CurrencyPairings");
			ArrayList arrayList = getCurrencyPairingsWb().getPageLoadValues();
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
	public List<CurrencyPairingsVb> genrateLiist(HttpServletRequest request, CurrencyPairingsVb vObjMain){
		List<CurrencyPairingsVb> list = new ArrayList<CurrencyPairingsVb>();
		CurrencyPairingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new CurrencyPairingsVb();
			vObject.setForeignCcy(vObjMain.getForeignCcy());
			vObject.setLocalCcy(vObjMain.getLocalCcy());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstCcyPairingsStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstCcyPairingsStatus"+i)))
					vObject.setCcyPairStatus(Integer.parseInt(request.getParameter("lstCcyPairingsStatus"+i)));

			if(request.getParameter("txtEffictiveDate"+i) != null)
				vObject.setEffectiveDate(request.getParameter("txtEffictiveDate"+i));
			
			if(request.getParameter("lstCcyConversion"+i) != null)
				vObject.setCcyConversion(request.getParameter("lstCcyConversion"+i));
			
			if(request.getParameter("lstQuotation"+i) != null)
				vObject.setQuotation(request.getParameter("lstQuotation"+i));
		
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
	public CurrencyPairingsWb getCurrencyPairingsWb() {
		return currencyPairingsWb;
	}
	public void setCurrencyPairingsWb(CurrencyPairingsWb currencyPairingsWb) {
		this.currencyPairingsWb = currencyPairingsWb;
	}

}
