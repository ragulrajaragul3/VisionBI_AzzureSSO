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
import com.vision.vb.MrlProductMappingVb;
import com.vision.wb.MrlProductMappingWb;

public class MrlProductMappingController extends MultiActionController{
	List<MrlProductMappingVb> mrlProductMappingsList = new ArrayList<MrlProductMappingVb>();
	
	private MrlProductMappingWb mrlProductMappingWb;
		public MrlProductMappingWb getMrlProductMappingWb() {
		return mrlProductMappingWb;
	}
	public void setMrlProductMappingWb(MrlProductMappingWb mrlProductMappingWb) {
		this.mrlProductMappingWb = mrlProductMappingWb;
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("MrlProductMapping");
			MrlProductMappingVb mrlProductMappingVb=new MrlProductMappingVb();
			ServletRequestDataBinder binder = createBinder(request, mrlProductMappingVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MrlProductMapping");
			MrlProductMappingVb mrlProductMappingVb = new MrlProductMappingVb();
			ServletRequestDataBinder binder = createBinder(request, mrlProductMappingVb);
			binder.bind(request);
			mrlProductMappingsList = genrateList(request);
			exceptionCode.setOtherInfo(mrlProductMappingVb);
			ExceptionCode exceptionCode1 = getMrlProductMappingWb().insertRecord(exceptionCode, mrlProductMappingsList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MrlProductMapping");
			mrlProductMappingsList = genrateList(request);
			ExceptionCode exceptionCode = getMrlProductMappingWb().bulkReject(mrlProductMappingsList, new MrlProductMappingVb());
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
			modelAndView = new ModelAndView("MrlProductMapping");
			MrlProductMappingVb mrlProductMappingVb=new MrlProductMappingVb();
			ServletRequestDataBinder binder = createBinder(request, mrlProductMappingVb);
			binder.bind(request);
			mrlProductMappingsList = genrateList(request);
			ExceptionCode exceptionCode = getMrlProductMappingWb().bulkApprove(mrlProductMappingsList, mrlProductMappingVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<MrlProductMappingVb> genrateList(HttpServletRequest request){
		List<MrlProductMappingVb> list = new ArrayList<MrlProductMappingVb>();
		MrlProductMappingVb vObject; 
		int recordCount = Integer.parseInt(request.getParameter("htxtCount"));
		for(int i = 0; i<recordCount; i++){
			vObject = new MrlProductMappingVb();
			String mrlProduct = "";
			if(request.getParameter("mrlLine"+i) != null){
				mrlProduct = request.getParameter("mrlLine"+i);
				vObject.setMrlLine((mrlProduct.substring(0, mrlProduct.indexOf("-")).trim()));
				vObject.setProduct((mrlProduct.substring(mrlProduct.indexOf("-")+1, mrlProduct.length())).trim());
			}
			if(request.getParameter("htxtDateLastModified"+i) != null)
				vObject.setDateLastModified(request.getParameter("htxtDateLastModified"+i));

			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("txtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("txtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("txtMaker"+i)));
			
			if(request.getParameter("txtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("txtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("txtVerifier"+i)));
			
			if(request.getParameter("htxtNewFlag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtNewFlag"+i)))
					vObject.setNewRecord(true);			
			}
			if(ValidationUtil.isValid(mrlProduct))
				list.add(vObject);
		}
		return list;
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("MrlProductMappingReview");
			ArrayList reviewList = getMrlProductMappingWb().getReviewResults();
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
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			modelAndView = new ModelAndView("MrlProductMapping");
			ArrayList arrayList = getMrlProductMappingWb().getPageLoadValues();
			arrListLocal.add(arrayList.get(0));
			arrListLocal.add(arrayList.get(1));
			session.setAttribute("pageLoadValues", arrListLocal);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
			modelAndView.addObject("loadMrlProductMapData", arrayList.get(2));
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
