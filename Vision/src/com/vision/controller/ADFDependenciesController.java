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
import com.vision.vb.ADFDependenciesVb;
import com.vision.wb.ADFDependenciesWb;


public class ADFDependenciesController extends MultiActionController {
	private ADFDependenciesWb adfDependenciesWb; 
	public ADFDependenciesWb getAdfDependenciesWb() {
		return adfDependenciesWb;
	}
	public void setAdfDependenciesWb(ADFDependenciesWb adfDependenciesWb) {
		this.adfDependenciesWb = adfDependenciesWb;
	}
	/*public ADFDependenciesWb getAdfDependenciesWb() {
		return adfDependenciesWb;
	}
	public void setADFDependenciesWb(ADFDependenciesWb adfDependenciesWb) {
		this.adfDependenciesWb = adfDependenciesWb;
	}*/
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().insertRecord(adfDependenciesVb);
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
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().modifyRecord(adfDependenciesVb);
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
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().deleteRecord(adfDependenciesVb);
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
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().reject(adfDependenciesVb);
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
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().approve(adfDependenciesVb);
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
			modelAndView = new ModelAndView("ADFDependenciesPop1");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			List<ADFDependenciesVb> queryList = getAdfDependenciesWb().getQueryPopupResults(adfDependenciesVb);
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
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().getQueryResults(adfDependenciesVb);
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
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getAdfDependenciesWb().reviewRecord(adfDependenciesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ADFDependenciesVb> list = null;
		try{
			modelAndView = new ModelAndView("ADFDependenciesPop1");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().bulkReject(genrateLiist(request), adfDependenciesVb);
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
		List<ADFDependenciesVb> list = null;
		try{
			modelAndView = new ModelAndView("ADFDependenciesPop1");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAdfDependenciesWb().bulkApprove(genrateLiist(request), adfDependenciesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ADFDependenciesVb> genrateLiist(HttpServletRequest request){
		List<ADFDependenciesVb> list = new ArrayList<ADFDependenciesVb>();
		ADFDependenciesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
 		for(int i = 1; i<recordCount; i++){
 			vObject = new ADFDependenciesVb();
 			if(request.getParameter("txtTemplateName"+i) != null)
				vObject.setTemplateName(request.getParameter("txtTemplateName"+i));
 			if(request.getParameter("txtDependentTemplate"+i) != null)
				vObject.setDependentTemplate(request.getParameter("txtDependentTemplate"+i));
			/*if(request.getParameter("lstRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));*/
			
			if(!"null".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)) || request.getParameter("lstRecordIndicator"+i)!= null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			
			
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
			modelAndView = new ModelAndView("ADFDependencies");
			ArrayList arrayList = getAdfDependenciesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ADFDependencies");
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ADFDependenciesVb adfDependenciesVb=new ADFDependenciesVb();
			ServletRequestDataBinder binder = createBinder(request, adfDependenciesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ADFDependencies");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
