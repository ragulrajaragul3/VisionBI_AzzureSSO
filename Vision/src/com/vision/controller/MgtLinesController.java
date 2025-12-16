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
import com.vision.vb.MgtCalculationsVb;
import com.vision.vb.MgtLinesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.MgtLinesWb;

public class MgtLinesController extends MultiActionController{
	private MgtLinesWb mgtLinesWb; 
	
	public MgtLinesWb getMgtLinesWb() {
		return mgtLinesWb;
	}
	public void setMgtLinesWb(MgtLinesWb mgtLinesWb) {
		this.mgtLinesWb = mgtLinesWb;
	}
	List<MgtCalculationsVb> mgtLineDetailList = new ArrayList<MgtCalculationsVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			if(mgtLinesVb.getSourceType()== 1){
				mgtLineDetailList = genrateLiist(request, mgtLinesVb);
				mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			}
			exceptionCode = getMgtLinesWb().insertRecord(mgtLinesVb);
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
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			if(mgtLinesVb.getSourceType()== 1){
				mgtLineDetailList = genrateLiist(request, mgtLinesVb);
				mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			}
			mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			exceptionCode = getMgtLinesWb().modifyRecord(mgtLinesVb);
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
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			if(mgtLinesVb.getSourceType()== 1){
				mgtLineDetailList = genrateLiist(request, mgtLinesVb);
				mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			}
			mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			exceptionCode = getMgtLinesWb().deleteRecord(mgtLinesVb);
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
			
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			if(mgtLinesVb.getSourceType()== 1){
				mgtLineDetailList = genrateLiist(request, mgtLinesVb);
				mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			}
			mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			ExceptionCode exceptionCode = getMgtLinesWb().reject(mgtLinesVb);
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
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			if(mgtLinesVb.getSourceType()== 1){
				mgtLineDetailList = genrateLiist(request, mgtLinesVb);
				mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			}
			mgtLinesVb.setMgtCalculations(mgtLineDetailList);
			ExceptionCode exceptionCode = getMgtLinesWb().approve(mgtLinesVb);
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
			modelAndView = new ModelAndView("MgtLinesPop1");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			List<MgtLinesVb> queryList = getMgtLinesWb().getQueryPopupResults(mgtLinesVb);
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
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				mgtLinesVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					mgtLinesVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				mgtLinesVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getMgtLinesWb().getQueryResults(mgtLinesVb);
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
			modelAndView = new ModelAndView("MgtLines");
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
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
			MgtLinesVb mgtLinesVb=new MgtLinesVb();
			ServletRequestDataBinder binder = createBinder(request, mgtLinesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtLinesWb().reviewRecord(mgtLinesVb);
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
			MgtCalculationsVb offsetVb=new MgtCalculationsVb();
			ServletRequestDataBinder binder = createBinder(request, offsetVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getMgtLinesWb().reviewRecordChild(offsetVb);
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
			modelAndView = new ModelAndView("MgtLines");
			ArrayList arrayList = getMgtLinesWb().getPageLoadValues();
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
	public List<MgtCalculationsVb> genrateLiist(HttpServletRequest request, MgtLinesVb vObjMain){
		List<MgtCalculationsVb> list = new ArrayList<MgtCalculationsVb>();
		MgtCalculationsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MgtCalculationsVb();
			vObject.setMgtLine(vObjMain.getMgtLine());
			vObject.setMgtLineLevel(vObjMain.getMgtLineLevel());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstMgtCalsStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMgtCalsStatus"+i)))
					vObject.setMgtCalcStatus(Integer.parseInt(request.getParameter("lstMgtCalsStatus"+i)));

			if(ValidationUtil.isValid(request.getParameter("txtSequence"+i)))
					vObject.setMgtSequence(Integer.parseInt(request.getParameter("txtSequence"+i)));
			
			if(ValidationUtil.isValid(request.getParameter("txtMgtLineStart"+i)))
				vObject.setMgtLineStart(request.getParameter("txtMgtLineStart"+i));
			
			if(ValidationUtil.isValid(request.getParameter("txtMgtLineEnd"+i)))
				vObject.setMgtLineEnd(request.getParameter("txtMgtLineEnd"+i));

			if(ValidationUtil.isValid(request.getParameter("lstOperand"+i)))
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOperand"+i)))
					vObject.setOperand(request.getParameter("lstOperand"+i));
			
			if(ValidationUtil.isValid(request.getParameter("htxtDateCreated"+i)))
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
