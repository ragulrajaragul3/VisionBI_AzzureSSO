package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.jcraft.jsch.Session;
import com.vision.dao.KriDefinitionsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.LossEventDetailsVb;
import com.vision.vb.NumSubTabVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.LossEventCatWb;
import com.vision.wb.LossEventDetailsWb;
import com.vision.vb.LossEventDetailsVb;

public class LossEventDetailsController extends MultiActionController{
	
	private LossEventDetailsWb lossEventDetailsWb;
	
	private KriDefinitionsDao kriDefinitionsDao;
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LossEventDetailsPop1");
			LossEventDetailsVb lossEventDetailsVb=new LossEventDetailsVb();
			lossEventDetailsVb.setRecordIndicator(0);
			ServletRequestDataBinder binder = createBinder(request, lossEventDetailsVb);
			binder.bind(request);
			List<LossEventDetailsVb> queryList = getLossEventDetailsWb().getQueryPopupResults(lossEventDetailsVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("LossEventDetails");
			LossEventDetailsVb lossEventDetailsVb=new LossEventDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventDetailsVb);
			binder.bind(request);
			if(ValidationUtil.isValid(lossEventDetailsVb.getGrossSale())){
				lossEventDetailsVb.setGrossSale(lossEventDetailsVb.getGrossSale().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(lossEventDetailsVb.getUnrealizedLoss())){
				lossEventDetailsVb.setUnrealizedLoss(lossEventDetailsVb.getUnrealizedLoss().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(lossEventDetailsVb.getDirectRecoveries())){
				lossEventDetailsVb.setDirectRecoveries(lossEventDetailsVb.getDirectRecoveries().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(lossEventDetailsVb.getInsuranceRecoveries())){
				lossEventDetailsVb.setInsuranceRecoveries(lossEventDetailsVb.getInsuranceRecoveries().replaceAll(",", ""));
			}
			ExceptionCode exceptionCode = getLossEventDetailsWb().insertRecord(lossEventDetailsVb);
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
			modelAndView = new ModelAndView("LossEventDetails");
			LossEventDetailsVb lossEventDetailsVb=new LossEventDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventDetailsVb);
			binder.bind(request);
			if(ValidationUtil.isValid(lossEventDetailsVb.getGrossSale())){
				lossEventDetailsVb.setGrossSale(lossEventDetailsVb.getGrossSale().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(lossEventDetailsVb.getUnrealizedLoss())){
				lossEventDetailsVb.setUnrealizedLoss(lossEventDetailsVb.getUnrealizedLoss().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(lossEventDetailsVb.getDirectRecoveries())){
				lossEventDetailsVb.setDirectRecoveries(lossEventDetailsVb.getDirectRecoveries().replaceAll(",", ""));
			}
			if(ValidationUtil.isValid(lossEventDetailsVb.getInsuranceRecoveries())){
				lossEventDetailsVb.setInsuranceRecoveries(lossEventDetailsVb.getInsuranceRecoveries().replaceAll(",", ""));
			}
			ExceptionCode exceptionCode = getLossEventDetailsWb().modifyRecord(lossEventDetailsVb);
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
			modelAndView = new ModelAndView("LossEventDetails");
			LossEventDetailsVb lossEventDetailsVb=new LossEventDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventDetailsVb);
			binder.bind(request);
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfOccurence())){
				lossEventDetailsVb.setDateOfOccurence("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfDiscovery())){
				lossEventDetailsVb.setDateOfDiscovery("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfAccounting())){
				lossEventDetailsVb.setDateOfAccounting("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfContigentLiablity())){
				lossEventDetailsVb.setDateOfContigentLiablity("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfContigentSettlement())){
				lossEventDetailsVb.setDateOfContigentSettlement("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfFirstRiskTranPay())){
				lossEventDetailsVb.setDateOfFirstRiskTranPay("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDateOfLastRiskTranPay())){
				lossEventDetailsVb.setDateOfLastRiskTranPay("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getGrossSale())){
				lossEventDetailsVb.setGrossSale("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getUnrealizedLoss())){
				lossEventDetailsVb.setUnrealizedLoss("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getDirectRecoveries())){
				lossEventDetailsVb.setDirectRecoveries("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getInsuranceRecoveries())){
				lossEventDetailsVb.setInsuranceRecoveries("");
			}
			if(!ValidationUtil.isValid(lossEventDetailsVb.getRemarks())){
				lossEventDetailsVb.setRemarks("");
			}
			ExceptionCode exceptionCode = getLossEventDetailsWb().deleteRecord(lossEventDetailsVb);
			exceptionCode.setActionType("Delete");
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
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LossEventDetails");
			LossEventDetailsVb lossEventDetailsVb=new LossEventDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventDetailsVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getLossEventDetailsWb().getQueryResults(lossEventDetailsVb);
			LossEventDetailsVb tmpVb = (LossEventDetailsVb)exceptionCode.getOtherInfo();
			List<NumSubTabVb> subCatg = getKriDefinitionsDao().getSubCategoryByCategory(Integer.toString(tmpVb.getLossCatgId()));
			session.setAttribute("subCatg", subCatg);
			lossEventDetailsVb.setRecordIndicator(0);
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
			modelAndView = new ModelAndView("LossEventDetails");
			LossEventDetailsVb lossEventDetailsVb=new LossEventDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, lossEventDetailsVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LossEventDetails");
			ArrayList arrayList = getLossEventDetailsWb().getPageLoadValues();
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
	public LossEventDetailsWb getLossEventDetailsWb() {
		return lossEventDetailsWb;
	}

	public void setLossEventDetailsWb(LossEventDetailsWb lossEventDetailsWb) {
		this.lossEventDetailsWb = lossEventDetailsWb;
	}

	public KriDefinitionsDao getKriDefinitionsDao() {
		return kriDefinitionsDao;
	}

	public void setKriDefinitionsDao(KriDefinitionsDao kriDefinitionsDao) {
		this.kriDefinitionsDao = kriDefinitionsDao;
	}
	
	
}
