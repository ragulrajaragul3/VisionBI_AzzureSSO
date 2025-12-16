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
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.AppraisalStatusReportVb;
import com.vision.vb.KPIProcessDefinitionDetailsVb;
import com.vision.vb.KPIProcessDefinitionVb;
import com.vision.vb.SurveyDefinitionsVb;
//import com.vision.vb.SurveyStatusReportVb;
import com.vision.vb.PMTaskListVb;
import com.vision.vb.SurveyStatusReportVb;
import com.vision.wb.MagnifierWb;
import com.vision.wb.PMTaskListWb;
import com.vision.wb.SurveyTaskListWb;
import com.vision.vb.StaffIdVb;


public class SurveyTaskListController  extends MultiActionController {
	
	private SurveyTaskListWb surveyTaskListWb; 
	
	
	public SurveyTaskListWb getSurveyTaskListWb() {
		return surveyTaskListWb;
	}

	public void setSurveyTaskListWb(SurveyTaskListWb surveyTaskListWb) {
		this.surveyTaskListWb = surveyTaskListWb;
	}
	
	MagnifierWb magnifierWb;
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SurveyTaskList");
			ArrayList arrayList = getSurveyTaskListWb().getPageLoadValues();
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
			modelAndView = new ModelAndView("SurveyTaskList");
			PMTaskListVb pmTaskListVb = new PMTaskListVb(); 
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			pmTaskListVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getSurveyTaskListWb().getQueryResults(pmTaskListVb);
			exceptionCode.setActionType("QueryResults");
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
			modelAndView = new ModelAndView("SurveyTaskList");
			PMTaskListVb pmTaskListVb=new PMTaskListVb();
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSurveyTaskListWb().getQueryResults(pmTaskListVb);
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
	
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{ 
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("SurveyTaskList");
			PMTaskListVb pmTaskListVb = new PMTaskListVb(); 
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			/*if(session.getAttribute("pageLoadValues")!=null){
				List<Object> list =  (ArrayList<Object>)session.getAttribute("pageLoadValues");
				list.remove(1);
				list.add(new PMTaskListVb());
			}*/
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
	public ModelAndView queryPopupAssessment(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AssessmentPop1");
			PMTaskListVb pmTaskListVb = new PMTaskListVb(); 
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			if(request.getSession().getAttribute("QueryResults")!=null)
				request.getSession().setAttribute("QueryResults", request.getSession().getAttribute("QueryResults"));
			ExceptionCode exceptionCode = doQueryResults(pmTaskListVb);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	private ExceptionCode doQueryResults(PMTaskListVb pmTaskListVb){
		ExceptionCode exceptionCode = getSurveyTaskListWb().getPageLoadValuesForAssessment(pmTaskListVb);
		exceptionCode.setActionType("QueryResults");
		ArrayList<KPIProcessDefinitionDetailsVb> collTemp = (ArrayList)exceptionCode.getResponse();
		if(collTemp != null && collTemp.size() > 0){
			int category = -1;
			ArrayList tempArrayC = new ArrayList();
			for(KPIProcessDefinitionDetailsVb surveyStatuReportVb:collTemp){
				if(category != surveyStatuReportVb.getCategory()){
					KPIProcessDefinitionDetailsVb vObje = new KPIProcessDefinitionDetailsVb();
					vObje.setNewRecord(true);
					vObje.setCategory(category);
					vObje.setCategoryDesc(surveyStatuReportVb.getCategoryDesc());
					tempArrayC.add(vObje);
					surveyStatuReportVb.setCategoryDesc("");
					tempArrayC.add(surveyStatuReportVb);
					category = surveyStatuReportVb.getCategory();
				}else{
					category = surveyStatuReportVb.getCategory();
					surveyStatuReportVb.setCategoryDesc("");
					tempArrayC.add(surveyStatuReportVb);
				}
			}
			KPIProcessDefinitionDetailsVb tempVb = new KPIProcessDefinitionDetailsVb();
			tempVb.setNewRecord(true);
			tempArrayC.add(tempVb);
			exceptionCode.setResponse(tempArrayC);
		}
		return exceptionCode;
	}		
	
	public ModelAndView saveAssessmentResult(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<KPIProcessDefinitionDetailsVb> kpiList = new ArrayList<KPIProcessDefinitionDetailsVb>();

		try{
			List categoryAC;
			List subCategoryAC;
			ArrayList<Object> arrListLocal = new ArrayList<Object>();
			modelAndView = new ModelAndView("AssessmentPop1");
			PMTaskListVb pmTaskListVb=new PMTaskListVb();
			ServletRequestDataBinder binder = createBinder(request, pmTaskListVb);
			binder.bind(request);
			KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb=new KPIProcessDefinitionDetailsVb();
			ServletRequestDataBinder binder1 = createBinder(request, kpiProcessDefinitionDetailsVb);
			binder1.bind(request);
			kpiList = genrateListKpiForAssessment(request, kpiProcessDefinitionDetailsVb);
			if(request.getParameter("htxtcountry") != null)
				pmTaskListVb.setCounrty(request.getParameter("htxtcountry"));
			if(request.getParameter("txtLeBook") != null)
				pmTaskListVb.setLeBook(request.getParameter("txtLeBook"));
			if(request.getParameter("txtStaffId") != null)
				pmTaskListVb.setStaffId(request.getParameter("txtStaffId"));
			if(request.getParameter("txtDefinitionId") != null)
				pmTaskListVb.setDefinitionId(request.getParameter("txtDefinitionId"));
			if(request.getParameter("txtStaffName") != null)
				pmTaskListVb.setStaffName(request.getParameter("txtStaffName"));
			if(request.getParameter("txtDesignation")!=null)
				pmTaskListVb.setDesignation(request.getParameter("txtDesignation"));
			ExceptionCode exceptionCode1 = getSurveyTaskListWb().saveAssessmentResults(pmTaskListVb, kpiList);
			String strResultTmp = exceptionCode1.getErrorMsg(); 
			exceptionCode1 = doQueryResults(pmTaskListVb);
			if(request.getSession().getAttribute("QueryResults")!=null)
				request.getSession().setAttribute("QueryResults", request.getSession().getAttribute("QueryResults"));
			exceptionCode1.setActionType("Save");
			exceptionCode1.setErrorMsg(strResultTmp);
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
			if(request.getParameter("lActual"+i) != null)
				if(!"0".equalsIgnoreCase(request.getParameter("lActual"+i)))
					vObject.setScore(request.getParameter("lActual"+i));
			if("QT".equalsIgnoreCase(vObject.getKpiType())){
				if(ValidationUtil.isValid(request.getParameter("txtDisplayTarget"+i)))
					vObject.setScore(request.getParameter("txtDisplayTarget"+i));
			}
			if(request.getParameter("htxtcountry") != null)
				vObject.setCountry(request.getParameter("htxtcountry"));
			if(request.getParameter("txtLeBook") != null)
				vObject.setLeBook(request.getParameter("txtLeBook"));
			if(request.getParameter("txtStaffId") != null)
				vObject.setStaffId(request.getParameter("txtStaffId"));
			if(request.getParameter("txtKpiType"+i) != null)
				vObject.setKpiType(request.getParameter("txtKpiType"+i));
			if(vObjMain.getKpiProcessDefId()!=null)
				vObject.setKpiProcessDefId(vObjMain.getKpiProcessDefId());
			if(vObjMain.getKpiVersionId()!=null)
				vObject.setKpiVersionId(vObjMain.getKpiVersionId());
			if(request.getParameter("newRecord"+i) != null)
				vObject.setNewRecord("true".equalsIgnoreCase(request.getParameter("newRecord"+i))?true:false );
			listKpi.add(vObject);
		}
		
		return listKpi;
	}
	
}
