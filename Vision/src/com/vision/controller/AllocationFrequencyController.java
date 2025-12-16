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
import com.vision.vb.AllocationFrequencyVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.AllocationFrequencyWb;

public class AllocationFrequencyController extends MultiActionController{
	private AllocationFrequencyWb allocationFrequencyWb;
	
	List<AllocationFrequencyVb> allocationFrequencyList = new ArrayList<AllocationFrequencyVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			allocationFrequencyList = genrateLiist(request, currencyRatesMonthlyVb);
			exceptionCode.setOtherInfo(currencyRatesMonthlyVb);
			ExceptionCode exceptionCode1 = getAllocationFrequencyWb().insertRecord(exceptionCode, allocationFrequencyList);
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
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			allocationFrequencyList = genrateLiist(request, currencyRatesMonthlyVb);
			exceptionCode.setOtherInfo(currencyRatesMonthlyVb);
			ExceptionCode exceptionCode1 = getAllocationFrequencyWb().modifyRecord(exceptionCode, allocationFrequencyList);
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
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			allocationFrequencyList = genrateLiist(request, currencyRatesMonthlyVb);
			exceptionCode.setOtherInfo(currencyRatesMonthlyVb);
			ExceptionCode exceptionCode1 = getAllocationFrequencyWb().deleteRecord(exceptionCode, allocationFrequencyList);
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
			
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			allocationFrequencyList = genrateLiist(request, currencyRatesMonthlyVb);
			ExceptionCode exceptionCode = getAllocationFrequencyWb().bulkReject(allocationFrequencyList, currencyRatesMonthlyVb);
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
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			allocationFrequencyList = genrateLiist(request, currencyRatesMonthlyVb);
			ExceptionCode exceptionCode = getAllocationFrequencyWb().bulkApprove(allocationFrequencyList, currencyRatesMonthlyVb);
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
			modelAndView = new ModelAndView("AllocationFrequencyPop1");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			List<AllocationFrequencyVb> queryList = getAllocationFrequencyWb().getQueryPopupResults(currencyRatesMonthlyVb);
			arrListLocal.add(getAllocationFrequencyWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(351));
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
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				currencyRatesMonthlyVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					currencyRatesMonthlyVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				currencyRatesMonthlyVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getAllocationFrequencyWb().getQueryResults(currencyRatesMonthlyVb);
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
			modelAndView = new ModelAndView("AllocationFrequency");
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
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
			AllocationFrequencyVb currencyRatesMonthlyVb=new AllocationFrequencyVb();
			ServletRequestDataBinder binder = createBinder(request, currencyRatesMonthlyVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAllocationFrequencyWb().reviewRecord(currencyRatesMonthlyVb);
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
			modelAndView = new ModelAndView("AllocationFrequency");
			ArrayList arrayList = getAllocationFrequencyWb().getPageLoadValues();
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
	public List<AllocationFrequencyVb> genrateLiist(HttpServletRequest request, AllocationFrequencyVb vObjMain){
		List<AllocationFrequencyVb> list = new ArrayList<AllocationFrequencyVb>();
		AllocationFrequencyVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new AllocationFrequencyVb();
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstAllocationFrequencyStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationFrequencyStatus"+i)))
					vObject.setAllocationFreqStatus(Integer.parseInt(request.getParameter("lstAllocationFrequencyStatus"+i)));
			
			if(request.getParameter("lstAllocationFrequency"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstAllocationFrequency"+i)))
					vObject.setAllocationFrequency(request.getParameter("lstAllocationFrequency"+i));
			
			if(request.getParameter("lstDataSource"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstDataSource"+i)))
					vObject.setDataSource(request.getParameter("lstDataSource"+i));			
			
			if(request.getParameter("lstReportingMonth"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstReportingMonth"+i)))
					vObject.setReportingMonth(request.getParameter("lstReportingMonth"+i));
			
			if(request.getParameter("lstStartMonth"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstStartMonth"+i)))
					vObject.setStartMonth(request.getParameter("lstStartMonth"+i));
			
			if(request.getParameter("lstEndMonth"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstEndMonth"+i)))
					vObject.setEndMonth(request.getParameter("lstEndMonth"+i));			
			
			if(request.getParameter("lstBalanceSign"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("lstBalanceSign"+i)))
					vObject.setBalanceSign(request.getParameter("lstBalanceSign"+i));			

			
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
	public AllocationFrequencyWb getAllocationFrequencyWb() {
		return allocationFrequencyWb;
	}
	public void setAllocationFrequencyWb(AllocationFrequencyWb allocationFrequencyWb) {
		this.allocationFrequencyWb = allocationFrequencyWb;
	}

}
