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
import com.vision.util.CommonUtils;
import com.vision.vb.FrlAttributeLevelsVb;
import com.vision.vb.FrlAttributesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.FrlAttributeLevelsWb;

public class FrlAttributeLevelsController extends MultiActionController{
	private FrlAttributeLevelsWb frlAttributeLevelsWb; 
	List<FrlAttributesVb> frlAttributeLevelList = new ArrayList<FrlAttributesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			frlAttributeLevelList = genrateLiist(request, frlAttributeLevelsVb);
			frlAttributeLevelsVb.setFrlAttributesList(frlAttributeLevelList);
			exceptionCode = getFrlAttributeLevelsWb().insertRecord(frlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(frlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("frlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
			}
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			frlAttributeLevelList = genrateLiist(request, frlAttributeLevelsVb);
			frlAttributeLevelsVb.setFrlAttributesList(frlAttributeLevelList);
			exceptionCode = getFrlAttributeLevelsWb().modifyRecord(frlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(frlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("frlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
			}
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			frlAttributeLevelList = genrateLiist(request, frlAttributeLevelsVb);
			frlAttributeLevelsVb.setFrlAttributesList(frlAttributeLevelList);
			exceptionCode = getFrlAttributeLevelsWb().deleteRecord(frlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(frlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("frlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
			}
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			frlAttributeLevelList = genrateLiist(request, frlAttributeLevelsVb);
			frlAttributeLevelsVb.setFrlAttributesList(frlAttributeLevelList);
			ExceptionCode exceptionCode = getFrlAttributeLevelsWb().reject(frlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(frlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("frlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
			}
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			frlAttributeLevelList = genrateLiist(request, frlAttributeLevelsVb);
			frlAttributeLevelsVb.setFrlAttributesList(frlAttributeLevelList);
			ExceptionCode exceptionCode = getFrlAttributeLevelsWb().approve(frlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(frlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("frlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
			}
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
			modelAndView = new ModelAndView("FrlAttributeLevelsPop1");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			FrlAttributesVb frlAttributesVb = new FrlAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, frlAttributesVb);
			binder1.bind(request);
			if(request.getParameter("attrRecordIndicator")!=null)
				frlAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			ArrayList<FrlAttributesVb> list = new ArrayList<FrlAttributesVb>();
			list.add(frlAttributesVb);
			frlAttributeLevelsVb.setFrlAttributesList(list);
			List<FrlAttributeLevelsVb> queryList = getFrlAttributeLevelsWb().getQueryPopupResults(frlAttributeLevelsVb);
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
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				frlAttributeLevelsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					frlAttributeLevelsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				frlAttributeLevelsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			FrlAttributesVb frlAttributesVb=new FrlAttributesVb();
			ServletRequestDataBinder binder1 = createBinder(request, frlAttributesVb);
			binder1.bind(request);
			ArrayList<FrlAttributesVb> list = new ArrayList<FrlAttributesVb>();
			
			if(request.getParameter("attrRecordIndicator")!=null)
				frlAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			
			list.add(frlAttributesVb);			
			frlAttributeLevelsVb.setFrlAttributesList(list);
			ExceptionCode exceptionCode = getFrlAttributeLevelsWb().getQueryResults(frlAttributeLevelsVb);
			request.getSession().setAttribute("ChildObject", frlAttributesVb);
				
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
			modelAndView = new ModelAndView("FrlAttributeLevels");
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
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
			FrlAttributeLevelsVb frlAttributeLevelsVb=new FrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributeLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlAttributeLevelsWb().reviewRecord(frlAttributeLevelsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			FrlAttributesVb frlAttributesVb=new FrlAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, frlAttributesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getFrlAttributeLevelsWb().reviewForRecordFrlAttribute(frlAttributesVb);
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
			modelAndView = new ModelAndView("FrlAttributeLevels");
			ArrayList arrayList = getFrlAttributeLevelsWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);			
			
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			request.getSession().removeAttribute("ChildObject");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<FrlAttributesVb> genrateLiist(HttpServletRequest request, FrlAttributeLevelsVb vObjMain){
		List<FrlAttributesVb> list = new ArrayList<FrlAttributesVb>();
		FrlAttributesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new FrlAttributesVb();
			vObject.setFrlAttributeLevel(vObjMain.getFrlAttributeLevel());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstFrlAttributeStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFrlAttributeStatus"+i)))
					vObject.setFrlAttrStatus(Integer.parseInt(request.getParameter("lstFrlAttributeStatus"+i)));

			if(request.getParameter("lstFrlAttrType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstFrlAttrType"+i)))
					vObject.setFrlAttrType(Integer.parseInt(request.getParameter("lstFrlAttrType"+i)));
			
			if(request.getParameter("txtFrlAttribute"+i) != null)
				vObject.setFrlAttribute(request.getParameter("txtFrlAttribute"+i));
			
			if(request.getParameter("txtFrlAttrShortDesc"+i) != null)
				vObject.setFrlAttrShortDesc(request.getParameter("txtFrlAttrShortDesc"+i));
			
			if(request.getParameter("txtFrlAttrDescription"+i) != null)
				vObject.setFrlAttrDescription(request.getParameter("txtFrlAttrDescription"+i));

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
	public FrlAttributeLevelsWb getFrlAttributeLevelsWb() {
		return frlAttributeLevelsWb;
	}
	public void setFrlAttributeLevelsWb(
			FrlAttributeLevelsWb frlAttributeLevelsWb) {
		this.frlAttributeLevelsWb = frlAttributeLevelsWb;
	}

}
