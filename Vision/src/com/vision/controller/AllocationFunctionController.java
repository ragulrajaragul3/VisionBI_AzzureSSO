package com.vision.controller;


import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.AllocationFunctionVb;
import com.vision.wb.AllocationFunctionWb;


public class AllocationFunctionController extends MultiActionController {
	private AllocationFunctionWb allocationFunctionWb; 

	public AllocationFunctionWb getAllocationFunctionWb() {
		return allocationFunctionWb;
	}
	public void setAllocationFunctionWb(AllocationFunctionWb allocationFunctionWb) {
		this.allocationFunctionWb = allocationFunctionWb;
	}
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AllocationFunction");
			ArrayList arrayList = getAllocationFunctionWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("AllocationFunction");
			AllocationFunctionVb allocationFunctionVb=new AllocationFunctionVb();
			ServletRequestDataBinder binder = createBinder(request, allocationFunctionVb);
			binder.bind(request);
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
			modelAndView = new ModelAndView("AllocationFunction");
			AllocationFunctionVb allocationFunctionVb=new AllocationFunctionVb();
			ServletRequestDataBinder binder = createBinder(request, allocationFunctionVb);
			binder.bind(request);
			if(allocationFunctionVb.getStrRange().equalsIgnoreCase("on")){
				allocationFunctionVb.setStrAll("R");
			}else{
				allocationFunctionVb.setStrAll("A");
			}
			ExceptionCode exceptionCode = getAllocationFunctionWb().moveRecord(allocationFunctionVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add("MoveResult");
			exceptionCode.setActionType("Move");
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
			modelAndView = new ModelAndView("AllocationFunction");
			AllocationFunctionVb allocationFunctionVb=new AllocationFunctionVb();
			ServletRequestDataBinder binder = createBinder(request, allocationFunctionVb);
			binder.bind(request);
			
			
			String year=request.getParameter("deleteYear");
				allocationFunctionVb.setYear(year);
			
			String from=request.getParameter("fromDeleteAllocationSeq");
				allocationFunctionVb.setFromAllocationSeq(from);
			
			String to=request.getParameter("toDeleteAllocationSeq");
				allocationFunctionVb.setToAllocationSeq(to);

			 String strRange=request.getParameter("strDeleteRange");
			 if("on".equalsIgnoreCase(strRange)){
				allocationFunctionVb.setStrAll("R");
			 }else{
				allocationFunctionVb.setStrAll("A");
			 }

			String strTableList= "";

			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationDataSets()))
				strTableList = strTableList + "ALLOCATION_DATA_SETS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationProduct()))
				strTableList = strTableList + "ALLOCATION_PRODUCTS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationVariableKeys()))
				strTableList = strTableList + "ALLOCATION_VARIABLE_KEYS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationVarKeysOUCs()))
				strTableList = strTableList + "ALLOCATION_VAR_KEY_OUCS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationVarKeysProd()))
				strTableList = strTableList + "ALLOCATION_VAR_KEY_PROD,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationKeys()))
				strTableList = strTableList + "ALLOCATION_KEYS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationLink()))
				strTableList = strTableList + "ALLOCATION_LINES,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationFixedAmmounts()))
				strTableList = strTableList + "ALLOCATION_FIXED_AMOUNTS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationOUC()))
				strTableList = strTableList + "ALLOCATION_OUCS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationSbus()))
				strTableList = strTableList + "ALLOCATION_SBUS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationVarKeySbus()))
				strTableList = strTableList + "ALLOCATION_VAR_KEY_SBUS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationUnitCost()))
				strTableList = strTableList + "ALLOCATION_UNIT_COSTS,";
			if("on".equalsIgnoreCase(allocationFunctionVb.getChkAllocationControls()))
				strTableList = strTableList + "ALLOCATION_CONTROLS,";
			strTableList =strTableList.substring(0,(strTableList.length()-1));
			allocationFunctionVb.setStrTableList(strTableList); 
			
			ExceptionCode exceptionCode = getAllocationFunctionWb().deleteRecord(allocationFunctionVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add("DeleteResult");
			exceptionCode.setActionType("Delete");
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
			modelAndView = new ModelAndView("AllocationFunction");
			AllocationFunctionVb allocationFunctionVb=new AllocationFunctionVb();
			ServletRequestDataBinder binder = createBinder(request, allocationFunctionVb);
			binder.bind(request);
			
			String year=request.getParameter("copyyear");
				allocationFunctionVb.setYear(year);
			
			String from=request.getParameter("fromCopyAllocationSeq");
				allocationFunctionVb.setFromAllocationSeq(from);
			
			String to=request.getParameter("toCopyAllocationSeq");
				allocationFunctionVb.setToAllocationSeq(to);

			String dataSource=request.getParameter("copydataSource");
				allocationFunctionVb.setDataSource(dataSource);

			String strRange=request.getParameter("strCopyRange");
			 if("on".equalsIgnoreCase(strRange)){
				allocationFunctionVb.setStrAll("R");
			 }else{
				allocationFunctionVb.setStrAll("A");
			 }
			 
			ExceptionCode exceptionCode = getAllocationFunctionWb().copyRecord(allocationFunctionVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			arrListLocal.add("CopyResult");
			exceptionCode.setActionType("Copy");
			modelAndView.addObject("ExceptionCode", exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

}
