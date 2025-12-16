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
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ProductAttributesVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.ProductAttributeLevelsWb;

public class ProductAttributeLevelsController extends MultiActionController{
	private ProductAttributeLevelsWb productAttributeLevelsWb; 
	List<ProductAttributesVb> productAttributeLevelList = new ArrayList<ProductAttributesVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			productAttributeLevelList = genrateLiist(request, productAttributeLevelsVb);
			productAttributeLevelsVb.setProductAttributesList(productAttributeLevelList);
			exceptionCode = getProductAttributeLevelsWb().insertRecord(productAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(productAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("productAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			productAttributeLevelList = genrateLiist(request, productAttributeLevelsVb);
			productAttributeLevelsVb.setProductAttributesList(productAttributeLevelList);
			exceptionCode = getProductAttributeLevelsWb().modifyRecord(productAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(productAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("productAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			productAttributeLevelList = genrateLiist(request, productAttributeLevelsVb);
			productAttributeLevelsVb.setProductAttributesList(productAttributeLevelList);
			exceptionCode = getProductAttributeLevelsWb().deleteRecord(productAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(productAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("productAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			productAttributeLevelList = genrateLiist(request, productAttributeLevelsVb);
			productAttributeLevelsVb.setProductAttributesList(productAttributeLevelList);
			ExceptionCode exceptionCode = getProductAttributeLevelsWb().reject(productAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(productAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("productAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			productAttributeLevelList = genrateLiist(request, productAttributeLevelsVb);
			productAttributeLevelsVb.setProductAttributesList(productAttributeLevelList);
			ExceptionCode exceptionCode = getProductAttributeLevelsWb().approve(productAttributeLevelsVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(productAttributeLevelList);
			}
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setErrorMsg(CommonUtils.getResourceManger().getString("productAttributes")+" - "+CommonUtils.getResourceManger().getString("duplicatekeyinsertionattempted")); 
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
			modelAndView = new ModelAndView("ProductAttributeLevelsPop1");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ProductAttributesVb productAttributesVb = new ProductAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, productAttributesVb);
			binder1.bind(request);
			if(request.getParameter("attrRecordIndicator")!=null)
				productAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			ArrayList<ProductAttributesVb> list = new ArrayList<ProductAttributesVb>();
			list.add(productAttributesVb);
			productAttributeLevelsVb.setProductAttributesList(list);
			List<ProductAttributeLevelsVb> queryList = getProductAttributeLevelsWb().getQueryPopupResults(productAttributeLevelsVb);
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
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				productAttributeLevelsVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					productAttributeLevelsVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				productAttributeLevelsVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			ProductAttributesVb productAttributesVb=new ProductAttributesVb();
			ServletRequestDataBinder binder1 = createBinder(request, productAttributesVb);
			binder1.bind(request);
			ArrayList<ProductAttributesVb> list = new ArrayList<ProductAttributesVb>();
			
			if(request.getParameter("attrRecordIndicator")!=null)
				productAttributesVb.setRecordIndicator(Integer.parseInt(request.getParameter("attrRecordIndicator")));
			
			list.add(productAttributesVb);			
			productAttributeLevelsVb.setProductAttributesList(list);
			ExceptionCode exceptionCode = getProductAttributeLevelsWb().getQueryResults(productAttributeLevelsVb);
			request.getSession().setAttribute("ChildObject", productAttributesVb);
				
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
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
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
			ProductAttributeLevelsVb productAttributeLevelsVb=new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributeLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProductAttributeLevelsWb().reviewRecord(productAttributeLevelsVb);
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
			ProductAttributesVb productAttributesVb=new ProductAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProductAttributeLevelsWb().reviewForRecordProductAttribute(productAttributesVb);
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
			modelAndView = new ModelAndView("ProductAttributeLevels");
			ArrayList arrayList = getProductAttributeLevelsWb().getPageLoadValues();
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
	public List<ProductAttributesVb> genrateLiist(HttpServletRequest request, ProductAttributeLevelsVb vObjMain){
		List<ProductAttributesVb> list = new ArrayList<ProductAttributesVb>();
		ProductAttributesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new ProductAttributesVb();
			vObject.setProductAttributeLevel(vObjMain.getProductAttributeLevel());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstProductAttributeStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstProductAttributeStatus"+i)))
					vObject.setProductAttrStatus(Integer.parseInt(request.getParameter("lstProductAttributeStatus"+i)));

			if(request.getParameter("lstProductAttrType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstProductAttrType"+i)))
					vObject.setProductAttrType(Integer.parseInt(request.getParameter("lstProductAttrType"+i)));
			
			if(request.getParameter("txtProductAttribute"+i) != null)
				vObject.setProductAttribute(request.getParameter("txtProductAttribute"+i));
			
			if(request.getParameter("txtProductAttrShortDesc"+i) != null)
				vObject.setProductAttrShortDesc(request.getParameter("txtProductAttrShortDesc"+i));
			
			if(request.getParameter("txtProductAttrDescription"+i) != null)
				vObject.setProductAttrDescription(request.getParameter("txtProductAttrDescription"+i));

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
	public ProductAttributeLevelsWb getProductAttributeLevelsWb() {
		return productAttributeLevelsWb;
	}
	public void setProductAttributeLevelsWb(
			ProductAttributeLevelsWb productAttributeLevelsWb) {
		this.productAttributeLevelsWb = productAttributeLevelsWb;
	}

}
