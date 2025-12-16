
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


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.ProductBusinessRemapsVb;
import com.vision.wb.ProductBusinessRemapsWb;


public class ProductBusinessRemapsController  extends MultiActionController {
	private ProductBusinessRemapsWb productBusinessRemapsWb; 
	public ProductBusinessRemapsWb getProductBusinessRemapsWb() {
		return productBusinessRemapsWb;
	}
	public void setProductBusinessRemapsWb(
			ProductBusinessRemapsWb productBusinessRemapsWb) {
		this.productBusinessRemapsWb = productBusinessRemapsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().insertRecord(productBusinessRemapsVb);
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().modifyRecord(productBusinessRemapsVb);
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().deleteRecord(productBusinessRemapsVb);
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().reject(productBusinessRemapsVb);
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().approve(productBusinessRemapsVb);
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
			modelAndView = new ModelAndView("ProductBusinessRemapsPop1");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			List<ProductBusinessRemapsVb> queryList = getProductBusinessRemapsWb().getQueryPopupResults(productBusinessRemapsVb);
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().getQueryResults(productBusinessRemapsVb);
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
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProductBusinessRemapsWb().reviewRecord(productBusinessRemapsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ProductBusinessRemapsVb> list = null;
		try{
			modelAndView = new ModelAndView("ProductBusinessRemapsPop1");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().bulkReject(genrateLiist(request), productBusinessRemapsVb);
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
		List<ProductBusinessRemapsVb> list = null;
		try{
			modelAndView = new ModelAndView("ProductBusinessRemapsPop1");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductBusinessRemapsWb().bulkApprove(genrateLiist(request), productBusinessRemapsVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<ProductBusinessRemapsVb> genrateLiist(HttpServletRequest request){
		List<ProductBusinessRemapsVb> list = new ArrayList<ProductBusinessRemapsVb>();
		ProductBusinessRemapsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ProductBusinessRemapsVb();
				if(request.getParameter("txtGlProduct"+i) != null)
					vObject.setGlProduct(request.getParameter("txtGlProduct"+i));
				if(request.getParameter("txtBusinessGroup"+i) != null)
					vObject.setBusinessGroup(request.getParameter("txtBusinessGroup"+i));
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ArrayList arrayList = getProductBusinessRemapsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ProductBusinessRemaps");
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ProductBusinessRemapsVb productBusinessRemapsVb=new ProductBusinessRemapsVb();
			ServletRequestDataBinder binder = createBinder(request, productBusinessRemapsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ProductBusinessRemaps");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
