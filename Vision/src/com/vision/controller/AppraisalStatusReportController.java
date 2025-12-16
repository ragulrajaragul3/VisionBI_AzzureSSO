package com.vision.controller;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.ibm.icu.math.BigDecimal;
import com.vision.wb.AppraisalStatusReportWb;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.AccountsVb;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucAttributesVb;

public class AppraisalStatusReportController  extends MultiActionController {
	
	private AppraisalStatusReportWb appraisalStatusReportWb; 
	
	public AppraisalStatusReportWb getAppraisalStatusReportWb() {
		return appraisalStatusReportWb;
	}

	public void setAppraisalStatusReportWb(
			AppraisalStatusReportWb appraisalStatusReportWb) {
		this.appraisalStatusReportWb = appraisalStatusReportWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AppraisalStatusReport");
			ArrayList arrayList = getAppraisalStatusReportWb().getPageLoadValues();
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
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AppraisalStatusReport");
			AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, appraisalStatusReportVb);
			binder.bind(request);
			appraisalStatusReportVb.setMaxRecords(25);
			ExceptionCode exceptionCode = getAppraisalStatusReportWb().getQueryResults(appraisalStatusReportVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView workFlowView(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("WorkFlowViewPop1");
			AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, appraisalStatusReportVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAppraisalStatusReportWb().getQueryResultForWorkFlow(appraisalStatusReportVb);
			exceptionCode.setActionType("QueryResults");
			session.setAttribute("queryPopupList", exceptionCode);
		return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView performanceRating(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("PerformanceAppraisalRating");
			AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, appraisalStatusReportVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAppraisalStatusReportWb().getQueryResultForRating(appraisalStatusReportVb);
			ArrayList<AppraisalStatusReportVb> collTemp = (ArrayList)exceptionCode.getResponse();
			int CategoryTemp = collTemp.get(0).getCategory();
			ArrayList<AppraisalStatusReportVb> TempAC = new ArrayList();
			for(AppraisalStatusReportVb apStatusReportVb:collTemp){
				if(CategoryTemp != apStatusReportVb.getCategory()){
					AppraisalStatusReportVb newAppraisalVb = new AppraisalStatusReportVb();
					newAppraisalVb.setNewRecord(true);
					newAppraisalVb.setCategory(CategoryTemp);
					TempAC.add(newAppraisalVb);
					AppraisalStatusReportVb appraisalTempVb = new AppraisalStatusReportVb();
					TempAC.add(appraisalTempVb);
					TempAC.add(apStatusReportVb);
					CategoryTemp = apStatusReportVb.getCategory();
				}else{
					CategoryTemp = apStatusReportVb.getCategory();
					TempAC.add(apStatusReportVb);
				}
			}
			AppraisalStatusReportVb tmpVb = new AppraisalStatusReportVb();
			tmpVb.setCategory(CategoryTemp);
			tmpVb.setNewRecord(true);
			TempAC.add(tmpVb);
			//Calculation
			double sumOfTotalComputedWeightage = 0;
			double computedValueByCat = 0;
			double actualWeightageByCategory = 0;
			int categoryTmp=0;
			double sumOfTotalActualWeightage = 0;
			DecimalFormat df = new DecimalFormat("0.00");
			if(TempAC!=null && TempAC.size()>0){
				categoryTmp = collTemp.get(0).getCategory();
				for(AppraisalStatusReportVb detailsVb:TempAC){
					if(detailsVb.getCategory()!=-1){
					if(!detailsVb.isNewRecord() && detailsVb.getActualWeightage()!=null){
						double tempComp = Double.parseDouble(detailsVb.getActualWeightage());
						computedValueByCat += tempComp;
						actualWeightageByCategory += Double.parseDouble(detailsVb.getWeigtage());
					}else if(detailsVb.isNewRecord() && categoryTmp == detailsVb.getCategory()){
						String convCompWeighatage  = df.format(computedValueByCat);
						String convActualWeightage = df.format(actualWeightageByCategory);
						detailsVb.setActualWeightage(convCompWeighatage);
						detailsVb.setWeigtage(convActualWeightage);
						sumOfTotalActualWeightage += Double.parseDouble(detailsVb.getWeigtage());
						sumOfTotalComputedWeightage += Double.parseDouble(detailsVb.getActualWeightage());
						computedValueByCat = 0;
						actualWeightageByCategory = 0;
					}
					categoryTmp = detailsVb.getCategory();
					}
				}
			}
			exceptionCode.setResponse(TempAC);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("queryRatingDetail", exceptionCode);
		return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approveProcess(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("WorkFlowViewPop1");
			AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, appraisalStatusReportVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAppraisalStatusReportWb().approve(appraisalStatusReportVb);
			exceptionCode.setActionType("Approve");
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
			modelAndView = new ModelAndView("AppraisalStatusReport");
			AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb(); 
			ServletRequestDataBinder binder = createBinder(request, appraisalStatusReportVb);
			if(session.getAttribute("pageLoadValues")!=null){
				List<Object> list =  (ArrayList<Object>)session.getAttribute("pageLoadValues");
				list.remove(1);
				list.add(new AppraisalStatusReportVb());
			}
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApproveProcess(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<AppraisalStatusReportVb> list = null;
		try{
			modelAndView = new ModelAndView("AppraisalStatusReport");
			AppraisalStatusReportVb appraisalStatusReportVb = new AppraisalStatusReportVb();
			ServletRequestDataBinder binder = createBinder(request, appraisalStatusReportVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getAppraisalStatusReportWb().bulkApprove(genrateLiist(request), appraisalStatusReportVb);
			if(exceptionCode.getResponse() == null){
				exceptionCode.setResponse(genrateLiist(request));
			}
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
		public List<AppraisalStatusReportVb> genrateLiist(HttpServletRequest request){
			List<AppraisalStatusReportVb> list = new ArrayList<AppraisalStatusReportVb>();
			AppraisalStatusReportVb vObject;
			int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
			for(int i = 0; i<recordCount; i++){
				vObject = new AppraisalStatusReportVb();
				if(request.getParameter("txtStaffId"+i) != null)
					vObject.setStaffId(request.getParameter("txtStaffId"+i));
				if(request.getParameter("txtStaffIdName"+i) != null)
					vObject.setStaffIdName(request.getParameter("txtStaffIdName"+i));
				if(request.getParameter("txtDoj"+i) != null)
					vObject.setDoj(request.getParameter("txtDoj"+i));
				if(request.getParameter("txtVisionOucDesc"+i) != null)
					vObject.setVisionOucDesc(request.getParameter("txtVisionOucDesc"+i));
				if(request.getParameter("txtDesignation"+i) != null)
					vObject.setDesignation(request.getParameter("txtDesignation"+i));
				if(request.getParameter("txtKpiVersionId"+i) != null)
					vObject.setKpiVersionId(request.getParameter("txtKpiVersionId"+i));
				if(request.getParameter("txtDefinitionId"+i) != null)
					vObject.setDefinitionId(request.getParameter("txtDefinitionId"+i));
				if(request.getParameter("txtCountry"+i) != null)
					vObject.setCountry(request.getParameter("txtCountry"+i));
				if(request.getParameter("txtLeBook"+i) != null)
					vObject.setLeBook(request.getParameter("txtLeBook"+i));
				if(request.getParameter("txtAppraisalStatus"+i) != null)
					vObject.setAppraisalStatus(Integer.parseInt(request.getParameter("txtAppraisalStatus"+i)));
				if(request.getParameter("chk"+i)!=null){
					if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
						vObject.setChecked(true);
						vObject.setRecordIndicator(1);
					}
				}
				list.add(vObject);
			}
			return list;
		}
}
