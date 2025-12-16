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
import com.vision.vb.ProductAttributeLevelsVb;
import com.vision.vb.ProductAttributesVb;
import com.vision.vb.ProductCodesVb;
import com.vision.vb.ProductLevelVb;
import com.vision.vb.ProductLevelsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.ProductAttributeLevelsWb;
import com.vision.wb.ProductCodesWb;
import com.vision.wb.ProductLevelsWb;

public class ProductCodesController extends MultiActionController {
	private ProductCodesWb productCodesWb; 
	private ProductAttributeLevelsWb productAttributeLevelsWb;
	private ProductLevelsWb productLevelsWb;
	
	public ProductCodesWb getProductCodesWb() {
		return productCodesWb;
	}
	public void setProductCodesWb(ProductCodesWb productCodesWb) {
		this.productCodesWb = productCodesWb;
	}
	
	public ProductAttributeLevelsWb getProductAttributeLevelsWb() {
		return productAttributeLevelsWb;
	}
	public void setProductAttributeLevelsWb(
			ProductAttributeLevelsWb productAttributeLevelsWb) {
		this.productAttributeLevelsWb = productAttributeLevelsWb;
	}
	
	public ProductLevelsWb getProductLevelsWb() {
		return productLevelsWb;
	}
	public void setProductLevelsWb(ProductLevelsWb productLevelsWb) {
		this.productLevelsWb = productLevelsWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProductCodes");
			ArrayList arrayList = getProductCodesWb().getPageLoadValues();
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
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().insertRecord(productCodesVb);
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
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().modifyRecord(productCodesVb);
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
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().deleteRecord(productCodesVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProductCodesPop1");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			List<ProductCodesVb> queryList = getProductCodesWb().getQueryPopupResults(productCodesVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			session.setAttribute("queryListTmp", queryList);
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
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().getQueryResults(productCodesVb);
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
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProductCodesWb().reviewRecord(productCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().reject(productCodesVb);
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
			modelAndView = new ModelAndView("ProductCodes");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().approve(productCodesVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	 public ModelAndView productAttributesAddMod(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProductCodesAddModify");
			ProductAttributesVb productAttributesVb=new ProductAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributesVb);
			binder.bind(request);
			List<ProductAttributesVb> queryList = getProductAttributeLevelsWb().getPageLoadValues(productAttributesVb);
			session.setAttribute("childPageLoadValues", queryList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView addModLevel(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProductCodesLevelAddModify");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ProductLevelVb productLevelVb = new ProductLevelVb();
			ProductCodesVb productCodeVb = new ProductCodesVb();
		  	
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, productLevelVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, productCodeVb);
			binder2.bind(request);
			int currentLevel = productCodeVb.getLevel();
			if(currentLevel == 1){
				productLevelsVb.setProductLevel01Vb(productLevelVb);
				if(!ValidationUtil.isValid(productLevelVb.getProductCurrentLevel())){
					productLevelsVb.setNewRecord(true);
				}
			}else if(currentLevel == 2){
				productLevelsVb.setProductLevel02Vb(productLevelVb);
				if(!ValidationUtil.isValid(productLevelVb.getProductCurrentLevel())){
					productLevelsVb.setNewRecord(true);
				}
			}else if(currentLevel == 3){
				productLevelsVb.setProductLevel03Vb(productLevelVb);
				if(!ValidationUtil.isValid(productLevelVb.getProductCurrentLevel())){
					productLevelsVb.setNewRecord(true);
				}
			}else if(currentLevel == 4){
				productLevelsVb.setProductLevel04Vb(productLevelVb);
				if(!ValidationUtil.isValid(productLevelVb.getProductCurrentLevel())){
					productLevelsVb.setNewRecord(true);
				}
			}
			ExceptionCode exceptionCode = getProductLevelsWb().getQueryResults(productLevelsVb,currentLevel);
			exceptionCode.setRequest(productCodeVb);
			session.setAttribute("ProductCodeLinkLevel", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView productAttrModify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<ProductAttributesVb> productAttrList = new ArrayList<ProductAttributesVb>();
		try{
			modelAndView = new ModelAndView("ProductCodesAddModify");
			ProductAttributesVb productAttributesVb = new ProductAttributesVb();
			ProductAttributeLevelsVb productAttributeLevelsVb = new ProductAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productAttributesVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, productAttributeLevelsVb);
			binder1.bind(request);
			productAttributesVb.setChecked(true);
			productAttributesVb.setProductAttrStatus(0);
			productAttrList.add(productAttributesVb);
			productAttributeLevelsVb.setProductAttLevelStatus(0);
			productAttributeLevelsVb.setRecordIndicator(productAttributesVb.getRecordIndicator());
			productAttributeLevelsVb.setProductAttributeLevel(productAttributesVb.getProductAttributeLevel());
			productAttributeLevelsVb.setProductAttributeLevelDesc(productAttributesVb.getProductAttributeLevelDesc());
			productAttributeLevelsVb.setProductAttributesList(productAttrList);
			ExceptionCode exceptionCode = getProductAttributeLevelsWb().modifyRecord(productAttributeLevelsVb);
			exceptionCode.setRequest(productAttributesVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView productCodeLevelsModify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProductCodesLevelAddModify");
			ProductLevelsVb productLevelsVb = new ProductLevelsVb();
			ProductCodesVb productCodesVb = new ProductCodesVb();
			ProductLevelVb productLevelVb = new ProductLevelVb(); 
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, productCodesVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, productLevelVb);
			binder2.bind(request);
			productLevelVb.setProductLevelStatus(0);
			productLevelVb.setChecked(true);
			if(productCodesVb.getLevel() == 1){
				productLevelsVb.setProductLevel01Vb(productLevelVb);
			}else if(productCodesVb.getLevel() == 2){
				productLevelsVb.setProductLevel02Vb(productLevelVb);
			}else if(productCodesVb.getLevel() == 3){
				productLevelsVb.setProductLevel03Vb(productLevelVb);
			}else if(productCodesVb.getLevel() == 4){
				productLevelsVb.setProductLevel04Vb(productLevelVb);
			}
			ExceptionCode exceptionCode = getProductLevelsWb().modifyRecord(productLevelsVb);
			exceptionCode.setActionType("Modify");
			exceptionCode.setRequest(productLevelsVb);
			modelAndView.addObject("ExceptionCodeModLevel", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	 
	 
	/* Add mod ends */
	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ProductCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("ProductCodesPop1");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().bulkReject(genrateLiist(request), productCodesVb);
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
		List<ProductCodesVb> list = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProductCodesPop1");
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductCodesWb().bulkApprove(genrateLiist(request), productCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setOtherInfo(session.getAttribute("queryListTmp"));
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<ProductCodesVb> genrateLiist(HttpServletRequest request){
		List<ProductCodesVb> list = new ArrayList<ProductCodesVb>();
		ProductCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ProductCodesVb();
			if(request.getParameter("txtProduct"+i) != null) 
				vObject.setProduct(request.getParameter("txtProduct"+i));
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
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ProductCodesVb productCodesVb=new ProductCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ProductCodes");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
