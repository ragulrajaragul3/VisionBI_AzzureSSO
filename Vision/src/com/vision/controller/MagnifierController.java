package com.vision.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.authentication.SessionContextHolder;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.MagnifierResultVb;
import com.vision.wb.MagnifierWb;

public class MagnifierController extends MultiActionController{
	MagnifierWb magnifierWb;
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}
	public ModelAndView magnifierQuery(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MagnifierWinow");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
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
				String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
				magnifierResultVb.setOrderByCond(orderBy);
				List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
				magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
				exceptionCode.setOtherInfo(magnifierResultVb);
				exceptionCode.setResponse(queryList);
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}else{
				exceptionCode.setErrorMsg("Resend");
				System.out.println(request.getParameter("query"));
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView magnifierQuery1(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MagnifierWindowLevels");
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
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);			
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView magnifierQueryChargeId(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MagnifierWindowChargeId");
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
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView magnifierQueryMgtLines(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MagnifierWindowMgtLines");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	 
	public ModelAndView magnifierQuery4(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
 			modelAndView = new ModelAndView("MagnifierWinow1");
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
			magnifierResultVb.setQuery(magnifierResultVb.getQuery());
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView magnifierReportLine(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
 			modelAndView = new ModelAndView("MagWindowReportLine");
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
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView magnifierLocal(HttpServletRequest request,HttpServletResponse response){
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
			String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
			magnifierResultVb.setOrderByCond(orderBy);
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery()+" "+orderBy);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView magnifierStackQuery(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("StakeholderMag");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				String whereConditions = magnifierResultVb.getQuery();
				String seletQuery = "SELECT COUNTRY, LE_BOOK, LEB_DESCRIPTION FROM LE_BOOK WHERE LEB_STATUS = 0  ";
				if(ValidationUtil.isValid(SessionContextHolder.getContext().getUpdateRestrictionLeBook())){
					seletQuery = seletQuery+ "AND COUNTRY =  '"+SessionContextHolder.getContext().getCountry()+"' LE_BOOK = '"+SessionContextHolder.getContext().getLeBook()+"' ";
				}
				seletQuery = seletQuery + whereConditions;
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
				magnifierResultVb.setOrderByCond("ORDER BY ");
				
				magnifierResultVb.setQuery(seletQuery);
				if(magnifierResultVb.getQuery().contains("------")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("------", "+"));
				}
				if(magnifierResultVb.getQuery().contains("LIKE UPPER(___")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'%")); 
				}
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
				String orderBy = magnifierResultVb.getQuery().substring(magnifierResultVb.getQuery().indexOf("ORDER BY"),magnifierResultVb.getQuery().length());
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().substring(0, magnifierResultVb.getQuery().indexOf("ORDER BY")));
				magnifierResultVb.setOrderByCond(orderBy);
				
//					magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
					List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
					magnifierResultVb.setQuery(whereConditions);
					exceptionCode.setOtherInfo(magnifierResultVb);
					exceptionCode.setResponse(queryList);
					modelAndView.addObject("ExceptionCode", exceptionCode);
			}else{
				exceptionCode.setErrorMsg("Resend");
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView magnifierQueryDrillDownProp(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("MagnifierWinowDrillDownPop");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			if(ValidationUtil.isValid(magnifierResultVb.getQuery())){
				if(magnifierResultVb.getQuery().contains("------")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("------", "+"));
				}
				if(magnifierResultVb.getQuery().contains("LIKE UPPER(___")){
					magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'%")); 
				}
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
				List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
				exceptionCode.setOtherInfo(magnifierResultVb);
				exceptionCode.setResponse(queryList);
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}else{
				exceptionCode.setErrorMsg("Resend");
				modelAndView.addObject("ExceptionCode", exceptionCode);
			}
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}