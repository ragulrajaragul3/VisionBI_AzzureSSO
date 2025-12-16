package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.ProductRemapsVb;
import com.vision.wb.ProductRemapsWb;


public class ProductRemapsController extends MultiActionController {
	private ProductRemapsWb productRemapsWb; 
	
	public ProductRemapsWb getProductRemapsWb() {
		return productRemapsWb;
	}
	public void setProductRemapsWb(ProductRemapsWb productRemapsWb) {
		this.productRemapsWb = productRemapsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().insertRecord(productRemapsVb);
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
			System.out.print("=====");
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().modifyRecord(productRemapsVb);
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
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().deleteRecord(productRemapsVb);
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
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().reject(productRemapsVb);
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
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().approve(productRemapsVb);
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
			modelAndView = new ModelAndView("ProductRemapsPop1");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			List<ProductRemapsVb> queryList = getProductRemapsWb().getQueryPopupResults(productRemapsVb);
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
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().getQueryResults(productRemapsVb);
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
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProductRemapsWb().reviewRecord(productRemapsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ProductRemapsVb> list = null;
		try{
			modelAndView = new ModelAndView("ProductRemapsPop1");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().bulkReject(genrateLiist(request), productRemapsVb);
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
		List<ProductRemapsVb> list = null;
		try{
			modelAndView = new ModelAndView("ProductRemapsPop1");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductRemapsWb().bulkApprove(genrateLiist(request), productRemapsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ProductRemapsVb> genrateLiist(HttpServletRequest request){
		List<ProductRemapsVb> list = new ArrayList<ProductRemapsVb>();
		ProductRemapsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ProductRemapsVb();
			if(request.getParameter("txtProductGl"+i) != null)
				vObject.setGlProduct(request.getParameter("txtProductGl"+i));
			if(request.getParameter("txtproductOuc"+i) != null)
				vObject.setOucProduct(request.getParameter("txtproductOuc"+i));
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
			modelAndView = new ModelAndView("ProductRemaps");
			ArrayList arrayList = getProductRemapsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ProductRemaps");
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ProductRemapsVb productRemapsVb=new ProductRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productRemapsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ProductRemaps");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
