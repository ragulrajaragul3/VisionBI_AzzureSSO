package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.jcraft.jsch.Session;
import com.vision.exception.ExceptionCode;
import com.vision.vb.AllocationFunctionVb;
import com.vision.vb.FinAdjOffsetsVb;
import com.vision.vb.MISFunctionsVb;
import com.vision.wb.MISFunctionsWb;

public class MISFunctionsController extends MultiActionController {
	private MISFunctionsWb misFunctionsWb;

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MisFunctions");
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
			modelAndView = new ModelAndView("MisFunctions");
			MISFunctionsVb misFunctionsVb = new MISFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, misFunctionsVb);
			binder.bind(request);
			session.removeAttribute("errorDesc");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView moveResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MisFunctions");
			MISFunctionsVb misFunctionsVb = new MISFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, misFunctionsVb);
			binder.bind(request);
			String strRangeMove=request.getParameter("txtMoveStrRange");
			if("on".equalsIgnoreCase(strRangeMove)){
				misFunctionsVb.setStrAll("R");
			}else{
				misFunctionsVb.setStrAll("A");
			}
			ExceptionCode exceptionCode = getMisFunctionsWb().moveRecord(misFunctionsVb);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add("MoveResult");
			exceptionCode.setActionType("Move");
			MISFunctionsVb tmpMisFunctionsVb = (MISFunctionsVb)exceptionCode.getOtherInfo();
			String errorDesc = tmpMisFunctionsVb.getStrTableList();
			session.setAttribute("errorDesc", errorDesc);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView copyResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MisFunctions");
			MISFunctionsVb misFunctionsVb = new MISFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, misFunctionsVb);
			binder.bind(request);
			
			String year=request.getParameter("copyyear");
			misFunctionsVb.setYear(year);
			if(request.getParameter("fromCopyAllocationSeq")!=null){
				String from=request.getParameter("fromCopyAllocationSeq");
				misFunctionsVb.setFromMgtRef(from);
			}
			if(request.getParameter("toCopyAllocationSeq") != null){
				String to=request.getParameter("toCopyAllocationSeq");
				misFunctionsVb.setToMgtRef(to);
			}
			String strRange=request.getParameter("strCopyRange");
			if("on".equalsIgnoreCase(strRange)){
				misFunctionsVb.setStrAll("R");
			}else{
				misFunctionsVb.setStrAll("A");
				misFunctionsVb.setFromMgtRef(null);
				misFunctionsVb.setToMgtRef(null);
			}
			 
			ExceptionCode exceptionCode = getMisFunctionsWb().copyRecord(misFunctionsVb);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add("CopyResult");
			exceptionCode.setActionType("Copy");
			MISFunctionsVb tmpMisFunctionsVb = (MISFunctionsVb)exceptionCode.getOtherInfo();
			String errorDesc = tmpMisFunctionsVb.getStrTableList();
			session.setAttribute("errorDesc", errorDesc);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView deleteResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MisFunctions");
			MISFunctionsVb misFunctionsVb = new MISFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, misFunctionsVb);
			binder.bind(request);
			
			
			String year=request.getParameter("deleteYear");
			misFunctionsVb.setYear(year);
			
			String from=request.getParameter("fromDeleteAllocationSeq");
			misFunctionsVb.setFromMgtRef(from);
			
			String to=request.getParameter("toDeleteAllocationSeq");
			misFunctionsVb.setToMgtRef(to);

			 String strRange=request.getParameter("strDeleteRange");
			 if("on".equalsIgnoreCase(strRange)){
				 misFunctionsVb.setStrAll("R");
			 }else{
				 misFunctionsVb.setStrAll("A");
			 }
			if(misFunctionsVb.getDeleteTableMode().equalsIgnoreCase("B")){
				misFunctionsVb.setBalMode("R");
			}else{
				misFunctionsVb.setBalMode("A");
				misFunctionsVb.setFromBal(null);
				misFunctionsVb.setToBal(null);
			}
			ExceptionCode exceptionCode = getMisFunctionsWb().deleteRecord(misFunctionsVb);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add("DeleteResult");
			exceptionCode.setActionType("Delete");
			MISFunctionsVb tmpMisFunctionsVb = (MISFunctionsVb)exceptionCode.getOtherInfo();
			String errorDesc = tmpMisFunctionsVb.getStrTableList();
			session.setAttribute("errorDesc", errorDesc);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public MISFunctionsWb getMisFunctionsWb() {
		return misFunctionsWb;
	}

	public void setMisFunctionsWb(MISFunctionsWb misFunctionsWb) {
		this.misFunctionsWb = misFunctionsWb;
	}
	public ModelAndView error(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MisFunctionsErrors");
			MISFunctionsVb misFunctionsVb=new MISFunctionsVb();
			ServletRequestDataBinder binder = createBinder(request, misFunctionsVb);
			String errorList = (String)session.getAttribute("errorDesc");
			binder.bind(request);
			modelAndView.addObject("errorList", errorList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

}
