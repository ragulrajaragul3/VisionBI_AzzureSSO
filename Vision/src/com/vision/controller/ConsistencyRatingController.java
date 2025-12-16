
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
import com.jcraft.jsch.Session;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.KPIProcessRoutingDetailsVb;
import com.vision.vb.KPIProcessRoutingVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.PMTaskListVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.wb.ConsistencyRatingWb;
import com.vision.wb.KPIProcessDefinitionWb;
import com.vision.wb.PMTaskListWb;
import com.vision.dao.KPIProcessDefinitionDetailsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
public class ConsistencyRatingController  extends MultiActionController {
	
	private ConsistencyRatingWb consistencyRatingWb; 
	
	public ConsistencyRatingWb getConsistencyRatingWb() {
		return consistencyRatingWb;
	}
	public void setConsistencyRatingWb(ConsistencyRatingWb consistencyRatingWb) {
		this.consistencyRatingWb = consistencyRatingWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ConsistencyRating");
			ArrayList pmTaskListAC = getConsistencyRatingWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", pmTaskListAC);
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
			modelAndView = new ModelAndView("ConsistencyRating");
			PMTaskListVb pmTaskListVb=new PMTaskListVb();
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView query(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ConsistencyRating");
			PMTaskListVb pmTaskListVb=new PMTaskListVb(); 
			if(request.getParameter("txtCountry") != null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtLeBook") != null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtKpiVersionId") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtKpiDefDesc") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtValueStart") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtVisionOuc") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtVisionOucDesc") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtStaffId") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("txtStaffName") == null)
				pmTaskListVb.setCounrty("");
			if(request.getParameter("lstRoleCode") == null)
				pmTaskListVb.setCounrty("");
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			pmTaskListVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getConsistencyRatingWb().getQueryResults(pmTaskListVb);
			exceptionCode.setActionType("QueryResults");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView pmSelfAssessment(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ConsistencyRatingReview");
			PMTaskListVb pmTaskListVb = new PMTaskListVb(); 
 			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			/*ExceptionCode exceptionCode = getConsistencyRatingWb().getPageLoadValuesForAssessment(pmTaskListVb);*/
			/*ArrayList<KPIProcessDefinitionDetailsVb> resultAC = (ArrayList)exceptionCode.getResponse();
			int category = resultAC.get(0).getCategory();
			ArrayList<KPIProcessDefinitionDetailsVb> tempArrayC = new ArrayList();
			for(KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb:resultAC){
				if(category != kpiProcessDefinitionDetailsVb.getCategory()){
					KPIProcessDefinitionDetailsVb vObje = new KPIProcessDefinitionDetailsVb();
					vObje.setNewRecord(true);
					vObje.setCategory(category);
					tempArrayC.add(vObje);
					KPIProcessDefinitionDetailsVb kpiProcessDetVb = new KPIProcessDefinitionDetailsVb();
					tempArrayC.add(kpiProcessDetVb);
					tempArrayC.add(kpiProcessDefinitionDetailsVb);
					category = kpiProcessDefinitionDetailsVb.getCategory();
				}else{
					category = kpiProcessDefinitionDetailsVb.getCategory();
					tempArrayC.add(kpiProcessDefinitionDetailsVb);
				}
			}
			pmTaskListVb = (PMTaskListVb)exceptionCode.getOtherInfo();
			
			KPIProcessDefinitionDetailsVb tempVb = new KPIProcessDefinitionDetailsVb();
			tempVb.setCategory(category);
			tempVb.setNewRecord(true);
			tempArrayC.add(tempVb);
			ArrayList<KPIProcessDefinitionDetailsVb> collTemp = (ArrayList)exceptionCode.getResponse();
			int CategoryTemp = collTemp.get(0).getCategory();
			ArrayList<KPIProcessDefinitionDetailsVb> TempAC = new ArrayList();
			for(KPIProcessDefinitionDetailsVb apStatusReportVb:collTemp){
				if(CategoryTemp != apStatusReportVb.getCategory()){
					KPIProcessDefinitionDetailsVb newAppraisalVb = new KPIProcessDefinitionDetailsVb();
					newAppraisalVb.setNewRecord(true);
					newAppraisalVb.setCategory(CategoryTemp);
					TempAC.add(newAppraisalVb);
					KPIProcessDefinitionDetailsVb appraisalTempVb = new KPIProcessDefinitionDetailsVb();
					TempAC.add(appraisalTempVb);
					TempAC.add(apStatusReportVb);
					CategoryTemp = apStatusReportVb.getCategory();
				}else{
					CategoryTemp = apStatusReportVb.getCategory();
					TempAC.add(apStatusReportVb);
				}
			}
			KPIProcessDefinitionDetailsVb tmpVb = new KPIProcessDefinitionDetailsVb();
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
				for(KPIProcessDefinitionDetailsVb detailsVb:TempAC){
					if(detailsVb.getCategory()!=-1){
					if(!detailsVb.isNewRecord() && detailsVb.getComputedWeightage()!=null){
						double tempComp = Double.parseDouble(detailsVb.getComputedWeightage());
						computedValueByCat += tempComp;
						actualWeightageByCategory += Double.parseDouble(detailsVb.getWeightage());
					}else if(detailsVb.isNewRecord() && categoryTmp == detailsVb.getCategory()){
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
			}*/
			ExceptionCode exceptionCode = doQueryResults(pmTaskListVb);
			session.setAttribute("tmpSelfAssessValues", exceptionCode);
			modelAndView.addObject("queryRatingDetail", exceptionCode);
		return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//Self Appraisal Submit
	public ModelAndView submitSelfAppraisal(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<KPIProcessDefinitionDetailsVb> kpiList = new ArrayList<KPIProcessDefinitionDetailsVb>();
		try{
			modelAndView = new ModelAndView("SelfAppraisalRating");
			PMTaskListVb pmTaskListVb=new PMTaskListVb();
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb=new KPIProcessDefinitionDetailsVb();
			ServletRequestDataBinder binder1 = createBinder(request, kpiProcessDefinitionDetailsVb);
			binder1.bind(request);
			kpiList = genrateListKpi(request, kpiProcessDefinitionDetailsVb);
			ExceptionCode exceptionCode1 = getConsistencyRatingWb().saveAssessmentResults (pmTaskListVb, kpiList);
			exceptionCode1 = doQueryResults(pmTaskListVb);
			exceptionCode1.setActionType("Save");
			/*exceptionCode1.setResponse(kpiList);
			exceptionCode.setOtherInfo(pmTaskListVb);*/
			modelAndView.addObject("selfAppraisalResultHandler", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	private ExceptionCode doQueryResults(PMTaskListVb pmTaskListVb){
		ExceptionCode exceptionCode = getConsistencyRatingWb().getPageLoadValuesForAssessment(pmTaskListVb);
		ArrayList<KPIProcessDefinitionDetailsVb> resultAC = (ArrayList)exceptionCode.getResponse();
		int category = resultAC.get(0).getCategory();
		ArrayList<KPIProcessDefinitionDetailsVb> tempArrayC = new ArrayList();
		for(KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb:resultAC){
			if(category != kpiProcessDefinitionDetailsVb.getCategory()){
				KPIProcessDefinitionDetailsVb vObje = new KPIProcessDefinitionDetailsVb();
				vObje.setNewRecord(true);
				vObje.setCategory(category);
				tempArrayC.add(vObje);
				KPIProcessDefinitionDetailsVb kpiProcessDetVb = new KPIProcessDefinitionDetailsVb();
				tempArrayC.add(kpiProcessDetVb);
				tempArrayC.add(kpiProcessDefinitionDetailsVb);
				category = kpiProcessDefinitionDetailsVb.getCategory();
			}else{
				category = kpiProcessDefinitionDetailsVb.getCategory();
				tempArrayC.add(kpiProcessDefinitionDetailsVb);
			}
		}
		pmTaskListVb = (PMTaskListVb)exceptionCode.getOtherInfo();
		
		KPIProcessDefinitionDetailsVb tempVb = new KPIProcessDefinitionDetailsVb();
		tempVb.setCategory(category);
		tempVb.setNewRecord(true);
		tempArrayC.add(tempVb);
		
		exceptionCode.setOtherInfo(pmTaskListVb);
		exceptionCode.setResponse(tempArrayC);
		exceptionCode.setActionType("QueryResults");
		return exceptionCode;
	}
	public List<KPIProcessDefinitionDetailsVb> genrateListKpi(HttpServletRequest request, KPIProcessDefinitionDetailsVb vObjMain){
		List<KPIProcessDefinitionDetailsVb> listKpi = new ArrayList<KPIProcessDefinitionDetailsVb>();
		KPIProcessDefinitionDetailsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtOffsetKpi"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KPIProcessDefinitionDetailsVb();
			if(request.getParameter("txtKpiId"+i)!=null)
				vObject.setKpiId(request.getParameter("txtKpiId"+i));
			if(vObject.getKpiId().equalsIgnoreCase("null"))
				vObject.setKpiId(null);
			if(request.getParameter("txtReviewStatus"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("txtReviewStatus"+i)))
					vObject.setAppraiseeReviewStatus(Integer.parseInt(request.getParameter("txtReviewStatus"+i)));
			if(request.getParameter("txtSelfAppraisal"+i) != null)
				vObject.setSelfAppraisal(request.getParameter("txtSelfAppraisal"+i));
			if(request.getParameter("txtMakerName"+i) != null)
				vObject.setMakerName(request.getParameter("txtMakerName"+i));
			if(request.getParameter("txtKpiType"+i) != null)
				vObject.setKpiType(request.getParameter("txtKpiType"+i));
			if(request.getParameter("lstScore"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("lstScore"+i)))
					vObject.setScore(request.getParameter("lstScore"+i));
			if(request.getParameter("txtComputedValue"+i) != null)
				vObject.setComputedValue(request.getParameter("txtComputedValue"+i));
			if(request.getParameter("txtComputedWeightage"+i) != null)
				vObject.setComputedWeightage(request.getParameter("txtComputedWeightage"+i));
			if(request.getParameter("txtWeightage"+i) != null)
				vObject.setWeightage(request.getParameter("txtWeightage"+i));
			if(request.getParameter("txtTarget"+i) != null)
				vObject.setTarget(request.getParameter("txtTarget"+i));
			if(request.getParameter("txtAchievemets"+i) != null)
				vObject.setAchievements(request.getParameter("txtAchievemets"+i));
			if(request.getParameter("txtRemarks"+i) != null)
				vObject.setRemarks(request.getParameter("txtRemarks"+i));
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getKpiProcessDefId()!=null)
				vObject.setKpiProcessDefId(vObjMain.getKpiProcessDefId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(vObjMain.getKpiVersionId()!=null)
				vObject.setKpiVersionId(vObjMain.getKpiVersionId());
			listKpi.add(vObject);
		}
		return listKpi;
	}
	public ModelAndView saveAssessmentResult(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<KPIProcessDefinitionDetailsVb> kpiList = new ArrayList<KPIProcessDefinitionDetailsVb>();
		try{
			List categoryAC;
			List subCategoryAC;
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			modelAndView = new ModelAndView("ConsistencyRatingReview");
			PMTaskListVb pmTaskListVb=new PMTaskListVb();
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb=new KPIProcessDefinitionDetailsVb();
			ServletRequestDataBinder binder1 = createBinder(request, kpiProcessDefinitionDetailsVb);
			binder1.bind(request);
			kpiList = genrateListKpiForAssessment(request, kpiProcessDefinitionDetailsVb);
			ExceptionCode exceptionCode1 = getConsistencyRatingWb().saveAssessmentResults(pmTaskListVb, kpiList);
			String errorMsgTmp = (String)exceptionCode1.getErrorMsg(); 
			String severity = (String)exceptionCode1.getErrorSevr();
			exceptionCode1 = doQueryResults(pmTaskListVb);
			exceptionCode1.setActionType("Save");
			exceptionCode1.setErrorMsg(errorMsgTmp);
			exceptionCode1.setErrorSevr(severity);
			modelAndView.addObject("saveAssessmentResultsHandler", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<KPIProcessDefinitionDetailsVb> genrateListKpiForAssessment(HttpServletRequest request, KPIProcessDefinitionDetailsVb vObjMain){
		List<KPIProcessDefinitionDetailsVb> listKpi = new ArrayList<KPIProcessDefinitionDetailsVb>();
		KPIProcessDefinitionDetailsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KPIProcessDefinitionDetailsVb();
			
			if(request.getParameter("txtKpiId"+i)!=null)
				vObject.setKpiId(request.getParameter("txtKpiId"+i));
			if(vObject.getKpiId().equalsIgnoreCase("null"))
				vObject.setKpiId(null);
			if(request.getParameter("txtKpiType"+i) != null)
				vObject.setKpiType(request.getParameter("txtKpiType"+i));
			if(request.getParameter("lstScore"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("lstScore"+i)))
					vObject.setScore(request.getParameter("lstScore"+i));
			if(request.getParameter("txtComputedValue"+i) != null)
				vObject.setComputedValue(request.getParameter("txtComputedValue"+i));
			if(request.getParameter("txtComputedWeightage"+i) != null)
				vObject.setComputedWeightage(request.getParameter("txtComputedWeightage"+i));
			if(request.getParameter("txtWeightage"+i) != null)
				vObject.setWeightage(request.getParameter("txtWeightage"+i));
			if(request.getParameter("txtTarget"+i) != null)
				vObject.setTarget(request.getParameter("txtTarget"+i));
			if(request.getParameter("txtAchievemets"+i) != null)
				vObject.setAchievements(request.getParameter("txtAchievemets"+i));
			if(request.getParameter("txtRemarks"+i) != null)
				vObject.setRemarks(request.getParameter("txtRemarks"+i));
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getKpiProcessDefId()!=null)
				vObject.setKpiProcessDefId(vObjMain.getKpiProcessDefId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(vObjMain.getKpiVersionId()!=null)
				vObject.setKpiVersionId(vObjMain.getKpiVersionId());
			listKpi.add(vObject);
		}
		
		return listKpi;
	}
}

