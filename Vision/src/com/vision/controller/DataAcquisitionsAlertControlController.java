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
import com.vision.vb.DataAcquisitionsAlertControlVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.DataAcquisitionsAlertControlWb;


public class DataAcquisitionsAlertControlController extends MultiActionController {
	private DataAcquisitionsAlertControlWb dataAcquisitionsAlertControlWb; 
	public DataAcquisitionsAlertControlWb getDataAcquisitionsAlertControlWb() {
		return dataAcquisitionsAlertControlWb;
	}
	public void setDataAcquisitionsAlertControlWb(DataAcquisitionsAlertControlWb dataAcquisitionsAlertControlWb) {
		this.dataAcquisitionsAlertControlWb = dataAcquisitionsAlertControlWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			dataAcquisitionsAlertControlVb.setTimeSlotL1(dataAcquisitionsAlertControlVb.getTimeSlotL1().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL2(dataAcquisitionsAlertControlVb.getTimeSlotL2().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL3(dataAcquisitionsAlertControlVb.getTimeSlotL3().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfstarttime(dataAcquisitionsAlertControlVb.getAdfstarttime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfendtime(dataAcquisitionsAlertControlVb.getAdfendtime().replaceAll("\\s+", ""));
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().insertRecord(dataAcquisitionsAlertControlVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			dataAcquisitionsAlertControlVb.setTimeSlotL1(dataAcquisitionsAlertControlVb.getTimeSlotL1().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL2(dataAcquisitionsAlertControlVb.getTimeSlotL2().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL3(dataAcquisitionsAlertControlVb.getTimeSlotL3().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfstarttime(dataAcquisitionsAlertControlVb.getAdfstarttime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfendtime(dataAcquisitionsAlertControlVb.getAdfendtime().replaceAll("\\s+", ""));
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().modifyRecord(dataAcquisitionsAlertControlVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) { 
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			dataAcquisitionsAlertControlVb.setTimeSlotL1(dataAcquisitionsAlertControlVb.getTimeSlotL1().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL2(dataAcquisitionsAlertControlVb.getTimeSlotL2().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL3(dataAcquisitionsAlertControlVb.getTimeSlotL3().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfstarttime(dataAcquisitionsAlertControlVb.getAdfstarttime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfendtime(dataAcquisitionsAlertControlVb.getAdfendtime().replaceAll("\\s+", ""));
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().deleteRecord(dataAcquisitionsAlertControlVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			dataAcquisitionsAlertControlVb.setTimeSlotL1(dataAcquisitionsAlertControlVb.getTimeSlotL1().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL2(dataAcquisitionsAlertControlVb.getTimeSlotL2().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL3(dataAcquisitionsAlertControlVb.getTimeSlotL3().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfstarttime(dataAcquisitionsAlertControlVb.getAdfstarttime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfendtime(dataAcquisitionsAlertControlVb.getAdfendtime().replaceAll("\\s+", ""));
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().reject(dataAcquisitionsAlertControlVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			dataAcquisitionsAlertControlVb.setTimeSlotL1(dataAcquisitionsAlertControlVb.getTimeSlotL1().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL2(dataAcquisitionsAlertControlVb.getTimeSlotL2().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setTimeSlotL3(dataAcquisitionsAlertControlVb.getTimeSlotL3().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAutoAuthorizationTime(dataAcquisitionsAlertControlVb.getAutoAuthorizationTime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfstarttime(dataAcquisitionsAlertControlVb.getAdfstarttime().replaceAll("\\s+", ""));
			dataAcquisitionsAlertControlVb.setAdfendtime(dataAcquisitionsAlertControlVb.getAdfendtime().replaceAll("\\s+", ""));
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().approve(dataAcquisitionsAlertControlVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquisitionsAlertControlPop1");
			ArrayList arrayList = getDataAcquisitionsAlertControlWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			List<DataAcquisitionsAlertControlVb> queryList = getDataAcquisitionsAlertControlWb().getQueryPopupResults(dataAcquisitionsAlertControlVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().getQueryResults(dataAcquisitionsAlertControlVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getDataAcquisitionsAlertControlWb().reviewRecord(dataAcquisitionsAlertControlVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<DataAcquisitionsAlertControlVb> list = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControlPop1");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().bulkReject(genrateLiist(request), dataAcquisitionsAlertControlVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<DataAcquisitionsAlertControlVb> list = null;
		try{
			modelAndView = new ModelAndView("DataAcquisitionsAlertControlPop1");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getDataAcquisitionsAlertControlWb().bulkApprove(genrateLiist(request), dataAcquisitionsAlertControlVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	public List<DataAcquisitionsAlertControlVb> genrateLiist(HttpServletRequest request){
		List<DataAcquisitionsAlertControlVb> list = new ArrayList<DataAcquisitionsAlertControlVb>();
		DataAcquisitionsAlertControlVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new DataAcquisitionsAlertControlVb();
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtMajorBuild"+i) != null)
				vObject.setMajorBuild(request.getParameter("txtMajorBuild"+i));			
			if(request.getParameter("lstProcessFrequency"+i) != null)
				vObject.setProcessFrequency(request.getParameter("lstProcessFrequency"+i));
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
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			ArrayList arrayList = getDataAcquisitionsAlertControlWb().getPageLoadValues();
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
			e.printStackTrace();
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			DataAcquisitionsAlertControlVb dataAcquisitionsAlertControlVb=new DataAcquisitionsAlertControlVb();
			ServletRequestDataBinder binder = createBinder(request, dataAcquisitionsAlertControlVb);
			binder.bind(request);
			modelAndView = new ModelAndView("DataAcquisitionsAlertControl");
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}		
	}
}
