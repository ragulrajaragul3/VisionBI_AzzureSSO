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
import com.vision.vb.LEBookVariablesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.LeBookVariablesWb;

public class LeBookVariablesController extends MultiActionController{
	private LeBookVariablesWb leBookVariablesWb;
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<LEBookVariablesVb> leBookVariablesList = new ArrayList<LEBookVariablesVb>();
		try{
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			leBookVariablesList = genrateLiist(request, leBookVariablesVb);
			exceptionCode.setOtherInfo(leBookVariablesVb);
			ExceptionCode exceptionCode1 = getLeBookVariablesWb().insertRecord(exceptionCode, leBookVariablesList);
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
		List<LEBookVariablesVb> leBookVariablesList = new ArrayList<LEBookVariablesVb>();
		try{
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			leBookVariablesList = genrateLiist(request, leBookVariablesVb);
			exceptionCode.setOtherInfo(leBookVariablesVb);
			ExceptionCode exceptionCode1 = getLeBookVariablesWb().modifyRecord(exceptionCode, leBookVariablesList);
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
		List<LEBookVariablesVb> leBookVariablesList = new ArrayList<LEBookVariablesVb>();
		try{
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			leBookVariablesList = genrateLiist(request, leBookVariablesVb);
			exceptionCode.setOtherInfo(leBookVariablesVb);
			ExceptionCode exceptionCode1 = getLeBookVariablesWb().deleteRecord(exceptionCode, leBookVariablesList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<LEBookVariablesVb> leBookVariablesList = new ArrayList<LEBookVariablesVb>();
		try{
			
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			leBookVariablesList = genrateLiist(request, leBookVariablesVb);
			ExceptionCode exceptionCode = getLeBookVariablesWb().bulkReject(leBookVariablesList, leBookVariablesVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<LEBookVariablesVb> leBookVariablesList = new ArrayList<LEBookVariablesVb>();
		try{
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			leBookVariablesList = genrateLiist(request, leBookVariablesVb);
			ExceptionCode exceptionCode = getLeBookVariablesWb().bulkApprove(leBookVariablesList, leBookVariablesVb);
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
			modelAndView = new ModelAndView("LeBookVariablesPop1");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",leBookVariablesVb);
			List<LEBookVariablesVb> queryList = getLeBookVariablesWb().getQueryPopupResults(leBookVariablesVb);
			arrListLocal.add(getLeBookVariablesWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(176));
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
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLeBookVariablesWb().getQueryResults(leBookVariablesVb);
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
			modelAndView = new ModelAndView("LeBookVariables");
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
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
			LEBookVariablesVb leBookVariablesVb=new LEBookVariablesVb();
			ServletRequestDataBinder binder = createBinder(request, leBookVariablesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLeBookVariablesWb().reviewRecord(leBookVariablesVb);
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
			modelAndView = new ModelAndView("LeBookVariables");
			ArrayList arrayList = getLeBookVariablesWb().getPageLoadValues();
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
	public List<LEBookVariablesVb> genrateLiist(HttpServletRequest request, LEBookVariablesVb vObjMain){
		List<LEBookVariablesVb> list = new ArrayList<LEBookVariablesVb>();
		LEBookVariablesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new LEBookVariablesVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setYear(vObjMain.getYear());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstLevStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstLevStatus"+i)))
					vObject.setLevStatus(Integer.parseInt(request.getParameter("lstLevStatus"+i)));

			if(request.getParameter("txtMonth"+i) != null)
				vObject.setMonth(request.getParameter("txtMonth"+i));
			
			if(request.getParameter("txtLastBusinessDate"+i) != null)
				vObject.setLastBusinessDate(request.getParameter("txtLastBusinessDate"+i));
			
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
	public LeBookVariablesWb getLeBookVariablesWb() {
		return leBookVariablesWb;
	}
	public void setLeBookVariablesWb(LeBookVariablesWb leBookVariablesWb) {
		this.leBookVariablesWb = leBookVariablesWb;
	}
}
