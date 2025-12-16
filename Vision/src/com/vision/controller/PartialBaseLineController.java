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
import com.vision.vb.PartialBaseLineVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.PartialBaseLineWb;

public class PartialBaseLineController extends MultiActionController{
	private PartialBaseLineWb partialBaseLineWb;
	
	List<PartialBaseLineVb> partialBaseLineList = new ArrayList<PartialBaseLineVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			partialBaseLineList = genrateLiist(request, partialBaseLineVb);
			exceptionCode.setOtherInfo(partialBaseLineVb);
			ExceptionCode exceptionCode1 = getPartialBaseLineWb().insertRecord(exceptionCode, partialBaseLineList);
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
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			partialBaseLineList = genrateLiist(request, partialBaseLineVb);
			exceptionCode.setOtherInfo(partialBaseLineVb);
			ExceptionCode exceptionCode1 = getPartialBaseLineWb().modifyRecord(exceptionCode, partialBaseLineList);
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
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			partialBaseLineList = genrateLiist(request, partialBaseLineVb);
			exceptionCode.setOtherInfo(partialBaseLineVb);
			ExceptionCode exceptionCode1 = getPartialBaseLineWb().deleteRecord(exceptionCode, partialBaseLineList);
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
			
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			partialBaseLineList = genrateLiist(request, partialBaseLineVb);
			ExceptionCode exceptionCode = getPartialBaseLineWb().bulkReject(partialBaseLineList, partialBaseLineVb);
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
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			partialBaseLineList = genrateLiist(request, partialBaseLineVb);
			ExceptionCode exceptionCode = getPartialBaseLineWb().bulkApprove(partialBaseLineList, partialBaseLineVb);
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
			modelAndView = new ModelAndView("PartialBaseLinePop1");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			List<PartialBaseLineVb> queryList = getPartialBaseLineWb().getQueryPopupResults(partialBaseLineVb);
			arrListLocal.add(getPartialBaseLineWb().getAlphaSubTabDao().findActiveAlphaSubTabsByAlphaTab(10));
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
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				partialBaseLineVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					partialBaseLineVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				partialBaseLineVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getPartialBaseLineWb().getQueryResults(partialBaseLineVb);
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
			modelAndView = new ModelAndView("PartialBaseLine");
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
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
			PartialBaseLineVb partialBaseLineVb=new PartialBaseLineVb();
			ServletRequestDataBinder binder = createBinder(request, partialBaseLineVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getPartialBaseLineWb().reviewRecord(partialBaseLineVb);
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
			modelAndView = new ModelAndView("PartialBaseLine");
			ArrayList arrayList = getPartialBaseLineWb().getPageLoadValues();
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
	public List<PartialBaseLineVb> genrateLiist(HttpServletRequest request, PartialBaseLineVb vObjMain){
		List<PartialBaseLineVb> list = new ArrayList<PartialBaseLineVb>();
		PartialBaseLineVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new PartialBaseLineVb();
			vObject.setCountry(vObjMain.getCountry());
			vObject.setLeBook(vObjMain.getLeBook());
			vObject.setRunDate(vObjMain.getRunDate());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstBaselineStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstBaselineStatus"+i)))
					vObject.setBaselineStatus(Integer.parseInt(request.getParameter("lstBaselineStatus"+i)));

			if(request.getParameter("lstRunStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRunStatus"+i)))
					vObject.setRunStatus(request.getParameter("lstRunStatus"+i));
			
			if(request.getParameter("txtVisionGl"+i) != null)
				vObject.setVisionGl(request.getParameter("txtVisionGl"+i));
			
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
	public PartialBaseLineWb getPartialBaseLineWb() {
		return partialBaseLineWb;
	}
	public void setPartialBaseLineWb(PartialBaseLineWb partialBaseLineWb) {
		this.partialBaseLineWb = partialBaseLineWb;
	}

}
