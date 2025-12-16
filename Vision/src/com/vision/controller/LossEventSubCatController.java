package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.MagnifierAuxDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.CustomerAttributesWb;
import com.vision.wb.LossEventSubCatWb;
import com.vision.vb.LossEventSubCatVb;

public class LossEventSubCatController extends MultiActionController{
	
	private LossEventSubCatWb lossEventSubCatWb;
	private MagnifierAuxDao magnifierAuxDao;
	
	public MagnifierAuxDao getMagnifierAuxDao() {
		return magnifierAuxDao;
	}
	public void setMagnifierAuxDao(MagnifierAuxDao magnifierAuxDao) {
		this.magnifierAuxDao = magnifierAuxDao;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<LossEventSubCatVb> menuDataList = new ArrayList<LossEventSubCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatWb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventSubCatVb);
			exceptionCode.setOtherInfo(lossEventSubCatVb);
			ExceptionCode exceptionCode1 = getLossEventSubCatWb().insertRecord(exceptionCode, menuDataList);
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
		List<LossEventSubCatVb> menuDataList = new ArrayList<LossEventSubCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventSubCatVb);
			exceptionCode.setOtherInfo(lossEventSubCatVb);
			ExceptionCode exceptionCode1 = getLossEventSubCatWb().modifyRecord(exceptionCode, menuDataList);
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
		List<LossEventSubCatVb> menuDataList = new ArrayList<LossEventSubCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventSubCatVb);
			exceptionCode.setOtherInfo(lossEventSubCatVb);
			ExceptionCode exceptionCode1 = getLossEventSubCatWb().deleteRecord(exceptionCode, menuDataList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<LossEventSubCatVb> menuDataList = new ArrayList<LossEventSubCatVb>();
		try{
			
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventSubCatVb);
			ExceptionCode exceptionCode = getLossEventSubCatWb().bulkReject(menuDataList, lossEventSubCatVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<LossEventSubCatVb> menuDataList = new ArrayList<LossEventSubCatVb>();
		try{
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
			binder.bind(request);
			menuDataList = genrateLiist(request, lossEventSubCatVb);
			ExceptionCode exceptionCode = getLossEventSubCatWb().bulkApprove(menuDataList, lossEventSubCatVb);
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
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLossEventSubCatWb().getQueryResults(lossEventSubCatVb);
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
			modelAndView = new ModelAndView("LossEventSubCategory");
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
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
			LossEventSubCatVb lossEventSubCatVb=new LossEventSubCatVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventSubCatVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLossEventSubCatWb().reviewRecord(lossEventSubCatVb);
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
			modelAndView = new ModelAndView("LossEventSubCategory");
			
			ArrayList arrayList = getLossEventSubCatWb().getPageLoadValues();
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
	public List<LossEventSubCatVb> genrateLiist(HttpServletRequest request, LossEventSubCatVb vObjMain){
		List<LossEventSubCatVb> list = new ArrayList<LossEventSubCatVb>();
		LossEventSubCatVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new LossEventSubCatVb();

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
			if(request.getParameter("txtCategoryId"+i) != null)
				vObject.setCategoryId(request.getParameter("txtCategoryId"+i));
			
			if(request.getParameter("txtCategory"+i) != null)
				vObject.setCategoryDesc(request.getParameter("txtCategory"+i));
			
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
	public LossEventSubCatWb getLossEventSubCatWb() {
		return lossEventSubCatWb;
	}
	public void setLossEventSubCatWb(LossEventSubCatWb lossEventSubCatWb) {
		this.lossEventSubCatWb = lossEventSubCatWb;
	}
	public ModelAndView magnifierQueryAux(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MagnifierWinow");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			if(magnifierResultVb.getQuery().contains("LIKE ___")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("LIKE ___", "LIKE '%"));
			}
			if(magnifierResultVb.getQuery().contains("LIKE") && magnifierResultVb.getQuery().contains("---!")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---!", "%'"));	
			}
			if(magnifierResultVb.getQuery().contains("___")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'"));
			}
			if(magnifierResultVb.getQuery().contains("---")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---", "'"));
			}
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
			List<MagnifierResultVb> queryList = getMagnifierAuxDao().getQueryPopupResults(magnifierResultVb);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
