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
import com.vision.vb.PoolCodesVb;
import com.vision.wb. PoolCodesWb;


public class PoolCodesController extends MultiActionController {
	
	private PoolCodesWb poolCodesWb; 
	public PoolCodesWb getPoolCodesWb() {
		return poolCodesWb;
	}
	public void setPoolCodesWb(PoolCodesWb poolCodesWb) {
		this.poolCodesWb = poolCodesWb;
	}

	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().insertRecord(poolCodesVb);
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
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().modifyRecord(poolCodesVb);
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
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().deleteRecord(poolCodesVb);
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
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().reject(poolCodesVb);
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
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().approve(poolCodesVb);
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
			modelAndView = new ModelAndView("PoolCodesPop1");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			List<PoolCodesVb> queryList = getPoolCodesWb().getQueryPopupResults(poolCodesVb);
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
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().getQueryResults(poolCodesVb);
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
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getPoolCodesWb().reviewRecord(poolCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<PoolCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("PoolCodesPop1");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().bulkReject(genrateLiist(request), poolCodesVb);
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
		List<PoolCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("PoolCodesPop1");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getPoolCodesWb().bulkApprove(genrateLiist(request), poolCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<PoolCodesVb> genrateLiist(HttpServletRequest request){
		List<PoolCodesVb> list = new ArrayList<PoolCodesVb>();
		PoolCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new PoolCodesVb();
			if(request.getParameter("txtPoolCodes"+i) != null)
				vObject.setPoolCode(request.getParameter("txtPoolCodes"+i));
			    if(request.getParameter("txtCountry"+i) != null)
				  vObject.setCountry(request.getParameter("txtCountry"+i));
			    if(request.getParameter("txtLeBook"+i) != null)
				   vObject.setLeBook(request.getParameter("txtLeBook"+i));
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
			modelAndView = new ModelAndView("PoolCodes");
			if(ValidationUtil.isValid(request.getParameter("menuProgram"))){
				if("ABCMENU".equalsIgnoreCase(request.getParameter("menuProgram"))){

				}
			}else{
				ArrayList arrayList = getPoolCodesWb().getPageLoadValues();
				session.setAttribute("pageLoadValues", arrayList);
				if(request.getParameter("selectedMenuGroup") != null)
					session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
				
				if(request.getParameter("selectedChildMenu") != null)
					session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
				
				if(request.getParameter("selectedScreenName") != null)
					session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
				request.getSession().removeAttribute("QueryPopupResult");
			}
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("PoolCodes");
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			PoolCodesVb poolCodesVb=new PoolCodesVb();
			ServletRequestDataBinder binder = createBinder(request, poolCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("PoolCodes");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
