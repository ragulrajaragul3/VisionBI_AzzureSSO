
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
import com.vision.vb.OucLevelVb;


//import com.vision.vb.VisionTablesVb;
//import com.vision.wb.VisionTablesWb;

import com.vision.vb.OucLevelsVb;
import com.vision.wb.OucLevelsWb;


public class OucLevelsController extends MultiActionController {
	private OucLevelsWb oucLevelsWb;
	
	public OucLevelsWb getOucLevelsWb() {
		return oucLevelsWb;
	}
	public void setOucLevelsWb(OucLevelsWb oucLevelsWb) {
		this.oucLevelsWb = oucLevelsWb;
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			
			String oucchecked01=request.getParameter("chk1");
			String oucchecked02=request.getParameter("chk2");
			String oucchecked03=request.getParameter("chk3");
			String oucchecked04=request.getParameter("chk4");
			
			if(oucchecked01!="" && oucchecked01!=null ){
				oucLevelsVb.getOucLevel01Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel01Vb().setChecked(false);
			}
			if(oucchecked02!="" && oucchecked02!=null ){
				oucLevelsVb.getOucLevel02Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel02Vb().setChecked(false);
			}
			if(oucchecked03!="" && oucchecked03!=null ){
				oucLevelsVb.getOucLevel03Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel03Vb().setChecked(false);
			}
			if(oucchecked04!="" && oucchecked04!=null ){
				oucLevelsVb.getOucLevel04Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel04Vb().setChecked(false);
			}
			    if(oucLevelsVb.getOucLevel01Vb().isChecked()){
				oucLevelsVb.getOucLevel01Vb().setOucNextLevel(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel());
				oucLevelsVb.getOucLevel01Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc());
				oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getOucLevel01Vb().getRecordIndicator());
				oucLevelsVb.getOucLevel01Vb().setOucLevelStatus(oucLevelsVb.getOucLevel01Vb().getOucLevelStatus());
				oucLevelsVb.getOucLevel01Vb().setMaker(oucLevelsVb.getOucLevel01Vb().getMaker());
				oucLevelsVb.getOucLevel01Vb().setVerifier(oucLevelsVb.getOucLevel01Vb().getVerifier());
				}  
				if(oucLevelsVb.getOucLevel02Vb().isChecked()){
				oucLevelsVb.getOucLevel02Vb().setOucNextLevel(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel());
				oucLevelsVb.getOucLevel02Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc());
				oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getOucLevel02Vb().getRecordIndicator());
				oucLevelsVb.getOucLevel02Vb().setOucLevelStatus(oucLevelsVb.getOucLevel02Vb().getOucLevelStatus());
				oucLevelsVb.getOucLevel02Vb().setMaker(oucLevelsVb.getOucLevel02Vb().getMaker());
				oucLevelsVb.getOucLevel02Vb().setVerifier(oucLevelsVb.getOucLevel02Vb().getVerifier());
				}
				if(oucLevelsVb.getOucLevel03Vb().isChecked()){
				oucLevelsVb.getOucLevel03Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel());
				oucLevelsVb.getOucLevel03Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc());
				oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getOucLevel03Vb().getRecordIndicator());
				oucLevelsVb.getOucLevel03Vb().setOucLevelStatus(oucLevelsVb.getOucLevel03Vb().getOucLevelStatus());
				oucLevelsVb.getOucLevel03Vb().setMaker(oucLevelsVb.getOucLevel03Vb().getMaker());
				oucLevelsVb.getOucLevel03Vb().setVerifier(oucLevelsVb.getOucLevel03Vb().getVerifier());
				}
				if(oucLevelsVb.getOucLevel04Vb().isChecked()){
				oucLevelsVb.getOucLevel04Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucNextLevel());
				oucLevelsVb.getOucLevel04Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc());
				oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getOucLevel04Vb().getRecordIndicator());
				oucLevelsVb.getOucLevel04Vb().setOucLevelStatus(oucLevelsVb.getOucLevel04Vb().getOucLevelStatus());
				oucLevelsVb.getOucLevel04Vb().setMaker(oucLevelsVb.getOucLevel04Vb().getMaker());
				oucLevelsVb.getOucLevel04Vb().setVerifier(oucLevelsVb.getOucLevel04Vb().getVerifier()); 
				}
				ExceptionCode exceptionCode = getOucLevelsWb().insertRecord(oucLevelsVb);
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
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			
			String oucchecked01=request.getParameter("chk1");
			String oucchecked02=request.getParameter("chk2");
			String oucchecked03=request.getParameter("chk3");
			String oucchecked04=request.getParameter("chk4");
			
			if(oucchecked01!="" && oucchecked01!=null ){
				oucLevelsVb.getOucLevel01Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel01Vb().setChecked(false);
			}
			if(oucchecked02!="" && oucchecked02!=null ){
				oucLevelsVb.getOucLevel02Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel02Vb().setChecked(false);
			}
			if(oucchecked03!="" && oucchecked03!=null ){
				oucLevelsVb.getOucLevel03Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel03Vb().setChecked(false);
			}
			if(oucchecked04!="" && oucchecked04!=null ){
				oucLevelsVb.getOucLevel04Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel04Vb().setChecked(false);
			}
			if(oucLevelsVb.getOucLevel01Vb().isChecked()){
			oucLevelsVb.getOucLevel01Vb().setOucNextLevel(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel01Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getOucLevel01Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel01Vb().setOucLevelStatus(oucLevelsVb.getOucLevel01Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel01Vb().setMaker(oucLevelsVb.getOucLevel01Vb().getMaker());
			oucLevelsVb.getOucLevel01Vb().setVerifier(oucLevelsVb.getOucLevel01Vb().getVerifier());
			}  
			if(oucLevelsVb.getOucLevel02Vb().isChecked()){
			oucLevelsVb.getOucLevel02Vb().setOucNextLevel(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel02Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getOucLevel02Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel02Vb().setOucLevelStatus(oucLevelsVb.getOucLevel02Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel02Vb().setMaker(oucLevelsVb.getOucLevel02Vb().getMaker());
			oucLevelsVb.getOucLevel02Vb().setVerifier(oucLevelsVb.getOucLevel02Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel03Vb().isChecked()){
			oucLevelsVb.getOucLevel03Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel03Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getOucLevel03Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel03Vb().setOucLevelStatus(oucLevelsVb.getOucLevel03Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel03Vb().setMaker(oucLevelsVb.getOucLevel03Vb().getMaker());
			oucLevelsVb.getOucLevel03Vb().setVerifier(oucLevelsVb.getOucLevel03Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel04Vb().isChecked()){
			oucLevelsVb.getOucLevel04Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucNextLevel());
			oucLevelsVb.getOucLevel04Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc());
			oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getOucLevel04Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel04Vb().setOucLevelStatus(oucLevelsVb.getOucLevel04Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel04Vb().setMaker(oucLevelsVb.getOucLevel04Vb().getMaker());
			oucLevelsVb.getOucLevel04Vb().setVerifier(oucLevelsVb.getOucLevel04Vb().getVerifier()); 
			}
			ExceptionCode exceptionCode = getOucLevelsWb().modifyRecord(oucLevelsVb);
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
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			String oucchecked01=request.getParameter("chk1");
			String oucchecked02=request.getParameter("chk2");
			String oucchecked03=request.getParameter("chk3");
			String oucchecked04=request.getParameter("chk4");
			
			if(oucchecked01!="" && oucchecked01!=null ){
				oucLevelsVb.getOucLevel01Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel01Vb().setChecked(false);
			}
			
			if(oucchecked02!="" && oucchecked02!=null ){
				oucLevelsVb.getOucLevel02Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel02Vb().setChecked(false);
			}
			if(oucchecked03!="" && oucchecked03!=null ){
				oucLevelsVb.getOucLevel03Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel03Vb().setChecked(false);
			}
			if(oucchecked04!="" && oucchecked04!=null ){
				oucLevelsVb.getOucLevel04Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel04Vb().setChecked(false);
			}
			
			if(oucLevelsVb.getOucLevel01Vb().isChecked()){
			oucLevelsVb.getOucLevel01Vb().setOucNextLevel(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel01Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getOucLevel01Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel01Vb().setOucLevelStatus(oucLevelsVb.getOucLevel01Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel01Vb().setMaker(oucLevelsVb.getOucLevel01Vb().getMaker());
			oucLevelsVb.getOucLevel01Vb().setVerifier(oucLevelsVb.getOucLevel01Vb().getVerifier());
            oucLevelsVb.getOucLevel01Vb().setDateCreation(oucLevelsVb.getDateCreation());
			}  
			if(oucLevelsVb.getOucLevel02Vb().isChecked()){
			oucLevelsVb.getOucLevel02Vb().setOucNextLevel(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel02Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getOucLevel02Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel02Vb().setOucLevelStatus(oucLevelsVb.getOucLevel02Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel02Vb().setMaker(oucLevelsVb.getOucLevel02Vb().getMaker());
			oucLevelsVb.getOucLevel02Vb().setVerifier(oucLevelsVb.getOucLevel02Vb().getVerifier());
            oucLevelsVb.getOucLevel02Vb().setDateCreation(oucLevelsVb.getDateCreation());
			}
			if(oucLevelsVb.getOucLevel03Vb().isChecked()){
			oucLevelsVb.getOucLevel03Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel03Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getOucLevel03Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel03Vb().setOucLevelStatus(oucLevelsVb.getOucLevel03Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel03Vb().setMaker(oucLevelsVb.getOucLevel03Vb().getMaker());
			oucLevelsVb.getOucLevel03Vb().setVerifier(oucLevelsVb.getOucLevel03Vb().getVerifier());
            oucLevelsVb.getOucLevel03Vb().setDateCreation(oucLevelsVb.getDateCreation());
			}
			if(oucLevelsVb.getOucLevel04Vb().isChecked()){
			oucLevelsVb.getOucLevel04Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucNextLevel());
			oucLevelsVb.getOucLevel04Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc());
			oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getOucLevel04Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel04Vb().setOucLevelStatus(oucLevelsVb.getOucLevel04Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel04Vb().setMaker(oucLevelsVb.getOucLevel04Vb().getMaker());
			oucLevelsVb.getOucLevel04Vb().setVerifier(oucLevelsVb.getOucLevel04Vb().getVerifier()); 
            oucLevelsVb.getOucLevel04Vb().setDateCreation(oucLevelsVb.getDateCreation());
			}
			ExceptionCode exceptionCode = getOucLevelsWb().deleteRecord(oucLevelsVb);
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
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			String oucchecked01=request.getParameter("chk1");
			String oucchecked02=request.getParameter("chk2");
			String oucchecked03=request.getParameter("chk3");
			String oucchecked04=request.getParameter("chk4");
			
			if(oucchecked01!="" && oucchecked01!=null ){
				oucLevelsVb.getOucLevel01Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel01Vb().setChecked(false);
			}
			
			if(oucchecked02!="" && oucchecked02!=null ){
				oucLevelsVb.getOucLevel02Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel02Vb().setChecked(false);
			}
			if(oucchecked03!="" && oucchecked03!=null ){
				oucLevelsVb.getOucLevel03Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel03Vb().setChecked(false);
			}
			if(oucchecked04!="" && oucchecked04!=null ){
				oucLevelsVb.getOucLevel04Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel04Vb().setChecked(false);
			}
			
			if(oucLevelsVb.getOucLevel01Vb().isChecked()){
			oucLevelsVb.getOucLevel01Vb().setOucNextLevel(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel01Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getOucLevel01Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel01Vb().setOucLevelStatus(oucLevelsVb.getOucLevel01Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel01Vb().setMaker(oucLevelsVb.getOucLevel01Vb().getMaker());
			oucLevelsVb.getOucLevel01Vb().setVerifier(oucLevelsVb.getOucLevel01Vb().getVerifier());
			}  
			if(oucLevelsVb.getOucLevel02Vb().isChecked()){
			oucLevelsVb.getOucLevel02Vb().setOucNextLevel(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel02Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getOucLevel02Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel02Vb().setOucLevelStatus(oucLevelsVb.getOucLevel02Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel02Vb().setMaker(oucLevelsVb.getOucLevel02Vb().getMaker());
			oucLevelsVb.getOucLevel02Vb().setVerifier(oucLevelsVb.getOucLevel02Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel03Vb().isChecked()){
			oucLevelsVb.getOucLevel03Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel03Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getOucLevel03Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel03Vb().setOucLevelStatus(oucLevelsVb.getOucLevel03Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel03Vb().setMaker(oucLevelsVb.getOucLevel03Vb().getMaker());
			oucLevelsVb.getOucLevel03Vb().setVerifier(oucLevelsVb.getOucLevel03Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel04Vb().isChecked()){
			oucLevelsVb.getOucLevel04Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucNextLevel());
			oucLevelsVb.getOucLevel04Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc());
			oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getOucLevel04Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel04Vb().setOucLevelStatus(oucLevelsVb.getOucLevel04Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel04Vb().setMaker(oucLevelsVb.getOucLevel04Vb().getMaker());
			oucLevelsVb.getOucLevel04Vb().setVerifier(oucLevelsVb.getOucLevel04Vb().getVerifier()); 
			}
			ExceptionCode exceptionCode = getOucLevelsWb().reject(oucLevelsVb);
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
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			String oucchecked01=request.getParameter("chk1");
			String oucchecked02=request.getParameter("chk2");
			String oucchecked03=request.getParameter("chk3");
			String oucchecked04=request.getParameter("chk4");
			
			if(oucchecked01!="" && oucchecked01!=null ){
				oucLevelsVb.getOucLevel01Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel01Vb().setChecked(false);
			}
			
			if(oucchecked02!="" && oucchecked02!=null ){
				oucLevelsVb.getOucLevel02Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel02Vb().setChecked(false);
			}
			if(oucchecked03!="" && oucchecked03!=null ){
				oucLevelsVb.getOucLevel03Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel03Vb().setChecked(false);
			}
			if(oucchecked04!="" && oucchecked04!=null ){
				oucLevelsVb.getOucLevel04Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel04Vb().setChecked(false);
			}
			
			if(oucLevelsVb.getOucLevel01Vb().isChecked()){
			oucLevelsVb.getOucLevel01Vb().setOucNextLevel(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel01Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getOucLevel01Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel01Vb().setOucLevelStatus(oucLevelsVb.getOucLevel01Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel01Vb().setMaker(oucLevelsVb.getOucLevel01Vb().getMaker());
			oucLevelsVb.getOucLevel01Vb().setVerifier(oucLevelsVb.getOucLevel01Vb().getVerifier());
			}  
			if(oucLevelsVb.getOucLevel02Vb().isChecked()){
			oucLevelsVb.getOucLevel02Vb().setOucNextLevel(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel02Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getOucLevel02Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel02Vb().setOucLevelStatus(oucLevelsVb.getOucLevel02Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel02Vb().setMaker(oucLevelsVb.getOucLevel02Vb().getMaker());
			oucLevelsVb.getOucLevel02Vb().setVerifier(oucLevelsVb.getOucLevel02Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel03Vb().isChecked()){
			oucLevelsVb.getOucLevel03Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel03Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getOucLevel03Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel03Vb().setOucLevelStatus(oucLevelsVb.getOucLevel03Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel03Vb().setMaker(oucLevelsVb.getOucLevel03Vb().getMaker());
			oucLevelsVb.getOucLevel03Vb().setVerifier(oucLevelsVb.getOucLevel03Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel04Vb().isChecked()){
			oucLevelsVb.getOucLevel04Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucNextLevel());
			oucLevelsVb.getOucLevel04Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc());
			oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getOucLevel04Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel04Vb().setOucLevelStatus(oucLevelsVb.getOucLevel04Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel04Vb().setMaker(oucLevelsVb.getOucLevel04Vb().getMaker());
			oucLevelsVb.getOucLevel04Vb().setVerifier(oucLevelsVb.getOucLevel04Vb().getVerifier()); 
			}
			ExceptionCode exceptionCode = getOucLevelsWb().approve(oucLevelsVb);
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
			modelAndView = new ModelAndView("OucLevelsPop1");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			String oucchecked01=request.getParameter("chk1");
			String oucchecked02=request.getParameter("chk2");
			String oucchecked03=request.getParameter("chk3");
			String oucchecked04=request.getParameter("chk4");
			
			if(oucchecked01!="" && oucchecked01!=null ){
				oucLevelsVb.getOucLevel01Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel01Vb().setChecked(false);
			}
			
			if(oucchecked02!="" && oucchecked02!=null ){
				oucLevelsVb.getOucLevel02Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel02Vb().setChecked(false);
			}
			if(oucchecked03!="" && oucchecked03!=null ){
				oucLevelsVb.getOucLevel03Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel03Vb().setChecked(false);
			}
			if(oucchecked04!="" && oucchecked04!=null ){
				oucLevelsVb.getOucLevel04Vb().setChecked(true);
			}else{
				oucLevelsVb.getOucLevel04Vb().setChecked(false);
			}
			
			if(oucLevelsVb.getOucLevel01Vb().isChecked()){
			oucLevelsVb.getOucLevel01Vb().setOucNextLevel(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel01Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel02Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getOucLevel01Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel01Vb().setOucLevelStatus(oucLevelsVb.getOucLevel01Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel01Vb().setMaker(oucLevelsVb.getOucLevel01Vb().getMaker());
			oucLevelsVb.getOucLevel01Vb().setVerifier(oucLevelsVb.getOucLevel01Vb().getVerifier());
			}  
			if(oucLevelsVb.getOucLevel02Vb().isChecked()){
			oucLevelsVb.getOucLevel02Vb().setOucNextLevel(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel02Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel03Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getOucLevel02Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel02Vb().setOucLevelStatus(oucLevelsVb.getOucLevel02Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel02Vb().setMaker(oucLevelsVb.getOucLevel02Vb().getMaker());
			oucLevelsVb.getOucLevel02Vb().setVerifier(oucLevelsVb.getOucLevel02Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel03Vb().isChecked()){
			oucLevelsVb.getOucLevel03Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevel());
			oucLevelsVb.getOucLevel03Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucCurrentLevelDesc());
			oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getOucLevel03Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel03Vb().setOucLevelStatus(oucLevelsVb.getOucLevel03Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel03Vb().setMaker(oucLevelsVb.getOucLevel03Vb().getMaker());
			oucLevelsVb.getOucLevel03Vb().setVerifier(oucLevelsVb.getOucLevel03Vb().getVerifier());
			}
			if(oucLevelsVb.getOucLevel04Vb().isChecked()){
			oucLevelsVb.getOucLevel04Vb().setOucNextLevel(oucLevelsVb.getOucLevel04Vb().getOucNextLevel());
			oucLevelsVb.getOucLevel04Vb().setOucNextLevelDesc(oucLevelsVb.getOucLevel04Vb().getOucNextLevelDesc());
			oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getOucLevel04Vb().getRecordIndicator());
			oucLevelsVb.getOucLevel04Vb().setOucLevelStatus(oucLevelsVb.getOucLevel04Vb().getOucLevelStatus());
			oucLevelsVb.getOucLevel04Vb().setMaker(oucLevelsVb.getOucLevel04Vb().getMaker());
			oucLevelsVb.getOucLevel04Vb().setVerifier(oucLevelsVb.getOucLevel04Vb().getVerifier()); 
			}
			if(oucLevelsVb.getOucLevel01Vb().getRecordIndicator() == -1){
			oucLevelsVb.getOucLevel01Vb().setRecordIndicator(oucLevelsVb.getRecordIndicator());
			}
			if(oucLevelsVb.getOucLevel02Vb().getRecordIndicator() == -1){
			oucLevelsVb.getOucLevel02Vb().setRecordIndicator(oucLevelsVb.getRecordIndicator());
			}
			if(oucLevelsVb.getOucLevel03Vb().getRecordIndicator() == -1){
			oucLevelsVb.getOucLevel03Vb().setRecordIndicator(oucLevelsVb.getRecordIndicator());
			}
			if(oucLevelsVb.getOucLevel01Vb().getRecordIndicator() == -1){
			oucLevelsVb.getOucLevel04Vb().setRecordIndicator(oucLevelsVb.getRecordIndicator());
			}
			List<OucLevelsVb> queryList = getOucLevelsWb().getQueryPopupResults(oucLevelsVb);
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
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			
			ExceptionCode exceptionCode = getOucLevelsWb().getQueryResults(oucLevelsVb);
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
			OucLevelVb oucLevelsVb = new OucLevelVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getOucLevelsWb().reviewRecord(oucLevelsVb,Integer.parseInt(oucLevelsVb.getOucNextLevelDesc()));
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<OucLevelsVb> genrateLiist(HttpServletRequest request){
		List<OucLevelsVb> list = new ArrayList<OucLevelsVb>();
		OucLevelsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new OucLevelsVb();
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
			modelAndView = new ModelAndView("OucLevels");
			ArrayList arrayList = getOucLevelsWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("OucLevels");
			OucLevelsVb oucLevelsVb = new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			modelAndView = new ModelAndView("OucLevels");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
