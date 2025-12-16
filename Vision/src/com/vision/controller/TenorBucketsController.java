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
import com.vision.vb.ReviewResultVb;
import com.vision.vb.TenorBucketsVb;
import com.vision.wb.TenorBucketsWb;

public class TenorBucketsController extends MultiActionController{
	private TenorBucketsWb tenorBucketsWb;
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<TenorBucketsVb> tenorBucketsList = new ArrayList<TenorBucketsVb>();
		try{
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			tenorBucketsList = genrateLiist(request, tenorBucketsVb);
			exceptionCode.setOtherInfo(tenorBucketsVb);
			ExceptionCode exceptionCode1 = getTenorBucketsWb().insertRecord(exceptionCode, tenorBucketsList);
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
		List<TenorBucketsVb> tenorBucketsList = new ArrayList<TenorBucketsVb>();
		try{
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			tenorBucketsList = genrateLiist(request, tenorBucketsVb);
			exceptionCode.setOtherInfo(tenorBucketsVb);
			ExceptionCode exceptionCode1 = getTenorBucketsWb().modifyRecord(exceptionCode, tenorBucketsList);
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
		List<TenorBucketsVb> tenorBucketsList = new ArrayList<TenorBucketsVb>();
		try{
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			tenorBucketsList = genrateLiist(request, tenorBucketsVb);
			exceptionCode.setOtherInfo(tenorBucketsVb);
			ExceptionCode exceptionCode1 = getTenorBucketsWb().deleteRecord(exceptionCode, tenorBucketsList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<TenorBucketsVb> tenorBucketsList = new ArrayList<TenorBucketsVb>();
		try{
			
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			tenorBucketsList = genrateLiist(request, tenorBucketsVb);
			ExceptionCode exceptionCode = getTenorBucketsWb().bulkReject(tenorBucketsList, tenorBucketsVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<TenorBucketsVb> tenorBucketsList = new ArrayList<TenorBucketsVb>();
		try{
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			tenorBucketsList = genrateLiist(request, tenorBucketsVb);
			ExceptionCode exceptionCode = getTenorBucketsWb().bulkApprove(tenorBucketsList, tenorBucketsVb);
			exceptionCode.setActionType("Approve");
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("recordalreadypresentinapprovedbutinInactiveDeletestate"));
			}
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
			modelAndView = new ModelAndView("TenorBucketsPop1");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",tenorBucketsVb);
			List<TenorBucketsVb> queryList = getTenorBucketsWb().getQueryPopupResults(tenorBucketsVb);
			arrListLocal.add(getTenorBucketsWb().getNumSubTabDao().findActiveNumSubTabsByNumTab(8));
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
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getTenorBucketsWb().getQueryResults(tenorBucketsVb);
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
			modelAndView = new ModelAndView("TenorBuckets");
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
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
			TenorBucketsVb tenorBucketsVb=new TenorBucketsVb();
			ServletRequestDataBinder binder = createBinder(request, tenorBucketsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getTenorBucketsWb().reviewRecord(tenorBucketsVb);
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
			modelAndView = new ModelAndView("TenorBuckets");
			ArrayList arrayList = getTenorBucketsWb().getPageLoadValues();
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
	public List<TenorBucketsVb> genrateLiist(HttpServletRequest request, TenorBucketsVb vObjMain){
		List<TenorBucketsVb> list = new ArrayList<TenorBucketsVb>();
		TenorBucketsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new TenorBucketsVb();
			vObject.setTenorBucketApplicationCode(vObjMain.getTenorBucketApplicationCode());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstTenorBucketStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstTenorBucketStatus"+i)))
					vObject.setTenorBucketStatus(Integer.parseInt(request.getParameter("lstTenorBucketStatus"+i)));

			if(request.getParameter("txtTenorBucketCode"+i) != null)
				vObject.setTenorBucketCode(request.getParameter("txtTenorBucketCode"+i));
			
			if(request.getParameter("txtTenorBucketDescription"+i) != null)
				vObject.setTenorBucketDescription(request.getParameter("txtTenorBucketDescription"+i).trim());			
			
			if(request.getParameter("txtDayStart"+i) != null)
				vObject.setDayStart(request.getParameter("txtDayStart"+i));

			if(request.getParameter("txtDayEnd"+i) != null)
				vObject.setDayEnd(request.getParameter("txtDayEnd"+i));
			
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
	public TenorBucketsWb getTenorBucketsWb() {
		return tenorBucketsWb;
	}
	public void setTenorBucketsWb(TenorBucketsWb tenorBucketsWb) {
		this.tenorBucketsWb = tenorBucketsWb;
	}
	
}
