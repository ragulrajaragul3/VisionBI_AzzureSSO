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
import com.vision.util.ValidationUtil;
import com.vision.vb.ErrorCodesVb;
import com.vision.vb.ReportsWriterVb;
import com.vision.vb.RsAccessNewVb;
import com.vision.wb.RsAccessNewWb;

public class RsAccessNewController extends MultiActionController{
	
	private RsAccessNewWb rsAccessNewWb;
	
	public RsAccessNewWb getRsAccessNewWb() {
		return rsAccessNewWb;
	}
	public void setRsAccessNewWb(RsAccessNewWb rsAccessWb) {
		this.rsAccessNewWb = rsAccessWb;
	}
	
	public ModelAndView redirect(HttpServletRequest request, HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("RsAccessNew");
			ArrayList arrayList = getRsAccessNewWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);
			String userGroup = rsAccessNewVb.getUserGroup();
			String userProfile = rsAccessNewVb.getUserProfile();
			ArrayList arrayList1 = getRsAccessNewWb().getRSAccessNewFolder(userGroup,userProfile);
			session.setAttribute("UserGroupProfilePageLoadValues", arrayList1);
			modelAndView.addObject("UserGroupProfilePageLoadValues", arrayList1);
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView queryPopup(HttpServletRequest request, HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("RsAccessNewQueryPop");
			RsAccessNewVb rsAccessNewVb=new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);
			List<RsAccessNewVb> queryList = getRsAccessNewWb().getQueryPopupResults(rsAccessNewVb);
			arrListLocal.add(getRsAccessNewWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1));
			arrListLocal.add(getRsAccessNewWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(2));
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView queryResults(HttpServletRequest request, HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query = "QueryResults";
		try{
			modelAndView = new ModelAndView("RsAccessNew");
			RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);	
			String userGroup = rsAccessNewVb.getUserGroup();
			String userProfile = rsAccessNewVb.getUserProfile();
			ExceptionCode exceptionCode = getRsAccessNewWb().getQueryResults(rsAccessNewVb);
			if(ValidationUtil.isValid(exceptionCode)){
				rsAccessNewVb.setUserGroup(userGroup);
				rsAccessNewVb.setUserProfile(userProfile);
				exceptionCode.setOtherInfo(rsAccessNewVb);
				ArrayList arrayList = getRsAccessNewWb().getRSAccessNewFolder(userGroup,userProfile);
				exceptionCode.setResponse(arrayList);
			}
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
	
	public ModelAndView add(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("RsAccessNew");
			RsAccessNewVb rsAccessNewVb=new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);
			String rsId=rsAccessNewVb.getRsId();
			String rsType=rsAccessNewVb.getRsType();
			String userGroup = rsAccessNewVb.getUserGroup();
			String userProfile = rsAccessNewVb.getUserProfile();
			ExceptionCode exceptionCode = getRsAccessNewWb().insertRecord(rsAccessNewVb);
			if(ValidationUtil.isValid(exceptionCode)){
				rsAccessNewVb =(RsAccessNewVb) exceptionCode.getOtherInfo();
				rsAccessNewVb.setRsId(rsId);
				rsAccessNewVb.setRsType(rsType);
				rsAccessNewVb.setUserGroup(userGroup);
				rsAccessNewVb.setUserProfile(userProfile);
				ArrayList arrayList = getRsAccessNewWb().getRSAccessNewFolder(userGroup,userProfile);
				exceptionCode.setResponse(arrayList);
				exceptionCode.setActionType("Add");
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView modify(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("RsAccessNew");
			RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);
			String rsId=rsAccessNewVb.getRsId();
			String rsType=rsAccessNewVb.getRsType();
			String userGroup = rsAccessNewVb.getUserGroup();
			String userProfile = rsAccessNewVb.getUserProfile();
			ExceptionCode exceptionCode = getRsAccessNewWb().modifyRecord(rsAccessNewVb);
			if(ValidationUtil.isValid(exceptionCode)){
				rsAccessNewVb =(RsAccessNewVb) exceptionCode.getOtherInfo();
				rsAccessNewVb.setRsId(rsId);
				rsAccessNewVb.setRsType(rsType);
				rsAccessNewVb.setUserGroup(userGroup);
				rsAccessNewVb.setUserProfile(userProfile);
				ArrayList arrayList = getRsAccessNewWb().getRSAccessNewFolder(userGroup,userProfile);
				exceptionCode.setResponse(arrayList);
				exceptionCode.setActionType("Modify");
			}		
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
	
	public ModelAndView delete(HttpServletRequest request, HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("RsAccessNew");
			RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);
			String rsId=rsAccessNewVb.getRsId();
			String rsType=rsAccessNewVb.getRsType();
			String userGroup = rsAccessNewVb.getUserGroup();
			String userProfile = rsAccessNewVb.getUserProfile();
			ExceptionCode exceptionCode = getRsAccessNewWb().deleteRecord(rsAccessNewVb);
			if(ValidationUtil.isValid(exceptionCode)){
				rsAccessNewVb =(RsAccessNewVb) exceptionCode.getOtherInfo();
				rsAccessNewVb.setRsId(rsId);
				rsAccessNewVb.setRsType(rsType);
				rsAccessNewVb.setUserGroup(userGroup);
				rsAccessNewVb.setUserProfile(userProfile);
				ArrayList arrayList = getRsAccessNewWb().getRSAccessNewFolder(userGroup,userProfile);
				exceptionCode.setResponse(arrayList);
				exceptionCode.setActionType("Delete");
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}	
	
	public ModelAndView clear(HttpServletRequest request, HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("RsAccessNew");
			RsAccessNewVb rsAccessNewVb = new RsAccessNewVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessNewVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}

}