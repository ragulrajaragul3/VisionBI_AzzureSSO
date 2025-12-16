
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
import com.vision.vb.LEBookVariablesVb;
import com.vision.vb.ReviewResultVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb. PeriodControlsVb;
import com.vision.wb. PeriodControlsWb;


public class PeriodControlsController extends MultiActionController {
	private  PeriodControlsWb periodControlsWb; 
	
	
	public PeriodControlsWb getPeriodControlsWb() {
		return periodControlsWb;
	}
	public void setPeriodControlsWb(PeriodControlsWb periodControlsWb) {
		this.periodControlsWb = periodControlsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().insertRecord( periodControlsVb);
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
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().modifyRecord( periodControlsVb);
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
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().deleteRecord( periodControlsVb);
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
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().reject( periodControlsVb);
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
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().approve( periodControlsVb);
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
			modelAndView = new ModelAndView("PeriodControlsPop1");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			List< PeriodControlsVb> queryList = getPeriodControlsWb().getQueryPopupResults( periodControlsVb);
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
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().getQueryResults( periodControlsVb);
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
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getPeriodControlsWb().reviewRecord( periodControlsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<PeriodControlsVb> list = null;
		try{
			modelAndView = new ModelAndView("PeriodControlsPop1");
			PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request, periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().bulkReject(genrateLiist(request), periodControlsVb);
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
		List<PeriodControlsVb> list = null;
		try{
			modelAndView = new ModelAndView("PeriodControlsPop1");
			PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request, periodControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPeriodControlsWb().bulkApprove(genrateLiist(request), periodControlsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<PeriodControlsVb> genrateLiist(HttpServletRequest request){
		List<PeriodControlsVb> list = new ArrayList<PeriodControlsVb>();
		PeriodControlsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new PeriodControlsVb();
			if(request.getParameter("txtYear"+i) != null)
				vObject.setYear(Integer.parseInt(request.getParameter("txtYear"+i)));
			if(request.getParameter("txtMonth"+i) != null)
				vObject.setMonth(Integer.parseInt(request.getParameter("txtMonth"+i)));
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
			modelAndView = new ModelAndView("PeriodControls");
			ArrayList arrayList = getPeriodControlsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("PeriodControls");
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			 PeriodControlsVb  periodControlsVb=new  PeriodControlsVb();
			ServletRequestDataBinder binder = createBinder(request,  periodControlsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("PeriodControls");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
