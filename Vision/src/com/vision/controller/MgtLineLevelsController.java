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
import com.vision.vb.MgtLineLevelsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MgtLineLevelsWb;

public class MgtLineLevelsController extends MultiActionController {
	private MgtLineLevelsWb mgtLineLevelsWb;
	public MgtLineLevelsWb getMgtLineLevelsWb() {
		return mgtLineLevelsWb;
	}
	public void setMgtLineLevelsWb(MgtLineLevelsWb mgtLineLevelsWb) {
		this.mgtLineLevelsWb = mgtLineLevelsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().insertRecord(mgtLineLevelsVb);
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
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().modifyRecord(mgtLineLevelsVb);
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
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().deleteRecord(mgtLineLevelsVb);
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
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().reject(mgtLineLevelsVb);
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
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().approve(mgtLineLevelsVb);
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
			modelAndView = new ModelAndView("MgtLineLevelsPop1");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			List<MgtLineLevelsVb> queryList = getMgtLineLevelsWb().getQueryPopupResults(mgtLineLevelsVb);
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
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().getQueryResults(mgtLineLevelsVb);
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
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtLineLevelsWb().reviewRecord(mgtLineLevelsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<MgtLineLevelsVb> list = null;
		try{
			modelAndView = new ModelAndView("MgtLineLevelsPop1");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().bulkReject(genrateLiist(request), mgtLineLevelsVb);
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
		List<MgtLineLevelsVb> list = null;
		try{
			modelAndView = new ModelAndView("MgtLineLevelsPop1");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getMgtLineLevelsWb().bulkApprove(genrateLiist(request), mgtLineLevelsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<MgtLineLevelsVb> genrateLiist(HttpServletRequest request){
		List<MgtLineLevelsVb> list = new ArrayList<MgtLineLevelsVb>();
		MgtLineLevelsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new MgtLineLevelsVb();
			if(request.getParameter("txtMgtLineLevel"+i) != null)
				vObject.setMgtLineLevel(request.getParameter("txtMgtLineLevel"+i));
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
			modelAndView = new ModelAndView("MgtLineLevels");
			ArrayList arrayList = getMgtLineLevelsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("MgtLineLevels");
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			MgtLineLevelsVb mgtLineLevelsVb=new MgtLineLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLineLevelsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("MgtLineLevels");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}