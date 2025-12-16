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
import com.vision.vb.NAICSCodesVb;
import com.vision.wb. NAICSCodesWb;


public class NAICSCodesController extends MultiActionController {
	private NAICSCodesWb naicsCodesWb; 
	
	public NAICSCodesWb getNaicsCodesWb() {
		return naicsCodesWb;
	}
	public void setNaicsCodesWb(NAICSCodesWb naicsCodesWb) {
		this.naicsCodesWb = naicsCodesWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().insertRecord(naicsCodesVb);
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
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().modifyRecord(naicsCodesVb);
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
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().deleteRecord(naicsCodesVb);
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
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().reject(naicsCodesVb);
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
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().approve(naicsCodesVb);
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
			modelAndView = new ModelAndView("NAICSCodesPop1");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			List<NAICSCodesVb> queryList = getNaicsCodesWb().getQueryPopupResults(naicsCodesVb);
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
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().getQueryResults(naicsCodesVb);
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
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getNaicsCodesWb().reviewRecord(naicsCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<NAICSCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("NAICSCodesPop1");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().bulkReject(genrateLiist(request), naicsCodesVb);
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
		List<NAICSCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("NAICSCodesPop1");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getNaicsCodesWb().bulkApprove(genrateLiist(request), naicsCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<NAICSCodesVb> genrateLiist(HttpServletRequest request){
		List<NAICSCodesVb> list = new ArrayList<NAICSCodesVb>();
		NAICSCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new NAICSCodesVb();
			if(request.getParameter("txtNAICSCode"+i) != null)
				vObject.setNaicsCode(request.getParameter("txtNAICSCode"+i));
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
			modelAndView = new ModelAndView("NAICSCodes");
			ArrayList arrayList = getNaicsCodesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("NAICSCodes");
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			NAICSCodesVb naicsCodesVb=new NAICSCodesVb();
			ServletRequestDataBinder binder = createBinder(request, naicsCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("NAICSCodes");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
