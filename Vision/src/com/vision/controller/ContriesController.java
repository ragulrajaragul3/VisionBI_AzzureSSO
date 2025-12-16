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
import com.vision.vb.CountriesVb;
import com.vision.wb.CountriesWb;


public class ContriesController extends MultiActionController {
	private CountriesWb countriesWb; 
	public CountriesWb getCountriesWb() {
		return countriesWb;
	}
	public void setCountriesWb(CountriesWb countriesWb) {
		this.countriesWb = countriesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().insertRecord(countriesVb);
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
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().modifyRecord(countriesVb);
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
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().deleteRecord(countriesVb);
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
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().reject(countriesVb);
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
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().approve(countriesVb);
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
			modelAndView = new ModelAndView("CountriesPop1");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			List<CountriesVb> queryList = getCountriesWb().getQueryPopupResults(countriesVb);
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
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().getQueryResults(countriesVb);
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
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getCountriesWb().reviewRecord(countriesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<CountriesVb> list = null;
		try{
			modelAndView = new ModelAndView("CountriesPop1");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().bulkReject(genrateLiist(request), countriesVb);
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
		List<CountriesVb> list = null;
		try{
			modelAndView = new ModelAndView("CountriesPop1");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getCountriesWb().bulkApprove(genrateLiist(request), countriesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<CountriesVb> genrateLiist(HttpServletRequest request){
		List<CountriesVb> list = new ArrayList<CountriesVb>();
		CountriesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new CountriesVb();
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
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
			modelAndView = new ModelAndView("Countries");
			ArrayList arrayList = getCountriesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("Countries");
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			CountriesVb countriesVb=new CountriesVb();
			ServletRequestDataBinder binder = createBinder(request, countriesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("Countries");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
