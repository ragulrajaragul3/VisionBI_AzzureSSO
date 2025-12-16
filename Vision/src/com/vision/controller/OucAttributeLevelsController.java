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
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucAttributesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.OucAttributeLevelsWb;
public class OucAttributeLevelsController extends MultiActionController{
	private OucAttributeLevelsWb oucAttributeLevelsWb; 
	
	
	public OucAttributeLevelsWb getOucAttributeLevelsWb() {
		return oucAttributeLevelsWb;
	}
	public void setOucAttributeLevelsWb(OucAttributeLevelsWb oucAttributeLevelsWb) {
		this.oucAttributeLevelsWb = oucAttributeLevelsWb;
	}
	List<OucAttributesVb> oucAttributeLevelList = new ArrayList<OucAttributesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			oucAttributeLevelList = genrateLiist(request, oucAttributeLevelsVb);
			oucAttributeLevelsVb.setOucAttributesList(oucAttributeLevelList);
			exceptionCode = getOucAttributeLevelsWb().insertRecord(oucAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(oucAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("oucAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			oucAttributeLevelList = genrateLiist(request, oucAttributeLevelsVb);
			oucAttributeLevelsVb.setOucAttributesList(oucAttributeLevelList);
			exceptionCode = getOucAttributeLevelsWb().modifyRecord(oucAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(oucAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("oucAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			oucAttributeLevelList = genrateLiist(request, oucAttributeLevelsVb);
			oucAttributeLevelsVb.setOucAttributesList(oucAttributeLevelList);
			exceptionCode = getOucAttributeLevelsWb().deleteRecord(oucAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(oucAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("oucAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			oucAttributeLevelList = genrateLiist(request, oucAttributeLevelsVb);
			oucAttributeLevelsVb.setOucAttributesList(oucAttributeLevelList);
			ExceptionCode exceptionCode = getOucAttributeLevelsWb().reject(oucAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(oucAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("oucAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			oucAttributeLevelList = genrateLiist(request, oucAttributeLevelsVb);
			oucAttributeLevelsVb.setOucAttributesList(oucAttributeLevelList);
			ExceptionCode exceptionCode = getOucAttributeLevelsWb().approve(oucAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(oucAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("oucAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("OucAttributeLevelsPop1");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			OucAttributesVb oucAttributesVb = new OucAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, oucAttributesVb);
			binder1.bind(request);
			if(request.getParameter("attrRecordIndicator")!=null)
				oucAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			ArrayList<OucAttributesVb> list = new ArrayList<OucAttributesVb>();
			list.add(oucAttributesVb);
			oucAttributeLevelsVb.setOucAttributesList(list);
			List<OucAttributeLevelsVb> queryList = getOucAttributeLevelsWb().getQueryPopupResults(oucAttributeLevelsVb);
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
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				oucAttributeLevelsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					oucAttributeLevelsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				oucAttributeLevelsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			OucAttributesVb oucAttributesVb=new OucAttributesVb();
			ServletRequestDataBinder binder1 = createBinder(request, oucAttributesVb);
			binder1.bind(request);
			ArrayList<OucAttributesVb> list = new ArrayList<OucAttributesVb>();
			
			if(request.getParameter("attrRecordIndicator")!=null)
				oucAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			
			list.add(oucAttributesVb);			
			oucAttributeLevelsVb.setOucAttributesList(list);
			ExceptionCode exceptionCode = getOucAttributeLevelsWb().getQueryResults(oucAttributeLevelsVb);
			request.getSession().setAttribute("ChildObject", oucAttributesVb);
				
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
			modelAndView = new ModelAndView("OucAttributeLevels");
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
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
			OucAttributeLevelsVb oucAttributeLevelsVb=new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributeLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getOucAttributeLevelsWb().reviewRecord(oucAttributeLevelsVb);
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
			OucAttributesVb oucAttributesVb=new OucAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getOucAttributeLevelsWb().reviewForRecordProductAttribute(oucAttributesVb);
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
			modelAndView = new ModelAndView("OucAttributeLevels");
			ArrayList arrayList = getOucAttributeLevelsWb().getPageLoadValues();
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
	public List<OucAttributesVb> genrateLiist(HttpServletRequest request, OucAttributeLevelsVb vObjMain){
		List<OucAttributesVb> list = new ArrayList<OucAttributesVb>();
		OucAttributesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new OucAttributesVb();
			vObject.setOucAttributeLevel(vObjMain.getOucAttributeLevel());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstOucAttributeStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOucAttributeStatus"+i)))
					vObject.setOucAttrStatus(Integer.parseInt(request.getParameter("lstOucAttributeStatus"+i)));

			if(request.getParameter("lstOucAttrType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOucAttrType"+i)))
					vObject.setOucAttrType(Integer.parseInt(request.getParameter("lstOucAttrType"+i)));
			
			if(request.getParameter("txtOucAttribute"+i) != null)
				vObject.setOucAttribute(request.getParameter("txtOucAttribute"+i));
			
			if(request.getParameter("txtOucAttrShortDesc"+i) != null)
				vObject.setOucAttrShortDesc(request.getParameter("txtOucAttrShortDesc"+i));
			
			if(request.getParameter("txtOucAttrDescription"+i) != null)
				vObject.setOucAttrDescription(request.getParameter("txtOucAttrDescription"+i));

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
}
