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
import com.vision.util.ValidationUtil;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.CustomerAttributesWb;
import com.vision.wb.LossEventCatWb;
import com.vision.vb.LossEventCatVb;

public class LossEventCatController extends MultiActionController{
	
	private LossEventCatWb lossEventCatWb;
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<LossEventCatVb> menuDataList = new ArrayList<LossEventCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatWb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventCatVb);
			exceptionCode.setOtherInfo(lossEventCatVb);
			ExceptionCode exceptionCode1 = getLossEventCatWb().insertRecord(exceptionCode, menuDataList);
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
		List<LossEventCatVb> menuDataList = new ArrayList<LossEventCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventCatVb);
			exceptionCode.setOtherInfo(lossEventCatVb);
			ExceptionCode exceptionCode1 = getLossEventCatWb().modifyRecord(exceptionCode, menuDataList);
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
		List<LossEventCatVb> menuDataList = new ArrayList<LossEventCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventCatVb);
			exceptionCode.setOtherInfo(lossEventCatVb);
			ExceptionCode exceptionCode1 = getLossEventCatWb().deleteRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<LossEventCatVb> menuDataList = new ArrayList<LossEventCatVb>();
		try{
			
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventCatVb);
			ExceptionCode exceptionCode = getLossEventCatWb().bulkReject(menuDataList, lossEventCatVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<LossEventCatVb> menuDataList = new ArrayList<LossEventCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventCatVb);
			ExceptionCode exceptionCode = getLossEventCatWb().bulkApprove(menuDataList, lossEventCatVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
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
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLossEventCatWb().getQueryResults(lossEventCatVb);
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
			modelAndView = new ModelAndView("LossEventCategory");
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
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
			LossEventCatVb lossEventCatVb=new LossEventCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventCatVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLossEventCatWb().reviewRecord(lossEventCatVb);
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
			modelAndView = new ModelAndView("LossEventCategory");
			ArrayList arrayList = getLossEventCatWb().getPageLoadValues();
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
	public List<LossEventCatVb> genrateLiist(HttpServletRequest request, LossEventCatVb vObjMain){
		List<LossEventCatVb> list = new ArrayList<LossEventCatVb>();
		LossEventCatVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new LossEventCatVb();

			if(ValidationUtil.isValid(request.getParameter("txtId"+i)))
				vObject.setId(Integer.parseInt(request.getParameter("txtId"+i)));
			
			if(request.getParameter("txtTitle"+i) != null)
				vObject.setTitle(request.getParameter("txtTitle"+i));
			
			if(request.getParameter("txtShortCode"+i) != null)
				vObject.setShortCode(request.getParameter("txtShortCode"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("txtMinAmount"+i) != null)
				vObject.setMinAmount(request.getParameter("txtMinAmount"+i));
			vObject.setMinAmount(vObject.getMinAmount().replaceAll(",", ""));
			
			if(request.getParameter("txtMaxAmount"+i) != null)
				vObject.setMaxAmount(request.getParameter("txtMaxAmount"+i));
			vObject.setMaxAmount(vObject.getMaxAmount().replaceAll(",", ""));
			
			if(request.getParameter("txtMinNoOfEvents"+i) != null)
				vObject.setMinNoOfEvents(request.getParameter("txtMinNoOfEvents"+i));
			
			if(request.getParameter("txtMaxNoOfEvents"+i) != null)
				vObject.setMaxNoOfEvents(request.getParameter("txtMaxNoOfEvents"+i));
			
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

			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			

			if(request.getParameter("lstStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstStatus"+i)))
					vObject.setStatus(Integer.parseInt(request.getParameter("lstStatus"+i)));

			list.add(vObject);
		}
		return list;
	}
	public LossEventCatWb getLossEventCatWb() {
		return lossEventCatWb;
	}
	public void setLossEventCatWb(LossEventCatWb lossEventCatWb) {
		this.lossEventCatWb = lossEventCatWb;
	}
	
	
}
