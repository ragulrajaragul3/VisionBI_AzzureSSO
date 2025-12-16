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
import com.vision.vb.DataAcquTimeslotsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.DataAcquTimeslotsWb;


public class DataAcquTimeslotsController extends MultiActionController {
	
	private DataAcquTimeslotsWb dataAcquTimeslotsWb;
	
	public DataAcquTimeslotsWb getDataAcquTimeslotsWb() {
		return dataAcquTimeslotsWb;
	}
	public void setDataAcquTimeslotsWb(DataAcquTimeslotsWb dataAcquTimeslotsWb) {
		this.dataAcquTimeslotsWb = dataAcquTimeslotsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().insertRecord(dataAcquTimeslotsVb);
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().modifyRecord(dataAcquTimeslotsVb);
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().deleteRecord(dataAcquTimeslotsVb);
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().reject(dataAcquTimeslotsVb);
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().approve(dataAcquTimeslotsVb);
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
			modelAndView = new ModelAndView("DataAcquTimeslotsPop1");
			ArrayList arrayList = getDataAcquTimeslotsWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			List<DataAcquTimeslotsVb> queryList = getDataAcquTimeslotsWb().getQueryPopupResults(dataAcquTimeslotsVb);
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().getQueryResults(dataAcquTimeslotsVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
		    	arrListLocal.add(query);
			 if("02".equalsIgnoreCase(dataAcquTimeslotsVb.getNonadfnextday())){
				 dataAcquTimeslotsVb.setNonadfnextday("on");
				}
			 if("02".equalsIgnoreCase(dataAcquTimeslotsVb.getAdfnextday())){
				 dataAcquTimeslotsVb.setAdfnextday("on");
				}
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
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getDataAcquTimeslotsWb().reviewRecord(dataAcquTimeslotsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<DataAcquTimeslotsVb> list = null;
		try{
			modelAndView = new ModelAndView("DataAcquTimeslotsPop1");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().bulkReject(genrateLiist(request), dataAcquTimeslotsVb);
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
		List<DataAcquTimeslotsVb> list = null;
		try{
			modelAndView = new ModelAndView("DataAcquTimeslotsPop1");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquTimeslotsWb().bulkApprove(genrateLiist(request), dataAcquTimeslotsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<DataAcquTimeslotsVb> genrateLiist(HttpServletRequest request){
		List<DataAcquTimeslotsVb> list = new ArrayList<DataAcquTimeslotsVb>();
		DataAcquTimeslotsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new DataAcquTimeslotsVb();
			if(request.getParameter("lstBusinessCategory"+i) != null)
				vObject.setCategorytype(request.getParameter("lstBusinessCategory"+i));
			if(request.getParameter("lstfrequencyprocess"+i) != null)
				vObject.setFrequencyprocess(request.getParameter("lstfrequencyprocess"+i));
			if(request.getParameter("lstAcquisitionProcessType"+i) != null)
				vObject.setAcquisitionProcessType(request.getParameter("lstAcquisitionProcessType"+i));
			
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			ArrayList arrayList = getDataAcquTimeslotsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("DataAcquTimeslots");
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			DataAcquTimeslotsVb dataAcquTimeslotsVb=new DataAcquTimeslotsVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquTimeslotsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("DataAcquTimeslots");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
