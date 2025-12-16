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
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.SurveyAssignmentVb;
import com.vision.vb.SurveyDefinitionDetailsVb;
import com.vision.vb.SurveyDefinitionVb;
import com.vision.wb.MagnifierWb;
import com.vision.wb.SurveyDefinitionWb;


public class SurveyDefinitionController extends MultiActionController {
	private SurveyDefinitionWb surveyDefinitionWb; 
	public SurveyDefinitionWb getSurveyDefinitionWb() {
		return surveyDefinitionWb;
	}
	public void setSurveyDefinitionWb(SurveyDefinitionWb surveyDefinitionWb) {
		this.surveyDefinitionWb = surveyDefinitionWb;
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
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			ArrayList arrayList = getSurveyDefinitionWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			session.removeAttribute("multiSelectedSurveyForm");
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
			modelAndView = new ModelAndView("SurveyFormDefinitionsPop1");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			List<SurveyDefinitionVb> queryList = getSurveyDefinitionWb().getQueryPopupResults(surveyDefinitionVb);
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
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			surveyDefinitionVb.setMaxRecords(50);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().getQueryResults(surveyDefinitionVb);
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
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		HttpSession session = request.getSession();
		List<SurveyAssignmentVb> assignmentList = new ArrayList<SurveyAssignmentVb>();
		List<SurveyDefinitionDetailsVb> surveyList = new ArrayList<SurveyDefinitionDetailsVb>();
		try{
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			assignmentList = genrateListAssignment(request, surveyDefinitionVb);
			surveyList = genrateListSurveyForm(request, surveyDefinitionVb);
			surveyDefinitionVb.setSurveryDefDetails(surveyList);
			surveyDefinitionVb.setSurveryAsignmentDetails(assignmentList);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().insertRecord(surveyDefinitionVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		HttpSession session = request.getSession();
		List<SurveyAssignmentVb> assignmentList = new ArrayList<SurveyAssignmentVb>();
		List<SurveyDefinitionDetailsVb> surveyList = new ArrayList<SurveyDefinitionDetailsVb>();
		try{
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			assignmentList = genrateListAssignment(request, surveyDefinitionVb);
			surveyList = genrateListSurveyForm(request, surveyDefinitionVb);
			surveyDefinitionVb.setSurveryDefDetails(surveyList);
			surveyDefinitionVb.setSurveryAsignmentDetails(assignmentList);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().modifyRecord(surveyDefinitionVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<SurveyDefinitionVb> list = null;
		try{
			modelAndView = new ModelAndView("SurveyDefinitionPop1");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().bulkApprove(genrateLiist(request), surveyDefinitionVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			List<SurveyAssignmentVb> assignmentList = new ArrayList<SurveyAssignmentVb>();
			List<SurveyDefinitionDetailsVb> surveyList = new ArrayList<SurveyDefinitionDetailsVb>();
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			assignmentList = genrateListAssignment(request, surveyDefinitionVb);
			surveyList = genrateListSurveyForm(request, surveyDefinitionVb);
			surveyDefinitionVb.setSurveryDefDetails(surveyList);
			surveyDefinitionVb.setSurveryAsignmentDetails(assignmentList);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().deleteRecord(surveyDefinitionVb);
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
			HttpSession session = request.getSession();
			List<SurveyAssignmentVb> assignmentList = new ArrayList<SurveyAssignmentVb>();
			List<SurveyDefinitionDetailsVb> surveyList = new ArrayList<SurveyDefinitionDetailsVb>();
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			assignmentList = genrateListAssignment(request, surveyDefinitionVb);
			surveyList = genrateListSurveyForm(request, surveyDefinitionVb);
			surveyDefinitionVb.setSurveryDefDetails(surveyList);
			surveyDefinitionVb.setSurveryAsignmentDetails(assignmentList);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().reject(surveyDefinitionVb);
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
			HttpSession session = request.getSession();
			List<SurveyAssignmentVb> assignmentList = new ArrayList<SurveyAssignmentVb>();
			List<SurveyDefinitionDetailsVb> surveyList = new ArrayList<SurveyDefinitionDetailsVb>();
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			assignmentList = genrateListAssignment(request, surveyDefinitionVb);
			surveyList = genrateListSurveyForm(request, surveyDefinitionVb);
			surveyDefinitionVb.setSurveryDefDetails(surveyList);
			surveyDefinitionVb.setSurveryAsignmentDetails(assignmentList);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().approve(surveyDefinitionVb);
			exceptionCode.setActionType("surveyClose");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView closeSurvey(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			List<SurveyAssignmentVb> assignmentList = new ArrayList<SurveyAssignmentVb>();
			List<SurveyDefinitionDetailsVb> surveyList = new ArrayList<SurveyDefinitionDetailsVb>();
			modelAndView = new ModelAndView("SurveyFormDefinitions");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			assignmentList = genrateListAssignment(request, surveyDefinitionVb);
			surveyList = genrateListSurveyForm(request, surveyDefinitionVb);
			surveyDefinitionVb.setSurveryDefDetails(surveyList);
			surveyDefinitionVb.setSurveryAsignmentDetails(assignmentList);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().surveyClose(surveyDefinitionVb);
			exceptionCode.setActionType("surveyClose");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

	
	
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getSurveyDefinitionWb().reviewRecord(surveyDefinitionVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<SurveyDefinitionVb> list = null;
		try{
			modelAndView = new ModelAndView("SurveyDefinitionPop1");
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getSurveyDefinitionWb().bulkReject(genrateLiist(request), surveyDefinitionVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

	public List<SurveyDefinitionVb> genrateLiist(HttpServletRequest request){
		List<SurveyDefinitionVb> list = new ArrayList<SurveyDefinitionVb>();
		SurveyDefinitionVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new SurveyDefinitionVb();
			/*if(request.getParameter("txtQuestionId"+i) != null)
				vObject.setQuestionId(request.getParameter("txtQuestionId"+i));*/
				if(request.getParameter("txtCountry"+i) != null)
					vObject.setCountry(request.getParameter("txtCountry"+i));
				if(request.getParameter("txtLeBook"+i) != null)
					vObject.setLeBook(request.getParameter("txtLeBook"+i));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("chkQust"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chkQust"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	

	
	//To display Multi Select Quetion Assignment PopUp Window
		public ModelAndView multiSelectQuestionAssignment(HttpServletRequest request,HttpServletResponse response)  {
 			ModelAndView modelAndView = null;
			try{
				ArrayList checkedList = new ArrayList();
				HttpSession session = request.getSession();
				modelAndView = new ModelAndView("MWindowMultiSelectQuestionAssignment");
				SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
				SurveyDefinitionDetailsVb surveyDefinitionDetailsVb=new SurveyDefinitionDetailsVb();
				ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
				binder.bind(request);
				ServletRequestDataBinder binder1 = createBinder(request, surveyDefinitionDetailsVb);
				binder1.bind(request);
				surveyDefinitionDetailsVb.setRecordIndicator(0);
				ExceptionCode exceptionCode = getSurveyDefinitionWb().multiSelectQuestionAssignment(surveyDefinitionDetailsVb);
				if(exceptionCode.getErrorCode()==41){
					modelAndView.addObject("multiSelectQuestionAssignment", null);
				}else{
					List<SurveyDefinitionDetailsVb> questionAssignmentList = (ArrayList<SurveyDefinitionDetailsVb>)exceptionCode.getResponse();
					int length = questionAssignmentList.size();
					session.setAttribute("multiSelectQuestionAssignment", ""+length);
					
				}
				String checkedKpis ="";
				if(request.getParameter("htxtQuestionChecked")!=null){
					checkedKpis = request.getParameter("htxtQuestionChecked");
					checkedList.add(checkedKpis);
					String kpiDesc = request.getParameter("htxtQuestionDescChecked");
					checkedList.add(kpiDesc);
				}
				exceptionCode.setRequest(checkedList);
				modelAndView.addObject("multiSelectQuestionAssignment", exceptionCode); 
			  return modelAndView;
			}catch (Exception e) {
				return modelAndView;
			}
		}
		
		//To display Multi Select Quetion Assignment PopUp Window
		public ModelAndView multiSelectStaff(HttpServletRequest request,HttpServletResponse response)  {
			ModelAndView modelAndView = null;
			try{
				HttpSession session = request.getSession();
				modelAndView = new ModelAndView("MWindowMultiSelectStaff");
				ArrayList arrayList = getSurveyDefinitionWb().getPageLoadValues();
				session.setAttribute("pageLoadValues", arrayList);
				SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
				SurveyAssignmentVb surveyAssignmentVb=new SurveyAssignmentVb();
				ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
				binder.bind(request);
				ServletRequestDataBinder binder1 = createBinder(request, surveyAssignmentVb);
				binder1.bind(request);
				surveyAssignmentVb.setRecordIndicator(0);
				ExceptionCode exceptionCode = getSurveyDefinitionWb().multiSelectStaff(surveyAssignmentVb);
				
				if(exceptionCode.getErrorCode()==41){
					modelAndView.addObject("multiSelectStaff", null);
				}else{
				
				List<SurveyAssignmentVb> staffList = (ArrayList<SurveyAssignmentVb>)exceptionCode.getResponse();
				int length = staffList.size();
				session.setAttribute("multiSelectStaff", ""+length);
				}
				modelAndView.addObject("multiSelectStaff", exceptionCode);
			  return modelAndView;
			}catch (Exception e) {
				return modelAndView;
			}
		}
		
		public ModelAndView staffQuery(HttpServletRequest request,HttpServletResponse response){
			ModelAndView modelAndView = null;
			ExceptionCode exceptionCode = new ExceptionCode();
			try{
				modelAndView = new ModelAndView("MWindowMultiSelectStaff1");
				MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
				ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
				binder.bind(request);
				if(request.getParameter("currentPage")!=null){
					magnifierResultVb.setCurrentPage(Integer.parseInt(request.getParameter("currentPage")));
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
				magnifierResultVb.setNumberOfCols(4);
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
				List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
				exceptionCode.setOtherInfo(magnifierResultVb);
				exceptionCode.setResponse(queryList);
				String selectedStaffs ="";
				if(request.getParameter("htxtStaffChecked")!=null){
					selectedStaffs = request.getParameter("htxtStaffChecked");
				}
				exceptionCode.setRequest(selectedStaffs);
				modelAndView.addObject("ExceptionCode", exceptionCode);
				
			  return modelAndView;
			}catch (Exception e) {
				return modelAndView;
			}
		}
		public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			SurveyDefinitionVb surveyDefinitionVb=new SurveyDefinitionVb();
			ServletRequestDataBinder binder = createBinder(request, surveyDefinitionVb);
			binder.bind(request);
			modelAndView = new ModelAndView("SurveyFormDefinitions");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
		
		public List<SurveyDefinitionDetailsVb> genrateListSurveyForm(HttpServletRequest request, SurveyDefinitionVb vObjMain){
			List<SurveyDefinitionDetailsVb> listSurvey = new ArrayList<SurveyDefinitionDetailsVb>();
			SurveyDefinitionDetailsVb vObject;
			int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
			for(int i = 0; i<recordCount; i++){
				vObject = new SurveyDefinitionDetailsVb();
				if(request.getParameter("lstSurveryDefDetStatus"+i) != null)
					vObject.setSurveryDefDetStatus(Integer.parseInt(request.getParameter("lstSurveryDefDetStatus"+i)));
				if(vObjMain.getCountry()!=null)
					vObject.setCountry(vObjMain.getCountry());
				if(vObjMain.getLeBook()!=null)
					vObject.setLeBook(vObjMain.getLeBook()); 
				if(vObjMain.getSurveryDefId()!=null)
					vObject.setSurveryDefId(vObjMain.getSurveryDefId());
				
				
				if(request.getParameter("txtQuestionId"+i) != null)
					vObject.setQuestionId(request.getParameter("txtQuestionId"+i));
				if(request.getParameter("txtQuestionDesc"+i) != null)
					vObject.setQuestionDesc(request.getParameter("txtQuestionDesc"+i));
				if(request.getParameter("txtDetSeq"+i) != null)
					vObject.setDetSeq(request.getParameter("txtDetSeq"+i));
				if(request.getParameter("htxtnewflag"+i) !=null ){
					if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
						vObject.setNewRecord(true);
				}
				if(request.getParameter("chkQust"+i)!=null){
					if("on".equalsIgnoreCase(request.getParameter("chkQust"+i))){
						vObject.setChecked(true);
					}
				}
				
				vObject.setRecordIndicator(0);
				vObject.setMaker(vObjMain.getMaker());
				vObject.setVerifier(vObjMain.getMaker());
				listSurvey.add(vObject);
			}
			return listSurvey;
		}		
	
		public List<SurveyAssignmentVb> genrateListAssignment(HttpServletRequest request, SurveyDefinitionVb vObjMain){
			List<SurveyAssignmentVb> listAssignment = new ArrayList<SurveyAssignmentVb>();
			String appKpi = "";
			String[] routingDetails = new String[100];
			SurveyAssignmentVb vObject;
			int recordCount = Integer.parseInt(request.getParameter("txtOffsetAppraiser"));
			for(int i = 0; i<recordCount; i++){
				vObject = new SurveyAssignmentVb();
				if(request.getParameter("lstSurveyAssignmentStatus"+i) != null)
					vObject.setSurveyAssignmentStatus(Integer.parseInt(request.getParameter("lstSurveyAssignmentStatus"+i)));
				if(request.getParameter("lstAssignmentStatus"+i) != null)
					vObject.setAssignmentStatus(Integer.parseInt(request.getParameter("lstAssignmentStatus"+i)));
				if(vObjMain.getCountry()!=null)
					vObject.setCountry(vObjMain.getCountry());
				if(vObjMain.getLeBook()!=null)
					vObject.setLeBook(vObjMain.getLeBook()); 
				if(vObjMain.getSurveryDefId()!=null)
					vObject.setSurveryDefId(vObjMain.getSurveryDefId());
				if(request.getParameter("txtStaffId"+i) != null)
					vObject.setStaffId(request.getParameter("txtStaffId"+i));
				if(request.getParameter("txtStaffName"+i) != null)
					vObject.setStaffName(request.getParameter("txtStaffName"+i));
				if(request.getParameter("htxtnewflag_"+i) !=null ){
					if("true".equalsIgnoreCase(request.getParameter("htxtnewflag_"+i)))
						vObject.setNewRecord(true);
				}
				if(request.getParameter("chkAssigment"+i)!=null){
					if("on".equalsIgnoreCase(request.getParameter("chkAssigment"+i))){
						vObject.setChecked(true);
					}
				}
				vObject.setRecordIndicator(0);
				vObject.setMaker(vObjMain.getMaker());
				vObject.setVerifier(vObjMain.getMaker());
				listAssignment.add(vObject);
			}
			return listAssignment;
		}		
		
}
