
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
import com.vision.vb.ProductLevelVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.ProductLevelsVb;
import com.vision.wb.ProductLevelsWb;


public class ProductLevelsController  extends MultiActionController  {
	private ProductLevelsWb productLevelsWb; 
	
	public ProductLevelsWb getProductLevelsWb() {
		return productLevelsWb;
	}
	public void setProductLevelsWb(ProductLevelsWb productLevelsWb) {
		this.productLevelsWb = productLevelsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			String productchecked01=request.getParameter("chk1");
			String productchecked02=request.getParameter("chk2");
			String productchecked03=request.getParameter("chk3");
			String productchecked04=request.getParameter("chk4");
			
			if(productchecked01!="" && productchecked01!=null ){
				productLevelsVb.getProductLevel01Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel01Vb().setChecked(false);
			}
			if(productchecked02!="" && productchecked02!=null ){
				productLevelsVb.getProductLevel02Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel02Vb().setChecked(false);
			}
			if(productchecked03!="" && productchecked03!=null ){
				productLevelsVb.getProductLevel03Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel03Vb().setChecked(false);
			}
			if(productchecked04!="" && productchecked04!=null ){
				productLevelsVb.getProductLevel04Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel04Vb().setChecked(false);
			}
			if(productLevelsVb.getProductLevel01Vb().isChecked()){
			productLevelsVb.getProductLevel01Vb().setProductNextLevel(productLevelsVb.getProductLevel02Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel01Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel01Vb().setRecordIndicator(productLevelsVb.getProductLevel01Vb().getRecordIndicator());
			productLevelsVb.getProductLevel01Vb().setProductLevelStatus(productLevelsVb.getProductLevel01Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel01Vb().setMaker(productLevelsVb.getProductLevel01Vb().getMaker());
			productLevelsVb.getProductLevel01Vb().setVerifier(productLevelsVb.getProductLevel01Vb().getVerifier());
			}  
			if(productLevelsVb.getProductLevel02Vb().isChecked()){
			productLevelsVb.getProductLevel02Vb().setProductNextLevel(productLevelsVb.getProductLevel03Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel02Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel02Vb().setRecordIndicator(productLevelsVb.getProductLevel02Vb().getRecordIndicator());
			productLevelsVb.getProductLevel02Vb().setProductLevelStatus(productLevelsVb.getProductLevel02Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel02Vb().setMaker(productLevelsVb.getProductLevel02Vb().getMaker());
			productLevelsVb.getProductLevel02Vb().setVerifier(productLevelsVb.getProductLevel02Vb().getVerifier());
			}
			if(productLevelsVb.getProductLevel03Vb().isChecked()){
			productLevelsVb.getProductLevel03Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel03Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel03Vb().setRecordIndicator(productLevelsVb.getProductLevel03Vb().getRecordIndicator());
			productLevelsVb.getProductLevel03Vb().setProductLevelStatus(productLevelsVb.getProductLevel03Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel03Vb().setMaker(productLevelsVb.getProductLevel03Vb().getMaker());
			productLevelsVb.getProductLevel03Vb().setVerifier(productLevelsVb.getProductLevel03Vb().getVerifier());
			}
			if(productLevelsVb.getProductLevel04Vb().isChecked()){
			productLevelsVb.getProductLevel04Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductNextLevel());
			productLevelsVb.getProductLevel04Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc());
			productLevelsVb.getProductLevel04Vb().setRecordIndicator(productLevelsVb.getProductLevel04Vb().getRecordIndicator());
			productLevelsVb.getProductLevel04Vb().setProductLevelStatus(productLevelsVb.getProductLevel04Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel04Vb().setMaker(productLevelsVb.getProductLevel04Vb().getMaker());
			productLevelsVb.getProductLevel04Vb().setVerifier(productLevelsVb.getProductLevel04Vb().getVerifier()); 
			}
			ExceptionCode exceptionCode = getProductLevelsWb().insertRecord(productLevelsVb);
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
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			String productchecked01=request.getParameter("chk1");
			String productchecked02=request.getParameter("chk2");
			String productchecked03=request.getParameter("chk3");
			String productchecked04=request.getParameter("chk4");
			if(productchecked01!="" && productchecked01!=null ){
				productLevelsVb.getProductLevel01Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel01Vb().setChecked(false);
			}
			if(productchecked02!="" && productchecked02!=null ){
				productLevelsVb.getProductLevel02Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel02Vb().setChecked(false);
			}
			if(productchecked03!="" && productchecked03!=null ){
				productLevelsVb.getProductLevel03Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel03Vb().setChecked(false);
			}
			if(productchecked04!="" && productchecked04!=null ){
				productLevelsVb.getProductLevel04Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel04Vb().setChecked(false);
			}
			if(productLevelsVb.getProductLevel01Vb().isChecked()){
			productLevelsVb.getProductLevel01Vb().setProductNextLevel(productLevelsVb.getProductLevel02Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel01Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel01Vb().setRecordIndicator(productLevelsVb.getProductLevel01Vb().getRecordIndicator());
			productLevelsVb.getProductLevel01Vb().setProductLevelStatus(productLevelsVb.getProductLevel01Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel01Vb().setMaker(productLevelsVb.getProductLevel01Vb().getMaker());
			productLevelsVb.getProductLevel01Vb().setVerifier(productLevelsVb.getProductLevel01Vb().getVerifier());
			productLevelsVb.getProductLevel01Vb().setDateCreation(productLevelsVb.getDateCreation());
			} 
			if(productLevelsVb.getProductLevel02Vb().isChecked()){
			productLevelsVb.getProductLevel02Vb().setProductNextLevel(productLevelsVb.getProductLevel03Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel02Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel02Vb().setRecordIndicator(productLevelsVb.getProductLevel02Vb().getRecordIndicator());
			productLevelsVb.getProductLevel02Vb().setProductLevelStatus(productLevelsVb.getProductLevel02Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel02Vb().setMaker(productLevelsVb.getProductLevel02Vb().getMaker());
			productLevelsVb.getProductLevel02Vb().setVerifier(productLevelsVb.getProductLevel02Vb().getVerifier());
			productLevelsVb.getProductLevel02Vb().setDateCreation(productLevelsVb.getDateCreation());
			}
			
			if(productLevelsVb.getProductLevel03Vb().isChecked()){
			productLevelsVb.getProductLevel03Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel03Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel03Vb().setRecordIndicator(productLevelsVb.getProductLevel03Vb().getRecordIndicator());
			productLevelsVb.getProductLevel03Vb().setProductLevelStatus(productLevelsVb.getProductLevel03Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel03Vb().setMaker(productLevelsVb.getProductLevel03Vb().getMaker());
			productLevelsVb.getProductLevel03Vb().setVerifier(productLevelsVb.getProductLevel03Vb().getVerifier());
			productLevelsVb.getProductLevel03Vb().setDateCreation(productLevelsVb.getDateCreation());
			}
			
			 if(productLevelsVb.getProductLevel04Vb().isChecked()){
			productLevelsVb.getProductLevel04Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductNextLevel());
			productLevelsVb.getProductLevel04Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc());
			productLevelsVb.getProductLevel04Vb().setRecordIndicator(productLevelsVb.getProductLevel04Vb().getRecordIndicator());
			productLevelsVb.getProductLevel04Vb().setProductLevelStatus(productLevelsVb.getProductLevel04Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel04Vb().setMaker(productLevelsVb.getProductLevel04Vb().getMaker());
			productLevelsVb.getProductLevel04Vb().setVerifier(productLevelsVb.getProductLevel04Vb().getVerifier());
			productLevelsVb.getProductLevel04Vb().setDateCreation(productLevelsVb.getDateCreation());
			}
			ExceptionCode exceptionCode = getProductLevelsWb().modifyRecord(productLevelsVb);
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
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			String productchecked01=request.getParameter("chk1");
			String productchecked02=request.getParameter("chk2");
			String productchecked03=request.getParameter("chk3");
			String productchecked04=request.getParameter("chk4");
			
			if(productchecked01!="" && productchecked01!=null ){
				productLevelsVb.getProductLevel01Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel01Vb().setChecked(false);
			}
			if(productchecked02!="" && productchecked02!=null ){
				productLevelsVb.getProductLevel02Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel02Vb().setChecked(false);
			}
			if(productchecked03!="" && productchecked03!=null ){
				productLevelsVb.getProductLevel03Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel03Vb().setChecked(false);
			}
			if(productchecked04!="" && productchecked04!=null ){
				productLevelsVb.getProductLevel04Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel04Vb().setChecked(false);
			}
			if(productLevelsVb.getProductLevel01Vb().isChecked()){
			productLevelsVb.getProductLevel01Vb().setProductNextLevel(productLevelsVb.getProductLevel02Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel01Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel01Vb().setRecordIndicator(productLevelsVb.getProductLevel01Vb().getRecordIndicator());
			productLevelsVb.getProductLevel01Vb().setProductLevelStatus(productLevelsVb.getProductLevel01Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel01Vb().setMaker(productLevelsVb.getProductLevel01Vb().getMaker());
			productLevelsVb.getProductLevel01Vb().setVerifier(productLevelsVb.getProductLevel01Vb().getVerifier());
			productLevelsVb.getProductLevel01Vb().setDateCreation(productLevelsVb.getDateCreation());
			}  
			 if(productLevelsVb.getProductLevel02Vb().isChecked()){
			productLevelsVb.getProductLevel02Vb().setProductNextLevel(productLevelsVb.getProductLevel03Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel02Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel02Vb().setRecordIndicator(productLevelsVb.getProductLevel02Vb().getRecordIndicator());
			productLevelsVb.getProductLevel02Vb().setProductLevelStatus(productLevelsVb.getProductLevel02Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel02Vb().setMaker(productLevelsVb.getProductLevel02Vb().getMaker());
			productLevelsVb.getProductLevel02Vb().setVerifier(productLevelsVb.getProductLevel02Vb().getVerifier());
			productLevelsVb.getProductLevel02Vb().setDateCreation(productLevelsVb.getDateCreation());
			}
		   if(productLevelsVb.getProductLevel03Vb().isChecked()){
			productLevelsVb.getProductLevel03Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel03Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel03Vb().setRecordIndicator(productLevelsVb.getProductLevel03Vb().getRecordIndicator());
			productLevelsVb.getProductLevel03Vb().setProductLevelStatus(productLevelsVb.getProductLevel03Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel03Vb().setMaker(productLevelsVb.getProductLevel03Vb().getMaker());
			productLevelsVb.getProductLevel03Vb().setVerifier(productLevelsVb.getProductLevel03Vb().getVerifier());
			productLevelsVb.getProductLevel03Vb().setDateCreation(productLevelsVb.getDateCreation());
			}
			if(productLevelsVb.getProductLevel04Vb().isChecked()){
			productLevelsVb.getProductLevel04Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductNextLevel());
			productLevelsVb.getProductLevel04Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc());
			productLevelsVb.getProductLevel04Vb().setRecordIndicator(productLevelsVb.getProductLevel04Vb().getRecordIndicator());
			productLevelsVb.getProductLevel04Vb().setProductLevelStatus(productLevelsVb.getProductLevel04Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel04Vb().setMaker(productLevelsVb.getProductLevel04Vb().getMaker());
			productLevelsVb.getProductLevel04Vb().setVerifier(productLevelsVb.getProductLevel04Vb().getVerifier()); 
			productLevelsVb.getProductLevel04Vb().setDateCreation(productLevelsVb.getDateCreation());
			}
			ExceptionCode exceptionCode = getProductLevelsWb().deleteRecord(productLevelsVb);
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
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			String productchecked01=request.getParameter("chk1");
			String productchecked02=request.getParameter("chk2");
			String productchecked03=request.getParameter("chk3");
			String productchecked04=request.getParameter("chk4");
			
			if(productchecked01!="" && productchecked01!=null ){
				productLevelsVb.getProductLevel01Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel01Vb().setChecked(false);
			}
			
			if(productchecked02!="" && productchecked02!=null ){
				productLevelsVb.getProductLevel02Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel02Vb().setChecked(false);
			}
			if(productchecked03!="" && productchecked03!=null ){
				productLevelsVb.getProductLevel03Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel03Vb().setChecked(false);
			}
			if(productchecked04!="" && productchecked04!=null ){
				productLevelsVb.getProductLevel04Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel04Vb().setChecked(false);
			}
			
			if(productLevelsVb.getProductLevel01Vb().isChecked()){
			productLevelsVb.getProductLevel01Vb().setProductNextLevel(productLevelsVb.getProductLevel02Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel01Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel01Vb().setRecordIndicator(productLevelsVb.getProductLevel01Vb().getRecordIndicator());
			productLevelsVb.getProductLevel01Vb().setProductLevelStatus(productLevelsVb.getProductLevel01Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel01Vb().setMaker(productLevelsVb.getProductLevel01Vb().getMaker());
			productLevelsVb.getProductLevel01Vb().setVerifier(productLevelsVb.getProductLevel01Vb().getVerifier());
			}  
			if(productLevelsVb.getProductLevel02Vb().isChecked()){
			productLevelsVb.getProductLevel02Vb().setProductNextLevel(productLevelsVb.getProductLevel03Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel02Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel02Vb().setRecordIndicator(productLevelsVb.getProductLevel02Vb().getRecordIndicator());
			productLevelsVb.getProductLevel02Vb().setProductLevelStatus(productLevelsVb.getProductLevel02Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel02Vb().setMaker(productLevelsVb.getProductLevel02Vb().getMaker());
			productLevelsVb.getProductLevel02Vb().setVerifier(productLevelsVb.getProductLevel02Vb().getVerifier());
			}
			if(productLevelsVb.getProductLevel03Vb().isChecked()){
			productLevelsVb.getProductLevel03Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel03Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel03Vb().setRecordIndicator(productLevelsVb.getProductLevel03Vb().getRecordIndicator());
			productLevelsVb.getProductLevel03Vb().setProductLevelStatus(productLevelsVb.getProductLevel03Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel03Vb().setMaker(productLevelsVb.getProductLevel03Vb().getMaker());
			productLevelsVb.getProductLevel03Vb().setVerifier(productLevelsVb.getProductLevel03Vb().getVerifier());
			}
			if(productLevelsVb.getProductLevel04Vb().isChecked()){
			productLevelsVb.getProductLevel04Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductNextLevel());
			productLevelsVb.getProductLevel04Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc());
			productLevelsVb.getProductLevel04Vb().setRecordIndicator(productLevelsVb.getProductLevel04Vb().getRecordIndicator());
			productLevelsVb.getProductLevel04Vb().setProductLevelStatus(productLevelsVb.getProductLevel04Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel04Vb().setMaker(productLevelsVb.getProductLevel04Vb().getMaker());
			productLevelsVb.getProductLevel04Vb().setVerifier(productLevelsVb.getProductLevel04Vb().getVerifier()); 
			}
			ExceptionCode exceptionCode = getProductLevelsWb().reject(productLevelsVb);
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
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			String productchecked01=request.getParameter("chk1");
			String productchecked02=request.getParameter("chk2");
			String productchecked03=request.getParameter("chk3");
			String productchecked04=request.getParameter("chk4");
			
			if(productchecked01!="" && productchecked01!=null ){
				productLevelsVb.getProductLevel01Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel01Vb().setChecked(false);
			}
			if(productchecked02!="" && productchecked02!=null ){
				productLevelsVb.getProductLevel02Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel02Vb().setChecked(false);
			}
			if(productchecked03!="" && productchecked03!=null ){
				productLevelsVb.getProductLevel03Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel03Vb().setChecked(false);
			}
			if(productchecked04!="" && productchecked04!=null ){
				productLevelsVb.getProductLevel04Vb().setChecked(true);
			}else{
				productLevelsVb.getProductLevel04Vb().setChecked(false);
			}
			if(productLevelsVb.getProductLevel01Vb().isChecked()){
			productLevelsVb.getProductLevel01Vb().setProductNextLevel(productLevelsVb.getProductLevel02Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel01Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel02Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel01Vb().setRecordIndicator(productLevelsVb.getProductLevel01Vb().getRecordIndicator());
			productLevelsVb.getProductLevel01Vb().setProductLevelStatus(productLevelsVb.getProductLevel01Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel01Vb().setMaker(productLevelsVb.getProductLevel01Vb().getMaker());
			productLevelsVb.getProductLevel01Vb().setVerifier(productLevelsVb.getProductLevel01Vb().getVerifier());
			}  
			if(productLevelsVb.getProductLevel02Vb().isChecked()){
			productLevelsVb.getProductLevel02Vb().setProductNextLevel(productLevelsVb.getProductLevel03Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel02Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel03Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel02Vb().setRecordIndicator(productLevelsVb.getProductLevel02Vb().getRecordIndicator());
			productLevelsVb.getProductLevel02Vb().setProductLevelStatus(productLevelsVb.getProductLevel02Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel02Vb().setMaker(productLevelsVb.getProductLevel02Vb().getMaker());
			productLevelsVb.getProductLevel02Vb().setVerifier(productLevelsVb.getProductLevel02Vb().getVerifier());
			}
			if(productLevelsVb.getProductLevel03Vb().isChecked()){
			productLevelsVb.getProductLevel03Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductCurrentLevel());
			productLevelsVb.getProductLevel03Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductCurrentLevelDesc());
			productLevelsVb.getProductLevel03Vb().setRecordIndicator(productLevelsVb.getProductLevel03Vb().getRecordIndicator());
			productLevelsVb.getProductLevel03Vb().setProductLevelStatus(productLevelsVb.getProductLevel03Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel03Vb().setMaker(productLevelsVb.getProductLevel03Vb().getMaker());
			productLevelsVb.getProductLevel03Vb().setVerifier(productLevelsVb.getProductLevel03Vb().getVerifier());
			}
			if(productLevelsVb.getProductLevel04Vb().isChecked()){
			productLevelsVb.getProductLevel04Vb().setProductNextLevel(productLevelsVb.getProductLevel04Vb().getProductNextLevel());
			productLevelsVb.getProductLevel04Vb().setProductNextLevelDesc(productLevelsVb.getProductLevel04Vb().getProductNextLevelDesc());
			productLevelsVb.getProductLevel04Vb().setRecordIndicator(productLevelsVb.getProductLevel04Vb().getRecordIndicator());
			productLevelsVb.getProductLevel04Vb().setProductLevelStatus(productLevelsVb.getProductLevel04Vb().getProductLevelStatus());
			productLevelsVb.getProductLevel04Vb().setMaker(productLevelsVb.getProductLevel04Vb().getMaker());
			productLevelsVb.getProductLevel04Vb().setVerifier(productLevelsVb.getProductLevel04Vb().getVerifier()); 
			}
			ExceptionCode exceptionCode = getProductLevelsWb().approve(productLevelsVb);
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
			modelAndView = new ModelAndView("ProductLevelsPop1"); 
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			if(productLevelsVb.getProductLevel01Vb().getRecordIndicator() == -1){
				productLevelsVb.getProductLevel01Vb().setRecordIndicator(productLevelsVb.getRecordIndicator());	
			}
			if(productLevelsVb.getProductLevel02Vb().getRecordIndicator()== -1){
				productLevelsVb.getProductLevel02Vb().setRecordIndicator(productLevelsVb.getRecordIndicator());	
			}
			if(productLevelsVb.getProductLevel03Vb().getRecordIndicator()== -1){
				productLevelsVb.getProductLevel03Vb().setRecordIndicator(productLevelsVb.getRecordIndicator());	
			}
			if(productLevelsVb.getProductLevel04Vb().getRecordIndicator()== -1){
				productLevelsVb.getProductLevel04Vb().setRecordIndicator(productLevelsVb.getRecordIndicator());	
			}
			List<ProductLevelsVb> queryList = getProductLevelsWb().getQueryPopupResults(productLevelsVb);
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
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getProductLevelsWb().getQueryResults(productLevelsVb);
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
			ProductLevelVb productLevelsVb = new ProductLevelVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProductLevelsWb().reviewRecord(productLevelsVb,Integer.parseInt(productLevelsVb.getProductNextLevelDesc()));
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<ProductLevelsVb> genrateLiist(HttpServletRequest request){
		List<ProductLevelsVb> list = new ArrayList<ProductLevelsVb>();
		ProductLevelsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new ProductLevelsVb();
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
			modelAndView = new ModelAndView("ProductLevels");
			ArrayList arrayList = getProductLevelsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("ProductLevels");
			ProductLevelsVb productLevelsVb = new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			ProductLevelsVb productLevelsVb=new ProductLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, productLevelsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("ProductLevels");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
