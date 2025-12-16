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


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.ForecastInputControlsVb;
import com.vision.wb.ForecastInputControlsWb;


public class ForecastInputControlsController extends MultiActionController {
	private ForecastInputControlsWb forecastInputControlsWb; 
	
	
	public ForecastInputControlsWb getForecastInputControlsWb() {
		return forecastInputControlsWb;
	}
	public void setForecastInputControlsWb(
			ForecastInputControlsWb forecastInputControlsWb) {
		this.forecastInputControlsWb = forecastInputControlsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().insertRecord(forecastInputControlsVb);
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().modifyRecord(forecastInputControlsVb);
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().deleteRecord(forecastInputControlsVb);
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().reject(forecastInputControlsVb);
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().approve(forecastInputControlsVb);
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
			modelAndView = new ModelAndView("ForecastInputControlsPop1");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			List<ForecastInputControlsVb> queryList = getForecastInputControlsWb().getQueryPopupResults(forecastInputControlsVb);
			arrListLocal.add(getForecastInputControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
			arrListLocal.add(queryList);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().getQueryResults(forecastInputControlsVb);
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
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getForecastInputControlsWb().reviewRecord(forecastInputControlsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ForecastInputControlsVb> list = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("ForecastInputControlsPop1");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().bulkReject(genrateLiist(request), forecastInputControlsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			arrListLocal.add(getForecastInputControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));			
			exceptionCode.setResponse(arrListLocal);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ForecastInputControlsVb> list = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			modelAndView = new ModelAndView("ForecastInputControlsPop1");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getForecastInputControlsWb().bulkApprove(genrateLiist(request), forecastInputControlsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			arrListLocal.add(getForecastInputControlsWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));			
			exceptionCode.setResponse(arrListLocal);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ForecastInputControlsVb> genrateLiist(HttpServletRequest request){
		List<ForecastInputControlsVb> list = new ArrayList<ForecastInputControlsVb>();
		ForecastInputControlsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ForecastInputControlsVb();
			if(request.getParameter("txtYear"+i) != null)
				vObject.setYear(request.getParameter("txtYear"+i));
				if(request.getParameter("lstDataSource"+i) != null)
					vObject.setDataSource(request.getParameter("lstDataSource"+i));
				if(request.getParameter("lstEarliestMonth"+i) != null)
					vObject.setEarliestMonth(request.getParameter("lstEarliestMonth"+i));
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ArrayList arrayList = getForecastInputControlsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ForecastInputControls");
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ForecastInputControlsVb forecastInputControlsVb=new ForecastInputControlsVb();
			ServletRequestDataBinder binder = createBinder(request, forecastInputControlsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ForecastInputControls");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
