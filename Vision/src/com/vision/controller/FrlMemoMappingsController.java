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
import com.vision.vb.AccountOfficersVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.FrlMemoMappingsVb;
import com.vision.wb.FrlMemoMappingsWb;


public class FrlMemoMappingsController extends MultiActionController {
	private FrlMemoMappingsWb frlMemoMappingsWb; 
	
	public FrlMemoMappingsWb getFrlMemoMappingsWb() {
		return frlMemoMappingsWb;
	}
	public void setFrlMemoMappingsWb(FrlMemoMappingsWb frlMemoMappingsWb) {
		this.frlMemoMappingsWb = frlMemoMappingsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().insertRecord(frlMemoMappingsVb);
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().modifyRecord(frlMemoMappingsVb);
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().deleteRecord(frlMemoMappingsVb);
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().reject(frlMemoMappingsVb);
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().approve(frlMemoMappingsVb);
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
			modelAndView = new ModelAndView("FrlMemoMappingsPop1");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			List<FrlMemoMappingsVb> queryList = getFrlMemoMappingsWb().getQueryPopupResults(frlMemoMappingsVb);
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().getQueryResults(frlMemoMappingsVb);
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
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlMemoMappingsWb().reviewRecord(frlMemoMappingsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<FrlMemoMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("FrlMemoMappingsPop1");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().bulkReject(genrateLiist(request), frlMemoMappingsVb);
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
		List<FrlMemoMappingsVb> list = null;
		try{
			modelAndView = new ModelAndView("FrlMemoMappingsPop1");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getFrlMemoMappingsWb().bulkApprove(genrateLiist(request), frlMemoMappingsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<FrlMemoMappingsVb> genrateLiist(HttpServletRequest request){
		List<FrlMemoMappingsVb> list = new ArrayList<FrlMemoMappingsVb>();
		FrlMemoMappingsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new FrlMemoMappingsVb();
			if(request.getParameter("txtFrlLine"+i) != null)
				vObject.setFrlLine(request.getParameter("txtFrlLine"+i));
			if(request.getParameter("txtMappingSequence"+i) != null)
				vObject.setMappingSequence(request.getParameter("txtMappingSequence"+i));
			if(request.getParameter("lstBalType"+i) != null)
				vObject.setBalType(Integer.parseInt(request.getParameter("lstBalType"+i)));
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			ArrayList arrayList = getFrlMemoMappingsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("FrlMemoMappings");
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			FrlMemoMappingsVb frlMemoMappingsVb=new FrlMemoMappingsVb();
			ServletRequestDataBinder binder = createBinder(request, frlMemoMappingsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("FrlMemoMappings");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
