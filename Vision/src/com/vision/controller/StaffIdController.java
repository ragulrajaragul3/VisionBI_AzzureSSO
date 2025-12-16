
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

import com.vision.vb.StaffIdVb;
import com.vision.wb.StaffIdWb;


public class  StaffIdController extends MultiActionController {
	private StaffIdWb staffIdWb; 
	
	public StaffIdWb getStaffIdWb() {
		return staffIdWb;
	}
	public void setStaffIdWb(StaffIdWb staffIdWb) {
		this.staffIdWb = staffIdWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().insertRecord(staffIdVb);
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
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().modifyRecord(staffIdVb);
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
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().deleteRecord(staffIdVb);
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
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().reject(staffIdVb);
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
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().approve(staffIdVb);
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
			modelAndView = new ModelAndView("StaffIdPop1");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			List<StaffIdVb> queryList = getStaffIdWb().getQueryPopupResults(staffIdVb);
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
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().getQueryResults(staffIdVb);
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
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getStaffIdWb().reviewRecord(staffIdVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<StaffIdVb> list = null;
		try{
			modelAndView = new ModelAndView("StaffIdPop1");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().bulkReject(genrateLiist(request), staffIdVb);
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
		List<StaffIdVb> list = null;
		try{
			modelAndView = new ModelAndView("StaffIdPop1");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getStaffIdWb().bulkApprove(genrateLiist(request), staffIdVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<StaffIdVb> genrateLiist(HttpServletRequest request){
		List<StaffIdVb> list = new ArrayList<StaffIdVb>();
		StaffIdVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new StaffIdVb();
			if(request.getParameter("txtStaffId"+i) != null)
				vObject.setStaffId(request.getParameter("txtStaffId"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("htxtStaffName"+i) != null)
				vObject.setStaffName(request.getParameter("htxtStaffName"+i));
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
			modelAndView = new ModelAndView("StaffId");
			ArrayList arrayList = getStaffIdWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("StaffId");
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			StaffIdVb staffIdVb=new StaffIdVb();
			ServletRequestDataBinder binder = createBinder(request, staffIdVb);
			binder.bind(request);
			modelAndView = new ModelAndView("StaffId");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
