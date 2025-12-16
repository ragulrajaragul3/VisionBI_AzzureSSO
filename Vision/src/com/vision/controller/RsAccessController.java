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
import com.vision.vb.ReviewResultVb;
import com.vision.vb.RsAccessVb;
import com.vision.wb.RsAccessWb;

public class RsAccessController extends MultiActionController{
	private RsAccessWb rsAccessWb;
	List<RsAccessVb> rsAccessList = new ArrayList<RsAccessVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			rsAccessList = genrateLiist(request, rsAccessVb);
			exceptionCode.setOtherInfo(rsAccessVb);
			ExceptionCode exceptionCode1 = getRsAccessWb().insertRecord(exceptionCode, rsAccessList);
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
		try{
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			rsAccessList = genrateLiist(request, rsAccessVb);
			exceptionCode.setOtherInfo(rsAccessVb);
			ExceptionCode exceptionCode1 = getRsAccessWb().modifyRecord(exceptionCode, rsAccessList);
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
		try{
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			rsAccessList = genrateLiist(request, rsAccessVb);
			exceptionCode.setOtherInfo(rsAccessVb);
			ExceptionCode exceptionCode1 = getRsAccessWb().deleteRecord(exceptionCode, rsAccessList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			rsAccessList = genrateLiist(request, rsAccessVb);
			ExceptionCode exceptionCode = getRsAccessWb().bulkReject(rsAccessList, rsAccessVb);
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
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			rsAccessList = genrateLiist(request, rsAccessVb);
			ExceptionCode exceptionCode = getRsAccessWb().bulkApprove(rsAccessList, rsAccessVb);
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
			modelAndView = new ModelAndView("RsAccessPop1");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			List<RsAccessVb> queryList = getRsAccessWb().getQueryPopupResults(rsAccessVb);
			arrListLocal.add(getRsAccessWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(1));
			arrListLocal.add(getRsAccessWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(2));
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView getSubCategory(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SubCategoryReportId");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			List<RsAccessVb> queryList = getRsAccessWb().getRsAccessDao().getSubCategoryByCategory(rsAccessVb.getReportCategory());
			modelAndView.addObject("ExceptionCode", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView getReportId(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SubCategoryReportId");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			List<RsAccessVb> queryList = getRsAccessWb().getRsAccessDao().getReportIdBySubCategory(rsAccessVb.getReportCategory(), rsAccessVb.getSubCategory());
			modelAndView.addObject("ExceptionCode", queryList);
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
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				rsAccessVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					rsAccessVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				rsAccessVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getRsAccessWb().getQueryResults(rsAccessVb);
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
			modelAndView = new ModelAndView("RsAccess");
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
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
			RsAccessVb rsAccessVb=new RsAccessVb();
			ServletRequestDataBinder binder = createBinder(request, rsAccessVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getRsAccessWb().reviewRecord(rsAccessVb);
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
			modelAndView = new ModelAndView("RsAccess");
			ArrayList arrayList = getRsAccessWb().getPageLoadValues();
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
	public List<RsAccessVb> genrateLiist(HttpServletRequest request, RsAccessVb vObjMain){
		List<RsAccessVb> list = new ArrayList<RsAccessVb>();
		RsAccessVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new RsAccessVb();
			vObject.setUserGroup(vObjMain.getUserGroup());
			vObject.setUserProfile(vObjMain.getUserProfile());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstRsAccessStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRsAccessStatus"+i)))
					vObject.setRaStatus(Integer.parseInt(request.getParameter("lstRsAccessStatus"+i)));

			if(request.getParameter("lstReportCategory"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstReportCategory"+i)))
					vObject.setReportCategory(request.getParameter("lstReportCategory"+i));
			
			if(request.getParameter("lstSubCategory"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstSubCategory"+i)))
					vObject.setSubCategory(request.getParameter("lstSubCategory"+i));
			
			if(request.getParameter("lstReportId"+i) != null)
				if(!"NA".equalsIgnoreCase(request.getParameter("lstReportId"+i)))
					vObject.setReportId(request.getParameter("lstReportId"+i));
			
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
	public RsAccessWb getRsAccessWb() {
		return rsAccessWb;
	}
	public void setRsAccessWb(RsAccessWb rsAccessWb) {
		this.rsAccessWb = rsAccessWb;
	}

}
