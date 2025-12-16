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
import com.vision.vb.MrlAttributeLevelsVb;
import com.vision.vb.MrlAttributesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MrlAttributeLevelsWb;

public class MrlAttributeLevelsController extends MultiActionController{
	private MrlAttributeLevelsWb mrlAttributeLevelsWb; 
	List<MrlAttributesVb> mrlAttributeLevelList = new ArrayList<MrlAttributesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			mrlAttributeLevelList = genrateLiist(request, mrlAttributeLevelsVb);
			mrlAttributeLevelsVb.setMrlAttributesList(mrlAttributeLevelList);
			exceptionCode = getMrlAttributeLevelsWb().insertRecord(mrlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(mrlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("mrlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			mrlAttributeLevelList = genrateLiist(request, mrlAttributeLevelsVb);
			mrlAttributeLevelsVb.setMrlAttributesList(mrlAttributeLevelList);
			exceptionCode = getMrlAttributeLevelsWb().modifyRecord(mrlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(mrlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("mrlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			mrlAttributeLevelList = genrateLiist(request, mrlAttributeLevelsVb);
			mrlAttributeLevelsVb.setMrlAttributesList(mrlAttributeLevelList);
			exceptionCode = getMrlAttributeLevelsWb().deleteRecord(mrlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(mrlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("mrlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			mrlAttributeLevelList = genrateLiist(request, mrlAttributeLevelsVb);
			mrlAttributeLevelsVb.setMrlAttributesList(mrlAttributeLevelList);
			ExceptionCode exceptionCode = getMrlAttributeLevelsWb().reject(mrlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(mrlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("mrlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			mrlAttributeLevelList = genrateLiist(request, mrlAttributeLevelsVb);
			mrlAttributeLevelsVb.setMrlAttributesList(mrlAttributeLevelList);
			ExceptionCode exceptionCode = getMrlAttributeLevelsWb().approve(mrlAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(mrlAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("mrlAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("MrlAttributeLevelsPop1");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			MrlAttributesVb mrlAttributesVb = new MrlAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, mrlAttributesVb);
			binder1.bind(request);
			if(request.getParameter("attrRecordIndicator")!=null)
				mrlAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			ArrayList<MrlAttributesVb> list = new ArrayList<MrlAttributesVb>();
			list.add(mrlAttributesVb);
			mrlAttributeLevelsVb.setMrlAttributesList(list);
			List<MrlAttributeLevelsVb> queryList = getMrlAttributeLevelsWb().getQueryPopupResults(mrlAttributeLevelsVb);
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
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mrlAttributeLevelsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mrlAttributeLevelsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mrlAttributeLevelsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			MrlAttributesVb mrlAttributesVb=new MrlAttributesVb();
			ServletRequestDataBinder binder1 = createBinder(request, mrlAttributesVb);
			binder1.bind(request);
			ArrayList<MrlAttributesVb> list = new ArrayList<MrlAttributesVb>();
			
			if(request.getParameter("attrRecordIndicator")!=null)
				mrlAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			
			list.add(mrlAttributesVb);			
			mrlAttributeLevelsVb.setMrlAttributesList(list);
			ExceptionCode exceptionCode = getMrlAttributeLevelsWb().getQueryResults(mrlAttributeLevelsVb);
			request.getSession().setAttribute("ChildObject", mrlAttributesVb);
				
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
			modelAndView = new ModelAndView("MrlAttributeLevels");
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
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
			MrlAttributeLevelsVb mrlAttributeLevelsVb=new MrlAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributeLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlAttributeLevelsWb().reviewRecord(mrlAttributeLevelsVb);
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
			MrlAttributesVb mrlAttributesVb=new MrlAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, mrlAttributesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMrlAttributeLevelsWb().reviewForRecordMrlAttribute(mrlAttributesVb);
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
			modelAndView = new ModelAndView("MrlAttributeLevels");
			ArrayList arrayList = getMrlAttributeLevelsWb().getPageLoadValues();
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
	public List<MrlAttributesVb> genrateLiist(HttpServletRequest request, MrlAttributeLevelsVb vObjMain){
		List<MrlAttributesVb> list = new ArrayList<MrlAttributesVb>();
		MrlAttributesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MrlAttributesVb();
			vObject.setMrlAttributeLevel(vObjMain.getMrlAttributeLevel());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstMrlAttributeStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlAttributeStatus"+i)))
					vObject.setMrlAttrStatus(Integer.parseInt(request.getParameter("lstMrlAttributeStatus"+i)));

			if(request.getParameter("lstMrlAttrType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMrlAttrType"+i)))
					vObject.setMrlAttrType(Integer.parseInt(request.getParameter("lstMrlAttrType"+i)));
			
			if(request.getParameter("txtMrlAttribute"+i) != null)
				vObject.setMrlAttribute(request.getParameter("txtMrlAttribute"+i));
			
			if(request.getParameter("txtMrlAttrShortDesc"+i) != null)
				vObject.setMrlAttrShortDesc(request.getParameter("txtMrlAttrShortDesc"+i));
			
			if(request.getParameter("txtMrlAttrDescription"+i) != null)
				vObject.setMrlAttrDescription(request.getParameter("txtMrlAttrDescription"+i));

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
	public MrlAttributeLevelsWb getMrlAttributeLevelsWb() {
		return mrlAttributeLevelsWb;
	}
	public void setMrlAttributeLevelsWb(
			MrlAttributeLevelsWb mrlAttributeLevelsWb) {
		this.mrlAttributeLevelsWb = mrlAttributeLevelsWb;
	}

}
