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
import com.vision.vb.ErrorCodesVb;
import com.vision.wb.ErrorCodesWb;


public class ErrorCodesController extends MultiActionController {
	private ErrorCodesWb errorCodesWb; 
	public ErrorCodesWb getErrorCodesWb() {
		return errorCodesWb;
	}
	public void setErrorCodesWb(ErrorCodesWb errorCodesWb) {
		this.errorCodesWb = errorCodesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().insertRecord(errorCodesVb);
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
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().modifyRecord(errorCodesVb);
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
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().deleteRecord(errorCodesVb);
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
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().reject(errorCodesVb);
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
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().approve(errorCodesVb);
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
			modelAndView = new ModelAndView("ErrorCodesPop1");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			List<ErrorCodesVb> queryList = getErrorCodesWb().getQueryPopupResults(errorCodesVb);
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
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().getQueryResults(errorCodesVb);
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
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getErrorCodesWb().reviewRecord(errorCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ErrorCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("ErrorCodesPop1");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().bulkReject(genrateLiist(request), errorCodesVb);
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
		List<ErrorCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("ErrorCodesPop1");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getErrorCodesWb().bulkApprove(genrateLiist(request), errorCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ErrorCodesVb> genrateLiist(HttpServletRequest request){
		List<ErrorCodesVb> list = new ArrayList<ErrorCodesVb>();
		ErrorCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ErrorCodesVb();
			if(request.getParameter("txtErrorCodes"+i) != null)
				vObject.setErrorCode(request.getParameter("txtErrorCodes"+i));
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
			modelAndView = new ModelAndView("ErrorCodes");
			ArrayList arrayList = getErrorCodesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ErrorCodes");
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ErrorCodesVb errorCodesVb=new ErrorCodesVb();
			ServletRequestDataBinder binder = createBinder(request, errorCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ErrorCodes");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
