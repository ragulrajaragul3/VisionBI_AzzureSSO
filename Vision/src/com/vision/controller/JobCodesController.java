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
import com.vision.vb.JobCodesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.JobCodesWb;

public class JobCodesController  extends MultiActionController {
	private JobCodesWb jobCodesWb; 
	public JobCodesWb getJobCodesWb() {
		return jobCodesWb;
	}

	public void setJobCodesWb(JobCodesWb jobCodesWb) {
		this.jobCodesWb = jobCodesWb;
	}
    
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().insertRecord(jobCodesVb);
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
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().modifyRecord(jobCodesVb);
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
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().deleteRecord(jobCodesVb);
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
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().reject(jobCodesVb);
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
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().approve(jobCodesVb);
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
			modelAndView = new ModelAndView("JobCodesPop1");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			List<JobCodesVb> queryList = getJobCodesWb().getQueryPopupResults(jobCodesVb);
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
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().getQueryResults(jobCodesVb);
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
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getJobCodesWb().reviewRecord(jobCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<JobCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("JobCodesPop1");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().bulkReject(genrateLiist(request), jobCodesVb);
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
		List<JobCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("JobCodesPop1");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getJobCodesWb().bulkApprove(genrateLiist(request), jobCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<JobCodesVb> genrateLiist(HttpServletRequest request){
		List<JobCodesVb> list = new ArrayList<JobCodesVb>();
		JobCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new JobCodesVb();
			if(request.getParameter("txtJobCodes"+i) != null)
				vObject.setJobCode(request.getParameter("txtJobCodes"+i));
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
			modelAndView = new ModelAndView("JobCodes");
			ArrayList arrayList = getJobCodesWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("JobCodes");
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			JobCodesVb jobCodesVb=new JobCodesVb();
			ServletRequestDataBinder binder = createBinder(request, jobCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("JobCodes");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}

