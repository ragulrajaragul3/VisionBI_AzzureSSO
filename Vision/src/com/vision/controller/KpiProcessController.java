package com.vision.controller;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.aspectj.apache.bcel.classfile.Constant;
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
import com.vision.vb.KpiRatingTemplateVb;
import com.vision.vb.KpiTemplateDetailsVb;
import com.vision.vb.LeBookOffsetsVb;
import com.vision.vb.LeBookVb;
import com.vision.vb.SelfAppraisalReviewVb;
import com.vision.wb.KPIProcessDefinitionWb;
import com.vision.dao.KPIProcessDefinitionDetailsDao;
import com.vision.exception.ExceptionCode;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
public class KpiProcessController  extends MultiActionController {
	
	private KPIProcessDefinitionWb kpiProcessDefinitionWb; 
	private KPIProcessDefinitionDetailsDao kpiProcessDefinitionDetailsDao;
	
	public KPIProcessDefinitionDetailsDao getKpiProcessDefinitionDetailsDao() {
		return kpiProcessDefinitionDetailsDao;
	}
	public void setKpiProcessDefinitionDetailsDao(
			KPIProcessDefinitionDetailsDao kpiProcessDefinitionDetailsDao) {
		this.kpiProcessDefinitionDetailsDao = kpiProcessDefinitionDetailsDao;
	}
	public KPIProcessDefinitionWb getKpiProcessDefinitionWb() {
		return kpiProcessDefinitionWb;
	}
	public void setKpiProcessDefinitionWb(
			KPIProcessDefinitionWb kpiProcessDefinitionWb) {
		this.kpiProcessDefinitionWb = kpiProcessDefinitionWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KpiProcessDefinition");
			ExceptionCode exceptionCode = getKpiProcessDefinitionWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", exceptionCode);
			session.removeAttribute("multiSelectedKpi");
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
			modelAndView = new ModelAndView("KpiProcessDefinitionPop1");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			List<KPIProcessDefinitionVb> queryList = getKpiProcessDefinitionWb().getQueryPopupResults(kpiProcessDefinitionVb);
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
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			kpiProcessDefinitionVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getKpiProcessDefinitionWb().getQueryResults(kpiProcessDefinitionVb);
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
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		HttpSession session = request.getSession();
		List<KPIProcessRoutingVb> appraiserList = new ArrayList<KPIProcessRoutingVb>();
		List<KPIProcessDefinitionDetailsVb> kpiList = new ArrayList<KPIProcessDefinitionDetailsVb>();
		try{
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			appraiserList = genrateListAppraiser(request, kpiProcessDefinitionVb);
			kpiList = genrateListKpi(request, kpiProcessDefinitionVb);
			kpiProcessDefinitionVb.setKpiProcessDetails(kpiList);
			kpiProcessDefinitionVb.setKpiProcessRoutings(appraiserList);
			ExceptionCode exceptionCode1 = getKpiProcessDefinitionWb().insertRecord(kpiProcessDefinitionVb);
			if("KPI Process already defined for the same Staff and version under different definition".equalsIgnoreCase(exceptionCode1.getErrorMsg())){
				exceptionCode1.setErrorCode(Constants.DUPLICATE_KEY_INSERTION);
			}
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		HttpSession session = request.getSession();
		List<KPIProcessRoutingVb> appraiserList = new ArrayList<KPIProcessRoutingVb>();
		List<KPIProcessDefinitionDetailsVb> kpiList = new ArrayList<KPIProcessDefinitionDetailsVb>();
		List<KPIProcessRoutingDetailsVb> routingDetails = new ArrayList<KPIProcessRoutingDetailsVb>(); 
		try{
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			appraiserList = genrateListAppraiser(request, kpiProcessDefinitionVb);
			kpiList = genrateListKpi(request, kpiProcessDefinitionVb);
			KPIProcessRoutingVb kpiProcessRoutingVb = new KPIProcessRoutingVb();
			kpiProcessDefinitionVb.setKpiProcessDetails(kpiList);
			kpiProcessDefinitionVb.setKpiProcessRoutings(appraiserList);
			ExceptionCode exceptionCode1 = getKpiProcessDefinitionWb().modifyRecord(kpiProcessDefinitionVb);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			List<KPIProcessDefinitionDetailsVb> kpiDetailsList = new ArrayList<KPIProcessDefinitionDetailsVb>();
			List<KPIProcessRoutingVb> appraiserDetailsList = new ArrayList<KPIProcessRoutingVb>();
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			kpiDetailsList = genrateListKpi(request, kpiProcessDefinitionVb);
			appraiserDetailsList = genrateListAppraiser(request, kpiProcessDefinitionVb);
			kpiProcessDefinitionVb.setKpiProcessDetails(kpiDetailsList);
			kpiProcessDefinitionVb.setKpiProcessRoutings(appraiserDetailsList);
			ExceptionCode exceptionCode = getKpiProcessDefinitionWb().approve(kpiProcessDefinitionVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			List<KPIProcessDefinitionDetailsVb> kpiDetailsList = new ArrayList<KPIProcessDefinitionDetailsVb>();
			List<KPIProcessRoutingVb> appraiserDetailsList = new ArrayList<KPIProcessRoutingVb>();
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			kpiDetailsList = genrateListKpi(request, kpiProcessDefinitionVb);
			appraiserDetailsList = genrateListAppraiser(request, kpiProcessDefinitionVb);
			kpiProcessDefinitionVb.setKpiProcessDetails(kpiDetailsList);
			kpiProcessDefinitionVb.setKpiProcessRoutings(appraiserDetailsList);
			exceptionCode = getKpiProcessDefinitionWb().deleteRecord(kpiProcessDefinitionVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//Getting Reporting Line of the Staff 
	public ModelAndView reportingLineStaff(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="reportingLine";
		try{
			ArrayList selectedKpiList = new ArrayList();
			List<KPIProcessDefinitionDetailsVb> kpiList = new ArrayList<KPIProcessDefinitionDetailsVb>();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("KpiProcessDefinition");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			KPIProcessDefinitionVb kpiProcCopyDefVb = new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			kpiProcCopyDefVb = kpiProcessDefinitionVb;
			kpiList = genrateListKpi(request, kpiProcessDefinitionVb);
			if(request.getParameter("kpiArray")!=null){
				String kpiSelected = request.getParameter("kpiArray");
				selectedKpiList.add(kpiSelected);
				String kpiDescSelected = request.getParameter("kpiDescArray");
				selectedKpiList.add(kpiDescSelected);
				String kpiDisTargetSelected = request.getParameter("kpiDisTargetArray");
				selectedKpiList.add(kpiDisTargetSelected);
				String kpiWeightageSelected = request.getParameter("kpiWeightageArray");
				selectedKpiList.add(kpiWeightageSelected);
				String kpiTargetSelected = request.getParameter("kpiTargetArray");
				selectedKpiList.add(kpiTargetSelected);
				String kpiBudgetSelected = request.getParameter("kpiBudgetArray");
				selectedKpiList.add(kpiBudgetSelected);
				String kpiTypeSelected = request.getParameter("kpiTypeArray");
				selectedKpiList.add(kpiTypeSelected);
			}
			/*kpiProcessDefinitionVb.setProcessMethod(10);*/
			ExceptionCode exceptionCode = getKpiProcessDefinitionWb().getReportingLineByStaff(kpiProcessDefinitionVb);
			arrListLocal.add(query);
			exceptionCode.setResponse(kpiProcessDefinitionVb);
			arrListLocal.add(kpiList);
			arrListLocal.add(exceptionCode);
			arrListLocal.add(selectedKpiList);
			modelAndView.addObject("reportingLine", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//To display Multi Select KPI PopUp Window
	public ModelAndView multiSelectKpi(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			ArrayList checkedList = new ArrayList();
			
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("MWindowMultiSelectKpi");
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			KPIProcessDefinitionDetailsVb kpiProcessDefinitionDetailsVb=new KPIProcessDefinitionDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, kpiProcessDefinitionDetailsVb);
			binder1.bind(request);
			String checkedKpis ="";
			if(request.getParameter("htxtKpiChecked")!=null){
				checkedKpis = request.getParameter("htxtKpiChecked");
				checkedList.add(checkedKpis);
				String kpiDesc = request.getParameter("htxtKpiDescChecked");
				checkedList.add(kpiDesc);
				String kpiDisplayTarget = request.getParameter("checkedDisplayTarget");
				checkedList.add(kpiDisplayTarget);
				String kpiWeightage = request.getParameter("checkedWeightage");
				checkedList.add(kpiWeightage);
				String kpiTarget = request.getParameter("checkedTarget");
				checkedList.add(kpiTarget);
				String kpiBudget = request.getParameter("checkedBudgetQuery");
				checkedList.add(kpiBudget);
				String kpiType = request.getParameter("checkedKpiType");
				checkedList.add(kpiType);
			}
			String operationSelect = "";
			if(ValidationUtil.isValid(request.getParameter("operationSelect"))){
				operationSelect = request.getParameter("operationSelect");
			}
			ExceptionCode exceptionCode = getKpiProcessDefinitionWb().multiSelectKpi(kpiProcessDefinitionDetailsVb);
			List<KPIProcessDefinitionDetailsVb> kpiList = (ArrayList<KPIProcessDefinitionDetailsVb>)exceptionCode.getResponse();
			int length = kpiList.size();
			session.setAttribute("multiSelectKpi", ""+length);
			exceptionCode.setRequest(checkedList);
			exceptionCode.setErrorMsg(operationSelect);
			modelAndView.addObject("multiSelectKpi", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView appraiserKpi(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			ExceptionCode exceptionCode = new ExceptionCode(); 
			List<KPIProcessRoutingDetailsVb> kpiDetailsList = new ArrayList<KPIProcessRoutingDetailsVb>();
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("AppraiserKpi");
			KPIProcessRoutingDetailsVb kpiProcessRoutingDetailsVb = new KPIProcessRoutingDetailsVb();
			KPIProcessDefinitionVb kpiProcessDefinitionVb=new KPIProcessDefinitionVb();
			ServletRequestDataBinder binder1 = createBinder(request, kpiProcessRoutingDetailsVb);
			binder1.bind(request); 
			ServletRequestDataBinder binder = createBinder(request, kpiProcessDefinitionVb);
			binder.bind(request);
			String rows = request.getParameter("rowCount");
			String actionType = request.getParameter("tmpActionType");
			String index = "";
			index = request.getParameter("index");
			String opp = "";
			if(request.getParameter("navPage")!=null){
				opp = request.getParameter("navPage");
			}
			if(request.getParameter("navPagePos")!=null){
				opp = request.getParameter("navPagePos");
			}
			if(!opp.equalsIgnoreCase("move")){
				kpiDetailsList = genrateListCurrentKpi(request, kpiProcessDefinitionVb,rows,actionType,index);
				session.setAttribute("kpiList", kpiDetailsList);
			}
			if(opp.equalsIgnoreCase("move")){
				index = request.getParameter("txtIndexVal");
			}
			ArrayList collTemp = new ArrayList();
			collTemp.add(opp);
			
			kpiProcessRoutingDetailsVb.setTotalRows(kpiDetailsList.size());
			kpiProcessRoutingDetailsVb.setInternalStatus(0);
			int length = kpiDetailsList.size();
			exceptionCode.setActionType("query");
			exceptionCode = getKpiProcessDefinitionWb().appraiserKpi(kpiProcessRoutingDetailsVb);
			session.removeAttribute("appraiserSelectKpi");
			exceptionCode.setResponse(kpiDetailsList);
			exceptionCode.setErrorSevr(index);
			KPIProcessRoutingDetailsVb tempVb = (KPIProcessRoutingDetailsVb)exceptionCode.getOtherInfo(); 
			tempVb.setTotalRows(kpiDetailsList.size());
			tempVb.setCurrentPage(kpiProcessDefinitionVb.getCurrentPage());
			exceptionCode.setOtherInfo(tempVb);
			
			String appraiserKpis = "";
			if(ValidationUtil.isValid(request.getParameter("appraiserKpiChecked"))){
				appraiserKpis = request.getParameter("appraiserKpiChecked");
			}
			collTemp.add(appraiserKpis);
			exceptionCode.setRequest(collTemp);
			session.setAttribute("appraiserKpi", ""+length);
			modelAndView.addObject("appraiserKpi", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<KPIProcessRoutingVb> genrateListAppraiser(HttpServletRequest request, KPIProcessDefinitionVb vObjMain){
		List<KPIProcessRoutingVb> listAppraiser = new ArrayList<KPIProcessRoutingVb>();
		String appKpi = "";
		String[] routingDetails = new String[100];
		KPIProcessRoutingVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtOffsetAppraiser"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KPIProcessRoutingVb();
			if(request.getParameter("lstAssesstmentStatus"+i) != null)
				vObject.setAssessmentStatsus(Integer.parseInt(request.getParameter("lstAssesstmentStatus"+i)));
			if(request.getParameter("lstRoutingStatus"+i) != null)
				vObject.setRoutingStatus(Integer.parseInt(request.getParameter("lstRoutingStatus"+i)));
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getAllowSelfAppraisal()!=null)
				vObject.setAllowSelfAppraisal(vObjMain.getAllowSelfAppraisal());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getKpiProcessDefId()!=null)
				vObject.setKpiProcessDefId(vObjMain.getKpiProcessDefId());
			if(vObjMain.getKpiVersionId()!=null)
				vObject.setKpiVersionId(vObjMain.getKpiVersionId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(vObjMain.getStaffIdName()!=null)
				vObject.setStaffIdName(vObjMain.getStaffIdName());
			if(request.getParameter("txtAppraiserId"+i) != null)
				vObject.setAppraiserStaffId(request.getParameter("txtAppraiserId"+i));
			if(request.getParameter("txtAppraiserName"+i) != null)
				vObject.setAppraiserStaffName(request.getParameter("txtAppraiserName"+i));
			if(request.getParameter("txtAppraiserWeightage"+i) != null)
				vObject.setAppraiserWeightage(request.getParameter("txtAppraiserWeightage"+i));
			if(request.getParameter("txtRouteType"+i) != null)
				vObject.setRouteType(request.getParameter("txtRouteType"+i));
			if(request.getParameter("txtAllowSelfAppraisal"+i) != null)
				vObject.setAllowSelfAppraisal(request.getParameter("txtAllowSelfAppraisal"+i));
			if(vObject.getAllowSelfAppraisal().equalsIgnoreCase("on") || vObject.getAllowSelfAppraisal().equalsIgnoreCase("Y")){
				vObject.setAllowSelfAppraisal("Y");
			}else{
				vObject.setAllowSelfAppraisal("N");	
			}
			if(vObjMain.getStaffId().equalsIgnoreCase(vObject.getAppraiserStaffId()))
				vObject.setAllowSelfAppraisal("N");
			if(request.getParameter("txtRoutingSequence"+i) != null)
				vObject.setRoutingSequence(request.getParameter("txtRoutingSequence"+i));
			if(request.getParameter("txtParentSequence"+i) != null)
				vObject.setParentSequence(request.getParameter("txtParentSequence"+i));
			if(vObject.getParentSequence() == "0" || vObject.getParentSequence() == null)
				vObject.setParentSequence("");
			if(request.getParameter("txtCompletionDate"+i) != null)
				vObject.setCompletionDate(request.getParameter("txtCompletionDate"+i));
			if(request.getParameter("chkAppraiser"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkAppraiser"+i))){
					vObject.setChecked(true);
				}
			}
			ArrayList<KPIProcessRoutingDetailsVb> listKpiRoutingDetails = new ArrayList<KPIProcessRoutingDetailsVb>();
			if(request.getParameter("txtKPIProcessRoutingDetails"+i)!=null ){
				appKpi = request.getParameter("txtKPIProcessRoutingDetails"+i);
				routingDetails = appKpi.split(",");
				for(int ctr = 0;ctr < routingDetails.length;ctr++){
					if(ValidationUtil.isValid(routingDetails[ctr])){
						KPIProcessRoutingDetailsVb kpiProcessRoutingLocalVb = new KPIProcessRoutingDetailsVb();
						kpiProcessRoutingLocalVb.setKpiId(routingDetails[ctr]);
						kpiProcessRoutingLocalVb.setCountry(vObject.getCountry());
						kpiProcessRoutingLocalVb.setLeBook(vObject.getLeBook());
						kpiProcessRoutingLocalVb.setKpiProcessDefId(vObject.getKpiProcessDefId());
						kpiProcessRoutingLocalVb.setKpiVersionId(vObject.getKpiVersionId());
						kpiProcessRoutingLocalVb.setAppraiserStaffId(vObject.getAppraiserStaffId());
						kpiProcessRoutingLocalVb.setStaffId(vObject.getStaffId());
						if(vObject.isChecked())
							kpiProcessRoutingLocalVb.setChecked(true);
						listKpiRoutingDetails.add(kpiProcessRoutingLocalVb);
					}
					
				}
			}
			if(listKpiRoutingDetails != null && listKpiRoutingDetails.size()>0){
				vObject.setRoutingDetailsAC(listKpiRoutingDetails);
			}
			if(vObject.getCompletionDate()== null)
				vObject.setCompletionDate("");
			if(vObject.getAllowSelfAppraisal()!=null)
				vObject.setAllowSelfAppraisal(vObject.getAllowSelfAppraisal());
			vObject.setRecordIndicator(0);
			vObject.setMaker(vObjMain.getMaker());
			vObject.setVerifier(vObjMain.getMaker());
			if(vObjMain.getValidityEnd()!=null)
				vObject.setAssessmentEndDate(vObjMain.getValidityEnd());
			listAppraiser.add(vObject);
			if(request.getParameter("htxtnewflag_"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag_"+i)))
					vObject.setNewRecord(true);
			}
		}
		return listAppraiser;
	}
	public List<KPIProcessDefinitionDetailsVb> genrateListKpi(HttpServletRequest request, KPIProcessDefinitionVb vObjMain){
		List<KPIProcessDefinitionDetailsVb> listKpi = new ArrayList<KPIProcessDefinitionDetailsVb>();
		KPIProcessDefinitionDetailsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KPIProcessDefinitionDetailsVb();
			if(request.getParameter("lstKpiProcessDetailsStatus"+i) != null)
				vObject.setKpiProcessDetailsStatus(Integer.parseInt(request.getParameter("lstKpiProcessDetailsStatus"+i)));
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getKpiProcessDefId()!=null)
				vObject.setKpiProcessDefId(vObjMain.getKpiProcessDefId());
			if(vObjMain.getKpiVersionId()!=null)
				vObject.setKpiVersionId(vObjMain.getKpiVersionId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(request.getParameter("txtKpiId"+i) != null)
				vObject.setKpiId(request.getParameter("txtKpiId"+i));
			if(request.getParameter("txtTarget"+i) != null)
				vObject.setTarget(request.getParameter("txtTarget"+i));
			if(request.getParameter("txtKpiIdDesc"+i) != null)
				vObject.setKpiIdDesc(request.getParameter("txtKpiIdDesc"+i));
			if(request.getParameter("txtKpiType"+i) != null)
				vObject.setKpiType(request.getParameter("txtKpiType"+i));
			if(request.getParameter("txtDisplayTarget"+i) != null)
				vObject.setDisplayTarget(request.getParameter("txtDisplayTarget"+i));
			if(vObject.getKpiType().equalsIgnoreCase("QT"))
				vObject.setTarget(request.getParameter("txtTarget"+i));
			if(request.getParameter("txtWeightage"+i) != null)
				vObject.setWeightage(request.getParameter("txtWeightage"+i));
			if(request.getParameter("txtSequence"+i) != null)
				vObject.setKpiProcessDefSequence(request.getParameter("txtSequence"+i));
			if(request.getParameter("txtBudgetQuery"+i) != null)
				vObject.setBudgetQueryValue(request.getParameter("txtBudgetQuery"+i));
			if(request.getParameter("lstAppraiseeReviewStatus"+i) != null)
				vObject.setAppraiseeReviewStatus(Integer.parseInt(request.getParameter("lstAppraiseeReviewStatus"+i)));
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("chkKpiMain"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkKpiMain"+i))){
					vObject.setChecked(true);
				}
			}
			
			vObject.setRecordIndicator(0);
			vObject.setMaker(vObjMain.getMaker());
			vObject.setVerifier(vObjMain.getMaker());
			listKpi.add(vObject);
		}
		return listKpi;
	}
	//To display Kpi while Click on Appraiser Assignment Tab KPI check Box
	public ModelAndView appraiserSelectKpi(HttpServletRequest request,HttpServletResponse response)  {
		HttpSession session = request.getSession();
		ModelAndView modelAndView = null;
		List<KPIProcessRoutingDetailsVb> list = null;
		try{
			ExceptionCode exceptionCode = new ExceptionCode(); 
			modelAndView = new ModelAndView("AppraiserKpi");
			KPIProcessRoutingDetailsVb kpiProcessRoutingDetailsVb=new KPIProcessRoutingDetailsVb();
			ServletRequestDataBinder binder = createBinder(request, kpiProcessRoutingDetailsVb);
			binder.bind(request);
			List appraiserSelectKpi = genrateAppraiserSelectKpi(request);
			int length = appraiserSelectKpi.size();
			exceptionCode.setActionType("querySelected");
			exceptionCode.setResponse(appraiserSelectKpi);
			session.setAttribute("appraiserSelectKpi", ""+length);
			modelAndView.addObject("appraiserSelectKpi", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	//Appraiser Selected KPI's
	public List<KPIProcessRoutingDetailsVb> genrateAppraiserSelectKpi(HttpServletRequest request){
		List<KPIProcessRoutingDetailsVb> list = new ArrayList<KPIProcessRoutingDetailsVb>();
		List<KPIProcessRoutingDetailsVb> list1 = new ArrayList<KPIProcessRoutingDetailsVb>();
		KPIProcessRoutingDetailsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 0; i<recordCount; i++){
			vObject = new KPIProcessRoutingDetailsVb();
			if(request.getParameter("txtKpiId"+i) != null)
				vObject.setKpiId(request.getParameter("txtKpiId"+i));
			if(request.getParameter("txtKpiProcessDefId"+i) != null)
				vObject.setKpiProcessDefId(request.getParameter("txtKpiProcessDefId"+i));
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("txtKpiVersionId"+i) != null)
				vObject.setKpiVersionId(request.getParameter("txtKpiVersionId"+i));
			if(request.getParameter("txtStaffId"+i) != null)
				vObject.setStaffId(request.getParameter("txtStaffId"+i));
			if(request.getParameter("txtAppraiserStaffId"+i) != null)
				vObject.setAppraiserStaffId(request.getParameter("txtAppraiserStaffId"+i));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
					list1.add(vObject);
				}
				}
			list.add(vObject);
			}
		HttpSession session = request.getSession();
		session.setAttribute("appraiserSelectedKpi", list1);
		return list;
	}
	public List<KPIProcessRoutingDetailsVb> genrateListCurrentKpi(HttpServletRequest request, KPIProcessDefinitionVb vObjMain,String rowCount,String actionType,String index){
		List<KPIProcessRoutingDetailsVb> listKpi = new ArrayList<KPIProcessRoutingDetailsVb>();
		KPIProcessRoutingDetailsVb vObject;
		int recordCount =Integer.parseInt(rowCount);
		for(int i = 0; i<recordCount; i++){ 
			vObject = new KPIProcessRoutingDetailsVb();
			if(vObjMain.getCountry()!=null)
				vObject.setCountry(vObjMain.getCountry());
			if(vObjMain.getLeBook()!=null)
				vObject.setLeBook(vObjMain.getLeBook()); 
			if(vObjMain.getKpiProcessDefId()!=null)
				vObject.setKpiProcessDefId(vObjMain.getKpiProcessDefId());
			if(vObjMain.getKpiVersionId()!=null)
				vObject.setKpiVersionId(vObjMain.getKpiVersionId());
			if(vObjMain.getStaffId()!=null)
				vObject.setStaffId(vObjMain.getStaffId());
			if(request.getParameter("txtKpiId"+i) != null)
				vObject.setKpiId(request.getParameter("txtKpiId"+i));
			if(request.getParameter("txtKpiIdDesc"+i) != null)
				vObject.setKpiDesc(request.getParameter("txtKpiIdDesc"+i));
			if(request.getParameter("txtAppraiserId"+index) != null)
				vObject.setAppraiserStaffId(request.getParameter("txtAppraiserId"+index));
			vObject.setMaker(vObjMain.getMaker());
			listKpi.add(vObject);
		}
		return listKpi;
	}
}
