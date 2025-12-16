package com.vision.controller;

import java.text.DecimalFormat;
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
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.wb.SelfAppraisalReviewWb;

public class SelfAppraisalReviewController extends MultiActionController {
	
	private SelfAppraisalReviewWb selfAppraisalReviewWb;
	
		
	public SelfAppraisalReviewWb getSelfAppraisalReviewWb() {
		return selfAppraisalReviewWb;
	}
	public void setSelfAppraisalReviewWb(SelfAppraisalReviewWb selfAppraisalReviewWb) {
		this.selfAppraisalReviewWb = selfAppraisalReviewWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			session.removeAttribute("pageLoadValues");
			modelAndView = new ModelAndView("SelfAppraisalReview");
			ArrayList arrayList = getSelfAppraisalReviewWb().getPageLoadValues();
			ExceptionCode exceptionCode = (ExceptionCode)arrayList.get(1);
			ArrayList<SelfAppraisalReviewVb> arrayListKpi = (ArrayList)exceptionCode.getResponse();
			if(arrayListKpi != null && arrayListKpi.size() > 0){
				int CategoryTemp = arrayListKpi.get(0).getCategory();
				ArrayList<SelfAppraisalReviewVb> TempAC = new ArrayList();
				for(SelfAppraisalReviewVb apStatusReportVb:arrayListKpi){
					if(CategoryTemp != apStatusReportVb.getCategory()){
						SelfAppraisalReviewVb newAppraisalVb = new SelfAppraisalReviewVb();
						newAppraisalVb.setNewRecord(true);
						newAppraisalVb.setCategory(CategoryTemp);
						TempAC.add(newAppraisalVb);
						SelfAppraisalReviewVb appraisalTempVb = new SelfAppraisalReviewVb();
						TempAC.add(appraisalTempVb);
						TempAC.add(apStatusReportVb);
						CategoryTemp = apStatusReportVb.getCategory();
					}else{
						CategoryTemp = apStatusReportVb.getCategory();
						TempAC.add(apStatusReportVb);
					}
				}
				SelfAppraisalReviewVb tmpVb = new SelfAppraisalReviewVb();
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
					categoryTmp = arrayListKpi.get(0).getCategory();
					int processStatus = arrayListKpi.get(0).getProcessStatus(); 
					for(SelfAppraisalReviewVb detailsVb:TempAC){
						if(!detailsVb.isNewRecord() && ValidationUtil.isValid(detailsVb.getComputedWeightage()) && processStatus == 6){
							double tempComp = Double.parseDouble(detailsVb.getComputedWeightage());
							computedValueByCat += tempComp;
							actualWeightageByCategory += Double.parseDouble(detailsVb.getWeightage());
						}else if(!detailsVb.isNewRecord() && ValidationUtil.isValid(detailsVb.getWeightage()) && processStatus!=6){
							actualWeightageByCategory += Double.parseDouble(detailsVb.getWeightage());
						}
						else if(detailsVb.isNewRecord() && categoryTmp == detailsVb.getCategory()){
							String convCompWeighatage  = df.format(computedValueByCat);
							String convActualWeightage = df.format(actualWeightageByCategory);
							detailsVb.setComputedWeightage(convCompWeighatage);
							detailsVb.setWeightage(convActualWeightage);
							sumOfTotalActualWeightage += Double.parseDouble(detailsVb.getWeightage());
							sumOfTotalComputedWeightage += Double.parseDouble(detailsVb.getComputedWeightage());
							computedValueByCat = 0;
							actualWeightageByCategory = 0;
						}
						categoryTmp = detailsVb.getCategory();
					}
				}
				arrayList.add(TempAC);
			}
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
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<SelfAppraisalReviewVb> appraiserList = new ArrayList<SelfAppraisalReviewVb>();
		List<SelfAppraisalReviewVb> kpiList = new ArrayList<SelfAppraisalReviewVb>();
		try{
			modelAndView = new ModelAndView("SelfAppraisalReview");
			SelfAppraisalReviewVb selfAppraisalReviewVb=new SelfAppraisalReviewVb();
			ServletRequestDataBinder binder = createBinder(request, selfAppraisalReviewVb);
			binder.bind(request);
			appraiserList = genrateListAppraiser(request, selfAppraisalReviewVb);
			kpiList = genrateListKpi(request, selfAppraisalReviewVb);
			exceptionCode.setRequest(appraiserList);
			exceptionCode.setResponse(kpiList);
			ExceptionCode exceptionCode1 = getSelfAppraisalReviewWb().modifyRecord(exceptionCode, kpiList);
			exceptionCode1.setActionType("Modify");
			exceptionCode.setOtherInfo(selfAppraisalReviewVb);
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SelfAppraisalReview");
			SelfAppraisalReviewVb finMthBalancesVb =new SelfAppraisalReviewVb();
			ServletRequestDataBinder binder = createBinder(request, finMthBalancesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<SelfAppraisalReviewVb> genrateListAppraiser(HttpServletRequest request, SelfAppraisalReviewVb vObjMain){
		List<SelfAppraisalReviewVb> listAppraiser = new ArrayList<SelfAppraisalReviewVb>();
		SelfAppraisalReviewVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtOffsetAppraiser"));
		for(int i = 0; i<recordCount; i++){
			vObject = new SelfAppraisalReviewVb();
			
			if(request.getParameter("txtAppriseeReviewStatus"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("txtAppriseeReviewStatus"+i)))
					vObject.setAppriseeReviewStatus(Integer.parseInt(request.getParameter("txtAppriseeReviewStatus"+i)));
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getDefinitionId()!=null)
				vObject.setDefinitionId(vObjMain.getDefinitionId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(request.getParameter("txtAppraiserId"+i) != null)
				vObject.setAppraiserId(request.getParameter("txtAppraiserId"+i));
			if(request.getParameter("txtRoutingSequence"+i) != null)
				vObject.setRoutingSequence(request.getParameter("txtRoutingSequence"+i));
			if(request.getParameter("txtAppraiserName"+i) != null)
				vObject.setAppraiserName(request.getParameter("txtAppraiserName"+i));
			if(request.getParameter("txtAppraiserDesgn"+i) != null)
				vObject.setAppraiserDesgn(request.getParameter("txtAppraiserDesgn"+i));
			if(request.getParameter("txtAppraiserWeightage"+i) != null)
				vObject.setAppraiserWeightage(request.getParameter("txtAppraiserWeightage"+i));
			if(vObjMain.getVersionId()!=null)
				vObject.setVersionId(vObjMain.getVersionId());
			if(request.getParameter("txtAppraiseReviewComments"+i) != null)
				vObject.setAppraiseReviewComments(request.getParameter("txtAppraiseReviewComments"+i));
			if(request.getParameter("txtMakerAppraiser"+i) != null)
				vObject.setMakerName(request.getParameter("txtMakerAppraiser"+i));
			
			listAppraiser.add(vObject);
		}
		return listAppraiser;
	}
	public List<SelfAppraisalReviewVb> genrateListKpi(HttpServletRequest request, SelfAppraisalReviewVb vObjMain){
		List<SelfAppraisalReviewVb> listKpi = new ArrayList<SelfAppraisalReviewVb>();
		SelfAppraisalReviewVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtOffsetKpi"));
		for(int i = 0; i<recordCount; i++){
			vObject = new SelfAppraisalReviewVb();
			
			if(request.getParameter("txtKpiId"+i)!=null)
				vObject.setKpiId(request.getParameter("txtKpiId"+i));
			if(vObject.getKpiId().equalsIgnoreCase("null"))
				vObject.setKpiId(null);
			if(request.getParameter("txtReviewStatus"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("txtReviewStatus"+i)))
					vObject.setReviewStatus(Integer.parseInt(request.getParameter("txtReviewStatus"+i)));
			if(request.getParameter("txtComments"+i) != null)
				vObject.setComments(request.getParameter("txtComments"+i));
			if(request.getParameter("txtMakerName"+i) != null)
				vObject.setMakerName(request.getParameter("txtMakerName"+i));
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getDefinitionId()!=null)
				vObject.setDefinitionId(vObjMain.getDefinitionId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(vObjMain.getVersionId()!=null)
				vObject.setVersionId(vObjMain.getVersionId());
			listKpi.add(vObject);
		}
		
		return listKpi;
	}
}
